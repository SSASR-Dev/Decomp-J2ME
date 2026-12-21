import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class KCls_v {
    private byte[] k_ab_a;
    private int[][] k_aai_a;
    private Image[][] k_aaimage_a;
    private short[] k_as_a;
    private short[] k_as_b;
    private int k_i_a;
    private boolean k_z_a;
    private static boolean k_z_b;
    private static Hashtable k_hashtable_a;
    private static int k_i_b;
    private static int k_i_c;

    private KCls_v(boolean var0) {
        this.k_z_a = var0;
    }

    public static void km_a_260(boolean var0) {
        if (k_hashtable_a != null) {
            km_a_189(null, 3);
        } else {
            k_hashtable_a = new Hashtable();
            k_z_b = true;
        }
    }

    private static void km_a_191(Integer var0, KCls_v var1) {
        if (k_hashtable_a == null) {
            km_a_189(null, 0);
        } else if (var1 == null) {
            km_a_189(var0, 1);
        } else {
            if (k_hashtable_a.put(var0, var1) != null) {
                km_a_189(var0, 2);
            }
        }
    }

    private static KCls_v km_a_188(Integer var0) {
        if (k_hashtable_a == null) {
            km_a_189(null, 0);
            return null;
        } else {
            return (KCls_v)k_hashtable_a.get(var0);
        }
    }

    private static KCls_v km_b_442(Integer var0) {
        if (k_hashtable_a == null) {
            km_a_189(null, 0);
            return null;
        } else {
            return (KCls_v)k_hashtable_a.remove(var0);
        }
    }

    private static Integer km_a_149(int var0, int var1, boolean var2, boolean var3) {
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

    private static void km_a_189(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int um_a_186(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite sprite;
        if (((var3) != 0)) {
            sprite = RacingGame.u_aol_b[var1];
        } else {
            sprite = RacingGame.menuSprites[var1];
        }

        if (var0.k_aai_a == null) {
            var0.k_aai_a = new int[sprite.paletteCount][];
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.k_aai_a.length && var0.k_aai_a[var2] == null) {
            if (var0.k_aai_a[var2] == null) {
                var0.k_aai_a[var2] = new int[sprite.palettes[var2].length];
                System.arraycopy(sprite.palettes[var2], 0, var0.k_aai_a[var2], 0, sprite.palettes[var2].length);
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

    private static Image km_a_240(Image image, int var1) {
        try {
            int[] ints = new int[image.getWidth() * image.getHeight()];
            image.getRGB(ints, 0, image.getWidth(), 0, 0, image.getWidth(), image.getHeight());
            int length = ints.length;

            for (int var4 = 0; var4 < length; var4++) {
                ints[var4] += var1;
            }

            return Image.createRGBImage(ints, image.getWidth(), image.getHeight(), true);
        } catch (Exception e) {
            return null;
        }
    }

    public static void um_a_81(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, var2, false, k_z_b);
    }

    private static void um_a_113(int var0, int var1, int[] ints, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
        if (var5) {
            if (var3 > 0) {
                var5 = var5;
                var4 = (var4);
                var3 = var3;
                ints = ints;
                var1 = var1;
                var0 = var0;
                AnimatedSprite sprite;
                if (((var4) != 0)) {
                    sprite = RacingGame.u_aol_b[var0];
                } else {
                    sprite = RacingGame.menuSprites[var0];
                }

                int paletteCount = sprite.paletteCount;

                for (int var8 = 0; var8 < paletteCount; var8++) {
                    int var9 = var8;
                    if (ints != null) {
                        var9 = ints[0];
                    }

                    KCls_v var10;
                    if ((var10 = km_a_188(km_a_149(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new KCls_v(var5)).k_as_a = new short[var3 << 2];
                        var10.k_aaimage_a = new Image[paletteCount][];
                    }

                    short[] shorts = var10.k_as_a;
                    Image[][] images = var10.k_aaimage_a;
                    if (var10.k_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] ints2 = new int[4];
                    int var14 = var1;
                    sprite.um_a_211(ints2, var1, 0, 0, 0);
                    int var15 = ints2[0];
                    int var16 = ints2[1];
                    int var17 = ints2[2] - var15;
                    int var18 = ints2[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_r = new int[var17 * var18];
                    }

                    Image image;
                    Graphics g;
                    int var21 = (g = (image = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    g.setColor(16711935);
                    g.fillRect(0, 0, var17, var18);
                    sprite.um_a_72(var9);
                    if (ints != null) {
                        sprite.um_a_72(ints[0]);
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
                    Graphics g2 = g;
                    sprite.um_a_163(g2, var14, var24, var23, 0, 0, 0);
                    if (var0 == 53) {
                        RacingGame.getImageRgb(km_a_240(image, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 32) {
                        RacingGame.getImageRgb(km_a_240(image, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else {
                        RacingGame.getImageRgb(image, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    int[] ints3 = new int[var17 * var18];
                    images[var9] = new Image[var3];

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

                        shorts[var27 << 2] = (short)var29;
                        shorts[(var27 << 2) + 1] = (short)var30;
                        shorts[(var27 << 2) + 2] = (short)GameEngine.fixedToInt(ints2[0] * var28);
                        shorts[(var27 << 2) + 3] = (short)GameEngine.fixedToInt(ints2[1] * var28);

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

                                ints3[var32 + var31 * var29] = var15;
                            }
                        }

                        images[var9][var27] = Image.createRGBImage(ints3, var29, var30, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    km_a_191(km_a_149(var0, var1, false, ((var4) != 0)), var10);
                    if (ints != null) {
                        break;
                    }
                }
            }
        } else {
            boolean var34 = var5;
            boolean var35 = (var4 != 0);
            ints = ints;
            var1 = var1;
            var0 = var0;
            KCls_v var36;
            if ((var36 = km_a_188(km_a_149(var0, var1, false, var35))) == null) {
                var36 = new KCls_v(var34);
            }

            AnimatedSprite sprite2;
            if (var35) {
                sprite2 = RacingGame.u_aol_b[var0];
            } else {
                sprite2 = RacingGame.menuSprites[var0];
            }

            int var38 = 0;
            if (sprite2.u_ab_g != null) {
                if (ints == null) {
                    for (int var39 = 0; var39 < sprite2.paletteCount; var39++) {
                        var38 = um_a_186(var36, var0, var39, var35);
                    }
                } else {
                    for (int var40 = 0; var40 < ints.length; var40++) {
                        var38 = um_a_186(var36, var0, ints[var40], var35);
                    }
                }
            }

            int var41 = 0;
            int[] ints4 = new int[4];
            sprite2.um_a_211(ints4, var1, 0, 0, 0);
            int var43 = ints4[0];
            int var44 = ints4[1];
            int var45 = ints4[2] - ints4[0];
            int var46 = ints4[3] - ints4[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            ints4 = new int[var45 * var46];

            for (int var47 = 0; var47 < ints4.length; var47++) {
                ints4[var47] = var38;
            }

            byte var48 = sprite2.u_ab_c[var1];
            int var49 = sprite2.u_as_c[var1];

            for (int var50 = 0; var50 < var48; var50++) {
                int var51 = sprite2.u_ab_d[var49] & 255;
                if (!DeviceConfig.hasShapeModules || sprite2.u_ab_h[var51] == 0) {
                    int var52 = sprite2.u_as_d[var49] - var43;
                    int var53 = sprite2.u_as_e[var49] - var44;
                    byte var54 = sprite2.u_ab_e[var49];
                    byte var55 = sprite2.u_ab_a[var51];
                    int var56 = sprite2.u_ab_b[var51];
                    boolean var57 = (var54 & 1) != 0;
                    boolean var58b = (var54 & 2) != 0;
                    byte var58;
                    if (sprite2.u_ab_g != null) {
                        var41 = var51;
                        AnimatedSprite sprite3 = sprite2;
                        var51 = var41;
                        int var60 = sprite2.u_ai_b[var51];
                        int var61 = sprite3.um_b_243(var41);
                        var4 = sprite3.um_c_279(var41);
                        byte[] bytes = sprite3.u_ab_g;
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

                        int[] ints5 = RacingGame.u_ai_r;
                        if (DeviceConfig.supportsPixelCodecIndexRun && sprite3.u_s_a == 25840) {
                            while (var63 < var51) {
                                int var65;
                                int var66 = (var65 = bytes[var60++] & 255) & sprite3.u_i_e;
                                var65 >>= sprite3.u_i_f;

                                while (var65-- >= 0) {
                                    ints5[var63++] = var66;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && sprite3.u_s_a == 10225) {
                            while (var63 < var51) {
                                int var67;
                                if ((var67 = bytes[var60++] & 255) > 127) {
                                    int var68 = bytes[var60++] & 255;
                                    var67 -= 128;

                                    while (var67-- > 0) {
                                        ints5[var63++] = var68;
                                    }
                                } else {
                                    ints5[var63++] = var67;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && sprite3.u_s_a == 22258) {
                            while (var63 < var51) {
                                int var69;
                                if ((var69 = bytes[var60++] & 255) > 127) {
                                    var69 -= 128;

                                    while (var69-- > 0) {
                                        ints5[var63++] = bytes[var60++] & 255;
                                    }
                                } else {
                                    int var70 = bytes[var60++] & 255;

                                    while (var69-- > 0) {
                                        ints5[var63++] = var70;
                                    }
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && sprite3.u_s_a == 5632) {
                            while (var63 < var51) {
                                byte var71 = bytes[var60++];
                                ints5[var63++] = var71 >> 4 & 15;
                                ints5[var63++] = var71 & 15;
                            }
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && sprite3.u_s_a == 1024) {
                            while (var63 < var51) {
                                byte var72 = bytes[var60++];
                                ints5[var63++] = var72 >> 6 & 3;
                                ints5[var63++] = var72 >> 4 & 3;
                                ints5[var63++] = var72 >> 2 & 3;
                                ints5[var63++] = var72 & 3;
                            }
                        } else if (DeviceConfig.supportsPixelCodec1Bpp && sprite3.u_s_a == 512) {
                            while (var63 < var51) {
                                byte var73 = bytes[var60++];
                                ints5[var63++] = var73 >> 7 & 1;
                                ints5[var63++] = var73 >> 6 & 1;
                                ints5[var63++] = var73 >> 5 & 1;
                                ints5[var63++] = var73 >> 4 & 1;
                                ints5[var63++] = var73 >> 3 & 1;
                                ints5[var63++] = var73 >> 2 & 1;
                                ints5[var63++] = var73 >> 1 & 1;
                                ints5[var63++] = var73 & 1;
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                .append(sprite3.u_s_a);
                        }

                        var41 = 1;
                    } else if (sprite2.u_aaimage_a != null && sprite2.u_aaimage_a[sprite2.um_e_316()] != null && sprite2.u_aaimage_a[sprite2.um_e_316()][var51] != null) {
                        RacingGame.getImageRgb(sprite2.u_aaimage_a[sprite2.um_e_316()][var51], RacingGame.u_ai_r, 0, var55, 0, 0, var55, var56);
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
                                        ints4[var56] = RacingGame.u_ai_r[var74];
                                    }
                                } else if ((RacingGame.u_ai_r[var74] & 0xFF000000) != 0) {
                                    ints4[var56] = RacingGame.u_ai_r[var74];
                                }

                                var74++;
                            }
                        } else {
                            var74 += var55 - 1;

                            for (int var78 = 0; var78 < var55; var78++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_r[var74 - var78] != var38) {
                                        ints4[var56] = RacingGame.u_ai_r[var74 - var78];
                                    }
                                } else if ((RacingGame.u_ai_r[var74 - var78] & 0xFF000000) != 0) {
                                    ints4[var56] = RacingGame.u_ai_r[var74 - var78];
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
                if (var36.k_ab_a == null) {
                    var36.k_ab_a = new byte[ints4.length];

                    for (int var79 = 0; var79 < ints4.length; var79++) {
                        var36.k_ab_a[var79] = (byte)ints4[var79];
                    }
                }

                if (ints == null) {
                    for (int var80 = 0; var80 < sprite2.paletteCount; var80++) {
                        um_a_186(var36, var0, var80, var35);
                    }
                } else {
                    for (int var81 = 0; var81 < ints.length; var81++) {
                        um_a_186(var36, var0, ints[var81], var35);
                    }
                }
            }

            var36.k_as_a = new short[4];
            var36.k_as_a[0] = (short)var45;
            var36.k_as_a[1] = (short)var46;
            var36.k_as_a[2] = (short)var43;
            var36.k_as_a[3] = (short)var44;
            km_a_191(km_a_149(var0, var1, false, var35), var36);
        }
    }

    public static void um_a_78(int var0, int var1) {
        km_c_530(53, 0, null, -1, false, k_z_b);
    }

    public static void um_b_252(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
        AnimatedSprite sprite;
        int var8 = (sprite = RacingGame.menuSprites[var0]).um_a_67(var1);
        var6.k_i_a = var8;
        var6.k_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = sprite.um_d_305(var1, var9);
            um_a_113(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)sprite.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)sprite.um_d_300(sprite.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)sprite.um_e_319(sprite.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = sprite.k_ab_G[sprite.k_as_s[var1] + var9];
            var6.k_as_b[var9 * 5 + 4] = (short)var10;
        }

        km_a_191(km_a_149(var0, var1, true, false), var6);
    }

    public static void um_b_249(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        km_b_442(km_a_149(var0, var1, false, false));
    }

    public static void um_c_285(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        KCls_v var3;
        if ((var3 = km_a_188(km_a_149(var0, var1, true, false))) != null) {
            for (int var4 = 0; var4 < var3.k_i_a; var4++) {
                km_b_442(km_a_149(var0, var3.k_as_b[var4 * 5 + 4], false, false));
            }

            km_b_442(km_a_149(var0, var1, true, false));
        }
    }

    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
        KCls_v var7;
        if ((var7 = km_a_188(km_a_149(var0, var1, false, (var6 != 0)))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else {
            if (var7.k_z_a) {
                int var8 = var5;
                int var9 = var4;
                int var10 = var3;
                var1 = var2;
                KCls_v var11 = var7;
                Image[] images;
                var6 = (images = var7.k_aaimage_a[k_i_b]).length;
                if (var1 > GameEngine.FIXED_ONE) {
                    var1 = GameEngine.FIXED_ONE;
                }

                int var13;
                var6 = (var13 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                short[] shorts = var11.k_as_a;
                var2 = var10 + shorts[var6 + 2];
                var3 = var9 + shorts[var6 + 3];
                Image image;
                GameEngine.drawRegion(image = images[var13], 0, 0, image.getWidth(), image.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
            }
        }
    }

    public static boolean km_a_129(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        KCls_v var10;
        if ((var10 = km_a_188(km_a_149(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var11 = false;
        int var12 = 0;

        for (int var13 = 0; var13 < var10.k_i_a; var13++) {
            var12 += var10.k_as_b[var13 * 5];
        }

        int var14 = 0;
        var6 = var6 * var12 / var7;

        for (int var15 = 0; var15 < var10.k_i_a; var15++) {
            if ((var6 -= var10.k_as_b[var15 * 5]) < 0) {
                var14 = var15;
                break;
            }
        }

        if (var14 > var12 - 1) {
            var14 = var12 - 1;
            var11 = true;
        }

        if (var9) {
            k_i_c = 255 - var14 * 255 / 12;
        }

        var7 = GameEngine.fixedToInt(var10.k_as_b[var14 * 5 + 1] * var2);
        var6 = GameEngine.fixedToInt(var10.k_as_b[var14 * 5 + 2] * var2);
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

        short var16 = var10.k_as_b[var14 * 5 + 4];
        um_a_97(var0, var16, var2, var3, var4, var10.k_as_b[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void km_b_407() {
        k_i_b = 0;
        k_i_c = -1;
    }

    public static void km_a_162(int var0, boolean var1, int var2) {
        k_i_b = var0;
        k_i_c = var2;
        if (var2 != -1) {
            if (k_i_c < 0) {
                k_i_c = 0;
                return;
            }

            if (k_i_c > 255) {
                k_i_c = 255;
            }
        }
    }

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        KCls_v var10 = km_a_188(km_a_149(56, var1, true, false));
        int var11 = 0;
        var11 = var3 % var10.k_i_a;
        var2 = GameEngine.fixedToInt(var10.k_as_b[var11 * 5 + 1] * var4);
        var3 = GameEngine.fixedToInt(var10.k_as_b[var11 * 5 + 2] * var4);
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

        short var12 = var10.k_as_b[var11 * 5 + 4];
        um_a_97(56, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
}
