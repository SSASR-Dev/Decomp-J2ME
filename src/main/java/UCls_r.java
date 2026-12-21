//#if DEV_S40V3A || DEV_V8
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_r {
    private byte[] u_ab_a;
    private int[][] u_aai_a;
    private Image[][] u_aaimage_a;
    private short[] u_as_a;
    private short[] u_as_b;
    private int u_i_a;
    private boolean u_z_a;
    private static boolean u_z_b;
    private static Hashtable u_hashtable_a;
    private static int u_i_b;
    private static int u_i_c;

    private UCls_r(boolean var0) {
        this.u_z_a = var0;
    }

//#if DEV_V8
    public static void um_a_182(boolean var0) {
//#else
    public static void um_a_188(boolean var0) {
//#endif
        if (u_hashtable_a != null) {
//#if DEV_V8
            um_a_136(null, 3);
//#else
            um_a_142(null, 3);
//#endif
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = true;
        }
    }

//#if DEV_V8
    public static void um_a_61() {
//#else
    public static void um_a_65() {
//#endif
        if (u_hashtable_a == null) {
//#if DEV_V8
            um_a_136(null, 0);
//#else
            um_a_142(null, 0);
//#endif
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

//#if DEV_V8
    private static void um_a_138(Integer var0, UCls_r var1) {
//#else
    private static void um_a_144(Integer var0, UCls_r var1) {
//#endif
        if (u_hashtable_a == null) {
//#if DEV_V8
            um_a_136(null, 0);
//#else
            um_a_142(null, 0);
//#endif
        } else if (var1 == null) {
//#if DEV_V8
            um_a_136(var0, 1);
//#else
            um_a_142(var0, 1);
//#endif
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
//#if DEV_V8
                um_a_136(var0, 2);
//#else
                um_a_142(var0, 2);
//#endif
            }
        }
    }

//#if DEV_V8
    private static UCls_r um_a_135(Integer var0) {
//#else
    private static UCls_r um_a_141(Integer var0) {
//#endif
        if (u_hashtable_a == null) {
//#if DEV_V8
            um_a_136(null, 0);
//#else
            um_a_142(null, 0);
//#endif
            return null;
        } else {
            return (UCls_r)u_hashtable_a.get(var0);
        }
    }

//#if DEV_V8
    private static UCls_r um_b_242(Integer var0) {
//#else
    private static UCls_r um_b_248(Integer var0) {
//#endif
        if (u_hashtable_a == null) {
//#if DEV_V8
            um_a_136(null, 0);
//#else
            um_a_142(null, 0);
//#endif
            return null;
        } else {
            return (UCls_r)u_hashtable_a.remove(var0);
        }
    }

//#if DEV_V8
    private static Integer um_a_105(int var0, int var1, boolean var2, boolean var3) {
//#else
    private static Integer um_a_110(int var0, int var1, boolean var2, boolean var3) {
//#endif
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

//#if DEV_V8
    private static void um_a_136(Integer var0, int var1) {
//#else
    private static void um_a_142(Integer var0, int var1) {
//#endif
        if (var0 != null) {
        }
    }

//#if DEV_V8
    private static int um_a_180(UCls_r var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#else
    private static int um_a_186(UCls_r var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#endif
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aoh_b[var1];
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.u_aai_a == null) {
            var0.u_aai_a = new int[var4.paletteCount][];
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.u_aai_a.length && var0.u_aai_a[var2] == null) {
            if (var0.u_aai_a[var2] == null) {
                var0.u_aai_a[var2] = new int[var4.palettes[var2].length];
                System.arraycopy(var4.palettes[var2], 0, var0.u_aai_a[var2], 0, var4.palettes[var2].length);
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

//#if DEV_V8
    public static void um_a_78(int var0, int var1, int var2) {
        um_a_109(var0, var1, null, var2, false, u_z_b);
//#else
    public static void um_a_82(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, var2, false, u_z_b);
//#endif
    }

//#if DEV_V8
    private static void um_a_109(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
//#else
    private static void um_a_114(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
//#endif
        if (var5) {
            if (var3 > 0) {
                var5 = var5;
                var4 = (var4);
                var3 = var3;
                var2 = var2;
                var1 = var1;
                var0 = var0;
                AnimatedSprite var6;
                if (((var4) != 0)) {
                    var6 = RacingGame.u_aoh_b[var0];
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

                int var7 = var6.paletteCount;

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    UCls_r var10;
//#if DEV_V8
                    if ((var10 = um_a_135(um_a_105(var0, var1, false, ((var4) != 0)))) == null) {
//#else
                    if ((var10 = um_a_141(um_a_110(var0, var1, false, ((var4) != 0)))) == null) {
//#endif
                        (var10 = new UCls_r(var5)).u_as_a = new short[var3 << 2];
                        var10.u_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.u_as_a;
                    Image[][] var12 = var10.u_aaimage_a;
                    if (var10.u_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
//#if DEV_V8
                    var6.um_a_203(var13, var1, 0, 0, 0);
//#else
                    var6.um_a_208(var13, var1, 0, 0, 0);
//#endif
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_p.length) {
                        RacingGame.u_ai_p = null;
                        AnimatedSprite.u_ai_a = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.u_ai_a = RacingGame.u_ai_p = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
//#if DEV_V8
                    var6.um_a_69(var9);
//#else
                    var6.um_d_283(var9);
//#endif
                    if (var2 != null) {
//#if DEV_V8
                        var6.um_a_69(var2[0]);
//#else
                        var6.um_d_283(var2[0]);
//#endif
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    Graphics var25 = var20;
//#if DEV_V8
                    var6.um_a_162(var25, var14, var24, var23, 0, 0, 0);
//#else
                    var6.um_a_168(var25, var14, var24, var23, 0, 0, 0);
//#endif
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_p, 0, var17, 0, 0, var17, var18);
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    int[] var26 = new int[var17 * var18];
                    var12[var9] = new Image[var3];

                    for (int var27 = 0; var27 < var3; var27++) {
                        int var28 = ((var16 = var27 + 1) << DeviceConfig.fixedPointShift) / var3;
                        int var29 = GameEngine.fixedToInt(var17 * var28);
                        int var30 = GameEngine.fixedToInt(var18 * var28);
                        if (var29 < 1) {
                            var29 = 1;
                        }

                        if (var30 < 1) {
                            var30 = 1;
                        }

                        var11[var27 << 2] = (short)var29;
                        var11[(var27 << 2) + 1] = (short)var30;
                        var11[(var27 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var28);
                        var11[(var27 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var28);

                        for (int var31 = 0; var31 < var30; var31++) {
                            for (int var32 = 0; var32 < var29; var32++) {
                                var15 = ((var16 = var32 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var17 >> 1);
                                int var33;
                                var16 = ((var33 = var31 - (var30 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var18 >> 1);
                                if (var15 < 0) {
                                    var15 = 0;
                                }

                                if (var15 >= var17) {
                                    var15 = var17 - 1;
                                }

                                if (var16 < 0) {
                                    var16 = 0;
                                }

                                if (var16 >= var18) {
                                    var16 = var18 - 1;
                                }

                                if (((var15 = RacingGame.u_ai_p[var15 + var16 * var17]) & 16777215) == var21) {
                                    var15 = 16711935;
                                }

                                var26[var32 + var31 * var29] = var15;
                            }
                        }

                        var12[var9][var27] = Image.createRGBImage(var26, var29, var30, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

//#if DEV_V8
                    um_a_138(um_a_105(var0, var1, false, ((var4) != 0)), var10);
//#else
                    um_a_144(um_a_110(var0, var1, false, ((var4) != 0)), var10);
//#endif
                    if (var2 != null) {
                        break;
                    }
                }
            }
        } else {
            boolean var34 = var5;
            boolean var35 = (var4 != 0);
            var2 = var2;
            var1 = var1;
            var0 = var0;
            UCls_r var36;
//#if DEV_V8
            if ((var36 = um_a_135(um_a_105(var0, var1, false, var35))) == null) {
//#else
            if ((var36 = um_a_141(um_a_110(var0, var1, false, var35))) == null) {
//#endif
                var36 = new UCls_r(var34);
            }

            AnimatedSprite var37;
            if (var35) {
                var37 = RacingGame.u_aoh_b[var0];
            } else {
                var37 = RacingGame.menuSprites[var0];
            }

            int var38 = 0;
            if (var37.u_ab_g != null) {
                if (var2 == null) {
                    for (int var39 = 0; var39 < var37.paletteCount; var39++) {
//#if DEV_V8
                        var38 = um_a_180(var36, var0, var39, var35);
//#else
                        var38 = um_a_186(var36, var0, var39, var35);
//#endif
                    }
                } else {
                    for (int var40 = 0; var40 < var2.length; var40++) {
//#if DEV_V8
                        var38 = um_a_180(var36, var0, var2[var40], var35);
//#else
                        var38 = um_a_186(var36, var0, var2[var40], var35);
//#endif
                    }
                }
            }

            int var41 = 0;
            int[] var42 = new int[4];
//#if DEV_V8
            var37.um_a_203(var42, var1, 0, 0, 0);
//#else
            var37.um_a_208(var42, var1, 0, 0, 0);
//#endif
            int var43 = var42[0];
            int var44 = var42[1];
            int var45 = var42[2] - var42[0];
            int var46 = var42[3] - var42[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            var42 = new int[var45 * var46];

            for (int var47 = 0; var47 < var42.length; var47++) {
                var42[var47] = var38;
            }

            byte var48 = var37.u_ab_c[var1];
            int var49 = var37.u_as_a[var1];

            for (int var50 = 0; var50 < var48; var50++) {
                int var51 = var37.u_ab_d[var49] & 255;
                if (!DeviceConfig.hasShapeModules || var37.u_ab_h[var51] == 0) {
                    int var52 = var37.u_as_b[var49] - var43;
                    int var53 = var37.u_as_c[var49] - var44;
                    byte var54 = var37.u_ab_e[var49];
                    byte var55 = var37.u_ab_a[var51];
                    int var56 = var37.u_ab_b[var51];
                    boolean var57 = (var54 & 1) != 0;
                    boolean var58b = (var54 & 2) != 0;
                    byte var58;
                    if (var37.u_ab_g != null) {
                        var41 = var51;
                        AnimatedSprite var59 = var37;
                        var51 = var41;
                        int var60 = var37.u_ai_b[var51];
//#if DEV_V8
                        int var61 = var59.um_b_219(var41);
                        var4 = var59.um_c_254(var41);
//#else
                        int var61 = var59.um_b_224(var41);
                        var4 = var59.um_c_260(var41);
//#endif
                        byte[] var62 = var59.u_ab_g;
                        int var63 = 0;
                        if ((var51 = var61 * var4) > RacingGame.u_ai_p.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var61)
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
                                .append(var51)
                                .append(" > ")
                                .append(RacingGame.u_ai_p.length)
                                .append(") !!!");
                        }

                        int[] var64 = RacingGame.u_ai_p;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var59.u_s_a == 25840) {
                            while (var63 < var51) {
                                int var65;
                                int var66 = (var65 = var62[var60++] & 255) & var59.u_i_d;
                                var65 >>= var59.u_i_e;

                                while (var65-- >= 0) {
                                    var64[var63++] = var66;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var59.u_s_a == 10225) {
                            while (var63 < var51) {
                                int var67;
                                if ((var67 = var62[var60++] & 255) > 127) {
                                    int var68 = var62[var60++] & 255;
                                    var67 -= 128;

                                    while (var67-- > 0) {
                                        var64[var63++] = var68;
                                    }
                                } else {
                                    var64[var63++] = var67;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var59.u_s_a == 22258) {
                            while (var63 < var51) {
                                int var69;
                                if ((var69 = var62[var60++] & 255) > 127) {
                                    var69 -= 128;

                                    while (var69-- > 0) {
                                        var64[var63++] = var62[var60++] & 255;
                                    }
                                } else {
                                    int var70 = var62[var60++] & 255;

                                    while (var69-- > 0) {
                                        var64[var63++] = var70;
                                    }
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && var59.u_s_a == 5632) {
                            while (var63 < var51) {
                                byte var71 = var62[var60++];
                                var64[var63++] = var71 >> 4 & 15;
                                var64[var63++] = var71 & 15;
                            }
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && var59.u_s_a == 1024) {
                            while (var63 < var51) {
                                byte var72 = var62[var60++];
                                var64[var63++] = var72 >> 6 & 3;
                                var64[var63++] = var72 >> 4 & 3;
                                var64[var63++] = var72 >> 2 & 3;
                                var64[var63++] = var72 & 3;
                            }
                        } else if (DeviceConfig.supportsPixelCodec1Bpp && var59.u_s_a == 512) {
                            while (var63 < var51) {
                                byte var73 = var62[var60++];
                                var64[var63++] = var73 >> 7 & 1;
                                var64[var63++] = var73 >> 6 & 1;
                                var64[var63++] = var73 >> 5 & 1;
                                var64[var63++] = var73 >> 4 & 1;
                                var64[var63++] = var73 >> 3 & 1;
                                var64[var63++] = var73 >> 2 & 1;
                                var64[var63++] = var73 >> 1 & 1;
                                var64[var63++] = var73 & 1;
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                .append(var59.u_s_a);
                        }

                        var41 = 1;
//#if DEV_V8
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_289()] != null && var37.u_aaimage_a[var37.um_e_289()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_289()][var51], RacingGame.u_ai_p, 0, var55, 0, 0, var55, var56);
//#else
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_295()] != null && var37.u_aaimage_a[var37.um_e_295()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_295()][var51], RacingGame.u_ai_p, 0, var55, 0, 0, var55, var56);
//#endif
                        var41 = 0;
                    }

                    int var74 = 0;
                    int var75;
                    byte var76;
                    if (var58b) {
                        var75 = var56 - 1;
                        var58 = -1;
                        var76 = -1;
                    } else {
                        var75 = 0;
                        var58 = (byte)var56;
                        var76 = 1;
                    }

                    for (; var75 != var58; var75 += var76) {
                        var56 = (var53 + var75) * var45 + var52;
                        if (!var57) {
                            for (int var77 = var55; var77-- > 0; var56++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_p[var74] != var38) {
                                        var42[var56] = RacingGame.u_ai_p[var74];
                                    }
                                } else if ((RacingGame.u_ai_p[var74] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_p[var74];
                                }

                                var74++;
                            }
                        } else {
                            var74 += var55 - 1;

                            for (int var78 = 0; var78 < var55; var78++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_p[var74 - var78] != var38) {
                                        var42[var56] = RacingGame.u_ai_p[var74 - var78];
                                    }
                                } else if ((RacingGame.u_ai_p[var74 - var78] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_p[var74 - var78];
                                }

                                var56++;
                            }

                            var74++;
                        }
                    }

                    var49++;
                }
            }

            if (((var41) != 0)) {
                if (var36.u_ab_a == null) {
                    var36.u_ab_a = new byte[var42.length];

                    for (int var79 = 0; var79 < var42.length; var79++) {
                        var36.u_ab_a[var79] = (byte)var42[var79];
                    }
                }

                if (var2 == null) {
                    for (int var80 = 0; var80 < var37.paletteCount; var80++) {
//#if DEV_V8
                        um_a_180(var36, var0, var80, var35);
//#else
                        um_a_186(var36, var0, var80, var35);
//#endif
                    }
                } else {
                    for (int var81 = 0; var81 < var2.length; var81++) {
//#if DEV_V8
                        um_a_180(var36, var0, var2[var81], var35);
//#else
                        um_a_186(var36, var0, var2[var81], var35);
//#endif
                    }
                }
            }

            var36.u_as_a = new short[4];
            var36.u_as_a[0] = (short)var45;
            var36.u_as_a[1] = (short)var46;
            var36.u_as_a[2] = (short)var43;
            var36.u_as_a[3] = (short)var44;
//#if DEV_V8
            um_a_138(um_a_105(var0, var1, false, var35), var36);
//#else
            um_a_144(um_a_110(var0, var1, false, var35), var36);
//#endif
        }
    }

//#if DEV_V8
    public static void um_b_228(int var0, int var1, int var2) {
//#else
    public static void um_b_233(int var0, int var1, int var2) {
//#endif
        boolean var3 = u_z_b;
        boolean var4 = false;
        byte var5 = 3;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_r var7 = new UCls_r(var3);
        AnimatedSprite var8;
//#if DEV_V8
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_64(var1);
//#else
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_68(var1);
//#endif
        var7.u_i_a = var9;
        var7.u_as_b = new short[var9 * 5];

        for (int var10 = 0; var10 < var9; var10++) {
//#if DEV_V8
            int var11 = var8.um_d_279(var1, var10);
            um_a_109(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_74(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_275(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_291(var8.u_as_d[var1] + var10);
//#else
            int var11 = var8.um_d_285(var1, var10);
            um_a_114(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_78(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_281(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_297(var8.u_as_d[var1] + var10);
//#endif
            var7.u_as_b[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d[var1] + var10];
            var7.u_as_b[var10 * 5 + 4] = (short)var11;
        }

//#if DEV_V8
        um_a_138(um_a_105(var0, var1, true, false), var7);
//#else
        um_a_144(um_a_110(var0, var1, true, false), var7);
//#endif
    }

//#if DEV_V8
    public static void um_a_75(int var0, int var1) {
//#else
    public static void um_a_79(int var0, int var1) {
//#endif
        boolean var2 = false;
        var1 = var1;
//#if DEV_V8
        um_b_242(um_a_105(var0, var1, false, false));
//#else
        um_b_248(um_a_110(var0, var1, false, false));
//#endif
    }

//#if DEV_V8
    public static void um_b_225(int var0, int var1) {
//#else
    public static void um_b_230(int var0, int var1) {
//#endif
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        UCls_r var3;
//#if DEV_V8
        if ((var3 = um_a_135(um_a_105(var0, var1, true, false))) != null) {
//#else
        if ((var3 = um_a_141(um_a_110(var0, var1, true, false))) != null) {
//#endif
            for (int var4 = 0; var4 < var3.u_i_a; var4++) {
//#if DEV_V8
                um_b_242(um_a_105(var0, var3.u_as_b[var4 * 5 + 4], false, false));
//#else
                um_b_248(um_a_110(var0, var3.u_as_b[var4 * 5 + 4], false, false));
//#endif
            }

//#if DEV_V8
            um_b_242(um_a_105(var0, var1, true, false));
//#else
            um_b_248(um_a_110(var0, var1, true, false));
//#endif
        }
    }

//#if DEV_V8
    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
//#else
    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
//#endif
        UCls_r var7;
//#if DEV_V8
        if ((var7 = um_a_135(um_a_105(var0, var1, false, (var6 != 0)))) == null) {
//#else
        if ((var7 = um_a_141(um_a_110(var0, var1, false, (var6 != 0)))) == null) {
//#endif
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_r var11 = var7;
                Image[] var12;
                var6 = (var12 = var7.u_aaimage_a[u_i_b]).length;
                if (var1 > GameEngine.FIXED_ONE) {
                    var1 = GameEngine.FIXED_ONE;
                }

                int var13;
                var6 = (var13 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                short[] var14 = var11.u_as_a;
                var2 = var10 + var14[var6 + 2];
                var3 = var9 + var14[var6 + 3];
                Image var15;
//#if DEV_V8
                GameEngine.drawRegion(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
//#else
                GameEngine.um_a_177(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
//#endif
            }
        }
    }

//#if DEV_V8
    public static boolean um_a_89(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
//#else
    public static boolean um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
//#endif
        UCls_r var10;
//#if DEV_V8
        if ((var10 = um_a_135(um_a_105(var0, var1, true, var8))) == null) {
//#else
        if ((var10 = um_a_141(um_a_110(var0, var1, true, var8))) == null) {
//#endif
            return true;
        }

        boolean var11 = false;
        int var12 = 0;

        for (int var13 = 0; var13 < var10.u_i_a; var13++) {
            var12 += var10.u_as_b[var13 * 5];
        }

        int var14 = 0;
        var6 = var6 * var12 / var7;

        for (int var15 = 0; var15 < var10.u_i_a; var15++) {
            if ((var6 -= var10.u_as_b[var15 * 5]) < 0) {
                var14 = var15;
                break;
            }
        }

        if (var14 > var12 - 1) {
            var14 = var12 - 1;
            var11 = true;
        }

        if (var9) {
            u_i_c = 255 - var14 * 255 / 12;
        }

        var7 = GameEngine.fixedToInt(var10.u_as_b[var14 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var10.u_as_b[var14 * 5 + 2] * var2);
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

        short var16 = var10.u_as_b[var14 * 5 + 4];
//#if DEV_V8
        um_a_92(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
//#else
        um_a_97(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
//#endif
        return var11;
    }

//#if DEV_V8
    public static void um_b_217() {
//#else
    public static void um_b_222() {
//#endif
        u_i_b = 0;
        u_i_c = -1;
    }

//#if DEV_V8
    public static void um_a_117(int var0, boolean var1, int var2) {
//#else
    public static void um_a_123(int var0, boolean var1, int var2) {
//#endif
        u_i_b = var0;
        u_i_c = var2;
        if (var2 != -1) {
            if (u_i_c < 0) {
                u_i_c = 0;
                return;
            }

            if (u_i_c > 255) {
                u_i_c = 255;
            }
        }
    }
}

//#endif