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

    private static int um_a_187(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
        AnimatedSprite sprite;
        if (((var3) != 0)) {
            sprite = RacingGame.u_aoj_b[var1];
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
        um_a_114(var0, var1, null, var2, false, k_z_b);
    }

    private static void um_a_114(int var0, int var1, int[] ints, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
                    sprite = RacingGame.u_aoj_b[var0];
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
                    sprite.um_a_212(ints2, var1, 0, 0, 0);
                    int var15 = ints2[0];
                    int var16 = ints2[1];
                    int var17 = ints2[2] - var15;
                    int var18 = ints2[3] - var16;
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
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
                    g = g;
                    sprite.um_a_167(g, var14, var24, var23, 0, 0, 0);
                    if (var0 == 54) {
                        RacingGame.getImageRgb(km_a_240(image, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 33) {
                        RacingGame.getImageRgb(km_a_240(image, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else {
                        RacingGame.getImageRgb(image, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    }

                    int[] ints3 = new int[var17 * var18];
                    images[var9] = new Image[var3];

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

                        shorts[var26 << 2] = (short)var28;
                        shorts[(var26 << 2) + 1] = (short)var29;
                        shorts[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(ints2[0] * var27);
                        shorts[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(ints2[1] * var27);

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

                                ints3[var31 + var30 * var28] = var15;
                            }
                        }

                        images[var9][var26] = Image.createRGBImage(ints3, var28, var29, true);
                    }

                    km_a_191(km_a_149(var0, var1, false, ((var4) != 0)), var10);
                    if (ints != null) {
                        break;
                    }
                }
            }
        } else {
            boolean var33 = var5;
            boolean var34 = (var4 != 0);
            ints = ints;
            var1 = var1;
            var0 = var0;
            KCls_v var35;
            if ((var35 = km_a_188(km_a_149(var0, var1, false, var34))) == null) {
                var35 = new KCls_v(var33);
            }

            AnimatedSprite sprite2;
            if (var34) {
                sprite2 = RacingGame.u_aoj_b[var0];
            } else {
                sprite2 = RacingGame.menuSprites[var0];
            }

            int var37 = 0;
            if (sprite2.u_ab_g != null) {
                if (ints == null) {
                    for (int var38 = 0; var38 < sprite2.paletteCount; var38++) {
                        var37 = um_a_187(var35, var0, var38, var34);
                    }
                } else {
                    for (int var39 = 0; var39 < ints.length; var39++) {
                        var37 = um_a_187(var35, var0, ints[var39], var34);
                    }
                }
            }

            boolean var40 = false;
            int[] ints4 = new int[4];
            sprite2.um_a_212(ints4, var1, 0, 0, 0);
            int var42 = ints4[0];
            int var43 = ints4[1];
            int var44 = ints4[2] - ints4[0];
            int var45 = ints4[3] - ints4[1];
            ints4 = new int[var44 * var45];

            for (int var46 = 0; var46 < ints4.length; var46++) {
                ints4[var46] = var37;
            }

            byte var47 = sprite2.u_ab_c[var1];
            int var48 = sprite2.u_as_c[var1];

            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = sprite2.u_ab_d[var48] & 255;
                if (!DeviceConfig.hasShapeModules || sprite2.u_ab_h[var50] == 0) {
                    int var51 = sprite2.u_as_d[var48] - var42;
                    int var52 = sprite2.u_as_e[var48] - var43;
                    int var53 = sprite2.u_ab_e[var48];
                    byte var54 = sprite2.u_ab_a[var50];
                    int var55 = sprite2.u_ab_b[var50];
                    boolean var56 = (var53 & 1) != 0;
                    boolean var57b = (var53 & 2) != 0;
                    byte var57;
                    if (sprite2.u_ab_g != null) {
                        var4 = var50;
                        AnimatedSprite sprite3 = sprite2;
                        var53 = var4;
                        int var59 = sprite2.u_ai_b[var53];
                        int var60 = sprite3.um_b_241(var4);
                        var4 = sprite3.um_c_278(var4);
                        byte[] bytes = sprite3.u_ab_g;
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

                        int[] ints5 = RacingGame.u_ai_r;
                        if (DeviceConfig.supportsPixelCodecIndexRun && sprite3.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = bytes[var59++] & 255) & sprite3.u_i_e;
                                var50 >>= sprite3.u_i_f;

                                while (var50-- >= 0) {
                                    ints5[var62++] = var65;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && sprite3.u_s_a == 10225) {
                            while (var62 < var63) {
                                if ((var50 = bytes[var59++] & 255) > 127) {
                                    int var66 = bytes[var59++] & 255;
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        ints5[var62++] = var66;
                                    }
                                } else {
                                    ints5[var62++] = var50;
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && sprite3.u_s_a == 22258) {
                            while (var62 < var63) {
                                if ((var50 = bytes[var59++] & 255) > 127) {
                                    var50 -= 128;

                                    while (var50-- > 0) {
                                        ints5[var62++] = bytes[var59++] & 255;
                                    }
                                } else {
                                    int var67 = bytes[var59++] & 255;

                                    while (var50-- > 0) {
                                        ints5[var62++] = var67;
                                    }
                                }
                            }
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && sprite3.u_s_a == 5632) {
                            while (var62 < var63) {
                                byte var68 = bytes[var59++];
                                ints5[var62++] = var68 >> 4 & 15;
                                ints5[var62++] = var68 & 15;
                            }
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && sprite3.u_s_a == 1024) {
                            while (var62 < var63) {
                                byte var69 = bytes[var59++];
                                ints5[var62++] = var69 >> 6 & 3;
                                ints5[var62++] = var69 >> 4 & 3;
                                ints5[var62++] = var69 >> 2 & 3;
                                ints5[var62++] = var69 & 3;
                            }
                        } else if (DeviceConfig.supportsPixelCodec1Bpp && sprite3.u_s_a == 512) {
                            while (var62 < var63) {
                                byte var70 = bytes[var59++];
                                ints5[var62++] = var70 >> 7 & 1;
                                ints5[var62++] = var70 >> 6 & 1;
                                ints5[var62++] = var70 >> 5 & 1;
                                ints5[var62++] = var70 >> 4 & 1;
                                ints5[var62++] = var70 >> 3 & 1;
                                ints5[var62++] = var70 >> 2 & 1;
                                ints5[var62++] = var70 >> 1 & 1;
                                ints5[var62++] = var70 & 1;
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
                                .append(sprite3.u_s_a);
                        }

                        var40 = true;
                    } else if (sprite2.u_aaimage_a != null && sprite2.u_aaimage_a[sprite2.um_e_313()] != null && sprite2.u_aaimage_a[sprite2.um_e_313()][var50] != null) {
                        RacingGame.getImageRgb(sprite2.u_aaimage_a[sprite2.um_e_313()][var50], RacingGame.u_ai_r, 0, var54, 0, 0, var54, var55);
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
                                        ints4[var55] = RacingGame.u_ai_r[var71];
                                    }
                                } else if ((RacingGame.u_ai_r[var71] & 0xFF000000) != 0) {
                                    ints4[var55] = RacingGame.u_ai_r[var71];
                                }

                                var71++;
                            }
                        } else {
                            var71 += var54 - 1;

                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71 - var75] != var37) {
                                        ints4[var55] = RacingGame.u_ai_r[var71 - var75];
                                    }
                                } else if ((RacingGame.u_ai_r[var71 - var75] & 0xFF000000) != 0) {
                                    ints4[var55] = RacingGame.u_ai_r[var71 - var75];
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
                if (var35.k_ab_a == null) {
                    var35.k_ab_a = new byte[ints4.length];

                    for (int var76 = 0; var76 < ints4.length; var76++) {
                        var35.k_ab_a[var76] = (byte)ints4[var76];
                    }
                }

                if (ints == null) {
                    for (int var77 = 0; var77 < sprite2.paletteCount; var77++) {
                        um_a_187(var35, var0, var77, var34);
                    }
                } else {
                    for (int var78 = 0; var78 < ints.length; var78++) {
                        um_a_187(var35, var0, ints[var78], var34);
                    }
                }
            }

            var35.k_as_a = new short[4];
            var35.k_as_a[0] = (short)var44;
            var35.k_as_a[1] = (short)var45;
            var35.k_as_a[2] = (short)var42;
            var35.k_as_a[3] = (short)var43;
            km_a_191(km_a_149(var0, var1, false, var34), var35);
        }
    }

    public static void um_a_78(int var0, int var1) {
        km_c_530(54, 0, null, -1, false, k_z_b);
    }

    public static void um_b_250(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
        AnimatedSprite sprite;
        int var8 = (sprite = RacingGame.menuSprites[var0]).um_a_67(var1);
        var6.k_i_a = var8;
        var6.k_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = sprite.um_d_303(var1, var9);
            um_a_114(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)sprite.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)sprite.um_d_299(sprite.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)sprite.um_e_316(sprite.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = sprite.k_ab_G[sprite.k_as_s[var1] + var9];
            var6.k_as_b[var9 * 5 + 4] = (short)var10;
        }

        km_a_191(km_a_149(var0, var1, true, false), var6);
    }

    public static void um_b_247(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        km_b_442(km_a_149(var0, var1, false, false));
    }

    public static void um_c_284(int var0, int var1) {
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
        KCls_v var10 = km_a_188(km_a_149(57, var1, true, false));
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
        um_a_97(57, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
}
