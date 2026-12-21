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
    private static String u_str_a_d = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a_d;
    private static String u_str_c = "";
    private static String u_str_d;
    private static Font u_font_a;
    private static int u_i_a_d = 13568256;
    private static int u_i_b_d = 2;
    private static int u_i_c_d = 2;
    private static int u_i_d_d;
    private static int u_i_e_d;
    private static int u_i_f_d;
    private static int u_i_g_d = 0;
    private static boolean[] u_az_a_d = new boolean[1];
    private static int[] u_ai_a_d = new int[1];
    private static int u_i_h_d;
    private static int u_i_i_d = -1;
    private static int u_i_j_d = 8;
    private static int u_i_k_d;
    private static int u_i_l_d;
    private static int u_i_m_d;
    private static int u_i_n_d;
    private static int u_i_o_d;
    private static int u_i_p_d;
    private static int u_i_q_d;
    private static int u_i_r_d;
    private static int u_i_s_d;
    private static int u_i_t_d;
    private static int u_i_u_d;
    private static int u_i_v_d;
    private static int u_i_w_d;
    private static int u_i_x_d;
    private static int u_i_y_d;
    private static int u_i_z_d;
    private static int u_i_A_d;
    private static int u_i_B_d = 14;
    private static int u_i_C_d;
    private static int[] u_ai_b_d;
    private static int u_i_D_d;
    private static byte[] u_ab_a_d;
    private static int u_i_E_d;
    private static int u_i_F_d = 1;
    private static int u_i_G_d = 2;
    private static int u_i_H_d = 3;
    private static Image[] u_aimage_a;
    private static int u_i_I_d;
    private static int[] u_ai_c_d;
    private static int u_i_J_d;
    private static int u_i_K_d;
    private static boolean u_z_a_d;
    private static final String[] u_astr_a = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String u_str_e;
    private static boolean u_z_b_d;
    private static boolean u_z_c_d;
    private static String[] u_astr_b = new String[0];
    private static String[] u_astr_c;
    private static String[] u_astr_d;
    private static String[] u_astr_e;
    private static int u_i_L_d;
    private static int u_i_M_d;
    private static String[] u_astr_f;
    private static short[] u_as_a_d;
    private static int u_i_N_d;
    private static boolean u_z_d_d;
    private static boolean u_z_e_d;
    private static MIDlet u_mIDlet_a;
    private static boolean u_z_f_d = false;
    private static int u_i_O_d;
    private static int u_i_P_d;
    private static int u_i_Q_d;
    private static int u_i_R_d;
    private static int u_i_S_d;
    private static Image[] u_aimage_b;
    private static Image[] u_aimage_c;
    private static Image u_image_a;
    private static Image u_image_b;
    private static Image[] u_aimage_d;
    private static Image[][] u_aaimage_a_d;
    private static String[][] u_aastr_a;
    private static int[][] u_aai_a_d;
    private static int[][] u_aai_b;
    private static int[] u_ai_d_d;
    private static int u_i_T_d;
    private static int u_i_U_d;
    private static int u_i_V_d;
    private static int u_i_W_d;
    private static int u_i_X;
    private static int u_i_Y;
    private static int u_i_Z;
    private static int u_i_aa;
    private static int u_i_ab;
    private static int u_i_ac;
    private static int u_i_ad = -1;
    private static String[] u_astr_g;
    private static int[] u_ai_e_d;
    private static boolean[] u_az_b;
    private static int u_i_ae = 0;
    private static int u_i_af;
    private static boolean u_z_g;
    private static byte u_b_a_d;
    private static boolean u_z_h;
    private static int u_i_ag;
    private static int u_i_ah;
    private static int u_i_ai;
    private static int u_i_aj;
    private static int u_i_ak;
    private static String u_str_f;
    private static String u_str_g;
    private static String u_str_h = "";
    private static int u_i_al;
    private static int u_i_am;
    private static int u_i_an;
    private static int u_i_ao;
    private static int u_i_ap = 0;
    private static short[] u_as_b_d = new short[50];

    private static boolean openDataTable() {
        um_a_2();

        try {
            InputStream var0 = null;
            u_ai_b_d = new int[u_i_C_d = (u_i_C_d = (var0 = openResource("/dataIGP")).read() & 0xFF) + ((var0.read() & 0xFF) << 8)];

            for (int var1 = 0; var1 < u_i_C_d; var1++) {
                u_ai_b_d[var1] = var0.read() & 0xFF;
                u_ai_b_d[var1] = u_ai_b_d[var1] + ((var0.read() & 0xFF) << 8);
                u_ai_b_d[var1] = u_ai_b_d[var1] + ((var0.read() & 0xFF) << 16);
                u_ai_b_d[var1] = u_ai_b_d[var1] + ((var0.read() & 0xFF) << 24);
            }

            var0.close();
            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    private static void um_a_2() {
        u_ai_b_d = null;
        u_i_C_d = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < u_i_C_d - 1) {
            int var1;
            if ((var1 = u_ai_b_d[var0 + 1] - u_ai_b_d[var0]) == 0) {
                return null;
            }

            byte[] var2 = null;

            try {
                InputStream var3 = null;
                (var3 = openResource("/dataIGP")).skip(2 + 4 * u_i_C_d + u_ai_b_d[var0]);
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
        return (var0[u_i_D_d++] & 0xFF) + ((var0[u_i_D_d++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] var0) {
        int var1;
        byte[] var2 = new byte[var1 = readU16(var0)];
        System.arraycopy(var0, u_i_D_d, var2, 0, var1);
        u_i_D_d += var1;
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
        if (u_i_ap != 0) {
            if (var1 != 0 && var1 != u_i_F_d) {
                return u_ab_a_d[var0 * 6 + var1] & 0xFF;
            }

            int var2 = u_ab_a_d[var0 * 6 + var1] & 255;
            var0 = u_ab_a_d[var0 * 6 + var1 + 1] & 255;
            return 0 | (var0 & 0xFF) << 8 | var2 & 0xFF;
        } else {
            return u_ab_a_d[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void um_a_27(int var0, Graphics var1, int var2, int var3, int var4) {
        um_a_45(getText(var0), var1, var2, var3, var4);
    }

    private static void um_a_45(String var0, Graphics var1, int var2, int var3, int var4) {
        drawBitmapText(var0, var1, var2, var3, var4);
    }

    private static void drawBitmapText(String var0, Graphics var1, int var2, int var3, int var4) {
        u_ai_c_d[0] = 0;
        u_i_K_d = 0;
        int var5 = 0;
        boolean var6 = false;
        boolean var7 = false;
        int var8 = var0.length();
        int var9 = 0;
        if (u_i_al <= 176 && u_ai_e_d[u_i_Q_d] == 4) {
            var9 += 2;
        }

        for (int var10 = 0; var10 < var8; var10++) {
            char var11;
            if ((var11 = var0.charAt(var10)) != '\n' || var5 >= 10) {
                if (var11 != '\\' || var0.charAt(++var10) != 'N') {
                    if (var11 != 0 && var11 != 1) {
                        u_ai_c_d[var5] = u_ai_c_d[var5] + getGlyphField(var11, u_i_G_d) + u_i_g_d;
                    }
                    continue;
                }
            }

            u_ai_c_d[var5] = u_ai_c_d[var5] - u_i_g_d;
            if (u_ai_c_d[var5] > u_i_K_d) {
                u_i_K_d = u_ai_c_d[var5];
            }

            u_ai_c_d[++var5] = 0;
        }

        u_ai_c_d[var5] = u_ai_c_d[var5] - u_i_g_d;
        if (u_ai_c_d[var5] > u_i_K_d) {
            u_i_K_d = u_ai_c_d[var5];
        }

        u_i_J_d = (var5 + 1) * u_i_E_d + var5 * var9;
        if (u_z_a_d) {
            u_z_a_d = false;
        } else {
            var3 += var9 * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
                var3 -= u_i_J_d;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_J_d >> 1;
            }

            int var12 = var2;
            var6 = true;
            var7 = false;
            setClipClamped(var1, 0, 0, u_i_al, u_i_am);

            for (int var13 = 0; var13 < var8; var13++) {
                char var14 = var0.charAt(var13);
                if (var6) {
                    var12 = var2;
                    if ((var4 & 8) != 0) {
                        var12 -= u_ai_c_d[var5];
                    } else if ((var4 & 1) != 0) {
                        var12 -= u_ai_c_d[var5] >> 1;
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
                            var12 -= getGlyphField(var15, u_i_G_d) + u_i_g_d >> 1;
                        }

                        if (var14 == ' ') {
                            var12 += getGlyphField(var14, u_i_G_d) + u_i_g_d >> 1;
                            continue;
                        }
                    }

                    setClipClamped(var1, var12, var3, getGlyphField(var14, u_i_G_d), getGlyphField(var14, u_i_H_d));
                    Image var16 = u_aimage_a[u_i_I_d];
                    int var17 = getGlyphField(var14, 0);
                    int var18 = getGlyphField(var14, u_i_F_d);
                    int var19 = getGlyphField(var14, u_i_G_d);
                    int var20 = getGlyphField(var14, u_i_H_d);
                    int var21 = var3;
                    int var22 = var12;
                    int var23 = var20;
                    int var24 = var19;
                    var1.drawRegion(var16, var17, var18, var24, var23, 0, var22, var21, 20);
                    var12 += getGlyphField(var14, u_i_G_d) + u_i_g_d;
                    continue;
                }

                var3 += u_i_E_d + var9 - 1;
                var5++;
                var6 = true;
                var7 = true;
            }

            setClipClamped(var1, 0, 0, u_i_al, u_i_am);
            u_i_I_d = 1;
        }
    }

    public static void um_a_54(MIDlet var0, Canvas var1) {
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(var1)
            .append(", screenWidth = ")
            .append(128)
            .append(", screenHeight = ")
//#if DEV_S40V2AN6101
            .append(160)
//#else
            .append(128)
//#endif
            .append(", cmdListener = ")
            .append((Object)null)
            .append(")");
        u_i_al = 128;
//#if DEV_S40V2AN6101
        u_i_am = 160;
//#else
        u_i_am = 128;
//#endif
        u_i_an = u_i_al >> 1;
        u_i_ao = u_i_am >> 1;
        u_i_d_d = u_i_am * 5 / 100;
        u_i_e_d = u_i_am / 2;
        u_i_f_d = u_i_am * 93 / 100;
        if (2 > u_i_al) {
            u_i_b_d = 2;
        }

        if (2 > u_i_al) {
            u_i_c_d = 2;
        }

        if (u_mIDlet_a == null && var1 != null) {
            u_mIDlet_a = var0;
            um_b_71();
            String var2 = u_str_b;
            new StringBuffer().append(var2).append("");
        }
    }

    private static boolean um_a_36(String var0) {
        String var1;
        return var0 == null
            ? false
            : (var1 = var0.trim()).length() != 0
                && var1.toUpperCase().compareTo("DEL") != 0
                && var1.toUpperCase().compareTo("NO") != 0
                && var1.toUpperCase().compareTo("0") != 0;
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

                    String var6 = var0.substring(var4, var5);
                    Object var7 = null;
                    if ((var3 = var6.trim()).length() == 0 || var3.compareTo("0") == 0 || var3.toUpperCase().compareTo("NO") == 0) {
                        var3 = "";
                    } else if (var3.toUpperCase().compareTo("DEL") != 0 && var1.compareTo("OP") != 0) {
                        int var8;
                        if ((var8 = var2.indexOf("XXXX")) >= 0) {
                            var3 = var2.substring(0, var8) + var3 + var2.substring(var8 + "XXXX".length());
                        } else {
                            var3 = var2;
                        }
                    }
                }
            }
        } catch (Exception var9) {
            var3 = "";
        }

        return var3;
    }

    private static void registerPage(int var0, String var1, int var2, String var3, String var4) {
        try {
            String var5 = null;
            if (u_z_c_d) {
                var5 = var3;
                var5 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var5), var1, var4);
            } else {
                var5 = "URL-" + var1;
                var5 = u_mIDlet_a.getAppProperty(var5);
            }

            if (um_a_36(var5) && (var5.toUpperCase().compareTo("NO") != 0 || var5.toUpperCase().compareTo("0") != 0)) {
                u_az_b[var0] = true;
                u_astr_g[var0] = var5;
                if (u_az_b[var0] && var0 != u_i_k_d) {
                    u_i_ae++;
                    u_ai_e_d[var0] = 4;
                    if (u_z_b_d) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ae < 10 ? "0" : "") + u_i_ae;
                    }
                }
            }
        } catch (Exception var6) {
        }
    }

    private static void registerItemList(int var0, String[] var1, int var2, String var3) {
        int var4 = var1.length;
        u_aastr_a[var0] = new String[var4];
        u_aai_a_d[var0] = new int[var4];
        u_aai_b[var0] = new int[var4];
        int var5 = 0;
        if (!u_az_a_d[0]) {
            String var6 = "";
            if (u_z_c_d) {
                try {
                    String var7 = var3;
                    var3 = u_mIDlet_a.getAppProperty(var7);
                    if (var0 != 2) {
                        var6 = u_str_e;
                    } else if (u_str_h.length() > 0 && u_z_b_d) {
                        var6 = u_str_h + "&ctg=XXXX";
                    } else if (u_str_h.length() > 0) {
                        var6 = u_str_h;
                    }
                } catch (Exception var8) {
                }
            }

            for (int var9 = 0; var9 < var1.length; var9++) {
                try {
                    String var10 = "";
                    if (var0 != 2 && var9 == var4 - 1) {
                        if (!u_z_c_d) {
                            var10 = u_astr_a[var0];
                            var10 = u_mIDlet_a.getAppProperty(var10);
                        } else if (u_str_h.length() > 0) {
                            var10 = "IGP-CATEGORIES";
                            var10 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var10), var1[var9], u_str_h + (u_z_b_d ? "&ctg=XXXX" : ""));
                        }
                    } else if (u_z_c_d) {
                        if (var1[var9].compareTo("GLDT") == 0) {
                            var10 = resolveTemplateUrl(var3, var1[var9], u_str_e);
                        } else if (var1[var9].compareTo("CATALOG") == 0) {
                            var10 = u_str_h;
                        } else {
                            var10 = resolveTemplateUrl(var3, var1[var9], var6);
                        }
                    } else {
                        var10 = u_astr_a[var0] + "-" + var1[var9];
                        var10 = u_mIDlet_a.getAppProperty(var10);
                    }

                    if (um_a_36(var10)) {
                        u_aastr_a[var0][var5] = var10;
                        u_aai_a_d[var0][var5++] = var9;
                        int var11 = var2 - (var1.length - 1) + var9;
                        u_aai_b[var0][var9] = var11;
                    }
                } catch (Exception var12) {
                }
            }

            if (var5 > 0) {
                u_az_b[u_i_l_d + var0] = true;
                u_ai_d_d[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] var0) {
        String[] var1 = new String[readU16(var0)];

        for (int var2 = 0; var2 < var1.length; var2++) {
            int var3 = readU16(var0);
            var1[var2] = new String(var0, u_i_D_d, var3);
            u_i_D_d += var3;
        }

        return var1;
    }

    private static void um_b_71() {
        String[] var0;
        try {
            boolean var1 = openDataTable();
            boolean var2 = false;
            if (!var1) {
                u_z_f_d = false;
                return;
            }

            byte[] var3;
            readU16(var3 = readDataEntry(0));
            int var4 = readU16(var3);
            u_i_D_d += var4;
            u_astr_b = readStringArray(var3);
            var0 = readStringArray(var3);
            u_astr_c = readStringArray(var3);
            u_astr_d = readStringArray(var3);
            u_astr_e = readStringArray(var3);

            for (int var5 = 0; var5 < u_az_a_d.length; var5++) {
                u_az_a_d[var5] = readU16(var3) == 1;
            }

            try {
                int var6 = readU16(var3);
                if ((u_str_c = new String(var3, u_i_D_d, var6)).equals("2.1z")) {
                    u_i_ap = 2;
                    u_i_F_d = 2;
                    u_i_G_d = 4;
                    u_i_H_d = 5;
                }

                if (!u_str_c.startsWith(u_str_a_d)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_d);
                }
            } catch (Exception var7) {
                u_z_f_d = false;
            }

            um_a_2();
        } catch (Exception var8) {
            u_z_f_d = false;
            return;
        }

        String[] var9 = var0;
        int var10 = (var0.length - 1 > 0 ? var9.length - 1 : 0) + 4;
        u_i_p_d = ++var10;
        int var11 = u_i_v_d = (u_i_u_d = (u_i_t_d = (u_i_s_d = (u_i_r_d = (u_i_q_d = var10 + 1) + 1) + 1) + 1) + 1 + 1 + 1 + 1) + 1 + 1 + 1 + 1;
        if (u_astr_c.length > 1) {
            u_i_x_d = (u_i_w_d = var11 + 1) + (u_astr_c.length - 1);
        } else {
            u_i_x_d = var11 + 1;
        }

        int var12 = u_i_x_d;
        if (u_astr_d.length > 1) {
            u_i_z_d = (u_i_y_d = var12 + 1) + (u_astr_d.length - 1);
        } else {
            u_i_z_d = var12 + 1;
        }

        u_i_A_d = u_i_z_d + 1 + 1;
        u_aimage_d = new Image[u_i_L_d = var0.length];
        u_i_M_d = u_i_L_d + 1 + 1 + 1 + 1 + (u_az_a_d[0] ? 1 : 0);

        for (int var13 = 0; var13 < u_az_a_d.length; var13++) {
            if (u_az_a_d[var13]) {
                u_ai_a_d[var13] = ++u_i_j_d;
            } else {
                u_ai_a_d[var13] = --u_i_i_d;
            }
        }

        u_i_h_d = ++u_i_j_d;
        u_astr_g = new String[u_i_M_d];
        u_az_b = new boolean[u_i_M_d];
        u_ai_e_d = new int[u_i_M_d];

        for (int var14 = 0; var14 < u_az_b.length; var14++) {
            u_az_b[var14] = false;
        }

        u_i_o_d = (u_i_n_d = (u_i_m_d = (u_i_l_d = (u_i_k_d = u_i_L_d) + 1) + 1) + 1) + 1;
        u_aastr_a = new String[3][];
        u_aai_a_d = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d_d = new int[3];

        try {
            String var15 = "URL-TEMPLATE-GAME";
            u_str_e = u_mIDlet_a.getAppProperty(var15).trim();
            u_z_c_d = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_d = true;
            }
        } catch (Exception var16) {
        }

        for (int var17 = 0; var17 < u_i_L_d; var17++) {
            registerPage(var17, var0[var17], 7, "IGP-PROMOS", u_str_e);
        }

        var9 = null;

        try {
            String var18 = "URL-OPERATOR";
            String var19;
            if (um_a_36(var19 = u_mIDlet_a.getAppProperty(var18).trim())) {
                u_str_h = var19;
            }

            var18 = "URL-PT";
            u_str_f = u_mIDlet_a.getAppProperty(var18);
        } catch (Exception var20) {
        }

        if (!u_az_a_d[0]) {
            if (u_z_c_d) {
                if (um_a_36(u_str_h)) {
                    registerPage(u_i_L_d, "PROMO", 7, "IGP-CATEGORIES", u_str_h + (u_z_b_d ? "&ctg=XXXX" : ""));
                }
            } else {
                String var21 = "URL-PROMO";
                String var22;
                if ((var22 = u_mIDlet_a.getAppProperty(var21)) != null) {
                    var21 = "URL-PROMO";
                    if (um_a_36(u_mIDlet_a.getAppProperty(var21))) {
                        u_astr_g[u_i_k_d] = var22;
                        u_az_b[u_i_k_d] = true;
                        u_ai_e_d[u_i_k_d] = 5;
                    }
                }
            }
        }

        registerItemList(0, u_astr_c, u_i_x_d, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_z_d, "IGP-BS");
        if (!u_az_a_d[0]) {
            if (u_z_c_d) {
                String var23 = "IGP-CATEGORIES";
                if (um_a_36(resolveTemplateUrl(u_mIDlet_a.getAppProperty(var23), "OP", u_str_h))) {
                    if (um_a_36(u_str_h)) {
                        u_az_b[u_i_n_d] = true;
                    }

                    u_astr_g[u_i_n_d] = u_str_h;
                }
            } else if (um_a_36(u_str_h)) {
                u_astr_g[u_i_n_d] = u_str_h;
                u_az_b[u_i_n_d] = true;
            }

            if (u_az_b[u_i_n_d] && u_z_b_d) {
                u_astr_g[u_i_n_d] = u_astr_g[u_i_n_d] + "&ctg=CCTL";
            }
        }

        if (u_az_a_d[0]) {
            try {
                if (um_a_36(u_str_h)) {
                    u_astr_g[u_i_o_d] = u_str_h;
                    u_az_b[u_i_o_d] = true;
                }
            } catch (Exception var24) {
            }
        }

        if ((u_i_ad = countAvailablePages()) > 0) {
            u_z_f_d = true;
        }

        new StringBuffer().append("isAvailable = ").append(u_z_f_d);
    }

    public static int getAvailabilityStatus() {
        if (!u_z_f_d) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
    }

    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void um_a_35(String var0) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        if (0 < u_astr_b.length) {
            u_str_g = var0;
            u_i_R_d = -1;
            u_i_O_d = 0;
            u_i_Q_d = 0;
            u_i_W_d = 0;
            u_i_X = 0;
            u_ai_c_d = new int[10];
            u_font_a = Font.getFont(0, 0, 8);
            u_b_a_d = 0;
        }

        u_i_S_d = 4;
        RecordStore var1 = null;

        try {
            var1 = RecordStore.openRecordStore("igp19", false);
        } catch (Exception var2) {
            try {
                var1 = RecordStore.openRecordStore("igp19", true);
            } catch (Exception var3) {
            }
        }

        try {
            if (var1 != null) {
                var1.closeRecordStore();
            }
        } catch (Exception var4) {
        }

        u_i_Q_d = findFirstAvailablePage();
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
        if (u_str_f != null) {
            int var0;
            if ((var0 = u_str_f.length()) <= 0) {
                u_str_f = null;
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String var6 = "";
                u_str_f = u_str_f.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = u_str_f.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        var6 = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_f.charAt(var7 + 1) == 'n' || u_str_f.charAt(var7 + 1) == 'N')) {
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
                        var3 += getGlyphField(var8, u_i_G_d);
                        if (var8 == ' ') {
                            var2 = var6.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= u_i_al) {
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

                if (var6 != null && !um_a_36(var6)) {
                    var6 = null;
                }

                u_str_f = var6;
            }
        }
    }

    private static void um_a_9(int var0) {
        byte[] var1 = null;
        u_i_D_d = 0;
        switch (var0) {
            case -1:
                u_aimage_b = new Image[u_i_B_d];
                u_aimage_c = new Image[u_i_M_d];
                (u_aaimage_a_d = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a_d[1] = new Image[u_astr_d.length];
                u_aaimage_a_d[2] = new Image[u_astr_e.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                var1 = readDataEntry(var0);
                boolean var2 = false;
                readU16(var1);
                u_astr_f = new String[var0 = readU16(var1)];
                byte[] var3 = new byte[var0];
                System.arraycopy(var1, u_i_D_d, var3, 0, var0);
                u_i_D_d += var0;
                readU16(var1);
                int var4;
                u_as_a_d = new short[var4 = var1[u_i_D_d++] & 0xFF | (var1[u_i_D_d++] & 255) << 8];

                for (int var5 = 0; var5 < var4 - 1; var5++) {
                    u_as_a_d[var5] = (short)((var1[u_i_D_d++] & 255) + ((var1[u_i_D_d++] & 255) << 8));
                }

                u_as_a_d[var4 - 1] = (short)var0;

                for (int var6 = 0; var6 < var4; var6++) {
                    var0 = var6 == 0 ? 0 : u_as_a_d[var6 - 1] & 65535;
                    int var7;
                    if ((var7 = (u_as_a_d[var6] & '\uffff') - var0) != 0) {
                        try {
                            u_astr_f[var6] = new String(var3, var0, var7, "UTF-8");
                        } catch (Exception var8) {
                        }
                    }
                }

                return;
            case 2:
                u_aimage_a = new Image[3];
                byte[] var9 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var9, 0, var1.length);
                var0 = readU16(var1);
                u_i_D_d = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var9, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(var9, 2, var0, 1, 16711680);
                int var10 = readU16(var1);
                u_ab_a_d = new byte[(readU16(var1) + 1) * (4 + u_i_ap)];
                var0 = var10 / (6 + u_i_ap);

                for (int var11 = 0; var11 < var0; var11++) {
                    int var12 = readU16(var1);
                    int var13 = 0;
                    var13 = var12 * (4 + u_i_ap);
                    System.arraycopy(var1, u_i_D_d, u_ab_a_d, var13, 4 + u_i_ap);
                    u_i_D_d = u_i_D_d + 4 + u_i_ap;
                }

                u_i_g_d = (u_i_E_d = u_ab_a_d[32 * (4 + u_i_ap) + u_i_H_d]) == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                var1 = readDataEntry(var0);

                for (int var14 = 0; var14 < u_i_B_d; var14++) {
                    if (var14 != 13 && var14 != 12) {
                        u_aimage_b[var14] = readImage(var1);
                    }
                }

                return;
            case 4:
                var1 = readDataEntry(var0);
                u_i_D_d = 0;

                for (int var15 = 0; var15 <= u_i_Q_d; var15++) {
                    if (var15 == u_i_Q_d) {
                        u_aimage_c[u_i_Q_d] = readImage(var1);
                    } else {
                        var0 = readU16(var1);
                        u_i_D_d += var0;
                    }
                }

                return;
            case 5:
                byte[] var16 = readBlock(var1 = readDataEntry(var0));
                int var17 = var16.length;
                boolean var18 = false;
                u_aimage_c[u_i_k_d] = Image.createImage(var16, 0, var17);
                u_image_a = readImage(var1);
                return;
            case 6:
            case 7:
                int var19 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
                int var20 = var0 == 6 ? 0 : 1;
                var1 = readDataEntry(var0);

                int var21;
                for (var21 = 0; var21 < var19; var21++) {
                    u_aaimage_a_d[var20][var21] = readImage(var1);
                }

                u_aaimage_a_d[var20][var21] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_l_d : u_i_m_d] = u_aimage_b[10];
                return;
            case 8:
                var1 = readDataEntry(var0);
                u_aimage_c[u_i_n_d] = readImage(var1);
                if ((u_astr_b[0].equals("JP") || u_astr_b[0].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(var1);
                    return;
                }
                break;
            default:
                if (var0 == u_ai_a_d[0]) {
                    var1 = readDataEntry(var0);
                    u_aimage_c[u_i_o_d] = readImage(var1);
                    return;
                }

                if (var0 == u_i_h_d) {
                    um_a_2();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < u_aaimage_a_d.length; var1++) {
            if (u_aaimage_a_d[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_d[var1].length; var2++) {
                    u_aaimage_a_d[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
        }

        u_image_a = null;
        u_image_b = null;
        if (var0) {
            um_a_2();
            u_ab_a_d = null;
            u_aimage_a = null;

            for (int var4 = 0; var4 < u_i_B_d; var4++) {
                u_aimage_b[var4] = null;
            }

            u_aimage_b = null;
            u_as_a_d = null;
            u_astr_f = null;
            u_ai_c_d = null;
            u_str_g = null;
            u_aimage_c = null;
            u_aaimage_a_d = null;

            for (int var5 = 0; var5 < u_aimage_d.length; var5++) {
                u_aimage_d[var5] = null;
            }
        }

        System.gc();
    }

    public static boolean um_a_10(int var0) {
        if (!u_z_f_d) {
            return true;
        }

        u_i_P_d = var0;
        switch (u_i_O_d) {
            case 0:
                if (u_i_R_d >= u_i_S_d) {
                    um_e_104();
                    u_i_O_d = 1;
                    um_d_100();
                } else {
                    um_a_9(u_i_R_d);
                }

                u_i_R_d++;
                break;
            case 1:
                switch (u_i_P_d) {
                    case 21:
                        if (u_z_h && u_i_X > 0 && --u_i_X - u_i_W_d < 0) {
                            u_i_W_d--;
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
                        if (u_i_ad <= 1) {
                            return false;
                        }

                        if (u_i_Q_d == 0) {
                            u_i_Q_d = u_i_M_d - 1;
                        } else {
                            u_i_Q_d--;
                        }

                        while (!u_az_b[u_i_Q_d]) {
                            if (u_i_Q_d == 0) {
                                u_i_Q_d = u_i_M_d - 1;
                            } else {
                                u_i_Q_d--;
                            }
                        }

                        u_z_d_d = true;
                    case 24:
                        if (u_i_ad > 1) {
                            if (!u_z_d_d) {
                                if (u_i_Q_d == u_i_M_d - 1) {
                                    u_i_Q_d = 0;
                                } else {
                                    u_i_Q_d++;
                                }

                                while (!u_az_b[u_i_Q_d]) {
                                    if (u_i_Q_d == u_i_M_d - 1) {
                                        u_i_Q_d = 0;
                                    } else {
                                        u_i_Q_d++;
                                    }
                                }

                                u_z_e_d = true;
                            }

                            u_i_W_d = 0;
                            u_i_X = 0;
                            um_d_100();
                        }

                        return false;
                    case 25:
                    case 27:
                        u_i_O_d = 6;
                        return false;
                    case 26:
                        u_i_O_d = 4;
                        return false;
                    case 32:
                        if (u_z_h && u_i_X < u_i_U_d - 1 && ++u_i_X - u_i_W_d >= u_i_V_d) {
                            u_i_W_d++;
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                openDataTable();
                var0 = u_i_Q_d;
                um_a_9(
                    u_i_R_d = u_ai_e_d[var0] == 4
                        ? u_ai_e_d[var0]
                        : (var0 == u_i_k_d ? 5 : (var0 == u_i_l_d ? 6 : (var0 == u_i_m_d ? 7 : (var0 == u_i_n_d ? 8 : (var0 == u_i_o_d ? u_ai_a_d[0] : -1)))))
                );
                um_a_2();
                um_e_104();
                u_i_O_d = 1;
                break;
            case 3:
                switch (u_i_P_d) {
                    case 25:
                        u_str_d = null;
                        return false;
                    case 26:
                        u_i_O_d = 1;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                return true;
            case 5:
            default:
                break;
            case 6:
                String var1 = null;
                var1 = u_astr_g[u_i_Q_d];
                if (u_z_h) {
                    var1 = u_aastr_a[u_i_T_d][u_i_X];
                }

                if (var1 != null && var1.length() > 0) {
                    if (u_z_b_d) {
                        int var2;
                        if ((var2 = var1.indexOf("&lg=")) == -1) {
                            var1 = var1 + "&lg=" + u_astr_b[0];
                        } else {
                            var1 = var1.substring(0, var2) + "&lg=" + u_astr_b[0] + var1.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    u_str_d = var1;
                }
        }

        return false;
    }

    private static void um_d_100() {
        u_i_O_d = 2;
        u_i_af = u_i_Q_d;
        u_i_X = 0;
        u_i_U_d = 0;
        u_i_W_d = 0;
        u_z_h = false;
        u_z_g = u_astr_g[u_i_Q_d] != null && u_astr_g[u_i_Q_d].length() > 0 && u_astr_g[u_i_Q_d].compareTo("DEL") != 0;
        if (u_i_Q_d == u_i_l_d) {
            u_i_T_d = 0;
            u_z_h = true;
            u_z_g = false;
        }

        if (u_i_Q_d == u_i_m_d) {
            u_i_T_d = 1;
            u_z_h = true;
            u_z_g = false;
        }

        if (u_i_Q_d == u_i_n_d || u_i_Q_d == u_i_o_d) {
            u_z_g = true;
        }

        u_i_ag = u_i_r_d;
        if (u_ai_e_d[u_i_Q_d] == 4) {
            u_i_ag = u_i_s_d;
        }

        if (u_z_h) {
            u_i_U_d = u_ai_d_d[u_i_T_d];
        }
    }

    public static void um_a_47(Graphics var0) {
        if (u_z_f_d) {
            if (u_str_d != null) {
                if (u_str_d != null && u_str_d.length() > 0) {
                    String var1 = u_str_d;
                    u_str_d = null;
                    new StringBuffer().append("urlPlatformRequest = ").append(var1);

                    try {
                        String var2 = var1;
                        u_mIDlet_a.platformRequest(var2);
                        Thread.sleep(2000L);
                    } catch (Exception var3) {
                    }

                    u_i_O_d = 4;
                    u_mIDlet_a.notifyDestroyed();
                }
            } else {
                Graphics var4 = var0;
                setClipClamped(var0, 0, 0, u_i_al, u_i_am);
                setClipClamped(var4, 0, 0, u_i_al, u_i_am);
                switch (u_i_O_d) {
                    case 0:
                        var0.setColor(0);
                        var0.fillRect(0, 0, u_i_al, u_i_am);
                        int var5 = u_i_al * 3 / 4;
                        int var6 = u_i_S_d;
                        int var7 = u_i_R_d;
                        int var8 = var5;
                        int var9 = u_i_ao;
                        var4 = var0;
                        if (var7 > var6) {
                            var7 = var6;
                        }

                        int var10 = (u_i_al - var8) / 2;
                        var4.setColor(16777215);
                        var4.drawRect(var10, var9, var8, 6);
                        var8 = (var8 - 2 - 2) * var7 / var6 + 1;
                        var4.setColor(16711680);
                        var4.fillRect(var10 + 1 + 1, var9 + 1 + 1, var8, 3);
                        if (u_str_g != null && !u_str_g.trim().equals("")) {
                            var0.setColor(16777215);
                            var0.setFont(u_font_a);
                            var0.drawString(u_str_g, u_i_an, u_i_ao - 5, 33);
                            return;
                        }
                        break;
                    case 1:
                        um_b_82(var4);
                        if (System.currentTimeMillis() % 1000L > 500L) {
                            var4 = var0;
                            if (u_z_g) {
                                var4.setColor(u_i_a_d);
                                if (u_az_a_d[0]) {
                                    var4.setColor(16744192);
                                }

                                u_i_I_d = 0;
                                var4.fillRect(u_i_aj, u_i_ak, u_i_ah, u_i_ai + 1);
                                um_a_27(u_i_ag, var4, u_i_an, u_i_ak + (u_i_ai >> 1), 3);
                            }

                            return;
                        }
                        break;
                    case 2:
                        int var11 = u_font_a.getHeight();
                        var0.setColor(255);
                        var0.fillRect(0, u_i_ao - var11 - 5, u_i_al, var11 << 1);
                        int var12 = u_i_I_d;
                        u_i_I_d = 0;
                        um_a_27(u_i_A_d, var0, u_i_an, u_i_ao - var11, 65);
                        u_i_I_d = var12;
                        return;
                    case 3:
                        um_b_82(var4);
                        int var13 = u_i_am * 40 / 100;
                        int var14 = u_i_al;
                        var0.setColor(14671839);
                        var0.fillRect(0, var13, var14, u_i_am - (var13 << 1));
                        var0.setColor(39423);
                        var0.drawRect(0, var13, var14 - 1, u_i_am - (var13 << 1) - 1);
                        var0.drawRect(1, var13 + 1, var14 - 3, u_i_am - (var13 << 1) - 3);
                        um_a_27(u_i_v_d, var0, u_i_an, u_i_ao, 3);
                        um_c_96(var0);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
            }
        }
    }

    private static void um_b_82(Graphics var0) {
        u_z_a_d = true;
        um_a_27(u_i_ag, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_G_d) / 2;
        int var2 = getGlyphField(32, u_i_H_d) / 3;
        u_i_ah = u_i_K_d + var1;
        u_i_ai = u_i_J_d + var2;
        if ((u_i_J_d + u_i_ai) % 2 != 0) {
            u_i_ai++;
        }

        u_i_aj = u_i_an - u_i_ah / 2;
        if (u_ai_e_d[u_i_Q_d] == 4 || u_i_Q_d == u_i_o_d) {
            u_i_ak = u_i_e_d - u_i_ai / 2;
        } else if (u_i_Q_d == u_i_k_d || u_i_Q_d == u_i_n_d) {
            u_i_ak = u_i_f_d - u_i_ai / 2;
        }

        if (u_az_a_d[0] && u_i_Q_d == u_i_o_d) {
            u_i_ak = u_i_am * 80 / 100;
        }

        var0.setColor(16777215);
        if (u_az_a_d[0]) {
            var0.setColor(0);
        }

        var0.fillRect(0, 0, u_i_al, u_i_am);
        if (u_z_h) {
            Graphics var3 = var0;
            var2 = u_i_d_d;
            if (u_i_am > 128) {
                drawImage(var3, u_aimage_c[u_i_Q_d], u_i_an, u_i_d_d, 17);
                var2 += u_aimage_c[u_i_Q_d].getHeight();
            }

            int var4 = var2;
            u_i_I_d = 2;
            um_a_27(u_i_af, var3, u_i_an, var4, 17);
            int var5 = Math.max(2 * u_i_E_d, u_aaimage_a_d[u_i_T_d][u_aai_a_d[u_i_T_d][0]].getHeight());
            u_z_a_d = true;
            um_a_27(u_i_af, null, 0, 0, 0);
            int var6 = var4 + u_i_J_d;
            var4 = var2 = u_i_am * 7 / 100;
            int var7 = u_i_am / 2 - var6 << 1;
            int var8 = u_i_am - u_aimage_b[8].getHeight() - 2 - var6;
            u_i_V_d = u_i_U_d;
            if (var7 / var5 >= u_i_U_d) {
                var6 = var6 + var7 / 2 - u_i_V_d * var5 / 2;
            } else {
                if (var8 / var5 < u_i_U_d) {
                    u_i_V_d = (var8 - (var4 << 1)) / var5;
                }

                var6 = var6 + var8 / 2 - u_i_V_d * var5 / 2;
            }

            var8 = var6;
            if (u_i_V_d < u_i_U_d) {
                var7 = 16777215;
                if (u_i_W_d > 0) {
                    um_a_51(var3, u_i_an, var8 - var4, var2, var7, true, false);
                }

                if (u_i_W_d + u_i_V_d < u_i_U_d) {
                    um_a_51(var3, u_i_an, var8 + u_i_V_d * var5 + var4, var2, var7, true, true);
                }
            }

            var8 = var6 + var5 / 2 + 1;
            u_i_ab = u_i_al - 3 * u_aimage_b[5].getWidth();
            if (u_i_al > u_i_am) {
                u_i_ab = u_i_ab - u_aimage_b[5].getWidth() / 2;
            }

            u_i_Z = (u_i_al >> 1) - (u_i_ab >> 1);
            var7 = u_i_al / 100;
            var4 = (var2 = u_i_Z + var7) + u_aaimage_a_d[u_i_T_d][0].getWidth() + var7;

            for (int var9 = u_i_W_d; var9 < u_i_W_d + u_i_V_d; var9++) {
                int var10 = u_aai_a_d[u_i_T_d][var9];
                drawImage(var3, u_aaimage_a_d[u_i_T_d][var10], var2, var8, 6);
                if (u_i_T_d == 2 || var10 == u_aai_b[u_i_T_d].length - 1) {
                    u_i_I_d = 2;
                }

                drawBitmapText(getText(u_aai_b[u_i_T_d][var10]), var3, var4, var8, 6);
                var8 += var5;
            }

            u_i_Y = u_i_X - u_i_W_d;
            u_i_aa = var6 + var5 * u_i_Y;
            u_i_ac = var5;
            var3.setColor(16545540);
            var3.drawRect(u_i_Z, u_i_aa, u_i_ab, u_i_ac);
        } else if (u_i_Q_d == u_i_o_d) {
            int var11 = u_i_al / 2;
            var1 = (u_i_am << 3) / 100;
            drawImage(var0, u_aimage_c[u_i_o_d], var11, var1, 17);
            u_z_a_d = true;
            um_a_27(u_i_p_d, null, 0, 0, 0);
            u_aimage_c[u_i_Q_d].getHeight();
            boolean var12 = false;
            boolean var13 = false;
            if (u_az_a_d[0]) {
                u_i_I_d = 0;
            }

            String var14 = getText(u_i_q_d);
            u_aimage_b[4].getWidth();
            um_a_45(var14, var0, u_i_al / 2, u_i_am * 60 / 100, 3);
        } else if (u_i_Q_d == u_i_k_d) {
            boolean var15 = u_i_am >= 128;
            boolean var16 = u_str_f != null && u_str_f.length() > 0;
            var2 = var15 ? u_aimage_b[10].getHeight() : 0;
            int var17 = u_i_d_d + var2 * 3 / 5;
            if (u_aimage_c[u_i_k_d].getWidth() > 220) {
                var0.setColor(13421772);
                var0.fillRect(u_i_an + 20, var17, 3, 54);
                var17 += 54;
            } else if (u_aimage_c[u_i_k_d].getWidth() > 140) {
                var0.setColor(14145495);
                var0.fillRect(u_i_an + 14, var17, 2, 37);
                var17 += 37;
            } else if (u_aimage_c[u_i_k_d].getWidth() > 100) {
                var0.setColor(14465464);
                var0.fillRect(u_i_an + 11, var17, 1, 26);
                var17 += 26;
            }

            var17 += u_aimage_c[u_i_k_d].getHeight();
            drawImage(var0, u_aimage_c[u_i_k_d], u_i_an, var17, 33);
            drawImage(var0, u_image_a, u_i_an + (u_aimage_c[u_i_k_d].getWidth() >> 1) + 1, var17, 40);
            if (var15) {
                drawImage(var0, u_aimage_b[10], u_i_an, u_i_d_d, 17);
            }

            if (var16) {
                u_i_I_d = 2;
                int var18 = u_i_ak - var17;
                byte var19 = 3;
                if (u_i_E_d << 1 > var18) {
                    var17 += u_i_E_d / 3;
                    var19 = 17;
                } else {
                    var17 += var18 / 2;
                }

                um_a_45(u_str_f, var0, u_i_an, var17, var19);
            }
        } else if (u_i_Q_d == u_i_n_d) {
            boolean var20 = u_i_am >= 128;
            var1 = u_aimage_c[u_i_Q_d].getWidth() * 70 / 100;
            var2 = u_aimage_c[u_i_Q_d].getHeight() >> 1;
            int var21 = (u_i_al >> 1) - (var1 >> 1);
            int var22 = (u_i_am >> 1) - (var2 >> 1);
            int var23 = var1;
            int var24 = var2;
            int var25 = var24;
            int var26 = var23;
            int var27 = var22;
            var2 = var21;
            Graphics var28 = var0;
            if (var27 + var25 > u_i_am) {
                var25 = u_i_am - var27;
            }

            if (var2 + var26 > u_i_al) {
                var26 = u_i_al - var2;
            }

            for (int var29 = var27; var29 < var27 + var25; var29++) {
                int var30 = 250 + (var29 - var27) * -9 / var25;
                int var31 = 209 + (var29 - var27) * -139 / var25;
                int var32 = 45 + (var29 - var27) * -24 / var25;
                var28.setColor(var30, var31, var32);
                var28.drawLine(var2, var29, var2 + var26, var29);
            }

            int var33 = u_i_am / 2;
            drawImage(var0, u_aimage_c[u_i_Q_d], u_i_an, var33, 3);
            if (var20) {
                drawImage(var0, u_aimage_b[10], u_i_an, u_i_d_d, 17);
            }

            if (u_image_b == null) {
                u_z_a_d = true;
                um_a_45(getText(u_i_af), null, 0, 0, 0);
                var33 -= u_i_J_d / 2;
                var1 = u_i_I_d;
                u_i_I_d = 0;
                String var34 = getText(u_i_af);
                u_aimage_c[u_i_Q_d].getWidth();
                um_a_45(var34, var0, u_i_an, var33, 17);
                u_i_I_d = var1;
            } else {
                drawImage(var0, u_image_b, u_i_an, u_i_am / 2, 3);
            }
        } else {
            u_z_a_d = true;
            um_a_45(getText(u_i_af), var0, 0, 0, 0);
            int var35 = u_aimage_c[u_i_Q_d].getHeight();
            var1 = 0;
            var2 = 0;
            boolean var36 = false;
            if (u_i_K_d > u_i_al - (u_aimage_b[9].getWidth() << 1)) {
                var1 = u_aimage_b[9].getHeight();
            }

            int var37 = var35 + u_i_J_d + var1;
            int var38 = Math.max(0, u_i_am - var37);
            int var39 = u_i_al <= 176 ? 2 : 0;
            if (u_i_J_d > (u_i_E_d << 1) + var39 && var38 / 3 > (u_i_E_d + var39) / 2) {
                var37 = var35 + (u_i_E_d << 1) + var1;
                var38 = Math.max(0, u_i_am - var37);
                var36 = true;
            }

            int var40 = var38 / 3;
            if (var1 > 0) {
                var1 = u_i_am - u_aimage_b[9].getHeight();
                var37 = var35 + u_i_J_d;
                var38 = Math.max(0, u_i_am - var37);
                if (u_i_J_d > (u_i_E_d << 1) + var39 && var38 / 3 > u_i_J_d - (u_i_E_d + var39 << 1)) {
                    var37 = var35 + (u_i_E_d << 1);
                    var38 = Math.max(0, u_i_am - var37);
                    var36 = true;
                }

                if (((var35 = var38 / 3) << 1) + u_i_J_d + u_aimage_c[u_i_Q_d].getHeight() < var1) {
                    var40 = var35;
                }
            }

            var1 = var40;
            var35 = var40;
            drawImage(var0, u_aimage_c[u_i_Q_d], u_i_an, var35, 17);
            var1 += var40 + u_aimage_c[u_i_Q_d].getHeight();
            if (u_az_a_d[0]) {
                u_i_I_d = 0;
            }

            if (var36) {
                var2 = -(u_i_E_d / 2);
            }

            um_a_45(getText(u_i_af), var0, u_i_an, var1 + var2, 17);
        }

        um_c_96(var0);
        if (u_i_ad > 1) {
            int var41 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var42 = 5;
            byte var43 = 7;
            byte var44 = 1;
            byte var45 = 3;
            if (u_z_d_d) {
                var42 = 4;
                var44 = 0;
                u_i_N_d++;
            }

            if (u_z_e_d) {
                var43 = 6;
                var45 = 2;
                u_i_N_d++;
            }

            int var46;
            int var47 = (var46 = var41 + 1 + u_aimage_b[var42].getWidth()) - u_aimage_b[var42].getWidth() * 20 / 100;
            drawImage(var0, u_aimage_b[var42], var46, u_i_ao, 10);
            drawImage(var0, u_aimage_b[var44], var47, u_i_ao, 10);
            drawImage(var0, u_aimage_b[var43], u_i_al - var46, u_i_ao, 6);
            drawImage(var0, u_aimage_b[var45], u_i_al - var47, u_i_ao, 6);
            if (u_i_N_d > 4) {
                u_z_d_d = false;
                u_z_e_d = false;
                u_i_N_d = 0;
            }
        }
    }

    private static void um_a_51(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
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

    private static void um_c_96(Graphics var0) {
        int var1 = u_i_am - 2;
        int var2 = u_i_b_d;
        int var3 = u_i_al - u_i_c_d;
        if (((u_b_a_d = (byte)((u_b_a_d = (byte)(u_b_a_d | 1)) | 2)) & 1) != 0) {
            drawImage(var0, u_aimage_b[9], var2, var1, 36);
        }

        if ((u_b_a_d & 2) != 0) {
            drawImage(var0, u_aimage_b[8], var3, var1, 40);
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
        var0[var1 + 4 + 3] = (byte)(var4 >> 16);
        var0[var1 + 4 + 3 + 1] = (byte)(var4 >> 8);
        var0[var1 + 4 + 3 + 2] = (byte)var4;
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
        return Image.createImage(var0, 2, var2);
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
        var3 = Math.min(var3, u_i_al);
        var4 = Math.min(var4, u_i_am);
        var0.setClip(var1, var2, var3, var4);
    }

    public final void run() {
    }

    public final void commandAction(Command var0, Displayable var1) {
    }

    private static InputStream openResource(String var0) {
        return "a".getClass().getResourceAsStream(var0);
    }

    private static void um_e_104() {
        int var0 = u_i_al;

        try {
            int var1 = u_i_al - 3 * u_aimage_b[5].getWidth();
            if (u_i_al > u_i_am) {
                var1 -= u_aimage_b[5].getWidth() / 2;
            }

            int var2 = (u_i_al >> 1) - (var1 >> 1);
            int var3 = u_i_al / 100;
            int var4 = var2 + var3;
            boolean var5 = false;
            var3 = var4 + u_aaimage_a_d[u_i_T_d][0].getWidth() + var3;
            var0 = var2 + var1 - var3;
        } catch (Exception var6) {
        }

        try {
            for (int var7 = 0; var7 < u_astr_f.length; var7++) {
                if (u_astr_f[var7] != null
                    && (var7 == u_i_r_d || var7 == u_i_t_d || var7 == u_i_u_d || var7 < u_i_p_d || var7 >= u_i_w_d && var7 < u_i_y_d + u_astr_d.length)) {
                    int var8;
                    int var9;
                    label160: {
                        var8 = u_i_al;
                        var9 = 3;
                        int var10;
                        if ((u_astr_c.length <= 1 || var7 < u_i_w_d || var7 >= u_i_w_d + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var7 < u_i_y_d || var7 >= u_i_y_d + u_astr_d.length)) {
                            if (var7 != u_i_r_d && var7 != u_i_t_d && var7 != u_i_u_d) {
                                if (var7 != u_i_p_d - 1) {
                                    break label160;
                                }

                                var10 = u_aimage_c[u_i_n_d] != null ? u_aimage_c[u_i_n_d].getWidth() >> 1 : u_i_al;
                            } else {
                                var9 = 2;
                                var10 = u_i_al - (u_aimage_b[9].getWidth() << 1) - 8;
                            }
                        } else {
                            var10 = var0;
                        }

                        var8 = var10;
                    }

                    String[] var11 = u_astr_f;
                    String var12 = u_astr_f[var7];
                    byte var13 = (byte)var9;
                    var9 = var8;
                    String var14 = var12;
                    String var15 = "";
                    int var16 = 0;
                    int var17 = 0;
                    String var18 = "";
                    char[] var19 = var14.toCharArray();

                    for (int var20 = 0; var20 < var14.length(); var20++) {
                        if (var19[var20] == '，' || var19[var20] == '！' || var19[var20] == '？' || var19[var20] == '；' || var19[var20] == '：') {
                            var18 = var18 + var19[var20];
                            var18 = var18 + '|';
                        } else if (var19[var20] == '\b') {
                            var18 = var18 + '|';
                        } else if (var19[var20] == '\n') {
                            var18 = var18 + ' ';
                        } else {
                            var18 = var18 + var19[var20];
                        }
                    }

                    if (u_astr_b[0].equals("ZH-TW") && var18.indexOf(124) == -1 && var18.indexOf(32) == -1 && var18.length() > 5) {
                        var18 = var18.substring(0, var18.length() >> 1) + "|" + var18.substring(var18.length() >> 1, var18.length());
                    }

                    String var21 = var18;
                    short[] var22 = computeLineBreaks(var18, var9, true);

                    for (int var23 = 0; var23 < var22[0]; var23++) {
                        if (var16 != 0) {
                            var17++;
                            var15 = var15.trim();
                            if (var17 >= var13) {
                                break;
                            }

                            var15 = var15 + "\n";
                        }

                        var15 = var15 + var21.substring(var16, var22[(var23 << 1) + 1]);
                        var16 = var22[(var23 << 1) + 1];
                        if (var21.length() != var16 && var21.charAt(var22[(var23 << 1) + 1]) == '\n') {
                            var16++;
                        }
                    }

                    var11[var7] = var15;
                    u_astr_f[var7] = removeBreakMarks(u_astr_f[var7]);
                }
            }
        } catch (Exception var24) {
        }
    }

    private static short[] computeLineBreaks(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        var2 = var0.length();
        short var3 = 0;
        int var4 = 1;
        int var5 = 0;
        char var6 = '\u0000';
        boolean var7 = false;
        short var8 = 0;

        for (int var9 = 0; var9 < var2; var9++) {
            if ((var6 = var0.charAt(var9)) == ' ') {
                var3 = (short)(var3 + getGlyphField(var6, u_i_G_d));
                int var10 = var5;
                var5 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var5 == var2 - 2 && var3 + getGlyphField(var0.charAt(var5 + 1), u_i_G_d) > var1) {
                    var5 = var10;
                    u_as_b_d[var4++] = (short)(var5 + 1);
                    u_as_b_d[var4++] = (short)var3;
                    var3 = 0;
                }

                if (var3 > var1) {
                    var7 = false;

                    for (int var11 = var5; var11 >= 0 && var0.charAt(var11) == ' '; var3 = (short)(var3 - getGlyphField(32, u_i_G_d))) {
                        var11--;
                    }

                    int var12;
                    for (var12 = 0; var5 < var2 && var0.charAt(var5) == ' '; var12++) {
                        var5++;
                    }

                    if (var12 == 1 && var9 == var2 - 2) {
                        var5 = var10;
                    } else {
                        var9 = --var5;
                    }

                    u_as_b_d[var4++] = (short)(var5 + 1);
                    u_as_b_d[var4++] = (short)var3;
                    var3 = 0;
                }
            } else if (var6 == '|') {
                var3 = (short)(var3 + getGlyphField(var6, u_i_G_d));
                var5 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var3 > var1) {
                    var7 = false;

                    for (int var13 = var5; var13 >= 0 && var0.charAt(var13) == ' '; var3 = (short)(var3 - getGlyphField(32, u_i_G_d))) {
                        var13--;
                    }

                    while (var5 < var2 && var0.charAt(var5) == ' ') {
                        var5++;
                    }

                    var9 = --var5;
                    u_as_b_d[var4++] = (short)(var5 + 1);
                    u_as_b_d[var4++] = (short)var3;
                    var3 = 0;
                }
            } else if (var6 == '\n') {
                u_as_b_d[var4++] = (short)var9;
                u_as_b_d[var4++] = var3;
                var3 = 0;
                var8 = 0;
            } else {
                int var14 = getGlyphField(var6, u_i_G_d) + u_i_g_d;
                var8 = (short)(var8 + var14);
                if ((var3 = (short)(var3 + var14)) > var1 && var7) {
                    var7 = false;

                    for (int var15 = var5; var15 >= 0 && var0.charAt(var15) == ' '; var3 = (short)(var3 - getGlyphField(32, u_i_H_d))) {
                        var15--;
                    }

                    u_as_b_d[var4++] = (short)(var5 + 1);
                    u_as_b_d[var4++] = (short)(var3 - var8);
                    var3 = 0;
                    var9 = var5;
                }
            }
        }

        if (var3 != 0) {
            u_as_b_d[var4++] = (short)var2;
            u_as_b_d[var4++] = var3;
        }

        u_as_b_d[0] = (short)(var4 / 2);
        return u_as_b_d;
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

    static {
        new Hashtable();
    }
}
