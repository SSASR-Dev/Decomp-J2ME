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
    private int throttleMode;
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
    private int u_i_aJ;
    private int u_i_aK;
    private int u_i_aL;
    private boolean u_z_q;
    int u_i_y;
    int u_i_z;
    boolean u_z_c;
    private boolean u_z_r;
    private boolean u_z_s;
    private int u_i_aM;
    int u_i_A;
    private int u_i_aN = 0;
    private RaceEntity u_oq_a = null;
    private int u_i_aO = -1;
    private int u_i_aP;
    static int u_i_B;
    static int u_i_C;
    static int u_i_D;
    static int k_i_aa;
    private int u_i_aQ;
    private int u_i_aR;
    private int u_i_aS;
    boolean u_z_d;
    private static int u_i_aT;
    private static int u_i_aU;
    static int u_i_F;
    static int u_i_G;
    private static int u_i_aV;
    private static int u_i_aW;
    private static int u_i_aX;
    private static boolean u_z_t;
    private static int u_i_aY;
    int racePosition;
    int k_i_aq;
    private int k_i_ar;
    private int k_i_as;
    private int k_i_at;
    static AnimatedSprite k_ok_a;
    static AnimatedSprite k_ok_b;
    static AnimatedSprite k_ok_c;
    static AlphaSpriteAnimator u_on_a;
    AlphaSpriteAnimator u_on_b;
    AlphaSpriteAnimator u_on_c;
    AlphaSpriteAnimator u_on_d;
    SpriteAnimator u_ob_a;
    AlphaSpriteAnimator u_on_e;
    SpriteAnimator u_ob_b;
    AlphaSpriteAnimator u_on_f;
    boolean u_z_e;
    boolean u_z_f;
    int u_i_J;
    int u_i_K;
    static AlphaSpriteAnimator k_oo_g;
    static SpriteAnimator k_oo_h;
    private static int[] u_ai_d = new int[8];
    private static int[] u_ai_e = new int[8];
    private static int[] u_ai_f = new int[8];
    private static int[] u_ai_g = new int[8];
    private static int u_i_bc = 0;
    private static int u_i_bd = 0;
    int u_i_L = -1;
    int forcedNextItem = -1;
    int trailingItemKind;
    int trailingItemCount;
    int lastUsedItem = -1;
    int lastUsedItemTimer;
    int ringCount = 0;
    private boolean isLockedOnByHoming = false;
    int itemUsesLeft;
    int itemRouletteTimer;
    int boostTimer;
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
    private static int UNUSED_SCALED_35 = 35 << DeviceConfig.fixedPointShift;
    private static int UNUSED_SCALED_19 = 19 << DeviceConfig.fixedPointShift;
    int aiPaceMode = -1;
    static final int u_i_ak = RacingGame.kmhToFixedMetersPerSecond(130);
    static final int u_i_al = RacingGame.kmhToFixedMetersPerSecond(150);
    static final int u_i_am = RacingGame.kmhToFixedMetersPerSecond(185);
    static final int u_i_an = RacingGame.kmhToFixedMetersPerSecond(215);
    static final int u_i_ao = RacingGame.kmhToFixedMetersPerSecond(195);
    static final int u_i_ap = RacingGame.kmhToFixedMetersPerSecond(215);
    static int u_i_aq;
    static int u_i_ar;
    static int u_i_as;
    private int u_i_bB;
    private boolean u_z_x = false;
    private boolean u_z_y;
    boolean u_z_k;
    int u_i_at;
    private static int u_i_bC;
    private static int u_i_bD;
    private static int u_i_bE;

    private boolean isLateralOverlap(RaceEntity racer, int var1, int var2) {
        return this.isLateralOverlapWide(racer, var1, var2, false);
    }

    private boolean isLateralOverlapWide(RaceEntity racer, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        RaceEntity racer2 = racer;
        if (racer.k_z_q) {
            return false;
        }

        int var5 = this.hitboxWidths[5];
        int var6 = this.hitboxWidths[5];
        if (((var3) != 0)) {
            var5 <<= 1;
            var6 <<= 1;
        }

        var3 = this.lateralPosition;
        int lateralPosition2 = racer2.lateralPosition;
        if (var3 == lateralPosition2) {
            return true;
        } else {
            return var3 <= lateralPosition2 || this.previousLateralPosition >= racer2.previousLateralPosition && var3 - var5 >= lateralPosition2 + var2
                ? var3 < lateralPosition2 && (this.previousLateralPosition > racer2.previousLateralPosition || var3 + var6 > lateralPosition2 - var1)
                : true;
        }
    }

    private boolean testRacerCollision(RaceEntity racer, boolean param1) { int var1 = param1 ? 1 : 0;
        if (this != racer && this.isActive && (!this.u_z_r || this.entityKind == 0)) {
            int var2 = ((racer.entityKind == 0 && RacingGame.startBoostCharge > 0) ? 1 : 0);
            racer = racer;
            int trackBranch = this.getTrackBranch();
            int trackBranch2 = racer.getTrackBranch();
            if (trackBranch != 0 && trackBranch != trackBranch2) {
                return false;
            }

            if (Math.abs(trackBranch = this.heightAboveGround - racer.heightAboveGround) > 100) {
                return false;
            }

            trackBranch = this.hitboxWidths[5];
            trackBranch2 = this.hitboxWidths[5];
            int var5 = this.hitboxWidths[11];
            int var6 = racer.hitboxWidths[5];
            int var7 = racer.hitboxWidths[5];
            int var8 = racer.hitboxWidths[11];
            int lateralPosition2 = this.lateralPosition;
            int lateralPosition3 = racer.lateralPosition;
            int segmentDistance = getSegmentDistance(this.segmentIndex, this.segmentProgress, racer.segmentIndex, racer.segmentProgress);
            int segmentDistance2 = getSegmentDistance(this.previousSegmentIndex, this.previousSegmentProgress, racer.previousSegmentIndex, racer.previousSegmentProgress);
            int var13;
            if (Math.abs(var13 = segmentDistance - segmentDistance2) >> 10 > RacingGame.segmentCount >> 1) {
                return false;
            }

            if (((var1) != 0)) {
                if (segmentDistance > 0 || segmentDistance < -5120) {
                    return false;
                }

                if (segmentDistance >= 0 && segmentDistance > 5120) {
                }
            }

            if (((var1) != 0)) {
                if (segmentDistance <= 0) {
                    if (this.isLateralOverlapWide(racer, var6, var7, (var1 != 0))) {
                        return true;
                    }

                    return false;
                }

                if (segmentDistance > 0) {
                }
            }

            var13 = Math.abs(var13 = racer.speed - this.speed);
            int bodyAngle2 = racer.bodyAngle;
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
            if (racer.entityKind == 0) {
                int var27 = GameEngine.cos(bodyAngle2);
                int var28 = GameEngine.cos(bodyAngle2 - GameEngine.ANGLE_90);
                int var29 = var8 * var27;
                var26 = (var8 >> 1) * var28;
                bodyAngle2 = GameEngine.fixedToInt(var29 + var6 * var28);
                var15 = GameEngine.fixedToInt(var29 - var7 * var28);
                var16 = GameEngine.fixedToInt(var26 - var6 * var27);
                var17 = GameEngine.fixedToInt(var26 + var7 * var27);
                var18 = GameEngine.fixedToInt(var6 * var28);
                var19 = GameEngine.fixedToInt(-var7 * var28);
                var20 = GameEngine.fixedToInt(-var26 - var6 * var27);
                var21 = GameEngine.fixedToInt(-var26 + var7 * var27);
                int var30 = bodyAngle2 - var19;
                int var31 = var15 - var18;
                var6 = -(var16 < var20 ? var16 : var20);
                var7 = var17 > var21 ? var17 : var21;
                var26 = var30 > var31 ? var30 : var31;
                var22 = -trackBranch;
                var23 = var5;
                var24 = trackBranch + trackBranch2;
                var25 = var5;
            } else {
                bodyAngle2 = 0;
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
                var22 = -trackBranch;
                var23 = var5;
                var24 = trackBranch + trackBranch2;
                var25 = var5;
            }

            if (segmentDistance2 >= 0 && segmentDistance2 - var26 < 0 && segmentDistance - var26 < 0) {
                if (this.isLateralOverlap(racer, var6, var7)) {
                    if ((var1 == 0)) {
                        if (this.previousLateralPosition < racer.previousLateralPosition) {
                            int var32 = lateralPosition3 - lateralPosition2 + var16;
                            int var33 = -segmentDistance + bodyAngle2;
                            int var34 = lateralPosition3 - lateralPosition2 + var20;
                            var26 = (byte)(-segmentDistance + var18);
                            int var35 = lateralPosition3 - lateralPosition2 + var17;
                            int var36 = -segmentDistance + var15;
                            if (GameEngine.intersectLineWithRect(var32, var33, var34, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var32, var33, var35, var36, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (lateralPosition3 + lateralPosition2) / 2;
                            this.lateralPosition = var1 - trackBranch2;
                            racer.lateralPosition = var1 + var6;
                            if (racer.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
                                    racer.applyHit(k_aai_a[2][0], var13, this);
                                }

                                this.applyHit(k_aai_a[2][1], var13, racer);
                            } else {
                                racer.applyHit(k_aai_a[2][1], var13, this);
                                this.applyHit(k_aai_a[2][1], var13, racer);
                            }
                        } else {
                            int var37 = lateralPosition3 - lateralPosition2 + var17;
                            int var38 = -segmentDistance + var15;
                            int var39 = lateralPosition3 - lateralPosition2 + var21;
                            var26 = (byte)(-segmentDistance + var19);
                            int var40 = lateralPosition3 - lateralPosition2 + var16;
                            int var41 = -segmentDistance + bodyAngle2;
                            if (GameEngine.intersectLineWithRect(var37, var38, var39, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var37, var38, var40, var41, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (lateralPosition3 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 + trackBranch;
                            racer.lateralPosition = var1 - var7;
                            if (racer.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
                                    racer.applyHit(k_aai_a[0][0], var13, this);
                                }

                                this.applyHit(k_aai_a[0][1], var13, racer);
                            } else {
                                racer.applyHit(k_aai_a[0][1], var13, this);
                                this.applyHit(k_aai_a[0][1], var13, racer);
                            }
                        }
                    }

                    return true;
                }
            } else if (segmentDistance2 >= 0 && segmentDistance - var26 < 0 && this.isLateralOverlap(racer, var6, var7)) {
                if ((var1 == 0)) {
                    int var42 = lateralPosition3 - lateralPosition2 + var17;
                    int var43 = -segmentDistance + var15;
                    int var44 = lateralPosition3 - lateralPosition2 + var21;
                    var26 = (byte)(-segmentDistance + var19);
                    int var45 = lateralPosition3 - lateralPosition2 + var16;
                    int var46 = -segmentDistance + bodyAngle2;
                    var1 = lateralPosition3 - lateralPosition2 + var20;
                    var2 = -segmentDistance + var18;
                    if (GameEngine.intersectLineWithRect(var42, var43, var44, var26, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var42, var43, var45, var46, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var45, var46, var1, var2, var22, var23, var24, var25) == 0) {
                        return false;
                    }

                    racer.applyHit(1, var13, this);
                    this.applyHit(8, var13, racer);
                }

                return true;
            }

            if (segmentDistance2 <= 0 && segmentDistance2 > -var5 && segmentDistance > -var5) {
                if (this.isLateralOverlap(racer, var6, var7)) {
                    if ((var1 == 0)) {
                        if (this.previousLateralPosition < racer.previousLateralPosition) {
                            int var47 = lateralPosition3 - lateralPosition2 + var20;
                            int var48 = -segmentDistance + var18;
                            int var49 = lateralPosition3 - lateralPosition2 + var16;
                            var26 = (byte)(-segmentDistance + bodyAngle2);
                            int var50 = lateralPosition3 - lateralPosition2 + var21;
                            int var51 = -segmentDistance + var19;
                            if (GameEngine.intersectLineWithRect(var47, var48, var49, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var47, var48, var50, var51, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (lateralPosition3 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 - trackBranch2;
                            racer.lateralPosition = var1 + var6;
                            if (racer.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
                                    racer.applyHit(k_aai_a[2][0], var13, this);
                                }

                                this.applyHit(k_aai_a[2][1], var13, racer);
                            } else {
                                racer.applyHit(k_aai_a[2][1], var13, this);
                                this.applyHit(k_aai_a[2][1], var13, racer);
                            }
                        } else {
                            int var52 = lateralPosition3 - lateralPosition2 + var21;
                            int var53 = -segmentDistance + var19;
                            int var54 = lateralPosition3 - lateralPosition2 + var17;
                            var26 = (byte)(-segmentDistance + var15);
                            int var55 = lateralPosition3 - lateralPosition2 + var20;
                            int var56 = -segmentDistance + var18;
                            if (GameEngine.intersectLineWithRect(var52, var53, var54, var26, var22, var23, var24, var25) == 0
                                && GameEngine.intersectLineWithRect(var52, var53, var55, var56, var22, var23, var24, var25) == 0) {
                                return false;
                            }

                            var1 = (lateralPosition3 + this.lateralPosition) / 2;
                            this.lateralPosition = var1 + trackBranch;
                            racer.lateralPosition = var1 - var7;
                            if (racer.entityKind == 0 && this.entityKind == 1) {
                                if ((var2 == 0)) {
                                    racer.applyHit(k_aai_a[0][0], var13, this);
                                }

                                this.applyHit(k_aai_a[0][1], var13, racer);
                            } else {
                                racer.applyHit(k_aai_a[0][0], var13, this);
                                this.applyHit(k_aai_a[0][1], var13, racer);
                            }
                        }
                    }

                    return true;
                }
            } else if (segmentDistance2 <= 0 && segmentDistance > -var5 && this.isLateralOverlap(racer, var6, var7)) {
                if ((var1 == 0)) {
                    int var57 = lateralPosition3 - lateralPosition2 + var21;
                    int var58 = -segmentDistance + var19;
                    int var59 = lateralPosition3 - lateralPosition2 + var17;
                    var26 = (byte)(-segmentDistance + var15);
                    int var60 = lateralPosition3 - lateralPosition2 + var20;
                    int var61 = -segmentDistance + var18;
                    var1 = lateralPosition3 - lateralPosition2 + var16;
                    var2 = -segmentDistance + bodyAngle2;
                    if (GameEngine.intersectLineWithRect(var57, var58, var59, var26, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var57, var58, var60, var61, var22, var23, var24, var25) == 0
                        && GameEngine.intersectLineWithRect(var60, var61, var1, var2, var22, var23, var24, var25) == 0) {
                        return false;
                    }

                    racer.applyHit(8, var13, this);
                    this.applyHit(1, var13, racer);
                }

                return true;
            }

            return false;
        } else {
            return false;
        }
    }

    final void um_a_190(boolean param0) { int var0 = param0 ? 1 : 0;
        if (!RacingGame.isRaceFinished && !this.k_z_q) {
            if (RacingGame.selectedEventCategory != 6 || this.entityKind == 0) {
                var0 = 5 + u_i_C;
                int var1 = 5 - u_i_C;
                int length = this.hitboxWidths.length;
                if (var0 < 0) {
                    var0 = (this.hitboxWidths[length - 1]);
                } else if (var0 > length - 1) {
                    var0 = (this.hitboxWidths[length - 1]);
                } else {
                    var0 = (this.hitboxWidths[5 + u_i_C]);
                }

                if (var1 < 0) {
                    var1 = this.hitboxWidths[length - 1];
                } else if (var1 > length - 1) {
                    var1 = this.hitboxWidths[length - 1];
                } else {
                    var1 = this.hitboxWidths[5 - u_i_C];
                }

                length = this.lateralPosition - var0;
                int var3 = this.lateralPosition + var1;
                int var4 = RacingGame.segmentRoadFlags[this.segmentIndex] & 1;
                int var5 = RacingGame.segmentRoadFlags[this.segmentIndex] >> 1 & 1;
                var4 = -RacingGame.roadHalfWidth + var4 * RacingGame.laneWidth - RacingGame.shoulderWidth;
                var5 = RacingGame.roadHalfWidth - var5 * RacingGame.laneWidth + RacingGame.shoulderWidth;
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

                boolean var6 = this.u_i_at != 0;

                for (int var7 = 0; var7 < RacingGame.objectSlotsPerSegment; var7++) {
                    int var8;
                    int var9 = (var8 = RacingGame.u_as_b[this.segmentIndex * RacingGame.objectSlotsPerSegment + var7]) & 15;
                    int var10;
                    if ((var10 = var8 & 61440) == 16384) {
                        this.hitBoostPad(length, var3, var9);
                    } else if (var10 == 40960) {
                        this.hitHazard(length, var3, var9);
                    } else if (var10 == 20480) {
                        this.triggerMarkerJump(length, var3, var9);
                    } else if (var10 == 28672) {
                        this.hitJumpRamp(length, var3, var9);
                    } else if (var10 == 4096) {
                        if (RacingGame.getSceneryCollisionRange(var8, this.segmentIndex)) {
                            var5 = RacingGame.u_i_ae;
                            int var11 = RacingGame.u_i_af;
                            var9 = var5;
                            int var12 = var11;
                            var5 = Math.min(var9, var12);
                            var9 = (var11 = Math.max(var9, var12)) - length;
                            var10 = var3 - var5;
                            if ((var8 & 0xFF) > 2) {
                                if (var11 < 0 && var9 > 0) {
                                    this.lateralPosition = var11 + var0;
                                    this.previousLateralPosition = this.lateralPosition;
                                    label299:
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            var8 = this.headingAngle;
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
                                                break label299;
                                            }
                                        }

                                        this.applyHit(64, this.speed, null);
                                    }

                                    if (this.entityKind == 2 && this.u_i_L == 0) {
                                        this.um_a_79(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                } else if (var5 > 0 && var10 > 0) {
                                    this.lateralPosition = var5 - var1;
                                    this.previousLateralPosition = this.lateralPosition;
                                    label306:
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            var8 = (short)(this.headingAngle);
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
                                                break label306;
                                            }
                                        }

                                        this.applyHit(128, this.speed, null);
                                    }

                                    if (this.entityKind == 2 && this.u_i_L == 0) {
                                        this.um_a_79(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                }
                            }
                        } else if ((var8 & 0xFF) == RacingGame.u_i_U) {
                            boolean var13 = RacingGame.u_ai_p[this.segmentIndex] != 1 && RacingGame.selectedEventCategory == 0;
                            int var14 = (var5 = ((var8 & 2048) != 0 ? RacingGame.u_i_T : RacingGame.u_i_S) - 128) + 256;
                            boolean var15 = RacingGame.u_i_V == 3;
                            if (var13 && (!var6 || var15) && rangesOverlap(length, var3, var5, var14)) {
                                if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
                                    if (this.entityKind == 0 && RacingGame.u_i_V == 3) {
                                        isCrashEffectActive = true;
                                        RacingGame.km_a_148(0, 15, false, 0);
                                        RacingGame.u_aon_a[0].um_b_240();
                                        RacingGame.u_aon_a[1].um_b_240();
                                        RacingGame.u_aon_a[2].um_b_240();
                                        RacingGame.u_aon_a[3].um_b_240();
                                        RacingGame.u_aon_a[4].um_b_240();
                                        if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80)) {
                                            this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                                        }
                                    } else if (RacingGame.u_i_V != 13 || RacingGame.movingHazardAnimator.elapsedTime >= 2600) {
                                        this.applyHit(16384, this.speed, null);
                                    }

                                    if (RacingGame.u_i_V != 13) {
                                        RacingGame.u_ai_p[this.segmentIndex] = 1;
                                    }
                                } else if (this.entityKind == 0 && RacingGame.u_i_V == 3) {
                                    isCrashEffectActive = true;
                                    RacingGame.km_a_148(0, 15, false, 0);
                                    RacingGame.u_aon_a[0].um_b_240();
                                    RacingGame.u_aon_a[1].um_b_240();
                                    RacingGame.u_aon_a[2].um_b_240();
                                    RacingGame.u_aon_a[3].um_b_240();
                                    RacingGame.u_aon_a[4].um_b_240();
                                    RacingGame.u_ai_p[this.segmentIndex] = 1;
                                }
                            }
                        }
                    } else if ((var8 & 61440) == 8192
                        && RacingGame.isEventObjectForCurrentVariant(var8)
                        && RacingGame.um_s_414(var8) == RacingGame.playerRacer.lap) {
                        int var16 = var8 & 0xFF;
                        if (RacingGame.getSceneryCollisionRange(
                            var9 = RacingGame.eventExtraInts[RacingGame.um_n_390(0)][RacingGame.um_o_396(0)][var16], this.segmentIndex
                        )) {
                            var5 = RacingGame.u_i_ae;
                            int var17 = RacingGame.u_i_af;
                            var9 = RacingGame.u_i_af - length;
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
                                    var5 = length;
                                    RaceEntity var19 = this;
                                    if (this.entityKind != 2 && (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep == 4)) {
                                        var16 = -1536 + (var9 << 9);
                                        boolean var20 = (RacingGame.u_ab_c[var19.segmentIndex] & 1 << var9) == 0;
                                        var19.u_i_bB = -1;
                                        RacingGame.u_ai_d[var9] = -9999;
                                        if (var20 && rangesOverlap(var5, var18, var16 - 128, var16 + 128)) {
                                            if (var19.entityKind == 0 && var19.u_i_L != -1 && var19.trailingItemKind != -1) {
                                                isItemBoxEffectActive = true;
                                                RacingGame.km_a_148(0, 19, false, 7);
                                            }

                                            if (var19.u_i_L == -1 && var19.trailingItemKind == -1) {
                                                var19.itemRouletteTimer = 8192;
                                                if (var10 >= 0 && var10 < 9) {
                                                    var19.forcedNextItem = var10;
                                                } else {
                                                    var19.forcedNextItem = -1;
                                                }
                                            }

                                            if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 4) {
                                                var19.itemRouletteTimer = 8192;
                                                var19.forcedNextItem = 3;
                                                RaceEntity racer;
                                                (racer = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0]).isActive = true;
                                                racer.segmentIndex = (RacingGame.playerRacer.segmentIndex + 5) % RacingGame.segmentCount;
                                                RacingGame.racers[0] = racer;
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
                                        var5 = length;
                                        RaceEntity var23 = this;
                                        if (this.entityKind != 2) {
                                            var16 = -1536 + (var9 << 9);
                                            boolean var24 = (RacingGame.u_ab_d[var23.segmentIndex] & 1 << var9) == 0;
                                            short var25 = 128;
                                            if (var22) {
                                                var25 = 250;
                                                if (var23.u_i_at != 7 && var23.u_i_at != 3 && var23.u_i_at != 2) {
                                                    continue;
                                                }
                                            }

                                            if (var24 && rangesOverlap(var5, var18, var16 - var25, var16 + var25)) {
                                                if (var23.entityKind == 0) {
                                                    isRingEffectActive = true;
                                                    RacingGame.km_a_148(0, 25, false, var22 ? 0 : 15);
                                                }

                                                if (var22) {
                                                    var23.ringCount += 10;
                                                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 8) {
                                                        RacingGame.isFireHeldAtStart = RacingGame.TUTORIAL_STEP_DONE_TIME;
                                                    }
                                                } else {
                                                    var23.ringCount++;
                                                }

                                                if (var23.ringCount > 10 && RacingGame.selectedEventCategory != 2) {
                                                    var23.ringCount = 10;
                                                }

                                                if (var23.ringCount > RacingGame.ringLimit && RacingGame.selectedEventCategory == 2) {
                                                    var23.ringCount = RacingGame.ringLimit;
                                                }

                                                RacingGame.u_ab_d[var23.segmentIndex] = (byte)(RacingGame.u_ab_d[var23.segmentIndex] | 1 << var9 & 0xFF);
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    this.hitBoostPad(length, var3, var5);
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                default:
                                    break;
                                case 7:
                                    if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 8) {
                                        this.triggerMarkerJump(length, var3, var5);
                                    }
                                    break;
                                case 8:
                                    this.hitJumpRamp(length, var3, var5);
                                    break;
                                case 11:
                                    this.hitHazard(length, var3, var5);
                            }
                        }
                    }
                }

                if (RacingGame.dynamicRoadObjects != null) {
                    byte var26 = -1;

                    label290:
                    for (byte var27 = 0; var27 < RacingGame.dynamicRoadObjects.length; var27 += 4) {
                        int var28 = RacingGame.dynamicRoadObjects[var27] & 65535;
                        int var29 = RacingGame.dynamicRoadObjects[var27] >>> 24;
                        if (this.segmentIndex == var28 && this.segmentProgress > 400) {
                            short var30 = 256;
                            switch (var29) {
                                case 2:
                                case 3:
                                    var30 = 2048;
                                default:
                                    int var31 = (var5 = -(var30 >> 1) + RacingGame.dynamicRoadObjects[var27 + 1]) + var30;
                                    if (rangesOverlap(length, var3, var5, var31)) {
                                        if (var29 == 1) {
                                            if (this.characterType == 5) {
                                                break label290;
                                            }

                                            RacingGame.addDynamicRoadObject(
                                                2, var28, RacingGame.dynamicRoadObjects[var27 + 1], RacingGame.dynamicRoadObjects[var27 + 2], 0
                                            );
                                            var26 = var27;
                                        }

                                        if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
                                            this.applyHit(16384, 0, null);
                                            if ((var29 == 2 || var29 == 3) && !this.u_z_k) {
                                                this.u_z_k = true;
                                                this.heightAboveGround = 0;
                                                this.u_i_at = 6;
                                            }
                                        }
                                        break label290;
                                    }
                                case 4:
                                case 5:
                            }
                        }
                    }

                    if (var26 != -1) {
                        RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var26, 4);
                    }
                }
            }
        }
    }

    private void loseRings() {
        if (RacingGame.selectedEventCategory != 6) {
            if (this.u_ob_a != null) {
                SpriteAnimator var0 = this.u_ob_a;
                if (this.u_ob_a.isStopped && this.ringCount > 0) {
                    this.u_ob_a.um_a_85(29, 2, 3000, 1);
                }

                this.ringCount = 0;
            }
        }
    }

    private void hitJumpRamp(int var0, int var1, int var2) {
        if (this.entityKind == 0 && this.speed < RacingGame.MIN_PLAYER_SPEED) {
            this.speed = this.targetSpeed = RacingGame.MIN_PLAYER_SPEED << 1;
        }

        if (this.entityKind != 0 || this.heightAboveGround <= 512) {
            var2 = -1536 + (var2 << 9);
            if (rangesOverlap(var0, var1, var2 - 820, var2 + 820)) {
                this.u_i_at = 3;
                var0 = (this.getTopSpeed() << 3) / 10;
                this.u_i_aL = 1024 << DeviceConfig.fixedPointShift;
                if (this.entityKind == 0) {
                    this.u_i_aL = (this.boostTimer <= 0 && this.speed < var0 ? 512 : 1024) << DeviceConfig.fixedPointShift;
                }

                if (this.entityKind == 0 && this.boostTimer <= 0 && this.heightAboveGround <= 0 && this.speed < var0) {
                    this.speed >>= 4;
                    this.u_i_aL = this.speed;
                }

                if (this.boostTimer > 0 || this.speed >= var0) {
                    this.speed = Math.min(RacingGame.kmhToFixedMetersPerSecond(150), this.speed);
                }

                k_i_bw = 0;
                this.throttleMode = 2;
                this.u_z_r = false;
            }
        }
    }

    private void triggerMarkerJump(int var0, int var1, int var2) {
        if (this.powerState != 32) {
            boolean var3 = this.u_i_at != 0;
            var2 = -1536 + (var2 << 9);
            if (!var3 && rangesOverlap(var0, var1, var2 - 160, var2 + 160) && this.u_i_at == 0) {
                this.u_i_at = 7;
            }
        }
    }

    private void hitBoostPad(int var0, int var1, int var2) {
        if (this.powerState != 32) {
            if (RacingGame.selectedEventCategory != 6) {
                boolean var3 = this.u_i_at != 0;
                int var4;
                var2 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4)) {
                    this.boostTimer = 4096;
                    if (this.entityKind == 0) {
                        this.speed = Math.max(RacingGame.kmhToFixedMetersPerSecond(135), this.speed);
                        RacingGame.um_a_85(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                        RacingGame.km_a_148(0, 18, false, 0);
                        um_a_111(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                    }
                }
            }
        }
    }

    private void hitHazard(int var0, int var1, int var2) {
        if (this.powerState != 1 && this.powerState != 32) {
            if (RacingGame.selectedEventCategory != 6) {
                boolean var3 = this.u_i_at != 0;
                int var4;
                var2 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
                if (!var3 && rangesOverlap(var0, var1, var2 - var4, var2 + var4) && this.u_i_A != 16384) {
                    this.applyHit(16384, this.speed, null);
                }
            }
        }
    }

    final void applyHit(int var0, int var1, RaceEntity racer) {
        if (!this.u_z_r) {
            this.u_z_c = true;
            this.u_z_r = false;
            boolean var3 = false;
            boolean var4 = false;
            if ((var0 & 32) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_85(1000, 1, 0, 4);
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 1) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 2) != 0) {
                if (this.entityKind == 0) {
                    um_a_111(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (racer == null || racer.entityKind != 1) {
                    var3 = true;
                } else if (racer.mass > this.mass) {
                    this.lateralPosition += 100;
                } else {
                    racer.lateralPosition -= 100;
                }

                this.lateralBump = 10;
                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 4) != 0) {
                if (this.entityKind == 0) {
                    um_a_111(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (racer == null || racer.entityKind != 1) {
                    var4 = true;
                } else if (racer.mass > this.mass) {
                    this.lateralPosition -= 100;
                } else {
                    racer.lateralPosition += 100;
                }

                this.lateralBump = -10;
                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 8) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 64) != 0) {
                if (this.entityKind == 0) {
                    um_a_111(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var3 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 128) != 0) {
                if (this.entityKind == 0) {
                    um_a_111(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var4 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 256) != 0) {
                this.u_i_A = 256;
                this.u_i_aM = RacerTuning.STUN_TIME;
            } else if ((var0 & 512) != 0) {
                this.u_i_A = 512;
                this.u_i_aM = RacerTuning.STUN_TIME >> 3;
            } else if ((var0 & 1024) != 0) {
                this.u_i_A = 1024;
                this.u_i_aM = RacerTuning.STUN_TIME >> 3;
            } else if ((var0 & 16384) != 0) {
                this.loseRings();
                this.u_i_A = 16384;
                this.u_i_aM = RacerTuning.HIT_RECOVERY_TIME;
                u_i_D = 0;
                if (var1 == 0 && this != RacingGame.playerRacer) {
                    this.speed = this.targetSpeed = RacingGame.kmhToFixedMetersPerSecond(0);
                } else if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80) && this.speed > var1 >> 1) {
                    this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                }

                this.consumeTrailingItem(false);
            } else if ((var0 & 2048) != 0) {
                this.u_i_A = 2048;
                this.u_i_aM = RacerTuning.BOOST_HIT_STATE_TIME;
            } else if ((var0 & 4096) != 0) {
                this.u_i_A = 4096;
                this.u_i_aM = RacerTuning.BOOST_HIT_STATE_TIME;
            }

            if ((var0 & 16) != 0) {
                this.u_z_s = this.lateralPosition < 0;
                this.u_z_r = true;
                this.u_i_aM = RacerTuning.WALL_CRASH_TIME;
                this.throttleMode = 1;
                if (this.entityKind == 0) {
                    RacingGame.um_a_85(RacingGame.milliToFixed(1000), 0, 2, 4);
                    k_oo_g.um_b_240();
                    k_oo_h.um_b_240();
                }
            }

            if (this.entityKind == 0) {
                if (this.driftDirection != 0 && racer != null && racer.entityKind != 1) {
                    this.isDriftEndRequested = true;
                }

                if (var3) {
                    this.lateralPosition += 200;
                }

                if (var4) {
                    this.lateralPosition -= 200;
                }

                if (!RacingGame.isRaceFinished) {
                    RacingGame.km_a_148(0, 15, false, 0);
                    if (RacingGame.isVibrationEnabled) {
                        GameEngine.um_c_282(100);
                    }
                }
            }
        }
    }

    final void updateTimers(int var0) {
        if (this.u_z_r) {
            if (this.u_i_aM > var0) {
                this.u_i_aM -= var0;
            } else {
                this.u_i_aM = 0;
            }

            if (this.entityKind == 0) {
                int speed2 = this.speed;
                int var2;
                int var3 = Math.max(var2 = var0 << 1, 0);
                int var4 = GameEngine.FIXED_ONE;
                this.speed = speed2 + (Math.min(var3, var4) * (-this.speed / 10) >> DeviceConfig.fixedPointShift);
                this.headingAngle = this.headingAngle - (this.headingAngle >> 1);
                if (this.u_i_aM == 0) {
                    RaceEntity var5 = this;
                    this.speed = 0;
                    var5.targetSpeed = 0;
                    var5.headingAngle = 0;
                    var5.u_z_c = false;
                    var5.u_z_r = false;
                    var5.u_i_aM = 0;
                    var5.u_i_A = 0;
                    um_c_277();
                }

                k_oo_g.um_a_72(var0);
                k_oo_h.um_a_72(var0);
                RacingGame.startBoostCharge = 0;
            }
        } else if (this.u_i_aM > 0) {
            this.u_i_aM -= var0;
            if (this.u_i_aM <= 0) {
                this.u_i_A = 0;
                this.u_z_c = false;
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
            if (RaceEffects.sharedAnimatorB != null) {
                RaceEffects.sharedAnimatorB.um_a_72(var0);
                if (RaceEffects.sharedAnimatorB.isStopped) {
                    RaceEffects.sharedAnimatorB.um_b_240();
                }
            }

            if (RaceEffects.sharedAlphaAnimatorB != null) {
                RaceEffects.sharedAlphaAnimatorB.um_a_72(var0);
                if (RaceEffects.sharedAlphaAnimatorB.isStopped) {
                    RaceEffects.sharedAlphaAnimatorB.um_b_240();
                }
            }
        }

        if (RacingGame.movingHazardAnimator != null && this.entityKind == 0) {
            if (RacingGame.um_n_390(0) == 5 && RacingGame.raceFrameCount % 10 < 8) {
                return;
            }

            if (RacingGame.gameState == 42) {
                RacingGame.movingHazardAnimator.um_a_72(var0);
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
            && (!RacingGame.isRaceFinished || RacingGame.um_p_401(0) != 0 && RacingGame.um_p_401(0) != 2)
            && (RacingGame.um_b_239() != 0 || RacingGame.um_b_239() == 0)
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
            RacingGame.convertToSegmentFrame(this.lateralPosition, this.segmentProgress, this.segmentIndex, RacingGame.cameraSegment);
            var1 = RacingGame.convertedLateral;
            int convertedProgress = RacingGame.convertedProgress;
            var1 -= RacingGame.cameraLateral;
            int var4;
            int var5 = GameEngine.atan2(var4 = convertedProgress - RacingGame.cameraProgress, var1);
            var1 = RacingGame.cameraYaw + RacingGame.cameraYawExtra;
            var1 = var5 - var1;
            if ((var2 = convertedProgress = RacingGame.cameraDistanceBehind + RacingGame.maybeBoostCameraLag) <= 0) {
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
            if (this.spriteId == 46) {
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

            var6 = (1087 << DeviceConfig.fixedPointShift) / var2;
        }

        this.screenX = var1;
        this.screenY = var7;
        this.shadowScreenY = var0;
        this.spriteScale = var6;
        return true;
    }

    final void um_a_63() { boolean var74 = false;
        switch (this.entityKind) {
            case 0:
                if (RacingGame.um_b_239() != 0 && RacingGame.um_b_239() != 0) {
                    if (RacingGame.um_b_239() == 0) {
                        return;
                    }
                } else {
                    int screenY2 = this.screenY;
                    int screenX2 = this.screenX;
                    RaceEntity var2 = this;
                    if (u_i_G > 0) {
                        drawTimedAnimationFrame(
                            RacingGame.menuSprites[0], 0, screenX2, screenY2, RacerTuning.OVERLAY_ANIM_TIME - u_i_G, RacerTuning.OVERLAY_ANIM_TIME
                        );
                    }

                    if (RacingGame.u_i_Y > 0 && (RacingGame.u_i_Y / RacingGame.u_i_X % 2 == 1 || RacingGame.u_i_Y < RacingGame.u_i_W)) {
                        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    screenY2 = screenY2;
                    if (var2.heightAboveGround == 0 && var2.powerState != 32 && (u_i_F > 0 || var2.driftDirection != 0) && var2.speed > 0) {
                        var2.drawDustAndSkidEffects(2, 0);
                    }

                    int var3 = 0;
                    int var4 = u_i_C;
                    int var5 = var4 + 5;
                    if (u_i_C == 1 && u_i_aT == -1 || u_i_C == -1 && u_i_aT == 1) {
                        u_i_C = 0;
                        var5 = 5;
                    }

                    if (var2.powerState == 32) {
                        var4 = var2.allStarAnimFrameCount;
                        if (var2.u_i_aR == 0) {
                            var3 = 3;
                            if (u_i_D >= var4) {
                                var2.u_i_aR++;
                                u_i_D = 0;
                            }

                            var5 = u_i_D;
                        }

                        if (var2.u_i_aR == 1) {
                            u_i_D = u_i_D % var2.allStarLoopFrames;
                            var3 = 4;
                            if (var2.powerStateTimer < 2457) {
                                var2.u_i_aR++;
                                u_i_D = 0;
                            }

                            if (u_i_C > 1) {
                                var5 = 3;
                            } else if (u_i_C < -1) {
                                var5 = 2;
                            } else {
                                var5 = 0;
                            }
                        }

                        if (var2.u_i_aR == 2) {
                            var3 = 3;
                            if (u_i_D >= var4) {
                                var2.powerStateTimer = 0;
                                var2.powerState = 0;
                                var2.u_i_aR = 0;
                                u_i_D = 0;
                                if (!RacingGame.isRaceFinished && (RacingGame.k_i_y == 8 || SoundManager.getChannelSoundId(0) == 8)) {
                                    RacingGame.showOnDisplay();
                                }
                            }

                            var5 = u_i_D;
                        }

                        var5 = k_ok_a.um_d_304(var3, var5);
                    }

                    if (var2.u_i_A == 16384 || var2.u_i_A == 1024 || var2.u_i_A == 512 || var2.u_i_A == 2048 || var2.u_i_A == 4096) {
                        int[] ints;
                        if (var2 == RacingGame.playerRacer) {
                            ints = playerHitSpinFrames;
                        } else {
                            ints = aiHitSpinFrames;
                        }

                        var5 = ints[u_i_D];
                    }

                    int var7 = var5;
                    var3 = screenY2;
                    int var8 = screenX2;
                    RaceEntity racer = var2;
                    int var10 = -1;
                    if (var7 >= 0 && var7 <= 10) {
                        var10 = var7 + 11;
                    }

                    boolean var11b = RacingGame.gameState == 42 && (RacingGame.raceFrameCount & 2) == 0 && var10 > 0 && racer.speed > 0;
                    byte var11;
                    int var12;
                    if (racer.powerState == 64) {
                        var12 = 3;
                    } else {
                        var12 = 0;
                    }

                    if (isItemBoxEffectActive && !racer.u_z_d && !racer.k_z_q) {
                        RaceEffects.k_ob_b.um_b_253(var8, var3, racer.spriteScale, 0);
                    }

                    if (isRingEffectActive && !racer.u_z_d && !racer.k_z_q) {
                        RaceEffects.k_ob_e.um_b_253(var8, var3, racer.spriteScale, 0);
                    }

                    if (isCrashEffectActive) {
                        RacingGame.u_aon_a[0].um_b_253(var8, var3, racer.spriteScale, 0);
                        RacingGame.u_aon_a[1].um_b_253(var8, var3, racer.spriteScale, 0);
                        RacingGame.u_aon_a[2].um_b_253(var8, var3, racer.spriteScale, 0);
                        RacingGame.u_aon_a[3].um_b_253(var8, var3, racer.spriteScale, 0);
                        RacingGame.u_aon_a[4].um_b_253(var8, var3, racer.spriteScale, 0);
                    }

                    if (racer.u_z_r && racer.powerState != 32) {
                        racer.um_a_78(var8, var3);
                    } else {
                        racer.shadowScreenY = racer.shadowScreenY;
                        int var13 = ((racer.isSpriteScaled() || racer.u_z_d) ? 1 : 0);
                        if (racer.u_i_A == 16384) {
                            var13 = 1;
                        }

                        if (!racer.u_z_d
                            && racer.powerState != 4
                            && racer.u_i_A != 512
                            && (RacingGame.um_b_239() != 0 || RacingGame.um_b_239() == 0)
                            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
                            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
                            if (!RacingGame.isRaceFinished && !racer.u_z_e) {
                                int shadowFrameOffset = racer.getShadowFrameOffset(var7 << 2);
                                if (racer.powerState == 32) {
                                    shadowFrameOffset = 44;
                                }

                                if (racer.u_i_aL > 0 && Math.abs(u_i_C) < 3) {
                                    shadowFrameOffset = racer.getShadowFrameOffset(20);
                                }

                                AnimatedSprite sprite = RacingGame.menuSprites[54];
                                int shadowScreenY2 = racer.shadowScreenY;
                                int var17 = shadowFrameOffset;
                                Graphics graphics = GameEngine.graphics;
                                sprite.um_a_167(graphics, var17, var8, shadowScreenY2, 0, 0, 0);
                            } else if (racer.powerState == 32) {
                            }
                        }

                        if (((var13) != 0)) {
                            UCls_c.um_a_72(var12);
                            if (racer.u_z_d) {
                                racer.u_i_aS++;
                                if (racer.u_i_aS == 0) {
                                    racer.u_i_aS = 1;
                                }

                                racer.spriteScale = racer.spriteScale / racer.u_i_aS;
                                var3 += 8;
                                if (racer.u_i_aS == 20) {
                                    int segmentIndex2 = racer.segmentIndex;

                                    while (RacingGame.segmentRoadsideImage[(++segmentIndex2 << 1) + 1] == 6) {
                                    }

                                    racer.segmentIndex = segmentIndex2;
                                    racer.speed = 0;
                                    racer.targetSpeed = 0;
                                    racer.headingAngle = 0;
                                    racer.lateralPosition = racer.k_i_aQ;
                                    racer.u_z_d = false;
                                    racer.um_j_360();
                                    racer.k_z_q = true;
                                }
                            }

                            if (racer.powerState == 4) {
                                UCls_c.um_a_72(1);
                            }

                            UCls_c.um_a_90(racer.spriteId, var7, racer.spriteScale, var8, var3, 0);
                            int var20;
                            if ((var20 = racer.getSteeringOverlayFrame()) >= 0) {
                                UCls_c.um_a_90(racer.spriteId, var20, racer.spriteScale, var8, var3, 0);
                            }

                            if (var11b) {
                                UCls_c.um_a_90(racer.spriteId, var10, racer.spriteScale, var8, var3, 0);
                            }

                            UCls_c.um_a_63();
                        } else if (racer.powerState == 4) {
                            UCls_c.um_a_72(1);
                            UCls_c.um_a_90(racer.spriteId, var7, racer.spriteScale, var8, var3, 0);
                            int var21;
                            if ((var21 = racer.getSteeringOverlayFrame()) >= 0) {
                                UCls_c.um_a_90(racer.spriteId, var21, racer.spriteScale, var8, var3, 0);
                            }

                            if (var11b) {
                                UCls_c.um_a_90(racer.spriteId, var10, racer.spriteScale, var8, var3, 0);
                            }

                            UCls_c.um_a_63();
                        } else {
                            if (racer.powerState == 1 && racer.powerState != 64 && RacingGame.gameState != 33 && RacingGame.gameState != 34) {
                                if (k_ok_a.um_e_314() != 1) {
                                    k_ok_a.um_a_72(1);
                                } else {
                                    k_ok_a.um_a_72(0);
                                }
                            } else {
                                k_ok_a.um_a_72(var12);
                            }

                            int var22 = var3;
                            var12 = var8;
                            Graphics graphics2 = GameEngine.graphics;
                            AnimatedSprite sprite2 = k_ok_a;
                            k_ok_a.um_a_167(graphics2, var7, var8, var3, 0, 0, 0);
                            int var25;
                            if ((var25 = racer.getSteeringOverlayFrame()) >= 0) {
                                var8 = var25;
                                Graphics graphics3 = GameEngine.graphics;
                                AnimatedSprite sprite3 = k_ok_a;
                                k_ok_a.um_a_167(graphics3, var8, var12, var22, 0, 0, 0);
                            }

                            if (var11b) {
                                var13 = var10;
                                Graphics graphics4 = GameEngine.graphics;
                                AnimatedSprite sprite4 = k_ok_a;
                                k_ok_a.um_a_167(graphics4, var13, var12, var22, 0, 0, 0);
                            }
                        }
                    }

                    if (racer.k_z_q) {
                        UCls_c.um_a_90(28, RacingGame.raceFrameCount / 8 % 3, racer.spriteScale, racer.screenX, racer.screenY - k_ok_a.um_g_336(5) / 2, 0);
                    } else if (racer.k_i_aQ > 0) {
                        racer.k_i_aQ -= 16;
                        UCls_c.um_a_90(28, RacingGame.raceFrameCount / 8 % 3, racer.spriteScale, racer.screenX, racer.k_i_aQ, 0);
                    }

                    if (!RacingGame.isRaceFinished) {
                        var11 = 0;
                        if (var2.heightAboveGround == 0) {
                            var11 = 1;
                        }

                        var2.drawDustAndSkidEffects(var11, 0);
                        if (u_i_aV >= 0) {
                            var3 = 5 + u_i_C;
                            int var30 = u_i_aV == 0 ? 0 : 1;
                            if (var2.isSpriteScaled()) {
                                int var31 = k_ok_a.um_b_247(var3, var30);
                                var30 = k_ok_a.um_c_284(var3, var30);
                                screenX2 += GameEngine.fixedToInt(var31 * var2.spriteScale);
                                screenY2 += GameEngine.fixedToInt(var30 * var2.spriteScale);
                            } else {
                                screenX2 += k_ok_a.um_b_247(var3, var30);
                                screenY2 += k_ok_a.um_c_284(var3, var30);
                            }
                        }

                        var8 = screenY2;
                        int var32 = screenX2;
                        if (u_i_aV >= 0 && u_i_aY < 999) {
                            drawTimedAnimationFrame(k_ok_b, u_i_aV, var32, var8, u_i_aW, u_i_aX);
                        }

                        var8 = RacingGame.playerRacer.screenY + 30;
                        int screenX3 = RacingGame.playerRacer.screenX;
                        if (u_i_aV >= 0 && u_i_aY >= 999) {
                            drawTimedAnimationFrame(k_ok_c, u_i_aV, screenX3, var8, u_i_aW, u_i_aX);
                        }

                        var2.um_i_352();
                    }

                    if (!RacingGame.isRaceFinished && this.trailingItemKind != -1) {
                        var2 = this;
                        byte var34 = 19;
                        byte var35 = 30;
                        switch (var2.trailingItemKind) {
                            case 2:
                                var35 = 25;
                                var34 = 21;
                                break;
                            case 3:
                                var34 = 19;
                                var35 = 30;
                            case 4:
                            default:
                                break;
                            case 5:
                                var35 = 25;
                                var34 = 21;
                        }

                        for (int var36 = 0; var36 < var2.trailingItemCount; var36++) {
                            var3 = u_i_C * -8;
                            if (var2.trailingItemKind == 4) {
                                RaceEffects.k_ob_f
                                    .um_b_253(
                                        var2.screenX + GameEngine.fixedToInt(var3 * var2.spriteScale),
                                        var2.screenY + GameEngine.fixedToInt(((var36 + 1 << 3) + 25) * var2.spriteScale),
                                        var2.spriteScale,
                                        0
                                    );
                            } else {
                                KCls_v.um_a_98(
                                    var35,
                                    var34,
                                    var2.spriteScale,
                                    var2.screenX + GameEngine.fixedToInt(var3 * var2.spriteScale),
                                    var2.screenY + GameEngine.fixedToInt(((var36 + 1 << 3) + 25) * var2.spriteScale),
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
                if (this.racerId == RacingGame.playerRacer.u_i_K && RacingGame.playerRacer.u_z_e) {
                    this.screenX = RacingGame.screenCenterX;
                }

                label748: {
                    int spriteScale2 = this.spriteScale;
                    int screenY3 = this.screenY;
                    int screenX4 = this.screenX;
                    RaceEntity var40 = this;
                    if (this.u_z_r && var40.powerState != 32) {
                        var40.um_a_78(screenX4, screenY3);
                    } else {
                        boolean var41 = true;
                        int var42 = 0;
                        if (RacingGame.segmentCurve[var40.segmentIndex] != 0) {
                            var41 = false;
                            if ((var42 = RacingGame.getCurveRunSum(var40.segmentIndex)) < 0) {
                                var42 = -var42;
                            }

                            if (var42 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                                var41 = true;
                            }

                            var42 = RacingGame.getCurveRunSum(var40.segmentIndex);
                        }

                        int var43;
                        int var44;
                        label652: {
                            int var45;
                            label750: {
                                if (!var41 && !var40.u_z_k) {
                                    int visibleSlot2 = var40.visibleSlot;
                                    if (var40.visibleSlot < 0) {
                                        break label748;
                                    }

                                    int var47 = RacingGame.u_ai_q[visibleSlot2] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
                                    int var48 = var40.lateralPosition - RacingGame.playerRacer.lateralPosition;
                                    if (Math.abs(var47) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                                        if (Math.abs(var48) >= 50 + visibleSlot2 * 10) {
                                            var43 = 2;
                                            var44 = ((var42 < 0) ? 1 : 0);
                                            break label652;
                                        }

                                        var43 = 5;
                                    } else {
                                        var43 = 2;
                                        if (var42 < 0) {
                                            var45 = ((true) ? 1 : 0);
                                            break label750;
                                        }
                                    }
                                } else {
                                    var43 = 5;
                                }

                                var45 = ((false) ? 1 : 0);
                            }

                            var44 = var45;
                        }

                        var40.shadowScreenY = var40.shadowScreenY;
                        if (RacingGame.playerRacer.isSlipstreaming && var40.racePosition == RacingGame.playerRacer.racePosition - 1) {
                            u_on_a.um_b_253(screenX4, screenY3, spriteScale2, 0);
                        }

                        if (var40.u_i_A == 512) {
                            var40.u_i_aQ++;
                            if (var40.u_i_aQ > 3) {
                                var40.u_i_aQ = 0;
                            }
                        } else if ((var40.u_i_A == 16384 || var40.u_i_A == 1024 || var40.u_i_A == 2048 || var40.u_i_A == 4096) && var40.u_z_c) {
                            var40.u_i_aQ++;
                            if (var40.u_i_aQ > 5) {
                                var40.u_i_aQ = 0;
                            }
                        } else if (var40.powerState == 32) {
                            var40.u_i_aQ++;
                        } else if (var40.powerState != 1) {
                            var40.u_i_aQ = 0;
                        }

                        UCls_c.um_a_72(0);
                        if (var40.u_z_d) {
                            if (var40.u_i_aS == 0) {
                                var40.u_i_aS = 1;
                            }

                            spriteScale2 /= var40.u_i_aS;
                            screenY3 += 8;
                        }

                        if (var40.u_i_A != 16384 && var40.u_i_A != 1024 && var40.u_i_A != 512 && var40.u_i_A != 2048 && var40.u_i_A != 4096) {
                            if (var40.powerState == 32) {
                                int allStarAnimFrameCount2 = var40.allStarAnimFrameCount;
                                byte var50 = 0;
                                if (var40.u_i_aR == 0) {
                                    var50 = 3;
                                    if (var40.u_i_aQ >= allStarAnimFrameCount2) {
                                        var40.u_i_aR++;
                                    }
                                }

                                if (var40.u_i_aR == 1) {
                                    var40.u_i_aQ = var40.u_i_aQ % var40.allStarLoopFrames;
                                    var50 = 4;
                                    if (var40.powerStateTimer < 2457) {
                                        var40.u_i_aR++;
                                    }

                                    var40.u_i_aQ &= 1;
                                }

                                if (var40.u_i_aR == 2) {
                                    var50 = 3;
                                    if (var40.u_i_aQ >= allStarAnimFrameCount2) {
                                        var40.powerStateTimer = 0;
                                        var40.powerState = 0;
                                        var40.u_i_aR = 0;
                                    }
                                }

                                var43 = k_ok_a.um_d_304(var50, var40.u_i_aQ);
                                if (var40.powerState == 4) {
                                    UCls_c.um_a_72(0);
                                    UCls_c.um_a_90(var40.spriteId, var43, spriteScale2, screenX4, screenY3, var44);
                                    UCls_c.um_a_72(0);
                                } else {
                                    UCls_c.um_a_90(var40.spriteId, var43, spriteScale2, screenX4, screenY3, var44);
                                }

                                UCls_c.um_a_72(0);
                            } else if (var40.powerState == 4) {
                                UCls_c.um_a_72(0);
                                UCls_c.um_a_90(var40.spriteId, var43, spriteScale2, screenX4, screenY3, var44);
                                UCls_c.um_a_72(0);
                            } else {
                                UCls_c.um_a_90(var40.spriteId, var43, spriteScale2, screenX4, screenY3, var44);
                            }
                        } else {
                            byte var51;
                            if ((var40.u_i_aQ & 1) == 0) {
                                var51 = 2;
                            } else {
                                var51 = 5;
                            }

                            if (var40.u_i_A == 512 || var40.u_i_A == 4096) {
                                UCls_c.um_a_99(var40.spriteId, var51, spriteScale2, screenX4, screenY3, var44, false, -1, true);
                            } else if (var40.powerState == 4) {
                                UCls_c.um_a_72(0);
                                UCls_c.um_a_90(var40.spriteId, var51, spriteScale2, screenX4, screenY3, var44);
                                UCls_c.um_a_72(0);
                            } else {
                                UCls_c.um_a_90(var40.spriteId, var51, spriteScale2, screenX4, screenY3, var44);
                            }
                        }

                        if (RacingGame.gameState == 42 && (RacingGame.raceFrameCount & 2) == 0) {
                            UCls_c.um_a_90(var40.spriteId, var43 + 11, spriteScale2, screenX4, screenY3, var44);
                        }

                        UCls_c.um_a_63();
                        int var52 = spriteScale2;
                        int var53 = var43;
                        int var54 = screenY3;
                        var44 = screenX4;
                        RaceEntity racer2 = var40;
                        if (!RacingGame.isRaceFinished && racer2.racePosition <= RacingGame.playerRacer.racePosition) {
                            int racePosition2 = racer2.racePosition;
                            var42 = RacingGame.u_oj_a.um_f_327(racePosition2 + 0);
                            int var57 = RacingGame.u_oj_a.um_g_336(0);
                            var53 = UCls_c.um_a_84(racer2.spriteId, var53, 1, var52);
                            var53 = var54 - var53 - var57;
                            var43 = var44 - (var42 >> 1);
                            RacingGame.drawSpriteFrameAndMeasure(RacingGame.u_oj_a, 0, racePosition2, var43, var53);
                        }
                    }

                    var40.um_i_352();
                    if (var40.k_z_q) {
                        UCls_c.um_a_90(28, RacingGame.raceFrameCount / 8 % 3, spriteScale2, screenX4, screenY3 - 10, 0);
                    } else if (var40.k_i_aQ > 0) {
                        var40.k_i_aQ -= 16;
                        UCls_c.um_a_90(28, RacingGame.raceFrameCount / 8 % 3, spriteScale2, screenX4, var40.k_i_aQ, 0);
                    }
                }

                if (!RacingGame.isRaceFinished && this.trailingItemKind != -1) {
                    RaceEntity var58 = this;
                    byte var59 = 19;
                    byte var60 = 30;
                    switch (var58.trailingItemKind) {
                        case 2:
                            var60 = 25;
                            var59 = 21;
                            break;
                        case 3:
                            var59 = 19;
                            var60 = 30;
                        case 4:
                        default:
                            break;
                        case 5:
                            var60 = 25;
                            var59 = 21;
                    }

                    int var61 = -10;
                    int var62;
                    if (Math.abs(var62 = RacingGame.getCurveRunSum(var58.segmentIndex)) > 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                        var61 = -10 + (var62 > 0 ? 8 : -8);
                    }

                    if (var58.trailingItemKind != 4) {
                        KCls_v.um_a_98(
                            var60,
                            var59,
                            var58.spriteScale,
                            var58.screenX + GameEngine.fixedToInt(var61 * var58.spriteScale),
                            var58.screenY + GameEngine.fixedToInt(23 * var58.spriteScale),
                            0,
                            false
                        );
                        return;
                    }

                    RaceEffects.k_ob_f
                        .um_b_253(
                            var58.screenX + GameEngine.fixedToInt(var61 * var58.spriteScale),
                            var58.screenY + GameEngine.fixedToInt(23 * var58.spriteScale),
                            var58.spriteScale,
                            0
                        );
                }
                break;
            case 2:
                if (this.projectileDirection == 0) {
                    int spriteScale3 = this.spriteScale;
                    int screenY4 = this.screenY;
                    int screenX5 = this.screenX;
                    RaceEntity var66 = this;
                    int var67 = 1;
                    byte var68 = 0;
                    if (var66.projectileDirection == 1) {
                        var67 = 3;
                        var68 = 2;
                    }

                    int var69 = 1;
                    int var70 = 0;
                    if (RacingGame.segmentCurve[var66.segmentIndex] != 0) {
                        var69 = 0;
                        if ((var70 = RacingGame.getCurveRunSum(var66.segmentIndex)) < 0) {
                            var70 = -var70;
                        }

                        if (var70 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                            var69 = 1;
                        }

                        var70 = RacingGame.getCurveRunSum(var66.segmentIndex);
                    }

                    label676: {
                        boolean var71;
                        label752: {
                            if ((var69 == 0) && var66.u_i_L != 0) {
                                var69 = var66.visibleSlot;
                                if (var66.visibleSlot < 0) {
                                    return;
                                }

                                int var72 = RacingGame.u_ai_q[var69] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
                                int var73 = var66.lateralPosition - RacingGame.playerRacer.lateralPosition;
                                if (Math.abs(var72) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                                    if (Math.abs(var73) >= 50 + var69 * 10) {
                                        var67 = var68;
                                        var74 = var70 < 0;
                                        break label676;
                                    }

                                    var67 = var67;
                                } else {
                                    var67 = var68;
                                    if (var70 < 0) {
                                        var71 = true;
                                        break label752;
                                    }
                                }
                            } else {
                                var67 = var67;
                            }

                            var71 = false;
                        }

                        var74 = var71;
                    }

                    if (var66.u_i_L == 6) {
                        var67 = GameEngine.u_i_d2 % 3;
                        var74 = false;
                    }

                    var66.shadowScreenY = var66.shadowScreenY;
                    if (var66.u_i_L != 0) {
                        UCls_c.um_a_90(54, 44, spriteScale3, screenX5, var66.shadowScreenY, var74 ? 1 : 0);
                    }

                    UCls_c.um_a_72(0);
                    UCls_c.um_a_90(var66.spriteId, var67, spriteScale3, screenX5, screenY4, var74 ? 1 : 0);
                    UCls_c.um_a_63();
                }
        }
    }

    private int um_b_242(int var0) {
        if ((RacingGame.playerRacer.powerState == 32 || RacingGame.playerRacer.powerState == 2048) && this != RacingGame.playerRacer) {
            var0 = 0;
        }

        if (this.powerState == 32) {
            this.speed = this.getTopSpeed() * 130 / 100;
            this.targetSpeed = this.speed;
        }

        if (this.powerState == 2048) {
            this.speed = this.getTopSpeed() * 115 / 100;
            this.targetSpeed = this.speed;
        }

        if (this.powerState == 64) {
            var0 >>= 1;
        }

        if (this.powerState == 256) {
            var0 >>= 1;
        }

        if (this.powerState == 1) {
            this.u_i_aQ++;
            if (this.u_i_aQ > 1) {
                this.u_i_aQ = 0;
            }
        }

        if (this.powerState == 1024) {
            RaceEntity var1 = this;
            AlphaSpriteAnimator var2 = this.u_on_d;
            if (this.u_on_d.isAssigned) {
                if (var1.u_i_L == -1) {
                    if (var1.u_on_d.animationId == 2) {
                        var1.u_i_L = 5;
                    }

                    if (var1.u_i_L != -1) {
                        var1.itemUsesLeft = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][0];
                        if (var1.itemUsesLeft > 1) {
                            var1.itemUseDelay = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][2];
                        }
                    }
                }

                var1.u_on_d.um_c_277();
            }

            for (int var3 = 0; var3 < RacingGame.itemProjectiles.length; var3++) {
                if (RacingGame.itemProjectiles[var3].isActive) {
                    if (RacingGame.itemProjectiles[var3].u_i_L == 3
                        && RacingGame.itemProjectiles[var3].projectileTargetId == var1.racerId
                        && RacingGame.itemProjectiles[var3].projectileDirection == 0) {
                        if (var1.u_i_L == -1) {
                            var1.u_i_L = 3;
                            var1.itemUsesLeft = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][2];
                            }
                        }

                        RacingGame.itemProjectiles[var3].deactivate();
                        break;
                    }

                    if (RacingGame.itemProjectiles[var3].u_i_L == 0) {
                        if (var1.u_i_L == -1) {
                            var1.u_i_L = 0;
                            var1.itemUsesLeft = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][0];
                            if (var1.itemUsesLeft > 1) {
                                var1.itemUseDelay = ItemTables.ITEM_PARAMS[var1.characterType][var1.u_i_L][2];
                            }
                        }

                        RacingGame.itemProjectiles[var3].deactivate();
                        break;
                    }
                }
            }
        }

        this.u_on_b.um_a_72(RacingGame.frameDeltaFixed);
        this.u_ob_a.um_a_72(RacingGame.frameDeltaFixed);
        this.u_on_e.um_a_72(RacingGame.frameDeltaFixed);
        AlphaSpriteAnimator var4 = this.u_on_d;
        if (this.u_on_d.isStopped) {
            var4 = this.u_on_d;
            if (this.u_on_d.isAssigned) {
                this.u_on_d.um_c_277();
                if (this.u_on_d.animationId == 2 && this.u_on_d.spriteId == 30) {
                    if (this == RacingGame.playerRacer) {
                        RacingGame.km_a_148(0, 15, false, 0);
                    }

                    if (this.powerState != 1 && this.powerState != 32) {
                        this.setPowerState(256, 6144 * ItemTables.ITEM_PARAMS[this.characterType][5][1]);
                        this.u_on_b.um_a_85(30, 0, 1536, -1);
                    }
                }
            }
        } else {
            this.u_on_d.um_a_72(RacingGame.frameDeltaFixed);
        }

        var4 = this.u_on_c;
        if (this.u_on_c.isStopped) {
            var4 = this.u_on_c;
            if (this.u_on_c.isAssigned) {
                this.u_on_c.um_c_277();
                if (this.u_on_c.animationId == 0 && this.u_on_c.spriteId == 32) {
                    this.powerState = 0;
                } else if (this.u_on_c.animationId == 1 && this.u_on_c.spriteId == 31) {
                    this.setPowerState(4, 18432 * ItemTables.ITEM_PARAMS[this.characterType][7][1]);
                } else if (this.u_on_c.animationId == 1 && this.u_on_c.spriteId == 30) {
                    for (int var5 = 0; var5 < RacingGame.racers.length; var5++) {
                        if (this != RacingGame.racers[var5]
                            && RacingGame.racers[var5].characterType != 2
                            && (
                                RacingGame.racers[var5] != RacingGame.playerRacer
                                    || RacingGame.racers[var5] == RacingGame.playerRacer && GameEngine.randomRange(1, 10) > 8
                            )) {
                            RacingGame.racers[var5].u_on_d.um_a_85(30, 2, 3000, 1);
                        }
                    }
                }
            }
        } else {
            this.u_on_c.um_a_72(RacingGame.frameDeltaFixed);
            if (this.u_on_c.animationId == 1 && this.u_on_c.spriteId == 31) {
                this.setPowerState(4, 18432 * ItemTables.ITEM_PARAMS[this.characterType][7][1]);
            }
        }

        if (this.u_ob_b != null) {
            this.u_ob_b.um_a_72(RacingGame.frameDeltaFixed);
        }

        var4 = this.u_on_f;
        if (!this.u_on_f.isStopped) {
            this.u_on_f.um_a_72(RacingGame.frameDeltaFixed);
        }

        return var0;
    }

    private void um_i_352() {
        if (!RacingGame.u_z_e) {
            if (this.powerState == 256) {
                this.u_on_b.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            }

            if (this.powerState == 1) {
                KCls_v.um_a_98(31, this.u_i_aQ, this.spriteScale, this.screenX, this.screenY, 0, false);
            }

            if ((this.powerState == 2048 || this.powerState == 4096) && this == RacingGame.playerRacer && this.u_i_A != 16384) {
                if (this.powerState == 4096) {
                    UCls_c.um_a_72(1);
                }

                int var0 = 5 + u_i_C;
                int var1 = RacingGame.menuSprites[this.spriteId].um_b_247(var0, 6);
                int var2 = RacingGame.menuSprites[this.spriteId].um_c_284(var0, 6);
                int var3 = RacingGame.menuSprites[this.spriteId].um_b_247(var0, 7);
                var0 = RacingGame.menuSprites[this.spriteId].um_c_284(var0, 7);
                var1 = GameEngine.fixedToInt(var1 * this.spriteScale);
                var2 = GameEngine.fixedToInt(var2 * this.spriteScale);
                var3 = GameEngine.fixedToInt(var3 * this.spriteScale);
                var0 = GameEngine.fixedToInt(var0 * this.spriteScale);
                boolean var4 = u_i_C > 0;
                int var5 = u_i_C;
                var5 = Math.abs(u_i_C) / 2;
                KCls_v.km_a_128(55, var5, -1, RacingGame.u_i_D - 5, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false);
                KCls_v.km_a_128(55, var5, -1, RacingGame.u_i_D - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false);
                KCls_v.km_a_128(55, var5, -1, RacingGame.u_i_D, this.spriteScale, var3 + this.screenX, var0 + this.screenY, var4 ? 1 : 0, false, false);
                KCls_v.km_a_128(55, var5, -1, RacingGame.u_i_D, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var4 ? 1 : 0, false, false);
                if (this.powerState == 4096) {
                    UCls_c.um_a_72(0);
                }
            }

            AlphaSpriteAnimator var6 = this.u_on_c;
            if (this.u_on_c.isAssigned) {
                this.u_on_c.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            }

            var6 = this.u_on_d;
            if (this.u_on_d.isAssigned) {
                this.u_on_d.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            }

            this.u_ob_a.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            this.u_on_e.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.isLockedOnByHoming) {
                int spriteScale2 = this.spriteScale;
                this.u_ob_b.um_b_253(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
            }

            var6 = this.u_on_f;
            if (!this.u_on_f.isStopped) {
                this.u_on_f.um_b_253(this.screenX, this.screenY, this.spriteScale, 0);
            }
        }
    }

    private static boolean drawTimedAnimationFrame(AnimatedSprite sprite, int var1, int var2, int var3, int var4, int var5) {
        boolean var6 = false;
        int var7 = sprite.um_a_67(var1);
        if ((var4 = var4 * var7 / var5) > var7 - 1) {
            var4 = var7 - 1;
            var6 = true;
        }

        var5 = var4;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_168(graphics, var1, var5, var2, var3, 0, 0, 0);
        return var6;
    }

    private int getShadowFrameOffset(int var0) {
        var0 = var0;
        switch (this.spriteId) {
            case 42:
                var0 += 2;
                break;
            case 46:
                var0++;
                break;
            case 50:
                var0 += 3;
        }

        return var0;
    }

    private void um_a_78(int var0, int var1) {
        byte var2 = 0;
        AlphaSpriteAnimator var3 = k_oo_g;
        k_oo_g.paletteIndex = var2;
        k_oo_g.um_b_253(var0, var1, this.spriteScale, this.u_z_s ? 0 : 1);
        k_oo_h.um_b_253(var0, var1, this.spriteScale, this.u_z_s ? 0 : 1);
    }

    static void resetDustPuffs() {
        for (int var0 = 0; var0 < 8; var0++) {
            u_ai_d[var0] = 0;
        }

        u_i_bc = 0;
        u_i_bd = 0;
    }

    private void um_a_109(int var0, int var1, boolean var2) {
        for (int var3 = 0; var3 < 8; var3++) {
            if (u_ai_d[var3] > 0) {
                u_ai_d[var3] = u_ai_d[var3] - var0;
            }
        }

        if (var2) {
            if (u_i_bc > 0) {
                u_i_bc -= var0;
            }

            if (u_i_bc <= 0) {
                var1 = RacerTuning.DUST_PUFF_LIFETIME;
                if (this.driftDirection != 0) {
                    var1 = RacerTuning.DRIFT_DUST_PUFF_LIFETIME;
                }

                u_ai_d[u_i_bd] = var1;
                u_ai_e[u_i_bd] = var1;
                u_i_bc = RacerTuning.DUST_PUFF_INTERVAL;
                u_ai_f[u_i_bd] = this.screenX + GameEngine.randomRange(-1, 2);
                u_ai_g[u_i_bd] = this.screenY;
                u_i_bd = (u_i_bd + 1) % 8;
            }
        }
    }

    private void drawDustAndSkidEffects(int var0, int var1) {
        if (this.heightAboveGround <= 0 && !this.u_z_d) {
            int var2 = 0;
            int var3 = 0;
            int var4 = 0;
            int var5 = GameEngine.fixedToInt(GameEngine.cos(this.headingAngle) * 40);
            int surfaceType = this.getSurfaceType(this.segmentIndex, true);

            while (var2 < RacerTuning.DUST_ANCHOR_POINTS.length) {
                var2++;
                int var7 = 0;
                int var8 = var1;
                if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + u_i_C;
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
                        if (this.characterType != 0 && this.characterType != 1 && this.characterType != 4 || this.powerState != 32) {
                            if (this.isSpriteScaled()) {
                                int var12 = k_ok_a.um_b_247(var9, var10);
                                var9 = k_ok_a.um_c_284(var9, var10);
                                var7 = GameEngine.fixedToInt(var12 * this.spriteScale);
                                var8 = var1 + GameEngine.fixedToInt(var9 * this.spriteScale);
                            } else {
                                var7 = k_ok_a.um_b_247(var9, var10);
                                var8 = var1 + k_ok_a.um_c_284(var9, var10);
                            }
                        }

                        for (int var13 = 0; var13 < 8; var13++) {
                            if (u_ai_d[var13] > 0 && (this.u_i_A & -7) == 0) {
                                var9 = RacerTuning.DUST_PUFF_END_SCALE;
                                int var14 = RacingGame.surfaceTypes[surfaceType][2];
                                int var15 = (u_ai_e[var13] - u_ai_d[var13] << DeviceConfig.fixedPointShift) / u_ai_e[var13];
                                var9 = RacerTuning.DUST_PUFF_START_SCALE + GameEngine.fixedToInt((var9 - RacerTuning.DUST_PUFF_START_SCALE) * var15);
                                int var16 = GameEngine.fixedToInt(var5 * var15);
                                KCls_v.um_a_98(52, var14, var9, u_ai_f[var13] + var7, u_ai_g[var13] + var8 + var16, 0, false);
                            }
                        }
                    }
                }
            }

            var2 = 0;

            while (var2 < 2) {
                var2++;
                if ((var0 & 4) != 0) {
                    int var17 = 5 + u_i_C;
                    int var18;
                    int var19;
                    if (this.isSpriteScaled()) {
                        int var20 = k_ok_a.um_b_247(var17, var2 == 2 ? 7 : 6);
                        int var21 = k_ok_a.um_c_284(var17, var2 == 2 ? 7 : 6);
                        var18 = GameEngine.fixedToInt(var20 * this.spriteScale);
                        var19 = var1 + GameEngine.fixedToInt(var21 * this.spriteScale);
                    } else {
                        var18 = k_ok_a.um_b_247(var17, var2 == 2 ? 7 : 6);
                        var19 = var1 + k_ok_a.um_c_284(var17, var2 == 2 ? 7 : 6);
                    }

                    if (var18 != var3 || var19 != var4) {
                        var3 = var18;
                        var4 = var19;
                        var5 = u_i_C;
                        int var22 = Math.min((Math.abs(u_i_C) << 1) + GameEngine.randomRange(0, 2), 9);
                        int var23 = this.screenX + var18;
                        int var24 = this.screenY + var19;
                        int var25 = u_i_C < 0 ? 1 : 0;
                        int var26 = var24;
                        var17 = var23;
                        var5 = var22;
                        Graphics graphics = GameEngine.graphics;
                        AnimatedSprite sprite = k_ok_c;
                        k_ok_c.um_a_167(graphics, var5, var17, var26, var25, 0, 0);
                    }
                }
            }

            var2 = 0;
            if (!this.u_z_e && !RacingGame.isRaceFinished) {
                while (var2 < 2) {
                    var2++;
                    if ((this.spriteId != 46 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var29 = 5 + u_i_C;
                        int var30;
                        int var31;
                        if (this.isSpriteScaled()) {
                            int var32 = k_ok_a.um_b_247(var29, var2 == 2 ? 5 : 4);
                            int var33 = k_ok_a.um_c_284(var29, var2 == 2 ? 5 : 4);
                            var30 = GameEngine.fixedToInt(var32 * this.spriteScale);
                            var31 = var1 + GameEngine.fixedToInt(var33 * this.spriteScale);
                        } else {
                            var30 = k_ok_a.um_b_247(var29, var2 == 2 ? 5 : 4);
                            var31 = var1 + k_ok_a.um_c_284(var29, var2 == 2 ? 5 : 4);
                        }

                        int var34 = 8 * this.headingAngle / RacingGame.MAX_HEADING_ANGLE;
                        int var35 = var30;
                        var3 = var31;
                        if (this.driftDirection != 0) {
                            if (this.isSpriteScaled()) {
                                int var36 = k_ok_a.um_b_247(var29, var2 == 2 ? 3 : 2);
                                var29 = k_ok_a.um_c_284(var29, var2 == 2 ? 3 : 2);
                                var35 = GameEngine.fixedToInt(var36 * this.spriteScale);
                                var3 = GameEngine.fixedToInt(var29 * this.spriteScale);
                            } else {
                                var35 = k_ok_a.um_b_247(var29, var2 == 2 ? 3 : 2);
                                var3 = k_ok_a.um_c_284(var29, var2 == 2 ? 3 : 2);
                            }
                        }

                        var4 = RacingGame.surfaceTypes[surfaceType][0];
                        GameEngine.graphics.setColor(var4);
                        int var37 = this.screenX + var30;
                        int var38 = this.screenY + var31;
                        int var39 = (var37 - (DeviceConfig.screenWidth >> 1)) * 60 / 100;
                        var29 = var37;
                        int var40 = var38;
                        var30 = var39;

                        for (int var41 = -4; var41 < 4; var41++) {
                            GameEngine.graphics.drawLine(var37 + var41, var38, var37 + var41 + var34 + var39, var38 + 70);
                        }

                        if (this.driftDirection != 0) {
                            var29 = this.screenX + var35;
                            var40 = this.screenY + var3;
                            var30 = (var29 - (DeviceConfig.screenWidth >> 1)) * 60 / 100;
                        }

                        if (this.driftDirection != 0) {
                            for (int var42 = -4; var42 < 4; var42++) {
                                GameEngine.graphics.drawLine(var29 + var42, var40, var29 + var42 + var34 + var30, var40 + 70);
                            }
                        }

                        var31 = RacingGame.surfaceTypes[surfaceType][1];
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

    private static void um_a_111(int var0, int var1, boolean var2, int var3) {
        if (u_i_aV == -1 || u_i_aY > var3) {
            u_i_aV = var0;
            u_i_aW = 0;
            u_i_aX = var1;
            u_z_t = false;
            u_i_aY = var3;
        }
    }

    static void um_c_277() {
        u_i_aV = -1;
        u_i_aW = 0;
        u_i_aY = 100;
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
        RacingGame.applyDriverStats(this.k_i_aq, this);
        this.isActive = true;
        var0 %= 5;
        this.k_i_ar = RacingGame.aiSkillTable[var0 * 7 + 1];
        this.k_i_as = RacingGame.aiSkillTable[var0 * 7 + 2];
        this.k_i_at = RacingGame.aiSkillTable[var0 * 7 + 3];
    }

    static void placeRacersOnStartGrid() {
        RaceEntity[] racers = RacingGame.racers;
        int var1 = RacingGame.segmentCount - 1;
        int var2 = 0;
        short var3 = -1024;
        int var4 = RacingGame.laneDivisions >> 1;
        int var5 = RacingGame.segmentRoadFlags[0] & 1;
        int var6 = RacingGame.segmentRoadFlags[0] >> 1 & 1;
        var4 = GameEngine.fixedToInt((-(var4 - var5) + (var4 - var6) << DeviceConfig.fixedPointShift >> 1) * RacingGame.roadHalfWidth);
        var5 = RacingGame.roadHalfWidth >> 2;
        if (racers.length == 1) {
            var5 = 0;
        }

        var6 = var4 + var5;
        var4 -= var5;
        switch (RacingGame.um_p_401(0)) {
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
                var1 = RacingGame.eventParams[RacingGame.um_n_390(0)][RacingGame.um_o_396(0)][6];
                var3 = 0;
                break;
            case 10:
                var1 = RacingGame.eventParams[RacingGame.um_n_390(0)][RacingGame.um_o_396(0)][6];
                var3 = 0;
                var6 = -500;
                var4 = 500;
        }

        for (int var7 = 0; var7 < racers.length; var7++) {
            racers[var7].um_a_89(0, var1, 512, var7 % 2 == 0 ? var6 : var4, var2);
            racers[var7].racePosition = var7;
            var2 += var3;
        }

        RacingGame.playerRacer.racerId = racers.length - 1;
        RacingGame.playerRacer.throttleMode = 0;
        k_i_aO = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.ACCEL_RANDOM_RANGE);
        k_i_aN = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.DECEL_RANDOM_RANGE);
        k_i_aP = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.TOP_SPEED_RANDOM_RANGE);
        k_i_bx = 2000;
        k_i_bA = 0;
        k_z_z = false;
        k_i_bC = 0;
    }

    final void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        boolean var5 = false;
        var4 = var4;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        RaceEntity var6 = this;
        this.u_i_bB = -1;
        var6.u_z_x = false;
        RacingGame.u_i_T = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.u_i_S = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        var6.u_z_d = false;
        var6.k_z_q = false;
        var6.k_i_aQ = 0;
        var6.u_z_e = false;
        var6.u_z_f = false;
        var6.u_i_K = -1;
        var6.boostTimer = 0;
        var6.itemRouletteTimer = 0;
        var6.u_i_L = -1;
        var6.forcedNextItem = -1;
        var6.lastUsedItem = -1;
        var6.trailingItemKind = -1;
        var6.trailingItemCount = 0;
        var6.powerStateTimer = 0;
        var6.powerState = 0;
        var6.u_i_aM = 0;
        var6.u_i_A = 0;
        var6.ringCount = 0;
        var6.u_z_k = false;
        var6.u_i_at = 0;
        u_i_C = 0;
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
        var6.u_i_aL = 0;
        var6.u_i_aK = 0;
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
        var6.u_z_c = false;
        var6.u_z_r = false;
        var6.u_i_aM = 0;
        var6.driftDirection = 0;
        var6.isDriftEntering = false;
        var6.isDriftEndRequested = false;
        var6.isDriftRecovering = false;
        if (var6.entityKind == 0) {
            u_i_aU = 0;
            u_i_F = 0;
        }

        var6.u_i_y = 0;
        var6.isActive = true;
        var6.maybeIsOnSecondBranch = false;
        if (RacingGame.selectedEventCategory == 6) {
            var6.isActive = false;
        }

        GameEngine.randomRange(0, 2);
        var6.k_i_aM = 0;
        var6.k_i_aM = RacingGame.findMiniMapPoint(var6.segmentIndex, var6.k_i_aM);
        var6.isDriftSparksActive = false;
        if (u_on_a != null) {
            u_on_a.um_a_63();
        }

        if (var6.u_on_b != null) {
            var6.u_on_b.um_a_63();
            var6.u_on_b.um_c_277();
        }

        if (var6.u_ob_a != null) {
            var6.u_ob_a.um_a_63();
        }

        if (var6.u_ob_a != null) {
            var6.u_on_e.um_a_63();
        }

        if (var6.u_on_d != null) {
            var6.u_on_d.um_a_63();
            var6.u_on_d.um_c_277();
        }

        if (var6.u_on_c != null) {
            var6.u_on_c.um_a_63();
            var6.u_on_c.um_c_277();
        }

        if (var6.u_on_f != null) {
            var6.u_on_f.um_a_63();
            var6.u_on_f.um_c_277();
        }
    }

    private int computeSurfaceTopSpeed() {
        int var0 = 0;
        if (this.u_i_y != 0 && this.u_i_y != 3) {
            var0 = RacingGame.getRoadPaletteValue(this.u_i_z, this.segmentIndex, 8);
        }

        var0 = this.gearTopSpeeds[this.currentGear] * (100 - var0) / 100;
        if (this.u_i_y == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
            int var1;
            var0 = GameEngine.fixedToInt(var1 = var0 * k_i_aP);
        }

        int topSpeed = this.getTopSpeed() * RacingGame.surfaceTypes[0][7] / 100;
        var0 = Math.min(var0, topSpeed);
        if (this.entityKind == 0 && this.isSlipstreaming) {
            var0 += var0 >> 4;
        }

        return var0;
    }

    final void um_c_282(int var0) {
        this.updateTimers(var0);
        if (this.spriteId == 46) {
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
            if (u_i_aV >= 0 && (u_i_aW += var3) > u_i_aX) {
                if (u_z_t) {
                    u_i_aW = u_i_aW - u_i_aX;
                } else {
                    um_c_277();
                }
            }

            int var4 = var1;
            var3 = var2.u_i_aP;
            if (var2.u_i_aP > 0 && (var3 -= var4) <= 0) {
                var3 = 0;
            }

            var2.u_i_aP = var3;
            if (u_i_G > 0) {
                u_i_G -= var1;
            }

            if (RacingGame.isRaceFinished) {
                var3 = var2.headingAngle - var2.bodyAngle;
                var2.bodyAngle += var3 >> 1;
                switch (RacingGame.um_p_401(0)) {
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
                var2.um_g_337(var1);
                if (RacingGame.um_p_401(0) != 10) {
                    RacingGame.um_a_72(var1);
                    var2.updateSteerLean();
                }

                resetDustPuffs();
                var2.updateGear();
            } else {
                var2.updateGear();
                if (!var2.u_z_r) {
                    var2.throttleMode = 2;
                    var4 = var1;
                    RaceEntity racer = var2;
                    if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                        RacingGame.km_a_88();
                    }

                    boolean keyHeld = GameEngine.isKeyHeld(16) || RacingGame.km_f_587() && RacingGame.countdownTimerMs <= 0;
                    int var7 = ((GameEngine.isKeyHeld(3) || GameEngine.isKeyHeld(10) || RacingGame.km_b_408()) ? 1 : 0);
                    int var8 = ((GameEngine.isKeyHeld(4) || GameEngine.isKeyHeld(12) || RacingGame.km_e_570()) ? 1 : 0);
                    if (racer.u_i_aP > 0 || RacingGame.isRaceFinished) {
                        keyHeld = false;
                        var8 = 0;
                        var7 = ((false) ? 1 : 0);
                    }

                    if (racer.powerState == 256) {
                        int var9 = var7;
                        var7 = (var8);
                        var8 = var9;
                    }

                    if ((var7 == 0) && (var8 == 0)) {
                        racer.steeringSmoothed = RacingGame.um_b_250(racer.steeringSmoothed, 0, var4 << 2);
                        racer.steerHeldTime = 0;
                        racer.steerInput = 0;
                    }

                    if (racer.u_z_d) {
                        steerHoldTime = 0;
                    } else {
                        if (((var7 != 0) || (var8 != 0)) && racer.speed > RacerTuning.MIN_STEER_SPEED) {
                            if (((var7) != 0)) {
                                racer.steerInput = -1;
                                if (steerHoldTime <= 0) {
                                    steerHoldTime -= var4;
                                } else {
                                    steerHoldTime = 0;
                                }

                                racer.steeringSmoothed = RacingGame.um_b_250(racer.steeringSmoothed, -RacingGame.k_i_ct, var4 << 3);
                            } else if (((var8) != 0)) {
                                racer.steerInput = 1;
                                if (steerHoldTime >= 0) {
                                    steerHoldTime += var4;
                                } else {
                                    steerHoldTime = 0;
                                }

                                racer.steeringSmoothed = RacingGame.um_b_250(racer.steeringSmoothed, RacingGame.k_i_ct, var4 << 3);
                            }

                            int var10 = var4;
                            RaceEntity racer2 = racer;
                            racer.steerHeldTime += var10;
                            if (racer2.isOnGround() && RacingGame.isSharpCurveAhead && racer2.steerHeldTime > k_i_bx && racer2.speed >= racer2.driftMinSpeed) {
                                var8 = RacingGame.segmentCurve[racer2.segmentIndex] > 0 ? -1 : (RacingGame.segmentCurve[racer2.segmentIndex] < 0 ? 1 : 0);
                                if ((racer2.steerInput >= 0 || var8 <= 0) && (racer2.steerInput <= 0 || var8 >= 0) && var8 != 0) {
                                    int var12 = racer2.steerInput < 0 ? -1 : 1;
                                    RaceEntity racer3 = racer2;
                                    if (racer2.driftDirection == 0) {
                                        racer3.driftDirection = var12;
                                        racer3.isDriftEntering = true;
                                        RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_DEFAULT;
                                        racer3.isDriftEndRequested = false;
                                        racer3.isDriftRecovering = false;
                                        k_i_bv = Math.abs(racer3.headingAngle - racer3.bodyAngle);
                                        RaceEntity racer4 = racer3;
                                        int var15 = RacerTuning.DRIFT_TIME_HIGH_SPEED;
                                        int var16 = RacerTuning.DRIFT_TIME_LOW_SPEED;
                                        int var17 = RacerTuning.DRIFT_TIME_AT_HIGH_SPEED;
                                        int var18 = RacerTuning.DRIFT_TIME_AT_LOW_SPEED;
                                        if (racer4.speed <= var16) {
                                            u_i_B = var18;
                                        } else if (racer4.speed >= var15) {
                                            u_i_B = var17;
                                        } else {
                                            u_i_B = var18 + (racer4.speed - var16) * (var17 - var18) / (var15 - var16);
                                        }

                                        if (!RacingGame.isRaceFinished && racer3.powerState != 32) {
                                            RacingGame.km_a_148(0, 24, false, 7);
                                        }
                                    }
                                }
                            }
                        } else {
                            steerHoldTime = 0;
                        }

                        if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14) || RacingGame.um_d_299()) {
                            boolean var19 = false;
                            if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep != 6) {
                                var19 = true;
                            }

                            RaceEntity racer5;
                            boolean var21 = (racer5 = getRacerAtPosition(RacingGame.playerRacer.getRankBehind())) != null && racer5.isActive;
                            if (!var19 && var21 && racer.u_i_K == -1 && racer.trailingItemKind == 4 && racer.racePosition != RacingGame.racers.length - 1) {
                                RacingGame.playerRacer.u_z_e = true;
                                RacingGame.playerRacer.u_z_f = false;
                                RacingGame.maybeBoostCameraLag = 0;
                                RacingGame.playerRacer.u_i_K = racer5.racerId;
                            }
                        }

                        if ((keyHeld || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.u_z_e && racer.heightAboveGround <= 0) {
                            k_j_a = System.currentTimeMillis();
                            k_i_bw += var4;
                            if (racer.throttleMode != 1) {
                                u_i_F = RacerTuning.BRAKE_SKID_TIME;
                                racer.throttleMode = 1;
                                if (RacingGame.playerRacer.speed != 0 && RacingGame.km_f_587()) {
                                    RacingGame.km_a_148(0, 23, false, 0);
                                }
                            }

                            if (racer.speed <= RacingGame.MIN_PLAYER_SPEED) {
                                racer.isDriftEndRequested = true;
                            }
                        } else {
                            k_i_bw = 0;
                            if (GameEngine.isKeyJustPressed(6) || RacingGame.km_a_88()) {
                                boolean var22 = true;
                                int currentGear2 = racer.currentGear;
                                RaceEntity racer6 = racer;
                                int var25 = racer.gearTopSpeeds[currentGear2] - racer6.gearTopSpeeds[currentGear2 - 1];
                                int var26 = var22
                                    ? racer6.gearTopSpeeds[currentGear2 - 1] + var25 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[currentGear2 << 1] / 100
                                    : racer6.gearTopSpeeds[currentGear2 - 1] + var25 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[(currentGear2 << 1) + 1] / 100;
                                if (racer.u_i_at == 0 && racer.powerState != 32) {
                                    racer.u_i_at = 5;
                                }

                                if (racer.speed >= var26 && racer.currentGear < racer.gearTopSpeeds.length - 1) {
                                    racer.currentGear++;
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
                RaceEntity racer7 = var2;
                int var28 = var4;
                RaceEntity racer8 = var2;
                int var30 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(racer8.segmentIndex << 1) + 1]][8];
                if (racer8.u_i_y != 0 && racer8.u_i_y != 3) {
                    var30 = RacingGame.getRoadPaletteValue(racer8.u_i_z, racer8.segmentIndex, 5);
                }

                int var31 = GameEngine.fixedMultiply(racer8.baseSteeringRate * (100 - var30) / 100 << 1, var28) >> 1;
                if (racer7.driftDirection != 0) {
                    var31 <<= 1;
                }

                int var32 = racer7.steerInput * var31;
                if (k_i_bA != 1 && k_i_bA != -1) {
                    if (Math.abs(k_i_by) == 1) {
                        k_i_by = 0;
                    } else {
                        k_i_by >>= 1;
                    }

                    k_i_bA = -3;
                    k_z_z = false;
                } else {
                    var28 = racer7.speed;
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

                    k_i_by = GameEngine.fixedToInt(var33 * var30);
                    if (Math.abs(k_i_bA) == 1) {
                        if (racer7.steerInput != k_i_bA) {
                            k_i_by = 0;
                            k_i_bA = -2;
                        }
                    } else if (k_i_bA != -2) {
                        k_i_bA = racer7.steerInput;
                    }

                    k_z_z = true;
                }

                if (k_i_bz != k_i_by) {
                    k_i_bz = k_i_by;
                }

                label779: {
                    if (racer7.driftDirection == 0) {
                        int var38 = 0;
                        u_i_bC = GameEngine.FIXED_ONE;
                        u_i_bD = GameEngine.FIXED_ONE;
                        u_i_bE = GameEngine.FIXED_ONE;
                        if (var32 == 0 || racer7.speed == 0) {
                            var38 = racer7.headingAngle - racer7.bodyAngle;
                            racer7.um_b_249(racer7.bodyAngle + (var38 >> 1), RacingGame.MAX_HEADING_ANGLE);
                            break label779;
                        }

                        var38 = racer7.speed;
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
                        if (racer7.steerInput == k_i_bA) {
                            var32 += k_i_bz;
                        }

                        racer7.um_a_79(racer7.headingAngle + var32, RacingGame.MAX_HEADING_ANGLE);
                        racer7.um_b_249(racer7.bodyAngle + var32, RacingGame.MAX_HEADING_ANGLE);
                    } else {
                        u_i_B -= var4;
                        var28 = (racer7.segmentIndex + 3) % RacingGame.segmentCount;
                        var30 = (racer7.segmentIndex + 4) % RacingGame.segmentCount;
                        int var44 = (racer7.segmentIndex + 5) % RacingGame.segmentCount;
                        int var45 = (var4 = RacingGame.segmentCurve[var28]) * 360 >> DeviceConfig.angleShift;
                        int var46 = (var4 = RacingGame.segmentCurve[var30]) * 360 >> DeviceConfig.angleShift;
                        int var47 = (var4 = RacingGame.segmentCurve[var44]) * 360 >> DeviceConfig.angleShift;
                        if (Math.abs(var45) < 2 && Math.abs(var46) < 2 && Math.abs(var47) < 2) {
                            racer7.boostTimer = 4096;
                            racer7.isDriftEndRequested = true;
                        }

                        if (var32 != 0) {
                            int var48;
                            if ((racer7.driftDirection != -1 || var32 >= 0) && (racer7.driftDirection != 1 || var32 <= 0)) {
                                var48 = RacerTuning.DRIFT_SLIP_GAIN_NEUTRAL_OR_COUNTER;
                            } else {
                                var48 = RacerTuning.DRIFT_SLIP_GAIN_STEER_INTO;
                            }

                            if (racer7.driftDirection == -1) {
                                var48 = -var48;
                            }

                            var28 = GameEngine.fixedToInt(var32 * var48);
                            k_i_bv += var28;
                            int var49 = RacerTuning.DRIFT_STEER_GAIN_LOW_SPEED_KMH;
                            int var50 = RacerTuning.DRIFT_STEER_GAIN_HIGH_SPEED_KMH;
                            int var51 = RacerTuning.DRIFT_STEER_GAIN_AT_HIGH_SPEED;
                            int var52 = RacerTuning.DRIFT_STEER_GAIN_AT_LOW_SPEED;
                            var45 = lerpByRange(racer7.speed, var49, var50, var52, var51);
                            var32 = GameEngine.fixedToInt(var32 * var45);
                            racer7.headingAngle += var32;
                            if (Math.abs(racer7.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
                                var4 = racer7.headingAngle - racer7.bodyAngle;
                                racer7.headingAngle = racer7.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
                                racer7.bodyAngle = racer7.headingAngle - var4;
                            }
                        }

                        var4 = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
                        var32 = 60 * GameEngine.ANGLE_FULL_CIRCLE / 360;
                        int var53 = GameEngine.FIXED_ONE / 10;
                        var28 = GameEngine.FIXED_ONE / 2;
                        int var54 = lerpByRange(k_i_bv, var4, var32, var53, var28);
                        int var55 = RacerTuning.SLIP_SPEED_RANGE_LOW;
                        int var56 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
                        int var57 = RacerTuning.SLIP_SPEED_RANGE_LOW;
                        var45 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
                        if (racer7.isDriftEntering) {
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

                        int var58 = lerpByRange(racer7.speed, var55, var56, var4, var44);
                        k_i_bv += var58;
                        int var59 = GameEngine.fixedToInt(lerpByRange(racer7.speed, var57, var45, var31, var32) * var54);
                        if (racer7.driftDirection == -1) {
                            racer7.headingAngle -= var59;
                        } else {
                            racer7.headingAngle += var59;
                        }

                        if (racer7.isDriftEntering && var58 == 0) {
                            racer7.isDriftEntering = false;
                        }

                        var4 = RacerTuning.MAX_DRIFT_SLIP_ANGLE;
                        if (k_i_bv <= 0) {
                            k_i_bv = 0;
                            racer7.boostTimer = 4096;
                        } else if (k_i_bv > var4) {
                            k_i_bv = var4;
                            racer7.isDriftEntering = false;
                        }

                        if (racer7.driftDirection == -1) {
                            racer7.bodyAngle = racer7.headingAngle - k_i_bv;
                        } else {
                            racer7.bodyAngle = racer7.headingAngle + k_i_bv;
                        }
                    }

                    var28 = racer7.bodyAngle - racer7.headingAngle;
                    if (Math.abs(racer7.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
                        racer7.headingAngle = racer7.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
                        racer7.bodyAngle = racer7.headingAngle + var28;
                    }
                }

                var2.um_g_337(var1);
                if (var2.u_z_q) {
                    var2.u_i_aP = RacerTuning.LANDING_CONTROL_LOCK_TIME;
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                }

                if (u_i_F > 0) {
                    u_i_F -= var1;
                }

                if (var2.driftDirection != 0 && (var2.isDriftEndRequested || var2.u_z_r)) {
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
                        if (u_i_C == 0) {
                            var2.isDriftRecovering = false;
                        }
                    }
                }

                var2.updateDustEmission(var1);
                if (var2.u_i_y != 0 && var2.u_i_y != 3 && RacingGame.u_i_aG <= 0 && var2.speed > 0) {
                    RaceEntity racer9 = var2;
                    var4 = 0;
                    if (racer9.u_i_y != 0 && racer9.u_i_y != 3) {
                        var4 = RacingGame.getRoadPaletteValue(racer9.u_i_z, racer9.segmentIndex, 11);
                    }

                    if (var4 != 0) {
                        RacingGame.um_a_85(RacingGame.SHAKE_DURATION_LIGHT, 0, 1, 1);
                    }
                }
            }

            if (!RacingGame.isRaceFinished && this.segmentIndex != this.previousSegmentIndex && (var0 = RacingGame.um_a_77(this.segmentIndex, this.lap)) >= 0) {
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_s[this.racerId], true);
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
                    if (RacingGame.playerRacer.u_z_e) {
                        RacingGame.playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                        RacingGame.playerRacer.u_z_e = false;
                    }

                    var62.isActive = false;
                } else {
                    if ((RacingGame.playerRacer.u_z_e || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                        && var62.racerId == RacingGame.playerRacer.u_i_K) {
                        var62.previousSegmentIndex = var62.segmentIndex = (RacingGame.segmentCount + RacingGame.playerRacer.segmentIndex - 3)
                            % RacingGame.segmentCount;
                        var62.speed = RacingGame.playerRacer.speed;
                        if (RacingGame.playerRacer.segmentIndex - 3 >= 0) {
                            var62.previousLap = var62.lap = RacingGame.playerRacer.lap;
                        }

                        var62.segmentProgress = RacingGame.playerRacer.segmentProgress + 512;
                        var62.lateralPosition = 0;
                    }

                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep >= 4 && !RacingGame.playerRacer.u_z_e) {
                        var62.segmentIndex = (RacingGame.playerRacer.segmentIndex + 6) % RacingGame.segmentCount;
                        var62.segmentProgress = RacingGame.playerRacer.segmentProgress;
                        var62.lateralPosition = RacingGame.playerRacer.lateralPosition;
                    }

                    if (var62.u_z_d) {
                        var62.u_i_aS++;
                        if (var62.u_i_aS == 20) {
                            int segmentIndex2 = var62.segmentIndex;

                            while (RacingGame.segmentRoadsideImage[(++segmentIndex2 << 1) + 1] == 6) {
                            }

                            var62.segmentIndex = segmentIndex2;
                            var62.speed = 0;
                            var62.targetSpeed = 0;
                            var62.headingAngle = 0;
                            var62.lateralPosition = var62.k_i_aQ;
                            byte var64 = 1;
                            var62.aiPaceMode = var64;
                            var62.u_z_d = false;
                            var62.um_j_360();
                            var62.k_z_q = true;
                        }
                    }

                    if (RacingGame.isRaceFinished) {
                        var62.speed = var62.targetSpeed = RacingGame.playerRacer.speed;
                        var62.um_g_337(var61);
                    } else if (var62.u_z_r) {
                        var62.um_g_337(var61);
                    } else {
                        while (var62.currentGear < var62.gearTopSpeeds.length - 1 && var62.speed >= var62.gearTopSpeeds[var62.currentGear]) {
                            var62.currentGear++;
                        }

                        while (var62.currentGear > 1 && var62.speed < var62.gearTopSpeeds[var62.currentGear - 1]) {
                            var62.currentGear--;
                        }

                        int var65 = var62.computeSurfaceTopSpeed();
                        var62.targetSpeed = var62.k_i_ar * var65 / 100;
                        RaceEntity racer10 = var62;
                        if (var62.isActive
                            && !racer10.u_z_r
                            && !racer10.k_z_q
                            && !racer10.u_z_d
                            && racer10.u_i_A != 16384
                            && racer10.heightAboveGround <= 0
                            && racer10.u_i_at == 0) {
                            if (racer10.u_i_aO != -1) {
                                racer10.targetSpeed = racer10.speed;
                            }

                            RaceEntity playerRacer = RacingGame.playerRacer;
                            RaceEntity[] racers = RacingGame.racers;
                            if (!playerRacer.u_z_e) {
                                int topSpeed = playerRacer.getTopSpeed();
                                int topSpeed2 = playerRacer.getTopSpeed();
                                int speed2 = playerRacer.speed;
                                if (playerRacer.speed > topSpeed) {
                                    speed2 = topSpeed;
                                }

                                int var72 = racer10.um_a_182(playerRacer);
                                int var73 = GameEngine.FIXED_ONE * (racers.length - racer10.racePosition) / racers.length;
                                speed2 = RacingGame.um_b_250((speed2 << 1) / 3, speed2, var73);
                                int var74 = RacingGame.um_b_250(-2, 8, GameEngine.FIXED_ONE * RacingGame.u_i_aD / 100);
                                byte var75 = 0;
                                if (playerRacer.u_z_r || playerRacer.speed > playerRacer.targetSpeed) {
                                    var75 = 10;
                                }

                                short var76 = RacingGame.k_as_b[18];
                                int var77;
                                byte var78;
                                if ((var77 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * RacingGame.segmentCount + playerRacer.segmentIndex) <= 20) {
                                    var78 = 0;
                                } else if (var77 <= RacingGame.totalSegments / 3) {
                                    var78 = 1;
                                } else if (var77 <= (RacingGame.totalSegments << 1) / 3) {
                                    var78 = 2;
                                } else {
                                    var78 = 3;
                                }

                                if (playerRacer.lap - 1 < 0) {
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

                                if (playerRacer.racePosition <= var79) {
                                    if (racer10.racePosition > playerRacer.racePosition) {
                                        byte var80 = 4;
                                        racer10.aiPaceMode = var80;
                                        if (var72 < -8192) {
                                            var80 = 3;
                                            racer10.aiPaceMode = var80;
                                            if (var72 < -6144 && playerRacer.segmentIndex > 6 && racer10.racePosition == playerRacer.racePosition + 1) {
                                                racer10.segmentIndex = playerRacer.segmentIndex - 4;
                                                racer10.lap = playerRacer.lap;
                                            }
                                        }
                                    } else {
                                        switch (var76) {
                                            case 0:
                                            case 1:
                                                byte var81 = 2;
                                                racer10.aiPaceMode = var81;
                                                break;
                                            case 2:
                                                byte var82 = 4;
                                                racer10.aiPaceMode = var82;
                                        }
                                    }
                                }

                                boolean var83;
                                if ((var83 = var72 < -1024 * RacingGame.segmentCount / 2) && playerRacer.segmentIndex > 6) {
                                    racer10.segmentIndex = playerRacer.segmentIndex - 4;
                                    racer10.lap = playerRacer.lap;
                                }

                                if (var78 == 3) {
                                    label990: {
                                        switch (var76) {
                                            case 0:
                                                if (racer10.racePosition <= playerRacer.racePosition) {
                                                    byte var84 = 2;
                                                    racer10.aiPaceMode = var84;
                                                    break label990;
                                                }

                                                if (racer10.aiPaceMode != 3) {
                                                    break label990;
                                                }
                                                break;
                                            case 1:
                                                if (racer10.racePosition <= playerRacer.racePosition) {
                                                    byte var85 = 4;
                                                    racer10.aiPaceMode = var85;
                                                    break label990;
                                                }

                                                if (racer10.aiPaceMode != 3) {
                                                    break label990;
                                                }
                                                break;
                                            case 2:
                                                if (racer10.racePosition > playerRacer.racePosition) {
                                                    byte var86 = 3;
                                                    racer10.aiPaceMode = var86;
                                                    break label990;
                                                }
                                                break;
                                            default:
                                                break label990;
                                        }

                                        byte var87 = 4;
                                        racer10.aiPaceMode = var87;
                                    }

                                    if (RacingGame.segmentCount - playerRacer.segmentIndex <= 50 && racer10.aiPaceMode == 3) {
                                        byte var88 = 4;
                                        racer10.aiPaceMode = var88;
                                    }
                                }

                                if (racer10.racePosition > RacingGame.playerRacer.racePosition && playerRacer.u_z_e) {
                                    byte var89 = 2;
                                    racer10.aiPaceMode = var89;
                                }

                                switch (racer10.aiPaceMode) {
                                    case 1:
                                        var73 = RacingGame.um_b_250(90, 100, var73);
                                        racer10.targetSpeed = speed2 * var73 / 100;
                                        if (racer10.targetSpeed <= topSpeed2 * 20 / 100) {
                                            racer10.targetSpeed = topSpeed2 * 20 / 100;
                                        }

                                        racer10.throttleMode = 2;
                                        break;
                                    case 2:
                                        var73 = RacingGame.um_b_250(85, 90, var73) + var74;
                                        racer10.targetSpeed = speed2 * (var73 - var75) / 100;
                                        if (racer10.targetSpeed < u_i_aq / 2) {
                                            racer10.targetSpeed = u_i_aq / 2;
                                        }

                                        racer10.throttleMode = 2;
                                        racer10.speed = racer10.targetSpeed;
                                        break;
                                    case 3:
                                        if (!playerRacer.u_z_r) {
                                            if (var72 > 1024) {
                                                var73 = RacingGame.um_b_250(95, 100, var73) + var74;
                                                racer10.targetSpeed = speed2 * (var73 - var75) / 100;
                                            } else {
                                                var73 = RacingGame.um_b_250(100, 105, var73) + var74;
                                                racer10.targetSpeed = speed2 * (var73 - var75) / 100;
                                            }
                                        } else {
                                            racer10.targetSpeed = topSpeed2;
                                        }

                                        if (racer10.targetSpeed < u_i_as) {
                                            racer10.targetSpeed = u_i_as;
                                        }

                                        if (racer10.targetSpeed < topSpeed2) {
                                            racer10.targetSpeed = topSpeed2;
                                        }

                                        racer10.throttleMode = 2;
                                        racer10.speed = racer10.targetSpeed;
                                        if (var72 > 0 || racer10.racePosition < playerRacer.racePosition) {
                                            byte var90 = 2;
                                            racer10.aiPaceMode = var90;
                                            racer10.targetSpeed >>= 1;
                                        }
                                        break;
                                    case 4:
                                        racer10.throttleMode = 2;
                                        var73 = RacingGame.um_b_250(95, 100, var73) + var74;
                                        racer10.targetSpeed = speed2 * (var73 - var75) / 100;
                                        if (racer10.targetSpeed < u_i_ar) {
                                            racer10.targetSpeed = u_i_ar;
                                        }

                                        if (racer10.targetSpeed > topSpeed2) {
                                            racer10.targetSpeed = topSpeed2;
                                        }
                                }
                            }
                        }

                        var62.u_z_y = false;
                        byte var91 = 100;
                        racer10 = var62;
                        byte var92 = 15;
                        racer10.u_i_aO = -1;
                        RaceEntity racer11 = racer10;
                        var91 = -1;
                        int var94 = 5120;
                        int var95 = 0;
                        RaceEntity racer12;
                        if ((racer12 = getRacerAtPosition(racer11.racePosition - 1)) != null) {
                            byte var97;
                            RaceEntity racer13 = racer12;
                            RaceEntity racer14 = racer11;
                            var97 = -1;
                            label962:
                            if (racer14.testRacerCollision(racer13, true)) {
                                if (racer13.previousLateralPosition >= racer13.lateralPosition) {
                                    if (racer13.previousLateralPosition > racer13.lateralPosition) {
                                        var97 = 1;
                                        break label962;
                                    }

                                    if (racer14.lateralPosition > racer13.lateralPosition) {
                                        var97 = 1;
                                        break label962;
                                    }
                                }

                                var97 = 0;
                            }

                            byte var100 = var97;
                            int var101;
                            if (var97 != -1 && (var101 = Math.abs(racer11.um_a_182(racer12))) < 5120 && var101 > 0) {
                                var91 = var100;
                                var94 = var101;
                                var95 = racer12.speed;
                                if (racer11.entityKind == 1 && racer12.entityKind == 0) {
                                    racer11.u_z_y = true;
                                }
                            }
                        }

                        if (var94 < 512 && racer11.speed > var95 && racer12.entityKind != 0) {
                            var91 = 2;
                        }

                        byte var102 = var91;
                        if (var91 != -1) {
                            racer10.u_i_bB = -1;
                            racer10.u_i_aO = var102;
                            racer10.u_i_aN = racer10.segmentIndex;
                            if (racer10.u_i_aO == 0) {
                                int var103 = RacingGame.laneWidth / 10;
                                racer10.lateralPosition -= 25;
                                if (racer10.lateralPosition < RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var103) {
                                    racer10.lateralPosition = RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var103;
                                } else if (racer10.lateralPosition > RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var103) {
                                    racer10.lateralPosition = RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var103;
                                }
                            } else if (racer10.u_i_aO == 1) {
                                int var104 = RacingGame.laneWidth / 10;
                                racer10.lateralPosition += 25;
                                if (racer10.lateralPosition < RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var104) {
                                    racer10.lateralPosition = RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var104;
                                } else if (racer10.lateralPosition > RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var104) {
                                    racer10.lateralPosition = RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var104;
                                }
                            }

                            if (racer10.u_z_y) {
                                racer10.speed = racer10.speed - RacingGame.kmhToFixedMetersPerSecond(50);
                            }
                        } else {
                            if (racer10.segmentIndex < racer10.u_i_aN) {
                                racer10.u_i_aO = -1;
                                if (racer10.u_i_aN == racer10.segmentIndex + 1) {
                                    var92 = 20;
                                }

                                if (racer10.u_i_aO == -1) {
                                    racer10.u_i_aO = 3;
                                }
                            } else if (racer10.segmentIndex > racer10.u_i_aN || racer10.segmentIndex == 0) {
                                racer10.u_i_aO = -1;
                            }

                            if (racer10.u_i_aO == 0) {
                                int var105 = RacingGame.laneWidth / 10;
                                racer10.lateralPosition -= var92;
                                if (racer10.lateralPosition < RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var105) {
                                    racer10.lateralPosition = RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var105;
                                } else if (racer10.lateralPosition > RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var105) {
                                    racer10.lateralPosition = RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var105;
                                }
                            } else if (racer10.u_i_aO == 1) {
                                int var106 = RacingGame.laneWidth / 10;
                                racer10.lateralPosition += var92;
                                if (racer10.lateralPosition < RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var106) {
                                    racer10.lateralPosition = RacingGame.getLeftLaneBlockEdge(racer10.segmentIndex) + var106;
                                } else if (racer10.lateralPosition > RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var106) {
                                    racer10.lateralPosition = RacingGame.getRightLaneBlockEdge(racer10.segmentIndex) - var106;
                                }
                            }

                            if (racer10.u_i_aO == -1) {
                                racer10.u_i_aN = -1;
                            }
                        }

                        var62.um_g_337(var61);
                        label915:
                        if (!var62.k_z_q) {
                            if (var62.u_i_bB != -1) {
                                var61 = 25 * var62.speed / var62.getTopSpeed() << 2;
                                if (var62.lateralPosition < var62.u_i_bB) {
                                    var62.lateralPosition = Math.min(var62.u_i_bB, var62.lateralPosition + var61);
                                    break label915;
                                }

                                if (var62.lateralPosition > var62.u_i_bB) {
                                    var62.lateralPosition = Math.max(var62.u_i_bB, var62.lateralPosition - var61);
                                    break label915;
                                }
                            } else {
                                racer10 = var62;
                                if (RacingGame.u_z_a) {
                                    racer10.u_i_bB = -1;

                                    for (int var107 = 0; var107 < RacingGame.u_ai_d.length; var107++) {
                                        if (RacingGame.u_ai_d[var107] != -99999) {
                                            if (RacingGame.u_ai_d[var107] != -9999) {
                                                racer10.u_i_bB = RacingGame.u_ai_d[var107];
                                            }

                                            RacingGame.u_ai_d[var107] = -99999;
                                            break;
                                        }
                                    }
                                }
                            }

                            if (!var62.u_z_y) {
                                if (!var62.u_z_x
                                    && RacingGame.segmentCurve[var62.segmentIndex] != 0
                                    && RacingGame.segmentCurve[RacingGame.previousSegment(var62.segmentIndex)] == 0) {
                                    var62.u_z_x = GameEngine.randomRange(0, 100) < 10;
                                } else if (var62.u_z_x
                                    && RacingGame.segmentCurve[var62.segmentIndex] == 0
                                    && RacingGame.segmentCurve[RacingGame.previousSegment(var62.segmentIndex)] != 0) {
                                    var62.u_z_x = false;
                                } else if (var62.u_z_x) {
                                    var61 = 25 * var62.speed / var62.getTopSpeed();
                                    var65 = var62.hitboxWidths[5];
                                    if (RacingGame.segmentCurve[var62.segmentIndex] > 0) {
                                        int rightRoadEdge = RacingGame.getRightRoadEdge(var62.segmentIndex) - (var65 << 1);
                                        int var109 = RacingGame.roadHalfWidth - (var65 << 1);
                                        rightRoadEdge = rightRoadEdge < var109 ? rightRoadEdge : var109;
                                        if (var62.lateralPosition < rightRoadEdge) {
                                            var62.lateralPosition += var61 << 1;
                                        }
                                    } else if (RacingGame.segmentCurve[var62.segmentIndex] < 0) {
                                        int leftRoadEdge = RacingGame.getLeftRoadEdge(var62.segmentIndex) + (var65 << 1);
                                        int var111 = -RacingGame.roadHalfWidth + (var65 << 1);
                                        leftRoadEdge = leftRoadEdge > var111 ? leftRoadEdge : var111;
                                        if (var62.lateralPosition > leftRoadEdge) {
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

            if (!this.u_z_r && RacingGame.playerRacer.powerState != 4 && this.powerState != 4) {
                if (this.testRacerCollision(RacingGame.playerRacer, false)) {
                    if ((RacingGame.playerRacer.powerState == 2048 || RacingGame.playerRacer.powerState == 1 || RacingGame.playerRacer.powerState == 32)
                        && this.powerState != 1
                        && this.powerState != 32) {
                        this.applyHit(16384, this.speed, null);
                    }

                    if ((this.powerState == 2048 || this.powerState == 1 || this.powerState == 32)
                        && RacingGame.playerRacer.powerState == 2048
                        && RacingGame.playerRacer.powerState != 1
                        && RacingGame.playerRacer.powerState != 32) {
                        RacingGame.playerRacer.applyHit(16384, RacingGame.playerRacer.speed, null);
                    }

                    if (RacingGame.playerRacer.racePosition > this.racePosition && RacingGame.playerRacer.trailingItemKind != -1) {
                        this.applyHit(16384, this.speed, null);
                        RacingGame.playerRacer.consumeTrailingItem(true);
                    }

                    if (RacingGame.playerRacer.racePosition < this.racePosition && this.trailingItemKind != -1) {
                        RacingGame.playerRacer.applyHit(16384, RacingGame.playerRacer.speed, null);
                        this.consumeTrailingItem(true);
                    }
                }

                RaceEntity racer15;
                if (this.racePosition >= 1 && (racer15 = RacingGame.um_c_281(this.racePosition - 1)) != null && this.testRacerCollision(racer15, false)) {
                    if (racer15.trailingItemKind != -1) {
                        if (this.powerState != 1 && this.powerState != 32) {
                            this.applyHit(16384, this.speed, null);
                        }

                        racer15.consumeTrailingItem(true);
                    }

                    if ((this.powerState == 1 || this.powerState == 32) && racer15.powerState != 1 && racer15.powerState != 32) {
                        racer15.applyHit(16384, racer15.speed, null);
                    }
                }
            }

            if (!RacingGame.isRaceFinished && this.segmentIndex != this.previousSegmentIndex && (var0 = RacingGame.um_a_77(this.segmentIndex, this.lap)) >= 0) {
                RacingGame.recordCheckpointTime(var0, RacingGame.u_ai_s[this.racerId], false);
            }
        }

        this.um_a_190(false);
        this.k_i_aM = RacingGame.findMiniMapPoint(this.segmentIndex, this.k_i_aM);
    }

    private void um_g_337(int var0) {
        if (this.u_z_d) {
            this.u_ob_a.um_a_72(RacingGame.frameDeltaFixed);
        } else if (this.k_z_q) {
            RaceEntity var1 = this;
            if (this.k_z_q) {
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

                var1.k_z_q = false;
                var1.k_i_aQ = var1.screenY;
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
            if (this.itemRouletteTimer <= 0) {
                if (var3.itemUseDelay > 0 && (var3.itemUseDelay -= var2) <= 0) {
                    var3.itemUseDelay = 0;
                }

                var3.itemRouletteTimer = 0;
            } else {
                if (var3.itemRouletteTimer == 8192 && var3.entityKind == 0) {
                    RacingGame.km_a_148(0, 20, false, 0);
                }

                var3.itemRouletteTimer -= var2;
                RacingGame.maybeHandleItemCheat(var3);
                if (var3.itemRouletteTimer <= 0) {
                    if (var3.entityKind == 0) {
                        RacingGame.km_a_148(0, 21, false, 0);
                    }

                    if (var3.forcedNextItem != -1) {
                        var3.u_i_L = var3.forcedNextItem;
                        var3.forcedNextItem = -1;
                    } else {
                        int racePosition2 = var3.racePosition;
                        int var5 = var3 == RacingGame.playerRacer ? 0 : 1;
                        int var6 = racePosition2;
                        var2 = var5;
                        racePosition2 = -1;
                        int var7 = 0;
                        int var8 = GameEngine.randomRange(1, 100);
                        if (var6 > ItemTables.ITEM_ROLL_WEIGHTS[var2].length - 1) {
                            var6 = ItemTables.ITEM_ROLL_WEIGHTS[var2].length - 1;
                        }

                        while (var7 < var8) {
                            if (++racePosition2 >= 9) {
                                racePosition2 = 0;
                            }

                            byte var9 = ItemTables.ITEM_ROLL_WEIGHTS[var2][var6][racePosition2];
                            var7 += var9;
                        }

                        var3.u_i_L = racePosition2;
                    }

                    var3.itemUsesLeft = ItemTables.ITEM_PARAMS[var3.characterType][var3.u_i_L][0];
                    if (var3.itemUsesLeft > 1) {
                        var3.itemUseDelay = ItemTables.ITEM_PARAMS[var3.characterType][var3.u_i_L][2];
                    }

                    if (var3.powerState != 32) {
                        switch (var3.u_i_L) {
                            case 0:
                            case 3:
                            case 6:
                                var3.um_h_346(var3.u_i_L);
                                var3.lastUsedItem = var3.u_i_L;
                                var3.lastUsedItemTimer = ItemTables.LAST_ITEM_DISPLAY_TIME;
                        }
                    }
                } else {
                    var3.u_i_L++;
                    if (var3.u_i_L >= 9) {
                        var3.u_i_L = 0;
                    }
                }
            }

            var3 = this;
            var2 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(var3.segmentIndex << 1) + 1]][6];
            if (var3.u_i_y != 0 && var3.u_i_y != 3) {
                var2 = RacingGame.getRoadPaletteValue(var3.u_i_z, var3.segmentIndex, 10);
            }

            int var10 = RacingGame.um_j_362(var3.segmentIndex) * 360 >> DeviceConfig.angleShift;
            int baseDeceleration2 = var3.baseDeceleration;
            if (var3.throttleMode == 3) {
                baseDeceleration2 = 32000;
            }

            baseDeceleration2 = baseDeceleration2 * (100 - var2) / 100 * (100 + (var10 << 2)) / 100;
            if (var3.u_i_y == 0 || var3.u_i_y == 3) {
                int var12;
                baseDeceleration2 = GameEngine.fixedToInt(var12 = baseDeceleration2 * k_i_aN);
            }

            int var13 = baseDeceleration2;
            var3 = this;
            var2 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(var3.segmentIndex << 1) + 1]][5];
            if (var3.u_i_y != 0 && var3.u_i_y != 3) {
                var2 = RacingGame.getRoadPaletteValue(var3.u_i_z, var3.segmentIndex, 9);
            }

            var10 = var3.currentGear;
            baseDeceleration2 = var3.gearAccelResistance[var10];
            int var14 = var10 <= 1 ? 0 : var3.gearTopSpeeds[var10 - 1];
            int var15 = var3.gearTopSpeeds[var10];
            baseDeceleration2 = var2 * baseDeceleration2;
            var2 = ((var15 - var14) * 100 << 4) / baseDeceleration2;
            var10 = RacingGame.um_j_362(var3.segmentIndex) * 360 >> DeviceConfig.angleShift;
            var2 = var2 * (100 + (var10 << 2)) / 100;
            if (var3.u_i_y == 0 || var3.u_i_y == 3) {
                int var16;
                var2 = GameEngine.fixedToInt(var16 = var2 * k_i_aO);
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
                if (this.u_z_r) {
                    this.targetSpeed = 0;
                    this.speed = 0;
                }

                var13 = var13 * this.k_i_as / 100;
                if (this.segmentIndex < RacingGame.segmentCount >> 3 && this.lap == 1 || this.lap == 0) {
                    var2 = var17 >> 1;
                    var17 += var2 - var2 * this.racePosition / RacingGame.racers.length;
                }

                int var19 = var17 * this.k_i_at / 100;
                var18 = this.um_b_242(var19);
                if (this.canUseItem() && (this.u_i_L != -1 || this.trailingItemKind != -1) && this.itemUseDelay == 0) {
                    this.um_c_278();
                }
            } else {
                baseDeceleration2 = RacingGame.um_j_362(this.segmentIndex);
                if (this.boostTimer <= 0 && baseDeceleration2 < 0) {
                    this.boostTimer = 1;
                }

                int var20 = ((GameEngine.isKeyHeld(3) || GameEngine.isKeyHeld(10)) ? 1 : 0);
                boolean keyHeld = GameEngine.isKeyHeld(4) || GameEngine.isKeyHeld(12);
                if (baseDeceleration2 > 0 || (var20 != 0) || keyHeld && this.boostTimer <= 0) {
                    int var22;
                    var17 = (var22 = var17 << 3) / 10;
                    if (k_z_z) {
                        var17 >>= 1;
                    }
                }

                int var23 = this.um_b_242(var17);
                if ((GameEngine.isKeyHeld(8) || GameEngine.isKeyJustPressed(1) || RacingGame.um_c_278())
                    && RacingGame.gameState == 42
                    && this.powerState != 32
                    && this.ringCount > 0
                    && RacingGame.selectedEventCategory != 2) {
                    this.setPowerState(2048, 9830 * ItemTables.ITEM_PARAMS[this.characterType][2][1] * this.ringCount / 10);
                    int var24 = 9830 * ItemTables.ITEM_PARAMS[this.characterType][2][1] * this.ringCount / 10;
                    var20 = 1;
                    var20 = var24;
                    this.boostTimer = var20;
                    this.speed = this.speed * 115 / 100;
                    this.targetSpeed = this.targetSpeed * 115 / 100;
                    if (this.entityKind == 0) {
                        RacingGame.um_a_85(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                        RacingGame.km_a_148(0, 18, false, 0);
                        um_a_111(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                    }

                    this.ringCount = 0;
                }

                if (RacingGame.areCheatsEnabled && GameEngine.isKeyJustPressed(15)) {
                    this.u_i_L++;
                    if (this.u_i_L >= 9) {
                        this.u_i_L = 0;
                    }

                    this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][0];
                    if (this.itemUsesLeft > 1) {
                        this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][2];
                    }
                }

                if ((GameEngine.isKeyJustPressed(11) || GameEngine.isKeyJustPressed(5) || RacingGame.um_g_335()) && this.canUseItem()) {
                    this.um_c_278();
                }

                var18 = GameEngine.fixedToInt(u_i_bD * var23);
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

                if (this.targetSpeed <= this.speed) {
                    k_i_bC = -1;
                } else if (k_i_bC >= 0 && (k_i_bC += var0) > RacerTuning.UPSHIFT_WINDOW_TIME) {
                    k_i_bC = -1;
                }
            }

            if (this.targetSpeed == 0) {
                this.lastDecelStep = -GameEngine.fixedToInt(var13 * var0);
                if (k_i_bw != 0 && this.entityKind == 0) {
                    if (k_i_bw > RacerTuning.BRAKE_RAMP_TIME) {
                        k_i_bw = RacerTuning.BRAKE_RAMP_TIME;
                    }

                    this.lastDecelStep = this.lastDecelStep
                        + GameEngine.fixedToInt(this.lastDecelStep * RacerTuning.BRAKE_RAMP_EXTRA_DECEL / RacerTuning.BRAKE_RAMP_TIME * k_i_bw);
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
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.u_i_y == 2)) {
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

            if (this.powerStateTimer > 0 && (this.powerStateTimer -= var0) <= 0) {
                this.powerStateTimer = 0;
                if (this.powerState == 32 || this.powerState == 2048) {
                    this.speed = this.getTopSpeed();
                    this.targetSpeed = this.speed;
                }

                this.powerState = 0;
                this.u_i_aR = 0;
            }

            var2 = this.speed;
            if (this.entityKind == 0) {
                if (this.speed >= this.gearTopSpeeds[this.gearTopSpeeds.length - 1]) {
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_SIDE_HIT, 0, 2, 1);
                }

                if (this.u_i_A == 256 && this.u_z_c) {
                    this.lateralPosition = this.lateralPosition;
                    this.speed = 0;
                }

                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var2, var0) * u_i_bE);
                var13 = RacingGame.um_j_362(this.segmentIndex);
                this.advanceAlongTrack(this.distanceThisFrame);
                this.u_i_aK = RacingGame.um_j_362(this.segmentIndex);
                if (this.powerState == 128 && ++slowdownDelayCounter > 30) {
                    this.setPowerState(64, 19660);
                    slowdownDelayCounter = 0;
                }
            } else {
                if (this.powerState == 64) {
                    var2 >>= 1;
                }

                var10 = this.headingAngle;
                this.distanceThisFrame = distanceInTrackUnits(var2, var0);
                baseDeceleration2 = GameEngine.fixedMultiply(GameEngine.cos(var10 - GameEngine.ANGLE_90), this.distanceThisFrame);
                int var25 = GameEngine.fixedToInt(GameEngine.cos(var10 < 0 ? var10 + GameEngine.ANGLE_FULL_CIRCLE : var10) * this.distanceThisFrame);
                if ((this.u_i_A == 256 || this.u_i_A == 2048 || this.u_i_A == 4096) && this.u_z_c) {
                    char var26 = '退';
                    short var27 = 300;
                    int var28 = this.u_i_aM;
                    int var29 = this.u_i_aM <= 18432 ? var28 * 300 / 18432 : (var26 - var28) * 300 / 18432;
                    short var30 = 18432;
                    var13 = 0;
                    if (this.u_i_A == 256) {
                        var13 = var29;
                    }

                    baseDeceleration2 += var13;
                    var25 = 0;
                    this.speed = 0;
                }

                this.lateralPosition += baseDeceleration2;
                var13 = RacingGame.um_j_362(this.segmentIndex);
                this.advanceAlongTrack(var25);
                this.u_i_aK = RacingGame.um_j_362(this.segmentIndex);
            }

            if (this.u_i_at != 3 && this.heightAboveGround == 0) {
                if ((var10 = this.getSurfaceType(this.segmentIndex + 1, false)) == 6) {
                    this.u_i_at = 2;
                } else if (var10 == 5) {
                    this.u_i_at = 1;
                }

                if (var13 - this.u_i_aK > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.powerState != 32) {
                    this.u_i_at = 4;
                }
            }

            if (!this.u_z_k) {
                this.u_z_k = this.u_i_at != 0;
                if (this.speed > 0
                    && this.entityKind == 0
                    && this.getSurfaceType(this.segmentIndex, false) == 4
                    && RacingGame.u_i_aG <= 0
                    && this.spriteId != 46) {
                    RacingGame.um_a_85(1000, 0, 2, 1);
                }
            }

            this.u_z_q = false;
            if (this.heightAboveGround == 0) {
                if (!this.u_z_d && this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6) {
                    this.u_z_d = true;
                    this.um_j_360();
                    if (this.entityKind == 0) {
                        RacingGame.um_a_62();
                    }

                    this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.u_i_aS = 0;
                }

                if (this.u_z_k) {
                    if (this.entityKind == 0 && this.u_i_at != 6 && RacingGame.gameState == 42) {
                        RacingGame.km_a_148(0, 17, false, 7);
                    }

                    this.u_i_aL = 512 << DeviceConfig.fixedPointShift;
                    if (this.u_i_at == 7) {
                        this.u_i_aL = 1024 << DeviceConfig.fixedPointShift;
                    }

                    if (this.u_i_at == 4 || this.u_i_at == 1) {
                        this.u_i_aL = 768 << DeviceConfig.fixedPointShift;
                    }

                    this.heightAboveGround = GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aL) * var0);
                    this.peakJumpHeight = this.heightAboveGround;
                }
            } else {
                this.heightAboveGround = this.heightAboveGround + GameEngine.fixedToInt(GameEngine.fixedToInt(this.u_i_aL) * var0);
                if (this.heightAboveGround > this.peakJumpHeight) {
                    this.peakJumpHeight = this.heightAboveGround;
                }

                var10 = this.u_i_at == 3 ? 1800 : 2200;
                if (this.entityKind == 0 && this.characterType == 2 && this.u_i_at == 3) {
                    var10 >>= 1;
                }

                this.u_i_aL -= var0 * var10;
                if (this.heightAboveGround <= 0) {
                    if (!this.u_z_d && this.getSurfaceType(this.segmentIndex, false) == 6) {
                        this.u_z_d = true;
                        this.um_j_360();
                        if (this.entityKind == 0) {
                            RacingGame.um_a_62();
                        }

                        this.k_i_aQ = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.u_i_aS = 0;
                    }

                    this.u_z_q = true;
                    this.u_z_k = false;
                    this.u_i_at = 0;
                    if (this.u_i_aL < -GameEngine.FIXED_ONE * 1200 && this.u_i_aK == 0) {
                        this.u_i_aL = -(this.u_i_aL / 3);
                        this.heightAboveGround = 1;
                    } else {
                        this.u_i_aL = 0;
                        this.heightAboveGround = 0;
                    }
                }
            }

            var3 = this;
            this.u_i_y = 0;
            baseDeceleration2 = 5 + u_i_C;
            var14 = 5 - u_i_C;
            var15 = var3.hitboxWidths.length;
            if (baseDeceleration2 < 0) {
                var2 = var3.hitboxWidths[var15 - 1];
            } else if (baseDeceleration2 > var15 - 1) {
                var2 = var3.hitboxWidths[var15 - 1];
            } else {
                var2 = var3.hitboxWidths[5 + u_i_C];
            }

            var2 = var3.lateralPosition - var2;
            if (var14 < 0) {
                var10 = var3.hitboxWidths[var15 - 1];
            } else if (var14 > var15 - 1) {
                var10 = var3.hitboxWidths[var15 - 1];
            } else {
                var10 = var3.hitboxWidths[5 - u_i_C];
            }

            var10 = var3.lateralPosition + var10;
            baseDeceleration2 = RacingGame.getLeftLaneBlockEdge(var3.segmentIndex);
            label461:
            if (var2 < baseDeceleration2) {
                var3.u_i_z = 1;
                if ((RacingGame.u_ab_b[var3.segmentIndex] & 2) != 0) {
                    if (var10 < baseDeceleration2 - RacingGame.u_i_ay) {
                        var3.u_i_y = 2;
                        break label461;
                    }

                    if (var2 >= baseDeceleration2 - RacingGame.u_i_ay) {
                        var3.u_i_y = 3;
                        break label461;
                    }
                } else if (var10 < baseDeceleration2) {
                    var3.u_i_y = 2;
                    break label461;
                }

                var3.u_i_y = 1;
            }

            baseDeceleration2 = RacingGame.getRightLaneBlockEdge(var3.segmentIndex);
            label452:
            if (var10 > baseDeceleration2) {
                var3.u_i_z = 2;
                if ((RacingGame.u_ab_b[var3.segmentIndex] & 1) != 0) {
                    if (var2 > baseDeceleration2 + RacingGame.u_i_ay) {
                        var3.u_i_y = 2;
                        break label452;
                    }

                    if (var10 <= baseDeceleration2 + RacingGame.u_i_ay) {
                        var3.u_i_y = 3;
                        break label452;
                    }
                } else if (var2 > baseDeceleration2) {
                    var3.u_i_y = 2;
                    break label452;
                }

                var3.u_i_y = 1;
            }

            if (this.entityKind == 0 && isItemBoxEffectActive) {
                RaceEffects.k_ob_b.um_a_72(var0);
                if (RaceEffects.k_ob_b.isStopped) {
                    RaceEffects.k_ob_b.um_b_240();
                    isItemBoxEffectActive = false;
                }
            }

            if (this.entityKind == 0 && isRingEffectActive) {
                RaceEffects.k_ob_e.um_a_72(var0);
                if (RaceEffects.k_ob_e.isStopped) {
                    RaceEffects.k_ob_e.um_b_240();
                    isRingEffectActive = false;
                }
            }

            if (this.entityKind == 0 && isCrashEffectActive && RacingGame.u_aon_a != null) {
                RacingGame.u_aon_a[0].um_a_72(var0);
                RacingGame.u_aon_a[1].um_a_72(var0);
                RacingGame.u_aon_a[2].um_a_72(var0);
                RacingGame.u_aon_a[3].um_a_72(var0);
                RacingGame.u_aon_a[4].um_a_72(var0);
                if (RacingGame.u_aon_a[4].isStopped) {
                    isCrashEffectActive = false;
                }
            }
        }
    }

    private void um_h_346(int var0) {
        switch (var0) {
            case 0:
                this.trailingItemKind = 3;
                this.trailingItemCount = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
                return;
            case 3:
                this.trailingItemKind = 4;
                this.trailingItemCount = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
            default:
                return;
            case 6:
                this.trailingItemKind = 5;
                this.trailingItemCount = this.itemUsesLeft;
                this.itemUsesLeft = 0;
                this.itemUseDelay = 16384;
        }
    }

    private boolean canUseItem() {
        if (this.u_i_at != 0) {
            return false;
        } else if (this.powerState == 32) {
            return false;
        } else {
            return this.u_z_d ? false : !RacingGame.isRaceFinished;
        }
    }

    private void um_j_360() {
        this.loseRings();
        this.powerState = 0;
        this.consumeTrailingItem(false);
    }

    private boolean um_c_278() {
        RaceEntity var0 = this;
        int var1 = 0;
        switch (var0.trailingItemKind) {
            case 3:
                spawnProjectile(0, var0, 0, false);
                var1 = 1;
                break;
            case 4:
                if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep != 6 && RacingGame.tutorialStep != 4) {
                    spawnProjectile(3, var0, 0, false);
                    var1 = 1;
                }
                break;
            case 5:
                spawnProjectile(6, var0, 0, false);
                var1 = 1;
        }

        if (((var1) != 0)) {
            var0.consumeTrailingItem(false);
            if (var0.entityKind == 0) {
                RacingGame.km_a_148(0, 22, false, 0);
            }
        }

        if (((var1) != 0)) {
            return true;
        }

        if (this.itemRouletteTimer > 0) {
            this.itemRouletteTimer = 50;
            return false;
        }

        if (this.itemUsesLeft <= 0) {
            return false;
        }

        if (this.entityKind == 0 && this.u_i_L != 4 && this.u_i_L != 1 && this.u_i_L != 2 && this.u_i_L != 8) {
            RacingGame.km_a_148(0, 22, false, 0);
        }

        switch (this.u_i_L) {
            case 0:
            case 3:
            case 6:
                this.um_h_346(this.u_i_L);
                break;
            case 1:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.km_a_148(0, 27, false, 0);
                }

                this.setPowerState(1, 18432 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1] / 3);
                break;
            case 2:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.um_a_62();
                }

                this.setPowerState(2048, 9830 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1]);
                int var2 = 9830 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1];
                boolean var3 = true;
                var1 = var2;
                this.boostTimer = var1;
                this.speed = this.speed * 115 / 100;
                this.targetSpeed = this.targetSpeed * 115 / 100;
                if (this.entityKind == 0) {
                    RacingGame.um_a_85(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                    RacingGame.km_a_148(0, 18, false, 0);
                    um_a_111(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                }
                break;
            case 4:
                this.u_on_c.um_a_85(32, 0, 3000, 2);
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.km_a_148(0, 26, false, 0);
                }

                this.setPowerState(1024, 18432 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1]);
                break;
            case 5:
                this.u_on_c.um_a_85(30, 1, 3000, 1);
                break;
            case 7:
                this.u_on_c.um_a_85(31, 1, 6000, 1);
                this.speed = this.speed * 105 / 100;
                this.targetSpeed = this.targetSpeed * 105 / 100;
                break;
            case 8:
                this.lateralPosition = 0;
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.km_a_148(0, 8, true, 0);
                }

                this.setPowerState(32, 19660 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1]);
                this.speed = this.getTopSpeed() * 130 / 100;
                this.targetSpeed = this.speed;
                int var4 = 9830 * ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][1];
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
                        && RacingGame.racers[var6].powerState != 1
                        && RacingGame.racers[var6].powerState != 1024
                        && RacingGame.racers[var6].powerState != 32) {
                        if (RacingGame.racers[var6].entityKind == 0) {
                            RacingGame.racers[var6].setPowerState(128, 78640);
                        } else {
                            RacingGame.racers[var6].setPowerState(64, 19660);
                        }
                    }
                }

                this.isIssuingAreaAttack = false;
        }

        this.itemUsesLeft--;
        if (this.itemUsesLeft <= 0) {
            this.lastUsedItem = this.u_i_L;
            this.lastUsedItemTimer = ItemTables.LAST_ITEM_DISPLAY_TIME;
            this.u_i_L = -1;
        } else {
            this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.u_i_L][2];
        }

        return true;
    }

    private void setPowerState(int var0, int var1) {
        switch (this.powerState) {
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
                this.u_i_aM = 10;
                u_i_D = 0;
                break;
            case 256:
                if (this.entityKind != 0 && this.speed > RacingGame.kmhToFixedMetersPerSecond(100)) {
                    this.speed = Math.min(RacingGame.kmhToFixedMetersPerSecond(60), this.speed >> 2);
                }
            case 2048:
            case 4096:
        }

        this.powerState = var0;
        this.powerStateTimer = var1;
    }

    final void consumeTrailingItem(boolean var0) {
        if (this.trailingItemCount > 0 && var0) {
            this.u_on_f.um_a_85(30, 6, 3000, 1);
        }

        this.trailingItemCount--;
        if (this.trailingItemCount <= 0) {
            this.trailingItemKind = -1;
            this.itemUseDelay = 0;
        } else {
            this.itemUseDelay = 65536;
        }
    }

    final void deactivate() {
        if (this.entityKind == 2) {
            if (this.lastUsedItem != -1) {
                RaceEffects.hidePopup(this.lastUsedItem);
            }

            RaceEntity racer;
            if (this.u_i_L == 3 && (racer = RacingGame.um_a_71(this.projectileTargetId)) != null) {
                racer.isLockedOnByHoming = false;
            }

            if (this.u_i_L == 6 && RacingGame.gameState == 42) {
                RacingGame.addDynamicRoadObject(3, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
            }
        }

        this.isActive = false;
    }

    static void deactivateAllProjectiles() {
        RaceEntity[] itemProjectiles = RacingGame.itemProjectiles;

        for (int var1 = 0; var1 < itemProjectiles.length; var1++) {
            RaceEntity racer;
            if ((racer = itemProjectiles[var1]).isActive) {
                racer.deactivate();
            }
        }
    }

    final void um_d_302(int var0) {
        int var1 = this.u_i_L;
        if (this.projectileDirection == 0) {
            this.itemRouletteTimer -= var0;
            this.itemRouletteTimer = Math.max(this.itemRouletteTimer, 0);
        }

        if (this.itemRouletteTimer == 0) {
            this.deactivate();
        } else {
            if (var1 == 3
                && getSegmentDistance(
                        this.segmentIndex,
                        this.segmentProgress,
                        RacingGame.um_b_244(this.k_i_aL).segmentIndex,
                        RacingGame.um_b_244(this.k_i_aL).segmentProgress
                    )
                    >= 1024
                && this.projectileTargetId == -1) {
                RaceEntity var2 = this;
                int var3 = RacingGame.um_b_244(this.k_i_aL).racePosition - 1;

                RaceEntity racer;
                while (true) {
                    if (var3 < 0) {
                        racer = null;
                        break;
                    }

                    if (RacingGame.racers[var3].segmentIndex - var2.segmentIndex >= 0) {
                        int var5;
                        racer = Math.abs(var5 = RacingGame.racers[var3].lateralPosition - var2.lateralPosition) == 0
                            ? RacingGame.racers[var3]
                            : RacingGame.racers[var3];
                        break;
                    }

                    var3--;
                }

                var2 = racer;
                if (racer != null) {
                    this.projectileTargetId = var2.racerId;
                    if (this.segmentIndex < RacingGame.playerRacer.segmentIndex && this.projectileTargetId == RacingGame.playerRacer.racerId) {
                        this.lastUsedItem = RaceEffects.findFreePopupRow();
                        int var6 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        RaceEffects.showPopup(this.lastUsedItem, var6, 1);
                    }
                }
            }

            if (var1 == 6 || var1 == 0 || var1 == 3 || var1 == 11) {
                int var7 = var0;
                RaceEntity var8 = this;
                var0 = 0;
                if (var8.u_i_A != 0) {
                    var8.deactivate();
                } else {
                    label227: {
                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bE);
                            var0 = var8.headingAngle;
                            var0 = GameEngine.fixedMultiply(GameEngine.cos(var8.headingAngle - GameEngine.ANGLE_90), var8.distanceThisFrame);
                        } else if (var8.projectileTargetId == -1) {
                            var8.speed = 341333;
                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bE);
                            var0 = 0;
                        } else if (var8.u_i_L == 3 || var8.u_i_L == 11) {
                            RaceEntity racer2 = RacingGame.um_b_244(var8.projectileTargetId);
                            if (var8.u_i_L == 3) {
                                if (racer2.powerState == 4) {
                                    var8.deactivate();
                                    if (var8.projectileDirection == 1) {
                                        RacingGame.playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                                    }
                                    break label227;
                                }

                                var8.speed = 341333;
                                if (var8.projectileDirection == 1) {
                                    var8.speed = 0;
                                }
                            } else {
                                var8.speed = racer2.speed + RacingGame.kmhToFixedMetersPerSecond(20);
                            }

                            var8.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(var8.speed, var7) * u_i_bE);
                            int var10;
                            if ((var10 = Math.abs(var8.um_a_182(racer2))) == 0) {
                                var10 = 1;
                            }

                            var0 = var8.distanceThisFrame;
                            var0 = (var8.distanceThisFrame << DeviceConfig.fixedPointShift) / var10;
                            var8.u_i_aJ = racer2.lateralPosition - var8.lateralPosition;
                            if (var0 == 0) {
                                var0 = 1 << DeviceConfig.fixedPointShift;
                            }

                            if (var7 == 0) {
                                var0 = 0;
                            } else {
                                var10 = var8.u_i_aJ;
                                var8.u_i_aJ = (var8.u_i_aJ << DeviceConfig.fixedPointShift) / var7;
                                var8.u_i_aJ = GameEngine.fixedToInt(var8.u_i_aJ * var0);
                                if ((var0 = GameEngine.fixedToInt(var8.u_i_aJ * var7)) > 200) {
                                    var0 = 200;
                                }

                                if (var0 < -200) {
                                    var0 = -200;
                                }
                            }
                        }

                        RaceEntity racer3 = var8;
                        var8.previousSegmentProgress = racer3.segmentProgress;
                        racer3.previousSegmentIndex = racer3.segmentIndex;
                        racer3.previousLateralPosition = racer3.lateralPosition;
                        racer3.previousLap = racer3.lap;
                        racer3.previousSpeed = racer3.speed;
                        var8.lateralPosition += var0;
                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
                            int var12 = RacingGame.segmentRoadFlags[var8.segmentIndex] & 1;
                            var0 = RacingGame.segmentRoadFlags[var8.segmentIndex] >> 1 & 1;
                            var7 = -RacingGame.roadHalfWidth + var12 * RacingGame.laneWidth - RacingGame.shoulderWidth;
                            var0 = RacingGame.roadHalfWidth - var0 * RacingGame.laneWidth + RacingGame.shoulderWidth;
                            if (var8.lateralPosition > var0 || var8.lateralPosition < var7) {
                                if (var8.u_i_L == 6) {
                                    var8.deactivate();
                                    break label227;
                                }

                                var8.um_a_79(-var8.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                            }
                        }

                        var8.advanceAlongTrack(var8.distanceThisFrame);
                        if (var8.u_i_L == 3 && var8.projectileTargetId != -1) {
                            RaceEntity racer4 = RacingGame.um_b_244(var8.projectileTargetId);
                            if (var8.segmentIndex > racer4.segmentIndex
                                || var8.segmentIndex == racer4.segmentIndex && var8.segmentProgress > racer4.segmentProgress) {
                                var8.segmentIndex = racer4.segmentIndex;
                                var8.segmentProgress = racer4.segmentProgress;
                            }
                        }

                        if (var8.u_i_L == 0 || var8.u_i_L == 6) {
                            int previousSegmentIndex2 = var8.previousSegmentIndex;
                            if (var8.previousSegmentIndex != var8.segmentIndex) {
                                var0 = 0;
                                if (Math.abs(var7 = var8.segmentIndex - previousSegmentIndex2) > RacingGame.segmentCount >> 1) {
                                    if (var7 > 0) {
                                        var7 -= RacingGame.segmentCount;
                                    } else {
                                        var7 += RacingGame.segmentCount;
                                    }
                                }

                                while (previousSegmentIndex2 != var8.segmentIndex) {
                                    if (var7 > 0) {
                                        if (++previousSegmentIndex2 >= RacingGame.segmentCount) {
                                            previousSegmentIndex2 = 0;
                                        }

                                        var0 += RacingGame.segmentCurve[previousSegmentIndex2];
                                    } else if (var7 < 0) {
                                        if (--previousSegmentIndex2 < 0) {
                                            previousSegmentIndex2 = RacingGame.segmentCount;
                                        }

                                        var0 -= RacingGame.segmentCurve[previousSegmentIndex2];
                                    }
                                }

                                var8.um_a_79(var8.headingAngle + var0, RacingGame.MAX_HEADING_ANGLE);
                            }
                        }

                        if (var8.u_i_L == 3 && var8.projectileDirection != 1 && RacingGame.u_i_D % 2 == 0) {
                            RacingGame.addDynamicRoadObject(4, var8.segmentIndex, var8.lateralPosition, var8.segmentProgress, var8.heightAboveGround);
                        }

                        if (var8.u_i_L == 6 && RacingGame.u_i_D % 2 == 0) {
                            RacingGame.addDynamicRoadObject(5, var8.segmentIndex, var8.lateralPosition, var8.segmentProgress, var8.heightAboveGround);
                        }
                    }
                }
            }

            if ((var1 == 0 || var1 == 3) && this.lastUsedItem != -1) {
                if (this.segmentIndex < RacingGame.playerRacer.segmentIndex) {
                    int var15 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                    RaceEffects.setPopupX(this.lastUsedItem, var15);
                    return;
                }

                RaceEffects.hidePopup(this.lastUsedItem);
                this.lastUsedItem = -1;
            }
        }
    }

    static RaceEntity spawnProjectile(int var0, RaceEntity racer, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        RaceEntity[] itemProjectiles = RacingGame.itemProjectiles;
        var3 = 0;

        RaceEntity racer2;
        while (true) {
            if (var3 >= itemProjectiles.length) {
                racer2 = itemProjectiles[0];
                break;
            }

            if (!itemProjectiles[var3].isActive) {
                racer2 = itemProjectiles[var3];
                break;
            }

            var3++;
        }

        RaceEntity racer3 = racer2;
        racer2.um_a_89(racer.lap, racer.segmentIndex, racer.segmentProgress, racer.lateralPosition, racer.distanceThisFrame);
        racer3.hitboxWidths = new int[12];
        racer3.hitboxWidths[0] = 100;
        racer3.hitboxWidths[1] = 97;
        racer3.hitboxWidths[2] = 93;
        racer3.hitboxWidths[3] = 87;
        racer3.hitboxWidths[4] = 82;
        racer3.hitboxWidths[5] = 120;
        racer3.hitboxWidths[6] = 82;
        racer3.hitboxWidths[7] = 87;
        racer3.hitboxWidths[8] = 93;
        racer3.hitboxWidths[9] = 97;
        racer3.hitboxWidths[10] = 100;
        racer3.hitboxWidths[11] = 240;
        racer3.projectileDirection = var2;
        racer3.isActive = true;
        racer3.u_i_L = var0;
        racer3.lastUsedItem = -1;
        racer3.k_i_aL = racer.racerId;
        racer3.itemRouletteTimer = 40960;
        if (var0 == 6) {
            racer3.spriteId = 37;
            racer3.itemRouletteTimer = 40960;
            racer3.projectileTargetId = -1;
            if (racer.entityKind == 0) {
                racer3.um_a_79(racer.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                racer3.um_a_79(RacingGame.segmentCurve[racer3.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            racer3.speed = 341333;
            racer3.heightAboveGround = 0;
        } else if (var0 == 0) {
            racer3.spriteId = 35;
            racer3.itemRouletteTimer = 20480;
            racer3.projectileTargetId = -1;
            if (racer3.segmentIndex < RacingGame.playerRacer.segmentIndex && RacingGame.playerRacer.segmentIndex - racer3.segmentIndex < 15) {
                racer3.lastUsedItem = RaceEffects.findFreePopupRow();
                var0 = racer3.lateralPosition - RacingGame.playerRacer.lateralPosition;
                RaceEffects.showPopup(racer3.lastUsedItem, var0, 0);
            }

            if (racer.entityKind == 0) {
                racer3.um_a_79(racer.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                racer3.um_a_79(RacingGame.segmentCurve[racer3.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            racer3.speed = 341333;
            racer3.heightAboveGround = 0;
        } else if (var0 == 3) {
            RaceEntity racer4 = null;
            if (var2 == 1) {
                racer4 = getRacerAtPosition(racer.getRankBehind());
            }

            if (RacingGame.selectedEventCategory == 6) {
                racer4 = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0];
            }

            if (racer4 != null) {
                if (racer4 == RacingGame.playerRacer) {
                    int var8 = racer3.segmentIndex - 10;
                    racer3.segmentIndex = var8 < 0 ? 0 : var8;
                }

                racer4.u_ob_b.um_a_85(30, 3, 1000, -1);
                racer4.isLockedOnByHoming = true;
            }

            racer3.projectileTargetId = racer4 == null ? -1 : racer4.racerId;
            racer3.spriteId = 36;
            racer3.heightAboveGround = 150;
        }

        return racer3;
    }

    final void um_e_318(int var0) {
        this.aiPaceMode = var0;
    }

    final int um_a_182(RaceEntity racer) {
        int segmentProgress2 = racer.segmentProgress;
        int segmentIndex2 = racer.segmentIndex;
        int lap2 = racer.lap;
        int segmentProgress3 = this.segmentProgress;
        int segmentIndex3 = this.segmentIndex;
        int lap3 = this.lap;
        int var7 = (this.lap - lap2) * RacingGame.segmentCount;
        int var8 = segmentIndex3 - segmentIndex2;
        int var9;
        return ((var9 = var7 + var8) << 10) + segmentProgress3 - segmentProgress2;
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

    private void updateGear() {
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
                k_i_bC = 0;
                return;
            }

            k_i_bC = -1;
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

        u_i_aT = u_i_C;
        u_i_C = 0;
        int var2;
        if ((var2 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> DeviceConfig.angleShift == 0) {
            if (var0 < 0) {
                var0 = -RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }

            if (var0 > 0) {
                var0 = RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }
        }

        if (Math.abs((var2 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> DeviceConfig.angleShift) < RacingGame.SHARP_CURVE_ANGLE) {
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

        if (this.powerState == 32) {
            u_i_D++;
        } else {
            label147: {
                if (this.u_i_A == 512) {
                    if (++u_i_D <= k_i_aa) {
                        break label147;
                    }
                } else if (this.u_i_A == 16384 || this.powerState == 1 || this.u_i_A == 1024 || this.u_i_A == 2048 || this.u_i_A == 4096) {
                    u_i_D++;
                    int[] ints;
                    if (this == RacingGame.playerRacer) {
                        ints = playerHitSpinFrames;
                    } else {
                        ints = aiHitSpinFrames;
                    }

                    if (u_i_D < ints.length) {
                        break label147;
                    }

                    this.u_i_aM = 10;
                }

                u_i_D = 0;
            }
        }

        if (var0 <= -RacingGame.STEER_ANGLE_LIMIT) {
            u_i_C = -4;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
            u_i_C = -3;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
            u_i_C = -2;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
            u_i_C = -1;
        } else if (var0 >= RacingGame.STEER_ANGLE_LIMIT) {
            u_i_C = 4;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
            u_i_C = 3;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
            u_i_C = 2;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
            u_i_C = 1;
        }

        switch (this.driftDirection) {
            case -1:
                u_i_C = -4;
                break;
            case 1:
                u_i_C = 4;
                break;
            default:
                if (Math.abs(u_i_C) < 2) {
                    u_i_C = this.steerInput;
                }
        }

        if (u_i_C < u_i_aT) {
            u_i_C = u_i_aT - 1;
        } else if (u_i_C > u_i_aT) {
            u_i_C = u_i_aT + 1;
        }

        byte var4 = 3;
        if (this.driftDirection != 0) {
            var4 = 4;
        }

        if (u_i_C > var4) {
            u_i_C = var4;
        }

        if (u_i_C < -var4) {
            u_i_C = -var4;
        }

        if (this.isDriftRecovering) {
            if (RacingGame.postDriftLeanFrame < 4) {
                u_i_C = RacingGame.postDriftLeanDirection * 3;
                return;
            }

            if (RacingGame.postDriftLeanFrame < 8) {
                u_i_C = RacingGame.postDriftLeanDirection << 1;
                return;
            }

            if (RacingGame.postDriftLeanFrame < 12) {
                u_i_C = RacingGame.postDriftLeanDirection;
                return;
            }

            if (RacingGame.postDriftLeanFrame > 16) {
                u_i_C = 0;
            }
        }
    }

    private int getSurfaceType(int var0, boolean var1) {
        if (var0 >= RacingGame.segmentCount) {
            var0 -= RacingGame.segmentCount;
        }

        int var2 = RacingGame.segmentRoadsideImage[(var0 << 1) + 1];
        if (var1 && this.u_i_y != 0 && this.u_i_y != 3) {
            var2 = RacingGame.getRoadPaletteValue(this.u_i_z, var0, 12);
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
        if (this.isOnGround() && !this.u_z_r) {
            int var1 = RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1];
            if (this.u_i_y != 0 && this.u_i_y != 3) {
                var1 = RacingGame.getRoadPaletteValue(this.u_i_z, this.segmentIndex, 12);
            }

            if (var1 == 2) {
                this.um_a_109(
                    var0,
                    1,
                    this.speed > 0
                            && (u_i_F > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW || u_i_C == 0 && this.targetSpeed < this.speed >> 1)
                        || RacingGame.startBoostCharge > 0
                        || this.driftDirection != 0
                );
            } else {
                this.um_a_109(var0, 1, this.speed > 0 || RacingGame.startBoostCharge > 0 || this.driftDirection != 0);
            }
        } else {
            resetDustPuffs();
        }
    }

    private boolean um_a_79(int var0, int var1) {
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

    private boolean um_b_249(int var0, int var1) {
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
        boolean var1 = this.powerState == 32;
        this.moveAlongTrack(this.previousSegmentIndex, var0, false, var1);
    }

    private void moveAlongTrack(int var0, int var1, boolean param2, boolean param3) { int var3 = param3 ? 1 : 0; int var2 = param2 ? 1 : 0;
        if (this.entityKind == 0 && (var2 == 0)) {
            if (this.u_z_r && this.speed > 0) {
                if (this.u_z_s) {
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
                            u_i_B = u_i_B + (RacingGame.frameDeltaFixed >> 1);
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
                            u_i_B = u_i_B + (RacingGame.frameDeltaFixed >> 1);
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
                        RacingGame.resetSegmentMarks();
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
                    this.um_a_79(this.headingAngle + var6, RacingGame.MAX_HEADING_ANGLE);
                    this.um_b_249(this.headingAngle + var3, RacingGame.MAX_HEADING_ANGLE);
                }
            }

            if (((var2) != 0)) {
                var3 = ((this.getCrashSpinAngle()));
                if (this.lateralPosition > 0) {
                    var3 = -var3;
                }

                this.headingAngle = var3;
                this.bodyAngle = var3 >> 1;
                return;
            }
        } else {
            if (var1 == 0) {
                return;
            }

            var2 = Math.abs(var0 = RacingGame.segmentCurve[this.segmentIndex]);
            int var9;
            if ((var9 = GameEngine.fixedToInt(((var3 = ((1024 - var1))) * var2 << DeviceConfig.fixedPointShift) / 1024)) != var2) {
                var2 -= var9;
            }

            if (var2 != 0) {
                int var10;
                int var11 = (var10 = GameEngine.fixedToInt(((var0 = RacingGame.ANGLE_UNITS_PER_RADIAN * var1) << DeviceConfig.fixedPointShift) / var2))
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
                        RacingGame.resetSegmentMarks();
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
                this.um_a_79(this.headingAngle + var2, RacingGame.MAX_HEADING_ANGLE);
                this.um_b_249(this.headingAngle + var2, RacingGame.MAX_HEADING_ANGLE);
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
            if (this.segmentIndex >= RacingGame.um_f_327(0) && this.segmentIndex <= RacingGame.um_h_345(0)) {
                return -1;
            } else {
                return this.segmentIndex >= RacingGame.um_g_336(0) && this.segmentIndex <= RacingGame.um_i_354(0) ? 1 : 0;
            }
        } else {
            return 0;
        }
    }

    static int getRoadCenterLateral() {
        int var0 = RacingGame.laneDivisions >> 1;
        int var1 = RacingGame.segmentRoadFlags[0] & 1;
        int var2 = RacingGame.segmentRoadFlags[0] >> 1 & 1;
        return GameEngine.fixedToInt((-(var0 - var1) + (var0 - var2) << DeviceConfig.fixedPointShift >> 1) * RacingGame.roadHalfWidth);
    }

    private int getSteeringOverlayFrame() {
        byte var0 = -1;
        if (this.powerState == 32) {
            return -1;
        }

        if (u_i_C == -4) {
            if (this.steerInput == -1) {
                var0 = 48;
            } else if (this.steerInput == 1) {
                var0 = 46;
            } else {
                var0 = 47;
            }
        } else if (u_i_C == 4) {
            if (this.steerInput == 1) {
                var0 = 45;
            } else if (this.steerInput == -1) {
                var0 = 43;
            } else {
                var0 = 44;
            }
        }

        if (this.throttleMode == 1 && u_i_C == 0 && this.u_i_A != 16384) {
            var0 = 23;
        }

        return var0;
    }

    static {
        int[] ints = new int[]{0, 80, 10, 120, 10, UNUSED_QUARTER_FIXED_ONE, 80, 10, 100, 10, UNUSED_HALF_FIXED_ONE, 80, 10, 60, 10};
        ints = new int[]{
            (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 5, UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG << 3, (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 10
        };
        ints = new int[]{
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 5,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) << 3,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 10
        };
    }
}
