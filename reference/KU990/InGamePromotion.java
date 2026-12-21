import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class InGamePromotion implements Runnable, CommandListener {
    public static String k_str_a = "2.1";
    public static String k_str_b = "IGP-Signature=" + k_str_a;
    private static String k_str_d = "";
    private static int k_i_c = 0;
    public static String k_str_c;
    private static Font k_font_a;
    private static int k_i_d = 13568256;
    private static int k_i_e = 2;
    private static int k_i_f = 2;
    private static int k_i_g;
    private static int k_i_h;
    private static int k_i_i;
    private static int k_i_j = 0;
    private static boolean[] k_az_a = new boolean[1];
    private static int[] k_ai_a = new int[1];
    private static int k_i_k;
    public static int k_i_a = -1;
    public static int k_i_b = 8;
    private static int k_i_l;
    private static int k_i_m;
    private static int k_i_n;
    private static int k_i_o;
    private static int k_i_p;
    private static int k_i_q;
    private static int k_i_r;
    private static int k_i_s;
    private static int k_i_t;
    private static int k_i_u;
    private static int k_i_v;
    private static int k_i_w;
    private static int k_i_x;
    private static int k_i_y;
    private static int k_i_z;
    private static int k_i_A;
    private static int k_i_B;
    private static int k_i_C;
    private static int k_i_D;
    private static int k_i_E;
    private static int k_i_F;
    private static int k_i_G;
    private static int k_i_H;
    private static int k_i_I;
    private static int k_i_J = 14;
    private static int k_i_K;
    private static int[] k_ai_b;
    private static byte[][] k_aab_a;
    private static int k_i_L;
    private static byte[] k_ab_a;
    private static int k_i_M;
    private static int k_i_N = 0;
    private static int k_i_O = 1;
    private static int k_i_P = 2;
    private static int k_i_Q = 3;
    private static Image[] k_aimage_a;
    private static int k_i_R;
    private static int[] k_ai_c;
    private static int k_i_S;
    private static int k_i_T;
    private static boolean k_z_a;
    private static final String[] k_astr_b = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String k_str_e;
    private static boolean k_z_b;
    private static boolean k_z_c;
    public static String[] k_astr_a = new String[0];
    private static String[] k_astr_c;
    private static String[] k_astr_d;
    private static String[] k_astr_e;
    private static int k_i_U;
    private static int k_i_V;
    private static String[] k_astr_f;
    private static short[] k_as_a;
    private static int k_i_W;
    private static boolean k_z_d;
    private static boolean k_z_e;
    static MIDlet k_mIDlet_a;
    private static Canvas k_canvas_a;
    private static String k_str_f;
    private static boolean k_z_f = false;
    private static CommandListener k_commandListener_a = null;
    public static InGamePromotion k_ot_a = null;
    private static boolean k_z_g = false;
    private static String k_str_g = null;
    private static boolean k_z_h = false;
    private static boolean k_z_i = false;
    private static int k_i_X;
    private static int k_i_Y;
    private static int k_i_Z;
    private static int k_i_aa;
    private static int k_i_ab;
    private static int k_i_ac;
    private static Image[] k_aimage_b;
    private static Image[] k_aimage_c;
    private static Image k_image_a;
    private static Image k_image_b;
    private static Image k_image_c;
    private static Image k_image_d;
    private static Image k_image_e;
    private static Image k_image_f;
    private static Image k_image_g;
    private static Image k_image_h;
    private static Image k_image_i;
    private static Image k_image_j;
    private static Image[] k_aimage_d;
    private static Image k_image_k;
    private static Image k_image_l;
    private static Image[][] k_aaimage_a;
    private static String[][] k_aastr_a;
    private static int[][] k_aai_a;
    private static int[][] k_aai_b;
    private static int[] k_ai_d;
    private static int k_i_ad;
    private static int k_i_ae;
    private static int k_i_af;
    private static int k_i_ag;
    private static int k_i_ah;
    private static int k_i_ai;
    private static int k_i_aj;
    private static int k_i_ak;
    private static int k_i_al;
    private static int k_i_am;
    private static int k_i_an = -1;
    private static String[] k_astr_g;
    private static int[] k_ai_e;
    private static boolean[] k_az_b;
    private static int k_i_ao = 0;
    private static int k_i_ap;
    private static boolean k_z_j;
    private static byte k_b_a;
    private static byte k_b_b;
    private static boolean k_z_k;
    private static int k_i_aq;
    private static int k_i_ar;
    private static int k_i_as;
    private static int k_i_at;
    private static int k_i_au;
    private static int k_i_av;
    private static String k_str_h;
    private static String k_str_i;
    private static String k_str_j = "";
    private static int k_i_aw;
    private static int k_i_ax;
    private static int k_i_ay;
    private static int k_i_az;
    private static Command k_command_a;
    private static Command k_command_b;
    private static int k_i_aA = 0;
    private static boolean k_z_l = false;
    private static boolean k_z_m = false;
    private static int k_i_aB = -1;
    private static int k_i_aC = -1;
    private static int k_i_aD = -1;
    private static int k_i_aE = -1;
    private static int k_i_aF;
    private static int k_i_aG;
    private static int k_i_aH;
    private static Hashtable k_hashtable_a = new Hashtable();
    private static boolean k_z_n = false;
    private static int k_i_aI = 0;
    private static short[] k_as_b = new short[50];

    private static boolean openDataTable() {
        releaseDataTable();

        try {
            InputStream in = null;
            k_i_K = (in = openResource("/dataIGP")).read() & 0xFF;
            k_i_K = k_i_K + ((in.read() & 0xFF) << 8);
            k_ai_b = new int[k_i_K];

            for (int var1 = 0; var1 < k_i_K; var1++) {
                k_ai_b[var1] = in.read() & 0xFF;
                k_ai_b[var1] = k_ai_b[var1] + ((in.read() & 0xFF) << 8);
                k_ai_b[var1] = k_ai_b[var1] + ((in.read() & 0xFF) << 16);
                k_ai_b[var1] = k_ai_b[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void releaseDataTable() {
        k_ai_b = null;
        k_aab_a = (byte[][])null;
        k_i_K = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < k_i_K - 1) {
            int var1;
            if ((var1 = k_ai_b[var0 + 1] - k_ai_b[var0]) == 0) {
                return null;
            }

            if (k_aab_a != null) {
                return k_aab_a[var0];
            }

            byte[] bytes = null;

            try {
                InputStream in = null;
                (in = openResource("/dataIGP")).skip(2 + 4 * k_i_K + k_ai_b[var0]);
                int var4 = (bytes = new byte[var1]).length;

                while (var4 > 0) {
                    var4 -= in.read(bytes);
                }

                in.close();
            } catch (Exception e) {
            }

            return bytes;
        } else {
            return null;
        }
    }

    private static int readU16(byte[] bytes) {
        return (bytes[k_i_L++] & 0xFF) + ((bytes[k_i_L++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, k_i_L, bytes2, 0, var1);
        k_i_L += var1;
        return bytes2;
    }

    private static Image readImage(byte[] bytes) {
        byte[] bytes2;
        return Image.createImage(bytes2 = readBlock(bytes), 0, bytes2.length);
    }

    private static Image createImage(byte[] bytes, int var1, int var2) {
        return Image.createImage(bytes, var1, var2);
    }

    private static String getText(int var0) {
        return "" + k_astr_f[var0];
    }

    private static int getGlyphField(int var0, int var1) {
        if (k_i_aI != 0) {
            if (var1 != k_i_N && var1 != k_i_O) {
                return k_ab_a[var0 * 6 + var1] & 0xFF;
            }

            int var2 = k_ab_a[var0 * 6 + var1] & 255;
            int var3 = k_ab_a[var0 * 6 + var1 + 1] & 255;
            int var4 = 0;
            return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return k_ab_a[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void drawTextById(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, k_i_aw, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        String text2 = text;
        k_ai_c[0] = 0;
        k_i_T = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        int var9 = text2.length();
        byte var10 = 0;
        if (k_i_aw <= 176 && k_ai_e[k_i_Z] == 4) {
            var10 = (byte)(var10 + 2);
        }

        for (int var11 = 0; var11 < var9; var11++) {
            char var12;
            label101:
            if ((var12 = text2.charAt(var11)) != '\n' || var6 >= 10) {
                if (var12 == '\\') {
                    if (text2.charAt(++var11) == 'N') {
                        break label101;
                    }
                }

                if (var12 != 0 && var12 != 1) {
                    k_ai_c[var6] = k_ai_c[var6] + getGlyphField(var12, k_i_P) + k_i_j;
                }
                continue;
            }

            k_ai_c[var6] = k_ai_c[var6] - k_i_j;
            if (k_ai_c[var6] > k_i_T) {
                k_i_T = k_ai_c[var6];
            }

            k_ai_c[++var6] = 0;
        }

        k_ai_c[var6] = k_ai_c[var6] - k_i_j;
        if (k_ai_c[var6] > k_i_T) {
            k_i_T = k_ai_c[var6];
        }

        k_i_S = (var6 + 1) * k_i_M + var6 * (0 + var10);
        if (k_z_a) {
            k_z_a = false;
        } else {
            var3 += (0 + var10) * var6 / 2;
            var6 = 0;
            if ((var4 & 32) != 0) {
                var3 -= k_i_S;
            } else if ((var4 & 2) != 0) {
                var3 -= k_i_S >> 1;
            }

            int var13 = var2;
            var7 = true;
            var8 = false;
            setClipClamped(g, 0, 0, k_i_aw, k_i_ax);

            for (int var14 = 0; var14 < var9; var14++) {
                char var15 = text2.charAt(var14);
                if (var7) {
                    var13 = var2;
                    if ((var4 & 8) != 0) {
                        var13 -= k_ai_c[var6];
                    } else if ((var4 & 1) != 0) {
                        var13 -= k_ai_c[var6] >> 1;
                    }

                    var7 = false;
                }

                label82:
                if (var15 != '\n' || var6 >= 10) {
                    if (var15 == '\\') {
                        if (text2.charAt(++var14) == 'N') {
                            break label82;
                        }
                    }

                    if (var8) {
                        var8 = false;
                        char var16;
                        if ((var16 = text2.charAt(var14 - 2)) == ' ') {
                            var13 -= getGlyphField(var16, k_i_P) + k_i_j >> 1;
                        }

                        if (var15 == ' ') {
                            var13 += getGlyphField(var15, k_i_P) + k_i_j >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var13, var3, getGlyphField(var15, k_i_P), getGlyphField(var15, k_i_Q));
                    drawGlyph(
                        g,
                        k_aimage_a[k_i_R],
                        getGlyphField(var15, k_i_N),
                        getGlyphField(var15, k_i_O),
                        getGlyphField(var15, k_i_P),
                        getGlyphField(var15, k_i_Q),
                        var13,
                        var3
                    );
                    var13 += getGlyphField(var15, k_i_P) + k_i_j;
                    continue;
                }

                var3 += k_i_M + 0 + var10 - 1;
                var6++;
                var7 = true;
                var8 = true;
            }

            setClipClamped(g, 0, 0, k_i_aw, k_i_ax);
            k_i_R = 1;
        }
    }

    public static void initialize(MIDlet var0, Canvas canvas, int var2, int var3) {
        initializeWithListener(var0, canvas, var2, var3, null);
    }

    private static void initializeWithListener(MIDlet var0, Canvas canvas, int var2, int var3, CommandListener var4) {
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(canvas)
            .append(", screenWidth = ")
            .append(var2)
            .append(", screenHeight = ")
            .append(var3)
            .append(", cmdListener = ")
            .append(var4)
            .append(")");
        k_i_aw = var2;
        k_i_ax = var3;
        k_i_ay = k_i_aw >> 1;
        k_i_az = k_i_ax >> 1;
        k_i_g = k_i_ax * 5 / 100;
        k_i_h = k_i_ax / 2;
        k_i_i = k_i_ax * 93 / 100;
        if (2 > k_i_aw) {
            k_i_e = 2;
        }

        if (2 > k_i_aw) {
            k_i_f = 2;
        }

        if (k_mIDlet_a == null && canvas != null) {
            if (var4 != null) {
                k_z_f = true;
                if (k_ot_a == null) {
                    k_ot_a = new InGamePromotion();
                }

                k_commandListener_a = var4;
            }

            k_mIDlet_a = var0;
            k_canvas_a = canvas;
            loadConfiguration();
            String text = k_str_b;
            new StringBuffer().append(text).append("");
        }
    }

    private static boolean isValueUsable(String text, int var1) {
        if (text == null) {
            return (var1 & 1) == 0;
        }

        text = text.trim();
        return ((var1 & 1) == 0 || text.length() != 0)
            && ((var1 & 2) == 0 || text.toUpperCase().compareTo("DEL") != 0)
            && ((var1 & 4) == 0 || text.toUpperCase().compareTo("NO") != 0 && text.toUpperCase().compareTo("0") != 0);
    }

    private static String resolveTemplateUrl(String text, String text2, String text3) {
        String text4 = "";

        try {
            if (text3 != null && text != null && text2 != null) {
                int var4 = text.indexOf(text2 + "=");
                text3 = text3.trim();
                if (var4 >= 0 && text3.length() > 0) {
                    var4 += text2.length() + 1;
                    int var5;
                    if ((var5 = text.indexOf(";", var4)) < 0) {
                        var5 = text.length();
                    }

                    if ((text4 = text.substring(var4, var5).trim()).length() == 0 || text4.compareTo("0") == 0 || text4.toUpperCase().compareTo("NO") == 0) {
                        text4 = "";
                    } else if (text4.toUpperCase().compareTo("DEL") != 0 && text2.compareTo("OP") != 0) {
                        int var6;
                        if ((var6 = text3.indexOf("XXXX")) >= 0) {
                            text4 = text3.substring(0, var6) + text4 + text3.substring(var6 + "XXXX".length());
                        } else {
                            text4 = text3;
                        }
                    }
                }
            }
        } catch (Exception e) {
            text4 = "";
        }

        return text4;
    }

    private static void registerPage(int var0, String text, int var2, String text2, String text3) {
        try {
            String text4 = null;
            if (k_z_c) {
                text4 = resolveTemplateUrl(getAppProperty(text2), text, text3);
            } else {
                text4 = getAppProperty("URL-" + text);
            }

            if (isValueUsable(text4, var2) && (text4.toUpperCase().compareTo("NO") != 0 || text4.toUpperCase().compareTo("0") != 0)) {
                k_az_b[var0] = true;
                k_astr_g[var0] = text4;
                if (k_az_b[var0] && var0 != k_i_l) {
                    k_i_ao++;
                    k_ai_e[var0] = 4;
                    if (k_z_b) {
                        k_astr_g[var0] = k_astr_g[var0] + "&ctg=SC" + (k_i_ao < 10 ? "0" : "") + k_i_ao;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        k_aastr_a[var0] = new String[length];
        k_aai_a[var0] = new int[length];
        k_aai_b[var0] = new int[length];
        int var5 = 0;
        if (!k_az_a[0]) {
            String text2 = "";
            if (k_z_c) {
                try {
                    text = getAppProperty(text);
                    if (var0 != 2) {
                        text2 = k_str_e;
                    } else if (k_str_j.length() > 0 && k_z_b) {
                        text2 = k_str_j + "&ctg=XXXX";
                    } else if (k_str_j.length() > 0) {
                        text2 = k_str_j;
                    }
                } catch (Exception e) {
                }
            }

            for (int var8 = 0; var8 < strings.length; var8++) {
                try {
                    String text3 = "";
                    if (var0 != 2 && var8 == length - 1) {
                        if (!k_z_c) {
                            text3 = getAppProperty(k_astr_b[var0]);
                        } else if (k_str_j.length() > 0) {
                            Object obj = null;
                            text3 = resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), strings[var8], k_str_j + (k_z_b ? "&ctg=XXXX" : ""));
                        }
                    } else if (k_z_c) {
                        if (strings[var8].compareTo("GLDT") == 0) {
                            text3 = resolveTemplateUrl(text, strings[var8], k_str_e);
                        } else if (strings[var8].compareTo("CATALOG") == 0) {
                            text3 = k_str_j;
                        } else {
                            text3 = resolveTemplateUrl(text, strings[var8], text2);
                        }
                    } else {
                        text3 = getAppProperty(k_astr_b[var0] + "-" + strings[var8]);
                    }

                    if (isValueUsable(text3, 7)) {
                        k_aastr_a[var0][var5] = text3;
                        k_aai_a[var0][var5++] = var8;
                        int var11 = var2 - (strings.length - 1) + var8;
                        k_aai_b[var0][var8] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                k_az_b[k_i_m + var0] = true;
                k_ai_d[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, k_i_L, var3);
            k_i_L += var3;
        }

        return strings;
    }

    private static void assignTextIds(String[] strings) {
        int var1 = (strings.length - 1 > 0 ? strings.length - 1 : 0) + 4;
        k_i_q = ++var1;
        k_i_r = k_i_q + 1;
        k_i_s = k_i_r + 1;
        k_i_t = k_i_s + 1;
        k_i_u = k_i_t + 1;
        k_i_v = k_i_u + 1;
        k_i_w = k_i_v + 1;
        k_i_x = k_i_w + 1;
        k_i_y = k_i_x + 1;
        k_i_z = k_i_y + 1;
        k_i_A = k_i_z + 1;
        k_i_B = k_i_A + 1;
        k_i_C = k_i_B + 1;
        int var2 = k_i_C;
        if (k_astr_c.length > 1) {
            k_i_D = var2 + 1;
            k_i_E = k_i_D + (k_astr_c.length - 1);
        } else {
            k_i_E = var2 + 1;
        }

        var2 = k_i_E;
        if (k_astr_d.length > 1) {
            k_i_F = var2 + 1;
            k_i_G = k_i_F + (k_astr_d.length - 1);
        } else {
            k_i_G = var2 + 1;
        }

        var2 = k_i_G;
        k_i_H = k_i_G + 1;
        var2 = k_i_H;
        k_i_I = k_i_H + 1;
    }

    private static void loadConfiguration() {
        String[] strings;
        try {
            if (!openDataTable()) {
                k_z_h = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            k_i_L += var2;
            k_astr_a = readStringArray(bytes);
            strings = readStringArray(bytes);
            k_astr_c = readStringArray(bytes);
            k_astr_d = readStringArray(bytes);
            k_astr_e = readStringArray(bytes);

            for (int var3 = 0; var3 < k_az_a.length; var3++) {
                k_az_a[var3] = readU16(bytes) == 1;
            }

            try {
                int var4 = readU16(bytes);
                k_str_d = new String(bytes, k_i_L, var4);
                if (k_str_d.equals("2.1z")) {
                    k_i_aI = 2;
                    k_i_O = 2;
                    k_i_P = 4;
                    k_i_Q = 5;
                }

                if (!k_str_d.startsWith(k_str_a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(k_str_d);
                    new StringBuffer().append("IGP Class version : ").append(k_str_a);
                }
            } catch (Exception e) {
                k_z_h = false;
            }

            releaseDataTable();
        } catch (Exception e2) {
            k_z_h = false;
            return;
        }

        assignTextIds(strings);
        k_i_U = strings.length;
        k_aimage_d = new Image[k_i_U];
        k_i_V = k_i_U + 1 + 1 + 1 + 1 + (k_az_a[0] ? 1 : 0);

        for (int var7 = 0; var7 < k_az_a.length; var7++) {
            if (k_az_a[var7]) {
                k_ai_a[var7] = ++k_i_b;
            } else {
                k_ai_a[var7] = --k_i_a;
            }
        }

        k_i_k = ++k_i_b;
        k_astr_g = new String[k_i_V];
        k_az_b = new boolean[k_i_V];
        k_ai_e = new int[k_i_V];

        for (int var8 = 0; var8 < k_az_b.length; var8++) {
            k_az_b[var8] = false;
        }

        k_i_l = k_i_U;
        k_i_m = k_i_l + 1;
        k_i_n = k_i_m + 1;
        k_i_o = k_i_n + 1;
        k_i_p = k_i_o + 1;
        k_aastr_a = new String[3][];
        k_aai_a = new int[3][];
        k_aai_b = new int[3][];
        k_ai_d = new int[3];

        try {
            k_str_e = getAppProperty("URL-TEMPLATE-GAME").trim();
            k_z_c = true;
            if (k_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                k_z_b = true;
            }
        } catch (Exception e3) {
        }

        for (int var10 = 0; var10 < k_i_U; var10++) {
            registerPage(var10, strings[var10], 7, "IGP-PROMOS", k_str_e);
        }

        String text = null;

        try {
            if (isValueUsable(text = getAppProperty("URL-OPERATOR").trim(), 7)) {
                k_str_j = text;
            }

            k_str_h = getAppProperty("URL-PT");
        } catch (Exception e4) {
        }

        if (!k_az_a[0]) {
            if (k_z_c) {
                if (isValueUsable(k_str_j, 7)) {
                    registerPage(k_i_U, "PROMO", 7, "IGP-CATEGORIES", k_str_j + (k_z_b ? "&ctg=XXXX" : ""));
                }
            } else {
                String text2;
                if ((text2 = getAppProperty("URL-PROMO")) != null && isValueUsable(getAppProperty("URL-PROMO"), 7)) {
                    k_astr_g[k_i_l] = text2;
                    k_az_b[k_i_l] = true;
                    k_ai_e[k_i_l] = 5;
                }
            }
        }

        registerItemList(0, k_astr_c, k_i_E, "IGP-WN");
        registerItemList(1, k_astr_d, k_i_G, "IGP-BS");
        if (!k_az_a[0]) {
            if (k_z_c) {
                if (isValueUsable(resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), "OP", k_str_j), 7)) {
                    if (isValueUsable(k_str_j, 7)) {
                        k_az_b[k_i_o] = true;
                    }

                    k_astr_g[k_i_o] = k_str_j;
                }
            } else if (isValueUsable(k_str_j, 7)) {
                k_astr_g[k_i_o] = k_str_j;
                k_az_b[k_i_o] = true;
            }

            if (k_az_b[k_i_o] && k_z_b) {
                k_astr_g[k_i_o] = k_astr_g[k_i_o] + "&ctg=CCTL";
            }
        }

        if (k_az_a[0]) {
            try {
                if (isValueUsable(k_str_j, 7)) {
                    k_astr_g[k_i_p] = k_str_j;
                    k_az_b[k_i_p] = true;
                }
            } catch (Exception e5) {
            }
        }

        k_i_an = countAvailablePages();
        if (k_i_an > 0) {
            k_z_h = true;
        }

        new StringBuffer().append("isAvailable = ").append(k_z_h);
    }

    private static int getAvailabilityStatus() {
        if (!k_z_h) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
    }

    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void enterIGP(String text, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(text)
            .append(", appLanguage = ")
            .append(var1)
            .append(" (")
            .append(k_astr_a[var1])
            .append(")");
        km_d_546();
        k_z_n = false;
        resetSession(text, var1);
        k_i_ac = 4 + k_i_V;
        touchRecordStore();
        k_i_Z = findFirstAvailablePage();
        if (k_z_f) {
            k_canvas_a.setCommandListener(k_ot_a);
        }
    }

    private static void resetSession(String text, int var1) {
        if (var1 >= 0 && var1 < k_astr_a.length) {
            k_i_av = var1 <= k_astr_a.length ? var1 : 0;
            k_str_i = text;
            k_i_ab = -1;
            k_i_X = 0;
            k_i_aa = -1;
            k_i_Z = 0;
            k_i_ag = 0;
            k_i_ah = 0;
            k_ai_c = new int[10];
            k_z_g = true;
            k_font_a = Font.getFont(0, 0, 8);
            k_b_a = 0;
            k_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }
    }

    private static int countAvailablePages() {
        int var0 = 0;

        for (int var1 = 0; var1 < k_az_b.length; var1++) {
            if (k_az_b[var1]) {
                var0++;
            }
        }

        return var0;
    }

    private static int getDataEntryForPage(int var0) {
        if (k_ai_e[var0] == 4) {
            return k_ai_e[var0];
        } else if (var0 == k_i_l) {
            return 5;
        } else if (var0 == k_i_m) {
            return 6;
        } else if (var0 == k_i_n) {
            return 7;
        } else if (var0 == k_i_o) {
            return 8;
        } else {
            return var0 == k_i_p ? k_ai_a[0] : -1;
        }
    }

    private static int findFirstAvailablePage() {
        for (int var0 = 0; var0 < k_az_b.length; var0++) {
            if (k_az_b[var0]) {
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
        if (k_str_h != null) {
            int var0;
            if ((var0 = k_str_h.length()) <= 0) {
                k_str_h = null;
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String text = "";
                k_str_h = k_str_h.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = k_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        text = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (k_str_h.charAt(var7 + 1) == 'n' || k_str_h.charAt(var7 + 1) == 'N')) {
                        var1 = true;
                        var7++;
                    }

                    if (var1) {
                        if (text.length() > 0) {
                            if (++var5 == 3) {
                                text = null;
                                break;
                            }

                            text = text + '\n';
                            var3 = 0;
                        } else {
                            text = text + "";
                        }

                        var1 = false;
                    } else {
                        text = text + var8;
                        var3 += getGlyphField(var8, k_i_P);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= k_i_aw) {
                        if (var5 >= 3) {
                            text = null;
                            break;
                        }

                        if (var2 == var7) {
                            text = text + "\n";
                            var3 = 0;
                        } else {
                            if (var2 == 0) {
                                text = null;
                                break;
                            }

                            text = text.substring(0, var2) + "\n" + text.substring(var2 + 1, text.length());
                            var3 -= var4;
                        }

                        var5++;
                    }
                }

                if (text != null && !isValueUsable(text, 7)) {
                    text = null;
                }

                k_str_h = text;
            }
        }
    }

    private static void loadStep(int var0) {
        byte[] bytes = null;
        k_i_L = 0;
        switch (var0) {
            case -1:
                k_aimage_b = new Image[k_i_J];
                k_aimage_c = new Image[k_i_V];
                k_aaimage_a = new Image[3][];
                k_aaimage_a[0] = new Image[k_astr_c.length];
                k_aaimage_a[1] = new Image[k_astr_d.length];
                k_aaimage_a[2] = new Image[k_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < k_i_av; var2++) {
                    int var3 = readU16(bytes);
                    k_i_L += var3;
                }

                readU16(bytes);
                int var4;
                k_astr_f = new String[var4 = readU16(bytes)];
                byte[] bytes2 = new byte[var4];
                System.arraycopy(bytes, k_i_L, bytes2, 0, var4);
                k_i_L += var4;
                readU16(bytes);
                int var6;
                k_as_a = new short[var6 = bytes[k_i_L++] & 0xFF | (bytes[k_i_L++] & 255) << 8];

                for (int var7 = 0; var7 < var6 - 1; var7++) {
                    k_as_a[var7] = (short)((bytes[k_i_L++] & 255) + ((bytes[k_i_L++] & 255) << 8));
                }

                k_as_a[var6 - 1] = (short)var4;

                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = var8 == 0 ? 0 : k_as_a[var8 - 1] & 65535;
                    int var10;
                    if ((var10 = (k_as_a[var8] & '\uffff') - var9) != 0) {
                        try {
                            StringBuffer buffer = new StringBuffer(var10 / 2 + 2);

                            for (int i = var9; i < var9 + var10; k_astr_f[var8] = buffer.toString().toUpperCase()) {
                                if ((bytes2[i] & 128) == 0) {
                                    buffer.append((char)(bytes2[i++] & 0xFF));
                                } else if ((bytes2[i] & 224) == 192) {
                                    if (i + 1 >= var9 + var10 || (bytes2[i + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 31) << 6 | bytes2[i++] & 63));
                                } else {
                                    if ((bytes2[i] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (i + 2 >= var9 + var10 || (bytes2[i + 1] & 192) != 128 || (bytes2[i + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 15) << 12 | (bytes2[i++] & 63) << 6 | bytes2[i++] & 63));
                                }
                            }
                        } catch (Exception e) {
                        }
                    }
                }

                if (k_z_f) {
                    k_command_a = new Command(getText(k_i_w), 4, 1);
                    k_command_b = new Command(getText(k_i_x), 2, 1);
                    setCommands(true, true);
                    return;
                }
                break;
            case 2:
                k_aimage_a = new Image[3];
                byte[] bytes3 = new byte[(bytes = readDataEntry(var0)).length];
                System.arraycopy(bytes, 0, bytes3, 0, bytes.length);
                int var15 = readU16(bytes);
                k_i_L = 0;
                k_aimage_a[0] = readImage(bytes);
                k_aimage_a[1] = recolorPngPalette(bytes3, 2, var15, 1, 46319);
                k_aimage_a[2] = recolorPngPalette(bytes3, 2, var15, 1, 16711680);
                int var16 = readU16(bytes);
                k_ab_a = new byte[(readU16(bytes) + 1) * (4 + k_i_aI)];
                int var17 = var16 / (6 + k_i_aI);

                for (int var18 = 0; var18 < var17; var18++) {
                    int var19 = readU16(bytes) * (4 + k_i_aI);
                    System.arraycopy(bytes, k_i_L, k_ab_a, var19, 4 + k_i_aI);
                    k_i_L = k_i_L + 4 + k_i_aI;
                }

                k_i_M = k_ab_a[32 * (4 + k_i_aI) + k_i_Q];
                k_i_j = k_i_M == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var20 = 0; var20 < k_i_J; var20++) {
                    k_aimage_b[var20] = readImage(bytes);
                }

                if (k_image_d != null) {
                    k_aimage_b[8] = k_image_d;
                    k_aimage_b[9] = k_image_c;
                }

                if (k_image_i != null) {
                    k_aimage_b[4] = k_image_g;
                    k_aimage_b[5] = k_image_i;
                    k_aimage_b[6] = k_image_h;
                    k_aimage_b[7] = k_image_j;
                }

                if (k_image_e != null) {
                    k_aimage_b[13] = k_image_f;
                    k_aimage_b[12] = k_image_e;
                }

                if (k_image_k != null) {
                    k_aimage_b[10] = k_image_k;
                }

                if (k_image_k != null) {
                    k_aimage_b[10] = k_image_k;
                    return;
                }
                break;
            case 4:
                for (int var21 = 0; var21 < k_i_U; var21++) {
                    k_aimage_c[var21] = readImage(readDataEntry(var0));
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                k_aimage_c[k_i_l] = createImage(bytes4, 0, bytes4.length);

                for (int var23 = 0; var23 < k_i_av; var23++) {
                    readImage(bytes);
                }

                k_image_a = readImage(bytes);
                return;
            case 6:
            case 7:
                int var24 = (var0 == 6 ? k_astr_c.length : k_astr_d.length) - 1;
                int var25 = var0 == 6 ? 0 : 1;
                bytes = readDataEntry(var0);

                int var26;
                for (var26 = 0; var26 < var24; var26++) {
                    k_aaimage_a[var25][var26] = readImage(bytes);
                }

                k_aaimage_a[var25][var26] = k_aimage_b[11];
                k_aimage_c[var0 == 6 ? k_i_m : k_i_n] = k_aimage_b[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                k_aimage_c[k_i_o] = readImage(bytes);
                if ((k_astr_a[k_i_av].equals("JP") || k_astr_a[k_i_av].equals("DOCOMO")) && k_image_b == null) {
                    k_image_b = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == k_ai_a[0]) {
                    bytes = readDataEntry(var0);
                    k_aimage_c[k_i_p] = readImage(bytes);
                    return;
                }

                if (var0 == k_i_k) {
                    releaseDataTable();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < k_aaimage_a.length; var1++) {
            if (k_aaimage_a[var1] != null) {
                for (int var2 = 0; var2 < k_aaimage_a[var1].length; var2++) {
                    k_aaimage_a[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < k_aimage_c.length; var3++) {
            k_aimage_c[var3] = null;
        }

        k_image_a = null;
        k_image_b = null;
        if (var0) {
            releaseDataTable();
            k_ab_a = null;
            k_aimage_a = null;

            for (int var4 = 0; var4 < k_i_J; var4++) {
                k_aimage_b[var4] = null;
            }

            k_aimage_b = null;
            k_as_a = null;
            k_astr_f = null;
            k_ai_c = null;
            k_str_i = null;
            k_aimage_c = null;
            k_aaimage_a = (Image[][])null;
            k_image_c = null;
            k_image_d = null;
            k_image_e = null;
            k_image_f = null;
            k_image_g = null;
            k_image_h = null;
            k_image_i = null;
            k_image_j = null;
            k_image_k = null;

            for (int var5 = 0; var5 < k_aimage_d.length; var5++) {
                k_aimage_d[var5] = null;
            }
        }

        System.gc();
    }

    public static void setSuspended(boolean var0) {
        if (!var0) {
            if (k_i_X == 5) {
                k_i_X = k_i_aa;
                k_i_ab = -1;
            }
        } else {
            if (k_i_X == 0 || k_i_X == 2) {
                k_i_aa = k_i_X;
                k_i_X = 5;
            }

            km_d_546();
        }
    }

    public static boolean updateAndHandleKey(int var0) {
        if (k_z_n) {
            return !k_z_i ? true : k_i_X == 4;
        }

        if (!k_z_h) {
            return true;
        }

        if (k_z_l) {
            k_z_l = false;
        } else {
            k_i_Y = var0;
        }

        switch (k_i_X) {
            case 0:
                if (k_i_ab >= k_i_ac) {
                    wrapAllTexts();
                    k_i_X = 1;
                    onPageSelected();
                } else {
                    loadStep(k_i_ab);
                }

                k_i_ab++;
                break;
            case 1:
                switch (k_i_Y) {
                    case 21:
                        if (k_z_k && k_i_ah > 0) {
                            k_i_ah--;
                            if (k_i_ah - k_i_ag < 0) {
                                k_i_ag--;
                                return false;
                            }
                        }

                        return false;
                    case 22:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    default:
                        return false;
                    case 23:
                        if (k_i_an <= 1) {
                            return false;
                        }

                        if (k_i_Z == 0) {
                            k_i_Z = k_i_V - 1;
                        } else {
                            k_i_Z--;
                        }

                        while (!k_az_b[k_i_Z]) {
                            if (k_i_Z == 0) {
                                k_i_Z = k_i_V - 1;
                            } else {
                                k_i_Z--;
                            }
                        }

                        k_z_d = true;
                    case 24:
                        if (k_i_an > 1) {
                            if (!k_z_d) {
                                if (k_i_Z == k_i_V - 1) {
                                    k_i_Z = 0;
                                } else {
                                    k_i_Z++;
                                }

                                while (!k_az_b[k_i_Z]) {
                                    if (k_i_Z == k_i_V - 1) {
                                        k_i_Z = 0;
                                    } else {
                                        k_i_Z++;
                                    }
                                }

                                k_z_e = true;
                            }

                            k_i_ag = 0;
                            k_i_ah = 0;
                            onPageSelected();
                        }

                        return false;
                    case 25:
                    case 27:
                        k_i_X = 6;
                        return false;
                    case 26:
                        k_i_X = 4;
                        return false;
                    case 32:
                        if (k_z_k && k_i_ah < k_i_ae - 1) {
                            k_i_ah++;
                            if (k_i_ah - k_i_ag >= k_i_af) {
                                k_i_ag++;
                                return false;
                            }
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                k_i_ab = getDataEntryForPage(k_i_Z);
                loadStep(k_i_ab);
                wrapAllTexts();
                k_i_X = 1;
                break;
            case 3:
                switch (k_i_Y) {
                    case 25:
                        k_str_g = k_str_f;
                        return false;
                    case 26:
                        k_i_X = 1;
                        k_str_f = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (k_z_f) {
                    k_canvas_a.setCommandListener(k_commandListener_a);
                    removeCommands();
                }

                k_z_g = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = null;
                text = k_astr_g[k_i_Z];
                if (k_z_k) {
                    text = k_aastr_a[k_i_ad][k_i_ah];
                }

                if (text != null && text.length() > 0) {
                    if (k_z_b) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + k_astr_a[k_i_av];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + k_astr_a[k_i_av] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    k_str_g = text;
                }
        }

        return false;
    }

    public static void km_a_105(int var0, int var1) {
        int var2;
        if ((var2 = km_b_417(var0, var1)) != 0) {
            k_i_Y = var2;
            k_z_l = true;
        }

        k_i_aA = 0;
        k_z_m = false;
    }

    public static void km_b_419(int var0, int var1) {
        int var2;
        if ((var2 = km_b_417(var0, var1)) != 0) {
            k_i_aA = var2;
        }
    }

    public static void km_c_522(int var0, int var1) {
        k_i_Y = 0;
        k_i_aA = 0;
        k_z_m = false;
        km_b_419(var0, var1);
    }

    private static int km_b_417(int var0, int var1) {
        if (var0 < 1 || var1 < 1) {
            return 0;
        }

        if (k_i_X != 0 && k_z_g) {
            if (k_z_k) {
                int var2 = k_i_ax * 5 / 100;
                int var3 = 1 + var2 + k_aimage_b[5].getWidth();
                int var4 = k_i_aw * 1 / 100;
                int var5 = var3 + k_aaimage_a[k_i_ad][0].getWidth() + var4;
                var4 *= 3;
                boolean var6 = var0 > k_i_aj + var4 && var0 < k_i_aj + k_i_al - var4;

                for (int var7 = k_i_ag; var7 < k_i_ag + k_i_af; var7++) {
                    if (var6 && var1 > k_i_aF + k_i_am * (var7 - k_i_ag) && var1 < k_i_aF + k_i_am * (var7 - k_i_ag) + k_i_am) {
                        if (k_i_ah == var7) {
                            return 25;
                        }

                        k_i_ah = var7;
                        return 0;
                    }
                }

                if (var6) {
                    var6 = var0 > k_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < k_i_aw - (k_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (k_i_af < k_i_ae && var6) {
                    if (k_i_ah > 0 && var1 > k_i_aG - (var5 - 2) / 2 && var1 < k_i_aG + (var5 - 2)) {
                        return 21;
                    }

                    if (k_i_ah < k_i_ae - 1 && var1 > k_i_aH - (var5 - 2) / 2 && var1 < k_i_aH + (var5 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > k_i_at && var0 < k_i_at + k_i_ar && var1 > k_i_au && var1 < k_i_au + k_i_as) {
                return 27;
            }

            int var8 = k_i_aw - k_aimage_b[7].getWidth();
            int var9 = (k_i_ax >> 1) - k_aimage_b[7].getHeight();
            int var10 = k_aimage_b[7].getHeight() * 2;
            int var11 = k_aimage_b[7].getWidth() * 2;
            if (var1 > var9 && var1 < var9 + var10) {
                if (var0 > 0 && var0 < 0 + var11) {
                    return 23;
                }

                if (var0 > var8 - var11 / 2 && var0 < var8 + var11) {
                    return 24;
                }
            }

            if (k_z_f) {
                return 0;
            }

            if (var1 >= k_i_ax - k_aimage_b[13].getHeight() * 2 && var1 <= k_i_ax) {
                if (var0 > k_i_e && var0 < k_aimage_b[13].getWidth() * 2 + k_i_e) {
                    k_z_m = true;
                    return 25;
                }

                if (var0 > k_i_aw - k_i_f - k_aimage_b[13].getWidth() * 2 && var0 < k_i_aw - k_i_f) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        k_i_Y = 0;
        k_i_aA = 0;
        k_z_l = true;
        k_z_m = false;
    }

    private static void onPageSelected() {
        k_i_ap = k_i_Z;
        k_i_ah = 0;
        k_i_ae = 0;
        k_i_ag = 0;
        k_z_k = false;
        k_z_j = k_astr_g[k_i_Z] != null && k_astr_g[k_i_Z].length() > 0 && k_astr_g[k_i_Z].compareTo("DEL") != 0;
        if (k_i_Z == k_i_m) {
            k_i_ad = 0;
            k_z_k = true;
            k_z_j = false;
        }

        if (k_i_Z == k_i_n) {
            k_i_ad = 1;
            k_z_k = true;
            k_z_j = false;
        }

        if (k_i_Z == k_i_o || k_i_Z == k_i_p) {
            k_z_j = true;
        }

        k_i_aq = k_i_y;
        if (k_ai_e[k_i_Z] == 4) {
            k_i_aq = k_i_z;
        }

        if (k_z_k) {
            k_i_ae = k_ai_d[k_i_ad];
        }
    }

    public static void paint(Graphics g) {
        if ((k_z_h || k_z_n) && !k_z_n) {
            Graphics g2 = g;
            setClipClamped(g, 0, 0, k_i_aw, k_i_ax);
            setClipClamped(g2, 0, 0, k_i_aw, k_i_ax);
            switch (k_i_X) {
                case 0:
                    g.setColor(0);
                    g.fillRect(0, 0, k_i_aw, k_i_ax);
                    drawProgressBar(g, k_i_az, k_i_aw * 3 / 4, k_i_ab, k_i_ac);
                    if (k_str_i != null) {
                        if (k_str_i.trim().equals("")) {
                            return;
                        }

                        g.setColor(16777215);
                        g.setFont(k_font_a);
                        g.drawString(k_str_i, k_i_ay, k_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    drawPage(g2);
                    if (System.currentTimeMillis() % 1000L > 500L || k_i_aA == 27 && !k_z_m) {
                        drawButton(g);
                        return;
                    }
                    break;
                case 2:
                    int height = k_font_a.getHeight();
                    g.setColor(255);
                    g.fillRect(0, k_i_az - height - 5, k_i_aw, height * 2);
                    int var3 = k_i_R;
                    k_i_R = 0;
                    drawTextById(k_i_I, g, k_i_ay, k_i_az - height, 65);
                    k_i_R = var3;
                    return;
                case 3:
                    drawPage(g2);
                    int var4 = k_i_ax * 40 / 100;
                    int var5 = k_i_aw;
                    fillAlphaRect(g, 0, var4, var5, k_i_ax - var4 * 2, -220209185);
                    g.setColor(39423);
                    g.drawRect(0, var4, var5 - 1, k_i_ax - var4 * 2 - 1);
                    g.drawRect(1, var4 + 1, var5 - 3, k_i_ax - var4 * 2 - 3);
                    drawTextById(k_i_C, g, k_i_ay, k_i_az, 3);
                    km_e_583(g);
                case 4:
                default:
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void fillAlphaRect(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int[] ints = new int[var3 * var4];

        for (int var7 = 0; var7 < ints.length; var7++) {
            ints[var7] = var5;
        }

        g.drawRGB(ints, 0, var3, var1, var2, var3, var4, true);
    }

    private static void drawPage(Graphics g) {
        layoutButton();
        g.setColor(16777215);
        if (k_az_a[0]) {
            g.setColor(0);
        }

        if (k_image_l != null) {
            g.drawImage(k_image_l, 0, 0, 0);
        } else {
            g.fillRect(0, 0, k_i_aw, k_i_ax);
        }

        if (k_z_k) {
            drawItemList(g);
        } else if (k_i_Z == k_i_p) {
            int var1 = k_i_aw / 2;
            int var2 = k_i_ax * 8 / 100;
            drawImage(g, k_aimage_c[k_i_p], var1, var2, 17);
            k_z_a = true;
            drawTextById(k_i_q, null, 0, 0, 0);
            boolean var3 = false;
            k_aimage_c[k_i_Z].getHeight();
            boolean var4 = false;
            boolean var5 = false;
            if (k_az_a[0]) {
                k_i_R = 0;
            }

            drawString(getText(k_i_r), g, k_i_aw - (k_aimage_b[4].getWidth() + 8) * 2, k_i_aw / 2, k_i_ax * 60 / 100, 3);
        } else if (k_i_Z == k_i_l) {
            boolean var6 = k_i_ax >= 128;
            boolean var7 = k_str_h != null && k_str_h.length() > 0;
            int var8 = var6 ? k_aimage_b[10].getHeight() : 0;
            int var9 = k_i_g + 3 * var8 / 5;
            if (k_aimage_c[k_i_l].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(k_i_ay + 20, var9, 3, 54);
                var9 += 54;
            } else if (k_aimage_c[k_i_l].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(k_i_ay + 14, var9, 2, 37);
                var9 += 37;
            } else if (k_aimage_c[k_i_l].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(k_i_ay + 11, var9, 1, 26);
                var9 += 26;
            }

            var9 += k_aimage_c[k_i_l].getHeight();
            drawImage(g, k_aimage_c[k_i_l], k_i_ay, var9, 33);
            drawImage(g, k_image_a, k_i_ay + (k_aimage_c[k_i_l].getWidth() >> 1) + 1, var9, 40);
            if (var6) {
                drawImage(g, k_aimage_b[10], k_i_ay, k_i_g, 17);
            }

            if (var7) {
                k_i_R = 2;
                int var10 = k_i_au - var9;
                byte var11 = 3;
                if (k_i_M * 2 > var10) {
                    var9 += k_i_M / 3;
                    var11 = 17;
                } else {
                    var9 += var10 / 2;
                }

                drawString(k_str_h, g, k_i_aw, k_i_ay, var9, var11);
            }
        } else if (k_i_Z == k_i_o) {
            boolean var12 = k_i_ax >= 128;
            int var13 = k_aimage_c[k_i_Z].getWidth() * 70 / 100;
            int var14 = k_aimage_c[k_i_Z].getHeight() >> 1;
            int var15 = (k_i_aw >> 1) - (var13 >> 1);
            int var16 = (k_i_ax >> 1) - (var14 >> 1);
            int var17 = var13;
            int var18 = var14;
            fillGradient(g, var15, var16, var17, var18, 16437549, 15812117, false);
            int var19 = k_i_ax / 2;
            drawImage(g, k_aimage_c[k_i_Z], k_i_ay, var19, 3);
            if (var12) {
                drawImage(g, k_aimage_b[10], k_i_ay, k_i_g, 17);
            }

            if (k_image_b == null) {
                k_z_a = true;
                drawString(getText(k_i_ap), null, 0, 0, 0, 0);
                var19 -= k_i_S / 2;
                int var20 = k_i_R;
                k_i_R = 0;
                drawString(getText(k_i_ap), g, k_aimage_c[k_i_Z].getWidth() / 2, k_i_ay, var19, 17);
                k_i_R = var20;
            } else {
                drawImage(g, k_image_b, k_i_ay, k_i_ax / 2, 3);
            }
        } else {
            k_z_a = true;
            drawString(getText(k_i_ap), g, 0, 0, 0, 0);
            int var21 = k_aimage_c[k_i_Z].getHeight();
            int var22 = 0;
            int var23 = 0;
            boolean var24 = false;
            if (k_i_T > k_i_aw - k_aimage_b[12].getWidth() * 2) {
                var22 = k_aimage_b[12].getHeight();
            } else if (k_i_T > k_i_aw - k_aimage_b[9].getWidth() * 2) {
                var22 = k_aimage_b[9].getHeight();
            }

            int var25 = var21 + k_i_S + var22;
            int var26 = Math.max(0, k_i_ax - var25);
            int var27 = k_i_aw <= 176 ? 2 : 0;
            if (k_i_S > k_i_M * 2 + var27 && var26 / 3 > (k_i_M + var27) / 2) {
                var25 = var21 + k_i_M * 2 + var22;
                var26 = Math.max(0, k_i_ax - var25);
                var24 = true;
            }

            int var28 = var26 / 3;
            if (var22 > 0) {
                int var29 = k_i_ax - k_aimage_b[12].getHeight();
                var25 = var21 + k_i_S;
                var26 = Math.max(0, k_i_ax - var25);
                if (k_i_S > k_i_M * 2 + var27 && var26 / 3 > k_i_S - (k_i_M + var27) * 2) {
                    var25 = var21 + k_i_M * 2;
                    var26 = Math.max(0, k_i_ax - var25);
                    var24 = true;
                }

                int var30 = var26 / 3;
                if (2 * var30 + k_i_S + k_aimage_c[k_i_Z].getHeight() < var29) {
                    var28 = var30;
                }
            }

            int var31 = var28;
            int var32 = var28;
            drawImage(g, k_aimage_c[k_i_Z], k_i_ay, var32, 17);
            var31 += var28 + k_aimage_c[k_i_Z].getHeight();
            if (k_az_a[0]) {
                k_i_R = 0;
            }

            if (var24) {
                var23 = -(k_i_M / 2);
            }

            drawString(getText(k_i_ap), g, 0, k_i_ay, var31 + var23, 17);
        }

        km_e_583(g);
        if (k_i_an > 1) {
            int var33 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var34 = 5;
            byte var35 = 7;
            boolean var36 = false;
            boolean var37 = false;
            if (k_z_d || k_i_aA == 23) {
                var34 = 4;
                k_i_W++;
            }

            if (k_z_e || k_i_aA == 24) {
                var35 = 6;
                k_i_W++;
            }

            int var38 = 1 + var33 + k_aimage_b[var34].getWidth();
            k_aimage_b[var34].getWidth();
            boolean var39 = false;
            drawImage(g, k_aimage_b[var34], var38, k_i_az, 10);
            drawImage(g, k_aimage_b[var35], k_i_aw - var38, k_i_az, 6);
            if (k_i_W > 4) {
                k_z_d = false;
                k_z_e = false;
                k_i_W = 0;
            }
        }
    }

    private static void drawItemList(Graphics g) {
        int var1 = k_i_g;
        if (k_i_ax > 128) {
            drawImage(g, k_aimage_c[k_i_Z], k_i_ay, k_i_g, 17);
            var1 += k_aimage_c[k_i_Z].getHeight();
        }

        int var2 = var1;
        k_i_R = 2;
        drawTextById(k_i_ap, g, k_i_ay, var2, 17);
        int var3 = Math.max(2 * k_i_M, k_aaimage_a[k_i_ad][k_aai_a[k_i_ad][0]].getHeight());
        k_z_a = true;
        drawTextById(k_i_ap, null, 0, 0, 0);
        int var4 = var2 + k_i_S;
        int var5;
        int var6 = var5 = k_i_ax * 7 / 100;
        int var7 = (k_i_ax / 2 - var4) * 2;
        int var8 = k_i_ax - k_aimage_b[12].getHeight() - 2 - var4;
        k_i_af = k_i_ae;
        if (var7 / var3 >= k_i_ae) {
            var4 = var4 + var7 / 2 - k_i_af * var3 / 2;
        } else {
            if (var8 / var3 < k_i_ae) {
                k_i_af = (var8 - 2 * var6) / var3;
            }

            var4 = var4 + var8 / 2 - k_i_af * var3 / 2;
        }

        int var9 = var4;
        if (k_i_af < k_i_ae) {
            int var10 = 16777215;
            if (k_i_ag > 0) {
                if (k_i_aA == 21) {
                    var10 = 46319;
                }

                drawScrollArrow(g, k_i_ay, var9 - var6, var5, var10, true, false);
                k_i_aG = var9 - var6;
            }

            if (k_i_ag + k_i_af < k_i_ae) {
                if (k_i_aA == 32) {
                    var10 = 46319;
                }

                drawScrollArrow(g, k_i_ay, var9 + k_i_af * var3 + var6, var5, var10, true, true);
                k_i_aH = var9 + k_i_af * var3;
            }
        }

        var9 = var4 + var3 / 2 + 1;
        k_i_al = k_i_aw - 3 * k_aimage_b[5].getWidth();
        if (k_i_aw > k_i_ax) {
            k_i_al = k_i_al - k_aimage_b[5].getWidth() / 2;
        }

        k_i_aj = (k_i_aw >> 1) - (k_i_al >> 1);
        int var11 = k_i_aw * 1 / 100;
        int var12;
        int var13 = (var12 = k_i_aj + var11) + k_aaimage_a[k_i_ad][0].getWidth() + var11;

        for (int var14 = k_i_ag; var14 < k_i_ag + k_i_af; var14++) {
            int var15 = k_aai_a[k_i_ad][var14];
            drawImage(g, k_aaimage_a[k_i_ad][var15], var12, var9, 6);
            if (k_i_ad == 2 || var15 == k_aai_b[k_i_ad].length - 1) {
                k_i_R = 2;
            }

            drawBitmapText(getText(k_aai_b[k_i_ad][var15]), g, var13, var9, 6);
            var9 += var3;
        }

        k_i_ai = k_i_ah - k_i_ag;
        k_i_ak = var4 + var3 * k_i_ai;
        k_i_am = var3;
        k_i_aF = var4;
        g.setColor(16545540);
        g.drawRect(k_i_aj, k_i_ak, k_i_al, k_i_am);
    }

    private static void drawScrollArrow(Graphics g, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var6 ? -1 : 1;
        if (var3 % 2 == 0) {
            var3--;
        }

        g.setColor(46319);
        if (var5) {
            fillTriangle(g, var1, var2, var1 - (var3 >> 1), var2 + var7 * (var3 >> 1), var1 + (var3 >> 1), var2 + var7 * (var3 >> 1));
        } else {
            fillTriangle(g, var1, var2, var1 - var7 * (var3 >> 1), var2 - (var3 >> 1), var1 - var7 * (var3 >> 1), var2 + (var3 >> 1));
        }

        g.setColor(var4);
        if (var5) {
            fillTriangle(
                g, var1, var2 + var7, var1 - (var3 >> 1) + 2, var2 + var7 * (var3 >> 1) - var7, var1 + (var3 >> 1) - 2, var2 + var7 * (var3 >> 1) - var7
            );
        } else {
            fillTriangle(
                g, var1 - var7, var2, var1 - var7 * (var3 >> 1) + var7, var2 - (var3 >> 1) + 2, var1 - var7 * (var3 >> 1) + var7, var2 + (var3 >> 1) - 2
            );
        }
    }

    private static void layoutButton() {
        k_z_a = true;
        drawTextById(k_i_aq, null, 0, 0, 3);
        int glyphField = getGlyphField(32, k_i_P) / 2;
        int glyphField2 = getGlyphField(32, k_i_Q) / 3;
        k_i_ar = k_i_T + glyphField;
        k_i_as = k_i_S + glyphField2;
        if ((k_i_S + k_i_as) % 2 != 0) {
            k_i_as++;
        }

        k_i_at = k_i_ay - k_i_ar / 2;
        if (k_ai_e[k_i_Z] == 4 || k_i_Z == k_i_p) {
            k_i_au = k_i_h - k_i_as / 2;
        } else if (k_i_Z == k_i_l || k_i_Z == k_i_o) {
            k_i_au = k_i_i - k_i_as / 2;
        }

        if (k_az_a[0] && k_i_Z == k_i_p) {
            k_i_au = k_i_ax * 80 / 100;
        }
    }

    private static void drawButton(Graphics g) {
        if (k_z_j) {
            g.setColor(k_i_d);
            if (k_az_a[0]) {
                g.setColor(16744192);
            }

            if (!k_z_m && k_i_aA == 27) {
                g.setColor(14588928);
                g.drawRect(k_i_at - 2, k_i_au - 2, k_i_ar + 3, k_i_as + 4);
                g.drawRect(k_i_at - 1, k_i_au - 1, k_i_ar + 1, k_i_as + 2);
                g.setColor(5767410);
            }

            k_i_R = 0;
            g.fillRect(k_i_at, k_i_au, k_i_ar, k_i_as + 1);
            drawTextById(k_i_aq, g, k_i_ay, k_i_au + (k_i_as >> 1), 3);
        }
    }

    private static void km_e_583(Graphics g) {
        int var1 = k_i_ax - 2;
        int var2 = k_i_e;
        int var3 = k_i_aw - k_i_f;
        if (!k_z_f) {
            Image image = k_aimage_b[12];
            Image image2 = k_aimage_b[12];
            if (k_i_aA == 26) {
                image2 = k_aimage_b[13];
            } else if (k_i_aA == 25 && k_z_m) {
                image = k_aimage_b[13];
            }

            k_b_b = (byte)(k_b_b | 1);
            k_b_a = (byte)(k_b_a | 1);
            k_b_b = (byte)(k_b_b | 2);
            k_b_a = (byte)(k_b_a | 2);
            if ((k_b_b & 1) != 0) {
                drawImage(g, image, var2, var1, 36);
            }

            if ((k_b_b & 2) != 0) {
                drawImage(g, image2, var3, var1, 40);
            }

            var2 += k_aimage_b[12].getWidth() / 2 - k_aimage_b[9].getWidth() / 2;
            var3 += -k_aimage_b[12].getWidth() / 2 + k_aimage_b[8].getWidth() / 2;
            var1 += -k_aimage_b[12].getHeight() / 2 + k_aimage_b[9].getHeight() / 2;
            k_b_a = (byte)(k_b_a | 1);
            k_b_a = (byte)(k_b_a | 2);
            if ((k_b_a & 1) != 0) {
                drawImage(g, k_aimage_b[9], var2, var1, 36);
            }

            if ((k_b_a & 2) != 0) {
                drawImage(g, k_aimage_b[8], var3, var1, 40);
            }
        }
    }

    private static void setCommands(boolean var0, boolean var1) {
        if (k_command_b != null) {
            k_canvas_a.removeCommand(k_command_b);
        }

        if (k_command_a != null) {
            k_canvas_a.removeCommand(k_command_a);
        }

        if (var0) {
            k_canvas_a.addCommand(k_command_a);
        }

        if (var1) {
            k_canvas_a.addCommand(k_command_b);
        }
    }

    private static void removeCommands() {
        if (k_command_b != null) {
            k_canvas_a.removeCommand(k_command_b);
            k_command_b = null;
        }

        if (k_command_a != null) {
            k_canvas_a.removeCommand(k_command_a);
            k_command_a = null;
        }
    }

    private static void fillGradient(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (var2 + var4 > k_i_ax) {
            var4 = k_i_ax - var2;
        }

        if (var1 + var3 > k_i_aw) {
            var3 = k_i_aw - var1;
        }

        int var8 = var5 >> 16;
        int var9 = var5 >> 8 & 0xFF;
        int var10 = var5 & 0xFF;
        int var11 = var6 >> 16;
        int var12 = var6 >> 8 & 0xFF;
        int var13 = var6 & 0xFF;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var13 - var10;
        int var17 = var8;
        int var18 = var9;
        int var19 = var10;
        int var20 = 0;

        for (int var21 = var2; var21 < var2 + var4; var21++) {
            if (var7) {
                if (var21 < var4 / 2) {
                    var20 = var21;
                } else if (var21 == var4 / 2) {
                    var17 = var11;
                    var18 = var12;
                    var19 = var13;
                    var20 = 0;
                } else {
                    var20 = var4 / 2 - var21;
                }

                g.setColor(var17 + var14 * var20 / (k_i_ax / 2), var18 + var15 * var20 / (k_i_ax / 2), var19 + var16 * var20 / (k_i_ax / 2));
            } else {
                int var22 = var8 + (var21 - var2) * var14 / var4;
                int var23 = var9 + (var21 - var2) * var15 / var4;
                int var24 = var10 + (var21 - var2) * var16 / var4;
                g.setColor(var22, var23, var24);
            }

            g.drawLine(var1, var21, var1 + var3, var21);
        }
    }

    private static Image recolorPngPalette(byte[] bytes, int var1, int var2, int var3, int var4) {
        int var5 = 0;

        for (int var6 = var1; var5 == 0 && var6 < var1 + var2; var6++) {
            if ((bytes[var6] & 255) == 80 && (bytes[var6 + 1] & 255) == 76 && (bytes[var6 + 2] & 255) == 84 && (bytes[var6 + 3] & 255) == 69) {
                var5 = var6;
            }
        }

        int var7 = (bytes[var5 - 4] << 24 & 0xFF000000) + (bytes[var5 - 3] << 16 & 0xFF0000) + (bytes[var5 - 2] << 8 & 0xFF00) + (bytes[var5 - 1] << 0 & 0xFF);
        bytes[var5 + 4 + 3 * var3] = (byte)((var4 & 0xFF0000) >> 16);
        bytes[var5 + 4 + 3 * var3 + 1] = (byte)((var4 & 0xFF00) >> 8);
        bytes[var5 + 4 + 3 * var3 + 2] = (byte)(var4 & 0xFF);
        byte[] bytes2 = new byte[var7 + 4];
        System.arraycopy(bytes, var5, bytes2, 0, var7 + 4);
        long[] longs = new long[256];

        for (int var10 = 0; var10 < 256; var10++) {
            long var11 = var10;

            for (int var12 = 0; var12 < 8; var12++) {
                if ((var11 & 1L) == 1L) {
                    var11 = 3988292384L ^ var11 >> 1;
                } else {
                    var11 >>= 1;
                }
            }

            longs[var10] = var11;
        }

        long var13 = 4294967295L;

        for (int var14 = 0; var14 < bytes2.length; var14++) {
            var13 = longs[(int)(var13 ^ bytes2[var14]) & 0xFF] ^ var13 >> 8;
        }

        var13 ^= 4294967295L;
        bytes[var5 + 4 + var7] = (byte)((var13 & -16777216L) >> 24);
        bytes[var5 + 4 + var7 + 1] = (byte)((var13 & 16711680L) >> 16);
        bytes[var5 + 4 + var7 + 2] = (byte)((var13 & 65280L) >> 8);
        bytes[var5 + 4 + var7 + 3] = (byte)((var13 & 255L) >> 0);
        System.gc();
        return createImage(bytes, var1, var2);
    }

    private static void drawProgressBar(Graphics g, int var1, int var2, int var3, int var4) {
        if (var3 > var4) {
            var3 = var4;
        }

        int var5 = (k_i_aw - var2) / 2;
        g.setColor(16777215);
        g.drawRect(var5, var1, var2, 6);
        int var6 = (var2 - 2 - 2) * var3 / var4 + 1;
        g.setColor(16711680);
        g.fillRect(var5 + 1 + 1, var1 + 1 + 1, var6, 3);
    }

    private static void fillTriangle(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        g.fillTriangle(var1, var2, var3, var4, var5, var6);
    }

    private static void drawGlyph(Graphics g, Image image, int var2, int var3, int var4, int var5, int var6, int var7) {
        g.drawRegion(image, var2, var3, var4, var5, 0, var6, var7, 20);
    }

    private static void drawImage(Graphics g, Image image, int var2, int var3, int var4) {
        g.drawImage(image, var2, var3, var4);
    }

    private static void setClipClamped(Graphics g, int var1, int var2, int var3, int var4) {
        var1 = Math.max(var1, 0);
        var2 = Math.max(var2, 0);
        var3 = Math.min(var3, k_i_aw);
        var4 = Math.min(var4, k_i_ax);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
        while (k_z_g) {
            try {
                if (k_str_g != null) {
                    k_str_c = k_str_g;
                    openPendingUrl();
                    k_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception e) {
            }
        }
    }

    private static void touchRecordStore() {
        RecordStore store = null;

        try {
            store = RecordStore.openRecordStore("igp19", false);
        } catch (Exception e) {
            try {
                store = RecordStore.openRecordStore("igp19", true);
            } catch (Exception e2) {
            }
        }

        try {
            if (store != null) {
                store.closeRecordStore();
            }
        } catch (Exception e3) {
        }
    }

    private static void openPendingUrl() {
        if (k_str_c != null && k_str_c.length() > 0) {
            String text = k_str_c;
            k_str_c = null;
            new StringBuffer().append("urlPlatformRequest = ").append(text);

            try {
                String text2 = text;
                k_mIDlet_a.platformRequest(text2);
                Thread.sleep(200L);
            } catch (Exception e) {
            }

            k_i_X = 4;
            k_mIDlet_a.notifyDestroyed();
        }
    }

    public final void commandAction(Command command, Displayable var1) {
        if (k_z_f) {
            if (command == k_command_a) {
                updateAndHandleKey(25);
                return;
            }

            if (command == k_command_b) {
                updateAndHandleKey(26);
            }
        }
    }

    private static final String getAppProperty(String text) {
        return k_mIDlet_a.getAppProperty(text);
    }

    private static InputStream openResource(String text) {
        return "a".getClass().getResourceAsStream(text);
    }

    private static void wrapAllTexts() {
        int var0 = k_i_aw;

        try {
            int var1 = k_i_aw - 3 * k_aimage_b[5].getWidth();
            if (k_i_aw > k_i_ax) {
                var1 -= k_aimage_b[5].getWidth() / 2;
            }

            int var2 = (k_i_aw >> 1) - (var1 >> 1);
            int var3 = k_i_aw * 1 / 100;
            int var4;
            int var5 = (var4 = var2 + var3) + k_aaimage_a[k_i_ad][0].getWidth() + var3;
            var0 = var2 + var1 - var5;
        } catch (Exception e) {
        }

        try {
            for (int var7 = 0; var7 < k_astr_f.length; var7++) {
                if (k_astr_f[var7] != null
                    && (var7 == k_i_s || var7 == k_i_u || var7 == k_i_y || var7 < k_i_q || var7 >= k_i_D && var7 < k_i_F + k_astr_d.length)) {
                    int var8;
                    byte var9;
                    label102: {
                        var8 = k_i_aw;
                        var9 = 3;
                        int var10;
                        if ((k_astr_c.length <= 1 || var7 < k_i_D || var7 >= k_i_D + k_astr_c.length)
                            && (k_astr_d.length <= 1 || var7 < k_i_F || var7 >= k_i_F + k_astr_d.length)) {
                            if (var7 != k_i_s && var7 != k_i_u && var7 != k_i_y) {
                                if (var7 != k_i_q - 1) {
                                    break label102;
                                }

                                var10 = k_aimage_c[k_i_o] != null ? k_aimage_c[k_i_o].getWidth() >> 1 : k_i_aw;
                            } else {
                                var9 = 2;
                                var10 = k_i_aw - k_aimage_b[12].getWidth() * 2 - 8;
                            }
                        } else {
                            var10 = var0;
                        }

                        var8 = var10;
                    }

                    k_astr_f[var7] = wrapText(k_astr_f[var7], var8, var9, true);
                    k_astr_f[var7] = removeBreakMarks(k_astr_f[var7]);
                }
            }
        } catch (Exception e2) {
        }
    }

    private static String wrapText(String text, int var1, int var2, boolean var3) {
        String text2 = "";
        int var5 = 0;
        int var6 = 0;
        if (var3) {
            text = insertCjkBreakMarks(text);
        }

        short[] shorts = computeLineBreaks(text, var1, var3);

        for (int var8 = 0; var8 < shorts[0]; var8++) {
            if (var5 != 0) {
                var6++;
                text2 = text2.trim();
                if (var6 >= var2) {
                    break;
                }

                text2 = text2 + "\n";
            }

            text2 = text2 + text.substring(var5, shorts[(var8 << 1) + 1]);
            var5 = shorts[(var8 << 1) + 1];
            if (text.length() != var5 && text.charAt(shorts[(var8 << 1) + 1]) == '\n') {
                var5++;
            }
        }

        return text2;
    }

    private static short[] computeLineBreaks(String text, int var1, boolean var2) {
        int var3 = text.length();
        short var4 = 0;
        int var5 = 1;
        int var6 = 0;
        int var7 = 0;
        boolean var8 = false;
        short var9 = 0;

        for (int var10 = 0; var10 < var3; var10++) {
            char var11;
            if ((var11 = text.charAt(var10)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var11, k_i_P));
                var7 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), k_i_P) > var1) {
                    var6 = var7;
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }

                if (var4 > var1) {
                    var8 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_P))) {
                        i--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && text.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

                    if (var13 == 1 && var10 == var3 - 2) {
                        var6 = var7;
                    } else {
                        var10 = --var6;
                    }

                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var11, k_i_P));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var4 > var1) {
                    var8 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_P))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var10 = --var6;
                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '\n') {
                k_as_b[var5++] = (short)var10;
                k_as_b[var5++] = var4;
                var4 = 0;
                var9 = 0;
            } else {
                int glyphField = getGlyphField(var11, k_i_P) + k_i_j;
                var9 = (short)(var9 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var8) {
                    var8 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, k_i_Q))) {
                        i3--;
                    }

                    k_as_b[var5++] = (short)(var6 + 1);
                    k_as_b[var5++] = (short)(var4 - var9);
                    var4 = 0;
                    var10 = var6;
                }
            }
        }

        if (var4 != 0) {
            k_as_b[var5++] = (short)var3;
            k_as_b[var5++] = var4;
        }

        k_as_b[0] = (short)(var5 / 2);
        return k_as_b;
    }

    private static String insertCjkBreakMarks(String text) {
        String text2 = "";
        char[] chars = text.toCharArray();

        for (int i = 0; i < text.length(); i++) {
            if (chars[i] == '，' || chars[i] == '！' || chars[i] == '？' || chars[i] == '；' || chars[i] == '：') {
                text2 = text2 + chars[i];
                text2 = text2 + '|';
            } else if (chars[i] == '\b') {
                text2 = text2 + '|';
            } else if (chars[i] == '\n') {
                text2 = text2 + ' ';
            } else {
                text2 = text2 + chars[i];
            }
        }

        if (k_astr_a[k_i_av].equals("ZH-TW") && text2.indexOf(124) == -1 && text2.indexOf(32) == -1 && text2.length() > 5) {
            text2 = text2.substring(0, text2.length() >> 1) + "|" + text2.substring(text2.length() >> 1, text2.length());
        }

        return text2;
    }

    private static String removeBreakMarks(String text) {
        String text2 = "";
        char[] chars = text.toCharArray();

        for (int i = 0; i < text.length(); i++) {
            if (chars[i] != '|') {
                text2 = text2 + chars[i];
            }
        }

        return text2;
    }
}
