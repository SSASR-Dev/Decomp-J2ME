import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public final class UCls_d extends Canvas implements Runnable {
    static int[] u_ai_a_d;
    static int[] u_ai_b_d;
    static int[] u_ai_c_d;
    static int[] u_ai_d_d;
    static int[] u_ai_e_d;
    static int[][] u_aai_a_d;
    static int u_i_a_d = 3;
    static int[][] u_aai_b;
    static int u_i_b_d = 4;
    static int[][] u_aai_c;
    static int[] u_ai_f_d;
    static boolean u_z_a_d = false;
    static Graphics u_graphics_a = null;
    static Graphics u_graphics_b = null;
    static long u_j_a_d;
    static int u_i_c_d = 3;
    static byte[] u_ab_a_d;
    static byte[] u_ab_b_d;
    static boolean u_z_b_d;
    static boolean u_z_c_d;
    static boolean u_z_d_d = false;
    static long u_j_b;
    static boolean u_z_e_d = false;
    static int u_i_d_d = 0;
    static int u_i_e_d = 0;
    private static long u_j_l = 0L;
    static long u_j_c = 0L;
    static long u_j_d;
    static long u_j_e;
    static boolean u_z_f_d = false;
    static int u_i_f_d;
    static int u_i_g_d;
    static int u_i_h_d;
    static int u_i_i_d;
    static byte u_b_a_d;
    static boolean u_z_g_d;
    static boolean u_z_h_d;
    static int u_i_j_d;
    static Graphics u_graphics_c;
    static Image u_image_a;
    static Graphics u_graphics_d = null;
    static int u_i_k_d;
    static long u_j_f;
    static Image u_image_b;
    static Image u_image_c;
    static String u_str_a_d;
    static int[] u_ai_g_d;
    static int u_i_l_d;
    static boolean u_z_i_d;
    static boolean[] u_az_a_d;
    static int[] u_ai_h_d;
    static int u_i_m_d;
    static int u_i_n_d;
    static byte[] u_ab_c_d;
    static int u_i_o_d;
    static int[] u_ai_i_d = new int[3];
    static int u_i_p_d;
    static boolean u_z_j;
    static boolean u_z_k;
    static int u_i_q_d = 0;
    static int[] u_ai_j_d;
    static String u_str_b;
    static int u_i_r_d;
    static int u_i_s_d;
    static int u_i_t_d;
    static boolean u_z_l;
    static byte u_b_b_d;
    static int u_i_u_d;
    static int u_i_v_d;
    static byte[][][] u_aaab_a;
    static int[][][] u_aaai_a;
    static int[] u_ai_k_d;
    static int u_i_w_d = 0;
    static int u_i_x_d = -1;
    static int u_i_y_d;
    static boolean u_z_m = true;
    static int u_i_z_d;
    static int u_i_A_d;
    static long u_j_g;
    static int u_i_B_d;
    static int u_i_C_d;
    static int u_i_D_d;
    static boolean u_z_n;
    static boolean u_z_o;
    static UCls_a[] u_aoa_a;
    static UCls_a[] u_aoa_b;
    static int[] u_ai_l_d;
    static byte[][] u_aab_a_d;
    static Image[][] u_aaimage_a_d;
    static int[][] u_aai_d;
    static int u_i_E_d;
    static Image u_image_d;
    static Graphics u_graphics_e;
    static int u_i_F_d;
    static int u_i_G_d;
    static UCls_a[] u_aoa_c;
    static short[][] u_aas_a;
    static short[][] u_aas_b;
    static int u_i_H_d;
    static int u_i_I_d;
    static int u_i_J_d;
    static int u_i_K_d;
    static int u_i_L_d;
    static int u_i_M_d;
    static int u_i_N_d;
    static int u_i_O_d;
    static int u_i_P_d;
    static int u_i_Q_d;
    static int u_i_R_d;
    static int u_i_S_d;
    static int u_i_T_d;
    static int u_i_U_d;
    static int[] u_ai_m;
    static UCls_a u_oa_a_d;
    static int u_i_V_d;
    static int u_i_W_d;
    static int u_i_X_d;
    static int u_i_Y_d;
    static int u_i_Z_d;
    static int u_i_aa_d;
    static int u_i_ab;
    static int u_i_ac;
    static int u_i_ad;
    static int u_i_ae;
    static int u_i_af;
    static int u_i_ag;
    static int u_i_ah;
    static int u_i_ai;
    static int u_i_aj;
    static byte u_b_c_d;
    static int u_i_ak;
    static int u_i_al;
    static int u_i_am;
    static int u_i_an;
    static int u_i_ao;
    static int[] u_ai_n;
    static int[] u_ai_o;
    static byte[] u_ab_d_d;
    static int u_i_ap;
    static int u_i_aq;
    static int u_i_ar;
    static byte[] u_ab_e_d;
    static short[][][] u_aaas_a;
    static short[][] u_aas_c;
    static int u_i_as;
    static int[] u_ai_p;
    static int[][] u_aai_e;
    static byte[] u_ab_f_d;
    static short[][] u_aas_d;
    static short[][] u_aas_e;
    static int[] u_ai_q;
    static int[] u_ai_r;
    static int u_i_at;
    static int[] u_ai_s;
    static int[] u_ai_t;
    static int[] u_ai_u;
    static int u_i_au;
    static byte[] u_ab_g_d;
    static short[] u_as_a_d;
    static byte[] u_ab_h_d;
    static short[] u_as_b_d;
    static short[] u_as_c_d;
    static short[] u_as_d_d;
    static byte[] u_ab_i_d;
    static int[] u_ai_v;
    static int[] u_ai_w;
    static int[] u_ai_x;
    static int[] u_ai_y;
    static int[] u_ai_z;
    static int[] u_ai_A;
    static int[] u_ai_B;
    static int[] u_ai_C;
    static int[] u_ai_D;
    static int[] u_ai_E;
    static int[] u_ai_F;
    static int[] u_ai_G;
    static short[] u_as_e_d;
    static UCls_c[][] u_aaoc_a;
    static int u_i_av;
    static int[] u_ai_H;
    static int[] u_ai_I;
    static int[] u_ai_J;
    static int u_i_aw;
    static int u_i_ax;
    static int u_i_ay;
    static int u_i_az;
    static int u_i_aA;
    static int u_i_aB;
    static int u_i_aC;
    static int u_i_aD;
    static int u_i_aE;
    static int u_i_aF;
    static int u_i_aG;
    static int u_i_aH;
    static int[] u_ai_K;
    static int[] u_ai_L;
    static int[] u_ai_M;
    static int u_i_aI;
    static int u_i_aJ;
    static UCls_c u_oc_a;
    static UCls_c u_oc_b;
    static int u_i_aK;
    static int u_i_aL;
    static int[][] u_aai_f = new int[40][2];
    static int u_i_aM;
    static int u_i_aN;
    static boolean u_z_p;
    static int u_i_aO;
    static int u_i_aP;
    static boolean u_z_q = true;
    static boolean u_z_r = false;
    static int[] u_ai_N;
    static int[] u_ai_O;
    static int[][] u_aai_g = new int[][]{{0}, {0, 1}, {1, 2}};
    static int u_i_aQ;
    static int u_i_aR;
    static boolean u_z_s = false;
    static int[] u_ai_P = new int[]{1300, 800, 400};
    static int[] u_ai_Q = new int[]{10, 10, 10};
    static int[] u_ai_R = new int[3];
    static int[] u_ai_S = new int[3];
    static int[] u_ai_T = new int[]{0, 0, 0, 0};
    static int[] u_ai_U = new int[]{0, 0, 0, 0};
    static int[] u_ai_V = new int[]{0, 9, 14, 16, 21, 27, 29, 500};
    static int u_i_aS = 0;
    static int u_i_aT = 0;
    static int u_i_aU = 0;
    static int u_i_aV = 2;
    static long u_j_h = 0L;
    static boolean u_z_t = false;
    static int u_i_aW = 0;
    static int u_i_aX;
    static int u_i_aY;
    static boolean u_z_u = true;
    static int u_i_aZ;
    static boolean[] u_az_b = new boolean[3];
    static byte[][] u_aab_b_d = new byte[3][u_aai_g.length];
    static final int[] u_ai_W = new int[]{0, 1, 1, 1, 1, 0, 1, 1, 1};
    static final short[] u_as_f = new short[]{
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
    static final char[] u_ac_a = new char[12];
    static boolean[] u_az_c = null;
    static boolean u_z_v = true;
    static int[] u_ai_X = null;
    static int u_i_ba;
    static int u_i_bb;
    static int u_i_bc;
    static int u_i_bd;
    static int u_i_be;
    static int u_i_bf;
    static int u_i_bg = 0;
    static int u_i_bh = 0;
    static int u_i_bi = 0;
    private static String u_str_e;
    private static long u_j_m;
    String u_str_c = "";
    String u_str_d = "";
    int u_i_bj = 0;
    int u_i_bk = 0;
    static long u_j_i = 0L;
    static boolean u_z_w = false;
    int u_i_bl = 0;
    static int u_i_bm = 0;
    static boolean u_z_x = false;
    static int[] u_ai_Y = new int[]{0, 0, 0, 0};
    static int[] u_ai_Z = new int[]{0, 0, 0, 0};
    boolean u_z_y = false;
    int u_i_bn = 0;
    static byte[] u_ab_j_d = new byte[]{0, 10, 30, 40, 20, 60, 30, 30, 30, 50, 40, 50, 30, 40, 40, 50, 50, 50, 50, 50};
    static long u_j_j;
    static long u_j_k;
    static int u_i_bo;
    public static int u_i_bp;
    public static boolean u_z_z;
    public static boolean u_z_A;
    public static int u_i_bq;
    public static int u_i_br;
    static int u_i_bs;
    static int u_i_bt;
    static int u_i_bu;
    static int u_i_bv;
    static UCls_a[] u_aoa_d = new UCls_a[4];
    static UCls_a[] u_aoa_e;
    static boolean u_z_B = false;
    static UCls_a[] u_aoa_f = u_aoa_c;
    private static RecordStore u_recordStore_a;
    public static int u_i_bw = 10;
    public static int u_i_bx = 10;
    private static int u_i_bD;
    private static int u_i_bE;
    private static boolean u_z_C;
    public static int[] u_ai_aa = new int[]{21, 21, 21, 21, 21, 21};
    public static int[] u_ai_ab = new int[]{220, 0, 0, 0, 171, 3, 2976, 0, 0, 221, 1, 0, 1, 172, 0, 0, 2705603, -753, 222, 2, 0, 2, 173, 0, 0, 745514, -800};
    static int u_i_by = 20;
    private static int[] u_ai_ac = new int[]{204, 0, 1, -1, -1, 202, 1, 2, 200000, 150000, 203, 2, 3, 950000, 700000, 205, 3, 4, 200000, 150000};
    private static int[] u_ai_ad = new int[]{
        1984, 1506, 289, 4943, 58, 6, 2004, 1350, 315, 4307, 40, 7, 2002, 1255, 360, 5998, 36, 7, 1987, 1100, 324, 2936, 41, 6
    };
    static int u_i_bz;
    private static String u_str_f;
    private static String[] u_astr_a_d;
    private static int u_i_bF;
    static int u_i_bA = 0;
    static int u_i_bB = 0;
    public static int u_i_bC = 0;

    UCls_d() {
        u_ab_a_d = new byte[15];
        u_ab_b_d = new byte[15];
        um_F_6();
        um_a_23(1);
        u_i_g_d = -1;
        u_i_h_d = -1;
        u_i_i_d = -1;
        u_z_g_d = true;
    }

    public final void hideNotify() {
        if (!u_z_d_d) {
            u_z_f_d = false;
            um_d_117();
        }
    }

    public final void showNotify() {
        u_z_f_d = false;
        um_g_143();
        um_e_128();
    }

    private static void um_d_117() {
        if (!u_z_d_d) {
            um_D_4();
            u_z_d_d = true;
            u_z_g_d = true;
            um_g_143();

            try {
                UCls_b.um_d_117();
            } catch (Exception e) {
            }
        }
    }

    private static void um_e_128() {
        u_z_g_d = true;
        u_z_h_d = true;
        um_g_143();
        u_j_l = System.currentTimeMillis();
        if (u_z_d_d) {
            u_z_d_d = false;
        }
    }

    static void um_a_17() {
        u_i_f_d = -1;
    }

    // $VF: Irreducible bytecode was duplicated to produce valid code
    public final void run() {
        try {
            this.setFullScreenMode(true);
            u_z_e_d = true;

            while (u_i_f_d >= 0) {
                u_j_a_d = System.currentTimeMillis();
                if (!u_z_d_d) {
                    this.repaint();
                }

                long var0;
                if ((var0 = System.currentTimeMillis() - u_j_a_d) < 0L) {
                    var0 = -var0;
                }

                while (var0 < 100L) {
                    Thread.yield();
                    if ((var0 = System.currentTimeMillis() - u_j_a_d) < 0L) {
                        var0 = -var0;
                    }
                }

                if (u_i_f_d != 18) {
                    while (System.currentTimeMillis() - u_j_a_d < 100L) {
                        Thread.yield();
                    }
                } else if (u_i_c_d != 0) {
                    while (System.currentTimeMillis() - u_j_a_d < 1000 / u_i_c_d) {
                        Thread.yield();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            u_i_f_d = -1;
        }

        GloftSORA.u_gloftSORA_a.destroyApp(true);
    }

    public final void paint(Graphics g) {
        u_j_e = System.currentTimeMillis() - u_j_d;
        if (u_j_e < 0L) {
            u_j_e = -u_j_e;
        }

        if (u_i_f_d != 4 && u_i_f_d != 29 && u_i_f_d != 10 && u_j_e > 2000L) {
            if (u_z_f_d) {
                if (u_j_k == 0L) {
                    u_j_j = u_j_j + u_j_e;
                }

                this.hideNotify();
                this.showNotify();
            }
        } else if (u_z_f_d && u_j_e > 2000L) {
            switch (u_i_f_d) {
                case 15:
                case 23:
                case 33:
                case 34:
                    u_z_g_d = true;
            }
        }

        u_j_d = System.currentTimeMillis();
        u_z_f_d = true;
        this.um_a_62(g);
    }

    private void um_a_62(Graphics g) {
        if (!u_z_e_d) {
            g.setColor(0);
            g.setClip(0, 0, 176, 208);
            g.fillRect(0, 0, 176, 208);
        } else if (!u_z_d_d) {
            u_j_b = System.currentTimeMillis();
            u_i_e_d = (int)(u_j_b - u_j_l);
            u_j_l = u_j_b;
            u_j_c = u_j_c + u_i_e_d;
            if (u_i_f_d != 32 && u_i_f_d != 35) {
                u_i_d_d++;
            }

            um_f_137();

            try {
                u_graphics_a = g;
                u_graphics_b = g;
                this.um_C_3();
            } catch (Throwable t) {
                t.printStackTrace();
                u_i_f_d = -1;
            }

            System.currentTimeMillis();
            u_z_h_d = false;
            u_z_b_d = u_z_c_d;
            u_z_c_d = false;
        }
    }

    protected final void keyPressed(int var0) {
        byte var1 = um_a_19(var0);
        if (u_ab_b_d[var1] <= 0) {
            if (u_ab_b_d[var1] < 0) {
                u_ab_b_d[var1] = 0;
            }

            if (u_ab_b_d[var1] < 126) {
                u_ab_b_d[var1]++;
            }
        }
    }

    protected final void keyReleased(int var0) {
        byte var1 = um_a_19(var0);
        if (u_ab_b_d[var1] > 0) {
            u_ab_b_d[var1] = (byte)(u_ab_b_d[var1] * -1);
        }
    }

    private static byte um_a_19(int var0) {
        if (var0 == -10) {
            return 0;
        }

        try {
            int var1;
            if ((var1 = GloftSORA.u_od_a.getGameAction(var0)) == 1) {
                return 3;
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
        } catch (Exception e) {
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
        } else if (var0 == -202) {
            return 13;
        } else {
            return (byte)(var0 == -203 ? 14 : 0);
        }
    }

    private static void um_f_137() {
        for (int var0 = 0; var0 < 15; var0++) {
            u_ab_a_d[var0] = u_ab_b_d[var0];
            if (u_ab_b_d[var0] != 0) {
                byte[] bytes;
                int var2;
                byte var3;
                if (u_ab_b_d[var0] < 0) {
                    bytes = u_ab_b_d;
                    var2 = var0;
                    var3 = 0;
                } else {
                    if (u_ab_b_d[var0] >= 126) {
                        continue;
                    }

                    u_ab_b_d[var0]++;
                    if (var0 < 13) {
                        continue;
                    }

                    bytes = u_ab_b_d;
                    var2 = var0;
                    var3 = (byte)(u_ab_b_d[var0] * -1);
                }

                bytes[var2] = var3;
            }
        }
    }

    private static void um_g_143() {
        for (int var0 = 0; var0 < 15; var0++) {
            u_ab_a_d[var0] = 0;
            u_ab_b_d[var0] = 0;
        }
    }

    private static boolean um_a_18() {
        for (int var0 = 1; var0 < 15; var0++) {
            if (u_ab_a_d[var0] < 0) {
                return true;
            }
        }

        return false;
    }

    private static void um_a_23(int var0) {
        u_i_l_d = 1;
        u_i_g_d = u_i_f_d;
        u_i_f_d = var0;
        u_b_a_d = 0;
        u_z_g_d = true;
        u_z_c_d = true;
        if (var0 == 14 && (u_i_g_d != 13 && u_i_g_d != 18 && u_i_g_d != 15 && u_i_g_d != 17 && u_i_g_d != 39 && u_i_g_d != 19 || u_i_g_d == 10)) {
            u_z_m = true;
        }

        u_z_A = true;
    }

    private static void um_a_27(int var0, int var1) {
        um_a_23(var0);
        u_i_h_d = var1;
    }

    private static void um_h_146() {
        um_a_23(u_i_h_d);
    }

    private static void um_i_149() {
        um_a_23(u_i_g_d);
    }

    private static void um_a_31(int var0, int var1, int var2) {
        if (var2 >= 0) {
            if (u_aab_b_d[var0][var2] != 2) {
                u_i_aS |= 1048576;
            }

            u_aab_b_d[var0][var2] = 2;
        }

        if (var0 < 2 && var1 < u_aai_g.length) {
            if (u_aab_b_d[0][var1] == 0) {
                u_aab_b_d[0][var1] = 1;
                u_i_aS |= var1 & 15;
            }

            if (u_aab_b_d[1][var1] == 0) {
                u_aab_b_d[1][var1] = 1;
                u_i_aS |= var1 & 15;
                return;
            }
        } else if (var0 == 2) {
            um_b_85(var0);

            for (int var3 = 0; var3 < u_aab_b_d[var0].length; var3++) {
                if (u_aab_b_d[var0][var3] == 0) {
                    u_aab_b_d[var0][var3] = 1;
                }
            }
        }
    }

    private static void um_b_85(int var0) {
        if (var0 < u_az_b.length && !u_az_b[var0]) {
            u_i_aS |= var0 << 4 & 240;
            u_az_b[var0] = true;
        }
    }

    private static void um_j_152() throws Exception {
        u_ai_N = new int[4];
        u_ai_N[0] = 154;
        u_ai_N[1] = 13;
        u_ai_N[2] = 15;
        u_ai_N[3] = 16;
        u_ai_O = new int[4];
        u_ai_O[0] = 151;
        u_ai_O[1] = 152;
        u_ai_O[2] = 153;
        u_ai_O[3] = 155;
        u_ai_a_d = new int[5];
        u_ai_a_d[0] = 2;
        u_ai_a_d[1] = 3;
        u_ai_a_d[2] = 4;
        u_ai_a_d[3] = 5;
        u_ai_a_d[4] = 10;
        u_ai_b_d = new int[2];
        u_ai_b_d[0] = 22;
        u_ai_b_d[1] = 23;
        u_ai_c_d = new int[6];
        u_ai_c_d[0] = 0;
        u_ai_c_d[1] = 1;
        u_ai_c_d[2] = 2;
        u_ai_c_d[3] = 5;
        u_ai_c_d[4] = 4;
        u_ai_c_d[5] = 6;
        u_ai_d_d = new int[18];
        u_ai_d_d[0] = 46;
        u_ai_d_d[1] = 48;
        u_ai_d_d[2] = 50;
        u_ai_d_d[3] = 52;
        u_ai_d_d[4] = 54;
        u_ai_d_d[5] = 56;
        u_ai_d_d[6] = 58;
        u_ai_d_d[7] = 60;
        u_ai_d_d[8] = 62;
        u_ai_d_d[9] = 64;
        u_ai_d_d[10] = 66;
        u_ai_d_d[11] = 68;
        u_ai_d_d[12] = 70;
        u_ai_d_d[13] = 72;
        u_ai_d_d[14] = 74;
        u_ai_d_d[15] = 76;
        u_ai_d_d[16] = 78;
        u_ai_d_d[17] = 80;
        u_ai_e_d = new int[18];
        u_ai_e_d[0] = 47;
        u_ai_e_d[1] = 49;
        u_ai_e_d[2] = 51;
        u_ai_e_d[3] = 53;
        u_ai_e_d[4] = 55;
        u_ai_e_d[5] = 57;
        u_ai_e_d[6] = 59;
        u_ai_e_d[7] = 61;
        u_ai_e_d[8] = 63;
        u_ai_e_d[9] = 65;
        u_ai_e_d[10] = 67;
        u_ai_e_d[11] = 69;
        u_ai_e_d[12] = 71;
        u_ai_e_d[13] = 73;
        u_ai_e_d[14] = 75;
        u_ai_e_d[15] = 77;
        u_ai_e_d[16] = 79;
        u_ai_e_d[17] = 81;
        u_aai_a_d = new int[21][];
        u_aai_a_d[0] = new int[9];
        u_aai_a_d[0][0] = 14;
        u_aai_a_d[0][1] = 10;
        u_aai_a_d[0][2] = 33;
        u_aai_a_d[0][3] = 13;
        u_aai_a_d[0][4] = 8;
        u_aai_a_d[0][5] = 9;
        u_aai_a_d[0][6] = 10;
        u_aai_a_d[0][7] = 12;
        int length = u_aai_a_d.length;
        u_aai_a_d[13] = new int[7];
        u_aai_a_d[13][0] = 39;
        u_aai_a_d[13][1] = 35;
        u_aai_a_d[13][2] = 33;
        u_aai_a_d[13][3] = length - 3;
        u_aai_a_d[13][4] = length - 3;
        u_aai_a_d[13][5] = 6;
        u_aai_a_d[13][6] = length - 3 + 1;
        u_aai_a_d[length - 3] = new int[4];
        u_aai_a_d[length - 3][0] = 40;
        u_aai_a_d[length - 3][1] = 35;
        u_aai_a_d[length - 3][2] = 33;
        u_aai_a_d[length - 3][3] = 6;
        u_aai_a_d[length - 3 + 1] = new int[7];
        u_aai_a_d[length - 3 + 1][0] = 41;
        u_aai_a_d[length - 3 + 1][1] = 35;
        u_aai_a_d[length - 3 + 1][2] = 33;
        u_aai_a_d[length - 3 + 1][3] = 6;
        u_aai_a_d[length - 3 + 1][4] = 6;
        u_aai_a_d[length - 3 + 1][5] = 6;
        u_aai_a_d[length - 3 + 1][6] = 6;
        u_aai_a_d[length - 3 + 2] = new int[3];
        u_aai_a_d[length - 3 + 2][0] = 42;
        u_aai_a_d[length - 3 + 2][1] = 35;
        u_aai_a_d[length - 3 + 2][2] = 33;
        u_aai_a_d[6] = new int[1];
        u_aai_a_d[6][0] = 43;
        u_aai_a_d[7] = new int[1];
        u_aai_a_d[7][0] = -1;
        u_aai_a_d[8] = new int[6];
        u_aai_a_d[8][0] = 17;
        u_aai_a_d[8][1] = 35;
        u_aai_a_d[8][2] = 33;
        u_aai_a_d[8][3] = 777;
        u_aai_a_d[8][4] = 777;
        u_aai_a_d[8][5] = 12;
        u_aai_a_d[9] = new int[3];
        u_aai_a_d[9][0] = 18;
        u_aai_a_d[9][1] = 35;
        u_aai_a_d[9][2] = 10;
        u_aai_a_d[10] = new int[3];
        u_aai_a_d[10][0] = 19;
        u_aai_a_d[10][1] = 35;
        u_aai_a_d[10][2] = 10;
        u_aai_a_d[12] = new int[6];
        u_aai_a_d[12][0] = 15;
        u_aai_a_d[12][1] = 10;
        u_aai_a_d[12][2] = 33;
        u_aai_a_d[12][3] = -1;
        u_aai_a_d[12][4] = 7;
        u_aai_a_d[12][5] = 14;
        u_aai_a_d[14] = new int[3];
        u_aai_a_d[14][0] = 21;
        u_aai_a_d[14][1] = 10;
        u_aai_a_d[14][2] = 10;
        u_aai_b = new int[3][6];
        u_aai_b[0][0] = 0;
        u_aai_b[0][1] = 220;
        u_aai_b[0][2] = 28;
        u_aai_b[0][3] = 172;
        u_aai_b[0][4] = -25;
        u_aai_b[0][5] = 18;
        u_aai_b[1][0] = 2;
        u_aai_b[1][1] = 221;
        u_aai_b[1][2] = 29;
        u_aai_b[1][3] = 173;
        u_aai_b[1][4] = 0;
        u_aai_b[1][5] = 15;
        u_aai_b[2][0] = 1;
        u_aai_b[2][1] = 222;
        u_aai_b[2][2] = 30;
        u_aai_b[2][3] = 172;
        u_aai_b[2][4] = 32;
        u_aai_b[2][5] = 21;
        u_aai_c = new int[4][3];
        u_aai_c[0][0] = 0;
        u_aai_c[1][0] = 1;
        u_aai_c[2][0] = 2;
        u_aai_c[3][0] = 3;
        u_ai_f_d = new int[4];
        u_ai_f_d[0] = 3;
        u_ai_f_d[1] = 2;
        u_ai_f_d[2] = 7;
        u_ai_f_d[3] = 9;
        UCls_c.u_aai_a_c = (int[][])null;
        u_z_j = false;
        u_z_k = true;
        u_aoa_a = new UCls_a[14];
        u_aoa_b = new UCls_a[10];
        u_aoa_c = new UCls_a[1];
        u_ai_l_d = new int[10000];
        UCls_a.u_ai_b = u_ai_l_d;
        u_ab_c_d = new byte[4];
        u_i_y_d = 1;
        u_ai_j_d = new int[21];
        um_v_177();
        u_i_k_d = 0;
        u_i_aN = 0;
        u_z_p = false;
        UCls_b.um_d_119(13);
    }

    static void um_a_54(String text, int var1) {
        u_i_E_d = 0;
        u_i_F_d = 2;
        u_str_e = text;
        u_j_m = var1;
    }

    private static void um_k_155() {
        if (u_i_F_d >= 0) {
            switch (u_i_F_d) {
                case 0:
                    u_i_E_d = u_j_m > 0L ? (int)u_j_m : 16000;
                    u_j_m = 0L;
                    u_str_e = null;
                    break;
                case 1:
                    u_aoa_c[0].u_i_d = 0;
                    u_aoa_c[0].um_b_98(u_graphics_e, u_str_e, 50, 9, 3);
                    break;
                case 2:
                    u_graphics_e.setColor(2263091);
                    u_graphics_e.fillRect(0, 0, 100, 18);
                    u_graphics_e.setColor(16777215);
                    u_graphics_e.drawRect(1, 1, 97, 15);
            }

            u_i_F_d--;
        }
    }

    private static void um_b_88(int var0, int var1) {
        u_graphics_a.drawImage(u_image_d, var0, var1, 0);
    }

    private static void um_b_90(int var0, int var1, int var2, int var3) {
        int[] ints = new int[4];
        byte[] bytes = UCls_a.u_ab_a;
        UCls_a var6;
        (var6 = u_aoa_a[var1]).um_a_79(ints, var2, 0, 0, 0);
        int var7 = ints[2] - ints[0];
        int var8 = ints[3] - ints[1];
        byte[] bytes2 = new byte[var7 * var8];

        for (int var10 = 0; var10 < bytes2.length; var10++) {
            bytes2[var10] = 0;
        }

        var6.um_a_76(bytes2, var7, var8, var2, -ints[0], -ints[1]);
        byte[] bytes3 = new byte[var3 << 1];
        Image[] images = new Image[var3];
        boolean var13 = (var6.u_ab_g[var2] & 255) == 1
            && var6.u_aaimage_a != null
            && var6.u_aaimage_a[0] != null
            && var6.u_aaimage_a[0][var6.u_ab_j[var6.u_as_a[var2] + 0 << 2] & 0xFF] != null;

        for (int var14 = 0; var14 < var3; var14++) {
            Image[] images2;
            int var16;
            Image image;
            if (var13 && var14 == var3 - 1) {
                images2 = images;
                var16 = var14;
                image = var6.u_aaimage_a[0][var6.u_ab_j[var6.u_as_a[var2] + 0 << 2] & 0xFF];
            } else {
                int var18 = (var14 + 1 << 12) / var3;
                int var19 = var7 * var18 >> 12;
                int var20 = var8 * var18 >> 12;
                if (var19 < 1) {
                    var19 = 1;
                }

                if (var20 < 1) {
                    var20 = 1;
                }

                bytes3[var14 << 1] = (byte)(ints[0] * var18 >> 12);
                bytes3[(var14 << 1) + 1] = (byte)(ints[1] * var18 >> 12);

                for (int var21 = 0; var21 < var20; var21++) {
                    for (int var22 = 0; var22 < var19; var22++) {
                        int var23 = (var22 - (var19 >> 1) << 12) / var18 + (var7 >> 1);
                        int var24 = (var21 - (var20 >> 1) << 12) / var18 + (var8 >> 1);
                        if (var23 < 0) {
                            var23 = 0;
                        }

                        if (var23 >= var7) {
                            var23 = var7 - 1;
                        }

                        if (var24 < 0) {
                            var24 = 0;
                        }

                        if (var24 >= var8) {
                            var24 = var8 - 1;
                        }

                        byte var25 = bytes2[var23 + var24 * var7];
                        bytes[var22 + var21 * var19] = var25;
                    }
                }

                images2 = images;
                var16 = var14;
                image = Image.createImage(var6.um_a_81(var6.u_aai_a[var6.u_i_d], false, var6.u_i_d, bytes, var19, var20, true, 0), 0, UCls_a.u_i_m);
            }

            images2[var16] = image;
        }

        u_aab_a_d[var0] = bytes3;
        u_aaimage_a_d[var0] = images;
    }

    static int um_a_34(int var0, int var1, int var2, int var3, int var4) {
        Object obj = null;
        Image[] images = null;
        Image[][] images2;
        int var8;
        if (6 > var0) {
            if (u_oc_b.u_b_f != 0 && (u_oc_b.u_b_f & 64) == 64 && (u_oc_b.u_b_f & 63) == 8) {
                images = u_aaimage_a_d[6 + (u_oc_b.u_b_f & 63)];
            }

            images2 = u_aaimage_a_d;
            var8 = var0 + u_oc_b.u_i_b_c * 2;
        } else {
            images2 = u_aaimage_a_d;
            var8 = var0;
        }

        int var9 = ((Object[])(obj = images2[var8])).length;
        if (var1 > 4096) {
            var1 = 4096;
        }

        int var10;
        int var11 = (var10 = var9 * var1 - 1 >> 12) << 1;
        byte[] bytes = u_aab_a_d[var0];
        var2 += bytes[var11];
        var3 += bytes[var11 + 1] + 2;
        Image image = (Image)((Object[])obj)[var10];
        u_graphics_a.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), UCls_a.u_ai_a[var4], var2, var3, 0);
        if (6 > var0) {
            Graphics g;
            Image image2;
            byte var16;
            byte var17;
            int var18;
            int var19;
            int var20;
            int var21;
            int var22;
            if (u_oc_b.u_b_f != 0 && (u_oc_b.u_b_f & 64) == 64 && (u_oc_b.u_b_f & 63) == 5) {
                obj = u_aaimage_a_d[6 + (u_oc_b.u_b_f & 63)];
                int[] ints = new int[]{2, 8, 15};
                image = (Image)((Object[])obj)[var10];
                g = u_graphics_a;
                image2 = image;
                var16 = 0;
                var17 = 0;
                var18 = image.getWidth();
                var19 = image.getHeight();
                var20 = UCls_a.u_ai_a[var4];
                var21 = var2 + ints[var10];
                var22 = var3 - 10;
            } else {
                if (u_oc_b.u_b_f == 0 || (u_oc_b.u_b_f & 64) != 64 || (u_oc_b.u_b_f & 63) != 8) {
                    return var10;
                }

                int[] ints2 = new int[]{2, 8, 15};
                image = images[var10];
                g = u_graphics_a;
                image2 = image;
                var16 = 0;
                var17 = 0;
                var18 = image.getWidth();
                var19 = image.getHeight();
                var20 = UCls_a.u_ai_a[var4];
                var21 = var2 + ints2[var10];
                var22 = var3;
            }

            g.drawRegion(image2, var16, var17, var18, var19, var20, var21, var22, 0);
        }

        return var10;
    }

    private static void um_c_111(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = u_graphics_a.getClipX()) + u_graphics_a.getClipWidth();
        int var6;
        int var7 = (var6 = u_graphics_a.getClipY()) + u_graphics_a.getClipHeight();
        if (var0 < var5 && var0 + var2 >= var4 && var1 < var7 && var1 + var3 >= var6) {
            if (var0 < var4) {
                int var8 = var4 - var0;
                var0 += var8;
                var2 -= var8;
            }

            if (var0 + var2 >= var5) {
                int var9 = var0 + var2 - var5;
                var2 -= var9;
            }

            if (var1 < var6) {
                int var10 = var6 - var1;
                var1 += var10;
                var3 -= var10;
            }

            if (var1 + var3 >= var7) {
                int var11 = var1 + var3 - var7;
                var3 -= var11;
            }

            u_graphics_a.fillRect(var0, var1, var2, var3);
        }
    }

    static void um_a_37(int var0, int var1, int var2, int var3, int var4, int var5) {
        u_graphics_a.fillTriangle(var0, var1, var2, var3, var4, var5);
        UCls_a.um_a_65(u_graphics_a, var0, var1, var2, var3, var4, var5);
    }

    private static void um_a_40(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {
        int var7 = Math.min(Math.max(um_b_84(var0), 0), 99);
        int var8 = um_c_105(var0);
        int var9 = um_d_118(var0) / 10;
        int var10 = u_ac_a.length - 1;
        u_ac_a[var10--] = (char)(var9 % 10 + 48);
        u_ac_a[var10--] = (char)(var9 / 10 + 48);
        u_ac_a[var10--] = '.';
        u_ac_a[var10--] = (char)(var8 % 10 + 48);
        u_ac_a[var10--] = (char)(var8 / 10 + 48);
        u_ac_a[var10--] = ':';
        u_ac_a[var10--] = (char)(var7 % 10 + 48);
        u_ac_a[var10--] = (char)(var7 / 10 + 48);
        UCls_a.u_i_l = 6;
        if (var5) {
            int var11;
            int var12;
            label23: {
                u_graphics_a.setColor(var6);
                var11 = var2;
                var12 = var3;
                byte var13;
                int var14;
                if ((var4 & 8) != 0) {
                    var14 = var11;
                    var13 = 42;
                } else {
                    if ((var4 & 1) == 0) {
                        break label23;
                    }

                    var14 = var11;
                    var13 = 21;
                }

                var11 = var14 - var13;
            }

            if ((var4 & 32) != 0) {
                var12 -= 7;
            } else if ((var4 & 2) != 0) {
                var12 -= 3;
            }

            um_c_111(var11, var12, 42, 7);
        }

        um_a_59(new String(u_ac_a, var10 + 1, u_ac_a.length - var10 - 1), var1, var2, var3, var4);
        UCls_a.u_i_l = -1;
    }

    private static int um_a_57(String text, int var1, int var2, int var3) {
        int var4 = var2;
        int var5 = text.length();
        boolean var6 = true;
        int var7 = 0;
        int var8 = var4;
        int var9 = var4;

        while (var7 < var3) {
            if (var4 == var5 || text.charAt(var4) == '\n') {
                if (var6) {
                    u_aoa_c[var1].um_a_56(text, var9, var4);
                    var7 += UCls_a.u_i_g;
                }

                return var7 < var3 ? var4 + (var4 >= var5 ? 0 : 1) : var8;
            }

            if (var6) {
                if (text.charAt(var4) == ' ') {
                    u_aoa_c[var1].um_a_56(text, var9, var4);
                    if ((var7 += UCls_a.u_i_g) >= var3) {
                        return var8;
                    }

                    var8 = var4;
                    var6 = false;
                } else if (text.charAt(var4) == '.') {
                    u_aoa_c[var1].um_a_56(text, var9, var4);
                    if ((var7 += UCls_a.u_i_g) >= var3) {
                        if (text.charAt(var8) == ' ') {
                            return var8;
                        }

                        return var8 + 1;
                    }

                    var8 = var4 + 1;
                    var6 = false;
                } else {
                    var4++;
                }
            } else if (text.charAt(var4) == ' ') {
                var7 += 4;
                var4++;
            } else if (text.charAt(var4) == '.') {
                var7 += 4;
                var4++;
            } else {
                var9 = var4;
                var6 = true;
            }
        }

        return var8;
    }

    private static String um_a_55(String text, int var1, int var2) {
        int var3 = 0;
        int var4 = text.length();
        StringBuffer buffer;
        (buffer = new StringBuffer()).append(text);

        while (var3 != var4) {
            int var6;
            if ((var6 = um_a_57(text, var1, var3, var2)) == var3) {
                var6 = var4;
            }

            if (var6 != var4 && text.charAt(var6 - 1) != '\n') {
                buffer.setCharAt(var6, '\n');
            }

            var3 = var6;
        }

        return buffer.toString();
    }

    private static void um_a_35(int var0, int var1, int var2, int var3, int var4) {
        um_a_59(UCls_b.um_a_21(var0), var1, var2, var3, var4);
    }

    private static void um_a_59(String text, int var1, int var2, int var3, int var4) {
        u_aoa_c[var1].um_b_98(u_graphics_a, text, var2, var3, var4);
    }

    private static void um_b_95(String text, int var1, int var2, int var3, int var4) {
        u_aoa_c[var1].um_c_114(u_graphics_a, text, var2, var3, var4);
    }

    private static int um_a_44(int var0, UCls_c var1) {
        int var2 = -1;

        try {
            UCls_b.um_a_52("/12");
            UCls_b.um_a_23(var0);
            var1.um_a_33(0, 0, 0, 0);
            UCls_b.um_b_85(1);
            var2 = UCls_b.um_a_16();
            UCls_b.um_a_16();
            var1.u_i_e_c = UCls_b.um_b_82() << 12;
            var1.u_i_d_c = UCls_b.um_a_26(UCls_b.um_b_82(), 8);

            for (int var3 = 0; var3 < 4; var3++) {
                int var4 = UCls_b.um_b_82();
                var1.u_ai_a_c[var3] = (var4 << 12) * 10 / 36;
            }

            var1.u_ai_a_c[2] = var1.u_ai_a_c[1];
            int var5 = UCls_b.um_a_16();
            var1.u_ai_b_c = new int[var5 + 1];
            var1.u_ai_b_c[0] = 0;

            for (int var6 = 0; var6 < var5; var6++) {
                int var7 = UCls_b.um_b_82();
                var1.u_ai_b_c[var6 + 1] = (var7 << 12) * 10 / 36;
            }

            var1.u_as_a_c = new short[9];
            int var8 = UCls_b.um_a_16() * 10 << 2;
            var1.u_as_a_c[0] = (short)var8;
            var8 = UCls_b.um_a_16() * 10 << 2;
            var1.u_as_a_c[1] = (short)var8;
            var1.u_as_a_c[2] = (short)(UCls_b.um_a_16() * 100);
            var1.u_i_k_c = var1.u_as_a_c[2];
            var1.u_as_a_c[3] = (short)UCls_b.um_a_16();
            var1.u_as_a_c[4] = (short)(UCls_b.um_a_16() * 10);
            var1.u_as_a_c[5] = (short)(UCls_b.um_a_16() * 10);
            var1.u_as_a_c[6] = (short)UCls_b.um_a_16();
            var1.u_as_a_c[7] = (short)UCls_b.um_a_16();
            var1.u_as_a_c[8] = (short)UCls_b.um_a_16();
            int var9 = UCls_b.um_a_16();
            if (var1.u_i_a_c == 0) {
                UCls_c.u_i_I = var9;
                UCls_c.u_ab_a_c = new byte[UCls_c.u_i_I * 6];
                UCls_c.u_ab_b_c = new byte[UCls_c.u_i_I * 6];

                for (int var10 = 0; var10 < UCls_c.u_i_I; var10++) {
                    UCls_b.um_a_73(UCls_c.u_ab_a_c, var10 * 6, 6);
                    UCls_b.um_a_73(UCls_c.u_ab_b_c, var10 * 6, 6);
                }
            } else {
                UCls_b.um_b_85(6 * var9 * 2);
            }

            UCls_b.um_b_85(4);
            var1.u_i_c_c = 1;
            UCls_b.um_b_83();
        } catch (Exception e) {
        }

        return var2;
    }

    private static void um_c_106(int var0) throws Exception {
        UCls_b.um_a_23(u_aai_c[var0][0]);
        u_ai_k_d[var0] = UCls_b.um_a_16();
    }

    private static void um_l_157() {
        u_aas_a = new short[1][1072];
        u_aas_b = new short[1][4];

        try {
            for (int var0 = 0; var0 < 1; var0++) {
                u_aas_b[var0][0] = -1;
                u_aas_b[var0][1] = 4;
                u_aas_b[var0][2] = 7;
                u_aas_b[var0][3] = 2;
                int length = u_as_f.length;

                for (int var2 = 0; var2 < u_aas_a[var0].length; var2++) {
                    u_aas_a[var0][var2] = 0;
                }

                for (int var3 = 0; var3 < length; var3++) {
                    u_aas_a[var0][u_as_f[var3]] = (byte)var3;
                }
            }
        } catch (Exception e) {
        }
    }

    private static void um_c_109(int var0, int var1) throws Exception {
        u_aoa_c[var1] = new UCls_a();
        u_aoa_c[var1].um_a_72(UCls_b.um_a_25(var0), 0);
        u_aoa_c[var1].u_as_d = u_aas_a[var1];
        u_aoa_c[var1].u_as_e = u_aas_b[var1];
        u_aoa_f = u_aoa_c;
    }

    private static void um_d_122(int var0, int var1) {
        int var2 = 0;

        try {
            UCls_b.um_a_52("/2");
            UCls_b.um_a_23(var0);
            int var3 = UCls_b.um_a_16();

            for (int var4 = 0; var4 < var3; var4++) {
                byte var5;
                if (var4 == var1) {
                    UCls_b.um_b_85(7);
                    var2 = UCls_b.um_a_16();
                    var5 = 6;
                } else {
                    var5 = 14;
                }

                UCls_b.um_b_85(var5);
                UCls_b.um_b_85(UCls_b.um_a_16() * 5);
                int var6 = UCls_b.um_b_82();
                if (var4 == var1 && var6 > 0) {
                    u_ab_h_d = new byte[var6];
                    u_as_b_d = new short[var6];
                    u_as_c_d = new short[var6];

                    for (int var7 = 0; var7 < var6; var7++) {
                        u_ab_h_d[var7] = (byte)UCls_b.um_a_16();
                        u_as_b_d[var7] = (short)UCls_b.um_a_16();
                        u_as_c_d[var7] = (short)UCls_b.um_b_82();
                    }
                } else {
                    UCls_b.um_b_85(4 * var6);
                }
            }

            u_ai_m = new int[7];
            u_ai_m[0] = UCls_b.um_a_16();
            u_i_V_d = UCls_b.um_a_16();
            u_i_X_d = UCls_b.um_a_16();
            u_i_Z_d = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aa_d = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ab = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ac = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ad = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ae = UCls_b.um_b_82();
            u_ai_m[2] = UCls_b.um_a_16();
            u_ai_m[3] = UCls_b.um_a_16();
            u_ai_m[4] = UCls_b.um_b_82();
            u_ai_m[5] = UCls_b.um_b_82();
            u_ai_m[6] = UCls_b.um_b_82();
            u_i_af = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ag = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            u_i_ah = UCls_b.um_b_82();
            u_i_ai = UCls_b.um_b_82();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            byte var8;
            u_b_c_d = (byte)(((var8 = (byte)UCls_b.um_a_16()) & 112) >> 4);
            u_i_an = (byte)(var8 & 15);
            u_i_ak = u_i_ah * 2 / u_b_c_d;
            u_i_al = -(u_i_ak * u_b_c_d) / 2 + u_i_ak / 2;
            u_i_am = 0;

            for (int var9 = 0; var9 < u_b_c_d; var9++) {
                if ((u_i_an >> var9 & 1) == 1) {
                    u_i_am++;
                }
            }

            u_i_aj = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            UCls_b.um_a_16();
            u_i_ap = UCls_b.um_a_16();
            if (u_i_ap == 255) {
                u_i_ap = -1;
            }

            u_i_aw = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ax = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_ay = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_az = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aA = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aD = UCls_b.um_b_82();
            u_i_aC = UCls_b.um_b_82();
            u_i_aB = UCls_b.um_b_82();
            u_i_aE = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aF = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aG = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            u_i_aH = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
            UCls_b.um_b_85(6);
            int var10;
            if ((var10 = UCls_b.um_b_82()) > 0) {
                u_ai_q = new int[var10];
                u_ai_r = new int[var10];
                u_aas_d = new short[var10][];
                u_aas_e = new short[var10][];

                for (int var11 = 0; var11 < var10; var11++) {
                    int var12;
                    var12 = (var12 = UCls_b.um_a_16()) == 255 ? -1 : var12;
                    int var13;
                    var13 = (var13 = UCls_b.um_a_16()) == 255 ? -1 : var13;
                    int var14;
                    var14 = (var14 = UCls_b.um_a_16()) == 255 ? -1 : var14;
                    int var15;
                    var15 = (var15 = UCls_b.um_a_16()) == 255 ? -1 : var15;
                    if (var12 >= 0 && var13 >= 0) {
                        u_aas_d[var11] = new short[2];
                        u_aas_d[var11][0] = (short)var12;
                        u_aas_d[var11][1] = (short)var13;
                    }

                    if (var14 >= 0 && var15 >= 0) {
                        u_aas_e[var11] = new short[3];
                        u_aas_e[var11][0] = (short)var14;
                        u_aas_e[var11][1] = (short)var15;
                        u_aas_e[var11][2] = 0;
                    }

                    u_ai_q[var11] = UCls_b.um_b_82();
                    u_ai_r[var11] = UCls_b.um_b_82();
                }
            }

            u_i_ar = UCls_b.um_b_82();
            if (u_i_ar > 0) {
                u_ab_e_d = new byte[u_i_ar];
                u_aaas_a = new short[u_i_ar][][];
                u_aas_c = new short[u_i_ar][];

                for (int var16 = 0; var16 < u_i_ar; var16++) {
                    int var17;
                    if ((var17 = UCls_b.um_a_16()) > 0) {
                        u_aas_c[var16] = new short[var17 * 2];

                        for (int var18 = 0; var18 < u_aas_c[var16].length; var18++) {
                            u_aas_c[var16][var18] = (short)UCls_b.um_b_82();
                        }
                    }

                    u_ab_e_d[var16] = (byte)UCls_b.um_a_16();
                    u_aaas_a[var16] = new short[u_ab_e_d[var16]][];

                    for (int var19 = 0; var19 < u_ab_e_d[var16]; var19++) {
                        byte var20;
                        short[] shorts;
                        byte var22;
                        int var23;
                        if ((var20 = (byte)UCls_b.um_a_16()) == 0) {
                            u_aaas_a[var16][var19] = new short[4];
                            u_aaas_a[var16][var19][0] = var20;
                            u_aaas_a[var16][var19][1] = (short)UCls_b.um_a_16();
                            u_aaas_a[var16][var19][2] = (short)UCls_b.um_a_16();
                            shorts = u_aaas_a[var16][var19];
                            var22 = 3;
                            var23 = UCls_b.um_a_16();
                        } else {
                            label253: {
                                if (var20 != 1) {
                                    if (var20 == 2) {
                                        u_aaas_a[var16][var19] = new short[7];
                                        u_aaas_a[var16][var19][0] = var20;
                                        u_aaas_a[var16][var19][1] = (short)UCls_b.um_b_82();
                                        u_aaas_a[var16][var19][2] = (short)UCls_b.um_b_82();
                                        u_aaas_a[var16][var19][3] = (short)UCls_b.um_b_82();
                                        u_aaas_a[var16][var19][4] = (short)UCls_b.um_b_82();
                                        u_aaas_a[var16][var19][5] = (short)UCls_b.um_b_82();
                                        shorts = u_aaas_a[var16][var19];
                                        var22 = 6;
                                        break label253;
                                    }

                                    if (var20 != 3) {
                                        continue;
                                    }
                                }

                                u_aaas_a[var16][var19] = new short[5];
                                u_aaas_a[var16][var19][0] = var20;
                                u_aaas_a[var16][var19][1] = (short)UCls_b.um_b_82();
                                u_aaas_a[var16][var19][2] = (short)UCls_b.um_b_82();
                                u_aaas_a[var16][var19][3] = (short)UCls_b.um_b_82();
                                shorts = u_aaas_a[var16][var19];
                                var22 = 4;
                            }

                            var23 = UCls_b.um_b_82();
                        }

                        shorts[var22] = (short)var23;
                    }
                }
            }

            u_i_as = UCls_b.um_b_82();
            if (u_i_as > 0) {
                u_ai_p = new int[u_i_as];
                u_ab_f_d = new byte[u_i_as];
                u_aai_e = new int[u_i_as][2];

                for (int var24 = 0; var24 < u_i_as; var24++) {
                    u_ai_p[var24] = UCls_b.um_b_82();
                    u_ab_f_d[var24] = (byte)UCls_b.um_a_16();

                    for (int var25 = 0; var25 < 2; var25++) {
                        u_aai_e[var24][var25] = 0xFF000000 | UCls_b.um_a_16() << 16 | (UCls_b.um_a_16() & 0xFF) << 8 | UCls_b.um_a_16() & 0xFF;
                    }
                }
            }

            u_i_au = UCls_b.um_b_82();
            if (u_i_au > 0) {
                u_ab_g_d = new byte[u_i_au];
                u_as_a_d = new short[u_i_au];

                for (int var26 = 0; var26 < u_i_au; var26++) {
                    u_ab_g_d[var26] = (byte)UCls_b.um_a_16();
                    u_as_a_d[var26] = (short)UCls_b.um_b_82();
                }
            }

            label211: {
                byte var27;
                switch (u_i_o_d) {
                    case 0:
                    case 5:
                    case 8:
                        var27 = 7;
                        break;
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        var27 = 0;
                        break;
                    case 3:
                    case 4:
                    default:
                        break label211;
                }

                u_i_aq = var27;
            }

            u_i_aq = Math.min(3, u_i_aq);
            u_z_q = u_i_aq > 0;
            UCls_c.u_aai_a_c = new int[u_i_aq + 1][];

            for (int var28 = 0; var28 < u_i_aq + 1; var28++) {
                UCls_c.u_aai_a_c[var28] = new int[3];
            }

            for (int var29 = 0; var29 < u_i_aq; UCls_c.u_aai_a_c[var29][2] = var29++) {
                int[] ints;
                byte var31;
                byte var32;
                if (var29 < 3) {
                    ints = UCls_c.u_aai_a_c[var29];
                    var31 = 1;
                    var32 = 30;
                } else {
                    ints = UCls_c.u_aai_a_c[var29];
                    var31 = 1;
                    var32 = 20;
                }

                ints[var31] = var32 * UCls_c.u_i_H >> 7;
                UCls_c.u_aai_a_c[var29][0] = UCls_c.u_aai_a_c[var29][1];
            }

            UCls_b.um_a_16();

            for (int var33 = 0; var33 < var2; var33++) {
                u_i_ao = UCls_b.um_b_82();
                UCls_b.um_b_85(u_i_ao * 5);
            }

            u_i_ao = UCls_b.um_b_82();
            u_ai_n = new int[u_i_ao];
            u_ai_o = new int[u_i_ao];
            u_ab_d_d = new byte[u_i_ao];

            for (int var34 = 0; var34 < u_i_ao; var34++) {
                int var35;
                int var36;
                if ((var36 = (var35 = UCls_b.um_b_82()) >> 11 & 31) > 15) {
                    var36 -= 32;
                }

                u_ai_n[var34] = (var36 << 11) / 360;
                if ((var36 = var35 >> 6 & 31) > 15) {
                    var36 -= 32;
                }

                u_ai_o[var34] = (var36 << 11) / 360;
                var36 = var35 & 63;
                u_ab_d_d[var34] = (byte)var36;
            }

            u_as_d_d = new short[u_i_ao];
            u_i_at = 0;
            int[] ints2 = new int[u_i_ao];
            int[] ints3 = new int[u_i_ao];
            int[] ints4 = new int[u_i_ao];

            for (int var40 = 0; var40 < u_i_ao; var40++) {
                short var41 = (short)UCls_b.um_b_82();
                u_as_d_d[var40] = var41;
            }

            if (u_ab_h_d != null) {
                int var42;
                byte[] bytes = new byte[(var42 = u_ab_g_d != null ? u_ab_g_d.length : 0) + u_ab_h_d.length];
                short[] shorts2 = new short[var42 + u_as_c_d.length];
                if (var42 > 0) {
                    System.arraycopy(u_ab_g_d, 0, bytes, 0, var42);
                    System.arraycopy(u_as_a_d, 0, shorts2, 0, var42);
                }

                System.arraycopy(u_ab_h_d, 0, bytes, var42, u_ab_h_d.length);
                System.arraycopy(u_as_c_d, 0, shorts2, var42, u_as_c_d.length);

                for (int var45 = 0; var45 < u_ab_h_d.length; var45++) {
                    short var46 = u_as_b_d[var45];
                    u_as_d_d[var46] = (short)(4096 + var42 + var45);
                    ints2[u_i_at] = 0;
                    ints3[u_i_at] = var46;
                    ints4[u_i_at] = u_as_d_d[var46] & 2047;
                    u_i_at++;
                }

                u_ai_s = new int[u_i_at];
                u_ai_t = new int[u_i_at];
                u_ai_u = new int[u_i_at];

                for (int var47 = 0; var47 < u_i_at; var47++) {
                    u_ai_s[var47] = ints2[var47];
                    u_ai_t[var47] = ints3[var47];
                    u_ai_u[var47] = ints4[var47];
                }

                u_ab_g_d = bytes;
                u_as_a_d = shorts2;
                u_ab_h_d = null;
                u_as_b_d = null;
                u_as_c_d = null;
            }

            u_ab_i_d = new byte[u_i_ao];

            for (int var48 = 0; var48 < u_i_ao; var48++) {
                u_ab_i_d[var48] = (byte)UCls_b.um_a_16();
            }

            u_aaimage_a_d = new Image[6 + var10][];
            u_aab_a_d = new byte[6 + var10][];
            u_ai_K = new int[4];
            u_ai_K[0] = 280;
            u_ai_K[1] = 280;
            u_ai_K[2] = 260;
            u_ai_K[3] = 250;
            u_ai_L = new int[4];
            u_ai_L[0] = 128;
            u_ai_L[1] = 128;
            u_ai_L[2] = 120;
            u_ai_L[3] = 115;
            u_ai_M = new int[4];
            u_ai_M[0] = 0;
            u_ai_M[1] = 0;
            u_ai_M[2] = 10;
            u_ai_M[3] = 20;
            UCls_b.um_b_83();
        } catch (Exception e) {
        }
    }

    private static void um_a_67(boolean var0) {
        if (var0) {
            for (int var1 = 0; var1 < u_aas_d.length; var1++) {
                UCls_a var2;
                if (u_aas_e[var1] != null && (var2 = u_aoa_a[u_aas_e[var1][0]]).u_ab_m != null) {
                    var2.um_a_33(0, 0, -1, -1);
                }
            }
        }

        for (int var3 = 0; var3 < u_aas_d.length; var3++) {
            if (u_aas_d[var3] != null) {
                short var4 = u_aas_d[var3][0];
                short var5 = u_aas_d[var3][1];
                if (var0) {
                    um_b_90(6 + var3, var4, var5, 3);
                } else {
                    um_d_119(var4);
                }

                short var6;
                if (u_aas_e[var3] != null && (var6 = u_aas_e[var3][0]) >= 0 && !var0) {
                    um_d_119(var6);
                }
            }
        }

        if (var0) {
            for (int var7 = 0; var7 < u_aas_d.length; var7++) {
                UCls_a var8;
                if (u_aas_e[var7] != null && (var8 = u_aoa_a[u_aas_e[var7][0]]).u_ab_m != null) {
                    var8.um_a_17();
                }
            }
        }
    }

    private static int um_a_30(int var0, int var1, int var2) {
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

    private static void um_d_119(int var0) {
        u_az_c[var0] = true;
    }

    private static UCls_a um_a_45(int var0, boolean var1) throws Exception {
        UCls_a var2;
        (var2 = new UCls_a()).um_a_72(UCls_b.um_a_25(var0), 0);
        if (var1) {
            for (int var3 = 0; var3 < var2.u_i_c; var3++) {
                var2.um_a_33(var3, 0, -1, -1);
            }

            var2.um_a_17();
        }

        return var2;
    }

    private static void um_a_46(int var0, boolean var1) throws Exception {
        u_aoa_b[var0] = um_a_45(var0, var1);
    }

    private static void um_b_92(int var0, boolean var1) throws Exception {
        u_aoa_d[var0] = um_a_45(var0, var1);
    }

    private static void um_e_130(int var0) {
        u_aoa_b[var0] = null;
    }

    private static void um_c_112(int var0, boolean var1) throws Exception {
        u_aoa_a[var0] = um_a_45(var0, var1);
    }

    private static void um_f_138(int var0) {
        u_aoa_a[var0] = null;
    }

    private static boolean um_a_24(int var0) throws Exception {
        switch (var0) {
            case 1:
                UCls_b.um_d_117();
                u_ai_k_d = new int[u_i_b_d];
                System.gc();
                break;
            case 2:
                UCls_b.um_a_52("/12");

                for (int var1 = 0; var1 < u_i_b_d; var1++) {
                    um_c_106(var1);
                }

                UCls_b.um_b_83();
                break;
            case 3:
                if (!u_z_v) {
                    UCls_b.um_a_52("/6");
                    UCls_b.um_a_27(1, u_i_k_d);
                    UCls_b.um_b_83();
                }
                break;
            case 4:
                UCls_b.um_a_52("/4");
                um_b_92(0, false);
                um_b_92(1, false);
                um_b_92(2, false);
                um_b_92(3, true);
                u_aoa_d[3].um_a_17();
                UCls_b.um_b_83();
                break;
            case 5:
                UCls_b.um_a_52("/11");
                um_a_46(0, true);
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
                um_I_9();
                break;
            case 10:
                for (int var2 = 0; var2 < u_ai_k_d.length; var2++) {
                    if (u_aoa_b[u_ai_k_d[var2]] == null) {
                        um_a_46(u_ai_k_d[var2], false);
                    }
                }
                break;
            case 11:
                um_a_46(8, true);
                um_a_46(7, true);
                um_a_46(6, true);
                um_a_46(9, true);
                u_aoa_e = u_aoa_b;
                UCls_b.um_b_83();
                break;
            case 12:
                if (u_z_v) {
                    u_aoa_c[0].um_a_17();
                }
                break;
            case 15:
                UCls_b.um_a_52("/1");
                if (u_z_v) {
                    UCls_b.um_a_31(1, -1, -1);
                }

                UCls_b.um_b_83();
                break;
            case 18:
                u_aaab_a = new byte[u_i_a_d][][];
                u_aaai_a = new int[u_i_a_d][][];
                UCls_b.um_a_52("/2");

                for (int var3 = 0; var3 < u_i_a_d; var3++) {
                    UCls_b.um_a_23(u_aai_b[var3][0]);
                    int var4 = UCls_b.um_a_16();
                    u_aaab_a[var3] = new byte[var4][1];
                    u_aaai_a[var3] = new int[var4][10];

                    for (int var5 = 0; var5 < var4; var5++) {
                        u_aaai_a[var3][var5][0] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][6] = UCls_b.um_b_82();
                        u_aaai_a[var3][var5][7] = UCls_b.um_b_82();
                        u_aaai_a[var3][var5][8] = UCls_b.um_b_82();
                        u_aaai_a[var3][var5][1] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][2] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][3] = UCls_b.um_b_82();
                        u_aaai_a[var3][var5][4] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][5] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][9] = UCls_b.um_a_16();
                        u_aaai_a[var3][var5][9] = (u_aaai_a[var3][var5][9] << 12) * 10 / 36;
                        int var6 = UCls_b.um_a_16();
                        UCls_b.um_b_85(5 * var6);
                        int var7 = UCls_b.um_b_82();
                        UCls_b.um_b_85(4 * var7);
                    }
                }

                UCls_b.um_b_83();
                break;
            case 23:
                UCls_b.um_a_52("/10");
                UCls_b.um_e_130(0);
                if (u_z_v) {
                    UCls_b.um_e_130(4);
                }

                UCls_b.um_e_130(-1);
                UCls_b.um_b_83();
                break;
            case 26:
                u_z_v = false;
                return true;
        }

        return false;
    }

    private static void um_m_159() throws Exception {
        for (int var0 = 0; var0 < u_aoa_d.length; var0++) {
            u_aoa_d[var0] = null;
        }

        for (int var1 = 0; var1 < 14; var1++) {
            um_f_138(var1);
        }

        for (int var2 = 1; var2 < 10; var2++) {
            um_e_130(var2);
        }

        UCls_b.um_g_144(0);
        UCls_b.um_h_147(0);
        UCls_b.um_f_138(0);
        UCls_c.u_i_H = u_aaai_a[u_ab_c_d[1]][u_ab_c_d[2]][5];
        short var3 = 1;
        if (u_i_o_d == 1 || u_i_o_d == 2) {
            var3 = 1000;
        }

        u_ai_i_d[0] = u_aaai_a[u_ab_c_d[1]][u_ab_c_d[2]][6] * var3;
        u_ai_i_d[1] = u_aaai_a[u_ab_c_d[1]][u_ab_c_d[2]][7] * var3;
        u_ai_i_d[2] = u_aaai_a[u_ab_c_d[1]][u_ab_c_d[2]][8] * var3;
        u_aaab_a = (byte[][][])null;
        u_aaai_a = (int[][][])null;
        u_ai_k_d = null;
        UCls_b.um_c_104();
    }

    private static boolean um_b_86(int var0) throws Exception {
        switch (var0) {
            case 1:
                u_aoa_c[0].um_a_17();
                u_az_c = new boolean[14];
                System.gc();
                UCls_b.um_a_52("/7");
                UCls_b.um_a_27(0, u_i_k_d);
                UCls_b.um_a_17();
                break;
            case 2:
                UCls_b.um_a_52("/10");
                UCls_b.um_e_130(1);
                UCls_b.um_e_130(2);
                UCls_b.um_e_130(3);
                UCls_b.um_e_130(5 + u_i_bv);
                UCls_b.um_e_130(8);
                UCls_b.um_e_130(9);
                UCls_b.um_e_130(10);
                UCls_b.um_e_130(11);
                UCls_b.um_e_130(12);
                UCls_b.um_a_17();
                u_ai_v = new int[8];
                u_ai_w = new int[9];
                u_ai_x = new int[9];
                u_ai_y = new int[9];
                u_ai_z = new int[8];
                u_ai_A = new int[8];
                u_ai_B = new int[8];
                u_ai_C = new int[8];
                u_ai_D = new int[9];
                u_ai_E = new int[8];
                u_ai_F = new int[9];
                u_ai_G = new int[9];
                u_as_e_d = new short[8];
                u_aaoc_a = new UCls_c[8][10];
                u_ai_H = new int[9];
                u_ai_I = new int[9];
                u_ai_J = new int[9];
                u_i_av = 180;
                break;
            case 3:
                um_d_122(u_i_bv, u_ai_W[u_i_o_d]);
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
                UCls_b.um_a_52("/4");
                u_oa_a_d = um_a_45(u_ai_m[0], true);
                UCls_b.um_b_83();
                break;
            case 8:
                um_a_67(false);
                break;
            case 10:
                um_d_119(13);
                break;
            case 11:
                u_oc_a = new UCls_c(0);
                u_i_aI = um_a_44(u_aai_c[u_ab_c_d[0]][0], u_oc_a);
                u_oc_a.u_i_p = u_i_ao - 1;
                u_oc_a.u_i_t = 1023;
                u_oc_a.u_i_x = 0;
                u_oc_a.u_i_q = u_oc_a.u_i_p;
                u_oc_a.u_i_u = u_oc_a.u_i_t;
                u_oc_a.u_i_y = u_oc_a.u_i_x;
                u_oc_a.u_i_f_c = 0;
                UCls_c.u_i_P = 1;
                u_oc_a.u_z_a_c = true;
                UCls_c.u_i_T = -1;
                um_d_119(u_i_aI);
                if (u_z_q) {
                    boolean var1 = false;
                    u_ai_X = new int[3];
                    int var2 = 15 & ~(1 << u_ab_c_d[0]);
                    int var3 = UCls_b.randomRange(0, 4);
                    int var4 = 0;

                    for (int var5 = 0; var5 < 3; var5++) {
                        if ((1 << var3 & var2) != 0) {
                            u_ai_X[var5] = var3;
                            var2 &= ~(1 << var3);
                        } else {
                            var3 = UCls_b.randomRange(0, 4);
                            var5--;
                        }

                        if (++var4 >= 64) {
                            break;
                        }
                    }

                    if (var4 >= 64) {
                        for (int var6 = 0; var6 < 3; var6++) {
                            int[] ints;
                            int var8;
                            int var9;
                            if (var6 >= u_ab_c_d[0]) {
                                ints = u_ai_X;
                                var8 = var6;
                                var9 = var6 + 1;
                            } else {
                                ints = u_ai_X;
                                var8 = var6;
                                var9 = var6;
                            }

                            ints[var8] = var9;
                        }
                    }

                    int var10 = 0;

                    for (int var11 = 0; var11 < 3; var11++) {
                        um_d_119(var10 = u_ai_X[var11] + 0);
                        u_ai_X[var11] = var10;
                    }

                    u_oc_b = new UCls_c(1);
                    u_oc_b.um_a_50(u_oc_a);
                    u_oc_b.u_as_a_c[5] = (short)(u_oc_b.u_as_a_c[5] >> 1);
                }

                u_i_aJ = 0;
                UCls_b.um_a_52("/8");
                break;
            case 12:
                if (u_az_c[u_i_aJ]) {
                    um_c_112(u_i_aJ, false);
                }

                u_i_aJ++;
                if (u_i_aJ >= 14) {
                    u_i_aJ = 0;
                    UCls_b.um_b_83();
                } else {
                    u_b_a_d--;
                }
                break;
            case 14:
                UCls_c.u_oa_a = u_aoa_a[u_i_aI];
                break;
            case 15:
                if (u_z_q) {
                    int var12;
                    if ((var12 = UCls_b.randomRange(0, u_oc_a.u_i_c_c)) == u_i_bA) {
                        var12 = (var12 + 1) % u_oc_a.u_i_c_c;
                    }

                    u_aoa_a[u_i_aI].u_i_d = var12;

                    for (int var13 = 0; var13 < 3; var13++) {
                        um_b_90(0 + 2 * var13, u_ai_X[var13], 2, 3);
                        um_b_90(1 + 2 * var13, u_ai_X[var13], 3, 3);
                        u_aoa_a[u_ai_X[var13]].um_a_17();
                    }
                }
                break;
            case 16:
                UCls_a var14 = u_aoa_a[u_i_aI];
                int var15 = u_i_bA;
                var14.u_i_d = var15;
                var14.um_a_33(var15, 0, -1, -1);
                var14.um_a_17();
                break;
            case 19:
                um_a_67(true);
                break;
            case 21:
                u_i_A_d = 4096;
                break;
            case 23:
                UCls_b.um_d_117();
                break;
            case 24:
                um_t_173();
                u_az_c = null;
                break;
            case 26:
                return false;
        }

        return true;
    }

    private static void um_n_161() throws Exception {
        u_ai_m = null;
        UCls_b.um_g_144(0);
        UCls_b.um_h_147(0);
        UCls_b.um_g_144(1);
        UCls_b.um_h_147(1);
        UCls_b.um_f_138(1);
        UCls_b.um_f_138(2);
        UCls_b.um_f_138(3);
        UCls_b.um_f_138(5 + u_i_bv);
        UCls_b.um_f_138(8);
        UCls_b.um_f_138(9);
        UCls_b.um_f_138(10);
        UCls_b.um_f_138(11);
        UCls_b.um_f_138(12);
        u_ai_v = null;
        u_ai_w = null;
        u_ai_x = null;
        u_ai_y = null;
        u_ai_z = null;
        u_ai_A = null;
        u_ai_B = null;
        u_ai_C = null;
        u_ai_D = null;
        u_ai_E = null;
        u_ai_F = null;
        u_ai_G = null;
        u_as_e_d = null;
        if (u_aaoc_a != null) {
            for (int var0 = 0; var0 < u_aaoc_a.length; var0++) {
                u_aaoc_a[var0] = null;
            }

            u_aaoc_a = (UCls_c[][])null;
        }

        u_ai_H = null;
        u_ai_I = null;
        u_ai_J = null;
        u_oa_a_d = null;
        u_ai_n = null;
        u_ai_o = null;
        u_ab_d_d = null;
        u_ai_q = null;
        u_ai_r = null;
        if (u_aas_d != null) {
            for (int var1 = 0; var1 < u_aas_d.length; var1++) {
                u_aas_d[var1] = null;
            }

            u_aas_d = (short[][])null;
        }

        if (u_aas_e != null) {
            for (int var2 = 0; var2 < u_aas_e.length; var2++) {
                u_aas_e[var2] = null;
            }

            u_aas_e = (short[][])null;
        }

        u_ab_g_d = null;
        u_as_a_d = null;
        u_as_d_d = null;
        u_ab_i_d = null;
        u_ab_e_d = null;
        u_aas_c = (short[][])null;
        if (u_aaas_a != null) {
            for (int var3 = 0; var3 < u_aaas_a.length; var3++) {
                if (u_aaas_a[var3] != null) {
                    for (int var4 = 0; var4 < u_aaas_a[var3].length; var4++) {
                        u_aaas_a[var3][var4] = null;
                    }

                    u_aaas_a[var3] = (short[][])null;
                }
            }

            u_aaas_a = (short[][][])null;
        }

        u_ai_K = null;
        u_ai_L = null;
        u_ai_M = null;
        UCls_c.u_oa_a = null;
        if (u_oc_a != null) {
            u_oc_a.um_f_137();
            u_oc_a = null;
        }

        if (u_z_q && u_oc_b != null) {
            u_oc_b.um_f_137();
            u_oc_b = null;
        }

        if (UCls_c.u_aai_a_c != null) {
            for (int var5 = 0; var5 < UCls_c.u_aai_a_c.length; var5++) {
                UCls_c.u_aai_a_c[var5] = null;
            }

            UCls_c.u_aai_a_c = (int[][])null;
        }

        if (u_aab_a_d != null) {
            for (int var6 = 0; var6 < u_aab_a_d.length; var6++) {
                u_aab_a_d[var6] = null;
            }

            u_aab_a_d = (byte[][])null;
        }

        if (u_aaimage_a_d != null) {
            for (int var7 = 0; var7 < u_aaimage_a_d.length; var7++) {
                u_aaimage_a_d[var7] = null;
            }

            u_aaimage_a_d = (Image[][])null;
        }

        if (u_aai_d != null) {
            for (int var8 = 0; var8 < u_aai_d.length; var8++) {
                u_aai_d[var8] = null;
            }

            u_aai_d = (int[][])null;
        }

        u_image_d = null;
        u_graphics_e = null;
        UCls_b.um_c_104();

        for (int var9 = 0; var9 < 14; var9++) {
            um_f_138(var9);
        }

        u_ai_p = null;
        u_ab_f_d = null;
        u_aai_e = (int[][])null;
        UCls_c.u_ab_a_c = null;
        UCls_c.u_ab_b_c = null;
    }

    static void um_a_33(int var0, int var1, int var2, int var3) {
        if (u_i_bb <= 0 || u_i_bf <= var3) {
            u_i_ba = var0;
            u_i_bc = var1;
            u_i_bd = var2;
            u_i_bf = var3;
            u_i_be = 1;
            u_i_bb = var0;
        }
    }

    private static void um_g_144(int var0) throws Exception {
        if (u_i_bb > 0) {
            u_i_be = -u_i_be;
            u_i_bb -= var0;
            if (u_i_bb <= 0) {
                um_e_132(0, 0);
                return;
            }
        }
    }

    private static void um_e_132(int var0, int var1) {
        u_graphics_a.translate(var0 - u_i_bg, var1 - u_i_bh);
        u_i_bg = var0;
        u_i_bh = var1;
    }

    static void um_b_83() {
        um_d_124(0, 20, 176, 160);
    }

    private static void um_d_124(int var0, int var1, int var2, int var3) {
        if (u_i_f_d < 47) {
            u_graphics_a.setClip(var0 - u_i_bg, var1 - u_i_bh, var2, var3);
        }
    }

    private static void um_o_163() throws Exception { int[] ints = null;
        u_graphics_a.setClip(0, 0, 176, 208);
        um_e_132(0, 0);
        um_d_124(0, 0, 176, 208);
        if (u_z_k) {
            u_graphics_a.setColor(0);
            um_c_111(0, 0, 176, 20);
            um_c_111(0, 180, 176, 28);
        } else {
            if (u_z_g_d) {
                u_graphics_a.setColor(u_i_Z_d);
                um_c_111(0, 0, 176, 20);
                u_graphics_a.setColor(u_i_aj);
                um_c_111(0, 180, 176, 28);
                u_graphics_a.setColor(16711680);
                int var0 = 9;

                for (int var1 = 0; var0 > 0; var1++) {
                    u_graphics_a.drawLine(2 + var1, 201 + var1, 2 + var1 + var0, 201 + var1);
                    var0 -= 2;
                }

                if (u_i_aM > 1) {
                    u_graphics_a.setColor(16777215);
                    u_aoa_c[0].um_a_56("\\0" + um_a_21(31) + " \\1" + Math.min(Math.max(u_oc_a.u_i_x, 1), u_i_aM) + "\\0/" + u_i_aM, -1, -1);
                    var0 = UCls_a.u_i_g;
                    u_graphics_a.drawRect(176 - var0 - 6, 1, var0 + 4, 12);
                    u_graphics_a.setColor(3372987);
                    u_graphics_a.fillRect(176 - var0 - 5, 2, var0 + 3, 11);
                    u_aoa_c[0]
                        .um_b_98(
                            u_graphics_a, "\\0" + um_a_21(31) + " \\1" + Math.min(Math.max(u_oc_a.u_i_x, 1), u_i_aM) + "\\0/" + u_i_aM, 176 - var0 - 3, 4, 0
                        );
                }

                label210: {
                    UCls_a var2;
                    Graphics g;
                    String text;
                    short var5;
                    int var6;
                    if (u_i_o_d != 6 && 47 == u_i_f_d) {
                        boolean var7 = false;
                        Image image;
                        int var9 = (image = u_aaimage_a_d[6][0]).getHeight() + 2;
                        u_graphics_a.drawRect(5, var9 + 2, 45, 3);
                        Graphics g2;
                        int var11;
                        if (u_i_Z_d == -15593946) {
                            g2 = u_graphics_a;
                            var11 = 16777215;
                        } else {
                            g2 = u_graphics_a;
                            var11 = 0;
                        }

                        g2.setColor(var11);
                        u_graphics_a.setColor(8323072);
                        u_graphics_a.fillRect(6, var9 + 1 + 2, Math.min(u_oc_a.u_i_X, 10) * 44 / 10, 2);
                        u_graphics_a.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 0, 5, var9 - 10, 0);
                        u_aoa_c[0].u_i_d = 1;
                        var2 = u_aoa_c[0];
                        g = u_graphics_a;
                        text = "X" + u_oc_a.u_i_X;
                        var5 = 20;
                        var6 = image.getHeight() - 5;
                    } else {
                        if (47 != u_i_f_d) {
                            break label210;
                        }

                        boolean var12 = false;
                        boolean var13 = false;
                        int[] ints2 = new int[]{0, 16777215, 9274248};
                        u_graphics_a.setColor(ints2[0]);
                        u_graphics_a.drawRect(141, 1, 30, 15);
                        u_graphics_a.setColor(ints2[1]);
                        u_graphics_a.drawRect(142, 2, 28, 13);
                        u_graphics_a.setColor(ints2[2]);
                        u_graphics_a.fillRect(143, 3, 27, 12);
                        u_aoa_c[0].um_b_98(u_graphics_a, "\\0" + um_a_21(40), 10, 4, 0);
                        var2 = u_aoa_c[0];
                        g = u_graphics_a;
                        text = "\\1" + u_oc_a.u_i_X + "\\0/" + u_ai_Q[u_i_bv];
                        var5 = 145;
                        var6 = 4;
                    }

                    var2.um_b_98(g, text, var5, var6, 0);
                }

                if (u_i_o_d == 2 && 47 == u_i_f_d) {
                    int[] ints3 = new int[]{14447389, 16249800, 14734655};
                    boolean var16 = false;
                    u_aoa_c[0].u_i_d = 0;

                    for (int var17 = 0; var17 < ints3.length; var17++) {
                        u_graphics_a.setColor(16777215);
                        u_graphics_a.fillRect(146, 1 + var17 * 6, 5, 5);
                        u_graphics_a.setColor(ints3[var17]);
                        u_graphics_a.fillRect(147, 1 + var17 * 6 + 1, 3, 3);
                        u_aoa_c[0].um_b_98(u_graphics_a, "" + u_ai_P[var17], 152, 1 + var17 * 6 - 1, 20);
                    }
                }

                if (u_i_aM > 1) {
                    u_aoa_c[0].um_b_98(u_graphics_a, "\\1" + UCls_b.um_a_21(67 + u_i_aK), 167, 191, 17);
                }
            }

            if ((u_i_o_d == 1 || u_i_o_d == 7) && 47 == u_i_f_d) {
                if (u_i_o_d == 7) {
                    boolean var18 = false;
                    int[] ints4 = new int[]{65280, 15319596, 16711680};
                    int var20 = 0;
                    long var21 = (um_a_16() - u_j_h) / 1000L;

                    while (var20 < u_ai_V.length - 1) {
                        if (var21 < u_ai_V[var20 + 1]) {
                            u_i_aT = var20 % 3;
                            if (u_i_aU != u_i_aT) {
                                u_i_aU = u_i_aT;
                                var18 = true;
                            }
                            break;
                        }

                        u_i_aT = 0;
                        var20++;
                    }

                    u_z_u = u_i_aT != 2 || !var18;
                    if (var18 || u_z_g_d) {
                        u_graphics_a.setColor(0);
                        u_graphics_a.drawRect(88, 1, 10, 10);
                        u_graphics_a.setColor(ints4[u_i_aT]);
                        u_graphics_a.fillRect(89, 2, 9, 9);
                    }
                }

                if (u_z_g_d) {
                    u_aoa_c[0].um_b_98(u_graphics_a, "\\1" + um_a_21(41) + "\\0", 60, 185, 24);
                    u_aoa_c[0].um_b_98(u_graphics_a, "\\0" + um_a_21(42), 60, 198, 24);
                }

                int clipX = u_graphics_a.getClipX();
                int clipY = u_graphics_a.getClipY();
                int clipWidth = u_graphics_a.getClipWidth();
                int clipHeight = u_graphics_a.getClipHeight();
                u_graphics_a.setClip(60, 181, 88, 28);
                u_graphics_a.setColor(u_i_aj);
                u_graphics_a.fillRect(60, 181, 88, 28);
                int var26;
                int var27;
                byte var28;
                short var29;
                if (u_i_o_d == 7) {
                    var26 = u_ai_S[u_i_bv] == 0 ? u_ai_j_d[20] + u_i_aZ : u_ai_S[u_i_bv];
                    var27 = 0;
                    var28 = 110;
                    var29 = 183;
                } else {
                    label130: {
                        if (u_i_o_d == 1) {
                            if (u_ai_R[u_i_bv] == 0) {
                                ints = u_ai_j_d;
                                var27 = 20;
                                break label130;
                            }

                            ints = u_ai_R;
                        } else {
                            ints = u_ai_S;
                        }

                        var27 = u_i_bv;
                    }

                    var26 = ints[var27];
                    var27 = 0;
                    var28 = 110;
                    var29 = 185;
                }

                um_a_40(var26, var27, var28, var29, 24, false, u_i_aj);
                um_a_40(u_ai_j_d[20] + u_i_aZ, 0, 110, 198, 24, false, u_i_aj);
                u_graphics_a.setClip(clipX, clipY, clipWidth, clipHeight);
            }

            if ((u_i_o_d == 2 || u_i_o_d == 8) && 47 == u_i_f_d) {
                if (u_z_g_d) {
                    u_aoa_c[0].u_i_d = 1;
                    u_aoa_c[0].um_b_98(u_graphics_a, um_a_21(43), 115, 183, 24);
                }

                int var31 = um_b_82();
                int var32 = um_c_103();
                int var33 = um_d_116();
                int var34 = um_e_127();
                u_graphics_a.setClip(116, 183, 50, 7);
                u_graphics_a.setColor(u_i_aj);
                u_graphics_a.fillRect(116, 183, 50, 7);
                UCls_a var35;
                Graphics g3;
                StringBuffer buffer;
                int var38;
                if (u_i_o_d == 8) {
                    var35 = u_aoa_c[0];
                    g3 = u_graphics_a;
                    buffer = new StringBuffer().append("\\0");
                    var38 = u_ai_T[0];
                } else {
                    var35 = u_aoa_c[0];
                    g3 = u_graphics_a;
                    buffer = new StringBuffer().append("\\0");
                    var38 = u_i_bu / 3;
                }

                var35.um_b_98(g3, buffer.append(var38).toString(), 116, 183, 20);
                u_graphics_a.setClip(var31, var32, var33, var34);
            }

            u_graphics_a.setClip(0, 20, 176, 160);
            if (u_i_B_d != 0) {
                u_graphics_a.setColor(u_i_Z_d);
            }

            if (u_i_E_d > 0) {
                u_i_E_d = u_i_E_d - u_i_j_d;
                u_graphics_a.setClip(0, 0, 176, 208);
                um_b_88(38, 61);
            }

            u_graphics_a.setClip(0, 20, 176, 188);
            if ((u_oc_a.u_b_a <= 0 || u_oc_a.u_b_b >= 4) && u_oc_a.u_b_b != 2) {
                if (u_oc_a.u_b_e == 1) {
                    u_graphics_a.setColor(u_i_aj);
                    u_graphics_a.fillRect(2, 164, u_aoa_a[9].um_d_118(12) + 5, u_aoa_a[9].um_e_129(12) + 2);
                    u_oc_a.u_b_e = 0;
                }
            } else {
                u_oc_a.u_b_c = (byte)(u_oc_a.u_b_a > 0 ? 0 + u_i_d_d % 7 : u_oc_a.u_b_c);
                if (u_oc_a.u_b_c == 6) {
                    u_oc_a.u_b_c = (byte)(u_oc_a.u_b_c + (byte)u_i_bz);
                }

                u_aoa_a[9].um_b_96(u_graphics_a, 12, 10, 173, 0);
                if (u_oc_a.u_b_b == 2) {
                    u_graphics_a.setColor(16711680);
                    u_graphics_a.drawRect(2, 164, u_aoa_a[9].um_d_118(12), u_aoa_a[9].um_e_129(12));
                    u_graphics_a.drawRect(3, 165, u_aoa_a[9].um_d_118(12) - 2, u_aoa_a[9].um_e_129(12) - 2);
                }

                u_aoa_a[9].um_b_96(u_graphics_a, u_oc_a.u_b_c, 10, 173, 0);
            }
        }
    }

    private static int um_a_32(int var0, int var1, int var2, int var3) {
        int var4;
        if (var0 == 6) {
            var4 = 19 * (var0 + 1);
        } else {
            byte var5;
            int var6;
            if (var0 >= 7) {
                var5 = 19;
                var6 = var0 - 1;
            } else {
                var5 = 19;
                var6 = var0 + 1;
            }

            var4 = var5 * var6 - 4;
        }

        int var7 = var4;
        int var8 = (208 - var7) / 2;
        var7++;
        u_graphics_a.setColor(2171169);
        u_graphics_a.drawRect(3, var8, 170, var7);
        u_graphics_a.drawRect(4, var8 + 1, 168, var7 - 2);
        u_graphics_a.fillRect(5, var8 + 2, 168, 6);
        u_graphics_a.setColor(6293504);
        u_graphics_a.drawLine(5, var8 + 6 + 2, 171, var8 + 6 + 2);
        u_graphics_a.setColor(10489864);
        u_graphics_a.drawLine(5, var8 + 7 + 2, 171, var8 + 7 + 2);
        u_graphics_a.setColor(14155776);
        u_graphics_a.drawLine(5, var8 + 8 + 2, 171, var8 + 8 + 2);
        u_graphics_a.setColor(var1);
        u_graphics_a.fillRect(5, var8 + 11 + 5, 167, var7 - 12 - 5);
        u_graphics_a.setColor(16252928);
        u_graphics_a.fillRect(5, var8 + 8 + 2 + 1, 167, 5);
        int var9 = var2;
        var2 = var3;
        var3 = var9;
        u_graphics_a.setColor(16580608);
        u_aoa_c[0].u_i_d = 0;
        if (var3 >= 0) {
            u_aoa_c[0].um_a_56(UCls_b.um_a_21(var3), -1, -1);
            u_graphics_a.fillRect(176 - UCls_a.u_i_g - 3, 199, UCls_a.u_i_g + 3, 18);
            um_a_35(var3, 0, 174, 207, 40);
        }

        if (var2 >= 0) {
            u_aoa_c[0].um_a_56(UCls_b.um_a_21(var2), -1, -1);
            u_graphics_a.fillRect(0, 199, UCls_a.u_i_g + 3, 9);
            um_a_35(var2, 0, 2, 207, 36);
        }

        return var8;
    }

    private static void um_b_89(int var0, int var1, int var2) {
        u_graphics_a.setColor(var2);
        u_graphics_a.fillRect(5, var0 + 19 * var1 - 2, 167, 17);
        u_aoa_b[0].um_a_64(u_graphics_a, 1, 0, 5, var0 + 19 * var1 + 6, 0);
    }

    private static void um_p_165() throws Exception {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = u_i_M_d;
        int var5 = u_i_K_d;
        int var6 = u_ai_o[var4] - u_i_L_d;
        int var7 = -u_i_O_d;
        int var8 = -u_i_N_d;
        int var9 = -u_i_I_d;
        int var10 = u_oc_a.u_i_t * UCls_b.um_a_20(512 - (u_ai_o[u_oc_a.u_i_p] - u_i_L_d)) >> 12;
        if (u_oc_a.u_i_p != u_i_M_d) {
            var10 += UCls_b.um_a_20(512 - (u_ai_o[u_i_M_d] - u_i_L_d)) << 10 >> 12;
        }

        var9 -= var10 + u_i_Q_d;
        var0 = u_i_ah << 1;

        int var11;
        for (var11 = 0; var11 < 8; var11++) {
            u_as_e_d[var11] = 0;
            int var12 = -UCls_b.um_a_20(512 - var5);
            u_ai_C[var11] = var5;
            int var13 = UCls_b.um_a_20(var5) * UCls_b.um_a_20(var6) >> 12;
            int var14 = UCls_b.um_a_20(512 - var6);
            u_ai_v[var11] = var4;
            u_ai_w[var11] = var7;
            u_ai_x[var11] = var8;
            u_ai_y[var11] = var9;
            u_ai_z[var11] = var12;
            u_ai_A[var11] = var13;
            u_ai_B[var11] = var14;
            int var15 = var7 - u_i_ah;
            int var16 = var8;
            int var17 = var9;
            var7 += var12 << 10 >> 12;
            var8 += var13 << 10 >> 12;
            var9 += var14 << 10 >> 12;
            var1 = var7 - u_i_ah;
            var2 = var8;
            var3 = var9;
            u_ai_J[var11] = 0;
            u_ai_D[var11] = 0;
            if (var2 >= 500) {
                if (var16 < 500) {
                    var15 += (var1 - var15) * (500 - var16) / (var2 - var16);
                    var17 += (var3 - var17) * (500 - var16) / (var2 - var16);
                    var16 = 500;
                }

                int var18;
                int var19;
                int var20;
                int var21;
                label41: {
                    var20 = (u_i_H_d << 12) / var16;
                    var21 = u_i_U_d - (var17 * var20 >> 12);
                    var18 = 88 + (var15 * var20 >> 12);
                    var19 = var0 * var20 >> 12;
                    var21 = var21 + 1 & -2;
                    short var22;
                    if (var19 < -150) {
                        var18 += var19 - -150 >> 1;
                        var22 = -150;
                    } else {
                        if (var19 <= 800) {
                            break label41;
                        }

                        int var23 = var19 - 800;
                        var18 += (var23 >> 1) + var23 * u_i_O_d / (u_i_ah << 1);
                        var22 = 800;
                    }

                    var19 = var22;
                }

                u_ai_H[var11] = var18;
                u_ai_I[var11] = var21;
                u_ai_J[var11] = var19;
                u_ai_D[var11] = var20;
            }

            if (++var4 >= u_i_ao) {
                var4 = 0;
            }

            var5 += u_ai_n[var4];
            var6 = u_ai_o[var4] - u_i_L_d;
        }

        int[] ints;
        int var25;
        int var26;
        if (var2 != 0) {
            int var27 = (u_i_H_d << 12) / var2;
            int var28 = u_i_U_d - (var3 * var27 >> 12);
            int var29 = 88 + (var1 * var27 >> 12);
            int var30 = var0 * var27 >> 12;
            var28 = var28 + 1 & -2;
            u_ai_w[var11] = var7;
            u_ai_x[var11] = var8;
            u_ai_y[var11] = var9;
            if (var30 < -150) {
                var29 += var30 - -150 >> 1;
                var30 = -150;
            }

            u_ai_H[var11] = var29;
            u_ai_I[var11] = var28;
            u_ai_J[var11] = var30;
            ints = u_ai_D;
            var25 = var11;
            var26 = var27;
        } else {
            ints = u_ai_J;
            var25 = var11;
            var26 = 0;
        }

        ints[var25] = var26;
    }

    private static void um_q_167() {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        boolean var9 = false;
        var3 = 0;
        var4 = 0;
        var5 = 0;
        var6 = 0;
        var7 = false;
        var8 = false;
        var9 = false;
        int var10 = u_i_M_d;
        u_i_av = 180;
        int var11 = 180;
        int var12 = 0;
        int var13 = 176;
        int var14 = 176;
        u_graphics_a.setColor(16711680);

        for (int var15 = 0; var15 < 8; var15++) {
            boolean var16 = false;
            boolean var17 = false;
            if (u_ai_J[var15] == 0) {
                if (++var10 >= u_i_ao) {
                    var10 = 0;
                }
            } else {
                u_ai_E[var15] = var11;
                u_ai_F[var15] = var12;
                u_ai_G[var15] = var13;
                int var18 = u_ai_H[var15];
                int var19 = u_ai_I[var15];
                int var20 = u_ai_J[var15];
                int var21 = u_ai_H[var15 + 1];
                int var22 = u_ai_I[var15 + 1];
                int var23 = u_ai_J[var15 + 1];
                var1 = u_ab_d_d[var10] >> 2 & 3;
                var2 = u_ab_d_d[var10] >> 4 & 3;
                int var24;
                int var25;
                int var26;
                int var27;
                if (var1 <= 0 && var2 <= 0) {
                    var24 = var18;
                    var25 = var21;
                    var26 = var20;
                    var27 = var23;
                } else if (var1 + var2 >= u_b_c_d) {
                    var24 = var18 + (var20 >> 1);
                    var25 = var21 + (var23 >> 1);
                    var26 = 0;
                    var27 = 0;
                } else {
                    int var28 = var20 / u_b_c_d;
                    int var29 = var23 / u_b_c_d;
                    int var30 = var28 * var1;
                    int var31 = var29 * var1;
                    var24 = var18 + var30;
                    var26 = var20 - (var30 + var28 * var2);
                    var25 = var21 + var31;
                    var27 = var23 - (var31 + var29 * var2);
                }

                int var32 = var27;
                if (var1 != var3 || var2 != var4) {
                    var7 = false;
                }

                var3 = var1;
                var4 = var2;
                byte var33 = u_ab_i_d[var10];
                if (var19 >= 20 && var22 <= 180) {
                    int var34;
                    var0 = (var34 = u_ai_x[var15]) > u_i_ae ? (var34 - u_i_ae << 8) / (8192 - u_i_ae) : 0;
                    if ((var33 & 192) == 128) {
                        if (!var7) {
                            var8 = (var33 & 1) != 0;
                            var9 = (var33 & 2) != 0;
                        }

                        int var35 = (var10 & 1) == 0 ? u_i_aE : u_i_aF;
                        var35 = um_a_30(u_i_ad, var35, var0);
                        u_graphics_a.setColor(var35);
                        var34 = u_i_av;
                        if (var8) {
                            int var36;
                            int var37;
                            if (var24 < var25) {
                                var36 = var24;
                                var37 = var25;
                            } else {
                                var36 = var25;
                                var37 = var24;
                                if (var24 > var12) {
                                    u_ai_G[var15] = u_ai_G[var15] + (u_ai_F[var15] - var37);
                                    u_ai_F[var15] = var37;
                                }
                            }

                            if (var37 > var14) {
                                var37 = var14;
                            }

                            if (var37 > var12) {
                                if (!var7 || var15 == 0) {
                                    var36 = 0;
                                }

                                if (var36 < var12) {
                                    var36 = var12;
                                }

                                u_graphics_a.fillRect(var36, 20, var37 - var36, var34 - 20);
                                var13 += var12 - var37;
                                var12 = var37;
                            }

                            var16 = true;
                        }

                        if (var9) {
                            int var38 = var24 + var26;
                            int var39;
                            if ((var39 = var25 + var32) > var38) {
                                int var40 = var38;
                                var38 = var39;
                                var39 = var40;
                                if (var40 < var14) {
                                    u_ai_G[var15] = var39 - u_ai_F[var15];
                                }
                            }

                            if (var39 < var12) {
                                var39 = var12;
                            }

                            if (var39 < var14) {
                                if (!var7 || var15 == 0) {
                                    var38 = 176;
                                }

                                if (var38 > var14) {
                                    var38 = var14;
                                }

                                u_graphics_a.fillRect(var39, 20, var38 - var39, var34 - 20);
                                var13 = var39 - var12;
                            }

                            var17 = true;
                        }

                        var7 = true;
                    }

                    var14 = var12 + var13;
                    if (var19 < var22) {
                        if (var19 < var11) {
                            var11 = var19 + 1;
                        }

                        u_ai_E[var15] = var11;
                    } else if (var19 >= var22) {
                        int var41;
                        label194: {
                            var41 = var19;
                            if (var19 >= u_i_av) {
                                var27 = u_i_av - 2;
                            } else {
                                if (var41 < 180) {
                                    break label194;
                                }

                                var27 = 178;
                            }

                            var41 = var27;
                        }

                        if (var22 < 20) {
                            var22 = 20;
                        }

                        if (var41 >= var22 && u_ai_G[var15] > 0) {
                            int var42 = (var10 & 1) == 0 ? u_i_af : u_i_ag;
                            var42 = um_a_30(u_i_ac, var42, var0);
                            if ((var33 & 192) == 64) {
                                int var43 = var33 & 15;
                                int var44 = u_aai_e[var43][0];
                                int var45 = u_aai_e[var43][1];
                                int var46 = u_ai_p[var43];
                                int var47 = u_ai_D[var15 + 1];
                                if (!var7) {
                                    var8 = false;
                                    var9 = false;
                                    byte var48 = u_ab_f_d[var43];
                                    int var49 = u_ai_D[var15];
                                    int var50 = var46 * var49 >> 12;
                                    if ((var48 & 1) != 0) {
                                        var5 = var24 - var50;
                                        var8 = true;
                                    }

                                    if ((var48 & 2) != 0) {
                                        var6 = var24 + var26 + var50;
                                        var9 = true;
                                    }

                                    var7 = true;
                                }

                                var46 = var46 * var47 >> 12;
                                int var51 = 0;
                                if (var8) {
                                    int var52 = var5;
                                    int var53;
                                    var5 = var53 = var25 - var46;
                                    um_a_38(var52, var53, var24 + 4, var25 + 4, var19, var22, var12, var42, var44);
                                    var16 = true;
                                    var51 = Math.max(var24, var25);
                                }

                                if (var9) {
                                    int var54 = var6;
                                    int var55;
                                    var6 = var55 = var25 + var32 + var46;
                                    um_a_39(var54, var55, var24 + var26 - 4, var25 + var32 - 4, var19, var22, var51, var14, var42, var45);
                                    var17 = true;
                                }
                            }

                            if (!var16) {
                                int var56 = Math.min(Math.max(var24, var25) + 4, var14);
                                if (var12 < var56) {
                                    u_graphics_a.setColor(var42);
                                    u_graphics_a.fillRect(var12, var22, var56 - var12, var19 - var22);
                                }
                            }

                            if (!var17) {
                                int var57 = Math.max(Math.min(var24 + var26, var25 + var32) - 4, var12);
                                if (var14 > var57) {
                                    u_graphics_a.setColor(var42);
                                    u_graphics_a.fillRect(var57, var22, var14 - var57, var19 - var22);
                                }
                            }

                            int var58 = (var21 - var18 << 16) / (var22 - var19 - 1);
                            int var59 = (var23 - var20 << 16) / (var22 - var19 - 1);
                            int var60 = (var18 << 16) + (var41 - var19) * var58;
                            int var61 = (var20 << 16) + (var41 - var19) * var59;
                            var58 *= 2;
                            var59 *= 2;
                            if (var1 + var2 >= u_b_c_d) {
                                var27 = var22;
                            } else {
                                while (var41 >= var22) {
                                    int var62;
                                    int var63;
                                    int var64 = var63 = var62 = var61 >> 16;
                                    int var65 = var60 >> 16;
                                    int var66 = var63 / u_b_c_d * var1;
                                    var65 += var66;
                                    var64 -= var66 + var63 / u_b_c_d * var2;
                                    int var67;
                                    if ((var67 = var65 - u_ai_F[var15]) < 0) {
                                        var64 += var67;
                                        var65 = u_ai_F[var15];
                                    }

                                    if ((var67 = u_ai_F[var15] + u_ai_G[var15] - (var65 + var64)) < 0) {
                                        var64 += var67;
                                    }

                                    int var68;
                                    label169: {
                                        var68 = u_i_aG;
                                        int var69 = u_ai_m[6];
                                        int var70 = u_ai_m[5];
                                        if (var63 >= var69) {
                                            var0 = (var63 - var69 << 8) / (800 - var69);
                                            var27 = u_i_ab;
                                        } else {
                                            if (var63 > var70) {
                                                break label169;
                                            }

                                            var0 = (var70 - var63 << 8) / (var70 - -150);
                                            var27 = u_i_ac;
                                        }

                                        var68 = um_a_30(var27, var68, var0);
                                    }

                                    u_graphics_a.setColor(var68);
                                    um_c_111(var65, var41, var64, 2);
                                    var41 -= 2;
                                    var60 -= var58;
                                    var61 -= var59;
                                }

                                var27 = var41 + 2;
                            }

                            u_i_av = var27;
                        }
                    }
                }

                if (++var10 >= u_i_ao) {
                    var10 = 0;
                }

                if ((var33 & 32) != 0) {
                    var7 = false;
                }
            }
        }

        u_ai_F[8] = var12;
        u_ai_G[8] = var13;
    }

    private static void um_h_147(int var0) throws Exception {
        u_oc_a.um_d_119(var0);
        u_oc_a.um_f_138(var0);
        if (u_z_q) {
            u_oc_b.um_c_106(var0);
            u_oc_b.um_f_138(var0);
        }

        u_oc_a.um_b_83();
        if (u_z_q && u_oc_b.u_z_a_c) {
            u_oc_b.um_b_83();
            u_oc_b.um_a_18();
        }

        label146: {
            int var1;
            label162: {
                if (u_z_q) {
                    if (u_z_k) {
                        break label146;
                    }

                    if (u_i_o_d == 0 || u_i_o_d == 3 || u_i_o_d == 5 || u_i_o_d == 8) {
                        u_i_aK = UCls_c.u_aai_a_c[u_oc_b.u_i_b_c][2];
                        if (!u_oc_b.u_z_a_c || u_oc_b.um_a_49(u_oc_a) <= 0) {
                            break label146;
                        }

                        var1 = u_i_aK + 1;
                        break label162;
                    }

                    if (u_i_o_d != 1) {
                        if (u_i_o_d != 2) {
                            break label146;
                        }

                        int var2 = u_i_aO + u_ai_j_d[19];
                        int var3 = u_ai_i_d.length - 1;

                        while (true) {
                            if (var3 < 0) {
                                break label146;
                            }

                            if (var2 > u_ai_i_d[var3]) {
                                var1 = u_ai_i_d.length - 1 - var3;
                                break label162;
                            }

                            var3--;
                        }
                    }

                    int var4;
                    if ((var4 = u_ai_j_d[20]) >= u_ai_i_d[0]) {
                        var1 = u_ai_i_d.length;
                        break label162;
                    }
                }

                var1 = 0;
            }

            u_i_aK = var1;
        }

        if (u_i_C_d != u_i_aK) {
            u_i_B_d |= 16;
            u_i_C_d = u_i_aK;
            u_z_g_d = true;
        }

        u_i_U_d = 117 + (u_i_Y_d >> 1);
        u_i_P_d = u_i_P_d + (Math.min(Math.max(var0, 0), 4096) * ((-u_oc_a.u_i_l_c >> 4) - u_i_P_d) >> 12);
        if (Math.abs(u_i_P_d) > 150) {
            u_i_P_d = (u_i_P_d >= 0 ? 1 : -1) * 150;
        }

        u_i_Q_d = u_i_Q_d + (Math.min(Math.max(var0 * 5, 0), 4096) * (u_oc_a.u_i_v - u_i_Q_d) >> 12);
        u_i_M_d = u_oc_a.u_i_p;
        u_i_N_d = u_oc_a.u_i_t - (640 + u_i_J_d);
        int var5;
        short var6;
        int var7;
        if (u_i_N_d < 0) {
            u_i_N_d += 1024;
            u_i_M_d--;
            if (u_i_M_d < 0) {
                u_i_M_d = u_i_M_d + u_i_ao;
            }

            u_i_K_d = -(u_ai_n[u_oc_a.u_i_p] * u_oc_a.u_i_t) >> 10;
            u_i_O_d = u_oc_a.u_i_r;
            u_i_O_d = u_i_O_d - (UCls_b.um_a_20(512 - u_i_K_d) << 10 >> 12);
            var5 = u_i_O_d;
            var6 = 512;
            var7 = u_i_K_d + u_ai_n[u_oc_a.u_i_p];
        } else {
            u_i_K_d = u_ai_n[u_oc_a.u_i_p] * (1024 - u_oc_a.u_i_t) >> 10;
            var5 = u_oc_a.u_i_r;
            var6 = 512;
            var7 = u_i_K_d;
        }

        u_i_O_d = var5 - (UCls_b.um_a_20(var6 - var7) * u_oc_a.u_i_t >> 12);
        if (!u_z_n) {
            u_i_O_d = u_i_O_d + u_i_P_d;
        }

        u_i_L_d = u_i_L_d + (Math.min(Math.max(var0 * 3, 0), 4096) * (u_ai_o[u_i_M_d] - u_i_L_d) >> 12);
        boolean var8 = false;
        u_i_W_d = u_i_V_d + u_ai_I[u_ai_I.length - 1] - 120;
        if (u_i_W_d <= 20) {
            u_i_W_d = 21;
        }

        um_g_144(var0);
        u_i_bi += 3;
        if (u_i_bi >= 1000) {
            u_oc_a.u_ai_a_c[1] = u_oc_a.u_ai_a_c[2] * 120 / 100;
            u_i_bi = 1000;
            if (u_i_o_d != 0 && u_i_o_d != 5 && u_i_o_d != 7 && u_i_o_d != 2 && u_i_o_d != 1 && !UCls_c.u_z_d) {
                UCls_c.u_z_d = true;
                UCls_c.u_z_e = false;
                um_c_104();
            }
        } else {
            if (u_i_bi < 0) {
                u_i_bi = 0;
            }

            u_oc_a.u_ai_a_c[1] = u_oc_a.u_ai_a_c[2];
            if (u_i_o_d != 2 && u_i_o_d != 1 && UCls_c.u_z_d) {
                UCls_c.um_a_17();
            }
        }

        if (u_i_o_d == 8 && !u_z_k) {
            u_ai_T[0] = u_ai_T[0] + u_i_aK + 2 + (u_i_aK > 0 ? 1 : 0);
            u_ai_T[1] = u_ai_T[1] + (u_i_aK < 1 ? 2 : 1);
            u_ai_T[2] = u_ai_T[2] + (u_i_aK < 2 ? 3 : 2);
            u_ai_T[3] = u_ai_T[3] + (u_i_aK < 3 ? 4 : 3);
        }
    }

    private static void um_r_169() throws Exception {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        boolean var3 = false;

        for (int var4 = 7; var4 >= 0; var4--) {
            int var5 = u_ai_v[var4];
            int var6 = u_ai_w[var4];
            int var7 = u_ai_x[var4];
            int var8 = u_ai_y[var4];
            int var9 = u_ai_D[var4];
            int var10 = var7 > u_i_ae ? (var7 - u_i_ae << 8) / (8192 - u_i_ae) : 0;
            int var11;
            if ((var11 = u_ab_i_d[var5]) != 0 && (var11 & 192) == 192) {
                int var12;
                int var13;
                int var14;
                if (var4 == 0) {
                    var12 = 0;
                    var13 = 176;
                    var14 = 20;
                } else {
                    var13 = (var12 = u_ai_H[var4]) + u_ai_J[var4];
                    var14 = u_i_U_d - ((var8 + u_i_aD) * var9 >> 12);
                }

                int var15 = var14;
                if (var3) {
                    int var16;
                    if ((var5 & 1) == 0) {
                        var16 = u_i_aw;
                        var14 = u_i_ax;
                    } else {
                        var16 = u_i_ay;
                        var14 = u_i_az;
                    }

                    int var17 = var14;
                    if (var10 > 0) {
                        var16 = um_a_30(u_i_ad, var16, var10);
                        var17 = um_a_30(u_i_ad, var17, var10);
                    }

                    int var18 = u_ai_I[var4 + 1];
                    u_graphics_a.setColor(var17);
                    um_c_111(var12, var15, var13 - var12, var2 - var15);
                    u_graphics_a.setColor(var16);
                    um_c_111(var12, var2, var0 - var12, var18 - var2);
                    um_c_111(var1, var2, var13 - var1, var18 - var2);
                }

                var0 = var12;
                var1 = var13;
                var2 = var15;
                var3 = true;
                if ((var11 & 16) != 0) {
                    int var19 = (var13 - var12) * u_i_aB >> 10;
                    int var20 = u_ai_I[var4];
                    int var21 = var15 - (var20 - var15) * u_i_aC / u_i_aD;
                    int var22 = u_i_aA;
                    if (var10 > 0) {
                        var22 = um_a_30(u_i_ad, var22, var10);
                    }

                    u_graphics_a.setColor(var22);
                    um_c_111(var12 - var19, var21, var19, var20 - var21);
                    um_c_111(var13, var21, var19, var20 - var21);
                    um_c_111(var12, var21, var13 - var12, var15 - var21);
                    var3 = false;
                }
            }

            if ((var11 = u_as_d_d[var5]) != 0 && var7 > 500) {
                if (((var11 & '\uf000') == 12288 || (var11 & '\uf000') == 28672) && var4 != 0 && var4 < 15) {
                    boolean var23 = (var11 & 2048) != 0;
                    int var24 = var11 & 2047;
                    int var25 = 0;

                    for (int var26 = 0; var26 < u_ab_e_d[var24]; var26++) {
                        short[] shorts;
                        if ((shorts = u_aaas_a[var24][var26])[0] == 0) {
                            var25 = shorts[3] + (shorts[2] << 8) + (shorts[1] << 16);
                            if (var10 != 0) {
                                var25 = um_a_30(u_i_ad, var25, var10);
                            }
                        } else if (shorts[0] == 1) {
                            int var28;
                            int var29;
                            if (var23) {
                                var28 = (var29 = -shorts[1] + var6) - shorts[3];
                            } else {
                                var29 = (var28 = shorts[1] + var6) + shorts[3];
                            }

                            int var30;
                            int var31 = (var30 = shorts[2] + var8) + shorts[4];
                            var28 = 88 + (var28 * var9 >> 12);
                            var29 = 88 + (var29 * var9 >> 12);
                            var31 = u_i_U_d - (var31 * var9 >> 12);
                            var30 = u_i_U_d - (var30 * var9 >> 12);
                            u_graphics_a.setColor(var25);
                            um_c_111(var28, var31, var29 - var28, var30 - var31);
                        } else if (shorts[0] == 2) {
                            int var32 = var4 + (shorts[2] >> 14);
                            int var33 = var4 + (shorts[4] >> 14);
                            int var34 = var4 + (shorts[6] >> 14);
                            if (var32 < 8 && var33 < 8 && var34 < 8) {
                                int var35 = u_ai_D[var32];
                                int var36 = u_ai_D[var33];
                                int var37 = u_ai_D[var34];
                                if (var35 != 0 && var36 != 0 && var37 != 0) {
                                    int var38 = (shorts[2] & 8191) + u_ai_y[var32];
                                    int var39 = (shorts[4] & 8191) + u_ai_y[var33];
                                    int var40 = (shorts[6] & 8191) + u_ai_y[var34];
                                    int var41;
                                    int var42;
                                    int var43;
                                    if (var23) {
                                        var41 = -shorts[1] + u_ai_w[var32];
                                        var42 = -shorts[3] + u_ai_w[var33];
                                        var43 = -shorts[5];
                                    } else {
                                        var41 = shorts[1] + u_ai_w[var32];
                                        var42 = shorts[3] + u_ai_w[var33];
                                        var43 = shorts[5];
                                    }

                                    int var44 = var43 + u_ai_w[var34];
                                    var41 = 88 + (var41 * var35 >> 12);
                                    var42 = 88 + (var42 * var36 >> 12);
                                    var44 = 88 + (var44 * var37 >> 12);
                                    var38 = u_i_U_d - (var38 * var35 >> 12);
                                    var39 = u_i_U_d - (var39 * var36 >> 12);
                                    var40 = u_i_U_d - (var40 * var37 >> 12);
                                    u_graphics_a.setColor(var25);
                                    um_a_37(var41, var38, var42, var39, var44, var40);
                                }
                            }
                        }
                    }
                }

                if ((var11 & '\uf000') == 4096) {
                    boolean var45 = var11 == 0;
                    int var46 = var11 & 2047;
                    int var47 = u_as_a_d[var46];
                    var46 = u_ab_g_d[var46] & 255;
                    var47 += var6;
                    int var48 = u_ai_q[var46] + var8;
                    int var49 = Math.min(4096, (640 + u_i_J_d << 12) / var7);
                    var47 = 88 + (var47 * var9 >> 12);
                    int var50 = u_i_U_d - (var48 * var9 >> 12);
                    int var51 = um_a_20(var11 & 2047);
                    int var52 = u_ab_g_d[var11 & 2047] & 255;
                    if (u_ai_s[var51] == 0 || var52 == 2) {
                        um_a_34(6 + var46, var49, var47, var50, var45 ? 1 : 0);
                    }
                }
            }

            if (var4 <= 12) {
                UCls_c[] var53 = u_aaoc_a[var4];
                short var54 = u_as_e_d[var4];

                for (int var55 = 0; var55 < var54; var55++) {
                    var53[var55].um_c_104();
                }
            }

            for (int var56 = 0; var56 < u_aai_f.length && var4 > 0 && !u_z_k; var56++) {
                int var57;
                if ((u_aai_f[var56][0] & 4095) == var5 && ((var57 = u_aai_f[var56][0] >> 16 & 65535) == 4 || var57 == 7)) {
                    short var58 = (short)(u_aai_f[var56][1] & 65535);
                    int var59 = (short)((u_aai_f[var56][1] & -65536) >> 16 & 65535);
                    int var60 = 2621440 / Math.max(u_ai_x[var4], 1);
                    int var61 = 88 + (var58 + u_ai_w[var4]) * u_i_H_d / u_ai_x[var4];
                    int var62 = u_i_U_d - u_ai_y[var4] * u_i_H_d / u_ai_x[var4];
                    if (var57 == 7) {
                        var59 &= 4095;
                        var62 = (var62 = u_i_U_d + 10) - (var59 >> 4);
                    }

                    um_a_34(6 + var57, var60, var61, var62, 0);
                    if ((u_oc_a.u_i_p - var5 + u_i_ao) % u_i_ao <= (u_oc_a.u_i_p - u_oc_a.u_i_q + u_i_ao) % u_i_ao && Math.abs(u_oc_a.u_i_z - var61) < 60) {
                        u_oc_a.um_a_23(var57);
                        u_aai_f[var56][0] = -1;
                        u_oc_a.u_i_g_c = 0;
                    }

                    if (u_oc_b.u_z_a_c
                        && (u_oc_b.u_i_p - var5 + u_i_ao) % u_i_ao <= (u_oc_b.u_i_p - u_oc_b.u_i_q + u_i_ao) % u_i_ao
                        && Math.abs(u_oc_b.u_i_z - var61) < 40) {
                        u_oc_b.um_a_23(var57);
                        u_aai_f[var56][0] = -1;
                        u_oc_b.u_i_g_c = 0;
                        u_oc_b.u_i_G = 10;
                    }
                }
            }
        }
    }

    private static void um_a_38(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = var4;
        int var10;
        int var11;
        int var12;
        if (var1 > var0) {
            if (var0 < var6) {
                var9 = var5 + (var4 - var5) * (var6 - var1) / (var0 - var1) + 1;
                var0 = var6;
            }

            var10 = var0;
            var11 = var5;
            var12 = var1;
        } else {
            if (var1 < var6) {
                var1 = var6;
            }

            var10 = var1;
            var11 = var4;
            var12 = var0;
        }

        int var13 = var12;
        int var14;
        if ((var14 = Math.max(var2, var3)) > var6) {
            if (var14 > var13) {
                u_graphics_a.setColor(var7);
                u_graphics_a.fillRect(var10, var5, var14 - var10, var4 - var5);
            }

            u_graphics_a.setColor(var8);
            if (var13 > var6) {
                um_a_37(var0, var9, var1, var5, var10, var11);
            }

            if (var10 > var6) {
                u_graphics_a.fillRect(var6, var5, var10 - var6, var4 - var5);
            }
        }
    }

    private static void um_a_39(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = var4;
        int var11;
        int var12;
        int var13;
        if (var1 < var0) {
            if (var0 > var7) {
                var10 = var5 + (var4 - var5) * (var7 - var1) / (var0 - var1) + 1;
                var0 = var7;
            }

            var11 = var0;
            var12 = var1;
            var13 = var5;
        } else {
            if (var1 > var7) {
                var1 = var7;
            }

            var11 = var1;
            var12 = var0;
            var13 = var4;
        }

        int var14 = var13;
        int var15;
        if ((var15 = Math.min(var2, var3)) < var7) {
            if (var15 < var12) {
                u_graphics_a.setColor(var8);
                if (var15 < var6) {
                    var15 = var6;
                }

                u_graphics_a.fillRect(var15, var5, var11 - var15, var4 - var5);
            }

            u_graphics_a.setColor(var9);
            if (var12 < var7) {
                um_a_37(var0, var10, var1, var5, var11, var14);
            }

            if (var11 < var7) {
                u_graphics_a.fillRect(var11, var5, var7 - var11, var4 - var5);
            }
        }
    }

    private static void um_s_171() throws Exception {
        um_p_165();
        if (u_ai_G[8] > 0 || u_z_g_d) {
            int var0 = u_oa_a_d.um_e_129(0);
            u_oa_a_d.um_d_118(0);
            int var1;
            if ((var1 = u_i_W_d + var0) > u_i_av) {
                var0 = u_i_av - u_i_W_d;
                var1 = u_i_av;
            }

            if (u_i_W_d > 20) {
                u_graphics_a.setColor(u_i_Z_d);
                u_graphics_a.fillRect(0, 20, 176, Math.min(u_i_W_d, u_i_av) - 20);
            }

            u_graphics_a.setColor(u_i_aa_d);
            if (var0 > 0) {
                u_oa_a_d.um_b_96(u_graphics_a, 0, 88, u_i_W_d + 40, 0);
                u_graphics_a.setClip(0, 20, 176, 160);
            }

            if (var1 < u_i_av) {
                u_graphics_a.setColor(u_i_ac);
                u_graphics_a.fillRect(0, var1, 176, u_i_av - var1);
            }
        }

        um_q_167();
        if (u_z_q && u_oc_b.u_i_b_c >= 0) {
            um_a_50(u_oc_b);
        }

        um_a_50(u_oc_a);
        um_r_169();
    }

    private static void um_a_50(UCls_c var0) {
        if (var0.u_z_a_c) {
            int var1;
            if ((var1 = var0.u_i_p - u_ai_v[0]) < 0) {
                var1 += u_i_ao;
            }

            if ((var1 < 7 || var1 == 7 && var0.u_i_t < u_i_N_d) && var0.um_a_24(var1)) {
                short var2 = u_as_e_d[var1];
                UCls_c[] var3 = u_aaoc_a[var1];
                int var4 = 0;
                if (var2 < var3.length) {
                    while (var4 < var2 && var3[var4].u_i_t >= var0.u_i_t) {
                        var4++;
                    }

                    for (int var5 = var2; var5 > var4; var5--) {
                        var3[var5] = var3[var5 - 1];
                    }

                    var3[var4] = var0;
                    u_as_e_d[var1]++;
                }
            }
        }
    }

    private static void um_t_173() throws Exception {
        for (int var0 = 0; var0 < u_aai_f.length; var0++) {
            u_aai_f[var0][0] = -1;
        }

        u_i_H_d = 128;
        u_i_I_d = 1080;
        u_i_Y_d = 0;
        u_z_j = false;
        u_z_k = false;
        u_z_r = false;
        u_i_bi = 0;
        if (u_z_q) {
            u_oc_b.u_z_a_c = false;
        }

        u_oc_a.um_a_33(0, u_i_ao - 1, 1023, 0);
        u_oc_a.u_i_f_c = 0;
        UCls_c.u_i_P = 1;
        u_oc_a.u_z_a_c = true;
        UCls_c.u_i_T = -1;
        u_i_K_d = 0;
        u_i_L_d = 0;
        u_i_M_d = u_oc_a.u_i_p;
        u_i_N_d = u_oc_a.u_i_t - 640;
        u_i_O_d = u_oc_a.u_i_r;
        u_i_P_d = 0;
        u_i_R_d = 0;
        u_i_S_d = 0;
        if (u_i_N_d < 0) {
            u_i_N_d += 1024;
            u_i_M_d--;
            if (u_i_M_d < 0) {
                u_i_M_d = u_i_M_d + u_i_ao;
            }
        }

        u_i_U_d = 117;
        u_i_z_d = u_i_A_d / 4;
        u_i_aL = 0;
        u_i_O_d = u_oc_a.u_i_r;
        if (u_z_q) {
            UCls_c.um_e_128();
        }

        u_i_aK = u_i_o_d == 1 ? 0 : (u_i_o_d == 2 ? u_ai_i_d.length : u_i_aq);
        u_j_g = 0L;
        u_i_aM = u_i_o_d != 1 && u_i_o_d != 2 && u_i_o_d != 6 && u_i_o_d != 7 ? 3 : 1;

        for (int var1 = 0; var1 < u_ai_j_d.length; var1++) {
            u_ai_j_d[var1] = 0;
        }

        u_i_aO = 0;
        if (u_i_o_d == 1) {
            u_i_aM = 1;
        }

        u_z_n = false;
        u_i_E_d = 0;
        u_i_F_d = -1;
        if (u_image_d == null) {
            u_image_d = Image.createImage(100, 18);
            u_graphics_e = u_image_d.getGraphics();
        }

        u_i_W_d = u_i_V_d;
        UCls_c.um_d_117();
        u_i_B_d = 0;
        u_i_C_d = u_i_aK;
        u_i_D_d = 1024;
        u_i_J_d = 0;
        u_i_T_d = 0;
        u_i_Q_d = 0;
        UCls_c.u_i_L = 0;
        UCls_c.u_i_W = 0;

        for (int var2 = 0; var2 < u_i_aq; UCls_c.u_aai_a_c[var2][2] = var2++) {
            int[] ints;
            byte var4;
            byte var5;
            if (var2 < 3) {
                ints = UCls_c.u_aai_a_c[var2];
                var4 = 1;
                var5 = 30;
            } else {
                ints = UCls_c.u_aai_a_c[var2];
                var4 = 1;
                var5 = 20;
            }

            ints[var4] = var5 * UCls_c.u_i_H >> 7;
            UCls_c.u_aai_a_c[var2][0] = UCls_c.u_aai_a_c[var2][1];
        }

        u_i_bs = -1;
        u_i_bt = -1;

        for (int var6 = 0; var6 < u_ai_s.length; var6++) {
            u_ai_s[var6] = 0;
        }

        u_oc_a.u_b_a = 0;
        u_oc_a.u_b_b = 0;
        u_oc_a.u_b_c = 0;
        u_oc_a.u_b_d = 9;
        u_oc_a.u_b_e = 0;
        u_oc_a.u_b_f = 0;
        u_oc_a.u_b_g = 0;
        u_oc_a.u_b_h = 0;
        u_oc_a.u_i_X = 0;
        u_ai_j_d[20] = 0;
        u_i_bu = 0;
        u_i_aW = 0;
        if (u_oc_b != null) {
            u_oc_b.u_b_a = 0;
            u_oc_b.u_b_b = 0;
            u_oc_b.u_b_c = 0;
            u_oc_b.u_b_d = 9;
            u_oc_b.u_b_e = 0;
            u_oc_b.u_b_f = 0;
            u_oc_b.u_b_g = 0;
            u_oc_b.u_b_h = 0;
            u_oc_b.u_i_X = 0;
        }

        u_z_g_d = true;
        if (u_i_o_d == 8) {
            u_ai_T[0] = 0;
            u_ai_T[1] = 0;
            u_ai_T[2] = 0;
            u_ai_T[3] = 0;
        }

        if (u_i_o_d == 7) {
            um_c_104();
            u_j_h = 0L;
        }
    }

    private static void um_u_175() {
        if (!u_z_k) {
            int var0 = 0;
            int var1 = u_oc_a.u_i_p;

            while (var0 < u_aai_f.length) {
                label63:
                if (u_aai_f[var0][0] != -1) {
                    int[] ints;
                    byte var3;
                    int var4;
                    label61: {
                        int var5;
                        switch (u_aai_f[var0][0] >> 16 & 65535) {
                            case 4:
                                int var6;
                                if ((var6 = (u_aai_f[var0][0] & 61440) >> 12) >= 8) {
                                    ints = u_aai_f[var0];
                                    var3 = 0;
                                    var4 = -1;
                                    break label61;
                                }

                                var6 = Math.max(1, var6 + 1);
                                ints = u_aai_f[var0];
                                var3 = 0;
                                var4 = (var1 + var6) % u_i_ao & 4095 | (var6 & 15) << 12;
                                var5 = u_aai_f[var0][0] & -65536;
                                break;
                            case 7:
                                int var7;
                                if ((var7 = (u_aai_f[var0][0] & 61440) >> 12) > 12) {
                                    ints = u_aai_f[var0];
                                    var3 = 0;
                                    var4 = -1;
                                    break label61;
                                }

                                var7++;
                                if ((u_aai_f[var0][1] & 1610612736) == 536870912) {
                                    var7 = 1;
                                }

                                u_aai_f[var0][0] = (var1 + var7) % u_i_ao & 4095 | (var7 & 15) << 12 | u_aai_f[var0][0] & -65536;
                                int var8 = (short)(u_aai_f[var0][1] & 65535);
                                int var9 = u_aai_f[var0][1] >> 16 & 4095;
                                if ((u_aai_f[var0][1] & 268369920) > 10485760) {
                                    u_aai_f[var0][1] = u_aai_f[var0][1] | 268435456;
                                }

                                if ((u_aai_f[var0][1] & 268435456) != 0) {
                                    int var10;
                                    if ((u_aai_f[var0][1] & 1610612736) == 536870912) {
                                        var8 += u_oc_a.u_i_r - var8 >> 1;
                                        var10 = var9 + (u_oc_a.u_i_v - var9 >> 1);
                                    } else if ((u_aai_f[var0][1] & 1610612736) == 1073741824 && u_oc_b.u_z_a_c) {
                                        var8 += u_oc_b.u_i_r - var8 >> 1;
                                        var10 = var9 + (u_oc_b.u_i_v - var9 >> 1);
                                    } else {
                                        int var11;
                                        if ((u_aai_f[var0][1] & 268369920) > 10485760) {
                                            var11 = var9;
                                            var3 = 16;
                                        } else {
                                            var11 = var9;
                                            var3 = 32;
                                        }

                                        var10 = var11 - var3;
                                    }

                                    var9 = var10;
                                    ints = u_aai_f[var0];
                                    var3 = 1;
                                    var4 = u_aai_f[var0][1] & -268435456 | var8 & 65535;
                                    var5 = (var9 & 4095) << 16;
                                } else {
                                    ints = u_aai_f[var0];
                                    var3 = 1;
                                    var4 = u_aai_f[var0][1] & 65535;
                                    var5 = (u_aai_f[var0][1] & -65536) + 4194304;
                                }
                                break;
                            default:
                                break label63;
                        }

                        var4 |= var5;
                    }

                    ints[var3] = var4;
                }

                var0++;
            }
        }
    }

    private static void um_v_177() {
        u_ai_g_d = new int[10];
        u_az_a_d = new boolean[10];
        u_ai_h_d = new int[10];
        u_z_i_d = true;
    }

    private static void um_i_150(int var0) {
        for (int var1 = 0; var1 < 10; var1++) {
            int[] ints;
            int var3;
            byte var4;
            if (var1 == 1 && u_z_x) {
                ints = u_ai_g_d;
                var3 = 0;
                var4 = 1;
            } else {
                ints = u_ai_g_d;
                var3 = var1;
                var4 = 0;
            }

            ints[var3] = var4;
            u_az_a_d[var1] = false;
        }

        u_i_m_d = 0;
        u_i_n_d = var0;
        u_z_i_d = true;
    }

    private static void um_j_153(int var0) {
        try {
            if (!UCls_b.um_a_28(0, 0)) {
                UCls_b.um_d_117();
                UCls_b.um_b_88(4, 0);
            }
        } catch (Exception e) {
        }

        int var2;
        if ((var2 = u_aai_a_d[u_i_n_d][var0 + 3]) == -1) {
            um_w_178();
        } else {
            int var3 = u_aai_a_d[var2][0];
            u_ai_h_d[u_i_m_d] = u_i_n_d;
            um_a_23(var3);
            u_i_n_d = var2;
            u_i_m_d++;
        }
    }

    private static void um_w_178() {
        if (u_i_m_d > 0) {
            u_i_m_d--;
            u_i_n_d = u_ai_h_d[u_i_m_d];
            u_z_i_d = true;
            um_a_23(u_aai_a_d[u_i_n_d][0]);
        }
    }

    private static boolean um_a_41(int var0, int var1, int var2, int var3, boolean var4) {
        u_i_l_d = 0;
        if (!u_z_i_d || u_ab_a_d[6] >= 0 && u_ab_a_d[13] >= 0) {
            int var5 = u_ai_g_d[var0];
            if (u_ab_a_d[var2] < 0) {
                label39: {
                    int[] ints;
                    int var7;
                    int var8;
                    if (u_ai_g_d[var0] == 0) {
                        if (!var4) {
                            break label39;
                        }

                        ints = u_ai_g_d;
                        var7 = var0;
                        var8 = var1;
                    } else {
                        ints = u_ai_g_d;
                        var7 = var0;
                        var8 = u_ai_g_d[var0];
                    }

                    ints[var7] = var8 - 1;
                }

                if (var5 != u_ai_g_d[var0]) {
                    u_i_l_d = -1;
                    u_az_a_d[var0] = true;
                }
            }

            if (u_ab_a_d[var3] < 0) {
                label31: {
                    int[] ints2;
                    int var10;
                    int var11;
                    if (u_ai_g_d[var0] == var1 - 1) {
                        if (!var4) {
                            break label31;
                        }

                        ints2 = u_ai_g_d;
                        var10 = var0;
                        var11 = 0;
                    } else {
                        ints2 = u_ai_g_d;
                        var10 = var0;
                        var11 = u_ai_g_d[var0] + 1;
                    }

                    ints2[var10] = var11;
                }

                if (var5 != u_ai_g_d[var0]) {
                    u_i_l_d = 1;
                    u_az_a_d[var0] = true;
                }
            }

            return false;
        } else {
            return true;
        }
    }

    private static void um_a_68(boolean var0, boolean var1) {
        u_aoa_c[0].u_i_d = 0;
        if (u_aai_a_d[u_i_n_d][2] == 10 && u_aai_a_d[u_i_n_d][1] != 10) {
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 197, 176, 11);
        }

        if (var1) {
            um_d_125(u_aai_a_d[u_i_n_d][2], true);
        }

        if (var0) {
            um_d_125(u_aai_a_d[u_i_n_d][1], false);
        }
    }

    private static void um_d_125(int var0, boolean var1) {
        var1 = !var1;
        short var2 = 0;
        byte var3 = 0;
        if (var0 != 10) {
            byte var4;
            if (var1) {
                var2 = 174;
                var4 = 40;
            } else {
                var2 = 2;
                var4 = 36;
            }

            var3 = var4;
            if (!var1 && u_z_w) {
                byte var5 = 9;
                if (u_i_f_d == 18) {
                    var5 = 13;
                }

                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(0, 208 - var5, 176, var5);
            }

            u_aoa_f[0].u_i_d = 0;
            um_a_35(var0, 0, var2, 207, var3);
        }
    }

    private static void um_f_140(int var0, int var1) {
        um_b_91(var0, var1, 0, 10791332, 4544093);
    }

    private static void um_b_91(int var0, int var1, int var2, int var3, int var4) {
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(11, 69, 154, 54);
        u_graphics_a.drawRect(12, 70, 152, 52);
        u_graphics_a.fillRect(13, 71, 152, 6);
        u_graphics_a.setColor(6293504);
        u_graphics_a.drawLine(13, 77, 163, 77);
        u_graphics_a.setColor(10489864);
        u_graphics_a.drawLine(13, 78, 163, 78);
        u_graphics_a.setColor(14155776);
        u_graphics_a.drawLine(13, 79, 163, 79);
        u_graphics_a.setColor(16252928);
        u_graphics_a.fillRect(13, 80, 151, 6);
        u_graphics_a.setColor(var4);
        u_graphics_a.fillRect(13, 86 + (var1 == 0 ? 18 : 0), 151, 18);
        u_graphics_a.setColor(var3);
        u_graphics_a.fillRect(13, 86 + (var1 == 1 ? 18 : 0), 151, 18);
        u_aoa_b[0].um_b_96(u_graphics_a, 0, 13, 94 + (var1 == 1 ? 18 : 0), 0);
        u_aoa_c[0].u_i_d = var2;
        um_a_35(var0, 0, 88, 79, 3);
        u_aoa_c[0].u_i_d = var1 == 0 ? 1 : 0;
        um_a_35(39, 0, 88, 94, 3);
        u_aoa_c[0].u_i_d = var1 == 1 ? 1 : 0;
        um_a_35(38, 0, 88, 112, 3);
    }

    private static void um_x_179() {
        if (u_image_c == null) {
            try {
                UCls_b.um_a_52("/5");
                u_image_c = UCls_b.um_a_22(0);
                UCls_b.um_b_83();
            } catch (Exception e) {
            }
        }

        u_graphics_a.drawImage(u_image_c, 0, 0, 0);
        u_aoa_c[0].u_i_d = 1;
        u_aoa_c[0].u_i_d = 0;
    }

    private static void um_g_145(int var0, int var1) {
        u_i_u_d = var0;
        u_i_v_d = var1;
    }

    private static void um_h_148(int var0, int var1) {
        u_i_u_d = var0;
        u_i_v_d = var1;
    }

    private static boolean um_c_107(int var0) throws Exception {
        boolean var1 = false;
        if (var0 == 0) {
            if (u_ab_a_d[5] < 0 || u_ab_a_d[7] < 0 || u_ab_a_d[6] < 0 || u_ab_a_d[13] < 0) {
                u_i_y_d = (u_i_y_d + 1) % 2;
                var1 = true;
            }

            if (var1) {
                if (u_i_y_d == 0) {
                    UCls_b.um_d_117();
                } else {
                    UCls_b.um_d_117();
                    UCls_b.um_b_88(4, 0);
                }
            }
        }

        return var1;
    }

    private static void um_y_180() {
        if (u_image_a == null) {
            u_image_a = Image.createImage(176, 208);
            u_graphics_c = u_image_a.getGraphics();
        }

        u_graphics_d = u_graphics_a;
        u_graphics_b = u_graphics_a = u_graphics_c;
    }

    private static void um_z_181() {
        u_graphics_b = u_graphics_a = u_graphics_d;
        u_graphics_d = null;
    }

    private static void um_A_1() {
        if (u_image_a != null) {
            u_graphics_a.drawImage(u_image_a, 0, 0, 0);
        }
    }

    private static void um_B_2() {
        int var0;
        if (u_i_x_d == -1) {
            u_i_w_d = u_i_w_d - u_i_j_d;
            if (u_i_w_d > 0) {
                return;
            }

            var0 = 0;
        } else {
            u_i_w_d = 16000;
            var0 = u_i_x_d + 1;
        }

        u_i_x_d = var0;
    }

    private static void um_c_110(int var0, int var1, int var2) {
        u_aoa_b[0].um_a_64(u_graphics_a, 1, 0, var0, var1, 0);
    }

    private static void um_d_123(int var0, int var1, int var2) {
        u_graphics_a.setColor(4544093);
        um_c_111(var0, var1, 176 - var0 * 2, var2);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(var0 - 1, var1 - 1, 176 - var0 * 2 + 1, var2 + 1);
    }

    private boolean um_d_120(int var0) {
        if (u_z_h_d || u_z_b_d) {
            u_ai_g_d[var0] = 0;
        }

        if (u_z_g_d) {
            u_ai_g_d[var0] = 0;
            u_z_g_d = false;
            um_y_180();
            um_d_124(0, 0, 176, 208);
            um_g_145(88, 103 + u_ai_g_d[var0] * 16);
            um_a_43(-1, u_i_g_d == 17 ? 3 : 188, u_ai_aa);
            um_b_99(false);
            um_a_32(2, 8620939, -1, -1);
            um_d_125(33, true);
            um_d_125(35, false);
            um_z_181();
            um_d_124(0, 0, 176, 208);
            um_A_1();
            u_i_l_d = 1;
        }

        if (u_i_l_d != 0) {
            um_A_1();
            u_graphics_a.setColor(10791332);
            u_graphics_a.fillRect(5, 94 + u_ai_g_d[var0] % 2 * 18, 167, 17);
            u_aoa_f[0].u_i_d = 1;
            um_a_35(140, 0, 88, 86, 3);
            u_aoa_f[0].u_i_d = 0;
            if (u_ai_g_d[var0] % 2 == 0) {
                u_aoa_f[0].u_i_d = 1;
            }

            um_a_35(39, 0, 88, 103, 3);
            u_aoa_f[0].u_i_d = 0;
            if (u_ai_g_d[var0] % 2 == 1) {
                u_aoa_f[0].u_i_d = 1;
            }

            um_a_35(38, 0, 88, 119, 3);
            um_h_148(83 - (UCls_a.u_i_g >> 1), 103 + u_ai_g_d[var0] % 2 * 16);
            um_c_110(u_i_u_d - 39, u_i_v_d - 0, 0);
        }

        if (u_ab_a_d[14] < 0) {
            u_ai_g_d[var0] = 0;
            return true;
        } else {
            return um_a_41(var0, 2, 3, 9, true);
        }
    }

    private void um_C_3() throws Exception {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        byte var4 = 0;
        byte var5 = 0;
        boolean var6 = false;
        u_i_j_d = u_i_e_d << 2;
        if (u_i_f_d >= 47 && !u_z_k && (u_z_h_d || u_ab_a_d[13] < 0)) {
            u_i_i_d = u_i_f_d;
            if (!u_z_h_d) {
                um_D_4();
            }

            um_a_23(32);
            um_g_143();
        }

        switch (u_i_f_d) {
            case 0:
                if (u_b_a_d == 0) {
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 0, 176, 208);
                    UCls_b.um_d_117();
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 1) {
                    u_b_a_d++;
                    return;
                }

                um_a_23(-1);
                return;
            case 1:
                Thread.yield();
                UCls_b.um_a_52("/3");
                u_image_b = UCls_b.um_a_22(0);
                UCls_b.um_b_83();
                um_a_23(2);
                return;
            case 2:
                long var7;
                if ((var7 = u_j_b - u_j_f) < 0L) {
                    var7 = -var7;
                }

                um_d_124(0, 0, 176, 208);
                if (u_b_a_d != 0 && (!u_z_g_d || u_b_a_d > 5)) {
                    if (u_b_a_d == 6 || u_z_g_d && u_b_a_d <= 15) {
                        u_graphics_a.setColor(16777215);
                        um_c_111(0, 0, 176, 208);
                        u_graphics_a.drawImage(u_image_b, 88, 104, 3);
                    }
                } else {
                    u_graphics_a.setColor(16777215);
                    um_c_111(0, 0, 176, 208);
                    u_graphics_a.drawImage(u_image_b, 88, 104, 3);
                    u_z_g_d = false;
                }

                if (u_b_a_d == 0) {
                    u_j_f = u_j_b;
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 1) {
                    um_j_152();
                    um_l_157();
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 2) {
                    UCls_b.um_a_52("/6");
                    UCls_b.um_c_106(0);
                    u_str_a_d = UCls_b.um_a_21(0 + u_i_k_d);
                    UCls_b.um_a_27(1, u_i_k_d);
                    UCls_b.um_b_83();
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 3) {
                    UCls_b.um_a_52("/9");
                    um_c_109(0, 0);
                    UCls_b.um_b_83();
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 4) {
                    UCls_b.um_a_52("/11");
                    um_a_46(0, true);
                    UCls_b.um_b_83();
                    UCls_b.um_a_52("/4");
                    UCls_b.um_b_83();
                    um_L_12();
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 5 && var7 > 4000L) {
                    u_i_t_d = 0;
                    u_b_a_d++;
                    u_j_f = u_j_b;
                    UCls_b.um_a_52("/3");
                    u_image_b = UCls_b.um_a_22(1);
                    UCls_b.um_b_83();
                    u_z_g_d = true;
                    return;
                }

                if (u_b_a_d == 6) {
                    UCls_b.um_a_52("/3");
                    u_image_b = UCls_b.um_a_22(1);
                    UCls_b.um_b_83();
                    u_z_g_d = true;
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d > 6 && u_b_a_d < 16) {
                    u_b_a_d++;
                    return;
                }

                if (u_b_a_d == 16) {
                    u_b_a_d++;
                    u_j_f = u_j_b;
                    return;
                }

                if (u_b_a_d == 17 && this.u_i_bl < 4000) {
                    if (this.u_i_bl == 0) {
                        um_c_104();
                        UCls_b.um_a_52("/6");
                        UCls_b.um_c_106(0);
                        this.u_str_c = um_a_55(UCls_b.um_a_21(10), 0, 176);
                        u_aoa_c[0].um_a_51(this.u_str_c);
                        this.u_i_bj = UCls_a.u_i_h;
                        this.u_str_d = um_a_55(UCls_b.um_a_21(11), 0, 176);
                        u_aoa_c[0].um_a_51(this.u_str_d);
                        this.u_i_bk = UCls_a.u_i_h;
                    }

                    boolean var8 = false;
                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.setColor(0);
                    um_c_111(0, 0, 176, 208);
                    u_aoa_c[0].u_i_d = 1;
                    String text;
                    byte var10;
                    byte var11;
                    short var12;
                    int var13;
                    if (this.u_i_bl < 2000) {
                        text = this.u_str_c;
                        var10 = 0;
                        var11 = 88;
                        var12 = 208;
                        var13 = this.u_i_bj;
                    } else {
                        text = this.u_str_d;
                        var10 = 0;
                        var11 = 88;
                        var12 = 208;
                        var13 = this.u_i_bk;
                    }

                    um_b_95(text, var10, var11, (var12 - var13) / 2, 17);
                    this.u_i_bl = um_a_16();
                    um_z_181();
                    UCls_b.um_a_27(1, u_i_k_d);
                    return;
                }

                if (u_b_a_d == 17 && var7 > 8000L) {
                    u_image_b = null;
                    u_image_a = null;
                    u_graphics_c = null;
                    um_a_24(4);
                    um_a_23(12);
                    return;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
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
                this.um_G_7();
                break;
            case 10:
                if (u_z_g_d) {
                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.setColor(0);
                    um_c_111(0, 0, 176, 208);
                }

                um_e_134(63, 198, u_b_a_d, 26);
                u_z_g_d = false;
                if (u_b_a_d > 0 && um_a_24(u_b_a_d)) {
                    um_i_150(0);
                    um_g_143();
                    um_h_146();
                    u_z_g_d = true;
                    return;
                }

                u_b_a_d++;
                return;
            case 11:
                u_image_a = null;
                u_graphics_c = null;
                um_m_159();
                um_h_146();
                return;
            case 12:
                if (u_z_g_d) {
                    u_ai_g_d[0] = 0;
                    um_g_145(48, 104 + u_ai_g_d[0] * 15);
                }

                if (u_z_g_d || u_z_h_d || u_i_l_d != 0) {
                    u_aoa_d[3].um_b_96(u_graphics_a, 0, 88, 104, 0);
                    um_f_140(24, u_ai_g_d[0]);
                    um_d_125(33, true);
                    um_d_125(10, false);
                }

                u_z_g_d = false;
                u_az_a_d[0] = false;
                if (um_a_41(0, 2, 3, 9, true)) {
                    u_i_y_d = u_ai_g_d[0];
                    u_z_w = true;
                    um_a_27(10, 13);
                    return;
                }
                break;
            case 13:
                if (u_b_a_d != 0) {
                    if (u_i_p_d <= 0) {
                        um_a_23(14);
                        u_image_c = null;
                        if (!u_z_C) {
                            try {
                                UCls_b.um_a_52("/5");
                                u_image_c = UCls_b.um_a_22(1);
                                UCls_b.um_b_83();
                            } catch (Exception e) {
                            }
                        }
                    }

                    u_i_p_d = 0;
                    return;
                }

                if (u_i_y_d != 0 && u_z_m) {
                    UCls_b.um_b_88(0, 0);
                    u_z_m = false;
                }

                um_d_124(0, 0, 176, 208);
                um_x_179();
                if ((u_j_c & 511L) <= 255L) {
                    u_aoa_c[0].u_i_d = 1;
                    um_a_35(1, 0, 88, 179, 33);
                }

                if (u_ab_a_d[6] < 0 || u_ab_a_d[6] < 0) {
                    u_i_p_d = 4000;
                    u_b_a_d++;
                    return;
                }
                break;
            case 14:
                label1099: {
                    int var15;
                    if (u_ab_a_d[u_ai_f_d[u_i_aN]] < 0) {
                        var15 = u_i_aN + 1;
                    } else {
                        if (!um_a_18()) {
                            break label1099;
                        }

                        var15 = 0;
                    }

                    u_i_aN = var15;
                }

                if (u_i_aN == u_ai_f_d.length) {
                    u_i_aN = 0;
                    u_z_p = !u_z_p;
                }

                if (u_z_p) {
                    if (u_ab_a_d[4] < 0) {
                        u_z_g_d = true;
                    } else if (u_ab_a_d[11] < 0) {
                        um_M_13();
                    }
                }

                if (u_z_b_d) {
                    if (u_i_y_d != 0 && u_z_m) {
                        UCls_b.um_b_88(0, 0);
                        u_z_m = false;
                    }

                    if (u_z_b_d && u_i_g_d == 10) {
                        um_i_150(0);
                    }

                    u_az_a_d[0] = true;
                    um_y_180();
                }

                UCls_a var16;
                (var16 = u_aoa_c[0]).u_i_d = 0;
                Math.min(20, 18);
                if (u_z_b_d || u_z_h_d) {
                    um_a_43(-1, 12, u_ai_aa);
                    um_b_99(false);
                    u_aoa_e[1].um_a_63(u_graphics_b, 0, 176 - u_aoa_e[1].um_d_118(0) - 5, 208 - u_aoa_e[1].um_e_129(0) - 10, 0);
                    um_a_68(true, true);
                    um_z_181();
                    if (u_z_h_d) {
                        return;
                    }
                }

                if (um_a_41(0, u_ai_a_d.length, 3, 9, true)) {
                    um_j_153(u_ai_g_d[0]);
                    u_az_a_d[0] = true;
                    return;
                }

                if (u_i_l_d != 0) {
                    return;
                }

                if (u_az_a_d[0] || u_z_g_d) {
                    um_A_1();

                    for (int var17 = 0; var17 < u_ai_a_d.length; var17++) {
                        byte var18 = 0;
                        if (var17 == u_ai_g_d[0]) {
                            var18 = 1;
                        }

                        um_a_60(UCls_b.um_a_21(u_ai_a_d[var17]), var17 == u_ai_g_d[0], 15, 43 + var17 * 18, var18);
                    }
                }

                um_a_60(UCls_b.um_a_21(u_ai_a_d[u_ai_g_d[0]]), true, 15, 43 + u_ai_g_d[0] * 18, 1);
                u_az_a_d[0] = false;
                u_z_g_d = false;
                return;
            case 15:
                if (this.um_d_120(u_i_m_d)) {
                    if (u_i_g_d == 17 && u_ai_g_d[u_i_m_d] == 1) {
                        u_ai_g_d[u_i_m_d] = 2;
                    }

                    um_j_153(u_ai_g_d[u_i_m_d]);
                    return;
                }
                break;
            case 17:
                if (u_z_g_d || u_az_a_d[u_i_m_d]) {
                    u_b_b_d = (byte)u_ai_b_d.length;
                    boolean var19 = false;
                    boolean var20 = false;
                    if (u_z_b_d) {
                        if (u_i_g_d == 14) {
                            u_ai_g_d[u_i_m_d] = 0;
                        }

                        um_y_180();
                        um_d_124(0, 0, 176, 208);
                        um_a_43(-1, 3, u_ai_aa);
                        um_b_99(false);
                        um_d_123(38, 72, 30);
                        um_a_68(true, true);
                        um_z_181();
                    }

                    um_A_1();

                    for (int var21 = 0; var21 < u_b_b_d; var21++) {
                        u_aoa_c[0].u_i_d = 0;
                        if (var21 == u_ai_g_d[u_i_m_d]) {
                            u_graphics_a.setColor(10791332);
                            um_c_111(38, 72 + 45 * var21 / 3, 100, 15);
                            u_aoa_c[0].u_i_d = 1;
                        }

                        um_a_35(u_ai_b_d[var21], 0, 56, 72 + var21 * 14 + 8, 6);
                        var4 = -1;
                        if (var21 == 0) {
                            var4 = (byte)(u_i_y_d == 0 ? 25 : 26);
                        }

                        if (var4 != -1) {
                            StringBuffer buffer;
                            String text2;
                            if (var21 == u_ai_g_d[u_i_m_d]) {
                                buffer = new StringBuffer().append(" \\3<\\3").append(UCls_b.um_a_21(var4));
                                text2 = "\\3>\\0";
                            } else {
                                buffer = new StringBuffer().append(" \\0<\\0").append(UCls_b.um_a_21(var4));
                                text2 = "\\0>\\0";
                            }

                            um_a_59(buffer.append(text2).toString(), 0, 48 + UCls_a.u_i_g + 8, 72 + var21 * 14 + 8, 6);
                        }
                    }

                    u_z_g_d = false;
                    u_az_a_d[u_i_m_d] = false;
                }

                if (u_i_l_d != 0) {
                    um_h_148(43, 72 + u_ai_g_d[u_i_m_d] * 14);
                }

                if (um_a_41(u_i_m_d, u_b_b_d, 3, 9, true)) {
                    if (u_ai_g_d[u_i_m_d] == 1) {
                        um_j_153(2);
                    }

                    u_i_l_d = 1;
                }

                if (u_i_m_d == 1) {
                    u_az_a_d[u_i_m_d] = u_az_a_d[u_i_m_d] || um_c_107(u_ai_g_d[u_i_m_d]);
                }

                if (u_ab_a_d[14] < 0) {
                    um_w_178();
                    return;
                }
                break;
            case 18:
                if (u_z_g_d) {
                    if (u_z_b_d) {
                        u_aoa_c[0].u_as_e[1] = (short)(u_aoa_c[0].u_as_e[1] + 10);
                        u_ai_g_d[u_i_m_d] = 0;
                        UCls_b.um_a_52("/8");
                        um_c_112(9, false);
                        UCls_b.um_b_83();
                        um_a_43(-1, 4, u_ai_aa);
                        um_y_180();
                        um_d_124(0, 0, 176, 208);
                        um_b_99(false);
                        um_a_68(true, true);
                        um_z_181();
                    }

                    u_az_a_d[u_i_m_d] = true;
                    u_z_g_d = false;
                    u_i_bm = 0;
                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.drawImage(u_image_a, 0, 0, 0);
                }

                int var24 = 178 - 3 * (u_aoa_c[0].u_as_e[1] + u_aoa_c[0].u_as_e[2]) - 10;
                if (u_az_a_d[u_i_m_d]) {
                    boolean var25 = false;
                    boolean var26 = false;
                    u_graphics_a.setClip(0, 20, 176, 20);
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 20, 176, 20);
                    um_a_59(UCls_b.um_a_21(u_ai_e_d[u_ai_g_d[u_i_m_d]]), 0, 88, 27, 17);
                    u_graphics_a.setClip(0, 0, 176, 208);
                    u_i_bm = 0;
                    u_graphics_a.setClip(0, 197 - var24 - 4, 176, var24 + 4);
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 197 - var24 - 4, 176, var24 + 4);
                    boolean var27 = false;
                    um_a_59("\\0" + (u_ai_g_d[u_i_m_d] + 1) + "/" + u_ai_d_d.length + "\\1", 0, 88, 186, 1);
                    int[] ints = new int[]{4, 4, 5, 0, 6, 1, 7, 2, 8, 5, 9, 3};

                    for (int var29 = 0; var29 < ints.length >> 1; var29++) {
                        if (u_ai_g_d[u_i_m_d] == ints[var29 << 1]) {
                            int var30 = ints[(var29 << 1) + 1];
                            u_aoa_a[9].um_b_96(u_graphics_a, var30, 29, 176, 0);
                        }
                    }

                    if (u_ai_g_d[u_i_m_d] != 0) {
                        u_aoa_e[0].um_a_63(u_graphics_b, 1, 2, 184, 0);
                    }

                    if (u_ai_g_d[u_i_m_d] != u_ai_d_d.length - 1) {
                        u_aoa_e[0].um_a_63(u_graphics_b, 0, 158, 184, 0);
                    }

                    u_az_a_d[u_i_m_d] = false;
                }

                label1149: {
                    u_aoa_c[0].um_a_58(UCls_b.um_a_21(u_ai_d_d[u_ai_g_d[u_i_m_d]]), -1, -1, 132);
                    int var31 = UCls_a.u_i_h;
                    u_graphics_a.setClip(0, 40, 176, 129);
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 40, 176, 129);
                    if (var31 > 180 - var24 - 20) {
                        um_b_95(u_aoa_c[0].um_a_58(UCls_b.um_a_21(u_ai_d_d[u_ai_g_d[u_i_m_d]]), -1, -1, 132), 0, 88, 54 - u_i_bm + var24 - 10, 17);
                        u_i_bm += 4;
                        if (u_i_bm <= var31 * 3) {
                            break label1149;
                        }
                    } else {
                        um_b_95(u_aoa_c[0].um_a_58(UCls_b.um_a_21(u_ai_d_d[u_ai_g_d[u_i_m_d]]), -1, -1, 132), 0, 88, 54, 3);
                    }

                    u_i_bm = 0;
                }

                um_a_41(u_i_m_d, u_ai_d_d.length, 5, 7, false);
                if (u_i_l_d != 0) {
                    u_az_a_d[u_i_m_d] = true;
                }

                if (u_ab_a_d[14] < 0) {
                    um_w_178();
                    u_aoa_c[0].u_as_e[1] = (short)(u_aoa_c[0].u_as_e[1] - 10);
                    return;
                }
                break;
            case 19:
                if (u_z_g_d) {
                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.setColor(0);
                    um_c_111(0, 0, 176, 208);
                    if (u_z_b_d) {
                        um_a_43(-1, 5, u_ai_aa);
                        u_i_aP = -1;
                        u_i_s_d = 89;
                        u_i_r_d = 0;
                        u_str_b = UCls_b.um_a_21(u_i_s_d);
                        u_str_b = u_str_b.replace('^', '\n');
                        u_i_t_d = -1;
                        um_y_180();
                        um_d_124(0, 0, 176, 208);
                        u_graphics_a.setColor(0);
                        um_c_111(0, 0, 176, 208);
                        um_z_181();
                    }

                    u_z_g_d = false;
                    um_e_135(false);
                    u_graphics_a.setColor(0);
                    um_c_111(0, 104, 176, 104);
                    um_a_68(true, true);
                }

                var3 = (var2 = (u_i_t_d + 1) % 208) / 16;
                if (u_i_t_d / 16 != var3) {
                    if (u_i_r_d >= u_str_b.length() && u_i_aP <= 0) {
                        u_i_s_d++;
                        if (u_i_s_d == 137) {
                            u_i_aP = var3;
                        }

                        if (u_i_s_d <= 138) {
                            u_str_b = null;
                            String text3 = UCls_b.um_a_21(u_i_s_d);
                            if (u_i_s_d == 90) {
                                String text4;
                                if ((text4 = GloftSORA.u_gloftSORA_a.getAppProperty("MIDlet-Version")) == null || text4.length() == 0) {
                                    text4 = "0.0.0";
                                }

                                text3 = text3 + text4;
                            }

                            u_str_b = text3;
                            u_str_b = u_str_b.replace('^', '\n');
                            u_i_r_d = 0;
                        }
                    }

                    um_y_180();
                    var1 = var3;
                    var3 *= 16;
                    um_c_111(0, var3, 176, 16);
                    if (u_i_s_d <= 138) {
                        if (u_i_aP >= 0) {
                            if (var1 - u_i_aP < 2) {
                                um_d_124(0, var3, 176, 16);
                                um_a_23(19);
                                um_d_124(0, 0, 176, 208);
                            }

                            if (var1 - u_i_aP >= 1) {
                                u_i_aP = -1;
                            }
                        } else {
                            var0 = u_i_r_d;

                            while (var0 < u_str_b.length() && u_str_b.charAt(var0) == ' ') {
                                var0++;
                            }

                            u_i_r_d = um_a_57(u_str_b, 0, var0, 156);
                            um_a_59(u_str_b.substring(var0, u_i_r_d), 0, 88, var3 + 2, 17);
                        }
                    }

                    um_z_181();
                }

                um_B_2();
                u_i_t_d = var2;
                if (var2 < 160) {
                    um_d_124(0, 20, 176, 160 - var2 + 52 - 21);
                    u_graphics_a.drawImage(u_image_a, 0, 20 - var2 - 48, 0);
                }

                var3 = Math.min(var2, 160);
                um_d_124(0, 180 - var3, 176, var3);
                u_graphics_a.drawImage(u_image_a, 0, 180 - var2, 0);
                um_d_124(0, 0, 176, 208);
                if (u_i_s_d > 150 || u_ab_a_d[14] < 0) {
                    um_w_178();
                    if (u_ab_a_d[14] >= 0) {
                        u_i_m_d++;
                        u_i_n_d = 10;
                        um_a_23(19);
                        return;
                    }
                }
                break;
            case 21:
                um_K_11();
                um_c_115(false);
                u_i_bC = 0;
                u_i_bz = 0;
                u_i_bA = 0;
                um_w_178();
                um_w_178();
                return;
            case 26:
                if (u_z_g_d && u_i_q_d != 10) {
                    int var34 = 35;
                    um_a_43(-1, 14, u_ai_aa);
                    um_e_135(false);
                    um_a_68(false, false);
                    if (u_i_q_d == 0 && (u_i_aS & 240) == 0 && (u_i_aS & 1048576) == 0) {
                        u_i_q_d = (u_i_aS & 15) != 0 ? 1 : ((u_i_aS & 3840) != 0 ? 2 : 10);
                    }

                    if (u_i_q_d < 3) {
                        u_aoa_c[0].um_b_98(u_graphics_a, "\\1" + um_a_21(83) + "\\0", 88, 35, 3);
                        if (u_i_q_d == 0 && (u_i_aS & 1048576) != 0) {
                            this.u_str_c = um_a_55("\\0" + um_a_21(161) + "\\0", 0, 166);
                            um_b_95(this.u_str_c, 0, 88, 53, 3);
                            var34 += 27;
                        }

                        if (u_i_q_d == 0 && (u_i_aS & 240) != 0 || u_i_q_d > 0) {
                            this.u_str_c = um_a_55("\\0" + um_a_21(44) + "\\0", 0, 176);
                            um_b_95(this.u_str_c, 0, 88, var34 + 18, 3);
                            int var35 = u_i_q_d == 0
                                ? 28 + (u_i_aS >> 4 & 15)
                                : (u_i_q_d == 1 ? u_ai_ab[9 * (u_i_aS & 15) + 4] : (u_i_q_d == 2 ? u_ai_ac[(u_i_aS >> 8 & 15) * 5 + 0] : 0));
                            u_aoa_c[0].um_b_98(u_graphics_a, "\\1" + um_a_21(var35) + "\\0", 88, var34 + 40, 3);
                        }
                    } else {
                        u_aoa_c[0].um_c_114(u_graphics_a, u_aoa_c[0].um_a_58("\\1" + um_a_21(201) + "\\0", -1, -1, 156), 88, 60, 3);
                    }

                    u_z_g_d = false;
                }

                if (u_i_d_d / 10 % 2 == 0) {
                    u_aoa_c[0].um_b_98(u_graphics_a, "\\0" + um_a_21(142) + "\\0", 88, 198, 3);
                }

                if (u_ab_a_d[6] < 0 || u_ab_a_d[6] < 0) {
                    label1170: {
                        int var36;
                        if (u_i_q_d == 0) {
                            u_i_aS &= 65295;
                            var36 = (u_i_aS & 15) != 0 ? 1 : ((u_i_aS & 3840) != 0 ? 2 : 10);
                        } else if (u_i_q_d == 1) {
                            u_i_aS &= 65520;
                            var36 = (u_i_aS & 3840) != 0 ? 2 : 10;
                        } else {
                            if (u_i_q_d != 2) {
                                break label1170;
                            }

                            u_i_aS &= 61695;
                            var36 = 10;
                        }

                        u_i_q_d = var36;
                    }

                    u_z_g_d = true;
                }

                if (u_i_q_d == 10) {
                    um_I_9();
                    um_a_23(14);
                    u_ai_g_d[0] = 0;
                    return;
                }
                break;
            case 28:
                um_d_125(10, true);
                um_d_125(10, false);
                if (u_i_y_d != 0) {
                    UCls_b.um_g_144(0);
                }

                UCls_b.um_a_21(u_aai_b[u_ab_c_d[1]][1]);
                if (u_z_s) {
                    um_a_23(29);
                    u_z_s = false;
                    return;
                }

                um_a_27(11, 29);
                return;
            case 29:
                if (u_z_g_d) {
                    if (u_z_b_d) {
                        u_b_a_d = 0;
                    }

                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.setColor(0);
                    um_c_111(0, 0, 176, 208);
                }

                if (u_b_a_d == 0) {
                    um_n_161();
                }

                um_e_134(63, 198, u_b_a_d, 26);
                u_z_g_d = false;
                if (!um_b_86(u_b_a_d++)) {
                    um_a_23(50);

                    for (int var37 = 0; var37 < u_ai_j_d.length; var37++) {
                        u_ai_j_d[var37] = 0;
                    }
                }
                break;
            case 30:
                um_n_161();
                if (u_z_j && u_i_aS != 0) {
                    um_a_27(10, 26);
                    u_i_q_d = 0;
                } else {
                    byte var38;
                    byte var39;
                    if (u_z_k && !u_z_l) {
                        var38 = 10;
                        var39 = 36;
                    } else {
                        var38 = 10;
                        var39 = 14;
                    }

                    um_a_27(var38, var39);
                }

                u_z_m = true;
                u_z_g_d = true;
                return;
            case 31:
                if (u_z_h_d) {
                    UCls_b.um_d_117();
                    um_a_23(32);
                    um_g_143();
                    return;
                }

                um_E_5();
                um_a_23(u_i_i_d);
                um_g_143();
                if (u_i_f_d == 50) {
                    UCls_b.um_d_117();
                    if (u_b_a_d < 6) {
                        UCls_b.um_b_88(8, 0);
                        return;
                    }

                    UCls_b.um_b_88(9, 0);
                    return;
                }
                break;
            case 32:
                if (u_z_g_d) {
                    um_s_171();
                    um_o_163();
                    if (u_z_c_d || u_z_b_d) {
                        u_ai_g_d[0] = 0;
                    }

                    u_az_a_d[0] = true;
                    u_z_g_d = false;
                    UCls_b.um_d_117();
                }

                if (u_az_a_d[0]) {
                    um_d_124(0, 0, 176, 208);
                    int var40 = um_a_32(6, 8620939, 15, 17);
                    um_a_35(3, 0, 88, var40 + 9, 3);

                    for (int var41 = 0; var41 < 6; var41++) {
                        u_aoa_c[0].u_i_d = 0;
                        if (var41 == u_ai_g_d[0]) {
                            u_graphics_a.setColor(10791332);
                            u_graphics_a.fillRect(5, 51 + 15 * var41 + 20 + 2, 167, 11);
                            u_aoa_c[0].u_i_d = 1;
                        }

                        var5 = -1;
                        if (var41 == 2) {
                            var5 = (byte)(u_i_y_d == 0 ? 10 : 11);
                        }

                        if (var5 == -1) {
                            um_a_35(u_ai_c_d[var41], 0, 88, 51 + 15 * var41 + 7 + 20 + 0, 3);
                        } else {
                            StringBuffer buffer2;
                            String text5;
                            if (var41 == u_ai_g_d[0]) {
                                buffer2 = new StringBuffer().append(UCls_b.um_a_21(u_ai_c_d[var41])).append(" \\3<\\3").append(UCls_b.um_a_21(var5));
                                text5 = "\\3>\\0";
                            } else {
                                buffer2 = new StringBuffer().append(UCls_b.um_a_21(u_ai_c_d[var41])).append(" \\0<\\0").append(UCls_b.um_a_21(var5));
                                text5 = "\\0>\\0";
                            }

                            um_a_59(buffer2.append(text5).toString(), 0, 88, 51 + 15 * var41 + 7 + 20 + 0, 3);
                        }
                    }

                    u_az_a_d[0] = false;
                }

                if (u_ai_g_d[0] == 2) {
                    u_az_a_d[0] = um_c_107(0);
                }

                label1197:
                if (um_a_41(0, u_ai_c_d.length, 3, 9, true)) {
                    if (u_ai_g_d[0] != 0 && u_ai_g_d[0] != 2) {
                        UCls_b.um_d_117();
                        UCls_b.um_b_88(4, 0);
                    }

                    byte var44;
                    switch (u_ai_g_d[0]) {
                        case 0:
                            var44 = 31;
                            break;
                        case 1:
                            var44 = 33;
                            break;
                        case 2:
                        default:
                            break label1197;
                        case 3:
                            var44 = 35;
                            break;
                        case 4:
                            var44 = 33;
                            break;
                        case 5:
                            var44 = 33;
                    }

                    um_a_23(var44);
                }

                if (u_ab_a_d[14] < 0) {
                    um_a_23(31);
                    return;
                }
                break;
            case 33:
                if (u_z_g_d) {
                    um_s_171();
                    um_o_163();
                    u_ai_g_d[1] = 0;
                    u_az_a_d[1] = true;
                    u_z_g_d = false;
                }

                if (u_az_a_d[1]) {
                    um_d_124(0, 0, 176, 208);
                    var2 = um_a_32(2, 8620939, 15, 17);
                    var2 += 9;
                    um_a_35(12, 0, 88, var2 + 1, 3);
                    var2 += 19;

                    for (int var45 = 0; var45 < 2; var45++) {
                        u_aoa_c[0].u_i_d = 0;
                        if (var45 == u_ai_g_d[1]) {
                            u_aoa_c[0].u_i_d = 1;
                            um_b_89(var2 - 9, var45, 10791332);
                        }

                        um_a_35(var45 == 0 ? 13 : 14, 0, 88, var2 + 19 * var45 - 2, 3);
                    }

                    u_az_a_d[1] = false;
                }

                if (u_ab_a_d[14] < 0) {
                    um_a_23(32);
                    return;
                }

                if (um_a_41(1, 2, 3, 9, true)) {
                    if (u_ai_g_d[1] == 0) {
                        um_a_23(32);
                        return;
                    }

                    u_z_j = false;
                    u_z_k = false;
                    if (u_ai_g_d[0] == 4) {
                        um_i_150(0);
                        um_a_23(30);
                        return;
                    }

                    if (u_ai_g_d[0] == 5) {
                        um_a_23(0);
                        return;
                    }

                    if (u_ai_g_d[0] == 1) {
                        um_t_173();
                        u_oc_a.u_b_b = 0;
                        um_a_23(50);
                        return;
                    }
                }
                break;
            case 34:
                if (u_z_g_d) {
                    UCls_b.um_g_144(0);
                    um_s_171();
                    um_o_163();
                    u_ai_g_d[1] = 1;
                    u_az_a_d[1] = true;
                    u_z_g_d = false;
                }

                if (u_az_a_d[1]) {
                    um_g_143();
                    um_d_124(0, 0, 176, 208);
                    var2 = um_a_32(2, 8620939, -1, 17);
                    var2 += 9;
                    um_a_35(32, 0, 88, var2, 3);
                    var2 += 19;

                    for (int var46 = 0; var46 < 2; var46++) {
                        if (var46 == u_ai_g_d[1]) {
                            um_b_89(var2 - 9, var46, 10791332);
                        }

                        um_a_35(var46 == 0 ? 13 : 14, 0, 88, var2 + 19 * var46, 3);
                    }

                    u_az_a_d[1] = false;
                }

                if (um_a_41(1, 2, 3, 9, true)) {
                    if (u_ai_g_d[1] == 0) {
                        um_a_23(30);
                        return;
                    }

                    um_t_173();
                    um_a_23(50);
                    return;
                }
                break;
            case 35:
                if (u_z_g_d) {
                    if (u_z_b_d) {
                        u_ai_g_d[1] = 0;
                    }

                    u_az_a_d[1] = true;
                    u_z_g_d = false;
                }

                if (u_az_a_d[1]) {
                    String text6 = u_ai_g_d[1] == 0 ? um_a_55(UCls_b.um_a_21(26), 0, 165) : "";
                    var1 = 1;

                    for (int i = 0; i < text6.length(); i++) {
                        if (text6.charAt(i) == '\n') {
                            var1++;
                        }
                    }

                    um_s_171();
                    u_z_g_d = true;
                    um_o_163();
                    u_z_g_d = false;
                    int var49 = 9;

                    for (int var50 = 0; var49 > 0; var50++) {
                        u_graphics_a.setColor(u_i_aj);
                        u_graphics_a.drawLine(2 + var50, 201 + var50, 2 + var50 + var49, 201 + var50);
                        var49 -= 2;
                    }

                    um_d_124(0, 0, 176, 208);
                    var2 = um_a_32(var1, 8620939, 15, -1) + 19 * var1 / 2;
                    um_b_95(text6, 0, 88, var2, 3);
                    u_az_a_d[1] = false;
                }

                if (u_ab_a_d[14] < 0) {
                    um_i_149();
                    return;
                }
                break;
            case 47:
                u_graphics_a.setClip(0, 20, 176, 160);
                if (u_z_p) {
                    if (u_ab_a_d[10] < 0) {
                        u_oc_a.u_i_x = u_i_aM + 1;
                        if (u_i_o_d == 0 || u_i_o_d == 1) {
                            u_i_aK = (byte)UCls_b.randomRange(0, 3);
                        }
                    }

                    if (u_ab_a_d[8] < 0) {
                        u_z_a_d = !u_z_a_d;
                    }
                }

                if (!u_z_k) {
                    u_z_k = u_oc_a.u_i_x > u_i_aM;
                    if (u_z_k) {
                        UCls_b.um_d_117();
                        UCls_b.um_b_88(5 + u_i_bv, 0);
                        u_i_q_d = 0;
                        u_j_i = um_a_16() - u_j_i;
                        UCls_b.um_a_52("/11");
                        um_a_46(6, true);
                        UCls_b.um_b_83();
                        if (u_i_o_d == 7) {
                            if (u_ai_S[u_i_bv] == 0) {
                                u_ai_S[u_i_bv] = u_ai_j_d[20] + u_i_aZ;
                            }

                            u_z_j = u_ai_j_d[20] + u_i_aZ <= u_ai_S[u_i_bv];
                            if (u_z_j) {
                                u_ai_S[u_i_bv] = Math.min(u_ai_j_d[20] + u_i_aZ, u_ai_S[u_i_bv]);
                            }
                        }
                    }
                }

                um_k_155();
                if (u_i_J_d > 0) {
                    u_i_J_d = u_i_J_d - (200 * u_i_j_d >> 12);
                    if (u_i_J_d < 0) {
                        u_i_J_d = 0;
                    }
                }

                um_h_147(u_i_j_d);
                if (u_z_q) {
                    um_u_175();
                }

                if (u_z_o) {
                    u_z_o = false;
                }

                um_s_171();
                if (u_i_T_d > 0) {
                    u_i_T_d = u_i_T_d - u_i_j_d;
                    if (u_i_T_d < 0) {
                        u_i_T_d = 0;
                    }

                    u_i_I_d = (var0 = u_ai_K[u_oc_a.u_i_f_c]) + (u_i_I_d - var0) * u_i_T_d / 6000;
                    u_i_H_d = (var0 = u_ai_L[u_oc_a.u_i_f_c]) + (u_i_H_d - var0) * u_i_T_d / 6000;
                    u_i_Y_d = (var0 = u_ai_M[u_oc_a.u_i_f_c]) + (u_i_Y_d - var0) * u_i_T_d / 6000;
                }

                if (u_z_k) {
                    if (!u_z_r && u_i_o_d != 2 && u_i_o_d != 1) {
                        u_ai_j_d[2] = u_i_aO + u_ai_j_d[2];
                    }

                    if (u_i_o_d == 0) {
                        u_z_j = u_i_aK <= 2;
                    } else if (u_i_o_d == 1) {
                        if (u_ai_R[u_i_bv] == 0) {
                            u_ai_R[u_i_bv] = u_ai_j_d[20];
                        }

                        u_z_j = u_ai_j_d[20] <= u_ai_R[u_i_bv];
                        if (u_z_j) {
                            u_ai_R[u_i_bv] = u_ai_j_d[20];
                        }
                    } else if (u_i_o_d == 2) {
                        u_z_j = u_i_bu / 3 >= u_ai_P[2];
                    } else if (u_i_o_d == 5) {
                        u_z_j = u_i_aK <= 1;
                    } else if (u_i_o_d == 6) {
                        u_z_j = u_oc_a.u_i_X >= u_ai_Q[u_i_bv];
                    } else if (u_i_o_d != 7 && u_i_o_d == 8) {
                        u_z_j = u_i_aK == 0 && u_ai_T[0] > u_ai_T[3];
                    }

                    u_z_r = true;
                    if (u_i_q_d == 0) {
                        if (u_i_o_d == 0 || u_i_o_d == 5 || u_i_o_d == 8) {
                            u_graphics_a.setColor(4544093);

                            for (byte var51 = 97; var51 < 111; var51 += 2) {
                                um_c_111(0, var51, 176, 1);
                            }

                            u_aoa_f[0].u_i_d = 1;
                            um_a_59(UCls_b.um_a_21(67 + u_i_aK), 0, 88, 102, 3);
                        } else if (u_i_o_d == 2) {
                            int var52 = !u_z_j ? 22 : (u_i_bu / 3 < u_ai_P[1] ? 20 : (u_i_bu / 3 < u_ai_P[0] ? 19 : 18));
                            um_a_59((u_z_j ? "\\1" : "\\0") + UCls_b.um_a_21(var52) + "\\0", 0, 88, 102, 3);
                        } else if (u_i_o_d == 6 || u_i_o_d == 7 || u_i_o_d == 1) {
                            um_a_59((u_z_j ? "\\1" : "\\0") + UCls_b.um_a_21(u_z_j ? 21 : 35) + "\\0", 0, 88, 102, 3);
                        }
                    } else if (u_i_q_d == 1 || u_i_q_d == 2 || u_i_q_d == 3 || u_i_q_d == 4) {
                        if (u_i_o_d != 0 && u_i_o_d != 5) {
                            if (u_i_o_d == 8) {
                                um_a_59((u_z_j ? "\\1" : "\\0") + UCls_b.um_a_21(u_z_j ? 21 : 22) + "\\0", 0, 88, 102, 3);
                            } else {
                                int var53;
                                int[] ints2;
                                int var55;
                                label1412: {
                                    boolean var56 = false;
                                    boolean var57 = false;
                                    var53 = 3 * u_aoa_b[6].um_e_129(0);
                                    boolean var58 = false;
                                    u_graphics_a.setColor(0);
                                    u_graphics_a.drawRect(9, 70, 157, var53 + 3);
                                    u_graphics_a.drawRect(10, 71, 156, var53 + 1);
                                    u_graphics_a.fillRect(11, 72, 155, (var53 / 3 >> 1) + 1);
                                    u_graphics_a.setColor(6293504);
                                    u_graphics_a.drawLine(11, 72 + (var53 / 3 >> 1) + 1, 165, 72 + (var53 / 3 >> 1) + 1);
                                    u_graphics_a.setColor(14155776);
                                    u_graphics_a.drawLine(11, 72 + (var53 / 3 >> 1) + 2, 165, 72 + (var53 / 3 >> 1) + 2);
                                    u_graphics_a.setColor(10489864);
                                    u_graphics_a.drawLine(11, 72 + (var53 / 3 >> 1) + 3, 165, 72 + (var53 / 3 >> 1) + 3);
                                    u_graphics_a.setColor(16711680);
                                    u_graphics_a.fillRect(11, 72 + (var53 / 3 >> 1) + 4, 155, 10);
                                    u_aoa_c[0].um_b_98(u_graphics_a, "\\0" + um_a_21(49), 88, 79, 17);
                                    u_graphics_a.setColor(9079434);
                                    u_graphics_a.fillRect(11, 72 + var53 / 3, 155, var53 / 3);
                                    u_aoa_b[6].um_b_96(u_graphics_a, u_i_bz, 16, 72 + var53 / 3, 0);
                                    um_a_40(u_ai_j_d[20] + u_i_aZ, 0, 123, 72 + var53 / 3 + 5, 20, true, 9079434);
                                    u_graphics_a.setColor(15790320);
                                    u_graphics_a.fillRect(11, 72 + var53 / 3 * 2, 155, var53 / 3);
                                    u_aoa_c[0].um_b_98(u_graphics_a, um_a_21(41), 14, 72 + var53 / 3 * 2 + 5, 20);
                                    if (u_i_o_d == 1) {
                                        if (u_ai_R[u_i_bv] == 0) {
                                            ints2 = u_ai_j_d;
                                            var55 = 20;
                                            break label1412;
                                        }

                                        ints2 = u_ai_R;
                                    } else {
                                        ints2 = u_ai_S;
                                    }

                                    var55 = u_i_bv;
                                }

                                um_a_40(ints2[var55], 0, 123, 72 + var53 / 3 * 2 + 10, 20, true, 15790320);
                            }
                        } else {
                            if (u_j_g == 0L) {
                                boolean var59 = false;
                                UCls_b.um_d_117();
                                UCls_b.um_h_147(0);
                                UCls_b.um_b_88(-1, 0);
                            }

                            boolean var60 = false;
                            boolean var61 = false;
                            int var62 = u_aoa_b[6].um_b_84(1);
                            int var63 = u_aoa_b[6].um_c_105(1) + 1;
                            int var64 = u_aoa_b[6].um_c_105(1) - 3 + 4 - 1;
                            int var65 = var63 - var64 >> 2;
                            u_graphics_a.setColor(0);
                            u_graphics_a.drawRect(20, 21, 135, var64 * 5 - 5 + 8);
                            u_graphics_a.drawRect(21, 22, 133, var64 * 5 - 6 + 8 - 1);
                            u_graphics_a.fillRect(22, 23, 133, (var64 >> 1) - 5 + 4);
                            u_graphics_a.setColor(6293504);
                            u_graphics_a.drawLine(22, 23 + (var64 >> 1) - 5 + 4, 154, 23 + (var64 >> 1) - 5 + 4);
                            u_graphics_a.setColor(14155776);
                            u_graphics_a.drawLine(22, 23 + (var64 >> 1) - 4 + 4, 154, 23 + (var64 >> 1) - 4 + 4);
                            u_graphics_a.setColor(10489864);
                            u_graphics_a.drawLine(22, 23 + (var64 >> 1) - 3 + 4, 154, 23 + (var64 >> 1) - 3 + 4);
                            u_graphics_a.setColor(16711680);
                            u_graphics_a.fillRect(22, 23 + (var64 >> 1) - 3 + 4, 133, (var64 >> 1) - 4 + 4);

                            for (int var66 = 0; var66 < 4; var66++) {
                                int[] ints3 = new int[]{2173458, 3754008, 5594180, 12375950};
                                u_graphics_a.setColor(ints3[var66 % 2 * 2 + 0]);
                                u_graphics_a.fillRect(22, 23 + var64 + var66 * var64 - 8 + 8, 10, var64 + 1);
                                u_graphics_a.setColor(ints3[var66 % 2 * 2 + 1]);
                                u_graphics_a.fillRect(32, 23 + var64 + var66 * var64 - 8 + 8, 123, var64 + 1);
                            }

                            u_aoa_c[0].u_i_d = 0;
                            u_aoa_c[0].um_b_98(u_graphics_a, um_a_21(49), 88, 28, 17);
                            long var68 = u_j_i;
                            var68 = u_j_i / 1000L;
                            u_ai_Z[u_i_aK] = (int)var68;
                            if (this.u_i_bn != u_ai_Z[u_i_aK]) {
                                this.u_i_bn = u_ai_Z[u_i_aK];
                                this.u_z_y = false;
                            }

                            if (!this.u_z_y) {
                                for (int var69 = 0; var69 < u_ai_Z.length; var69++) {
                                    int[] ints4;
                                    int var71;
                                    int var72;
                                    if (var69 == u_i_aK) {
                                        ints4 = u_ai_Z;
                                        var71 = u_i_aK;
                                        var72 = (int)var68;
                                    } else {
                                        int var73;
                                        if (var69 < u_i_aK) {
                                            if (var69 == 0) {
                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[u_i_aK] - 5;
                                                var73 = u_ai_Z[u_i_aK] - 1;
                                            } else if (var69 == 1) {
                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[0] + 1;
                                                var73 = u_ai_Z[u_i_aK] - 1;
                                            } else if (var69 == 2) {
                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[1] + 1;
                                                var73 = u_ai_Z[u_i_aK] - 1;
                                            } else {
                                                if (var69 != 3) {
                                                    continue;
                                                }

                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[2] + 1;
                                                var73 = u_ai_Z[u_i_aK] - 1;
                                            }
                                        } else {
                                            int[] ints5;
                                            byte var75;
                                            if (var69 == 1) {
                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[0] + 1;
                                                ints5 = u_ai_Z;
                                                var75 = 0;
                                            } else if (var69 == 2) {
                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[1] + 1;
                                                ints5 = u_ai_Z;
                                                var75 = 1;
                                            } else {
                                                if (var69 != 3) {
                                                    continue;
                                                }

                                                ints4 = u_ai_Z;
                                                var71 = var69;
                                                var72 = u_ai_Z[2] + 1;
                                                ints5 = u_ai_Z;
                                                var75 = 2;
                                            }

                                            var73 = ints5[var75] + 5;
                                        }

                                        var72 = UCls_b.randomRange(var72, var73);
                                    }

                                    ints4[var71] = var72;
                                }

                                for (int var76 = 0; var76 < u_ai_Z.length && u_ai_Y[var76] == 0; var76++) {
                                    u_ai_Y[var76] = UCls_b.randomRange(10, 99);
                                }

                                this.u_z_y = true;
                            }

                            for (int var77 = 0; var77 < 4; var77++) {
                                int var78 = u_ai_Y[var77];
                                int var79 = u_aoa_b[6].um_d_118(0);
                                int var80 = u_aoa_b[6].um_e_129(0);
                                u_graphics_a.setClip(32, 23 + var64 + var77 * var64 - 8 + 8 + var65, var62, var64 - 1);
                                UCls_a var81;
                                Graphics g;
                                int var83;
                                if ((4 != u_i_q_d || u_ai_U[var77] != u_i_bz) && (4 == u_i_q_d || var77 != u_i_aK)) {
                                    u_aoa_c[0].u_i_d = 0;
                                    int var84 = var77 - (var77 > u_i_aK ? 1 : 0);
                                    int var85 = 0;
                                    var85 = 4 == u_i_q_d ? u_ai_U[var77] : u_ai_X[var84] - 0;
                                    var81 = u_aoa_b[6];
                                    g = u_graphics_a;
                                    var83 = var85;
                                } else {
                                    u_aoa_c[0].u_i_d = 1;
                                    var81 = u_aoa_b[6];
                                    g = u_graphics_a;
                                    var83 = u_i_bz;
                                }

                                var81.um_b_96(g, var83, 32 - (var79 - var62) / 2, 23 + var64 + var77 * var64 - 8 + 8 - (var80 - (var64 - 1)) / 2, 0);
                                u_graphics_a.setClip(0, 0, 176, 208);
                                u_aoa_c[0].um_b_98(u_graphics_a, "" + (var77 + 1), 25, 23 + var64 + var77 * var64 + 5 - 8 + 8, 20);
                                u_aoa_c[0].u_i_d = 1;
                                StringBuffer buffer3;
                                int var87;
                                if (u_i_q_d == 1) {
                                    if (var77 == u_i_aK) {
                                        var81 = u_aoa_c[0];
                                        g = u_graphics_a;
                                        buffer3 = new StringBuffer()
                                            .append("")
                                            .append(var68 / 60L)
                                            .append(":")
                                            .append(var68 % 60L / 10L)
                                            .append(var68 % 60L % 10L)
                                            .append(".");
                                        var87 = var78;
                                    } else {
                                        int var88 = u_ai_Z[var77];
                                        var81 = u_aoa_c[0];
                                        g = u_graphics_a;
                                        buffer3 = new StringBuffer()
                                            .append("")
                                            .append(var88 / 60)
                                            .append(":")
                                            .append(var88 % 60 / 10)
                                            .append(var88 % 60 % 10)
                                            .append(".");
                                        var87 = var78;
                                    }
                                } else if (u_i_q_d == 2) {
                                    var81 = u_aoa_c[0];
                                    g = u_graphics_a;
                                    buffer3 = new StringBuffer().append(var77 == u_i_aK ? "\\1" : "\\0");
                                    var87 = 4 - var77;
                                } else {
                                    int[] ints6;
                                    int var90;
                                    if (u_i_q_d == 3) {
                                        int var91 = var77 == u_i_aK ? u_i_bz : u_ai_X[var77 > u_i_aK ? var77 - 1 : var77] - 0;
                                        var81 = u_aoa_c[0];
                                        g = u_graphics_a;
                                        buffer3 = new StringBuffer().append(var77 == u_i_aK ? "\\1" : "\\0");
                                        ints6 = u_ai_T;
                                        var90 = var91;
                                    } else {
                                        if (u_i_q_d != 4) {
                                            continue;
                                        }

                                        var81 = u_aoa_c[0];
                                        g = u_graphics_a;
                                        buffer3 = new StringBuffer().append(u_ai_U[var77] == u_i_bz ? "\\1" : "\\0");
                                        ints6 = u_ai_T;
                                        var90 = u_ai_U[var77];
                                    }

                                    var87 = ints6[var90];
                                }

                                var81.um_b_98(g, buffer3.append(var87).toString(), 72, 23 + var64 + var77 * var64 + 5 - 8 + 8 + var65, 20);
                            }
                        }
                    }

                    if ((u_j_c & 511L) <= 255L && (u_i_q_d > 0 || u_oc_a.u_i_g_c == 0)) {
                        u_aoa_f[0].u_i_d = 1;
                        um_a_35(45, 0, 88, 178, 33);
                    }

                    if (u_ab_a_d[6] < 0 || u_ab_a_d[6] < 0) {
                        if (u_i_q_d != 0 || u_i_o_d != 0 && u_i_o_d != 5 && u_i_o_d != 8 && u_i_o_d != 7 && u_i_o_d != 1) {
                            if ((u_i_q_d == 1 || u_i_q_d == 2 || u_i_q_d == 3 && u_i_bv != u_aai_g[u_i_aR][0]) && u_i_o_d == 5) {
                                u_i_q_d++;
                                if (3 == u_i_q_d) {
                                    for (int var92 = 0; var92 < 4; var92++) {
                                        int var93 = var92 == u_i_aK ? u_i_bz : u_ai_X[var92 > u_i_aK ? var92 - 1 : var92] - 0;
                                        u_ai_T[var93] = u_ai_T[var93] + (4 - var92);
                                    }
                                } else if (4 == u_i_q_d) {
                                    var0 = 0;

                                    while (var0 < 4) {
                                        u_ai_U[var0] = var0++;
                                    }

                                    for (int var94 = 3; var94 > 0; var94--) {
                                        for (int var95 = 0; var95 < var94; var95++) {
                                            if (u_ai_T[u_ai_U[var95]] < u_ai_T[u_ai_U[var95 + 1]]) {
                                                int var96 = u_ai_U[var95];
                                                u_ai_U[var95] = u_ai_U[var95 + 1];
                                                u_ai_U[var95 + 1] = var96;
                                            }
                                        }
                                    }
                                }

                                if (u_i_q_d != 3) {
                                    break;
                                }

                                if (u_i_bv != u_aai_g[u_i_aR][0]) {
                                    return;
                                }
                            }

                            if (5 != u_i_o_d) {
                                um_a_23(34);
                                return;
                            }

                            int var97 = u_aai_g[u_i_aR].length;
                            int var98 = 0;

                            while (var98 < var97 && u_aai_g[u_i_aR][var98] != u_i_bv) {
                                var98++;
                            }

                            if (var98 < var97 - 1) {
                                um_n_161();
                                u_i_bv = u_aai_g[u_i_aR][var98 + 1];
                                u_z_l = true;
                                u_z_s = true;
                                um_a_23(28);
                                return;
                            }

                            um_a_23(30);
                            u_z_j = u_i_q_d == 3 && u_i_aK < 2 || u_i_q_d == 4 && (u_ai_U[0] == u_i_bz || u_ai_U[1] == u_i_bz);
                            if (u_z_j) {
                                um_a_31(u_i_aQ, u_i_aR + 1, u_i_aR);
                                label1275:
                                if (u_i_aQ < 2 && u_i_aR < u_aai_g.length - 1) {
                                    byte var99;
                                    if (u_i_aR == 0) {
                                        var99 = 1;
                                    } else {
                                        if (u_i_aR != 1) {
                                            break label1275;
                                        }

                                        var99 = 2;
                                    }

                                    um_o_164(var99);
                                }

                                boolean var100 = true;
                                int var101 = 0;

                                while (var101 < u_aab_b_d[u_i_aQ].length && (var100 = u_aab_b_d[u_i_aQ][var101] == 2)) {
                                    var101++;
                                }

                                if (var100) {
                                    if (!um_e_131(u_i_aQ + 1)) {
                                        u_i_aS = u_i_aS | u_i_aQ + 1 << 8;
                                        um_n_162(u_i_aQ + 1);
                                    }

                                    if (u_i_aQ == 1) {
                                        um_a_31(u_i_aQ + 1, u_i_aR + 1, -1);
                                        return;
                                    }
                                }
                            }
                            break;
                        }

                        if (u_oc_a.u_i_g_c == 0) {
                            if (u_i_o_d == 7 || u_i_o_d == 1) {
                                um_I_9();
                            }

                            u_i_q_d = 1;
                            return;
                        }
                        break;
                    }

                    u_j_g = u_j_g + u_i_j_d;
                }

                if ((u_i_o_d == 1 || u_i_o_d == 7) && !u_z_k) {
                    u_ai_j_d[20] = um_a_16();
                }

                um_e_132(0, 0);
                um_o_163();
                u_z_g_d = false;
                if (u_z_p && u_z_a_d) {
                    um_d_124(0, 0, 176, 208);
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 0, 176, 12);
                    u_graphics_a.setColor(16711680);
                    u_graphics_a.drawString("seg: " + u_oc_a.u_i_p + " x,y: " + u_oc_a.u_i_r + "," + u_oc_a.u_i_t, 0, 0, 0);
                }

                if ((u_i_d_d & 7) == 0) {
                    return;
                }
                break;
            case 50:
                u_graphics_a.setClip(0, 20, 176, 160);
                u_i_aL = u_i_aL + u_i_j_d;
                UCls_c.um_b_85(u_i_j_d);
                var0 = (byte)-1;
                switch (u_b_a_d) {
                    case 0:
                        UCls_b.um_d_117();
                        UCls_b.um_b_88(8, 0);
                    case 1:
                        u_i_I_d = 280;
                        u_b_a_d = 2;
                        break;
                    case 2:
                        u_i_I_d = 280;
                        u_i_aL = 8000;
                        u_b_a_d++;
                        break;
                    case 3:
                        u_i_I_d = 280;
                        var0 = (byte)0;
                        if (u_i_aL > 16000) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(8, 0);
                            u_b_a_d++;
                        }
                        break;
                    case 4:
                        u_i_I_d = 280;
                        var0 = (byte)1;
                        if (u_i_aL > 24000) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(8, 0);
                            u_b_a_d++;
                        }
                        break;
                    case 5:
                        u_oc_a.u_i_f_c = 1;
                        var0 = (byte)2;
                        if (u_i_aL > 32000) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(9, 0);
                            u_b_a_d++;
                        }
                        break;
                    case 6:
                        u_oc_a.u_i_f_c = 1;
                        var0 = (byte)3;
                        if (u_i_aL > 40000) {
                            u_b_a_d++;
                        }
                        break;
                    case 7:
                        UCls_b.um_d_117();
                        var0 = (byte)-1;
                        u_oc_a.u_i_g_c = 0;
                        int var102;
                        if ((var102 = (u_i_D_d - 1024 << 12) / 512) >= 2048 && var102 <= 4096) {
                            u_i_z_d = u_i_A_d / 4;
                            u_i_B_d |= 524288;
                        }

                        if (u_i_o_d == 1 || u_i_o_d == 5 || u_i_o_d == 0) {
                            um_c_104();
                            if (u_i_aZ != 0) {
                                u_i_aZ = 0;
                            }
                        }

                        if (u_i_o_d == 7) {
                            um_c_104();
                            u_j_h = 0L;
                            u_i_aZ = 0;
                        }

                        um_a_23(47);
                        UCls_b.um_b_88(5 + u_i_bv, 0);
                        u_i_B_d |= 262144;
                        u_oc_a.u_i_X = 0;
                }

                um_s_171();
                u_oc_a.u_i_g_c = 0;
                um_o_163();
                u_graphics_a.setClip(0, 0, 176, 208);
                if (var0 != -1) {
                    u_aoa_a[13].um_b_96(u_graphics_a, var0, 78, 89, 0);
                }

                var0 = u_oc_a.u_i_g_c;
                var1 = u_oc_a.u_ai_b_c[1];
                UCls_c var103;
                int var104;
                int var105;
                int var106;
                if (u_ab_a_d[6] <= 0 && u_ab_a_d[3] <= 0) {
                    var103 = u_oc_a;
                    var104 = u_oc_a.u_i_g_c;
                    var105 = Math.min(Math.max(u_i_j_d * 3, 0), 4096);
                    var106 = 0;
                } else {
                    u_oc_a.um_e_130(u_i_j_d);
                    var103 = u_oc_a;
                    var104 = u_oc_a.u_i_g_c;
                    var105 = Math.min(Math.max(u_i_j_d * 3, 0), 4096);
                    var106 = var1 * 150 / 100;
                }

                label1736: {
                    var103.u_i_g_c = var104 + (var105 * (var106 - u_oc_a.u_i_g_c) >> 12);
                    int var107;
                    if (var0 < var1 && u_oc_a.u_i_g_c >= var1) {
                        var107 = u_i_B_d;
                        var104 = 131072;
                    } else {
                        if (var0 < var1 || u_oc_a.u_i_g_c >= var1) {
                            break label1736;
                        }

                        var107 = u_i_B_d;
                        var104 = 262144;
                    }

                    u_i_B_d = var107 | var104;
                }

                u_j_i = um_a_16();
                return;
            case 51:
                u_graphics_a.setColor(0);
                u_graphics_a.setClip(0, 0, 176, 208);
                u_graphics_a.fillRect(0, 0, 176, 208);
                u_i_G_d = u_i_G_d - u_i_j_d;
                if (u_i_G_d < 0) {
                    u_oc_a.um_a_33(u_oc_a.u_i_x, u_oc_a.u_i_p, u_oc_a.u_i_t, 0);
                    u_i_O_d = u_oc_a.u_i_r;
                    u_oc_a.u_z_g = false;
                    u_oc_a.u_i_G = 0;
                    UCls_c.u_i_W = 0;
                    UCls_c.u_i_T = -1;
                    UCls_c.um_d_117();
                    um_h_146();
                    return;
                }
        }
    }

    static void um_c_104() {
        u_j_k = 0L;
        u_j_j = System.currentTimeMillis();
    }

    static int um_a_16() {
        return u_j_k != 0L ? (int)(u_j_k - u_j_j) : (int)(System.currentTimeMillis() - u_j_j);
    }

    private static void um_D_4() {
        if (u_j_k == 0L) {
            u_j_k = System.currentTimeMillis();
        }
    }

    private static void um_E_5() {
        u_j_j = u_j_j + (System.currentTimeMillis() - u_j_k);
        u_j_k = 0L;
    }

    private static int um_b_84(int var0) {
        return var0 / 60000;
    }

    private static int um_c_105(int var0) {
        return var0 % 60000 / 1000;
    }

    private static int um_d_118(int var0) {
        return var0 % 1000;
    }

    static int um_a_20(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_at; var2++) {
            if (u_ai_u[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    private static void um_e_134(int var0, int var1, int var2, int var3) {
        if (u_aoa_d[3] != null) {
            u_aoa_d[3].um_b_96(u_graphics_a, 0, 88, 104, 0);
        } else {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 176, 208);
        }

        u_aoa_c[0].u_i_d = 0;
        um_a_59(u_str_a_d, 0, var0 + 25, var1 - 1 - 2, 33);
        u_graphics_a.setColor(4737096);
        um_c_111(var0, var1, 50, 2);
        u_graphics_a.setColor(16711680);
        um_c_111(var0, var1, var2 * 50 / var3, 2);
    }

    private static void um_F_6() {
        u_i_bp = -1;
        u_z_z = false;
        u_z_A = true;
        u_i_bq = 0;
        u_i_br = 0;
    }

    private static void um_k_156(int var0) {
        u_i_bp = var0;
        u_z_z = true;
    }

    private void um_l_158(int var0) throws Exception {
        switch (u_i_f_d) {
            case 39:
                um_q_168(var0);
                return;
            case 40:
                um_r_170(var0);
                return;
            case 41:
                um_s_172(var0);
                return;
            case 42:
                um_t_174(var0);
            default:
                return;
            case 43:
                um_p_166(var0);
                return;
            case 44:
                um_u_176(var0);
        }
    }

    private void um_G_7() throws Exception {
        if (u_z_A) {
            u_z_A = false;
            u_i_bq = 0;
            u_i_br = 0;
            this.um_l_158(0);
        }

        this.um_l_158(1);
        this.um_l_158(2);
        if (u_z_z) {
            this.um_l_158(3);
            u_z_z = false;
            u_z_A = true;
            u_i_f_d = u_i_bp;
            u_i_bp = -1;
            um_a_23(u_i_f_d);
        }

        if (u_i_bx == 10 && u_i_bw != 10) {
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 197, 176, 11);
        }

        um_d_125(u_i_bx, true);
        um_d_125(u_i_bw, false);
        u_i_bq++;
        u_i_br = u_i_br + u_i_e_d;
    }

    private static int um_b_82() {
        return u_graphics_b.getClipX();
    }

    private static int um_c_103() {
        return u_graphics_b.getClipY();
    }

    private static int um_d_116() {
        return u_graphics_b.getClipWidth();
    }

    private static int um_e_127() {
        return u_graphics_b.getClipHeight();
    }

    private static void um_f_142(int var0, int var1, int var2, int var3) {
        u_graphics_b.fillRect(var0, var1, var2, var3);
    }

    private static void um_m_160(int var0) {
        u_graphics_b.setColor(var0);
    }

    private static int um_f_136() {
        for (int var0 = 0; var0 < 15; var0++) {
            if (u_ab_a_d[var0] < 0) {
                return var0;
            }
        }

        return 0;
    }

    private static String um_a_21(int var0) {
        return UCls_b.um_a_21(var0);
    }

    private static int um_a_73(byte[] bytes, int var1, int var2) {
        bytes[var1++] = (byte)(var2 & 0xFF);
        bytes[var1++] = (byte)(var2 >>> 8 & 0xFF);
        bytes[var1++] = (byte)(var2 >>> 16 & 0xFF);
        bytes[var1++] = (byte)(var2 >>> 24 & 0xFF);
        return var1;
    }

    private static int um_a_71(byte[] bytes, int var1) {
        return bytes[var1++] & 0xFF | (bytes[var1++] & 0xFF) << 8 | (bytes[var1++] & 0xFF) << 16 | (bytes[var1] & 0xFF) << 24;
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

    private static void um_a_51(String text) throws RecordStoreException {
        u_recordStore_a = RecordStore.openRecordStore(text, true);
    }

    private static byte[] um_a_53(String text) {
        byte[] bytes = null;

        try {
            um_a_51(text);
            if (u_recordStore_a.getNumRecords() > 0) {
                bytes = u_recordStore_a.getRecord(1);
            }
        } catch (RecordStoreException var2) {
            bytes = null;
        }

        closeRecordStore();
        return bytes;
    }

    private static void um_a_61(String text, byte[] bytes) {
        try {
            try {
                um_a_51(text);
            } catch (Exception e) {
                u_recordStore_a = null;
                return;
            }

            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, bytes, 0, bytes.length);
            } else {
                u_recordStore_a.addRecord(bytes, 0, bytes.length);
            }
        } catch (RecordStoreException var3) {
        }

        closeRecordStore();
    }

    private static void um_b_99(boolean var0) {
        um_e_135(var0);
    }

    private static void um_i_151(int var0, int var1) {
        u_i_bw = var0;
        u_i_bx = var1;
    }

    private static void um_I_9() {
        byte[] bytes;
        (bytes = new byte[47])[0] = (byte)u_i_y_d;
        um_a_73(bytes, 3, u_i_bD);
        um_a_73(bytes, 7, u_i_bE);
        um_a_73(bytes, 11, u_ai_R[0]);
        um_a_73(bytes, 15, u_ai_R[1]);
        um_a_73(bytes, 19, u_ai_R[2]);
        um_a_73(bytes, 23, u_ai_S[0]);
        um_a_73(bytes, 27, u_ai_S[1]);
        um_a_73(bytes, 31, u_ai_S[2]);
        bytes[35] = (byte)(u_az_b[0] ? 1 : 0);
        bytes[36] = (byte)(u_az_b[1] ? 1 : 0);
        bytes[37] = (byte)(u_az_b[2] ? 1 : 0);
        int var1 = 0;

        for (int var2 = 0; var2 < u_aab_b_d.length; var2++) {
            for (int var3 = 0; var3 < u_aab_b_d[var2].length; var3++) {
                bytes[38 + var1] = u_aab_b_d[var2][var3];
                var1++;
            }
        }

        um_a_61("FerrariGT", bytes);
    }

    private static void um_J_10() throws Exception {
        byte[] bytes;
        if ((bytes = um_a_53("FerrariGT")) == null) {
            um_I_9();
        } else {
            u_i_y_d = bytes[0];
            u_i_bD = um_a_71(bytes, 3);
            u_i_bE = um_a_71(bytes, 7);
            u_ai_R[0] = um_a_71(bytes, 11);
            u_ai_R[1] = um_a_71(bytes, 15);
            u_ai_R[2] = um_a_71(bytes, 19);
            u_ai_S[0] = um_a_71(bytes, 23);
            u_ai_S[1] = um_a_71(bytes, 27);
            u_ai_S[2] = um_a_71(bytes, 31);
            u_az_b[0] = bytes[35] == 1;
            u_az_b[1] = bytes[36] == 1;
            u_az_b[2] = bytes[37] == 1;
            int var1 = 0;

            for (int var2 = 0; var2 < u_aab_b_d.length; var2++) {
                for (int var3 = 0; var3 < u_aab_b_d[var2].length; var3++) {
                    u_aab_b_d[var2][var3] = bytes[38 + var1];
                    var1++;
                }
            }
        }
    }

    private static void um_K_11() {
        u_i_bD = 0;
        u_i_bE = 0;
        u_az_b[2] = false;
        u_aab_b_d[0][0] = 1;
        u_aab_b_d[0][1] = 0;
        u_aab_b_d[0][2] = 0;
        u_aab_b_d[1][0] = 0;
        u_aab_b_d[1][1] = 0;
        u_aab_b_d[1][2] = 0;
        u_aab_b_d[2][0] = 0;
        u_aab_b_d[2][1] = 0;
        u_aab_b_d[2][2] = 0;
        u_ai_R[0] = 0;
        u_ai_R[1] = 0;
        u_ai_R[2] = 0;
        u_ai_S[0] = 0;
        u_ai_S[1] = 0;
        u_ai_S[2] = 0;
        um_I_9();
    }

    private static void um_L_12() {
        um_c_115(true);
    }

    private static void um_c_115(boolean var0) {
        u_i_bD = 0;
        u_i_bE = 0;

        try {
            if (var0) {
                um_J_10();
            }
        } catch (Exception e) {
        }

        um_n_162(0);
        um_o_164(0);
        u_az_b[0] = true;
        u_az_b[1] = true;
        if (u_aab_b_d[0][0] == 0) {
            u_aab_b_d[0][0] = 1;
        }

        if (u_aab_b_d[1][0] == 0) {
            u_aab_b_d[1][0] = 1;
        }
    }

    private static void um_M_13() {
        u_i_bD = 16777215;
        u_i_bE = 16777215;
    }

    private static void um_n_162(int var0) {
        u_i_bD |= 1 << var0;
        um_I_9();
    }

    private static boolean um_e_131(int var0) {
        return (u_i_bD & 1 << var0) != 0;
    }

    private static void um_o_164(int var0) {
        u_i_bE |= 1 << var0;
        um_I_9();
    }

    private static boolean um_f_139(int var0) {
        return (u_i_bE & 1 << var0) != 0;
    }

    private static void um_a_60(String text, boolean var1, int var2, int var3, int var4) {
        label31: {
            u_aoa_e[8].um_a_63(u_graphics_b, 0, var1 ? 7 : 0, var3 - 1, 0);
            u_aoa_f[0].u_i_d = var4;
            u_graphics_a.setClip(16, 0, 48, 208);
            u_aoa_f[0].um_a_56(text, -1, -1);
            if (45 < UCls_a.u_i_g && var1) {
                var2 += u_i_by;
                u_i_by--;
                if (u_i_by >= -60) {
                    break label31;
                }
            } else {
                if (45 >= UCls_a.u_i_g) {
                    break label31;
                }

                text = text.substring(0, 4) + "...";
            }

            u_i_by = 20;
        }

        u_aoa_f[0].um_b_98(u_graphics_a, text, var2 + 10 - 10, var3 + 1, 20);
        u_graphics_a.setClip(0, 0, 176, 208);
    }

    private static void um_d_126(boolean var0) {
        int var1 = u_i_bz * 5;
        int var2 = u_ai_ac[var1 + 1];
        int var3 = u_aoa_e[6].um_d_118(0);
        int var4 = u_aoa_e[6].um_e_129(0);
        int var5 = 176 - 4 * (var3 + 3) - 3 >> 1;
        boolean var6 = false;

        for (int var7 = 0; var7 < 4; var7++) {
            if (var7 != u_i_bz) {
                u_aoa_e[6].um_a_63(u_graphics_b, var7, var5 + var7 * (var3 + 3), 22, 0);
                int var8;
                if (!um_e_131(var8 = u_ai_ac[var7 * 5 + 1])) {
                    u_aoa_e[7].um_a_63(u_graphics_b, 0, var5 + var7 * (var3 + 3) + 10, 35, 0);
                }
            }
        }

        u_graphics_b.setColor(16711680);
        u_graphics_b.fillRect(var5 + u_i_bz * (var3 + 3) - 1, 21, var3 + 2, var4 + 2);
        u_aoa_e[6].um_a_63(u_graphics_b, u_i_bz, var5 + u_i_bz * (var3 + 3), 22, 0);
        int var9 = u_ai_ac[var1 + 2];
        UCls_a var10;
        (var10 = u_aoa_e[var9]).um_a_63(u_graphics_b, 0, 0, 104, 0);
        if (!um_e_131(var2)) {
            u_aoa_e[7].um_a_63(u_graphics_b, 0, 20, 119, 0);
            u_aoa_e[7].um_a_63(u_graphics_b, 0, var5 + u_i_bz * (var3 + 3) + 10, 33, 0);
        }

        int var11 = u_i_bz * 6;
        if (var0) {
            um_j_154(var11, 88);
        }
    }

    private static void um_j_154(int var0, int var1) {
        um_e_133(var0, 3, var1 + 0);
    }

    private static void um_e_133(int var0, int var1, int var2) {
        int[] ints = new int[]{144, 145, 146};
        int[] ints2 = new int[]{2, 4, 1};
        int[] ints3 = new int[]{15, 10, 48};
        u_aoa_f[0].u_i_d = 1;

        for (int var6 = 0; var6 < ints.length; var6++) {
            u_aoa_f[0].um_a_66(u_graphics_b, um_a_21(ints[var6]), 92, 88 + var6 * 20, 20);
            Graphics g;
            int var8;
            if (u_ai_ad[var0 + ints2[var6]] > 300) {
                g = u_graphics_b;
                var8 = 65280;
            } else {
                g = u_graphics_b;
                var8 = 10506797;
            }

            g.setColor(var8);
            u_graphics_b.fillRect(94, 88 + var6 * 20 + 10, u_ai_ad[var0 + ints2[var6]] / ints3[var6], 5);
        }
    }

    private static void um_f_141(int var0, int var1, int var2) {
        int[] ints;
        (ints = new int[1])[0] = var2;
        um_a_43(var0, var1, ints);
    }

    private static void um_a_43(int var0, int var1, int[] ints) {
        u_str_f = um_a_21(var1);
        u_aoa_f[0].um_a_51(u_str_f);
        u_astr_a_d = new String[ints.length];

        for (int var3 = 0; var3 < u_astr_a_d.length; var3++) {
            u_astr_a_d[var3] = um_a_21(ints[var3]);
        }

        u_i_bF = 0;
    }

    private static void um_b_94(String text) {
        u_astr_a_d[0] = text;
    }

    private static void um_N_14() {
        um_e_135(true);
    }

    private static void um_e_135(boolean var0) {
        if (u_aoa_d[3] != null) {
            um_f_142(0, 0, 176, 208);
            u_graphics_b.setClip(0, 20, 176, 188);
            u_aoa_d[3].um_b_96(u_graphics_a, 0, 88, 104, 0);
            u_graphics_b.setClip(0, 0, 176, 208);
        }

        u_graphics_b.setColor(0);
        u_graphics_b.fillRect(0, 0, 176, 13);
        u_graphics_b.setColor(6293504);
        u_graphics_b.drawLine(0, 13, 176, 13);
        u_graphics_b.setColor(10489864);
        u_graphics_b.drawLine(0, 14, 176, 14);
        u_graphics_b.setColor(14155776);
        u_graphics_b.drawLine(0, 15, 176, 15);
        u_graphics_b.setColor(16711680);
        u_graphics_b.fillRect(0, 16, 176, 4);
        u_aoa_f[0].u_i_d = 0;
        u_aoa_f[0].um_a_66(u_graphics_b, u_str_f, 88, 12, 3);
        if (var0) {
            u_aoa_e[8].um_a_63(u_graphics_b, 0, 0, 64, 0);
            u_aoa_f[0].u_i_d = 1;
            u_aoa_f[0].um_a_66(u_graphics_b, u_astr_a_d[u_i_bF], 8, 65, 20);
        }
    }

    private static void um_O_15() {
        try {
            if (!UCls_b.um_a_28(0, 0) && !UCls_b.um_a_28(4, 0)) {
                UCls_b.um_d_117();
                UCls_b.um_b_88(4, 0);
            }
        } catch (Exception e) {
        }
    }

    private static void um_p_166(int var0) throws Exception {
        int var1 = u_i_bz * 5;
        int var2;
        boolean var3 = um_e_131(var2 = u_ai_ac[var1 + 1]);
        if (var0 == 0) {
            um_f_141(0, 18, -1);
            u_i_bz = 0;
            u_z_B = true;
        }

        if (var0 == 1) {
            int var4 = um_f_136();
            boolean var5 = false;
            if (var4 == 5 || var4 == 5) {
                u_i_bz = (u_i_bz - 1 + 4) % 4;
                var5 = true;
                u_z_B = true;
            } else if (var4 == 7 || var4 == 7) {
                u_i_bz = (u_i_bz + 1) % 4;
                var5 = true;
                u_z_B = true;
            } else if (var4 == 14) {
                um_w_178();
            } else if ((var4 == 13 || var4 == 6 || var4 == 6) && var3) {
                u_ab_c_d[0] = (byte)u_i_bz;
                um_k_156(u_i_o_d == 5 ? 42 : 44);
                um_O_15();
                u_ai_g_d[0] = 0;
            }

            if (var5) {
                u_aoa_c[0].um_a_56(um_a_21(u_i_bz + 206 - 1), 0, -1);
                u_i_t_d = UCls_a.u_i_g << 16;
            }
        }

        if (var0 == 2) {
            if (u_z_B | u_z_h_d) {
                um_b_94(um_a_21(u_ai_ac[u_i_bz * 5 + 0]));
                um_i_151(35, var3 ? 33 : 10);
                um_N_14();
                um_d_126(true);
                u_z_B = false;
            }

            if (!um_e_131(var2)) {
                u_graphics_b.setClip(0, 182, 176, 26);
                u_graphics_b.setColor(0);
                u_graphics_b.fillRect(0, 184, 176, 13);
                u_aoa_c[0].um_a_56("\\0" + um_a_21(u_i_bz + 206 - 1), 0, -1);
                u_aoa_c[0].um_b_98(u_graphics_b, "\\0" + um_a_21(u_i_bz + 206 - 1), 176 - u_i_t_d, 188, 0);
                u_i_t_d += 2;
                if (u_i_t_d >= UCls_a.u_i_g * 3 / 2) {
                    u_i_t_d = 0;
                }

                u_graphics_b.setClip(0, 0, 176, 208);
            }
        }
    }

    private static void um_q_168(int var0) throws Exception {
        if (var0 == 0) {
            um_f_141(-1, 2, -1);
            u_z_B = true;
        }

        if (var0 == 1) {
            int var1 = um_f_136();
            if (um_a_41(0, u_ai_N.length, 3, 9, true)) {
                um_j_153(u_ai_g_d[0]);
                switch (u_ai_g_d[0]) {
                    case 0:
                        u_i_o_d = 5;
                        break;
                    case 1:
                        u_ai_g_d[0] = 0;
                        u_i_o_d = 0;
                        break;
                    case 2:
                        u_i_o_d = 1;
                        break;
                    case 3:
                        u_ai_g_d[0] = 0;
                }
            }

            if (var1 == 14) {
                u_ai_g_d[0] = 0;
                um_w_178();
            }
        }

        if (var0 == 2) {
            if (u_az_a_d[0] || u_z_B | u_z_h_d) {
                um_e_135(false);
                u_i_bB = u_ai_g_d[0];

                for (int var2 = 0; var2 < u_ai_N.length; var2++) {
                    byte var3 = 0;
                    if (var2 == u_ai_g_d[0]) {
                        var3 = 1;
                    }

                    um_a_60(UCls_b.um_a_21(u_ai_N[var2]), var2 == u_ai_g_d[0], 15, 35 + var2 * 18, var3);
                }

                u_aoa_e[1].um_a_63(u_graphics_b, 0, 176 - u_aoa_e[1].um_d_118(0) - 5, 208 - u_aoa_e[1].um_e_129(0) - 10, 0);
                um_i_151(35, 33);
                u_z_B = false;
                u_az_a_d[0] = false;
            }

            um_a_60(UCls_b.um_a_21(u_ai_N[u_ai_g_d[0]]), true, 15, 35 + u_ai_g_d[0] * 18, 1);
        }
    }

    private static void um_r_170(int var0) throws Exception {
        if (var0 == 0) {
            um_f_141(-1, 31, -1);
            u_i_t_d = 0;
            u_z_B = true;
        }

        if (var0 == 1) {
            int var1 = um_f_136();
            if (um_a_41(0, 3, 5, 7, true) && u_az_b[u_ai_g_d[0]]) {
                u_i_aQ = u_ai_g_d[0];
                u_i_bz = 0;
                um_j_153(0);
            }

            if (var1 == 14) {
                u_ai_g_d[0] = u_i_bB;
                um_w_178();
            }

            if (u_i_l_d != 0) {
                u_aoa_c[0].um_a_56(um_a_21(u_ai_g_d[0] + 176), 0, -1);
                u_i_t_d = UCls_a.u_i_g << 16;
            }
        }

        if (var0 == 2) {
            boolean[] flags = u_az_b;
            if (u_az_a_d[0] || u_z_B | u_z_h_d) {
                um_e_135(false);
                int[] ints = new int[]{3684408, 16316664, 15779912, 16310360, 11184810, 12237498};
                int[] ints2 = new int[]{50, 58};
                u_aoa_e[0].um_a_63(u_graphics_b, 1, 10, 33, 0);
                u_aoa_e[0].um_a_63(u_graphics_b, 0, 144, 33, 0);

                for (int var5 = 0; var5 < 3; var5++) {
                    int var6 = (var5 - u_ai_g_d[0] + 3 + 1) % 3;
                    int var7 = 176 * var6 / 3 + 29;
                    u_graphics_a.setColor(ints[0]);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2, 87 - ints2[var6 % 2] / 2, ints2[var6 % 2], ints2[var6 % 2]);
                    u_graphics_a.setColor(ints[1]);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 1, 87 - ints2[var6 % 2] / 2 + 1, ints2[var6 % 2] - 2, ints2[var6 % 2] - 2);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 2, 87 - ints2[var6 % 2] / 2 + 2, ints2[var6 % 2] - 4, ints2[var6 % 2] - 4);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 3, 87 - ints2[var6 % 2] / 2 + 3, ints2[var6 % 2] - 6, ints2[var6 % 2] - 6);
                    u_graphics_a.setColor(ints[2 + 2 * (flags[var5] ? 0 : 1)]);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 4, 87 - ints2[var6 % 2] / 2 + 4, ints2[var6 % 2] - 8, ints2[var6 % 2] - 8);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 5, 87 - ints2[var6 % 2] / 2 + 5, ints2[var6 % 2] - 10, ints2[var6 % 2] - 10);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 6, 87 - ints2[var6 % 2] / 2 + 6, ints2[var6 % 2] - 12, ints2[var6 % 2] - 12);
                    u_graphics_a.drawRect(var7 - ints2[var6 % 2] / 2 + 7, 87 - ints2[var6 % 2] / 2 + 7, ints2[var6 % 2] - 14, ints2[var6 % 2] - 14);
                    u_graphics_a.setColor(ints[3 + 2 * (flags[var5] ? 0 : 1)]);
                    u_graphics_a.fillRect(var7 - ints2[var6 % 2] / 2 + 8, 87 - ints2[var6 % 2] / 2 + 8, ints2[var6 % 2] - 15, ints2[var6 % 2] - 15);
                    u_aoa_c[0].u_i_d = flags[var5] ? 1 : 0;
                    u_aoa_c[0].um_b_98(u_graphics_a, UCls_b.um_a_21(28 + var5), var7, 87, 3);
                }

                u_aoa_e[1].um_a_63(u_graphics_b, 0, 176 - u_aoa_e[1].um_d_118(0) - 5, 208 - u_aoa_e[1].um_e_129(0) - 18, 0);
                byte var8;
                byte var9;
                if (flags[u_ai_g_d[0]]) {
                    var8 = 35;
                    var9 = 33;
                } else {
                    var8 = 35;
                    var9 = 10;
                }

                um_i_151(var8, var9);
                u_z_B = false;
                u_az_a_d[0] = false;
            }

            if (!flags[u_ai_g_d[0]]) {
                u_graphics_b.setClip(0, 184, 176, 24);
                u_graphics_b.setColor(0);
                u_graphics_b.fillRect(0, 184, 176, 13);
                u_aoa_c[0].um_a_56(um_a_21(u_ai_g_d[0] + 176), 0, -1);
                u_aoa_c[0].um_b_98(u_graphics_b, um_a_21(u_ai_g_d[0] + 176), 176 - u_i_t_d, 188, 0);
                u_i_t_d += 2;
                if (u_i_t_d >= UCls_a.u_i_g * 3 / 2) {
                    u_i_t_d = 0;
                }

                u_graphics_b.setClip(0, 0, 176, 208);
            }
        }
    }

    private static void um_s_172(int var0) throws Exception {
        if (var0 == 0) {
            um_f_141(-1, 149, -1);
            u_ai_g_d[0] = 0;
            u_z_B = true;
        }

        if (var0 == 1) {
            int var1;
            var1 = um_f_136();
            label53:
            if (um_a_41(0, u_ai_N.length, 3, 9, true)) {
                um_j_153(u_ai_g_d[0]);
                int[] ints;
                byte var3;
                switch (u_ai_g_d[0]) {
                    case 0:
                        u_i_o_d = 6;
                        break label53;
                    case 1:
                        u_i_o_d = 2;
                        break label53;
                    case 2:
                        u_i_o_d = 7;
                        u_j_h = 0L;
                        ints = u_ai_j_d;
                        var3 = 20;
                        break;
                    case 3:
                        u_i_o_d = 8;
                        u_ai_T[0] = 0;
                        u_ai_T[1] = 0;
                        u_ai_T[2] = 0;
                        ints = u_ai_T;
                        var3 = 3;
                        break;
                    default:
                        break label53;
                }

                ints[var3] = 0;
            }

            if (var1 == 14) {
                u_ai_g_d[0] = 3;
                um_w_178();
            }
        }

        if (var0 == 2) {
            if (u_az_a_d[0] || u_z_B | u_z_h_d) {
                um_e_135(false);

                for (int var4 = 0; var4 < u_ai_O.length; var4++) {
                    byte var5 = 0;
                    if (var4 == u_ai_g_d[0]) {
                        var5 = 1;
                    }

                    um_a_60(UCls_b.um_a_21(u_ai_O[var4]), var4 == u_ai_g_d[0], 15, 35 + var4 * 18, var5);
                }

                u_aoa_e[1].um_a_63(u_graphics_b, 0, 176 - u_aoa_e[1].um_d_118(0) - 5, 208 - u_aoa_e[1].um_e_129(0) - 10, 0);
                um_i_151(35, 33);
                u_z_B = false;
                u_az_a_d[0] = false;
            }

            um_a_60(UCls_b.um_a_21(u_ai_O[u_ai_g_d[0]]), true, 15, 35 + u_ai_g_d[0] * 18, 1);
        }
    }

    private static void um_t_174(int var0) throws Exception {
        if (var0 == 0) {
            um_f_141(-1, 154, -1);
            u_i_t_d = 0;
            u_z_B = true;
        }

        if (var0 == 1) {
            int var1 = um_f_136();
            if (um_a_41(0, u_aai_g.length, 5, 7, true) && u_aab_b_d[u_i_aQ][u_ai_g_d[0]] > 0) {
                um_O_15();
                u_i_aR = u_ai_g_d[0];
                u_i_bv = u_aai_g[u_ai_g_d[0]][0];
                u_z_l = true;
                u_ai_T[0] = 0;
                u_ai_T[1] = 0;
                u_ai_T[2] = 0;
                u_ai_T[3] = 0;
                u_i_aS = 0;
                um_k_156(28);
            }

            if (var1 == 14) {
                u_ai_g_d[0] = u_i_aQ;
                um_k_156(43);
            }
        }

        if (var0 == 2) {
            byte[] bytes = u_aab_b_d[u_i_aQ];
            if (u_az_a_d[0] || u_z_B | u_z_h_d) {
                um_e_135(false);
                u_i_t_d = 0;
                u_aoa_e[0].um_a_63(u_graphics_b, 1, 0, 33, 0);
                u_aoa_e[0].um_a_63(u_graphics_b, 0, 159, 33, 0);
                u_aoa_c[0].u_i_d = bytes[u_ai_g_d[0]] > 0 ? 1 : 0;
                u_aoa_c[0].um_b_98(u_graphics_a, UCls_b.um_a_21(157 + u_ai_g_d[0]), 88, 46, 3);
                int var3 = 104;

                for (int var4 = 0; var4 < u_aai_g[u_ai_g_d[0]].length; var4++) {
                    var3 = Math.min(var3, u_aoa_d[u_ai_ab[u_aai_g[u_ai_g_d[0]][var4] * 9 + 1]].um_e_129(1));
                }

                label64: {
                    var3 = var3 * 2 / 3;
                    UCls_a var5;
                    Graphics g;
                    byte var7;
                    byte var8;
                    int var9;
                    int var10;
                    if (u_aai_g[u_ai_g_d[0]].length == 1) {
                        u_graphics_a.setClip(60, 76, 55, var3);
                        var5 = u_aoa_d[u_ai_ab[u_aai_g[u_ai_g_d[0]][0] * 9 + 1]];
                        g = u_graphics_a;
                        var7 = 1;
                        var8 = 88;
                        var9 = 76 + var3;
                        var10 = 15;
                    } else {
                        if (u_aai_g[u_ai_g_d[0]].length < 2) {
                            break label64;
                        }

                        u_graphics_a.setClip(20, 76, 55, var3);
                        u_aoa_d[u_ai_ab[u_aai_g[u_ai_g_d[0]][0] * 9 + 1]].um_b_96(u_graphics_a, 1, 47, 76 + var3 + 15, 0);
                        u_graphics_a.setClip(93, 76, 55, var3);
                        u_aoa_d[u_ai_ab[u_aai_g[u_ai_g_d[0]][1] * 9 + 1]].um_b_96(u_graphics_a, 1, 120, 76 + var3 + 15, 0);
                        if (u_aai_g[u_ai_g_d[0]].length != 3) {
                            break label64;
                        }

                        u_graphics_a.setClip(60, 41 + var3, 55, var3);
                        var5 = u_aoa_d[u_ai_ab[u_aai_g[u_ai_g_d[0]][2] * 9 + 1]];
                        g = u_graphics_a;
                        var7 = 1;
                        var8 = 88;
                        var9 = 41;
                        var10 = var3 << 1;
                    }

                    var5.um_b_96(g, var7, var8, var9 + var10, 0);
                }

                u_graphics_a.setClip(0, 0, 176, 208);
                byte var11;
                byte var12;
                if (bytes[u_ai_g_d[0]] > 0) {
                    var11 = 35;
                    var12 = 33;
                } else {
                    var11 = 35;
                    var12 = 10;
                }

                um_i_151(var11, var12);
                u_z_B = false;
                u_az_a_d[0] = false;
            }

            if (bytes[u_ai_g_d[0]] == 0) {
                u_aoa_e[7].um_a_63(u_graphics_b, 0, 84, 104, 0);
                u_graphics_b.setClip(0, 184, 176, 24);
                u_graphics_b.setColor(0);
                u_graphics_b.fillRect(0, 184, 176, 13);
                u_aoa_c[0].um_a_56(um_a_21(u_ai_g_d[0] + 174 - 1), 0, -1);
                u_aoa_c[0].um_b_98(u_graphics_b, um_a_21(u_ai_g_d[0] + 174 - 1), 176 - u_i_t_d, 188, 0);
                u_i_t_d += 2;
                if (u_i_t_d >= UCls_a.u_i_g * 3 / 2) {
                    u_i_t_d = 0;
                }

                u_graphics_b.setClip(0, 0, 176, 208);
                return;
            }

            if (u_aab_b_d[u_i_aQ][u_ai_g_d[0]] == 2 && !u_z_z) {
                u_aoa_e[9].um_a_63(u_graphics_b, 0, 88, 61, 0);
            }
        }
    }

    private static void um_u_176(int var0) throws Exception {
        int var1 = 9 * u_i_bC;
        int var2;
        boolean var3 = um_f_139(var2 = u_ai_ab[var1 + 3]);
        if (var0 == 0) {
            um_f_141(0, 19, -1);
            u_i_t_d = 0;
            u_z_B = true;
        }

        if (var0 == 1) {
            int var4 = um_f_136();
            boolean var5 = false;
            if (var4 == 5 || var4 == 5) {
                u_i_bC = (u_i_bC - 1 + 3) % 3;
                var5 = true;
                u_z_B = true;
            } else {
                label55:
                if (var4 != 7 && var4 != 7) {
                    byte var6;
                    if (var4 == 14) {
                        u_i_bC = 0;
                        var6 = 43;
                    } else {
                        if (var4 != 13 && var4 != 6 && var4 != 6 || !var3) {
                            break label55;
                        }

                        u_i_bv = var2;
                        u_z_l = true;
                        var6 = 28;
                    }

                    um_k_156(var6);
                } else {
                    u_i_bC = (u_i_bC + 1) % 3;
                    var5 = true;
                    u_z_B = true;
                }
            }

            if (var5) {
                u_aoa_c[0].um_a_56(um_a_21(u_i_bC + 174 - 1), 0, -1);
            }
        }

        if (var0 == 2) {
            if (u_z_B | u_z_h_d) {
                um_b_94(um_a_21(u_ai_ab[var1 + 0]));
                um_i_151(35, var3 ? 33 : 10);
                um_e_135(false);
                u_i_t_d = 0;
                um_m_160(16777215);
                u_graphics_a.drawRect(34, 103, 108, 55);
                u_graphics_a.setClip(35, 104, 107, 54);
                u_aoa_d[u_ai_ab[var1 + 1]].um_b_96(u_graphics_a, 1, 88, 168, 0);
                u_graphics_a.setClip(0, 0, 176, 208);
                u_aoa_d[u_ai_ab[var1 + 1]].um_e_129(1);
                u_aoa_f[0].u_i_d = 0;
                u_aoa_f[0].um_a_66(u_graphics_b, um_a_21(u_ai_ab[var1 + 4]), 88, 47, 17);
                u_aoa_e[0].um_a_63(u_graphics_b, 1, 2, 108, 0);
                u_aoa_e[0].um_a_63(u_graphics_b, 0, 156, 108, 0);
                u_z_B = false;
            }

            if (!var3) {
                u_aoa_e[7].um_a_63(u_graphics_b, 0, 88, 138, 0);
                u_graphics_b.setClip(0, 180, 176, 28);
                u_graphics_b.setColor(0);
                u_graphics_b.fillRect(0, 184, 176, 13);
                u_aoa_c[0].um_a_56(um_a_21(u_i_bC + 174 - 1), 0, -1);
                u_aoa_c[0].um_b_98(u_graphics_b, um_a_21(u_i_bC + 174 - 1), 176 - u_i_t_d, 188, 0);
                u_i_t_d += 2;
                if (u_i_t_d >= UCls_a.u_i_g * 3 / 2) {
                    u_i_t_d = 0;
                }

                u_graphics_b.setClip(0, 0, 176, 208);
            }
        }
    }

    static {
        int[] ints = null;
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
        int[][] ints2 = new int[][]{{16316664, 15790320, 10531000, 11053232}, {16304128, 16304128, 16304128, 16310288}, {51200, 51200, 57360, 57360}};
        byte[][][] bytes = new byte[][][]{
            {{30, 30}, {20, 20}, {10, 10}},
            {{40, 40}, {60, 60}, {80, 80}},
            {{20, 20}, {30, 30}, {50, 50}},
            {{20, 20}, {40, 40}, {60, 60}},
            {{20, 20}, {30, 30}, {40, 40}},
            {{60, 60}, {80, 80}, {100, 100}}
        };
        ints = new int[]{5, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 5000, 10000, 15000, 20000, 30000, 50000};
        int[][] ints3 = new int[][]{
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
        ints = new int[]{2, 4, 8, 10, 11};
        ints = new int[]{10, 8, 4, 2, 11};
        new StringBuffer();
        ints = new int[]{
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
        ints = new int[]{1, 217, 2, 218, 0, 220};
        ints = new int[]{16711680, 16773632, 16777215, 0};
    }
}
