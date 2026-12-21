import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

final class UCls_b implements PlayerListener {
    public static byte[] u_ab_a_b;
    public static InputStream u_inputStream_a;
    public static String u_str_a;
    public static int u_i_a_b;
    public static int[] u_ai_a_b;
    public static int u_i_b_b;
    public static int[] u_ai_b_b;
    public static int u_i_c_b;
    static int u_i_d_b;
    static final String[] u_astr_a = new String[]{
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
    static Random u_random_a;
    static short[] u_as_a_b;
    static int[] u_ai_c_b;
    static int[] u_ai_d_b;
    static int u_i_e_b;
    private static byte[][] u_aab_a;
    static int u_i_f_b;
    private static byte[][] u_aab_b;
    private static int[] u_ai_f_b;
    private static Player[] u_aplayer_a;
    static long u_j_a = -1L;
    static int[] u_ai_e_b = new int[]{30222, 375, 638, 362, 225, 7734, 7161, 7397, 100, 100, 917, 521, 647};
    private static int[] u_ai_g_b;
    private static int[] u_ai_h_b;
    private static int[] u_ai_i_b;
    private static int[] u_ai_j_b;
    private static int[] u_ai_k_b;

    static boolean um_a_52(String text) throws Exception {
        if (text == u_str_a) {
            return true;
        }

        if (u_inputStream_a != null) {
            u_inputStream_a.close();
        }

        u_str_a = text;
        u_inputStream_a = u_str_a.getClass().getResourceAsStream(text);
        u_i_c_b = 0;
        u_i_a_b = um_e_127();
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
            u_ai_a_b[var1 + 1] = um_e_127();
            u_i_b_b += 4;
            u_ai_b_b[var1] = u_ai_a_b[var1 + 1] - u_ai_a_b[var1] - 1;
        }

        return true;
    }

    static void um_a_23(int var0) throws Exception {
        int var1 = u_ai_a_b[var0] + u_i_b_b;
        if (u_i_c_b == var1) {
            u_i_d_b = um_c_103();
        } else {
            if (u_i_c_b > var1) {
                u_inputStream_a = u_str_a.getClass().getResourceAsStream(u_str_a);
                u_i_c_b = 0;
            } else {
                var1 -= u_i_c_b;
            }

            um_b_85(var1);
            u_i_d_b = um_c_103();
        }
    }

    static void um_b_85(int var0) throws Exception {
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

    static void um_a_17() throws Exception {
        um_b_83();
    }

    static void um_b_83() throws Exception {
        if (u_str_a != null) {
            if (u_inputStream_a != null) {
                u_inputStream_a.close();
                u_inputStream_a = null;
            }

            u_i_c_b = -1;
            u_str_a = null;
        }
    }

    private static int um_c_103() throws Exception {
        int var0;
        if ((var0 = u_inputStream_a.read()) >= 0) {
            u_i_c_b++;
        }

        return var0;
    }

    private static int um_a_69(byte[] bytes) throws Exception {
        int var1 = u_inputStream_a.read(bytes);
        u_i_c_b += var1;
        return var1;
    }

    static int um_a_73(byte[] bytes, int var1, int var2) throws Exception {
        int var3 = u_inputStream_a.read(bytes, var1, var2);
        u_i_c_b += var3;
        return var3;
    }

    static byte[] um_a_25(int var0) throws Exception {
        int var1 = 0;
        if (var0 >= 0 && var0 < u_i_a_b) {
            byte[] bytes = null;
            um_a_23(var0);
            bytes = new byte[u_ai_b_b[var0]];
            var1 = u_inputStream_a.read((byte[])bytes);
            u_i_c_b += var1;
            return (byte[])bytes;
        } else {
            return null;
        }
    }

    static int um_a_16() throws Exception {
        return um_c_103() & 0xFF;
    }

    static int um_b_82() throws Exception {
        return um_d_116();
    }

    private static int um_d_116() throws Exception {
        return um_c_103() & 0xFF | (um_c_103() & 0xFF) << 8;
    }

    private static int um_e_127() throws Exception {
        return um_f_136();
    }

    private static int um_f_136() throws Exception {
        return um_c_103() & 0xFF | (um_c_103() & 0xFF) << 8 | (um_c_103() & 0xFF) << 16 | (um_c_103() & 0xFF) << 24;
    }

    static Image um_a_22(int var0) throws Exception {
        byte[] bytes;
        return Image.createImage(bytes = um_a_25(var0), 0, bytes.length);
    }

    static void um_a_31(int var0, int var1, int var2) throws Exception {
        if (var0 >= 0) {
            um_a_23(var0);
            if (u_as_a_b != null) {
                u_as_a_b = null;
            }

            u_as_a_b = new short[2048];

            for (int var3 = 0; var3 < 512; var3++) {
                u_as_a_b[var3] = (short)(um_c_103() & 0xFF | (um_c_103() & 0xFF) << 8);
            }

            um_a_17();
        }

        if (var1 >= 0) {
            um_a_23(var1);
            if (u_ai_c_b != null) {
                u_ai_c_b = null;
            }

            u_ai_c_b = new int[256];

            for (int var4 = 0; var4 < 256; var4++) {
                u_ai_c_b[var4] = um_e_127();
            }

            um_a_17();
        }

        if (var2 >= 0) {
            um_a_23(var2);
            if (u_ai_d_b != null) {
                u_ai_d_b = null;
            }

            u_ai_d_b = new int[256];

            for (int var5 = 0; var5 < 256; var5++) {
                u_ai_d_b[var5] = um_e_127();
            }

            um_a_17();
        }

        u_random_a = new Random(System.currentTimeMillis());
    }

    static int um_a_26(int var0, int var1) {
        if (12 > var1) {
            return var0 << 12 - var1;
        } else {
            return 12 < var1 ? var0 >> var1 - 12 : var0;
        }
    }

    static int randomRange(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = u_random_a.nextInt()) < 0) {
                var2 *= -1;
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int um_a_20(int var0) throws Exception {
        if (var0 < 0) {
            var0 *= -1;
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

    static void um_c_106(int var0) throws Exception {
        um_c_104();
        u_i_e_b = 0;
        u_aab_a = (byte[][])null;
        um_a_23(var0);
        if (u_aab_a != null) {
            u_aab_a = (byte[][])null;
        }

        u_aab_a = new byte[12][];

        for (int var1 = 0; var1 < 12; var1++) {
            int var2 = um_a_16();
            if (u_aab_a[var1] != null) {
                u_aab_a[var1] = null;
            }

            u_aab_a[var1] = new byte[var2];
            um_a_73(u_aab_a[var1], 0, var2);
        }
    }

    static void um_a_27(int var0, int var1) throws Exception {
        Object obj = null;
        um_c_104();
        um_a_23(var0);
        u_i_e_b = 0;
        u_aab_a = (byte[][])null;
        u_i_e_b = um_b_82();
        obj = new int[u_i_e_b + 1];
        um_b_85(var1 * u_i_e_b * 2);

        for (int var3 = 0; var3 <= u_i_e_b; var3++) {
            ((int[])obj)[var3] = um_b_82();
        }

        um_b_85((1 - var1 - 1) * u_i_e_b * 2);
        if (u_aab_a != null) {
            u_aab_a = (byte[][])null;
        }

        u_aab_a = new byte[u_i_e_b][];

        for (int var4 = 0; var4 < u_i_e_b; var4++) {
            int var5 = ((int[])obj)[var4 + 1] - ((int[])obj)[var4];
            if (u_aab_a[var4] != null) {
                u_aab_a[var4] = null;
            }

            u_aab_a[var4] = new byte[var5];
            um_a_69(u_aab_a[var4]);
        }
    }

    static void um_c_104() throws Exception {
        u_i_e_b = 0;
        u_aab_a = (byte[][])null;
    }

    static String um_a_21(int var0) {
        try {
            return new String(u_aab_a[var0], "UTF-8");
        } catch (Exception e) {
            return null;
        }
    }

    public final void playerUpdate(Player player, String text, Object obj) {
        try {
            if (!text.equals("endOfMedia") && !text.equals("error")) {
                text.equals("stopped");
                return;
            }

            um_g_144(0);
        } catch (Exception e) {
        }
    }

    static void um_d_119(int var0) throws Exception {
        if (u_aplayer_a != null) {
            u_aplayer_a = null;
        }

        u_aplayer_a = new Player[1];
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
        if (u_ai_j_b != null) {
            u_ai_j_b = null;
        }

        u_ai_j_b = new int[1];
        if (u_ai_k_b != null) {
            u_ai_k_b = null;
        }

        u_ai_k_b = new int[1];

        for (int var1 = 0; var1 < 1; var1++) {
            u_ai_i_b[var1] = 0;
            u_ai_k_b[var1] = 1;
            u_ai_j_b[var1] = 20;
        }

        u_i_f_b = var0;
        if (u_aab_b != null) {
            u_aab_b = (byte[][])null;
        }

        u_aab_b = new byte[u_i_f_b][];
        if (u_ai_f_b != null) {
            u_ai_f_b = null;
        }

        u_ai_f_b = new int[u_i_f_b];
    }

    static void um_e_130(int var0) throws Exception {
        if (var0 >= 0) {
            u_aab_b[var0] = um_a_25(var0);
            u_ai_f_b[var0] = u_i_d_b;
        }
    }

    static void um_f_138(int var0) throws Exception {
        if (var0 >= 0) {
            u_aab_b[var0] = null;
            u_ai_f_b[var0] = 0;
        }
    }

    private static void um_c_109(int var0, int var1) throws Exception {
        if (var0 >= 0) {
            um_h_147(var1);
            u_aplayer_a[var1] = Manager.createPlayer(new ByteArrayInputStream(u_aab_b[var0]), u_astr_a[u_ai_f_b[var0]]);
            if (u_aplayer_a[var1] != null) {
                u_aplayer_a[var1].realize();
                u_aplayer_a[var1].prefetch();
                u_ai_i_b[var1] = 1;
                u_ai_g_b[var1] = var0;
            }
        }
    }

    static void um_b_88(int var0, int var1) throws Exception {
        if (var0 >= 0) {
            if (u_ai_j_b[0] != 0 && UCls_d.u_i_y_d != 0) {
                try {
                    if (u_ai_g_b[0] != var0 || u_ai_i_b[0] != 1) {
                        um_c_109(var0, 0);
                    }

                    Player player;
                    int var3;
                    if (u_ai_k_b[0] == 0) {
                        player = u_aplayer_a[0];
                        var3 = -1;
                    } else {
                        player = u_aplayer_a[0];
                        var3 = u_ai_k_b[0];
                    }

                    player.setLoopCount(var3);
                    u_aplayer_a[0].start();
                    u_j_a = System.currentTimeMillis();
                } catch (Exception e) {
                }

                u_ai_i_b[0] = 2;
            }
        }
    }

    static void um_g_144(int var0) throws Exception {
        if (u_aplayer_a[0] != null) {
            try {
                u_aplayer_a[0].stop();
            } catch (Exception e) {
            } finally {
                ;
            }

            u_ai_i_b[0] = 1;
        }
    }

    static boolean um_a_28(int var0, int var1) throws Exception {
        if (var0 < 0) {
            return false;
        } else if (u_ai_i_b[0] != 2) {
            return false;
        } else {
            return u_ai_g_b[0] != var0 ? false : var0 >= 0 && System.currentTimeMillis() - u_j_a < u_ai_e_b[var0];
        }
    }

    static void um_h_147(int var0) throws Exception {
        if (u_aplayer_a[0] != null) {
            try {
                u_aplayer_a[0].stop();
                u_aplayer_a[0].close();
            } catch (Exception e) {
            } finally {
                ;
            }

            u_aplayer_a[0] = null;
        }

        u_ai_i_b[0] = 0;
    }

    static void um_d_117() throws Exception {
        for (int var0 = 0; var0 < 1; var0++) {
            um_g_144(var0);
        }
    }

    static {
        new UCls_b();
    }
}
