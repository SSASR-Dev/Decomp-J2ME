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
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static String u_str_a_s = "2.1";
    private static String u_str_b_s = "IGP-Signature=" + u_str_a_s;
    private static String u_str_c_s = "";
    private static int u_i_a_s = 0;
    private static String u_str_d_s;
//#else
    private static String u_str_a_h = "2.1";
    private static String u_str_b = "IGP-Signature=" + u_str_a_h;
    private static String u_str_c = "";
    private static int u_i_a_h = 0;
    private static String u_str_d;
//#endif
    private static Font u_font_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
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
//#endif
    private static String[] u_astr_f;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static short[] u_as_a_s;
    private static int u_i_W_s;
    private static boolean u_z_d_s;
    private static boolean u_z_e_s;
    private static MIDlet u_mIDlet_a_s;
//#else
    private static short[] u_as_a_h;
    private static int u_i_W_h;
    private static boolean u_z_d_h;
    private static boolean u_z_e_h;
    private static MIDlet u_mIDlet_a;
//#endif
    private static Canvas u_canvas_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static String u_str_f_s;
    private static boolean u_z_f_s = false;
//#else
    private static String u_str_f;
    private static boolean u_z_f_h = false;
//#endif
    private static CommandListener u_commandListener_a = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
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
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static Image[][] u_aaimage_a_s;
//#else
    private static Image[][] u_aaimage_a_h;
//#endif
    private static String[][] u_aastr_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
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
//#endif
    private static String[] u_astr_g;
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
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
//#endif
    private static Command u_command_a;
    private static Command u_command_b;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int u_i_aA_s = 0;
    private static boolean u_z_l_s = false;
    private static boolean u_z_m_s = false;
    private static int u_i_aB_s = -1;
    private static int u_i_aC_s = -1;
    private static Hashtable u_hashtable_a_s = new Hashtable();
    private static boolean u_z_n_s = false;
    private static int u_i_aD_s = 0;
    private static short[] u_as_b_s = new short[50];
//#else
    private static int u_i_aA_h = 0;
    private static boolean u_z_l_h = false;
    private static boolean u_z_m_h = false;
    private static int u_i_aB_h = -1;
    private static int u_i_aC_h = -1;
    private static Hashtable u_hashtable_a_h = new Hashtable();
    private static boolean u_z_n_h = false;
    private static int u_i_aD_h = 0;
    private static short[] u_as_b_h = new short[50];
//#endif

    private static boolean openDataTable() {
        um_a_66();

        try {
            InputStream var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_b_s = new int[u_i_K_s = (u_i_K_s = (var0 = openResource("/dataIGP")).read() & 0xFF) + ((var0.read() & 0xFF) << 8)];
//#else
            u_ai_b_h = new int[u_i_K_h = (u_i_K_h = (var0 = openResource("/dataIGP")).read() & 0xFF) + ((var0.read() & 0xFF) << 8)];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var1 = 0; var1 < u_i_K_s; var1++) {
                u_ai_b_s[var1] = var0.read() & 0xFF;
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((var0.read() & 0xFF) << 8);
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((var0.read() & 0xFF) << 16);
                u_ai_b_s[var1] = u_ai_b_s[var1] + ((var0.read() & 0xFF) << 24);
//#else
            for (int var1 = 0; var1 < u_i_K_h; var1++) {
                u_ai_b_h[var1] = var0.read() & 0xFF;
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((var0.read() & 0xFF) << 8);
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((var0.read() & 0xFF) << 16);
                u_ai_b_h[var1] = u_ai_b_h[var1] + ((var0.read() & 0xFF) << 24);
//#endif
            }

            var0.close();
            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    private static void um_a_66() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ai_b_s = null;
        u_aab_a_s = null;
        u_i_K_s = 0;
//#else
        u_ai_b_h = null;
        u_aab_a = null;
        u_i_K_h = 0;
//#endif
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var0 >= 0 && var0 < u_i_K_s - 1) {
//#else
        if (var0 >= 0 && var0 < u_i_K_h - 1) {
//#endif
            int var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((var1 = u_ai_b_s[var0 + 1] - u_ai_b_s[var0]) == 0) {
//#else
            if ((var1 = u_ai_b_h[var0 + 1] - u_ai_b_h[var0]) == 0) {
//#endif
                return null;
            }

            byte[] var2 = null;

            try {
                InputStream var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                (var3 = openResource("/dataIGP")).skip(2 + 4 * u_i_K_s + u_ai_b_s[var0]);
//#else
                (var3 = openResource("/dataIGP")).skip(2 + 4 * u_i_K_h + u_ai_b_h[var0]);
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return (var0[u_i_L_s++] & 0xFF) + ((var0[u_i_L_s++] & 0xFF) << 8);
//#else
        return (var0[u_i_L_h++] & 0xFF) + ((var0[u_i_L_h++] & 0xFF) << 8);
//#endif
    }

    private static byte[] readBlock(byte[] var0) {
        int var1;
        byte[] var2 = new byte[var1 = readU16(var0)];
//#if DEV_W910I_1MB || DEV_W910I_600KB
        System.arraycopy(var0, u_i_L_s, var2, 0, var1);
        u_i_L_s += var1;
//#else
        System.arraycopy(var0, u_i_L_h, var2, 0, var1);
        u_i_L_h += var1;
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_aD_s != 0) {
            if (var1 != 0 && var1 != u_i_O_s) {
                return u_ab_a_s[var0 * 6 + var1] & 0xFF;
//#else
        if (u_i_aD_h != 0) {
            if (var1 != 0 && var1 != u_i_O_h) {
                return u_ab_a_h[var0 * 6 + var1] & 0xFF;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var2 = u_ab_a_s[var0 * 6 + var1] & 255;
            var0 = u_ab_a_s[var0 * 6 + var1 + 1] & 255;
//#else
            int var2 = u_ab_a_h[var0 * 6 + var1] & 255;
            var0 = u_ab_a_h[var0 * 6 + var1 + 1] & 255;
//#endif
            int var3;
            return (var3 = 0 | (var0 & 0xFF) << 8) | var2 & 0xFF;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return u_ab_a_s[(var0 << 2) + var1] & 0xFF;
//#else
            return u_ab_a_h[(var0 << 2) + var1] & 0xFF;
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static void um_a_118(int var0, Graphics var1, int var2, int var3, int var4) {
        drawString(getText(var0), var1, u_i_aw_s, var2, var3, var4);
//#else
    private static void um_a_120(int var0, Graphics var1, int var2, int var3, int var4) {
        drawString(getText(var0), var1, u_i_aw_h, var2, var3, var4);
//#endif
    }

    private static void drawString(String var0, Graphics var1, int var2, int var3, int var4, int var5) {
        drawBitmapText(var0, var1, var3, var4, var5);
    }

    private static void drawBitmapText(String var0, Graphics var1, int var2, int var3, int var4) {
        var0 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ai_c_s[0] = 0;
        u_i_T_s = 0;
//#else
        u_ai_c_h[0] = 0;
        u_i_T_h = 0;
//#endif
        int var5 = 0;
        int var6 = var0.length();
        int var7 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_aw_s <= 176 && u_ai_e_s[u_i_Z_s] == 4) {
//#else
        if (u_i_aw_h <= 176 && u_ai_e_h[u_i_Z_h] == 4) {
//#endif
            var7 += 2;
        }

        for (int var8 = 0; var8 < var6; var8++) {
            char var9;
            if ((var9 = var0.charAt(var8)) != '\n' || var5 >= 10) {
                if (var9 != '\\' || var0.charAt(++var8) != 'N') {
                    if (var9 != 0 && var9 != 1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_ai_c_s[var5] = u_ai_c_s[var5] + getGlyphField(var9, u_i_P_s) + u_i_h_s;
//#else
                        u_ai_c_h[var5] = u_ai_c_h[var5] + getGlyphField(var9, u_i_P_h) + u_i_h_h;
//#endif
                    }
                    continue;
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_c_s[var5] = u_ai_c_s[var5] - u_i_h_s;
            if (u_ai_c_s[var5] > u_i_T_s) {
                u_i_T_s = u_ai_c_s[var5];
//#else
            u_ai_c_h[var5] = u_ai_c_h[var5] - u_i_h_h;
            if (u_ai_c_h[var5] > u_i_T_h) {
                u_i_T_h = u_ai_c_h[var5];
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_c_s[++var5] = 0;
//#else
            u_ai_c_h[++var5] = 0;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ai_c_s[var5] = u_ai_c_s[var5] - u_i_h_s;
        if (u_ai_c_s[var5] > u_i_T_s) {
            u_i_T_s = u_ai_c_s[var5];
//#else
        u_ai_c_h[var5] = u_ai_c_h[var5] - u_i_h_h;
        if (u_ai_c_h[var5] > u_i_T_h) {
            u_i_T_h = u_ai_c_h[var5];
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_S_s = (var5 + 1) * u_i_M_s + var5 * (var7 + 0);
        if (u_z_a_s) {
            u_z_a_s = false;
//#else
        u_i_S_h = (var5 + 1) * u_i_M_h + var5 * (var7 + 0);
        if (u_z_a_h) {
            u_z_a_h = false;
//#endif
        } else {
            var3 += (var7 + 0) * var5 / 2;
            var5 = 0;
            if ((var4 & 32) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var3 -= u_i_S_s;
//#else
                var3 -= u_i_S_h;
//#endif
            } else if ((var4 & 2) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var3 -= u_i_S_s >> 1;
//#else
                var3 -= u_i_S_h >> 1;
//#endif
            }

            int var10 = var2;
            boolean var11 = true;
            boolean var12 = false;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            setClipClamped(var1, 0, 0, u_i_aw_s, u_i_ax_s);
//#else
            setClipClamped(var1, 0, 0, u_i_aw_h, u_i_ax_h);
//#endif

            for (int var13 = 0; var13 < var6; var13++) {
                char var14 = var0.charAt(var13);
                if (var11) {
                    var10 = var2;
                    if ((var4 & 8) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var10 = var2 - u_ai_c_s[var5];
//#else
                        var10 = var2 - u_ai_c_h[var5];
//#endif
                    } else if ((var4 & 1) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var10 = var2 - (u_ai_c_s[var5] >> 1);
//#else
                        var10 = var2 - (u_ai_c_h[var5] >> 1);
//#endif
                    }

                    var11 = false;
                }

                label82:
                if (var14 != '\n' || var5 >= 10) {
                    if (var14 == '\\') {
                        if (var0.charAt(++var13) == 'N') {
                            break label82;
                        }
                    }

                    if (var12) {
                        var12 = false;
                        char var15;
                        if ((var15 = var0.charAt(var13 - 2)) == ' ') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var10 -= getGlyphField(var15, u_i_P_s) + u_i_h_s >> 1;
//#else
                            var10 -= getGlyphField(var15, u_i_P_h) + u_i_h_h >> 1;
//#endif
                        }

                        if (var14 == ' ') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var10 += getGlyphField(var14, u_i_P_s) + u_i_h_s >> 1;
//#else
                            var10 += getGlyphField(var14, u_i_P_h) + u_i_h_h >> 1;
//#endif
                            continue;
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    setClipClamped(var1, var10, var3, getGlyphField(var14, u_i_P_s), getGlyphField(var14, u_i_Q_s));
                    Image var16 = u_aimage_a_s[u_i_R_s];
//#else
                    setClipClamped(var1, var10, var3, getGlyphField(var14, u_i_P_h), getGlyphField(var14, u_i_Q_h));
                    Image var16 = u_aimage_a[u_i_R_h];
//#endif
                    int var17 = getGlyphField(var14, 0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var18 = getGlyphField(var14, u_i_O_s);
                    int var19 = getGlyphField(var14, u_i_P_s);
                    int var20 = getGlyphField(var14, u_i_Q_s);
//#else
                    int var18 = getGlyphField(var14, u_i_O_h);
                    int var19 = getGlyphField(var14, u_i_P_h);
                    int var20 = getGlyphField(var14, u_i_Q_h);
//#endif
                    int var21 = var3;
                    int var22 = var10;
                    int var23 = var20;
                    int var24 = var19;
                    int var25 = var18;
                    int var26 = var17;
                    Image var27 = var16;
                    var1.drawRegion(var27, var26, var25, var24, var23, 0, var22, var21, 20);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var10 += getGlyphField(var14, u_i_P_s) + u_i_h_s;
//#else
                    var10 += getGlyphField(var14, u_i_P_h) + u_i_h_h;
//#endif
                    continue;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var3 += u_i_M_s + var7 - 1;
//#else
                var3 += u_i_M_h + var7 - 1;
//#endif
                var5++;
                var11 = true;
                var12 = true;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            setClipClamped(var1, 0, 0, u_i_aw_s, u_i_ax_s);
            u_i_R_s = 1;
//#else
            setClipClamped(var1, 0, 0, u_i_aw_h, u_i_ax_h);
            u_i_R_h = 1;
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_174(MIDlet var0, Canvas var1, int var2, int var3) {
//#else
    public static void um_a_178(MIDlet var0, Canvas var1, int var2, int var3) {
//#endif
        Object var4 = null;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(var1)
            .append(", screenWidth = ")
            .append(var2)
            .append(", screenHeight = ")
            .append(var3)
            .append(", cmdListener = ")
            .append((Object)null)
            .append(")");
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_aw_s = var2;
        u_i_ax_s = var3;
        u_i_ay_s = u_i_aw_s >> 1;
        u_i_az_s = u_i_ax_s >> 1;
        u_i_e_s = u_i_ax_s * 5 / 100;
        u_i_f_s = u_i_ax_s / 2;
        u_i_g_s = u_i_ax_s * 93 / 100;
        if (2 > u_i_aw_s) {
            u_i_c_s = 2;
//#else
        u_i_aw_h = var2;
        u_i_ax_h = var3;
        u_i_ay_h = u_i_aw_h >> 1;
        u_i_az_h = u_i_ax_h >> 1;
        u_i_e_h = u_i_ax_h * 5 / 100;
        u_i_f_h = u_i_ax_h / 2;
        u_i_g_h = u_i_ax_h * 93 / 100;
        if (2 > u_i_aw_h) {
            u_i_c_h = 2;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (2 > u_i_aw_s) {
            u_i_d_s = 2;
//#else
        if (2 > u_i_aw_h) {
            u_i_d_h = 2;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_mIDlet_a_s == null && var1 != null) {
            u_mIDlet_a_s = var0;
//#else
        if (u_mIDlet_a == null && var1 != null) {
            u_mIDlet_a = var0;
//#endif
            u_canvas_a = var1;
            um_b_219();
//#if DEV_W910I_1MB || DEV_W910I_600KB
            String var5 = u_str_b_s;
//#else
            String var5 = u_str_b;
//#endif
            new StringBuffer().append(var5).append("");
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_z_c_s) {
//#else
            if (u_z_c_h) {
//#endif
                String var5 = var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(var5), var1, var4);
//#else
                var1 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var5), var1, var4);
//#endif
            } else {
                String var6 = "URL-" + var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = u_mIDlet_a_s.getAppProperty(var6);
//#else
                var1 = u_mIDlet_a.getAppProperty(var6);
//#endif
            }

            if (isValueUsable(var1, 7) && (var1.toUpperCase().compareTo("NO") != 0 || var1.toUpperCase().compareTo("0") != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_az_b_s[var0] = true;
//#else
                u_az_b[var0] = true;
//#endif
                u_astr_g[var0] = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_az_b_s[var0] && var0 != u_i_l_s) {
                    u_i_ao_s++;
                    u_ai_e_s[var0] = 4;
                    if (u_z_b_s) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao_s < 10 ? "0" : "") + u_i_ao_s;
//#else
                if (u_az_b[var0] && var0 != u_i_l_h) {
                    u_i_ao_h++;
                    u_ai_e_h[var0] = 4;
                    if (u_z_b_h) {
                        u_astr_g[var0] = u_astr_g[var0] + "&ctg=SC" + (u_i_ao_h < 10 ? "0" : "") + u_i_ao_h;
//#endif
                    }
                }
            }
        } catch (Exception var7) {
        }
    }

    private static void registerItemList(int var0, String[] var1, int var2, String var3) {
        int var4 = var1.length;
        u_aastr_a[var0] = new String[var4];
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_aai_a_s[var0] = new int[var4];
        u_aai_b_s[var0] = new int[var4];
//#else
        u_aai_a_h[var0] = new int[var4];
        u_aai_b[var0] = new int[var4];
//#endif
        int var5 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_az_a_s[0]) {
//#else
        if (!u_az_a[0]) {
//#endif
            String var6 = "";
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_z_c_s) {
//#else
            if (u_z_c_h) {
//#endif
                try {
                    String var7 = var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var3 = u_mIDlet_a_s.getAppProperty(var7);
//#else
                    var3 = u_mIDlet_a.getAppProperty(var7);
//#endif
                    if (var0 != 2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var6 = u_str_e_s;
                    } else if (u_str_j_s.length() > 0 && u_z_b_s) {
                        var6 = u_str_j_s + "&ctg=XXXX";
                    } else if (u_str_j_s.length() > 0) {
                        var6 = u_str_j_s;
//#else
                        var6 = u_str_e;
                    } else if (u_str_j.length() > 0 && u_z_b_h) {
                        var6 = u_str_j + "&ctg=XXXX";
                    } else if (u_str_j.length() > 0) {
                        var6 = u_str_j;
//#endif
                    }
                } catch (Exception var8) {
                }
            }

            for (int var9 = 0; var9 < var1.length; var9++) {
                try {
                    String var10 = "";
                    if (var0 != 2 && var9 == var4 - 1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (!u_z_c_s) {
                            var10 = u_astr_a_s[var0];
                            var10 = u_mIDlet_a_s.getAppProperty(var10);
                        } else if (u_str_j_s.length() > 0) {
//#else
                        if (!u_z_c_h) {
                            var10 = u_astr_a[var0];
                            var10 = u_mIDlet_a.getAppProperty(var10);
                        } else if (u_str_j.length() > 0) {
//#endif
                            var10 = "IGP-CATEGORIES";
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var10 = resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(var10), var1[var9], u_str_j_s + (u_z_b_s ? "&ctg=XXXX" : ""));
//#else
                            var10 = resolveTemplateUrl(u_mIDlet_a.getAppProperty(var10), var1[var9], u_str_j + (u_z_b_h ? "&ctg=XXXX" : ""));
//#endif
                        }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    } else if (u_z_c_s) {
//#else
                    } else if (u_z_c_h) {
//#endif
                        if (var1[var9].compareTo("GLDT") == 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var10 = resolveTemplateUrl(var3, var1[var9], u_str_e_s);
//#else
                            var10 = resolveTemplateUrl(var3, var1[var9], u_str_e);
//#endif
                        } else if (var1[var9].compareTo("CATALOG") == 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var10 = u_str_j_s;
//#else
                            var10 = u_str_j;
//#endif
                        } else {
                            var10 = resolveTemplateUrl(var3, var1[var9], var6);
                        }
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var10 = u_astr_a_s[var0] + "-" + var1[var9];
                        var10 = u_mIDlet_a_s.getAppProperty(var10);
//#else
                        var10 = u_astr_a[var0] + "-" + var1[var9];
                        var10 = u_mIDlet_a.getAppProperty(var10);
//#endif
                    }

                    if (isValueUsable(var10, 7)) {
                        u_aastr_a[var0][var5] = var10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_aai_a_s[var0][var5++] = var9;
//#else
                        u_aai_a_h[var0][var5++] = var9;
//#endif
                        int var11 = var2 - (var1.length - 1) + var9;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_aai_b_s[var0][var9] = var11;
//#else
                        u_aai_b[var0][var9] = var11;
//#endif
                    }
                } catch (Exception var12) {
                }
            }

            if (var5 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_az_b_s[u_i_m_s + var0] = true;
                u_ai_d_s[var0] = var5;
//#else
                u_az_b[u_i_m_h + var0] = true;
                u_ai_d_h[var0] = var5;
//#endif
            }
        }
    }

    private static String[] readStringArray(byte[] var0) {
        String[] var1 = new String[readU16(var0)];

        for (int var2 = 0; var2 < var1.length; var2++) {
            int var3 = readU16(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var1[var2] = new String(var0, u_i_L_s, var3);
            u_i_L_s += var3;
//#else
            var1[var2] = new String(var0, u_i_L_h, var3);
            u_i_L_h += var3;
//#endif
        }

        return var1;
    }

    private static void um_b_219() {
        String[] var0;
        try {
            if (!openDataTable()) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_z_h_s = false;
//#else
                u_z_h_h = false;
//#endif
                return;
            }

            byte[] var1;
            readU16(var1 = readDataEntry(0));
            int var2 = readU16(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_L_s += var2;
            u_astr_b_s = readStringArray(var1);
//#else
            u_i_L_h += var2;
            u_astr_b = readStringArray(var1);
//#endif
            var0 = readStringArray(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_astr_c_s = readStringArray(var1);
            u_astr_d_s = readStringArray(var1);
            u_astr_e_s = readStringArray(var1);
//#else
            u_astr_c = readStringArray(var1);
            u_astr_d = readStringArray(var1);
            u_astr_e = readStringArray(var1);
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var3 = 0; var3 < u_az_a_s.length; var3++) {
                u_az_a_s[var3] = readU16(var1) == 1;
//#else
            for (int var3 = 0; var3 < u_az_a.length; var3++) {
                u_az_a[var3] = readU16(var1) == 1;
//#endif
            }

            try {
                int var4 = readU16(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if ((u_str_c_s = new String(var1, u_i_L_s, var4)).equals("2.1z")) {
                    u_i_aD_s = 2;
                    u_i_O_s = 2;
                    u_i_P_s = 4;
                    u_i_Q_s = 5;
//#else
                if ((u_str_c = new String(var1, u_i_L_h, var4)).equals("2.1z")) {
                    u_i_aD_h = 2;
                    u_i_O_h = 2;
                    u_i_P_h = 4;
                    u_i_Q_h = 5;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (!u_str_c_s.startsWith(u_str_a_s)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c_s);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_s);
//#else
                if (!u_str_c.startsWith(u_str_a_h)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(u_str_c);
                    new StringBuffer().append("IGP Class version : ").append(u_str_a_h);
//#endif
                }
            } catch (Exception var5) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_z_h_s = false;
//#else
                u_z_h_h = false;
//#endif
            }

            um_a_66();
        } catch (Exception var6) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_z_h_s = false;
//#else
            u_z_h_h = false;
//#endif
            return;
        }

        String[] var7 = var0;
        int var8 = (var0.length - 1 > 0 ? var7.length - 1 : 0) + 4;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_q_s = ++var8;
        int var9 = u_i_C_s = (
                u_i_B_s = (
                        u_i_A_s = (
                                u_i_z_s = (
                                        u_i_y_s = (
                                                u_i_x_s = (u_i_w_s = (u_i_v_s = (u_i_u_s = (u_i_t_s = (u_i_s_s = (u_i_r_s = var8 + 1) + 1) + 1) + 1) + 1) + 1)
//#else
        u_i_q_h = ++var8;
        int var9 = u_i_C_h = (
                u_i_B_h = (
                        u_i_A_h = (
                                u_i_z_h = (
                                        u_i_y_h = (
                                                u_i_x_h = (u_i_w_h = (u_i_v_h = (u_i_u_h = (u_i_t_h = (u_i_s_h = (u_i_r_h = var8 + 1) + 1) + 1) + 1) + 1) + 1)
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_astr_c_s.length > 1) {
            u_i_E_s = (u_i_D_s = var9 + 1) + (u_astr_c_s.length - 1);
//#else
        if (u_astr_c.length > 1) {
            u_i_E_h = (u_i_D_h = var9 + 1) + (u_astr_c.length - 1);
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_E_s = var9 + 1;
//#else
            u_i_E_h = var9 + 1;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var10 = u_i_E_s;
        if (u_astr_d_s.length > 1) {
            u_i_G_s = (u_i_F_s = var10 + 1) + (u_astr_d_s.length - 1);
//#else
        int var10 = u_i_E_h;
        if (u_astr_d.length > 1) {
            u_i_G_h = (u_i_F_h = var10 + 1) + (u_astr_d.length - 1);
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_G_s = var10 + 1;
//#else
            u_i_G_h = var10 + 1;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var11 = u_i_G_s;
        u_i_I_s = (u_i_H_s = u_i_G_s + 1) + 1;
        u_aimage_d = new Image[u_i_U_s = var0.length];
        u_i_V_s = u_i_U_s + 1 + 1 + 1 + 1 + (u_az_a_s[0] ? 1 : 0);
//#else
        int var11 = u_i_G_h;
        u_i_I_h = (u_i_H_h = u_i_G_h + 1) + 1;
        u_aimage_d = new Image[u_i_U_h = var0.length];
        u_i_V_h = u_i_U_h + 1 + 1 + 1 + 1 + (u_az_a[0] ? 1 : 0);
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var12 = 0; var12 < u_az_a_s.length; var12++) {
            if (u_az_a_s[var12]) {
                u_ai_a_s[var12] = ++u_i_k_s;
//#else
        for (int var12 = 0; var12 < u_az_a.length; var12++) {
            if (u_az_a[var12]) {
                u_ai_a_h[var12] = ++u_i_k_h;
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_ai_a_s[var12] = --u_i_j_s;
//#else
                u_ai_a_h[var12] = --u_i_j_h;
//#endif
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_i_s = ++u_i_k_s;
        u_astr_g = new String[u_i_V_s];
        u_az_b_s = new boolean[u_i_V_s];
        u_ai_e_s = new int[u_i_V_s];
//#else
        u_i_i_h = ++u_i_k_h;
        u_astr_g = new String[u_i_V_h];
        u_az_b = new boolean[u_i_V_h];
        u_ai_e_h = new int[u_i_V_h];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var13 = 0; var13 < u_az_b_s.length; var13++) {
            u_az_b_s[var13] = false;
//#else
        for (int var13 = 0; var13 < u_az_b.length; var13++) {
            u_az_b[var13] = false;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_p_s = (u_i_o_s = (u_i_n_s = (u_i_m_s = (u_i_l_s = u_i_U_s) + 1) + 1) + 1) + 1;
//#else
        u_i_p_h = (u_i_o_h = (u_i_n_h = (u_i_m_h = (u_i_l_h = u_i_U_h) + 1) + 1) + 1) + 1;
//#endif
        u_aastr_a = new String[3][];
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_aai_a_s = new int[3][];
        u_aai_b_s = new int[3][];
        u_ai_d_s = new int[3];
//#else
        u_aai_a_h = new int[3][];
        u_aai_b = new int[3][];
        u_ai_d_h = new int[3];
//#endif

        try {
            String var14 = "URL-TEMPLATE-GAME";
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_str_e_s = u_mIDlet_a_s.getAppProperty(var14).trim();
            u_z_c_s = true;
            if (u_str_e_s.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_s = true;
//#else
            u_str_e = u_mIDlet_a.getAppProperty(var14).trim();
            u_z_c_h = true;
            if (u_str_e.indexOf("ingameads.gameloft.com/redir") != -1) {
                u_z_b_h = true;
//#endif
            }
        } catch (Exception var15) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var16 = 0; var16 < u_i_U_s; var16++) {
            registerPage(var16, var0[var16], 7, "IGP-PROMOS", u_str_e_s);
//#else
        for (int var16 = 0; var16 < u_i_U_h; var16++) {
            registerPage(var16, var0[var16], 7, "IGP-PROMOS", u_str_e);
//#endif
        }

        try {
            String var17 = "URL-OPERATOR";
            String var18;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (isValueUsable(var18 = u_mIDlet_a_s.getAppProperty(var17).trim(), 7)) {
                u_str_j_s = var18;
//#else
            if (isValueUsable(var18 = u_mIDlet_a.getAppProperty(var17).trim(), 7)) {
                u_str_j = var18;
//#endif
            }

            var17 = "URL-PT";
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_str_h_s = u_mIDlet_a_s.getAppProperty(var17);
//#else
            u_str_h = u_mIDlet_a.getAppProperty(var17);
//#endif
        } catch (Exception var19) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_az_a_s[0]) {
            if (u_z_c_s) {
                if (isValueUsable(u_str_j_s, 7)) {
                    registerPage(u_i_U_s, "PROMO", 7, "IGP-CATEGORIES", u_str_j_s + (u_z_b_s ? "&ctg=XXXX" : ""));
//#else
        if (!u_az_a[0]) {
            if (u_z_c_h) {
                if (isValueUsable(u_str_j, 7)) {
                    registerPage(u_i_U_h, "PROMO", 7, "IGP-CATEGORIES", u_str_j + (u_z_b_h ? "&ctg=XXXX" : ""));
//#endif
                }
            } else {
                String var20 = "URL-PROMO";
                String var21;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if ((var21 = u_mIDlet_a_s.getAppProperty(var20)) != null) {
//#else
                if ((var21 = u_mIDlet_a.getAppProperty(var20)) != null) {
//#endif
                    var20 = "URL-PROMO";
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (isValueUsable(u_mIDlet_a_s.getAppProperty(var20), 7)) {
                        u_astr_g[u_i_l_s] = var21;
                        u_az_b_s[u_i_l_s] = true;
                        u_ai_e_s[u_i_l_s] = 5;
//#else
                    if (isValueUsable(u_mIDlet_a.getAppProperty(var20), 7)) {
                        u_astr_g[u_i_l_h] = var21;
                        u_az_b[u_i_l_h] = true;
                        u_ai_e_h[u_i_l_h] = 5;
//#endif
                    }
                }
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        registerItemList(0, u_astr_c_s, u_i_E_s, "IGP-WN");
        registerItemList(1, u_astr_d_s, u_i_G_s, "IGP-BS");
        if (!u_az_a_s[0]) {
            if (u_z_c_s) {
//#else
        registerItemList(0, u_astr_c, u_i_E_h, "IGP-WN");
        registerItemList(1, u_astr_d, u_i_G_h, "IGP-BS");
        if (!u_az_a[0]) {
            if (u_z_c_h) {
//#endif
                String var22 = "IGP-CATEGORIES";
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a_s.getAppProperty(var22), "OP", u_str_j_s), 7)) {
                    if (isValueUsable(u_str_j_s, 7)) {
                        u_az_b_s[u_i_o_s] = true;
//#else
                if (isValueUsable(resolveTemplateUrl(u_mIDlet_a.getAppProperty(var22), "OP", u_str_j), 7)) {
                    if (isValueUsable(u_str_j, 7)) {
                        u_az_b[u_i_o_h] = true;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_astr_g[u_i_o_s] = u_str_j_s;
//#else
                    u_astr_g[u_i_o_h] = u_str_j;
//#endif
                }
//#if DEV_W910I_1MB || DEV_W910I_600KB
            } else if (isValueUsable(u_str_j_s, 7)) {
                u_astr_g[u_i_o_s] = u_str_j_s;
                u_az_b_s[u_i_o_s] = true;
//#else
            } else if (isValueUsable(u_str_j, 7)) {
                u_astr_g[u_i_o_h] = u_str_j;
                u_az_b[u_i_o_h] = true;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_az_b_s[u_i_o_s] && u_z_b_s) {
                u_astr_g[u_i_o_s] = u_astr_g[u_i_o_s] + "&ctg=CCTL";
//#else
            if (u_az_b[u_i_o_h] && u_z_b_h) {
                u_astr_g[u_i_o_h] = u_astr_g[u_i_o_h] + "&ctg=CCTL";
//#endif
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_az_a_s[0]) {
//#else
        if (u_az_a[0]) {
//#endif
            try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (isValueUsable(u_str_j_s, 7)) {
                    u_astr_g[u_i_p_s] = u_str_j_s;
                    u_az_b_s[u_i_p_s] = true;
//#else
                if (isValueUsable(u_str_j, 7)) {
                    u_astr_g[u_i_p_h] = u_str_j;
                    u_az_b[u_i_p_h] = true;
//#endif
                }
            } catch (Exception var23) {
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if ((u_i_an_s = countAvailablePages()) > 0) {
            u_z_h_s = true;
//#else
        if ((u_i_an_h = countAvailablePages()) > 0) {
            u_z_h_h = true;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        new StringBuffer().append("isAvailable = ").append(u_z_h_s);
//#else
        new StringBuffer().append("isAvailable = ").append(u_z_h_h);
//#endif
    }

    public static boolean um_a_67() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return (u_z_h_s && countAvailablePages() > 0 ? 0 : -1) != -1;
//#else
        return (u_z_h_h && countAvailablePages() > 0 ? 0 : -1) != -1;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_150(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b_s[0]).append(")");
        u_z_n_s = false;
//#else
    public static void um_a_154(String var0, int var1) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(0).append(" (").append(u_astr_b[0]).append(")");
        u_z_n_h = false;
//#endif
        byte var2 = 0;
        var0 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var2 >= 0 && var2 < u_astr_b_s.length) {
            u_i_av_s = var2 <= u_astr_b_s.length ? var2 : 0;
            u_str_i_s = var0;
            u_i_ab_s = -1;
            u_i_X_s = 0;
            u_i_aa_s = -1;
            u_i_Z_s = 0;
            u_i_ag_s = 0;
            u_i_ah_s = 0;
            u_ai_c_s = new int[10];
            u_z_g_s = true;
//#else
        if (var2 >= 0 && var2 < u_astr_b.length) {
            u_i_av_h = var2 <= u_astr_b.length ? var2 : 0;
            u_str_i = var0;
            u_i_ab_h = -1;
            u_i_X_h = 0;
            u_i_aa_h = -1;
            u_i_Z_h = 0;
            u_i_ag_h = 0;
            u_i_ah_h = 0;
            u_ai_c_h = new int[10];
            u_z_g_h = true;
//#endif
            u_font_a = Font.getFont(0, 0, 8);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_b_a_s = 0;
            u_b_b_s = 0;
//#else
            u_b_a = 0;
            u_b_b = 0;
//#endif
            new Thread(new InGamePromotion()).start();
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_ac_s = 4 + u_i_V_s;
//#else
        u_i_ac_h = 4 + u_i_V_h;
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_Z_s = findFirstAvailablePage();
        if (u_z_f_s) {
            u_canvas_a.setCommandListener(u_os_a);
//#else
        u_i_Z_h = findFirstAvailablePage();
        if (u_z_f_h) {
            u_canvas_a.setCommandListener(u_oh_a);
//#endif
        }
    }

    private static int countAvailablePages() {
        int var0 = 0;

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var1 = 0; var1 < u_az_b_s.length; var1++) {
            if (u_az_b_s[var1]) {
//#else
        for (int var1 = 0; var1 < u_az_b.length; var1++) {
            if (u_az_b[var1]) {
//#endif
                var0++;
            }
        }

        return var0;
    }

    private static int findFirstAvailablePage() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var0 = 0; var0 < u_az_b_s.length; var0++) {
            if (u_az_b_s[var0]) {
//#else
        for (int var0 = 0; var0 < u_az_b.length; var0++) {
            if (u_az_b[var0]) {
//#endif
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_str_h_s != null) {
//#else
        if (u_str_h != null) {
//#endif
            int var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((var0 = u_str_h_s.length()) <= 0) {
                u_str_h_s = null;
//#else
            if ((var0 = u_str_h.length()) <= 0) {
                u_str_h = null;
//#endif
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String var6 = "";
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_str_h_s = u_str_h_s.toUpperCase();
//#else
                u_str_h = u_str_h.toUpperCase();
//#endif

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (((var8 = u_str_h_s.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
//#else
                    if (((var8 = u_str_h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
//#endif
                        var6 = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h_s.charAt(var7 + 1) == 'n' || u_str_h_s.charAt(var7 + 1) == 'N')) {
//#else
                    } else if (var7 < var0 - 1 && var8 == '\\' && (u_str_h.charAt(var7 + 1) == 'n' || u_str_h.charAt(var7 + 1) == 'N')) {
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var3 += getGlyphField(var8, u_i_P_s);
//#else
                        var3 += getGlyphField(var8, u_i_P_h);
//#endif
                        if (var8 == ' ') {
                            var2 = var6.length() - 1;
                            var4 = var3;
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var3 >= u_i_aw_s) {
//#else
                    if (var3 >= u_i_aw_h) {
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_str_h_s = var6;
//#else
                u_str_h = var6;
//#endif
            }
        }
    }

    private static void loadStep(int var0) {
        byte[] var1 = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_L_s = 0;
//#else
        u_i_L_h = 0;
//#endif
        switch (var0) {
            case -1:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aimage_b_s = new Image[u_i_J_s];
                u_aimage_c_s = new Image[u_i_V_s];
                (u_aaimage_a_s = new Image[3][])[0] = new Image[u_astr_c_s.length];
                u_aaimage_a_s[1] = new Image[u_astr_d_s.length];
                u_aaimage_a_s[2] = new Image[u_astr_e_s.length];
//#else
                u_aimage_b = new Image[u_i_J_h];
                u_aimage_c = new Image[u_i_V_h];
                (u_aaimage_a_h = new Image[3][])[0] = new Image[u_astr_c.length];
                u_aaimage_a_h[1] = new Image[u_astr_d.length];
                u_aaimage_a_h[2] = new Image[u_astr_e.length];
//#endif
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                var1 = readDataEntry(var0);

//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var2 = 0; var2 < u_i_av_s; var2++) {
//#else
                for (int var2 = 0; var2 < u_i_av_h; var2++) {
//#endif
                    var0 = readU16(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_i_L_s += var0;
//#else
                    u_i_L_h += var0;
//#endif
                }

                readU16(var1);
                u_astr_f = new String[var0 = readU16(var1)];
                byte[] var3 = new byte[var0];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                System.arraycopy(var1, u_i_L_s, var3, 0, var0);
                u_i_L_s += var0;
//#else
                System.arraycopy(var1, u_i_L_h, var3, 0, var0);
                u_i_L_h += var0;
//#endif
                readU16(var1);
                int var4;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_as_a_s = new short[var4 = var1[u_i_L_s++] & 0xFF | (var1[u_i_L_s++] & 255) << 8];
//#else
                u_as_a_h = new short[var4 = var1[u_i_L_h++] & 0xFF | (var1[u_i_L_h++] & 255) << 8];
//#endif

                for (int var5 = 0; var5 < var4 - 1; var5++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_a_s[var5] = (short)((var1[u_i_L_s++] & 255) + ((var1[u_i_L_s++] & 255) << 8));
//#else
                    u_as_a_h[var5] = (short)((var1[u_i_L_h++] & 255) + ((var1[u_i_L_h++] & 255) << 8));
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_as_a_s[var4 - 1] = (short)var0;
//#else
                u_as_a_h[var4 - 1] = (short)var0;
//#endif

                for (int var6 = 0; var6 < var4; var6++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var0 = var6 == 0 ? 0 : u_as_a_s[var6 - 1] & 65535;
//#else
                    var0 = var6 == 0 ? 0 : u_as_a_h[var6 - 1] & 65535;
//#endif
                    int var7;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if ((var7 = (u_as_a_s[var6] & '\uffff') - var0) != 0) {
//#else
                    if ((var7 = (u_as_a_h[var6] & '\uffff') - var0) != 0) {
//#endif
                        try {
                            StringBuffer var8 = new StringBuffer(var7 / 2 + 2);

                            for (int var9 = var0; var9 < var0 + var7; u_astr_f[var6] = var8.toString().toUpperCase()) {
                                if ((var3[var9] & 128) == 0) {
                                    var8.append((char)(var3[var9++] & 0xFF));
                                } else if ((var3[var9] & 224) == 192) {
                                    if (var9 + 1 >= var0 + var7 || (var3[var9 + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var8.append((char)((var3[var9++] & 31) << 6 | var3[var9++] & 63));
                                } else {
                                    if ((var3[var9] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (var9 + 2 >= var0 + var7 || (var3[var9 + 1] & 192) != 128 || (var3[var9 + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    var8.append((char)((var3[var9++] & 15) << 12 | (var3[var9++] & 63) << 6 | var3[var9++] & 63));
                                }
                            }
                        } catch (Exception var10) {
                        }
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_z_f_s) {
                    u_command_a = new Command(getText(u_i_w_s), 4, 1);
                    u_command_b = new Command(getText(u_i_x_s), 2, 1);
//#else
                if (u_z_f_h) {
                    u_command_a = new Command(getText(u_i_w_h), 4, 1);
                    u_command_b = new Command(getText(u_i_x_h), 2, 1);
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aimage_a_s = new Image[3];
//#else
                u_aimage_a = new Image[3];
//#endif
                byte[] var12 = new byte[(var1 = readDataEntry(var0)).length];
                System.arraycopy(var1, 0, var12, 0, var1.length);
                var0 = readU16(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_L_s = 0;
                u_aimage_a_s[0] = readImage(var1);
                u_aimage_a_s[1] = recolorPngPalette(var12, 2, var0, 1, 46319);
                u_aimage_a_s[2] = recolorPngPalette(var12, 2, var0, 1, 16711680);
//#else
                u_i_L_h = 0;
                u_aimage_a[0] = readImage(var1);
                u_aimage_a[1] = recolorPngPalette(var12, 2, var0, 1, 46319);
                u_aimage_a[2] = recolorPngPalette(var12, 2, var0, 1, 16711680);
//#endif
                int var13 = readU16(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_ab_a_s = new byte[(readU16(var1) + 1) * (4 + u_i_aD_s)];
                int var14 = var13 / (6 + u_i_aD_s);
//#else
                u_ab_a_h = new byte[(readU16(var1) + 1) * (4 + u_i_aD_h)];
                int var14 = var13 / (6 + u_i_aD_h);
//#endif

                for (int var15 = 0; var15 < var14; var15++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var0 = readU16(var1) * (4 + u_i_aD_s);
                    System.arraycopy(var1, u_i_L_s, u_ab_a_s, var0, 4 + u_i_aD_s);
                    u_i_L_s = u_i_L_s + 4 + u_i_aD_s;
//#else
                    var0 = readU16(var1) * (4 + u_i_aD_h);
                    System.arraycopy(var1, u_i_L_h, u_ab_a_h, var0, 4 + u_i_aD_h);
                    u_i_L_h = u_i_L_h + 4 + u_i_aD_h;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_h_s = (u_i_M_s = u_ab_a_s[32 * (4 + u_i_aD_s) + u_i_Q_s]) == 13 ? 0 : -1;
//#else
                u_i_h_h = (u_i_M_h = u_ab_a_h[32 * (4 + u_i_aD_h) + u_i_Q_h]) == 13 ? 0 : -1;
//#endif
                formatPromoText();
                return;
            case 3:
                var1 = readDataEntry(var0);

//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var16 = 0; var16 < u_i_J_s; var16++) {
//#else
                for (int var16 = 0; var16 < u_i_J_h; var16++) {
//#endif
                    if (var16 != 13 && var16 != 12) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_aimage_b_s[var16] = readImage(var1);
//#else
                        u_aimage_b[var16] = readImage(var1);
//#endif
                    }
                }

                return;
            case 4:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var17 = 0; var17 < u_i_U_s; var17++) {
                    u_aimage_c_s[var17] = readImage(readDataEntry(var0));
//#else
                for (int var17 = 0; var17 < u_i_U_h; var17++) {
                    u_aimage_c[var17] = readImage(readDataEntry(var0));
//#endif
                }

                return;
            case 5:
                byte[] var18 = readBlock(var1 = readDataEntry(var0));
                int var19 = var18.length;
                byte var20 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aimage_c_s[u_i_l_s] = Image.createImage(var18, var20, var19);
//#else
                u_aimage_c[u_i_l_h] = Image.createImage(var18, var20, var19);
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var21 = 0; var21 < u_i_av_s; var21++) {
//#else
                for (int var21 = 0; var21 < u_i_av_h; var21++) {
//#endif
                    readImage(var1);
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_image_a_s = readImage(var1);
//#else
                u_image_a = readImage(var1);
//#endif
                return;
            case 6:
            case 7:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                int var22 = (var0 == 6 ? u_astr_c_s.length : u_astr_d_s.length) - 1;
//#else
                int var22 = (var0 == 6 ? u_astr_c.length : u_astr_d.length) - 1;
//#endif
                int var23 = var0 == 6 ? 0 : 1;
                var1 = readDataEntry(var0);

                int var24;
                for (var24 = 0; var24 < var22; var24++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_aaimage_a_s[var23][var24] = readImage(var1);
//#else
                    u_aaimage_a_h[var23][var24] = readImage(var1);
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aaimage_a_s[var23][var24] = u_aimage_b_s[11];
                u_aimage_c_s[var0 == 6 ? u_i_m_s : u_i_n_s] = u_aimage_b_s[10];
//#else
                u_aaimage_a_h[var23][var24] = u_aimage_b[11];
                u_aimage_c[var0 == 6 ? u_i_m_h : u_i_n_h] = u_aimage_b[10];
//#endif
                return;
            case 8:
                var1 = readDataEntry(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aimage_c_s[u_i_o_s] = readImage(var1);
                if ((u_astr_b_s[u_i_av_s].equals("JP") || u_astr_b_s[u_i_av_s].equals("DOCOMO")) && u_image_b_s == null) {
                    u_image_b_s = readImage(var1);
//#else
                u_aimage_c[u_i_o_h] = readImage(var1);
                if ((u_astr_b[u_i_av_h].equals("JP") || u_astr_b[u_i_av_h].equals("DOCOMO")) && u_image_b == null) {
                    u_image_b = readImage(var1);
//#endif
                    return;
                }
                break;
            default:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var0 == u_ai_a_s[0]) {
//#else
                if (var0 == u_ai_a_h[0]) {
//#endif
                    var1 = readDataEntry(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_aimage_c_s[u_i_p_s] = readImage(var1);
//#else
                    u_aimage_c[u_i_p_h] = readImage(var1);
//#endif
                    return;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var0 == u_i_i_s) {
//#else
                if (var0 == u_i_i_h) {
//#endif
                    um_a_66();
                }
        }
    }

    private static void releaseResources(boolean var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var1 = 0; var1 < u_aaimage_a_s.length; var1++) {
            if (u_aaimage_a_s[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_s[var1].length; var2++) {
                    u_aaimage_a_s[var1][var2] = null;
//#else
        for (int var1 = 0; var1 < u_aaimage_a_h.length; var1++) {
            if (u_aaimage_a_h[var1] != null) {
                for (int var2 = 0; var2 < u_aaimage_a_h[var1].length; var2++) {
                    u_aaimage_a_h[var1][var2] = null;
//#endif
                }
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var3 = 0; var3 < u_aimage_c_s.length; var3++) {
            u_aimage_c_s[var3] = null;
//#else
        for (int var3 = 0; var3 < u_aimage_c.length; var3++) {
            u_aimage_c[var3] = null;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_image_a_s = null;
        u_image_b_s = null;
//#else
        u_image_a = null;
        u_image_b = null;
//#endif
        if (var0) {
            um_a_66();
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ab_a_s = null;
            u_aimage_a_s = null;
//#else
            u_ab_a_h = null;
            u_aimage_a = null;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var4 = 0; var4 < u_i_J_s; var4++) {
                u_aimage_b_s[var4] = null;
//#else
            for (int var4 = 0; var4 < u_i_J_h; var4++) {
                u_aimage_b[var4] = null;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_aimage_b_s = null;
            u_as_a_s = null;
//#else
            u_aimage_b = null;
            u_as_a_h = null;
//#endif
            u_astr_f = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_c_s = null;
            u_str_i_s = null;
            u_aimage_c_s = null;
            u_aaimage_a_s = null;
//#else
            u_ai_c_h = null;
            u_str_i = null;
            u_aimage_c = null;
            u_aaimage_a_h = null;
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_X_s == 5) {
                u_i_X_s = u_i_aa_s;
                u_i_ab_s = -1;
//#else
            if (u_i_X_h == 5) {
                u_i_X_h = u_i_aa_h;
                u_i_ab_h = -1;
//#endif
            }
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_X_s == 0 || u_i_X_s == 2) {
                u_i_aa_s = u_i_X_s;
                u_i_X_s = 5;
//#else
            if (u_i_X_h == 0 || u_i_X_h == 2) {
                u_i_aa_h = u_i_X_h;
                u_i_X_h = 5;
//#endif
            }
        }
    }

    public static boolean um_a_75(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_z_h_s) {
//#else
        if (!u_z_h_h) {
//#endif
            return true;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_Y_s = var0;
        switch (u_i_X_s) {
//#else
        u_i_Y_h = var0;
        switch (u_i_X_h) {
//#endif
            case 0:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_i_ab_s >= u_i_ac_s) {
//#else
                if (u_i_ab_h >= u_i_ac_h) {
//#endif
                    um_e_292();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_i_X_s = 1;
//#else
                    u_i_X_h = 1;
//#endif
                    um_d_273();
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    loadStep(u_i_ab_s);
//#else
                    loadStep(u_i_ab_h);
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_ab_s++;
//#else
                u_i_ab_h++;
//#endif
                break;
            case 1:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                switch (u_i_Y_s) {
//#else
                switch (u_i_Y_h) {
//#endif
                    case 21:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_z_k_s && u_i_ah_s > 0 && --u_i_ah_s - u_i_ag_s < 0) {
                            u_i_ag_s--;
//#else
                        if (u_z_k_h && u_i_ah_h > 0 && --u_i_ah_h - u_i_ag_h < 0) {
                            u_i_ag_h--;
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_i_an_s <= 1) {
//#else
                        if (u_i_an_h <= 1) {
//#endif
                            return false;
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_i_Z_s == 0) {
                            u_i_Z_s = u_i_V_s - 1;
//#else
                        if (u_i_Z_h == 0) {
                            u_i_Z_h = u_i_V_h - 1;
//#endif
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_i_Z_s--;
//#else
                            u_i_Z_h--;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        while (!u_az_b_s[u_i_Z_s]) {
                            if (u_i_Z_s == 0) {
                                u_i_Z_s = u_i_V_s - 1;
//#else
                        while (!u_az_b[u_i_Z_h]) {
                            if (u_i_Z_h == 0) {
                                u_i_Z_h = u_i_V_h - 1;
//#endif
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                u_i_Z_s--;
//#else
                                u_i_Z_h--;
//#endif
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_z_d_s = true;
//#else
                        u_z_d_h = true;
//#endif
                    case 24:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_i_an_s > 1) {
                            if (!u_z_d_s) {
                                if (u_i_Z_s == u_i_V_s - 1) {
                                    u_i_Z_s = 0;
//#else
                        if (u_i_an_h > 1) {
                            if (!u_z_d_h) {
                                if (u_i_Z_h == u_i_V_h - 1) {
                                    u_i_Z_h = 0;
//#endif
                                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    u_i_Z_s++;
//#else
                                    u_i_Z_h++;
//#endif
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                while (!u_az_b_s[u_i_Z_s]) {
                                    if (u_i_Z_s == u_i_V_s - 1) {
                                        u_i_Z_s = 0;
//#else
                                while (!u_az_b[u_i_Z_h]) {
                                    if (u_i_Z_h == u_i_V_h - 1) {
                                        u_i_Z_h = 0;
//#endif
                                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        u_i_Z_s++;
//#else
                                        u_i_Z_h++;
//#endif
                                    }
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                u_z_e_s = true;
//#else
                                u_z_e_h = true;
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_i_ag_s = 0;
                            u_i_ah_s = 0;
//#else
                            u_i_ag_h = 0;
                            u_i_ah_h = 0;
//#endif
                            um_d_273();
                        }

                        return false;
                    case 25:
                    case 27:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_i_X_s = 6;
//#else
                        u_i_X_h = 6;
//#endif
                        return false;
                    case 26:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_i_X_s = 4;
//#else
                        u_i_X_h = 4;
//#endif
                        return false;
                    case 32:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_z_k_s && u_i_ah_s < u_i_ae_s - 1 && ++u_i_ah_s - u_i_ag_s >= u_i_af_s) {
                            u_i_ag_s++;
//#else
                        if (u_z_k_h && u_i_ah_h < u_i_ae_h - 1 && ++u_i_ah_h - u_i_ag_h >= u_i_af_h) {
                            u_i_ag_h++;
//#endif
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var0 = u_i_Z_s;
//#else
                var0 = u_i_Z_h;
//#endif
                loadStep(
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_i_ab_s = u_ai_e_s[var0] == 4
                        ? u_ai_e_s[var0]
                        : (var0 == u_i_l_s ? 5 : (var0 == u_i_m_s ? 6 : (var0 == u_i_n_s ? 7 : (var0 == u_i_o_s ? 8 : (var0 == u_i_p_s ? u_ai_a_s[0] : -1)))))
//#else
                    u_i_ab_h = u_ai_e_h[var0] == 4
                        ? u_ai_e_h[var0]
                        : (var0 == u_i_l_h ? 5 : (var0 == u_i_m_h ? 6 : (var0 == u_i_n_h ? 7 : (var0 == u_i_o_h ? 8 : (var0 == u_i_p_h ? u_ai_a_h[0] : -1)))))
//#endif
                );
                um_e_292();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_X_s = 1;
//#else
                u_i_X_h = 1;
//#endif
                break;
            case 3:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                switch (u_i_Y_s) {
//#else
                switch (u_i_Y_h) {
//#endif
                    case 25:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_str_g_s = null;
//#else
                        u_str_g = null;
//#endif
                        return false;
                    case 26:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_i_X_s = 1;
                        u_str_f_s = null;
//#else
                        u_i_X_h = 1;
                        u_str_f = null;
//#endif
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_z_f_s) {
//#else
                if (u_z_f_h) {
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_z_g_s = false;
//#else
                u_z_g_h = false;
//#endif
                return true;
            case 5:
            default:
                break;
            case 6:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                String var1 = u_astr_g[u_i_Z_s];
                if (u_z_k_s) {
                    var1 = u_aastr_a[u_i_ad_s][u_i_ah_s];
//#else
                String var1 = u_astr_g[u_i_Z_h];
                if (u_z_k_h) {
                    var1 = u_aastr_a[u_i_ad_h][u_i_ah_h];
//#endif
                }

                if (var1 != null && var1.length() > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_z_b_s) {
//#else
                    if (u_z_b_h) {
//#endif
                        int var2;
                        if ((var2 = var1.indexOf("&lg=")) == -1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var1 = var1 + "&lg=" + u_astr_b_s[u_i_av_s];
//#else
                            var1 = var1 + "&lg=" + u_astr_b[u_i_av_h];
//#endif
                        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var1 = var1.substring(0, var2) + "&lg=" + u_astr_b_s[u_i_av_s] + var1.substring(var2 + "&lg=".length() + 2);
//#else
                            var1 = var1.substring(0, var2) + "&lg=" + u_astr_b[u_i_av_h] + var1.substring(var2 + "&lg=".length() + 2);
//#endif
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_str_g_s = var1;
//#else
                    u_str_g = var1;
//#endif
                }
        }

        return false;
    }

    private static void um_d_273() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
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
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_Z_s == u_i_n_s) {
            u_i_ad_s = 1;
            u_z_k_s = true;
            u_z_j_s = false;
//#else
        if (u_i_Z_h == u_i_n_h) {
            u_i_ad_h = 1;
            u_z_k_h = true;
            u_z_j_h = false;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_Z_s == u_i_o_s || u_i_Z_s == u_i_p_s) {
            u_z_j_s = true;
//#else
        if (u_i_Z_h == u_i_o_h || u_i_Z_h == u_i_p_h) {
            u_z_j_h = true;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_aq_s = u_i_s_s;
        if (u_ai_e_s[u_i_Z_s] == 4) {
            u_i_aq_s = u_i_t_s;
//#else
        u_i_aq_h = u_i_s_h;
        if (u_ai_e_h[u_i_Z_h] == 4) {
            u_i_aq_h = u_i_t_h;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_k_s) {
            u_i_ae_s = u_ai_d_s[u_i_ad_s];
//#else
        if (u_z_k_h) {
            u_i_ae_h = u_ai_d_h[u_i_ad_h];
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    public static void um_a_162(Graphics var0) {
        if (u_z_h_s) {
//#else
    public static void um_a_166(Graphics var0) {
        if (u_z_h_h) {
//#endif
            Graphics var1 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            setClipClamped(var0, 0, 0, u_i_aw_s, u_i_ax_s);
            setClipClamped(var1, 0, 0, u_i_aw_s, u_i_ax_s);
            switch (u_i_X_s) {
//#else
            setClipClamped(var0, 0, 0, u_i_aw_h, u_i_ax_h);
            setClipClamped(var1, 0, 0, u_i_aw_h, u_i_ax_h);
            switch (u_i_X_h) {
//#endif
                case 0:
                    var0.setColor(0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var0.fillRect(0, 0, u_i_aw_s, u_i_ax_s);
                    int var2 = u_i_aw_s * 3 / 4;
                    int var3 = u_i_ac_s;
                    int var4 = u_i_ab_s;
//#else
                    var0.fillRect(0, 0, u_i_aw_h, u_i_ax_h);
                    int var2 = u_i_aw_h * 3 / 4;
                    int var3 = u_i_ac_h;
                    int var4 = u_i_ab_h;
//#endif
                    int var5 = var2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var6 = u_i_az_s;
//#else
                    int var6 = u_i_az_h;
//#endif
                    Graphics var7 = var0;
                    if (var4 > var3) {
                        var4 = var3;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var8 = (u_i_aw_s - var5) / 2;
//#else
                    int var8 = (u_i_aw_h - var5) / 2;
//#endif
                    var7.setColor(16777215);
                    var7.drawRect(var8, var6, var5, 6);
                    int var9 = (var5 - 2 - 2) * var4 / var3 + 1;
                    var7.setColor(16711680);
                    var7.fillRect(var8 + 1 + 1, var6 + 1 + 1, var9, 3);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_str_i_s != null && !u_str_i_s.trim().equals("")) {
//#else
                    if (u_str_i != null && !u_str_i.trim().equals("")) {
//#endif
                        var0.setColor(16777215);
                        var0.setFont(u_font_a);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var0.drawString(u_str_i_s, u_i_ay_s, u_i_az_s - 5, 33);
//#else
                        var0.drawString(u_str_i, u_i_ay_h, u_i_az_h - 5, 33);
//#endif
                        return;
                    }
                    break;
                case 1:
                    um_b_248(var1);
                    if (System.currentTimeMillis() % 1000L > 500L) {
                        Graphics var10 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (u_z_j_s) {
                            var10.setColor(u_i_b_s);
                            if (u_az_a_s[0]) {
//#else
                        if (u_z_j_h) {
                            var10.setColor(u_i_b_h);
                            if (u_az_a[0]) {
//#endif
                                var10.setColor(16744192);
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_i_R_s = 0;
                            var10.fillRect(u_i_at_s, u_i_au_s, u_i_ar_s, u_i_as_s + 1);
                            um_a_118(u_i_aq_s, var10, u_i_ay_s, u_i_au_s + (u_i_as_s >> 1), 3);
//#else
                            u_i_R_h = 0;
                            var10.fillRect(u_i_at_h, u_i_au_h, u_i_ar_h, u_i_as_h + 1);
                            um_a_120(u_i_aq_h, var10, u_i_ay_h, u_i_au_h + (u_i_as_h >> 1), 3);
//#endif
                        }

                        return;
                    }
                    break;
                case 2:
                    int var11 = u_font_a.getHeight();
                    var0.setColor(255);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var0.fillRect(0, u_i_az_s - var11 - 5, u_i_aw_s, var11 << 1);
                    int var12 = u_i_R_s;
                    u_i_R_s = 0;
                    um_a_118(u_i_I_s, var0, u_i_ay_s, u_i_az_s - var11, 65);
                    u_i_R_s = var12;
//#else
                    var0.fillRect(0, u_i_az_h - var11 - 5, u_i_aw_h, var11 << 1);
                    int var12 = u_i_R_h;
                    u_i_R_h = 0;
                    um_a_120(u_i_I_h, var0, u_i_ay_h, u_i_az_h - var11, 65);
                    u_i_R_h = var12;
//#endif
                    return;
                case 3:
                    um_b_248(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    int var13 = u_i_ax_s * 40 / 100;
                    int var14 = u_i_aw_s;
                    int var15 = u_i_ax_s - (var13 << 1);
//#else
                    int var13 = u_i_ax_h * 40 / 100;
                    int var14 = u_i_aw_h;
                    int var15 = u_i_ax_h - (var13 << 1);
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var0.drawRect(0, var13, var14 - 1, u_i_ax_s - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax_s - (var13 << 1) - 3);
                    um_a_118(u_i_C_s, var0, u_i_ay_s, u_i_az_s, 3);
                    um_c_269(var0);
//#else
                    var0.drawRect(0, var13, var14 - 1, u_i_ax_h - (var13 << 1) - 1);
                    var0.drawRect(1, var13 + 1, var14 - 3, u_i_ax_h - (var13 << 1) - 3);
                    um_a_120(u_i_C_h, var0, u_i_ay_h, u_i_az_h, 3);
                    drawSoftKeyIcons(var0);
//#endif
                case 4:
                default:
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void um_b_248(Graphics var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_z_a_s = true;
        um_a_118(u_i_aq_s, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P_s) / 2;
        int var2 = getGlyphField(32, u_i_Q_s) / 3;
        u_i_ar_s = u_i_T_s + var1;
        u_i_as_s = u_i_S_s + var2;
        if ((u_i_S_s + u_i_as_s) % 2 != 0) {
            u_i_as_s++;
//#else
        u_z_a_h = true;
        um_a_120(u_i_aq_h, null, 0, 0, 3);
        int var1 = getGlyphField(32, u_i_P_h) / 2;
        int var2 = getGlyphField(32, u_i_Q_h) / 3;
        u_i_ar_h = u_i_T_h + var1;
        u_i_as_h = u_i_S_h + var2;
        if ((u_i_S_h + u_i_as_h) % 2 != 0) {
            u_i_as_h++;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_at_s = u_i_ay_s - u_i_ar_s / 2;
        if (u_ai_e_s[u_i_Z_s] == 4 || u_i_Z_s == u_i_p_s) {
            u_i_au_s = u_i_f_s - u_i_as_s / 2;
        } else if (u_i_Z_s == u_i_l_s || u_i_Z_s == u_i_o_s) {
            u_i_au_s = u_i_g_s - u_i_as_s / 2;
//#else
        u_i_at_h = u_i_ay_h - u_i_ar_h / 2;
        if (u_ai_e_h[u_i_Z_h] == 4 || u_i_Z_h == u_i_p_h) {
            u_i_au_h = u_i_f_h - u_i_as_h / 2;
        } else if (u_i_Z_h == u_i_l_h || u_i_Z_h == u_i_o_h) {
            u_i_au_h = u_i_g_h - u_i_as_h / 2;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_az_a_s[0] && u_i_Z_s == u_i_p_s) {
            u_i_au_s = u_i_ax_s * 80 / 100;
//#else
        if (u_az_a[0] && u_i_Z_h == u_i_p_h) {
            u_i_au_h = u_i_ax_h * 80 / 100;
//#endif
        }

        var0.setColor(16777215);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_az_a_s[0]) {
//#else
        if (u_az_a[0]) {
//#endif
            var0.setColor(0);
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0.fillRect(0, 0, u_i_aw_s, u_i_ax_s);
        if (u_z_k_s) {
//#else
        var0.fillRect(0, 0, u_i_aw_h, u_i_ax_h);
        if (u_z_k_h) {
//#endif
            Graphics var3 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var2 = u_i_e_s;
            if (u_i_ax_s > 128) {
                drawImage(var3, u_aimage_c_s[u_i_Z_s], u_i_ay_s, u_i_e_s, 17);
                var2 += u_aimage_c_s[u_i_Z_s].getHeight();
//#else
            var2 = u_i_e_h;
            if (u_i_ax_h > 128) {
                drawImage(var3, u_aimage_c[u_i_Z_h], u_i_ay_h, u_i_e_h, 17);
                var2 += u_aimage_c[u_i_Z_h].getHeight();
//#endif
            }

            int var4 = var2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_R_s = 2;
            um_a_118(u_i_ap_s, var3, u_i_ay_s, var4, 17);
            int var5 = Math.max(2 * u_i_M_s, u_aaimage_a_s[u_i_ad_s][u_aai_a_s[u_i_ad_s][0]].getHeight());
            u_z_a_s = true;
            um_a_118(u_i_ap_s, null, 0, 0, 0);
            int var6 = var4 + u_i_S_s;
            var4 = var2 = u_i_ax_s * 7 / 100;
            int var7 = u_i_ax_s / 2 - var6 << 1;
            int var8 = u_i_ax_s - u_aimage_b_s[8].getHeight() - 2 - var6;
            u_i_af_s = u_i_ae_s;
            if (var7 / var5 >= u_i_ae_s) {
                var6 = var6 + var7 / 2 - u_i_af_s * var5 / 2;
//#else
            u_i_R_h = 2;
            um_a_120(u_i_ap_h, var3, u_i_ay_h, var4, 17);
            int var5 = Math.max(2 * u_i_M_h, u_aaimage_a_h[u_i_ad_h][u_aai_a_h[u_i_ad_h][0]].getHeight());
            u_z_a_h = true;
            um_a_120(u_i_ap_h, null, 0, 0, 0);
            int var6 = var4 + u_i_S_h;
            var4 = var2 = u_i_ax_h * 7 / 100;
            int var7 = u_i_ax_h / 2 - var6 << 1;
            int var8 = u_i_ax_h - u_aimage_b[8].getHeight() - 2 - var6;
            u_i_af_h = u_i_ae_h;
            if (var7 / var5 >= u_i_ae_h) {
                var6 = var6 + var7 / 2 - u_i_af_h * var5 / 2;
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var8 / var5 < u_i_ae_s) {
                    u_i_af_s = (var8 - var4 * 2) / var5;
//#else
                if (var8 / var5 < u_i_ae_h) {
                    u_i_af_h = (var8 - var4 * 2) / var5;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var6 = var6 + var8 / 2 - u_i_af_s * var5 / 2;
//#else
                var6 = var6 + var8 / 2 - u_i_af_h * var5 / 2;
//#endif
            }

            var8 = var6;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_af_s < u_i_ae_s) {
//#else
            if (u_i_af_h < u_i_ae_h) {
//#endif
                var7 = 16777215;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_i_ag_s > 0) {
                    um_a_167(var3, u_i_ay_s, var8 - var4, var2, var7, true, false);
//#else
                if (u_i_ag_h > 0) {
                    um_a_171(var3, u_i_ay_h, var8 - var4, var2, var7, true, false);
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_i_ag_s + u_i_af_s < u_i_ae_s) {
                    um_a_167(var3, u_i_ay_s, var8 + u_i_af_s * var5 + var4, var2, var7, true, true);
//#else
                if (u_i_ag_h + u_i_af_h < u_i_ae_h) {
                    um_a_171(var3, u_i_ay_h, var8 + u_i_af_h * var5 + var4, var2, var7, true, true);
//#endif
                }
            }

            var8 = var6 + var5 / 2 + 1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_al_s = u_i_aw_s - 3 * u_aimage_b_s[5].getWidth();
            if (u_i_aw_s > u_i_ax_s) {
                u_i_al_s = u_i_al_s - u_aimage_b_s[5].getWidth() / 2;
//#else
            u_i_al_h = u_i_aw_h - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw_h > u_i_ax_h) {
                u_i_al_h = u_i_al_h - u_aimage_b[5].getWidth() / 2;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_aj_s = (u_i_aw_s >> 1) - (u_i_al_s >> 1);
            var7 = u_i_aw_s / 100;
            var4 = (var2 = u_i_aj_s + var7) + u_aaimage_a_s[u_i_ad_s][0].getWidth() + var7;
//#else
            u_i_aj_h = (u_i_aw_h >> 1) - (u_i_al_h >> 1);
            var7 = u_i_aw_h / 100;
            var4 = (var2 = u_i_aj_h + var7) + u_aaimage_a_h[u_i_ad_h][0].getWidth() + var7;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var9 = u_i_ag_s; var9 < u_i_ag_s + u_i_af_s; var9++) {
                int var10 = u_aai_a_s[u_i_ad_s][var9];
                drawImage(var3, u_aaimage_a_s[u_i_ad_s][var10], var2, var8, 6);
                if (u_i_ad_s == 2 || var10 == u_aai_b_s[u_i_ad_s].length - 1) {
                    u_i_R_s = 2;
//#else
            for (int var9 = u_i_ag_h; var9 < u_i_ag_h + u_i_af_h; var9++) {
                int var10 = u_aai_a_h[u_i_ad_h][var9];
                drawImage(var3, u_aaimage_a_h[u_i_ad_h][var10], var2, var8, 6);
                if (u_i_ad_h == 2 || var10 == u_aai_b[u_i_ad_h].length - 1) {
                    u_i_R_h = 2;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                drawBitmapText(getText(u_aai_b_s[u_i_ad_s][var10]), var3, var4, var8, 6);
//#else
                drawBitmapText(getText(u_aai_b[u_i_ad_h][var10]), var3, var4, var8, 6);
//#endif
                var8 += var5;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_ai_s = u_i_ah_s - u_i_ag_s;
            u_i_ak_s = var6 + var5 * u_i_ai_s;
            u_i_am_s = var5;
//#else
            u_i_ai_h = u_i_ah_h - u_i_ag_h;
            u_i_ak_h = var6 + var5 * u_i_ai_h;
            u_i_am_h = var5;
//#endif
            var3.setColor(16545540);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3.drawRect(u_i_aj_s, u_i_ak_s, u_i_al_s, u_i_am_s);
        } else if (u_i_Z_s == u_i_p_s) {
            int var11 = u_i_aw_s / 2;
            var1 = (u_i_ax_s << 3) / 100;
            drawImage(var0, u_aimage_c_s[u_i_p_s], var11, var1, 17);
            u_z_a_s = true;
            um_a_118(u_i_q_s, null, 0, 0, 0);
            u_aimage_c_s[u_i_Z_s].getHeight();
            if (u_az_a_s[0]) {
                u_i_R_s = 0;
//#else
            var3.drawRect(u_i_aj_h, u_i_ak_h, u_i_al_h, u_i_am_h);
        } else if (u_i_Z_h == u_i_p_h) {
            int var11 = u_i_aw_h / 2;
            var1 = (u_i_ax_h << 3) / 100;
            drawImage(var0, u_aimage_c[u_i_p_h], var11, var1, 17);
            u_z_a_h = true;
            um_a_120(u_i_q_h, null, 0, 0, 0);
            u_aimage_c[u_i_Z_h].getHeight();
            if (u_az_a[0]) {
                u_i_R_h = 0;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            drawString(getText(u_i_r_s), var0, u_i_aw_s - (u_aimage_b_s[4].getWidth() + 8 << 1), u_i_aw_s / 2, u_i_ax_s * 60 / 100, 3);
        } else if (u_i_Z_s == u_i_l_s) {
            boolean var12 = u_i_ax_s >= 128;
            boolean var13 = u_str_h_s != null && u_str_h_s.length() > 0;
            var2 = var12 ? u_aimage_b_s[10].getHeight() : 0;
            int var14 = u_i_e_s + var2 * 3 / 5;
            if (u_aimage_c_s[u_i_l_s].getWidth() > 220) {
//#else
            drawString(getText(u_i_r_h), var0, u_i_aw_h - (u_aimage_b[4].getWidth() + 8 << 1), u_i_aw_h / 2, u_i_ax_h * 60 / 100, 3);
        } else if (u_i_Z_h == u_i_l_h) {
            boolean var12 = u_i_ax_h >= 128;
            boolean var13 = u_str_h != null && u_str_h.length() > 0;
            var2 = var12 ? u_aimage_b[10].getHeight() : 0;
            int var14 = u_i_e_h + var2 * 3 / 5;
            if (u_aimage_c[u_i_l_h].getWidth() > 220) {
//#endif
                var0.setColor(13421772);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var0.fillRect(u_i_ay_s + 20, var14, 3, 54);
//#else
                var0.fillRect(u_i_ay_h + 20, var14, 3, 54);
//#endif
                var14 += 54;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            } else if (u_aimage_c_s[u_i_l_s].getWidth() > 140) {
//#else
            } else if (u_aimage_c[u_i_l_h].getWidth() > 140) {
//#endif
                var0.setColor(14145495);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var0.fillRect(u_i_ay_s + 14, var14, 2, 37);
//#else
                var0.fillRect(u_i_ay_h + 14, var14, 2, 37);
//#endif
                var14 += 37;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            } else if (u_aimage_c_s[u_i_l_s].getWidth() > 100) {
//#else
            } else if (u_aimage_c[u_i_l_h].getWidth() > 100) {
//#endif
                var0.setColor(14465464);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var0.fillRect(u_i_ay_s + 11, var14, 1, 26);
//#else
                var0.fillRect(u_i_ay_h + 11, var14, 1, 26);
//#endif
                var14 += 26;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            var14 += u_aimage_c_s[u_i_l_s].getHeight();
            drawImage(var0, u_aimage_c_s[u_i_l_s], u_i_ay_s, var14, 33);
            drawImage(var0, u_image_a_s, u_i_ay_s + (u_aimage_c_s[u_i_l_s].getWidth() >> 1) + 1, var14, 40);
//#else
            var14 += u_aimage_c[u_i_l_h].getHeight();
            drawImage(var0, u_aimage_c[u_i_l_h], u_i_ay_h, var14, 33);
            drawImage(var0, u_image_a, u_i_ay_h + (u_aimage_c[u_i_l_h].getWidth() >> 1) + 1, var14, 40);
//#endif
            if (var12) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                drawImage(var0, u_aimage_b_s[10], u_i_ay_s, u_i_e_s, 17);
//#else
                drawImage(var0, u_aimage_b[10], u_i_ay_h, u_i_e_h, 17);
//#endif
            }

            if (var13) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_R_s = 2;
                int var15 = u_i_au_s - var14;
//#else
                u_i_R_h = 2;
                int var15 = u_i_au_h - var14;
//#endif
                byte var16 = 3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_i_M_s << 1 > var15) {
                    var14 += u_i_M_s / 3;
//#else
                if (u_i_M_h << 1 > var15) {
                    var14 += u_i_M_h / 3;
//#endif
                    var16 = 17;
                } else {
                    var14 += var15 / 2;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                drawString(u_str_h_s, var0, u_i_aw_s, u_i_ay_s, var14, var16);
//#else
                drawString(u_str_h, var0, u_i_aw_h, u_i_ay_h, var14, var16);
//#endif
            }
//#if DEV_W910I_1MB || DEV_W910I_600KB
        } else if (u_i_Z_s == u_i_o_s) {
            boolean var17 = u_i_ax_s >= 128;
            var1 = u_aimage_c_s[u_i_Z_s].getWidth() * 70 / 100;
            var2 = u_aimage_c_s[u_i_Z_s].getHeight() >> 1;
            int var18 = (u_i_aw_s >> 1) - (var1 >> 1);
            int var19 = (u_i_ax_s >> 1) - (var2 >> 1);
//#else
        } else if (u_i_Z_h == u_i_o_h) {
            boolean var17 = u_i_ax_h >= 128;
            var1 = u_aimage_c[u_i_Z_h].getWidth() * 70 / 100;
            var2 = u_aimage_c[u_i_Z_h].getHeight() >> 1;
            int var18 = (u_i_aw_h >> 1) - (var1 >> 1);
            int var19 = (u_i_ax_h >> 1) - (var2 >> 1);
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (var26 + var24 > u_i_ax_s) {
                var24 = u_i_ax_s - var26;
//#else
            if (var26 + var24 > u_i_ax_h) {
                var24 = u_i_ax_h - var26;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (var2 + var25 > u_i_aw_s) {
                var25 = u_i_aw_s - var2;
//#else
            if (var2 + var25 > u_i_aw_h) {
                var25 = u_i_aw_h - var2;
//#endif
            }

            for (int var28 = var26; var28 < var26 + var24; var28++) {
                int var29 = 250 + (var28 - var26) * -9 / var24;
                int var30 = 209 + (var28 - var26) * -139 / var24;
                int var31 = 45 + (var28 - var26) * -24 / var24;
                var27.setColor(var29, var30, var31);
                var27.drawLine(var2, var28, var2 + var25, var28);
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var32 = u_i_ax_s / 2;
            drawImage(var0, u_aimage_c_s[u_i_Z_s], u_i_ay_s, var32, 3);
//#else
            int var32 = u_i_ax_h / 2;
            drawImage(var0, u_aimage_c[u_i_Z_h], u_i_ay_h, var32, 3);
//#endif
            if (var17) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                drawImage(var0, u_aimage_b_s[10], u_i_ay_s, u_i_e_s, 17);
//#else
                drawImage(var0, u_aimage_b[10], u_i_ay_h, u_i_e_h, 17);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_image_b_s == null) {
                u_z_a_s = true;
                drawString(getText(u_i_ap_s), null, 0, 0, 0, 0);
                var32 -= u_i_S_s / 2;
                var1 = u_i_R_s;
                u_i_R_s = 0;
                drawString(getText(u_i_ap_s), var0, u_aimage_c_s[u_i_Z_s].getWidth() / 2, u_i_ay_s, var32, 17);
                u_i_R_s = var1;
//#else
            if (u_image_b == null) {
                u_z_a_h = true;
                drawString(getText(u_i_ap_h), null, 0, 0, 0, 0);
                var32 -= u_i_S_h / 2;
                var1 = u_i_R_h;
                u_i_R_h = 0;
                drawString(getText(u_i_ap_h), var0, u_aimage_c[u_i_Z_h].getWidth() / 2, u_i_ay_h, var32, 17);
                u_i_R_h = var1;
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                drawImage(var0, u_image_b_s, u_i_ay_s, u_i_ax_s / 2, 3);
//#else
                drawImage(var0, u_image_b, u_i_ay_h, u_i_ax_h / 2, 3);
//#endif
            }
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_z_a_s = true;
            drawString(getText(u_i_ap_s), var0, 0, 0, 0, 0);
            int var33 = u_aimage_c_s[u_i_Z_s].getHeight();
//#else
            u_z_a_h = true;
            drawString(getText(u_i_ap_h), var0, 0, 0, 0, 0);
            int var33 = u_aimage_c[u_i_Z_h].getHeight();
//#endif
            var1 = 0;
            var2 = 0;
            boolean var34 = false;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_T_s > u_i_aw_s - (u_aimage_b_s[9].getWidth() << 1)) {
                var1 = u_aimage_b_s[9].getHeight();
//#else
            if (u_i_T_h > u_i_aw_h - (u_aimage_b[9].getWidth() << 1)) {
                var1 = u_aimage_b[9].getHeight();
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var35 = var33 + u_i_S_s + var1;
            int var36 = Math.max(0, u_i_ax_s - var35);
            int var37 = u_i_aw_s <= 176 ? 2 : 0;
            if (u_i_S_s > (u_i_M_s << 1) + var37 && var36 / 3 > (u_i_M_s + var37) / 2) {
                var35 = var33 + (u_i_M_s << 1) + var1;
                var36 = Math.max(0, u_i_ax_s - var35);
//#else
            int var35 = var33 + u_i_S_h + var1;
            int var36 = Math.max(0, u_i_ax_h - var35);
            int var37 = u_i_aw_h <= 176 ? 2 : 0;
            if (u_i_S_h > (u_i_M_h << 1) + var37 && var36 / 3 > (u_i_M_h + var37) / 2) {
                var35 = var33 + (u_i_M_h << 1) + var1;
                var36 = Math.max(0, u_i_ax_h - var35);
//#endif
                var34 = true;
            }

            int var38 = var36 / 3;
            if (var1 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = u_i_ax_s - u_aimage_b_s[9].getHeight();
                var35 = var33 + u_i_S_s;
                var36 = Math.max(0, u_i_ax_s - var35);
                if (u_i_S_s > (u_i_M_s << 1) + var37 && var36 / 3 > u_i_S_s - (u_i_M_s + var37 << 1)) {
                    var35 = var33 + (u_i_M_s << 1);
                    var36 = Math.max(0, u_i_ax_s - var35);
//#else
                var1 = u_i_ax_h - u_aimage_b[9].getHeight();
                var35 = var33 + u_i_S_h;
                var36 = Math.max(0, u_i_ax_h - var35);
                if (u_i_S_h > (u_i_M_h << 1) + var37 && var36 / 3 > u_i_S_h - (u_i_M_h + var37 << 1)) {
                    var35 = var33 + (u_i_M_h << 1);
                    var36 = Math.max(0, u_i_ax_h - var35);
//#endif
                    var34 = true;
                }

                var33 = var36 / 3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var33 * 2 + u_i_S_s + u_aimage_c_s[u_i_Z_s].getHeight() < var1) {
//#else
                if (var33 * 2 + u_i_S_h + u_aimage_c[u_i_Z_h].getHeight() < var1) {
//#endif
                    var38 = var33;
                }
            }

            var1 = var38;
            var33 = var38;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            drawImage(var0, u_aimage_c_s[u_i_Z_s], u_i_ay_s, var33, 17);
            var1 += var38 + u_aimage_c_s[u_i_Z_s].getHeight();
            if (u_az_a_s[0]) {
                u_i_R_s = 0;
//#else
            drawImage(var0, u_aimage_c[u_i_Z_h], u_i_ay_h, var33, 17);
            var1 += var38 + u_aimage_c[u_i_Z_h].getHeight();
            if (u_az_a[0]) {
                u_i_R_h = 0;
//#endif
            }

            if (var34) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2 = -(u_i_M_s / 2);
//#else
                var2 = -(u_i_M_h / 2);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            drawString(getText(u_i_ap_s), var0, 0, u_i_ay_s, var1 + var2, 17);
//#else
            drawString(getText(u_i_ap_h), var0, 0, u_i_ay_h, var1 + var2, 17);
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        um_c_269(var0);
        if (u_i_an_s > 1) {
//#else
        drawSoftKeyIcons(var0);
        if (u_i_an_h > 1) {
//#endif
            int var39 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var40 = 5;
            byte var41 = 7;
            byte var42 = 1;
            byte var43 = 3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_z_d_s) {
//#else
            if (u_z_d_h) {
//#endif
                var40 = 4;
                var42 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_W_s++;
//#else
                u_i_W_h++;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_z_e_s) {
//#else
            if (u_z_e_h) {
//#endif
                var41 = 6;
                var43 = 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_W_s++;
//#else
                u_i_W_h++;
//#endif
            }

            int var44;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var45 = (var44 = var39 + 1 + u_aimage_b_s[var40].getWidth()) - u_aimage_b_s[var40].getWidth() * 20 / 100;
            drawImage(var0, u_aimage_b_s[var40], var44, u_i_az_s, 10);
            drawImage(var0, u_aimage_b_s[var42], var45, u_i_az_s, 10);
            drawImage(var0, u_aimage_b_s[var41], u_i_aw_s - var44, u_i_az_s, 6);
            drawImage(var0, u_aimage_b_s[var43], u_i_aw_s - var45, u_i_az_s, 6);
            if (u_i_W_s > 4) {
                u_z_d_s = false;
                u_z_e_s = false;
                u_i_W_s = 0;
//#else
            int var45 = (var44 = var39 + 1 + u_aimage_b[var40].getWidth()) - u_aimage_b[var40].getWidth() * 20 / 100;
            drawImage(var0, u_aimage_b[var40], var44, u_i_az_h, 10);
            drawImage(var0, u_aimage_b[var42], var45, u_i_az_h, 10);
            drawImage(var0, u_aimage_b[var41], u_i_aw_h - var44, u_i_az_h, 6);
            drawImage(var0, u_aimage_b[var43], u_i_aw_h - var45, u_i_az_h, 6);
            if (u_i_W_h > 4) {
                u_z_d_h = false;
                u_z_e_h = false;
                u_i_W_h = 0;
//#endif
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static void um_a_167(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
//#else
    private static void um_a_171(Graphics var0, int var1, int var2, int var3, int var4, boolean param5, boolean var6) { int var5 = param5 ? 1 : 0;
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static void um_c_269(Graphics var0) {
        int var1 = u_i_ax_s - 2;
        int var2 = u_i_c_s;
        int var3 = u_i_aw_s - u_i_d_s;
        if (!u_z_f_s) {
            if (((u_b_a_s = (byte)((u_b_a_s = (byte)(u_b_a_s | 1)) | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b_s[9], var2, var1, 36);
//#else
    private static void drawSoftKeyIcons(Graphics var0) {
        int var1 = u_i_ax_h - 2;
        int var2 = u_i_c_h;
        int var3 = u_i_aw_h - u_i_d_h;
        if (!u_z_f_h) {
            if (((u_b_a = (byte)((u_b_a = (byte)(u_b_a | 1)) | 2)) & 1) != 0) {
                drawImage(var0, u_aimage_b[9], var2, var1, 36);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((u_b_a_s & 2) != 0) {
                drawImage(var0, u_aimage_b_s[8], var3, var1, 40);
//#else
            if ((u_b_a & 2) != 0) {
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
        var0[var1 + 4 + 3] = (byte)(var4 >> 16 & 0xFF);
        var0[var1 + 4 + 3 + 1] = (byte)(var4 >> 8 & 0xFF);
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var3 = Math.min(var3, u_i_aw_s);
        var4 = Math.min(var4, u_i_ax_s);
//#else
        var3 = Math.min(var3, u_i_aw_h);
        var4 = Math.min(var4, u_i_ax_h);
//#endif
        var0.setClip(var1, var2, var3, var4);
    }

    public final void run() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        while (u_z_g_s) {
//#else
        while (u_z_g_h) {
//#endif
            try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_str_g_s != null) {
                    if ((u_str_d_s = u_str_g_s) != null && u_str_d_s.length() > 0) {
                        String var0 = u_str_d_s;
                        u_str_d_s = null;
//#else
                if (u_str_g != null) {
                    if ((u_str_d = u_str_g) != null && u_str_d.length() > 0) {
                        String var0 = u_str_d;
                        u_str_d = null;
//#endif
                        new StringBuffer().append("urlPlatformRequest = ").append(var0);

                        try {
                            String var1 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_mIDlet_a_s.platformRequest(var1);
//#else
                            u_mIDlet_a.platformRequest(var1);
//#endif
                            Thread.sleep(200L);
                        } catch (Exception var2) {
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_i_X_s = 1;
                        u_mIDlet_a_s.notifyDestroyed();
//#else
                        u_i_X_h = 1;
                        u_mIDlet_a.notifyDestroyed();
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_str_g_s = null;
//#else
                    u_str_g = null;
//#endif
                }

                Thread.sleep(1000L);
            } catch (Exception var3) {
            }
        }
    }

    public final void commandAction(Command var0, Displayable var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_f_s) {
//#else
        if (u_z_f_h) {
//#endif
            if (var0 == u_command_a) {
                um_a_75(25);
                return;
            }

            if (var0 == u_command_b) {
                um_a_75(26);
            }
        }
    }

    private static InputStream openResource(String var0) {
        return "a".getClass().getResourceAsStream(var0);
    }

    private static void um_e_292() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var0 = u_i_aw_s;
//#else
        int var0 = u_i_aw_h;
//#endif

        try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var1 = u_i_aw_s - 3 * u_aimage_b_s[5].getWidth();
            if (u_i_aw_s > u_i_ax_s) {
                var1 -= u_aimage_b_s[5].getWidth() / 2;
//#else
            int var1 = u_i_aw_h - 3 * u_aimage_b[5].getWidth();
            if (u_i_aw_h > u_i_ax_h) {
                var1 -= u_aimage_b[5].getWidth() / 2;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var2 = (u_i_aw_s >> 1) - (var1 >> 1);
            int var3 = u_i_aw_s / 100;
//#else
            int var2 = (u_i_aw_h >> 1) - (var1 >> 1);
            int var3 = u_i_aw_h / 100;
//#endif
            int var4;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = (var4 = var2 + var3) + u_aaimage_a_s[u_i_ad_s][0].getWidth() + var3;
//#else
            var3 = (var4 = var2 + var3) + u_aaimage_a_h[u_i_ad_h][0].getWidth() + var3;
//#endif
            var0 = var2 + var1 - var3;
        } catch (Exception var5) {
        }

        try {
            for (int var6 = 0; var6 < u_astr_f.length; var6++) {
                if (u_astr_f[var6] != null
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    && (var6 == u_i_s_s || var6 == u_i_u_s || var6 == u_i_y_s || var6 < u_i_q_s || var6 >= u_i_D_s && var6 < u_i_F_s + u_astr_d_s.length)
                    )
                 {
//#else
                    && (var6 == u_i_s_h || var6 == u_i_u_h || var6 == u_i_y_h || var6 < u_i_q_h || var6 >= u_i_D_h && var6 < u_i_F_h + u_astr_d.length)) {
//#endif
                    int var7;
                    int var8;
                    label160: {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var7 = u_i_aw_s;
//#else
                        var7 = u_i_aw_h;
//#endif
                        var8 = 3;
                        int var9;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if ((u_astr_c_s.length <= 1 || var6 < u_i_D_s || var6 >= u_i_D_s + u_astr_c_s.length)
                            && (u_astr_d_s.length <= 1 || var6 < u_i_F_s || var6 >= u_i_F_s + u_astr_d_s.length)) {
                            if (var6 != u_i_s_s && var6 != u_i_u_s && var6 != u_i_y_s) {
                                if (var6 != u_i_q_s - 1) {
//#else
                        if ((u_astr_c.length <= 1 || var6 < u_i_D_h || var6 >= u_i_D_h + u_astr_c.length)
                            && (u_astr_d.length <= 1 || var6 < u_i_F_h || var6 >= u_i_F_h + u_astr_d.length)) {
                            if (var6 != u_i_s_h && var6 != u_i_u_h && var6 != u_i_y_h) {
                                if (var6 != u_i_q_h - 1) {
//#endif
                                    break label160;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var9 = u_aimage_c_s[u_i_o_s] != null ? u_aimage_c_s[u_i_o_s].getWidth() >> 1 : u_i_aw_s;
//#else
                                var9 = u_aimage_c[u_i_o_h] != null ? u_aimage_c[u_i_o_h].getWidth() >> 1 : u_i_aw_h;
//#endif
                            } else {
                                var8 = 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var9 = u_i_aw_s - (u_aimage_b_s[9].getWidth() << 1) - 8;
//#else
                                var9 = u_i_aw_h - (u_aimage_b[9].getWidth() << 1) - 8;
//#endif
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

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_astr_b_s[u_i_av_s].equals("ZH-TW") && var19.indexOf(124) == -1 && var19.indexOf(32) == -1 && var19.length() > 5) {
//#else
                    if (u_astr_b[u_i_av_h].equals("ZH-TW") && var19.indexOf(124) == -1 && var19.indexOf(32) == -1 && var19.length() > 5) {
//#endif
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
        boolean var7 = false;
        short var8 = 0;

        for (int var9 = 0; var9 < var3; var9++) {
            char var10;
            if ((var10 = var0.charAt(var9)) == ' ') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_s));
//#else
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_h));
//#endif
                int var11 = var6;
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), u_i_P_s) > var1) {
//#else
                if (var6 == var3 - 2 && var4 + getGlyphField(var0.charAt(var6 + 1), u_i_P_h) > var1) {
//#endif
                    var6 = var11;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
//#else
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
//#endif
                    var4 = 0;
                }

                if (var4 > var1) {
                    var7 = false;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_s))) {
//#else
                    for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_h))) {
//#endif
                        var12--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && var0.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

                    if (var13 == 1 && var9 == var3 - 2) {
                        var6 = var11;
                    } else {
                        var9 = --var6;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
//#else
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
//#endif
                    var4 = 0;
                }
            } else if (var10 == '|') {
                if (!var2) {
                    break;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_s));
//#else
                var4 = (short)(var4 + getGlyphField(var10, u_i_P_h));
//#endif
                var6 = (short)var9;
                var7 = true;
                var8 = 0;
                if (var4 > var1) {
                    var7 = false;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_s))) {
//#else
                    for (int var14 = var6; var14 >= 0 && var0.charAt(var14) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_P_h))) {
//#endif
                        var14--;
                    }

                    while (var6 < var3 && var0.charAt(var6) == ' ') {
                        var6++;
                    }

                    var9 = --var6;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)var4;
//#else
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)var4;
//#endif
                    var4 = 0;
                }
            } else if (var10 == '\n') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_as_b_s[var5++] = (short)var9;
                u_as_b_s[var5++] = var4;
//#else
                u_as_b_h[var5++] = (short)var9;
                u_as_b_h[var5++] = var4;
//#endif
                var4 = 0;
                var8 = 0;
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                int var15 = getGlyphField(var10, u_i_P_s) + u_i_h_s;
//#else
                int var15 = getGlyphField(var10, u_i_P_h) + u_i_h_h;
//#endif
                var8 = (short)(var8 + var15);
                if ((var4 = (short)(var4 + var15)) > var1 && var7) {
                    var7 = false;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_s))) {
//#else
                    for (int var16 = var6; var16 >= 0 && var0.charAt(var16) == ' '; var4 = (short)(var4 - getGlyphField(32, u_i_Q_h))) {
//#endif
                        var16--;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_b_s[var5++] = (short)(var6 + 1);
                    u_as_b_s[var5++] = (short)(var4 - var8);
//#else
                    u_as_b_h[var5++] = (short)(var6 + 1);
                    u_as_b_h[var5++] = (short)(var4 - var8);
//#endif
                    var4 = 0;
                    var9 = var6;
                }
            }
        }

        if (var4 != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_as_b_s[var5++] = (short)var3;
            u_as_b_s[var5++] = var4;
//#else
            u_as_b_h[var5++] = (short)var3;
            u_as_b_h[var5++] = var4;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_as_b_s[0] = (short)(var5 / 2);
        return u_as_b_s;
//#else
        u_as_b_h[0] = (short)(var5 / 2);
        return u_as_b_h;
//#endif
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
