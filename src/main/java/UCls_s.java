//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_S40V51MB || DEV_S40V5600KB || DEV_Z140V || DEV_ZV10
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KP500
//#else
import java.util.Hashtable;
//#endif
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_s {
//#if DEV_GS290 || DEV_KP500
    private static int u_i_a = DeviceConfig.screenWidth;
    private static int u_i_b = DeviceConfig.screenHeight;
    static boolean u_z_a = true;
    private static int u_i_c = u_i_a;
    private static int u_i_d = u_i_b;
    static Image u_image_a;
    static Graphics u_graphics_a = (u_image_a = Image.createImage(u_i_c, u_i_d)).getGraphics();
    private static Image u_image_b;
    private static Graphics u_graphics_b = (u_image_b = Image.createImage(u_i_d / 4, u_i_c / 8)).getGraphics();
//#elif DEV_F480 || DEV_GTM8800
    private static int u_i_a = DeviceConfig.screenWidth;
    private static int u_i_b = DeviceConfig.screenHeight;
    static boolean u_z_a = true;
    private static int u_i_c = u_i_a;
    private static int u_i_d = u_i_b;
    static Image u_image_a;
    static Graphics u_graphics_a = (u_image_a = Image.createImage(u_i_c, u_i_d)).getGraphics();
//#elif DEV_Z140V || DEV_ZV10
    private int u_i_a;
    private int[] u_ai_a;
    private byte[] u_ab_a;
    private int[][] u_aai_a;
    private Image[][] u_aaimage_a;
    private short[] u_as_a;
    private short[] u_as_b;
    private int u_i_b;
    private boolean u_z_a;
    private static boolean u_z_b;
    private static Hashtable u_hashtable_a;
    private static int u_i_c;
    private static boolean u_z_c;
    private static int u_i_d;
//#else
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
//#endif

//#if DEV_S40V5600KB
    private UCls_s(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_187(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_141(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = true;
        }
    }

    public static void um_a_64() {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_143(Integer var0, UCls_s var1) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
        } else if (var1 == null) {
            um_a_141(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_141(var0, 2);
            }
        }
    }

    private static UCls_s um_a_140(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.get(var0);
        }
    }

    private static UCls_s um_b_248(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_109(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_141(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_185(UCls_s var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aoi_b[var1];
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

    public static void um_a_81(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, var2, false, u_z_b);
    }

    private static void um_a_113(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
                    var6 = RacingGame.u_aoi_b[var0];
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

                int var7 = var6.paletteCount;

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    UCls_s var10;
                    if ((var10 = um_a_140(um_a_109(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new UCls_s(var5)).u_as_a = new short[var3 << 2];
                        var10.u_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.u_as_a;
                    Image[][] var12 = var10.u_aaimage_a;
                    if (var10.u_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
                    var6.um_a_207(var13, var1, 0, 0, 0);
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.u_ai_a = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.u_ai_a = RacingGame.u_ai_r = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
                    var6.um_a_72(var9);
                    if (var2 != null) {
                        var6.um_a_72(var2[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    Graphics var25 = var20;
                    var6.um_a_167(var25, var14, var24, var23, 0, 0, 0);
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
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

                                if (((var15 = RacingGame.u_ai_r[var15 + var16 * var17]) & 16777215) == var21) {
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

                    um_a_143(um_a_109(var0, var1, false, ((var4) != 0)), var10);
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
            UCls_s var36;
            if ((var36 = um_a_140(um_a_109(var0, var1, false, var35))) == null) {
                var36 = new UCls_s(var34);
            }

            AnimatedSprite var37;
            if (var35) {
                var37 = RacingGame.u_aoi_b[var0];
            } else {
                var37 = RacingGame.menuSprites[var0];
            }

            int var38 = 0;
            if (var37.u_ab_g != null) {
                if (var2 == null) {
                    for (int var39 = 0; var39 < var37.paletteCount; var39++) {
                        var38 = um_a_185(var36, var0, var39, var35);
                    }
                } else {
                    for (int var40 = 0; var40 < var2.length; var40++) {
                        var38 = um_a_185(var36, var0, var2[var40], var35);
                    }
                }
            }

            int var41 = 0;
            int[] var42 = new int[4];
            var37.um_a_207(var42, var1, 0, 0, 0);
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
                        int var61 = var59.um_b_224(var41);
                        var4 = var59.um_c_260(var41);
                        byte[] var62 = var59.u_ab_g;
                        int var63 = 0;
                        if ((var51 = var61 * var4) > RacingGame.u_ai_r.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var61)
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
                                .append(var51)
                                .append(" > ")
                                .append(RacingGame.u_ai_r.length)
                                .append(") !!!");
                        }

                        int[] var64 = RacingGame.u_ai_r;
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
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_295()] != null && var37.u_aaimage_a[var37.um_e_295()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_295()][var51], RacingGame.u_ai_r, 0, var55, 0, 0, var55, var56);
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
                                    if (RacingGame.u_ai_r[var74] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74];
                                    }
                                } else if ((RacingGame.u_ai_r[var74] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74];
                                }

                                var74++;
                            }
                        } else {
                            var74 += var55 - 1;

                            for (int var78 = 0; var78 < var55; var78++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_r[var74 - var78] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74 - var78];
                                    }
                                } else if ((RacingGame.u_ai_r[var74 - var78] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74 - var78];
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
                        um_a_185(var36, var0, var80, var35);
                    }
                } else {
                    for (int var81 = 0; var81 < var2.length; var81++) {
                        um_a_185(var36, var0, var2[var81], var35);
                    }
                }
            }

            var36.u_as_a = new short[4];
            var36.u_as_a[0] = (short)var45;
            var36.u_as_a[1] = (short)var46;
            var36.u_as_a[2] = (short)var43;
            var36.u_as_a[3] = (short)var44;
            um_a_143(um_a_109(var0, var1, false, var35), var36);
        }
    }

    public static void um_b_233(int var0, int var1, int var2) {
        boolean var3 = u_z_b;
        boolean var4 = false;
        byte var5 = 3;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_s var7 = new UCls_s(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_67(var1);
        var7.u_i_a = var9;
        var7.u_as_b = new short[var9 * 5];

        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_285(var1, var10);
            um_a_113(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_77(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_281(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_297(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d[var1] + var10];
            var7.u_as_b[var10 * 5 + 4] = (short)var11;
        }

        um_a_143(um_a_109(var0, var1, true, false), var7);
    }

    public static void um_a_78(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        um_b_248(um_a_109(var0, var1, false, false));
    }

    public static void um_b_230(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        UCls_s var3;
        if ((var3 = um_a_140(um_a_109(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.u_i_a; var4++) {
                um_b_248(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, false));
            }

            um_b_248(um_a_109(var0, var1, true, false));
        }
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        UCls_s var7;
        if ((var7 = um_a_140(um_a_109(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_s var11 = var7;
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
                GameEngine.um_a_176(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
            }
        }
    }

    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        UCls_s var10;
        if ((var10 = um_a_140(um_a_109(var0, var1, true, var8))) == null) {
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
        um_a_96(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void um_b_222() {
        u_i_b = 0;
        u_i_c = -1;
    }

    public static void um_a_122(int var0, boolean var1, int var2) {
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
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_168(Graphics var0, Image var1) {
        if (!u_z_a) {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            int var2 = u_i_c / 8;
            int var3 = u_i_d / 4;

            for (int var4 = 0; var4 < 8; var4++) {
                for (int var5 = 0; var5 < 4; var5++) {
                    u_graphics_b.drawRegion(var1, var2 * var4, var3 * var5, var2, var3, 5, 0, 0, 0);
                    RacingGame.u_graphics_a.drawImage(u_image_b, (3 - var5) * var3, var4 * var2, 0);
                }
            }
//#elif DEV_GTM8800
    public static void um_a_171(Graphics var0, Image var1) {
        if (!u_z_a) {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 5, 0, 0, 20);
//#elif DEV_F480
    public static void um_a_172(Graphics var0, Image var1) {
        if (!u_z_a) {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 5, 0, 0, 20);
//#elif DEV_Z140V
    private UCls_s(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_189(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_143(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = false;
        }
    }

    public static void um_a_65() {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_145(Integer var0, UCls_s var1) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
        } else if (var1 == null) {
            um_a_143(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_143(var0, 2);
            }
        }
    }

    private static UCls_s um_a_142(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.get(var0);
        }
    }

    private static UCls_s um_b_250(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_112(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_143(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_187(UCls_s var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aod_b[var1];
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

    private static void um_b_245(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        UCls_s var5;
        if ((var5 = um_a_142(um_a_112(var0, var1, false, var3))) == null) {
            (var5 = new UCls_s(var4)).u_i_a = -1;
        }

        AnimatedSprite var6;
        if (var3) {
            var6 = RacingGame.u_aod_b[var0];
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (var6.u_ab_g != null) {
            if (var2 == null) {
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_187(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < var2.length; var9++) {
                    var7 = um_a_187(var5, var0, var2[var9], var3);
                }
            }
        }

        int var10 = 0;
        int[] var11 = new int[4];
        var6.um_a_211(var11, var1, 0, 0, 0);
        int var12 = var11[0];
        int var13 = var11[1];
        int var14 = var11[2] - var11[0];
        int var15 = var11[3] - var11[1];
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        var11 = new int[var14 * var15];

        for (int var16 = 0; var16 < var11.length; var16++) {
            var11[var16] = var7;
        }

        byte var17 = var6.u_ab_c[var1];
        int var18 = var6.u_as_a[var1];

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = var6.u_ab_d[var18] & 255;
            if (!DeviceConfig.hasShapeModules || var6.u_ab_h[var20] == 0) {
                int var21 = var6.u_as_b[var18] - var12;
                int var22 = var6.u_as_c[var18] - var13;
                int var23 = var6.u_ab_e[var18];
                byte var24 = var6.u_ab_a[var20];
                byte var25 = var6.u_ab_b[var20];
                boolean var26 = (var23 & 1) != 0;
                int var27 = (var23 & 2);
                if (var6.u_ab_g != null) {
                    var23 = var20;
                    AnimatedSprite var28 = var6;
                    int var29 = var23;
                    var10 = var6.u_ai_b[var29];
                    var29 = var28.um_b_226(var23);
                    var23 = var28.um_c_262(var23);
                    byte[] var30 = var28.u_ab_g;
                    int var31 = 0;
                    int var32;
                    if ((var32 = var29 * var23) > RacingGame.u_ai_p.length) {
                        new StringBuffer()
                            .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                            .append(var29)
                            .append(" x ")
                            .append(var23)
                            .append(" = ")
                            .append(var32)
                            .append(" > ")
                            .append(RacingGame.u_ai_p.length)
                            .append(") !!!");
                    }

                    int[] var33 = RacingGame.u_ai_p;
                    if (DeviceConfig.supportsPixelCodecIndexRun && var28.u_s_a == 25840) {
                        while (var31 < var32) {
                            int var34 = (var29 = var30[var10++] & 255) & var28.u_i_d;
                            var29 >>= var28.u_i_e;

                            while (var29-- >= 0) {
                                var33[var31++] = var34;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var28.u_s_a == 10225) {
                        while (var31 < var32) {
                            if ((var29 = var30[var10++] & 255) > 127) {
                                int var35 = var30[var10++] & 255;
                                var29 -= 128;

                                while (var29-- > 0) {
                                    var33[var31++] = var35;
                                }
                            } else {
                                var33[var31++] = var29;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var28.u_s_a == 22258) {
                        while (var31 < var32) {
                            if ((var29 = var30[var10++] & 255) > 127) {
                                var29 -= 128;

                                while (var29-- > 0) {
                                    var33[var31++] = var30[var10++] & 255;
                                }
                            } else {
                                int var36 = var30[var10++] & 255;

                                while (var29-- > 0) {
                                    var33[var31++] = var36;
                                }
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodec4Bpp && var28.u_s_a == 5632) {
                        while (var31 < var32) {
                            byte var37 = var30[var10++];
                            var33[var31++] = var37 >> 4 & 15;
                            var33[var31++] = var37 & 15;
                        }
                    } else if (DeviceConfig.supportsPixelCodec2Bpp && var28.u_s_a == 1024) {
                        while (var31 < var32) {
                            byte var38 = var30[var10++];
                            var33[var31++] = var38 >> 6 & 3;
                            var33[var31++] = var38 >> 4 & 3;
                            var33[var31++] = var38 >> 2 & 3;
                            var33[var31++] = var38 & 3;
                        }
                    } else if (DeviceConfig.supportsPixelCodec1Bpp && var28.u_s_a == 512) {
                        while (var31 < var32) {
                            byte var39 = var30[var10++];
                            var33[var31++] = var39 >> 7 & 1;
                            var33[var31++] = var39 >> 6 & 1;
                            var33[var31++] = var39 >> 5 & 1;
                            var33[var31++] = var39 >> 4 & 1;
                            var33[var31++] = var39 >> 3 & 1;
                            var33[var31++] = var39 >> 2 & 1;
                            var33[var31++] = var39 >> 1 & 1;
                            var33[var31++] = var39 & 1;
                        }
                    } else {
                        new StringBuffer().append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ").append(var28.u_s_a);
                    }

                    var10 = 1;
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_298()] != null && var6.u_aaimage_a[var6.um_e_298()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_298()][var20], RacingGame.u_ai_p, 0, var24, 0, 0, var24, var25);
                    var10 = 0;
                    var5.u_i_a = var6.um_e_298();
                }

                var23 = 0;
                byte var40;
                if (((var27) != 0)) {
                    var27 = var25 - 1;
                    var25 = -1;
                    var40 = -1;
                } else {
                    var27 = 0;
                    var25 = var25;
                    var40 = 1;
                }

                for (; var27 != var25; var27 += var40) {
                    var20 = (var22 + var27) * var14 + var21;
                    if (!var26) {
                        for (int var41 = var24; var41-- > 0; var20++) {
                            if (((var10) != 0)) {
                                if (RacingGame.u_ai_p[var23] != var7) {
                                    var11[var20] = RacingGame.u_ai_p[var23];
                                }
                            } else if ((RacingGame.u_ai_p[var23] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_p[var23];
                            }

                            var23++;
                        }
                    } else {
                        var23 += var24 - 1;

                        for (int var42 = 0; var42 < var24; var42++) {
                            if (((var10) != 0)) {
                                if (RacingGame.u_ai_p[var23 - var42] != var7) {
                                    var11[var20] = RacingGame.u_ai_p[var23 - var42];
                                }
                            } else if ((RacingGame.u_ai_p[var23 - var42] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_p[var23 - var42];
                            }

                            var20++;
                        }

                        var23++;
                    }
                }

                var18++;
            }
        }

        if (((var10) != 0)) {
            if (var5.u_ab_a == null) {
                var5.u_ab_a = new byte[var11.length];

                for (int var43 = 0; var43 < var11.length; var43++) {
                    var5.u_ab_a[var43] = (byte)var11[var43];
                }
            }

            if (var2 == null) {
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_187(var5, var0, var44, var3);
                }
            } else {
                for (int var45 = 0; var45 < var2.length; var45++) {
                    um_a_187(var5, var0, var2[var45], var3);
                }
            }
        } else {
            var5.u_ai_a = var11;
        }

        var5.u_as_a = new short[4];
        var5.u_as_a[0] = (short)var14;
        var5.u_as_a[1] = (short)var15;
        var5.u_as_a[2] = (short)var12;
        var5.u_as_a[3] = (short)var13;
        um_a_145(um_a_112(var0, var1, false, var3), var5);
    }

    public static void um_a_79(int var0, int var1) {
        um_a_116(var0, var1, null, -1, false, u_z_b);
    }

    public static void um_a_82(int var0, int var1, int var2) {
        um_a_116(var0, var1, null, 3, false, u_z_b);
    }

    public static void um_a_117(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_116(var0, var1, null, -1, true, false);
    }

    public static void um_a_115(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_116(var0, var1, null, 3, true, u_z_b);
    }

    private static void um_a_116(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        UCls_s var6;
        if ((var6 = um_a_142(um_a_112(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_245(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.u_aod_b[var0].um_b_224();
            }
        } else if (!var5) {
            um_b_245(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.u_aod_b[var0].um_b_224();
            }
        } else if (var3 > 0) {
            var5 = var5;
            var4 = var4;
            var3 = var3;
            var2 = var2;
            var1 = var1;
            var0 = var0;
            AnimatedSprite var7;
            if (var4) {
                var7 = RacingGame.u_aod_b[var0];
            } else {
                var7 = RacingGame.menuSprites[var0];
            }

            int var8 = var7.paletteCount;
            int var9 = var7.um_e_298();
            if (var2 != null) {
                var9 = var2[0];
            }

            UCls_s var10;
            if ((var10 = um_a_142(um_a_112(var0, var1, false, var4))) == null) {
                (var10 = new UCls_s(var5)).u_as_a = new short[var3 << 2];
                var10.u_aaimage_a = new Image[var8][];
            }

            short[] var11 = var10.u_as_a;
            Image[][] var12 = var10.u_aaimage_a;
            if (var10.u_aaimage_a[var9] == null) {
                int[] var13 = new int[4];
                int var14 = var1;
                var7.um_a_211(var13, var1, 0, 0, 0);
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
                if (var2 != null) {
                    var7.um_a_73(var2[0]);
                }

                int var22 = -var15;
                var15 = -var16;
                int var23 = var22;
                Graphics var24 = var20;
                var7.um_a_169(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_p, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                int[] var25 = new int[var17 * var18];
                var12[var9] = new Image[var3];

                for (int var26 = 0; var26 < var3; var26++) {
                    int var27;
                    int var28 = ((var27 = var26 + 1) << DeviceConfig.fixedPointShift) / var3;
                    int var29 = GameEngine.fixedToInt(var17 * var28);
                    int var30 = GameEngine.fixedToInt(var18 * var28);
                    if (var29 < 1) {
                        var29 = 1;
                    }

                    if (var30 < 1) {
                        var30 = 1;
                    }

                    var11[var26 << 2] = (short)var29;
                    var11[(var26 << 2) + 1] = (short)var30;
                    var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var28);
                    var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var28);

                    for (int var31 = 0; var31 < var30; var31++) {
                        for (int var32 = 0; var32 < var29; var32++) {
                            var15 = ((var15 = var32 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var17 >> 1);
                            var16 = ((var16 = var31 - (var30 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var18 >> 1);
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

                            var25[var32 + var31 * var29] = var15;
                        }
                    }

                    var12[var9][var26] = Image.createRGBImage(var25, var29, var30, true);
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_145(um_a_112(var0, var1, false, var4), var10);
            }
        }
    }

    public static void um_b_235(int var0, int var1, int var2) {
        um_b_244(var0, var1, null, var2, false, u_z_b);
    }

    public static void um_b_243(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_244(var0, 0, null, 3, true, u_z_b);
    }

    private static void um_b_244(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        UCls_s var6 = new UCls_s(var5);
        AnimatedSprite var7;
        if (var4) {
            var7 = RacingGame.u_aod_b[var0];
        } else {
            var7 = RacingGame.menuSprites[var0];
        }

        int var8 = var7.um_a_68(var1);
        var6.u_i_b = var8;
        var6.u_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = var7.um_d_287(var1, var9);
            um_a_116(var0, var10, var2, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_78(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_283(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_300(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
            var6.u_as_b[var9 * 5 + 4] = (short)var10;
        }

        um_a_145(um_a_112(var0, var1, true, var4), var6);
    }

    public static void um_b_232(int var0, int var1) {
        um_a_109(var0, var1, false);
    }

    public static void um_a_109(int var0, int var1, boolean var2) {
        um_b_250(um_a_112(var0, var1, false, var2));
    }

    public static void um_c_268(int var0, int var1) {
        um_b_242(var0, var1, false);
    }

    public static void um_b_242(int var0, int var1, boolean var2) {
        UCls_s var3;
        if ((var3 = um_a_142(um_a_112(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b; var4++) {
                um_b_250(um_a_112(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
            }

            um_b_250(um_a_112(var0, var1, true, var2));
        }
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_100(var0, var1, var2, var3, var4, var5, false, 0, false);
    }

    public static void um_a_100(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
        UCls_s var9;
        if ((var9 = um_a_142(um_a_112(var0, var1, false, var6))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 320) {
                var6 = (var8 != 0);
                int var10 = var7;
                int var11 = var5;
                int var12 = var4;
                int var13 = var3;
                var0 = var2;
                UCls_s var14 = var9;
                var7 = u_i_c;
                if (var6) {
                    var8 = 0;
                } else {
                    var8 = ((u_z_c) ? 1 : 0);
                }

                int var15 = u_i_d;
                if (var10 == 0) {
                    var10 = u_i_d;
                }

                int[] var16 = null;
                byte[] var17 = null;
                int[] var18 = null;
                int[] var19 = null;
                if (var14.u_ab_a != null && (var14.u_ai_a == null || var7 != var14.u_i_a)) {
                    if (var7 > var14.u_aai_a.length - 1) {
                        var7 = 0;
                    }

                    var16 = var14.u_aai_a[var7];
                    if (((var8) != 0)) {
                        if (var7 + 1 <= var14.u_aai_a.length - 1) {
                            if (var15 != -1) {
                                var18 = new int[var14.u_aai_a[var7 + 1].length];

                                for (int var20 = 0; var20 < var18.length; var20++) {
                                    var18[var20] = (var14.u_aai_a[var7 + 1][var20] & 0xFF) * var15 >> 8;
                                }
                            } else {
                                var18 = var14.u_aai_a[var7 + 1];
                            }
                        } else {
                            var8 = 0;
                        }
                    }

                    var17 = var14.u_ab_a;
                } else {
                    var19 = var14.u_ai_a;
                }

                var7 = var14.u_as_a[0] & '\uffff';
                var15 = var14.u_as_a[1] & '\uffff';
                int var21 = var14.u_as_a[2];
                int var22 = var14.u_as_a[3];
                int var23 = 0;
                int var24 = 0;
                int var25 = 0;
                int var26 = 0;
                int var27 = GameEngine.fixedToInt(var21 * var0);
                int var28 = GameEngine.fixedToInt(var22 * var0);
                int var29 = GameEngine.fixedToInt((var7 + var21) * var0);
                int var30 = GameEngine.fixedToInt((var15 + var22) * var0);
                var22 = var29 - var27;
                var21 = var30 - var28;
                if (var22 != 0 && var21 != 0) {
                    int var31;
                    byte var32;
                    int var33;
                    if ((var11 & 1) == 0) {
                        if (var13 + var29 > DeviceConfig.screenWidth) {
                            var25 = var13 + var29 - DeviceConfig.screenWidth;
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
                        if (var13 - var27 > DeviceConfig.screenWidth) {
                            var23 = var13 - var27 - DeviceConfig.screenWidth;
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
                        if (var12 + var30 > DeviceConfig.screenHeight) {
                            var26 = var12 + var30 - DeviceConfig.screenHeight;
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
                        if (var12 - var28 > DeviceConfig.screenHeight) {
                            var24 = var12 - var28 - DeviceConfig.screenHeight;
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
                        var30 = var28 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var0;
                        if (var32 > 0) {
                            var31 = var27 * var28;
                        } else {
                            int var36;
                            var31 = ((var36 = var7 - 1) << DeviceConfig.fixedPointShift) - var25 * var28 + GameEngine.FIXED_ONE - 1;
                        }

                        int var37;
                        if (var35 > 0) {
                            var37 = var4 * var30;
                        } else {
                            int var38;
                            var37 = ((var38 = var15 - 1) << DeviceConfig.fixedPointShift) - var26 * var30 + GameEngine.FIXED_ONE - 1;
                        }

                        var28 *= var32;
                        var30 *= var35;
                        int var39 = 0;
                        int var40 = var22 - var23 - var25;
                        int[] var41 = RacingGame.u_ai_p;
                        int var42 = 0;
                        if (var17 != null) {
                            int var43 = var4;
                            if (((var8) != 0)) {
                                while (var43 != var34) {
                                    var0 = GameEngine.fixedToInt(var37);
                                    var8 = var31;
                                    int var44 = var0 * var7;
                                    int var45 = var39;
                                    if (var0 >= 0 && var0 < var15) {
                                        for (int var46 = var27; var46 != var33; var46 += var32) {
                                            var0 = var8 >> DeviceConfig.fixedPointShift;
                                            var4 = (var18[var17[var0 + var44] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                            var41[var39] = var4 + (var16[var17[var0 + var44] & 0xFF] & 16777215);
                                            var39++;
                                            var8 += var28;
                                        }
                                    } else if (var0 >= 0) {
                                        var42++;
                                    }

                                    var39 = var45 + var40;
                                    var37 += var30;
                                    var43 += var35;
                                }
                            } else {
                                while (var43 != var34) {
                                    var0 = GameEngine.fixedToInt(var37);
                                    var8 = (var31);
                                    int var47 = var0 * var7;
                                    int var48 = var39;
                                    if (var0 >= 0 && var0 < var15) {
                                        for (int var49 = var27; var49 != var33; var49 += var32) {
                                            var0 = var8 >> DeviceConfig.fixedPointShift;
                                            var41[var39] = var16[var17[var0 + var47] & 0xFF];
                                            var39++;
                                            var8 += var28;
                                        }
                                    } else if (var0 >= 0) {
                                        var42++;
                                    }

                                    var39 = var48 + var40;
                                    var37 += var30;
                                    var43 += var35;
                                }
                            }
                        } else {
                            for (int var50 = var4; var50 != var34; var50 += var35) {
                                var0 = GameEngine.fixedToInt(var37);
                                var8 = (var31);
                                int var51 = var0 * var7;
                                int var52 = var39;
                                if (var0 >= 0 && var0 < var15) {
                                    for (int var53 = var27; var53 != var33; var53 += var32) {
                                        var0 = var8 >> DeviceConfig.fixedPointShift;
                                        var41[var39] = var19[var0 + var51];
                                        var39++;
                                        var8 += var28;
                                    }
                                } else if (var0 >= 0) {
                                    var42++;
                                }

                                var39 = var52 + var40;
                                var37 += var30;
                            }
                        }

                        int var54 = (var22 - var23 - var25) * (var21 - var24 - var26 - var42);
                        if (var6) {
                            if (var10 != -1) {
                                for (int var55 = 0; var55 < var54; var55++) {
                                    var41[var55] &= var10 << 24 | 16777215;
                                }
                            } else {
                                for (int var56 = 0; var56 < var54; var56++) {
                                    if (var41[var56] != 16711935) {
                                        var41[var56] = -16777216;
                                    }
                                }
                            }
                        }

                        int var57 = var22 - var23 - var25;
                        int var58 = var22 - var23 - var25;
                        int var59 = var21 - var24 - var26 - var42;
                        int var60 = var58;
                        int var61 = var3;
                        int var62 = var2;
                        int var63 = var57;
                        int[] var64 = var41;
                        Graphics var65 = GameEngine.graphics;
                        GameEngine.um_a_176(GameEngine.graphics, var64, 0, var63, var62, var61, var60, var59, true, true, 0);
                    }
                }
            }
        }
    }

    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_s var11;
        if ((var11 = um_a_142(um_a_112(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var12 = false;
        int var13 = 0;

        for (int var14 = 0; var14 < var11.u_i_b; var14++) {
            var13 += var11.u_as_b[var14 * 5];
        }

        int var15 = 0;
        var6 = var6 * var13 / var7;

        for (int var16 = 0; var16 < var11.u_i_b; var16++) {
            if ((var6 -= var11.u_as_b[var16 * 5]) < 0) {
                var15 = var16;
                break;
            }
        }

        if (var15 > var13 - 1) {
            var15 = var13 - 1;
            var12 = true;
        }

        if (var9) {
            u_i_d = 255 - var15 * 255 / 12;
        }

        var7 = GameEngine.fixedToInt(var11.u_as_b[var15 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var11.u_as_b[var15 * 5 + 2] * var2);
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

        short var17 = var11.u_as_b[var15 * 5 + 4];
        um_a_100(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_s var11 = um_a_142(um_a_112(53, var1, true, false));
        int var12 = 0;
        var12 = var3 % var11.u_i_b;
        var2 = GameEngine.fixedToInt(var11.u_as_b[var12 * 5 + 1] * var4);
        var3 = GameEngine.fixedToInt(var11.u_as_b[var12 * 5 + 2] * var4);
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

        short var13 = var11.u_as_b[var12 * 5 + 4];
        um_a_100(53, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            var1 = DeviceConfig.screenWidth;
            var9 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < var1) {
                UCls_s var10;
                if ((var10 = um_a_142(um_a_112(var0, 0, false, true))) != null) {
                    int var11 = u_i_c;
                    int var12 = (var8 & 1);
                    int var13 = var10.u_as_a[0] & '\uffff';
                    int var14 = var10.u_as_a[1] & '\uffff';
                    int var15;
                    int var16 = var15 = var3 - var2;
                    int var17;
                    int var18 = (var17 = var13 << DeviceConfig.fixedPointShift) / var15;
                    int var19 = 0;
                    if (((var12) != 0)) {
                        var19 = var17 - var18;
                        var18 = -var18;
                    }

                    int var20;
                    var12 = ((var20 = var5 - var4) << DeviceConfig.fixedPointShift) / var15;
                    int var21;
                    var21 = ((var21 = var6 - var7) << DeviceConfig.fixedPointShift) / var15;
                    int var22 = 0;
                    if (var5 != var4) {
                        var22 = (var16 << DeviceConfig.fixedPointShift) / Math.abs(var20);
                    }

                    var16 = var4 << DeviceConfig.fixedPointShift;
                    var20 = var7 << DeviceConfig.fixedPointShift;
                    if (var2 < 0) {
                        int var23 = 0 - var2;
                        var15 -= var23;
                        if ((var19 += var18 * var23) < 0 || var19 >= var17) {
                            return;
                        }

                        var16 += var12 * var23;
                        var20 += var21 * var23;
                        var4 = GameEngine.fixedToInt(var16);
                        var7 = GameEngine.fixedToInt(var20);
                        var2 = 0;
                    }

                    int var24;
                    if ((var24 = GameEngine.fixedToInt(var19)) < 0 || var24 >= var13 || var15 <= 0) {
                        if (var24 < var13) {
                            return;
                        }

                        var24 = var13 - 1;
                    }

                    if (var3 > var1) {
                        int var25 = var3 - var1;
                        var15 -= var25;
                        var5 = GameEngine.fixedToInt((var5 << DeviceConfig.fixedPointShift) - var12 * var25);
                        var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var21 * var25);
                        var3 = var1;
                    }

                    if (var4 >= var9) {
                        var1 = GameEngine.fixedToInt((var4 - var9 + 1) * var22);
                        var15 -= var1;
                        var2 += var1;
                        if ((var19 += var18 * var1) < 0 || var19 >= var17) {
                            return;
                        }

                        var7 = GameEngine.fixedToInt(var20 += var21 * var1);
                        var16 = (var4 = var9 - 1) << DeviceConfig.fixedPointShift;
                    }

                    if (var5 >= var9) {
                        var1 = GameEngine.fixedToInt((var5 - var9 + 1) * var22);
                        var15 -= var1;
                        var3 = var2 + var15;
                        var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var21 * var1);
                        var5 = var9 - 1;
                    }

                    if (var15 > 0) {
                        int var26;
                        if ((var26 = Math.min(var4, var5)) < 0) {
                            var26 = 0;
                        }

                        if ((var1 = Math.max(var6, var7)) > var9) {
                            var1 = var9;
                        }

                        if ((var4 = var1 - var26) > 0) {
                            if ((var5 = var4 * var15) < RacingGame.u_ai_p.length) {
                                int[] var27 = null;
                                byte[] var28 = null;
                                int[] var29 = null;
                                if (var10.u_ab_a != null) {
                                    if (var11 > var10.u_aai_a.length - 1) {
                                        var11 = 0;
                                    }

                                    var27 = var10.u_aai_a[var11];
                                    var28 = var10.u_ab_a;
                                } else {
                                    var29 = var10.u_ai_a;
                                }

                                var9 = ((GameEngine.fixedToInt(var16)));
                                var11 = GameEngine.fixedToInt(var20);
                                int[] var30 = RacingGame.u_ai_p;
                                if (var27 != null) {
                                    for (int var31 = var2; var31 < var3; var31++) {
                                        if (var11 >= var26 && var9 < var1) {
                                            int var32 = var31 - var2;

                                            for (int var33 = var9 - var26 - 1; var33 >= 0; var33--) {
                                                var30[var32] = 0;
                                                var32 += var15;
                                            }

                                            var32 = (var4 - 1) * var15 + var31 - var2;

                                            for (int var34 = var1 - var11 - 1; var34 >= 0; var34--) {
                                                var30[var32] = 0;
                                                var32 -= var15;
                                            }

                                            if (var9 < var11) {
                                                var22 = var31 - var2;
                                                var32 = 0;
                                                int var35 = 0;
                                                var17 = var24;
                                                var0 = (var14 << DeviceConfig.fixedPointShift) / (var11 - var9);
                                                if (var9 < var26) {
                                                    var32 = var0 * (var26 - var9);
                                                    var32 += 0;
                                                    var9 = (var26);
                                                } else {
                                                    var22 += var15 * (var9 - var26);
                                                }

                                                if (var11 > var1) {
                                                    var11 = var1;
                                                }

                                                int var36 = var27[var28[var17] & 0xFF];

                                                while (var9 < var11) {
                                                    var24 = var32 >> DeviceConfig.fixedPointShift;
                                                    if (var35 != var24) {
                                                        var17 += (var24 - var35) * var13;
                                                        var36 = var27[var28[var17] & 0xFF];
                                                        var35 = var24;
                                                    }

                                                    var30[var22] = var36;
                                                    var22 += var15;
                                                    var32 += var0;
                                                    var9++;
                                                }
                                            }

                                            var16 += var12;
                                            var20 += var21;
                                            var19 += var18;
                                            var9 = var16 >> DeviceConfig.fixedPointShift;
                                            var11 = var20 >> DeviceConfig.fixedPointShift;
                                            var24 = var19 >> DeviceConfig.fixedPointShift;
                                        }
                                    }
                                } else {
                                    for (int var37 = var2; var37 < var3; var37++) {
                                        if (var11 >= var26 && var9 < var1) {
                                            int var38 = var37 - var2;

                                            for (int var39 = var9 - var26 - 1; var39 >= 0; var39--) {
                                                var30[var38] = 0;
                                                var38 += var15;
                                            }

                                            var38 = (var4 - 1) * var15 + var37 - var2;

                                            for (int var40 = var1 - var11 - 1; var40 >= 0; var40--) {
                                                var30[var38] = 0;
                                                var38 -= var15;
                                            }

                                            if (var9 < var11) {
                                                var22 = var37 - var2;
                                                var38 = 0;
                                                int var41 = 0;
                                                var17 = var24;
                                                var0 = (var14 << DeviceConfig.fixedPointShift) / (var11 - var9);
                                                if (var9 < var26) {
                                                    var38 = var0 * (var26 - var9);
                                                    var38 += 0;
                                                    var9 = (var26);
                                                } else {
                                                    var22 += var15 * (var9 - var26);
                                                }

                                                if (var11 > var1) {
                                                    var11 = var1;
                                                }

                                                int var42 = var29[var17];

                                                while (var9 < var11) {
                                                    var24 = var38 >> DeviceConfig.fixedPointShift;
                                                    if (var41 != var24) {
                                                        var17 += (var24 - var41) * var13;
                                                        var42 = var29[var17];
                                                        var41 = var24;
                                                    }

                                                    var30[var22] = var42;
                                                    var22 += var15;
                                                    var38 += var0;
                                                    var9++;
                                                }
                                            }

                                            var16 += var12;
                                            var20 += var21;
                                            var19 += var18;
                                            var9 = var16 >> DeviceConfig.fixedPointShift;
                                            var11 = var20 >> DeviceConfig.fixedPointShift;
                                            var24 = var19 >> DeviceConfig.fixedPointShift;
                                        }
                                    }
                                }

                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_176(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_84(int var0, int var1, int var2, int var3) {
        return um_a_103(var0, var1, 1, var3, false);
    }

    public static int um_a_103(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_s var5;
        if ((var5 = um_a_142(um_a_112(var0, var1, false, var4))) == null) {
            return 0;
        }

        if (var5.u_z_a) {
            var1 = var5.u_as_a.length >> 2;
            if (var3 > GameEngine.FIXED_ONE) {
                var3 = GameEngine.FIXED_ONE;
            }

            var1 = GameEngine.fixedToInt(var1 * var3 - (GameEngine.FIXED_ONE >> 1) - 1);
            var0 = var5.u_as_a[(var1 << 2) + var2];
        } else {
            var0 = GameEngine.fixedToInt(var5.u_as_a[var2] * var3);
        }

        return var0;
    }

    public static void um_b_224() {
        u_i_c = 0;
        u_z_c = false;
        u_i_d = -1;
    }

    public static void um_a_73(int var0) {
        u_i_c = var0;
    }

    public static void um_a_125(int var0, boolean var1, int var2) {
        u_i_c = var0;
        u_z_c = var1;
        u_i_d = var2;
        if (var2 != -1) {
            if (u_i_d < 0) {
                u_i_d = 0;
                return;
            }

            if (u_i_d > 255) {
                u_i_d = 255;
            }
//#elif DEV_ZV10
    private UCls_s(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_189(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_143(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = false;
        }
    }

    public static void um_a_65() {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_145(Integer var0, UCls_s var1) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
        } else if (var1 == null) {
            um_a_143(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_143(var0, 2);
            }
        }
    }

    private static UCls_s um_a_142(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.get(var0);
        }
    }

    private static UCls_s um_b_250(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_112(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_143(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_187(UCls_s var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aod_b[var1];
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

    private static void um_b_245(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        UCls_s var5;
        if ((var5 = um_a_142(um_a_112(var0, var1, false, var3))) == null) {
            (var5 = new UCls_s(var4)).u_i_a = -1;
        }

        AnimatedSprite var6;
        if (var3) {
            var6 = RacingGame.u_aod_b[var0];
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (var6.u_ab_g != null) {
            if (var2 == null) {
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_187(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < var2.length; var9++) {
                    var7 = um_a_187(var5, var0, var2[var9], var3);
                }
            }
        }

        int var10 = 0;
        int[] var11 = new int[4];
        var6.um_a_211(var11, var1, 0, 0, 0);
        int var12 = var11[0];
        int var13 = var11[1];
        int var14 = var11[2] - var11[0];
        int var15 = var11[3] - var11[1];
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        var11 = new int[var14 * var15];

        for (int var16 = 0; var16 < var11.length; var16++) {
            var11[var16] = var7;
        }

        byte var17 = var6.u_ab_c[var1];
        int var18 = var6.u_as_a[var1];

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = var6.u_ab_d[var18] & 255;
            if (!DeviceConfig.hasShapeModules || var6.u_ab_h[var20] == 0) {
                int var21 = var6.u_as_b[var18] - var12;
                int var22 = var6.u_as_c[var18] - var13;
                int var23 = var6.u_ab_e[var18];
                byte var24 = var6.u_ab_a[var20];
                byte var25 = var6.u_ab_b[var20];
                boolean var26 = (var23 & 1) != 0;
                int var27 = (var23 & 2);
                if (var6.u_ab_g != null) {
                    var23 = var20;
                    AnimatedSprite var28 = var6;
                    int var29 = var23;
                    var10 = var6.u_ai_b[var29];
                    var29 = var28.um_b_226(var23);
                    var23 = var28.um_c_262(var23);
                    byte[] var30 = var28.u_ab_g;
                    int var31 = 0;
                    int var32;
                    if ((var32 = var29 * var23) > RacingGame.u_ai_p.length) {
                        new StringBuffer()
                            .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                            .append(var29)
                            .append(" x ")
                            .append(var23)
                            .append(" = ")
                            .append(var32)
                            .append(" > ")
                            .append(RacingGame.u_ai_p.length)
                            .append(") !!!");
                    }

                    int[] var33 = RacingGame.u_ai_p;
                    if (DeviceConfig.supportsPixelCodecIndexRun && var28.u_s_a == 25840) {
                        while (var31 < var32) {
                            int var34 = (var29 = var30[var10++] & 255) & var28.u_i_d;
                            var29 >>= var28.u_i_e;

                            while (var29-- >= 0) {
                                var33[var31++] = var34;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var28.u_s_a == 10225) {
                        while (var31 < var32) {
                            if ((var29 = var30[var10++] & 255) > 127) {
                                int var35 = var30[var10++] & 255;
                                var29 -= 128;

                                while (var29-- > 0) {
                                    var33[var31++] = var35;
                                }
                            } else {
                                var33[var31++] = var29;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var28.u_s_a == 22258) {
                        while (var31 < var32) {
                            if ((var29 = var30[var10++] & 255) > 127) {
                                var29 -= 128;

                                while (var29-- > 0) {
                                    var33[var31++] = var30[var10++] & 255;
                                }
                            } else {
                                int var36 = var30[var10++] & 255;

                                while (var29-- > 0) {
                                    var33[var31++] = var36;
                                }
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodec4Bpp && var28.u_s_a == 5632) {
                        while (var31 < var32) {
                            byte var37 = var30[var10++];
                            var33[var31++] = var37 >> 4 & 15;
                            var33[var31++] = var37 & 15;
                        }
                    } else if (DeviceConfig.supportsPixelCodec2Bpp && var28.u_s_a == 1024) {
                        while (var31 < var32) {
                            byte var38 = var30[var10++];
                            var33[var31++] = var38 >> 6 & 3;
                            var33[var31++] = var38 >> 4 & 3;
                            var33[var31++] = var38 >> 2 & 3;
                            var33[var31++] = var38 & 3;
                        }
                    } else if (DeviceConfig.supportsPixelCodec1Bpp && var28.u_s_a == 512) {
                        while (var31 < var32) {
                            byte var39 = var30[var10++];
                            var33[var31++] = var39 >> 7 & 1;
                            var33[var31++] = var39 >> 6 & 1;
                            var33[var31++] = var39 >> 5 & 1;
                            var33[var31++] = var39 >> 4 & 1;
                            var33[var31++] = var39 >> 3 & 1;
                            var33[var31++] = var39 >> 2 & 1;
                            var33[var31++] = var39 >> 1 & 1;
                            var33[var31++] = var39 & 1;
                        }
                    } else {
                        new StringBuffer().append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ").append(var28.u_s_a);
                    }

                    var10 = 1;
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_298()] != null && var6.u_aaimage_a[var6.um_e_298()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_298()][var20], RacingGame.u_ai_p, 0, var24, 0, 0, var24, var25);
                    var10 = 0;
                    var5.u_i_a = var6.um_e_298();
                }

                var23 = 0;
                byte var40;
                if (((var27) != 0)) {
                    var27 = var25 - 1;
                    var25 = -1;
                    var40 = -1;
                } else {
                    var27 = 0;
                    var25 = var25;
                    var40 = 1;
                }

                for (; var27 != var25; var27 += var40) {
                    var20 = (var22 + var27) * var14 + var21;
                    if (!var26) {
                        for (int var41 = var24; var41-- > 0; var20++) {
                            if (((var10) != 0)) {
                                if (RacingGame.u_ai_p[var23] != var7) {
                                    var11[var20] = RacingGame.u_ai_p[var23];
                                }
                            } else if ((RacingGame.u_ai_p[var23] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_p[var23];
                            }

                            var23++;
                        }
                    } else {
                        var23 += var24 - 1;

                        for (int var42 = 0; var42 < var24; var42++) {
                            if (((var10) != 0)) {
                                if (RacingGame.u_ai_p[var23 - var42] != var7) {
                                    var11[var20] = RacingGame.u_ai_p[var23 - var42];
                                }
                            } else if ((RacingGame.u_ai_p[var23 - var42] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_p[var23 - var42];
                            }

                            var20++;
                        }

                        var23++;
                    }
                }

                var18++;
            }
        }

        if (((var10) != 0)) {
            if (var5.u_ab_a == null) {
                var5.u_ab_a = new byte[var11.length];

                for (int var43 = 0; var43 < var11.length; var43++) {
                    var5.u_ab_a[var43] = (byte)var11[var43];
                }
            }

            if (var2 == null) {
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_187(var5, var0, var44, var3);
                }
            } else {
                for (int var45 = 0; var45 < var2.length; var45++) {
                    um_a_187(var5, var0, var2[var45], var3);
                }
            }
        } else {
            var5.u_ai_a = var11;
        }

        var5.u_as_a = new short[4];
        var5.u_as_a[0] = (short)var14;
        var5.u_as_a[1] = (short)var15;
        var5.u_as_a[2] = (short)var12;
        var5.u_as_a[3] = (short)var13;
        um_a_145(um_a_112(var0, var1, false, var3), var5);
    }

    public static void um_a_79(int var0, int var1) {
        um_a_116(var0, var1, null, -1, false, u_z_b);
    }

    public static void um_a_82(int var0, int var1, int var2) {
        um_a_116(var0, var1, null, 3, false, u_z_b);
    }

    public static void um_a_117(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_116(var0, var1, null, -1, true, false);
    }

    public static void um_a_115(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_116(var0, var1, null, 4, true, u_z_b);
    }

    private static void um_a_116(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        UCls_s var6;
        if ((var6 = um_a_142(um_a_112(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_245(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.u_aod_b[var0].um_b_224();
            }
        } else if (!var5) {
            um_b_245(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.u_aod_b[var0].um_b_224();
            }
        } else if (var3 > 0) {
            var5 = var5;
            var4 = var4;
            var3 = var3;
            var2 = var2;
            var1 = var1;
            var0 = var0;
            AnimatedSprite var7;
            if (var4) {
                var7 = RacingGame.u_aod_b[var0];
            } else {
                var7 = RacingGame.menuSprites[var0];
            }

            int var8 = var7.paletteCount;
            int var9 = var7.um_e_298();
            if (var2 != null) {
                var9 = var2[0];
            }

            UCls_s var10;
            if ((var10 = um_a_142(um_a_112(var0, var1, false, var4))) == null) {
                (var10 = new UCls_s(var5)).u_as_a = new short[var3 << 2];
                var10.u_aaimage_a = new Image[var8][];
            }

            short[] var11 = var10.u_as_a;
            Image[][] var12 = var10.u_aaimage_a;
            if (var10.u_aaimage_a[var9] == null) {
                int[] var13 = new int[4];
                int var14 = var1;
                var7.um_a_211(var13, var1, 0, 0, 0);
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
                if (var2 != null) {
                    var7.um_a_73(var2[0]);
                }

                int var22 = -var15;
                var15 = -var16;
                int var23 = var22;
                Graphics var24 = var20;
                var7.um_a_169(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_p, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                int[] var25 = new int[var17 * var18];
                var12[var9] = new Image[var3];

                for (int var26 = 0; var26 < var3; var26++) {
                    int var27;
                    int var28 = ((var27 = var26 + 1) << DeviceConfig.fixedPointShift) / var3;
                    int var29 = GameEngine.fixedToInt(var17 * var28);
                    int var30 = GameEngine.fixedToInt(var18 * var28);
                    if (var29 < 1) {
                        var29 = 1;
                    }

                    if (var30 < 1) {
                        var30 = 1;
                    }

                    var11[var26 << 2] = (short)var29;
                    var11[(var26 << 2) + 1] = (short)var30;
                    var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var28);
                    var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var28);

                    for (int var31 = 0; var31 < var30; var31++) {
                        for (int var32 = 0; var32 < var29; var32++) {
                            var15 = ((var15 = var32 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var17 >> 1);
                            var16 = ((var16 = var31 - (var30 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var18 >> 1);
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

                            var25[var32 + var31 * var29] = var15;
                        }
                    }

                    var12[var9][var26] = Image.createRGBImage(var25, var29, var30, true);
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_145(um_a_112(var0, var1, false, var4), var10);
            }
        }
    }

    public static void um_b_235(int var0, int var1, int var2) {
        um_b_244(var0, var1, null, var2, false, u_z_b);
    }

    public static void um_b_243(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_244(var0, 0, null, 4, true, u_z_b);
    }

    private static void um_b_244(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        UCls_s var6 = new UCls_s(var5);
        AnimatedSprite var7;
        if (var4) {
            var7 = RacingGame.u_aod_b[var0];
        } else {
            var7 = RacingGame.menuSprites[var0];
        }

        int var8 = var7.um_a_68(var1);
        var6.u_i_b = var8;
        var6.u_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = var7.um_d_287(var1, var9);
            um_a_116(var0, var10, var2, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_78(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_283(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_300(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
            var6.u_as_b[var9 * 5 + 4] = (short)var10;
        }

        um_a_145(um_a_112(var0, var1, true, var4), var6);
    }

    public static void um_b_232(int var0, int var1) {
        um_a_109(var0, var1, false);
    }

    public static void um_a_109(int var0, int var1, boolean var2) {
        um_b_250(um_a_112(var0, var1, false, var2));
    }

    public static void um_c_268(int var0, int var1) {
        um_b_242(var0, var1, false);
    }

    public static void um_b_242(int var0, int var1, boolean var2) {
        UCls_s var3;
        if ((var3 = um_a_142(um_a_112(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b; var4++) {
                um_b_250(um_a_112(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
            }

            um_b_250(um_a_112(var0, var1, true, var2));
        }
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_100(var0, var1, var2, var3, var4, var5, false, 0, false);
    }

    public static void um_a_100(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
        UCls_s var9;
        if ((var9 = um_a_142(um_a_112(var0, var1, false, var6))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 320) {
                var6 = (var8 != 0);
                int var10 = var7;
                int var11 = var5;
                int var12 = var4;
                int var13 = var3;
                var0 = var2;
                UCls_s var14 = var9;
                var7 = u_i_c;
                if (var6) {
                    var8 = 0;
                } else {
                    var8 = ((u_z_c) ? 1 : 0);
                }

                int var15 = u_i_d;
                if (var10 == 0) {
                    var10 = u_i_d;
                }

                int[] var16 = null;
                byte[] var17 = null;
                int[] var18 = null;
                int[] var19 = null;
                if (var14.u_ab_a != null && (var14.u_ai_a == null || var7 != var14.u_i_a)) {
                    if (var7 > var14.u_aai_a.length - 1) {
                        var7 = 0;
                    }

                    var16 = var14.u_aai_a[var7];
                    if (((var8) != 0)) {
                        if (var7 + 1 <= var14.u_aai_a.length - 1) {
                            if (var15 != -1) {
                                var18 = new int[var14.u_aai_a[var7 + 1].length];

                                for (int var20 = 0; var20 < var18.length; var20++) {
                                    var18[var20] = (var14.u_aai_a[var7 + 1][var20] & 0xFF) * var15 >> 8;
                                }
                            } else {
                                var18 = var14.u_aai_a[var7 + 1];
                            }
                        } else {
                            var8 = 0;
                        }
                    }

                    var17 = var14.u_ab_a;
                } else {
                    var19 = var14.u_ai_a;
                }

                var7 = var14.u_as_a[0] & '\uffff';
                var15 = var14.u_as_a[1] & '\uffff';
                int var21 = var14.u_as_a[2];
                int var22 = var14.u_as_a[3];
                int var23 = 0;
                int var24 = 0;
                int var25 = 0;
                int var26 = 0;
                int var27 = GameEngine.fixedToInt(var21 * var0);
                int var28 = GameEngine.fixedToInt(var22 * var0);
                int var29 = GameEngine.fixedToInt((var7 + var21) * var0);
                int var30 = GameEngine.fixedToInt((var15 + var22) * var0);
                var22 = var29 - var27;
                var21 = var30 - var28;
                if (var22 != 0 && var21 != 0) {
                    int var31;
                    byte var32;
                    int var33;
                    if ((var11 & 1) == 0) {
                        if (var13 + var29 > DeviceConfig.screenWidth) {
                            var25 = var13 + var29 - DeviceConfig.screenWidth;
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
                        if (var13 - var27 > DeviceConfig.screenWidth) {
                            var23 = var13 - var27 - DeviceConfig.screenWidth;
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
                        if (var12 + var30 > DeviceConfig.screenHeight) {
                            var26 = var12 + var30 - DeviceConfig.screenHeight;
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
                        if (var12 - var28 > DeviceConfig.screenHeight) {
                            var24 = var12 - var28 - DeviceConfig.screenHeight;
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
                        var30 = var28 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var0;
                        if (var32 > 0) {
                            var31 = var27 * var28;
                        } else {
                            int var36;
                            var31 = ((var36 = var7 - 1) << DeviceConfig.fixedPointShift) - var25 * var28 + GameEngine.FIXED_ONE - 1;
                        }

                        int var37;
                        if (var35 > 0) {
                            var37 = var4 * var30;
                        } else {
                            int var38;
                            var37 = ((var38 = var15 - 1) << DeviceConfig.fixedPointShift) - var26 * var30 + GameEngine.FIXED_ONE - 1;
                        }

                        var28 *= var32;
                        var30 *= var35;
                        int var39 = 0;
                        int var40 = var22 - var23 - var25;
                        int[] var41 = RacingGame.u_ai_p;
                        int var42 = 0;
                        if (var17 != null) {
                            int var43 = var4;
                            if (((var8) != 0)) {
                                while (var43 != var34) {
                                    var0 = GameEngine.fixedToInt(var37);
                                    var8 = var31;
                                    int var44 = var0 * var7;
                                    int var45 = var39;
                                    if (var0 >= 0 && var0 < var15) {
                                        for (int var46 = var27; var46 != var33; var46 += var32) {
                                            var0 = var8 >> DeviceConfig.fixedPointShift;
                                            var4 = (var18[var17[var0 + var44] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                            var41[var39] = var4 + (var16[var17[var0 + var44] & 0xFF] & 16777215);
                                            var39++;
                                            var8 += var28;
                                        }
                                    } else if (var0 >= 0) {
                                        var42++;
                                    }

                                    var39 = var45 + var40;
                                    var37 += var30;
                                    var43 += var35;
                                }
                            } else {
                                while (var43 != var34) {
                                    var0 = GameEngine.fixedToInt(var37);
                                    var8 = (var31);
                                    int var47 = var0 * var7;
                                    int var48 = var39;
                                    if (var0 >= 0 && var0 < var15) {
                                        for (int var49 = var27; var49 != var33; var49 += var32) {
                                            var0 = var8 >> DeviceConfig.fixedPointShift;
                                            var41[var39] = var16[var17[var0 + var47] & 0xFF];
                                            var39++;
                                            var8 += var28;
                                        }
                                    } else if (var0 >= 0) {
                                        var42++;
                                    }

                                    var39 = var48 + var40;
                                    var37 += var30;
                                    var43 += var35;
                                }
                            }
                        } else {
                            for (int var50 = var4; var50 != var34; var50 += var35) {
                                var0 = GameEngine.fixedToInt(var37);
                                var8 = (var31);
                                int var51 = var0 * var7;
                                int var52 = var39;
                                if (var0 >= 0 && var0 < var15) {
                                    for (int var53 = var27; var53 != var33; var53 += var32) {
                                        var0 = var8 >> DeviceConfig.fixedPointShift;
                                        var41[var39] = var19[var0 + var51];
                                        var39++;
                                        var8 += var28;
                                    }
                                } else if (var0 >= 0) {
                                    var42++;
                                }

                                var39 = var52 + var40;
                                var37 += var30;
                            }
                        }

                        int var54 = (var22 - var23 - var25) * (var21 - var24 - var26 - var42);
                        if (var6) {
                            if (var10 != -1) {
                                for (int var55 = 0; var55 < var54; var55++) {
                                    var41[var55] &= var10 << 24 | 16777215;
                                }
                            } else {
                                for (int var56 = 0; var56 < var54; var56++) {
                                    if (var41[var56] != 16711935) {
                                        var41[var56] = -16777216;
                                    }
                                }
                            }
                        }

                        int var57 = var22 - var23 - var25;
                        int var58 = var22 - var23 - var25;
                        int var59 = var21 - var24 - var26 - var42;
                        int var60 = var58;
                        int var61 = var3;
                        int var62 = var2;
                        int var63 = var57;
                        int[] var64 = var41;
                        Graphics var65 = GameEngine.graphics;
                        GameEngine.um_a_176(GameEngine.graphics, var64, 0, var63, var62, var61, var60, var59, true, true, 0);
                    }
                }
            }
        }
    }

    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_s var11;
        if ((var11 = um_a_142(um_a_112(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var12 = false;
        int var13 = 0;

        for (int var14 = 0; var14 < var11.u_i_b; var14++) {
            var13 += var11.u_as_b[var14 * 5];
        }

        int var15 = 0;
        var6 = var6 * var13 / var7;

        for (int var16 = 0; var16 < var11.u_i_b; var16++) {
            if ((var6 -= var11.u_as_b[var16 * 5]) < 0) {
                var15 = var16;
                break;
            }
        }

        if (var15 > var13 - 1) {
            var15 = var13 - 1;
            var12 = true;
        }

        if (var9) {
            u_i_d = 255 - var15 * 255 / 12;
        }

        var7 = GameEngine.fixedToInt(var11.u_as_b[var15 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var11.u_as_b[var15 * 5 + 2] * var2);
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

        short var17 = var11.u_as_b[var15 * 5 + 4];
        um_a_100(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_s var11 = um_a_142(um_a_112(53, var1, true, false));
        int var12 = 0;
        var12 = var3 % var11.u_i_b;
        var2 = GameEngine.fixedToInt(var11.u_as_b[var12 * 5 + 1] * var4);
        var3 = GameEngine.fixedToInt(var11.u_as_b[var12 * 5 + 2] * var4);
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

        short var13 = var11.u_as_b[var12 * 5 + 4];
        um_a_100(53, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            var1 = DeviceConfig.screenWidth;
            var9 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < var1) {
                UCls_s var10;
                if ((var10 = um_a_142(um_a_112(var0, 0, false, true))) != null) {
                    int var11 = u_i_c;
                    int var12 = (var8 & 1);
                    int var13 = var10.u_as_a[0] & '\uffff';
                    int var14 = var10.u_as_a[1] & '\uffff';
                    int var15;
                    int var16 = var15 = var3 - var2;
                    int var17;
                    int var18 = (var17 = var13 << DeviceConfig.fixedPointShift) / var15;
                    int var19 = 0;
                    if (((var12) != 0)) {
                        var19 = var17 - var18;
                        var18 = -var18;
                    }

                    int var20;
                    var12 = ((var20 = var5 - var4) << DeviceConfig.fixedPointShift) / var15;
                    int var21;
                    var21 = ((var21 = var6 - var7) << DeviceConfig.fixedPointShift) / var15;
                    int var22 = 0;
                    if (var5 != var4) {
                        var22 = (var16 << DeviceConfig.fixedPointShift) / Math.abs(var20);
                    }

                    var16 = var4 << DeviceConfig.fixedPointShift;
                    var20 = var7 << DeviceConfig.fixedPointShift;
                    if (var2 < 0) {
                        int var23 = 0 - var2;
                        var15 -= var23;
                        if ((var19 += var18 * var23) < 0 || var19 >= var17) {
                            return;
                        }

                        var16 += var12 * var23;
                        var20 += var21 * var23;
                        var4 = GameEngine.fixedToInt(var16);
                        var7 = GameEngine.fixedToInt(var20);
                        var2 = 0;
                    }

                    int var24;
                    if ((var24 = GameEngine.fixedToInt(var19)) < 0 || var24 >= var13 || var15 <= 0) {
                        if (var24 < var13) {
                            return;
                        }

                        var24 = var13 - 1;
                    }

                    if (var3 > var1) {
                        int var25 = var3 - var1;
                        var15 -= var25;
                        var5 = GameEngine.fixedToInt((var5 << DeviceConfig.fixedPointShift) - var12 * var25);
                        var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var21 * var25);
                        var3 = var1;
                    }

                    if (var4 >= var9) {
                        var1 = GameEngine.fixedToInt((var4 - var9 + 1) * var22);
                        var15 -= var1;
                        var2 += var1;
                        if ((var19 += var18 * var1) < 0 || var19 >= var17) {
                            return;
                        }

                        var7 = GameEngine.fixedToInt(var20 += var21 * var1);
                        var16 = (var4 = var9 - 1) << DeviceConfig.fixedPointShift;
                    }

                    if (var5 >= var9) {
                        var1 = GameEngine.fixedToInt((var5 - var9 + 1) * var22);
                        var15 -= var1;
                        var3 = var2 + var15;
                        var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var21 * var1);
                        var5 = var9 - 1;
                    }

                    if (var15 > 0) {
                        int var26;
                        if ((var26 = Math.min(var4, var5)) < 0) {
                            var26 = 0;
                        }

                        if ((var1 = Math.max(var6, var7)) > var9) {
                            var1 = var9;
                        }

                        if ((var4 = var1 - var26) > 0) {
                            if ((var5 = var4 * var15) < RacingGame.u_ai_p.length) {
                                int[] var27 = null;
                                byte[] var28 = null;
                                int[] var29 = null;
                                if (var10.u_ab_a != null) {
                                    if (var11 > var10.u_aai_a.length - 1) {
                                        var11 = 0;
                                    }

                                    var27 = var10.u_aai_a[var11];
                                    var28 = var10.u_ab_a;
                                } else {
                                    var29 = var10.u_ai_a;
                                }

                                var9 = ((GameEngine.fixedToInt(var16)));
                                var11 = GameEngine.fixedToInt(var20);
                                int[] var30 = RacingGame.u_ai_p;
                                if (var27 != null) {
                                    for (int var31 = var2; var31 < var3; var31++) {
                                        if (var11 >= var26 && var9 < var1) {
                                            int var32 = var31 - var2;

                                            for (int var33 = var9 - var26 - 1; var33 >= 0; var33--) {
                                                var30[var32] = 0;
                                                var32 += var15;
                                            }

                                            var32 = (var4 - 1) * var15 + var31 - var2;

                                            for (int var34 = var1 - var11 - 1; var34 >= 0; var34--) {
                                                var30[var32] = 0;
                                                var32 -= var15;
                                            }

                                            if (var9 < var11) {
                                                var22 = var31 - var2;
                                                var32 = 0;
                                                int var35 = 0;
                                                var17 = var24;
                                                var0 = (var14 << DeviceConfig.fixedPointShift) / (var11 - var9);
                                                if (var9 < var26) {
                                                    var32 = var0 * (var26 - var9);
                                                    var32 += 0;
                                                    var9 = (var26);
                                                } else {
                                                    var22 += var15 * (var9 - var26);
                                                }

                                                if (var11 > var1) {
                                                    var11 = var1;
                                                }

                                                int var36 = var27[var28[var17] & 0xFF];

                                                while (var9 < var11) {
                                                    var24 = var32 >> DeviceConfig.fixedPointShift;
                                                    if (var35 != var24) {
                                                        var17 += (var24 - var35) * var13;
                                                        var36 = var27[var28[var17] & 0xFF];
                                                        var35 = var24;
                                                    }

                                                    var30[var22] = var36;
                                                    var22 += var15;
                                                    var32 += var0;
                                                    var9++;
                                                }
                                            }

                                            var16 += var12;
                                            var20 += var21;
                                            var19 += var18;
                                            var9 = var16 >> DeviceConfig.fixedPointShift;
                                            var11 = var20 >> DeviceConfig.fixedPointShift;
                                            var24 = var19 >> DeviceConfig.fixedPointShift;
                                        }
                                    }
                                } else {
                                    for (int var37 = var2; var37 < var3; var37++) {
                                        if (var11 >= var26 && var9 < var1) {
                                            int var38 = var37 - var2;

                                            for (int var39 = var9 - var26 - 1; var39 >= 0; var39--) {
                                                var30[var38] = 0;
                                                var38 += var15;
                                            }

                                            var38 = (var4 - 1) * var15 + var37 - var2;

                                            for (int var40 = var1 - var11 - 1; var40 >= 0; var40--) {
                                                var30[var38] = 0;
                                                var38 -= var15;
                                            }

                                            if (var9 < var11) {
                                                var22 = var37 - var2;
                                                var38 = 0;
                                                int var41 = 0;
                                                var17 = var24;
                                                var0 = (var14 << DeviceConfig.fixedPointShift) / (var11 - var9);
                                                if (var9 < var26) {
                                                    var38 = var0 * (var26 - var9);
                                                    var38 += 0;
                                                    var9 = (var26);
                                                } else {
                                                    var22 += var15 * (var9 - var26);
                                                }

                                                if (var11 > var1) {
                                                    var11 = var1;
                                                }

                                                int var42 = var29[var17];

                                                while (var9 < var11) {
                                                    var24 = var38 >> DeviceConfig.fixedPointShift;
                                                    if (var41 != var24) {
                                                        var17 += (var24 - var41) * var13;
                                                        var42 = var29[var17];
                                                        var41 = var24;
                                                    }

                                                    var30[var22] = var42;
                                                    var22 += var15;
                                                    var38 += var0;
                                                    var9++;
                                                }
                                            }

                                            var16 += var12;
                                            var20 += var21;
                                            var19 += var18;
                                            var9 = var16 >> DeviceConfig.fixedPointShift;
                                            var11 = var20 >> DeviceConfig.fixedPointShift;
                                            var24 = var19 >> DeviceConfig.fixedPointShift;
                                        }
                                    }
                                }

                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_176(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_84(int var0, int var1, int var2, int var3) {
        return um_a_103(var0, var1, 1, var3, false);
    }

    public static int um_a_103(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_s var5;
        if ((var5 = um_a_142(um_a_112(var0, var1, false, var4))) == null) {
            return 0;
        }

        if (var5.u_z_a) {
            var1 = var5.u_as_a.length >> 2;
            if (var3 > GameEngine.FIXED_ONE) {
                var3 = GameEngine.FIXED_ONE;
            }

            var1 = GameEngine.fixedToInt(var1 * var3 - (GameEngine.FIXED_ONE >> 1) - 1);
            var0 = var5.u_as_a[(var1 << 2) + var2];
        } else {
            var0 = GameEngine.fixedToInt(var5.u_as_a[var2] * var3);
        }

        return var0;
    }

    public static void um_b_224() {
        u_i_c = 0;
        u_z_c = false;
        u_i_d = -1;
    }

    public static void um_a_73(int var0) {
        u_i_c = var0;
    }

    public static void um_a_125(int var0, boolean var1, int var2) {
        u_i_c = var0;
        u_z_c = var1;
        u_i_d = var2;
        if (var2 != -1) {
            if (u_i_d < 0) {
                u_i_d = 0;
                return;
            }

            if (u_i_d > 255) {
                u_i_d = 255;
            }
//#else
    private UCls_s(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_187(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_141(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = true;
        }
    }

    public static void um_a_64() {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_143(Integer var0, UCls_s var1) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
        } else if (var1 == null) {
            um_a_141(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_141(var0, 2);
            }
        }
    }

    private static UCls_s um_a_140(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.get(var0);
        }
    }

    private static UCls_s um_b_248(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_s)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_109(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_141(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_185(UCls_s var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aoi_b[var1];
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.u_aai_a == null) {
            var0.u_aai_a = new int[var4.u_i_c][];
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

    public static void um_a_81(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, var2, false, u_z_b);
    }

    private static void um_a_113(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
                    var6 = RacingGame.u_aoi_b[var0];
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

                int var7 = var6.u_i_c;

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    UCls_s var10;
                    if ((var10 = um_a_140(um_a_109(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new UCls_s(var5)).u_as_a = new short[var3 << 2];
                        var10.u_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.u_as_a;
                    Image[][] var12 = var10.u_aaimage_a;
                    if (var10.u_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
                    var6.um_a_207(var13, var1, 0, 0, 0);
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.u_ai_a = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.u_ai_a = RacingGame.u_ai_r = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
                    var6.um_a_72(var9);
                    if (var2 != null) {
                        var6.um_a_72(var2[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    Graphics var25 = var20;
                    var6.um_a_167(var25, var14, var24, var23, 0, 0, 0);
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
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

                                if (((var15 = RacingGame.u_ai_r[var15 + var16 * var17]) & 16777215) == var21) {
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

                    um_a_143(um_a_109(var0, var1, false, ((var4) != 0)), var10);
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
            UCls_s var36;
            if ((var36 = um_a_140(um_a_109(var0, var1, false, var35))) == null) {
                var36 = new UCls_s(var34);
            }

            AnimatedSprite var37;
            if (var35) {
                var37 = RacingGame.u_aoi_b[var0];
            } else {
                var37 = RacingGame.menuSprites[var0];
            }

            int var38 = 0;
            if (var37.u_ab_g != null) {
                if (var2 == null) {
                    for (int var39 = 0; var39 < var37.u_i_c; var39++) {
                        var38 = um_a_185(var36, var0, var39, var35);
                    }
                } else {
                    for (int var40 = 0; var40 < var2.length; var40++) {
                        var38 = um_a_185(var36, var0, var2[var40], var35);
                    }
                }
            }

            int var41 = 0;
            int[] var42 = new int[4];
            var37.um_a_207(var42, var1, 0, 0, 0);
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
                        int var61 = var59.um_b_224(var41);
                        var4 = var59.um_c_260(var41);
                        byte[] var62 = var59.u_ab_g;
                        int var63 = 0;
                        if ((var51 = var61 * var4) > RacingGame.u_ai_r.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var61)
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
                                .append(var51)
                                .append(" > ")
                                .append(RacingGame.u_ai_r.length)
                                .append(") !!!");
                        }

                        int[] var64 = RacingGame.u_ai_r;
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
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_295()] != null && var37.u_aaimage_a[var37.um_e_295()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_295()][var51], RacingGame.u_ai_r, 0, var55, 0, 0, var55, var56);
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
                                    if (RacingGame.u_ai_r[var74] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74];
                                    }
                                } else if ((RacingGame.u_ai_r[var74] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74];
                                }

                                var74++;
                            }
                        } else {
                            var74 += var55 - 1;

                            for (int var78 = 0; var78 < var55; var78++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_r[var74 - var78] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74 - var78];
                                    }
                                } else if ((RacingGame.u_ai_r[var74 - var78] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74 - var78];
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
                    for (int var80 = 0; var80 < var37.u_i_c; var80++) {
                        um_a_185(var36, var0, var80, var35);
                    }
                } else {
                    for (int var81 = 0; var81 < var2.length; var81++) {
                        um_a_185(var36, var0, var2[var81], var35);
                    }
                }
            }

            var36.u_as_a = new short[4];
            var36.u_as_a[0] = (short)var45;
            var36.u_as_a[1] = (short)var46;
            var36.u_as_a[2] = (short)var43;
            var36.u_as_a[3] = (short)var44;
            um_a_143(um_a_109(var0, var1, false, var35), var36);
        }
    }

    public static void um_b_233(int var0, int var1, int var2) {
        boolean var3 = u_z_b;
        boolean var4 = false;
        byte var5 = 3;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_s var7 = new UCls_s(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_67(var1);
        var7.u_i_a = var9;
        var7.u_as_b = new short[var9 * 5];

        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_285(var1, var10);
            um_a_113(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_77(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_281(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_297(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d[var1] + var10];
            var7.u_as_b[var10 * 5 + 4] = (short)var11;
        }

        um_a_143(um_a_109(var0, var1, true, false), var7);
    }

    public static void um_a_78(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        um_b_248(um_a_109(var0, var1, false, false));
    }

    public static void um_b_230(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        UCls_s var3;
        if ((var3 = um_a_140(um_a_109(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.u_i_a; var4++) {
                um_b_248(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, false));
            }

            um_b_248(um_a_109(var0, var1, true, false));
        }
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        UCls_s var7;
        if ((var7 = um_a_140(um_a_109(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_s var11 = var7;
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
                GameEngine.um_a_176(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
            }
        }
    }

    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        UCls_s var10;
        if ((var10 = um_a_140(um_a_109(var0, var1, true, var8))) == null) {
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
        um_a_96(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void um_b_222() {
        u_i_b = 0;
        u_i_c = -1;
    }

    public static void um_a_122(int var0, boolean var1, int var2) {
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
//#endif
        }
    }
}

//#endif