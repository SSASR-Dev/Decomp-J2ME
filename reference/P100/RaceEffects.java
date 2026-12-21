import javax.microedition.lcdui.Graphics;

final class RaceEffects {
    static SpriteAnimator k_ob_a;
    static SpriteAnimator k_ob_b;
    static SpriteAnimator sharedAnimatorB;
    static SpriteAnimator sharedAlphaAnimatorB;
    static SpriteAnimator k_ob_e;
    static SpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] k_aoo_a;
    private static int[] k_ai_a;
    private static int[][] k_aai_a;
    private static int k_i_a;
    private static int k_i_b = (k_i_a = DeviceConfig.screenHeight - 20) - 5;
    private static long k_j_a;

    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_85(28, 0, 2000, -1);
        k_ob_b.um_a_85(26, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_85(31, 0, 1000, -1);
        k_ob_e.um_a_85(31, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_85(31, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_85(32, 7, 1000, -1);
        initEffectPool();
        k_aai_a = new int[5][4];
    }

    static void resetEventTimer() {
        k_j_a = System.currentTimeMillis();
    }

    static void maybeSpawnTimedEvent() {
        if (RacingGame.selectedEventCategory != 6) {
            if (RacingGame.playerRacer.racePosition < RacingGame.racers.length >> 1
                && !RacingGame.isRaceFinished
                && RacingGame.playerRacer.lap != RacingGame.lapCount
                && RacingGame.gameState == 42) {
                if (System.currentTimeMillis() - k_j_a > 15000L) {
                    int var0 = GameEngine.randomRange(0, 10) > 6 ? 3 : 0;
                    int var1 = GameEngine.randomRange(RacingGame.playerRacer.racePosition + 1, RacingGame.racers.length);
                    if (var0 == 3) {
                        RaceEntity racer = RacingGame.um_c_280(var1 = RacingGame.playerRacer.racePosition + 1);
                        RaceEntity racer2;
                        (racer2 = RaceEntity.spawnProjectile(3, racer, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        racer2.lastUsedItem = findFreePopupRow();
                        var1 = racer2.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        showPopup(racer2.lastUsedItem, var1, 1);
                    } else {
                        RaceEntity racer3;
                        if ((racer3 = RacingGame.um_c_280(var1)) == null || !racer3.isActive) {
                            return;
                        }

                        RaceEntity.spawnProjectile(0, racer3, 0, false);
                    }

                    k_j_a = System.currentTimeMillis();
                }
            } else {
                k_j_a = System.currentTimeMillis();
            }
        }
    }

    static int findFreePopupRow() {
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] != 1) {
                return var0;
            }
        }

        return 0;
    }

    static void showPopup(int var0, int var1, int var2) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
        k_aai_a[var0][0] = 1;
        k_aai_a[var0][1] = var2;
        k_aai_a[var0][2] = var1;
        k_aai_a[var0][3] = k_i_a;
    }

    static void setPopupX(int var0, int var1) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
        k_aai_a[var0][2] = var1;
    }

    static void togglePopupHeight() {
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] == 1) {
                k_aai_a[var0][3] = k_aai_a[var0][3] == k_i_a ? k_i_b : k_i_a;
            }
        }
    }

    static void hidePopup(int var0) {
        k_aai_a[var0][0] = 0;
    }

    static void drawPopups() {
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] == 1) {
                int var1 = k_aai_a[var0][1] == 0 ? 19 : 20;
                AnimatedSprite sprite = RacingGame.menuSprites[27];
                int var3 = k_aai_a[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = k_aai_a[var0][3];
                int var5 = var3;
                int var6 = var1;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, var6, var5, var4, 0, 0, 0);
            }
        }
    }

    static void um_f_324() {
        RacingGame.releaseTrackHazard();
        UCls_c.um_c_284(26, 0);
        KCls_v.um_c_284(28, 0);
        KCls_v.um_c_284(31, 3);
        KCls_v.um_c_284(31, 0);
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                k_aoo_a[var0] = null;
            }
        }

        k_aoo_a = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
    }

    static void initEffectPool() {
        if (k_aoo_a == null) {
            k_aoo_a = new AlphaSpriteAnimator[40];
            k_ai_a = new int[160];

            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                k_aoo_a[var0] = new AlphaSpriteAnimator(false);
            }
        } else {
            for (int var1 = 0; var1 < k_aoo_a.length; var1++) {
                k_aoo_a[var1].um_a_63();
                k_aoo_a[var1].um_c_276();
            }

            for (int var2 = 0; var2 < k_ai_a.length; var2++) {
                k_ai_a[var2] = 0;
            }
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        k_ai_a[var0 << 2] = var1;
        k_ai_a[(var0 << 2) + 1] = var2;
        k_ai_a[(var0 << 2) + 2] = var3;
        k_ai_a[(var0 << 2) + 3] = 1;
    }

    static void um_h_342() {
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                if (k_aoo_a[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = k_aoo_a[var0]).isStopped) {
                        k_ai_a[(var0 << 2) + 3] = 0;
                    } else if (k_ai_a[(var0 << 2) + 3] == 1) {
                        k_aoo_a[var0].um_b_252(k_ai_a[var0 << 2], k_ai_a[(var0 << 2) + 1], k_ai_a[(var0 << 2) + 2], 0);
                        k_ai_a[(var0 << 2) + 3] = 0;
                    }
                }
            }
        }
    }

    static void updateEffects(int var0) {
        if (k_aoo_a != null) {
            int[] ints = null;

            for (int var2 = 0; var2 < k_aoo_a.length; var2++) {
                if (k_aoo_a[var2] != null && k_aoo_a[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = k_aoo_a[var2]).isStopped) {
                        k_aoo_a[var2].um_a_72(var0);
                    } else if ((var3 = k_aoo_a[var2]).isAssigned) {
                        RacingGame.insertIntDescending(ints = RacingGame.growIntArray(ints, 1), k_aoo_a[var2].maybeOwnerId);
                        k_aoo_a[var2].um_c_276();
                    }
                }
            }

            if (ints != null) {
                for (int var4 = 0; var4 < ints.length; var4++) {
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, ints[var4], 4);

                    for (int var5 = 0; var5 < k_aoo_a.length; var5++) {
                        if (k_aoo_a[var5].maybeOwnerId > ints[var4]) {
                            k_aoo_a[var5].maybeOwnerId -= 4;
                        }
                    }
                }
            }
        }
    }

    static int findFreeEffectSlot() {
        for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = k_aoo_a[var0]).isAssigned) {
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

            var2 = (450 << DeviceConfig.fixedPointShift) / var4;
        }

        int[] ints;
        (ints = new int[3])[0] = var1;
        ints[1] = var0;
        ints[2] = var2;
        return ints;
    }
}
