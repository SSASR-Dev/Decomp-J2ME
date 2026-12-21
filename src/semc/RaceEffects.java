import javax.microedition.lcdui.Graphics;

final class RaceEffects {
//#if DEV_W910I_1MB || DEV_W910I_600KB
    static UCls_m u_om_a_b;
    static AlphaSpriteAnimator u_ot_a;
    static UCls_m u_om_b;
    static AlphaSpriteAnimator u_ot_b;
    static AlphaSpriteAnimator u_ot_c;
    static UCls_m u_om_c;
//#else
    static UCls_d u_od_a;
    static AlphaSpriteAnimator u_ob_a;
    static UCls_d u_od_b;
    static AlphaSpriteAnimator u_ob_b;
    static AlphaSpriteAnimator u_ob_c;
    static UCls_d u_od_c;
//#endif
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow = 300;
    private static int popupYHigh = 300 - 5;
    private static long lastEventTimeMs;

//#if DEV_W910I_1MB
    static void um_a_66() {
        u_om_a_b = new UCls_m(false);
        u_ot_a = new AlphaSpriteAnimator(false);
        u_om_a_b.um_a_86(29, 0, 2000, -1);
        u_ot_a.um_a_86(27, 0, 2000, 1);
        u_om_b = new UCls_m(false);
        u_ot_c = new AlphaSpriteAnimator(false);
        u_om_b.um_a_86(32, 0, 1000, -1);
        u_ot_c.um_a_86(32, 3, 1000, 1);
        (u_ot_b = new AlphaSpriteAnimator(false)).um_a_86(32, 1, 1000, -1);
        (u_om_c = new UCls_m(false)).um_a_86(33, 7, 1000, -1);
        um_g_310();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    static void um_a_66() {
        u_od_a = new UCls_d(false);
        u_ob_a = new AlphaSpriteAnimator(false);
        u_od_a.um_a_86(26, 0, 2000, -1);
        u_ob_a.um_a_86(24, 0, 2000, 1);
        u_od_b = new UCls_d(false);
        u_ob_c = new AlphaSpriteAnimator(false);
        u_od_b.um_a_86(29, 0, 1000, -1);
        u_ob_c.um_a_86(29, 3, 1000, 1);
        (u_ob_b = new AlphaSpriteAnimator(false)).um_a_86(29, 1, 1000, -1);
        (u_od_c = new UCls_d(false)).um_a_86(30, 7, 1000, -1);
        initEffectPool();
//#elif DEV_W910I_600KB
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
//#else
    static void km_a_87() {
        u_od_a = new UCls_d(false);
        u_ob_a = new AlphaSpriteAnimator(false);
        u_od_a.um_a_86(29, 0, 2000, -1);
        u_ob_a.um_a_86(27, 0, 2000, 1);
        u_od_b = new UCls_d(false);
        u_ob_c = new AlphaSpriteAnimator(false);
        u_od_b.um_a_86(32, 0, 1000, -1);
        u_ob_c.um_a_86(32, 3, 1000, 1);
        (u_ob_b = new AlphaSpriteAnimator(false)).um_a_86(32, 1, 1000, -1);
        (u_od_c = new UCls_d(false)).um_a_86(33, 7, 1000, -1);
        initEffectPool();
//#endif
        popupRows = new int[5][4];
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_b_219() {
//#else
    static void resetEventTimer() {
//#endif
        lastEventTimeMs = System.currentTimeMillis();
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_c_252() {
//#else
    static void maybeSpawnTimedEvent() {
//#endif
        if (RacingGame.selectedEventCategory != 6) {
            if (RacingGame.playerRacer.racePosition < RacingGame.racers.length >> 1
                && !RacingGame.isRaceFinished
//#if DEV_W910I_1MB
                && RacingGame.playerRacer.lap != RacingGame.u_i_al
                && RacingGame.k_i_c == 42) {
//#elif DEV_W910I_600KB
                && RacingGame.playerRacer.lap != RacingGame.u_i_al
                && RacingGame.gameState == 42) {
//#else
                && RacingGame.playerRacer.lap != RacingGame.lapCount
                && RacingGame.gameState == 42) {
//#endif
                if (System.currentTimeMillis() - lastEventTimeMs > 15000L) {
                    int var0 = GameEngine.randomRange(0, 10) > 6 ? 3 : 0;
                    int var1 = GameEngine.randomRange(RacingGame.playerRacer.racePosition + 1, RacingGame.racers.length);
                    if (var0 == 3) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        RaceEntity var2 = RacingGame.um_c_256(var1 = RacingGame.playerRacer.racePosition + 1);
//#else
                        RaceEntity var2 = RacingGame.um_c_255(var1 = RacingGame.playerRacer.racePosition + 1);
//#endif
                        RaceEntity var3;
//#if DEV_W910I_1MB
                        (var3 = RaceEntity.um_a_120(3, var2, 0, false)).k_i_aK = RacingGame.playerRacer.racerId;
                        var3.u_i_P_v = um_a_65();
//#elif DEV_W910I_600KB
                        (var3 = RaceEntity.um_a_120(3, var2, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        var3.u_i_O_v = um_a_65();
//#else
                        (var3 = RaceEntity.um_a_118(3, var2, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        var3.lastUsedItem = findFreePopupRow();
//#endif
                        var1 = var3.lateralPosition - RacingGame.playerRacer.lateralPosition;
//#if DEV_W910I_1MB
                        um_a_83(var3.u_i_P_v, var1, 1);
//#elif DEV_W910I_600KB
                        um_a_83(var3.u_i_O_v, var1, 1);
//#else
                        showPopup(var3.lastUsedItem, var1, 1);
//#endif
                    } else {
                        RaceEntity var4;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if ((var4 = RacingGame.um_c_256(var1)) == null || !var4.isActive) {
//#else
                        if ((var4 = RacingGame.um_c_255(var1)) == null || !var4.isActive) {
//#endif
                            return;
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        RaceEntity.um_a_120(0, var4, 0, false);
//#else
                        RaceEntity.um_a_118(0, var4, 0, false);
//#endif
                    }

                    lastEventTimeMs = System.currentTimeMillis();
                }
            } else {
                lastEventTimeMs = System.currentTimeMillis();
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static int um_a_65() {
//#else
    static int findFreePopupRow() {
//#endif
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] != 1) {
                return var0;
            }
        }

        return 0;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_83(int var0, int var1, int var2) {
//#else
    static void showPopup(int var0, int var1, int var2) {
//#endif
        var1 = var1 * 240 >> 12;
        popupRows[var0][0] = 1;
        popupRows[var0][1] = var2;
        popupRows[var0][2] = var1;
        popupRows[var0][3] = popupYLow;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_80(int var0, int var1) {
//#else
    static void setPopupX(int var0, int var1) {
//#endif
        var1 = var1 * 240 >> 12;
        popupRows[var0][2] = var1;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_d_273() {
//#else
    static void togglePopupHeight() {
//#endif
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                popupRows[var0][3] = popupRows[var0][3] == popupYLow ? popupYHigh : popupYLow;
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_74(int var0) {
//#else
    static void hidePopup(int var0) {
//#endif
        popupRows[var0][0] = 0;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_e_292() {
//#else
    static void drawPopups() {
//#endif
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
//#if DEV_W910I_1MB
                AnimatedSprite var2 = RacingGame.u_aoh_a[28];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                AnimatedSprite var2 = RacingGame.menuSprites[25];
//#elif DEV_W910I_600KB
                AnimatedSprite var2 = RacingGame.u_aoh_a[25];
//#else
                AnimatedSprite var2 = RacingGame.menuSprites[28];
//#endif
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
                int var5 = var3;
                int var6 = var1;
                Graphics var7 = GameEngine.graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2.um_a_165(var7, var6, var5, var4, 0, 0, 0);
//#else
                var2.um_a_169(var7, var6, var5, var4, 0, 0, 0);
//#endif
            }
        }
    }

//#if DEV_W910I_1MB
    static void um_f_302() {
        RacingGame.km_e_569();
        UCls_j.um_d_281(27, 0);
        UCls_u.um_b_227(29, 0);
        UCls_j.um_d_281(32, 3);
        UCls_u.um_b_227(32, 0);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    static void releaseEffects() {
        RacingGame.releaseTrackHazard();
        UCls_e.um_d_281(24, 0);
        UCls_j.um_b_227(26, 0);
        UCls_e.um_d_281(29, 3);
        UCls_j.um_b_227(29, 0);
//#elif DEV_W910I_600KB
    static void um_f_302() {
        RacingGame.releaseTrackHazard();
        UCls_j.um_d_281(24, 0);
        UCls_u.um_b_227(26, 0);
        UCls_j.um_d_281(29, 3);
        UCls_u.um_b_227(29, 0);
//#else
    static void um_f_301() {
        RacingGame.km_e_569();
        UCls_e.um_d_281(27, 0);
        UCls_j.um_b_227(29, 0);
        UCls_e.um_d_281(32, 3);
        UCls_j.um_b_227(32, 0);
//#endif
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
            }
        }

        effectPool = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_om_a_b = null;
        u_ot_a = null;
        u_om_b = null;
        u_ot_b = null;
        u_ot_c = null;
//#else
        u_od_a = null;
        u_ob_a = null;
        u_od_b = null;
        u_ob_b = null;
        u_ob_c = null;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_g_310() {
//#else
    static void initEffectPool() {
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_h_318() {
//#elif DEV_K850I_600KB
    static void um_h_319() {
//#else
    static void um_h_317() {
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_b_224(int var0) {
//#else
    static void updateEffects(int var0) {
//#endif
        if (effectPool != null) {
            int[] var1 = null;

            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_74(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_252();
                    }
                }
            }

            if (var1 != null) {
                for (int var4 = 0; var4 < var1.length; var4++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    RacingGame.u_ai_a = RacingGame.removeIntRange(RacingGame.u_ai_a, var1[var4], 4);
//#else
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var1[var4], 4);
//#endif

                    for (int var5 = 0; var5 < effectPool.length; var5++) {
                        if (effectPool[var5].maybeOwnerId > var1[var4]) {
                            effectPool[var5].maybeOwnerId -= 4;
                        }
                    }
                }
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static int um_b_218() {
//#else
    static int findFreeEffectSlot() {
//#endif
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = effectPool[var0]).isAssigned) {
                return var0;
            }
        }

        System.out.println("Explode Player List is full");
        return 0;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static int[] um_a_88(int var0, int var1, int var2, int var3) {
//#else
    static int[] projectToScreen(int var0, int var1, int var2, int var3) {
//#endif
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

        int[] var5;
        (var5 = new int[3])[0] = var1;
        var5[1] = var0;
        var5[2] = var2;
        return var5;
    }
}
