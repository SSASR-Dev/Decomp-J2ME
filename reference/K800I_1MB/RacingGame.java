import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants {
    private static boolean u_z_k_l = false;
    static int gameState;
    private static int nextGameState;
    private static boolean isStateChangePending;
    private static boolean isStateJustEntered;
    private static int stateFrameCount;
    private static int stateElapsedMs;
    private static boolean hasBeenPaused;
    private static int redrawFrameCounter = 0;
    private static int musicRestartCountdown;
    private static int[] stateStack;
    static int stateStackDepth;
    private static int loadJobFlags;
    private static int loadStep;
    private static int loadSubIndex;
    private static int loadStepCount;
    private static int loadProgressTotal;
    private static int loadProgress;
    private static int pendingLoadFlags;
    private static int stateAfterLoading;
    private static boolean isLoadingDone;
    private static int BOTTOM_ROW_Y = 317;
    private static int rightSoftKeyId = -1;
    private static int leftSoftKeyId = -1;
    private static String[] softKeyLabels;
    private static short[] menuColumnCursors;
    private static int menuCursor;
    private static int menuItemCount;
    static short[] menuSelections;
    private static int lastMenuState;
    private static int popupSelection;
    private static int popupItemCount;
    private static int[] timeAttackBestTimes;
    private static int[] stopAndGoBestScores;
    private static int[] lastButNotLeastBestScores;
    private static int unusedSavedByte1;
    private static boolean isSoundEnabled;
    private static int musicStartDelay;
    static int engineClassPercent;
    private static long u_j_a_l;
    private static long u_j_b;
    private static int u_i_bs_l;
    private static boolean u_z_q_l;
    private static int[] u_ai_x = new int[240];
    private static int u_i_bt_l;
    private static int u_i_bu_l;
    private static int u_i_bv_l;
    private static boolean u_z_r_l;
    private static int u_i_bw_l = um_m_349(500);
    private static String u_str_b_l;
    private static String u_str_c_l;
    private static int u_i_bx_l;
    private static int u_i_by_l = 290;
    private static int[] u_ai_y;
    private static int[] u_ai_z;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_s_l;
    private static boolean u_z_t_l;
    private static String u_str_d_l;
    private static String u_str_e_l;
    private static boolean u_z_u_l;
    private static int[] u_ai_A = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_B = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_C = new int[]{158, 160, 159, 162, 163, 164};
    private static int u_i_bz_l;
    private static int u_i_bA_l;
    private static boolean u_z_v_l;
    private static int u_i_bB_l;
    private static int u_i_bC_l;
    private static int u_i_bD_l;
    private static int[] u_ai_D = new int[]{7, 6};
    private static int[] u_ai_E = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 64, 65, 66, 67}};
    private static String u_str_f_l;
    private static String[] u_astr_b_l;
    private static String u_str_g_l;
    private static int u_i_bE_l;
    private static int u_i_bF;
    private static int[] u_ai_F = new int[]{93, 94, 95, 96, 101, 102, 98, 97, 99, 100};
    private static byte u_b_b_l;
    private static int[] u_ai_G = new int[]{194, 195, 196, 198};
    private static int[] u_ai_H = new int[]{14, 14, 14, 14};
    private static int[] u_ai_I = new int[]{170, 171, 172, 173};
    private static int[] u_ai_J = new int[]{197, 30, 193, 192, 157};
    private static int[] u_ai_K = new int[]{18, 18, 14, 15, 45};
    private static int[] u_ai_L = new int[]{166, 165, 167, 168, 169};
    private static int[] u_ai_M = new int[]{14, 14, 14};
    private static int[] u_ai_N = new int[]{68, 69, 70};
    private static int[] u_ai_O = new int[]{200, 201, 202, 203};
    private static int[] u_ai_P = new int[10];
    private static int[] u_ai_Q = new int[10];
    private static int[] u_ai_R = new int[]{8, 6, 4, 3, 2, 1};
    private static boolean u_z_w_l = false;
    private static int u_i_bG;
    private static boolean u_z_x_l = false;
    private static int u_i_bH;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {3, 4, 5}, {1, 4, 6}, {2, 5, 7}};
    private static boolean u_z_y_l = false;
    private static boolean u_z_z_l = false;
    private static int u_i_bI = 0;
    private static int u_i_bJ = 0;
    private static int u_i_bK;
    private static int u_i_bL;
    private static int u_i_bM;
    private static int[] u_ai_S = new int[]{12, 148, 16};
    private static int u_i_bN;
    private static int u_i_bO;
    private static String u_str_h_l;
    private static int[] u_ai_T = new int[]{1, 5, 2, 3, 6, 8};
    private static int[] u_ai_U = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_V = new int[]{1, 2, 3, 6, 8};
    private static int[] u_ai_W = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bP = 0;
    private static int u_i_bQ;
    private static int[] u_ai_X = new int[]{59, 60};
    private static int[] u_ai_Y = new int[]{92, 66, 67};
    private static int[] u_ai_Z = new int[]{66, 67};
    private static int u_i_bR;
    private static boolean u_z_A;
    private static String u_str_i_l;
    private static String u_str_j_l;
    private static int u_i_bS;
    private static boolean u_z_B = false;
    private static int u_i_bT = um_m_349(1000);
    private static int u_i_bU;
    private static int u_i_bV;
    private static int u_i_bW;
    private static int[] u_ai_aa = new int[6];
    private static int u_i_bX;
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int u_i_cb;
    private static boolean u_z_C = false;
    private static int[] u_ai_ab = new int[6];
    private static int[] u_ai_ac = new int[6];
    static int[] dynamicRoadObjects;
    private static boolean u_z_D;
    private static int u_i_cc = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int u_i_cd;
    static int[] u_ai_d_l;
    static boolean u_z_a_l;
    private static int[][] u_aai_i;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ad = new int[]{39, 40, 41};
    private static short[][] u_aas_a;
    private static short[] u_as_d;
    private static short[] u_as_e;
    private static byte[][][] u_aaab_a;
    private static short[] u_as_f;
    private static short[][] u_aas_b;
    private static short[] u_as_g;
    private static byte[][] u_aab_a_l;
    private static byte[] u_ab_h;
    private static byte[] u_ab_i;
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
    static final int ANGLE_UNITS_PER_RADIAN = (GameEngine.ANGLE_FULL_CIRCLE << 12) / (GameEngine.FIXED_PI << 1);
    static final int STEERING_ASSIST_GAIN = (GameEngine.FIXED_ONE << 2) / 10;
    static final int STEERING_GAIN = GameEngine.FIXED_ONE * 15 / 10;
    private static int UNUSED_FIXED_0_1 = GameEngine.FIXED_ONE / 10;
    static final int STEER_GAIN_HIGH_SPEED = kmhToFixedMetersPerSecond(320);
    static final int STEER_GAIN_MID_SPEED = kmhToFixedMetersPerSecond(200);
    static final int MIN_PLAYER_SPEED = kmhToFixedMetersPerSecond(20);
    private static int UNUSED_SPEED_50 = kmhToFixedMetersPerSecond(50);
    static final int[][] surfaceTypes = new int[][]{
        {10649185, 12226669, 1, 4, 40, 90, -10, 97, 10},
        {3685657, 5330215, 2, 7, 40, 80, -20, 94, -10},
        {5263440, 4210752, 0, -1, 40, 100, 0, 100, 0},
        {8691364, 12832206, 3, 1, 40, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, 40, 90, -10, 97, 10},
        {3436411, 5928572, 5, 10, 40, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, 40, 90, -10, 97, 10}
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
    static final int SHAKE_DURATION_SIDE_HIT = um_m_349(400);
    static final int SHAKE_DURATION_HEAVY = um_m_349(800);
    static final int SHAKE_DURATION_LIGHT = um_m_349(250);
    private static int screenWidth = 240;
    private static int screenHeight = 320;
    private static int screenBottom = 0 + screenHeight;
    static final int screenCenterX = 0 + screenWidth / 2;
    private static int u_i_cq = 0 + screenHeight / 2;
    private static int u_i_cr;
    private static int u_i_cs;
    private static int u_i_ct;
    private static int u_i_cu;
    private static int u_i_cv;
    private static int[] u_ai_af;
    private static int u_i_cw = um_m_349(8000);
    private static SoundManager u_on_a;
    private static boolean u_z_E;
    private static boolean u_z_F;
    private static int u_i_cx;
    private static int u_i_cy;
    private static int u_i_cz;
    private static int[] u_ai_ag;
    private static int u_i_cA;
    private static int u_i_cB;
    private static int u_i_cC;
    private static int[] u_ai_ah;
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
    private static int stopAndGoPhaseTime1 = um_m_349(6000);
    private static int stopAndGoPhaseTime2 = um_m_349(8000);
    private static int STOP_AND_GO_PENALTY_COOLDOWN = um_m_349(3000);
    private static int STOP_AND_GO_PENALTY_TIME = um_m_349(10000);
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
    static final int TUTORIAL_STEP_DONE_TIME = 500 << 12;
    private static int eventZoneStartEvent9;
    private static int eventZoneEndEvent9;
    private static int[] medalTimesEvent9;
    private static int maybeEventTimerEvent9;
    static final int LAST_EVENT10_CONTINUE_TIME = um_m_349(8000);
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
    private static int[] unusedSavedInts = new int[8];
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
    static int u_i_M_l;
    private static int[] u_ai_aq = new int[]{9, 9, 13, 15, 16};
    private static boolean u_z_I;
    private static int[] u_ai_ar = new int[]{7, 10, 13, 14, 15};
    private static int u_i_dk;
    private static int u_i_dl;
    static boolean u_z_c_l;
    private static boolean u_z_J;
    private static boolean u_z_K;
    private static short[][] u_aas_e;
    private static int u_i_dm;
    private static int u_i_dn;
    static boolean k_z_K;
    private static StringBuffer k_stringBuffer_a;
    private static int k_i_cd = um_m_349(1000);
    private static int k_i_ce;
    private static int k_i_cf;
    private static int k_i_cg;
    static int startBoostCharge;
    private static boolean u_z_L;
    private static boolean u_z_M;
    private static boolean u_z_N;
    private static int[] u_ai_as = new int[]{um_m_349(400)};
    private static int[] u_ai_at = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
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
    private static int[] u_ai_au;
    private static int u_i_dC;
    private static int u_i_dD;
    private static int u_i_dE;
    private static int u_i_dF;
    private static int u_i_dG;
    private static short[] u_as_j;
    private static int u_i_dH = 0;
    private static int u_i_dI = 0;
    static final int u_i_O_l = um_m_349(3000);
    private static short[] u_as_k;
    static UCls_d u_od_a_l;
    static AlphaSpriteAnimator[] u_aob_a_l;
    static int u_i_P_l;
    static int u_i_Q_l;
    private static int u_i_dJ;
    private static int u_i_dK;
    static int u_i_R_l;
    static int u_i_S_l;
    private static int[][] u_aai_j;
    private static Image[] u_aimage_a_l;
    private static Image u_image_a_l;
    private static int[] u_ai_av = new int[]{6, 6, 8, 3, 8, 2, 5, 5, 7, 3, 6, 4, 3, 5, 4, 8, 1, 6, 6, 3, 9, 6, 4, 7, 2, 9, 1, 2, 7, 2};
    private static int u_i_dL;
    private static int u_i_dM;
    private static boolean u_z_O;
    static final int u_i_T_l;
    static final int u_i_U_l = (u_i_T_l = um_m_349(400)) >> 1;
    static int u_i_V_l;
    private static byte[] u_ab_p;
    private static short[] u_as_l;
    private static byte[] u_ab_q;
    private static int[] u_ai_aw;
    private static int[] u_ai_ax;
    private static int u_i_dN;
    private static int u_i_dO;
    private static int u_i_dP;
    private static int u_i_dQ;
    private static int[] u_ai_ay;
    private static int[] u_ai_az;
    private static boolean u_z_P;
    private static int[] u_ai_aA;
    private static int u_i_dR;
    private static int u_i_dS;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dT = 127 << 12;
    private static int u_i_dU = 332 << 12;
    private static int u_i_dV = 332 << 12;
    private static int u_i_dW = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dX = u_i_dV / 2;
    private static int[][][] u_aaai_e;
    private static short[][] u_aas_f;
    private static int u_i_dY;
    public static int u_i_ab_l;
    public static int u_i_ac_l;
    private static int u_i_dZ;
    private static int u_i_ea;
    private static boolean u_z_Q;
    private static int u_i_eb;
    static boolean u_z_e_l;
    private static String u_str_k;
    private static Image[] u_aimage_b_l;
    private static AnimatedSprite[] u_aoq_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aoq_b;
    private static boolean u_z_R;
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
    private static int[] u_ai_aB;
    private static short[] u_as_m;
    private static int[][] u_aai_k;
    private static Image[] u_aimage_c_l;
    private static int u_i_el;
    private static int u_i_em;
    private static int u_i_en;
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
    private static int[] u_ai_aG;
    private static int[] u_ai_aH;
    private static int[] u_ai_aI;
    private static int[] u_ai_aJ;
    private static short[] u_as_n;
    private static RaceEntity[][] u_aaof_a;
    private static int u_i_ep;
    private static int[] u_ai_aK;
    private static int[] u_ai_aL;
    private static int[] u_ai_aM;
    private static int[] u_ai_aN;
    private static int[] u_ai_aO;
    private static int[] u_ai_aP;
    private static int u_i_eq;
    private static int[] u_ai_aQ;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_g;
    private static int u_i_er;
    private static int[] u_ai_aR;
    private static int[][] u_aai_y;
    private static byte[] u_ab_r;
    private static int u_i_es;
    private static int[] u_ai_aS;
    private static int[] u_ai_aT;
    private static int[] u_ai_aU;
    static byte[] u_ab_b;
    static int u_i_at_l;
    private static int u_i_et;
    private static byte[] u_ab_s;
    private static short[] u_as_o;
    static short[] u_as_b_l;
    static byte[] u_ab_c;
    static byte[] u_ab_d;
    static int[] u_ai_p;
    static byte[] u_ab_e;
    private static byte[] u_ab_t;
    static int[] u_ai_q;
    static byte[] segmentRoadsideImage;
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
    private static int u_i_eL;
    private static int[] u_ai_aV;
    private static int u_i_eM;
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
    static int u_i_ax_l;
    private static boolean[] u_az_a_l;
    private static int[] u_ai_aX;
    private static boolean[] u_az_b_l;
    private static boolean[] u_az_c;
    static int[] u_ai_r;
    static AnimatedSprite u_oq_a_l;
    static int[] u_ai_s;
    static int u_i_ay_l;
    private static int u_i_eQ;
    private static int u_i_eR;
    private static long u_j_d;
    static int u_i_az_l;
    private static long u_j_e;
    static int u_i_aA_l;
    private static boolean u_z_T;
    static int driftCameraYaw;
    private static int u_i_eS;
    static int u_i_aC_l;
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
    private static int u_i_fg;
    static boolean isRaceFinished;
    private static boolean u_z_U;
    private static int[] u_ai_aY;
    private static int[] u_ai_aZ;
    private static int u_i_fh;
    private static boolean u_z_V;
    private static int u_i_fi;
    private static int u_i_fj;
    private static boolean u_z_W;
    private static int u_i_fk;
    private static int u_i_fl;
    private static int u_i_fm;
    private static int u_i_fn;
    private static int u_i_fo;
    static int weatherIntensity;
    private static int u_i_fp;
    private static short[] u_as_p;
    private static int u_i_fq;
    private static boolean u_z_X = false;
    private static boolean u_z_Y = true;
    private static byte[] u_ab_u;
    private static int u_i_fr;
    private static int u_i_fs;
    private static int[] u_ai_ba = null;

    private static void readSoundQuestionProperty() {
        u_z_k_l = true;

        try {
            String text;
            if ((text = GloftSORA.instance.getAppProperty("HAS-SOUND-QUESTION")) != null) {
                text = text.trim();
            }

            if (text != null && text.length() != 0 && text.compareTo("0") == 0) {
                u_z_k_l = false;
            }
        } catch (Exception e) {
        }
    }

    private static void um_f_303(int var0) {
        nextGameState = var0;
        isStateChangePending = true;
    }

    private static void um_g_311(int var0) throws Exception {
        if (!GameEngine.u_z_h_w) {
            switch (gameState) {
                case -1:
                    if (var0 == 1) {
                        GameEngine.u_i_a_w = -1;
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
                        if ((bytes = GameEngine.um_a_152("Sonic_Racing")) == null) {
                            um_T_51();
                            km_B_5();
                            boolean var3 = false;
                        } else if (bytes[0] != KIfc_aa.k_i_c) {
                            um_T_51();
                            km_B_5();
                            boolean var4 = false;
                        } else {
                            unusedSavedByte1 = bytes[1];
                            unlockedDriverFlags = readIntLE(bytes, 2);
                            unlockedTrackFlags = readIntLE(bytes, 6);
                            unlockedClassFlags = readIntLE(bytes, 10);
                            u_i_du = bytes[14];
                            u_i_dv = bytes[15];
                            completedCupFlags = readIntLE(bytes, 16);
                            u_z_Y = bytes[17] > 0;
                            unlockedCupFlags = readIntLE(bytes, 19);

                            for (int var5 = 0; var5 < 8; var5++) {
                                unusedSavedInts[var5] = readIntLE(bytes, 23 + (var5 << 2));
                            }

                            for (int var6 = 0; var6 < cupMedalFlags.length; var6++) {
                                cupMedalFlags[var6] = readIntLE(bytes, 55 + (var6 << 2));
                            }

                            newCupFlags = readIntLE(bytes, KIfc_aa.k_i_a);
                            k_z_K = bytes[KIfc_aa.k_i_b] == 1;
                            boolean var7 = true;
                        }

                        k_stringBuffer_a = new StringBuffer();
                        u_az_a_l = new boolean[82];
                        u_ai_aX = new int[82];
                        u_az_c = new boolean[548];
                        u_az_b_l = new boolean[28];
                        GameEngine.um_a_156("/1", 0, 1);
                        String text = "UTF-8";
                        GameEngine.u_str_a_w = "UTF-8";
                        u_aimage_b_l = new Image[27];
                        u_aoq_c = new AnimatedSprite[6];
                        menuSprites = new AnimatedSprite[82];
                        u_aoq_b = new AnimatedSprite[137];
                        initSoundSystem();
                        boolean var9 = false;
                        isSoundEnabled = false;
                        boolean var10 = false;
                        u_z_M = false;
                        u_z_N = false;
                        u_z_M = false;
                        u_z_N = false;
                        u_z_e_l = false;
                        u_z_R = false;
                        u_i_eX = 0;
                        u_i_eY = 0;
                        u_i_eZ = 0;
                        u_i_fa = 0;
                        u_i_fb = GameEngine.canvasWidth;
                        u_i_fc = GameEngine.canvasHeight;
                        u_i_fe = 0;
                        u_i_ff = 0;
                        u_i_fd = 0 + u_i_fc;
                        u_aai_h = new int[10][2];
                        u_i_cd = 0;
                        UCls_e.um_a_182(false);
                        UCls_e.um_a_66();
                        UCls_j.um_a_182(true);
                        UCls_j.um_a_66();
                        menuSelections = new short[48];
                    }

                    if (var1 == 1) {
                        u_str_k = "/EN";
                        um_h_319(2);
                    }
                    break;
                case 2:
                    int var11 = var0;
                    if (var0 == 0) {
                        GameEngine.um_a_151("/9");
                        menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                        GameEngine.um_i_325();
                        readSoundQuestionProperty();
                        u_z_R = true;
                        u_z_s_l = false;
                        um_c_260(-1, -1);
                    }

                    if (var11 == 1) {
                        if (stateElapsedMs > 14000 && u_z_s_l) {
                            if (!u_z_k_l) {
                                u_z_t_l = true;
                                boolean var12 = true;
                                isSoundEnabled = true;
                                um_b_227(4, 5);
                                um_h_319(4);
                            } else {
                                um_h_319(3);
                            }
                        }

                        if (!u_z_R && !u_z_s_l) {
                            um_y_388();
                            u_z_s_l = true;
                        }
                    }

                    if (var11 == 2) {
                        if (stateElapsedMs < 6000) {
                            int var13 = 16777215;
                            GameEngine.graphics.setColor(var13);
                            int screenHeight2 = screenHeight;
                            var13 = screenWidth;
                            GameEngine.um_c_270(GameEngine.graphics, 0, 0, var13, screenHeight2);
                            byte var15 = 0;
                            if (stateElapsedMs > 3000) {
                                var15 = 1;
                            }

                            AnimatedSprite sprite = menuSprites[0];
                            Graphics graphics = GameEngine.graphics;
                            int var18 = (screenWidth >> 1) - (menuSprites[0].um_f_302(var15) >> 1);
                            int var19 = (screenHeight >> 1) - (menuSprites[0].um_g_310(var15) >> 1);
                            screenHeight2 = var18;
                            byte var20 = var15;
                            Graphics g = graphics;
                            sprite.um_a_169(g, var20, screenHeight2, var19, 0, 0, 0);
                        } else if (stateElapsedMs < 10000) {
                            GameEngine.graphics.setColor(0);
                            int screenHeight3 = screenHeight;
                            int screenWidth2 = screenWidth;
                            GameEngine.um_c_270(GameEngine.graphics, 0, 0, screenWidth2, screenHeight3);
                            u_aoq_c[2].um_a_74(1);
                            AnimatedSprite sprite2 = u_aoq_c[2];
                            String text2 = GameEngine.um_b_223(9);
                            int var26 = screenWidth - 20;
                            String text3 = text2;
                            short[] shorts = sprite2.um_a_159(text3, var26, false);
                            AnimatedSprite sprite3;
                            (sprite3 = u_aoq_c[2]).u_i_b_q = 25;
                            sprite2 = u_aoq_c[2];
                            Graphics graphics2 = GameEngine.graphics;
                            String text4 = GameEngine.um_b_223(9);
                            int var32 = u_i_cq;
                            int screenCenterX2 = screenCenterX;
                            short[] shorts2 = shorts;
                            String text5 = text4;
                            Graphics g2 = graphics2;
                            sprite2.um_a_173(g2, text5, shorts2, screenCenterX2, var32, 0, -1, 3, -1);
                        } else {
                            GameEngine.graphics.setColor(0);
                            int screenHeight4 = screenHeight;
                            int screenWidth3 = screenWidth;
                            GameEngine.um_c_270(GameEngine.graphics, 0, 0, screenWidth3, screenHeight4);
                            u_aoq_c[2].um_a_74(1);
                            AnimatedSprite sprite4 = u_aoq_c[2];
                            String text6 = GameEngine.um_b_223(10);
                            int var41 = screenWidth - 20;
                            String text7 = text6;
                            short[] shorts3 = sprite4.um_a_159(text7, var41, false);
                            AnimatedSprite sprite5;
                            (sprite5 = u_aoq_c[2]).u_i_b_q = 25;
                            sprite4 = u_aoq_c[2];
                            Graphics graphics3 = GameEngine.graphics;
                            String text8 = GameEngine.um_b_223(10);
                            int var47 = u_i_cq;
                            int screenCenterX3 = screenCenterX;
                            short[] shorts4 = shorts3;
                            String text9 = text8;
                            Graphics g3 = graphics3;
                            sprite4.um_a_173(g3, text9, shorts4, screenCenterX3, var47, 0, -1, 3, -1);
                        }

                        u_z_R = false;
                    }

                    if (var11 == 3) {
                        unloadMenuSprite(0);
                    }
                    break;
                case 3:
                    int var52 = var0;
                    if (var0 == 0) {
                        u_aoq_c[2].um_c_252();
                        GameEngine.um_a_154(u_str_k, 2);
                        byte var53 = 9;
                        um_i_330(9, -1);
                        um_a_127(2, u_ai_D);
                        um_c_260(1, -1);
                        GameEngine.um_a_151("/9");
                        if (menuSprites[4] == null) {
                            um_a_122(4, true);
                        }

                        GameEngine.um_i_325();
                        u_z_t_l = false;
                        u_z_R = true;
                    }

                    if (var52 == 1) {
                        int var54 = GameEngine.um_c_251();
                        if (GameEngine.hasJustResumed) {
                            u_z_t_l = false;
                        }

                        if (var54 == 1 || var54 == 2) {
                            u_z_t_l = !u_z_t_l;
                            u_z_R = true;
                        }

                        if (var54 == 18 || var54 == 5 || var54 == 11) {
                            boolean var55 = u_z_t_l;
                            isSoundEnabled = u_z_t_l;
                            um_a_110(2, 25, false, 0);
                            um_b_227(4, 5);
                            um_h_319(4);
                        }
                    }

                    boolean var56;
                    if (var52 == 2 && (var56 = u_z_R | GameEngine.hasJustResumed)) {
                        AnimatedSprite sprite6 = menuSprites[4];
                        Graphics graphics4 = GameEngine.graphics;
                        sprite6.um_a_169(graphics4, 0, 0, 0, 0, 0, 0);
                        sprite6 = menuSprites[4];
                        Graphics graphics5 = GameEngine.graphics;
                        sprite6.um_a_169(graphics5, 1, 0, 0, 0, 0, 0);
                        um_b_230(u_z_t_l ? 1 : 0, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                        u_z_R = false;
                    }
                    break;
                case 4:
                    um_t_375(var0);
                    break;
                case 5:
                    int var60 = var0;
                    if (var0 == 0) {
                        um_u_376();
                        redrawFrameCounter = 12;
                        u_z_R = true;
                        km_B_5();
                        u_i_dv = 100000;
                    }

                    if (var60 == 1) {
                        int var61 = GameEngine.um_c_251();
                        um_f_304(um_m_349(GameEngine.frameDeltaMs));
                        if (u_z_u_l != um_a_67()) {
                            u_z_u_l = !u_z_u_l;
                            u_z_R = true;
                        }

                        if (var61 == 5 || var61 == 11) {
                            um_h_319(6);
                        }
                    }

                    if (var60 == 2 && u_z_R) {
                        AnimatedSprite sprite7 = menuSprites[1];
                        Graphics graphics6 = GameEngine.graphics;
                        sprite7.um_a_169(graphics6, 0, 0, 0, 0, 0, 0);
                        if (u_z_u_l) {
                            u_aoq_c[0].um_a_74(2);
                            sprite7 = u_aoq_c[0];
                            Graphics graphics7 = GameEngine.graphics;
                            String text10 = GameEngine.um_b_223(22);
                            int var66 = GameEngine.canvasWidth >> 1;
                            var60 = UIfc_s.u_i_b_s;
                            int var67 = var66;
                            String text11 = text10;
                            Graphics g4 = graphics7;
                            sprite7.um_a_172(g4, text11, var67, var60, 33, true);
                        }

                        u_z_R = false;
                    }
                    break;
                case 6:
                    int var70 = var0;
                    if (var0 == 0) {
                        um_o_358(6);
                        um_p_362(menuSelections[6]);
                        setScreenTitle(27);
                        um_c_260(1, -1);
                        u_z_R = true;
                        u_i_bC_l = 0;
                        u_z_w_l = false;
                        GameEngine.mapKey(false, 50, 8);
                        GameEngine.mapKey(false, 52, 10);
                        GameEngine.mapKey(false, 54, 12);
                        GameEngine.mapKey(false, 56, 14);
                        GameEngine.mapKey(false, 53, 11);
                        um_a_196(u_ai_C);
                    }

                    if (var70 == 3) {
                        menuSelections[6] = (short)menuCursor;
                        lastMenuState = 6;
                    }

                    if (var70 == 1) {
                        if (um_c_253()) {
                            u_z_R = true;
                            break;
                        }

                        um_X_59();
                        byte var71 = -1;
                        if (!InGamePromotion.um_a_67()) {
                            var71 = -3;
                        }

                        if (u_i_bC_l > 0) {
                            u_i_bC_l--;
                        }

                        if (u_i_bz_l == 0 && !u_z_v_l && u_i_bC_l == 0 && handleMenuNavigation(1, var71, 3, 3, false, false)) {
                            u_z_v_l = true;
                            u_i_bB_l = 6;
                            u_i_bC_l = 8;
                        }

                        if (u_z_v_l) {
                            if (u_i_bC_l == 0) {
                                u_i_bA_l = Math.max(-240, u_i_bA_l - 96);
                            }
                        } else {
                            u_i_bz_l = Math.max(0, u_i_bz_l - 96);
                        }

                        if (u_z_v_l && u_i_bA_l == -240 && u_i_bB_l == 1 && u_ai_B[menuCursor] != -1) {
                            if (u_ai_B[menuCursor] == 17 && !um_j_335(3)) {
                                um_h_319(45);
                            } else {
                                um_h_319(u_ai_B[menuCursor]);
                            }
                        }

                        um_x_385();
                    }

                    if (var70 == 2) {
                        drawMenuList(6, u_ai_A);
                        um_w_382();
                    }
                    break;
                case 7:
                    int var72 = var0;
                    if (var0 == 0) {
                        um_q_366(2);
                        um_r_369(0);
                        if (u_z_e_l) {
                            setScreenTitle(8);
                            um_a_127(2, u_ai_E);
                            setPopupTitle(14);
                        } else {
                            setScreenTitle(24);
                            um_a_127(2, u_ai_D);
                            setPopupTitle(25);
                        }

                        um_c_260(1, 2);
                    }

                    if (var72 == 4) {
                        um_r_369(0);
                    }

                    if (var72 == 5) {
                        um_r_369(0);
                    }

                    if (var72 == 1) {
                        if (GameEngine.hasJustResumed || hasBeenPaused) {
                            um_r_369(0);
                            hasBeenPaused = false;
                        }

                        if (handlePopupNavigation(7, 7)) {
                            if (popupSelection == 0) {
                                um_l_343();
                            } else if (popupSelection == 1) {
                                um_q_364();
                                um_h_319(-1);
                            }
                        }
                    }

                    boolean var73;
                    if (var72 == 2 && (var73 = u_z_R | GameEngine.hasJustResumed)) {
                        if (u_z_e_l) {
                            switch (u_i_bQ) {
                                case 41:
                                    um_Z_63();
                                    break;
                                case 42:
                                case 43:
                                    um_r_367();
                            }
                        } else {
                            drawMenuList(6, u_ai_A);
                        }

                        um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                        u_z_R = false;
                    }
                    break;
                case 8:
                    int var74 = var0;
                    if (var0 == 0) {
                        um_q_366(2);
                        um_r_369(0);
                        um_i_330(7, 14);
                        um_a_127(2, u_ai_E);
                        um_c_260(1, 2);
                    }

                    if (var74 == 4) {
                        um_r_369(0);
                    }

                    if (var74 == 5) {
                        um_r_369(0);
                    }

                    if (var74 == 1) {
                        if (GameEngine.hasJustResumed || hasBeenPaused) {
                            um_r_369(0);
                            hasBeenPaused = false;
                        }

                        if (handlePopupNavigation(7, 7)) {
                            if (popupSelection == 0) {
                                um_l_343();
                            } else if (popupSelection == 1) {
                                um_b_227(4, 6);
                                pushOrRewindToState(4);
                                u_z_w_l = false;
                                u_z_e_l = false;
                            }
                        }
                    }

                    boolean var75;
                    if (var74 == 2 && (var75 = u_z_R | GameEngine.hasJustResumed)) {
                        switch (u_i_bQ) {
                            case 41:
                                um_Z_63();
                                break;
                            case 42:
                            case 43:
                                um_r_367();
                        }

                        um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                        u_z_R = false;
                    }
                    break;
                case 9:
                    int var76 = var0;
                    if (var0 == 0) {
                        um_q_366(2);
                        um_r_369(0);
                        setPopupTitle(15);
                        um_a_127(2, u_ai_E);
                        um_c_260(1, 2);
                    }

                    if (var76 == 4) {
                        um_r_369(0);
                    }

                    if (var76 == 5) {
                        um_r_369(0);
                    }

                    if (var76 == 1) {
                        if (GameEngine.hasJustResumed || hasBeenPaused) {
                            um_r_369(0);
                            hasBeenPaused = false;
                        }

                        if (handlePopupNavigation(7, 7)) {
                            if (popupSelection == 0) {
                                um_l_343();
                            } else if (popupSelection == 1) {
                                isRaceLoaded = false;
                                um_q_364();
                                pushOrRewindToState(40);
                            }
                        }
                    }

                    boolean var77;
                    if (var76 == 2 && (var77 = u_z_R | GameEngine.hasJustResumed)) {
                        switch (u_i_bQ) {
                            case 41:
                                um_Z_63();
                                break;
                            case 42:
                            case 43:
                                um_r_367();
                        }

                        um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                        u_z_R = false;
                    }
                    break;
                case 10:
                    int var78 = var0;
                    if (var0 == 0) {
                        um_q_366(2);
                        um_r_369(0);
                        setScreenTitle(16);
                        setPopupTitle(25);
                        um_a_127(2, u_ai_D);
                        um_c_260(1, 2);
                        u_z_R = true;
                    }

                    if (var78 == 4) {
                        um_r_369(0);
                    }

                    if (var78 == 5) {
                        um_r_369(0);
                    }

                    if (var78 == 1) {
                        if (GameEngine.hasJustResumed || hasBeenPaused) {
                            um_r_369(0);
                            hasBeenPaused = false;
                        }

                        if (handlePopupNavigation(7, 7)) {
                            if (popupSelection == 1) {
                                um_T_51();
                                initRecordTables();
                                um_o_356();
                                um_n_352();
                                km_B_5();
                            }

                            um_l_343();
                        }
                    }

                    boolean var79;
                    if (var78 == 2 && (var79 = u_z_R | GameEngine.hasJustResumed)) {
                        AnimatedSprite sprite8 = menuSprites[4];
                        Graphics graphics8 = GameEngine.graphics;
                        sprite8.um_a_169(graphics8, 0, 0, 0, 0, 0, 0);
                        sprite8 = menuSprites[4];
                        Graphics graphics9 = GameEngine.graphics;
                        sprite8.um_a_169(graphics9, 1, 0, 0, 0, 0, 0);
                        drawTitleBar();
                        sprite8 = menuSprites[7];
                        int var83 = screenBottom - 32;
                        int screenCenterX4 = screenCenterX;
                        graphics8 = GameEngine.graphics;
                        sprite8.um_a_169(graphics8, 0, screenCenterX4, var83, 0, 0, 0);
                        um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                        u_z_R = false;
                    }
                    break;
                case 12:
                    int var85 = var0;
                    if (var0 == 0) {
                        u_i_bE_l = 0;
                        u_i_bF = 0;
                        if (selectedEventCategory == 0) {
                            um_o_358(2);
                            um_p_362(0);
                            menuColumnCursors[0] = menuSelections[12];
                            menuColumnCursors[1] = 2;
                        } else {
                            um_o_358(1);
                            um_p_362(0);
                            menuColumnCursors[0] = menuSelections[12];
                            menuSelections[18] = 1;
                        }

                        setScreenTitle(31);
                        um_c_260(1, 2);
                        u_z_R = true;
                        um_U_53();
                        if (menuColumnCursors[0] >= eventsByType[selectedEventCategory].length) {
                            menuColumnCursors[0] = 0;
                        }

                        raceTrackSlot[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                        raceTrackIndex[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                        raceVariantIndex[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][1];
                        raceThumbnailFrame[0] = 0;
                        raceSecondaryImageFrame[0] = 0;
                        um_z_391();
                        setItemDescriptionTable(u_aai_e);
                    }

                    if (var85 == 3) {
                        menuSelections[12] = menuColumnCursors[0];
                        if (selectedEventCategory == 0) {
                            menuSelections[13] = menuColumnCursors[1];
                        }
                    }

                    if (var85 == 1) {
                        if (u_i_bE_l != 0) {
                            break;
                        }

                        int var86 = 1;
                        switch (menuCursor) {
                            case 0:
                                var86 = eventsByType[selectedEventCategory].length;
                                break;
                            case 1:
                                var86 = 5;
                        }

                        boolean var87;
                        if (!(var87 = um_i_328(menuColumnCursors[0]))) {
                            um_g_314(0, menuColumnCursors[0]);
                        }

                        int var88 = var87 ? 7 : 5;
                        int var89 = var87 ? 7 : 5;
                        um_c_260(var87 ? 1 : -1, 2);
                        if (handleMenuInputWithFlag(var86, var88, var89, false)) {
                            raceModeNames[0] = GameEngine.um_b_223(151 + um_q_365(0));
                            raceModeHints[0] = GameEngine.um_b_223(177 + um_q_365(0));
                            isTutorialRace = true;
                            if (selectedEventCategory == 0) {
                                um_b_227(2, 40);
                            } else {
                                um_b_227(2, 41);
                            }

                            um_h_319(4);
                        } else {
                            if (raceTrackSlot[0] > eventsByType[selectedEventCategory][menuColumnCursors[0]][0]) {
                                u_i_bF = -1;
                                if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1
                                    && eventsByType[selectedEventCategory][menuColumnCursors[0]][0] == 0) {
                                    u_i_bF = 1;
                                }
                            } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][menuColumnCursors[0]][0]) {
                                u_i_bF = 1;
                                if (raceTrackSlot[0] == 0
                                    && eventsByType[selectedEventCategory][menuColumnCursors[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                                    u_i_bF = -1;
                                }
                            }

                            raceTrackSlot[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                            raceTrackIndex[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                            raceVariantIndex[0] = eventsByType[selectedEventCategory][menuColumnCursors[0]][1];
                            raceThumbnailFrame[0] = (byte)um_F_17(eventsByType[selectedEventCategory][menuColumnCursors[0]][0]);
                            raceSecondaryImageFrame[0] = (byte)um_G_20(eventsByType[selectedEventCategory][menuColumnCursors[0]][0]);
                            raceEventType[0] = (byte)selectedEventCategory;
                            var86 = eventParams[um_o_357(0)][um_p_361(0)][4];
                            raceTrackNames[0] = GameEngine.um_b_223(trackNameTextIds[um_o_357(0)][var86]);
                            um_z_391();
                        }
                    }

                    if (var85 == 2) {
                        if (u_i_bF != 0) {
                            if (u_i_bF == -1) {
                                if ((u_i_bE_l += 16) >= screenCenterX) {
                                    u_i_bE_l = 0;
                                    u_i_bF = 0;
                                }
                            } else if (u_i_bF == 1 && (u_i_bE_l -= 16) <= -screenCenterX) {
                                u_i_bE_l = 0;
                                u_i_bF = 0;
                            }
                        }

                        AnimatedSprite sprite9 = menuSprites[4];
                        Graphics graphics10 = GameEngine.graphics;
                        sprite9.um_a_169(graphics10, 0, 0, 0, 0, 0, 0);
                        sprite9 = menuSprites[4];
                        graphics10 = GameEngine.graphics;
                        sprite9.um_a_169(graphics10, 1, 0, 0, 0, 0, 0);
                        drawTitleBar();
                        sprite9 = menuSprites[7];
                        int var92 = screenBottom - 32;
                        var85 = screenCenterX;
                        Graphics graphics11 = GameEngine.graphics;
                        sprite9.um_a_169(graphics11, 0, var85, var92, 0, 0, 0);
                        um_g_315(um_o_357(0), 121, 128, 10054707);
                        um_g_315(um_o_357(0), 120, 122, 0);
                        um_g_315(um_o_357(0), 120, 120, um_i_328(menuColumnCursors[0]) ? 16711680 : 9803157);
                        var92 = menuSprites[6].um_a_69(1);
                        int var94 = GameEngine.k_i_fg / 2 % var92;
                        int var95 = 0;
                        short var96 = 0;
                        short var97 = 0;
                        switch (menuCursor) {
                            case 0:
                                var96 = 225;
                                var95 = 15;
                                var97 = 120;
                                break;
                            case 1:
                                var96 = 210;
                                var95 = 30;
                                var97 = 272;
                        }

                        sprite9 = menuSprites[6];
                        int var98 = var97;
                        int var99 = var96;
                        int var100 = var94;
                        graphics11 = GameEngine.graphics;
                        sprite9.um_a_170(graphics11, 1, var94, var99, var98, 0, 0, 0);
                        sprite9 = menuSprites[6];
                        short var101 = var97;
                        int var102 = var95;
                        graphics10 = GameEngine.graphics;
                        sprite9.um_a_170(graphics10, 0, var100, var102, var101, 0, 0, 0);
                        drawTableItemDescription(0, menuColumnCursors[0]);
                        var102 = eventsByType[selectedEventCategory].length;
                        var100 = ((var95 = um_o_357(0)) - 1 + var102) % var102;
                        var99 = (var95 + 1 + var102) % var102;
                        var98 = (var100 - 1 + var102) % var102;
                        int var103 = (var99 + 1 + var102) % var102;
                        GameEngine.um_e_294(-1157627904);
                        u_aoq_c[1].um_a_74(3);
                        u_aoq_c[2].um_a_74(1);
                        if (selectedEventCategory != 0) {
                            if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                                sprite9 = u_aoq_c[2];
                                String text12 = u_astr_b_l[0];
                                int var105 = screenCenterX + -4;
                                String text13 = text12;
                                Graphics graphics12 = GameEngine.graphics;
                                sprite9.um_a_172(graphics12, text13, var105, 185, 17, true);
                            } else {
                                sprite9 = u_aoq_c[2];
                                Graphics graphics13 = GameEngine.graphics;
                                String text14 = u_astr_b_l[0];
                                int var110 = screenCenterX + -4;
                                int var111 = 185 - u_aoq_c[1].um_d_272();
                                int var112 = var110;
                                String text15 = text14;
                                Graphics g5 = graphics13;
                                sprite9.um_a_172(g5, text15, var112, var111, 17, true);
                                sprite9 = u_aoq_c[2];
                                text14 = u_astr_b_l[1];
                                int var115 = screenCenterX + -4;
                                String text16 = text14;
                                Graphics graphics14 = GameEngine.graphics;
                                sprite9.um_a_172(graphics14, text16, var115, 190, 17, true);
                            }
                        } else {
                            u_aoq_c[1].um_a_74(3);
                            sprite9 = u_aoq_c[1];
                            Graphics graphics15 = GameEngine.graphics;
                            String text17 = GameEngine.um_b_223(50) + (menuColumnCursors[1] + 1);
                            int var120 = screenCenterX + -4;
                            String text18 = text17;
                            Graphics g6 = graphics15;
                            sprite9.um_a_172(g6, text18, var120, 265, 17, true);
                        }

                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 42, 240, 30);
                        sprite9 = u_aoq_c[1];
                        Graphics graphics16 = GameEngine.graphics;
                        String raceTrackName = getRaceTrackName(0);
                        int var125 = screenCenterX + -4;
                        String text19 = raceTrackName;
                        Graphics g7 = graphics16;
                        sprite9.um_a_172(g7, text19, var125, 49, 17, true);
                        int var128 = ((um_i_328(var98)) ? 1 : 0);
                        boolean var129 = um_i_328(var100);
                        boolean var130 = um_i_328(var95);
                        boolean var131 = um_i_328(var99);
                        int var132 = ((um_i_328(var103)) ? 1 : 0);
                        if (u_i_bE_l == 0) {
                            if (!var129) {
                                sprite9 = menuSprites[9];
                                var132 = UIfc_u.u_i_d_u + 96;
                                var128 = var100;
                                graphics10 = GameEngine.graphics;
                                sprite9.um_a_169(graphics10, var128, var132, 210, 0, 0, 0);
                            }

                            if (!var130) {
                                sprite9 = menuSprites[9];
                                var132 = UIfc_u.u_i_e_u + 96;
                                var128 = var95;
                                graphics10 = GameEngine.graphics;
                                sprite9.um_a_169(graphics10, var128, var132, 210, 0, 0, 0);
                            }

                            if (!var131) {
                                sprite9 = menuSprites[9];
                                var132 = UIfc_u.u_i_f_u + 96;
                                var128 = var99;
                                graphics10 = GameEngine.graphics;
                                sprite9.um_a_169(graphics10, var128, var132, 210, 0, 0, 0);
                            }

                            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, 240, 52);
                            if (var129) {
                                sprite9 = menuSprites[9];
                                int var133 = UIfc_u.u_i_d_u + 96;
                                var128 = var100;
                                graphics10 = GameEngine.graphics;
                                sprite9.um_a_169(graphics10, var128, var133, 210, 0, 0, 0);
                            }

                            if (var130) {
                                sprite9 = menuSprites[9];
                                int var134 = UIfc_u.u_i_e_u + 96;
                                int var135 = var95;
                                Graphics graphics17 = GameEngine.graphics;
                                sprite9.um_a_169(graphics17, var135, var134, 210, 0, 0, 0);
                            }

                            if (var131) {
                                sprite9 = menuSprites[9];
                                int var137 = UIfc_u.u_i_f_u + 96;
                                int var138 = var99;
                                Graphics graphics18 = GameEngine.graphics;
                                sprite9.um_a_169(graphics18, var138, var137, 210, 0, 0, 0);
                            }
                        } else {
                            if (u_i_bF == -1) {
                                if (!var129) {
                                    sprite9 = menuSprites[9];
                                    int var140 = -168 + u_i_bE_l;
                                    int var141 = var100;
                                    Graphics graphics19 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics19, var141, var140, 210, 0, 0, 0);
                                }

                                if (!var130) {
                                    sprite9 = menuSprites[9];
                                    int var143 = UIfc_u.u_i_d_u + 96 + u_i_bE_l;
                                    int var144 = var95;
                                    Graphics graphics20 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics20, var144, var143, 210, 0, 0, 0);
                                }

                                if (!var131) {
                                    sprite9 = menuSprites[9];
                                    int var146 = UIfc_u.u_i_e_u + 96 + u_i_bE_l;
                                    int var147 = var99;
                                    Graphics graphics21 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics21, var147, var146, 210, 0, 0, 0);
                                }

                                if ((var132 == 0)) {
                                    sprite9 = menuSprites[9];
                                    int var149 = UIfc_u.u_i_f_u + 96 + u_i_bE_l;
                                    int var150 = var103;
                                    Graphics graphics22 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics22, var150, var149, 210, 0, 0, 0);
                                }
                            } else if (u_i_bF == 1) {
                                if ((var128 == 0)) {
                                    sprite9 = menuSprites[9];
                                    int var152 = UIfc_u.u_i_d_u + 96 + u_i_bE_l;
                                    int var153 = var98;
                                    Graphics graphics23 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics23, var153, var152, 210, 0, 0, 0);
                                }

                                if (!var129) {
                                    sprite9 = menuSprites[9];
                                    int var155 = UIfc_u.u_i_e_u + 96 + u_i_bE_l;
                                    int var156 = var100;
                                    Graphics graphics24 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics24, var156, var155, 210, 0, 0, 0);
                                }

                                if (!var130) {
                                    sprite9 = menuSprites[9];
                                    int var158 = UIfc_u.u_i_f_u + 96 + u_i_bE_l;
                                    int var159 = var95;
                                    Graphics graphics25 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics25, var159, var158, 210, 0, 0, 0);
                                }

                                if (!var131) {
                                    sprite9 = menuSprites[9];
                                    int var161 = UIfc_u.u_i_g_u + 96 + u_i_bE_l;
                                    int var162 = var99;
                                    Graphics graphics26 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics26, var162, var161, 210, 0, 0, 0);
                                }
                            }

                            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, 240, 52);
                            if (u_i_bF == -1) {
                                if (var129) {
                                    sprite9 = menuSprites[9];
                                    int var164 = -168 + u_i_bE_l;
                                    int var165 = var100;
                                    Graphics graphics27 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics27, var165, var164, 210, 0, 0, 0);
                                }

                                if (var130) {
                                    sprite9 = menuSprites[9];
                                    int var167 = UIfc_u.u_i_d_u + 96 + u_i_bE_l;
                                    int var168 = var95;
                                    Graphics graphics28 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics28, var168, var167, 210, 0, 0, 0);
                                }

                                if (var131) {
                                    sprite9 = menuSprites[9];
                                    int var170 = UIfc_u.u_i_e_u + 96 + u_i_bE_l;
                                    int var171 = var99;
                                    Graphics graphics29 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics29, var171, var170, 210, 0, 0, 0);
                                }

                                if (((var132) != 0)) {
                                    sprite9 = menuSprites[9];
                                    int var173 = UIfc_u.u_i_f_u + 96 + u_i_bE_l;
                                    int var174 = var103;
                                    Graphics graphics30 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics30, var174, var173, 210, 0, 0, 0);
                                }
                            } else if (u_i_bF == 1) {
                                if (((var128) != 0)) {
                                    sprite9 = menuSprites[9];
                                    int var176 = UIfc_u.u_i_d_u + 96 + u_i_bE_l;
                                    int var177 = var98;
                                    Graphics graphics31 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics31, var177, var176, 210, 0, 0, 0);
                                }

                                if (var129) {
                                    sprite9 = menuSprites[9];
                                    int var179 = UIfc_u.u_i_e_u + 96 + u_i_bE_l;
                                    int var180 = var100;
                                    Graphics graphics32 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics32, var180, var179, 210, 0, 0, 0);
                                }

                                if (var130) {
                                    sprite9 = menuSprites[9];
                                    int var182 = UIfc_u.u_i_f_u + 96 + u_i_bE_l;
                                    int var183 = var95;
                                    Graphics graphics33 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics33, var183, var182, 210, 0, 0, 0);
                                }

                                if (var131) {
                                    sprite9 = menuSprites[9];
                                    int var185 = UIfc_u.u_i_g_u + 96 + u_i_bE_l;
                                    int var186 = var99;
                                    Graphics graphics34 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics34, var186, var185, 210, 0, 0, 0);
                                }
                            }
                        }
                    }
                    break;
                case 14:
                    int var188 = var0;
                    if (var0 == 0) {
                        um_o_358(um_g_308());
                        um_p_362(menuSelections[14]);
                        setScreenTitle(32);
                        um_c_260(1, 2);
                        u_z_R = true;
                        u_i_bK = u_i_bL = menuCursor;
                        u_i_bM = 0;
                        um_a_196(u_ai_F);
                        u_i_bE_l = 0;
                        u_i_bF = 1;
                    }

                    if (var188 == 3) {
                        menuSelections[14] = (short)menuCursor;
                    }

                    if (var188 == 1) {
                        int menuCursor2 = menuCursor;
                        int var190 = menuSprites[getDriverPortraitSpriteId(menuCursor)].paletteCount;
                        if (u_i_bE_l == 0) {
                            boolean var191;
                            int var192 = (var191 = um_h_320(menuCursor)) ? 7 : 5;
                            int var193 = var191 ? 7 : 5;
                            um_c_260(var191 ? 1 : -1, 2);
                            if (handleMenuInputWithFlag(var190, var192, var193, true) && u_i_bE_l == 0) {
                                u_i_bt_l = u_i_bL;
                                u_str_g_l = GameEngine.um_b_223(263 + GameEngine.randomRange(0, 7));
                                if (u_z_w_l) {
                                    um_h_319(16);
                                } else {
                                    um_h_319(12);
                                }
                            } else {
                                u_i_bK = u_i_bL;
                                u_i_bL = menuCursor;
                                u_i_bM = menuColumnCursors[menuCursor];
                                if (menuCursor2 != menuCursor) {
                                    u_i_bE_l = 300;
                                }

                                u_i_bF = 1;
                            }

                            boolean var194 = GameEngine.um_d_279(1) || GameEngine.um_d_279(8);
                            boolean var195 = GameEngine.um_d_279(2) || GameEngine.um_d_279(14);
                            boolean var196 = GameEngine.um_d_279(3) || GameEngine.um_d_279(10);
                            boolean var197 = GameEngine.um_d_279(4) || GameEngine.um_d_279(12);
                            boolean var198 = false;
                            int var199 = um_g_308();
                            if (var194 && u_i_bE_l == 0) {
                                menuCursor = (var199 / 2 + menuCursor) % var199;
                            }

                            if (var195 && u_i_bE_l == 0) {
                                menuCursor = (var199 * 3 / 2 + menuCursor) % var199;
                            }

                            if ((menuCursor & 1) == 0) {
                                if (var196 && u_i_bE_l == 0) {
                                    var198 = true;
                                    menuCursor++;
                                }
                            } else if (var197 && u_i_bE_l == 0) {
                                var198 = true;
                                menuCursor--;
                            }

                            if ((var194 || var195 || var198) && u_i_bE_l == 0) {
                                u_z_R = true;
                                u_i_bK = u_i_bL;
                                u_i_bL = menuCursor;
                                u_i_bM = menuColumnCursors[menuCursor];
                                if (menuCursor2 != menuCursor) {
                                    u_i_bE_l = 300;
                                }

                                u_i_bF = 1;
                            }

                            if (!var191) {
                                um_x_385();
                            }
                        } else if ((u_i_bE_l = u_i_bE_l - GameEngine.frameDeltaMs) < 0) {
                            u_i_bE_l = 0;
                        }
                    }

                    if (var188 == 2) {
                        AnimatedSprite sprite10 = menuSprites[4];
                        Graphics graphics35 = GameEngine.graphics;
                        sprite10.um_a_169(graphics35, 0, 0, 0, 0, 0, 0);
                        sprite10 = menuSprites[4];
                        Graphics graphics36 = GameEngine.graphics;
                        sprite10.um_a_169(graphics36, 1, 0, 0, 0, 0, 0);
                        drawTitleBar();
                        sprite10 = menuSprites[7];
                        int var203 = screenBottom - 32;
                        var188 = screenCenterX;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite10.um_a_169(graphics37, 0, var188, var203, 0, 0, 0);
                        um_A_1();
                        if (!um_h_320(menuCursor)) {
                            um_w_382();
                        }
                    }
                    break;
                case 15:
                    int var205 = var0;
                    if (var0 == 0) {
                        um_o_358(4);
                        um_p_362(menuSelections[15]);
                        u_i_bC_l = 0;
                        setScreenTitle(192);
                        um_c_260(1, 2);
                        um_a_196(u_ai_I);
                        u_z_R = true;
                    }

                    if (var205 == 3) {
                        menuSelections[15] = (short)menuCursor;
                        lastMenuState = 15;
                    }

                    if (var205 == 1) {
                        if (u_i_bC_l > 0) {
                            u_i_bC_l--;
                        }

                        if (u_i_bz_l == 0 && !u_z_v_l && u_i_bC_l == 0 && handleMenuInput(1, 7, 3)) {
                            u_z_v_l = true;
                            u_i_bB_l = 4;
                            u_i_bC_l = 8;
                        }

                        if (u_z_v_l) {
                            if (u_i_bC_l == 0) {
                                u_i_bA_l = Math.max(-240, u_i_bA_l - 96);
                            }
                        } else {
                            u_i_bz_l = Math.max(0, u_i_bz_l - 96);
                        }

                        if (u_z_v_l && u_i_bA_l == -240 && u_i_bB_l == 1 && u_ai_H[menuCursor] != -1) {
                            selectedEventCategory = 0 + menuCursor + 2;
                            um_h_319(u_ai_H[menuCursor]);
                        }

                        um_x_385();
                    }

                    if (var205 == 2) {
                        drawMenuList(4, u_ai_G);
                        um_w_382();
                    }
                    break;
                case 16:
                    um_v_381(var0);
                    break;
                case 17:
                    int var206 = var0;
                    if (var0 == 0) {
                        um_o_358(5);
                        um_p_362(menuSelections[17]);
                        u_z_w_l = false;
                        setScreenTitle(150);
                        um_c_260(1, 2);
                        um_a_196(u_ai_L);
                        u_z_R = true;
                        u_i_bC_l = 0;
                        um_u_376();
                    }

                    if (var206 == 3) {
                        menuSelections[17] = (short)menuCursor;
                        lastMenuState = 17;
                    }

                    if (var206 == 1) {
                        if (u_i_bC_l > 0) {
                            u_i_bC_l--;
                        }

                        if (u_i_bz_l == 0 && !u_z_v_l && u_i_bC_l == 0) {
                            if (handleMenuInput(1, 3, 3)) {
                                u_z_v_l = true;
                                u_i_bB_l = 5;
                                u_i_bC_l = 8;
                            }

                            if (GameEngine.um_c_258(19)) {
                                um_l_343();
                                um_l_343();
                                um_h_319(6);
                            }
                        }

                        if (u_z_v_l) {
                            if (u_i_bC_l == 0) {
                                u_i_bA_l = Math.max(-240, u_i_bA_l - 96);
                            }
                        } else {
                            u_i_bz_l = Math.max(0, u_i_bz_l - 96);
                        }

                        if (u_z_v_l && u_i_bA_l == -240 && u_i_bB_l == 1 && u_ai_K[menuCursor] != -1) {
                            if (menuCursor == 1) {
                                selectedEventCategory = 0;
                            } else if (menuCursor == 2) {
                                selectedEventCategory = 1;
                            } else if (menuCursor == 0) {
                                selectedEventCategory = 0;
                                u_z_w_l = true;
                            }

                            if (menuCursor != 4) {
                                um_h_319(u_ai_K[menuCursor]);
                            } else {
                                um_R_47();
                                um_b_227(2, 41);
                                um_h_319(4);
                            }
                        }

                        um_x_385();
                        um_f_304(um_m_349(GameEngine.frameDeltaMs));
                    }

                    if (var206 == 2) {
                        drawMenuList(5, u_ai_J);
                        um_w_382();
                    }
                    break;
                case 18:
                    stateClassSelect(var0);
                    break;
                case 30:
                    um_w_384(var0);
                    break;
                case 31:
                    um_x_387(var0);
                    break;
                case 32:
                    stateAbout(var0);
                    break;
                case 33:
                    int var207 = var0;
                    if (var0 == 0) {
                        setPopupTitle(0);
                        if (!u_z_w_l && selectedEventCategory != 6) {
                            um_a_127(1, u_ai_T);
                            um_o_358(6);
                        } else {
                            um_a_127(1, u_ai_V);
                            um_o_358(5);
                        }

                        um_p_362(u_i_bP);
                        u_i_bQ = getStackedState(stateStackDepth - 1);
                        um_c_260(1, 2);
                        u_z_R = true;
                        um_q_364();
                        redrawFrameCounter = 12;
                    }

                    if (var207 == 3) {
                        if (nextGameState == 42 && !isRaceFinished) {
                            u_z_e_l = false;
                        }

                        u_z_R = true;
                        u_i_bP = menuCursor;
                    }

                    if (var207 == 1) {
                        if (musicRestartCountdown > -5) {
                            musicRestartCountdown += -1;
                            u_z_R = true;
                        }

                        if (um_e_295(0)) {
                            um_a_74(0);
                        }

                        if (um_c_253()) {
                            u_z_R = true;
                            break;
                        }

                        um_X_59();
                        if (handleMenuInput(1, 7, 7)) {
                            if (menuCursor == 0) {
                                um_l_343();
                            } else if (u_ai_U[menuCursor] != -1) {
                                if (!u_z_w_l && selectedEventCategory != 6) {
                                    um_h_319(u_ai_U[menuCursor]);
                                } else {
                                    um_h_319(u_ai_W[menuCursor]);
                                }
                            }

                            u_i_bP = menuCursor;
                        }
                    }

                    boolean var208;
                    if (var207 == 2 && (var208 = u_z_R | GameEngine.hasJustResumed)) {
                        switch (u_i_bQ) {
                            case 41:
                                um_Z_63();
                                break;
                            case 42:
                            case 43:
                                um_r_367();
                        }

                        um_b_230(menuCursor, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                    }
                    break;
                case 34:
                    stateInGameOptions(var0);
                    break;
                case 35:
                    um_z_393(var0);
                    break;
                case 36:
                    um_B_6(var0);
                    break;
                case 37:
                    stateRatePrompt(var0);
                    break;
                case 38:
                    um_C_9(var0);
                    break;
                case 39:
                    um_D_12(var0);
                    break;
                case 40:
                    um_E_15(var0);
                    break;
                case 41:
                    um_F_18(var0);
                    break;
                case 42:
                    um_G_21(var0);
                    break;
                case 43:
                    um_I_27(var0);
                    break;
                case 45:
                    int var209 = var0;
                    if (var0 == 0) {
                        um_q_366(2);
                        um_r_369(0);
                        setPopupTitle(26);
                        um_a_127(2, u_ai_D);
                        um_c_260(1, 2);
                        u_z_R = true;
                    }

                    if (var209 == 4) {
                        um_r_369(0);
                    }

                    if (var209 == 5) {
                        um_r_369(0);
                    }

                    if (var209 == 1) {
                        if (GameEngine.hasJustResumed || hasBeenPaused) {
                            um_r_369(0);
                            hasBeenPaused = false;
                        }

                        if (handlePopupNavigation(7, 7)) {
                            um_l_343();
                            um_R_48(3);
                            km_B_5();
                            if (popupSelection == 0) {
                                pushOrRewindToState(17);
                            } else {
                                um_R_47();
                                um_b_227(2, 41);
                                um_h_319(4);
                            }
                        }
                    }

                    boolean var210;
                    if (var209 == 2 && (var210 = u_z_R | GameEngine.hasJustResumed)) {
                        AnimatedSprite sprite11 = menuSprites[4];
                        Graphics graphics38 = GameEngine.graphics;
                        sprite11.um_a_169(graphics38, 0, 0, 0, 0, 0, 0);
                        sprite11 = menuSprites[4];
                        Graphics graphics39 = GameEngine.graphics;
                        sprite11.um_a_169(graphics39, 1, 0, 0, 0, 0, 0);
                        sprite11 = menuSprites[7];
                        int var214 = screenBottom - 32;
                        int screenCenterX5 = screenCenterX;
                        graphics38 = GameEngine.graphics;
                        sprite11.um_a_169(graphics38, 0, screenCenterX5, var214, 0, 0, 0);
                        um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
                    }
                    break;
                case 46:
                    um_K_33(var0);
            }

            switch (gameState) {
                case 5:
                case 6:
                case 7:
                case 10:
                case 12:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 30:
                case 31:
                case 32:
                    if ((gameState != 7 || !u_z_e_l) && var0 == 1) {
                        if (redrawFrameCounter == 0) {
                            playSound(0, 9, true);
                            redrawFrameCounter = -1;
                        } else if (redrawFrameCounter > 0) {
                            redrawFrameCounter--;
                        }
                    }
                case 8:
                case 9:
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
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 40:
                default:
                    break;
                case 39:
                case 41:
                case 42:
                    if (var0 == 0) {
                        u_z_T = false;
                        u_i_aA_l = 0;
                    }

                    if (var0 == 1) {
                        boolean var216 = playerRacer.powerState != 32;
                        if (redrawFrameCounter == 0 && !isRaceFinished) {
                            if (var216) {
                                playSound(0, u_i_az_l, false);
                            } else {
                                playSound(0, 8, true);
                            }

                            redrawFrameCounter = -1;
                        } else {
                            if (redrawFrameCounter > 0) {
                                redrawFrameCounter--;
                            }

                            if (redrawFrameCounter < 0) {
                                if (u_z_T) {
                                    if (-u_j_e + System.currentTimeMillis() >= 30000L) {
                                        u_z_T = false;
                                        u_i_aA_l = -1;
                                        u_j_e = 0L;
                                    }
                                } else if (var216 && !isRaceFinished) {
                                    um_e_297(0, u_i_az_l);
                                }
                            }
                        }
                    }
            }

            u_i_ax_l++;
        }
    }

    public final void um_a_66() {
        if (gameState == 42 || gameState == 41) {
            musicRestartCountdown = 5;
        }

        super.um_a_66();
        System.gc();
        hasBeenPaused = true;

        try {
            um_q_364();
            um_g_311(5);
            SoundManager.um_d_278(0);
        } catch (Exception e) {
        }
    }

    public final void um_b_219() {
        super.um_b_219();
        GameEngine.hasJustResumed = true;
        redrawFrameCounter = 12;
        u_i_bP = 0;

        try {
            System.gc();
            um_g_311(4);
        } catch (Exception e) {
        }
    }

    private static void um_h_319(int var0) {
        if (stateStackDepth < 32) {
            um_f_303(var0);
            stateStack[stateStackDepth++] = var0;
        }
    }

    private static void um_l_343() {
        if (stateStackDepth > 0) {
            um_f_303(stateStack[--stateStackDepth - 1]);
        }
    }

    private static void pushOrRewindToState(int var0) {
        int stateStackDepth2 = stateStackDepth;
        boolean var2 = false;

        for (int var3 = stateStackDepth2; var3 > 1; var3--) {
            if (var0 == stateStack[var3 - 2]) {
                var2 = true;
                stateStackDepth = var3;
                break;
            }
        }

        if (var2) {
            um_l_343();
        } else {
            um_h_319(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? stateStack[var0 - 1] : 0;
    }

    private static void um_b_227(int var0, int var1) {
        pendingLoadFlags = var0;
        stateAfterLoading = var1;
    }

    private static int getLoadStepCount(int var0) {
        if ((var0 & 2) != 0) {
            return 32;
        } else if ((var0 & 4) != 0) {
            return 18;
        } else {
            return (var0 & 8) != 0 ? 32 : 0;
        }
    }

    private static AnimatedSprite loadSpriteImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        var4 = var4;
        var3 = var3;
        short var5 = 255;
        var1 = var1;
        var0 = var0;
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_189(GameEngine.um_a_76(var0), 0);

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
                    sprite.um_a_86(var7, 0, -1, -1);
                }
            }
        }

        if (var1 == 0 && var3) {
            sprite.um_a_86(0, 0, -1, -1);
        }

        if (var3 && var4) {
            sprite.um_a_182(true);
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_224(28);
            SoundManager.setMasterVolume(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        u_az_c[var0 << 2] = true;
        u_az_c[(var0 << 2) + 1] = var1;
        u_az_c[(var0 << 2) + 2] = var2;
    }

    private static void um_j_334(int var0) {
        if (var0 >= 0) {
            u_az_a_l[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            var1 = (var1 = 1 | (var2 ? 65536 : 0)) | (var3 ? 131072 : 0);
            u_az_a_l[var0] = true;
            u_ai_aX[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_189(GameEngine.um_a_76(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_86(var5, 0, -1, -1);
            }

            sprite.um_a_182(true);
        }

        return sprite;
    }

    private static void um_a_122(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void um_k_340(int var0) {
        menuSprites[var0].um_a_86(0, 0, -1, -1);
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_182(true);
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].um_a_66();
            }

            menuSprites[var0] = null;
        }
    }

    private static void um_m_350(int var0) {
        if (var0 >= 0) {
            u_az_b_l[var0] = true;
        }
    }

    private static void um_n_354(int var0) throws Exception {
        SoundManager.um_a_158("/8", var0, var0 >= 12);
    }

    private static void um_c_260(int var0, int var1) {
        leftSoftKeyId = var0;
        rightSoftKeyId = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? softKeyLabels[var0] : null;
    }

    private static void um_o_358(int var0) {
        if (menuColumnCursors == null) {
            menuColumnCursors = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                menuColumnCursors[var1] = 0;
            }
        }

        u_i_bB_l = var0;
        menuCursor = 0;
        menuItemCount = var0;
        u_i_bz_l = GameEngine.canvasWidth;
        u_i_bA_l = 0;
        u_z_v_l = false;
    }

    private static void um_p_362(int var0) {
        if (var0 >= menuItemCount && menuItemCount != 0) {
            var0 %= menuItemCount;
        }

        menuCursor = var0;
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
        var5 = GameEngine.um_c_251();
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

        var4 = GameEngine.um_b_225(18) || GameEngine.um_b_225(5) || GameEngine.um_b_225(11);
        boolean var6 = false;
        if ((var2 & 1) != 0) {
            if (var4 || var5 != 1 && var5 != 8) {
                if (var4 || var5 != 2 && var5 != 14) {
                    if (var4 || var5 != 3 && var5 != 10) {
                        if (!var4 && (var5 == 4 || var5 == 12) && var0 > 1) {
                            menuColumnCursors[menuCursor] = (short)((menuColumnCursors[menuCursor] + 1) % var0);
                            var6 = true;
                        }
                    } else if (var0 > 1) {
                        menuColumnCursors[menuCursor] = (short)((menuColumnCursors[menuCursor] - 1 + var0) % var0);
                        var6 = true;
                    }
                } else if (menuItemCount > 1) {
                    var0 = menuCursor;

                    do {
                        menuCursor = (menuCursor + 1) % menuItemCount;
                    } while ((var1 & 1 << menuCursor) == 0 && menuCursor != var0);

                    if (var0 != menuCursor) {
                        var6 = true;
                    }
                }
            } else {
                var0 = menuCursor;

                do {
                    menuCursor = (menuCursor - 1 + menuItemCount) % menuItemCount;
                } while ((var1 & 1 << menuCursor) == 0 && menuCursor != var0);

                if (var0 != menuCursor) {
                    var6 = true;
                }
            }

            if (var6) {
                u_z_R = true;
                u_i_bx_l = 240;
                u_i_bD_l = 0;
                u_i_bN = 75;
            }
        }

        if ((var2 & 2) == 0 || var5 != 18 && var5 != 5 && var5 != 11) {
            if ((var2 & 4) != 0 && var5 == 19) {
                um_l_343();
                u_i_bD_l = 0;
            }

            return false;
        } else {
            if ((var3 & 2) != 0 && gameState != 30 && gameState != 34) {
                um_a_110(2, 25, false, 0);
            }

            u_i_bD_l = 0;
            return true;
        }
    }

    private static void um_q_366(int var0) {
        popupSelection = 0;
        popupItemCount = var0;
    }

    private static void um_a_127(int var0, int[] ints) {
        u_i_cv = var0;
        u_ai_af = ints;
    }

    private static void um_r_369(int var0) {
        popupSelection = 0;
        u_z_R = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return handlePopupInput(var0, var1, false);
    }

    private static boolean handlePopupInput(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        var2 = GameEngine.um_c_251();
        boolean var3 = GameEngine.um_b_225(18) || GameEngine.um_b_225(5) || GameEngine.um_b_225(11);
        boolean var4 = false;
        if ((var0 & 1) != 0) {
            if (var3 || var2 != 1 && var2 != 8) {
                if (!var3 && (var2 == 2 || var2 == 14) && popupItemCount > 1) {
                    popupSelection = (popupSelection + 1) % popupItemCount;
                    var4 = true;
                }
            } else if (popupItemCount > 1) {
                popupSelection = (popupSelection - 1 + popupItemCount) % popupItemCount;
                var4 = true;
            }

            if (var4) {
                u_z_R = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11) {
            if ((var0 & 4) != 0 && var2 == 19) {
                um_l_343();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_110(2, 25, false, 0);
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

    private static void um_n_352() throws Exception {
        if (stopAndGoBestScores != null) {
            byte[] bytes;
            (bytes = new byte[(stopAndGoBestScores.length << 2) + (lastButNotLeastBestScores.length << 2) + 1])[0] = (byte)(
                stopAndGoBestScores.length + lastButNotLeastBestScores.length
            );

            for (int var1 = 0; var1 < stopAndGoBestScores.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), stopAndGoBestScores[var1]);
            }

            for (int var2 = 0; var2 < lastButNotLeastBestScores.length; var2++) {
                writeIntLE(bytes, 1 + (var2 << 2) + (stopAndGoBestScores.length << 2), lastButNotLeastBestScores[var2]);
            }

            GameEngine.um_a_163("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void um_o_356() throws Exception {
        if (timeAttackBestTimes != null) {
            byte[] bytes;
            (bytes = new byte[(timeAttackBestTimes.length << 2) + 1])[0] = (byte)timeAttackBestTimes.length;

            for (int var1 = 0; var1 < timeAttackBestTimes.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), timeAttackBestTimes[var1]);
            }

            GameEngine.um_a_163("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void km_B_5() throws Exception {
        byte[] bytes;
        (bytes = new byte[KIfc_aa.k_i_c])[0] = (byte)KIfc_aa.k_i_c;
        bytes[1] = (byte)unusedSavedByte1;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)u_i_du;
        bytes[15] = (byte)u_i_dv;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_Y ? 1 : 0);
        writeIntLE(bytes, 19, unlockedCupFlags);

        for (int var1 = 0; var1 < 8; var1++) {
            writeIntLE(bytes, 23 + (var1 << 2), unusedSavedInts[var1]);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            writeIntLE(bytes, 55 + (var2 << 2), cupMedalFlags[var2]);
        }

        writeIntLE(bytes, KIfc_aa.k_i_a, newCupFlags);
        bytes[KIfc_aa.k_i_b] = (byte)(k_z_K ? 1 : 0);
        GameEngine.um_a_163("Sonic_Racing", bytes);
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

    private static boolean um_e_295(int var0) {
        if (isSoundEnabled) {
            try {
                return SoundManager.um_a_75(var0);
            } catch (Exception e) {
            }
        }

        return false;
    }

    private static void um_d_281(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        if (isSoundEnabled) {
            try {
                SoundManager.postPrepare(var0, var1, 0);
                return;
            } catch (Exception e) {
            }
        }
    }

    static void playSound(int var0, int var1, boolean var2) {
        um_a_110(var0, var1, var2, 0);
    }

    static void um_a_110(int var0, int var1, boolean var2, int var3) {
        var0 = var0;
        switch (var1) {
            case 14:
            case 16:
            case 20:
            case 21:
            case 22:
                var0 = 1;
            case 15:
            case 17:
            case 18:
            case 19:
        }

        if (isSoundEnabled) {
            if (redrawFrameCounter <= 0 || var0 != 0) {
                if (!u_z_T || var0 != 0 || var1 == 9 || var1 == 8 || var1 == 10 || var1 == 11) {
                    try {
                        SoundManager.um_a_90(var0, var1, var2 ? 0 : 1, 100, var3);
                    } catch (Exception e) {
                    }
                }
            }
        }
    }

    static void um_a_74(int var0) {
        try {
            SoundManager.um_e_294(var0);
        } catch (Exception e) {
        }
    }

    private static void um_q_364() {
        um_a_74(0);
        um_a_74(1);
        if (um_b_221(2) != 25) {
            um_a_74(2);
        }
    }

    static int um_b_221(int var0) {
        return isSoundEnabled ? SoundManager.getChannelSoundId(var0) : -1;
    }

    private static void um_e_297(int var0, int var1) {
        if ((musicStartDelay = musicStartDelay - GameEngine.frameDeltaMs) <= 0 && !u_z_T && isSoundEnabled) {
            if (!um_e_295(0) && redrawFrameCounter < 0) {
                if (++u_i_aA_l > 1) {
                    u_z_T = true;
                    u_j_e = System.currentTimeMillis();
                    return;
                }

                boolean var2 = false;
                var1 = var1;
                boolean var3 = false;
                um_a_110(0, var1, var2, 0);
            }
        }
    }

    private static void um_r_367() {
        um_a_182(false);
        drawWeatherType1();
        if (!isRaceFinished) {
            um_ac_209();
            if (selectedEventCategory == 6) {
                um_S_49();
            }
        }

        if (isRaceFinished) {
            if (u_z_F && um_a_67()) {
                u_aoq_c[2].um_a_74(0);
                AnimatedSprite sprite = u_aoq_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_223(50);
                int var3 = GameEngine.canvasWidth >> 1;
                int var4 = GameEngine.canvasHeight - 14;
                int var5 = var3;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var5, var4, 3, true);
            }

            byte var8 = 0;
            switch (raceEventType[var8]) {
                case 0:
                case 5:
                    u_on_a.um_a_66();
                    if (u_z_F) {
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
                    if (u_z_E) {
                        if (u_z_U) {
                            u_on_a.um_a_66();
                            if (u_z_F) {
                                AnimatedSprite sprite3 = menuSprites[14];
                                int var15 = 14 + playerRacer.racePosition;
                                int var16 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var17 = RaceHudLayout.LOSE_PICTURE_X;
                                int var18 = var15;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_169(graphics3, var18, var17, var16, 0, 0, 0);
                            }
                        } else {
                            u_on_a.um_a_66();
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

    private static void um_s_370() {
        u_i_aA_l = 0;
        u_j_e = 0L;
        u_z_T = false;
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        showOnDisplay();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        u_i_dI = 0;
        byte var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        lapCount = ints[raceVariantIndex[var0]][5];
        var0 = 0;
        if (raceEventType[var0] == 0 && !u_z_w_l) {
            lapCount = menuSelections[13] + 1;
        }

        u_ai_s = new int[racers.length];
        u_ai_aZ = new int[lapCount];
        u_i_fh = 0;
        u_i_fi = 0;
        u_z_V = true;
        var0 = 0;
        u_i_fj = um_m_349(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_W = false;
        isRaceFinished = false;
        isStopAndGoPenaltyActive = false;
        var0 = 0;
        switch (raceEventType[var0]) {
            case 0:
            case 2:
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_M_l = ints[raceVariantIndex[var0]][1];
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
                    timeAttackMedalTimes[var2] = timeAttackBestTimes[menuSelections[12] * 3 + var2];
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
                um_m_351(0, um_m_349(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = stopAndGoBestScores[menuSelections[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_bX = stopAndGoBestScore;
                    hasNoRecordYet = false;
                }
                break;
            case 5:
                lastButNotLeastScore = 0;
                lastButNotLeastTickMs = System.currentTimeMillis();
                if ((lastButNotLeastBestScore = lastButNotLeastBestScores[menuSelections[12]]) == 0) {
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
                u_ai_ah = new int[3];

                for (int var7 = 0; var7 < u_ai_ah.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ah[var7] = um_m_349(ints4[raceVariantIndex[var0]][var7 + 1]);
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
                u_ai_ag = new int[3];

                for (int var11 = 0; var11 < u_ai_ag.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ag[var11] = um_m_349(ints6[raceVariantIndex[var0]][var11 + 1]);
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
                    medalTimesEvent9[var15] = um_m_349(ints8[raceVariantIndex[var0]][var15 + 1]);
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
                    medalTimesEvent10[var17] = um_m_349(ints9[raceVariantIndex[var0]][var17 + 1]);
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
        u_i_eQ = 0;
        u_i_eR = -1;
        u_j_d = -1L;
        u_i_ay_l = 50 + (menuSelections[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_ay_l / 100;
        RaceEntity.aiSlowMinSpeed = um_b_229(RaceEntity.AI_SLOW_MIN_SPEED_EASY, RaceEntity.AI_SLOW_MIN_SPEED_HARD, var25);
        RaceEntity.aiFastMinSpeed = um_b_229(RaceEntity.AI_FAST_MIN_SPEED_EASY, RaceEntity.AI_FAST_MIN_SPEED_HARD, var25);
        RaceEntity.aiCatchUpMinSpeed = um_b_229(RaceEntity.AI_CATCH_UP_MIN_SPEED_EASY, RaceEntity.AI_CATCH_UP_MIN_SPEED_HARD, var25);
        um_S_50(1);
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.u_i_G = 0;
        RaceEntity.u_i_C = 0;
        um_aa_207();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        u_z_D = false;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eF = 0;
        u_i_eH = 0;
        u_i_eI = 0;
        u_i_ex = 0;
        randomizeSpeedLines();
        RaceEntity.um_c_252();
        RaceEntity.resetDustPuffs();
        um_Y_61();
        u_i_ax_l = 0;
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
        u_z_O = true;
        u_i_V_l = 0;
        if (u_aas_f == null) {
            u_aas_f = new short[4][4];
        }

        for (int var28 = 0; var28 < u_aas_f.length; var28++) {
            u_aas_f[var28][0] = 0;
            u_aas_f[var28][1] = 0;
            u_aas_f[var28][2] = 0;
            u_aas_f[var28][3] = 0;
        }

        u_as_l = new short[segmentCount << 3];
        u_ab_q = new byte[segmentCount << 2];
        u_ab_p = new byte[segmentCount * 3];
        u_ai_aw = new int[128];
        u_ai_ax = new int[64];
        um_a_182(false);
        um_P_43();
        int var29 = 0;
        int var30 = 0;
        var0 = 0;
        switch (raceEventType[var0]) {
            case 0:
                var29 = 0;
                var30 = 1114159;
                var30 = 1114159 | 524288;
                break;
            case 1:
                var29 = 4;
                var30 = 1640486;
                break;
            case 2:
                var29 = 1;
                var30 = 1049126;
                break;
            case 3:
                var29 = 5;
                var30 = 1642630;
                break;
            case 4:
                var29 = 9;
                var30 = 1703968;
                break;
            case 5:
                var29 = 10;
                var30 = 1900591;
                break;
            case 6:
                var29 = 0;
                var30 = 1114159;
                var30 = 1114159 | 524288;
                break;
            case 7:
                var29 = 3;
                var30 = 1115206;
                break;
            case 8:
                var29 = 2;
                var30 = 1114438;
                break;
            case 9:
                var29 = 6;
                var30 = 73798;
                break;
            case 10:
                var29 = 7;
                var30 = 16384;
                break;
            case 11:
                var29 = 8;
                var30 = 1146886;
                break;
            case 12:
                var29 = 11;
                var30 = 65583;
        }

        var30 = var30;
        u_i_dw = var29;
        u_i_dx = var30;
        um_X_60(0);
        AnimatedSprite sprite = u_aoq_c[2];
        String text = GameEngine.um_b_223(30);
        sprite.um_a_164(text, null);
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
                label123:
                if (shorts[raceVariantIndex[var0]].length > 0) {
                    if (u_ai_au != null) {
                        int length = u_ai_au.length;
                        var0 = 0;
                        short[][] shorts2 = u_aaas_a[raceTrackIndex[var0]];
                        var0 = 0;
                        if (length == shorts2[raceVariantIndex[var0]].length * 3) {
                            var29 = 0;

                            while (true) {
                                if (var29 >= u_ai_au.length) {
                                    break label123;
                                }

                                u_ai_au[var29] = 0;
                                var29++;
                            }
                        }
                    }

                    u_ai_au = null;
                    var0 = 0;
                    shorts = u_aaas_a[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_au = new int[shorts[raceVariantIndex[var0]].length * 3];
                }
            }
        }

        u_i_dC = -1;
        u_i_dE = -1;
        u_i_dD = 0;
        u_i_dF = 0;
    }

    public static void showOnDisplay() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            byte var1 = 0;
            if (raceTrackIndex[var1] != 4) {
                u_ai_p[var0] = 0;
            }

            u_ab_c[var0] = 0;
            u_ab_d[var0] = 0;
        }
    }

    private static void km_H_29() {
        if (u_z_q_l) {
            Font defaultFont = Font.getDefaultFont();
            GameEngine.graphics.setFont(defaultFont);
            int var1;
            if ((var1 = (int)(System.currentTimeMillis() - u_j_a_l)) <= 0) {
                var1 = 1;
            }

            int var2 = 100000 / var1;
            u_i_bs_l++;
            int var3;
            if ((var3 = (int)(System.currentTimeMillis() - u_j_b)) <= 0) {
                var3 = 1;
            }

            int var4 = u_i_bs_l * 100000 / var3;
            GameEngine.graphics.setColor(0);
            int canvasWidth = GameEngine.canvasWidth;
            int font = GameEngine.graphics.getFont().getHeight();
            int var7 = canvasWidth;
            GameEngine.um_c_270(GameEngine.graphics, 0, 0, var7, font);
            var7 = 16777215;
            GameEngine.graphics.setColor(var7);
            GameEngine.um_a_157("Fps: " + var2 / 100 + "." + var2 % 100 + " - Avg fps: " + var4 / 100 + "." + var4 % 100, 0, 0, 20);
            u_j_a_l = System.currentTimeMillis();
        }
    }

    private static void um_u_376() {
        int var0 = u_i_bw_l;
        byte var1 = -1;
        u_i_bv_l = var0 << 1;
        u_z_r_l = true;
        u_i_bu_l = var0;
    }

    private static boolean um_a_67() {
        if (u_z_r_l) {
            return u_i_bv_l > u_i_bu_l;
        } else {
            return u_i_bv_l > 0 ? u_i_bv_l / u_i_bu_l % 2 == 0 : false;
        }
    }

    private static boolean um_f_304(int var0) {
        if ((u_i_bv_l -= var0) < 0) {
            if (!u_z_r_l) {
                u_i_bv_l = 0;
                return true;
            }

            u_i_bv_l = u_i_bv_l + (u_i_bu_l << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b_l = GameEngine.um_b_223(var0);
        AnimatedSprite sprite = u_aoq_c[0];
        String text = u_str_b_l;
        sprite.um_a_164(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c_l != u_str_b_l) {
            u_str_c_l = u_str_b_l;
        }

        GameEngine.graphics.setClip(0, 0, 240, 320);
        int screenCenterX2 = screenCenterX;
        AnimatedSprite sprite = menuSprites[7];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, 0, screenCenterX2, 0, 0, 0, 0);
        u_aoq_c[0].um_a_74(0);
        sprite = u_aoq_c[0];
        String text = u_str_c_l;
        sprite.um_a_164(text, null);
        sprite = u_aoq_c[0];
        int var4 = screenCenterX2 + -4;
        String text2 = u_str_c_l;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_172(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_196(int[] ints) {
        u_ai_y = ints;
        u_ai_z = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_y.length; var1++) {
            AnimatedSprite sprite = u_aoq_c[2];
            String text = GameEngine.um_b_223(u_ai_y[var1]);
            sprite.um_a_164(text, null);
            u_ai_z[var1] = AnimatedSprite.textWidth;
        }

        u_i_bx_l = 240;
    }

    private static void um_w_382() {
        u_aoq_c[2].um_a_74(1);
        AnimatedSprite sprite = u_aoq_c[2];
        String text = GameEngine.um_b_223(u_ai_y[menuCursor]);
        sprite.um_a_164(text, null);
        sprite = u_aoq_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_223(u_ai_y[menuCursor]);
        int var4 = u_i_by_l;
        int var5 = u_i_bx_l;
        String text3 = text2;
        Graphics g = graphics;
        sprite.um_a_172(g, text3, var5, var4, 0, true);
    }

    private static void um_x_385() {
        if (-(u_i_bx_l -= 4) > u_ai_z[menuCursor]) {
            u_i_bx_l = 240;
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = u_aoq_c[2];
                String text = GameEngine.um_b_223(ints[var1][var2]);
                sprite.um_a_164(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bx_l = 240;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_by_l - 3, screenWidth, 3);
        u_aoq_c[2].um_a_74(1);
        AnimatedSprite sprite = u_aoq_c[2];
        String text = GameEngine.um_b_223(u_aai_c[0][var1]);
        sprite.um_a_164(text, null);
        sprite = u_aoq_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_223(u_aai_c[0][var1]);
        int var6 = u_i_by_l;
        int var7 = u_i_bx_l;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_172(g, text, var7, var6, 0, true);
    }

    private static void um_g_314(int var0, int var1) {
        if (-(u_i_bx_l -= 4) > u_aai_d[0][var1]) {
            u_i_bx_l = 240;
        }
    }

    private static void um_y_388() {
        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
            GameEngine.um_a_151("/9");
            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
            GameEngine.um_i_325();
        }

        u_ai_r = AnimatedSprite.u_ai_a_q;
        GameEngine.um_a_154(u_str_k, 0);
        (softKeyLabels = new String[4])[0] = GameEngine.um_b_223(1);
        softKeyLabels[1] = GameEngine.um_b_223(0);
        softKeyLabels[2] = GameEngine.um_b_223(2);
        softKeyLabels[3] = GameEngine.um_b_223(5);
        if (u_aoq_c[0] == null) {
            GameEngine.um_a_151("/4");
            u_aoq_c[0] = loadSpriteImpl(0, 15, 255, false, false);
            u_aoq_c[2] = loadSpriteImpl(2, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.um_a_71(3);
            u_aoq_c[0].um_a_205(shorts);
            shorts = (short[])GameEngine.um_a_71(5);
            u_aoq_c[2].um_a_205(shorts);
            GameEngine.um_i_325();
        }

        GameEngine.um_a_151("/8");

        try {
            um_n_354(25);
        } catch (Exception e) {
            e.printStackTrace();
        }

        GameEngine.um_i_325();
    }

    private static void um_t_375(int var0) throws Exception {
        if (var0 == 0) {
            for (int var1 = 0; var1 < 3; var1++) {
                try {
                    um_a_74(0);
                } catch (Exception e) {
                }

                try {
                    SoundManager.um_d_278(0);
                } catch (Exception e2) {
                }

                try {
                    Thread.sleep(10L);
                } catch (Exception e3) {
                }
            }

            u_aoq_c[2].um_c_252();
            um_c_260(-1, -1);
            if ((pendingLoadFlags & 8) != 0) {
                GameEngine.um_j_332();
                GameEngine.um_a_154(u_str_k, 2);
                GameEngine.um_i_325();
                if (u_z_w_l) {
                    um_b_240(u_aai_g[menuSelections[16]][u_i_bG], true);
                } else if (u_i_bR > 0) {
                    um_b_240(u_i_bR, false);
                }
            }

            GameEngine.um_a_151("/9");
            if (menuSprites[26] == null) {
                um_a_122(26, true);
            }

            if (menuSprites[7] == null) {
                um_a_122(7, true);
            }

            if (menuSprites[4] == null) {
                um_a_122(4, true);
            }

            if ((pendingLoadFlags & 2) != 0 || (pendingLoadFlags & 8) != 0) {
                unloadMenuSprite(9);
                um_a_122(9, false);
                int[] ints = AnimatedSprite.um_a_128(4, (int[])menuSprites[9].um_a_71(0));
                menuSprites[9].um_a_127(1, ints);
                menuSprites[9].paletteCount++;
            }

            GameEngine.um_i_325();
            u_ai_r = AnimatedSprite.u_ai_a_q;
            if (u_aoq_c[0] == null) {
                GameEngine.um_a_151("/4");
                u_aoq_c[0] = loadSpriteImpl(0, 15, 255, false, false);
                short[] shorts = (short[])GameEngine.um_a_71(3);
                u_aoq_c[0].um_a_205(shorts);
                GameEngine.um_i_325();
            }

            GameEngine.um_j_332();
            GameEngine.um_a_154(u_str_k, 1);
            u_str_d_l = GameEngine.um_b_223(0);
            u_str_e_l = GameEngine.um_b_223(1);
            GameEngine.um_i_325();
            int pendingLoadFlags2 = pendingLoadFlags;
            isLoadingDone = false;
            loadProgress = 0;
            loadStep = 0;
            loadSubIndex = 0;
            loadJobFlags = pendingLoadFlags2;
            loadStepCount = getLoadStepCount(pendingLoadFlags2);
            int loadJobFlags2 = loadJobFlags;
            loadProgressTotal = (loadJobFlags & 2) != 0 ? 287 : ((loadJobFlags2 & 4) != 0 ? 210 : ((loadJobFlags2 & 8) != 0 ? 287 : 0));
            um_u_376();
            u_z_R = true;
            redrawFrameCounter = 12;
        }

        if (var0 == 3) {
            unloadMenuSprite(26);
            pendingLoadFlags = 0;
            u_str_d_l = null;
            u_str_e_l = null;
            System.gc();
        }

        if (var0 == 1) {
            if ((loadJobFlags & 2) != 0) {
                um_c_271(false);
            } else if ((loadJobFlags & 8) != 0) {
                um_c_271(true);
            } else if ((loadJobFlags & 4) != 0) {
                switch (loadStep) {
                    case 0:
                        um_d_290(true);
                        GameEngine.mapKey(false, 50, 8);
                        GameEngine.mapKey(false, 52, 10);
                        GameEngine.mapKey(false, 54, 12);
                        GameEngine.mapKey(false, 56, 14);
                        GameEngine.mapKey(false, 53, 11);
                        break;
                    case 1:
                        GameEngine.um_a_154(u_str_k, 2);
                        GameEngine.um_a_151("/6");
                        GameEngine.um_x_386(0);
                        int var9;
                        u_aas_a = new short[var9 = GameEngine.readByte() & 0xFF][];
                        u_as_d = new short[var9];
                        u_as_e = new short[var9 + 1];
                        u_aaab_a = new byte[var9][][];

                        for (int var10 = 0; var10 < var9; var10++) {
                            for (int var11 = 0; var11 < 1; var11++) {
                                u_as_d[var10 + var11] = (short)GameEngine.readShortLE();
                            }
                        }

                        for (int var12 = 0; var12 < var9; var12++) {
                            int var13 = GameEngine.readByte() & 0xFF;
                            u_aas_a[var12] = new short[var13 * 10];
                            u_as_e[var12] = (short)var13;
                            u_aaab_a[var12] = new byte[var13][];

                            for (int var14 = 0; var14 < u_aas_a[var12].length; var14++) {
                                if (var14 % 10 == 9) {
                                    u_aas_a[var12][var14] = (short)GameEngine.readShortLE();
                                } else {
                                    u_aas_a[var12][var14] = (short)(GameEngine.readByte() & 0xFF);
                                }
                            }
                        }

                        for (int var15 = 0; var15 < var9; var15++) {
                            u_as_e[var9] = (short)(u_as_e[var9] + u_as_e[var15]);
                        }

                        for (int var16 = 0; var16 < var9; var16++) {
                            for (int var17 = 0; var17 < u_aaab_a[var16].length; var17++) {
                                int var18 = GameEngine.readByte() & 0xFF;
                                u_aaab_a[var16][var17] = new byte[var18];

                                for (int var19 = 0; var19 < var18; var19++) {
                                    u_aaab_a[var16][var17][var19] = (byte)GameEngine.readByte();
                                }
                            }
                        }

                        u_as_f = new short[(GameEngine.readByte() & 0xFF) << 3];

                        for (int var20 = 0; var20 < u_as_f.length; var20++) {
                            u_as_f[var20] = (short)readSignedByte();
                        }

                        int var21;
                        u_aas_b = new short[var21 = GameEngine.readByte() & 0xFF][];
                        u_as_g = new short[var21];

                        for (int var22 = 0; var22 < var21; var22++) {
                            for (int var23 = 0; var23 < 1; var23++) {
                                u_as_g[var22 + var23] = (short)GameEngine.readShortLE();
                            }
                        }

                        for (int var24 = 0; var24 < var21; var24++) {
                            int var25 = GameEngine.readByte() & 0xFF;
                            u_aas_b[var24] = new short[var25 * 3];

                            for (int var26 = 0; var26 < u_aas_b[var24].length; var26++) {
                                u_aas_b[var24][var26] = (short)(GameEngine.readByte() & 0xFF);
                            }
                        }

                        int var27;
                        u_aab_a_l = new byte[var27 = GameEngine.readByte() & 0xFF][var21 + 1];
                        u_ab_h = new byte[var27];
                        u_ab_i = new byte[var27 * 3];
                        u_aab_b = new byte[var27][var21 * 3];
                        u_aab_c = new byte[var27][];
                        u_aab_d = new byte[var27][];
                        u_aab_e = new byte[var27][];
                        u_aaai_d = new int[var27][][];
                        u_as_h = new short[var27];
                        u_aas_c = new short[var27][];

                        for (int var28 = 0; var28 < var27; var28++) {
                            for (int var29 = 0; var29 < 1; var29++) {
                                u_as_h[var28 + var29] = (short)GameEngine.readShortLE();
                            }
                        }

                        for (int var30 = 0; var30 < var27; var30++) {
                            for (int var31 = 0; var31 < var21 + 1; var31++) {
                                u_aab_a_l[var30][var31] = (byte)GameEngine.readByte();
                            }
                        }

                        for (int var32 = 0; var32 < var27; var32++) {
                            u_ab_h[var32] = (byte)GameEngine.readByte();
                        }

                        for (int var33 = 0; var33 < var27; var33++) {
                            u_aas_c[var33] = new short[u_ab_h[var33]];

                            for (int var34 = 0; var34 < u_aas_c[var33].length; var34++) {
                                u_aas_c[var33][var34] = (short)GameEngine.readShortLE();
                            }
                        }

                        for (int var35 = 0; var35 < u_ab_i.length; var35++) {
                            if (var35 == 1) {
                                u_ab_i[var35] = (byte)readSignedByte();
                            } else {
                                u_ab_i[var35] = (byte)GameEngine.readByte();
                            }
                        }

                        for (int var36 = 0; var36 < var27; var36++) {
                            for (int var37 = 0; var37 < u_aab_b[var36].length; var37++) {
                                if (var36 == 1) {
                                    u_aab_b[var36][var37] = (byte)readSignedByte();
                                } else {
                                    u_aab_b[var36][var37] = (byte)GameEngine.readByte();
                                }
                            }
                        }

                        for (int var38 = 0; var38 < var27; var38++) {
                            u_aab_c[var38] = new byte[u_ab_h[var38] * 3];

                            for (int var39 = 0; var39 < u_aab_c[var38].length; var39++) {
                                if (var38 == 1) {
                                    u_aab_c[var38][var39] = (byte)readSignedByte();
                                } else {
                                    u_aab_c[var38][var39] = (byte)GameEngine.readByte();
                                }
                            }
                        }

                        for (int var40 = 0; var40 < var27; var40++) {
                            u_aab_d[var40] = new byte[u_ab_h[var40]];

                            for (int var41 = 0; var41 < u_aab_d[var40].length; var41++) {
                                u_aab_d[var40][var41] = (byte)GameEngine.readByte();
                            }
                        }

                        for (int var42 = 0; var42 < var27; var42++) {
                            u_aab_e[var42] = new byte[u_ab_h[var42]];

                            for (int var43 = 0; var43 < u_aab_e[var42].length; var43++) {
                                u_aab_e[var42][var43] = (byte)GameEngine.readByte();
                            }
                        }

                        for (int var44 = 0; var44 < var27; var44++) {
                            u_aaai_d[var44] = new int[u_ab_h[var44]][];

                            for (int var45 = 0; var45 < u_aaai_d[var44].length; var45++) {
                                int var46 = GameEngine.readByte() & 0xFF;
                                u_aaai_d[var44][var45] = new int[var46 * 13];

                                for (int var47 = 0; var47 < u_aaai_d[var44][var45].length; var47++) {
                                    if (var47 % 13 == 11 || var47 % 13 == 12) {
                                        u_aaai_d[var44][var45][var47] = GameEngine.readIntLE();
                                    } else if (var47 % 13 == 9) {
                                        u_aaai_d[var44][var45][var47] = GameEngine.readShortLE();
                                    } else {
                                        u_aaai_d[var44][var45][var47] = readSignedByte();
                                    }
                                }
                            }
                        }

                        int var48;
                        u_aas_d = new short[var48 = GameEngine.readByte() & 0xFF][];
                        u_as_i = new short[var48];

                        for (int var49 = 0; var49 < var48; var49++) {
                            for (int var50 = 0; var50 < 1; var50++) {
                                u_as_i[var49 + var50] = (short)GameEngine.readShortLE();
                            }
                        }

                        for (int var51 = 0; var51 < var48; var51++) {
                            int var52 = GameEngine.readByte() & 0xFF;
                            u_aas_d[var51] = new short[var52 * 5];

                            for (int var53 = 0; var53 < u_aas_d[var51].length; var53++) {
                                u_aas_d[var51][var53] = (short)(GameEngine.readByte() & 0xFF);
                            }
                        }

                        GameEngine.um_i_325();
                        loadDriverStats();
                        um_M_37();

                        for (int var54 = 0; var54 < u_as_f.length / 8; var54++) {
                            var9 = um_E_14(var54);
                            var48 = GameEngine.fixedDivide(u_i_dX, u_i_dT);
                            GameEngine.um_a_151("/13");
                            GameEngine.um_x_386(var9);
                            if (u_aaai_e == null) {
                                u_aaai_e = new int[8][3][];
                            }

                            u_aaai_e[var9][0] = new int[36];
                            u_aaai_e[var9][1] = new int[36];
                            u_aaai_e[var9][2] = new int[36];

                            for (int var55 = 0; var55 < 36; var55++) {
                                u_aaai_e[var9][0][var55] = GameEngine.readShortLE();
                                var27 = GameEngine.fixedMultiply(readSignedByte() << 12, var48);
                                u_aaai_e[var9][1][var55] = var27;
                                var27 = GameEngine.fixedMultiply(readSignedByte() << 12, var48);
                                u_aaai_e[var9][2][var55] = var27;
                            }

                            GameEngine.um_i_325();
                        }
                        break;
                    case 2:
                        GameEngine.um_a_151("/10");
                        u_aimage_b_l[5] = loadImageFromPack(5);
                    case 16:
                        GameEngine.um_i_325();
                        break;
                    case 3:
                        if (stateAfterLoading == 5) {
                            requireMenuSpriteWith(1, 1, true, true);
                        }

                        requireMenuSpriteWith(2, 1, false, false);
                        requireMenuSpriteWith(27, 1, false, false);
                        um_j_334(9);
                        um_j_334(10);
                        requireMenuSpriteWith(79, 1, true, true);
                        um_j_334(8);
                        requireMenuSpriteWith(80, 1, true, true);
                        requireMenuSpriteWith(13, 1, false, false);
                        um_j_334(32);
                        um_j_334(28);

                        for (int i = 0; i < um_g_308(); i++) {
                            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                            requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                        }

                        loadSubIndex = 0;
                        GameEngine.um_a_151("/9");
                        break;
                    case 4:
                        while (loadSubIndex < 82 && !u_az_a_l[loadSubIndex]) {
                            loadSubIndex++;
                            loadProgress++;
                        }

                        if (loadSubIndex < 82) {
                            um_a_122(loadSubIndex, false);
                            loadSubIndex++;
                            loadStep--;
                        } else {
                            loadSubIndex = 0;
                        }
                        break;
                    case 5:
                        GameEngine.um_i_325();
                        loadSubIndex = 0;
                        break;
                    case 6:
                        while (loadSubIndex < 82 && !u_az_a_l[loadSubIndex]) {
                            loadSubIndex++;
                            loadProgress++;
                        }

                        if (loadSubIndex >= 82) {
                            loadSubIndex = 0;
                            break;
                        }

                        int loadSubIndex2 = loadSubIndex;
                        if (loadSubIndex >= 0) {
                            AnimatedSprite sprite = menuSprites[loadSubIndex2];
                            int var59;
                            boolean var60 = ((var59 = u_ai_aX[loadSubIndex2]) & 65536) != 0;
                            boolean var61 = (var59 & 131072) != 0;
                            var59 &= 65535;

                            for (int var62 = 0; var59 >> var62 != 0; var62++) {
                                if ((var59 >> var62 & 1) != 0 && var60) {
                                    sprite.um_a_86(var62, 0, -1, -1);
                                }
                            }

                            if (var59 == 0 && var60) {
                                sprite.um_a_86(0, 0, -1, -1);
                            }

                            if (var60 && var61) {
                                sprite.um_a_182(true);
                            }
                        }

                        u_az_a_l[loadSubIndex] = false;
                        loadSubIndex++;
                        loadStep--;
                        break;
                    case 7:
                        int[] ints2 = AnimatedSprite.um_a_128(4, (int[])menuSprites[9].um_a_71(0));
                        menuSprites[9].um_a_127(1, ints2);
                        menuSprites[9].paletteCount++;
                        menuSprites[8].um_a_80(0, 180);
                        menuSprites[10].um_a_129(4, (int[])menuSprites[10].um_a_71(0), 1);

                        for (int i2 = 0; i2 < um_g_308(); i2++) {
                            int var65;
                            if ((var65 = getDriverPortraitSpriteId(i2)) >= 0) {
                                int[] ints3 = AnimatedSprite.um_a_128(4, (int[])menuSprites[var65].um_a_71(0));
                                menuSprites[var65].um_a_127(1, ints3);
                                menuSprites[var65].paletteCount++;
                            }
                        }
                        break;
                    case 8:
                        for (int i3 = 0; i3 < um_g_308(); i3++) {
                            int var68;
                            if ((var68 = getDriverSpriteId(i3)) >= 0) {
                                unloadMenuSprite(var68);
                            }
                        }
                    case 9:
                    default:
                        break;
                    case 10:
                        GameEngine.um_a_151("/4");
                        break;
                    case 11:
                        if (u_aoq_c[2] == null) {
                            u_aoq_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                        }

                        if (u_aoq_c[1] == null) {
                            u_aoq_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                        }
                        break;
                    case 12:
                        short[] shorts2 = (short[])GameEngine.um_a_71(5);
                        u_aoq_c[2].um_a_205(shorts2);
                        shorts2 = (short[])GameEngine.um_a_71(4);
                        u_aoq_c[1].um_a_205(shorts2);
                        break;
                    case 13:
                        GameEngine.um_i_325();
                        break;
                    case 14:
                        um_m_350(9);
                        um_m_350(10);
                        um_m_350(11);
                        GameEngine.um_a_151("/8");
                        break;
                    case 15:
                        while (loadSubIndex < 28 && !u_az_b_l[loadSubIndex]) {
                            loadSubIndex++;
                            loadProgress++;
                        }

                        if (loadSubIndex < 28) {
                            um_n_354(loadSubIndex);
                            u_az_b_l[loadSubIndex] = false;
                            loadSubIndex++;
                            loadStep--;
                        } else {
                            loadSubIndex = 0;
                        }
                        break;
                    case 17:
                        InGamePromotion.um_a_178(GloftSORA.instance, GameEngine.u_ow_a, GameEngine.canvasWidth, GameEngine.canvasHeight);
                        (u_ai_ba = new int[24])[0] = 0;
                        u_ai_ba[1] = 21;
                        u_ai_ba[2] = 32;
                        u_ai_ba[3] = 23;
                        u_ai_ba[4] = 24;
                        u_ai_ba[5] = 25;
                        u_ai_ba[16] = 0;
                        u_ai_ba[18] = 25;
                        u_ai_ba[19] = 26;
                        u_ai_ba[10] = 23;
                        u_ai_ba[12] = 24;
                        u_ai_ba[11] = 25;
                }
            }

            if (!isLoadingDone) {
                loadProgress++;
                if (++loadStep >= loadStepCount) {
                    loadProgress = loadProgressTotal;
                    if ((loadJobFlags & 2) != 0) {
                        loadJobFlags &= -3;
                    } else if ((loadJobFlags & 4) != 0) {
                        loadJobFlags &= -5;
                    } else if ((loadJobFlags & 8) != 0) {
                        loadJobFlags &= -9;
                    }

                    if (loadJobFlags == 0) {
                        isLoadingDone = true;
                    } else {
                        loadStep = 0;
                        loadStepCount = getLoadStepCount(loadJobFlags);
                    }
                }
            }

            if (isLoadingDone) {
                if (stateAfterLoading == 38 || stateAfterLoading == 5 || stateAfterLoading == 6 || stateAfterLoading == 17) {
                    pushOrRewindToState(stateAfterLoading);
                    u_z_R = true;
                    return;
                }

                um_f_304(um_m_349(GameEngine.frameDeltaMs));
                u_z_R = true;
                int var70;
                if ((var70 = GameEngine.um_c_251()) == 5 || var70 == 11) {
                    pushOrRewindToState(stateAfterLoading);
                    if (stateAfterLoading == 40 || stateAfterLoading == 41) {
                        menuSprites[4].um_b_219();
                        unloadMenuSprite(4);
                        menuSprites[7].um_b_219();
                        unloadMenuSprite(7);
                        menuSprites[9].um_b_219();
                        unloadMenuSprite(9);
                    }
                }
            }
        }

        if (var0 == 2) {
            int var71 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
            boolean var72b = u_z_R | GameEngine.hasJustResumed && (var71 == 0);
            byte var72;
            int canvasHeight = GameEngine.canvasHeight;
            int canvasWidth = GameEngine.canvasWidth;
            GameEngine.um_b_249(GameEngine.graphics, 0, 0, canvasWidth, canvasHeight);
            if (isLoadingDone && (stateAfterLoading == 38 || stateAfterLoading == 5 || stateAfterLoading == 6 || stateAfterLoading == 17)) {
                return;
            }

            if (var72b) {
                AnimatedSprite sprite2 = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite2.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
                sprite2 = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite2.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
                if (isLoadingDone) {
                    if (um_a_67()) {
                        u_aoq_c[2].um_a_74(0);
                        sprite2 = u_aoq_c[2];
                        String text = u_str_e_l;
                        graphics = GameEngine.graphics;
                        sprite2.um_a_172(graphics, text, 5, 304, 36, true);
                    }
                } else {
                    u_aoq_c[0].um_a_74(0);
                    sprite2 = u_aoq_c[0];
                    String text2 = u_str_d_l;
                    graphics = GameEngine.graphics;
                    sprite2.um_a_172(graphics, text2, 5, 304, 36, true);
                }

                u_z_R = false;
            }

            var71 = loadProgressTotal == 0 ? 100 : loadProgressTotal;
            if (((pendingLoadFlags & 2) != 0 || (pendingLoadFlags & 8) != 0) && var72b) {
                byte var79 = 0;
                var72 = raceThumbnailFrame[var79];
                AnimatedSprite sprite3 = menuSprites[7];
                int screenCenterX2 = screenCenterX;
                Graphics graphics2 = GameEngine.graphics;
                sprite3.um_a_169(graphics2, 0, screenCenterX2, 0, 0, 0, 0);
                if (u_z_w_l) {
                    if (u_i_bG == 2) {
                        menuSprites[9].um_a_74(0);
                        int var83 = 16711680;
                        GameEngine.graphics.setColor(var83);
                        sprite3 = menuSprites[9];
                        int var84 = u_aai_g[menuSelections[16]][0];
                        Graphics graphics3 = GameEngine.graphics;
                        sprite3.um_a_169(graphics3, var84, 15, 65, 0, 0, 0);
                        if (u_i_bG > 0) {
                            GameEngine.um_d_285(15, 65, 95, 47);
                        }

                        sprite3 = menuSprites[9];
                        int var86 = u_aai_g[menuSelections[16]][1];
                        graphics3 = GameEngine.graphics;
                        sprite3.um_a_169(graphics3, var86, 75, 75, 0, 0, 0);
                        if (u_i_bG > 1) {
                            GameEngine.um_d_285(75, 75, 95, 47);
                        }

                        sprite3 = menuSprites[9];
                        int var87 = u_aai_g[menuSelections[16]][u_i_bG];
                        int var88 = 15 + u_i_bG * 60;
                        int var89 = 65 + u_i_bG * 10;
                        screenCenterX2 = var88;
                        int var90 = var87;
                        graphics3 = GameEngine.graphics;
                        sprite3.um_a_169(graphics3, var90, screenCenterX2, var89, 0, 0, 0);
                    } else {
                        menuSprites[9].um_a_74(u_i_bG == 2 ? 0 : 1);
                        sprite3 = menuSprites[9];
                        int var91 = u_aai_g[menuSelections[16]][2];
                        Graphics graphics4 = GameEngine.graphics;
                        sprite3.um_a_169(graphics4, var91, 135, 85, 0, 0, 0);
                        menuSprites[9].um_a_74(u_i_bG > 1 ? 0 : 1);
                        sprite3 = menuSprites[9];
                        int var93 = u_aai_g[menuSelections[16]][1];
                        graphics4 = GameEngine.graphics;
                        sprite3.um_a_169(graphics4, var93, 75, 75, 0, 0, 0);
                        int var94 = 16711680;
                        GameEngine.graphics.setColor(var94);
                        if (u_i_bG > 1) {
                            GameEngine.um_d_285(75, 75, 95, 47);
                        }

                        menuSprites[9].um_a_74(0);
                        sprite3 = menuSprites[9];
                        int var95 = u_aai_g[menuSelections[16]][0];
                        graphics4 = GameEngine.graphics;
                        sprite3.um_a_169(graphics4, var95, 15, 65, 0, 0, 0);
                        if (u_i_bG > 0) {
                            GameEngine.um_d_285(15, 65, 95, 47);
                        }

                        menuSprites[9].um_a_74(0);
                        sprite3 = menuSprites[9];
                        int var96 = u_aai_g[menuSelections[16]][u_i_bG];
                        int var97 = 15 + u_i_bG * 60;
                        int var98 = 65 + u_i_bG * 10;
                        screenCenterX2 = var97;
                        int var99 = var96;
                        graphics4 = GameEngine.graphics;
                        sprite3.um_a_169(graphics4, var99, screenCenterX2, var98, 0, 0, 0);
                    }
                } else {
                    menuSprites[9].um_a_74(0);
                    sprite3 = menuSprites[9];
                    screenCenterX2 = UIfc_u.u_i_c_u;
                    byte var100 = var72;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite3.um_a_169(graphics5, var100, screenCenterX2, 65, 0, 0, 0);
                }

                int var102 = u_aai_i[getDriverField(u_i_bL, 0)][3];
                if (menuSprites[var102] != null) {
                    u_aoq_c[0].um_a_74(0);
                    sprite3 = u_aoq_c[0];
                    byte var103 = 0;
                    String text3 = raceTrackNames[var103];
                    Graphics graphics6 = GameEngine.graphics;
                    sprite3.um_a_172(graphics6, text3, 120, 10, 17, true);
                    int[] ints4 = new int[4];
                    menuSprites[var102].um_a_202(ints4, 0, 0, 0, 0);
                    sprite3 = menuSprites[var102];
                    graphics2 = GameEngine.graphics;
                    sprite3.um_a_169(graphics2, 0, 10, 270, 0, 0, 0);
                    sprite3 = menuSprites[7];
                    graphics2 = GameEngine.graphics;
                    sprite3.um_a_169(graphics2, 1, 0, 150, 0, 0, 0);
                    menuSprites[7].um_a_113(1, 0, ints4, 0);
                    u_aoq_c[1].um_a_74(1);
                    sprite3 = u_aoq_c[1];
                    int var107 = ints4[2] - ints4[0] >> 1;
                    String text4 = u_str_f_l;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite3.um_a_172(graphics7, text4, var107, 144, 17, true);
                }

                u_aoq_c[2].um_a_74(1);
                sprite3 = u_aoq_c[2];
                String text5 = u_str_g_l;
                short[] shorts3 = sprite3.um_a_159(text5, 70, false);
                sprite3 = u_aoq_c[2];
                Graphics graphics8 = GameEngine.graphics;
                String text6 = u_str_g_l;
                int var114 = 155 + (110 - shorts3[0] * u_aoq_c[2].um_d_272() >> 1);
                short[] shorts4 = shorts3;
                String text7 = text6;
                Graphics g = graphics8;
                sprite3.um_a_173(g, text7, shorts4, 235, var114, 0, -1, 24, -1);
            }

            AnimatedSprite sprite4 = menuSprites[26];
            int var119;
            if ((var119 = 240 * loadProgress / var71) > 240) {
                var119 = 240;
            }

            GameEngine.graphics.setColor(0);
            GameEngine.um_c_270(GameEngine.graphics, 0, 306, 240, 14);
            int var120 = var119;
            GameEngine.um_b_249(GameEngine.graphics, 0, 308, var120, 10);
            var119 -= 240;
            Graphics graphics9 = GameEngine.graphics;
            sprite4.um_a_169(graphics9, 0, var119, 308, 0, 0, 0);
            int canvasHeight2 = GameEngine.canvasHeight;
            int canvasWidth2 = GameEngine.canvasWidth;
            GameEngine.um_b_249(GameEngine.graphics, 0, 0, canvasWidth2, canvasHeight2);
        }
    }

    private static void drawMenuList(int var0, int[] ints) {
        int var2 = ((u_z_R | GameEngine.hasJustResumed) ? 1 : 0);
        um_f_304(um_m_349(GameEngine.frameDeltaMs));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_b_219();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var5 = u_i_cq;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            var2 = GameEngine.canvasWidth - 176 >> 1;
            if (u_z_c_l) {
                sprite = u_aoq_c[2];
                String text = "CHEAT ENABLED";
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_172(graphics2, text, 0, 0, 20, true);
            }

            int var9 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_67()) && gameState == 6) {
                var9--;
            }

            int var11 = 15 + (230 - var9 * 28) / 2;

            for (int i = 0; i < var0 - (u_z_v_l ? 0 : u_i_bB_l - 1); i++) {
                int var13 = 1 << i;
                if (false) {
                    u_aoq_c[1].um_a_74(3);
                } else {
                    u_aoq_c[1].um_a_74(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        if (i == var0 - u_i_bB_l) {
                            u_i_bB_l--;
                        }
                        continue;
                    }

                    u_aoq_c[1].um_a_74(3);
                }

                byte var14 = -5;
                int var15 = 0;
                if (i == menuCursor) {
                    u_aoq_c[1].um_a_74(2 - (u_i_bC_l & 1));
                    var14 = 5;
                    var15 = 1;
                }

                int var16 = u_z_v_l ? u_i_bA_l + var2 + -15 : u_i_bz_l;
                int var17 = u_z_v_l ? -240 : var2 + -15;
                String text2;
                int var19;
                String text3;
                int var21;
                if ((var19 = (text2 = GameEngine.um_b_223(ints[i])).length()) > 16) {
                    text3 = text2.substring(0, 14) + "...";
                    var21 = u_i_bD_l -= 4;
                    if ((var15 != 0) && var21 <= -var19 * 10) {
                        u_i_bD_l = 176 - var14 * 3;
                    }
                } else {
                    text3 = text2;
                    var21 = 0;
                }

                if (!u_z_v_l) {
                    sprite = menuSprites[8];
                    int var22 = 35 + (i == var0 - u_i_bB_l ? Math.max(var16, var17) : var17) + (i == menuCursor ? 9 : 0);
                    int var23 = var11 + 12;
                    int var24 = var22;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, 0, var24, var23, 0, 0, 0);
                    if (((var15) != 0)) {
                        if (var19 > 16) {
                            GameEngine.graphics.setClip(12, 0, 176, screenHeight);
                        }

                        sprite = u_aoq_c[1];
                        int var26 = (i == var0 - u_i_bB_l ? Math.max(var16, var17) : var17) + var14 + var21;
                        int var27 = var11 + 7;
                        int var28 = var26;
                        String text4 = text2;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_172(graphics4, text4, var28, var27, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && um_a_67() && hasAnyNewCup()) {
                            Image image = u_aimage_b_l[5];
                            int var32 = (i == var0 - u_i_bB_l ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var33 = var11 + 7;
                            var15 = var32;
                            Image image2 = image;
                            GameEngine.um_a_174(GameEngine.graphics, image2, var15, var33, 20);
                        }
                    } else {
                        sprite = u_aoq_c[1];
                        int var35 = (i == var0 - u_i_bB_l ? Math.max(var16, var17) : var17) + var14;
                        int var36 = var11 + 7;
                        int var37 = var35;
                        String text5 = text3;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite.um_a_172(graphics5, text5, var37, var36, 20, true);
                        if (ints[i] == 197 && um_a_67() && hasAnyNewCup()) {
                            Image image3 = u_aimage_b_l[5];
                            int var41 = (i == var0 - u_i_bB_l ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var42 = var11 + 7;
                            var15 = var41;
                            Image image4 = image3;
                            GameEngine.um_a_174(GameEngine.graphics, image4, var15, var42, 20);
                        }
                    }

                    if (var16 <= var17 && u_i_bB_l > 1) {
                        u_i_bz_l = GameEngine.canvasWidth;
                        u_i_bB_l = Math.max(1, u_i_bB_l - 1);
                    }

                    if (var10 && i == 1 && gameState == 6 && u_i_bB_l == 1 && u_z_Y && um_a_67()) {
                        GameEngine.graphics.drawImage(u_aimage_b_l[5], 203, var11 + 12, 20);
                    }
                } else {
                    if (i == var0 - u_i_bB_l) {
                        var15 = Math.max(var16, var17);
                    } else if (i > var0 - u_i_bB_l) {
                        var15 = var2 + -15;
                    } else {
                        var15 = var17;
                    }

                    if (u_i_bC_l != 0) {
                        var15 = Math.max(var16, var17);
                    }

                    sprite = menuSprites[8];
                    int var44 = var15 + 35 + (i == menuCursor ? 9 : 0);
                    var19 = var11 + 12;
                    int var45 = var44;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_169(graphics6, 0, var45, var19, 0, 0, 0);
                    sprite = u_aoq_c[1];
                    int var47 = var15 + var14;
                    int var48 = var11 + 7;
                    var17 = var47;
                    String text6 = text3;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_172(graphics7, text6, var17, var48, 20, true);
                    if (u_i_bA_l <= -240 && u_i_bB_l > 1) {
                        u_i_bA_l = 0;
                        u_i_bB_l = Math.max(1, u_i_bB_l - 1);
                    }
                }

                var11 += 28;
            }
        }
    }

    private static void um_z_391() {
        if (u_astr_b_l == null) {
            u_astr_b_l = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(timeAttackBestTimes[menuColumnCursors[0] * 3], true, true, false);
                u_astr_b_l[0] = GameEngine.um_b_223(174);
                u_astr_b_l[1] = k_stringBuffer_a.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b_l[0] = GameEngine.um_b_223(151 + raceEventType[var0]);
                u_astr_b_l[1] = "";
                return;
            case 4:
                formatTime(stopAndGoBestScores[menuColumnCursors[0]], true, true, false);
                u_astr_b_l[0] = GameEngine.um_b_223(174);
                u_astr_b_l[1] = k_stringBuffer_a.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_223(176).toCharArray()[0];
                formatThousands(lastButNotLeastBestScores[menuColumnCursors[0]], var1, false);
                u_astr_b_l[0] = GameEngine.um_b_223(175);
                u_astr_b_l[1] = k_stringBuffer_a.toString();
        }
    }

    private static void um_A_1() {
        int[] ints = new int[4];
        int var1 = um_g_308();
        GameEngine.um_e_294(-872415232);
        int var2 = ((um_h_320(menuCursor)) ? 1 : 0);

        for (int var3 = 0; var3 < var1; var3++) {
            int var4 = 25 + var3 % (var1 >> 1) * 40;
            int var5 = 55 + var3 / (var1 >> 1) * 40;
            if (var3 == menuCursor) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var4 - 2, var5 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var4 + 7, var5 + 7, 32, 32);
            }

            if (var3 != u_i_bL || (var2 == 0)) {
                AnimatedSprite sprite = menuSprites[80];
                int var7 = var5;
                int var8 = var4;
                int var9 = var3;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var9, var8, var7, 0, 0, 0);
            }

            if (!um_h_320(var3)) {
                GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + 2, var5 + 2, 32, 32);
            }
        }

        int var11 = 25 + u_i_bL % (var1 >> 1) * 40;
        int var12 = 55 + u_i_bL / (var1 >> 1) * 40;
        if (((var2) != 0)) {
            switch (u_b_b_l) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[80];
                    int var14 = var12;
                    int var15 = var11;
                    var12 = u_i_bL;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_169(graphics2, var12, var15, var14, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[80];
                    int var18 = u_i_bL + var1;
                    int var19 = var11 - 10;
                    int var20 = var12 - 8;
                    int var21 = var19;
                    var12 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_169(graphics3, var12, var21, var20, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[80];
                    int var24 = u_i_bL + var1;
                    int var25 = var11 - 6;
                    int var26 = var12 - 8;
                    int var27 = var25;
                    var12 = var24;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_169(graphics4, var12, var27, var26, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[80];
                    int var30 = u_i_bL + var1;
                    int var31 = var11 - 8;
                    int var32 = var12 - 8;
                    int var33 = var31;
                    var12 = var30;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_169(graphics5, var12, var33, var32, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_223(getDriverNameTextId(u_i_bK));
        u_str_f_l = GameEngine.um_b_223(getDriverNameTextId(u_i_bL));
        AnimatedSprite sprite6 = u_aoq_c[0];
        String text2 = text;
        sprite6.um_a_164(text2, null);
        menuSprites[7].um_g_310(1);
        menuSprites[7].um_f_302(1);
        sprite6 = menuSprites[7];
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_169(graphics6, 1, 0, 150, 0, 0, 0);
        u_aoq_c[1].um_a_74(1);
        menuSprites[7].um_a_113(1, 0, ints, 0);
        sprite6 = u_aoq_c[1];
        var12 = ints[2] - ints[0] >> 1;
        String text3 = text;
        Graphics graphics7 = GameEngine.graphics;
        sprite6.um_a_172(graphics7, text3, var12, 144, 17, true);
        if (u_i_bE_l == 0) {
            u_b_b_l = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bL);
            menuSprites[driverPortraitSpriteId].um_a_74(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_169(graphics8, 0, 15, 270, 0, 0, 0);
        } else {
            u_b_b_l++;
            int var43 = u_i_bF * GameEngine.canvasWidth * (300 - u_i_bE_l) / 300;
            int var44 = u_i_bF * GameEngine.canvasWidth * u_i_bE_l / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bK)].um_a_74(um_h_320(u_i_bK) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bK)];
            var12 = 15 - var43;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_169(graphics9, 0, var12, 270, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bL)].um_a_74(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bL)];
            var2 = var44 + 15;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_169(graphics10, 0, var2, 270, 0, 0, 0);
        }

        GameEngine.fillGradientRectAlpha(152, 176, 88, 112, 0, -16777216, 8);
        short var47 = 215;
        short var48 = 185;
        u_aoq_c[2].um_a_74(1);
        sprite6 = u_aoq_c[2];
        Graphics graphics11 = GameEngine.graphics;
        String text4 = GameEngine.um_b_223(189);
        Graphics g = graphics11;
        sprite6.um_a_172(g, text4, 185, 215, 40, true);
        sprite6 = u_aoq_c[2];
        graphics11 = GameEngine.graphics;
        String text5 = GameEngine.um_b_223(187);
        Graphics g2 = graphics11;
        sprite6.um_a_172(g2, text5, 185, 235, 40, true);
        sprite6 = u_aoq_c[2];
        graphics11 = GameEngine.graphics;
        String text6 = GameEngine.um_b_223(188);
        Graphics g3 = graphics11;
        sprite6.um_a_172(g3, text6, 185, 255, 40, true);
        int var56 = u_i_bL * 3;
        var1 = u_ai_av[var56] * 46 / 9 * (300 - u_i_bE_l) / 300;
        var2 = u_ai_av[var56 + 1] * 46 / 9 * (300 - u_i_bE_l) / 300;
        var11 = u_ai_av[var56 + 2] * 46 / 9 * (300 - u_i_bE_l) / 300;
        sprite6 = menuSprites[7];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_169(graphics12, 2, 190, 207, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics12 = GameEngine.graphics;
        sprite6.um_a_169(graphics12, 2, 190, 227, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics12 = GameEngine.graphics;
        sprite6.um_a_169(graphics12, 2, 190, 247, 0, 0, 0);
        GameEngine.graphics.setClip(190, 207, var1, 8);
        sprite6 = menuSprites[7];
        int var58 = 3 + (u_ai_av[var56] >= 5 ? 1 : 0);
        graphics12 = GameEngine.graphics;
        sprite6.um_a_169(graphics12, var58, 190, 207, 0, 0, 0);
        GameEngine.graphics.setClip(190, 227, var2, 8);
        sprite6 = menuSprites[7];
        int var59 = 3 + (u_ai_av[var56 + 1] >= 5 ? 1 : 0);
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_169(graphics13, var59, 190, 227, 0, 0, 0);
        GameEngine.graphics.setClip(190, 247, var11, 8);
        sprite6 = menuSprites[7];
        int var61 = 3 + (u_ai_av[var56 + 2] >= 5 ? 1 : 0);
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_169(graphics14, var61, 190, 247, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, 240, 320);
        sprite6 = menuSprites[7];
        int var63 = var1 + 190;
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_169(graphics15, 5, var63, 207, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var65 = var2 + 190;
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_169(graphics16, 5, var65, 227, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var67 = var11 + 190;
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_169(graphics17, 5, var67, 247, 0, 0, 0);
    }

    private static void stateClassSelect(int var0) {
        if (var0 == 0) {
            um_o_358(3);
            um_p_362(menuSelections[18]);
            setScreenTitle(46);
            um_c_260(1, 2);
            um_a_196(u_ai_N);
            u_z_R = true;
        }

        if (var0 == 3) {
            menuSelections[18] = (short)menuCursor;
        }

        if (var0 == 1) {
            boolean var1;
            int var2 = (var1 = um_j_335(menuCursor)) ? 7 : 5;
            int var3 = var1 ? 7 : 5;
            um_c_260(var1 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var2, var3, true) && u_ai_M[menuCursor] != -1) {
                um_h_319(u_ai_M[menuCursor]);
            }

            if (GameEngine.um_c_258(19)) {
                um_l_343();
                um_l_343();
                um_h_319(17);
            }

            um_x_385();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var6 = u_i_cq;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 6, screenCenterX2, var6, 0, 0, 0);

            for (int var8 = 2; var8 >= 0; var8--) {
                if (um_j_335(var8)) {
                    menuSprites[10].um_a_74(0);
                } else {
                    menuSprites[10].um_a_74(1);
                }

                int var9 = 7 + var8 * 4 + var8 * 74;
                screenCenterX2 = 70 + var8 * 20;
                sprite = menuSprites[10];
                int var10 = screenCenterX2;
                int var11 = var9;
                int var12 = var8;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_169(graphics2, var12, var11, var10, 0, 0, 0);
                if (var8 == menuCursor) {
                    sprite = menuSprites[10];
                    int var14 = 3 + GameEngine.k_i_fg % 6;
                    var12 = screenCenterX2;
                    int var15 = var9;
                    var6 = var14;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, var6, var15, var12, 0, 0, 0);
                }
            }

            if (!um_j_335(menuCursor)) {
                um_w_382();
            }
        }
    }

    private static void um_b_240(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_U_53();
        RaceEffects.um_f_301();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_223(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_223(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_223(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_223(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_223(174);
        u_str_g_l = GameEngine.um_b_223(263 + GameEngine.randomRange(0, 7));
    }

    private static void um_v_381(int var0) {
        if (var0 == 0) {
            um_o_358(1);

            for (int var1 = 0; var1 < u_ai_Q.length; var1++) {
                u_ai_Q[var1] = 0;
                u_ai_P[var1] = 0;
            }

            u_z_x_l = false;
            um_p_362(0);
            menuColumnCursors[0] = menuSelections[16];
            setScreenTitle(199);
            um_c_260(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_376();
            u_z_R = true;
            u_i_bJ = menuSelections[16];
            u_z_y_l = true;
            u_i_bI = 100;
        }

        if (var0 == 3) {
            menuSelections[16] = menuColumnCursors[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (menuCursor) {
                case 0:
                    var2 = u_ai_O.length;
                default:
                    boolean var3 = um_d_282(menuColumnCursors[0], menuSelections[18]);
                    um_g_314(0, menuColumnCursors[0]);
                    um_f_304(um_m_349(GameEngine.frameDeltaMs));
                    um_c_260(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if (u_z_y_l) {
                        if ((u_i_bI -= 30) <= 0) {
                            u_i_bI = 0;
                            u_z_y_l = false;
                        }
                    } else if (u_z_z_l) {
                        if ((u_i_bI += 30) >= 100) {
                            if (u_z_v_l) {
                                u_z_w_l = true;
                                u_z_z_l = false;
                                u_i_bG = 0;
                                um_b_240(u_aai_g[menuColumnCursors[0]][u_i_bG], u_z_w_l);
                                if (selectedEventCategory == 0) {
                                    um_b_227(2, 40);
                                } else {
                                    um_b_227(2, 41);
                                }

                                um_h_319(4);
                            } else {
                                u_z_z_l = false;
                                u_z_y_l = true;
                                u_i_bJ = menuColumnCursors[0];
                            }
                        }
                    } else if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                        u_z_v_l = true;
                        u_z_z_l = true;
                    } else if (u_i_bJ != menuColumnCursors[0]) {
                        u_z_z_l = true;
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
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bJ;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> menuSelections[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = 240 - var10 * 14 - 5 * (var10 - 1) >> 1;

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_169(graphics2, 2, var12, 160, 20, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var14 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, 1, var14, 160, 20, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_169(graphics4, 0, var16, 160, 20, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_a_74(1);
            }

            sprite = menuSprites[9];
            var8 = screenCenterX2 + 8;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, 120, 150, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_a_74(0);
            }

            int var18 = menuSprites[6].um_a_69(1);
            var0 = GameEngine.k_i_fg / 2 % var18;
            sprite = menuSprites[6];
            var10 = var0;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_170(graphics5, 1, var10, 225, 120, 0, 0, 0);
            sprite = menuSprites[6];
            var8 = var0;
            graphics = GameEngine.graphics;
            sprite.um_a_170(graphics, 0, var8, 15, 120, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 47, 240, 30);
            sprite = u_aoq_c[1];
            Graphics graphics6 = GameEngine.graphics;
            String text = GameEngine.um_b_223(u_ai_O[u_i_bJ]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics6;
            sprite.um_a_172(graphics, text2, var10, 54, 17, true);
            GameEngine.um_b_249(GameEngine.graphics, 0, 190, 240, 95);
            sprite = menuSprites[9];
            int var23 = u_aai_g[screenCenterX2][0];
            var10 = UIfc_u.u_i_a_u - u_i_bI;
            var8 = var23;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            int var24 = u_aai_g[screenCenterX2][1];
            var10 = UIfc_u.u_i_b_u + u_i_bI;
            var8 = var24;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            int var25 = u_aai_g[screenCenterX2][2];
            var10 = 226 + u_i_bI;
            var8 = UIfc_u.u_i_c_u;
            screenCenterX2 = var25;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, screenCenterX2, var8, var10, 0, 0, 0);
            GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
            if (!um_d_282(menuColumnCursors[0], menuColumnCursors[18])) {
                sprite = menuSprites[79];
                screenCenterX2 = screenCenterX;
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 0, screenCenterX2, 125, 0, 0, 0);
                drawTableItemDescription(0, menuColumnCursors[0]);
            }

            short var26 = menuSelections[18];
            var0 = u_i_bJ;
            if ((newCupFlags & 1 << var0 + var26 * u_ai_O.length) != 0 && um_a_67()) {
                Image image = u_aimage_b_l[5];
                GameEngine.um_a_174(GameEngine.graphics, image, 168, 93, 20);
            }
        }
    }

    private static void um_w_384(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            if (um_j_335(3)) {
                var1 = 3;
            }

            um_o_358(var1);
            um_p_362(menuSelections[30]);
            setScreenTitle(33);
            um_c_260(1, 2);
            u_z_R = true;
        }

        if (var0 == 3) {
            km_B_5();
        }

        if (var0 == 1 && um_a_106(1, 7, 7, false, menuCursor == 0, false)) {
            switch (menuCursor) {
                case 0:
                    boolean var2;
                    if (!(isSoundEnabled = var2 = !isSoundEnabled)) {
                        um_q_364();
                    } else {
                        um_a_110(2, 25, false, 0);
                        redrawFrameCounter = 12;
                    }
                    break;
                case 1:
                    um_a_110(2, 25, false, 0);
                    boolean var3;
                    if (k_z_K = var3 = !k_z_K) {
                        GameEngine.um_d_278(100);
                    }
                    break;
                case 2:
                    um_a_110(2, 25, false, 0);
                    um_h_319(10);
            }
        }

        if (var0 == 2 && u_z_R) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_113(0, 0, ints, 0);
            var0 = GameEngine.canvasWidth >> 1;
            GameEngine.um_e_294(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], 140 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_169(graphics2, 0, var0, 140, 0, 0, 0);
            screenCenterX2 = u_ai_S.length - 1;
            if (um_j_335(3)) {
                screenCenterX2 = u_ai_S.length;
            }

            var6 = ints[3] / screenCenterX2;
            int var10 = ints[2];
            int var11 = var0;
            var0 = 140 + ints[1];

            for (int var12 = 0; var12 < screenCenterX2; var12++) {
                u_aoq_c[1].um_a_74(1);
                if (var12 == menuCursor) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var0 + var12 * var6 + (var6 >> 1) + 1, var10 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var10 / 2, var0 + var12 * var6 + (var6 >> 1) + 1, var10 / 2, 6, -16777216, 16711680, 4);
                    u_aoq_c[1].um_a_74(2);
                }

                sprite = u_aoq_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_223(u_ai_S[var12]);
                int var15 = var11 - 103;
                int var16 = var0 + var12 * var6 + (var6 >> 1);
                int var17 = var15;
                String text2 = text;
                Graphics g = graphics3;
                sprite.um_a_172(g, text2, var17, var16, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aoq_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_223(isSoundEnabled ? 19 : 20);
                        var15 = var11 + 95;
                        var16 = var0 + var12 * var6 + (var6 >> 1);
                        var17 = var15;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_172(g, text2, var17, var16, 10, true);
                        break;
                    case 1:
                        sprite = u_aoq_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_223(k_z_K ? 19 : 20);
                        var15 = var11 + 95;
                        var16 = var0 + var12 * var6 + (var6 >> 1);
                        var17 = var15;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_172(g, text2, var17, var16, 10, true);
                }
            }
        }
    }

    private static void um_x_387(int var0) {
        if (var0 == 0) {
            um_o_358(21);
            um_p_362(0);
            setScreenTitle(34);
            um_c_260(-1, 2);
            u_i_bN = 75;
            u_z_R = true;
        }

        if (var0 == 1) {
            u_i_bD_l++;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_R | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_e_294(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            String text = GameEngine.um_b_223(var1 = ((104 + (menuCursor << 1))));
            sprite = u_aoq_c[2];
            String text2 = text;
            short[] shorts = sprite.um_a_159(text2, 200, false);
            sprite = u_aoq_c[2];
            int var9 = UIfc_o.u_i_a_o;
            short[] shorts2 = shorts;
            String text3 = text;
            graphics = GameEngine.graphics;
            sprite.um_a_173(graphics, text3, shorts2, var9, 40, 0, -1, 17, -1);
            String text4 = GameEngine.um_b_223(var1 = ((103 + (menuCursor << 1))));
            sprite = u_aoq_c[2];
            String text5 = text4;
            short[] shorts3;
            if ((shorts3 = sprite.um_a_159(text5, 200, false))[0] <= 9) {
                u_i_bN = 75;
                u_z_R = false;
            } else {
                var4 = (shorts3[0] - 9) * (u_aoq_c[2].um_d_272() + u_aoq_c[2].um_c_251());
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(UIfc_o.u_i_c_o + 100, 75, 4, 145);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(UIfc_o.u_i_c_o + 100, 75, 3, 144);
                var9 = 75 - var4;
                if (!GameEngine.um_b_225(1) && !GameEngine.um_b_225(8)) {
                    if ((GameEngine.um_b_225(2) || GameEngine.um_b_225(14)) && u_i_bN > var9) {
                        u_i_bN -= 3;
                    }
                } else if (u_i_bN < 75) {
                    u_i_bN += 3;
                }

                int var15 = UIfc_o.u_i_c_o - 5 + 100;
                var4 = (75 - u_i_bN) * 130 / var4;
                if (u_i_bN >= 75) {
                    var4 = 0;
                } else if (u_i_bN <= var9) {
                    var4 = 132;
                }

                sprite = menuSprites[5];
                int var16 = var4 + 72;
                int var17 = var15;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_169(graphics2, 0, var15, var16, 2, 0, 0);
                sprite = menuSprites[5];
                var15 = var4 + 72 + 20;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_169(graphics3, 0, var17, var15, 0, 0, 0);
            }

            um_e_299(0, 72, GameEngine.canvasWidth, 145);
            sprite = u_aoq_c[2];
            int var20 = u_i_bN;
            int var21 = UIfc_o.u_i_a_o;
            short[] shorts4 = shorts3;
            String text6 = text4;
            Graphics graphics4 = GameEngine.graphics;
            sprite.um_a_173(graphics4, text6, shorts4, var21, var20, 0, -1, 17, -1);
            int var25 = -1;
            switch (var1) {
                case 113:
                    var25 = 2;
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
                    var25 = 3;
                    break;
                case 117:
                    var25 = 6;
                    break;
                case 119:
                    var25 = 7;
                    break;
                case 121:
                    var25 = 1;
                    break;
                case 123:
                    var25 = 0;
                    break;
                case 125:
                    var25 = 4;
                    break;
                case 127:
                    var25 = 5;
            }

            um_e_299(0, 0, GameEngine.canvasWidth, GameEngine.canvasHeight);
            if (var25 >= 0) {
                sprite = menuSprites[28];
                byte var26 = (byte)var25;
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var26, 105, 240, 0, 0, 0);
            }

            u_aoq_c[2].um_a_74(3);
            k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
            k_stringBuffer_a.append("< ");
            k_stringBuffer_a.append(menuCursor + 1);
            k_stringBuffer_a.append("/");
            k_stringBuffer_a.append(21);
            k_stringBuffer_a.append(" >");
            sprite = u_aoq_c[2];
            Graphics graphics5 = GameEngine.graphics;
            String text7 = k_stringBuffer_a.toString();
            var25 = UIfc_o.u_i_b_o;
            String text8 = text7;
            graphics = graphics5;
            sprite.um_a_172(graphics, text8, var25, 275, 17, true);
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_o_358(1);
            um_p_362(0);
            setScreenTitle(82);
            um_c_260(-1, 2);
            u_z_R = true;
            u_i_bN = 40 + AboutLayout.screenWidth;
            u_i_bO = 215;
            if ((u_str_h_l = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_h_l.length() == 0) {
                u_str_h_l = "0.0.0";
            }
        }

        if (var0 == 1 && !handleMenuInput(1, 5, 5)) {
            u_i_bN -= 2;
            if (GameEngine.um_b_225(2) || GameEngine.um_b_225(14)) {
                u_i_bN -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_R | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_e_294(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bN;
            int var6 = u_i_bO;
            screenCenterX2 = 0;
            um_e_299(0, 40, GameEngine.canvasWidth, AboutLayout.screenWidth);

            while (var1 <= 40 + AboutLayout.screenWidth && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
                    k_stringBuffer_a.append(GameEngine.um_b_223(var6));
                    k_stringBuffer_a.append(' ');
                    k_stringBuffer_a.append(u_str_h_l);
                    text = k_stringBuffer_a.toString();
                    sprite = u_aoq_c[2];
                    String text2 = text;
                    sprite.um_a_164(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_223(var6)).indexOf(94)) != -1) {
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

                    sprite = u_aoq_c[2];
                    String text4 = text;
                    sprite.um_a_164(text4, null);
                }

                u_aoq_c[2].um_a_74(var8);
                sprite = u_aoq_c[2];
                String text5 = text;
                short[] shorts = sprite.um_a_159(text5, 218, false);
                sprite = u_aoq_c[2];
                int var17 = GameEngine.canvasWidth >> 1;
                int var18 = var1;
                int var19 = var17;
                short[] shorts2 = shorts;
                String text6 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_173(graphics2, text6, shorts2, var19, var18, 0, -1, 17, -1);
                sprite = u_aoq_c[2];
                String text7 = text;
                sprite.um_a_164(text7, null);
                if (AnimatedSprite.textWidth > 218) {
                    u_aoq_c[2].um_a_153(text, 218);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aoq_c[2].um_c_251() + u_aoq_c[2].um_b_218());
                if (var6 == u_i_bO) {
                    screenCenterX2 = var8 * (u_aoq_c[2].um_c_251() + u_aoq_c[2].um_b_218());
                }

                var6++;
            }

            um_e_299(0, 0, GameEngine.canvasWidth, GameEngine.canvasHeight);
            if (u_i_bN + screenCenterX2 < 40) {
                u_i_bN += screenCenterX2;
                if (++u_i_bO > 261) {
                    u_i_bN = 40 + AboutLayout.screenWidth;
                    u_i_bO = 215;
                }
            }
        }
    }

    private static void um_z_393(int var0) {
        if (var0 == 0) {
            byte var1 = 62;
            um_i_330(62, -1);
            um_a_127(1, null);
            um_o_358(1);
            um_p_362(0);
            um_c_260(-1, 2);
            u_z_R = true;
        }

        if (var0 == 1) {
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var2;
        if (var0 == 2 && ((var2 = ((u_z_R | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bQ) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_r_367();
            }

            var2 = GameEngine.canvasWidth >> 1;
            int var3 = GameEngine.canvasHeight >> 1;
            drawPopupFrame(var2, var3);
            drawPopupHeadline(var2, var3);
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cv, 0, ints, 0);
            u_aoq_c[2].um_a_74(1);
            AnimatedSprite sprite = u_aoq_c[2];
            String text = GameEngine.um_b_223(25 + menuCursor);
            int var7 = screenWidth - 30;
            String text2 = text;
            short[] shorts = sprite.um_a_159(text2, var7, false);
            sprite = u_aoq_c[2];
            Graphics graphics = GameEngine.graphics;
            String text3 = GameEngine.um_b_223(25 + menuCursor);
            short[] shorts2 = shorts;
            String text4 = text3;
            Graphics g = graphics;
            sprite.um_a_173(g, text4, shorts2, 15, 170, 0, -1, 6, -1);
            u_z_R = false;
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_i_330(2, -1);
            um_a_127(2, u_ai_X);
            um_o_358(2);
            um_p_362(0);
            um_c_260(1, 2);
            u_z_R = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = menuCursor == 0) ? 2 : 0;
            if (um_a_106(1, 7, var3, false, var2, false)) {
                u_z_R = true;
                switch (menuCursor) {
                    case 0:
                        boolean var4;
                        if (!(isSoundEnabled = var4 = !isSoundEnabled)) {
                            um_q_364();
                        } else {
                            um_a_110(2, 25, false, 0);
                        }
                        break;
                    case 1:
                        um_a_110(2, 25, false, 0);
                        boolean var5;
                        k_z_K = var5 = !k_z_K;
                        km_B_5();
                        if (k_z_K) {
                            GameEngine.um_d_278(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_R | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bQ) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_r_367();
            }

            var6 = GameEngine.canvasWidth >> 1;
            int var7 = GameEngine.canvasHeight >> 1;
            drawPopupFrame(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cv, 0, ints, 0);
            int length = u_ai_af.length;
            int var10 = ints[3] / length;
            int var11 = ints[2];
            var6 = var6;
            var7 += ints[1];
            menuSprites[3].um_a_113(u_i_cv, 1, ints, 0);

            for (int var12 = 0; var12 < length; var12++) {
                u_aoq_c[1].um_a_74(1);
                if (var12 == menuCursor) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoq_c[1].um_a_74(2);
                }

                AnimatedSprite sprite = u_aoq_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_223(u_ai_af[var12]);
                int var16 = var6 - 103;
                int var17 = var7 + var12 * var10 + (var10 >> 1);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var18, var17, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aoq_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_223(isSoundEnabled ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_172(g, text2, var18, var17, 10, true);
                        break;
                    case 1:
                        sprite = u_aoq_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_223(k_z_K ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_172(g, text2, var18, var17, 10, true);
                }
            }

            u_z_R = false;
        }
    }

    private static void um_B_6(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_i_328(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_Z : u_ai_Y;
            um_q_366(var1);
            um_r_369(0);
            if (var3) {
                byte var5 = 15;
                um_i_330(15, -1);
            } else {
                byte var6 = 91;
                um_i_330(91, -1);
            }

            um_a_127(2, ints);
            u_z_R = true;
            u_i_bR = -1;
            um_c_260(1, -1);
        }

        if (var0 == 3) {
            um_a_74(0);
        }

        if (var0 == 4) {
            um_r_369(0);
        }

        if (var0 == 5) {
            um_r_369(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                um_r_369(0);
                hasBeenPaused = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (handlePopupInput(3, var7, false)) {
                musicRestartCountdown = -1;
                if (popupSelection == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    um_b_227(4, lastMenuState);
                    pushOrRewindToState(4);
                } else if (popupSelection == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    pushOrRewindToState(40);
                } else if (popupSelection == 0 && !var3) {
                    if (var3) {
                        return;
                    }

                    u_i_bR = var2;
                    if (selectedEventCategory == 0) {
                        um_b_227(8, 40);
                    } else {
                        um_b_227(8, 41);
                    }

                    um_h_319(4);
                    u_z_R = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_R | GameEngine.hasJustResumed)) {
            um_a_182(false);
            um_b_230(popupSelection, GameEngine.canvasWidth >> 1, GameEngine.canvasHeight >> 1);
        }
    }

    private static void um_C_9(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = menuSelections[16];
            int var2 = menuSelections[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_O.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_i_l = GameEngine.um_b_223(u_i_bH < 3 ? 76 : 75);
            if (u_i_bH < 3) {
                u_str_j_l = GameEngine.um_b_223(205 + u_i_bH);
                var1 = menuSelections[16];
                short var4 = menuSelections[18];
                int var5 = u_i_bH;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                km_B_5();
                u_i_bS = menuSprites[32].um_a_69(4);
            } else {
                u_str_j_l = GameEngine.um_b_223(204);
            }

            if (u_z_x_l) {
                var1 = menuSelections[16];
                var2 = menuSelections[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_Q_46(3);
                                    um_Q_46(4);
                                    um_Q_46(5);
                                    newlyUnlockedTracks = new int[]{3, 4, 5};
                                    um_o_359(1, 0);
                                    um_n_355(1, 0);
                                    um_o_359(1, 1);
                                    um_n_355(1, 1);
                                    break;
                                case 1:
                                    um_Q_46(6);
                                    newlyUnlockedTracks = new int[]{6};
                                    um_o_359(2, 0);
                                    um_n_355(2, 0);
                                    um_o_359(2, 1);
                                    um_n_355(2, 1);
                                    break;
                                case 2:
                                    um_o_359(3, 0);
                                    um_n_355(3, 0);
                                    um_o_359(3, 1);
                                    um_n_355(3, 1);
                                    um_Q_46(7);
                                    newlyUnlockedTracks = new int[]{7};
                                case 3:
                            }
                        }

                        if (um_g_312(0)) {
                            um_P_44(6);
                            newlyUnlockedDrivers = new int[]{6};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_Q_46(3);
                                    um_Q_46(4);
                                    um_Q_46(5);
                                    newlyUnlockedTracks = new int[]{3, 4, 5};
                                    um_o_359(1, 0);
                                    um_n_355(1, 0);
                                    um_o_359(1, 1);
                                    um_n_355(1, 1);
                                    break;
                                case 1:
                                    um_Q_46(6);
                                    newlyUnlockedTracks = new int[]{6};
                                    um_o_359(2, 0);
                                    um_n_355(2, 0);
                                    um_o_359(2, 1);
                                    um_n_355(2, 1);
                                    break;
                                case 2:
                                    um_o_359(3, 0);
                                    um_n_355(3, 0);
                                    um_o_359(3, 1);
                                    um_n_355(3, 1);
                                    um_Q_46(7);
                                    newlyUnlockedTracks = new int[]{7};
                                case 3:
                            }
                        }

                        if (um_g_312(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_O.length; var7++) {
                                um_o_359(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_O.length; var8++) {
                                um_n_355(var8, 2);
                            }

                            um_R_48(2);
                            um_P_44(7);
                            newlyUnlockedDrivers = new int[]{7};
                        }
                    } else if (var2 == 2 && um_g_312(2)) {
                        um_P_44(8);
                        um_P_44(9);
                        newlyUnlockedDrivers = new int[]{8, 9};
                        u_z_B = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_O.length + var10;
                    km_B_5();
                }
            }

            u_z_A = true;
            um_a_74(0);
            redrawFrameCounter = 0;
            int var11 = u_i_bH < 3 ? 10 : 11;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_110(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_376();
            u_z_R = true;
        }

        if (var0 == 1) {
            int var14 = GameEngine.um_c_251();
            u_z_R = true;
            um_f_304(frameDeltaFixed);
            boolean var15 = false;
            if (var14 == 5 || var14 == 11) {
                label126: {
                    if (u_z_A) {
                        u_z_A = false;
                        if (newlyUnlockedDrivers != null || newlyUnlockedTracks != null) {
                            break label126;
                        }
                    } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length
                        ? ++unlockedTrackMessageIndex < newlyUnlockedTracks.length || newlyUnlockedDrivers != null
                        : newlyUnlockedDrivers != null
                            && unlockedDriverMessageIndex < newlyUnlockedDrivers.length
                            && ++unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                        break label126;
                    }

                    var15 = true;
                }

                if (var15) {
                    if (u_z_B) {
                        u_z_B = false;
                        u_z_w_l = false;
                        pushOrRewindToState(37);
                    } else {
                        u_z_w_l = false;
                        pushOrRewindToState(lastMenuState);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (u_z_R | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = GameEngine.canvasHeight >> 1;
                u_aoq_c[0].um_a_74(3);
                sprite = u_aoq_c[0];
                String text = u_str_i_l;
                sprite.um_a_164(text, null);
                int var20 = 240 - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aoq_c[0];
                int var21 = var18 - 91;
                String text2 = u_str_i_l;
                graphics = GameEngine.graphics;
                sprite.um_a_172(graphics, text2, var20, var21, 20, true);
                if (u_z_A) {
                    if (u_i_bH < 3) {
                        menuSprites[32].um_a_74(u_i_bH);
                        sprite = menuSprites[32];
                        int var23 = GameEngine.k_i_fg % u_i_bS;
                        int screenCenterX2 = screenCenterX;
                        var20 = var23;
                        graphics = GameEngine.graphics;
                        sprite.um_a_170(graphics, 4, var20, screenCenterX2, 160, 0, 0, 0);
                    }

                    u_aoq_c[2].um_a_74(1);
                    sprite = u_aoq_c[2];
                    String text3 = u_str_j_l;
                    short[] shorts = sprite.um_a_159(text3, 218, false);
                    sprite = u_aoq_c[2];
                    int var27 = GameEngine.canvasWidth >> 1;
                    var21 = var18 + 87;
                    int var28 = var27;
                    short[] shorts2 = shorts;
                    String text4 = u_str_j_l;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text4, shorts2, var28, var21, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    var20 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var20, 80, 150, 0, 0, 0);
                    u_str_j_l = GameEngine.um_b_223(43)
                        + " "
                        + GameEngine.um_b_223(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_223(44);
                    u_aoq_c[2].um_a_74(1);
                    sprite = u_aoq_c[2];
                    String text5 = u_str_j_l;
                    short[] shorts3 = sprite.um_a_159(text5, 218, false);
                    sprite = u_aoq_c[2];
                    int var33 = GameEngine.canvasWidth >> 1;
                    var21 = var18 + 47;
                    int var34 = var33;
                    short[] shorts4 = shorts3;
                    String text6 = u_str_j_l;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text6, shorts4, var34, var21, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[80];
                    var20 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 10;
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var20, 100, 150, 0, 0, 0);
                    u_str_j_l = GameEngine.um_b_223(42) + " " + GameEngine.um_b_223(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aoq_c[2].um_a_74(1);
                    sprite = u_aoq_c[2];
                    String text7 = u_str_j_l;
                    short[] shorts5 = sprite.um_a_159(text7, 218, false);
                    sprite = u_aoq_c[2];
                    int var39 = GameEngine.canvasWidth >> 1;
                    var21 = var18 + 47;
                    int var40 = var39;
                    short[] shorts6 = shorts5;
                    String text8 = u_str_j_l;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text8, shorts6, var40, var21, 0, -1, 17, -1);
                }
            }

            if (um_a_67()) {
                u_aoq_c[2].um_a_74(0);
                AnimatedSprite sprite2 = u_aoq_c[2];
                Graphics graphics2 = GameEngine.graphics;
                String text9 = GameEngine.um_b_223(22);
                int var46 = GameEngine.canvasWidth >> 1;
                int var47 = GameEngine.canvasHeight - (GameEngine.canvasHeight >> 3);
                int var48 = var46;
                String text10 = text9;
                Graphics g = graphics2;
                sprite2.um_a_172(g, text10, var48, var47, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_s_370();
            }

            um_ab_208();
            um_c_260(3, -1);
            u_z_e_l = true;
            um_u_376();
        }

        if (var0 == 1) {
            int var1 = GameEngine.um_c_251();
            int var2;
            um_f_304(var2 = um_m_349(GameEngine.frameDeltaMs));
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

                maybeCameraPreset = u_i_fg;
                previousCameraYaw = cameraYaw;
                um_c_265(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_229(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bV = 0;
                    u_i_bU = 1;
                }
            }

            if (var3 || var1 == 18 || var1 == 5 || var1 == 11) {
                um_h_319(41);
            }
        }

        if (var0 == 2) {
            um_a_182(false);
            if (um_a_67()) {
                u_aoq_c[2].um_a_74(0);
                AnimatedSprite sprite = u_aoq_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_223(50);
                int var9 = GameEngine.canvasWidth >> 1;
                int var10 = GameEngine.canvasHeight - (GameEngine.canvasHeight >> 3);
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var11, var10, 17, true);
            }

            if (u_i_bU == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bW - var15].screenX;
                    int var16 = racers[u_i_bW - var15].screenY - GameEngine.fixedToInt(racers[u_i_bW - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aoq_c[2];
                    String text3 = racers[u_i_bW - var15].driverName;
                    sprite2.um_a_164(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[81].um_a_113(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[81].um_a_113(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > GameEngine.canvasWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - GameEngine.canvasWidth;
                    }

                    GameEngine.um_e_294(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[81].um_a_113(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[81];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_169(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[81].um_a_113(10, 2, ints, 0);
                    u_aoq_c[2].um_a_74(0);
                    sprite2 = u_aoq_c[2];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_bW - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_172(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_E_15(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_s_370();
            }

            if (!um_e_295(0) && !isRaceFinished) {
                boolean var1 = false;
                int var2 = u_i_az_l;
                boolean var3 = false;
                um_a_110(0, var2, var1, 0);
            }

            um_T_52(0);
            um_c_260(3, -1);
            u_z_e_l = true;
            um_u_376();
        }

        if (var0 == 1) {
            int var4;
            boolean var5;
            var4 = GameEngine.um_c_251();
            int var6;
            um_f_304(var6 = um_m_349(GameEngine.frameDeltaMs));
            var6 = var6;
            label55:
            if (u_aas_e != null) {
                int var7 = u_aas_e[u_i_dm].length / 4 - 1;
                if (u_i_dn < var7) {
                    var7 = um_I_26(u_i_dn + 1) - um_I_26(u_i_dn) << 10;
                    int var8 = um_K_32(u_i_dn + 1) - um_K_32(u_i_dn);
                    int var9 = um_J_29(u_i_dn + 1) - um_J_29(u_i_dn);
                    int var10 = um_L_35(u_i_dn + 1) - um_L_35(u_i_dn);
                    int var11 = cameraProgress + (cameraSegment - um_I_26(u_i_dn) << 10);
                    var10 = um_L_35(u_i_dn) + var10 * var11 / var7;
                    maybeCameraPreset = u_i_fg;
                    previousCameraYaw = cameraYaw;
                    um_c_265(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var10), var6), 0, false);
                    cameraPitch = um_b_229(cameraPitch, segmentSlope[cameraSegment], var6 * 6);
                    var11 = cameraProgress + (cameraSegment - um_I_26(u_i_dn) << 10);
                    cameraYawExtra = um_K_32(u_i_dn) + var8 * var11 / var7;
                    appliedCameraHeight = cameraHeight = um_J_29(u_i_dn) + var9 * var11 / var7;
                    if (cameraSegment >= um_I_26(u_i_dn + 1)) {
                        u_i_dn++;
                    }
                } else {
                    if (++u_i_dm >= u_aas_e.length) {
                        var5 = true;
                        break label55;
                    }

                    um_T_52(u_i_dm);
                }

                var5 = false;
            } else {
                var5 = true;
            }

            if (var5 || var4 == 18 || var4 == 5 || var4 == 11) {
                byte var12 = 0;
                if (raceEventType[var12] == 0) {
                    um_h_319(39);
                } else {
                    um_h_319(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_182(false);
            if (um_a_67()) {
                u_aoq_c[2].um_a_74(0);
                AnimatedSprite sprite = u_aoq_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_223(50);
                int var16 = GameEngine.canvasWidth >> 1;
                int var17 = GameEngine.canvasHeight - (GameEngine.canvasHeight >> 3);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var18, var17, 17, true);
            }
        }
    }

    private static void um_F_18(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_s_370();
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
                cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.um_w_383(cameraYaw) * cameraDistanceBehind);
                RaceEntity.u_i_D = -4;
                previousCameraYaw = cameraYaw;
            }

            um_aa_207();
            isFireHeldAtStart = -1;
            um_c_260(4, -1);
            u_j_b = u_j_a_l = System.currentTimeMillis();
            u_i_bs_l = 0;
            u_z_q_l = false;
            u_z_e_l = false;
            startBoostCharge = 0;
        }

        if (var0 == 3) {
            if (playerRacer.throttleMode != 1) {
                um_a_110(2, 16, false, 7);
            }

            u_i_aA_l = 0;
        }

        if (var0 == 1) {
            int var2 = GameEngine.um_c_251();
            int raceStartPhase2 = raceStartPhase;
            um_U_54(frameDeltaFixed);
            if (u_z_L) {
                startBoostCharge = startBoostCharge + um_m_349(GameEngine.frameDeltaMs);
                playerRacer.boostTimer = startBoostCharge << 1;
                if (startBoostCharge > k_i_cd) {
                    startBoostCharge = k_i_cd;
                    u_z_L = false;
                }
            }

            switch (raceStartPhase) {
                case 0:
                    u_z_L = false;
                    um_V_56(1);
                    if (!um_k_341(2)) {
                        um_X_60(1);
                    }
                    break;
                case 1:
                    if (um_k_341(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
                            um_V_56(2);
                        } else {
                            um_V_56(3);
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
                    if (!um_e_295(2) || k_i_cg < 0) {
                        um_V_56(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((k_i_ce = k_i_ce - GameEngine.frameDeltaMs) <= 0) {
                        k_i_cg = k_i_cg - GameEngine.frameDeltaMs;
                        k_i_ce = 0;
                        if (!um_e_295(2) || k_i_cg < 0) {
                            um_V_56(raceStartPhase + 1);
                        }
                    } else {
                        if (u_z_L || !GameEngine.um_b_225(5) && !GameEngine.um_b_225(11)) {
                            break;
                        }

                        if (!u_z_L) {
                            um_a_86(5000, 0, 1, 1);
                        }

                        u_z_L = true;
                    }
                    break;
                case 7:
                    u_z_L = false;
                    um_h_319(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    um_a_110(2, 13, false, 15);
                } else {
                    um_a_110(2, 12, false, 15);
                }
            }

            playerRacer.updateDustEmission(GameEngine.frameDeltaMs);
            if (var2 == 5 || var2 == 11) {
                isFireHeldAtStart = 0;
            }

            if (musicRestartCountdown > 1) {
                musicRestartCountdown--;
            }

            if (var2 == 18 || musicRestartCountdown == 1) {
                u_z_e_l = true;
                u_i_bP = 0;
                um_h_319(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            if (musicRestartCountdown > 1) {
                return;
            }

            um_Z_63();
            if (selectedEventCategory == 6) {
                um_S_49();
            }
        }
    }

    private static void um_G_21(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_s_370();
            }

            um_c_260(isRaceFinished ? -1 : 4, -1);
            u_z_e_l = false;
        }

        if (var0 == 1) {
            int var1;
            boolean var2;
            label508: {
                int var3 = var1 = GameEngine.um_c_251();
                if (u_z_c_l) {
                    if (var3 == 5) {
                        var3 = 11;
                    } else if (var3 == 1) {
                        var3 = 8;
                    } else if (var3 == 2) {
                        var3 = 14;
                    } else if (var3 == 3) {
                        var3 = 10;
                    } else if (var3 == 4) {
                        var3 = 12;
                    }

                    if (var3 == 17) {
                        u_z_J = !u_z_J;
                    } else {
                        if (u_z_w_l && var3 == 16) {
                            u_z_x_l = (u_i_bH = u_i_bG) == 0;
                            um_b_227(4, 38);
                            pushOrRewindToState(4);
                            var2 = true;
                            break label508;
                        }

                        if (u_z_J && var3 >= 7 && var3 <= 15) {
                            playerRacer.lap = lapCount;
                            byte var4 = 0;
                            switch (raceEventType[var4]) {
                                case 0:
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                    u_z_U = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_U = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_O_41();
                            u_z_J = false;
                            var2 = true;
                            break label508;
                        }
                    }
                }

                var2 = false;
            }

            if (var2) {
                return;
            }

            if (isRaceFinished) {
                um_c_260(-1, -1);
            }

            frameDeltaFixed = um_m_349(GameEngine.frameDeltaMs);
            if (!isRaceFinished) {
                int var5 = 0;
                label490:
                switch (raceEventType[var5]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            um_a_110(2, 14, false, 0);
                            u_z_U = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var7 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_bX = timeAttackTime;
                        }

                        if (var7 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_U = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var8 = 0; var8 < timeAttackMedalTimes.length; var8++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var8]) {
                                        playerRacer2.racePosition = var8;
                                        insertTimeAttackRecord(var8, timeAttackTime);
                                        um_o_356();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_U = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_356();
                            }
                        } else {
                            timeAttackTime += var5;
                        }
                        break;
                    case 2:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            byte var9 = 0;
                            int[][] ints = eventParams[raceTrackIndex[var9]];
                            var9 = 0;
                            u_z_U = playerRacer.ringCount >= ints[raceVariantIndex[var9]][1];
                        }
                        break;
                    case 3:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var12;
                        if ((var12 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer3.racePosition = 3;

                            for (int var13 = 0; var13 < driftMedalScores.length; var13++) {
                                if (driftScore >= driftMedalScores[var13]) {
                                    playerRacer3.racePosition = var13;
                                    u_z_U = true;
                                    break label490;
                                }
                            }
                        } else if (playerRacer3.driftDirection != 0 && playerRacer3.speed != 0) {
                            driftScore += var5 / 10;
                        }
                        break;
                    case 4:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer4 = playerRacer;
                        if (hasNoRecordYet) {
                            u_i_bX = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_U = true;
                                playerRacer4.racePosition = 0;
                                stopAndGoBestScores[menuSelections[12]] = stopAndGoTime;
                                um_n_352();
                            }
                        } else {
                            stopAndGoPhaseTimer -= var5;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_m_351(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_m_351(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.speed != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.speed, null);
                                        um_m_351(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_M = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_m_351(0, stopAndGoPhaseTime2);
                                    }
                            }

                            stopAndGoTime += var5;
                        }
                        break;
                    case 5:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            if (hasNoRecordYet) {
                                lastButNotLeastBestScore = lastButNotLeastScore;
                            }

                            if (playerRacer.racePosition == 0) {
                                if (lastButNotLeastScore > lastButNotLeastBestScores[menuSelections[12]]) {
                                    lastButNotLeastBestScores[menuSelections[12]] = lastButNotLeastScore;
                                    um_n_352();
                                }

                                u_z_U = true;
                            } else {
                                u_z_U = false;
                            }
                        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
                            lastButNotLeastTickMs = System.currentTimeMillis();
                            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
                        }
                        break;
                    case 6:
                        var5 = frameDeltaFixed;
                        if (tutorialStep <= 9) {
                            if (isFireHeldAtStart > 0) {
                                if ((isFireHeldAtStart -= var5 << 8) < 0) {
                                    tutorialStep++;
                                    isFireHeldAtStart = 0;
                                    tutorialRingBase = playerRacer.ringCount = 0;
                                }
                            } else {
                                int var15;
                                if ((var15 = GameEngine.um_b_218()) == 17) {
                                    um_b_227(4, 17);
                                    pushOrRewindToState(4);
                                } else {
                                    switch (tutorialStep) {
                                        case 0:
                                            if (var15 == 10 || var15 == 3) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 1:
                                            if (var15 == 12 || var15 == 4) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 2:
                                            if (playerRacer.speed == 0) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 3:
                                            if (var15 == 6) {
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
                                            playerRacer.km_b_455(false);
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
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var17 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_z == 0 || playerRacer5.u_i_z == 3) && !playerRacer5.u_z_c_f) {
                            if (u_i_cD > u_ai_ah[2]) {
                                u_i_cD = u_ai_ah[2];
                                isRaceFinished = true;
                                u_z_U = false;
                                playerRacer5.racePosition = 3;
                            } else if (var17 >= u_i_cC) {
                                isRaceFinished = true;
                                u_z_U = true;

                                for (int var18 = 0; var18 < u_ai_ah.length; var18++) {
                                    if (u_i_cD <= u_ai_ah[var18]) {
                                        playerRacer5.racePosition = var18;
                                        break label490;
                                    }
                                }
                            } else {
                                u_i_cD += var5;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var20 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cA > u_ai_ag[2] || playerRacer6.u_i_z == 2) {
                            u_i_cA = u_ai_ag[2];
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer6.racePosition = 3;
                        } else if (var20 >= u_i_cz + 2) {
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer6.racePosition = 3;
                        } else if (var20 >= u_i_cz && var20 < u_i_cz + 2 && playerRacer6.speed == 0) {
                            isRaceFinished = true;
                            u_z_U = true;

                            for (int var21 = 0; var21 < u_ai_ag.length; var21++) {
                                if (u_i_cA <= u_ai_ag[var21]) {
                                    playerRacer6.racePosition = var21;
                                    break label490;
                                }
                            }
                        } else {
                            u_i_cA += var5;
                        }
                        break;
                    case 9:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var23 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.u_i_z == 0 || playerRacer7.u_i_z == 3) && !playerRacer7.u_z_c_f) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_U = false;
                                playerRacer7.racePosition = 3;
                            } else if (var23 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_U = true;

                                for (int var24 = 0; var24 < medalTimesEvent9.length; var24++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var24]) {
                                        playerRacer7.racePosition = var24;
                                        break label490;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += var5;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        var5 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cA = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_U = false;
                            playerRacer8.racePosition = 3;
                        } else {
                            eventTimerEvent10 += var5;
                        }
                        break;
                    case 11:
                        RaceEntity playerRacer9 = playerRacer;
                        int var27;
                        if ((var27 = playerRacer.segmentIndex + playerRacer9.lap * segmentCount) >= eventZoneEndEvent11) {
                            isRaceFinished = true;
                            u_z_U = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_O_41();
                }
            }

            if (isRaceFinished) {
                if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
                    for (int var28 = 0; var28 < racers.length; var28++) {
                        RaceEntity racer;
                        if ((racer = racers[var28]).lap <= lapCount) {
                            int var30 = GameEngine.fixedDivide(
                                RaceEntity.trackUnitsToMeters(
                                        ((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress
                                    )
                                    << 12,
                                kmhToFixedMetersPerSecond(200)
                            );
                            u_ai_s[racers[var28].racerId] = u_ai_s[racers[var28].racerId] + var30;
                        }

                        u_ai_s[racers[var28].racerId] = u_ai_s[racers[var28].racerId] + racers[var28].racePosition * 50;
                    }
                }
            } else {
                for (int var31 = 0; var31 < racers.length; var31++) {
                    int var32 = racers[var31].lap;
                    if (racers[var31].lap <= lapCount) {
                        u_ai_s[racers[var31].racerId] = u_ai_s[racers[var31].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_aZ[lap - 1] = u_ai_aZ[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var34;
                if ((var34 = playerRacer.lap - 2) >= lapCount) {
                    var34 = lapCount - 1;
                }

                int var35 = u_ai_aZ[var34];
                u_i_fh = RaceHudLayout.u_i_f_g;
                if (u_i_fj > var35) {
                    u_i_fj = var35;
                }
            }

            um_O_42(frameDeltaFixed);
            um_Y_62(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label376: {
                    playerRacer.headingAngle = 0;
                    u_z_F = false;
                    u_z_E = false;
                    byte var36 = 0;
                    switch (raceEventType[var36]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cx = u_i_cx + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_E = true;
                            u_on_a.um_a_74(50);
                            if (!u_on_a.isAnimationFinished()) {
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
                            if (playerRacer.speed == 0 && maybeBoostCameraLag == 0) {
                                u_z_E = true;
                                if (u_z_U) {
                                    u_on_a.um_a_74(50);
                                    if (!u_on_a.isAnimationFinished()) {
                                        break label376;
                                    }
                                }
                                break;
                            }
                        default:
                            break label376;
                    }

                    u_z_F = true;
                }

                int var37 = GameEngine.um_c_251();
                um_f_304(um_m_349(GameEngine.frameDeltaMs));
                if ((var37 == 5 || var37 == 11 || u_i_cx > u_i_cw && selectedEventCategory == 0) && u_z_F) {
                    u_i_dx = 0;
                    byte var38 = 0;
                    switch (raceEventType[var38]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_h_319(43);
                            break;
                        case 2:
                        case 3:
                            pushOrRewindToState(36);
                            break;
                        case 6:
                            um_b_227(4, 6);
                            pushOrRewindToState(4);
                            break;
                        default:
                            um_b_227(4, 38);
                            pushOrRewindToState(4);
                    }
                }
            }

            if (musicRestartCountdown > 1) {
                musicRestartCountdown--;
            }

            if ((musicRestartCountdown == 1 || var1 == 18) && !isRaceFinished) {
                u_z_e_l = true;
                u_i_bP = 0;
                um_h_319(33);
            }
        }

        if (var0 == 2) {
            if (musicRestartCountdown > 1) {
                return;
            }

            um_r_367();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.um_e_294(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, 240, 320);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[3].um_a_113(3, 0, ints, 0);
            int var5 = ints[3] / 2;
            int var6 = ints[2];
            int var7 = 320 - ints[3] - 45 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.um_e_294(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 0, var6, var5);
                } else {
                    GameEngine.um_e_294(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 1, var6, var5);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_169(graphics2, 3, 8, var7, 0, 0, 0);
            u_aoq_c[1].um_a_74(1);
            sprite2 = u_aoq_c[1];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_223(54);
            int var13 = var7 + 4;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_172(g, text2, 120, var13, 17, true);

            for (int var16 = 0; var16 < 1; var16++) {
                int var17 = var7 + 35;
                var6 = playerRacer.characterType;
                sprite2 = menuSprites[80];
                int var18 = var17 + -8;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_169(graphics4, var6, 12, var18, 0, 0, 0);
                char var20 = GameEngine.um_b_223(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var20, false);
                u_aoq_c[0].um_a_74(3);
                sprite2 = u_aoq_c[0];
                graphics3 = GameEngine.graphics;
                text = k_stringBuffer_a.toString();
                int var21 = var17 + 4;
                String text3 = text;
                Graphics g2 = graphics3;
                sprite2.um_a_172(g2, text3, 88, var21, 20, true);
            }

            int var24 = var7 + 35 + 37;
            sprite2 = u_aoq_c[2];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_223(49);
            var13 = var24 + -8 + 2;
            String text4 = text;
            Graphics g3 = graphics3;
            sprite2.um_a_172(g3, text4, 12, var13, 20, true);
            int var27 = GameEngine.um_b_223(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, (char)var27, false);
            sprite2 = u_aoq_c[0];
            graphics3 = GameEngine.graphics;
            text = k_stringBuffer_a.toString();
            var27 = var24 + 4 + 4;
            String text5 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_172(g4, text5, 88, var27, 20, true);
        }

        if (um_a_67()) {
            u_aoq_c[2].um_a_74(0);
            AnimatedSprite sprite3 = u_aoq_c[2];
            Graphics graphics5 = GameEngine.graphics;
            String text6 = GameEngine.um_b_223(50);
            int var33 = GameEngine.canvasWidth >> 1;
            int var34 = GameEngine.canvasHeight - 14;
            int var35 = var33;
            String text7 = text6;
            Graphics g5 = graphics5;
            sprite3.um_a_172(g5, text7, var35, var34, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_113(3, 0, ints, 0);
        int var2 = ints[3] / 2;
        int var3 = ints[2];
        int var4 = 320 - ints[3] - 45 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.um_e_294(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 0, var3, var2);
            } else {
                GameEngine.um_e_294(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 1, var3, var2);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, 3, 8, var4, 0, 0, 0);
        u_aoq_c[1].um_a_74(1);
        sprite = u_aoq_c[1];
        Graphics graphics2 = GameEngine.graphics;
        String text = GameEngine.um_b_223(54);
        int var10 = var4 + 4;
        String text2 = text;
        Graphics g = graphics2;
        sprite.um_a_172(g, text2, 120, var10, 17, true);

        for (int var13 = 0; var13 < 1; var13++) {
            int var14 = var4 + 35;
            var3 = playerRacer.characterType;
            sprite = menuSprites[80];
            int var15 = var14 + -8;
            Graphics graphics3 = GameEngine.graphics;
            sprite.um_a_169(graphics3, var3, 12, var15, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aoq_c[0].um_a_74(3);
            sprite = u_aoq_c[0];
            graphics2 = GameEngine.graphics;
            text = k_stringBuffer_a.toString();
            int var17 = var14 + 4;
            String text3 = text;
            Graphics g2 = graphics2;
            sprite.um_a_172(g2, text3, 88, var17, 20, true);
        }

        int var20 = var4 + 35 + 37;
        sprite = u_aoq_c[2];
        graphics2 = GameEngine.graphics;
        text = GameEngine.um_b_223(46);
        var3 = var20 + -8 + 2;
        String text4 = text;
        Graphics g3 = graphics2;
        sprite.um_a_172(g3, text4, 12, var3, 20, true);
        formatTime(u_i_bX, true, true, false);
        sprite = u_aoq_c[0];
        graphics2 = GameEngine.graphics;
        text = k_stringBuffer_a.toString();
        var2 = var20 + 4 + 4;
        String text5 = text;
        Graphics g4 = graphics2;
        sprite.um_a_172(g4, text5, 88, var2, 20, true);
        if (um_a_67()) {
            u_aoq_c[2].um_a_74(0);
            sprite = u_aoq_c[2];
            graphics2 = GameEngine.graphics;
            text = GameEngine.um_b_223(50);
            int var25 = GameEngine.canvasWidth >> 1;
            var3 = GameEngine.canvasHeight - 14;
            var2 = var25;
            String text6 = text;
            Graphics g5 = graphics2;
            sprite.um_a_172(g5, text6, var2, var3, 3, true);
        }
    }

    private static void um_I_27(int var0) {
        if (var0 == 0) {
            if (u_z_w_l) {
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
                            var6 = bytes[var5][1];
                            bytes[var5][1] = bytes[var4][1];
                            bytes[var4][1] = var6;
                        }
                    }
                }

                for (int var7 = 0; var7 < u_ai_aa.length; var7++) {
                    u_ai_aa[var7] = bytes[var7][1];
                }

                int var8 = 0;

                for (int var9 = 0; var9 < u_ai_aa.length; var9++) {
                    if (playerRacer.characterType == u_ai_aa[var9]) {
                        var8 = var9;
                        break;
                    }
                }

                u_i_bH = var8;
                u_z_x_l = var8 == 0;
            }

            um_c_260(-1, -1);
            um_u_376();
            u_i_bY = racers.length <= 6 ? racers.length : 6;
            u_i_bZ = 0;
            u_i_ca = 0;
            u_i_cb = 0;
            u_z_C = false;
        }

        if (var0 == 1) {
            um_O_42(frameDeltaFixed = um_m_349(GameEngine.frameDeltaMs));
            playerRacer.headingAngle = 0;
            int var10 = GameEngine.um_c_251();
            um_f_304(um_m_349(GameEngine.frameDeltaMs));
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
                                u_z_C = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_bZ = u_i_bY;
                            u_z_C = true;
                        case 2:
                        case 3:
                    }

                    if ((var10 == 5 || var10 == 11) && u_z_C) {
                        if (u_z_w_l) {
                            u_i_cb++;
                            u_i_ca = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_b_227(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_C = false;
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
                    u_z_C = true;

                    for (int var11 = 0; var11 < racers.length; var11++) {
                        if (u_ai_P[racers[var11].characterType] < u_ai_Q[racers[var11].characterType]) {
                            u_ai_P[racers[var11].characterType]++;
                            u_z_C = false;
                        }
                    }

                    if ((var10 == 5 || var10 == 11) && u_z_C) {
                        u_i_cb++;
                        u_z_C = false;

                        for (int var12 = 0; var12 < racers.length; var12++) {
                            if (u_ai_P[racers[var12].characterType] < u_ai_Q[racers[var12].characterType]) {
                                u_ai_P[racers[var12].characterType] = u_ai_Q[racers[var12].characterType];
                            }
                        }

                        boolean var13 = false;

                        for (int var14 = 0; var14 < u_ai_aa.length; var14++) {
                            RaceEntity racer = um_d_276(u_ai_aa[var14]);
                            if (u_ai_ac[racer.racePosition] > u_ai_ab[var14]) {
                                u_ai_ac[racer.racePosition] = u_ai_ac[racer.racePosition] - 10;
                                if (u_ai_ac[racer.racePosition] < u_ai_ab[var14]) {
                                    u_ai_ac[racer.racePosition] = u_ai_ab[var14];
                                }

                                var13 = true;
                            } else if (u_ai_ac[racer.racePosition] < u_ai_ab[var14]) {
                                u_ai_ac[racer.racePosition] = u_ai_ac[racer.racePosition] + 10;
                                if (u_ai_ac[racer.racePosition] > u_ai_ab[var14]) {
                                    u_ai_ac[racer.racePosition] = u_ai_ab[var14];
                                }

                                var13 = true;
                            }
                        }

                        if (u_i_bG == 0 || !var13) {
                            if (++u_i_bG >= u_aai_g[menuSelections[16]].length) {
                                um_b_227(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                um_b_227(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    u_z_C = true;

                    for (int var16 = 0; var16 < u_ai_aa.length; var16++) {
                        RaceEntity racer2 = um_d_276(u_ai_aa[var16]);
                        if (u_ai_ac[racer2.racePosition] > u_ai_ab[var16]) {
                            u_ai_ac[racer2.racePosition] = u_ai_ac[racer2.racePosition] - 10;
                            if (u_ai_ac[racer2.racePosition] < u_ai_ab[var16]) {
                                u_ai_ac[racer2.racePosition] = u_ai_ab[var16];
                            }

                            u_z_C = false;
                        } else if (u_ai_ac[racer2.racePosition] < u_ai_ab[var16]) {
                            u_ai_ac[racer2.racePosition] = u_ai_ac[racer2.racePosition] + 10;
                            if (u_ai_ac[racer2.racePosition] > u_ai_ab[var16]) {
                                u_ai_ac[racer2.racePosition] = u_ai_ab[var16];
                            }

                            u_z_C = false;
                        }
                    }

                    if ((var10 == 5 || var10 == 11) && u_z_C) {
                        u_z_C = false;
                        if (++u_i_bG >= u_aai_g[menuSelections[16]].length) {
                            um_b_227(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_b_227(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            um_a_182(false);
            switch (selectedEventCategory) {
                case 0:
                    int var18 = u_i_bY;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_113(0, 0, ints, 0);
                    var0 = ints[3] / var18;
                    int var20 = ints[2];

                    for (int var21 = 0; var21 < var18; var21++) {
                        if (var21 % 2 == 0) {
                            GameEngine.um_e_294(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var21 * var0, var20, var0);
                        } else {
                            GameEngine.um_e_294(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var21 * var0, var20, var0);
                        }
                    }

                    menuSprites[3].um_a_113(0, 1, ints, 0);
                    GameEngine.um_e_294(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1], ints[2], ints[3]);
                    AnimatedSprite sprite = menuSprites[3];
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, 0, 8, 45, 0, 0, 0);
                    label306:
                    switch (u_i_cb) {
                        case 0:
                        case 1:
                            boolean var24 = !um_a_67() && u_i_cb == 0;
                            u_aoq_c[1].um_a_74(1);
                            if (u_i_cb == 1) {
                                int var25 = u_i_ca * 240 / 140;
                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, var25, 70);
                            }

                            sprite = u_aoq_c[1];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_223(54);
                            Graphics g = graphics2;
                            sprite.um_a_172(g, text, 120, 48, 17, true);
                            if (u_i_cb == 1) {
                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
                            }

                            for (int var29 = 0; var29 < var18; var29++) {
                                RaceEntity racer3;
                                int var31;
                                if (var29 == var18 - 1 && playerRacer.racePosition >= var18) {
                                    racer3 = playerRacer;
                                    var31 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var29];
                                    var31 = var29 + 1;
                                }

                                var0 = 80 + var29 * 37;
                                int var32 = racer3.u_i_J;
                                if (racer3.entityKind == 0 && var24) {
                                    var32 = racer3.characterType;
                                    u_aoq_c[0].um_a_74(3);
                                    sprite = u_aoq_c[0];
                                    graphics2 = GameEngine.graphics;
                                    String text2 = String.valueOf(var31);
                                    int var34 = var0;
                                    String text3 = text2;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_172(g2, text3, 11, var34, 20, true);
                                } else {
                                    u_aoq_c[0].um_a_74(0);
                                    sprite = u_aoq_c[0];
                                    graphics2 = GameEngine.graphics;
                                    String text4 = String.valueOf(var31);
                                    int var38 = var0;
                                    String text5 = text4;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_172(g3, text5, 11, var38, 20, true);
                                }

                                sprite = menuSprites[80];
                                int var41 = var0 + -8;
                                int var42 = var32;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite.um_a_169(graphics3, var42, 43, var41, 0, 0, 0);
                                if (u_i_bZ == var29 && u_i_cb == 0 || u_i_cb == 1) {
                                    int var44 = var0 + 4;
                                    int var45 = u_i_ca;
                                    int var46 = var44;
                                    GameEngine.um_b_249(GameEngine.graphics, 88, var46, var45, 22);
                                }

                                formatTime(u_ai_s[racer3.racerId], true, true, false);
                                sprite = u_aoq_c[0];
                                graphics2 = GameEngine.graphics;
                                String text6 = k_stringBuffer_a.toString();
                                var32 = var0 + 4;
                                String text7 = text6;
                                Graphics g4 = graphics2;
                                sprite.um_a_172(g4, text7, 88, var32, 20, true);
                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
                                if (u_i_bZ == var29) {
                                    break label306;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var50 = !um_a_67() && u_i_cb == 3;
                            u_aoq_c[1].um_a_74(1);
                            if (u_i_cb == 2) {
                                int var51 = u_i_ca * 240 / 140;
                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, var51, 70);
                            }

                            sprite = u_aoq_c[1];
                            Graphics graphics4 = GameEngine.graphics;
                            String text8 = GameEngine.um_b_223(63);
                            Graphics g5 = graphics4;
                            sprite.um_a_172(g5, text8, 120, 48, 17, true);
                            if (u_i_cb == 2) {
                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
                            }

                            for (int var55 = 0; var55 < var18; var55++) {
                                RaceEntity racer4;
                                int var57;
                                if (var55 == var18 - 1 && playerRacer.racePosition >= var18) {
                                    racer4 = playerRacer;
                                    var57 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var55];
                                    var57 = var55 + 1;
                                }

                                var0 = 80 + var55 * 37;
                                int var58 = racer4.u_i_J;
                                if (racer4.entityKind == 0 && var50) {
                                    var58 = racer4.characterType;
                                    u_aoq_c[0].um_a_74(3);
                                    sprite = u_aoq_c[0];
                                    graphics4 = GameEngine.graphics;
                                    String text9 = String.valueOf(var57);
                                    int var60 = var0;
                                    String text10 = text9;
                                    Graphics g6 = graphics4;
                                    sprite.um_a_172(g6, text10, 11, var60, 20, true);
                                } else {
                                    u_aoq_c[0].um_a_74(0);
                                    sprite = u_aoq_c[0];
                                    graphics4 = GameEngine.graphics;
                                    String text11 = String.valueOf(var57);
                                    int var64 = var0;
                                    String text12 = text11;
                                    Graphics g7 = graphics4;
                                    sprite.um_a_172(g7, text12, 11, var64, 20, true);
                                }

                                sprite = menuSprites[80];
                                int var67 = var0 + -8;
                                int var68 = var58;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite.um_a_169(graphics5, var68, 43, var67, 0, 0, 0);
                                if (u_i_cb == 2) {
                                    int var70 = var0 + 4;
                                    int var71 = u_i_ca;
                                    int var72 = var70;
                                    GameEngine.um_b_249(GameEngine.graphics, 88, var72, var71, 22);
                                }

                                u_ai_ab[var55] = var0;
                                u_ai_ac[var55] = var0;
                                sprite = u_aoq_c[0];
                                String text13 = u_ai_P[racer4.characterType] + "";
                                var67 = var0 + 4;
                                String text14 = text13;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite.um_a_172(graphics6, text14, 158, var67, 24, true);
                                u_aoq_c[2].um_a_74(0);
                                if (u_ai_P[racer4.characterType] > 1) {
                                    sprite = u_aoq_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_223(64);
                                    int var76 = var0 + 4 + 5;
                                    String text15 = text13;
                                    Graphics g8 = graphics4;
                                    sprite.um_a_172(g8, text15, 170, var76, 20, true);
                                } else {
                                    sprite = u_aoq_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_223(65);
                                    int var79 = var0 + 4 + 5;
                                    String text16 = text13;
                                    Graphics g9 = graphics4;
                                    sprite.um_a_172(g9, text16, 170, var79, 20, true);
                                }

                                GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
                            }
                            break;
                        case 4:
                            u_aoq_c[1].um_a_74(1);
                            sprite = u_aoq_c[1];
                            Graphics graphics7 = GameEngine.graphics;
                            String text17 = GameEngine.um_b_223(63);
                            Graphics g10 = graphics7;
                            sprite.um_a_172(g10, text17, 120, 48, 17, true);

                            for (int var85 = var18 - 1; var85 >= 0; var85--) {
                                int var86 = var85 + 1;
                                RaceEntity racer5 = um_d_276(u_ai_aa[var85]);
                                var0 = u_ai_ac[racer5.racePosition];
                                int var88 = racer5.u_i_J;
                                if (racer5.entityKind == 0 && !um_a_67()) {
                                    var88 = racer5.characterType;
                                    u_aoq_c[0].um_a_74(3);
                                    sprite = u_aoq_c[0];
                                    graphics7 = GameEngine.graphics;
                                    String text18 = String.valueOf(var86);
                                    int var90 = var0;
                                    String text19 = text18;
                                    Graphics g11 = graphics7;
                                    sprite.um_a_172(g11, text19, 11, var90, 20, true);
                                } else {
                                    u_aoq_c[0].um_a_74(0);
                                    sprite = u_aoq_c[0];
                                    graphics7 = GameEngine.graphics;
                                    String text20 = String.valueOf(var86);
                                    int var94 = var0;
                                    String text21 = text20;
                                    Graphics g12 = graphics7;
                                    sprite.um_a_172(g12, text21, 11, var94, 20, true);
                                }

                                sprite = menuSprites[80];
                                var86 = var0 + -8;
                                int var97 = var88;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite.um_a_169(graphics8, var97, 43, var86, 0, 0, 0);
                                sprite = u_aoq_c[0];
                                String text22 = u_ai_P[u_ai_aa[var85]] + "";
                                int var100 = var0 + 4;
                                String text23 = text22;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite.um_a_172(graphics9, text23, 158, var100, 24, true);
                                u_aoq_c[2].um_a_74(0);
                                if (u_ai_P[u_ai_aa[var85]] > 1) {
                                    sprite = u_aoq_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text22 = GameEngine.um_b_223(64);
                                    int var103 = var0 + 4 + 5;
                                    String text24 = text22;
                                    Graphics g13 = graphics7;
                                    sprite.um_a_172(g13, text24, 170, var103, 20, true);
                                } else {
                                    sprite = u_aoq_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text22 = GameEngine.um_b_223(65);
                                    int var106 = var0 + 4 + 5;
                                    String text25 = text22;
                                    Graphics g14 = graphics7;
                                    sprite.um_a_172(g14, text25, 170, var106, 20, true);
                                }
                            }
                    }

                    if (um_a_67() && u_z_C) {
                        u_aoq_c[2].um_a_74(0);
                        sprite = u_aoq_c[2];
                        Graphics graphics10 = GameEngine.graphics;
                        String text26 = GameEngine.um_b_223(50);
                        int var111 = GameEngine.canvasWidth >> 1;
                        int var112 = GameEngine.canvasHeight - 14;
                        int var113 = var111;
                        String text27 = text26;
                        Graphics g15 = graphics10;
                        sprite.um_a_172(g15, text27, var113, var112, 3, true);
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
            um_c_260(0, -1);
            u_z_R = true;
        }

        if (var0 == 1 && GameEngine.um_c_251() == 18) {
            um_h_319(46);
        }

        if (var0 == 2 && u_z_R | GameEngine.hasJustResumed) {
            u_z_R = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_223(186);
            u_aoq_c[2].um_a_74(1);
            AnimatedSprite sprite = u_aoq_c[2];
            String text2 = text;
            short[] shorts = sprite.um_a_159(text2, 200, false);
            sprite = u_aoq_c[2];
            int var5 = u_i_cq;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_173(graphics, text2, shorts2, screenCenterX2, var5, 0, -1, 3, -1);
        }
    }

    private static void um_K_33(int var0) throws Exception {
        if (var0 == 0) {
            um_q_364();
            um_c_260(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_Y = false;
            km_B_5();
            InGamePromotion.um_a_154(GameEngine.um_b_223(149), 0);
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
            switch (GameEngine.um_c_251()) {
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

            if (InGamePromotion.um_a_75(var1)) {
                redrawFrameCounter = 12;
                pushOrRewindToState(6);
            }
        }

        if (var0 == 2) {
            try {
                InGamePromotion.um_a_166(GameEngine.graphics);
            } catch (Throwable t) {
            }
        }

        if (var0 == 4) {
            InGamePromotion.um_a_182(false);
        }

        if (var0 == 5) {
            InGamePromotion.um_a_182(true);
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
                RaceEffects.effectPool[var6].um_a_86(37, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_86(38, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_86(33, 8, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_86(30, 0, 4200, 1);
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
                GameEngine.um_a_148(ints, 0, ints2, 0, var3);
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

    private static void um_a_203(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            if (var2 > 0 && var1 < 320) {
                var9 = u_i_cr;
                int var10 = u_i_cs;
                int var11 = var3;
                int var12 = var5;
                if (var7 > 0) {
                    var3 += var7 * (var4 - var3 + 1) / laneDivisions;
                    var5 += var7 * (var6 - var5 + 1) / laneDivisions;
                }

                if (var8 > 0) {
                    var4 -= var8 * (var4 - var11 + 1) / laneDivisions;
                    var6 -= var8 * (var6 - var12 + 1) / laneDivisions;
                }

                if (var3 <= var4 && var5 <= var6) {
                    var11 = var7 = var2 - var1;
                    var8 = (var12 = var10 << 12) / var11;
                    int var13 = 0;
                    int var14 = var5 - var3;
                    int var15 = var6 - var4;
                    var14 = (var14 << 12) / var11;
                    var15 = (var15 << 12) / var11;
                    int var16 = var3 << 12;
                    int var17 = var4 << 12;
                    if (var1 < 0) {
                        int var18 = 0 - var1;
                        if ((var7 = var11 - var18) <= 0) {
                            return;
                        }

                        if ((var13 = 0 + var8 * var18) < 0 || var13 >= var12) {
                            return;
                        }

                        var16 += var14 * var18;
                        var17 += var15 * var18;
                        var3 = GameEngine.fixedToInt(var16);
                        var4 = GameEngine.fixedToInt(var17);
                        var1 = 0;
                    }

                    int var19;
                    if ((var19 = GameEngine.fixedToInt(var13)) >= 0 && var19 < var10) {
                        if (var2 > 320) {
                            var10 = var2 - 320;
                            if ((var7 -= var10) <= 0) {
                                return;
                            }

                            var5 = GameEngine.fixedToInt((var5 << 12) - var14 * var10);
                            var6 = GameEngine.fixedToInt((var6 << 12) - var15 * var10);
                            var2 = 320;
                        }

                        var10 = var3 <= var5 ? var3 : var5;
                        var4 = var4 >= var6 ? var4 : var6;
                        if (var10 < 240 && var4 > 0) {
                            if (var10 < 0) {
                                var10 = 0;
                            }

                            if (var4 > 240) {
                                var4 = 240;
                            }

                            if ((var11 = var4 - var10) > 0) {
                                var12 = GameEngine.fixedToInt(var16);
                                int var20 = GameEngine.fixedToInt(var17);
                                int var21 = 0;
                                int[] ints2 = u_ai_r;
                                boolean var23 = var6 <= var10;
                                boolean var24 = var5 >= var4;
                                int var25 = (GameEngine.FIXED_ONE << 1) / 3;

                                for (int var26 = var1; var26 < var2; var26++) {
                                    if (var12 >= var4) {
                                        if (var24) {
                                            var7 -= var2 - var26;
                                            break;
                                        }
                                    } else if (var20 <= var10) {
                                        if (var23) {
                                            var7 -= var2 - var26;
                                            break;
                                        }
                                    } else if (var12 < var20) {
                                        var5 = 0;
                                        int var27 = var21;
                                        var19 *= var9;
                                        int var28 = (((var3 = (var9 << 12) / (var20 - var12)) < var25) ? 1 : 0);
                                        if (var12 != var10) {
                                            if (var12 < var10) {
                                                var5 = 0 + var3 * (var10 - var12);
                                                var12 = var10;
                                            } else {
                                                var6 = var12 - var10;
                                                var27 += var6;
                                                System.arraycopy(u_ai_x, 0, ints2, var21, var6);
                                            }
                                        }

                                        if (var20 != var4) {
                                            if (var20 > var4) {
                                                var20 = var4;
                                            } else {
                                                System.arraycopy(u_ai_x, 0, ints2, var21 + var20 - var10, var4 - var20);
                                            }
                                        }

                                        if (((var28) != 0)) {
                                            var28 = 0;
                                            int var29 = ints[var19];

                                            while (var12 < var20) {
                                                var6 = var5 >> 12;
                                                if (var28 != var6) {
                                                    var19 += var6 - var28;
                                                    var29 = ints[var19];
                                                    var28 = var6;
                                                }

                                                ints2[var27] = var29;
                                                var27++;
                                                var5 += var3;
                                                var12++;
                                            }
                                        } else {
                                            while (var12 < var20) {
                                                ints2[var27] = ints[var19 + (var5 >> 12)];
                                                var27++;
                                                var5 += var3;
                                                var12++;
                                            }
                                        }
                                    }

                                    var21 += var11;
                                    var16 += var14;
                                    var17 += var15;
                                    var13 += var8;
                                    var12 = var16 >> 12;
                                    var20 = var17 >> 12;
                                    var19 = var13 >> 12;
                                }

                                if (var7 > 0) {
                                    var6 = var7;
                                    var5 = var11;
                                    var4 = var1;
                                    var3 = var10;
                                    var2 = var11;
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

    private static void um_a_182(boolean param0) { int var0 = param0 ? 1 : 0;
        var0 = nextSegment(cameraSegment);
        int var1;
        if (segmentCurve[var0] != 0) {
            var1 = cameraLateral;
            var0 = var0;
            var0 = segmentCurve[var0] == 0
                ? 1024
                : (
                    segmentCurve[var0] > 0
                        ? 1024 + GameEngine.fixedToInt((roadHalfWidth + var1) * GameEngine.um_w_383(segmentCurve[var0]))
                        : 1024 + GameEngine.fixedToInt((roadHalfWidth - var1) * GameEngine.um_w_383(-segmentCurve[var0]))
                );
            var1 = (cameraProgress << 10) / var0;
        } else {
            var1 = cameraProgress;
        }

        if (cameraYaw + cameraYawExtra != 0) {
            var1 = GameEngine.fixedToInt(var1 * GameEngine.cos(cameraYaw + cameraYawExtra));
            var0 = -(cameraLateral - GameEngine.fixedToInt(GameEngine.um_w_383(cameraYaw + cameraYawExtra) * var1));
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
            u_as_n[var17] = 0;
            u_ai_q[var17] = var10;
            int var18 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var16 = GameEngine.cos(var11);
            int var19 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var17] = var9;
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var15;
            slotDirX[var17] = var18;
            slotDirZ[var17] = var16;
            slotDirY[var17] = var19;
            var3 = var12 - roadHalfWidth;
            var0 = (var13);
            var1 = var15;
            var12 += convertFixedPointBits(var18, 12, 10);
            var13 += convertFixedPointBits(var16, 12, 10);
            var15 += convertFixedPointBits(var19, 12, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var13;
            var8 = var15;
            int var20 = var8;
            int var21 = var7;
            int var22 = var6;
            int var23 = var1;
            int var24 = var0;
            int var25 = var3;
            int var26 = var16;
            int var27 = var13;
            int var28 = var17;
            u_ai_aP[var28] = 0;
            u_ai_aG[var28] = 0;
            if (var21 >= 200) {
                if (var24 < 200) {
                    var25 += (var22 - var25) * (200 - var24) / (var21 - var24);
                    var23 += (var20 - var23) * (200 - var24) / (var21 - var24);
                    var24 = 200;
                }

                var5 = maybeCameraPresetParam;
                var0 = (maybeCameraPresetParam << 12) / var24;
                int var29 = maybeCameraPreset - GameEngine.fixedToInt(var23 * var0);
                int var30 = screenCenterX + GameEngine.fixedToInt(var25 * var0);
                int var31 = GameEngine.fixedToInt((roadHalfWidth << 1) * var0);
                var29 = var29 + 1 & -2;
                if (var31 < 25) {
                    var30 += var31 - 25 >> 1;
                    var31 = 25;
                } else if (var31 > 3600) {
                    int var32 = var31 - 3600;
                    var30 += (var32 >> 1) + var32 * cameraLateral / (roadHalfWidth << 1);
                    var31 = 3600;
                }

                u_ai_aN[var28] = var30;
                u_ai_aO[var28] = var29;
                u_ai_aP[var28] = var31;
            }

            if (var21 >= 200) {
                if ((var24 = var27 - convertFixedPointBits(var26, 12, 10)) < 10) {
                    var24 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aK[var28] = Math.abs((maybeCameraPresetParam << 12) / var24);
                if (var24 < 200) {
                    var24 = 200;
                }

                var11 = maybeCameraPresetParam;
                u_ai_aG[var28] = (maybeCameraPresetParam << 12) / var24;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aP[var17] = 0;
        u_ai_aG[var17] = 0;
        if (var7 >= 200 && var16 > 0) {
            int maybeCameraPresetParam3 = maybeCameraPresetParam;
            int var35 = (maybeCameraPresetParam << 12) / var7;
            var10 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var35);
            int var36 = screenCenterX + GameEngine.fixedToInt(var6 * var35);
            var11 = GameEngine.fixedToInt((roadHalfWidth << 1) * var35);
            var10 = var10 + 1 & -2;
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var15;
            if (var11 < 25) {
                var36 += var11 - 25 >> 1;
                var11 = 25;
            }

            u_ai_aN[var17] = var36;
            u_ai_aO[var17] = var10;
            u_ai_aP[var17] = var11;
            u_ai_aG[var17] = var35;
        }

        var0 = (cameraSegment);
        var1 = cameraSegment;

        for (int var37 = 0; var37 < 15; var37++) {
            if (++var1 >= segmentCount) {
                var1 = 0;
            }

            for (int var38 = 0; var38 < 4; var38++) {
                var3 = var38;
                var7 = var0;
                if ((u_ab_p[var7 * 3] & 1 << var3) != 0 && segmentRoadsideImage[(var0 << 1) + 1] != 5) {
                    var3 = var38 << 1;
                    boolean var39 = true;
                    int var40 = u_as_l[(var0 << 3) + var3 + 1];
                    var9 = slotCameraX[var37] + ((slotCameraX[var37 + 1] - slotCameraX[var37]) * var40 >> 10) + u_as_l[(var0 << 3) + var3];
                    var10 = maybeSlotCameraY[var37] + ((maybeSlotCameraY[var37 + 1] - maybeSlotCameraY[var37]) * var40 >> 10);
                    if ((var40 = var40 + slotCameraDepth[var37]) < 200) {
                        if ((var6 = um_h_321(var0, var38)) >= 0 && var37 < 14) {
                            var12 = var6 << 1;
                            var13 = slotCameraDepth[var37 + 1] + u_as_l[(var1 << 3) + var12 + 1];
                            var15 = slotCameraX[var37 + 1]
                                + (slotCameraX[var37 + 2] - slotCameraX[var37 + 1]) * u_as_l[(var1 << 3) + var12 + 1] / 1024
                                + u_as_l[(var1 << 3) + var12];
                            int var41 = maybeSlotCameraY[var37 + 1]
                                + (maybeSlotCameraY[var37 + 2] - maybeSlotCameraY[var37 + 1]) * u_as_l[(var1 << 3) + var12 + 1] / 1024;
                            var9 += (var15 - var9) * (200 - var40) / (var13 - var40);
                            var10 += (var41 - var10) * (200 - var40) / (var13 - var40);
                            var40 = 200;
                        } else {
                            var39 = false;
                        }
                    }

                    if (var39) {
                        var16 = maybeCameraPresetParam;
                        var6 = (maybeCameraPresetParam << 12) / var40;
                        u_ai_aw[(var37 << 3) + var3 + 1] = maybeCameraPreset - GameEngine.fixedToInt(var10 * var6);
                        u_ai_aw[(var37 << 3) + var3] = screenCenterX + GameEngine.fixedToInt(var9 * var6);
                        u_ai_ax[(var37 << 2) + var38] = GameEngine.fixedToInt(var6 * 16);
                    } else {
                        u_ai_ax[(var37 << 2) + var38] = 0;
                    }
                } else {
                    u_ai_ax[(var37 << 2) + var38] = 0;
                }
            }

            var0 = (var1);
        }

        int var42 = 0;
        int var43 = 0;
        int var44 = 0;
        byte var45 = 0;
        int var46;
        var3 = ((var46 = ((raceTrackIndex[var45] == 4) ? 1 : 0)) != 0) && segmentRoadsideImage[playerRacer.segmentIndex << 1] == 1 ? 1 : 0;
        var17 = u_i_ey;
        if (u_i_ey < u_ai_aO[15]) {
            var17 = u_ai_aO[15];
        }

        if (var3 == 1) {
            GameEngine.graphics.setColor(u_ai_aB[6]);
        } else {
            GameEngine.graphics.setColor(u_ai_aB[5]);
        }

        if (u_i_eB >= 0) {
            AnimatedSprite sprite = menuSprites[u_i_eB];
            var7 = var17;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, var7, 0, 0, 0);
        }

        var45 = 0;
        if (raceTrackIndex[var45] == 7) {
            var11 = (u_i_ax_l >> 1) % menuSprites[24].paletteCount;
            menuSprites[24].um_a_74(var11);
            AnimatedSprite sprite2 = menuSprites[24];
            var8 = u_i_cq >> 1;
            var7 = screenCenterX;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_169(graphics2, 0, var7, var8, 0, 0, 0);
            sprite2 = menuSprites[23];
            var13 = u_i_cq >> 1;
            var12 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite2.um_a_169(graphics3, 0, var12, var13, 0, 0, 0);
        }

        if (u_i_eu >= 0) {
            if ((var11 = menuSprites[u_i_eu].um_a_65()) > 2) {
                if ((u_i_ax_l & 2) == 0 && ++u_i_dY > var11 - 1) {
                    u_i_dY -= var11 - 1;
                }
            } else if (var11 > 1) {
                u_i_dY = 1;
            }

            boolean var52 = (var46 == 0) && ((u_i_ax_l & 2) == 0 && var11 == 2 || var11 > 2);
            var12 = u_i_ev + (((var46) != 0) ? var3 : 0);
            AnimatedSprite sprite3 = menuSprites[u_i_eu];
            int var54 = var17;
            var8 = u_i_ex;
            int var55 = var12;
            Graphics graphics4 = GameEngine.graphics;
            sprite3.um_a_169(graphics4, var55, var8, var54, 0, 0, 0);
            if (var52) {
                sprite3 = menuSprites[u_i_eu];
                int var57 = var17;
                int var58 = u_i_ex;
                int var59 = u_i_dY;
                Graphics graphics5 = GameEngine.graphics;
                sprite3.um_a_169(graphics5, var59, var58, var57, 0, 0, 0);
            }

            if (u_i_ex > 0) {
                sprite3 = menuSprites[u_i_eu];
                int var61 = u_i_ex - u_i_ez;
                int var62 = var17;
                int var63 = var61;
                int var64 = var12;
                Graphics graphics6 = GameEngine.graphics;
                sprite3.um_a_169(graphics6, var64, var63, var62, 0, 0, 0);
                if (var52) {
                    sprite3 = menuSprites[u_i_eu];
                    var61 = u_i_ex - u_i_ez;
                    var11 = var17;
                    int var66 = var61;
                    var42 = u_i_dY;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite3.um_a_169(graphics7, var42, var66, var11, 0, 0, 0);
                }
            } else if (u_i_ex + u_i_ez < GameEngine.canvasWidth) {
                sprite3 = menuSprites[u_i_eu];
                int var68 = u_i_ex + u_i_ez;
                var10 = var17;
                int var69 = var68;
                int var70 = var12;
                Graphics graphics8 = GameEngine.graphics;
                sprite3.um_a_169(graphics8, var70, var69, var10, 0, 0, 0);
                if (var52) {
                    sprite3 = menuSprites[u_i_eu];
                    var68 = u_i_ex + u_i_ez;
                    int var72 = var17;
                    int var73 = var68;
                    int var74 = u_i_dY;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite3.um_a_169(graphics9, var74, var73, var72, 0, 0, 0);
                }
            }
        }

        if (u_image_a_l != null) {
            var11 = u_image_a_l.getWidth();
            var6 = 240 / var11;

            for (int var76 = 0; var76 < var6; var76++) {
                GameEngine.graphics.drawImage(u_image_a_l, var76 * var11, var17 - 20, 0);
            }
        }

        um_e_299(0, 0, GameEngine.canvasWidth, GameEngine.canvasHeight);
        var44 = 1;
        var44 = 0;
        int var77 = 0;
        int var78 = 0;
        int var79 = 0;
        int var80 = 0;
        int var81 = 0;
        int var82 = 0;
        int var83 = 0;
        int var84 = 0;
        u_i_ep = u_i_fd;
        var43 = u_i_fd;
        var42 = u_i_ff - u_i_eX;
        var46 = u_i_fb;
        var3 = var42 + var46;
        int var85 = 0;
        int var86 = 0;
        boolean var87 = u_ab_u != null;

        for (int var88 = 14; var88 >= 0; var88--) {
            boolean var89 = false;
            boolean var90 = false;
            int var91;
            if (u_ai_aP[var88] != 0 && u_ai_aP[var88 + 1] != 0 && Math.abs(var91 = u_ai_q[var88]) < u_i_cc) {
                var17 = slotSegmentIndex[var88];
                if (var87) {
                    var85 = u_ab_u[var17];
                    var86 = u_ab_u[(var17 + 1) % segmentCount];
                }

                u_ai_aH[var88] = var43;
                u_ai_aI[var88] = var42;
                u_ai_aJ[var88] = var46;
                var7 = u_ai_aN[var88];
                var9 = u_ai_aO[var88];
                var10 = u_ai_aP[var88];
                var11 = u_ai_aN[var88 + 1];
                var6 = u_ai_aO[var88 + 1];
                var12 = u_ai_aP[var88 + 1];
                int var92 = segmentRoadFlags[var17] & 1;
                int var93 = segmentRoadFlags[var17] >> 1 & 1;
                int var94;
                if (var92 <= 0 && var93 <= 0) {
                    var15 = var7;
                    var94 = var11;
                    var16 = var10;
                    var7 = var12;
                    u_ai_aL[var88] = -roadHalfWidth;
                    u_ai_aM[var88] = roadHalfWidth;
                } else if (var92 + var93 >= laneDivisions) {
                    var15 = var7 + (var10 >> 1);
                    var94 = var11 + (var12 >> 1);
                    var16 = 0;
                    var7 = 0;
                } else {
                    var13 = var10 / laneDivisions;
                    var14 = var12 / laneDivisions;
                    var8 = var13 * var92;
                    int var95 = var14 * var92;
                    var15 = var7 + var8;
                    var16 = var10 - (var8 + var13 * var93);
                    var94 = var11 + var95;
                    var7 = var12 - (var95 + var14 * var93);
                    u_ai_aL[var88] = -roadHalfWidth + laneWidth * var92;
                    u_ai_aM[var88] = roadHalfWidth - laneWidth * var93;
                }

                if (var92 != var78 || var93 != var79) {
                    var82 = 0;
                }

                var78 = var92;
                var79 = var93;
                if (var9 >= u_i_fe && var6 <= u_i_fd) {
                    if ((var11 = slotCameraDepth[var88]) > u_i_en) {
                        var8 = (var11 - u_i_en << 8) / (15360 - u_i_en);
                    } else {
                        var8 = 0;
                    }

                    if (var6 < u_i_fe) {
                        var6 = u_i_fe;
                    }

                    if (u_ai_aJ[var88] > 0) {
                        var11 = (var17 & 1) == 0 ? 0 : 1;
                        var77 = findAngleForTan(2, var17, var11);
                        var44 = findAngleForTan(1, var17, var11);
                        var77 = blendColors(u_i_el, var77, var8);
                        var44 = blendColors(u_i_el, var44, var8);
                        var92 = findAngleForTan(2, var17, 2);
                        int var96 = findAngleForTan(1, var17, 2);
                        var92 = blendColors(u_i_el, var92, var8);
                        var96 = blendColors(u_i_el, var96, var8);
                        if ((u_ab_e[var17] & 192) == 64) {
                            var14 = u_ab_e[var17] & 15;
                            int var97 = u_aai_y[var14][var17 & 1] & 16777215;
                            boolean var98 = false;
                            boolean var99 = false;
                            var10 = (var17 + 1) % segmentCount;
                            if ((u_ab_e[var10] & 192) != 64) {
                                var98 = true;
                                var99 = true;
                                var82 = 0;
                            } else if ((u_ab_r[u_ab_e[var10] & 15] & 1) == 0 && (u_ab_r[var14] & 1) != 0) {
                                var98 = true;
                                var82 = 0;
                            } else if ((u_ab_r[u_ab_e[var10] & 15] & 2) == 0 && (u_ab_r[var14] & 2) != 0) {
                                var99 = true;
                                var82 = 0;
                            }

                            if (((var11 = u_aai_y[var14][var17 & 1]) & 16777215) != 16711935) {
                                var11 = blendColors(u_i_em, var11, var8);
                            }

                            var13 = u_ai_aR[var14];
                            var93 = u_ai_aG[var88];
                            if ((var82 == 0)) {
                                var83 = 0;
                                var84 = 0;
                                byte var100 = u_ab_r[var14];
                                var12 = u_ai_aG[var88 + 1];
                                int var101 = GameEngine.fixedToInt(var13 * var12);
                                if ((var100 & 1) != 0) {
                                    var80 = var94 - var101;
                                    var83 = 1;
                                }

                                if ((var100 & 2) != 0) {
                                    var81 = var94 + var7 + var101;
                                    var84 = 1;
                                }

                                var82 = 1;
                            }

                            var13 = GameEngine.fixedToInt(var13 * var93);
                            var10 = 0;
                            if (var97 != 1193046) {
                                if (((var83) != 0)) {
                                    int var102 = var80;
                                    var80 = var8 = var15 - var13;
                                    int var103 = var15 + 4;
                                    int var104 = var94 + 4;
                                    int var105 = var96;
                                    boolean var106 = var98;
                                    int var107 = var11;
                                    int var108 = var44;
                                    int var109 = var42;
                                    int var110 = var6;
                                    int var111 = var9;
                                    int var112 = var104;
                                    int var113 = var103;
                                    int var114 = var102;
                                    int var115 = var8;
                                    int var116 = var111;
                                    int var117;
                                    int var118;
                                    int var119;
                                    if (var114 > var115) {
                                        if (var115 < var109) {
                                            var116 = var110 + (var111 - var110) * (var109 - var114) / (var115 - var114) + 1;
                                            var115 = var109;
                                        }

                                        var116--;
                                        var117 = var115;
                                        var119 = var116;
                                        var118 = var114;
                                    } else {
                                        if (var114 < var109) {
                                            var114 = var109;
                                        }

                                        var117 = var114;
                                        var119 = var110;
                                        var118 = var115;
                                    }

                                    int var120;
                                    if ((var120 = Math.max(var113, var112)) > var109) {
                                        if (var118 > var109) {
                                            if (var106) {
                                                GameEngine.graphics.setColor(var105);
                                                int var121 = var114;
                                                fillRectClipped(0, var110, Math.max(var115, var121), u_i_fd - var110);
                                            }

                                            if (var115 > var114) {
                                                GameEngine.graphics.setColor(var107);
                                                fillTriangleClipped(var118, var116, var114, var110, var117, var116);
                                                fillRectClipped(var117, var116, var118 - var117, u_i_fd - var116);
                                            }

                                            GameEngine.graphics.setColor(var108);
                                            fillTriangleClipped(var118, var116, var114, var110, var115, var119);
                                            if (var116 != var111) {
                                                fillRectClipped(var117, var116, var118 - var117, var111 - var116);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var108);
                                        if (var120 > var118) {
                                            fillRectClipped(var118, var110, var120 - var118, var111 - var110);
                                        }
                                    }

                                    var89 = true;
                                    int var122 = var94;
                                    var10 = Math.max(var15, var122);
                                }

                                if (((var84) != 0)) {
                                    int var123 = var81;
                                    var81 = var8 = var15 + var16 + var13;
                                    int var124 = var15 + var16 - 4;
                                    int var125 = var94 + var7 - 4;
                                    int var126 = var92;
                                    boolean var127 = var99;
                                    int var128 = var11;
                                    int var129 = var77;
                                    int var130 = var3;
                                    int var131 = var10;
                                    int var132 = var6;
                                    int var133 = var9;
                                    int var134 = var125;
                                    int var135 = var124;
                                    int var136 = var123;
                                    int var137 = var8;
                                    int var138 = var133;
                                    int var139;
                                    int var140;
                                    int var141;
                                    if (var136 < var137) {
                                        if (var137 > var130) {
                                            var138 = var132 + (var133 - var132) * (var130 - var136) / (var137 - var136) + 1;
                                            var137 = var130;
                                        }

                                        var138--;
                                        var139 = var137;
                                        var140 = var136;
                                        var141 = var138;
                                    } else {
                                        if (var136 > var130) {
                                            var136 = var130;
                                        }

                                        var139 = var136;
                                        var140 = var137;
                                        var141 = var132;
                                    }

                                    int var142;
                                    if ((var142 = Math.min(var135, var134)) < var130) {
                                        if (var140 < var130) {
                                            if (var127) {
                                                GameEngine.graphics.setColor(var126);
                                                int var143 = var136;
                                                int var144 = Math.min(var137, var143);
                                                int var145 = var136;
                                                fillRectClipped(var144, var132, u_i_fb - Math.min(var137, var145), u_i_fd - var132);
                                            }

                                            if (var137 < var136) {
                                                GameEngine.graphics.setColor(var128);
                                                fillTriangleClipped(var140, var138, var136, var132, var139, var138);
                                                fillRectClipped(var140, var138, var139 - var140, u_i_fd - var138);
                                            }

                                            GameEngine.graphics.setColor(var129);
                                            fillTriangleClipped(var140, var138, var136, var132, var137, var141);
                                            if (var138 != var133) {
                                                fillRectClipped(var136, var138, var139 - var140, var133 - var138);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var129);
                                        if (var142 < var140) {
                                            if (var142 < var131) {
                                                var142 = var131;
                                            }

                                            fillRectClipped(var142, var132, var140 - var142, var133 - var132);
                                        }
                                    }

                                    var90 = true;
                                }
                            } else {
                                if (((var83) != 0)) {
                                    var89 = true;
                                }

                                if (((var84) != 0)) {
                                    var90 = true;
                                }
                            }
                        }

                        int var146 = var86;
                        int var147 = var85;
                        int var148 = var77;
                        int var149 = var44;
                        int var150 = var3;
                        int var151 = var42;
                        int var152 = var6;
                        int var153 = var9;
                        int var154 = var7;
                        int var155 = var16;
                        int var156 = var94;
                        int var157 = var15;
                        boolean var158 = var90;
                        boolean var159 = var89;
                        boolean groundHillFalling = isGroundHillFalling(var147);
                        boolean groundHillFalling2 = isGroundHillFalling(var146);
                        var147 = (var147 & 127) << 1;
                        var146 = (var146 & 127) << 1;
                        boolean var162 = var147 != 0 && !groundHillFalling;
                        boolean var163 = var146 != 0 && !groundHillFalling2;
                        if (!var159) {
                            int var164 = Math.min(Math.max(var157, var156) + 4, var150);
                            if (var151 < var164) {
                                int var165 = var149;
                                GameEngine.graphics.setColor(var149);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var151, var152, var164 - var151, var153 - var152);
                                } else if (var147 != 0 && var157 > var151) {
                                    int var166 = var153 - GameEngine.fixedToInt(GameEngine.um_w_383(var147) * (var157 - var151 + 4));
                                    if (var153 >= u_i_fd && var166 < u_i_fd) {
                                        int var167 = u_i_fr;
                                        GameEngine.graphics.setColor(var167);
                                        fillTriangleClipped(var151, var166, var151, var153, var157, var153);
                                    }

                                    GameEngine.graphics.setColor(var165);
                                    fillTriangleClipped(var151, var166, var157, var153, var156, var152);
                                    if (var146 != 0) {
                                        int var168;
                                        if ((var168 = var152 - GameEngine.fixedToInt(GameEngine.um_w_383(var146) * (var156 - var151 + 4))) < var166) {
                                            fillTriangleClipped(var151, var166, var156, var152, var151, var168);
                                        }
                                    } else if (var152 < var166) {
                                        fillTriangleClipped(var151, var152, var151, var166, var156, var152);
                                    }
                                } else {
                                    fillRectClipped(var151, var152, var164 - var151, var153 - var152);
                                    if (var146 != 0) {
                                        int var169 = var152 - GameEngine.fixedToInt(GameEngine.um_w_383(var146) * (var156 - var151 + 4));
                                        fillTriangleClipped(var151, var169, var151, var152, var156, var152);
                                    }
                                }
                            }
                        }

                        if (!var158) {
                            var157 += var155;
                            var156 += var154;
                            int var170 = Math.max(Math.min(var157, var156) - 4, var151);
                            if (var150 > var170) {
                                int var171 = var148;
                                GameEngine.graphics.setColor(var148);
                                if (!var162 && !var163) {
                                    fillRectClipped(var170, var152, var150 - var170, var153 - var152);
                                } else if (var147 != 0 && var157 < var150) {
                                    int var172 = var153 - GameEngine.fixedToInt(GameEngine.um_w_383(var147) * (var150 - var157 + 4));
                                    GameEngine.graphics.setColor(var171);
                                    if (var153 >= u_i_fd && var172 < u_i_fd) {
                                        int var173 = u_i_fs;
                                        GameEngine.graphics.setColor(var173);
                                        fillTriangleClipped(var157, var153, var150, var153, var150, var172);
                                    }

                                    fillTriangleClipped(var157, var153, var150, var172, var156, var152);
                                    if (var146 != 0) {
                                        int var174;
                                        if (var150 > var156
                                            && (var174 = var152 - GameEngine.fixedToInt(GameEngine.um_w_383(var146) * (var150 - var156 + 4))) < var172) {
                                            fillTriangleClipped(var156, var152, var150, var172, var150, var174);
                                        }
                                    } else if (var152 < var172) {
                                        fillTriangleClipped(var156, var152, var150, var172, var150, var152);
                                    }
                                } else {
                                    fillRectClipped(var170, var152, var150 - var170, var153 - var152);
                                    if (var146 != 0 && var150 > var156) {
                                        int var175 = var152 - GameEngine.fixedToInt(GameEngine.um_w_383(var146) * (var150 - var156 + 4));
                                        fillTriangleClipped(var150, var175, var156, var152, var150, var152);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_fd) {
                    if (var87 && u_ab_u[var17] != 0) {
                        u_i_fr = var44;
                        u_i_fs = var77;
                    } else {
                        u_i_fr = 16711935;
                        u_i_fs = 16711935;
                    }
                }

                if (var88 + 1 < 15) {
                    var17 = slotSegmentIndex[var88 + 1];
                }

                if ((u_ab_e[var17] & 32) != 0) {
                    var82 = 0;
                }
            }
        }

        u_ai_aI[15] = var42;
        u_ai_aJ[15] = var46;
        var44 = cameraSegment - 1;
        int[] ints = u_ai_aA;
        int[] ints2 = u_ai_r;
        var11 = u_i_dR;
        var10 = u_i_dS;
        int var178 = UIfc_m.u_i_a_m;
        int var179 = 240;
        u_i_dN = 240;
        u_i_dO = var178;
        u_i_dP = var10;
        u_i_dQ = var11;
        u_ai_ay = ints2;
        var11 = ints2.length;
        int var180 = 0;
        int[] ints3 = ints2;

        while (var180 + 240 <= var11) {
            System.arraycopy(u_ai_x, 0, ints3, var180, 240);
            var180 += 240;
        }

        if (var180 < var11) {
            System.arraycopy(u_ai_x, 0, ints3, var180, var11 - var180);
        }

        u_ai_az = ints;
        u_z_P = false;

        for (int var182 = 0; var182 < 15; var182++) {
            if (++var44 >= segmentCount) {
                var44 = 0;
            }

            for (int var183 = 0; var183 < 4; var183++) {
                if (u_ai_ax[(var182 << 2) + var183] != 0 && (var17 = um_h_321(var44, var183)) >= 0 && u_ai_ax[(var182 + 1 << 2) + var17] != 0) {
                    var43 = var183 << 1;
                    var7 = u_ai_aw[(var182 << 3) + var43 + 1];
                    var9 = u_ai_aw[(var182 << 3) + var43] - u_ai_ax[(var182 << 2) + var183];
                    var10 = u_ai_aw[(var182 << 3) + var43] + u_ai_ax[(var182 << 2) + var183];
                    var11 = var17 << 1;
                    var6 = u_ai_aw[(var182 + 1 << 3) + var11] - u_ai_ax[(var182 + 1 << 2) + var17];
                    var12 = u_ai_aw[(var182 + 1 << 3) + var11] + u_ai_ax[(var182 + 1 << 2) + var17];
                    if ((var13 = u_ai_aw[(var182 + 1 << 3) + var11 + 1]) < var7
                        && var7 > 0
                        && (var10 > 0 || var12 > 0)
                        && var13 < GameEngine.canvasHeight
                        && (var9 < 240 || var6 < 320)) {
                        int var184 = var13 - u_ai_aO[15];
                        int var185 = var7 - u_ai_aO[15];
                        byte var186 = 4;
                        int var187 = var185;
                        int var188 = var10;
                        var11 = var9;
                        var10 = var184;
                        var178 = var12;
                        var179 = var6;
                        new StringBuffer().append("drawXPerspective the topY is").append(var10).append(". The bottomY is ").append(var187);
                        var180 = var187 - var10;
                        int var189 = ((var43 = var11 - var179) << 12) / var180;
                        int var190 = ((var42 = var188 - var178) << 12) / var180;
                        if (var10 < 0) {
                            var179 = GameEngine.fixedToInt((var179 << 12) - var189 * var10);
                            var178 = GameEngine.fixedToInt((var178 << 12) - var190 * var10);
                            var10 = 0;
                        }

                        if (var187 > u_i_dO) {
                            var187 = u_i_dO;
                        }

                        var79 = 0;
                        var78 = 0;
                        var81 = var179 << 12;
                        var82 = var178 << 12;
                        int var191 = var10;
                        int var192 = var10 * u_i_dN;

                        while (var191 < var187) {
                            var83 = GameEngine.fixedToInt(var81);
                            var84 = GameEngine.fixedToInt(var82);
                            if (var83 <= var84 && var84 >= 0 && var83 <= u_i_dN - 1) {
                                u_z_P = true;
                                int var193;
                                var80 = (var193 = var79 * u_i_dP) << 12;
                                int var194;
                                var85 = ((var194 = u_i_dP - 1) << 12) / (var84 - var83);
                                if (var83 < 0) {
                                    var80 -= var83 * var85;
                                    var83 = 0;
                                }

                                if (var84 >= u_i_dN) {
                                    var84 = u_i_dN - 1;
                                }

                                while (var83 < var84) {
                                    var86 = GameEngine.fixedToInt(var80);
                                    u_ai_ay[var192 + var83] = u_ai_az[var86];
                                    var80 += var85;
                                    var83++;
                                }
                            }

                            var81 += var189;
                            var82 += var190;
                            var192 += u_i_dN;
                            var78 += 4096;
                            if ((var79 = GameEngine.fixedToInt(var78)) >= u_i_dQ) {
                                var78 = (var79 -= u_i_dQ) << 12;
                            }

                            var191++;
                        }
                    }
                }
            }
        }

        if (u_z_P) {
            int var195 = u_ai_aO[15];
            var6 = u_i_dO;
            var43 = u_i_dN;
            var44 = var195;
            var7 = u_i_dN;
            int[] ints4 = u_ai_ay;
            Graphics graphics10 = GameEngine.graphics;
            GameEngine.um_a_175(GameEngine.graphics, ints4, 0, var7, 0, var44, var43, var6, true, true, 0);
            u_z_P = false;
        }

        for (int var198 = 0; var198 < racers.length; var198++) {
            projectRaceEntity(racers[var198], true);
        }

        for (int var199 = 0; var199 < itemProjectiles.length; var199++) {
            if (itemProjectiles[var199].isActive) {
                projectRaceEntity(itemProjectiles[var199], true);
            }
        }

        if (u_i_dM == 1) {
            um_ak_217();
        }

        um_b_250(false);
        RaceEffects.um_h_317();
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

    static int um_g_310(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_h_318(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_i_326(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_j_333(int var0) {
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
                    RaceEntity[] var5 = u_aaof_a[var2];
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

    private static void um_h_322(int var0, int var1) {
        int var2 = var0 - u_i_eX;
        int var3 = var1 - u_i_eY;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_eX = var0;
        u_i_eY = var1;
    }

    private static void um_e_299(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_eX;
        var1 -= u_i_eY;
        var0 = var4;
        GameEngine.um_b_249(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_165(GameEngine.graphics)) + GameEngine.um_c_268(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_247(GameEngine.graphics)) + GameEngine.um_d_288(GameEngine.graphics);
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
            GameEngine.um_c_270(GameEngine.graphics, var0, var1, var2, var3);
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
            int var0 = u_i_fb - 2;
            int var1 = u_i_fc - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_eX;
            var3 -= u_i_eY;
            var4 = var5;
            GameEngine.um_a_168(GameEngine.graphics, var4, var3, var2, var1);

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

                    GameEngine.um_c_264(
                        120 + GameEngine.fixedToInt(var2 * 20),
                        170 + GameEngine.fixedToInt(var1 * 20),
                        120 - u_i_cd + GameEngine.fixedToInt(var2 * var8),
                        170 + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_299(0, 0, GameEngine.canvasWidth, GameEngine.canvasHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            u_aai_h[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            u_aai_h[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    private static void um_b_250(boolean var0) {
        if (u_i_V_l > 0 && (u_i_V_l = u_i_V_l - frameDeltaFixed) < 0) {
            u_i_V_l = 0;
        }

        u_z_a_l = false;
        u_i_cd = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var1 = 12; var1 >= 0; var1--) {
            for (byte var2 = 0; var2 <= (var0 ? 16 : 0); var2 += 16) {
                int var3 = var1 + var2;
                int var4 = slotSegmentIndex[var3];
                um_e_299(0, 0, GameEngine.canvasWidth, u_ai_aH[var3]);
                int var5;
                if ((var2 == 0 || slotSegmentIndex[var3] != slotSegmentIndex[var3 - var2]) && Math.abs(var5 = u_ai_q[var3]) < u_i_cc) {
                    for (int var6 = 0; var6 < objectSlotsPerSegment; var6++) {
                        short var7;
                        if ((var7 = u_as_b_l[var4 * objectSlotsPerSegment + var6]) != 0
                            && var3 <= var2 + 15
                            && (var7 & '\uf000') == 4096
                            && (var7 & 768) != 0) {
                            drawSceneryObjectIfVisible(var7, var3, 0);
                        }
                    }
                }
            }
        }

        int var8 = 1;
        u_i_ep = u_i_fd;
        int var9 = u_i_fd;
        int var10 = u_i_ff - u_i_eX;
        var8 = u_i_fb;

        for (int var11 = 0; var11 < 15; var11++) {
            int var12;
            if (u_ai_aP[var11] != 0 && u_ai_aP[var11 + 1] != 0 && Math.abs(var12 = u_ai_q[var11]) < u_i_cc) {
                int var13 = slotSegmentIndex[var11];
                u_ai_aH[var11] = var9;
                u_ai_aI[var11] = var10;
                u_ai_aJ[var11] = var8;
                int var14 = u_ai_aN[var11];
                int var15 = u_ai_aO[var11];
                int var16 = u_ai_aP[var11];
                int var17 = u_ai_aN[var11 + 1];
                int var18 = u_ai_aO[var11 + 1];
                int var19 = u_ai_aP[var11 + 1];
                var12 = segmentRoadFlags[var13] & 1;
                int var20 = segmentRoadFlags[var13] >> 1 & 1;
                if (var15 >= u_i_fe && var18 <= u_i_fd) {
                    if (var15 < var18) {
                        if (var15 < var9) {
                            var9 = var15 + 1;
                        }

                        u_ai_aH[var11] = var9;
                    } else if (var15 >= var18) {
                        int var21 = var15;
                        if (var15 >= u_i_ep) {
                            var21 = u_i_ep - 2;
                        } else if (var21 >= u_i_fd) {
                            var21 = u_i_fd - 2;
                        }

                        if (var18 < u_i_fe) {
                            var18 = u_i_fe;
                        }

                        if (var21 >= var18 && u_ai_aJ[var11] > 0) {
                            if (var12 + var20 < laneDivisions) {
                                if (segmentRoadsideImage[(var13 << 1) + 1] != 6) {
                                    um_a_203(
                                        u_aai_k[segmentRoadsideImage[var13 << 1]], var18, var15, var17, var17 + var19, var14, var14 + var16, var12, var20, 0
                                    );
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var18, screenWidth + 20, var15 - var18);
                                }

                                u_i_ep = var21 + 2;
                            } else {
                                u_i_ep = var18;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aI[15] = var10;
        u_ai_aJ[15] = var8;

        for (int var22 = 12; var22 >= 0; var22--) {
            for (byte var23 = 0; var23 <= (var0 ? 16 : 0); var23 += 16) {
                int var24 = var22 + var23;
                int var25;
                if ((var23 == 0 || slotSegmentIndex[var24] != slotSegmentIndex[var24 - var23]) && Math.abs(var25 = u_ai_q[var24]) < u_i_cc) {
                    um_e_299(0, 0, GameEngine.canvasWidth, u_ai_aH[var24]);
                    var25 = slotSegmentIndex[var24];
                    var8 = slotCameraDepth[var24];
                    if (var25 == 0 && var8 > 200) {
                        var8 = 16777215;
                        drawStartLineRow(3, var24, var8);
                        drawStartLineRow(2, var24, var8);
                        drawStartLineRow(1, var24, var8);
                        drawStartLineRow(0, var24, var8);
                    }

                    for (int var26 = 0; var26 < objectSlotsPerSegment; var26++) {
                        int var27;
                        if ((var27 = u_as_b_l[var25 * objectSlotsPerSegment + var26]) != 0 && var24 <= var23 + 15) {
                            if ((var27 & 61440) == 20480) {
                                drawSceneryObjectIfVisible(7, var24, -2560 + ((var27 & 15) << 9));
                            } else if ((var27 & 61440) == 28672) {
                                drawSceneryObjectIfVisible(8, var24, -1536 + ((var27 & 15) << 9));
                            } else if ((var27 & 61440) != 16384 && (var27 & 61440) != 40960) {
                                if ((var27 & 61440) == 4096) {
                                    boolean var28 = (var27 & 0xFF) == u_i_R_l;
                                    boolean var29 = (var27 & 2048) != 0;
                                    if ((var27 & 0xFF) > 3 && !var28) {
                                        if ((var27 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var27, var24, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var28 && var28 && u_ai_p[var25] != 1) {
                                        if (var29) {
                                            if (u_i_Q_l > roadHalfWidth - laneWidth || u_i_Q_l < -roadHalfWidth + laneWidth) {
                                                u_i_Q_l = (u_i_dK = -u_i_dK) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var24, u_i_Q_l, 0, 0);
                                            var27 = u_i_dK > 0 ? 1 : 0;
                                            if (ints != null && u_od_a_l != null) {
                                                u_od_a_l.um_b_232(ints[0], ints[1], Math.min(ints[2], 4096), var27);
                                            }

                                            if (gameState == 42) {
                                                u_i_Q_l = u_i_Q_l + u_i_dK;
                                            }
                                        } else {
                                            if (u_i_P_l > roadHalfWidth - laneWidth || u_i_P_l < -roadHalfWidth + laneWidth) {
                                                u_i_P_l = (u_i_dJ = -u_i_dJ) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var24, u_i_P_l, 0, 0);
                                            var27 = u_i_dJ > 0 ? 1 : 0;
                                            if (ints2 != null && u_od_a_l != null) {
                                                u_od_a_l.um_b_232(ints2[0], ints2[1], Math.min(ints2[2], 4096), var27);
                                            }

                                            if (gameState == 42) {
                                                u_i_P_l = u_i_P_l + u_i_dJ;
                                            }
                                        }
                                    }
                                } else if ((var27 & 61440) == 8192) {
                                    var9 = var24;
                                    short var32 = (short)var27;
                                    var10 = (var27 & 3840) >> 8;
                                    int var33 = 0;
                                    if (raceVariantIndex[var33] == var10) {
                                        var27 = (short)(var32 & 255);
                                        var33 = (byte)0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var33]];
                                        var33 = (byte)0;
                                        int var35;
                                        var33 = ((var35 = ints3[raceVariantIndex[var33]][var27]) & 28672) >> 12;
                                        boolean var36 = (var35 & 256) != 0;
                                        boolean var37 = (var35 & 32768) != 0;
                                        if ((
                                                var33 == playerRacer.lap
                                                    || var37
                                                    || var33 == playerRacer.lap + 1 && playerRacer.segmentIndex + 15 >= segmentCount + slotSegmentIndex[var9]
                                            )
                                            && (var36 && u_i_dM == 2 || !var36)) {
                                            int var38 = var35 & 3072;
                                            if ((var35 & 0xFF000000) == -16777216) {
                                                int var39;
                                                switch (var39 = var35 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            int var40 = var35;
                                                            var27 = (short)(var9);
                                                            var10 = (var40 & 983040) >> 16;
                                                            var9 = -1536 + (var10 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var27, var9, 0, 0)) != null
                                                                && RaceEffects.u_od_a != null
                                                                && (u_ab_c[slotSegmentIndex[var27]] & 1 << var10) == 0) {
                                                                if (u_ai_d_l[var10] != -99999) {
                                                                    u_ai_d_l[var10] = var9;
                                                                }

                                                                u_z_a_l = true;
                                                                RaceEffects.u_od_a.um_b_232(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var39 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var42 = var39 == 10;
                                                            int var43 = var35;
                                                            var27 = (short)(var9);
                                                            var9 = (var43 & 983040) >> 16;
                                                            var33 = -1536 + (var9 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var27, var33, 0, 0)) != null
                                                                && RaceEffects.u_od_b != null
                                                                && RaceEffects.u_ob_b != null
                                                                && (u_ab_d[slotSegmentIndex[var27]] & 1 << var9) == 0) {
                                                                if (var42) {
                                                                    RaceEffects.u_ob_b.um_b_232(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.u_od_b.um_b_232(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var45 = laneWidth >> 1;
                                                            int var46 = (var35 & 983040) >> 16;
                                                            drawBoostPad(var45 + var46 * laneWidth - roadHalfWidth, var9, var39 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var9, -2560 + ((var35 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var9, -1536 + ((var35 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var35 & 0xFF) > 3) {
                                                um_h_323(var35, var9, 0, var38);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var9 = laneWidth >> 1;
                                var10 = var27 & 15;
                                drawBoostPad(var9 + var10 * laneWidth - roadHalfWidth, var24, (var27 & 61440) == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var47 = 0; var47 < dynamicRoadObjects.length; var47 += 4) {
                            var9 = dynamicRoadObjects[var47] & 65535;
                            var10 = dynamicRoadObjects[var47] >>> 24;
                            int var48 = dynamicRoadObjects[var47] >> 16 & 0xFF;
                            int[] ints6;
                            if (var9 == var25
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var24, dynamicRoadObjects[var47 + 1], dynamicRoadObjects[var47 + 2], dynamicRoadObjects[var47 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var10) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_90(var48, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var10);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var50 = 0; var50 <= (var0 ? 16 : 0); var50 += 16) {
                int var51 = var22 + var50;
                um_e_299(0, 0, GameEngine.canvasWidth, u_ai_aH[var51]);
                int var52;
                if ((var50 == 0 || slotSegmentIndex[var51] != slotSegmentIndex[var51 - var50])
                    && Math.abs(var52 = u_ai_q[var51]) < u_i_cc
                    && var51 <= var50 + 15) {
                    RaceEntity[] var53 = u_aaof_a[var51];
                    short var54 = u_as_n[var51];

                    for (int var55 = 0; var55 < var54; var55++) {
                        var53[var55].um_a_66();
                    }
                }
            }
        }

        um_e_299(0, 0, GameEngine.canvasWidth, GameEngine.canvasHeight);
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
        maybeCameraPresetParam2 = (maybeCameraPresetParam << 12) / var5;
        int var8 = screenCenterX + GameEngine.fixedToInt(var4 * maybeCameraPresetParam2);
        int var9 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
        var5 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * maybeCameraPresetParam2);
        int var10;
        if ((var10 = GameEngine.fixedToInt((slotDirZ[var1] << 7) * (var0 + 1)) + slotCameraDepth[var1]) == 0) {
            var10 = 1;
        }

        int maybeCameraPresetParam3 = maybeCameraPresetParam;
        maybeCameraPresetParam3 = (maybeCameraPresetParam << 12) / var10;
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
            u_aai_i = new int[var0 = um_g_308()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_151("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_x_386(var1);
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
                        u_aaai_c[var1][1][var4 + 1] = um_m_349(GameEngine.readShortLE());
                    }

                    u_aai_i[var1][7] = GameEngine.readShortLE() << 12;
                    int[] ints = u_aai_i[var1];
                    int var6 = GameEngine.readShortLE();
                    byte var7 = 8;
                    ints[8] = convertFixedPointBits(var6, 8, 12);
                    u_aai_i[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    u_aai_i[var1][10] = GameEngine.readShortLE();
                    u_aai_i[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var8 = 0; var8 < 11; var8++) {
                        u_aai_i[var1][var8 + 12] = GameEngine.readByte() & 0xFF;
                    }

                    u_aai_i[var1][23] = (GameEngine.readByte() & 0xFF) * 10;
                }

                GameEngine.um_i_325();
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

        racer.um_a_90(0, 0, 0, 0, 0);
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

    private static int km_H_31(int var0) {
        switch (var0) {
            case 52:
                return 0;
            case 53:
            case 55:
            case 57:
            case 59:
            case 61:
            case 63:
            case 65:
            case 67:
            case 69:
            default:
                return 0;
            case 54:
                return 1;
            case 56:
                return 2;
            case 58:
                return 3;
            case 60:
                return 4;
            case 62:
                return 5;
            case 64:
                return 7;
            case 66:
                return 6;
            case 68:
                return 8;
            case 70:
                return 9;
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
        if (u_ai_ae != null) {
            u_ai_ae = null;
        }

        u_ai_ae = new int[10];

        for (int var0 = 0; var0 < u_ai_ae.length; var0++) {
            u_ai_ae[var0] = -1;
        }

        u_ai_ae[0] = u_i_bt_l;
        u_i_ce = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = u_i_bt_l;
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

                int var13 = ints[GameEngine.randomRange(0, 10)];
                boolean var14 = false;

                for (int var15 = 0; var15 < u_ai_ae.length; var15++) {
                    if (u_ai_ae[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_ae[u_i_ce] = var13;
                    u_i_ce++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].u_i_J = var2;
            } while (racers[var1].u_i_J == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_223(getDriverNameTextId(var2));
            racers[var1].characterType = km_H_31(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void um_H_22() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_a_74(0);
        menuSprites[playerSpriteId].um_a_84(0, 1, 127);
        int var0 = RacerTuning.u_ai_c_r[km_H_31(playerSpriteId)];
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_69(3);
        playerRacer.allStarLoopFrames = menuSprites[var0].um_a_69(0);

        for (int var1 = 0; var1 < 22; var1++) {
            UCls_e.um_a_83(playerSpriteId, var1, 6);
        }

        UCls_e.um_b_230(playerSpriteId, 4, 6);

        for (int var2 = 43; var2 <= 48; var2++) {
            UCls_e.um_a_83(playerSpriteId, var2, 6);
        }

        UCls_e.um_a_83(playerSpriteId, 23, 6);
        UCls_e.um_b_230(playerSpriteId, 2, 6);
        RaceEntity.u_oq_a = menuSprites[playerSpriteId];
        RaceEntity.u_oq_b = menuSprites[71];
        RaceEntity.u_i_F = menuSprites[playerSpriteId].um_a_69(2);
        RaceEntity.u_oq_c = menuSprites[76];
        RaceEntity.u_ob_h = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.u_ob_i = new AlphaSpriteAnimator(72, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
        UCls_e.um_a_83(74, 20, 6);
    }

    private static void um_I_25() {
        for (int var0 = 0; var0 < racers.length - 1; var0++) {
            int var1 = racers[var0].spriteId;
            int var2 = RacerTuning.u_ai_c_r[km_H_31(var1)];
            racers[var0].paletteIndex = 0;
            racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_69(3);
            racers[var0].allStarLoopFrames = menuSprites[var2].um_a_69(0);
            menuSprites[racers[var0].spriteId].um_a_84(0, 1, 127);
            UCls_e.um_a_83(var1, 5, 6);
            UCls_e.um_a_83(var1, 2, 6);
            UCls_e.um_a_83(var1, 13, 6);
            UCls_e.um_a_83(var1, 16, 6);
        }

        for (int i = 0; i < um_g_308(); i++) {
            int var4;
            if ((var4 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var4);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ad.length; var0++) {
            int var1 = menuSprites[u_ai_ad[var0]].um_a_65();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_e.um_a_83(u_ai_ad[var0], var2, 6);
            }
        }

        UCls_e.um_a_83(74, 44, 6);

        for (int var3 = 0; var3 < u_ai_ad.length; var3++) {
            unloadMenuSprite(u_ai_ad[var3]);
        }
    }

    private static void um_K_31() {
        um_j_334(playerSpriteId);
        um_j_334(74);
        um_j_334(71);
        um_j_334(76);
        um_j_334(77);
        um_j_334(33);
        um_j_334(34);
        um_j_334(37);
        um_j_334(35);
        um_j_334(38);
        um_j_334(36);
        um_j_334(81);
        um_j_334(13);
        um_j_334(14);
        um_j_334(11);
        if (selectedEventCategory == 6) {
            um_j_334(12);
        }

        um_j_334(32);
        um_j_334(28);
        um_j_334(27);
        um_j_334(29);
        um_j_334(30);
        um_j_334(75);
        um_j_334(31);

        for (int var0 = 0; var0 < RacerTuning.u_ai_c_r.length; var0++) {
            um_j_334(RacerTuning.u_ai_c_r[var0]);
        }

        for (int var1 = 0; var1 < u_ai_ad.length; var1++) {
            um_j_334(u_ai_ad[var1]);
        }

        um_j_334(50);

        for (int i = 0; i < um_g_308(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        um_j_334(73);
        requireMenuSpriteWith(72, 1, false, false);
        um_j_334(78);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_66();
            }

            var0.sprite = null;
        }
    }

    private static void um_c_271(boolean param0) throws Exception { int var0 = param0 ? 1 : 0;
        switch (loadStep) {
            case 0:
                if (((var0) != 0)) {
                    um_d_290(false);
                } else {
                    u_aaai_e = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(10);

                    for (int i = 0; i < um_g_308(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }
                    }

                    u_aimage_b_l[5] = null;
                    SoundManager.um_c_257(9);
                    SoundManager.um_c_257(10);
                    SoundManager.um_c_257(11);
                    System.gc();
                }

                try {
                    Thread.sleep(1000L);
                } catch (Exception e) {
                }

                byte var3 = 0;
                int var4 = 0 + raceTrackIndex[var3];

                try {
                    GameEngine.um_a_151("/7");
                    byte[] bytes = GameEngine.um_a_76(var4);
                    GameEngine.um_i_325();
                    DataInputStream in;
                    u_as_j = new short[(u_i_dG = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort()) * 3];

                    for (int var7 = 0; var7 < u_i_dG; var7++) {
                        u_as_j[var7 * 3] = in.readShort();
                        u_as_j[var7 * 3 + 1] = in.readByte();
                        u_as_j[var7 * 3 + 2] = in.readByte();
                    }
                } catch (Exception e2) {
                    new StringBuffer().append("loadMiniMap: ").append(e2);
                }

                u_ai_r = AnimatedSprite.u_ai_a_q;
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
                    u_ai_aG = new int[32];
                    u_ai_aH = new int[32];
                    u_ai_aI = new int[32];
                    u_ai_aJ = new int[32];
                    u_as_n = new short[32];
                    u_aaof_a = new RaceEntity[32][10];
                    u_ai_aN = new int[32];
                    u_ai_aO = new int[32];
                    u_ai_aP = new int[32];
                    u_ai_aK = new int[32];
                    u_ai_aL = new int[32];
                    u_ai_aM = new int[32];
                    u_ai_aV = new int[4];
                    return;
                }
                break;
            case 6:
                byte var9 = 0;
                um_L_36(raceTrackIndex[var9]);
                engineClassPercent = 70 + 15 * menuSelections[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.um_a_151("/9");
                var0 = (byte)0;
                if (raceTrackIndex[var0] == 7) {
                    um_a_122(24, true);
                    um_a_122(23, true);
                }

                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                }

                if (u_i_eu >= 0) {
                    um_a_122(u_i_eu, false);
                }

                if (u_i_eB >= 0) {
                    um_a_122(u_i_eB, false);
                }

                if (u_i_eE >= 0) {
                    um_a_122(u_i_eE, false);
                }

                GameEngine.um_i_325();
                u_i_eL = u_ai_aB[5];
                u_i_el = u_ai_aB[7];
                u_i_em = u_ai_aB[9];
                if (u_i_eu >= 0) {
                    menuSprites[u_i_eu].um_a_74(0);
                    menuSprites[u_i_eu].um_a_86(0, 0, -1, -1);
                    AnimatedSprite sprite;
                    (sprite = menuSprites[u_i_eu]).um_a_182(true);
                    u_i_ez = menuSprites[u_i_eu].um_f_302(0);
                    menuSprites[u_i_eu].um_g_310(0);
                } else {
                    u_i_ez = GameEngine.canvasWidth << 1;
                }

                var0 = (u_i_ez);
                u_i_eA = (u_i_ez << 12) / 360;
                if (u_i_eB >= 0) {
                    menuSprites[u_i_eB].um_a_86(0, 0, -1, -1);
                    AnimatedSprite sprite2;
                    (sprite2 = menuSprites[u_i_eB]).um_a_182(true);
                    u_i_eJ = menuSprites[u_i_eB].um_f_302(0);
                    menuSprites[u_i_eB].um_g_310(0);
                    var0 = (u_i_eJ);
                    u_i_eK = u_i_eJ << 12;
                } else {
                    u_i_eK = (u_i_eJ = GameEngine.canvasWidth << 1) << 12;
                }

                if (u_i_eE >= 0) {
                    menuSprites[u_i_eE].um_a_86(0, 0, -1, -1);
                    AnimatedSprite sprite3;
                    (sprite3 = menuSprites[u_i_eE]).um_a_182(true);
                }

                u_aai_k = new int[u_as_m.length][];
                u_aimage_c_l = new Image[u_as_m.length];
                GameEngine.um_a_151("/10");
                loadSubIndex = 0;
                return;
            case 8:
                um_ah_214();
                if (u_aimage_a_l == null) {
                    u_aimage_a_l = new Image[3];
                }

                if (u_aai_j == null) {
                    u_aai_j = new int[3][];
                }

                try {
                    u_aimage_a_l[0] = loadImageFromPack(1);
                    u_aimage_a_l[1] = loadImageFromPack(2);
                    u_aimage_a_l[2] = loadImageFromPack(0);
                    break;
                } catch (Exception e3) {
                    return;
                }
            case 9:
                u_aimage_c_l[loadSubIndex] = loadImageFromPack(u_as_m[loadSubIndex]);
                if (++loadSubIndex < u_as_m.length) {
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 10:
                um_M_38(loadSubIndex++);
                if (loadSubIndex < u_as_m.length) {
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 11:
                convertBoostPadImages();
                um_c_263(0, 40, 20);
                GameEngine.um_i_325();
                return;
            case 12:
                GameEngine.um_j_332();
                GameEngine.um_a_154(u_str_k, 2);
                GameEngine.um_i_325();
                if (!u_z_w_l || u_i_bG == 0) {
                    GameEngine.um_a_151("/3");
                    um_F_16();
                    (playerRacer = new RaceEntity(0)).u_i_J = getDriverField(u_i_bt_l, 0);
                    applyDriverStats(playerRacer.u_i_J, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bt_l);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bt_l);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_223(getDriverNameTextId(u_i_bt_l));
                    playerRacer.characterType = km_H_31(playerSpriteId);
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.um_i_325();
                }

                System.gc();
                itemProjectiles = new RaceEntity[10];

                for (int var14 = 0; var14 < 10; var14++) {
                    itemProjectiles[var14] = new RaceEntity(2);
                    itemProjectiles[var14].gearTopSpeeds = new int[1];
                    itemProjectiles[var14].gearTopSpeeds[0] = 341333;
                }

                return;
            case 13:
                if (!u_z_w_l || u_i_bG == 0) {
                    um_G_19();
                }

                GameEngine.um_i_325();
                System.gc();
                return;
            case 14:
                GameEngine.um_j_332();
                GameEngine.um_a_154(u_str_k, 3);
                GameEngine.um_i_325();
                return;
            case 15:
                System.gc();
                return;
            case 16:
                um_K_31();
                GameEngine.um_a_151("/9");
                return;
            case 17:
                while (loadSubIndex < 82 && !u_az_a_l[loadSubIndex]) {
                    loadSubIndex++;
                    loadProgress++;
                }

                if (loadSubIndex < 82) {
                    um_a_122(loadSubIndex, false);
                    u_az_a_l[loadSubIndex] = false;
                    loadSubIndex++;
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                GameEngine.um_i_325();
                return;
            case 18:
                System.gc();
                return;
            case 19:
                UCls_e.um_a_80(81, 25);
                um_k_340(81);
                um_k_340(13);
                um_k_340(14);
                um_k_340(11);
                if (selectedEventCategory == 6) {
                    um_k_340(12);
                }

                um_k_340(71);
                menuSprites[72].um_b_227(0, 1);
                menuSprites[72].um_a_86(0, 0, -1, -1);
                AnimatedSprite sprite4;
                (sprite4 = menuSprites[72]).um_a_182(true);
                menuSprites[73].um_b_227(0, 1);
                menuSprites[73].um_a_86(0, 0, -1, -1);
                AnimatedSprite sprite5;
                (sprite5 = menuSprites[73]).um_a_182(true);
                menuSprites[34].um_a_80(0, 187);
                menuSprites[78].um_b_227(0, 1);
                um_k_340(78);
                int var17 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[74].um_a_80(0, var17);
                um_k_340(74);
                return;
            case 20:
                u_oq_a_l = menuSprites[81];
                RaceEntity.u_ob_a_f = new AlphaSpriteAnimator(false);
                byte var18 = 0;
                um_Z_64(raceTrackIndex[var18]);
                UCls_e.um_b_230(27, 0, 6);
                unloadMenuSprite(27);
                System.gc();

                try {
                    Thread.sleep(500L);
                } catch (Exception e4) {
                }

                menuSprites[32].paletteCount = 1;
                UCls_j.um_b_230(32, 0, 6);
                UCls_e.um_b_230(32, 3, 6);
                UCls_e.um_b_230(32, 1, 6);
                UCls_e.um_b_230(32, 2, 6);
                UCls_j.um_b_230(29, 0, 6);
                unloadMenuSprite(29);
                UCls_j.um_b_230(33, 7, 6);
                UCls_j.um_b_230(33, 3, 6);
                UCls_e.um_b_230(33, 6, 6);
                UCls_j.um_a_83(33, 19, 6);
                UCls_e.um_b_230(33, 0, 6);
                UCls_e.um_b_230(33, 1, 6);
                UCls_e.um_b_230(33, 8, 6);
                UCls_e.um_b_230(33, 2, 6);
                unloadMenuSprite(33);
                UCls_e.um_b_230(77, 0, 6);
                unloadMenuSprite(77);
                System.gc();

                try {
                    Thread.sleep(500L);
                } catch (Exception e5) {
                }

                UCls_e.um_b_230(34, 0, 6);
                UCls_e.um_b_230(34, 2, 6);
                unloadMenuSprite(34);
                UCls_e.um_b_230(30, 0, 6);
                unloadMenuSprite(30);
                UCls_e.um_b_230(37, 0, 6);
                unloadMenuSprite(37);
                UCls_e.um_b_230(75, 0, 6);
                UCls_e.um_b_230(75, 1, 6);
                UCls_e.um_b_230(75, 2, 6);
                unloadMenuSprite(75);
                UCls_e.um_b_230(36, 0, 6);
                unloadMenuSprite(36);
                UCls_e.um_b_230(38, 0, 6);
                unloadMenuSprite(38);
                UCls_e.um_b_230(35, 0, 6);
                unloadMenuSprite(35);
                UCls_e.um_a_80(31, 0);
                UCls_e.um_a_80(31, 1);
                UCls_e.um_a_80(31, 2);
                unloadMenuSprite(31);
                System.gc();

                try {
                    Thread.sleep(500L);
                } catch (Exception e6) {
                }

                for (int var22 = 0; var22 < racers.length; var22++) {
                    racers[var22].u_ob_b_f = new AlphaSpriteAnimator(false);
                    racers[var22].u_ob_e = new AlphaSpriteAnimator(false);
                    racers[var22].u_ob_f = new AlphaSpriteAnimator(false);
                    racers[var22].u_ob_d = new AlphaSpriteAnimator(false);
                    racers[var22].u_ob_c_f = new AlphaSpriteAnimator(false);
                    racers[var22].u_od_a_f = new UCls_d(false);
                    racers[var22].u_ob_g = new AlphaSpriteAnimator(false);
                }

                RaceEffects.km_a_87();
                UCls_j.um_a_83(28, 21, 6);
                return;
            case 21:
                UCls_e.um_a_83(72, 0, 6);
                UCls_e.um_a_83(72, 1, 6);
                UCls_e.um_a_83(72, 2, 6);
                UCls_e.um_a_83(72, 3, 6);
                UCls_e.um_a_83(72, 4, 6);
                UCls_e.um_a_83(72, 5, 6);
                UCls_e.um_b_227(72, 0);
                unloadMenuSprite(72);
                return;
            case 22:
                um_I_25();
                setupProjectileSprites();
                return;
            case 23:
                um_H_22();

                for (int var23 = 0; var23 < RacerTuning.u_ai_c_r.length; var23++) {
                    UCls_e.um_b_230(RacerTuning.u_ai_c_r[var23], 0, 6);
                }

                for (int var24 = 0; var24 < RacerTuning.u_ai_c_r.length; var24++) {
                    unloadMenuSprite(RacerTuning.u_ai_c_r[var24]);
                }

                System.gc();
                return;
            case 24:
                loadSubIndex = 0;
                GameEngine.um_a_151("/12");
                return;
            case 25:
                um_ai_215();
                return;
            case 26:
                prepareRaceSprites();
                return;
            case 27:
                for (int var25 = 0; var25 < 137; var25++) {
                    int var26 = var25;
                    u_aoq_b[var26] = null;
                }

                System.gc();
                return;
            case 28:
                var0 = (byte)0;
                um_m_350(u_i_az_l = 0 + raceTrackSlot[var0]);
                redrawFrameCounter = 12;
                um_m_350(8);
                um_m_350(11);
                um_m_350(10);
                um_m_350(12);
                um_m_350(13);
                um_m_350(14);
                um_m_350(15);
                um_m_350(16);
                um_m_350(17);
                um_m_350(18);
                um_m_350(19);
                um_m_350(23);
                um_m_350(24);
                um_m_350(20);
                um_m_350(21);
                um_m_350(22);
                um_m_350(26);
                um_m_350(27);
                GameEngine.um_a_151("/8");
                return;
            case 29:
                um_L_34();
                return;
            case 30:
                GameEngine.um_i_325();
                um_d_281(2, 15);
                um_d_281(2, 17);
                um_d_281(1, 20);
                um_d_281(1, 22);
                um_d_281(2, 26);
                um_d_281(2, 27);
                um_d_281(2, 18);
                return;
            case 31:
                isRaceLoaded = false;
                u_i_V_l = 0;
        }
    }

    private static void um_d_290(boolean param0) { int var0 = param0 ? 1 : 0;
        if (((var0) != 0)) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_q = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aG = null;
            u_ai_aH = null;
            u_ai_aI = null;
            u_ai_aJ = null;
            u_as_n = null;
            u_aaof_a = null;
            u_ai_aN = null;
            u_ai_aO = null;
            u_ai_aP = null;
            u_ai_aK = null;
            u_ai_aL = null;
            u_ai_aM = null;
            u_ai_aV = null;
            u_as_j = null;
            u_oq_a_l = null;
            RaceEntity.u_oq_b = null;
            RaceEntity.u_oq_a = null;
            RaceEntity.u_ob_a_f = null;
            RaceEntity.u_oq_c = null;
            RaceEntity.u_ob_h = null;
            RaceEntity.u_ob_i = null;
            unloadMenuSprite(playerSpriteId);
            unloadMenuSprite(74);
            unloadMenuSprite(71);
            unloadMenuSprite(76);
            unloadMenuSprite(75);
            unloadMenuSprite(77);
            unloadMenuSprite(33);
            unloadMenuSprite(34);
            unloadMenuSprite(37);
            unloadMenuSprite(35);
            unloadMenuSprite(36);
            unloadMenuSprite(38);
            unloadMenuSprite(13);
            unloadMenuSprite(81);
            UCls_e.um_c_260(81, 25);
            unloadMenuSprite(11);
            unloadMenuSprite(12);
            unloadMenuSprite(14);
            unloadMenuSprite(28);
            unloadMenuSprite(32);
            unloadMenuSprite(27);
            unloadMenuSprite(29);
            unloadMenuSprite(30);
            unloadMenuSprite(31);

            for (int var1 = 0; var1 < RacerTuning.u_ai_c_r.length; var1++) {
                unloadMenuSprite(RacerTuning.u_ai_c_r[var1]);
            }

            for (int var2 = 0; var2 < u_ai_ad.length; var2++) {
                unloadMenuSprite(u_ai_ad[var2]);
            }

            unloadMenuSprite(73);
            unloadMenuSprite(72);
            unloadMenuSprite(78);
            releaseResultPicture(u_on_a);
            releaseResultPicture(null);
        }

        if ((var0 == 0)) {
            for (int var3 = 0; var3 < racers.length; var3++) {
                racerGridOrder[var3] = racers[var3].racerId;
            }
        } else {
            if (racers != null) {
                for (int var4 = 0; var4 < racers.length; var4++) {
                    racers[var4] = null;
                }

                racers = null;
            }

            racerGridOrder = null;
            playerRacer = null;
        }

        UCls_e.um_c_260(72, 0);
        UCls_e.um_c_260(72, 1);
        UCls_e.um_c_260(72, 2);
        UCls_e.um_c_260(72, 3);
        UCls_e.um_c_260(72, 4);
        UCls_e.um_c_260(72, 5);
        UCls_e.um_d_281(72, 0);
        RaceEffects.um_f_301();
        if (u_i_S_l >= 0) {
            UCls_e.um_d_281(27, u_i_S_l);
        }

        UCls_e.um_d_281(77, 0);
        UCls_e.um_d_281(33, 0);
        if (u_az_c != null) {
            for (int var5 = 0; var5 < 137; var5++) {
                if (u_az_c[var5 << 2]) {
                    u_az_c[var5 << 2] = false;
                    if (u_az_c[(var5 << 2) + 1]) {
                        u_az_c[(var5 << 2) + 1] = false;
                        UCls_e.um_b_237(var5, 0, true);
                    } else {
                        u_az_c[(var5 << 2) + 1] = false;
                        UCls_e.um_a_108(var5, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var6 = 0; var6 < 22; var6++) {
                UCls_e.um_c_260(playerSpriteId, var6);
            }

            for (int var7 = 43; var7 <= 48; var7++) {
                UCls_e.um_c_260(playerSpriteId, var7);
            }

            UCls_e.um_c_260(playerSpriteId, 23);
            UCls_e.um_d_281(playerSpriteId, 2);
        }

        if (racers != null) {
            for (int var8 = 0; var8 < racers.length - 1; var8++) {
                if (racers[var8] != null) {
                    var0 = racers[var8].spriteId;
                    UCls_e.um_c_260(racers[var8].spriteId, 5);
                    UCls_e.um_c_260(var0, 2);
                    UCls_e.um_c_260(var0, 13);
                    UCls_e.um_c_260(var0, 16);
                }
            }
        }

        UCls_e.um_d_281(27, 0);
        UCls_j.um_b_227(32, 0);
        UCls_e.um_d_281(32, 3);
        UCls_e.um_d_281(32, 1);
        UCls_e.um_d_281(32, 2);
        UCls_j.um_b_227(29, 0);
        UCls_j.um_b_227(33, 7);
        UCls_j.um_b_227(33, 3);
        UCls_e.um_d_281(33, 6);
        UCls_j.um_a_80(33, 19);
        UCls_e.um_d_281(33, 0);
        UCls_e.um_d_281(33, 1);
        UCls_e.um_d_281(33, 8);
        UCls_e.um_d_281(33, 2);
        UCls_e.um_d_281(77, 0);
        UCls_e.um_d_281(34, 0);
        UCls_e.um_d_281(34, 2);
        UCls_e.um_d_281(30, 0);
        UCls_e.um_d_281(37, 0);
        UCls_e.um_d_281(75, 0);
        UCls_e.um_d_281(75, 1);
        UCls_e.um_d_281(75, 2);
        UCls_e.um_d_281(36, 0);
        UCls_e.um_d_281(38, 0);
        UCls_e.um_d_281(35, 0);
        UCls_e.um_c_260(31, 0);
        UCls_e.um_c_260(31, 1);
        UCls_e.um_c_260(31, 2);
        UCls_j.um_a_80(28, 21);
        System.gc();
        if (u_i_eu >= 0) {
            unloadMenuSprite(u_i_eu);
        }

        if (u_i_eB >= 0) {
            unloadMenuSprite(u_i_eB);
        }

        if (u_i_eE >= 0) {
            unloadMenuSprite(u_i_eE);
        }

        unloadMenuSprite(24);
        unloadMenuSprite(23);
        u_ai_aA = null;
        u_ai_aB = null;
        u_as_m = null;
        u_ai_aQ = null;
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

        if (u_aas_g != null) {
            for (int var11 = 0; var11 < u_aas_g.length; var11++) {
                u_aas_g[var11] = null;
            }

            u_aas_g = null;
        }

        u_ai_aR = null;
        u_ab_r = null;
        if (u_aai_y != null) {
            for (int var12 = 0; var12 < u_aai_y.length; var12++) {
                u_aai_y[var12] = null;
            }

            u_aai_y = null;
        }

        u_ai_aS = null;
        u_ab_s = null;
        u_as_o = null;
        u_ai_aY = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        u_as_k = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aT = null;
        u_ai_aU = null;
        u_ab_b = null;
        u_ab_u = null;
        segmentRoadsideImage = null;
        u_as_b_l = null;
        u_ab_e = null;
        u_ab_t = null;
        if (u_aas_e != null) {
            for (int var13 = 0; var13 < u_aas_e.length; var13++) {
                u_aas_e[var13] = null;
            }

            u_aas_e = null;
        }

        u_as_p = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
        SoundManager.um_c_257(u_i_az_l);
        SoundManager.um_c_257(8);
        SoundManager.um_c_257(11);
        SoundManager.um_c_257(10);
        SoundManager.um_c_257(12);
        SoundManager.um_c_257(13);
        SoundManager.um_c_257(14);
        SoundManager.um_c_257(15);
        SoundManager.um_c_257(16);
        SoundManager.um_c_257(17);
        SoundManager.um_c_257(18);
        SoundManager.um_c_257(19);
        SoundManager.um_c_257(23);
        SoundManager.um_c_257(24);
        SoundManager.um_c_257(20);
        SoundManager.um_c_257(21);
        SoundManager.um_c_257(22);
        SoundManager.um_c_257(26);
        SoundManager.um_c_257(27);
        if (u_aai_k != null) {
            for (int var14 = 0; var14 < u_aai_k.length; var14++) {
                u_aai_k[var14] = null;
            }

            u_aai_k = null;
        }

        if (u_aimage_c_l != null) {
            for (int var15 = 0; var15 < u_aimage_c_l.length; var15++) {
                u_aimage_c_l[var15] = null;
            }

            u_aimage_c_l = null;
        }

        if (u_aai_j != null) {
            for (int var16 = 0; var16 < u_aai_j.length; var16++) {
                u_aai_j[var16] = null;
            }

            u_aai_j = null;
        }

        if (u_aimage_a_l != null) {
            for (int var17 = 0; var17 < u_aimage_a_l.length; var17++) {
                u_aimage_a_l[var17] = null;
            }

            u_aimage_a_l = null;
        }

        u_image_a_l = null;
        u_as_j = null;
        u_i_dG = 0;
        if (itemProjectiles != null) {
            for (int var18 = 0; var18 < itemProjectiles.length; var18++) {
                itemProjectiles[var18] = null;
            }

            itemProjectiles = null;
        }

        if (u_aas_e != null) {
            for (int var19 = 0; var19 < u_aas_e.length; var19++) {
                u_aas_e[var19] = null;
            }

            u_aas_e = null;
        }

        um_Y_61();
        System.gc();
    }

    private static void um_L_34() throws Exception {
        while (loadSubIndex < 28 && !u_az_b_l[loadSubIndex]) {
            loadSubIndex++;
            loadProgress++;
        }

        if (loadSubIndex < 28) {
            um_n_354(loadSubIndex);
            u_az_b_l[loadSubIndex] = false;
            loadSubIndex++;
            loadStep--;
        } else {
            loadSubIndex = 0;
        }
    }

    private static Image loadImageFromPack(int var0) {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.um_a_76(var0), 0, bytes.length);
        System.gc();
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

    private static int um_g_308() {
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
        if (u_ai_d_l == null) {
            u_ai_d_l = new int[10];
        }

        u_i_fq = GameEngine.FIXED_ONE;
        GameEngine.um_a_151("/13");
        GameEngine.um_x_386(var0);
        u_ai_aB = new int[14];
        GameEngine.um_c_257(144);
        u_ai_aB[5] = readRgbColor();
        u_ai_aB[6] = readRgbColor();
        readRgbColor();
        u_ai_aB[7] = readRgbColor();
        u_ai_aB[8] = readRgbColor();
        u_ai_aB[9] = readRgbColor();
        u_ai_aB[10] = readRgbColor();
        u_i_en = GameEngine.readShortLE();
        int var1;
        u_as_m = new short[var1 = GameEngine.readByte() & 0xFF];

        for (int var2 = 0; var2 < var1; var2++) {
            u_as_m[var2] = (short)GameEngine.readByte();
        }

        u_ai_aB[2] = GameEngine.readShortLE();
        u_ai_aB[3] = GameEngine.readShortLE();
        u_ai_aB[4] = GameEngine.readShortLE();
        roadHalfWidth = GameEngine.readShortLE();
        shoulderWidth = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)GameEngine.readByte() & 240) >> 4);
        laneWidth = (roadHalfWidth << 1) / laneDivisions;
        readRgbColor();
        maybeOverlayColor = readRgbColor();
        u_ai_aB[11] = readRgbColor();
        u_ai_aB[12] = readRgbColor();
        if ((u_i_eM = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eM; var3++) {
                GameEngine.um_c_257(4);
            }
        }

        u_i_fk = GameEngine.readByte() & 0xFF;
        u_i_fl = GameEngine.readByte() & 0xFF;
        u_i_fm = GameEngine.readByte() & 0xFF;
        u_i_fn = GameEngine.readByte() & 0xFF;
        u_i_fo = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fn, u_i_fo);
        u_i_fp = u_i_fp + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fk) {
            u_i_dM = 2;
        } else if (var4 < u_i_fk + u_i_fm) {
            u_i_dM = 3;
        } else if (var4 < u_i_fl) {
            u_i_dM = 0;
        } else {
            u_i_dM = 1;
        }

        u_i_dL = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 6) {
            u_i_dM = 0;
        }

        if (var0 == 0) {
            u_i_dM = 1;
        }

        if (var0 == 7) {
            u_i_dM = 1;
        }

        if (u_i_dM == 2) {
            u_i_dM = 0;
        }

        u_ai_aB[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_eq = GameEngine.readShortLE()) > 0) {
            u_ai_aQ = new int[u_i_eq];
            u_aaas_b = new short[u_i_eq][][];
            u_aas_g = new short[u_i_eq][];

            for (int var5 = 0; var5 < u_i_eq; var5++) {
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_g[var5] = new short[var1 << 1];

                    for (int var6 = 0; var6 < u_aas_g[var5].length; var6++) {
                        u_aas_g[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aQ[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aQ[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aQ[var5]; var8++) {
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

        if ((u_i_er = GameEngine.readShortLE()) > 0) {
            u_ai_aR = new int[u_i_er];
            u_ab_r = new byte[u_i_er];
            u_aai_y = new int[u_i_er][2];

            for (int var12 = 0; var12 < u_i_er; var12++) {
                u_ai_aR[var12] = GameEngine.readShortLE();
                u_ab_r[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_y[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_es = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aS = new int[u_i_es * 13];

            for (int var14 = 0; var14 < u_i_es; var14++) {
                u_ai_aS[var14 * 13] = readRgbColor();
                u_ai_aS[var14 * 13 + 1] = readRgbColor();
                u_ai_aS[var14 * 13 + 2] = readRgbColor();
                u_ai_aS[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aS[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aS[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_et = GameEngine.readShortLE()) > 0) {
            u_ab_s = new byte[u_i_et];
            u_as_o = new short[u_i_et];

            for (int var15 = 0; var15 < u_i_et; var15++) {
                u_ab_s[var15] = (byte)GameEngine.readByte();
                u_as_o[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        u_i_eB = u_ai_aB[0] = readSignedByte();
        u_i_eC = 0;
        u_i_eG = readSignedShort();
        u_i_eD = 0;
        u_i_eE = -1;
        switch (var0) {
            case 0:
            case 1:
            case 5:
            case 7:
                u_i_eB = 25;
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            default:
                u_i_eB = -1;
        }

        u_ai_aY = new int[3];

        for (int var16 = 0; var16 < u_ai_aY.length; var16++) {
            u_ai_aY[var16] = um_m_349((GameEngine.readByte() & 0xFF) * 1000);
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

            segmentSlope[var17] = GameEngine.fixedToInt(var0 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fq);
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

        u_ai_aT = new int[segmentCount];
        u_ai_aU = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aT[var21] = GameEngine.readByte() & 0xFF;
            u_ai_aU[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_at_l = GameEngine.readShortLE();
        u_ab_b = new byte[segmentCount];

        for (int var22 = 0; var22 < segmentCount; var22++) {
            u_ab_b[var22] = (byte)GameEngine.readByte();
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

        u_as_b_l = new short[var0 = segmentCount * objectSlotsPerSegment];

        for (int var26 = 0; var26 < var0; var26++) {
            u_as_b_l[var26] = (short)GameEngine.readShortLE();
        }

        u_ab_c = new byte[segmentCount];
        u_ab_d = new byte[segmentCount];
        u_ai_p = new int[segmentCount];
        u_ab_e = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            u_ab_e[var27] = (byte)GameEngine.readByte();
        }

        u_ab_t = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            u_ab_t[var28] = (byte)GameEngine.readByte();
        }

        if ((var0 = GameEngine.readByte() & 0xFF) > 0) {
            u_aas_e = new short[var0][];

            for (int var29 = 0; var29 < var0; var29++) {
                u_aas_e[var29] = new short[(GameEngine.readByte() & 0xFF) << 2];

                for (int var30 = 0; var30 < u_aas_e[var29].length; var30++) {
                    u_aas_e[var29][var30] = (short)readSignedShort();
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
                GameEngine.um_c_257(var1 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_eu = readSignedByte();
        u_i_ev = GameEngine.readByte() & 0xFF;
        u_i_ey = u_i_ew = readSignedShort();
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

        GameEngine.um_i_325();
    }

    public static int um_k_339(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << 12) / u_i_fq;
    }

    private static void um_M_38(int var0) {
        if (u_aimage_c_l[var0] != null) {
            u_i_cr = u_aimage_c_l[var0].getWidth();
            u_i_cs = u_aimage_c_l[var0].getHeight();
            u_aai_k[var0] = new int[u_i_cr * u_i_cs];
            getImageRgb(u_aimage_c_l[var0], u_aai_k[var0], 0, u_i_cr, 0, 0, u_i_cr, u_i_cs);

            for (int var1 = 0; var1 < u_aai_k[var0].length; var1++) {
                if ((u_aai_k[var0][var1] & 16777215) == 16711935) {
                    u_aai_k[var0][var1] = u_aai_k[var0][var1] & 16777215;
                }
            }

            u_aimage_c_l[var0] = null;
            System.gc();
        }
    }

    private static void um_M_37() {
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
        byte[] bytes = new byte[u_as_f.length / 8 * 7];
        byte[] bytes2 = new byte[u_as_f.length / 8 * 7];
        GameEngine.um_a_151("/14");

        for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
            int var3 = var2;
            short var4;
            if ((var4 = u_as_f[(var3 << 3) + 1]) != -1) {
                GameEngine.um_x_386(var4);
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
                    if (u_aaas_a == null) {
                        u_aaas_a = new short[8][][];
                    }

                    if (u_aaas_a[var14] == null) {
                        u_aaas_a[var14] = new short[var3][];
                    }

                    if ((var3 = readSignedShort()) > 0) {
                        u_aaas_a[var14][var13] = new short[var3];

                        for (int var15 = 0; var15 < var3; var15++) {
                            u_aaas_a[var14][var13][var15] = (short)readSignedShort();
                        }
                    }

                    if (eventParams[var4][var7][0] < 7) {
                        bytes[var2 * 7 + eventParams[var4][var7][0]] = 1;
                        bytes2[var2 * 7 + eventParams[var4][var7][0]] = (byte)var7;
                    }
                }
            }
        }

        GameEngine.um_i_325();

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
            byte[] bytes3 = GameEngine.um_a_152("Sonic_Racing_Time_Attack");
            if (timeAttackBestTimes != null) {
                if (bytes3 != null && bytes3[0] == timeAttackBestTimes.length) {
                    for (int var22 = 0; var22 < timeAttackBestTimes.length; var22++) {
                        timeAttackBestTimes[var22] = readIntLE(bytes3, 1 + (var22 << 2));
                    }
                } else {
                    um_o_356();
                }
            }

            bytes3 = GameEngine.um_a_152("Sonic_Racing_Mode_Record");
            if (stopAndGoBestScores != null) {
                if (bytes3 == null || bytes3[0] != stopAndGoBestScores.length + lastButNotLeastBestScores.length) {
                    um_n_352();
                    return;
                }

                for (int var23 = 0; var23 < stopAndGoBestScores.length; var23++) {
                    stopAndGoBestScores[var23] = readIntLE(bytes3, 1 + (var23 << 2));
                }

                for (int var24 = 0; var24 < lastButNotLeastBestScores.length; var24++) {
                    lastButNotLeastBestScores[var24] = readIntLE(bytes3, 1 + (var24 << 2) + (stopAndGoBestScores.length << 2));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initRecordTables() {
        timeAttackBestTimes = new int[eventsByType[1].length * 3];
        stopAndGoBestScores = new int[eventsByType[4].length];
        lastButNotLeastBestScores = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                timeAttackBestTimes[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][var1 + 1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            stopAndGoBestScores[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            lastButNotLeastBestScores[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void setPopupTitle(int var0) {
        um_i_330(var0, -1);
    }

    private static void um_i_330(int var0, int var1) {
        u_i_ct = var0;
        u_i_cu = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_ct >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cv, 1, ints, 0);
            u_aoq_c[2].um_a_74(1);
            AnimatedSprite sprite = u_aoq_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_223(u_i_ct);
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
        menuSprites[3].um_a_113(u_i_cv, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cv;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, var4, var0, var1, 0, 0, 0);
        GameEngine.um_e_294(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void um_b_230(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = u_ai_af == u_ai_D || u_ai_af == u_ai_E;
        int[] ints = new int[4];
        menuSprites[3].um_a_113(u_i_cv, 0, ints, 0);
        int length = u_ai_af.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].um_a_113(u_i_cv, 1, ints, 0);

        for (int var8 = 0; var8 < length; var8++) {
            u_aoq_c[0].um_a_74(1);
            if (var8 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var8 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var8 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                u_aoq_c[0].um_a_74(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var10 = var1 + 25;
                    int var11 = var2 + var8 * var6 + 15;
                    int var12 = var10;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_170(graphics, 1, 0, var12, var11, 0, 0, 0);
                }
            }

            AnimatedSprite sprite2 = u_aoq_c[0];
            Graphics graphics2 = GameEngine.graphics;
            String text = GameEngine.um_b_223(u_ai_af[var8]);
            int var17 = screenCenterX + -4;
            int var18 = var2 + var8 * var6 + (var6 >> 1);
            int var19 = var17;
            String text2 = text;
            Graphics g = graphics2;
            sprite2.um_a_172(g, text2, var19, var18, 3, true);
        }
    }

    private static void um_O_41() {
        u_z_T = true;
        u_z_E = false;
        um_a_74(0);
        int var0 = u_z_U ? 10 : 11;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_110(0, var2, var1, 0);
        um_c_260(-1, -1);
        um_u_376();
        (u_on_a = new SoundManager(menuSprites[14], RaceHudLayout.u_i_g_g, RaceHudLayout.u_i_h_g)).um_a_80(0, 1);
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

    static int findAngleForTan(int var0, int var1, int var2) {
        var0 = var0 == 2 ? u_ai_aT[var1] : u_ai_aU[var1];
        return u_ai_aS[var0 * 13 + var2];
    }

    static RaceEntity um_b_222(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_276(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_O_42(int var0) {
        int var1 = um_m_349(100);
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
        playerRacer.um_c_257(var1);
        int var3 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int var4 = u_i_eQ;
        if (var3 <= 20) {
            u_i_eQ = 0;
        } else if (var3 <= totalSegments / 3) {
            u_i_eQ = 1;
        } else if (var3 <= (totalSegments << 1) / 3) {
            u_i_eQ = 2;
        } else {
            u_i_eQ = 3;
        }

        if (u_i_eQ != var4) {
            u_j_d = -1L;
        }

        if (u_i_eQ != 0) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                RaceEntity racer;
                if ((racer = racers[var5]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.um_e_294(4);
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.um_e_294(4);
                    }
                }
            }
        }

        label294: {
            switch (u_i_eQ) {
                case 0:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.k_i_ff;
                        u_i_eR = playerRacer.racePosition;
                        um_S_50(1);
                    } else if (GameEngine.k_i_ff - u_j_d > 3500L) {
                        u_i_eR = playerRacer.racePosition;
                        u_j_d = GameEngine.k_i_ff;
                    }
                    break label294;
                case 1:
                    if (u_j_d >= 0L) {
                        if (GameEngine.k_i_ff - u_j_d > 3500L) {
                            if (playerRacer.racePosition >= u_i_eR && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_eR || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_eR = playerRacer.racePosition;
                            u_j_d = GameEngine.k_i_ff;
                        }
                        break label294;
                    }

                    u_i_eR = playerRacer.racePosition;
                    u_j_d = GameEngine.k_i_ff;
                    break;
                case 2:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.k_i_ff;
                        u_i_eR = playerRacer.racePosition;
                    } else if (GameEngine.k_i_ff - u_j_d > 2500L) {
                        if (playerRacer.racePosition >= u_i_eR && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_eR = playerRacer.racePosition;
                        u_j_d = GameEngine.k_i_ff;
                    }
                    break label294;
                case 3:
                    if (u_j_d >= 0L) {
                        if (GameEngine.k_i_ff - u_j_d > 1500L) {
                            if (playerRacer.racePosition == racers.length - 1) {
                                assignSlowDownToRacerAhead();
                                break label294;
                            }
                            break;
                        }
                    } else {
                        u_j_d = GameEngine.k_i_ff;
                        u_i_eR = playerRacer.racePosition;
                    }
                default:
                    break label294;
            }

            um_S_50(4);
        }

        for (int var7 = 0; var7 < racers.length; var7++) {
            if (racers[var7] != playerRacer) {
                racers[var7].um_c_257(var1);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var9 = 0; var9 < itemProjectiles2.length; var9++) {
            if (itemProjectiles2[var9].isActive) {
                itemProjectiles2[var9].um_d_278(var1);
                if (itemProjectiles2[var9].u_i_M != 11) {
                    itemProjectiles2[var9].um_a_74(var1);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var10 = 0; var10 < itemProjectiles2.length; var10++) {
            if (itemProjectiles2[var10].isActive && itemProjectiles2[var10].u_i_B == 0) {
                if (itemProjectiles2[var10].u_i_M != 11) {
                    itemProjectiles2[var10].um_a_182(false);
                }

                for (int var11 = 0; var11 < racers.length; var11++) {
                    RaceEntity racer2 = itemProjectiles2[var10];
                    RaceEntity racer3 = racers[var11];
                    if (Math.abs(racer2.segmentIndex - racer3.segmentIndex) <= 1 && itemProjectiles2[var10].k_i_aL != racers[var11].racerId) {
                        var3 = racers[var11].hitboxWidths[5] + itemProjectiles2[var10].hitboxWidths[5];
                        var4 = Math.abs(var4 = itemProjectiles2[var10].lateralPosition - racers[var11].lateralPosition);
                        if (itemProjectiles2[var10].u_i_M == 3
                            && itemProjectiles2[var10].projectileTargetId == racers[var11].racerId
                            && (var4 < var3 || itemProjectiles2[var10].projectileDirection != 0)) {
                            if (itemProjectiles2[var10].projectileDirection != 0) {
                                playerRacer.u_i_K = 100 << 12;
                            }

                            if (itemProjectiles2[var10].k_i_aL == playerRacer.racerId) {
                                um_a_110(2, 15, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var11].applyHit(16384, 0, null);
                                    racers[var11].u_ob_f.um_a_86(36, 0, 4200, 1);
                                    if (!racers[var11].isInJump) {
                                        racers[var11].isInJump = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].jumpType = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var10].projectileDirection == 0
                                        || tutorialStep == 6 && itemProjectiles2[var10].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                racers[var11].applyHit(16384, 0, null);
                                racers[var11].u_ob_f.um_a_86(36, 0, 4200, 1);
                                if (!racers[var11].isInJump) {
                                    racers[var11].isInJump = true;
                                    racers[var11].heightAboveGround = 0;
                                    racers[var11].jumpType = 6;
                                }
                            }

                            itemProjectiles2[var10].km_d_546();
                            break;
                        }

                        if ((itemProjectiles2[var10].u_i_M == 6 || itemProjectiles2[var10].u_i_M == 0) && var4 < var3) {
                            if (racers[var11].characterType != 9
                                && racers[var11].powerState != 1
                                && racers[var11].powerState != 32
                                && racers[var11].powerState != 4) {
                                if (racers[var11].u_i_N != -1) {
                                    racers[var11].km_b_455(true);
                                } else {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].isInJump) {
                                        racers[var11].isInJump = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].jumpType = 6;
                                    }
                                }

                                if (itemProjectiles2[var10].k_i_aL == playerRacer.racerId) {
                                    um_a_110(2, 15, false, 0);
                                }
                            }

                            itemProjectiles2[var10].km_d_546();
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

                um_b_224(var0);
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
                    RaceEntity.u_ob_a_f.um_a_86(77, 0, 1000, -1);
                }

                RaceEntity.u_ob_a_f.um_a_74(frameDeltaFixed);
            }
        }

        um_P_43();
        um_U_54(var0);
    }

    private static void um_P_43() {
        u_i_ex = (u_i_ex = GameEngine.fixedToInt(((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> 11) % 360 * u_i_eA))
            % u_i_ez;
        u_i_eF = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eK));
        u_i_eF = Math.max(0, Math.min(GameEngine.canvasWidth - u_i_eJ, u_i_eF));
        if (GameEngine.k_i_fg % 5 == 0) {
            u_i_eI++;
        }

        if (u_i_eI == u_i_eJ) {
            u_i_eI = 0;
        }

        u_i_eH = u_i_eF + u_i_eI;
        u_i_ey = u_i_ew;
        if (u_i_eF > 0) {
            while (u_i_eF > 0) {
                u_i_eF = u_i_eF - u_i_eJ;
            }
        } else if (u_i_eF < -u_i_eJ) {
            while (u_i_eF < -u_i_eJ) {
                u_i_eF = u_i_eF + u_i_eJ;
            }
        }

        if (u_i_eH > 0) {
            while (u_i_eH > 0) {
                u_i_eH = u_i_eH - u_i_eJ;
            }
        } else if (u_i_eH < -u_i_eJ) {
            while (u_i_eH < -u_i_eJ) {
                u_i_eH = u_i_eH + u_i_eJ;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_134(racer) > 0) {
                racers[i].racePosition = i - 1;
                racers[i - 1].racePosition = i;
                racer = racers[i];
                racers[i] = racers[i - 1];
                racers[i - 1] = racer;
            }
        }
    }

    static int um_m_349(int var0) {
        return (var0 << 12) / 1000;
    }

    static int kmhToFixedMetersPerSecond(int var0) {
        return (var0 << 12) * 10 / 36;
    }

    static int um_b_229(int var0, int var1, int var2) {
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
        if (timeAttackBestTimes[menuSelections[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                timeAttackBestTimes[menuSelections[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                timeAttackBestTimes[menuSelections[12] * 3 + var3] = timeAttackBestTimes[menuSelections[12] * 3 + var3 - 1];
                var3--;
            }

            timeAttackBestTimes[menuSelections[12] * 3 + var3] = var1;
        }
    }

    private static void um_m_351(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_R_47() {
        selectedEventCategory = 6;
        um_U_53();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_223(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_223(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_223(59);
        u_i_bL = 0;
        u_i_bt_l = 0;
        u_str_f_l = GameEngine.um_b_223(getDriverNameTextId(u_i_bL));
        GameEngine.um_b_223(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_g_l = GameEngine.um_b_223(263 + GameEngine.randomRange(0, 7));
    }

    private static void um_S_49() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.um_e_294(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, UIfc_i.u_i_a_i, 125);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aoq_c[2].um_a_74(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aoq_c[2];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_223(80);
                            int var3 = UIfc_i.u_i_b_i;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_172(g, text2, var3, 122, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aoq_c[2].um_a_74(1);
                        AnimatedSprite sprite2 = u_aoq_c[2];
                        String text3 = GameEngine.um_b_223(79);
                        int var8 = UIfc_i.u_i_d_i;
                        String text4 = text3;
                        short[] shorts = sprite2.um_a_159(text4, var8, false);
                        sprite2 = u_aoq_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text5 = GameEngine.um_b_223(79);
                        int var13 = UIfc_i.u_i_c_i;
                        short[] shorts2 = shorts;
                        String text6 = text5;
                        Graphics g2 = graphics2;
                        sprite2.um_a_173(g2, text6, shorts2, var13, 5, 0, -1, 17, -1);
                        sprite2 = u_aoq_c[2];
                        Graphics graphics3 = GameEngine.graphics;
                        text5 = GameEngine.um_b_223(50);
                        int var18 = UIfc_i.u_i_b_i;
                        String text7 = text5;
                        Graphics g3 = graphics3;
                        sprite2.um_a_172(g3, text7, var18, 122, 33, true);
                        if (GameEngine.um_b_218() == 17) {
                            um_b_227(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            int var21 = -1;
                            int var22 = -1;
                            switch (tutorialStep) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                    var22 = 0 + tutorialStep;
                                    var21 = 7 + tutorialStep;
                                case 4:
                                default:
                                    break;
                                case 5:
                                    var22 = 4;
                                    var21 = 11;
                                    break;
                                case 6:
                                    var22 = 5;
                                    var21 = 12;
                            }

                            int var23 = (((u_i_ax_l >> 4 & 1) == 0) ? 1 : 0);
                            if (var22 >= 0 && var21 >= 0) {
                                AnimatedSprite sprite3 = menuSprites[12];
                                int var25 = u_i_cq;
                                int screenCenterX2 = screenCenterX;
                                int var27 = var22;
                                Graphics graphics4 = GameEngine.graphics;
                                sprite3.um_a_169(graphics4, var27, screenCenterX2, var25, 0, 0, 0);
                                if (((var23) != 0)) {
                                    sprite3 = menuSprites[12];
                                    var27 = u_i_cq;
                                    int screenCenterX3 = screenCenterX;
                                    var23 = var21;
                                    Graphics graphics5 = GameEngine.graphics;
                                    sprite3.um_a_169(graphics5, var23, screenCenterX3, var27, 0, 0, 0);
                                }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.u_od_a.um_b_232(220, 100, 2048, 0);
                        } else if (tutorialStep == 7) {
                            RaceEffects.u_od_b.um_b_232(220, 120, 2048, 0);
                            u_aoq_c[2].um_a_74(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite4 = u_aoq_c[2];
                                String text8 = "X" + playerRacer.ringCount;
                                int var33 = UIfc_i.u_i_b_i;
                                String text9 = text8;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite4.um_a_172(graphics6, text9, var33, 122, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite5 = menuSprites[28];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite5.um_a_169(graphics7, 18, 195, 55, 0, 0, 0);
                            sprite5 = menuSprites[28];
                            graphics7 = GameEngine.graphics;
                            sprite5.um_a_169(graphics7, 3, 195, 55, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite6 = menuSprites[11];
                            Graphics graphics8 = GameEngine.graphics;
                            sprite6.um_a_169(graphics8, 8, 220, 100, 0, 0, 0);
                        }

                        u_aoq_c[2].um_a_74(1);
                        AnimatedSprite sprite7 = u_aoq_c[2];
                        String text10 = GameEngine.um_b_223(69 + tutorialStep);
                        int var42 = UIfc_i.u_i_d_i;
                        String text11 = text10;
                        short[] shorts3 = sprite7.um_a_159(text11, var42, false);
                        sprite7 = u_aoq_c[2];
                        Graphics graphics9 = GameEngine.graphics;
                        String text12 = GameEngine.um_b_223(69 + tutorialStep);
                        int var47 = UIfc_i.u_i_c_i;
                        short[] shorts4 = shorts3;
                        String text13 = text12;
                        Graphics g4 = graphics9;
                        sprite7.um_a_173(g4, text13, shorts4, var47, 5, 0, -1, 17, -1);
                    }
                }
            }
        }
    }

    private static void um_T_51() {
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

        um_P_44(0);
        um_Q_46(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_O.length + var0) != 0;
    }

    private static void um_n_355(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void um_o_359(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static boolean um_d_282(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_O.length) != 0;
    }

    private static void um_P_44(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static boolean um_g_312(int var0) {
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

    private static boolean um_h_320(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_Q_46(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static boolean um_i_328(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_R_48(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static boolean um_j_335(int var0) {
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

    static int um_o_357(int var0) {
        return raceTrackIndex[var0];
    }

    private static String getRaceTrackName(int var0) {
        return raceTrackNames[var0];
    }

    static int um_p_361(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_q_365(int var0) {
        return raceEventType[var0];
    }

    private static void um_S_50(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_294(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_134(playerRacer) <= -8192) {
                racer.um_e_294(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_134(playerRacer) >= 8192) {
                racer.um_e_294(2);
                return;
            }
        }
    }

    private static void um_X_59() {
        if (GameEngine.um_d_279(u_ai_ar[u_i_dk])) {
            u_i_dk++;
        } else if (GameEngine.um_c_251() != -1) {
            u_i_dk = 0;
        }

        if (GameEngine.um_d_279(17) && u_z_I) {
            u_z_q_l = !u_z_q_l;
        }

        if (u_i_dk == u_ai_ar.length) {
            u_z_I = !u_z_I;
            u_i_dk = 0;

            for (int i = 0; i < um_g_308(); i++) {
                um_P_44(i);
            }

            for (int var1 = 0; var1 < u_aas_b.length; var1++) {
                um_R_48(var1);
            }

            for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
                um_Q_46(var2);
            }

            unlockedCupFlags = -1;
        }
    }

    private static boolean um_c_253() {
        if (GameEngine.um_d_279(u_ai_aq[u_i_dl])) {
            u_i_dl++;
        } else if (GameEngine.um_c_251() != -1) {
            u_i_dl = 0;
        }

        if (u_i_dl == u_ai_aq.length) {
            u_i_dl = 0;
            u_z_c_l = !u_z_c_l;
            u_z_J = false;
            u_z_K = false;
            return true;
        } else {
            return false;
        }
    }

    private static int um_I_26(int var0) {
        return u_aas_e[u_i_dm][var0 << 2];
    }

    private static int um_J_29(int var0) {
        return u_aas_e[u_i_dm][(var0 << 2) + 1];
    }

    private static int um_K_32(int var0) {
        return u_aas_e[u_i_dm][(var0 << 2) + 2] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static int um_L_35(int var0) {
        return u_aas_e[u_i_dm][(var0 << 2) + 3] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static void um_T_52(int var0) {
        if (u_aas_e != null) {
            um_ab_208();
            u_i_dm = var0;
            u_i_dn = 0;
            cameraSegment = um_I_26(0);
            previousCameraYaw = cameraYaw = um_K_32(u_i_dn);
            cameraLateral = 0;
            appliedCameraHeight = cameraHeight = um_J_29(u_i_dn);
        }
    }

    static void um_a_86(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished) {
            if (u_i_aC_l <= 0 || u_i_eW <= var3) {
                u_i_eS = var0;
                u_i_eT = var1;
                u_i_eU = var2;
                u_i_eW = var3;
                u_i_eV = 1;
                u_i_aC_l = var0;
            }
        }
    }

    private static void um_Y_61() {
        u_i_aC_l = 0;
        um_h_322(0, 0);
    }

    private static void um_U_54(int var0) {
        if (isRaceFinished) {
            um_Y_61();
        } else {
            if (u_i_aC_l > 0) {
                int var1;
                var1 = ((var1 = u_i_aC_l * u_i_eW) << 12) / u_i_eS;
                int var2 = GameEngine.fixedToInt(u_i_eT * var1) * u_i_eV;
                var1 = GameEngine.fixedToInt(u_i_eU * var1) * u_i_eV;
                um_h_322(var2, var1);
                u_i_eV = -u_i_eV;
                if ((u_i_aC_l -= var0) <= 0) {
                    um_h_322(0, 0);
                    return;
                }
            }
        }
    }

    private static void formatTime(int var0, boolean param1, boolean param2, boolean var3) { int var2 = param2 ? 1 : 0; int var1 = param1 ? 1 : 0;
        var2 = var0;
        var1 = Math.abs(var0) & GameEngine.FIXED_ONE - 1;
        var2 = Math.abs(var2) >> 12;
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

    private static void um_V_56(int var0) {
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

    private static void um_Z_63() {
        um_a_182(false);
        int var0 = k_i_ce / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[81].um_a_69(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[81];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_170(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_e.um_a_99(81, 25, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        drawWeatherType1();
        um_Y_62(GameEngine.frameDeltaMs);
        um_ac_209();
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

    private static void um_aa_207() {
        u_i_ds = 0;
        um_W_58(0);
    }

    private static void um_W_58(int var0) {
        u_i_ds = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_fg = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_fg = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_fg = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fg = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fg;
    }

    static int um_a_65() {
        return u_i_ds;
    }

    static void um_b_224(int var0) {
        if (isRaceFinished) {
            um_W_58(0);
        }

        label261: {
            label279: {
                maybeCameraPreset = u_i_fg;
                previousCameraYaw = cameraYaw;
                int maybeSmoothedPlayerValue2 = maybeSmoothedPlayerValue;
                int var2;
                int var3 = Math.max(var2 = var0 * 5, 0);
                int var4 = GameEngine.FIXED_ONE;
                maybeSmoothedPlayerValue = maybeSmoothedPlayerValue2 + (Math.min(var3, var4) * (playerRacer.heightAboveGround - maybeSmoothedPlayerValue) >> 12) >> 1;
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

                if (playerRacer.speed <= 0 && !playerRacer.u_z_d_f && !playerRacer.k_z_q) {
                    break label261;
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
                    int var8 = u_ai_as[u_i_ds];
                    int var9 = u_ai_at[u_i_ds];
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
                    if (playerRacer.u_z_e) {
                        u_i_dt += var0 << 1;
                    }

                    var4 = playerRacer.speed - playerRacer.previousSpeed;
                    if (playerRacer.u_i_K > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var4 = -512;
                    }

                    if (playerRacer.u_i_K > 0) {
                        playerRacer.u_i_K -= var0 << 5;
                        if (playerRacer.u_i_K < 0) {
                            playerRacer.u_i_K = 0;
                            playerRacer.u_z_e = false;
                            playerRacer.u_i_L = -1;
                            maybeBoostCameraLag = 0;
                            u_i_dt = 0;
                        }
                    }

                    if ((var4 >= 0 || playerRacer.u_z_e) && playerRacer.u_i_K <= 0) {
                        if (RaceEntity.previousGear >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.u_z_e && playerRacer.u_i_K == 0) {
                            var7 = playerRacer.u_z_e ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var10 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var11 = playerRacer.gearAccelResistance[RaceEntity.previousGear];
                                if ((var11 = var7 * u_i_dt / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_229(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                                    RaceEntity.um_a_118(3, playerRacer, 1, false);
                                }

                                playerRacer.u_z_f = true;
                                playerRacer.km_b_455(false);
                            }
                        } else {
                            u_i_dt = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_229(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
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

                        maybeBoostCameraLag = um_b_229(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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
                break label261;
            }

            int var16 = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = RaceEntity.getRoadCenterLateral() - cameraLateral;
            var16 = var16 * roadCenterLateral / roadHalfWidth;
            um_c_265(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_229(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_ab_208() {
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
        u_i_bU = 0;
        u_i_bV = 0;
        u_i_bW = 1;
        um_aa_207();
    }

    private static void um_c_265(int var0, int var1, boolean var2) {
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
                var0 = 1024 + GameEngine.fixedToInt((roadHalfWidth + cameraLateral) * GameEngine.um_w_383(segmentCurve[var1]));
            } else {
                var0 = 1024 + GameEngine.fixedToInt((roadHalfWidth - cameraLateral) * GameEngine.um_w_383(-segmentCurve[var1]));
            }

            var0 = (cameraProgress << 10) / var0;
        } else {
            var0 = cameraProgress;
        }

        cameraYaw = segmentCurve[cameraSegment] * (1024 - var0) / 1024;
    }

    private static void um_ac_209() {
        um_h_322(0, 0);
        if (u_i_dB != 0) {
            if ((u_i_dx & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).u_i_J;
                    int var3 = 8 + var0 * 38;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[80];
                    var3 = var3;
                    var2 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var2, var3, 5, 0, 0, 0);
                }

                short var6;
                if (gameState != 42 && gameState != 41) {
                    var6 = 300;
                } else {
                    var6 = 313;
                }

                short var7 = var6;
                var6 = 190;
                AnimatedSprite sprite2 = menuSprites[11];
                short var9 = var7;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_169(graphics2, racePosition, 190, var7, 0, 0, 0);
                sprite2 = menuSprites[14];
                racePosition = playerRacer.racePosition + 17;
                graphics2 = GameEngine.graphics;
                sprite2.um_a_169(graphics2, racePosition, 190, var9, 0, 0, 0);
            }

            if ((u_i_dx & 512) != 0) {
                u_aoq_c[2].um_a_74(0);
                AnimatedSprite sprite3 = u_aoq_c[2];
                String text = GameEngine.um_b_223(45);
                sprite3.um_a_164(text, null);
                sprite3 = u_aoq_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text2 = GameEngine.um_b_223(45);
                int var16 = 235 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics3;
                sprite3.um_a_172(g, text3, var16, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(175, 25, 60, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(177, 27, 56, 32);
                k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
                k_stringBuffer_a.append(playerRacer.ringCount);
                k_stringBuffer_a.append("/");
                byte var19 = 0;
                int[][] ints = eventParams[raceTrackIndex[var19]];
                var19 = 0;
                k_stringBuffer_a.append(ints[raceVariantIndex[var19]][1]);
                u_aoq_c[2].um_a_74(0);
                sprite3 = u_aoq_c[2];
                graphics3 = GameEngine.graphics;
                String text4 = k_stringBuffer_a.toString();
                g = graphics3;
                sprite3.um_a_172(g, text4, 205, 43, 3, true);
            }

            if ((u_i_dx & 8) != 0 && selectedEventCategory != 6) {
                int var22 = 70;
                short var23 = 195;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var26 = lap - 1;
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_169(graphics4, var26, 195, 70, 0, 0, 0);
                lap = 16777215;
                GameEngine.graphics.setColor(lap);
                GameEngine.um_c_270(GameEngine.graphics, 182 - u_i_dH - 8, 55, u_i_dH + 8, 18);
                GameEngine.um_c_270(GameEngine.graphics, 208, 55, 24, 18);
                GameEngine.um_a_92(182 - u_i_dH - 8 + 2, 57, u_i_dH + 8 - 4, 14, 10271218, 2712751, 32);
                GameEngine.um_a_92(210, 57, 20, 14, 10271218, 2712751, 32);
                u_aoq_c[2].um_a_74(1);
                sprite4 = u_aoq_c[2];
                Graphics graphics5 = GameEngine.graphics;
                String text5 = GameEngine.um_b_223(30);
                var22 = 182 - u_i_dH - 8 + 4;
                String text6 = text5;
                graphics4 = graphics5;
                sprite4.um_a_172(graphics4, text6, var22, 59, 20, true);
                sprite4 = u_aoq_c[2];
                String text7 = "/" + lapCount;
                Graphics graphics6 = GameEngine.graphics;
                sprite4.um_a_172(graphics6, text7, 212, 59, 20, true);
            }

            if ((u_i_dx & 524288) != 0 && selectedEventCategory != 6) {
                short var33 = 275;
                if (gameState == 42 || gameState == 41) {
                    var33 = 288;
                }

                if (u_i_dI != playerRacer.ringCount) {
                    u_i_dI = u_i_dI + (playerRacer.ringCount - u_i_dI > 0 ? 1 : -1);
                }

                AnimatedSprite sprite5 = menuSprites[11];
                int var35 = var33 + 18;
                Graphics graphics7 = GameEngine.graphics;
                sprite5.um_a_169(graphics7, 6, 20, var35, 0, 0, 0);
                int var37 = var33 + 18;
                int var38 = u_i_dI * 66 / 10;
                int var39 = var37;
                GameEngine.um_b_249(GameEngine.graphics, 20, var39, var38, 10);
                sprite5 = menuSprites[11];
                var35 = var33 + 18;
                graphics7 = GameEngine.graphics;
                sprite5.um_a_169(graphics7, 7, 20, var35, 0, 0, 0);
                GameEngine.um_b_249(GameEngine.graphics, 0, 0, 240, 320);
                sprite5 = menuSprites[32];
                int var40 = var33;
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_169(graphics8, 21, 20, var40, 0, 0, 0);
                u_aoq_c[2].um_a_74(0);
                sprite5 = u_aoq_c[2];
                String text8 = "X " + playerRacer.ringCount;
                var40 = var33 + 6;
                String text9 = text8;
                Graphics graphics9 = GameEngine.graphics;
                sprite5.um_a_172(graphics9, text9, 40, var40, 20, true);
            }

            if ((u_i_dx & 64) != 0) {
                km_bm_498();
            }

            if ((u_i_dx & 128) != 0) {
                km_bn_499();
            }

            if ((u_i_dx & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                Graphics graphics10 = GameEngine.graphics;
                sprite6.um_a_169(graphics10, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cA, true, true, false);
                String text10;
                int var48 = (text10 = k_stringBuffer_a.toString()).indexOf(46);
                u_aoq_c[2].um_a_74(1);
                sprite6 = u_aoq_c[2];
                Graphics graphics11 = GameEngine.graphics;
                String text11 = text10.substring(0, var48);
                graphics10 = graphics11;
                sprite6.um_a_172(graphics10, text11, 85, 135, 20, true);
                u_aoq_c[2].um_a_74(1);
                sprite6 = u_aoq_c[2];
                graphics11 = GameEngine.graphics;
                String text12 = text10.substring(var48);
                Graphics g2 = graphics11;
                sprite6.um_a_172(g2, text12, 133, 135, 20, true);
            }

            if ((u_i_dx & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite7 = menuSprites[13];
                Graphics graphics12 = GameEngine.graphics;
                sprite7.um_a_169(graphics12, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cD, true, true, false);
                String text13;
                int var56 = (text13 = k_stringBuffer_a.toString()).indexOf(46);
                u_aoq_c[2].um_a_74(1);
                sprite7 = u_aoq_c[2];
                Graphics graphics13 = GameEngine.graphics;
                String text14 = text13.substring(0, var56 + 1);
                graphics12 = graphics13;
                sprite7.um_a_172(graphics12, text14, 85, 135, 20, true);
                u_aoq_c[2].um_a_74(1);
                sprite7 = u_aoq_c[2];
                graphics13 = GameEngine.graphics;
                String text15 = text13.substring(var56 + 1);
                Graphics g3 = graphics13;
                sprite7.um_a_172(g3, text15, 133, 135, 20, true);
            }

            if ((u_i_dx & 2048) != 0) {
                um_p_363(u_i_bX, timeAttackTime);
            }

            if ((u_i_dx & 4096) != 0 && gameState == 42) {
                char var61 = GameEngine.um_b_223(81).toCharArray()[0];
                formatThousands(driftScore, var61, false);
                u_aoq_c[2].um_a_74(1);
                AnimatedSprite sprite8 = u_aoq_c[2];
                Graphics graphics14 = GameEngine.graphics;
                String text16 = GameEngine.um_b_223(48) + k_stringBuffer_a.toString();
                Graphics g4 = graphics14;
                sprite8.um_a_172(g4, text16, 120, 160, 17, true);
            }

            if ((u_i_dx & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.um_e_294(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, 240, 320);
                    }

                    AnimatedSprite sprite9 = menuSprites[50];
                    int var67 = RaceHudLayout.u_i_k_g;
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite9.um_a_169(graphics15, stopAndGoLightFrame2, var67, 100, 0, 0, 0);
                }

                um_p_363(u_i_bX, stopAndGoTime);
            }

            if ((u_i_dx & 262144) != 0 && gameState == 42) {
                char var70 = GameEngine.um_b_223(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var70, false);
                String text17 = GameEngine.um_b_223(48) + k_stringBuffer_a.toString();
                u_aoq_c[2].um_a_74(1);
                AnimatedSprite sprite10 = u_aoq_c[2];
                String text18 = text17;
                Graphics graphics16 = GameEngine.graphics;
                sprite10.um_a_172(graphics16, text18, 120, 160, 17, true);
            }

            if ((u_i_dx & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite11 = menuSprites[13];
                Graphics graphics17 = GameEngine.graphics;
                sprite11.um_a_169(graphics17, 3, 70, 130, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text19;
                int var78 = (text19 = k_stringBuffer_a.toString()).indexOf(46);
                u_aoq_c[2].um_a_74(1);
                sprite11 = u_aoq_c[2];
                Graphics graphics18 = GameEngine.graphics;
                String text20 = text19.substring(0, var78 + 1);
                graphics17 = graphics18;
                sprite11.um_a_172(graphics17, text20, 85, 135, 20, true);
                u_aoq_c[2].um_a_74(1);
                sprite11 = u_aoq_c[2];
                graphics18 = GameEngine.graphics;
                String text21 = text19.substring(var78 + 1);
                Graphics g5 = graphics18;
                sprite11.um_a_172(g5, text21, 133, 135, 20, true);
            }

            if ((u_i_dx & 65536) != 0) {
                if (u_i_dC >= 0) {
                    int var83;
                    formatTime(var83 = u_ai_au[u_i_dC], true, true, false);
                    u_aoq_c[2].um_a_74(1);
                    AnimatedSprite sprite12 = u_aoq_c[2];
                    Graphics graphics19 = GameEngine.graphics;
                    String text22 = k_stringBuffer_a.toString();
                    Graphics g6 = graphics19;
                    sprite12.um_a_172(g6, text22, 145, 110, 24, true);
                    if (++u_i_dD > 50) {
                        u_i_dD = 0;
                        u_i_dC = -1;
                    }
                }

                if (u_i_dE >= 0) {
                    int var88 = u_ai_au[u_i_dE + 1] - u_ai_au[u_i_dE];
                    if (u_ai_au[u_i_dE + 2] > 0) {
                        var88 = -var88;
                        u_aoq_c[2].um_a_74(2);
                    } else {
                        u_aoq_c[2].um_a_74(0);
                    }

                    formatTime(var88, true, true, true);
                    AnimatedSprite sprite13 = u_aoq_c[2];
                    Graphics graphics20 = GameEngine.graphics;
                    String text23 = k_stringBuffer_a.toString();
                    Graphics g7 = graphics20;
                    sprite13.um_a_172(g7, text23, 145, 130, 24, true);
                    if (++u_i_dF > 50) {
                        u_i_dF = 0;
                        u_i_dE = -1;
                    }
                }
            }

            if ((u_i_dx & 1048576) != 0) {
                int var93 = playerRacer.u_i_M;
                int var94 = playerRacer.u_i_M;
                int lastUsedItem = playerRacer.lastUsedItem;
                boolean var96 = selectedEventCategory != 6;
                if (var93 != -1) {
                    AnimatedSprite sprite14 = menuSprites[28];
                    Graphics graphics21 = GameEngine.graphics;
                    sprite14.um_a_169(graphics21, 18, 15, 63, 0, 0, 0);
                    if (var94 == 8) {
                        var94 = UIfc_p.u_ai_a_p[playerRacer.characterType];
                    }

                    sprite14 = menuSprites[28];
                    lastUsedItem = var94;
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_169(graphics22, lastUsedItem, 15, 63, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && var96) {
                        u_aoq_c[2].um_a_74(0);
                        sprite14 = u_aoq_c[2];
                        Graphics graphics23 = GameEngine.graphics;
                        String text24 = GameEngine.um_b_223(var93 + 82);
                        Graphics g8 = graphics23;
                        sprite14.um_a_172(g8, text24, 230, 76, 24, true);
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var94 = lastUsedItem;
                    AnimatedSprite sprite15 = menuSprites[28];
                    Graphics graphics24 = GameEngine.graphics;
                    sprite15.um_a_169(graphics24, 18, 15, 63, 0, 0, 0);
                    if ((GameEngine.k_i_fg & 1) == 1) {
                        if (var94 == 8) {
                            var94 = UIfc_p.u_ai_a_p[playerRacer.characterType];
                        }

                        sprite15 = menuSprites[28];
                        var94 = var94;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite15.um_a_169(graphics25, var94, 15, 63, 0, 0, 0);
                        if (var96) {
                            u_aoq_c[2].um_a_74(0);
                            sprite15 = u_aoq_c[2];
                            Graphics graphics26 = GameEngine.graphics;
                            String text25 = GameEngine.um_b_223(lastUsedItem + 82);
                            Graphics g9 = graphics26;
                            sprite15.um_a_172(g9, text25, 230, 76, 24, true);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }

                if (playerRacer.u_i_N != -1 && var96) {
                    byte var109 = 82;
                    switch (playerRacer.u_i_N) {
                        case 3:
                            var109 = 82;
                            break;
                        case 4:
                            var109 = 85;
                            break;
                        case 5:
                            var109 = 88;
                    }

                    u_aoq_c[2].um_a_74(0);
                    AnimatedSprite sprite16 = u_aoq_c[2];
                    Graphics graphics27 = GameEngine.graphics;
                    String text26 = GameEngine.um_b_223(var109);
                    Graphics g10 = graphics27;
                    sprite16.um_a_172(g10, text26, 230, 76, 24, true);
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_202(u_ai_aV, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_aV[0]) + Math.abs(var7 = u_ai_aV[2]);
    }

    private static boolean um_k_341(int var0) {
        return 2 == u_i_dB;
    }

    private static void um_X_60(int var0) {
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

    private static void um_Y_62(int var0) {
        if (playerRacer.segmentIndex != u_i_dy) {
            u_i_dy = playerRacer.segmentIndex;
        }

        switch (u_i_dB) {
            case 1:
                u_i_dz -= var0;
                u_i_dA = 100 * u_i_dz / 800;
                if (u_i_dz <= 0) {
                    u_i_dz = 0;
                    um_X_60(2);
                    return;
                }
                break;
            case 2:
                if ((u_i_dx & 4) != 0) {
                    var0 = var0;
                    if (u_i_fh > 0) {
                        u_i_fh -= var0;
                        if (u_i_fi > 0) {
                            u_i_fi -= var0;
                            return;
                        }

                        u_z_V = !u_z_V;
                        u_i_fi = RaceHudLayout.u_i_e_g;
                    }
                }
        }
    }

    static final int um_a_79(int var0, int var1) {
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
        if (u_ai_au != null) {
            var0 *= 3;
            if (u_ai_au[var0] == 0) {
                u_ai_au[var0] = var1;
                if (var2) {
                    u_ai_au[var0 + 2] = 1;
                    u_i_dC = var0;
                    u_i_dD = 0;
                } else {
                    u_ai_au[var0 + 2] = -1;
                }
            } else {
                if (!var2 && u_ai_au[var0 + 2] == 1 && u_ai_au[var0 + 1] == 0 || var2 && u_ai_au[var0 + 2] != 1) {
                    u_ai_au[var0 + 1] = var1;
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

    static RaceEntity um_c_255(int var0) {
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
            sprite.um_a_169(graphics, var4, 140, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(um_m_349(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            u_aoq_c[2].um_a_74(1);
            sprite = u_aoq_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = k_stringBuffer_a.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_172(graphics, text2, 228, var3, 24, true);
        }
    }

    private static void km_bn_499() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var4, 140, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_223(81).toCharArray()[0];
            u_aoq_c[2].um_a_74(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = u_aoq_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = k_stringBuffer_a.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_172(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void um_p_363(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aoq_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_223(46);
            Graphics g = graphics;
            sprite.um_a_172(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aoq_c[2].um_a_74(1);
            sprite = u_aoq_c[2];
            graphics = GameEngine.graphics;
            String text2 = k_stringBuffer_a.toString();
            Graphics g2 = graphics;
            sprite.um_a_172(g2, text2, 235, 10, 24, true);
            sprite = u_aoq_c[2];
            graphics = GameEngine.graphics;
            String text3 = GameEngine.um_b_223(47);
            g2 = graphics;
            sprite.um_a_172(g2, text3, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text4 = k_stringBuffer_a.toString();
            u_aoq_c[2].um_a_74(1);
            sprite = u_aoq_c[2];
            String text5 = text4;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_172(graphics2, text5, 235, 25, 24, true);
        }
    }

    private static void um_Z_64(int var0) {
        u_i_S_l = -1;
        u_i_dJ = 20;
        u_i_dK = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                u_i_S_l = 2;
                u_i_R_l = 6;
                break;
            case 1:
                u_i_S_l = 5;
                u_i_R_l = 6;
                break;
            case 2:
                u_i_S_l = 4;
                u_i_R_l = 6;
                break;
            case 3:
                u_i_S_l = 3;
                u_i_R_l = 6;
                u_aob_a_l = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_e.um_b_230(27, var2 + 8, 1);
                    u_aob_a_l[var2] = new AlphaSpriteAnimator(false);
                    u_aob_a_l[var2].um_a_86(27, var2 + 8, 1000, 0);
                }
                break;
            case 4:
                u_i_R_l = 6;
                break;
            case 5:
                u_i_S_l = 6;
                u_i_R_l = 6;
                break;
            case 6:
                u_i_S_l = 13;
                u_i_R_l = 6;
                var1 = 7000;
                break;
            default:
                u_i_S_l = -1;
                u_i_R_l = 6;
        }

        u_i_Q_l = roadHalfWidth - laneWidth;
        u_i_P_l = -roadHalfWidth + laneWidth;
        if (u_i_S_l >= 0) {
            UCls_j.um_b_230(27, u_i_S_l, 6);
            (u_od_a_l = new UCls_d(false)).um_a_86(27, u_i_S_l, var1, -1);
        }
    }

    static void km_e_569() {
        UCls_j.um_b_227(27, u_i_S_l);
        u_od_a_l = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_e.um_d_281(27, var0 + 8);
        }

        u_aob_a_l = null;
    }

    private static void convertBoostPadImages() {
        for (int var0 = 0; var0 < 3; var0++) {
            if (u_aimage_a_l[var0] == null) {
                return;
            }

            int var1 = u_aimage_a_l[var0].getWidth();
            int var2 = u_aimage_a_l[var0].getHeight();
            u_aai_j[var0] = new int[var1 * var2];
            getImageRgb(u_aimage_a_l[var0], u_aai_j[var0], 0, var1, 0, 0, var1, var2);

            for (int var3 = 0; var3 < u_aai_j[var0].length; var3++) {
                if ((u_aai_j[var0][var3] & 16777215) == 16711935) {
                    u_aai_j[var0][var3] = u_aai_j[var0][var3] & 16777215;
                }
            }

            u_aimage_a_l[var0] = null;
            System.gc();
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
        int var10 = var5 - var6 << 12 >> 12;
        int var11 = var7 - var8 << 12 >> 12;
        var1 = var9 - var1 << 12 >> 12;
        var6 = var5;
        var8 = var7;
        int var12 = var9;
        int var13 = var7 - (var11 * 80 >> 12);
        var10 = var5 - (var10 * (var4 - 80) >> 12);
        int var14 = var7 - (var11 * (var4 - 80) >> 12);
        var9 -= var1 * (var4 - 80) >> 12;
        var5 = var7 - (var11 * var4 >> 12);
        var7 = laneWidth2 >> 1;
        var1 = var0 - var7 + var10;
        laneWidth2 = var0 + var7 + var10;
        var4 = var0 - var7 + var6;
        var0 = var0 + var7 + var6;
        if (var5 > 200 && var8 != 0 && var14 != 0 && var13 != 0) {
            var6 = (maybeCameraPresetParam << 12) / var8;
            var8 = (maybeCameraPresetParam << 12) / var14;
            var1 = screenCenterX + (var1 * var8 >> 12);
            laneWidth2 = screenCenterX + (laneWidth2 * var8 >> 12);
            var4 = screenCenterX + (var4 * var6 >> 12);
            var0 = screenCenterX + (var0 * var6 >> 12);
            var6 = CameraHorizonPresets.MODE0_VALUE - (var12 * var6 >> 12);
            var8 = CameraHorizonPresets.MODE0_VALUE - (var9 * var8 >> 12);
            if (((var2) != 0)) {
                um_a_203(u_aai_j[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = u_i_ax_l >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_203(u_aai_j[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
        }
    }

    private static void um_c_263(int var0, int var1, int var2) {
        label31: {
            System.gc();
            u_image_a_l = null;
            var1 = var0;
            if (raceTrackIndex[var1] != 3) {
                var1 = var0;
                if (raceTrackIndex[var1] != 6) {
                    break label31;
                }
            }

            int[] ints = new int[800];

            for (int var4 = 0; var4 < 40; var4++) {
                for (int var5 = 0; var5 < 20; var5++) {
                    int var6 = um_b_229(0, 170, GameEngine.FIXED_ONE * var5 / 20);
                    int var7 = var5 * 40 + var4;
                    ints[var7] = 16777215;
                    ints[var7] |= var6 << 24;
                }
            }

            u_image_a_l = Image.createRGBImage(ints, 40, 20, true);
        }

        System.gc();
    }

    private static void drawWeatherType1() {
        if (u_z_O) {
            try {
                switch (u_i_dM) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_Q) {
                            int var0 = u_i_eb;
                            int var1 = u_i_ea;
                            int var2 = 0;
                            int length = RainConstants.SUN_GLARE_OFFSETS.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_dZ
                                        * (RainConstants.SUN_GLARE_OFFSETS[var4] - RainConstants.SUN_GLARE_OFFSETS[var4 - 1])
                                        / (RainConstants.SUN_GLARE_OFFSETS[1] - RainConstants.SUN_GLARE_OFFSETS[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[78];
                                int var8 = var4 + 0;
                                int var9 = var5;
                                int var10 = var6;
                                int var11 = var8;
                                Graphics graphics = GameEngine.graphics;
                                sprite.um_a_169(graphics, var11, var10, var9, 0, 0, 0);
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

    private static final int um_h_321(int var0, int var1) {
        return u_ab_q[(var0 << 2) + var1];
    }

    private static final void um_ah_214() {
        Image image;
        u_i_dS = (image = loadImageFromPack(u_ai_aB[13])).getWidth();
        u_i_dR = image.getHeight();
        u_ai_aA = new int[u_i_dS * u_i_dR];
        image.getRGB(u_ai_aA, 0, u_i_dS, 0, 0, u_i_dS, u_i_dR);

        for (int var1 = u_ai_aA.length - 1; var1 >= 0; var1--) {
            u_ai_aA[var1] = u_ai_aA[var1] & 1895825407;
        }
    }

    static int um_r_368(int var0) {
        int var1 = -roadHalfWidth;
        if ((segmentRoadFlags[var0] & 1) != 0) {
            var1 += laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 2 & 3) != 0) {
            var1 -= shoulderWidth;
        }

        if ((u_ab_e[var0] & 192) == 64) {
            byte var2 = 0;
            if (raceTrackIndex[var2] == 4) {
                var1 -= 512;
            }
        }

        return var1;
    }

    static int um_s_371(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += shoulderWidth;
        }

        if ((u_ab_e[var0] & 192) == 64) {
            byte var2 = 0;
            if (raceTrackIndex[var2] == 4) {
                roadHalfWidth2 += 512;
            }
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
                var6 = um_r_368(var0);
                var7 = um_s_371(var0);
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
                int var6 = GameEngine.um_w_383(segmentCurve[var4]);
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

    private static void um_g_315(int var0, int var1, int var2, int var3) {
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
            int var13 = (GameEngine.k_i_ff >> 4) + ints[0][var12];
            int var14 = ints[1][var12];
            int var15 = ints[2][var12];
            var12 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13 - GameEngine.ANGLE_90));
            var15 = var15;
            var13 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13));
            int var16 = GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dW));
            var15 = u_i_dW;
            var14 = GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dW - GameEngine.ANGLE_90));
            var16 -= var14;
            var15 = u_i_dW;
            var16 = GameEngine.fixedMultiply(var16, GameEngine.cos(u_i_dW - GameEngine.ANGLE_90));
            var14 = GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dW));
            var15 = var16 + var14;
            var13 = var13;
            var13 = var3 + var13;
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

    static void spawnSurfaceParticle(int var0, int var1) {
        if (var0 >= 0) {
            for (int var2 = 0; var2 < u_aas_f.length; var2++) {
                if (u_aas_f[var2][0] == 0) {
                    u_aas_f[var2][0] = (short)GameEngine.randomRange(20, 40);
                    u_aas_f[var2][1] = (short)GameEngine.randomRange(0, screenWidth);
                    u_aas_f[var2][2] = (short)(
                        screenHeight
                            - GameEngine.fixedToInt((GameEngine.FIXED_ONE - GameEngine.cos(GameEngine.randomRange(0, 512) - GameEngine.ANGLE_90)) * var1)
                    );
                    u_aas_f[var2][3] = (short)(var0 + GameEngine.randomRange(0, 3));
                    return;
                }
            }
        }
    }

    static void drawSurfaceParticles() {
        for (int var0 = 0; var0 < u_aas_f.length; var0++) {
            if (u_aas_f[var0][0] > 0) {
                AnimatedSprite sprite = menuSprites[73];
                short var2 = u_aas_f[var0][3];
                short var3 = u_aas_f[var0][1];
                short var4 = u_aas_f[var0][2];
                short var5 = var3;
                short var6 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var6, var5, var4, 0, 0, 0);
                if (gameState == 42) {
                    u_aas_f[var0][0]--;
                }
            }
        }
    }

    private static void um_ai_215() {
        while (loadSubIndex < 137 && !u_az_c[loadSubIndex << 2]) {
            loadSubIndex++;
            loadProgress++;
        }

        if (loadSubIndex < 137) {
            int var0 = 0;
            var0 = loadSubIndex;
            u_aoq_b[var0] = loadSpriteSimple(var0, false, 0, -1);
            loadSubIndex++;
            loadStep--;
        } else {
            loadSubIndex = 0;
            GameEngine.um_i_325();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 137; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_e.um_b_238(var0, 0, null, 6, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aoq_b[var0]).um_a_65();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_e.um_a_116(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aoq_b[var0]).um_a_65();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_e.um_a_114(var0, var6, null, 6, true);
                    }
                }
            }
        }
    }

    public static final boolean getSceneryCollisionRange(int var0, int var1) {
        int var2 = var0 & 0xFF;
        if ((var0 & 0xFF000000) != -16777216 && u_aas_g[var2] != null) {
            int var3;
            if ((var3 = (var0 & 2048)) != 0) {
                var3 = getLeftLaneBlockEdge(var1);
                u_i_ab_l = -u_aas_g[var2][1] + var3;
                u_i_ac_l = -u_aas_g[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_ab_l = u_aas_g[var2][0] + var3;
                u_i_ac_l = u_aas_g[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_323(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_t_374(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_323(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aQ[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aL[var1] : u_ai_aM[var1]);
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
                                    var49 = var52 + ((var53 << 12) / var54 * var55 >> 12);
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

                                    UCls_e.um_a_74(var42 >> 8 & 0xFF);
                                    if (var51 == var48 && var48 == var45) {
                                        int var65 = (maybeCameraPresetParam << 12) / var39;
                                        int var66 = Math.abs(var38) * var65 / UCls_e.um_a_102(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                        UCls_e.um_a_99(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                    } else {
                                        UCls_e.um_a_94(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                    }

                                    UCls_e.um_a_66();
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > u_i_en) {
                                    var72 = (var51 - u_i_en << 8) / (15360 - u_i_en);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_dZ, (var52 + var49 + var46) / 3, u_i_el), var42, var72);
                                    } else {
                                        var42 = blendColors(um_i_329(u_i_dZ, (var52 + var49 + var46) / 3), var42, var72);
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
                                    var52 = var46 + ((var74 << 12) / var76 * var80 >> 12);
                                    var49 = var46 + ((var75 << 12) / var77 * var80 >> 12);
                                    var50 = var44 + ((var78 << 12) / var76 * var80 >> 12);
                                    var47 = var44 + ((var79 << 12) / var77 * var80 >> 12);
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
                                    var49 = var52 + ((var81 << 12) / var83 * var87 >> 12);
                                    var46 = var52 + ((var82 << 12) / var84 * var87 >> 12);
                                    var47 = var50 + ((var85 << 12) / var83 * var87 >> 12);
                                    var44 = var50 + ((var86 << 12) / var84 * var87 >> 12);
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
                                    var52 = var49 + ((var88 << 12) / var90 * var94 >> 12);
                                    var46 = var49 + ((var89 << 12) / var91 * var94 >> 12);
                                    var50 = var47 + ((var92 << 12) / var90 * var94 >> 12);
                                    var44 = var47 + ((var93 << 12) / var91 * var94 >> 12);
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
                                        var52 += (var95 << 12) / var97 * var101 >> 12;
                                        var50 += (var99 << 12) / var97 * var101 >> 12;
                                        int var104 = screenCenterX + var52 * maybeCameraPresetParam / 10;
                                        int var105 = maybeCameraPreset - var50 * maybeCameraPresetParam / 10;
                                        int var106 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                        int var107 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                        int var108 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                        int var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                        fillTriangleClipped(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << 12) / var98 * var101 >> 12);
                                        var44 = var103 + ((var100 << 12) / var98 * var101 >> 12);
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
                                        var49 += (var111 << 12) / var113 * var116 >> 12;
                                        var47 += (var115 << 12) / var113 * var116 >> 12;
                                        int var119 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                        int var120 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                        int var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        int var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        int var123 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                        int var124 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                        fillTriangleClipped(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << 12) / var112 * var116 >> 12);
                                        var47 = var118 + ((var114 << 12) / var112 * var116 >> 12);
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
                                        var46 += (var125 << 12) / var127 * var131 >> 12;
                                        var44 += (var129 << 12) / var127 * var131 >> 12;
                                        int var134 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                        int var135 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                        int var136 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                        int var137 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                        int var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        int var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        fillTriangleClipped(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << 12) / var128 * var131 >> 12);
                                        var44 = var133 + ((var130 << 12) / var128 * var131 >> 12);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aL[var1] : u_ai_aM[var1]);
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
                            if (var151 > u_i_en) {
                                var162 = (var151 - u_i_en << 8) / (15360 - u_i_en);
                            }

                            if (var162 != 0) {
                                var155 = u_i_em;
                                if (u_i_dM == 1) {
                                    var155 = um_i_329(u_i_dZ, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aL[var1] : u_ai_aM[var1]);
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
                            if (var169 > u_i_en) {
                                var178 = (var169 - u_i_en << 8) / (15360 - u_i_en);
                            }

                            if (var178 != 0) {
                                int var179 = u_i_em;
                                if (u_i_dM == 1) {
                                    var179 = um_i_329(u_i_dZ, (var171 + var172) / 2);
                                }

                                var5 = blendColors(var179, var5, var178);
                            }

                            int var180 = var5;
                            GameEngine.graphics.setColor(var180);
                            int var181 = var175;
                            int var182 = var172;
                            int var183 = var177;
                            GameEngine.um_c_264(var171, var183, var182, var181);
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
                            var192 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aL[var1]) - var189 + var11 * var185 / 1024 + var8 * (1024 - var185) / 1024;
                            var193 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aL[var1]) - var190 + var11 * var186 / 1024 + var8 * (1024 - var186) / 1024;
                        } else {
                            var192 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aM[var1]) + var189 + var11 * var185 / 1024 + var8 * (1024 - var185) / 1024;
                            var193 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aM[var1]) + var190 + var11 * var186 / 1024 + var8 * (1024 - var186) / 1024;
                        }

                        int var194 = maybeSlotCameraY[var1 + 1] * var185 / 1024 + maybeSlotCameraY[var1] * (1024 - var185) / 1024;
                        var184 = (maybeCameraPresetParam << 12) / var187;
                        var189 = Math.abs(var187 = var193 - var192) * var184;
                        var192 = screenCenterX + (var192 * var184 >> 12);
                        var193 = screenCenterX + (var193 * var184 >> 12);
                        var194 = maybeCameraPreset - GameEngine.fixedToInt(var194 * var184);
                        if (shorts[10] != 0) {
                            var187 = shorts[11] & 15;
                            var0 = shorts[10];
                            int var195 = GameEngine.k_i_ff % var0;
                            if (var187 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var195 = 0;
                            } else if (var187 == 1 && gameState != 41) {
                                var195 = var0 - 1;
                            } else if (var187 == 1) {
                                var0 = 4000;
                                var195 = 4000 - (k_i_cf + k_i_ce);
                                var0++;
                            }

                            int var196 = var189 / UCls_e.um_a_102(var188, 0, 0, GameEngine.FIXED_ONE, true);
                            var194 -= var191 * var184 >> 12;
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

                            UCls_e.um_a_95(var188, 0, var196, var197, var194, var7 ? 1 : 0, var195, var0, true, false);
                        } else {
                            var187 = 0;
                            int var201;
                            if (((var201 = shorts[11]) & 15) == 2) {
                                int var202 = var201 >> 4;
                                int var203 = u_ai_s[racers[(var202 - 1) / 7].racerId];
                                var202 = (var202 - 1) % 7 + 1;
                                var201 = (Math.abs(var203) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var204;
                                int var205 = (var204 = Math.abs(var203) >> 12) / 60;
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

                            int var206 = var189 / UCls_e.um_a_102(var188, var187, 0, GameEngine.FIXED_ONE, true);
                            var194 -= var191 * var184 >> 12;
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

                            UCls_e.um_a_99(var188, var187, var206, var207, var194, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void fillTriangleClipped(int var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = var5;
        int var7 = var3;
        int var8 = Math.min(var3, var5);
        int var9 = var1;
        if (Math.min(var1, var8) <= 320) {
            var8 = Math.max(var3, var5);
            if (Math.max(var1, var8) >= 0) {
                int var10 = var4;
                int var11 = var2;
                var8 = Math.min(var2, var4);
                int var12 = var0;
                if (Math.min(var0, var8) <= 240) {
                    var8 = Math.max(var2, var4);
                    if (Math.max(var0, var8) >= 0) {
                        if ((var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                            GameEngine.graphics.fillTriangle(var12, var9, var11, var7, var10, var6);
                        }
                    }
                }
            }
        }
    }

    private static void um_ak_217() {
        u_i_ea = u_i_eG + 70;
        u_i_eb = (u_i_eb = u_i_eF + 167) % u_i_eJ;

        while (u_i_eb < 0) {
            u_i_eb = u_i_eb + u_i_eJ;
        }

        boolean var0;
        label27: {
            byte var1 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
            if (u_as_m[var1] != 7 && u_as_m[var1] != 14 && u_as_m[var1] != 8 && u_as_m[var1] != 18) {
                var1 = 0;
                if (raceTrackIndex[var1] != 3) {
                    var0 = true;
                    break label27;
                }
            }

            var0 = false;
        }

        u_z_Q = var0;
        if (u_i_eb >= -20 && u_i_eb <= 0 + u_i_fb + 20) {
            int var2;
            u_i_dZ = var2 = u_i_eb - (0 + u_i_fb / 2);
        } else {
            u_i_dZ >>= 1;
            u_z_Q = false;
        }
    }

    private static int um_i_329(int var0, int var1) {
        return getSunGlareColorFor(var0, var1, u_i_em);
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
        nextGameState = -1;
        isStateChangePending = false;
        isStateJustEntered = true;
        stateFrameCount = 0;
        stateElapsedMs = 0;
        stateStack = new int[32];
        stateStackDepth = 0;
        um_h_319(1);
    }

    final void um_f_301() throws Exception {
        if (isStateJustEntered) {
            musicStartDelay = 0;
            if (gameState != 42) {
                GameEngine.um_h_317();
            }

            isStateJustEntered = false;
            stateFrameCount = 0;
            stateElapsedMs = 0;
            um_g_311(0);
        }

        if (GameEngine.hasJustResumed) {
            musicStartDelay = 2000;
        }

        um_g_311(1);
        int canvasHeight = GameEngine.canvasHeight;
        int canvasWidth = GameEngine.canvasWidth;
        GameEngine.um_b_249(GameEngine.graphics, 0, 0, canvasWidth, canvasHeight);
        um_g_311(2);
        if (isStateChangePending) {
            um_g_311(3);
            isStateChangePending = false;
            isStateJustEntered = true;
            gameState = nextGameState;
            nextGameState = -1;
        }

        Graphics graphics = GameEngine.graphics;
        if (leftSoftKeyId >= 0) {
            String text;
            if ((text = getSoftKeyLabel(leftSoftKeyId)) != null) {
                u_aoq_c[2].um_a_74(1);
                AnimatedSprite sprite = u_aoq_c[2];
                int var5 = BOTTOM_ROW_Y;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, 2, var5, 36, true);
            }

            if (leftSoftKeyId == 4 && !isRaceFinished) {
                AnimatedSprite sprite2 = menuSprites[5];
                int var9 = BOTTOM_ROW_Y;
                Graphics g2 = graphics;
                sprite2.um_a_169(g2, 0, 2, var9, 0, 0, 0);
            }
        }

        String text3;
        if (rightSoftKeyId >= 0 && (text3 = getSoftKeyLabel(rightSoftKeyId)) != null) {
            u_aoq_c[2].um_a_74(1);
            AnimatedSprite sprite3 = u_aoq_c[2];
            int var13 = GameEngine.canvasWidth - 2;
            int var14 = BOTTOM_ROW_Y;
            int var15 = var13;
            String text4 = text3;
            Graphics g3 = graphics;
            sprite3.um_a_172(g3, text4, var15, var14, 40, true);
        }

        stateFrameCount++;
        stateElapsedMs = stateElapsedMs + GameEngine.frameDeltaMs;
        SoundManager.update();
    }

    static {
        int[] ints = new int[]{47, 48, 49};
        String[] strings = new String[]{"LEVEL 1", "LEVEL 2", "LEVEL 3"};
        int var2 = GameEngine.ANGLE_FULL_CIRCLE;
        ints = new int[]{65280, 16711680, 16711680, 16711680};
        ints = new int[]{um_m_349(400), um_m_349(300), um_m_349(200)};
        ints = new int[]{16711680, 65280, 16776960};
    }
}
