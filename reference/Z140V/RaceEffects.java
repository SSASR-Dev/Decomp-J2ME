import javax.microedition.lcdui.Graphics;

final class RaceEffects {
    static UCls_g sharedAnimatorA;
    static AlphaSpriteAnimator u_oj_a;
    static UCls_g sharedAnimatorB;
    static AlphaSpriteAnimator u_oj_b;
    static AlphaSpriteAnimator u_oj_c;
    static UCls_g u_og_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;

    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_l.um_b_235(26, 0, 3);
                sharedAnimatorA = new UCls_g(false);
                UCls_s.um_b_235(24, 0, 3);
                u_oj_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_85(26, 0, 2000, -1);
                u_oj_a.um_a_85(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_l.um_b_235(29, 0, 3);
                sharedAnimatorB = new UCls_g(false);
                u_oj_c = new AlphaSpriteAnimator(false);
                UCls_s.um_b_235(29, 3, 3);
                sharedAnimatorB.um_a_85(29, 0, 1000, -1);
                u_oj_c.um_a_85(29, 3, 1000, 1);
                return;
            case 30:
                UCls_s.um_b_235(29, 1, 3);
                (u_oj_b = new AlphaSpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
                UCls_l.um_b_235(30, 7, 3);
                (u_og_c = new UCls_g(false)).um_a_85(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_s.um_b_235(29, 2, 3);
                UCls_s.um_b_235(30, 3, 3);
                UCls_s.um_b_235(30, 6, 3);
                return;
            case 32:
                UCls_l.um_a_82(30, 19, 3);
                UCls_l.um_b_235(30, 5, 3);
                UCls_l.um_b_235(30, 4, 3);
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
                        RaceEntity racer = RacingGame.um_c_264(var1 = RacingGame.playerRacer.racePosition + 1);
                        RaceEntity racer2;
                        (racer2 = RaceEntity.spawnProjectile(3, racer, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        racer2.lastUsedItem = findFreePopupRow();
                        var1 = racer2.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        showPopup(racer2.lastUsedItem, var1, 1);
                    } else {
                        RaceEntity racer3;
                        if ((racer3 = RacingGame.um_c_264(var1)) == null || !racer3.isActive) {
                            return;
                        }

                        RaceEntity.spawnProjectile(0, racer3, 0, false);
                    }

                    lastEventTimeMs = System.currentTimeMillis();
                }
            } else {
                lastEventTimeMs = System.currentTimeMillis();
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
                sprite.um_a_169(graphics, var6, var5, var4, 0, 0, 0);
            }
        }
    }

    static void um_e_299() {
        RacingGame.releaseTrackHazard();
        UCls_s.um_c_268(24, 0);
        UCls_l.um_b_232(26, 0);
        UCls_s.um_c_268(29, 3);
        UCls_l.um_b_232(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
            }
        }

        effectPool = null;
        sharedAnimatorA = null;
        u_oj_a = null;
        sharedAnimatorB = null;
        u_oj_b = null;
        u_oj_c = null;
        UCls_l.um_a_79(35, 0);
        UCls_s.um_c_268(29, 1);
        UCls_s.um_c_268(29, 2);
        UCls_s.um_c_268(30, 3);
        UCls_s.um_c_268(30, 6);
        UCls_l.um_b_232(30, 7);
        UCls_l.um_a_79(30, 19);
        UCls_l.um_b_232(30, 5);
        UCls_l.um_b_232(30, 4);
        u_og_c = null;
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
                effectPool[var1].um_a_65();
                effectPool[var1].um_c_260();
            }

            for (int var2 = 0; var2 < effectPoolData.length; var2++) {
                effectPoolData[var2] = 0;
            }
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
    }

    static void um_g_316() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_237(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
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
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_73(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(ints = RacingGame.growIntArray(ints, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_260();
                    }
                }
            }

            if (ints != null) {
                for (int var4 = 0; var4 < ints.length; var4++) {
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, ints[var4], 4);

                    for (int var5 = 0; var5 < effectPool.length; var5++) {
                        if (effectPool[var5].maybeOwnerId > ints[var4]) {
                            effectPool[var5].maybeOwnerId -= 4;
                        }
                    }
                }
            }
        }
    }

    static int findFreeEffectSlot() {
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = effectPool[var0]).isAssigned) {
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

        var1 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * var2) + var1 + RacingGame.slotCameraX[var0];
        var2 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * var2) + RacingGame.maybeSlotCameraY[var0];
        var1 = RacingGame.screenCenterX + var1 * RacingGame.maybeCameraPresetParam / var4;
        var0 = RacingGame.maybeCameraPreset - var2 * RacingGame.maybeCameraPresetParam / var4;
        if (var3 > 0) {
            var2 += var3;
            var0 = RacingGame.maybeCameraPreset - var2 * RacingGame.maybeCameraPresetParam / var4;
        }

        label17: {
            var2 = RacingGame.cameraDistanceBehind;
            if (var4 > var2) {
                var4 -= 40;
                if (var4 < var2) {
                    var2 = GameEngine.FIXED_ONE;
                    break label17;
                }
            }

            var2 = (750 << DeviceConfig.fixedPointShift) / var4;
        }

        int[] ints;
        (ints = new int[3])[0] = var1;
        ints[1] = var0;
        ints[2] = var2;
        return ints;
    }
}
