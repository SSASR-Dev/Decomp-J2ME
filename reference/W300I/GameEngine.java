import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class GameEngine {
    private static byte[] u_ab_a_b;
    private static InputStream u_inputStream_a;
    private static String u_str_a;
    private static int u_i_f_b;
    private static int u_i_g_b;
    private static int u_i_h_b;
    private static int[] u_ai_i;
    private static int[] u_ai_j;
    private static int u_i_i_b;
    private static int[] u_ai_k;
    private static int u_i_j_b;
    static int u_i_a_b;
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
    static int[] u_ai_a_b;
    static int[] u_ai_b_b;
    static int u_i_b_b;
    private static byte[][] u_aab_b;
    static int u_i_c_b;
    static int u_i_d_b;
    static byte[][] u_aab_a;
    static int[] u_ai_c_b;
    static boolean u_z_a_b = false;
    static Player[] u_aplayer_a;
    static int[] u_ai_d_b;
    static int[] u_ai_e_b;
    static int[] u_ai_f_b;
    static int[] u_ai_g_b;
    static int[] u_ai_h;
    static int u_i_e_b = -1;

    private static void um_a_97(String text) {
        try {
            System.out.println(text);
        } catch (Exception e) {
            System.out.println("exception during dbg : " + e);
        }
    }

    private static void um_a_132(boolean var0, String text) throws Exception {
        if (var0) {
            um_a_97(text);
            throw new Exception(text);
        }
    }

    static boolean um_a_98(String text) throws Exception {
        Object obj = null;
        if (text == u_str_a && u_i_g_b == 0) {
            return true;
        }

        if (u_inputStream_a != null) {
            u_inputStream_a.close();
            u_inputStream_a = null;
        }

        u_str_a = text;
        u_i_j_b = 0;
        u_inputStream_a = u_str_a.getClass().getResourceAsStream(text);
        u_i_f_b = um_e_244();
        u_i_i_b = 4;
        u_i_h_b = um_a_48();
        u_i_i_b++;
        obj = new int[u_i_h_b];

        for (int var2 = 0; var2 < u_i_h_b; var2++) {
            ((int[])obj)[var2] = um_e_244();
            u_i_i_b += 4;
        }

        if (u_ai_i != null) {
            u_ai_i = null;
        }

        u_ai_i = new int[u_i_f_b];
        if (u_ai_k != null) {
            u_ai_k = null;
        }

        u_ai_k = new int[u_i_f_b];
        if (u_ai_j != null) {
            u_ai_j = null;
        }

        u_ai_j = new int[u_i_f_b];
        u_ai_i[0] = 0;
        u_ai_j[0] = 0;

        int var3;
        for (var3 = 1; var3 < u_i_f_b; var3++) {
            u_ai_i[var3] = um_e_244();
            u_i_i_b += 4;
            if (u_i_h_b > 1) {
                u_ai_j[var3] = um_a_48();
                u_i_i_b++;
            } else {
                u_ai_j[var3] = 0;
            }

            if (u_ai_j[var3] == u_ai_j[var3 - 1]) {
                u_ai_k[var3 - 1] = u_ai_i[var3] - u_ai_i[var3 - 1] - 1;
            } else {
                u_ai_k[var3 - 1] = ((int[])obj)[u_ai_j[var3 - 1]] - u_ai_i[var3 - 1] - 1;
            }
        }

        u_ai_k[var3 - 1] = ((int[])obj)[u_ai_j[var3 - 1]] - u_ai_i[var3 - 1] - 1;
        u_i_g_b = 0;
        u_i_j_b = 0;
        System.gc();
        return true;
    }

    private static void um_j_289(int var0) throws Exception {
        if (u_i_g_b != var0) {
            if (u_inputStream_a != null) {
                u_inputStream_a.close();
                u_inputStream_a = null;
                System.gc();
            }

            String text = u_str_a;
            if (var0 > 0) {
                text = text + Integer.toString(var0);
            }

            u_inputStream_a = u_str_a.getClass().getResourceAsStream(text);
            if (var0 == 0) {
                um_b_200(u_i_i_b);
            }

            u_i_j_b = 0;
            u_i_g_b = var0;
        }
    }

    static void um_a_55(int var0) throws Exception {
        if (u_i_g_b != u_ai_j[var0]) {
            um_j_289(u_ai_j[var0]);
        }

        int var1 = u_ai_i[var0];
        if (u_i_j_b > var1) {
            u_i_g_b = -1;
            um_j_289(u_ai_j[var0]);
        } else {
            var1 -= u_i_j_b;
        }

        um_b_200(var1);
        u_i_a_b = um_c_218();
    }

    static void um_b_200(int var0) throws Exception {
        if (var0 != 0) {
            if (u_ab_a_b == null) {
                u_ab_a_b = new byte[256];
            }

            while (var0 > 256) {
                u_inputStream_a.read(u_ab_a_b, 0, 256);
                u_i_j_b += 256;
                var0 -= 256;
            }

            if (var0 > 0) {
                u_inputStream_a.read(u_ab_a_b, 0, var0);
                u_i_j_b += var0;
            }
        }
    }

    static void um_a_49() throws Exception {
        if (u_str_a != null) {
            if (u_inputStream_a != null) {
                u_inputStream_a.close();
                u_inputStream_a = null;
            }

            u_i_j_b = -1;
            u_str_a = null;
            System.gc();
        }
    }

    private static int um_c_218() throws Exception {
        int var0;
        if ((var0 = u_inputStream_a.read()) >= 0) {
            u_i_j_b++;
        }

        return var0;
    }

    private static int um_a_134(byte[] bytes) throws Exception {
        int var1 = u_inputStream_a.read(bytes);
        u_i_j_b += var1;
        return var1;
    }

    static int um_a_139(byte[] bytes, int var1, int var2) throws Exception {
        if (var2 == 0) {
            return 0;
        }

        int var3 = u_inputStream_a.read(bytes, var1, var2);
        u_i_j_b += var3;
        return var3;
    }

    static byte[] um_a_57(int var0) throws Exception {
        int var1 = 0;
        if (var0 >= 0 && var0 < u_i_f_b) {
            byte[] bytes = null;
            um_a_55(var0);
            bytes = new byte[u_ai_k[var0]];
            var1 = u_inputStream_a.read((byte[])bytes);
            u_i_j_b += var1;
            return (byte[])bytes;
        } else {
            return null;
        }
    }

    static int um_a_48() throws Exception {
        return um_c_218() & 0xFF;
    }

    static int um_b_194() throws Exception {
        return readShortLE();
    }

    private static int readShortLE() throws Exception {
        return um_c_218() & 0xFF | (um_c_218() & 0xFF) << 8;
    }

    private static int um_e_244() throws Exception {
        return readIntLE();
    }

    private static int readIntLE() throws Exception {
        return um_c_218() & 0xFF | (um_c_218() & 0xFF) << 8 | (um_c_218() & 0xFF) << 16 | (um_c_218() & 0xFF) << 24;
    }

    static Image um_a_54(int var0) throws Exception {
        byte[] bytes;
        Image image = Image.createImage(bytes = um_a_57(var0), 0, bytes.length);
        System.gc();
        return image;
    }

    static void um_a_64(int var0, int var1, int var2) throws Exception {
        if (var0 >= 0) {
            um_a_55(var0);
            if (u_as_a_b != null) {
                u_as_a_b = null;
            }

            u_as_a_b = new short[2048];

            for (int var3 = 0; var3 < 2048; var3++) {
                u_as_a_b[var3] = (short)(um_c_218() & 0xFF | (um_c_218() & 0xFF) << 8);
            }
        }

        if (var1 >= 0) {
            um_a_55(var1);
            if (u_ai_a_b != null) {
                u_ai_a_b = null;
            }

            u_ai_a_b = new int[256];

            for (int var4 = 0; var4 < 256; var4++) {
                u_ai_a_b[var4] = um_e_244();
            }
        }

        if (var2 >= 0) {
            um_a_55(var2);
            if (u_ai_b_b != null) {
                u_ai_b_b = null;
            }

            u_ai_b_b = new int[256];

            for (int var5 = 0; var5 < 256; var5++) {
                u_ai_b_b[var5] = um_e_244();
            }
        }

        u_random_a = new Random(System.currentTimeMillis());
    }

    static int um_a_58(int var0, int var1) {
        if (12 > var1) {
            return var0 << 12 - var1;
        } else {
            return 12 < var1 ? var0 >> var1 - 12 : var0;
        }
    }

    static int um_a_52(int var0) {
        return var0 << 12;
    }

    static int um_b_198(int var0) {
        return var0 + 2048 >> 12;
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

    static final int um_c_224(int var0, int var1) {
        return Math.min(var0, var1);
    }

    static void um_c_222(int var0) throws Exception {
        Object obj = null;
        um_b_195();
        um_a_55(var0);
        u_i_b_b = 0;
        u_aab_b = (byte[][])null;
        u_i_b_b = um_b_194();
        obj = new int[u_i_b_b + 1];

        for (int var2 = 1; var2 < u_i_b_b + 1; var2++) {
            ((int[])obj)[var2] = um_b_194();
        }

        if (u_aab_b != null) {
            u_aab_b = (byte[][])null;
        }

        u_aab_b = new byte[u_i_b_b][];
        int var3 = 0;

        for (int var4 = 0; var4 < u_i_b_b; var4++) {
            um_b_200(((int[])obj)[var4] - var3);
            int var5 = ((int[])obj)[var4 + 1] - ((int[])obj)[var4];
            if (u_aab_b[var4] != null) {
                u_aab_b[var4] = null;
            }

            u_aab_b[var4] = new byte[var5];
            um_a_134(u_aab_b[var4]);
            var3 = ((int[])obj)[var4] + var5 + 1;
        }
    }

    static void um_b_195() throws Exception {
        u_i_b_b = 0;
        u_aab_b = (byte[][])null;
    }

    static byte[] um_b_202(int var0) {
        return u_aab_b[var0];
    }

    static String um_a_53(int var0) {
        try {
            return new String(u_aab_b[var0], "UTF-8");
        } catch (Exception e) {
            return "error";
        }
    }

    static void um_a_59(int var0, int var1) throws Exception {
        if (u_aplayer_a != null) {
            u_aplayer_a = null;
        }

        u_aplayer_a = new Player[1];
        if (u_ai_d_b != null) {
            u_ai_d_b = null;
        }

        u_ai_d_b = new int[1];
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
        if (u_ai_h != null) {
            u_ai_h = null;
        }

        u_ai_h = new int[1];

        for (int var2 = 0; var2 < 1; var2++) {
            u_ai_f_b[0] = 0;
            u_ai_h[0] = 0;
            u_ai_g_b[0] = 20;
            u_ai_d_b[0] = -1;
        }

        u_i_d_b = var0;
        if (u_aab_a != null) {
            u_aab_a = (byte[][])null;
        }

        u_aab_a = new byte[u_i_d_b][];
        if (u_ai_c_b != null) {
            u_ai_c_b = null;
        }

        u_ai_c_b = new int[u_i_d_b];
        u_i_c_b = var1;
        u_i_e_b = -1;
    }

    static void um_d_236(int var0) throws Exception {
        if (u_ai_d_b != null) {
            if (var0 >= 0) {
                u_aab_a[var0] = um_a_57(var0);
                u_ai_c_b[var0] = u_i_a_b;
            }
        }
    }

    static void um_e_248(int var0) throws Exception {
        if (u_ai_d_b != null) {
            if (var0 >= 0) {
                u_aab_a[var0] = null;
                u_ai_c_b[var0] = 0;
                System.gc();
            }
        }
    }

    static void um_b_204(int var0, int var1) throws Exception {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                um_i_282(var1);
                if (um_a_60(var1, var0)) {
                    u_ai_d_b[var1] = var0;
                    u_ai_f_b[var1] = 2;
                }
            }
        }
    }

    private static boolean um_a_60(int var0, int var1) {
        try {
            u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), u_astr_a[u_ai_c_b[var1]]);
            if (u_aplayer_a[var0] == null) {
                return false;
            }

            u_aplayer_a[var0].realize();
            u_i_e_b = var0;
            u_aplayer_a[var0].prefetch();
            u_i_e_b = -1;
            return true;
        } catch (Exception e) {
            u_i_e_b = -1;

            try {
                if (u_aplayer_a[var0] != null) {
                    u_aplayer_a[var0].close();
                }
            } catch (Exception e2) {
            }

            u_ai_f_b[var0] = 0;
            u_ai_d_b[var0] = -1;
            u_aplayer_a[var0] = null;
            System.gc();
            return false;
        }
    }

    static void um_c_225(int var0, int var1) throws Exception {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                um_a_132(var1 < 0 || var1 > 100, "Bad volume value: " + var1);
                u_ai_g_b[var0] = var1;
                if (u_ai_f_b[var0] == 3) {
                    if (u_ai_g_b[var0] == 0) {
                        um_f_260(var0);
                        return;
                    }

                    ((VolumeControl)u_aplayer_a[var0].getControl("VolumeControl")).setLevel(u_ai_g_b[var0] * u_i_c_b / 100);
                }
            }
        }
    }

    static boolean um_a_65(int var0, int var1, int var2) throws Exception {
        if (u_ai_d_b == null) {
            return false;
        }

        if (u_z_a_b) {
            return false;
        }

        if (u_ai_g_b[var1] == 0) {
            return true;
        }

        if (u_ai_d_b[var1] != var0 || u_ai_f_b[var1] != 2 && u_ai_f_b[var1] != 3) {
            um_b_204(var0, var1);
        }

        if (u_aplayer_a[var1] == null) {
            return false;
        }

        try {
            u_ai_h[var1] = var2;
            if (u_ai_h[var1] == 0) {
                u_aplayer_a[var1].setLoopCount(-1);
            } else {
                u_aplayer_a[var1].setLoopCount(u_ai_h[var1]);
            }

            if (!RacingGame.u_z_b_g) {
                u_aplayer_a[var1].start();
            }
        } catch (Exception e) {
            return false;
        }

        u_ai_f_b[var1] = 3;
        return true;
    }

    static void um_f_260(int var0) {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
                    u_ai_f_b[var0] = 2;
                    um_b_201(var0);
                }
            }
        }
    }

    private static boolean um_b_201(int var0) {
        try {
            u_aplayer_a[var0].stop();
            return true;
        } catch (Exception e) {
            u_aplayer_a[var0].close();
            u_aplayer_a[var0] = null;
            u_ai_f_b[var0] = 0;
            u_ai_d_b[var0] = -1;
            System.gc();
            return false;
        }
    }

    static void um_g_268(int var0) throws Exception {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
                    if (um_a_56(var0)) {
                        u_ai_f_b[var0] = 4;
                        um_b_201(var0);
                    }
                }
            }
        }
    }

    static void um_h_275(int var0) throws Exception {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                if (u_ai_g_b[var0] != 0) {
                    if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
                        if (u_ai_f_b[var0] == 4) {
                            if (u_ai_h[var0] == 0) {
                                u_aplayer_a[var0].setLoopCount(-1);
                            } else {
                                u_aplayer_a[var0].setLoopCount(u_ai_h[var0]);
                            }

                            u_aplayer_a[var0].start();
                            u_ai_f_b[var0] = 3;
                        }
                    }
                }
            }
        }
    }

    static boolean um_a_56(int var0) throws Exception {
        if (u_ai_d_b == null) {
            return false;
        } else if (u_z_a_b) {
            return false;
        } else if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
            return u_ai_f_b[var0] != 3 ? false : u_aplayer_a[var0].getState() == 400;
        } else {
            return false;
        }
    }

    static void um_i_282(int var0) throws Exception {
        if (u_ai_d_b != null) {
            if (!u_z_a_b) {
                u_ai_f_b[var0] = 0;
                if (u_aplayer_a[var0] != null && um_b_201(var0)) {
                    u_aplayer_a[var0].deallocate();
                    u_aplayer_a[var0].close();
                    u_aplayer_a[var0] = null;
                    u_ai_d_b[var0] = -1;
                    System.gc();
                }
            }
        }
    }

    static void um_c_219() throws Exception {
        if (u_ai_d_b != null) {
            for (int var0 = 0; var0 < 1; var0++) {
                um_f_260(0);
            }
        }
    }

    public static int um_c_221(int var0) {
        return var0 * 2048 / 360;
    }

    static void um_a_117(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = (var5 & 0xFF000000) >>> 16;
        int var8 = (var5 & 0xFF0000) >> 8;
        int var9 = var5 & 0xFF00;
        int var10 = (var5 & 0xFF) << 8;
        int var11 = (((var6 & 0xFF000000) >>> 16) - var7) / var4;
        int var12 = (((var6 & 0xFF0000) >> 8) - var8) / var4;
        int var13 = ((var6 & 0xFF00) - var9) / var4;
        int var14 = (((var6 & 0xFF) << 8) - var10) / var4;
        int var15 = 0;

        for (int var16 = var2; var15 < var4; var16++) {
            if (var7 == 0) {
                g.setColor((var8 & 0xFF00) << 8 | var9 & 0xFF00 | var10 >> 8);
                g.drawLine(var1, var16, var1 + var3, var16);
            }

            var7 += var11;
            var8 += var12;
            var9 += var13;
            var10 += var14;
            var15++;
        }
    }
}
