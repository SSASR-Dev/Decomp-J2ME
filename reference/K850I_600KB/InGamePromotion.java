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
    private static String u_str_a_h = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a_h;
    private static String u_str_c = "";
    private static int u_i_a_h = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b_h = 13568256;
    private static int u_i_c_h = 2;
    private static int u_i_d_h = 2;
    private static int u_i_e_h;
    private static int u_i_f_h;
    private static int u_i_g_h;
    private static int u_i_h_h = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a_h = new int[1];
    private static int u_i_i_h;
    private static int u_i_j_h = -1;
    private static int u_i_k_h = 8;
    private static int u_i_l_h;
    private static int u_i_m_h;
    private static int u_i_n_h;
    private static int u_i_o_h;
    private static int u_i_p_h;
    private static int u_i_q_h;
    private static int u_i_r_h;
    private static int u_i_s_h;
    private static int u_i_t_h;
    private static int u_i_u_h;
    private static int u_i_v_h;
    private static int u_i_w_h;
    private static int u_i_x_h;
    private static int u_i_y_h;
    private static int u_i_z_h;
    private static int u_i_A_h;
    private static int u_i_B_h;
    private static int u_i_C_h;
    private static int u_i_D_h;
    private static int u_i_E_h;
    private static int u_i_F_h;
    private static int u_i_G_h;
    private static int u_i_H_h;
    private static int u_i_I_h;
    private static int u_i_J_h = 14;
    private static int u_i_K_h;
    private static int[] u_ai_b_h;
    private static byte[][] u_aab_a;
    private static int u_i_L_h;
    private static byte[] u_ab_a_h;
    private static int u_i_M_h;
    private static int u_i_N_h = 0;
    private static int u_i_O_h = 1;
    private static int u_i_P_h = 2;
    private static int u_i_Q_h = 3;
    private static Image[] u_aimage_a;
    private static int u_i_R_h;
    private static int[] u_ai_c_h;
    private static int u_i_S_h;
    private static int u_i_T_h;
    private static boolean u_z_a_h;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b_h;
    private static boolean u_z_c_h;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_U_h;
    private static int u_i_V_h;
    private static String[] u_astr_f;
    private static short[] u_as_a_h;
    private static int u_i_W_h;
    private static boolean u_z_d_h;
    private static boolean u_z_e_h;
    private static MIDlet u_mIDlet_a;
    private static Canvas u_canvas_a;
    private static String u_str_f;
    private static boolean u_z_f_h = false;
    private static CommandListener u_commandListener_a = null;
    private static InGamePromotion u_oh_a = null;
    private static boolean u_z_g_h = false;
    private static String u_str_g = null;
    private static boolean u_z_h_h = false;
    private static boolean u_z_i_h = false;
    private static int u_i_X_h;
    private static int u_i_Y_h;
    private static int u_i_Z_h;
    private static int u_i_aa_h;
    private static int u_i_ab_h;
    private static int u_i_ac_h;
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
    private static Image[][] u_aaimage_a_h;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a_h;
    private static int[][] u_aai_b;
    private static int[] u_ai_d_h;
    private static int u_i_ad_h;
    private static int u_i_ae_h;
    private static int u_i_af_h;
    private static int u_i_ag_h;
    private static int u_i_ah_h;
    private static int u_i_ai_h;
    private static int u_i_aj_h;
    private static int u_i_ak_h;
    private static int u_i_al_h;
    private static int u_i_am_h;
    private static int u_i_an_h = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e_h;
    private static boolean[] u_az_b;
    private static int u_i_ao_h = 0;
    private static int u_i_ap_h;
    private static boolean u_z_j_h;
    private static byte u_b_a;
    private static byte u_b_b;
    private static boolean u_z_k_h;
    private static int u_i_aq_h;
    private static int u_i_ar_h;
    private static int u_i_as_h;
    private static int u_i_at_h;
    private static int u_i_au_h;
    private static int u_i_av_h;
    private static String u_str_h;
    private static String u_str_i;
    private static String u_str_j = "";
    private static int u_i_aw_h;
    private static int u_i_ax_h;
    private static int u_i_ay_h;
    private static int u_i_az_h;
    private static Command u_command_a;
    private static Command u_command_b;
    private static int u_i_aA_h = 0;
    private static boolean u_z_l_h = false;
    private static boolean u_z_m_h = false;
    private static int u_i_aB_h = -1;
    private static int u_i_aC_h = -1;
    private static Hashtable u_hashtable_a_h = new Hashtable();
    private static boolean u_z_n_h = false;
    private static int u_i_aD_h = 0;
    private static short[] u_as_b_h = new short[50];

    private static boolean openDataTable() {
        um_a_66();

        try {
            InputStream in;
            u_ai_b_h = new int[u_i_K_h = (u_i_K_h = (in = openResource("/dataIGP")).read() & 0xFF) + ((in.read() & 0xFF) << 8)];

            for (int var1 = 0; var1 < u_i_K_h; var1++) {
                u_ai_b_h[var1] = in.read() & 0xFF;
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((in.read() & 0xFF) << 8);
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((in.read() & 0xFF) << 16);
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void um_a_66() {
        u_ai_b_h = null;
        u_aab_a = null;
        u_i_K_h = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_K_h - 1) {
            int var1;
            if ((var1 = u_ai_b_h[var0 + 1] - u_ai_b_h[var0]) == 0) {
                return null;
            }

            byte[] bytes = null;

            try {
                InputStream in;
                (in = openResource("/dataIGP")).skip(2 + 4 * u_i_K_h + u_ai_b_h[var0]);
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
        return (bytes[u_i_L_h++] & 0xFF) + ((bytes[u_i_L_h++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, u_i_L_h, bytes2, 0, var1);
        u_i_L_h += var1;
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
        if (u_i_aD_h != 0) {
            if (var1 != 0 && var1 != u_i_O_h) {
                return u_ab_a_h[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a_h[var0 * 6 + var1] & 255;
            var0 = u_ab_a_h[var0 * 6 + var1 + 1] & 255;
            int var3;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return u_ab_a_h[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void um_a_120(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, u_i_aw_h, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        text = text;
        u_ai_c_h[0] = 0;
        u_i_T_h = 0;
        int var5 = 0;
        int var6 = text.length();
        int var7 = 0;
        if (u_i_aw_h <= 176 && u_ai_e_h[u_i_Z_h] == 4) {
            var7 += 2;
        }

        for (int var8 = 0; var8 < var6; var8++) {
            char var9;
            if ((var9 = text.charAt(var8)) != '\n' || var5 >= 10) {
                if (var9 != '\\' || text.charAt(++var8) != 'N') {
                    if (var9 != 0 && var9 != 1) {
                        u_ai_c_h[var5] = u_ai_c_h[var5] + getGlyphField(var9, u_i_P_h) + u_i_h_h;
                    }
                    continue;
                }
            }

            u_ai_c_h[var5] = u_ai_c_h[var5] - u_i_h_h;
            if (u_ai_c_h[var5] > u_i_T_h) {
                u_i_T_h = u_ai_c_h[var5];
            }

            u_ai_c_h[++var5] = 0;
        }

        u_ai_c_h[var5] = u_ai_c_h[var5] - u_i_h_h;
        if (u_ai_c_h[var5] > u_i_T_h) {
            u_i_T_h = u_ai_c_h[var5];
        }

        u_i_S_h = (var5 + 1) * u_i_M_h + var5 * (var7 + 0);
        if (u_z_a_h) {
            u_z_a_h = false;
        } else {
            var3 += (var7 + 0) * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_S_h;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_S_h >> 1;
            }

            int var10 = var2;
            boolean var11 = true;
            boolean var12 = false;
            setClipClamped(g, 0, 0, u_i_aw_h, u_i_ax_h);

            for (int var13 = 0; var13 < var6; var13++) {
                char var14 = text.charAt(var13);
                if (var11) {
                    var10 = var2;
                    if ((var4 & 8) != 0) {
                        var10 = var2 - u_ai_c_h[var5];
                    } else if ((var4 & 1) != 0) {
                        var10 = var2 - (u_ai_c_h[var5] >> 1);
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
                            var10 -= getGlyphField(var15, u_i_P_h) + u_i_h_h >> 1;
                        }

                        if (var14 == ' ') {
                            var10 += getGlyphField(var14, u_i_P_h) + u_i_h_h >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var10, var3, getGlyphField(var14, u_i_P_h), getGlyphField(var14, u_i_Q_h));
                    Image image = u_aimage_a[u_i_R_h];
                    int glyphField = getGlyphField(var14, 0);
                    int glyphField2 = getGlyphField(var14, u_i_O_h);
                    int glyphField3 = getGlyphField(var14, u_i_P_h);
                    int glyphField4 = getGlyphField(var14, u_i_Q_h);
                    int var21 = var3;
                    int var22 = var10;
                    int var23 = glyphField4;
                    int var24 = glyphField3;
                    int var25 = glyphField2;
                    int var26 = glyphField;
                    Image image2 = image;
                    g.drawRegion(image2, var26, var25, var24, var23, 0, var22, var21, 20);
                    var10 += getGlyphField(var14, u_i_P_h) + u_i_h_h;
                    continue;
                }

                var3 += u_i_M_h + var7 - 1;
                var5++;
                var11 = true;
                var12 = true;
            }

            setClipClamped(g, 0, 0, u_i_aw_h, u_i_ax_h);
            u_i_R_h = 1;
        }
    }

    public static void um_a_178(MIDlet var0, Canvas canvas, int var2, int var3) {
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
        u_i_aw_h = var2;
        u_i_ax_h = var3;
        u_i_ay_h = u_i_aw_h >> 1;
        u_i_az_h = u_i_ax_h >> 1;
        u_i_e_h = u_i_ax_h * 5 / 100;
        u_i_f_h = u_i_ax_h / 2;
        u_i_g_h = u_i_ax_h * 93 / 100;
        if (2 > u_i_aw_h) {
            u_i_c_h = 2;
        }

        if (2 > u_i_aw_h) {
            u_i_d_h = 2;
        }

        if (u_mIDlet_a == null && canvas != null) {
            u_mIDlet_a = var0;
            u_canvas_a = canvas;
            um_b_219();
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
            if (u_z_c_h) {
                String text4 = text2;
                text = resolveTemplateUrl(u_mIDlet_a.getAppProperty(text4), text, text3);
            } else {
                String text5 = "URL-" + text;
                text = u_mIDlet_a.getAppProperty(text5);
            }

            if (isValueUsable(text, 7) && (text.toUpperCase().compareTo("NO") != 0 || text.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = text;
                if (u_az_b[var0] && var0 != u_i_l_h) {
                    u_i_ao_h++;
                    u_ai_e_h[var0] = 4;
                    if (u_z_b_h) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao_h < 10 ? "0" : "") + u_i_ao_h;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        u_aastr_a[var0] = new String[length];
        u_aai_a_h[var0] = new int[length];
        u_aai_b[var0] = new int[length];
        int var5 = 0;
        if (!u_az_a[0]) {
            String text2 = "";
            if (u_z_c_h) {
                try {
                    String text3 = text;
                    text = u_mIDlet_a.getAppProperty(text3);
                    if (var0 != 2) {
                        text2 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b_h) {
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
                        if (!u_z_c_h) {
                            text4 = u_astr_a[var0];
                            text4 = u_mIDlet_a.getAppProperty(text4);
                        } else if (u_str_j.length() > 0) {
                            text4 = "IGP-CATEGORIES";
                            text4 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(text4), strings[var9], u_str_j + (u_z_b_h ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c_h) {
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
                        u_aai_a_h[var0][var5++] = var9;
                        int var11 = var2 - (strings.length - 1) + var9;
                        u_aai_b[var0][var9] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                u_az_b[u_i_m_h + var0] = true;
                u_ai_d_h[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, u_i_L_h, var3);
            u_i_L_h += var3;
        }

        return strings;
    }

    private static void um_b_219() {
        String[] strings;
        try {
            if (!openDataTable()) {
                u_z_h_h = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            u_i_L_h += var2;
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
                if ((u_str_c = new String(bytes, u_i_L_h, var4)).equals("2.1z")) {
                    u_i_aD_h = 2;
                    u_i_O_h = 2;
                    u_i_P_h = 4;
                    u_i_Q_h = 5;
                }

                if (!u_str_c.startsWith(u_str_a_h)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_h);
                }
            } catch (Exception e) {
                u_z_h_h = false;
            }

            um_a_66();
        } catch (Exception e2) {
            u_z_h_h = false;
            return;
        }

        String[] strings2 = strings;
        int var8 = (strings.length - 1 > 0 ? strings2.length - 1 : 0) + 4;
        u_i_q_h = ++var8;
        int var9 = u_i_C_h = (
                u_i_B_h = (
                        u_i_A_h = (
                                u_i_z_h = (
                                        u_i_y_h = (
                                                u_i_x_h = (u_i_w_h = (u_i_v_h = (u_i_u_h = (u_i_t_h = (u_i_s_h = (u_i_r_h = var8 + 1) + 1) + 1) + 1) + 1) + 1)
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
        if (u_astr_c.length > 1) {
            u_i_E_h = (u_i_D_h = var9 + 1) + (u_astr_c.length - 1);
        } else {
            u_i_E_h = var9 + 1;
        }

        int var10 = u_i_E_h;
        if (u_astr_d.length > 1) {
            u_i_G_h = (u_i_F_h = var10 + 1) + (u_astr_d.length - 1);
        } else {
            u_i_G_h = var10 + 1;
        }

        int var11 = u_i_G_h;
        u_i_I_h = (u_i_H_h = u_i_G_h + 1) + 1;
        u_aimage_d = new Image[u_i_U_h = strings.length];
        u_i_V_h = u_i_U_h + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);

        for (int var12 = 0; var12 < u_az_a.length; var12++) {
            if (u_az_a[var12]) {
                u_ai_a_h[var12] = ++u_i_k_h;
            } else {
                u_ai_a_h[var12] = --u_i_j_h;
            }
        }

        u_i_i_h = ++u_i_k_h;
        u_astr_g = new String[u_i_V_h];
        u_az_b = new boolean[u_i_V_h];
        u_ai_e_h = new int[u_i_V_h];

        for (int var13 = 0; var13 < u_az_b.length; var13++) {
            u_az_b[var13] = false;
        }

        u_i_p_h = (u_i_o_h = (u_i_n_h = (u_i_m_h = (u_i_l_h = u_i_U_h) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a_h = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d_h = new int[3];

        try {
            String text = "URL-TEMPLATE-GAME";
            u_str_e = u_mIDlet_a.getAppProperty(text).trim();
            u_z_c_h = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_h = true;
            }
        } catch (Exception e3) {
        }

        for (int var16 = 0; var16 < u_i_U_h; var16++) {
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
            if (u_z_c_h) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U_h, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b_h ? "&ctg=XXXX" : ""));
                }
            } else {
                String text4 = "URL-PROMO";
                String text5;
                if ((text5 = u_mIDlet_a.getAppProperty(text4)) != null) {
                    text4 = "URL-PROMO";
                    if (isValueUsable(u_mIDlet_a.getAppProperty(text4), 7)) {
                        u_astr_g[u_i_l_h] = text5;
                        u_az_b[u_i_l_h] = true;
                        u_ai_e_h[u_i_l_h] = 5;
                    }
                }
            }
        }

        registerItemList(0, u_astr_c, u_i_E_h, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_G_h, "IGP-BS");
        if (!u_az_a[0]) {
            if (u_z_c_h) {
                String text6 = "IGP-CATEGORIES";
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a.getAppProperty(text6), "OP", u_str_j), 7)) {
                    if (isValueUsable(u_str_j, 7)) {
                        u_az_b[u_i_o_h] = true;
                    }

                    u_astr_g[u_i_o_h] = u_str_j;
                }
            } else if (isValueUsable(u_str_j, 7)) {
                u_astr_g[u_i_o_h] = u_str_j;
                u_az_b[u_i_o_h] = true;
            }

            if (u_az_b[u_i_o_h] && u_z_b_h) {
                u_astr_g[u_i_o_h] = u_astr_g[u_i_o_h] + "&ctg=CCTL";
            }
        }

        if (u_az_a[0]) {
            try {
                if (isValueUsable(u_str_j, 7)) {
                    u_astr_g[u_i_p_h] = u_str_j;
                    u_az_b[u_i_p_h] = true;
                }
            } catch (Exception e5) {
            }
        }

        if ((u_i_an_h = countAvailablePages()) > 0) {
            u_z_h_h = true;
        }

        new StringBuffer().append("isAvailable = ").append(u_z_h_h);
    }

    public static boolean um_a_67() {
        return (u_z_h_h && countAvailablePages() > 0 ? 0 : -1) != -1;
    }

    public static void um_a_154(String text, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(text).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n_h = false;
        byte var2 = 0;
        text = text;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av_h = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = text;
            u_i_ab_h = -1;
            u_i_X_h = 0;
            u_i_aa_h = -1;
            u_i_Z_h = 0;
            u_i_ag_h = 0;
            u_i_ah_h = 0;
            u_ai_c_h = new int[10];
            u_z_g_h = true;
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a = 0;
            u_b_b = 0;
            new Thread(new InGamePromotion()).start();
        }

        u_i_ac_h = 4 + u_i_V_h;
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

        u_i_Z_h = findFirstAvailablePage();
        if (u_z_f_h) {
            u_canvas_a.setCommandListener(u_oh_a);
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
                        var3 += getGlyphField(var8, u_i_P_h);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_aw_h) {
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
        u_i_L_h = 0;
        switch (var0) {
            case -1:
                u_aimage_b = new Image[u_i_J_h];
                u_aimage_c = new Image[u_i_V_h];
                (u_aaimage_a_h = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a_h[1] = new Image[u_astr_d.length];
                u_aaimage_a_h[2] = new Image[u_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < u_i_av_h; var2++) {
                    var0 = readU16(bytes);
                    u_i_L_h += var0;
                }

                readU16(bytes);
                u_astr_f = new String[var0 = readU16(bytes)];
                byte[] bytes2 = new byte[var0];
                System.arraycopy(bytes, u_i_L_h, bytes2, 0, var0);
                u_i_L_h += var0;
                readU16(bytes);
                int var4;
                u_as_a_h = new short[var4 = bytes[u_i_L_h++] & 0xFF | (bytes[u_i_L_h++] & 255) << 8];

                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a_h[var5] = (short)((bytes[u_i_L_h++] & 255) + ((bytes[u_i_L_h++] & 255) << 8));
                }

                u_as_a_h[var4 - 1] = (short)var0;

                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a_h[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a_h[var6] & '\uffff') - var0) != 0) {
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

                if (u_z_f_h) {
                    u_command_a = new Command(getText(u_i_w_h), 4, 1);
                    u_command_b = new Command(getText(u_i_x_h), 2, 1);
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
                u_i_L_h = 0;
                u_aimage_a[0] = readImage(bytes);
                u_aimage_a[1] = recolorPngPalette(bytes3, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(bytes3, 2, var0, 1, 16711680);
                int var13 = readU16(bytes);
                u_ab_a_h = new byte[(readU16(bytes) + 1) * (4 + u_i_aD_h)];
                int var14 = var13 / (6 + u_i_aD_h);

                for (int var15 = 0; var15 < var14; var15++) {
                    var0 = readU16(bytes) * (4 + u_i_aD_h);
                    System.arraycopy(bytes, u_i_L_h, u_ab_a_h, var0, 4 + u_i_aD_h);
                    u_i_L_h = u_i_L_h + 4 + u_i_aD_h;
                }

                u_i_h_h = (u_i_M_h = u_ab_a_h[32 * (4 + u_i_aD_h) + u_i_Q_h]) == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var16 = 0; var16 < u_i_J_h; var16++) {
                    if (var16 != 13 && var16 != 12) {
                        u_aimage_b[var16] = readImage(bytes);
                    }
                }

                return;
            case 4:
                for (int var17 = 0; var17 < u_i_U_h; var17++) {
                    u_aimage_c[var17] = readImage(readDataEntry(var0));
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                int length = bytes4.length;
                byte var20 = 0;
                u_aimage_c[u_i_l_h] = Image.createImage(bytes4, var20, length);

                for (int var21 = 0; var21 < u_i_av_h; var21++) {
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
                    u_aaimage_a_h[var23][var24] = readImage(bytes);
                }

                u_aaimage_a_h[var23][var24] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m_h : u_i_n_h] = u_aimage_b[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                u_aimage_c[u_i_o_h] = readImage(bytes);
                if ((u_astr_b[u_i_av_h].equals("JP") || u_astr_b[u_i_av_h].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a_h[0]) {
                    bytes = readDataEntry(var0);
                    u_aimage_c[u_i_p_h] = readImage(bytes);
                    return;
                }

                if (var0 == u_i_i_h) {
                    um_a_66();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < u_aaimage_a_h.length; var1++) {
            if (u_aaimage_a_h[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_h[var1].length; var2++) {
                    u_aaimage_a_h[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
        }

        u_image_a = null;
        u_image_b = null;
        if (var0) {
            um_a_66();
            u_ab_a_h = null;
            u_aimage_a = null;

            for (int var4 = 0; var4 < u_i_J_h; var4++) {
                u_aimage_b[var4] = null;
            }

            u_aimage_b = null;
            u_as_a_h = null;
            u_astr_f = null;
            u_ai_c_h = null;
            u_str_i = null;
            u_aimage_c = null;
            u_aaimage_a_h = null;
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
            if (u_i_X_h == 5) {
                u_i_X_h = u_i_aa_h;
                u_i_ab_h = -1;
            }
        } else {
            if (u_i_X_h == 0 || u_i_X_h == 2) {
                u_i_aa_h = u_i_X_h;
                u_i_X_h = 5;
            }
        }
    }

    public static boolean um_a_75(int var0) {
        if (!u_z_h_h) {
            return true;
        }

        u_i_Y_h = var0;
        switch (u_i_X_h) {
            case 0:
                if (u_i_ab_h >= u_i_ac_h) {
                    um_e_292();
                    u_i_X_h = 1;
                    um_d_273();
                } else {
                    loadStep(u_i_ab_h);
                }

                u_i_ab_h++;
                break;
            case 1:
                switch (u_i_Y_h) {
                    case 21:
                        if (u_z_k_h && u_i_ah_h > 0 && --u_i_ah_h - u_i_ag_h < 0) {
                            u_i_ag_h--;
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
                        if (u_i_an_h <= 1) {
                            return false;
                        }

                        if (u_i_Z_h == 0) {
                            u_i_Z_h = u_i_V_h - 1;
                        } else {
                            u_i_Z_h--;
                        }

                        while (!u_az_b[u_i_Z_h]) {
                            if (u_i_Z_h == 0) {
                                u_i_Z_h = u_i_V_h - 1;
                            } else {
                                u_i_Z_h--;
                            }
                        }

                        u_z_d_h = true;
                    case 24:
                        if (u_i_an_h > 1) {
                            if (!u_z_d_h) {
                                if (u_i_Z_h == u_i_V_h - 1) {
                                    u_i_Z_h = 0;
                                } else {
                                    u_i_Z_h++;
                                }

                                while (!u_az_b[u_i_Z_h]) {
                                    if (u_i_Z_h == u_i_V_h - 1) {
                                        u_i_Z_h = 0;
                                    } else {
                                        u_i_Z_h++;
                                    }
                                }

                                u_z_e_h = true;
                            }

                            u_i_ag_h = 0;
                            u_i_ah_h = 0;
                            um_d_273();
                        }

                        return false;
                    case 25:
                    case 27:
                        u_i_X_h = 6;
                        return false;
                    case 26:
                        u_i_X_h = 4;
                        return false;
                    case 32:
                        if (u_z_k_h && u_i_ah_h < u_i_ae_h - 1 && ++u_i_ah_h - u_i_ag_h >= u_i_af_h) {
                            u_i_ag_h++;
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                var0 = u_i_Z_h;
                loadStep(
                    u_i_ab_h = u_ai_e_h[var0] == 4
                        ? u_ai_e_h[var0]
                        : (var0 == u_i_l_h ? 5 : (var0 == u_i_m_h ? 6 : (var0 == u_i_n_h ? 7 : (var0 == u_i_o_h ? 8 : (var0 == u_i_p_h ? u_ai_a_h[0] : -1)))))
                );
                um_e_292();
                u_i_X_h = 1;
                break;
            case 3:
                switch (u_i_Y_h) {
                    case 25:
                        u_str_g = null;
                        return false;
                    case 26:
                        u_i_X_h = 1;
                        u_str_f = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (u_z_f_h) {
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

                u_z_g_h = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = u_astr_g[u_i_Z_h];
                if (u_z_k_h) {
                    text = u_aastr_a[u_i_ad_h][u_i_ah_h];
                }

                if (text != null && text.length() > 0) {
                    if (u_z_b_h) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + u_astr_b[u_i_av_h];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + u_astr_b[u_i_av_h] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    u_str_g = text;
                }
        }

        return false;
    }

    private static void um_d_273() {
        u_i_ap_h = u_i_Z_h;
        u_i_ah_h = 0;
        u_i_ae_h = 0;
        u_i_ag_h = 0;
        u_z_k_h = false;
        u_z_j_h = u_astr_g[u_i_Z_h] != null && u_astr_g[u_i_Z_h].length() > 0 && u_astr_g[u_i_Z_h].compareTo("DEL") != 0;
        if (u_i_Z_h == u_i_m_h) {
            u_i_ad_h = 0;
            u_z_k_h = true;
            u_z_j_h = false;
        }

        if (u_i_Z_h == u_i_n_h) {
            u_i_ad_h = 1;
            u_z_k_h = true;
            u_z_j_h = false;
        }

        if (u_i_Z_h == u_i_o_h || u_i_Z_h == u_i_p_h) {
            u_z_j_h = true;
        }

        u_i_aq_h = u_i_s_h;
        if (u_ai_e_h[u_i_Z_h] == 4) {
            u_i_aq_h = u_i_t_h;
        }

        if (u_z_k_h) {
            u_i_ae_h = u_ai_d_h[u_i_ad_h];
        }
    }

    public static void um_a_166(Graphics g) {
        if (u_z_h_h) {
            Graphics g2 = g;
            setClipClamped(g, 0, 0, u_i_aw_h, u_i_ax_h);
            setClipClamped(g2, 0, 0, u_i_aw_h, u_i_ax_h);
            switch (u_i_X_h) {
                case 0:
                    g.setColor(0);
                    g.fillRect(0, 0, u_i_aw_h, u_i_ax_h);
                    int var2 = u_i_aw_h * 3 / 4;
                    int var3 = u_i_ac_h;
                    int var4 = u_i_ab_h;
                    int var5 = var2;
                    int var6 = u_i_az_h;
                    Graphics g3 = g;
                    if (var4 > var3) {
                        var4 = var3;
                    }

                    int var8 = (u_i_aw_h - var5) / 2;
                    g3.setColor(16777215);
                    g3.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    g3.setColor(16711680);
                    g3.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        g.setColor(16777215);
                        g.setFont(u_font_a);
                        g.drawString(u_str_i, u_i_ay_h, u_i_az_h - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_248(g2);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics g4 = g;
                        if (u_z_j_h) {
                            g4.setColor(u_i_b_h);
                            if (u_az_a[0]) {
                                g4.setColor(16744192);
                            }

                            u_i_R_h = 0;
                            g4.fillRect(u_i_at_h, u_i_au_h, u_i_ar_h, u_i_as_h + 1);
                            um_a_120(u_i_aq_h, g4, u_i_ay_h, u_i_au_h + (u_i_as_h >> 1), 3);
                        }

                        return;
                    }
                    break;
                case 2:
                    int height = u_font_a.getHeight();
                    g.setColor(255);
                    g.fillRect(0, u_i_az_h - height - 5, u_i_aw_h, height << 1);
                    int var12 = u_i_R_h;
                    u_i_R_h = 0;
                    um_a_120(u_i_I_h, g, u_i_ay_h, u_i_az_h - height, 65);
                    u_i_R_h = var12;
                    return;
                case 3:
                    um_b_248(g2);
                    int var13 = u_i_ax_h * 40 / 100;
                    int var14 = u_i_aw_h;
                    int var15 = u_i_ax_h - (var13 << 1);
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
                    g.drawRect(0, var13, var14 - 1, u_i_ax_h - (var13 << 1) - 1);
                    g.drawRect(1, var13 + 1, var14 - 3, u_i_ax_h - (var13 << 1) - 3);
                    um_a_120(u_i_C_h, g, u_i_ay_h, u_i_az_h, 3);
                    drawSoftKeyIcons(g);
                case 4:
                default:
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void um_b_248(Graphics g) {
        u_z_a_h = true;
        um_a_120(u_i_aq_h, null, 0, 0, 3);
        int glyphField = getGlyphField(32, u_i_P_h) / 2;
        int glyphField2 = getGlyphField(32, u_i_Q_h) / 3;
        u_i_ar_h = u_i_T_h + glyphField;
        u_i_as_h = u_i_S_h + glyphField2;
        if ((u_i_S_h + u_i_as_h) % 2 != 0) {
            u_i_as_h++;
        }

        u_i_at_h = u_i_ay_h - u_i_ar_h / 2;
        if (u_ai_e_h[u_i_Z_h] == 4 || u_i_Z_h == u_i_p_h) {
            u_i_au_h = u_i_f_h - u_i_as_h / 2;
        } else if (u_i_Z_h == u_i_l_h || u_i_Z_h == u_i_o_h) {
            u_i_au_h = u_i_g_h - u_i_as_h / 2;
        }

        if (u_az_a[0] && u_i_Z_h == u_i_p_h) {
            u_i_au_h = u_i_ax_h * 80 / 100;
        }

        g.setColor(16777215);
        if (u_az_a[0]) {
            g.setColor(0);
        }

        g.fillRect(0, 0, u_i_aw_h, u_i_ax_h);
        if (u_z_k_h) {
            Graphics g2 = g;
            glyphField2 = u_i_e_h;
            if (u_i_ax_h > 128) {
                drawImage(g2, u_aimage_c[u_i_Z_h], u_i_ay_h, u_i_e_h, 17);
                glyphField2 += u_aimage_c[u_i_Z_h].getHeight();
            }

            int var4 = glyphField2;
            u_i_R_h = 2;
            um_a_120(u_i_ap_h, g2, u_i_ay_h, var4, 17);
            int var5 = Math.max(2 * u_i_M_h, u_aaimage_a_h[u_i_ad_h][u_aai_a_h[u_i_ad_h][0]].getHeight());
            u_z_a_h = true;
            um_a_120(u_i_ap_h, null, 0, 0, 0);
            int var6 = var4 + u_i_S_h;
            var4 = glyphField2 = u_i_ax_h * 7 / 100;
            int var7 = u_i_ax_h / 2 - var6 << 1;
            int var8 = u_i_ax_h - u_aimage_b[8].getHeight() - 2 - var6;
            u_i_af_h = u_i_ae_h;
            if (var7 / var5 >= u_i_ae_h) {
                var6 = var6 + var7 / 2 - u_i_af_h * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ae_h) {
                    u_i_af_h = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_af_h * var5 / 2;
            }

            var8 = var6;
            if (u_i_af_h < u_i_ae_h) {
                var7 = 16777215;
                if (u_i_ag_h > 0) {
                    um_a_171(g2, u_i_ay_h, var8 - var4, glyphField2, var7, true, false);
                }

                if (u_i_ag_h + u_i_af_h < u_i_ae_h) {
                    um_a_171(g2, u_i_ay_h, var8 + u_i_af_h * var5 + var4, glyphField2, var7, true, true);
                }
            }

            var8 = var6 + var5 / 2 + 1;
            u_i_al_h = u_i_aw_h - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw_h > u_i_ax_h) {
                u_i_al_h = u_i_al_h - u_aimage_b[5].getWidth() / 2;
            }

            u_i_aj_h = (u_i_aw_h >> 1) - (u_i_al_h >> 1);
            var7 = u_i_aw_h / 100;
            var4 = (glyphField2 = u_i_aj_h + var7) + u_aaimage_a_h[u_i_ad_h][0].getWidth() + var7;

            for (int var9 = u_i_ag_h; var9 < u_i_ag_h + u_i_af_h; var9++) {
                int var10 = u_aai_a_h[u_i_ad_h][var9];
                drawImage(g2, u_aaimage_a_h[u_i_ad_h][var10], glyphField2, var8, 6);
                if (u_i_ad_h == 2 || var10 == u_aai_b[u_i_ad_h].length - 1) {
                    u_i_R_h = 2;
                }

                drawBitmapText(getText(u_aai_b[u_i_ad_h][var10]), g2, var4, var8, 6);
                var8 += var5;
            }

            u_i_ai_h = u_i_ah_h - u_i_ag_h;
            u_i_ak_h = var6 + var5 * u_i_ai_h;
            u_i_am_h = var5;
            g2.setColor(16545540);
            g2.drawRect(u_i_aj_h, u_i_ak_h, u_i_al_h, u_i_am_h);
        } else if (u_i_Z_h == u_i_p_h) {
            int var11 = u_i_aw_h / 2;
            glyphField = (u_i_ax_h << 3) / 100;
            drawImage(g, u_aimage_c[u_i_p_h], var11, glyphField, 17);
            u_z_a_h = true;
            um_a_120(u_i_q_h, null, 0, 0, 0);
            u_aimage_c[u_i_Z_h].getHeight();
            if (u_az_a[0]) {
                u_i_R_h = 0;
            }

            drawString(getText(u_i_r_h), g, u_i_aw_h - (u_aimage_b[4].getWidth() + 8 << 1), u_i_aw_h / 2, u_i_ax_h * 60 / 100, 3);
        } else if (u_i_Z_h == u_i_l_h) {
            boolean var12 = u_i_ax_h >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            glyphField2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e_h + glyphField2 * 3 / 5;
            if (u_aimage_c[u_i_l_h].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(u_i_ay_h + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c[u_i_l_h].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(u_i_ay_h + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c[u_i_l_h].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(u_i_ay_h + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c[u_i_l_h].getHeight();
            drawImage(g, u_aimage_c[u_i_l_h], u_i_ay_h, var14, 33);
            drawImage(g, u_image_a, u_i_ay_h + (u_aimage_c[u_i_l_h].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(g, u_aimage_b[10], u_i_ay_h, u_i_e_h, 17);
            }

            if (var13) {
                u_i_R_h = 2;
                int var15 = u_i_au_h - var14;
                byte var16 = 3;
                if (u_i_M_h << 1 > var15) {
                    var14 += u_i_M_h / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h, g, u_i_aw_h, u_i_ay_h, var14, var16);
            }
        } else if (u_i_Z_h == u_i_o_h) {
            boolean var17 = u_i_ax_h >= 128;
            glyphField = u_aimage_c[u_i_Z_h].getWidth() * 70 / 100;
            glyphField2 = u_aimage_c[u_i_Z_h].getHeight() >> 1;
            int var18 = (u_i_aw_h >> 1) - (glyphField >> 1);
            int var19 = (u_i_ax_h >> 1) - (glyphField2 >> 1);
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
            if (var26 + var24 > u_i_ax_h) {
                var24 = u_i_ax_h - var26;
            }

            if (glyphField2 + var25 > u_i_aw_h) {
                var25 = u_i_aw_h - glyphField2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                g3.setColor(var29, var30, var31);
                g3.drawLine(glyphField2, var28, glyphField2 + var25, var28);
            }

            int var32 = u_i_ax_h / 2;
            drawImage(g, u_aimage_c[u_i_Z_h], u_i_ay_h, var32, 3);
            if (var17) {
                drawImage(g, u_aimage_b[10], u_i_ay_h, u_i_e_h, 17);
            }

            if (u_image_b == null) {
                u_z_a_h = true;
                drawString(getText(u_i_ap_h), null, 0, 0, 0, 0);
                var32 -= u_i_S_h / 2;
                glyphField = u_i_R_h;
                u_i_R_h = 0;
                drawString(getText(u_i_ap_h), g, u_aimage_c[u_i_Z_h].getWidth() / 2, u_i_ay_h, var32, 17);
                u_i_R_h = glyphField;
            } else {
                drawImage(g, u_image_b, u_i_ay_h, u_i_ax_h / 2, 3);
            }
        } else {
            u_z_a_h = true;
            drawString(getText(u_i_ap_h), g, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z_h].getHeight();
            glyphField = 0;
            glyphField2 = 0;
            boolean var34 = false;
            if (u_i_T_h > u_i_aw_h - (u_aimage_b[9].getWidth() << 1)) {
                glyphField = u_aimage_b[9].getHeight();
            }

            int var35 = var33 + u_i_S_h + glyphField;
            int var36 = Math.max(0, u_i_ax_h - var35);
            int var37 = u_i_aw_h <= 176 ? 2 : 0;
            if (u_i_S_h > (u_i_M_h << 1) + var37 && var36 / 3 > (u_i_M_h + var37) / 2) {
                var35 = var33 + (u_i_M_h << 1) + glyphField;
                var36 = Math.max(0, u_i_ax_h - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (glyphField > 0) {
                glyphField = u_i_ax_h - u_aimage_b[9].getHeight();
                var35 = var33 + u_i_S_h;
                var36 = Math.max(0, u_i_ax_h - var35);
                if (u_i_S_h > (u_i_M_h << 1) + var37 && var36 / 3 > u_i_S_h - (u_i_M_h + var37 << 1)) {
                    var35 = var33 + (u_i_M_h << 1);
                    var36 = Math.max(0, u_i_ax_h - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S_h + u_aimage_c[u_i_Z_h].getHeight() < glyphField) {
                    var38 = var33;
                }
            }

            glyphField = var38;
            var33 = var38;
            drawImage(g, u_aimage_c[u_i_Z_h], u_i_ay_h, var33, 17);
            glyphField += var38 + u_aimage_c[u_i_Z_h].getHeight();
            if (u_az_a[0]) {
                u_i_R_h = 0;
            }

            if (var34) {
                glyphField2 = -(u_i_M_h / 2);
            }

            drawString(getText(u_i_ap_h), g, 0, u_i_ay_h, glyphField + glyphField2, 17);
        }

        drawSoftKeyIcons(g);
        if (u_i_an_h > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            byte var42 = 1;
            byte var43 = 3;
            if (u_z_d_h) {
                var40 = 4;
                var42 = 0;
                u_i_W_h++;
            }

            if (u_z_e_h) {
                var41 = 6;
                var43 = 2;
                u_i_W_h++;
            }

            int var44;
            int var45 = (var44 = var39 + 1 + u_aimage_b[var40].getWidth()) - u_aimage_b[var40].getWidth() * 20 / 100;
            drawImage(g, u_aimage_b[var40], var44, u_i_az_h, 10);
            drawImage(g, u_aimage_b[var42], var45, u_i_az_h, 10);
            drawImage(g, u_aimage_b[var41], u_i_aw_h - var44, u_i_az_h, 6);
            drawImage(g, u_aimage_b[var43], u_i_aw_h - var45, u_i_az_h, 6);
            if (u_i_W_h > 4) {
                u_z_d_h = false;
                u_z_e_h = false;
                u_i_W_h = 0;
            }
        }
    }

    private static void um_a_171(Graphics g, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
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

    private static void drawSoftKeyIcons(Graphics g) {
        int var1 = u_i_ax_h - 2;
        int var2 = u_i_c_h;
        int var3 = u_i_aw_h - u_i_d_h;
        if (!u_z_f_h) {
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
        var3 = Math.min(var3, u_i_aw_h);
        var4 = Math.min(var4, u_i_ax_h);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
        while (u_z_g_h) {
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

                        u_i_X_h = 1;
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
        if (u_z_f_h) {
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
        int var0 = u_i_aw_h;

        try {
            int var1 = u_i_aw_h - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw_h > u_i_ax_h) {
                var1 -= u_aimage_b[5].getWidth() / 2;
            }

            int var2 = (u_i_aw_h >> 1) - (var1 >> 1);
            int var3 = u_i_aw_h / 100;
            int var4;
            var3 = (var4 = var2 + var3) + u_aaimage_a_h[u_i_ad_h][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception e) {
        }

        try {
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
                    && (var6 == u_i_s_h || var6 == u_i_u_h || var6 == u_i_y_h || var6 < u_i_q_h || var6 >= u_i_D_h && var6 < u_i_F_h + u_astr_d.length)) {
                    int var7;
                    int var8;
                    label160: {
                        var7 = u_i_aw_h;
                        var8 = 3;
                        int var9;
                        if ((u_astr_c.length <= 1 || var6 < u_i_D_h || var6 >= u_i_D_h + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var6 < u_i_F_h || var6 >= u_i_F_h + u_astr_d.length)) {
                            if (var6 != u_i_s_h && var6 != u_i_u_h && var6 != u_i_y_h) {
                                if (var6 != u_i_q_h - 1) {
                                    break label160;
                                }

                                var9 = u_aimage_c[u_i_o_h] != null ? u_aimage_c[u_i_o_h].getWidth() >> 1 : u_i_aw_h;
                            } else {
                                var8 = 2;
                                var9 = u_i_aw_h - (u_aimage_b[9].getWidth() << 1) - 8;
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

                    if (u_astr_b[u_i_av_h].equals("ZH-TW") && text5.indexOf(124) == -1 && text5.indexOf(32) == -1 && text5.length() > 5) {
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
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_h));
                int var11 = var6;
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), u_i_P_h) > var1) {
                    var6 = var11;
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
                    var4 = 0;
                }

                if (var4 > var1) {
                    var7 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_h))) {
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

                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var10, u_i_P_h));
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var4 > var1) {
                    var7 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_h))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var9 = --var6;
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var10 == '\n') {
                u_as_b_h[var5++] = (short)var9;
                u_as_b_h[var5++] = var4;
                var4 = 0;
                var8 = 0;
            } else {
                int glyphField = getGlyphField(var10, u_i_P_h) + u_i_h_h;
                var8 = (short)(var8 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var7) {
                    var7 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_h))) {
                        i3--;
                    }

                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)(var4 - var8);
                    var4 = 0;
                    var9 = var6;
                }
            }
        }

        if (var4 != 0) {
            u_as_b_h[var5++] = (short)var3;
            u_as_b_h[var5++] = var4;
        }

        u_as_b_h[0] = (short)(var5 / 2);
        return u_as_b_h;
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
