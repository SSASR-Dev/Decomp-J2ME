import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_j {
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int u_i_a_j;
    private int[] u_ai_a_j;
//#else
//#endif
    private byte[] u_ab_a_j;
    private int[][] u_aai_a_j;
    private Image[][] u_aaimage_a_j;
    private short[] u_as_a_j;
    private short[] u_as_b_j;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int u_i_b_j;
//#else
    private int u_i_a_j;
//#endif
    private boolean u_z_a_j;
    private static boolean u_z_b_j;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static Hashtable u_hashtable_a;
//#else
    private static Hashtable u_hashtable_a_j;
    private static int u_i_b_j;
//#endif
    private static int u_i_c_j;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static boolean u_z_c_j;
    private static int u_i_d_j;
//#else
//#endif

    private UCls_j(boolean var0) {
        this.u_z_a_j = var0;
    }

    public static void um_a_182(boolean var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_hashtable_a != null) {
            um_a_141(null, 3);
//#else
        if (u_hashtable_a_j != null) {
            um_a_145(null, 3);
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_hashtable_a = new Hashtable();
            u_z_b_j = false;
//#else
            u_hashtable_a_j = new Hashtable();
            u_z_b_j = true;
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static void um_a_142(Integer var0, UCls_j var1) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
//#else
    private static void um_a_147(Integer var0, UCls_j var1) {
        if (u_hashtable_a_j == null) {
            um_a_145(null, 0);
//#endif
        } else if (var1 == null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            um_a_141(var0, 1);
//#else
            um_a_145(var0, 1);
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_141(var0, 2);
//#else
            if (u_hashtable_a_j.put(var0, var1) != null) {
                um_a_145(var0, 2);
//#endif
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static UCls_j um_a_139(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
//#else
    private static UCls_j um_a_144(Integer var0) {
        if (u_hashtable_a_j == null) {
            um_a_145(null, 0);
//#endif
            return null;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return (UCls_j)u_hashtable_a.get(var0);
//#else
            return (UCls_j)u_hashtable_a_j.get(var0);
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static UCls_j um_b_243(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
//#else
    private static UCls_j um_b_244(Integer var0) {
        if (u_hashtable_a_j == null) {
            um_a_145(null, 0);
//#endif
            return null;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return (UCls_j)u_hashtable_a.remove(var0);
//#else
            return (UCls_j)u_hashtable_a_j.remove(var0);
//#endif
        }
    }

    private static Integer um_a_111(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static void um_a_141(Integer var0, int var1) {
//#else
    private static void um_a_145(Integer var0, int var1) {
//#endif
        if (var0 != null) {
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int um_a_135(UCls_j var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#else
    private static int um_a_139(UCls_j var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#endif
        AnimatedSprite var4;
        if (((var3) != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var4 = RacingGame.u_aoh_b[var1];
//#else
            var4 = RacingGame.u_aoq_b[var1];
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var4 = RacingGame.u_aoh_a[var1];
//#else
            var4 = RacingGame.menuSprites[var1];
//#endif
        }

        if (var0.u_aai_a_j == null) {
            var0.u_aai_a_j = new int[var4.paletteCount][];
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.u_aai_a_j.length && var0.u_aai_a_j[var2] == null) {
            if (var0.u_aai_a_j[var2] == null) {
                var0.u_aai_a_j[var2] = new int[var4.palettes[var2].length];
                System.arraycopy(var4.palettes[var2], 0, var0.u_aai_a_j[var2], 0, var4.palettes[var2].length);
            }

            for (int var5 = 0; var5 < var4.palettes[var2].length; var5++) {
                if ((var4.palettes[var2][var5] & 0xFF000000) == 0) {
                    var3 = (var5);
                    break;
                }
            }
        }

        return var3;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_80(int var0, int var1) {
        um_a_115(var0, var1, null, -1, false, u_z_b_j);
    }

//#else
//#endif
    public static void um_a_83(int var0, int var1, int var2) {
//#if DEV_K850I_600KB
        um_a_115(var0, var1, null, 4, false, u_z_b_j);
//#else
        um_a_115(var0, var1, null, 6, false, u_z_b_j);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_116(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_115(var0, var1, null, -1, true, false);
    }

    public static void um_a_114(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_115(var0, var1, null, 6, true, u_z_b_j);
    }

    private static void um_a_115(int var0, int var1, int[] var2, int var3, boolean var4, boolean param5) { int var5 = param5 ? 1 : 0;
        if (((var5) != 0)) {
//#else
    private static void um_a_115(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
        if (var5) {
//#endif
            if (var3 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                boolean var6 = (var5 != 0);
                boolean var7 = var4;
                var5 = var3;
                int[] var8 = var2;
                int var9 = var1;
                var1 = var0;
                AnimatedSprite var10;
                if (var7) {
                    var10 = RacingGame.u_aoh_b[var1];
//#else
                var5 = var5;
                var4 = (var4);
                var3 = var3;
                var2 = var2;
                var1 = var1;
                var0 = var0;
                AnimatedSprite var6;
                if (((var4) != 0)) {
                    var6 = RacingGame.u_aoq_b[var0];
//#endif
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var10 = RacingGame.u_aoh_a[var1];
//#else
                    var6 = RacingGame.menuSprites[var0];
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                int var11 = var10.paletteCount;
                int var12 = var10.um_e_291();
                if (var8 != null) {
                    var12 = var8[0];
                }
//#else
                int var7 = var6.paletteCount;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                UCls_j var13;
                if ((var13 = um_a_139(um_a_111(var1, var9, false, var7))) == null) {
                    (var13 = new UCls_j(var6)).u_as_a_j = new short[var5 << 2];
                    var13.u_aaimage_a_j = new Image[var11][];
                }

                short[] var14 = var13.u_as_a_j;
                Image[][] var15 = var13.u_aaimage_a_j;
                if (var13.u_aaimage_a_j[var12] == null) {
                    int[] var16 = new int[4];
                    int var17 = var9;
                    var10.um_a_202(var16, var9, 0, 0, 0);
                    int var18 = var16[0];
                    int var19 = var16[1];
                    int var20 = var16[2] - var18;
                    int var21 = var16[3] - var19;
                    if (var20 * var21 > RacingGame.u_ai_p.length) {
                        RacingGame.u_ai_p = null;
                        AnimatedSprite.u_ai_a_h = null;
                        System.gc();
                        AnimatedSprite.u_ai_a_h = RacingGame.u_ai_p = new int[var20 * var21];
//#else
                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    Graphics var22;
                    Image var23;
                    int var24 = (var22 = (var23 = Image.createImage(var20, var21)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var22.setColor(16711935);
                    var22.fillRect(0, 0, var20, var21);
                    if (var8 != null) {
                        var10.um_a_74(var8[0]);
//#else
                    UCls_j var10;
                    if ((var10 = um_a_144(um_a_111(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new UCls_j(var5)).u_as_a_j = new short[var3 << 2];
                        var10.u_aaimage_a_j = new Image[var7][];
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var25 = -var18;
                    int var26 = -var19;
                    int var27 = var25;
                    var22 = var22;
                    var10.um_a_165(var22, var17, var27, var26, 0, 0, 0);
                    RacingGame.getImageRgb(var23, RacingGame.u_ai_p, 0, var20, 0, 0, var20, var21);
                    System.gc();
                    int[] var28 = new int[var20 * var21];
                    var15[var12] = new Image[var5];
//#else
                    short[] var11 = var10.u_as_a_j;
                    Image[][] var12 = var10.u_aaimage_a_j;
                    if (var10.u_aaimage_a_j[var9] != null) {
                        break;
                    }
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var29 = 0; var29 < var5; var29++) {
                        int var30;
                        int var31 = ((var30 = var29 + 1) << 12) / var5;
                        int var32 = GameEngine.fixedToInt(var20 * var31);
                        int var33 = GameEngine.fixedToInt(var21 * var31);
                        if (var32 < 1) {
                            var32 = 1;
//#else
                    int[] var13 = new int[4];
                    int var14 = var1;
                    var6.um_a_202(var13, var1, 0, 0, 0);
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.u_ai_a_q = null;
                        System.gc();
                        AnimatedSprite.u_ai_a_q = RacingGame.u_ai_r = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
                    var6.um_a_74(var9);
                    if (var2 != null) {
                        var6.um_a_74(var2[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    var20 = var20;
                    var6.um_a_169(var20, var14, var24, var23, 0, 0, 0);
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    System.gc();
                    int[] var25 = new int[var17 * var18];
                    var12[var9] = new Image[var3];

                    for (int var26 = 0; var26 < var3; var26++) {
                        int var27 = ((var16 = var26 + 1) << 12) / var3;
                        int var28 = GameEngine.fixedToInt(var17 * var27);
                        int var29 = GameEngine.fixedToInt(var18 * var27);
                        if (var28 < 1) {
                            var28 = 1;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (var33 < 1) {
                            var33 = 1;
//#else
                        if (var29 < 1) {
                            var29 = 1;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var14[var29 << 2] = (short)var32;
                        var14[(var29 << 2) + 1] = (short)var33;
                        var14[(var29 << 2) + 2] = (short)GameEngine.fixedToInt(var16[0] * var31);
                        var14[(var29 << 2) + 3] = (short)GameEngine.fixedToInt(var16[1] * var31);
//#else
                        var11[var26 << 2] = (short)var28;
                        var11[(var26 << 2) + 1] = (short)var29;
                        var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var27);
                        var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var27);
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        for (int var34 = 0; var34 < var33; var34++) {
                            for (int var35 = 0; var35 < var32; var35++) {
                                int var36;
                                var18 = ((var36 = var35 - (var32 >> 1)) << 12) / var31 + (var20 >> 1);
                                int var37;
                                var19 = ((var37 = var34 - (var33 >> 1)) << 12) / var31 + (var21 >> 1);
                                if (var18 < 0) {
                                    var18 = 0;
//#else
                        for (int var30 = 0; var30 < var29; var30++) {
                            for (int var31 = 0; var31 < var28; var31++) {
                                var15 = ((var14 = var31 - (var28 >> 1)) << 12) / var27 + (var17 >> 1);
                                int var32;
                                var16 = ((var32 = var30 - (var29 >> 1)) << 12) / var27 + (var18 >> 1);
                                if (var15 < 0) {
                                    var15 = 0;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var18 >= var20) {
                                    var18 = var20 - 1;
//#else
                                if (var15 >= var17) {
                                    var15 = var17 - 1;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var19 < 0) {
                                    var19 = 0;
//#else
                                if (var16 < 0) {
                                    var16 = 0;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var19 >= var21) {
                                    var19 = var21 - 1;
//#else
                                if (var16 >= var18) {
                                    var16 = var18 - 1;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                int var38;
                                if (((var38 = RacingGame.u_ai_p[var18 + var19 * var20]) & 16777215) == var24) {
                                    var38 = 16711935;
//#else
                                if (((var15 = RacingGame.u_ai_r[var15 + var16 * var17]) & 16777215) == var21) {
                                    var15 = 16711935;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var28[var35 + var34 * var32] = var38;
//#else
                                var25[var31 + var30 * var28] = var15;
//#endif
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var15[var12][var29] = Image.createRGBImage(var28, var32, var33, true);
//#else
                        var12[var9][var26] = Image.createRGBImage(var25, var28, var29, true);
//#endif
                    }

                    System.gc();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    um_a_142(um_a_111(var1, var9, false, var7), var13);
//#else
                    um_a_147(um_a_111(var0, var1, false, ((var4) != 0)), var10);
                    if (var2 != null) {
                        break;
                    }
//#endif
                }
            }
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            boolean var39 = (var5 != 0);
            boolean var40 = var4;
            int[] var41 = var2;
            int var42 = var1;
            var1 = var0;
            UCls_j var43;
            if ((var43 = um_a_139(um_a_111(var0, var42, false, var40))) == null) {
                (var43 = new UCls_j(var39)).u_i_a_j = -1;
//#else
            boolean var33 = var5;
            boolean var34 = (var4 != 0);
            var2 = var2;
            var1 = var1;
            var0 = var0;
            UCls_j var35;
            if ((var35 = um_a_144(um_a_111(var0, var1, false, var34))) == null) {
                var35 = new UCls_j(var33);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            AnimatedSprite var44;
            if (var40) {
                var44 = RacingGame.u_aoh_b[var1];
//#else
            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.u_aoq_b[var0];
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var44 = RacingGame.u_aoh_a[var1];
//#else
                var36 = RacingGame.menuSprites[var0];
//#endif
            }

//#if DEV_W910I_1MB
            int var45 = 0;
            if (var44.u_ab_g != null) {
                if (var41 == null) {
                    for (int var46 = 0; var46 < var44.paletteCount; var46++) {
                        var45 = um_a_135(var43, var1, var46, var40);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            int var37 = 0;
            if (var36.u_ab_g_q != null) {
                if (var2 == null) {
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_139(var35, var0, var38, var34);
//#elif DEV_W910I_600KB
            int var45 = 0;
            if (var44.u_ab_g_h != null) {
                if (var41 == null) {
                    for (int var46 = 0; var46 < var44.paletteCount; var46++) {
                        var45 = um_a_135(var43, var1, var46, var40);
//#else
            int var37 = 0;
            if (var36.u_ab_g != null) {
                if (var2 == null) {
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_139(var35, var0, var38, var34);
//#endif
                    }
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var47 = 0; var47 < var41.length; var47++) {
                        var45 = um_a_135(var43, var1, var41[var47], var40);
//#else
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_139(var35, var0, var2[var39], var34);
//#endif
                    }
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var48 = 0;
            int[] var49 = new int[4];
            var44.um_a_202(var49, var42, 0, 0, 0);
            int var50 = var49[0];
            int var51 = var49[1];
            int var52 = var49[2] - var49[0];
            int var53 = var49[3] - var49[1];
//#else
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_202(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
//#endif
            System.gc();
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var49 = new int[var52 * var53];
//#else
            var41 = new int[var44 * var45];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var54 = 0; var54 < var49.length; var54++) {
                var49[var54] = var45;
//#else
            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            byte var55 = var44.u_ab_c_h[var42];
            int var56 = var44.u_as_a_h[var42];
//#else
            byte var47 = var36.u_ab_c_q[var1];
            int var48 = var36.u_as_a_q[var1];
//#endif

//#if DEV_W910I_1MB
            for (int var57 = 0; var57 < var55; var57++) {
                int var58 = var44.u_ab_d_h[var56] & 255;
                if (var44.u_ab_h_h[var58] == 0) {
                    int var59 = var44.u_as_b_h[var56] - var50;
                    int var60 = var44.u_as_c_h[var56] - var51;
                    byte var61 = var44.u_ab_e_h[var56];
                    byte var62 = var44.u_ab_a_h[var58];
                    byte var63 = var44.u_ab_b_h[var58];
                    boolean var64 = (var61 & 1) != 0;
                    boolean var65 = (var61 & 2) != 0;
                    if (var44.u_ab_g != null) {
                        var48 = var58;
                        AnimatedSprite var66 = var44;
                        int var67 = var48;
                        int var68 = var44.u_ai_b_h[var67];
                        var58 = var66.um_b_221(var48);
                        int var69 = var66.um_c_254(var48);
                        byte[] var70 = var66.u_ab_g;
                        int var71 = 0;
                        if ((var67 = var58 * var69) > RacingGame.u_ai_p.length) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d_q[var48] & 255;
                if (var36.u_ab_h_q[var50] == 0) {
                    int var51 = var36.u_as_b_q[var48] - var42;
                    int var52 = var36.u_as_c_q[var48] - var43;
                    int var53 = var36.u_ab_e_q[var48];
                    byte var54 = var36.u_ab_a_q[var50];
                    int var55 = var36.u_ab_b_q[var50];
                    boolean var56 = (var53 & 1) != 0;
                    boolean var57b = (var53 & 2) != 0;
                    byte var57;
                    if (var36.u_ab_g_q != null) {
                        var4 = var50;
                        AnimatedSprite var58 = var36;
                        var53 = var4;
                        int var59 = var36.u_ai_b_q[var53];
                        int var60 = var58.um_b_221(var4);
                        var4 = var58.um_c_254(var4);
                        byte[] var61 = var58.u_ab_g_q;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
//#elif DEV_W910I_600KB
            for (int var57 = 0; var57 < var55; var57++) {
                int var58 = var44.u_ab_d_h[var56] & 255;
                if (var44.u_ab_h_h[var58] == 0) {
                    int var59 = var44.u_as_b_h[var56] - var50;
                    int var60 = var44.u_as_c_h[var56] - var51;
                    byte var61 = var44.u_ab_e_h[var56];
                    byte var62 = var44.u_ab_a_h[var58];
                    byte var63 = var44.u_ab_b_h[var58];
                    boolean var64 = (var61 & 1) != 0;
                    boolean var65 = (var61 & 2) != 0;
                    if (var44.u_ab_g_h != null) {
                        var48 = var58;
                        AnimatedSprite var66 = var44;
                        int var67 = var48;
                        int var68 = var44.u_ai_b_h[var67];
                        var58 = var66.um_b_221(var48);
                        int var69 = var66.um_c_254(var48);
                        byte[] var70 = var66.u_ab_g_h;
                        int var71 = 0;
                        if ((var67 = var58 * var69) > RacingGame.u_ai_p.length) {
//#else
            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d_q[var48] & 255;
                if (var36.u_ab_h_q[var50] == 0) {
                    int var51 = var36.u_as_b_q[var48] - var42;
                    int var52 = var36.u_as_c_q[var48] - var43;
                    int var53 = var36.u_ab_e_q[var48];
                    byte var54 = var36.u_ab_a_q[var50];
                    int var55 = var36.u_ab_b_q[var50];
                    boolean var56 = (var53 & 1) != 0;
                    boolean var57b = (var53 & 2) != 0;
                    byte var57;
                    if (var36.u_ab_g != null) {
                        var4 = var50;
                        AnimatedSprite var58 = var36;
                        var53 = var4;
                        int var59 = var36.u_ai_b_q[var53];
                        int var60 = var58.um_b_221(var4);
                        var4 = var58.um_c_254(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
//#endif
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                .append(var58)
//#else
                                .append(var60)
//#endif
                                .append(" x ")
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                .append(var69)
//#else
                                .append(var4)
//#endif
                                .append(" = ")
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                .append(var67)
//#else
                                .append(var63)
//#endif
                                .append(" > ")
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                .append(RacingGame.u_ai_p.length)
//#else
                                .append(RacingGame.u_ai_r.length)
//#endif
                                .append(") !!!");
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        int[] var72 = RacingGame.u_ai_p;
                        if (var66.u_s_a == 25840) {
                            while (var71 < var67) {
                                int var73;
                                var48 = (var73 = var70[var68++] & 255) & var66.u_i_d_h;
                                var73 >>= var66.u_i_e_h;
//#else
                        int[] var64 = RacingGame.u_ai_r;
                        if (var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_d_q;
                                var50 >>= var58.u_i_e_q;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                while (var73-- >= 0) {
                                    var72[var71++] = var48;
//#else
                                while (var50-- >= 0) {
                                    var64[var62++] = var65;
//#endif
                                }
                            }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        } else if (var66.u_s_a == 10225) {
                            while (var71 < var67) {
                                int var74;
                                if ((var74 = var70[var68++] & 255) > 127) {
                                    var48 = var70[var68++] & 255;
                                    var74 -= 128;
//#else
                        } else if (var58.u_s_a == 10225) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    int var66 = var61[var59++] & 255;
                                    var50 -= 128;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    while (var74-- > 0) {
                                        var72[var71++] = var48;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var66;
//#endif
                                    }
                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    var72[var71++] = var74;
//#else
                                    var64[var62++] = var50;
//#endif
                                }
                            }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        } else if (var66.u_s_a != 22258) {
                            if (var66.u_s_a == 5632) {
                                while (var71 < var67) {
                                    byte var75 = var70[var68++];
                                    var72[var71++] = var75 >> 4 & 15;
                                    var72[var71++] = var75 & 15;
//#else
                        } else if (var58.u_s_a != 22258) {
                            if (var58.u_s_a == 5632) {
                                while (var62 < var63) {
                                    byte var67 = var61[var59++];
                                    var64[var62++] = var67 >> 4 & 15;
                                    var64[var62++] = var67 & 15;
//#endif
                                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var66.u_s_a == 1024) {
                                while (var71 < var67) {
                                    byte var76 = var70[var68++];
                                    var72[var71++] = var76 >> 6 & 3;
                                    var72[var71++] = var76 >> 4 & 3;
                                    var72[var71++] = var76 >> 2 & 3;
                                    var72[var71++] = var76 & 3;
//#else
                            } else if (var58.u_s_a == 1024) {
                                while (var62 < var63) {
                                    byte var68 = var61[var59++];
                                    var64[var62++] = var68 >> 6 & 3;
                                    var64[var62++] = var68 >> 4 & 3;
                                    var64[var62++] = var68 >> 2 & 3;
                                    var64[var62++] = var68 & 3;
//#endif
                                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var66.u_s_a == 512) {
                                while (var71 < var67) {
                                    byte var77 = var70[var68++];
                                    var72[var71++] = var77 >> 7 & 1;
                                    var72[var71++] = var77 >> 6 & 1;
                                    var72[var71++] = var77 >> 5 & 1;
                                    var72[var71++] = var77 >> 4 & 1;
                                    var72[var71++] = var77 >> 3 & 1;
                                    var72[var71++] = var77 >> 2 & 1;
                                    var72[var71++] = var77 >> 1 & 1;
                                    var72[var71++] = var77 & 1;
//#else
                            } else if (var58.u_s_a == 512) {
                                while (var62 < var63) {
                                    byte var69 = var61[var59++];
                                    var64[var62++] = var69 >> 7 & 1;
                                    var64[var62++] = var69 >> 6 & 1;
                                    var64[var62++] = var69 >> 5 & 1;
                                    var64[var62++] = var69 >> 4 & 1;
                                    var64[var62++] = var69 >> 3 & 1;
                                    var64[var62++] = var69 >> 2 & 1;
                                    var64[var62++] = var69 >> 1 & 1;
                                    var64[var62++] = var69 & 1;
//#endif
                                }
                            } else {
                                new StringBuffer()
                                    .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    .append(var66.u_s_a);
//#else
                                    .append(var58.u_s_a);
//#endif
                            }
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            while (var71 < var67) {
                                int var78;
                                if ((var78 = var70[var68++] & 255) > 127) {
                                    var78 -= 128;
//#else
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    var50 -= 128;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    while (var78-- > 0) {
                                        var72[var71++] = var70[var68++] & 255;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var61[var59++] & 255;
//#endif
                                    }
                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    var48 = var70[var68++] & 255;
//#else
                                    int var70 = var61[var59++] & 255;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    while (var78-- > 0) {
                                        var72[var71++] = var48;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var70;
//#endif
                                    }
                                }
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var48 = 1;
                    } else if (var44.u_aaimage_a != null && var44.u_aaimage_a[var44.um_e_291()] != null && var44.u_aaimage_a[var44.um_e_291()][var58] != null) {
                        RacingGame.getImageRgb(var44.u_aaimage_a[var44.um_e_291()][var58], RacingGame.u_ai_p, 0, var62, 0, 0, var62, var63);
                        var48 = 0;
                        var43.u_i_a_j = var44.um_e_291();
//#else
                        var40 = true;
                    } else if (var36.u_aaimage_a_q != null && var36.u_aaimage_a_q[var36.um_e_291()] != null && var36.u_aaimage_a_q[var36.um_e_291()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a_q[var36.um_e_291()][var50], RacingGame.u_ai_r, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var79 = 0;
                    int var80;
                    byte var81;
                    if (var65) {
                        var80 = var63 - 1;
                        var81 = -1;
                        var63 = -1;
//#else
                    int var71 = 0;
                    int var72;
                    byte var73;
                    if (var57b) {
                        var72 = var55 - 1;
                        var57 = -1;
                        var73 = -1;
//#endif
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var80 = 0;
                        var81 = var63;
                        var63 = 1;
//#else
                        var72 = 0;
                        var57 = (byte)var55;
                        var73 = 1;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (; var80 != var81; var80 += var63) {
                        int var82 = (var60 + var80) * var52 + var59;
                        if (!var64) {
                            for (int var83 = var62; var83-- > 0; var82++) {
                                if (((var48) != 0)) {
                                    if (RacingGame.u_ai_p[var79] != var45) {
                                        var49[var82] = RacingGame.u_ai_p[var79];
//#else
                    for (; var72 != var57; var72 += var73) {
                        var55 = (var52 + var72) * var44 + var51;
                        if (!var56) {
                            for (int var74 = var54; var74-- > 0; var55++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71] != var37) {
                                        var41[var55] = RacingGame.u_ai_r[var71];
//#endif
                                    }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                } else if ((RacingGame.u_ai_p[var79] & 0xFF000000) != 0) {
                                    var49[var82] = RacingGame.u_ai_p[var79];
//#else
                                } else if ((RacingGame.u_ai_r[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71];
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var79++;
//#else
                                var71++;
//#endif
                            }
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var79 += var62 - 1;
//#else
                            var71 += var54 - 1;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            for (int var84 = 0; var84 < var62; var84++) {
                                if (((var48) != 0)) {
                                    if (RacingGame.u_ai_p[var79 - var84] != var45) {
                                        var49[var82] = RacingGame.u_ai_p[var79 - var84];
//#else
                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.u_ai_r[var71 - var75];
//#endif
                                    }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                } else if ((RacingGame.u_ai_p[var79 - var84] & 0xFF000000) != 0) {
                                    var49[var82] = RacingGame.u_ai_p[var79 - var84];
//#else
                                } else if ((RacingGame.u_ai_r[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71 - var75];
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var82++;
//#else
                                var55++;
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var79++;
//#else
                            var71++;
//#endif
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var56++;
//#else
                    var48++;
//#endif
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (((var48) != 0)) {
                if (var43.u_ab_a_j == null) {
                    var43.u_ab_a_j = new byte[var49.length];
//#else
            if (var40) {
                if (var35.u_ab_a_j == null) {
                    var35.u_ab_a_j = new byte[var41.length];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var85 = 0; var85 < var49.length; var85++) {
                        var43.u_ab_a_j[var85] = (byte)var49[var85];
//#else
                    for (int var76 = 0; var76 < var41.length; var76++) {
                        var35.u_ab_a_j[var76] = (byte)var41[var76];
//#endif
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var41 == null) {
                    for (int var86 = 0; var86 < var44.paletteCount; var86++) {
                        um_a_135(var43, var1, var86, var40);
//#else
                if (var2 == null) {
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_139(var35, var0, var77, var34);
//#endif
                    }
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var87 = 0; var87 < var41.length; var87++) {
                        um_a_135(var43, var1, var41[var87], var40);
//#else
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_139(var35, var0, var2[var78], var34);
//#endif
                    }
                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
            } else {
                var43.u_ai_a_j = var49;
//#else
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            var43.u_as_a_j = new short[4];
            var43.u_as_a_j[0] = (short)var52;
            var43.u_as_a_j[1] = (short)var53;
            var43.u_as_a_j[2] = (short)var50;
            var43.u_as_a_j[3] = (short)var51;
            um_a_142(um_a_111(var1, var42, false, var40), var43);
            if (var4) {
                AnimatedSprite var88;
                (var88 = RacingGame.u_aoh_b[var0]).um_a_182(true);
            }
//#else
            var35.u_as_a_j = new short[4];
            var35.u_as_a_j[0] = (short)var44;
            var35.u_as_a_j[1] = (short)var45;
            var35.u_as_a_j[2] = (short)var42;
            var35.u_as_a_j[3] = (short)var43;
            um_a_147(um_a_111(var0, var1, false, var34), var35);
//#endif
        }
    }

//#if DEV_W910I_1MB
    public static void um_b_227(int var0, int var1) {
        um_b_239(72, 0, null, -1, false, u_z_b_j);
    }

//#elif DEV_W910I_600KB
    public static void um_b_227(int var0, int var1) {
        um_b_239(52, 0, null, -1, false, u_z_b_j);
    }

//#else
//#endif
    public static void um_b_230(int var0, int var1, int var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        um_b_239(var0, var1, null, var2, false, u_z_b_j);
    }
//#elif DEV_K850I_600KB
        boolean var3 = u_z_b_j;
        boolean var4 = false;
        byte var5 = 4;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_j var7 = new UCls_j(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_69(var1);
        var7.u_i_a_j = var9;
        var7.u_as_b_j = new short[var9 * 5];
//#else
        boolean var3 = u_z_b_j;
        boolean var4 = false;
        byte var5 = 6;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_j var7 = new UCls_j(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_69(var1);
        var7.u_i_a_j = var9;
        var7.u_as_b_j = new short[var9 * 5];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_b_238(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_239(var0, 0, null, 6, true, u_z_b_j);
    }

    private static void um_b_239(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        UCls_j var6 = new UCls_j(var5);
        AnimatedSprite var7;
        if (var4) {
            var7 = RacingGame.u_aoh_b[var0];
        } else {
            var7 = RacingGame.u_aoh_a[var0];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_280(var1, var10);
            um_a_115(var0, var11, null, var5, false, var3);
            var7.u_as_b_j[var10 * 5] = (short)var8.um_a_79(var1, var10);
            var7.u_as_b_j[var10 * 5 + 1] = (short)var8.um_d_275(var8.u_as_d_q[var1] + var10);
            var7.u_as_b_j[var10 * 5 + 2] = (short)var8.um_e_293(var8.u_as_d_q[var1] + var10);
            var7.u_as_b_j[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d_q[var1] + var10];
            var7.u_as_b_j[var10 * 5 + 4] = (short)var11;
//#else
        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_280(var1, var10);
            um_a_115(var0, var11, null, var5, false, var3);
            var7.u_as_b_j[var10 * 5] = (short)var8.um_a_79(var1, var10);
            var7.u_as_b_j[var10 * 5 + 1] = (short)var8.um_d_275(var8.u_as_d_q[var1] + var10);
            var7.u_as_b_j[var10 * 5 + 2] = (short)var8.um_e_293(var8.u_as_d_q[var1] + var10);
            var7.u_as_b_j[var10 * 5 + 3] = var8.u_ab_f_q[var8.u_as_d_q[var1] + var10];
            var7.u_as_b_j[var10 * 5 + 4] = (short)var11;
//#endif
        }

//#if DEV_W910I_1MB
        int var8 = var7.um_a_69(var1);
        var6.u_i_b_j = var8;
        var6.u_as_b_j = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = var7.um_d_280(var1, var9);
            um_a_115(var0, var10, var2, var3, var4, var5);
            var6.u_as_b_j[var9 * 5] = (short)var7.um_a_79(var1, var9);
            var6.u_as_b_j[var9 * 5 + 1] = (short)var7.um_d_275(var7.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 2] = (short)var7.um_e_293(var7.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 3] = var7.u_ab_f_h[var7.u_as_d_h[var1] + var9];
            var6.u_as_b_j[var9 * 5 + 4] = (short)var10;
        }

        um_a_142(um_a_111(var0, var1, true, var4), var6);
//#elif DEV_W910I_600KB
        int var8 = var7.um_a_69(var1);
        var6.u_i_b_j = var8;
        var6.u_as_b_j = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = var7.um_d_280(var1, var9);
            um_a_115(var0, var10, var2, var3, var4, var5);
            var6.u_as_b_j[var9 * 5] = (short)var7.um_a_79(var1, var9);
            var6.u_as_b_j[var9 * 5 + 1] = (short)var7.um_d_275(var7.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 2] = (short)var7.um_e_293(var7.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d_h[var1] + var9];
            var6.u_as_b_j[var9 * 5 + 4] = (short)var10;
        }

        um_a_142(um_a_111(var0, var1, true, var4), var6);
//#else
        um_a_147(um_a_111(var0, var1, true, false), var7);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_c_260(int var0, int var1) {
        um_a_108(var0, var1, false);
//#else
    public static void um_a_80(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        um_b_244(um_a_111(var0, var1, false, false));
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_108(int var0, int var1, boolean var2) {
        um_b_243(um_a_111(var0, var1, false, var2));
    }

    public static void um_d_281(int var0, int var1) {
        um_b_237(var0, var1, false);
    }

    public static void um_b_237(int var0, int var1, boolean var2) {
//#else
    public static void um_b_227(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
//#endif
        UCls_j var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if ((var3 = um_a_139(um_a_111(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b_j; var4++) {
                um_b_243(um_a_111(var0, var3.u_as_b_j[var4 * 5 + 4], false, var2));
//#else
        if ((var3 = um_a_144(um_a_111(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.u_i_a_j; var4++) {
                um_b_244(um_a_111(var0, var3.u_as_b_j[var4 * 5 + 4], false, false));
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            um_b_243(um_a_111(var0, var1, true, var2));
//#else
            um_b_244(um_a_111(var0, var1, true, false));
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_99(var0, var1, var2, var3, var4, var5, false, 0, false);
    }

    public static void um_a_99(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
        UCls_j var9;
        if ((var9 = um_a_139(um_a_111(var0, var1, false, var6))) != null) {
            var6 = (var8 != 0);
            int var10 = var7;
            int var11 = var5;
            int var12 = var4;
            int var13 = var3;
            var1 = var2;
            UCls_j var14 = var9;
            var7 = u_i_c_j;
            if (var6) {
                var8 = 0;
            } else {
                var8 = ((u_z_c_j) ? 1 : 0);
            }

            int var15 = u_i_d_j;
            if (var10 == 0) {
                var10 = u_i_d_j;
            }

            int[] var16 = null;
            byte[] var17 = null;
            int[] var18 = null;
            int[] var19 = null;
            if (var14.u_ab_a_j != null && (var14.u_ai_a_j == null || var7 != var14.u_i_a_j)) {
                if (var7 > var14.u_aai_a_j.length - 1) {
                    var7 = 0;
//#else
    public static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        UCls_j var7;
        if ((var7 = um_a_144(um_a_111(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a_j) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_j var11 = var7;
                Image[] var12;
                var6 = (var12 = var7.u_aaimage_a_j[u_i_b_j]).length;
                if (var1 > GameEngine.FIXED_ONE) {
                    var1 = GameEngine.FIXED_ONE;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var16 = var14.u_aai_a_j[var7];
                if (((var8) != 0)) {
                    if (var7 + 1 <= var14.u_aai_a_j.length - 1) {
                        if (var15 != -1) {
                            var18 = new int[var14.u_aai_a_j[var7 + 1].length];

                            for (int var20 = 0; var20 < var18.length; var20++) {
                                var18[var20] = (var14.u_aai_a_j[var7 + 1][var20] & 0xFF) * var15 >> 8;
                            }
                        } else {
                            var18 = var14.u_aai_a_j[var7 + 1];
                        }
                    } else {
                        var8 = 0;
                    }
                }

                var17 = var14.u_ab_a_j;
            } else {
                var19 = var14.u_ai_a_j;
            }

            var7 = var14.u_as_a_j[0] & '\uffff';
            var15 = var14.u_as_a_j[1] & '\uffff';
            int var21 = var14.u_as_a_j[2];
            int var22 = var14.u_as_a_j[3];
            int var23 = 0;
            int var24 = 0;
            int var25 = 0;
            int var26 = 0;
            int var27 = GameEngine.fixedToInt(var21 * var1);
            int var28 = GameEngine.fixedToInt(var22 * var1);
            int var29 = GameEngine.fixedToInt((var7 + var21) * var1);
            int var30 = GameEngine.fixedToInt((var15 + var22) * var1);
            var22 = var29 - var27;
            var21 = var30 - var28;
            if (var22 != 0 && var21 != 0) {
                int var31;
                byte var32;
                int var33;
                if ((var11 & 1) == 0) {
                    if (var13 + var29 > GameEngine.canvasWidth) {
                        var25 = var13 + var29 - GameEngine.canvasWidth;
                    }

                    if (var13 + var27 < 0) {
                        var23 = -(var13 + var27);
                        var13 += var23;
                    }

                    var31 = var23;
                    var33 = var22 - var25;
                    var32 = 1;
                    var2 = var13 + var27;
                } else {
                    if (var13 - var27 > GameEngine.canvasWidth) {
                        var23 = var13 - var27 - GameEngine.canvasWidth;
                    }

                    if (var13 - var29 < 0) {
                        var25 = -(var13 - var29);
                        var13 += var25;
                    }

                    var31 = var22 - 1 - var25;
                    var33 = var23 - 1;
                    var32 = -1;
                    var2 = var13 - var29;
                }

                int var34;
                byte var35;
                if ((var11 & 2) == 0) {
                    if (var12 + var30 > GameEngine.canvasHeight) {
                        var26 = var12 + var30 - GameEngine.canvasHeight;
                    }

                    if (var12 + var28 < 0) {
                        var24 = -(var12 + var28);
                        var12 += var24;
                    }

                    var4 = var24;
                    var34 = var21 - var26;
                    var35 = 1;
                    var3 = var12 + var28;
                } else {
                    if (var12 - var28 > GameEngine.canvasHeight) {
                        var24 = var12 - var28 - GameEngine.canvasHeight;
                    }

                    if (var12 - var30 < 0) {
                        var26 = -(var12 - var30);
                        var12 += var26;
                    }

                    var4 = var21 - 1 - var26;
                    var34 = var24 - 1;
                    var35 = -1;
                    var3 = var12 - var30;
                }

                if ((var22 - var23 - var25) * (var21 - var24 - var26) < RacingGame.u_ai_p.length) {
                    if (var22 - var23 - var25 <= 0 || var21 - var24 - var26 <= 0) {
                        return;
                    }

                    var27 = var31;
                    var4 = var4;
                    var30 = var28 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                    if (var32 > 0) {
                        var31 = var27 * var28;
                    } else {
                        var31 = ((var1 = var7 - 1) << 12) - var25 * var28 + GameEngine.FIXED_ONE - 1;
                    }

                    int var36;
                    if (var35 > 0) {
                        var36 = var4 * var30;
                    } else {
                        int var37;
                        var36 = ((var37 = var15 - 1) << 12) - var26 * var30 + GameEngine.FIXED_ONE - 1;
                    }

                    var28 *= var32;
                    var30 *= var35;
                    int var38 = 0;
                    int var39 = var22 - var23 - var25;
                    int[] var40 = RacingGame.u_ai_p;
                    int var41 = 0;
                    if (var17 != null) {
                        int var42 = var4;
                        if (((var8) != 0)) {
                            while (var42 != var34) {
                                var1 = GameEngine.fixedToInt(var36);
                                var8 = var31;
                                int var43 = var1 * var7;
                                int var44 = var38;
                                if (var1 >= 0 && var1 < var15) {
                                    for (int var45 = var27; var45 != var33; var45 += var32) {
                                        var1 = var8 >> 12;
                                        var4 = (var18[var17[var1 + var43] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                        var40[var38] = var4 + (var16[var17[var1 + var43] & 0xFF] & 16777215);
                                        var38++;
                                        var8 += var28;
                                    }
                                } else if (var1 >= 0) {
                                    var41++;
                                }

                                var38 = var44 + var39;
                                var36 += var30;
                                var42 += var35;
                            }
                        } else {
                            while (var42 != var34) {
                                var1 = GameEngine.fixedToInt(var36);
                                var8 = (var31);
                                int var46 = var1 * var7;
                                int var47 = var38;
                                if (var1 >= 0 && var1 < var15) {
                                    for (int var48 = var27; var48 != var33; var48 += var32) {
                                        var1 = var8 >> 12;
                                        var40[var38] = var16[var17[var1 + var46] & 0xFF];
                                        var38++;
                                        var8 += var28;
                                    }
                                } else if (var1 >= 0) {
                                    var41++;
                                }

                                var38 = var47 + var39;
                                var36 += var30;
                                var42 += var35;
                            }
                        }
                    } else {
                        for (int var49 = var4; var49 != var34; var49 += var35) {
                            var1 = GameEngine.fixedToInt(var36);
                            var8 = (var31);
                            int var50 = var1 * var7;
                            int var51 = var38;
                            if (var1 >= 0 && var1 < var15) {
                                for (int var52 = var27; var52 != var33; var52 += var32) {
                                    var1 = var8 >> 12;
                                    var40[var38] = var19[var1 + var50];
                                    var38++;
                                    var8 += var28;
                                }
                            } else if (var1 >= 0) {
                                var41++;
                            }

                            var38 = var51 + var39;
                            var36 += var30;
                        }
                    }

                    if (var6) {
                        if (var10 != -1) {
                            for (int var53 = 0; var53 < var40.length; var53++) {
                                var40[var53] &= var10 << 24 | 16777215;
                            }
                        } else {
                            for (int var54 = 0; var54 < var40.length; var54++) {
                                if (var40[var54] != 16711935) {
                                    var40[var54] = -16777216;
                                }
                            }
                        }
                    }

                    int var55 = var22 - var23 - var25;
                    int var56 = var22 - var23 - var25;
                    int var57 = var21 - var24 - var26 - var41;
                    int var58 = var56;
                    int var59 = var3;
                    int var60 = var2;
                    int var61 = var55;
                    int[] var62 = var40;
                    Graphics var63 = GameEngine.graphics;
                    GameEngine.um_a_171(GameEngine.graphics, var62, 0, var61, var60, var59, var58, var57, true, true, 0);
                }
//#else
                int var13;
                var6 = (var13 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                short[] var14 = var11.u_as_a_j;
                var2 = var10 + var14[var6 + 2];
                var3 = var9 + var14[var6 + 3];
                Image var15;
                GameEngine.um_a_176(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c_q[var8], var2, var3, 20);
//#endif
            }
        }
    }

    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_j var11;
        if ((var11 = um_a_139(um_a_111(var0, var1, true, var8))) == null) {
//#else
        UCls_j var10;
        if ((var10 = um_a_144(um_a_111(var0, var1, true, var8))) == null) {
//#endif
            return true;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        boolean var12 = false;
        int var13 = 0;
//#else
        boolean var11 = false;
        int var12 = 0;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var14 = 0; var14 < var11.u_i_b_j; var14++) {
            var13 += var11.u_as_b_j[var14 * 5];
//#else
        for (int var13 = 0; var13 < var10.u_i_a_j; var13++) {
            var12 += var10.u_as_b_j[var13 * 5];
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var15 = 0;
        var6 = var6 * var13 / var7;
//#else
        int var14 = 0;
        var6 = var6 * var12 / var7;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var16 = 0; var16 < var11.u_i_b_j; var16++) {
            if ((var6 -= var11.u_as_b_j[var16 * 5]) < 0) {
                var15 = var16;
//#else
        for (int var15 = 0; var15 < var10.u_i_a_j; var15++) {
            if ((var6 -= var10.u_as_b_j[var15 * 5]) < 0) {
                var14 = var15;
//#endif
                break;
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var15 > var13 - 1) {
            var15 = var13 - 1;
            var12 = true;
//#else
        if (var14 > var12 - 1) {
            var14 = var12 - 1;
            var11 = true;
//#endif
        }

        if (var9) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_d_j = 255 - var15 * 255 / 12;
//#else
            u_i_c_j = 255 - var14 * 255 / 12;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        var7 = GameEngine.fixedToInt(var11.u_as_b_j[var15 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var11.u_as_b_j[var15 * 5 + 2] * var2);
//#else
        var7 = GameEngine.fixedToInt(var10.u_as_b_j[var14 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var10.u_as_b_j[var14 * 5 + 2] * var2);
//#endif
        if ((var5 & 1) != 0) {
            var3 -= var7;
        } else {
            var3 += var7;
        }

        if ((var5 & 2) != 0) {
            var4 -= var6;
        } else {
            var4 += var6;
        }

//#if DEV_W910I_1MB
        short var17 = var11.u_as_b_j[var15 * 5 + 4];
        um_a_99(var0, var17, var2, var3, var4, var11.u_as_b_j[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_j var11 = um_a_139(um_a_111(75, var1, true, false));
        int var12 = 0;
        var12 = var3 % var11.u_i_b_j;
        var2 = GameEngine.fixedToInt(var11.u_as_b_j[var12 * 5 + 1] * var4);
        var3 = GameEngine.fixedToInt(var11.u_as_b_j[var12 * 5 + 2] * var4);
        if ((var7 & 1) != 0) {
            var5 -= var2;
        } else {
            var5 += var2;
        }

        if ((var7 & 2) != 0) {
            var6 -= var3;
        } else {
            var6 += var3;
        }

        short var13 = var11.u_as_b_j[var12 * 5 + 4];
        um_a_99(75, var13, var4, var5, var6, var11.u_as_b_j[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            if (var3 > 0 && var2 < 240) {
                UCls_j var10;
                if ((var10 = um_a_139(um_a_111(var0, 0, false, true))) != null) {
                    var1 = u_i_c_j;
                    int var11 = (var8 & 1);
                    var9 = var10.u_as_a_j[0] & '\uffff';
                    int var12 = var10.u_as_a_j[1] & '\uffff';
                    int var13;
                    int var14 = var13 = var3 - var2;
                    int var15;
                    int var16 = (var15 = var9 << 12) / var13;
                    int var17 = 0;
                    if (((var11) != 0)) {
                        var17 = var15 - var16;
                        var16 = -var16;
                    }

                    int var18;
                    var11 = ((var18 = var5 - var4) << 12) / var13;
                    int var19;
                    var19 = ((var19 = var6 - var7) << 12) / var13;
                    int var20 = 0;
                    if (var5 != var4) {
                        var20 = (var14 << 12) / Math.abs(var18);
                    }

                    var14 = var4 << 12;
                    var18 = var7 << 12;
                    if (var2 < 0) {
                        int var21 = 0 - var2;
                        var13 -= var21;
                        if ((var17 += var16 * var21) < 0 || var17 >= var15) {
                            return;
                        }

                        var14 += var11 * var21;
                        var18 += var19 * var21;
                        var4 = GameEngine.fixedToInt(var14);
                        var7 = GameEngine.fixedToInt(var18);
                        var2 = 0;
                    }

                    int var22;
                    if ((var22 = GameEngine.fixedToInt(var17)) < 0 || var22 >= var9 || var13 <= 0) {
                        if (var22 < var9) {
                            return;
                        }

                        var22 = var9 - 1;
                    }

                    if (var3 > 240) {
                        int var23 = var3 - 240;
                        var13 -= var23;
                        var5 = GameEngine.fixedToInt((var5 << 12) - var11 * var23);
                        var6 = GameEngine.fixedToInt((var6 << 12) - var19 * var23);
                        var3 = 240;
                    }

                    if (var4 >= 320) {
                        int var24 = GameEngine.fixedToInt((var4 - 320 + 1) * var20);
                        var13 -= var24;
                        var2 += var24;
                        if ((var17 += var16 * var24) < 0 || var17 >= var15) {
                            return;
                        }

                        var7 = GameEngine.fixedToInt(var18 += var19 * var24);
                        var4 = 319;
                        var14 = 319 << 12;
                    }

                    if (var5 >= 320) {
                        int var25 = GameEngine.fixedToInt((var5 - 320 + 1) * var20);
                        var13 -= var25;
                        var3 = var2 + var13;
                        var6 = GameEngine.fixedToInt((var6 << 12) - var19 * var25);
                        var5 = 319;
                    }

                    if (var13 > 0) {
                        int var26;
                        if ((var26 = Math.min(var4, var5)) < 0) {
                            var26 = 0;
                        }

                        int var27;
                        if ((var27 = Math.max(var6, var7)) > 320) {
                            var27 = 320;
                        }

                        if ((var4 = var27 - var26) > 0) {
                            if ((var5 = var4 * var13) < RacingGame.u_ai_p.length) {
                                int[] var28 = null;
                                byte[] var29 = null;
                                int[] var30 = null;
                                if (var10.u_ab_a_j != null) {
                                    if (var1 > var10.u_aai_a_j.length - 1) {
                                        var1 = 0;
                                    }

                                    var28 = var10.u_aai_a_j[var1];
                                    var29 = var10.u_ab_a_j;
                                } else {
                                    var30 = var10.u_ai_a_j;
                                }

                                var1 = GameEngine.fixedToInt(var14);
                                var15 = GameEngine.fixedToInt(var18);
                                int[] var31 = RacingGame.u_ai_p;
                                if (var28 != null) {
                                    for (int var32 = var2; var32 < var3; var32++) {
                                        if (var15 >= var26 && var1 < var27) {
                                            int var33 = var32 - var2;

                                            for (int var34 = var1 - var26 - 1; var34 >= 0; var34--) {
                                                var31[var33] = 0;
                                                var33 += var13;
                                            }

                                            var33 = (var4 - 1) * var13 + var32 - var2;

                                            for (int var35 = var27 - var15 - 1; var35 >= 0; var35--) {
                                                var31[var33] = 0;
                                                var33 -= var13;
                                            }

                                            if (var1 < var15) {
                                                int var36 = var32 - var2;
                                                var33 = 0;
                                                int var37 = 0;
                                                var20 = var22;
                                                var0 = (var12 << 12) / (var15 - var1);
                                                if (var1 < var26) {
                                                    var33 = var0 * (var26 - var1);
                                                    var33 += 0;
                                                    var1 = var26;
                                                } else {
                                                    var36 += var13 * (var1 - var26);
                                                }

                                                if (var15 > var27) {
                                                    var15 = var27;
                                                }

                                                int var38 = var28[var29[var20] & 0xFF];

                                                while (var1 < var15) {
                                                    var22 = var33 >> 12;
                                                    if (var37 != var22) {
                                                        var20 += (var22 - var37) * var9;
                                                        var38 = var28[var29[var20] & 0xFF];
                                                        var37 = var22;
                                                    }

                                                    var31[var36] = var38;
                                                    var36 += var13;
                                                    var33 += var0;
                                                    var1++;
                                                }
                                            }

                                            var14 += var11;
                                            var18 += var19;
                                            var17 += var16;
                                            var1 = var14 >> 12;
                                            var15 = var18 >> 12;
                                            var22 = var17 >> 12;
                                        }
                                    }
                                } else {
                                    for (int var39 = var2; var39 < var3; var39++) {
                                        if (var15 >= var26 && var1 < var27) {
                                            int var40 = var39 - var2;

                                            for (int var41 = var1 - var26 - 1; var41 >= 0; var41--) {
                                                var31[var40] = 0;
                                                var40 += var13;
                                            }

                                            var40 = (var4 - 1) * var13 + var39 - var2;

                                            for (int var42 = var27 - var15 - 1; var42 >= 0; var42--) {
                                                var31[var40] = 0;
                                                var40 -= var13;
                                            }

                                            if (var1 < var15) {
                                                int var43 = var39 - var2;
                                                var40 = 0;
                                                int var44 = 0;
                                                var20 = var22;
                                                var0 = (var12 << 12) / (var15 - var1);
                                                if (var1 < var26) {
                                                    var40 = var0 * (var26 - var1);
                                                    var40 += 0;
                                                    var1 = var26;
                                                } else {
                                                    var43 += var13 * (var1 - var26);
                                                }

                                                if (var15 > var27) {
                                                    var15 = var27;
                                                }

                                                int var45 = var30[var20];

                                                while (var1 < var15) {
                                                    var22 = var40 >> 12;
                                                    if (var44 != var22) {
                                                        var20 += (var22 - var44) * var9;
                                                        var45 = var30[var20];
                                                        var44 = var22;
                                                    }

                                                    var31[var43] = var45;
                                                    var43 += var13;
                                                    var40 += var0;
                                                    var1++;
                                                }
                                            }

                                            var14 += var11;
                                            var18 += var19;
                                            var17 += var16;
                                            var1 = var14 >> 12;
                                            var15 = var18 >> 12;
                                            var22 = var17 >> 12;
                                        }
                                    }
                                }

                                var6 = var4;
                                var5 = var13;
                                var4 = var26;
                                var3 = var2;
                                var2 = var13;
                                int[] var46 = var31;
                                Graphics var47 = GameEngine.graphics;
                                GameEngine.um_a_171(GameEngine.graphics, var46, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_85(int var0, int var1, int var2, int var3) {
        return um_a_102(var0, var1, 1, var3, false);
    }

    public static int um_a_102(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_j var5;
        if ((var5 = um_a_139(um_a_111(var0, var1, false, var4))) == null) {
            return 0;
        }

        if (var5.u_z_a_j) {
            var1 = var5.u_as_a_j.length >> 2;
            if (var3 > GameEngine.FIXED_ONE) {
                var3 = GameEngine.FIXED_ONE;
            }

            var1 = GameEngine.fixedToInt(var1 * var3 - (GameEngine.FIXED_ONE >> 1) - 1);
            var0 = var5.u_as_a_j[(var1 << 2) + var2];
        } else {
            var0 = GameEngine.fixedToInt(var5.u_as_a_j[var2] * var3);
        }

        return var0;
//#elif DEV_W910I_600KB
        short var17 = var11.u_as_b_j[var15 * 5 + 4];
        um_a_99(var0, var17, var2, var3, var4, var11.u_as_b_j[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_j var11 = um_a_139(um_a_111(55, var1, true, false));
        int var12 = 0;
        var12 = var3 % var11.u_i_b_j;
        var2 = GameEngine.fixedToInt(var11.u_as_b_j[var12 * 5 + 1] * var4);
        var3 = GameEngine.fixedToInt(var11.u_as_b_j[var12 * 5 + 2] * var4);
        if ((var7 & 1) != 0) {
            var5 -= var2;
        } else {
            var5 += var2;
        }

        if ((var7 & 2) != 0) {
            var6 -= var3;
        } else {
            var6 += var3;
        }

        short var13 = var11.u_as_b_j[var12 * 5 + 4];
        um_a_99(55, var13, var4, var5, var6, var11.u_as_b_j[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            if (var3 > 0 && var2 < 240) {
                UCls_j var10;
                if ((var10 = um_a_139(um_a_111(var0, 0, false, true))) != null) {
                    var1 = u_i_c_j;
                    int var11 = (var8 & 1);
                    var9 = var10.u_as_a_j[0] & '\uffff';
                    int var12 = var10.u_as_a_j[1] & '\uffff';
                    int var13;
                    int var14 = var13 = var3 - var2;
                    int var15;
                    int var16 = (var15 = var9 << 12) / var13;
                    int var17 = 0;
                    if (((var11) != 0)) {
                        var17 = var15 - var16;
                        var16 = -var16;
                    }

                    int var18;
                    var11 = ((var18 = var5 - var4) << 12) / var13;
                    int var19;
                    var19 = ((var19 = var6 - var7) << 12) / var13;
                    int var20 = 0;
                    if (var5 != var4) {
                        var20 = (var14 << 12) / Math.abs(var18);
                    }

                    var14 = var4 << 12;
                    var18 = var7 << 12;
                    if (var2 < 0) {
                        int var21 = 0 - var2;
                        var13 -= var21;
                        if ((var17 += var16 * var21) < 0 || var17 >= var15) {
                            return;
                        }

                        var14 += var11 * var21;
                        var18 += var19 * var21;
                        var4 = GameEngine.fixedToInt(var14);
                        var7 = GameEngine.fixedToInt(var18);
                        var2 = 0;
                    }

                    int var22;
                    if ((var22 = GameEngine.fixedToInt(var17)) < 0 || var22 >= var9 || var13 <= 0) {
                        if (var22 < var9) {
                            return;
                        }

                        var22 = var9 - 1;
                    }

                    if (var3 > 240) {
                        int var23 = var3 - 240;
                        var13 -= var23;
                        var5 = GameEngine.fixedToInt((var5 << 12) - var11 * var23);
                        var6 = GameEngine.fixedToInt((var6 << 12) - var19 * var23);
                        var3 = 240;
                    }

                    if (var4 >= 320) {
                        int var24 = GameEngine.fixedToInt((var4 - 320 + 1) * var20);
                        var13 -= var24;
                        var2 += var24;
                        if ((var17 += var16 * var24) < 0 || var17 >= var15) {
                            return;
                        }

                        var7 = GameEngine.fixedToInt(var18 += var19 * var24);
                        var4 = 319;
                        var14 = 319 << 12;
                    }

                    if (var5 >= 320) {
                        int var25 = GameEngine.fixedToInt((var5 - 320 + 1) * var20);
                        var13 -= var25;
                        var3 = var2 + var13;
                        var6 = GameEngine.fixedToInt((var6 << 12) - var19 * var25);
                        var5 = 319;
                    }

                    if (var13 > 0) {
                        int var26;
                        if ((var26 = Math.min(var4, var5)) < 0) {
                            var26 = 0;
                        }

                        int var27;
                        if ((var27 = Math.max(var6, var7)) > 320) {
                            var27 = 320;
                        }

                        if ((var4 = var27 - var26) > 0) {
                            if ((var5 = var4 * var13) < RacingGame.u_ai_p.length) {
                                int[] var28 = null;
                                byte[] var29 = null;
                                int[] var30 = null;
                                if (var10.u_ab_a_j != null) {
                                    if (var1 > var10.u_aai_a_j.length - 1) {
                                        var1 = 0;
                                    }

                                    var28 = var10.u_aai_a_j[var1];
                                    var29 = var10.u_ab_a_j;
                                } else {
                                    var30 = var10.u_ai_a_j;
                                }

                                var1 = GameEngine.fixedToInt(var14);
                                var15 = GameEngine.fixedToInt(var18);
                                int[] var31 = RacingGame.u_ai_p;
                                if (var28 != null) {
                                    for (int var32 = var2; var32 < var3; var32++) {
                                        if (var15 >= var26 && var1 < var27) {
                                            int var33 = var32 - var2;

                                            for (int var34 = var1 - var26 - 1; var34 >= 0; var34--) {
                                                var31[var33] = 0;
                                                var33 += var13;
                                            }

                                            var33 = (var4 - 1) * var13 + var32 - var2;

                                            for (int var35 = var27 - var15 - 1; var35 >= 0; var35--) {
                                                var31[var33] = 0;
                                                var33 -= var13;
                                            }

                                            if (var1 < var15) {
                                                int var36 = var32 - var2;
                                                var33 = 0;
                                                int var37 = 0;
                                                var20 = var22;
                                                var0 = (var12 << 12) / (var15 - var1);
                                                if (var1 < var26) {
                                                    var33 = var0 * (var26 - var1);
                                                    var33 += 0;
                                                    var1 = var26;
                                                } else {
                                                    var36 += var13 * (var1 - var26);
                                                }

                                                if (var15 > var27) {
                                                    var15 = var27;
                                                }

                                                int var38 = var28[var29[var20] & 0xFF];

                                                while (var1 < var15) {
                                                    var22 = var33 >> 12;
                                                    if (var37 != var22) {
                                                        var20 += (var22 - var37) * var9;
                                                        var38 = var28[var29[var20] & 0xFF];
                                                        var37 = var22;
                                                    }

                                                    var31[var36] = var38;
                                                    var36 += var13;
                                                    var33 += var0;
                                                    var1++;
                                                }
                                            }

                                            var14 += var11;
                                            var18 += var19;
                                            var17 += var16;
                                            var1 = var14 >> 12;
                                            var15 = var18 >> 12;
                                            var22 = var17 >> 12;
                                        }
                                    }
                                } else {
                                    for (int var39 = var2; var39 < var3; var39++) {
                                        if (var15 >= var26 && var1 < var27) {
                                            int var40 = var39 - var2;

                                            for (int var41 = var1 - var26 - 1; var41 >= 0; var41--) {
                                                var31[var40] = 0;
                                                var40 += var13;
                                            }

                                            var40 = (var4 - 1) * var13 + var39 - var2;

                                            for (int var42 = var27 - var15 - 1; var42 >= 0; var42--) {
                                                var31[var40] = 0;
                                                var40 -= var13;
                                            }

                                            if (var1 < var15) {
                                                int var43 = var39 - var2;
                                                var40 = 0;
                                                int var44 = 0;
                                                var20 = var22;
                                                var0 = (var12 << 12) / (var15 - var1);
                                                if (var1 < var26) {
                                                    var40 = var0 * (var26 - var1);
                                                    var40 += 0;
                                                    var1 = var26;
                                                } else {
                                                    var43 += var13 * (var1 - var26);
                                                }

                                                if (var15 > var27) {
                                                    var15 = var27;
                                                }

                                                int var45 = var30[var20];

                                                while (var1 < var15) {
                                                    var22 = var40 >> 12;
                                                    if (var44 != var22) {
                                                        var20 += (var22 - var44) * var9;
                                                        var45 = var30[var20];
                                                        var44 = var22;
                                                    }

                                                    var31[var43] = var45;
                                                    var43 += var13;
                                                    var40 += var0;
                                                    var1++;
                                                }
                                            }

                                            var14 += var11;
                                            var18 += var19;
                                            var17 += var16;
                                            var1 = var14 >> 12;
                                            var15 = var18 >> 12;
                                            var22 = var17 >> 12;
                                        }
                                    }
                                }

                                var6 = var4;
                                var5 = var13;
                                var4 = var26;
                                var3 = var2;
                                var2 = var13;
                                int[] var46 = var31;
                                Graphics var47 = GameEngine.graphics;
                                GameEngine.um_a_171(GameEngine.graphics, var46, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_85(int var0, int var1, int var2, int var3) {
        return um_a_102(var0, var1, 1, var3, false);
    }

    public static int um_a_102(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_j var5;
        if ((var5 = um_a_139(um_a_111(var0, var1, false, var4))) == null) {
            return 0;
        }

        if (var5.u_z_a_j) {
            var1 = var5.u_as_a_j.length >> 2;
            if (var3 > GameEngine.FIXED_ONE) {
                var3 = GameEngine.FIXED_ONE;
            }

            var1 = GameEngine.fixedToInt(var1 * var3 - (GameEngine.FIXED_ONE >> 1) - 1);
            var0 = var5.u_as_a_j[(var1 << 2) + var2];
        } else {
            var0 = GameEngine.fixedToInt(var5.u_as_a_j[var2] * var3);
        }

        return var0;
//#else
        short var16 = var10.u_as_b_j[var14 * 5 + 4];
        um_a_98(var0, var16, var2, var3, var4, var10.u_as_b_j[var14 * 5 + 3] ^ var5, var8);
        return var11;
//#endif
    }

    public static void um_a_66() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_c_j = 0;
        u_z_c_j = false;
        u_i_d_j = -1;
    }

    public static void um_a_74(int var0) {
        u_i_c_j = var0;
//#else
        u_i_b_j = 0;
        u_i_c_j = -1;
//#endif
    }

    public static void um_a_123(int var0, boolean var1, int var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_c_j = var0;
        u_z_c_j = var1;
        u_i_d_j = var2;
//#else
        u_i_b_j = var0;
        u_i_c_j = var2;
//#endif
        if (var2 != -1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_d_j < 0) {
                u_i_d_j = 0;
//#else
            if (u_i_c_j < 0) {
                u_i_c_j = 0;
//#endif
                return;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_d_j > 255) {
                u_i_d_j = 255;
//#else
            if (u_i_c_j > 255) {
                u_i_c_j = 255;
//#endif
            }
        }
    }
}
