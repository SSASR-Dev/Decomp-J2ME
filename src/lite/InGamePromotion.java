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
    private static String u_str_a_e = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a_e;
    private static String u_str_c = "";
    private static int u_i_a_e = 0;
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_b_e = 13568256;
    private static int u_i_c_e = 2;
    private static int u_i_d_e = 2;
    private static int u_i_e_e;
    private static int u_i_f_e;
    private static int u_i_g_e;
    private static int u_i_h_e = 0;
    private static boolean[] u_az_a = new boolean[1];
    private static int[] u_ai_a_e = new int[1];
    private static int u_i_i_e;
    private static int u_i_j_e = -1;
    private static int u_i_k_e = 8;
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
    private static final String[] u_astr_a_e = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b_e;
    private static boolean u_z_c_e;
    private static String[] u_astr_b = new String[0];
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
    private static InGamePromotion u_oe_a = null;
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
    private static int u_i_ap;
    private static int u_i_aq;
    private static int u_i_ar;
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
        um_a_34();

        try {
            InputStream var0 = null;
            u_ai_b_e = new int[u_i_K_e = (u_i_K_e = (var0 = openResource("/dataIGP")).read() & 0xFF) + ((var0.read() & 0xFF) << 8)];

            for (int var1 = 0; var1 < u_i_K_e; var1++) {
                u_ai_b_e[var1] = var0.read() & 0xFF;
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((var0.read() & 0xFF) << 8);
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((var0.read() & 0xFF) << 16);
                u_ai_b_e[var1] = u_ai_b_e[var1] + ((var0.read() & 0xFF) << 24);
            }

            var0.close();
            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    private static void um_a_34() {
        u_ai_b_e = null;
        u_aab_a_e = null;
        u_i_K_e = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_K_e - 1) {
            int var1;
            if ((var1 = u_ai_b_e[var0 + 1] - u_ai_b_e[var0]) == 0) {
                return null;
            }

            byte[] var2 = null;

            try {
                InputStream var3 = null;
                (var3 = openResource("/dataIGP")).skip(2 + 4 * u_i_K_e + u_ai_b_e[var0]);
                var0 = (var2 = new byte[var1]).length;

                while (var0 > 0) {
                    var0 -= var3.read(var2);
                }

                var3.close();
            } catch (Exception var4) {
            }

            return var2;
        } else {
            return null;
        }
    }

    private static int readU16(byte[] var0) {
        return (var0[u_i_L_e++] & 0xFF) + ((var0[u_i_L_e++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] var0) {
        int var1;
        byte[] var2 = new byte[var1 = readU16(var0)];
        System.arraycopy(var0, u_i_L_e, var2, 0, var1);
        u_i_L_e += var1;
        return var2;
    }

    private static Image readImage(byte[] var0) {
        byte[] var1;
        return Image.createImage(var1 = readBlock(var0), 0, var1.length);
    }

    private static String getText(int var0) {
        return "" + u_astr_f[var0];
    }

    private static int getGlyphField(int var0, int var1) {
        if (u_i_aC != 0) {
            if (var1 != 0 && var1 != u_i_O_e) {
                return u_ab_a_e[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a_e[var0 * 6 + var1] & 255;
            var0 = u_ab_a_e[var0 * 6 + var1 + 1] & 255;
            int var3 = 0;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return u_ab_a_e[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void um_a_65(int var0, Graphics var1, int var2, int var3, int var4) {
        drawString(getText(var0), var1, u_i_av, var2, var3, var4);
    }

    private static void drawString(String var0, Graphics var1, int var2, int var3, int var4, int var5) {
        drawBitmapText(var0, var1, var3, var4, var5);
    }

    private static void drawBitmapText(String var0, Graphics var1, int var2, int var3, int var4) {
        var0 = var0;
        u_ai_c_e[0] = 0;
        u_i_T_e = 0;
        int var5 = 0;
        boolean var6 = false;
        boolean var7 = false;
        int var8 = var0.length();
        int var9 = 0;
        if (u_i_av <= 176 && u_ai_e_e[u_i_Z_e] == 4) {
            var9 += 2;
        }

        for (int var10 = 0; var10 < var8; var10++) {
            char var11;
            if ((var11 = var0.charAt(var10)) != '\n' || var5 >= 10) {
                if (var11 != '\\' || var0.charAt(++var10) != 'N') {
                    if (var11 != 0 && var11 != 1) {
                        u_ai_c_e[var5] = u_ai_c_e[var5] + getGlyphField(var11, u_i_P_e) + u_i_h_e;
                    }
                    continue;
                }
            }

            u_ai_c_e[var5] = u_ai_c_e[var5] - u_i_h_e;
            if (u_ai_c_e[var5] > u_i_T_e) {
                u_i_T_e = u_ai_c_e[var5];
            }

            u_ai_c_e[++var5] = 0;
        }

        u_ai_c_e[var5] = u_ai_c_e[var5] - u_i_h_e;
        if (u_ai_c_e[var5] > u_i_T_e) {
            u_i_T_e = u_ai_c_e[var5];
        }

        u_i_S_e = (var5 + 1) * u_i_M_e + var5 * (var9 + 0);
        if (u_z_a_e) {
            u_z_a_e = false;
        } else {
            var3 += (var9 + 0) * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_S_e;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_S_e >> 1;
            }

            int var12 = var2;
            var6 = true;
            var7 = false;
            setClipClamped(var1, 0, 0, u_i_av, u_i_aw);

            for (int var13 = 0; var13 < var8; var13++) {
                char var14 = var0.charAt(var13);
                if (var6) {
                    var12 = var2;
                    if ((var4 & 8) != 0) {
                        var12 = var2 - u_ai_c_e[var5];
                    } else if ((var4 & 1) != 0) {
                        var12 = var2 - (u_ai_c_e[var5] >> 1);
                    }

                    var6 = false;
                }

                label82:
                if (var14 != '\n' || var5 >= 10) {
                    if (var14 == '\\') {
                        if (var0.charAt(++var13) == 'N') {
                            break label82;
                        }
                    }

                    if (var7) {
                        var7 = false;
                        char var15;
                        if ((var15 = var0.charAt(var13 - 2)) == ' ') {
                            var12 -= getGlyphField(var15, u_i_P_e) + u_i_h_e >> 1;
                        }

                        if (var14 == ' ') {
                            var12 += getGlyphField(var14, u_i_P_e) + u_i_h_e >> 1;
                            continue;
                        }
                    }

                    setClipClamped(var1, var12, var3, getGlyphField(var14, u_i_P_e), getGlyphField(var14, u_i_Q_e));
                    Image var16 = u_aimage_a[u_i_R_e];
                    int var17 = getGlyphField(var14, 0);
                    int var18 = getGlyphField(var14, u_i_O_e);
                    int var19 = getGlyphField(var14, u_i_P_e);
                    int var20 = getGlyphField(var14, u_i_Q_e);
                    int var21 = var3;
                    int var22 = var12;
                    int var23 = var20;
                    int var24 = var19;
                    int var25 = var18;
                    int var26 = var17;
                    Image var27 = var16;
                    var1.drawRegion(var27, var26, var25, var24, var23, 0, var22, var21, 20);
                    var12 += getGlyphField(var14, u_i_P_e) + u_i_h_e;
                    continue;
                }

                var3 += u_i_M_e + var9 - 1;
                var5++;
                var6 = true;
                var7 = true;
            }

            setClipClamped(var1, 0, 0, u_i_av, u_i_aw);
            u_i_R_e = 1;
        }
    }

    public static void um_a_104(MIDlet var0, Canvas var1, int var2, int var3) {
        Object var4 = null;
//#if DEV_K750 || DEV_U8330 || DEV_U8360 || DEV_U880
        short var5 = 220;
        short var6 = 176;
//#elif DEV_S60V2
        short var5 = 208;
        short var6 = 176;
//#elif DEV_V3
        short var5 = 204;
        short var6 = 176;
//#elif DEV_L6
        short var5 = 149;
        short var6 = 128;
//#elif DEV_S40V2AN5200 || DEV_SGHE250 || DEV_SGHJ700
        short var5 = 160;
        short var6 = 128;
//#elif DEV_S40V3
        short var5 = 208;
        short var6 = 208;
//#elif DEV_D900 || DEV_S40V3AN5000D || DEV_U600
        short var5 = 320;
        short var6 = 240;
//#elif DEV_V3X
        short var5 = 300;
        short var6 = 240;
//#else
        short var5 = 205;
        short var6 = 176;
//#endif
        var1 = var1;
        var0 = var0;
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(var1)
            .append(", screenWidth = ")
            .append(var6)
            .append(", screenHeight = ")
            .append(var5)
            .append(", cmdListener = ")
            .append((Object)null)
            .append(")")
            .toString();
        u_i_av = var6;
        u_i_aw = var5;
        u_i_ax = u_i_av >> 1;
        u_i_ay = u_i_aw >> 1;
        u_i_e_e = u_i_aw * 5 / 100;
        u_i_f_e = u_i_aw / 2;
        u_i_g_e = u_i_aw * 93 / 100;
        if (2 > u_i_av) {
            u_i_c_e = 2;
        }

        if (2 > u_i_av) {
            u_i_d_e = 2;
        }

        if (u_mIDlet_a == null && var1 != null) {
            u_mIDlet_a = var0;
            u_canvas_a = var1;
            um_b_126();
            String var7 = u_str_b;
            new StringBuffer().append(var7).append("").toString();
        }
    }

    private static boolean isValueUsable(String var0, int var1) {
        if (var0 == null) {
            return (var1 & 1) == 0;
        }

        var0 = var0.trim();
        return ((var1 & 1) == 0 || var0.length() != 0)
            && ((var1 & 2) == 0 || var0.toUpperCase().compareTo("DEL") != 0)
            && ((var1 & 4) == 0 || var0.toUpperCase().compareTo("NO") != 0 && var0.toUpperCase().compareTo("0") != 0);
    }

    private static String resolveTemplateUrl(String var0, String var1, String var2) {
        String var3 = "";

        try {
            if (var2 != null && var0 != null && var1 != null) {
                int var4 = var0.indexOf(var1 + "=");
                var2 = var2.trim();
                if (var4 >= 0 && var2.length() > 0) {
                    var4 += var1.length() + 1;
                    int var5;
                    if ((var5 = var0.indexOf(";", var4)) < 0) {
                        var5 = var0.length();
                    }

                    if ((var3 = var0.substring(var4, var5).trim()).length() == 0 || var3.compareTo("0") == 0 || var3.toUpperCase().compareTo("NO") == 0) {
                        var3 = "";
                    } else if (var3.toUpperCase().compareTo("DEL") != 0 && var1.compareTo("OP") != 0) {
                        int var6;
                        if ((var6 = var2.indexOf("XXXX")) >= 0) {
                            var3 = var2.substring(0, var6) + var3 + var2.substring(var6 + "XXXX".length());
                        } else {
                            var3 = var2;
                        }
                    }
                }
            }
        } catch (Exception var7) {
            var3 = "";
        }

        return var3;
    }

    private static void registerPage(int var0, String var1, int var2, String var3, String var4) {
        try {
            String var5 = null;
            if (u_z_c_e) {
                var5 = var3;
                var5 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var5), var1, var4);
            } else {
                var5 = "URL-" + var1;
                var5 = u_mIDlet_a.getAppProperty(var5);
            }

            if (isValueUsable(var5, 7) && (var5.toUpperCase().compareTo("NO") != 0 || var5.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = var5;
                if (u_az_b[var0] && var0 != u_i_l_e) {
                    u_i_an_e++;
                    u_ai_e_e[var0] = 4;
                    if (u_z_b_e) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_an_e < 10 ? "0" : "") + u_i_an_e;
                    }
                }
            }
        } catch (Exception var6) {
        }
    }

    private static void registerItemList(int var0, String[] var1, int var2, String var3) {
        int var4 = var1.length;
        u_aastr_a[var0] = new String[var4];
        u_aai_a_e[var0] = new int[var4];
        u_aai_b[var0] = new int[var4];
        int var5 = 0;
        if (!u_az_a[0]) {
            String var6 = "";
            if (u_z_c_e) {
                try {
                    String var7 = var3;
                    var3 = u_mIDlet_a.getAppProperty(var7);
                    if (var0 != 2) {
                        var6 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b_e) {
                        var6 = u_str_j + "&ctg=XXXX";
                    } else if (u_str_j.length() > 0) {
                        var6 = u_str_j;
                    }
                } catch (Exception var8) {
                }
            }

            for (int var9 = 0; var9 < var1.length; var9++) {
                try {
                    String var10 = "";
                    if (var0 != 2 && var9 == var4 - 1) {
                        if (!u_z_c_e) {
                            var10 = u_astr_a_e[var0];
                            var10 = u_mIDlet_a.getAppProperty(var10);
                        } else if (u_str_j.length() > 0) {
                            String var11 = null;
                            var11 = "IGP-CATEGORIES";
                            var10 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var11), var1[var9], u_str_j + (u_z_b_e ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c_e) {
                        if (var1[var9].compareTo("GLDT") == 0) {
                            var10 = resolveTemplateUrl(var3, var1[var9], u_str_e);
                        } else if (var1[var9].compareTo("CATALOG") == 0) {
                            var10 = u_str_j;
                        } else {
                            var10 = resolveTemplateUrl(var3, var1[var9], var6);
                        }
                    } else {
                        var10 = u_astr_a_e[var0] + "-" + var1[var9];
                        var10 = u_mIDlet_a.getAppProperty(var10);
                    }

                    if (isValueUsable(var10, 7)) {
                        u_aastr_a[var0][var5] = var10;
                        u_aai_a_e[var0][var5++] = var9;
                        int var12 = var2 - (var1.length - 1) + var9;
                        u_aai_b[var0][var9] = var12;
                    }
                } catch (Exception var13) {
                }
            }

            if (var5 > 0) {
                u_az_b[u_i_m_e + var0] = true;
                u_ai_d_e[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] var0) {
        String[] var1 = new String[readU16(var0)];

        for (int var2 = 0; var2 < var1.length; var2++) {
            int var3 = readU16(var0);
            var1[var2] = new String(var0, u_i_L_e, var3);
            u_i_L_e += var3;
        }

        return var1;
    }

    private static void um_b_126() {
        String[] var0;
        try {
            if (!openDataTable()) {
                u_z_h_e = false;
                return;
            }

            byte[] var1;
            readU16(var1 = readDataEntry(0));
            int var2 = readU16(var1);
            new String(var1, u_i_L_e, var2);
            u_i_L_e += var2;
            u_astr_b = readStringArray(var1);
            var0 = readStringArray(var1);
            u_astr_c = readStringArray(var1);
            u_astr_d = readStringArray(var1);
            u_astr_e = readStringArray(var1);

            for (int var3 = 0; var3 < u_az_a.length; var3++) {
                u_az_a[var3] = readU16(var1) == 1;
            }

            try {
                int var4 = readU16(var1);
                if ((u_str_c = new String(var1, u_i_L_e, var4)).equals("2.1z")) {
                    u_i_aC = 2;
                    u_i_O_e = 2;
                    u_i_P_e = 4;
                    u_i_Q_e = 5;
                }

                if (!u_str_c.startsWith(u_str_a_e)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c).toString();
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_e).toString();
                }
            } catch (Exception var5) {
                u_z_h_e = false;
            }

            um_a_34();
        } catch (Exception var6) {
            u_z_h_e = false;
            return;
        }

        String[] var7 = var0;
        int var8 = (var0.length - 1 > 0 ? var7.length - 1 : 0) + 4;
        u_i_q_e = ++var8;
        int var9 = u_i_C_e = (
                u_i_B_e = (
                        u_i_A_e = (
                                u_i_z_e = (
                                        u_i_y_e = (
                                                u_i_x_e = (u_i_w_e = (u_i_v_e = (u_i_u_e = (u_i_t_e = (u_i_s_e = (u_i_r_e = var8 + 1) + 1) + 1) + 1) + 1) + 1)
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
            u_i_E_e = (u_i_D_e = var9 + 1) + (u_astr_c.length - 1);
        } else {
            u_i_E_e = var9 + 1;
        }

        int var10 = u_i_E_e;
        if (u_astr_d.length > 1) {
            u_i_G_e = (u_i_F_e = var10 + 1) + (u_astr_d.length - 1);
        } else {
            u_i_G_e = var10 + 1;
        }

        int var11 = u_i_G_e;
        u_i_I_e = (u_i_H_e = u_i_G_e + 1) + 1;
        u_aimage_d = new Image[u_i_U_e = var0.length];
        u_i_V_e = u_i_U_e + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);

        for (int var12 = 0; var12 < u_az_a.length; var12++) {
            if (u_az_a[var12]) {
                u_ai_a_e[var12] = ++u_i_k_e;
            } else {
                u_ai_a_e[var12] = --u_i_j_e;
            }
        }

        u_i_i_e = ++u_i_k_e;
        u_astr_g = new String[u_i_V_e];
        u_az_b = new boolean[u_i_V_e];
        u_ai_e_e = new int[u_i_V_e];

        for (int var13 = 0; var13 < u_az_b.length; var13++) {
            u_az_b[var13] = false;
        }

        u_i_p_e = (u_i_o_e = (u_i_n_e = (u_i_m_e = (u_i_l_e = u_i_U_e) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a_e = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d_e = new int[3];

        try {
            String var14 = "URL-TEMPLATE-GAME";
            u_str_e = u_mIDlet_a.getAppProperty(var14).trim();
            u_z_c_e = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_e = true;
            }
        } catch (Exception var15) {
        }

        for (int var16 = 0; var16 < u_i_U_e; var16++) {
            registerPage(var16, var0[var16], 7, "IGP-PROMOS", u_str_e);
        }

        var7 = null;

        try {
            String var17 = "URL-OPERATOR";
            String var18;
            if (isValueUsable(var18 = u_mIDlet_a.getAppProperty(var17).trim(), 7)) {
                u_str_j = var18;
            }

            var17 = "URL-PT";
            u_str_h = u_mIDlet_a.getAppProperty(var17);
        } catch (Exception var19) {
        }

        if (!u_az_a[0]) {
            if (u_z_c_e) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U_e, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b_e ? "&ctg=XXXX" : ""));
                }
            } else {
                String var20 = "URL-PROMO";
                String var21;
                if ((var21 = u_mIDlet_a.getAppProperty(var20)) != null) {
                    var21.trim();
                    var20 = "URL-PROMO";
                    if (isValueUsable(u_mIDlet_a.getAppProperty(var20), 7)) {
                        u_astr_g[u_i_l_e] = var21;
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
                String var22 = "IGP-CATEGORIES";
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a.getAppProperty(var22), "OP", u_str_j), 7)) {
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
            } catch (Exception var23) {
            }
        }

        if ((u_i_am_e = countAvailablePages()) > 0) {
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

    public static void um_a_79(String var0, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(var0)
            .append(", appLanguage = ")
            .append(0)
            .append(" (")
            .append(u_astr_b[0])
            .append(")")
            .toString();
        u_z_n = false;
        byte var2 = 0;
        var0 = var0;
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_au = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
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
//#if DEV_D900 || DEV_K750 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
            new Thread(new InGamePromotion()).start();
//#else
//#endif
        }

//#if DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_S60V2 || DEV_SGHE250 || DEV_SGHJ700
        u_i_ab_e = 4;
//#else
        u_i_ab_e = 4 + u_i_V_e;
//#endif
        RecordStore var3 = null;

        try {
            var3 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var4) {
            try {
                var3 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var5) {
            }
        }

        try {
            if (var3 != null) {
                var3.closeRecordStore();
            }
        } catch (Exception var6) {
        }

        u_i_Z_e = findFirstAvailablePage();
        if (u_z_f_e) {
            u_canvas_a.setCommandListener(u_oe_a);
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
                String var6 = "";
                u_str_h = u_str_h.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = u_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        var6 = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h.charAt(var7 + 1) == 'n' || u_str_h.charAt(var7 + 1) == 'N')) {
                        var1 = true;
                        var7++;
                    }

                    if (var1) {
                        if (var6.length() > 0) {
                            if (++var5 == 3) {
                                var6 = null;
                                break;
                            }

                            var6 = var6 + '\n';
                            var3 = 0;
                        } else {
                            var6 = var6 + "";
                        }

                        var1 = false;
                    } else {
                        var6 = var6 + var8;
                        var3 += getGlyphField(var8, u_i_P_e);
                        if (var8 == ' ') {
                            var2 = var6.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_av) {
                        if (var5 >= 3) {
                            var6 = null;
                            break;
                        }

                        if (var2 == var7) {
                            var6 = var6 + "\n";
                            var3 = 0;
                        } else {
                            if (var2 == 0) {
                                var6 = null;
                                break;
                            }

                            var6 = var6.substring(0, var2) + "\n" + var6.substring(var2 + 1, var6.length());
                            var3 -= var4;
                        }

                        var5++;
                    }
                }

                if (var6 != null && !isValueUsable(var6, 7)) {
                    var6 = null;
                }

                u_str_h = var6;
            }
        }
    }

    private static void um_a_40(int var0) {
        byte[] var1 = null;
        u_i_L_e = 0;
        switch (var0) {
            case -1:
                u_aimage_b = new Image[u_i_J_e];
                u_aimage_c = new Image[u_i_V_e];
                (u_aaimage_a_e = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a_e[1] = new Image[u_astr_d.length];
                u_aaimage_a_e[2] = new Image[u_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                var1 = readDataEntry(var0);

                for (int var2 = 0; var2 < u_i_au; var2++) {
                    var0 = readU16(var1);
                    u_i_L_e += var0;
                }

                readU16(var1);
                u_astr_f = new String[var0 = readU16(var1)];
                byte[] var3 = new byte[var0];
                System.arraycopy(var1, u_i_L_e, var3, 0, var0);
                u_i_L_e += var0;
                readU16(var1);
                int var4;
                u_as_a_e = new short[var4 = var1[u_i_L_e++] & 0xFF | (var1[u_i_L_e++] & 255) << 8];

                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a_e[var5] = (short)((var1[u_i_L_e++] & 255) + ((var1[u_i_L_e++] & 255) << 8));
                }

                u_as_a_e[var4 - 1] = (short)var0;

                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a_e[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a_e[var6] & '\uffff') - var0) != 0) {
                        try {
                            u_astr_f[var6] = new String(var3, var0, var7, "UTF-8");
                        } catch (Exception var8) {
                        }
                    }
                }

                if (u_z_f_e) {
                    u_command_a = new Command(getText(u_i_w_e), 4, 1);
                    u_command_b = new Command(getText(u_i_x_e), 2, 1);
                    boolean var9 = true;
                    var9 = true;
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                    }

//#if DEV_L6 || DEV_V3
                    u_canvas_a.addCommand(u_command_b);
//#else
//#endif
                    u_canvas_a.addCommand(u_command_a);
//#if DEV_L6 || DEV_V3
//#else
                    u_canvas_a.addCommand(u_command_b);
//#endif
                    return;
                }
                break;
            case 2:
                u_aimage_a = new Image[3];
                byte[] var10 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var10, 0, var1.length);
                var0 = readU16(var1);
                u_i_L_e = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var10, 2, var0, 1, 46319);
//#if DEV_S60V2
                u_aimage_a[2] = u_aimage_a[1];
//#else
                u_aimage_a[2] = recolorPngPalette(var10, 2, var0, 1, 16711680);
//#endif
                int var11 = readU16(var1);
                u_ab_a_e = new byte[(readU16(var1) + 1) * (4 + u_i_aC)];
                var0 = var11 / (6 + u_i_aC);

                for (int var12 = 0; var12 < var0; var12++) {
                    int var13 = readU16(var1) * (4 + u_i_aC);
                    System.arraycopy(var1, u_i_L_e, u_ab_a_e, var13, 4 + u_i_aC);
                    u_i_L_e = u_i_L_e + 4 + u_i_aC;
                }

                u_i_h_e = (u_i_M_e = u_ab_a_e[32 * (4 + u_i_aC) + u_i_Q_e]) == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                var1 = readDataEntry(var0);

                for (int var14 = 0; var14 < u_i_J_e; var14++) {
                    if (var14 != 13 && var14 != 12) {
                        u_aimage_b[var14] = readImage(var1);
                    }
                }

                return;
            case 4:
//#if DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_S60V2 || DEV_SGHE250 || DEV_SGHJ700
                var1 = readDataEntry(var0);
                u_i_L_e = 0;

                for (int var15 = 0; var15 <= u_i_Z_e; var15++) {
                    if (var15 == u_i_Z_e) {
                        u_aimage_c[u_i_Z_e] = readImage(var1);
                    } else {
                        var0 = readU16(var1);
                        u_i_L_e += var0;
                    }
//#else
                for (int var15 = 0; var15 < u_i_U_e; var15++) {
                    u_aimage_c[var15] = readImage(readDataEntry(var0));
//#endif
                }

                return;
            case 5:
                byte[] var16 = readBlock(var1 = readDataEntry(var0));
                int var17 = var16.length;
                byte var18 = 0;
                u_aimage_c[u_i_l_e] = Image.createImage(var16, var18, var17);

                for (int var19 = 0; var19 < u_i_au; var19++) {
                    readImage(var1);
                }

                u_image_a = readImage(var1);
                return;
            case 6:
            case 7:
                int var20 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var21 = var0 == 6 ? 0 : 1;
                var1 = readDataEntry(var0);

                int var22;
                for (var22 = 0; var22 < var20; var22++) {
                    u_aaimage_a_e[var21][var22] = readImage(var1);
                }

                u_aaimage_a_e[var21][var22] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m_e : u_i_n_e] = u_aimage_b[10];
                return;
            case 8:
                var1 = readDataEntry(var0);
                u_aimage_c[u_i_o_e] = readImage(var1);
                if ((u_astr_b[u_i_au].equals("JP") || u_astr_b[u_i_au].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(var1);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a_e[0]) {
                    var1 = readDataEntry(var0);
                    u_aimage_c[u_i_p_e] = readImage(var1);
                    return;
                }

                if (var0 == u_i_i_e) {
                    um_a_34();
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
            um_a_34();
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
            u_aaimage_a_e = null;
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

    public static boolean um_a_41(int var0) {
        if (!u_z_h_e) {
            return true;
        }

        u_i_Y_e = var0;
        switch (u_i_X_e) {
            case 0:
                if (u_i_aa_e >= u_i_ab_e) {
                    um_e_165();
                    u_i_X_e = 1;
                    um_d_157();
                } else {
                    um_a_40(u_i_aa_e);
                }

                u_i_aa_e++;
                break;
            case 1:
                switch (u_i_Y_e) {
                    case 21:
                        if (u_z_k && u_i_ag_e > 0 && --u_i_ag_e - u_i_af_e < 0) {
                            u_i_af_e--;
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
                            um_d_157();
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
                        if (u_z_k && u_i_ag_e < u_i_ad_e - 1 && ++u_i_ag_e - u_i_af_e >= u_i_ae_e) {
                            u_i_af_e++;
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
//#if DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_S60V2 || DEV_SGHE250 || DEV_SGHJ700
                openDataTable();
//#else
//#endif
                var0 = u_i_Z_e;
                um_a_40(
                    u_i_aa_e = u_ai_e_e[var0] == 4
                        ? u_ai_e_e[var0]
                        : (var0 == u_i_l_e ? 5 : (var0 == u_i_m_e ? 6 : (var0 == u_i_n_e ? 7 : (var0 == u_i_o_e ? 8 : (var0 == u_i_p_e ? u_ai_a_e[0] : -1)))))
                );
//#if DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_S60V2 || DEV_SGHE250 || DEV_SGHJ700
                um_a_34();
//#else
//#endif
                um_e_165();
                u_i_X_e = 1;
                break;
            case 3:
                switch (u_i_Y_e) {
                    case 25:
//#if DEV_D900 || DEV_K750 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
                        u_str_g = null;
//#else
                        u_str_d = null;
//#endif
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
                    if (u_command_b != null) {
                        u_canvas_a.removeCommand(u_command_b);
                        u_command_b = null;
                    }

                    if (u_command_a != null) {
                        u_canvas_a.removeCommand(u_command_a);
                        u_command_a = null;
                    }
                }

                u_z_g_e = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String var1 = null;
                var1 = u_astr_g[u_i_Z_e];
                if (u_z_k) {
                    var1 = u_aastr_a[u_i_ac_e][u_i_ag_e];
                }

                if (var1 != null && var1.length() > 0) {
                    if (u_z_b_e) {
                        int var2;
                        if ((var2 = var1.indexOf("&lg=")) == -1) {
                            var1 = var1 + "&lg=" + u_astr_b[u_i_au];
                        } else {
                            var1 = var1.substring(0, var2) + "&lg=" + u_astr_b[u_i_au] + var1.substring(var2 + "&lg=".length() + 2);
                        }
                    }

//#if DEV_D900 || DEV_K750 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
                    u_str_g = var1;
//#else
                    u_str_d = var1;
//#endif
                }
        }

        return false;
    }

    private static void um_d_157() {
//#if DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_S60V2 || DEV_SGHE250 || DEV_SGHJ700
        u_i_X_e = 2;
//#else
//#endif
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

        u_i_ap = u_i_s_e;
        if (u_ai_e_e[u_i_Z_e] == 4) {
            u_i_ap = u_i_t_e;
        }

        if (u_z_k) {
            u_i_ad_e = u_ai_d_e[u_i_ac_e];
        }
    }

    public static void um_a_93(Graphics var0) {
        if (u_z_h_e) {
//#if DEV_D900 || DEV_K750 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_av, u_i_aw);
            setClipClamped(var1, 0, 0, u_i_av, u_i_aw);
            switch (u_i_X_e) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_av, u_i_aw);
                    int var2 = u_i_av * 3 / 4;
                    int var3 = u_i_ab_e;
                    int var4 = u_i_aa_e;
                    int var5 = var2;
                    int var6 = u_i_ay;
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
//#elif DEV_S60V2
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1).toString();

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(200L);
                    } catch (Exception var3) {
//#elif DEV_L6
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    u_str_d = null;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1).toString();

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(2000L);
                    } catch (Exception var3) {
//#elif DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700
            Graphics var1 = var0;
            setClipClamped(var0, 0, 0, u_i_av, u_i_aw);
            setClipClamped(var1, 0, 0, u_i_av, u_i_aw);
            switch (u_i_X_e) {
                case 0:
                    var0.setColor(0);
                    var0.fillRect(0, 0, u_i_av, u_i_aw);
                    int var2 = u_i_av * 3 / 4;
                    int var3 = u_i_ab_e;
                    int var4 = u_i_aa_e;
                    int var5 = var2;
                    int var6 = u_i_ay;
                    var1 = var0;
                    if (var4 > var3) {
                        var4 = var3;
//#else
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    u_str_d = null;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1).toString();

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(200L);
                    } catch (Exception var3) {
//#endif
                    }

//#if DEV_D900 || DEV_K750 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
                    int var8 = (u_i_av - var5) / 2;
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ax, u_i_ay - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_139(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
                        if (u_z_j) {
                            var10.setColor(u_i_b_e);
                            if (u_az_a[0]) {
                                var10.setColor(16744192);
                            }

                            u_i_R_e = 0;
                            var10.fillRect(u_i_as, u_i_at, u_i_aq, u_i_ar + 1);
                            um_a_65(u_i_ap, var10, u_i_ax, u_i_at + (u_i_ar >> 1), 3);
//#elif DEV_L6
                    u_i_X_e = 4;
                    u_mIDlet_a.notifyDestroyed();
                }
            } else {
                Graphics var4 = var0;
                setClipClamped(var0, 0, 0, u_i_av, u_i_aw);
                setClipClamped(var4, 0, 0, u_i_av, u_i_aw);
                switch (u_i_X_e) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_av, u_i_aw);
                        int var5 = u_i_av * 3 / 4;
                        int var6 = u_i_ab_e;
                        int var7 = u_i_aa_e;
                        int var8 = var5;
                        int var9 = u_i_ay;
                        var4 = var0;
                        if (var7 > var6) {
                            var7 = var6;
//#elif DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700
                    int var7 = (u_i_av - var5) / 2;
                    var1.setColor(16777215);
                    var1.drawRect(var7, var6, var5, 6);
                    var5 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var1.setColor(16711680);
                    var1.fillRect(var7 + 1 + 1, var6 + 1 + 1, var5, 3);
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
                        var0.drawString(u_str_i, u_i_ax, u_i_ay - 5, 33);
                        return;
                    }
                    break;
                case 1:
                    um_b_139(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        var1 = var0;
                        if (u_z_j) {
                            var1.setColor(u_i_b_e);
                            if (u_az_a[0]) {
                                var1.setColor(16744192);
                            }

                            u_i_R_e = 0;
                            var1.fillRect(u_i_as, u_i_at, u_i_aq, u_i_ar + 1);
                            um_a_65(u_i_ap, var1, u_i_ax, u_i_at + (u_i_ar >> 1), 3);
//#else
                    u_i_X_e = 1;
                    u_mIDlet_a.notifyDestroyed();
                }
            } else {
                Graphics var4 = var0;
                setClipClamped(var0, 0, 0, u_i_av, u_i_aw);
                setClipClamped(var4, 0, 0, u_i_av, u_i_aw);
                switch (u_i_X_e) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_av, u_i_aw);
                        int var5 = u_i_av * 3 / 4;
                        int var6 = u_i_ab_e;
                        int var7 = u_i_aa_e;
                        int var8 = var5;
                        int var9 = u_i_ay;
                        var4 = var0;
                        if (var7 > var6) {
                            var7 = var6;
//#endif
                        }

//#if DEV_D900 || DEV_K750 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_ay - var11 - 5, u_i_av, var11 << 1);
                    int var12 = u_i_R_e;
                    u_i_R_e = 0;
                    um_a_65(u_i_I_e, var0, u_i_ax, u_i_ay - var11, 65);
                    u_i_R_e = var12;
                    return;
                case 3:
                    um_b_139(var1);
                    int var13 = u_i_aw * 40 / 100;
                    int var14 = u_i_av;
                    int var15 = u_i_aw - (var13 << 1);
                    int var16 = -220209185;
                    int var17 = var15;
                    int var18 = var14;
                    int var19 = var13;
                    boolean var20 = false;
                    Graphics var21 = var0;
                    int[] var22 = new int[var18 * var17];

                    for (int var23 = 0; var23 < var22.length; var23++) {
                        var22[var23] = var16;
                    }

                    var21.drawRGB(var22, 0, var18, 0, var19, var18, var17, true);
                    var0.setColor(39423);
                    var0.drawRect(0, var13, var14 - 1, u_i_aw - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_aw - (var13 << 1) - 3);
                    um_a_65(u_i_C_e, var0, u_i_ax, u_i_ay, 3);
                    um_c_154(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#elif DEV_L6
                        int var10 = (u_i_av - var8) / 2;
                        var4.setColor(16777215);
                        var4.drawRect(var10, var9, var8, 6);
                        var8 = (var8 - 2 - 2) * var7 / var6 + 1;
                        var4.setColor(16711680);
                        var4.fillRect(var10 + 1 + 1, var9 + 1 + 1, var8, 3);
                        if (u_str_i != null && !u_str_i.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_i, u_i_ax, u_i_ay - 5, 33);
                            return;
                        }
                        break;
                    case 1:
                        um_b_139(var4);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            var4 = var0;
                            if (u_z_j) {
                                var4.setColor(u_i_b_e);
                                if (u_az_a[0]) {
                                    var4.setColor(16744192);
                                }

                                u_i_R_e = 0;
                                var4.fillRect(u_i_as, u_i_at, u_i_aq, u_i_ar + 1);
                                um_a_65(u_i_ap, var4, u_i_ax, u_i_at + (u_i_ar >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_ay - var11 - 5, u_i_av, var11 << 1);
                        int var12 = u_i_R_e;
                        u_i_R_e = 0;
                        um_a_65(u_i_I_e, var0, u_i_ax, u_i_ay - var11, 65);
                        u_i_R_e = var12;
                        return;
                    case 3:
                        um_b_139(var4);
                        int var13 = u_i_aw * 40 / 100;
                        int var14 = u_i_av;
                        var0.setColor(14671839);
                        var0.fillRect(0, var13, var14, u_i_aw - (var13 << 1));
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_aw - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_aw - (var13 << 1) - 3);
                        um_a_65(u_i_C_e, var0, u_i_ax, u_i_ay, 3);
                        um_c_156(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#elif DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700
                        return;
                    }
                    break;
                case 2:
                    int var8 = u_font_a.getHeight();
                    var0.setColor(255);
                    var0.fillRect(0, u_i_ay - var8 - 5, u_i_av, var8 << 1);
                    int var9 = u_i_R_e;
                    u_i_R_e = 0;
                    um_a_65(u_i_I_e, var0, u_i_ax, u_i_ay - var8, 65);
                    u_i_R_e = var9;
                    return;
                case 3:
                    um_b_139(var1);
                    int var10 = u_i_aw * 40 / 100;
                    int var11 = u_i_av;
                    var0.setColor(14671839);
                    var0.fillRect(0, var10, var11, u_i_aw - (var10 << 1));
                    var0.setColor(39423);
                    var0.drawRect(0, var10, var11 - 1, u_i_aw - (var10 << 1) - 1);
                    var0.drawRect(1, var10 + 1, var11 - 3, u_i_aw - (var10 << 1) - 3);
                    um_a_65(u_i_C_e, var0, u_i_ax, u_i_ay, 3);
                    um_c_154(var0);
                case 4:
                default:
                    break;
                case 5:
                    return;
//#else
                        int var10 = (u_i_av - var8) / 2;
                        var4.setColor(16777215);
                        var4.drawRect(var10, var9, var8, 6);
                        var8 = (var8 - 2 - 2) * var7 / var6 + 1;
                        var4.setColor(16711680);
                        var4.fillRect(var10 + 1 + 1, var9 + 1 + 1, var8, 3);
                        if (u_str_i != null && !u_str_i.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_i, u_i_ax, u_i_ay - 5, 33);
                            return;
                        }
                        break;
                    case 1:
                        um_b_139(var4);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            var4 = var0;
                            if (u_z_j) {
                                var4.setColor(u_i_b_e);
                                if (u_az_a[0]) {
                                    var4.setColor(16744192);
                                }

                                u_i_R_e = 0;
                                var4.fillRect(u_i_as, u_i_at, u_i_aq, u_i_ar + 1);
                                um_a_65(u_i_ap, var4, u_i_ax, u_i_at + (u_i_ar >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_ay - var11 - 5, u_i_av, var11 << 1);
                        int var12 = u_i_R_e;
                        u_i_R_e = 0;
                        um_a_65(u_i_I_e, var0, u_i_ax, u_i_ay - var11, 65);
                        u_i_R_e = var12;
                        return;
                    case 3:
                        um_b_139(var4);
                        int var13 = u_i_aw * 40 / 100;
                        int var14 = u_i_av;
                        fillAlphaRect(var0, 0, var13, var14, u_i_aw - (var13 << 1), -220209185);
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_aw - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_aw - (var13 << 1) - 3);
                        um_a_65(u_i_C_e, var0, u_i_ax, u_i_ay, 3);
                        um_c_154(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
//#endif
            }
        }
//#if DEV_D900 || DEV_K750 || DEV_L6 || DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
//#else
    }

    private static void fillAlphaRect(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        int[] var6 = new int[var3 * var4];

        for (int var7 = 0; var7 < var6.length; var7++) {
            var6[var7] = var5;
        }

        var0.drawRGB(var6, 0, var3, 0, var2, var3, var4, true);
//#endif
    }

    private static void um_b_139(Graphics var0) {
        u_z_a_e = true;
        um_a_65(u_i_ap, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P_e) / 2;
        int var2 = getGlyphField(32, u_i_Q_e) / 3;
        u_i_aq = u_i_T_e + var1;
        u_i_ar = u_i_S_e + var2;
        if ((u_i_S_e + u_i_ar) % 2 != 0) {
            u_i_ar++;
        }

        u_i_as = u_i_ax - u_i_aq / 2;
        if (u_ai_e_e[u_i_Z_e] == 4 || u_i_Z_e == u_i_p_e) {
            u_i_at = u_i_f_e - u_i_ar / 2;
        } else if (u_i_Z_e == u_i_l_e || u_i_Z_e == u_i_o_e) {
            u_i_at = u_i_g_e - u_i_ar / 2;
        }

        if (u_az_a[0] && u_i_Z_e == u_i_p_e) {
            u_i_at = u_i_aw * 80 / 100;
        }

        var0.setColor(16777215);
        if (u_az_a[0]) {
            var0.setColor(0);
        }

        var0.fillRect(0, 0, u_i_av, u_i_aw);
        if (u_z_k) {
            Graphics var3 = var0;
            var2 = u_i_e_e;
            if (u_i_aw > 128) {
                drawImage(var3, u_aimage_c[u_i_Z_e], u_i_ax, u_i_e_e, 17);
                var2 += u_aimage_c[u_i_Z_e].getHeight();
            }

            int var4 = var2;
            u_i_R_e = 2;
            um_a_65(u_i_ao_e, var3, u_i_ax, var4, 17);
            int var5 = Math.max(2 * u_i_M_e, u_aaimage_a_e[u_i_ac_e][u_aai_a_e[u_i_ac_e][0]].getHeight());
            u_z_a_e = true;
            um_a_65(u_i_ao_e, null, 0, 0, 0);
            int var6 = var4 + u_i_S_e;
            var4 = var2 = u_i_aw * 7 / 100;
            int var7 = u_i_aw / 2 - var6 << 1;
            int var8 = u_i_aw - u_aimage_b[8].getHeight() - 2 - var6;
            u_i_ae_e = u_i_ad_e;
            if (var7 / var5 >= u_i_ad_e) {
                var6 = var6 + var7 / 2 - u_i_ae_e * var5 / 2;
            } else {
                if (var8 / var5 < u_i_ad_e) {
                    u_i_ae_e = (var8 - var4 * 2) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_ae_e * var5 / 2;
            }

            var8 = var6;
            if (u_i_ae_e < u_i_ad_e) {
                var7 = 16777215;
                if (u_i_af_e > 0) {
                    um_a_97(var3, u_i_ax, var8 - var4, var2, var7, true, false);
                }

                if (u_i_af_e + u_i_ae_e < u_i_ad_e) {
                    um_a_97(var3, u_i_ax, var8 + u_i_ae_e * var5 + var4, var2, var7, true, true);
                }
            }

            var8 = var6 + var5 / 2 + 1;
            u_i_ak_e = u_i_av - 3 * u_aimage_b[5].getWidth();
            if (u_i_av > u_i_aw) {
                u_i_ak_e = u_i_ak_e - u_aimage_b[5].getWidth() / 2;
            }

            u_i_ai_e = (u_i_av >> 1) - (u_i_ak_e >> 1);
            var7 = u_i_av / 100;
            var4 = (var2 = u_i_ai_e + var7) + u_aaimage_a_e[u_i_ac_e][0].getWidth() + var7;

            for (int var9 = u_i_af_e; var9 < u_i_af_e + u_i_ae_e; var9++) {
                int var10 = u_aai_a_e[u_i_ac_e][var9];
                drawImage(var3, u_aaimage_a_e[u_i_ac_e][var10], var2, var8, 6);
                if (u_i_ac_e == 2 || var10 == u_aai_b[u_i_ac_e].length - 1) {
                    u_i_R_e = 2;
                }

                drawBitmapText(getText(u_aai_b[u_i_ac_e][var10]), var3, var4, var8, 6);
                var8 += var5;
            }

            u_i_ah_e = u_i_ag_e - u_i_af_e;
            u_i_aj_e = var6 + var5 * u_i_ah_e;
            u_i_al_e = var5;
            var3.setColor(16545540);
            var3.drawRect(u_i_ai_e, u_i_aj_e, u_i_ak_e, u_i_al_e);
        } else if (u_i_Z_e == u_i_p_e) {
            int var11 = u_i_av / 2;
            var1 = (u_i_aw << 3) / 100;
            drawImage(var0, u_aimage_c[u_i_p_e], var11, var1, 17);
            u_z_a_e = true;
            um_a_65(u_i_q_e, null, 0, 0, 0);
            var2 = u_i_S_e;
            Math.abs((u_i_at - u_aimage_c[u_i_Z_e].getHeight() - var2) / 3);
            if (u_az_a[0]) {
                u_i_R_e = 0;
            }

            drawString(getText(u_i_r_e), var0, u_i_av - (u_aimage_b[4].getWidth() + 8 << 1), u_i_av / 2, u_i_aw * 60 / 100, 3);
        } else if (u_i_Z_e == u_i_l_e) {
            boolean var12 = u_i_aw >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            var2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e_e + var2 * 3 / 5;
            if (u_aimage_c[u_i_l_e].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(u_i_ax + 20, var14, 3, 54);
                var14 += 54;
            } else if (u_aimage_c[u_i_l_e].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(u_i_ax + 14, var14, 2, 37);
                var14 += 37;
            } else if (u_aimage_c[u_i_l_e].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(u_i_ax + 11, var14, 1, 26);
                var14 += 26;
            }

            var14 += u_aimage_c[u_i_l_e].getHeight();
            drawImage(var0, u_aimage_c[u_i_l_e], u_i_ax, var14, 33);
            drawImage(var0, u_image_a, u_i_ax + (u_aimage_c[u_i_l_e].getWidth() >> 1) + 1, var14, 40);
            if (var12) {
                drawImage(var0, u_aimage_b[10], u_i_ax, u_i_e_e, 17);
            }

            if (var13) {
                u_i_R_e = 2;
                int var15 = u_i_at - var14;
                byte var16 = 3;
                if (u_i_M_e << 1 > var15) {
                    var14 += u_i_M_e / 3;
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

                drawString(u_str_h, var0, u_i_av, u_i_ax, var14, var16);
            }
        } else if (u_i_Z_e == u_i_o_e) {
            boolean var17 = u_i_aw >= 128;
            var1 = u_aimage_c[u_i_Z_e].getWidth() * 70 / 100;
            var2 = u_aimage_c[u_i_Z_e].getHeight() >> 1;
            int var18 = (u_i_av >> 1) - (var1 >> 1);
            int var19 = (u_i_aw >> 1) - (var2 >> 1);
            int var20 = var1;
            int var21 = var2;
            boolean var22 = false;
            int var23 = 15812117;
            var2 = 16437549;
            int var24 = var21;
            int var25 = var20;
            int var26 = var19;
            var2 = var18;
            Graphics var27 = var0;
            if (var26 + var24 > u_i_aw) {
                var24 = u_i_aw - var26;
            }

            if (var2 + var25 > u_i_av) {
                var25 = u_i_av - var2;
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                var27.setColor(var29, var30, var31);
                var27.drawLine(var2, var28, var2 + var25, var28);
            }

            int var32 = u_i_aw / 2;
            drawImage(var0, u_aimage_c[u_i_Z_e], u_i_ax, var32, 3);
            if (var17) {
                drawImage(var0, u_aimage_b[10], u_i_ax, u_i_e_e, 17);
            }

            if (u_image_b == null) {
                u_z_a_e = true;
                drawString(getText(u_i_ao_e), null, 0, 0, 0, 0);
                var32 -= u_i_S_e / 2;
                var1 = u_i_R_e;
                u_i_R_e = 0;
                drawString(getText(u_i_ao_e), var0, u_aimage_c[u_i_Z_e].getWidth() / 2, u_i_ax, var32, 17);
                u_i_R_e = var1;
            } else {
                drawImage(var0, u_image_b, u_i_ax, u_i_aw / 2, 3);
            }
        } else {
            u_z_a_e = true;
            drawString(getText(u_i_ao_e), var0, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z_e].getHeight();
            var1 = 0;
            var2 = 0;
            boolean var34 = false;
            if (u_i_T_e > u_i_av - (u_aimage_b[9].getWidth() << 1)) {
                var1 = u_aimage_b[9].getHeight();
            }

            int var35 = var33 + u_i_S_e + var1;
            int var36 = Math.max(0, u_i_aw - var35);
            int var37 = u_i_av <= 176 ? 2 : 0;
            if (u_i_S_e > (u_i_M_e << 1) + var37 && var36 / 3 > (u_i_M_e + var37) / 2) {
                var35 = var33 + (u_i_M_e << 1) + var1;
                var36 = Math.max(0, u_i_aw - var35);
                var34 = true;
            }

            int var38 = var36 / 3;
            if (var1 > 0) {
                var1 = u_i_aw - u_aimage_b[9].getHeight();
                var35 = var33 + u_i_S_e;
                var36 = Math.max(0, u_i_aw - var35);
                if (u_i_S_e > (u_i_M_e << 1) + var37 && var36 / 3 > u_i_S_e - (u_i_M_e + var37 << 1)) {
                    var35 = var33 + (u_i_M_e << 1);
                    var36 = Math.max(0, u_i_aw - var35);
                    var34 = true;
                }

                var33 = var36 / 3;
                if (var33 * 2 + u_i_S_e + u_aimage_c[u_i_Z_e].getHeight() < var1) {
                    var38 = var33;
                }
            }

            var1 = var38;
            var33 = var38;
            drawImage(var0, u_aimage_c[u_i_Z_e], u_i_ax, var33, 17);
            var1 += var38 + u_aimage_c[u_i_Z_e].getHeight();
            if (u_az_a[0]) {
                u_i_R_e = 0;
            }

            if (var34) {
                var2 = -(u_i_M_e / 2);
            }

            drawString(getText(u_i_ao_e), var0, 0, u_i_ax, var1 + var2, 17);
        }

//#if DEV_L6
        um_c_156(var0);
//#else
        um_c_154(var0);
//#endif
        if (u_i_am_e > 1) {
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            byte var42 = 1;
            byte var43 = 3;
            if (u_z_d_e) {
                var40 = 4;
                var42 = 0;
                u_i_W_e++;
            }

            if (u_z_e_e) {
                var41 = 6;
                var43 = 2;
                u_i_W_e++;
            }

            int var44;
            int var45 = (var44 = var39 + 1 + u_aimage_b[var40].getWidth()) - u_aimage_b[var40].getWidth() * 20 / 100;
            drawImage(var0, u_aimage_b[var40], var44, u_i_ay, 10);
            drawImage(var0, u_aimage_b[var42], var45, u_i_ay, 10);
            drawImage(var0, u_aimage_b[var41], u_i_av - var44, u_i_ay, 6);
            drawImage(var0, u_aimage_b[var43], u_i_av - var45, u_i_ay, 6);
            if (u_i_W_e > 4) {
                u_z_d_e = false;
                u_z_e_e = false;
                u_i_W_e = 0;
            }
        }
    }

    private static void um_a_97(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
        var5 = var6 ? -1 : 1;
        if (var3 % 2 == 0) {
            var3--;
        }

        var0.setColor(46319);
        fillTriangle(var0, var1, var2, var1 - (var3 >> 1), var2 + var5 * (var3 >> 1), var1 + (var3 >> 1), var2 + var5 * (var3 >> 1));
        var0.setColor(var4);
        fillTriangle(
            var0, var1, var2 + var5, var1 - (var3 >> 1) + 2, var2 + var5 * (var3 >> 1) - var5, var1 + (var3 >> 1) - 2, var2 + var5 * (var3 >> 1) - var5
        );
    }

//#if DEV_L6
    private static void um_c_156(Graphics var0) {
//#else
    private static void um_c_154(Graphics var0) {
//#endif
        int var1 = u_i_aw - 2;
        int var2 = u_i_c_e;
        int var3 = u_i_av - u_i_d_e;
        if (!u_z_f_e) {
//#if DEV_L6 || DEV_V3
            if (((u_b_a_e = (byte)((u_b_a_e = (byte)(u_b_a_e | 1)) | 2)) & 2) != 0) {
                drawImage(var0, u_aimage_b[8], var2, var1, 36);
//#else
            if (((u_b_a_e = (byte)((u_b_a_e = (byte)(u_b_a_e | 1)) | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var2, var1, 36);
//#endif
            }

//#if DEV_L6 || DEV_V3
            if ((u_b_a_e & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var3, var1, 40);
//#else
            if ((u_b_a_e & 2) != 0) {
                drawImage(var0, u_aimage_b[8], var3, var1, 40);
//#endif
            }
        }
    }

    private static Image recolorPngPalette(byte[] var0, int var1, int var2, int var3, int var4) {
        var1 = 0;

        for (int var5 = 2; var1 == 0 && var5 < var2 + 2; var5++) {
            if ((var0[var5] & 255) == 80 && (var0[var5 + 1] & 255) == 76 && (var0[var5 + 2] & 255) == 84 && (var0[var5 + 3] & 255) == 69) {
                var1 = var5;
            }
        }

        var3 = (var0[var1 - 4] << 24 & 0xFF000000) + (var0[var1 - 3] << 16 & 0xFF0000) + (var0[var1 - 2] << 8 & 0xFF00) + (var0[var1 - 1] & 255);
//#if DEV_S60V2
        var0[var1 + 4 + 3] = 0;
        var0[var1 + 4 + 3 + 1] = -76;
        var0[var1 + 4 + 3 + 2] = -17;
//#else
        var0[var1 + 4 + 3] = (byte)(var4 >> 16 & 0xFF);
        var0[var1 + 4 + 3 + 1] = (byte)(var4 >> 8 & 0xFF);
        var0[var1 + 4 + 3 + 2] = (byte)var4;
//#endif
        byte[] var6 = new byte[var3 + 4];
        System.arraycopy(var0, var1, var6, 0, var3 + 4);
        long[] var7 = new long[256];

        for (int var8 = 0; var8 < 256; var8++) {
            long var9 = var8;

            for (int var10 = 0; var10 < 8; var10++) {
                if ((var9 & 1L) == 1L) {
                    var9 = 3988292384L ^ var9 >> 1;
                } else {
                    var9 >>= 1;
                }
            }

            var7[var8] = var9;
        }

        long var11 = 4294967295L;

        for (int var12 = 0; var12 < var6.length; var12++) {
            var11 = var7[(int)(var11 ^ var6[var12]) & 0xFF] ^ var11 >> 8;
        }

        var11 ^= 4294967295L;
        var0[var1 + 4 + var3] = (byte)((var11 & -16777216L) >> 24);
        var0[var1 + 4 + var3 + 1] = (byte)((var11 & 16711680L) >> 16);
        var0[var1 + 4 + var3 + 2] = (byte)((var11 & 65280L) >> 8);
        var0[var1 + 4 + var3 + 3] = (byte)(var11 & 255L);
        System.gc();
        var2 = var2;
        byte var13 = 2;
        return Image.createImage(var0, var13, var2);
    }

    private static void fillTriangle(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0.fillTriangle(var1, var2, var3, var4, var5, var6);
    }

    private static void drawImage(Graphics var0, Image var1, int var2, int var3, int var4) {
        var0.drawImage(var1, var2, var3, var4);
    }

    private static void setClipClamped(Graphics var0, int var1, int var2, int var3, int var4) {
        var1 = Math.max(var1, 0);
        var2 = Math.max(var2, 0);
        var3 = Math.min(var3, u_i_av);
        var4 = Math.min(var4, u_i_aw);
        var0.setClip(var1, var2, var3, var4);
    }

    public final void run() {
//#if DEV_D900 || DEV_K750 || DEV_U600 || DEV_U8330 || DEV_U8360 || DEV_U880
        while (u_z_g_e) {
            try {
                if (u_str_g != null) {
                    if ((u_str_d = u_str_g) != null && u_str_d.length() > 0) {
                        String var0 = u_str_d;
                        u_str_d = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(var0).toString();

                        try {
                            String var1 = var0;
                            u_mIDlet_a.platformRequest(var1);
                            Thread.sleep(200L);
                        } catch (Exception var2) {
                        }

                        u_i_X_e = 1;
                        u_mIDlet_a.notifyDestroyed();
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
//#elif DEV_S40V2AN5200 || DEV_S40V3AN5000D || DEV_SGHE250 || DEV_SGHJ700
        while (u_z_g_e) {
            try {
                if (u_str_g != null) {
                    if ((u_str_d = u_str_g) != null && u_str_d.length() > 0) {
                        String var0 = u_str_d;
                        u_str_d = null;
                        new StringBuffer().append("urlPlatformRequest = ").append(var0).toString();

                        try {
                            String var1 = var0;
                            u_mIDlet_a.platformRequest(var1);
                            Thread.sleep(2000L);
                        } catch (Exception var2) {
                        }

                        u_i_X_e = 4;
                        u_mIDlet_a.notifyDestroyed();
                    }

                    u_str_g = null;
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
//#else
//#endif
    }

    public final void commandAction(Command var0, Displayable var1) {
        if (u_z_f_e) {
            if (var0 == u_command_a) {
                um_a_41(25);
                return;
            }

            if (var0 == u_command_b) {
                um_a_41(26);
            }
        }
    }

    private static InputStream openResource(String var0) {
        return "a".getClass().getResourceAsStream(var0);
    }

    private static void um_e_165() {
        int var0 = u_i_av;

        try {
            int var1 = u_i_av - 3 * u_aimage_b[5].getWidth();
            if (u_i_av > u_i_aw) {
                var1 -= u_aimage_b[5].getWidth() / 2;
            }

            int var2 = (u_i_av >> 1) - (var1 >> 1);
            int var3 = u_i_av / 100;
            int var4;
            var3 = (var4 = var2 + var3) + u_aaimage_a_e[u_i_ac_e][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception var5) {
        }

        try {
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
                    && (var6 == u_i_s_e || var6 == u_i_u_e || var6 == u_i_y_e || var6 < u_i_q_e || var6 >= u_i_D_e && var6 < u_i_F_e + u_astr_d.length)) {
                    int var7;
                    int var8;
                    label160: {
                        var7 = u_i_av;
                        var8 = 3;
                        int var9;
                        if ((u_astr_c.length <= 1 || var6 < u_i_D_e || var6 >= u_i_D_e + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var6 < u_i_F_e || var6 >= u_i_F_e + u_astr_d.length)) {
                            if (var6 != u_i_s_e && var6 != u_i_u_e && var6 != u_i_y_e) {
                                if (var6 != u_i_q_e - 1) {
                                    break label160;
                                }

                                var9 = u_aimage_c[u_i_o_e] != null ? u_aimage_c[u_i_o_e].getWidth() >> 1 : u_i_av;
                            } else {
                                var8 = 2;
                                var9 = u_i_av - (u_aimage_b[9].getWidth() << 1) - 8;
                            }
                        } else {
                            var9 = var0;
                        }

                        var7 = var9;
                    }

                    String[] var10 = u_astr_f;
                    String var11 = u_astr_f[var6];
                    boolean var12 = true;
                    byte var13 = (byte)var8;
                    var8 = var7;
                    String var14 = var11;
                    String var15 = "";
                    int var16 = 0;
                    int var17 = 0;
                    String var18 = var14;
                    String var19 = "";
                    char[] var20 = var18.toCharArray();

                    for (int var21 = 0; var21 < var18.length(); var21++) {
                        if (var20[var21] == '，' || var20[var21] == '！' || var20[var21] == '？' || var20[var21] == '；' || var20[var21] == '：') {
                            var19 = var19 + var20[var21];
                            var19 = var19 + '|';
                        } else if (var20[var21] == '\b') {
                            var19 = var19 + '|';
                        } else if (var20[var21] == '\n') {
                            var19 = var19 + ' ';
                        } else {
                            var19 = var19 + var20[var21];
                        }
                    }

                    if (u_astr_b[u_i_au].equals("ZH-TW") && var19.indexOf(124) == -1 && var19.indexOf(32) == -1 && var19.length() > 5) {
                        var19 = var19.substring(0, var19.length() >> 1) + "|" + var19.substring(var19.length() >> 1, var19.length());
                    }

                    String var22 = var19;
                    short[] var23 = computeLineBreaks(var19, var8, true);

                    for (int var24 = 0; var24 < var23[0]; var24++) {
                        if (var16 != 0) {
                            var17++;
                            var15 = var15.trim();
                            if (var17 >= var13) {
                                break;
                            }

                            var15 = var15 + "\n";
                        }

                        var15 = var15 + var22.substring(var16, var23[(var24 << 1) + 1]);
                        var16 = var23[(var24 << 1) + 1];
                        if (var22.length() != var16 && var22.charAt(var23[(var24 << 1) + 1]) == '\n') {
                            var16++;
                        }
                    }

                    var10[var6] = var15;
                    u_astr_f[var6] = removeBreakMarks(u_astr_f[var6]);
                }
            }
        } catch (Exception var25) {
        }
    }

    private static short[] computeLineBreaks(String var0, int var1, boolean var2) {
        int var3 = var0.length();
        short var4 = 0;
        int var5 = 1;
        int var6 = 0;
        char var7 = '\u0000';
        boolean var8 = false;
        short var9 = 0;

        for (int var10 = 0; var10 < var3; var10++) {
            if ((var7 = var0.charAt(var10)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var7, u_i_P_e));
                int var11 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), u_i_P_e) > var1) {
                    var6 = var11;
                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)var4;
                    var4 = 0;
                }

                if (var4 > var1) {
                    var8 = false;

                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_e))) {
                        var12--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && var0.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

                    if (var13 == 1 && var10 == var3 - 2) {
                        var6 = var11;
                    } else {
                        var10 = --var6;
                    }

                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var7 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var7, u_i_P_e));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var4 > var1) {
                    var8 = false;

                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_e))) {
                        var14--;
                    }

                    while (var6 < var3 && var0.charAt(var6) == ' ') {
                        var6++;
                    }

                    var10 = --var6;
                    u_as_b_e[var5++] = (short)(var6 + 1);
                    u_as_b_e[var5++] = (short)var4;
                    var4 = 0;
                }
            } else if (var7 == '\n') {
                u_as_b_e[var5++] = (short)var10;
                u_as_b_e[var5++] = var4;
                var4 = 0;
                var9 = 0;
            } else {
                int var15 = getGlyphField(var7, u_i_P_e) + u_i_h_e;
                var9 = (short)(var9 + var15);
                if ((var4 = (short)(var4 + var15)) > var1 && var8) {
                    var8 = false;

                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_e))) {
                        var16--;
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

    private static String removeBreakMarks(String var0) {
        String var1 = "";
        char[] var2 = var0.toCharArray();

        for (int var3 = 0; var3 < var0.length(); var3++) {
            if (var2[var3] != '|') {
                var1 = var1 + var2[var3];
            }
        }

        return var1;
    }
}
