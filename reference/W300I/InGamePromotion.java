import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.io.ConnectionNotFoundException;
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
    public static String u_str_a_e = "2.1";
    public static String u_str_b = "IGP-Signature=" + u_str_a_e;
    private static String u_str_d = "";
    private static int u_i_c_e = 0;
    public static String u_str_c;
    private static Font u_font_a;
    private static int u_i_d_e = 13568256;
    private static int u_i_e_e = 2;
    private static int u_i_f_e = 2;
    private static int u_i_g_e;
    private static int u_i_h_e;
    private static int u_i_i_e;
    private static int u_i_j_e = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a_e = new int[1];
    private static int u_i_k_e;
    public static int u_i_a_e = -1;
    public static int u_i_b_e = 8;
    private static int u_i_l_e;
    private static int u_i_m_e;
    private static int u_i_n_e;
    private static int u_i_o_e;
    private static int u_i_p_e;
    private static int u_i_q_e;
    private static int u_i_r_e;
    private static int u_i_s_e;
    private static int u_i_t_e;
    private static int u_i_u_e;
    private static int u_i_v_e;
    private static int u_i_w_e;
    private static int u_i_x_e;
    private static int u_i_y_e;
    private static int u_i_z_e;
    private static int u_i_A_e;
    private static int u_i_B_e;
    private static int u_i_C_e;
    private static int u_i_D_e;
    private static int u_i_E_e;
    private static int u_i_F_e;
    private static int u_i_G_e;
    private static int u_i_H_e;
    private static int u_i_I_e;
    private static int u_i_J_e = 14;
    private static int u_i_K_e;
    private static int[] u_ai_b_e;
    private static byte[][] u_aab_a_e;
    private static int u_i_L_e;
    private static byte[] u_ab_a_e;
    private static int u_i_M_e;
    private static int u_i_N_e = 0;
    private static int u_i_O_e = 1;
    private static int u_i_P_e = 2;
    private static int u_i_Q_e = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R_e;
    private static int[] u_ai_c_e;
    private static int u_i_S_e;
    private static int u_i_T_e;
    private static boolean u_z_a_e;
    private static final String[] u_astr_b = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b_e;
    private static boolean u_z_c_e;
    public static String[] u_astr_a_e = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U_e;
    private static int u_i_V_e;
    private static String[] u_astr_f;
    private static short[] u_as_a_e;
    private static int u_i_W_e;
    private static boolean u_z_d_e;
    private static boolean u_z_e_e;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f_e = false;
    private static CommandListener u_commandListener_a = null;
    public static InGamePromotion u_oe_a = null;
    private static boolean u_z_g_e = false;
    private static String u_str_g = null;
    private static boolean u_z_h_e = false;
    private static boolean u_z_i_e = false;
    private static int u_i_X_e;
    private static int u_i_Y_e;
    private static int u_i_Z_e;
    private static int u_i_aa_e;
    private static int u_i_ab_e;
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
    private static Image u_image_l;
    private static Image[][] u_aaimage_a_e;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a_e;
    private static int[][] u_aai_b;
    private static int[] u_ai_d_e;
    private static int u_i_ac_e;
    private static int u_i_ad_e;
    private static int u_i_ae_e;
    private static int u_i_af_e;
    private static int u_i_ag_e;
    private static int u_i_ah_e;
    private static int u_i_ai_e;
    private static int u_i_aj_e;
    private static int u_i_ak_e;
    private static int u_i_al_e;
    private static int u_i_am_e = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e_e;
    private static boolean[] u_az_b;
    private static int u_i_an_e = 0;
    private static int u_i_ao_e;
    private static boolean u_z_j;
    private static byte u_b_a_e;
    private static byte u_b_b_e;
    private static boolean u_z_k;
    private static int u_i_ap_e;
    private static int u_i_aq_e;
    private static int u_i_ar_e;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_av;
    private static int u_i_aw;
    private static int u_i_ax;
    private static int u_i_ay;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_az = 0;
    private static boolean u_z_l = false;
    private static boolean u_z_m = false;
    private static int u_i_aA = -1;
    private static int u_i_aB = -1;
    private static Hashtable u_hashtable_a = new Hashtable();
    private static boolean u_z_n = false;
    private static int u_i_aC = 0;
    private static short[] u_as_b_e = new short[50];

    private static boolean openDataTable() {
        um_a_49();

        try {
            InputStream in = null;
            u_i_K_e = (in = openResource("/dataIGP")).read() & 0xFF;
            u_i_K_e = u_i_K_e + ((in.read() & 0xFF) << 8);
            u_ai_b_e = new int[u_i_K_e];

            for (int var1 = 0; var1 < u_i_K_e; var1++) {
                u_ai_b_e[var1] = in.read() & 0xFF;
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((in.read() & 0xFF) << 8);
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((in.read() & 0xFF) << 16);
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void um_a_49() {
        u_ai_b_e = null;
        u_aab_a_e = (byte[][])null;
        u_i_K_e = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_K_e - 1) {
            int var1;
            if ((var1 = u_ai_b_e[var0 + 1] - u_ai_b_e[var0]) == 0) {
                return null;
            }

            if (u_aab_a_e != null) {
                return u_aab_a_e[var0];
            }

            byte[] bytes = null;

            try {
                InputStream in = null;
                (in = openResource("/dataIGP")).skip(2 + 4 * u_i_K_e + u_ai_b_e[var0]);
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
        return (bytes[u_i_L_e++] & 0xFF) + ((bytes[u_i_L_e++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, u_i_L_e, bytes2, 0, var1);
        u_i_L_e += var1;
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
        return "" + u_astr_f[var0];
    }

    private static int getGlyphField(int var0, int var1) {
        if (u_i_aC != 0) {
            if (var1 != u_i_N_e && var1 != u_i_O_e) {
                return u_ab_a_e[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a_e[var0 * 6 + var1] & 255;
            int var3 = u_ab_a_e[var0 * 6 + var1 + 1] & 255;
            int var4 = 0;
            return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return u_ab_a_e[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void um_a_82(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, u_i_av, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        String text2 = text;
        u_ai_c_e[0] = 0;
        u_i_T_e = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        int var9 = text2.length();
        int var10 = 0;
        if (u_i_av <= 176 && u_ai_e_e[u_i_Z_e] == 4) {
            var10 += 2;
        }

        for (int var11 = 0; var11 < var9; var11++) {
            char var12;
            if ((var12 = text2.charAt(var11)) != '\n' || var6 >= 10) {
                if (var12 != '\\' || text2.charAt(++var11) != 'N') {
                    if (var12 != 0 && var12 != 1) {
                        u_ai_c_e[var6] = u_ai_c_e[var6] + getGlyphField(var12, u_i_P_e) + u_i_j_e;
                    }
                    continue;
                }
            }

            u_ai_c_e[var6] = u_ai_c_e[var6] - u_i_j_e;
            if (u_ai_c_e[var6] > u_i_T_e) {
                u_i_T_e = u_ai_c_e[var6];
            }

            u_ai_c_e[++var6] = 0;
        }

        u_ai_c_e[var6] = u_ai_c_e[var6] - u_i_j_e;
        if (u_ai_c_e[var6] > u_i_T_e) {
            u_i_T_e = u_ai_c_e[var6];
        }

        u_i_S_e = (var6 + 1) * u_i_M_e + var6 * (0 + var10);
        if (u_z_a_e) {
            u_z_a_e = false;
        } else {
            var3 += (0 + var10) * var6 / 2;
            var6 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_S_e;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_S_e >> 1;
            }

            int var13 = var2;
            var7 = true;
            var8 = false;
            setClipClamped(g, 0, 0, u_i_av, u_i_aw);

            for (int var14 = 0; var14 < var9; var14++) {
                char var15 = text2.charAt(var14);
                if (var7) {
                    var13 = var2;
                    if ((var4 & 8) != 0) {
                        var13 -= u_ai_c_e[var6];
                    } else if ((var4 & 1) != 0) {
                        var13 -= u_ai_c_e[var6] >> 1;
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
                            var13 -= getGlyphField(var16, u_i_P_e) + u_i_j_e >> 1;
                        }

                        if (var15 == ' ') {
                            var13 += getGlyphField(var15, u_i_P_e) + u_i_j_e >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var13, var3, getGlyphField(var15, u_i_P_e), getGlyphField(var15, u_i_Q_e));
                    drawGlyph(
                        g,
                        u_aimage_a[u_i_R_e],
                        getGlyphField(var15, u_i_N_e),
                        getGlyphField(var15, u_i_O_e),
                        getGlyphField(var15, u_i_P_e),
                        getGlyphField(var15, u_i_Q_e),
                        var13,
                        var3
                    );
                    var13 += getGlyphField(var15, u_i_P_e) + u_i_j_e;
                    continue;
                }

                var3 += u_i_M_e + 0 + var10 - 1;
                var6++;
                var7 = true;
                var8 = true;
            }

            setClipClamped(g, 0, 0, u_i_av, u_i_aw);
            u_i_R_e = 1;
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
            .append(")")
            .toString();
        u_i_av = var2;
        u_i_aw = var3;
        u_i_ax = u_i_av >> 1;
        u_i_ay = u_i_aw >> 1;
        u_i_g_e = u_i_aw * 5 / 100;
        u_i_h_e = u_i_aw / 2;
        u_i_i_e = u_i_aw * 93 / 100;
        if (2 > u_i_av) {
            u_i_e_e = 2;
        }

        if (2 > u_i_av) {
            u_i_f_e = 2;
        }

        if (u_mIDlet_a == null) {
            if (canvas != null) {
                if (var4 != null) {
                    u_z_f_e = true;
                    if (u_oe_a == null) {
                        u_oe_a = new InGamePromotion();
                    }

                    u_commandListener_a = var4;
                }

                u_mIDlet_a = var0;
                u_canvas_a = canvas;
                um_b_195();
                String text = u_str_b;
                new StringBuffer().append(text).append("").toString();
            }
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
            if (u_z_c_e) {
                text4 = resolveTemplateUrl(getAppProperty(text2), text, text3);
            } else {
                text4 = getAppProperty("URL-" + text);
            }

            if (isValueUsable(text4, var2) && (text4.toUpperCase().compareTo("NO") != 0 || text4.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = text4;
                if (u_az_b[var0] && var0 != u_i_l_e) {
                    u_i_an_e++;
                    u_ai_e_e[var0] = 4;
                    if (u_z_b_e) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_an_e < 10 ? "0" : "") + u_i_an_e;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        u_aastr_a[var0] = new String[length];
        u_aai_a_e[var0] = new int[length];
        u_aai_b[var0] = new int[length];
        int var5 = 0;
        if (!u_az_a[0]) {
            String text2 = "";
            if (u_z_c_e) {
                try {
                    text = getAppProperty(text);
                    if (var0 != 2) {
                        text2 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b_e) {
                        text2 = u_str_j + "&ctg=XXXX";
                    } else if (u_str_j.length() > 0) {
                        text2 = u_str_j;
                    }
                } catch (Exception e) {
                }
            }

            for (int var8 = 0; var8 < strings.length; var8++) {
                try {
                    String text3 = "";
                    if (var0 != 2 && var8 == length - 1) {
                        if (!u_z_c_e) {
                            text3 = getAppProperty(u_astr_b[var0]);
                        } else if (u_str_j.length() > 0) {
                            Object obj = null;
                            text3 = resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), strings[var8], u_str_j + (u_z_b_e ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c_e) {
                        if (strings[var8].compareTo("GLDT") == 0) {
                            text3 = resolveTemplateUrl(text, strings[var8], u_str_e);
                        } else if (strings[var8].compareTo("CATALOG") == 0) {
                            text3 = u_str_j;
                        } else {
                            text3 = resolveTemplateUrl(text, strings[var8], text2);
                        }
                    } else {
                        text3 = getAppProperty(u_astr_b[var0] + "-" + strings[var8]);
                    }

                    if (isValueUsable(text3, 7)) {
                        u_aastr_a[var0][var5] = text3;
                        u_aai_a_e[var0][var5++] = var8;
                        int var11 = var2 - (strings.length - 1) + var8;
                        u_aai_b[var0][var8] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                u_az_b[u_i_m_e + var0] = true;
                u_ai_d_e[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, u_i_L_e, var3);
            u_i_L_e += var3;
        }

        return strings;
    }

    private static void um_a_153(String[] strings) {
        int var1 = (strings.length - 1 > 0 ? strings.length - 1 : 0) + 4;
        u_i_q_e = ++var1;
        u_i_r_e = u_i_q_e + 1;
        u_i_s_e = u_i_r_e + 1;
        u_i_t_e = u_i_s_e + 1;
        u_i_u_e = u_i_t_e + 1;
        u_i_v_e = u_i_u_e + 1;
        u_i_w_e = u_i_v_e + 1;
        u_i_x_e = u_i_w_e + 1;
        u_i_y_e = u_i_x_e + 1;
        u_i_z_e = u_i_y_e + 1;
        u_i_A_e = u_i_z_e + 1;
        u_i_B_e = u_i_A_e + 1;
        u_i_C_e = u_i_B_e + 1;
        int var2 = u_i_C_e;
        if (u_astr_c.length > 1) {
            u_i_D_e = var2 + 1;
            u_i_E_e = u_i_D_e + (u_astr_c.length - 1);
        } else {
            u_i_E_e = var2 + 1;
        }

        var2 = u_i_E_e;
        if (u_astr_d.length > 1) {
            u_i_F_e = var2 + 1;
            u_i_G_e = u_i_F_e + (u_astr_d.length - 1);
        } else {
            u_i_G_e = var2 + 1;
        }

        var2 = u_i_G_e;
        u_i_H_e = u_i_G_e + 1;
        var2 = u_i_H_e;
        u_i_I_e = u_i_H_e + 1;
    }

    private static void um_b_195() {
        String[] strings;
        try {
            if (!openDataTable()) {
                u_z_h_e = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            new String(bytes, u_i_L_e, var2);
            u_i_L_e += var2;
            u_astr_a_e = readStringArray(bytes);
            strings = readStringArray(bytes);
            u_astr_c = readStringArray(bytes);
            u_astr_d = readStringArray(bytes);
            u_astr_e = readStringArray(bytes);

            for (int var3 = 0; var3 < u_az_a.length; var3++) {
                u_az_a[var3] = readU16(bytes) == 1;
            }

            try {
                int var4 = readU16(bytes);
                u_str_d = new String(bytes, u_i_L_e, var4);
                if (u_str_d.equals("2.1z")) {
                    u_i_aC = 2;
                    u_i_O_e = 2;
                    u_i_P_e = 4;
                    u_i_Q_e = 5;
                }

                if (!u_str_d.startsWith(u_str_a_e)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_d).toString();
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_e).toString();
                }
            } catch (Exception e) {
                u_z_h_e = false;
            }

            um_a_49();
        } catch (Exception e2) {
            u_z_h_e = false;
            return;
        }

        um_a_153(strings);
        u_i_U_e = strings.length;
        u_aimage_d = new Image[u_i_U_e];
        u_i_V_e = u_i_U_e + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);

        for (int var7 = 0; var7 < u_az_a.length; var7++) {
            if (u_az_a[var7]) {
                u_ai_a_e[var7] = ++u_i_b_e;
            } else {
                u_ai_a_e[var7] = --u_i_a_e;
            }
        }

        u_i_k_e = ++u_i_b_e;
        u_astr_g = new String[u_i_V_e];
        u_az_b = new boolean[u_i_V_e];
        u_ai_e_e = new int[u_i_V_e];

        for (int var8 = 0; var8 < u_az_b.length; var8++) {
            u_az_b[var8] = false;
        }

        u_i_l_e = u_i_U_e;
        u_i_m_e = u_i_l_e + 1;
        u_i_n_e = u_i_m_e + 1;
        u_i_o_e = u_i_n_e + 1;
        u_i_p_e = u_i_o_e + 1;
        u_aastr_a = new String[3][];
        u_aai_a_e = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d_e = new int[3];

        try {
            u_str_e = getAppProperty("URL-TEMPLATE-GAME").trim();
            u_z_c_e = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_e = true;
            }
        } catch (Exception e3) {
        }

        for (int var10 = 0; var10 < u_i_U_e; var10++) {
            registerPage(var10, strings[var10], 7, "IGP-PROMOS", u_str_e);
        }

        Object obj = null;

        try {
            if (isValueUsable((String)(obj = getAppProperty("URL-OPERATOR").trim()), 7)) {
                u_str_j = (String)obj;
            }

            u_str_h = getAppProperty("URL-PT");
        } catch (Exception e4) {
        }

        if (!u_az_a[0]) {
            if (u_z_c_e) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U_e, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b_e ? "&ctg=XXXX" : ""));
                }
            } else {
                String text;
                if ((text = getAppProperty("URL-PROMO")) != null) {
                    text.trim();
                    if (isValueUsable(getAppProperty("URL-PROMO"), 7)) {
                        u_astr_g[u_i_l_e] = text;
                        u_az_b[u_i_l_e] = true;
                        u_ai_e_e[u_i_l_e] = 5;
                    }
                }
            }
        }

        registerItemList(0, u_astr_c, u_i_E_e, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_G_e, "IGP-BS");
        if (!u_az_a[0]) {
            if (u_z_c_e) {
                if (isValueUsable(resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), "OP", u_str_j), 7)) {
                    if (isValueUsable(u_str_j, 7)) {
                        u_az_b[u_i_o_e] = true;
                    }

                    u_astr_g[u_i_o_e] = u_str_j;
                }
            } else if (isValueUsable(u_str_j, 7)) {
                u_astr_g[u_i_o_e] = u_str_j;
                u_az_b[u_i_o_e] = true;
            }

            if (u_az_b[u_i_o_e] && u_z_b_e) {
                u_astr_g[u_i_o_e] = u_astr_g[u_i_o_e] + "&ctg=CCTL";
            }
        }

        if (u_az_a[0]) {
            try {
                if (isValueUsable(u_str_j, 7)) {
                    u_astr_g[u_i_p_e] = u_str_j;
                    u_az_b[u_i_p_e] = true;
                }
            } catch (Exception e5) {
            }
        }

        u_i_am_e = countAvailablePages();
        if (u_i_am_e > 0) {
            u_z_h_e = true;
        }

        new StringBuffer().append("isAvailable = ").append(u_z_h_e).toString();
    }

    public static int getAvailabilityStatus() {
        if (!u_z_h_e) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
    }

    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void um_a_99(String text, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(text)
            .append(", appLanguage = ")
            .append(var1)
            .append(" (")
            .append(u_astr_a_e[var1])
            .append(")")
            .toString();
        u_z_n = false;
        um_b_212(text, var1);
        u_i_ab_e = 4;
        touchRecordStore();
        u_i_Z_e = findFirstAvailablePage();
        if (u_z_f_e) {
            u_canvas_a.setCommandListener(u_oe_a);
        }
    }

    private static void um_b_212(String text, int var1) {
        if (var1 >= 0 && var1 < u_astr_a_e.length) {
            u_i_au = var1 <= u_astr_a_e.length ? var1 : 0;
            u_str_i = text;
            u_i_aa_e = -1;
            u_i_X_e = 0;
            u_i_Z_e = 0;
            u_i_af_e = 0;
            u_i_ag_e = 0;
            u_ai_c_e = new int[10];
            u_z_g_e = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a_e = 0;
            u_b_b_e = 0;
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

    private static int getDataEntryForPage(int var0) {
        if (u_ai_e_e[var0] == 4) {
            return u_ai_e_e[var0];
        } else if (var0 == u_i_l_e) {
            return 5;
        } else if (var0 == u_i_m_e) {
            return 6;
        } else if (var0 == u_i_n_e) {
            return 7;
        } else if (var0 == u_i_o_e) {
            return 8;
        } else {
            return var0 == u_i_p_e ? u_ai_a_e[0] : -1;
        }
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
                        var3 += getGlyphField(var8, u_i_P_e);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_av) {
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

    private static void um_a_55(int var0) {
        byte[] bytes = null;
        u_i_L_e = 0;
        switch (var0) {
            case -1:
                u_aimage_b = new Image[u_i_J_e];
                u_aimage_c = new Image[u_i_V_e];
                u_aaimage_a_e = new Image[3][];
                u_aaimage_a_e[0] = new Image[u_astr_c.length];
                u_aaimage_a_e[1] = new Image[u_astr_d.length];
                u_aaimage_a_e[2] = new Image[u_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < u_i_au; var2++) {
                    int var3 = readU16(bytes);
                    u_i_L_e += var3;
                }

                readU16(bytes);
                int var4;
                u_astr_f = new String[var4 = readU16(bytes)];
                byte[] bytes2 = new byte[var4];
                System.arraycopy(bytes, u_i_L_e, bytes2, 0, var4);
                u_i_L_e += var4;
                readU16(bytes);
                int var6;
                u_as_a_e = new short[var6 = bytes[u_i_L_e++] & 0xFF | (bytes[u_i_L_e++] & 255) << 8];

                for (int var7 = 0; var7 < var6 - 1; var7++) {
                    u_as_a_e[var7] = (short)((bytes[u_i_L_e++] & 255) + ((bytes[u_i_L_e++] & 255) << 8));
                }

                u_as_a_e[var6 - 1] = (short)var4;

                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = var8 == 0 ? 0 : u_as_a_e[var8 - 1] & 65535;
                    int var10;
                    if ((var10 = (u_as_a_e[var8] & '\uffff') - var9) != 0) {
                        try {
                            u_astr_f[var8] = new String(bytes2, var9, var10, "UTF-8");
                        } catch (Exception e) {
                        }
                    }
                }

                if (u_z_f_e) {
                    u_command_a = new Command(getText(u_i_w_e), 4, 1);
                    u_command_b = new Command(getText(u_i_x_e), 2, 1);
                    setCommands(true, true);
                    return;
                }
                break;
            case 2:
                u_aimage_a = new Image[3];
                byte[] bytes3 = new byte[(bytes = readDataEntry(var0)).length];
                System.arraycopy(bytes, 0, bytes3, 0, bytes.length);
                int var13 = readU16(bytes);
                u_i_L_e = 0;
                u_aimage_a[0] = readImage(bytes);
                u_aimage_a[1] = recolorPngPalette(bytes3, 2, var13, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(bytes3, 2, var13, 1, 16711680);
                int var14 = readU16(bytes);
                u_ab_a_e = new byte[(readU16(bytes) + 1) * (4 + u_i_aC)];
                int var15 = var14 / (6 + u_i_aC);

                for (int var16 = 0; var16 < var15; var16++) {
                    int var17 = readU16(bytes) * (4 + u_i_aC);
                    System.arraycopy(bytes, u_i_L_e, u_ab_a_e, var17, 4 + u_i_aC);
                    u_i_L_e = u_i_L_e + 4 + u_i_aC;
                }

                u_i_M_e = u_ab_a_e[32 * (4 + u_i_aC) + u_i_Q_e];
                u_i_j_e = u_i_M_e == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var18 = 0; var18 < u_i_J_e; var18++) {
                    if (var18 != 13 && var18 != 12) {
                        u_aimage_b[var18] = readImage(bytes);
                    }
                }

                if (u_image_d != null) {
                    u_aimage_b[8] = u_image_d;
                    u_aimage_b[9] = u_image_c;
                }

                if (u_image_i != null) {
                    u_aimage_b[4] = u_image_g;
                    u_aimage_b[5] = u_image_i;
                    u_aimage_b[6] = u_image_h;
                    u_aimage_b[7] = u_image_j;
                }

                if (u_image_e != null) {
                    u_aimage_b[13] = u_image_f;
                    u_aimage_b[12] = u_image_e;
                }

                if (u_image_k != null) {
                    u_aimage_b[10] = u_image_k;
                }

                if (u_image_k != null) {
                    u_aimage_b[10] = u_image_k;
                    return;
                }
                break;
            case 4:
                bytes = readDataEntry(var0);
                u_i_L_e = 0;

                for (int var19 = 0; var19 <= u_i_Z_e; var19++) {
                    if (var19 == u_i_Z_e) {
                        u_aimage_c[u_i_Z_e] = readImage(bytes);
                    } else {
                        int var20 = readU16(bytes);
                        u_i_L_e += var20;
                    }
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                u_aimage_c[u_i_l_e] = createImage(bytes4, 0, bytes4.length);

                for (int var22 = 0; var22 < u_i_au; var22++) {
                    readImage(bytes);
                }

                u_image_a = readImage(bytes);
                return;
            case 6:
            case 7:
                int var23 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var24 = var0 == 6 ? 0 : 1;
                bytes = readDataEntry(var0);

                int var25;
                for (var25 = 0; var25 < var23; var25++) {
                    u_aaimage_a_e[var24][var25] = readImage(bytes);
                }

                u_aaimage_a_e[var24][var25] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m_e : u_i_n_e] = u_aimage_b[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                u_aimage_c[u_i_o_e] = readImage(bytes);
                if ((u_astr_a_e[u_i_au].equals("JP") || u_astr_a_e[u_i_au].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a_e[0]) {
                    bytes = readDataEntry(var0);
                    u_aimage_c[u_i_p_e] = readImage(bytes);
                    return;
                }

                if (var0 == u_i_k_e) {
                    um_a_49();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < u_aaimage_a_e.length; var1++) {
            if (u_aaimage_a_e[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_e[var1].length; var2++) {
                    u_aaimage_a_e[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
        }

        u_image_a = null;
        u_image_b = null;
        if (var0) {
            um_a_49();
            u_ab_a_e = null;
            u_aimage_a = null;

            for (int var4 = 0; var4 < u_i_J_e; var4++) {
                u_aimage_b[var4] = null;
            }

            u_aimage_b = null;
            u_as_a_e = null;
            u_astr_f = null;
            u_ai_c_e = null;
            u_str_i = null;
            u_aimage_c = null;
            u_aaimage_a_e = (Image[][])null;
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

    public static boolean um_a_56(int var0) {
        if (u_z_n) {
            return !u_z_i_e ? true : u_i_X_e == 4;
        }

        if (!u_z_h_e) {
            return true;
        }

        u_i_Y_e = var0;
        switch (u_i_X_e) {
            case 0:
                if (u_i_aa_e >= u_i_ab_e) {
                    wrapAllTexts();
                    u_i_X_e = 1;
                    um_d_233();
                } else {
                    um_a_55(u_i_aa_e);
                }

                u_i_aa_e++;
                break;
            case 1:
                switch (u_i_Y_e) {
                    case 21:
                        if (u_z_k && u_i_ag_e > 0) {
                            u_i_ag_e--;
                            if (u_i_ag_e - u_i_af_e < 0) {
                                u_i_af_e--;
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
                        if (u_i_am_e <= 1) {
                            return false;
                        }

                        if (u_i_Z_e == 0) {
                            u_i_Z_e = u_i_V_e - 1;
                        } else {
                            u_i_Z_e--;
                        }

                        while (!u_az_b[u_i_Z_e]) {
                            if (u_i_Z_e == 0) {
                                u_i_Z_e = u_i_V_e - 1;
                            } else {
                                u_i_Z_e--;
                            }
                        }

                        u_z_d_e = true;
                    case 24:
                        if (u_i_am_e > 1) {
                            if (!u_z_d_e) {
                                if (u_i_Z_e == u_i_V_e - 1) {
                                    u_i_Z_e = 0;
                                } else {
                                    u_i_Z_e++;
                                }

                                while (!u_az_b[u_i_Z_e]) {
                                    if (u_i_Z_e == u_i_V_e - 1) {
                                        u_i_Z_e = 0;
                                    } else {
                                        u_i_Z_e++;
                                    }
                                }

                                u_z_e_e = true;
                            }

                            u_i_af_e = 0;
                            u_i_ag_e = 0;
                            um_d_233();
                        }

                        return false;
                    case 25:
                    case 27:
                        u_i_X_e = 6;
                        return false;
                    case 26:
                        u_i_X_e = 4;
                        return false;
                    case 32:
                        if (u_z_k && u_i_ag_e < u_i_ad_e - 1) {
                            u_i_ag_e++;
                            if (u_i_ag_e - u_i_af_e >= u_i_ae_e) {
                                u_i_af_e++;
                                return false;
                            }
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                openDataTable();
                u_i_aa_e = getDataEntryForPage(u_i_Z_e);
                um_a_55(u_i_aa_e);
                um_a_49();
                wrapAllTexts();
                u_i_X_e = 1;
                break;
            case 3:
                switch (u_i_Y_e) {
                    case 25:
                        u_str_c = u_str_f;
                        return false;
                    case 26:
                        u_i_X_e = 1;
                        u_str_f = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (u_z_f_e) {
                    u_canvas_a.setCommandListener(u_commandListener_a);
                    removeCommands();
                }

                u_z_g_e = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = null;
                text = u_astr_g[u_i_Z_e];
                if (u_z_k) {
                    text = u_aastr_a[u_i_ac_e][u_i_ag_e];
                }

                if (text != null && text.length() > 0) {
                    if (u_z_b_e) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + u_astr_a_e[u_i_au];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + u_astr_a_e[u_i_au] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    u_str_c = text;
                }
        }

        return false;
    }

    private static void um_d_233() {
        u_i_X_e = 2;
        u_i_ao_e = u_i_Z_e;
        u_i_ag_e = 0;
        u_i_ad_e = 0;
        u_i_af_e = 0;
        u_z_k = false;
        u_z_j = u_astr_g[u_i_Z_e] != null && u_astr_g[u_i_Z_e].length() > 0 && u_astr_g[u_i_Z_e].compareTo("DEL") != 0;
        if (u_i_Z_e == u_i_m_e) {
            u_i_ac_e = 0;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z_e == u_i_n_e) {
            u_i_ac_e = 1;
            u_z_k = true;
            u_z_j = false;
        }

        if (u_i_Z_e == u_i_o_e || u_i_Z_e == u_i_p_e) {
            u_z_j = true;
        }

        u_i_ap_e = u_i_s_e;
        if (u_ai_e_e[u_i_Z_e] == 4) {
            u_i_ap_e = u_i_t_e;
        }

        if (u_z_k) {
            u_i_ad_e = u_ai_d_e[u_i_ac_e];
        }
    }

    public static void paint(Graphics g) {
        if (u_z_h_e || u_z_n) {
            if (u_str_c != null) {
                openPendingUrl();
            } else if (!u_z_n) {
                Graphics g2 = g;
                setClipClamped(g, 0, 0, u_i_av, u_i_aw);
                setClipClamped(g2, 0, 0, u_i_av, u_i_aw);
                switch (u_i_X_e) {
                    case 0:
                        g.setColor(0);
                        g.fillRect(0, 0, u_i_av, u_i_aw);
                        drawProgressBar(g, u_i_ay, u_i_av * 3 / 4, u_i_aa_e, u_i_ab_e);
                        if (u_str_i != null) {
                            if (u_str_i.trim().equals("")) {
                                return;
                            }

                            g.setColor(16777215);
                            g.setFont(u_font_a);
                            g.drawString(u_str_i, u_i_ax, u_i_ay - 5, 33);
                            return;
                        }
                        break;
                    case 1:
                        drawPage(g2);
                        if (System.currentTimeMillis() % 1000L > 500L || u_i_az == 27 && !u_z_m) {
                            um_d_242(g);
                            return;
                        }
                        break;
                    case 2:
                        int height = u_font_a.getHeight();
                        g.setColor(255);
                        g.fillRect(0, u_i_ay - height - 5, u_i_av, height * 2);
                        int var3 = u_i_R_e;
                        u_i_R_e = 0;
                        um_a_82(u_i_I_e, g, u_i_ax, u_i_ay - height, 65);
                        u_i_R_e = var3;
                        return;
                    case 3:
                        drawPage(g2);
                        int var4 = u_i_aw * 40 / 100;
                        int var5 = u_i_av;
                        g.setColor(14671839);
                        g.fillRect(0, var4, var5, u_i_aw - var4 * 2);
                        g.setColor(39423);
                        g.drawRect(0, var4, var5 - 1, u_i_aw - var4 * 2 - 1);
                        g.drawRect(1, var4 + 1, var5 - 3, u_i_aw - var4 * 2 - 3);
                        um_a_82(u_i_C_e, g, u_i_ax, u_i_ay, 3);
                        um_e_254(g);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
            }
        }
    }

    private static void drawPage(Graphics g) {
        um_e_245();
        g.setColor(16777215);
        if (u_az_a[0]) {
            g.setColor(0);
        }

        if (u_image_l != null) {
            g.drawImage(u_image_l, 0, 0, 0);
        } else {
            g.fillRect(0, 0, u_i_av, u_i_aw);
        }

        if (u_z_k) {
            um_c_230(g);
        } else if (u_i_Z_e == u_i_p_e) {
            int var1 = u_i_av / 2;
            int var2 = u_i_aw * 8 / 100;
            drawImage(g, u_aimage_c[u_i_p_e], var1, var2, 17);
            u_z_a_e = true;
            um_a_82(u_i_q_e, null, 0, 0, 0);
            int var3 = u_i_S_e;
            Math.abs((u_i_at - u_aimage_c[u_i_Z_e].getHeight() - var3) / 3);
            boolean var4 = false;
            if (u_az_a[0]) {
                u_i_R_e = 0;
            }

            drawString(getText(u_i_r_e), g, u_i_av - (u_aimage_b[4].getWidth() + 8) * 2, u_i_av / 2, u_i_aw * 60 / 100, 3);
        } else if (u_i_Z_e == u_i_l_e) {
            boolean var5 = u_i_aw >= 128;
            boolean var6 = u_str_h != null && u_str_h.length() > 0;
            int var7 = var5 ? u_aimage_b[10].getHeight() : 0;
            int var8 = u_i_g_e + 3 * var7 / 5;
            if (u_aimage_c[u_i_l_e].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(u_i_ax + 20, var8, 3, 54);
                var8 += 54;
            } else if (u_aimage_c[u_i_l_e].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(u_i_ax + 14, var8, 2, 37);
                var8 += 37;
            } else if (u_aimage_c[u_i_l_e].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(u_i_ax + 11, var8, 1, 26);
                var8 += 26;
            }

            var8 += u_aimage_c[u_i_l_e].getHeight();
            drawImage(g, u_aimage_c[u_i_l_e], u_i_ax, var8, 33);
            drawImage(g, u_image_a, u_i_ax + (u_aimage_c[u_i_l_e].getWidth() >> 1) + 1, var8, 40);
            if (var5) {
                drawImage(g, u_aimage_b[10], u_i_ax, u_i_g_e, 17);
            }

            if (var6) {
                u_i_R_e = 2;
                int var9 = u_i_at - var8;
                byte var10 = 3;
                if (u_i_M_e * 2 > var9) {
                    var8 += u_i_M_e / 3;
                    var10 = 17;
                } else {
                    var8 += var9 / 2;
                }

                drawString(u_str_h, g, u_i_av, u_i_ax, var8, var10);
            }
        } else if (u_i_Z_e == u_i_o_e) {
            boolean var11 = u_i_aw >= 128;
            int var12 = u_aimage_c[u_i_Z_e].getWidth() * 70 / 100;
            int var13 = u_aimage_c[u_i_Z_e].getHeight() >> 1;
            int var14 = (u_i_av >> 1) - (var12 >> 1);
            int var15 = (u_i_aw >> 1) - (var13 >> 1);
            int var16 = var12;
            int var17 = var13;
            fillGradient(g, var14, var15, var16, var17, 16437549, 15812117, false);
            int var18 = u_i_aw / 2;
            drawImage(g, u_aimage_c[u_i_Z_e], u_i_ax, var18, 3);
            if (var11) {
                drawImage(g, u_aimage_b[10], u_i_ax, u_i_g_e, 17);
            }

            if (u_image_b == null) {
                u_z_a_e = true;
                drawString(getText(u_i_ao_e), null, 0, 0, 0, 0);
                var18 -= u_i_S_e / 2;
                int var19 = u_i_R_e;
                u_i_R_e = 0;
                drawString(getText(u_i_ao_e), g, u_aimage_c[u_i_Z_e].getWidth() / 2, u_i_ax, var18, 17);
                u_i_R_e = var19;
            } else {
                drawImage(g, u_image_b, u_i_ax, u_i_aw / 2, 3);
            }
        } else {
            u_z_a_e = true;
            drawString(getText(u_i_ao_e), g, 0, 0, 0, 0);
            int var20 = u_aimage_c[u_i_Z_e].getHeight();
            int var21 = 0;
            int var22 = 0;
            boolean var23 = false;
            if (u_i_T_e > u_i_av - u_aimage_b[9].getWidth() * 2) {
                var21 = u_aimage_b[9].getHeight();
            }

            int var24 = var20 + u_i_S_e + var21;
            int var25 = Math.max(0, u_i_aw - var24);
            int var26 = u_i_av <= 176 ? 2 : 0;
            if (u_i_S_e > u_i_M_e * 2 + var26 && var25 / 3 > (u_i_M_e + var26) / 2) {
                var24 = var20 + u_i_M_e * 2 + var21;
                var25 = Math.max(0, u_i_aw - var24);
                var23 = true;
            }

            int var27 = var25 / 3;
            if (var21 > 0) {
                int var28 = u_i_aw - u_aimage_b[9].getHeight();
                var24 = var20 + u_i_S_e;
                var25 = Math.max(0, u_i_aw - var24);
                if (u_i_S_e > u_i_M_e * 2 + var26 && var25 / 3 > u_i_S_e - (u_i_M_e + var26) * 2) {
                    var24 = var20 + u_i_M_e * 2;
                    var25 = Math.max(0, u_i_aw - var24);
                    var23 = true;
                }

                int var29 = var25 / 3;
                if (2 * var29 + u_i_S_e + u_aimage_c[u_i_Z_e].getHeight() < var28) {
                    var27 = var29;
                }
            }

            int var30 = var27;
            int var31 = var27;
            drawImage(g, u_aimage_c[u_i_Z_e], u_i_ax, var31, 17);
            var30 += var27 + u_aimage_c[u_i_Z_e].getHeight();
            if (u_az_a[0]) {
                u_i_R_e = 0;
            }

            if (var23) {
                var22 = -(u_i_M_e / 2);
            }

            drawString(getText(u_i_ao_e), g, 0, u_i_ax, var30 + var22, 17);
        }

        um_e_254(g);
        if (u_i_am_e > 1) {
            int var32 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var33 = 5;
            byte var34 = 7;
            byte var35 = 1;
            byte var36 = 3;
            if (u_z_d_e) {
                var33 = 4;
                var35 = 0;
                u_i_W_e++;
            }

            if (u_z_e_e) {
                var34 = 6;
                var36 = 2;
                u_i_W_e++;
            }

            int var37;
            int var38 = (var37 = 1 + var32 + u_aimage_b[var33].getWidth()) - u_aimage_b[var33].getWidth() * 20 / 100;
            drawImage(g, u_aimage_b[var33], var37, u_i_ay, 10);
            drawImage(g, u_aimage_b[var35], var38, u_i_ay, 10);
            drawImage(g, u_aimage_b[var34], u_i_av - var37, u_i_ay, 6);
            drawImage(g, u_aimage_b[var36], u_i_av - var38, u_i_ay, 6);
            if (u_i_W_e > 4) {
                u_z_d_e = false;
                u_z_e_e = false;
                u_i_W_e = 0;
            }
        }
    }

    private static void um_c_230(Graphics g) {
        int var1 = u_i_g_e;
        if (u_i_aw > 128) {
            drawImage(g, u_aimage_c[u_i_Z_e], u_i_ax, u_i_g_e, 17);
            var1 += u_aimage_c[u_i_Z_e].getHeight();
        }

        int var2 = var1;
        u_i_R_e = 2;
        um_a_82(u_i_ao_e, g, u_i_ax, var2, 17);
        int var3 = Math.max(2 * u_i_M_e, u_aaimage_a_e[u_i_ac_e][u_aai_a_e[u_i_ac_e][0]].getHeight());
        u_z_a_e = true;
        um_a_82(u_i_ao_e, null, 0, 0, 0);
        int var4 = var2 + u_i_S_e;
        int var5;
        int var6 = var5 = u_i_aw * 7 / 100;
        int var7 = (u_i_aw / 2 - var4) * 2;
        int var8 = u_i_aw - u_aimage_b[8].getHeight() - 2 - var4;
        u_i_ae_e = u_i_ad_e;
        if (var7 / var3 >= u_i_ad_e) {
            var4 = var4 + var7 / 2 - u_i_ae_e * var3 / 2;
        } else {
            if (var8 / var3 < u_i_ad_e) {
                u_i_ae_e = (var8 - 2 * var6) / var3;
            }

            var4 = var4 + var8 / 2 - u_i_ae_e * var3 / 2;
        }

        int var9 = var4;
        if (u_i_ae_e < u_i_ad_e) {
            int var10 = 16777215;
            if (u_i_af_e > 0) {
                if (u_i_az == 21) {
                    var10 = 46319;
                }

                drawScrollArrow(g, u_i_ax, var9 - var6, var5, var10, true, false);
            }

            if (u_i_af_e + u_i_ae_e < u_i_ad_e) {
                if (u_i_az == 32) {
                    var10 = 46319;
                }

                drawScrollArrow(g, u_i_ax, var9 + u_i_ae_e * var3 + var6, var5, var10, true, true);
            }
        }

        var9 = var4 + var3 / 2 + 1;
        u_i_ak_e = u_i_av - 3 * u_aimage_b[5].getWidth();
        if (u_i_av > u_i_aw) {
            u_i_ak_e = u_i_ak_e - u_aimage_b[5].getWidth() / 2;
        }

        u_i_ai_e = (u_i_av >> 1) - (u_i_ak_e >> 1);
        int var11 = u_i_av * 1 / 100;
        int var12;
        int var13 = (var12 = u_i_ai_e + var11) + u_aaimage_a_e[u_i_ac_e][0].getWidth() + var11;

        for (int var14 = u_i_af_e; var14 < u_i_af_e + u_i_ae_e; var14++) {
            int var15 = u_aai_a_e[u_i_ac_e][var14];
            drawImage(g, u_aaimage_a_e[u_i_ac_e][var15], var12, var9, 6);
            if (u_i_ac_e == 2 || var15 == u_aai_b[u_i_ac_e].length - 1) {
                u_i_R_e = 2;
            }

            drawBitmapText(getText(u_aai_b[u_i_ac_e][var15]), g, var13, var9, 6);
            var9 += var3;
        }

        u_i_ah_e = u_i_ag_e - u_i_af_e;
        u_i_aj_e = var4 + var3 * u_i_ah_e;
        u_i_al_e = var3;
        g.setColor(16545540);
        g.drawRect(u_i_ai_e, u_i_aj_e, u_i_ak_e, u_i_al_e);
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

    private static void um_e_245() {
        u_z_a_e = true;
        um_a_82(u_i_ap_e, null, 0, 0, 3);
        int glyphField = getGlyphField(32, u_i_P_e) / 2;
        int glyphField2 = getGlyphField(32, u_i_Q_e) / 3;
        u_i_aq_e = u_i_T_e + glyphField;
        u_i_ar_e = u_i_S_e + glyphField2;
        if ((u_i_S_e + u_i_ar_e) % 2 != 0) {
            u_i_ar_e++;
        }

        u_i_as = u_i_ax - u_i_aq_e / 2;
        if (u_ai_e_e[u_i_Z_e] == 4 || u_i_Z_e == u_i_p_e) {
            u_i_at = u_i_h_e - u_i_ar_e / 2;
        } else if (u_i_Z_e == u_i_l_e || u_i_Z_e == u_i_o_e) {
            u_i_at = u_i_i_e - u_i_ar_e / 2;
        }

        if (u_az_a[0] && u_i_Z_e == u_i_p_e) {
            u_i_at = u_i_aw * 80 / 100;
        }
    }

    private static void um_d_242(Graphics g) {
        if (u_z_j) {
            g.setColor(u_i_d_e);
            if (u_az_a[0]) {
                g.setColor(16744192);
            }

            if (!u_z_m && u_i_az == 27) {
                g.setColor(14588928);
                g.drawRect(u_i_as - 2, u_i_at - 2, u_i_aq_e + 3, u_i_ar_e + 4);
                g.drawRect(u_i_as - 1, u_i_at - 1, u_i_aq_e + 1, u_i_ar_e + 2);
                g.setColor(5767410);
            }

            u_i_R_e = 0;
            g.fillRect(u_i_as, u_i_at, u_i_aq_e, u_i_ar_e + 1);
            um_a_82(u_i_ap_e, g, u_i_ax, u_i_at + (u_i_ar_e >> 1), 3);
        }
    }

    private static void um_e_254(Graphics g) {
        int var1 = u_i_aw - 2;
        int var2 = u_i_e_e;
        int var3 = u_i_av - u_i_f_e;
        if (!u_z_f_e) {
            u_b_a_e = (byte)(u_b_a_e | 1);
            u_b_a_e = (byte)(u_b_a_e | 2);
            if ((u_b_a_e & 1) != 0) {
                drawImage(g, u_aimage_b[9], var2, var1, 36);
            }

            if ((u_b_a_e & 2) != 0) {
                drawImage(g, u_aimage_b[8], var3, var1, 40);
            }
        }
    }

    private static void setCommands(boolean var0, boolean var1) {
        if (u_command_b != null) {
            u_canvas_a.removeCommand(u_command_b);
        }

        if (u_command_a != null) {
            u_canvas_a.removeCommand(u_command_a);
        }

        if (var0) {
            u_canvas_a.addCommand(u_command_a);
        }

        if (var1) {
            u_canvas_a.addCommand(u_command_b);
        }
    }

    private static void removeCommands() {
        if (u_command_b != null) {
            u_canvas_a.removeCommand(u_command_b);
            u_command_b = null;
        }

        if (u_command_a != null) {
            u_canvas_a.removeCommand(u_command_a);
            u_command_a = null;
        }
    }

    private static void fillGradient(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (var2 + var4 > u_i_aw) {
            var4 = u_i_aw - var2;
        }

        if (var1 + var3 > u_i_av) {
            var3 = u_i_av - var1;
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

                g.setColor(var17 + var14 * var20 / (u_i_aw / 2), var18 + var15 * var20 / (u_i_aw / 2), var19 + var16 * var20 / (u_i_aw / 2));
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

        int var5 = (u_i_av - var2) / 2;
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
        var3 = Math.min(var3, u_i_av);
        var4 = Math.min(var4, u_i_aw);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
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
        if (u_str_c != null && u_str_c.length() > 0) {
            String text = u_str_c;
            u_str_c = null;
            new StringBuffer().append("urlPlatformRequest = ").append(text).toString();

            try {
                um_a_97(text);
                Thread.sleep(2000L);
            } catch (Exception e) {
            }

            u_i_X_e = 4;
            u_mIDlet_a.notifyDestroyed();
        }
    }

    public final void commandAction(Command command, Displayable var1) {
        if (u_z_f_e) {
            if (command == u_command_a) {
                um_a_56(25);
                return;
            }

            if (command == u_command_b) {
                um_a_56(26);
            }
        }
    }

    private static final String getAppProperty(String text) {
        return u_mIDlet_a.getAppProperty(text);
    }

    private static final void um_a_97(String text) throws ConnectionNotFoundException {
        u_mIDlet_a.platformRequest(text);
    }

    private static InputStream openResource(String text) {
        return "a".getClass().getResourceAsStream(text);
    }

    private static void wrapAllTexts() {
        int var0 = u_i_av;

        try {
            int var1 = u_i_av - 3 * u_aimage_b[5].getWidth();
            if (u_i_av > u_i_aw) {
                var1 -= u_aimage_b[5].getWidth() / 2;
            }

            int var2 = (u_i_av >> 1) - (var1 >> 1);
            int var3 = u_i_av * 1 / 100;
            int var4;
            int var5 = (var4 = var2 + var3) + u_aaimage_a_e[u_i_ac_e][0].getWidth() + var3;
            var0 = var2 + var1 - var5;
        } catch (Exception e) {
        }

        try {
            for (int var7 = 0; var7 < u_astr_f.length; var7++) {
                if (u_astr_f[var7] != null
                    && (var7 == u_i_s_e || var7 == u_i_u_e || var7 == u_i_y_e || var7 < u_i_q_e || var7 >= u_i_D_e && var7 < u_i_F_e + u_astr_d.length)) {
                    int var8;
                    byte var9;
                    label95: {
                        var8 = u_i_av;
                        var9 = 3;
                        int var10;
                        if ((u_astr_c.length <= 1 || var7 < u_i_D_e || var7 >= u_i_D_e + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var7 < u_i_F_e || var7 >= u_i_F_e + u_astr_d.length)) {
                            if (var7 != u_i_s_e && var7 != u_i_u_e && var7 != u_i_y_e) {
                                if (var7 != u_i_q_e - 1) {
                                    break label95;
                                }

                                var10 = u_aimage_c[u_i_o_e] != null ? u_aimage_c[u_i_o_e].getWidth() >> 1 : u_i_av;
                            } else {
                                var9 = 2;
                                var10 = u_i_av - u_aimage_b[9].getWidth() * 2 - 8;
                            }
                        } else {
                            var10 = var0;
                        }

                        var8 = var10;
                    }

                    u_astr_f[var7] = wrapText(u_astr_f[var7], var8, var9, true);
                    u_astr_f[var7] = removeBreakMarks(u_astr_f[var7]);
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
                var4 = (short)(var4 + getGlyphField(var11, u_i_P_e));
                var7 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), u_i_P_e) > var1) {
                    var6 = var7;
                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }

                if (var4 > var1) {
                    var8 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_e))) {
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

                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var11, u_i_P_e));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var4 > var1) {
                    var8 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_e))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var10 = --var6;
                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '\n') {
                u_as_b_e[var5++] = (short)var10;
                u_as_b_e[var5++] = var4;
                var4 = 0;
                var9 = 0;
            } else {
                int glyphField = getGlyphField(var11, u_i_P_e) + u_i_j_e;
                var9 = (short)(var9 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var8) {
                    var8 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_e))) {
                        i3--;
                    }

                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)(var4 - var9);
                    var4 = 0;
                    var10 = var6;
                }
            }
        }

        if (var4 != 0) {
            u_as_b_e[var5++] = (short)var3;
            u_as_b_e[var5++] = var4;
        }

        u_as_b_e[0] = (short)(var5 / 2);
        return u_as_b_e;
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

        if (u_astr_a_e[u_i_au].equals("ZH-TW") && text2.indexOf(124) == -1 && text2.indexOf(32) == -1 && text2.length() > 5) {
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
