import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class UCls_b {
    private static byte[] u_ab_a_b;
    private static InputStream u_inputStream_a;
    private static String u_str_a;
    private static int u_i_b_b;
    private static int u_i_c_b;
    private static int u_i_d_b;
    private static int[] u_ai_b_b;
    private static int[] u_ai_c_b;
    private static int u_i_e_b;
    private static int[] u_ai_d_b;
    private static int u_i_f_b;
    private static int u_i_g_b;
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
    private static Random u_random_a;
    static short[] u_as_a_b;
    private static int u_i_h_b;
    private static byte[][] u_aab_a;
    private static int u_i_i_b;
    private static int u_i_j_b;
    private static byte[][] u_aab_b;
    private static int[] u_ai_e_b;
    private static boolean u_z_a_b = false;
    private static Player[] u_aplayer_a;
    static int[] u_ai_a_b;
    private static int[] u_ai_f_b;
    private static int[] u_ai_g_b;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    static int u_i_a_b = -1;

    static boolean um_a_78(String text) throws Exception { int var3 = 0;
        Object obj = null;
        if (text == u_str_a && u_i_c_b == 0) {
            return true;
        }

        if (u_inputStream_a != null) {
            u_inputStream_a.close();
            u_inputStream_a = null;
        }

        u_str_a = text;
        u_i_f_b = 0;
        u_inputStream_a = u_str_a.getClass().getResourceAsStream(text);
        u_i_b_b = um_d_156();
        u_i_e_b = 4;
        u_i_d_b = um_c_143() & 0xFF;
        u_i_e_b++;
        obj = new int[u_i_d_b];

        for (int var2 = 0; var2 < u_i_d_b; var2++) {
            ((int[])obj)[var2] = um_d_156();
            u_i_e_b += 4;
        }

        if (u_ai_b_b != null) {
            u_ai_b_b = null;
        }

        u_ai_b_b = new int[u_i_b_b];
        if (u_ai_d_b != null) {
            u_ai_d_b = null;
        }

        u_ai_d_b = new int[u_i_b_b];
        if (u_ai_c_b != null) {
            u_ai_c_b = null;
        }

        u_ai_c_b = new int[u_i_b_b];
        u_ai_b_b[0] = 0;
        u_ai_c_b[0] = 0;

        for (var3 = 1; var3 < u_i_b_b; var3++) {
            u_ai_b_b[var3] = um_d_156();
            u_i_e_b += 4;
            if (u_i_d_b > 1) {
                u_ai_c_b[var3] = um_c_143() & 0xFF;
                u_i_e_b++;
            } else {
                u_ai_c_b[var3] = 0;
            }

            if (u_ai_c_b[var3] == u_ai_c_b[var3 - 1]) {
                u_ai_d_b[var3 - 1] = u_ai_b_b[var3] - u_ai_b_b[var3 - 1] - 1;
            } else {
                u_ai_d_b[var3 - 1] = ((int[])obj)[u_ai_c_b[var3 - 1]] - u_ai_b_b[var3 - 1] - 1;
            }
        }

        u_ai_d_b[var3 - 1] = ((int[])obj)[u_ai_c_b[var3 - 1]] - u_ai_b_b[var3 - 1] - 1;
        u_i_c_b = 0;
        u_i_f_b = 0;
        System.gc();
        return true;
    }

    private static void um_j_191(int var0) throws Exception {
        if (u_i_c_b != var0) {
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
                um_b_130(u_i_e_b);
            }

            u_i_f_b = 0;
            u_i_c_b = var0;
        }
    }

    static void um_a_40(int var0) throws Exception {
        if (u_i_c_b != u_ai_c_b[var0]) {
            um_j_191(u_ai_c_b[var0]);
        }

        int var1 = u_ai_b_b[var0];
        if (u_i_f_b > var1) {
            u_i_c_b = -1;
            um_j_191(u_ai_c_b[var0]);
        } else {
            var1 -= u_i_f_b;
        }

        um_b_130(var1);
        u_i_g_b = um_c_143();
    }

    static void um_b_130(int var0) throws Exception {
        if (var0 != 0) {
            if (u_ab_a_b == null) {
                u_ab_a_b = new byte[256];
            }

            while (var0 > 256) {
                u_inputStream_a.read(u_ab_a_b, 0, 256);
                u_i_f_b += 256;
                var0 -= 256;
            }

            if (var0 > 0) {
                u_inputStream_a.read(u_ab_a_b, 0, var0);
                u_i_f_b += var0;
            }
        }
    }

    static void um_a_34() throws Exception {
        if (u_str_a != null) {
            if (u_inputStream_a != null) {
                u_inputStream_a.close();
                u_inputStream_a = null;
            }

            u_i_f_b = -1;
            u_str_a = null;
            System.gc();
        }
    }

    private static int um_c_143() throws Exception {
        int var0;
        if ((var0 = u_inputStream_a.read()) >= 0) {
            u_i_f_b++;
        }

        return var0;
    }

    static int um_a_114(byte[] bytes, int var1, int var2) throws Exception {
        if (var2 == 0) {
            return 0;
        }

        int var3 = u_inputStream_a.read(bytes, 0, var2);
        u_i_f_b += var3;
        return var3;
    }

    static byte[] um_a_42(int var0) throws Exception {
        int var1 = 0;
        if (var0 >= 0 && var0 < u_i_b_b) {
            byte[] bytes = null;
            um_a_40(var0);
            bytes = new byte[u_ai_d_b[var0]];
            var1 = u_inputStream_a.read((byte[])bytes);
            u_i_f_b += var1;
            return (byte[])bytes;
        } else {
            return null;
        }
    }

    static int um_a_33() throws Exception {
        return um_c_143() & 0xFF;
    }

    static int um_b_125() throws Exception {
        return um_c_143() & 0xFF | (um_c_143() & 0xFF) << 8;
    }

    private static int um_d_156() throws Exception {
        return um_c_143() & 0xFF | (um_c_143() & 0xFF) << 8 | (um_c_143() & 0xFF) << 16 | (um_c_143() & 0xFF) << 24;
    }

    static Image um_a_39(int var0) throws Exception {
        byte[] bytes;
        Image image = Image.createImage(bytes = um_a_42(var0), 0, bytes.length);
        System.gc();
        return image;
    }

    static void um_a_48(int var0, int var1, int var2) throws Exception {
        um_a_40(0);
        if (u_as_a_b != null) {
            u_as_a_b = null;
        }

        u_as_a_b = new short[2048];

        for (int var3 = 0; var3 < 2048; var3++) {
            u_as_a_b[var3] = (short)(um_c_143() & 0xFF | (um_c_143() & 0xFF) << 8);
        }

        u_random_a = new Random(System.currentTimeMillis());
    }

    static int um_a_43(int var0, int var1) {
        return var0 << 4;
    }

    static int um_a_37(int var0) {
        return var0 << 12;
    }

    static int um_b_129(int var0) {
        return var0 + 2048 >> 12;
    }

    static int um_b_133(int var0, int var1) {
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

    static final int um_c_149(int var0, int var1) {
        return Math.min(var0, 10);
    }

    static void um_c_147(int var0) throws Exception {
        Object obj = null;
        um_b_126();
        um_a_40(var0);
        u_i_h_b = 0;
        u_aab_a = null;
        obj = new int[(u_i_h_b = um_b_125()) + 1];

        for (int var2 = 1; var2 < u_i_h_b + 1; var2++) {
            ((int[])obj)[var2] = um_b_125();
        }

        if (u_aab_a != null) {
            u_aab_a = null;
        }

        u_aab_a = new byte[u_i_h_b][];
        var0 = 0;

        for (int var3 = 0; var3 < u_i_h_b; var3++) {
            um_b_130(((int[])obj)[var3] - var0);
            var0 = ((int[])obj)[var3 + 1] - ((int[])obj)[var3];
            if (u_aab_a[var3] != null) {
                u_aab_a[var3] = null;
            }

            u_aab_a[var3] = new byte[var0];
            byte[] bytes = u_aab_a[var3];
            int var5 = u_inputStream_a.read(bytes);
            u_i_f_b += var5;
            var0 = ((int[])obj)[var3] + var0 + 1;
        }
    }

    static void um_b_126() {
        u_i_h_b = 0;
        u_aab_a = null;
    }

    static byte[] um_b_132(int var0) {
        return u_aab_a[var0];
    }

    static String um_a_110(byte[] bytes) throws Exception {
        byte[] bytes2;
        int var2 = (bytes2 = bytes).length;
        StringBuffer buffer = new StringBuffer(var2 / 2 + 2);
        int var4 = 0;

        while (var4 < var2 + 0) {
            if ((bytes2[var4] & 128) == 0) {
                buffer.append((char)(bytes2[var4++] & 0xFF));
            } else if ((bytes2[var4] & 224) == 192) {
                if (var4 + 1 >= var2 + 0 || (bytes2[var4 + 1] & 192) != 128) {
                    throw new Exception();
                }

                buffer.append((char)((bytes2[var4++] & 31) << 6 | bytes2[var4++] & 63));
            } else {
                if ((bytes2[var4] & 240) != 224) {
                    throw new Exception();
                }

                if (var4 + 2 >= var2 + 0 || (bytes2[var4 + 1] & 192) != 128 || (bytes2[var4 + 2] & 192) != 128) {
                    throw new Exception();
                }

                buffer.append((char)((bytes2[var4++] & 15) << 12 | (bytes2[var4++] & 63) << 6 | bytes2[var4++] & 63));
            }
        }

        return buffer.toString();
    }

    static String um_a_38(int var0) {
        try {
            return um_a_110(u_aab_a[var0]);
        } catch (Exception e) {
            return "error";
        }
    }

    static void um_a_44(int var0, int var1) {
        if (u_aplayer_a != null) {
            u_aplayer_a = null;
        }

        u_aplayer_a = new Player[1];
        if (u_ai_a_b != null) {
            u_ai_a_b = null;
        }

        u_ai_a_b = new int[1];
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
        if (u_ai_i != null) {
            u_ai_i = null;
        }

        u_ai_i = new int[1];

        for (int var2 = 0; var2 < 1; var2++) {
            u_ai_g_b[0] = 0;
            u_ai_i[0] = 0;
            u_ai_h[0] = 20;
            u_ai_a_b[0] = -1;
        }

        u_i_j_b = 15;
        if (u_aab_b != null) {
            u_aab_b = null;
        }

        u_aab_b = new byte[u_i_j_b][];
        if (u_ai_e_b != null) {
            u_ai_e_b = null;
        }

        u_ai_e_b = new int[u_i_j_b];
        u_i_i_b = 100;
        u_i_a_b = -1;
    }

    static void um_d_160(int var0) throws Exception {
        if (u_ai_a_b != null) {
            if (var0 >= 0) {
                u_aab_b[var0] = um_a_42(var0);
                u_ai_e_b[var0] = u_i_g_b;
            }
        }
    }

    static void um_e_167(int var0) {
        if (u_ai_a_b != null) {
            if (var0 >= 0) {
                u_aab_b[var0] = null;
                u_ai_e_b[var0] = 0;
                System.gc();
            }
        }
    }

    static void um_b_134(int var0, int var1) {
        if (u_ai_a_b != null) {
            um_i_188(var1);
            if (um_a_45(var1, var0)) {
                u_ai_a_b[var1] = var0;
                u_ai_g_b[var1] = 2;
            }
        }
    }

    private static boolean um_a_45(int var0, int var1) {
        try {
            u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_b[var1]), u_astr_a[u_ai_e_b[var1]]);
            if (u_aplayer_a[var0] == null) {
                return false;
            }

            u_aplayer_a[var0].realize();
            u_i_a_b = var0;
            u_aplayer_a[var0].prefetch();
            u_i_a_b = -1;
            return true;
        } catch (Exception e) {
            u_i_a_b = -1;

            try {
                if (u_aplayer_a[var0] != null) {
                    u_aplayer_a[var0].close();
                }
            } catch (Exception e2) {
            }

            u_ai_g_b[var0] = 0;
            u_ai_a_b[var0] = -1;
            u_aplayer_a[var0] = null;
            System.gc();
            return false;
        }
    }

    static void um_c_150(int var0, int var1) throws Exception {
        if (u_ai_a_b != null) {
            boolean var2 = var1 < 0 || var1 > 100;
            String text = "Bad volume value: " + var1;
            if (var2) {
                String text2 = text;

                try {
                    System.out.println(text2);
                } catch (Exception e) {
                    System.out.println("exception during dbg : " + e);
                }

                throw new Exception(text);
            } else {
                u_ai_h[0] = var1;
                if (u_ai_g_b[0] == 3) {
                    if (u_ai_h[0] == 0) {
                        um_f_174(0);
                        return;
                    }

                    ((VolumeControl)u_aplayer_a[0].getControl("VolumeControl")).setLevel(u_ai_h[0] * u_i_i_b / 100);
                }
            }
        }
    }

    static boolean um_a_49(int var0, int var1, int var2) {
        if (u_ai_a_b == null) {
            return false;
        }

        if (u_ai_h[0] == 0) {
            return true;
        }

        um_b_134(var0, 0);
        if (u_aplayer_a[0] == null) {
            return false;
        }

        try {
            u_ai_i[0] = 1;
            if (u_ai_i[0] == 0) {
                u_aplayer_a[0].setLoopCount(-1);
            } else {
                u_aplayer_a[0].setLoopCount(u_ai_i[0]);
            }

            if (!UCls_g.u_z_a_g) {
                u_aplayer_a[0].start();
            }
        } catch (Exception e) {
            return false;
        }

        u_ai_g_b[0] = 3;
        return true;
    }

    static void um_f_174(int var0) {
        if (u_ai_a_b != null) {
            if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
                u_ai_g_b[var0] = 2;
                um_b_131(var0);
            }
        }
    }

    private static boolean um_b_131(int var0) {
        try {
            u_aplayer_a[var0].stop();
            return true;
        } catch (Exception e) {
            u_aplayer_a[var0].close();
            u_aplayer_a[var0] = null;
            u_ai_g_b[var0] = 0;
            u_ai_a_b[var0] = -1;
            System.gc();
            return false;
        }
    }

    static void um_g_180(int var0) {
        if (u_ai_a_b != null) {
            if (u_aplayer_a != null && u_aplayer_a[0] != null) {
                if (um_a_41(0)) {
                    u_ai_g_b[0] = 4;
                    um_b_131(0);
                }
            }
        }
    }

    static void um_h_185(int var0) throws Exception {
        if (u_ai_a_b != null) {
            if (u_ai_h[0] != 0) {
                if (u_aplayer_a != null && u_aplayer_a[0] != null) {
                    if (u_ai_g_b[0] == 4) {
                        if (u_ai_i[0] == 0) {
                            u_aplayer_a[0].setLoopCount(-1);
                        } else {
                            u_aplayer_a[0].setLoopCount(u_ai_i[0]);
                        }

                        u_aplayer_a[0].start();
                        u_ai_g_b[0] = 3;
                    }
                }
            }
        }
    }

    static boolean um_a_41(int var0) {
        if (u_ai_a_b == null) {
            return false;
        } else if (u_aplayer_a != null && u_aplayer_a[var0] != null) {
            return u_ai_g_b[var0] != 3 ? false : u_aplayer_a[var0].getState() == 400;
        } else {
            return false;
        }
    }

    static void um_i_188(int var0) {
        if (u_ai_a_b != null) {
            u_ai_g_b[var0] = 0;
            if (u_aplayer_a[var0] != null && um_b_131(var0)) {
                u_aplayer_a[var0].deallocate();
                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
                u_ai_a_b[var0] = -1;
                System.gc();
            }
        }
    }

    static void um_c_144() {
        if (u_ai_a_b != null) {
            for (int var0 = 0; var0 < 1; var0++) {
                um_f_174(0);
            }
        }
    }

    public static int um_c_146(int var0) {
        return (var0 << 11) / 360;
    }

    static void um_a_96(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = (var5 & 0xFF000000) >>> 16;
        int var8 = (var5 & 0xFF0000) >> 8;
        int var9 = var5 & 0xFF00;
        var5 = (var5 & 0xFF) << 8;
        int var10 = (((var6 & 0xFF000000) >>> 16) - var7) / var4;
        int var11 = (((var6 & 0xFF0000) >> 8) - var8) / var4;
        int var12 = ((var6 & 0xFF00) - var9) / var4;
        var6 = (((var6 & 0xFF) << 8) - var5) / var4;
        int var13 = 0;

        for (int var14 = var2; var13 < var4; var14++) {
            if (var7 == 0) {
                g.setColor((var8 & 0xFF00) << 8 | var9 & 0xFF00 | var5 >> 8);
                g.drawLine(var1, var14, var1 + var3, var14);
            }

            var7 += var10;
            var8 += var11;
            var9 += var12;
            var5 += var6;
            var13++;
        }
    }
}
