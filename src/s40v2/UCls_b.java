//#if DEV_S40V2AN6101
import java.io.ByteArrayInputStream;
//#else
import com.nokia.mid.sound.Sound;
//#endif
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
//#if DEV_S40V2AN6101
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
//#else
//#endif

//#if DEV_S40V2AN6101
final class UCls_b implements PlayerListener {
//#else
final class UCls_b {
//#endif
    private static byte[] u_ab_a_b;
    private static InputStream u_inputStream_a;
    private static String u_str_a;
    private static int u_i_a_b;
    private static int[] u_ai_a_b;
    private static int u_i_b_b;
    private static int[] u_ai_b_b;
    private static int u_i_c_b;
//#if DEV_S40V2AN6101
    private static int u_i_d_b;
    private static String[] u_astr_a = new String[]{
        "unknown",
        "audio/x-wav",
        "audio/midi",
        "audio/mpeg",
        "ott",
        "audio/amr",
        "application/x-smaf",
        "audio/basic",
        "audio/x-vorbis",
        "audio/3gpp",
        "audio/amr-wb",
        "audio/amr-wb+",
        "audio/x-gsm",
        "audio/x-gsmefr",
        "audio/qcelp",
        "audio/spmidi",
        "audio/x-realaudio",
        "audio/x-aiff",
        "audio/x-ms-wma"
    };
//#else
//#endif
    private static Random u_random_a;
    private static short[] u_as_a_b;
//#if DEV_S40V2AN6101
    private static int u_i_e_b;
//#else
    private static int u_i_d_b;
//#endif
    private static byte[][] u_aab_a;
//#if DEV_S40V2AN6101
    private static int u_i_f_b;
    private static byte[][] u_aab_b;
    private static int[] u_ai_c_b;
    private static Player[] u_aplayer_a;
//#else
    private static int u_i_e_b = -1;
//#endif
    private static long u_j_a = -1L;
//#if DEV_S40V2AN6101
    private static int[] u_ai_d_b = new int[]{30222, 375, 638, 362, 225, 36002, 40930, 35000, 100, 100, 917, 521, 647};
    private static int[] u_ai_e_b;
    private static int[] u_ai_f_b;
    private static int[] u_ai_g_b;
    private static int[] u_ai_h_b;
    private static int[] u_ai_i_b;
//#else
    private static int[] u_ai_c_b = new int[]{11000, 350, 750, 362, 100, 22500, 17400, 23900, 100, 100, 550, 400, 850};
    private static Sound u_sound_a;
    private static byte[][] u_aab_b;
//#endif

    static boolean um_a_36(String var0) throws Exception {
        if (var0 == u_str_a) {
            return true;
        }

        if (u_inputStream_a != null) {
            u_inputStream_a.close();
        }

        u_str_a = var0;
        u_inputStream_a = var0.getClass().getResourceAsStream(var0);
        u_i_c_b = 0;
        u_i_a_b = um_d_99();
        u_i_b_b = 4;
        if (u_ai_a_b != null) {
            u_ai_a_b = null;
        }

        u_ai_a_b = new int[u_i_a_b + 1];
        if (u_ai_b_b != null) {
            u_ai_b_b = null;
        }

        u_ai_b_b = new int[u_i_a_b];
        u_ai_a_b[0] = 0;

        for (int var1 = 0; var1 < u_i_a_b; var1++) {
            u_ai_a_b[var1 + 1] = um_d_99();
            u_i_b_b += 4;
            u_ai_b_b[var1] = u_ai_a_b[var1 + 1] - u_ai_a_b[var1] - 1;
        }

        return true;
    }

    static void um_a_9(int var0) throws Exception {
        var0 = u_ai_a_b[var0] + u_i_b_b;
        if (u_i_c_b == var0) {
//#if DEV_S40V2AN6101
            u_i_d_b = um_c_88();
//#else
            um_c_88();
//#endif
        } else {
            if (u_i_c_b > var0) {
                u_inputStream_a = u_str_a.getClass().getResourceAsStream(u_str_a);
                u_i_c_b = 0;
            } else {
                var0 -= u_i_c_b;
            }

            um_b_74(var0);
//#if DEV_S40V2AN6101
            u_i_d_b = um_c_88();
//#else
            um_c_88();
//#endif
        }
    }

    static void um_b_74(int var0) throws Exception {
        if (u_ab_a_b == null) {
            u_ab_a_b = new byte[256];
        }

        while (var0 > 256) {
            u_inputStream_a.read(u_ab_a_b, 0, 256);
            u_i_c_b += 256;
            var0 -= 256;
        }

        if (var0 > 0) {
            u_inputStream_a.read(u_ab_a_b, 0, var0);
            u_i_c_b += var0;
        }
    }

    static void um_a_2() throws Exception {
        um_b_71();
    }

    static void um_b_71() throws Exception {
        if (u_str_a != null) {
            if (u_inputStream_a != null) {
                u_inputStream_a.close();
                u_inputStream_a = null;
            }

            u_i_c_b = -1;
            u_str_a = null;
        }
    }

    private static int um_c_88() throws Exception {
        int var0;
        if ((var0 = u_inputStream_a.read()) >= 0) {
            u_i_c_b++;
        }

        return var0;
    }

    static int um_a_64(byte[] var0, int var1, int var2) throws Exception {
        int var3 = u_inputStream_a.read(var0, var1, var2);
        u_i_c_b += var3;
        return var3;
    }

    static byte[] um_a_11(int var0) throws Exception {
        int var1 = 0;
        if (var0 >= 0 && var0 < u_i_a_b) {
            byte[] var2 = null;
            um_a_9(var0);
            var2 = new byte[u_ai_b_b[var0]];
            var1 = u_inputStream_a.read((byte[])var2);
            u_i_c_b += var1;
            return (byte[])var2;
        } else {
            return null;
        }
    }

    static int um_a_1() throws Exception {
        return um_c_88() & 0xFF;
    }

    static int um_b_70() throws Exception {
        return um_c_88() & 0xFF | (um_c_88() & 0xFF) << 8;
    }

    private static int um_d_99() throws Exception {
        return um_c_88() & 0xFF | (um_c_88() & 0xFF) << 8 | (um_c_88() & 0xFF) << 16 | (um_c_88() & 0xFF) << 24;
    }

    static Image um_a_7(int var0) throws Exception {
        byte[] var1;
        return Image.createImage(var1 = um_a_11(var0), 0, var1.length);
    }

    static void um_c_90(int var0) throws Exception {
        um_a_9(1);
        if (u_as_a_b != null) {
            u_as_a_b = null;
        }

        u_as_a_b = new short[2048];

        for (int var1 = 0; var1 < 512; var1++) {
            u_as_a_b[var1] = (short)(um_c_88() & 0xFF | (um_c_88() & 0xFF) << 8);
        }

        um_b_71();
        u_random_a = new Random(System.currentTimeMillis());
    }

    static int um_a_5(int var0) {
        return var0 << 4;
    }

    static int um_a_12(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = u_random_a.nextInt()) < 0) {
                var2 = -var2;
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int um_b_73(int var0) {
        if (var0 < 0) {
            var0 = -var0;
        }

        if ((var0 = var0 & 2047) <= 512) {
            return u_as_a_b[var0];
        } else if (var0 < 1024) {
            var0 = 1024 - var0;
            return -u_as_a_b[var0];
        } else if (var0 <= 1536) {
            var0 -= 1024;
            return -u_as_a_b[var0];
        } else {
            var0 = 512 - var0;
            return u_as_a_b[var0];
        }
    }

    static void um_d_101(int var0) throws Exception {
        um_c_89();
//#if DEV_S40V2AN6101
        u_i_e_b = 0;
//#else
        u_i_d_b = 0;
//#endif
        u_aab_a = null;
        um_a_9(0);
        if (u_aab_a != null) {
            u_aab_a = null;
        }

        u_aab_a = new byte[12][];

        for (int var1 = 0; var1 < 12; var1++) {
            int var2 = um_c_88() & 0xFF;
            if (u_aab_a[var1] != null) {
                u_aab_a[var1] = null;
            }

            u_aab_a[var1] = new byte[var2];
            um_a_64(u_aab_a[var1], 0, var2);
        }
    }

    static void um_a_13(int var0, int var1) throws Exception {
        Object var2 = null;
        um_c_89();
        um_a_9(var0);
//#if DEV_S40V2AN6101
        u_i_e_b = 0;
//#else
        u_i_d_b = 0;
//#endif
        u_aab_a = null;
//#if DEV_S40V2AN6101
        var2 = new int[(u_i_e_b = um_b_70()) + 1];
        um_b_74(0 * u_i_e_b << 1);
//#else
        var2 = new int[(u_i_d_b = um_b_70()) + 1];
        um_b_74(0 * u_i_d_b << 1);
//#endif

//#if DEV_S40V2AN6101
        for (int var3 = 0; var3 <= u_i_e_b; var3++) {
//#else
        for (int var3 = 0; var3 <= u_i_d_b; var3++) {
//#endif
            ((int[])var2)[var3] = um_b_70();
        }

//#if DEV_S40V2AN6101
        um_b_74(0 * u_i_e_b << 1);
//#else
        um_b_74(0 * u_i_d_b << 1);
//#endif
        if (u_aab_a != null) {
            u_aab_a = null;
        }

//#if DEV_S40V2AN6101
        u_aab_a = new byte[u_i_e_b][];
//#else
        u_aab_a = new byte[u_i_d_b][];
//#endif

//#if DEV_S40V2AN6101
        for (int var4 = 0; var4 < u_i_e_b; var4++) {
//#else
        for (int var4 = 0; var4 < u_i_d_b; var4++) {
//#endif
            var0 = ((int[])var2)[var4 + 1] - ((int[])var2)[var4];
            if (u_aab_a[var4] != null) {
                u_aab_a[var4] = null;
            }

            u_aab_a[var4] = new byte[var0];
            byte[] var5 = u_aab_a[var4];
            var0 = u_inputStream_a.read(var5);
            u_i_c_b += var0;
        }
    }

    static void um_c_89() {
//#if DEV_S40V2AN6101
        u_i_e_b = 0;
//#else
        u_i_d_b = 0;
//#endif
        u_aab_a = null;
    }

    static String um_a_6(int var0) {
        try {
            return new String(u_aab_a[var0], "UTF-8");
        } catch (Exception var1) {
            return null;
        }
    }

//#if DEV_S40V2AN6101
    public final void playerUpdate(Player var0, String var1, Object var2) {
        try {
            if (var1.equals("endOfMedia") || var1.equals("error")) {
                um_d_100();
            }
        } catch (Exception var3) {
        }
    }

    static void um_e_105(int var0) {
        if (u_aplayer_a != null) {
            u_aplayer_a = null;
        }

        u_aplayer_a = new Player[1];
        if (u_ai_e_b != null) {
            u_ai_e_b = null;
        }

        u_ai_e_b = new int[1];
        if (u_ai_f_b != null) {
            u_ai_f_b = null;
        }

        u_ai_f_b = new int[1];
        if (u_ai_g_b != null) {
            u_ai_g_b = null;
        }

        u_ai_g_b = new int[1];
        if (u_ai_h_b != null) {
            u_ai_h_b = null;
        }

        u_ai_h_b = new int[1];
        if (u_ai_i_b != null) {
            u_ai_i_b = null;
        }

        u_ai_i_b = new int[1];

        for (int var1 = 0; var1 < 1; var1++) {
            u_ai_g_b[0] = 0;
            u_ai_i_b[0] = 1;
            u_ai_h_b[0] = 20;
        }

        u_i_f_b = 13;
//#else
    static void um_d_100() {
//#endif
        if (u_aab_b != null) {
            u_aab_b = null;
        }

//#if DEV_S40V2AN6101
        u_aab_b = new byte[u_i_f_b][];
        if (u_ai_c_b != null) {
            u_ai_c_b = null;
        }

        u_ai_c_b = new int[u_i_f_b];
//#else
        u_aab_b = new byte[13][];
//#endif
    }

//#if DEV_S40V2AN6101
    static void um_f_108_d(int var0) throws Exception {
//#else
    static void um_e_105(int var0) {
//#endif
        if (var0 >= 0) {
//#if DEV_S40V2AN6101
            u_aab_b[var0] = um_a_11(var0);
            u_ai_c_b[var0] = u_i_d_b;
//#else
            try {
                if (u_aab_b[var0] == null) {
                    u_aab_b[var0] = um_a_11(var0);
                }
            } catch (Exception var1) {
            }

            if (u_sound_a == null) {
                try {
                    u_sound_a = new Sound(u_aab_b[var0], 1);
                } catch (Exception var2) {
                }

                u_sound_a.setGain(150);
            } else {
                u_sound_a.init(u_aab_b[var0], 1);
            }
//#endif
        }
    }

    static void um_f_108(int var0) {
        if (var0 >= 0) {
            u_aab_b[var0] = null;
//#if DEV_S40V2AN6101
            u_ai_c_b[var0] = 0;
//#else
//#endif
        }
    }

//#if DEV_S40V2AN6101
    static void um_h_112(int var0) {
        if (var0 >= 0) {
            if (u_ai_h_b[0] != 0 && GameEngine.u_i_d_e != 0) {
//#else
    static void um_g_110(int var0) {
        if (var0 >= 0 && GameEngine.u_i_d_e != 0) {
            int var1 = var0;
            if (GameEngine.u_i_d_e != 0) {
//#endif
                try {
//#if DEV_S40V2AN6101
                    if ((u_ai_e_b[0] != var0 || u_ai_g_b[0] != 1) && (var0 = var0) >= 0) {
                        um_e_104();
                        u_aplayer_a[0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_b[var0]), u_astr_a[u_ai_c_b[var0]]);
                        if (u_aplayer_a[0] != null) {
                            u_aplayer_a[0].realize();
                            u_aplayer_a[0].prefetch();
                            u_ai_g_b[0] = 1;
                            u_ai_e_b[0] = var0;
                        }
                    }

                    if (u_ai_i_b[0] == 0) {
                        u_aplayer_a[0].setLoopCount(-1);
                    } else {
                        u_aplayer_a[0].setLoopCount(u_ai_i_b[0]);
                    }

                    u_aplayer_a[0].start();
//#else
                    um_f_107();
                    um_e_105(var1);
                    u_sound_a.play(1);
                    u_i_e_b = var1;
//#endif
                    u_j_a = System.currentTimeMillis();
//#if DEV_S40V2AN6101
                } catch (Exception var1) {
//#else
                } catch (Exception var2) {
//#endif
                }
//#if DEV_S40V2AN6101

                u_ai_g_b[0] = 2;
//#else
//#endif
            }
//#if DEV_S40V2AN6101
//#else

            u_i_e_b = var0;
            u_j_a = System.currentTimeMillis();
//#endif
        }
    }

//#if DEV_S40V2AN6101
    // $VF: Could not inline inconsistent finally blocks
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static void um_d_100() {
        if (u_aplayer_a[0] != null) {
            try {
                try {
                    u_aplayer_a[0].stop();
                } catch (Exception var0) {
                }
            } catch (Throwable var1) {
                throw (Error)var1;
            }

            u_ai_g_b[0] = 1;
        }
//#else
    static void um_e_104() {
        um_f_107();
//#endif
    }

    static boolean um_a_10(int var0) {
//#if DEV_S40V2AN6101
        if (var0 < 0) {
            return false;
        } else if (u_ai_g_b[0] != 2) {
            return false;
        } else {
            return u_ai_e_b[0] != var0 ? false : var0 >= 0 && System.currentTimeMillis() - u_j_a < u_ai_d_b[var0];
        }
    }

    // $VF: Could not inline inconsistent finally blocks
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static void um_e_104() {
        if (u_aplayer_a[0] != null) {
            try {
                try {
                    u_aplayer_a[0].stop();
                    u_aplayer_a[0].close();
                } catch (Exception var0) {
                }
            } catch (Throwable var1) {
                throw (Error)var1;
            }

            u_aplayer_a[0] = null;
        }

        u_ai_g_b[0] = 0;
//#else
        return u_i_e_b != var0 ? false : u_i_e_b >= 0 && var0 >= 0 && System.currentTimeMillis() - u_j_a < u_ai_c_b[var0];
//#endif
    }

    static void um_f_107() {
//#if DEV_S40V2AN6101
        for (int var0 = 0; var0 < 1; var0++) {
            um_d_100();
//#else
        try {
            if (u_sound_a.getState() == 0) {
                u_sound_a.stop();
            }

            u_i_e_b = -1;
        } catch (Exception var0) {
//#endif
        }
//#if DEV_S40V2AN6101
//#else
    }

    static {
        String[] var0 = new String[]{
            "unknown",
            "audio/x-wav",
            "audio/midi",
            "audio/mpeg",
            "ott",
            "audio/amr",
            "application/x-smaf",
            "audio/basic",
            "audio/x-vorbis",
            "audio/3gpp",
            "audio/amr-wb",
            "audio/amr-wb+",
            "audio/x-gsm",
            "audio/x-gsmefr",
            "audio/qcelp",
            "audio/spmidi",
            "audio/x-realaudio",
            "audio/x-aiff",
            "audio/x-ms-wma"
        };
//#endif
    }
}
