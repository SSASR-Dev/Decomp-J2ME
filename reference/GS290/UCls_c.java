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
    private static int u_i_d;

    private UCls_c(boolean var0) {
        this.u_z_a = var0;
    }

    public static void um_a_186(boolean var0) {
        if (u_hashtable_a != null) {
            um_a_137(null, 3);
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = false;
        }
    }

    public static void um_a_62() {
        if (u_hashtable_a == null) {
            um_a_137(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_138(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_137(null, 0);
        } else if (var1 == null) {
            um_a_137(var0, 1);
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
                um_a_137(var0, 2);
            }
        }
    }

    private static UCls_c um_a_135(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_137(null, 0);
            return null;
        } else {
            return (UCls_c)u_hashtable_a.get(var0);
        }
    }

    private static UCls_c um_b_262(Integer var0) {
        if (u_hashtable_a == null) {
            um_a_137(null, 0);
            return null;
        } else {
            return (UCls_c)u_hashtable_a.remove(var0);
        }
    }

    private static Integer um_a_109(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void um_a_137(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_131(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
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

    private static void um_b_258(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        UCls_c var5;
        if ((var5 = um_a_135(um_a_109(var0, var1, false, var3))) == null) {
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
                    var7 = um_a_131(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < ints.length; var9++) {
                    var7 = um_a_131(var5, var0, ints[var9], var3);
                }
            }
        }

        int var10 = 0;
        int[] ints2 = new int[4];
        sprite.um_a_210(ints2, var1, 0, 0, 0);
        int var12 = ints2[0];
        int var13 = ints2[1];
        int var14 = ints2[2] - ints2[0];
        int var15 = ints2[3] - ints2[1];
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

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
                    var29 = sprite2.um_b_240(var23);
                    var23 = sprite2.um_c_277(var23);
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
                } else if (sprite.u_aaimage_a != null && sprite.u_aaimage_a[sprite.um_e_312()] != null && sprite.u_aaimage_a[sprite.um_e_312()][var20] != null) {
                    RacingGame.getImageRgb(sprite.u_aaimage_a[sprite.um_e_312()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
                    var10 = 0;
                    var5.u_i_a = sprite.um_e_312();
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
                    um_a_131(var5, var0, var44, var3);
                }
            } else {
                for (int var45 = 0; var45 < ints.length; var45++) {
                    um_a_131(var5, var0, ints[var45], var3);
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
        um_a_138(um_a_109(var0, var1, false, var3), var5);
    }

    public static void um_a_76(int var0, int var1) {
        um_b_257(var0, var1, null, 3, false, u_z_b);
    }

    public static void um_a_79(int var0, int var1, int var2) {
        um_b_257(var0, var1, null, 3, false, u_z_b);
    }

    public static void um_a_101(int var0, int var1, int var2, boolean var3) {
        um_b_257(var0, var1, null, 3, false, true);
    }

    public static void um_a_113(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        um_b_257(var0, var1, null, 3, true, var4);
    }

    private static void um_b_257(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        UCls_c var6;
        if ((var6 = um_a_135(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_258(var0, var1, ints, var4, var5);
            if (var4) {
                RacingGame.k_aok_c[var0].um_b_238();
            }
        } else if (!var5) {
            um_b_258(var0, var1, ints, var4, var5);
            if (var4) {
                RacingGame.k_aok_c[var0].um_b_238();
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
            int var9 = sprite.um_e_312();
            if (ints != null) {
                var9 = ints[0];
            }

            UCls_c var10;
            if ((var10 = um_a_135(um_a_109(var0, var1, false, var4))) == null) {
                (var10 = new UCls_c(var5)).u_as_a = new short[var3 << 2];
                var10.u_aaimage_a = new Image[paletteCount][];
            }

            short[] shorts = var10.u_as_a;
            Image[][] images = var10.u_aaimage_a;
            if (var10.u_aaimage_a[var9] == null) {
                int[] ints2 = new int[4];
                int var14 = var1;
                sprite.um_a_210(ints2, var1, 0, 0, 0);
                int var15 = ints2[0];
                int var16 = ints2[1];
                int var17 = ints2[2] - var15;
                int var18 = ints2[3] - var16;
                if (var17 * var18 > RacingGame.k_ai_aU.length) {
                    RacingGame.k_ai_aU = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    AnimatedSprite.sharedDecodeBuffer = RacingGame.k_ai_aU = new int[var17 * var18];
                }

                Image image;
                Graphics g;
                int var21 = (g = (image = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                g.setColor(16711935);
                g.fillRect(0, 0, var17, var18);
                if (ints != null) {
                    sprite.um_a_70(ints[0]);
                }

                int var22 = -var15;
                var15 = -var16;
                int var23 = var22;
                Graphics g2 = g;
                sprite.um_a_163(g2, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(image, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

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

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_138(um_a_109(var0, var1, false, var4), var10);
            }
        }
    }

    public static void um_b_249(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, u_z_b);
    }

    public static void um_a_112(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        UCls_c var6 = new UCls_c(var5);
        AnimatedSprite sprite;
        if (var4) {
            sprite = RacingGame.k_aok_c[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int var8 = sprite.um_a_65(var1);
        var6.u_i_b = var8;
        var6.u_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = sprite.um_d_302(var1, var9);
            um_b_257(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)sprite.um_a_75(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)sprite.um_d_298(sprite.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)sprite.um_e_315(sprite.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = sprite.u_ab_f[sprite.u_as_d[var1] + var9];
            var6.u_as_b[var9 * 5 + 4] = (short)var10;
        }

        um_a_138(um_a_109(var0, var1, true, var4), var6);
    }

    public static void um_b_246(int var0, int var1) {
        um_a_107(var0, var1, false);
    }

    public static void um_a_107(int var0, int var1, boolean var2) {
        um_b_262(um_a_109(var0, var1, false, var2));
    }

    public static void um_c_283(int var0, int var1) {
        um_b_256(var0, var1, false);
    }

    public static void um_b_256(int var0, int var1, boolean var2) {
        UCls_c var3;
        if ((var3 = um_a_135(um_a_109(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.u_i_b; var4++) {
                um_b_262(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
            }

            um_b_262(um_a_109(var0, var1, true, var2));
        }
    }

    public static void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_97(var0, var1, var2, var3, var4, var5, false, 0, false);
    }

    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
        UCls_c var9;
        if ((var9 = um_a_135(um_a_109(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 200) {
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
                        GameEngine.um_a_173(image = images[var7], 0, 0, image.getWidth(), image.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                        var5--;
                        int var21 = var7 - 1;
                        int var22 = var20.u_as_a[(var21 << 2) + 1] & '\uffff';
                        int var23 = var20.u_as_a[((var21 + 1 <= var5 ? var21 + 1 : var21) << 2) + 1] & '\uffff';
                        var7 = var20.u_as_a[var5 << 2] & '\uffff';
                        int var24 = var20.u_as_a[(var5 << 2) + 1] & '\uffff';
                        int var25 = var20.u_as_a[(var5 << 2) + 2];
                        short var26 = var20.u_as_a[(var5 << 2) + 3];
                        int var27 = GameEngine.fixedToInt(var25 * var8);
                        int var28 = GameEngine.fixedToInt(var26 * var8);
                        int var29 = GameEngine.fixedToInt((var7 + var25) * var8);
                        int var30 = GameEngine.fixedToInt((var24 + var26) * var8);
                        var24 = var29 - var27;
                        var25 = var30 - var28;
                        if (var24 != 0 && var25 != 0) {
                            if ((var17 & 1) == 0) {
                                var2 = var19 + var27;
                            } else {
                                var2 = var19 - var29;
                            }

                            if ((var17 & 2) == 0) {
                                var3 = var18 + var28;
                            } else {
                                var3 = var18 - var30;
                            }

                            var0 = (var23 - var22) * (var0 - var8) / var6;
                            var3 += var0;
                            Image image2;
                            GameEngine.um_a_173(
                                image2 = var20.u_aaimage_a[u_i_c][var21],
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
                    int var32 = var5;
                    int var33 = var4;
                    int var34 = var3;
                    var0 = var2;
                    UCls_c var35 = var9;
                    var7 = u_i_c;
                    int[] ints = null;
                    byte[] bytes = null;
                    int[] ints2 = null;
                    if (var35.u_ab_a != null && (var35.u_ai_a == null || var7 != var35.u_i_a)) {
                        if (var7 > var35.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        ints = var35.u_aai_a[var7];
                        bytes = var35.u_ab_a;
                    } else {
                        ints2 = var35.u_ai_a;
                    }

                    int var39 = var35.u_as_a[0] & '\uffff';
                    var7 = var35.u_as_a[1] & '\uffff';
                    int var40 = var35.u_as_a[2];
                    int var41 = var35.u_as_a[3];
                    int var42 = 0;
                    int var43 = 0;
                    int var44 = 0;
                    int var45 = 0;
                    int var46 = GameEngine.fixedToInt(var40 * var0);
                    var6 = ((GameEngine.fixedToInt(var41 * var0)));
                    int var47 = GameEngine.fixedToInt((var39 + var40) * var0);
                    var40 = GameEngine.fixedToInt((var7 + var41) * var0);
                    var5 = var47 - var46;
                    var1 = var40 - var6;
                    if (var5 != 0 && var1 != 0) {
                        byte var48;
                        int var49;
                        if ((var32 & 1) == 0) {
                            if (var34 + var47 > DeviceConfig.screenWidth) {
                                var44 = var34 + var47 - DeviceConfig.screenWidth;
                            }

                            if (var34 + var46 < 0) {
                                var42 = -(var34 + var46);
                                var34 += var42;
                            }

                            var41 = var42;
                            var49 = var5 - var44;
                            var48 = 1;
                            var2 = var34 + var46;
                        } else {
                            if (var34 - var46 > DeviceConfig.screenWidth) {
                                var42 = var34 - var46 - DeviceConfig.screenWidth;
                            }

                            if (var34 - var47 < 0) {
                                var44 = -(var34 - var47);
                                var34 += var44;
                            }

                            var41 = var5 - 1 - var44;
                            var49 = var42 - 1;
                            var48 = -1;
                            var2 = var34 - var47;
                        }

                        byte var50;
                        if ((var32 & 2) == 0) {
                            if (var33 + var40 > DeviceConfig.screenHeight) {
                                var45 = var33 + var40 - DeviceConfig.screenHeight;
                            }

                            if (var33 + var6 < 0) {
                                var43 = -(var33 + var6);
                                var33 += var43;
                            }

                            var4 = var43;
                            var47 = var1 - var45;
                            var50 = 1;
                            var3 = var33 + var6;
                        } else {
                            if (var33 - var6 > DeviceConfig.screenHeight) {
                                var43 = var33 - var6 - DeviceConfig.screenHeight;
                            }

                            if (var33 - var40 < 0) {
                                var45 = -(var33 - var40);
                                var33 += var45;
                            }

                            var4 = var1 - 1 - var45;
                            var47 = var43 - 1;
                            var50 = -1;
                            var3 = var33 - var40;
                        }

                        if ((var5 - var42 - var44) * (var1 - var43 - var45) < RacingGame.k_ai_aU.length) {
                            if (var5 - var42 - var44 <= 0 || var1 - var43 - var45 <= 0) {
                                return;
                            }

                            var6 = (var41);
                            var4 = var4;
                            int var51;
                            var40 = var51 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var0;
                            int var52;
                            if (var48 > 0) {
                                var52 = var6 * var51;
                            } else {
                                int var53;
                                var52 = ((var53 = var39 - 1) << DeviceConfig.fixedPointShift) - var44 * var51 + GameEngine.FIXED_ONE - 1;
                            }

                            int var54;
                            if (var50 > 0) {
                                var54 = var4 * var40;
                            } else {
                                int var55;
                                var54 = ((var55 = var7 - 1) << DeviceConfig.fixedPointShift) - var45 * var40 + GameEngine.FIXED_ONE - 1;
                            }

                            var0 = var51 * var48;
                            var40 *= var50;
                            int var56 = 0;
                            int var57 = var5 - var42 - var44;
                            int[] ints3 = RacingGame.k_ai_aU;
                            int var59 = 0;
                            if (bytes != null) {
                                for (int var60 = var4; var60 != var47; var60 += var50) {
                                    int var61 = GameEngine.fixedToInt(var54);
                                    var4 = var52;
                                    int var62 = var61 * var39;
                                    int var63 = var56;
                                    if (var61 >= 0 && var61 < var7) {
                                        for (int var64 = var6; var64 != var49; var64 += var48) {
                                            var41 = var4 >> DeviceConfig.fixedPointShift;
                                            ints3[var56] = ints[bytes[var41 + var62] & 0xFF];
                                            var56++;
                                            var4 += var0;
                                        }
                                    } else if (var61 >= 0) {
                                        var59++;
                                    }

                                    var56 = var63 + var57;
                                    var54 += var40;
                                }
                            } else {
                                for (int var65 = var4; var65 != var47; var65 += var50) {
                                    int var66 = GameEngine.fixedToInt(var54);
                                    var4 = var52;
                                    int var67 = var66 * var39;
                                    int var68 = var56;
                                    if (var66 >= 0 && var66 < var7) {
                                        for (int var69 = var6; var69 != var49; var69 += var48) {
                                            var41 = var4 >> DeviceConfig.fixedPointShift;
                                            ints3[var56] = ints2[var41 + var67];
                                            var56++;
                                            var4 += var0;
                                        }
                                    } else if (var66 >= 0) {
                                        var59++;
                                    }

                                    var56 = var68 + var57;
                                    var54 += var40;
                                }
                            }

                            int var70 = var5 - var42 - var44;
                            int var71 = var5 - var42 - var44;
                            int var72 = var1 - var43 - var45 - var59;
                            int var73 = var71;
                            int var74 = var3;
                            int var75 = var2;
                            int var76 = var70;
                            int[] ints4 = ints3;
                            Graphics graphics = GameEngine.graphics;
                            GameEngine.um_a_171(GameEngine.graphics, ints4, 0, var76, var75, var74, var73, var72, true, true, 0);
                        }
                    }
                }
            }
        }
    }

    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_95(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
    }

    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11;
        if ((var11 = um_a_135(um_a_109(var0, var1, true, var8))) == null) {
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
        um_a_97(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
        return var12;
    }

    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_135(um_a_109(55, var1, true, false));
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
        um_a_97(55, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            var1 = DeviceConfig.screenWidth;
            var9 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < var1) {
                UCls_c var10;
                if ((var10 = um_a_135(um_a_109(var0, 0, false, true))) != null) {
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
                                GameEngine.um_a_171(GameEngine.graphics, ints4, 0, var2, var3, var4, var5, var6, true, true, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public static int um_a_82(int var0, int var1, int var2, int var3) {
        return um_a_100(var0, var1, 1, var3, false);
    }

    public static int um_a_100(int var0, int var1, int var2, int var3, boolean var4) {
        UCls_c var5;
        if ((var5 = um_a_135(um_a_109(var0, var1, false, var4))) == null) {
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

    public static void um_b_238() {
        u_i_c = 0;
        u_i_d = -1;
    }

    public static void um_a_70(int var0) {
        u_i_c = var0;
    }

    public static void um_a_120(int var0, boolean var1, int var2) {
        u_i_c = var0;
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
