import javax.microedition.lcdui.Graphics;

final class RaceEntity {
    int racerId;
    int entityKind;
    boolean isActive;
    boolean maybeIsOnSecondBranch;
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
    boolean isDriftSparksActive;
    boolean isSlipstreaming;
    int throttleMode;
    int speed;
    int previousSpeed;
    static int speedDelta;
    int targetSpeed;
    int lastDecelStep;
    int distanceThisFrame;
    int headingAngle;
    int bodyAngle;
    int steerInput;
    int driftDirection;
    boolean isDriftEntering;
    boolean isDriftEndRequested;
    boolean isDriftRecovering;
    int steerHeldTime;
    int steeringSmoothed;
    static int steerHoldTime;
    int segmentIndex;
    int previousSegmentIndex;
    int lateralPosition;
    int previousLateralPosition;
    int segmentProgress;
    int previousSegmentProgress;
    int lateralBump;
    int heightAboveGround;
    int peakJumpHeight;
    int lap;
    int previousLap;
    int screenX;
    int screenY;
    int shadowScreenY;
    int spriteScale;
    int visibleSlot;
    int homingLateralRate;
    int slopeAfterMove;
    int verticalVelocity;
    boolean hasJustLanded;
    int offRoadState;
    int offRoadSide;
    boolean isInHitState;
    boolean isWallCrashed;
    boolean crashedOnLeftSide;
    int hitStateTimer;
    int hitState;
    int avoidUntilSegment = 0;
    RaceEntity avoidTarget = null;
    int avoidDirection = -1;
    int controlLockTimer;
    static int maybeDriftTimeBudget;
    static int steerLean;
    static int hitAnimFrame;
    static int spinAnimFrameCount;
    int animFrame;
    int allStarAnimPhase;
    int fallFrameCounter;
    boolean isFallingOffTrack;
    static int previousSteerLean;
    static int maybeScreenYOffset;
    static int skidMarkTimer;
    static int timedOverlayRemaining;
    static int timedOverlaySprite;
    static int timedOverlayAnim;
    static int timedOverlayOffsetX;
    static int screenEffectFrame;
    static int screenEffectElapsed;
    static int screenEffectDuration;
    static boolean isScreenEffectLooping;
    static int screenEffectPriority;
    int racePosition;
    int statsIndex;
    int aiTopSpeedPercent;
    int aiDecelPercent;
    int aiAccelPercent;
    static AnimatedSprite characterSprite;
    static AnimatedSprite screenEffectSprite;
    static AnimatedSprite sparkSprite;
    static AlphaSpriteAnimator slipstreamEffect;
    AlphaSpriteAnimator maybeStunEffect;
    AlphaSpriteAnimator itemEffect;
    AlphaSpriteAnimator incomingAttackEffect;
    AlphaSpriteAnimator ringLossEffect;
    AlphaSpriteAnimator maybeAuxEffect;
    SpriteAnimator lockOnMarker;
    AlphaSpriteAnimator itemUsedEffect;
    boolean isAimingBackward;
    boolean maybeRearAimFlag;
    int maybeRearAimTimer;
    int rearAimTargetId;
    static AlphaSpriteAnimator crashSpinAnim;
    static AlphaSpriteAnimator crashSmokeAnim;
    static SoundManager unusedVolumeController;
    static int[] dustPuffTimeLeft = new int[8];
    static int[] dustPuffLifetime = new int[8];
    static int[] dustPuffX = new int[8];
    static int[] dustPuffY = new int[8];
    static int dustSpawnTimer = 0;
    static int nextDustPuffIndex = 0;
    int heldItem = -1;
    int forcedNextItem = -1;
    int trailingItemKind;
    int trailingItemCount;
    int lastUsedItem = -1;
    int lastUsedItemTimer;
    int ringCount = 0;
    boolean isLockedOnByHoming = false;
    int itemUsesLeft;
    int itemRouletteTimer;
    int boostTimer;
    int powerState;
    int powerStateTimer;
    int itemUseDelay;
    int projectileDirection;
    int projectileTargetId;
    int projectileOwnerId;
    static final int[][] COLLISION_HIT_FLAGS = new int[][]{{4, 2}, {128, 2}, {2, 4}, {64, 4}};
    int maybeTrackSectionIndex;
    static int decelScale;
    static int accelScale;
    static int topSpeedScale;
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
    int shieldBubbleRadius;
    int shieldBubbleRingCount;
    int shieldBubbleCycle;
    boolean isShieldFlashing;
    boolean isRespawning;
    int respawnValue;
    static int slipstreamRange = 4096;
    public int characterType;
    public int spriteId;
    public int maybeSecondarySpriteId;
    public int paletteIndex;
    public int allStarAnimFrameCount;
    public int allStarLoopFrames;
    public String driverName;
    public static int[] aiHitSpinFrames = new int[]{2, 5, 8, 8, 5, 2};
    public static int[] playerHitSpinFrames = new int[]{2, 3, 5, 7, 8, 2, 3, 5, 7, 8};
    public static int lastKnownSegment;
    public static int lastKnownLateral;
    public static int lastKnownProgress;
    static int hoverLift;
    static boolean isItemBoxEffectActive;
    static boolean isRingEffectActive;
    static boolean isCrashEffectActive;
    boolean isIssuingAreaAttack = false;
    public static int slowdownDelayCounter = 0;
    static final int UNUSED_QUARTER_FIXED_ONE = GameEngine.FIXED_ONE / 4;
    static final int UNUSED_HALF_FIXED_ONE = GameEngine.FIXED_ONE / 2;
    static final int UNUSED_ANGLE_36_DEG = 36 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int UNUSED_ANGLE_21_DEG = 21 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int UNUSED_SCALED_35 = 35 << DeviceConfig.fixedPointShift;
    static final int UNUSED_SCALED_19 = 19 << DeviceConfig.fixedPointShift;
    int aiPaceMode = -1;
    static final int AI_SLOW_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(130);
    static final int AI_SLOW_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(150);
    static final int AI_FAST_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(185);
    static final int AI_FAST_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(215);
    static final int AI_CATCH_UP_MIN_SPEED_EASY = RacingGame.kmhToFixedMetersPerSecond(195);
    static final int AI_CATCH_UP_MIN_SPEED_HARD = RacingGame.kmhToFixedMetersPerSecond(215);
    static int aiSlowMinSpeed;
    static int aiFastMinSpeed;
    static int aiCatchUpMinSpeed;
    int aiTargetLateral;
    boolean maybeIsCuttingCorner = false;
    boolean maybeIsBlockedByPlayer;
    boolean isInJump;
    int jumpType;
    boolean isFallRequested;
    private static int turnSpeedFactor;
    private static int turnAccelFactor;
    private static int turnDistanceFactor;

    private boolean isLateralOverlap(RaceEntity racer, int var1, int var2) {
        return this.isLateralOverlapWide(racer, var1, var2, false);
    }

    private boolean isLateralOverlapWide(RaceEntity racer, int var1, int var2, boolean var3) {
        RaceEntity racer2 = racer;
        if (racer.isRespawning) {
            return false;
        }

        int var5 = this.hitboxWidths[5];
        int var6 = this.hitboxWidths[5];
        if (var3) {
            var5 <<= 1;
            var6 <<= 1;
        }

        int lateralPosition2 = this.lateralPosition;
        int lateralPosition3 = racer2.lateralPosition;
        if (lateralPosition2 == lateralPosition3) {
            return true;
        } else {
            return lateralPosition2 <= lateralPosition3 || this.previousLateralPosition >= racer2.previousLateralPosition && lateralPosition2 - var5 >= lateralPosition3 + var2
                ? lateralPosition2 < lateralPosition3 && (this.previousLateralPosition > racer2.previousLateralPosition || lateralPosition2 + var6 > lateralPosition3 - var1)
                : true;
        }
    }

    private boolean testRacerCollision(RaceEntity racer, boolean var1) {
        if (this != racer && this.isActive && (!this.isWallCrashed || this.entityKind == 0)) {
            boolean var2 = racer.entityKind == 0 && RacingGame.startBoostCharge > 0;
            RaceEntity racer2 = racer;
            int trackBranch = this.getTrackBranch();
            int trackBranch2 = racer2.getTrackBranch();
            if (trackBranch != 0 && trackBranch != trackBranch2) {
                return false;
            }

            int var6;
            if (Math.abs(var6 = this.heightAboveGround - racer2.heightAboveGround) > 100) {
                return false;
            }

            int var7 = this.hitboxWidths[5];
            int var8 = this.hitboxWidths[5];
            int var9 = this.hitboxWidths[11];
            int var10 = racer2.hitboxWidths[5];
            int var11 = racer2.hitboxWidths[5];
            int var12 = racer2.hitboxWidths[11];
            int lateralPosition2 = this.lateralPosition;
            int lateralPosition3 = racer2.lateralPosition;
            int segmentDistance = getSegmentDistance(this.segmentIndex, this.segmentProgress, racer2.segmentIndex, racer2.segmentProgress);
            int segmentDistance2 = getSegmentDistance(this.previousSegmentIndex, this.previousSegmentProgress, racer2.previousSegmentIndex, racer2.previousSegmentProgress);
            int var17;
            if (Math.abs(var17 = segmentDistance - segmentDistance2) >> 10 > RacingGame.segmentCount >> 1) {
                return false;
            }

            if (!var1
                || (segmentDistance <= 0 && segmentDistance >= -5120 || this.maybeIsOnSecondBranch != racer2.maybeIsOnSecondBranch)
                    && (segmentDistance >= 0 && segmentDistance <= 5120 || this.maybeIsOnSecondBranch == racer2.maybeIsOnSecondBranch)) {
                if (!var1
                    || (segmentDistance > 0 || this.maybeIsOnSecondBranch != racer2.maybeIsOnSecondBranch)
                        && (segmentDistance <= 0 || this.maybeIsOnSecondBranch == racer2.maybeIsOnSecondBranch)) {
                    int var18;
                    int var19 = Math.abs(var18 = racer2.speed - this.speed);
                    int var20 = 0;
                    int var21 = 0;
                    int var22 = 0;
                    int var23 = 0;
                    int var24 = 0;
                    int var25 = 0;
                    int var26 = 0;
                    int var27 = 0;
                    int var28 = 0;
                    int var29 = 0;
                    int var30 = 0;
                    int var31 = 0;
                    int bodyAngle2 = racer2.bodyAngle;
                    byte var33;
                    if (racer2.entityKind == 0) {
                        int var34 = GameEngine.cos(bodyAngle2);
                        int var35 = GameEngine.cos(bodyAngle2 - GameEngine.ANGLE_90);
                        int var36 = var12 * var34;
                        int var37 = (var12 >> 1) * var35;
                        var20 = GameEngine.fixedToInt(var36 + var10 * var35);
                        var21 = GameEngine.fixedToInt(var36 - var11 * var35);
                        var22 = GameEngine.fixedToInt(var37 - var10 * var34);
                        var23 = GameEngine.fixedToInt(var37 + var11 * var34);
                        var24 = GameEngine.fixedToInt(var10 * var35);
                        var25 = GameEngine.fixedToInt(-var11 * var35);
                        var26 = GameEngine.fixedToInt(-var37 - var10 * var34);
                        var27 = GameEngine.fixedToInt(-var37 + var11 * var34);
                        int var38 = var20 - var25;
                        int var39 = var21 - var24;
                        var10 = -(var22 < var26 ? var22 : var26);
                        var11 = var23 > var27 ? var23 : var27;
                        var33 = (byte)(var38 > var39 ? var38 : var39);
                        var28 = -var7;
                        var29 = var9;
                        var30 = var7 + var8;
                        var31 = var9;
                    } else {
                        boolean var40 = false;
                        boolean var41 = false;
                        var20 = 0;
                        var21 = 0;
                        var22 = -GameEngine.fixedToInt(var10);
                        var23 = GameEngine.fixedToInt(var11);
                        var24 = 0;
                        var25 = 0;
                        var26 = -GameEngine.fixedToInt(var10);
                        var27 = GameEngine.fixedToInt(var11);
                        boolean var42 = false;
                        boolean var43 = false;
                        var10 = -(var22 < var26 ? var22 : var26);
                        var11 = var23 > var27 ? var23 : var27;
                        var33 = 0;
                        var28 = -var7;
                        var29 = var9;
                        var30 = var7 + var8;
                        var31 = var9;
                    }

                    if (segmentDistance2 >= 0 && segmentDistance2 - var33 < 0 && segmentDistance - var33 < 0) {
                        if (this.isLateralOverlap(racer2, var10, var11)) {
                            if (!var1) {
                                if (this.previousLateralPosition < racer2.previousLateralPosition) {
                                    int var44 = lateralPosition3 - lateralPosition2 + var22;
                                    int var45 = -segmentDistance + var20;
                                    int var46 = lateralPosition3 - lateralPosition2 + var26;
                                    int var47 = -segmentDistance + var24;
                                    int var48 = lateralPosition3 - lateralPosition2 + var23;
                                    int var49 = -segmentDistance + var21;
                                    if (GameEngine.intersectLineWithRect(var44, var45, var46, var47, var28, var29, var30, var31) == 0
                                        && GameEngine.intersectLineWithRect(var44, var45, var48, var49, var28, var29, var30, var31) == 0) {
                                        return false;
                                    }

                                    int var50 = (lateralPosition3 + lateralPosition2) / 2;
                                    this.lateralPosition = var50 - var8;
                                    racer2.lateralPosition = var50 + var10;
                                    if (racer2.entityKind == 0 && this.entityKind == 1) {
                                        boolean var51 = false;
                                        if (!var2) {
                                            racer2.applyHit(COLLISION_HIT_FLAGS[2][0], var19, this);
                                        }

                                        this.applyHit(COLLISION_HIT_FLAGS[2][1], var19, racer2);
                                    } else {
                                        boolean var52 = false;
                                        racer2.applyHit(COLLISION_HIT_FLAGS[2][1], var19, this);
                                        this.applyHit(COLLISION_HIT_FLAGS[2][1], var19, racer2);
                                    }
                                } else {
                                    int var53 = lateralPosition3 - lateralPosition2 + var23;
                                    int var54 = -segmentDistance + var21;
                                    int var55 = lateralPosition3 - lateralPosition2 + var27;
                                    int var56 = -segmentDistance + var25;
                                    int var57 = lateralPosition3 - lateralPosition2 + var22;
                                    int var58 = -segmentDistance + var20;
                                    if (GameEngine.intersectLineWithRect(var53, var54, var55, var56, var28, var29, var30, var31) == 0
                                        && GameEngine.intersectLineWithRect(var53, var54, var57, var58, var28, var29, var30, var31) == 0) {
                                        return false;
                                    }

                                    int var59 = (lateralPosition3 + this.lateralPosition) / 2;
                                    this.lateralPosition = var59 + var7;
                                    racer2.lateralPosition = var59 - var11;
                                    if (racer2.entityKind == 0 && this.entityKind == 1) {
                                        boolean var60 = false;
                                        if (!var2) {
                                            racer2.applyHit(COLLISION_HIT_FLAGS[0][0], var19, this);
                                        }

                                        this.applyHit(COLLISION_HIT_FLAGS[0][1], var19, racer2);
                                    } else {
                                        boolean var61 = false;
                                        racer2.applyHit(COLLISION_HIT_FLAGS[0][1], var19, this);
                                        this.applyHit(COLLISION_HIT_FLAGS[0][1], var19, racer2);
                                    }
                                }
                            }

                            return true;
                        }
                    } else if (segmentDistance2 >= 0 && segmentDistance - var33 < 0 && this.isLateralOverlap(racer2, var10, var11)) {
                        if (!var1) {
                            int var62 = lateralPosition3 - lateralPosition2 + var23;
                            int var63 = -segmentDistance + var21;
                            int var64 = lateralPosition3 - lateralPosition2 + var27;
                            int var65 = -segmentDistance + var25;
                            int var66 = lateralPosition3 - lateralPosition2 + var22;
                            int var67 = -segmentDistance + var20;
                            int var68 = lateralPosition3 - lateralPosition2 + var26;
                            int var69 = -segmentDistance + var24;
                            if (GameEngine.intersectLineWithRect(var62, var63, var64, var65, var28, var29, var30, var31) == 0
                                && GameEngine.intersectLineWithRect(var62, var63, var66, var67, var28, var29, var30, var31) == 0
                                && GameEngine.intersectLineWithRect(var66, var67, var68, var69, var28, var29, var30, var31) == 0) {
                                return false;
                            }

                            racer2.applyHit(1, var19, this);
                            this.applyHit(8, var19, racer2);
                        }

                        return true;
                    }

                    if (segmentDistance2 <= 0 && segmentDistance2 > -var9 && segmentDistance > -var9) {
                        if (this.isLateralOverlap(racer2, var10, var11)) {
                            if (!var1) {
                                if (this.previousLateralPosition < racer2.previousLateralPosition) {
                                    int var70 = lateralPosition3 - lateralPosition2 + var26;
                                    int var71 = -segmentDistance + var24;
                                    int var72 = lateralPosition3 - lateralPosition2 + var22;
                                    int var73 = -segmentDistance + var20;
                                    int var74 = lateralPosition3 - lateralPosition2 + var27;
                                    int var75 = -segmentDistance + var25;
                                    if (GameEngine.intersectLineWithRect(var70, var71, var72, var73, var28, var29, var30, var31) == 0
                                        && GameEngine.intersectLineWithRect(var70, var71, var74, var75, var28, var29, var30, var31) == 0) {
                                        return false;
                                    }

                                    int var76 = (lateralPosition3 + this.lateralPosition) / 2;
                                    this.lateralPosition = var76 - var8;
                                    racer2.lateralPosition = var76 + var10;
                                    if (racer2.entityKind == 0 && this.entityKind == 1) {
                                        boolean var77 = false;
                                        if (!var2) {
                                            racer2.applyHit(COLLISION_HIT_FLAGS[2][0], var19, this);
                                        }

                                        this.applyHit(COLLISION_HIT_FLAGS[2][1], var19, racer2);
                                    } else {
                                        boolean var78 = false;
                                        racer2.applyHit(COLLISION_HIT_FLAGS[2][1], var19, this);
                                        this.applyHit(COLLISION_HIT_FLAGS[2][1], var19, racer2);
                                    }
                                } else {
                                    int var79 = lateralPosition3 - lateralPosition2 + var27;
                                    int var80 = -segmentDistance + var25;
                                    int var81 = lateralPosition3 - lateralPosition2 + var23;
                                    int var82 = -segmentDistance + var21;
                                    int var83 = lateralPosition3 - lateralPosition2 + var26;
                                    int var84 = -segmentDistance + var24;
                                    if (GameEngine.intersectLineWithRect(var79, var80, var81, var82, var28, var29, var30, var31) == 0
                                        && GameEngine.intersectLineWithRect(var79, var80, var83, var84, var28, var29, var30, var31) == 0) {
                                        return false;
                                    }

                                    int var85 = (lateralPosition3 + this.lateralPosition) / 2;
                                    this.lateralPosition = var85 + var7;
                                    racer2.lateralPosition = var85 - var11;
                                    if (racer2.entityKind == 0 && this.entityKind == 1) {
                                        boolean var86 = false;
                                        if (!var2) {
                                            racer2.applyHit(COLLISION_HIT_FLAGS[0][0], var19, this);
                                        }

                                        this.applyHit(COLLISION_HIT_FLAGS[0][1], var19, racer2);
                                    } else {
                                        boolean var87 = false;
                                        racer2.applyHit(COLLISION_HIT_FLAGS[0][0], var19, this);
                                        this.applyHit(COLLISION_HIT_FLAGS[0][1], var19, racer2);
                                    }
                                }
                            }

                            return true;
                        }
                    } else if (segmentDistance2 <= 0 && segmentDistance > -var9 && this.isLateralOverlap(racer2, var10, var11)) {
                        if (!var1) {
                            int var88 = lateralPosition3 - lateralPosition2 + var27;
                            int var89 = -segmentDistance + var25;
                            int var90 = lateralPosition3 - lateralPosition2 + var23;
                            int var91 = -segmentDistance + var21;
                            int var92 = lateralPosition3 - lateralPosition2 + var26;
                            int var93 = -segmentDistance + var24;
                            int var94 = lateralPosition3 - lateralPosition2 + var22;
                            int var95 = -segmentDistance + var20;
                            if (GameEngine.intersectLineWithRect(var88, var89, var90, var91, var28, var29, var30, var31) == 0
                                && GameEngine.intersectLineWithRect(var88, var89, var92, var93, var28, var29, var30, var31) == 0
                                && GameEngine.intersectLineWithRect(var92, var93, var94, var95, var28, var29, var30, var31) == 0) {
                                return false;
                            }

                            racer2.applyHit(8, var19, this);
                            this.applyHit(1, var19, racer2);
                        }

                        return true;
                    }

                    return false;
                } else {
                    return this.isLateralOverlapWide(racer2, var10, var11, var1);
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    final void applyTrackBoundsAndTriggers(boolean var0) {
        if (!RacingGame.isRaceFinished && !this.isRespawning && (RacingGame.selectedEventCategory != 6 || this.entityKind == 0)) {
            int var1 = 5 + steerLean;
            int var2 = 5 - steerLean;
            int length = this.hitboxWidths.length;
            int var4;
            if (var1 < 0) {
                var4 = this.hitboxWidths[length - 1];
            } else if (var1 > length - 1) {
                var4 = this.hitboxWidths[length - 1];
            } else {
                var4 = this.hitboxWidths[5 + steerLean];
            }

            int var5;
            if (var2 < 0) {
                var5 = this.hitboxWidths[length - 1];
            } else if (var2 > length - 1) {
                var5 = this.hitboxWidths[length - 1];
            } else {
                var5 = this.hitboxWidths[5 - steerLean];
            }

            int var6 = this.lateralPosition - var4;
            int var7 = this.lateralPosition + var5;
            int var8 = RacingGame.segmentRoadFlags[this.segmentIndex] & 1;
            int var9 = RacingGame.segmentRoadFlags[this.segmentIndex] >> 1 & 1;
            int var10 = -RacingGame.roadHalfWidth + var8 * RacingGame.laneWidth - RacingGame.shoulderWidth;
            int var11 = RacingGame.roadHalfWidth - var9 * RacingGame.laneWidth + RacingGame.shoulderWidth;
            if (this.lateralPosition < var10 + var4) {
                this.lateralPosition = var10 + var4;
                if (this.entityKind == 0 && (var0 || this.driftDirection != 0)) {
                    this.isDriftEndRequested = true;
                }
            }

            if (this.lateralPosition > var11 - var5) {
                this.lateralPosition = var11 - var5;
                if (this.entityKind == 0 && (var0 || this.driftDirection != 0)) {
                    this.isDriftEndRequested = true;
                }
            }

            if (!var0) {
                boolean var12 = this.jumpType != 0;

                for (int var13 = 0; var13 < RacingGame.objectSlotsPerSegment; var13++) {
                    short var14;
                    int var15 = (var14 = RacingGame.segmentObjects[this.segmentIndex * RacingGame.objectSlotsPerSegment + var13]) & 15;
                    int var16;
                    if ((var16 = var14 & '\uf000') == 16384) {
                        this.hitBoostPad(var6, var7, var15);
                    } else if (var16 == 40960) {
                        this.hitHazard(var6, var7, var15);
                    } else if (var16 == 20480) {
                        this.triggerMarkerJump(var6, var7, var15);
                    } else if (var16 == 28672) {
                        this.hitJumpRamp(var6, var7, var15);
                    } else if (var16 == 4096) {
                        if (RacingGame.getSceneryCollisionRange(var14, this.segmentIndex)) {
                            int sceneryRangeMin = RacingGame.sceneryRangeMin;
                            int sceneryRangeMax = RacingGame.sceneryRangeMax;
                            int var19 = sceneryRangeMin;
                            int var20 = sceneryRangeMax;
                            sceneryRangeMin = Math.min(var19, var20);
                            int var21 = (sceneryRangeMax = Math.max(var19, var20)) - var6;
                            int var22 = var7 - sceneryRangeMin;
                            if ((var14 & 255) > 2) {
                                if (sceneryRangeMax < 0 && var21 > 0) {
                                    this.lateralPosition = sceneryRangeMax + var4;
                                    this.previousLateralPosition = this.lateralPosition;
                                    label215:
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            int headingAngle2 = this.headingAngle;
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
                                                break label215;
                                            }
                                        }

                                        this.applyHit(64, this.speed, null);
                                    }

                                    if (this.entityKind == 2 && this.heldItem == 0) {
                                        this.setHeading(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                } else if (sceneryRangeMin > 0 && var22 > 0) {
                                    this.lateralPosition = sceneryRangeMin - var5;
                                    this.previousLateralPosition = this.lateralPosition;
                                    label222:
                                    if (this.entityKind == 0) {
                                        if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                            int headingAngle3 = this.headingAngle;
                                            if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                                this.applyHit(16, this.speed, null);
                                                break label222;
                                            }
                                        }

                                        this.applyHit(128, this.speed, null);
                                    }

                                    if (this.entityKind == 2 && this.heldItem == 0) {
                                        this.setHeading(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                                    }
                                }
                            }
                        } else if ((var14 & 255) == RacingGame.movingHazardObjectType) {
                            boolean var25 = RacingGame.segmentHazardHit[this.segmentIndex] != 1 && RacingGame.selectedEventCategory == 0;
                            int var26;
                            int var27 = (var26 = ((var14 & 2048) != 0 ? RacingGame.movingHazardLateralB : RacingGame.movingHazardLateralA) - 128) + 256;
                            boolean var28 = RacingGame.hazardAnimationId == 3;
                            if (var25 && (!var12 || var28) && rangesOverlap(var6, var7, var26, var27)) {
                                if (this.powerState != 1 && this.powerState != 4 && this.powerState != 32) {
                                    if (this.entityKind == 0 && RacingGame.hazardAnimationId == 3) {
                                        isCrashEffectActive = true;
                                        RacingGame.playSoundWithPriority(1, 11, false, 0);
                                        RacingGame.hazardEffectAnimators[0].restart();
                                        RacingGame.hazardEffectAnimators[1].restart();
                                        RacingGame.hazardEffectAnimators[2].restart();
                                        RacingGame.hazardEffectAnimators[3].restart();
                                        RacingGame.hazardEffectAnimators[4].restart();
                                        if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80)) {
                                            this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                                        }
                                    } else if (RacingGame.hazardAnimationId != 13 || RacingGame.movingHazardAnimator.elapsedTime >= 2600) {
                                        this.applyHit(16384, this.speed, null);
                                    }

                                    if (RacingGame.hazardAnimationId != 13) {
                                        RacingGame.segmentHazardHit[this.segmentIndex] = 1;
                                    }
                                } else if (this.entityKind == 0 && RacingGame.hazardAnimationId == 3) {
                                    isCrashEffectActive = true;
                                    RacingGame.playSoundWithPriority(1, 11, false, 0);
                                    RacingGame.hazardEffectAnimators[0].restart();
                                    RacingGame.hazardEffectAnimators[1].restart();
                                    RacingGame.hazardEffectAnimators[2].restart();
                                    RacingGame.hazardEffectAnimators[3].restart();
                                    RacingGame.hazardEffectAnimators[4].restart();
                                    RacingGame.segmentHazardHit[this.segmentIndex] = 1;
                                }
                            }
                        }
                    } else if ((var14 & '\uf000') == 8192
                        && RacingGame.isEventObjectForCurrentVariant(var14)
                        && RacingGame.getEventObjectLap(var14) == RacingGame.playerRacer.lap) {
                        int var29 = var14 & 255;
                        int var30;
                        if (RacingGame.getSceneryCollisionRange(
                            var30 = RacingGame.eventExtraInts[RacingGame.getRaceTrackIndex(RacingGame.currentRaceIndex)][RacingGame.getRaceVariantIndex(
                                RacingGame.currentRaceIndex
                            )][var29],
                            this.segmentIndex
                        )) {
                            int sceneryRangeMin2 = RacingGame.sceneryRangeMin;
                            int sceneryRangeMax2 = RacingGame.sceneryRangeMax;
                            int var33 = RacingGame.sceneryRangeMax - var6;
                            int var34 = var7 - sceneryRangeMin2;
                            if (sceneryRangeMax2 < 0 && var33 > 0) {
                                this.lateralPosition = sceneryRangeMax2 + var4;
                                this.previousLateralPosition = this.lateralPosition;
                                if (this.entityKind == 0) {
                                    if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                        int headingAngle4 = this.headingAngle;
                                        if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                            this.applyHit(16, this.speed, null);
                                            continue;
                                        }
                                    }

                                    this.applyHit(64, this.speed, null);
                                }
                            } else if (sceneryRangeMin2 > 0 && var34 > 0) {
                                this.lateralPosition = sceneryRangeMin2 - var5;
                                this.previousLateralPosition = this.lateralPosition;
                                if (this.entityKind == 0) {
                                    if (this.speed > RacerTuning.HARD_CRASH_MIN_SPEED) {
                                        int headingAngle5 = this.headingAngle;
                                        if (Math.abs(this.headingAngle) > RacerTuning.HARD_CRASH_MIN_ANGLE) {
                                            this.applyHit(16, this.speed, null);
                                            continue;
                                        }
                                    }

                                    this.applyHit(128, this.speed, null);
                                }
                            }
                        } else if ((var30 & 0xFF000000) == -16777216) {
                            int var37 = var30 & 0xFF;
                            int var38 = (var30 & 983040) >> 16;
                            int var39 = (var30 & 15728640) >> 20;
                            switch (var37) {
                                case 1:
                                    this.collectItemBox(var6, var7, var38, var39);
                                    break;
                                case 2:
                                case 10:
                                    if (var37 == 10
                                        ? RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 8
                                        : RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 7) {
                                        this.collectRing(var6, var7, var38, var37 == 10);
                                    }
                                    break;
                                case 3:
                                    this.hitBoostPad(var6, var7, var38);
                                case 4:
                                case 5:
                                case 6:
                                case 9:
                                default:
                                    break;
                                case 7:
                                    if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep >= 8) {
                                        this.triggerMarkerJump(var6, var7, var38);
                                    }
                                    break;
                                case 8:
                                    this.hitJumpRamp(var6, var7, var38);
                                    break;
                                case 11:
                                    this.hitHazard(var6, var7, var38);
                            }
                        }
                    }
                }

                if (RacingGame.dynamicRoadObjects != null) {
                    byte var40 = -1;

                    label204:
                    for (byte var41 = 0; var41 < RacingGame.dynamicRoadObjects.length; var41 = (byte)(var41 + 4)) {
                        int var42 = RacingGame.dynamicRoadObjects[var41] & 65535;
                        int var43 = RacingGame.dynamicRoadObjects[var41] >> 24 & 0xFF;
                        if (this.segmentIndex == var42 && this.segmentProgress > 400) {
                            short var44 = 256;
                            switch (var43) {
                                case 2:
                                case 3:
                                    var44 = 2048;
                                default:
                                    int var45;
                                    int var46 = (var45 = -(var44 >> 1) + RacingGame.dynamicRoadObjects[var41 + 1]) + var44;
                                    if (rangesOverlap(var6, var7, var45, var46)) {
                                        if (var43 == 1) {
                                            if (this.characterType == 5) {
                                                break label204;
                                            }

                                            RacingGame.addDynamicRoadObject(
                                                2, var42, RacingGame.dynamicRoadObjects[var41 + 1], RacingGame.dynamicRoadObjects[var41 + 2], 0
                                            );
                                            var40 = var41;
                                        }

                                        if (this.powerState == 1 || this.powerState == 4 || this.powerState == 32) {
                                            break label204;
                                        }

                                        this.applyHit(16384, 0, null);
                                        if ((var43 == 2 || var43 == 3) && !this.isInJump) {
                                            this.isInJump = true;
                                            this.heightAboveGround = 0;
                                            this.jumpType = 6;
                                        }
                                        break label204;
                                    }
                                case 4:
                                case 5:
                            }
                        }
                    }

                    if (var40 != -1) {
                        RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var40, 4);
                    }
                }
            }
        }
    }

    private void collectRing(int var0, int var1, int var2, boolean var3) {
        if (this.entityKind != 2) {
            int var4 = -1536 + (var2 << 9);
            boolean var5 = (RacingGame.ringCollectedMask[this.segmentIndex] & 1 << var2) == 0;
            short var6 = 128;
            if (var3) {
                var6 = 250;
                if (this.jumpType != 7 && this.jumpType != 3 && this.jumpType != 2) {
                    return;
                }
            }

            if (var5 && rangesOverlap(var0, var1, var4 - var6, var4 + var6)) {
                if (this.entityKind == 0) {
                    isRingEffectActive = true;
                    RacingGame.playSoundWithPriority(1, 20, false, var3 ? 0 : 15);
                }

                if (var3) {
                    this.ringCount += 10;
                    if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 8) {
                        RacingGame.isFireHeldAtStart = RacingGame.TUTORIAL_STEP_DONE_TIME;
                    }
                } else {
                    this.ringCount++;
                }

                if (this.ringCount > 10 && RacingGame.selectedEventCategory != 2) {
                    this.ringCount = 10;
                }

                if (this.ringCount > RacingGame.ringLimit && RacingGame.selectedEventCategory == 2) {
                    this.ringCount = RacingGame.ringLimit;
                }

                RacingGame.ringCollectedMask[this.segmentIndex] = (byte)(RacingGame.ringCollectedMask[this.segmentIndex] | 1 << var2 & 0xFF);
            }
        }
    }

    private void loseRings() {
        if (RacingGame.selectedEventCategory != 6 && this.ringLossEffect != null) {
            if (this.ringLossEffect.isStopped && this.ringCount > 0) {
                this.ringLossEffect.start(29, 2, 3000, 1);
            }

            this.ringCount = 0;
        }
    }

    private void collectItemBox(int var0, int var1, int var2, int var3) {
        if (this.entityKind != 2 && (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep == 4)) {
            int var4 = -1536 + (var2 << 9);
            boolean var5 = (RacingGame.itemBoxCollectedMask[this.segmentIndex] & 1 << var2) == 0;
            this.aiTargetLateral = -1;
            RacingGame.itemBoxLaneTargets[var2] = -9999;
            if (var5 && rangesOverlap(var0, var1, var4 - 128, var4 + 128)) {
                if (this.entityKind == 0) {
                    isItemBoxEffectActive = true;
                    RacingGame.playSoundWithPriority(1, 14, false, 7);
                }

                if (this.heldItem == -1 && this.trailingItemKind == -1) {
                    this.itemRouletteTimer = 8192;
                    if (var3 >= 0 && var3 < 9) {
                        this.forcedNextItem = var3;
                    } else {
                        this.forcedNextItem = -1;
                    }
                }

                if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 4) {
                    this.itemRouletteTimer = 8192;
                    this.forcedNextItem = 3;
                    RaceEntity racer;
                    (racer = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0]).isActive = true;
                    racer.segmentIndex = (RacingGame.playerRacer.segmentIndex + 5) % RacingGame.segmentCount;
                    RacingGame.racers[0] = racer;
                    RacingGame.racers[1] = RacingGame.playerRacer;
                }

                RacingGame.itemBoxCollectedMask[this.segmentIndex] = (byte)(RacingGame.itemBoxCollectedMask[this.segmentIndex] | 1 << var2 & 0xFF);
            }
        }
    }

    private void hitJumpRamp(int var0, int var1, int var2) {
        if (this.entityKind == 0 && this.speed < RacingGame.MIN_PLAYER_SPEED) {
            this.speed = this.targetSpeed = RacingGame.MIN_PLAYER_SPEED << 1;
        }

        if (this.entityKind != 0 || this.heightAboveGround <= 512) {
            int var3 = -1536 + (var2 << 9);
            if (rangesOverlap(var0, var1, var3 - 820, var3 + 820)) {
                this.jumpType = 3;
                int topSpeed = this.getTopSpeed() * 8 / 10;
                this.verticalVelocity = 1024 << DeviceConfig.fixedPointShift;
                if (this.entityKind == 0) {
                    this.verticalVelocity = (this.boostTimer <= 0 && this.speed < topSpeed ? 512 : 1024) << DeviceConfig.fixedPointShift;
                }

                if (this.entityKind == 0 && this.boostTimer <= 0 && this.heightAboveGround <= 0 && this.speed < topSpeed) {
                    this.speed >>= 4;
                    this.verticalVelocity = this.speed;
                }

                if (this.boostTimer > 0 || this.speed >= topSpeed) {
                    this.speed = Math.min(RacingGame.kmhToFixedMetersPerSecond(150), this.speed);
                }

                brakeHeldTime = 0;
                this.throttleMode = 2;
                this.isWallCrashed = false;
            }
        }
    }

    private void triggerMarkerJump(int var0, int var1, int var2) {
        if (this.powerState != 32) {
            boolean var3 = this.jumpType != 0;
            int var4 = -1536 + (var2 << 9);
            if (!var3 && rangesOverlap(var0, var1, var4 - 160, var4 + 160) && this.jumpType == 0) {
                this.jumpType = 7;
            }
        }
    }

    private void hitBoostPad(int var0, int var1, int var2) {
        if (this.powerState != 32 && RacingGame.selectedEventCategory != 6) {
            boolean var3 = this.jumpType != 0;
            int var4;
            int var5 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
            if (!var3 && rangesOverlap(var0, var1, var5 - var4, var5 + var4)) {
                this.boostTimer = 4096;
                if (this.entityKind == 0) {
                    this.speed = Math.max(RacingGame.kmhToFixedMetersPerSecond(135), this.speed);
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                    RacingGame.playSoundWithPriority(1, 13, false, 0);
                    playScreenEffect(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                }
            }
        }
    }

    private void hitHazard(int var0, int var1, int var2) {
        if (this.powerState != 1 && this.powerState != 32 && RacingGame.selectedEventCategory != 6) {
            boolean var3 = this.jumpType != 0;
            int var4;
            int var5 = (var4 = RacingGame.laneWidth >> 1) + var2 * RacingGame.laneWidth - RacingGame.roadHalfWidth;
            if (!var3 && rangesOverlap(var0, var1, var5 - var4, var5 + var4) && this.hitState != 16384) {
                this.applyHit(16384, this.speed, null);
            }
        }
    }

    final void applyHit(int var0, int var1, RaceEntity racer) {
        if (!this.isWallCrashed) {
            this.isInHitState = true;
            this.isWallCrashed = false;
            boolean var3 = false;
            boolean var4 = false;
            if ((var0 & 32) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.startScreenShake(1000, 1, 0, 4);
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 1) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 2) != 0) {
                if (this.entityKind == 0) {
                    playScreenEffect(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (racer == null || racer.entityKind != 1) {
                    var3 = true;
                } else if (racer.mass > this.mass) {
                    this.lateralPosition += 100;
                } else {
                    racer.lateralPosition -= 100;
                }

                this.lateralBump = 10;
                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 4) != 0) {
                if (this.entityKind == 0) {
                    playScreenEffect(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }

                if (racer == null || racer.entityKind != 1) {
                    var4 = true;
                } else if (racer.mass > this.mass) {
                    this.lateralPosition -= 100;
                } else {
                    racer.lateralPosition += 100;
                }

                this.lateralBump = -10;
                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 8) != 0) {
                if (this.entityKind == 0) {
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                }
            } else if ((var0 & 64) != 0) {
                if (this.entityKind == 0) {
                    playScreenEffect(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var3 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 128) != 0) {
                if (this.entityKind == 0) {
                    playScreenEffect(1, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 8);
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 1, 0, 2);
                    var4 = true;
                }

                if (this.speed > RacingGame.kmhToFixedMetersPerSecond(50)) {
                    this.speed = this.speed - this.speed / 25;
                }

                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
            } else if ((var0 & 256) != 0) {
                this.hitState = 256;
                this.hitStateTimer = RacerTuning.STUN_TIME;
            } else if ((var0 & 512) != 0) {
                this.hitState = 512;
                this.hitStateTimer = RacerTuning.STUN_TIME >> 3;
            } else if ((var0 & 1024) != 0) {
                this.hitState = 1024;
                this.hitStateTimer = RacerTuning.STUN_TIME >> 3;
            } else if ((var0 & 16384) == 0) {
                if ((var0 & 2048) != 0) {
                    this.hitState = 2048;
                    this.hitStateTimer = RacerTuning.BOOST_HIT_STATE_TIME;
                } else if ((var0 & 4096) != 0) {
                    this.hitState = 4096;
                    this.hitStateTimer = RacerTuning.BOOST_HIT_STATE_TIME;
                }
            } else {
                this.loseRings();
                this.hitState = 16384;
                this.hitStateTimer = RacerTuning.HIT_RECOVERY_TIME;
                hitAnimFrame = 0;
                if (var1 == 0 && this != RacingGame.playerRacer) {
                    this.speed = this.targetSpeed = RacingGame.kmhToFixedMetersPerSecond(0);
                } else if (this.speed > RacingGame.kmhToFixedMetersPerSecond(80) && this.speed > var1 >> 1) {
                    this.speed = this.targetSpeed = Math.max(RacingGame.kmhToFixedMetersPerSecond(40), this.speed >> 1);
                }

                this.consumeTrailingItem(false);
            }

            if ((var0 & 16) != 0) {
                this.crashedOnLeftSide = this.lateralPosition < 0;
                this.isWallCrashed = true;
                this.hitStateTimer = RacerTuning.WALL_CRASH_TIME;
                this.throttleMode = 1;
                if (this.entityKind == 0) {
                    RacingGame.startScreenShake(RacingGame.milliToFixed(1000), 0, 2, 4);
                    crashSpinAnim.restart();
                    crashSmokeAnim.restart();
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
                    RacingGame.playSoundWithPriority(1, 11, false, 0);
                }
            }
        }
    }

    final void updateTimers(int var0) {
        if (this.isWallCrashed) {
            if (this.hitStateTimer > var0) {
                this.hitStateTimer -= var0;
            } else {
                this.hitStateTimer = 0;
            }

            if (this.entityKind == 0) {
                int speed2 = this.speed;
                int var2;
                int var3 = Math.max(var2 = var0 << 1, 0);
                int var4 = GameEngine.FIXED_ONE;
                this.speed = speed2 + (Math.min(var3, var4) * (-this.speed / 10) >> DeviceConfig.fixedPointShift);
                this.headingAngle = this.headingAngle - (this.headingAngle >> 1);
                if (this.hitStateTimer == 0) {
                    this.stopAfterCrash();
                }

                crashSpinAnim.update(var0);
                crashSmokeAnim.update(var0);
                RacingGame.startBoostCharge = 0;
            }
        } else if (this.hitStateTimer > 0) {
            this.hitStateTimer -= var0;
            if (this.hitStateTimer <= 0) {
                this.hitState = 0;
                this.isInHitState = false;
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
                RaceEffects.sharedAnimatorB.update(var0);
                if (RaceEffects.sharedAnimatorB.isStopped) {
                    RaceEffects.sharedAnimatorB.restart();
                }
            }

            if (RaceEffects.sharedAlphaAnimatorB != null) {
                RaceEffects.sharedAlphaAnimatorB.update(var0);
                if (RaceEffects.sharedAlphaAnimatorB.isStopped) {
                    RaceEffects.sharedAlphaAnimatorB.restart();
                }
            }
        }

        if (RacingGame.movingHazardAnimator != null && this.entityKind == 0) {
            if (RacingGame.getRaceTrackIndex(RacingGame.currentRaceIndex) == 5 && RacingGame.raceFrameCount % 10 < 8) {
                return;
            }

            if (RacingGame.gameState == 42) {
                RacingGame.movingHazardAnimator.update(var0);
            }
        }
    }

    private void stopAfterCrash() {
        this.speed = 0;
        this.targetSpeed = 0;
        this.headingAngle = 0;
        this.isInHitState = false;
        this.isWallCrashed = false;
        this.hitStateTimer = 0;
        this.hitState = 0;
        clearScreenEffect();
    }

    private void updateAvoidance(int var0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 15 * var0 / 100;
        this.avoidDirection = -1;
        int var5;
        if ((var5 = this.findAvoidDirection()) != -1) {
            this.aiTargetLateral = -1;
            this.avoidDirection = var5;
            this.avoidUntilSegment = this.segmentIndex;
            var4 = 25 * var0 / 100;
            if (this.avoidDirection == 0) {
                int var6 = RacingGame.laneWidth / 10;
                if (this.maybeIsOnSecondBranch == RacingGame.playerRacer.maybeIsOnSecondBranch) {
                    this.lateralPosition -= var4;
                } else {
                    this.lateralPosition += var4;
                }

                if (this.lateralPosition < this.getRoadLeftLimit() + var6) {
                    this.lateralPosition = this.getRoadLeftLimit() + var6;
                } else if (this.lateralPosition > this.getRoadRightLimit() - var6) {
                    this.lateralPosition = this.getRoadRightLimit() - var6;
                }
            } else if (this.avoidDirection == 1) {
                int var7 = RacingGame.laneWidth / 10;
                if (this.maybeIsOnSecondBranch == RacingGame.playerRacer.maybeIsOnSecondBranch) {
                    this.lateralPosition += var4;
                } else {
                    this.lateralPosition -= var4;
                }

                if (this.lateralPosition < this.getRoadLeftLimit() + var7) {
                    this.lateralPosition = this.getRoadLeftLimit() + var7;
                } else if (this.lateralPosition > this.getRoadRightLimit() - var7) {
                    this.lateralPosition = this.getRoadRightLimit() - var7;
                }
            }

            if (this.maybeIsBlockedByPlayer) {
                this.speed = this.speed - RacingGame.kmhToFixedMetersPerSecond(50);
            }
        } else {
            if (this.avoidTarget != null) {
                if (this.segmentIndex > this.avoidTarget.segmentIndex
                    || this.segmentIndex == this.avoidTarget.segmentIndex && this.segmentProgress > this.avoidTarget.segmentProgress + 100) {
                    this.avoidTarget = null;
                } else {
                    this.avoidDirection = 3;
                    this.avoidUntilSegment = -1;
                }
            }

            var1 = getScriptedAvoidDirection();
            boolean var8 = false;
            if (this.segmentIndex < this.avoidUntilSegment && var1 == -1) {
                this.avoidDirection = getScriptedAvoidDirection();
                if (this.avoidUntilSegment == this.segmentIndex + 1) {
                    var4 = 20;
                }

                if (this.avoidDirection == -1) {
                    this.avoidDirection = 3;
                }
            } else if (this.segmentIndex > this.avoidUntilSegment || this.segmentIndex == 0) {
                var2 = getScriptedAvoidDirection();
                var3 = getScriptedAvoidDirection();
                if (var1 != -1) {
                    this.avoidDirection = var1;
                    this.avoidUntilSegment = this.segmentIndex;
                    var4 = 25;
                } else if (var2 != -1) {
                    this.avoidDirection = var2;
                    this.avoidUntilSegment = this.segmentIndex + 1;
                    var4 = 20;
                } else if (var3 != -1) {
                    this.avoidDirection = var3;
                    this.avoidUntilSegment = this.segmentIndex + 2;
                    var4 = 15;
                } else {
                    this.avoidDirection = -1;
                }
            }

            if (this.avoidDirection == 0) {
                int var9 = RacingGame.laneWidth / 10;
                if (this.maybeIsOnSecondBranch == RacingGame.playerRacer.maybeIsOnSecondBranch) {
                    this.lateralPosition -= var4;
                } else {
                    this.lateralPosition += var4;
                }

                if (this.lateralPosition < this.getRoadLeftLimit() + var9) {
                    this.lateralPosition = this.getRoadLeftLimit() + var9;
                } else if (this.lateralPosition > this.getRoadRightLimit() - var9) {
                    this.lateralPosition = this.getRoadRightLimit() - var9;
                }
            } else if (this.avoidDirection == 1) {
                int var10 = RacingGame.laneWidth / 10;
                if (this.maybeIsOnSecondBranch == RacingGame.playerRacer.maybeIsOnSecondBranch) {
                    this.lateralPosition += var4;
                } else {
                    this.lateralPosition -= var4;
                }

                if (this.lateralPosition < this.getRoadLeftLimit() + var10) {
                    this.lateralPosition = this.getRoadLeftLimit() + var10;
                } else if (this.lateralPosition > this.getRoadRightLimit() - var10) {
                    this.lateralPosition = this.getRoadRightLimit() - var10;
                }
            }

            if (this.avoidDirection == -1) {
                this.avoidUntilSegment = -1;
            }
        }
    }

    private static int getScriptedAvoidDirection() {
        return -1;
    }

    private int findAvoidDirection() {
        int var0 = -1;
        int var1 = 5120;
        int var2 = 0;
        int var3;
        int var4;
        RaceEntity racer;
        if ((racer = getRacerAtPosition(this.racePosition - 1)) != null
            && (var4 = this.getPassingSide(racer)) != -1
            && (var3 = Math.abs(this.getTrackDistanceTo(racer))) < 5120
            && var3 > 0) {
            var0 = var4;
            var1 = var3;
            var2 = racer.speed;
            if (this.entityKind == 1 && racer.entityKind == 0) {
                this.maybeIsBlockedByPlayer = true;
            }
        }

        if (var1 < 512 && this.speed > var2 && racer.entityKind != 0) {
            var0 = 2;
        }

        return var0;
    }

    private int getPassingSide(RaceEntity racer) {
        byte var1 = -1;
        if (this.testRacerCollision(racer, true)) {
            if (racer.previousLateralPosition < racer.lateralPosition) {
                var1 = 0;
            } else {
                if (racer.previousLateralPosition <= racer.lateralPosition) {
                    if (this.lateralPosition > racer.lateralPosition) {
                        if (this.maybeIsOnSecondBranch != RacingGame.playerRacer.maybeIsOnSecondBranch) {
                            return 0;
                        }
                    } else if (this.maybeIsOnSecondBranch == RacingGame.playerRacer.maybeIsOnSecondBranch) {
                        return 0;
                    }
                }

                var1 = 1;
            }
        }

        return var1;
    }

    private static boolean rangesOverlap(int var0, int var1, int var2, int var3) {
        boolean var4;
        int var5 = (var4 = var1 - var0 >= var3 - var2) ? var0 : var2;
        int var6 = var4 ? var1 : var3;
        int var7 = !var4 ? var0 : var2;
        int var8 = !var4 ? var1 : var3;
        return var5 < var8 && var6 > var8 || var6 > var7 && var5 < var7 || var6 > var8 && var5 < var7;
    }

    final boolean projectToScreen(int var0) {
        int var1;
        int var2;
        if (this.entityKind == 0
            && (
                !RacingGame.isRaceFinished
                    || RacingGame.getRaceEventType(RacingGame.currentRaceIndex) != 0 && RacingGame.getRaceEventType(RacingGame.currentRaceIndex) != 2
            )
            && (RacingGame.getCameraMode() != 0 || RacingGame.getCameraMode() == 0)
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
            && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
            RacingGame.convertToSegmentFrame(this.lateralPosition, this.segmentProgress, this.segmentIndex, RacingGame.cameraSegment);
            var1 = RacingGame.convertedLateral;
            int convertedProgress = RacingGame.convertedProgress;
            var1 -= RacingGame.cameraLateral;
            int var4;
            int var5 = GameEngine.atan2(var4 = convertedProgress - RacingGame.cameraProgress, var1);
            int var6 = RacingGame.cameraYaw + RacingGame.cameraYawExtra;
            int var7 = var5 - var6;
            int var8;
            if ((var2 = var8 = RacingGame.cameraDistanceBehind + RacingGame.maybeBoostCameraLag) <= 0) {
                return false;
            }

            var1 = GameEngine.fixedToInt(GameEngine.cos(var7 - GameEngine.ANGLE_90) * var8);
        } else {
            if ((var2 = GameEngine.fixedToInt(RacingGame.slotDirZ[var0] * this.segmentProgress) + RacingGame.slotCameraDepth[var0] + 1 >> 1 << 1) <= 0) {
                return false;
            }

            var1 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * this.segmentProgress) + this.lateralPosition + RacingGame.slotCameraX[var0];
        }

        int var9 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * this.segmentProgress) + RacingGame.maybeSlotCameraY[var0];
        var1 = RacingGame.screenCenterX + var1 * RacingGame.maybeCameraPresetParam / var2;
        int var10 = RacingGame.maybeCameraPreset - var9 * RacingGame.maybeCameraPresetParam / var2;
        int var11;
        if (this.heightAboveGround == 0) {
            var11 = var10;
            if (this.spriteId == 44) {
                var9 += hoverLift;
                var11 = RacingGame.maybeCameraPreset - var9 * RacingGame.maybeCameraPresetParam / var2;
            }
        } else {
            var9 += this.heightAboveGround;
            var11 = RacingGame.maybeCameraPreset - var9 * RacingGame.maybeCameraPresetParam / var2;
        }

        int var12;
        label36: {
            int cameraDistanceBehind = RacingGame.cameraDistanceBehind;
            if (var2 > cameraDistanceBehind) {
                var2 -= 40;
                if (var2 < cameraDistanceBehind) {
                    var12 = GameEngine.FIXED_ONE;
                    break label36;
                }
            }

            var12 = (750 << DeviceConfig.fixedPointShift) / var2;
        }

        this.screenX = var1;
        this.screenY = var11;
        this.shadowScreenY = var10;
        this.spriteScale = var12;
        return true;
    }

    final void draw() {
        switch (this.entityKind) {
            case 0:
                if (RacingGame.getCameraMode() != 0 && RacingGame.getCameraMode() != 0) {
                    if (RacingGame.getCameraMode() == 0) {
                        return;
                    }
                } else {
                    this.drawPlayerKart(this.screenX, this.screenY);
                    if (!RacingGame.isRaceFinished && this.trailingItemKind != -1) {
                        this.drawTrailingItems();
                        return;
                    }
                }
                break;
            case 1:
                if (this.racerId == RacingGame.playerRacer.rearAimTargetId && RacingGame.playerRacer.isAimingBackward) {
                    this.screenX = RacingGame.screenCenterX;
                }

                this.drawAiKart(this.screenX, this.screenY, this.spriteScale);
                if (!RacingGame.isRaceFinished && this.trailingItemKind != -1) {
                    this.drawTrailingItemAi();
                    return;
                }
                break;
            case 2:
                if (this.projectileDirection == 0) {
                    this.drawProjectile(this.screenX, this.screenY, this.spriteScale);
                }
        }
    }

    private int applyPowerStateToAcceleration(int var0) {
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
            this.animFrame++;
            if (this.animFrame > 1) {
                this.animFrame = 0;
            }
        }

        if (this.powerState == 1024) {
            this.absorbIncomingProjectiles();
            this.updateShieldBubble();
        }

        this.maybeStunEffect.update(RacingGame.frameDeltaFixed);
        this.ringLossEffect.update(RacingGame.frameDeltaFixed);
        this.maybeAuxEffect.update(RacingGame.frameDeltaFixed);
        if (this.incomingAttackEffect.isStopped) {
            if (this.incomingAttackEffect.isAssigned) {
                this.incomingAttackEffect.release();
                if (this.incomingAttackEffect.animationId == 2 && this.incomingAttackEffect.spriteId == 30) {
                    if (this == RacingGame.playerRacer) {
                        RacingGame.playSoundWithPriority(1, 11, false, 0);
                    }

                    if (this.powerState != 1 && this.powerState != 32) {
                        this.setPowerState(256, 6144 * ItemTables.ITEM_PARAMS[this.characterType][5][1]);
                        this.maybeStunEffect.start(30, 0, 1536, -1);
                    }
                }
            }
        } else {
            this.incomingAttackEffect.update(RacingGame.frameDeltaFixed);
        }

        if (this.itemEffect.isStopped) {
            if (this.itemEffect.isAssigned) {
                this.itemEffect.release();
                if (this.itemEffect.animationId == 1 && this.itemEffect.spriteId == 31) {
                    this.setPowerState(4, 18432 * ItemTables.ITEM_PARAMS[this.characterType][7][1]);
                } else if (this.itemEffect.animationId == 1 && this.itemEffect.spriteId == 30) {
                    for (int var1 = 0; var1 < RacingGame.racers.length; var1++) {
                        if (this != RacingGame.racers[var1]
                            && RacingGame.racers[var1].characterType != 2
                            && (
                                RacingGame.racers[var1] != RacingGame.playerRacer
                                    || RacingGame.racers[var1] == RacingGame.playerRacer && GameEngine.randomRange(1, 10) > 8
                            )) {
                            RacingGame.racers[var1].incomingAttackEffect.start(30, 2, 3000, 1);
                        }
                    }
                }
            }
        } else {
            this.itemEffect.update(RacingGame.frameDeltaFixed);
        }

        if (this.lockOnMarker != null) {
            this.lockOnMarker.update(RacingGame.frameDeltaFixed);
        }

        if (!this.itemUsedEffect.isStopped) {
            this.itemUsedEffect.update(RacingGame.frameDeltaFixed);
        }

        return var0;
    }

    private void drawEffects() {
        if (!RacingGame.isInRaceMenu) {
            if (this.powerState == 256) {
                this.maybeStunEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            }

            if (this.powerState == 1) {
                AlphaSpriteFrameCache.drawFrame(31, this.animFrame, this.spriteScale, this.screenX, this.screenY, 0, false, 0, false);
            }

            if ((this.powerState == 2048 || this.powerState == 4096) && this == RacingGame.playerRacer && this.hitState != 16384) {
                if (this.powerState == 4096) {
                    AlphaSpriteFrameCache.setPaletteCrossFade(1);
                }

                int var0 = 5 + steerLean;
                int var1 = RacingGame.menuSprites[this.spriteId].getFrameModuleOffsetX(var0, 6);
                int var2 = RacingGame.menuSprites[this.spriteId].getFrameModuleOffsetY(var0, 6);
                int var3 = RacingGame.menuSprites[this.spriteId].getFrameModuleOffsetX(var0, 7);
                int var4 = RacingGame.menuSprites[this.spriteId].getFrameModuleOffsetY(var0, 7);
                var1 = GameEngine.fixedToInt(var1 * this.spriteScale);
                var2 = GameEngine.fixedToInt(var2 * this.spriteScale);
                var3 = GameEngine.fixedToInt(var3 * this.spriteScale);
                var4 = GameEngine.fixedToInt(var4 * this.spriteScale);
                boolean var5 = steerLean > 0;
                int steerLean2 = steerLean;
                int var7 = Math.abs(steerLean) / 2;
                AlphaSpriteFrameCache.drawAnimationFrame(
                    53, var7, -1, RacingGame.menuAnimationFrame - 5, this.spriteScale, var3 + this.screenX, var4 + this.screenY, var5 ? 1 : 0, false, false, 0
                );
                AlphaSpriteFrameCache.drawAnimationFrame(
                    53, var7, -1, RacingGame.menuAnimationFrame - 5, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var5 ? 1 : 0, false, false, 0
                );
                AlphaSpriteFrameCache.drawAnimationFrame(
                    53, var7, -1, RacingGame.menuAnimationFrame, this.spriteScale, var3 + this.screenX, var4 + this.screenY, var5 ? 1 : 0, false, false, 0
                );
                AlphaSpriteFrameCache.drawAnimationFrame(
                    53, var7, -1, RacingGame.menuAnimationFrame, this.spriteScale, var1 + this.screenX, var2 + this.screenY, var5 ? 1 : 0, false, false, 0
                );
                if (this.powerState == 4096) {
                    AlphaSpriteFrameCache.setPaletteCrossFade(0);
                }
            }

            if (this.itemEffect.isAssigned) {
                this.itemEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            }

            if (this.incomingAttackEffect.isAssigned) {
                this.incomingAttackEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            }

            if (this.powerState == 1024) {
                this.drawShieldBubble(this.screenX, this.screenY);
            }

            this.ringLossEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            this.maybeAuxEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            if (this.isLockedOnByHoming) {
                int spriteScale2 = this.spriteScale;
                this.lockOnMarker.draw(this.screenX, this.screenY, Math.max(this.spriteScale, 1024), 0);
            }

            if (!this.itemUsedEffect.isStopped) {
                this.itemUsedEffect.draw(this.screenX, this.screenY, this.spriteScale, 0);
            }
        }
    }

    private void initShieldBubble() {
        this.shieldBubbleRadius = 200;
        this.shieldBubbleRingCount = 1;
        this.shieldBubbleCycle = 1;
        this.isShieldFlashing = false;
    }

    private void updateShieldBubble() {
        this.shieldBubbleRadius -= 20;
        if (this.shieldBubbleRingCount < 10) {
            this.shieldBubbleRingCount++;
        }

        if (this.shieldBubbleRadius < 20) {
            if (this.shieldBubbleCycle < 2) {
                this.shieldBubbleRadius = 200;
                this.shieldBubbleRingCount = 1;
                this.shieldBubbleCycle++;
                return;
            }

            this.powerState = 0;
        }
    }

    private void drawShieldBubble(int var0, int var1) {
        int var2 = GameEngine.fixedToInt(this.shieldBubbleRadius * this.spriteScale);
        int var3 = GameEngine.fixedToInt(20 * this.spriteScale);
        int var4 = GameEngine.fixedToInt(20 * this.spriteScale);

        for (int var5 = 0; var5 < this.shieldBubbleRingCount; var5++) {
            if (var2 < var4) {
                return;
            }

            int var6 = 5940453;
            if (this.isShieldFlashing) {
                int var7 = 16777215;
                GameEngine.graphics.setColor(var7);
                GameEngine.drawArc(var0 - (var2 >> 1) + 1, var1 - (var2 >> 1) + 1, var2 - 2, var2 - 2, 0, 360);
            }

            int var8 = var6;
            GameEngine.graphics.setColor(var8);
            GameEngine.drawArc(var0 - (var2 >> 1), var1 - (var2 >> 1), var2, var2, 0, 360);
            if (this.isShieldFlashing) {
                int var9 = 16777215;
                GameEngine.graphics.setColor(var9);
                GameEngine.drawArc(var0 - (var2 >> 1) - 1, var1 - (var2 >> 1) - 1, var2 + 2, var2 + 2, 0, 360);
            }

            var2 -= var3;
        }
    }

    private static boolean drawTimedAnimationFrame(AnimatedSprite sprite, int var1, int var2, int var3, int var4, int var5) {
        boolean var6 = false;
        int animationFrameCount = sprite.getAnimationFrameCount(var1);
        int var8;
        if ((var8 = var4 * animationFrameCount / var5) > animationFrameCount - 1) {
            var8 = animationFrameCount - 1;
            var6 = true;
        }

        int var9 = var3;
        int var10 = var2;
        int var11 = var8;
        int var12 = var1;
        Graphics graphics = GameEngine.graphics;
        sprite.drawAnimationFrame(graphics, var12, var11, var10, var9, 0, 0, 0);
        return var6;
    }

    private void drawRankLabel(int var0, int var1, int var2, int var3) {
        if (!RacingGame.isRaceFinished && this.racePosition <= RacingGame.playerRacer.racePosition) {
            int racePosition2 = this.racePosition;
            int frameWidth = RacingGame.hudSprite61.getFrameWidth(0 + racePosition2);
            int frameHeight = RacingGame.hudSprite61.getFrameHeight(0);
            int frameMetricFirstBank = AlphaSpriteFrameCache.getFrameMetricFirstBank(this.spriteId, var2, 1, var3);
            frameMetricFirstBank = var1 - frameMetricFirstBank - frameHeight;
            int var8 = var0 - (frameWidth >> 1);
            RacingGame.drawSpriteFrameAndMeasure(RacingGame.hudSprite61, 0, racePosition2, var8, frameMetricFirstBank);
        }
    }

    private void drawAiKart(int var0, int var1, int var2) {
        if (this.isWallCrashed && this.powerState != 32) {
            this.drawCrashSpin(var0, var1);
        } else {
            boolean var3 = true;
            int var4 = 0;
            if (RacingGame.segmentCurve[this.segmentIndex] != 0) {
                var3 = false;
                if ((var4 = RacingGame.getCurveRunSum(this.segmentIndex)) < 0) {
                    var4 = -var4;
                }

                if (var4 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                    var3 = true;
                }

                var4 = RacingGame.getCurveRunSum(this.segmentIndex);
            }

            int var5;
            boolean var6;
            label209: {
                boolean var7;
                label238: {
                    if (!var3 && !this.isInJump) {
                        int visibleSlot2 = this.visibleSlot;
                        if (this.visibleSlot < 0) {
                            return;
                        }

                        int var9 = RacingGame.slotHeading[visibleSlot2] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
                        int var10 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        if (Math.abs(var9) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                            if (Math.abs(var10) >= 50 + visibleSlot2 * 10) {
                                var5 = 2;
                                var6 = false;
                                var6 = var4 < 0;
                                break label209;
                            }

                            var5 = 5;
                        } else {
                            var5 = 2;
                            var6 = false;
                            if (var4 < 0) {
                                var7 = true;
                                break label238;
                            }
                        }
                    } else {
                        var5 = 5;
                    }

                    var7 = false;
                }

                var6 = var7;
            }

            this.shadowScreenY = this.shadowScreenY + maybeScreenYOffset;
            if (RacingGame.playerRacer.isSlipstreaming && this.racePosition == RacingGame.playerRacer.racePosition - 1) {
                slipstreamEffect.draw(var0, var1, var2, 0);
            }

            if (this.hitState == 512) {
                this.animFrame++;
                if (this.animFrame > 3) {
                    this.animFrame = 0;
                }
            } else if ((this.hitState == 16384 || this.hitState == 1024 || this.hitState == 2048 || this.hitState == 4096) && this.isInHitState) {
                this.animFrame++;
                if (this.animFrame > 5) {
                    this.animFrame = 0;
                }
            } else if (this.powerState == 32) {
                this.animFrame++;
            } else if (this.powerState != 1) {
                this.animFrame = 0;
            }

            AlphaSpriteFrameCache.setPaletteCrossFade(this.paletteIndex);
            if (this.isFallingOffTrack) {
                if (this.fallFrameCounter == 0) {
                    this.fallFrameCounter = 1;
                }

                var2 /= this.fallFrameCounter;
                var1 += 8;
            }

            if (this.hitState != 16384 && this.hitState != 1024 && this.hitState != 512 && this.hitState != 2048 && this.hitState != 4096) {
                if (this.powerState == 32) {
                    int allStarAnimFrameCount2 = this.allStarAnimFrameCount;
                    byte var12 = 0;
                    if (this.allStarAnimPhase == 0) {
                        var12 = 3;
                        if (this.animFrame >= allStarAnimFrameCount2) {
                            this.allStarAnimPhase++;
                        }
                    }

                    if (this.allStarAnimPhase == 1) {
                        this.animFrame = this.animFrame % this.allStarLoopFrames;
                        var12 = 4;
                        if (this.powerStateTimer < 2457) {
                            this.allStarAnimPhase++;
                        }

                        this.animFrame &= 1;
                    }

                    if (this.allStarAnimPhase == 2) {
                        var12 = 3;
                        if (this.animFrame >= allStarAnimFrameCount2) {
                            this.powerStateTimer = 0;
                            this.powerState = 0;
                            this.allStarAnimPhase = 0;
                        }
                    }

                    var5 = characterSprite.getAnimationFrameFrameId(var12, this.animFrame);
                    if (this.powerState == 4) {
                        AlphaSpriteFrameCache.setPaletteCrossFade(1);
                        AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var5, var2, var0, var1, var6 ? 1 : 0);
                        AlphaSpriteFrameCache.setPaletteCrossFade(0);
                    } else {
                        AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var5, var2, var0, var1, var6 ? 1 : 0);
                    }

                    AlphaSpriteFrameCache.setPaletteCrossFade(0);
                } else if (this.powerState == 4) {
                    AlphaSpriteFrameCache.setPaletteCrossFade(1);
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var5, var2, var0, var1, var6 ? 1 : 0);
                    AlphaSpriteFrameCache.setPaletteCrossFade(0);
                } else {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var5, var2, var0, var1, var6 ? 1 : 0);
                }
            } else {
                byte var13;
                if ((this.animFrame & 1) == 0) {
                    var13 = 2;
                } else {
                    var13 = 5;
                }

                if (this.hitState == 512 || this.hitState == 4096) {
                    AlphaSpriteFrameCache.drawFrame(this.spriteId, var13, var2, var0, var1, var6 ? 1 : 0, false, -1, true);
                } else if (this.powerState == 4) {
                    AlphaSpriteFrameCache.setPaletteCrossFade(1);
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var13, var2, var0, var1, var6 ? 1 : 0);
                    AlphaSpriteFrameCache.setPaletteCrossFade(0);
                } else {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var13, var2, var0, var1, var6 ? 1 : 0);
                }
            }

            if (RacingGame.gameState == 42 && (RacingGame.raceFrameCount & 2) == 0) {
                AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, 11 + var5, var2, var0, var1, var6 ? 1 : 0);
            }

            AlphaSpriteFrameCache.resetDrawState();
            this.drawRankLabel(var0, var1, var5, var2);
        }

        this.drawEffects();
        if (this.isRespawning) {
            AlphaSpriteFrameCache.drawFrameDefault(28, RacingGame.raceFrameCount / 8 % 3, var2, var0, var1 - 10, 0);
        } else if (this.respawnValue > 0) {
            this.respawnValue -= 16;
            AlphaSpriteFrameCache.drawFrameDefault(28, RacingGame.raceFrameCount / 8 % 3, var2, var0, this.respawnValue, 0);
        }
    }

    private void updateRespawn() {
        if (this.isRespawning) {
            if (this.heightAboveGround < 384) {
                this.heightAboveGround += 64;
            } else {
                if (this.heightAboveGround < 400) {
                    this.heightAboveGround += 2;
                } else {
                    this.heightAboveGround -= 2;
                }

                if (this.lateralPosition < 0) {
                    this.lateralPosition = Math.min(this.lateralPosition + 48, 0);
                } else if (this.lateralPosition > 0) {
                    this.lateralPosition = Math.max(this.lateralPosition - 48, 0);
                } else {
                    this.isRespawning = false;
                    this.respawnValue = this.screenY;
                }
            }
        }
    }

    private void drawPlayerKart(int var0, int var1) {
        RacingGame.drawSurfaceParticles();
        if (timedOverlayRemaining > 0) {
            drawTimedAnimationFrame(
                RacingGame.menuSprites[timedOverlaySprite],
                timedOverlayAnim,
                var0 + timedOverlayOffsetX,
                var1,
                RacerTuning.OVERLAY_ANIM_TIME - timedOverlayRemaining,
                RacerTuning.OVERLAY_ANIM_TIME
            );
        }

        if (RacingGame.weatherTimer > 0
            && (RacingGame.weatherTimer / RacingGame.ITEM_FLASH_PERIOD % 2 == 1 || RacingGame.weatherTimer < RacingGame.ITEM_FLASH_LAST_TIME)) {
            GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }

        var1 += maybeScreenYOffset;
        if (this.heightAboveGround == 0 && this.powerState != 32 && (skidMarkTimer > 0 || this.driftDirection != 0) && this.speed > 0) {
            this.drawDustAndSkidEffects(2, 0);
        }

        byte var2 = 0;
        int steerLean2 = steerLean;
        int var4 = 5 + steerLean2;
        if (steerLean == 1 && previousSteerLean == -1 || steerLean == -1 && previousSteerLean == 1) {
            steerLean = 0;
            var4 = 5;
        }

        if (this.powerState == 32) {
            int allStarAnimFrameCount2 = this.allStarAnimFrameCount;
            if (this.allStarAnimPhase == 0) {
                var2 = 3;
                if (hitAnimFrame >= allStarAnimFrameCount2) {
                    this.allStarAnimPhase++;
                    hitAnimFrame = 0;
                }

                var4 = hitAnimFrame;
            }

            if (this.allStarAnimPhase == 1) {
                hitAnimFrame = hitAnimFrame % this.allStarLoopFrames;
                var2 = 4;
                if (this.powerStateTimer < 2457) {
                    this.allStarAnimPhase++;
                    hitAnimFrame = 0;
                }

                if (steerLean > 1) {
                    var4 = 3;
                } else if (steerLean < -1) {
                    var4 = 2;
                } else {
                    var4 = 0;
                }
            }

            if (this.allStarAnimPhase == 2) {
                var2 = 3;
                if (hitAnimFrame >= allStarAnimFrameCount2) {
                    this.powerStateTimer = 0;
                    this.powerState = 0;
                    this.allStarAnimPhase = 0;
                    hitAnimFrame = 0;
                    if (!RacingGame.isRaceFinished) {
                        RacingGame.stopSoundChannel(0);
                        RacingGame.musicRetryCount = 0;
                        RacingGame.playSound(0, RacingGame.raceMusicId, false);
                    }
                }

                var4 = hitAnimFrame;
            }

            var4 = characterSprite.getAnimationFrameFrameId(var2, var4);
        }

        if (this.hitState == 16384 || this.hitState == 1024 || this.hitState == 512 || this.hitState == 2048 || this.hitState == 4096) {
            Object obj = null;
            if (this == RacingGame.playerRacer) {
                obj = playerHitSpinFrames;
            } else {
                obj = aiHitSpinFrames;
            }

            var4 = (int)((int[])obj)[hitAnimFrame];
        }

        this.drawKartSprite(var0, var1, var4, var2);
        if (!RacingGame.isRaceFinished) {
            byte var7 = 0;
            if (this.heightAboveGround == 0) {
                var7 = 1;
            }

            this.drawDustAndSkidEffects(var7, maybeScreenYOffset);
            if (this.isDriftSparksActive && !this.isWallCrashed) {
                this.drawDustAndSkidEffects(4, maybeScreenYOffset);
            }

            if (screenEffectFrame >= 0) {
                int var8 = 5 + steerLean;
                int var9 = screenEffectFrame == 0 ? 0 : 1;
                if (this.isSpriteScaled()) {
                    int frameModuleOffsetX = characterSprite.getFrameModuleOffsetX(var8, var9);
                    int frameModuleOffsetY = characterSprite.getFrameModuleOffsetY(var8, var9);
                    var0 += GameEngine.fixedToInt(frameModuleOffsetX * this.spriteScale);
                    var1 += GameEngine.fixedToInt(frameModuleOffsetY * this.spriteScale);
                } else {
                    var0 += characterSprite.getFrameModuleOffsetX(var8, var9);
                    var1 += characterSprite.getFrameModuleOffsetY(var8, var9);
                }
            }

            drawScreenEffect(var0, var1);
            drawFrontScreenEffect(RacingGame.playerRacer.screenX, RacingGame.playerRacer.screenY + 30);
            this.drawEffects();
        }
    }

    private int getShadowFrameOffset(int var0) {
        int var1 = var0;
        switch (this.spriteId) {
            case 40:
                var1 += 2;
                break;
            case 44:
                var1++;
                break;
            case 48:
                var1 += 3;
        }

        return var1;
    }

    private void drawKartSprite(int var0, int var1, int var2, int var3) {
        int var4 = -1;
        if (var2 >= 0 && var2 <= 10) {
            var4 = 11 + var2;
        }

        boolean var5 = RacingGame.gameState == 42 && (RacingGame.raceFrameCount & 2) == 0 && var4 > 0 && this.speed > 0;
        int var6 = 0;
        if (this.powerState == 64) {
            var6 = 3;
        } else {
            var6 = this.paletteIndex;
        }

        if (isItemBoxEffectActive && !this.isFallingOffTrack && !this.isRespawning) {
            RaceEffects.sharedAlphaAnimatorA.draw(var0, var1, this.spriteScale, 0);
        }

        if (isRingEffectActive && !this.isFallingOffTrack && !this.isRespawning) {
            RaceEffects.sharedAlphaAnimatorC.draw(var0, var1, this.spriteScale, 0);
        }

        if (isCrashEffectActive) {
            RacingGame.hazardEffectAnimators[0].draw(var0, var1, this.spriteScale, 0);
            RacingGame.hazardEffectAnimators[1].draw(var0, var1, this.spriteScale, 0);
            RacingGame.hazardEffectAnimators[2].draw(var0, var1, this.spriteScale, 0);
            RacingGame.hazardEffectAnimators[3].draw(var0, var1, this.spriteScale, 0);
            RacingGame.hazardEffectAnimators[4].draw(var0, var1, this.spriteScale, 0);
        }

        if (this.isWallCrashed && this.powerState != 32) {
            this.drawCrashSpin(var0, var1 + maybeScreenYOffset);
        } else {
            this.shadowScreenY = this.shadowScreenY + maybeScreenYOffset;
            boolean spriteScaled = this.isSpriteScaled() || this.isFallingOffTrack;
            if (this.hitState == 16384) {
                spriteScaled = true;
            }

            if (!this.isFallingOffTrack
                && this.powerState != 4
                && this.hitState != 512
                && (RacingGame.getCameraMode() != 0 || RacingGame.getCameraMode() == 0)
                && RacingGame.getStackedState(RacingGame.stateStackDepth) != 39
                && RacingGame.getStackedState(RacingGame.stateStackDepth) != 40) {
                int var8 = 0;
                if (!RacingGame.isRaceFinished && !this.isAimingBackward) {
                    var8 = this.getShadowFrameOffset(var2 * 4);
                    if (this.powerState == 32) {
                        var8 = 44;
                    }

                    if (this.verticalVelocity > 0 && Math.abs(steerLean) < 3) {
                        var8 = this.getShadowFrameOffset(20);
                    }

                    AnimatedSprite sprite = RacingGame.menuSprites[52];
                    int shadowScreenY2 = this.shadowScreenY;
                    int var11 = var0;
                    int var12 = var8;
                    Graphics graphics = GameEngine.graphics;
                    sprite.drawFrame(graphics, var12, var11, shadowScreenY2, 0, 0, 0);
                } else if (this.powerState == 32) {
                }
            }

            if (spriteScaled) {
                AlphaSpriteFrameCache.setPaletteCrossFade(var6);
                if (this.isFallingOffTrack) {
                    this.fallFrameCounter++;
                    if (this.fallFrameCounter == 0) {
                        this.fallFrameCounter = 1;
                    }

                    this.spriteScale = this.spriteScale / this.fallFrameCounter;
                    var1 += 8;
                    if (this.fallFrameCounter == 20) {
                        int segmentIndex2 = this.segmentIndex;

                        while (RacingGame.segmentRoadsideImage[(++segmentIndex2 << 1) + 1] == 6) {
                        }

                        this.segmentIndex = segmentIndex2;
                        this.speed = 0;
                        this.targetSpeed = 0;
                        this.headingAngle = 0;
                        this.lateralPosition = this.respawnValue;
                        this.isFallingOffTrack = false;
                        this.resetPowerUps();
                        this.isRespawning = true;
                    }
                }

                if (this.powerState == 4) {
                    AlphaSpriteFrameCache.setPaletteCrossFade(1);
                }

                AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var2, this.spriteScale, var0, var1, 0);
                int var15;
                if ((var15 = this.getSteeringOverlayFrame()) >= 0) {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var15, this.spriteScale, var0, var1, 0);
                }

                if (var5) {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var4, this.spriteScale, var0, var1, 0);
                }

                AlphaSpriteFrameCache.resetDrawState();
            } else if (this.powerState == 4) {
                AlphaSpriteFrameCache.setPaletteCrossFade(1);
                AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var2, this.spriteScale, var0, var1, 0);
                int var16;
                if ((var16 = this.getSteeringOverlayFrame()) >= 0) {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var16, this.spriteScale, var0, var1, 0);
                }

                if (var5) {
                    AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var4, this.spriteScale, var0, var1, 0);
                }

                AlphaSpriteFrameCache.resetDrawState();
            } else {
                if (this.powerState != 1 || this.powerState == 64 || RacingGame.gameState == 33 || RacingGame.gameState == 34) {
                    characterSprite.setCurrentPalette(var6);
                } else if (characterSprite.currentPalette != 1) {
                    characterSprite.setCurrentPalette(1);
                } else {
                    characterSprite.setCurrentPalette(0);
                }

                int var17 = var1;
                int var18 = var0;
                int var19 = var2;
                Graphics graphics2 = GameEngine.graphics;
                AnimatedSprite characterSprite2 = characterSprite;
                characterSprite.drawFrame(graphics2, var19, var18, var17, 0, 0, 0);
                int var22;
                if ((var22 = this.getSteeringOverlayFrame()) >= 0) {
                    int var23 = var1;
                    int var24 = var0;
                    int var25 = var22;
                    Graphics graphics3 = GameEngine.graphics;
                    AnimatedSprite characterSprite3 = characterSprite;
                    characterSprite.drawFrame(graphics3, var25, var24, var23, 0, 0, 0);
                }

                if (var5) {
                    int var28 = var1;
                    int var29 = var0;
                    int var30 = var4;
                    Graphics graphics4 = GameEngine.graphics;
                    AnimatedSprite characterSprite4 = characterSprite;
                    characterSprite.drawFrame(graphics4, var30, var29, var28, 0, 0, 0);
                }
            }
        }

        if (this.isRespawning) {
            AlphaSpriteFrameCache.drawFrameDefault(
                28, RacingGame.raceFrameCount / 8 % 3, this.spriteScale, this.screenX, this.screenY - characterSprite.getFrameHeight(5) / 2, 0
            );
        } else if (this.respawnValue > 0) {
            this.respawnValue -= 16;
            AlphaSpriteFrameCache.drawFrameDefault(28, RacingGame.raceFrameCount / 8 % 3, this.spriteScale, this.screenX, this.respawnValue, 0);
        }
    }

    private void drawCrashSpin(int var0, int var1) {
        crashSpinAnim.paletteIndex = this.paletteIndex;
        crashSpinAnim.draw(var0, var1, this.spriteScale, this.crashedOnLeftSide ? 0 : 1);
        crashSmokeAnim.draw(var0, var1, this.spriteScale, this.crashedOnLeftSide ? 0 : 1);
    }

    static void resetDustPuffs() {
        for (int var0 = 0; var0 < 8; var0++) {
            dustPuffTimeLeft[var0] = 0;
        }

        dustSpawnTimer = 0;
        nextDustPuffIndex = 0;
    }

    private void updateDustPuffs(int var0, int var1, boolean var2) {
        for (int var3 = 0; var3 < 8; var3++) {
            if (dustPuffTimeLeft[var3] > 0) {
                dustPuffTimeLeft[var3] = dustPuffTimeLeft[var3] - var0;
            }
        }

        if (var2) {
            if (dustSpawnTimer > 0) {
                dustSpawnTimer -= var0;
            }

            if (dustSpawnTimer <= 0) {
                int var4 = RacerTuning.DUST_PUFF_LIFETIME;
                if (this.driftDirection != 0) {
                    var4 = RacerTuning.DRIFT_DUST_PUFF_LIFETIME;
                }

                dustPuffTimeLeft[nextDustPuffIndex] = var4;
                dustPuffLifetime[nextDustPuffIndex] = var4;
                dustSpawnTimer = RacerTuning.DUST_PUFF_INTERVAL;
                dustPuffX[nextDustPuffIndex] = this.screenX + GameEngine.randomRange(-var1, var1 + 1);
                dustPuffY[nextDustPuffIndex] = this.screenY;
                nextDustPuffIndex = (nextDustPuffIndex + 1) % 8;
            }
        }
    }

    private void drawDustAndSkidEffects(int var0, int var1) {
        if (this.heightAboveGround <= 0 && !this.isFallingOffTrack) {
            int var2 = 0;
            int var3 = 0;
            int var4 = 0;
            int var5 = GameEngine.fixedToInt(GameEngine.cos(this.headingAngle) * 40);
            int surfaceType = this.getSurfaceType(this.segmentIndex, true);

            while (var2 < RacerTuning.DUST_ANCHOR_POINTS.length) {
                var2++;
                int var7 = 0;
                int var8 = var1;
                if ((this.spriteId != 44 || hoverLift <= 15) && (var0 & 1) != 0) {
                    int var9 = 5 + steerLean;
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
                                int frameModuleOffsetX = characterSprite.getFrameModuleOffsetX(var9, var10);
                                int frameModuleOffsetY = characterSprite.getFrameModuleOffsetY(var9, var10);
                                var7 = GameEngine.fixedToInt(frameModuleOffsetX * this.spriteScale);
                                var8 += GameEngine.fixedToInt(frameModuleOffsetY * this.spriteScale);
                            } else {
                                var7 = characterSprite.getFrameModuleOffsetX(var9, var10);
                                var8 += characterSprite.getFrameModuleOffsetY(var9, var10);
                            }
                        }

                        if (this.speed > 0 && (this.hitState & -7) == 0) {
                            RacingGame.spawnSurfaceParticle(RacingGame.surfaceTypes[surfaceType][3], RacingGame.surfaceTypes[surfaceType][4]);
                        }

                        for (int var14 = 0; var14 < 8; var14++) {
                            if (dustPuffTimeLeft[var14] > 0 && (this.hitState & -7) == 0) {
                                int var15 = RacerTuning.DUST_PUFF_END_SCALE;
                                int var16 = RacingGame.surfaceTypes[surfaceType][2];
                                int var17 = (dustPuffLifetime[var14] - dustPuffTimeLeft[var14] << DeviceConfig.fixedPointShift) / dustPuffLifetime[var14];
                                int var18 = RacerTuning.DUST_PUFF_START_SCALE + GameEngine.fixedToInt((var15 - RacerTuning.DUST_PUFF_START_SCALE) * var17);
                                int var19 = GameEngine.fixedToInt(var5 * var17);
                                AlphaSpriteFrameCache.drawFrameDefault(50, var16, var18, dustPuffX[var14] + var7, dustPuffY[var14] + var8 + var19, 0);
                            }
                        }
                    }
                }
            }

            var2 = 0;

            while (var2 < 2) {
                var2++;
                int var20 = var1;
                if ((var0 & 4) != 0) {
                    int var21 = 5 + steerLean;
                    int var22;
                    if (this.isSpriteScaled()) {
                        int frameModuleOffsetX2 = characterSprite.getFrameModuleOffsetX(var21, var2 == 2 ? 7 : 6);
                        int frameModuleOffsetY2 = characterSprite.getFrameModuleOffsetY(var21, var2 == 2 ? 7 : 6);
                        var22 = GameEngine.fixedToInt(frameModuleOffsetX2 * this.spriteScale);
                        var20 += GameEngine.fixedToInt(frameModuleOffsetY2 * this.spriteScale);
                    } else {
                        var22 = characterSprite.getFrameModuleOffsetX(var21, var2 == 2 ? 7 : 6);
                        var20 += characterSprite.getFrameModuleOffsetY(var21, var2 == 2 ? 7 : 6);
                    }

                    if (var22 != var3 || var20 != var4) {
                        var3 = var22;
                        var4 = var20;
                        int steerLean2 = steerLean;
                        int var26 = Math.min(Math.abs(steerLean) * 2 + GameEngine.randomRange(0, 2), 9);
                        int var27 = this.screenX + var22;
                        int var28 = this.screenY + var20;
                        int var29 = steerLean < 0 ? 1 : 0;
                        int var30 = var28;
                        int var31 = var27;
                        int var32 = var26;
                        Graphics graphics = GameEngine.graphics;
                        AnimatedSprite sparkSprite2 = sparkSprite;
                        sparkSprite.drawFrame(graphics, var32, var31, var30, var29, 0, 0);
                    }
                }
            }

            var2 = 0;
            if (!this.isAimingBackward && !RacingGame.isRaceFinished) {
                while (var2 < 2) {
                    var2++;
                    int var35 = var1;
                    if ((this.spriteId != 44 || hoverLift <= 15) && (var0 & 2) != 0) {
                        int var36 = 5 + steerLean;
                        int var37;
                        if (this.isSpriteScaled()) {
                            int frameModuleOffsetX3 = characterSprite.getFrameModuleOffsetX(var36, var2 == 2 ? 5 : 4);
                            int frameModuleOffsetY3 = characterSprite.getFrameModuleOffsetY(var36, var2 == 2 ? 5 : 4);
                            var37 = GameEngine.fixedToInt(frameModuleOffsetX3 * this.spriteScale);
                            var35 += GameEngine.fixedToInt(frameModuleOffsetY3 * this.spriteScale);
                        } else {
                            var37 = characterSprite.getFrameModuleOffsetX(var36, var2 == 2 ? 5 : 4);
                            var35 += characterSprite.getFrameModuleOffsetY(var36, var2 == 2 ? 5 : 4);
                        }

                        int var40 = 8 * this.headingAngle / RacingGame.MAX_HEADING_ANGLE;
                        int var41 = var37;
                        int var42 = var35;
                        if (this.driftDirection != 0) {
                            if (this.isSpriteScaled()) {
                                int frameModuleOffsetX4 = characterSprite.getFrameModuleOffsetX(var36, var2 == 2 ? 3 : 2);
                                int frameModuleOffsetY4 = characterSprite.getFrameModuleOffsetY(var36, var2 == 2 ? 3 : 2);
                                var41 = GameEngine.fixedToInt(frameModuleOffsetX4 * this.spriteScale);
                                var42 = GameEngine.fixedToInt(frameModuleOffsetY4 * this.spriteScale);
                            } else {
                                var41 = characterSprite.getFrameModuleOffsetX(var36, var2 == 2 ? 3 : 2);
                                var42 = characterSprite.getFrameModuleOffsetY(var36, var2 == 2 ? 3 : 2);
                            }
                        }

                        int var45 = RacingGame.surfaceTypes[surfaceType][0];
                        GameEngine.graphics.setColor(var45);
                        int var46 = this.screenX + var37;
                        int var47 = this.screenY + var35;
                        int var48 = (var46 - (DeviceConfig.screenWidth >> 1)) * 60 / 100;
                        int var49 = var46;
                        int var50 = var47;
                        int var51 = var48;

                        for (int var52 = -4; var52 < 4; var52++) {
                            GameEngine.graphics.drawLine(var46 + var52, var47, var46 + var52 + var40 + var48, var47 + 70);
                        }

                        if (this.driftDirection != 0) {
                            var49 = this.screenX + var41;
                            var50 = this.screenY + var42;
                            var51 = (var49 - (DeviceConfig.screenWidth >> 1)) * 60 / 100;
                        }

                        if (this.driftDirection != 0) {
                            for (int var53 = -4; var53 < 4; var53++) {
                                GameEngine.graphics.drawLine(var49 + var53, var50, var49 + var53 + var40 + var51, var50 + 70);
                            }
                        }

                        int var54 = RacingGame.surfaceTypes[surfaceType][1];
                        GameEngine.graphics.setColor(var54);
                        GameEngine.graphics.drawLine(var46 - 4, var47, var46 - 4 + var40 + var48, var47 + 70);
                        GameEngine.graphics.drawLine(var46 + 4, var47, var46 + 4 + var40 + var48, var47 + 70);
                        if (this.driftDirection != 0) {
                            GameEngine.graphics.drawLine(var49 - 4, var50, var49 - 4 + var40 + var51, var50 + 70);
                            GameEngine.graphics.drawLine(var49 + 4, var50, var49 + 4 + var40 + var51, var50 + 70);
                        }
                    }
                }
            }
        }
    }

    private boolean isSpriteScaled() {
        return this.spriteScale > GameEngine.FIXED_ONE + (GameEngine.FIXED_ONE >> 5) || this.spriteScale < GameEngine.FIXED_ONE - (GameEngine.FIXED_ONE >> 5);
    }

    private static void playScreenEffect(int var0, int var1, boolean var2, int var3) {
        if (screenEffectFrame == -1 || screenEffectPriority > var3) {
            screenEffectFrame = var0;
            screenEffectElapsed = 0;
            screenEffectDuration = var1;
            isScreenEffectLooping = var2;
            screenEffectPriority = var3;
        }
    }

    private static void drawScreenEffect(int var0, int var1) {
        if (screenEffectFrame >= 0 && screenEffectPriority < 999) {
            drawTimedAnimationFrame(screenEffectSprite, screenEffectFrame, var0, var1, screenEffectElapsed, screenEffectDuration);
        }
    }

    private static void drawFrontScreenEffect(int var0, int var1) {
        if (screenEffectFrame >= 0 && screenEffectPriority >= 999) {
            drawTimedAnimationFrame(sparkSprite, screenEffectFrame, var0, var1, screenEffectElapsed, screenEffectDuration);
        }
    }

    private static void updateScreenEffect(int var0) {
        if (screenEffectFrame >= 0) {
            screenEffectElapsed += var0;
            if (screenEffectElapsed > screenEffectDuration) {
                if (isScreenEffectLooping) {
                    screenEffectElapsed = screenEffectElapsed - screenEffectDuration;
                    return;
                }

                clearScreenEffect();
            }
        }
    }

    static void clearScreenEffect() {
        screenEffectFrame = -1;
        screenEffectElapsed = 0;
        screenEffectPriority = 100;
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
        RacingGame.applyDriverStats(this.statsIndex, this);
        this.isActive = true;
        var0 %= 5;
        this.aiTopSpeedPercent = RacingGame.aiSkillTable[var0 * 7 + 1];
        this.aiDecelPercent = RacingGame.aiSkillTable[var0 * 7 + 2];
        this.aiAccelPercent = RacingGame.aiSkillTable[var0 * 7 + 3];
    }

    static void placeRacersOnStartGrid() {
        RaceEntity[] racers = RacingGame.racers;
        int var1 = RacingGame.segmentCount - 1;
        int var2 = 0;
        short var3 = -1024;
        int var4 = RacingGame.laneDivisions >> 1;
        int var5 = RacingGame.segmentRoadFlags[0] & 1;
        int var6 = RacingGame.segmentRoadFlags[0] >> 1 & 1;
        int var7 = GameEngine.fixedToInt((-(var4 - var5) + (var4 - var6) << DeviceConfig.fixedPointShift >> 1) * RacingGame.roadHalfWidth);
        int var8 = RacingGame.roadHalfWidth >> 2;
        if (racers.length == 1) {
            var8 = 0;
        }

        int var9 = var7 + var8;
        int var10 = var7 - var8;
        switch (RacingGame.getRaceEventType(RacingGame.currentRaceIndex)) {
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
                var1 = RacingGame.eventParams[RacingGame.getRaceTrackIndex(RacingGame.currentRaceIndex)][RacingGame.getRaceVariantIndex(
                    RacingGame.currentRaceIndex
                )][6];
                var3 = 0;
                break;
            case 10:
                var1 = RacingGame.eventParams[RacingGame.getRaceTrackIndex(RacingGame.currentRaceIndex)][RacingGame.getRaceVariantIndex(
                    RacingGame.currentRaceIndex
                )][6];
                var3 = 0;
                var9 = -500;
                var10 = 500;
        }

        for (int var11 = 0; var11 < racers.length; var11++) {
            racers[var11].placeAt(0, var1, 512, var11 % 2 == 0 ? var9 : var10, var2);
            racers[var11].racePosition = var11;
            var2 += var3;
        }

        RacingGame.playerRacer.racerId = racers.length - 1;
        RacingGame.playerRacer.throttleMode = 0;
        accelScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.ACCEL_RANDOM_RANGE);
        decelScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.DECEL_RANDOM_RANGE);
        topSpeedScale = computeCosineFactor(RacingGame.weatherIntensity, 15, 40, RacerTuning.TOP_SPEED_RANDOM_RANGE);
        driftStartDelay = 2000;
        steerAssistState = 0;
        isSteerAssistActive = false;
        upshiftTimer = 0;
    }

    final void placeAt(int var0, int var1, int var2, int var3, int var4) {
        this.resetAt(var0, var1, var2, var3, var4, 0);
    }

    private void resetAt(int var0, int var1, int var2, int var3, int var4, int var5) {
        this.aiTargetLateral = -1;
        this.maybeIsCuttingCorner = false;
        RacingGame.movingHazardLateralB = RacingGame.roadHalfWidth - RacingGame.laneWidth;
        RacingGame.movingHazardLateralA = -RacingGame.roadHalfWidth + RacingGame.laneWidth;
        this.isFallingOffTrack = false;
        this.isRespawning = false;
        this.respawnValue = 0;
        this.isAimingBackward = false;
        this.maybeRearAimFlag = false;
        this.rearAimTargetId = -1;
        this.boostTimer = 0;
        this.itemRouletteTimer = 0;
        this.heldItem = -1;
        this.forcedNextItem = -1;
        this.lastUsedItem = -1;
        this.trailingItemKind = -1;
        this.trailingItemCount = 0;
        this.powerStateTimer = 0;
        this.powerState = 0;
        this.hitStateTimer = 0;
        this.hitState = 0;
        this.ringCount = 0;
        this.isInJump = false;
        this.jumpType = 0;
        steerLean = 0;
        this.headingAngle = var5;
        this.bodyAngle = var5;
        this.lateralPosition = var3;
        this.previousLateralPosition = this.lateralPosition;
        this.lateralBump = 0;
        this.lap = var0;
        this.segmentIndex = var1;
        this.segmentProgress = var2;
        this.moveAlongTrack(this.segmentIndex, var4, true, false);
        this.headingAngle = var5;
        this.bodyAngle = var5;
        this.previousLap = this.lap;
        this.previousSegmentProgress = this.segmentProgress;
        this.previousSegmentIndex = this.segmentIndex;
        this.heightAboveGround = 0;
        this.verticalVelocity = 0;
        this.slopeAfterMove = 0;
        this.speed = 0;
        this.previousSpeed = 0;
        speedDelta = 0;
        this.lastDecelStep = 0;
        this.distanceThisFrame = 0;
        this.throttleMode = 2;
        this.targetSpeed = this.getTopSpeed();
        hoverLift = 0;
        this.currentGear = 1;
        previousGear = 1;
        this.isInHitState = false;
        this.isWallCrashed = false;
        this.hitStateTimer = 0;
        this.driftDirection = 0;
        this.isDriftEntering = false;
        this.isDriftEndRequested = false;
        this.isDriftRecovering = false;
        if (this.entityKind == 0) {
            maybeScreenYOffset = 0;
            skidMarkTimer = 0;
        }

        this.offRoadState = 0;
        this.isActive = true;
        this.maybeIsOnSecondBranch = false;
        if (RacingGame.selectedEventCategory == 6) {
            this.isActive = false;
        }

        GameEngine.randomRange(0, 2);
        this.maybeTrackSectionIndex = 0;
        this.maybeTrackSectionIndex = RacingGame.findMiniMapPoint(this.segmentIndex, this.maybeTrackSectionIndex);
        this.isDriftSparksActive = false;
        if (slipstreamEffect != null) {
            slipstreamEffect.stop();
        }

        if (this.maybeStunEffect != null) {
            this.maybeStunEffect.stop();
            this.maybeStunEffect.release();
        }

        if (this.ringLossEffect != null) {
            this.ringLossEffect.stop();
        }

        if (this.ringLossEffect != null) {
            this.maybeAuxEffect.stop();
        }

        if (this.incomingAttackEffect != null) {
            this.incomingAttackEffect.stop();
            this.incomingAttackEffect.release();
        }

        if (this.itemEffect != null) {
            this.itemEffect.stop();
            this.itemEffect.release();
        }

        if (this.itemUsedEffect != null) {
            this.itemUsedEffect.stop();
            this.itemUsedEffect.release();
        }
    }

    private int getRoadLeftLimit() {
        return RacingGame.getLeftLaneBlockEdge(this.segmentIndex);
    }

    private int getRoadRightLimit() {
        return RacingGame.getRightLaneBlockEdge(this.segmentIndex);
    }

    private void updateOffRoadState() {
        this.offRoadState = 0;
        int var0 = 5 + steerLean;
        int var1 = 5 - steerLean;
        int length = this.hitboxWidths.length;
        int var3;
        if (var0 < 0) {
            var3 = this.hitboxWidths[length - 1];
        } else if (var0 > length - 1) {
            var3 = this.hitboxWidths[length - 1];
        } else {
            var3 = this.hitboxWidths[5 + steerLean];
        }

        var3 = this.lateralPosition - var3;
        int var4;
        if (var1 < 0) {
            var4 = this.hitboxWidths[length - 1];
        } else if (var1 > length - 1) {
            var4 = this.hitboxWidths[length - 1];
        } else {
            var4 = this.hitboxWidths[5 - steerLean];
        }

        var4 = this.lateralPosition + var4;
        int roadLeftLimit = this.getRoadLeftLimit();
        label53:
        if (var3 < roadLeftLimit) {
            this.offRoadSide = 1;
            if ((RacingGame.maybeSegmentByteN[this.segmentIndex] & 2) != 0) {
                if (var4 < roadLeftLimit - RacingGame.trackWord80) {
                    this.offRoadState = 2;
                    break label53;
                }

                if (var3 >= roadLeftLimit - RacingGame.trackWord80) {
                    this.offRoadState = 3;
                    break label53;
                }
            } else if (var4 < roadLeftLimit) {
                this.offRoadState = 2;
                break label53;
            }

            this.offRoadState = 1;
        }

        roadLeftLimit = this.getRoadRightLimit();
        if (var4 > roadLeftLimit) {
            this.offRoadSide = 2;
            if ((RacingGame.maybeSegmentByteN[this.segmentIndex] & 1) != 0) {
                if (var3 > roadLeftLimit + RacingGame.trackWord80) {
                    this.offRoadState = 2;
                    return;
                }

                if (var4 <= roadLeftLimit + RacingGame.trackWord80) {
                    this.offRoadState = 3;
                    return;
                }
            } else if (var3 > roadLeftLimit) {
                this.offRoadState = 2;
                return;
            }

            this.offRoadState = 1;
        }
    }

    private int computeAcceleration() {
        int var0 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1]][5];
        if (this.offRoadState != 0 && this.offRoadState != 3) {
            var0 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 9);
        }

        int currentGear2 = this.currentGear;
        int var2 = this.gearAccelResistance[currentGear2];
        int var3 = currentGear2 <= 1 ? 0 : this.gearTopSpeeds[currentGear2 - 1];
        int var4 = this.gearTopSpeeds[currentGear2];
        int var5 = var0 * var2;
        int var6 = ((var4 - var3) * 100 << 4) / var5;
        int slopeGradient = RacingGame.getSlopeGradient(this.segmentIndex) * 360 >> DeviceConfig.angleShift;
        var6 = var6 * (100 + (slopeGradient << 2)) / 100;
        if (this.offRoadState == 0 || this.offRoadState == 3) {
            int var8;
            var6 = GameEngine.fixedToInt(var8 = var6 * accelScale);
        }

        if (this.entityKind == 0 && this.isSlipstreaming) {
            var6 += var6 >> 4;
        }

        if (var6 == 0) {
            var6 = 1;
        }

        return var6;
    }

    private int computeDeceleration() {
        int var0 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1]][6];
        if (this.offRoadState != 0 && this.offRoadState != 3) {
            var0 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 10);
        }

        int slopeGradient = RacingGame.getSlopeGradient(this.segmentIndex) * 360 >> DeviceConfig.angleShift;
        int baseDeceleration2 = this.baseDeceleration;
        if (this.throttleMode == 3) {
            baseDeceleration2 = 32000;
        }

        baseDeceleration2 = baseDeceleration2 * (100 - var0) / 100 * (100 + (slopeGradient << 2)) / 100;
        if (this.offRoadState == 0 || this.offRoadState == 3) {
            int var3;
            baseDeceleration2 = GameEngine.fixedToInt(var3 = baseDeceleration2 * decelScale);
        }

        return baseDeceleration2;
    }

    private int computeSurfaceTopSpeed() {
        int var0 = 0;
        if (this.offRoadState != 0 && this.offRoadState != 3) {
            var0 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 8);
        }

        int var1 = this.gearTopSpeeds[this.currentGear] * (100 - var0) / 100;
        if (this.offRoadState == 0 && this.currentGear == this.gearTopSpeeds.length - 1) {
            int var2;
            var1 = GameEngine.fixedToInt(var2 = var1 * topSpeedScale);
        }

        int topSpeed = this.getTopSpeed() * RacingGame.surfaceTypes[RacingGame.currentSurfaceType][7] / 100;
        var1 = Math.min(var1, topSpeed);
        if (this.entityKind == 0 && this.isSlipstreaming) {
            var1 += var1 >> 4;
        }

        return var1;
    }

    private int computeSteeringRate(int var0) {
        int var1 = RacingGame.surfaceTypes[RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1]][8];
        if (this.offRoadState != 0 && this.offRoadState != 3) {
            var1 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 5);
        }

        return GameEngine.fixedMultiply(this.baseSteeringRate * (100 - var1) / 100 << 1, var0) >> 1;
    }

    private int getRoughSurfaceLevel() {
        int var0 = 0;
        if (this.offRoadState != 0 && this.offRoadState != 3) {
            var0 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 11);
        }

        return var0;
    }

    final void update(int var0) {
        this.updateTimers(var0);
        if (this.spriteId == 44) {
            if (this.speed >= this.targetSpeed + (this.entityKind == 0 ? 0 : 1)) {
                hoverLift = Math.max(hoverLift - Math.max(15, this.speed - this.targetSpeed >> 12), 0);
            } else {
                hoverLift = Math.min(hoverLift + 10, 75);
            }
        }

        if (this.entityKind == 0) {
            this.updatePlayer(var0);
            int var1;
            if (!RacingGame.isRaceFinished
                && this.segmentIndex != this.previousSegmentIndex
                && (var1 = RacingGame.findCheckpointIndex(this.segmentIndex, this.lap)) >= 0) {
                RacingGame.recordCheckpointTime(var1, RacingGame.racerTotalTimes[this.racerId], true);
            }

            lastKnownSegment = this.segmentIndex;
            lastKnownLateral = this.lateralPosition;
            lastKnownProgress = this.segmentProgress;
            speedDelta = this.speed - this.previousSpeed;
        } else if (this.entityKind == 1) {
            this.updateAi(var0);
            if (RacingGame.selectedEventCategory == 6) {
                return;
            }

            if (!this.isWallCrashed && RacingGame.playerRacer.powerState != 4 && this.powerState != 4) {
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

                RaceEntity racer;
                if (this.racePosition >= 1 && (racer = RacingGame.findRacerByPosition(this.racePosition - 1)) != null && this.testRacerCollision(racer, false)) {
                    if (racer.trailingItemKind != -1) {
                        if (this.powerState != 1 && this.powerState != 32) {
                            this.applyHit(16384, this.speed, null);
                        }

                        racer.consumeTrailingItem(true);
                    }

                    if ((this.powerState == 1 || this.powerState == 32) && racer.powerState != 1 && racer.powerState != 32) {
                        racer.applyHit(16384, racer.speed, null);
                    }
                }
            }

            int var3;
            if (!RacingGame.isRaceFinished
                && this.segmentIndex != this.previousSegmentIndex
                && (var3 = RacingGame.findCheckpointIndex(this.segmentIndex, this.lap)) >= 0) {
                RacingGame.recordCheckpointTime(var3, RacingGame.racerTotalTimes[this.racerId], false);
            }
        }

        this.applyTrackBoundsAndTriggers(false);
        this.maybeTrackSectionIndex = RacingGame.findMiniMapPoint(this.segmentIndex, this.maybeTrackSectionIndex);
    }

    private void updatePhysics(int var0) {
        if (this.isFallingOffTrack) {
            this.ringLossEffect.update(RacingGame.frameDeltaFixed);
        } else if (this.isRespawning) {
            this.updateRespawn();
        } else {
            this.previousLateralPosition = this.lateralPosition;
            this.previousSegmentProgress = this.segmentProgress;
            this.previousSegmentIndex = this.segmentIndex;
            this.previousLap = this.lap;
            this.previousSpeed = this.speed;
            if (var0 <= 0) {
                var0 = 1;
            }

            this.updateItemRoulette(var0);
            int var1 = this.computeDeceleration();
            int var2 = this.computeAcceleration();
            if (this.boostTimer > 0 || RacingGame.startBoostCharge > 0) {
                var1 <<= 2;
                var2 <<= 4;
            }

            if (this.entityKind == 1) {
                if (this.isWallCrashed) {
                    this.targetSpeed = 0;
                    this.speed = 0;
                }

                var1 = var1 * this.aiDecelPercent / 100;
                if (this.segmentIndex < RacingGame.segmentCount >> 3 && this.lap == 1 || this.lap == 0) {
                    int var3 = var2 >> 1;
                    var2 += var3 - var3 * this.racePosition / RacingGame.racers.length;
                }

                var2 = var2 * this.aiAccelPercent / 100;
                var2 = this.applyPowerStateToAcceleration(var2);
                if (this.canUseItem() && (this.heldItem != -1 || this.trailingItemKind != -1) && this.itemUseDelay == 0) {
                    this.useItem();
                }
            } else {
                int slopeGradient = RacingGame.getSlopeGradient(this.segmentIndex);
                if (this.boostTimer <= 0 && slopeGradient < 0) {
                    this.boostTimer = 1;
                }

                boolean keyHeld = GameEngine.isKeyHeld(3) || GameEngine.isKeyHeld(10);
                boolean keyHeld2 = GameEngine.isKeyHeld(4) || GameEngine.isKeyHeld(12);
                if (slopeGradient > 0 || keyHeld || keyHeld2 && this.boostTimer <= 0) {
                    int var7;
                    var2 = (var7 = var2 << 3) / 10;
                    if (isSteerAssistActive) {
                        var2 >>= 1;
                    }
                }

                var2 = this.applyPowerStateToAcceleration(var2);
                if ((GameEngine.isKeyHeld(8) || GameEngine.isKeyJustPressed(1))
                    && RacingGame.gameState == 42
                    && this.powerState != 32
                    && this.ringCount > 0
                    && RacingGame.selectedEventCategory != 2) {
                    this.setPowerState(2048, 9830 * ItemTables.ITEM_PARAMS[this.characterType][2][1] * this.ringCount / 10);
                    this.setBoostTimer(9830 * ItemTables.ITEM_PARAMS[this.characterType][2][1] * this.ringCount / 10, true);
                    this.speed = this.speed * 115 / 100;
                    this.targetSpeed = this.targetSpeed * 115 / 100;
                    if (this.entityKind == 0) {
                        RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                        RacingGame.playSoundWithPriority(1, 13, false, 0);
                        playScreenEffect(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                    }

                    if (RacingGame.selectedEventCategory != 6) {
                        this.ringCount = 0;
                    }
                }

                if (RacingGame.areCheatsEnabled && GameEngine.isKeyJustPressed(15)) {
                    this.heldItem++;
                    if (this.heldItem >= 9) {
                        this.heldItem = 0;
                    }

                    this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][0];
                    if (this.itemUsesLeft > 1) {
                        this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
                    }
                }

                if ((GameEngine.isKeyJustPressed(11) || GameEngine.isKeyJustPressed(5)) && this.canUseItem()) {
                    this.useItem();
                }

                var2 = GameEngine.fixedToInt(turnAccelFactor * var2);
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
                    upshiftTimer = -1;
                } else if (upshiftTimer >= 0) {
                    upshiftTimer += var0;
                    if (upshiftTimer > RacerTuning.UPSHIFT_WINDOW_TIME) {
                        upshiftTimer = -1;
                    }
                }
            }

            if (this.targetSpeed == 0) {
                this.lastDecelStep = -GameEngine.fixedToInt(var1 * var0);
                if (brakeHeldTime != 0 && this.entityKind == 0) {
                    if (brakeHeldTime > RacerTuning.BRAKE_RAMP_TIME) {
                        brakeHeldTime = RacerTuning.BRAKE_RAMP_TIME;
                    }

                    this.lastDecelStep = this.lastDecelStep
                        + GameEngine.fixedToInt(this.lastDecelStep * RacerTuning.BRAKE_RAMP_EXTRA_DECEL / RacerTuning.BRAKE_RAMP_TIME * brakeHeldTime);
                }

                this.speed = this.speed + this.lastDecelStep;
                int topSpeed = this.getTopSpeed();
                if (this.speed > topSpeed) {
                    this.speed = topSpeed;
                }

                if (this.speed < 0) {
                    this.speed = 0;
                }
            } else if (this.targetSpeed >= this.speed) {
                this.speed += var0 * var2 >> 4;
                if (this.speed > this.targetSpeed) {
                    this.speed = this.targetSpeed;
                }
            } else {
                this.lastDecelStep = GameEngine.fixedToInt(var1 * var0) >> 2;
                if (RacingGame.segmentCurve[this.segmentIndex] != 0 && (this.driftDirection == 0 || this.offRoadState == 2)) {
                    if (this.entityKind == 0
                        && (
                            RacingGame.segmentCurve[this.segmentIndex] > 0 && this.steerInput != 0
                                || RacingGame.segmentCurve[this.segmentIndex] < 0 && this.steerInput != 0
                        )) {
                        this.speed = this.speed - (this.lastDecelStep + (this.lastDecelStep >> 1) + (this.lastDecelStep >> 2));
                    } else {
                        this.speed = this.speed - (this.lastDecelStep + (this.lastDecelStep >> 2));
                    }
                } else {
                    this.speed = this.speed - this.lastDecelStep;
                }

                if (this.speed < this.targetSpeed) {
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
                this.allStarAnimPhase = 0;
            }

            int speed2 = this.speed;
            int var10;
            if (this.entityKind == 0) {
                if (this.speed >= this.gearTopSpeeds[this.gearTopSpeeds.length - 1]) {
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_SIDE_HIT, 0, 2, 1);
                }

                if (this.hitState == 256 && this.isInHitState) {
                    boolean var11 = false;
                    this.lateralPosition += 0;
                    this.speed = 0;
                }

                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(speed2, var0) * turnDistanceFactor);
                var10 = RacingGame.getSlopeGradient(this.segmentIndex);
                this.advanceAlongTrack(this.distanceThisFrame);
                this.slopeAfterMove = RacingGame.getSlopeGradient(this.segmentIndex);
                if (this.powerState == 128) {
                    slowdownDelayCounter++;
                    if (slowdownDelayCounter > 30) {
                        this.setPowerState(64, 19660);
                        slowdownDelayCounter = 0;
                    }
                }
            } else {
                if (this.powerState == 64) {
                    speed2 >>= 1;
                }

                int headingAngle2 = this.headingAngle;
                this.distanceThisFrame = distanceInTrackUnits(speed2, var0);
                int var13 = GameEngine.fixedMultiply(GameEngine.cos(headingAngle2 - GameEngine.ANGLE_90), this.distanceThisFrame);
                int var14 = GameEngine.fixedToInt(GameEngine.cos(headingAngle2 < 0 ? headingAngle2 + GameEngine.ANGLE_FULL_CIRCLE : headingAngle2) * this.distanceThisFrame);
                if ((this.hitState == 256 || this.hitState == 2048 || this.hitState == 4096) && this.isInHitState) {
                    int var15 = triangleWave(this.hitStateTimer, 300, 36864);
                    if (this.hitStateTimer <= 18432) {
                    }

                    int var16 = 0;
                    if (this.hitState == 256) {
                        var16 = var15;
                    }

                    var13 += var16;
                    var14 = 0;
                    this.speed = 0;
                }

                this.lateralPosition += var13;
                var10 = RacingGame.getSlopeGradient(this.segmentIndex);
                this.advanceAlongTrack(var14);
                this.slopeAfterMove = RacingGame.getSlopeGradient(this.segmentIndex);
            }

            if (this.jumpType != 3 && this.heightAboveGround == 0) {
                int var17;
                if ((var17 = this.getSurfaceType(this.segmentIndex + 1, false)) == 6) {
                    this.jumpType = 2;
                } else if (var17 == 5) {
                    this.jumpType = 1;
                }

                if (var10 - this.slopeAfterMove > RacerTuning.HILL_CREST_LAUNCH_ANGLE && this.distanceThisFrame > 0 && this.powerState != 32) {
                    this.jumpType = 4;
                }
            }

            if (!this.isInJump) {
                this.isInJump = this.jumpType != 0;
                if (this.speed > 0
                    && this.entityKind == 0
                    && this.getSurfaceType(this.segmentIndex, false) == 4
                    && RacingGame.screenShakeTimer <= 0
                    && this.spriteId != 44) {
                    RacingGame.startScreenShake(1000, 0, 2, 1);
                }
            }

            this.hasJustLanded = false;
            if (this.heightAboveGround == 0) {
                if (!this.isFallingOffTrack
                    && (
                        this.isFallRequested
                            || this.getSurfaceType(this.segmentIndex, false) == 6 && this.getSurfaceType(this.previousSegmentIndex, false) != 6
                    )) {
                    this.isFallingOffTrack = true;
                    this.resetPowerUps();
                    if (this.entityKind == 0 && RacingGame.getPlayingSoundId(0) != RacingGame.raceMusicId && !RacingGame.isRaceFinished) {
                        RacingGame.stopSoundChannel(0);
                        RacingGame.musicRetryCount = 0;
                        RacingGame.playSound(0, RacingGame.raceMusicId, false);
                    }

                    this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                    this.fallFrameCounter = 0;
                    if (this.isFallRequested) {
                        this.isFallRequested = false;
                    }
                }

                if (this.isInJump) {
                    if (this.entityKind == 0 && this.jumpType != 6 && RacingGame.gameState == 42) {
                        RacingGame.playSoundWithPriority(1, 12, false, 7);
                    }

                    this.verticalVelocity = 512 << DeviceConfig.fixedPointShift;
                    if (this.jumpType == 7) {
                        this.verticalVelocity = 1024 << DeviceConfig.fixedPointShift;
                    }

                    if (this.jumpType == 4 || this.jumpType == 1) {
                        this.verticalVelocity = 768 << DeviceConfig.fixedPointShift;
                    }

                    this.heightAboveGround = GameEngine.fixedToInt(GameEngine.fixedToInt(this.verticalVelocity) * var0);
                    this.peakJumpHeight = this.heightAboveGround;
                }
            } else {
                this.heightAboveGround = this.heightAboveGround + GameEngine.fixedToInt(GameEngine.fixedToInt(this.verticalVelocity) * var0);
                if (this.heightAboveGround > this.peakJumpHeight) {
                    this.peakJumpHeight = this.heightAboveGround;
                }

                int var18 = this.jumpType == 3 ? 1800 : 2200;
                if (this.entityKind == 0 && this.characterType == 2 && this.jumpType == 3) {
                    var18 >>= 1;
                }

                this.verticalVelocity -= var0 * var18;
                if (this.heightAboveGround <= 0) {
                    if (!this.isFallingOffTrack && (this.isFallRequested || this.getSurfaceType(this.segmentIndex, false) == 6)) {
                        this.isFallingOffTrack = true;
                        this.resetPowerUps();
                        if (this.entityKind == 0 && RacingGame.getPlayingSoundId(0) != RacingGame.raceMusicId && !RacingGame.isRaceFinished) {
                            RacingGame.stopSoundChannel(0);
                            RacingGame.musicRetryCount = 0;
                            RacingGame.playSound(0, RacingGame.raceMusicId, false);
                        }

                        if (this.isFallRequested) {
                            this.isFallRequested = false;
                        }

                        this.respawnValue = (this.lateralPosition <= 0 ? -RacingGame.roadHalfWidth : RacingGame.roadHalfWidth) * 6 / 5;
                        this.fallFrameCounter = 0;
                    }

                    this.hasJustLanded = true;
                    this.isInJump = false;
                    this.jumpType = 0;
                    if (this.verticalVelocity < -GameEngine.FIXED_ONE * 1200 && this.slopeAfterMove == 0) {
                        this.verticalVelocity = -(this.verticalVelocity / 3);
                        this.heightAboveGround = 1;
                    } else {
                        this.verticalVelocity = 0;
                        this.heightAboveGround = 0;
                    }
                }
            }

            this.updateOffRoadState();
            if (this.entityKind == 0 && isItemBoxEffectActive) {
                RaceEffects.sharedAlphaAnimatorA.update(var0);
                if (RaceEffects.sharedAlphaAnimatorA.isStopped) {
                    RaceEffects.sharedAlphaAnimatorA.restart();
                    isItemBoxEffectActive = false;
                }
            }

            if (this.entityKind == 0 && isRingEffectActive) {
                RaceEffects.sharedAlphaAnimatorC.update(var0);
                if (RaceEffects.sharedAlphaAnimatorC.isStopped) {
                    RaceEffects.sharedAlphaAnimatorC.restart();
                    isRingEffectActive = false;
                }
            }

            if (this.entityKind == 0 && isCrashEffectActive && RacingGame.hazardEffectAnimators != null) {
                RacingGame.hazardEffectAnimators[0].update(var0);
                RacingGame.hazardEffectAnimators[1].update(var0);
                RacingGame.hazardEffectAnimators[2].update(var0);
                RacingGame.hazardEffectAnimators[3].update(var0);
                RacingGame.hazardEffectAnimators[4].update(var0);
                if (RacingGame.hazardEffectAnimators[4].isStopped) {
                    isCrashEffectActive = false;
                }
            }
        }
    }

    private void setBoostTimer(int var0, boolean var1) {
        this.boostTimer = var0;
    }

    private boolean fireTrailingItem() {
        boolean var0 = false;
        switch (this.trailingItemKind) {
            case 3:
                spawnProjectile(0, this, 0, false);
                var0 = true;
                break;
            case 4:
                if (RacingGame.selectedEventCategory != 6 || RacingGame.tutorialStep != 6 && RacingGame.tutorialStep != 4) {
                    spawnProjectile(3, this, 0, false);
                    var0 = true;
                }
                break;
            case 5:
                spawnProjectile(6, this, 0, false);
                var0 = true;
        }

        if (var0) {
            this.consumeTrailingItem(false);
            if (this.entityKind == 0) {
                RacingGame.playSoundWithPriority(1, 17, false, 0);
            }
        }

        return var0;
    }

    private void armTrailingItem(int var0) {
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

    private void drawTrailingItems() {
        byte var0 = 19;
        byte var1 = 30;
        switch (this.trailingItemKind) {
            case 2:
                var1 = 25;
                var0 = 21;
                break;
            case 3:
                var0 = 19;
                var1 = 30;
            case 4:
            default:
                break;
            case 5:
                var1 = 25;
                var0 = 21;
        }

        for (int var2 = 0; var2 < this.trailingItemCount; var2++) {
            int var3 = steerLean * -8;
            if (this.trailingItemKind == 4) {
                RaceEffects.sharedAnimatorC
                    .draw(
                        this.screenX + GameEngine.fixedToInt(var3 * this.spriteScale),
                        this.screenY + GameEngine.fixedToInt(((var2 + 1) * 8 + 25) * this.spriteScale),
                        this.spriteScale,
                        0
                    );
            } else {
                SpriteFrameCache.drawFrame(
                    var1,
                    var0,
                    this.spriteScale,
                    this.screenX + GameEngine.fixedToInt(var3 * this.spriteScale),
                    this.screenY + GameEngine.fixedToInt(((var2 + 1) * 8 + 25) * this.spriteScale),
                    0,
                    false
                );
            }
        }
    }

    private boolean canUseItem() {
        if (this.jumpType != 0) {
            return false;
        } else if (this.powerState == 32) {
            return false;
        } else {
            return this.isFallingOffTrack ? false : !RacingGame.isRaceFinished;
        }
    }

    private void resetPowerUps() {
        this.loseRings();
        this.powerState = 0;
        this.consumeTrailingItem(false);
    }

    private void drawTrailingItemAi() {
        byte var0 = 19;
        byte var1 = 30;
        switch (this.trailingItemKind) {
            case 2:
                var1 = 25;
                var0 = 21;
                break;
            case 3:
                var0 = 19;
                var1 = 30;
            case 4:
            default:
                break;
            case 5:
                var1 = 25;
                var0 = 21;
        }

        int var2 = -10;
        int var3;
        if (Math.abs(var3 = RacingGame.getCurveRunSum(this.segmentIndex)) > 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
            var2 = -10 + (var3 > 0 ? 8 : -8);
        }

        if (this.trailingItemKind == 4) {
            RaceEffects.sharedAnimatorC
                .draw(
                    this.screenX + GameEngine.fixedToInt(var2 * this.spriteScale),
                    this.screenY + GameEngine.fixedToInt(23 * this.spriteScale),
                    this.spriteScale,
                    0
                );
        } else {
            SpriteFrameCache.drawFrame(
                var1,
                var0,
                this.spriteScale,
                this.screenX + GameEngine.fixedToInt(var2 * this.spriteScale),
                this.screenY + GameEngine.fixedToInt(23 * this.spriteScale),
                0,
                false
            );
        }
    }

    private boolean useItem() {
        if (this.fireTrailingItem()) {
            return true;
        }

        if (this.itemRouletteTimer > 0) {
            this.itemRouletteTimer = 50;
            return false;
        }

        if (this.itemUsesLeft <= 0) {
            return false;
        }

        if (this.entityKind == 0 && this.heldItem != 4 && this.heldItem != 1 && this.heldItem != 2 && this.heldItem != 8) {
            RacingGame.playSoundWithPriority(1, 17, false, 0);
        }

        switch (this.heldItem) {
            case 0:
            case 3:
            case 6:
                this.armTrailingItem(this.heldItem);
                break;
            case 1:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.playSoundWithPriority(1, 22, false, 0);
                }

                this.setPowerState(1, 18432 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1]);
                break;
            case 2:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.getPlayingSoundId(0) != RacingGame.raceMusicId) {
                    RacingGame.stopSoundChannel(0);
                    RacingGame.musicRetryCount = 0;
                    RacingGame.playSoundWithPriority(0, RacingGame.raceMusicId, false, 0);
                }

                this.setPowerState(2048, 9830 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1]);
                this.setBoostTimer(9830 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1], true);
                this.speed = this.speed * 115 / 100;
                this.targetSpeed = this.targetSpeed * 115 / 100;
                if (this.entityKind == 0) {
                    RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
                    RacingGame.playSoundWithPriority(1, 13, false, 0);
                    playScreenEffect(0, RacerTuning.HIT_RECOVERY_TIME >> 1, false, 999);
                }
                break;
            case 4:
                this.initShieldBubble();
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.playSoundWithPriority(1, 21, false, 0);
                }

                this.setPowerState(1024, 18432 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1]);
                break;
            case 5:
                this.itemEffect.start(30, 1, 3000, 1);
                break;
            case 7:
                if (this.entityKind == 0 && !RacingGame.isRaceFinished && RacingGame.getPlayingSoundId(0) != RacingGame.raceMusicId) {
                    RacingGame.stopSoundChannel(0);
                    RacingGame.musicRetryCount = 0;
                    RacingGame.playSoundWithPriority(0, RacingGame.raceMusicId, false, 0);
                }

                this.itemEffect.start(31, 1, 6000, 1);
                this.speed = this.speed * 105 / 100;
                this.targetSpeed = this.targetSpeed * 105 / 100;
                break;
            case 8:
                this.lateralPosition = 0;
                if (this.entityKind == 0 && !RacingGame.isRaceFinished) {
                    RacingGame.playSoundWithPriority(0, 4, true, 0);
                }

                this.setPowerState(32, 19660 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1]);
                this.speed = this.getTopSpeed() * 130 / 100;
                this.targetSpeed = this.speed;
                this.setBoostTimer(9830 * ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][1], true);
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                break;
            case 13:
                this.isIssuingAreaAttack = true;

                for (int var0 = 0; var0 < RacingGame.racers.length; var0++) {
                    if (!RacingGame.racers[var0].isIssuingAreaAttack
                        && RacingGame.racers[var0].powerState != 1
                        && RacingGame.racers[var0].powerState != 1024
                        && RacingGame.racers[var0].powerState != 32) {
                        if (RacingGame.racers[var0].entityKind == 0) {
                            RacingGame.racers[var0].setPowerState(128, 78640);
                        } else {
                            RacingGame.racers[var0].setPowerState(64, 19660);
                        }
                    }
                }

                this.isIssuingAreaAttack = false;
        }

        this.itemUsesLeft--;
        if (this.itemUsesLeft <= 0) {
            this.lastUsedItem = this.heldItem;
            this.lastUsedItemTimer = ItemTables.LAST_ITEM_DISPLAY_TIME;
            this.heldItem = -1;
        } else {
            this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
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
                this.hitStateTimer = 10;
                hitAnimFrame = 0;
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

    private static int triangleWave(int var0, int var1, int var2) {
        return var0 <= var2 >> 1 ? var0 * var1 / (var2 >> 1) : (var2 - var0) * var1 / (var2 >> 1);
    }

    private int rollItemForSelf(int var0) {
        boolean var1 = false;
        int var2 = this == RacingGame.playerRacer ? 0 : 1;
        return this.rollItemByRank(var2, var0);
    }

    private int rollItemByRank(int var0, int var1) {
        int var2 = -1;
        int var3 = 0;
        int var4 = GameEngine.randomRange(1, 100);
        if (var1 > ItemTables.ITEM_ROLL_WEIGHTS[var0].length - 1) {
            var1 = ItemTables.ITEM_ROLL_WEIGHTS[var0].length - 1;
        }

        while (var3 < var4) {
            if (++var2 >= 9) {
                var2 = 0;
            }

            byte var5 = ItemTables.ITEM_ROLL_WEIGHTS[var0][var1][var2];
            var3 += var5;
        }

        return var2;
    }

    private void updateItemRoulette(int var0) {
        if (this.itemRouletteTimer <= 0) {
            if (this.itemUseDelay > 0 && (this.itemUseDelay -= var0) <= 0) {
                this.itemUseDelay = 0;
            }

            this.itemRouletteTimer = 0;
        } else {
            if (this.entityKind == 0 && this.itemRouletteTimer > 0 && SoundManager.getChannelSoundId(1) == 14 && !RacingGame.isSoundPlaying(1)) {
                RacingGame.playSoundWithPriority(1, 15, false, 0);
            }

            this.itemRouletteTimer -= var0;
            RacingGame.maybeHandleItemCheat(this);
            if (this.itemRouletteTimer <= 0) {
                if (this.entityKind == 0) {
                    RacingGame.playSoundWithPriority(1, 16, false, 0);
                }

                if (this.forcedNextItem == -1) {
                    this.heldItem = this.rollItemForSelf(this.racePosition);
                } else {
                    this.heldItem = this.forcedNextItem;
                    this.forcedNextItem = -1;
                }

                this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][0];
                if (this.itemUsesLeft > 1) {
                    this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
                }

                if (this.powerState != 32) {
                    switch (this.heldItem) {
                        case 0:
                        case 3:
                        case 6:
                            this.armTrailingItem(this.heldItem);
                            this.lastUsedItem = this.heldItem;
                            this.lastUsedItemTimer = ItemTables.LAST_ITEM_DISPLAY_TIME;
                            this.heldItem = -1;
                    }
                }
            } else {
                this.heldItem++;
                if (this.heldItem >= 9) {
                    this.heldItem = 0;
                }
            }
        }
    }

    private void absorbIncomingProjectiles() {
        if (this.incomingAttackEffect.isAssigned) {
            if (this.heldItem == -1) {
                if (this.incomingAttackEffect.animationId == 2) {
                    this.heldItem = 5;
                }

                if (this.heldItem != -1) {
                    this.isShieldFlashing = true;
                    this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][0];
                    if (this.itemUsesLeft > 1) {
                        this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
                    }
                }
            }

            this.incomingAttackEffect.release();
        }

        for (int var0 = 0; var0 < RacingGame.itemProjectiles.length; var0++) {
            if (RacingGame.itemProjectiles[var0].isActive) {
                if (RacingGame.itemProjectiles[var0].heldItem == 3
                    && RacingGame.itemProjectiles[var0].projectileTargetId == this.racerId
                    && RacingGame.itemProjectiles[var0].projectileDirection == 0) {
                    if (this.heldItem == -1) {
                        this.isShieldFlashing = true;
                        this.heldItem = 3;
                        this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][0];
                        if (this.itemUsesLeft > 1) {
                            this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
                        }
                    }

                    RacingGame.itemProjectiles[var0].deactivate();
                    return;
                }

                if (RacingGame.itemProjectiles[var0].heldItem == 0) {
                    if (this.heldItem == -1) {
                        this.isShieldFlashing = true;
                        this.heldItem = 0;
                        this.itemUsesLeft = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][0];
                        if (this.itemUsesLeft > 1) {
                            this.itemUseDelay = ItemTables.ITEM_PARAMS[this.characterType][this.heldItem][2];
                        }
                    }

                    RacingGame.itemProjectiles[var0].deactivate();
                    return;
                }
            }
        }
    }

    final void consumeTrailingItem(boolean var0) {
        if (this.trailingItemCount > 0 && var0) {
            this.itemUsedEffect.start(30, 6, 3000, 1);
        }

        this.trailingItemCount--;
        if (this.trailingItemCount <= 0) {
            this.trailingItemKind = -1;
            this.itemUseDelay = 0;
        } else {
            this.itemUseDelay = 65536;
        }
    }

    private void drawProjectile(int var0, int var1, int var2) {
        byte var3 = 1;
        byte var4 = 0;
        if (this.projectileDirection == 1) {
            var3 = 3;
            var4 = 2;
        }

        boolean var5 = true;
        int var6 = 0;
        if (RacingGame.segmentCurve[this.segmentIndex] != 0) {
            var5 = false;
            if ((var6 = RacingGame.getCurveRunSum(this.segmentIndex)) < 0) {
                var6 = -var6;
            }

            if (var6 < 15 * GameEngine.ANGLE_FULL_CIRCLE / 360) {
                var5 = true;
            }

            var6 = RacingGame.getCurveRunSum(this.segmentIndex);
        }

        int var7;
        boolean var8;
        label68: {
            boolean var9;
            label78: {
                if (!var5 && this.heldItem != 0) {
                    int visibleSlot2 = this.visibleSlot;
                    if (this.visibleSlot < 0) {
                        return;
                    }

                    int var11 = RacingGame.slotHeading[visibleSlot2] - RacingGame.cameraYaw - RacingGame.cameraYawExtra;
                    int var12 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                    if (Math.abs(var11) < RacerTuning.SPRITE_STRAIGHT_VIEW_ANGLE) {
                        if (Math.abs(var12) >= 50 + visibleSlot2 * 10) {
                            var7 = var4;
                            var8 = false;
                            var8 = var6 < 0;
                            break label68;
                        }

                        var7 = var3;
                    } else {
                        var7 = var4;
                        var8 = false;
                        if (var6 < 0) {
                            var9 = true;
                            break label78;
                        }
                    }
                } else {
                    var7 = var3;
                }

                var9 = false;
            }

            var8 = var9;
        }

        if (this.heldItem == 6) {
            var7 = GameEngine.frameCounter % 3;
            var8 = false;
        }

        this.shadowScreenY = this.shadowScreenY + maybeScreenYOffset;
        if (this.heldItem != 0) {
            AlphaSpriteFrameCache.drawFrameDefault(52, 44, var2, var0, this.shadowScreenY, var8 ? 1 : 0);
        }

        AlphaSpriteFrameCache.setPaletteCrossFade(this.paletteIndex);
        AlphaSpriteFrameCache.drawFrameDefault(this.spriteId, var7, var2, var0, var1, var8 ? 1 : 0);
        AlphaSpriteFrameCache.resetDrawState();
    }

    final void deactivate() {
        if (this.entityKind == 2) {
            if (this.lastUsedItem != -1) {
                RaceEffects.hidePopup(this.lastUsedItem);
            }

            RaceEntity racer;
            if (this.heldItem == 3 && (racer = RacingGame.findRacerById(this.projectileTargetId)) != null) {
                racer.isLockedOnByHoming = false;
            }

            if (this.heldItem == 6 && RacingGame.gameState == 42) {
                RacingGame.addDynamicRoadObject(2, this.segmentIndex, this.lateralPosition, this.segmentProgress, 0);
            }
        }

        this.isActive = false;
    }

    private void savePreviousState() {
        this.previousSegmentProgress = this.segmentProgress;
        this.previousSegmentIndex = this.segmentIndex;
        this.previousLateralPosition = this.lateralPosition;
        this.previousLap = this.lap;
        this.previousSpeed = this.speed;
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

    final void updateProjectile(int var0) {
        int heldItem2 = this.heldItem;
        if (this.projectileDirection == 0) {
            this.itemRouletteTimer -= var0;
            this.itemRouletteTimer = Math.max(this.itemRouletteTimer, 0);
        }

        if (this.itemRouletteTimer == 0) {
            this.deactivate();
        } else {
            RaceEntity racer;
            if (heldItem2 == 3
                && getSegmentDistance(
                        this.segmentIndex,
                        this.segmentProgress,
                        RacingGame.getRacerById(this.projectileOwnerId).segmentIndex,
                        RacingGame.getRacerById(this.projectileOwnerId).segmentProgress
                    )
                    >= 1024
                && this.projectileTargetId == -1
                && (racer = findHomingTarget(this)) != null) {
                this.projectileTargetId = racer.racerId;
                if (this.segmentIndex < RacingGame.playerRacer.segmentIndex && this.projectileTargetId == RacingGame.playerRacer.racerId) {
                    this.lastUsedItem = RaceEffects.findFreePopupRow();
                    int var3 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                    RaceEffects.showPopup(this.lastUsedItem, var3, 1);
                }
            }

            if (heldItem2 == 6 || heldItem2 == 0 || heldItem2 == 3 || heldItem2 == 11) {
                this.moveProjectile(var0);
            }

            if ((heldItem2 == 0 || heldItem2 == 3) && this.lastUsedItem != -1) {
                if (this.segmentIndex < RacingGame.playerRacer.segmentIndex) {
                    int var4 = this.lateralPosition - RacingGame.playerRacer.lateralPosition;
                    RaceEffects.setPopupX(this.lastUsedItem, var4);
                    return;
                }

                RaceEffects.hidePopup(this.lastUsedItem);
                this.lastUsedItem = -1;
            }
        }
    }

    private void moveProjectile(int var0) {
        int var1 = 0;
        if (this.hitState != 0) {
            this.deactivate();
        } else {
            if (this.heldItem == 0 || this.heldItem == 6) {
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(this.speed, var0) * turnDistanceFactor);
                int headingAngle2 = this.headingAngle;
                var1 = GameEngine.fixedMultiply(GameEngine.cos(this.headingAngle - GameEngine.ANGLE_90), this.distanceThisFrame);
            } else if (this.projectileTargetId == -1) {
                this.speed = 341333;
                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(this.speed, var0) * turnDistanceFactor);
                var1 = 0;
            } else if (this.heldItem == 3 || this.heldItem == 11) {
                RaceEntity racerById = RacingGame.getRacerById(this.projectileTargetId);
                if (this.heldItem == 3) {
                    if (racerById.powerState == 4) {
                        this.deactivate();
                        if (this.projectileDirection == 1) {
                            RacingGame.playerRacer.maybeRearAimTimer = 100 << DeviceConfig.fixedPointShift;
                        }

                        return;
                    }

                    this.speed = 341333;
                    if (this.projectileDirection == 1) {
                        this.speed = 0;
                    }
                } else {
                    this.speed = racerById.speed + RacingGame.kmhToFixedMetersPerSecond(20);
                }

                this.distanceThisFrame = GameEngine.fixedToInt(distanceInTrackUnits(this.speed, var0) * turnDistanceFactor);
                int var4;
                if ((var4 = Math.abs(this.getTrackDistanceTo(racerById))) == 0) {
                    var4 = 1;
                }

                int distanceThisFrame2 = this.distanceThisFrame;
                int var6 = (this.distanceThisFrame << DeviceConfig.fixedPointShift) / var4;
                this.homingLateralRate = racerById.lateralPosition - this.lateralPosition;
                if (var6 == 0) {
                    var6 = 1 << DeviceConfig.fixedPointShift;
                }

                if (var0 == 0) {
                    var1 = 0;
                } else {
                    int homingLateralRate2 = this.homingLateralRate;
                    this.homingLateralRate = (this.homingLateralRate << DeviceConfig.fixedPointShift) / var0;
                    this.homingLateralRate = GameEngine.fixedToInt(this.homingLateralRate * var6);
                    if ((var1 = GameEngine.fixedToInt(this.homingLateralRate * var0)) > 200) {
                        var1 = 200;
                    }

                    if (var1 < -200) {
                        var1 = -200;
                    }
                }
            }

            this.savePreviousState();
            this.lateralPosition += var1;
            if (this.heldItem == 0 || this.heldItem == 6) {
                int var8 = RacingGame.segmentRoadFlags[this.segmentIndex] & 1;
                int var9 = RacingGame.segmentRoadFlags[this.segmentIndex] >> 1 & 1;
                int var10 = -RacingGame.roadHalfWidth + var8 * RacingGame.laneWidth - RacingGame.shoulderWidth;
                int var11 = RacingGame.roadHalfWidth - var9 * RacingGame.laneWidth + RacingGame.shoulderWidth;
                if (this.lateralPosition > var11 || this.lateralPosition < var10) {
                    if (this.heldItem == 6) {
                        this.deactivate();
                        return;
                    }

                    this.setHeading(-this.headingAngle, RacingGame.MAX_HEADING_ANGLE);
                }
            }

            this.advanceAlongTrack(this.distanceThisFrame);
            if (this.heldItem == 3 && this.projectileTargetId != -1) {
                RaceEntity racerById2 = RacingGame.getRacerById(this.projectileTargetId);
                if (this.segmentIndex > racerById2.segmentIndex || this.segmentIndex == racerById2.segmentIndex && this.segmentProgress > racerById2.segmentProgress) {
                    this.segmentIndex = racerById2.segmentIndex;
                    this.segmentProgress = racerById2.segmentProgress;
                }
            }

            if (this.heldItem == 0 || this.heldItem == 6) {
                int previousSegmentIndex2 = this.previousSegmentIndex;
                if (this.previousSegmentIndex != this.segmentIndex) {
                    int var14 = 0;
                    int var15;
                    if (Math.abs(var15 = this.segmentIndex - previousSegmentIndex2) > RacingGame.segmentCount >> 1) {
                        if (var15 > 0) {
                            var15 -= RacingGame.segmentCount;
                        } else {
                            var15 += RacingGame.segmentCount;
                        }
                    }

                    while (previousSegmentIndex2 != this.segmentIndex) {
                        if (var15 > 0) {
                            if (++previousSegmentIndex2 >= RacingGame.segmentCount) {
                                previousSegmentIndex2 = 0;
                            }

                            var14 += RacingGame.segmentCurve[previousSegmentIndex2];
                        } else if (var15 < 0) {
                            if (--previousSegmentIndex2 < 0) {
                                previousSegmentIndex2 = RacingGame.segmentCount;
                            }

                            var14 -= RacingGame.segmentCurve[previousSegmentIndex2];
                        }
                    }

                    this.setHeading(this.headingAngle + var14, RacingGame.MAX_HEADING_ANGLE);
                }
            }

            if (this.heldItem == 3 && this.projectileDirection != 1 && RacingGame.menuAnimationFrame % 2 == 0) {
                RacingGame.addDynamicRoadObject(4, this.segmentIndex, this.lateralPosition, this.segmentProgress, this.heightAboveGround);
            }

            if (this.heldItem == 6 && RacingGame.menuAnimationFrame % 2 == 0) {
                RacingGame.addDynamicRoadObject(5, this.segmentIndex, this.lateralPosition, this.segmentProgress, this.heightAboveGround);
            }
        }
    }

    static RaceEntity spawnProjectile(int var0, RaceEntity racer, int var2, boolean var3) {
        RaceEntity racer2;
        (racer2 = allocateProjectile()).placeAt(racer.lap, racer.segmentIndex, racer.segmentProgress, racer.lateralPosition, racer.distanceThisFrame);
        racer2.hitboxWidths = new int[12];
        racer2.hitboxWidths[0] = 100;
        racer2.hitboxWidths[1] = 97;
        racer2.hitboxWidths[2] = 93;
        racer2.hitboxWidths[3] = 87;
        racer2.hitboxWidths[4] = 82;
        racer2.hitboxWidths[5] = 120;
        racer2.hitboxWidths[6] = 82;
        racer2.hitboxWidths[7] = 87;
        racer2.hitboxWidths[8] = 93;
        racer2.hitboxWidths[9] = 97;
        racer2.hitboxWidths[10] = 100;
        racer2.hitboxWidths[11] = 240;
        racer2.projectileDirection = var2;
        racer2.isActive = true;
        racer2.heldItem = var0;
        racer2.lastUsedItem = -1;
        racer2.projectileOwnerId = racer.racerId;
        racer2.itemRouletteTimer = 40960;
        if (var0 == 6) {
            racer2.spriteId = 35;
            racer2.itemRouletteTimer = 40960;
            racer2.projectileTargetId = -1;
            if (racer.entityKind == 0) {
                racer2.setHeading(racer.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                racer2.setHeading(RacingGame.segmentCurve[racer2.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            racer2.speed = 341333;
            racer2.heightAboveGround = 0;
        } else if (var0 == 0) {
            racer2.spriteId = 33;
            racer2.itemRouletteTimer = 20480;
            racer2.projectileTargetId = -1;
            if (racer2.segmentIndex < RacingGame.playerRacer.segmentIndex && RacingGame.playerRacer.segmentIndex - racer2.segmentIndex < 15) {
                racer2.lastUsedItem = RaceEffects.findFreePopupRow();
                int var5 = racer2.lateralPosition - RacingGame.playerRacer.lateralPosition;
                RaceEffects.showPopup(racer2.lastUsedItem, var5, 0);
            }

            if (racer.entityKind == 0) {
                racer2.setHeading(racer.headingAngle, RacingGame.MAX_HEADING_ANGLE);
            } else {
                racer2.setHeading(RacingGame.segmentCurve[racer2.segmentIndex], RacingGame.MAX_HEADING_ANGLE);
            }

            racer2.speed = 341333;
            racer2.heightAboveGround = 0;
        } else if (var0 == 3) {
            RaceEntity racer3 = null;
            if (var2 == 1) {
                racer3 = getRacerAtPosition(racer.getRankBehind());
            }

            if (RacingGame.selectedEventCategory == 6) {
                racer3 = RacingGame.racers[0].entityKind == 0 ? RacingGame.racers[1] : RacingGame.racers[0];
            }

            if (racer3 != null) {
                if (racer3 == RacingGame.playerRacer) {
                    int var7 = racer2.segmentIndex - 10;
                    racer2.segmentIndex = var7 < 0 ? 0 : var7;
                }

                racer3.lockOnMarker.start(30, 3, 1000, -1);
                racer3.isLockedOnByHoming = true;
            }

            racer2.projectileTargetId = racer3 == null ? -1 : racer3.racerId;
            racer2.spriteId = 34;
            racer2.heightAboveGround = 150;
        }

        return racer2;
    }

    private static RaceEntity allocateProjectile() {
        RaceEntity[] itemProjectiles = RacingGame.itemProjectiles;

        for (int var1 = 0; var1 < itemProjectiles.length; var1++) {
            if (!itemProjectiles[var1].isActive) {
                return itemProjectiles[var1];
            }
        }

        return itemProjectiles[0];
    }

    private void updateAiRubberBand() {
        if (this.isActive
            && !this.isWallCrashed
            && !this.isRespawning
            && !this.isFallingOffTrack
            && this.hitState != 16384
            && this.heightAboveGround <= 0
            && this.jumpType == 0) {
            if (this.avoidDirection != -1) {
                this.targetSpeed = this.speed;
            }

            RaceEntity playerRacer = RacingGame.playerRacer;
            RaceEntity[] racers = RacingGame.racers;
            if (!playerRacer.isAimingBackward) {
                int topSpeed = playerRacer.getTopSpeed();
                int topSpeed2 = playerRacer.getTopSpeed();
                int speed2 = playerRacer.speed;
                if (playerRacer.speed > topSpeed) {
                    speed2 = topSpeed;
                }

                int trackDistanceTo = this.getTrackDistanceTo(playerRacer);
                int var6 = GameEngine.FIXED_ONE * (racers.length - this.racePosition) / racers.length;
                speed2 = RacingGame.lerpFixed(speed2 * 2 / 3, speed2, var6);
                int var7 = RacingGame.lerpFixed(-2, 8, GameEngine.FIXED_ONE * RacingGame.aiDifficultyPercent / 100);
                byte var8 = 0;
                if (playerRacer.isWallCrashed || playerRacer.speed > playerRacer.targetSpeed) {
                    var8 = 10;
                }

                short var9 = RacingGame.menuSelections[18];
                int var10 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * RacingGame.segmentCount + playerRacer.segmentIndex;
                byte var11 = 0;
                if (var10 <= 20) {
                    var11 = 0;
                } else if (var10 <= RacingGame.totalSegments * 1 / 3) {
                    var11 = 1;
                } else if (var10 <= RacingGame.totalSegments * 2 / 3) {
                    var11 = 2;
                } else {
                    var11 = 3;
                }

                if (playerRacer.lap - 1 < 0) {
                    var11 = 0;
                }

                byte var12 = 0;
                if (var11 == 3) {
                    var12 = 0;
                } else if (var11 == 2) {
                    var12 = 1;
                } else {
                    var12 = 3;
                }

                if (playerRacer.racePosition <= var12) {
                    if (this.racePosition > playerRacer.racePosition) {
                        this.aiPaceMode = 4;
                        if (trackDistanceTo < -8192) {
                            this.aiPaceMode = 3;
                            if (trackDistanceTo < -6144 && playerRacer.segmentIndex > 6 && this.racePosition == playerRacer.racePosition + 1) {
                                this.segmentIndex = playerRacer.segmentIndex - 4;
                                this.lap = playerRacer.lap;
                            }
                        }
                    } else {
                        switch (var9) {
                            case 0:
                            case 1:
                                this.aiPaceMode = 2;
                                break;
                            case 2:
                                this.aiPaceMode = 4;
                        }
                    }
                }

                boolean var13;
                if ((var13 = trackDistanceTo < -1024 * RacingGame.segmentCount / 2) && playerRacer.segmentIndex > 6) {
                    this.segmentIndex = playerRacer.segmentIndex - 4;
                    this.lap = playerRacer.lap;
                }

                if (var11 == 3) {
                    label152: {
                        switch (var9) {
                            case 0:
                                if (this.racePosition <= playerRacer.racePosition) {
                                    this.aiPaceMode = 2;
                                    break label152;
                                }

                                if (this.aiPaceMode != 3) {
                                    break label152;
                                }
                                break;
                            case 1:
                                if (this.racePosition <= playerRacer.racePosition) {
                                    this.aiPaceMode = 4;
                                    break label152;
                                }

                                if (this.aiPaceMode != 3) {
                                    break label152;
                                }
                                break;
                            case 2:
                                if (this.racePosition > playerRacer.racePosition) {
                                    this.aiPaceMode = 3;
                                    break label152;
                                }
                                break;
                            default:
                                break label152;
                        }

                        this.aiPaceMode = 4;
                    }

                    if (RacingGame.segmentCount - playerRacer.segmentIndex <= 50 && this.aiPaceMode == 3) {
                        this.aiPaceMode = 4;
                    }
                }

                if (this.isBehindPlayer() && playerRacer.isAimingBackward) {
                    this.aiPaceMode = 2;
                }

                switch (this.aiPaceMode) {
                    case 1:
                        int var14 = RacingGame.lerpFixed(90, 100, var6);
                        this.targetSpeed = speed2 * var14 / 100;
                        if (this.targetSpeed <= topSpeed2 * 20 / 100) {
                            this.targetSpeed = topSpeed2 * 20 / 100;
                        }

                        this.throttleMode = 2;
                        return;
                    case 2:
                        int var15 = RacingGame.lerpFixed(85, 90, var6) + var7;
                        this.targetSpeed = speed2 * (var15 - var8) / 100;
                        if (this.targetSpeed < aiSlowMinSpeed / 2) {
                            this.targetSpeed = aiSlowMinSpeed / 2;
                        }

                        this.throttleMode = 2;
                        this.speed = this.targetSpeed;
                        return;
                    case 3:
                        if (!playerRacer.isWallCrashed) {
                            if (trackDistanceTo > 1024) {
                                int var16 = RacingGame.lerpFixed(95, 100, var6) + var7;
                                this.targetSpeed = speed2 * (var16 - var8) / 100;
                            } else {
                                int var17 = RacingGame.lerpFixed(100, 105, var6) + var7;
                                this.targetSpeed = speed2 * (var17 - var8) / 100;
                            }
                        } else {
                            this.targetSpeed = topSpeed2;
                        }

                        if (this.targetSpeed < aiCatchUpMinSpeed) {
                            this.targetSpeed = aiCatchUpMinSpeed;
                        }

                        if (this.targetSpeed < topSpeed2) {
                            this.targetSpeed = topSpeed2;
                        }

                        this.throttleMode = 2;
                        this.speed = this.targetSpeed;
                        if (trackDistanceTo > 0 || this.racePosition < playerRacer.racePosition) {
                            this.aiPaceMode = 2;
                            this.targetSpeed >>= 1;
                            return;
                        }
                        break;
                    case 4:
                        this.throttleMode = 2;
                        int var18 = RacingGame.lerpFixed(95, 100, var6) + var7;
                        this.targetSpeed = speed2 * (var18 - var8) / 100;
                        if (this.targetSpeed < aiFastMinSpeed) {
                            this.targetSpeed = aiFastMinSpeed;
                        }

                        if (this.targetSpeed > topSpeed2) {
                            this.targetSpeed = topSpeed2;
                        }
                }
            }
        }
    }

    final int getTrackDistanceTo(RaceEntity racer) {
        return getTrackDistance(this.lap, this.segmentIndex, this.segmentProgress, racer.lap, racer.segmentIndex, racer.segmentProgress);
    }

    private static int getTrackDistance(int var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (var0 - var3) * RacingGame.segmentCount;
        int var7 = var1 - var4;
        int var8;
        return ((var8 = var6 + var7) << 10) + var2 - var5;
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

    private static RaceEntity findHomingTarget(RaceEntity racer) {
        for (int i = RacingGame.getRacerById(racer.projectileOwnerId).racePosition - 1; i >= 0; i--) {
            if (RacingGame.racers[i].segmentIndex - racer.segmentIndex >= 0) {
                int var2;
                if (Math.abs(var2 = RacingGame.racers[i].lateralPosition - racer.lateralPosition) == 0) {
                    return RacingGame.racers[i];
                }

                return RacingGame.racers[i];
            }
        }

        return null;
    }

    final int getRankAhead() {
        return this.racePosition <= 0 ? -1 : this.racePosition - 1;
    }

    final int getRankBehind() {
        return this.racePosition >= RacingGame.racers.length + 1 ? -1 : this.racePosition + 1;
    }

    private boolean isBehindPlayer() {
        return this.racePosition > RacingGame.playerRacer.racePosition;
    }

    private void takeLaneCommand() {
        if (RacingGame.hasItemBoxInView) {
            this.aiTargetLateral = -1;

            for (int var0 = 0; var0 < RacingGame.itemBoxLaneTargets.length; var0++) {
                if (RacingGame.itemBoxLaneTargets[var0] != -99999) {
                    if (RacingGame.itemBoxLaneTargets[var0] != -9999) {
                        this.aiTargetLateral = RacingGame.itemBoxLaneTargets[var0];
                    }

                    RacingGame.itemBoxLaneTargets[var0] = -99999;
                    return;
                }
            }
        }
    }

    private void updateAi(int var0) {
        if (this.isActive) {
            if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep > 6) {
                if (RacingGame.playerRacer.isAimingBackward) {
                    RacingGame.playerRacer.maybeRearAimTimer = 100 << DeviceConfig.fixedPointShift;
                    RacingGame.playerRacer.isAimingBackward = false;
                }

                this.isActive = false;
            } else {
                if ((RacingGame.playerRacer.isAimingBackward || RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep == 6)
                    && this.racerId == RacingGame.playerRacer.rearAimTargetId) {
                    this.previousSegmentIndex = this.segmentIndex = (RacingGame.segmentCount + RacingGame.playerRacer.segmentIndex - 3)
                        % RacingGame.segmentCount;
                    this.speed = RacingGame.playerRacer.speed;
                    if (RacingGame.playerRacer.segmentIndex - 3 >= 0) {
                        this.previousLap = this.lap = RacingGame.playerRacer.lap;
                    }

                    this.segmentProgress = RacingGame.playerRacer.segmentProgress + 512;
                    this.lateralPosition = 0;
                }

                if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep >= 4 && !RacingGame.playerRacer.isAimingBackward) {
                    this.segmentIndex = (RacingGame.playerRacer.segmentIndex + 6) % RacingGame.segmentCount;
                    this.segmentProgress = RacingGame.playerRacer.segmentProgress;
                    this.lateralPosition = RacingGame.playerRacer.lateralPosition;
                }

                if (this.isFallingOffTrack) {
                    this.fallFrameCounter++;
                    if (this.fallFrameCounter == 20) {
                        int segmentIndex2 = this.segmentIndex;

                        while (RacingGame.segmentRoadsideImage[(++segmentIndex2 << 1) + 1] == 6) {
                        }

                        this.segmentIndex = segmentIndex2;
                        this.speed = 0;
                        this.targetSpeed = 0;
                        this.headingAngle = 0;
                        this.lateralPosition = this.respawnValue;
                        this.aiPaceMode = 1;
                        this.isFallingOffTrack = false;
                        this.resetPowerUps();
                        this.isRespawning = true;
                    }
                }

                if (RacingGame.isRaceFinished) {
                    this.speed = this.targetSpeed = RacingGame.playerRacer.speed;
                    this.updatePhysics(var0);
                } else if (this.isWallCrashed) {
                    this.updatePhysics(var0);
                } else {
                    while (this.currentGear < this.gearTopSpeeds.length - 1 && this.speed >= this.gearTopSpeeds[this.currentGear]) {
                        this.currentGear++;
                    }

                    while (this.currentGear > 1 && this.speed < this.gearTopSpeeds[this.currentGear - 1]) {
                        this.currentGear--;
                    }

                    int var2 = this.computeSurfaceTopSpeed();
                    this.targetSpeed = this.aiTopSpeedPercent * var2 / 100;
                    this.updateAiRubberBand();
                    this.maybeIsBlockedByPlayer = false;
                    this.updateAvoidance(100);
                    this.updatePhysics(var0);
                    if (!this.isRespawning) {
                        if (this.aiTargetLateral != -1) {
                            int var3 = 25 * this.speed / this.getTopSpeed() << 2;
                            if (this.lateralPosition < this.aiTargetLateral) {
                                this.lateralPosition = Math.min(this.aiTargetLateral, this.lateralPosition + var3);
                                return;
                            }

                            if (this.lateralPosition > this.aiTargetLateral) {
                                this.lateralPosition = Math.max(this.aiTargetLateral, this.lateralPosition - var3);
                                return;
                            }
                        } else {
                            this.takeLaneCommand();
                        }

                        if (!this.maybeIsBlockedByPlayer) {
                            if (!this.maybeIsCuttingCorner
                                && RacingGame.segmentCurve[this.segmentIndex] != 0
                                && RacingGame.segmentCurve[RacingGame.previousSegment(this.segmentIndex)] == 0) {
                                this.maybeIsCuttingCorner = GameEngine.randomRange(0, 100) < 10;
                            } else if (this.maybeIsCuttingCorner
                                && RacingGame.segmentCurve[this.segmentIndex] == 0
                                && RacingGame.segmentCurve[RacingGame.previousSegment(this.segmentIndex)] != 0) {
                                this.maybeIsCuttingCorner = false;
                            } else if (this.maybeIsCuttingCorner) {
                                int var4 = 25 * this.speed / this.getTopSpeed();
                                int var5 = this.hitboxWidths[5];
                                if (RacingGame.segmentCurve[this.segmentIndex] > 0) {
                                    int rightRoadEdge = RacingGame.getRightRoadEdge(this.segmentIndex) - (var5 << 1);
                                    int var7 = RacingGame.roadHalfWidth - (var5 << 1);
                                    rightRoadEdge = rightRoadEdge < var7 ? rightRoadEdge : var7;
                                    if (this.lateralPosition < rightRoadEdge) {
                                        this.lateralPosition += var4 << 1;
                                    }
                                } else if (RacingGame.segmentCurve[this.segmentIndex] < 0) {
                                    int leftRoadEdge = RacingGame.getLeftRoadEdge(this.segmentIndex) + (var5 << 1);
                                    int var9 = -RacingGame.roadHalfWidth + (var5 << 1);
                                    leftRoadEdge = leftRoadEdge > var9 ? leftRoadEdge : var9;
                                    if (this.lateralPosition > leftRoadEdge) {
                                        this.lateralPosition -= var4 << 1;
                                    }
                                }
                            }

                            int roadLeftLimit = this.getRoadLeftLimit() + 100;
                            int roadRightLimit = this.getRoadRightLimit() - 100;
                            if (this.lateralPosition < roadLeftLimit) {
                                this.lateralPosition = roadLeftLimit;
                            }

                            if (this.lateralPosition > roadRightLimit) {
                                this.lateralPosition = roadRightLimit;
                            }
                        }
                    }
                }
            }
        }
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
                upshiftTimer = 0;
                return;
            }

            upshiftTimer = -1;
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

        previousSteerLean = steerLean;
        steerLean = 0;
        int var2;
        if ((var2 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> DeviceConfig.angleShift == 0) {
            if (var0 < 0) {
                var0 = -RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }

            if (var0 > 0) {
                var0 = RacingGame.STRAIGHT_STEER_MIN_NUDGE;
            }
        }

        int var3;
        if (Math.abs((var3 = RacingGame.segmentCurve[this.segmentIndex]) * 360 >> DeviceConfig.angleShift) < RacingGame.SHARP_CURVE_ANGLE) {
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
            hitAnimFrame++;
        } else {
            label148: {
                if (this.hitState == 512) {
                    hitAnimFrame++;
                    if (hitAnimFrame <= spinAnimFrameCount) {
                        break label148;
                    }
                } else if (this.hitState == 16384 || this.powerState == 1 || this.hitState == 1024 || this.hitState == 2048 || this.hitState == 4096) {
                    hitAnimFrame++;
                    int[] ints = null;
                    if (this == RacingGame.playerRacer) {
                        ints = playerHitSpinFrames;
                    } else {
                        ints = aiHitSpinFrames;
                    }

                    if (hitAnimFrame < ints.length) {
                        break label148;
                    }

                    this.hitStateTimer = 10;
                }

                hitAnimFrame = 0;
            }
        }

        if (var0 <= -RacingGame.STEER_ANGLE_LIMIT) {
            steerLean = -4;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
            steerLean = -3;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
            steerLean = -2;
        } else if (var0 <= -RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
            steerLean = -1;
        } else if (var0 >= RacingGame.STEER_ANGLE_LIMIT) {
            steerLean = 4;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_MID_SPEED) {
            steerLean = 3;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_LIMIT_HIGH_SPEED) {
            steerLean = 2;
        } else if (var0 >= RacingGame.STRAIGHT_STEER_MIN_NUDGE) {
            steerLean = 1;
        }

        switch (this.driftDirection) {
            case -1:
                steerLean = -4;
                break;
            case 1:
                steerLean = 4;
                break;
            default:
                if (Math.abs(steerLean) < 2) {
                    steerLean = this.steerInput;
                }
        }

        if (steerLean < previousSteerLean) {
            steerLean = previousSteerLean - 1;
        } else if (steerLean > previousSteerLean) {
            steerLean = previousSteerLean + 1;
        }

        byte var5 = 3;
        if (this.driftDirection != 0) {
            var5 = 4;
        }

        if (steerLean > var5) {
            steerLean = var5;
        }

        if (steerLean < -var5) {
            steerLean = -var5;
        }

        if (this.isDriftRecovering) {
            if (RacingGame.postDriftLeanFrame < 4) {
                steerLean = RacingGame.postDriftLeanDirection * 3;
                return;
            }

            if (RacingGame.postDriftLeanFrame < 8) {
                steerLean = RacingGame.postDriftLeanDirection * 2;
                return;
            }

            if (RacingGame.postDriftLeanFrame < 12) {
                steerLean = RacingGame.postDriftLeanDirection;
                return;
            }

            if (RacingGame.postDriftLeanFrame > 16) {
                steerLean = 0;
            }
        }
    }

    private void startDrift(int var0) {
        if (this.driftDirection == 0) {
            this.driftDirection = var0;
            this.isDriftEntering = true;
            RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_DEFAULT;
            this.isDriftEndRequested = false;
            this.isDriftRecovering = false;
            driftSlipAngle = Math.abs(this.headingAngle - this.bodyAngle);
            this.computeDriftTimeBudget();
            if (!RacingGame.isRaceFinished && this.powerState != 32) {
                RacingGame.playSoundWithPriority(1, 19, false, 7);
            }
        }
    }

    private void computeDriftTimeBudget() {
        int var0 = RacerTuning.DRIFT_TIME_HIGH_SPEED;
        int var1 = RacerTuning.DRIFT_TIME_LOW_SPEED;
        int var2 = RacerTuning.DRIFT_TIME_AT_HIGH_SPEED;
        int var3 = RacerTuning.DRIFT_TIME_AT_LOW_SPEED;
        if (this.speed <= var1) {
            maybeDriftTimeBudget = var3;
        } else if (this.speed >= var0) {
            maybeDriftTimeBudget = var2;
        } else {
            maybeDriftTimeBudget = var3 + (this.speed - var1) * (var2 - var3) / (var0 - var1);
        }
    }

    private void readInput(int var0) {
        boolean keyHeld = GameEngine.isKeyHeld(16);
        boolean keyHeld2 = GameEngine.isKeyHeld(3) || GameEngine.isKeyHeld(10);
        boolean keyHeld3 = GameEngine.isKeyHeld(4) || GameEngine.isKeyHeld(12);
        if (this.controlLockTimer > 0 || RacingGame.isRaceFinished) {
            keyHeld = false;
            keyHeld3 = false;
            keyHeld2 = false;
        }

        if (this.powerState == 256) {
            boolean var4 = keyHeld2;
            keyHeld2 = keyHeld3;
            keyHeld3 = var4;
        }

        if (!keyHeld2 && !keyHeld3) {
            this.steeringSmoothed = RacingGame.lerpFixed(this.steeringSmoothed, 0, var0 << 2);
            this.steerHeldTime = 0;
            this.steerInput = 0;
        }

        if (!this.isFallingOffTrack) {
            if ((keyHeld2 || keyHeld3) && this.speed > RacerTuning.MIN_STEER_SPEED) {
                if (keyHeld2) {
                    this.steerInput = -1;
                    if (steerHoldTime <= 0) {
                        steerHoldTime -= var0;
                    } else {
                        steerHoldTime = 0;
                    }

                    this.steeringSmoothed = RacingGame.lerpFixed(this.steeringSmoothed, -RacingGame.STEERING_SMOOTH_LIMIT, var0 << 3);
                } else if (keyHeld3) {
                    this.steerInput = 1;
                    if (steerHoldTime >= 0) {
                        steerHoldTime += var0;
                    } else {
                        steerHoldTime = 0;
                    }

                    this.steeringSmoothed = RacingGame.lerpFixed(this.steeringSmoothed, RacingGame.STEERING_SMOOTH_LIMIT, var0 << 3);
                }

                this.checkDriftStart(var0);
            } else {
                steerHoldTime = 0;
            }

            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                boolean var5 = false;
                if (RacingGame.selectedEventCategory == 6 && RacingGame.tutorialStep != 6) {
                    var5 = true;
                }

                RaceEntity racer;
                boolean var7 = (racer = getRacerAtPosition(RacingGame.playerRacer.getRankBehind())) != null && racer.isActive;
                if (!var5 && var7 && this.rearAimTargetId == -1 && this.trailingItemKind == 4 && this.racePosition != RacingGame.racers.length - 1) {
                    RacingGame.playerRacer.isAimingBackward = true;
                    RacingGame.playerRacer.maybeRearAimFlag = false;
                    RacingGame.maybeBoostCameraLag = 0;
                    RacingGame.playerRacer.rearAimTargetId = racer.racerId;
                }
            }

            if ((keyHeld || RacingGame.isStopAndGoPenaltyActive) && !RacingGame.playerRacer.isAimingBackward && this.heightAboveGround <= 0) {
                lastBrakeTimeMs = System.currentTimeMillis();
                brakeHeldTime += var0;
                if (this.throttleMode != 1) {
                    skidMarkTimer = RacerTuning.BRAKE_SKID_TIME;
                    this.throttleMode = 1;
                    if (GameEngine.isKeyJustPressed(16)) {
                        RacingGame.playSoundWithPriority(1, 18, false, 0);
                    }
                }

                if (this.speed <= RacingGame.MIN_PLAYER_SPEED) {
                    this.isDriftEndRequested = true;
                }
            } else {
                brakeHeldTime = 0;
                if (GameEngine.isKeyJustPressed(6)) {
                    int gearShiftSpeed = this.getGearShiftSpeed(this.currentGear, true);
                    boolean var9 = false;
                    if (this.jumpType == 0 && this.powerState != 32) {
                        this.jumpType = 5;
                    }

                    if (this.speed >= gearShiftSpeed && this.currentGear < this.gearTopSpeeds.length - 1) {
                        this.currentGear++;
                    }
                }
            }
        } else {
            steerHoldTime = 0;
        }

        if (RacingGame.startBoostCharge > 0) {
            RacingGame.startBoostCharge -= var0;
            if (RacingGame.startBoostCharge < 0) {
                RacingGame.startBoostCharge = 0;
            }
        }
    }

    private void checkDriftStart(int var0) {
        this.steerHeldTime += var0;
        if (this.isOnGround() && RacingGame.isSharpCurveAhead && this.steerHeldTime > driftStartDelay && this.speed >= this.driftMinSpeed) {
            int var1 = RacingGame.segmentCurve[this.segmentIndex] > 0 ? -1 : (RacingGame.segmentCurve[this.segmentIndex] < 0 ? 1 : 0);
            if (this.steerInput < 0 && var1 > 0) {
                return;
            }

            if (this.steerInput > 0 && var1 < 0) {
                return;
            }

            if (var1 != 0) {
                this.startDrift(this.steerInput < 0 ? -1 : 1);
            }
        }
    }

    private void updatePlayer(int var0) {
        updateScreenEffect(var0);
        this.controlLockTimer = decrementClamped(this.controlLockTimer, var0);
        if (timedOverlayRemaining > 0) {
            timedOverlayRemaining -= var0;
        }

        if (RacingGame.isRaceFinished) {
            int var1 = this.headingAngle - this.bodyAngle;
            this.bodyAngle += var1 >> 1;
            switch (RacingGame.getRaceEventType(RacingGame.currentRaceIndex)) {
                case 0:
                    this.targetSpeed = this.gearTopSpeeds[3];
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
                    this.targetSpeed = 0;
                case 5:
                case 6:
            }

            this.headingAngle = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = getRoadCenterLateral() - this.lateralPosition;
            this.headingAngle = this.headingAngle * roadCenterLateral / RacingGame.roadHalfWidth;
            this.updatePhysics(var0);
            if (RacingGame.getRaceEventType(RacingGame.currentRaceIndex) != 10) {
                RacingGame.updateCameraFollow(var0);
                this.updateSteerLean();
            }

            resetDustPuffs();
            this.updateGear();
        } else {
            boolean var3 = false;
            boolean var4 = false;
            this.updateGear();
            if (!this.isWallCrashed) {
                this.throttleMode = 2;
                this.readInput(var0);
                if (this.isOnGround()) {
                    switch (this.throttleMode) {
                        case 0:
                        case 3:
                            this.targetSpeed = 0;
                            break;
                        case 1:
                            this.targetSpeed = 0;
                            break;
                        case 2:
                        case 4:
                            this.targetSpeed = this.computeSurfaceTopSpeed();
                            if (this.driftDirection != 0 && this.targetSpeed < this.speed) {
                                this.targetSpeed = this.speed;
                            }
                    }
                } else {
                    this.targetSpeed = this.speed;
                }
            } else {
                this.targetSpeed = 0;
            }

            this.updateSteeringAndDrift(var0);
            this.updatePhysics(var0);
            if (this.hasJustLanded) {
                this.controlLockTimer = RacerTuning.LANDING_CONTROL_LOCK_TIME;
                RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_HEAVY, 0, 2, 1);
            }

            if (skidMarkTimer > 0) {
                skidMarkTimer -= var0;
            }

            if (this.driftDirection != 0 && (this.isDriftEndRequested || this.isWallCrashed)) {
                RacingGame.postDriftLeanDirection = this.driftDirection;
                this.driftDirection = 0;
                this.isDriftEntering = false;
                this.isDriftEndRequested = false;
                this.isDriftRecovering = true;
                RacingGame.postDriftLeanFrame = 0;
                this.steerHeldTime = 0;
            }

            if (this.isDriftRecovering) {
                RacingGame.postDriftLeanFrame++;
                this.bodyAngle = this.bodyAngle + (RacingGame.segmentCurve[this.segmentIndex] - this.bodyAngle >> 2);
                this.headingAngle = this.headingAngle + (RacingGame.segmentCurve[this.segmentIndex] - this.headingAngle >> 2);
                this.targetSpeed += 10;
                this.speed = this.targetSpeed;
                if (RacingGame.postDriftLeanFrame > 16) {
                    this.bodyAngle = this.headingAngle = RacingGame.segmentCurve[this.segmentIndex];
                    if (steerLean == 0) {
                        this.isDriftRecovering = false;
                    }
                }
            }

            this.updateDustEmission(var0);
            if (this.offRoadState != 0 && this.offRoadState != 3 && RacingGame.screenShakeTimer <= 0 && this.speed > 0 && this.getRoughSurfaceLevel() != 0) {
                RacingGame.startScreenShake(RacingGame.SHAKE_DURATION_LIGHT, 0, 1, 1);
            }
        }
    }

    private int getSurfaceType(int var0, boolean var1) {
        if (var0 >= RacingGame.segmentCount) {
            var0 -= RacingGame.segmentCount;
        }

        int var2 = RacingGame.segmentRoadsideImage[(var0 << 1) + 1];
        if (var1 && this.offRoadState != 0 && this.offRoadState != 3) {
            var2 = RacingGame.getRoadPaletteValue(this.offRoadSide, var0, 12);
        }

        return var2;
    }

    private static int decrementClamped(int var0, int var1) {
        if (var0 > 0 && (var0 -= var1) <= 0) {
            var0 = 0;
        }

        return var0;
    }

    private static int applySteeringAssistGain(int var0, int var1) {
        int var2 = RacingGame.MIN_PLAYER_SPEED;
        int var3 = RacingGame.STEER_GAIN_MID_SPEED;
        int var4 = RacingGame.STEER_GAIN_HIGH_SPEED;
        int var5 = RacingGame.STEERING_ASSIST_GAIN;
        int var6 = RacingGame.STEERING_ASSIST_GAIN;
        int var7 = var5;
        int var8;
        if (var1 < var2) {
            var8 = var5;
        } else if (var1 < var3) {
            var8 = lerpByRange(var1, var2, var3, var5, var6);
        } else if (var1 >= var4) {
            var8 = var7;
        } else {
            var8 = lerpByRange(var1, var3, var4, var6, var7);
        }

        return GameEngine.fixedToInt(var0 * var8);
    }

    private static int applySteeringGain(int var0, int var1) {
        int var2 = RacingGame.MIN_PLAYER_SPEED;
        int var3 = RacingGame.STEER_GAIN_MID_SPEED;
        int var4 = RacingGame.STEER_GAIN_HIGH_SPEED;
        int var5 = RacingGame.STEERING_GAIN;
        int var6 = RacingGame.STEERING_GAIN;
        int var7 = var5;
        int var8 = 0;
        if (var1 < var2) {
            var8 = var5;
        } else if (var1 < var3) {
            var8 = lerpByRange(var1, var2, var3, var5, var6);
        } else if (var1 >= var4) {
            var8 = var7;
        } else {
            var8 = lerpByRange(var1, var3, var4, var6, var7);
        }

        return GameEngine.fixedToInt(var0 * var8);
    }

    private void updateSteeringAndDrift(int var0) {
        int var1 = this.computeSteeringRate(var0);
        if (this.driftDirection != 0) {
            var1 <<= 1;
        }

        int var2 = this.steerInput * var1;
        if (steerAssistState != 1 && steerAssistState != -1) {
            if (Math.abs(steerAssistAngle) == 1) {
                steerAssistAngle = 0;
            } else {
                steerAssistAngle >>= 1;
            }

            steerAssistState = -3;
            isSteerAssistActive = false;
        } else {
            steerAssistAngle = applySteeringAssistGain(var2, this.speed);
            if (Math.abs(steerAssistState) == 1) {
                if (this.steerInput != steerAssistState) {
                    steerAssistAngle = 0;
                    steerAssistState = -2;
                }
            } else if (steerAssistState != -2) {
                steerAssistState = this.steerInput;
            }

            isSteerAssistActive = true;
        }

        if (previousSteerAssistAngle != steerAssistAngle) {
            previousSteerAssistAngle = steerAssistAngle;
        }

        if (this.driftDirection == 0) {
            this.updateTurnFactors(0);
            if (var2 == 0 || this.speed == 0) {
                int var3 = this.headingAngle - this.bodyAngle;
                this.setBodyAngle(this.bodyAngle + (var3 >> 1), RacingGame.MAX_HEADING_ANGLE);
                return;
            }

            var2 = applySteeringGain(var2, this.speed);
            if (this.steerInput == steerAssistState) {
                var2 += previousSteerAssistAngle;
            }

            this.setHeading(this.headingAngle + var2, RacingGame.MAX_HEADING_ANGLE);
            this.setBodyAngle(this.bodyAngle + var2, RacingGame.MAX_HEADING_ANGLE);
        } else {
            maybeDriftTimeBudget -= var0;
            int var4 = (this.segmentIndex + 3) % RacingGame.segmentCount;
            int var5 = (this.segmentIndex + 4) % RacingGame.segmentCount;
            int var6 = (this.segmentIndex + 5) % RacingGame.segmentCount;
            int var7;
            int var8 = (var7 = RacingGame.segmentCurve[var4]) * 360 >> DeviceConfig.angleShift;
            int var9;
            int var10 = (var9 = RacingGame.segmentCurve[var5]) * 360 >> DeviceConfig.angleShift;
            int var11;
            int var12 = (var11 = RacingGame.segmentCurve[var6]) * 360 >> DeviceConfig.angleShift;
            if (Math.abs(var8) < 2 && Math.abs(var10) < 2 && Math.abs(var12) < 2) {
                this.boostTimer = 4096;
                this.isDriftEndRequested = true;
            }

            int var13 = 0;
            if (var2 != 0) {
                int var14 = 0;
                if (this.driftDirection == -1 && var2 < 0 || this.driftDirection == 1 && var2 > 0) {
                    var14 = RacerTuning.DRIFT_SLIP_GAIN_STEER_INTO;
                } else {
                    var14 = RacerTuning.DRIFT_SLIP_GAIN_NEUTRAL_OR_COUNTER;
                }

                if (this.driftDirection == -1) {
                    var14 = -var14;
                }

                var13 = GameEngine.fixedToInt(var2 * var14);
                driftSlipAngle += var13;
                int var15 = 0;
                int var16 = 0;
                int var17 = 0;
                int var18 = 0;
                var17 = RacerTuning.DRIFT_STEER_GAIN_LOW_SPEED_KMH;
                var18 = RacerTuning.DRIFT_STEER_GAIN_HIGH_SPEED_KMH;
                var15 = RacerTuning.DRIFT_STEER_GAIN_AT_HIGH_SPEED;
                var16 = RacerTuning.DRIFT_STEER_GAIN_AT_LOW_SPEED;
                int var19 = lerpByRange(this.speed, var17, var18, var16, var15);
                var2 = GameEngine.fixedToInt(var2 * var19);
                this.headingAngle += var2;
                if (Math.abs(this.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
                    int var20 = this.headingAngle - this.bodyAngle;
                    this.headingAngle = this.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
                    this.bodyAngle = this.headingAngle - var20;
                }
            }

            int var21 = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int var22 = 60 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int var23 = GameEngine.FIXED_ONE / 10;
            int var24 = GameEngine.FIXED_ONE / 2;
            int var25 = lerpByRange(driftSlipAngle, var21, var22, var23, var24);
            int var26 = RacerTuning.SLIP_SPEED_RANGE_LOW;
            int var27 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
            int var28 = RacerTuning.SLIP_SPEED_RANGE_LOW;
            int var29 = RacerTuning.SLIP_SPEED_RANGE_HIGH;
            int var30;
            int var31;
            int var32;
            int var33;
            if (this.isDriftEntering) {
                var33 = 0;
                var30 = GameEngine.fixedToInt(var1 * RacerTuning.DRIFT_ENTRY_YAW_GAIN_AT_HIGH_SPEED);
                var31 = var1 * 1;
                var32 = var1 * 7 / 5;
            } else {
                var33 = -var1 * 1 / 5;
                var30 = -var1 * 1 / 10;
                var31 = GameEngine.fixedToInt(var1 * RacerTuning.DRIFT_YAW_GAIN_AT_HIGH_SPEED);
                var32 = GameEngine.fixedToInt(var1 * RacerTuning.DRIFT_YAW_GAIN_AT_LOW_SPEED);
            }

            int var34 = lerpByRange(this.speed, var26, var27, var33, var30);
            driftSlipAngle += var34;
            int var35 = GameEngine.fixedToInt(lerpByRange(this.speed, var28, var29, var32, var31) * var25);
            if (this.driftDirection == -1) {
                this.headingAngle -= var35;
            } else {
                this.headingAngle += var35;
            }

            if (this.isDriftEntering && var34 == 0) {
                this.isDriftEntering = false;
            }

            int var36 = RacerTuning.MAX_DRIFT_SLIP_ANGLE;
            if (driftSlipAngle <= 0) {
                driftSlipAngle = 0;
                this.boostTimer = 4096;
            } else if (driftSlipAngle > var36) {
                driftSlipAngle = var36;
                this.isDriftEntering = false;
            }

            if (this.driftDirection == -1) {
                this.bodyAngle = this.headingAngle - driftSlipAngle;
            } else {
                this.bodyAngle = this.headingAngle + driftSlipAngle;
            }
        }

        int var37 = this.bodyAngle - this.headingAngle;
        if (Math.abs(this.headingAngle) > RacingGame.MAX_HEADING_ANGLE) {
            this.headingAngle = this.headingAngle > 0 ? RacingGame.MAX_HEADING_ANGLE : -RacingGame.MAX_HEADING_ANGLE;
            this.bodyAngle = this.headingAngle + var37;
        }
    }

    private static int lerpByRange(int var0, int var1, int var2, int var3, int var4) {
        if (var0 <= var1) {
            return var3;
        } else {
            return var0 >= var2 ? var4 : var3 + (var0 - var1) * (var4 - var3) / (var2 - var1);
        }
    }

    private void updateTurnFactors(int var0) {
        int var1 = 20 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var2 = 80 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var3 = GameEngine.FIXED_ONE * 10 / 10;
        int var4 = GameEngine.FIXED_ONE * 90 / 100;
        int var5 = RacingGame.kmhToFixedMetersPerSecond(2);
        int var6 = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var7 = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var8 = GameEngine.FIXED_ONE * 3 / 10;
        int var9 = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var10 = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
        int var11 = GameEngine.FIXED_ONE * 10 / 10;
        int var12 = GameEngine.FIXED_ONE * 7 / 10;
        turnSpeedFactor = GameEngine.FIXED_ONE;
        turnAccelFactor = GameEngine.FIXED_ONE;
        turnDistanceFactor = GameEngine.FIXED_ONE;
        if (var0 != 0) {
            int var13;
            if ((var13 = Math.abs(var0)) >= var2) {
                turnSpeedFactor = var4;
            } else if (var13 > var1) {
                turnSpeedFactor = var4 + (var13 - var1) * (var3 - var4) / (var2 - var1);
            } else {
                turnSpeedFactor = var3;
            }

            int var14 = GameEngine.fixedMultiply(this.speed, turnSpeedFactor);
            if (this.speed - var14 > var5) {
                this.speed -= var5;
            } else {
                this.speed = var14;
            }

            if (var13 >= var7) {
                turnAccelFactor = var8;
            } else if (var13 > var6) {
                turnAccelFactor = var4 + (var13 - var6) / (var7 - var6);
            }

            if (var13 >= var10) {
                turnDistanceFactor = var12;
            } else if (var13 > var9) {
                turnDistanceFactor = var11 + (var13 - var9) / (var10 - var9);
            }
        }
    }

    public final void updateDustEmission(int var0) {
        if (this.isOnGround() && !this.isWallCrashed) {
            int var1 = RacingGame.segmentRoadsideImage[(this.segmentIndex << 1) + 1];
            if (this.offRoadState != 0 && this.offRoadState != 3) {
                var1 = RacingGame.getRoadPaletteValue(this.offRoadSide, this.segmentIndex, 12);
            }

            if (var1 == 2) {
                this.updateDustPuffs(
                    var0,
                    1,
                    this.speed > 0
                            && (
                                skidMarkTimer > RacerTuning.BRAKE_SKID_TIME - RacerTuning.BRAKE_SKID_FRESH_WINDOW
                                    || steerLean == 0 && this.targetSpeed < this.speed >> 1
                            )
                        || RacingGame.startBoostCharge > 0
                        || this.driftDirection != 0
                );
            } else {
                this.updateDustPuffs(var0, 1, this.speed > 0 || RacingGame.startBoostCharge > 0 || this.driftDirection != 0);
            }
        } else {
            resetDustPuffs();
        }
    }

    private boolean setHeading(int var0, int var1) {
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

    private boolean setBodyAngle(int var0, int var1) {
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

    private int getGearShiftSpeed(int var0, boolean var1) {
        int var2 = this.gearTopSpeeds[var0] - this.gearTopSpeeds[var0 - 1];
        return var1
            ? this.gearTopSpeeds[var0 - 1] + var2 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[var0 << 1] / 100
            : this.gearTopSpeeds[var0 - 1] + var2 * RacerTuning.GEAR_SHIFT_WINDOW_PERCENT[(var0 << 1) + 1] / 100;
    }

    public static int trackUnitsToMeters(int var0) {
        return var0 * 10 >> 10;
    }

    public static int distanceInTrackUnits(int var0, int var1) {
        return GameEngine.fixedToInt(GameEngine.fixedMultiply(var0, var1) / 10 << 10);
    }

    private static int computeCosineFactor(int var0, int var1, int var2, int var3) {
        if (var0 < var1) {
            var0 = var1;
        } else if (var0 > var2) {
            var0 = var2;
        }

        int var4 = -GameEngine.cos((var0 - var1) * GameEngine.ANGLE_180 / (var2 - var1));
        int var5 = GameEngine.cos(0);
        int var6;
        if ((var6 = (((var4 = var4 + var5) >> 1) * var3 + var5 * (GameEngine.FIXED_ONE - var3)) / var5) > GameEngine.FIXED_ONE) {
            var6 = GameEngine.FIXED_ONE;
        } else if (var6 < GameEngine.FIXED_ONE - var3) {
            var6 = GameEngine.FIXED_ONE - var3;
        }

        return var6;
    }

    private int getCrashSpinAngle() {
        int var0 = 0;
        int var1 = RacingGame.CRASH_SPIN_ANGLE_AT_HIGH_SPEED;
        int var2 = RacingGame.CRASH_SPIN_ANGLE_AT_LOW_SPEED;
        int var3 = RacingGame.CRASH_SPIN_HIGH_SPEED;
        int var4 = RacingGame.CRASH_SPIN_LOW_SPEED;
        if (this.speed < var4) {
            var0 = var2;
        } else if (this.speed > var3) {
            var0 = var1;
        } else {
            var0 = var2 + (this.speed - var4) * (var1 - var2) / (var3 - var4);
        }

        return var0;
    }

    private void advanceAlongTrack(int var0) {
        boolean var1 = this.powerState == 32;
        this.moveAlongTrack(this.previousSegmentIndex, var0, false, var1);
    }

    private void moveAlongTrack(int var0, int var1, boolean var2, boolean var3) {
        if (this.entityKind == 0 && !var2) {
            boolean var4 = false;
            if (this.isWallCrashed && this.speed > 0) {
                if (this.crashedOnLeftSide) {
                    var4 = RacingGame.moveByHeading(
                        this.segmentIndex, this.lateralPosition, this.segmentProgress, 100, RacerTuning.CRASH_SLIDE_ANGLE, false, var3
                    );
                } else {
                    var4 = RacingGame.moveByHeading(
                        this.segmentIndex, this.lateralPosition, this.segmentProgress, 100, -RacerTuning.CRASH_SLIDE_ANGLE, false, var3
                    );
                }
            } else {
                if (var1 == 0) {
                    return;
                }

                var4 = RacingGame.moveByHeading(this.segmentIndex, this.lateralPosition, this.segmentProgress, var1, this.headingAngle, false, var3);
            }

            this.segmentIndex = RacingGame.resultSegment;
            this.lateralPosition = RacingGame.resultLateral;
            this.segmentProgress = RacingGame.resultProgress;
            if (this.driftDirection != 0) {
                boolean var5 = false;
                boolean var6 = false;
                int var7 = Math.abs(this.lateralPosition - this.previousLateralPosition) / 3 * RacingGame.engineClassPercent / 190;
                boolean var8 = false;
                switch (this.steerInput) {
                    case -1:
                        if (this.driftDirection < 0) {
                            var8 = true;
                            maybeDriftTimeBudget = maybeDriftTimeBudget + (RacingGame.frameDeltaFixed >> 1);
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw + GameEngine.fixedMultiply(3, GameEngine.maybeAngleUnitsPerDegree) / 2;
                        } else {
                            RacingGame.driftCameraYaw = RacingGame.driftCameraYaw - GameEngine.fixedMultiply(1, GameEngine.maybeAngleUnitsPerDegree);
                        }
                        break;
                    case 0:
                        var7 = var7 * 3 >> 1;
                        var8 = true;
                        RacingGame.driftCameraYaw = RacingGame.DRIFT_CAMERA_YAW_DEFAULT;
                        break;
                    case 1:
                        if (this.driftDirection > 0) {
                            var8 = true;
                            maybeDriftTimeBudget = maybeDriftTimeBudget + (RacingGame.frameDeltaFixed >> 1);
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
                if (var8) {
                    this.lateralPosition = this.lateralPosition + var7 * this.driftDirection;
                } else {
                    this.lateralPosition = this.lateralPosition - var7 * this.driftDirection;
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
                int var9 = this.bodyAngle - this.headingAngle;
                int var10 = 0;
                byte var11 = 1;
                if (var0 > this.segmentIndex && var0 - this.segmentIndex < RacingGame.segmentCount / 2
                    || var0 < this.segmentIndex && -(var0 - this.segmentIndex) > RacingGame.segmentCount / 2) {
                    var11 = -1;
                }

                for (int var12 = var0; var12 != this.segmentIndex; var10 += RacingGame.segmentCurve[var12]) {
                    if ((var12 += var11) >= RacingGame.segmentCount) {
                        var12 -= RacingGame.segmentCount;
                        RacingGame.resetSegmentMarks();
                        this.lap++;
                    } else if (var12 < 0) {
                        var12 += RacingGame.segmentCount;
                        this.lap--;
                        if (this.lap < 0) {
                            this.lap = 0;
                        }
                    }
                }

                if (this.driftDirection != 0) {
                    this.headingAngle += var10;
                    this.bodyAngle = this.headingAngle + var9;
                } else {
                    this.setHeading(this.headingAngle + var10, RacingGame.MAX_HEADING_ANGLE);
                    this.setBodyAngle(this.headingAngle + var9, RacingGame.MAX_HEADING_ANGLE);
                }
            }

            if (var4) {
                int crashSpinAngle = this.getCrashSpinAngle();
                if (this.lateralPosition > 0) {
                    crashSpinAngle = -crashSpinAngle;
                }

                this.headingAngle = crashSpinAngle;
                this.bodyAngle = crashSpinAngle >> 1;
                return;
            }
        } else {
            if (var1 == 0) {
                return;
            }

            int var14;
            int var15 = Math.abs(var14 = RacingGame.segmentCurve[this.segmentIndex]);
            int var16;
            int var17;
            if ((var17 = GameEngine.fixedToInt(((var16 = 1024 - var1) * var15 << DeviceConfig.fixedPointShift) / 1024)) != var15) {
                var15 -= var17;
            }

            if (var15 != 0) {
                int var18;
                int var19;
                int var20 = (var18 = GameEngine.fixedToInt(((var19 = RacingGame.ANGLE_UNITS_PER_RADIAN * var1) << DeviceConfig.fixedPointShift) / var15))
                    + (RacingGame.segmentCurve[this.segmentIndex] > 0 ? this.lateralPosition : -this.lateralPosition);
                int var21 = var1;
                if (var20 != 0) {
                    var21 = var18 * var1 / var20;
                }

                var1 = var21;
            }

            this.segmentProgress += var1;

            while (this.segmentProgress >= 1024) {
                this.segmentProgress -= 1024;
                this.segmentIndex++;
                int var22;
                if ((var22 = RacingGame.maybeFindBranchAStart(this.segmentIndex)) != -1) {
                    if (this.lateralPosition <= 0) {
                        this.segmentIndex = RacingGame.getBranchATargetA(var22);
                    } else {
                        this.segmentIndex = RacingGame.getBranchATargetB(var22);
                    }

                    this.segmentIndex--;
                } else if ((var22 = RacingGame.maybeFindBranchBStart(this.segmentIndex)) != -1) {
                    this.segmentIndex = RacingGame.getBranchBTargetA(var22);
                    this.segmentIndex--;
                }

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
            int var6 = 0;
            int var7;
            if (Math.abs(var7 = this.segmentIndex - var0) > RacingGame.segmentCount >> 1) {
                if (var7 > 0) {
                    var7 -= RacingGame.segmentCount;
                } else {
                    var7 += RacingGame.segmentCount;
                }
            }

            while (var0 != this.segmentIndex) {
                if (var7 > 0) {
                    if (++var0 >= RacingGame.segmentCount) {
                        var0 = 0;
                        this.lap++;
                    }

                    var6 += RacingGame.segmentCurve[var0];
                } else if (var7 < 0) {
                    if (--var0 < 0) {
                        var0 = RacingGame.segmentCount;
                        this.lap--;
                    }

                    var6 -= RacingGame.segmentCurve[var0];
                }
            }

            if (this.driftDirection != 0) {
                this.headingAngle += var6;
                this.bodyAngle += var6;
            } else {
                this.setHeading(this.headingAngle + var6, RacingGame.MAX_HEADING_ANGLE);
                this.setBodyAngle(this.headingAngle + var6, RacingGame.MAX_HEADING_ANGLE);
            }
        }

        if (var5) {
            int crashSpinAngle = this.getCrashSpinAngle();
            if (this.lateralPosition > 0) {
                crashSpinAngle = -crashSpinAngle;
            }

            this.headingAngle = crashSpinAngle;
            this.bodyAngle = crashSpinAngle >> 1;
        }
    }

    static int getSegmentDistance(int var0, int var1, int var2, int var3) {
        int var4;
        if (Math.abs(var4 = var0 - var2) > RacingGame.segmentCount >> 1) {
            if (var4 > 0) {
                var4 -= RacingGame.segmentCount;
            } else {
                var4 += RacingGame.segmentCount;
            }
        }

        return (var4 << 10) + var1 - var3;
    }

    private int getTrackBranch() {
        if (RacingGame.maybeBranchTableA != null && RacingGame.maybeBranchTableB != null) {
            if (this.segmentIndex >= RacingGame.getBranchATargetA(0) && this.segmentIndex <= RacingGame.getBranchBStartA(0)) {
                return -1;
            } else {
                return this.segmentIndex >= RacingGame.getBranchATargetB(0) && this.segmentIndex <= RacingGame.getBranchBStartB(0) ? 1 : 0;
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

        if (steerLean == -4) {
            if (this.steerInput == -1) {
                var0 = 48;
            } else if (this.steerInput == 1) {
                var0 = 46;
            } else {
                var0 = 47;
            }
        } else if (steerLean == 4) {
            if (this.steerInput == 1) {
                var0 = 45;
            } else if (this.steerInput == -1) {
                var0 = 43;
            } else {
                var0 = 44;
            }
        }

        if (this.throttleMode == 1 && steerLean == 0 && this.hitState != 16384) {
            var0 = 23;
        }

        return var0;
    }

    static {
        int[] ints = new int[]{0, 80, 10, 120, 10, UNUSED_QUARTER_FIXED_ONE, 80, 10, 100, 10, UNUSED_HALF_FIXED_ONE, 80, 10, 60, 10};
        ints = new int[]{
            (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 5, (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 8, (UNUSED_ANGLE_36_DEG - UNUSED_ANGLE_21_DEG) * 10
        };
        ints = new int[]{
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 5,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 8,
            GameEngine.fixedToInt(UNUSED_SCALED_35 - UNUSED_SCALED_19) * 10
        };
    }
}
