//#if DEV_C702 || DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000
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
//#if DEV_GTM8800 || DEV_KM900
        }
    }

    public static void km_a_87() {
        if (k_hashtable_a == null) {
            km_a_189(null, 0);
        } else {
            k_hashtable_a.clear();
            k_hashtable_a = null;
//#else
//#endif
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

//#if DEV_KM900
    private static int um_a_184(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_F480 || DEV_GTM8800
    private static int um_a_188(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_C702
    private static int um_a_183(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_KURARA
    private static int um_a_185(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_P100
    private static int um_a_187(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#else
    private static int um_a_186(KCls_v var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#endif
        AnimatedSprite var4;
        if (((var3) != 0)) {
//#if DEV_GTM8800 || DEV_KM900
            var4 = RacingGame.k_aok_c[var1];
//#elif DEV_S8000
            var4 = RacingGame.u_aol_b[var1];
//#elif DEV_F480 || DEV_KURARA || DEV_P100
            var4 = RacingGame.u_aoj_b[var1];
//#else
            var4 = RacingGame.u_aoi_b[var1];
//#endif
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.k_aai_a == null) {
//#if DEV_C702 || DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000
            var0.k_aai_a = new int[var4.paletteCount][];
//#else
            var0.k_aai_a = new int[var4.u_i_d][];
//#endif
        }

        var3 = 0;
        if (var2 >= 0 && var2 < var0.k_aai_a.length && var0.k_aai_a[var2] == null) {
            if (var0.k_aai_a[var2] == null) {
                var0.k_aai_a[var2] = new int[var4.palettes[var2].length];
                System.arraycopy(var4.palettes[var2], 0, var0.k_aai_a[var2], 0, var4.palettes[var2].length);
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

    private static Image km_a_240(Image var0, int var1) {
        try {
            int[] var2 = new int[var0.getWidth() * var0.getHeight()];
            var0.getRGB(var2, 0, var0.getWidth(), 0, 0, var0.getWidth(), var0.getHeight());
            int var3 = var2.length;

            for (int var4 = 0; var4 < var3; var4++) {
                var2[var4] += var1;
            }

            return Image.createRGBImage(var2, var0.getWidth(), var0.getHeight(), true);
        } catch (Exception var5) {
            return null;
        }
    }

//#if DEV_KM900 || DEV_KURARA
    public static void um_a_79(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, k_z_b);
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_81(int var0, int var1, int var2) {
        um_a_115(var0, var1, null, var2, false, k_z_b);
//#elif DEV_S8000
    public static void um_a_81(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, var2, false, k_z_b);
//#elif DEV_C702
    public static void um_a_80(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, k_z_b);
//#elif DEV_P100
    public static void um_a_81(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, var2, false, k_z_b);
//#else
    public static void um_a_82(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, var2, false, k_z_b);
//#endif
    }

//#if DEV_C702 || DEV_KM900 || DEV_KURARA
    private static void um_a_112(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
//#elif DEV_F480 || DEV_GTM8800
    private static void um_a_115(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
//#elif DEV_S8000
    private static void um_a_113(int var0, int var1, int[] var2, int var3, boolean param4, boolean var5) { int var4 = param4 ? 1 : 0;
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
//#if DEV_GTM8800 || DEV_KM900
                    var6 = RacingGame.k_aok_c[var0];
//#elif DEV_S8000
                    var6 = RacingGame.u_aol_b[var0];
//#elif DEV_F480 || DEV_KURARA || DEV_P100
                    var6 = RacingGame.u_aoj_b[var0];
//#else
                    var6 = RacingGame.u_aoi_b[var0];
//#endif
                } else {
                    var6 = RacingGame.menuSprites[var0];
                }

//#if DEV_C702 || DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000
                int var7 = var6.paletteCount;
//#else
                int var7 = var6.u_i_d;
//#endif

                for (int var8 = 0; var8 < var7; var8++) {
                    int var9 = var8;
                    if (var2 != null) {
                        var9 = var2[0];
                    }

                    KCls_v var10;
                    if ((var10 = km_a_188(km_a_149(var0, var1, false, ((var4) != 0)))) == null) {
                        (var10 = new KCls_v(var5)).k_as_a = new short[var3 << 2];
                        var10.k_aaimage_a = new Image[var7][];
                    }

                    short[] var11 = var10.k_as_a;
                    Image[][] var12 = var10.k_aaimage_a;
                    if (var10.k_aaimage_a[var9] != null) {
                        break;
                    }

                    int[] var13 = new int[4];
                    int var14 = var1;
//#if DEV_KM900 || DEV_KURARA
                    var6.um_a_210(var13, var1, 0, 0, 0);
//#elif DEV_F480 || DEV_GTM8800
                    var6.um_a_214(var13, var1, 0, 0, 0);
//#elif DEV_S8000
                    var6.um_a_211(var13, var1, 0, 0, 0);
//#elif DEV_C702
                    var6.um_a_205(var13, var1, 0, 0, 0);
//#elif DEV_P100
                    var6.um_a_212(var13, var1, 0, 0, 0);
//#else
                    var6.um_a_209(var13, var1, 0, 0, 0);
//#endif
                    int var15 = var13[0];
                    int var16 = var13[1];
                    int var17 = var13[2] - var15;
                    int var18 = var13[3] - var16;
//#if DEV_GTM8800 || DEV_KM900
                    if (var17 * var18 > RacingGame.k_ai_aU.length) {
                        RacingGame.k_ai_aU = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        AnimatedSprite.sharedDecodeBuffer = RacingGame.k_ai_aU = new int[var17 * var18];
//#elif DEV_F480 || DEV_S8000
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_r = new int[var17 * var18];
//#elif DEV_C702
                    if (var17 * var18 > RacingGame.u_ai_w.length) {
                        RacingGame.u_ai_w = null;
                        AnimatedSprite.u_ai_a = null;
                        if (DeviceConfig.useExplicitGc) {
                            System.gc();
                        }

                        AnimatedSprite.u_ai_a = RacingGame.u_ai_w = new int[var17 * var18];
//#else
                    if (var17 * var18 > RacingGame.u_ai_r.length) {
                        RacingGame.u_ai_r = null;
                        AnimatedSprite.sharedDecodeBuffer = null;
                        AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_r = new int[var17 * var18];
//#endif
                    }

                    Image var19;
                    Graphics var20;
                    int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                    var20.setColor(16711935);
                    var20.fillRect(0, 0, var17, var18);
//#if DEV_KM900 || DEV_KURARA
                    var6.um_a_70(var9);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S8000
                    var6.um_a_72(var9);
//#elif DEV_C702
                    var6.um_a_71(var9);
//#else
                    var6.um_d_285(var9);
//#endif
                    if (var2 != null) {
//#if DEV_KM900 || DEV_KURARA
                        var6.um_a_70(var2[0]);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S8000
                        var6.um_a_72(var2[0]);
//#elif DEV_C702
                        var6.um_a_71(var2[0]);
//#else
                        var6.um_d_285(var2[0]);
//#endif
                    }

                    int var22 = -var15;
                    int var23 = -var16;
                    int var24 = var22;
//#if DEV_KM900
                    var20 = var20;
                    var6.um_a_163(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 31) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_GTM8800
                    var20 = var20;
                    var6.um_a_166(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 31) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_S8000
                    Graphics var25 = var20;
                    var6.um_a_163(var25, var14, var24, var23, 0, 0, 0);
                    if (var0 == 53) {
                        RacingGame.getImageRgb(km_a_240(var19, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 32) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#elif DEV_F480
                    Graphics var25 = var20;
                    var6.um_a_167(var25, var14, var24, var23, 0, 0, 0);
                    if (var0 == 52) {
                        RacingGame.getImageRgb(km_a_240(var19, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 31) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#elif DEV_C702
                    var20 = var20;
                    var6.um_a_164(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 31) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.u_ai_w, 0, var17, 0, 0, var17, var18);
//#elif DEV_KURARA
                    var20 = var20;
                    var6.um_a_165(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 54) {
                        RacingGame.getImageRgb(km_a_240(var19, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 33) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#elif DEV_P100
                    var20 = var20;
                    var6.um_a_167(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 54) {
                        RacingGame.getImageRgb(km_a_240(var19, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                    } else if (var0 == 33) {
                        RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#else
                    var20 = var20;
                    var6.um_a_167(var20, var14, var24, var23, 0, 0, 0);
                    if (var0 == 50) {
                        RacingGame.getImageRgb(km_a_240(var19, 1610612736), RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#endif
                    } else {
//#if DEV_GTM8800 || DEV_KM900
                        RacingGame.getImageRgb(var19, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_C702
                        RacingGame.getImageRgb(var19, RacingGame.u_ai_w, 0, var17, 0, 0, var17, var18);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
//#else
                        RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#endif
                    }

//#if DEV_F480 || DEV_S8000
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    int[] var26 = new int[var17 * var18];
//#else
                    int[] var25 = new int[var17 * var18];
//#endif
                    var12[var9] = new Image[var3];

//#if DEV_F480 || DEV_S8000
                    for (int var27 = 0; var27 < var3; var27++) {
                        int var28 = ((var16 = var27 + 1) << DeviceConfig.fixedPointShift) / var3;
                        int var29 = GameEngine.fixedToInt(var17 * var28);
                        int var30 = GameEngine.fixedToInt(var18 * var28);
//#else
                    for (int var26 = 0; var26 < var3; var26++) {
                        int var27 = ((var16 = var26 + 1) << DeviceConfig.fixedPointShift) / var3;
                        int var28 = GameEngine.fixedToInt(var17 * var27);
                        int var29 = GameEngine.fixedToInt(var18 * var27);
                        if (var28 < 1) {
                            var28 = 1;
                        }

//#endif
                        if (var29 < 1) {
                            var29 = 1;
                        }

//#if DEV_F480 || DEV_S8000
                        if (var30 < 1) {
                            var30 = 1;
                        }
//#else
                        var11[var26 << 2] = (short)var28;
                        var11[(var26 << 2) + 1] = (short)var29;
                        var11[(var26 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var27);
                        var11[(var26 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var27);
//#endif

//#if DEV_F480 || DEV_S8000
                        var11[var27 << 2] = (short)var29;
                        var11[(var27 << 2) + 1] = (short)var30;
                        var11[(var27 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var28);
                        var11[(var27 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var28);

                        for (int var31 = 0; var31 < var30; var31++) {
                            for (int var32 = 0; var32 < var29; var32++) {
                                var15 = ((var16 = var32 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var17 >> 1);
                                int var33;
                                var16 = ((var33 = var31 - (var30 >> 1)) << DeviceConfig.fixedPointShift) / var28 + (var18 >> 1);
//#else
                        for (int var30 = 0; var30 < var29; var30++) {
                            for (int var31 = 0; var31 < var28; var31++) {
                                var15 = ((var14 = var31 - (var28 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var17 >> 1);
                                int var32;
                                var16 = ((var32 = var30 - (var29 >> 1)) << DeviceConfig.fixedPointShift) / var27 + (var18 >> 1);
//#endif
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

//#if DEV_GTM8800 || DEV_KM900
                                if (((var15 = RacingGame.k_ai_aU[var15 + var16 * var17]) & 16777215) == var21) {
//#elif DEV_C702
                                if (((var15 = RacingGame.u_ai_w[var15 + var16 * var17]) & 16777215) == var21) {
//#else
                                if (((var15 = RacingGame.u_ai_r[var15 + var16 * var17]) & 16777215) == var21) {
//#endif
                                    var15 = 16711935;
                                }

//#if DEV_F480 || DEV_S8000
                                var26[var32 + var31 * var29] = var15;
//#else
                                var25[var31 + var30 * var28] = var15;
//#endif
                            }
                        }

//#if DEV_F480 || DEV_S8000
                        var12[var9][var27] = Image.createRGBImage(var26, var29, var30, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
//#elif DEV_C702
                        var12[var9][var26] = Image.createRGBImage(var25, var28, var29, true);
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
//#else
                        var12[var9][var26] = Image.createRGBImage(var25, var28, var29, true);
//#endif
                    }

                    km_a_191(km_a_149(var0, var1, false, ((var4) != 0)), var10);
                    if (var2 != null) {
                        break;
                    }
                }
            }
        } else {
//#if DEV_F480 || DEV_S8000
            boolean var34 = var5;
            boolean var35 = (var4 != 0);
//#else
            boolean var33 = var5;
            boolean var34 = (var4 != 0);
//#endif
            var2 = var2;
            var1 = var1;
            var0 = var0;
//#if DEV_F480 || DEV_S8000
            KCls_v var36;
            if ((var36 = km_a_188(km_a_149(var0, var1, false, var35))) == null) {
                var36 = new KCls_v(var34);
//#else
            KCls_v var35;
            if ((var35 = km_a_188(km_a_149(var0, var1, false, var34))) == null) {
                var35 = new KCls_v(var33);
//#endif
            }

//#if DEV_GTM8800 || DEV_KM900
            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.k_aok_c[var0];
//#elif DEV_S8000
            AnimatedSprite var37;
            if (var35) {
                var37 = RacingGame.u_aol_b[var0];
//#elif DEV_F480
            AnimatedSprite var37;
            if (var35) {
                var37 = RacingGame.u_aoj_b[var0];
//#elif CFG_screenHeight_360
            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.u_aoj_b[var0];
//#else
            AnimatedSprite var36;
            if (var34) {
                var36 = RacingGame.u_aoi_b[var0];
//#endif
            } else {
//#if DEV_F480 || DEV_S8000
                var37 = RacingGame.menuSprites[var0];
//#else
                var36 = RacingGame.menuSprites[var0];
//#endif
            }

//#if DEV_F480 || DEV_S8000
            int var38 = 0;
            if (var37.u_ab_g != null) {
//#else
            int var37 = 0;
            if (var36.u_ab_g != null) {
//#endif
                if (var2 == null) {
//#if DEV_KM900
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_184(var35, var0, var38, var34);
//#elif DEV_GTM8800
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_188(var35, var0, var38, var34);
//#elif DEV_S8000
                    for (int var39 = 0; var39 < var37.paletteCount; var39++) {
                        var38 = um_a_186(var36, var0, var39, var35);
//#elif DEV_F480
                    for (int var39 = 0; var39 < var37.paletteCount; var39++) {
                        var38 = um_a_188(var36, var0, var39, var35);
//#elif DEV_C702
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_183(var35, var0, var38, var34);
//#elif DEV_KURARA
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_185(var35, var0, var38, var34);
//#elif DEV_P100
                    for (int var38 = 0; var38 < var36.paletteCount; var38++) {
                        var37 = um_a_187(var35, var0, var38, var34);
//#else
                    for (int var38 = 0; var38 < var36.u_i_d; var38++) {
                        var37 = um_a_186(var35, var0, var38, var34);
//#endif
                    }
                } else {
//#if DEV_KM900
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_184(var35, var0, var2[var39], var34);
//#elif DEV_GTM8800
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_188(var35, var0, var2[var39], var34);
//#elif DEV_S8000
                    for (int var40 = 0; var40 < var2.length; var40++) {
                        var38 = um_a_186(var36, var0, var2[var40], var35);
//#elif DEV_F480
                    for (int var40 = 0; var40 < var2.length; var40++) {
                        var38 = um_a_188(var36, var0, var2[var40], var35);
//#elif DEV_C702
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_183(var35, var0, var2[var39], var34);
//#elif DEV_KURARA
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_185(var35, var0, var2[var39], var34);
//#elif DEV_P100
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_187(var35, var0, var2[var39], var34);
//#else
                    for (int var39 = 0; var39 < var2.length; var39++) {
                        var37 = um_a_186(var35, var0, var2[var39], var34);
//#endif
                    }
                }
            }

//#if DEV_KM900 || DEV_KURARA
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_210(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
//#elif DEV_GTM8800
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_214(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
//#elif DEV_S8000
            int var41 = 0;
            int[] var42 = new int[4];
            var37.um_a_211(var42, var1, 0, 0, 0);
            int var43 = var42[0];
            int var44 = var42[1];
            int var45 = var42[2] - var42[0];
            int var46 = var42[3] - var42[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
//#elif DEV_F480
            int var41 = 0;
            int[] var42 = new int[4];
            var37.um_a_214(var42, var1, 0, 0, 0);
            int var43 = var42[0];
            int var44 = var42[1];
            int var45 = var42[2] - var42[0];
            int var46 = var42[3] - var42[1];
            if (DeviceConfig.useExplicitGc) {
                System.gc();
//#elif DEV_C702
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_205(var41, var1, 0, 0, 0);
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
//#elif DEV_P100
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_212(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
//#else
            boolean var40 = false;
            int[] var41 = new int[4];
            var36.um_a_209(var41, var1, 0, 0, 0);
            int var42 = var41[0];
            int var43 = var41[1];
            int var44 = var41[2] - var41[0];
            int var45 = var41[3] - var41[1];
            var41 = new int[var44 * var45];

            for (int var46 = 0; var46 < var41.length; var46++) {
                var41[var46] = var37;
//#endif
            }

//#if DEV_F480 || DEV_S8000
            var42 = new int[var45 * var46];
//#elif CFG_screenHeight_360
            byte var47 = var36.u_ab_c[var1];
            int var48 = var36.u_as_c[var1];
//#else
            byte var47 = var36.u_ab_c[var1];
            int var48 = var36.u_as_a[var1];
//#endif

//#if DEV_KM900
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
                        int var60 = var58.um_b_243(var4);
                        var4 = var58.um_c_280(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.k_ai_aU.length) {
//#elif DEV_GTM8800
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
                        int var60 = var58.um_b_244(var4);
                        var4 = var58.um_c_282(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.k_ai_aU.length) {
//#elif DEV_S8000
            for (int var47 = 0; var47 < var42.length; var47++) {
                var42[var47] = var38;
            }

            byte var48 = var37.u_ab_c[var1];
            int var49 = var37.u_as_c[var1];

            for (int var50 = 0; var50 < var48; var50++) {
                int var51 = var37.u_ab_d[var49] & 255;
                if (!DeviceConfig.hasShapeModules || var37.u_ab_h[var51] == 0) {
                    int var52 = var37.u_as_d[var49] - var43;
                    int var53 = var37.u_as_e[var49] - var44;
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
                        int var61 = var59.um_b_243(var41);
                        var4 = var59.um_c_279(var41);
                        byte[] var62 = var59.u_ab_g;
                        int var63 = 0;
                        if ((var51 = var61 * var4) > RacingGame.u_ai_r.length) {
//#elif DEV_F480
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
                        int var61 = var59.um_b_242(var41);
                        var4 = var59.um_c_279(var41);
                        byte[] var62 = var59.u_ab_g;
                        int var63 = 0;
                        if ((var51 = var61 * var4) > RacingGame.u_ai_r.length) {
//#elif DEV_C702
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
                        int var60 = var58.um_b_223(var4);
                        var4 = var58.um_c_258(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_w.length) {
//#elif DEV_KURARA
            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d[var48] & 255;
                if (!DeviceConfig.hasShapeModules || var36.u_ab_h[var50] == 0) {
                    int var51 = var36.u_as_d[var48] - var42;
                    int var52 = var36.u_as_e[var48] - var43;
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
                        int var60 = var58.um_b_240(var4);
                        var4 = var58.um_c_277(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
//#elif DEV_P100
            for (int var49 = 0; var49 < var47; var49++) {
                int var50 = var36.u_ab_d[var48] & 255;
                if (!DeviceConfig.hasShapeModules || var36.u_ab_h[var50] == 0) {
                    int var51 = var36.u_as_d[var48] - var42;
                    int var52 = var36.u_as_e[var48] - var43;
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
                        int var60 = var58.um_b_241(var4);
                        var4 = var58.um_c_278(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
//#else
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
                        int var60 = var58.um_b_227(var4);
                        var4 = var58.um_c_262(var4);
                        byte[] var61 = var58.u_ab_g;
                        int var62 = 0;
                        int var63;
                        if ((var63 = var60 * var4) > RacingGame.u_ai_r.length) {
//#endif
                            new StringBuffer()
                                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
//#if DEV_F480 || DEV_S8000
                                .append(var61)
//#else
                                .append(var60)
//#endif
                                .append(" x ")
                                .append(var4)
                                .append(" = ")
//#if DEV_F480 || DEV_S8000
                                .append(var51)
//#else
                                .append(var63)
//#endif
                                .append(" > ")
//#if DEV_GTM8800 || DEV_KM900
                                .append(RacingGame.k_ai_aU.length)
//#elif DEV_C702
                                .append(RacingGame.u_ai_w.length)
//#else
                                .append(RacingGame.u_ai_r.length)
//#endif
                                .append(") !!!");
                        }

//#if DEV_GTM8800 || DEV_KM900
                        int[] var64 = RacingGame.k_ai_aU;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_e;
                                var50 >>= var58.u_i_f;
//#elif DEV_F480 || DEV_S8000
                        int[] var64 = RacingGame.u_ai_r;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var59.u_s_a == 25840) {
                            while (var63 < var51) {
                                int var65;
                                int var66 = (var65 = var62[var60++] & 255) & var59.u_i_e;
                                var65 >>= var59.u_i_f;
//#elif DEV_C702
                        int[] var64 = RacingGame.u_ai_w;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_d;
                                var50 >>= var58.u_i_e;
//#else
                        int[] var64 = RacingGame.u_ai_r;
                        if (DeviceConfig.supportsPixelCodecIndexRun && var58.u_s_a == 25840) {
                            while (var62 < var63) {
                                int var65 = (var50 = var61[var59++] & 255) & var58.u_i_e;
                                var50 >>= var58.u_i_f;
//#endif

//#if DEV_F480 || DEV_S8000
                                while (var65-- >= 0) {
                                    var64[var63++] = var66;
//#else
                                while (var50-- >= 0) {
                                    var64[var62++] = var65;
//#endif
                                }
                            }
//#if DEV_F480 || DEV_S8000
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var59.u_s_a == 10225) {
                            while (var63 < var51) {
                                int var67;
                                if ((var67 = var62[var60++] & 255) > 127) {
                                    int var68 = var62[var60++] & 255;
                                    var67 -= 128;
//#else
                        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var58.u_s_a == 10225) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    int var66 = var61[var59++] & 255;
                                    var50 -= 128;
//#endif

//#if DEV_F480 || DEV_S8000
                                    while (var67-- > 0) {
                                        var64[var63++] = var68;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var66;
//#endif
                                    }
                                } else {
//#if DEV_F480 || DEV_S8000
                                    var64[var63++] = var67;
//#else
                                    var64[var62++] = var50;
//#endif
                                }
                            }
//#if DEV_F480 || DEV_S8000
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var59.u_s_a == 22258) {
                            while (var63 < var51) {
                                int var69;
                                if ((var69 = var62[var60++] & 255) > 127) {
                                    var69 -= 128;
//#else
                        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var58.u_s_a == 22258) {
                            while (var62 < var63) {
                                if ((var50 = var61[var59++] & 255) > 127) {
                                    var50 -= 128;
//#endif

//#if DEV_F480 || DEV_S8000
                                    while (var69-- > 0) {
                                        var64[var63++] = var62[var60++] & 255;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var61[var59++] & 255;
//#endif
                                    }
                                } else {
//#if DEV_F480 || DEV_S8000
                                    int var70 = var62[var60++] & 255;
//#else
                                    int var67 = var61[var59++] & 255;
//#endif

//#if DEV_F480 || DEV_S8000
                                    while (var69-- > 0) {
                                        var64[var63++] = var70;
//#else
                                    while (var50-- > 0) {
                                        var64[var62++] = var67;
//#endif
                                    }
                                }
                            }
//#if DEV_F480 || DEV_S8000
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && var59.u_s_a == 5632) {
                            while (var63 < var51) {
                                byte var71 = var62[var60++];
                                var64[var63++] = var71 >> 4 & 15;
                                var64[var63++] = var71 & 15;
//#else
                        } else if (DeviceConfig.supportsPixelCodec4Bpp && var58.u_s_a == 5632) {
                            while (var62 < var63) {
                                byte var68 = var61[var59++];
                                var64[var62++] = var68 >> 4 & 15;
                                var64[var62++] = var68 & 15;
//#endif
                            }
//#if DEV_F480 || DEV_S8000
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && var59.u_s_a == 1024) {
                            while (var63 < var51) {
                                byte var72 = var62[var60++];
                                var64[var63++] = var72 >> 6 & 3;
                                var64[var63++] = var72 >> 4 & 3;
                                var64[var63++] = var72 >> 2 & 3;
                                var64[var63++] = var72 & 3;
//#else
                        } else if (DeviceConfig.supportsPixelCodec2Bpp && var58.u_s_a == 1024) {
                            while (var62 < var63) {
                                byte var69 = var61[var59++];
                                var64[var62++] = var69 >> 6 & 3;
                                var64[var62++] = var69 >> 4 & 3;
                                var64[var62++] = var69 >> 2 & 3;
                                var64[var62++] = var69 & 3;
//#endif
                            }
//#if DEV_F480 || DEV_S8000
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
//#else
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
//#endif
                            }
                        } else {
                            new StringBuffer()
                                .append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ")
//#if DEV_F480 || DEV_S8000
                                .append(var59.u_s_a);
//#else
                                .append(var58.u_s_a);
//#endif
                        }

//#if DEV_KM900
                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_315()] != null && var36.u_aaimage_a[var36.um_e_315()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_315()][var50], RacingGame.k_ai_aU, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#elif DEV_GTM8800
                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_316()] != null && var36.u_aaimage_a[var36.um_e_316()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_316()][var50], RacingGame.k_ai_aU, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#elif DEV_S8000
                        var41 = 1;
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_316()] != null && var37.u_aaimage_a[var37.um_e_316()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_316()][var51], RacingGame.u_ai_r, 0, var55, 0, 0, var55, var56);
                        var41 = 0;
//#elif DEV_F480
                        var41 = 1;
                    } else if (var37.u_aaimage_a != null && var37.u_aaimage_a[var37.um_e_314()] != null && var37.u_aaimage_a[var37.um_e_314()][var51] != null) {
                        RacingGame.getImageRgb(var37.u_aaimage_a[var37.um_e_314()][var51], RacingGame.u_ai_r, 0, var55, 0, 0, var55, var56);
                        var41 = 0;
//#elif DEV_C702
                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_293()] != null && var36.u_aaimage_a[var36.um_e_293()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_293()][var50], RacingGame.u_ai_w, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#elif CFG_screenHeight_360
                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_313()] != null && var36.u_aaimage_a[var36.um_e_313()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_313()][var50], RacingGame.u_ai_r, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#else
                        var40 = true;
                    } else if (var36.u_aaimage_a != null && var36.u_aaimage_a[var36.um_e_297()] != null && var36.u_aaimage_a[var36.um_e_297()][var50] != null) {
                        RacingGame.getImageRgb(var36.u_aaimage_a[var36.um_e_297()][var50], RacingGame.u_ai_r, 0, var54, 0, 0, var54, var55);
                        var40 = false;
//#endif
                    }

//#if DEV_F480 || DEV_S8000
                    int var74 = 0;
                    int var75;
                    byte var76;
                    if (var58b) {
                        var75 = var56 - 1;
                        var58 = -1;
                        var76 = -1;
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
//#if DEV_F480 || DEV_S8000
                        var75 = 0;
                        var58 = (byte)var56;
                        var76 = 1;
//#else
                        var72 = 0;
                        var57 = (byte)var55;
                        var73 = 1;
//#endif
                    }

//#if DEV_GTM8800 || DEV_KM900
                    for (; var72 != var57; var72 += var73) {
                        var55 = (var52 + var72) * var44 + var51;
                        if (!var56) {
                            for (int var74 = var54; var74-- > 0; var55++) {
                                if (var40) {
                                    if (RacingGame.k_ai_aU[var71] != var37) {
                                        var41[var55] = RacingGame.k_ai_aU[var71];
//#elif DEV_F480 || DEV_S8000
                    for (; var75 != var58; var75 += var76) {
                        var56 = (var53 + var75) * var45 + var52;
                        if (!var57) {
                            for (int var77 = var55; var77-- > 0; var56++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_r[var74] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74];
//#elif DEV_C702
                    for (; var72 != var57; var72 += var73) {
                        var55 = (var52 + var72) * var44 + var51;
                        if (!var56) {
                            for (int var74 = var54; var74-- > 0; var55++) {
                                if (var40) {
                                    if (RacingGame.u_ai_w[var71] != var37) {
                                        var41[var55] = RacingGame.u_ai_w[var71];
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
//#if DEV_GTM8800 || DEV_KM900
                                } else if ((RacingGame.k_ai_aU[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.k_ai_aU[var71];
//#elif DEV_F480 || DEV_S8000
                                } else if ((RacingGame.u_ai_r[var74] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74];
//#elif DEV_C702
                                } else if ((RacingGame.u_ai_w[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_w[var71];
//#else
                                } else if ((RacingGame.u_ai_r[var71] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71];
//#endif
                                }

//#if DEV_F480 || DEV_S8000
                                var74++;
//#else
                                var71++;
//#endif
                            }
                        } else {
//#if DEV_F480 || DEV_S8000
                            var74 += var55 - 1;
//#else
                            var71 += var54 - 1;
//#endif

//#if DEV_GTM8800 || DEV_KM900
                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.k_ai_aU[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.k_ai_aU[var71 - var75];
//#elif DEV_F480 || DEV_S8000
                            for (int var78 = 0; var78 < var55; var78++) {
                                if (((var41) != 0)) {
                                    if (RacingGame.u_ai_r[var74 - var78] != var38) {
                                        var42[var56] = RacingGame.u_ai_r[var74 - var78];
//#elif DEV_C702
                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_w[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.u_ai_w[var71 - var75];
//#else
                            for (int var75 = 0; var75 < var54; var75++) {
                                if (var40) {
                                    if (RacingGame.u_ai_r[var71 - var75] != var37) {
                                        var41[var55] = RacingGame.u_ai_r[var71 - var75];
//#endif
                                    }
//#if DEV_GTM8800 || DEV_KM900
                                } else if ((RacingGame.k_ai_aU[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.k_ai_aU[var71 - var75];
//#elif DEV_F480 || DEV_S8000
                                } else if ((RacingGame.u_ai_r[var74 - var78] & 0xFF000000) != 0) {
                                    var42[var56] = RacingGame.u_ai_r[var74 - var78];
//#elif DEV_C702
                                } else if ((RacingGame.u_ai_w[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_w[var71 - var75];
//#else
                                } else if ((RacingGame.u_ai_r[var71 - var75] & 0xFF000000) != 0) {
                                    var41[var55] = RacingGame.u_ai_r[var71 - var75];
//#endif
                                }

//#if DEV_F480 || DEV_S8000
                                var56++;
//#else
                                var55++;
//#endif
                            }

//#if DEV_F480 || DEV_S8000
                            var74++;
//#else
                            var71++;
//#endif
                        }
                    }

//#if DEV_F480 || DEV_S8000
                    var49++;
//#else
                    var48++;
//#endif
                }
            }

//#if DEV_F480 || DEV_S8000
            if (((var41) != 0)) {
                if (var36.k_ab_a == null) {
                    var36.k_ab_a = new byte[var42.length];
//#else
            if (var40) {
                if (var35.k_ab_a == null) {
                    var35.k_ab_a = new byte[var41.length];
//#endif

//#if DEV_F480 || DEV_S8000
                    for (int var79 = 0; var79 < var42.length; var79++) {
                        var36.k_ab_a[var79] = (byte)var42[var79];
//#else
                    for (int var76 = 0; var76 < var41.length; var76++) {
                        var35.k_ab_a[var76] = (byte)var41[var76];
//#endif
                    }
                }

                if (var2 == null) {
//#if DEV_KM900
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_184(var35, var0, var77, var34);
//#elif DEV_GTM8800
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_188(var35, var0, var77, var34);
//#elif DEV_S8000
                    for (int var80 = 0; var80 < var37.paletteCount; var80++) {
                        um_a_186(var36, var0, var80, var35);
//#elif DEV_F480
                    for (int var80 = 0; var80 < var37.paletteCount; var80++) {
                        um_a_188(var36, var0, var80, var35);
//#elif DEV_C702
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_183(var35, var0, var77, var34);
//#elif DEV_KURARA
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_185(var35, var0, var77, var34);
//#elif DEV_P100
                    for (int var77 = 0; var77 < var36.paletteCount; var77++) {
                        um_a_187(var35, var0, var77, var34);
//#else
                    for (int var77 = 0; var77 < var36.u_i_d; var77++) {
                        um_a_186(var35, var0, var77, var34);
//#endif
                    }
                } else {
//#if DEV_KM900
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_184(var35, var0, var2[var78], var34);
//#elif DEV_GTM8800
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_188(var35, var0, var2[var78], var34);
//#elif DEV_S8000
                    for (int var81 = 0; var81 < var2.length; var81++) {
                        um_a_186(var36, var0, var2[var81], var35);
//#elif DEV_F480
                    for (int var81 = 0; var81 < var2.length; var81++) {
                        um_a_188(var36, var0, var2[var81], var35);
//#elif DEV_C702
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_183(var35, var0, var2[var78], var34);
//#elif DEV_KURARA
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_185(var35, var0, var2[var78], var34);
//#elif DEV_P100
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_187(var35, var0, var2[var78], var34);
//#else
                    for (int var78 = 0; var78 < var2.length; var78++) {
                        um_a_186(var35, var0, var2[var78], var34);
//#endif
                    }
                }
            }

//#if DEV_F480 || DEV_S8000
            var36.k_as_a = new short[4];
            var36.k_as_a[0] = (short)var45;
            var36.k_as_a[1] = (short)var46;
            var36.k_as_a[2] = (short)var43;
            var36.k_as_a[3] = (short)var44;
            km_a_191(km_a_149(var0, var1, false, var35), var36);
//#else
            var35.k_as_a = new short[4];
            var35.k_as_a[0] = (short)var44;
            var35.k_as_a[1] = (short)var45;
            var35.k_as_a[2] = (short)var42;
            var35.k_as_a[3] = (short)var43;
            km_a_191(km_a_149(var0, var1, false, var34), var35);
//#endif
        }
    }

//#if DEV_KM900
    public static void um_b_252(int var0, int var1, int var2) {
        boolean var3 = k_z_b;
        boolean var4 = false;
        var2 = var2;
        Object var5 = null;
        var1 = var1;
        var0 = var0;
        KCls_v var6 = new KCls_v(var3);
//#elif DEV_GTM8800
    public static void um_b_253(int var0, int var1, int var2) {
        boolean var3 = k_z_b;
        boolean var4 = false;
        var2 = var2;
        Object var5 = null;
        var1 = var1;
        var0 = var0;
        KCls_v var6 = new KCls_v(var3);
//#elif DEV_S8000
    public static void um_a_78(int var0, int var1) {
        km_c_530(53, 0, null, -1, false, k_z_b);
    }

    public static void um_b_252(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
//#elif DEV_F480
    public static void um_a_78(int var0, int var1) {
        km_c_530(52, 0, null, -1, false, k_z_b);
    }

    public static void um_b_251(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
//#elif DEV_C702
    public static void um_b_232(int var0, int var1, int var2) {
        boolean var3 = k_z_b;
        boolean var4 = false;
        var2 = var2;
        Object var5 = null;
        var1 = var1;
        var0 = var0;
        KCls_v var6 = new KCls_v(var3);
//#elif DEV_KURARA
    public static void um_a_76(int var0, int var1) {
        km_c_530(54, 0, null, -1, false, k_z_b);
    }

    public static void um_b_249(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
//#elif DEV_P100
    public static void um_a_78(int var0, int var1) {
        km_c_530(54, 0, null, -1, false, k_z_b);
    }

    public static void um_b_250(int var0, int var1, int var2) {
        km_c_530(var0, var1, null, var2, false, k_z_b);
    }

    private static void km_c_530(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        KCls_v var6 = new KCls_v(var5);
//#else
    public static void um_b_236(int var0, int var1, int var2) {
        boolean var3 = k_z_b;
        boolean var4 = false;
        var2 = var2;
        Object var5 = null;
        var1 = var1;
        var0 = var0;
        KCls_v var6 = new KCls_v(var3);
//#endif
        AnimatedSprite var7;
//#if DEV_KM900 || DEV_KURARA
        int var8 = (var7 = RacingGame.menuSprites[var0]).um_a_65(var1);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S8000
        int var8 = (var7 = RacingGame.menuSprites[var0]).um_a_67(var1);
//#elif DEV_C702
        int var8 = (var7 = RacingGame.menuSprites[var0]).um_a_66(var1);
//#else
        int var8 = (var7 = RacingGame.menuSprites[var0]).um_a_68(var1);
//#endif
        var6.k_i_a = var8;
        var6.k_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
//#if DEV_KM900
            int var10 = var7.um_d_305(var1, var9);
            um_a_112(var0, var10, null, var2, false, var3);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_301(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_318(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_GTM8800
            int var10 = var7.um_d_307(var1, var9);
            um_a_115(var0, var10, null, var2, false, var3);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_303(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_319(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_S8000
            int var10 = var7.um_d_305(var1, var9);
            um_a_113(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_300(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_319(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_F480
            int var10 = var7.um_d_304(var1, var9);
            um_a_115(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_300(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_317(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_C702
            int var10 = var7.um_d_283(var1, var9);
            um_a_112(var0, var10, null, var2, false, var3);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_76(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_279(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_295(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_KURARA
            int var10 = var7.um_d_303(var1, var9);
            um_a_112(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_298(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_316(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_P100
            int var10 = var7.um_d_303(var1, var9);
            um_a_114(var0, var10, null, var3, false, var5);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_299(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_316(var7.k_as_s[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#else
            int var10 = var7.um_d_287(var1, var9);
            um_a_114(var0, var10, null, var2, false, var3);
            var6.k_as_b[var9 * 5] = (short)var7.um_a_78(var1, var9);
            var6.k_as_b[var9 * 5 + 1] = (short)var7.um_d_283(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 2] = (short)var7.um_e_299(var7.u_as_d[var1] + var9);
            var6.k_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#endif
            var6.k_as_b[var9 * 5 + 4] = (short)var10;
        }

        km_a_191(km_a_149(var0, var1, true, false), var6);
    }

//#if DEV_KM900
    public static void um_a_76(int var0, int var1) {
//#elif DEV_GTM8800
    public static void um_a_78(int var0, int var1) {
//#elif DEV_S8000
    public static void um_b_249(int var0, int var1) {
//#elif DEV_F480
    public static void um_b_248(int var0, int var1) {
//#elif DEV_C702
    public static void um_a_77(int var0, int var1) {
//#elif DEV_KURARA
    public static void um_b_246(int var0, int var1) {
//#elif DEV_P100
    public static void um_b_247(int var0, int var1) {
//#else
    public static void um_a_79(int var0, int var1) {
//#endif
        boolean var2 = false;
        var1 = var1;
        km_b_442(km_a_149(var0, var1, false, false));
    }

//#if DEV_KM900
    public static void um_b_249(int var0, int var1) {
//#elif DEV_GTM8800
    public static void um_b_250(int var0, int var1) {
//#elif DEV_F480 || DEV_S8000
    public static void um_c_285(int var0, int var1) {
//#elif DEV_C702
    public static void um_b_229(int var0, int var1) {
//#elif DEV_KURARA
    public static void um_c_283(int var0, int var1) {
//#elif DEV_P100
    public static void um_c_284(int var0, int var1) {
//#else
    public static void um_b_233(int var0, int var1) {
//#endif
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

//#if DEV_C702 || DEV_KM900 || DEV_KURARA
    public static void um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
//#else
    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6) { int var6 = param6 ? 1 : 0;
//#endif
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
                Image[] var12;
                var6 = (var12 = var7.k_aaimage_a[k_i_b]).length;
                if (var1 > GameEngine.FIXED_ONE) {
                    var1 = GameEngine.FIXED_ONE;
                }

                int var13;
                var6 = (var13 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                short[] var14 = var11.k_as_a;
                var2 = var10 + var14[var6 + 2];
                var3 = var9 + var14[var6 + 3];
                Image var15;
//#if DEV_KM900
                GameEngine.um_a_173(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
//#else
                GameEngine.drawRegion(var15 = var12[var13], 0, 0, var15.getWidth(), var15.getHeight(), AnimatedSprite.u_ai_c[var8], var2, var3, 20);
//#endif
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
//#if DEV_C702 || DEV_KM900 || DEV_KURARA
        um_a_95(var0, var16, var2, var3, var4, var10.k_as_b[var14 * 5 + 3] ^ var5, var8);
//#elif DEV_F480 || DEV_GTM8800
        um_a_98(var0, var16, var2, var3, var4, var10.k_as_b[var14 * 5 + 3] ^ var5, var8);
//#else
        um_a_97(var0, var16, var2, var3, var4, var10.k_as_b[var14 * 5 + 3] ^ var5, var8);
//#endif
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
//#if DEV_KM900

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        KCls_v var10 = km_a_188(km_a_149(53, var1, true, false));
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
        um_a_95(53, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
//#elif DEV_F480 || DEV_GTM8800

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        KCls_v var10 = km_a_188(km_a_149(55, var1, true, false));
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
        um_a_98(55, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
//#elif DEV_S8000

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
//#elif DEV_C702
//#elif DEV_KURARA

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
        um_a_95(57, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
//#elif DEV_P100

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
//#else

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        KCls_v var10 = km_a_188(km_a_149(53, var1, true, false));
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
        um_a_97(53, var12, var4, var5, var6, var10.k_as_b[var11 * 5 + 3] ^ var7, false);
    }
//#endif
}

//#endif