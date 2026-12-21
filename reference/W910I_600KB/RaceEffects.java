import javax.microedition.lcdui.Graphics;

final class RaceEffects {
    static UCls_m u_om_a_b;
    static AlphaSpriteAnimator u_ot_a;
    static UCls_m u_om_b;
    static AlphaSpriteAnimator u_ot_b;
    static AlphaSpriteAnimator u_ot_c;
    static UCls_m u_om_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow = 300;
    private static int popupYHigh = 300 - 5;
    private static long lastEventTimeMs;

    static void um_a_66() {
        u_om_a_b = new UCls_m(false);
        u_ot_a = new AlphaSpriteAnimator(false);
        u_om_a_b.um_a_86(26, 0, 2000, -1);
        u_ot_a.um_a_86(24, 0, 2000, 1);
        u_om_b = new UCls_m(false);
        u_ot_c = new AlphaSpriteAnimator(false);
        u_om_b.um_a_86(29, 0, 1000, -1);
        u_ot_c.um_a_86(29, 3, 1000, 1);
        (u_ot_b = new AlphaSpriteAnimator(false)).um_a_86(29, 1, 1000, -1);
        (u_om_c = new UCls_m(false)).um_a_86(30, 7, 1000, -1);
        um_g_310();
        popupRows = new int[5][4];
    }

    static void um_b_219() {
        lastEventTimeMs = System.currentTimeMillis();
    }

    static void um_c_252() {
        if (RacingGame.selectedEventCategory != 6) {
            if (RacingGame.playerRacer.racePosition < RacingGame.racers.length >> 1
                && !RacingGame.isRaceFinished
                && RacingGame.playerRacer.lap != RacingGame.u_i_al
                && RacingGame.gameState == 42) {
                if (System.currentTimeMillis() - lastEventTimeMs > 15000L) {
                    int var0 = GameEngine.randomRange(0, 10) > 6 ? 3 : 0;
                    int var1 = GameEngine.randomRange(RacingGame.playerRacer.racePosition + 1, RacingGame.racers.length);
                    if (var0 == 3) {
                        RaceEntity racer = RacingGame.um_c_256(var1 = RacingGame.playerRacer.racePosition + 1);
                        RaceEntity racer2;
                        (racer2 = RaceEntity.um_a_120(3, racer, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        racer2.u_i_O_v = um_a_65();
                        var1 = racer2.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        um_a_83(racer2.u_i_O_v, var1, 1);
                    } else {
                        RaceEntity racer3;
                        if ((racer3 = RacingGame.um_c_256(var1)) == null || !racer3.isActive) {
                            return;
                        }

                        RaceEntity.um_a_120(0, racer3, 0, false);
                    }

                    lastEventTimeMs = System.currentTimeMillis();
                }
            } else {
                lastEventTimeMs = System.currentTimeMillis();
            }
        }
    }

    static int um_a_65() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] != 1) {
                return var0;
            }
        }

        return 0;
    }

    static void um_a_83(int var0, int var1, int var2) {
        var1 = var1 * 240 >> 12;
        popupRows[var0][0] = 1;
        popupRows[var0][1] = var2;
        popupRows[var0][2] = var1;
        popupRows[var0][3] = popupYLow;
    }

    static void um_a_80(int var0, int var1) {
        var1 = var1 * 240 >> 12;
        popupRows[var0][2] = var1;
    }

    static void um_d_273() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                popupRows[var0][3] = popupRows[var0][3] == popupYLow ? popupYHigh : popupYLow;
            }
        }
    }

    static void um_a_74(int var0) {
        popupRows[var0][0] = 0;
    }

    static void um_e_292() {
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
                AnimatedSprite sprite = RacingGame.u_aoh_a[25];
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
                int var5 = var3;
                int var6 = var1;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_165(graphics, var6, var5, var4, 0, 0, 0);
            }
        }
    }

    static void um_f_302() {
        RacingGame.releaseTrackHazard();
        UCls_j.um_d_281(24, 0);
        UCls_u.um_b_227(26, 0);
        UCls_j.um_d_281(29, 3);
        UCls_u.um_b_227(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
            }
        }

        effectPool = null;
        u_om_a_b = null;
        u_ot_a = null;
        u_om_b = null;
        u_ot_b = null;
        u_ot_c = null;
    }

    static void um_g_310() {
        if (effectPool == null) {
            effectPool = new AlphaSpriteAnimator[40];
            effectPoolData = new int[160];

            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = new AlphaSpriteAnimator(false);
            }
        } else {
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_66();
                effectPool[var1].um_c_252();
            }

            for (int var2 = 0; var2 < effectPoolData.length; var2++) {
                effectPoolData[var2] = 0;
            }
        }
    }

    static void um_a_90(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
    }

    static void um_h_318() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_232(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
                    }
                }
            }
        }
    }

    static void um_b_224(int var0) {
        if (effectPool != null) {
            int[] ints = null;

            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_74(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(ints = RacingGame.growIntArray(ints, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_252();
                    }
                }
            }

            if (ints != null) {
                for (int var4 = 0; var4 < ints.length; var4++) {
                    RacingGame.u_ai_a = RacingGame.removeIntRange(RacingGame.u_ai_a, ints[var4], 4);

                    for (int var5 = 0; var5 < effectPool.length; var5++) {
                        if (effectPool[var5].maybeOwnerId > ints[var4]) {
                            effectPool[var5].maybeOwnerId -= 4;
                        }
                    }
                }
            }
        }
    }

    static int um_b_218() {
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = effectPool[var0]).isAssigned) {
                return var0;
            }
        }

        System.out.println("Explode Player List is full");
        return 0;
    }

    static int[] um_a_88(int var0, int var1, int var2, int var3) {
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

            var2 = (1087 << 12) / var4;
        }

        int[] ints;
        (ints = new int[3])[0] = var1;
        ints[1] = var0;
        ints[2] = var2;
        return ints;
    }
}
