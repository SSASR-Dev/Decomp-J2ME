import javax.microedition.lcdui.Graphics;

final class RaceEntity {
    int racerId;
    int entityKind;
    boolean isActive;
    private boolean maybeIsOnSecondBranch;
    int[] hitboxWidths;
    int baseDeceleration;
    int baseSteeringRate;
    int mass;
    int driftMinSpeed;
    int maybeBoostSpeedLimit;
    int[] gearTopSpeeds;
    int[] gearAccelResistance;
    static int previousGear;
    int currentGear;
    private boolean isDriftSparksActive;
    boolean isSlipstreaming;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    private int throttleMode;
//#else
    int throttleMode;
//#endif
    int speed;
    int previousSpeed;
    private static int speedDelta;
    private int targetSpeed;
    private int lastDecelStep;
    private int distanceThisFrame;
    int headingAngle;
    int bodyAngle;
    private int steerInput;
    int driftDirection;
    private boolean isDriftEntering;
    private boolean isDriftEndRequested;
    private boolean isDriftRecovering;
    private int steerHeldTime;
    private int steeringSmoothed;
    private static int steerHoldTime;
    int segmentIndex;
    private int previousSegmentIndex;
    int lateralPosition;
    private int previousLateralPosition;
    int segmentProgress;
    private int previousSegmentProgress;
    private int lateralBump;
    int heightAboveGround;
    private int peakJumpHeight;
    int lap;
    int previousLap;
    int screenX;
    int screenY;
    private int shadowScreenY;
    int spriteScale;
    int visibleSlot;
//#if DEV_W910I_1MB
    private int u_i_aI_v;
    private int u_i_aJ_v;
    private int u_i_aK_v;
    private boolean u_z_q_v;
    int u_i_z_v;
    int u_i_A_v;
    boolean u_z_c_v;
    private boolean u_z_r_v;
    private boolean u_z_s_v;
    private int u_i_aL_v;
    int u_i_B_v;
    private int u_i_aM_v = 0;
    private RaceEntity u_ov_a_v = null;
    private int u_i_aN_v = -1;
    private int u_i_aO_v;
    static int u_i_C_v;
    static int u_i_D_v;
    static int u_i_E_v;
    static int u_i_F_v;
    private int u_i_aP_v;
    private int u_i_aQ_v;
    private int u_i_aR_v;
    boolean u_z_d_v;
    private static int u_i_aS_v;
    private static int u_i_aT_v;
    static int u_i_G_v;
    static int u_i_H_v;
    private static int u_i_aU_v;
    private static int u_i_aV_v;
    private static int u_i_aW_v;
    private static boolean u_z_t_v;
    private static int u_i_aX_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    private int u_i_aI;
    private int u_i_aJ;
    private int u_i_aK;
    private boolean u_z_q;
    int u_i_y;
    int u_i_z;
    boolean u_z_c_f;
    private boolean u_z_r;
    private boolean u_z_s;
    private int u_i_aL;
    int u_i_A;
    private int u_i_aM = 0;
    private RaceEntity u_of_a = null;
    private int u_i_aN = -1;
    private int u_i_aO;
    static int u_i_B;
    static int u_i_C;
    static int u_i_D;
    static int u_i_E;
    private int u_i_aP;
    private int u_i_aQ;
    private int u_i_aR;
    boolean u_z_d_f;
    private static int u_i_aS;
    private static int u_i_aT;
    static int u_i_F;
    static int u_i_G;
    private static int u_i_aU;
    private static int u_i_aV;
    private static int u_i_aW;
    private static boolean u_z_t;
    private static int u_i_aX;
//#elif DEV_W910I_600KB
    private int u_i_aI_v;
    private int u_i_aJ_v;
    private int u_i_aK_v;
    private boolean u_z_q_v;
    int u_i_y_v;
    int u_i_z_v;
    boolean u_z_c_v;
    private boolean u_z_r_v;
    private boolean u_z_s_v;
    private int u_i_aL_v;
    int u_i_A_v;
    private int u_i_aM_v = 0;
    private RaceEntity u_ov_a_v = null;
    private int u_i_aN_v = -1;
    private int u_i_aO_v;
    static int u_i_B_v;
    static int u_i_C_v;
    static int u_i_D_v;
    static int u_i_E_v;
    private int u_i_aP_v;
    private int u_i_aQ_v;
    private int u_i_aR_v;
    boolean u_z_d_v;
    private static int u_i_aS_v;
    private static int u_i_aT_v;
    static int u_i_F_v;
    static int u_i_G_v;
    private static int u_i_aU_v;
    private static int u_i_aV_v;
    private static int u_i_aW_v;
    private static boolean u_z_t_v;
    private static int u_i_aX_v;
//#else
    private int u_i_aI;
    private int u_i_aJ;
    private int u_i_aK;
    private boolean u_z_q;
    int u_i_z;
    int u_i_A;
    boolean u_z_c_f;
    private boolean u_z_r;
    private boolean u_z_s;
    private int u_i_aL;
    int u_i_B;
    private int u_i_aM = 0;
    private RaceEntity u_of_a = null;
    private int u_i_aN = -1;
    private int u_i_aO;
    static int u_i_C;
    static int u_i_D;
    static int u_i_E;
    static int u_i_F;
    private int u_i_aP;
    private int u_i_aQ;
    private int u_i_aR;
    boolean u_z_d_f;
    private static int u_i_aS;
    private static int u_i_aT;
    static int u_i_G;
    static int u_i_H;
    private static int u_i_aU;
    private static int u_i_aV;
    private static int u_i_aW;
    private static boolean u_z_t;
    private static int u_i_aX;
//#endif
    int racePosition;
//#if DEV_W910I_1MB
    int u_i_J_v;
    private int u_i_aY_v;
    private int u_i_aZ_v;
    private int u_i_ba_v;
    static AnimatedSprite u_oh_a_v;
    static AnimatedSprite u_oh_b;
    static AnimatedSprite u_oh_c;
    static AlphaSpriteAnimator u_ot_a_v;
    AlphaSpriteAnimator u_ot_b_v;
    AlphaSpriteAnimator u_ot_c_v;
    AlphaSpriteAnimator u_ot_d;
    AlphaSpriteAnimator u_ot_e;
    AlphaSpriteAnimator u_ot_f;
    UCls_m u_om_a_v;
    AlphaSpriteAnimator u_ot_g;
    boolean u_z_e_v;
    boolean u_z_f_v;
    int u_i_K_v;
    int u_i_L_v;
    static AlphaSpriteAnimator u_ot_h;
    static AlphaSpriteAnimator u_ot_i;
    private static int[] u_ai_d_v = new int[8];
    private static int[] u_ai_e_v = new int[8];
    private static int[] u_ai_f_v = new int[8];
    private static int[] u_ai_g_v = new int[8];
    private static int u_i_bb_v = 0;
    private static int u_i_bc_v = 0;
    int u_i_M_v = -1;
    private int u_i_bd_v = -1;
    int u_i_N_v;
    int u_i_O_v;
    int u_i_P_v = -1;
    int u_i_Q_v;
    int u_i_R_v = 0;
    private boolean u_z_u_v = false;
    int u_i_S_v;
    int u_i_T_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    int u_i_I;
    private int u_i_aY;
    private int u_i_aZ;
    private int u_i_ba;
    static AnimatedSprite u_oq_a;
    static AnimatedSprite u_oq_b;
    static AnimatedSprite u_oq_c;
    static AlphaSpriteAnimator u_ob_a_f;
    AlphaSpriteAnimator u_ob_b_f;
    AlphaSpriteAnimator u_ob_c_f;
    AlphaSpriteAnimator u_ob_d;
    AlphaSpriteAnimator u_ob_e;
    AlphaSpriteAnimator u_ob_f;
    UCls_d u_od_a_f;
    AlphaSpriteAnimator u_ob_g;
    boolean u_z_e;
    boolean u_z_f;
    int u_i_J;
    int u_i_K;
    static AlphaSpriteAnimator u_ob_h;
    static AlphaSpriteAnimator u_ob_i;
    private static int[] u_ai_d = new int[8];
    private static int[] u_ai_e = new int[8];
    private static int[] u_ai_f = new int[8];
    private static int[] u_ai_g = new int[8];
    private static int u_i_bb = 0;
    private static int u_i_bc = 0;
    int u_i_L = -1;
    private int u_i_bd = -1;
    int u_i_M;
    int u_i_N;
    int lastUsedItem = -1;
    int lastUsedItemTimer;
    int ringCount = 0;
    private boolean isLockedOnByHoming = false;
    int itemUsesLeft;
    int itemRouletteTimer;
//#elif DEV_W910I_600KB
    int u_i_I_v;
    private int u_i_aY_v;
    private int u_i_aZ_v;
    private int u_i_ba_v;
    static AnimatedSprite u_oh_a_v;
    static AnimatedSprite u_oh_b;
    static AnimatedSprite u_oh_c;
    static AlphaSpriteAnimator u_ot_a_v;
    AlphaSpriteAnimator u_ot_b_v;
    AlphaSpriteAnimator u_ot_c_v;
    AlphaSpriteAnimator u_ot_d;
    AlphaSpriteAnimator u_ot_e;
    AlphaSpriteAnimator u_ot_f;
    UCls_m u_om_a_v;
    AlphaSpriteAnimator u_ot_g;
    boolean u_z_e_v;
    boolean u_z_f_v;
    int u_i_J_v;
    int u_i_K_v;
    static AlphaSpriteAnimator u_ot_h;
    static AlphaSpriteAnimator u_ot_i;
    private static int[] u_ai_d_v = new int[8];
    private static int[] u_ai_e_v = new int[8];
    private static int[] u_ai_f_v = new int[8];
    private static int[] u_ai_g_v = new int[8];
    private static int u_i_bb_v = 0;
    private static int u_i_bc_v = 0;
    int u_i_L_v = -1;
    private int u_i_bd_v = -1;
    int u_i_M_v;
    int u_i_N_v;
    int u_i_O_v = -1;
    int u_i_P_v;
    int u_i_Q_v = 0;
    private boolean u_z_u_v = false;
    int u_i_R_v;
    int u_i_S_v;
//#else
    int u_i_J;
    private int u_i_aY;
    private int u_i_aZ;
    private int u_i_ba;
    static AnimatedSprite u_oq_a;
    static AnimatedSprite u_oq_b;
    static AnimatedSprite u_oq_c;
    static AlphaSpriteAnimator u_ob_a_f;
    AlphaSpriteAnimator u_ob_b_f;
    AlphaSpriteAnimator u_ob_c_f;
    AlphaSpriteAnimator u_ob_d;
    AlphaSpriteAnimator u_ob_e;
    AlphaSpriteAnimator u_ob_f;
    UCls_d u_od_a_f;
    AlphaSpriteAnimator u_ob_g;
    boolean u_z_e;
    boolean u_z_f;
    int u_i_K;
    int u_i_L;
    static AlphaSpriteAnimator u_ob_h;
    static AlphaSpriteAnimator u_ob_i;
    private static int[] u_ai_d = new int[8];
    private static int[] u_ai_e = new int[8];
    private static int[] u_ai_f = new int[8];
    private static int[] u_ai_g = new int[8];
    private static int u_i_bb = 0;
    private static int u_i_bc = 0;
    int u_i_M = -1;
    private int u_i_bd = -1;
    int u_i_N;
    int u_i_O;
    int lastUsedItem = -1;
    int lastUsedItemTimer;
    int ringCount = 0;
    private boolean isLockedOnByHoming = false;
    int itemUsesLeft;
    int itemRouletteTimer;
//#endif
    int boostTimer;
//#if DEV_W910I_1MB
    int k_i_aG;
    private int k_i_aH;
    private int k_i_aI;
    int k_i_aJ;
    int k_i_aK;
    int k_i_aL;
    private static int[][] k_aai_a = new int[][]{{4, 2}, {128, 2}, {2, 4}, {64, 4}};
    private int k_i_aM;
    private static int k_i_aN;
    private static int k_i_aO;
    private static int k_i_aP;
    private static int k_i_bv;
    private static long k_j_a;
    private static int k_i_bw;
    private static int k_i_bx;
    private static int k_i_by;
    private static int k_i_bz;
    private static int k_i_bA;
    private static boolean k_z_z = false;
    private static int k_i_bB = 3000;
    private static int k_i_bC;
    boolean k_z_q;
    private int k_i_aQ;
    static int k_i_aR = 4096;
//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    int powerState;
    private int powerStateTimer;
    private int itemUseDelay;
    int projectileDirection;
    int projectileTargetId;
    int projectileOwnerId;
    private static int[][] COLLISION_HIT_FLAGS = new int[][]{{4, 2}, {128, 2}, {2, 4}, {64, 4}};
    private int maybeTrackSectionIndex;
    private static int decelScale;
    private static int accelScale;
    private static int topSpeedScale;
    private static int driftSlipAngle;
    private static long lastBrakeTimeMs;
    private static int brakeHeldTime;
    private static int driftStartDelay;
    private static int steerAssistAngle;
    private static int previousSteerAssistAngle;
    private static int steerAssistState;
    private static boolean isSteerAssistActive = false;
    private static int unusedDefault3000 = 3000;
    private static int upshiftTimer;
    private int shieldBubbleRadius;
    private int shieldBubbleRingCount;
    private int shieldBubbleCycle;
    private boolean isShieldFlashing;
    boolean isRespawning;
    private int respawnValue;
    static int slipstreamRange = 4096;
//#else
    int powerState;
    private int powerStateTimer;
    private int itemUseDelay;
    int projectileDirection;
    int projectileTargetId;
    int k_i_aL;
    private static int[][] k_aai_a = new int[][]{{4, 2}, {128, 2}, {2, 4}, {64, 4}};
    private int k_i_aM;
    private static int k_i_aN;
    private static int k_i_aO;
    private static int k_i_aP;
    private static int k_i_bv;
    private static long k_j_a;
    private static int k_i_bw;
    private static int k_i_bx;
    private static int k_i_by;
    private static int k_i_bz;
    private static int k_i_bA;
    private static boolean k_z_z = false;
    private static int k_i_bB = 3000;
    private static int k_i_bC;
    boolean k_z_q;
    private int k_i_aQ;
    static int k_i_aR = 4096;
//#endif
    public int characterType;
    public int spriteId;
    public int maybeSecondarySpriteId;
    public int paletteIndex;
    public int allStarAnimFrameCount;
    public int allStarLoopFrames;
    public String driverName;
    private static int[] aiHitSpinFrames = new int[]{2, 5, 8, 8, 5, 2};
    private static int[] playerHitSpinFrames = new int[]{2, 3, 5, 7, 8, 2, 3, 5, 7, 8};
    public static int lastKnownSegment;
    public static int lastKnownLateral;
    public static int lastKnownProgress;
    private static int hoverLift;
    static boolean isItemBoxEffectActive;
    static boolean isRingEffectActive;
    static boolean isCrashEffectActive;
    private boolean isIssuingAreaAttack = false;
    private static int slowdownDelayCounter = 0;
    private static int UNUSED_QUARTER_FIXED_ONE = GameEngine.FIXED_ONE / 4;
    private static int UNUSED_HALF_FIXED_ONE = GameEngine.FIXED_ONE / 2;
    private static int UNUSED_ANGLE_36_DEG = 36 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int UNUSED_ANGLE_21_DEG = 21 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int UNUSED_SCALED_35 = 35 << 12;
    private static int UNUSED_SCALED_19 = 19 << 12;
    int aiPaceMode = -1;
//#if DEV_K800I_600KB || DEV_K850I_600KB
    static final int u_i_aj = RacingGame.kmhToFixedMetersPerSecond(130);
    static final int u_i_ak = RacingGame.kmhToFixedMetersPerSecond(150);
    static final int u_i_al = RacingGame.kmhToFixedMetersPerSecond(185);
    static final int u_i_am = RacingGame.kmhToFixedMetersPerSecond(215);
    static final int u_i_an = RacingGame.kmhToFixedMetersPerSecond(195);
    static final int u_i_ao = RacingGame.kmhToFixedMetersPerSecond(215);
    static int u_i_ap;
    static int u_i_aq;
    static int u_i_ar;
    private int u_i_bE;
    private boolean u_z_y = false;
    private boolean u_z_z;
    boolean u_z_k;
    int u_i_as;
    private static int u_i_bF;
    private static int u_i_bG;
    private static int u_i_bH;
//#elif DEV_W910I_600KB
    static final int u_i_aj_v = RacingGame.kmhToFixedMetersPerSecond(130);
    static final int u_i_ak_v = RacingGame.kmhToFixedMetersPerSecond(150);
    static final int u_i_al_v = RacingGame.kmhToFixedMetersPerSecond(185);
    static final int u_i_am_v = RacingGame.kmhToFixedMetersPerSecond(215);
    static final int u_i_an_v = RacingGame.kmhToFixedMetersPerSecond(195);
    static final int u_i_ao_v = RacingGame.kmhToFixedMetersPerSecond(215);
    static int u_i_ap_v;
    static int u_i_aq_v;
    static int u_i_ar_v;
    private int u_i_bE_v;
    private boolean u_z_y_v = false;
    private boolean u_z_z_v;
    boolean u_z_k_v;
    int u_i_as_v;
    private static int u_i_bF_v;
    private static int u_i_bG_v;
    private static int u_i_bH_v;
//#else
    static final int AI_SLOW_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(130);
    static final int AI_SLOW_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(150);
    static final int AI_FAST_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(185);
    static final int AI_FAST_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(215);
    static final int AI_CATCH_UP_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(195);
    static final int AI_CATCH_UP_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(215);
    static int aiSlowMinSpeed;
    static int aiFastMinSpeed;
    static int aiCatchUpMinSpeed;
    private int aiTargetLateral;
    private boolean maybeIsCuttingCorner = false;
    private boolean maybeIsBlockedByPlayer;
    boolean isInJump;
    int jumpType;
    private boolean isFallRequested;
    private static int turnSpeedFactor;
    private static int turnAccelFactor;
    private static int turnDistanceFactor;
//#endif

    private boolean isLateralOverlap(RaceEntity var0, int var1, int var2) {
        return this.isLateralOverlapWide(var0, var1, var2, false);
    }

    private boolean isLateralOverlapWide(RaceEntity var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        RaceEntity var4 = var0;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        if (var0.isRespawning) {
//#else
        if (var0.k_z_q) {
//#endif
            return false;
        }

        int var5 = this.hitboxWidths[5];
        int var6 = this.hitboxWidths[5];
        if (((var3) != 0)) {
            var5 <<= 1;
            var6 <<= 1;
        }

        var3 = this.lateralPosition;
        int var7 = var4.lateralPosition;
        if (var3 == var7) {
            return true;
        } else {
            return var3 <= var7 || this.previousLateralPosition >= var4.previousLateralPosition && var3 - var5 >= var7 + var2
                ? var3 < var7 && (this.previousLateralPosition > var4.previousLateralPosition || var3 + var6 > var7 - var1)
                : true;
        }
    }

    private boolean testRacerCollision(RaceEntity var0, boolean param1) { int var1 = param1 ? 1 : 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this != var0 && this.isActive && (!this.u_z_r_v || this.entityKind == 0)) {
//#else
        if (this != var0 && this.isActive && (!this.u_z_r || this.entityKind == 0)) {
//#endif
            int var2 = ((var0.entityKind == 0 && RacingGame.startBoostCharge > 0) ? 1 : 0);
            var0 = var0;
            int var3 = this.getTrackBranch();
            int var4 = var0.getTrackBranch();
            if (var3 != 0 && var3 != var4) {
                return false;
            }

            if (Math.abs(var3 = this.heightAboveGround - var0.heightAboveGround) > 100) {
                return false;
            }

            var3 = this.hitboxWidths[5];
            var4 = this.hitboxWidths[5];
            int var5 = this.hitboxWidths[11];
            int var6 = var0.hitboxWidths[5];
            int var7 = var0.hitboxWidths[5];
            int var8 = var0.hitboxWidths[11];
            int var9 = this.lateralPosition;
            int var10 = var0.lateralPosition;
            int var11 = getSegmentDistance(this.segmentIndex, this.segmentProgress, var0.segmentIndex, var0.segmentProgress);
            int var12 = getSegmentDistance(this.previousSegmentIndex, this.previousSegmentProgress, var0.previousSegmentIndex, var0.previousSegmentProgress);
            int var13;
            if (Math.abs(var13 = var11 - var12) >> 10 > RacingGame.segmentCount >> 1) {
                return false;
            }

            if (((var1) != 0)) {
                if (var11 > 0 || var11 < -5120) {
                    return false;
                }

                if (var11 >= 0 && var11 > 5120) {
                }
            }

            if (((var1) != 0)) {
                if (var11 <= 0) {
                    if (this.isLateralOverlapWide(var0, var6, var7, (var1 != 0))) {
                        return true;
                    }

                    return false;
                }

                if (var11 > 0) {
                }
            }

            var13 = Math.abs(var13 = var0.speed - this.speed);
            int var14 = var0.bodyAngle;
            int var15;
            int var16;
            int var17;
            int var18;
            int var19;
            int var20;
            int var21;
            int var22;
            int var23;
            int var24;
            int var25;
            int var26;
            if (var0.entityKind == 0) {
                int var27 = GameEngine.cos(var14);
                int var28 = GameEngine.cos(var14 - GameEngine.ANGLE_90);
                int var29 = var8 * var27;
                var26 = (var8 >> 1) * var28;
                var14 = GameEngine.fixedToInt(var29 + var6 * var28);
                var15 = GameEngine.fixedToInt(var29 - var7 * var28);
                var16 = GameEngine.fixedToInt(var26 - var6 * var27);
                var17 = GameEngine.fixedToInt(var26 + var7 * var27);
                var18 = GameEngine.fixedToInt(var6 * var28);
                var19 = GameEngine.fixedToInt(-var7 * var28);
                var20 = GameEngine.fixedToInt(-var26 - var6 * var27);
                var21 = GameEngine.fixedToInt(-var26 + var7 * var27);
                int var30 = var14 - var19;
                int var31 = var15 - var18;
                var6 = -(var16 < var20 ? var16 : var20);
                var7 = var17 > var21 ? var17 : var21;
                var26 = var30 > var31 ? var30 : var31;
                var22 = -var3;
                var23 = var5;
                var24 = var3 + var4;
                var25 = var5;
            } else {
                var14 = 0;
                var15 = 0;
                var16 = -GameEngine.fixedToInt(var6);
                var17 = GameEngine.fixedToInt(var7);
                var18 = 0;
                var19 = 0;
                var20 = -GameEngine.fixedToInt(var6);
                var21 = GameEngine.fixedToInt(var7);
                var6 = -(var16 < var20 ? var16 : var20);
                var7 = var17 > var21 ? var17 : var21;
                var26 = 0;
                var22 = -var3;
                var23 = var5;
                var24 = var3 + var4;
                var25 = var5;
            }

            if (var12 >= 0 && var12 - var26 < 0 && var11 - var26 < 0) {
                if (this.isLateralOverlap(var0, var6, var7)) {
                    if ((var1 == 0)) {
                        if (this.previousLateralPosition < var0.previousLateralPosition) {
                            int var32 = var10 - var9 + var16;
                            int var33 = -var11 + var14;
                            int var34 = var10 - var9 + var20;
                            var26 = (byte)(-var11 + var18);
                            int var35 = var10 - var9 + var17;
                            int var36 = -var11 + var15;
                            if (GameEngine.intersectLineWithRect(var32, var33, var34, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var32, var33, var35, var36, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (var10 + var9) / 2;
                            this.lateralPosition = var1 - var4;
                            var0.lateralPosition = var1 + var6;
                            if (var0.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                    var0.applyHit(COLLISION_HIT_FLAGS[2][0], var13, this);
//#else
                                    var0.applyHit(k_aai_a[2][0], var13, this);
//#endif
                                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                this.applyHit(COLLISION_HIT_FLAGS[2][1], var13, var0);
//#else
                                this.applyHit(k_aai_a[2][1], var13, var0);
//#endif
                            } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var0.applyHit(COLLISION_HIT_FLAGS[2][1], var13, this);
                                this.applyHit(COLLISION_HIT_FLAGS[2][1], var13, var0);
//#else
                                var0.applyHit(k_aai_a[2][1], var13, this);
                                this.applyHit(k_aai_a[2][1], var13, var0);
//#endif
                            }
                        } else {
                            int var37 = var10 - var9 + var17;
                            int var38 = -var11 + var15;
                            int var39 = var10 - var9 + var21;
                            var26 = (byte)(-var11 + var19);
                            int var40 = var10 - var9 + var16;
                            int var41 = -var11 + var14;
                            if (GameEngine.intersectLineWithRect(var37, var38, var39, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var37, var38, var40, var41, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (var10 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 + var3;
                            var0.lateralPosition = var1 - var7;
                            if (var0.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                    var0.applyHit(COLLISION_HIT_FLAGS[0][0], var13, this);
//#else
                                    var0.applyHit(k_aai_a[0][0], var13, this);
//#endif
                                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                this.applyHit(COLLISION_HIT_FLAGS[0][1], var13, var0);
//#else
                                this.applyHit(k_aai_a[0][1], var13, var0);
//#endif
                            } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var0.applyHit(COLLISION_HIT_FLAGS[0][1], var13, this);
                                this.applyHit(COLLISION_HIT_FLAGS[0][1], var13, var0);
//#else
                                var0.applyHit(k_aai_a[0][1], var13, this);
                                this.applyHit(k_aai_a[0][1], var13, var0);
//#endif
                            }
                        }
                    }

                    return true;
                }
            } else if (var12 >= 0 && var11 - var26 < 0 && this.isLateralOverlap(var0, var6, var7)) {
                if ((var1 == 0)) {
                    int var42 = var10 - var9 + var17;
                    int var43 = -var11 + var15;
                    int var44 = var10 - var9 + var21;
                    var26 = (byte)(-var11 + var19);
                    int var45 = var10 - var9 + var16;
                    int var46 = -var11 + var14;
                    var1 = var10 - var9 + var20;
                    var2 = -var11 + var18;
                    if (GameEngine.intersectLineWithRect(var42, var43, var44, var26, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var42, var43, var45, var46, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var45, var46, var1, var2, var22, var23, var24, var25) == 0) {
                        return false;
                    }

                    var0.applyHit(1, var13, this);
                    this.applyHit(8, var13, var0);
                }

                return true;
            }

            if (var12 <= 0 && var12 > -var5 && var11 > -var5) {
                if (this.isLateralOverlap(var0, var6, var7)) {
                    if ((var1 == 0)) {
                        if (this.previousLateralPosition < var0.previousLateralPosition) {
                            int var47 = var10 - var9 + var20;
                            int var48 = -var11 + var18;
                            int var49 = var10 - var9 + var16;
                            var26 = (byte)(-var11 + var14);
                            int var50 = var10 - var9 + var21;
                            int var51 = -var11 + var19;
                            if (GameEngine.intersectLineWithRect(var47, var48, var49, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var47, var48, var50, var51, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (var10 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 - var4;
                            var0.lateralPosition = var1 + var6;
                            if (var0.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                    var0.applyHit(COLLISION_HIT_FLAGS[2][0], var13, this);
//#else
                                    var0.applyHit(k_aai_a[2][0], var13, this);
//#endif
                                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                this.applyHit(COLLISION_HIT_FLAGS[2][1], var13, var0);
//#else
                                this.applyHit(k_aai_a[2][1], var13, var0);
//#endif
                            } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var0.applyHit(COLLISION_HIT_FLAGS[2][1], var13, this);
                                this.applyHit(COLLISION_HIT_FLAGS[2][1], var13, var0);
//#else
                                var0.applyHit(k_aai_a[2][1], var13, this);
                                this.applyHit(k_aai_a[2][1], var13, var0);
//#endif
                            }
                        } else {
                            int var52 = var10 - var9 + var21;
                            int var53 = -var11 + var19;
                            int var54 = var10 - var9 + var17;
                            var26 = (byte)(-var11 + var15);
                            int var55 = var10 - var9 + var20;
                            int var56 = -var11 + var18;
                            if (GameEngine.intersectLineWithRect(var52, var53, var54, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var52, var53, var55, var56, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (var10 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 + var3;
                            var0.lateralPosition = var1 - var7;
                            if (var0.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                    var0.applyHit(COLLISION_HIT_FLAGS[0][0], var13, this);
//#else
                                    var0.applyHit(k_aai_a[0][0], var13, this);
//#endif
                                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                this.applyHit(COLLISION_HIT_FLAGS[0][1], var13, var0);
//#else
                                this.applyHit(k_aai_a[0][1], var13, var0);
//#endif
                            } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var0.applyHit(COLLISION_HIT_FLAGS[0][0], var13, this);
                                this.applyHit(COLLISION_HIT_FLAGS[0][1], var13, var0);
//#else
                                var0.applyHit(k_aai_a[0][0], var13, this);
                                this.applyHit(k_aai_a[0][1], var13, var0);
//#endif
                            }
                        }
                    }

                    return true;
                }
            } else if (var12 <= 0 && var11 > -var5 && this.isLateralOverlap(var0, var6, var7)) {
                if ((var1 == 0)) {
                    int var57 = var10 - var9 + var21;
                    int var58 = -var11 + var19;
                    int var59 = var10 - var9 + var17;
                    var26 = (byte)(-var11 + var15);
                    int var60 = var10 - var9 + var20;
                    int var61 = -var11 + var18;
                    var1 = var10 - var9 + var16;
                    var2 = -var11 + var14;
                    if (GameEngine.intersectLineWithRect(var57, var58, var59, var26, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var57, var58, var60, var61, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var60, var61, var1, var2, var22, var23, var24, var25) == 0) {
                        return false;
                    }

                    var0.applyHit(8, var13, this);
                    this.applyHit(1, var13, var0);
                }

                return true;
            }

            return false;
        } else {
            return false;
        }
    }

    final void um_a_182(boolean param0) { int var0 = param0 ? 1 : 0;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        if (!RacingGame.isRaceFinished && !this.isRespawning) {
//#else
        if (!RacingGame.isRaceFinished && !this.k_z_q) {
//#endif
            if (RacingGame.selectedEventCategory != 6 || this.entityKind == 0) {
//#if DEV_W910I_1MB
                var0 = 5 + u_i_D_v;
                int var1 = 5 - u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var0 = 5 + u_i_C;
                int var1 = 5 - u_i_C;
//#elif DEV_W910I_600KB
                var0 = 5 + u_i_C_v;
                int var1 = 5 - u_i_C_v;
//#else
                var0 = 5 + u_i_D;
                int var1 = 5 - u_i_D;
//#endif
                int var2 = this.hitboxWidths.length;
                if (var0 < 0) {
                    var0 = (this.hitboxWidths[var2 - 1]);
                } else if (var0 > var2 - 1) {
                    var0 = (this.hitboxWidths[var2 - 1]);
                } else {
//#if DEV_W910I_1MB
                    var0 = (this.hitboxWidths[5 + u_i_D_v]);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var0 = (this.hitboxWidths[5 + u_i_C]);
//#elif DEV_W910I_600KB
                    var0 = (this.hitboxWidths[5 + u_i_C_v]);
//#else
                    var0 = (this.hitboxWidths[5 + u_i_D]);
//#endif
                }

                if (var1 < 0) {
                    var1 = this.hitboxWidths[var2 - 1];
                } else if (var1 > var2 - 1) {
                    var1 = this.hitboxWidths[var2 - 1];
                } else {
//#if DEV_W910I_1MB
                    var1 = this.hitboxWidths[5 - u_i_D_v];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var1 = this.hitboxWidths[5 - u_i_C];
//#elif DEV_W910I_600KB
                    var1 = this.hitboxWidths[5 - u_i_C_v];
//#else
                    var1 = this.hitboxWidths[5 - u_i_D];
//#endif
                }

                var2 = this.lateralPosition - var0;
                int var3 = this.lateralPosition + var1;
                int var4 = RacingGame.segmentRoadFlags[this.segmentIndex] & 1;
                int var5 = RacingGame.segmentRoadFlags[this.segmentIndex] >> 1 & 1;
                var4 = -RacingGame.roadHalfWidth + var4 * RacingGame.laneWidth - RacingGame.shoulderWidth;
                var5 = RacingGame.roadHalfWidth - var5 * RacingGame.laneWidth + RacingGame.shoulderWidth;
//#if DEV_W910I_1MB
                if ((RacingGame.u_ab_e[this.segmentIndex] & 192) == 64 && RacingGame.um_o_358(0) == 4) {
                    var4 -= 256;
                    var5 += 256;
                    if ((this.lateralPosition < var4 + var0 || this.lateralPosition > var5 - var1) && !this.u_z_d_v) {
                        this.isFallRequested = true;
                        return;
                    }
                }

//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
//#else
                if ((RacingGame.u_ab_e[this.segmentIndex] & 192) == 64 && RacingGame.um_o_357(0) == 4) {
                    var4 -= 256;
                    var5 += 256;
                    if ((this.lateralPosition < var4 + var0 || this.lateralPosition > var5 - var1) && !this.u_z_d_f) {
                        this.isFallRequested = true;
                        return;
                    }
                }

//#endif
                if (this.lateralPosition < var4 + var0) {
                    this.lateralPosition = var4 + var0;
                    if (this.entityKind == 0 && this.driftDirection != 0) {
                        this.isDriftEndRequested = true;
                    }
                }

                if (this.lateralPosition > var5 - var1) {
                    this.lateralPosition = var5 - var1;
                    if (this.entityKind == 0 && this.driftDirection != 0) {
                        this.isDriftEndRequested = true;
                    }
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                boolean var6 = this.u_i_as != 0;
//#elif DEV_W910I_600KB
                boolean var6 = this.u_i_as_v != 0;
//#else
                boolean var6 = this.jumpType != 0;
//#endif

                for (int var7 = 0; var7 < RacingGame.objectSlotsPerSegment; var7++) {
                    int var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var9 = (var8 = RacingGame.u_as_b[this.segmentIndex * RacingGame.objectSlotsPerSegment + var7]) & 15;
//#else
                    int var9 = (var8 = RacingGame.u_as_b_l[this.segmentIndex * RacingGame.objectSlotsPerSegment + var7]) & 15;
//#endif
                    int var10;
                    if ((var10 = var8 & 61440) == 16384) {
                        this.hitBoostPad(var2, var3, var9);
                    } else if (var10 == 40960) {
                        this.hitHazard(var2, var3, var9);
                    } else if (var10 == 20480) {
                        this.triggerMarkerJump(var2, var3, var9);
                    } else if (var10 == 28672) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_1MB || DEV_W910I_600KB
                        this.um_a_83(var2, var3, var9);
//#else
                        this.hitJumpRamp(var2, var3, var9);
//#endif
                    } else if (var10 == 4096) {
                        if (RacingGame.getSceneryCollisionRange(var8, this.segmentIndex)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var5 = RacingGame.u_i_aa;
                            int var11 = RacingGame.u_i_ab;
//#else
                            var5 = RacingGame.u_i_ab_l;
                            int var11 = RacingGame.u_i_ac_l;
//#endif
                            var9 = var5;
                            int var12 = var11;
                            var5 = Math.min(var9, var12);
                            var9 = (var11 = Math.max(var9, var12)) - var2;
                            var10 = var3 - var5;
                            if ((var8 & 0xFF) > 2) {
                                if (var11 < 0 && var9 > 0) {
                                    this.lateralPosition = var11 + var0;
                                    this.previousLateralPosition = this.lateralPosition;
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                    label297:
//#elif DEV_K850I_600KB
                                    label295:
//#else
                                    label301:
//#endif
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            var8 = this.headingAngle;
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                                break label297;
//#elif DEV_K850I_600KB
                                                break label295;
//#else
                                                break label301;
//#endif
                                            }
                                        }

                                        this.applyHit(64, this.speed, null);
                                    }

//#if DEV_W910I_1MB
                                    if (this.entityKind == 2 && this.u_i_M_v == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                    if (this.entityKind == 2 && this.u_i_L == 0) {
//#elif DEV_W910I_600KB
                                    if (this.entityKind == 2 && this.u_i_L_v == 0) {
//#else
                                    if (this.entityKind == 2 && this.u_i_M == 0) {
//#endif
                                        this.um_a_81(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                } else if (var5 > 0 && var10 > 0) {
                                    this.lateralPosition = var5 - var1;
                                    this.previousLateralPosition = this.lateralPosition;
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                    label304:
//#elif DEV_K850I_600KB
                                    label302:
//#else
                                    label308:
//#endif
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            var8 = (short)(this.headingAngle);
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                                break label304;
//#elif DEV_K850I_600KB
                                                break label302;
//#else
                                                break label308;
//#endif
                                            }
                                        }

                                        this.applyHit(128, this.speed, null);
                                    }

//#if DEV_W910I_1MB
                                    if (this.entityKind == 2 && this.u_i_M_v == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                    if (this.entityKind == 2 && this.u_i_L == 0) {
//#elif DEV_W910I_600KB
                                    if (this.entityKind == 2 && this.u_i_L_v == 0) {
//#else
                                    if (this.entityKind == 2 && this.u_i_M == 0) {
//#endif
                                        this.um_a_81(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                }
                            }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        } else if ((var8 & 0xFF) == RacingGame.u_i_Q) {
                            boolean var13 = RacingGame.u_ai_n[this.segmentIndex] != 1 && RacingGame.selectedEventCategory == 0;
                            int var14 = (var5 = ((var8 & 2048) != 0 ? RacingGame.u_i_P : RacingGame.u_i_O) - 128) + 256;
                            boolean var15 = RacingGame.u_i_R == 3;
//#else
                        } else if ((var8 & 0xFF) == RacingGame.u_i_R_l) {
                            boolean var13 = RacingGame.u_ai_p[this.segmentIndex] != 1 && RacingGame.selectedEventCategory == 0;
                            int var14 = (var5 = ((var8 & 2048) != 0 ? RacingGame.u_i_Q_l : RacingGame.u_i_P_l) - 128) + 256;
                            boolean var15 = RacingGame.u_i_S_l == 3;
//#endif
                            if (var13 && (!var6 || var15) && rangesOverlap(var2, var3, var5, var14)) {
//#if DEV_W910I_1MB
                                if (this.k_i_aG != 1 && this.k_i_aG != 4 && this.k_i_aG != 32) {
                                    if (this.entityKind == 0 && RacingGame.u_i_R == 3) {
//#elif DEV_W910I_600KB
                                if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
                                    if (this.entityKind == 0 && RacingGame.u_i_R == 3) {
//#else
                                if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
                                    if (this.entityKind == 0 && RacingGame.u_i_S_l == 3) {
//#endif
                                        isCrashEffectActive = true;
//#if DEV_W910I_1MB
                                        RacingGame.um_a_110(2, 15, false, 0);
                                        RacingGame.u_aot_a[0].um_b_219();
                                        RacingGame.u_aot_a[1].um_b_219();
                                        RacingGame.u_aot_a[2].um_b_219();
                                        RacingGame.u_aot_a[3].um_b_219();
                                        RacingGame.u_aot_a[4].um_b_219();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                        RacingGame.um_a_110(2, 11, false, 0);
                                        RacingGame.u_aob_a_l[0].um_b_219();
                                        RacingGame.u_aob_a_l[1].um_b_219();
                                        RacingGame.u_aob_a_l[2].um_b_219();
                                        RacingGame.u_aob_a_l[3].um_b_219();
                                        RacingGame.u_aob_a_l[4].um_b_219();
//#elif DEV_W910I_600KB
                                        RacingGame.um_a_110(2, 11, false, 0);
                                        RacingGame.u_aot_a[0].um_b_219();
                                        RacingGame.u_aot_a[1].um_b_219();
                                        RacingGame.u_aot_a[2].um_b_219();
                                        RacingGame.u_aot_a[3].um_b_219();
                                        RacingGame.u_aot_a[4].um_b_219();
//#else
                                        RacingGame.um_a_110(2, 15, false, 0);
                                        RacingGame.u_aob_a_l[0].um_b_219();
                                        RacingGame.u_aob_a_l[1].um_b_219();
                                        RacingGame.u_aob_a_l[2].um_b_219();
                                        RacingGame.u_aob_a_l[3].um_b_219();
                                        RacingGame.u_aob_a_l[4].um_b_219();
//#endif
                                        if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80)) {
                                            this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                                        }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    } else if (RacingGame.u_i_R != 13 || RacingGame.u_om_a.u_i_a_m >= 2600) {
//#else
                                    } else if (RacingGame.u_i_S_l != 13 || RacingGame.u_od_a_l.u_i_a_d >= 2600) {
//#endif
                                        this.applyHit(16384, this.speed, null);
                                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    if (RacingGame.u_i_R != 13) {
                                        RacingGame.u_ai_n[this.segmentIndex] = 1;
//#else
                                    if (RacingGame.u_i_S_l != 13) {
                                        RacingGame.u_ai_p[this.segmentIndex] = 1;
//#endif
                                    }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                } else if (this.entityKind == 0 && RacingGame.u_i_R == 3) {
//#else
                                } else if (this.entityKind == 0 && RacingGame.u_i_S_l == 3) {
//#endif
                                    isCrashEffectActive = true;
//#if DEV_W910I_1MB
                                    RacingGame.um_a_110(2, 15, false, 0);
                                    RacingGame.u_aot_a[0].um_b_219();
                                    RacingGame.u_aot_a[1].um_b_219();
                                    RacingGame.u_aot_a[2].um_b_219();
                                    RacingGame.u_aot_a[3].um_b_219();
                                    RacingGame.u_aot_a[4].um_b_219();
                                    RacingGame.u_ai_n[this.segmentIndex] = 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                    RacingGame.um_a_110(2, 11, false, 0);
                                    RacingGame.u_aob_a_l[0].um_b_219();
                                    RacingGame.u_aob_a_l[1].um_b_219();
                                    RacingGame.u_aob_a_l[2].um_b_219();
                                    RacingGame.u_aob_a_l[3].um_b_219();
                                    RacingGame.u_aob_a_l[4].um_b_219();
                                    RacingGame.u_ai_p[this.segmentIndex] = 1;
//#elif DEV_W910I_600KB
                                    RacingGame.um_a_110(2, 11, false, 0);
                                    RacingGame.u_aot_a[0].um_b_219();
                                    RacingGame.u_aot_a[1].um_b_219();
                                    RacingGame.u_aot_a[2].um_b_219();
                                    RacingGame.u_aot_a[3].um_b_219();
                                    RacingGame.u_aot_a[4].um_b_219();
                                    RacingGame.u_ai_n[this.segmentIndex] = 1;
//#else
                                    RacingGame.um_a_110(2, 15, false, 0);
                                    RacingGame.u_aob_a_l[0].um_b_219();
                                    RacingGame.u_aob_a_l[1].um_b_219();
                                    RacingGame.u_aob_a_l[2].um_b_219();
                                    RacingGame.u_aob_a_l[3].um_b_219();
                                    RacingGame.u_aob_a_l[4].um_b_219();
                                    RacingGame.u_ai_p[this.segmentIndex] = 1;
//#endif
                                }
                            }
                        }
                    } else if ((var8 & 61440) == 8192
                        && RacingGame.isEventObjectForCurrentVariant(var8)
//#if DEV_K850I_600KB
                        && RacingGame.um_t_376(var8) == RacingGame.playerRacer.lap) {
//#else
                        && RacingGame.um_t_374(var8) == RacingGame.playerRacer.lap) {
//#endif
                        int var16 = var8 & 0xFF;
                        if (RacingGame.getSceneryCollisionRange(
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var9 = RacingGame.eventExtraInts[RacingGame.um_o_358(0)][RacingGame.um_p_362(0)][var16], this.segmentIndex
//#elif DEV_K850I_600KB
                            var9 = RacingGame.eventExtraInts[RacingGame.um_o_359(0)][RacingGame.um_p_363(0)][var16], this.segmentIndex
//#else
                            var9 = RacingGame.eventExtraInts[RacingGame.um_o_357(0)][RacingGame.um_p_361(0)][var16], this.segmentIndex
//#endif
                        )) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var5 = RacingGame.u_i_aa;
                            int var17 = RacingGame.u_i_ab;
                            var9 = RacingGame.u_i_ab - var2;
//#else
                            var5 = RacingGame.u_i_ab_l;
                            int var17 = RacingGame.u_i_ac_l;
                            var9 = RacingGame.u_i_ac_l - var2;
//#endif
                            var10 = var3 - var5;
                            if (var17 < 0 && var9 > 0) {
                                this.lateralPosition = var17 + var0;
                                this.previousLateralPosition = this.lateralPosition;
                                if (this.entityKind == 0) {
                                    if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                        var8 = (short)(this.headingAngle);
                                        if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                            this.applyHit(16, this.speed, null);
                                            continue;
                                        }
                                    }

                                    this.applyHit(64, this.speed, null);
                                }
                            } else if (var5 > 0 && var10 > 0) {
                                this.lateralPosition = var5 - var1;
                                this.previousLateralPosition = this.lateralPosition;
                                if (this.entityKind == 0) {
                                    if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                        var8 = (short)(this.headingAngle);
                                        if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                            this.applyHit(16, this.speed, null);
                                            continue;
                                        }
                                    }

                                    this.applyHit(128, this.speed, null);
                                }
                            }
                        } else if ((var9 & 0xFF000000) == -16777216) {
                            var8 = (short)(var9 & 0xFF);
                            var5 = (var9 & 983040) >> 16;
                            int var18 = (var9 & 15728640) >> 20;
                            switch (var8) {
                                case 1:
                                    var10 = var18;
                                    var9 = var5;
                                    var18 = var3;
                                    var5 = var2;
                                    RaceEntity var19 = this;
                                    if (this.entityKind != 2 && (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep == 4)) {
                                        var16 = -1536 + (var9 << 9);
                                        boolean var20 = (RacingGame.u_ab_c[var19.segmentIndex] & 1 << var9) == 0;
//#if DEV_W910I_1MB
                                        var19.aiTargetLateral = -1;
                                        RacingGame.u_ai_b[var9] = -9999;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                        var19.u_i_bE = -1;
                                        RacingGame.u_ai_d_l[var9] = -9999;
//#elif DEV_W910I_600KB
                                        var19.u_i_bE_v = -1;
                                        RacingGame.u_ai_b[var9] = -9999;
//#else
                                        var19.aiTargetLateral = -1;
                                        RacingGame.u_ai_d_l[var9] = -9999;
//#endif
                                        if (var20 && rangesOverlap(var5, var18, var16 - 128, var16 + 128)) {
                                            if (var19.entityKind == 0) {
                                                isItemBoxEffectActive = true;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                                RacingGame.um_a_110(2, 14, false, 15);
//#else
                                                RacingGame.um_a_110(2, 19, false, 15);
//#endif
                                            }

//#if DEV_W910I_1MB
                                            if (var19.u_i_M_v == -1 && var19.u_i_N_v == -1) {
                                                var19.u_i_T_v = 8192;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                            if (var19.u_i_L == -1 && var19.u_i_M == -1) {
                                                var19.itemRouletteTimer = 8192;
//#elif DEV_W910I_600KB
                                            if (var19.u_i_L_v == -1 && var19.u_i_M_v == -1) {
                                                var19.u_i_S_v = 8192;
//#else
                                            if (var19.u_i_M == -1 && var19.u_i_N == -1) {
                                                var19.itemRouletteTimer = 8192;
//#endif
                                                if (var10 >= 0 && var10 < 9) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                                    var19.u_i_bd_v = var10;
//#else
                                                    var19.u_i_bd = var10;
//#endif
                                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                                    var19.u_i_bd_v = -1;
//#else
                                                    var19.u_i_bd = -1;
//#endif
                                                }
                                            }

                                            if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 4) {
//#if DEV_W910I_1MB
                                                var19.u_i_T_v = 8192;
                                                var19.u_i_bd_v = 3;
//#elif DEV_W910I_600KB
                                                var19.u_i_S_v = 8192;
                                                var19.u_i_bd_v = 3;
//#else
                                                var19.itemRouletteTimer = 8192;
                                                var19.u_i_bd = 3;
//#endif
                                                RaceEntity var21;
                                                (var21 = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0]).isActive = true;
                                                var21.segmentIndex = (RacingGame.playerRacer.segmentIndex + 5) % RacingGame.segmentCount;
                                                RacingGame.racers[0] = var21;
                                                RacingGame.racers[1] = RacingGame.playerRacer;
                                            }

                                            RacingGame.u_ab_c[var19.segmentIndex] = (byte)(RacingGame.u_ab_c[var19.segmentIndex] | 1 << var9 & 0xFF);
                                        }
                                    }
                                    break;
                                case 2:
                                case 10:
                                    if (var8 == 10
                                        ? RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 8
                                        : RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 7) {
                                        boolean var22 = var8 == 10;
                                        var9 = var5;
                                        var18 = var3;
                                        var5 = var2;
                                        RaceEntity var23 = this;
                                        if (this.entityKind != 2) {
                                            var16 = -1536 + (var9 << 9);
                                            boolean var24 = (RacingGame.u_ab_d[var23.segmentIndex] & 1 << var9) == 0;
                                            short var25 = 128;
                                            if (var22) {
                                                var25 = 250;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                                if (var23.u_i_as != 7 && var23.u_i_as != 3 && var23.u_i_as != 2) {
//#elif DEV_W910I_600KB
                                                if (var23.u_i_as_v != 7 && var23.u_i_as_v != 3 && var23.u_i_as_v != 2) {
//#else
                                                if (var23.jumpType != 7 && var23.jumpType != 3 && var23.jumpType != 2) {
//#endif
                                                    continue;
                                                }
                                            }

                                            if (var24 && rangesOverlap(var5, var18, var16 - var25, var16 + var25)) {
                                                if (var23.entityKind == 0) {
                                                    isRingEffectActive = true;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                                    RacingGame.um_a_110(2, 20, false, var22 ? 0 : 15);
//#else
                                                    RacingGame.um_a_110(2, 25, false, var22 ? 0 : 15);
//#endif
                                                }

                                                if (var22) {
//#if DEV_W910I_1MB
                                                    var23.u_i_R_v += 10;
//#elif DEV_W910I_600KB
                                                    var23.u_i_Q_v += 10;
//#else
                                                    var23.ringCount += 10;
//#endif
                                                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 8) {
                                                        RacingGame.isFireHeldAtStart = RacingGame.TUTORIAL_STEP_DONE_TIME;
                                                    }
                                                } else {
//#if DEV_W910I_1MB
                                                    var23.u_i_R_v++;
//#elif DEV_W910I_600KB
                                                    var23.u_i_Q_v++;
//#else
                                                    var23.ringCount++;
//#endif
                                                }

//#if DEV_W910I_1MB
                                                if (var23.u_i_R_v > 10 && RacingGame.selectedEventCategory != 2) {
                                                    var23.u_i_R_v = 10;
//#elif DEV_W910I_600KB
                                                if (var23.u_i_Q_v > 10 && RacingGame.selectedEventCategory != 2) {
                                                    var23.u_i_Q_v = 10;
//#else
                                                if (var23.ringCount > 10 && RacingGame.selectedEventCategory != 2) {
                                                    var23.ringCount = 10;
//#endif
                                                }

//#if DEV_W910I_1MB
                                                if (var23.u_i_R_v > RacingGame.u_i_L && RacingGame.selectedEventCategory == 2) {
                                                    var23.u_i_R_v = RacingGame.u_i_L;
//#elif DEV_W910I_600KB
                                                if (var23.u_i_Q_v > RacingGame.u_i_L && RacingGame.selectedEventCategory == 2) {
                                                    var23.u_i_Q_v = RacingGame.u_i_L;
//#else
                                                if (var23.ringCount > RacingGame.u_i_M_l && RacingGame.selectedEventCategory == 2) {
                                                    var23.ringCount = RacingGame.u_i_M_l;
//#endif
                                                }

                                                RacingGame.u_ab_d[var23.segmentIndex] = (byte)(RacingGame.u_ab_d[var23.segmentIndex] | 1 << var9 & 0xFF);
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    this.hitBoostPad(var2, var3, var5);
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                default:
                                    break;
                                case 7:
                                    if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 8) {
                                        this.triggerMarkerJump(var2, var3, var5);
                                    }
                                    break;
                                case 8:
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_1MB || DEV_W910I_600KB
                                    this.um_a_83(var2, var3, var5);
//#else
                                    this.hitJumpRamp(var2, var3, var5);
//#endif
                                    break;
                                case 11:
                                    this.hitHazard(var2, var3, var5);
                            }
                        }
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (RacingGame.u_ai_a != null) {
//#else
                if (RacingGame.dynamicRoadObjects != null) {
//#endif
                    byte var26 = -1;

//#if DEV_W910I_1MB
                    label292:
                    for (byte var27 = 0; var27 < RacingGame.u_ai_a.length; var27 += 4) {
                        int var28 = RacingGame.u_ai_a[var27] & 65535;
                        int var29 = RacingGame.u_ai_a[var27] >>> 24;
//#elif DEV_K800I_600KB
                    label288:
                    for (byte var27 = 0; var27 < RacingGame.dynamicRoadObjects.length; var27 += 4) {
                        int var28 = RacingGame.dynamicRoadObjects[var27] & 65535;
                        int var29 = RacingGame.dynamicRoadObjects[var27] >>> 24;
//#elif DEV_W910I_600KB
                    label288:
                    for (byte var27 = 0; var27 < RacingGame.u_ai_a.length; var27 += 4) {
                        int var28 = RacingGame.u_ai_a[var27] & 65535;
                        int var29 = RacingGame.u_ai_a[var27] >>> 24;
//#elif DEV_K850I_600KB
                    label286:
                    for (byte var27 = 0; var27 < RacingGame.dynamicRoadObjects.length; var27 += 4) {
                        int var28 = RacingGame.dynamicRoadObjects[var27] & 65535;
                        int var29 = RacingGame.dynamicRoadObjects[var27] >>> 24;
//#else
                    label292:
                    for (byte var27 = 0; var27 < RacingGame.dynamicRoadObjects.length; var27 += 4) {
                        int var28 = RacingGame.dynamicRoadObjects[var27] & 65535;
                        int var29 = RacingGame.dynamicRoadObjects[var27] >>> 24;
//#endif
                        if (this.segmentIndex == var28 && this.segmentProgress > 400) {
                            short var30 = 256;
                            switch (var29) {
                                case 2:
                                case 3:
                                    var30 = 2048;
                                default:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    int var31 = (var5 = -(var30 >> 1) + RacingGame.u_ai_a[var27 + 1]) + var30;
//#else
                                    int var31 = (var5 = -(var30 >> 1) + RacingGame.dynamicRoadObjects[var27 + 1]) + var30;
//#endif
                                    if (rangesOverlap(var2, var3, var5, var31)) {
                                        if (var29 == 1) {
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                            if (this.characterType == 5) {
                                                break label288;
//#elif DEV_K850I_600KB
                                            if (this.characterType == 5) {
                                                break label286;
//#else
                                            if (this.characterType == 3) {
                                                break label292;
//#endif
                                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            RacingGame.addDynamicRoadObject(2, var28, RacingGame.u_ai_a[var27 + 1], RacingGame.u_ai_a[var27 + 2], 0);
//#else
                                            RacingGame.addDynamicRoadObject(
                                                2, var28, RacingGame.dynamicRoadObjects[var27 + 1], RacingGame.dynamicRoadObjects[var27 + 2], 0
                                            );
//#endif
                                            var26 = var27;
                                        }

//#if DEV_W910I_1MB
                                        if (this.k_i_aG != 1 && this.k_i_aG != 4 && this.k_i_aG != 32) {
//#else
                                        if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
//#endif
                                            this.applyHit(16384, 0, null);
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                            if ((var29 == 2 || var29 == 3) && !this.u_z_k) {
                                                this.u_z_k = true;
//#elif DEV_W910I_600KB
                                            if ((var29 == 2 || var29 == 3) && !this.u_z_k_v) {
                                                this.u_z_k_v = true;
//#else
                                            if ((var29 == 2 || var29 == 3) && !this.isInJump) {
                                                this.isInJump = true;
//#endif
                                                this.heightAboveGround = 0;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                                this.u_i_as = 6;
//#elif DEV_W910I_600KB
                                                this.u_i_as_v = 6;
//#else
                                                this.jumpType = 6;
//#endif
                                            }
                                        }
//#if DEV_K800I_600KB || DEV_W910I_600KB
                                        break label288;
//#elif DEV_K850I_600KB
                                        break label286;
//#else
                                        break label292;
//#endif
                                    }
                                case 4:
                                case 5:
                            }
                        }
                    }

                    if (var26 != -1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        RacingGame.u_ai_a = RacingGame.removeIntRange(RacingGame.u_ai_a, var26, 4);
//#else
                        RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var26, 4);
//#endif
                    }
                }
            }
        }
    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    private void loseRings() {
//#else
    private void km_g_599() {
//#endif
        if (RacingGame.selectedEventCategory != 6) {
//#if DEV_W910I_1MB
            if (this.u_ot_e != null) {
                AlphaSpriteAnimator var0 = this.u_ot_e;
                if (this.u_ot_e.isStopped && this.u_i_R_v > 0) {
                    this.u_ot_e.um_a_86(32, 2, 3000, 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.u_ob_e != null) {
                AlphaSpriteAnimator var0 = this.u_ob_e;
                if (this.u_ob_e.isStopped && this.ringCount > 0) {
                    this.u_ob_e.um_a_86(29, 2, 3000, 1);
//#elif DEV_W910I_600KB
            if (this.u_ot_e != null) {
                AlphaSpriteAnimator var0 = this.u_ot_e;
                if (this.u_ot_e.isStopped && this.u_i_Q_v > 0) {
                    this.u_ot_e.um_a_86(29, 2, 3000, 1);
//#else
            if (this.u_ob_e != null) {
                AlphaSpriteAnimator var0 = this.u_ob_e;
                if (this.u_ob_e.isStopped && this.ringCount > 0) {
                    this.u_ob_e.um_a_86(32, 2, 3000, 1);
//#endif
                }

//#if DEV_W910I_1MB
                this.u_i_R_v = 0;
//#elif DEV_W910I_600KB
                this.u_i_Q_v = 0;
//#else
                this.ringCount = 0;
//#endif
            }
        }
    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_1MB || DEV_W910I_600KB
    private void um_a_83(int var0, int var1, int var2) {
//#else
    private void hitJumpRamp(int var0, int var1, int var2) {
//#endif
        if (this.entityKind == 0 && this.speed < RacingGame.MIN_PLAYER_SPEED) {
            this.speed = this.targetSpeed = RacingGame.MIN_PLAYER_SPEED << 1;
        }

        if (this.entityKind != 0 || this.heightAboveGround <= 512) {
            var2 = -1536 + (var2 << 9);
            if (rangesOverlap(var0, var1, var2 - 820, var2 + 820)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_as = 3;
//#elif DEV_W910I_600KB
                this.u_i_as_v = 3;
//#else
                this.jumpType = 3;
//#endif
                var0 = (this.getTopSpeed() << 3) / 10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aK_v = 1024 << 12;
//#else
                this.u_i_aK = 1024 << 12;
//#endif
                if (this.entityKind == 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.u_i_aK_v = (this.boostTimer <= 0 && this.speed < var0 ? 512 : 1024) << 12;
//#else
                    this.u_i_aK = (this.boostTimer <= 0 && this.speed < var0 ? 512 : 1024) << 12;
//#endif
                }

                if (this.entityKind == 0 && this.boostTimer <= 0 && this.heightAboveGround <= 0 && this.speed < var0) {
                    this.speed >>= 4;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.u_i_aK_v = this.speed;
//#else
                    this.u_i_aK = this.speed;
//#endif
                }

                if (this.boostTimer > 0 || this.speed >= var0) {
                    this.speed = Math.min(RacingGame.kmhToFixedMetersPerSecond(150), this.speed);
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                brakeHeldTime = 0;
//#else
                k_i_bw = 0;
//#endif
                this.throttleMode = 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_z_r_v = false;
//#else
                this.u_z_r = false;
//#endif
            }
        }
    }

    private void triggerMarkerJump(int var0, int var1, int var2) {
//#if DEV_W910I_1MB
        if (this.k_i_aG != 32) {
            boolean var3 = this.jumpType != 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.powerState != 32) {
            boolean var3 = this.u_i_as != 0;
//#elif DEV_W910I_600KB
        if (this.powerState != 32) {
            boolean var3 = this.u_i_as_v != 0;
//#else
        if (this.powerState != 32) {
            boolean var3 = this.jumpType != 0;
//#endif
            var2 = -1536 + (var2 << 9);
//#if DEV_K800I_600KB || DEV_K850I_600KB
            if (!var3 && rangesOverlap(var0, var1, var2 - 160, var2 + 160) && this.u_i_as == 0) {
                this.u_i_as = 7;
//#elif DEV_W910I_600KB
            if (!var3 && rangesOverlap(var0, var1, var2 - 160, var2 + 160) && this.u_i_as_v == 0) {
                this.u_i_as_v = 7;
//#else
            if (!var3 && rangesOverlap(var0, var1, var2 - 160, var2 + 160) && this.jumpType == 0) {
                this.jumpType = 7;
//#endif
            }
        }
    }

    private void hitBoostPad(int var0, int var1, int var2) {
//#if DEV_W910I_1MB
        if (this.k_i_aG != 32) {
//#else
        if (this.powerState != 32) {
//#endif
            if (RacingGame.selectedEventCategory != 6) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                boolean var3 = this.u_i_as != 0;
//#elif DEV_W910I_600KB
                boolean var3 = this.u_i_as_v != 0;
//#else
                boolean var3 = this.jumpType != 0;
//#endif
                int var4;
                var2 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4)) {
                    this.boostTimer = 4096;
                    if (this.entityKind == 0) {
                        this.speed = Math.max(RacingGame.kmhToFixedMetersPerSecond(135), this.speed);
                        RacingGame.um_a_86(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.um_a_110(2, 13, false, 0);
//#else
                        RacingGame.um_a_110(2, 18, false, 0);
//#endif
                        um_a_110(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                    }
                }
            }
        }
    }

    private void hitHazard(int var0, int var1, int var2) {
//#if DEV_W910I_1MB
        if (this.k_i_aG != 1 && this.k_i_aG != 32) {
//#else
        if (this.powerState != 1 && this.powerState != 32) {
//#endif
            if (RacingGame.selectedEventCategory != 6) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                boolean var3 = this.u_i_as != 0;
//#elif DEV_W910I_600KB
                boolean var3 = this.u_i_as_v != 0;
//#else
                boolean var3 = this.jumpType != 0;
//#endif
                int var4;
                var2 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
//#if DEV_W910I_1MB
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4) && this.u_i_B_v != 16384) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4) && this.u_i_A != 16384) {
//#elif DEV_W910I_600KB
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4) && this.u_i_A_v != 16384) {
//#else
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4) && this.u_i_B != 16384) {
//#endif
                    this.applyHit(16384, this.speed, null);
                }
            }
        }
    }

    final void applyHit(int var0, int var1, RaceEntity var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!this.u_z_r_v) {
            this.u_z_c_v = true;
            this.u_z_r_v = false;
//#else
        if (!this.u_z_r) {
            this.u_z_c_f = true;
            this.u_z_r = false;
//#endif
            boolean var3 = false;
            boolean var4 = false;
            if ((var0 & 32) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_86(1000, 1, 0, 4);
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
//#else
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
//#endif
            } else if ((var0 & 1) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 2) != 0) {
                if (this.entityKind == 0) {
                    um_a_110(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (var2 == null || var2.entityKind != 1) {
                    var3 = true;
                } else if (var2.mass > this.mass) {
                    this.lateralPosition += 100;
                } else {
                    var2.lateralPosition -= 100;
                }

                this.lateralBump = 10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
//#else
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
//#endif
            } else if ((var0 & 4) != 0) {
                if (this.entityKind == 0) {
                    um_a_110(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (var2 == null || var2.entityKind != 1) {
                    var4 = true;
                } else if (var2.mass > this.mass) {
                    this.lateralPosition -= 100;
                } else {
                    var2.lateralPosition += 100;
                }

                this.lateralBump = -10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
//#else
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
//#endif
            } else if ((var0 & 8) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 64) != 0) {
                if (this.entityKind == 0) {
                    um_a_110(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var3 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
//#else
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
//#endif
            } else if ((var0 & 128) != 0) {
                if (this.entityKind == 0) {
                    um_a_110(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var4 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
//#else
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
//#endif
            } else if ((var0 & 256) != 0) {
//#if DEV_W910I_1MB
                this.u_i_B_v = 256;
                this.u_i_aL_v = RacerTuning.STUN_TIME;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_A = 256;
                this.u_i_aL = RacerTuning.STUN_TIME;
//#elif DEV_W910I_600KB
                this.u_i_A_v = 256;
                this.u_i_aL_v = RacerTuning.STUN_TIME;
//#else
                this.u_i_B = 256;
                this.u_i_aL = RacerTuning.STUN_TIME;
//#endif
            } else if ((var0 & 512) != 0) {
//#if DEV_W910I_1MB
                this.u_i_B_v = 512;
                this.u_i_aL_v = RacerTuning.STUN_TIME >> 3;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_A = 512;
                this.u_i_aL = RacerTuning.STUN_TIME >> 3;
//#elif DEV_W910I_600KB
                this.u_i_A_v = 512;
                this.u_i_aL_v = RacerTuning.STUN_TIME >> 3;
//#else
                this.u_i_B = 512;
                this.u_i_aL = RacerTuning.STUN_TIME >> 3;
//#endif
            } else if ((var0 & 1024) != 0) {
//#if DEV_W910I_1MB
                this.u_i_B_v = 1024;
                this.u_i_aL_v = RacerTuning.STUN_TIME >> 3;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_A = 1024;
                this.u_i_aL = RacerTuning.STUN_TIME >> 3;
//#elif DEV_W910I_600KB
                this.u_i_A_v = 1024;
                this.u_i_aL_v = RacerTuning.STUN_TIME >> 3;
//#else
                this.u_i_B = 1024;
                this.u_i_aL = RacerTuning.STUN_TIME >> 3;
//#endif
            } else if ((var0 & 16384) != 0) {
//#if DEV_W910I_1MB
                this.km_g_599();
                this.u_i_B_v = 16384;
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.loseRings();
                this.u_i_A = 16384;
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
                u_i_D = 0;
//#elif DEV_W910I_600KB
                this.loseRings();
                this.u_i_A_v = 16384;
                this.u_i_aL_v = RacerTuning.HIT_RECOVERY_TIME;
                u_i_D_v = 0;
//#else
                this.km_g_599();
                this.u_i_B = 16384;
                this.u_i_aL = RacerTuning.HIT_RECOVERY_TIME;
                u_i_E = 0;
//#endif
                if (var1 == 0 && this != RacingGame.playerRacer) {
                    this.speed = this.targetSpeed = RacingGame.kmhToFixedMetersPerSecond(0);
                } else if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80) && this.speed > var1 >> 1) {
                    this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                this.consumeTrailingItem(false);
//#else
                this.km_b_455(false);
//#endif
            } else if ((var0 & 2048) != 0) {
//#if DEV_W910I_1MB
                this.u_i_B_v = 2048;
                this.u_i_aL_v = RacerTuning.BOOST_HIT_STATE_TIME;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_A = 2048;
                this.u_i_aL = RacerTuning.BOOST_HIT_STATE_TIME;
//#elif DEV_W910I_600KB
                this.u_i_A_v = 2048;
                this.u_i_aL_v = RacerTuning.BOOST_HIT_STATE_TIME;
//#else
                this.u_i_B = 2048;
                this.u_i_aL = RacerTuning.BOOST_HIT_STATE_TIME;
//#endif
            } else if ((var0 & 4096) != 0) {
//#if DEV_W910I_1MB
                this.u_i_B_v = 4096;
                this.u_i_aL_v = RacerTuning.BOOST_HIT_STATE_TIME;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_A = 4096;
                this.u_i_aL = RacerTuning.BOOST_HIT_STATE_TIME;
//#elif DEV_W910I_600KB
                this.u_i_A_v = 4096;
                this.u_i_aL_v = RacerTuning.BOOST_HIT_STATE_TIME;
//#else
                this.u_i_B = 4096;
                this.u_i_aL = RacerTuning.BOOST_HIT_STATE_TIME;
//#endif
            }

            if ((var0 & 16) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_z_s_v = this.lateralPosition < 0;
                this.u_z_r_v = true;
                this.u_i_aL_v = RacerTuning.WALL_CRASH_TIME;
//#else
                this.u_z_s = this.lateralPosition < 0;
                this.u_z_r = true;
                this.u_i_aL = RacerTuning.WALL_CRASH_TIME;
//#endif
                this.throttleMode = 1;
                if (this.entityKind == 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    RacingGame.um_a_86(RacingGame.um_m_350(1000), 0, 2, 4);
                    u_ot_h.um_b_219();
                    u_ot_i.um_b_219();
//#elif DEV_K850I_600KB
                    RacingGame.um_a_86(RacingGame.um_m_351(1000), 0, 2, 4);
                    u_ob_h.um_b_219();
                    u_ob_i.um_b_219();
//#else
                    RacingGame.um_a_86(RacingGame.um_m_349(1000), 0, 2, 4);
                    u_ob_h.um_b_219();
                    u_ob_i.um_b_219();
//#endif
                }
            }

            if (this.entityKind == 0) {
                if (this.driftDirection != 0 && var2 != null && var2.entityKind != 1) {
                    this.isDriftEndRequested = true;
                }

                if (var3) {
                    this.lateralPosition += 200;
                }

                if (var4) {
                    this.lateralPosition -= 200;
                }

                if (!RacingGame.isRaceFinished) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    RacingGame.um_a_110(2, 11, false, 0);
//#else
                    RacingGame.um_a_110(2, 15, false, 0);
//#endif
                    if (RacingGame.k_z_K) {
                        GameEngine.um_d_278(100);
                    }
                }
            }
        }
    }

    final void um_a_74(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_z_r_v) {
            if (this.u_i_aL_v > var0) {
                this.u_i_aL_v -= var0;
//#else
        if (this.u_z_r) {
            if (this.u_i_aL > var0) {
                this.u_i_aL -= var0;
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aL_v = 0;
//#else
                this.u_i_aL = 0;
//#endif
            }

            if (this.entityKind == 0) {
                int var1 = this.speed;
                int var2;
                int var3 = Math.max(var2 = var0 << 1, 0);
                int var4 = GameEngine.FIXED_ONE;
                this.speed = var1 + (Math.min(var3, var4) * (-this.speed / 10) >> 12);
                this.headingAngle = this.headingAngle - (this.headingAngle >> 1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.u_i_aL_v == 0) {
//#else
                if (this.u_i_aL == 0) {
//#endif
                    RaceEntity var5 = this;
                    this.speed = 0;
                    var5.targetSpeed = 0;
                    var5.headingAngle = 0;
//#if DEV_W910I_1MB
                    var5.u_z_c_v = false;
                    var5.u_z_r_v = false;
                    var5.u_i_aL_v = 0;
                    var5.u_i_B_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var5.u_z_c_f = false;
                    var5.u_z_r = false;
                    var5.u_i_aL = 0;
                    var5.u_i_A = 0;
//#elif DEV_W910I_600KB
                    var5.u_z_c_v = false;
                    var5.u_z_r_v = false;
                    var5.u_i_aL_v = 0;
                    var5.u_i_A_v = 0;
//#else
                    var5.u_z_c_f = false;
                    var5.u_z_r = false;
                    var5.u_i_aL = 0;
                    var5.u_i_B = 0;
//#endif
                    um_c_252();
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_ot_h.um_a_74(var0);
                u_ot_i.um_a_74(var0);
//#else
                u_ob_h.um_a_74(var0);
                u_ob_i.um_a_74(var0);
//#endif
                RacingGame.startBoostCharge = 0;
            }
//#if DEV_W910I_1MB
        } else if (this.u_i_aL_v > 0) {
            this.u_i_aL_v -= var0;
            if (this.u_i_aL_v <= 0) {
                this.u_i_B_v = 0;
                this.u_z_c_v = false;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        } else if (this.u_i_aL > 0) {
            this.u_i_aL -= var0;
            if (this.u_i_aL <= 0) {
                this.u_i_A = 0;
                this.u_z_c_f = false;
//#elif DEV_W910I_600KB
        } else if (this.u_i_aL_v > 0) {
            this.u_i_aL_v -= var0;
            if (this.u_i_aL_v <= 0) {
                this.u_i_A_v = 0;
                this.u_z_c_v = false;
//#else
        } else if (this.u_i_aL > 0) {
            this.u_i_aL -= var0;
            if (this.u_i_aL <= 0) {
                this.u_i_B = 0;
                this.u_z_c_f = false;
//#endif
            }

            if (this.entityKind == 0) {
                RacingGame.startBoostCharge = 0;
            }
        }

        if (this.lateralBump != 0) {
            this.lateralPosition = this.lateralPosition + (this.lateralBump > 0 ? 5 : -5);
            this.lateralBump = this.lateralBump + (this.lateralBump > 0 ? -5 : 5);
        }

        if (this.entityKind == 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (RaceEffects.u_om_b != null) {
                RaceEffects.u_om_b.um_a_74(var0);
                if (RaceEffects.u_om_b.u_z_a_m) {
                    UCls_m var6 = RaceEffects.u_om_b;
                    RaceEffects.u_om_b.u_z_a_m = false;
                    var6.u_i_a_m = 0;
                    var6.u_i_c_m = var6.u_i_b_m;
//#else
            if (RaceEffects.u_od_b != null) {
                RaceEffects.u_od_b.um_a_74(var0);
                if (RaceEffects.u_od_b.u_z_a_d) {
                    UCls_d var6 = RaceEffects.u_od_b;
                    RaceEffects.u_od_b.u_z_a_d = false;
                    var6.u_i_a_d = 0;
                    var6.u_i_c_d = var6.u_i_b_d;
//#endif
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (RaceEffects.u_ot_b != null) {
                RaceEffects.u_ot_b.um_a_74(var0);
                if (RaceEffects.u_ot_b.isStopped) {
                    RaceEffects.u_ot_b.um_b_219();
//#else
            if (RaceEffects.u_ob_b != null) {
                RaceEffects.u_ob_b.um_a_74(var0);
                if (RaceEffects.u_ob_b.isStopped) {
                    RaceEffects.u_ob_b.um_b_219();
//#endif
                }
            }
        }

//#if DEV_W910I_1MB
        if (RacingGame.u_om_a != null && this.entityKind == 0) {
            if (RacingGame.um_o_358(0) == 6 && RacingGame.u_i_aw % 10 < 8) {
//#elif DEV_K800I_600KB
        if (RacingGame.u_od_a_l != null && this.entityKind == 0) {
            if (RacingGame.um_o_357(0) == 5 && RacingGame.u_i_ax_l % 10 < 8) {
//#elif DEV_W910I_600KB
        if (RacingGame.u_om_a != null && this.entityKind == 0) {
            if (RacingGame.um_o_358(0) == 5 && RacingGame.u_i_aw % 10 < 8) {
//#elif DEV_K850I_600KB
        if (RacingGame.u_od_a_l != null && this.entityKind == 0) {
            if (RacingGame.um_o_359(0) == 5 && RacingGame.u_i_ax_l % 10 < 8) {
//#else
        if (RacingGame.u_od_a_l != null && this.entityKind == 0) {
            if (RacingGame.um_o_357(0) == 6 && RacingGame.u_i_ax_l % 10 < 8) {
//#endif
                return;
            }

//#if DEV_W910I_1MB
            if (RacingGame.k_i_c == 42) {
                RacingGame.u_om_a.um_a_74(var0);
//#elif DEV_W910I_600KB
            if (RacingGame.gameState == 42) {
                RacingGame.u_om_a.um_a_74(var0);
//#else
            if (RacingGame.gameState == 42) {
                RacingGame.u_od_a_l.um_a_74(var0);
//#endif
            }
        }
    }

    private static boolean rangesOverlap(int var0, int var1, int var2, int var3) {
        boolean var4;
        int var5 = (var4 = var1 - var0 >= var3 - var2) ? var0 : var2;
        int var6 = var4 ? var1 : var3;
        var0 = !var4 ? var0 : var2;
        var1 = !var4 ? var1 : var3;
        return var5 < var1 && var6 > var1 || var6 > var0 && var5 < var0 || var6 > var1 && var5 < var0;
    }

    final boolean projectToScreen(int var0) {
        int var1;
        int var2;
        if (this.entityKind == 0
//#if DEV_K850I_600KB
            && (!RacingGame.isRaceFinished || RacingGame.um_q_367(0) != 0 && RacingGame.um_q_367(0) != 2)
//#else
            && (!RacingGame.isRaceFinished || RacingGame.um_q_365(0) != 0 && RacingGame.um_q_365(0) != 2)
//#endif
            && (RacingGame.um_a_65() != 0 || RacingGame.um_a_65() == 0)
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
            RacingGame.convertToSegmentFrame(this.lateralPosition, this.segmentProgress, this.segmentIndex, RacingGame.cameraSegment);
            var1 = RacingGame.convertedLateral;
            int var3 = RacingGame.convertedProgress;
            var1 -= RacingGame.cameraLateral;
            int var4;
            int var5 = GameEngine.um_d_280(var4 = var3 - RacingGame.cameraProgress, var1);
            var1 = RacingGame.cameraYaw + RacingGame.cameraYawExtra;
            var1 = var5 - var1;
            if ((var2 = var3 = RacingGame.cameraDistanceBehind + RacingGame.maybeBoostCameraLag) <= 0) {
                return false;
            }

            var1 = GameEngine.fixedToInt(GameEngine.cos(var1 - GameEngine.ANGLE_90) * var2);
        } else {
            if ((var2 = GameEngine.fixedToInt(RacingGame.slotDirZ[var0] * this.segmentProgress) + RacingGame.slotCameraDepth[var0] + 1 >> 1 << 1) <= 0) {
                return false;
            }

            var1 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * this.segmentProgress) + this.lateralPosition + RacingGame.slotCameraX[var0];
        }

        int var6 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * this.segmentProgress) + RacingGame.maybeSlotCameraY[var0];
        var1 = RacingGame.screenCenterX + var1 * RacingGame.maybeCameraPresetParam / var2;
        var0 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var2;
        int var7;
        if (this.heightAboveGround == 0) {
            var7 = var0;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            if (this.spriteId == 46) {
//#else
            if (this.spriteId == 62) {
//#endif
                var6 += hoverLift;
                var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var2;
            }
        } else {
            var6 += this.heightAboveGround;
            var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var2;
        }

        label36: {
            var6 = RacingGame.cameraDistanceBehind;
            if (var2 > var6) {
                var2 -= 40;
                if (var2 < var6) {
                    var6 = GameEngine.FIXED_ONE;
                    break label36;
                }
            }

            var6 = (1087 << 12) / var2;
        }

        this.screenX = var1;
        this.screenY = var7;
        this.shadowScreenY = var0;
        this.spriteScale = var6;
        return true;
    }

    final void um_a_66() { boolean var78 = false;
        switch (this.entityKind) {
            case 0:
                if (RacingGame.um_a_65() != 0 && RacingGame.um_a_65() != 0) {
                    if (RacingGame.um_a_65() == 0) {
                        return;
                    }
                } else {
                    int var0 = this.screenY;
                    int var1 = this.screenX;
                    RaceEntity var2 = this;
                    RacingGame.drawSurfaceParticles();
//#if DEV_W910I_1MB
                    if (u_i_H_v > 0) {
                        drawTimedAnimationFrame(RacingGame.u_aoh_a[0], 0, var1, var0, RacerTuning.OVERLAY_ANIM_TIME - u_i_H_v, RacerTuning.OVERLAY_ANIM_TIME);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (u_i_G > 0) {
                        drawTimedAnimationFrame(
                            RacingGame.menuSprites[0], 0, var1, var0, RacerTuning.OVERLAY_ANIM_TIME - u_i_G, RacerTuning.OVERLAY_ANIM_TIME
                        );
//#elif DEV_W910I_600KB
                    if (u_i_G_v > 0) {
                        drawTimedAnimationFrame(RacingGame.u_aoh_a[0], 0, var1, var0, RacerTuning.OVERLAY_ANIM_TIME - u_i_G_v, RacerTuning.OVERLAY_ANIM_TIME);
//#else
                    if (u_i_H > 0) {
                        drawTimedAnimationFrame(
                            RacingGame.menuSprites[0], 0, var1, var0, RacerTuning.OVERLAY_ANIM_TIME - u_i_H, RacerTuning.OVERLAY_ANIM_TIME
                        );
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (RacingGame.u_i_U > 0 && (RacingGame.u_i_U / RacingGame.u_i_T % 2 == 1 || RacingGame.u_i_U < RacingGame.u_i_S)) {
//#else
                    if (RacingGame.u_i_V_l > 0 && (RacingGame.u_i_V_l / RacingGame.u_i_U_l % 2 == 1 || RacingGame.u_i_V_l < RacingGame.u_i_T_l)) {
//#endif
                        GameEngine.um_e_294(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, 240, 320);
                    }

                    var0 = var0;
//#if DEV_W910I_1MB
                    if (var2.heightAboveGround == 0 && var2.k_i_aG != 32 && (u_i_G_v > 0 || var2.driftDirection != 0) && var2.speed > 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var2.heightAboveGround == 0 && var2.powerState != 32 && (u_i_F > 0 || var2.driftDirection != 0) && var2.speed > 0) {
//#elif DEV_W910I_600KB
                    if (var2.heightAboveGround == 0 && var2.powerState != 32 && (u_i_F_v > 0 || var2.driftDirection != 0) && var2.speed > 0) {
//#else
                    if (var2.heightAboveGround == 0 && var2.powerState != 32 && (u_i_G > 0 || var2.driftDirection != 0) && var2.speed > 0) {
//#endif
                        var2.drawDustAndSkidEffects(2, 0);
                    }

                    int var3 = 0;
//#if DEV_W910I_1MB
                    int var4 = u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    int var4 = u_i_C;
//#elif DEV_W910I_600KB
                    int var4 = u_i_C_v;
//#else
                    int var4 = u_i_D;
//#endif
                    int var5 = var4 + 5;
//#if DEV_W910I_1MB
                    if (u_i_D_v == 1 && u_i_aS_v == -1 || u_i_D_v == -1 && u_i_aS_v == 1) {
                        u_i_D_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (u_i_C == 1 && u_i_aS == -1 || u_i_C == -1 && u_i_aS == 1) {
                        u_i_C = 0;
//#elif DEV_W910I_600KB
                    if (u_i_C_v == 1 && u_i_aS_v == -1 || u_i_C_v == -1 && u_i_aS_v == 1) {
                        u_i_C_v = 0;
//#else
                    if (u_i_D == 1 && u_i_aS == -1 || u_i_D == -1 && u_i_aS == 1) {
                        u_i_D = 0;
//#endif
                        var5 = 5;
                    }

//#if DEV_W910I_1MB
                    if (var2.k_i_aG == 32) {
//#else
                    if (var2.powerState == 32) {
//#endif
                        var4 = var2.allStarAnimFrameCount;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (var2.u_i_aQ_v == 0) {
//#else
                        if (var2.u_i_aQ == 0) {
//#endif
                            var3 = 3;
//#if DEV_W910I_1MB
                            if (u_i_E_v >= var4) {
                                var2.u_i_aQ_v++;
                                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (u_i_D >= var4) {
                                var2.u_i_aQ++;
                                u_i_D = 0;
//#elif DEV_W910I_600KB
                            if (u_i_D_v >= var4) {
                                var2.u_i_aQ_v++;
                                u_i_D_v = 0;
//#else
                            if (u_i_E >= var4) {
                                var2.u_i_aQ++;
                                u_i_E = 0;
//#endif
                            }

//#if DEV_W910I_1MB
                            var5 = u_i_E_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            var5 = u_i_D;
//#elif DEV_W910I_600KB
                            var5 = u_i_D_v;
//#else
                            var5 = u_i_E;
//#endif
                        }

//#if DEV_W910I_1MB
                        if (var2.u_i_aQ_v == 1) {
                            u_i_E_v = u_i_E_v % var2.allStarLoopFrames;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var2.u_i_aQ == 1) {
                            u_i_D = u_i_D % var2.allStarLoopFrames;
//#elif DEV_W910I_600KB
                        if (var2.u_i_aQ_v == 1) {
                            u_i_D_v = u_i_D_v % var2.allStarLoopFrames;
//#else
                        if (var2.u_i_aQ == 1) {
                            u_i_E = u_i_E % var2.allStarLoopFrames;
//#endif
                            var3 = 4;
//#if DEV_W910I_1MB
                            if (var2.k_i_aH < 2457) {
                                var2.u_i_aQ_v++;
                                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (var2.powerStateTimer < 2457) {
                                var2.u_i_aQ++;
                                u_i_D = 0;
//#elif DEV_W910I_600KB
                            if (var2.powerStateTimer < 2457) {
                                var2.u_i_aQ_v++;
                                u_i_D_v = 0;
//#else
                            if (var2.powerStateTimer < 2457) {
                                var2.u_i_aQ++;
                                u_i_E = 0;
//#endif
                            }

//#if DEV_W910I_1MB
                            if (u_i_D_v > 1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (u_i_C > 1) {
//#elif DEV_W910I_600KB
                            if (u_i_C_v > 1) {
//#else
                            if (u_i_D > 1) {
//#endif
                                var5 = 3;
//#if DEV_W910I_1MB
                            } else if (u_i_D_v < -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            } else if (u_i_C < -1) {
//#elif DEV_W910I_600KB
                            } else if (u_i_C_v < -1) {
//#else
                            } else if (u_i_D < -1) {
//#endif
                                var5 = 2;
                            } else {
                                var5 = 0;
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (var2.u_i_aQ_v == 2) {
//#else
                        if (var2.u_i_aQ == 2) {
//#endif
                            var3 = 3;
//#if DEV_W910I_1MB
                            if (u_i_E_v >= var4) {
                                var2.k_i_aH = 0;
                                var2.k_i_aG = 0;
                                var2.u_i_aQ_v = 0;
                                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (u_i_D >= var4) {
                                var2.powerStateTimer = 0;
                                var2.powerState = 0;
                                var2.u_i_aQ = 0;
                                u_i_D = 0;
//#elif DEV_W910I_600KB
                            if (u_i_D_v >= var4) {
                                var2.powerStateTimer = 0;
                                var2.powerState = 0;
                                var2.u_i_aQ_v = 0;
                                u_i_D_v = 0;
//#else
                            if (u_i_E >= var4) {
                                var2.powerStateTimer = 0;
                                var2.powerState = 0;
                                var2.u_i_aQ = 0;
                                u_i_E = 0;
//#endif
                                if (!RacingGame.isRaceFinished) {
                                    RacingGame.um_a_74(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    RacingGame.u_i_az = 0;
                                    RacingGame.playSound(0, RacingGame.u_i_ay, false);
//#else
                                    RacingGame.u_i_aA_l = 0;
                                    RacingGame.playSound(0, RacingGame.u_i_az_l, false);
//#endif
                                }
                            }

//#if DEV_W910I_1MB
                            var5 = u_i_E_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            var5 = u_i_D;
//#elif DEV_W910I_600KB
                            var5 = u_i_D_v;
//#else
                            var5 = u_i_E;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var5 = u_oh_a_v.um_d_280(var3, var5);
//#else
                        var5 = u_oq_a.um_d_280(var3, var5);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var2.u_i_B_v == 16384 || var2.u_i_B_v == 1024 || var2.u_i_B_v == 512 || var2.u_i_B_v == 2048 || var2.u_i_B_v == 4096) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var2.u_i_A == 16384 || var2.u_i_A == 1024 || var2.u_i_A == 512 || var2.u_i_A == 2048 || var2.u_i_A == 4096) {
//#elif DEV_W910I_600KB
                    if (var2.u_i_A_v == 16384 || var2.u_i_A_v == 1024 || var2.u_i_A_v == 512 || var2.u_i_A_v == 2048 || var2.u_i_A_v == 4096) {
//#else
                    if (var2.u_i_B == 16384 || var2.u_i_B == 1024 || var2.u_i_B == 512 || var2.u_i_B == 2048 || var2.u_i_B == 4096) {
//#endif
                        int[] var6;
                        if (var2 == RacingGame.playerRacer) {
                            var6 = playerHitSpinFrames;
                        } else {
                            var6 = aiHitSpinFrames;
                        }

//#if DEV_W910I_1MB
                        var5 = var6[u_i_E_v];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        var5 = var6[u_i_D];
//#elif DEV_W910I_600KB
                        var5 = var6[u_i_D_v];
//#else
                        var5 = var6[u_i_E];
//#endif
                    }

                    int var7 = var5;
                    var3 = var0;
                    int var8 = var1;
                    RaceEntity var9 = var2;
                    int var10 = -1;
                    if (var7 >= 0 && var7 <= 10) {
                        var10 = var7 + 11;
                    }

//#if DEV_W910I_1MB
                    int var11 = ((RacingGame.k_i_c == 42 && (RacingGame.u_i_aw & 2) == 0 && var10 > 0 && var9.speed > 0) ? 1 : 0);
//#elif DEV_W910I_600KB
                    int var11 = ((RacingGame.gameState == 42 && (RacingGame.u_i_aw & 2) == 0 && var10 > 0 && var9.speed > 0) ? 1 : 0);
//#else
                    int var11 = ((RacingGame.gameState == 42 && (RacingGame.u_i_ax_l & 2) == 0 && var10 > 0 && var9.speed > 0) ? 1 : 0);
//#endif
                    int var12;
//#if DEV_W910I_1MB
                    if (var9.k_i_aG == 64) {
//#else
                    if (var9.powerState == 64) {
//#endif
                        var12 = 3;
                    } else {
                        var12 = 0;
                    }

//#if DEV_W910I_1MB
                    if (isItemBoxEffectActive && !var9.u_z_d_v && !var9.k_z_q) {
                        RaceEffects.u_ot_a.um_b_232(var8, var3, var9.spriteScale, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (isItemBoxEffectActive && !var9.u_z_d_f && !var9.isRespawning) {
                        RaceEffects.u_ob_a.um_b_232(var8, var3, var9.spriteScale, 0);
//#elif DEV_W910I_600KB
                    if (isItemBoxEffectActive && !var9.u_z_d_v && !var9.isRespawning) {
                        RaceEffects.u_ot_a.um_b_232(var8, var3, var9.spriteScale, 0);
//#else
                    if (isItemBoxEffectActive && !var9.u_z_d_f && !var9.k_z_q) {
                        RaceEffects.u_ob_a.um_b_232(var8, var3, var9.spriteScale, 0);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (isRingEffectActive && !var9.u_z_d_v && !var9.k_z_q) {
                        RaceEffects.u_ot_c.um_b_232(var8, var3, var9.spriteScale, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (isRingEffectActive && !var9.u_z_d_f && !var9.isRespawning) {
                        RaceEffects.u_ob_c.um_b_232(var8, var3, var9.spriteScale, 0);
//#elif DEV_W910I_600KB
                    if (isRingEffectActive && !var9.u_z_d_v && !var9.isRespawning) {
                        RaceEffects.u_ot_c.um_b_232(var8, var3, var9.spriteScale, 0);
//#else
                    if (isRingEffectActive && !var9.u_z_d_f && !var9.k_z_q) {
                        RaceEffects.u_ob_c.um_b_232(var8, var3, var9.spriteScale, 0);
//#endif
                    }

                    if (isCrashEffectActive) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        RacingGame.u_aot_a[0].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aot_a[1].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aot_a[2].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aot_a[3].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aot_a[4].um_b_232(var8, var3, var9.spriteScale, 0);
//#else
                        RacingGame.u_aob_a_l[0].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aob_a_l[1].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aob_a_l[2].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aob_a_l[3].um_b_232(var8, var3, var9.spriteScale, 0);
                        RacingGame.u_aob_a_l[4].um_b_232(var8, var3, var9.spriteScale, 0);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var9.u_z_r_v && var9.k_i_aG != 32) {
//#elif DEV_W910I_600KB
                    if (var9.u_z_r_v && var9.powerState != 32) {
//#else
                    if (var9.u_z_r && var9.powerState != 32) {
//#endif
                        var9.um_a_80(var8, var3);
                    } else {
                        var9.shadowScreenY = var9.shadowScreenY;
//#if DEV_W910I_1MB
                        int var13 = ((var9.isSpriteScaled() || var9.u_z_d_v) ? 1 : 0);
                        if (var9.u_i_B_v == 16384) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        int var13 = ((var9.isSpriteScaled() || var9.u_z_d_f) ? 1 : 0);
                        if (var9.u_i_A == 16384) {
//#elif DEV_W910I_600KB
                        int var13 = ((var9.isSpriteScaled() || var9.u_z_d_v) ? 1 : 0);
                        if (var9.u_i_A_v == 16384) {
//#else
                        int var13 = ((var9.isSpriteScaled() || var9.u_z_d_f) ? 1 : 0);
                        if (var9.u_i_B == 16384) {
//#endif
                            var13 = 1;
                        }

//#if DEV_W910I_1MB
                        if (!var9.u_z_d_v
                            && var9.k_i_aG != 4
                            && var9.u_i_B_v != 512
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (!var9.u_z_d_f
                            && var9.powerState != 4
                            && var9.u_i_A != 512
//#elif DEV_W910I_600KB
                        if (!var9.u_z_d_v
                            && var9.powerState != 4
                            && var9.u_i_A_v != 512
//#else
                        if (!var9.u_z_d_f
                            && var9.powerState != 4
                            && var9.u_i_B != 512
//#endif
                            && (RacingGame.um_a_65() != 0 || RacingGame.um_a_65() == 0)
                            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
                            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
//#if DEV_W910I_1MB
                            if (!RacingGame.isRaceFinished && !var9.u_z_e_v) {
                                int var14 = var9.km_c_515(var7 << 2);
                                if (var9.k_i_aG == 32) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (!RacingGame.isRaceFinished && !var9.u_z_e) {
                                int var14 = var9.getShadowFrameOffset(var7 << 2);
                                if (var9.powerState == 32) {
//#elif DEV_W910I_600KB
                            if (!RacingGame.isRaceFinished && !var9.u_z_e_v) {
                                int var14 = var9.getShadowFrameOffset(var7 << 2);
                                if (var9.powerState == 32) {
//#else
                            if (!RacingGame.isRaceFinished && !var9.u_z_e) {
                                int var14 = var9.km_c_515(var7 << 2);
                                if (var9.powerState == 32) {
//#endif
                                    var14 = 44;
                                }

//#if DEV_W910I_1MB
                                if (var9.u_i_aK_v > 0 && Math.abs(u_i_D_v) < 3) {
                                    var14 = var9.km_c_515(20);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                if (var9.u_i_aK > 0 && Math.abs(u_i_C) < 3) {
                                    var14 = var9.getShadowFrameOffset(20);
//#elif DEV_W910I_600KB
                                if (var9.u_i_aK_v > 0 && Math.abs(u_i_C_v) < 3) {
                                    var14 = var9.getShadowFrameOffset(20);
//#else
                                if (var9.u_i_aK > 0 && Math.abs(u_i_D) < 3) {
                                    var14 = var9.km_c_515(20);
//#endif
                                }

//#if DEV_W910I_1MB
                                AnimatedSprite var15 = RacingGame.u_aoh_a[74];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                AnimatedSprite var15 = RacingGame.menuSprites[54];
//#elif DEV_W910I_600KB
                                AnimatedSprite var15 = RacingGame.u_aoh_a[54];
//#else
                                AnimatedSprite var15 = RacingGame.menuSprites[74];
//#endif
                                int var16 = var9.shadowScreenY;
                                int var17 = var14;
                                Graphics var18 = GameEngine.graphics;
//#if DEV_W910I_1MB
                                var15.um_a_165(var18, var17, var8, var16, 0, 0, 0);
                            } else if (var9.k_i_aG == 32) {
//#elif DEV_W910I_600KB
                                var15.um_a_165(var18, var17, var8, var16, 0, 0, 0);
                            } else if (var9.powerState == 32) {
//#else
                                var15.um_a_169(var18, var17, var8, var16, 0, 0, 0);
                            } else if (var9.powerState == 32) {
//#endif
                            }
                        }

                        if (((var13) != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            UCls_j.um_a_74(var12);
                            if (var9.u_z_d_v) {
                                var9.u_i_aR_v++;
                                if (var9.u_i_aR_v == 0) {
                                    var9.u_i_aR_v = 1;
//#else
                            UCls_e.um_a_74(var12);
                            if (var9.u_z_d_f) {
                                var9.u_i_aR++;
                                if (var9.u_i_aR == 0) {
                                    var9.u_i_aR = 1;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var9.spriteScale = var9.spriteScale / var9.u_i_aR_v;
//#else
                                var9.spriteScale = var9.spriteScale / var9.u_i_aR;
//#endif
                                var3 += 8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var9.u_i_aR_v == 20) {
//#else
                                if (var9.u_i_aR == 20) {
//#endif
                                    int var19 = var9.segmentIndex;

                                    while (RacingGame.segmentRoadsideImage[(++var19 << 1) + 1] == 6) {
                                    }

                                    var9.segmentIndex = var19;
                                    var9.speed = 0;
                                    var9.targetSpeed = 0;
                                    var9.headingAngle = 0;
//#if DEV_W910I_1MB
                                    var9.lateralPosition = var9.k_i_aQ;
                                    var9.u_z_d_v = false;
                                    var9.um_j_333();
                                    var9.k_z_q = true;
//#elif DEV_K800I_600KB
                                    var9.lateralPosition = var9.respawnValue;
                                    var9.u_z_d_f = false;
                                    var9.um_j_332();
                                    var9.isRespawning = true;
//#elif DEV_W910I_600KB
                                    var9.lateralPosition = var9.respawnValue;
                                    var9.u_z_d_v = false;
                                    var9.um_j_333();
                                    var9.isRespawning = true;
//#elif DEV_K850I_600KB
                                    var9.lateralPosition = var9.respawnValue;
                                    var9.u_z_d_f = false;
                                    var9.um_j_334();
                                    var9.isRespawning = true;
//#else
                                    var9.lateralPosition = var9.k_i_aQ;
                                    var9.u_z_d_f = false;
                                    var9.um_j_332();
                                    var9.k_z_q = true;
//#endif
                                }
                            }

//#if DEV_W910I_1MB
                            if (var9.k_i_aG == 4) {
                                UCls_j.um_a_74(1);
//#elif DEV_W910I_600KB
                            if (var9.powerState == 4) {
                                UCls_j.um_a_74(1);
//#else
                            if (var9.powerState == 4) {
                                UCls_e.um_a_74(1);
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            UCls_j.um_a_91(var9.spriteId, var7, var9.spriteScale, var8, var3, 0);
//#else
                            UCls_e.um_a_91(var9.spriteId, var7, var9.spriteScale, var8, var3, 0);
//#endif
                            int var20;
                            if ((var20 = var9.getSteeringOverlayFrame()) >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var9.spriteId, var20, var9.spriteScale, var8, var3, 0);
//#else
                                UCls_e.um_a_91(var9.spriteId, var20, var9.spriteScale, var8, var3, 0);
//#endif
                            }

                            if (((var11) != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var9.spriteId, var10, var9.spriteScale, var8, var3, 0);
//#else
                                UCls_e.um_a_91(var9.spriteId, var10, var9.spriteScale, var8, var3, 0);
//#endif
                            }

//#if DEV_W910I_1MB
                            UCls_j.um_a_66();
                        } else if (var9.k_i_aG == 4) {
                            UCls_j.um_a_74(1);
                            UCls_j.um_a_91(var9.spriteId, var7, var9.spriteScale, var8, var3, 0);
//#elif DEV_W910I_600KB
                            UCls_j.um_a_66();
                        } else if (var9.powerState == 4) {
                            UCls_j.um_a_74(1);
                            UCls_j.um_a_91(var9.spriteId, var7, var9.spriteScale, var8, var3, 0);
//#else
                            UCls_e.um_a_66();
                        } else if (var9.powerState == 4) {
                            UCls_e.um_a_74(1);
                            UCls_e.um_a_91(var9.spriteId, var7, var9.spriteScale, var8, var3, 0);
//#endif
                            int var21;
                            if ((var21 = var9.getSteeringOverlayFrame()) >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var9.spriteId, var21, var9.spriteScale, var8, var3, 0);
//#else
                                UCls_e.um_a_91(var9.spriteId, var21, var9.spriteScale, var8, var3, 0);
//#endif
                            }

                            if (((var11) != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var9.spriteId, var10, var9.spriteScale, var8, var3, 0);
//#else
                                UCls_e.um_a_91(var9.spriteId, var10, var9.spriteScale, var8, var3, 0);
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            UCls_j.um_a_66();
//#else
                            UCls_e.um_a_66();
//#endif
                        } else {
//#if DEV_W910I_1MB
                            if (var9.k_i_aG == 1 && var9.k_i_aG != 64) {
                                if (u_oh_a_v.um_e_291() != 1) {
                                    u_oh_a_v.um_a_74(1);
//#elif DEV_W910I_600KB
                            if (var9.powerState == 1 && var9.powerState != 64) {
                                if (u_oh_a_v.um_e_291() != 1) {
                                    u_oh_a_v.um_a_74(1);
//#else
                            if (var9.powerState == 1 && var9.powerState != 64) {
                                if (u_oq_a.um_e_291() != 1) {
                                    u_oq_a.um_a_74(1);
//#endif
                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    u_oh_a_v.um_a_74(0);
//#else
                                    u_oq_a.um_a_74(0);
//#endif
                                }
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                u_oh_a_v.um_a_74(var12);
//#else
                                u_oq_a.um_a_74(var12);
//#endif
                            }

                            int var22 = var3;
                            var12 = var8;
                            Graphics var23 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            AnimatedSprite var24 = u_oh_a_v;
                            u_oh_a_v.um_a_165(var23, var7, var8, var3, 0, 0, 0);
//#else
                            AnimatedSprite var24 = u_oq_a;
                            u_oq_a.um_a_169(var23, var7, var8, var3, 0, 0, 0);
//#endif
                            int var25;
                            if ((var25 = var9.getSteeringOverlayFrame()) >= 0) {
                                int var26 = var25;
                                Graphics var27 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                AnimatedSprite var28 = u_oh_a_v;
                                u_oh_a_v.um_a_165(var27, var26, var12, var22, 0, 0, 0);
//#else
                                AnimatedSprite var28 = u_oq_a;
                                u_oq_a.um_a_169(var27, var26, var12, var22, 0, 0, 0);
//#endif
                            }

                            if (((var11) != 0)) {
                                var13 = var10;
                                Graphics var29 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                AnimatedSprite var30 = u_oh_a_v;
                                u_oh_a_v.um_a_165(var29, var13, var12, var22, 0, 0, 0);
//#else
                                AnimatedSprite var30 = u_oq_a;
                                u_oq_a.um_a_169(var29, var13, var12, var22, 0, 0, 0);
//#endif
                            }
                        }
                    }

//#if DEV_W910I_1MB
                    if (var9.k_z_q) {
                        UCls_j.um_a_91(31, RacingGame.u_i_aw / 8 % 3, var9.spriteScale, var9.screenX, var9.screenY - u_oh_a_v.um_g_311(5) / 2, 0);
                    } else if (var9.k_i_aQ > 0) {
                        var9.k_i_aQ -= 16;
                        UCls_j.um_a_91(31, RacingGame.u_i_aw / 8 % 3, var9.spriteScale, var9.screenX, var9.k_i_aQ, 0);
//#elif DEV_K800I_600KB
                    if (var9.isRespawning) {
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.screenY - u_oq_a.um_g_310(5) / 2, 0);
                    } else if (var9.respawnValue > 0) {
                        var9.respawnValue -= 16;
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.respawnValue, 0);
//#elif DEV_W910I_600KB
                    if (var9.isRespawning) {
                        UCls_j.um_a_91(28, RacingGame.u_i_aw / 8 % 3, var9.spriteScale, var9.screenX, var9.screenY - u_oh_a_v.um_g_311(5) / 2, 0);
                    } else if (var9.respawnValue > 0) {
                        var9.respawnValue -= 16;
                        UCls_j.um_a_91(28, RacingGame.u_i_aw / 8 % 3, var9.spriteScale, var9.screenX, var9.respawnValue, 0);
//#elif DEV_K850I_600KB
                    if (var9.isRespawning) {
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.screenY - u_oq_a.um_g_312(5) / 2, 0);
                    } else if (var9.respawnValue > 0) {
                        var9.respawnValue -= 16;
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.respawnValue, 0);
//#else
                    if (var9.k_z_q) {
                        UCls_e.um_a_91(31, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.screenY - u_oq_a.um_g_310(5) / 2, 0);
                    } else if (var9.k_i_aQ > 0) {
                        var9.k_i_aQ -= 16;
                        UCls_e.um_a_91(31, RacingGame.u_i_ax_l / 8 % 3, var9.spriteScale, var9.screenX, var9.k_i_aQ, 0);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var2.k_i_aG == 32 && var2.u_i_aQ_v == 1) {
                        var11 = RacerTuning.u_ai_c_w[var2.characterType];
                        UCls_j.um_a_74(RacerTuning.u_ai_d_w[var2.characterType]);
                        UCls_j.um_a_99(var11, u_i_E_v, var2.spriteScale, var1, var0, 0, false, 111, true);
                        UCls_j.um_a_74(0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var2.powerState == 32 && var2.u_i_aQ == 1) {
                        var11 = RacerTuning.u_ai_c_r[var2.characterType];
                        UCls_e.um_a_74(RacerTuning.u_ai_d_r[var2.characterType]);
                        UCls_e.um_a_99(var11, u_i_D, var2.spriteScale, var1, var0, 0, false, 111, true);
                        UCls_e.um_a_74(0);
//#elif DEV_W910I_600KB
                    if (var2.powerState == 32 && var2.u_i_aQ_v == 1) {
                        var11 = RacerTuning.u_ai_c_w[var2.characterType];
                        UCls_j.um_a_74(RacerTuning.u_ai_d_w[var2.characterType]);
                        UCls_j.um_a_99(var11, u_i_D_v, var2.spriteScale, var1, var0, 0, false, 111, true);
                        UCls_j.um_a_74(0);
//#else
                    if (var2.powerState == 32 && var2.u_i_aQ == 1) {
                        var11 = RacerTuning.u_ai_c_r[var2.characterType];
                        UCls_e.um_a_74(RacerTuning.u_ai_d_r[var2.characterType]);
                        UCls_e.um_a_99(var11, u_i_E, var2.spriteScale, var1, var0, 0, false, 111, true);
                        UCls_e.um_a_74(0);
//#endif
                    }

                    if (!RacingGame.isRaceFinished) {
                        byte var31 = 0;
                        if (var2.heightAboveGround == 0) {
                            var31 = 1;
                        }

                        var2.drawDustAndSkidEffects(var31, 0);
//#if DEV_W910I_1MB
                        if (u_i_aU_v >= 0) {
                            var3 = 5 + u_i_D_v;
                            int var32 = u_i_aU_v == 0 ? 0 : 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (u_i_aU >= 0) {
                            var3 = 5 + u_i_C;
                            int var32 = u_i_aU == 0 ? 0 : 1;
//#elif DEV_W910I_600KB
                        if (u_i_aU_v >= 0) {
                            var3 = 5 + u_i_C_v;
                            int var32 = u_i_aU_v == 0 ? 0 : 1;
//#else
                        if (u_i_aU >= 0) {
                            var3 = 5 + u_i_D;
                            int var32 = u_i_aU == 0 ? 0 : 1;
//#endif
                            if (var2.isSpriteScaled()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var33 = u_oh_a_v.um_b_226(var3, var32);
                                var32 = u_oh_a_v.um_c_259(var3, var32);
//#else
                                int var33 = u_oq_a.um_b_226(var3, var32);
                                var32 = u_oq_a.um_c_259(var3, var32);
//#endif
                                var1 += GameEngine.fixedToInt(var33 * var2.spriteScale);
                                var0 += GameEngine.fixedToInt(var32 * var2.spriteScale);
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var1 += u_oh_a_v.um_b_226(var3, var32);
                                var0 += u_oh_a_v.um_c_259(var3, var32);
//#else
                                var1 += u_oq_a.um_b_226(var3, var32);
                                var0 += u_oq_a.um_c_259(var3, var32);
//#endif
                            }
                        }

                        var8 = var0;
                        int var34 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_i_aU_v >= 0 && u_i_aX_v < 999) {
                            drawTimedAnimationFrame(u_oh_b, u_i_aU_v, var34, var8, u_i_aV_v, u_i_aW_v);
//#else
                        if (u_i_aU >= 0 && u_i_aX < 999) {
                            drawTimedAnimationFrame(u_oq_b, u_i_aU, var34, var8, u_i_aV, u_i_aW);
//#endif
                        }

                        var8 = RacingGame.playerRacer.screenY + 30;
                        int var35 = RacingGame.playerRacer.screenX;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_i_aU_v >= 0 && u_i_aX_v >= 999) {
                            drawTimedAnimationFrame(u_oh_c, u_i_aU_v, var35, var8, u_i_aV_v, u_i_aW_v);
//#else
                        if (u_i_aU >= 0 && u_i_aX >= 999) {
                            drawTimedAnimationFrame(u_oq_c, u_i_aU, var35, var8, u_i_aV, u_i_aW);
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var2.um_i_326();
//#elif DEV_K850I_600KB
                        var2.um_i_327();
//#else
                        var2.um_i_325();
//#endif
                    }

//#if DEV_W910I_1MB
                    if (!RacingGame.isRaceFinished && this.u_i_N_v != -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (!RacingGame.isRaceFinished && this.u_i_M != -1) {
//#elif DEV_W910I_600KB
                    if (!RacingGame.isRaceFinished && this.u_i_M_v != -1) {
//#else
                    if (!RacingGame.isRaceFinished && this.u_i_N != -1) {
//#endif
                        var2 = this;
                        byte var36 = 19;
//#if DEV_W910I_1MB
                        byte var37 = 33;
                        switch (var2.u_i_N_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        byte var37 = 30;
                        switch (var2.u_i_M) {
//#elif DEV_W910I_600KB
                        byte var37 = 30;
                        switch (var2.u_i_M_v) {
//#else
                        byte var37 = 33;
                        switch (var2.u_i_N) {
//#endif
                            case 2:
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var37 = 25;
//#else
                                var37 = 28;
//#endif
                                var36 = 21;
                                break;
                            case 3:
                                var36 = 19;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var37 = 30;
//#else
                                var37 = 33;
//#endif
                            case 4:
                            default:
                                break;
                            case 5:
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                var37 = 25;
//#else
                                var37 = 28;
//#endif
                                var36 = 21;
                        }

//#if DEV_W910I_1MB
                        for (int var38 = 0; var38 < var2.u_i_O_v; var38++) {
                            var3 = u_i_D_v * -8;
                            if (var2.u_i_N_v == 4) {
                                RaceEffects.u_om_c
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        for (int var38 = 0; var38 < var2.u_i_N; var38++) {
                            var3 = u_i_C * -8;
                            if (var2.u_i_M == 4) {
                                RaceEffects.u_od_c
//#elif DEV_W910I_600KB
                        for (int var38 = 0; var38 < var2.u_i_N_v; var38++) {
                            var3 = u_i_C_v * -8;
                            if (var2.u_i_M_v == 4) {
                                RaceEffects.u_om_c
//#else
                        for (int var38 = 0; var38 < var2.u_i_O; var38++) {
                            var3 = u_i_D * -8;
                            if (var2.u_i_N == 4) {
                                RaceEffects.u_od_c
//#endif
                                    .um_b_232(
                                        var2.screenX + GameEngine.fixedToInt(var3 * var2.spriteScale),
                                        var2.screenY + GameEngine.fixedToInt(((var38 + 1 << 3) + 25) * var2.spriteScale),
                                        var2.spriteScale,
                                        0
                                    );
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_u.um_a_98(
//#else
                                UCls_j.um_a_98(
//#endif
                                    var37,
                                    var36,
                                    var2.spriteScale,
                                    var2.screenX + GameEngine.fixedToInt(var3 * var2.spriteScale),
                                    var2.screenY + GameEngine.fixedToInt(((var38 + 1 << 3) + 25) * var2.spriteScale),
                                    0,
                                    false
                                );
                            }
                        }

                        return;
                    }
                }
                break;
            case 1:
//#if DEV_W910I_1MB
                if (this.racerId == RacingGame.playerRacer.u_i_L_v && RacingGame.playerRacer.u_z_e_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (this.racerId == RacingGame.playerRacer.u_i_K && RacingGame.playerRacer.u_z_e) {
//#elif DEV_W910I_600KB
                if (this.racerId == RacingGame.playerRacer.u_i_K_v && RacingGame.playerRacer.u_z_e_v) {
//#else
                if (this.racerId == RacingGame.playerRacer.u_i_L && RacingGame.playerRacer.u_z_e) {
//#endif
                    this.screenX = RacingGame.screenCenterX;
                }

                label735: {
                    int var39 = this.spriteScale;
                    int var40 = this.screenY;
                    int var41 = this.screenX;
                    RaceEntity var42 = this;
//#if DEV_W910I_1MB
                    if (this.u_z_r_v && var42.k_i_aG != 32) {
//#elif DEV_W910I_600KB
                    if (this.u_z_r_v && var42.powerState != 32) {
//#else
                    if (this.u_z_r && var42.powerState != 32) {
//#endif
                        var42.um_a_80(var41, var40);
                    } else {
                        boolean var43 = true;
                        int var44 = 0;
                        if (RacingGame.segmentCurve[var42.segmentIndex] != 0) {
                            var43 = false;
                            if ((var44 = RacingGame.getCurveRunSum(var42.segmentIndex)) < 0) {
                                var44 = -var44;
                            }

                            if (var44 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                                var43 = true;
                            }

                            var44 = RacingGame.getCurveRunSum(var42.segmentIndex);
                        }

                        int var45;
                        int var46;
                        label644: {
                            int var47;
                            label737: {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                if (!var43 && !var42.u_z_k) {
//#elif DEV_W910I_600KB
                                if (!var43 && !var42.u_z_k_v) {
//#else
                                if (!var43 && !var42.isInJump) {
//#endif
                                    int var48 = var42.visibleSlot;
                                    if (var42.visibleSlot < 0) {
                                        break label735;
                                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    int var49 = RacingGame.u_ai_o[var48] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
//#else
                                    int var49 = RacingGame.u_ai_q[var48] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
//#endif
                                    int var50 = var42.lateralPosition - RacingGame.playerRacer.lateralPosition;
                                    if (Math.abs(var49) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                                        if (Math.abs(var50) >= 50 + var48 * 10) {
                                            var45 = 2;
                                            var46 = ((var44 < 0) ? 1 : 0);
                                            break label644;
                                        }

                                        var45 = 5;
                                    } else {
                                        var45 = 2;
                                        if (var44 < 0) {
                                            var47 = ((true) ? 1 : 0);
                                            break label737;
                                        }
                                    }
                                } else {
                                    var45 = 5;
                                }

                                var47 = ((false) ? 1 : 0);
                            }

                            var46 = var47;
                        }

                        var42.shadowScreenY = var42.shadowScreenY;
                        if (RacingGame.playerRacer.isSlipstreaming && var42.racePosition == RacingGame.playerRacer.racePosition - 1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_ot_a_v.um_b_232(var41, var40, var39, 0);
//#else
                            u_ob_a_f.um_b_232(var41, var40, var39, 0);
//#endif
                        }

//#if DEV_W910I_1MB
                        if (var42.u_i_B_v == 512) {
                            var42.u_i_aP_v++;
                            if (var42.u_i_aP_v > 3) {
                                var42.u_i_aP_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var42.u_i_A == 512) {
                            var42.u_i_aP++;
                            if (var42.u_i_aP > 3) {
                                var42.u_i_aP = 0;
//#elif DEV_W910I_600KB
                        if (var42.u_i_A_v == 512) {
                            var42.u_i_aP_v++;
                            if (var42.u_i_aP_v > 3) {
                                var42.u_i_aP_v = 0;
//#else
                        if (var42.u_i_B == 512) {
                            var42.u_i_aP++;
                            if (var42.u_i_aP > 3) {
                                var42.u_i_aP = 0;
//#endif
                            }
//#if DEV_W910I_1MB
                        } else if ((var42.u_i_B_v == 16384 || var42.u_i_B_v == 1024 || var42.u_i_B_v == 2048 || var42.u_i_B_v == 4096) && var42.u_z_c_v) {
                            var42.u_i_aP_v++;
                            if (var42.u_i_aP_v > 5) {
                                var42.u_i_aP_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        } else if ((var42.u_i_A == 16384 || var42.u_i_A == 1024 || var42.u_i_A == 2048 || var42.u_i_A == 4096) && var42.u_z_c_f) {
                            var42.u_i_aP++;
                            if (var42.u_i_aP > 5) {
                                var42.u_i_aP = 0;
//#elif DEV_W910I_600KB
                        } else if ((var42.u_i_A_v == 16384 || var42.u_i_A_v == 1024 || var42.u_i_A_v == 2048 || var42.u_i_A_v == 4096) && var42.u_z_c_v) {
                            var42.u_i_aP_v++;
                            if (var42.u_i_aP_v > 5) {
                                var42.u_i_aP_v = 0;
//#else
                        } else if ((var42.u_i_B == 16384 || var42.u_i_B == 1024 || var42.u_i_B == 2048 || var42.u_i_B == 4096) && var42.u_z_c_f) {
                            var42.u_i_aP++;
                            if (var42.u_i_aP > 5) {
                                var42.u_i_aP = 0;
//#endif
                            }
//#if DEV_W910I_1MB
                        } else if (var42.k_i_aG == 32) {
                            var42.u_i_aP_v++;
                        } else if (var42.k_i_aG != 1) {
                            var42.u_i_aP_v = 0;
//#elif DEV_W910I_600KB
                        } else if (var42.powerState == 32) {
                            var42.u_i_aP_v++;
                        } else if (var42.powerState != 1) {
                            var42.u_i_aP_v = 0;
//#else
                        } else if (var42.powerState == 32) {
                            var42.u_i_aP++;
                        } else if (var42.powerState != 1) {
                            var42.u_i_aP = 0;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        UCls_j.um_a_74(0);
                        if (var42.u_z_d_v) {
                            if (var42.u_i_aR_v == 0) {
                                var42.u_i_aR_v = 1;
//#else
                        UCls_e.um_a_74(0);
                        if (var42.u_z_d_f) {
                            if (var42.u_i_aR == 0) {
                                var42.u_i_aR = 1;
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var39 /= var42.u_i_aR_v;
//#else
                            var39 /= var42.u_i_aR;
//#endif
                            var40 += 8;
                        }

//#if DEV_W910I_1MB
                        if (var42.u_i_B_v != 16384 && var42.u_i_B_v != 1024 && var42.u_i_B_v != 512 && var42.u_i_B_v != 2048 && var42.u_i_B_v != 4096) {
                            if (var42.k_i_aG == 32) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var42.u_i_A != 16384 && var42.u_i_A != 1024 && var42.u_i_A != 512 && var42.u_i_A != 2048 && var42.u_i_A != 4096) {
                            if (var42.powerState == 32) {
//#elif DEV_W910I_600KB
                        if (var42.u_i_A_v != 16384 && var42.u_i_A_v != 1024 && var42.u_i_A_v != 512 && var42.u_i_A_v != 2048 && var42.u_i_A_v != 4096) {
                            if (var42.powerState == 32) {
//#else
                        if (var42.u_i_B != 16384 && var42.u_i_B != 1024 && var42.u_i_B != 512 && var42.u_i_B != 2048 && var42.u_i_B != 4096) {
                            if (var42.powerState == 32) {
//#endif
                                int var51 = var42.allStarAnimFrameCount;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var52 = RacerTuning.u_ai_c_w[var42.characterType];
                                UCls_j.um_a_74(RacerTuning.u_ai_d_w[var42.characterType]);
//#else
                                int var52 = RacerTuning.u_ai_c_r[var42.characterType];
                                UCls_e.um_a_74(RacerTuning.u_ai_d_r[var42.characterType]);
//#endif
                                byte var53 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var42.u_i_aQ_v == 0) {
//#else
                                if (var42.u_i_aQ == 0) {
//#endif
                                    var53 = 3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    if (var42.u_i_aP_v >= var51) {
                                        var42.u_i_aQ_v++;
//#else
                                    if (var42.u_i_aP >= var51) {
                                        var42.u_i_aQ++;
//#endif
                                    }
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var42.u_i_aQ_v == 1) {
                                    var42.u_i_aP_v = var42.u_i_aP_v % var42.allStarLoopFrames;
//#else
                                if (var42.u_i_aQ == 1) {
                                    var42.u_i_aP = var42.u_i_aP % var42.allStarLoopFrames;
//#endif
                                    var53 = 4;
//#if DEV_W910I_1MB
                                    if (var42.k_i_aH < 2457) {
                                        var42.u_i_aQ_v++;
//#elif DEV_W910I_600KB
                                    if (var42.powerStateTimer < 2457) {
                                        var42.u_i_aQ_v++;
//#else
                                    if (var42.powerStateTimer < 2457) {
                                        var42.u_i_aQ++;
//#endif
                                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    UCls_j.um_a_99(var52, var42.u_i_aP_v, var39, var41, var40, 0, false, 111, true);
                                    var42.u_i_aP_v &= 1;
//#else
                                    UCls_e.um_a_99(var52, var42.u_i_aP, var39, var41, var40, 0, false, 111, true);
                                    var42.u_i_aP &= 1;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var42.u_i_aQ_v == 2) {
//#else
                                if (var42.u_i_aQ == 2) {
//#endif
                                    var53 = 3;
//#if DEV_W910I_1MB
                                    if (var42.u_i_aP_v >= var51) {
                                        var42.k_i_aH = 0;
                                        var42.k_i_aG = 0;
                                        var42.u_i_aQ_v = 0;
//#elif DEV_W910I_600KB
                                    if (var42.u_i_aP_v >= var51) {
                                        var42.powerStateTimer = 0;
                                        var42.powerState = 0;
                                        var42.u_i_aQ_v = 0;
//#else
                                    if (var42.u_i_aP >= var51) {
                                        var42.powerStateTimer = 0;
                                        var42.powerState = 0;
                                        var42.u_i_aQ = 0;
//#endif
                                    }
                                }

//#if DEV_W910I_1MB
                                var45 = u_oh_a_v.um_d_280(var53, var42.u_i_aP_v);
                                if (var42.k_i_aG == 4) {
                                    UCls_j.um_a_74(1);
                                    UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                    UCls_j.um_a_74(0);
//#elif DEV_W910I_600KB
                                var45 = u_oh_a_v.um_d_280(var53, var42.u_i_aP_v);
                                if (var42.powerState == 4) {
                                    UCls_j.um_a_74(1);
                                    UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                    UCls_j.um_a_74(0);
//#else
                                var45 = u_oq_a.um_d_280(var53, var42.u_i_aP);
                                if (var42.powerState == 4) {
                                    UCls_e.um_a_74(1);
                                    UCls_e.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                    UCls_e.um_a_74(0);
//#endif
                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
//#else
                                    UCls_e.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
//#endif
                                }

//#if DEV_W910I_1MB
                                UCls_j.um_a_74(0);
                            } else if (var42.k_i_aG == 4) {
                                UCls_j.um_a_74(1);
                                UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                UCls_j.um_a_74(0);
//#elif DEV_W910I_600KB
                                UCls_j.um_a_74(0);
                            } else if (var42.powerState == 4) {
                                UCls_j.um_a_74(1);
                                UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                UCls_j.um_a_74(0);
//#else
                                UCls_e.um_a_74(0);
                            } else if (var42.powerState == 4) {
                                UCls_e.um_a_74(1);
                                UCls_e.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
                                UCls_e.um_a_74(0);
//#endif
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
//#else
                                UCls_e.um_a_91(var42.spriteId, var45, var39, var41, var40, var46);
//#endif
                            }
                        } else {
                            byte var54;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if ((var42.u_i_aP_v & 1) == 0) {
//#else
                            if ((var42.u_i_aP & 1) == 0) {
//#endif
                                var54 = 2;
                            } else {
                                var54 = 5;
                            }

//#if DEV_W910I_1MB
                            if (var42.u_i_B_v == 512 || var42.u_i_B_v == 4096) {
                                UCls_j.um_a_99(var42.spriteId, var54, var39, var41, var40, var46, false, -1, true);
                            } else if (var42.k_i_aG == 4) {
                                UCls_j.um_a_74(1);
                                UCls_j.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
                                UCls_j.um_a_74(0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (var42.u_i_A == 512 || var42.u_i_A == 4096) {
                                UCls_e.um_a_99(var42.spriteId, var54, var39, var41, var40, var46, false, -1, true);
                            } else if (var42.powerState == 4) {
                                UCls_e.um_a_74(1);
                                UCls_e.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
                                UCls_e.um_a_74(0);
//#elif DEV_W910I_600KB
                            if (var42.u_i_A_v == 512 || var42.u_i_A_v == 4096) {
                                UCls_j.um_a_99(var42.spriteId, var54, var39, var41, var40, var46, false, -1, true);
                            } else if (var42.powerState == 4) {
                                UCls_j.um_a_74(1);
                                UCls_j.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
                                UCls_j.um_a_74(0);
//#else
                            if (var42.u_i_B == 512 || var42.u_i_B == 4096) {
                                UCls_e.um_a_99(var42.spriteId, var54, var39, var41, var40, var46, false, -1, true);
                            } else if (var42.powerState == 4) {
                                UCls_e.um_a_74(1);
                                UCls_e.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
                                UCls_e.um_a_74(0);
//#endif
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                UCls_j.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
//#else
                                UCls_e.um_a_91(var42.spriteId, var54, var39, var41, var40, var46);
//#endif
                            }
                        }

//#if DEV_W910I_1MB
                        if (RacingGame.k_i_c == 42 && (RacingGame.u_i_aw & 2) == 0) {
                            UCls_j.um_a_91(var42.spriteId, var45 + 11, var39, var41, var40, var46);
//#elif DEV_W910I_600KB
                        if (RacingGame.gameState == 42 && (RacingGame.u_i_aw & 2) == 0) {
                            UCls_j.um_a_91(var42.spriteId, var45 + 11, var39, var41, var40, var46);
//#else
                        if (RacingGame.gameState == 42 && (RacingGame.u_i_ax_l & 2) == 0) {
                            UCls_e.um_a_91(var42.spriteId, var45 + 11, var39, var41, var40, var46);
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        UCls_j.um_a_66();
//#else
                        UCls_e.um_a_66();
//#endif
                        int var55 = var39;
                        int var56 = var45;
                        int var57 = var40;
                        int var58 = var41;
                        RaceEntity var59 = var42;
                        if (!RacingGame.isRaceFinished && var59.racePosition <= RacingGame.playerRacer.racePosition) {
                            var44 = var59.racePosition;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var45 = RacingGame.u_oh_a.um_f_303(var44 + 0);
                            int var60 = RacingGame.u_oh_a.um_g_311(0);
                            int var61 = UCls_j.um_a_85(var59.spriteId, var56, 1, var55);
//#elif DEV_K850I_600KB
                            var45 = RacingGame.u_oq_a_l.um_f_303(var44 + 0);
                            int var60 = RacingGame.u_oq_a_l.um_g_312(0);
                            int var61 = UCls_e.um_a_85(var59.spriteId, var56, 1, var55);
//#else
                            var45 = RacingGame.u_oq_a_l.um_f_302(var44 + 0);
                            int var60 = RacingGame.u_oq_a_l.um_g_310(0);
                            int var61 = UCls_e.um_a_85(var59.spriteId, var56, 1, var55);
//#endif
                            var61 = var57 - var61 - var60;
                            var46 = var58 - (var45 >> 1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            RacingGame.drawSpriteFrameAndMeasure(RacingGame.u_oh_a, 0, var44, var46, var61);
//#else
                            RacingGame.drawSpriteFrameAndMeasure(RacingGame.u_oq_a_l, 0, var44, var46, var61);
//#endif
                        }
                    }

//#if DEV_W910I_1MB
                    var42.um_i_326();
                    if (var42.k_z_q) {
                        UCls_j.um_a_91(31, RacingGame.u_i_aw / 8 % 3, var39, var41, var40 - 10, 0);
                    } else if (var42.k_i_aQ > 0) {
                        var42.k_i_aQ -= 16;
                        UCls_j.um_a_91(31, RacingGame.u_i_aw / 8 % 3, var39, var41, var42.k_i_aQ, 0);
//#elif DEV_K800I_600KB
                    var42.um_i_325();
                    if (var42.isRespawning) {
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var40 - 10, 0);
                    } else if (var42.respawnValue > 0) {
                        var42.respawnValue -= 16;
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var42.respawnValue, 0);
//#elif DEV_W910I_600KB
                    var42.um_i_326();
                    if (var42.isRespawning) {
                        UCls_j.um_a_91(28, RacingGame.u_i_aw / 8 % 3, var39, var41, var40 - 10, 0);
                    } else if (var42.respawnValue > 0) {
                        var42.respawnValue -= 16;
                        UCls_j.um_a_91(28, RacingGame.u_i_aw / 8 % 3, var39, var41, var42.respawnValue, 0);
//#elif DEV_K850I_600KB
                    var42.um_i_327();
                    if (var42.isRespawning) {
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var40 - 10, 0);
                    } else if (var42.respawnValue > 0) {
                        var42.respawnValue -= 16;
                        UCls_e.um_a_91(28, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var42.respawnValue, 0);
//#else
                    var42.um_i_325();
                    if (var42.k_z_q) {
                        UCls_e.um_a_91(31, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var40 - 10, 0);
                    } else if (var42.k_i_aQ > 0) {
                        var42.k_i_aQ -= 16;
                        UCls_e.um_a_91(31, RacingGame.u_i_ax_l / 8 % 3, var39, var41, var42.k_i_aQ, 0);
//#endif
                    }
                }

//#if DEV_W910I_1MB
                if (!RacingGame.isRaceFinished && this.u_i_N_v != -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (!RacingGame.isRaceFinished && this.u_i_M != -1) {
//#elif DEV_W910I_600KB
                if (!RacingGame.isRaceFinished && this.u_i_M_v != -1) {
//#else
                if (!RacingGame.isRaceFinished && this.u_i_N != -1) {
//#endif
                    RaceEntity var62 = this;
                    byte var63 = 19;
//#if DEV_W910I_1MB
                    byte var64 = 33;
                    switch (var62.u_i_N_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    byte var64 = 30;
                    switch (var62.u_i_M) {
//#elif DEV_W910I_600KB
                    byte var64 = 30;
                    switch (var62.u_i_M_v) {
//#else
                    byte var64 = 33;
                    switch (var62.u_i_N) {
//#endif
                        case 2:
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var64 = 25;
//#else
                            var64 = 28;
//#endif
                            var63 = 21;
                            break;
                        case 3:
                            var63 = 19;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var64 = 30;
//#else
                            var64 = 33;
//#endif
                        case 4:
                        default:
                            break;
                        case 5:
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var64 = 25;
//#else
                            var64 = 28;
//#endif
                            var63 = 21;
                    }

                    int var65 = -10;
                    int var66;
                    if (Math.abs(var66 = RacingGame.getCurveRunSum(var62.segmentIndex)) > 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                        var65 = -10 + (var66 > 0 ? 8 : -8);
                    }

//#if DEV_W910I_1MB
                    if (var62.u_i_N_v != 4) {
                        UCls_u.um_a_98(
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var62.u_i_M != 4) {
                        UCls_j.um_a_98(
//#elif DEV_W910I_600KB
                    if (var62.u_i_M_v != 4) {
                        UCls_u.um_a_98(
//#else
                    if (var62.u_i_N != 4) {
                        UCls_j.um_a_98(
//#endif
                            var64,
                            var63,
                            var62.spriteScale,
                            var62.screenX + GameEngine.fixedToInt(var65 * var62.spriteScale),
                            var62.screenY + GameEngine.fixedToInt(23 * var62.spriteScale),
                            0,
                            false
                        );
                        return;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    RaceEffects.u_om_c
//#else
                    RaceEffects.u_od_c
//#endif
                        .um_b_232(
                            var62.screenX + GameEngine.fixedToInt(var65 * var62.spriteScale),
                            var62.screenY + GameEngine.fixedToInt(23 * var62.spriteScale),
                            var62.spriteScale,
                            0
                        );
                }
                break;
            case 2:
//#if DEV_W910I_1MB
                if (this.k_i_aJ == 0) {
//#else
                if (this.projectileDirection == 0) {
//#endif
                    int var67 = this.spriteScale;
                    int var68 = this.screenY;
                    int var69 = this.screenX;
                    RaceEntity var70 = this;
                    int var71 = 1;
                    byte var72 = 0;
//#if DEV_W910I_1MB
                    if (var70.k_i_aJ == 1) {
//#else
                    if (var70.projectileDirection == 1) {
//#endif
                        var71 = 3;
                        var72 = 2;
                    }

                    int var73 = 1;
                    int var74 = 0;
                    if (RacingGame.segmentCurve[var70.segmentIndex] != 0) {
                        var73 = 0;
                        if ((var74 = RacingGame.getCurveRunSum(var70.segmentIndex)) < 0) {
                            var74 = -var74;
                        }

                        if (var74 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                            var73 = 1;
                        }

                        var74 = RacingGame.getCurveRunSum(var70.segmentIndex);
                    }

                    label668: {
                        boolean var75;
                        label739: {
//#if DEV_W910I_1MB
                            if ((var73 == 0) && var70.u_i_M_v != 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if ((var73 == 0) && var70.u_i_L != 0) {
//#elif DEV_W910I_600KB
                            if ((var73 == 0) && var70.u_i_L_v != 0) {
//#else
                            if ((var73 == 0) && var70.u_i_M != 0) {
//#endif
                                var73 = var70.visibleSlot;
                                if (var70.visibleSlot < 0) {
                                    return;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var76 = RacingGame.u_ai_o[var73] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
//#else
                                int var76 = RacingGame.u_ai_q[var73] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
//#endif
                                int var77 = var70.lateralPosition - RacingGame.playerRacer.lateralPosition;
                                if (Math.abs(var76) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                                    if (Math.abs(var77) >= 50 + var73 * 10) {
                                        var71 = var72;
                                        var78 = var74 < 0;
                                        break label668;
                                    }

                                    var71 = var71;
                                } else {
                                    var71 = var72;
                                    if (var74 < 0) {
                                        var75 = true;
                                        break label739;
                                    }
                                }
                            } else {
                                var71 = var71;
                            }

                            var75 = false;
                        }

                        var78 = var75;
                    }

//#if DEV_W910I_1MB
                    if (var70.u_i_M_v == 6) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var70.u_i_L == 6) {
//#elif DEV_W910I_600KB
                    if (var70.u_i_L_v == 6) {
//#else
                    if (var70.u_i_M == 6) {
//#endif
                        var71 = GameEngine.k_i_fg % 3;
                        var78 = false;
                    }

                    var70.shadowScreenY = var70.shadowScreenY;
//#if DEV_W910I_1MB
                    if (var70.u_i_M_v != 0) {
                        UCls_j.um_a_91(74, 44, var67, var69, var70.shadowScreenY, var78 ? 1 : 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var70.u_i_L != 0) {
                        UCls_e.um_a_91(54, 44, var67, var69, var70.shadowScreenY, var78 ? 1 : 0);
//#elif DEV_W910I_600KB
                    if (var70.u_i_L_v != 0) {
                        UCls_j.um_a_91(54, 44, var67, var69, var70.shadowScreenY, var78 ? 1 : 0);
//#else
                    if (var70.u_i_M != 0) {
                        UCls_e.um_a_91(74, 44, var67, var69, var70.shadowScreenY, var78 ? 1 : 0);
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    UCls_j.um_a_74(0);
                    UCls_j.um_a_91(var70.spriteId, var71, var67, var69, var68, var78 ? 1 : 0);
                    UCls_j.um_a_66();
//#else
                    UCls_e.um_a_74(0);
                    UCls_e.um_a_91(var70.spriteId, var71, var67, var69, var68, var78 ? 1 : 0);
                    UCls_e.um_a_66();
//#endif
                }
        }
    }

    private int um_b_221(int var0) {
//#if DEV_W910I_1MB
        if ((RacingGame.playerRacer.k_i_aG == 32 || RacingGame.playerRacer.k_i_aG == 2048) && this != RacingGame.playerRacer) {
//#else
        if ((RacingGame.playerRacer.powerState == 32 || RacingGame.playerRacer.powerState == 2048) && this != RacingGame.playerRacer) {
//#endif
            var0 = 0;
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 32) {
//#else
        if (this.powerState == 32) {
//#endif
            this.speed = this.getTopSpeed() * 130 / 100;
            this.targetSpeed = this.speed;
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 2048) {
//#else
        if (this.powerState == 2048) {
//#endif
            this.speed = this.getTopSpeed() * 115 / 100;
            this.targetSpeed = this.speed;
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 64) {
//#else
        if (this.powerState == 64) {
//#endif
            var0 >>= 1;
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 256) {
//#else
        if (this.powerState == 256) {
//#endif
            var0 >>= 1;
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 1) {
            this.u_i_aP_v++;
            if (this.u_i_aP_v > 1) {
                this.u_i_aP_v = 0;
//#elif DEV_W910I_600KB
        if (this.powerState == 1) {
            this.u_i_aP_v++;
            if (this.u_i_aP_v > 1) {
                this.u_i_aP_v = 0;
//#else
        if (this.powerState == 1) {
            this.u_i_aP++;
            if (this.u_i_aP > 1) {
                this.u_i_aP = 0;
//#endif
            }
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 1024) {
//#else
        if (this.powerState == 1024) {
//#endif
            RaceEntity var1 = this;
//#if DEV_W910I_1MB
            AlphaSpriteAnimator var2 = this.u_ot_d;
            if (this.u_ot_d.isAssigned) {
                if (var1.u_i_M_v == -1) {
                    if (var1.u_ot_d.animationId == 2) {
                        var1.u_i_M_v = 5;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            AlphaSpriteAnimator var2 = this.u_ob_d;
            if (this.u_ob_d.isAssigned) {
                if (var1.u_i_L == -1) {
                    if (var1.u_ob_d.animationId == 2) {
                        var1.u_i_L = 5;
//#elif DEV_W910I_600KB
            AlphaSpriteAnimator var2 = this.u_ot_d;
            if (this.u_ot_d.isAssigned) {
                if (var1.u_i_L_v == -1) {
                    if (var1.u_ot_d.animationId == 2) {
                        var1.u_i_L_v = 5;
//#else
            AlphaSpriteAnimator var2 = this.u_ob_d;
            if (this.u_ob_d.isAssigned) {
                if (var1.u_i_M == -1) {
                    if (var1.u_ob_d.animationId == 2) {
                        var1.u_i_M = 5;
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var1.u_i_M_v != -1) {
                        var1.u_i_S_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][0];
                        if (var1.u_i_S_v > 1) {
                            var1.k_i_aI = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var1.u_i_L != -1) {
                        var1.isShieldFlashing = true;
                        var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][0];
                        if (var1.itemUsesLeft > 1) {
                            var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][2];
//#elif DEV_W910I_600KB
                    if (var1.u_i_L_v != -1) {
                        var1.isShieldFlashing = true;
                        var1.u_i_R_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][0];
                        if (var1.u_i_R_v > 1) {
                            var1.itemUseDelay = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][2];
//#else
                    if (var1.u_i_M != -1) {
                        var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][0];
                        if (var1.itemUsesLeft > 1) {
                            var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][2];
//#endif
                        }
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1.u_ot_d.um_c_252();
//#else
                var1.u_ob_d.um_c_252();
//#endif
            }

            for (int var3 = 0; var3 < RacingGame.itemProjectiles.length; var3++) {
                if (RacingGame.itemProjectiles[var3].isActive) {
//#if DEV_W910I_1MB
                    if (RacingGame.itemProjectiles[var3].u_i_M_v == 3
                        && RacingGame.itemProjectiles[var3].k_i_aK == var1.racerId
                        && RacingGame.itemProjectiles[var3].k_i_aJ == 0) {
                        if (var1.u_i_M_v == -1) {
                            var1.u_i_M_v = 3;
                            var1.u_i_S_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][0];
                            if (var1.u_i_S_v > 1) {
                                var1.k_i_aI = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (RacingGame.itemProjectiles[var3].u_i_L == 3
                        && RacingGame.itemProjectiles[var3].projectileTargetId == var1.racerId
                        && RacingGame.itemProjectiles[var3].projectileDirection == 0) {
                        if (var1.u_i_L == -1) {
                            var1.isShieldFlashing = true;
                            var1.u_i_L = 3;
                            var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][2];
//#elif DEV_W910I_600KB
                    if (RacingGame.itemProjectiles[var3].u_i_L_v == 3
                        && RacingGame.itemProjectiles[var3].projectileTargetId == var1.racerId
                        && RacingGame.itemProjectiles[var3].projectileDirection == 0) {
                        if (var1.u_i_L_v == -1) {
                            var1.isShieldFlashing = true;
                            var1.u_i_L_v = 3;
                            var1.u_i_R_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][0];
                            if (var1.u_i_R_v > 1) {
                                var1.itemUseDelay = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][2];
//#else
                    if (RacingGame.itemProjectiles[var3].u_i_M == 3
                        && RacingGame.itemProjectiles[var3].projectileTargetId == var1.racerId
                        && RacingGame.itemProjectiles[var3].projectileDirection == 0) {
                        if (var1.u_i_M == -1) {
                            var1.u_i_M = 3;
                            var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][2];
//#endif
                            }
                        }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.itemProjectiles[var3].deactivate();
//#else
                        RacingGame.itemProjectiles[var3].km_d_546();
//#endif
                        break;
                    }

//#if DEV_W910I_1MB
                    if (RacingGame.itemProjectiles[var3].u_i_M_v == 0) {
                        if (var1.u_i_M_v == -1) {
                            var1.u_i_M_v = 0;
                            var1.u_i_S_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][0];
                            if (var1.u_i_S_v > 1) {
                                var1.k_i_aI = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (RacingGame.itemProjectiles[var3].u_i_L == 0) {
                        if (var1.u_i_L == -1) {
                            var1.isShieldFlashing = true;
                            var1.u_i_L = 0;
                            var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_L][2];
//#elif DEV_W910I_600KB
                    if (RacingGame.itemProjectiles[var3].u_i_L_v == 0) {
                        if (var1.u_i_L_v == -1) {
                            var1.isShieldFlashing = true;
                            var1.u_i_L_v = 0;
                            var1.u_i_R_v = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][0];
                            if (var1.u_i_R_v > 1) {
                                var1.itemUseDelay = UIfc_o.u_aaai_a_o[var1.characterType][var1.u_i_L_v][2];
//#else
                    if (RacingGame.itemProjectiles[var3].u_i_M == 0) {
                        if (var1.u_i_M == -1) {
                            var1.u_i_M = 0;
                            var1.itemUsesLeft = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = UIfc_p.u_aaai_a_p[var1.characterType][var1.u_i_M][2];
//#endif
                            }
                        }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.itemProjectiles[var3].deactivate();
//#else
                        RacingGame.itemProjectiles[var3].km_d_546();
//#endif
                        break;
                    }
//#if DEV_K800I_600KB || DEV_K850I_600KB
                }
            }

            var1 = this;
            this.shieldBubbleRadius -= 20;
            if (var1.shieldBubbleRingCount < 10) {
                var1.shieldBubbleRingCount++;
            }

            if (var1.shieldBubbleRadius < 20) {
                if (var1.shieldBubbleCycle < 2) {
                    var1.shieldBubbleRadius = 200;
                    var1.shieldBubbleRingCount = 1;
                    var1.shieldBubbleCycle++;
                } else {
                    var1.powerState = 0;
//#else
//#endif
                }
            }
//#if DEV_W910I_600KB

            var1 = this;
            this.shieldBubbleRadius -= 20;
            if (var1.shieldBubbleRingCount < 10) {
                var1.shieldBubbleRingCount++;
            }

            if (var1.shieldBubbleRadius < 20) {
                if (var1.shieldBubbleCycle < 2) {
                    var1.shieldBubbleRadius = 200;
                    var1.shieldBubbleRingCount = 1;
                    var1.shieldBubbleCycle++;
                } else {
                    var1.powerState = 0;
                }
            }
//#else
//#endif
        }

//#if DEV_W910I_1MB
        this.u_ot_b_v.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ot_e.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ot_f.um_a_74(RacingGame.frameDeltaFixed);
        AlphaSpriteAnimator var4 = this.u_ot_d;
        if (this.u_ot_d.isStopped) {
            var4 = this.u_ot_d;
            if (this.u_ot_d.isAssigned) {
                this.u_ot_d.um_c_252();
                if (this.u_ot_d.animationId == 2 && this.u_ot_d.spriteId == 33) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.u_ob_b_f.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ob_e.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ob_f.um_a_74(RacingGame.frameDeltaFixed);
        AlphaSpriteAnimator var4 = this.u_ob_d;
        if (this.u_ob_d.isStopped) {
            var4 = this.u_ob_d;
            if (this.u_ob_d.isAssigned) {
                this.u_ob_d.um_c_252();
                if (this.u_ob_d.animationId == 2 && this.u_ob_d.spriteId == 30) {
//#elif DEV_W910I_600KB
        this.u_ot_b_v.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ot_e.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ot_f.um_a_74(RacingGame.frameDeltaFixed);
        AlphaSpriteAnimator var4 = this.u_ot_d;
        if (this.u_ot_d.isStopped) {
            var4 = this.u_ot_d;
            if (this.u_ot_d.isAssigned) {
                this.u_ot_d.um_c_252();
                if (this.u_ot_d.animationId == 2 && this.u_ot_d.spriteId == 30) {
//#else
        this.u_ob_b_f.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ob_e.um_a_74(RacingGame.frameDeltaFixed);
        this.u_ob_f.um_a_74(RacingGame.frameDeltaFixed);
        AlphaSpriteAnimator var4 = this.u_ob_d;
        if (this.u_ob_d.isStopped) {
            var4 = this.u_ob_d;
            if (this.u_ob_d.isAssigned) {
                this.u_ob_d.um_c_252();
                if (this.u_ob_d.animationId == 2 && this.u_ob_d.spriteId == 33) {
//#endif
                    if (this == RacingGame.playerRacer) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.um_a_110(2, 11, false, 0);
//#else
                        RacingGame.um_a_110(2, 15, false, 0);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (this.k_i_aG != 1 && this.k_i_aG != 32) {
                        this.setPowerState(256, 6144 * UIfc_o.u_aaai_a_o[this.characterType][5][1]);
                        this.u_ot_b_v.um_a_86(33, 0, 1536, -1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (this.powerState != 1 && this.powerState != 32) {
                        this.setPowerState(256, 6144 * UIfc_p.u_aaai_a_p[this.characterType][5][1]);
                        this.u_ob_b_f.um_a_86(30, 0, 1536, -1);
//#elif DEV_W910I_600KB
                    if (this.powerState != 1 && this.powerState != 32) {
                        this.setPowerState(256, 6144 * UIfc_o.u_aaai_a_o[this.characterType][5][1]);
                        this.u_ot_b_v.um_a_86(30, 0, 1536, -1);
//#else
                    if (this.powerState != 1 && this.powerState != 32) {
                        this.setPowerState(256, 6144 * UIfc_p.u_aaai_a_p[this.characterType][5][1]);
                        this.u_ob_b_f.um_a_86(33, 0, 1536, -1);
//#endif
                    }
                }
            }
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_ot_d.um_a_74(RacingGame.frameDeltaFixed);
//#else
            this.u_ob_d.um_a_74(RacingGame.frameDeltaFixed);
//#endif
        }

//#if DEV_W910I_1MB
        var4 = this.u_ot_c_v;
        if (this.u_ot_c_v.isStopped) {
            var4 = this.u_ot_c_v;
            if (this.u_ot_c_v.isAssigned) {
                this.u_ot_c_v.um_c_252();
                if (this.u_ot_c_v.animationId == 0 && this.u_ot_c_v.spriteId == 35) {
                    this.k_i_aG = 0;
                } else if (this.u_ot_c_v.animationId == 2 && this.u_ot_c_v.spriteId == 34) {
                    this.setPowerState(4, 18432 * UIfc_o.u_aaai_a_o[this.characterType][7][1]);
                } else if (this.u_ot_c_v.animationId == 1 && this.u_ot_c_v.spriteId == 33) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        var4 = this.u_ob_c_f;
        if (this.u_ob_c_f.isStopped) {
            var4 = this.u_ob_c_f;
            if (this.u_ob_c_f.isAssigned) {
                this.u_ob_c_f.um_c_252();
                if (this.u_ob_c_f.animationId == 1 && this.u_ob_c_f.spriteId == 31) {
                    this.setPowerState(4, 18432 * UIfc_p.u_aaai_a_p[this.characterType][7][1]);
                } else if (this.u_ob_c_f.animationId == 1 && this.u_ob_c_f.spriteId == 30) {
//#elif DEV_W910I_600KB
        var4 = this.u_ot_c_v;
        if (this.u_ot_c_v.isStopped) {
            var4 = this.u_ot_c_v;
            if (this.u_ot_c_v.isAssigned) {
                this.u_ot_c_v.um_c_252();
                if (this.u_ot_c_v.animationId == 1 && this.u_ot_c_v.spriteId == 31) {
                    this.setPowerState(4, 18432 * UIfc_o.u_aaai_a_o[this.characterType][7][1]);
                } else if (this.u_ot_c_v.animationId == 1 && this.u_ot_c_v.spriteId == 30) {
//#else
        var4 = this.u_ob_c_f;
        if (this.u_ob_c_f.isStopped) {
            var4 = this.u_ob_c_f;
            if (this.u_ob_c_f.isAssigned) {
                this.u_ob_c_f.um_c_252();
                if (this.u_ob_c_f.animationId == 0 && this.u_ob_c_f.spriteId == 35) {
                    this.powerState = 0;
                } else if (this.u_ob_c_f.animationId == 2 && this.u_ob_c_f.spriteId == 34) {
                    this.setPowerState(4, 18432 * UIfc_p.u_aaai_a_p[this.characterType][7][1]);
                } else if (this.u_ob_c_f.animationId == 1 && this.u_ob_c_f.spriteId == 33) {
//#endif
                    for (int var5 = 0; var5 < RacingGame.racers.length; var5++) {
                        if (this != RacingGame.racers[var5]
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            && RacingGame.racers[var5].characterType != 2
//#else
                            && RacingGame.racers[var5].characterType != 5
//#endif
                            && (
                                RacingGame.racers[var5] != RacingGame.playerRacer
                                    || RacingGame.racers[var5] == RacingGame.playerRacer && GameEngine.randomRange(1, 10) > 8
                            )) {
//#if DEV_W910I_1MB
                            RacingGame.racers[var5].u_ot_d.um_a_86(33, 2, 3000, 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            RacingGame.racers[var5].u_ob_d.um_a_86(30, 2, 3000, 1);
//#elif DEV_W910I_600KB
                            RacingGame.racers[var5].u_ot_d.um_a_86(30, 2, 3000, 1);
//#else
                            RacingGame.racers[var5].u_ob_d.um_a_86(33, 2, 3000, 1);
//#endif
                        }
                    }
                }
            }
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_ot_c_v.um_a_74(RacingGame.frameDeltaFixed);
//#else
            this.u_ob_c_f.um_a_74(RacingGame.frameDeltaFixed);
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_om_a_v != null) {
            this.u_om_a_v.um_a_74(RacingGame.frameDeltaFixed);
//#else
        if (this.u_od_a_f != null) {
            this.u_od_a_f.um_a_74(RacingGame.frameDeltaFixed);
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        var4 = this.u_ot_g;
        if (!this.u_ot_g.isStopped) {
            this.u_ot_g.um_a_74(RacingGame.frameDeltaFixed);
//#else
        var4 = this.u_ob_g;
        if (!this.u_ob_g.isStopped) {
            this.u_ob_g.um_a_74(RacingGame.frameDeltaFixed);
//#endif
        }

        return var0;
    }

//#if DEV_W910I_1MB
    private void um_i_326() {
        if (!RacingGame.u_z_e) {
            if (this.k_i_aG == 256) {
                this.u_ot_b_v.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#elif DEV_W910I_600KB
    private void um_i_326() {
        if (!RacingGame.u_z_e) {
            if (this.powerState == 256) {
                this.u_ot_b_v.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#elif DEV_K850I_600KB
    private void um_i_327() {
        if (!RacingGame.u_z_e_l) {
            if (this.powerState == 256) {
                this.u_ob_b_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#else
    private void um_i_325() {
        if (!RacingGame.u_z_e_l) {
            if (this.powerState == 256) {
                this.u_ob_b_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#endif
            }

//#if DEV_W910I_1MB
            if (this.k_i_aG == 1) {
                UCls_j.um_a_99(34, this.u_i_aP_v, this.spriteScale, this.screenX, this.screenY, 0, false, 0, false);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.powerState == 1) {
                UCls_e.um_a_99(31, this.u_i_aP, this.spriteScale, this.screenX, this.screenY, 0, false, 0, false);
//#elif DEV_W910I_600KB
            if (this.powerState == 1) {
                UCls_j.um_a_99(31, this.u_i_aP_v, this.spriteScale, this.screenX, this.screenY, 0, false, 0, false);
//#else
            if (this.powerState == 1) {
                UCls_e.um_a_99(34, this.u_i_aP, this.spriteScale, this.screenX, this.screenY, 0, false, 0, false);
//#endif
            }

//#if DEV_W910I_1MB
            if ((this.k_i_aG == 2048 || this.k_i_aG == 4096) && this == RacingGame.playerRacer && this.u_i_B_v != 16384) {
                if (this.k_i_aG == 4096) {
                    UCls_j.um_a_74(1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if ((this.powerState == 2048 || this.powerState == 4096) && this == RacingGame.playerRacer && this.u_i_A != 16384) {
                if (this.powerState == 4096) {
                    UCls_e.um_a_74(1);
//#elif DEV_W910I_600KB
            if ((this.powerState == 2048 || this.powerState == 4096) && this == RacingGame.playerRacer && this.u_i_A_v != 16384) {
                if (this.powerState == 4096) {
                    UCls_j.um_a_74(1);
//#else
            if ((this.powerState == 2048 || this.powerState == 4096) && this == RacingGame.playerRacer && this.u_i_B != 16384) {
                if (this.powerState == 4096) {
                    UCls_e.um_a_74(1);
//#endif
                }

//#if DEV_W910I_1MB
                int var0 = 5 + u_i_D_v;
                int var1 = RacingGame.u_aoh_a[this.spriteId].um_b_226(var0, 6);
                int var2 = RacingGame.u_aoh_a[this.spriteId].um_c_259(var0, 6);
                int var3 = RacingGame.u_aoh_a[this.spriteId].um_b_226(var0, 7);
                var0 = RacingGame.u_aoh_a[this.spriteId].um_c_259(var0, 7);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                int var0 = 5 + u_i_C;
                int var1 = RacingGame.menuSprites[this.spriteId].um_b_226(var0, 6);
                int var2 = RacingGame.menuSprites[this.spriteId].um_c_259(var0, 6);
                int var3 = RacingGame.menuSprites[this.spriteId].um_b_226(var0, 7);
                var0 = RacingGame.menuSprites[this.spriteId].um_c_259(var0, 7);
//#elif DEV_W910I_600KB
                int var0 = 5 + u_i_C_v;
                int var1 = RacingGame.u_aoh_a[this.spriteId].um_b_226(var0, 6);
                int var2 = RacingGame.u_aoh_a[this.spriteId].um_c_259(var0, 6);
                int var3 = RacingGame.u_aoh_a[this.spriteId].um_b_226(var0, 7);
                var0 = RacingGame.u_aoh_a[this.spriteId].um_c_259(var0, 7);
//#else
                int var0 = 5 + u_i_D;
                int var1 = RacingGame.menuSprites[this.spriteId].um_b_226(var0, 6);
                int var2 = RacingGame.menuSprites[this.spriteId].um_c_259(var0, 6);
                int var3 = RacingGame.menuSprites[this.spriteId].um_b_226(var0, 7);
                var0 = RacingGame.menuSprites[this.spriteId].um_c_259(var0, 7);
//#endif
                var1 = GameEngine.fixedToInt(var1 * this.spriteScale);
                var2 = GameEngine.fixedToInt(var2 * this.spriteScale);
                var3 = GameEngine.fixedToInt(var3 * this.spriteScale);
                var0 = GameEngine.fixedToInt(var0 * this.spriteScale);
//#if DEV_W910I_1MB
                boolean var4 = u_i_D_v > 0;
                int var5 = u_i_D_v;
                var5 = Math.abs(u_i_D_v) / 2;
                UCls_j.um_a_96(75, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(75, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(75, var5, -1, GameEngine.k_i_fg, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(75, var5, -1, GameEngine.k_i_fg, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                if (this.k_i_aG == 4096) {
                    UCls_j.um_a_74(0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                boolean var4 = u_i_C > 0;
                int var5 = u_i_C;
                var5 = Math.abs(u_i_C) / 2;
                UCls_e.um_a_96(55, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(55, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(55, var5, -1, GameEngine.k_i_fg, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(55, var5, -1, GameEngine.k_i_fg, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                if (this.powerState == 4096) {
                    UCls_e.um_a_74(0);
//#elif DEV_W910I_600KB
                boolean var4 = u_i_C_v > 0;
                int var5 = u_i_C_v;
                var5 = Math.abs(u_i_C_v) / 2;
                UCls_j.um_a_96(55, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(55, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(55, var5, -1, GameEngine.k_i_fg, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_j.um_a_96(55, var5, -1, GameEngine.k_i_fg, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                if (this.powerState == 4096) {
                    UCls_j.um_a_74(0);
//#else
                boolean var4 = u_i_D > 0;
                int var5 = u_i_D;
                var5 = Math.abs(u_i_D) / 2;
                UCls_e.um_a_96(75, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(75, var5, -1, GameEngine.k_i_fg - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(75, var5, -1, GameEngine.k_i_fg, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false, 0);
                UCls_e.um_a_96(75, var5, -1, GameEngine.k_i_fg, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false, 0);
                if (this.powerState == 4096) {
                    UCls_e.um_a_74(0);
//#endif
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            AlphaSpriteAnimator var6 = this.u_ot_c_v;
            if (this.u_ot_c_v.isAssigned) {
                this.u_ot_c_v.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#else
            AlphaSpriteAnimator var6 = this.u_ob_c_f;
            if (this.u_ob_c_f.isAssigned) {
                this.u_ob_c_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            var6 = this.u_ot_d;
            if (this.u_ot_d.isAssigned) {
                this.u_ot_d.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#else
            var6 = this.u_ob_d;
            if (this.u_ob_d.isAssigned) {
                this.u_ob_d.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#endif
            }

//#if DEV_W910I_1MB
            this.u_ot_e.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            this.u_ot_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.u_z_u_v) {
                int var7 = this.spriteScale;
                this.u_om_a_v.um_b_232(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.powerState == 1024) {
                int var7 = this.screenY;
                int var8 = this.screenX;
                RaceEntity var9 = this;
                int var10 = GameEngine.fixedToInt(this.shieldBubbleRadius * var9.spriteScale);
                int var11 = GameEngine.fixedToInt(20 * var9.spriteScale);
                int var12 = GameEngine.fixedToInt(20 * var9.spriteScale);

                for (int var13 = 0; var13 < var9.shieldBubbleRingCount && var10 >= var12; var13++) {
                    int var14 = 5940453;
                    if (var9.isShieldFlashing) {
                        int var15 = 16777215;
                        GameEngine.graphics.setColor(var15);
                        GameEngine.um_a_91(var8 - (var10 >> 1) + 1, var7 - (var10 >> 1) + 1, var10 - 2, var10 - 2, 0, 360);
                    }

                    var14 = var14;
                    GameEngine.graphics.setColor(var14);
                    GameEngine.um_a_91(var8 - (var10 >> 1), var7 - (var10 >> 1), var10, var10, 0, 360);
                    if (var9.isShieldFlashing) {
                        var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        GameEngine.um_a_91(var8 - (var10 >> 1) - 1, var7 - (var10 >> 1) - 1, var10 + 2, var10 + 2, 0, 360);
                    }

                    var10 -= var11;
                }
            }

            this.u_ob_e.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            this.u_ob_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.isLockedOnByHoming) {
                int var16 = this.spriteScale;
                this.u_od_a_f.um_b_232(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
//#elif DEV_W910I_600KB
            if (this.powerState == 1024) {
                int var7 = this.screenY;
                int var8 = this.screenX;
                RaceEntity var9 = this;
                int var10 = GameEngine.fixedToInt(this.shieldBubbleRadius * var9.spriteScale);
                int var11 = GameEngine.fixedToInt(20 * var9.spriteScale);
                int var12 = GameEngine.fixedToInt(20 * var9.spriteScale);

                for (int var13 = 0; var13 < var9.shieldBubbleRingCount && var10 >= var12; var13++) {
                    int var14 = 5940453;
                    if (var9.isShieldFlashing) {
                        int var15 = 16777215;
                        GameEngine.graphics.setColor(var15);
                        GameEngine.um_a_91(var8 - (var10 >> 1) + 1, var7 - (var10 >> 1) + 1, var10 - 2, var10 - 2, 0, 360);
                    }

                    var14 = var14;
                    GameEngine.graphics.setColor(var14);
                    GameEngine.um_a_91(var8 - (var10 >> 1), var7 - (var10 >> 1), var10, var10, 0, 360);
                    if (var9.isShieldFlashing) {
                        var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        GameEngine.um_a_91(var8 - (var10 >> 1) - 1, var7 - (var10 >> 1) - 1, var10 + 2, var10 + 2, 0, 360);
                    }

                    var10 -= var11;
                }
//#else
            this.u_ob_e.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            this.u_ob_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.isLockedOnByHoming) {
                int var7 = this.spriteScale;
                this.u_od_a_f.um_b_232(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
//#endif
            }

//#if DEV_W910I_1MB
            var6 = this.u_ot_g;
            if (!this.u_ot_g.isStopped) {
                this.u_ot_g.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#elif DEV_W910I_600KB
            this.u_ot_e.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            this.u_ot_f.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.u_z_u_v) {
                int var16 = this.spriteScale;
                this.u_om_a_v.um_b_232(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
            }

            var6 = this.u_ot_g;
            if (!this.u_ot_g.isStopped) {
                this.u_ot_g.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#else
            var6 = this.u_ob_g;
            if (!this.u_ob_g.isStopped) {
                this.u_ob_g.um_b_232(this.screenX, this.screenY, this.spriteScale, 0);
//#endif
            }
        }
    }

    private static boolean drawTimedAnimationFrame(AnimatedSprite var0, int var1, int var2, int var3, int var4, int var5) {
        boolean var6 = false;
        int var7 = var0.um_a_69(var1);
        if ((var4 = var4 * var7 / var5) > var7 - 1) {
            var4 = var7 - 1;
            var6 = true;
        }

        var5 = var4;
        Graphics var8 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0.um_a_166(var8, var1, var5, var2, var3, 0, 0, 0);
//#else
        var0.um_a_170(var8, var1, var5, var2, var3, 0, 0, 0);
//#endif
        return var6;
    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    private int getShadowFrameOffset(int var0) {
//#else
    private int km_c_515(int var0) {
//#endif
        var0 = var0;
        switch (this.spriteId) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            case 42:
//#else
            case 54:
            case 68:
            case 70:
//#endif
                var0 += 2;
                break;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            case 46:
//#else
            case 62:
//#endif
                var0++;
                break;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            case 50:
//#else
            case 66:
//#endif
                var0 += 3;
        }

        return var0;
    }

    private void um_a_80(int var0, int var1) {
        byte var2 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        AlphaSpriteAnimator var3 = u_ot_h;
        u_ot_h.paletteIndex = var2;
        u_ot_h.um_b_232(var0, var1, this.spriteScale, this.u_z_s_v ? 0 : 1);
        u_ot_i.um_b_232(var0, var1, this.spriteScale, this.u_z_s_v ? 0 : 1);
//#else
        AlphaSpriteAnimator var3 = u_ob_h;
        u_ob_h.paletteIndex = var2;
        u_ob_h.um_b_232(var0, var1, this.spriteScale, this.u_z_s ? 0 : 1);
        u_ob_i.um_b_232(var0, var1, this.spriteScale, this.u_z_s ? 0 : 1);
//#endif
    }

    static void resetDustPuffs() {
        for (int var0 = 0; var0 < 8; var0++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_d_v[var0] = 0;
//#else
            u_ai_d[var0] = 0;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_bb_v = 0;
        u_i_bc_v = 0;
//#else
        u_i_bb = 0;
        u_i_bc = 0;
//#endif
    }

    private void um_a_108(int var0, int var1, boolean var2) {
        for (int var3 = 0; var3 < 8; var3++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_ai_d_v[var3] > 0) {
                u_ai_d_v[var3] = u_ai_d_v[var3] - var0;
//#else
            if (u_ai_d[var3] > 0) {
                u_ai_d[var3] = u_ai_d[var3] - var0;
//#endif
            }
        }

        if (var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_bb_v > 0) {
                u_i_bb_v -= var0;
//#else
            if (u_i_bb > 0) {
                u_i_bb -= var0;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_bb_v <= 0) {
//#else
            if (u_i_bb <= 0) {
//#endif
                var1 = RacerTuning.DUST_PUFF_LIFETIME;
                if (this.driftDirection != 0) {
                    var1 = RacerTuning.DRIFT_DUST_PUFF_LIFETIME;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_ai_d_v[u_i_bc_v] = var1;
                u_ai_e_v[u_i_bc_v] = var1;
                u_i_bb_v = RacerTuning.DUST_PUFF_INTERVAL;
                u_ai_f_v[u_i_bc_v] = this.screenX + GameEngine.randomRange(-1, 2);
                u_ai_g_v[u_i_bc_v] = this.screenY;
                u_i_bc_v = (u_i_bc_v + 1) % 8;
//#else
                u_ai_d[u_i_bc] = var1;
                u_ai_e[u_i_bc] = var1;
                u_i_bb = RacerTuning.DUST_PUFF_INTERVAL;
                u_ai_f[u_i_bc] = this.screenX + GameEngine.randomRange(-1, 2);
                u_ai_g[u_i_bc] = this.screenY;
                u_i_bc = (u_i_bc + 1) % 8;
//#endif
            }
        }
    }

    private void drawDustAndSkidEffects(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.heightAboveGround <= 0 && !this.u_z_d_v) {
//#else
        if (this.heightAboveGround <= 0 && !this.u_z_d_f) {
//#endif
            int var2 = 0;
            int var3 = 0;
            int var4 = 0;
            int var5 = GameEngine.fixedToInt(GameEngine.cos(this.headingAngle) * 40);
            int var6 = this.getSurfaceType(this.segmentIndex, true);

            while (var2 < RacerTuning.DUST_ANCHOR_POINTS.length) {
                var2++;
                int var7 = 0;
                int var8 = var1;
//#if DEV_W910I_1MB
                if ((this.spriteId != 62 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + u_i_C;
//#elif DEV_W910I_600KB
                if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + u_i_C_v;
//#else
                if ((this.spriteId != 62 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + u_i_D;
//#endif
                    int var10 = -1;
                    int var11;
                    if ((var11 = var2 - 1) <= 1) {
                        if (var11 == 0) {
                            if (var9 < 5) {
                                var10 = RacerTuning.DUST_ANCHOR_POINTS[0];
                            } else if (var9 > 5) {
                                var10 = RacerTuning.DUST_ANCHOR_POINTS[1];
                            }
                        }
                    } else {
                        var10 = RacerTuning.DUST_ANCHOR_POINTS[var11];
                    }

                    if (var10 >= 0) {
//#if DEV_W910I_1MB
                        if (this.characterType != 0 && this.characterType != 1 && this.characterType != 7 || this.k_i_aG != 32) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        if (this.characterType != 0 && this.characterType != 1 && this.characterType != 4 || this.powerState != 32) {
//#else
                        if (this.characterType != 0 && this.characterType != 1 && this.characterType != 7 || this.powerState != 32) {
//#endif
                            if (this.isSpriteScaled()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var12 = u_oh_a_v.um_b_226(var9, var10);
                                var9 = u_oh_a_v.um_c_259(var9, var10);
//#else
                                int var12 = u_oq_a.um_b_226(var9, var10);
                                var9 = u_oq_a.um_c_259(var9, var10);
//#endif
                                var7 = GameEngine.fixedToInt(var12 * this.spriteScale);
                                var8 = var1 + GameEngine.fixedToInt(var9 * this.spriteScale);
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var7 = u_oh_a_v.um_b_226(var9, var10);
                                var8 = var1 + u_oh_a_v.um_c_259(var9, var10);
//#else
                                var7 = u_oq_a.um_b_226(var9, var10);
                                var8 = var1 + u_oq_a.um_c_259(var9, var10);
//#endif
                            }
                        }

//#if DEV_W910I_1MB
                        if (this.speed > 0 && (this.u_i_B_v & -7) == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (this.speed > 0 && (this.u_i_A & -7) == 0) {
//#elif DEV_W910I_600KB
                        if (this.speed > 0 && (this.u_i_A_v & -7) == 0) {
//#else
                        if (this.speed > 0 && (this.u_i_B & -7) == 0) {
//#endif
                            RacingGame.spawnSurfaceParticle(RacingGame.surfaceTypes[var6][3], RacingGame.surfaceTypes[var6][4]);
                        }

                        for (int var13 = 0; var13 < 8; var13++) {
//#if DEV_W910I_1MB
                            if (u_ai_d_v[var13] > 0 && (this.u_i_B_v & -7) == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (u_ai_d[var13] > 0 && (this.u_i_A & -7) == 0) {
//#elif DEV_W910I_600KB
                            if (u_ai_d_v[var13] > 0 && (this.u_i_A_v & -7) == 0) {
//#else
                            if (u_ai_d[var13] > 0 && (this.u_i_B & -7) == 0) {
//#endif
                                var9 = RacerTuning.DUST_PUFF_END_SCALE;
                                int var14 = RacingGame.surfaceTypes[var6][2];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var15 = (u_ai_e_v[var13] - u_ai_d_v[var13] << 12) / u_ai_e_v[var13];
//#else
                                int var15 = (u_ai_e[var13] - u_ai_d[var13] << 12) / u_ai_e[var13];
//#endif
                                var9 = RacerTuning.DUST_PUFF_START_SCALE + GameEngine.fixedToInt((var9 - RacerTuning.DUST_PUFF_START_SCALE) * var15);
                                int var16 = GameEngine.fixedToInt(var5 * var15);
//#if DEV_W910I_1MB
                                UCls_j.um_a_91(72, var14, var9, u_ai_f_v[var13] + var7, u_ai_g_v[var13] + var8 + var16, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                UCls_e.um_a_91(52, var14, var9, u_ai_f[var13] + var7, u_ai_g[var13] + var8 + var16, 0);
//#elif DEV_W910I_600KB
                                UCls_j.um_a_91(52, var14, var9, u_ai_f_v[var13] + var7, u_ai_g_v[var13] + var8 + var16, 0);
//#else
                                UCls_e.um_a_91(72, var14, var9, u_ai_f[var13] + var7, u_ai_g[var13] + var8 + var16, 0);
//#endif
                            }
                        }
                    }
                }
            }

            var2 = 0;

            while (var2 < 2) {
                var2++;
                if ((var0 & 4) != 0) {
//#if DEV_W910I_1MB
                    int var17 = 5 + u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    int var17 = 5 + u_i_C;
//#elif DEV_W910I_600KB
                    int var17 = 5 + u_i_C_v;
//#else
                    int var17 = 5 + u_i_D;
//#endif
                    int var18;
                    int var19;
                    if (this.isSpriteScaled()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        int var20 = u_oh_a_v.um_b_226(var17, var2 == 2 ? 7 : 6);
                        int var21 = u_oh_a_v.um_c_259(var17, var2 == 2 ? 7 : 6);
//#else
                        int var20 = u_oq_a.um_b_226(var17, var2 == 2 ? 7 : 6);
                        int var21 = u_oq_a.um_c_259(var17, var2 == 2 ? 7 : 6);
//#endif
                        var18 = GameEngine.fixedToInt(var20 * this.spriteScale);
                        var19 = var1 + GameEngine.fixedToInt(var21 * this.spriteScale);
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var18 = u_oh_a_v.um_b_226(var17, var2 == 2 ? 7 : 6);
                        var19 = var1 + u_oh_a_v.um_c_259(var17, var2 == 2 ? 7 : 6);
//#else
                        var18 = u_oq_a.um_b_226(var17, var2 == 2 ? 7 : 6);
                        var19 = var1 + u_oq_a.um_c_259(var17, var2 == 2 ? 7 : 6);
//#endif
                    }

                    if (var18 != var3 || var19 != var4) {
                        var3 = var18;
                        var4 = var19;
//#if DEV_W910I_1MB
                        var5 = u_i_D_v;
                        int var22 = Math.min((Math.abs(u_i_D_v) << 1) + GameEngine.randomRange(0, 2), 9);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        var5 = u_i_C;
                        int var22 = Math.min((Math.abs(u_i_C) << 1) + GameEngine.randomRange(0, 2), 9);
//#elif DEV_W910I_600KB
                        var5 = u_i_C_v;
                        int var22 = Math.min((Math.abs(u_i_C_v) << 1) + GameEngine.randomRange(0, 2), 9);
//#else
                        var5 = u_i_D;
                        int var22 = Math.min((Math.abs(u_i_D) << 1) + GameEngine.randomRange(0, 2), 9);
//#endif
                        int var23 = this.screenX + var18;
                        int var24 = this.screenY + var19;
//#if DEV_W910I_1MB
                        int var25 = u_i_D_v < 0 ? 1 : 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        int var25 = u_i_C < 0 ? 1 : 0;
//#elif DEV_W910I_600KB
                        int var25 = u_i_C_v < 0 ? 1 : 0;
//#else
                        int var25 = u_i_D < 0 ? 1 : 0;
//#endif
                        int var26 = var24;
                        var17 = var23;
                        var5 = var22;
                        Graphics var27 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        AnimatedSprite var28 = u_oh_c;
                        u_oh_c.um_a_165(var27, var5, var17, var26, var25, 0, 0);
//#else
                        AnimatedSprite var28 = u_oq_c;
                        u_oq_c.um_a_169(var27, var5, var17, var26, var25, 0, 0);
//#endif
                    }
                }
            }

            var2 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (!this.u_z_e_v && !RacingGame.isRaceFinished) {
//#else
            if (!this.u_z_e && !RacingGame.isRaceFinished) {
//#endif
                while (var2 < 2) {
                    var2++;
//#if DEV_W910I_1MB
                    if ((this.spriteId != 62 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var29 = 5 + u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var29 = 5 + u_i_C;
//#elif DEV_W910I_600KB
                    if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var29 = 5 + u_i_C_v;
//#else
                    if ((this.spriteId != 62 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var29 = 5 + u_i_D;
//#endif
                        int var30;
                        int var31;
                        if (this.isSpriteScaled()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            int var32 = u_oh_a_v.um_b_226(var29, var2 == 2 ? 5 : 4);
                            int var33 = u_oh_a_v.um_c_259(var29, var2 == 2 ? 5 : 4);
//#else
                            int var32 = u_oq_a.um_b_226(var29, var2 == 2 ? 5 : 4);
                            int var33 = u_oq_a.um_c_259(var29, var2 == 2 ? 5 : 4);
//#endif
                            var30 = GameEngine.fixedToInt(var32 * this.spriteScale);
                            var31 = var1 + GameEngine.fixedToInt(var33 * this.spriteScale);
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var30 = u_oh_a_v.um_b_226(var29, var2 == 2 ? 5 : 4);
                            var31 = var1 + u_oh_a_v.um_c_259(var29, var2 == 2 ? 5 : 4);
//#else
                            var30 = u_oq_a.um_b_226(var29, var2 == 2 ? 5 : 4);
                            var31 = var1 + u_oq_a.um_c_259(var29, var2 == 2 ? 5 : 4);
//#endif
                        }

                        int var34 = 8 * this.headingAngle / RacingGame.MAX_HEADING_ANGLE;
                        int var35 = var30;
                        var3 = var31;
                        if (this.driftDirection != 0) {
                            if (this.isSpriteScaled()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var36 = u_oh_a_v.um_b_226(var29, var2 == 2 ? 3 : 2);
                                var29 = u_oh_a_v.um_c_259(var29, var2 == 2 ? 3 : 2);
//#else
                                int var36 = u_oq_a.um_b_226(var29, var2 == 2 ? 3 : 2);
                                var29 = u_oq_a.um_c_259(var29, var2 == 2 ? 3 : 2);
//#endif
                                var35 = GameEngine.fixedToInt(var36 * this.spriteScale);
                                var3 = GameEngine.fixedToInt(var29 * this.spriteScale);
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var35 = u_oh_a_v.um_b_226(var29, var2 == 2 ? 3 : 2);
                                var3 = u_oh_a_v.um_c_259(var29, var2 == 2 ? 3 : 2);
//#else
                                var35 = u_oq_a.um_b_226(var29, var2 == 2 ? 3 : 2);
                                var3 = u_oq_a.um_c_259(var29, var2 == 2 ? 3 : 2);
//#endif
                            }
                        }

                        var4 = RacingGame.surfaceTypes[var6][0];
                        GameEngine.graphics.setColor(var4);
                        int var37 = this.screenX + var30;
                        int var38 = this.screenY + var31;
                        int var39 = (var37 - 120) * 60 / 100;
                        var29 = var37;
                        int var40 = var38;
                        var30 = var39;

                        for (int var41 = -4; var41 < 4; var41++) {
                            GameEngine.graphics.drawLine(var37 + var41, var38, var37 + var41 + var34 + var39, var38 + 70);
                        }

                        if (this.driftDirection != 0) {
                            var29 = this.screenX + var35;
                            var40 = this.screenY + var3;
                            var30 = (var29 - 120) * 60 / 100;
                        }

                        if (this.driftDirection != 0) {
                            for (int var42 = -4; var42 < 4; var42++) {
                                GameEngine.graphics.drawLine(var29 + var42, var40, var29 + var42 + var34 + var30, var40 + 70);
                            }
                        }

                        var31 = RacingGame.surfaceTypes[var6][1];
                        GameEngine.graphics.setColor(var31);
                        GameEngine.graphics.drawLine(var37 - 4, var38, var37 - 4 + var34 + var39, var38 + 70);
                        GameEngine.graphics.drawLine(var37 + 4, var38, var37 + 4 + var34 + var39, var38 + 70);
                        if (this.driftDirection != 0) {
                            GameEngine.graphics.drawLine(var29 - 4, var40, var29 - 4 + var34 + var30, var40 + 70);
                            GameEngine.graphics.drawLine(var29 + 4, var40, var29 + 4 + var34 + var30, var40 + 70);
                        }
                    }
                }
            }
        }
    }

    private boolean isSpriteScaled() {
        return this.spriteScale > GameEngine.FIXED_ONE + (GameEngine.FIXED_ONE >> 5) || this.spriteScale < GameEngine.FIXED_ONE - (GameEngine.FIXED_ONE >> 5);
    }

    private static void um_a_110(int var0, int var1, boolean var2, int var3) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_aU_v == -1 || u_i_aX_v > var3) {
            u_i_aU_v = var0;
            u_i_aV_v = 0;
            u_i_aW_v = var1;
            u_z_t_v = false;
            u_i_aX_v = var3;
//#else
        if (u_i_aU == -1 || u_i_aX > var3) {
            u_i_aU = var0;
            u_i_aV = 0;
            u_i_aW = var1;
            u_z_t = false;
            u_i_aX = var3;
//#endif
        }
    }

    static void um_c_252() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_aU_v = -1;
        u_i_aV_v = 0;
        u_i_aX_v = 100;
//#else
        u_i_aU = -1;
        u_i_aV = 0;
        u_i_aX = 100;
//#endif
    }

    RaceEntity(int var0) {
        this.entityKind = var0;
    }

    RaceEntity() {
        this.entityKind = -1;
    }

    public final int getTopSpeed() {
        return this.gearTopSpeeds[this.gearTopSpeeds.length - 1] * RacingGame.engineClassPercent / 100;
    }

    public final void initAsAiRacer(int var0) {
        this.entityKind = 1;
//#if DEV_W910I_1MB
        RacingGame.applyDriverStats(this.u_i_J_v, this);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        RacingGame.applyDriverStats(this.u_i_I, this);
//#elif DEV_W910I_600KB
        RacingGame.applyDriverStats(this.u_i_I_v, this);
//#else
        RacingGame.applyDriverStats(this.u_i_J, this);
//#endif
        this.isActive = true;
        var0 %= 5;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_i_aY_v = RacingGame.aiSkillTable[var0 * 7 + 1];
        this.u_i_aZ_v = RacingGame.aiSkillTable[var0 * 7 + 2];
        this.u_i_ba_v = RacingGame.aiSkillTable[var0 * 7 + 3];
//#else
        this.u_i_aY = RacingGame.aiSkillTable[var0 * 7 + 1];
        this.u_i_aZ = RacingGame.aiSkillTable[var0 * 7 + 2];
        this.u_i_ba = RacingGame.aiSkillTable[var0 * 7 + 3];
//#endif
    }

    static void placeRacersOnStartGrid() {
        RaceEntity[] var0 = RacingGame.racers;
        int var1 = RacingGame.segmentCount - 1;
        int var2 = 0;
        short var3 = -1024;
        int var4 = RacingGame.laneDivisions >> 1;
        int var5 = RacingGame.segmentRoadFlags[0] & 1;
        int var6 = RacingGame.segmentRoadFlags[0] >> 1 & 1;
        var4 = GameEngine.fixedToInt((-(var4 - var5) + (var4 - var6) << 12 >> 1) * RacingGame.roadHalfWidth);
        var5 = RacingGame.roadHalfWidth >> 2;
        if (var0.length == 1) {
            var5 = 0;
        }

        var6 = var4 + var5;
        var4 -= var5;
//#if DEV_K850I_600KB
        switch (RacingGame.um_q_367(0)) {
//#else
        switch (RacingGame.um_q_365(0)) {
//#endif
            case 1:
            case 12:
                var1 = RacingGame.timeAttackZoneStart;
                var3 = 0;
                break;
            case 2:
            case 4:
                var3 = 0;
                break;
            case 3:
                var1 = RacingGame.driftZoneStart;
                var3 = 0;
            case 5:
            case 6:
            default:
                break;
            case 7:
            case 8:
            case 9:
            case 11:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = RacingGame.eventParams[RacingGame.um_o_358(0)][RacingGame.um_p_362(0)][6];
//#elif DEV_K850I_600KB
                var1 = RacingGame.eventParams[RacingGame.um_o_359(0)][RacingGame.um_p_363(0)][6];
//#else
                var1 = RacingGame.eventParams[RacingGame.um_o_357(0)][RacingGame.um_p_361(0)][6];
//#endif
                var3 = 0;
                break;
            case 10:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = RacingGame.eventParams[RacingGame.um_o_358(0)][RacingGame.um_p_362(0)][6];
//#elif DEV_K850I_600KB
                var1 = RacingGame.eventParams[RacingGame.um_o_359(0)][RacingGame.um_p_363(0)][6];
//#else
                var1 = RacingGame.eventParams[RacingGame.um_o_357(0)][RacingGame.um_p_361(0)][6];
//#endif
                var3 = 0;
                var6 = -500;
                var4 = 500;
        }

        for (int var7 = 0; var7 < var0.length; var7++) {
            var0[var7].um_a_90(0, var1, 512, var7 % 2 == 0 ? var6 : var4, var2);
            var0[var7].racePosition = var7;
            var2 += var3;
        }

        RacingGame.playerRacer.racerId = var0.length - 1;
        RacingGame.playerRacer.throttleMode = 0;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        accelScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.ACCEL_RANDOM_RANGE);
        decelScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.DECEL_RANDOM_RANGE);
        topSpeedScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.TOP_SPEED_RANDOM_RANGE);
        driftStartDelay = 2000;
        steerAssistState = 0;
        isSteerAssistActive = false;
        upshiftTimer = 0;
//#else
        k_i_aO = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.ACCEL_RANDOM_RANGE);
        k_i_aN = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.DECEL_RANDOM_RANGE);
        k_i_aP = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.TOP_SPEED_RANDOM_RANGE);
        k_i_bx = 2000;
        k_i_bA = 0;
        k_z_z = false;
        k_i_bC = 0;
//#endif
    }

    final void um_a_90(int var0, int var1, int var2, int var3, int var4) {
        boolean var5 = false;
        var4 = var4;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        RaceEntity var6 = this;
//#if DEV_W910I_1MB
        this.aiTargetLateral = -1;
        var6.maybeIsCuttingCorner = false;
        RacingGame.u_i_P = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.u_i_O = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        var6.u_z_d_v = false;
        var6.k_z_q = false;
        var6.k_i_aQ = 0;
        var6.u_z_e_v = false;
        var6.u_z_f_v = false;
        var6.u_i_L_v = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.u_i_bE = -1;
        var6.u_z_y = false;
        RacingGame.u_i_Q_l = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.u_i_P_l = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        var6.u_z_d_f = false;
        var6.isRespawning = false;
        var6.respawnValue = 0;
        var6.u_z_e = false;
        var6.u_z_f = false;
        var6.u_i_K = -1;
//#elif DEV_W910I_600KB
        this.u_i_bE_v = -1;
        var6.u_z_y_v = false;
        RacingGame.u_i_P = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.u_i_O = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        var6.u_z_d_v = false;
        var6.isRespawning = false;
        var6.respawnValue = 0;
        var6.u_z_e_v = false;
        var6.u_z_f_v = false;
        var6.u_i_K_v = -1;
//#else
        this.aiTargetLateral = -1;
        var6.maybeIsCuttingCorner = false;
        RacingGame.u_i_Q_l = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.u_i_P_l = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        var6.u_z_d_f = false;
        var6.k_z_q = false;
        var6.k_i_aQ = 0;
        var6.u_z_e = false;
        var6.u_z_f = false;
        var6.u_i_L = -1;
//#endif
        var6.boostTimer = 0;
//#if DEV_W910I_1MB
        var6.u_i_T_v = 0;
        var6.u_i_M_v = -1;
        var6.u_i_bd_v = -1;
        var6.u_i_P_v = -1;
        var6.u_i_N_v = -1;
        var6.u_i_O_v = 0;
        var6.k_i_aH = 0;
        var6.k_i_aG = 0;
        var6.u_i_aL_v = 0;
        var6.u_i_B_v = 0;
        var6.u_i_R_v = 0;
        var6.isInJump = false;
        var6.jumpType = 0;
        u_i_D_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        var6.itemRouletteTimer = 0;
        var6.u_i_L = -1;
        var6.u_i_bd = -1;
        var6.lastUsedItem = -1;
        var6.u_i_M = -1;
        var6.u_i_N = 0;
        var6.powerStateTimer = 0;
        var6.powerState = 0;
        var6.u_i_aL = 0;
        var6.u_i_A = 0;
        var6.ringCount = 0;
        var6.u_z_k = false;
        var6.u_i_as = 0;
        u_i_C = 0;
//#elif DEV_W910I_600KB
        var6.u_i_S_v = 0;
        var6.u_i_L_v = -1;
        var6.u_i_bd_v = -1;
        var6.u_i_O_v = -1;
        var6.u_i_M_v = -1;
        var6.u_i_N_v = 0;
        var6.powerStateTimer = 0;
        var6.powerState = 0;
        var6.u_i_aL_v = 0;
        var6.u_i_A_v = 0;
        var6.u_i_Q_v = 0;
        var6.u_z_k_v = false;
        var6.u_i_as_v = 0;
        u_i_C_v = 0;
//#else
        var6.itemRouletteTimer = 0;
        var6.u_i_M = -1;
        var6.u_i_bd = -1;
        var6.lastUsedItem = -1;
        var6.u_i_N = -1;
        var6.u_i_O = 0;
        var6.powerStateTimer = 0;
        var6.powerState = 0;
        var6.u_i_aL = 0;
        var6.u_i_B = 0;
        var6.ringCount = 0;
        var6.isInJump = false;
        var6.jumpType = 0;
        u_i_D = 0;
//#endif
        var6.headingAngle = 0;
        var6.bodyAngle = 0;
        var6.lateralPosition = var3;
        var6.previousLateralPosition = var6.lateralPosition;
        var6.lateralBump = 0;
        var6.lap = var0;
        var6.segmentIndex = var1;
        var6.segmentProgress = var2;
        var6.moveAlongTrack(var6.segmentIndex, var4, true, false);
        var6.headingAngle = 0;
        var6.bodyAngle = 0;
        var6.previousLap = var6.lap;
        var6.previousSegmentProgress = var6.segmentProgress;
        var6.previousSegmentIndex = var6.segmentIndex;
        var6.heightAboveGround = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var6.u_i_aK_v = 0;
        var6.u_i_aJ_v = 0;
//#else
        var6.u_i_aK = 0;
        var6.u_i_aJ = 0;
//#endif
        var6.speed = 0;
        var6.previousSpeed = 0;
        speedDelta = 0;
        var6.lastDecelStep = 0;
        var6.distanceThisFrame = 0;
        var6.throttleMode = 2;
        var6.targetSpeed = var6.getTopSpeed();
        hoverLift = 0;
        var6.currentGear = 1;
        previousGear = 1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var6.u_z_c_v = false;
        var6.u_z_r_v = false;
        var6.u_i_aL_v = 0;
//#else
        var6.u_z_c_f = false;
        var6.u_z_r = false;
        var6.u_i_aL = 0;
//#endif
        var6.driftDirection = 0;
        var6.isDriftEntering = false;
        var6.isDriftEndRequested = false;
        var6.isDriftRecovering = false;
        if (var6.entityKind == 0) {
//#if DEV_W910I_1MB
            u_i_aT_v = 0;
            u_i_G_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_aT = 0;
            u_i_F = 0;
//#elif DEV_W910I_600KB
            u_i_aT_v = 0;
            u_i_F_v = 0;
//#else
            u_i_aT = 0;
            u_i_G = 0;
//#endif
        }

//#if DEV_W910I_1MB
        var6.u_i_z_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        var6.u_i_y = 0;
//#elif DEV_W910I_600KB
        var6.u_i_y_v = 0;
//#else
        var6.u_i_z = 0;
//#endif
        var6.isActive = true;
        var6.maybeIsOnSecondBranch = false;
        if (RacingGame.selectedEventCategory == 6) {
            var6.isActive = false;
        }

        GameEngine.randomRange(0, 2);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        var6.maybeTrackSectionIndex = 0;
        var6.maybeTrackSectionIndex = RacingGame.findMiniMapPoint(var6.segmentIndex, var6.maybeTrackSectionIndex);
//#else
        var6.k_i_aM = 0;
        var6.k_i_aM = RacingGame.findMiniMapPoint(var6.segmentIndex, var6.k_i_aM);
//#endif
        var6.isDriftSparksActive = false;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_ot_a_v != null) {
            u_ot_a_v.um_a_66();
//#else
        if (u_ob_a_f != null) {
            u_ob_a_f.um_a_66();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_b_v != null) {
            var6.u_ot_b_v.um_a_66();
            var6.u_ot_b_v.um_c_252();
//#else
        if (var6.u_ob_b_f != null) {
            var6.u_ob_b_f.um_a_66();
            var6.u_ob_b_f.um_c_252();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_e != null) {
            var6.u_ot_e.um_a_66();
//#else
        if (var6.u_ob_e != null) {
            var6.u_ob_e.um_a_66();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_e != null) {
            var6.u_ot_f.um_a_66();
//#else
        if (var6.u_ob_e != null) {
            var6.u_ob_f.um_a_66();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_d != null) {
            var6.u_ot_d.um_a_66();
            var6.u_ot_d.um_c_252();
//#else
        if (var6.u_ob_d != null) {
            var6.u_ob_d.um_a_66();
            var6.u_ob_d.um_c_252();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_c_v != null) {
            var6.u_ot_c_v.um_a_66();
            var6.u_ot_c_v.um_c_252();
//#else
        if (var6.u_ob_c_f != null) {
            var6.u_ob_c_f.um_a_66();
            var6.u_ob_c_f.um_c_252();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var6.u_ot_g != null) {
            var6.u_ot_g.um_a_66();
            var6.u_ot_g.um_c_252();
//#else
        if (var6.u_ob_g != null) {
            var6.u_ob_g.um_a_66();
            var6.u_ob_g.um_c_252();
//#endif
        }
    }

    private int computeSurfaceTopSpeed() {
        int var0 = 0;
//#if DEV_W910I_1MB
        if (this.u_i_z_v != 0 && this.u_i_z_v != 3) {
            var0 = RacingGame.findAngleForTan(this.u_i_A_v, this.segmentIndex, 8);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.u_i_y != 0 && this.u_i_y != 3) {
            var0 = RacingGame.findAngleForTan(this.u_i_z, this.segmentIndex, 8);
//#elif DEV_W910I_600KB
        if (this.u_i_y_v != 0 && this.u_i_y_v != 3) {
            var0 = RacingGame.findAngleForTan(this.u_i_z_v, this.segmentIndex, 8);
//#else
        if (this.u_i_z != 0 && this.u_i_z != 3) {
            var0 = RacingGame.findAngleForTan(this.u_i_A, this.segmentIndex, 8);
//#endif
        }

        var0 = this.gearTopSpeeds[this.currentGear] * (100 - var0) / 100;
//#if DEV_W910I_1MB
        if (this.u_i_z_v == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.u_i_y == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
//#elif DEV_W910I_600KB
        if (this.u_i_y_v == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
//#else
        if (this.u_i_z == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
//#endif
            int var1;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            var0 = GameEngine.fixedToInt(var1 = var0 * topSpeedScale);
//#else
            var0 = GameEngine.fixedToInt(var1 = var0 * k_i_aP);
//#endif
        }

        int var2 = this.getTopSpeed() * RacingGame.surfaceTypes[0][7] / 100;
        var0 = Math.min(var0, var2);
        if (this.entityKind == 0 && this.isSlipstreaming) {
            var0 += var0 >> 4;
        }

        return var0;
    }

    final void um_c_257(int var0) {
        this.um_a_74(var0);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        if (this.spriteId == 46) {
//#else
        if (this.spriteId == 62) {
//#endif
            if (this.speed >= this.targetSpeed + (this.entityKind == 0 ? 0 : 1)) {
                hoverLift = Math.max(hoverLift - Math.max(15, this.speed - this.targetSpeed >> 12), 0);
            } else {
                hoverLift = Math.min(hoverLift + 10, 75);
            }
        }

        if (this.entityKind == 0) {
            int var1 = var0;
            RaceEntity var2 = this;
            int var3 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_aU_v >= 0 && (u_i_aV_v += var3) > u_i_aW_v) {
                if (u_z_t_v) {
                    u_i_aV_v = u_i_aV_v - u_i_aW_v;
//#else
            if (u_i_aU >= 0 && (u_i_aV += var3) > u_i_aW) {
                if (u_z_t) {
                    u_i_aV = u_i_aV - u_i_aW;
//#endif
                } else {
                    um_c_252();
                }
            }

            int var4 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = var2.u_i_aO_v;
            if (var2.u_i_aO_v > 0 && (var3 -= var4) <= 0) {
//#else
            var3 = var2.u_i_aO;
            if (var2.u_i_aO > 0 && (var3 -= var4) <= 0) {
//#endif
                var3 = 0;
            }

//#if DEV_W910I_1MB
            var2.u_i_aO_v = var3;
            if (u_i_H_v > 0) {
                u_i_H_v -= var1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            var2.u_i_aO = var3;
            if (u_i_G > 0) {
                u_i_G -= var1;
//#elif DEV_W910I_600KB
            var2.u_i_aO_v = var3;
            if (u_i_G_v > 0) {
                u_i_G_v -= var1;
//#else
            var2.u_i_aO = var3;
            if (u_i_H > 0) {
                u_i_H -= var1;
//#endif
            }

            if (RacingGame.isRaceFinished) {
                var3 = var2.headingAngle - var2.bodyAngle;
                var2.bodyAngle += var3 >> 1;
//#if DEV_K850I_600KB
                switch (RacingGame.um_q_367(0)) {
//#else
                switch (RacingGame.um_q_365(0)) {
//#endif
                    case 0:
                        var2.targetSpeed = var2.gearTopSpeeds[3];
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        var2.targetSpeed = 0;
                    case 5:
                    case 6:
                }

                var2.headingAngle = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
                var3 = getRoadCenterLateral() - var2.lateralPosition;
                var2.headingAngle = var2.headingAngle * var3 / RacingGame.roadHalfWidth;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2.um_g_312(var1);
                if (RacingGame.um_q_365(0) != 10) {
//#elif DEV_K850I_600KB
                var2.um_g_313(var1);
                if (RacingGame.um_q_367(0) != 10) {
//#else
                var2.um_g_311(var1);
                if (RacingGame.um_q_365(0) != 10) {
//#endif
                    RacingGame.um_b_224(var1);
                    var2.updateSteerLean();
                }

                resetDustPuffs();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2.um_k_339();
//#elif DEV_K850I_600KB
                var2.um_k_340();
//#else
                var2.um_k_338();
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2.um_k_339();
                if (!var2.u_z_r_v) {
//#elif DEV_K850I_600KB
                var2.um_k_340();
                if (!var2.u_z_r) {
//#else
                var2.um_k_338();
                if (!var2.u_z_r) {
//#endif
                    var2.throttleMode = 2;
                    var4 = var1;
                    RaceEntity var5 = var2;
                    boolean var6 = GameEngine.um_b_225(16);
                    int var7 = ((GameEngine.um_b_225(3) || GameEngine.um_b_225(10)) ? 1 : 0);
                    int var8 = ((GameEngine.um_b_225(4) || GameEngine.um_b_225(12)) ? 1 : 0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var5.u_i_aO_v > 0 || RacingGame.isRaceFinished) {
//#else
                    if (var5.u_i_aO > 0 || RacingGame.isRaceFinished) {
//#endif
                        var6 = false;
                        var8 = 0;
                        var7 = ((false) ? 1 : 0);
                    }

//#if DEV_W910I_1MB
                    if (var5.k_i_aG == 256) {
//#else
                    if (var5.powerState == 256) {
//#endif
                        int var9 = var7;
                        var7 = (var8);
                        var8 = var9;
                    }

                    if ((var7 == 0) && (var8 == 0)) {
                        var5.steeringSmoothed = RacingGame.um_b_229(var5.steeringSmoothed, 0, var4 << 2);
                        var5.steerHeldTime = 0;
                        var5.steerInput = 0;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var5.u_z_d_v) {
//#else
                    if (var5.u_z_d_f) {
//#endif
                        steerHoldTime = 0;
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (((var7 != 0) || (var8 != 0)) && var5.speed > RacerTuning.u_i_S_w) {
//#else
                        if (((var7 != 0) || (var8 != 0)) && var5.speed > RacerTuning.u_i_S_r) {
//#endif
                            if (((var7) != 0)) {
                                var5.steerInput = -1;
                                if (steerHoldTime <= 0) {
                                    steerHoldTime -= var4;
                                } else {
                                    steerHoldTime = 0;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var5.steeringSmoothed = RacingGame.um_b_229(var5.steeringSmoothed, -RacingGame.u_i_N, var4 << 3);
//#else
                                var5.steeringSmoothed = RacingGame.um_b_229(var5.steeringSmoothed, -RacingGame.u_i_O_l, var4 << 3);
//#endif
                            } else if (((var8) != 0)) {
                                var5.steerInput = 1;
                                if (steerHoldTime >= 0) {
                                    steerHoldTime += var4;
                                } else {
                                    steerHoldTime = 0;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var5.steeringSmoothed = RacingGame.um_b_229(var5.steeringSmoothed, RacingGame.u_i_N, var4 << 3);
//#else
                                var5.steeringSmoothed = RacingGame.um_b_229(var5.steeringSmoothed, RacingGame.u_i_O_l, var4 << 3);
//#endif
                            }

                            int var10 = var4;
                            RaceEntity var11 = var5;
                            var5.steerHeldTime += var10;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            if (var11.isOnGround()
                                && RacingGame.isSharpCurveAhead
                                && var11.steerHeldTime > driftStartDelay
                                && var11.speed >= var11.driftMinSpeed) {
//#else
                            if (var11.isOnGround() && RacingGame.isSharpCurveAhead && var11.steerHeldTime > k_i_bx && var11.speed >= var11.driftMinSpeed) {
//#endif
                                var8 = RacingGame.segmentCurve[var11.segmentIndex] > 0 ? -1 : (RacingGame.segmentCurve[var11.segmentIndex] < 0 ? 1 : 0);
                                if ((var11.steerInput >= 0 || var8 <= 0) && (var11.steerInput <= 0 || var8 >= 0) && var8 != 0) {
                                    int var12 = var11.steerInput < 0 ? -1 : 1;
                                    RaceEntity var13 = var11;
                                    if (var11.driftDirection == 0) {
                                        var13.driftDirection = var12;
                                        var13.isDriftEntering = true;
                                        RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_DEFAULT;
                                        var13.isDriftEndRequested = false;
                                        var13.isDriftRecovering = false;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                        driftSlipAngle = Math.abs(var13.headingAngle - var13.bodyAngle);
//#else
                                        k_i_bv = Math.abs(var13.headingAngle - var13.bodyAngle);
//#endif
                                        RaceEntity var14 = var13;
                                        int var15 = RacerTuning.DRIFT_TIME_HIGH_SPEED;
                                        int var16 = RacerTuning.DRIFT_TIME_LOW_SPEED;
                                        int var17 = RacerTuning.DRIFT_TIME_AT_HIGH_SPEED;
                                        int var18 = RacerTuning.DRIFT_TIME_AT_LOW_SPEED;
                                        if (var14.speed <= var16) {
//#if DEV_W910I_1MB
                                            u_i_C_v = var18;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                            u_i_B = var18;
//#elif DEV_W910I_600KB
                                            u_i_B_v = var18;
//#else
                                            u_i_C = var18;
//#endif
                                        } else if (var14.speed >= var15) {
//#if DEV_W910I_1MB
                                            u_i_C_v = var17;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                            u_i_B = var17;
//#elif DEV_W910I_600KB
                                            u_i_B_v = var17;
//#else
                                            u_i_C = var17;
//#endif
                                        } else {
//#if DEV_W910I_1MB
                                            u_i_C_v = var18 + (var14.speed - var16) * (var17 - var18) / (var15 - var16);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                            u_i_B = var18 + (var14.speed - var16) * (var17 - var18) / (var15 - var16);
//#elif DEV_W910I_600KB
                                            u_i_B_v = var18 + (var14.speed - var16) * (var17 - var18) / (var15 - var16);
//#else
                                            u_i_C = var18 + (var14.speed - var16) * (var17 - var18) / (var15 - var16);
//#endif
                                        }

//#if DEV_W910I_1MB
                                        if (!RacingGame.isRaceFinished && var13.k_i_aG != 32) {
                                            RacingGame.um_a_110(2, 24, false, 7);
//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                        if (!RacingGame.isRaceFinished && var13.powerState != 32) {
                                            RacingGame.um_a_110(2, 19, false, 7);
//#else
                                        if (!RacingGame.isRaceFinished && var13.powerState != 32) {
                                            RacingGame.um_a_110(2, 24, false, 7);
//#endif
                                        }
                                    }
                                }
                            }
                        } else {
                            steerHoldTime = 0;
                        }

                        if (GameEngine.um_b_225(2) || GameEngine.um_b_225(14)) {
                            boolean var19 = false;
                            if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep != 6) {
                                var19 = true;
                            }

                            RaceEntity var20;
                            boolean var21 = (var20 = getRacerAtPosition(RacingGame.playerRacer.getRankBehind())) != null && var20.isActive;
//#if DEV_W910I_1MB
                            if (!var19 && var21 && var5.u_i_L_v == -1 && var5.u_i_N_v == 4 && var5.racePosition != RacingGame.racers.length - 1) {
                                RacingGame.playerRacer.u_z_e_v = true;
                                RacingGame.playerRacer.u_z_f_v = false;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            if (!var19 && var21 && var5.u_i_K == -1 && var5.u_i_M == 4 && var5.racePosition != RacingGame.racers.length - 1) {
                                RacingGame.playerRacer.u_z_e = true;
                                RacingGame.playerRacer.u_z_f = false;
//#elif DEV_W910I_600KB
                            if (!var19 && var21 && var5.u_i_K_v == -1 && var5.u_i_M_v == 4 && var5.racePosition != RacingGame.racers.length - 1) {
                                RacingGame.playerRacer.u_z_e_v = true;
                                RacingGame.playerRacer.u_z_f_v = false;
//#else
                            if (!var19 && var21 && var5.u_i_L == -1 && var5.u_i_N == 4 && var5.racePosition != RacingGame.racers.length - 1) {
                                RacingGame.playerRacer.u_z_e = true;
                                RacingGame.playerRacer.u_z_f = false;
//#endif
                                RacingGame.maybeBoostCameraLag = 0;
//#if DEV_W910I_1MB
                                RacingGame.playerRacer.u_i_L_v = var20.racerId;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                RacingGame.playerRacer.u_i_K = var20.racerId;
//#elif DEV_W910I_600KB
                                RacingGame.playerRacer.u_i_K_v = var20.racerId;
//#else
                                RacingGame.playerRacer.u_i_L = var20.racerId;
//#endif
                            }
                        }

//#if DEV_W910I_1MB
                        if ((var6 || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.u_z_e_v && var5.heightAboveGround <= 0) {
                            k_j_a = System.currentTimeMillis();
                            k_i_bw += var4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if ((var6 || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.u_z_e && var5.heightAboveGround <= 0) {
                            lastBrakeTimeMs = System.currentTimeMillis();
                            brakeHeldTime += var4;
//#elif DEV_W910I_600KB
                        if ((var6 || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.u_z_e_v && var5.heightAboveGround <= 0) {
                            lastBrakeTimeMs = System.currentTimeMillis();
                            brakeHeldTime += var4;
//#else
                        if ((var6 || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.u_z_e && var5.heightAboveGround <= 0) {
                            k_j_a = System.currentTimeMillis();
                            k_i_bw += var4;
//#endif
                            if (var5.throttleMode != 1) {
//#if DEV_W910I_1MB
                                u_i_G_v = RacerTuning.BRAKE_SKID_TIME;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                u_i_F = RacerTuning.BRAKE_SKID_TIME;
//#elif DEV_W910I_600KB
                                u_i_F_v = RacerTuning.BRAKE_SKID_TIME;
//#else
                                u_i_G = RacerTuning.BRAKE_SKID_TIME;
//#endif
                                var5.throttleMode = 1;
                                if (GameEngine.um_c_258(16)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                    RacingGame.um_a_110(2, 18, false, 0);
//#else
                                    RacingGame.um_a_110(2, 23, false, 0);
//#endif
                                }
                            }

                            if (var5.speed <= RacingGame.MIN_PLAYER_SPEED) {
                                var5.isDriftEndRequested = true;
                            }
                        } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            brakeHeldTime = 0;
//#else
                            k_i_bw = 0;
//#endif
                            if (GameEngine.um_c_258(6)) {
                                boolean var22 = true;
                                int var23 = var5.currentGear;
                                RaceEntity var24 = var5;
                                int var25 = var5.gearTopSpeeds[var23] - var24.gearTopSpeeds[var23 - 1];
                                int var26 = var22
                                    ? var24.gearTopSpeeds[var23 - 1] + var25 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[var23 << 1] / 100
                                    : var24.gearTopSpeeds[var23 - 1] + var25 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[(var23 << 1) + 1] / 100;
//#if DEV_W910I_1MB
                                if (var5.jumpType == 0 && var5.k_i_aG != 32) {
                                    var5.jumpType = 5;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                if (var5.u_i_as == 0 && var5.powerState != 32) {
                                    var5.u_i_as = 5;
//#elif DEV_W910I_600KB
                                if (var5.u_i_as_v == 0 && var5.powerState != 32) {
                                    var5.u_i_as_v = 5;
//#else
                                if (var5.jumpType == 0 && var5.powerState != 32) {
                                    var5.jumpType = 5;
//#endif
                                }

                                if (var5.speed >= var26 && var5.currentGear < var5.gearTopSpeeds.length - 1) {
                                    var5.currentGear++;
                                }
                            }
                        }
                    }

                    if (RacingGame.startBoostCharge > 0 && (RacingGame.startBoostCharge -= var4) < 0) {
                        RacingGame.startBoostCharge = 0;
                    }

                    if (var2.isOnGround()) {
                        switch (var2.throttleMode) {
                            case 0:
                            case 3:
                                var2.targetSpeed = 0;
                                break;
                            case 1:
                                var2.targetSpeed = 0;
                                break;
                            case 2:
                            case 4:
                                var2.targetSpeed = var2.computeSurfaceTopSpeed();
                                if (var2.driftDirection != 0 && var2.targetSpeed < var2.speed) {
                                    var2.targetSpeed = var2.speed;
                                }
                        }
                    } else {
                        var2.targetSpeed = var2.speed;
                    }
                } else {
                    var2.targetSpeed = 0;
                }

                var4 = var1;
                RaceEntity var27 = var2;
                int var28 = var4;
                RaceEntity var29 = var2;
                int var30 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(var29.segmentIndex << 1) + 1]][8];
//#if DEV_W910I_1MB
                if (var29.u_i_z_v != 0 && var29.u_i_z_v != 3) {
                    var30 = RacingGame.findAngleForTan(var29.u_i_A_v, var29.segmentIndex, 5);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (var29.u_i_y != 0 && var29.u_i_y != 3) {
                    var30 = RacingGame.findAngleForTan(var29.u_i_z, var29.segmentIndex, 5);
//#elif DEV_W910I_600KB
                if (var29.u_i_y_v != 0 && var29.u_i_y_v != 3) {
                    var30 = RacingGame.findAngleForTan(var29.u_i_z_v, var29.segmentIndex, 5);
//#else
                if (var29.u_i_z != 0 && var29.u_i_z != 3) {
                    var30 = RacingGame.findAngleForTan(var29.u_i_A, var29.segmentIndex, 5);
//#endif
                }

                int var31 = GameEngine.fixedMultiply(var29.baseSteeringRate * (100 - var30) / 100 << 1, var28) >> 1;
                if (var27.driftDirection != 0) {
                    var31 <<= 1;
                }

                int var32 = var27.steerInput * var31;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                if (steerAssistState != 1 && steerAssistState != -1) {
                    if (Math.abs(steerAssistAngle) == 1) {
                        steerAssistAngle = 0;
//#else
                if (k_i_bA != 1 && k_i_bA != -1) {
                    if (Math.abs(k_i_by) == 1) {
                        k_i_by = 0;
//#endif
                    } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        steerAssistAngle >>= 1;
//#else
                        k_i_by >>= 1;
//#endif
                    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    steerAssistState = -3;
                    isSteerAssistActive = false;
//#else
                    k_i_bA = -3;
                    k_z_z = false;
//#endif
                } else {
                    var28 = var27.speed;
                    int var33 = var32;
                    int var34 = RacingGame.MIN_PLAYER_SPEED;
                    int var35 = RacingGame.STEER_GAIN_MID_SPEED;
                    int var36 = RacingGame.STEER_GAIN_HIGH_SPEED;
                    int var37 = RacingGame.STEERING_ASSIST_GAIN;
                    var30 = RacingGame.STEERING_ASSIST_GAIN;
                    if (var28 < var34) {
                        var30 = var37;
                    } else if (var28 < var35) {
                        var30 = lerpByRange(var28, var34, var35, var37, var37);
                    } else if (var28 >= var36) {
                        var30 = var30;
                    } else {
                        var30 = lerpByRange(var28, var35, var36, var37, var30);
                    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    steerAssistAngle = GameEngine.fixedToInt(var33 * var30);
                    if (Math.abs(steerAssistState) == 1) {
                        if (var27.steerInput != steerAssistState) {
                            steerAssistAngle = 0;
                            steerAssistState = -2;
//#else
                    k_i_by = GameEngine.fixedToInt(var33 * var30);
                    if (Math.abs(k_i_bA) == 1) {
                        if (var27.steerInput != k_i_bA) {
                            k_i_by = 0;
                            k_i_bA = -2;
//#endif
                        }
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    } else if (steerAssistState != -2) {
                        steerAssistState = var27.steerInput;
//#else
                    } else if (k_i_bA != -2) {
                        k_i_bA = var27.steerInput;
//#endif
                    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    isSteerAssistActive = true;
//#else
                    k_z_z = true;
//#endif
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                if (previousSteerAssistAngle != steerAssistAngle) {
                    previousSteerAssistAngle = steerAssistAngle;
//#else
                if (k_i_bz != k_i_by) {
                    k_i_bz = k_i_by;
//#endif
                }

//#if DEV_K850I_600KB
                label764: {
//#else
                label769: {
//#endif
                    if (var27.driftDirection == 0) {
                        int var38 = 0;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                        u_i_bF = GameEngine.FIXED_ONE;
                        u_i_bG = GameEngine.FIXED_ONE;
                        u_i_bH = GameEngine.FIXED_ONE;
//#elif DEV_W910I_600KB
                        u_i_bF_v = GameEngine.FIXED_ONE;
                        u_i_bG_v = GameEngine.FIXED_ONE;
                        u_i_bH_v = GameEngine.FIXED_ONE;
//#else
                        turnSpeedFactor = GameEngine.FIXED_ONE;
                        turnAccelFactor = GameEngine.FIXED_ONE;
                        turnDistanceFactor = GameEngine.FIXED_ONE;
//#endif
                        if (var32 == 0 || var27.speed == 0) {
                            var38 = var27.headingAngle - var27.bodyAngle;
                            var27.um_b_228(var27.bodyAngle + (var38 >> 1), RacingGame.MAX_HEADING_ANGLE);
//#if DEV_K850I_600KB
                            break label764;
//#else
                            break label769;
//#endif
                        }

                        var38 = var27.speed;
                        int var39 = var32;
                        var30 = RacingGame.MIN_PLAYER_SPEED;
                        int var40 = RacingGame.STEER_GAIN_MID_SPEED;
                        int var41 = RacingGame.STEER_GAIN_HIGH_SPEED;
                        int var42 = RacingGame.STEERING_GAIN;
                        int var43 = RacingGame.STEERING_GAIN;
                        if (var38 < var30) {
                            var4 = var42;
                        } else if (var38 < var40) {
                            var4 = lerpByRange(var38, var30, var40, var42, var42);
                        } else if (var38 >= var41) {
                            var4 = var43;
                        } else {
                            var4 = lerpByRange(var38, var40, var41, var42, var43);
                        }

                        var32 = GameEngine.fixedToInt(var39 * var4);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        if (var27.steerInput == steerAssistState) {
                            var32 += previousSteerAssistAngle;
//#else
                        if (var27.steerInput == k_i_bA) {
                            var32 += k_i_bz;
//#endif
                        }

                        var27.um_a_81(var27.headingAngle + var32, RacingGame.MAX_HEADING_ANGLE);
                        var27.um_b_228(var27.bodyAngle + var32, RacingGame.MAX_HEADING_ANGLE);
                    } else {
//#if DEV_W910I_1MB
                        u_i_C_v -= var4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        u_i_B -= var4;
//#elif DEV_W910I_600KB
                        u_i_B_v -= var4;
//#else
                        u_i_C -= var4;
//#endif
                        var28 = (var27.segmentIndex + 3) % RacingGame.segmentCount;
                        var30 = (var27.segmentIndex + 4) % RacingGame.segmentCount;
                        int var44 = (var27.segmentIndex + 5) % RacingGame.segmentCount;
                        int var45 = (var4 = RacingGame.segmentCurve[var28]) * 360 >> 11;
                        int var46 = (var4 = RacingGame.segmentCurve[var30]) * 360 >> 11;
                        int var47 = (var4 = RacingGame.segmentCurve[var44]) * 360 >> 11;
                        if (Math.abs(var45) < 2 && Math.abs(var46) < 2 && Math.abs(var47) < 2) {
                            var27.boostTimer = 4096;
                            var27.isDriftEndRequested = true;
                        }

                        if (var32 != 0) {
                            int var48;
                            if ((var27.driftDirection != -1 || var32 >= 0) && (var27.driftDirection != 1 || var32 <= 0)) {
                                var48 = RacerTuning.DRIFT_SLIP_GAIN_NEUTRAL_OR_COUNTER;
                            } else {
                                var48 = RacerTuning.DRIFT_SLIP_GAIN_STEER_INTO;
                            }

                            if (var27.driftDirection == -1) {
                                var48 = -var48;
                            }

                            var28 = GameEngine.fixedToInt(var32 * var48);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            driftSlipAngle += var28;
//#else
                            k_i_bv += var28;
//#endif
                            int var49 = RacerTuning.DRIFT_STEER_GAIN_LOW_SPEED_KMH;
                            int var50 = RacerTuning.DRIFT_STEER_GAIN_HIGH_SPEED_KMH;
                            int var51 = RacerTuning.DRIFT_STEER_GAIN_AT_HIGH_SPEED;
                            int var52 = RacerTuning.DRIFT_STEER_GAIN_AT_LOW_SPEED;
                            var45 = lerpByRange(var27.speed, var49, var50, var52, var51);
                            var32 = GameEngine.fixedToInt(var32 * var45);
                            var27.headingAngle += var32;
                            if (Math.abs(var27.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
                                var4 = var27.headingAngle - var27.bodyAngle;
                                var27.headingAngle = var27.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
                                var27.bodyAngle = var27.headingAngle - var4;
                            }
                        }

                        var4 = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
                        var32 = 60 * GameEngine.ANGLE_FULL_CIRCLE / 360;
                        int var53 = GameEngine.FIXED_ONE / 10;
                        var28 = GameEngine.FIXED_ONE / 2;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        int var54 = lerpByRange(driftSlipAngle, var4, var32, var53, var28);
//#else
                        int var54 = lerpByRange(k_i_bv, var4, var32, var53, var28);
//#endif
                        int var55 = RacerTuning.SLIP_SPEED_RANGE_LOW;
                        int var56 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
                        int var57 = RacerTuning.SLIP_SPEED_RANGE_LOW;
                        var45 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
                        if (var27.isDriftEntering) {
                            var4 = 0;
                            var44 = GameEngine.fixedToInt(var31 * RacerTuning.DRIFT_ENTRY_YAW_GAIN_AT_HIGH_SPEED);
                            var32 = var31;
                            var31 = var31 * 7 / 5;
                        } else {
                            var4 = -var31 / 5;
                            var44 = -var31 / 10;
                            var32 = GameEngine.fixedToInt(var31 * RacerTuning.DRIFT_YAW_GAIN_AT_HIGH_SPEED);
                            var31 = GameEngine.fixedToInt(var31 * RacerTuning.DRIFT_YAW_GAIN_AT_LOW_SPEED);
                        }

                        int var58 = lerpByRange(var27.speed, var55, var56, var4, var44);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        driftSlipAngle += var58;
//#else
                        k_i_bv += var58;
//#endif
                        int var59 = GameEngine.fixedToInt(lerpByRange(var27.speed, var57, var45, var31, var32) * var54);
                        if (var27.driftDirection == -1) {
                            var27.headingAngle -= var59;
                        } else {
                            var27.headingAngle += var59;
                        }

                        if (var27.isDriftEntering && var58 == 0) {
                            var27.isDriftEntering = false;
                        }

                        var4 = RacerTuning.MAX_DRIFT_SLIP_ANGLE;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        if (driftSlipAngle <= 0) {
                            driftSlipAngle = 0;
//#else
                        if (k_i_bv <= 0) {
                            k_i_bv = 0;
//#endif
                            var27.boostTimer = 4096;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        } else if (driftSlipAngle > var4) {
                            driftSlipAngle = var4;
//#else
                        } else if (k_i_bv > var4) {
                            k_i_bv = var4;
//#endif
                            var27.isDriftEntering = false;
                        }

                        if (var27.driftDirection == -1) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var27.bodyAngle = var27.headingAngle - driftSlipAngle;
//#else
                            var27.bodyAngle = var27.headingAngle - k_i_bv;
//#endif
                        } else {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var27.bodyAngle = var27.headingAngle + driftSlipAngle;
//#else
                            var27.bodyAngle = var27.headingAngle + k_i_bv;
//#endif
                        }
                    }

                    var28 = var27.bodyAngle - var27.headingAngle;
                    if (Math.abs(var27.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
                        var27.headingAngle = var27.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
                        var27.bodyAngle = var27.headingAngle + var28;
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2.um_g_312(var1);
                if (var2.u_z_q_v) {
                    var2.u_i_aO_v = RacerTuning.LANDING_CONTROL_LOCK_TIME;
//#elif DEV_K850I_600KB
                var2.um_g_313(var1);
                if (var2.u_z_q) {
                    var2.u_i_aO = RacerTuning.LANDING_CONTROL_LOCK_TIME;
//#else
                var2.um_g_311(var1);
                if (var2.u_z_q) {
                    var2.u_i_aO = RacerTuning.LANDING_CONTROL_LOCK_TIME;
//#endif
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                }

//#if DEV_W910I_1MB
                if (u_i_G_v > 0) {
                    u_i_G_v -= var1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (u_i_F > 0) {
                    u_i_F -= var1;
//#elif DEV_W910I_600KB
                if (u_i_F_v > 0) {
                    u_i_F_v -= var1;
//#else
                if (u_i_G > 0) {
                    u_i_G -= var1;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var2.driftDirection != 0 && (var2.isDriftEndRequested || var2.u_z_r_v)) {
//#else
                if (var2.driftDirection != 0 && (var2.isDriftEndRequested || var2.u_z_r)) {
//#endif
                    RacingGame.postDriftLeanDirection = var2.driftDirection;
                    var2.driftDirection = 0;
                    var2.isDriftEntering = false;
                    var2.isDriftEndRequested = false;
                    var2.isDriftRecovering = true;
                    RacingGame.postDriftLeanFrame = 0;
                    var2.steerHeldTime = 0;
                }

                if (var2.isDriftRecovering) {
                    RacingGame.postDriftLeanFrame++;
                    var2.bodyAngle = var2.bodyAngle + (RacingGame.segmentCurve[var2.segmentIndex] - var2.bodyAngle >> 2);
                    var2.headingAngle = var2.headingAngle + (RacingGame.segmentCurve[var2.segmentIndex] - var2.headingAngle >> 2);
                    var2.targetSpeed += 10;
                    var2.speed = var2.targetSpeed;
                    if (RacingGame.postDriftLeanFrame > 16) {
                        var2.bodyAngle = var2.headingAngle = RacingGame.segmentCurve[var2.segmentIndex];
//#if DEV_W910I_1MB
                        if (u_i_D_v == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (u_i_C == 0) {
//#elif DEV_W910I_600KB
                        if (u_i_C_v == 0) {
//#else
                        if (u_i_D == 0) {
//#endif
                            var2.isDriftRecovering = false;
                        }
                    }
                }

                var2.updateDustEmission(var1);
//#if DEV_W910I_1MB
                if (var2.u_i_z_v != 0 && var2.u_i_z_v != 3 && RacingGame.u_i_aB <= 0 && var2.speed > 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (var2.u_i_y != 0 && var2.u_i_y != 3 && RacingGame.u_i_aC_l <= 0 && var2.speed > 0) {
//#elif DEV_W910I_600KB
                if (var2.u_i_y_v != 0 && var2.u_i_y_v != 3 && RacingGame.u_i_aB <= 0 && var2.speed > 0) {
//#else
                if (var2.u_i_z != 0 && var2.u_i_z != 3 && RacingGame.u_i_aC_l <= 0 && var2.speed > 0) {
//#endif
                    RaceEntity var60 = var2;
                    var4 = 0;
//#if DEV_W910I_1MB
                    if (var60.u_i_z_v != 0 && var60.u_i_z_v != 3) {
                        var4 = RacingGame.findAngleForTan(var60.u_i_A_v, var60.segmentIndex, 11);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var60.u_i_y != 0 && var60.u_i_y != 3) {
                        var4 = RacingGame.findAngleForTan(var60.u_i_z, var60.segmentIndex, 11);
//#elif DEV_W910I_600KB
                    if (var60.u_i_y_v != 0 && var60.u_i_y_v != 3) {
                        var4 = RacingGame.findAngleForTan(var60.u_i_z_v, var60.segmentIndex, 11);
//#else
                    if (var60.u_i_z != 0 && var60.u_i_z != 3) {
                        var4 = RacingGame.findAngleForTan(var60.u_i_A, var60.segmentIndex, 11);
//#endif
                    }

                    if (var4 != 0) {
                        RacingGame.um_a_86(RacingGame.SHAKE_DURATION_LIGHT, 0, 1, 1);
                    }
                }
            }

            if (!RacingGame.isRaceFinished && this.segmentIndex != this.previousSegmentIndex && (var0 = RacingGame.um_a_79(this.segmentIndex, this.lap)) >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_q[this.racerId], true);
//#else
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_s[this.racerId], true);
//#endif
            }

            lastKnownSegment = this.segmentIndex;
            lastKnownLateral = this.lateralPosition;
            lastKnownProgress = this.segmentProgress;
            speedDelta = this.speed - this.previousSpeed;
        } else if (this.entityKind == 1) {
            int var61 = var0;
            RaceEntity var62 = this;
            if (this.isActive) {
                if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep > 6) {
//#if DEV_W910I_1MB
                    if (RacingGame.playerRacer.u_z_e_v) {
                        RacingGame.playerRacer.u_i_K_v = 100 << 12;
                        RacingGame.playerRacer.u_z_e_v = false;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (RacingGame.playerRacer.u_z_e) {
                        RacingGame.playerRacer.u_i_J = 100 << 12;
                        RacingGame.playerRacer.u_z_e = false;
//#elif DEV_W910I_600KB
                    if (RacingGame.playerRacer.u_z_e_v) {
                        RacingGame.playerRacer.u_i_J_v = 100 << 12;
                        RacingGame.playerRacer.u_z_e_v = false;
//#else
                    if (RacingGame.playerRacer.u_z_e) {
                        RacingGame.playerRacer.u_i_K = 100 << 12;
                        RacingGame.playerRacer.u_z_e = false;
//#endif
                    }

                    var62.isActive = false;
                } else {
//#if DEV_W910I_1MB
                    if ((RacingGame.playerRacer.u_z_e_v || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                        && var62.racerId == RacingGame.playerRacer.u_i_L_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if ((RacingGame.playerRacer.u_z_e || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                        && var62.racerId == RacingGame.playerRacer.u_i_K) {
//#elif DEV_W910I_600KB
                    if ((RacingGame.playerRacer.u_z_e_v || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                        && var62.racerId == RacingGame.playerRacer.u_i_K_v) {
//#else
                    if ((RacingGame.playerRacer.u_z_e || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                        && var62.racerId == RacingGame.playerRacer.u_i_L) {
//#endif
                        var62.previousSegmentIndex = var62.segmentIndex = (RacingGame.segmentCount + RacingGame.playerRacer.segmentIndex - 3)
                            % RacingGame.segmentCount;
                        var62.speed = RacingGame.playerRacer.speed;
                        if (RacingGame.playerRacer.segmentIndex - 3 >= 0) {
                            var62.previousLap = var62.lap = RacingGame.playerRacer.lap;
                        }

                        var62.segmentProgress = RacingGame.playerRacer.segmentProgress + 512;
                        var62.lateralPosition = 0;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep >= 4 && !RacingGame.playerRacer.u_z_e_v) {
//#else
                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep >= 4 && !RacingGame.playerRacer.u_z_e) {
//#endif
                        var62.segmentIndex = (RacingGame.playerRacer.segmentIndex + 6) % RacingGame.segmentCount;
                        var62.segmentProgress = RacingGame.playerRacer.segmentProgress;
                        var62.lateralPosition = RacingGame.playerRacer.lateralPosition;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var62.u_z_d_v) {
                        var62.u_i_aR_v++;
                        if (var62.u_i_aR_v == 20) {
//#else
                    if (var62.u_z_d_f) {
                        var62.u_i_aR++;
                        if (var62.u_i_aR == 20) {
//#endif
                            int var63 = var62.segmentIndex;

                            while (RacingGame.segmentRoadsideImage[(++var63 << 1) + 1] == 6) {
                            }

                            var62.segmentIndex = var63;
                            var62.speed = 0;
                            var62.targetSpeed = 0;
                            var62.headingAngle = 0;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                            var62.lateralPosition = var62.respawnValue;
//#else
                            var62.lateralPosition = var62.k_i_aQ;
//#endif
                            byte var64 = 1;
                            var62.aiPaceMode = var64;
//#if DEV_W910I_1MB
                            var62.u_z_d_v = false;
                            var62.um_j_333();
                            var62.k_z_q = true;
//#elif DEV_K800I_600KB
                            var62.u_z_d_f = false;
                            var62.um_j_332();
                            var62.isRespawning = true;
//#elif DEV_W910I_600KB
                            var62.u_z_d_v = false;
                            var62.um_j_333();
                            var62.isRespawning = true;
//#elif DEV_K850I_600KB
                            var62.u_z_d_f = false;
                            var62.um_j_334();
                            var62.isRespawning = true;
//#else
                            var62.u_z_d_f = false;
                            var62.um_j_332();
                            var62.k_z_q = true;
//#endif
                        }
                    }

                    if (RacingGame.isRaceFinished) {
                        var62.speed = var62.targetSpeed = RacingGame.playerRacer.speed;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var62.um_g_312(var61);
                    } else if (var62.u_z_r_v) {
                        var62.um_g_312(var61);
//#elif DEV_K850I_600KB
                        var62.um_g_313(var61);
                    } else if (var62.u_z_r) {
                        var62.um_g_313(var61);
//#else
                        var62.um_g_311(var61);
                    } else if (var62.u_z_r) {
                        var62.um_g_311(var61);
//#endif
                    } else {
                        while (var62.currentGear < var62.gearTopSpeeds.length - 1 && var62.speed >= var62.gearTopSpeeds[var62.currentGear]) {
                            var62.currentGear++;
                        }

                        while (var62.currentGear > 1 && var62.speed < var62.gearTopSpeeds[var62.currentGear - 1]) {
                            var62.currentGear--;
                        }

                        int var65 = var62.computeSurfaceTopSpeed();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var62.targetSpeed = var62.u_i_aY_v * var65 / 100;
//#else
                        var62.targetSpeed = var62.u_i_aY * var65 / 100;
//#endif
                        RaceEntity var66 = var62;
                        if (var62.isActive
//#if DEV_W910I_1MB
                            && !var66.u_z_r_v
                            && !var66.k_z_q
                            && !var66.u_z_d_v
                            && var66.u_i_B_v != 16384
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            && !var66.u_z_r
                            && !var66.isRespawning
                            && !var66.u_z_d_f
                            && var66.u_i_A != 16384
//#elif DEV_W910I_600KB
                            && !var66.u_z_r_v
                            && !var66.isRespawning
                            && !var66.u_z_d_v
                            && var66.u_i_A_v != 16384
//#else
                            && !var66.u_z_r
                            && !var66.k_z_q
                            && !var66.u_z_d_f
                            && var66.u_i_B != 16384
//#endif
                            && var66.heightAboveGround <= 0
//#if DEV_W910I_1MB
                            && var66.jumpType == 0) {
                            if (var66.u_i_aN_v != -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            && var66.u_i_as == 0) {
                            if (var66.u_i_aN != -1) {
//#elif DEV_W910I_600KB
                            && var66.u_i_as_v == 0) {
                            if (var66.u_i_aN_v != -1) {
//#else
                            && var66.jumpType == 0) {
                            if (var66.u_i_aN != -1) {
//#endif
                                var66.targetSpeed = var66.speed;
                            }

                            RaceEntity var67 = RacingGame.playerRacer;
                            RaceEntity[] var68 = RacingGame.racers;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (!var67.u_z_e_v) {
//#else
                            if (!var67.u_z_e) {
//#endif
                                int var69 = var67.getTopSpeed();
                                int var70 = var67.getTopSpeed();
                                int var71 = var67.speed;
                                if (var67.speed > var69) {
                                    var71 = var69;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var72 = var66.um_a_177(var67);
//#else
                                int var72 = var66.um_a_134(var67);
//#endif
                                int var73 = GameEngine.FIXED_ONE * (var68.length - var66.racePosition) / var68.length;
                                var71 = RacingGame.um_b_229((var71 << 1) / 3, var71, var73);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var74 = RacingGame.um_b_229(-2, 8, GameEngine.FIXED_ONE * RacingGame.u_i_ax / 100);
//#else
                                int var74 = RacingGame.um_b_229(-2, 8, GameEngine.FIXED_ONE * RacingGame.u_i_ay_l / 100);
//#endif
                                byte var75 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var67.u_z_r_v || var67.speed > var67.targetSpeed) {
//#else
                                if (var67.u_z_r || var67.speed > var67.targetSpeed) {
//#endif
                                    var75 = 10;
                                }

                                short var76 = RacingGame.menuSelections[18];
                                int var77;
                                byte var78;
                                if ((var77 = var67.lap - 1 < 0 ? 0 : (var67.lap - 1) * RacingGame.segmentCount + var67.segmentIndex) <= 20) {
                                    var78 = 0;
                                } else if (var77 <= RacingGame.totalSegments / 3) {
                                    var78 = 1;
                                } else if (var77 <= (RacingGame.totalSegments << 1) / 3) {
                                    var78 = 2;
                                } else {
                                    var78 = 3;
                                }

                                if (var67.lap - 1 < 0) {
                                    var78 = 0;
                                }

                                byte var79;
                                if (var78 == 3) {
                                    var79 = 0;
                                } else if (var78 == 2) {
                                    var79 = 1;
                                } else {
                                    var79 = 3;
                                }

                                if (var67.racePosition <= var79) {
                                    if (var66.racePosition > var67.racePosition) {
                                        byte var80 = 4;
                                        var66.aiPaceMode = var80;
                                        if (var72 < -8192) {
                                            var80 = 3;
                                            var66.aiPaceMode = var80;
                                            if (var72 < -6144 && var67.segmentIndex > 6 && var66.racePosition == var67.racePosition + 1) {
                                                var66.segmentIndex = var67.segmentIndex - 4;
                                                var66.lap = var67.lap;
                                            }
                                        }
                                    } else {
                                        switch (var76) {
                                            case 0:
                                            case 1:
                                                byte var81 = 2;
                                                var66.aiPaceMode = var81;
                                                break;
                                            case 2:
                                                byte var82 = 4;
                                                var66.aiPaceMode = var82;
                                        }
                                    }
                                }

                                boolean var83;
                                if ((var83 = var72 < -1024 * RacingGame.segmentCount / 2) && var67.segmentIndex > 6) {
                                    var66.segmentIndex = var67.segmentIndex - 4;
                                    var66.lap = var67.lap;
                                }

                                if (var78 == 3) {
//#if DEV_K850I_600KB
                                    label959: {
//#else
                                    label964: {
//#endif
                                        switch (var76) {
                                            case 0:
                                                if (var66.racePosition <= var67.racePosition) {
                                                    byte var84 = 2;
                                                    var66.aiPaceMode = var84;
//#if DEV_K850I_600KB
                                                    break label959;
//#else
                                                    break label964;
//#endif
                                                }

                                                if (var66.aiPaceMode != 3) {
//#if DEV_K850I_600KB
                                                    break label959;
//#else
                                                    break label964;
//#endif
                                                }
                                                break;
                                            case 1:
                                                if (var66.racePosition <= var67.racePosition) {
                                                    byte var85 = 4;
                                                    var66.aiPaceMode = var85;
//#if DEV_K850I_600KB
                                                    break label959;
//#else
                                                    break label964;
//#endif
                                                }

                                                if (var66.aiPaceMode != 3) {
//#if DEV_K850I_600KB
                                                    break label959;
//#else
                                                    break label964;
//#endif
                                                }
                                                break;
                                            case 2:
                                                if (var66.racePosition > var67.racePosition) {
                                                    byte var86 = 3;
                                                    var66.aiPaceMode = var86;
//#if DEV_K850I_600KB
                                                    break label959;
//#else
                                                    break label964;
//#endif
                                                }
                                                break;
                                            default:
//#if DEV_K850I_600KB
                                                break label959;
//#else
                                                break label964;
//#endif
                                        }

                                        byte var87 = 4;
                                        var66.aiPaceMode = var87;
                                    }

                                    if (RacingGame.segmentCount - var67.segmentIndex <= 50 && var66.aiPaceMode == 3) {
                                        byte var88 = 4;
                                        var66.aiPaceMode = var88;
                                    }
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var66.racePosition > RacingGame.playerRacer.racePosition && var67.u_z_e_v) {
//#else
                                if (var66.racePosition > RacingGame.playerRacer.racePosition && var67.u_z_e) {
//#endif
                                    byte var89 = 2;
                                    var66.aiPaceMode = var89;
                                }

                                switch (var66.aiPaceMode) {
                                    case 1:
                                        var73 = RacingGame.um_b_229(90, 100, var73);
                                        var66.targetSpeed = var71 * var73 / 100;
                                        if (var66.targetSpeed <= var70 * 20 / 100) {
                                            var66.targetSpeed = var70 * 20 / 100;
                                        }

                                        var66.throttleMode = 2;
                                        break;
                                    case 2:
                                        var73 = RacingGame.um_b_229(85, 90, var73) + var74;
                                        var66.targetSpeed = var71 * (var73 - var75) / 100;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                        if (var66.targetSpeed < u_i_ap / 2) {
                                            var66.targetSpeed = u_i_ap / 2;
//#elif DEV_W910I_600KB
                                        if (var66.targetSpeed < u_i_ap_v / 2) {
                                            var66.targetSpeed = u_i_ap_v / 2;
//#else
                                        if (var66.targetSpeed < aiSlowMinSpeed / 2) {
                                            var66.targetSpeed = aiSlowMinSpeed / 2;
//#endif
                                        }

                                        var66.throttleMode = 2;
                                        var66.speed = var66.targetSpeed;
                                        break;
                                    case 3:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        if (!var67.u_z_r_v) {
//#else
                                        if (!var67.u_z_r) {
//#endif
                                            if (var72 > 1024) {
                                                var73 = RacingGame.um_b_229(95, 100, var73) + var74;
                                                var66.targetSpeed = var71 * (var73 - var75) / 100;
                                            } else {
                                                var73 = RacingGame.um_b_229(100, 105, var73) + var74;
                                                var66.targetSpeed = var71 * (var73 - var75) / 100;
                                            }
                                        } else {
                                            var66.targetSpeed = var70;
                                        }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                                        if (var66.targetSpeed < u_i_ar) {
                                            var66.targetSpeed = u_i_ar;
//#elif DEV_W910I_600KB
                                        if (var66.targetSpeed < u_i_ar_v) {
                                            var66.targetSpeed = u_i_ar_v;
//#else
                                        if (var66.targetSpeed < aiCatchUpMinSpeed) {
                                            var66.targetSpeed = aiCatchUpMinSpeed;
//#endif
                                        }

                                        if (var66.targetSpeed < var70) {
                                            var66.targetSpeed = var70;
                                        }

                                        var66.throttleMode = 2;
                                        var66.speed = var66.targetSpeed;
                                        if (var72 > 0 || var66.racePosition < var67.racePosition) {
                                            byte var90 = 2;
                                            var66.aiPaceMode = var90;
                                            var66.targetSpeed >>= 1;
                                        }
                                        break;
                                    case 4:
                                        var66.throttleMode = 2;
                                        var73 = RacingGame.um_b_229(95, 100, var73) + var74;
                                        var66.targetSpeed = var71 * (var73 - var75) / 100;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                        if (var66.targetSpeed < u_i_aq) {
                                            var66.targetSpeed = u_i_aq;
//#elif DEV_W910I_600KB
                                        if (var66.targetSpeed < u_i_aq_v) {
                                            var66.targetSpeed = u_i_aq_v;
//#else
                                        if (var66.targetSpeed < aiFastMinSpeed) {
                                            var66.targetSpeed = aiFastMinSpeed;
//#endif
                                        }

                                        if (var66.targetSpeed > var70) {
                                            var66.targetSpeed = var70;
                                        }
                                }
                            }
                        }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                        var62.u_z_z = false;
//#elif DEV_W910I_600KB
                        var62.u_z_z_v = false;
//#else
                        var62.maybeIsBlockedByPlayer = false;
//#endif
                        byte var91 = 100;
                        var66 = var62;
                        byte var92 = 15;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var66.u_i_aN_v = -1;
//#else
                        var66.u_i_aN = -1;
//#endif
                        RaceEntity var93 = var66;
                        var91 = -1;
                        int var94 = 5120;
                        int var95 = 0;
                        RaceEntity var96;
                        if ((var96 = getRacerAtPosition(var93.racePosition - 1)) != null) {
                            byte var97;
                            RaceEntity var98 = var96;
                            RaceEntity var99 = var93;
                            var97 = -1;
//#if DEV_K850I_600KB
                            label931:
//#else
                            label936:
//#endif
                            if (var99.testRacerCollision(var98, true)) {
                                if (var98.previousLateralPosition >= var98.lateralPosition) {
                                    if (var98.previousLateralPosition > var98.lateralPosition) {
                                        var97 = 1;
//#if DEV_K850I_600KB
                                        break label931;
//#else
                                        break label936;
//#endif
                                    }

                                    if (var99.lateralPosition > var98.lateralPosition) {
                                        var97 = 1;
//#if DEV_K850I_600KB
                                        break label931;
//#else
                                        break label936;
//#endif
                                    }
                                }

                                var97 = 0;
                            }

                            byte var100 = var97;
                            int var101;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (var97 != -1 && (var101 = Math.abs(var93.um_a_177(var96))) < 5120 && var101 > 0) {
//#else
                            if (var97 != -1 && (var101 = Math.abs(var93.um_a_134(var96))) < 5120 && var101 > 0) {
//#endif
                                var91 = var100;
                                var94 = var101;
                                var95 = var96.speed;
                                if (var93.entityKind == 1 && var96.entityKind == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                    var93.u_z_z = true;
//#elif DEV_W910I_600KB
                                    var93.u_z_z_v = true;
//#else
                                    var93.maybeIsBlockedByPlayer = true;
//#endif
                                }
                            }
                        }

                        if (var94 < 512 && var93.speed > var95 && var96.entityKind != 0) {
                            var91 = 2;
                        }

                        byte var102 = var91;
                        if (var91 != -1) {
//#if DEV_W910I_1MB
                            var66.aiTargetLateral = -1;
                            var66.u_i_aN_v = var102;
                            var66.u_i_aM_v = var66.segmentIndex;
                            if (var66.u_i_aN_v == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            var66.u_i_bE = -1;
                            var66.u_i_aN = var102;
                            var66.u_i_aM = var66.segmentIndex;
                            if (var66.u_i_aN == 0) {
//#elif DEV_W910I_600KB
                            var66.u_i_bE_v = -1;
                            var66.u_i_aN_v = var102;
                            var66.u_i_aM_v = var66.segmentIndex;
                            if (var66.u_i_aN_v == 0) {
//#else
                            var66.aiTargetLateral = -1;
                            var66.u_i_aN = var102;
                            var66.u_i_aM = var66.segmentIndex;
                            if (var66.u_i_aN == 0) {
//#endif
                                int var103 = RacingGame.laneWidth / 10;
                                var66.lateralPosition -= 25;
                                if (var66.lateralPosition < RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var103) {
                                    var66.lateralPosition = RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var103;
                                } else if (var66.lateralPosition > RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var103) {
                                    var66.lateralPosition = RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var103;
                                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var66.u_i_aN_v == 1) {
//#else
                            } else if (var66.u_i_aN == 1) {
//#endif
                                int var104 = RacingGame.laneWidth / 10;
                                var66.lateralPosition += 25;
                                if (var66.lateralPosition < RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var104) {
                                    var66.lateralPosition = RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var104;
                                } else if (var66.lateralPosition > RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var104) {
                                    var66.lateralPosition = RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var104;
                                }
                            }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                            if (var66.u_z_z) {
//#elif DEV_W910I_600KB
                            if (var66.u_z_z_v) {
//#else
                            if (var66.maybeIsBlockedByPlayer) {
//#endif
                                var66.speed = var66.speed - RacingGame.kmhToFixedMetersPerSecond(50);
                            }
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (var66.segmentIndex < var66.u_i_aM_v) {
                                var66.u_i_aN_v = -1;
                                if (var66.u_i_aM_v == var66.segmentIndex + 1) {
//#else
                            if (var66.segmentIndex < var66.u_i_aM) {
                                var66.u_i_aN = -1;
                                if (var66.u_i_aM == var66.segmentIndex + 1) {
//#endif
                                    var92 = 20;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var66.u_i_aN_v == -1) {
                                    var66.u_i_aN_v = 3;
//#else
                                if (var66.u_i_aN == -1) {
                                    var66.u_i_aN = 3;
//#endif
                                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var66.segmentIndex > var66.u_i_aM_v || var66.segmentIndex == 0) {
                                var66.u_i_aN_v = -1;
//#else
                            } else if (var66.segmentIndex > var66.u_i_aM || var66.segmentIndex == 0) {
                                var66.u_i_aN = -1;
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (var66.u_i_aN_v == 0) {
//#else
                            if (var66.u_i_aN == 0) {
//#endif
                                int var105 = RacingGame.laneWidth / 10;
                                var66.lateralPosition -= var92;
                                if (var66.lateralPosition < RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var105) {
                                    var66.lateralPosition = RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var105;
                                } else if (var66.lateralPosition > RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var105) {
                                    var66.lateralPosition = RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var105;
                                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var66.u_i_aN_v == 1) {
//#else
                            } else if (var66.u_i_aN == 1) {
//#endif
                                int var106 = RacingGame.laneWidth / 10;
                                var66.lateralPosition += var92;
                                if (var66.lateralPosition < RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var106) {
                                    var66.lateralPosition = RacingGame.getLeftLaneBlockEdge(var66.segmentIndex) + var106;
                                } else if (var66.lateralPosition > RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var106) {
                                    var66.lateralPosition = RacingGame.getRightLaneBlockEdge(var66.segmentIndex) - var106;
                                }
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (var66.u_i_aN_v == -1) {
                                var66.u_i_aM_v = -1;
//#else
                            if (var66.u_i_aN == -1) {
                                var66.u_i_aM = -1;
//#endif
                            }
                        }

//#if DEV_W910I_1MB
                        var62.um_g_312(var61);
                        label889:
                        if (!var62.k_z_q) {
                            if (var62.aiTargetLateral != -1) {
//#elif DEV_K800I_600KB
                        var62.um_g_311(var61);
                        label889:
                        if (!var62.isRespawning) {
                            if (var62.u_i_bE != -1) {
//#elif DEV_W910I_600KB
                        var62.um_g_312(var61);
                        label889:
                        if (!var62.isRespawning) {
                            if (var62.u_i_bE_v != -1) {
//#elif DEV_K850I_600KB
                        var62.um_g_313(var61);
                        label884:
                        if (!var62.isRespawning) {
                            if (var62.u_i_bE != -1) {
//#else
                        var62.um_g_311(var61);
                        label889:
                        if (!var62.k_z_q) {
                            if (var62.aiTargetLateral != -1) {
//#endif
                                var61 = 25 * var62.speed / var62.getTopSpeed() << 2;
//#if DEV_K800I_600KB
                                if (var62.lateralPosition < var62.u_i_bE) {
                                    var62.lateralPosition = Math.min(var62.u_i_bE, var62.lateralPosition + var61);
                                    break label889;
//#elif DEV_W910I_600KB
                                if (var62.lateralPosition < var62.u_i_bE_v) {
                                    var62.lateralPosition = Math.min(var62.u_i_bE_v, var62.lateralPosition + var61);
                                    break label889;
//#elif DEV_K850I_600KB
                                if (var62.lateralPosition < var62.u_i_bE) {
                                    var62.lateralPosition = Math.min(var62.u_i_bE, var62.lateralPosition + var61);
                                    break label884;
//#else
                                if (var62.lateralPosition < var62.aiTargetLateral) {
                                    var62.lateralPosition = Math.min(var62.aiTargetLateral, var62.lateralPosition + var61);
                                    break label889;
//#endif
                                }

//#if DEV_K800I_600KB
                                if (var62.lateralPosition > var62.u_i_bE) {
                                    var62.lateralPosition = Math.max(var62.u_i_bE, var62.lateralPosition - var61);
                                    break label889;
//#elif DEV_W910I_600KB
                                if (var62.lateralPosition > var62.u_i_bE_v) {
                                    var62.lateralPosition = Math.max(var62.u_i_bE_v, var62.lateralPosition - var61);
                                    break label889;
//#elif DEV_K850I_600KB
                                if (var62.lateralPosition > var62.u_i_bE) {
                                    var62.lateralPosition = Math.max(var62.u_i_bE, var62.lateralPosition - var61);
                                    break label884;
//#else
                                if (var62.lateralPosition > var62.aiTargetLateral) {
                                    var62.lateralPosition = Math.max(var62.aiTargetLateral, var62.lateralPosition - var61);
                                    break label889;
//#endif
                                }
                            } else {
                                var66 = var62;
//#if DEV_W910I_1MB
                                if (RacingGame.u_z_a) {
                                    var66.aiTargetLateral = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                if (RacingGame.u_z_a_l) {
                                    var66.u_i_bE = -1;
//#elif DEV_W910I_600KB
                                if (RacingGame.u_z_a) {
                                    var66.u_i_bE_v = -1;
//#else
                                if (RacingGame.u_z_a_l) {
                                    var66.aiTargetLateral = -1;
//#endif

//#if DEV_W910I_1MB
                                    for (int var107 = 0; var107 < RacingGame.u_ai_b.length; var107++) {
                                        if (RacingGame.u_ai_b[var107] != -99999) {
                                            if (RacingGame.u_ai_b[var107] != -9999) {
                                                var66.aiTargetLateral = RacingGame.u_ai_b[var107];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                    for (int var107 = 0; var107 < RacingGame.u_ai_d_l.length; var107++) {
                                        if (RacingGame.u_ai_d_l[var107] != -99999) {
                                            if (RacingGame.u_ai_d_l[var107] != -9999) {
                                                var66.u_i_bE = RacingGame.u_ai_d_l[var107];
//#elif DEV_W910I_600KB
                                    for (int var107 = 0; var107 < RacingGame.u_ai_b.length; var107++) {
                                        if (RacingGame.u_ai_b[var107] != -99999) {
                                            if (RacingGame.u_ai_b[var107] != -9999) {
                                                var66.u_i_bE_v = RacingGame.u_ai_b[var107];
//#else
                                    for (int var107 = 0; var107 < RacingGame.u_ai_d_l.length; var107++) {
                                        if (RacingGame.u_ai_d_l[var107] != -99999) {
                                            if (RacingGame.u_ai_d_l[var107] != -9999) {
                                                var66.aiTargetLateral = RacingGame.u_ai_d_l[var107];
//#endif
                                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            RacingGame.u_ai_b[var107] = -99999;
//#else
                                            RacingGame.u_ai_d_l[var107] = -99999;
//#endif
                                            break;
                                        }
                                    }
                                }
                            }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                            if (!var62.u_z_z) {
                                if (!var62.u_z_y
//#elif DEV_W910I_600KB
                            if (!var62.u_z_z_v) {
                                if (!var62.u_z_y_v
//#else
                            if (!var62.maybeIsBlockedByPlayer) {
                                if (!var62.maybeIsCuttingCorner
//#endif
                                    && RacingGame.segmentCurve[var62.segmentIndex] != 0
                                    && RacingGame.segmentCurve[RacingGame.previousSegment(var62.segmentIndex)] == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                    var62.u_z_y = GameEngine.randomRange(0, 100) < 10;
                                } else if (var62.u_z_y
//#elif DEV_W910I_600KB
                                    var62.u_z_y_v = GameEngine.randomRange(0, 100) < 10;
                                } else if (var62.u_z_y_v
//#else
                                    var62.maybeIsCuttingCorner = GameEngine.randomRange(0, 100) < 10;
                                } else if (var62.maybeIsCuttingCorner
//#endif
                                    && RacingGame.segmentCurve[var62.segmentIndex] == 0
                                    && RacingGame.segmentCurve[RacingGame.previousSegment(var62.segmentIndex)] != 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                                    var62.u_z_y = false;
                                } else if (var62.u_z_y) {
//#elif DEV_W910I_600KB
                                    var62.u_z_y_v = false;
                                } else if (var62.u_z_y_v) {
//#else
                                    var62.maybeIsCuttingCorner = false;
                                } else if (var62.maybeIsCuttingCorner) {
//#endif
                                    var61 = 25 * var62.speed / var62.getTopSpeed();
                                    var65 = var62.hitboxWidths[5];
                                    if (RacingGame.segmentCurve[var62.segmentIndex] > 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                        int var108 = RacingGame.getRightRoadEdge(var62.segmentIndex) - (var65 << 1);
//#else
                                        int var108 = RacingGame.um_s_371(var62.segmentIndex) - (var65 << 1);
//#endif
                                        int var109 = RacingGame.roadHalfWidth - (var65 << 1);
                                        var108 = var108 < var109 ? var108 : var109;
                                        if (var62.lateralPosition < var108) {
                                            var62.lateralPosition += var61 << 1;
                                        }
                                    } else if (RacingGame.segmentCurve[var62.segmentIndex] < 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                                        int var110 = RacingGame.getLeftRoadEdge(var62.segmentIndex) + (var65 << 1);
//#else
                                        int var110 = RacingGame.um_r_368(var62.segmentIndex) + (var65 << 1);
//#endif
                                        int var111 = -RacingGame.roadHalfWidth + (var65 << 1);
                                        var110 = var110 > var111 ? var110 : var111;
                                        if (var62.lateralPosition > var110) {
                                            var62.lateralPosition -= var61 << 1;
                                        }
                                    }
                                }

                                var61 = RacingGame.getLeftLaneBlockEdge(var62.segmentIndex) + 100;
                                var65 = RacingGame.getRightLaneBlockEdge(var62.segmentIndex) - 100;
                                if (var62.lateralPosition < var61) {
                                    var62.lateralPosition = var61;
                                }

                                if (var62.lateralPosition > var65) {
                                    var62.lateralPosition = var65;
                                }
                            }
                        }
                    }
                }
            }

            if (RacingGame.selectedEventCategory == 6) {
                return;
            }

//#if DEV_W910I_1MB
            if (!this.u_z_r_v && RacingGame.playerRacer.k_i_aG != 4 && this.k_i_aG != 4) {
//#elif DEV_W910I_600KB
            if (!this.u_z_r_v && RacingGame.playerRacer.powerState != 4 && this.powerState != 4) {
//#else
            if (!this.u_z_r && RacingGame.playerRacer.powerState != 4 && this.powerState != 4) {
//#endif
                if (this.testRacerCollision(RacingGame.playerRacer, false)) {
//#if DEV_W910I_1MB
                    if ((RacingGame.playerRacer.k_i_aG == 2048 || RacingGame.playerRacer.k_i_aG == 1 || RacingGame.playerRacer.k_i_aG == 32)
                        && this.k_i_aG != 1
                        && this.k_i_aG != 32) {
//#else
                    if ((RacingGame.playerRacer.powerState == 2048 || RacingGame.playerRacer.powerState == 1 || RacingGame.playerRacer.powerState == 32)
                        && this.powerState != 1
                        && this.powerState != 32) {
//#endif
                        this.applyHit(16384, this.speed, null);
                    }

//#if DEV_W910I_1MB
                    if ((this.k_i_aG == 2048 || this.k_i_aG == 1 || this.k_i_aG == 32)
                        && RacingGame.playerRacer.k_i_aG == 2048
                        && RacingGame.playerRacer.k_i_aG != 1
                        && RacingGame.playerRacer.k_i_aG != 32) {
//#else
                    if ((this.powerState == 2048 || this.powerState == 1 || this.powerState == 32)
                        && RacingGame.playerRacer.powerState == 2048
                        && RacingGame.playerRacer.powerState != 1
                        && RacingGame.playerRacer.powerState != 32) {
//#endif
                        RacingGame.playerRacer.applyHit(16384, RacingGame.playerRacer.speed, null);
                    }

//#if DEV_W910I_1MB
                    if (RacingGame.playerRacer.racePosition > this.racePosition && RacingGame.playerRacer.u_i_N_v != -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (RacingGame.playerRacer.racePosition > this.racePosition && RacingGame.playerRacer.u_i_M != -1) {
//#elif DEV_W910I_600KB
                    if (RacingGame.playerRacer.racePosition > this.racePosition && RacingGame.playerRacer.u_i_M_v != -1) {
//#else
                    if (RacingGame.playerRacer.racePosition > this.racePosition && RacingGame.playerRacer.u_i_N != -1) {
//#endif
                        this.applyHit(16384, this.speed, null);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.playerRacer.consumeTrailingItem(true);
//#else
                        RacingGame.playerRacer.km_b_455(true);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (RacingGame.playerRacer.racePosition < this.racePosition && this.u_i_N_v != -1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (RacingGame.playerRacer.racePosition < this.racePosition && this.u_i_M != -1) {
//#elif DEV_W910I_600KB
                    if (RacingGame.playerRacer.racePosition < this.racePosition && this.u_i_M_v != -1) {
//#else
                    if (RacingGame.playerRacer.racePosition < this.racePosition && this.u_i_N != -1) {
//#endif
                        RacingGame.playerRacer.applyHit(16384, RacingGame.playerRacer.speed, null);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        this.consumeTrailingItem(true);
//#else
                        this.km_b_455(true);
//#endif
                    }
                }

                RaceEntity var112;
//#if DEV_W910I_1MB
                if (this.racePosition >= 1 && (var112 = RacingGame.um_c_256(this.racePosition - 1)) != null && this.testRacerCollision(var112, false)) {
                    if (var112.u_i_N_v != -1) {
                        if (this.k_i_aG != 1 && this.k_i_aG != 32) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (this.racePosition >= 1 && (var112 = RacingGame.um_c_255(this.racePosition - 1)) != null && this.testRacerCollision(var112, false)) {
                    if (var112.u_i_M != -1) {
                        if (this.powerState != 1 && this.powerState != 32) {
//#elif DEV_W910I_600KB
                if (this.racePosition >= 1 && (var112 = RacingGame.um_c_256(this.racePosition - 1)) != null && this.testRacerCollision(var112, false)) {
                    if (var112.u_i_M_v != -1) {
                        if (this.powerState != 1 && this.powerState != 32) {
//#else
                if (this.racePosition >= 1 && (var112 = RacingGame.um_c_255(this.racePosition - 1)) != null && this.testRacerCollision(var112, false)) {
                    if (var112.u_i_N != -1) {
                        if (this.powerState != 1 && this.powerState != 32) {
//#endif
                            this.applyHit(16384, this.speed, null);
                        }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        var112.consumeTrailingItem(true);
//#else
                        var112.km_b_455(true);
//#endif
                    }

//#if DEV_W910I_1MB
                    if ((this.k_i_aG == 1 || this.k_i_aG == 32) && var112.k_i_aG != 1 && var112.k_i_aG != 32) {
//#else
                    if ((this.powerState == 1 || this.powerState == 32) && var112.powerState != 1 && var112.powerState != 32) {
//#endif
                        var112.applyHit(16384, var112.speed, null);
                    }
                }
            }

            if (!RacingGame.isRaceFinished && this.segmentIndex != this.previousSegmentIndex && (var0 = RacingGame.um_a_79(this.segmentIndex, this.lap)) >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_q[this.racerId], false);
//#else
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_s[this.racerId], false);
//#endif
            }
        }

        this.um_a_182(false);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
        this.maybeTrackSectionIndex = RacingGame.findMiniMapPoint(this.segmentIndex, this.maybeTrackSectionIndex);
//#else
        this.k_i_aM = RacingGame.findMiniMapPoint(this.segmentIndex, this.k_i_aM);
//#endif
    }

//#if DEV_W910I_1MB
    private void um_g_312(int var0) {
        if (this.u_z_d_v) {
            this.u_ot_e.um_a_74(RacingGame.frameDeltaFixed);
        } else if (this.k_z_q) {
//#elif DEV_K800I_600KB
    private void um_g_311(int var0) {
        if (this.u_z_d_f) {
            this.u_ob_e.um_a_74(RacingGame.frameDeltaFixed);
        } else if (this.isRespawning) {
//#elif DEV_W910I_600KB
    private void um_g_312(int var0) {
        if (this.u_z_d_v) {
            this.u_ot_e.um_a_74(RacingGame.frameDeltaFixed);
        } else if (this.isRespawning) {
//#elif DEV_K850I_600KB
    private void um_g_313(int var0) {
        if (this.u_z_d_f) {
            this.u_ob_e.um_a_74(RacingGame.frameDeltaFixed);
        } else if (this.isRespawning) {
//#else
    private void um_g_311(int var0) {
        if (this.u_z_d_f) {
            this.u_ob_e.um_a_74(RacingGame.frameDeltaFixed);
        } else if (this.k_z_q) {
//#endif
            RaceEntity var1 = this;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            if (this.isRespawning) {
//#else
            if (this.k_z_q) {
//#endif
                if (var1.heightAboveGround < 384) {
                    var1.heightAboveGround += 64;
                    return;
                }

                if (var1.heightAboveGround < 400) {
                    var1.heightAboveGround += 2;
                } else {
                    var1.heightAboveGround -= 2;
                }

                if (var1.lateralPosition < 0) {
                    var1.lateralPosition = Math.min(var1.lateralPosition + 48, 0);
                    return;
                }

                if (var1.lateralPosition > 0) {
                    var1.lateralPosition = Math.max(var1.lateralPosition - 48, 0);
                    return;
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                var1.isRespawning = false;
                var1.respawnValue = var1.screenY;
//#else
                var1.k_z_q = false;
                var1.k_i_aQ = var1.screenY;
//#endif
            }
        } else {
            this.previousLateralPosition = this.lateralPosition;
            this.previousSegmentProgress = this.segmentProgress;
            this.previousSegmentIndex = this.segmentIndex;
            this.previousLap = this.lap;
            this.previousSpeed = this.speed;
            if (var0 <= 0) {
                var0 = 1;
            }

            int var2 = var0;
            RaceEntity var3 = this;
//#if DEV_W910I_1MB
            if (this.u_i_T_v <= 0) {
                if (var3.k_i_aI > 0 && (var3.k_i_aI -= var2) <= 0) {
                    var3.k_i_aI = 0;
//#elif DEV_W910I_600KB
            if (this.u_i_S_v <= 0) {
                if (var3.itemUseDelay > 0 && (var3.itemUseDelay -= var2) <= 0) {
                    var3.itemUseDelay = 0;
//#else
            if (this.itemRouletteTimer <= 0) {
                if (var3.itemUseDelay > 0 && (var3.itemUseDelay -= var2) <= 0) {
                    var3.itemUseDelay = 0;
//#endif
                }

//#if DEV_W910I_1MB
                var3.u_i_T_v = 0;
//#elif DEV_W910I_600KB
                var3.u_i_S_v = 0;
//#else
                var3.itemRouletteTimer = 0;
//#endif
            } else {
//#if DEV_W910I_1MB
                if (var3.u_i_T_v == 8192 && var3.entityKind == 0) {
                    RacingGame.um_a_110(2, 20, true, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (var3.itemRouletteTimer == 8192 && var3.entityKind == 0) {
                    RacingGame.um_a_110(2, 15, true, 0);
//#elif DEV_W910I_600KB
                if (var3.u_i_S_v == 8192 && var3.entityKind == 0) {
                    RacingGame.um_a_110(2, 15, true, 0);
//#else
                if (var3.itemRouletteTimer == 8192 && var3.entityKind == 0) {
                    RacingGame.um_a_110(2, 20, true, 0);
//#endif
                }

//#if DEV_W910I_1MB
                var3.u_i_T_v -= var2;
                if (var3.u_i_T_v <= 0) {
//#elif DEV_W910I_600KB
                var3.u_i_S_v -= var2;
                if (var3.u_i_S_v <= 0) {
//#else
                var3.itemRouletteTimer -= var2;
                if (var3.itemRouletteTimer <= 0) {
//#endif
                    if (var3.entityKind == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.um_a_110(2, 16, false, 0);
//#else
                        RacingGame.um_a_110(2, 21, false, 0);
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var3.u_i_bd_v != -1) {
                        var3.u_i_M_v = var3.u_i_bd_v;
                        var3.u_i_bd_v = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var3.u_i_bd != -1) {
                        var3.u_i_L = var3.u_i_bd;
                        var3.u_i_bd = -1;
//#elif DEV_W910I_600KB
                    if (var3.u_i_bd_v != -1) {
                        var3.u_i_L_v = var3.u_i_bd_v;
                        var3.u_i_bd_v = -1;
//#else
                    if (var3.u_i_bd != -1) {
                        var3.u_i_M = var3.u_i_bd;
                        var3.u_i_bd = -1;
//#endif
                    } else {
                        int var4 = var3.racePosition;
                        int var5 = var3 == RacingGame.playerRacer ? 0 : 1;
                        int var6 = var4;
                        var2 = var5;
                        var4 = -1;
                        int var7 = 0;
                        int var8 = GameEngine.randomRange(1, 100);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (var6 > UIfc_o.u_aaab_a_o[var2].length - 1) {
                            var6 = UIfc_o.u_aaab_a_o[var2].length - 1;
//#else
                        if (var6 > UIfc_p.u_aaab_a_p[var2].length - 1) {
                            var6 = UIfc_p.u_aaab_a_p[var2].length - 1;
//#endif
                        }

                        while (var7 < var8) {
                            if (++var4 >= 9) {
                                var4 = 0;
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            byte var9 = UIfc_o.u_aaab_a_o[var2][var6][var4];
//#else
                            byte var9 = UIfc_p.u_aaab_a_p[var2][var6][var4];
//#endif
                            var7 += var9;
                        }

//#if DEV_W910I_1MB
                        var3.u_i_M_v = var4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        var3.u_i_L = var4;
//#elif DEV_W910I_600KB
                        var3.u_i_L_v = var4;
//#else
                        var3.u_i_M = var4;
//#endif
                    }

//#if DEV_W910I_1MB
                    var3.u_i_S_v = UIfc_o.u_aaai_a_o[var3.characterType][var3.u_i_M_v][0];
                    if (var3.u_i_S_v > 1) {
                        var3.k_i_aI = UIfc_o.u_aaai_a_o[var3.characterType][var3.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var3.itemUsesLeft = UIfc_p.u_aaai_a_p[var3.characterType][var3.u_i_L][0];
                    if (var3.itemUsesLeft > 1) {
                        var3.itemUseDelay = UIfc_p.u_aaai_a_p[var3.characterType][var3.u_i_L][2];
//#elif DEV_W910I_600KB
                    var3.u_i_R_v = UIfc_o.u_aaai_a_o[var3.characterType][var3.u_i_L_v][0];
                    if (var3.u_i_R_v > 1) {
                        var3.itemUseDelay = UIfc_o.u_aaai_a_o[var3.characterType][var3.u_i_L_v][2];
//#else
                    var3.itemUsesLeft = UIfc_p.u_aaai_a_p[var3.characterType][var3.u_i_M][0];
                    if (var3.itemUsesLeft > 1) {
                        var3.itemUseDelay = UIfc_p.u_aaai_a_p[var3.characterType][var3.u_i_M][2];
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var3.k_i_aG != 32) {
                        switch (var3.u_i_M_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (var3.powerState != 32) {
                        switch (var3.u_i_L) {
//#elif DEV_W910I_600KB
                    if (var3.powerState != 32) {
                        switch (var3.u_i_L_v) {
//#else
                    if (var3.powerState != 32) {
                        switch (var3.u_i_M) {
//#endif
                            case 0:
                            case 3:
                            case 6:
//#if DEV_W910I_1MB
                                var3.um_h_320(var3.u_i_M_v);
                                var3.u_i_P_v = var3.u_i_M_v;
                                var3.u_i_Q_v = UIfc_o.u_i_a_o;
                                var3.u_i_M_v = -1;
//#elif DEV_K800I_600KB
                                var3.um_h_319(var3.u_i_L);
                                var3.lastUsedItem = var3.u_i_L;
                                var3.lastUsedItemTimer = UIfc_p.u_i_a_p;
                                var3.u_i_L = -1;
//#elif DEV_W910I_600KB
                                var3.um_h_320(var3.u_i_L_v);
                                var3.u_i_O_v = var3.u_i_L_v;
                                var3.u_i_P_v = UIfc_o.u_i_a_o;
                                var3.u_i_L_v = -1;
//#elif DEV_K850I_600KB
                                var3.um_h_321(var3.u_i_L);
                                var3.lastUsedItem = var3.u_i_L;
                                var3.lastUsedItemTimer = UIfc_p.u_i_a_p;
                                var3.u_i_L = -1;
//#else
                                var3.um_h_319(var3.u_i_M);
                                var3.lastUsedItem = var3.u_i_M;
                                var3.lastUsedItemTimer = UIfc_p.u_i_a_p;
                                var3.u_i_M = -1;
//#endif
                        }
                    }
                } else {
//#if DEV_W910I_1MB
                    var3.u_i_M_v++;
                    if (var3.u_i_M_v >= 9) {
                        var3.u_i_M_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var3.u_i_L++;
                    if (var3.u_i_L >= 9) {
                        var3.u_i_L = 0;
//#elif DEV_W910I_600KB
                    var3.u_i_L_v++;
                    if (var3.u_i_L_v >= 9) {
                        var3.u_i_L_v = 0;
//#else
                    var3.u_i_M++;
                    if (var3.u_i_M >= 9) {
                        var3.u_i_M = 0;
//#endif
                    }
                }
            }

            var3 = this;
            var2 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(var3.segmentIndex << 1) + 1]][6];
//#if DEV_W910I_1MB
            if (var3.u_i_z_v != 0 && var3.u_i_z_v != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_A_v, var3.segmentIndex, 10);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (var3.u_i_y != 0 && var3.u_i_y != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_z, var3.segmentIndex, 10);
//#elif DEV_W910I_600KB
            if (var3.u_i_y_v != 0 && var3.u_i_y_v != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_z_v, var3.segmentIndex, 10);
//#else
            if (var3.u_i_z != 0 && var3.u_i_z != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_A, var3.segmentIndex, 10);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var10 = RacingGame.um_k_340(var3.segmentIndex) * 360 >> 11;
//#elif DEV_K850I_600KB
            int var10 = RacingGame.um_k_341(var3.segmentIndex) * 360 >> 11;
//#else
            int var10 = RacingGame.um_k_339(var3.segmentIndex) * 360 >> 11;
//#endif
            int var11 = var3.baseDeceleration;
            if (var3.throttleMode == 3) {
                var11 = 32000;
            }

            var11 = var11 * (100 - var2) / 100 * (100 + (var10 << 2)) / 100;
//#if DEV_W910I_1MB
            if (var3.u_i_z_v == 0 || var3.u_i_z_v == 3) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (var3.u_i_y == 0 || var3.u_i_y == 3) {
//#elif DEV_W910I_600KB
            if (var3.u_i_y_v == 0 || var3.u_i_y_v == 3) {
//#else
            if (var3.u_i_z == 0 || var3.u_i_z == 3) {
//#endif
                int var12;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                var11 = GameEngine.fixedToInt(var12 = var11 * decelScale);
//#else
                var11 = GameEngine.fixedToInt(var12 = var11 * k_i_aN);
//#endif
            }

            int var13 = var11;
            var3 = this;
            var2 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(var3.segmentIndex << 1) + 1]][5];
//#if DEV_W910I_1MB
            if (var3.u_i_z_v != 0 && var3.u_i_z_v != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_A_v, var3.segmentIndex, 9);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (var3.u_i_y != 0 && var3.u_i_y != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_z, var3.segmentIndex, 9);
//#elif DEV_W910I_600KB
            if (var3.u_i_y_v != 0 && var3.u_i_y_v != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_z_v, var3.segmentIndex, 9);
//#else
            if (var3.u_i_z != 0 && var3.u_i_z != 3) {
                var2 = RacingGame.findAngleForTan(var3.u_i_A, var3.segmentIndex, 9);
//#endif
            }

            var10 = var3.currentGear;
            var11 = var3.gearAccelResistance[var10];
            int var14 = var10 <= 1 ? 0 : var3.gearTopSpeeds[var10 - 1];
            int var15 = var3.gearTopSpeeds[var10];
            var11 = var2 * var11;
            var2 = ((var15 - var14) * 100 << 4) / var11;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var10 = RacingGame.um_k_340(var3.segmentIndex) * 360 >> 11;
//#elif DEV_K850I_600KB
            var10 = RacingGame.um_k_341(var3.segmentIndex) * 360 >> 11;
//#else
            var10 = RacingGame.um_k_339(var3.segmentIndex) * 360 >> 11;
//#endif
            var2 = var2 * (100 + (var10 << 2)) / 100;
//#if DEV_W910I_1MB
            if (var3.u_i_z_v == 0 || var3.u_i_z_v == 3) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (var3.u_i_y == 0 || var3.u_i_y == 3) {
//#elif DEV_W910I_600KB
            if (var3.u_i_y_v == 0 || var3.u_i_y_v == 3) {
//#else
            if (var3.u_i_z == 0 || var3.u_i_z == 3) {
//#endif
                int var16;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                var2 = GameEngine.fixedToInt(var16 = var2 * accelScale);
//#else
                var2 = GameEngine.fixedToInt(var16 = var2 * k_i_aO);
//#endif
            }

            if (var3.entityKind == 0 && var3.isSlipstreaming) {
                var2 += var2 >> 4;
            }

            if (var2 == 0) {
                var2 = 1;
            }

            int var17 = var2;
            if (this.boostTimer > 0 || RacingGame.startBoostCharge > 0) {
                var13 <<= 2;
                var17 <<= 4;
            }

            int var18;
            if (this.entityKind == 1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.u_z_r_v) {
//#else
                if (this.u_z_r) {
//#endif
                    this.targetSpeed = 0;
                    this.speed = 0;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var13 = var13 * this.u_i_aZ_v / 100;
//#else
                var13 = var13 * this.u_i_aZ / 100;
//#endif
                if (this.segmentIndex < RacingGame.segmentCount >> 3 && this.lap == 1 || this.lap == 0) {
                    var2 = var17 >> 1;
                    var17 += var2 - var2 * this.racePosition / RacingGame.racers.length;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                int var19 = var17 * this.u_i_ba_v / 100;
//#else
                int var19 = var17 * this.u_i_ba / 100;
//#endif
                var18 = this.um_b_221(var19);
//#if DEV_W910I_1MB
                if (this.canUseItem() && (this.u_i_M_v != -1 || this.u_i_N_v != -1) && this.k_i_aI == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (this.canUseItem() && (this.u_i_L != -1 || this.u_i_M != -1) && this.itemUseDelay == 0) {
//#elif DEV_W910I_600KB
                if (this.canUseItem() && (this.u_i_L_v != -1 || this.u_i_M_v != -1) && this.itemUseDelay == 0) {
//#else
                if (this.canUseItem() && (this.u_i_M != -1 || this.u_i_N != -1) && this.itemUseDelay == 0) {
//#endif
                    this.um_c_253();
                }
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var11 = RacingGame.um_k_340(this.segmentIndex);
//#elif DEV_K850I_600KB
                var11 = RacingGame.um_k_341(this.segmentIndex);
//#else
                var11 = RacingGame.um_k_339(this.segmentIndex);
//#endif
                if (this.boostTimer <= 0 && var11 < 0) {
                    this.boostTimer = 1;
                }

                int var20 = ((GameEngine.um_b_225(3) || GameEngine.um_b_225(10)) ? 1 : 0);
                boolean var21 = GameEngine.um_b_225(4) || GameEngine.um_b_225(12);
                if (var11 > 0 || (var20 != 0) || var21 && this.boostTimer <= 0) {
                    int var22;
                    var17 = (var22 = var17 << 3) / 10;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    if (isSteerAssistActive) {
//#else
                    if (k_z_z) {
//#endif
                        var17 >>= 1;
                    }
                }

                int var23 = this.um_b_221(var17);
                if ((GameEngine.um_b_225(8) || GameEngine.um_c_258(1))
//#if DEV_W910I_1MB
                    && RacingGame.k_i_c == 42
                    && this.k_i_aG != 32
                    && this.u_i_R_v > 0
//#elif DEV_W910I_600KB
                    && RacingGame.gameState == 42
                    && this.powerState != 32
                    && this.u_i_Q_v > 0
//#else
                    && RacingGame.gameState == 42
                    && this.powerState != 32
                    && this.ringCount > 0
//#endif
                    && RacingGame.selectedEventCategory != 2) {
//#if DEV_W910I_1MB
                    this.setPowerState(2048, 9830 * UIfc_o.u_aaai_a_o[this.characterType][2][1] * this.u_i_R_v / 10);
                    int var24 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][2][1] * this.u_i_R_v / 10;
//#elif DEV_W910I_600KB
                    this.setPowerState(2048, 9830 * UIfc_o.u_aaai_a_o[this.characterType][2][1] * this.u_i_Q_v / 10);
                    int var24 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][2][1] * this.u_i_Q_v / 10;
//#else
                    this.setPowerState(2048, 9830 * UIfc_p.u_aaai_a_p[this.characterType][2][1] * this.ringCount / 10);
                    int var24 = 9830 * UIfc_p.u_aaai_a_p[this.characterType][2][1] * this.ringCount / 10;
//#endif
                    var20 = 1;
                    var20 = var24;
                    this.boostTimer = var20;
                    this.speed = this.speed * 115 / 100;
                    this.targetSpeed = this.targetSpeed * 115 / 100;
                    if (this.entityKind == 0) {
                        RacingGame.um_a_86(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.um_a_110(2, 13, false, 0);
//#else
                        RacingGame.um_a_110(2, 18, false, 0);
//#endif
                        um_a_110(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                    }

                    if (RacingGame.selectedEventCategory != 6) {
//#if DEV_W910I_1MB
                        this.u_i_R_v = 0;
//#elif DEV_W910I_600KB
                        this.u_i_Q_v = 0;
//#else
                        this.ringCount = 0;
//#endif
                    }
                }

//#if DEV_W910I_1MB
                if (RacingGame.u_z_c && GameEngine.um_c_258(15)) {
                    this.u_i_M_v++;
                    if (this.u_i_M_v >= 9) {
                        this.u_i_M_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (RacingGame.u_z_c_l && GameEngine.um_c_258(15)) {
                    this.u_i_L++;
                    if (this.u_i_L >= 9) {
                        this.u_i_L = 0;
//#elif DEV_W910I_600KB
                if (RacingGame.u_z_c && GameEngine.um_c_258(15)) {
                    this.u_i_L_v++;
                    if (this.u_i_L_v >= 9) {
                        this.u_i_L_v = 0;
//#else
                if (RacingGame.u_z_c_l && GameEngine.um_c_258(15)) {
                    this.u_i_M++;
                    if (this.u_i_M >= 9) {
                        this.u_i_M = 0;
//#endif
                    }

//#if DEV_W910I_1MB
                    this.u_i_S_v = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][0];
                    if (this.u_i_S_v > 1) {
                        this.k_i_aI = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    this.itemUsesLeft = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][0];
                    if (this.itemUsesLeft > 1) {
                        this.itemUseDelay = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][2];
//#elif DEV_W910I_600KB
                    this.u_i_R_v = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][0];
                    if (this.u_i_R_v > 1) {
                        this.itemUseDelay = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][2];
//#else
                    this.itemUsesLeft = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][0];
                    if (this.itemUsesLeft > 1) {
                        this.itemUseDelay = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][2];
//#endif
                    }
                }

                if ((GameEngine.um_c_258(11) || GameEngine.um_c_258(5)) && this.canUseItem()) {
                    this.um_c_253();
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                var18 = GameEngine.fixedToInt(u_i_bG * var23);
//#elif DEV_W910I_600KB
                var18 = GameEngine.fixedToInt(u_i_bG_v * var23);
//#else
                var18 = GameEngine.fixedToInt(turnAccelFactor * var23);
//#endif
                if (this.targetSpeed != 0
                    && this.steerInput != 0
                    && this.boostTimer <= 0
                    && this.currentGear == this.gearTopSpeeds.length - 1
                    && this.speed
                        >= this.gearTopSpeeds[this.currentGear - 1] + (this.gearTopSpeeds[this.currentGear] - this.gearTopSpeeds[this.currentGear - 1] >> 1)) {
                    this.targetSpeed = GameEngine.fixedToInt(this.speed * RacerTuning.TOP_GEAR_STEER_SPEED_FACTOR);
                    if (this.targetSpeed < this.gearTopSpeeds[this.currentGear - 1]) {
                        this.targetSpeed = this.gearTopSpeeds[this.currentGear - 1] + 1;
                    }
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
//#else
                if (this.speed == 0 && GameEngine.um_d_279(16) && !RacingGame.isRaceFinished) {
                    RacingGame.um_a_110(2, 16, false, 7);
                }

//#endif
                if (this.targetSpeed <= this.speed) {
//#if DEV_W910I_1MB
                    k_i_bC = -1;
                } else if (k_i_bC >= 0 && (k_i_bC += var0) > RacerTuning.u_i_R_w) {
                    k_i_bC = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    upshiftTimer = -1;
                } else if (upshiftTimer >= 0 && (upshiftTimer += var0) > RacerTuning.u_i_R_r) {
                    upshiftTimer = -1;
//#elif DEV_W910I_600KB
                    upshiftTimer = -1;
                } else if (upshiftTimer >= 0 && (upshiftTimer += var0) > RacerTuning.u_i_R_w) {
                    upshiftTimer = -1;
//#else
                    k_i_bC = -1;
                } else if (k_i_bC >= 0 && (k_i_bC += var0) > RacerTuning.u_i_R_r) {
                    k_i_bC = -1;
//#endif
                }
            }

            if (this.targetSpeed == 0) {
                this.lastDecelStep = -GameEngine.fixedToInt(var13 * var0);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                if (brakeHeldTime != 0 && this.entityKind == 0) {
                    if (brakeHeldTime > RacerTuning.BRAKE_RAMP_TIME) {
                        brakeHeldTime = RacerTuning.BRAKE_RAMP_TIME;
//#else
                if (k_i_bw != 0 && this.entityKind == 0) {
                    if (k_i_bw > RacerTuning.BRAKE_RAMP_TIME) {
                        k_i_bw = RacerTuning.BRAKE_RAMP_TIME;
//#endif
                    }

                    this.lastDecelStep = this.lastDecelStep
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        + GameEngine.fixedToInt(this.lastDecelStep * RacerTuning.BRAKE_RAMP_EXTRA_DECEL / RacerTuning.BRAKE_RAMP_TIME * brakeHeldTime);
//#else
                        + GameEngine.fixedToInt(this.lastDecelStep * RacerTuning.BRAKE_RAMP_EXTRA_DECEL / RacerTuning.BRAKE_RAMP_TIME * k_i_bw);
//#endif
                }

                this.speed = this.speed + this.lastDecelStep;
                var2 = this.getTopSpeed();
                if (this.speed > var2) {
                    this.speed = var2;
                }

                if (this.speed < 0) {
                    this.speed = 0;
                }
            } else if (this.targetSpeed < this.speed) {
                this.lastDecelStep = GameEngine.fixedToInt(var13 * var0) >> 2;
//#if DEV_W910I_1MB
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.u_i_z_v == 2)) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.u_i_y == 2)) {
//#elif DEV_W910I_600KB
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.u_i_y_v == 2)) {
//#else
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.u_i_z == 2)) {
//#endif
                    if (this.entityKind != 0
                        || (RacingGame.segmentCurve[this.segmentIndex] <= 0 || this.steerInput == 0)
                            && (RacingGame.segmentCurve[this.segmentIndex] >= 0 || this.steerInput == 0)) {
                        this.speed = this.speed - (this.lastDecelStep + (this.lastDecelStep >> 2));
                    } else {
                        this.speed = this.speed - (this.lastDecelStep + (this.lastDecelStep >> 1) + (this.lastDecelStep >> 2));
                    }
                } else {
                    this.speed = this.speed - this.lastDecelStep;
                }

                if (this.speed < this.targetSpeed) {
                    this.speed = this.targetSpeed;
                }
            } else {
                this.speed += var0 * var18 >> 4;
                if (this.speed > this.targetSpeed) {
                    this.speed = this.targetSpeed;
                }
            }

            if (this.boostTimer > 0 && (this.boostTimer -= var0) < 0) {
                this.boostTimer = 0;
            }

//#if DEV_W910I_1MB
            if (this.k_i_aH > 0 && (this.k_i_aH -= var0) <= 0) {
                this.k_i_aH = 0;
                if (this.k_i_aG == 32 || this.k_i_aG == 2048) {
//#else
            if (this.powerStateTimer > 0 && (this.powerStateTimer -= var0) <= 0) {
                this.powerStateTimer = 0;
                if (this.powerState == 32 || this.powerState == 2048) {
//#endif
                    this.speed = this.getTopSpeed();
                    this.targetSpeed = this.speed;
                }

//#if DEV_W910I_1MB
                this.k_i_aG = 0;
                this.u_i_aQ_v = 0;
//#elif DEV_W910I_600KB
                this.powerState = 0;
                this.u_i_aQ_v = 0;
//#else
                this.powerState = 0;
                this.u_i_aQ = 0;
//#endif
            }

            var2 = this.speed;
            if (this.entityKind == 0) {
                if (this.speed >= this.gearTopSpeeds[this.gearTopSpeeds.length - 1]) {
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_SIDE_HIT, 0, 2, 1);
                }

//#if DEV_W910I_1MB
                if (this.u_i_B_v == 256 && this.u_z_c_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (this.u_i_A == 256 && this.u_z_c_f) {
//#elif DEV_W910I_600KB
                if (this.u_i_A_v == 256 && this.u_z_c_v) {
//#else
                if (this.u_i_B == 256 && this.u_z_c_f) {
//#endif
                    this.lateralPosition = this.lateralPosition;
                    this.speed = 0;
                }

//#if DEV_W910I_1MB
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * turnDistanceFactor);
                var13 = RacingGame.um_k_340(this.segmentIndex);
//#elif DEV_K800I_600KB
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * u_i_bH);
                var13 = RacingGame.um_k_339(this.segmentIndex);
//#elif DEV_W910I_600KB
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * u_i_bH_v);
                var13 = RacingGame.um_k_340(this.segmentIndex);
//#elif DEV_K850I_600KB
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * u_i_bH);
                var13 = RacingGame.um_k_341(this.segmentIndex);
//#else
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * turnDistanceFactor);
                var13 = RacingGame.um_k_339(this.segmentIndex);
//#endif
                this.advanceAlongTrack(this.distanceThisFrame);
//#if DEV_W910I_1MB
                this.u_i_aJ_v = RacingGame.um_k_340(this.segmentIndex);
                if (this.k_i_aG == 128 && ++slowdownDelayCounter > 30) {
//#elif DEV_W910I_600KB
                this.u_i_aJ_v = RacingGame.um_k_340(this.segmentIndex);
                if (this.powerState == 128 && ++slowdownDelayCounter > 30) {
//#elif DEV_K850I_600KB
                this.u_i_aJ = RacingGame.um_k_341(this.segmentIndex);
                if (this.powerState == 128 && ++slowdownDelayCounter > 30) {
//#else
                this.u_i_aJ = RacingGame.um_k_339(this.segmentIndex);
                if (this.powerState == 128 && ++slowdownDelayCounter > 30) {
//#endif
                    this.setPowerState(64, 19660);
                    slowdownDelayCounter = 0;
                }
            } else {
//#if DEV_W910I_1MB
                if (this.k_i_aG == 64) {
//#else
                if (this.powerState == 64) {
//#endif
                    var2 >>= 1;
                }

                var10 = this.headingAngle;
                this.distanceThisFrame = distanceInTrackUnits(var2, var0);
                var11 = GameEngine.fixedMultiply(GameEngine.cos(var10 - GameEngine.ANGLE_90), this.distanceThisFrame);
                int var25 = GameEngine.fixedToInt(GameEngine.cos(var10 < 0 ? var10 + GameEngine.ANGLE_FULL_CIRCLE : var10) * this.distanceThisFrame);
//#if DEV_W910I_1MB
                if ((this.u_i_B_v == 256 || this.u_i_B_v == 2048 || this.u_i_B_v == 4096) && this.u_z_c_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if ((this.u_i_A == 256 || this.u_i_A == 2048 || this.u_i_A == 4096) && this.u_z_c_f) {
//#elif DEV_W910I_600KB
                if ((this.u_i_A_v == 256 || this.u_i_A_v == 2048 || this.u_i_A_v == 4096) && this.u_z_c_v) {
//#else
                if ((this.u_i_B == 256 || this.u_i_B == 2048 || this.u_i_B == 4096) && this.u_z_c_f) {
//#endif
                    char var26 = '退';
                    short var27 = 300;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var28 = this.u_i_aL_v;
                    int var29 = this.u_i_aL_v <= 18432 ? var28 * 300 / 18432 : (var26 - var28) * 300 / 18432;
//#else
                    int var28 = this.u_i_aL;
                    int var29 = this.u_i_aL <= 18432 ? var28 * 300 / 18432 : (var26 - var28) * 300 / 18432;
//#endif
                    short var30 = 18432;
                    var13 = 0;
//#if DEV_W910I_1MB
                    if (this.u_i_B_v == 256) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (this.u_i_A == 256) {
//#elif DEV_W910I_600KB
                    if (this.u_i_A_v == 256) {
//#else
                    if (this.u_i_B == 256) {
//#endif
                        var13 = var29;
                    }

                    var11 += var13;
                    var25 = 0;
                    this.speed = 0;
                }

                this.lateralPosition += var11;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var13 = RacingGame.um_k_340(this.segmentIndex);
//#elif DEV_K850I_600KB
                var13 = RacingGame.um_k_341(this.segmentIndex);
//#else
                var13 = RacingGame.um_k_339(this.segmentIndex);
//#endif
                this.advanceAlongTrack(var25);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aJ_v = RacingGame.um_k_340(this.segmentIndex);
//#elif DEV_K850I_600KB
                this.u_i_aJ = RacingGame.um_k_341(this.segmentIndex);
//#else
                this.u_i_aJ = RacingGame.um_k_339(this.segmentIndex);
//#endif
            }

//#if DEV_K800I_600KB || DEV_K850I_600KB
            if (this.u_i_as != 3 && this.heightAboveGround == 0) {
//#elif DEV_W910I_600KB
            if (this.u_i_as_v != 3 && this.heightAboveGround == 0) {
//#else
            if (this.jumpType != 3 && this.heightAboveGround == 0) {
//#endif
                if ((var10 = this.getSurfaceType(this.segmentIndex + 1, false)) == 6) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                    this.u_i_as = 2;
//#elif DEV_W910I_600KB
                    this.u_i_as_v = 2;
//#else
                    this.jumpType = 2;
//#endif
                } else if (var10 == 5) {
//#if DEV_K800I_600KB || DEV_K850I_600KB
                    this.u_i_as = 1;
//#elif DEV_W910I_600KB
                    this.u_i_as_v = 1;
//#else
                    this.jumpType = 1;
//#endif
                }

//#if DEV_W910I_1MB
                if (var13 - this.u_i_aJ_v > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.k_i_aG != 32) {
                    this.jumpType = 4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (var13 - this.u_i_aJ > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.powerState != 32) {
                    this.u_i_as = 4;
//#elif DEV_W910I_600KB
                if (var13 - this.u_i_aJ_v > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.powerState != 32) {
                    this.u_i_as_v = 4;
//#else
                if (var13 - this.u_i_aJ > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.powerState != 32) {
                    this.jumpType = 4;
//#endif
                }
            }

//#if DEV_K800I_600KB || DEV_K850I_600KB
            if (!this.u_z_k) {
                this.u_z_k = this.u_i_as != 0;
//#elif DEV_W910I_600KB
            if (!this.u_z_k_v) {
                this.u_z_k_v = this.u_i_as_v != 0;
//#else
            if (!this.isInJump) {
                this.isInJump = this.jumpType != 0;
//#endif
                if (this.speed > 0
                    && this.entityKind == 0
                    && this.getSurfaceType(this.segmentIndex, false) == 4
//#if DEV_W910I_1MB
                    && RacingGame.u_i_aB <= 0
                    && this.spriteId != 62) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    && RacingGame.u_i_aC_l <= 0
                    && this.spriteId != 46) {
//#elif DEV_W910I_600KB
                    && RacingGame.u_i_aB <= 0
                    && this.spriteId != 46) {
//#else
                    && RacingGame.u_i_aC_l <= 0
                    && this.spriteId != 62) {
//#endif
                    RacingGame.um_a_86(1000, 0, 2, 1);
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_z_q_v = false;
//#else
            this.u_z_q = false;
//#endif
            if (this.heightAboveGround == 0) {
//#if DEV_W910I_1MB
                if (!this.u_z_d_v
                    && (
                        this.isFallRequested
                            || this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6
                    )) {
                    this.u_z_d_v = true;
                    this.um_j_333();
                    if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_ay && !RacingGame.isRaceFinished) {
//#elif DEV_K800I_600KB
                if (!this.u_z_d_f && this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6) {
                    this.u_z_d_f = true;
                    this.um_j_332();
                    if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#elif DEV_W910I_600KB
                if (!this.u_z_d_v && this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6) {
                    this.u_z_d_v = true;
                    this.um_j_333();
                    if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_ay && !RacingGame.isRaceFinished) {
//#elif DEV_K850I_600KB
                if (!this.u_z_d_f && this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6) {
                    this.u_z_d_f = true;
                    this.um_j_334();
                    if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#else
                if (!this.u_z_d_f
                    && (
                        this.isFallRequested
                            || this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6
                    )) {
                    this.u_z_d_f = true;
                    this.um_j_332();
                    if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#endif
                        RacingGame.um_a_74(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        RacingGame.u_i_az = 0;
                        RacingGame.playSound(0, RacingGame.u_i_ay, false);
//#else
                        RacingGame.u_i_aA_l = 0;
                        RacingGame.playSound(0, RacingGame.u_i_az_l, false);
//#endif
                    }

//#if DEV_W910I_1MB
                    this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.u_i_aR_v = 0;
                    if (this.isFallRequested) {
                        this.isFallRequested = false;
                    }
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.u_i_aR = 0;
//#elif DEV_W910I_600KB
                    this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.u_i_aR_v = 0;
//#else
                    this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.u_i_aR = 0;
                    if (this.isFallRequested) {
                        this.isFallRequested = false;
                    }
//#endif
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                if (this.u_z_k) {
                    if (this.entityKind == 0 && this.u_i_as != 6) {
                        RacingGame.um_a_110(2, 12, false, 7);
//#elif DEV_W910I_600KB
                if (this.u_z_k_v) {
                    if (this.entityKind == 0 && this.u_i_as_v != 6) {
                        RacingGame.um_a_110(2, 12, false, 7);
//#else
                if (this.isInJump) {
                    if (this.entityKind == 0 && this.jumpType != 6) {
                        RacingGame.um_a_110(2, 17, false, 7);
//#endif
                    }

//#if DEV_W910I_1MB
                    this.u_i_aK_v = 512 << 12;
                    if (this.jumpType == 7) {
                        this.u_i_aK_v = 1024 << 12;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    this.u_i_aK = 512 << 12;
                    if (this.u_i_as == 7) {
                        this.u_i_aK = 1024 << 12;
//#elif DEV_W910I_600KB
                    this.u_i_aK_v = 512 << 12;
                    if (this.u_i_as_v == 7) {
                        this.u_i_aK_v = 1024 << 12;
//#else
                    this.u_i_aK = 512 << 12;
                    if (this.jumpType == 7) {
                        this.u_i_aK = 1024 << 12;
//#endif
                    }

//#if DEV_W910I_1MB
                    if (this.jumpType == 4 || this.jumpType == 1) {
                        this.u_i_aK_v = 768 << 12;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    if (this.u_i_as == 4 || this.u_i_as == 1) {
                        this.u_i_aK = 768 << 12;
//#elif DEV_W910I_600KB
                    if (this.u_i_as_v == 4 || this.u_i_as_v == 1) {
                        this.u_i_aK_v = 768 << 12;
//#else
                    if (this.jumpType == 4 || this.jumpType == 1) {
                        this.u_i_aK = 768 << 12;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.heightAboveGround = GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aK_v) * var0);
//#else
                    this.heightAboveGround = GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aK) * var0);
//#endif
                    this.peakJumpHeight = this.heightAboveGround;
                }
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.heightAboveGround = this.heightAboveGround + GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aK_v) * var0);
//#else
                this.heightAboveGround = this.heightAboveGround + GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aK) * var0);
//#endif
                if (this.heightAboveGround > this.peakJumpHeight) {
                    this.peakJumpHeight = this.heightAboveGround;
                }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                var10 = this.u_i_as == 3 ? 1800 : 2200;
                if (this.entityKind == 0 && this.characterType == 2 && this.u_i_as == 3) {
//#elif DEV_W910I_600KB
                var10 = this.u_i_as_v == 3 ? 1800 : 2200;
                if (this.entityKind == 0 && this.characterType == 2 && this.u_i_as_v == 3) {
//#else
                var10 = this.jumpType == 3 ? 1800 : 2200;
                if (this.entityKind == 0 && this.characterType == 5 && this.jumpType == 3) {
//#endif
                    var10 >>= 1;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_aK_v -= var0 * var10;
//#else
                this.u_i_aK -= var0 * var10;
//#endif
                if (this.heightAboveGround <= 0) {
//#if DEV_W910I_1MB
                    if (!this.u_z_d_v && (this.isFallRequested || this.getSurfaceType(this.segmentIndex, false) == 6)) {
                        this.u_z_d_v = true;
                        this.um_j_333();
                        if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_ay && !RacingGame.isRaceFinished) {
//#elif DEV_K800I_600KB
                    if (!this.u_z_d_f && this.getSurfaceType(this.segmentIndex, false) == 6) {
                        this.u_z_d_f = true;
                        this.um_j_332();
                        if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#elif DEV_W910I_600KB
                    if (!this.u_z_d_v && this.getSurfaceType(this.segmentIndex, false) == 6) {
                        this.u_z_d_v = true;
                        this.um_j_333();
                        if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_ay && !RacingGame.isRaceFinished) {
//#elif DEV_K850I_600KB
                    if (!this.u_z_d_f && this.getSurfaceType(this.segmentIndex, false) == 6) {
                        this.u_z_d_f = true;
                        this.um_j_334();
                        if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#else
                    if (!this.u_z_d_f && (this.isFallRequested || this.getSurfaceType(this.segmentIndex, false) == 6)) {
                        this.u_z_d_f = true;
                        this.um_j_332();
                        if (this.entityKind == 0 && RacingGame.um_b_221(0) != RacingGame.u_i_az_l && !RacingGame.isRaceFinished) {
//#endif
                            RacingGame.um_a_74(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            RacingGame.u_i_az = 0;
                            RacingGame.playSound(0, RacingGame.u_i_ay, false);
//#else
                            RacingGame.u_i_aA_l = 0;
                            RacingGame.playSound(0, RacingGame.u_i_az_l, false);
//#endif
                        }

//#if DEV_W910I_1MB
                        if (this.isFallRequested) {
                            this.isFallRequested = false;
                        }

                        this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.u_i_aR_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.u_i_aR = 0;
//#elif DEV_W910I_600KB
                        this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.u_i_aR_v = 0;
//#else
                        if (this.isFallRequested) {
                            this.isFallRequested = false;
                        }

                        this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.u_i_aR = 0;
//#endif
                    }

//#if DEV_W910I_1MB
                    this.u_z_q_v = true;
                    this.isInJump = false;
                    this.jumpType = 0;
                    if (this.u_i_aK_v < -GameEngine.FIXED_ONE * 1200 && this.u_i_aJ_v == 0) {
                        this.u_i_aK_v = -(this.u_i_aK_v / 3);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    this.u_z_q = true;
                    this.u_z_k = false;
                    this.u_i_as = 0;
                    if (this.u_i_aK < -GameEngine.FIXED_ONE * 1200 && this.u_i_aJ == 0) {
                        this.u_i_aK = -(this.u_i_aK / 3);
//#elif DEV_W910I_600KB
                    this.u_z_q_v = true;
                    this.u_z_k_v = false;
                    this.u_i_as_v = 0;
                    if (this.u_i_aK_v < -GameEngine.FIXED_ONE * 1200 && this.u_i_aJ_v == 0) {
                        this.u_i_aK_v = -(this.u_i_aK_v / 3);
//#else
                    this.u_z_q = true;
                    this.isInJump = false;
                    this.jumpType = 0;
                    if (this.u_i_aK < -GameEngine.FIXED_ONE * 1200 && this.u_i_aJ == 0) {
                        this.u_i_aK = -(this.u_i_aK / 3);
//#endif
                        this.heightAboveGround = 1;
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.u_i_aK_v = 0;
//#else
                        this.u_i_aK = 0;
//#endif
                        this.heightAboveGround = 0;
                    }
                }
            }

            var3 = this;
//#if DEV_W910I_1MB
            this.u_i_z_v = 0;
            var11 = 5 + u_i_D_v;
            var14 = 5 - u_i_D_v;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            this.u_i_y = 0;
            var11 = 5 + u_i_C;
            var14 = 5 - u_i_C;
//#elif DEV_W910I_600KB
            this.u_i_y_v = 0;
            var11 = 5 + u_i_C_v;
            var14 = 5 - u_i_C_v;
//#else
            this.u_i_z = 0;
            var11 = 5 + u_i_D;
            var14 = 5 - u_i_D;
//#endif
            var15 = var3.hitboxWidths.length;
            if (var11 < 0) {
                var2 = var3.hitboxWidths[var15 - 1];
            } else if (var11 > var15 - 1) {
                var2 = var3.hitboxWidths[var15 - 1];
            } else {
//#if DEV_W910I_1MB
                var2 = var3.hitboxWidths[5 + u_i_D_v];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var2 = var3.hitboxWidths[5 + u_i_C];
//#elif DEV_W910I_600KB
                var2 = var3.hitboxWidths[5 + u_i_C_v];
//#else
                var2 = var3.hitboxWidths[5 + u_i_D];
//#endif
            }

            var2 = var3.lateralPosition - var2;
            if (var14 < 0) {
                var10 = var3.hitboxWidths[var15 - 1];
            } else if (var14 > var15 - 1) {
                var10 = var3.hitboxWidths[var15 - 1];
            } else {
//#if DEV_W910I_1MB
                var10 = var3.hitboxWidths[5 - u_i_D_v];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var10 = var3.hitboxWidths[5 - u_i_C];
//#elif DEV_W910I_600KB
                var10 = var3.hitboxWidths[5 - u_i_C_v];
//#else
                var10 = var3.hitboxWidths[5 - u_i_D];
//#endif
            }

            var10 = var3.lateralPosition + var10;
            var11 = RacingGame.getLeftLaneBlockEdge(var3.segmentIndex);
//#if DEV_K800I_600KB || DEV_W910I_600KB
            label468:
//#elif DEV_K850I_600KB
            label467:
//#else
            label479:
//#endif
            if (var2 < var11) {
//#if DEV_W910I_1MB
                var3.u_i_A_v = 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var3.u_i_z = 1;
//#elif DEV_W910I_600KB
                var3.u_i_z_v = 1;
//#else
                var3.u_i_A = 1;
//#endif
                if ((RacingGame.u_ab_b[var3.segmentIndex] & 2) != 0) {
//#if DEV_W910I_1MB
                    if (var10 < var11 - RacingGame.u_i_as) {
                        var3.u_i_z_v = 2;
                        break label479;
//#elif DEV_K800I_600KB
                    if (var10 < var11 - RacingGame.u_i_at_l) {
                        var3.u_i_y = 2;
                        break label468;
//#elif DEV_W910I_600KB
                    if (var10 < var11 - RacingGame.u_i_as) {
                        var3.u_i_y_v = 2;
                        break label468;
//#elif DEV_K850I_600KB
                    if (var10 < var11 - RacingGame.u_i_at_l) {
                        var3.u_i_y = 2;
                        break label467;
//#else
                    if (var10 < var11 - RacingGame.u_i_at_l) {
                        var3.u_i_z = 2;
                        break label479;
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var2 >= var11 - RacingGame.u_i_as) {
                        var3.u_i_z_v = 3;
                        break label479;
//#elif DEV_K800I_600KB
                    if (var2 >= var11 - RacingGame.u_i_at_l) {
                        var3.u_i_y = 3;
                        break label468;
//#elif DEV_W910I_600KB
                    if (var2 >= var11 - RacingGame.u_i_as) {
                        var3.u_i_y_v = 3;
                        break label468;
//#elif DEV_K850I_600KB
                    if (var2 >= var11 - RacingGame.u_i_at_l) {
                        var3.u_i_y = 3;
                        break label467;
//#else
                    if (var2 >= var11 - RacingGame.u_i_at_l) {
                        var3.u_i_z = 3;
                        break label479;
//#endif
                    }
                } else if (var10 < var11) {
//#if DEV_W910I_1MB
                    var3.u_i_z_v = 2;
                    break label479;
//#elif DEV_K800I_600KB
                    var3.u_i_y = 2;
                    break label468;
//#elif DEV_W910I_600KB
                    var3.u_i_y_v = 2;
                    break label468;
//#elif DEV_K850I_600KB
                    var3.u_i_y = 2;
                    break label467;
//#else
                    var3.u_i_z = 2;
                    break label479;
//#endif
                }

//#if DEV_W910I_1MB
                var3.u_i_z_v = 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var3.u_i_y = 1;
//#elif DEV_W910I_600KB
                var3.u_i_y_v = 1;
//#else
                var3.u_i_z = 1;
//#endif
            }

            var11 = RacingGame.getRightLaneBlockEdge(var3.segmentIndex);
//#if DEV_K800I_600KB || DEV_W910I_600KB
            label459:
//#elif DEV_K850I_600KB
            label458:
//#else
            label470:
//#endif
            if (var10 > var11) {
//#if DEV_W910I_1MB
                var3.u_i_A_v = 2;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var3.u_i_z = 2;
//#elif DEV_W910I_600KB
                var3.u_i_z_v = 2;
//#else
                var3.u_i_A = 2;
//#endif
                if ((RacingGame.u_ab_b[var3.segmentIndex] & 1) != 0) {
//#if DEV_W910I_1MB
                    if (var2 > var11 + RacingGame.u_i_as) {
                        var3.u_i_z_v = 2;
                        break label470;
//#elif DEV_K800I_600KB
                    if (var2 > var11 + RacingGame.u_i_at_l) {
                        var3.u_i_y = 2;
                        break label459;
//#elif DEV_W910I_600KB
                    if (var2 > var11 + RacingGame.u_i_as) {
                        var3.u_i_y_v = 2;
                        break label459;
//#elif DEV_K850I_600KB
                    if (var2 > var11 + RacingGame.u_i_at_l) {
                        var3.u_i_y = 2;
                        break label458;
//#else
                    if (var2 > var11 + RacingGame.u_i_at_l) {
                        var3.u_i_z = 2;
                        break label470;
//#endif
                    }

//#if DEV_W910I_1MB
                    if (var10 <= var11 + RacingGame.u_i_as) {
                        var3.u_i_z_v = 3;
                        break label470;
//#elif DEV_K800I_600KB
                    if (var10 <= var11 + RacingGame.u_i_at_l) {
                        var3.u_i_y = 3;
                        break label459;
//#elif DEV_W910I_600KB
                    if (var10 <= var11 + RacingGame.u_i_as) {
                        var3.u_i_y_v = 3;
                        break label459;
//#elif DEV_K850I_600KB
                    if (var10 <= var11 + RacingGame.u_i_at_l) {
                        var3.u_i_y = 3;
                        break label458;
//#else
                    if (var10 <= var11 + RacingGame.u_i_at_l) {
                        var3.u_i_z = 3;
                        break label470;
//#endif
                    }
                } else if (var2 > var11) {
//#if DEV_W910I_1MB
                    var3.u_i_z_v = 2;
                    break label470;
//#elif DEV_K800I_600KB
                    var3.u_i_y = 2;
                    break label459;
//#elif DEV_W910I_600KB
                    var3.u_i_y_v = 2;
                    break label459;
//#elif DEV_K850I_600KB
                    var3.u_i_y = 2;
                    break label458;
//#else
                    var3.u_i_z = 2;
                    break label470;
//#endif
                }

//#if DEV_W910I_1MB
                var3.u_i_z_v = 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var3.u_i_y = 1;
//#elif DEV_W910I_600KB
                var3.u_i_y_v = 1;
//#else
                var3.u_i_z = 1;
//#endif
            }

            if (this.entityKind == 0 && isItemBoxEffectActive) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                RaceEffects.u_ot_a.um_a_74(var0);
                if (RaceEffects.u_ot_a.isStopped) {
                    RaceEffects.u_ot_a.um_b_219();
//#else
                RaceEffects.u_ob_a.um_a_74(var0);
                if (RaceEffects.u_ob_a.isStopped) {
                    RaceEffects.u_ob_a.um_b_219();
//#endif
                    isItemBoxEffectActive = false;
                }
            }

            if (this.entityKind == 0 && isRingEffectActive) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                RaceEffects.u_ot_c.um_a_74(var0);
                if (RaceEffects.u_ot_c.isStopped) {
                    RaceEffects.u_ot_c.um_b_219();
//#else
                RaceEffects.u_ob_c.um_a_74(var0);
                if (RaceEffects.u_ob_c.isStopped) {
                    RaceEffects.u_ob_c.um_b_219();
//#endif
                    isRingEffectActive = false;
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (this.entityKind == 0 && isCrashEffectActive && RacingGame.u_aot_a != null) {
                RacingGame.u_aot_a[0].um_a_74(var0);
                RacingGame.u_aot_a[1].um_a_74(var0);
                RacingGame.u_aot_a[2].um_a_74(var0);
                RacingGame.u_aot_a[3].um_a_74(var0);
                RacingGame.u_aot_a[4].um_a_74(var0);
                if (RacingGame.u_aot_a[4].isStopped) {
//#else
            if (this.entityKind == 0 && isCrashEffectActive && RacingGame.u_aob_a_l != null) {
                RacingGame.u_aob_a_l[0].um_a_74(var0);
                RacingGame.u_aob_a_l[1].um_a_74(var0);
                RacingGame.u_aob_a_l[2].um_a_74(var0);
                RacingGame.u_aob_a_l[3].um_a_74(var0);
                RacingGame.u_aob_a_l[4].um_a_74(var0);
                if (RacingGame.u_aob_a_l[4].isStopped) {
//#endif
                    isCrashEffectActive = false;
                }
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private void um_h_320(int var0) {
//#elif DEV_K850I_600KB
    private void um_h_321(int var0) {
//#else
    private void um_h_319(int var0) {
//#endif
        switch (var0) {
            case 0:
//#if DEV_W910I_1MB
                this.u_i_N_v = 3;
                this.u_i_O_v = this.u_i_S_v;
                this.u_i_S_v = 0;
                this.k_i_aI = 16384;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_M = 3;
                this.u_i_N = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#elif DEV_W910I_600KB
                this.u_i_M_v = 3;
                this.u_i_N_v = this.u_i_R_v;
                this.u_i_R_v = 0;
                this.itemUseDelay = 16384;
//#else
                this.u_i_N = 3;
                this.u_i_O = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#endif
                return;
            case 3:
//#if DEV_W910I_1MB
                this.u_i_N_v = 4;
                this.u_i_O_v = this.u_i_S_v;
                this.u_i_S_v = 0;
                this.k_i_aI = 16384;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_M = 4;
                this.u_i_N = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#elif DEV_W910I_600KB
                this.u_i_M_v = 4;
                this.u_i_N_v = this.u_i_R_v;
                this.u_i_R_v = 0;
                this.itemUseDelay = 16384;
//#else
                this.u_i_N = 4;
                this.u_i_O = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#endif
            default:
                return;
            case 6:
//#if DEV_W910I_1MB
                this.u_i_N_v = 5;
                this.u_i_O_v = this.u_i_S_v;
                this.u_i_S_v = 0;
                this.k_i_aI = 16384;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_M = 5;
                this.u_i_N = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#elif DEV_W910I_600KB
                this.u_i_M_v = 5;
                this.u_i_N_v = this.u_i_R_v;
                this.u_i_R_v = 0;
                this.itemUseDelay = 16384;
//#else
                this.u_i_N = 5;
                this.u_i_O = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
//#endif
        }
    }

    private boolean canUseItem() {
//#if DEV_K800I_600KB || DEV_K850I_600KB
        if (this.u_i_as != 0) {
//#elif DEV_W910I_600KB
        if (this.u_i_as_v != 0) {
//#else
        if (this.jumpType != 0) {
//#endif
            return false;
//#if DEV_W910I_1MB
        } else if (this.k_i_aG == 32) {
//#else
        } else if (this.powerState == 32) {
//#endif
            return false;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return this.u_z_d_v ? false : !RacingGame.isRaceFinished;
//#else
            return this.u_z_d_f ? false : !RacingGame.isRaceFinished;
//#endif
        }
    }

//#if DEV_W910I_1MB
    private void um_j_333() {
        this.km_g_599();
        this.k_i_aG = 0;
        this.km_b_455(false);
//#elif DEV_K800I_600KB
    private void um_j_332() {
        this.loseRings();
        this.powerState = 0;
        this.consumeTrailingItem(false);
//#elif DEV_W910I_600KB
    private void um_j_333() {
        this.loseRings();
        this.powerState = 0;
        this.consumeTrailingItem(false);
//#elif DEV_K850I_600KB
    private void um_j_334() {
        this.loseRings();
        this.powerState = 0;
        this.consumeTrailingItem(false);
//#else
    private void um_j_332() {
        this.km_g_599();
        this.powerState = 0;
        this.km_b_455(false);
//#endif
    }

    private boolean um_c_253() {
        RaceEntity var0 = this;
        int var1 = 0;
//#if DEV_W910I_1MB
        switch (var0.u_i_N_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        switch (var0.u_i_M) {
//#elif DEV_W910I_600KB
        switch (var0.u_i_M_v) {
//#else
        switch (var0.u_i_N) {
//#endif
            case 3:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                um_a_120(0, var0, 0, false);
//#else
                um_a_118(0, var0, 0, false);
//#endif
                var1 = 1;
                break;
            case 4:
                if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep != 6 && RacingGame.tutorialStep != 4) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    um_a_120(3, var0, 0, false);
//#else
                    um_a_118(3, var0, 0, false);
//#endif
                    var1 = 1;
                }
                break;
            case 5:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                um_a_120(6, var0, 0, false);
//#else
                um_a_118(6, var0, 0, false);
//#endif
                var1 = 1;
        }

        if (((var1) != 0)) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            var0.consumeTrailingItem(false);
//#else
            var0.km_b_455(false);
//#endif
            if (var0.entityKind == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                RacingGame.um_a_110(2, 17, false, 0);
//#else
                RacingGame.um_a_110(2, 22, false, 0);
//#endif
            }
        }

        if (((var1) != 0)) {
            return true;
        }

//#if DEV_W910I_1MB
        if (this.u_i_T_v > 0) {
            this.u_i_T_v = 50;
//#elif DEV_W910I_600KB
        if (this.u_i_S_v > 0) {
            this.u_i_S_v = 50;
//#else
        if (this.itemRouletteTimer > 0) {
            this.itemRouletteTimer = 50;
//#endif
            return false;
        }

//#if DEV_W910I_1MB
        if (this.u_i_S_v <= 0) {
//#elif DEV_W910I_600KB
        if (this.u_i_R_v <= 0) {
//#else
        if (this.itemUsesLeft <= 0) {
//#endif
            return false;
        }

        if (this.entityKind == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            RacingGame.um_a_110(2, 17, false, 0);
//#else
            RacingGame.um_a_110(2, 22, false, 0);
//#endif
        }

//#if DEV_W910I_1MB
        switch (this.u_i_M_v) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        switch (this.u_i_L) {
//#elif DEV_W910I_600KB
        switch (this.u_i_L_v) {
//#else
        switch (this.u_i_M) {
//#endif
            case 0:
            case 3:
            case 6:
//#if DEV_W910I_1MB
                this.um_h_320(this.u_i_M_v);
//#elif DEV_K800I_600KB
                this.um_h_319(this.u_i_L);
//#elif DEV_W910I_600KB
                this.um_h_320(this.u_i_L_v);
//#elif DEV_K850I_600KB
                this.um_h_321(this.u_i_L);
//#else
                this.um_h_319(this.u_i_M);
//#endif
                break;
            case 1:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    RacingGame.um_a_110(2, 22, false, 0);
//#else
                    RacingGame.um_a_110(2, 27, false, 0);
//#endif
                }

//#if DEV_W910I_1MB
                this.setPowerState(1, 18432 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1]);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.setPowerState(1, 18432 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1]);
//#elif DEV_W910I_600KB
                this.setPowerState(1, 18432 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1]);
//#else
                this.setPowerState(1, 18432 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1]);
//#endif
                break;
            case 2:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.um_b_221(0) != RacingGame.u_i_ay) {
//#else
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.um_b_221(0) != RacingGame.u_i_az_l) {
//#endif
                    RacingGame.um_a_74(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    RacingGame.u_i_az = 0;
                    RacingGame.um_a_110(0, RacingGame.u_i_ay, false, 0);
//#else
                    RacingGame.u_i_aA_l = 0;
                    RacingGame.um_a_110(0, RacingGame.u_i_az_l, false, 0);
//#endif
                }

//#if DEV_W910I_1MB
                this.setPowerState(2048, 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1]);
                int var2 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.setPowerState(2048, 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1]);
                int var2 = 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1];
//#elif DEV_W910I_600KB
                this.setPowerState(2048, 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1]);
                int var2 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1];
//#else
                this.setPowerState(2048, 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1]);
                int var2 = 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1];
//#endif
                boolean var3 = true;
                var1 = var2;
                this.boostTimer = var1;
                this.speed = this.speed * 115 / 100;
                this.targetSpeed = this.targetSpeed * 115 / 100;
                if (this.entityKind == 0) {
                    RacingGame.um_a_86(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    RacingGame.um_a_110(2, 13, false, 0);
//#else
                    RacingGame.um_a_110(2, 18, false, 0);
//#endif
                    um_a_110(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                }
                break;
            case 4:
//#if DEV_W910I_1MB
                this.u_ot_c_v.um_a_86(35, 0, 3000, 2);
//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                var0 = this;
                this.shieldBubbleRadius = 200;
                var0.shieldBubbleRingCount = 1;
                var0.shieldBubbleCycle = 1;
                var0.isShieldFlashing = false;
//#else
                this.u_ob_c_f.um_a_86(35, 0, 3000, 2);
//#endif
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    RacingGame.um_a_110(2, 21, false, 0);
//#else
                    RacingGame.um_a_110(2, 26, false, 0);
//#endif
                }

//#if DEV_W910I_1MB
                this.setPowerState(1024, 18432 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1]);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.setPowerState(1024, 18432 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1]);
//#elif DEV_W910I_600KB
                this.setPowerState(1024, 18432 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1]);
//#else
                this.setPowerState(1024, 18432 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1]);
//#endif
                break;
            case 5:
//#if DEV_W910I_1MB
                this.u_ot_c_v.um_a_86(33, 1, 3000, 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_ob_c_f.um_a_86(30, 1, 3000, 1);
//#elif DEV_W910I_600KB
                this.u_ot_c_v.um_a_86(30, 1, 3000, 1);
//#else
                this.u_ob_c_f.um_a_86(33, 1, 3000, 1);
//#endif
                break;
            case 7:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.um_b_221(0) != RacingGame.u_i_ay) {
//#else
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.um_b_221(0) != RacingGame.u_i_az_l) {
//#endif
                    RacingGame.um_a_74(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    RacingGame.u_i_az = 0;
                    RacingGame.um_a_110(0, RacingGame.u_i_ay, false, 0);
//#else
                    RacingGame.u_i_aA_l = 0;
                    RacingGame.um_a_110(0, RacingGame.u_i_az_l, false, 0);
//#endif
                }

//#if DEV_W910I_1MB
                this.u_ot_c_v.um_a_86(34, 2, 6000, 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_ob_c_f.um_a_86(31, 1, 6000, 1);
//#elif DEV_W910I_600KB
                this.u_ot_c_v.um_a_86(31, 1, 6000, 1);
//#else
                this.u_ob_c_f.um_a_86(34, 2, 6000, 1);
//#endif
                this.speed = this.speed * 105 / 100;
                this.targetSpeed = this.targetSpeed * 105 / 100;
                break;
            case 8:
                this.lateralPosition = 0;
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                    RacingGame.um_a_110(0, 4, true, 0);
//#else
                    RacingGame.um_a_110(0, 8, true, 0);
//#endif
                }

//#if DEV_W910I_1MB
                this.setPowerState(32, 19660 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1]);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.setPowerState(32, 19660 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1]);
//#elif DEV_W910I_600KB
                this.setPowerState(32, 19660 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1]);
//#else
                this.setPowerState(32, 19660 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1]);
//#endif
                this.speed = this.getTopSpeed() * 130 / 100;
                this.targetSpeed = this.speed;
//#if DEV_W910I_1MB
                int var4 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][1];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                int var4 = 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][1];
//#elif DEV_W910I_600KB
                int var4 = 9830 * UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][1];
//#else
                int var4 = 9830 * UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][1];
//#endif
                boolean var5 = true;
                var1 = var4;
                this.boostTimer = var1;
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                break;
            case 13:
                this.isIssuingAreaAttack = true;

                for (int var6 = 0; var6 < RacingGame.racers.length; var6++) {
                    if (!RacingGame.racers[var6].isIssuingAreaAttack
//#if DEV_W910I_1MB
                        && RacingGame.racers[var6].k_i_aG != 1
                        && RacingGame.racers[var6].k_i_aG != 1024
                        && RacingGame.racers[var6].k_i_aG != 32) {
//#else
                        && RacingGame.racers[var6].powerState != 1
                        && RacingGame.racers[var6].powerState != 1024
                        && RacingGame.racers[var6].powerState != 32) {
//#endif
                        if (RacingGame.racers[var6].entityKind == 0) {
                            RacingGame.racers[var6].setPowerState(128, 78640);
                        } else {
                            RacingGame.racers[var6].setPowerState(64, 19660);
                        }
                    }
                }

                this.isIssuingAreaAttack = false;
        }

//#if DEV_W910I_1MB
        this.u_i_S_v--;
        if (this.u_i_S_v <= 0) {
            this.u_i_P_v = this.u_i_M_v;
            this.u_i_Q_v = UIfc_o.u_i_a_o;
            this.u_i_M_v = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.itemUsesLeft--;
        if (this.itemUsesLeft <= 0) {
            this.lastUsedItem = this.u_i_L;
            this.lastUsedItemTimer = UIfc_p.u_i_a_p;
            this.u_i_L = -1;
//#elif DEV_W910I_600KB
        this.u_i_R_v--;
        if (this.u_i_R_v <= 0) {
            this.u_i_O_v = this.u_i_L_v;
            this.u_i_P_v = UIfc_o.u_i_a_o;
            this.u_i_L_v = -1;
//#else
        this.itemUsesLeft--;
        if (this.itemUsesLeft <= 0) {
            this.lastUsedItem = this.u_i_M;
            this.lastUsedItemTimer = UIfc_p.u_i_a_p;
            this.u_i_M = -1;
//#endif
        } else {
//#if DEV_W910I_1MB
            this.k_i_aI = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_M_v][2];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            this.itemUseDelay = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_L][2];
//#elif DEV_W910I_600KB
            this.itemUseDelay = UIfc_o.u_aaai_a_o[this.characterType][this.u_i_L_v][2];
//#else
            this.itemUseDelay = UIfc_p.u_aaai_a_p[this.characterType][this.u_i_M][2];
//#endif
        }

        return true;
    }

    private void setPowerState(int var0, int var1) {
//#if DEV_W910I_1MB
        switch (this.k_i_aG) {
//#else
        switch (this.powerState) {
//#endif
            case 1:
            case 4:
            case 1024:
                if (var0 == 256 || var0 == 512) {
                    return;
                }
                break;
            case 32:
                if (var0 == 256 || var0 == 512) {
                    return;
                }

                this.speed = this.getTopSpeed();
                this.targetSpeed = this.speed;
            case 256:
            case 512:
        }

        switch (var0) {
            case 1:
            case 4:
            case 32:
//#if DEV_W910I_1MB
                this.u_i_aL_v = 10;
                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                this.u_i_aL = 10;
                u_i_D = 0;
//#elif DEV_W910I_600KB
                this.u_i_aL_v = 10;
                u_i_D_v = 0;
//#else
                this.u_i_aL = 10;
                u_i_E = 0;
//#endif
                break;
            case 256:
                if (this.entityKind != 0 && this.speed > RacingGame.kmhToFixedMetersPerSecond(100)) {
                    this.speed = Math.min(RacingGame.kmhToFixedMetersPerSecond(60), this.speed >> 2);
                }
            case 2048:
            case 4096:
        }

//#if DEV_W910I_1MB
        this.k_i_aG = var0;
        this.k_i_aH = var1;
//#else
        this.powerState = var0;
        this.powerStateTimer = var1;
//#endif
    }

//#if DEV_W910I_1MB
    final void km_b_455(boolean var0) {
        if (this.u_i_O_v > 0 && var0) {
            this.u_ot_g.um_a_86(33, 6, 3000, 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    final void consumeTrailingItem(boolean var0) {
        if (this.u_i_N > 0 && var0) {
            this.u_ob_g.um_a_86(30, 6, 3000, 1);
//#elif DEV_W910I_600KB
    final void consumeTrailingItem(boolean var0) {
        if (this.u_i_N_v > 0 && var0) {
            this.u_ot_g.um_a_86(30, 6, 3000, 1);
//#else
    final void km_b_455(boolean var0) {
        if (this.u_i_O > 0 && var0) {
            this.u_ob_g.um_a_86(33, 6, 3000, 1);
//#endif
        }

//#if DEV_W910I_1MB
        this.u_i_O_v--;
        if (this.u_i_O_v <= 0) {
            this.u_i_N_v = -1;
            this.k_i_aI = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.u_i_N--;
        if (this.u_i_N <= 0) {
            this.u_i_M = -1;
            this.itemUseDelay = 0;
//#elif DEV_W910I_600KB
        this.u_i_N_v--;
        if (this.u_i_N_v <= 0) {
            this.u_i_M_v = -1;
            this.itemUseDelay = 0;
//#else
        this.u_i_O--;
        if (this.u_i_O <= 0) {
            this.u_i_N = -1;
            this.itemUseDelay = 0;
//#endif
        } else {
//#if DEV_W910I_1MB
            this.k_i_aI = 65536;
//#else
            this.itemUseDelay = 65536;
//#endif
        }
    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    final void deactivate() {
//#else
    final void km_d_546() {
//#endif
        if (this.entityKind == 2) {
//#if DEV_W910I_1MB
            if (this.u_i_P_v != -1) {
                RaceEffects.um_a_74(this.u_i_P_v);
//#elif DEV_W910I_600KB
            if (this.u_i_O_v != -1) {
                RaceEffects.um_a_74(this.u_i_O_v);
//#else
            if (this.lastUsedItem != -1) {
                RaceEffects.hidePopup(this.lastUsedItem);
//#endif
            }

            RaceEntity var0;
//#if DEV_W910I_1MB
            if (this.u_i_M_v == 3 && (var0 = RacingGame.um_a_73(this.k_i_aK)) != null) {
                var0.u_z_u_v = false;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.u_i_L == 3 && (var0 = RacingGame.um_a_70(this.projectileTargetId)) != null) {
                var0.isLockedOnByHoming = false;
//#elif DEV_W910I_600KB
            if (this.u_i_L_v == 3 && (var0 = RacingGame.um_a_73(this.projectileTargetId)) != null) {
                var0.u_z_u_v = false;
//#else
            if (this.u_i_M == 3 && (var0 = RacingGame.um_a_70(this.projectileTargetId)) != null) {
                var0.isLockedOnByHoming = false;
//#endif
            }

//#if DEV_W910I_1MB
            if (this.u_i_M_v == 6 && RacingGame.k_i_c == 42) {
                RacingGame.addDynamicRoadObject(3, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.u_i_L == 6 && RacingGame.gameState == 42) {
                RacingGame.addDynamicRoadObject(2, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
//#elif DEV_W910I_600KB
            if (this.u_i_L_v == 6 && RacingGame.gameState == 42) {
                RacingGame.addDynamicRoadObject(2, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
//#else
            if (this.u_i_M == 6 && RacingGame.gameState == 42) {
                RacingGame.addDynamicRoadObject(3, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
//#endif
            }
        }

        this.isActive = false;
    }

    static void deactivateAllProjectiles() {
        RaceEntity[] var0 = RacingGame.itemProjectiles;

        for (int var1 = 0; var1 < var0.length; var1++) {
            RaceEntity var2;
            if ((var2 = var0[var1]).isActive) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                var2.deactivate();
//#else
                var2.km_d_546();
//#endif
            }
        }
    }

    final void um_d_278(int var0) {
//#if DEV_W910I_1MB
        int var1 = this.u_i_M_v;
        if (this.k_i_aJ == 0) {
            this.u_i_T_v -= var0;
            this.u_i_T_v = Math.max(this.u_i_T_v, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        int var1 = this.u_i_L;
        if (this.projectileDirection == 0) {
            this.itemRouletteTimer -= var0;
            this.itemRouletteTimer = Math.max(this.itemRouletteTimer, 0);
//#elif DEV_W910I_600KB
        int var1 = this.u_i_L_v;
        if (this.projectileDirection == 0) {
            this.u_i_S_v -= var0;
            this.u_i_S_v = Math.max(this.u_i_S_v, 0);
//#else
        int var1 = this.u_i_M;
        if (this.projectileDirection == 0) {
            this.itemRouletteTimer -= var0;
            this.itemRouletteTimer = Math.max(this.itemRouletteTimer, 0);
//#endif
        }

//#if DEV_W910I_1MB
        if (this.u_i_T_v == 0) {
            this.km_d_546();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.itemRouletteTimer == 0) {
            this.deactivate();
//#elif DEV_W910I_600KB
        if (this.u_i_S_v == 0) {
            this.deactivate();
//#else
        if (this.itemRouletteTimer == 0) {
            this.km_d_546();
//#endif
        } else {
            if (var1 == 3
                && getSegmentDistance(
                        this.segmentIndex,
                        this.segmentProgress,
//#if DEV_W910I_1MB
                        RacingGame.um_b_223(this.k_i_aL).segmentIndex,
                        RacingGame.um_b_223(this.k_i_aL).segmentProgress
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        RacingGame.um_b_222(this.projectileOwnerId).segmentIndex,
                        RacingGame.um_b_222(this.projectileOwnerId).segmentProgress
//#elif DEV_W910I_600KB
                        RacingGame.um_b_223(this.projectileOwnerId).segmentIndex,
                        RacingGame.um_b_223(this.projectileOwnerId).segmentProgress
//#else
                        RacingGame.um_b_222(this.k_i_aL).segmentIndex,
                        RacingGame.um_b_222(this.k_i_aL).segmentProgress
//#endif
                    )
                    >= 1024
//#if DEV_W910I_1MB
                && this.k_i_aK == -1) {
//#else
                && this.projectileTargetId == -1) {
//#endif
                RaceEntity var2 = this;
//#if DEV_W910I_1MB
                int var3 = RacingGame.um_b_223(this.k_i_aL).racePosition - 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                int var3 = RacingGame.um_b_222(this.projectileOwnerId).racePosition - 1;
//#elif DEV_W910I_600KB
                int var3 = RacingGame.um_b_223(this.projectileOwnerId).racePosition - 1;
//#else
                int var3 = RacingGame.um_b_222(this.k_i_aL).racePosition - 1;
//#endif

                RaceEntity var4;
                while (true) {
                    if (var3 < 0) {
                        var4 = null;
                        break;
                    }

                    if (RacingGame.racers[var3].segmentIndex - var2.segmentIndex >= 0) {
                        int var5;
                        var4 = Math.abs(var5 = RacingGame.racers[var3].lateralPosition - var2.lateralPosition) == 0
                            ? RacingGame.racers[var3]
                            : RacingGame.racers[var3];
                        break;
                    }

                    var3--;
                }

                var2 = var4;
                if (var4 != null) {
//#if DEV_W910I_1MB
                    this.k_i_aK = var2.racerId;
                    if (this.segmentIndex < RacingGame.playerRacer.segmentIndex && this.k_i_aK == RacingGame.playerRacer.racerId) {
                        this.u_i_P_v = RaceEffects.um_a_65();
//#elif DEV_W910I_600KB
                    this.projectileTargetId = var2.racerId;
                    if (this.segmentIndex < RacingGame.playerRacer.segmentIndex && this.projectileTargetId == RacingGame.playerRacer.racerId) {
                        this.u_i_O_v = RaceEffects.um_a_65();
//#else
                    this.projectileTargetId = var2.racerId;
                    if (this.segmentIndex < RacingGame.playerRacer.segmentIndex && this.projectileTargetId == RacingGame.playerRacer.racerId) {
                        this.lastUsedItem = RaceEffects.findFreePopupRow();
//#endif
                        int var6 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
//#if DEV_W910I_1MB
                        RaceEffects.um_a_83(this.u_i_P_v, var6, 1);
//#elif DEV_W910I_600KB
                        RaceEffects.um_a_83(this.u_i_O_v, var6, 1);
//#else
                        RaceEffects.showPopup(this.lastUsedItem, var6, 1);
//#endif
                    }
                }
            }

            if (var1 == 6 || var1 == 0 || var1 == 3 || var1 == 11) {
                int var7 = var0;
                RaceEntity var8 = this;
                var0 = 0;
//#if DEV_W910I_1MB
                if (var8.u_i_B_v != 0) {
                    var8.km_d_546();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (var8.u_i_A != 0) {
                    var8.deactivate();
//#elif DEV_W910I_600KB
                if (var8.u_i_A_v != 0) {
                    var8.deactivate();
//#else
                if (var8.u_i_B != 0) {
                    var8.km_d_546();
//#endif
                } else {
                    label227: {
//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 0 || var8.u_i_M_v == 6) {
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * turnDistanceFactor);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH);
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 0 || var8.u_i_L_v == 6) {
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH_v);
//#else
                        if (var8.u_i_M == 0 || var8.u_i_M == 6) {
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * turnDistanceFactor);
//#endif
                            var7 = var8.headingAngle;
                            var0 = GameEngine.fixedMultiply(GameEngine.cos(var8.headingAngle - GameEngine.ANGLE_90), var8.distanceThisFrame);
//#if DEV_W910I_1MB
                        } else if (var8.k_i_aK == -1) {
//#else
                        } else if (var8.projectileTargetId == -1) {
//#endif
                            var8.speed = 341333;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH);
//#elif DEV_W910I_600KB
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH_v);
//#else
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * turnDistanceFactor);
//#endif
                            var0 = 0;
//#if DEV_W910I_1MB
                        } else if (var8.u_i_M_v == 3 || var8.u_i_M_v == 11) {
                            RaceEntity var9 = RacingGame.um_b_223(var8.k_i_aK);
                            if (var8.u_i_M_v == 3) {
                                if (var9.k_i_aG == 4) {
                                    var8.km_d_546();
                                    if (var8.k_i_aJ == 1) {
                                        RacingGame.playerRacer.u_i_K_v = 100 << 12;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        } else if (var8.u_i_L == 3 || var8.u_i_L == 11) {
                            RaceEntity var9 = RacingGame.um_b_222(var8.projectileTargetId);
                            if (var8.u_i_L == 3) {
                                if (var9.powerState == 4) {
                                    var8.deactivate();
                                    if (var8.projectileDirection == 1) {
                                        RacingGame.playerRacer.u_i_J = 100 << 12;
//#elif DEV_W910I_600KB
                        } else if (var8.u_i_L_v == 3 || var8.u_i_L_v == 11) {
                            RaceEntity var9 = RacingGame.um_b_223(var8.projectileTargetId);
                            if (var8.u_i_L_v == 3) {
                                if (var9.powerState == 4) {
                                    var8.deactivate();
                                    if (var8.projectileDirection == 1) {
                                        RacingGame.playerRacer.u_i_J_v = 100 << 12;
//#else
                        } else if (var8.u_i_M == 3 || var8.u_i_M == 11) {
                            RaceEntity var9 = RacingGame.um_b_222(var8.projectileTargetId);
                            if (var8.u_i_M == 3) {
                                if (var9.powerState == 4) {
                                    var8.km_d_546();
                                    if (var8.projectileDirection == 1) {
                                        RacingGame.playerRacer.u_i_K = 100 << 12;
//#endif
                                    }
                                    break label227;
                                }

                                var8.speed = 341333;
//#if DEV_W910I_1MB
                                if (var8.k_i_aJ == 1) {
//#else
                                if (var8.projectileDirection == 1) {
//#endif
                                    var8.speed = 0;
                                }
                            } else {
                                var8.speed = var9.speed + RacingGame.kmhToFixedMetersPerSecond(20);
                            }

//#if DEV_K800I_600KB || DEV_K850I_600KB
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH);
//#elif DEV_W910I_600KB
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bH_v);
//#else
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * turnDistanceFactor);
//#endif
                            int var10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if ((var10 = Math.abs(var8.um_a_177(var9))) == 0) {
//#else
                            if ((var10 = Math.abs(var8.um_a_134(var9))) == 0) {
//#endif
                                var10 = 1;
                            }

                            var0 = var8.distanceThisFrame;
                            var0 = (var8.distanceThisFrame << 12) / var10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_i_aI_v = var9.lateralPosition - var8.lateralPosition;
//#else
                            var8.u_i_aI = var9.lateralPosition - var8.lateralPosition;
//#endif
                            if (var0 == 0) {
                                var0 = 4096;
                            }

                            if (var7 == 0) {
                                var0 = 0;
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var10 = var8.u_i_aI_v;
                                var8.u_i_aI_v = (var8.u_i_aI_v << 12) / var7;
                                var8.u_i_aI_v = GameEngine.fixedToInt(var8.u_i_aI_v * var0);
                                if ((var0 = GameEngine.fixedToInt(var8.u_i_aI_v * var7)) > 200) {
//#else
                                var10 = var8.u_i_aI;
                                var8.u_i_aI = (var8.u_i_aI << 12) / var7;
                                var8.u_i_aI = GameEngine.fixedToInt(var8.u_i_aI * var0);
                                if ((var0 = GameEngine.fixedToInt(var8.u_i_aI * var7)) > 200) {
//#endif
                                    var0 = 200;
                                }

                                if (var0 < -200) {
                                    var0 = -200;
                                }
                            }
                        }

                        RaceEntity var11 = var8;
                        var8.previousSegmentProgress = var11.segmentProgress;
                        var11.previousSegmentIndex = var11.segmentIndex;
                        var11.previousLateralPosition = var11.lateralPosition;
                        var11.previousLap = var11.lap;
                        var11.previousSpeed = var11.speed;
                        var8.lateralPosition += var0;
//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 0 || var8.u_i_M_v == 6) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 0 || var8.u_i_L_v == 6) {
//#else
                        if (var8.u_i_M == 0 || var8.u_i_M == 6) {
//#endif
                            int var12 = RacingGame.segmentRoadFlags[var8.segmentIndex] & 1;
                            var0 = RacingGame.segmentRoadFlags[var8.segmentIndex] >> 1 & 1;
                            var7 = -RacingGame.roadHalfWidth + var12 * RacingGame.laneWidth - RacingGame.shoulderWidth;
                            var0 = RacingGame.roadHalfWidth - var0 * RacingGame.laneWidth + RacingGame.shoulderWidth;
                            if (var8.lateralPosition > var0 || var8.lateralPosition < var7) {
//#if DEV_W910I_1MB
                                if (var8.u_i_M_v == 6) {
                                    var8.km_d_546();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                if (var8.u_i_L == 6) {
                                    var8.deactivate();
//#elif DEV_W910I_600KB
                                if (var8.u_i_L_v == 6) {
                                    var8.deactivate();
//#else
                                if (var8.u_i_M == 6) {
                                    var8.km_d_546();
//#endif
                                    break label227;
                                }

                                var8.um_a_81(-var8.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                            }
                        }

                        var8.advanceAlongTrack(var8.distanceThisFrame);
//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 3 && var8.k_i_aK != -1) {
                            RaceEntity var13 = RacingGame.um_b_223(var8.k_i_aK);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 3 && var8.projectileTargetId != -1) {
                            RaceEntity var13 = RacingGame.um_b_222(var8.projectileTargetId);
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 3 && var8.projectileTargetId != -1) {
                            RaceEntity var13 = RacingGame.um_b_223(var8.projectileTargetId);
//#else
                        if (var8.u_i_M == 3 && var8.projectileTargetId != -1) {
                            RaceEntity var13 = RacingGame.um_b_222(var8.projectileTargetId);
//#endif
                            if (var8.segmentIndex > var13.segmentIndex
                                || var8.segmentIndex == var13.segmentIndex && var8.segmentProgress > var13.segmentProgress) {
                                var8.segmentIndex = var13.segmentIndex;
                                var8.segmentProgress = var13.segmentProgress;
                            }
                        }

//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 0 || var8.u_i_M_v == 6) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 0 || var8.u_i_L_v == 6) {
//#else
                        if (var8.u_i_M == 0 || var8.u_i_M == 6) {
//#endif
                            int var14 = var8.previousSegmentIndex;
                            if (var8.previousSegmentIndex != var8.segmentIndex) {
                                var0 = 0;
                                if (Math.abs(var7 = var8.segmentIndex - var14) > RacingGame.segmentCount >> 1) {
                                    if (var7 > 0) {
                                        var7 -= RacingGame.segmentCount;
                                    } else {
                                        var7 += RacingGame.segmentCount;
                                    }
                                }

                                while (var14 != var8.segmentIndex) {
                                    if (var7 > 0) {
                                        if (++var14 >= RacingGame.segmentCount) {
                                            var14 = 0;
                                        }

                                        var0 += RacingGame.segmentCurve[var14];
                                    } else if (var7 < 0) {
                                        if (--var14 < 0) {
                                            var14 = RacingGame.segmentCount;
                                        }

                                        var0 -= RacingGame.segmentCurve[var14];
                                    }
                                }

                                var8.um_a_81(var8.headingAngle + var0, RacingGame.MAX_HEADING_ANGLE);
                            }
                        }

//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 3 && var8.k_i_aJ != 1 && GameEngine.k_i_fg % 2 == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 3 && var8.projectileDirection != 1 && GameEngine.k_i_fg % 2 == 0) {
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 3 && var8.projectileDirection != 1 && GameEngine.k_i_fg % 2 == 0) {
//#else
                        if (var8.u_i_M == 3 && var8.projectileDirection != 1 && GameEngine.k_i_fg % 2 == 0) {
//#endif
                            RacingGame.addDynamicRoadObject(4, var8.segmentIndex, var8.lateralPosition, var8.segmentProgress, var8.heightAboveGround);
                        }

//#if DEV_W910I_1MB
                        if (var8.u_i_M_v == 6 && GameEngine.k_i_fg % 2 == 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        if (var8.u_i_L == 6 && GameEngine.k_i_fg % 2 == 0) {
//#elif DEV_W910I_600KB
                        if (var8.u_i_L_v == 6 && GameEngine.k_i_fg % 2 == 0) {
//#else
                        if (var8.u_i_M == 6 && GameEngine.k_i_fg % 2 == 0) {
//#endif
                            RacingGame.addDynamicRoadObject(5, var8.segmentIndex, var8.lateralPosition, var8.segmentProgress, var8.heightAboveGround);
                        }
                    }
                }
            }

//#if DEV_W910I_1MB
            if ((var1 == 0 || var1 == 3) && this.u_i_P_v != -1) {
//#elif DEV_W910I_600KB
            if ((var1 == 0 || var1 == 3) && this.u_i_O_v != -1) {
//#else
            if ((var1 == 0 || var1 == 3) && this.lastUsedItem != -1) {
//#endif
                if (this.segmentIndex < RacingGame.playerRacer.segmentIndex) {
                    int var15 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
//#if DEV_W910I_1MB
                    RaceEffects.um_a_80(this.u_i_P_v, var15);
//#elif DEV_W910I_600KB
                    RaceEffects.um_a_80(this.u_i_O_v, var15);
//#else
                    RaceEffects.setPopupX(this.lastUsedItem, var15);
//#endif
                    return;
                }

//#if DEV_W910I_1MB
                RaceEffects.um_a_74(this.u_i_P_v);
                this.u_i_P_v = -1;
//#elif DEV_W910I_600KB
                RaceEffects.um_a_74(this.u_i_O_v);
                this.u_i_O_v = -1;
//#else
                RaceEffects.hidePopup(this.lastUsedItem);
                this.lastUsedItem = -1;
//#endif
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static RaceEntity um_a_120(int var0, RaceEntity var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#else
    static RaceEntity um_a_118(int var0, RaceEntity var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#endif
        RaceEntity[] var4 = RacingGame.itemProjectiles;
        var3 = 0;

        RaceEntity var5;
        while (true) {
            if (var3 >= var4.length) {
                var5 = var4[0];
                break;
            }

            if (!var4[var3].isActive) {
                var5 = var4[var3];
                break;
            }

            var3++;
        }

        RaceEntity var6 = var5;
        var5.um_a_90(var1.lap, var1.segmentIndex, var1.segmentProgress, var1.lateralPosition, var1.distanceThisFrame);
        var6.hitboxWidths = new int[12];
        var6.hitboxWidths[0] = 100;
        var6.hitboxWidths[1] = 97;
        var6.hitboxWidths[2] = 93;
        var6.hitboxWidths[3] = 87;
        var6.hitboxWidths[4] = 82;
        var6.hitboxWidths[5] = 120;
        var6.hitboxWidths[6] = 82;
        var6.hitboxWidths[7] = 87;
        var6.hitboxWidths[8] = 93;
        var6.hitboxWidths[9] = 97;
        var6.hitboxWidths[10] = 100;
        var6.hitboxWidths[11] = 240;
//#if DEV_W910I_1MB
        var6.k_i_aJ = var2;
//#else
        var6.projectileDirection = var2;
//#endif
        var6.isActive = true;
//#if DEV_W910I_1MB
        var6.u_i_M_v = var0;
        var6.u_i_P_v = -1;
        var6.k_i_aL = var1.racerId;
        var6.u_i_T_v = 40960;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        var6.u_i_L = var0;
        var6.lastUsedItem = -1;
        var6.projectileOwnerId = var1.racerId;
        var6.itemRouletteTimer = 40960;
//#elif DEV_W910I_600KB
        var6.u_i_L_v = var0;
        var6.u_i_O_v = -1;
        var6.projectileOwnerId = var1.racerId;
        var6.u_i_S_v = 40960;
//#else
        var6.u_i_M = var0;
        var6.lastUsedItem = -1;
        var6.k_i_aL = var1.racerId;
        var6.itemRouletteTimer = 40960;
//#endif
        if (var0 == 6) {
//#if DEV_W910I_1MB
            var6.spriteId = 41;
            var6.u_i_T_v = 40960;
            var6.k_i_aK = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            var6.spriteId = 35;
            var6.itemRouletteTimer = 40960;
            var6.projectileTargetId = -1;
//#elif DEV_W910I_600KB
            var6.spriteId = 35;
            var6.u_i_S_v = 40960;
            var6.projectileTargetId = -1;
//#else
            var6.spriteId = 41;
            var6.itemRouletteTimer = 40960;
            var6.projectileTargetId = -1;
//#endif
            if (var1.entityKind == 0) {
                var6.um_a_81(var1.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                var6.um_a_81(RacingGame.segmentCurve[var6.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            var6.speed = 341333;
            var6.heightAboveGround = 0;
        } else if (var0 == 0) {
//#if DEV_W910I_1MB
            var6.spriteId = 39;
            var6.u_i_T_v = 20480;
            var6.k_i_aK = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            var6.spriteId = 33;
            var6.itemRouletteTimer = 20480;
            var6.projectileTargetId = -1;
//#elif DEV_W910I_600KB
            var6.spriteId = 33;
            var6.u_i_S_v = 20480;
            var6.projectileTargetId = -1;
//#else
            var6.spriteId = 39;
            var6.itemRouletteTimer = 20480;
            var6.projectileTargetId = -1;
//#endif
            if (var6.segmentIndex < RacingGame.playerRacer.segmentIndex && RacingGame.playerRacer.segmentIndex - var6.segmentIndex < 15) {
//#if DEV_W910I_1MB
                var6.u_i_P_v = RaceEffects.um_a_65();
//#elif DEV_W910I_600KB
                var6.u_i_O_v = RaceEffects.um_a_65();
//#else
                var6.lastUsedItem = RaceEffects.findFreePopupRow();
//#endif
                var0 = var6.lateralPosition - RacingGame.playerRacer.lateralPosition;
//#if DEV_W910I_1MB
                RaceEffects.um_a_83(var6.u_i_P_v, var0, 0);
//#elif DEV_W910I_600KB
                RaceEffects.um_a_83(var6.u_i_O_v, var0, 0);
//#else
                RaceEffects.showPopup(var6.lastUsedItem, var0, 0);
//#endif
            }

            if (var1.entityKind == 0) {
                var6.um_a_81(var1.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                var6.um_a_81(RacingGame.segmentCurve[var6.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            var6.speed = 341333;
            var6.heightAboveGround = 0;
        } else if (var0 == 3) {
            RaceEntity var7 = null;
            if (var2 == 1) {
                var7 = getRacerAtPosition(var1.getRankBehind());
            }

            if (RacingGame.selectedEventCategory == 6) {
                var7 = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0];
            }

            if (var7 != null) {
                if (var7 == RacingGame.playerRacer) {
                    int var8 = var6.segmentIndex - 10;
                    var6.segmentIndex = var8 < 0 ? 0 : var8;
                }

//#if DEV_W910I_1MB
                var7.u_om_a_v.um_a_86(33, 3, 1000, -1);
                var7.u_z_u_v = true;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                var7.u_od_a_f.um_a_86(30, 3, 1000, -1);
                var7.isLockedOnByHoming = true;
//#elif DEV_W910I_600KB
                var7.u_om_a_v.um_a_86(30, 3, 1000, -1);
                var7.u_z_u_v = true;
//#else
                var7.u_od_a_f.um_a_86(33, 3, 1000, -1);
                var7.isLockedOnByHoming = true;
//#endif
            }

//#if DEV_W910I_1MB
            var6.k_i_aK = var7 == null ? -1 : var7.racerId;
            var6.spriteId = 40;
//#elif DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            var6.projectileTargetId = var7 == null ? -1 : var7.racerId;
            var6.spriteId = 34;
//#else
            var6.projectileTargetId = var7 == null ? -1 : var7.racerId;
            var6.spriteId = 40;
//#endif
            var6.heightAboveGround = 150;
        }

        return var6;
    }

    final void um_e_294(int var0) {
        this.aiPaceMode = var0;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final int um_a_177(RaceEntity var0) {
//#else
    final int um_a_134(RaceEntity var0) {
//#endif
        int var1 = var0.segmentProgress;
        int var2 = var0.segmentIndex;
        int var3 = var0.lap;
        int var4 = this.segmentProgress;
        int var5 = this.segmentIndex;
        int var6 = this.lap;
        int var7 = (this.lap - var3) * RacingGame.segmentCount;
        int var8 = var5 - var2;
        int var9;
        return ((var9 = var7 + var8) << 10) + var4 - var1;
    }

    static RaceEntity getRacerAtPosition(int var0) {
        if (var0 >= 0 && var0 <= RacingGame.racers.length - 1) {
            for (int var1 = 0; var1 < RacingGame.racers.length; var1++) {
                if (RacingGame.racers[var1].racePosition == var0) {
                    return RacingGame.racers[var1];
                }
            }

            return null;
        } else {
            return null;
        }
    }

    final int getRankAhead() {
        return this.racePosition <= 0 ? -1 : this.racePosition - 1;
    }

    final int getRankBehind() {
        return this.racePosition >= RacingGame.racers.length + 1 ? -1 : this.racePosition + 1;
    }

    private boolean isOnGround() {
        return this.heightAboveGround == 0;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private void um_k_339() {
//#elif DEV_K850I_600KB
    private void um_k_340() {
//#else
    private void um_k_338() {
//#endif
        previousGear = this.currentGear;
        this.isDriftSparksActive = false;
        if (this.speed == 0) {
            this.currentGear = 1;
        } else {
            if (this.currentGear <= 0) {
                this.currentGear = 1;
            }

            while (this.currentGear < this.gearTopSpeeds.length - 1 && this.speed >= this.gearTopSpeeds[this.currentGear]) {
                this.currentGear++;
            }

            while (this.currentGear > 1 && this.speed < this.gearTopSpeeds[this.currentGear - 1]) {
                this.currentGear--;
            }
        }

        if (previousGear != this.currentGear) {
            if (this.currentGear > previousGear) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                upshiftTimer = 0;
//#else
                k_i_bC = 0;
//#endif
                return;
            }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
            upshiftTimer = -1;
//#else
            k_i_bC = -1;
//#endif
        }
    }

    public final void updateSteerLean() {
        int var0 = this.bodyAngle - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
        if (this.segmentIndex != RacingGame.cameraSegment) {
            for (int var1 = RacingGame.cameraSegment; var1 != this.segmentIndex; var0 -= RacingGame.segmentCurve[var1]) {
                var1 = RacingGame.nextSegment(var1);
            }
        }

        if (this.steerInput == 0) {
            var0 = 0;
        }

//#if DEV_W910I_1MB
        u_i_aS_v = u_i_D_v;
        u_i_D_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        u_i_aS = u_i_C;
        u_i_C = 0;
//#elif DEV_W910I_600KB
        u_i_aS_v = u_i_C_v;
        u_i_C_v = 0;
//#else
        u_i_aS = u_i_D;
        u_i_D = 0;
//#endif
        int var2;
        if ((var2 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> 11 == 0) {
            if (var0 < 0) {
                var0 = -RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }

            if (var0 > 0) {
                var0 = RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }
        }

        if (Math.abs((var2 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> 11) < RacingGame.SHARP_CURVE_ANGLE) {
            if (this.speed > RacingGame.kmhToFixedMetersPerSecond(200)) {
                if (var0 < 0) {
                    var0 = Math.max(-RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED, var0);
                }

                if (var0 > 0) {
                    var0 = Math.min(RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED, var0);
                }
            } else if (this.speed > RacingGame.kmhToFixedMetersPerSecond(100)) {
                if (var0 < 0) {
                    var0 = Math.max(-RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED, var0);
                }

                if (var0 > 0) {
                    var0 = Math.min(RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED, var0);
                }
            } else {
                if (var0 < 0) {
                    var0 = Math.max(-RacingGame.STRAIGHT_STEER_LIMIT_LOW_SPEED, var0);
                }

                if (var0 > 0) {
                    var0 = Math.min(RacingGame.STRAIGHT_STEER_LIMIT_LOW_SPEED, var0);
                }
            }
        }

//#if DEV_W910I_1MB
        if (this.k_i_aG == 32) {
            u_i_E_v++;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.powerState == 32) {
            u_i_D++;
//#elif DEV_W910I_600KB
        if (this.powerState == 32) {
            u_i_D_v++;
//#else
        if (this.powerState == 32) {
            u_i_E++;
//#endif
        } else {
//#if DEV_W910I_1MB
            label166: {
                if (this.u_i_B_v == 512) {
                    if (++u_i_E_v <= u_i_F_v) {
                        break label166;
//#elif DEV_K800I_600KB
            label166: {
                if (this.u_i_A == 512) {
                    if (++u_i_D <= u_i_E) {
                        break label166;
//#elif DEV_W910I_600KB
            label166: {
                if (this.u_i_A_v == 512) {
                    if (++u_i_D_v <= u_i_E_v) {
                        break label166;
//#elif DEV_K850I_600KB
            label147: {
                if (this.u_i_A == 512) {
                    if (++u_i_D <= u_i_E) {
                        break label147;
//#else
            label166: {
                if (this.u_i_B == 512) {
                    if (++u_i_E <= u_i_F) {
                        break label166;
//#endif
                    }
//#if DEV_W910I_1MB
                } else if (this.u_i_B_v == 16384 || this.k_i_aG == 1 || this.u_i_B_v == 1024 || this.u_i_B_v == 2048 || this.u_i_B_v == 4096) {
                    u_i_E_v++;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                } else if (this.u_i_A == 16384 || this.powerState == 1 || this.u_i_A == 1024 || this.u_i_A == 2048 || this.u_i_A == 4096) {
                    u_i_D++;
//#elif DEV_W910I_600KB
                } else if (this.u_i_A_v == 16384 || this.powerState == 1 || this.u_i_A_v == 1024 || this.u_i_A_v == 2048 || this.u_i_A_v == 4096) {
                    u_i_D_v++;
//#else
                } else if (this.u_i_B == 16384 || this.powerState == 1 || this.u_i_B == 1024 || this.u_i_B == 2048 || this.u_i_B == 4096) {
                    u_i_E++;
//#endif
                    int[] var3;
                    if (this == RacingGame.playerRacer) {
                        var3 = playerHitSpinFrames;
                    } else {
                        var3 = aiHitSpinFrames;
                    }

//#if DEV_W910I_1MB
                    if (u_i_E_v >= var3.length) {
                        this.u_i_aL_v = 10;
                        u_i_E_v = 0;
//#elif DEV_K800I_600KB
                    if (u_i_D >= var3.length) {
                        this.u_i_aL = 10;
                        u_i_D = 0;
//#elif DEV_W910I_600KB
                    if (u_i_D_v >= var3.length) {
                        this.u_i_aL_v = 10;
                        u_i_D_v = 0;
//#elif DEV_K850I_600KB
                    if (u_i_D < var3.length) {
                        break label147;
//#else
                    if (u_i_E >= var3.length) {
                        this.u_i_aL = 10;
                        u_i_E = 0;
//#endif
                    }
//#if DEV_K850I_600KB

                    this.u_i_aL = 10;
//#else
                    break label166;
//#endif
                }

//#if DEV_W910I_1MB
                u_i_E_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_D = 0;
//#elif DEV_W910I_600KB
                u_i_D_v = 0;
//#else
                u_i_E = 0;
//#endif
            }
        }

        if (var0 <= -RacingGame.STEER_ANGLE_LIMIT) {
//#if DEV_W910I_1MB
            u_i_D_v = -4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = -4;
//#elif DEV_W910I_600KB
            u_i_C_v = -4;
//#else
            u_i_D = -4;
//#endif
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
//#if DEV_W910I_1MB
            u_i_D_v = -3;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = -3;
//#elif DEV_W910I_600KB
            u_i_C_v = -3;
//#else
            u_i_D = -3;
//#endif
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
//#if DEV_W910I_1MB
            u_i_D_v = -2;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = -2;
//#elif DEV_W910I_600KB
            u_i_C_v = -2;
//#else
            u_i_D = -2;
//#endif
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
//#if DEV_W910I_1MB
            u_i_D_v = -1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = -1;
//#elif DEV_W910I_600KB
            u_i_C_v = -1;
//#else
            u_i_D = -1;
//#endif
        } else if (var0 >= RacingGame.STEER_ANGLE_LIMIT) {
//#if DEV_W910I_1MB
            u_i_D_v = 4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = 4;
//#elif DEV_W910I_600KB
            u_i_C_v = 4;
//#else
            u_i_D = 4;
//#endif
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
//#if DEV_W910I_1MB
            u_i_D_v = 3;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = 3;
//#elif DEV_W910I_600KB
            u_i_C_v = 3;
//#else
            u_i_D = 3;
//#endif
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
//#if DEV_W910I_1MB
            u_i_D_v = 2;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = 2;
//#elif DEV_W910I_600KB
            u_i_C_v = 2;
//#else
            u_i_D = 2;
//#endif
        } else if (var0 >= RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
//#if DEV_W910I_1MB
            u_i_D_v = 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_C = 1;
//#elif DEV_W910I_600KB
            u_i_C_v = 1;
//#else
            u_i_D = 1;
//#endif
        }

        switch (this.driftDirection) {
            case -1:
//#if DEV_W910I_1MB
                u_i_D_v = -4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = -4;
//#elif DEV_W910I_600KB
                u_i_C_v = -4;
//#else
                u_i_D = -4;
//#endif
                break;
            case 1:
//#if DEV_W910I_1MB
                u_i_D_v = 4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = 4;
//#elif DEV_W910I_600KB
                u_i_C_v = 4;
//#else
                u_i_D = 4;
//#endif
                break;
            default:
//#if DEV_W910I_1MB
                if (Math.abs(u_i_D_v) < 2) {
                    u_i_D_v = this.steerInput;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                if (Math.abs(u_i_C) < 2) {
                    u_i_C = this.steerInput;
//#elif DEV_W910I_600KB
                if (Math.abs(u_i_C_v) < 2) {
                    u_i_C_v = this.steerInput;
//#else
                if (Math.abs(u_i_D) < 2) {
                    u_i_D = this.steerInput;
//#endif
                }
        }

//#if DEV_W910I_1MB
        if (u_i_D_v < u_i_aS_v) {
            u_i_D_v = u_i_aS_v - 1;
        } else if (u_i_D_v > u_i_aS_v) {
            u_i_D_v = u_i_aS_v + 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (u_i_C < u_i_aS) {
            u_i_C = u_i_aS - 1;
        } else if (u_i_C > u_i_aS) {
            u_i_C = u_i_aS + 1;
//#elif DEV_W910I_600KB
        if (u_i_C_v < u_i_aS_v) {
            u_i_C_v = u_i_aS_v - 1;
        } else if (u_i_C_v > u_i_aS_v) {
            u_i_C_v = u_i_aS_v + 1;
//#else
        if (u_i_D < u_i_aS) {
            u_i_D = u_i_aS - 1;
        } else if (u_i_D > u_i_aS) {
            u_i_D = u_i_aS + 1;
//#endif
        }

        byte var4 = 3;
        if (this.driftDirection != 0) {
            var4 = 4;
        }

//#if DEV_W910I_1MB
        if (u_i_D_v > var4) {
            u_i_D_v = var4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (u_i_C > var4) {
            u_i_C = var4;
//#elif DEV_W910I_600KB
        if (u_i_C_v > var4) {
            u_i_C_v = var4;
//#else
        if (u_i_D > var4) {
            u_i_D = var4;
//#endif
        }

//#if DEV_W910I_1MB
        if (u_i_D_v < -var4) {
            u_i_D_v = -var4;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (u_i_C < -var4) {
            u_i_C = -var4;
//#elif DEV_W910I_600KB
        if (u_i_C_v < -var4) {
            u_i_C_v = -var4;
//#else
        if (u_i_D < -var4) {
            u_i_D = -var4;
//#endif
        }

        if (this.isDriftRecovering) {
            if (RacingGame.postDriftLeanFrame < 4) {
//#if DEV_W910I_1MB
                u_i_D_v = RacingGame.postDriftLeanDirection * 3;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = RacingGame.postDriftLeanDirection * 3;
//#elif DEV_W910I_600KB
                u_i_C_v = RacingGame.postDriftLeanDirection * 3;
//#else
                u_i_D = RacingGame.postDriftLeanDirection * 3;
//#endif
                return;
            }

            if (RacingGame.postDriftLeanFrame < 8) {
//#if DEV_W910I_1MB
                u_i_D_v = RacingGame.postDriftLeanDirection << 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = RacingGame.postDriftLeanDirection << 1;
//#elif DEV_W910I_600KB
                u_i_C_v = RacingGame.postDriftLeanDirection << 1;
//#else
                u_i_D = RacingGame.postDriftLeanDirection << 1;
//#endif
                return;
            }

            if (RacingGame.postDriftLeanFrame < 12) {
//#if DEV_W910I_1MB
                u_i_D_v = RacingGame.postDriftLeanDirection;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = RacingGame.postDriftLeanDirection;
//#elif DEV_W910I_600KB
                u_i_C_v = RacingGame.postDriftLeanDirection;
//#else
                u_i_D = RacingGame.postDriftLeanDirection;
//#endif
                return;
            }

            if (RacingGame.postDriftLeanFrame > 16) {
//#if DEV_W910I_1MB
                u_i_D_v = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_i_C = 0;
//#elif DEV_W910I_600KB
                u_i_C_v = 0;
//#else
                u_i_D = 0;
//#endif
            }
        }
    }

    private int getSurfaceType(int var0, boolean var1) {
        if (var0 >= RacingGame.segmentCount) {
            var0 -= RacingGame.segmentCount;
        }

        int var2 = RacingGame.segmentRoadsideImage[(var0 << 1) + 1];
//#if DEV_W910I_1MB
        if (var1 && this.u_i_z_v != 0 && this.u_i_z_v != 3) {
            var2 = RacingGame.findAngleForTan(this.u_i_A_v, var0, 12);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (var1 && this.u_i_y != 0 && this.u_i_y != 3) {
            var2 = RacingGame.findAngleForTan(this.u_i_z, var0, 12);
//#elif DEV_W910I_600KB
        if (var1 && this.u_i_y_v != 0 && this.u_i_y_v != 3) {
            var2 = RacingGame.findAngleForTan(this.u_i_z_v, var0, 12);
//#else
        if (var1 && this.u_i_z != 0 && this.u_i_z != 3) {
            var2 = RacingGame.findAngleForTan(this.u_i_A, var0, 12);
//#endif
        }

        return var2;
    }

    private static int lerpByRange(int var0, int var1, int var2, int var3, int var4) {
        if (var0 <= var1) {
            return var3;
        } else {
            return var0 >= var2 ? var4 : var3 + (var0 - var1) * (var4 - var3) / (var2 - var1);
        }
    }

    public final void updateDustEmission(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.isOnGround() && !this.u_z_r_v) {
//#else
        if (this.isOnGround() && !this.u_z_r) {
//#endif
            int var1 = RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1];
//#if DEV_W910I_1MB
            if (this.u_i_z_v != 0 && this.u_i_z_v != 3) {
                var1 = RacingGame.findAngleForTan(this.u_i_A_v, this.segmentIndex, 12);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.u_i_y != 0 && this.u_i_y != 3) {
                var1 = RacingGame.findAngleForTan(this.u_i_z, this.segmentIndex, 12);
//#elif DEV_W910I_600KB
            if (this.u_i_y_v != 0 && this.u_i_y_v != 3) {
                var1 = RacingGame.findAngleForTan(this.u_i_z_v, this.segmentIndex, 12);
//#else
            if (this.u_i_z != 0 && this.u_i_z != 3) {
                var1 = RacingGame.findAngleForTan(this.u_i_A, this.segmentIndex, 12);
//#endif
            }

//#if DEV_K850I_600KB
            if (var1 == 2) {
                this.um_a_108(
                    var0,
                    1,
                    this.speed > 0
                            && (u_i_F > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_C == 0 && this.targetSpeed < this.speed >> 1)
                        || RacingGame.startBoostCharge > 0
                        || this.driftDirection != 0
                );
            } else {
//#else
            if (var1 != 2) {
//#endif
                this.um_a_108(var0, 1, this.speed > 0 || RacingGame.startBoostCharge > 0 || this.driftDirection != 0);
//#if DEV_K850I_600KB
//#else
                return;
//#endif
            }
//#if DEV_W910I_1MB

            this.um_a_108(
                var0,
                1,
                this.speed > 0
                        && (u_i_G_v > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_D_v == 0 && this.targetSpeed < this.speed >> 1)
                    || RacingGame.startBoostCharge > 0
                    || this.driftDirection != 0
            );
//#elif DEV_K800I_600KB

            this.um_a_108(
                var0,
                1,
                this.speed > 0
                        && (u_i_F > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_C == 0 && this.targetSpeed < this.speed >> 1)
                    || RacingGame.startBoostCharge > 0
                    || this.driftDirection != 0
            );
//#elif DEV_W910I_600KB

            this.um_a_108(
                var0,
                1,
                this.speed > 0
                        && (u_i_F_v > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_C_v == 0 && this.targetSpeed < this.speed >> 1)
                    || RacingGame.startBoostCharge > 0
                    || this.driftDirection != 0
            );
//#elif DEV_K850I_600KB
//#else

            this.um_a_108(
                var0,
                1,
                this.speed > 0
                        && (u_i_G > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_D == 0 && this.targetSpeed < this.speed >> 1)
                    || RacingGame.startBoostCharge > 0
                    || this.driftDirection != 0
            );
//#endif
        } else {
            resetDustPuffs();
        }
    }

    private boolean um_a_81(int var0, int var1) {
        this.headingAngle = var0;
        if (this.headingAngle > var1) {
            this.headingAngle = var1;
            return false;
        } else if (this.headingAngle < -var1) {
            this.headingAngle = -var1;
            return false;
        } else {
            return true;
        }
    }

    private boolean um_b_228(int var0, int var1) {
        this.bodyAngle = var0;
        if (this.bodyAngle > var1) {
            this.bodyAngle = var1;
            return false;
        } else if (this.bodyAngle < -var1) {
            this.bodyAngle = -var1;
            return false;
        } else {
            return true;
        }
    }

    public static int trackUnitsToMeters(int var0) {
        return var0 * 10 >> 10;
    }

    public static int distanceInTrackUnits(int var0, int var1) {
        return GameEngine.fixedToInt(GameEngine.fixedMultiply(var0, var1) / 10 << 10);
    }

    private static int computeCosineFactor(int var0, int var1, int var2, int var3) {
        if (var0 < 15) {
            var0 = 15;
        } else if (var0 > 40) {
            var0 = 40;
        }

        var0 = -GameEngine.cos((var0 - 15) * GameEngine.ANGLE_180 / 25);
        var1 = GameEngine.cos(0);
        if ((var0 = (((var0 = var0 + var1) >> 1) * var3 + var1 * (GameEngine.FIXED_ONE - var3)) / var1) > GameEngine.FIXED_ONE) {
            var0 = GameEngine.FIXED_ONE;
        } else if (var0 < GameEngine.FIXED_ONE - var3) {
            var0 = GameEngine.FIXED_ONE - var3;
        }

        return var0;
    }

    private int getCrashSpinAngle() {
        int var0 = RacingGame.CRASH_SPIN_ANGLE_AT_HIGH_SPEED;
        int var1 = RacingGame.CRASH_SPIN_ANGLE_AT_LOW_SPEED;
        int var2 = RacingGame.CRASH_SPIN_HIGH_SPEED;
        int var3 = RacingGame.CRASH_SPIN_LOW_SPEED;
        int var4;
        if (this.speed < var3) {
            var4 = var1;
        } else if (this.speed > var2) {
            var4 = var0;
        } else {
            var4 = var1 + (this.speed - var3) * (var0 - var1) / (var2 - var3);
        }

        return var4;
    }

    private void advanceAlongTrack(int var0) {
//#if DEV_W910I_1MB
        boolean var1 = this.k_i_aG == 32;
//#else
        boolean var1 = this.powerState == 32;
//#endif
        this.moveAlongTrack(this.previousSegmentIndex, var0, false, var1);
    }

    private void moveAlongTrack(int var0, int var1, boolean param2, boolean param3) { int var3 = param3 ? 1 : 0; int var2 = param2 ? 1 : 0;
        if (this.entityKind == 0 && (var2 == 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (this.u_z_r_v && this.speed > 0) {
                if (this.u_z_s_v) {
//#else
            if (this.u_z_r && this.speed > 0) {
                if (this.u_z_s) {
//#endif
                    var2 = (RacingGame.moveByHeading(
                        this.segmentIndex, this.lateralPosition, this.segmentProgress, 100, RacerTuning.CRASH_SLIDE_ANGLE, false, (var3 != 0)
                    )) ? 1 : 0;
                } else {
                    var2 = (RacingGame.moveByHeading(
                        this.segmentIndex, this.lateralPosition, this.segmentProgress, 100, -RacerTuning.CRASH_SLIDE_ANGLE, false, (var3 != 0)
                    )) ? 1 : 0;
                }
            } else {
                if (var1 == 0) {
                    return;
                }

                var2 = ((RacingGame.moveByHeading(this.segmentIndex, this.lateralPosition, this.segmentProgress, var1, this.headingAngle, false, (var3 != 0))) ? 1 : 0);
            }

            this.segmentIndex = RacingGame.resultSegment;
            this.lateralPosition = RacingGame.resultLateral;
            this.segmentProgress = RacingGame.resultProgress;
            if (this.driftDirection != 0) {
                int var4 = Math.abs(this.lateralPosition - this.previousLateralPosition) / 3 * RacingGame.engineClassPercent / 100;
                boolean var5 = false;
                switch (this.steerInput) {
                    case -1:
                        if (this.driftDirection < 0) {
                            var5 = true;
//#if DEV_W910I_1MB
                            u_i_C_v = u_i_C_v + (RacingGame.frameDeltaFixed >> 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            u_i_B = u_i_B + (RacingGame.frameDeltaFixed >> 1);
//#elif DEV_W910I_600KB
                            u_i_B_v = u_i_B_v + (RacingGame.frameDeltaFixed >> 1);
//#else
                            u_i_C = u_i_C + (RacingGame.frameDeltaFixed >> 1);
//#endif
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw + GameEngine.fixedMultiply(3, GameEngine.maybeAngleUnitsPerDegree) / 2;
                        } else {
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw - GameEngine.fixedMultiply(1, GameEngine.maybeAngleUnitsPerDegree);
                        }
                        break;
                    case 0:
                        var4 = var4 * 3 >> 1;
                        var5 = true;
                        RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_DEFAULT;
                        break;
                    case 1:
                        if (this.driftDirection > 0) {
                            var5 = true;
//#if DEV_W910I_1MB
                            u_i_C_v = u_i_C_v + (RacingGame.frameDeltaFixed >> 1);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                            u_i_B = u_i_B + (RacingGame.frameDeltaFixed >> 1);
//#elif DEV_W910I_600KB
                            u_i_B_v = u_i_B_v + (RacingGame.frameDeltaFixed >> 1);
//#else
                            u_i_C = u_i_C + (RacingGame.frameDeltaFixed >> 1);
//#endif
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw + GameEngine.fixedMultiply(3, GameEngine.maybeAngleUnitsPerDegree) / 2;
                        } else {
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw - GameEngine.fixedMultiply(1, GameEngine.maybeAngleUnitsPerDegree);
                        }
                }

                if (RacingGame.driftCameraYaw > RacingGame.DRIFT_CAMERA_YAW_MAX) {
                    RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_MAX;
                }

                if (RacingGame.driftCameraYaw < RacingGame.DRIFT_CAMERA_YAW_MIN) {
                    RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_MIN;
                }

                this.lateralPosition = this.previousLateralPosition;
                if (var5) {
                    this.lateralPosition = this.lateralPosition + var4 * this.driftDirection;
                } else {
                    this.lateralPosition = this.lateralPosition - var4 * this.driftDirection;
                }
            }

            while (this.segmentProgress >= 1024) {
                this.segmentProgress -= 1024;
                this.segmentIndex++;
                if (this.segmentIndex >= RacingGame.segmentCount) {
                    this.lap++;
                    this.segmentIndex = 0;
                }
            }

            while (this.segmentProgress < 0) {
                this.segmentProgress += 1024;
                this.segmentIndex--;
                if (this.segmentIndex < 0) {
                    this.segmentIndex = RacingGame.segmentCount - 1;
                    this.lap--;
                }
            }

            if (var0 != this.segmentIndex) {
                var3 = this.bodyAngle - this.headingAngle;
                int var6 = 0;
                byte var7 = 1;
                if (var0 > this.segmentIndex && var0 - this.segmentIndex < RacingGame.segmentCount / 2
                    || var0 < this.segmentIndex && -(var0 - this.segmentIndex) > RacingGame.segmentCount / 2) {
                    var7 = -1;
                }

                for (int var8 = var0; var8 != this.segmentIndex; var6 += RacingGame.segmentCurve[var8]) {
                    if ((var8 += var7) >= RacingGame.segmentCount) {
                        var8 -= RacingGame.segmentCount;
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.resetSegmentMarks();
//#else
                        RacingGame.showOnDisplay();
//#endif
                        this.lap++;
                    } else if (var8 < 0) {
                        var8 += RacingGame.segmentCount;
                        this.lap--;
                        if (this.lap < 0) {
                            this.lap = 0;
                        }
                    }
                }

                if (this.driftDirection != 0) {
                    this.headingAngle += var6;
                    this.bodyAngle = this.headingAngle + var3;
                } else {
                    this.um_a_81(this.headingAngle + var6, RacingGame.MAX_HEADING_ANGLE);
                    this.um_b_228(this.headingAngle + var3, RacingGame.MAX_HEADING_ANGLE);
                }
            }

            if (((var2) != 0)) {
                var3 = ((this.getCrashSpinAngle()));
                if (this.lateralPosition > 0) {
                    var3 = -var3;
                }

                this.headingAngle = var3;
                this.bodyAngle = var3 >> 1;
//#if DEV_K850I_600KB
                return;
//#else
//#endif
            }
//#if DEV_K850I_600KB
        } else {
            if (var1 == 0) {
                return;
            }

//#else
        } else if (var1 != 0) {
//#endif
            var2 = Math.abs(var0 = RacingGame.segmentCurve[this.segmentIndex]);
            int var9;
            if ((var9 = GameEngine.fixedToInt(((var3 = ((1024 - var1))) * var2 << 12) / 1024)) != var2) {
                var2 -= var9;
            }

            if (var2 != 0) {
                int var10;
                int var11 = (var10 = GameEngine.fixedToInt(((var0 = RacingGame.ANGLE_UNITS_PER_RADIAN * var1) << 12) / var2))
                    + (RacingGame.segmentCurve[this.segmentIndex] > 0 ? this.lateralPosition : -this.lateralPosition);
                var0 = var1;
                if (var11 != 0) {
                    var0 = var10 * var1 / var11;
                }

                var1 = var0;
            }

            this.segmentProgress += var1;

            while (this.segmentProgress >= 1024) {
                this.segmentProgress -= 1024;
                this.segmentIndex++;
                if (this.segmentIndex >= RacingGame.segmentCount) {
                    this.lap++;
                    this.segmentIndex = 0;
                    if (this.entityKind == 0) {
//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
                        RacingGame.resetSegmentMarks();
//#else
                        RacingGame.showOnDisplay();
//#endif
                    }
                }
            }

            while (this.segmentProgress < 0) {
                this.segmentProgress += 1024;
                this.segmentIndex--;
                if (this.segmentIndex < 0) {
                    this.segmentIndex = RacingGame.segmentCount - 1;
                    this.lap--;
                }
            }
        }
    }

    final void correctPosition(int var0, int var1, int var2, int var3, int var4) {
        boolean var5 = RacingGame.maybeMoveLaterallyWithWalls(var0, var1, var2, var3, var4, false);
        this.segmentIndex = RacingGame.resultSegment;
        this.lateralPosition = RacingGame.resultLateral;
        this.segmentProgress = RacingGame.resultProgress;
        if (var0 != this.segmentIndex) {
            var2 = 0;
            if (Math.abs(var3 = this.segmentIndex - var0) > RacingGame.segmentCount >> 1) {
                if (var3 > 0) {
                    var3 -= RacingGame.segmentCount;
                } else {
                    var3 += RacingGame.segmentCount;
                }
            }

            while (var0 != this.segmentIndex) {
                if (var3 > 0) {
                    if (++var0 >= RacingGame.segmentCount) {
                        var0 = 0;
                        this.lap++;
                    }

                    var2 += RacingGame.segmentCurve[var0];
                } else if (var3 < 0) {
                    if (--var0 < 0) {
                        var0 = RacingGame.segmentCount;
                        this.lap--;
                    }

                    var2 -= RacingGame.segmentCurve[var0];
                }
            }

            if (this.driftDirection != 0) {
                this.headingAngle += var2;
                this.bodyAngle += var2;
            } else {
                this.um_a_81(this.headingAngle + var2, RacingGame.MAX_HEADING_ANGLE);
                this.um_b_228(this.headingAngle + var2, RacingGame.MAX_HEADING_ANGLE);
            }
        }

        if (var5) {
            var2 = this.getCrashSpinAngle();
            if (this.lateralPosition > 0) {
                var2 = -var2;
            }

            this.headingAngle = var2;
            this.bodyAngle = var2 >> 1;
        }
    }

    static int getSegmentDistance(int var0, int var1, int var2, int var3) {
        if (Math.abs(var0 = var0 - var2) > RacingGame.segmentCount >> 1) {
            if (var0 > 0) {
                var0 -= RacingGame.segmentCount;
            } else {
                var0 += RacingGame.segmentCount;
            }
        }

        return (var0 << 10) + var1 - var3;
    }

    private int getTrackBranch() {
        if (RacingGame.maybeBranchTableA != null && RacingGame.maybeBranchTableB != null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (this.segmentIndex >= RacingGame.um_g_311(0) && this.segmentIndex <= RacingGame.um_i_327(0)) {
//#elif DEV_K850I_600KB
            if (this.segmentIndex >= RacingGame.um_g_312(0) && this.segmentIndex <= RacingGame.um_i_328(0)) {
//#else
            if (this.segmentIndex >= RacingGame.um_g_310(0) && this.segmentIndex <= RacingGame.um_i_326(0)) {
//#endif
                return -1;
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                return this.segmentIndex >= RacingGame.um_h_319(0) && this.segmentIndex <= RacingGame.um_j_334(0) ? 1 : 0;
//#elif DEV_K850I_600KB
                return this.segmentIndex >= RacingGame.um_h_320(0) && this.segmentIndex <= RacingGame.um_j_335(0) ? 1 : 0;
//#else
                return this.segmentIndex >= RacingGame.um_h_318(0) && this.segmentIndex <= RacingGame.um_j_333(0) ? 1 : 0;
//#endif
            }
        } else {
            return 0;
        }
    }

    static int getRoadCenterLateral() {
        int var0 = RacingGame.laneDivisions >> 1;
        int var1 = RacingGame.segmentRoadFlags[0] & 1;
        int var2 = RacingGame.segmentRoadFlags[0] >> 1 & 1;
        return GameEngine.fixedToInt((-(var0 - var1) + (var0 - var2) << 12 >> 1) * RacingGame.roadHalfWidth);
    }

    private int getSteeringOverlayFrame() {
        byte var0 = -1;
//#if DEV_W910I_1MB
        if (this.k_i_aG == 32) {
//#else
        if (this.powerState == 32) {
//#endif
            return -1;
        }

//#if DEV_W910I_1MB
        if (u_i_D_v == -4) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (u_i_C == -4) {
//#elif DEV_W910I_600KB
        if (u_i_C_v == -4) {
//#else
        if (u_i_D == -4) {
//#endif
            if (this.steerInput == -1) {
                var0 = 48;
            } else if (this.steerInput == 1) {
                var0 = 46;
            } else {
                var0 = 47;
            }
//#if DEV_W910I_1MB
        } else if (u_i_D_v == 4) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        } else if (u_i_C == 4) {
//#elif DEV_W910I_600KB
        } else if (u_i_C_v == 4) {
//#else
        } else if (u_i_D == 4) {
//#endif
            if (this.steerInput == 1) {
                var0 = 45;
            } else if (this.steerInput == -1) {
                var0 = 43;
            } else {
                var0 = 44;
            }
        }

//#if DEV_W910I_1MB
        if (this.throttleMode == 1 && u_i_D_v == 0 && this.u_i_B_v != 16384) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        if (this.throttleMode == 1 && u_i_C == 0 && this.u_i_A != 16384) {
//#elif DEV_W910I_600KB
        if (this.throttleMode == 1 && u_i_C_v == 0 && this.u_i_A_v != 16384) {
//#else
        if (this.throttleMode == 1 && u_i_D == 0 && this.u_i_B != 16384) {
//#endif
            var0 = 23;
        }

        return var0;
    }

    static {
        int[] var0 = new int[]{0, 80, 10, 120, 10, UNUSED_QUARTER_FIXED_ONE, 80, 10, 100, 10, UNUSED_HALF_FIXED_ONE, 80, 10, 60, 10};
        var0 = new int[]{
            (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 5, UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG << 3, (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 10
        };
        var0 = new int[]{
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 5,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) << 3,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 10
        };
    }
}
