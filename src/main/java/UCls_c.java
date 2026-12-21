//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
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
//#if DEV_GS290 || DEV_KM900 || DEV_KP500
//#else
    private static boolean u_z_c;
//#endif
    private static int u_i_d;

    private UCls_c(boolean var0) {
        this.u_z_a = var0;
    }

//#if DEV_S40V6C300 || DEV_S8000
    public static void um_a_188(boolean var0) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
    public static void um_a_186(boolean var0) {
//#elif CFG_screenHeight_304
    public static void um_a_183(boolean var0) {
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_190(boolean var0) {
//#elif DEV_C702
    public static void um_a_185(boolean var0) {
//#elif DEV_P100
    public static void um_a_189(boolean var0) {
//#elif DEV_X1
    public static void um_a_191(boolean var0) {
//#else
    public static void um_a_187(boolean var0) {
//#endif
        if (u_hashtable_a != null) {
//#if CFG_screenWidth_320
            um_a_142(null, 3);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
            um_a_137(null, 3);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
            um_a_138(null, 3);
//#elif DEV_GTM8800
            um_a_140(null, 3);
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
            um_a_139(null, 3);
//#elif DEV_X1
            um_a_143(null, 3);
//#else
            um_a_141(null, 3);
//#endif
        } else {
            u_hashtable_a = new Hashtable();
            u_z_b = false;
//#if CFG_screenWidth_320
        }
    }

    private static void um_a_143(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_142(null, 0);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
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
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
        }
    }

    private static void um_a_139(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_138(null, 0);
//#elif DEV_GTM8800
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
//#elif DEV_SGHI900
        }
    }

    public static void um_a_63() {
        if (u_hashtable_a == null) {
            um_a_139(null, 0);
        } else {
            u_hashtable_a.clear();
            u_hashtable_a = null;
        }
    }

    private static void um_a_140(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_139(null, 0);
//#elif DEV_C702 || DEV_KURARA
        }
    }

    private static void um_a_140(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_139(null, 0);
//#elif DEV_P100
        }
    }

    private static void um_a_142(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
//#elif DEV_X1
        }
    }

    private static void um_a_144(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_143(null, 0);
//#else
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

    private static void um_a_142(Integer var0, UCls_c var1) {
        if (u_hashtable_a == null) {
            um_a_141(null, 0);
//#endif
        } else if (var1 == null) {
//#if CFG_screenWidth_320
            um_a_142(var0, 1);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
            um_a_137(var0, 1);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
            um_a_138(var0, 1);
//#elif DEV_GTM8800
            um_a_140(var0, 1);
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
            um_a_139(var0, 1);
//#elif DEV_X1
            um_a_143(var0, 1);
//#else
            um_a_141(var0, 1);
//#endif
        } else {
            if (u_hashtable_a.put(var0, var1) != null) {
//#if CFG_screenWidth_320
                um_a_142(var0, 2);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
                um_a_137(var0, 2);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
                um_a_138(var0, 2);
//#elif DEV_GTM8800
                um_a_140(var0, 2);
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
                um_a_139(var0, 2);
//#elif DEV_X1
                um_a_143(var0, 2);
//#else
                um_a_141(var0, 2);
//#endif
            }
        }
    }

//#if CFG_screenWidth_320
    private static UCls_c um_a_140(Integer var0) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
    private static UCls_c um_a_135(Integer var0) {
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
    private static UCls_c um_a_136(Integer var0) {
//#elif DEV_GTM8800
    private static UCls_c um_a_138(Integer var0) {
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
    private static UCls_c um_a_137(Integer var0) {
//#elif DEV_X1
    private static UCls_c um_a_141(Integer var0) {
//#else
    private static UCls_c um_a_139(Integer var0) {
//#endif
        if (u_hashtable_a == null) {
//#if CFG_screenWidth_320
            um_a_142(null, 0);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
            um_a_137(null, 0);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
            um_a_138(null, 0);
//#elif DEV_GTM8800
            um_a_140(null, 0);
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
            um_a_139(null, 0);
//#elif DEV_X1
            um_a_143(null, 0);
//#else
            um_a_141(null, 0);
//#endif
            return null;
        } else {
            return (UCls_c)u_hashtable_a.get(var0);
        }
    }

//#if DEV_S40V6C300
    private static UCls_c um_b_249(Integer var0) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    private static UCls_c um_b_262(Integer var0) {
//#elif DEV_KE970
    private static UCls_c um_b_243(Integer var0) {
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    private static UCls_c um_b_265(Integer var0) {
//#elif DEV_KS360
    private static UCls_c um_b_244(Integer var0) {
//#elif DEV_GTM8800
    private static UCls_c um_b_267(Integer var0) {
//#elif DEV_SGHI900
    private static UCls_c um_b_261(Integer var0) {
//#elif DEV_F480
    private static UCls_c um_b_264(Integer var0) {
//#elif DEV_C702
    private static UCls_c um_b_245(Integer var0) {
//#elif DEV_P100
    private static UCls_c um_b_263(Integer var0) {
//#else
    private static UCls_c um_b_247(Integer var0) {
//#endif
        if (u_hashtable_a == null) {
//#if CFG_screenWidth_320
            um_a_142(null, 0);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
            um_a_137(null, 0);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
            um_a_138(null, 0);
//#elif DEV_GTM8800
            um_a_140(null, 0);
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
            um_a_139(null, 0);
//#elif DEV_X1
            um_a_143(null, 0);
//#else
            um_a_141(null, 0);
//#endif
            return null;
        } else {
            return (UCls_c)u_hashtable_a.remove(var0);
        }
    }

//#if DEV_P100 || DEV_S40V6C300
    private static Integer um_a_111(int var0, int var1, boolean var2, boolean var3) {
//#elif DEV_KE970
    private static Integer um_a_108(int var0, int var1, boolean var2, boolean var3) {
//#elif DEV_KS360
    private static Integer um_a_106(int var0, int var1, boolean var2, boolean var3) {
//#elif DEV_F480 || DEV_GTM8800
    private static Integer um_a_112(int var0, int var1, boolean var2, boolean var3) {
//#elif DEV_S8000 || DEV_SGHI900
    private static Integer um_a_110(int var0, int var1, boolean var2, boolean var3) {
//#elif DEV_X1
    private static Integer um_a_115(int var0, int var1, boolean var2, boolean var3) {
//#else
    private static Integer um_a_109(int var0, int var1, boolean var2, boolean var3) {
//#endif
        var0 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var0);
    }

//#if CFG_screenWidth_320
    private static void um_a_142(Integer var0, int var1) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
    private static void um_a_137(Integer var0, int var1) {
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
    private static void um_a_138(Integer var0, int var1) {
//#elif DEV_GTM8800
    private static void um_a_140(Integer var0, int var1) {
//#elif DEV_C702 || DEV_KURARA || DEV_SGHI900
    private static void um_a_139(Integer var0, int var1) {
//#elif DEV_X1
    private static void um_a_143(Integer var0, int var1) {
//#else
    private static void um_a_141(Integer var0, int var1) {
//#endif
        if (var0 != null) {
        }
    }

//#if DEV_F480 || DEV_GTM8800 || DEV_S40V6C300
    private static int um_a_134(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    private static int um_a_131(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif CFG_screenHeight_304
    private static int um_a_130(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_S8000
    private static int um_a_132(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#elif DEV_X1
    private static int um_a_137(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#else
    private static int um_a_133(UCls_c var0, int var1, int var2, boolean param3) { int var3 = param3 ? 1 : 0;
//#endif
        AnimatedSprite var4;
        if (((var3) != 0)) {
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
            var4 = RacingGame.k_aok_c[var1];
//#elif DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
            var4 = RacingGame.u_aoj_b[var1];
//#elif CFG_screenHeight_480
            var4 = RacingGame.u_aol_b[var1];
//#else
            var4 = RacingGame.u_aoi_b[var1];
//#endif
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.u_aai_a == null) {
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S40V5600KB || DEV_S8000 || DEV_SGHI900 || DEV_X1
            var0.u_aai_a = new int[var4.paletteCount][];
//#elif DEV_KS360 || DEV_S40V6C300
            var0.u_aai_a = new int[var4.u_i_d][];
//#else
            var0.u_aai_a = new int[var4.u_i_c][];
//#endif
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

//#if DEV_S40V6C300
    private static void um_b_245(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    private static void um_b_258(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_KE970
    private static void um_b_239(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    private static void um_b_261(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_KS360
    private static void um_b_240(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_GTM8800
    private static void um_b_263(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_SGHI900
    private static void um_b_257(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_F480
    private static void um_b_260(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_C702
    private static void um_b_241(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#elif DEV_P100
    private static void um_b_259(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#else
    private static void um_b_243(int var0, int var1, int[] var2, boolean var3, boolean var4) {
//#endif
        UCls_c var5;
//#if DEV_S40V6C300
        if ((var5 = um_a_140(um_a_111(var0, var1, false, var3))) == null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        if ((var5 = um_a_135(um_a_109(var0, var1, false, var3))) == null) {
//#elif DEV_KE970
        if ((var5 = um_a_136(um_a_108(var0, var1, false, var3))) == null) {
//#elif DEV_KS360
        if ((var5 = um_a_136(um_a_106(var0, var1, false, var3))) == null) {
//#elif DEV_GTM8800
        if ((var5 = um_a_138(um_a_112(var0, var1, false, var3))) == null) {
//#elif DEV_SGHI900
        if ((var5 = um_a_137(um_a_110(var0, var1, false, var3))) == null) {
//#elif DEV_S8000
        if ((var5 = um_a_136(um_a_110(var0, var1, false, var3))) == null) {
//#elif DEV_F480
        if ((var5 = um_a_140(um_a_112(var0, var1, false, var3))) == null) {
//#elif DEV_C702 || DEV_KURARA
        if ((var5 = um_a_137(um_a_109(var0, var1, false, var3))) == null) {
//#elif DEV_P100
        if ((var5 = um_a_139(um_a_111(var0, var1, false, var3))) == null) {
//#elif DEV_X1
        if ((var5 = um_a_141(um_a_115(var0, var1, false, var3))) == null) {
//#else
        if ((var5 = um_a_139(um_a_109(var0, var1, false, var3))) == null) {
//#endif
            (var5 = new UCls_c(var4)).u_i_a = -1;
        }

        AnimatedSprite var6;
        if (var3) {
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
            var6 = RacingGame.k_aok_c[var0];
//#elif DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
            var6 = RacingGame.u_aoj_b[var0];
//#elif CFG_screenHeight_480
            var6 = RacingGame.u_aol_b[var0];
//#else
            var6 = RacingGame.u_aoi_b[var0];
//#endif
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (var6.u_ab_g != null) {
            if (var2 == null) {
//#if DEV_P100 || DEV_S40V5600KB || DEV_SGHI900
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_133(var5, var0, var8, var3);
//#elif DEV_S40V6C300
                for (int var8 = 0; var8 < var6.u_i_d; var8++) {
                    var7 = um_a_134(var5, var0, var8, var3);
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_131(var5, var0, var8, var3);
//#elif DEV_KE970
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_130(var5, var0, var8, var3);
//#elif DEV_KS360
                for (int var8 = 0; var8 < var6.u_i_d; var8++) {
                    var7 = um_a_130(var5, var0, var8, var3);
//#elif DEV_F480 || DEV_GTM8800
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_134(var5, var0, var8, var3);
//#elif DEV_S8000
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_132(var5, var0, var8, var3);
//#elif DEV_X1
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = um_a_137(var5, var0, var8, var3);
//#else
                for (int var8 = 0; var8 < var6.u_i_c; var8++) {
                    var7 = um_a_133(var5, var0, var8, var3);
//#endif
                }
            } else {
                for (int var9 = 0; var9 < var2.length; var9++) {
//#if DEV_F480 || DEV_GTM8800 || DEV_S40V6C300
                    var7 = um_a_134(var5, var0, var2[var9], var3);
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                    var7 = um_a_131(var5, var0, var2[var9], var3);
//#elif CFG_screenHeight_304
                    var7 = um_a_130(var5, var0, var2[var9], var3);
//#elif DEV_S8000
                    var7 = um_a_132(var5, var0, var2[var9], var3);
//#elif DEV_X1
                    var7 = um_a_137(var5, var0, var2[var9], var3);
//#else
                    var7 = um_a_133(var5, var0, var2[var9], var3);
//#endif
                }
            }
        }

        int var10 = 0;
        int[] var11 = new int[4];
//#if DEV_S40V6C300
        var6.um_a_209(var11, var1, 0, 0, 0);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_SGHI900
        var6.um_a_210(var11, var1, 0, 0, 0);
//#elif DEV_KE970
        var6.um_a_203(var11, var1, 0, 0, 0);
//#elif DEV_KS360
        var6.um_a_204(var11, var1, 0, 0, 0);
//#elif DEV_F480 || DEV_GTM8800 || DEV_X1
        var6.um_a_214(var11, var1, 0, 0, 0);
//#elif DEV_S8000
        var6.um_a_211(var11, var1, 0, 0, 0);
//#elif DEV_C702
        var6.um_a_205(var11, var1, 0, 0, 0);
//#elif DEV_P100
        var6.um_a_212(var11, var1, 0, 0, 0);
//#else
        var6.um_a_207(var11, var1, 0, 0, 0);
//#endif
        int var12 = var11[0];
        int var13 = var11[1];
        int var14 = var11[2] - var11[0];
        int var15 = var11[3] - var11[1];
//#if DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_SGHI900
//#else
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

//#endif
        var11 = new int[var14 * var15];

        for (int var16 = 0; var16 < var11.length; var16++) {
            var11[var16] = var7;
        }

        byte var17 = var6.u_ab_c[var1];
//#if CFG_useShortModuleDimensions
        int var18 = var6.u_as_c[var1];
//#else
        int var18 = var6.u_as_a[var1];
//#endif

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = var6.u_ab_d[var18] & 255;
            if (!DeviceConfig.hasShapeModules || var6.u_ab_h[var20] == 0) {
//#if CFG_useShortModuleDimensions
                int var21 = var6.u_as_d[var18] - var12;
                int var22 = var6.u_as_e[var18] - var13;
//#else
                int var21 = var6.u_as_b[var18] - var12;
                int var22 = var6.u_as_c[var18] - var13;
//#endif
                int var23 = var6.u_ab_e[var18];
//#if CFG_useShortModuleDimensions
                short var24;
                short var25;
                if (DeviceConfig.useShortModuleDimensions) {
                    var24 = var6.u_as_a[var20];
                    var25 = var6.u_as_b[var20];
                } else {
                    var24 = var6.u_ab_a[var20];
                    var25 = var6.u_ab_b[var20];
                }

//#else
                byte var24 = var6.u_ab_a[var20];
                byte var25 = var6.u_ab_b[var20];
//#endif
                boolean var26 = (var23 & 1) != 0;
                int var27 = (var23 & 2);
                if (var6.u_ab_g != null) {
                    var23 = var20;
                    AnimatedSprite var28 = var6;
                    int var29 = var23;
                    var10 = var6.u_ai_b[var29];
//#if DEV_S40V6C300
                    var29 = var28.um_b_227(var23);
                    var23 = var28.um_c_262(var23);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
                    var29 = var28.um_b_240(var23);
                    var23 = var28.um_c_277(var23);
//#elif DEV_KE970
                    var29 = var28.um_b_221(var23);
                    var23 = var28.um_c_256(var23);
//#elif DEV_KM900
                    var29 = var28.um_b_243(var23);
                    var23 = var28.um_c_280(var23);
//#elif DEV_KS360
                    var29 = var28.um_b_221(var23);
                    var23 = var28.um_c_257(var23);
//#elif DEV_GTM8800
                    var29 = var28.um_b_244(var23);
                    var23 = var28.um_c_282(var23);
//#elif DEV_SGHI900
                    var29 = var28.um_b_237(var23);
                    var23 = var28.um_c_276(var23);
//#elif CFG_screenHeight_480
                    var29 = var28.um_b_243(var23);
                    var23 = var28.um_c_279(var23);
//#elif DEV_F480
                    var29 = var28.um_b_242(var23);
                    var23 = var28.um_c_279(var23);
//#elif DEV_C702
                    var29 = var28.um_b_223(var23);
                    var23 = var28.um_c_258(var23);
//#elif DEV_P100
                    var29 = var28.um_b_241(var23);
                    var23 = var28.um_c_278(var23);
//#else
                    var29 = var28.um_b_224(var23);
                    var23 = var28.um_c_260(var23);
//#endif
                    byte[] var30 = var28.u_ab_g;
                    int var31 = 0;
                    int var32;
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                    if ((var32 = var29 * var23) > RacingGame.k_ai_aU.length) {
//#elif CFG_hasModuleRemapTables
                    if ((var32 = var29 * var23) > RacingGame.u_ai_w.length) {
//#else
                    if ((var32 = var29 * var23) > RacingGame.u_ai_r.length) {
//#endif
                        new StringBuffer()
                            .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                            .append(var29)
                            .append(" x ")
                            .append(var23)
                            .append(" = ")
                            .append(var32)
                            .append(" > ")
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                            .append(RacingGame.k_ai_aU.length)
//#elif CFG_hasModuleRemapTables
                            .append(RacingGame.u_ai_w.length)
//#else
                            .append(RacingGame.u_ai_r.length)
//#endif
                            .append(") !!!");
                    }

//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                    int[] var33 = RacingGame.k_ai_aU;
//#elif CFG_hasModuleRemapTables
                    int[] var33 = RacingGame.u_ai_w;
//#else
                    int[] var33 = RacingGame.u_ai_r;
//#endif
                    if (DeviceConfig.supportsPixelCodecIndexRun && var28.u_s_a == 25840) {
                        while (var31 < var32) {
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                            int var34 = (var29 = var30[var10++] & 255) & var28.u_i_e;
                            var29 >>= var28.u_i_f;
//#else
                            int var34 = (var29 = var30[var10++] & 255) & var28.u_i_d;
                            var29 >>= var28.u_i_e;
//#endif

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
//#if DEV_S40V6C300
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_297()] != null && var6.u_aaimage_a[var6.um_e_297()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_297()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#elif DEV_GS290 || DEV_KP500
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_312()] != null && var6.u_aaimage_a[var6.um_e_312()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_312()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
//#elif DEV_KE970
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_291()] != null && var6.u_aaimage_a[var6.um_e_291()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_291()][var20], RacingGame.u_ai_w, 0, var24, 0, 0, var24, var25);
//#elif DEV_KM900
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_315()] != null && var6.u_aaimage_a[var6.um_e_315()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_315()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
//#elif DEV_KS360
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_292()] != null && var6.u_aaimage_a[var6.um_e_292()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_292()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#elif DEV_GTM8800
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_316()] != null && var6.u_aaimage_a[var6.um_e_316()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_316()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
//#elif DEV_SGHI900
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_311()] != null && var6.u_aaimage_a[var6.um_e_311()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_311()][var20], RacingGame.k_ai_aU, 0, var24, 0, 0, var24, var25);
//#elif CFG_screenHeight_480
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_316()] != null && var6.u_aaimage_a[var6.um_e_316()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_316()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#elif DEV_F480
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_314()] != null && var6.u_aaimage_a[var6.um_e_314()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_314()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#elif DEV_C702
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_293()] != null && var6.u_aaimage_a[var6.um_e_293()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_293()][var20], RacingGame.u_ai_w, 0, var24, 0, 0, var24, var25);
//#elif CFG_screenHeight_360
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_313()] != null && var6.u_aaimage_a[var6.um_e_313()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_313()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#else
                } else if (var6.u_aaimage_a != null && var6.u_aaimage_a[var6.um_e_295()] != null && var6.u_aaimage_a[var6.um_e_295()][var20] != null) {
                    RacingGame.getImageRgb(var6.u_aaimage_a[var6.um_e_295()][var20], RacingGame.u_ai_r, 0, var24, 0, 0, var24, var25);
//#endif
                    var10 = 0;
//#if DEV_S40V6C300
                    var5.u_i_a = var6.um_e_297();
//#elif DEV_GS290 || DEV_KP500
                    var5.u_i_a = var6.um_e_312();
//#elif DEV_KE970
                    var5.u_i_a = var6.um_e_291();
//#elif DEV_KM900
                    var5.u_i_a = var6.um_e_315();
//#elif DEV_KS360
                    var5.u_i_a = var6.um_e_292();
//#elif DEV_GTM8800 || DEV_S8000 || DEV_X1
                    var5.u_i_a = var6.um_e_316();
//#elif DEV_SGHI900
                    var5.u_i_a = var6.um_e_311();
//#elif DEV_F480
                    var5.u_i_a = var6.um_e_314();
//#elif DEV_C702
                    var5.u_i_a = var6.um_e_293();
//#elif CFG_screenHeight_360
                    var5.u_i_a = var6.um_e_313();
//#else
                    var5.u_i_a = var6.um_e_295();
//#endif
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
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                                if (RacingGame.k_ai_aU[var23] != var7) {
                                    var11[var20] = RacingGame.k_ai_aU[var23];
//#elif CFG_hasModuleRemapTables
                                if (RacingGame.u_ai_w[var23] != var7) {
                                    var11[var20] = RacingGame.u_ai_w[var23];
//#else
                                if (RacingGame.u_ai_r[var23] != var7) {
                                    var11[var20] = RacingGame.u_ai_r[var23];
//#endif
                                }
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                            } else if ((RacingGame.k_ai_aU[var23] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.k_ai_aU[var23];
//#elif CFG_hasModuleRemapTables
                            } else if ((RacingGame.u_ai_w[var23] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_w[var23];
//#else
                            } else if ((RacingGame.u_ai_r[var23] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_r[var23];
//#endif
                            }

                            var23++;
                        }
                    } else {
                        var23 += var24 - 1;

                        for (int var42 = 0; var42 < var24; var42++) {
                            if (((var10) != 0)) {
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                                if (RacingGame.k_ai_aU[var23 - var42] != var7) {
                                    var11[var20] = RacingGame.k_ai_aU[var23 - var42];
//#elif CFG_hasModuleRemapTables
                                if (RacingGame.u_ai_w[var23 - var42] != var7) {
                                    var11[var20] = RacingGame.u_ai_w[var23 - var42];
//#else
                                if (RacingGame.u_ai_r[var23 - var42] != var7) {
                                    var11[var20] = RacingGame.u_ai_r[var23 - var42];
//#endif
                                }
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                            } else if ((RacingGame.k_ai_aU[var23 - var42] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.k_ai_aU[var23 - var42];
//#elif CFG_hasModuleRemapTables
                            } else if ((RacingGame.u_ai_w[var23 - var42] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_w[var23 - var42];
//#else
                            } else if ((RacingGame.u_ai_r[var23 - var42] & 0xFF000000) != 0) {
                                var11[var20] = RacingGame.u_ai_r[var23 - var42];
//#endif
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
//#if DEV_P100 || DEV_S40V5600KB || DEV_SGHI900
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_133(var5, var0, var44, var3);
//#elif DEV_S40V6C300
                for (int var44 = 0; var44 < var6.u_i_d; var44++) {
                    um_a_134(var5, var0, var44, var3);
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_131(var5, var0, var44, var3);
//#elif DEV_KE970
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_130(var5, var0, var44, var3);
//#elif DEV_KS360
                for (int var44 = 0; var44 < var6.u_i_d; var44++) {
                    um_a_130(var5, var0, var44, var3);
//#elif DEV_F480 || DEV_GTM8800
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_134(var5, var0, var44, var3);
//#elif DEV_S8000
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_132(var5, var0, var44, var3);
//#elif DEV_X1
                for (int var44 = 0; var44 < var6.paletteCount; var44++) {
                    um_a_137(var5, var0, var44, var3);
//#else
                for (int var44 = 0; var44 < var6.u_i_c; var44++) {
                    um_a_133(var5, var0, var44, var3);
//#endif
                }
            } else {
                for (int var45 = 0; var45 < var2.length; var45++) {
//#if DEV_F480 || DEV_GTM8800 || DEV_S40V6C300
                    um_a_134(var5, var0, var2[var45], var3);
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                    um_a_131(var5, var0, var2[var45], var3);
//#elif CFG_screenHeight_304
                    um_a_130(var5, var0, var2[var45], var3);
//#elif DEV_S8000
                    um_a_132(var5, var0, var2[var45], var3);
//#elif DEV_X1
                    um_a_137(var5, var0, var2[var45], var3);
//#else
                    um_a_133(var5, var0, var2[var45], var3);
//#endif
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
//#if DEV_S40V6C300
        um_a_143(um_a_111(var0, var1, false, var3), var5);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        um_a_138(um_a_109(var0, var1, false, var3), var5);
//#elif DEV_KE970
        um_a_139(um_a_108(var0, var1, false, var3), var5);
//#elif DEV_KS360
        um_a_139(um_a_106(var0, var1, false, var3), var5);
//#elif DEV_GTM8800
        um_a_141(um_a_112(var0, var1, false, var3), var5);
//#elif DEV_SGHI900
        um_a_140(um_a_110(var0, var1, false, var3), var5);
//#elif DEV_S8000
        um_a_139(um_a_110(var0, var1, false, var3), var5);
//#elif DEV_F480
        um_a_143(um_a_112(var0, var1, false, var3), var5);
//#elif DEV_C702 || DEV_KURARA
        um_a_140(um_a_109(var0, var1, false, var3), var5);
//#elif DEV_P100
        um_a_142(um_a_111(var0, var1, false, var3), var5);
//#elif DEV_X1
        um_a_144(um_a_115(var0, var1, false, var3), var5);
//#else
        um_a_142(um_a_109(var0, var1, false, var3), var5);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_a_79(int var0, int var1) {
        um_b_244(var0, var1, null, 3, false, u_z_b);
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_76(int var0, int var1) {
        um_b_257(var0, var1, null, 3, false, u_z_b);
//#elif DEV_KE970
    public static void um_a_76(int var0, int var1) {
        um_b_238(var0, var1, null, 6, false, u_z_b);
//#elif DEV_KM900
    public static void um_a_76(int var0, int var1) {
        um_b_260(var0, var1, null, 6, false, u_z_b);
//#elif DEV_KS360
    public static void um_a_75(int var0, int var1) {
        um_a_110(var0, var1, null, -1, false, u_z_b);
//#elif DEV_GTM8800
    public static void um_a_78(int var0, int var1) {
        um_b_262(var0, var1, null, 6, false, u_z_b);
//#elif DEV_SGHI900
    public static void um_a_77(int var0, int var1) {
        um_a_114(var0, var1, null, -1, false, u_z_b);
//#elif DEV_S8000
    public static void um_a_78(int var0, int var1) {
        um_b_260(var0, var1, null, 6, false, u_z_b);
//#elif DEV_F480
    public static void um_a_78(int var0, int var1) {
        um_b_259(var0, var1, null, 6, false, u_z_b);
//#elif DEV_C702
    public static void um_a_77(int var0, int var1) {
        um_b_240(var0, var1, null, 6, false, u_z_b);
//#elif DEV_KURARA
    public static void um_a_76(int var0, int var1) {
        um_b_257(var0, var1, null, 6, false, u_z_b);
//#elif DEV_P100
    public static void um_a_78(int var0, int var1) {
        um_b_258(var0, var1, null, 6, false, u_z_b);
//#elif DEV_X1
    public static void um_a_82(int var0, int var1) {
        um_b_260(var0, var1, null, 4, false, u_z_b);
//#else
    public static void um_a_78(int var0, int var1) {
        um_a_113(var0, var1, null, -1, false, u_z_b);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_a_82(int var0, int var1, int var2) {
        um_b_244(var0, var1, null, 4, false, u_z_b);
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_79(int var0, int var1, int var2) {
        um_b_257(var0, var1, null, 3, false, u_z_b);
//#elif DEV_KE970
    public static void um_a_79(int var0, int var1, int var2) {
        um_b_238(var0, var1, null, 4, false, u_z_b);
//#elif DEV_KM900
    public static void um_a_79(int var0, int var1, int var2) {
        um_b_260(var0, var1, null, 4, false, u_z_b);
//#elif DEV_KS360
    public static void um_a_78(int var0, int var1, int var2) {
        um_a_110(var0, var1, null, 4, false, u_z_b);
//#elif DEV_GTM8800
    public static void um_a_81(int var0, int var1, int var2) {
        um_b_262(var0, var1, null, 4, false, u_z_b);
//#elif DEV_SGHI900
    public static void um_a_80(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, 4, false, u_z_b);
//#elif DEV_S8000
    public static void um_a_81(int var0, int var1, int var2) {
        um_b_260(var0, var1, null, 4, false, u_z_b);
//#elif DEV_F480
    public static void um_a_81(int var0, int var1, int var2) {
        um_b_259(var0, var1, null, 4, false, u_z_b);
//#elif DEV_C702
    public static void um_a_80(int var0, int var1, int var2) {
        um_b_240(var0, var1, null, 4, false, u_z_b);
//#elif DEV_KURARA
    public static void um_a_79(int var0, int var1, int var2) {
        um_b_257(var0, var1, null, 4, false, u_z_b);
//#elif DEV_P100
    public static void um_a_81(int var0, int var1, int var2) {
        um_b_258(var0, var1, null, 4, false, u_z_b);
//#elif DEV_X1
    public static void um_a_85(int var0, int var1, int var2) {
        um_b_260(var0, var1, null, 4, false, u_z_b);
//#else
    public static void um_a_81(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, 4, false, u_z_b);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_a_103(int var0, int var1, int var2, boolean var3) {
        um_b_244(var0, var1, null, 4, false, true);
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_101(int var0, int var1, int var2, boolean var3) {
        um_b_257(var0, var1, null, 3, false, true);
//#elif DEV_KE970
    public static void um_a_100(int var0, int var1, int var2, boolean var3) {
        um_b_238(var0, var1, null, 4, false, true);
//#elif DEV_KM900
    public static void um_a_100(int var0, int var1, int var2, boolean var3) {
        um_b_260(var0, var1, null, 4, false, true);
//#elif DEV_KS360
    public static void um_a_111(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_110(var0, var1, null, -1, true, false);
//#elif DEV_GTM8800
    public static void um_a_103(int var0, int var1, int var2, boolean var3) {
        um_b_262(var0, var1, null, 4, false, true);
//#elif DEV_SGHI900
    public static void um_a_115(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_114(var0, var1, null, -1, true, false);
//#elif DEV_S8000
    public static void um_a_114(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_260(var0, var1, null, 6, true, var4);
//#elif DEV_F480
    public static void um_a_103(int var0, int var1, int var2, boolean var3) {
        um_b_259(var0, var1, null, 4, false, true);
//#elif DEV_C702
    public static void um_a_101(int var0, int var1, int var2, boolean var3) {
        um_b_240(var0, var1, null, 4, false, true);
//#elif DEV_KURARA
    public static void um_a_100(int var0, int var1, int var2, boolean var3) {
        um_b_257(var0, var1, null, 4, false, true);
//#elif DEV_P100
    public static void um_a_102(int var0, int var1, int var2, boolean var3) {
        um_b_258(var0, var1, null, 4, false, true);
//#elif DEV_X1
    public static void um_a_119(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_260(var0, var1, null, 4, true, var4);
//#else
    public static void um_a_114(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_a_113(var0, var1, null, -1, true, false);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_a_115(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_244(var0, var1, null, 3, true, var4);
    }

    private static void um_b_244(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_113(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_257(var0, var1, null, 3, true, var4);
    }

    private static void um_b_257(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KE970
    public static void um_a_112(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_238(var0, var1, null, 6, true, var4);
    }

    private static void um_b_238(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KM900
    public static void um_a_113(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_260(var0, var1, null, 6, true, var4);
    }

    private static void um_b_260(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KS360
    public static void um_a_109(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_110(var0, var1, null, 3, true, u_z_b);
    }

    private static void um_a_110(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_GTM8800
    public static void um_a_116(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_262(var0, var1, null, 6, true, var4);
    }

    private static void um_b_262(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_SGHI900
    public static void um_a_113(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_114(var0, var1, null, 6, true, u_z_b);
    }

    private static void um_a_114(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif CFG_screenHeight_480
    private static void um_b_260(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_F480
    public static void um_a_116(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_259(var0, var1, null, 6, true, var4);
    }

    private static void um_b_259(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_C702
    public static void um_a_113(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_240(var0, var1, null, 6, true, var4);
    }

    private static void um_b_240(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KURARA
    public static void um_a_113(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_257(var0, var1, null, 6, true, var4);
    }

    private static void um_b_257(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_P100
    public static void um_a_115(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        um_b_258(var0, var1, null, 6, true, var4);
    }

    private static void um_b_258(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#else
    public static void um_a_112(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_a_113(var0, var1, null, 3, true, u_z_b);
    }

    private static void um_a_113(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#endif
        UCls_c var6;
//#if DEV_S40V6C300
        if ((var6 = um_a_140(um_a_111(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_245(var0, var1, var2, var4, var5);
//#elif DEV_GS290 || DEV_KP500
        if ((var6 = um_a_135(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_258(var0, var1, var2, var4, var5);
//#elif DEV_KE970
        if ((var6 = um_a_136(um_a_108(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_239(var0, var1, var2, var4, var5);
//#elif DEV_KM900
        if ((var6 = um_a_135(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_261(var0, var1, var2, var4, var5);
//#elif DEV_KS360
        if ((var6 = um_a_136(um_a_106(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_240(var0, var1, var2, var4, var5);
//#elif DEV_GTM8800
        if ((var6 = um_a_138(um_a_112(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_263(var0, var1, var2, var4, var5);
//#elif DEV_SGHI900
        if ((var6 = um_a_137(um_a_110(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_257(var0, var1, var2, var4, var5);
//#elif DEV_S8000
        if ((var6 = um_a_136(um_a_110(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_261(var0, var1, var2, var4, var5);
//#elif DEV_F480
        if ((var6 = um_a_140(um_a_112(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_260(var0, var1, var2, var4, var5);
//#elif DEV_C702
        if ((var6 = um_a_137(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_241(var0, var1, var2, var4, var5);
//#elif DEV_KURARA
        if ((var6 = um_a_137(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_258(var0, var1, var2, var4, var5);
//#elif DEV_P100
        if ((var6 = um_a_139(um_a_111(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_259(var0, var1, var2, var4, var5);
//#elif DEV_X1
        if ((var6 = um_a_141(um_a_115(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_261(var0, var1, var2, var4, var5);
//#else
        if ((var6 = um_a_139(um_a_109(var0, var1, false, var4))) != null && var6.u_aaimage_a == null) {
            um_b_243(var0, var1, var2, var4, var5);
//#endif
            if (var4) {
//#if DEV_S40V6C300
                RacingGame.u_aoi_b[var0].um_a_65();
//#elif DEV_GS290 || DEV_KP500
                RacingGame.k_aok_c[var0].um_b_238();
//#elif DEV_KE970
                RacingGame.u_aoj_b[var0].um_b_219();
//#elif DEV_KM900
                RacingGame.k_aok_c[var0].um_b_241();
//#elif DEV_KS360
                RacingGame.u_aoj_b[var0].um_a_61();
//#elif DEV_GTM8800
                RacingGame.k_aok_c[var0].um_b_242();
//#elif DEV_SGHI900
                RacingGame.k_aok_c[var0].um_b_235();
//#elif CFG_screenHeight_480
                RacingGame.u_aol_b[var0].um_b_241();
//#elif DEV_F480
                RacingGame.u_aoj_b[var0].um_b_240();
//#elif DEV_C702
                RacingGame.u_aoi_b[var0].um_b_221();
//#elif DEV_KURARA
                RacingGame.u_aoj_b[var0].um_b_238();
//#elif DEV_P100
                RacingGame.u_aoj_b[var0].um_b_239();
//#else
                RacingGame.u_aoi_b[var0].um_b_222();
//#endif
            }
        } else if (!var5) {
//#if DEV_S40V6C300
            um_b_245(var0, var1, var2, var4, var5);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
            um_b_258(var0, var1, var2, var4, var5);
//#elif DEV_KE970
            um_b_239(var0, var1, var2, var4, var5);
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
            um_b_261(var0, var1, var2, var4, var5);
//#elif DEV_KS360
            um_b_240(var0, var1, var2, var4, var5);
//#elif DEV_GTM8800
            um_b_263(var0, var1, var2, var4, var5);
//#elif DEV_SGHI900
            um_b_257(var0, var1, var2, var4, var5);
//#elif DEV_F480
            um_b_260(var0, var1, var2, var4, var5);
//#elif DEV_C702
            um_b_241(var0, var1, var2, var4, var5);
//#elif DEV_P100
            um_b_259(var0, var1, var2, var4, var5);
//#else
            um_b_243(var0, var1, var2, var4, var5);
//#endif
            if (var4) {
//#if DEV_S40V6C300
                RacingGame.u_aoi_b[var0].um_a_65();
//#elif DEV_GS290 || DEV_KP500
                RacingGame.k_aok_c[var0].um_b_238();
//#elif DEV_KE970
                RacingGame.u_aoj_b[var0].um_b_219();
//#elif DEV_KM900
                RacingGame.k_aok_c[var0].um_b_241();
//#elif DEV_KS360
                RacingGame.u_aoj_b[var0].um_a_61();
//#elif DEV_GTM8800
                RacingGame.k_aok_c[var0].um_b_242();
//#elif DEV_SGHI900
                RacingGame.k_aok_c[var0].um_b_235();
//#elif CFG_screenHeight_480
                RacingGame.u_aol_b[var0].um_b_241();
//#elif DEV_F480
                RacingGame.u_aoj_b[var0].um_b_240();
//#elif DEV_C702
                RacingGame.u_aoi_b[var0].um_b_221();
//#elif DEV_KURARA
                RacingGame.u_aoj_b[var0].um_b_238();
//#elif DEV_P100
                RacingGame.u_aoj_b[var0].um_b_239();
//#else
                RacingGame.u_aoi_b[var0].um_b_222();
//#endif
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
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                var7 = RacingGame.k_aok_c[var0];
//#elif DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
                var7 = RacingGame.u_aoj_b[var0];
//#elif CFG_screenHeight_480
                var7 = RacingGame.u_aol_b[var0];
//#else
                var7 = RacingGame.u_aoi_b[var0];
//#endif
            } else {
                var7 = RacingGame.menuSprites[var0];
            }

//#if DEV_S40V5600KB
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_295();
//#elif DEV_S40V6C300
            int var8 = var7.u_i_d;
            int var9 = var7.um_e_297();
//#elif DEV_GS290 || DEV_KP500
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_312();
//#elif DEV_KE970
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_291();
//#elif DEV_KM900
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_315();
//#elif DEV_KS360
            int var8 = var7.u_i_d;
            int var9 = var7.um_e_292();
//#elif DEV_GTM8800 || DEV_S8000 || DEV_X1
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_316();
//#elif DEV_SGHI900
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_311();
//#elif DEV_F480
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_314();
//#elif DEV_C702
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_293();
//#elif CFG_screenHeight_360
            int var8 = var7.paletteCount;
            int var9 = var7.um_e_313();
//#else
            int var8 = var7.u_i_c;
            int var9 = var7.um_e_295();
//#endif
            if (var2 != null) {
                var9 = var2[0];
            }

            UCls_c var10;
//#if DEV_S40V6C300
            if ((var10 = um_a_140(um_a_111(var0, var1, false, var4))) == null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
            if ((var10 = um_a_135(um_a_109(var0, var1, false, var4))) == null) {
//#elif DEV_KE970
            if ((var10 = um_a_136(um_a_108(var0, var1, false, var4))) == null) {
//#elif DEV_KS360
            if ((var10 = um_a_136(um_a_106(var0, var1, false, var4))) == null) {
//#elif DEV_GTM8800
            if ((var10 = um_a_138(um_a_112(var0, var1, false, var4))) == null) {
//#elif DEV_SGHI900
            if ((var10 = um_a_137(um_a_110(var0, var1, false, var4))) == null) {
//#elif DEV_S8000
            if ((var10 = um_a_136(um_a_110(var0, var1, false, var4))) == null) {
//#elif DEV_F480
            if ((var10 = um_a_140(um_a_112(var0, var1, false, var4))) == null) {
//#elif DEV_C702 || DEV_KURARA
            if ((var10 = um_a_137(um_a_109(var0, var1, false, var4))) == null) {
//#elif DEV_P100
            if ((var10 = um_a_139(um_a_111(var0, var1, false, var4))) == null) {
//#elif DEV_X1
            if ((var10 = um_a_141(um_a_115(var0, var1, false, var4))) == null) {
//#else
            if ((var10 = um_a_139(um_a_109(var0, var1, false, var4))) == null) {
//#endif
                (var10 = new UCls_c(var5)).u_as_a = new short[var3 << 2];
                var10.u_aaimage_a = new Image[var8][];
            }

            short[] var11 = var10.u_as_a;
            Image[][] var12 = var10.u_aaimage_a;
            if (var10.u_aaimage_a[var9] == null) {
                int[] var13 = new int[4];
                int var14 = var1;
//#if DEV_S40V6C300
                var7.um_a_209(var13, var1, 0, 0, 0);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_SGHI900
                var7.um_a_210(var13, var1, 0, 0, 0);
//#elif DEV_KE970
                var7.um_a_203(var13, var1, 0, 0, 0);
//#elif DEV_KS360
                var7.um_a_204(var13, var1, 0, 0, 0);
//#elif DEV_F480 || DEV_GTM8800 || DEV_X1
                var7.um_a_214(var13, var1, 0, 0, 0);
//#elif DEV_S8000
                var7.um_a_211(var13, var1, 0, 0, 0);
//#elif DEV_C702
                var7.um_a_205(var13, var1, 0, 0, 0);
//#elif DEV_P100
                var7.um_a_212(var13, var1, 0, 0, 0);
//#else
                var7.um_a_207(var13, var1, 0, 0, 0);
//#endif
                int var15 = var13[0];
                int var16 = var13[1];
                int var17 = var13[2] - var15;
                int var18 = var13[3] - var16;
//#if CFG_skipSpriteLoadGc
                if (var17 * var18 > RacingGame.u_ai_r.length) {
                    RacingGame.u_ai_r = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_r = new int[var17 * var18];
//#elif DEV_GS290 || DEV_KP500
                if (var17 * var18 > RacingGame.k_ai_aU.length) {
                    RacingGame.k_ai_aU = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    AnimatedSprite.sharedDecodeBuffer = RacingGame.k_ai_aU = new int[var17 * var18];
//#elif DEV_KE970
                if (var17 * var18 > RacingGame.u_ai_w.length) {
                    RacingGame.u_ai_w = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    AnimatedSprite.sharedDecodeBuffer = RacingGame.u_ai_w = new int[var17 * var18];
//#elif DEV_GTM8800 || DEV_KM900 || DEV_SGHI900
                if (var17 * var18 > RacingGame.k_ai_aU.length) {
                    RacingGame.k_ai_aU = null;
                    AnimatedSprite.sharedDecodeBuffer = null;
                    AnimatedSprite.sharedDecodeBuffer = RacingGame.k_ai_aU = new int[var17 * var18];
//#elif DEV_F480 || DEV_KS360 || DEV_S8000 || DEV_X1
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
                    AnimatedSprite.u_ai_a = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    AnimatedSprite.u_ai_a = RacingGame.u_ai_r = new int[var17 * var18];
//#endif
                }

                Image var19;
                Graphics var20;
                int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
                var20.setColor(16711935);
                var20.fillRect(0, 0, var17, var18);
                if (var2 != null) {
//#if DEV_S40V6C300
                    var7.um_d_285(var2[0]);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                    var7.um_a_70(var2[0]);
//#elif DEV_KS360
                    var7.um_d_280(var2[0]);
//#elif DEV_C702 || DEV_SGHI900
                    var7.um_a_71(var2[0]);
//#elif DEV_X1
                    var7.um_a_76(var2[0]);
//#else
                    var7.um_a_72(var2[0]);
//#endif
                }

                int var22 = -var15;
                var15 = -var16;
                int var23 = var22;
                Graphics var24 = var20;
//#if DEV_P100 || DEV_S40V6C300
                var7.um_a_167(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#elif DEV_GS290 || DEV_KP500
                var7.um_a_163(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#elif DEV_KE970
                var7.um_a_163(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_w, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#elif DEV_KM900
                var7.um_a_163(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_KS360 || DEV_S8000
                var7.um_a_163(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#elif DEV_GTM8800
                var7.um_a_166(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_SGHI900
                var7.um_a_165(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.k_ai_aU, 0, var17, 0, 0, var17, var18);
//#elif DEV_C702
                var7.um_a_164(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_w, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#elif DEV_KURARA
                var7.um_a_165(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
//#elif DEV_X1
                var7.um_a_169(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#else
                var7.um_a_167(var24, var14, var23, var15, 0, 0, 0);
                RacingGame.getImageRgb(var19, RacingGame.u_ai_r, 0, var17, 0, 0, var17, var18);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

//#endif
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

//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                            if (((var15 = RacingGame.k_ai_aU[var15 + var16 * var17]) & 16777215) == var21) {
//#elif CFG_hasModuleRemapTables
                            if (((var15 = RacingGame.u_ai_w[var15 + var16 * var17]) & 16777215) == var21) {
//#else
                            if (((var15 = RacingGame.u_ai_r[var15 + var16 * var17]) & 16777215) == var21) {
//#endif
                                var15 = 16711935;
                            }

                            var25[var32 + var31 * var29] = var15;
                        }
                    }

                    var12[var9][var26] = Image.createRGBImage(var25, var29, var30, true);
                }

//#if DEV_S40V6C300
                um_a_143(um_a_111(var0, var1, false, var4), var10);
//#elif DEV_GS290 || DEV_KP500
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_138(um_a_109(var0, var1, false, var4), var10);
//#elif DEV_KE970
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_139(um_a_108(var0, var1, false, var4), var10);
//#elif DEV_KM900
                um_a_138(um_a_109(var0, var1, false, var4), var10);
//#elif DEV_KS360
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_139(um_a_106(var0, var1, false, var4), var10);
//#elif DEV_GTM8800
                um_a_141(um_a_112(var0, var1, false, var4), var10);
//#elif DEV_SGHI900
                um_a_140(um_a_110(var0, var1, false, var4), var10);
//#elif DEV_S8000
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_139(um_a_110(var0, var1, false, var4), var10);
//#elif DEV_F480
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_143(um_a_112(var0, var1, false, var4), var10);
//#elif DEV_C702
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_140(um_a_109(var0, var1, false, var4), var10);
//#elif DEV_KURARA
                um_a_140(um_a_109(var0, var1, false, var4), var10);
//#elif DEV_P100
                um_a_142(um_a_111(var0, var1, false, var4), var10);
//#elif DEV_X1
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_144(um_a_115(var0, var1, false, var4), var10);
//#else
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                um_a_142(um_a_109(var0, var1, false, var4), var10);
//#endif
            }
        }
    }

//#if DEV_S40V6C300
    public static void um_b_236(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, var2, false, u_z_b);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    public static void um_b_249(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, u_z_b);
//#elif DEV_KE970
    public static void um_b_230(int var0, int var1, int var2) {
        um_a_111(var0, var1, null, var2, false, u_z_b);
//#elif DEV_KM900
    public static void um_b_252(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, u_z_b);
//#elif DEV_KS360
    public static void um_b_230(int var0, int var1, int var2) {
        um_b_239(var0, var1, null, var2, false, u_z_b);
//#elif DEV_GTM8800
    public static void um_b_253(int var0, int var1, int var2) {
        um_a_115(var0, var1, null, var2, false, u_z_b);
//#elif DEV_SGHI900
    public static void um_b_246(int var0, int var1, int var2) {
        um_b_256(var0, var1, null, var2, false, u_z_b);
//#elif DEV_S8000
    public static void um_b_252(int var0, int var1, int var2) {
        um_a_113(var0, var1, null, var2, false, u_z_b);
//#elif DEV_F480
    public static void um_b_251(int var0, int var1, int var2) {
        um_a_115(var0, var1, null, var2, false, u_z_b);
//#elif DEV_C702
    public static void um_b_232(int var0, int var1, int var2) {
        um_a_112(var0, var1, null, var2, false, u_z_b);
//#elif DEV_P100
    public static void um_b_250(int var0, int var1, int var2) {
        um_a_114(var0, var1, null, var2, false, u_z_b);
//#elif DEV_X1
    public static void um_b_252(int var0, int var1, int var2) {
        um_a_118(var0, var1, null, var2, false, u_z_b);
//#else
    public static void um_b_233(int var0, int var1, int var2) {
        um_b_242(var0, var1, null, var2, false, u_z_b);
//#endif
    }

//#if DEV_P100 || DEV_S40V6C300
    public static void um_a_114(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    public static void um_a_112(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KE970
    public static void um_a_111(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_KS360
    public static void um_b_238(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_239(var0, 0, null, 3, true, u_z_b);
    }

    private static void um_b_239(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_115(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_SGHI900
    public static void um_b_255(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_256(var0, 0, null, 6, true, u_z_b);
    }

    private static void um_b_256(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_S8000
    public static void um_a_113(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#elif DEV_X1
    public static void um_a_118(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#else
    public static void um_b_241(int var0, int var1, int[] var2, int var3, boolean var4) {
        um_b_242(var0, 0, null, 3, true, u_z_b);
    }

    private static void um_b_242(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#endif
        UCls_c var6 = new UCls_c(var5);
        AnimatedSprite var7;
        if (var4) {
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
            var7 = RacingGame.k_aok_c[var0];
//#elif DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
            var7 = RacingGame.u_aoj_b[var0];
//#elif CFG_screenHeight_480
            var7 = RacingGame.u_aol_b[var0];
//#else
            var7 = RacingGame.u_aoi_b[var0];
//#endif
        } else {
            var7 = RacingGame.menuSprites[var0];
        }

//#if DEV_S40V6C300
        int var8 = var7.um_a_68(var1);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
        int var8 = var7.um_a_65(var1);
//#elif DEV_KS360
        int var8 = var7.um_a_64(var1);
//#elif DEV_C702 || DEV_SGHI900
        int var8 = var7.um_a_66(var1);
//#elif DEV_X1
        int var8 = var7.um_a_71(var1);
//#else
        int var8 = var7.um_a_67(var1);
//#endif
        var6.u_i_b = var8;
        var6.u_as_b = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
//#if DEV_S40V6C300
            int var10 = var7.um_d_287(var1, var9);
            um_b_244(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_78(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_283(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_299(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_GS290 || DEV_KP500
            int var10 = var7.um_d_302(var1, var9);
            um_b_257(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_298(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_315(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_KE970
            int var10 = var7.um_d_281(var1, var9);
            um_b_238(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_277(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_293(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_KM900
            int var10 = var7.um_d_305(var1, var9);
            um_b_260(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_301(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_318(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_KS360
            int var10 = var7.um_d_282(var1, var9);
            um_a_110(var0, var10, var2, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_74(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_278(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_294(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_GTM8800
            int var10 = var7.um_d_307(var1, var9);
            um_b_262(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_303(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_319(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_SGHI900
            int var10 = var7.um_d_301(var1, var9);
            um_a_114(var0, var10, var2, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_76(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_297(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_314(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_S8000
            int var10 = var7.um_d_305(var1, var9);
            um_b_260(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_300(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_319(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_F480
            int var10 = var7.um_d_304(var1, var9);
            um_b_259(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_300(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_317(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_C702
            int var10 = var7.um_d_283(var1, var9);
            um_b_240(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_76(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_279(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_295(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#elif DEV_KURARA
            int var10 = var7.um_d_303(var1, var9);
            um_b_257(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_75(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_298(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_316(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_P100
            int var10 = var7.um_d_303(var1, var9);
            um_b_258(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_299(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_316(var7.k_as_s[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.k_ab_G[var7.k_as_s[var1] + var9];
//#elif DEV_X1
            int var10 = var7.um_d_305(var1, var9);
            um_b_260(var0, var10, null, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_81(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_300(var7.u_as_f[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_319(var7.u_as_f[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_f[var1] + var9];
//#else
            int var10 = var7.um_d_285(var1, var9);
            um_a_113(var0, var10, var2, var3, var4, var5);
            var6.u_as_b[var9 * 5] = (short)var7.um_a_77(var1, var9);
            var6.u_as_b[var9 * 5 + 1] = (short)var7.um_d_281(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 2] = (short)var7.um_e_297(var7.u_as_d[var1] + var9);
            var6.u_as_b[var9 * 5 + 3] = var7.u_ab_f[var7.u_as_d[var1] + var9];
//#endif
            var6.u_as_b[var9 * 5 + 4] = (short)var10;
        }

//#if DEV_S40V6C300
        um_a_143(um_a_111(var0, var1, true, var4), var6);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        um_a_138(um_a_109(var0, var1, true, var4), var6);
//#elif DEV_KE970
        um_a_139(um_a_108(var0, var1, true, var4), var6);
//#elif DEV_KS360
        um_a_139(um_a_106(var0, var1, true, var4), var6);
//#elif DEV_GTM8800
        um_a_141(um_a_112(var0, var1, true, var4), var6);
//#elif DEV_SGHI900
        um_a_140(um_a_110(var0, var1, true, var4), var6);
//#elif DEV_S8000
        um_a_139(um_a_110(var0, var1, true, var4), var6);
//#elif DEV_F480
        um_a_143(um_a_112(var0, var1, true, var4), var6);
//#elif DEV_C702 || DEV_KURARA
        um_a_140(um_a_109(var0, var1, true, var4), var6);
//#elif DEV_P100
        um_a_142(um_a_111(var0, var1, true, var4), var6);
//#elif DEV_X1
        um_a_144(um_a_115(var0, var1, true, var4), var6);
//#else
        um_a_142(um_a_109(var0, var1, true, var4), var6);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_b_233(int var0, int var1) {
        um_a_108(var0, var1, false);
//#elif DEV_GS290 || DEV_KP500
    public static void um_b_246(int var0, int var1) {
        um_a_107(var0, var1, false);
//#elif DEV_KE970
    public static void um_b_227(int var0, int var1) {
        um_a_105(var0, var1, false);
//#elif DEV_KM900
    public static void um_b_249(int var0, int var1) {
        um_a_106(var0, var1, false);
//#elif DEV_KS360
    public static void um_b_227(int var0, int var1) {
        um_a_103(var0, var1, false);
//#elif DEV_GTM8800
    public static void um_b_250(int var0, int var1) {
        um_a_109(var0, var1, false);
//#elif DEV_SGHI900
    public static void um_b_243(int var0, int var1) {
        um_a_107(var0, var1, false);
//#elif DEV_S8000
    public static void um_b_249(int var0, int var1) {
        um_a_107(var0, var1, false);
//#elif DEV_F480
    public static void um_b_248(int var0, int var1) {
        um_a_109(var0, var1, false);
//#elif DEV_C702
    public static void um_b_229(int var0, int var1) {
        um_a_106(var0, var1, false);
//#elif DEV_KURARA
    public static void um_b_246(int var0, int var1) {
        um_a_106(var0, var1, false);
//#elif DEV_P100
    public static void um_b_247(int var0, int var1) {
        um_a_108(var0, var1, false);
//#elif DEV_X1
    public static void um_b_249(int var0, int var1) {
        um_a_112(var0, var1, false);
//#else
    public static void um_b_230(int var0, int var1) {
        um_a_106(var0, var1, false);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_a_108(int var0, int var1, boolean var2) {
        um_b_249(um_a_111(var0, var1, false, var2));
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_107(int var0, int var1, boolean var2) {
        um_b_262(um_a_109(var0, var1, false, var2));
//#elif DEV_KE970
    public static void um_a_105(int var0, int var1, boolean var2) {
        um_b_243(um_a_108(var0, var1, false, var2));
//#elif DEV_KM900
    public static void um_a_106(int var0, int var1, boolean var2) {
        um_b_265(um_a_109(var0, var1, false, var2));
//#elif DEV_KS360
    public static void um_a_103(int var0, int var1, boolean var2) {
        um_b_244(um_a_106(var0, var1, false, var2));
//#elif DEV_GTM8800
    public static void um_a_109(int var0, int var1, boolean var2) {
        um_b_267(um_a_112(var0, var1, false, var2));
//#elif DEV_SGHI900
    public static void um_a_107(int var0, int var1, boolean var2) {
        um_b_261(um_a_110(var0, var1, false, var2));
//#elif DEV_S8000
    public static void um_a_107(int var0, int var1, boolean var2) {
        um_b_265(um_a_110(var0, var1, false, var2));
//#elif DEV_F480
    public static void um_a_109(int var0, int var1, boolean var2) {
        um_b_264(um_a_112(var0, var1, false, var2));
//#elif DEV_C702
    public static void um_a_106(int var0, int var1, boolean var2) {
        um_b_245(um_a_109(var0, var1, false, var2));
//#elif DEV_KURARA
    public static void um_a_106(int var0, int var1, boolean var2) {
        um_b_262(um_a_109(var0, var1, false, var2));
//#elif DEV_P100
    public static void um_a_108(int var0, int var1, boolean var2) {
        um_b_263(um_a_111(var0, var1, false, var2));
//#elif DEV_X1
    public static void um_a_112(int var0, int var1, boolean var2) {
        um_b_265(um_a_115(var0, var1, false, var2));
//#else
    public static void um_a_106(int var0, int var1, boolean var2) {
        um_b_247(um_a_109(var0, var1, false, var2));
//#endif
    }

//#if DEV_S40V6C300
    public static void um_c_268(int var0, int var1) {
        um_b_243(var0, var1, false);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    public static void um_c_283(int var0, int var1) {
        um_b_256(var0, var1, false);
//#elif DEV_KE970
    public static void um_c_262(int var0, int var1) {
        um_b_237(var0, var1, false);
//#elif DEV_KM900
    public static void um_c_286(int var0, int var1) {
        um_b_259(var0, var1, false);
//#elif DEV_KS360
    public static void um_c_263(int var0, int var1) {
        um_b_237(var0, var1, false);
//#elif DEV_GTM8800
    public static void um_c_288(int var0, int var1) {
        um_b_261(var0, var1, false);
//#elif DEV_SGHI900
    public static void um_c_282(int var0, int var1) {
        um_b_254(var0, var1, false);
//#elif CFG_screenHeight_480
    public static void um_c_285(int var0, int var1) {
        um_b_259(var0, var1, false);
//#elif DEV_F480
    public static void um_c_285(int var0, int var1) {
        um_b_258(var0, var1, false);
//#elif DEV_C702
    public static void um_c_264(int var0, int var1) {
        um_b_239(var0, var1, false);
//#elif DEV_P100
    public static void um_c_284(int var0, int var1) {
        um_b_257(var0, var1, false);
//#else
    public static void um_c_266(int var0, int var1) {
        um_b_240(var0, var1, false);
//#endif
    }

//#if DEV_S40V6C300
    public static void um_b_243(int var0, int var1, boolean var2) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    public static void um_b_256(int var0, int var1, boolean var2) {
//#elif CFG_screenHeight_304
    public static void um_b_237(int var0, int var1, boolean var2) {
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    public static void um_b_259(int var0, int var1, boolean var2) {
//#elif DEV_GTM8800
    public static void um_b_261(int var0, int var1, boolean var2) {
//#elif DEV_SGHI900
    public static void um_b_254(int var0, int var1, boolean var2) {
//#elif DEV_F480
    public static void um_b_258(int var0, int var1, boolean var2) {
//#elif DEV_C702
    public static void um_b_239(int var0, int var1, boolean var2) {
//#elif DEV_P100
    public static void um_b_257(int var0, int var1, boolean var2) {
//#else
    public static void um_b_240(int var0, int var1, boolean var2) {
//#endif
        UCls_c var3;
//#if DEV_S40V6C300
        if ((var3 = um_a_140(um_a_111(var0, var1, true, var2))) != null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        if ((var3 = um_a_135(um_a_109(var0, var1, true, var2))) != null) {
//#elif DEV_KE970
        if ((var3 = um_a_136(um_a_108(var0, var1, true, var2))) != null) {
//#elif DEV_KS360
        if ((var3 = um_a_136(um_a_106(var0, var1, true, var2))) != null) {
//#elif DEV_GTM8800
        if ((var3 = um_a_138(um_a_112(var0, var1, true, var2))) != null) {
//#elif DEV_SGHI900
        if ((var3 = um_a_137(um_a_110(var0, var1, true, var2))) != null) {
//#elif DEV_S8000
        if ((var3 = um_a_136(um_a_110(var0, var1, true, var2))) != null) {
//#elif DEV_F480
        if ((var3 = um_a_140(um_a_112(var0, var1, true, var2))) != null) {
//#elif DEV_C702 || DEV_KURARA
        if ((var3 = um_a_137(um_a_109(var0, var1, true, var2))) != null) {
//#elif DEV_P100
        if ((var3 = um_a_139(um_a_111(var0, var1, true, var2))) != null) {
//#elif DEV_X1
        if ((var3 = um_a_141(um_a_115(var0, var1, true, var2))) != null) {
//#else
        if ((var3 = um_a_139(um_a_109(var0, var1, true, var2))) != null) {
//#endif
            for (int var4 = 0; var4 < var3.u_i_b; var4++) {
//#if DEV_S40V6C300
                um_b_249(um_a_111(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
                um_b_262(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_KE970
                um_b_243(um_a_108(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_KM900
                um_b_265(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_KS360
                um_b_244(um_a_106(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_GTM8800
                um_b_267(um_a_112(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_SGHI900
                um_b_261(um_a_110(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_S8000
                um_b_265(um_a_110(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_F480
                um_b_264(um_a_112(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_C702
                um_b_245(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_P100
                um_b_263(um_a_111(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#elif DEV_X1
                um_b_265(um_a_115(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#else
                um_b_247(um_a_109(var0, var3.u_as_b[var4 * 5 + 4], false, var2));
//#endif
            }

//#if DEV_S40V6C300
            um_b_249(um_a_111(var0, var1, true, var2));
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
            um_b_262(um_a_109(var0, var1, true, var2));
//#elif DEV_KE970
            um_b_243(um_a_108(var0, var1, true, var2));
//#elif DEV_KM900
            um_b_265(um_a_109(var0, var1, true, var2));
//#elif DEV_KS360
            um_b_244(um_a_106(var0, var1, true, var2));
//#elif DEV_GTM8800
            um_b_267(um_a_112(var0, var1, true, var2));
//#elif DEV_SGHI900
            um_b_261(um_a_110(var0, var1, true, var2));
//#elif DEV_S8000
            um_b_265(um_a_110(var0, var1, true, var2));
//#elif DEV_F480
            um_b_264(um_a_112(var0, var1, true, var2));
//#elif DEV_C702
            um_b_245(um_a_109(var0, var1, true, var2));
//#elif DEV_P100
            um_b_263(um_a_111(var0, var1, true, var2));
//#elif DEV_X1
            um_b_265(um_a_115(var0, var1, true, var2));
//#else
            um_b_247(um_a_109(var0, var1, true, var2));
//#endif
        }
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000
    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_98(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_97(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_KE970
    public static void um_a_87(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_95(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
    public static void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_96(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_KS360
    public static void um_a_86(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_94(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_99(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_SGHI900
    public static void um_a_89(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_98(var0, var1, var2, var3, var4, var5, false, 0, false);
//#elif DEV_X1
    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_103(var0, var1, var2, var3, var4, var5, false, 0, false);
//#else
    public static void um_a_89(int var0, int var1, int var2, int var3, int var4, int var5) {
        um_a_97(var0, var1, var2, var3, var4, var5, false, 0, false);
//#endif
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000
    public static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#elif DEV_GS290 || DEV_KP500
    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#elif DEV_KE970
    public static void um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#elif DEV_KS360
    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_99(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#elif DEV_SGHI900
    public static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
//#elif DEV_X1
    public static void um_a_103(int var0, int var1, int var2, int var3, int var4, int var5, boolean param6, int var7, boolean param8) { int var6 = param6 ? 1 : 0; int var8 = param8 ? 1 : 0;
//#else
    public static void um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
//#endif
        UCls_c var9;
//#if DEV_S40V6C300
        if ((var9 = um_a_140(um_a_111(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 200) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.u_ai_r.length) {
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
                            int[] var68 = RacingGame.u_ai_r;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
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
                            int[] var89 = var68;
                            Graphics var90 = GameEngine.graphics;
                            GameEngine.um_a_174(GameEngine.graphics, var89, 0, var88, var87, var86, var85, var84, true, true, 0);
//#elif DEV_GS290 || DEV_KP500
        if ((var9 = um_a_135(um_a_109(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 200) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.um_a_173(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var31;
                            GameEngine.um_a_173(
                                var31 = var20.u_aaimage_a[u_i_c][var21],
                                0,
                                0,
                                var31.getWidth(),
                                var31.getHeight(),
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
                    int[] var36 = null;
                    byte[] var37 = null;
                    int[] var38 = null;
                    if (var35.u_ab_a != null && (var35.u_ai_a == null || var7 != var35.u_i_a)) {
                        if (var7 > var35.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var36 = var35.u_aai_a[var7];
                        var37 = var35.u_ab_a;
                    } else {
                        var38 = var35.u_ai_a;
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
                            int[] var58 = RacingGame.k_ai_aU;
                            int var59 = 0;
                            if (var37 != null) {
                                for (int var60 = var4; var60 != var47; var60 += var50) {
                                    int var61 = GameEngine.fixedToInt(var54);
                                    var4 = var52;
                                    int var62 = var61 * var39;
                                    int var63 = var56;
                                    if (var61 >= 0 && var61 < var7) {
                                        for (int var64 = var6; var64 != var49; var64 += var48) {
                                            var41 = var4 >> DeviceConfig.fixedPointShift;
                                            var58[var56] = var36[var37[var41 + var62] & 0xFF];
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
                                            var58[var56] = var38[var41 + var67];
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
                            int[] var77 = var58;
                            Graphics var78 = GameEngine.graphics;
                            GameEngine.um_a_171(GameEngine.graphics, var77, 0, var76, var75, var74, var73, var72, true, true, 0);
//#elif DEV_KE970
        if ((var9 = um_a_136(um_a_108(var0, var1, false, ((var6) != 0)))) != null) {
            if (var9.u_z_a) {
                if ((var6 == 0)) {
                    int var10 = var5;
                    int var11 = var4;
                    int var12 = var3;
                    var1 = var2;
                    UCls_c var13 = var9;
                    Image[] var14;
                    var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                    if (var1 > GameEngine.FIXED_ONE) {
                        var1 = GameEngine.FIXED_ONE;
                    }

                    var8 = (var7 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                    short[] var15 = var13.u_as_a;
                    var2 = var12 + var15[var8 + 2];
                    var3 = var11 + var15[var8 + 3];
                    Image var16;
                    GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
                    return;
                }

                int var17 = var5;
                int var18 = var4;
                int var19 = var3;
                var1 = var2;
                UCls_c var20 = var9;
                var5 = var9.u_aaimage_a[u_i_c].length;
                var6 = (1 << DeviceConfig.fixedPointShift) / var5;
                var8 = (var7 = var1 / var6) * var6;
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

                        int var32 = (var24 - var23) * (var1 - var8) / var6;
                        var3 += var32;
                        Image var33;
                        GameEngine.drawRegion(
                            var33 = var20.u_aaimage_a[u_i_c][var22],
                            0,
                            0,
                            var33.getWidth(),
                            var33.getHeight(),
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
                var1 = var2;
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

                int[] var42 = null;
                byte[] var43 = null;
                int[] var44 = null;
                int[] var45 = null;
                if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                    if (var7 > var39.u_aai_a.length - 1) {
                        var7 = 0;
                    }

                    var42 = var39.u_aai_a[var7];
                    if (((var40) != 0)) {
                        if (var7 + 1 <= var39.u_aai_a.length - 1) {
                            if (var41 != -1) {
                                var44 = new int[var39.u_aai_a[var7 + 1].length];

                                for (int var46 = 0; var46 < var44.length; var46++) {
                                    var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                }
                            } else {
                                var44 = var39.u_aai_a[var7 + 1];
                            }
                        } else {
                            var40 = 0;
//#elif DEV_KM900
        if ((var9 = um_a_135(um_a_109(var0, var1, false, ((var6) != 0)))) != null) {
            if (var0 == RacingGame.playerSpriteId && (var0 = GameEngine.fixedToInt(var2 * 100)) >= 90 && var0 <= 120) {
                Graphics var10 = GameEngine.graphics;
                AnimatedSprite var11 = RaceEntity.k_ok_a;
                RaceEntity.k_ok_a.um_a_163(var10, var1, var3, var4, var5, 0, 0);
            } else if (GameEngine.fixedToInt(var2 * 100) <= 200) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var12 = var5;
                        int var13 = var4;
                        int var14 = var3;
                        var1 = var2;
                        UCls_c var15 = var9;
                        Image[] var16;
                        var6 = (var16 = var9.u_aaimage_a[u_i_c]).length;
                        if (var1 > GameEngine.FIXED_ONE) {
                            var1 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var17 = var15.u_as_a;
                        var2 = var14 + var17[var8 + 2];
                        var3 = var13 + var17[var8 + 3];
                        Image var18;
                        GameEngine.um_a_173(var18 = var16[var7], 0, 0, var18.getWidth(), var18.getHeight(), AnimatedSprite.u_ai_c[var12], var2, var3, 20);
                        return;
                    }

                    int var19 = var5;
                    int var20 = var4;
                    int var21 = var3;
                    var1 = var2;
                    UCls_c var22 = var9;
                    var5 = var9.u_aaimage_a[u_i_c].length;
                    var6 = (1 << DeviceConfig.fixedPointShift) / var5;
                    var8 = (var7 = var1 / var6) * var6;
                    if (var7 > 0 && var7 <= var5) {
                        var5--;
                        int var23 = var7 - 1;
                        int var24 = var22.u_as_a[(var23 << 2) + 1] & '\uffff';
                        int var25 = var22.u_as_a[((var23 + 1 <= var5 ? var23 + 1 : var23) << 2) + 1] & '\uffff';
                        var7 = var22.u_as_a[var5 << 2] & '\uffff';
                        int var26 = var22.u_as_a[(var5 << 2) + 1] & '\uffff';
                        int var27 = var22.u_as_a[(var5 << 2) + 2];
                        short var28 = var22.u_as_a[(var5 << 2) + 3];
                        int var29 = GameEngine.fixedToInt(var27 * var8);
                        int var30 = GameEngine.fixedToInt(var28 * var8);
                        int var31 = GameEngine.fixedToInt((var7 + var27) * var8);
                        int var32 = GameEngine.fixedToInt((var26 + var28) * var8);
                        var26 = var31 - var29;
                        var27 = var32 - var30;
                        if (var26 != 0 && var27 != 0) {
                            if ((var19 & 1) == 0) {
                                var2 = var21 + var29;
                            } else {
                                var2 = var21 - var31;
                            }

                            if ((var19 & 2) == 0) {
                                var3 = var20 + var30;
                            } else {
                                var3 = var20 - var32;
                            }

                            var1 = (var25 - var24) * (var1 - var8) / var6;
                            var3 += var1;
                            Image var33;
                            GameEngine.um_a_173(
                                var33 = var22.u_aaimage_a[u_i_c][var23],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
                                AnimatedSprite.u_ai_c[var19],
                                var2,
                                var3,
                                20
                            );
                        }

                        return;
                    }
                } else {
                    int var34 = var5;
                    int var35 = var4;
                    int var36 = var3;
                    var1 = var2;
                    UCls_c var37 = var9;
                    var7 = u_i_c;
                    int[] var38 = null;
                    byte[] var39 = null;
                    int[] var40 = null;
                    if (var37.u_ab_a != null && (var37.u_ai_a == null || var7 != var37.u_i_a)) {
                        if (var7 > var37.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var38 = var37.u_aai_a[var7];
                        var39 = var37.u_ab_a;
                    } else {
                        var40 = var37.u_ai_a;
                    }

                    int var41 = var37.u_as_a[0] & '\uffff';
                    var7 = var37.u_as_a[1] & '\uffff';
                    int var42 = var37.u_as_a[2];
                    int var43 = var37.u_as_a[3];
                    int var44 = 0;
                    int var45 = 0;
                    int var46 = 0;
                    int var47 = 0;
                    int var48 = GameEngine.fixedToInt(var42 * var1);
                    var6 = ((GameEngine.fixedToInt(var43 * var1)));
                    int var49 = GameEngine.fixedToInt((var41 + var42) * var1);
                    var42 = GameEngine.fixedToInt((var7 + var43) * var1);
                    var5 = var49 - var48;
                    var0 = var42 - var6;
                    if (var5 != 0 && var0 != 0) {
                        byte var50;
                        int var51;
                        if ((var34 & 1) == 0) {
                            if (var36 + var49 > DeviceConfig.screenWidth) {
                                var46 = var36 + var49 - DeviceConfig.screenWidth;
                            }

                            if (var36 + var48 < 0) {
                                var44 = -(var36 + var48);
                                var36 += var44;
                            }

                            var43 = var44;
                            var51 = var5 - var46;
                            var50 = 1;
                            var2 = var36 + var48;
                        } else {
                            if (var36 - var48 > DeviceConfig.screenWidth) {
                                var44 = var36 - var48 - DeviceConfig.screenWidth;
                            }

                            if (var36 - var49 < 0) {
                                var46 = -(var36 - var49);
                                var36 += var46;
                            }

                            var43 = var5 - 1 - var46;
                            var51 = var44 - 1;
                            var50 = -1;
                            var2 = var36 - var49;
                        }

                        byte var52;
                        if ((var34 & 2) == 0) {
                            if (var35 + var42 > DeviceConfig.screenHeight) {
                                var47 = var35 + var42 - DeviceConfig.screenHeight;
                            }

                            if (var35 + var6 < 0) {
                                var45 = -(var35 + var6);
                                var35 += var45;
                            }

                            var4 = var45;
                            var49 = var0 - var47;
                            var52 = 1;
                            var3 = var35 + var6;
                        } else {
                            if (var35 - var6 > DeviceConfig.screenHeight) {
                                var45 = var35 - var6 - DeviceConfig.screenHeight;
                            }

                            if (var35 - var42 < 0) {
                                var47 = -(var35 - var42);
                                var35 += var47;
                            }

                            var4 = var0 - 1 - var47;
                            var49 = var45 - 1;
                            var52 = -1;
                            var3 = var35 - var42;
                        }

                        if ((var5 - var44 - var46) * (var0 - var45 - var47) < RacingGame.k_ai_aU.length) {
                            if (var5 - var44 - var46 <= 0 || var0 - var45 - var47 <= 0) {
                                return;
                            }

                            var6 = (var43);
                            var4 = var4;
                            int var53;
                            var42 = var53 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                            int var54;
                            if (var50 > 0) {
                                var54 = var6 * var53;
                            } else {
                                int var55;
                                var54 = ((var55 = var41 - 1) << DeviceConfig.fixedPointShift) - var46 * var53 + GameEngine.FIXED_ONE - 1;
                            }

                            int var56;
                            if (var52 > 0) {
                                var56 = var4 * var42;
                            } else {
                                int var57;
                                var56 = ((var57 = var7 - 1) << DeviceConfig.fixedPointShift) - var47 * var42 + GameEngine.FIXED_ONE - 1;
                            }

                            var1 = var53 * var50;
                            var42 *= var52;
                            int var58 = 0;
                            int var59 = var5 - var44 - var46;
                            int[] var60 = RacingGame.k_ai_aU;
                            int var61 = 0;
                            if (var39 != null) {
                                for (int var62 = var4; var62 != var49; var62 += var52) {
                                    int var63 = GameEngine.fixedToInt(var56);
                                    var4 = var54;
                                    int var64 = var63 * var41;
                                    int var65 = var58;
                                    if (var63 >= 0 && var63 < var7) {
                                        for (int var66 = var6; var66 != var51; var66 += var50) {
                                            var43 = var4 >> DeviceConfig.fixedPointShift;
                                            var60[var58] = var38[var39[var43 + var64] & 0xFF];
                                            var58++;
                                            var4 += var1;
                                        }
                                    } else if (var63 >= 0) {
                                        var61++;
                                    }

                                    var58 = var65 + var59;
                                    var56 += var42;
                                }
                            } else {
                                for (int var67 = var4; var67 != var49; var67 += var52) {
                                    int var68 = GameEngine.fixedToInt(var56);
                                    var4 = var54;
                                    int var69 = var68 * var41;
                                    int var70 = var58;
                                    if (var68 >= 0 && var68 < var7) {
                                        for (int var71 = var6; var71 != var51; var71 += var50) {
                                            var43 = var4 >> DeviceConfig.fixedPointShift;
                                            var60[var58] = var40[var43 + var69];
                                            var58++;
                                            var4 += var1;
                                        }
                                    } else if (var68 >= 0) {
                                        var61++;
                                    }

                                    var58 = var70 + var59;
                                    var56 += var42;
                                }
                            }

                            int var72 = var5 - var44 - var46;
                            int var73 = var5 - var44 - var46;
                            int var74 = var0 - var45 - var47 - var61;
                            int var75 = var73;
                            int var76 = var3;
                            int var77 = var2;
                            int var78 = var72;
                            int[] var79 = var60;
                            Graphics var80 = GameEngine.graphics;
                            GameEngine.um_a_170(GameEngine.graphics, var79, 0, var78, var77, var76, var75, var74, true, true, 0);
//#elif DEV_KS360
        if ((var9 = um_a_136(um_a_106(var0, var1, false, var6))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 200) {
                var6 = (var8 != 0);
                int var10 = var7;
                int var11 = var5;
                int var12 = var4;
                int var13 = var3;
                var0 = var2;
                UCls_c var14 = var9;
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
//#elif DEV_GTM8800
        if ((var9 = um_a_138(um_a_112(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 280) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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
                            int[] var68 = RacingGame.k_ai_aU;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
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
                            int[] var89 = var68;
                            Graphics var90 = GameEngine.graphics;
                            GameEngine.um_a_174(GameEngine.graphics, var89, 0, var88, var87, var86, var85, var84, true, true, 0);
//#elif DEV_SGHI900
        if ((var9 = um_a_137(um_a_110(var0, var1, false, var6))) != null) {
            var6 = (var8 != 0);
            int var10 = var7;
            int var11 = var5;
            int var12 = var4;
            int var13 = var3;
            var1 = var2;
            UCls_c var14 = var9;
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

                if ((var22 - var23 - var25) * (var21 - var24 - var26) < RacingGame.k_ai_aU.length) {
                    if (var22 - var23 - var25 <= 0 || var21 - var24 - var26 <= 0) {
                        return;
                    }

                    var27 = var31;
                    var4 = var4;
                    var30 = var28 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                    if (var32 > 0) {
                        var31 = var27 * var28;
                    } else {
                        var31 = ((var1 = var7 - 1) << DeviceConfig.fixedPointShift) - var25 * var28 + GameEngine.FIXED_ONE - 1;
                    }

                    int var36;
                    if (var35 > 0) {
                        var36 = var4 * var30;
                    } else {
                        int var37;
                        var36 = ((var37 = var15 - 1) << DeviceConfig.fixedPointShift) - var26 * var30 + GameEngine.FIXED_ONE - 1;
                    }

                    var28 *= var32;
                    var30 *= var35;
                    int var38 = 0;
                    int var39 = var22 - var23 - var25;
                    int[] var40 = RacingGame.k_ai_aU;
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
                                        var1 = var8 >> DeviceConfig.fixedPointShift;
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
                                        var1 = var8 >> DeviceConfig.fixedPointShift;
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
                                    var1 = var8 >> DeviceConfig.fixedPointShift;
                                    var40[var38] = var19[var1 + var50];
                                    var38++;
                                    var8 += var28;
                                }
                            } else if (var1 >= 0) {
                                var41++;
                            }

                            var38 = var51 + var39;
                            var36 += var30;
//#elif DEV_S8000
        if ((var9 = um_a_136(um_a_110(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 380) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.u_ai_r.length) {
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
                            int[] var68 = RacingGame.u_ai_r;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
                                        }
                                    }
                                }
                            }

                            RacingGame.um_a_171(
                                GameEngine.graphics, var68, 0, var41 - var50 - var52, var2, var3, var41 - var50 - var52, var1 - var51 - var53 - var69, true
                            );
//#elif DEV_F480
        if ((var9 = um_a_140(um_a_112(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 230) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.u_ai_r.length) {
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
                            int[] var68 = RacingGame.u_ai_r;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
                                        }
                                    }
                                }
                            }

                            RacingGame.um_a_175(
                                GameEngine.graphics, var68, 0, var41 - var50 - var52, var2, var3, var41 - var50 - var52, var1 - var51 - var53 - var69, true
                            );
//#elif DEV_C702
        if ((var9 = um_a_137(um_a_109(var0, var1, false, ((var6) != 0)))) != null) {
            if (var9.u_z_a) {
                if ((var6 == 0)) {
                    int var10 = var5;
                    int var11 = var4;
                    int var12 = var3;
                    var1 = var2;
                    UCls_c var13 = var9;
                    Image[] var14;
                    var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                    if (var1 > GameEngine.FIXED_ONE) {
                        var1 = GameEngine.FIXED_ONE;
                    }

                    var8 = (var7 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                    short[] var15 = var13.u_as_a;
                    var2 = var12 + var15[var8 + 2];
                    var3 = var11 + var15[var8 + 3];
                    Image var16;
                    GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
                    return;
                }

                int var17 = var5;
                int var18 = var4;
                int var19 = var3;
                var1 = var2;
                UCls_c var20 = var9;
                var5 = var9.u_aaimage_a[u_i_c].length;
                var6 = (1 << DeviceConfig.fixedPointShift) / var5;
                var8 = (var7 = var1 / var6) * var6;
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

                        int var32 = (var24 - var23) * (var1 - var8) / var6;
                        var3 += var32;
                        Image var33;
                        GameEngine.drawRegion(
                            var33 = var20.u_aaimage_a[u_i_c][var22],
                            0,
                            0,
                            var33.getWidth(),
                            var33.getHeight(),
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
                var1 = var2;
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

                int[] var42 = null;
                byte[] var43 = null;
                int[] var44 = null;
                int[] var45 = null;
                if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                    if (var7 > var39.u_aai_a.length - 1) {
                        var7 = 0;
                    }

                    var42 = var39.u_aai_a[var7];
                    if (((var40) != 0)) {
                        if (var7 + 1 <= var39.u_aai_a.length - 1) {
                            if (var41 != -1) {
                                var44 = new int[var39.u_aai_a[var7 + 1].length];

                                for (int var46 = 0; var46 < var44.length; var46++) {
                                    var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                }
                            } else {
                                var44 = var39.u_aai_a[var7 + 1];
                            }
                        } else {
                            var40 = 0;
//#elif DEV_KURARA
        if ((var9 = um_a_137(um_a_109(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 230) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.u_ai_r.length) {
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
                            int[] var68 = RacingGame.u_ai_r;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
                                        }
                                    }
                                }
                            }

                            RacingGame.um_a_172(
                                GameEngine.graphics, var68, 0, var41 - var50 - var52, var2, var3, var41 - var50 - var52, var1 - var51 - var53 - var69, true
                            );
//#elif DEV_P100
        if ((var9 = um_a_139(um_a_111(var0, var1, false, ((var6) != 0)))) != null) {
            if (GameEngine.fixedToInt(var2 * 100) <= 230) {
                if (var9.u_z_a) {
                    if ((var6 == 0)) {
                        int var10 = var5;
                        int var11 = var4;
                        int var12 = var3;
                        var0 = var2;
                        UCls_c var13 = var9;
                        Image[] var14;
                        var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                        if (var0 > GameEngine.FIXED_ONE) {
                            var0 = GameEngine.FIXED_ONE;
                        }

                        var8 = (var7 = GameEngine.fixedToInt(var6 * var0 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                        short[] var15 = var13.u_as_a;
                        var2 = var12 + var15[var8 + 2];
                        var3 = var11 + var15[var8 + 3];
                        Image var16;
                        GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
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
                            Image var33;
                            GameEngine.drawRegion(
                                var33 = var20.u_aaimage_a[u_i_c][var22],
                                0,
                                0,
                                var33.getWidth(),
                                var33.getHeight(),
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

                    int[] var42 = null;
                    byte[] var43 = null;
                    int[] var44 = null;
                    int[] var45 = null;
                    if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                        if (var7 > var39.u_aai_a.length - 1) {
                            var7 = 0;
                        }

                        var42 = var39.u_aai_a[var7];
                        if (((var40) != 0)) {
                            if (var7 + 1 <= var39.u_aai_a.length - 1) {
                                if (var41 != -1) {
                                    var44 = new int[var39.u_aai_a[var7 + 1].length];

                                    for (int var46 = 0; var46 < var44.length; var46++) {
                                        var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                    }
                                } else {
                                    var44 = var39.u_aai_a[var7 + 1];
                                }
                            } else {
                                var40 = 0;
                            }
                        }

                        var43 = var39.u_ab_a;
                    } else {
                        var45 = var39.u_ai_a;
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

                        if ((var41 - var50 - var52) * (var1 - var51 - var53) < RacingGame.u_ai_r.length) {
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
                            int[] var68 = RacingGame.u_ai_r;
                            int var69 = 0;
                            if (var43 != null) {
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
                                                int var73 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                                var68[var66] = var73 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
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
                                                var68[var66] = var42[var43[var49 + var40] & 0xFF];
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
                                            var68[var66] = var45[var49 + var40];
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
                                        var68[var80] &= var35 << 24 | 16777215;
                                    }
                                } else {
                                    for (int var81 = 0; var81 < var79; var81++) {
                                        if (var68[var81] != 16711935) {
                                            var68[var81] = -16777216;
                                        }
                                    }
                                }
                            }

                            RacingGame.um_a_174(
                                GameEngine.graphics, var68, 0, var41 - var50 - var52, var2, var3, var41 - var50 - var52, var1 - var51 - var53 - var69, true
                            );
//#elif DEV_X1
        if ((var9 = um_a_141(um_a_115(var0, var1, false, ((var6) != 0)))) != null) {
            if (var9.u_z_a) {
                if ((var6 == 0)) {
                    int var10 = var5;
                    int var11 = var4;
                    int var12 = var3;
                    var1 = var2;
                    UCls_c var13 = var9;
                    Image[] var14;
                    var6 = (var14 = var9.u_aaimage_a[u_i_c]).length;
                    if (var1 > GameEngine.FIXED_ONE) {
                        var1 = GameEngine.FIXED_ONE;
                    }

                    var8 = (var7 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
                    short[] var15 = var13.u_as_a;
                    var2 = var12 + var15[var8 + 2];
                    var3 = var11 + var15[var8 + 3];
                    Image var16;
                    GameEngine.drawRegion(var16 = var14[var7], 0, 0, var16.getWidth(), var16.getHeight(), AnimatedSprite.u_ai_c[var10], var2, var3, 20);
                    return;
                }

                int var17 = var5;
                int var18 = var4;
                int var19 = var3;
                var1 = var2;
                UCls_c var20 = var9;
                var5 = var9.u_aaimage_a[u_i_c].length;
                var6 = (1 << DeviceConfig.fixedPointShift) / var5;
                var8 = (var7 = var1 / var6) * var6;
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

                        int var32 = (var24 - var23) * (var1 - var8) / var6;
                        var3 += var32;
                        Image var33;
                        GameEngine.drawRegion(
                            var33 = var20.u_aaimage_a[u_i_c][var22],
                            0,
                            0,
                            var33.getWidth(),
                            var33.getHeight(),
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
                var1 = var2;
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

                int[] var42 = null;
                byte[] var43 = null;
                int[] var44 = null;
                int[] var45 = null;
                if (var39.u_ab_a != null && (var39.u_ai_a == null || var7 != var39.u_i_a)) {
                    if (var7 > var39.u_aai_a.length - 1) {
                        var7 = 0;
                    }

                    var42 = var39.u_aai_a[var7];
                    if (((var40) != 0)) {
                        if (var7 + 1 <= var39.u_aai_a.length - 1) {
                            if (var41 != -1) {
                                var44 = new int[var39.u_aai_a[var7 + 1].length];

                                for (int var46 = 0; var46 < var44.length; var46++) {
                                    var44[var46] = (var39.u_aai_a[var7 + 1][var46] & 0xFF) * var41 >> 8;
                                }
                            } else {
                                var44 = var39.u_aai_a[var7 + 1];
                            }
                        } else {
                            var40 = 0;
//#else
        if ((var9 = um_a_139(um_a_109(var0, var1, false, var6))) != null) {
            var6 = (var8 != 0);
            int var10 = var7;
            int var11 = var5;
            int var12 = var4;
            int var13 = var3;
            var1 = var2;
            UCls_c var14 = var9;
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

                if ((var22 - var23 - var25) * (var21 - var24 - var26) < RacingGame.u_ai_r.length) {
                    if (var22 - var23 - var25 <= 0 || var21 - var24 - var26 <= 0) {
                        return;
                    }

                    var27 = var31;
                    var4 = var4;
                    var30 = var28 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                    if (var32 > 0) {
                        var31 = var27 * var28;
                    } else {
                        var31 = ((var1 = var7 - 1) << DeviceConfig.fixedPointShift) - var25 * var28 + GameEngine.FIXED_ONE - 1;
                    }

                    int var36;
                    if (var35 > 0) {
                        var36 = var4 * var30;
                    } else {
                        int var37;
                        var36 = ((var37 = var15 - 1) << DeviceConfig.fixedPointShift) - var26 * var30 + GameEngine.FIXED_ONE - 1;
                    }

                    var28 *= var32;
                    var30 *= var35;
                    int var38 = 0;
                    int var39 = var22 - var23 - var25;
                    int[] var40 = RacingGame.u_ai_r;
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
                                        var1 = var8 >> DeviceConfig.fixedPointShift;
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
                                        var1 = var8 >> DeviceConfig.fixedPointShift;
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
                                    var1 = var8 >> DeviceConfig.fixedPointShift;
                                    var40[var38] = var19[var1 + var50];
                                    var38++;
                                    var8 += var28;
                                }
                            } else if (var1 >= 0) {
                                var41++;
                            }

                            var38 = var51 + var39;
                            var36 += var30;
//#endif
                        }
                    }
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000
//#elif DEV_KE970

                    var43 = var39.u_ab_a;
                } else {
                    var45 = var39.u_ai_a;
                }

                int var47 = var39.u_as_a[0] & '\uffff';
                var7 = var39.u_as_a[1] & '\uffff';
                int var48 = var39.u_as_a[2];
                int var49 = var39.u_as_a[3];
                int var50 = 0;
                int var51 = 0;
                int var52 = 0;
                int var53 = 0;
                int var54 = GameEngine.fixedToInt(var48 * var1);
                int var55 = GameEngine.fixedToInt(var49 * var1);
                int var56 = GameEngine.fixedToInt((var47 + var48) * var1);
                var48 = GameEngine.fixedToInt((var7 + var49) * var1);
                var41 = var56 - var54;
                var0 = var48 - var55;
                if (var41 != 0 && var0 != 0) {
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
                        var56 = var0 - var53;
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

                        var4 = var0 - 1 - var53;
                        var56 = var51 - 1;
                        var59 = -1;
                        var3 = var37 - var48;
                    }

                    if ((var41 - var50 - var52) * (var0 - var51 - var53) < RacingGame.u_ai_w.length) {
                        if (var41 - var50 - var52 <= 0 || var0 - var51 - var53 <= 0) {
                            return;
                        }

                        var48 = var49;
                        var4 = var4;
                        int var60;
                        int var61 = var60 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                        int var62;
                        if (var57 > 0) {
                            var62 = var48 * var60;
                        } else {
                            var62 = ((var49 = var47 - 1) << DeviceConfig.fixedPointShift) - var52 * var60 + GameEngine.FIXED_ONE - 1;
                        }

                        int var63;
                        if (var59 > 0) {
                            var63 = var4 * var61;
                        } else {
                            int var64;
                            var63 = ((var64 = var7 - 1) << DeviceConfig.fixedPointShift) - var53 * var61 + GameEngine.FIXED_ONE - 1;
                        }

                        var1 = var60 * var57;
                        var61 *= var59;
                        int var65 = 0;
                        int var66 = var41 - var50 - var52;
                        int[] var67 = RacingGame.u_ai_w;
                        int var68 = 0;
                        if (var43 != null) {
                            int var69 = var4;
                            if (((var40) != 0)) {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var70 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var71 = var48; var71 != var58; var71 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            int var72 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                            var67[var65] = var72 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var70 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            } else {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var73 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var74 = var48; var74 != var58; var74 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            var67[var65] = var42[var43[var49 + var40] & 0xFF];
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var73 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            }
                        } else {
                            for (int var75 = var4; var75 != var56; var75 += var59) {
                                var55 = GameEngine.fixedToInt(var63);
                                var4 = var62;
                                var40 = var55 * var47;
                                int var76 = var65;
                                if (var55 >= 0 && var55 < var7) {
                                    for (int var77 = var48; var77 != var58; var77 += var57) {
                                        var49 = var4 >> DeviceConfig.fixedPointShift;
                                        var67[var65] = var45[var49 + var40];
                                        var65++;
                                        var4 += var1;
                                    }
                                } else if (var55 >= 0) {
                                    var68++;
                                }

                                var65 = var76 + var66;
                                var63 += var61;
                            }
                        }

                        int var78 = (var41 - var50 - var52) * (var0 - var51 - var53 - var68);
                        if (var34) {
                            if (var35 != -1) {
                                for (int var79 = 0; var79 < var78; var79++) {
                                    var67[var79] &= var35 << 24 | 16777215;
                                }
                            } else {
                                for (int var80 = 0; var80 < var78; var80++) {
                                    if (var67[var80] != 16711935) {
                                        var67[var80] = -16777216;
                                    }
                                }
                            }
                        }

                        int var81 = var41 - var50 - var52;
                        int var82 = var41 - var50 - var52;
                        int var83 = var0 - var51 - var53 - var68;
                        int var84 = var82;
                        int var85 = var3;
                        int var86 = var2;
                        int var87 = var81;
                        int[] var88 = var67;
                        Graphics var89 = GameEngine.graphics;
                        GameEngine.um_a_170(GameEngine.graphics, var88, 0, var87, var86, var85, var84, var83, true, true, 0);
                    }
//#elif DEV_KS360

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

                    if ((var22 - var23 - var25) * (var21 - var24 - var26) < RacingGame.u_ai_r.length) {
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
                        int[] var41 = RacingGame.u_ai_r;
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
                        GameEngine.um_a_170(GameEngine.graphics, var64, 0, var63, var62, var61, var60, var59, true, true, 0);
                    }
//#elif DEV_SGHI900

                    int var53 = (var22 - var23 - var25) * (var21 - var24 - var26 - var41);
                    if (var6) {
                        if (var10 != -1) {
                            for (int var54 = 0; var54 < var53; var54++) {
                                var40[var54] &= var10 << 24 | 16777215;
                            }
                        } else {
                            for (int var55 = 0; var55 < var53; var55++) {
                                if (var40[var55] != 16711935) {
                                    var40[var55] = -16777216;
                                }
                            }
                        }
                    }

                    int var56 = var22 - var23 - var25;
                    int var57 = var22 - var23 - var25;
                    int var58 = var21 - var24 - var26 - var41;
                    int var59 = var57;
                    int var60 = var3;
                    int var61 = var2;
                    int var62 = var56;
                    int[] var63 = var40;
                    Graphics var64 = GameEngine.graphics;
                    GameEngine.um_a_172(GameEngine.graphics, var63, 0, var62, var61, var60, var59, var58, true, true, 0);
//#elif DEV_C702

                    var43 = var39.u_ab_a;
                } else {
                    var45 = var39.u_ai_a;
                }

                int var47 = var39.u_as_a[0] & '\uffff';
                var7 = var39.u_as_a[1] & '\uffff';
                int var48 = var39.u_as_a[2];
                int var49 = var39.u_as_a[3];
                int var50 = 0;
                int var51 = 0;
                int var52 = 0;
                int var53 = 0;
                int var54 = GameEngine.fixedToInt(var48 * var1);
                int var55 = GameEngine.fixedToInt(var49 * var1);
                int var56 = GameEngine.fixedToInt((var47 + var48) * var1);
                var48 = GameEngine.fixedToInt((var7 + var49) * var1);
                var41 = var56 - var54;
                var0 = var48 - var55;
                if (var41 != 0 && var0 != 0) {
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
                        var56 = var0 - var53;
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

                        var4 = var0 - 1 - var53;
                        var56 = var51 - 1;
                        var59 = -1;
                        var3 = var37 - var48;
                    }

                    if ((var41 - var50 - var52) * (var0 - var51 - var53) < RacingGame.u_ai_w.length) {
                        if (var41 - var50 - var52 <= 0 || var0 - var51 - var53 <= 0) {
                            return;
                        }

                        var48 = var49;
                        var4 = var4;
                        int var60;
                        int var61 = var60 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                        int var62;
                        if (var57 > 0) {
                            var62 = var48 * var60;
                        } else {
                            var62 = ((var49 = var47 - 1) << DeviceConfig.fixedPointShift) - var52 * var60 + GameEngine.FIXED_ONE - 1;
                        }

                        int var63;
                        if (var59 > 0) {
                            var63 = var4 * var61;
                        } else {
                            int var64;
                            var63 = ((var64 = var7 - 1) << DeviceConfig.fixedPointShift) - var53 * var61 + GameEngine.FIXED_ONE - 1;
                        }

                        var1 = var60 * var57;
                        var61 *= var59;
                        int var65 = 0;
                        int var66 = var41 - var50 - var52;
                        int[] var67 = RacingGame.u_ai_w;
                        int var68 = 0;
                        if (var43 != null) {
                            int var69 = var4;
                            if (((var40) != 0)) {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var70 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var71 = var48; var71 != var58; var71 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            int var72 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                            var67[var65] = var72 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var70 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            } else {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var73 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var74 = var48; var74 != var58; var74 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            var67[var65] = var42[var43[var49 + var40] & 0xFF];
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var73 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            }
                        } else {
                            for (int var75 = var4; var75 != var56; var75 += var59) {
                                var55 = GameEngine.fixedToInt(var63);
                                var4 = var62;
                                var40 = var55 * var47;
                                int var76 = var65;
                                if (var55 >= 0 && var55 < var7) {
                                    for (int var77 = var48; var77 != var58; var77 += var57) {
                                        var49 = var4 >> DeviceConfig.fixedPointShift;
                                        var67[var65] = var45[var49 + var40];
                                        var65++;
                                        var4 += var1;
                                    }
                                } else if (var55 >= 0) {
                                    var68++;
                                }

                                var65 = var76 + var66;
                                var63 += var61;
                            }
                        }

                        int var78 = (var41 - var50 - var52) * (var0 - var51 - var53 - var68);
                        if (var34) {
                            if (var35 != -1) {
                                for (int var79 = 0; var79 < var78; var79++) {
                                    var67[var79] &= var35 << 24 | 16777215;
                                }
                            } else {
                                for (int var80 = 0; var80 < var78; var80++) {
                                    if (var67[var80] != 16711935) {
                                        var67[var80] = -16777216;
                                    }
                                }
                            }
                        }

                        int var81 = var41 - var50 - var52;
                        int var82 = var41 - var50 - var52;
                        int var83 = var0 - var51 - var53 - var68;
                        int var84 = var82;
                        int var85 = var3;
                        int var86 = var2;
                        int var87 = var81;
                        int[] var88 = var67;
                        Graphics var89 = GameEngine.graphics;
                        GameEngine.um_a_171(GameEngine.graphics, var88, 0, var87, var86, var85, var84, var83, true, true, 0);
                    }
//#elif DEV_X1

                    var43 = var39.u_ab_a;
                } else {
                    var45 = var39.u_ai_a;
                }

                int var47 = var39.u_as_a[0] & '\uffff';
                var7 = var39.u_as_a[1] & '\uffff';
                int var48 = var39.u_as_a[2];
                int var49 = var39.u_as_a[3];
                int var50 = 0;
                int var51 = 0;
                int var52 = 0;
                int var53 = 0;
                int var54 = GameEngine.fixedToInt(var48 * var1);
                int var55 = GameEngine.fixedToInt(var49 * var1);
                int var56 = GameEngine.fixedToInt((var47 + var48) * var1);
                var48 = GameEngine.fixedToInt((var7 + var49) * var1);
                var41 = var56 - var54;
                var0 = var48 - var55;
                if (var41 != 0 && var0 != 0) {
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
                        var56 = var0 - var53;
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

                        var4 = var0 - 1 - var53;
                        var56 = var51 - 1;
                        var59 = -1;
                        var3 = var37 - var48;
                    }

                    if ((var41 - var50 - var52) * (var0 - var51 - var53) < RacingGame.u_ai_r.length) {
                        if (var41 - var50 - var52 <= 0 || var0 - var51 - var53 <= 0) {
                            return;
                        }

                        var48 = var49;
                        var4 = var4;
                        int var60;
                        int var61 = var60 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                        int var62;
                        if (var57 > 0) {
                            var62 = var48 * var60;
                        } else {
                            var62 = ((var49 = var47 - 1) << DeviceConfig.fixedPointShift) - var52 * var60 + GameEngine.FIXED_ONE - 1;
                        }

                        int var63;
                        if (var59 > 0) {
                            var63 = var4 * var61;
                        } else {
                            int var64;
                            var63 = ((var64 = var7 - 1) << DeviceConfig.fixedPointShift) - var53 * var61 + GameEngine.FIXED_ONE - 1;
                        }

                        var1 = var60 * var57;
                        var61 *= var59;
                        int var65 = 0;
                        int var66 = var41 - var50 - var52;
                        int[] var67 = RacingGame.u_ai_r;
                        int var68 = 0;
                        if (var43 != null) {
                            int var69 = var4;
                            if (((var40) != 0)) {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var70 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var71 = var48; var71 != var58; var71 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            int var72 = (var44[var43[var49 + var40] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                            var67[var65] = var72 + (var42[var43[var49 + var40] & 0xFF] & 16777215);
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var70 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            } else {
                                while (var69 != var56) {
                                    var55 = GameEngine.fixedToInt(var63);
                                    var4 = var62;
                                    var40 = var55 * var47;
                                    int var73 = var65;
                                    if (var55 >= 0 && var55 < var7) {
                                        for (int var74 = var48; var74 != var58; var74 += var57) {
                                            var49 = var4 >> DeviceConfig.fixedPointShift;
                                            var67[var65] = var42[var43[var49 + var40] & 0xFF];
                                            var65++;
                                            var4 += var1;
                                        }
                                    } else if (var55 >= 0) {
                                        var68++;
                                    }

                                    var65 = var73 + var66;
                                    var63 += var61;
                                    var69 += var59;
                                }
                            }
                        } else {
                            for (int var75 = var4; var75 != var56; var75 += var59) {
                                var55 = GameEngine.fixedToInt(var63);
                                var4 = var62;
                                var40 = var55 * var47;
                                int var76 = var65;
                                if (var55 >= 0 && var55 < var7) {
                                    for (int var77 = var48; var77 != var58; var77 += var57) {
                                        var49 = var4 >> DeviceConfig.fixedPointShift;
                                        var67[var65] = var45[var49 + var40];
                                        var65++;
                                        var4 += var1;
                                    }
                                } else if (var55 >= 0) {
                                    var68++;
                                }

                                var65 = var76 + var66;
                                var63 += var61;
                            }
                        }

                        int var78 = (var41 - var50 - var52) * (var0 - var51 - var53 - var68);
                        if (var34) {
                            if (var35 != -1) {
                                for (int var79 = 0; var79 < var78; var79++) {
                                    var67[var79] &= var35 << 24 | 16777215;
                                }
                            } else {
                                for (int var80 = 0; var80 < var78; var80++) {
                                    if (var67[var80] != 16711935) {
                                        var67[var80] = -16777216;
                                    }
                                }
                            }
                        }

                        int var81 = var41 - var50 - var52;
                        int var82 = var41 - var50 - var52;
                        int var83 = var0 - var51 - var53 - var68;
                        int var84 = var82;
                        int var85 = var3;
                        int var86 = var2;
                        int var87 = var81;
                        int[] var88 = var67;
                        Graphics var89 = GameEngine.graphics;
                        GameEngine.um_a_176(GameEngine.graphics, var88, 0, var87, var86, var85, var84, var83, true, true, 0);
                    }
//#else

                    int var53 = (var22 - var23 - var25) * (var21 - var24 - var26 - var41);
                    if (var6) {
                        if (var10 != -1) {
                            for (int var54 = 0; var54 < var53; var54++) {
                                var40[var54] &= var10 << 24 | 16777215;
                            }
                        } else {
                            for (int var55 = 0; var55 < var53; var55++) {
                                if (var40[var55] != 16711935) {
                                    var40[var55] = -16777216;
                                }
                            }
                        }
                    }

                    RacingGame.u_directGraphics_a
                        .drawPixels(var40, true, 0, var22 - var23 - var25, var2, var3, var22 - var23 - var25, var21 - var24 - var26 - var41, 0, 8888);
//#endif
                }
            }
        }
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000
    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_96(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_KE970
    public static boolean um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_93(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_KM900 || DEV_KURARA
    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_94(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_KS360
    public static boolean um_a_90(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_92(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_F480 || DEV_GTM8800
    public static boolean um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_97(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_SGHI900
    public static boolean um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_96(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_C702
    public static boolean um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_94(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#elif DEV_X1
    public static boolean um_a_99(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_101(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#else
    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return um_a_95(var0, 0, var2, var3, var4, var5, var6, var7, true, false, 255);
//#endif
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900
    public static boolean um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#elif DEV_KE970
    public static boolean um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
    public static boolean um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#elif DEV_KS360
    public static boolean um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#elif DEV_F480 || DEV_GTM8800
    public static boolean um_a_97(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#elif DEV_X1
    public static boolean um_a_101(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#else
    public static boolean um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#endif
        UCls_c var11;
//#if DEV_S40V6C300
        if ((var11 = um_a_140(um_a_111(var0, var1, true, var8))) == null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        if ((var11 = um_a_135(um_a_109(var0, var1, true, var8))) == null) {
//#elif DEV_KE970
        if ((var11 = um_a_136(um_a_108(var0, var1, true, var8))) == null) {
//#elif DEV_KS360
        if ((var11 = um_a_136(um_a_106(var0, var1, true, var8))) == null) {
//#elif DEV_GTM8800
        if ((var11 = um_a_138(um_a_112(var0, var1, true, var8))) == null) {
//#elif DEV_SGHI900
        if ((var11 = um_a_137(um_a_110(var0, var1, true, var8))) == null) {
//#elif DEV_S8000
        if ((var11 = um_a_136(um_a_110(var0, var1, true, var8))) == null) {
//#elif DEV_F480
        if ((var11 = um_a_140(um_a_112(var0, var1, true, var8))) == null) {
//#elif DEV_C702 || DEV_KURARA
        if ((var11 = um_a_137(um_a_109(var0, var1, true, var8))) == null) {
//#elif DEV_P100
        if ((var11 = um_a_139(um_a_111(var0, var1, true, var8))) == null) {
//#elif DEV_X1
        if ((var11 = um_a_141(um_a_115(var0, var1, true, var8))) == null) {
//#else
        if ((var11 = um_a_139(um_a_109(var0, var1, true, var8))) == null) {
//#endif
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
//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900
        um_a_98(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#elif DEV_KE970
        um_a_95(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
        um_a_96(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#elif DEV_KS360
        um_a_94(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#elif DEV_F480 || DEV_GTM8800
        um_a_99(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#elif DEV_X1
        um_a_103(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#else
        um_a_97(var0, var17, var2, var3, var4, var11.u_as_b[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#endif
        return var12;
    }

//#if DEV_S40V5600KB
    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_139(um_a_109(55, var1, true, false));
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
//#elif DEV_P100 || DEV_S40V6C300 || DEV_S8000
    public static void um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_GS290 || DEV_KP500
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
//#elif DEV_KE970
    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_136(um_a_108(53, var1, true, false));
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
        um_a_95(53, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_KM900 || DEV_KURARA
    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_KS360
    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_136(um_a_106(55, var1, true, false));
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
        um_a_94(55, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_89(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_F480 || DEV_GTM8800
    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_SGHI900
    public static void um_a_95(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_137(um_a_110(55, var1, true, false));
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
        um_a_98(55, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_C702
    public static void um_a_93(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_137(um_a_109(53, var1, true, false));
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
        um_a_96(53, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#elif DEV_X1
    public static void um_a_100(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_141(um_a_115(54, var1, true, false));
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
        um_a_103(54, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#else
    public static void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        UCls_c var11 = um_a_139(um_a_109(67, var1, true, false));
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
        um_a_97(67, var13, var4, var5, var6, var11.u_as_b[var12 * 5 + 3] ^ var7, false, 0, false);
    }

    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean param9) { int var9 = param9 ? 1 : 0;
//#endif
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            var1 = DeviceConfig.screenWidth;
            var9 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < var1) {
                UCls_c var10;
//#if DEV_S40V6C300
                if ((var10 = um_a_140(um_a_111(var0, 0, false, true))) != null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
                if ((var10 = um_a_135(um_a_109(var0, 0, false, true))) != null) {
//#elif DEV_KE970
                if ((var10 = um_a_136(um_a_108(var0, 0, false, true))) != null) {
//#elif DEV_KS360
                if ((var10 = um_a_136(um_a_106(var0, 0, false, true))) != null) {
//#elif DEV_GTM8800
                if ((var10 = um_a_138(um_a_112(var0, 0, false, true))) != null) {
//#elif DEV_SGHI900
                if ((var10 = um_a_137(um_a_110(var0, 0, false, true))) != null) {
//#elif DEV_S8000
                if ((var10 = um_a_136(um_a_110(var0, 0, false, true))) != null) {
//#elif DEV_F480
                if ((var10 = um_a_140(um_a_112(var0, 0, false, true))) != null) {
//#elif DEV_C702 || DEV_KURARA
                if ((var10 = um_a_137(um_a_109(var0, 0, false, true))) != null) {
//#elif DEV_P100
                if ((var10 = um_a_139(um_a_111(var0, 0, false, true))) != null) {
//#elif DEV_X1
                if ((var10 = um_a_141(um_a_115(var0, 0, false, true))) != null) {
//#else
                if ((var10 = um_a_139(um_a_109(var0, 0, false, true))) != null) {
//#endif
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
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                            if ((var5 = var4 * var15) < RacingGame.k_ai_aU.length) {
//#elif CFG_hasModuleRemapTables
                            if ((var5 = var4 * var15) < RacingGame.u_ai_w.length) {
//#else
                            if ((var5 = var4 * var15) < RacingGame.u_ai_r.length) {
//#endif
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
//#if DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                                int[] var30 = RacingGame.k_ai_aU;
//#elif CFG_hasModuleRemapTables
                                int[] var30 = RacingGame.u_ai_w;
//#else
                                int[] var30 = RacingGame.u_ai_r;
//#endif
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

//#if DEV_GTM8800 || DEV_S40V6C300
                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_174(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
//#elif DEV_C702 || DEV_GS290 || DEV_KP500
                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_171(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
//#elif DEV_KE970 || DEV_KM900 || DEV_KS360
                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_170(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
//#elif DEV_SGHI900
                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_172(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
//#elif DEV_S8000
                                RacingGame.um_a_171(GameEngine.graphics, var30, 0, var15, var2, var26, var15, var4, true);
//#elif DEV_F480
                                RacingGame.um_a_175(GameEngine.graphics, var30, 0, var15, var2, var26, var15, var4, true);
//#elif DEV_KURARA
                                RacingGame.um_a_172(GameEngine.graphics, var30, 0, var15, var2, var26, var15, var4, true);
//#elif DEV_P100
                                RacingGame.um_a_174(GameEngine.graphics, var30, 0, var15, var2, var26, var15, var4, true);
//#elif DEV_X1
                                var6 = var4;
                                var5 = var15;
                                var4 = var26;
                                var3 = var2;
                                var2 = var15;
                                int[] var43 = var30;
                                Graphics var44 = GameEngine.graphics;
                                GameEngine.um_a_176(GameEngine.graphics, var43, 0, var2, var3, var4, var5, var6, true, true, 0);
//#else
                                RacingGame.u_directGraphics_a.drawPixels(var30, true, 0, var15, var2, var26, var15, var4, 0, 8888);
//#endif
                            }
                        }
                    }
                }
            }
        }
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000
    public static int um_a_84(int var0, int var1, int var2, int var3) {
        return um_a_101(var0, var1, 1, var3, false);
//#elif DEV_GS290 || DEV_KP500
    public static int um_a_82(int var0, int var1, int var2, int var3) {
        return um_a_100(var0, var1, 1, var3, false);
//#elif DEV_KE970
    public static int um_a_81(int var0, int var1, int var2, int var3) {
        return um_a_98(var0, var1, 1, var3, false);
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
    public static int um_a_82(int var0, int var1, int var2, int var3) {
        return um_a_99(var0, var1, 1, var3, false);
//#elif DEV_KS360
    public static int um_a_80(int var0, int var1, int var2, int var3) {
        return um_a_97(var0, var1, 1, var3, false);
//#elif DEV_F480 || DEV_GTM8800
    public static int um_a_84(int var0, int var1, int var2, int var3) {
        return um_a_102(var0, var1, 1, var3, false);
//#elif DEV_SGHI900
    public static int um_a_83(int var0, int var1, int var2, int var3) {
        return um_a_101(var0, var1, 1, var3, false);
//#elif DEV_X1
    public static int um_a_88(int var0, int var1, int var2, int var3) {
        return um_a_106(var0, var1, 1, var3, false);
//#else
    public static int um_a_83(int var0, int var1, int var2, int var3) {
        return um_a_100(var0, var1, 1, var3, false);
//#endif
    }

//#if DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900
    public static int um_a_101(int var0, int var1, int var2, int var3, boolean var4) {
//#elif DEV_KE970
    public static int um_a_98(int var0, int var1, int var2, int var3, boolean var4) {
//#elif DEV_C702 || DEV_KM900 || DEV_KURARA
    public static int um_a_99(int var0, int var1, int var2, int var3, boolean var4) {
//#elif DEV_KS360
    public static int um_a_97(int var0, int var1, int var2, int var3, boolean var4) {
//#elif DEV_F480 || DEV_GTM8800
    public static int um_a_102(int var0, int var1, int var2, int var3, boolean var4) {
//#elif DEV_X1
    public static int um_a_106(int var0, int var1, int var2, int var3, boolean var4) {
//#else
    public static int um_a_100(int var0, int var1, int var2, int var3, boolean var4) {
//#endif
        UCls_c var5;
//#if DEV_S40V6C300
        if ((var5 = um_a_140(um_a_111(var0, var1, false, var4))) == null) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
        if ((var5 = um_a_135(um_a_109(var0, var1, false, var4))) == null) {
//#elif DEV_KE970
        if ((var5 = um_a_136(um_a_108(var0, var1, false, var4))) == null) {
//#elif DEV_KS360
        if ((var5 = um_a_136(um_a_106(var0, var1, false, var4))) == null) {
//#elif DEV_GTM8800
        if ((var5 = um_a_138(um_a_112(var0, var1, false, var4))) == null) {
//#elif DEV_SGHI900
        if ((var5 = um_a_137(um_a_110(var0, var1, false, var4))) == null) {
//#elif DEV_S8000
        if ((var5 = um_a_136(um_a_110(var0, var1, false, var4))) == null) {
//#elif DEV_F480
        if ((var5 = um_a_140(um_a_112(var0, var1, false, var4))) == null) {
//#elif DEV_C702 || DEV_KURARA
        if ((var5 = um_a_137(um_a_109(var0, var1, false, var4))) == null) {
//#elif DEV_P100
        if ((var5 = um_a_139(um_a_111(var0, var1, false, var4))) == null) {
//#elif DEV_X1
        if ((var5 = um_a_141(um_a_115(var0, var1, false, var4))) == null) {
//#else
        if ((var5 = um_a_139(um_a_109(var0, var1, false, var4))) == null) {
//#endif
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

//#if DEV_S40V6C300
    public static void um_a_65() {
//#elif DEV_GS290 || DEV_KP500
    public static void um_b_238() {
//#elif DEV_KE970
    public static void um_a_62() {
//#elif DEV_KM900
    public static void um_b_241() {
//#elif DEV_KS360 || DEV_KURARA
    public static void um_a_61() {
//#elif DEV_GTM8800
    public static void um_b_242() {
//#elif DEV_SGHI900
    public static void um_b_235() {
//#elif DEV_C702 || DEV_F480 || DEV_P100 || DEV_S8000
    public static void um_a_63() {
//#elif DEV_X1
    public static void um_a_68() {
//#else
    public static void um_b_222() {
//#endif
        u_i_c = 0;
//#if DEV_GS290 || DEV_KM900 || DEV_KP500
//#else
        u_z_c = false;
//#endif
        u_i_d = -1;
    }

//#if DEV_S40V6C300
    public static void um_a_73(int var0) {
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    public static void um_a_70(int var0) {
//#elif DEV_KS360
    public static void um_a_69(int var0) {
//#elif DEV_C702 || DEV_SGHI900
    public static void um_a_71(int var0) {
//#elif DEV_X1
    public static void um_a_76(int var0) {
//#else
    public static void um_a_72(int var0) {
//#endif
        u_i_c = var0;
    }

//#if DEV_F480 || DEV_GTM8800 || DEV_S40V6C300
    public static void um_a_123(int var0, boolean var1, int var2) {
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    public static void um_a_120(int var0, boolean var1, int var2) {
//#elif CFG_screenHeight_304
    public static void um_a_119(int var0, boolean var1, int var2) {
//#elif DEV_S8000
    public static void um_a_121(int var0, boolean var1, int var2) {
//#elif DEV_X1
    public static void um_a_126(int var0, boolean var1, int var2) {
//#else
    public static void um_a_122(int var0, boolean var1, int var2) {
//#endif
        u_i_c = var0;
//#if DEV_GS290 || DEV_KM900 || DEV_KP500
//#else
        u_z_c = var1;
//#endif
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

//#endif