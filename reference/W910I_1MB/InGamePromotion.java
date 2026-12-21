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
    private static String u_str_a_s = "2.1";
    private static String u_str_b_s = "IGP-Signature=" + u_str_a_s;
    private static String u_str_c_s = "";
    private static int u_i_a_s = 0;
    private static String u_str_d_s;
    private static Font u_font_a;
    private static int u_i_b_s = 13568256;
    private static int u_i_c_s = 2;
    private static int u_i_d_s = 2;
    private static int u_i_e_s;
    private static int u_i_f_s;
    private static int u_i_g_s;
    private static int u_i_h_s = 0;
    private static boolean[] u_az_a_s = new boolean[1];
    private static int[] u_ai_a_s = new int[1];
    private static int u_i_i_s;
    private static int u_i_j_s = -1;
    private static int u_i_k_s = 8;
    private static int u_i_l_s;
    private static int u_i_m_s;
    private static int u_i_n_s;
    private static int u_i_o_s;
    private static int u_i_p_s;
    private static int u_i_q_s;
    private static int u_i_r_s;
    private static int u_i_s_s;
    private static int u_i_t_s;
    private static int u_i_u_s;
    private static int u_i_v_s;
    private static int u_i_w_s;
    private static int u_i_x_s;
    private static int u_i_y_s;
    private static int u_i_z_s;
    private static int u_i_A_s;
    private static int u_i_B_s;
    private static int u_i_C_s;
    private static int u_i_D_s;
    private static int u_i_E_s;
    private static int u_i_F_s;
    private static int u_i_G_s;
    private static int u_i_H_s;
    private static int u_i_I_s;
    private static int u_i_J_s = 14;
    private static int u_i_K_s;
    private static int[] u_ai_b_s;
    private static byte[][] u_aab_a_s;
    private static int u_i_L_s;
    private static byte[] u_ab_a_s;
    private static int u_i_M_s;
    private static int u_i_N_s = 0;
    private static int u_i_O_s = 1;
    private static int u_i_P_s = 2;
    private static int u_i_Q_s = 3;
    private static Image[] u_aimage_a_s;
    private static int u_i_R_s;
    private static int[] u_ai_c_s;
    private static int u_i_S_s;
    private static int u_i_T_s;
    private static boolean u_z_a_s;
    private static final String[] u_astr_a_s = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e_s;
    private static boolean u_z_b_s;
    private static boolean u_z_c_s;
    private static String[] u_astr_b_s = new String[0];
    private static String[] u_astr_c_s;
    private static String[] u_astr_d_s;
    private static String[] u_astr_e_s;
    private static int u_i_U_s;
    private static int u_i_V_s;
    private static String[] u_astr_f;
    private static short[] u_as_a_s;
    private static int u_i_W_s;
    private static boolean u_z_d_s;
    private static boolean u_z_e_s;
    private static MIDlet u_mIDlet_a_s;
    private static Canvas u_canvas_a;
    private static String u_str_f_s;
    private static boolean u_z_f_s = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_os_a = null;
    private static boolean u_z_g_s = false;
    private static String u_str_g_s = null;
    private static boolean u_z_h_s = false;
    private static boolean u_z_i_s = false;
    private static int u_i_X_s;
    private static int u_i_Y_s;
    private static int u_i_Z_s;
    private static int u_i_aa_s;
    private static int u_i_ab_s;
    private static int u_i_ac_s;
    private static Image[] u_aimage_b_s;
    private static Image[] u_aimage_c_s;
    private static Image u_image_a_s;
    private static Image u_image_b_s;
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
    private static Image[][] u_aaimage_a_s;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a_s;
    private static int[][] u_aai_b_s;
    private static int[] u_ai_d_s;
    private static int u_i_ad_s;
    private static int u_i_ae_s;
    private static int u_i_af_s;
    private static int u_i_ag_s;
    private static int u_i_ah_s;
    private static int u_i_ai_s;
    private static int u_i_aj_s;
    private static int u_i_ak_s;
    private static int u_i_al_s;
    private static int u_i_am_s;
    private static int u_i_an_s = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e_s;
    private static boolean[] u_az_b_s;
    private static int u_i_ao_s = 0;
    private static int u_i_ap_s;
    private static boolean u_z_j_s;
    private static byte u_b_a_s;
    private static byte u_b_b_s;
    private static boolean u_z_k_s;
    private static int u_i_aq_s;
    private static int u_i_ar_s;
    private static int u_i_as_s;
    private static int u_i_at_s;
    private static int u_i_au_s;
    private static int u_i_av_s;
    private static String u_str_h_s;
    private static String u_str_i_s;
    private static String u_str_j_s = "";
    private static int u_i_aw_s;
    private static int u_i_ax_s;
    private static int u_i_ay_s;
    private static int u_i_az_s;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA_s = 0;
    private static boolean u_z_l_s = false;
    private static boolean u_z_m_s = false;
    private static int u_i_aB_s = -1;
    private static int u_i_aC_s = -1;
    private static Hashtable u_hashtable_a_s = new Hashtable();
    private static boolean u_z_n_s = false;
    private static int u_i_aD_s = 0;
    private static short[] u_as_b_s = new short[50];

    private static boolean openDataTable() {
        um_a_66();

        try {
            InputStream in;
            u_ai_b_s = new int[u_i_K_s = (u_i_K_s = (in = openResource("/dataIGP")).read() & 0xFF) + ((in.read() & 0xFF) << 8)];

            for (int var1 = 0; var1 < u_i_K_s; var1++) {
                u_ai_b_s[var1] = in.read() & 0xFF;
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((in.read() & 0xFF) << 8);
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((in.read() & 0xFF) << 16);
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void um_a_66() {
        u_ai_b_s = null;
        u_aab_a_s = null;
        u_i_K_s = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_K_s - 1) {
            int var1;
            if ((var1 = u_ai_b_s[var0 + 1] - u_ai_b_s[var0]) == 0) {
                return null;
            }

            byte[] bytes = null;

            try {
                InputStream in;
                (in = openResource("/dataIGP")).skip(2 + 4 * u_i_K_s + u_ai_b_s[var0]);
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
        return (bytes[u_i_L_s++] & 0xFF) + ((bytes[u_i_L_s++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, u_i_L_s, bytes2, 0, var1);
        u_i_L_s += var1;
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
        if (u_i_aD_s != 0) {
            if (var1 != 0 && var1 != u_i_O_s) {
                return u_ab_a_s[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a_s[var0 * 6 + var1] & 255;
            var0 = u_ab_a_s[var0 * 6 + var1 + 1] & 255;
            int var3;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return u_ab_a_s[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void um_a_118(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, u_i_aw_s, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        text = text;
        u_ai_c_s[0] = 0;
        u_i_T_s = 0;
        int var5 = 0;
        int var6 = text.length();
        int var7 = 0;
        if (u_i_aw_s <= 176 && u_ai_e_s[u_i_Z_s] == 4) {
            var7 += 2;
        }

        for (int var8 = 0; var8 < var6; var8++) {
            char var9;
            if ((var9 = text.charAt(var8)) != '\n' || var5 >= 10) {
                if (var9 != '\\' || text.charAt(++var8) != 'N') {
                    if (var9 != 0 && var9 != 1) {
                        u_ai_c_s[var5] = u_ai_c_s[var5] + getGlyphField(var9, u_i_P_s) + u_i_h_s;
                    }
                    continue;
                }
            }

            u_ai_c_s[var5] = u_ai_c_s[var5] - u_i_h_s;
            if (u_ai_c_s[var5] > u_i_T_s) {
                u_i_T_s = u_ai_c_s[var5];
            }

            u_ai_c_s[++var5] = 0;
        }

        u_ai_c_s[var5] = u_ai_c_s[var5] - u_i_h_s;
        if (u_ai_c_s[var5] > u_i_T_s) {
            u_i_T_s = u_ai_c_s[var5];
        }

        u_i_S_s = (var5 + 1) * u_i_M_s + var5 * (var7 + 0);
        if (u_z_a_s) {
            u_z_a_s = false;
        } else {
            var3 += (var7 + 0) * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_S_s;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_S_s >> 1;
            }

            int var10 = var2;
            boolean var11 = true;
            boolean var12 = false;
            setClipClamped(g, 0, 0, u_i_aw_s, u_i_ax_s);

            for (int var13 = 0; var13 < var6; var13++) {
                char var14 = text.charAt(var13);
                if (var11) {
                    var10 = var2;
                    if ((var4 & 8) != 0) {
                        var10 = var2 - u_ai_c_s[var5];
                    } else if ((var4 & 1) != 0) {
                        var10 = var2 - (u_ai_c_s[var5] >> 1);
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
                            var10 -= getGlyphField(var15, u_i_P_s) + u_i_h_s >> 1;
                        }

                        if (var14 == ' ') {
                            var10 += getGlyphField(var14, u_i_P_s) + u_i_h_s >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var10, var3, getGlyphField(var14, u_i_P_s), getGlyphField(var14, u_i_Q_s));
                    Image image = u_aimage_a_s[u_i_R_s];
                    int glyphField = getGlyphField(var14, 0);
                    int glyphField2 = getGlyphField(var14, u_i_O_s);
                    int glyphField3 = getGlyphField(var14, u_i_P_s);
                    int glyphField4 = getGlyphField(var14, u_i_Q_s);
                    int var21 = var3;
                    int var22 = var10;
                    int var23 = glyphField4;
                    int var24 = glyphField3;
                    int var25 = glyphField2;
                    int var26 = glyphField;
                    Image image2 = image;
                    g.drawRegion(image2, var26, var25, var24, var23, 0, var22, var21, 20);
                    var10 += getGlyphField(var14, u_i_P_s) + u_i_h_s;
                    continue;
                }

                var3 += u_i_M_s + var7 - 1;
                var5++;
                var11 = true;
                var12 = true;
            }

            setClipClamped(g, 0, 0, u_i_aw_s, u_i_ax_s);
            u_i_R_s = 1;
        }
    }

    public static void um_a_174(MIDlet var0, Canvas canvas, int var2, int var3) {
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
        u_i_aw_s = var2;
        u_i_ax_s = var3;
        u_i_ay_s = u_i_aw_s >> 1;
        u_i_az_s = u_i_ax_s >> 1;
        u_i_e_s = u_i_ax_s * 5 / 100;
        u_i_f_s = u_i_ax_s / 2;
        u_i_g_s = u_i_ax_s * 93 / 100;
        if (2 > u_i_aw_s) {
            u_i_c_s = 2;
        }

        if (2 > u_i_aw_s) {
            u_i_d_s = 2;
        }

        if (u_mIDlet_a_s == null && canvas != null) {
            u_mIDlet_a_s = var0;
            u_canvas_a = canvas;
            um_b_219();
            String text = u_str_b_s;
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
            if (u_z_c_s) {
                String text4 = text2;
                text = resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(text4), text, text3);
            } else {
                String text5 = "URL-" + text;
                text = u_mIDlet_a_s.getAppProperty(text5);
            }

            if (isValueUsable(text, 7) && (text.toUpperCase().compareTo("NO") != 0 || text.toUpperCase().compareTo("0") != 0)) {
                u_az_b_s[var0] = true;
                u_astr_g[var0] = text;
                if (u_az_b_s[var0] && var0 != u_i_l_s) {
                    u_i_ao_s++;
                    u_ai_e_s[var0] = 4;
                    if (u_z_b_s) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao_s < 10 ? "0" : "") + u_i_ao_s;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        u_aastr_a[var0] = new String[length];
        u_aai_a_s[var0] = new int[length];
        u_aai_b_s[var0] = new int[length];
        int var5 = 0;
        if (!u_az_a_s[0]) {
            String text2 = "";
            if (u_z_c_s) {
                try {
                    String text3 = text;
                    text = u_mIDlet_a_s.getAppProperty(text3);
                    if (var0 != 2) {
                        text2 = u_str_e_s;
                    } else if (u_str_j_s.length() > 0 && u_z_b_s) {
                        text2 = u_str_j_s + "&ctg=XXXX";
                    } else if (u_str_j_s.length() > 0) {
                        text2 = u_str_j_s;
                    }
                } catch (Exception e) {
                }
            }

            for (int var9 = 0; var9 < strings.length; var9++) {
                try {
                    String text4 = "";
                    if (var0 != 2 && var9 == length - 1) {
                        if (!u_z_c_s) {
                            text4 = u_astr_a_s[var0];
                            text4 = u_mIDlet_a_s.getAppProperty(text4);
                        } else if (u_str_j_s.length() > 0) {
                            text4 = "IGP-CATEGORIES";
                            text4 = resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(text4), strings[var9], u_str_j_s + (u_z_b_s ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c_s) {
                        if (strings[var9].compareTo("GLDT") == 0) {
                            text4 = resolveTemplateUrl(text, strings[var9], u_str_e_s);
                        } else if (strings[var9].compareTo("CATALOG") == 0) {
                            text4 = u_str_j_s;
                        } else {
                            text4 = resolveTemplateUrl(text, strings[var9], text2);
                        }
                    } else {
                        text4 = u_astr_a_s[var0] + "-" + strings[var9];
                        text4 = u_mIDlet_a_s.getAppProperty(text4);
                    }

                    if (isValueUsable(text4, 7)) {
                        u_aastr_a[var0][var5] = text4;
                        u_aai_a_s[var0][var5++] = var9;
                        int var11 = var2 - (strings.length - 1) + var9;
                        u_aai_b_s[var0][var9] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                u_az_b_s[u_i_m_s + var0] = true;
                u_ai_d_s[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, u_i_L_s, var3);
            u_i_L_s += var3;
        }

        return strings;
    }

    private static void um_b_219() {
        String[] strings;
        try {
            if (!openDataTable()) {
                u_z_h_s = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            u_i_L_s += var2;
            u_astr_b_s = readStringArray(bytes);
            strings = readStringArray(bytes);
            u_astr_c_s = readStringArray(bytes);
            u_astr_d_s = readStringArray(bytes);
            u_astr_e_s = readStringArray(bytes);

            for (int var3 = 0; var3 < u_az_a_s.length; var3++) {
                u_az_a_s[var3] = readU16(bytes) == 1;
            }

            try {
                int var4 = readU16(bytes);
                if ((u_str_c_s = new String(bytes, u_i_L_s, var4)).equals("2.1z")) {
                    u_i_aD_s = 2;
                    u_i_O_s = 2;
                    u_i_P_s = 4;
                    u_i_Q_s = 5;
                }

                if (!u_str_c_s.startsWith(u_str_a_s)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c_s);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_s);
                }
            } catch (Exception e) {
                u_z_h_s = false;
            }

            um_a_66();
        } catch (Exception e2) {
            u_z_h_s = false;
            return;
        }

        String[] strings2 = strings;
        int var8 = (strings.length - 1 > 0 ? strings2.length - 1 : 0) + 4;
        u_i_q_s = ++var8;
        int var9 = u_i_C_s = (
                u_i_B_s = (
                        u_i_A_s = (
                                u_i_z_s = (
                                        u_i_y_s = (
                                                u_i_x_s = (u_i_w_s = (u_i_v_s = (u_i_u_s = (u_i_t_s = (u_i_s_s = (u_i_r_s = var8 + 1) + 1) + 1) + 1) + 1) + 1)
                                                    + 1
                                            )
                                            + 1
                                    )
                                    + 1
                            )
                            + 1
                    )
                    + 1
            )
            + 1;
        if (u_astr_c_s.length > 1) {
            u_i_E_s = (u_i_D_s = var9 + 1) + (u_astr_c_s.length - 1);
        } else {
            u_i_E_s = var9 + 1;
        }

        int var10 = u_i_E_s;
        if (u_astr_d_s.length > 1) {
            u_i_G_s = (u_i_F_s = var10 + 1) + (u_astr_d_s.length - 1);
        } else {
            u_i_G_s = var10 + 1;
        }

        int var11 = u_i_G_s;
        u_i_I_s = (u_i_H_s = u_i_G_s + 1) + 1;
        u_aimage_d = new Image[u_i_U_s = strings.length];
        u_i_V_s = u_i_U_s + 1 + 1 + 1 + 1 + (u_az_a_s[0] ? 1 : 0);

        for (int var12 = 0; var12 < u_az_a_s.length; var12++) {
            if (u_az_a_s[var12]) {
                u_ai_a_s[var12] = ++u_i_k_s;
            } else {
                u_ai_a_s[var12] = --u_i_j_s;
            }
        }

        u_i_i_s = ++u_i_k_s;
        u_astr_g = new String[u_i_V_s];
        u_az_b_s = new boolean[u_i_V_s];
        u_ai_e_s = new int[u_i_V_s];

        for (int var13 = 0; var13 < u_az_b_s.length; var13++) {
            u_az_b_s[var13] = false;
        }

        u_i_p_s = (u_i_o_s = (u_i_n_s = (u_i_m_s = (u_i_l_s = u_i_U_s) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a_s = new int[3][];
        u_aai_b_s = new int[3][];
        u_ai_d_s = new int[3];

        try {
            String text = "URL-TEMPLATE-GAME";
            u_str_e_s = u_mIDlet_a_s.getAppProperty(text).trim();
            u_z_c_s = true;
            if (u_str_e_s.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_s = true;
            }
        } catch (Exception e3) {
        }

        for (int var16 = 0; var16 < u_i_U_s; var16++) {
            registerPage(var16, strings[var16], 7, "IGP-PROMOS", u_str_e_s);
        }

        try {
            String text2 = "URL-OPERATOR";
            String text3;
            if (isValueUsable(text3 = u_mIDlet_a_s.getAppProperty(text2).trim(), 7)) {
                u_str_j_s = text3;
            }

            text2 = "URL-PT";
            u_str_h_s = u_mIDlet_a_s.getAppProperty(text2);
        } catch (Exception e4) {
        }

        if (!u_az_a_s[0]) {
            if (u_z_c_s) {
                if (isValueUsable(u_str_j_s, 7)) {
                    registerPage(u_i_U_s, "PROMO", 7, "IGP-CATEGORIES", u_str_j_s + (u_z_b_s ? "&ctg=XXXX" : ""));
                }
            } else {
                String text4 = "URL-PROMO";
                String text5;
                if ((text5 = u_mIDlet_a_s.getAppProperty(text4)) != null) {
                    text4 = "URL-PROMO";
                    if (isValueUsable(u_mIDlet_a_s.getAppProperty(text4), 7)) {
                        u_astr_g[u_i_l_s] = text5;
                        u_az_b_s[u_i_l_s] = true;
                        u_ai_e_s[u_i_l_s] = 5;
                    }
                }
            }
        }

        registerItemList(0, u_astr_c_s, u_i_E_s, "IGP-WN");
        registerItemList(1, u_astr_d_s, u_i_G_s, "IGP-BS");
        if (!u_az_a_s[0]) {
            if (u_z_c_s) {
                String text6 = "IGP-CATEGORIES";
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(text6), "OP", u_str_j_s), 7)) {
                    if (isValueUsable(u_str_j_s, 7)) {
                        u_az_b_s[u_i_o_s] = true;
                    }

                    u_astr_g[u_i_o_s] = u_str_j_s;
                }
            } else if (isValueUsable(u_str_j_s, 7)) {
                u_astr_g[u_i_o_s] = u_str_j_s;
                u_az_b_s[u_i_o_s] = true;
            }

            if (u_az_b_s[u_i_o_s] && u_z_b_s) {
                u_astr_g[u_i_o_s] = u_astr_g[u_i_o_s] + "&ctg=CCTL";
            }
        }

        if (u_az_a_s[0]) {
            try {
                if (isValueUsable(u_str_j_s, 7)) {
                    u_astr_g[u_i_p_s] = u_str_j_s;
                    u_az_b_s[u_i_p_s] = true;
                }
            } catch (Exception e5) {
            }
        }

        if ((u_i_an_s = countAvailablePages()) > 0) {
            u_z_h_s = true;
        }

        new StringBuffer().append("isAvailable = ").append(u_z_h_s);
    }

    public static boolean um_a_67() {
        return (u_z_h_s && countAvailablePages() > 0 ? 0 : -1) != -1;
    }

    public static void um_a_150(String text, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(text).append(", appLanguage = ").append(0).append(" (").append(u_astr_b_s[0]).append(")");
        u_z_n_s = false;
        byte var2 = 0;
        text = text;
        if (var2 >= 0 && var2 < u_astr_b_s.length) {
            u_i_av_s = var2 <= u_astr_b_s.length ? var2 : 0;
            u_str_i_s = text;
            u_i_ab_s = -1;
            u_i_X_s = 0;
            u_i_aa_s = -1;
            u_i_Z_s = 0;
            u_i_ag_s = 0;
            u_i_ah_s = 0;
            u_ai_c_s = new int[10];
            u_z_g_s = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a_s = 0;
            u_b_b_s = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac_s = 4 + u_i_V_s;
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

        u_i_Z_s = findFirstAvailablePage();
        if (u_z_f_s) {
            u_canvas_a.setCommandListener(u_os_a);
        }
    }

    private static int countAvailablePages() {
        int var0 = 0;

        for (int var1 = 0; var1 < u_az_b_s.length; var1++) {
            if (u_az_b_s[var1]) {
                var0++;
            }
        }

        return var0;
    }

    private static int findFirstAvailablePage() {
        for (int var0 = 0; var0 < u_az_b_s.length; var0++) {
            if (u_az_b_s[var0]) {
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
        if (u_str_h_s != null) {
            int var0;
            if ((var0 = u_str_h_s.length()) <= 0) {
                u_str_h_s = null;
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String text = "";
                u_str_h_s = u_str_h_s.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = u_str_h_s.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        text = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h_s.charAt(var7 + 1) == 'n' || u_str_h_s.charAt(var7 + 1) == 'N')) {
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
                        var3 += getGlyphField(var8, u_i_P_s);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_aw_s) {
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

                u_str_h_s = text;
            }
        }
    }

    private static void loadStep(int var0) {
        byte[] bytes = null;
        u_i_L_s = 0;
        switch (var0) {
            case -1:
                u_aimage_b_s = new Image[u_i_J_s];
                u_aimage_c_s = new Image[u_i_V_s];
                (u_aaimage_a_s = new Image[3][])[0] = new Image[u_astr_c_s.length];
                u_aaimage_a_s[1] = new Image[u_astr_d_s.length];
                u_aaimage_a_s[2] = new Image[u_astr_e_s.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < u_i_av_s; var2++) {
                    var0 = readU16(bytes);
                    u_i_L_s += var0;
                }

                readU16(bytes);
                u_astr_f = new String[var0 = readU16(bytes)];
                byte[] bytes2 = new byte[var0];
                System.arraycopy(bytes, u_i_L_s, bytes2, 0, var0);
                u_i_L_s += var0;
                readU16(bytes);
                int var4;
                u_as_a_s = new short[var4 = bytes[u_i_L_s++] & 0xFF | (bytes[u_i_L_s++] & 255) << 8];

                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a_s[var5] = (short)((bytes[u_i_L_s++] & 255) + ((bytes[u_i_L_s++] & 255) << 8));
                }

                u_as_a_s[var4 - 1] = (short)var0;

                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a_s[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a_s[var6] & '\uffff') - var0) != 0) {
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

                if (u_z_f_s) {
                    u_command_a = new Command(getText(u_i_w_s), 4, 1);
                    u_command_b = new Command(getText(u_i_x_s), 2, 1);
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
                u_aimage_a_s = new Image[3];
                byte[] bytes3 = new byte[(bytes = readDataEntry(var0)).length];
                System.arraycopy(bytes, 0, bytes3, 0, bytes.length);
                var0 = readU16(bytes);
                u_i_L_s = 0;
                u_aimage_a_s[0] = readImage(bytes);
                u_aimage_a_s[1] = recolorPngPalette(bytes3, 2, var0, 1, 46319);
                u_aimage_a_s[2] = recolorPngPalette(bytes3, 2, var0, 1, 16711680);
                int var13 = readU16(bytes);
                u_ab_a_s = new byte[(readU16(bytes) + 1) * (4 + u_i_aD_s)];
                int var14 = var13 / (6 + u_i_aD_s);

                for (int var15 = 0; var15 < var14; var15++) {
                    var0 = readU16(bytes) * (4 + u_i_aD_s);
                    System.arraycopy(bytes, u_i_L_s, u_ab_a_s, var0, 4 + u_i_aD_s);
                    u_i_L_s = u_i_L_s + 4 + u_i_aD_s;
                }

                u_i_h_s = (u_i_M_s = u_ab_a_s[32 * (4 + u_i_aD_s) + u_i_Q_s]) == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var16 = 0; var16 < u_i_J_s; var16++) {
                    if (var16 != 13 && var16 != 12) {
                        u_aimage_b_s[var16] = readImage(bytes);
                    }
                }

                return;
            case 4:
                for (int var17 = 0; var17 < u_i_U_s; var17++) {
                    u_aimage_c_s[var17] = readImage(readDataEntry(var0));
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                int length = bytes4.length;
                byte var20 = 0;
                u_aimage_c_s[u_i_l_s] = Image.createImage(bytes4, var20, length);

                for (int var21 = 0; var21 < u_i_av_s; var21++) {
                    readImage(bytes);
                }

                u_image_a_s = readImage(bytes);
                return;
            case 6:
            case 7:
                int var22 = (var0 == 6 ? u_astr_c_s.length : u_astr_d_s.length) - 1;
                int var23 = var0 == 6 ? 0 : 1;
                bytes = readDataEntry(var0);

                int var24;
                for (var24 = 0; var24 < var22; var24++) {
                    u_aaimage_a_s[var23][var24] = readImage(bytes);
                }

                u_aaimage_a_s[var23][var24] = u_aimage_b_s[11];
                u_aimage_c_s[var0 == 6 ? u_i_m_s : u_i_n_s] = u_aimage_b_s[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                u_aimage_c_s[u_i_o_s] = readImage(bytes);
                if ((u_astr_b_s[u_i_av_s].equals("JP") || u_astr_b_s[u_i_av_s].equals("DOCOMO")) && u_image_b_s == null) {
                    u_image_b_s = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a_s[0]) {
                    bytes = readDataEntry(var0);
                    u_aimage_c_s[u_i_p_s] = readImage(bytes);
                    return;
                }

                if (var0 == u_i_i_s) {
                    um_a_66();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < u_aaimage_a_s.length; var1++) {
            if (u_aaimage_a_s[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_s[var1].length; var2++) {
                    u_aaimage_a_s[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < u_aimage_c_s.length; var3++) {
            u_aimage_c_s[var3] = null;
        }

        u_image_a_s = null;
        u_image_b_s = null;
        if (var0) {
            um_a_66();
            u_ab_a_s = null;
            u_aimage_a_s = null;

            for (int var4 = 0; var4 < u_i_J_s; var4++) {
                u_aimage_b_s[var4] = null;
            }

            u_aimage_b_s = null;
            u_as_a_s = null;
            u_astr_f = null;
            u_ai_c_s = null;
            u_str_i_s = null;
            u_aimage_c_s = null;
            u_aaimage_a_s = null;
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

    public static void um_a_182(boolean var0) {
        if (!var0) {
            if (u_i_X_s == 5) {
                u_i_X_s = u_i_aa_s;
                u_i_ab_s = -1;
            }
        } else {
            if (u_i_X_s == 0 || u_i_X_s == 2) {
                u_i_aa_s = u_i_X_s;
                u_i_X_s = 5;
            }
        }
    }

    public static boolean um_a_75(int var0) {
        if (!u_z_h_s) {
            return true;
        }

        u_i_Y_s = var0;
        switch (u_i_X_s) {
            case 0:
                if (u_i_ab_s >= u_i_ac_s) {
                    um_e_292();
                    u_i_X_s = 1;
                    um_d_273();
                } else {
                    loadStep(u_i_ab_s);
                }

                u_i_ab_s++;
                break;
            case 1:
                switch (u_i_Y_s) {
                    case 21:
                        if (u_z_k_s && u_i_ah_s > 0 && --u_i_ah_s - u_i_ag_s < 0) {
                            u_i_ag_s--;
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
                        if (u_i_an_s <= 1) {
                            return false;
                        }

                        if (u_i_Z_s == 0) {
                            u_i_Z_s = u_i_V_s - 1;
                        } else {
                            u_i_Z_s--;
                        }

                        while (!u_az_b_s[u_i_Z_s]) {
                            if (u_i_Z_s == 0) {
                                u_i_Z_s = u_i_V_s - 1;
                            } else {
                                u_i_Z_s--;
                            }
                        }

                        u_z_d_s = true;
                    case 24:
                        if (u_i_an_s > 1) {
                            if (!u_z_d_s) {
                                if (u_i_Z_s == u_i_V_s - 1) {
                                    u_i_Z_s = 0;
                                } else {
                                    u_i_Z_s++;
                                }

                                while (!u_az_b_s[u_i_Z_s]) {
                                    if (u_i_Z_s == u_i_V_s - 1) {
                                        u_i_Z_s = 0;
                                    } else {
                                        u_i_Z_s++;
                                    }
                                }

                                u_z_e_s = true;
                            }

                            u_i_ag_s = 0;
                            u_i_ah_s = 0;
                            um_d_273();
                        }

                        return false;
                    case 25:
                    case 27:
                        u_i_X_s = 6;
                        return false;
                    case 26:
                        u_i_X_s = 4;
                        return false;
                    case 32:
                        if (u_z_k_s && u_i_ah_s < u_i_ae_s - 1 && ++u_i_ah_s - u_i_ag_s >= u_i_af_s) {
                            u_i_ag_s++;
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                var0 = u_i_Z_s;
                loadStep(
                    u_i_ab_s = u_ai_e_s[var0] == 4
                        ? u_ai_e_s[var0]
                        : (var0 == u_i_l_s ? 5 : (var0 == u_i_m_s ? 6 : (var0 == u_i_n_s ? 7 : (var0 == u_i_o_s ? 8 : (var0 == u_i_p_s ? u_ai_a_s[0] : -1)))))
                );
                um_e_292();
                u_i_X_s = 1;
                break;
            case 3:
                switch (u_i_Y_s) {
                    case 25:
                        u_str_g_s = null;
                        return false;
                    case 26:
                        u_i_X_s = 1;
                        u_str_f_s = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (u_z_f_s) {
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

                u_z_g_s = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = u_astr_g[u_i_Z_s];
                if (u_z_k_s) {
                    text = u_aastr_a[u_i_ad_s][u_i_ah_s];
                }

                if (text != null && text.length() > 0) {
                    if (u_z_b_s) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + u_astr_b_s[u_i_av_s];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + u_astr_b_s[u_i_av_s] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    u_str_g_s = text;
                }
        }

        return false;
    }

    private static void um_d_273() {
        u_i_ap_s = u_i_Z_s;
        u_i_ah_s = 0;
        u_i_ae_s = 0;
        u_i_ag_s = 0;
        u_z_k_s = false;
        u_z_j_s = u_astr_g[u_i_Z_s] != null && u_astr_g[u_i_Z_s].length() > 0 && u_astr_g[u_i_Z_s].compareTo("DEL") != 0;
        if (u_i_Z_s == u_i_m_s) {
            u_i_ad_s = 0;
            u_z_k_s = true;
            u_z_j_s = false;
        }

        if (u_i_Z_s == u_i_n_s) {
            u_i_ad_s = 1;
            u_z_k_s = true;
            u_z_j_s = false;
        }

        if (u_i_Z_s == u_i_o_s || u_i_Z_s == u_i_p_s) {
            u_z_j_s = true;
        }

        u_i_aq_s = u_i_s_s;
        if (u_ai_e_s[u_i_Z_s] == 4) {
            u_i_aq_s = u_i_t_s;
        }

        if (u_z_k_s) {
            u_i_ae_s = u_ai_d_s[u_i_ad_s];
        }
    }

    public static void um_a_162(Graphics g) {
        if (u_z_h_s) {
            Graphics g2 = g;
            setClipClamped(g, 0, 0, u_i_aw_s, u_i_ax_s);
            setClipClamped(g2, 0, 0, u_i_aw_s, u_i_ax_s);
            switch (u_i_X_s) {
                case 0:
                    g.setColor(0);
                    g.fillRect(0, 0, u_i_aw_s, u_i_ax_s);
                    int var2 = u_i_aw_s * 3 / 4;
                    int var3 = u_i_ac_s;
                    int var4 = u_i_ab_s;
                    int var5 = var2;
                    int var6 = u_i_az_s;
                    Graphics g3 = g;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw_s - var5) / 2;
                    g3.setColor(16777215);
                    g3.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    g3.setColor(16711680);
                    g3.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i_s != null && !u_str_i_s.trim().equals("")) {
                        g.setColor(16777215);
                        g.setFont(u_font_a);
                        g.drawString(u_str_i_s, u_i_ay_s, u_i_az_s - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_248(g2);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics g4 = g;
                        if (u_z_j_s) {
                            g4.setColor(u_i_b_s);
                            if (u_az_a_s[0]) {
                                g4.setColor(16744192);
                            }

                            u_i_R_s = 0;
                            g4.fillRect(u_i_at_s, u_i_au_s, u_i_ar_s, u_i_as_s + 1);
                            um_a_118(u_i_aq_s, g4, u_i_ay_s, u_i_au_s + (u_i_as_s >> 1), 3);
                        }

                        return;
                    }
                    break;
                case 2:
                    int height = u_font_a.getHeight();
                    g.setColor(255);
                    g.fillRect(0, u_i_az_s - height - 5, u_i_aw_s, height << 1);
                    int var12 = u_i_R_s;
                    u_i_R_s = 0;
                    um_a_118(u_i_I_s, g, u_i_ay_s, u_i_az_s - height, 65);
                    u_i_R_s = var12;
                    return;
                case 3:
                    um_b_248(g2);
                    int var13 = u_i_ax_s * 40 / 100;
                    int var14 = u_i_aw_s;
                    int var15 = u_i_ax_s - (var13 << 1);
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
                    g.drawRect(0, var13, var14 - 1, u_i_ax_s - (var13 << 1) - 1);
                    g.drawRect(1, var13 + 1, var14 - 3, u_i_ax_s - (var13 << 1) - 3);
                    um_a_118(u_i_C_s, g, u_i_ay_s, u_i_az_s, 3);
                    um_c_269(g);
                case 4:
                default:
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void um_b_248(Graphics g) {
        u_z_a_s = true;
        um_a_118(u_i_aq_s, null, 0, 0, 3);
        int glyphField = getGlyphField(32, u_i_P_s) / 2;
        int glyphField2 = getGlyphField(32, u_i_Q_s) / 3;
        u_i_ar_s = u_i_T_s + glyphField;
        u_i_as_s = u_i_S_s + glyphField2;
        if ((u_i_S_s + u_i_as_s) % 2 != 0) {
            u_i_as_s++;
        }

        u_i_at_s = u_i_ay_s - u_i_ar_s / 2;
        if (u_ai_e_s[u_i_Z_s] == 4 || u_i_Z_s == u_i_p_s) {
            u_i_au_s = u_i_f_s - u_i_as_s / 2;
        } else if (u_i_Z_s == u_i_l_s || u_i_Z_s == u_i_o_s) {
            u_i_au_s = u_i_g_s - u_i_as_s / 2;
        }

        if (u_az_a_s[0] && u_i_Z_s == u_i_p_s) {
            u_i_au_s = u_i_ax_s * 80 / 100;
        }

        g.setColor(16777215);
        if (u_az_a_s[0]) {
            g.setColor(0);
        }

        g.fillRect(0, 0, u_i_aw_s, u_i_ax_s);
        if (u_z_k_s) {
            Graphics g2 = g;
            glyphField2 = u_i_e_s;
            if (u_i_ax_s > 128) {
                drawImage(g2, u_aimage_c_s[u_i_Z_s], u_i_ay_s, u_i_e_s, 17);
                glyphField2 += u_aimage_c_s[u_i_Z_s].getHeight();
            }

            int var4 = glyphField2;
            u_i_R_s = 2;
            um_a_118(u_i_ap_s, g2, u_i_ay_s, var4, 17);
            int var5 = Math.max(2 * u_i_M_s, u_aaimage_a_s[u_i_ad_s][u_aai_a_s[u_i_ad_s][0]].getHeight());
            u_z_a_s = true;
            um_a_118(u_i_ap_s, null, 0, 0, 0);
            int var6 = var4 + u_i_S_s;
            var4 = glyphField2 = u_i_ax_s * 7 / 100;
            int var7 = u_i_ax_s / 2 - var6 << 1;
            int var8 = u_i_ax_s - u_aimage_b_s[8].getHeight() - 2 - var6;
            u_i_af_s = u_i_ae_s;
            if (var7 / var5 >= u_i_ae_s) {
                var6 = var6 + var7 / 2 - u_i_af_s * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ae_s) {
                    u_i_af_s = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_af_s * var5 / 2;
            }

            var8 = var6;
            if (u_i_af_s < u_i_ae_s) {
                var7 = 16777215;
                if (u_i_ag_s > 0) {
                    um_a_167(g2, u_i_ay_s, var8 - var4, glyphField2, var7, true, false);
                }

                if (u_i_ag_s + u_i_af_s < u_i_ae_s) {
                    um_a_167(g2, u_i_ay_s, var8 + u_i_af_s * var5 + var4, glyphField2, var7, true, true);
                }
            }

            var8 = var6 + var5 / 2 + 1;
            u_i_al_s = u_i_aw_s - 3 * u_aimage_b_s[5].getWidth();
            if (u_i_aw_s > u_i_ax_s) {
                u_i_al_s = u_i_al_s - u_aimage_b_s[5].getWidth() / 2;
            }

            u_i_aj_s = (u_i_aw_s >> 1) - (u_i_al_s >> 1);
            var7 = u_i_aw_s / 100;
            var4 = (glyphField2 = u_i_aj_s + var7) + u_aaimage_a_s[u_i_ad_s][0].getWidth() + var7;

            for (int var9 = u_i_ag_s; var9 < u_i_ag_s + u_i_af_s; var9++) {
                int var10 = u_aai_a_s[u_i_ad_s][var9];
                drawImage(g2, u_aaimage_a_s[u_i_ad_s][var10], glyphField2, var8, 6);
                if (u_i_ad_s == 2 || var10 == u_aai_b_s[u_i_ad_s].length - 1) {
                    u_i_R_s = 2;
                }

                drawBitmapText(getText(u_aai_b_s[u_i_ad_s][var10]), g2, var4, var8, 6);
                var8 += var5;
            }

            u_i_ai_s = u_i_ah_s - u_i_ag_s;
            u_i_ak_s = var6 + var5 * u_i_ai_s;
            u_i_am_s = var5;
            g2.setColor(16545540);
            g2.drawRect(u_i_aj_s, u_i_ak_s, u_i_al_s, u_i_am_s);
        } else if (u_i_Z_s == u_i_p_s) {
            int var11 = u_i_aw_s / 2;
            glyphField = (u_i_ax_s << 3) / 100;
            drawImage(g, u_aimage_c_s[u_i_p_s], var11, glyphField, 17);
            u_z_a_s = true;
            um_a_118(u_i_q_s, null, 0, 0, 0);
            u_aimage_c_s[u_i_Z_s].getHeight();
            if (u_az_a_s[0]) {
                u_i_R_s = 0;
            }

            drawString(getText(u_i_r_s), g, u_i_aw_s - (u_aimage_b_s[4].getWidth() + 8 << 1), u_i_aw_s / 2, u_i_ax_s * 60 / 100, 3);
        } else if (u_i_Z_s == u_i_l_s) {
            boolean var12 = u_i_ax_s >= 128;
            boolean var13 = u_str_h_s != null && u_str_h_s.length() > 0;
            glyphField2 = var12 ? u_aimage_b_s[10].getHeight() : 0;
            int var14 = u_i_e_s + glyphField2 * 3 / 5;
            if (u_aimage_c_s[u_i_l_s].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(u_i_ay_s + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c_s[u_i_l_s].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(u_i_ay_s + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c_s[u_i_l_s].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(u_i_ay_s + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c_s[u_i_l_s].getHeight();
            drawImage(g, u_aimage_c_s[u_i_l_s], u_i_ay_s, var14, 33);
            drawImage(g, u_image_a_s, u_i_ay_s + (u_aimage_c_s[u_i_l_s].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(g, u_aimage_b_s[10], u_i_ay_s, u_i_e_s, 17);
            }

            if (var13) {
                u_i_R_s = 2;
                int var15 = u_i_au_s - var14;
                byte var16 = 3;
                if (u_i_M_s << 1 > var15) {
                    var14 += u_i_M_s / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h_s, g, u_i_aw_s, u_i_ay_s, var14, var16);
            }
        } else if (u_i_Z_s == u_i_o_s) {
            boolean var17 = u_i_ax_s >= 128;
            glyphField = u_aimage_c_s[u_i_Z_s].getWidth() * 70 / 100;
            glyphField2 = u_aimage_c_s[u_i_Z_s].getHeight() >> 1;
            int var18 = (u_i_aw_s >> 1) - (glyphField >> 1);
            int var19 = (u_i_ax_s >> 1) - (glyphField2 >> 1);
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
            if (var26 + var24 > u_i_ax_s) {
                var24 = u_i_ax_s - var26;
            }

            if (glyphField2 + var25 > u_i_aw_s) {
                var25 = u_i_aw_s - glyphField2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                g3.setColor(var29, var30, var31);
                g3.drawLine(glyphField2, var28, glyphField2 + var25, var28);
            }

            int var32 = u_i_ax_s / 2;
            drawImage(g, u_aimage_c_s[u_i_Z_s], u_i_ay_s, var32, 3);
            if (var17) {
                drawImage(g, u_aimage_b_s[10], u_i_ay_s, u_i_e_s, 17);
            }

            if (u_image_b_s == null) {
                u_z_a_s = true;
                drawString(getText(u_i_ap_s), null, 0, 0, 0, 0);
                var32 -= u_i_S_s / 2;
                glyphField = u_i_R_s;
                u_i_R_s = 0;
                drawString(getText(u_i_ap_s), g, u_aimage_c_s[u_i_Z_s].getWidth() / 2, u_i_ay_s, var32, 17);
                u_i_R_s = glyphField;
            } else {
                drawImage(g, u_image_b_s, u_i_ay_s, u_i_ax_s / 2, 3);
            }
        } else {
            u_z_a_s = true;
            drawString(getText(u_i_ap_s), g, 0, 0, 0, 0);
            int var33 = u_aimage_c_s[u_i_Z_s].getHeight();
            glyphField = 0;
            glyphField2 = 0;
            boolean var34 = false;
            if (u_i_T_s > u_i_aw_s - (u_aimage_b_s[9].getWidth() << 1)) {
                glyphField = u_aimage_b_s[9].getHeight();
            }

            int var35 = var33 + u_i_S_s + glyphField;
            int var36 = Math.max(0, u_i_ax_s - var35);
            int var37 = u_i_aw_s <= 176 ? 2 : 0;
            if (u_i_S_s > (u_i_M_s << 1) + var37 && var36 / 3 > (u_i_M_s + var37) / 2) {
                var35 = var33 + (u_i_M_s << 1) + glyphField;
                var36 = Math.max(0, u_i_ax_s - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (glyphField > 0) {
                glyphField = u_i_ax_s - u_aimage_b_s[9].getHeight();
                var35 = var33 + u_i_S_s;
                var36 = Math.max(0, u_i_ax_s - var35);
                if (u_i_S_s > (u_i_M_s << 1) + var37 && var36 / 3 > u_i_S_s - (u_i_M_s + var37 << 1)) {
                    var35 = var33 + (u_i_M_s << 1);
                    var36 = Math.max(0, u_i_ax_s - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S_s + u_aimage_c_s[u_i_Z_s].getHeight() < glyphField) {
                    var38 = var33;
                }
            }

            glyphField = var38;
            var33 = var38;
            drawImage(g, u_aimage_c_s[u_i_Z_s], u_i_ay_s, var33, 17);
            glyphField += var38 + u_aimage_c_s[u_i_Z_s].getHeight();
            if (u_az_a_s[0]) {
                u_i_R_s = 0;
            }

            if (var34) {
                glyphField2 = -(u_i_M_s / 2);
            }

            drawString(getText(u_i_ap_s), g, 0, u_i_ay_s, glyphField + glyphField2, 17);
        }

        um_c_269(g);
        if (u_i_an_s > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            byte var42 = 1;
            byte var43 = 3;
            if (u_z_d_s) {
                var40 = 4;
                var42 = 0;
                u_i_W_s++;
            }

            if (u_z_e_s) {
                var41 = 6;
                var43 = 2;
                u_i_W_s++;
            }

            int var44;
            int var45 = (var44 = var39 + 1 + u_aimage_b_s[var40].getWidth()) - u_aimage_b_s[var40].getWidth() * 20 / 100;
            drawImage(g, u_aimage_b_s[var40], var44, u_i_az_s, 10);
            drawImage(g, u_aimage_b_s[var42], var45, u_i_az_s, 10);
            drawImage(g, u_aimage_b_s[var41], u_i_aw_s - var44, u_i_az_s, 6);
            drawImage(g, u_aimage_b_s[var43], u_i_aw_s - var45, u_i_az_s, 6);
            if (u_i_W_s > 4) {
                u_z_d_s = false;
                u_z_e_s = false;
                u_i_W_s = 0;
            }
        }
    }

    private static void um_a_167(Graphics g, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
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

    private static void um_c_269(Graphics g) {
        int var1 = u_i_ax_s - 2;
        int var2 = u_i_c_s;
        int var3 = u_i_aw_s - u_i_d_s;
        if (!u_z_f_s) {
            if (((u_b_a_s = (byte)((u_b_a_s = (byte)(u_b_a_s | 1)) | 2)) & 1) != 0) {
                drawImage(g, u_aimage_b_s[9], var2, var1, 36);
            }

            if ((u_b_a_s & 2) != 0) {
                drawImage(g, u_aimage_b_s[8], var3, var1, 40);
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
        var3 = Math.min(var3, u_i_aw_s);
        var4 = Math.min(var4, u_i_ax_s);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
        while (u_z_g_s) {
            try {
                if (u_str_g_s != null) {
                    if ((u_str_d_s = u_str_g_s) != null && u_str_d_s.length() > 0) {
                        String text = u_str_d_s;
                        u_str_d_s = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(text);

                        try {
                            String text2 = text;
                            u_mIDlet_a_s.platformRequest(text2);
                            Thread.sleep(200L);
                        } catch (Exception e) {
                        }

                        u_i_X_s = 1;
                        u_mIDlet_a_s.notifyDestroyed();
                    }

                    u_str_g_s = null;
                }

                Thread.sleep(1000L);
            } catch (Exception e2) {
            }
        }
    }

    public final void commandAction(Command command, Displayable var1) {
        if (u_z_f_s) {
            if (command == u_command_a) {
                um_a_75(25);
                return;
            }

            if (command == u_command_b) {
                um_a_75(26);
            }
        }
    }

    private static InputStream openResource(String text) {
        return "a".getClass().getResourceAsStream(text);
    }

    private static void um_e_292() {
        int var0 = u_i_aw_s;

        try {
            int var1 = u_i_aw_s - 3 * u_aimage_b_s[5].getWidth();
            if (u_i_aw_s > u_i_ax_s) {
                var1 -= u_aimage_b_s[5].getWidth() / 2;
            }

            int var2 = (u_i_aw_s >> 1) - (var1 >> 1);
            int var3 = u_i_aw_s / 100;
            int var4;
            var3 = (var4 = var2 + var3) + u_aaimage_a_s[u_i_ad_s][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception e) {
        }

        try {
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
                    && (var6 == u_i_s_s || var6 == u_i_u_s || var6 == u_i_y_s || var6 < u_i_q_s || var6 >= u_i_D_s && var6 < u_i_F_s + u_astr_d_s.length)
                    )
                 {
                    int var7;
                    int var8;
                    label160: {
                        var7 = u_i_aw_s;
                        var8 = 3;
                        int var9;
                        if ((u_astr_c_s.length <= 1 || var6 < u_i_D_s || var6 >= u_i_D_s + u_astr_c_s.length)
                            && (u_astr_d_s.length <= 1 || var6 < u_i_F_s || var6 >= u_i_F_s + u_astr_d_s.length)) {
                            if (var6 != u_i_s_s && var6 != u_i_u_s && var6 != u_i_y_s) {
                                if (var6 != u_i_q_s - 1) {
                                    break label160;
                                }

                                var9 = u_aimage_c_s[u_i_o_s] != null ? u_aimage_c_s[u_i_o_s].getWidth() >> 1 : u_i_aw_s;
                            } else {
                                var8 = 2;
                                var9 = u_i_aw_s - (u_aimage_b_s[9].getWidth() << 1) - 8;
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

                    if (u_astr_b_s[u_i_av_s].equals("ZH-TW") && text5.indexOf(124) == -1 && text5.indexOf(32) == -1 && text5.length() > 5) {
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
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_s));
                int var11 = var6;
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), u_i_P_s) > var1) {
                    var6 = var11;
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
                    var4 = 0;
                }

                if (var4 > var1) {
                    var7 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_s))) {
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

                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var10, u_i_P_s));
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var4 > var1) {
                    var7 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_s))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var9 = --var6;
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '\n') {
                u_as_b_s[var5++] = (short)var9;
                u_as_b_s[var5++] = var4;
                var4 = 0;
                var8 = 0;
            } else {
                int glyphField = getGlyphField(var10, u_i_P_s) + u_i_h_s;
                var8 = (short)(var8 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var7) {
                    var7 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_s))) {
                        i3--;
                    }

                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)(var4 - var8);
                    var4 = 0;
                    var9 = var6;
                }
            }
        }

        if (var4 != 0) {
            u_as_b_s[var5++] = (short)var3;
            u_as_b_s[var5++] = var4;
        }

        u_as_b_s[0] = (short)(var5 / 2);
        return u_as_b_s;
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
