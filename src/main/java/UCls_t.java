//#if DEV_KE970 || DEV_KS360 || DEV_S8000
//#if DEV_S8000
//#else
import java.util.Hashtable;
//#endif
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_t {
//#if DEV_S8000
    private static int u_i_a = DeviceConfig.screenWidth;
    private static int u_i_b = DeviceConfig.screenHeight;
    static boolean u_z_a = true;
    private static int u_i_c = u_i_a;
    private static int u_i_d = u_i_b;
    static Image u_image_a;
    static Graphics u_graphics_a = (u_image_a = Image.createImage(u_i_c, u_i_d)).getGraphics();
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

//#if DEV_S8000
    public static void um_a_168(Graphics var0, Image var1) {
        if (!u_z_a) {
            var0.drawRegion(var1, 0, 0, u_i_c, u_i_d, 0, 0, 0, 20);
        } else {
            int var2 = u_i_c >> 3;
            int var3 = u_i_d >> 3;
//#else
    private UCls_t(boolean var0) {
        this.u_z_a = var0;
    }
//#endif

//#if DEV_KS360
    public static void um_a_183(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_138(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = true;
        }
    }

    private static void um_a_140(Integer var0, UCls_t var1) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
        } else if (var1 == null) {
            um_a_138(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_138(var0, 2);
            }
        }
    }

    private static UCls_t um_a_137(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
            return null;
        } else {
            return (UCls_t)u_hashtable_a.get(var0);
        }
    }

    private static UCls_t um_b_245(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
            return null;
        } else {
            return (UCls_t)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_106(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_138(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_181(UCls_t var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aoj_b[var1];
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.u_aai_a == null) {
            var0.u_aai_a = new int[var4.u_i_d][];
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
//#elif DEV_S8000
            for (int var4 = 0; var4 < 8; var4++) {
                for (int var5 = 0; var5 < 8; var5++) {
                    var0.drawRegion(var1, var4 * var2, var5 * var3, var2, var3, 5, u_i_d - var3 * (var5 + 1), var4 * var2, 20);
//#else
    public static void um_a_183(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_138(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = true;
        }
    }

    private static void um_a_140(Integer var0, UCls_t var1) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
        } else if (var1 == null) {
            um_a_138(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_138(var0, 2);
            }
        }
    }

    private static UCls_t um_a_137(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
            return null;
        } else {
            return (UCls_t)u_hashtable_a.get(var0);
        }
    }

    private static UCls_t um_b_244(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
            return null;
        } else {
            return (UCls_t)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_108(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_138(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_181(UCls_t var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite var4;
        if (((var3) != 0)) {
            var4 = RacingGame.u_aoj_b[var1];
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
//#endif
                }
//#if DEV_KS360
            }
        }

        return var3;
    }

    public static void um_a_78(int var0, int var1, int var2) {
        um_a_110(var0, var1, null, var2, false, u_z_b);
    }

    private static void um_a_110(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
                    var6 = RacingGame.u_aoj_b[var0];
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

                int var7 = var6.u_i_d;

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    UCls_t var10;
                    if ((var10 = um_a_137(um_a_106(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new UCls_t(var5)).u_as_a = new short[var3 << 2];
                        var10.u_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.u_as_a;
                    Image[][] var12 = var10.u_aaimage_a;
                    if (var10.u_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
                    var6.um_a_204(var13, var1, 0, 0, 0);
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_r = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
                    var6.um_d_280(var9);
                    if (var2 != null) {
                        var6.um_d_280(var2[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    var20 = var20;
                    var6.um_a_163(var20, var14, var24, var23, 0, 0, 0);
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    int[] var25 = new int[var17 * var18];
                    var12[var9] = new Image[var3];

                    for (int var26 = 0; var26 < var3; var26++) {
                        int var27 = ((var16 = var26 + 1) << DeviceConfig.fixedPointShift) / var3;
                        int var28 = GameEngine.fixedToInt(var17 * var27);
                        int var29 = GameEngine.fixedToInt(var18 * var27);
                        if (var28 < 1) {
                            var28 = 1;
                        }

                        if (var29 < 1) {
                            var29 = 1;
                        }

                        var11[var26 << 2] = (short)var28;
                        var11[(var26 << 2) + 1] = (short)var29;
                        var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var27);
                        var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var27);

                        for (int var30 = 0; var30 < var29; var30++) {
                            for (int var31 = 0; var31 < var28; var31++) {
                                var15 = ((var14 = var31 - (var28 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var17 >> 1);
                                int var32;
                                var16 = ((var32 = var30 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var18 >> 1);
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

                                var25[var31 + var30 * var28] = var15;
                            }
                        }

                        var12[var9][var26] = Image.createRGBImage(var25, var28, var29, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    um_a_140(um_a_106(var0, var1, false, ((var4) != 0)), var10);
                    if (var2 != null) {
                        break;
                    }
                }
            }
        } else {
            boolean var33 = var5;
            boolean var34 = (var4 != 0);
            var2 = var2;
            var1 = var1;
            var0 = var0;
            UCls_t var35;
            if ((var35 = um_a_137(um_a_106(var0, var1, false, var34))) == null) {
                var35 = new UCls_t(var33);
            }

            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.u_aoj_b[var0];
            } else {
                var36 = RacingGame.menuSprites[var0];
            }

            int var37 = 0;
            if (var36.u_ab_g != null) {
                if (var2 == null) {
                    for (int var38 = 0; var38 < var36.u_i_d; var38++) {
                        var37 = um_a_181(var35, var0, var38, var34);
                    }
                } else {
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_181(var35, var0, var2[var39], var34);
                    }
                }
            }

            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_204(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
            }

            byte var47 = var36.u_ab_c[var1];
            int var48 = var36.u_as_a[var1];

            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d[var48] & 255;
                if (!DeviceConfig.hasShapeModules || var36.u_ab_h[var50] == 0) {
                    int var51 = var36.u_as_b[var48] - var42;
                    int var52 = var36.u_as_c[var48] - var43;
                    int var53 = var36.u_ab_e[var48];
                    byte var54 = var36.u_ab_a[var50];
                    int var55 = var36.u_ab_b[var50];
                    boolean var56 = (var53 & 1) != 0;
                    boolean var57b = (var53 & 2) != 0;
                    byte var57;
                    if (var36.u_ab_g != null) {
                        var4 = var50;
                        AnimatedSprite var58 = var36;
                        var53 = var4;
                        int var59 = var36.u_ai_b[var53];
                        int var60 = var58.um_b_221(var4);
                        var4 = var58.um_c_257(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var60)
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
                                .append(var63)
                                .append(" > ")
                                .append(RacingGame.u_ai_r.length)
                                .append(") !!!");
                        }

                        int[] var64 = RacingGame.u_ai_r;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_e;
                                var50 >>= var58.u_i_f;

                                while (var50-- >= 0) {
                                    var64[var62++] = var65;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var58.u_s_a == 10225) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    int var66 = var61[var59++] & 255;
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        var64[var62++] = var66;
                                    }
                                } else {
                                    var64[var62++] = var50;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var58.u_s_a == 22258) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        var64[var62++] = var61[var59++] & 255;
                                    }
                                } else {
                                    int var67 = var61[var59++] & 255;

                                    while (var50-- > 0) {
                                        var64[var62++] = var67;
                                    }
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && var58.u_s_a == 5632) {
                            while (var62 < var63) {
                                byte var68 = var61[var59++];
                                var64[var62++] = var68 >> 4 & 15;
                                var64[var62++] = var68 & 15;
                            }
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && var58.u_s_a == 1024) {
                            while (var62 < var63) {
                                byte var69 = var61[var59++];
                                var64[var62++] = var69 >> 6 & 3;
                                var64[var62++] = var69 >> 4 & 3;
                                var64[var62++] = var69 >> 2 & 3;
                                var64[var62++] = var69 & 3;
                            }
                        } else if (DeviceConfig.supportsPixelCodec1Bpp && var58.u_s_a == 512) {
                            while (var62 < var63) {
                                byte var70 = var61[var59++];
                                var64[var62++] = var70 >> 7 & 1;
                                var64[var62++] = var70 >> 6 & 1;
                                var64[var62++] = var70 >> 5 & 1;
                                var64[var62++] = var70 >> 4 & 1;
                                var64[var62++] = var70 >> 3 & 1;
                                var64[var62++] = var70 >> 2 & 1;
                                var64[var62++] = var70 >> 1 & 1;
                                var64[var62++] = var70 & 1;
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                .append(var58.u_s_a);
                        }

                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_292()] != null && var36.u_aaimage_a[var36.um_e_292()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_292()][var50], RacingGame.u_ai_r, 0, var54, 0, 0, var54, var55);
                        var40 = false;
                    }

                    int var71 = 0;
                    int var72;
                    byte var73;
                    if (var57b) {
                        var72 = var55 - 1;
                        var57 = -1;
                        var73 = -1;
                    } else {
                        var72 = 0;
                        var57 = (byte)var55;
                        var73 = 1;
                    }

                    for (; var72 != var57; var72 += var73) {
                        var55 = (var52 + var72) * var44 + var51;
                        if (!var56) {
                            for (int var74 = var54; var74-- > 0; var55++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71] != var37) {
                                        var41[var55] = RacingGame.u_ai_r[var71];
                                    }
                                } else if ((RacingGame.u_ai_r[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71];
                                }

                                var71++;
                            }
                        } else {
                            var71 += var54 - 1;

                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.u_ai_r[var71 - var75];
                                    }
                                } else if ((RacingGame.u_ai_r[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71 - var75];
                                }

                                var55++;
                            }

                            var71++;
                        }
                    }

                    var48++;
                }
            }

            if (var40) {
                if (var35.u_ab_a == null) {
                    var35.u_ab_a = new byte[var41.length];

                    for (int var76 = 0; var76 < var41.length; var76++) {
                        var35.u_ab_a[var76] = (byte)var41[var76];
                    }
                }

                if (var2 == null) {
                    for (int var77 = 0; var77 < var36.u_i_d; var77++) {
                        um_a_181(var35, var0, var77, var34);
                    }
                } else {
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_181(var35, var0, var2[var78], var34);
                    }
                }
            }

            var35.u_as_a = new short[4];
            var35.u_as_a[0] = (short)var44;
            var35.u_as_a[1] = (short)var45;
            var35.u_as_a[2] = (short)var42;
            var35.u_as_a[3] = (short)var43;
            um_a_140(um_a_106(var0, var1, false, var34), var35);
        }
    }

    public static void um_b_230(int var0, int var1, int var2) {
        boolean var3 = u_z_b;
        boolean var4 = false;
        byte var5 = 3;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_t var7 = new UCls_t(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_64(var1);
        var7.u_i_a = var9;
        var7.u_as_b = new short[var9 * 5];

        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_282(var1, var10);
            um_a_110(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_74(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_278(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_294(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d[var1] + var10];
            var7.u_as_b[var10 * 5 + 4] = (short)var11;
        }

        um_a_140(um_a_106(var0, var1, true, false), var7);
    }

    public static void um_a_75(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        um_b_245(um_a_106(var0, var1, false, false));
    }

    public static void um_b_227(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        UCls_t var3;
        if ((var3 = um_a_137(um_a_106(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.u_i_a; var4++) {
                um_b_245(um_a_106(var0, var3.u_as_b[var4 * 5 + 4], false, false));
            }

            um_b_245(um_a_106(var0, var1, true, false));
        }
    }

    public static void um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        UCls_t var7;
        if ((var7 = um_a_137(um_a_106(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_t var11 = var7;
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
                GameEngine.drawRegion(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
            }
        }
    }

    public static boolean um_a_90(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        UCls_t var10;
        if ((var10 = um_a_137(um_a_106(var0, var1, true, var8))) == null) {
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
        um_a_93(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void um_a_61() {
        u_i_b = 0;
        u_i_c = -1;
    }

    public static void um_a_119(int var0, boolean var1, int var2) {
        u_i_b = var0;
        u_i_c = var2;
        if (var2 != -1) {
            if (u_i_c < 0) {
                u_i_c = 0;
                return;
            }

            if (u_i_c > 255) {
                u_i_c = 255;
//#elif DEV_S8000
//#else
            }
        }

        return var3;
    }

    public static void um_a_79(int var0, int var1, int var2) {
        um_a_111(var0, var1, null, var2, false, u_z_b);
    }

    private static void um_a_111(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
                    var6 = RacingGame.u_aoj_b[var0];
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

                int var7 = var6.paletteCount;

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    UCls_t var10;
                    if ((var10 = um_a_137(um_a_108(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new UCls_t(var5)).u_as_a = new short[var3 << 2];
                        var10.u_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.u_as_a;
                    Image[][] var12 = var10.u_aaimage_a;
                    if (var10.u_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
                    var6.um_a_203(var13, var1, 0, 0, 0);
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_w.length) {
                        RacingGame.u_ai_w = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_w = new int[var17 * var18];
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
                    var6.um_a_70(var9);
                    if (var2 != null) {
                        var6.um_a_70(var2[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    var20 = var20;
                    var6.um_a_163(var20, var14, var24, var23, 0, 0, 0);
                    RacingGame.getImageRgb(var19, RacingGame.u_ai_w, 0, var17, 0, 0, var17, var18);
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    int[] var25 = new int[var17 * var18];
                    var12[var9] = new Image[var3];

                    for (int var26 = 0; var26 < var3; var26++) {
                        int var27 = ((var16 = var26 + 1) << DeviceConfig.fixedPointShift) / var3;
                        int var28 = GameEngine.fixedToInt(var17 * var27);
                        int var29 = GameEngine.fixedToInt(var18 * var27);
                        if (var28 < 1) {
                            var28 = 1;
                        }

                        if (var29 < 1) {
                            var29 = 1;
                        }

                        var11[var26 << 2] = (short)var28;
                        var11[(var26 << 2) + 1] = (short)var29;
                        var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var27);
                        var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var27);

                        for (int var30 = 0; var30 < var29; var30++) {
                            for (int var31 = 0; var31 < var28; var31++) {
                                var15 = ((var14 = var31 - (var28 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var17 >> 1);
                                int var32;
                                var16 = ((var32 = var30 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var18 >> 1);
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

                                if (((var15 = RacingGame.u_ai_w[var15 + var16 * var17]) & 16777215) == var21) {
                                    var15 = 16711935;
                                }

                                var25[var31 + var30 * var28] = var15;
                            }
                        }

                        var12[var9][var26] = Image.createRGBImage(var25, var28, var29, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    um_a_140(um_a_108(var0, var1, false, ((var4) != 0)), var10);
                    if (var2 != null) {
                        break;
                    }
                }
            }
        } else {
            boolean var33 = var5;
            boolean var34 = (var4 != 0);
            var2 = var2;
            var1 = var1;
            var0 = var0;
            UCls_t var35;
            if ((var35 = um_a_137(um_a_108(var0, var1, false, var34))) == null) {
                var35 = new UCls_t(var33);
            }

            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.u_aoj_b[var0];
            } else {
                var36 = RacingGame.menuSprites[var0];
            }

            int var37 = 0;
            if (var36.u_ab_g != null) {
                if (var2 == null) {
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_181(var35, var0, var38, var34);
                    }
                } else {
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_181(var35, var0, var2[var39], var34);
                    }
                }
            }

            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_203(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
            }

            byte var47 = var36.u_ab_c[var1];
            int var48 = var36.u_as_a[var1];

            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d[var48] & 255;
                if (!DeviceConfig.hasShapeModules || var36.u_ab_h[var50] == 0) {
                    int var51 = var36.u_as_b[var48] - var42;
                    int var52 = var36.u_as_c[var48] - var43;
                    int var53 = var36.u_ab_e[var48];
                    byte var54 = var36.u_ab_a[var50];
                    int var55 = var36.u_ab_b[var50];
                    boolean var56 = (var53 & 1) != 0;
                    boolean var57b = (var53 & 2) != 0;
                    byte var57;
                    if (var36.u_ab_g != null) {
                        var4 = var50;
                        AnimatedSprite var58 = var36;
                        var53 = var4;
                        int var59 = var36.u_ai_b[var53];
                        int var60 = var58.um_b_221(var4);
                        var4 = var58.um_c_256(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_w.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var60)
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
                                .append(var63)
                                .append(" > ")
                                .append(RacingGame.u_ai_w.length)
                                .append(") !!!");
                        }

                        int[] var64 = RacingGame.u_ai_w;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_d;
                                var50 >>= var58.u_i_e;

                                while (var50-- >= 0) {
                                    var64[var62++] = var65;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var58.u_s_a == 10225) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    int var66 = var61[var59++] & 255;
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        var64[var62++] = var66;
                                    }
                                } else {
                                    var64[var62++] = var50;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var58.u_s_a == 22258) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        var64[var62++] = var61[var59++] & 255;
                                    }
                                } else {
                                    int var67 = var61[var59++] & 255;

                                    while (var50-- > 0) {
                                        var64[var62++] = var67;
                                    }
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && var58.u_s_a == 5632) {
                            while (var62 < var63) {
                                byte var68 = var61[var59++];
                                var64[var62++] = var68 >> 4 & 15;
                                var64[var62++] = var68 & 15;
                            }
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && var58.u_s_a == 1024) {
                            while (var62 < var63) {
                                byte var69 = var61[var59++];
                                var64[var62++] = var69 >> 6 & 3;
                                var64[var62++] = var69 >> 4 & 3;
                                var64[var62++] = var69 >> 2 & 3;
                                var64[var62++] = var69 & 3;
                            }
                        } else if (DeviceConfig.supportsPixelCodec1Bpp && var58.u_s_a == 512) {
                            while (var62 < var63) {
                                byte var70 = var61[var59++];
                                var64[var62++] = var70 >> 7 & 1;
                                var64[var62++] = var70 >> 6 & 1;
                                var64[var62++] = var70 >> 5 & 1;
                                var64[var62++] = var70 >> 4 & 1;
                                var64[var62++] = var70 >> 3 & 1;
                                var64[var62++] = var70 >> 2 & 1;
                                var64[var62++] = var70 >> 1 & 1;
                                var64[var62++] = var70 & 1;
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                .append(var58.u_s_a);
                        }

                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_291()] != null && var36.u_aaimage_a[var36.um_e_291()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_291()][var50], RacingGame.u_ai_w, 0, var54, 0, 0, var54, var55);
                        var40 = false;
                    }

                    int var71 = 0;
                    int var72;
                    byte var73;
                    if (var57b) {
                        var72 = var55 - 1;
                        var57 = -1;
                        var73 = -1;
                    } else {
                        var72 = 0;
                        var57 = (byte)var55;
                        var73 = 1;
                    }

                    for (; var72 != var57; var72 += var73) {
                        var55 = (var52 + var72) * var44 + var51;
                        if (!var56) {
                            for (int var74 = var54; var74-- > 0; var55++) {
                                if (var40) {
                                    if (RacingGame.u_ai_w[var71] != var37) {
                                        var41[var55] = RacingGame.u_ai_w[var71];
                                    }
                                } else if ((RacingGame.u_ai_w[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_w[var71];
                                }

                                var71++;
                            }
                        } else {
                            var71 += var54 - 1;

                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_w[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.u_ai_w[var71 - var75];
                                    }
                                } else if ((RacingGame.u_ai_w[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_w[var71 - var75];
                                }

                                var55++;
                            }

                            var71++;
                        }
                    }

                    var48++;
                }
            }

            if (var40) {
                if (var35.u_ab_a == null) {
                    var35.u_ab_a = new byte[var41.length];

                    for (int var76 = 0; var76 < var41.length; var76++) {
                        var35.u_ab_a[var76] = (byte)var41[var76];
                    }
                }

                if (var2 == null) {
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_181(var35, var0, var77, var34);
                    }
                } else {
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_181(var35, var0, var2[var78], var34);
                    }
                }
            }

            var35.u_as_a = new short[4];
            var35.u_as_a[0] = (short)var44;
            var35.u_as_a[1] = (short)var45;
            var35.u_as_a[2] = (short)var42;
            var35.u_as_a[3] = (short)var43;
            um_a_140(um_a_108(var0, var1, false, var34), var35);
        }
    }

    public static void um_b_230(int var0, int var1, int var2) {
        boolean var3 = u_z_b;
        boolean var4 = false;
        byte var5 = 6;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        UCls_t var7 = new UCls_t(var3);
        AnimatedSprite var8;
        int var9 = (var8 = RacingGame.menuSprites[var0]).um_a_65(var1);
        var7.u_i_a = var9;
        var7.u_as_b = new short[var9 * 5];

        for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var8.um_d_281(var1, var10);
            um_a_111(var0, var11, null, var5, false, var3);
            var7.u_as_b[var10 * 5] = (short)var8.um_a_75(var1, var10);
            var7.u_as_b[var10 * 5 + 1] = (short)var8.um_d_277(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 2] = (short)var8.um_e_293(var8.u_as_d[var1] + var10);
            var7.u_as_b[var10 * 5 + 3] = var8.u_ab_f[var8.u_as_d[var1] + var10];
            var7.u_as_b[var10 * 5 + 4] = (short)var11;
        }

        um_a_140(um_a_108(var0, var1, true, false), var7);
    }

    public static void um_a_76(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        um_b_244(um_a_108(var0, var1, false, false));
    }

    public static void um_b_227(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        UCls_t var3;
        if ((var3 = um_a_137(um_a_108(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.u_i_a; var4++) {
                um_b_244(um_a_108(var0, var3.u_as_b[var4 * 5 + 4], false, false));
            }

            um_b_244(um_a_108(var0, var1, true, false));
        }
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        UCls_t var7;
        if ((var7 = um_a_137(um_a_108(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.u_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                UCls_t var11 = var7;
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
                GameEngine.drawRegion(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
            }
        }
    }

    public static boolean um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        UCls_t var10;
        if ((var10 = um_a_137(um_a_108(var0, var1, true, var8))) == null) {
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
        um_a_94(var0, var16, var2, var3, var4, var10.u_as_b[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void um_a_62() {
        u_i_b = 0;
        u_i_c = -1;
    }

    public static void um_a_119(int var0, boolean var1, int var2) {
        u_i_b = var0;
        u_i_c = var2;
        if (var2 != -1) {
            if (u_i_c < 0) {
                u_i_c = 0;
                return;
            }

            if (u_i_c > 255) {
                u_i_c = 255;
//#endif
            }
        }
    }
}

//#endif