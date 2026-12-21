import javax.microedition.lcdui.Graphics;

final class RaceEffects {
    static SpriteAnimator sharedAnimatorA;
    static AlphaSpriteAnimator sharedAlphaAnimatorA;
    static SpriteAnimator sharedAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorC;
    static SpriteAnimator sharedAnimatorC;
    static AlphaSpriteAnimator[] effectPool;
    static int[] effectPoolData;
    static int[][] popupRows;
    static final int popupYLow = DeviceConfig.screenHeight - 20;
    static final int popupYHigh = popupYLow - 5;
    static long lastEventTimeMs;

    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                SpriteFrameCache.prepareAnimation(26, 0, 5);
                sharedAnimatorA = new SpriteAnimator(false);
                AlphaSpriteFrameCache.prepareAnimation(24, 0, 5);
                sharedAlphaAnimatorA = new AlphaSpriteAnimator(false);
                sharedAnimatorA.start(26, 0, 2000, -1);
                sharedAlphaAnimatorA.start(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                SpriteFrameCache.prepareAnimation(29, 0, 5);
                sharedAnimatorB = new SpriteAnimator(false);
                sharedAlphaAnimatorC = new AlphaSpriteAnimator(false);
                AlphaSpriteFrameCache.prepareAnimation(29, 3, 5);
                sharedAnimatorB.start(29, 0, 1000, -1);
                sharedAlphaAnimatorC.start(29, 3, 1000, 1);
                return;
            case 30:
                AlphaSpriteFrameCache.prepareAnimation(29, 1, 5);
                sharedAlphaAnimatorB = new AlphaSpriteAnimator(false);
                sharedAlphaAnimatorB.start(29, 1, 1000, -1);
                SpriteFrameCache.prepareAnimation(30, 7, 5);
                sharedAnimatorC = new SpriteAnimator(false);
                sharedAnimatorC.start(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                AlphaSpriteFrameCache.prepareAnimation(29, 2, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 3, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 6, 5);
                return;
            case 32:
                SpriteFrameCache.prepareFrame(30, 19, 5);
                SpriteFrameCache.prepareAnimation(30, 5, 5);
                SpriteFrameCache.prepareAnimation(30, 4, 5);
                return;
            case 33:
                popupRows = new int[5][4];
        }
    }

    static void resetEventTimer() {
        lastEventTimeMs = System.currentTimeMillis();
    }

    static void maybeSpawnTimedEvent() {
        if (RacingGame.selectedEventCategory != 6) {
            if (RacingGame.playerRacer.racePosition < RacingGame.racers.length >> 1
                && !RacingGame.isRaceFinished
                && RacingGame.playerRacer.lap != RacingGame.lapCount
                && RacingGame.gameState == 42) {
                if (System.currentTimeMillis() - lastEventTimeMs > 15000L) {
                    int var0 = GameEngine.randomRange(0, 10) > 6 ? 3 : 0;
                    int var1 = GameEngine.randomRange(RacingGame.playerRacer.racePosition + 1, RacingGame.racers.length);
                    if (var0 == 3) {
                        RaceEntity racer = RacingGame.findRacerByPosition(var1 = RacingGame.playerRacer.racePosition + 1);
                        RaceEntity racer2;
                        (racer2 = RaceEntity.spawnProjectile(3, racer, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        racer2.lastUsedItem = findFreePopupRow();
                        int var4 = racer2.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        showPopup(racer2.lastUsedItem, var4, 1);
                    } else {
                        RaceEntity racer3;
                        if ((racer3 = RacingGame.findRacerByPosition(var1)) == null || !racer3.isActive) {
                            return;
                        }

                        RaceEntity.spawnProjectile(0, racer3, 0, false);
                    }

                    lastEventTimeMs = System.currentTimeMillis();
                }
            } else {
                resetEventTimer();
            }
        }
    }

    static int findFreePopupRow() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] != 1) {
                return var0;
            }
        }

        return 0;
    }

    static void showPopup(int var0, int var1, int var2) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
        popupRows[var0][0] = 1;
        popupRows[var0][1] = var2;
        popupRows[var0][2] = var1;
        popupRows[var0][3] = popupYLow;
    }

    static void setPopupX(int var0, int var1) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
        popupRows[var0][2] = var1;
    }

    static void togglePopupHeight() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                popupRows[var0][3] = popupRows[var0][3] == popupYLow ? popupYHigh : popupYLow;
            }
        }
    }

    static void hidePopup(int var0) {
        popupRows[var0][0] = 0;
    }

    static void drawPopups() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
                AnimatedSprite sprite = RacingGame.menuSprites[25];
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
                int var5 = var3;
                int var6 = var1;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var6, var5, var4, 0, 0, 0);
            }
        }
    }

    static void releaseEffects() {
        RacingGame.releaseTrackHazard();
        AlphaSpriteFrameCache.releaseCachedAnimation(24, 0);
        SpriteFrameCache.releaseAnimation(26, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(29, 3);
        SpriteFrameCache.releaseAnimation(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
            }
        }

        effectPool = null;
        sharedAnimatorA = null;
        sharedAlphaAnimatorA = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        sharedAlphaAnimatorC = null;
    }

    static void initEffectPool() {
        if (effectPool == null) {
            effectPool = new AlphaSpriteAnimator[40];
            effectPoolData = new int[160];

            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = new AlphaSpriteAnimator(false);
            }
        } else {
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].stop();
                effectPool[var1].release();
            }

            for (int var2 = 0; var2 < effectPoolData.length; var2++) {
                effectPoolData[var2] = 0;
            }
        }
    }

    static void queueEffectDraw(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 * 4 + 0] = var1;
        effectPoolData[var0 * 4 + 1] = var2;
        effectPoolData[var0 * 4 + 2] = var3;
        effectPoolData[var0 * 4 + 3] = var4;
    }

    static void drawQueuedEffects() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    if (effectPool[var0].isStopped) {
                        effectPoolData[var0 * 4 + 3] = 0;
                    } else if (effectPoolData[var0 * 4 + 3] == 1) {
                        effectPool[var0].draw(effectPoolData[var0 * 4 + 0], effectPoolData[var0 * 4 + 1], effectPoolData[var0 * 4 + 2], 0);
                        effectPoolData[var0 * 4 + 3] = 0;
                    }
                }
            }
        }
    }

    static void updateEffects(int var0) {
        if (effectPool != null) {
            int[] ints = null;

            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    if (!effectPool[var2].isStopped) {
                        effectPool[var2].update(var0);
                    } else if (effectPool[var2].isAssigned) {
                        RacingGame.insertIntDescending(ints = RacingGame.growIntArray(ints, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].release();
                    }
                }
            }

            if (ints != null) {
                for (int var3 = 0; var3 < ints.length; var3++) {
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, ints[var3], 4);

                    for (int var4 = 0; var4 < effectPool.length; var4++) {
                        if (effectPool[var4].maybeOwnerId > ints[var3]) {
                            effectPool[var4].maybeOwnerId -= 4;
                        }
                    }
                }
            }
        }
    }

    static int findFreeEffectSlot() {
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            if (!effectPool[var0].isAssigned) {
                return var0;
            }
        }

        return 0;
    }

    static int[] projectToScreen(int var0, int var1, int var2, int var3) {
        int var4;
        if ((var4 = GameEngine.fixedToInt(RacingGame.slotDirZ[var0] * var2) + RacingGame.slotCameraDepth[var0] + 1 >> 1 << 1) <= 0) {
            return null;
        }

        int var5 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * var2) + var1 + RacingGame.slotCameraX[var0];
        int var6 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * var2) + RacingGame.maybeSlotCameraY[var0];
        var5 = RacingGame.screenCenterX + var5 * RacingGame.maybeCameraPresetParam / var4;
        int var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var4;
        if (var3 > 0) {
            var6 += var3;
            var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var4;
        }

        int var8;
        label17: {
            int cameraDistanceBehind = RacingGame.cameraDistanceBehind;
            if (var4 > cameraDistanceBehind) {
                var4 -= 40;
                if (var4 < cameraDistanceBehind) {
                    var8 = GameEngine.FIXED_ONE;
                    break label17;
                }
            }

            var8 = (750 << DeviceConfig.fixedPointShift) / var4;
        }

        int[] ints;
        (ints = new int[3])[0] = var5;
        ints[1] = var7;
        ints[2] = var8;
        return ints;
    }
}
