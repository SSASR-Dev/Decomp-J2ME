import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_j {
    private int u_i_a_j;
    private int[] u_ai_a_j;
    private byte[] u_ab_a_j;
    private int[][] u_aai_a_j;
    private Image[][] u_aaimage_a_j;
    private short[] u_as_a_j;
    private short[] u_as_b_j;
    private int u_i_b_j;
    private boolean u_z_a_j;
    private static boolean u_z_b_j;
    private static Hashtable u_hashtable_a;
    private static int u_i_c_j;
    private static boolean u_z_c_j;
    private static int u_i_d_j;

    private UCls_j(boolean var0) {
        this.u_z_a_j = var0;
    }

    public static void um_a_182(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_141(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b_j = false;
        }
    }

    private static void um_a_142(Integer var0, UCls_j var1) {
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

    private static UCls_j um_a_139(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_j)u_hashtable_a.get(var0);
        }
    }

    private static UCls_j um_b_243(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
            return null;
        } else {
            return (UCls_j)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_111(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_141(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_135(UCls_j var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite sprite;
        if (((var3) != 0)) {
            sprite = RacingGame.u_aoh_b[var1];
        } else {
            sprite = RacingGame.u_aoh_a[var1];
        }

        if (var0.u_aai_a_j == null) {
            var0.u_aai_a_j = new int[sprite.paletteCount][];
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.u_aai_a_j.length && var0.u_aai_a_j[var2] == null) {
            if (var0.u_aai_a_j[var2] == null) {
                var0.u_aai_a_j[var2] = new int[sprite.palettes[var2].length];
                System.arraycopy(sprite.palettes[var2], 0, var0.u_aai_a_j[var2], 0, sprite.palettes[var2].length);
            }

            for (int var5 = 0; var5 < sprite.palettes[var2].length; var5++) {
                if ((sprite.palettes[var2][var5] & 0xFF000000) == 0) {
                    var3 = (var5);
                    break;
                }
            }
        }

        return var3;
    }

    public static void um_a_80(int var0, int var1) {
        um_a_115(var0, var1, null, -1, false, u_z_b_j);
    }

    public static void um_a_83(int var0, int var1, int var2) {
        um_a_115(var0, var1, null, 6, false, u_z_b_j);
    }

    public static void um_a_116(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        um_a_115(var0, var1, null, -1, true, false);
    }

    public static void um_a_114(int var0, int var1, int[] ints, int var3, boolean var4) {
        um_a_115(var0, var1, null, 6, true, u_z_b_j);
    }

    private static void um_a_115(int var0, int var1, int[] ints, int var3, boolean var4, boolean param5) { int var5 = param5 ? 1 : 0;
        if (((var5) != 0)) {
            if (var3 > 0) {
                boolean var6 = (var5 != 0);
                boolean var7 = var4;
                var5 = var3;
                int[] ints2 = ints;
                int var9 = var1;
                var1 = var0;
                AnimatedSprite sprite;
                if (var7) {
                    sprite = RacingGame.u_aoh_b[var1];
                } else {
                    sprite = RacingGame.u_aoh_a[var1];
                }

                int paletteCount = sprite.paletteCount;
                int var12 = sprite.um_e_291();
                if (ints2 != null) {
                    var12 = ints2[0];
                }

                UCls_j var13;
                if ((var13 = um_a_139(um_a_111(var1, var9, false, var7))) == null) {
                    (var13 = new UCls_j(var6)).u_as_a_j = new short[var5 << 2];
                    var13.u_aaimage_a_j = new Image[paletteCount][];
                }

                short[] shorts = var13.u_as_a_j;
                Image[][] images = var13.u_aaimage_a_j;
                if (var13.u_aaimage_a_j[var12] == null) {
                    int[] ints3 = new int[4];
                    int var17 = var9;
                    sprite.um_a_202(ints3, var9, 0, 0, 0);
                    int var18 = ints3[0];
                    int var19 = ints3[1];
                    int var20 = ints3[2] - var18;
                    int var21 = ints3[3] - var19;
                    if (var20 * var21 > RacingGame.u_ai_p.length) {
                        RacingGame.u_ai_p = null;
                        AnimatedSprite.u_ai_a_h = null;
                        System.gc();
                        AnimatedSprite.u_ai_a_h = RacingGame.u_ai_p = new int[var20 * var21];
                    }

                    Graphics g;
                    Image image;
                    int var24 = (g = (image = Image.createImage(var20, var21)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    g.setColor(16711935);
                    g.fillRect(0, 0, var20, var21);
                    if (ints2 != null) {
                        sprite.um_a_74(ints2[0]);
                    }

                    int var25 = -var18;
                    int var26 = -var19;
                    int var27 = var25;
                    g = g;
                    sprite.um_a_165(g, var17, var27, var26, 0, 0, 0);
                    RacingGame.getImageRgb(image, RacingGame.u_ai_p, 0, var20, 0, 0, var20, var21);
                    System.gc();
                    int[] ints4 = new int[var20 * var21];
                    images[var12] = new Image[var5];

                    for (int var29 = 0; var29 < var5; var29++) {
                        int var30;
                        int var31 = ((var30 = var29 + 1) << 12) / var5;
                        int var32 = GameEngine.fixedToInt(var20 * var31);
                        int var33 = GameEngine.fixedToInt(var21 * var31);
                        if (var32 < 1) {
                            var32 = 1;
                        }

                        if (var33 < 1) {
                            var33 = 1;
                        }

                        shorts[var29 << 2] = (short)var32;
                        shorts[(var29 << 2) + 1] = (short)var33;
                        shorts[(var29 << 2) + 2] = (short)GameEngine.fixedToInt(ints3[0] * var31);
                        shorts[(var29 << 2) + 3] = (short)GameEngine.fixedToInt(ints3[1] * var31);

                        for (int var34 = 0; var34 < var33; var34++) {
                            for (int var35 = 0; var35 < var32; var35++) {
                                int var36;
                                var18 = ((var36 = var35 - (var32 >> 1)) << 12) / var31 + (var20 >> 1);
                                int var37;
                                var19 = ((var37 = var34 - (var33 >> 1)) << 12) / var31 + (var21 >> 1);
                                if (var18 < 0) {
                                    var18 = 0;
                                }

                                if (var18 >= var20) {
                                    var18 = var20 - 1;
                                }

                                if (var19 < 0) {
                                    var19 = 0;
                                }

                                if (var19 >= var21) {
                                    var19 = var21 - 1;
                                }

                                int var38;
                                if (((var38 = RacingGame.u_ai_p[var18 + var19 * var20]) & 16777215) == var24) {
                                    var38 = 16711935;
                                }

                                ints4[var35 + var34 * var32] = var38;
                            }
                        }

                        images[var12][var29] = Image.createRGBImage(ints4, var32, var33, true);
                    }

                    System.gc();
                    um_a_142(um_a_111(var1, var9, false, var7), var13);
                }
            }
        } else {
            boolean var39 = (var5 != 0);
            boolean var40 = var4;
            int[] ints5 = ints;
            int var42 = var1;
            var1 = var0;
            UCls_j var43;
            if ((var43 = um_a_139(um_a_111(var0, var42, false, var40))) == null) {
                (var43 = new UCls_j(var39)).u_i_a_j = -1;
            }

            AnimatedSprite sprite2;
            if (var40) {
                sprite2 = RacingGame.u_aoh_b[var1];
            } else {
                sprite2 = RacingGame.u_aoh_a[var1];
            }

            int var45 = 0;
            if (sprite2.u_ab_g_h != null) {
                if (ints5 == null) {
                    for (int var46 = 0; var46 < sprite2.paletteCount; var46++) {
                        var45 = um_a_135(var43, var1, var46, var40);
                    }
                } else {
                    for (int var47 = 0; var47 < ints5.length; var47++) {
                        var45 = um_a_135(var43, var1, ints5[var47], var40);
                    }
                }
            }

            int var48 = 0;
            int[] ints6 = new int[4];
            sprite2.um_a_202(ints6, var42, 0, 0, 0);
            int var50 = ints6[0];
            int var51 = ints6[1];
            int var52 = ints6[2] - ints6[0];
            int var53 = ints6[3] - ints6[1];
            System.gc();
            ints6 = new int[var52 * var53];

            for (int var54 = 0; var54 < ints6.length; var54++) {
                ints6[var54] = var45;
            }

            byte var55 = sprite2.u_ab_c_h[var42];
            int var56 = sprite2.u_as_a_h[var42];

            for (int var57 = 0; var57 < var55; var57++) {
                int var58 = sprite2.u_ab_d_h[var56] & 255;
                if (sprite2.u_ab_h_h[var58] == 0) {
                    int var59 = sprite2.u_as_b_h[var56] - var50;
                    int var60 = sprite2.u_as_c_h[var56] - var51;
                    byte var61 = sprite2.u_ab_e_h[var56];
                    byte var62 = sprite2.u_ab_a_h[var58];
                    byte var63 = sprite2.u_ab_b_h[var58];
                    boolean var64 = (var61 & 1) != 0;
                    boolean var65 = (var61 & 2) != 0;
                    if (sprite2.u_ab_g_h != null) {
                        var48 = var58;
                        AnimatedSprite sprite3 = sprite2;
                        int var67 = var48;
                        int var68 = sprite2.u_ai_b_h[var67];
                        var58 = sprite3.um_b_221(var48);
                        int var69 = sprite3.um_c_254(var48);
                        byte[] bytes = sprite3.u_ab_g_h;
                        int var71 = 0;
                        if ((var67 = var58 * var69) > RacingGame.u_ai_p.length) {
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                                .append(var58)
                                .append(" x ")
                                .append(var69)
                                .append(" = ")
                                .append(var67)
                                .append(" > ")
                                .append(RacingGame.u_ai_p.length)
                                .append(") !!!");
                        }

                        int[] ints7 = RacingGame.u_ai_p;
                        if (sprite3.u_s_a == 25840) {
                            while (var71 < var67) {
                                int var73;
                                var48 = (var73 = bytes[var68++] & 255) & sprite3.u_i_d_h;
                                var73 >>= sprite3.u_i_e_h;

                                while (var73-- >= 0) {
                                    ints7[var71++] = var48;
                                }
                            }
                        } else if (sprite3.u_s_a == 10225) {
                            while (var71 < var67) {
                                int var74;
                                if ((var74 = bytes[var68++] & 255) > 127) {
                                    var48 = bytes[var68++] & 255;
                                    var74 -= 128;

                                    while (var74-- > 0) {
                                        ints7[var71++] = var48;
                                    }
                                } else {
                                    ints7[var71++] = var74;
                                }
                            }
                        } else if (sprite3.u_s_a != 22258) {
                            if (sprite3.u_s_a == 5632) {
                                while (var71 < var67) {
                                    byte var75 = bytes[var68++];
                                    ints7[var71++] = var75 >> 4 & 15;
                                    ints7[var71++] = var75 & 15;
                                }
                            } else if (sprite3.u_s_a == 1024) {
                                while (var71 < var67) {
                                    byte var76 = bytes[var68++];
                                    ints7[var71++] = var76 >> 6 & 3;
                                    ints7[var71++] = var76 >> 4 & 3;
                                    ints7[var71++] = var76 >> 2 & 3;
                                    ints7[var71++] = var76 & 3;
                                }
                            } else if (sprite3.u_s_a == 512) {
                                while (var71 < var67) {
                                    byte var77 = bytes[var68++];
                                    ints7[var71++] = var77 >> 7 & 1;
                                    ints7[var71++] = var77 >> 6 & 1;
                                    ints7[var71++] = var77 >> 5 & 1;
                                    ints7[var71++] = var77 >> 4 & 1;
                                    ints7[var71++] = var77 >> 3 & 1;
                                    ints7[var71++] = var77 >> 2 & 1;
                                    ints7[var71++] = var77 >> 1 & 1;
                                    ints7[var71++] = var77 & 1;
                                }
                            } else {
                                new StringBuffer()
                                    .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                    .append(sprite3.u_s_a);
                            }
                        } else {
                            while (var71 < var67) {
                                int var78;
                                if ((var78 = bytes[var68++] & 255) > 127) {
                                    var78 -= 128;

                                    while (var78-- > 0) {
                                        ints7[var71++] = bytes[var68++] & 255;
                                    }
                                } else {
                                    var48 = bytes[var68++] & 255;

                                    while (var78-- > 0) {
                                        ints7[var71++] = var48;
                                    }
                                }
                            }
                        }

                        var48 = 1;
                    } else if (sprite2.u_aaimage_a != null && sprite2.u_aaimage_a[sprite2.um_e_291()] != null && sprite2.u_aaimage_a[sprite2.um_e_291()][var58] != null) {
                        RacingGame.getImageRgb(sprite2.u_aaimage_a[sprite2.um_e_291()][var58], RacingGame.u_ai_p, 0, var62, 0, 0, var62, var63);
                        var48 = 0;
                        var43.u_i_a_j = sprite2.um_e_291();
                    }

                    int var79 = 0;
                    int var80;
                    byte var81;
                    if (var65) {
                        var80 = var63 - 1;
                        var81 = -1;
                        var63 = -1;
                    } else {
                        var80 = 0;
                        var81 = var63;
                        var63 = 1;
                    }

                    for (; var80 != var81; var80 += var63) {
                        int var82 = (var60 + var80) * var52 + var59;
                        if (!var64) {
                            for (int var83 = var62; var83-- > 0; var82++) {
                                if (((var48) != 0)) {
                                    if (RacingGame.u_ai_p[var79] != var45) {
                                        ints6[var82] = RacingGame.u_ai_p[var79];
                                    }
                                } else if ((RacingGame.u_ai_p[var79] & 0xFF000000) != 0) {
                                    ints6[var82] = RacingGame.u_ai_p[var79];
                                }

                                var79++;
                            }
                        } else {
                            var79 += var62 - 1;

                            for (int var84 = 0; var84 < var62; var84++) {
                                if (((var48) != 0)) {
                                    if (RacingGame.u_ai_p[var79 - var84] != var45) {
                                        ints6[var82] = RacingGame.u_ai_p[var79 - var84];
                                    }
                                } else if ((RacingGame.u_ai_p[var79 - var84] & 0xFF000000) != 0) {
                                    ints6[var82] = RacingGame.u_ai_p[var79 - var84];
                                }

                                var82++;
                            }

                            var79++;
                        }
                    }

                    var56++;
                }
            }

            if (((var48) != 0)) {
                if (var43.u_ab_a_j == null) {
                    var43.u_ab_a_j = new byte[ints6.length];

                    for (int var85 = 0; var85 < ints6.length; var85++) {
                        var43.u_ab_a_j[var85] = (byte)ints6[var85];
                    }
                }

                if (ints5 == null) {
                    for (int var86 = 0; var86 < sprite2.paletteCount; var86++) {
                        um_a_135(var43, var1, var86, var40);
                    }
                } else {
                    for (int var87 = 0; var87 < ints5.length; var87++) {
                        um_a_135(var43, var1, ints5[var87], var40);
                    }
                }
            } else {
                var43.u_ai_a_j = ints6;
            }

            var43.u_as_a_j = new short[4];
            var43.u_as_a_j[0] = (short)var52;
            var43.u_as_a_j[1] = (short)var53;
            var43.u_as_a_j[2] = (short)var50;
            var43.u_as_a_j[3] = (short)var51;
            um_a_142(um_a_111(var1, var42, false, var40), var43);
            if (var4) {
                AnimatedSprite sprite4;
                (sprite4 = RacingGame.u_aoh_b[var0]).um_a_182(true);
            }
        }
    }

    public static void um_b_227(int var0, int var1) {
        um_b_239(52, 0, null, -1, false, u_z_b_j);
    }

    public static void um_b_230(int var0, int var1, int var2) {
        um_b_239(var0, var1, null, var2, false, u_z_b_j);
    }

    public static void um_b_238(int var0, int var1, int[] ints, int var3, boolean var4) {
        um_b_239(var0, 0, null, 6, true, u_z_b_j);
    }

    private static void um_b_239(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        UCls_j var6 = new UCls_j(var5);
        AnimatedSprite sprite;
        if (var4) {
            sprite = RacingGame.u_aoh_b[var0];
        } else {
            sprite = RacingGame.u_aoh_a[var0];
        }

        int var8 = sprite.um_a_69(var1);
        var6.u_i_b_j = var8;
        var6.u_as_b_j = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = sprite.um_d_280(var1, var9);
            um_a_115(var0, var10, ints, var3, var4, var5);
            var6.u_as_b_j[var9 * 5] = (short)sprite.um_a_79(var1, var9);
            var6.u_as_b_j[var9 * 5 + 1] = (short)sprite.um_d_275(sprite.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 2] = (short)sprite.um_e_293(sprite.u_as_d_h[var1] + var9);
            var6.u_as_b_j[var9 * 5 + 3] = sprite.u_ab_f[sprite.u_as_d_h[var1] + var9];
            var6.u_as_b_j[var9 * 5 + 4] = (short)var10;
        }

        um_a_142(um_a_111(var0, var1, true, var4), var6);
    }

    public static void um_c_260(int var0, int var1) {
        um_a_108(var0, var1, false);
    }

    public static void um_a_108(int var0, int var1, boolean var2) {
        um_b_243(um_a_111(var0, var1, false, var2));
    }

    public static void um_d_281(int var0, int var1) {
        um_b_237(var0, var1, false);
    }

    public static void um_b_237(int var0, int var1, boolean var2) {
        UCls_j var3;
        if ((var3 = um_a_139(um_a_111(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b_j; var4++) {
                um_b_243(um_a_111(var0, var3.u_as_b_j[var4 * 5 + 4], false, var2));
            }

            um_b_243(um_a_111(var0, var1, true, var2));
        }
    }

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

            int[] ints = null;
            byte[] bytes = null;
            int[] ints2 = null;
            int[] ints3 = null;
            if (var14.u_ab_a_j != null && (var14.u_ai_a_j == null || var7 != var14.u_i_a_j)) {
                if (var7 > var14.u_aai_a_j.length - 1) {
                    var7 = 0;
                }

                ints = var14.u_aai_a_j[var7];
                if (((var8) != 0)) {
                    if (var7 + 1 <= var14.u_aai_a_j.length - 1) {
                        if (var15 != -1) {
                            ints2 = new int[var14.u_aai_a_j[var7 + 1].length];

                            for (int var20 = 0; var20 < ints2.length; var20++) {
                                ints2[var20] = (var14.u_aai_a_j[var7 + 1][var20] & 0xFF) * var15 >> 8;
                            }
                        } else {
                            ints2 = var14.u_aai_a_j[var7 + 1];
                        }
                    } else {
                        var8 = 0;
                    }
                }

                bytes = var14.u_ab_a_j;
            } else {
                ints3 = var14.u_ai_a_j;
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
                    int[] ints4 = RacingGame.u_ai_p;
                    int var41 = 0;
                    if (bytes != null) {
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
                                        var4 = (ints2[bytes[var1 + var43] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                        ints4[var38] = var4 + (ints[bytes[var1 + var43] & 0xFF] & 16777215);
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
                                        ints4[var38] = ints[bytes[var1 + var46] & 0xFF];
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
                                    ints4[var38] = ints3[var1 + var50];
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
                            for (int var53 = 0; var53 < ints4.length; var53++) {
                                ints4[var53] &= var10 << 24 | 16777215;
                            }
                        } else {
                            for (int var54 = 0; var54 < ints4.length; var54++) {
                                if (ints4[var54] != 16711935) {
                                    ints4[var54] = -16777216;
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
                    int[] ints5 = ints4;
                    Graphics graphics = GameEngine.graphics;
                    GameEngine.um_a_171(GameEngine.graphics, ints5, 0, var61, var60, var59, var58, var57, true, true, 0);
                }
            }
        }
    }

    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_j var11;
        if ((var11 = um_a_139(um_a_111(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var12 = false;
        int var13 = 0;

        for (int var14 = 0; var14 < var11.u_i_b_j; var14++) {
            var13 += var11.u_as_b_j[var14 * 5];
        }

        int var15 = 0;
        var6 = var6 * var13 / var7;

        for (int var16 = 0; var16 < var11.u_i_b_j; var16++) {
            if ((var6 -= var11.u_as_b_j[var16 * 5]) < 0) {
                var15 = var16;
                break;
            }
        }

        if (var15 > var13 - 1) {
            var15 = var13 - 1;
            var12 = true;
        }

        if (var9) {
            u_i_d_j = 255 - var15 * 255 / 12;
        }

        var7 = GameEngine.fixedToInt(var11.u_as_b_j[var15 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var11.u_as_b_j[var15 * 5 + 2] * var2);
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
                                int[] ints = null;
                                byte[] bytes = null;
                                int[] ints2 = null;
                                if (var10.u_ab_a_j != null) {
                                    if (var1 > var10.u_aai_a_j.length - 1) {
                                        var1 = 0;
                                    }

                                    ints = var10.u_aai_a_j[var1];
                                    bytes = var10.u_ab_a_j;
                                } else {
                                    ints2 = var10.u_ai_a_j;
                                }

                                var1 = GameEngine.fixedToInt(var14);
                                var15 = GameEngine.fixedToInt(var18);
                                int[] ints3 = RacingGame.u_ai_p;
                                if (ints != null) {
                                    for (int var32 = var2; var32 < var3; var32++) {
                                        if (var15 >= var26 && var1 < var27) {
                                            int var33 = var32 - var2;

                                            for (int var34 = var1 - var26 - 1; var34 >= 0; var34--) {
                                                ints3[var33] = 0;
                                                var33 += var13;
                                            }

                                            var33 = (var4 - 1) * var13 + var32 - var2;

                                            for (int var35 = var27 - var15 - 1; var35 >= 0; var35--) {
                                                ints3[var33] = 0;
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

                                                int var38 = ints[bytes[var20] & 0xFF];

                                                while (var1 < var15) {
                                                    var22 = var33 >> 12;
                                                    if (var37 != var22) {
                                                        var20 += (var22 - var37) * var9;
                                                        var38 = ints[bytes[var20] & 0xFF];
                                                        var37 = var22;
                                                    }

                                                    ints3[var36] = var38;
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
                                                ints3[var40] = 0;
                                                var40 += var13;
                                            }

                                            var40 = (var4 - 1) * var13 + var39 - var2;

                                            for (int var42 = var27 - var15 - 1; var42 >= 0; var42--) {
                                                ints3[var40] = 0;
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

                                                int var45 = ints2[var20];

                                                while (var1 < var15) {
                                                    var22 = var40 >> 12;
                                                    if (var44 != var22) {
                                                        var20 += (var22 - var44) * var9;
                                                        var45 = ints2[var20];
                                                        var44 = var22;
                                                    }

                                                    ints3[var43] = var45;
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
                                int[] ints4 = ints3;
                                Graphics graphics = GameEngine.graphics;
                                GameEngine.um_a_171(GameEngine.graphics, ints4, 0, var2, var3, var4, var5, var6, true, true, 0);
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
    }

    public static void um_a_66() {
        u_i_c_j = 0;
        u_z_c_j = false;
        u_i_d_j = -1;
    }

    public static void um_a_74(int var0) {
        u_i_c_j = var0;
    }

    public static void um_a_123(int var0, boolean var1, int var2) {
        u_i_c_j = var0;
        u_z_c_j = var1;
        u_i_d_j = var2;
        if (var2 != -1) {
            if (u_i_d_j < 0) {
                u_i_d_j = 0;
                return;
            }

            if (u_i_d_j > 255) {
                u_i_d_j = 255;
            }
        }
    }
}
