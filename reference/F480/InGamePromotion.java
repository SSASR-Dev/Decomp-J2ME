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
    private static String u_str_a = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a;
    private static String u_str_c = "";
    private static int u_i_a = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b = 13568256;
    private static int u_i_c = 2;
    private static int u_i_d = 2;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a = new int[1];
    private static int u_i_i;
    private static int u_i_j = -1;
    private static int u_i_k = 8;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n;
    private static int u_i_o;
    private static int u_i_p;
    private static int u_i_q;
    private static int u_i_r;
    private static int u_i_s;
    private static int u_i_t;
    private static int u_i_u;
    private static int u_i_v;
    private static int u_i_w;
    private static int u_i_x;
    private static int u_i_y;
    private static int u_i_z;
    private static int u_i_A;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int u_i_F;
    private static int u_i_G;
    private static int u_i_H;
    private static int u_i_I;
    private static int u_i_J = 14;
    private static int u_i_K;
    private static int[] u_ai_b;
    private static byte[][] u_aab_a;
    private static int u_i_L;
    private static byte[] u_ab_a;
    private static int u_i_M;
    private static int u_i_N = 0;
    private static int u_i_O = 1;
    private static int u_i_P = 2;
    private static int u_i_Q = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R;
    private static int[] u_ai_c;
    private static int u_i_S;
    private static int u_i_T;
    private static boolean u_z_a;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b;
    private static boolean u_z_c;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U;
    private static int u_i_V;
    private static String[] u_astr_f;
    private static short[] u_as_a;
    private static int u_i_W;
    private static boolean u_z_d;
    private static boolean u_z_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_or_a = null;
    private static boolean u_z_g = false;
    private static String u_str_g = null;
    private static boolean u_z_h = false;
    private static boolean u_z_i = false;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image u_image_c;
    private static Image u_image_d;
    private static Image u_image_e;
    private static Image u_image_f;
    private static Image u_image_g;
    private static Image u_image_h;
    private static Image u_image_i;
    private static Image u_image_j;
    private static Image[] u_aimage_d;
    private static Image u_image_k;
    private static Image[][] u_aaimage_a;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a;
    private static int[][] u_aai_b;
    private static int[] u_ai_d;
    private static int u_i_ad;
    private static int u_i_ae;
    private static int u_i_af;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e;
    private static boolean[] u_az_b;
    private static int u_i_ao = 0;
    private static int u_i_ap;
    private static boolean u_z_j;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static int u_i_az;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aB = -1;
    private static int u_i_aC = -1;
    private static int u_i_aD = -1;
    private static int u_i_aE = -1;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aI = 0;
    private static short[] u_as_b = new short[50];

    private static boolean openDataTable() {
        releaseDataTable();

        try {
            InputStream in;
            u_ai_b = new int[u_i_K = (u_i_K = (in = openResource("/dataIGP")).read() & 0xFF) + ((in.read() & 0xFF) << 8)];

            for (int var1 = 0; var1 < u_i_K; var1++) {
                u_ai_b[var1] = in.read() & 0xFF;
                u_ai_b[var1] = u_ai_b[var1] + ((in.read() & 0xFF) << 8);
                u_ai_b[var1] = u_ai_b[var1] + ((in.read() & 0xFF) << 16);
                u_ai_b[var1] = u_ai_b[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void releaseDataTable() {
        u_ai_b = null;
        u_aab_a = null;
        u_i_K = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_K - 1) {
            int var1;
            if ((var1 = u_ai_b[var0 + 1] - u_ai_b[var0]) == 0) {
                return null;
            }

            byte[] bytes = null;

            try {
                InputStream in;
                (in = openResource("/dataIGP")).skip(2 + 4 * u_i_K + u_ai_b[var0]);
                var0 = (bytes = new byte[var1]).length;

                while (var0 > 0) {
                    var0 -= in.read(bytes);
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
        return (bytes[u_i_L++] & 0xFF) + ((bytes[u_i_L++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, u_i_L, bytes2, 0, var1);
        u_i_L += var1;
        return bytes2;
    }

    private static Image readImage(byte[] bytes) {
        byte[] bytes2;
        return Image.createImage(bytes2 = readBlock(bytes), 0, bytes2.length);
    }

    private static String getText(int var0) {
        return "" + u_astr_f[var0];
    }

    private static int getGlyphField(int var0, int var1) {
        if (u_i_aI != 0) {
            if (var1 != 0 && var1 != u_i_O) {
                return u_ab_a[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a[var0 * 6 + var1] & 255;
            var0 = u_ab_a[var0 * 6 + var1 + 1] & 255;
            int var3;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return u_ab_a[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void drawTextById(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, u_i_aw, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        text = text;
        u_ai_c[0] = 0;
        u_i_T = 0;
        int var5 = 0;
        int var6 = text.length();
        int var7 = 0;
        if (u_i_aw <= 176 && u_ai_e[u_i_Z] == 4) {
            var7 += 2;
        }

        for (int var8 = 0; var8 < var6; var8++) {
            char var9;
            if ((var9 = text.charAt(var8)) != '\n' || var5 >= 10) {
                if (var9 != '\\' || text.charAt(++var8) != 'N') {
                    if (var9 != 0 && var9 != 1) {
                        u_ai_c[var5] = u_ai_c[var5] + getGlyphField(var9, u_i_P) + u_i_h;
                    }
                    continue;
                }
            }

            u_ai_c[var5] = u_ai_c[var5] - u_i_h;
            if (u_ai_c[var5] > u_i_T) {
                u_i_T = u_ai_c[var5];
            }

            u_ai_c[++var5] = 0;
        }

        u_ai_c[var5] = u_ai_c[var5] - u_i_h;
        if (u_ai_c[var5] > u_i_T) {
            u_i_T = u_ai_c[var5];
        }

        u_i_S = (var5 + 1) * u_i_M + var5 * (var7 + 0);
        if (u_z_a) {
            u_z_a = false;
        } else {
            var3 += (var7 + 0) * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_S;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_S >> 1;
            }

            int var10 = var2;
            boolean var11 = true;
            boolean var12 = false;
            setClipClamped(g, 0, 0, u_i_aw, u_i_ax);

            for (int var13 = 0; var13 < var6; var13++) {
                char var14 = text.charAt(var13);
                if (var11) {
                    var10 = var2;
                    if ((var4 & 8) != 0) {
                        var10 = var2 - u_ai_c[var5];
                    } else if ((var4 & 1) != 0) {
                        var10 = var2 - (u_ai_c[var5] >> 1);
                    }

                    var11 = false;
                }

                label82:
                if (var14 != '\n' || var5 >= 10) {
                    if (var14 == '\\') {
                        if (text.charAt(++var13) == 'N') {
                            break label82;
                        }
                    }

                    if (var12) {
                        var12 = false;
                        char var15;
                        if ((var15 = text.charAt(var13 - 2)) == ' ') {
                            var10 -= getGlyphField(var15, u_i_P) + u_i_h >> 1;
                        }

                        if (var14 == ' ') {
                            var10 += getGlyphField(var14, u_i_P) + u_i_h >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var10, var3, getGlyphField(var14, u_i_P), getGlyphField(var14, u_i_Q));
                    Image image = u_aimage_a[u_i_R];
                    int glyphField = getGlyphField(var14, 0);
                    int glyphField2 = getGlyphField(var14, u_i_O);
                    int glyphField3 = getGlyphField(var14, u_i_P);
                    int glyphField4 = getGlyphField(var14, u_i_Q);
                    int var21 = var3;
                    int var22 = var10;
                    int var23 = glyphField4;
                    int var24 = glyphField3;
                    int var25 = glyphField2;
                    int var26 = glyphField;
                    Image image2 = image;
                    g.drawRegion(image2, var26, var25, var24, var23, 0, var22, var21, 20);
                    var10 += getGlyphField(var14, u_i_P) + u_i_h;
                    continue;
                }

                var3 += u_i_M + var7 - 1;
                var5++;
                var11 = true;
                var12 = true;
            }

            setClipClamped(g, 0, 0, u_i_aw, u_i_ax);
            u_i_R = 1;
        }
    }

    public static void um_a_181(MIDlet var0, Canvas canvas, int var2, int var3) {
        Object obj = null;
        var3 = var3;
        var2 = var2;
        canvas = canvas;
        var0 = var0;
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
            .append((Object)null)
            .append(")");
        u_i_aw = var2;
        u_i_ax = var3;
        u_i_ay = u_i_aw >> 1;
        u_i_az = u_i_ax >> 1;
        u_i_e = u_i_ax * 5 / 100;
        u_i_f = u_i_ax / 2;
        u_i_g = u_i_ax * 93 / 100;
        if (2 > u_i_aw) {
            u_i_c = 2;
        }

        if (2 > u_i_aw) {
            u_i_d = 2;
        }

        if (u_mIDlet_a == null && canvas != null) {
            u_mIDlet_a = var0;
            u_canvas_a = canvas;
            loadConfiguration();
            String text = u_str_b;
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
            if (u_z_c) {
                String text4 = text2;
                text = resolveTemplateUrl(u_mIDlet_a.getAppProperty(text4), text, text3);
            } else {
                String text5 = "URL-" + text;
                text = u_mIDlet_a.getAppProperty(text5);
            }

            if (isValueUsable(text, 7) && (text.toUpperCase().compareTo("NO") != 0 || text.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = text;
                if (u_az_b[var0] && var0 != u_i_l) {
                    u_i_ao++;
                    u_ai_e[var0] = 4;
                    if (u_z_b) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao < 10 ? "0" : "") + u_i_ao;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        u_aastr_a[var0] = new String[length];
        u_aai_a[var0] = new int[length];
        u_aai_b[var0] = new int[length];
        int var5 = 0;
        if (!u_az_a[0]) {
            String text2 = "";
            if (u_z_c) {
                try {
                    String text3 = text;
                    text = u_mIDlet_a.getAppProperty(text3);
                    if (var0 != 2) {
                        text2 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b) {
                        text2 = u_str_j + "&ctg=XXXX";
                    } else if (u_str_j.length() > 0) {
                        text2 = u_str_j;
                    }
                } catch (Exception e) {
                }
            }

            for (int var9 = 0; var9 < strings.length; var9++) {
                try {
                    String text4 = "";
                    if (var0 != 2 && var9 == length - 1) {
                        if (!u_z_c) {
                            text4 = u_astr_a[var0];
                            text4 = u_mIDlet_a.getAppProperty(text4);
                        } else if (u_str_j.length() > 0) {
                            text4 = "IGP-CATEGORIES";
                            text4 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(text4), strings[var9], u_str_j + (u_z_b ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c) {
                        if (strings[var9].compareTo("GLDT") == 0) {
                            text4 = resolveTemplateUrl(text, strings[var9], u_str_e);
                        } else if (strings[var9].compareTo("CATALOG") == 0) {
                            text4 = u_str_j;
                        } else {
                            text4 = resolveTemplateUrl(text, strings[var9], text2);
                        }
                    } else {
                        text4 = u_astr_a[var0] + "-" + strings[var9];
                        text4 = u_mIDlet_a.getAppProperty(text4);
                    }

                    if (isValueUsable(text4, 7)) {
                        u_aastr_a[var0][var5] = text4;
                        u_aai_a[var0][var5++] = var9;
                        int var11 = var2 - (strings.length - 1) + var9;
                        u_aai_b[var0][var9] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                u_az_b[u_i_m + var0] = true;
                u_ai_d[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, u_i_L, var3);
            u_i_L += var3;
        }

        return strings;
    }

    private static void loadConfiguration() {
        String[] strings;
        try {
            if (!openDataTable()) {
                u_z_h = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            u_i_L += var2;
            u_astr_b = readStringArray(bytes);
            strings = readStringArray(bytes);
            u_astr_c = readStringArray(bytes);
            u_astr_d = readStringArray(bytes);
            u_astr_e = readStringArray(bytes);

            for (int var3 = 0; var3 < u_az_a.length; var3++) {
                u_az_a[var3] = readU16(bytes) == 1;
            }

            try {
                int var4 = readU16(bytes);
                if ((u_str_c = new String(bytes, u_i_L, var4)).equals("2.1z")) {
                    u_i_aI = 2;
                    u_i_O = 2;
                    u_i_P = 4;
                    u_i_Q = 5;
                }

                if (!u_str_c.startsWith(u_str_a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a);
                }
            } catch (Exception e) {
                u_z_h = false;
            }

            releaseDataTable();
        } catch (Exception e2) {
            u_z_h = false;
            return;
        }

        String[] strings2 = strings;
        int var8 = (strings.length - 1 > 0 ? strings2.length - 1 : 0) + 4;
        u_i_q = ++var8;
        int var9 = u_i_C = (
                u_i_B = (
                        u_i_A = (
                                u_i_z = (u_i_y = (u_i_x = (u_i_w = (u_i_v = (u_i_u = (u_i_t = (u_i_s = (u_i_r = var8 + 1) + 1) + 1) + 1) + 1) + 1) + 1) + 1)
                                    + 1
                            )
                            + 1
                    )
                    + 1
            )
            + 1;
        if (u_astr_c.length > 1) {
            u_i_E = (u_i_D = var9 + 1) + (u_astr_c.length - 1);
        } else {
            u_i_E = var9 + 1;
        }

        int var10 = u_i_E;
        if (u_astr_d.length > 1) {
            u_i_G = (u_i_F = var10 + 1) + (u_astr_d.length - 1);
        } else {
            u_i_G = var10 + 1;
        }

        int var11 = u_i_G;
        u_i_I = (u_i_H = u_i_G + 1) + 1;
        u_aimage_d = new Image[u_i_U = strings.length];
        u_i_V = u_i_U + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);

        for (int var12 = 0; var12 < u_az_a.length; var12++) {
            if (u_az_a[var12]) {
                u_ai_a[var12] = ++u_i_k;
            } else {
                u_ai_a[var12] = --u_i_j;
            }
        }

        u_i_i = ++u_i_k;
        u_astr_g = new String[u_i_V];
        u_az_b = new boolean[u_i_V];
        u_ai_e = new int[u_i_V];

        for (int var13 = 0; var13 < u_az_b.length; var13++) {
            u_az_b[var13] = false;
        }

        u_i_p = (u_i_o = (u_i_n = (u_i_m = (u_i_l = u_i_U) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d = new int[3];

        try {
            String text = "URL-TEMPLATE-GAME";
            u_str_e = u_mIDlet_a.getAppProperty(text).trim();
            u_z_c = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b = true;
            }
        } catch (Exception e3) {
        }

        for (int var16 = 0; var16 < u_i_U; var16++) {
            registerPage(var16, strings[var16], 7, "IGP-PROMOS", u_str_e);
        }

        try {
            String text2 = "URL-OPERATOR";
            String text3;
            if (isValueUsable(text3 = u_mIDlet_a.getAppProperty(text2).trim(), 7)) {
                u_str_j = text3;
            }

            text2 = "URL-PT";
            u_str_h = u_mIDlet_a.getAppProperty(text2);
        } catch (Exception e4) {
        }

        if (!u_az_a[0]) {
            if (u_z_c) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b ? "&ctg=XXXX" : ""));
                }
            } else {
                String text4 = "URL-PROMO";
                String text5;
                if ((text5 = u_mIDlet_a.getAppProperty(text4)) != null) {
                    text4 = "URL-PROMO";
                    if (isValueUsable(u_mIDlet_a.getAppProperty(text4), 7)) {
                        u_astr_g[u_i_l] = text5;
                        u_az_b[u_i_l] = true;
                        u_ai_e[u_i_l] = 5;
                    }
                }
            }
        }

        registerItemList(0, u_astr_c, u_i_E, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_G, "IGP-BS");
        if (!u_az_a[0]) {
            if (u_z_c) {
                String text6 = "IGP-CATEGORIES";
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a.getAppProperty(text6), "OP", u_str_j), 7)) {
                    if (isValueUsable(u_str_j, 7)) {
                        u_az_b[u_i_o] = true;
                    }

                    u_astr_g[u_i_o] = u_str_j;
                }
            } else if (isValueUsable(u_str_j, 7)) {
                u_astr_g[u_i_o] = u_str_j;
                u_az_b[u_i_o] = true;
            }

            if (u_az_b[u_i_o] && u_z_b) {
                u_astr_g[u_i_o] = u_astr_g[u_i_o] + "&ctg=CCTL";
            }
        }

        if (u_az_a[0]) {
            try {
                if (isValueUsable(u_str_j, 7)) {
                    u_astr_g[u_i_p] = u_str_j;
                    u_az_b[u_i_p] = true;
                }
            } catch (Exception e5) {
            }
        }

        if ((u_i_an = countAvailablePages()) > 0) {
            u_z_h = true;
        }

        new StringBuffer().append("isAvailable = ").append(u_z_h);
    }

    public static boolean um_a_64() {
        return (u_z_h && countAvailablePages() > 0 ? 0 : -1) != -1;
    }

    public static void um_a_151(String text, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(text).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        km_d_546();
        u_z_n = false;
        byte var2 = 0;
        text = text;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = text;
            u_i_ab = -1;
            u_i_X = 0;
            u_i_aa = -1;
            u_i_Z = 0;
            u_i_ag = 0;
            u_i_ah = 0;
            u_ai_c = new int[10];
            u_z_g = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac = 4 + u_i_V;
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

        u_i_Z = findFirstAvailablePage();
        if (u_z_f) {
            u_canvas_a.setCommandListener(u_or_a);
        }
    }

    private static int countAvailablePages() {
        int var0 = 0;

        for (int var1 = 0; var1 < u_az_b.length; var1++) {
            if (u_az_b[var1]) {
                var0++;
            }
        }

        return var0;
    }

    private static int findFirstAvailablePage() {
        for (int var0 = 0; var0 < u_az_b.length; var0++) {
            if (u_az_b[var0]) {
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
        if (u_str_h != null) {
            int var0;
            if ((var0 = u_str_h.length()) <= 0) {
                u_str_h = null;
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String text = "";
                u_str_h = u_str_h.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = u_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        text = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h.charAt(var7 + 1) == 'n' || u_str_h.charAt(var7 + 1) == 'N')) {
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
                        var3 += getGlyphField(var8, u_i_P);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_aw) {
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

                u_str_h = text;
            }
        }
    }

    private static void loadStep(int var0) {
        byte[] bytes = null;
        u_i_L = 0;
        switch (var0) {
            case -1:
                u_aimage_b = new Image[u_i_J];
                u_aimage_c = new Image[u_i_V];
                (u_aaimage_a = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a[1] = new Image[u_astr_d.length];
                u_aaimage_a[2] = new Image[u_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < u_i_av; var2++) {
                    var0 = readU16(bytes);
                    u_i_L += var0;
                }

                readU16(bytes);
                u_astr_f = new String[var0 = readU16(bytes)];
                byte[] bytes2 = new byte[var0];
                System.arraycopy(bytes, u_i_L, bytes2, 0, var0);
                u_i_L += var0;
                readU16(bytes);
                int var4;
                u_as_a = new short[var4 = bytes[u_i_L++] & 0xFF | (bytes[u_i_L++] & 255) << 8];

                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a[var5] = (short)((bytes[u_i_L++] & 255) + ((bytes[u_i_L++] & 255) << 8));
                }

                u_as_a[var4 - 1] = (short)var0;

                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a[var6] & '\uffff') - var0) != 0) {
                        try {
                            StringBuffer buffer = new StringBuffer(var7 / 2 + 2);

                            for (int i = var0; i < var0 + var7; u_astr_f[var6] = buffer.toString().toUpperCase()) {
                                if ((bytes2[i] & 128) == 0) {
                                    buffer.append((char)(bytes2[i++] & 0xFF));
                                } else if ((bytes2[i] & 224) == 192) {
                                    if (i + 1 >= var0 + var7 || (bytes2[i + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 31) << 6 | bytes2[i++] & 63));
                                } else {
                                    if ((bytes2[i] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (i + 2 >= var0 + var7 || (bytes2[i + 1] & 192) != 128 || (bytes2[i + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 15) << 12 | (bytes2[i++] & 63) << 6 | bytes2[i++] & 63));
                                }
                            }
                        } catch (Exception e) {
                        }
                    }
                }

                if (u_z_f) {
                    u_command_a = new Command(getText(u_i_w), 4, 1);
                    u_command_b = new Command(getText(u_i_x), 2, 1);
                    boolean var11 = true;
                    var11 = true;
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                    }

                    u_canvas_a.addCommand(u_command_a);
                    u_canvas_a.addCommand(u_command_b);
                    return;
                }
                break;
            case 2:
                u_aimage_a = new Image[3];
                byte[] bytes3 = new byte[(bytes = readDataEntry(var0)).length];
                System.arraycopy(bytes, 0, bytes3, 0, bytes.length);
                var0 = readU16(bytes);
                u_i_L = 0;
                u_aimage_a[0] = readImage(bytes);
                u_aimage_a[1] = recolorPngPalette(bytes3, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(bytes3, 2, var0, 1, 16711680);
                int var13 = readU16(bytes);
                u_ab_a = new byte[(readU16(bytes) + 1) * (4 + u_i_aI)];
                int var14 = var13 / (6 + u_i_aI);

                for (int var15 = 0; var15 < var14; var15++) {
                    var0 = readU16(bytes) * (4 + u_i_aI);
                    System.arraycopy(bytes, u_i_L, u_ab_a, var0, 4 + u_i_aI);
                    u_i_L = u_i_L + 4 + u_i_aI;
                }

                u_i_h = (u_i_M = u_ab_a[32 * (4 + u_i_aI) + u_i_Q]) == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var16 = 0; var16 < u_i_J; var16++) {
                    u_aimage_b[var16] = readImage(bytes);
                }

                return;
            case 4:
                for (int var17 = 0; var17 < u_i_U; var17++) {
                    u_aimage_c[var17] = readImage(readDataEntry(var0));
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                int length = bytes4.length;
                byte var20 = 0;
                u_aimage_c[u_i_l] = Image.createImage(bytes4, var20, length);

                for (int var21 = 0; var21 < u_i_av; var21++) {
                    readImage(bytes);
                }

                u_image_a = readImage(bytes);
                return;
            case 6:
            case 7:
                int var22 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var23 = var0 == 6 ? 0 : 1;
                bytes = readDataEntry(var0);

                int var24;
                for (var24 = 0; var24 < var22; var24++) {
                    u_aaimage_a[var23][var24] = readImage(bytes);
                }

                u_aaimage_a[var23][var24] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m : u_i_n] = u_aimage_b[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                u_aimage_c[u_i_o] = readImage(bytes);
                if ((u_astr_b[u_i_av].equals("JP") || u_astr_b[u_i_av].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a[0]) {
                    bytes = readDataEntry(var0);
                    u_aimage_c[u_i_p] = readImage(bytes);
                    return;
                }

                if (var0 == u_i_i) {
                    releaseDataTable();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < u_aaimage_a.length; var1++) {
            if (u_aaimage_a[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a[var1].length; var2++) {
                    u_aaimage_a[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
        }

        u_image_a = null;
        u_image_b = null;
        if (var0) {
            releaseDataTable();
            u_ab_a = null;
            u_aimage_a = null;

            for (int var4 = 0; var4 < u_i_J; var4++) {
                u_aimage_b[var4] = null;
            }

            u_aimage_b = null;
            u_as_a = null;
            u_astr_f = null;
            u_ai_c = null;
            u_str_i = null;
            u_aimage_c = null;
            u_aaimage_a = null;
            u_image_c = null;
            u_image_d = null;
            u_image_e = null;
            u_image_f = null;
            u_image_g = null;
            u_image_h = null;
            u_image_i = null;
            u_image_j = null;
            u_image_k = null;

            for (int var5 = 0; var5 < u_aimage_d.length; var5++) {
                u_aimage_d[var5] = null;
            }
        }

        System.gc();
    }

    public static void setSuspended(boolean var0) {
        if (!var0) {
            if (u_i_X == 5) {
                u_i_X = u_i_aa;
                u_i_ab = -1;
            }
        } else {
            if (u_i_X == 0 || u_i_X == 2) {
                u_i_aa = u_i_X;
                u_i_X = 5;
            }

            km_d_546();
        }
    }

    public static boolean km_a_97(int var0) {
        if (!u_z_h) {
            return true;
        }

        if (u_z_l) {
            u_z_l = false;
        } else {
            u_i_Y = var0;
        }

        switch (u_i_X) {
            case 0:
                if (u_i_ab >= u_i_ac) {
                    um_f_325();
                    u_i_X = 1;
                    onPageSelected();
                } else {
                    loadStep(u_i_ab);
                }

                u_i_ab++;
                break;
            case 1:
                switch (u_i_Y) {
                    case 21:
                        if (u_z_k && u_i_ah > 0 && --u_i_ah - u_i_ag < 0) {
                            u_i_ag--;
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
                        if (u_i_an <= 1) {
                            return false;
                        }

                        if (u_i_Z == 0) {
                            u_i_Z = u_i_V - 1;
                        } else {
                            u_i_Z--;
                        }

                        while (!u_az_b[u_i_Z]) {
                            if (u_i_Z == 0) {
                                u_i_Z = u_i_V - 1;
                            } else {
                                u_i_Z--;
                            }
                        }

                        u_z_d = true;
                    case 24:
                        if (u_i_an > 1) {
                            if (!u_z_d) {
                                if (u_i_Z == u_i_V - 1) {
                                    u_i_Z = 0;
                                } else {
                                    u_i_Z++;
                                }

                                while (!u_az_b[u_i_Z]) {
                                    if (u_i_Z == u_i_V - 1) {
                                        u_i_Z = 0;
                                    } else {
                                        u_i_Z++;
                                    }
                                }

                                u_z_e = true;
                            }

                            u_i_ag = 0;
                            u_i_ah = 0;
                            onPageSelected();
                        }

                        return false;
                    case 25:
                    case 27:
                        u_i_X = 6;
                        return false;
                    case 26:
                        u_i_X = 4;
                        return false;
                    case 32:
                        if (u_z_k && u_i_ah < u_i_ae - 1 && ++u_i_ah - u_i_ag >= u_i_af) {
                            u_i_ag++;
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                var0 = u_i_Z;
                loadStep(
                    u_i_ab = u_ai_e[var0] == 4
                        ? u_ai_e[var0]
                        : (var0 == u_i_l ? 5 : (var0 == u_i_m ? 6 : (var0 == u_i_n ? 7 : (var0 == u_i_o ? 8 : (var0 == u_i_p ? u_ai_a[0] : -1)))))
                );
                um_f_325();
                u_i_X = 1;
                break;
            case 3:
                switch (u_i_Y) {
                    case 25:
                        u_str_g = null;
                        return false;
                    case 26:
                        u_i_X = 1;
                        u_str_f = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (u_z_f) {
                    u_canvas_a.setCommandListener(u_commandListener_a);
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                        u_command_b = null;
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                        u_command_a = null;
                    }
                }

                u_z_g = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = u_astr_g[u_i_Z];
                if (u_z_k) {
                    text = u_aastr_a[u_i_ad][u_i_ah];
                }

                if (text != null && text.length() > 0) {
                    if (u_z_b) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + u_astr_b[u_i_av];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + u_astr_b[u_i_av] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    u_str_g = text;
                }
        }

        return false;
    }

    public static void km_a_105(int var0, int var1) {
        if ((var0 = km_b_417(var0, var1)) != 0) {
            u_i_Y = var0;
            u_z_l = true;
        }

        u_i_aA = 0;
        u_z_m = false;
    }

    public static void km_b_419(int var0, int var1) {
        if ((var0 = km_b_417(var0, var1)) != 0) {
            u_i_aA = var0;
        }
    }

    public static void km_c_522(int var0, int var1) {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_m = false;
        km_b_419(var0, var1);
    }

    private static int km_b_417(int var0, int var1) {
        if (var0 < 1 || var1 < 1) {
            return 0;
        }

        if (u_i_X != 0 && u_z_g) {
            if (u_z_k) {
                int var2 = u_i_ax * 5 / 100;
                var2 = var2 + 1 + u_aimage_b[5].getWidth();
                int var3 = u_i_aw / 100;
                int var4 = var2 + u_aaimage_a[u_i_ad][0].getWidth() + var3;
                var3 *= 3;
                boolean var5 = var0 > u_i_aj + var3 && var0 < u_i_aj + u_i_al - var3;

                for (int var6 = u_i_ag; var6 < u_i_ag + u_i_af; var6++) {
                    if (var5 && var1 > u_i_aF + u_i_am * (var6 - u_i_ag) && var1 < u_i_aF + u_i_am * (var6 - u_i_ag) + u_i_am) {
                        if (u_i_ah == var6) {
                            return 25;
                        }

                        u_i_ah = var6;
                        return 0;
                    }
                }

                if (var5) {
                    var5 = var0 > u_aimage_b[12].getWidth() * 3 / 2 + 2 && var0 < u_i_aw - (u_aimage_b[12].getWidth() * 3 / 2 - 2);
                }

                if (u_i_af < u_i_ae && var5) {
                    if (u_i_ah > 0 && var1 > u_i_aG - (var4 - 2) / 2 && var1 < u_i_aG + (var4 - 2)) {
                        return 21;
                    }

                    if (u_i_ah < u_i_ae - 1 && var1 > u_i_aH - (var4 - 2) / 2 && var1 < u_i_aH + (var4 - 2)) {
                        return 32;
                    }
                }
            } else if (var0 > u_i_at && var0 < u_i_at + u_i_ar && var1 > u_i_au && var1 < u_i_au + u_i_as) {
                return 27;
            }

            int var7 = u_i_aw - u_aimage_b[7].getWidth();
            int var8 = (u_i_ax >> 1) - u_aimage_b[7].getHeight();
            int var9 = u_aimage_b[7].getHeight() << 1;
            int var10 = u_aimage_b[7].getWidth() << 1;
            if (var1 > var8 && var1 < var8 + var9) {
                if (var0 > 0 && var0 < var10 + 0) {
                    return 23;
                }

                if (var0 > var7 - var10 / 2 && var0 < var7 + var10) {
                    return 24;
                }
            }

            if (u_z_f) {
                return 0;
            }

            if (var1 >= u_i_ax - (u_aimage_b[13].getHeight() << 1) && var1 <= u_i_ax) {
                if (var0 > u_i_c && var0 < (u_aimage_b[13].getWidth() << 1) + u_i_c) {
                    u_z_m = true;
                    return 25;
                }

                if (var0 > u_i_aw - u_i_d - (u_aimage_b[13].getWidth() << 1) && var0 < u_i_aw - u_i_d) {
                    return 26;
                }
            }

            return 0;
        } else {
            return 0;
        }
    }

    private static void km_d_546() {
        u_i_Y = 0;
        u_i_aA = 0;
        u_z_l = true;
        u_z_m = false;
    }

    private static void onPageSelected() {
        u_i_ap = u_i_Z;
        u_i_ah = 0;
        u_i_ae = 0;
        u_i_ag = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z] != null && u_astr_g[u_i_Z].length() > 0 && u_astr_g[u_i_Z].compareTo("DEL") != 0;
        if (u_i_Z == u_i_m) {
            u_i_ad = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_n) {
            u_i_ad = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z == u_i_o || u_i_Z == u_i_p) {
            u_z_j = true;
        }

        u_i_aq = u_i_y;
        if (u_ai_e[u_i_Z] == 4) {
            u_i_aq = u_i_z;
        }

        if (u_z_k) {
            u_i_ae = u_ai_d[u_i_ad];
        }
    }

    public static void um_a_164(Graphics g) {
        if (u_z_h) {
            Graphics g2 = g;
            setClipClamped(g, 0, 0, u_i_aw, u_i_ax);
            setClipClamped(g2, 0, 0, u_i_aw, u_i_ax);
            switch (u_i_X) {
                case 0:
                    g.setColor(0);
                    g.fillRect(0, 0, u_i_aw, u_i_ax);
                    int var2 = u_i_aw * 3 / 4;
                    int var3 = u_i_ac;
                    int var4 = u_i_ab;
                    int var5 = var2;
                    int var6 = u_i_az;
                    Graphics g3 = g;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw - var5) / 2;
                    g3.setColor(16777215);
                    g3.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    g3.setColor(16711680);
                    g3.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        g.setColor(16777215);
                        g.setFont(u_font_a);
                        g.drawString(u_str_i, u_i_ay, u_i_az - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_269(g2);
                    if (System.currentTimeMillis() % 1000L <= 500L && (u_i_aA != 27 || u_z_m)) {
                        break;
                    }

                    Graphics g4 = g;
                    if (u_z_j) {
                        g4.setColor(u_i_b);
                        if (u_az_a[0]) {
                            g4.setColor(16744192);
                        }

                        if (!u_z_m && u_i_aA == 27) {
                            g4.setColor(14588928);
                            g4.drawRect(u_i_at - 2, u_i_au - 2, u_i_ar + 3, u_i_as + 4);
                            g4.drawRect(u_i_at - 1, u_i_au - 1, u_i_ar + 1, u_i_as + 2);
                            g4.setColor(5767410);
                        }

                        u_i_R = 0;
                        g4.fillRect(u_i_at, u_i_au, u_i_ar, u_i_as + 1);
                        drawTextById(u_i_aq, g4, u_i_ay, u_i_au + (u_i_as >> 1), 3);
                    }

                    return;
                case 2:
                    int height = u_font_a.getHeight();
                    g.setColor(255);
                    g.fillRect(0, u_i_az - height - 5, u_i_aw, height << 1);
                    int var12 = u_i_R;
                    u_i_R = 0;
                    drawTextById(u_i_I, g, u_i_ay, u_i_az - height, 65);
                    u_i_R = var12;
                    return;
                case 3:
                    um_b_269(g2);
                    int var13 = u_i_ax * 40 / 100;
                    int var14 = u_i_aw;
                    int var15 = u_i_ax - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics g5 = g;
                    int[] ints = new int[var18 * var17];

                    for (int var23 = 0; var23 < ints.length; var23++) {
                        ints[var23] = var16;
                    }

                    g5.drawRGB(ints, 0, var18, 0, var19, var18, var17, true);
                    g.setColor(39423);
                    g.drawRect(0, var13, var14 - 1, u_i_ax - (var13 << 1) - 1);
                    g.drawRect(1, var13 + 1, var14 - 3, u_i_ax - (var13 << 1) - 3);
                    drawTextById(u_i_C, g, u_i_ay, u_i_az, 3);
                    km_e_583(g);
                case 4:
                default:
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void um_b_269(Graphics g) {
        u_z_a = true;
        drawTextById(u_i_aq, null, 0, 0, 3);
        int glyphField = getGlyphField(32, u_i_P) / 2;
        int glyphField2 = getGlyphField(32, u_i_Q) / 3;
        u_i_ar = u_i_T + glyphField;
        u_i_as = u_i_S + glyphField2;
        if ((u_i_S + u_i_as) % 2 != 0) {
            u_i_as++;
        }

        u_i_at = u_i_ay - u_i_ar / 2;
        if (u_ai_e[u_i_Z] == 4 || u_i_Z == u_i_p) {
            u_i_au = u_i_f - u_i_as / 2;
        } else if (u_i_Z == u_i_l || u_i_Z == u_i_o) {
            u_i_au = u_i_g - u_i_as / 2;
        }

        if (u_az_a[0] && u_i_Z == u_i_p) {
            u_i_au = u_i_ax * 80 / 100;
        }

        g.setColor(16777215);
        if (u_az_a[0]) {
            g.setColor(0);
        }

        g.fillRect(0, 0, u_i_aw, u_i_ax);
        if (u_z_k) {
            Graphics g2 = g;
            glyphField2 = u_i_e;
            if (u_i_ax > 128) {
                drawImage(g2, u_aimage_c[u_i_Z], u_i_ay, u_i_e, 17);
                glyphField2 += u_aimage_c[u_i_Z].getHeight();
            }

            int var4 = glyphField2;
            u_i_R = 2;
            drawTextById(u_i_ap, g2, u_i_ay, var4, 17);
            int var5 = Math.max(2 * u_i_M, u_aaimage_a[u_i_ad][u_aai_a[u_i_ad][0]].getHeight());
            u_z_a = true;
            drawTextById(u_i_ap, null, 0, 0, 0);
            int var6 = var4 + u_i_S;
            var4 = glyphField2 = u_i_ax * 7 / 100;
            int var7 = u_i_ax / 2 - var6 << 1;
            int var8 = u_i_ax - u_aimage_b[12].getHeight() - 2 - var6;
            u_i_af = u_i_ae;
            if (var7 / var5 >= u_i_ae) {
                var6 = var6 + var7 / 2 - u_i_af * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ae) {
                    u_i_af = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_af * var5 / 2;
            }

            var8 = var6;
            if (u_i_af < u_i_ae) {
                var7 = 16777215;
                if (u_i_ag > 0) {
                    if (u_i_aA == 21) {
                        var7 = 46319;
                    }

                    um_a_169(g2, u_i_ay, var8 - var4, glyphField2, var7, true, false);
                    u_i_aG = var8 - var4;
                }

                if (u_i_ag + u_i_af < u_i_ae) {
                    if (u_i_aA == 32) {
                        var7 = 46319;
                    }

                    um_a_169(g2, u_i_ay, var8 + u_i_af * var5 + var4, glyphField2, var7, true, true);
                    u_i_aH = var8 + u_i_af * var5;
                }
            }

            var8 = var6 + var5 / 2 + 1;
            u_i_al = u_i_aw - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw > u_i_ax) {
                u_i_al = u_i_al - u_aimage_b[5].getWidth() / 2;
            }

            u_i_aj = (u_i_aw >> 1) - (u_i_al >> 1);
            var7 = u_i_aw / 100;
            var4 = (glyphField2 = u_i_aj + var7) + u_aaimage_a[u_i_ad][0].getWidth() + var7;

            for (int var9 = u_i_ag; var9 < u_i_ag + u_i_af; var9++) {
                int var10 = u_aai_a[u_i_ad][var9];
                drawImage(g2, u_aaimage_a[u_i_ad][var10], glyphField2, var8, 6);
                if (u_i_ad == 2 || var10 == u_aai_b[u_i_ad].length - 1) {
                    u_i_R = 2;
                }

                drawBitmapText(getText(u_aai_b[u_i_ad][var10]), g2, var4, var8, 6);
                var8 += var5;
            }

            u_i_ai = u_i_ah - u_i_ag;
            u_i_ak = var6 + var5 * u_i_ai;
            u_i_am = var5;
            u_i_aF = var6;
            g2.setColor(16545540);
            g2.drawRect(u_i_aj, u_i_ak, u_i_al, u_i_am);
        } else if (u_i_Z == u_i_p) {
            int var11 = u_i_aw / 2;
            glyphField = (u_i_ax << 3) / 100;
            drawImage(g, u_aimage_c[u_i_p], var11, glyphField, 17);
            u_z_a = true;
            drawTextById(u_i_q, null, 0, 0, 0);
            u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            drawString(getText(u_i_r), g, u_i_aw - (u_aimage_b[4].getWidth() + 8 << 1), u_i_aw / 2, u_i_ax * 60 / 100, 3);
        } else if (u_i_Z == u_i_l) {
            boolean var12 = u_i_ax >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            glyphField2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e + glyphField2 * 3 / 5;
            if (u_aimage_c[u_i_l].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(u_i_ay + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c[u_i_l].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(u_i_ay + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c[u_i_l].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(u_i_ay + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c[u_i_l].getHeight();
            drawImage(g, u_aimage_c[u_i_l], u_i_ay, var14, 33);
            drawImage(g, u_image_a, u_i_ay + (u_aimage_c[u_i_l].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(g, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (var13) {
                u_i_R = 2;
                int var15 = u_i_au - var14;
                byte var16 = 3;
                if (u_i_M << 1 > var15) {
                    var14 += u_i_M / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h, g, u_i_aw, u_i_ay, var14, var16);
            }
        } else if (u_i_Z == u_i_o) {
            boolean var17 = u_i_ax >= 128;
            glyphField = u_aimage_c[u_i_Z].getWidth() * 70 / 100;
            glyphField2 = u_aimage_c[u_i_Z].getHeight() >> 1;
            int var18 = (u_i_aw >> 1) - (glyphField >> 1);
            int var19 = (u_i_ax >> 1) - (glyphField2 >> 1);
            int var20 = glyphField;
            int var21 = glyphField2;
            boolean var22 = false;
            int var23 = 15812117;
            glyphField2 = 16437549;
            int var24 = var21;
            int var25 = var20;
            int var26 = var19;
            glyphField2 = var18;
            Graphics g3 = g;
            if (var26 + var24 > u_i_ax) {
                var24 = u_i_ax - var26;
            }

            if (glyphField2 + var25 > u_i_aw) {
                var25 = u_i_aw - glyphField2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                g3.setColor(var29, var30, var31);
                g3.drawLine(glyphField2, var28, glyphField2 + var25, var28);
            }

            int var32 = u_i_ax / 2;
            drawImage(g, u_aimage_c[u_i_Z], u_i_ay, var32, 3);
            if (var17) {
                drawImage(g, u_aimage_b[10], u_i_ay, u_i_e, 17);
            }

            if (u_image_b == null) {
                u_z_a = true;
                drawString(getText(u_i_ap), null, 0, 0, 0, 0);
                var32 -= u_i_S / 2;
                glyphField = u_i_R;
                u_i_R = 0;
                drawString(getText(u_i_ap), g, u_aimage_c[u_i_Z].getWidth() / 2, u_i_ay, var32, 17);
                u_i_R = glyphField;
            } else {
                drawImage(g, u_image_b, u_i_ay, u_i_ax / 2, 3);
            }
        } else {
            u_z_a = true;
            drawString(getText(u_i_ap), g, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z].getHeight();
            glyphField = 0;
            glyphField2 = 0;
            boolean var34 = false;
            if (u_i_T > u_i_aw - (u_aimage_b[12].getWidth() << 1)) {
                glyphField = u_aimage_b[12].getHeight();
            } else if (u_i_T > u_i_aw - (u_aimage_b[9].getWidth() << 1)) {
                glyphField = u_aimage_b[9].getHeight();
            }

            int var35 = var33 + u_i_S + glyphField;
            int var36 = Math.max(0, u_i_ax - var35);
            int var37 = u_i_aw <= 176 ? 2 : 0;
            if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > (u_i_M + var37) / 2) {
                var35 = var33 + (u_i_M << 1) + glyphField;
                var36 = Math.max(0, u_i_ax - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (glyphField > 0) {
                glyphField = u_i_ax - u_aimage_b[12].getHeight();
                var35 = var33 + u_i_S;
                var36 = Math.max(0, u_i_ax - var35);
                if (u_i_S > (u_i_M << 1) + var37 && var36 / 3 > u_i_S - (u_i_M + var37 << 1)) {
                    var35 = var33 + (u_i_M << 1);
                    var36 = Math.max(0, u_i_ax - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S + u_aimage_c[u_i_Z].getHeight() < glyphField) {
                    var38 = var33;
                }
            }

            glyphField = var38;
            var33 = var38;
            drawImage(g, u_aimage_c[u_i_Z], u_i_ay, var33, 17);
            glyphField += var38 + u_aimage_c[u_i_Z].getHeight();
            if (u_az_a[0]) {
                u_i_R = 0;
            }

            if (var34) {
                glyphField2 = -(u_i_M / 2);
            }

            drawString(getText(u_i_ap), g, 0, u_i_ay, glyphField + glyphField2, 17);
        }

        km_e_583(g);
        if (u_i_an > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            if (u_z_d || u_i_aA == 23) {
                var40 = 4;
                u_i_W++;
            }

            if (u_z_e || u_i_aA == 24) {
                var41 = 6;
                u_i_W++;
            }

            int var42 = var39 + 1 + u_aimage_b[var40].getWidth();
            u_aimage_b[var40].getWidth();
            drawImage(g, u_aimage_b[var40], var42, u_i_az, 10);
            drawImage(g, u_aimage_b[var41], u_i_aw - var42, u_i_az, 6);
            if (u_i_W > 4) {
                u_z_d = false;
                u_z_e = false;
                u_i_W = 0;
            }
        }
    }

    private static void um_a_169(Graphics g, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
        if (var3 % 2 == 0) {
            var3--;
        }

        g.setColor(46319);
        fillTriangle(g, var1, var2, var1 - (var3 >> 1), var2 + var5 * (var3 >> 1), var1 + (var3 >> 1), var2 + var5 * (var3 >> 1));
        g.setColor(var4);
        fillTriangle(
            g, var1, var2 + var5, var1 - (var3 >> 1) + 2, var2 + var5 * (var3 >> 1) - var5, var1 + (var3 >> 1) - 2, var2 + var5 * (var3 >> 1) - var5
        );
    }

    private static void km_e_583(Graphics g) {
        int var1 = u_i_ax - 2;
        int var2 = u_i_c;
        int var3 = u_i_aw - u_i_d;
        if (!u_z_f) {
            Image image = u_aimage_b[12];
            Image image2 = u_aimage_b[12];
            if (u_i_aA == 26) {
                image2 = u_aimage_b[13];
            } else if (u_i_aA == 25 && u_z_m) {
                image = u_aimage_b[13];
            }

            u_b_b = (byte)(u_b_b | 1);
            u_b_a = (byte)(u_b_a | 1);
            u_b_b = (byte)(u_b_b | 2);
            u_b_a = (byte)(u_b_a | 2);
            if ((u_b_b & 1) != 0) {
                drawImage(g, image, var2, var1, 36);
            }

            if ((u_b_b & 2) != 0) {
                drawImage(g, image2, var3, var1, 40);
            }

            var2 += u_aimage_b[12].getWidth() / 2 - u_aimage_b[9].getWidth() / 2;
            var3 += -u_aimage_b[12].getWidth() / 2 + u_aimage_b[8].getWidth() / 2;
            var1 += -u_aimage_b[12].getHeight() / 2 + u_aimage_b[9].getHeight() / 2;
            if (((u_b_a = (byte)((u_b_a = (byte)(u_b_a | 1)) | 2)) & 1) != 0) {
                drawImage(g, u_aimage_b[9], var2, var1, 36);
            }

            if ((u_b_a & 2) != 0) {
                drawImage(g, u_aimage_b[8], var3, var1, 40);
            }
        }
    }

    private static Image recolorPngPalette(byte[] bytes, int var1, int var2, int var3, int var4) {
        var1 = 0;

        for (int var5 = 2; var1 == 0 && var5 < var2 + 2; var5++) {
            if ((bytes[var5] & 255) == 80 && (bytes[var5 + 1] & 255) == 76 && (bytes[var5 + 2] & 255) == 84 && (bytes[var5 + 3] & 255) == 69) {
                var1 = var5;
            }
        }

        var3 = (bytes[var1 - 4] << 24 & 0xFF000000) + (bytes[var1 - 3] << 16 & 0xFF0000) + (bytes[var1 - 2] << 8 & 0xFF00) + (bytes[var1 - 1] & 255);
        bytes[var1 + 4 + 3] = (byte)(var4 >> 16 & 0xFF);
        bytes[var1 + 4 + 3 + 1] = (byte)(var4 >> 8 & 0xFF);
        bytes[var1 + 4 + 3 + 2] = (byte)var4;
        byte[] bytes2 = new byte[var3 + 4];
        System.arraycopy(bytes, var1, bytes2, 0, var3 + 4);
        long[] longs = new long[256];

        for (int var8 = 0; var8 < 256; var8++) {
            long var9 = var8;

            for (int var10 = 0; var10 < 8; var10++) {
                if ((var9 & 1L) == 1L) {
                    var9 = 3988292384L ^ var9 >> 1;
                } else {
                    var9 >>= 1;
                }
            }

            longs[var8] = var9;
        }

        long var11 = 4294967295L;

        for (int var12 = 0; var12 < bytes2.length; var12++) {
            var11 = longs[(int)(var11 ^ bytes2[var12]) & 0xFF] ^ var11 >> 8;
        }

        var11 ^= 4294967295L;
        bytes[var1 + 4 + var3] = (byte)((var11 & -16777216L) >> 24);
        bytes[var1 + 4 + var3 + 1] = (byte)((var11 & 16711680L) >> 16);
        bytes[var1 + 4 + var3 + 2] = (byte)((var11 & 65280L) >> 8);
        bytes[var1 + 4 + var3 + 3] = (byte)(var11 & 255L);
        System.gc();
        var2 = var2;
        byte var13 = 2;
        return Image.createImage(bytes, var13, var2);
    }

    private static void fillTriangle(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        g.fillTriangle(var1, var2, var3, var4, var5, var6);
    }

    private static void drawImage(Graphics g, Image image, int var2, int var3, int var4) {
        g.drawImage(image, var2, var3, var4);
    }

    private static void setClipClamped(Graphics g, int var1, int var2, int var3, int var4) {
        var1 = Math.max(var1, 0);
        var2 = Math.max(var2, 0);
        var3 = Math.min(var3, u_i_aw);
        var4 = Math.min(var4, u_i_ax);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
        while (u_z_g) {
            try {
                if (u_str_g != null) {
                    if ((u_str_d = u_str_g) != null && u_str_d.length() > 0) {
                        String text = u_str_d;
                        u_str_d = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(text);

                        try {
                            String text2 = text;
                            u_mIDlet_a.platformRequest(text2);
                            Thread.sleep(200L);
                        } catch (Exception e) {
                        }

                        u_i_X = 1;
                        u_mIDlet_a.notifyDestroyed();
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception e2) {
            }
        }
    }

    public final void commandAction(Command command, Displayable var1) {
        if (u_z_f) {
            if (command == u_command_a) {
                km_a_97(25);
                return;
            }

            if (command == u_command_b) {
                km_a_97(26);
            }
        }
    }

    private static InputStream openResource(String text) {
        return "a".getClass().getResourceAsStream(text);
    }

    private static void um_f_325() {
        int var0 = u_i_aw;

        try {
            int var1 = u_i_aw - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw > u_i_ax) {
                var1 -= u_aimage_b[5].getWidth() / 2;
            }

            int var2 = (u_i_aw >> 1) - (var1 >> 1);
            int var3 = u_i_aw / 100;
            int var4;
            var3 = (var4 = var2 + var3) + u_aaimage_a[u_i_ad][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception e) {
        }

        try {
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
                    && (var6 == u_i_s || var6 == u_i_u || var6 == u_i_y || var6 < u_i_q || var6 >= u_i_D && var6 < u_i_F + u_astr_d.length)) {
                    int var7;
                    int var8;
                    label160: {
                        var7 = u_i_aw;
                        var8 = 3;
                        int var9;
                        if ((u_astr_c.length <= 1 || var6 < u_i_D || var6 >= u_i_D + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var6 < u_i_F || var6 >= u_i_F + u_astr_d.length)) {
                            if (var6 != u_i_s && var6 != u_i_u && var6 != u_i_y) {
                                if (var6 != u_i_q - 1) {
                                    break label160;
                                }

                                var9 = u_aimage_c[u_i_o] != null ? u_aimage_c[u_i_o].getWidth() >> 1 : u_i_aw;
                            } else {
                                var8 = 2;
                                var9 = u_i_aw - (u_aimage_b[12].getWidth() << 1) - 8;
                            }
                        } else {
                            var9 = var0;
                        }

                        var7 = var9;
                    }

                    String[] strings = u_astr_f;
                    String text = u_astr_f[var6];
                    boolean var12 = true;
                    byte var13 = (byte)var8;
                    var8 = var7;
                    String text2 = text;
                    String text3 = "";
                    int var16 = 0;
                    int var17 = 0;
                    String text4 = text2;
                    String text5 = "";
                    char[] chars = text4.toCharArray();

                    for (int i = 0; i < text4.length(); i++) {
                        if (chars[i] == '，' || chars[i] == '！' || chars[i] == '？' || chars[i] == '；' || chars[i] == '：') {
                            text5 = text5 + chars[i];
                            text5 = text5 + '|';
                        } else if (chars[i] == '\b') {
                            text5 = text5 + '|';
                        } else if (chars[i] == '\n') {
                            text5 = text5 + ' ';
                        } else {
                            text5 = text5 + chars[i];
                        }
                    }

                    if (u_astr_b[u_i_av].equals("ZH-TW") && text5.indexOf(124) == -1 && text5.indexOf(32) == -1 && text5.length() > 5) {
                        text5 = text5.substring(0, text5.length() >> 1) + "|" + text5.substring(text5.length() >> 1, text5.length());
                    }

                    String text6 = text5;
                    short[] shorts = computeLineBreaks(text5, var8, true);

                    for (int var24 = 0; var24 < shorts[0]; var24++) {
                        if (var16 != 0) {
                            var17++;
                            text3 = text3.trim();
                            if (var17 >= var13) {
                                break;
                            }

                            text3 = text3 + "\n";
                        }

                        text3 = text3 + text6.substring(var16, shorts[(var24 << 1) + 1]);
                        var16 = shorts[(var24 << 1) + 1];
                        if (text6.length() != var16 && text6.charAt(shorts[(var24 << 1) + 1]) == '\n') {
                            var16++;
                        }
                    }

                    strings[var6] = text3;
                    u_astr_f[var6] = removeBreakMarks(u_astr_f[var6]);
                }
            }
        } catch (Exception e2) {
        }
    }

    private static short[] computeLineBreaks(String text, int var1, boolean var2) {
        int var3 = text.length();
        short var4 = 0;
        int var5 = 1;
        int var6 = 0;
        boolean var7 = false;
        short var8 = 0;

        for (int var9 = 0; var9 < var3; var9++) {
            char var10;
            if ((var10 = text.charAt(var9)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var10, u_i_P));
                int var11 = var6;
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), u_i_P) > var1) {
                    var6 = var11;
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
                    var4 = 0;
                }

                if (var4 > var1) {
                    var7 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P))) {
                        i--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && text.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

                    if (var13 == 1 && var9 == var3 - 2) {
                        var6 = var11;
                    } else {
                        var9 = --var6;
                    }

                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var10, u_i_P));
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var4 > var1) {
                    var7 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var9 = --var6;
                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '\n') {
                u_as_b[var5++] = (short)var9;
                u_as_b[var5++] = var4;
                var4 = 0;
                var8 = 0;
            } else {
                int glyphField = getGlyphField(var10, u_i_P) + u_i_h;
                var8 = (short)(var8 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var7) {
                    var7 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q))) {
                        i3--;
                    }

                    u_as_b[var5++] = (short)(var6 + 1);
                    u_as_b[var5++] = (short)(var4 - var8);
                    var4 = 0;
                    var9 = var6;
                }
            }
        }

        if (var4 != 0) {
            u_as_b[var5++] = (short)var3;
            u_as_b[var5++] = var4;
        }

        u_as_b[0] = (short)(var5 / 2);
        return u_as_b;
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
