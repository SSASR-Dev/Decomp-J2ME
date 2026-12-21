import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class UCls_c {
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

    private UCls_c(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_190(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_140(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = false;
        }
    }

    public static void um_a_64() {
        if (u_hashtable_a == null) {
            um_a_140(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_141(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_140(null, 0);
        } else if (var1 == null) {
            um_a_140(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_140(var0, 2);
            }
        }
    }

    private static UCls_c um_a_138(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_140(null, 0);
            return null;
        } else {
            return (UCls_c)u_hashtable_a.get(var0);
        }
    }

    private static UCls_c um_b_267(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_140(null, 0);
            return null;
        } else {
            return (UCls_c)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_112(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_140(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_134(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite sprite;
        if (((var3) != 0)) {
            sprite = RacingGame.k_aok_c[var1];
        } else {
            sprite = RacingGame.menuSprites[var1];
        }

        if (var0.u_aai_a == null) {
            var0.u_aai_a = new int[sprite.paletteCount][];
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.u_aai_a.length && var0.u_aai_a[var2] == null) {
            if (var0.u_aai_a[var2] == null) {
                var0.u_aai_a[var2] = new int[sprite.palettes[var2].length];
                System.arraycopy(sprite.palettes[var2], 0, var0.u_aai_a[var2], 0, sprite.palettes[var2].length);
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

    private static void um_b_263(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        UCls_c var5;
        if ((var5 = um_a_138(um_a_112(var0, var1, false, var3))) == null) {
            (var5 = new UCls_c(var4)).u_i_a = -1;
        }

        AnimatedSprite sprite;
        if (var3) {
            sprite = RacingGame.k_aok_c[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (sprite.u_ab_g != null) {
            if (ints == null) {
                for (int var8 = 0; var8 < sprite.paletteCount; var8++) {
                    var7 = um_a_134(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < ints.length; var9++) {
                    var7 = um_a_134(var5, var0, ints[var9], var3);
                }
            }
        }

        int var10 = 0;
        int[] ints2 = new int[4];
        sprite.um_a_214(ints2, var1, 0, 0, 0);
        int var12 = ints2[0];
        int var13 = ints2[1];
        int var14 = ints2[2] - ints2[0];
        int var15 = ints2[3] - ints2[1];
        ints2 = new int[var14 * var15];

        for (int var16 = 0; var16 < ints2.length; var16++) {
            ints2[var16] = var7;
        }

        byte var17 = sprite.u_ab_c[var1];
        int var18 = sprite.u_as_a[var1];

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = sprite.u_ab_d[var18] & 255;
            if (!DeviceConfig.hasShapeModules || sprite.u_ab_h[var20] == 0) {
                int var21 = sprite.u_as_b[var18] - var12;
                int var22 = sprite.u_as_c[var18] - var13;
                int var23 = sprite.u_ab_e[var18];
                byte var24 = sprite.u_ab_a[var20];
                byte var25 = sprite.u_ab_b[var20];
                boolean var26 = (var23 & 1) != 0;
                int var27 = (var23 & 2);
                if (sprite.u_ab_g != null) {
                    var23 = var20;
                    AnimatedSprite sprite2 = sprite;
                    int var29 = var23;
                    var10 = sprite.u_ai_b[var29];
                    var29 = sprite2.um_b_244(var23);
                    var23 = sprite2.um_c_282(var23);
                    byte[] bytes = sprite2.u_ab_g;
                    int var31 = 0;
                    int var32;
                    if ((var32 = var29 * var23) > RacingGame.k_ai_aU.length) {
                        new StringBuffer()
                            .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                            .append(var29)
                            .append(" x ")
                            .append(var23)
                            .append(" = ")
                            .append(var32)
                            .append(" > ")
                            .append(RacingGame.k_ai_aU.length)
                            .append(") !!!");
                    }

                    int[] ints3 = RacingGame.k_ai_aU;
                    if (DeviceConfig.supportsPixelCodecIndexRun && sprite2.u_s_a == 25840) {
                        while (var31 < var32) {
                            int var34 = (var29 = bytes[var10++] & 255) & sprite2.u_i_e;
                            var29 >>= sprite2.u_i_f;

                            while (var29-- >= 0) {
                                ints3[var31++] = var34;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && sprite2.u_s_a == 10225) {
                        while (var31 < var32) {
                            if ((var29 = bytes[var10++] & 255) > 127) {
                                int var35 = bytes[var10++] & 255;
                                var29 -= 128;

                                while (var29-- > 0) {
                                    ints3[var31++] = var35;
                                }
                            } else {
                                ints3[var31++] = var29;
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && sprite2.u_s_a == 22258) {
                        while (var31 < var32) {
                            if ((var29 = bytes[var10++] & 255) > 127) {
                                var29 -= 128;

                                while (var29-- > 0) {
                                    ints3[var31++] = bytes[var10++] & 255;
                                }
                            } else {
                                int var36 = bytes[var10++] & 255;

                                while (var29-- > 0) {
                                    ints3[var31++] = var36;
                                }
                            }
                        }
                    } else if (DeviceConfig.supportsPixelCodec4Bpp && sprite2.u_s_a == 5632) {
                        while (var31 < var32) {
                            byte var37 = bytes[var10++];
                            ints3[var31++] = var37 >> 4 & 15;
                            ints3[var31++] = var37 & 15;
                        }
                    } else if (DeviceConfig.supportsPixelCodec2Bpp && sprite2.u_s_a == 1024) {
                        while (var31 < var32) {
                            byte var38 = bytes[var10++];
                            ints3[var31++] = var38 >> 6 & 3;
                            ints3[var31++] = var38 >> 4 & 3;
                            ints3[var31++] = var38 >> 2 & 3;
                            ints3[var31++] = var38 & 3;
                        }
                    } else if (DeviceConfig.supportsPixelCodec1Bpp && sprite2.u_s_a == 512) {
                        while (var31 < var32) {
                            byte var39 = bytes[var10++];
                            ints3[var31++] = var39 >> 7 & 1;
                            ints3[var31++] = var39 >> 6 & 1;
                            ints3[var31++] = var39 >> 5 & 1;
                            ints3[var31++] = var39 >> 4 & 1;
                            ints3[var31++] = var39 >> 3 & 1;
                            ints3[var31++] = var39 >> 2 & 1;
                            ints3[var31++] = var39 >> 1 & 1;
                            ints3[var31++] = var39 & 1;
                        }
                    } else {
                        new StringBuffer().append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ").append(sprite2.u_s_a);
                    }

                    var10 = 1;
                } else if (sprite.u_aaimage_a != null && sprite.u_aaimage_a[sprite.um_e_316()] != null && sprite.u_aaimage_a[sprite.um_e_316()][var20] != null) {
                    RacingGame.getImageRgb(sprite.u_aaimage_a[sprite.um_e_316()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
                    var10 = 0;
                    var5.u_i_a = sprite.um_e_316();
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
                                if (RacingGame.k_ai_aU[var23] != var7) {
                                    ints2[var20] = RacingGame.k_ai_aU[var23];
                                }
                            } else if ((RacingGame.k_ai_aU[var23] & 0xFF000000) != 0) {
                                ints2[var20] = RacingGame.k_ai_aU[var23];
                            }

                            var23++;
                        }
                    } else {
                        var23 += var24 - 1;

                        for (int var42 = 0; var42 < var24; var42++) {
                            if (((var10) != 0)) {
                                if (RacingGame.k_ai_aU[var23 - var42] != var7) {
                                    ints2[var20] = RacingGame.k_ai_aU[var23 - var42];
                                }
                            } else if ((RacingGame.k_ai_aU[var23 - var42] & 0xFF000000) != 0) {
                                ints2[var20] = RacingGame.k_ai_aU[var23 - var42];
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
                var5.u_ab_a = new byte[ints2.length];

                for (int var43 = 0; var43 < ints2.length; var43++) {
                    var5.u_ab_a[var43] = (byte)ints2[var43];
                }
            }

            if (ints == null) {
                for (int var44 = 0; var44 < sprite.paletteCount; var44++) {
                    um_a_134(var5, var0, var44, var3);
                }
            } else {
                for (int var45 = 0; var45 < ints.length; var45++) {
                    um_a_134(var5, var0, ints[var45], var3);
                }
            }
        } else {
            var5.u_ai_a = ints2;
        }

        var5.u_as_a = new short[4];
        var5.u_as_a[0] = (short)var14;
        var5.u_as_a[1] = (short)var15;
        var5.u_as_a[2] = (short)var12;
        var5.u_as_a[3] = (short)var13;
        um_a_141(um_a_112(var0, var1, false, var3), var5);
    }

    public static void um_a_78(int var0, int var1) {
        um_b_262(var0, var1, null, 6, false, u_z_b);
    }

    public static void um_a_81(int var0, int var1, int var2) {
        um_b_262(var0, var1, null, 4, false, u_z_b);
    }

    public static void um_a_103(int var0, int var1, int var2, boolean var3) {
        um_b_262(var0, var1, null, 4, false, true);
    }

    public static void um_a_116(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        um_b_262(var0, var1, null, 6, true, var4);
    }

    private static void um_b_262(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        UCls_c var6;
        if ((var6 = um_a_138(um_a_112(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_263(var0, var1, ints, var4, var5);
            if (var4) {
                RacingGame.k_aok_c[var0].um_b_242();
            }
        } else if (!var5) {
            um_b_263(var0, var1, ints, var4, var5);
            if (var4) {
                RacingGame.k_aok_c[var0].um_b_242();
            }
        } else if (var3 > 0) {
            var5 = var5;
            var4 = var4;
            var3 = var3;
            ints = ints;
            var1 = var1;
            var0 = var0;
            AnimatedSprite sprite;
            if (var4) {
                sprite = RacingGame.k_aok_c[var0];
            } else {
                sprite = RacingGame.menuSprites[var0];
            }

            int paletteCount = sprite.paletteCount;
            int var9 = sprite.um_e_316();
            if (ints != null) {
                var9 = ints[0];
            }

            UCls_c var10;
            if ((var10 = um_a_138(um_a_112(var0, var1, false, var4))) == null) {
                (var10 = new UCls_c(var5)).u_as_a = new short[var3 << 2];
                var10.u_aaimage_a = new Image[paletteCount][];
            }

            short[] shorts = var10.u_as_a;
            Image[][] images = var10.u_aaimage_a;
            if (var10.u_aaimage_a[var9] == null) {
                int[] ints2 = new int[4];
                int var14 = var1;
                sprite.um_a_214(ints2, var1, 0, 0, 0);
                int var15 = ints2[0];
                int var16 = ints2[1];
                int var17 = ints2[2] - var15;
                int var18 = ints2[3] - var16;
                if (var17 * var18 > RacingGame.k_ai_aU.length) {
                    RacingGame.k_ai_aU = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    AnimatedSprite.sharedDecodeBuffer = RacingGame.k_ai_aU = new int[var17 * var18];
                }

                Image image;
                Graphics g;
                int var21 = (g = (image = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                g.setColor(16711935);
                g.fillRect(0, 0, var17, var18);
                if (ints != null) {
                    sprite.um_a_72(ints[0]);
                }

                int var22 = -var15;
                var15 = -var16;
                int var23 = var22;
                Graphics g2 = g;
                sprite.um_a_166(g2, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(image, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
                int[] ints3 = new int[var17 * var18];
                images[var9] = new Image[var3];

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

                    shorts[var26 << 2] = (short)var29;
                    shorts[(var26 << 2) + 1] = (short)var30;
                    shorts[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(ints2[0] * var28);
                    shorts[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(ints2[1] * var28);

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

                            if (((var15 = RacingGame.k_ai_aU[var15 + var16 * var17]) & 16777215) == var21) {
                                var15 = 16711935;
                            }

                            ints3[var32 + var31 * var29] = var15;
                        }
                    }

                    images[var9][var26] = Image.createRGBImage(ints3, var29, var30, true);
                }

                um_a_141(um_a_112(var0, var1, false, var4), var10);
            }
        }
    }

    public static void um_b_253(int var0, int var1, int var2) {
        um_a_115(var0, var1, null, var2, false, u_z_b);
    }

    public static void um_a_115(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        UCls_c var6 = new UCls_c(var5);
        AnimatedSprite sprite;
        if (var4) {
            sprite = RacingGame.k_aok_c[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int var8 = sprite.um_a_67(var1);
        var6.u_i_b = var8;
        var6.u_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = sprite.um_d_307(var1, var9);
            um_b_262(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)sprite.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)sprite.um_d_303(sprite.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)sprite.um_e_319(sprite.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = sprite.u_ab_f[sprite.u_as_d[var1] + var9];
            var6.u_as_b[var9 * 5 + 4] = (short)var10;
        }

        um_a_141(um_a_112(var0, var1, true, var4), var6);
    }

    public static void um_b_250(int var0, int var1) {
        um_a_109(var0, var1, false);
    }

    public static void um_a_109(int var0, int var1, boolean var2) {
        um_b_267(um_a_112(var0, var1, false, var2));
    }

    public static void um_c_288(int var0, int var1) {
        um_b_261(var0, var1, false);
    }

    public static void um_b_261(int var0, int var1, boolean var2) {
        UCls_c var3;
        if ((var3 = um_a_138(um_a_112(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b; var4++) {
                um_b_267(um_a_112(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
            }

            um_b_267(um_a_112(var0, var1, true, var2));
        }
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_99(var0, var1, var2, var3, var4, var5, false, 0, false);
    }

    public static void um_a_99(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
        UCls_c var9;
        if ((var9 = um_a_138(um_a_112(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 280) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] images;
                        var6 = (images = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] shorts = var13.u_as_a;
                        var2 = var12 + shorts[var8 + 2];
                        var3 = var11 + shorts[var8 + 3];
                        Image image;
                        GameEngine.drawRegion(image = images[var7], 0, 0, image.getWidth(), image.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
                        return;
                    }

                    int var17 = var5;
                    int var18 = var4;
                    int var19 = var3;
                    var0 = var2;
                    UCls_c var20 = var9;
                    var5 = var9.u_aaimage_a[u_i_c].length;
                    var6 = (1 << DeviceConfig.fixedPointShift) / var5;
                    var8 = (var7 = var0 / var6) * var6;
                    if (var7 > 0 && var7 <= var5) {
                        int var21 = var5 - 1;
                        int var22 = var7 - 1;
                        int var23 = var20.u_as_a[(var22 << 2) + 1] & '\uffff';
                        int var24 = var20.u_as_a[((var22 + 1 <= var21 ? var22 + 1 : var22) << 2) + 1] & '\uffff';
                        var7 = var20.u_as_a[var21 << 2] & '\uffff';
                        int var25 = var20.u_as_a[(var21 << 2) + 1] & '\uffff';
                        int var26 = var20.u_as_a[(var21 << 2) + 2];
                        short var27 = var20.u_as_a[(var21 << 2) + 3];
                        int var28 = GameEngine.fixedToInt(var26 * var8);
                        int var29 = GameEngine.fixedToInt(var27 * var8);
                        int var30 = GameEngine.fixedToInt((var7 + var26) * var8);
                        int var31 = GameEngine.fixedToInt((var25 + var27) * var8);
                        var25 = var30 - var28;
                        var26 = var31 - var29;
                        if (var25 != 0 && var26 != 0) {
                            if ((var17 & 1) == 0) {
                                var2 = var19 + var28;
                            } else {
                                var2 = var19 - var30;
                            }

                            if ((var17 & 2) == 0) {
                                var3 = var18 + var29;
                            } else {
                                var3 = var18 - var31;
                            }

                            int var32 = (var24 - var23) * (var0 - var8) / var6;
                            var3 += var32;
                            Image image2;
                            GameEngine.drawRegion(
                                image2 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                image2.getWidth(),
                                image2.getHeight(),
                                AnimatedSprite.u_ai_c[var17],
                                var2,
                                var3,
                                20
                            );
                        }

                        return;
                    }
                } else {
                    boolean var34 = (var8 != 0);
                    int var35 = var7;
                    int var36 = var5;
                    int var37 = var4;
                    int var38 = var3;
                    var0 = var2;
                    UCls_c var39 = var9;
                    var7 = u_i_c;
                    int var40;
                    if (var34) {
                        var40 = 0;
                    } else {
                        var40 = ((u_z_c) ? 1 : 0);
                    }

                    int var41 = u_i_d;
                    if (var35 == 0) {
                        var35 = u_i_d;
                    }

                    int[] ints = null;
                    byte[] bytes = null;
                    int[] ints2 = null;
                    int[] ints3 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        ints = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    ints2 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < ints2.length; var46++) {
                                        ints2[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    ints2 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        bytes = var39.u_ab_a;
                    } else {
                        ints3 = var39.u_ai_a;
                    }

                    int var47 = var39.u_as_a[0] & '\uffff';
                    var7 = var39.u_as_a[1] & '\uffff';
                    int var48 = var39.u_as_a[2];
                    int var49 = var39.u_as_a[3];
                    int var50 = 0;
                    int var51 = 0;
                    int var52 = 0;
                    int var53 = 0;
                    int var54 = GameEngine.fixedToInt(var48 * var0);
                    int var55 = GameEngine.fixedToInt(var49 * var0);
                    int var56 = GameEngine.fixedToInt((var47 + var48) * var0);
                    var48 = GameEngine.fixedToInt((var7 + var49) * var0);
                    var41 = var56 - var54;
                    var1 = var48 - var55;
                    if (var41 != 0 && var1 != 0) {
                        byte var57;
                        int var58;
                        if ((var36 & 1) == 0) {
                            if (var38 + var56 > DeviceConfig.screenWidth) {
                                var52 = var38 + var56 - DeviceConfig.screenWidth;
                            }

                            if (var38 + var54 < 0) {
                                var50 = -(var38 + var54);
                                var38 += var50;
                            }

                            var49 = var50;
                            var58 = var41 - var52;
                            var57 = 1;
                            var2 = var38 + var54;
                        } else {
                            if (var38 - var54 > DeviceConfig.screenWidth) {
                                var50 = var38 - var54 - DeviceConfig.screenWidth;
                            }

                            if (var38 - var56 < 0) {
                                var52 = -(var38 - var56);
                                var38 += var52;
                            }

                            var49 = var41 - 1 - var52;
                            var58 = var50 - 1;
                            var57 = -1;
                            var2 = var38 - var56;
                        }

                        byte var59;
                        if ((var36 & 2) == 0) {
                            if (var37 + var48 > DeviceConfig.screenHeight) {
                                var53 = var37 + var48 - DeviceConfig.screenHeight;
                            }

                            if (var37 + var55 < 0) {
                                var51 = -(var37 + var55);
                                var37 += var51;
                            }

                            var4 = var51;
                            var56 = var1 - var53;
                            var59 = 1;
                            var3 = var37 + var55;
                        } else {
                            if (var37 - var55 > DeviceConfig.screenHeight) {
                                var51 = var37 - var55 - DeviceConfig.screenHeight;
                            }

                            if (var37 - var48 < 0) {
                                var53 = -(var37 - var48);
                                var37 += var53;
                            }

                            var4 = var1 - 1 - var53;
                            var56 = var51 - 1;
                            var59 = -1;
                            var3 = var37 - var48;
                        }

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.k_ai_aU.length) {
                            if (var41 - var50 - var52 <= 0 || var1 - var51 - var53 <= 0) {
                                return;
                            }

                            var48 = var49;
                            var4 = var4;
                            int var60;
                            int var61 = var60 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var0;
                            int var62;
                            if (var57 > 0) {
                                var62 = var48 * var60;
                            } else {
                                int var63;
                                var62 = ((var63 = var47 - 1) << DeviceConfig.fixedPointShift) - var52 * var60 + GameEngine.FIXED_ONE - 1;
                            }

                            int var64;
                            if (var59 > 0) {
                                var64 = var4 * var61;
                            } else {
                                int var65;
                                var64 = ((var65 = var7 - 1) << DeviceConfig.fixedPointShift) - var53 * var61 + GameEngine.FIXED_ONE - 1;
                            }

                            var0 = var60 * var57;
                            var61 *= var59;
                            int var66 = 0;
                            int var67 = var41 - var50 - var52;
                            int[] ints4 = RacingGame.k_ai_aU;
                            int var69 = 0;
                            if (bytes != null) {
                                int var70 = var4;
                                if (((var40) != 0)) {
                                    while (var70 != var56) {
                                        var55 = GameEngine.fixedToInt(var64);
                                        var4 = var62;
                                        var40 = var55 * var47;
                                        int var71 = var66;
                                        if (var55 >= 0 && var55 < var7) {
                                            for (int var72 = var48; var72 != var58; var72 += var57) {
                                                var49 = var4 >> DeviceConfig.fixedPointShift;
                                                int var73 = (ints2[bytes[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                ints4[var66] = var73 + (ints[bytes[var49 + var40] & 0xFF] & 16777215);
                                                var66++;
                                                var4 += var0;
                                            }
                                        } else if (var55 >= 0) {
                                            var69++;
                                        }

                                        var66 = var71 + var67;
                                        var64 += var61;
                                        var70 += var59;
                                    }
                                } else {
                                    while (var70 != var56) {
                                        var55 = GameEngine.fixedToInt(var64);
                                        var4 = var62;
                                        var40 = var55 * var47;
                                        int var74 = var66;
                                        if (var55 >= 0 && var55 < var7) {
                                            for (int var75 = var48; var75 != var58; var75 += var57) {
                                                var49 = var4 >> DeviceConfig.fixedPointShift;
                                                ints4[var66] = ints[bytes[var49 + var40] & 0xFF];
                                                var66++;
                                                var4 += var0;
                                            }
                                        } else if (var55 >= 0) {
                                            var69++;
                                        }

                                        var66 = var74 + var67;
                                        var64 += var61;
                                        var70 += var59;
                                    }
                                }
                            } else {
                                for (int var76 = var4; var76 != var56; var76 += var59) {
                                    var55 = GameEngine.fixedToInt(var64);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var77 = var66;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var78 = var48; var78 != var58; var78 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            ints4[var66] = ints3[var49 + var40];
                                            var66++;
                                            var4 += var0;
                                        }
                                    } else if (var55 >= 0) {
                                        var69++;
                                    }

                                    var66 = var77 + var67;
                                    var64 += var61;
                                }
                            }

                            int var79 = (var41 - var50 - var52) * (var1 - var51 - var53 - var69);
                            if (var34) {
                                if (var35 != -1) {
                                    for (int var80 = 0; var80 < var79; var80++) {
                                        ints4[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (ints4[var81] != 16711935) {
                                            ints4[var81] = -16777216;
                                        }
                                    }
                                }
                            }

                            int var82 = var41 - var50 - var52;
                            int var83 = var41 - var50 - var52;
                            int var84 = var1 - var51 - var53 - var69;
                            int var85 = var83;
                            int var86 = var3;
                            int var87 = var2;
                            int var88 = var82;
                            int[] ints5 = ints4;
                            Graphics graphics = GameEngine.graphics;
                            GameEngine.um_a_174(GameEngine.graphics, ints5, 0, var88, var87, var86, var85, var84, true, true, 0);
                        }
                    }
                }
            }
        }
    }

    public static boolean um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11;
        if ((var11 = um_a_138(um_a_112(var0, var1, true, var8))) == null) {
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
        um_a_99(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            var1 = DeviceConfig.screenWidth;
            var9 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < var1) {
                UCls_c var10;
                if ((var10 = um_a_138(um_a_112(var0, 0, false, true))) != null) {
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
                            if ((var5 = var4 * var15) < RacingGame.k_ai_aU.length) {
                                int[] ints = null;
                                byte[] bytes = null;
                                int[] ints2 = null;
                                if (var10.u_ab_a != null) {
                                    if (var11 > var10.u_aai_a.length - 1) {
                                        var11 = 0;
                                    }

                                    ints = var10.u_aai_a[var11];
                                    bytes = var10.u_ab_a;
                                } else {
                                    ints2 = var10.u_ai_a;
                                }

                                var9 = ((GameEngine.fixedToInt(var16)));
                                var11 = GameEngine.fixedToInt(var20);
                                int[] ints3 = RacingGame.k_ai_aU;
                                if (ints != null) {
                                    for (int var31 = var2; var31 < var3; var31++) {
                                        if (var11 >= var26 && var9 < var1) {
                                            int var32 = var31 - var2;

                                            for (int var33 = var9 - var26 - 1; var33 >= 0; var33--) {
                                                ints3[var32] = 0;
                                                var32 += var15;
                                            }

                                            var32 = (var4 - 1) * var15 + var31 - var2;

                                            for (int var34 = var1 - var11 - 1; var34 >= 0; var34--) {
                                                ints3[var32] = 0;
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

                                                int var36 = ints[bytes[var17] & 0xFF];

                                                while (var9 < var11) {
                                                    var24 = var32 >> DeviceConfig.fixedPointShift;
                                                    if (var35 != var24) {
                                                        var17 += (var24 - var35) * var13;
                                                        var36 = ints[bytes[var17] & 0xFF];
                                                        var35 = var24;
                                                    }

                                                    ints3[var22] = var36;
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
                                                ints3[var38] = 0;
                                                var38 += var15;
                                            }

                                            var38 = (var4 - 1) * var15 + var37 - var2;

                                            for (int var40 = var1 - var11 - 1; var40 >= 0; var40--) {
                                                ints3[var38] = 0;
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

                                                int var42 = ints2[var17];

                                                while (var9 < var11) {
                                                    var24 = var38 >> DeviceConfig.fixedPointShift;
                                                    if (var41 != var24) {
                                                        var17 += (var24 - var41) * var13;
                                                        var42 = ints2[var17];
                                                        var41 = var24;
                                                    }

                                                    ints3[var22] = var42;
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
                                int[] ints4 = ints3;
                                Graphics graphics = GameEngine.graphics;
                                GameEngine.um_a_174(GameEngine.graphics, ints4, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_84(int var0, int var1, int var2, int var3) {
        return um_a_102(var0, var1, 1, var3, false);
    }

    public static int um_a_102(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_c var5;
        if ((var5 = um_a_138(um_a_112(var0, var1, false, var4))) == null) {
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

    public static void um_b_242() {
        u_i_c = 0;
        u_z_c = false;
        u_i_d = -1;
    }

    public static void um_a_72(int var0) {
        u_i_c = var0;
    }

    public static void um_a_123(int var0, boolean var1, int var2) {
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
        }
    }
}
