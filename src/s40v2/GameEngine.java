import com.nokia.mid.ui.DirectGraphics;
import com.nokia.mid.ui.DirectUtils;
import com.nokia.mid.ui.FullCanvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public final class GameEngine extends FullCanvas implements Runnable {
    private static int[] u_ai_n;
    private static int[] u_ai_o;
    private static int[] u_ai_p;
    private static int[] u_ai_q;
    private static int[] u_ai_r;
    private static int[][] u_aai_b_e;
    private static int u_i_H_e = 3;
    private static int[][] u_aai_c;
    private static int u_i_I_e = 4;
    private static int[][] u_aai_d;
    private static int[] u_ai_s;
    private static boolean u_z_e_e = false;
    static Graphics u_graphics_a = null;
    private static Graphics u_graphics_b = null;
    private static DirectGraphics u_directGraphics_a = null;
    private static long u_j_c;
    private static int u_i_J_e = 3;
    static byte[] u_ab_a_e;
    private static byte[] u_ab_e_e;
    private static byte[] u_ab_f_e;
    private static boolean u_z_f_e;
    private static boolean u_z_g_e;
    private static boolean u_z_h_e = false;
    private static long u_j_d;
    private static boolean u_z_i = false;
    private static int u_i_K_e = 0;
    private static int u_i_L_e = 0;
    private static long u_j_e = 0L;
    private static long u_j_f = 0L;
    static int u_i_a_e;
    private static int u_i_M_e;
    private static int u_i_N_e;
    private static int u_i_O_e;
    private static byte u_b_b_e;
    static boolean u_z_a_e;
    private static boolean u_z_j;
    static int u_i_b_e;
    private static Graphics u_graphics_c;
    private static Image u_image_a_e;
    private static Graphics u_graphics_d = null;
    private static long u_j_g;
    private static Image u_image_b_e;
    private static Image u_image_c;
    private static String u_str_a_e;
    private static int[] u_ai_t;
    private static int u_i_P_e;
    private static boolean u_z_k;
    private static boolean[] u_az_a_e;
    private static int[] u_ai_u;
    private static int u_i_Q_e;
    private static int u_i_R_e;
    private static byte[] u_ab_g_e;
    static int u_i_c_e;
    private static int[] u_ai_v = new int[3];
    private static int u_i_S_e;
    private static boolean u_z_l;
    static boolean u_z_b_e;
    private static int u_i_T_e = 0;
    static int[] u_ai_a_e;
    private static String u_str_b_e;
    private static int u_i_U_e;
    private static int u_i_V_e;
    private static int u_i_W_e;
    private static boolean u_z_m;
    private static byte u_b_c_e;
    private static int u_i_X_e;
    private static int u_i_Y_e;
    private static byte[][][] u_aaab_a;
    private static int[][][] u_aaai_a;
    private static int[] u_ai_w;
    private static int u_i_Z_e = 0;
    private static int u_i_aa_e = -1;
    static int u_i_d_e;
    private static boolean u_z_n = true;
    static int u_i_e_e;
    static int u_i_f_e;
    private static long u_j_h;
    static int u_i_g_e;
    private static int u_i_ab_e;
    private static int u_i_ac_e;
    static UCls_a[] u_aoa_a;
    private static UCls_a[] u_aoa_c;
    private static byte[][] u_aab_a_e;
    private static Image[][] u_aaimage_a_e;
    private static int u_i_ad_e;
    private static Image u_image_d;
    private static Graphics u_graphics_e;
    private static int u_i_ae_e;
    private static int u_i_af_e;
    static UCls_a[] u_aoa_b;
    private static short[][] u_aas_c;
    private static short[][] u_aas_d;
    static int u_i_h_e;
    private static int u_i_ag_e;
    private static int u_i_ah_e;
    static int u_i_i_e;
    private static int u_i_ai_e;
    private static int u_i_aj_e;
    private static int u_i_ak_e;
    private static int u_i_al_e;
    private static int u_i_am_e;
    private static int u_i_an_e;
    static int u_i_j_e;
    static int u_i_k_e;
    static int u_i_l_e;
    static int u_i_m_e;
    private static int[] u_ai_x;
    private static UCls_a u_oa_a_e;
    private static int u_i_ao_e;
    private static int u_i_ap_e;
    private static int u_i_aq;
    private static int u_i_ar;
    private static int u_i_as;
    private static int u_i_at;
    private static int u_i_au;
    private static int u_i_av;
    private static int u_i_aw;
    static int u_i_n_e;
    static int u_i_o_e;
    private static int u_i_ax;
    static byte u_b_a_e;
    static int u_i_p_e;
    static int u_i_q_e;
    private static int u_i_ay;
    private static int u_i_az;
    static int u_i_r_e;
    static int[] u_ai_b_e;
    static int[] u_ai_c_e;
    static byte[] u_ab_b_e;
    static int u_i_s_e;
    private static int u_i_aA;
    private static byte[] u_ab_h_e;
    private static short[][][] u_aaas_a;
    static short[][] u_aas_a;
    private static int u_i_aB;
    private static int[] u_ai_y;
    private static int[][] u_aai_e;
    private static byte[] u_ab_i_e;
    private static short[][] u_aas_e;
    static short[][] u_aas_b;
    private static int[] u_ai_z;
    static int[] u_ai_d_e;
    private static int u_i_aC;
    static int[] u_ai_e_e;
    private static int[] u_ai_A;
    private static int[] u_ai_B;
    private static int u_i_aD;
    static byte[] u_ab_c_e;
    static short[] u_as_a_e;
    private static byte[] u_ab_j_e;
    private static short[] u_as_c_e;
    private static short[] u_as_d_e;
    static short[] u_as_b_e;
    static byte[] u_ab_d_e;
    static int[] u_ai_f_e;
    static int[] u_ai_g_e;
    static int[] u_ai_h_e;
    static int[] u_ai_i_e;
    static int[] u_ai_j_e;
    static int[] u_ai_k_e;
    static int[] u_ai_l;
    static int[] u_ai_m;
    private static int[] u_ai_C;
    private static int[] u_ai_D;
    private static int[] u_ai_E;
    private static int[] u_ai_F;
    private static short[] u_as_e_e;
    private static UCls_c[][] u_aaoc_a;
    private static int u_i_aE;
    private static int[] u_ai_G;
    private static int[] u_ai_H;
    private static int[] u_ai_I;
    private static int u_i_aF;
    private static int u_i_aG;
    private static int u_i_aH;
    private static int[] u_ai_J;
    private static int[] u_ai_K;
    private static int[] u_ai_L;
    private static int u_i_aI;
    private static int u_i_aJ;
    static UCls_c u_oc_a;
    static UCls_c u_oc_b;
    static int u_i_t_e;
    private static int u_i_aK;
    static int[][] u_aai_a_e = new int[40][2];
    static int u_i_u_e;
    private static int u_i_aL;
    private static boolean u_z_o;
    static int u_i_v_e;
    private static int u_i_aM;
    private static boolean u_z_p = true;
    private static boolean u_z_q = false;
    private static int[] u_ai_M;
    private static int[] u_ai_N;
    private static int[][] u_aai_f = new int[][]{{0}, {0, 1}, {1, 2}};
    private static boolean u_z_r = false;
    private static int u_i_aN;
    private static int u_i_aO;
    private static boolean u_z_s = false;
    private static int[] u_ai_O = new int[]{1300, 800, 400};
    private static int[] u_ai_P = new int[]{10, 10, 10};
    private static int[] u_ai_Q = new int[3];
    private static int[] u_ai_R = new int[3];
    private static int[] u_ai_S = new int[]{0, 0, 0, 0};
    private static int[] u_ai_T = new int[]{0, 0, 0, 0};
    private static int[] u_ai_U = new int[]{0, 9, 14, 16, 21, 27, 29, 500};
    private static int u_i_aP = 0;
    static int u_i_w_e = 0;
    private static int u_i_aQ = 0;
    static int u_i_x_e = 2;
    static boolean u_z_c_e = false;
    static int u_i_y_e = 0;
    static int u_i_z_e;
    static int u_i_A_e;
    static boolean u_z_d_e = true;
    static int u_i_B_e;
    private static boolean[] u_az_b_e = new boolean[3];
    private static byte[][] u_aab_b_e = new byte[3][u_aai_f.length];
    private static int[] u_ai_V = new int[]{0, 1, 1, 1, 1, 0, 1, 1, 1};
    private static short[] u_as_f_e = new short[]{
        0,
        32,
        48,
        49,
        50,
        51,
        52,
        53,
        54,
        55,
        56,
        57,
        33,
        35,
        37,
        38,
        39,
        34,
        40,
        41,
        60,
        62,
        42,
        43,
        44,
        45,
        46,
        47,
        124,
        58,
        59,
        61,
        63,
        0,
        64,
        65,
        66,
        67,
        68,
        69,
        70,
        71,
        72,
        73,
        74,
        75,
        76,
        77,
        78,
        79,
        80,
        81,
        82,
        83,
        84,
        85,
        86,
        87,
        88,
        89,
        90,
        192,
        194,
        0,
        200,
        201,
        202,
        203,
        206,
        207,
        212,
        0,
        217,
        219,
        220,
        0,
        199,
        196,
        214,
        204,
        205,
        210,
        211,
        250,
        193,
        209,
        0,
        105,
        191,
        195,
        0,
        0,
        0,
        321,
        218,
        0,
        0,
        0,
        1040,
        1041,
        1042,
        1043,
        1044,
        1045,
        1025,
        1046,
        1047,
        1048,
        1049,
        1050,
        1051,
        1052,
        1053,
        1054,
        1055,
        1056,
        1057,
        1058,
        1059,
        1061,
        1060,
        1062,
        1063,
        1064,
        1065,
        1066,
        1067,
        1068,
        1069,
        1070,
        1071,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        169,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        0,
        201,
        211,
        0,
        218,
        209,
        191,
        0,
        161,
        33,
        220,
        192,
        200,
        217,
        204,
        196,
        214,
        193,
        195,
        194,
        202,
        213,
        212,
        199,
        286,
        304,
        350,
        260,
        262,
        280,
        323,
        346,
        377,
        379,
        179,
        176,
        186
    };
    private static char[] u_ac_a = new char[12];
    private static boolean[] u_az_c = null;
    private static boolean u_z_t = true;
    private static int[] u_ai_W = null;
    private static int u_i_aR;
    private static int u_i_aS;
    static int u_i_C_e = 0;
    private static String u_str_c_e;
    private String u_str_d_e = "";
    private String u_str_e_e = "";
    private int u_i_aT = 0;
    private int u_i_aU = 0;
    static long u_j_a_e = 0L;
    private static boolean u_z_u = false;
    private int u_i_aV = 0;
    private static int u_i_aW = 0;
    private static boolean u_z_v = false;
    private static int[] u_ai_X = new int[]{0, 0, 0, 0};
    private static int[] u_ai_Y = new int[]{0, 0, 0, 0};
    private boolean u_z_w = false;
    private int u_i_aX = 0;
    static long u_j_b;
    private static long u_j_i;
    static int u_i_D_e;
    private static int u_i_aY;
    private static boolean u_z_x;
    private static boolean u_z_y;
    private static int u_i_aZ;
    private static int u_i_ba;
    static int u_i_E_e;
//#if DEV_S40V2AN6101
    private static int u_i_F_e;
//#else
    static int u_i_F_e;
//#endif
    private static UCls_a[] u_aoa_d = new UCls_a[4];
    private static UCls_a[] u_aoa_e;
    private static boolean u_z_z = false;
    private static UCls_a[] u_aoa_f = u_aoa_b;
    private static RecordStore u_recordStore_a;
    private static int u_i_bb = 10;
    private static int u_i_bc = 10;
    private static int u_i_bd;
    private static int u_i_be;
    private static boolean u_z_A;
    private static int[] u_ai_Z = new int[]{21, 21, 21, 21, 21, 21, 21};
    private static int[] u_ai_aa = new int[]{220, 0, 0, 0, 171, 3, 2976, 0, 0, 221, 1, 0, 1, 172, 0, 0, 2705603, -753, 222, 2, 0, 2, 173, 0, 0, 745514, -800};
    private static int u_i_bf = 20;
    private static int[] u_ai_ab = new int[]{204, 0, 1, -1, -1, 202, 1, 2, 200000, 150000, 203, 2, 3, 950000, 700000, 205, 3, 4, 200000, 150000};
    private static int[] u_ai_ac = new int[]{
        1984, 1506, 289, 4943, 58, 6, 2004, 1350, 315, 4307, 40, 7, 2002, 1255, 360, 5998, 36, 7, 1987, 1100, 324, 2936, 41, 6
    };
    static int u_i_G_e;
    private static String u_str_f_e;
    private static String[] u_astr_a_e;
    private static int u_i_bg = 0;
    private static int u_i_bh = 0;

    GameEngine() {
        u_ab_a_e = new byte[15];
        u_ab_e_e = new byte[15];
        u_i_aY = -1;
        u_z_x = false;
        u_z_y = true;
        u_i_aZ = 0;
        u_i_ba = 0;
        um_a_9(1);
        u_i_M_e = -1;
        u_i_N_e = -1;
        u_i_O_e = -1;
        u_z_a_e = true;
    }

    public final void hideNotify() {
        if (!u_z_h_e) {
            if (!u_z_h_e) {
                um_o_125();
                u_z_h_e = true;
                u_z_a_e = true;
                um_d_100();

                try {
                    UCls_b.um_f_107();
                    return;
                } catch (Exception var0) {
                }
            }
        }
    }

    public final void showNotify() {
        um_d_100();
        u_z_a_e = true;
        u_z_j = true;
        um_d_100();
        u_j_e = System.currentTimeMillis();
        if (u_z_h_e) {
            u_z_h_e = false;
        }
    }

    static void um_a_2() {
        u_i_a_e = -1;
    }

    public final void run() {
        try {
            u_z_i = true;

            while (u_i_a_e >= 0) {
                u_j_c = System.currentTimeMillis();
                if (!u_z_h_e) {
                    this.repaint();
                }

                if (u_i_a_e != 18) {
                    while (System.currentTimeMillis() - u_j_c < 100L) {
                        Thread.yield();
                    }
                } else if (u_i_J_e != 0) {
                    while (System.currentTimeMillis() - u_j_c < 1000 / u_i_J_e) {
                        Thread.yield();
                    }
                }
            }
        } catch (Exception var0) {
            var0.printStackTrace();
            u_i_a_e = -1;
        }

        GloftSORA.u_gloftSORA_a.destroyApp(true);
    }

    public final void paint(Graphics var0) { int var34 = 0;
        if (!u_z_i) {
            var0.setColor(0);
//#if DEV_S40V2AN6101
            var0.setClip(0, 0, 128, 160);
            var0.fillRect(0, 0, 128, 160);
//#else
            var0.setClip(0, 0, 128, 128);
            var0.fillRect(0, 0, 128, 128);
//#endif
        } else {
            if (!u_z_h_e) {
                u_i_L_e = (int)((u_j_d = System.currentTimeMillis()) - u_j_e);
                u_j_e = u_j_d;
                u_j_f = u_j_f + u_i_L_e;
                if (u_i_a_e != 32 && u_i_a_e != 35) {
                    u_i_K_e++;
                }

                for (int var1 = 0; var1 < 15; var1++) {
                    u_ab_a_e[var1] = u_ab_e_e[var1];
                    if (u_ab_e_e[var1] != 0) {
                        if (u_ab_e_e[var1] < 0) {
                            u_ab_e_e[var1] = 0;
                        } else if (u_ab_e_e[var1] < 126) {
                            u_ab_e_e[var1]++;
                            if (var1 >= 13) {
                                u_ab_e_e[var1] = (byte)(-u_ab_e_e[var1]);
                            }
                        }
                    }
                }

                try {
                    u_graphics_a = var0;
                    u_graphics_b = var0;
                    u_directGraphics_a = DirectUtils.getDirectGraphics(var0);
                    boolean var2 = false;
                    int var3 = 0;
                    int var4 = 0;
                    u_i_b_e = u_i_L_e << 2;
                    if (u_i_a_e >= 47 && !u_z_b_e && (u_z_j || u_ab_a_e[13] < 0)) {
                        u_i_O_e = u_i_a_e;
                        if (!u_z_j) {
                            um_o_125();
                        }

                        um_a_9(32);
                        um_d_100();
                    }

                    switch (u_i_a_e) {
                        case 0:
                            if (u_b_b_e == 0) {
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(0, 0, 128, 160);
//#else
                                u_graphics_a.fillRect(0, 0, 128, 128);
//#endif
                                UCls_b.um_f_107();
                                u_b_b_e++;
                            } else if (u_b_b_e == 1) {
                                u_b_b_e++;
                            } else {
                                um_a_9(-1);
                            }
                            break;
                        case 1:
                            u_graphics_a.setColor(16777215);
//#if DEV_S40V2AN6101
                            um_b_78(0, 0, 128, 160);
//#else
                            um_b_78(0, 0, 128, 128);
//#endif
                            Thread.yield();
                            UCls_b.um_a_36("/3");
                            u_image_b_e = UCls_b.um_a_7(0);
                            UCls_b.um_b_71();
                            um_a_9(2);
                            break;
                        case 2:
                            long var5;
                            if ((var5 = u_j_d - u_j_g) < 0L) {
                                var5 = -var5;
                            }

//#if DEV_S40V2AN6101
                            um_c_92(0, 160);
//#else
                            um_c_92(0, 128);
//#endif
                            if (u_b_b_e != 0 && (!u_z_a_e || u_b_b_e > 5)) {
                                if (u_b_b_e == 6 || u_z_a_e && u_b_b_e <= 15) {
                                    u_graphics_a.setColor(16777215);
//#if DEV_S40V2AN6101
                                    um_b_78(0, 0, 128, 160);
                                    u_graphics_a.drawImage(u_image_b_e, 64, 80, 3);
//#else
                                    um_b_78(0, 0, 128, 128);
                                    u_graphics_a.drawImage(u_image_b_e, 64, 64, 3);
//#endif
                                }
                            } else {
                                u_graphics_a.setColor(16777215);
//#if DEV_S40V2AN6101
                                um_b_78(0, 0, 128, 160);
                                u_graphics_a.drawImage(u_image_b_e, 64, 80, 3);
//#else
                                um_b_78(0, 0, 128, 128);
                                u_graphics_a.drawImage(u_image_b_e, 64, 64, 3);
//#endif
                                u_z_a_e = false;
                            }

                            if (u_b_b_e == 0) {
                                u_j_g = u_j_d;
                                u_b_b_e++;
                            } else if (u_b_b_e == 1) {
                                InGamePromotion.um_a_54(GloftSORA.u_gloftSORA_a, GloftSORA.u_oe_a);
                                (u_ai_M = new int[4])[0] = 154;
                                u_ai_M[1] = 13;
                                u_ai_M[2] = 15;
                                u_ai_M[3] = 16;
                                (u_ai_N = new int[4])[0] = 151;
                                u_ai_N[1] = 152;
                                u_ai_N[2] = 153;
                                u_ai_N[3] = 155;
                                if (InGamePromotion.isAvailable()) {
                                    (u_ai_n = new int[6])[0] = 2;
                                    if (InGamePromotion.getAvailabilityStatus() == 2) {
                                        u_ai_n[1] = 7;
                                    } else if (InGamePromotion.getAvailabilityStatus() == 0) {
                                        u_ai_n[1] = 6;
                                    } else {
                                        u_ai_n[1] = 8;
                                    }

                                    u_ai_n[2] = 3;
                                    u_ai_n[3] = 4;
                                    u_ai_n[4] = 5;
                                    u_ai_n[5] = 10;
                                } else {
                                    (u_ai_n = new int[5])[0] = 2;
                                    u_ai_n[1] = 3;
                                    u_ai_n[2] = 4;
                                    u_ai_n[3] = 5;
                                    u_ai_n[4] = 10;
                                }

                                (u_ai_o = new int[2])[0] = 22;
                                u_ai_o[1] = 23;
                                (u_ai_p = new int[6])[0] = 0;
                                u_ai_p[1] = 1;
                                u_ai_p[2] = 2;
                                u_ai_p[3] = 5;
                                u_ai_p[4] = 4;
                                u_ai_p[5] = 6;
                                (u_ai_q = new int[18])[0] = 46;
                                u_ai_q[1] = 48;
                                u_ai_q[2] = 50;
                                u_ai_q[3] = 52;
                                u_ai_q[4] = 54;
                                u_ai_q[5] = 56;
                                u_ai_q[6] = 58;
                                u_ai_q[7] = 60;
                                u_ai_q[8] = 62;
                                u_ai_q[9] = 64;
                                u_ai_q[10] = 66;
                                u_ai_q[11] = 68;
                                u_ai_q[12] = 70;
                                u_ai_q[13] = 72;
                                u_ai_q[14] = 74;
                                u_ai_q[15] = 76;
                                u_ai_q[16] = 78;
                                u_ai_q[17] = 80;
                                (u_ai_r = new int[18])[0] = 47;
                                u_ai_r[1] = 49;
                                u_ai_r[2] = 51;
                                u_ai_r[3] = 53;
                                u_ai_r[4] = 55;
                                u_ai_r[5] = 57;
                                u_ai_r[6] = 59;
                                u_ai_r[7] = 61;
                                u_ai_r[8] = 63;
                                u_ai_r[9] = 65;
                                u_ai_r[10] = 67;
                                u_ai_r[11] = 69;
                                u_ai_r[12] = 71;
                                u_ai_r[13] = 73;
                                u_ai_r[14] = 75;
                                u_ai_r[15] = 77;
                                u_ai_r[16] = 79;
                                u_ai_r[17] = 81;
                                if (InGamePromotion.isAvailable()) {
                                    (u_aai_b_e = new int[22][])[0] = new int[11];
                                    u_aai_b_e[0][0] = 14;
                                    u_aai_b_e[0][1] = 10;
                                    u_aai_b_e[0][2] = 33;
                                    u_aai_b_e[0][3] = 13;
                                    u_aai_b_e[0][4] = 18;
                                    u_aai_b_e[0][5] = 8;
                                    u_aai_b_e[0][6] = 9;
                                    u_aai_b_e[0][7] = 10;
                                    u_aai_b_e[0][8] = 12;
                                    u_aai_b_e[18] = new int[1];
                                    u_aai_b_e[18][0] = 4;
                                } else {
                                    (u_aai_b_e = new int[21][])[0] = new int[9];
                                    u_aai_b_e[0][0] = 14;
                                    u_aai_b_e[0][1] = 10;
                                    u_aai_b_e[0][2] = 33;
                                    u_aai_b_e[0][3] = 13;
                                    u_aai_b_e[0][4] = 8;
                                    u_aai_b_e[0][5] = 9;
                                    u_aai_b_e[0][6] = 10;
                                    u_aai_b_e[0][7] = 12;
                                }

                                int var6 = u_aai_b_e.length;
                                u_aai_b_e[13] = new int[7];
                                u_aai_b_e[13][0] = 39;
                                u_aai_b_e[13][1] = 35;
                                u_aai_b_e[13][2] = 33;
                                u_aai_b_e[13][3] = var6 - 3;
                                u_aai_b_e[13][4] = var6 - 3;
                                u_aai_b_e[13][5] = 6;
                                u_aai_b_e[13][6] = var6 - 3 + 1;
                                u_aai_b_e[var6 - 3] = new int[4];
                                u_aai_b_e[var6 - 3][0] = 40;
                                u_aai_b_e[var6 - 3][1] = 35;
                                u_aai_b_e[var6 - 3][2] = 33;
                                u_aai_b_e[var6 - 3][3] = 6;
                                u_aai_b_e[var6 - 3 + 1] = new int[7];
                                u_aai_b_e[var6 - 3 + 1][0] = 41;
                                u_aai_b_e[var6 - 3 + 1][1] = 35;
                                u_aai_b_e[var6 - 3 + 1][2] = 33;
                                u_aai_b_e[var6 - 3 + 1][3] = 6;
                                u_aai_b_e[var6 - 3 + 1][4] = 6;
                                u_aai_b_e[var6 - 3 + 1][5] = 6;
                                u_aai_b_e[var6 - 3 + 1][6] = 6;
                                u_aai_b_e[var6 - 3 + 2] = new int[3];
                                u_aai_b_e[var6 - 3 + 2][0] = 42;
                                u_aai_b_e[var6 - 3 + 2][1] = 35;
                                u_aai_b_e[var6 - 3 + 2][2] = 33;
                                u_aai_b_e[6] = new int[1];
                                u_aai_b_e[6][0] = 43;
                                u_aai_b_e[7] = new int[1];
                                u_aai_b_e[7][0] = -1;
                                u_aai_b_e[8] = new int[6];
                                u_aai_b_e[8][0] = 17;
                                u_aai_b_e[8][1] = 35;
                                u_aai_b_e[8][2] = 33;
                                u_aai_b_e[8][3] = 777;
                                u_aai_b_e[8][4] = 777;
                                u_aai_b_e[8][5] = 12;
                                u_aai_b_e[9] = new int[3];
                                u_aai_b_e[9][0] = 18;
                                u_aai_b_e[9][1] = 35;
                                u_aai_b_e[9][2] = 10;
                                u_aai_b_e[10] = new int[3];
                                u_aai_b_e[10][0] = 19;
                                u_aai_b_e[10][1] = 35;
                                u_aai_b_e[10][2] = 10;
                                u_aai_b_e[12] = new int[6];
                                u_aai_b_e[12][0] = 15;
                                u_aai_b_e[12][1] = 10;
                                u_aai_b_e[12][2] = 33;
                                u_aai_b_e[12][3] = -1;
                                u_aai_b_e[12][4] = 7;
                                u_aai_b_e[12][5] = 14;
                                u_aai_b_e[14] = new int[3];
                                u_aai_b_e[14][0] = 21;
                                u_aai_b_e[14][1] = 10;
                                u_aai_b_e[14][2] = 10;
                                (u_aai_c = new int[3][6])[0][0] = 0;
                                u_aai_c[0][1] = 220;
                                u_aai_c[0][2] = 28;
                                u_aai_c[0][3] = 172;
                                u_aai_c[0][4] = -25;
                                u_aai_c[0][5] = 18;
                                u_aai_c[1][0] = 2;
                                u_aai_c[1][1] = 221;
                                u_aai_c[1][2] = 29;
                                u_aai_c[1][3] = 173;
                                u_aai_c[1][4] = 0;
                                u_aai_c[1][5] = 15;
                                u_aai_c[2][0] = 1;
                                u_aai_c[2][1] = 222;
                                u_aai_c[2][2] = 30;
                                u_aai_c[2][3] = 172;
                                u_aai_c[2][4] = 32;
                                u_aai_c[2][5] = 21;
                                (u_aai_d = new int[4][3])[0][0] = 0;
                                u_aai_d[1][0] = 1;
                                u_aai_d[2][0] = 2;
                                u_aai_d[3][0] = 3;
                                (u_ai_s = new int[4])[0] = 3;
                                u_ai_s[1] = 2;
                                u_ai_s[2] = 7;
                                u_ai_s[3] = 9;
                                UCls_c.u_aai_a_c = null;
                                u_z_l = false;
                                u_z_b_e = true;
//#if DEV_S40V2AN6101
                                u_aoa_a = new UCls_a[13];
                                u_aoa_c = new UCls_a[10];
//#else
                                u_aoa_a = new UCls_a[12];
                                u_aoa_c = new UCls_a[9];
//#endif
                                u_aoa_b = new UCls_a[1];
                                UCls_a.u_as_a = new short[10000];
                                u_ab_g_e = new byte[4];
                                u_i_d_e = 1;
                                u_ai_a_e = new int[21];
                                u_ai_t = new int[10];
                                u_az_a_e = new boolean[10];
                                u_ai_u = new int[10];
                                u_z_k = true;
                                u_i_aL = 0;
                                u_z_o = false;
//#if DEV_S40V2AN6101
                                UCls_b.um_e_105(13);
//#else
                                UCls_b.um_d_100();
//#endif
                                u_aas_c = new short[1][1072];
                                u_aas_d = new short[1][4];

                                try {
                                    for (int var7 = 0; var7 < 1; var7++) {
                                        u_aas_d[var7][0] = -1;
                                        u_aas_d[var7][1] = 4;
                                        u_aas_d[var7][2] = 7;
                                        u_aas_d[var7][3] = 2;
                                        int var8 = u_as_f_e.length;

                                        for (int var9 = 0; var9 < u_aas_c[var7].length; var9++) {
                                            u_aas_c[var7][var9] = 0;
                                        }

                                        for (int var10 = 0; var10 < var8; var10++) {
                                            u_aas_c[var7][u_as_f_e[var10]] = (byte)var10;
                                        }
                                    }
                                } catch (Exception var11) {
                                }

                                u_b_b_e++;
                            } else if (u_b_b_e == 2) {
                                UCls_b.um_a_36("/6");
                                UCls_b.um_d_101(0);
                                u_str_a_e = UCls_b.um_a_6(0);
                                UCls_b.um_a_13(1, 0);
                                UCls_b.um_b_71();
                                u_b_b_e++;
                            } else {
                                if (u_b_b_e != 3) {
                                    if (u_b_b_e == 4) {
                                        UCls_b.um_a_36("/11");
                                        um_a_29(0, true);
                                        UCls_b.um_b_71();
                                        UCls_b.um_a_36("/4");
                                        UCls_b.um_b_71();
                                        um_b_85(true);
                                        u_b_b_e++;
                                        break;
                                    }

                                    if (u_b_b_e == 5 && var5 > 4000L) {
                                        u_i_W_e = 0;
                                        u_b_b_e++;
                                        u_j_g = u_j_d;
                                        UCls_b.um_a_36("/3");
                                        u_image_b_e = UCls_b.um_a_7(1);
                                        UCls_b.um_b_71();
                                        u_z_a_e = true;
                                        break;
                                    }

                                    if (u_b_b_e == 6) {
                                        UCls_b.um_a_36("/3");
                                        u_image_b_e = UCls_b.um_a_7(1);
                                        UCls_b.um_b_71();
                                        u_z_a_e = true;
                                        u_b_b_e++;
                                        break;
                                    }

                                    if (u_b_b_e > 6 && u_b_b_e < 16) {
                                        u_b_b_e++;
                                        break;
                                    }

                                    if (u_b_b_e == 16) {
                                        u_b_b_e++;
                                        u_j_g = u_j_d;
                                        break;
                                    }

                                    if (u_b_b_e == 17 && this.u_i_aV < 4000) {
                                        if (this.u_i_aV == 0) {
                                            um_c_89();
                                            UCls_b.um_a_36("/6");
                                            UCls_b.um_d_101(0);
                                            this.u_str_d_e = um_a_38(UCls_b.um_a_6(10), 0, 128);
                                            u_aoa_b[0].um_a_35(this.u_str_d_e);
                                            this.u_i_aT = UCls_a.u_i_d;
                                            this.u_str_e_e = um_a_38(UCls_b.um_a_6(11), 0, 128);
                                            u_aoa_b[0].um_a_35(this.u_str_e_e);
                                            this.u_i_aU = UCls_a.u_i_d;
                                        }

//#if DEV_S40V2AN6101
                                        um_c_92(0, 160);
//#else
                                        um_c_92(0, 128);
//#endif
                                        u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                        um_b_78(0, 0, 128, 160);
//#else
                                        um_b_78(0, 0, 128, 128);
//#endif
                                        u_aoa_b[0].u_i_b = 1;
                                        if (this.u_i_aV < 2000) {
//#if DEV_S40V2AN6101
                                            um_a_39(this.u_str_d_e, (160 - this.u_i_aT) / 2, 17);
//#else
                                            um_a_39(this.u_str_d_e, (128 - this.u_i_aT) / 2, 17);
//#endif
                                        } else {
//#if DEV_S40V2AN6101
                                            um_a_39(this.u_str_e_e, (160 - this.u_i_aU) / 2, 17);
//#else
                                            um_a_39(this.u_str_e_e, (128 - this.u_i_aU) / 2, 17);
//#endif
                                        }

                                        this.u_i_aV = um_a_1();
                                        um_m_121();
                                        UCls_b.um_a_13(1, 0);
                                        break;
                                    }

                                    if (u_b_b_e == 17 && var5 > 8000L) {
                                        u_image_b_e = null;
                                        u_image_a_e = null;
                                        u_graphics_c = null;
                                        um_a_10(4);
                                        um_a_9(12);
                                    }
                                    break;
                                }

                                UCls_b.um_a_36("/9");
                                boolean var12 = false;
                                u_aoa_b[0] = new UCls_a();
                                u_aoa_b[0].um_a_63(UCls_b.um_a_11(0), 0);

                                for (int var13 = 0; var13 < u_aoa_b[0].u_i_a; var13++) {
                                    u_aoa_b[0].um_a_17(var13, 0, -1, -1);
                                }

                                u_aoa_b[0].u_as_c = u_aas_c[0];
                                u_aoa_b[0].u_as_d = u_aas_d[0];
                                u_aoa_f = u_aoa_b;
                                UCls_b.um_b_71();
                                u_b_b_e++;
                            }
                            break;
                        case 3:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 16:
                        case 20:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 48:
                        case 49:
                        default:
                            if (u_z_y) {
                                u_z_y = false;
                                u_i_aZ = 0;
                                u_i_ba = 0;
                                this.um_h_112(0);
                            }

                            this.um_h_112(1);
                            this.um_h_112(2);
                            if (u_z_x) {
                                this.um_h_112(3);
                                u_z_x = false;
                                u_z_y = true;
                                u_i_a_e = u_i_aY;
                                u_i_aY = -1;
                                um_a_9(u_i_a_e);
                            }

                            if (u_i_bc == 10 && u_i_bb != 10) {
                                u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(0, 149, 128, 11);
//#else
                                u_graphics_a.fillRect(0, 117, 128, 11);
//#endif
                            }

                            um_c_95(u_i_bc, true);
                            um_c_95(u_i_bb, false);
                            u_i_aZ++;
                            u_i_ba = u_i_ba + u_i_L_e;
                            break;
                        case 4:
                            (u_ab_f_e = new byte[15])[0] = 0;
                            u_ab_f_e[3] = 21;
                            u_ab_f_e[9] = 32;
                            u_ab_f_e[5] = 23;
                            u_ab_f_e[7] = 24;
                            u_ab_f_e[6] = 25;
                            u_ab_f_e[3] = 21;
                            u_ab_f_e[5] = 23;
                            u_ab_f_e[6] = 25;
                            u_ab_f_e[7] = 24;
                            u_ab_f_e[9] = 32;
                            u_ab_f_e[11] = 0;
                            u_ab_f_e[13] = 25;
                            u_ab_f_e[14] = 26;
                            InGamePromotion.um_a_35(UCls_b.um_a_6(0));
                            um_b_76(11, 6);
                            break;
                        case 6:
                            byte var14 = 0;

                            for (int var15 = 0; var15 != u_ab_f_e.length; var15++) {
                                if (u_ab_a_e[var15] < 0) {
                                    var14 = u_ab_f_e[var15];
                                }
                            }

                            if (u_ab_a_e[6] < 0 || u_ab_a_e[13] < 0) {
                                var14 = 25;
                            } else if (u_ab_a_e[14] < 0) {
                                var14 = 26;
                            }

                            InGamePromotion.um_a_47(u_graphics_a);
                            if (u_z_v = InGamePromotion.um_a_10(var14)) {
                                u_ab_f_e = null;
                                um_b_76(10, 14);
                                u_z_v = false;
                            }
                            break;
                        case 10:
                            if (u_z_a_e) {
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                um_b_78(0, 0, 128, 160);
//#else
                                um_b_78(0, 0, 128, 128);
//#endif
                            }

                            um_f_108(u_b_b_e);
                            u_z_a_e = false;
                            if (u_b_b_e > 0 && um_a_10(u_b_b_e)) {
                                um_d_101(0);
                                um_d_100();
                                um_a_9(u_i_N_e);
                                u_z_a_e = true;
                                break;
                            }

                            u_b_b_e++;
                            break;
                        case 11:
                            u_image_a_e = null;
                            u_graphics_c = null;

                            for (int var16 = 0; var16 < u_aoa_d.length; var16++) {
                                u_aoa_d[var16] = null;
                            }

//#if DEV_S40V2AN6101
                            for (int var17 = 0; var17 < 13; var17++) {
//#else
                            for (int var17 = 0; var17 < 12; var17++) {
//#endif
                                int var18 = var17;
                                u_aoa_a[var18] = null;
                            }

//#if DEV_S40V2AN6101
                            for (int var19 = 1; var19 < 10; var19++) {
//#else
                            for (int var19 = 1; var19 < 9; var19++) {
//#endif
                                int var20 = var19;
                                u_aoa_c[var20] = null;
                            }

//#if DEV_S40V2AN6101
                            UCls_b.um_d_100();
//#else
//#endif
                            UCls_b.um_e_104();
                            UCls_b.um_f_108(0);
                            UCls_c.u_i_t = u_aaai_a[u_ab_g_e[1]][u_ab_g_e[2]][5];
                            short var21 = 1;
                            if (u_i_c_e == 1 || u_i_c_e == 2) {
                                var21 = 1000;
                            }

                            u_ai_v[0] = u_aaai_a[u_ab_g_e[1]][u_ab_g_e[2]][6] * var21;
                            u_ai_v[1] = u_aaai_a[u_ab_g_e[1]][u_ab_g_e[2]][7] * var21;
                            u_ai_v[2] = u_aaai_a[u_ab_g_e[1]][u_ab_g_e[2]][8] * var21;
                            u_aaab_a = null;
                            u_aaai_a = null;
                            u_ai_w = null;
                            UCls_b.um_c_89();
                            um_a_9(u_i_N_e);
                            break;
                        case 12:
                            if (u_z_a_e) {
                                u_ai_t[0] = 0;
//#if DEV_S40V2AN6101
                                um_d_103(24, 80 + u_ai_t[0] * 15);
//#else
                                um_d_103(24, 64 + u_ai_t[0] * 15);
//#endif
                            }

                            if (u_z_a_e || u_z_j || u_i_P_e != 0) {
                                u_aoa_d[3].um_b_83(u_graphics_a, 0, 0, 0, 0);
                                int var22 = u_ai_t[0];
                                boolean var23 = false;
                                var3 = 4544093;
                                int var24 = 10791332;
                                int var25 = var22;
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                u_graphics_a.drawRect(8, 53, 112, 54);
                                u_graphics_a.drawRect(9, 54, 110, 52);
                                u_graphics_a.fillRect(10, 55, 110, 6);
//#else
                                u_graphics_a.drawRect(8, 42, 112, 54);
                                u_graphics_a.drawRect(9, 43, 110, 52);
                                u_graphics_a.fillRect(10, 44, 110, 6);
//#endif
                                u_graphics_a.setColor(6293504);
//#if DEV_S40V2AN6101
                                u_graphics_a.drawLine(10, 61, 118, 61);
//#else
                                u_graphics_a.drawLine(10, 50, 118, 50);
//#endif
                                u_graphics_a.setColor(10489864);
//#if DEV_S40V2AN6101
                                u_graphics_a.drawLine(10, 62, 118, 62);
//#else
                                u_graphics_a.drawLine(10, 51, 118, 51);
//#endif
                                u_graphics_a.setColor(14155776);
//#if DEV_S40V2AN6101
                                u_graphics_a.drawLine(10, 63, 118, 63);
//#else
                                u_graphics_a.drawLine(10, 52, 118, 52);
//#endif
                                u_graphics_a.setColor(16252928);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(10, 64, 109, 6);
//#else
                                u_graphics_a.fillRect(10, 53, 109, 6);
//#endif
                                u_graphics_a.setColor(var3);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(10, 70 + (var25 == 0 ? 18 : 0), 109, 18);
//#else
                                u_graphics_a.fillRect(10, 59 + (var25 == 0 ? 18 : 0), 109, 18);
//#endif
                                u_graphics_a.setColor(var24);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(10, 70 + (var25 == 1 ? 18 : 0), 109, 18);
                                u_aoa_c[0].um_b_83(u_graphics_a, 0, 10, 78 + (var25 == 1 ? 18 : 0), 0);
//#else
                                u_graphics_a.fillRect(10, 59 + (var25 == 1 ? 18 : 0), 109, 18);
                                u_aoa_c[0].um_b_83(u_graphics_a, 0, 10, 67 + (var25 == 1 ? 18 : 0), 0);
//#endif
                                u_aoa_b[0].u_i_b = 0;
//#if DEV_S40V2AN6101
                                um_c_94(24, 64, 63, 3);
//#else
                                um_c_94(24, 64, 52, 3);
//#endif
                                u_aoa_b[0].u_i_b = var25 == 0 ? 1 : 0;
//#if DEV_S40V2AN6101
                                um_c_94(39, 64, 78, 3);
//#else
                                um_c_94(39, 64, 67, 3);
//#endif
                                u_aoa_b[0].u_i_b = var25 == 1 ? 1 : 0;
//#if DEV_S40V2AN6101
                                um_c_94(38, 64, 96, 3);
//#else
                                um_c_94(38, 64, 85, 3);
//#endif
                                um_c_95(33, true);
                                um_c_95(10, false);
                            }

                            u_z_a_e = false;
                            u_az_a_e[0] = false;
                            if (um_a_22(0, 2, 3, 9, true)) {
                                u_i_d_e = u_ai_t[0];
                                u_z_u = true;
                                um_b_76(10, 13);
                            }
                            break;
                        case 13:
                            if (u_b_b_e == 0) {
                                if (u_i_d_e != 0 && u_z_n) {
//#if DEV_S40V2AN6101
                                    UCls_b.um_h_112(0);
//#else
                                    UCls_b.um_g_110(0);
//#endif
                                    u_z_n = false;
                                }

//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                if (u_image_c == null) {
                                    try {
                                        UCls_b.um_a_36("/5");
                                        u_image_c = UCls_b.um_a_7(0);
                                        UCls_b.um_b_71();
                                    } catch (Exception var26) {
                                    }
                                }

                                u_graphics_a.drawImage(u_image_c, 0, 0, 0);
                                u_aoa_b[0].um_b_74(1);
                                u_aoa_b[0].um_b_74(0);
                                if ((u_j_f & 511L) <= 255L) {
                                    u_aoa_b[0].um_b_74(1);
//#if DEV_S40V2AN6101
                                    um_c_94(1, 64, 131, 33);
//#else
                                    um_c_94(1, 64, 99, 33);
//#endif
                                }

                                if (u_ab_a_e[6] < 0 || u_ab_a_e[6] < 0) {
                                    u_i_S_e = 4000;
                                    u_b_b_e++;
                                }
                                break;
                            }

                            if (u_i_S_e <= 0) {
                                um_a_9(14);
                                u_image_c = null;
                                if (!u_z_A) {
                                    try {
                                        UCls_b.um_a_36("/5");
                                        u_image_c = UCls_b.um_a_7(1);
                                        UCls_b.um_b_71();
                                    } catch (Exception var27) {
                                    }
                                }
                            }

                            u_i_S_e = 0;
                            break;
                        case 14:
                            if (u_ab_a_e[u_ai_s[u_i_aL]] < 0) {
                                u_i_aL++;
                            } else {
                                int var28 = 1;

                                boolean var29;
                                while (true) {
                                    if (var28 >= 15) {
                                        var29 = false;
                                        break;
                                    }

                                    if (u_ab_a_e[var28] < 0) {
                                        var29 = true;
                                        break;
                                    }

                                    var28++;
                                }

                                if (var29) {
                                    u_i_aL = 0;
                                }
                            }

                            if (u_i_aL == u_ai_s.length) {
                                u_i_aL = 0;
                                u_z_o = !u_z_o;
                            }

                            if (u_z_o) {
                                if (u_ab_a_e[4] < 0) {
                                    u_z_a_e = true;
                                } else if (u_ab_a_e[11] < 0) {
                                    u_i_bd = 16777215;
                                    u_i_be = 16777215;
                                }
                            }

                            if (u_z_f_e) {
                                if (u_i_d_e != 0 && u_z_n) {
//#if DEV_S40V2AN6101
                                    UCls_b.um_h_112(0);
//#else
                                    UCls_b.um_g_110(0);
//#endif
                                    u_z_n = false;
                                }

                                if (u_z_f_e && u_i_M_e == 10) {
                                    um_d_101(0);
                                }

                                u_az_a_e[0] = true;
                                um_l_119();
                            }

                            UCls_a var30 = u_aoa_b[0];
                            int var31 = 0;
                            var30.u_i_b = 0;
                            if (u_z_f_e || u_z_j) {
                                um_a_24(-1, 12, u_ai_Z);
                                boolean var32 = false;
                                um_c_98(false);
//#if DEV_S40V2AN6101
                                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 160 - u_aoa_e[1].um_b_73(0) - 10);
//#else
                                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 128 - u_aoa_e[1].um_b_73(0) - 10);
//#endif
                                um_a_56(true, true);
                                um_m_121();
                                if (u_z_j) {
                                    break;
                                }
                            }

                            if (um_a_22(0, u_ai_n.length, 3, 9, true)) {
                                um_e_105(u_ai_t[0]);
                                u_az_a_e[0] = true;
                            } else {
                                if (u_i_P_e != 0) {
                                    break;
                                }

                                if (u_az_a_e[0] || u_z_a_e) {
                                    um_n_123();

                                    for (int var33 = 0; var33 < u_ai_n.length; var33++) {
                                        var31 = 0;
                                        if (var33 == u_ai_t[0]) {
                                            var34 = 1;
                                        }

                                        if (InGamePromotion.isAvailable() && var33 == 1) {
                                            u_z_r = true;
                                        }

//#if DEV_S40V2AN6101
                                        um_a_46(UCls_b.um_a_6(u_ai_n[var33]), var33 == u_ai_t[0], 15, 31 + var33 * 18, var34);
//#else
                                        um_a_46(UCls_b.um_a_6(u_ai_n[var33]), var33 == u_ai_t[0], 15, 23 + var33 * 14, var34);
//#endif
                                        u_z_r = false;
                                    }
                                }

                                if (InGamePromotion.isAvailable() && u_ai_t[0] == 1) {
                                    u_z_r = true;
                                }

//#if DEV_S40V2AN6101
                                um_a_46(UCls_b.um_a_6(u_ai_n[u_ai_t[0]]), true, 15, 31 + u_ai_t[0] * 18, 1);
//#else
                                um_a_46(UCls_b.um_a_6(u_ai_n[u_ai_t[0]]), true, 15, 23 + u_ai_t[0] * 14, 1);
//#endif
                                u_z_r = false;
                                if (InGamePromotion.isAvailable() && !u_z_A && u_i_K_e % 10 < 5) {
//#if DEV_S40V2AN6101
                                    u_graphics_a.drawImage(u_image_c, u_aoa_e[8].um_a_5(0) + 10, 49, 0);
//#else
                                    u_graphics_a.drawImage(u_image_c, u_aoa_e[7].um_a_5(0) + 10, 41, 0);
//#endif
                                    if ((u_i_K_e + 1) % 10 == 5) {
//#if DEV_S40V2AN6101
                                        u_graphics_a.setClip(u_aoa_e[8].um_a_5(0) + 10, 49, u_image_c.getWidth(), u_image_c.getHeight());
//#else
                                        u_graphics_a.setClip(u_aoa_e[7].um_a_5(0) + 10, 41, u_image_c.getWidth(), u_image_c.getHeight());
//#endif
                                        u_aoa_d[3].um_b_83(u_graphics_a, 0, 0, 0, 0);
//#if DEV_S40V2AN6101
                                        u_graphics_a.setClip(0, 0, 128, 160);
//#else
                                        u_graphics_a.setClip(0, 0, 128, 128);
//#endif
                                    }
                                }

                                u_az_a_e[0] = false;
                                u_z_a_e = false;
                            }
                            break;
                        case 15:
                            int var35 = u_i_Q_e;
                            if (u_z_j || u_z_f_e) {
                                u_ai_t[var35] = 0;
                            }

                            if (u_z_a_e) {
                                u_ai_t[var35] = 0;
                                u_z_a_e = false;
                                um_l_119();
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
                                um_d_103(64, 79 + (u_ai_t[var35] << 4));
//#else
                                um_c_92(0, 128);
                                um_d_103(64, 60 + (u_ai_t[var35] << 4));
//#endif
                                um_a_24(-1, u_i_M_e == 17 ? 3 : 188, u_ai_Z);
                                boolean var36 = false;
                                um_c_98(false);
                                um_a_16(2, 8620939, -1, -1);
                                um_c_95(33, true);
                                um_c_95(35, false);
                                um_m_121();
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                um_n_123();
                                u_i_P_e = 1;
                            }

                            if (u_i_P_e != 0) {
                                um_n_123();
                                u_graphics_a.setColor(10791332);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(5, 70 + u_ai_t[var35] % 2 * 18, 119, 17);
//#else
                                u_graphics_a.fillRect(5, 52 + u_ai_t[var35] % 2 * 18, 119, 17);
//#endif
                                u_aoa_f[0].um_b_74(1);
//#if DEV_S40V2AN6101
                                um_c_94(140, 64, 62, 3);
//#else
                                um_c_94(140, 64, 44, 3);
//#endif
                                u_aoa_f[0].um_b_74(0);
                                if (u_ai_t[var35] % 2 == 0) {
                                    u_aoa_f[0].um_b_74(1);
                                }

//#if DEV_S40V2AN6101
                                um_c_94(39, 64, 79, 3);
//#else
                                um_c_94(39, 64, 60, 3);
//#endif
                                u_aoa_f[0].um_b_74(0);
                                if (u_ai_t[var35] % 2 == 1) {
                                    u_aoa_f[0].um_b_74(1);
                                }

//#if DEV_S40V2AN6101
                                um_c_94(38, 64, 95, 3);
                                um_e_106(59 - (UCls_a.u_i_c >> 1), 79 + (u_ai_t[var35] % 2 << 4));
//#else
                                um_c_94(38, 64, 76, 3);
                                um_e_106(59 - (UCls_a.u_i_c >> 1), 60 + u_ai_t[var35] % 2 * 17);
//#endif
                                int var37 = u_i_X_e - 39;
                                int var38 = u_i_Y_e - 1;
                                int var39 = var37;
                                u_aoa_c[0].um_a_49(u_graphics_a, 1, 0, var39, var38);
                            }

                            boolean var40;
                            if (u_ab_a_e[14] < 0) {
                                u_ai_t[var35] = 0;
                                var40 = true;
                            } else {
                                var40 = um_a_22(var35, 2, 3, 9, true);
                            }

                            if (var40) {
                                if (u_i_M_e == 17 && u_ai_t[u_i_Q_e] == 1) {
                                    u_ai_t[u_i_Q_e] = 2;
                                }

                                um_e_105(u_ai_t[u_i_Q_e]);
                            }
                            break;
                        case 17:
                            if (u_z_a_e || u_az_a_e[u_i_Q_e]) {
                                u_b_c_e = (byte)u_ai_o.length;
                                boolean var41 = false;
                                if (u_z_f_e) {
                                    if (u_i_M_e == 14) {
                                        u_ai_t[u_i_Q_e] = 0;
                                    }

                                    um_l_119();
//#if DEV_S40V2AN6101
                                    um_c_92(0, 160);
//#else
                                    um_c_92(0, 128);
//#endif
                                    um_a_24(-1, 3, u_ai_Z);
                                    boolean var42 = false;
                                    um_c_98(false);
                                    u_graphics_a.setColor(4544093);
//#if DEV_S40V2AN6101
                                    um_b_78(14, 60, 100, 30);
//#else
                                    um_b_78(14, 52, 100, 30);
//#endif
                                    u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                    u_graphics_a.drawRect(13, 59, 101, 31);
//#else
                                    u_graphics_a.drawRect(13, 51, 101, 31);
//#endif
                                    um_a_56(true, true);
                                    um_m_121();
                                }

                                um_n_123();

                                for (int var43 = 0; var43 < u_b_c_e; var43++) {
                                    u_aoa_b[0].u_i_b = 0;
                                    if (var43 == u_ai_t[u_i_Q_e]) {
                                        u_graphics_a.setColor(10791332);
//#if DEV_S40V2AN6101
                                        um_b_78(14, 60 + var43 * 45 / 3, 100, 15);
//#else
                                        um_b_78(14, 52 + var43 * 45 / 3, 100, 15);
//#endif
                                        u_aoa_b[0].u_i_b = 1;
                                    }

//#if DEV_S40V2AN6101
                                    um_c_94(u_ai_o[var43], 32, 60 + var43 * 14 + 8, 6);
//#else
                                    um_c_94(u_ai_o[var43], 32, 52 + var43 * 14 + 8, 6);
//#endif
                                    byte var44 = -1;
                                    if (var43 == 0) {
                                        var44 = (byte)(u_i_d_e == 0 ? 25 : 26);
                                    }

                                    if (var44 != -1) {
                                        if (var43 == u_ai_t[u_i_Q_e]) {
//#if DEV_S40V2AN6101
                                            um_a_42(" \\3<\\3" + UCls_b.um_a_6(var44) + "\\3>\\0", 24 + UCls_a.u_i_c + 8, 60 + var43 * 14 + 8, 6);
//#else
                                            um_a_42(" \\3<\\3" + UCls_b.um_a_6(var44) + "\\3>\\0", 24 + UCls_a.u_i_c + 8, 52 + var43 * 14 + 8, 6);
//#endif
                                        } else {
//#if DEV_S40V2AN6101
                                            um_a_42(" \\0<\\0" + UCls_b.um_a_6(var44) + "\\0>\\0", 24 + UCls_a.u_i_c + 8, 60 + var43 * 14 + 8, 6);
//#else
                                            um_a_42(" \\0<\\0" + UCls_b.um_a_6(var44) + "\\0>\\0", 24 + UCls_a.u_i_c + 8, 52 + var43 * 14 + 8, 6);
//#endif
                                        }
                                    }
                                }

                                u_z_a_e = false;
                                u_az_a_e[u_i_Q_e] = false;
                            }

                            if (u_i_P_e != 0) {
//#if DEV_S40V2AN6101
                                um_e_106(19, 60 + u_ai_t[u_i_Q_e] * 14);
//#else
                                um_e_106(19, 52 + u_ai_t[u_i_Q_e] * 14);
//#endif
                            }

                            if (um_a_22(u_i_Q_e, u_b_c_e, 3, 9, true)) {
                                if (u_ai_t[u_i_Q_e] == 1) {
                                    um_e_105(2);
                                }

                                u_i_P_e = 1;
                            }

                            if (u_i_Q_e == 1) {
                                u_az_a_e[u_i_Q_e] = u_az_a_e[u_i_Q_e] || um_c_91(u_ai_t[u_i_Q_e]);
                            }

                            if (u_ab_a_e[14] < 0) {
                                um_k_117();
                            }
                            break;
                        case 18:
                            if (u_z_a_e) {
                                if (u_z_f_e) {
                                    u_aoa_b[0].u_as_d[1] = (short)(u_aoa_b[0].u_as_d[1] + 10);
                                    u_ai_t[u_i_Q_e] = 0;
                                    UCls_b.um_a_36("/8");
                                    um_b_74(9);
                                    UCls_b.um_b_71();
                                    um_a_24(-1, 4, u_ai_Z);
                                    um_l_119();
//#if DEV_S40V2AN6101
                                    um_c_92(0, 160);
//#else
                                    um_c_92(0, 128);
//#endif
                                    boolean var45 = false;
                                    um_c_98(false);
                                    um_a_56(true, true);
                                    um_m_121();
                                }

                                u_az_a_e[u_i_Q_e] = true;
                                u_z_a_e = false;
                                u_i_aW = 0;
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                u_graphics_a.drawImage(u_image_a_e, 0, 0, 0);
                            }

//#if DEV_S40V2AN6101
                            int var46 = 130 - 3 * (u_aoa_b[0].u_as_d[1] + u_aoa_b[0].u_as_d[2]) - 10;
//#else
                            int var46 = 98 - 3 * (u_aoa_b[0].u_as_d[1] + u_aoa_b[0].u_as_d[2]) - 10;
//#endif
                            if (u_az_a_e[u_i_Q_e]) {
                                boolean var47 = false;
                                u_graphics_a.setClip(0, 20, 128, 20);
                                u_graphics_a.setColor(0);
                                u_graphics_a.fillRect(0, 20, 128, 20);
                                um_a_42(UCls_b.um_a_6(u_ai_r[u_ai_t[u_i_Q_e]]), 64, 27, 17);
//#if DEV_S40V2AN6101
                                u_graphics_a.setClip(0, 0, 128, 160);
//#else
                                u_graphics_a.setClip(0, 0, 128, 128);
//#endif
                                u_i_aW = 0;
//#if DEV_S40V2AN6101
                                u_graphics_a.setClip(0, 149 - var46, 128, var46);
//#else
                                u_graphics_a.setClip(0, 117 - var46 - 7, 128, var46 + 7);
//#endif
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                u_graphics_a.fillRect(0, 149 - var46, 128, var46);
//#else
                                u_graphics_a.fillRect(0, 117 - var46 - 7, 128, var46 + 7);
//#endif
                                boolean var48 = false;
//#if DEV_S40V2AN6101
                                um_a_42("\\0" + (u_ai_t[u_i_Q_e] + 1) + "/" + u_ai_q.length + "\\1", 64, 138, 1);
//#else
                                um_a_42("\\0" + (u_ai_t[u_i_Q_e] + 1) + "/" + u_ai_q.length + "\\1", 64, 106, 1);
//#endif
                                int[] var49 = new int[]{4, 4, 5, 0, 6, 1, 7, 2, 8, 5, 9, 3};

                                for (int var50 = 0; var50 < var49.length >> 1; var50++) {
                                    if (u_ai_t[u_i_Q_e] == var49[var50 << 1]) {
                                        var3 = var49[(var50 << 1) + 1];
//#if DEV_S40V2AN6101
                                        u_aoa_a[9].um_b_83(u_graphics_a, var3, 21, 131, 0);
//#else
                                        u_aoa_a[9].um_b_83(u_graphics_a, var3, 21, 99, 0);
//#endif
                                    }
                                }

                                if (u_ai_t[u_i_Q_e] != 0) {
//#if DEV_S40V2AN6101
                                    u_aoa_e[0].um_a_48(u_graphics_b, 1, 2, 136);
//#else
                                    u_aoa_e[0].um_a_48(u_graphics_b, 1, 2, 104);
//#endif
                                }

                                if (u_ai_t[u_i_Q_e] != u_ai_q.length - 1) {
//#if DEV_S40V2AN6101
                                    u_aoa_e[0].um_a_48(u_graphics_b, 0, 110, 136);
//#else
                                    u_aoa_e[0].um_a_48(u_graphics_b, 0, 110, 104);
//#endif
                                }

                                u_az_a_e[u_i_Q_e] = false;
                            }

                            u_aoa_b[0].um_a_41(UCls_b.um_a_6(u_ai_q[u_ai_t[u_i_Q_e]]), -1, -1, 84);
                            int var51 = UCls_a.u_i_d;
//#if DEV_S40V2AN6101
                            u_graphics_a.setClip(0, 40, 128, 84);
//#else
                            u_graphics_a.setClip(0, 40, 128, 52);
//#endif
                            u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                            u_graphics_a.fillRect(0, 40, 128, 84);
                            if (var51 > 132 - var46 - 20) {
                                um_a_39(u_aoa_b[0].um_a_41(UCls_b.um_a_6(u_ai_q[u_ai_t[u_i_Q_e]]), -1, -1, 84), 79 - u_i_aW + var46 - 10, 17);
                                if ((u_i_aW += 4) > (var51 << 2) / 3) {
//#else
                            u_graphics_a.fillRect(0, 40, 128, 52);
                            if (var51 > 100 - var46 - 20) {
                                um_a_39(u_aoa_b[0].um_a_41(UCls_b.um_a_6(u_ai_q[u_ai_t[u_i_Q_e]]), -1, -1, 84), 63 - u_i_aW + var46 - 10, 17);
                                if ((u_i_aW += 4) > var51 * 5 / 3) {
//#endif
                                    u_i_aW = 0;
                                }
                            } else {
//#if DEV_S40V2AN6101
                                um_a_39(u_aoa_b[0].um_a_41(UCls_b.um_a_6(u_ai_q[u_ai_t[u_i_Q_e]]), -1, -1, 84), 79, 3);
//#else
                                um_a_39(u_aoa_b[0].um_a_41(UCls_b.um_a_6(u_ai_q[u_ai_t[u_i_Q_e]]), -1, -1, 84), 63, 3);
//#endif
                                u_i_aW = 0;
                            }

                            um_a_22(u_i_Q_e, u_ai_q.length, 5, 7, false);
                            if (u_i_P_e != 0) {
                                u_az_a_e[u_i_Q_e] = true;
                            }

                            if (u_ab_a_e[14] < 0) {
                                um_k_117();
                                u_aoa_b[0].u_as_d[1] = (short)(u_aoa_b[0].u_as_d[1] - 10);
                            }
                            break;
                        case 19:
                            if (u_z_a_e) {
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                um_b_78(0, 0, 128, 160);
//#else
                                um_b_78(0, 0, 128, 128);
//#endif
                                if (u_z_f_e) {
                                    um_a_24(-1, 5, u_ai_Z);
                                    u_i_aM = -1;
                                    u_i_V_e = 89;
                                    u_i_U_e = 0;
                                    u_str_b_e = (u_str_b_e = UCls_b.um_a_6(u_i_V_e)).replace('^', '\n');
                                    u_i_W_e = -1;
                                    um_l_119();
//#if DEV_S40V2AN6101
                                    um_c_92(0, 160);
//#else
                                    um_c_92(0, 128);
//#endif
                                    u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                    um_b_78(0, 0, 128, 160);
//#else
                                    um_b_78(0, 0, 128, 128);
//#endif
                                    um_m_121();
                                }

                                u_z_a_e = false;
                                um_c_98(false);
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                um_b_78(0, 80, 128, 80);
//#else
                                um_b_78(0, 64, 128, 64);
//#endif
                                um_a_56(true, true);
                            }

//#if DEV_S40V2AN6101
                            var4 = (var3 = (u_i_W_e + 1) % 160) / 16;
//#else
                            var4 = (var3 = (u_i_W_e + 1) % 128) / 16;
//#endif
                            if (u_i_W_e / 16 != var4) {
                                if (u_i_U_e >= u_str_b_e.length() && u_i_aM <= 0) {
                                    if (++u_i_V_e == 137) {
                                        u_i_aM = var4;
                                    }

                                    if (u_i_V_e <= 138) {
                                        u_str_b_e = null;
                                        String var52 = UCls_b.um_a_6(u_i_V_e);
                                        if (u_i_V_e == 90) {
                                            String var53;
                                            if ((var53 = GloftSORA.u_gloftSORA_a.getAppProperty("MIDlet-Version")) == null || var53.length() == 0) {
                                                var53 = "0.0.0";
                                            }

                                            var52 = var52 + var53;
                                        }

                                        u_str_b_e = var52;
                                        u_str_b_e = var52.replace('^', '\n');
                                        u_i_U_e = 0;
                                    }
                                }

                                um_l_119();
                                int var54 = var4;
                                var4 <<= 4;
                                um_b_78(0, var4, 128, 16);
                                if (u_i_V_e <= 138) {
                                    if (u_i_aM >= 0) {
                                        if (var54 - u_i_aM < 2) {
                                            um_c_92(var4, 16);
                                            um_a_9(19);
//#if DEV_S40V2AN6101
                                            um_c_92(0, 160);
//#else
                                            um_c_92(0, 128);
//#endif
                                        }

                                        if (var54 - u_i_aM >= 1) {
                                            u_i_aM = -1;
                                        }
                                    } else {
                                        int var55 = u_i_U_e;

                                        while (var55 < u_str_b_e.length() && u_str_b_e.charAt(var55) == ' ') {
                                            var55++;
                                        }

                                        u_i_U_e = um_a_40(u_str_b_e, 0, var55, 108);
                                        um_a_42(u_str_b_e.substring(var55, u_i_U_e), 64, var4 + 2, 17);
                                    }
                                }

                                um_m_121();
                            }

                            if (u_i_aa_e == -1) {
                                if ((u_i_Z_e = u_i_Z_e - u_i_b_e) <= 0) {
                                    u_i_aa_e = 0;
                                }
                            } else {
                                u_i_Z_e = 16000;
                                u_i_aa_e++;
                            }

                            u_i_W_e = var3;
//#if DEV_S40V2AN6101
                            if (var3 < 112) {
                                um_c_92(20, 112 - var3 + 40 - 21);
//#else
                            if (var3 < 80) {
                                um_c_92(20, 80 - var3 + 32 - 21);
//#endif
                                u_graphics_a.drawImage(u_image_a_e, 0, 20 - var3 - 48, 0);
                            }

//#if DEV_S40V2AN6101
                            var4 = Math.min(var3, 112);
                            um_c_92(132 - var4, var4);
                            u_graphics_a.drawImage(u_image_a_e, 0, 132 - var3, 0);
                            um_c_92(0, 160);
                            if (u_i_V_e <= 147 && u_ab_a_e[14] >= 0) {
//#else
                            var4 = Math.min(var3, 80);
                            um_c_92(100 - var4, var4);
                            u_graphics_a.drawImage(u_image_a_e, 0, 100 - var3, 0);
                            um_c_92(0, 128);
                            if (u_i_V_e <= 145 && u_ab_a_e[14] >= 0) {
//#endif
                                break;
                            }

                            um_k_117();
                            if (u_ab_a_e[14] >= 0) {
                                u_i_Q_e++;
                                u_i_R_e = 10;
                                um_a_9(19);
                            }
                            break;
                        case 21:
                            u_i_bd = 0;
                            u_i_be = 0;
                            u_az_b_e[2] = false;
                            u_aab_b_e[0][0] = 1;
                            u_aab_b_e[0][1] = 0;
                            u_aab_b_e[0][2] = 0;
                            u_aab_b_e[1][0] = 0;
                            u_aab_b_e[1][1] = 0;
                            u_aab_b_e[1][2] = 0;
                            u_aab_b_e[2][0] = 0;
                            u_aab_b_e[2][1] = 0;
                            u_aab_b_e[2][2] = 0;
                            u_ai_Q[0] = 0;
                            u_ai_Q[1] = 0;
                            u_ai_Q[2] = 0;
                            u_ai_R[0] = 0;
                            u_ai_R[1] = 0;
                            u_ai_R[2] = 0;
                            um_q_127();
                            um_b_85(false);
                            u_i_bh = 0;
                            u_i_G_e = 0;
                            um_k_117();
                            um_k_117();
                            break;
                        case 26:
                            if (u_z_a_e && u_i_T_e != 10) {
                                int var56 = 35;
                                um_a_24(-1, 14, u_ai_Z);
                                um_c_98(false);
                                um_a_56(false, false);
                                if (u_i_T_e == 0 && (u_i_aP & 240) == 0 && (u_i_aP & 1048576) == 0) {
                                    if ((u_i_aP & 15) != 0) {
                                        u_i_T_e = 1;
                                    } else if ((u_i_aP & 3840) != 0) {
                                        u_i_T_e = 2;
                                    } else {
                                        u_i_T_e = 10;
                                    }
                                }

                                if (u_i_T_e < 3) {
                                    UCls_a var57 = u_aoa_b[0];
                                    Graphics var58 = u_graphics_a;
                                    StringBuffer var59 = new StringBuffer().append("\\1");
                                    int var60 = 0;
                                    var57.um_b_84(var58, var59.append(UCls_b.um_a_6(83)).append("\\0").toString(), 64, 35, 3);
                                    if (u_i_T_e == 0 && (u_i_aP & 1048576) != 0) {
                                        this.u_str_d_e = um_a_38("\\0" + UCls_b.um_a_6(161) + "\\0", 0, 118);
                                        um_a_39(this.u_str_d_e, 53, 3);
                                        var56 += 27;
                                    }

                                    if (u_i_T_e == 0 && (u_i_aP & 240) != 0 || u_i_T_e > 0) {
                                        this.u_str_d_e = um_a_38("\\0" + UCls_b.um_a_6(44) + "\\0", 0, 128);
                                        um_a_39(this.u_str_d_e, var56 + 18, 3);
                                        var60 = u_i_T_e == 0
                                            ? 28 + (u_i_aP >> 4 & 15)
                                            : (u_i_T_e == 1 ? u_ai_aa[9 * (u_i_aP & 15) + 4] : (u_i_T_e == 2 ? u_ai_ab[(u_i_aP >> 8 & 15) * 5] : 0));
                                        u_aoa_b[0].um_b_84(u_graphics_a, "\\1" + UCls_b.um_a_6(var60) + "\\0", 64, var56 + 40, 3);
                                    }
                                } else {
                                    UCls_a var61 = u_aoa_b[0];
                                    Graphics var62 = u_graphics_a;
                                    UCls_a var63 = u_aoa_b[0];
                                    StringBuffer var64 = new StringBuffer().append("\\1");
                                    boolean var65 = false;
                                    var61.um_c_97(
                                        var62, var63.um_a_41(var64.append(UCls_b.um_a_6(201)).append("\\0").toString(), -1, -1, 108), 64, 60, 3
                                    );
                                }

                                u_z_a_e = false;
                            }

                            if (u_i_K_e / 10 % 2 == 0) {
                                UCls_a var66 = u_aoa_b[0];
                                Graphics var67 = u_graphics_a;
                                StringBuffer var68 = new StringBuffer().append("\\0");
                                boolean var69 = false;
//#if DEV_S40V2AN6101
                                var66.um_b_84(var67, var68.append(UCls_b.um_a_6(142)).append("\\0").toString(), 64, 150, 3);
//#else
                                var66.um_b_84(var67, var68.append(UCls_b.um_a_6(142)).append("\\0").toString(), 64, 118, 3);
//#endif
                            }

                            if (u_ab_a_e[6] < 0 || u_ab_a_e[6] < 0) {
                                if (u_i_T_e == 0) {
                                    if (((u_i_aP &= 65295) & 15) != 0) {
                                        u_i_T_e = 1;
                                    } else if ((u_i_aP & 3840) != 0) {
                                        u_i_T_e = 2;
                                    } else {
                                        u_i_T_e = 10;
                                    }
                                } else if (u_i_T_e == 1) {
                                    if (((u_i_aP &= 65520) & 3840) != 0) {
                                        u_i_T_e = 2;
                                    } else {
                                        u_i_T_e = 10;
                                    }
                                } else if (u_i_T_e != 2) {
                                    if (u_i_T_e == 3) {
                                        um_a_9(4);
                                        u_z_A = true;
                                        um_q_127();
                                    }
                                } else {
                                    u_i_aP &= 61695;
                                    boolean var70 = true;

                                    for (int var71 = 0; var71 < 3; var71++) {
                                        for (int var72 = 0; var72 < 3; var72++) {
                                            if (u_aab_b_e[var71][var72] < 2) {
                                                var70 = false;
                                                break;
                                            }
                                        }
                                    }

                                    if (var70) {
                                        u_i_T_e = 3;
                                    } else {
                                        u_i_T_e = 10;
                                    }
                                }

                                u_z_a_e = true;
                            }

                            if (u_i_T_e == 10) {
                                um_q_127();
                                um_a_9(14);
                                u_ai_t[0] = 0;
                            }
                            break;
                        case 28:
                            um_c_95(10, true);
                            um_c_95(10, false);
                            if (u_i_d_e != 0) {
//#if DEV_S40V2AN6101
                                UCls_b.um_d_100();
//#else
                                UCls_b.um_e_104();
//#endif
                            }

                            if (u_z_s) {
                                um_a_9(29);
                                u_z_s = false;
                            } else {
                                um_b_76(11, 29);
                            }
                            break;
                        case 29:
                            if (u_z_a_e) {
                                if (u_z_f_e) {
                                    u_b_b_e = 0;
                                }

//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                um_b_78(0, 0, 128, 160);
//#else
                                um_b_78(0, 0, 128, 128);
//#endif
                            }

                            if (u_b_b_e == 0) {
                                um_e_104();
                            }

                            um_f_108(u_b_b_e);
                            u_z_a_e = false;
                            if (um_b_75(u_b_b_e++)) {
                                break;
                            }

                            um_a_9(50);

                            for (int var73 = 0; var73 < u_ai_a_e.length; var73++) {
                                u_ai_a_e[var73] = 0;
                            }
                            break;
                        case 30:
                            um_e_104();
                            if (u_z_l && u_i_aP != 0) {
                                um_b_76(10, 26);
                                u_i_T_e = 0;
                            } else if (u_z_b_e && !u_z_m) {
                                um_b_76(10, 36);
                            } else {
                                um_b_76(10, 14);
                            }

                            u_z_n = true;
                            u_z_a_e = true;
                            break;
                        case 31:
                            if (u_z_j) {
                                UCls_b.um_f_107();
                                um_a_9(32);
                                um_d_100();
                            } else {
                                u_j_b = u_j_b + (System.currentTimeMillis() - u_j_i);
                                u_j_i = 0L;
                                um_a_9(u_i_O_e);
                                um_d_100();
                                if (u_i_a_e == 50) {
                                    UCls_b.um_f_107();
                                    if (u_b_b_e < 6) {
//#if DEV_S40V2AN6101
                                        UCls_b.um_h_112(8);
//#else
                                        UCls_b.um_g_110(8);
//#endif
                                    } else {
//#if DEV_S40V2AN6101
                                        UCls_b.um_h_112(9);
//#else
                                        UCls_b.um_g_110(9);
//#endif
                                    }
                                }
                            }
                            break;
                        case 32:
                            if (u_z_a_e) {
                                um_h_111();
                                um_g_109();
                                if (u_z_g_e || u_z_f_e) {
                                    u_ai_t[0] = 0;
                                }

                                u_az_a_e[0] = true;
                                u_z_a_e = false;
                                UCls_b.um_f_107();
                            }

                            if (u_az_a_e[0]) {
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                int var74 = um_a_16(6, 8620939, 15, 17);
                                um_c_94(3, 64, var74 + 9, 3);

                                for (int var75 = 0; var75 < 6; var75++) {
                                    u_aoa_b[0].um_b_74(0);
                                    if (var75 == u_ai_t[0]) {
                                        u_graphics_a.setColor(10791332);
//#if DEV_S40V2AN6101
                                        u_graphics_a.fillRect(5, 27 + var75 * 15 + 16 + 2 + 1, 119, 8);
//#else
                                        u_graphics_a.fillRect(5, 29 + var75 * 10 + 12 + 2, 119, 6);
//#endif
                                        u_aoa_b[0].um_b_74(1);
                                    }

                                    byte var76 = -1;
                                    boolean var77 = false;
                                    if (var75 == 2) {
                                        var76 = (byte)(u_i_d_e == 0 ? 10 : 11);
                                    }

                                    if (var76 == -1) {
//#if DEV_S40V2AN6101
                                        um_c_94(u_ai_p[var75], 64, 27 + var75 * 15 + 7 + 16, 3);
//#else
                                        um_c_94(u_ai_p[var75], 64, 29 + var75 * 10 + 5 + 12, 3);
//#endif
                                    } else if (var75 == u_ai_t[0]) {
//#if DEV_S40V2AN6101
                                        um_a_42(UCls_b.um_a_6(u_ai_p[var75]) + " \\3<\\3" + UCls_b.um_a_6(var76) + "\\3>\\0", 64, 27 + var75 * 15 + 7 + 16, 3);
//#else
                                        um_a_42(UCls_b.um_a_6(u_ai_p[var75]) + " \\3<\\3" + UCls_b.um_a_6(var76) + "\\3>\\0", 64, 29 + var75 * 10 + 5 + 12, 3);
//#endif
                                    } else {
//#if DEV_S40V2AN6101
                                        um_a_42(UCls_b.um_a_6(u_ai_p[var75]) + " \\0<\\0" + UCls_b.um_a_6(var76) + "\\0>\\0", 64, 27 + var75 * 15 + 7 + 16, 3);
//#else
                                        um_a_42(UCls_b.um_a_6(u_ai_p[var75]) + " \\0<\\0" + UCls_b.um_a_6(var76) + "\\0>\\0", 64, 29 + var75 * 10 + 5 + 12, 3);
//#endif
                                    }
                                }

                                u_az_a_e[0] = false;
                            }

                            if (u_ai_t[0] == 2) {
                                u_az_a_e[0] = um_c_91(0);
                            }

                            if (um_a_22(0, u_ai_p.length, 3, 9, true)) {
                                if (u_ai_t[0] != 0 && u_ai_t[0] != 2) {
                                    UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                    UCls_b.um_h_112(4);
//#else
                                    UCls_b.um_g_110(4);
//#endif
                                }

                                switch (u_ai_t[0]) {
                                    case 0:
                                        um_a_9(31);
                                        break;
                                    case 1:
                                        um_a_9(33);
                                    case 2:
                                    default:
                                        break;
                                    case 3:
                                        um_a_9(35);
                                        break;
                                    case 4:
                                        um_a_9(33);
                                        break;
                                    case 5:
                                        um_a_9(33);
                                }
                            }

                            if (u_ab_a_e[14] < 0) {
                                um_a_9(31);
                            }
                            break;
                        case 33:
                            if (u_z_a_e) {
                                um_h_111();
                                um_g_109();
                                u_ai_t[1] = 0;
                                u_az_a_e[1] = true;
                                u_z_a_e = false;
                            }

                            if (u_az_a_e[1]) {
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                var3 = um_a_16(2, 8620939, 15, 17);
                                var3 += 9;
                                um_c_94(12, 64, var3 + 1, 3);
                                var3 += 19;

                                for (int var78 = 0; var78 < 2; var78++) {
                                    u_aoa_b[0].um_b_74(0);
                                    if (var78 == u_ai_t[1]) {
                                        u_aoa_b[0].um_b_74(1);
                                        um_b_77(var3 - 9, var78, 10791332);
                                    }

                                    um_c_94(var78 == 0 ? 13 : 14, 64, var3 + 19 * var78 - 2, 3);
                                }

                                u_az_a_e[1] = false;
                            }

                            if (u_ab_a_e[14] < 0) {
                                um_a_9(32);
                            } else if (um_a_22(1, 2, 3, 9, true)) {
                                if (u_ai_t[1] == 0) {
                                    um_a_9(32);
                                } else {
                                    u_z_l = false;
                                    u_z_b_e = false;
                                    if (u_ai_t[0] == 4) {
                                        um_d_101(0);
                                        um_a_9(30);
                                    } else if (u_ai_t[0] == 5) {
                                        um_a_9(0);
                                    } else if (u_ai_t[0] == 1) {
                                        um_i_113();
                                        u_oc_a.u_b_b = 0;
                                        um_a_9(50);
                                    }
                                }
                            }
                            break;
                        case 34:
                            if (u_z_a_e) {
//#if DEV_S40V2AN6101
                                UCls_b.um_f_107();
                                UCls_b.um_d_100();
//#else
                                UCls_b.um_e_104();
//#endif
                                um_h_111();
                                um_g_109();
                                u_ai_t[1] = 1;
                                u_az_a_e[1] = true;
                                u_z_a_e = false;
                            }

                            if (u_az_a_e[1]) {
                                um_d_100();
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                var3 = um_a_16(2, 8620939, -1, 17);
                                var3 += 9;
                                um_c_94(32, 64, var3, 3);
                                var3 += 19;

                                for (int var79 = 0; var79 < 2; var79++) {
                                    if (var79 == u_ai_t[1]) {
                                        um_b_77(var3 - 9, var79, 10791332);
                                    }

                                    um_c_94(var79 == 0 ? 13 : 14, 64, var3 + 19 * var79, 3);
                                }

                                u_az_a_e[1] = false;
                            }

                            if (um_a_22(1, 2, 3, 9, true)) {
                                if (u_ai_t[1] == 0) {
                                    um_a_9(30);
                                } else {
                                    um_i_113();
                                    um_a_9(50);
                                }
                            }
                            break;
                        case 35:
                            if (u_z_a_e) {
                                if (u_z_f_e) {
                                    u_ai_t[1] = 0;
                                }

                                u_az_a_e[1] = true;
                                u_z_a_e = false;
                            }

                            if (u_az_a_e[1]) {
                                String var80;
                                if (u_ai_t[1] == 0) {
                                    var80 = um_a_38(UCls_b.um_a_6(26), 0, 117);
                                } else {
                                    var80 = "";
                                }

                                int var81 = 1;

                                for (int var82 = 0; var82 < var80.length(); var82++) {
                                    if (var80.charAt(var82) == '\n') {
                                        var81++;
                                    }
                                }

                                um_h_111();
                                u_z_a_e = true;
                                um_g_109();
                                u_z_a_e = false;
                                int var83 = 9;

                                for (int var84 = 0; var83 > 0; var84++) {
                                    u_graphics_a.setColor(u_i_ax);
//#if DEV_S40V2AN6101
                                    u_graphics_a.drawLine(var84 + 2, var84 + 153, var84 + 2 + var83, var84 + 153);
//#else
                                    u_graphics_a.drawLine(var84 + 2, var84 + 121, var84 + 2 + var83, var84 + 121);
//#endif
                                    var83 -= 2;
                                }

//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                var3 = um_a_16(var81, 8620939, 15, -1) + var81 * 19 / 2;
//#if DEV_S40V2AN6101
                                um_a_39(var80, var3, 3);
//#else
                                um_a_39(var80, var3 - 10, 3);
//#endif
                                u_az_a_e[1] = false;
                            }

                            if (u_ab_a_e[14] < 0) {
                                um_a_9(u_i_M_e);
                            }
                            break;
                        case 47:
//#if DEV_S40V2AN6101
                            if (!u_z_b_e && !UCls_b.um_a_10(5 + u_i_F_e)) {
                                UCls_b.um_h_112(5 + u_i_F_e);
                            }

                            u_graphics_a.setClip(0, 20, 128, 112);
//#else
                            u_graphics_a.setClip(0, 20, 128, 80);
//#endif
                            if (u_z_o) {
                                if (u_ab_a_e[10] < 0) {
                                    u_oc_a.u_i_p = u_i_u_e + 1;
                                    if (u_i_c_e == 0 || u_i_c_e == 1) {
                                        u_i_t_e = (byte)UCls_b.um_a_12(0, 3);
                                    }
                                }

                                if (u_ab_a_e[8] < 0) {
                                    u_z_e_e = !u_z_e_e;
                                }
                            }

                            if (!u_z_b_e && (u_z_b_e = u_oc_a.u_i_p > u_i_u_e)) {
//#if DEV_S40V2AN6101
                                if (!UCls_b.um_a_10(5 + u_i_F_e)) {
                                    UCls_b.um_h_112(5 + u_i_F_e);
                                }

//#else
                                UCls_b.um_f_107();
                                UCls_b.um_g_110(5 + u_i_F_e);
//#endif
                                u_i_T_e = 0;
                                u_j_a_e = um_a_1() - u_j_a_e;
                                UCls_b.um_a_36("/11");
//#if DEV_S40V2AN6101
                                um_a_29(6, true);
//#else
                                um_a_29(5, true);
//#endif
                                UCls_b.um_b_71();
                                if (u_i_c_e == 7) {
                                    if (u_ai_R[u_i_F_e] == 0) {
                                        u_ai_R[u_i_F_e] = u_ai_a_e[20] + u_i_B_e;
                                    }

                                    if (u_z_l = u_ai_a_e[20] + u_i_B_e <= u_ai_R[u_i_F_e]) {
                                        u_ai_R[u_i_F_e] = Math.min(u_ai_a_e[20] + u_i_B_e, u_ai_R[u_i_F_e]);
                                    }
                                }
                            }

                            if (u_i_ae_e >= 0) {
                                switch (u_i_ae_e) {
                                    case 0:
                                        u_i_ad_e = 16000;
                                        u_str_c_e = null;
                                        break;
                                    case 1:
                                        u_aoa_b[0].um_b_74(0);
                                        u_aoa_b[0].um_b_84(u_graphics_e, u_str_c_e, 50, 9, 3);
                                        break;
                                    case 2:
                                        u_graphics_e.setColor(2263091);
                                        u_graphics_e.fillRect(0, 0, 100, 18);
                                        u_graphics_e.setColor(16777215);
                                        u_graphics_e.drawRect(1, 1, 97, 15);
                                }

                                u_i_ae_e--;
                            }

                            if (u_i_ah_e > 0 && (u_i_ah_e = u_i_ah_e - (200 * u_i_b_e >> 12)) < 0) {
                                u_i_ah_e = 0;
                            }

                            um_c_90(u_i_b_e);
                            if (u_z_p) {
                                um_j_115();
                            }

                            um_h_111();
                            if (u_i_l_e > 0) {
                                if ((u_i_l_e = u_i_l_e - u_i_b_e) < 0) {
                                    u_i_l_e = 0;
                                }

                                int var85;
                                u_i_ag_e = (var85 = u_ai_J[u_oc_a.u_i_f_c]) + (u_i_ag_e - var85) * u_i_l_e / 6000;
                                int var86;
                                u_i_h_e = (var86 = u_ai_K[u_oc_a.u_i_f_c]) + (u_i_h_e - var86) * u_i_l_e / 6000;
                                int var87;
                                u_i_aq = (var87 = u_ai_L[u_oc_a.u_i_f_c]) + (u_i_aq - var87) * u_i_l_e / 6000;
                            }

                            if (u_z_b_e) {
                                if (!u_z_q && u_i_c_e != 2 && u_i_c_e != 1) {
                                    u_ai_a_e[2] = u_i_v_e + u_ai_a_e[2];
                                }

                                if (u_i_c_e == 0) {
                                    u_z_l = u_i_t_e <= 2;
                                } else if (u_i_c_e == 1) {
                                    if (u_ai_Q[u_i_F_e] == 0) {
                                        u_ai_Q[u_i_F_e] = u_ai_a_e[20];
                                    }

                                    if (u_z_l = u_ai_a_e[20] <= u_ai_Q[u_i_F_e]) {
                                        u_ai_Q[u_i_F_e] = u_ai_a_e[20];
                                    }
                                } else if (u_i_c_e == 2) {
                                    u_z_l = u_i_E_e / 3 >= u_ai_O[2];
                                } else if (u_i_c_e == 5) {
                                    u_z_l = u_i_t_e <= 1;
                                } else if (u_i_c_e == 6) {
                                    u_z_l = u_oc_a.u_i_z >= u_ai_P[u_i_F_e];
                                } else if (u_i_c_e != 7 && u_i_c_e == 8) {
                                    u_z_l = u_i_t_e == 0 && u_ai_S[0] > u_ai_S[3];
                                }

                                u_z_q = true;
                                if (u_i_T_e == 0) {
                                    if (u_i_c_e == 0 || u_i_c_e == 5 || u_i_c_e == 8) {
                                        u_graphics_a.setColor(4544093);

//#if DEV_S40V2AN6101
                                        for (byte var88 = 73; var88 < 87; var88 += 2) {
//#else
                                        for (byte var88 = 57; var88 < 71; var88 += 2) {
//#endif
                                            um_b_78(0, var88, 128, 1);
                                        }

                                        u_aoa_f[0].um_b_74(1);
//#if DEV_S40V2AN6101
                                        um_a_42(UCls_b.um_a_6(67 + u_i_t_e), 64, 78, 3);
//#else
                                        um_a_42(UCls_b.um_a_6(67 + u_i_t_e), 64, 62, 3);
//#endif
                                    } else if (u_i_c_e == 2) {
                                        int var89 = !u_z_l ? 22 : (u_i_E_e / 3 < u_ai_O[1] ? 20 : (u_i_E_e / 3 < u_ai_O[0] ? 19 : 18));
//#if DEV_S40V2AN6101
                                        um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(var89) + "\\0", 64, 78, 3);
//#else
                                        um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(var89) + "\\0", 64, 62, 3);
//#endif
                                    } else if (u_i_c_e == 6 || u_i_c_e == 7 || u_i_c_e == 1) {
//#if DEV_S40V2AN6101
                                        um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(u_z_l ? 21 : 35) + "\\0", 64, 78, 3);
//#else
                                        um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(u_z_l ? 21 : 35) + "\\0", 64, 62, 3);
//#endif
                                    }
                                } else if (u_i_T_e == 1 || u_i_T_e == 2 || u_i_T_e == 3 || u_i_T_e == 4) {
                                    if (u_i_c_e != 0 && u_i_c_e != 5) {
                                        if (u_i_c_e == 8) {
//#if DEV_S40V2AN6101
                                            um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(u_z_l ? 21 : 22) + "\\0", 64, 78, 3);
//#else
                                            um_a_42((u_z_l ? "\\1" : "\\0") + UCls_b.um_a_6(u_z_l ? 21 : 22) + "\\0", 64, 62, 3);
//#endif
                                        } else {
                                            boolean var90 = false;
                                            boolean var91 = false;
//#if DEV_S40V2AN6101
                                            int var92 = 3 * u_aoa_c[6].um_b_73(0);
//#else
                                            int var92 = 3 * u_aoa_c[5].um_b_73(0);
//#endif
                                            u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                            u_graphics_a.drawRect(6, 46, 115, var92 + 3);
                                            u_graphics_a.drawRect(7, 47, 114, var92 + 1);
                                            u_graphics_a.fillRect(8, 48, 113, (var92 / 3 >> 1) + 1);
//#else
                                            u_graphics_a.drawRect(6, 30, 115, var92 + 3);
                                            u_graphics_a.drawRect(7, 31, 114, var92 + 1);
                                            u_graphics_a.fillRect(8, 32, 113, (var92 / 3 >> 1) + 1);
//#endif
                                            u_graphics_a.setColor(6293504);
//#if DEV_S40V2AN6101
                                            u_graphics_a.drawLine(8, 48 + (var92 / 3 >> 1) + 1, 120, 48 + (var92 / 3 >> 1) + 1);
//#else
                                            u_graphics_a.drawLine(8, 32 + (var92 / 3 >> 1) + 1, 120, 32 + (var92 / 3 >> 1) + 1);
//#endif
                                            u_graphics_a.setColor(14155776);
//#if DEV_S40V2AN6101
                                            u_graphics_a.drawLine(8, 48 + (var92 / 3 >> 1) + 2, 120, 48 + (var92 / 3 >> 1) + 2);
//#else
                                            u_graphics_a.drawLine(8, 32 + (var92 / 3 >> 1) + 2, 120, 32 + (var92 / 3 >> 1) + 2);
//#endif
                                            u_graphics_a.setColor(10489864);
//#if DEV_S40V2AN6101
                                            u_graphics_a.drawLine(8, 48 + (var92 / 3 >> 1) + 3, 120, 48 + (var92 / 3 >> 1) + 3);
//#else
                                            u_graphics_a.drawLine(8, 32 + (var92 / 3 >> 1) + 3, 120, 32 + (var92 / 3 >> 1) + 3);
//#endif
                                            u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
                                            u_graphics_a.fillRect(8, 48 + (var92 / 3 >> 1) + 4, 113, 10);
                                            u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + UCls_b.um_a_6(49), 64, 55, 17);
//#else
                                            u_graphics_a.fillRect(8, 32 + (var92 / 3 >> 1) + 4, 113, 10);
                                            u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + UCls_b.um_a_6(49), 64, 39, 17);
//#endif
                                            u_graphics_a.setColor(9079434);
//#if DEV_S40V2AN6101
                                            u_graphics_a.fillRect(8, 48 + var92 / 3, 113, var92 / 3);
                                            u_aoa_c[6].um_b_83(u_graphics_a, u_i_G_e, 13, 48 + var92 / 3, 0);
                                            um_a_21(u_ai_a_e[20] + u_i_B_e, 0, 78, 48 + var92 / 3 + 5, 20, true, 9079434);
//#else
                                            u_graphics_a.fillRect(8, 32 + var92 / 3, 113, var92 / 3);
                                            u_aoa_c[5].um_b_83(u_graphics_a, u_i_G_e, 13, 32 + var92 / 3, 0);
                                            um_a_21(u_ai_a_e[20] + u_i_B_e, 0, 78, 32 + var92 / 3 + 5, 20, true, 9079434);
//#endif
                                            u_graphics_a.setColor(15790320);
//#if DEV_S40V2AN6101
                                            u_graphics_a.fillRect(8, 48 + (var92 / 3 << 1), 113, var92 / 3);
                                            u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(41), 11, 48 + (var92 / 3 << 1) + 5, 20);
//#else
                                            u_graphics_a.fillRect(8, 32 + (var92 / 3 << 1), 113, var92 / 3);
                                            u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(41), 11, 32 + (var92 / 3 << 1) + 5, 20);
//#endif
                                            um_a_21(
                                                u_i_c_e == 1 ? (u_ai_Q[u_i_F_e] == 0 ? u_ai_a_e[20] : u_ai_Q[u_i_F_e]) : u_ai_R[u_i_F_e],
                                                0,
                                                78,
//#if DEV_S40V2AN6101
                                                48 + (var92 / 3 << 1) + 10,
//#else
                                                32 + (var92 / 3 << 1) + 10,
//#endif
                                                20,
                                                true,
                                                15790320
                                            );
                                        }
                                    } else {
                                        if (u_j_h == 0L) {
                                            boolean var93 = false;
                                            UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                            UCls_b.um_e_104();
                                            UCls_b.um_h_112(-1);
//#else
                                            UCls_b.um_g_110(-1);
//#endif
                                        }

                                        int var94 = 0;
                                        int var95 = 0;
//#if DEV_S40V2AN6101
                                        int var96 = u_aoa_c[6].um_b_70();
                                        var3 = u_aoa_c[6].um_c_88() + 1;
                                        var4 = u_aoa_c[6].um_c_88() - 3 + 4 - 1;
//#else
                                        int var96 = u_aoa_c[5].um_b_70();
                                        var3 = u_aoa_c[5].um_c_88() + 1;
                                        var4 = u_aoa_c[5].um_c_88() - 3;
//#endif
                                        var3 = var3 - var4 >> 2;
                                        u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                                        u_graphics_a.drawRect(14, 21, 99, var4 * 5 - 5 + 8);
                                        u_graphics_a.drawRect(15, 22, 97, var4 * 5 - 6 + 8 - 1);
                                        u_graphics_a.fillRect(16, 23, 97, (var4 >> 1) - 5 + 4);
//#else
                                        u_graphics_a.drawRect(14, 23, 99, var4 * 5 - 5);
                                        u_graphics_a.drawRect(15, 24, 97, var4 * 5 - 6);
                                        u_graphics_a.fillRect(16, 25, 97, (var4 >> 1) - 5);
//#endif
                                        u_graphics_a.setColor(6293504);
//#if DEV_S40V2AN6101
                                        u_graphics_a.drawLine(16, 23 + (var4 >> 1) - 5 + 4, 112, 23 + (var4 >> 1) - 5 + 4);
//#else
                                        u_graphics_a.drawLine(16, 25 + (var4 >> 1) - 5, 112, 25 + (var4 >> 1) - 5);
//#endif
                                        u_graphics_a.setColor(14155776);
//#if DEV_S40V2AN6101
                                        u_graphics_a.drawLine(16, 23 + (var4 >> 1) - 4 + 4, 112, 23 + (var4 >> 1) - 4 + 4);
//#else
                                        u_graphics_a.drawLine(16, 25 + (var4 >> 1) - 4, 112, 25 + (var4 >> 1) - 4);
//#endif
                                        u_graphics_a.setColor(10489864);
//#if DEV_S40V2AN6101
                                        u_graphics_a.drawLine(16, 23 + (var4 >> 1) - 3 + 4, 112, 23 + (var4 >> 1) - 3 + 4);
//#else
                                        u_graphics_a.drawLine(16, 25 + (var4 >> 1) - 3, 112, 25 + (var4 >> 1) - 3);
//#endif
                                        u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
                                        u_graphics_a.fillRect(16, 23 + (var4 >> 1) - 3 + 4, 97, (var4 >> 1) - 4 + 4);
//#else
                                        u_graphics_a.fillRect(16, 25 + (var4 >> 1) - 3, 97, (var4 >> 1) - 4);
//#endif

                                        for (int var97 = 0; var97 < 4; var97++) {
                                            int[] var98 = new int[]{2173458, 3754008, 5594180, 12375950};
                                            u_graphics_a.setColor(var98[var97 % 2 << 1]);
//#if DEV_S40V2AN6101
                                            u_graphics_a.fillRect(16, var4 + 23 + var97 * var4 - 8 + 8, 15, var4 + 1);
//#else
                                            u_graphics_a.fillRect(16, var4 + 25 + var97 * var4 - 8, 10, var4 + 1);
//#endif
                                            u_graphics_a.setColor(var98[(var97 % 2 << 1) + 1]);
//#if DEV_S40V2AN6101
                                            u_graphics_a.fillRect(31, var4 + 23 + var97 * var4 - 8 + 8, 82, var4 + 1);
//#else
                                            u_graphics_a.fillRect(26, var4 + 25 + var97 * var4 - 8, 87, var4 + 1);
//#endif
                                        }

                                        u_aoa_b[0].um_b_74(0);
//#if DEV_S40V2AN6101
                                        u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(49), 64, 28, 17);
//#else
                                        u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(49), 64, 26, 17);
//#endif
                                        long var99 = 0L;
                                        var99 = u_j_a_e / 1000L;
                                        u_ai_Y[u_i_t_e] = (int)var99;
                                        if (this.u_i_aX != u_ai_Y[u_i_t_e]) {
                                            this.u_i_aX = u_ai_Y[u_i_t_e];
                                            this.u_z_w = false;
                                        }

                                        if (!this.u_z_w) {
                                            for (int var100 = 0; var100 < u_ai_Y.length; var100++) {
                                                if (var100 == u_i_t_e) {
                                                    u_ai_Y[u_i_t_e] = (int)var99;
                                                } else if (var100 < u_i_t_e) {
                                                    if (var100 == 0) {
                                                        u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[u_i_t_e] - 5, u_ai_Y[u_i_t_e] - 1);
                                                    } else if (var100 == 1) {
                                                        u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[0] + 1, u_ai_Y[u_i_t_e] - 1);
                                                    } else if (var100 == 2) {
                                                        u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[1] + 1, u_ai_Y[u_i_t_e] - 1);
                                                    } else if (var100 == 3) {
                                                        u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[2] + 1, u_ai_Y[u_i_t_e] - 1);
                                                    }
                                                } else if (var100 == 1) {
                                                    u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[0] + 1, u_ai_Y[0] + 5);
                                                } else if (var100 == 2) {
                                                    u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[1] + 1, u_ai_Y[1] + 5);
                                                } else if (var100 == 3) {
                                                    u_ai_Y[var100] = UCls_b.um_a_12(u_ai_Y[2] + 1, u_ai_Y[2] + 5);
                                                }
                                            }

                                            for (int var101 = 0; var101 < u_ai_Y.length && u_ai_X[var101] == 0; var101++) {
                                                u_ai_X[var101] = UCls_b.um_a_12(10, 99);
                                            }

                                            this.u_z_w = true;
                                        }

                                        for (int var102 = 0; var102 < 4; var102++) {
                                            var94 = u_ai_X[var102];
//#if DEV_S40V2AN6101
                                            int var103 = u_aoa_c[6].um_a_5(0);
                                            var95 = u_aoa_c[6].um_b_73(0);
                                            u_graphics_a.setClip(31, var4 + 23 + var102 * var4 - 8 + 8 + var3, var96, var4 - 1);
//#else
                                            int var103 = u_aoa_c[5].um_a_5(0);
                                            var95 = u_aoa_c[5].um_b_73(0);
                                            u_graphics_a.setClip(26, var4 + 25 + var102 * var4 - 8 + var3, var96, var4 - 1);
//#endif
                                            if ((4 != u_i_T_e || u_ai_T[var102] != u_i_G_e) && (4 == u_i_T_e || var102 != u_i_t_e)) {
                                                u_aoa_b[0].um_b_74(0);
                                                int var104 = var102 - (var102 > u_i_t_e ? 1 : 0);
                                                int var105 = 0;
                                                if (4 == u_i_T_e) {
                                                    var105 = u_ai_T[var102];
                                                } else {
                                                    var105 = u_ai_W[var104];
                                                }

//#if DEV_S40V2AN6101
                                                u_aoa_c[6]
//#else
                                                u_aoa_c[5]
//#endif
                                                    .um_b_83(
//#if DEV_S40V2AN6101
                                                        u_graphics_a,
                                                        var105,
                                                        31 - (var103 - var96) / 2,
                                                        var4 + 23 + var102 * var4 - 8 + 8 - (var95 - (var4 - 1)) / 2,
                                                        0
//#else
                                                        u_graphics_a, var105, 26 - (var103 - var96) / 2, var4 + 25 + var102 * var4 - 8 - (var95 - (var4 - 1)) / 2, 0
//#endif
                                                    );
                                            } else {
                                                u_aoa_b[0].um_b_74(1);
//#if DEV_S40V2AN6101
                                                u_aoa_c[6]
//#else
                                                u_aoa_c[5]
//#endif
                                                    .um_b_83(
                                                        u_graphics_a,
                                                        u_i_G_e,
//#if DEV_S40V2AN6101
                                                        31 - (var103 - var96) / 2,
                                                        var4 + 23 + var102 * var4 - 8 + 8 - (var95 - (var4 - 1)) / 2,
//#else
                                                        26 - (var103 - var96) / 2,
                                                        var4 + 25 + var102 * var4 - 8 - (var95 - (var4 - 1)) / 2,
//#endif
                                                        0
                                                    );
                                            }

//#if DEV_S40V2AN6101
                                            u_graphics_a.setClip(0, 0, 128, 160);
                                            u_aoa_b[0].um_b_84(u_graphics_a, "" + (var102 + 1), 19, var4 + 23 + var102 * var4 + 5 - 8 + 8, 20);
//#else
                                            u_graphics_a.setClip(0, 0, 128, 128);
                                            u_aoa_b[0].um_b_84(u_graphics_a, "" + (var102 + 1), 19, var4 + 25 + var102 * var4 + 5 - 8, 20);
//#endif
                                            u_aoa_b[0].um_b_74(1);
                                            if (u_i_T_e == 1) {
                                                if (var102 == u_i_t_e) {
                                                    u_aoa_b[0]
                                                        .um_b_84(
                                                            u_graphics_a,
                                                            "" + var99 / 60L + ":" + var99 % 60L / 10L + var99 % 60L % 10L + "." + var94,
//#if DEV_S40V2AN6101
                                                            71,
                                                            var4 + 23 + var102 * var4 + 5 - 8 + 8 + var3,
//#else
                                                            66,
                                                            var4 + 25 + var102 * var4 + 5 - 8 + var3,
//#endif
                                                            20
                                                        );
                                                } else {
                                                    int var106 = u_ai_Y[var102];
                                                    u_aoa_b[0]
                                                        .um_b_84(
                                                            u_graphics_a,
                                                            "" + var106 / 60 + ":" + var106 % 60 / 10 + var106 % 60 % 10 + "." + var94,
//#if DEV_S40V2AN6101
                                                            71,
                                                            var4 + 23 + var102 * var4 + 5 - 8 + 8 + var3,
//#else
                                                            66,
                                                            var4 + 25 + var102 * var4 + 5 - 8 + var3,
//#endif
                                                            20
                                                        );
                                                }
                                            } else if (u_i_T_e == 2) {
                                                u_aoa_b[0]
                                                    .um_b_84(
                                                        u_graphics_a,
                                                        (var102 == u_i_t_e ? "\\1" : "\\0") + (4 - var102),
//#if DEV_S40V2AN6101
                                                        71,
                                                        var4 + 23 + var102 * var4 + 5 - 8 + 8 + var3,
//#else
                                                        66,
                                                        var4 + 25 + var102 * var4 + 5 - 8 + var3,
//#endif
                                                        20
                                                    );
                                            } else if (u_i_T_e == 3) {
                                                int var107 = var102 == u_i_t_e ? u_i_G_e : u_ai_W[var102 > u_i_t_e ? var102 - 1 : var102];
                                                u_aoa_b[0]
                                                    .um_b_84(
                                                        u_graphics_a,
                                                        (var102 == u_i_t_e ? "\\1" : "\\0") + u_ai_S[var107],
//#if DEV_S40V2AN6101
                                                        71,
                                                        var4 + 23 + var102 * var4 + 5 - 8 + 8 + var3,
//#else
                                                        66,
                                                        var4 + 25 + var102 * var4 + 5 - 8 + var3,
//#endif
                                                        20
                                                    );
                                            } else if (u_i_T_e == 4) {
                                                u_aoa_b[0]
                                                    .um_b_84(
                                                        u_graphics_a,
                                                        (u_ai_T[var102] == u_i_G_e ? "\\1" : "\\0") + u_ai_S[u_ai_T[var102]],
//#if DEV_S40V2AN6101
                                                        71,
                                                        var4 + 23 + var102 * var4 + 5 - 8 + 8 + var3,
//#else
                                                        66,
                                                        var4 + 25 + var102 * var4 + 5 - 8 + var3,
//#endif
                                                        20
                                                    );
                                            }
                                        }
                                    }
                                }

                                if ((u_j_f & 511L) <= 255L && (u_i_T_e > 0 || u_oc_a.u_i_g_c == 0)) {
                                    u_aoa_f[0].um_b_74(1);
//#if DEV_S40V2AN6101
                                    um_c_94(45, 64, 130, 33);
//#else
                                    um_c_94(45, 64, 98, 33);
//#endif
                                }

                                if (u_ab_a_e[6] < 0 || u_ab_a_e[6] < 0) {
                                    if (u_i_T_e != 0 || u_i_c_e != 0 && u_i_c_e != 5 && u_i_c_e != 8 && u_i_c_e != 7 && u_i_c_e != 1) {
                                        if ((u_i_T_e == 1 || u_i_T_e == 2 || u_i_T_e == 3 && u_i_F_e != u_aai_f[u_i_aO][0]) && u_i_c_e == 5) {
                                            u_i_T_e++;
                                            if (3 == u_i_T_e) {
                                                for (int var108 = 0; var108 < 4; var108++) {
                                                    int var109 = 0;
                                                    if (var108 == u_i_t_e) {
                                                        var109 = u_i_G_e;
                                                    } else {
                                                        var109 = u_ai_W[var108 > u_i_t_e ? var108 - 1 : var108];
                                                    }

                                                    u_ai_S[var109] = u_ai_S[var109] + (4 - var108);
                                                }
                                            } else if (4 == u_i_T_e) {
                                                int var110 = 0;

                                                while (var110 < 4) {
                                                    u_ai_T[var110] = var110++;
                                                }

                                                for (int var111 = 3; var111 > 0; var111--) {
                                                    for (int var112 = 0; var112 < var111; var112++) {
                                                        if (u_ai_S[u_ai_T[var112]] < u_ai_S[u_ai_T[var112 + 1]]) {
                                                            int var113 = u_ai_T[var112];
                                                            u_ai_T[var112] = u_ai_T[var112 + 1];
                                                            u_ai_T[var112 + 1] = var113;
                                                        }
                                                    }
                                                }
                                            }

                                            if (u_i_T_e != 3 || u_i_F_e != u_aai_f[u_i_aO][0]) {
                                                break;
                                            }
                                        }

                                        if (5 != u_i_c_e) {
                                            um_a_9(34);
                                        } else {
                                            int var114 = u_aai_f[u_i_aO].length;
                                            int var115 = 0;

                                            while (var115 < var114 && u_aai_f[u_i_aO][var115] != u_i_F_e) {
                                                var115++;
                                            }

                                            if (var115 < var114 - 1) {
                                                um_e_104();
                                                u_i_F_e = u_aai_f[u_i_aO][var115 + 1];
                                                u_z_m = true;
                                                u_z_s = true;
                                                um_a_9(28);
                                            } else {
                                                um_a_9(30);
                                                if (!(u_z_l = u_i_T_e == 3 && u_i_t_e < 2 || u_i_T_e == 4 && (u_ai_T[0] == u_i_G_e || u_ai_T[1] == u_i_G_e))) {
                                                    break;
                                                }

                                                um_a_15(u_i_aN, u_i_aO + 1, u_i_aO);
                                                if (u_i_aN < 2 && u_i_aO < u_aai_f.length - 1) {
                                                    if (u_i_aO == 0) {
                                                        um_k_118(1);
                                                    } else if (u_i_aO == 1) {
                                                        um_k_118(2);
                                                    }
                                                }

                                                boolean var116 = true;
                                                var3 = 0;

                                                while (var3 < u_aab_b_e[u_i_aN].length && (var116 = u_aab_b_e[u_i_aN][var3] == 2)) {
                                                    var3++;
                                                }

                                                if (var116) {
                                                    if (!isImageEffectEnabled(u_i_aN + 1)) {
                                                        u_i_aP = u_i_aP | u_i_aN + 1 << 8;
                                                        um_j_116(u_i_aN + 1);
                                                    }

                                                    if (u_i_aN == 1) {
                                                        um_a_15(u_i_aN + 1, u_i_aO + 1, -1);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (u_oc_a.u_i_g_c != 0) {
                                            break;
                                        }

                                        if (u_i_c_e == 7 || u_i_c_e == 1) {
                                            um_q_127();
                                        }

                                        u_i_T_e = 1;
                                    }
                                    break;
                                }

                                u_j_h = u_j_h + u_i_b_e;
                            }

                            if ((u_i_c_e == 1 || u_i_c_e == 7) && !u_z_b_e) {
                                u_ai_a_e[20] = um_a_1();
                            }

                            um_f_107();
                            um_g_109();
                            u_z_a_e = false;
                            if (u_z_o && u_z_e_e) {
//#if DEV_S40V2AN6101
                                um_c_92(0, 160);
//#else
                                um_c_92(0, 128);
//#endif
                                u_graphics_a.setColor(0);
                                u_graphics_a.fillRect(0, 0, 128, 12);
                                u_graphics_a.setColor(16711680);
                                u_graphics_a.drawString("seg: " + u_oc_a.u_i_j_c + " x,y: " + u_oc_a.u_i_l_c + "," + u_oc_a.u_i_m_c, 0, 0, 0);
                            }

                            if ((u_i_K_e & 7) == 0) {
                            }
                            break;
                        case 50:
//#if DEV_S40V2AN6101
                            u_graphics_a.setClip(0, 20, 128, 112);
//#else
                            u_graphics_a.setClip(0, 20, 128, 80);
//#endif
                            u_i_aK = u_i_aK + u_i_b_e;
                            UCls_c.um_b_74(u_i_b_e);
                            byte var117 = -1;
                            switch (u_b_b_e) {
                                case 0:
                                    UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                    UCls_b.um_h_112(8);
//#else
                                    UCls_b.um_g_110(8);
//#endif
                                case 1:
                                    u_i_ag_e = 280;
                                    u_b_b_e = 2;
                                    break;
                                case 2:
                                    u_i_ag_e = 280;
                                    u_i_aK = 8000;
                                    u_b_b_e++;
                                    break;
                                case 3:
                                    u_i_ag_e = 280;
                                    var117 = 0;
                                    if (u_i_aK > 16000) {
                                        UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                        UCls_b.um_h_112(8);
//#else
                                        UCls_b.um_g_110(8);
//#endif
                                        u_b_b_e++;
                                    }
                                    break;
                                case 4:
                                    u_i_ag_e = 280;
                                    var117 = 1;
                                    if (u_i_aK > 24000) {
                                        UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                        UCls_b.um_h_112(8);
//#else
                                        UCls_b.um_g_110(8);
//#endif
                                        u_b_b_e++;
                                    }
                                    break;
                                case 5:
                                    u_oc_a.u_i_f_c = 1;
                                    var117 = 2;
                                    if (u_i_aK > 32000) {
                                        UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                                        UCls_b.um_h_112(9);
//#else
                                        UCls_b.um_g_110(9);
//#endif
                                        u_b_b_e++;
                                    }
                                    break;
                                case 6:
                                    u_oc_a.u_i_f_c = 1;
                                    var117 = 3;
                                    if (u_i_aK > 40000) {
                                        u_b_b_e++;
                                    }
                                    break;
                                case 7:
                                    UCls_b.um_f_107();
                                    var117 = -1;
                                    u_oc_a.u_i_g_c = 0;
                                    int var118;
                                    if ((var118 = (u_i_ac_e - 1024 << 12) / 512) >= 2048 && var118 <= 4096) {
                                        u_i_e_e = u_i_f_e / 4;
                                        u_i_g_e |= 524288;
                                    }

                                    if (u_i_c_e == 1 || u_i_c_e == 5 || u_i_c_e == 0) {
                                        um_c_89();
                                        if (u_i_B_e != 0) {
                                            u_i_B_e = 0;
                                        }
                                    }

                                    if (u_i_c_e == 7) {
                                        um_c_89();
                                        u_i_B_e = 0;
                                    }

                                    um_a_9(47);
//#if DEV_S40V2AN6101
                                    UCls_b.um_h_112(5 + u_i_F_e);
//#else
                                    UCls_b.um_g_110(5 + u_i_F_e);
//#endif
                                    um_d_100();
                                    u_i_g_e |= 262144;
                                    u_oc_a.u_i_z = 0;
                            }

                            um_h_111();
                            u_oc_a.u_i_g_c = 0;
                            um_g_109();
//#if DEV_S40V2AN6101
                            u_graphics_a.setClip(0, 0, 128, 160);
//#else
                            u_graphics_a.setClip(0, 0, 128, 128);
//#endif
                            if (var117 != -1) {
//#if DEV_S40V2AN6101
                                u_aoa_a[12].um_b_83(u_graphics_a, var117, 54, 65, 0);
//#else
                                u_aoa_a[11].um_b_83(u_graphics_a, var117, 54, 49, 0);
//#endif
                            }

                            int var119 = u_oc_a.u_i_g_c;
                            int var120 = u_oc_a.u_ai_b_c[1];
                            if (u_ab_a_e[6] <= 0 && u_ab_a_e[3] <= 0) {
                                u_oc_a.u_i_g_c = u_oc_a.u_i_g_c + (Math.min(Math.max(u_i_b_e * 3, 0), 4096) * (0 - u_oc_a.u_i_g_c) >> 12);
                            } else {
                                u_oc_a.um_e_105(u_i_b_e);
                                u_oc_a.u_i_g_c = u_oc_a.u_i_g_c + (Math.min(Math.max(u_i_b_e * 3, 0), 4096) * (var120 * 150 / 100 - u_oc_a.u_i_g_c) >> 12);
                            }

                            if (var119 < var120 && u_oc_a.u_i_g_c >= var120) {
                                u_i_g_e |= 131072;
                            } else if (var119 >= var120 && u_oc_a.u_i_g_c < var120) {
                                u_i_g_e |= 262144;
                            }

                            u_j_a_e = um_a_1();
                            break;
                        case 51:
                            u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
                            u_graphics_a.setClip(0, 0, 128, 160);
                            u_graphics_a.fillRect(0, 0, 128, 160);
//#else
                            u_graphics_a.setClip(0, 0, 128, 128);
                            u_graphics_a.fillRect(0, 0, 128, 128);
//#endif
                            if ((u_i_af_e = u_i_af_e - u_i_b_e) < 0) {
                                u_oc_a.um_a_17(u_oc_a.u_i_p, u_oc_a.u_i_j_c, u_oc_a.u_i_m_c, 0);
                                u_i_al_e = u_oc_a.u_i_l_c;
                                u_oc_a.u_z_c = false;
                                u_oc_a.u_i_s = 0;
                                UCls_c.u_i_y = 0;
                                UCls_c.u_i_x = -1;
                                UCls_c.um_d_100();
                                um_a_9(u_i_N_e);
                            }
                    }
                } catch (Throwable var121) {
                    var121.printStackTrace();
                    u_i_a_e = -1;
                }

                u_z_j = false;
                u_z_f_e = u_z_g_e;
                u_z_g_e = false;
            }
        }
    }

    protected final void keyPressed(int var0) {
        byte var1 = um_a_4(var0);
        if (u_ab_e_e[var1] <= 0) {
            if (u_ab_e_e[var1] < 0) {
                u_ab_e_e[var1] = 0;
            }

            if (u_ab_e_e[var1] < 126) {
                u_ab_e_e[var1]++;
            }
        }
    }

    protected final void keyReleased(int var0) {
        byte var1 = um_a_4(var0);
        if (u_ab_e_e[var1] > 0) {
            u_ab_e_e[var1] = (byte)(-u_ab_e_e[var1]);
        }
    }

    private static byte um_a_4(int var0) {
        if (var0 == -10) {
            return 0;
        }

        label120: {
            int var1;
            try {
                if ((var1 = GloftSORA.u_oe_a.getGameAction(var0)) == 1) {
                    return 3;
                }
            } catch (Exception var2) {
                break label120;
            }

            if (var1 == 2) {
                return 5;
            }

            if (var1 == 5) {
                return 7;
            }

            if (var1 == 6) {
                return 9;
            }

            if (var1 == 8) {
                return 6;
            }
        }

        if (var0 == 1) {
            return 3;
        } else if (var0 == 2) {
            return 5;
        } else if (var0 == 5) {
            return 7;
        } else if (var0 == 6) {
            return 9;
        } else if (var0 == 35) {
            return 12;
        } else if (var0 == 42) {
            return 11;
        } else if (var0 == 48) {
            return 1;
        } else if (var0 == 49) {
            return 2;
        } else if (var0 == 50) {
            return 3;
        } else if (var0 == 51) {
            return 4;
        } else if (var0 == 52) {
            return 5;
        } else if (var0 == 53) {
            return 6;
        } else if (var0 == 54) {
            return 7;
        } else if (var0 == 55) {
            return 8;
        } else if (var0 == 56) {
            return 9;
        } else if (var0 == 57) {
            return 10;
        } else if (var0 == -6) {
            return 13;
        } else if (var0 == -7) {
            return 14;
        } else if (var0 == -6) {
            return 13;
        } else {
            return (byte)(var0 == -7 ? 14 : 0);
        }
    }

    private static void um_d_100() {
        for (int var0 = 0; var0 < 15; var0++) {
            u_ab_a_e[var0] = 0;
            u_ab_e_e[var0] = 0;
        }
    }

    private static void um_a_9(int var0) {
        u_i_P_e = 1;
        u_i_M_e = u_i_a_e;
        u_i_a_e = var0;
        u_b_b_e = 0;
        u_z_a_e = true;
        u_z_g_e = true;
        if (var0 == 14 && (u_i_M_e != 13 && u_i_M_e != 18 && u_i_M_e != 15 && u_i_M_e != 17 && u_i_M_e != 39 && u_i_M_e != 19 || u_i_M_e == 10)) {
            u_z_n = true;
        }

        u_z_y = true;
    }

    private static void um_b_76(int var0, int var1) {
        um_a_9(var0);
        u_i_N_e = var1;
    }

    private static void um_a_15(int var0, int var1, int var2) {
        if (var2 >= 0) {
            if (u_aab_b_e[var0][var2] != 2) {
                u_i_aP |= 1048576;
            }

            u_aab_b_e[var0][var2] = 2;
        }

        if (var0 < 2 && var1 < u_aai_f.length) {
            if (u_aab_b_e[0][var1] == 0) {
                u_aab_b_e[0][var1] = 1;
                u_i_aP |= var1 & 15;
            }

            if (u_aab_b_e[1][var1] == 0) {
                u_aab_b_e[1][var1] = 1;
                u_i_aP |= var1 & 15;
                return;
            }
        } else if (var0 == 2) {
            var1 = var0;
            if (var0 < u_az_b_e.length && !u_az_b_e[var1]) {
                u_i_aP |= var1 << 4 & 240;
                u_az_b_e[var1] = true;
            }

            for (int var3 = 0; var3 < u_aab_b_e[var0].length; var3++) {
                if (u_aab_b_e[var0][var3] == 0) {
                    u_aab_b_e[var0][var3] = 1;
                }
            }
        }
    }

    static void um_a_35(String var0) {
        u_i_ad_e = 0;
        u_i_ae_e = 2;
        u_str_c_e = var0;
    }

    private static void um_a_17(int var0, int var1, int var2, int var3) {
        int[] var4 = new int[4];
        byte[] var5 = UCls_a.u_ab_a;
        UCls_a var6;
        (var6 = u_aoa_a[var1]).um_a_68(var4, var2, 0, 0, 0);
        int var7 = var4[2] - var4[0];
        int var8 = var4[3] - var4[1];
        byte[] var9 = new byte[var7 * var8];

        for (int var10 = 0; var10 < var9.length; var10++) {
            var9[var10] = 0;
        }

        var6.um_a_67(var9, var7, var8, var2, -var4[0], -var4[1]);
        byte[] var11 = new byte[6];
        Image[] var12 = new Image[3];
        boolean var13 = (var6.u_ab_b[var2] & 255) == 1
            && var6.u_aaimage_a != null
            && var6.u_aaimage_a[0] != null
            && var6.u_aaimage_a[0][var6.u_ab_c[var6.u_as_b[var2] << 2] & 0xFF] != null;

        for (int var14 = 0; var14 < 3; var14++) {
            if (var13 && var14 == 2) {
                var12[var14] = var6.u_aaimage_a[0][var6.u_ab_c[var6.u_as_b[var2] << 2] & 0xFF];
            } else {
                var3 = (var14 + 1 << 12) / 3;
                int var15 = var7 * var3 >> 12;
                int var16 = var8 * var3 >> 12;
                if (var15 < 1) {
                    var15 = 1;
                }

                if (var16 < 1) {
                    var16 = 1;
                }

                var11[var14 << 1] = (byte)(var4[0] * var3 >> 12);
                var11[(var14 << 1) + 1] = (byte)(var4[1] * var3 >> 12);

                for (int var17 = 0; var17 < var16; var17++) {
                    for (int var18 = 0; var18 < var15; var18++) {
                        int var19 = (var18 - (var15 >> 1) << 12) / var3 + (var7 >> 1);
                        int var20 = (var17 - (var16 >> 1) << 12) / var3 + (var8 >> 1);
                        if (var19 < 0) {
                            var19 = 0;
                        }

                        if (var19 >= var7) {
                            var19 = var7 - 1;
                        }

                        if (var20 < 0) {
                            var20 = 0;
                        }

                        if (var20 >= var8) {
                            var20 = var8 - 1;
                        }

                        byte var21 = var9[var19 + var20 * var7];
                        var5[var18 + var17 * var15] = var21;
                    }
                }

                var12[var14] = Image.createImage(var6.um_a_69(var6.u_aai_a[var6.u_i_b], false, var6.u_i_b, var5, var15, var16, true, 0), 0, UCls_a.u_i_f);
            }
        }

        u_aab_a_e[var0] = var11;
        u_aaimage_a_e[var0] = var12;
    }

    static int um_a_18(int var0, int var1, int var2, int var3, int var4) {
        Image var5 = null;
        Image[] var5a;
        if (6 > var0) {
            if (u_oc_b.u_b_f != 0 && (u_oc_b.u_b_f & 64) == 64 && (u_oc_b.u_b_f & 63) == 8) {
                var5a = u_aaimage_a_e[6 + (u_oc_b.u_b_f & 63)];
            } else {
                var5a = u_aaimage_a_e[var0 + (u_oc_b.u_i_b_c << 1)];
            }
        } else {
            var5a = u_aaimage_a_e[var0];
        }

        int var6 = var5a.length;
        if (var1 > 4096) {
            var1 = 4096;
        }

        int var7;
        var6 = (var7 = var6 * var1 - 1 >> 12) << 1;
        byte[] var8 = u_aab_a_e[var0];
        var2 += var8[var6];
        var3 += var8[var6 + 1] + 2;
        var5 = var5a[var7];
        u_directGraphics_a.drawImage(var5, var2, var3, 0, UCls_a.u_ai_a[var4]);
        if (6 > var0 && u_oc_b.u_b_f != 0 && (u_oc_b.u_b_f & 64) == 64 && (u_oc_b.u_b_f & 63) == 5) {
            Image[] var9 = u_aaimage_a_e[6 + (u_oc_b.u_b_f & 63)];
            int[] var10 = new int[]{2, 8, 15};
            var5 = var9[var7];
            u_directGraphics_a.drawImage(var5, var2 + var10[var7], var3 - 10, 0, UCls_a.u_ai_a[var4]);
        }

        return var7;
    }

    private static void um_b_78(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = u_graphics_a.getClipX()) + u_graphics_a.getClipWidth();
        int var6;
        int var7 = (var6 = u_graphics_a.getClipY()) + u_graphics_a.getClipHeight();
        if (var0 < var5 && var0 + var2 >= var4 && var1 < var7 && var1 + var3 >= var6) {
            if (var0 < var4) {
                var4 -= var0;
                var0 += var4;
                var2 -= var4;
            }

            if (var0 + var2 >= var5) {
                var4 = var0 + var2 - var5;
                var2 -= var4;
            }

            if (var1 < var6) {
                var4 = var6 - var1;
                var1 += var4;
                var3 -= var4;
            }

            if (var1 + var3 >= var7) {
                var4 = var1 + var3 - var7;
                var3 -= var4;
            }

            u_graphics_a.fillRect(var0, var1, var2, var3);
        }
    }

    static void um_a_20(int var0, int var1, int var2, int var3, int var4, int var5) {
        UCls_a.um_a_50(u_graphics_a, var0, var1, var2, var3, var4, var5);
    }

    private static void um_a_21(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {
        int var7 = 0;
        var1 = Math.min(Math.max(var0 / 60000, 0), 99);
        int var8 = var0 % 60000 / 1000;
        var0 = var0 % 1000 / 10;
        var7 = u_ac_a.length - 1;
        u_ac_a[var7--] = (char)(var0 % 10 + 48);
        u_ac_a[var7--] = (char)(var0 / 10 + 48);
        u_ac_a[var7--] = '.';
        u_ac_a[var7--] = (char)(var8 % 10 + 48);
        u_ac_a[var7--] = (char)(var8 / 10 + 48);
        u_ac_a[var7--] = ':';
        u_ac_a[var7--] = (char)(var1 % 10 + 48);
        u_ac_a[var7--] = (char)(var1 / 10 + 48);
        UCls_a.u_i_e = 6;
        if (var5) {
            u_graphics_a.setColor(var6);
            var0 = var2;
            var1 = var3;
            if ((var4 & 8) != 0) {
                var0 -= 42;
            } else if ((var4 & 1) != 0) {
                var0 -= 21;
            }

            if ((var4 & 32) != 0) {
                var1 -= 7;
            } else if ((var4 & 2) != 0) {
                var1 -= 3;
            }

            um_b_78(var0, var1, 42, 7);
        }

        um_a_42(new String(u_ac_a, var7 + 1, u_ac_a.length - var7 - 1), var2, var3, var4);
        UCls_a.u_i_e = -1;
    }

    private static int um_a_40(String var0, int var1, int var2, int var3) {
        var1 = var2;
        int var4 = var0.length();
        boolean var5 = true;
        var2 = 0;
        int var6 = var1;
        int var7 = var1;

        while (var2 < var3) {
            if (var1 == var4 || var0.charAt(var1) == '\n') {
                if (var5) {
                    u_aoa_b[0].um_a_39(var0, var7, var1);
                    var2 += UCls_a.u_i_c;
                }

                return var2 < var3 ? var1 + (var1 >= var4 ? 0 : 1) : var6;
            }

            if (var5) {
                if (var0.charAt(var1) == ' ') {
                    u_aoa_b[0].um_a_39(var0, var7, var1);
                    if ((var2 += UCls_a.u_i_c) >= var3) {
                        return var6;
                    }

                    var6 = var1;
                    var5 = false;
                } else if (var0.charAt(var1) == '.') {
                    u_aoa_b[0].um_a_39(var0, var7, var1);
                    if ((var2 += UCls_a.u_i_c) >= var3) {
                        if (var0.charAt(var6) == ' ') {
                            return var6;
                        }

                        return var6 + 1;
                    }

                    var6 = var1 + 1;
                    var5 = false;
                } else {
                    var1++;
                }
            } else if (var0.charAt(var1) == ' ') {
                var2 += 4;
                var1++;
            } else if (var0.charAt(var1) == '.') {
                var2 += 4;
                var1++;
            } else {
                var7 = var1;
                var5 = true;
            }
        }

        return var6;
    }

    private static String um_a_38(String var0, int var1, int var2) {
        var1 = 0;
        int var3 = var0.length();
        StringBuffer var4;
        (var4 = new StringBuffer()).append(var0);

        while (var1 != var3) {
            int var5;
            if ((var5 = um_a_40(var0, 0, var1, var2)) == var1) {
                var5 = var3;
            }

            if (var5 != var3 && var0.charAt(var5 - 1) != '\n') {
                var4.setCharAt(var5, '\n');
            }

            var1 = var5;
        }

        return var4.toString();
    }

    private static void um_c_94(int var0, int var1, int var2, int var3) {
        um_a_42(UCls_b.um_a_6(var0), var1, var2, var3);
    }

    private static void um_a_42(String var0, int var1, int var2, int var3) {
        u_aoa_b[0].um_b_84(u_graphics_a, var0, var1, var2, var3);
    }

    private static void um_a_39(String var0, int var1, int var2) {
        u_aoa_b[0].um_c_97(u_graphics_a, var0, 64, var1, var2);
    }

    private static int um_a_25(int var0, UCls_c var1) {
        int var2 = -1;

        try {
            UCls_b.um_a_36("/12");
            UCls_b.um_a_9(var0);
            var1.um_a_17(0, 0, 0, 0);
            UCls_b.um_b_74(1);
            var2 = UCls_b.um_a_1();
            UCls_b.um_a_1();
            var1.u_i_e_c = UCls_b.um_b_70() << 12;
            var1.u_i_d_c = UCls_b.um_a_5(UCls_b.um_b_70());

            for (int var3 = 0; var3 < 4; var3++) {
                int var4 = UCls_b.um_b_70();
                var1.u_ai_a_c[var3] = (var4 << 12) * 10 / 36;
            }

            var1.u_ai_a_c[2] = var1.u_ai_a_c[1];
            var0 = UCls_b.um_a_1();
            var1.u_ai_b_c = new int[var0 + 1];
            var1.u_ai_b_c[0] = 0;

            for (int var5 = 0; var5 < var0; var5++) {
                int var6 = UCls_b.um_b_70();
                var1.u_ai_b_c[var5 + 1] = (var6 << 12) * 10 / 36;
            }

            var1.u_as_a_c = new short[9];
            var0 = UCls_b.um_a_1() * 10 << 2;
            var1.u_as_a_c[0] = (short)var0;
            var0 = UCls_b.um_a_1() * 10 << 2;
            var1.u_as_a_c[1] = (short)var0;
            var1.u_as_a_c[2] = (short)(UCls_b.um_a_1() * 100);
            var1.u_i_h_c = var1.u_as_a_c[2];
            var1.u_as_a_c[3] = (short)UCls_b.um_a_1();
            var1.u_as_a_c[4] = (short)(UCls_b.um_a_1() * 10);
            var1.u_as_a_c[5] = (short)(UCls_b.um_a_1() * 10);
            var1.u_as_a_c[6] = (short)UCls_b.um_a_1();
            var1.u_as_a_c[7] = (short)UCls_b.um_a_1();
            var1.u_as_a_c[8] = (short)UCls_b.um_a_1();
            int var7 = UCls_b.um_a_1();
            if (var1.u_i_a_c == 0) {
                UCls_c.u_i_u = var7;
                UCls_c.u_ab_a_c = new byte[var7 * 6];
                UCls_c.u_ab_b_c = new byte[UCls_c.u_i_u * 6];

                for (int var8 = 0; var8 < UCls_c.u_i_u; var8++) {
                    UCls_b.um_a_64(UCls_c.u_ab_a_c, var8 * 6, 6);
                    UCls_b.um_a_64(UCls_c.u_ab_b_c, var8 * 6, 6);
                }
            } else {
                UCls_b.um_b_74(var7 * 6 << 1);
            }

            UCls_b.um_b_74(4);
            var1.u_i_c_c = 1;
            UCls_b.um_b_71();
        } catch (Exception var9) {
        }

        return var2;
    }

    private static void um_a_55(boolean var0) {
        if (var0) {
            for (int var1 = 0; var1 < u_aas_e.length; var1++) {
                boolean var2 = false;
                UCls_a var3;
                if (u_aas_b[var1] != null && (var3 = u_aoa_a[u_aas_b[var1][0]]).u_ab_d != null) {
                    var3.um_a_17(0, 0, -1, -1);
                }
            }
        }

        for (int var4 = 0; var4 < u_aas_e.length; var4++) {
            if (u_aas_e[var4] != null) {
                short var5 = u_aas_e[var4][0];
                short var6 = u_aas_e[var4][1];
                if (var0) {
                    boolean var7 = false;
                    um_a_17(var4 + 6, var5, var6, 3);
                } else {
                    u_az_c[var5] = true;
                }

                if (u_aas_b[var4] != null && (var5 = u_aas_b[var4][0]) >= 0 && !var0) {
                    u_az_c[var5] = true;
                }
            }
        }

        if (var0) {
            for (int var8 = 0; var8 < u_aas_e.length; var8++) {
                UCls_a var9;
                if (u_aas_b[var8] != null && (var9 = u_aoa_a[u_aas_b[var8][0]]).u_ab_d != null) {
                    var9.um_a_2();
                }
            }
        }
    }

    private static int um_a_14(int var0, int var1, int var2) {
        int var3 = 16711680;
        int var4 = -16777216;
        if (var2 <= 0) {
            return var1;
        }

        if (var2 >= 256) {
            return var0;
        }

        while (var3 > 0) {
            var4 |= (var0 & var3) * var2 + (var1 & var3) * (256 - var2) >> 8 & var3;
            var3 >>= 8;
        }

        return var4;
    }

    private static UCls_a um_a_28(int var0, boolean var1) throws Exception {
        UCls_a var2;
        (var2 = new UCls_a()).um_a_63(UCls_b.um_a_11(var0), 0);
        if (var1) {
            for (int var3 = 0; var3 < var2.u_i_a; var3++) {
                var2.um_a_17(var3, 0, -1, -1);
            }

            var2.um_a_2();
        }

        return var2;
    }

    private static void um_a_29(int var0, boolean var1) throws Exception {
        u_aoa_c[var0] = um_a_28(var0, var1);
    }

    private static void um_b_79(int var0, boolean var1) throws Exception {
        u_aoa_d[var0] = um_a_28(var0, var1);
    }

    private static void um_b_74(int var0) throws Exception {
        u_aoa_a[var0] = um_a_28(var0, false);
    }

    private static boolean um_a_10(int var0) throws Exception {
        switch (var0) {
            case 1:
                UCls_b.um_f_107();
                u_ai_w = new int[u_i_I_e];
                System.gc();
                break;
            case 2:
                UCls_b.um_a_36("/12");

                for (int var1 = 0; var1 < u_i_I_e; var1++) {
                    int var2 = var1;
                    UCls_b.um_a_9(u_aai_d[var2][0]);
                    u_ai_w[var2] = UCls_b.um_a_1();
                }

                UCls_b.um_b_71();
                break;
            case 3:
                if (!u_z_t) {
                    UCls_b.um_a_36("/6");
                    UCls_b.um_a_13(1, 0);
                    UCls_b.um_b_71();
                }
                break;
            case 4:
                UCls_b.um_a_36("/4");
                um_b_79(0, false);
                um_b_79(1, false);
                um_b_79(2, false);
                um_b_79(3, true);
                u_aoa_d[3].um_a_2();
                UCls_b.um_b_71();
                break;
            case 5:
                UCls_b.um_a_36("/11");
                um_a_29(0, true);
            case 6:
            case 8:
            case 9:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 25:
            default:
                break;
            case 7:
                um_q_127();
                break;
            case 10:
                for (int var3 = 0; var3 < u_ai_w.length; var3++) {
                    if (u_aoa_c[u_ai_w[var3]] == null) {
                        um_a_29(u_ai_w[var3], false);
                    }
                }
                break;
            case 11:
//#if DEV_S40V2AN6101
                um_a_29(8, true);
//#else
//#endif
                um_a_29(7, true);
                um_a_29(6, true);
//#if DEV_S40V2AN6101
                um_a_29(9, true);
//#else
                um_a_29(5, true);
                um_a_29(8, true);
//#endif
                u_aoa_e = u_aoa_c;
                UCls_b.um_b_71();
                break;
            case 12:
                if (u_z_t) {
                    u_aoa_b[0].um_a_2();
                }
                break;
            case 15:
                UCls_b.um_a_36("/1");
                if (u_z_t) {
                    UCls_b.um_c_90(1);
                }

                UCls_b.um_b_71();
                break;
            case 18:
                u_aaab_a = new byte[u_i_H_e][][];
                u_aaai_a = new int[u_i_H_e][][];
                UCls_b.um_a_36("/2");

                for (int var4 = 0; var4 < u_i_H_e; var4++) {
                    UCls_b.um_a_9(u_aai_c[var4][0]);
                    int var5 = UCls_b.um_a_1();
                    u_aaab_a[var4] = new byte[var5][1];
                    u_aaai_a[var4] = new int[var5][10];

                    for (int var6 = 0; var6 < var5; var6++) {
                        u_aaai_a[var4][var6][0] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][6] = UCls_b.um_b_70();
                        u_aaai_a[var4][var6][7] = UCls_b.um_b_70();
                        u_aaai_a[var4][var6][8] = UCls_b.um_b_70();
                        u_aaai_a[var4][var6][1] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][2] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][3] = UCls_b.um_b_70();
                        u_aaai_a[var4][var6][4] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][5] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][9] = UCls_b.um_a_1();
                        u_aaai_a[var4][var6][9] = (u_aaai_a[var4][var6][9] << 12) * 10 / 36;
                        UCls_b.um_b_74(UCls_b.um_a_1() * 5);
                        UCls_b.um_b_74(UCls_b.um_b_70() << 2);
                    }
                }

                UCls_b.um_b_71();
                break;
            case 23:
                UCls_b.um_a_36("/10");
//#if DEV_S40V2AN6101
                UCls_b.um_f_108_d(0);
//#else
                UCls_b.um_e_105(0);
//#endif
                if (u_z_t) {
//#if DEV_S40V2AN6101
                    UCls_b.um_f_108_d(4);
//#else
                    UCls_b.um_e_105(4);
//#endif
                }

//#if DEV_S40V2AN6101
                UCls_b.um_f_108_d(-1);
//#else
                UCls_b.um_e_105(-1);
//#endif
                UCls_b.um_b_71();
                break;
            case 26:
                u_z_t = false;
                return true;
        }

        return false;
    }

    private static boolean um_b_75(int var0) throws Exception {
        switch (var0) {
            case 1:
                u_aoa_b[0].um_a_2();
//#if DEV_S40V2AN6101
                u_az_c = new boolean[13];
//#else
                u_az_c = new boolean[12];
//#endif
                System.gc();
                UCls_b.um_a_36("/7");
                UCls_b.um_a_13(0, 0);
                UCls_b.um_a_2();
                break;
            case 2:
                UCls_b.um_a_36("/10");
//#if DEV_S40V2AN6101
                UCls_b.um_f_108_d(1);
                UCls_b.um_f_108_d(2);
                UCls_b.um_f_108_d(3);
                UCls_b.um_f_108_d(5 + u_i_F_e);
                UCls_b.um_f_108_d(8);
                UCls_b.um_f_108_d(9);
                UCls_b.um_f_108_d(10);
                UCls_b.um_f_108_d(11);
                UCls_b.um_f_108_d(12);
//#else
                UCls_b.um_e_105(1);
                UCls_b.um_e_105(2);
                UCls_b.um_e_105(3);
                UCls_b.um_e_105(5 + u_i_F_e);
                UCls_b.um_e_105(8);
                UCls_b.um_e_105(9);
                UCls_b.um_e_105(10);
                UCls_b.um_e_105(11);
                UCls_b.um_e_105(12);
//#endif
                UCls_b.um_a_2();
                u_ai_f_e = new int[8];
                u_ai_g_e = new int[9];
                u_ai_h_e = new int[9];
                u_ai_i_e = new int[9];
                u_ai_j_e = new int[8];
                u_ai_k_e = new int[8];
                u_ai_l = new int[8];
                u_ai_m = new int[8];
                u_ai_C = new int[9];
                u_ai_D = new int[8];
                u_ai_E = new int[9];
                u_ai_F = new int[9];
                u_as_e_e = new short[8];
                u_aaoc_a = new UCls_c[8][10];
                u_ai_G = new int[9];
                u_ai_H = new int[9];
                u_ai_I = new int[9];
//#if DEV_S40V2AN6101
                u_i_aE = 132;
//#else
                u_i_aE = 100;
//#endif
                break;
            case 3:
                int var1 = u_ai_V[u_i_c_e];
                var0 = u_i_F_e;
                int var2 = 0;

                try {
                    UCls_b.um_a_36("/2");
                    UCls_b.um_a_9(var0);
                    int var3 = UCls_b.um_a_1();

                    for (int var4 = 0; var4 < var3; var4++) {
                        if (var4 == var1) {
                            UCls_b.um_b_74(7);
                            var2 = UCls_b.um_a_1();
                            UCls_b.um_b_74(6);
                        } else {
                            UCls_b.um_b_74(14);
                        }

                        int var5 = UCls_b.um_a_1();
                        boolean var6 = false;
                        UCls_b.um_b_74(var5 * 5);
                        int var7 = UCls_b.um_b_70();
                        if (var4 == var1 && var7 > 0) {
                            u_ab_j_e = new byte[var7];
                            u_as_c_e = new short[var7];
                            u_as_d_e = new short[var7];

                            for (int var8 = 0; var8 < var7; var8++) {
                                u_ab_j_e[var8] = (byte)UCls_b.um_a_1();
                                u_as_c_e[var8] = (short)UCls_b.um_a_1();
                                u_as_d_e[var8] = (short)UCls_b.um_b_70();
                            }
                        } else {
                            UCls_b.um_b_74(var7 << 2);
                        }
                    }

                    (u_ai_x = new int[7])[0] = UCls_b.um_a_1();
                    u_i_ao_e = UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    u_i_ar = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_as = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_at = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_au = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_b_70();
                    u_ai_x[2] = UCls_b.um_a_1();
                    u_ai_x[3] = UCls_b.um_a_1();
                    u_ai_x[4] = UCls_b.um_b_70();
                    u_ai_x[5] = UCls_b.um_b_70();
                    u_ai_x[6] = UCls_b.um_b_70();
                    u_i_av = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_aw = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    u_i_n_e = UCls_b.um_b_70();
                    u_i_o_e = UCls_b.um_b_70();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    byte var9;
                    u_b_a_e = (byte)(((var9 = (byte)UCls_b.um_a_1()) & 112) >> 4);
                    u_i_az = (byte)(var9 & 15);
                    u_i_q_e = -((u_i_p_e = (u_i_n_e << 1) / u_b_a_e) * u_b_a_e) / 2 + u_i_p_e / 2;
                    u_i_ay = 0;

                    for (int var10 = 0; var10 < u_b_a_e; var10++) {
                        if ((u_i_az >> var10 & 1) == 1) {
                            u_i_ay++;
                        }
                    }

                    u_i_ax = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_b_70();
                    UCls_b.um_b_70();
                    UCls_b.um_b_70();
                    u_i_aF = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_aG = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    u_i_aH = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_a_1();
                    UCls_b.um_b_74(6);
                    int var11;
                    if ((var11 = UCls_b.um_b_70()) > 0) {
                        u_ai_z = new int[var11];
                        u_ai_d_e = new int[var11];
                        u_aas_e = new short[var11][];
                        u_aas_b = new short[var11][];

                        for (int var12 = 0; var12 < var11; var12++) {
                            int var13;
                            var13 = (var13 = UCls_b.um_a_1()) == 255 ? -1 : var13;
                            var1 = (var1 = UCls_b.um_a_1()) == 255 ? -1 : var1;
                            var3 = (var3 = UCls_b.um_a_1()) == 255 ? -1 : var3;
                            int var14;
                            var14 = (var14 = UCls_b.um_a_1()) == 255 ? -1 : var14;
                            if (var13 >= 0 && var1 >= 0) {
                                u_aas_e[var12] = new short[2];
                                u_aas_e[var12][0] = (short)var13;
                                u_aas_e[var12][1] = (short)var1;
                            }

                            if (var3 >= 0 && var14 >= 0) {
                                u_aas_b[var12] = new short[3];
                                u_aas_b[var12][0] = (short)var3;
                                u_aas_b[var12][1] = (short)var14;
                                u_aas_b[var12][2] = 0;
                            }

                            u_ai_z[var12] = UCls_b.um_b_70();
                            u_ai_d_e[var12] = UCls_b.um_b_70();
                        }
                    }

                    if ((u_i_aA = UCls_b.um_b_70()) > 0) {
                        u_ab_h_e = new byte[u_i_aA];
                        u_aaas_a = new short[u_i_aA][][];
                        u_aas_a = new short[u_i_aA][];

                        for (int var15 = 0; var15 < u_i_aA; var15++) {
                            int var16;
                            if ((var16 = UCls_b.um_a_1()) > 0) {
                                u_aas_a[var15] = new short[var16 << 1];

                                for (int var17 = 0; var17 < u_aas_a[var15].length; var17++) {
                                    u_aas_a[var15][var17] = (short)UCls_b.um_b_70();
                                }
                            }

                            u_ab_h_e[var15] = (byte)UCls_b.um_a_1();
                            u_aaas_a[var15] = new short[u_ab_h_e[var15]][];

                            for (int var18 = 0; var18 < u_ab_h_e[var15]; var18++) {
                                byte var19;
                                if ((var19 = (byte)UCls_b.um_a_1()) == 0) {
                                    u_aaas_a[var15][var18] = new short[4];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_a_1();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_a_1();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_a_1();
                                } else if (var19 == 1) {
                                    u_aaas_a[var15][var18] = new short[5];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_70();
                                } else if (var19 == 2) {
                                    u_aaas_a[var15][var18] = new short[7];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][5] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][6] = (short)UCls_b.um_b_70();
                                } else if (var19 == 3) {
                                    u_aaas_a[var15][var18] = new short[5];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_70();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_70();
                                }
                            }
                        }
                    }

                    if ((u_i_aB = UCls_b.um_b_70()) > 0) {
                        u_ai_y = new int[u_i_aB];
                        u_ab_i_e = new byte[u_i_aB];
                        u_aai_e = new int[u_i_aB][2];

                        for (int var20 = 0; var20 < u_i_aB; var20++) {
                            u_ai_y[var20] = UCls_b.um_b_70();
                            u_ab_i_e[var20] = (byte)UCls_b.um_a_1();

                            for (int var21 = 0; var21 < 2; var21++) {
                                u_aai_e[var20][var21] = 0xFF000000 | UCls_b.um_a_1() << 16 | (UCls_b.um_a_1() & 0xFF) << 8 | UCls_b.um_a_1() & 0xFF;
                            }
                        }
                    }

                    if ((u_i_aD = UCls_b.um_b_70()) > 0) {
                        u_ab_c_e = new byte[u_i_aD];
                        u_as_a_e = new short[u_i_aD];

                        for (int var22 = 0; var22 < u_i_aD; var22++) {
                            u_ab_c_e[var22] = (byte)UCls_b.um_a_1();
                            u_as_a_e[var22] = (short)UCls_b.um_b_70();
                        }
                    }

                    switch (u_i_c_e) {
                        case 0:
                        case 5:
                        case 8:
                            u_i_s_e = 7;
                            break;
                        case 1:
                        case 2:
                        case 6:
                        case 7:
                            u_i_s_e = 0;
                        case 3:
                        case 4:
                    }

                    u_z_p = (u_i_s_e = Math.min(3, u_i_s_e)) > 0;
                    UCls_c.u_aai_a_c = new int[u_i_s_e + 1][];

                    for (int var23 = 0; var23 < u_i_s_e + 1; var23++) {
                        UCls_c.u_aai_a_c[var23] = new int[3];
                    }

                    for (int var24 = 0; var24 < u_i_s_e; UCls_c.u_aai_a_c[var24][2] = var24++) {
                        if (var24 < 3) {
                            UCls_c.u_aai_a_c[var24][1] = 30 * UCls_c.u_i_t >> 7;
                        } else {
                            UCls_c.u_aai_a_c[var24][1] = 20 * UCls_c.u_i_t >> 7;
                        }

                        UCls_c.u_aai_a_c[var24][0] = UCls_c.u_aai_a_c[var24][1];
                    }

                    UCls_b.um_a_1();

                    for (int var25 = 0; var25 < var2; var25++) {
                        UCls_b.um_b_74((u_i_r_e = UCls_b.um_b_70()) * 5);
                    }

                    u_ai_b_e = new int[u_i_r_e = UCls_b.um_b_70()];
                    u_ai_c_e = new int[u_i_r_e];
                    u_ab_b_e = new byte[u_i_r_e];

                    for (int var26 = 0; var26 < u_i_r_e; var26++) {
                        int var27;
                        if ((var1 = (var27 = UCls_b.um_b_70()) >> 11 & 31) > 15) {
                            var1 -= 32;
                        }

                        u_ai_b_e[var26] = (var1 << 11) / 360;
                        if ((var1 = var27 >> 6 & 31) > 15) {
                            var1 -= 32;
                        }

                        u_ai_c_e[var26] = (var1 << 11) / 360;
                        var1 = var27 & 63;
                        u_ab_b_e[var26] = (byte)var1;
                    }

                    u_as_b_e = new short[u_i_r_e];
                    u_i_aC = 0;
                    int[] var28 = new int[u_i_r_e];
                    int[] var29 = new int[u_i_r_e];
                    int[] var30 = new int[u_i_r_e];

                    for (int var31 = 0; var31 < u_i_r_e; var31++) {
                        short var32 = (short)UCls_b.um_b_70();
                        u_as_b_e[var31] = var32;
                    }

                    if (u_ab_j_e != null) {
                        byte[] var33 = new byte[(var3 = u_ab_c_e != null ? u_ab_c_e.length : 0) + u_ab_j_e.length];
                        short[] var34 = new short[var3 + u_as_d_e.length];
                        if (var3 > 0) {
                            System.arraycopy(u_ab_c_e, 0, var33, 0, var3);
                            System.arraycopy(u_as_a_e, 0, var34, 0, var3);
                        }

                        System.arraycopy(u_ab_j_e, 0, var33, var3, u_ab_j_e.length);
                        System.arraycopy(u_as_d_e, 0, var34, var3, u_as_d_e.length);

                        for (int var35 = 0; var35 < u_ab_j_e.length; var35++) {
                            short var36 = u_as_c_e[var35];
                            u_as_b_e[var36] = (short)(var3 + 4096 + var35);
                            var28[u_i_aC] = 0;
                            var29[u_i_aC] = var36;
                            var30[u_i_aC] = u_as_b_e[var36] & 2047;
                            u_i_aC++;
                        }

                        u_ai_e_e = new int[u_i_aC];
                        u_ai_A = new int[u_i_aC];
                        u_ai_B = new int[u_i_aC];

                        for (int var37 = 0; var37 < u_i_aC; var37++) {
                            u_ai_e_e[var37] = var28[var37];
                            u_ai_A[var37] = var29[var37];
                            u_ai_B[var37] = var30[var37];
                        }

                        u_ab_c_e = var33;
                        u_as_a_e = var34;
                        u_ab_j_e = null;
                        u_as_c_e = null;
                        u_as_d_e = null;
                    }

                    u_ab_d_e = new byte[u_i_r_e];

                    for (int var38 = 0; var38 < u_i_r_e; var38++) {
                        u_ab_d_e[var38] = (byte)UCls_b.um_a_1();
                    }

                    u_aaimage_a_e = new Image[var11 + 6][];
                    u_aab_a_e = new byte[var11 + 6][];
                    (u_ai_J = new int[4])[0] = 280;
                    u_ai_J[1] = 280;
                    u_ai_J[2] = 260;
                    u_ai_J[3] = 250;
                    (u_ai_K = new int[4])[0] = 128;
                    u_ai_K[1] = 128;
                    u_ai_K[2] = 120;
                    u_ai_K[3] = 115;
                    (u_ai_L = new int[4])[0] = 0;
                    u_ai_L[1] = 0;
                    u_ai_L[2] = 10;
                    u_ai_L[3] = 20;
                    UCls_b.um_b_71();
                } catch (Exception var39) {
                }
            case 4:
            case 6:
            case 7:
            case 9:
            case 13:
            case 17:
            case 18:
            case 20:
            case 22:
            case 25:
            default:
                break;
            case 5:
                UCls_b.um_a_36("/4");
                u_oa_a_e = um_a_28(u_ai_x[0], true);
                UCls_b.um_b_71();
                break;
            case 8:
                um_a_55(false);
                break;
            case 10:
                boolean var40 = false;
//#if DEV_S40V2AN6101
                u_az_c[12] = true;
//#else
                u_az_c[11] = true;
//#endif
                break;
            case 11:
                u_oc_a = new UCls_c(0);
                u_i_aI = um_a_25(u_aai_d[u_ab_g_e[0]][0], u_oc_a);
                u_oc_a.u_i_j_c = u_i_r_e - 1;
                u_oc_a.u_i_m_c = 1023;
                u_oc_a.u_i_p = 0;
                u_oc_a.u_i_k_c = u_oc_a.u_i_j_c;
                u_oc_a.u_i_n_c = u_oc_a.u_i_m_c;
                u_oc_a.u_i_q = u_oc_a.u_i_p;
                u_oc_a.u_i_f_c = 0;
                UCls_c.u_i_w = 1;
                u_oc_a.u_z_a = true;
                UCls_c.u_i_x = -1;
                int var41 = u_i_aI;
                u_az_c[var41] = true;
                if (u_z_p) {
                    int var42 = 0;
                    u_ai_W = new int[3];
                    var42 = 15 & ~(1 << u_ab_g_e[0]);
                    var41 = UCls_b.um_a_12(0, 4);
                    int var43 = 0;

                    for (int var44 = 0; var44 < 3; var44++) {
                        if ((1 << var41 & var42) != 0) {
                            u_ai_W[var44] = var41;
                            var42 &= ~(1 << var41);
                        } else {
                            var41 = UCls_b.um_a_12(0, 4);
                            var44--;
                        }

                        if (++var43 >= 64) {
                            break;
                        }
                    }

                    if (var43 >= 64) {
                        for (int var45 = 0; var45 < 3; var45++) {
                            if (var45 >= u_ab_g_e[0]) {
                                u_ai_W[var45] = var45 + 1;
                            } else {
                                u_ai_W[var45] = var45;
                            }
                        }
                    }

                    for (int var46 = 0; var46 < 3; var46++) {
                        var41 = var42 = u_ai_W[var46];
                        u_az_c[var41] = true;
                        u_ai_W[var46] = var42;
                    }

                    (u_oc_b = new UCls_c(1)).um_a_32(u_oc_a);
                    u_oc_b.u_as_a_c[5] = (short)(u_oc_b.u_as_a_c[5] >> 1);
                }

                u_i_aJ = 0;
                UCls_b.um_a_36("/8");
                break;
            case 12:
                if (u_az_c[u_i_aJ]) {
                    um_b_74(u_i_aJ);
                }

//#if DEV_S40V2AN6101
                if (++u_i_aJ >= 13) {
//#else
                if (++u_i_aJ >= 12) {
//#endif
                    u_i_aJ = 0;
                    UCls_b.um_b_71();
                } else {
                    u_b_b_e--;
                }
                break;
            case 14:
                UCls_c.u_oa_a = u_aoa_a[u_i_aI];
                break;
            case 15:
                if (u_z_p) {
                    int var47;
                    if ((var47 = UCls_b.um_a_12(0, u_oc_a.u_i_c_c)) == 0) {
                        var47 = (var47 + 1) % u_oc_a.u_i_c_c;
                    }

                    UCls_a var48 = u_aoa_a[u_i_aI];
                    u_aoa_a[u_i_aI].um_b_74(var47);
                    var48.um_a_17(var47, 0, -1, -1);

                    for (int var49 = 0; var49 < 3; var49++) {
                        um_a_17(0 + (var49 << 1), u_ai_W[var49], 2, 3);
                        um_a_17(1 + (var49 << 1), u_ai_W[var49], 3, 3);
                        u_aoa_a[u_ai_W[var49]].um_a_2();
                    }
                }
                break;
            case 16:
                UCls_a var50;
                (var50 = u_aoa_a[u_i_aI]).u_i_b = 0;
                var50.um_a_17(0, 0, -1, -1);
                var50.um_a_2();
                break;
            case 19:
                um_a_55(true);
                break;
            case 21:
                u_i_f_e = 4096;
                break;
            case 23:
                UCls_b.um_f_107();
                break;
            case 24:
                um_i_113();
                u_az_c = null;
                break;
            case 26:
                return false;
        }

        return true;
    }

    private static void um_e_104() {
        u_ai_x = null;
//#if DEV_S40V2AN6101
        UCls_b.um_d_100();
//#else
//#endif
        UCls_b.um_e_104();
//#if DEV_S40V2AN6101
        UCls_b.um_d_100();
//#else
//#endif
        UCls_b.um_e_104();
        UCls_b.um_f_108(1);
        UCls_b.um_f_108(2);
        UCls_b.um_f_108(3);
        UCls_b.um_f_108(5 + u_i_F_e);
        UCls_b.um_f_108(8);
        UCls_b.um_f_108(9);
        UCls_b.um_f_108(10);
        UCls_b.um_f_108(11);
        UCls_b.um_f_108(12);
        u_ai_f_e = null;
        u_ai_g_e = null;
        u_ai_h_e = null;
        u_ai_i_e = null;
        u_ai_j_e = null;
        u_ai_k_e = null;
        u_ai_l = null;
        u_ai_m = null;
        u_ai_C = null;
        u_ai_D = null;
        u_ai_E = null;
        u_ai_F = null;
        u_as_e_e = null;
        if (u_aaoc_a != null) {
            for (int var0 = 0; var0 < u_aaoc_a.length; var0++) {
                u_aaoc_a[var0] = null;
            }

            u_aaoc_a = null;
        }

        u_ai_G = null;
        u_ai_H = null;
        u_ai_I = null;
        u_oa_a_e = null;
        u_ai_b_e = null;
        u_ai_c_e = null;
        u_ab_b_e = null;
        u_ai_z = null;
        u_ai_d_e = null;
        if (u_aas_e != null) {
            for (int var1 = 0; var1 < u_aas_e.length; var1++) {
                u_aas_e[var1] = null;
            }

            u_aas_e = null;
        }

        if (u_aas_b != null) {
            for (int var2 = 0; var2 < u_aas_b.length; var2++) {
                u_aas_b[var2] = null;
            }

            u_aas_b = null;
        }

        u_ab_c_e = null;
        u_as_a_e = null;
        u_as_b_e = null;
        u_ab_d_e = null;
        u_ab_h_e = null;
        u_aas_a = null;
        if (u_aaas_a != null) {
            for (int var3 = 0; var3 < u_aaas_a.length; var3++) {
                if (u_aaas_a[var3] != null) {
                    for (int var4 = 0; var4 < u_aaas_a[var3].length; var4++) {
                        u_aaas_a[var3][var4] = null;
                    }

                    u_aaas_a[var3] = null;
                }
            }

            u_aaas_a = null;
        }

        u_ai_J = null;
        u_ai_K = null;
        u_ai_L = null;
        UCls_c.u_oa_a = null;
        if (u_oc_a != null) {
            u_oc_a.um_f_107();
            u_oc_a = null;
        }

        if (u_z_p && u_oc_b != null) {
            u_oc_b.um_f_107();
            u_oc_b = null;
        }

        if (UCls_c.u_aai_a_c != null) {
            for (int var5 = 0; var5 < UCls_c.u_aai_a_c.length; var5++) {
                UCls_c.u_aai_a_c[var5] = null;
            }

            UCls_c.u_aai_a_c = null;
        }

        if (u_aab_a_e != null) {
            for (int var6 = 0; var6 < u_aab_a_e.length; var6++) {
                u_aab_a_e[var6] = null;
            }

            u_aab_a_e = null;
        }

        if (u_aaimage_a_e != null) {
            for (int var7 = 0; var7 < u_aaimage_a_e.length; var7++) {
                u_aaimage_a_e[var7] = null;
            }

            u_aaimage_a_e = null;
        }

        u_image_d = null;
        u_graphics_e = null;
        UCls_b.um_c_89();

//#if DEV_S40V2AN6101
        for (int var8 = 0; var8 < 13; var8++) {
//#else
        for (int var8 = 0; var8 < 12; var8++) {
//#endif
            int var9 = var8;
            u_aoa_a[var9] = null;
        }

        u_ai_y = null;
        u_ab_i_e = null;
        u_aai_e = null;
        UCls_c.u_ab_a_c = null;
        UCls_c.u_ab_b_c = null;
    }

    static void um_a_13(int var0, int var1) {
        if (u_i_aR <= 0 || u_i_aS <= var1) {
            u_i_aS = var1;
            u_i_aR = var0;
        }
    }

    private static void um_f_107() {
        u_graphics_a.translate(0, 0);
    }

    static void um_b_71() {
//#if DEV_S40V2AN6101
        um_c_92(20, 112);
//#else
        um_c_92(20, 80);
//#endif
    }

    private static void um_c_92(int var0, int var1) {
        if (u_i_a_e < 47) {
            u_graphics_a.setClip(0, var0, 128, var1);
        }
    }

    private static void um_g_109() {
//#if DEV_S40V2AN6101
        u_graphics_a.setClip(0, 0, 128, 160);
//#else
        u_graphics_a.setClip(0, 0, 128, 128);
//#endif
        um_f_107();
//#if DEV_S40V2AN6101
        um_c_92(0, 160);
//#else
        um_c_92(0, 128);
//#endif
        if (u_z_b_e) {
            u_graphics_a.setColor(0);
            um_b_78(0, 0, 128, 20);
//#if DEV_S40V2AN6101
            um_b_78(0, 132, 128, 28);
//#else
            um_b_78(0, 100, 128, 28);
//#endif
        } else {
            if (u_z_a_e) {
                u_graphics_a.setColor(u_i_ar);
                um_b_78(0, 0, 128, 20);
                u_graphics_a.setColor(u_i_ax);
//#if DEV_S40V2AN6101
                um_b_78(0, 132, 128, 28);
//#else
                um_b_78(0, 100, 128, 28);
//#endif
                u_graphics_a.setColor(16711680);
                int var0 = 9;

                for (int var1 = 0; var0 > 0; var1++) {
//#if DEV_S40V2AN6101
                    u_graphics_a.drawLine(var1 + 2, var1 + 153, var1 + 2 + var0, var1 + 153);
//#else
                    u_graphics_a.drawLine(var1 + 2, var1 + 121, var1 + 2 + var0, var1 + 121);
//#endif
                    var0 -= 2;
                }

                if (u_i_u_e > 1) {
                    u_graphics_a.setColor(16777215);
                    u_aoa_b[0].um_a_39("\\0" + UCls_b.um_a_6(31) + " \\1" + Math.min(Math.max(u_oc_a.u_i_p, 1), u_i_u_e) + "\\0/" + u_i_u_e, -1, -1);
                    var0 = UCls_a.u_i_c;
                    u_graphics_a.drawRect(128 - var0 - 6, 1, var0 + 4, 12);
                    u_graphics_a.setColor(3372987);
                    u_graphics_a.fillRect(128 - var0 - 5, 2, var0 + 3, 11);
                    u_aoa_b[0]
                        .um_b_84(
                            u_graphics_a,
                            "\\0" + UCls_b.um_a_6(31) + " \\1" + Math.min(Math.max(u_oc_a.u_i_p, 1), u_i_u_e) + "\\0/" + u_i_u_e,
                            128 - var0 - 3,
                            4,
                            0
                        );
                }

                if (u_i_c_e != 6 && 47 == u_i_a_e) {
                    boolean var2 = false;
                    Image var3;
                    int var4 = (var3 = u_aaimage_a_e[6][0]).getHeight() + 2;
                    u_graphics_a.drawRect(5, var4 + 2, 45, 3);
                    if (u_i_ar == -15593946) {
                        u_graphics_a.setColor(16777215);
                    } else {
                        u_graphics_a.setColor(0);
                    }

                    u_graphics_a.setColor(8323072);
                    u_graphics_a.fillRect(6, var4 + 1 + 2, Math.min(u_oc_a.u_i_z, 10) * 44 / 10, 2);
                    u_directGraphics_a.drawImage(var3, 5, var4 - 10, 0, 0);
                    u_aoa_b[0].um_b_74(1);
                    u_aoa_b[0].um_b_84(u_graphics_a, "X" + u_oc_a.u_i_z, 20, var3.getHeight() - 5, 0);
                } else if (47 == u_i_a_e) {
                    boolean var5 = false;
                    boolean var6 = false;
                    int[] var7 = new int[]{0, 16777215, 9274248};
                    u_graphics_a.setColor(var7[0]);
                    u_graphics_a.drawRect(93, 1, 30, 15);
                    u_graphics_a.setColor(var7[1]);
                    u_graphics_a.drawRect(94, 2, 28, 13);
                    u_graphics_a.setColor(var7[2]);
                    u_graphics_a.fillRect(95, 3, 27, 12);
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + UCls_b.um_a_6(40), 10, 4, 0);
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\1" + u_oc_a.u_i_z + "\\0/" + u_ai_P[u_i_F_e], 97, 4, 0);
                }

                if (u_i_c_e == 2 && 47 == u_i_a_e) {
                    int[] var8 = new int[]{14447389, 16249800, 14734655};
                    boolean var9 = false;
                    boolean var10 = false;
                    boolean var11 = false;
                    u_aoa_b[0].um_b_74(0);

                    for (int var12 = 0; var12 < var8.length; var12++) {
                        u_graphics_a.setColor(16777215);
                        u_graphics_a.fillRect(98, 1 + var12 * 6, 5, 5);
                        u_graphics_a.setColor(var8[var12]);
                        u_graphics_a.fillRect(99, 1 + var12 * 6 + 1, 3, 3);
                        u_aoa_b[0].um_b_84(u_graphics_a, "" + u_ai_O[var12], 104, 1 + var12 * 6 - 1, 20);
                    }
                }

                if (u_i_u_e > 1) {
//#if DEV_S40V2AN6101
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\1" + UCls_b.um_a_6(67 + u_i_t_e), 119, 143, 17);
//#else
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\1" + UCls_b.um_a_6(67 + u_i_t_e), 119, 111, 17);
//#endif
                }
            }

            if ((u_i_c_e == 1 || u_i_c_e == 7) && 47 == u_i_a_e) {
                if (u_i_c_e == 7) {
                    boolean var13 = false;
                    int[] var14 = new int[]{65280, 15319596, 16711680};
                    int var15 = 0;
                    long var16 = um_a_1() / 1000L;

                    while (var15 < u_ai_U.length - 1) {
                        if (var16 < u_ai_U[var15 + 1]) {
                            u_i_w_e = var15 % 3;
                            if (u_i_aQ != u_i_w_e) {
                                u_i_aQ = u_i_w_e;
                                var13 = true;
                            }
                            break;
                        }

                        u_i_w_e = 0;
                        var15++;
                    }

                    if (u_i_w_e == 2 && var13) {
                        u_z_d_e = false;
                    } else {
                        u_z_d_e = true;
                    }

                    if (var13 || u_z_a_e) {
                        u_graphics_a.setColor(0);
                        u_graphics_a.drawRect(64, 1, 10, 10);
                        u_graphics_a.setColor(var14[u_i_w_e]);
                        u_graphics_a.fillRect(65, 2, 9, 9);
                    }
                }

                if (u_z_a_e) {
                    UCls_a var17 = u_aoa_b[0];
                    Graphics var18 = u_graphics_a;
                    StringBuffer var19 = new StringBuffer().append("\\1");
                    boolean var20 = false;
//#if DEV_S40V2AN6101
                    var17.um_b_84(var18, var19.append(UCls_b.um_a_6(41)).append("\\0").toString(), 60, 137, 24);
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + UCls_b.um_a_6(42), 60, 150, 24);
//#else
                    var17.um_b_84(var18, var19.append(UCls_b.um_a_6(41)).append("\\0").toString(), 60, 105, 24);
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + UCls_b.um_a_6(42), 60, 118, 24);
//#endif
                }

                int var21 = u_graphics_a.getClipX();
                int var22 = u_graphics_a.getClipY();
                int var23 = u_graphics_a.getClipWidth();
                int var24 = u_graphics_a.getClipHeight();
//#if DEV_S40V2AN6101
                u_graphics_a.setClip(60, 133, 64, 28);
//#else
                u_graphics_a.setClip(60, 101, 64, 28);
//#endif
                u_graphics_a.setColor(u_i_ax);
//#if DEV_S40V2AN6101
                u_graphics_a.fillRect(60, 133, 64, 28);
//#else
                u_graphics_a.fillRect(60, 101, 64, 28);
//#endif
                if (u_i_c_e == 7) {
//#if DEV_S40V2AN6101
                    um_a_21(u_ai_R[u_i_F_e] == 0 ? u_ai_a_e[20] + u_i_B_e : u_ai_R[u_i_F_e], 0, 110, 135, 24, false, u_i_ax);
//#else
                    um_a_21(u_ai_R[u_i_F_e] == 0 ? u_ai_a_e[20] + u_i_B_e : u_ai_R[u_i_F_e], 0, 110, 103, 24, false, u_i_ax);
//#endif
                } else {
//#if DEV_S40V2AN6101
                    um_a_21(u_i_c_e == 1 ? (u_ai_Q[u_i_F_e] == 0 ? u_ai_a_e[20] : u_ai_Q[u_i_F_e]) : u_ai_R[u_i_F_e], 0, 110, 137, 24, false, u_i_ax);
//#else
                    um_a_21(u_i_c_e == 1 ? (u_ai_Q[u_i_F_e] == 0 ? u_ai_a_e[20] : u_ai_Q[u_i_F_e]) : u_ai_R[u_i_F_e], 0, 110, 105, 24, false, u_i_ax);
//#endif
                }

//#if DEV_S40V2AN6101
                um_a_21(u_ai_a_e[20] + u_i_B_e, 0, 110, 150, 24, false, u_i_ax);
//#else
                um_a_21(u_ai_a_e[20] + u_i_B_e, 0, 110, 118, 24, false, u_i_ax);
//#endif
                u_graphics_a.setClip(var21, var22, var23, var24);
            }

            if ((u_i_c_e == 2 || u_i_c_e == 8) && 47 == u_i_a_e) {
                if (u_z_a_e) {
                    u_aoa_b[0].um_b_74(1);
                    UCls_a var25 = u_aoa_b[0];
                    boolean var26 = false;
//#if DEV_S40V2AN6101
                    var25.um_b_84(u_graphics_a, UCls_b.um_a_6(43), 67, 135, 24);
//#else
                    var25.um_b_84(u_graphics_a, UCls_b.um_a_6(43), 67, 103, 24);
//#endif
                }

                int var27 = u_graphics_b.getClipX();
                int var28 = u_graphics_b.getClipY();
                int var29 = u_graphics_b.getClipWidth();
                int var30 = u_graphics_b.getClipHeight();
//#if DEV_S40V2AN6101
                u_graphics_a.setClip(68, 135, 50, 7);
//#else
                u_graphics_a.setClip(68, 103, 50, 7);
//#endif
                u_graphics_a.setColor(u_i_ax);
//#if DEV_S40V2AN6101
                u_graphics_a.fillRect(68, 135, 50, 7);
//#else
                u_graphics_a.fillRect(68, 103, 50, 7);
//#endif
                if (u_i_c_e == 8) {
//#if DEV_S40V2AN6101
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + u_ai_S[0], 68, 135, 20);
//#else
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + u_ai_S[0], 68, 103, 20);
//#endif
                } else {
//#if DEV_S40V2AN6101
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + u_i_E_e / 3, 68, 135, 20);
//#else
                    u_aoa_b[0].um_b_84(u_graphics_a, "\\0" + u_i_E_e / 3, 68, 103, 20);
//#endif
                }

                u_graphics_a.setClip(var27, var28, var29, var30);
            }

//#if DEV_S40V2AN6101
            u_graphics_a.setClip(0, 20, 128, 112);
//#else
            u_graphics_a.setClip(0, 20, 128, 80);
//#endif
            if (u_i_g_e != 0) {
                u_graphics_a.setColor(u_i_ar);
            }

            if (u_i_ad_e > 0) {
                u_i_ad_e = u_i_ad_e - u_i_b_e;
//#if DEV_S40V2AN6101
                u_graphics_a.setClip(0, 0, 128, 160);
                u_graphics_a.drawImage(u_image_d, 14, 37, 0);
//#else
                u_graphics_a.setClip(0, 0, 128, 128);
                u_graphics_a.drawImage(u_image_d, 14, 21, 0);
//#endif
            }

//#if DEV_S40V2AN6101
            u_graphics_a.setClip(0, 20, 128, 140);
//#else
            u_graphics_a.setClip(0, 20, 128, 108);
//#endif
            if ((u_oc_a.u_b_a <= 0 || u_oc_a.u_b_b >= 4) && u_oc_a.u_b_b != 2) {
                if (u_oc_a.u_b_e == 1) {
                    u_graphics_a.setColor(u_i_ax);
//#if DEV_S40V2AN6101
                    u_graphics_a.fillRect(6, 124, 29, 27);
//#else
                    u_graphics_a.fillRect(6, 92, 29, 27);
//#endif
                    u_oc_a.u_b_e = 0;
                }
            } else {
                u_oc_a.u_b_c = (byte)(u_oc_a.u_b_a > 0 ? 0 + u_i_K_e % 7 : u_oc_a.u_b_c);
                if (u_oc_a.u_b_c == 6) {
                    u_oc_a.u_b_c = (byte)(u_oc_a.u_b_c + (byte)u_i_G_e);
                }

//#if DEV_S40V2AN6101
                u_aoa_a[9].um_b_83(u_graphics_a, 12, 10, 130, 0);
//#else
                u_aoa_a[9].um_b_83(u_graphics_a, 12, 10, 98, 0);
//#endif
                if (u_oc_a.u_b_b == 2) {
                    u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
                    u_graphics_a.drawRect(6, 124, 27, 25);
                    u_graphics_a.drawRect(7, 125, 25, 23);
//#else
                    u_graphics_a.drawRect(6, 92, 27, 25);
                    u_graphics_a.drawRect(7, 93, 25, 23);
//#endif
                }

//#if DEV_S40V2AN6101
                u_aoa_a[9].um_b_83(u_graphics_a, u_oc_a.u_b_c, 10, 130, 0);
//#else
                u_aoa_a[9].um_b_83(u_graphics_a, u_oc_a.u_b_c, 10, 98, 0);
//#endif
            }
        }
    }

    private static int um_a_16(int var0, int var1, int var2, int var3) {
        int var4;
        if (var0 == 6) {
//#if DEV_S40V2AN6101
            var4 = 15 * (var0 + 1) - 4;
//#else
            var4 = 12 * (var0 + 1) - 4;
//#endif
        } else if (var0 >= 7) {
            var4 = 19 * (var0 - 1) - 4;
        } else {
            var4 = 19 * (var0 + 1) - 4;
        }

//#if DEV_S40V2AN6101
        var0 = (160 - var4) / 2;
//#else
        var0 = (128 - var4) / 2;
//#endif
        var4++;
        u_graphics_a.setColor(2171169);
        u_graphics_a.drawRect(3, var0, 122, var4);
        u_graphics_a.drawRect(4, var0 + 1, 120, var4 - 2);
//#if DEV_S40V2AN6101
        u_graphics_a.fillRect(5, var0 + 2, 120, 6);
//#else
        u_graphics_a.fillRect(5, var0 + 2, 120, 5);
//#endif
        u_graphics_a.setColor(6293504);
//#if DEV_S40V2AN6101
        u_graphics_a.drawLine(5, var0 + 6 + 2, 123, var0 + 6 + 2);
//#else
        u_graphics_a.drawLine(5, var0 + 6 + 1, 123, var0 + 6 + 1);
//#endif
        u_graphics_a.setColor(10489864);
//#if DEV_S40V2AN6101
        u_graphics_a.drawLine(5, var0 + 7 + 2, 123, var0 + 7 + 2);
//#else
        u_graphics_a.drawLine(5, var0 + 7 + 1, 123, var0 + 7 + 1);
//#endif
        u_graphics_a.setColor(14155776);
//#if DEV_S40V2AN6101
        u_graphics_a.drawLine(5, var0 + 8 + 2, 123, var0 + 8 + 2);
//#else
        u_graphics_a.drawLine(5, var0 + 8 + 1, 123, var0 + 8 + 1);
//#endif
        u_graphics_a.setColor(var1);
//#if DEV_S40V2AN6101
        u_graphics_a.fillRect(5, var0 + 11 + 5, 119, var4 - 12 - 5);
//#else
        u_graphics_a.fillRect(5, var0 + 11 + 2, 119, var4 - 12 - 2);
//#endif
        u_graphics_a.setColor(16252928);
//#if DEV_S40V2AN6101
        u_graphics_a.fillRect(5, var0 + 8 + 2 + 1, 119, 5);
//#else
        u_graphics_a.fillRect(5, var0 + 8 + 1, 119, 5);
//#endif
        var1 = var2;
        var2 = var3;
        var3 = var1;
        u_graphics_a.setColor(16580608);
        u_aoa_b[0].um_b_74(0);
        if (var3 >= 0) {
            u_aoa_b[0].um_a_39(UCls_b.um_a_6(var3), -1, -1);
//#if DEV_S40V2AN6101
            u_graphics_a.fillRect(128 - UCls_a.u_i_c - 3, 151, UCls_a.u_i_c + 3, 18);
            um_c_94(var3, 126, 159, 40);
//#else
            u_graphics_a.fillRect(128 - UCls_a.u_i_c - 3, 119, UCls_a.u_i_c + 3, 18);
            um_c_94(var3, 126, 127, 40);
//#endif
        }

        if (var2 >= 0) {
            u_aoa_b[0].um_a_39(UCls_b.um_a_6(var2), -1, -1);
//#if DEV_S40V2AN6101
            u_graphics_a.fillRect(0, 151, UCls_a.u_i_c + 3, 9);
            um_c_94(var2, 2, 159, 36);
//#else
            u_graphics_a.fillRect(0, 119, UCls_a.u_i_c + 3, 9);
            um_c_94(var2, 2, 127, 36);
//#endif
        }

        return var0;
    }

    private static void um_b_77(int var0, int var1, int var2) {
        u_graphics_a.setColor(var2);
        u_graphics_a.fillRect(5, var0 + var1 * 19 - 2, 119, 17);
        u_aoa_c[0].um_a_49(u_graphics_a, 1, 0, 5, var0 + var1 * 19 + 6);
    }

    private static void um_c_90(int var0) {
        u_oc_a.um_d_101(var0);
        u_oc_a.um_f_108(var0);
        if (u_z_p) {
            u_oc_b.um_c_90(var0);
            u_oc_b.um_f_108(var0);
        }

        u_oc_a.um_b_71();
        if (u_z_p && u_oc_b.u_z_a) {
            u_oc_b.um_b_71();
            u_oc_b.um_a_3();
        }

        label149: {
            if (u_z_p) {
                if (u_z_b_e) {
                    break label149;
                }

                if (u_i_c_e == 0 || u_i_c_e == 3 || u_i_c_e == 5 || u_i_c_e == 8) {
                    u_i_t_e = UCls_c.u_aai_a_c[u_oc_b.u_i_b_c][2];
                    if (u_oc_b.u_z_a && u_oc_b.um_a_31(u_oc_a) > 0) {
                        u_i_t_e++;
                    }
                    break label149;
                }

                if (u_i_c_e != 1) {
                    if (u_i_c_e == 2) {
                        int var1 = u_i_v_e + u_ai_a_e[19];

                        for (int var2 = u_ai_v.length - 1; var2 >= 0; var2--) {
                            if (var1 > u_ai_v[var2]) {
                                u_i_t_e = u_ai_v.length - 1 - var2;
                                break label149;
                            }
                        }
                    }
                    break label149;
                }

                int var3 = u_ai_a_e[20];
                boolean var4 = false;
                if (var3 >= u_ai_v[0]) {
                    u_i_t_e = u_ai_v.length;
                    break label149;
                }
            }

            u_i_t_e = 0;
        }

        if (u_i_ab_e != u_i_t_e) {
            u_i_g_e |= 16;
            u_i_ab_e = u_i_t_e;
            u_z_a_e = true;
        }

//#if DEV_S40V2AN6101
        u_i_m_e = 65 + (u_i_aq >> 1);
//#else
        u_i_m_e = 32 + (u_i_aq >> 1);
//#endif
        if (Math.abs(u_i_am_e = u_i_am_e + (Math.min(Math.max(var0, 0), 4096) * ((-u_oc_a.u_i_i_c >> 4) - u_i_am_e) >> 12)) > 150) {
            u_i_am_e = (u_i_am_e >= 0 ? 1 : -1) * 150;
        }

        u_i_an_e = u_i_an_e + (Math.min(Math.max(var0 * 5, 0), 4096) * (u_oc_a.u_i_o - u_i_an_e) >> 12);
        u_i_aj_e = u_oc_a.u_i_j_c;
        if ((u_i_ak_e = u_oc_a.u_i_m_c - (640 + u_i_ah_e)) < 0) {
            u_i_ak_e += 1024;
            if (--u_i_aj_e < 0) {
                u_i_aj_e = u_i_aj_e + u_i_r_e;
            }

            u_i_i_e = -(u_ai_b_e[u_oc_a.u_i_j_c] * u_oc_a.u_i_m_c) >> 10;
            u_i_al_e = (u_i_al_e = (u_i_al_e = u_oc_a.u_i_l_c) - (UCls_b.um_b_73(512 - u_i_i_e) << 10 >> 12))
                - (UCls_b.um_b_73(512 - (u_i_i_e + u_ai_b_e[u_oc_a.u_i_j_c])) * u_oc_a.u_i_m_c >> 12);
        } else {
            u_i_i_e = u_ai_b_e[u_oc_a.u_i_j_c] * (1024 - u_oc_a.u_i_m_c) >> 10;
            u_i_al_e = u_oc_a.u_i_l_c - (UCls_b.um_b_73(512 - u_i_i_e) * u_oc_a.u_i_m_c >> 12);
        }

        u_i_al_e = u_i_al_e + u_i_am_e;
        u_i_ai_e = u_i_ai_e + (Math.min(Math.max(var0 * 3, 0), 4096) * (u_ai_c_e[u_i_aj_e] - u_i_ai_e) >> 12);
        if ((u_i_ap_e = u_i_ao_e + u_ai_H[u_ai_H.length - 1] - 70) <= 20) {
            u_i_ap_e = 21;
        }

        if ((u_i_C_e += 3) >= 1000) {
            u_oc_a.u_ai_a_c[1] = u_oc_a.u_ai_a_c[2] * 120 / 100;
            u_i_C_e = 1000;
            if (u_i_c_e != 0 && u_i_c_e != 5 && u_i_c_e != 7 && u_i_c_e != 2 && u_i_c_e != 1 && !UCls_c.u_z_b) {
                UCls_c.u_z_b = true;
                um_c_89();
            }
        } else {
            if (u_i_C_e < 0) {
                u_i_C_e = 0;
            }

            u_oc_a.u_ai_a_c[1] = u_oc_a.u_ai_a_c[2];
            if (u_i_c_e != 2 && u_i_c_e != 1 && UCls_c.u_z_b) {
                UCls_c.um_a_2();
            }
        }

        if (u_i_c_e == 8 && !u_z_b_e) {
            u_ai_S[0] = u_ai_S[0] + u_i_t_e + 2 + (u_i_t_e > 0 ? 1 : 0);
            u_ai_S[1] = u_ai_S[1] + (u_i_t_e < 1 ? 2 : 1);
            u_ai_S[2] = u_ai_S[2] + (u_i_t_e < 2 ? 3 : 2);
            u_ai_S[3] = u_ai_S[3] + (u_i_t_e < 3 ? 4 : 3);
        }
    }

    private static void um_h_111() {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = u_i_aj_e;
        int var5 = u_i_i_e;
        int var6 = u_ai_c_e[var4] - u_i_ai_e;
        int var7 = -u_i_al_e;
        int var8 = -u_i_ak_e;
        int var9 = -u_i_ag_e;
        int var10 = u_oc_a.u_i_m_c * UCls_b.um_b_73(512 - (u_ai_c_e[u_oc_a.u_i_j_c] - u_i_ai_e)) >> 12;
        if (u_oc_a.u_i_j_c != u_i_aj_e) {
            var10 += UCls_b.um_b_73(512 - (u_ai_c_e[u_i_aj_e] - u_i_ai_e)) << 10 >> 12;
        }

        var9 -= var10 + u_i_an_e;
        var0 = u_i_n_e << 1;

        int var11;
        for (var11 = 0; var11 < 8; var11++) {
            u_as_e_e[var11] = 0;
            var2 = -UCls_b.um_b_73(512 - var5);
            u_ai_m[var11] = var5;
            var10 = UCls_b.um_b_73(var5) * UCls_b.um_b_73(var6) >> 12;
            int var12 = UCls_b.um_b_73(512 - var6);
            u_ai_f_e[var11] = var4;
            u_ai_g_e[var11] = var7;
            u_ai_h_e[var11] = var8;
            u_ai_i_e[var11] = var9;
            u_ai_j_e[var11] = var2;
            u_ai_k_e[var11] = var10;
            u_ai_l[var11] = var12;
            int var13 = var7 - u_i_n_e;
            int var14 = var8;
            int var15 = var9;
            var7 += var2 << 10 >> 12;
            var8 += var10 << 10 >> 12;
            var9 += var12 << 10 >> 12;
            var1 = var7 - u_i_n_e;
            var2 = var8;
            var3 = var9;
            u_ai_I[var11] = 0;
            u_ai_C[var11] = 0;
            if (var2 >= 500) {
                if (var14 < 500) {
                    var13 += (var1 - var13) * (500 - var14) / (var2 - var14);
                    var15 += (var3 - var15) * (500 - var14) / (var2 - var14);
                    var14 = 500;
                }

                int var16 = (u_i_h_e << 12) / var14;
                var14 = u_i_m_e - (var15 * var16 >> 12);
                var12 = 64 + (var13 * var16 >> 12);
                var15 = var0 * var16 >> 12;
                var14 = var14 + 1 & -2;
                if (var15 < -150) {
                    var12 += var15 - -150 >> 1;
                    var15 = -150;
                } else if (var15 > 800) {
                    int var17 = var15 - 800;
                    var12 += (var17 >> 1) + var17 * u_i_al_e / (u_i_n_e << 1);
                    var15 = 800;
                }

                u_ai_G[var11] = var12;
                u_ai_H[var11] = var14;
                u_ai_I[var11] = var15;
                u_ai_C[var11] = var16;
            }

            if (++var4 >= u_i_r_e) {
                var4 = 0;
            }

            var5 += u_ai_b_e[var4];
            var6 = u_ai_c_e[var4] - u_i_ai_e;
        }

        if (var2 != 0) {
            int var18 = (u_i_h_e << 12) / var2;
            int var19 = u_i_m_e - (var3 * var18 >> 12);
            int var20 = 64 + (var1 * var18 >> 12);
            int var21 = var0 * var18 >> 12;
            var19 = var19 + 1 & -2;
            u_ai_g_e[var11] = var7;
            u_ai_h_e[var11] = var8;
            u_ai_i_e[var11] = var9;
            if (var21 < -150) {
                var20 += var21 - -150 >> 1;
                var21 = -150;
            }

            u_ai_G[var11] = var20;
            u_ai_H[var11] = var19;
            u_ai_I[var11] = var21;
            u_ai_C[var11] = var18;
        } else {
            u_ai_I[var11] = 0;
        }

        if (u_ai_F[8] > 0 || u_z_a_e) {
            var11 = u_oa_a_e.um_b_73(0);
            u_oa_a_e.um_a_5(0);
            int var22;
            if ((var22 = u_i_ap_e + var11) > u_i_aE) {
                var11 = u_i_aE - u_i_ap_e;
                var22 = u_i_aE;
            }

            if (u_i_ap_e > 20) {
                u_graphics_a.setColor(u_i_ar);
                u_graphics_a.fillRect(0, 20, 128, Math.min(u_i_ap_e, u_i_aE) - 20);
            }

            u_graphics_a.setColor(u_i_as);
            if (var11 > 0) {
                u_graphics_a.setClip(0, u_i_ap_e, 128, var11);
                u_oa_a_e.um_b_83(u_graphics_a, 0, 64, u_i_ap_e, 0);
//#if DEV_S40V2AN6101
                u_graphics_a.setClip(0, 20, 128, 112);
//#else
                u_graphics_a.setClip(0, 20, 128, 80);
//#endif
            }

            if (var22 < u_i_aE) {
                u_graphics_a.setColor(u_i_au);
                u_graphics_a.fillRect(0, var22, 128, u_i_aE - var22);
            }
        }

        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        boolean var29 = false;
        boolean var30 = false;
        int var31 = 0;
        var25 = 0;
        var26 = 0;
        var27 = 0;
        var28 = 0;
        var29 = false;
        var30 = false;
        var31 = 0;
        var6 = u_i_aj_e;
//#if DEV_S40V2AN6101
        u_i_aE = 132;
        var11 = 132;
//#else
        u_i_aE = 100;
        var11 = 100;
//#endif
        int var32 = 0;
        var4 = 128;
        var5 = 128;
        u_graphics_a.setColor(16711680);

        for (int var33 = 0; var33 < 8; var33++) {
            boolean var34 = false;
            boolean var35 = false;
            if (u_ai_I[var33] == 0) {
                if (++var6 >= u_i_r_e) {
                    var6 = 0;
                }
            } else {
                u_ai_D[var33] = var11;
                u_ai_E[var33] = var32;
                u_ai_F[var33] = var4;
                var7 = u_ai_G[var33];
                var8 = u_ai_H[var33];
                var9 = u_ai_I[var33];
                var2 = u_ai_G[var33 + 1];
                var10 = u_ai_H[var33 + 1];
                int var36 = u_ai_I[var33 + 1];
                var23 = u_ab_b_e[var6] >> 2 & 3;
                var24 = u_ab_b_e[var6] >> 4 & 3;
                int var37;
                int var38;
                if (var23 <= 0 && var24 <= 0) {
                    var37 = var7;
                    var38 = var2;
                    var0 = var9;
                    var1 = var36;
                } else if (var23 + var24 >= u_b_a_e) {
                    var37 = var7 + (var9 >> 1);
                    var38 = var2 + (var36 >> 1);
                    var0 = 0;
                    var1 = 0;
                } else {
                    int var39 = var9 / u_b_a_e;
                    int var40 = var36 / u_b_a_e;
                    int var41 = var39 * var23;
                    int var42 = var40 * var23;
                    var37 = var7 + var41;
                    var0 = var9 - (var41 + var39 * var24);
                    var38 = var2 + var42;
                    var1 = var36 - (var42 + var40 * var24);
                }

                if (var23 != var25 || var24 != var26) {
                    var29 = false;
                }

                var25 = var23;
                var26 = var24;
                byte var43 = u_ab_d_e[var6];
//#if DEV_S40V2AN6101
                if (var8 >= 20 && var10 <= 132) {
//#else
                if (var8 >= 20 && var10 <= 100) {
//#endif
                    int var44 = 0;
                    if ((var43 & 192) == 128) {
                        if (!var29) {
                            var30 = (var43 & 1) != 0;
                            var31 = (var43 & 2);
                        }

                        int var45 = (var6 & 1) == 0 ? u_i_aF : u_i_aG;
                        u_graphics_a.setColor(var45);
                        var44 = u_i_aE;
                        if (var30) {
                            int var46;
                            int var47;
                            if (var37 < var38) {
                                var47 = var37;
                                var46 = var38;
                            } else {
                                var47 = var38;
                                var46 = var37;
                                if (var37 > var32) {
                                    u_ai_F[var33] = u_ai_F[var33] + (u_ai_E[var33] - var46);
                                    u_ai_E[var33] = var46;
                                }
                            }

                            if (var46 > var5) {
                                var46 = var5;
                            }

                            if (var46 > var32) {
                                if (!var29 || var33 == 0) {
                                    var47 = 0;
                                }

                                if (var47 < var32) {
                                    var47 = var32;
                                }

                                u_graphics_a.fillRect(var47, 20, var46 - var47, var44 - 20);
                                var4 += var32 - var46;
                                var32 = var46;
                            }

                            var34 = true;
                        }

                        if (((var31) != 0)) {
                            int var48 = var37 + var0;
                            int var49;
                            if ((var49 = var38 + var1) > var48) {
                                int var50 = var48;
                                var48 = var49;
                                var49 = var50;
                                if (var50 < var5) {
                                    u_ai_F[var33] = var49 - u_ai_E[var33];
                                }
                            }

                            if (var49 < var32) {
                                var49 = var32;
                            }

                            if (var49 < var5) {
                                if (!var29 || var33 == 0) {
                                    var48 = 128;
                                }

                                if (var48 > var5) {
                                    var48 = var5;
                                }

                                u_graphics_a.fillRect(var49, 20, var48 - var49, var44 - 20);
                                var4 = var49 - var32;
                            }

                            var35 = true;
                        }

                        var29 = true;
                    }

                    var5 = var32 + var4;
                    if (var8 < var10) {
                        if (var8 < var11) {
                            var11 = var8 + 1;
                        }

                        u_ai_D[var33] = var11;
                    } else if (var8 >= var10) {
                        var3 = var8;
                        if (var8 >= u_i_aE) {
                            var3 = u_i_aE - 2;
//#if DEV_S40V2AN6101
                        } else if (var3 >= 132) {
                            var3 = 130;
//#else
                        } else if (var3 >= 100) {
                            var3 = 98;
//#endif
                        }

                        if (var10 < 20) {
                            var10 = 20;
                        }

                        if (var3 >= var10 && u_ai_F[var33] > 0) {
                            int var51 = (var6 & 1) == 0 ? u_i_av : u_i_aw;
                            if ((var43 & 192) == 64) {
                                int var52 = var43 & 15;
                                int var53 = u_aai_e[var52][var6 & 1];
                                int var54 = u_aai_e[var52][0];
                                int var55 = u_aai_e[var52][1];
                                int var56 = u_ai_y[var52];
                                var44 = u_ai_C[var33 + 1];
                                if (!var29) {
                                    var30 = false;
                                    var31 = 0;
                                    byte var57 = u_ab_i_e[var52];
                                    int var58 = u_ai_C[var33];
                                    int var59 = var56 * var58 >> 12;
                                    if ((var57 & 1) != 0) {
                                        var27 = var37 - var59;
                                        var30 = true;
                                    }

                                    if ((var57 & 2) != 0) {
                                        var28 = var37 + var0 + var59;
                                        var31 = 1;
                                    }

                                    var29 = true;
                                }

                                var56 = var56 * var44 >> 12;
                                var52 = 0;
                                if (var0 == 0 && var1 == 0) {
                                    u_graphics_a.setColor(var53);
                                    u_graphics_a.fillRect(0, var10, 128, var8 - var10);
                                    var34 = true;
                                    var35 = true;
                                } else {
                                    if (var30) {
                                        int var60 = var27;
                                        int var61;
                                        var27 = var61 = var38 - var56;
                                        int var62 = var37 + 4;
                                        int var63 = var38 + 4;
                                        int var64 = var54;
                                        int var65 = var51;
                                        int var66 = var32;
                                        var54 = var10;
                                        var53 = var8;
                                        var52 = var63;
                                        int var67 = var62;
                                        var44 = var61;
                                        var61 = var60;
                                        int var68 = var53;
                                        int var69;
                                        int var70;
                                        int var71;
                                        if (var44 > var61) {
                                            if (var61 < var66) {
                                                var68 = var54 + (var53 - var54) * (var66 - var44) / (var61 - var44) + 1;
                                                var61 = var66;
                                            }

                                            var69 = var61;
                                            var71 = var54;
                                            var70 = var44;
                                        } else {
                                            if (var44 < var66) {
                                                var44 = var66;
                                            }

                                            var69 = var44;
                                            var71 = var53;
                                            var70 = var61;
                                        }

                                        int var72;
                                        if ((var72 = Math.max(var67, var52)) > var66) {
                                            if (var72 > var70) {
                                                u_graphics_a.setColor(var65);
                                                u_graphics_a.fillRect(var69, var54, var72 - var69, var53 - var54);
                                            }

                                            u_graphics_a.setColor(var64);
                                            if (var70 > var66) {
                                                um_a_20(var61, var68, var44, var54, var69, var71);
                                            }

                                            if (var69 > var66) {
                                                u_graphics_a.fillRect(var66, var54, var69 - var66, var53 - var54);
                                            }
                                        }

                                        var34 = true;
                                        var52 = Math.max(var37, var38);
                                    }

                                    if (((var31) != 0)) {
                                        int var73 = var28;
                                        int var74;
                                        var28 = var74 = var38 + var1 + var56;
                                        int var75 = var37 + var0 - 4;
                                        int var76 = var38 + var1 - 4;
                                        int var77 = var55;
                                        int var78 = var51;
                                        int var79 = var5;
                                        int var80 = var52;
                                        var54 = var10;
                                        var53 = var8;
                                        var52 = var76;
                                        int var81 = var75;
                                        var44 = var74;
                                        var74 = var73;
                                        var56 = var53;
                                        int var82;
                                        int var83;
                                        int var84;
                                        if (var44 < var74) {
                                            if (var74 > var79) {
                                                var56 = var54 + (var53 - var54) * (var79 - var44) / (var74 - var44) + 1;
                                                var74 = var79;
                                            }

                                            var82 = var74;
                                            var83 = var44;
                                            var84 = var54;
                                        } else {
                                            if (var44 > var79) {
                                                var44 = var79;
                                            }

                                            var82 = var44;
                                            var83 = var74;
                                            var84 = var53;
                                        }

                                        int var85;
                                        if ((var85 = Math.min(var81, var52)) < var79) {
                                            if (var85 < var83) {
                                                u_graphics_a.setColor(var78);
                                                if (var85 < var80) {
                                                    var85 = var80;
                                                }

                                                u_graphics_a.fillRect(var85, var54, var82 - var85, var53 - var54);
                                            }

                                            u_graphics_a.setColor(var77);
                                            if (var83 < var79) {
                                                um_a_20(var74, var56, var44, var54, var82, var84);
                                            }

                                            if (var82 < var79) {
                                                u_graphics_a.fillRect(var82, var54, var79 - var82, var53 - var54);
                                            }
                                        }

                                        var35 = true;
                                    }
                                }
                            }

                            if (!var34) {
                                int var86 = Math.max(var37, var38) + 4;
                                int var87 = 0;
                                var87 = Math.min(var86, var5);
                                if (var32 < var87) {
                                    u_graphics_a.setColor(var51);
                                    u_graphics_a.fillRect(var32, var10, var87 - var32, var8 - var10);
                                }
                            }

                            if (!var35) {
                                int var88 = Math.min(var37 + var0, var38 + var1) - 4;
                                int var89 = 0;
                                var89 = Math.max(var88, var32);
                                if (var5 > var89) {
                                    u_graphics_a.setColor(var51);
                                    u_graphics_a.fillRect(var89, var10, var5 - var89, var8 - var10);
                                }
                            }

                            var37 = (var2 - var7 << 16) / (var10 - var8 - 1);
                            var38 = (var36 - var9 << 16) / (var10 - var8 - 1);
                            var2 = (var7 << 16) + (var3 - var8) * var37;
                            var36 = (var9 << 16) + (var3 - var8) * var38;
                            var37 <<= 1;
                            var38 <<= 1;
                            if (var23 + var24 >= u_b_a_e) {
                                u_i_aE = var10;
                            } else {
                                while (var3 >= var10) {
                                    int var90 = var36 >> 16;
                                    boolean var91 = false;
                                    var44 = var90;
                                    int var92 = var90;
                                    var0 = var2 >> 16;
                                    int var93 = var44 / u_b_a_e * var23;
                                    var0 += var93;
                                    var92 -= var93 + var44 / u_b_a_e * var24;
                                    if ((var93 = var0 - u_ai_E[var33]) < 0) {
                                        var92 += var93;
                                        var0 = u_ai_E[var33];
                                    }

                                    if ((var93 = u_ai_E[var33] + u_ai_F[var33] - (var0 + var92)) < 0) {
                                        var92 += var93;
                                    }

                                    int var94 = u_i_aH;
                                    var7 = u_ai_x[6];
                                    var8 = u_ai_x[5];
                                    if (var44 >= var7) {
                                        var7 = (var44 - var7 << 8) / (800 - var7);
                                        var94 = um_a_14(u_i_at, var94, var7);
                                    } else if (var44 <= var8) {
                                        var7 = (var8 - var44 << 8) / (var8 - -150);
                                        var94 = um_a_14(u_i_au, var94, var7);
                                    }

                                    u_graphics_a.setColor(var94);
                                    um_b_78(var0, var3, var92, 2);
                                    var3 -= 2;
                                    var2 -= var37;
                                    var36 -= var38;
                                }

                                u_i_aE = var3 + 2;
                            }
                        }
                    }
                }

                if (++var6 >= u_i_r_e) {
                    var6 = 0;
                }

                if ((var43 & 32) != 0) {
                    var29 = false;
                }
            }
        }

        u_ai_E[8] = var32;
        u_ai_F[8] = var4;
        if (u_z_p && u_oc_b.u_i_b_c >= 0) {
            um_a_32(u_oc_b);
        }

        um_a_32(u_oc_a);

        for (int var95 = 7; var95 >= 0; var95--) {
            var32 = u_ai_f_e[var95];
            var5 = u_ai_g_e[var95];
            var9 = u_ai_h_e[var95];
            int var96 = u_ai_i_e[var95];
            var1 = u_ai_C[var95];
            int var97 = 0;
            int var98 = 0;
            int var99 = 0;
            int var100 = 0;
            int var101 = 0;
            int var102 = 0;
            short var103;
            if ((var103 = u_as_b_e[var32]) != 0 && var9 > 500) {
                if (((var103 & '\uf000') == 12288 || (var103 & '\uf000') == 28672) && var95 != 0 && var95 < 15) {
                    boolean var104 = (var103 & 2048) != 0;
                    var31 = var103 & 2047;
                    var26 = 0;

                    for (int var105 = 0; var105 < u_ab_h_e[var31]; var105++) {
                        short[] var106;
                        if ((var106 = u_aaas_a[var31][var105])[0] == 0) {
                            var26 = var106[3] + (var106[2] << 8) + (var106[1] << 16);
                        } else if (var106[0] == 1) {
                            if (var104) {
                                var101 = (var102 = -var106[1] + var5) - var106[3];
                            } else {
                                var102 = (var101 = var106[1] + var5) + var106[3];
                            }

                            var6 = (var7 = var106[2] + var96) + var106[4];
                            var101 = 64 + (var101 * var1 >> 12);
                            var102 = 64 + (var102 * var1 >> 12);
                            var6 = u_i_m_e - (var6 * var1 >> 12);
                            var7 = u_i_m_e - (var7 * var1 >> 12);
                            u_graphics_a.setColor(var26);
                            um_b_78(var101, var6, var102 - var101, var7 - var6);
                        } else if (var106[0] == 2) {
                            var99 = var95 + (var106[2] >> 14);
                            int var107 = var95 + (var106[4] >> 14);
                            int var108 = var95 + (var106[6] >> 14);
                            if (var99 < 8 && var107 < 8 && var108 < 8) {
                                var2 = u_ai_C[var99];
                                var3 = u_ai_C[var107];
                                int var109 = u_ai_C[var108];
                                if (var2 != 0 && var3 != 0 && var109 != 0) {
                                    var6 = (var106[2] & 8191) + u_ai_i_e[var99];
                                    var7 = (var106[4] & 8191) + u_ai_i_e[var107];
                                    var98 = (var106[6] & 8191) + u_ai_i_e[var108];
                                    if (var104) {
                                        var101 = -var106[1] + u_ai_g_e[var99];
                                        var102 = -var106[3] + u_ai_g_e[var107];
                                        var97 = -var106[5] + u_ai_g_e[var108];
                                    } else {
                                        var101 = var106[1] + u_ai_g_e[var99];
                                        var102 = var106[3] + u_ai_g_e[var107];
                                        var97 = var106[5] + u_ai_g_e[var108];
                                    }

                                    var101 = 64 + (var101 * var2 >> 12);
                                    var102 = 64 + (var102 * var3 >> 12);
                                    var97 = 64 + (var97 * var109 >> 12);
                                    var6 = u_i_m_e - (var6 * var2 >> 12);
                                    var7 = u_i_m_e - (var7 * var3 >> 12);
                                    var98 = u_i_m_e - (var98 * var109 >> 12);
                                    u_graphics_a.setColor(var26);
                                    um_a_20(var101, var6, var102, var7, var97, var98);
                                }
                            }
                        }
                    }
                }

                if ((var103 & '\uf000') == 4096) {
                    boolean var110 = var103 == 0;
                    var10 = var103 & 2047;
                    int var111 = u_as_a_e[var10];
                    var10 = u_ab_c_e[var10] & 255;
                    var111 += var5;
                    var99 = u_ai_z[var10] + var96;
                    var2 = Math.min(4096, (640 + u_i_ah_e << 12) / var9);
                    var111 = 64 + (var111 * var1 >> 12);
                    var6 = u_i_m_e - (var99 * var1 >> 12);
                    var7 = um_a_5(var103 & 2047);
                    var8 = u_ab_c_e[var103 & 2047] & 255;
                    if (u_ai_e_e[var7] == 0 || var8 == 2) {
                        um_a_18(var10 + 6, var2, var111, var6, var110 ? 1 : 0);
                    }
                }
            }

            if (var95 <= 12) {
                UCls_c[] var112 = u_aaoc_a[var95];
                short var113 = u_as_e_e[var95];

                for (int var114 = 0; var114 < var113; var114++) {
                    var112[var114].um_c_89();
                }
            }

            for (int var115 = 0; var115 < u_aai_a_e.length && var95 > 0 && !u_z_b_e; var115++) {
                if ((u_aai_a_e[var115][0] & 4095) == var32 && ((var8 = u_aai_a_e[var115][0] >> 16 & 65535) == 4 || var8 == 7)) {
                    short var116 = (short)u_aai_a_e[var115][1];
                    var97 = u_aai_a_e[var115][1] >> 16;
                    var98 = 2621440 / Math.max(u_ai_h_e[var95], 1);
                    var99 = 64 + (var116 + u_ai_g_e[var95]) * u_i_h_e / u_ai_h_e[var95];
                    var100 = u_i_m_e - u_ai_i_e[var95] * u_i_h_e / u_ai_h_e[var95];
                    if (var8 == 7) {
                        var97 &= 4095;
                        var100 = u_i_m_e + 10 - (var97 >> 4);
                    }

                    um_a_18(var8 + 6, var98, var99, var100, 0);
                    if ((u_oc_a.u_i_j_c - var32 + u_i_r_e) % u_i_r_e <= (u_oc_a.u_i_j_c - u_oc_a.u_i_k_c + u_i_r_e) % u_i_r_e
                        && Math.abs(u_oc_a.u_i_r - var99) < 60) {
                        u_oc_a.um_a_9(var8);
                        u_aai_a_e[var115][0] = -1;
                        u_oc_a.u_i_g_c = 0;
                    }

                    if (u_oc_b.u_z_a
                        && (u_oc_b.u_i_j_c - var32 + u_i_r_e) % u_i_r_e <= (u_oc_b.u_i_j_c - u_oc_b.u_i_k_c + u_i_r_e) % u_i_r_e
                        && Math.abs(u_oc_b.u_i_r - var99) < 40) {
                        u_oc_b.um_a_9(var8);
                        u_aai_a_e[var115][0] = -1;
                        u_oc_b.u_i_g_c = 0;
                        u_oc_b.u_i_s = 10;
                    }
                }
            }
        }
    }

    private static void um_a_32(UCls_c var0) {
        if (var0.u_z_a) {
            int var1;
            if ((var1 = var0.u_i_j_c - u_ai_f_e[0]) < 0) {
                var1 += u_i_r_e;
            }

            if ((var1 < 7 || var1 == 7 && var0.u_i_m_c < u_i_ak_e) && var0.um_a_10(var1)) {
                int var2 = u_as_e_e[var1];
                UCls_c[] var3 = u_aaoc_a[var1];
                int var4 = 0;
                if (var2 < var3.length) {
                    while (var4 < var2 && var3[var4].u_i_m_c >= var0.u_i_m_c) {
                        var4++;
                    }

                    while (var2 > var4) {
                        var3[var2] = var3[var2 - 1];
                        var2--;
                    }

                    var3[var4] = var0;
                    u_as_e_e[var1]++;
                }
            }
        }
    }

    private static void um_i_113() {
        for (int var0 = 0; var0 < u_aai_a_e.length; var0++) {
            u_aai_a_e[var0][0] = -1;
        }

        u_i_h_e = 128;
        u_i_ag_e = 1080;
        u_i_aq = 0;
        u_z_l = false;
        u_z_b_e = false;
        u_z_q = false;
        u_i_C_e = 0;
        if (u_z_p) {
            u_oc_b.u_z_a = false;
        }

        u_oc_a.um_a_17(0, u_i_r_e - 1, 1023, 0);
        u_oc_a.u_i_f_c = 0;
        UCls_c.u_i_w = 1;
        u_oc_a.u_z_a = true;
        UCls_c.u_i_x = -1;
        u_i_i_e = 0;
        u_i_ai_e = 0;
        u_i_aj_e = u_oc_a.u_i_j_c;
        u_i_ak_e = u_oc_a.u_i_m_c - 640;
        u_i_al_e = u_oc_a.u_i_l_c;
        u_i_am_e = 0;
        u_i_j_e = 0;
        u_i_k_e = 0;
        if (u_i_ak_e < 0) {
            u_i_ak_e += 1024;
            if (--u_i_aj_e < 0) {
                u_i_aj_e = u_i_aj_e + u_i_r_e;
            }
        }

//#if DEV_S40V2AN6101
        u_i_m_e = 65;
//#else
        u_i_m_e = 32;
//#endif
        u_i_e_e = u_i_f_e / 4;
        u_i_aK = 0;
        u_i_al_e = u_oc_a.u_i_l_c;
        if (u_z_p) {
            UCls_c.um_e_104();
        }

        if (u_i_c_e == 1) {
            u_i_t_e = 0;
        } else if (u_i_c_e == 2) {
            u_i_t_e = u_ai_v.length;
        } else {
            u_i_t_e = u_i_s_e;
        }

        u_j_h = 0L;
        if (u_i_c_e != 1 && u_i_c_e != 2 && u_i_c_e != 6 && u_i_c_e != 7) {
            u_i_u_e = 3;
        } else {
            u_i_u_e = 1;
        }

        for (int var1 = 0; var1 < u_ai_a_e.length; var1++) {
            u_ai_a_e[var1] = 0;
        }

        u_i_v_e = 0;
        if (u_i_c_e == 1) {
            u_i_u_e = 1;
        }

        u_i_ad_e = 0;
        u_i_ae_e = -1;
        if (u_image_d == null) {
            u_graphics_e = (u_image_d = Image.createImage(100, 18)).getGraphics();
        }

        u_i_ap_e = u_i_ao_e;
        UCls_c.um_d_100();
        u_i_g_e = 0;
        u_i_ab_e = u_i_t_e;
        u_i_ac_e = 1024;
        u_i_ah_e = 0;
        u_i_l_e = 0;
        u_i_an_e = 0;
        UCls_c.u_i_v = 0;
        UCls_c.u_i_y = 0;

        for (int var2 = 0; var2 < u_i_s_e; UCls_c.u_aai_a_c[var2][2] = var2++) {
            if (var2 < 3) {
                UCls_c.u_aai_a_c[var2][1] = 30 * UCls_c.u_i_t >> 7;
            } else {
                UCls_c.u_aai_a_c[var2][1] = 20 * UCls_c.u_i_t >> 7;
            }

            UCls_c.u_aai_a_c[var2][0] = UCls_c.u_aai_a_c[var2][1];
        }

        for (int var3 = 0; var3 < u_ai_e_e.length; var3++) {
            u_ai_e_e[var3] = 0;
        }

        u_oc_a.u_b_a = 0;
        u_oc_a.u_b_b = 0;
        u_oc_a.u_b_c = 0;
        u_oc_a.u_b_d = 9;
        u_oc_a.u_b_e = 0;
        u_oc_a.u_b_f = 0;
        u_oc_a.u_b_g = 0;
        u_oc_a.u_b_h = 0;
        u_oc_a.u_i_z = 0;
        u_ai_a_e[20] = 0;
        u_i_E_e = 0;
        u_i_y_e = 0;
        if (u_oc_b != null) {
            u_oc_b.u_b_a = 0;
            u_oc_b.u_b_b = 0;
            u_oc_b.u_b_c = 0;
            u_oc_b.u_b_d = 9;
            u_oc_b.u_b_e = 0;
            u_oc_b.u_b_f = 0;
            u_oc_b.u_b_g = 0;
            u_oc_b.u_b_h = 0;
            u_oc_b.u_i_z = 0;
        }

        u_z_a_e = true;
        if (u_i_c_e == 8) {
            u_ai_S[0] = 0;
            u_ai_S[1] = 0;
            u_ai_S[2] = 0;
            u_ai_S[3] = 0;
        }

        if (u_i_c_e == 7) {
            um_c_89();
        }
    }

    private static void um_j_115() {
        if (!u_z_b_e) {
            int var0 = 0;
            int var1 = u_oc_a.u_i_j_c;

            while (var0 < u_aai_a_e.length) {
                if (u_aai_a_e[var0][0] != -1) {
                    switch (u_aai_a_e[var0][0] >> 16 & 65535) {
                        case 4:
                            int var2;
                            if ((var2 = (u_aai_a_e[var0][0] & 61440) >> 12) >= 8) {
                                u_aai_a_e[var0][0] = -1;
                            } else {
                                var2 = Math.max(1, var2 + 1);
                                u_aai_a_e[var0][0] = (var1 + var2) % u_i_r_e & 4095 | (var2 & 15) << 12 | u_aai_a_e[var0][0] & -65536;
                            }
                            break;
                        case 7:
                            int var3 = (u_aai_a_e[var0][0] & 61440) >> 12;
                            int var4 = 0;
                            int var5 = 0;
                            if (var3 > 12) {
                                u_aai_a_e[var0][0] = -1;
                            } else {
                                var3++;
                                if ((u_aai_a_e[var0][1] & 1610612736) == 536870912) {
                                    var3 = 1;
                                }

                                u_aai_a_e[var0][0] = (var1 + var3) % u_i_r_e & 4095 | (var3 & 15) << 12 | u_aai_a_e[var0][0] & -65536;
                                var4 = (short)u_aai_a_e[var0][1];
                                var5 = u_aai_a_e[var0][1] >> 16 & 4095;
                                if ((u_aai_a_e[var0][1] & 268369920) > 10485760) {
                                    u_aai_a_e[var0][1] = u_aai_a_e[var0][1] | 268435456;
                                }

                                if ((u_aai_a_e[var0][1] & 268435456) != 0) {
                                    if ((u_aai_a_e[var0][1] & 1610612736) == 536870912) {
                                        var4 += u_oc_a.u_i_l_c - var4 >> 1;
                                        var5 += u_oc_a.u_i_o - var5 >> 1;
                                    } else if ((u_aai_a_e[var0][1] & 1610612736) == 1073741824 && u_oc_b.u_z_a) {
                                        var4 += u_oc_b.u_i_l_c - var4 >> 1;
                                        var5 += u_oc_b.u_i_o - var5 >> 1;
                                    } else if ((u_aai_a_e[var0][1] & 268369920) > 10485760) {
                                        var5 -= 16;
                                    } else {
                                        var5 -= 32;
                                    }

                                    u_aai_a_e[var0][1] = u_aai_a_e[var0][1] & -268435456 | var4 & 65535 | (var5 & 4095) << 16;
                                } else {
                                    u_aai_a_e[var0][1] = u_aai_a_e[var0][1] & 65535 | (u_aai_a_e[var0][1] & -65536) + 4194304;
                                }
                            }
                    }
                }

                var0++;
            }
        }
    }

    private static void um_d_101(int var0) {
        for (int var1 = 0; var1 < 10; var1++) {
            if (var1 == 1 && u_z_v) {
                u_ai_t[0] = 1;
            } else {
                u_ai_t[var1] = 0;
            }

            u_az_a_e[var1] = false;
        }

        u_i_Q_e = 0;
        u_i_R_e = 0;
        u_z_k = true;
    }

    private static void um_e_105(int var0) {
        try {
            if (!UCls_b.um_a_10(0)) {
                UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                UCls_b.um_h_112(4);
//#else
                UCls_b.um_g_110(4);
//#endif
            }
        } catch (Exception var1) {
        }

        if ((var0 = u_aai_b_e[u_i_R_e][var0 + 3]) == -1) {
            um_k_117();
        } else {
            int var2;
            if ((var2 = u_aai_b_e[var0][0]) == 52) {
                var2 = 4;
                um_q_127();
            } else if (var2 == 4) {
                u_z_A = true;
                um_q_127();
            }

            u_ai_u[u_i_Q_e] = u_i_R_e;
            um_a_9(var2);
            u_i_R_e = var0;
            u_i_Q_e++;
        }
    }

    private static void um_k_117() {
        if (u_i_Q_e > 0) {
            u_i_Q_e--;
            u_i_R_e = u_ai_u[u_i_Q_e];
            u_z_k = true;
            um_a_9(u_aai_b_e[u_i_R_e][0]);
        }
    }

    private static boolean um_a_22(int var0, int var1, int var2, int var3, boolean var4) {
        u_i_P_e = 0;
        if (!u_z_k || u_ab_a_e[6] >= 0 && u_ab_a_e[13] >= 0) {
            int var5 = u_ai_t[var0];
            if (u_ab_a_e[var2] < 0) {
                if (u_ai_t[var0] == 0) {
                    if (var4) {
                        u_ai_t[var0] = var1 - 1;
                    }
                } else {
                    u_ai_t[var0]--;
                }

                if (var5 != u_ai_t[var0]) {
                    u_i_P_e = -1;
                    u_az_a_e[var0] = true;
                }
            }

            if (u_ab_a_e[var3] < 0) {
                if (u_ai_t[var0] == var1 - 1) {
                    if (var4) {
                        u_ai_t[var0] = 0;
                    }
                } else {
                    u_ai_t[var0]++;
                }

                if (var5 != u_ai_t[var0]) {
                    u_i_P_e = 1;
                    u_az_a_e[var0] = true;
                }
            }

            return false;
        } else {
            return true;
        }
    }

    private static void um_a_56(boolean var0, boolean var1) {
        u_aoa_b[0].u_i_b = 0;
        if (u_aai_b_e[u_i_R_e][2] == 10 && u_aai_b_e[u_i_R_e][1] != 10) {
            u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
            u_graphics_a.fillRect(0, 149, 128, 11);
//#else
            u_graphics_a.fillRect(0, 117, 128, 11);
//#endif
        }

        if (var1) {
            um_c_95(u_aai_b_e[u_i_R_e][2], true);
        }

        if (var0) {
            um_c_95(u_aai_b_e[u_i_R_e][1], false);
        }
    }

    private static void um_c_95(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        var1 = (((var1 == 0) ? 1 : 0));
        byte var2 = 0;
        byte var3 = 0;
        if (var0 != 10) {
            if (((var1) != 0)) {
                var2 = 126;
                var3 = 40;
            } else {
                var2 = 2;
                var3 = 36;
            }

            if ((var1 == 0) && u_z_u) {
                var1 = 9;
                if (u_i_a_e == 18) {
                    var1 = 13;
                }

                u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
                u_graphics_a.fillRect(0, 160 - var1, 128, var1);
//#else
                u_graphics_a.fillRect(0, 128 - var1, 128, var1);
//#endif
            }

            u_aoa_f[0].um_a_9(0);
//#if DEV_S40V2AN6101
            um_c_94(var0, var2, 159, var3);
//#else
            um_c_94(var0, var2, 127, var3);
//#endif
        }
    }

    private static void um_d_103(int var0, int var1) {
        u_i_X_e = var0;
        u_i_Y_e = var1;
    }

    private static void um_e_106(int var0, int var1) {
        u_i_X_e = var0;
        u_i_Y_e = var1;
    }

    private static boolean um_c_91(int var0) {
        boolean var1 = false;
        if (var0 == 0) {
            if (u_ab_a_e[5] < 0 || u_ab_a_e[7] < 0 || u_ab_a_e[6] < 0 || u_ab_a_e[13] < 0) {
                u_i_d_e = (u_i_d_e + 1) % 2;
                var1 = true;
            }

            if (var1) {
                if (u_i_d_e == 0) {
                    UCls_b.um_f_107();
                } else {
                    UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                    UCls_b.um_h_112(4);
//#else
                    UCls_b.um_g_110(4);
//#endif
                }
            }
        }

        return var1;
    }

    private static void um_l_119() {
        if (u_image_a_e == null) {
//#if DEV_S40V2AN6101
            u_graphics_c = (u_image_a_e = Image.createImage(128, 160)).getGraphics();
//#else
            u_graphics_c = (u_image_a_e = Image.createImage(128, 128)).getGraphics();
//#endif
        }

        u_graphics_d = u_graphics_a;
        u_graphics_b = u_graphics_a = u_graphics_c;
    }

    private static void um_m_121() {
        u_graphics_b = u_graphics_a = u_graphics_d;
        u_graphics_d = null;
    }

    private static void um_n_123() {
        if (u_image_a_e != null) {
            u_graphics_a.drawImage(u_image_a_e, 0, 0, 0);
        }
    }

    static void um_c_89() {
        u_j_i = 0L;
        u_j_b = System.currentTimeMillis();
    }

    static int um_a_1() {
        return u_j_i != 0L ? (int)(u_j_i - u_j_b) : (int)(System.currentTimeMillis() - u_j_b);
    }

    private static void um_o_125() {
        if (u_j_i == 0L) {
            u_j_i = System.currentTimeMillis();
        }
    }

    static int um_a_5(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_aC; var2++) {
            if (u_ai_B[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    private static void um_f_108(int var0) {
        if (u_aoa_d[3] != null) {
            u_aoa_d[3].um_b_83(u_graphics_a, 0, 0, 0, 0);
        } else {
            u_graphics_a.setColor(0);
//#if DEV_S40V2AN6101
            u_graphics_a.fillRect(0, 0, 128, 160);
//#else
            u_graphics_a.fillRect(0, 0, 128, 128);
//#endif
        }

        u_aoa_b[0].u_i_b = 0;
//#if DEV_S40V2AN6101
        um_a_42(u_str_a_e, 64, 147, 33);
//#else
        um_a_42(u_str_a_e, 64, 115, 33);
//#endif
        u_graphics_a.setColor(4737096);
//#if DEV_S40V2AN6101
        um_b_78(39, 150, 50, 2);
//#else
        um_b_78(39, 118, 50, 2);
//#endif
        u_graphics_a.setColor(16711680);
//#if DEV_S40V2AN6101
        um_b_78(39, 150, var0 * 50 / 26, 2);
//#else
        um_b_78(39, 118, var0 * 50 / 26, 2);
//#endif
    }

    private static void um_g_110(int var0) {
        u_i_aY = var0;
        u_z_x = true;
    }

    private void um_h_112(int var0) {
        switch (u_i_a_e) {
            case 39:
                int var1 = var0;
                if (var0 == 0) {
                    um_c_93(-1, 2, -1);
                    u_z_z = true;
                }

                if (var1 == 1) {
                    var0 = um_b_70();
                    if (um_a_22(0, u_ai_M.length, 3, 9, true)) {
                        um_e_105(u_ai_t[0]);
                        switch (u_ai_t[0]) {
                            case 0:
                                u_i_c_e = 5;
                                break;
                            case 1:
                                u_ai_t[0] = 0;
                                u_i_c_e = 0;
                                break;
                            case 2:
                                u_i_c_e = 1;
                                break;
                            case 3:
                                u_ai_t[0] = 0;
                        }
                    }

                    if (var0 == 14) {
                        u_ai_t[0] = 0;
                        um_k_117();
                    }
                }

                if (var1 == 2) {
                    if (u_az_a_e[0] || u_z_z | u_z_j) {
                        um_c_98(false);
                        u_i_bg = u_ai_t[0];

                        for (int var2 = 0; var2 < u_ai_M.length; var2++) {
                            byte var3 = 0;
                            if (var2 == u_ai_t[0]) {
                                var3 = 1;
                            }

                            um_a_46(UCls_b.um_a_6(u_ai_M[var2]), var2 == u_ai_t[0], 15, 35 + var2 * 18, var3);
                        }

//#if DEV_S40V2AN6101
                        u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 160 - u_aoa_e[1].um_b_73(0) - 10);
//#else
                        u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 128 - u_aoa_e[1].um_b_73(0) - 10);
//#endif
                        um_i_114(33);
                        u_z_z = false;
                        u_az_a_e[0] = false;
                    }

                    um_a_46(UCls_b.um_a_6(u_ai_M[u_ai_t[0]]), true, 15, 35 + u_ai_t[0] * 18, 1);
                }

                return;
            case 40:
                um_l_120(var0);
                return;
            case 41:
                um_m_122(var0);
                return;
            case 42:
                um_n_124(var0);
            default:
                return;
            case 43:
                int var4 = var0;
                var0 = u_i_G_e * 5;
                int var5;
                int var6 = ((isImageEffectEnabled(var5 = u_ai_ab[var0 + 1])) ? 1 : 0);
                if (var4 == 0) {
                    um_c_93(0, 18, -1);
                    u_i_G_e = 0;
                    u_z_z = true;
                }

                if (var4 == 1) {
                    int var7 = um_b_70();
                    boolean var8 = false;
                    if (var7 == 5 || var7 == 5) {
                        u_i_G_e = (u_i_G_e - 1 + 4) % 4;
                        var8 = true;
                        u_z_z = true;
                    } else if (var7 == 7 || var7 == 7) {
                        u_i_G_e = (u_i_G_e + 1) % 4;
                        var8 = true;
                        u_z_z = true;
                    } else if (var7 == 14) {
                        um_k_117();
                    } else if ((var7 == 13 || var7 == 6 || var7 == 6) && (var6 != 0)) {
                        u_ab_g_e[0] = (byte)u_i_G_e;
                        if (u_i_c_e == 5) {
                            um_g_110(42);
                        } else {
                            um_g_110(44);
                        }

                        um_r_128();
                        u_ai_t[0] = 0;
                    }

                    if (var8) {
                        UCls_a var9 = u_aoa_b[0];
                        int var10 = u_i_G_e + 206 - 1;
                        boolean var11 = false;
                        var9.um_a_39(UCls_b.um_a_6(var10), 0, -1);
                        u_i_W_e = UCls_a.u_i_c << 16;
                    }
                }

                if (var4 == 2) {
                    if (u_z_z | u_z_j) {
                        int var12 = u_ai_ab[u_i_G_e * 5];
                        boolean var13 = false;
                        String var14 = UCls_b.um_a_6(var12);
                        u_astr_a_e[0] = var14;
                        um_i_114(((var6) != 0) ? 33 : 10);
                        um_c_98(true);
                        int var15 = 0;
                        int var16 = u_i_G_e * 5;
                        var0 = u_ai_ab[var16 + 1];
//#if DEV_S40V2AN6101
                        var6 = u_aoa_e[6].um_a_5(0);
                        var15 = u_aoa_e[6].um_b_73(0);
//#else
                        var6 = u_aoa_e[5].um_a_5(0);
                        var15 = u_aoa_e[5].um_b_73(0);
//#endif
                        int var17 = 128 - 4 * (var6 + 3) - 3 >> 1;
                        var13 = false;

                        for (int var18 = 0; var18 < 4; var18++) {
                            if (var18 != u_i_G_e) {
//#if DEV_S40V2AN6101
                                u_aoa_e[6].um_a_48(u_graphics_b, var18, var17 + var18 * (var6 + 3), 22);
//#else
                                u_aoa_e[5].um_a_48(u_graphics_b, var18, var17 + var18 * (var6 + 3), 22);
//#endif
                                var12 = u_ai_ab[var18 * 5 + 1];
                                boolean var19 = false;
                                if (!isImageEffectEnabled(var12)) {
//#if DEV_S40V2AN6101
                                    u_aoa_e[7].um_a_48(u_graphics_b, 0, var17 + var18 * (var6 + 3) + 10, 35);
//#else
                                    u_aoa_e[6].um_a_48(u_graphics_b, 0, var17 + var18 * (var6 + 3) + 10, 35);
//#endif
                                }
                            }
                        }

                        u_graphics_b.setColor(16711680);
                        u_graphics_b.fillRect(var17 + u_i_G_e * (var6 + 3) - 1, 21, var6 + 2, var15 + 2);
//#if DEV_S40V2AN6101
                        u_aoa_e[6].um_a_48(u_graphics_b, u_i_G_e, var17 + u_i_G_e * (var6 + 3), 22);
//#else
                        u_aoa_e[5].um_a_48(u_graphics_b, u_i_G_e, var17 + u_i_G_e * (var6 + 3), 22);
//#endif
                        int var20 = u_ai_ab[var16 + 2];
                        UCls_a var21 = u_aoa_e[var20];
                        int var22 = 0;
//#if DEV_S40V2AN6101
                        var21.um_a_48(u_graphics_b, 0, 0, 80);
//#else
                        var21.um_a_48(u_graphics_b, 0, 0, 64);
//#endif
                        if (!isImageEffectEnabled(var0)) {
//#if DEV_S40V2AN6101
                            u_aoa_e[7].um_a_48(u_graphics_b, 0, 20, 95);
                            u_aoa_e[7].um_a_48(u_graphics_b, 0, var17 + u_i_G_e * (var6 + 3) + 10, 33);
//#else
                            u_aoa_e[6].um_a_48(u_graphics_b, 0, 20, 79);
                            u_aoa_e[6].um_a_48(u_graphics_b, 0, var17 + u_i_G_e * (var6 + 3) + 10, 33);
//#endif
                        }

                        var22 = u_i_G_e * 6;
                        int[] var23 = new int[]{144, 145, 146};
                        int[] var24 = new int[]{2, 4, 1};
                        int[] var25 = new int[]{15, 10, 48};
                        u_aoa_f[0].um_b_74(1);

                        for (int var26 = 0; var26 < var23.length; var26++) {
//#if DEV_S40V2AN6101
                            u_aoa_f[0].um_a_52(u_graphics_b, UCls_b.um_a_6(var23[var26]), 71, 64 + var26 * 20, 20);
//#else
                            u_aoa_f[0].um_a_52(u_graphics_b, UCls_b.um_a_6(var23[var26]), 71, 48 + var26 * 20, 20);
//#endif
                            if (u_ai_ac[var22 + var24[var26]] > 300) {
                                u_graphics_b.setColor(65280);
                            } else {
                                u_graphics_b.setColor(10506797);
                            }

//#if DEV_S40V2AN6101
                            u_graphics_b.fillRect(73, 64 + var26 * 20 + 10, u_ai_ac[var22 + var24[var26]] / var25[var26], 5);
//#else
                            u_graphics_b.fillRect(73, 48 + var26 * 20 + 10, u_ai_ac[var22 + var24[var26]] / var25[var26], 5);
//#endif
                        }

                        u_z_z = false;
                    }

                    if (!isImageEffectEnabled(var5)) {
//#if DEV_S40V2AN6101
                        u_graphics_b.setClip(0, 134, 128, 26);
//#else
                        u_graphics_b.setClip(0, 102, 128, 26);
//#endif
                        u_graphics_b.setColor(0);
//#if DEV_S40V2AN6101
                        u_graphics_b.fillRect(0, 136, 128, 13);
//#else
                        u_graphics_b.fillRect(0, 104, 128, 13);
//#endif
                        UCls_a var27 = u_aoa_b[0];
                        StringBuffer var28 = new StringBuffer().append("\\0");
                        int var29 = u_i_G_e + 206 - 1;
                        boolean var30 = false;
                        var27.um_a_39(var28.append(UCls_b.um_a_6(var29)).toString(), 0, -1);
//#if DEV_S40V2AN6101
                        u_aoa_b[0].um_b_84(u_graphics_b, "\\0" + UCls_b.um_a_6(u_i_G_e + 206 - 1), 128 - u_i_W_e, 140, 0);
//#else
                        u_aoa_b[0].um_b_84(u_graphics_b, "\\0" + UCls_b.um_a_6(u_i_G_e + 206 - 1), 128 - u_i_W_e, 108, 0);
//#endif
                        if ((u_i_W_e += 2) >= UCls_a.u_i_c * 3 / 2) {
                            u_i_W_e = 0;
                        }

//#if DEV_S40V2AN6101
                        u_graphics_b.setClip(0, 0, 128, 160);
//#else
                        u_graphics_b.setClip(0, 0, 128, 128);
//#endif
                    }
                }

                return;
            case 44:
                int var31 = var0;
                var0 = 9 * u_i_bh;
                int var32;
                int var33 = var32 = u_ai_aa[var0 + 3];
                boolean var34 = (u_i_be & 1 << var33) != 0;
                if (var31 == 0) {
                    um_c_93(0, 19, -1);
                    u_i_W_e = 0;
                    u_z_z = true;
                }

                if (var31 == 1) {
                    var33 = um_b_70();
                    boolean var35 = false;
                    if (var33 == 5 || var33 == 5) {
                        u_i_bh = (u_i_bh - 1 + 3) % 3;
                        var35 = true;
                        u_z_z = true;
                    } else if (var33 == 7 || var33 == 7) {
                        u_i_bh = (u_i_bh + 1) % 3;
                        var35 = true;
                        u_z_z = true;
                    } else if (var33 == 14) {
                        u_i_bh = 0;
                        um_g_110(43);
                    } else if ((var33 == 13 || var33 == 6 || var33 == 6) && var34) {
                        u_i_F_e = var32;
                        u_z_m = true;
                        um_g_110(28);
                    }

                    if (var35) {
                        UCls_a var36 = u_aoa_b[0];
                        int var37 = u_i_bh + 174 - 1;
                        boolean var38 = false;
                        var36.um_a_39(UCls_b.um_a_6(var37), 0, -1);
                    }
                }

                if (var31 == 2) {
                    if (u_z_z | u_z_j) {
                        int var39 = u_ai_aa[var0];
                        boolean var40 = false;
                        String var41 = UCls_b.um_a_6(var39);
                        u_astr_a_e[0] = var41;
                        um_i_114(var34 ? 33 : 10);
                        um_c_98(false);
                        u_i_W_e = 0;
                        var33 = 16777215;
                        u_graphics_b.setColor(var33);
//#if DEV_S40V2AN6101
                        u_graphics_a.drawRect(42, 55, 44, 55);
                        u_graphics_a.setClip(43, 56, 43, 54);
                        u_aoa_d[u_ai_aa[var0 + 1]].um_b_83(u_graphics_a, 1, 64, 120, 0);
                        u_graphics_a.setClip(0, 0, 128, 160);
//#else
                        u_graphics_a.drawRect(42, 65, 44, 33);
                        u_graphics_a.setClip(43, 66, 43, 32);
                        u_aoa_d[u_ai_aa[var0 + 1]].um_b_83(u_graphics_a, 1, 64, 108, 0);
                        u_graphics_a.setClip(0, 0, 128, 128);
//#endif
                        u_aoa_d[u_ai_aa[var0 + 1]].um_b_73(1);
                        u_aoa_f[0].um_a_9(0);
//#if DEV_S40V2AN6101
                        u_aoa_f[0].um_a_52(u_graphics_b, UCls_b.um_a_6(u_ai_aa[var0 + 4]), 64, 35, 17);
                        u_aoa_e[0].um_a_48(u_graphics_b, 1, 2, 96);
                        u_aoa_e[0].um_a_48(u_graphics_b, 0, 108, 96);
//#else
                        u_aoa_f[0].um_a_52(u_graphics_b, UCls_b.um_a_6(u_ai_aa[var0 + 4]), 64, 24, 17);
                        u_aoa_e[0].um_a_48(u_graphics_b, 1, 2, 85);
                        u_aoa_e[0].um_a_48(u_graphics_b, 0, 108, 85);
//#endif
                        u_z_z = false;
                    }

                    if (!var34) {
//#if DEV_S40V2AN6101
                        u_aoa_e[7].um_a_48(u_graphics_b, 0, 64, 90);
                        u_graphics_b.setClip(0, 132, 128, 28);
//#else
                        u_aoa_e[6].um_a_48(u_graphics_b, 0, 64, 78);
                        u_graphics_b.setClip(0, 100, 128, 28);
//#endif
                        u_graphics_b.setColor(0);
//#if DEV_S40V2AN6101
                        u_graphics_b.fillRect(0, 136, 128, 13);
//#else
                        u_graphics_b.fillRect(0, 104, 128, 13);
//#endif
                        u_aoa_b[0].um_a_39(UCls_b.um_a_6(u_i_bh + 174 - 1), 0, -1);
//#if DEV_S40V2AN6101
                        u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_i_bh + 174 - 1), 128 - u_i_W_e, 140, 0);
//#else
                        u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_i_bh + 174 - 1), 128 - u_i_W_e, 108, 0);
//#endif
                        if ((u_i_W_e += 2) >= UCls_a.u_i_c * 3 / 2) {
                            u_i_W_e = 0;
                        }

//#if DEV_S40V2AN6101
                        u_graphics_b.setClip(0, 0, 128, 160);
//#else
                        u_graphics_b.setClip(0, 0, 128, 128);
//#endif
                    }
                }
        }
    }

    private static int um_b_70() {
        for (int var0 = 0; var0 < 15; var0++) {
            if (u_ab_a_e[var0] < 0) {
                return var0;
            }
        }

        return 0;
    }

    private static int um_a_64(byte[] var0, int var1, int var2) {
        var0[var1++] = (byte)var2;
        var0[var1++] = (byte)(var2 >>> 8);
        var0[var1++] = (byte)(var2 >>> 16);
        var0[var1++] = (byte)(var2 >> 24);
        return var1;
    }

    private static int um_a_62(byte[] var0, int var1) {
        return var0[var1++] & 0xFF | (var0[var1++] & 0xFF) << 8 | (var0[var1++] & 0xFF) << 16 | (var0[var1] & 0xFF) << 24;
    }

    private static void closeRecordStore() {
        if (u_recordStore_a != null) {
            try {
                u_recordStore_a.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            u_recordStore_a = null;
        }
    }

    private static void um_b_80(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    private static byte[] um_a_37(String var0) throws Exception {
        byte[] var1 = null;

        try {
            um_b_80(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
            }
        } catch (RecordStoreException var2) {
            var1 = null;
        }

        closeRecordStore();
        return var1;
    }

    private static void um_i_114(int var0) {
        u_i_bb = 35;
        u_i_bc = var0;
    }

    private static void um_q_127() {
        byte[] var0;
        (var0 = new byte[48])[0] = (byte)u_i_d_e;
        um_a_64(var0, 3, u_i_bd);
        um_a_64(var0, 7, u_i_be);
        um_a_64(var0, 12, u_ai_Q[0]);
        um_a_64(var0, 16, u_ai_Q[1]);
        um_a_64(var0, 20, u_ai_Q[2]);
        um_a_64(var0, 24, u_ai_R[0]);
        um_a_64(var0, 28, u_ai_R[1]);
        um_a_64(var0, 32, u_ai_R[2]);
        var0[36] = (byte)(u_az_b_e[0] ? 1 : 0);
        var0[37] = (byte)(u_az_b_e[1] ? 1 : 0);
        var0[38] = (byte)(u_az_b_e[2] ? 1 : 0);
        int var1 = 0;

        for (int var2 = 0; var2 < u_aab_b_e.length; var2++) {
            for (int var3 = 0; var3 < u_aab_b_e[var2].length; var3++) {
                var0[var1 + 39] = u_aab_b_e[var2][var3];
                var1++;
            }
        }

        var0[11] = (byte)(u_z_A ? 1 : 0);
        byte[] var4 = var0;
        String var5 = "FerrariGT";

        try {
            try {
                um_b_80(var5);
            } catch (Exception var6) {
                u_recordStore_a = null;
                return;
            }

            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var4, 0, var4.length);
            } else {
                u_recordStore_a.addRecord(var4, 0, var4.length);
            }
        } catch (RecordStoreException var7) {
        }

        closeRecordStore();
    }

    private static void um_b_85(boolean var0) {
        u_i_bd = 0;
        u_i_be = 0;

        try {
            if (var0) {
                byte[] var1;
                if ((var1 = um_a_37("FerrariGT")) == null) {
                    um_q_127();
                } else {
                    u_i_d_e = var1[0];
                    u_z_A = var1[11] == 1;
                    u_i_bd = um_a_62(var1, 3);
                    u_i_be = um_a_62(var1, 7);
                    u_ai_Q[0] = um_a_62(var1, 12);
                    u_ai_Q[1] = um_a_62(var1, 16);
                    u_ai_Q[2] = um_a_62(var1, 20);
                    u_ai_R[0] = um_a_62(var1, 24);
                    u_ai_R[1] = um_a_62(var1, 28);
                    u_ai_R[2] = um_a_62(var1, 32);
                    u_az_b_e[0] = var1[36] == 1;
                    u_az_b_e[1] = var1[37] == 1;
                    u_az_b_e[2] = var1[38] == 1;
                    int var2 = 0;

                    for (int var3 = 0; var3 < u_aab_b_e.length; var3++) {
                        for (int var4 = 0; var4 < u_aab_b_e[var3].length; var4++) {
                            u_aab_b_e[var3][var4] = var1[var2 + 39];
                            var2++;
                        }
                    }
                }
            }
        } catch (Exception var5) {
        }

        um_j_116(0);
        um_k_118(0);
        u_az_b_e[0] = true;
        u_az_b_e[1] = true;
        if (u_aab_b_e[0][0] == 0) {
            u_aab_b_e[0][0] = 1;
        }

        if (u_aab_b_e[1][0] == 0) {
            u_aab_b_e[1][0] = 1;
        }
    }

    private static void um_j_116(int var0) {
        u_i_bd |= 1 << var0;
        um_q_127();
    }

    private static boolean isImageEffectEnabled(int var0) {
        return (u_i_bd & 1 << var0) != 0;
    }

    private static void um_k_118(int var0) {
        u_i_be |= 1 << var0;
        um_q_127();
    }

    private static void um_a_46(String var0, boolean var1, int var2, int var3, int var4) {
//#if DEV_S40V2AN6101
        u_aoa_e[8].um_a_48(u_graphics_b, 0, var1 ? 7 : 0, var3 - 1);
//#else
        u_aoa_e[7].um_a_48(u_graphics_b, 0, var1 ? 7 : 0, var3 - 1);
//#endif
        u_aoa_f[0].um_b_74(var4);
        if (u_z_r) {
            u_aoa_f[0].u_i_b = 2;
        }

//#if DEV_S40V2AN6101
        u_graphics_a.setClip(16, 0, 48, 160);
//#else
        u_graphics_a.setClip(16, 0, 48, 128);
//#endif
        u_aoa_f[0].um_a_39(var0, -1, -1);
        if (45 < UCls_a.u_i_c && var1) {
            var2 = 15 + u_i_bf;
            if (--u_i_bf < -60) {
                u_i_bf = 20;
            }
        } else if (45 < UCls_a.u_i_c) {
            var0 = var0.substring(0, 4) + "...";
            u_i_bf = 20;
        }

        u_aoa_f[0].um_b_84(u_graphics_a, var0, var2 + 10 - 10, var3 + 1, 20);
//#if DEV_S40V2AN6101
        u_graphics_a.setClip(0, 0, 128, 160);
//#else
        u_graphics_a.setClip(0, 0, 128, 128);
//#endif
        if (u_z_r) {
            u_aoa_f[0].um_b_74(var4);
        }
    }

    private static void um_c_93(int var0, int var1, int var2) {
        int[] var3;
        (var3 = new int[1])[0] = -1;
        um_a_24(var0, var1, var3);
    }

    private static void um_a_24(int var0, int var1, int[] var2) {
        u_str_f_e = UCls_b.um_a_6(var1);
        u_aoa_f[0].um_a_35(u_str_f_e);
        u_astr_a_e = new String[var2.length];

        for (int var3 = 0; var3 < u_astr_a_e.length; var3++) {
            u_astr_a_e[var3] = UCls_b.um_a_6(var2[var3]);
        }
    }

    private static void um_c_98(boolean var0) {
        if (u_aoa_d[3] != null) {
//#if DEV_S40V2AN6101
            u_graphics_b.fillRect(0, 0, 128, 160);
            u_graphics_b.setClip(0, 20, 128, 140);
//#else
            u_graphics_b.fillRect(0, 0, 128, 128);
            u_graphics_b.setClip(0, 20, 128, 108);
//#endif
            u_aoa_d[3].um_b_83(u_graphics_a, 0, 0, 0, 0);
//#if DEV_S40V2AN6101
            u_graphics_b.setClip(0, 0, 128, 160);
//#else
            u_graphics_b.setClip(0, 0, 128, 128);
//#endif
        }

        u_graphics_b.setColor(0);
        u_graphics_b.fillRect(0, 0, 128, 13);
        u_graphics_b.setColor(6293504);
        u_graphics_b.drawLine(0, 13, 128, 13);
        u_graphics_b.setColor(10489864);
        u_graphics_b.drawLine(0, 14, 128, 14);
        u_graphics_b.setColor(14155776);
        u_graphics_b.drawLine(0, 15, 128, 15);
        u_graphics_b.setColor(16711680);
        u_graphics_b.fillRect(0, 16, 128, 4);
        u_aoa_f[0].um_a_9(0);
        u_aoa_f[0].um_a_52(u_graphics_b, u_str_f_e, 64, 12, 3);
        if (var0) {
//#if DEV_S40V2AN6101
            u_aoa_e[8].um_a_48(u_graphics_b, 0, 0, 48);
//#else
            u_aoa_e[7].um_a_48(u_graphics_b, 0, 0, 48);
//#endif
            u_aoa_f[0].um_a_9(1);
            u_aoa_f[0].um_a_52(u_graphics_b, u_astr_a_e[0], 8, 49, 20);
        }
    }

    private static void um_r_128() {
        try {
            if (!UCls_b.um_a_10(0) && !UCls_b.um_a_10(4)) {
                UCls_b.um_f_107();
//#if DEV_S40V2AN6101
                UCls_b.um_h_112(4);
//#else
                UCls_b.um_g_110(4);
//#endif
            }
        } catch (Exception var0) {
        }
    }

    private static void um_l_120(int var0) {
        if (var0 == 0) {
            um_c_93(-1, 31, -1);
            u_i_W_e = 0;
            u_z_z = true;
        }

        if (var0 == 1) {
            int var1 = um_b_70();
            if (um_a_22(0, 3, 5, 7, true) && u_az_b_e[u_ai_t[0]]) {
                u_i_aN = u_ai_t[0];
                u_i_G_e = 0;
                um_e_105(0);
            }

            if (var1 == 14) {
                u_ai_t[0] = u_i_bg;
                um_k_117();
            }

            if (u_i_P_e != 0) {
                u_aoa_b[0].um_a_39(UCls_b.um_a_6(u_ai_t[0] + 176), 0, -1);
                u_i_W_e = UCls_a.u_i_c << 16;
            }
        }

        if (var0 == 2) {
            boolean[] var2 = u_az_b_e;
            if (u_az_a_e[0] || u_z_z | u_z_j) {
                um_c_98(false);
                int[] var3 = new int[]{3684408, 16316664, 15779912, 16310360, 11184810, 12237498};
                int[] var4 = new int[]{36, 42};
                u_aoa_e[0].um_a_48(u_graphics_b, 1, 10, 33);
                u_aoa_e[0].um_a_48(u_graphics_b, 0, 96, 33);

                for (int var5 = 0; var5 < 3; var5++) {
                    int var6;
                    int var7 = ((var6 = (var5 - u_ai_t[0] + 3 + 1) % 3) << 7) / 3 + 21;
                    u_graphics_a.setColor(var3[0]);
//#if DEV_S40V2AN6101
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2, 71 - var4[var6 % 2] / 2, var4[var6 % 2], var4[var6 % 2]);
//#else
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2, 60 - var4[var6 % 2] / 2, var4[var6 % 2], var4[var6 % 2]);
//#endif
                    u_graphics_a.setColor(var3[1]);
//#if DEV_S40V2AN6101
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 1, 71 - var4[var6 % 2] / 2 + 1, var4[var6 % 2] - 2, var4[var6 % 2] - 2);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 2, 71 - var4[var6 % 2] / 2 + 2, var4[var6 % 2] - 4, var4[var6 % 2] - 4);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 3, 71 - var4[var6 % 2] / 2 + 3, var4[var6 % 2] - 6, var4[var6 % 2] - 6);
//#else
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 1, 60 - var4[var6 % 2] / 2 + 1, var4[var6 % 2] - 2, var4[var6 % 2] - 2);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 2, 60 - var4[var6 % 2] / 2 + 2, var4[var6 % 2] - 4, var4[var6 % 2] - 4);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 3, 60 - var4[var6 % 2] / 2 + 3, var4[var6 % 2] - 6, var4[var6 % 2] - 6);
//#endif
                    u_graphics_a.setColor(var3[2 + 2 * (var2[var5] ? 0 : 1)]);
//#if DEV_S40V2AN6101
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 4, 71 - var4[var6 % 2] / 2 + 4, var4[var6 % 2] - 8, var4[var6 % 2] - 8);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 5, 71 - var4[var6 % 2] / 2 + 5, var4[var6 % 2] - 10, var4[var6 % 2] - 10);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 6, 71 - var4[var6 % 2] / 2 + 6, var4[var6 % 2] - 12, var4[var6 % 2] - 12);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 7, 71 - var4[var6 % 2] / 2 + 7, var4[var6 % 2] - 14, var4[var6 % 2] - 14);
//#else
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 4, 60 - var4[var6 % 2] / 2 + 4, var4[var6 % 2] - 8, var4[var6 % 2] - 8);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 5, 60 - var4[var6 % 2] / 2 + 5, var4[var6 % 2] - 10, var4[var6 % 2] - 10);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 6, 60 - var4[var6 % 2] / 2 + 6, var4[var6 % 2] - 12, var4[var6 % 2] - 12);
                    u_graphics_a.drawRect(var7 - var4[var6 % 2] / 2 + 7, 60 - var4[var6 % 2] / 2 + 7, var4[var6 % 2] - 14, var4[var6 % 2] - 14);
//#endif
                    u_graphics_a.setColor(var3[3 + 2 * (var2[var5] ? 0 : 1)]);
//#if DEV_S40V2AN6101
                    u_graphics_a.fillRect(var7 - var4[var6 % 2] / 2 + 8, 71 - var4[var6 % 2] / 2 + 8, var4[var6 % 2] - 15, var4[var6 % 2] - 15);
//#else
                    u_graphics_a.fillRect(var7 - var4[var6 % 2] / 2 + 8, 60 - var4[var6 % 2] / 2 + 8, var4[var6 % 2] - 15, var4[var6 % 2] - 15);
//#endif
                    u_aoa_b[0].um_b_74(var2[var5] ? 1 : 0);
//#if DEV_S40V2AN6101
                    u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(var5 + 28), var7, 71, 3);
//#else
                    u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(var5 + 28), var7, 60, 3);
//#endif
                }

//#if DEV_S40V2AN6101
                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 160 - u_aoa_e[1].um_b_73(0) - 18);
//#else
                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 128 - u_aoa_e[1].um_b_73(0) - 18);
//#endif
                if (var2[u_ai_t[0]]) {
                    um_i_114(33);
                } else {
                    um_i_114(10);
                }

                u_z_z = false;
                u_az_a_e[0] = false;
            }

            if (!var2[u_ai_t[0]]) {
//#if DEV_S40V2AN6101
                u_graphics_b.setClip(0, 136, 128, 24);
//#else
                u_graphics_b.setClip(0, 104, 128, 24);
//#endif
                u_graphics_b.setColor(0);
//#if DEV_S40V2AN6101
                u_graphics_b.fillRect(0, 136, 128, 13);
//#else
                u_graphics_b.fillRect(0, 104, 128, 13);
//#endif
                u_aoa_b[0].um_a_39(UCls_b.um_a_6(u_ai_t[0] + 176), 0, -1);
//#if DEV_S40V2AN6101
                u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_ai_t[0] + 176), 128 - u_i_W_e, 140, 0);
//#else
                u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_ai_t[0] + 176), 128 - u_i_W_e, 108, 0);
//#endif
                if ((u_i_W_e += 2) >= UCls_a.u_i_c * 3 / 2) {
                    u_i_W_e = 0;
                }

//#if DEV_S40V2AN6101
                u_graphics_b.setClip(0, 0, 128, 160);
//#else
                u_graphics_b.setClip(0, 0, 128, 128);
//#endif
            }
        }
    }

    private static void um_m_122(int var0) {
        if (var0 == 0) {
            um_c_93(-1, 149, -1);
            u_ai_t[0] = 0;
            u_z_z = true;
        }

        if (var0 == 1) {
            int var1 = um_b_70();
            if (um_a_22(0, u_ai_M.length, 3, 9, true)) {
                um_e_105(u_ai_t[0]);
                switch (u_ai_t[0]) {
                    case 0:
                        u_i_c_e = 6;
                        break;
                    case 1:
                        u_i_c_e = 2;
                        break;
                    case 2:
                        u_i_c_e = 7;
                        u_ai_a_e[20] = 0;
                        break;
                    case 3:
                        u_i_c_e = 8;
                        u_ai_S[0] = 0;
                        u_ai_S[1] = 0;
                        u_ai_S[2] = 0;
                        u_ai_S[3] = 0;
                }
            }

            if (var1 == 14) {
                u_ai_t[0] = 3;
                um_k_117();
            }
        }

        if (var0 == 2) {
            if (u_az_a_e[0] || u_z_z | u_z_j) {
                um_c_98(false);

                for (int var2 = 0; var2 < u_ai_N.length; var2++) {
                    byte var3 = 0;
                    if (var2 == u_ai_t[0]) {
                        var3 = 1;
                    }

                    um_a_46(UCls_b.um_a_6(u_ai_N[var2]), var2 == u_ai_t[0], 15, 35 + var2 * 18, var3);
                }

//#if DEV_S40V2AN6101
                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 160 - u_aoa_e[1].um_b_73(0) - 10);
//#else
                u_aoa_e[1].um_a_48(u_graphics_b, 0, 128 - u_aoa_e[1].um_a_5(0) - 5, 128 - u_aoa_e[1].um_b_73(0) - 10);
//#endif
                um_i_114(33);
                u_z_z = false;
                u_az_a_e[0] = false;
            }

            um_a_46(UCls_b.um_a_6(u_ai_N[u_ai_t[0]]), true, 15, 35 + u_ai_t[0] * 18, 1);
        }
    }

    private static void um_n_124(int var0) {
        if (var0 == 0) {
            um_c_93(-1, 154, -1);
            u_i_W_e = 0;
            u_z_z = true;
        }

        if (var0 == 1) {
            int var1 = um_b_70();
            if (um_a_22(0, u_aai_f.length, 5, 7, true) && u_aab_b_e[u_i_aN][u_ai_t[0]] > 0) {
                um_r_128();
                u_i_aO = u_ai_t[0];
                u_i_F_e = u_aai_f[u_ai_t[0]][0];
                u_z_m = true;
                u_ai_S[0] = 0;
                u_ai_S[1] = 0;
                u_ai_S[2] = 0;
                u_ai_S[3] = 0;
                u_i_aP = 0;
                um_g_110(28);
            }

            if (var1 == 14) {
                u_ai_t[0] = u_i_aN;
                um_g_110(43);
            }
        }

        if (var0 == 2) {
            byte[] var2 = u_aab_b_e[u_i_aN];
            if (u_az_a_e[0] || u_z_z | u_z_j) {
                um_c_98(false);
                u_i_W_e = 0;
                u_aoa_e[0].um_a_48(u_graphics_b, 1, 0, 33);
                u_aoa_e[0].um_a_48(u_graphics_b, 0, 111, 33);
                u_aoa_b[0].um_b_74(var2[u_ai_t[0]] > 0 ? 1 : 0);
//#if DEV_S40V2AN6101
                u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(157 + u_ai_t[0]), 64, 37, 3);
                var0 = 80;
//#else
                u_aoa_b[0].um_b_84(u_graphics_a, UCls_b.um_a_6(157 + u_ai_t[0]), 64, 30, 3);
                var0 = 64;
//#endif

                for (int var3 = 0; var3 < u_aai_f[u_ai_t[0]].length; var3++) {
                    var0 = Math.min(var0, u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][var3] * 9 + 1]].um_b_73(1));
                }

                var0 = (var0 << 1) / 3;
                if (u_aai_f[u_ai_t[0]].length == 1) {
//#if DEV_S40V2AN6101
                    u_graphics_a.setClip(44, 67, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][0] * 9 + 1]].um_b_83(u_graphics_a, 1, 64, var0 + 67 + 15, 0);
//#else
                    u_graphics_a.setClip(44, 60, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][0] * 9 + 1]].um_b_83(u_graphics_a, 1, 64, var0 + 60 + 15, 0);
//#endif
                } else if (u_aai_f[u_ai_t[0]].length >= 2) {
//#if DEV_S40V2AN6101
                    u_graphics_a.setClip(20, 67, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][0] * 9 + 1]].um_b_83(u_graphics_a, 1, 39, var0 + 67 + 15, 0);
                    u_graphics_a.setClip(69, 67, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][1] * 9 + 1]].um_b_83(u_graphics_a, 1, 88, var0 + 67 + 15, 0);
//#else
                    u_graphics_a.setClip(20, 60, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][0] * 9 + 1]].um_b_83(u_graphics_a, 1, 39, var0 + 60 + 15, 0);
                    u_graphics_a.setClip(69, 60, 39, var0);
                    u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][1] * 9 + 1]].um_b_83(u_graphics_a, 1, 88, var0 + 60 + 15, 0);
//#endif
                    if (u_aai_f[u_ai_t[0]].length == 3) {
//#if DEV_S40V2AN6101
                        u_graphics_a.setClip(44, var0 + 32, 39, var0);
                        u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][2] * 9 + 1]].um_b_83(u_graphics_a, 1, 64, 32 + (var0 << 1), 0);
//#else
                        u_graphics_a.setClip(44, var0 + 25, 39, var0);
                        u_aoa_d[u_ai_aa[u_aai_f[u_ai_t[0]][2] * 9 + 1]].um_b_83(u_graphics_a, 1, 64, 25 + (var0 << 1), 0);
//#endif
                    }
                }

//#if DEV_S40V2AN6101
                u_graphics_a.setClip(0, 0, 128, 160);
//#else
                u_graphics_a.setClip(0, 0, 128, 128);
//#endif
                if (var2[u_ai_t[0]] > 0) {
                    um_i_114(33);
                } else {
                    um_i_114(10);
                }

                u_z_z = false;
                u_az_a_e[0] = false;
            }

            if (var2[u_ai_t[0]] == 0) {
//#if DEV_S40V2AN6101
                u_aoa_e[7].um_a_48(u_graphics_b, 0, 64, 80);
                u_graphics_b.setClip(0, 136, 128, 24);
//#else
                u_aoa_e[6].um_a_48(u_graphics_b, 0, 64, 64);
                u_graphics_b.setClip(0, 104, 128, 24);
//#endif
                u_graphics_b.setColor(0);
//#if DEV_S40V2AN6101
                u_graphics_b.fillRect(0, 136, 128, 13);
//#else
                u_graphics_b.fillRect(0, 104, 128, 13);
//#endif
                u_aoa_b[0].um_a_39(UCls_b.um_a_6(u_ai_t[0] + 174 - 1), 0, -1);
//#if DEV_S40V2AN6101
                u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_ai_t[0] + 174 - 1), 128 - u_i_W_e, 140, 0);
//#else
                u_aoa_b[0].um_b_84(u_graphics_b, UCls_b.um_a_6(u_ai_t[0] + 174 - 1), 128 - u_i_W_e, 108, 0);
//#endif
                if ((u_i_W_e += 2) >= UCls_a.u_i_c * 3 / 2) {
                    u_i_W_e = 0;
                }

//#if DEV_S40V2AN6101
                u_graphics_b.setClip(0, 0, 128, 160);
//#else
                u_graphics_b.setClip(0, 0, 128, 128);
//#endif
                return;
            }

            if (u_aab_b_e[u_i_aN][u_ai_t[0]] == 2 && !u_z_x) {
//#if DEV_S40V2AN6101
                u_aoa_e[9].um_a_48(u_graphics_b, 0, 64, 52);
//#else
                u_aoa_e[8].um_a_48(u_graphics_b, 0, 64, 45);
//#endif
            }
        }
    }

    static {
        int[] var0 = null;
        ;
        ;
        ;
        ;
        ;
        ;
        ;
        ;
        ;
        ;
        ;
        int[][] var1 = new int[][]{{16316664, 15790320, 10531000, 11053232}, {16304128, 16304128, 16304128, 16310288}, {51200, 51200, 57360, 57360}};
        byte[][][] var2 = new byte[][][]{
            {{30, 30}, {20, 20}, {10, 10}},
            {{40, 40}, {60, 60}, {80, 80}},
            {{20, 20}, {30, 30}, {50, 50}},
            {{20, 20}, {40, 40}, {60, 60}},
            {{20, 20}, {30, 30}, {40, 40}},
            {{60, 60}, {80, 80}, {100, 100}}
        };
        ;
        var0 = new int[]{5, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 5000, 10000, 15000, 20000, 30000, 50000};
        int[][] var3 = new int[][]{
            {2},
            {5},
            {7},
            {37, 0, 300},
            {2},
            {39, 0, 300},
            {150, 0, 300},
            {33},
            {5},
            {150, 0, 300},
            {2},
            {30},
            {40, 89, 100, 300, 90, 139, -1, -1, 140, 179, 150, 290},
            {39, 0, 300},
            {2},
            {43, 0, 300},
            {200, 0, 300},
            {20},
            {5},
            {200, 0, 300},
            {2},
            {22},
            {40, 89, 100, 300, 90, 139, -1, -1, 140, 179, 150, 290},
            {42, 0, 300},
            {95, 0, 300},
            {5},
            {300, 0, 300},
            {95, 0, 300}
        };
        var0 = new int[]{2, 4, 8, 10, 11};
        var0 = new int[]{10, 8, 4, 2, 11};
        var0 = new int[]{
            0,
            0,
            2,
            20,
            2,
            1,
            -1,
            -1,
            -1,
            1,
            0,
            0,
            30,
            0,
            1,
            -1,
            -1,
            -1,
            2,
            0,
            1,
            50,
            2,
            1,
            3,
            -1,
            -1,
            3,
            0,
            2,
            80,
            -1,
            -1,
            -1,
            -1,
            -1,
            4,
            0,
            0,
            60,
            3,
            -1,
            -1,
            -1,
            -1,
            5,
            0,
            1,
            90,
            2,
            -1,
            -1,
            -1,
            -1
        };
        var0 = new int[]{1, 217, 2, 218, 0, 220};
        var0 = new int[]{16711680, 16773632, 16777215, 0};
    }
}
