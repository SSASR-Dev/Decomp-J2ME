import java.io.ByteArrayInputStream;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.rms.RecordStore;

public final class UCls_g extends Canvas implements Runnable {
    private static int[] u_ai_p = new int[]{1, 5, 2, 3, 6, 8};
    private static int[] u_ai_q = new int[]{3, 343, 344};
    private static int[] u_ai_r = new int[]{343, 344};
    private static int[][] u_aai_a_g;
    private static int u_i_B_g;
    private static int u_i_C_g = (
            u_i_B_g = (
                u_aai_a_g = new int[][]{{0, 45, 0, 45, 0}, {1, 47, 0, 47, 0}, {2, 48, 0, 48, 0}, {3, 46, 0, 46, 0}, {4, 44, 0, 44, 0}, {5, 49, 0, 49, 0}}
            ).length
        )
        - 1;
    private static int[][] u_aai_b_g;
    private static int u_i_D_g = (
        u_aai_b_g = new int[][]{
            {0, 0, 8, 0, 2, 0, 0, 350000},
            {1, 0, 9, 0, 2, 0, 2, 0},
            {2, 0, 10, 0, 2, 0, 1, 65000},
            {3, 0, 11, 0, 2, 0, 1, 105000},
            {4, 0, 12, 0, 2, 0, 0, 135000},
            {5, 0, 13, 0, 2, 0, 0, 240000}
        }
    ).length;
    private static int[] u_ai_s = new int[19];
    private static int u_i_E_g;
    private static int[] u_ai_t = new int[]{24, 24, 24, 24, 24, 24};
    private static int u_i_F_g = 0;
    private static int[] u_ai_u = new int[]{94, -1, 13, 17, 143, 20};
    private static int[] u_ai_v = new int[]{94, 13, 17, 143, 20};
    private static int[] u_ai_w = new int[]{231, 26, 96, 126};
    private static boolean u_z_i_g = false;
    static Graphics u_graphics_a = null;
    private static Image u_image_a_g = null;
    private static Graphics u_graphics_b = null;
    private static long u_j_a;
    static byte[] u_ab_a_g;
    private static byte[] u_ab_e_g;
    private static byte[] u_ab_f_g;
    static boolean u_z_a_g = false;
    private static long u_j_b;
    private static boolean u_z_j_g = false;
    private static int u_i_G_g = 0;
    private static int u_i_H_g = 0;
    private static long u_j_c = 0L;
    private static long u_j_d = 0L;
    private static long u_j_e = 0L;
    private static boolean u_z_k_g = true;
    static int u_i_a_g;
    private static int u_i_I_g;
    private static int u_i_J_g;
    private static int u_i_K_g;
    private static byte u_b_a_g;
    static boolean u_z_b_g;
    private static boolean u_z_l_g;
    private static boolean u_z_m_g;
    private static boolean u_z_n_g;
    private static boolean u_z_o;
    private static boolean u_z_p;
    private static int u_i_L_g;
    private static Graphics u_graphics_c = null;
    private static int u_i_M_g;
    private static long u_j_f;
    private static boolean u_z_q = false;
    private static Image u_image_b_g;
    private static UCls_a u_oa_b;
    private static String u_str_a_g;
    private static boolean u_z_r;
    private static int[] u_ai_x;
    private static boolean u_z_s;
    private static boolean u_z_t;
    private static boolean[] u_az_a_g;
    private static byte[] u_ab_g_g;
    static int u_i_b_g;
    private static int[] u_ai_y = new int[3];
    static boolean u_z_c_g;
    static int[] u_ai_a_g;
    private static String u_str_b_g;
    private static String u_str_c_g;
    private static int u_i_N_g;
    private static int u_i_O_g;
    private static int u_i_P_g;
    private static int u_i_Q_g;
    private static boolean u_z_u;
    private static byte[][][] u_aaab_a;
    private static int[][][] u_aaai_a;
    private static int[] u_ai_z;
    private static boolean u_z_v;
    private static boolean u_z_w;
    private static int u_i_R_g;
    static int u_i_c_g;
    private static int u_i_S_g;
    private static long u_j_g;
    private static int u_i_T_g;
    private static int u_i_U_g;
    private static int u_i_V_g;
    private static int u_i_W_g;
    private static int u_i_X_g;
    private static int u_i_Y_g;
    private static boolean u_z_x;
    static UCls_a[] u_aoa_a;
    private static int[] u_ai_A;
    private static byte[][] u_aab_a_g;
    static Image[][] u_aaimage_a_g;
    private static int[] u_ai_B;
    private static int u_i_Z_g;
    private static int u_i_aa_g;
    static int u_i_d_g;
    private static UCls_a[] u_aoa_b;
    static UCls_a u_oa_a_g;
    private static int u_i_ab_g;
    private static boolean u_z_y;
    private static short[] u_as_d_g;
    private static short[][] u_aas_c;
    private static String u_str_d_g;
    private static int u_i_ac_g;
    private static int u_i_ad_g;
    static int u_i_e_g;
    private static int u_i_ae_g;
    private static int u_i_af_g;
    private static int u_i_ag_g;
    private static int u_i_ah_g;
    private static int u_i_ai_g;
    private static int u_i_aj_g;
    private static int u_i_ak_g;
    private static int u_i_al_g;
    private static int u_i_am_g;
    static int u_i_f_g;
    static int u_i_g_g;
    static int u_i_h_g;
    static int u_i_i_g;
    private static int[] u_ai_C;
    private static int[] u_ai_D;
    private static Image[] u_aimage_a_g;
    private static UCls_a u_oa_c;
    private static UCls_a u_oa_d;
    private static int u_i_an_g;
    private static int u_i_ao_g;
    private static int u_i_ap_g;
    private static int u_i_aq_g;
    private static int u_i_ar_g;
    private static int u_i_as_g;
    private static int u_i_at_g;
    private static int u_i_au_g;
    private static int u_i_av_g;
    private static int u_i_aw_g;
    private static int u_i_ax_g;
    private static Image[][] u_aaimage_b;
    private static int u_i_ay_g;
    private static int u_i_az_g;
    static int u_i_j_g;
    static int u_i_k_g;
    private static int u_i_aA_g;
    private static int u_i_aB_g;
    private static int u_i_aC_g;
    private static byte u_b_b_g;
    private static short[] u_as_e_g;
    static int u_i_l_g;
    private static int u_i_aD;
    private static int u_i_aE;
    static int u_i_m_g;
    static int[] u_ai_b_g;
    static int[] u_ai_c_g;
    static byte[] u_ab_b_g;
    private static int u_i_aF;
    static int u_i_n_g;
    private static int u_i_aG;
    private static int u_i_aH;
    private static byte[] u_ab_h_g;
    private static short[][][] u_aaas_a;
    static short[][] u_aas_a;
    private static int u_i_aI;
    private static int[] u_ai_E;
    private static int[][] u_aai_c;
    private static byte[] u_ab_i_g;
    static short[][] u_aas_b;
    private static short[][] u_aas_d;
    static int[] u_ai_d_g;
    static int[] u_ai_e_g;
    private static int u_i_aJ;
    static int[] u_ai_f_g;
    private static int[] u_ai_F;
    private static int[] u_ai_G;
    private static int u_i_aK;
    static int[] u_ai_g_g;
    private static int[] u_ai_H;
    private static int[] u_ai_I;
    private static int u_i_aL;
    static byte[] u_ab_c_g;
    static short[] u_as_a_g;
    static short[] u_as_c_g;
    static short[] u_as_b_g;
    static byte[] u_ab_d_g;
    private static int[] u_ai_J;
    static int[] u_ai_h_g;
    static int[] u_ai_i_g;
    static int[] u_ai_j;
    static int[] u_ai_k;
    static int[] u_ai_l;
    static int[] u_ai_m;
    private static int[] u_ai_K;
    private static int[] u_ai_L;
    private static int[] u_ai_M;
    private static int[] u_ai_N;
    private static short[] u_as_f;
    private static UCls_d[][] u_aaod_a;
    private static short[] u_as_g;
    private static UCls_d[][] u_aaod_b;
    private static int u_i_aM;
    static UCls_d[] u_aod_a;
    private static int[] u_ai_O;
    private static int[] u_ai_P;
    private static int[] u_ai_Q;
    private static int u_i_aN;
    private static int u_i_aO;
    private static int u_i_aP;
    private static int u_i_aQ;
    private static int u_i_aR;
    private static int[] u_ai_R;
    private static short[] u_as_h;
    private static short[] u_as_i;
    private static int u_i_aS;
    private static int u_i_aT;
    private static int u_i_aU;
    private static int u_i_aV;
    private static int u_i_aW;
    private static int u_i_aX;
    private static int u_i_aY;
    private static int u_i_aZ;
    private static int u_i_ba;
    private static int u_i_bb;
    private static int[] u_ai_S;
    private static int[] u_ai_T;
    private static int[] u_ai_U;
    private static int u_i_bc;
    static UCls_d u_od_a_g;
    static UCls_d u_od_b_g;
    static int u_i_o_g = 0;
    static int[] u_ai_n;
    static UCls_d u_od_c;
    static UCls_d[] u_aod_b;
    static int u_i_p_g;
    private static int u_i_bd;
    private static long u_j_h;
    private static int u_i_be;
    private static int u_i_bf;
    private static int u_i_bg;
    private static int u_i_bh;
    static boolean u_z_d_g;
    private static int u_i_bi;
    private static int u_i_bj;
    private static int u_i_bk;
    private static int[][] u_aai_d = new int[55][2];
    private static int u_i_bl = 0;
    private static int u_i_bm;
    private static boolean u_z_z;
    static int u_i_q_g;
    static boolean u_z_e_g;
    private static boolean u_z_A = true;
    private static String u_str_e_g = "sonic";
    private static byte[] u_ab_j_g = new byte[141];
    private static int u_i_bn = 20;
    private static boolean u_z_B = true;
    private static short[] u_as_j = new short[]{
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
    private static boolean[] u_az_b_g = null;
    private static long u_j_i = 0L;
    private static long u_j_j = 0L;
    private static long u_j_k = 0L;
    private static int u_i_bo = 0;
    private static int u_i_bp;
    private static int u_i_bq;
    private static int u_i_br;
    private static int u_i_bs = 0;
    private static int u_i_bt = 0;
    private static boolean u_z_C;
    public static int u_i_r_g;
    private static int u_i_bu;
    private static int u_i_bv;
    private static int u_i_bw;
    private static int u_i_bx;
    private static boolean u_z_D;
    private static int u_i_by;
    private static long u_j_l;
    private static int u_i_bz;
    private static int u_i_bA;
    private static int u_i_bB;
    private static int u_i_bC;
    private static int u_i_bD;
    private static int u_i_bE;
    private static int u_i_bF;
    private static int u_i_bG;
    private static int u_i_bH;
    private static int u_i_bI;
    private static int u_i_bJ;
    static boolean u_z_f_g;
    private static int u_i_bK;
    private static int u_i_bL;
    private static int u_i_bM;
    private static int u_i_bN;
    private static int u_i_bO = UCls_b.um_a_37(23);
    private static int u_i_bP = -1;
    private static int u_i_bQ = -1;
    private static String[] u_astr_a_g;
    private static long[][] u_aaj_a = new long[(u_astr_a_g = new String[]{"object", "pc_c_u", "em_c_u", "pc_offroad", "em_offroad", "all_update"}).length][2];
    private static int[] u_ai_W = new int[]{16, 2, 3, 4, 16};
    private static int[] u_ai_X = new int[]{16, 5, 6, 7, 16};
    private static int u_i_bR = 0;
    private static int u_i_bS = 0;
    private static int u_i_bT;
    private static boolean[] u_az_c = new boolean[]{true, true, false};
    private static int u_i_bU = -1;
    private static int u_i_bV;
    private static String u_str_f_g = "";
    private static String u_str_g_g = "";
    private static long u_j_m;
    private static int u_i_bW;
    private static int u_i_bX;
    static int u_i_s_g;
    static int u_i_t_g;
    private static boolean u_z_E;
    static boolean u_z_g_g;
    private static boolean u_z_F;
    static boolean u_z_h_g;
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int[] u_ai_Y = new int[]{1, 2, 3, 4, 1, 3};
    private static int u_i_ca;
    private static int[] u_ai_Z;
    private static int u_i_cb;
    private static int u_i_cc = 2;
    static final int[] u_ai_o = new int[]{5, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 5000, 10000, 15000, 20000, 30000, 50000};
    private static byte[] u_ab_k_g = new byte[]{8, 6, 4, 3, 2, 1, 1, 1, 1, 1, 1};
    private static UCls_f u_of_a_g = null;
    private static int u_i_cd = 0;
    private static int u_i_ce = 0;
    private static int[][] u_aai_e = new int[][]{
        {40}, {15}, {45}, {5}, {2}, {600}, {10}, {45}, {10}, {4}, {200}, {5}, {45}, {6}, {15}, {6}, {200}, {30}, {5}, {45}, {20}, {8}, {200}, {45}
    };
    private static int[] u_ai_aa = new int[]{500, 500, 1000, 1000, 1000, 500, 500, 750, 500, 500, 500};
    private static int u_i_cf;
    private static int u_i_cg;
    private static boolean u_z_G = true;
    static int u_i_u_g;
    private static int u_i_ch;
    private static int u_i_ci;
    private static int u_i_cj;
    private static int u_i_ck;
    private static int u_i_cl;
    private static int[] u_ai_ab = new int[]{10000, 3000, 1000};
    private static int[][] u_aai_f = new int[][]{{54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}};
    private static int[] u_ai_ac = new int[]{10000, 3000, 1000};
    private static boolean[] u_az_d = new boolean[]{false, false, false, false};
    private static boolean[] u_az_e = new boolean[]{false, false, false, false};
    private static boolean[] u_az_f = new boolean[]{false, false, false, false};
    private static boolean u_z_H = false;
    private static int u_i_cm = 16;
    private static int u_i_cn = 2;
    private static boolean u_z_I = false;
    private static boolean u_z_J = false;
    private static boolean u_z_K = false;
    private static int u_i_co = 0;
    private static boolean u_z_L = true;
    private static int u_i_cp = 0;
    private static int u_i_cq = 0;
    private static int u_i_cr;
    private static String u_str_h_g;
    private static String u_str_i_g;
    private static int[] u_ai_ad = new int[]{2, 4, 8, 10, 16};
    private static int[] u_ai_ae;
    private static int u_i_cs;
    private static int u_i_ct;
    private static int u_i_cu;
    private static String[] u_astr_b_g;
    private static int u_i_cv;
    private static int u_i_cw;
    private static int u_i_cx;
    private static int u_i_cy;
    private static int u_i_cz;
    private static int u_i_cA = -1;
    private static int u_i_cB = -1;
    private static boolean u_z_M = false;
    private static Image[] u_aimage_b_g;
    private static Image u_image_d_g;
    private static Image u_image_e_g;
    private static boolean u_z_N;
    private static int u_i_cC;
    static int u_i_v_g;
    private static String u_str_j_g;
    private static int u_i_cD;
    private static String[] u_astr_c_g;
    private static int u_i_cE;
    private static int u_i_cF;
    private static boolean u_z_O;
    private static boolean u_z_P;
    private static int[] uu_ai_ae;
    private static int u_i_cG;
    private static int u_i_cH;
    private static int u_i_cI;
    private static int u_i_cJ;
    static int u_i_w_g;
    private static int u_i_cK;
    private static int u_i_cL;
    private static int u_i_cM;
    private static int u_i_cN;
    private static int u_i_cO;
    private static int u_i_cP;
    private static int u_i_cQ;
    private static int[] u_ai_af = new int[]{
        83,
        83,
        0,
        8,
        0,
        3,
        4,
        3,
        200000,
        150000,
        85,
        85,
        1,
        9,
        2,
        4,
        4,
        4,
        100000,
        100000,
        84,
        84,
        2,
        10,
        0,
        3,
        4,
        3,
        900000,
        700000,
        87,
        87,
        3,
        11,
        0,
        3,
        5,
        3,
        250000,
        150000,
        86,
        86,
        4,
        12,
        1,
        4,
        4,
        4,
        80000,
        60000,
        88,
        88,
        5,
        13,
        0,
        3,
        5,
        3,
        300000,
        200000
    };
    private static int u_i_cR = 800;
    private static boolean u_z_Q;
    private static boolean u_z_R;
    private static int u_i_cS;
    private static boolean u_z_S = false;
    private static int[] u_ai_ag;
    private static int u_i_cT = 16;
    private static int[] u_ai_ah = new int[]{97, 98, 99, 101};
    private static int u_i_cU = 0;
    private static int u_i_cV = 0;
    private static int u_i_cW = 0;
    private static int u_i_cX = 7829367;
    private static int u_i_cY = 2236962;
    private static int[] u_ai_ai;
    private static int u_i_cZ;
    private static final int[] u_ai_aj = new int[]{12, 92, 16};
    static int u_i_x_g = 0;
    private static int[] u_ai_ak = new int[]{
        192,
        191,
        194,
        193,
        196,
        195,
        198,
        197,
        200,
        199,
        202,
        201,
        204,
        203,
        206,
        205,
        208,
        207,
        210,
        209,
        212,
        211,
        230,
        229,
        214,
        213,
        216,
        215,
        218,
        217,
        220,
        219,
        222,
        221,
        224,
        223,
        226,
        225,
        228,
        227
    };
    private static int u_i_da = 0;
    private static int u_i_db = 10;
    private static int u_i_dc = 0;
    private static String[] u_astr_d_g;
    private static int u_i_dd;
    private static int u_i_de;
    private static int u_i_df;
    private static int[] u_ai_al = new int[]{45, 15, 2, 1, 0, 47, 17, 3, 1, 1, 48, 18, 1, 1, 2, 44, 16, 4, 1, 3, 46, 14, 0, 1, 4, 49, 19, 6, 1, 5};
    private static int[] u_ai_am;
    private static long u_j_n = 0L;
    private static int u_i_dg = -1;
    private static int u_i_dh;
    private static int u_i_di;
    private static int u_i_dj;
    private static int u_i_dk;
    private static int u_i_dl;
    private static boolean uu_z_T;
    private static UCls_a u_oa_e;
    private static int u_i_dm = 0;
    private static String u_str_k;
    private static int u_i_dn = 0;
    private static int u_i_do = 0;
    private static int u_i_dp = 3;
    private static String u_str_l;
    private static int u_i_dq;
    private static int u_i_dr = 0;
    private static int[] u_ai_an = new int[]{123, 121, 122};
    private static int u_i_ds = 5;
    private static final int u_i_dt = um_a_37(500);
    private static int u_i_du;
    private static int u_i_dv;
    private static boolean uu_z_U;
    private static final int u_i_dw = um_a_37(500);
    private static int[] u_ai_ao = new int[]{4, 19, 123, 1, 3, 64, 2, 34, 76, 5, 40, 24, 3, -15, 110, 6, 102, 57};
    private static String u_str_m;
    private static int[] u_ai_ap = new int[]{
        0,
        46,
        1,
        25,
        1,
        46,
        -1,
        0,
        0,
        0,
        1,
        46,
        12,
        22,
        4,
        47,
        46,
        3,
        20,
        0,
        1,
        46,
        13,
        25,
        0,
        45,
        46,
        3,
        30,
        0,
        1,
        46,
        14,
        27,
        3,
        48,
        46,
        0,
        40,
        0,
        1,
        46,
        15,
        27,
        1,
        46,
        46,
        1,
        60,
        0,
        2,
        46,
        1,
        25,
        0,
        45,
        46,
        1,
        70,
        0,
        2,
        46,
        0,
        27,
        4,
        47,
        46,
        1,
        70,
        0,
        2,
        46,
        2,
        22,
        3,
        48,
        46,
        1,
        70,
        0,
        2,
        46,
        3,
        25,
        1,
        46,
        46,
        1,
        70,
        0,
        2,
        46,
        6,
        22,
        0,
        45,
        46,
        1,
        70,
        0,
        2,
        46,
        7,
        35,
        4,
        47,
        46,
        1,
        70,
        0,
        2,
        46,
        4,
        30,
        3,
        48,
        46,
        1,
        70,
        0,
        2,
        46,
        8,
        25,
        1,
        46,
        46,
        1,
        70,
        0,
        2,
        46,
        9,
        55,
        0,
        45,
        46,
        1,
        70,
        0
    };
    private static int u_i_dx;
    private static int[] u_ai_aq;
    private static int[] u_ai_ar;
    private static int[] u_ai_as;
    private static int[] u_ai_at;
    private static int[] u_ai_au = null;
    private static StringBuffer u_stringBuffer_a = new StringBuffer();
    private static final int[] u_ai_av = new int[]{7, 6};
    private static int u_i_dy = 0;
    private static int[] u_ai_aw = new int[]{-1, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, -1, -1};
    private static int u_i_dz;
    private static int u_i_dA;
    private static int u_i_dB;
    private static int u_i_dC;
    private static int u_i_dD;
    private static int u_i_dE;
    private static int u_i_dF;
    private static int u_i_dG;
    private static String u_str_n;
    private static Image uu_image_e_g;
    private static int u_i_dH = 0;
    private static int uu_i_dI = 0;
    private static int[] u_ai_ax = new int[]{150000, 150000, 150000, 150000, 150000, 150000};
    private static int[] u_ai_ay = new int[]{0, 1, 2, 1, 2, 3, 2, 3, 4, 3, 4, 5};
    private static int[] u_ai_az;
    private static int[] u_ai_aA;
    private static int[] u_ai_aB;
    private static byte u_b_c_g = 0;
    private static byte u_b_d_g = 0;
    private static int uu_i_dJ = 0;
    private static int[] u_ai_aC = new int[]{5, 5, 5, 5, 5, 5};
    static int u_i_y_g = 0;
    static int u_i_z_g = 0;
    private static int[] u_ai_aE = new int[]{200, 200, 200, 200, 200, 200};
    private static int u_i_dI = 0;
    private static int u_i_dJ = 0;
    private static int[] u_ai_aF = new int[]{240000, 240000, 240000, 240000, 240000, 240000};
    static int u_i_A_g = 0;
    private static int u_i_dK = 0;
    private static int[] u_ai_aG = new int[]{100, 200, 300, 400, 500, 600};
    private static boolean u_z_T = false;
    private static int[] u_ai_aH = new int[]{53, 54, 55};
    private static int[] u_ai_aI = new int[]{89, 90, 91};
    private static int[] u_ai_aJ = new int[]{50, 51, 52};
    private static int[] u_ai_aK = new int[]{128, 129, 130, 131};
    private static int u_i_dL = -1;
    private static boolean u_z_U = false;
    private static int u_i_dM = 235;

    private static void um_c_147(int var0) {
        if (u_z_i_g) {
            try {
                Display.getDisplay(GloftSORA.u_gloftSORA_a).vibrate(var0);
                return;
            } catch (Exception e) {
            }
        }
    }

    UCls_g() {
        u_ab_a_g = new byte[20];
        u_ab_e_g = new byte[20];
        um_d_160(1);
        u_i_I_g = -1;
        u_i_J_g = -1;
        u_i_K_g = -1;
        u_b_a_g = 0;
        u_z_b_g = true;
        this.setFullScreenMode(true);

        try {
            UCls_b.um_a_78("/7");
            byte[] bytes = UCls_b.um_a_42(0);
            Manager.createPlayer(new ByteArrayInputStream(bytes), "audio/midi").realize();
        } catch (Exception e) {
        }
    }

    public final void hideNotify() {
        GloftSORA.u_gloftSORA_a.pauseApp();
    }

    public final void showNotify() {
        GloftSORA.u_gloftSORA_a.startApp();
        if (u_i_a_g == 99 || u_i_a_g == 52 || u_i_a_g == 98) {
            u_i_cZ = 0;
            u_z_o = true;
        }

        u_z_b_g = true;
        u_z_m_g = true;
        um_d_157();
        u_j_a = u_j_c = System.currentTimeMillis();

        try {
            if (u_i_a_g < 44) {
                UCls_b.um_h_185(0);
            } else if (u_i_a_g >= 100 && UCls_b.um_a_41(0)) {
                UCls_b.um_f_174(0);
            }
        } catch (Exception e) {
        }

        u_z_a_g = false;

        try {
            Thread.sleep(500L);
        } catch (Exception e2) {
        }
    }

    static void um_a_34() {
        u_z_a_g = true;
        um_d_157();

        try {
            if (UCls_b.um_a_41(0)) {
                if (UCls_b.u_ai_a_b[0] < 6) {
                    UCls_b.um_g_180(0);
                    return;
                }

                UCls_b.um_f_174(0);
            }
        } catch (Exception e) {
        }
    }

    static void um_b_126() {
        u_i_a_g = -1;
    }

    public final void run() {
        try {
            this.setCommandListener(null);
            u_z_j_g = true;

            while (u_i_a_g >= 0) {
                if (u_z_k_g) {
                    u_j_e = System.currentTimeMillis();
                    u_z_k_g = false;
                } else {
                    if (System.currentTimeMillis() - u_j_e > 3000L) {
                        UCls_b.um_f_174(0);
                        GloftSORA.u_gloftSORA_a.pauseApp();
                        this.showNotify();
                    }

                    u_j_e = System.currentTimeMillis();
                }

                if (!u_z_a_g) {
                    u_j_a = System.currentTimeMillis();
                    this.repaint();
                    this.serviceRepaints();
                    long var0;
                    Thread.sleep((var0 = 66L - (System.currentTimeMillis() - u_j_a)) < 1L ? 1L : var0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            u_graphics_a.setColor(16711680);
            String text = e.toString().substring(0, 15);
            String text2 = e.toString().substring(16, e.toString().length() - 1);
            u_graphics_a.drawString(text, 0, 40, 0);
            u_graphics_a.drawString(text2, 0, 60, 0);
            u_graphics_a.drawString(e.getMessage(), 0, 80, 0);
        }

        GloftSORA.u_gloftSORA_a.destroyApp(true);
    }

    public final void paint(Graphics g) {
        for (int var1 = 0; var1 < u_aaj_a.length; var1++) {
            u_aaj_a[var1][0] = 0L;
            u_aaj_a[var1][1] = 0L;
        }

        um_j_191(4);
        Graphics g2 = g;
        if (u_z_j_g && !u_z_a_g) {
            u_z_n_g = u_z_m_g;
            u_z_m_g = false;
            if ((u_i_H_g = (int)((u_j_b = System.currentTimeMillis()) - u_j_c)) < 0) {
                u_i_H_g = 0;
            }

            if (u_i_H_g > 1000) {
                u_i_H_g = 1000;
            }

            u_j_c = u_j_b;
            u_j_d = u_j_d + u_i_H_g;
            u_i_G_g++;

            try {
                u_graphics_a = g2;
                um_x_220();
                g = g2;
                if (u_aoa_b != null && u_aoa_a[36] != null) {
                    if (u_z_M) {
                        u_graphics_a.setColor(0);
                        um_a_51(0, 292, 240, 15);
                        u_graphics_a.setColor(16711680);
                        um_a_51(0, 306, 240, 15);
                        if (u_i_a_g == 69 && u_i_di != 0) {
                            byte var3 = -1;
                            if (u_ai_ak[u_i_di << 1] == 202) {
                                var3 = 3;
                            }

                            if (u_ai_ak[u_i_di << 1] == 204) {
                                var3 = 4;
                            }

                            if (u_ai_ak[u_i_di << 1] == 206) {
                                var3 = 7;
                            }

                            if (u_ai_ak[u_i_di << 1] == 208) {
                                var3 = 2;
                            }

                            if (u_ai_ak[u_i_di << 1] == 210) {
                                var3 = 5;
                            }

                            if (u_ai_ak[u_i_di << 1] == 212) {
                                var3 = 6;
                            }

                            if (u_ai_ak[u_i_di << 1] == 214) {
                                var3 = 9;
                            }

                            if (u_ai_ak[u_i_di << 1] == 230) {
                                var3 = 0;
                            }

                            if (var3 != -1) {
                                int clipX = u_graphics_a.getClipX();
                                int clipY = u_graphics_a.getClipY();
                                int clipWidth = u_graphics_a.getClipWidth();
                                int clipHeight = u_graphics_a.getClipHeight();
                                um_f_177(0, 0, 240, 320);
                                u_aoa_a[19]
                                    .um_a_94(
                                        u_graphics_a,
                                        var3,
                                        240 - u_aoa_a[19].um_b_129(var3) >> 1,
                                        288 - u_aoa_b[0].um_a_33() - u_aoa_a[19].um_c_146(var3),
                                        0
                                    );
                                um_f_177(clipX, clipY, clipWidth, clipHeight);
                            }
                        }

                        if (u_z_U) {
                            int var8 = u_i_dL;
                            if (u_i_dL >= 0) {
                                String text;
                                um_a_85(text = UCls_b.um_a_38(var8), 0, u_i_dM, 304, 36);
                                u_aoa_b[0].um_a_82(text, 0, -1);
                                var8 = UCls_a.um_c_144();
                                if ((u_i_dM -= 2) < -var8) {
                                    u_i_dM = 235;
                                }
                            }

                            u_z_U = false;
                        }
                    }

                    if (u_aoa_b[0] != null) {
                        u_aoa_b[0].um_a_40(1);
                        if (u_i_cA != -1) {
                            if (u_i_cA == -2) {
                                int var10 = 16777215;
                                u_graphics_a.setColor(var10);
                                u_graphics_a.fillTriangle(0, 311, 10, 311, 5, 319);
                            } else {
                                UCls_a var11 = u_aoa_b[0];
                                int var12 = u_i_cA;
                                var11.um_a_99(g, UCls_b.um_a_38(u_i_cA), 1, 320 - u_aoa_b[0].um_a_33() - 2, 0);
                            }
                        }

                        if (u_i_cB != -1) {
                            if (u_i_cB == -2) {
                                int var13 = 16777215;
                                u_graphics_a.setColor(var13);
                                u_graphics_a.fillTriangle(231, 311, 239, 311, 236, 319);
                            } else {
                                UCls_a var14 = u_aoa_b[0];
                                int var15 = u_i_cB;
                                var14.um_a_99(g, UCls_b.um_a_38(u_i_cB), 239, 320 - u_aoa_b[0].um_a_33() - 2, 24);
                            }
                        }
                    }
                }

                g2.setClip(0, 0, 240, 325);
                g2.setColor(0);
                g2.fillRect(0, 320, 240, 5);
            } catch (Exception e) {
                e.printStackTrace();
                u_graphics_a.setColor(16711680);
                String text2 = e.toString().substring(0, 15);
                String text3 = e.toString().substring(16, e.toString().length() - 1);
                u_graphics_a.drawString(text2 + "__" + u_i_ac_g + "__" + u_i_bo, 0, 40, 0);
                u_graphics_a.drawString(text3, 0, 60, 0);
                u_graphics_a.drawString(e.getMessage(), 0, 80, 0);
            }

            System.currentTimeMillis();
            um_k_194(4);
            if (Runtime.getRuntime().freeMemory() < 500000L && Runtime.getRuntime().freeMemory() < 500000L) {
                System.gc();
            }

            um_c_144();
            if (u_i_a_g > 56 && u_i_a_g <= 99 && u_i_a_g != 77 || u_i_a_g == 18 || u_i_a_g == 52) {
                um_e_165();
            }

            u_z_o = u_z_p;
            u_z_p = false;
        }
    }

    protected final void keyPressed(int var0) {
        byte var1 = um_a_36(var0);
        if (u_ab_e_g[var1] <= 0) {
            for (int var2 = 0; var2 < 20; var2++) {
                if (u_ab_e_g[var2] > 0 && var1 != var2) {
                    u_ab_e_g[var2] = (byte)(-u_ab_e_g[var2]);
                }
            }

            u_ab_e_g[var1] = 1;
        }
    }

    protected final void keyRepeated(int var0) {
    }

    protected final void keyReleased(int var0) {
        if ((u_i_a_g < 56 || u_i_a_g > 99 || u_i_a_g == 77) && u_i_a_g != 18 && u_i_a_g != 52 && u_i_a_g != 17) {
            byte var1 = um_a_36(var0);
            if (u_ab_e_g[var1] > 0) {
                u_ab_e_g[var1] = (byte)(-u_ab_e_g[var1]);
            }
        }
    }

    private static byte um_a_36(int var0) {
        switch (var0) {
            case -7:
                return 19;
            case -6:
                return 18;
            case -5:
                return 15;
            case -4:
                return 14;
            case -3:
                return 13;
            case -2:
                return 12;
            case -1:
                return 11;
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
                return 0;
            case 35:
                return 17;
            case 42:
                return 16;
            case 48:
                return 1;
            case 49:
                return 2;
            case 50:
                return 3;
            case 51:
                return 4;
            case 52:
                return 5;
            case 53:
                return 6;
            case 54:
                return 7;
            case 55:
                return 8;
            case 56:
                return 9;
            case 57:
                return 10;
        }
    }

    private static void um_c_144() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_a_g[var0] = u_ab_e_g[var0];
            if (u_ab_e_g[var0] != 0) {
                if (u_ab_e_g[var0] < 0) {
                    u_ab_e_g[var0] = 0;
                } else if (u_ab_e_g[var0] < 126) {
                    u_ab_e_g[var0]++;
                    if (var0 >= 18) {
                        u_ab_e_g[var0] = (byte)(-u_ab_e_g[var0]);
                    }
                }
            }
        }
    }

    private static void um_d_157() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_a_g[var0] = 0;
            u_ab_e_g[var0] = 0;
        }
    }

    private static void um_e_165() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_e_g[var0] = 0;
        }
    }

    private static boolean um_a_35() {
        for (int var0 = 1; var0 < 20; var0++) {
            if (u_ab_a_g[var0] < 0) {
                return true;
            }
        }

        return false;
    }

    private static void um_d_160(int var0) {
        u_i_I_g = u_i_a_g;
        u_i_a_g = var0;
        u_b_a_g = 0;
        u_z_b_g = true;
        u_z_p = true;
        if (u_i_a_g == 12 || u_i_a_g == 41) {
            u_i_ad_g = 0;
            u_i_ac_g = 0;
        }
    }

    static void um_a_44(int var0, int var1) {
        um_d_160(var0);
        u_i_J_g = var1;
    }

    private static void um_f_174() {
        um_d_160(u_i_J_g);
    }

    private static void um_g_180() {
        um_d_160(u_i_I_g);
    }

    private static void um_h_183() {
        UCls_d.u_aai_a_d = null;
        u_i_ab_g = 0;
        u_z_y = false;
        u_z_O = false;
        u_z_c_g = true;
        u_aoa_a = new UCls_a[69];
        u_aoa_b = new UCls_a[2];
        UCls_a.u_ai_b = u_ai_A = new int[21024];
        u_ab_g_g = new byte[6];
        u_ai_a_g = new int[22];
        u_ai_x = new int[10];
        u_az_a_g = new boolean[10];
        u_z_s = true;
        u_i_M_g = -1;
        UCls_b.um_a_44(18, 100);
        u_z_t = false;
        u_z_w = false;
        u_i_R_g = 0;
        u_ab_g_g[4] = -1;
        u_ab_g_g[1] = 0;
        u_ab_g_g[2] = 0;
        u_ab_g_g[0] = 1;
        u_ab_g_g[3] = 0;
        u_ab_g_g[5] = 0;
        u_z_v = true;
        u_i_bm = 0;
        u_z_z = false;
        u_z_r = true;
    }

    private static void um_b_137(int var0, int var1, int var2, int var3, int var4, int var5) {
        int[] ints = new int[4];
        u_aoa_a[var1].um_a_123(ints, var2, 0, 0, 0);
        int var7 = ints[0];
        int var8 = ints[1];
        var3 = ints[2] - var7;
        var4 = ints[3] - var8;
        Graphics g;
        Image image;
        int var11 = (g = (image = Image.createImage(var3, var4)).getGraphics()).getDisplayColor(16711935) & 16777215;
        g.setColor(16711935);
        g.fillRect(0, 0, var3, var4);
        u_aoa_a[var1].um_a_94(g, var2, -var7, -var8, 0);
        um_a_103(image, u_ai_A, 0, var3, 0, 0, var3, var4);
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        int[] ints2 = new int[var3 * var4];
        byte[] bytes = new byte[10];
        Image[] images = new Image[5];

        for (int var15 = 0; var15 < 5; var15++) {
            var2 = (var15 + 1 << 12) / 5;
            var5 = var3 * var2 >> 12;
            int var16 = var4 * var2 >> 12;
            if (var5 < 1) {
                var5 = 1;
            }

            if (var16 < 1) {
                var16 = 1;
            }

            bytes[var15 << 1] = (byte)(ints[0] * var2 >> 12);
            bytes[(var15 << 1) + 1] = (byte)(ints[1] * var2 >> 12);

            for (int var17 = 0; var17 < var16; var17++) {
                for (int var18 = 0; var18 < var5; var18++) {
                    var7 = (var18 - (var5 >> 1) << 12) / var2 + (var3 >> 1);
                    var8 = (var17 - (var16 >> 1) << 12) / var2 + (var4 >> 1);
                    if (var7 < 0) {
                        var7 = 0;
                    }

                    if (var7 >= var3) {
                        var7 = var3 - 1;
                    }

                    if (var8 < 0) {
                        var8 = 0;
                    }

                    if (var8 >= var4) {
                        var8 = var4 - 1;
                    }

                    if (((var7 = u_ai_A[var7 + var8 * var3]) & 16777215) == var11) {
                        var7 = 16711935;
                    }

                    ints2[var18 + var17 * var5] = var7;
                }
            }

            images[var15] = Image.createRGBImage(ints2, var5, var16, true);
        }

        images[4] = null;
        u_aab_a_g[var0] = bytes;
        u_aaimage_a_g[var0] = images;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }
    }

    static int um_a_52(int var0, int var1, int var2, int var3, int var4) {
        Image[] images;
        int var6 = (images = u_aaimage_a_g[var0]).length;
        if (var1 > 4096) {
            var1 = 4096;
        }

        if ((var1 = (var6 - 1) * var1 - 1 >> 12) > var6 - 2) {
            var1 = var6 - 2;
        }

        if (var1 < 0) {
            var1 = 0;
        }

        var6 = var1 << 1;
        byte[] bytes = u_aab_a_g[var0];
        var2 += bytes[var6];
        var3 += bytes[var6 + 1];
        Image image = images[var1];
        var3 += 3;
        u_graphics_a.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), UCls_a.u_ai_a[var4], var2, var3, 0);
        return var1;
    }

    private static void um_a_51(int var0, int var1, int var2, int var3) {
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

    static void um_a_55(int var0, int var1, int var2, int var3, int var4, int var5) {
        u_graphics_a.fillTriangle(var0, var1, var2, var3, var4, var5);
    }

    private static int um_a_83(String text, int var1, int var2, int var3) {
        int var4 = var2;
        int var5 = text.length();
        boolean var6 = true;
        int var7 = 0;
        int var8 = var2;
        int var9 = var2;

        while (var7 < var3) {
            if (var4 == var5 || text.charAt(var4) == '\n') {
                if (var6) {
                    u_aoa_b[var1].um_a_82(text, var9, var4);
                    var7 += UCls_a.u_i_c;
                }

                if (var7 < var3 || var8 == var2) {
                    var8 = var4;
                }

                return var8;
            }

            if (var6) {
                if (text.charAt(var4) == ' ') {
                    u_aoa_b[var1].um_a_82(text, var9, var4);
                    if ((var7 += UCls_a.u_i_c) >= var3) {
                        if (var8 == var2) {
                            var8 = var4;
                        }

                        return var8;
                    }

                    var8 = var4;
                    var6 = false;
                } else {
                    var4++;
                }
            } else if (text.charAt(var4) == ' ') {
                var7 += u_aoa_b[var1].u_as_b[3];
                var4++;
            } else {
                var9 = var4;
                var6 = true;
            }
        }

        return var8;
    }

    private static byte[] um_a_116(byte[] bytes, int var1, int var2) {
        try {
            return um_a_81(new String(bytes, "UTF-8"), 0, var2).getBytes("UTF-8");
        } catch (Exception e) {
            return null;
        }
    }

    private static String um_a_81(String text, int var1, int var2) {
        int var3 = 0;
        int var4 = text.length();
        String text2 = new String(text);

        while (var3 < var4) {
            int var6;
            if ((var6 = um_a_83(text, var1, var3, var2)) == var3 && text.charAt(var6) != '\n') {
                var6 = var4;
            }

            if (var6 < var4) {
                text2 = text2.substring(0, var6) + '\n' + text2.substring(var6 + 1);
            }

            var3 = var6 + 1;
        }

        return text2;
    }

    private static void um_a_53(int var0, int var1, int var2, int var3, int var4) {
        u_aoa_b[0].um_a_100(u_graphics_a, UCls_b.um_a_38(var0), var2, var3, var4, false);
    }

    private static void um_a_56(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        u_aoa_b[0].um_a_100(u_graphics_a, UCls_b.um_a_38(var0), 120, var3, var4, var5);
    }

    private static void um_a_85(String text, int var1, int var2, int var3, int var4) {
        u_aoa_b[0].um_a_100(u_graphics_a, text, var2, var3, var4, false);
    }

    private static void um_a_86(String text, int var1, int var2, int var3, int var4, boolean var5) {
        u_aoa_b[0].um_a_100(u_graphics_a, text, 120, var3, 65, true);
    }

    private static void um_a_120(byte[] bytes, int var1, int var2, int var3, int var4) {
        try {
            u_aoa_b[0].um_a_100(u_graphics_a, new String(bytes, "UTF-8"), 120, var3, 3, false);
        } catch (Exception e) {
        }
    }

    private static int um_a_118(byte[] bytes, int var1, int var2, int var3, int var4) {
        try {
            return u_aoa_b[0].um_a_98(u_graphics_a, new String(bytes, "UTF-8"), var2, var3, var4);
        } catch (Exception e) {
            return 0;
        }
    }

    private static int um_a_84(String text, int var1, int var2, int var3, int var4) {
        return u_aoa_b[0].um_a_98(u_graphics_a, text, 120, var3, var4);
    }

    private static int um_a_113(byte[] bytes, int var1) {
        return bytes[var1] << 24 & 0xFF000000 | bytes[var1 + 1] << 16 & 0xFF0000 | bytes[var1 + 2] << 8 & 0xFF00 | bytes[var1 + 3] & 0xFF;
    }

    private static void um_a_115(byte[] bytes, int var1, int var2) {
        bytes[var1] = (byte)(var2 >> 24);
        bytes[var1 + 1] = (byte)(var2 >> 16 & 0xFF);
        bytes[var1 + 2] = (byte)(var2 >> 8 & 0xFF);
        bytes[var1 + 3] = (byte)var2;
    }

    private static void um_i_187() {
        try {
            RecordStore store = null;
            store = RecordStore.openRecordStore(u_str_e_g, true);
            u_ab_j_g[0] = (byte)u_i_cn;
            u_ab_j_g[1] = (byte)(u_z_I ? 1 : 0);
            u_ab_j_g[2] = (byte)(u_z_J ? 1 : 0);
            u_ab_j_g[3] = (byte)(u_z_K ? 1 : 0);
            u_ab_j_g[4] = (byte)(u_az_c[0] ? 1 : 0);
            u_ab_j_g[5] = (byte)(u_az_c[1] ? 1 : 0);
            u_ab_j_g[6] = (byte)(u_az_c[2] ? 1 : 0);
            u_ab_j_g[7] = (byte)(u_z_i_g ? 1 : 0);
            u_ab_j_g[8] = (byte)(u_az_d[0] ? 1 : 0);
            u_ab_j_g[9] = (byte)(u_az_d[1] ? 1 : 0);
            u_ab_j_g[10] = (byte)(u_az_d[2] ? 1 : 0);
            u_ab_j_g[11] = (byte)(u_az_d[3] ? 1 : 0);
            u_ab_j_g[12] = (byte)(u_az_e[0] ? 1 : 0);
            u_ab_j_g[13] = (byte)(u_az_e[1] ? 1 : 0);
            u_ab_j_g[14] = (byte)(u_az_e[2] ? 1 : 0);
            u_ab_j_g[15] = (byte)(u_az_e[3] ? 1 : 0);
            u_ab_j_g[16] = (byte)(u_az_f[0] ? 1 : 0);
            u_ab_j_g[17] = (byte)(u_az_f[1] ? 1 : 0);
            u_ab_j_g[18] = (byte)(u_az_f[2] ? 1 : 0);
            u_ab_j_g[19] = (byte)(u_az_f[3] ? 1 : 0);

            for (int var1 = 0; var1 < 6; var1++) {
                um_a_115(u_ab_j_g, u_i_bn, u_ai_ax[var1]);
                u_i_bn += 4;
            }

            for (int var2 = 0; var2 < 6; var2++) {
                um_a_115(u_ab_j_g, u_i_bn, u_ai_aC[var2]);
                u_i_bn += 4;
            }

            for (int var3 = 0; var3 < 6; var3++) {
                um_a_115(u_ab_j_g, u_i_bn, u_ai_aE[var3]);
                u_i_bn += 4;
            }

            for (int var4 = 0; var4 < 6; var4++) {
                um_a_115(u_ab_j_g, u_i_bn, u_ai_aF[var4]);
                u_i_bn += 4;
            }

            for (int var5 = 0; var5 < 6; var5++) {
                um_a_115(u_ab_j_g, u_i_bn, u_ai_aG[var5]);
                u_i_bn += 4;
            }

            u_ab_j_g[140] = (byte)(u_z_r ? 1 : 0);
            u_i_bn = 20;
            if (store.getNumRecords() > 0) {
                store.setRecord(1, u_ab_j_g, 0, u_ab_j_g.length);
            } else {
                store.addRecord(u_ab_j_g, 0, u_ab_j_g.length);
            }

            store.closeRecordStore();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int um_a_62(int var0, UCls_d var1) {
        int var2 = -1;

        try {
            UCls_b.um_a_78("/6");
            UCls_b.um_a_40(var0);
            var1.um_a_51(0, 0, 0, 0);
            var2 = UCls_b.um_a_33();
            UCls_b.um_a_33();
            var1.u_i_e_d = UCls_b.um_b_125() << 12;
            var1.u_i_d_d = UCls_b.um_a_43(UCls_b.um_b_125() * (u_i_bT + 8) / 10, 8);

            for (int var3 = 0; var3 < 4; var3++) {
                int var4 = UCls_b.um_b_125();
                var1.u_ai_a_d[var3] = (var4 << 12) * 10 / 36;
            }

            var1.u_i_h_d = var1.u_ai_a_d[1] * (u_i_bT + 8) / 10;
            var0 = UCls_b.um_a_33();
            var1.u_ai_b_d = new int[var0 + 1];
            var1.u_ai_b_d[0] = 0;

            for (int var5 = 0; var5 < var0; var5++) {
                int var6 = UCls_b.um_b_125();
                var1.u_ai_b_d[var5 + 1] = (var6 << 12) * 10 / 36;
            }

            var1.u_as_a_d = new short[12];
            var0 = (UCls_b.um_a_33() * 10 << 12) / 1000;
            var1.u_as_a_d[0] = (short)var0;
            var0 = (UCls_b.um_a_33() * 10 << 12) / 1000;
            var1.u_as_a_d[1] = (short)var0;
            var1.u_as_a_d[2] = (short)(UCls_b.um_a_33() * 100);
            var1.u_i_i_d = var1.u_as_a_d[2];
            var1.u_as_a_d[4] = (short)UCls_b.um_a_33();
            var1.u_as_a_d[5] = (short)UCls_b.um_a_33();
            var1.u_as_a_d[6] = (short)UCls_b.um_a_33();
            var1.u_as_a_d[7] = (short)UCls_b.um_a_33();
            var1.u_as_a_d[8] = (short)UCls_b.um_a_33();
            var0 = UCls_b.um_a_33();
            var1.u_as_a_d[9] = (short)(var0 * 10);
            var1.u_as_a_d[10] = (short)UCls_b.um_a_33();
            var1.u_as_a_d[11] = (short)UCls_b.um_a_33();
            if (var1.u_i_a_d == 0) {
                UCls_d.u_aab_a_d = new byte[6][];

                for (int var7 = 0; var7 < 6; var7++) {
                    var0 = UCls_b.um_a_33();
                    UCls_d.u_aab_a_d[var7] = new byte[var0 * 3];
                    if (var0 > 0) {
                        UCls_b.um_a_114(UCls_d.u_aab_a_d[var7], 0, var0 * 3);
                    }
                }
            } else {
                for (int var8 = 0; var8 < 6; var8++) {
                    UCls_b.um_b_130(UCls_b.um_a_33() * 3);
                }
            }

            var1.u_i_c_d = (byte)UCls_b.um_a_33();
        } catch (Exception e) {
        }

        return var2;
    }

    private static void um_j_190() {
        u_as_d_g = new short[1072];
        u_aas_c = new short[2][4];

        try {
            int length = u_as_j.length;

            for (int var1 = 0; var1 < u_as_d_g.length; var1++) {
                u_as_d_g[var1] = 0;
            }

            for (int var2 = 0; var2 < length; var2++) {
                u_as_d_g[u_as_j[var2]] = (byte)var2;
            }

            for (int var3 = 0; var3 < 2; var3++) {
                UCls_b.um_a_40(var3 + 1);

                for (int var4 = 0; var4 < 4; var4++) {
                    u_aas_c[var3][var4] = (short)UCls_b.um_b_125();
                }
            }
        } catch (Exception e) {
        }
    }

    private static void um_b_134(int var0, int var1) throws Exception {
        u_aoa_b[0] = new UCls_a();
        u_aoa_b[0].um_a_117(UCls_b.um_a_42(0), 0, 0, -1);
        u_aoa_b[0].u_as_a = u_as_d_g;
        u_aoa_b[0].u_as_b = u_aas_c[0];
    }

    private static void um_a_105(boolean var0) {
        for (int var1 = 0; var1 < u_aas_b.length; var1++) {
            if (u_aas_b[var1] != null) {
                short var2 = u_aas_b[var1][0];
                short var3 = u_aas_b[var1][1];
                if (var0) {
                    um_b_137(var1 + 16, var2, var3, -1, -1, 5);
                } else {
                    var2 = var2;
                    u_az_b_g[var2] = true;
                }

                if (u_aas_d[var1] != null && (var2 = u_aas_d[var1][0]) >= 0 && !var0) {
                    var2 = var2;
                    u_az_b_g[var2] = true;
                }
            }
        }

        if (var0) {
            for (int var4 = 0; var4 < u_aas_b.length; var4++) {
                short var5;
                if (u_aas_b[var4] != null && (var5 = u_aas_b[var4][0]) != 19 && var5 != 24) {
                    var5 = var5;
                    u_aoa_a[var5] = null;
                }

                UCls_a var6;
                if (u_aas_d[var4] != null && (var6 = u_aoa_a[u_aas_d[var4][0]]).u_ab_a != null) {
                    var6.um_a_51(0, 0, -1, -1);
                    var6.um_a_34();
                }
            }
        }

        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }
    }

    private static int um_a_47(int var0, int var1, int var2) {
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

    private static UCls_a um_a_69(int var0, boolean var1, int var2, int var3) throws Exception {
        UCls_a var4;
        (var4 = new UCls_a()).um_a_117(UCls_b.um_a_42(var0), 0, 0, -1);
        if (var1) {
            for (int var5 = 0; var5 < var4.u_i_a; var5++) {
                var4.um_a_51(var5, 0, -1, -1);
            }

            var4.um_a_34();
        }

        return var4;
    }

    private static void um_a_67(int var0, boolean var1) throws Exception {
        if (u_aoa_a[var0] == null) {
            u_aoa_a[var0] = um_a_69(var0, var1, 0, -1);
        }
    }

    private static boolean um_a_106(boolean var0) throws Exception {
        if (!u_z_u) {
            switch (var0 ? u_i_ac_g : u_i_ac_g + 21) {
                case 21:
                    for (int var1 = 14; var1 < 21; var1++) {
                        u_aimage_b_g[var1] = null;
                    }
                    break;
                case 22:
                    UCls_b.um_a_78("/5");
                    break;
                case 23:
                    um_a_67(51, true);
                    break;
                case 24:
                    um_a_67(50, true);
                    break;
                case 25:
                    um_a_67(41, true);
                    break;
                case 26:
                    um_a_67(43, true);
                    break;
                case 27:
                    um_a_67(45, true);
                    break;
                case 28:
                    um_a_67(44, true);
                    break;
                case 29:
                    um_a_67(48, true);
                    break;
                case 30:
                    um_a_67(42, true);
                    break;
                case 31:
                    um_a_67(46, true);
                case 32:
                case 33:
                default:
                    break;
                case 34:
                    um_z_227(0);
                    um_a_67(57, false);
                    UCls_b.um_a_34();
                    if (Runtime.getRuntime().freeMemory() < 500000L) {
                        System.gc();
                    }

                    return true;
            }
        }

        u_i_ac_g++;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        return false;
    }

    private static boolean um_b_142(boolean param0) throws Exception { int var0 = param0 ? 1 : 0;
        if (u_z_u) {
            switch (((var0) != 0) ? u_i_ac_g : u_i_ac_g + 21) {
                case 21:
                    if (u_aoa_a[51] != null) {
                        u_aoa_a[51].um_b_126();
                        var0 = 51;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[50] != null) {
                        u_aoa_a[50].um_b_126();
                        var0 = 50;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[41] != null) {
                        u_aoa_a[41].um_b_126();
                        var0 = 41;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[43] != null) {
                        u_aoa_a[43].um_b_126();
                        var0 = 43;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[45] != null) {
                        u_aoa_a[45].um_b_126();
                        var0 = 45;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[44] != null) {
                        u_aoa_a[44].um_b_126();
                        var0 = 44;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[42] != null) {
                        u_aoa_a[42].um_b_126();
                        var0 = 42;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[48] != null) {
                        u_aoa_a[48].um_b_126();
                        var0 = 48;
                        u_aoa_a[var0] = null;
                    }

                    if (u_aoa_a[46] != null) {
                        u_aoa_a[46].um_b_126();
                        var0 = 46;
                        u_aoa_a[var0] = null;
                    }
                    break;
                case 22:
                    UCls_b.um_a_78("/5");
                    break;
                case 23:
                    UCls_b.um_a_34();
                    break;
                case 24:
                    UCls_b.um_a_78("/4");
                    break;
                case 25:
                    u_aimage_b_g[14] = UCls_b.um_a_39(14);
                    break;
                case 26:
                    u_aimage_b_g[15] = UCls_b.um_a_39(15);
                    break;
                case 27:
                    u_aimage_b_g[16] = UCls_b.um_a_39(16);
                    break;
                case 28:
                    u_aimage_b_g[17] = UCls_b.um_a_39(17);
                    break;
                case 29:
                    u_aimage_b_g[18] = UCls_b.um_a_39(18);
                    break;
                case 30:
                    u_aimage_b_g[19] = UCls_b.um_a_39(19);
                    break;
                case 31:
                    UCls_b.um_a_34();
                    UCls_b.um_a_78("/5");
                    um_a_67(59, false);
                    if (Runtime.getRuntime().freeMemory() < 500000L) {
                        System.gc();
                    }

                    return true;
            }
        }

        u_i_ac_g++;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        return false;
    }

    private static boolean um_b_127() throws Exception {
        switch (u_i_ac_g) {
            case 1:
                if (u_z_B) {
                    try {
                        RecordStore store = null;
                        if ((store = RecordStore.openRecordStore(u_str_e_g, true)).getNumRecords() > 0) {
                            u_i_cn = (u_ab_j_g = store.getRecord(1))[0];
                            u_z_I = u_ab_j_g[1] == 1;
                            u_z_J = u_ab_j_g[2] == 1;
                            u_z_K = u_ab_j_g[3] == 1;
                            u_az_c[0] = u_ab_j_g[4] == 1;
                            u_az_c[1] = u_ab_j_g[5] == 1;
                            u_az_c[2] = u_ab_j_g[6] == 1;
                            u_z_i_g = u_ab_j_g[7] == 1;
                            u_az_d[0] = u_ab_j_g[8] == 1;
                            u_az_d[1] = u_ab_j_g[9] == 1;
                            u_az_d[2] = u_ab_j_g[10] == 1;
                            u_az_d[3] = u_ab_j_g[11] == 1;
                            u_az_e[0] = u_ab_j_g[12] == 1;
                            u_az_e[1] = u_ab_j_g[13] == 1;
                            u_az_e[2] = u_ab_j_g[14] == 1;
                            u_az_e[3] = u_ab_j_g[15] == 1;
                            u_az_f[0] = u_ab_j_g[16] == 1;
                            u_az_f[1] = u_ab_j_g[17] == 1;
                            u_az_f[2] = u_ab_j_g[18] == 1;
                            u_az_f[3] = u_ab_j_g[19] == 1;

                            for (int var1 = 0; var1 < 6; var1++) {
                                u_ai_ax[var1] = um_a_113(u_ab_j_g, u_i_bn);
                                u_i_bn += 4;
                            }

                            for (int var2 = 0; var2 < 6; var2++) {
                                u_ai_aC[var2] = um_a_113(u_ab_j_g, u_i_bn);
                                u_i_bn += 4;
                            }

                            for (int var3 = 0; var3 < 6; var3++) {
                                u_ai_aE[var3] = um_a_113(u_ab_j_g, u_i_bn);
                                u_i_bn += 4;
                            }

                            for (int var4 = 0; var4 < 6; var4++) {
                                u_ai_aF[var4] = um_a_113(u_ab_j_g, u_i_bn);
                                u_i_bn += 4;
                            }

                            for (int var5 = 0; var5 < 6; var5++) {
                                u_ai_aG[var5] = um_a_113(u_ab_j_g, u_i_bn);
                                u_i_bn += 4;
                            }

                            u_z_r = u_ab_j_g[140] == 1;
                            u_i_bn = 20;
                        }

                        store.closeRecordStore();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    u_z_B = false;
                }

                UCls_b.um_a_78("/3");
                UCls_b.um_c_147(0);
                UCls_b.um_a_34();
                break;
            case 2:
                u_ai_am = new int[6];
                break;
            case 3:
                u_ai_z = new int[u_i_D_g];
                UCls_b.um_a_78("/6");
                u_i_ad_g = 0;
                break;
            case 4:
                if (u_i_ad_g < u_i_D_g) {
                    int var7 = u_i_ad_g;
                    UCls_b.um_a_40(u_aai_b_g[var7][0]);
                    u_ai_z[var7] = UCls_b.um_a_33();
                    UCls_b.um_b_130(13);
                    var7 = UCls_b.um_a_33();
                    UCls_b.um_b_130(var7 * 2 + 11);

                    for (int var8 = 0; var8 < 6; var8++) {
                        UCls_b.um_b_130(UCls_b.um_a_33() * 3);
                    }

                    UCls_b.um_a_33();
                    int var9 = UCls_b.um_a_33();

                    for (int var10 = 0; var10 < var9; var10++) {
                        UCls_b.um_a_33();
                    }

                    u_i_ac_g--;
                    u_i_ad_g++;
                } else {
                    UCls_b.um_a_34();
                }
                break;
            case 5:
                UCls_b.um_a_78("/4");
                break;
            case 6:
                if (u_i_J_g == 17) {
                    u_oa_b = new UCls_a();
                    (u_oa_b = um_a_69(1, true, 0, -1)).um_a_40(0);
                }
            case 7:
            case 18:
            case 19:
            case 20:
                break;
            case 8:
            default:
                if (u_i_J_g == 59) {
                    return true;
                }
                break;
            case 9:
                UCls_b.um_a_78("/5");
                break;
            case 10:
                if (u_i_ad_g < u_i_D_g) {
                    u_i_ac_g--;
                    u_i_ad_g++;
                } else {
                    u_i_ad_g = 0;
                }
                break;
            case 11:
                if (u_i_ad_g < u_i_D_g) {
                    um_a_67(u_aai_b_g[u_i_ad_g][2], false);
                    u_i_ad_g++;
                    u_i_ac_g--;
                } else if (u_i_ad_g == u_i_D_g) {
                    um_a_67(59, false);
                    u_i_ad_g++;
                    u_i_ac_g--;
                } else {
                    u_i_ad_g = 0;
                }
                break;
            case 12:
                um_a_67(36, true);
                um_a_67(60, true);
                um_a_67(58, false);
                break;
            case 13:
                um_a_67(34, true);
                um_a_67(38, true);
                if (InGamePromotion.isAvailable() && u_z_r) {
                    um_a_67(52, true);
                }

                um_a_67(33, true);
                um_a_67(35, true);
                um_a_67(40, true);
                um_a_67(19, false);
                u_aoa_a[19].um_a_51(0, 5, 10, -1);
                um_a_67(37, true);
                break;
            case 14:
                boolean var11 = false;
                Math.max(Math.max(0, u_i_D_g), u_i_C_g);
                break;
            case 15:
                u_aaab_a = new byte[u_i_B_g][][];
                u_aaai_a = new int[u_i_B_g][][];
                UCls_b.um_a_78("/2");

                for (int var12 = 0; var12 < u_i_B_g; var12++) {
                    UCls_b.um_a_40(u_aai_a_g[var12][0]);
                    int var13 = UCls_b.um_a_33();
                    u_aaab_a[var12] = new byte[var13][32];
                    u_aaai_a[var12] = new int[var13][10];

                    for (int var14 = 0; var14 < var13; var14++) {
                        u_aaai_a[var12][var14][0] = UCls_b.um_a_33();
                        u_aaai_a[var12][var14][6] = UCls_b.um_b_125();
                        u_aaai_a[var12][var14][7] = UCls_b.um_b_125();
                        u_aaai_a[var12][var14][8] = UCls_b.um_b_125();
                        u_aaai_a[var12][var14][1] = UCls_b.um_a_33();
                        u_aaai_a[var12][var14][9] = UCls_b.um_a_33();
                        u_aaai_a[var12][var14][2] = UCls_b.um_a_33();
                        u_aaai_a[var12][var14][3] = UCls_b.um_b_125();
                        u_aaai_a[var12][var14][4] = UCls_b.um_a_33();
                        u_aaai_a[var12][var14][5] = UCls_b.um_a_33();
                        UCls_b.um_a_114(u_aaab_a[var12][var14], 0, 32);
                        int var15 = UCls_b.um_a_33();
                        UCls_b.um_b_130(var15 * 5);
                        UCls_b.um_b_130(UCls_b.um_b_125() << 1);
                        if (u_aaai_a[var12][var14][0] == 3) {
                            u_aaai_a[var12][var14][6] = u_aaai_a[var12][var14][6] * 1000;
                            u_aaai_a[var12][var14][7] = u_aaai_a[var12][var14][7] * 1000;
                            u_aaai_a[var12][var14][8] = u_aaai_a[var12][var14][8] * 1000;
                        }
                    }
                }

                UCls_b.um_a_34();
                break;
            case 16:
                UCls_b.um_a_78("/7");
                UCls_b.um_d_160(0);
                UCls_b.um_d_160(6);
                UCls_b.um_a_34();
                break;
            case 17:
                UCls_b.um_b_134(0, 0);
                um_A_1();
                break;
            case 21:
                um_z_227(0);
                u_i_ac_g++;
                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }

                return true;
        }

        u_i_ac_g++;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        return false;
    }

    private static void um_k_193() {
        u_graphics_b = null;
        u_image_a_g = null;

        for (int var0 = 0; var0 < 69; var0++) {
            if (u_aoa_a[var0] != null) {
                u_aoa_a[var0].um_b_126();
            }

            int var1 = var0;
            u_aoa_a[var1] = null;
        }

        for (int var2 = 14; var2 < 21; var2++) {
            u_aimage_b_g[var2] = null;
        }

        u_image_e_g = null;
        u_image_d_g = null;
        UCls_b.um_f_174(0);
        UCls_b.um_i_190(0);
        UCls_b.um_e_167(0);
        UCls_b.um_e_167(6);
        u_aaab_a = null;
        u_ai_z = null;
        UCls_b.um_b_126();
        u_str_c_g = null;
    }

    private static boolean um_c_145() throws Exception {
        switch (u_i_ac_g) {
            case 1:
                UCls_b.um_a_78("/5");
                u_az_b_g = new boolean[69];
                UCls_b.um_a_78("/3");
                UCls_b.um_c_147(1);
                break;
            case 2:
                UCls_b.um_a_78("/7");
                UCls_b.um_d_160(u_i_bZ = u_ai_Y[u_i_bY % u_ai_Y.length]);
                UCls_b.um_d_160(6);
                UCls_b.um_d_160(7);
                UCls_b.um_d_160(8);
                UCls_b.um_d_160(12);
                UCls_b.um_d_160(5);
                UCls_b.um_d_160(15);
                UCls_b.um_d_160(10);
                UCls_b.um_d_160(17);
                UCls_b.um_d_160(13);
                UCls_b.um_d_160(14);
                UCls_b.um_d_160(11);
                UCls_b.um_d_160(9);
                UCls_b.um_b_134(u_i_bZ, 0);
                u_ai_J = new int[15];
                u_ai_h_g = new int[16];
                u_ai_i_g = new int[16];
                u_ai_j = new int[16];
                u_ai_k = new int[15];
                u_ai_l = new int[15];
                u_ai_m = new int[15];
                u_ai_K = new int[16];
                u_ai_L = new int[15];
                u_ai_M = new int[16];
                u_ai_N = new int[16];
                u_as_f = new short[15];
                u_aaod_a = new UCls_d[15][10];
                u_as_g = new short[15];
                u_aaod_b = new UCls_d[15][10];
                u_ai_O = new int[16];
                u_ai_P = new int[16];
                u_ai_Q = new int[16];
                break;
            case 3:
                int var0 = 0;
                var0 = u_i_bY;

                try {
                    UCls_b.um_a_78("/2");
                    UCls_b.um_a_40(var0);
                    int var1 = UCls_b.um_a_33();
                    int var2 = 0;

                    for (int var3 = 0; var3 < var1; var3++) {
                        UCls_b.um_b_130(7);
                        if (var3 == 0) {
                            var2 = UCls_b.um_a_33();
                        } else {
                            UCls_b.um_a_33();
                        }

                        UCls_b.um_b_130(38);
                        int var4 = UCls_b.um_a_33();
                        UCls_b.um_b_130(var4 * 5);
                        var0 = UCls_b.um_b_125();
                        if (var3 == 0) {
                            u_as_c_g = new short[var0];
                            u_as_b_g = new short[var0];

                            for (int var5 = 0; var5 < var0; var5++) {
                                short var6 = (short)UCls_b.um_b_125();
                                u_as_c_g[var5] = var6;
                                u_as_b_g[var5] = 0;
                            }
                        } else {
                            UCls_b.um_b_130(var0 << 1);
                        }
                    }

                    (u_ai_C = new int[7])[0] = UCls_b.um_a_33();
                    u_ai_C[1] = UCls_b.um_a_33();
                    u_i_an_g = 0 + UCls_b.um_a_33();
                    u_i_ao_g = 0 + UCls_b.um_a_33();
                    u_i_aq_g = UCls_b.um_a_33();
                    u_i_ar_g = UCls_b.um_a_33();
                    u_i_at_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    u_i_au_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_av_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aw_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_ax_g = UCls_b.um_b_125();
                    u_ai_C[2] = UCls_b.um_a_33();
                    u_ai_C[3] = UCls_b.um_a_33();
                    u_ai_C[4] = UCls_b.um_b_125();
                    u_ai_C[5] = UCls_b.um_b_125();
                    u_ai_C[6] = UCls_b.um_b_125();
                    u_i_ay_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_az_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    u_i_j_g = UCls_b.um_b_125();
                    u_i_k_g = UCls_b.um_b_125();
                    u_i_aA_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aB_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    byte var7;
                    u_b_b_g = (byte)(((var7 = (byte)UCls_b.um_a_33()) & 112) >> 4);
                    u_i_aE = (byte)(var7 & 15);
                    u_i_l_g = (u_i_j_g << 1) / u_b_b_g;
                    u_i_aD = 0;

                    for (int var8 = 0; var8 < u_b_b_g; var8++) {
                        if ((u_i_aE >> var8 & 1) == 1) {
                            u_i_aD++;
                        }
                    }

                    u_i_aC_g = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    UCls_b.um_a_33();
                    if ((u_i_aF = UCls_b.um_a_33()) == 255) {
                        u_i_aF = -1;
                    }

                    u_i_aS = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aT = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aU = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aV = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aW = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aZ = UCls_b.um_b_125();
                    u_i_aY = UCls_b.um_b_125();
                    u_i_aX = UCls_b.um_b_125();
                    u_i_ba = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_bb = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                    u_i_aN = UCls_b.um_b_125();
                    u_i_aO = UCls_b.um_a_33();
                    u_i_aP = UCls_b.um_a_33();
                    u_i_aQ = UCls_b.um_a_33();
                    if ((u_i_aR = UCls_b.um_a_33()) != 0) {
                        u_ai_R = new int[u_i_aR];
                        u_as_h = new short[u_i_aR];
                        u_as_i = new short[u_i_aR];

                        for (int var9 = 0; var9 < u_i_aR; var9++) {
                            u_ai_R[var9] = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                            u_as_h[var9] = (short)UCls_b.um_b_125();
                            u_as_i[var9] = (short)UCls_b.um_b_125();
                        }
                    } else {
                        u_ai_R = null;
                        u_as_h = null;
                        u_as_i = null;
                    }

                    int var10;
                    if ((var10 = UCls_b.um_b_125()) > 0) {
                        u_ai_d_g = new int[var10];
                        u_ai_e_g = new int[var10];
                        u_aas_b = new short[var10][];
                        u_aas_d = new short[var10][];

                        for (int var11 = 0; var11 < var10; var11++) {
                            var0 = (var0 = UCls_b.um_a_33()) == 255 ? -1 : var0;
                            int var12;
                            var12 = (var12 = UCls_b.um_a_33()) == 255 ? -1 : var12;
                            int var13;
                            var13 = (var13 = UCls_b.um_a_33()) == 255 ? -1 : var13;
                            int var14;
                            var14 = (var14 = UCls_b.um_a_33()) == 255 ? -1 : var14;
                            if (var0 >= 0 && var12 >= 0) {
                                u_aas_b[var11] = new short[2];
                                u_aas_b[var11][0] = (short)var0;
                                u_aas_b[var11][1] = (short)var12;
                            }

                            if (var13 >= 0 && var14 >= 0) {
                                u_aas_d[var11] = new short[3];
                                u_aas_d[var11][0] = (short)var13;
                                u_aas_d[var11][1] = (short)var14;
                                u_aas_d[var11][2] = 0;
                            }

                            u_ai_d_g[var11] = UCls_b.um_b_125();
                            u_ai_e_g[var11] = UCls_b.um_b_125();
                        }
                    }

                    if ((u_i_aH = UCls_b.um_b_125()) > 0) {
                        u_ab_h_g = new byte[u_i_aH];
                        u_aaas_a = new short[u_i_aH][][];
                        u_aas_a = new short[u_i_aH][];

                        for (int var15 = 0; var15 < u_i_aH; var15++) {
                            int var16;
                            if ((var16 = UCls_b.um_a_33()) > 0) {
                                u_aas_a[var15] = new short[var16 << 1];

                                for (int var17 = 0; var17 < u_aas_a[var15].length; var17++) {
                                    u_aas_a[var15][var17] = (short)UCls_b.um_b_125();
                                }
                            }

                            u_ab_h_g[var15] = (byte)UCls_b.um_a_33();
                            u_aaas_a[var15] = new short[u_ab_h_g[var15]][];

                            for (int var18 = 0; var18 < u_ab_h_g[var15]; var18++) {
                                byte var19;
                                if ((var19 = (byte)UCls_b.um_a_33()) == 0) {
                                    u_aaas_a[var15][var18] = new short[4];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_a_33();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_a_33();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_a_33();
                                } else if (var19 == 1) {
                                    u_aaas_a[var15][var18] = new short[5];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_125();
                                } else if (var19 == 2) {
                                    u_aaas_a[var15][var18] = new short[7];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][5] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][6] = (short)UCls_b.um_b_125();
                                } else if (var19 == 3) {
                                    u_aaas_a[var15][var18] = new short[5];
                                    u_aaas_a[var15][var18][0] = var19;
                                    u_aaas_a[var15][var18][1] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][2] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][3] = (short)UCls_b.um_b_125();
                                    u_aaas_a[var15][var18][4] = (short)UCls_b.um_b_125();
                                }
                            }
                        }
                    }

                    if ((u_i_aI = UCls_b.um_b_125()) > 0) {
                        u_ai_E = new int[u_i_aI];
                        u_ab_i_g = new byte[u_i_aI];
                        u_aai_c = new int[u_i_aI][2];

                        for (int var20 = 0; var20 < u_i_aI; var20++) {
                            u_ai_E[var20] = UCls_b.um_b_125();
                            u_ab_i_g[var20] = (byte)UCls_b.um_a_33();

                            for (int var21 = 0; var21 < 2; var21++) {
                                u_aai_c[var20][var21] = 0xFF000000 | UCls_b.um_a_33() << 16 | (UCls_b.um_a_33() & 0xFF) << 8 | UCls_b.um_a_33() & 0xFF;
                            }
                        }
                    }

                    if ((u_i_aL = UCls_b.um_b_125()) > 0) {
                        u_ab_c_g = new byte[u_i_aL];
                        u_as_a_g = new short[u_i_aL];

                        for (int var22 = 0; var22 < u_i_aL; var22++) {
                            u_ab_c_g[var22] = (byte)UCls_b.um_a_33();
                            u_as_a_g[var22] = (short)UCls_b.um_b_125();
                        }
                    }

                    UCls_d.u_aai_a_d = new int[6][];

                    for (int var23 = 0; var23 < 6; var23++) {
                        UCls_d.u_aai_a_d[var23] = new int[2];
                    }

                    UCls_b.um_a_33();

                    for (int var24 = 0; var24 < var2; var24++) {
                        UCls_b.um_b_130((u_i_m_g = UCls_b.um_b_125()) * 5);
                    }

                    u_ai_b_g = new int[u_i_m_g = UCls_b.um_b_125()];
                    u_ai_c_g = new int[u_i_m_g];
                    u_ab_b_g = new byte[u_i_m_g];

                    for (int var25 = 0; var25 < u_i_m_g; var25++) {
                        int var26;
                        if ((var26 = (var0 = UCls_b.um_b_125()) >> 11 & 31) > 15) {
                            var26 -= 32;
                        }

                        u_ai_b_g[var25] = (var26 << 11) / 360 * 3 / 2;
                        if ((var26 = var0 >> 6 & 31) > 15) {
                            var26 -= 32;
                        }

                        u_ai_c_g[var25] = (var26 << 11) / 360;
                        var26 = var0 & 63;
                        u_ab_b_g[var25] = (byte)var26;
                    }

                    u_i_aJ = 0;
                    u_i_aK = 0;
                    int[] ints = new int[u_i_m_g];
                    int[] ints2 = new int[u_i_m_g];
                    int[] ints3 = new int[u_i_m_g];
                    int[] ints4 = new int[u_i_m_g];
                    int[] ints5 = new int[u_i_m_g];
                    int[] ints6 = new int[u_i_m_g];

                    for (int var33 = 0; var33 < u_i_m_g; var33++) {
                        short var34 = (short)UCls_b.um_b_125();
                        if (u_as_c_g[var33] == 0) {
                            u_as_c_g[var33] = var34;
                        }

                        if ((u_as_c_g[var33] & '\uf000') == 4096) {
                            ints[u_i_aJ] = 0;
                            ints2[u_i_aJ] = var33;
                            ints3[u_i_aJ] = u_as_c_g[var33] & 2047;
                            u_i_aJ++;
                        }

                        if ((u_as_c_g[var33] & '\uf000') == 16384) {
                            int var35 = u_ab_c_g[u_as_c_g[var33] & 2047] & 255;
                            if (u_aas_b[var35][1] == 3) {
                                ints4[u_i_aK] = 0;
                                ints5[u_i_aK] = var33;
                                ints6[u_i_aK] = u_as_c_g[var33] & 2047;
                                u_i_aK++;
                            }
                        }
                    }

                    u_ai_f_g = new int[u_i_aJ];
                    u_ai_F = new int[u_i_aJ];
                    u_ai_G = new int[u_i_aJ];

                    for (int var36 = 0; var36 < u_i_aJ; var36++) {
                        u_ai_f_g[var36] = ints[var36];
                        u_ai_F[var36] = ints2[var36];
                        u_ai_G[var36] = ints3[var36];
                    }

                    u_ai_g_g = new int[u_i_aK];
                    u_ai_H = new int[u_i_aK];
                    u_ai_I = new int[u_i_aK];

                    for (int var37 = 0; var37 < u_i_aK; var37++) {
                        u_ai_g_g[var37] = ints4[var37];
                        u_ai_H[var37] = ints5[var37];
                        u_ai_I[var37] = ints6[var37];
                    }

                    u_ab_d_g = new byte[u_i_m_g];

                    for (int var38 = 0; var38 < u_i_m_g; var38++) {
                        u_ab_d_g[var38] = (byte)UCls_b.um_a_33();
                    }

                    int var39;
                    u_i_o_g = var39 = var10 + 16;
                    var39 += 14;
                    u_aaimage_a_g = new Image[var39][];
                    u_aab_a_g = new byte[var39][];
                    (u_ai_S = new int[4])[0] = 426;
                    u_ai_S[1] = 426;
                    u_ai_S[2] = 406;
                    u_ai_S[3] = 396;
                    (u_ai_T = new int[4])[0] = 200;
                    u_ai_T[1] = 200;
                    u_ai_T[2] = 120;
                    u_ai_T[3] = 115;
                    (u_ai_U = new int[4])[0] = 0;
                    u_ai_U[1] = 0;
                    u_ai_U[2] = 10;
                    u_ai_U[3] = 20;
                    UCls_b.um_a_34();
                } catch (Exception e) {
                }
                break;
            case 4:
                UCls_b.um_a_78("/4");
                u_oa_c = um_a_69(u_ai_C[1], true, 0, -1);
                if (u_ai_C[1] == 3 || u_ai_C[1] == 6) {
                    u_oa_d = um_a_69(20, true, 0, -1);
                }

                u_ai_D = new int[1024];
                u_aimage_a_g = new Image[2];
                u_aaimage_b = new Image[2][128];
                u_i_ad_g = 0;
                break;
            case 5:
                u_aimage_a_g[u_i_ad_g] = UCls_b.um_a_39(u_ai_C[2 + u_i_ad_g]);
                u_i_ad_g++;
                u_i_ad_g = 0;
                break;
            case 6:
                u_j_i = System.currentTimeMillis();
                int var41 = u_i_ad_g;
                um_a_103(u_aimage_a_g[var41], u_ai_D, 0, 64, 0, 0, 64, 16);
                u_aimage_a_g[var41] = null;
                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }

                Image[] images = u_aaimage_b[var41];
                int var43 = u_ai_C[5];
                int var44 = u_ai_C[6];
                int var45 = u_ai_C[4];
                int var46 = var44;
                int var47 = var43;
                int var48 = u_i_av_g;
                int var49 = u_i_au_g;
                short var50 = 1040;
                byte var51 = 22;
                Image[] images2 = images;
                int[] ints7 = u_ai_D;
                boolean var54 = false;
                int var55 = 0;

                for (byte var56 = 22; var56 <= 1040; var56 += 8) {
                    int var57 = 0;
                    int var58 = 0;
                    if (var56 >= var46) {
                        var57 = (var56 - var46 << 8) / (1040 - var46);
                        var58 = var49;
                    } else if (var56 <= var47) {
                        var57 = (var56 - var47 << 8) / (22 - var47);
                        var58 = var48;
                    }

                    int var59;
                    int var60 = (var59 = 256000 / var56) * 15 / var45 % 16;
                    int var61 = var57;
                    var59 = var58;
                    int var62 = 2;
                    int var63 = var60;
                    byte var64 = var56;
                    int[] ints8 = u_ai_A;
                    int[] ints9 = ints7;
                    int var67 = '耀' / var64;

                    for (int var68 = 0; var68 < 2; var68++) {
                        var62 = var63 + var68;

                        while (var62 >= 16) {
                            var62 -= 16;
                        }

                        var62 = var62 * 64 << 8;
                        var57 = var68 * var64;

                        for (int var69 = 0; var69 < var64 >> 1; var69++) {
                            int var70 = ints9[var62 >> 8];
                            if (((var62 >> 8) + 1) % 64 != 0) {
                                int var71;
                                var70 = um_a_47(var71 = ints9[(var62 >> 8) + 1], var70, var62 & 0xFF);
                            }

                            var70 = um_a_47(var59, var70, var61);
                            ints8[var57 + var69] = var70;
                            ints8[var57 + (var64 - var69 - 1)] = var70;
                            var62 += var67;
                        }
                    }

                    images2[var55++] = Image.createRGBImage(u_ai_A, var56, 2, false);
                }

                u_j_i = System.currentTimeMillis() - u_j_i;
                break;
            case 7:
                u_as_e_g = new short[128];

                for (int var72 = 0; var72 < 128; var72++) {
                    if (u_aaimage_b[0][var72] != null) {
                        u_as_e_g[var72] = (short)(u_aaimage_b[0][var72].getWidth() / u_b_b_g);
                    }
                }

                u_ai_C = null;
                u_ai_D = null;
                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }
                break;
            case 8:
                UCls_b.um_a_34();
                break;
            case 9:
                um_a_105(false);
                break;
            case 10:
                byte var73 = 53;
                u_az_b_g[var73] = true;
                var73 = 54;
                u_az_b_g[var73] = true;
                var73 = 56;
                u_az_b_g[var73] = true;
                break;
            case 11:
                byte var74 = 55;
                u_az_b_g[var74] = true;
                var74 = 36;
                u_az_b_g[var74] = true;
                var74 = 58;
                u_az_b_g[var74] = true;
                var74 = 19;
                u_az_b_g[var74] = true;
                var74 = 21;
                u_az_b_g[var74] = true;
                var74 = 24;
                u_az_b_g[var74] = true;
                var74 = 20;
                u_az_b_g[var74] = true;
                var74 = 32;
                u_az_b_g[var74] = true;
                var74 = 61;
                u_az_b_g[var74] = true;
                var74 = 62;
                u_az_b_g[var74] = true;
                var74 = 63;
                u_az_b_g[var74] = true;
                var74 = 64;
                u_az_b_g[var74] = true;
                var74 = 65;
                u_az_b_g[var74] = true;
                var74 = 66;
                u_az_b_g[var74] = true;
                var74 = 67;
                u_az_b_g[var74] = true;
                var74 = 68;
                u_az_b_g[var74] = true;
                break;
            case 12:
                u_od_a_g = new UCls_d(0);
                if (u_i_b_g != 1 && u_i_b_g != 0) {
                    u_i_bT = 1;
                }

                if (u_i_bT < 0 || u_i_bT > 2) {
                    u_i_bT = 1;
                }

                int var75 = u_i_bc = um_a_62(u_aai_b_g[u_ab_g_g[0]][0], u_od_a_g);
                u_az_b_g[var75] = true;
                byte var76 = 2;
                u_az_b_g[var76] = true;
                var76 = 3;
                u_az_b_g[var76] = true;
                var76 = 4;
                u_az_b_g[var76] = true;
                var76 = 5;
                u_az_b_g[var76] = true;
                var76 = 6;
                u_az_b_g[var76] = true;
                var76 = 7;
                u_az_b_g[var76] = true;
                u_aod_b = new UCls_d[2];

                for (int var77 = 0; var77 < 2; var77++) {
                    u_aod_b[var77] = new UCls_d(4);
                }

                if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
                    (u_od_c = new UCls_d(1)).um_a_74(u_od_a_g);
                    u_od_c.u_as_a_d[9] = (short)(u_od_c.u_as_a_d[9] / 2);
                    (u_od_b_g = new UCls_d(1)).um_a_74(u_od_a_g);
                    u_od_b_g.u_as_a_d[9] = (short)(u_od_b_g.u_as_a_d[9] / 2);
                }

                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }

                var76 = 0;
                u_az_b_g[var76] = true;
                u_i_ad_g = 0;
                u_j_j = System.currentTimeMillis();
                UCls_b.um_a_78("/5");
                break;
            case 13:
                while (u_i_ad_g < 69 && !u_az_b_g[u_i_ad_g]) {
                    u_i_ad_g++;
                }

                if (u_i_ad_g < 69) {
                    if (u_i_ad_g != 53 && u_i_ad_g != 54 && u_i_ad_g != 36) {
                        um_a_67(u_i_ad_g, false);
                    } else {
                        um_a_67(u_i_ad_g, true);
                        u_aoa_a[u_i_ad_g].um_a_34();
                    }

                    u_i_ad_g++;
                    u_i_ac_g--;
                } else {
                    u_i_ad_g = 0;
                    UCls_b.um_a_34();
                }
                break;
            case 14:
                u_aoa_a[61].um_a_51(0, 0, -1, -1);
                switch (u_i_w_g) {
                    case 2:
                        u_aoa_a[62].um_a_51(0, 0, -1, -1);
                        break;
                    case 3:
                        u_aoa_a[63].um_a_51(0, 0, -1, -1);
                        break;
                    case 4:
                        u_aoa_a[64].um_a_51(0, 0, -1, -1);
                        break;
                    case 5:
                        u_aoa_a[65].um_a_51(0, 0, -1, -1);
                }

                u_aoa_a[66].um_a_51(0, 0, -1, -1);
                u_aoa_a[68].um_a_51(0, 0, -1, -1);
                um_b_137(u_i_o_g + 9, 67, 0, -1, -1, 5);
                um_b_137(u_i_o_g + 10, 67, 1, -1, -1, 5);
                um_b_137(u_i_o_g + 11, 67, 2, -1, -1, 5);
                um_b_137(u_i_o_g + 12, 20, 23, -1, -1, 5);
                um_b_137(u_i_o_g + 13, 20, 13, -1, -1, 5);
                u_aoa_a[67].um_a_34();
                u_j_j = System.currentTimeMillis() - u_j_j;
                break;
            case 15:
                u_aoa_a[24].um_a_51(0, 1, 1, -1);
                u_aoa_a[55].um_a_51(0, 0, 5, -1);
                if (u_i_b_g == 5) {
                    u_aoa_a[55].um_a_51(0, 6, 9, -1);
                }

                u_aoa_a[55].um_a_51(0, 19, 19, -1);
                u_aoa_a[56].um_a_51(0, 0, -1, -1);
                u_aoa_a[56].um_a_34();
                break;
            case 16:
                u_oa_a_g = u_aoa_a[55];
                UCls_d.u_oa_a = u_aoa_a[u_i_bc];
                break;
            case 17:
                switch (u_i_bo) {
                    case 0:
                        u_aoa_a[19].um_a_51(0, 3, 3, -1);
                        u_aoa_a[19].um_a_51(0, 2, 2, -1);
                        break;
                    case 1:
                        u_aoa_a[19].um_a_51(0, 5, 10, -1);
                        break;
                    case 2:
                        u_aoa_a[19].um_a_51(0, 15, 15, -1);
                        u_j_k = System.currentTimeMillis();
                        break;
                    case 3:
                        um_b_137(u_i_o_g, 20, 7, -1, -1, 5);
                        break;
                    case 4:
                        um_b_137(u_i_o_g + 2, 20, 8, -1, -1, 5);
                        break;
                    case 5:
                        um_b_137(u_i_o_g + 4, 20, 19, -1, -1, 5);
                        break;
                    case 6:
                        um_b_137(u_i_o_g + 3, 20, 10, -1, -1, 5);
                        break;
                    case 7:
                        um_b_137(u_i_o_g + 6, 32, 0, -1, -1, 5);
                        um_b_137(u_i_o_g + 5, 32, 1, -1, -1, 5);
                        um_b_137(u_i_o_g + 7, 20, 12, -1, -1, 5);
                        break;
                    case 8:
                        u_aoa_a[32].um_a_34();
                        break;
                    case 9:
                        um_a_105(true);
                        break;
                    case 10:
                        u_aoa_a[19].um_a_34();
                        break;
                    case 11:
                        if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
                            int var78 = u_aoa_a[u_i_bc].um_b_133(2, 0);
                            u_ai_n = new int[u_i_n_g];
                            int var79 = 0;
                            int var80 = 0;

                            while (var79 < u_i_n_g) {
                                if (var80 + 2 == u_i_bc) {
                                    var80++;
                                }

                                um_b_137(var80 + 10, var80 + 2, var78, -1, -1, 5);
                                u_ai_n[var79] = var80 + 10;
                                u_aoa_a[var80 + 2].um_a_34();
                                var80++;
                                var79++;
                            }

                            if (u_i_b_g != 1 || u_b_d_g == 0 && u_i_b_g == 1) {
                                for (int var81 = 0; var81 < 10; var81++) {
                                    var80 = UCls_b.um_b_133(0, 1000) % u_ai_n.length;
                                    var78 = UCls_b.um_b_133(0, 1000) % u_ai_n.length;
                                    if (var80 != var78) {
                                        int var82 = u_ai_n[var80];
                                        u_ai_n[var80] = u_ai_n[var78];
                                        u_ai_n[var78] = var82;
                                    }
                                }
                            } else {
                                for (int var83 = 0; var83 < u_ai_n.length; var83++) {
                                    u_ai_n[var83] = u_ai_aB[var83];
                                }
                            }
                        }

                        u_i_ad_g = 0;
                }

                if (++u_i_bo > 11) {
                    u_i_bo = 0;
                } else {
                    u_i_ac_g--;
                }

                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }
                break;
            case 18:
                u_j_k = System.currentTimeMillis() - u_j_k;
                break;
            case 19:
                u_aoa_a[u_i_bc].um_a_51(0, 0, -1, -1);
                u_aoa_a[u_i_bc].um_a_34();
                break;
            case 20:
                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }
                break;
            case 21:
                u_aod_a = new UCls_d[14];

                for (int var84 = 0; var84 < 14; var84++) {
                    u_aod_a[var84] = new UCls_d(6);
                }

                for (int var85 = 0; var85 < u_aod_a.length; var85++) {
                    u_aod_a[var85].u_z_a_d = false;
                }

                u_aoa_a[20].um_a_51(0, 1, 3, -1);
                u_aoa_a[20].um_a_51(0, 11, 12, -1);
                u_aoa_a[20].um_a_51(0, 6, 6, -1);
                u_aoa_a[20].um_a_34();
                break;
            case 22:
                u_ai_B = new int[1];
                um_v_216();
                break;
            case 23:
                u_az_b_g = null;
                if (Runtime.getRuntime().freeMemory() < 500000L) {
                    System.gc();
                }

                return true;
        }

        u_i_ac_g++;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        return false;
    }

    private static void um_l_196() {
        u_ai_C = null;
        u_i_bx = 0;
        UCls_b.um_f_174(0);
        UCls_b.um_i_190(0);
        UCls_b.um_e_167(u_i_bZ);
        UCls_b.um_e_167(5);
        UCls_b.um_e_167(6);
        UCls_b.um_e_167(7);
        UCls_b.um_e_167(8);
        UCls_b.um_e_167(12);
        UCls_b.um_e_167(15);
        UCls_b.um_e_167(10);
        UCls_b.um_e_167(17);
        UCls_b.um_e_167(13);
        UCls_b.um_e_167(14);
        UCls_b.um_e_167(11);
        UCls_b.um_e_167(9);
        u_ai_J = null;
        u_ai_h_g = null;
        u_ai_i_g = null;
        u_ai_j = null;
        u_ai_k = null;
        u_ai_l = null;
        u_ai_m = null;
        u_ai_K = null;
        u_ai_L = null;
        u_ai_M = null;
        u_ai_N = null;
        u_as_f = null;
        u_as_g = null;
        if (u_aaod_a != null) {
            for (int var0 = 0; var0 < u_aaod_a.length; var0++) {
                u_aaod_a[var0] = null;
            }

            u_aaod_a = null;
        }

        if (u_aaod_b != null) {
            for (int var1 = 0; var1 < u_aaod_b.length; var1++) {
                u_aaod_b[var1] = null;
            }

            u_aaod_b = null;
        }

        u_ai_O = null;
        u_ai_P = null;
        u_ai_Q = null;
        u_oa_c = null;
        u_oa_d = null;
        u_ai_b_g = null;
        u_ai_c_g = null;
        u_ab_b_g = null;
        u_ai_R = null;
        u_as_h = null;
        u_as_i = null;
        u_ai_d_g = null;
        u_ai_e_g = null;
        u_as_e_g = null;
        if (u_aas_b != null) {
            for (int var2 = 0; var2 < u_aas_b.length; var2++) {
                u_aas_b[var2] = null;
            }

            u_aas_b = null;
        }

        if (u_aas_d != null) {
            for (int var3 = 0; var3 < u_aas_d.length; var3++) {
                u_aas_d[var3] = null;
            }

            u_aas_d = null;
        }

        if (u_aod_a != null) {
            for (int var4 = 0; var4 < u_aod_a.length; var4++) {
                if (u_aod_a[var4] != null) {
                    u_aod_a[var4].um_f_172();
                    u_aod_a[var4] = null;
                }
            }

            u_aod_a = null;
        }

        u_ab_c_g = null;
        u_as_a_g = null;
        u_as_c_g = null;
        u_as_b_g = null;
        u_ab_d_g = null;
        if (u_aaimage_b != null) {
            for (int var5 = 0; var5 < u_aaimage_b.length; var5++) {
                if (u_aaimage_b[var5] != null) {
                    for (int var6 = 0; var6 < u_aaimage_b[var5].length; var6++) {
                        u_aaimage_b[var5][var6] = null;
                    }
                }

                u_aaimage_b[var5] = null;
            }

            u_aaimage_b = null;
        }

        u_ab_h_g = null;
        u_aas_a = null;
        if (u_aaas_a != null) {
            for (int var7 = 0; var7 < u_aaas_a.length; var7++) {
                if (u_aaas_a[var7] != null) {
                    for (int var8 = 0; var8 < u_aaas_a[var7].length; var8++) {
                        u_aaas_a[var7][var8] = null;
                    }

                    u_aaas_a[var7] = null;
                }
            }

            u_aaas_a = null;
        }

        u_ai_S = null;
        u_ai_T = null;
        u_ai_U = null;
        UCls_d.u_oa_a = null;
        u_oa_a_g = null;
        if (u_od_a_g != null) {
            u_od_a_g.um_f_172();
            u_od_a_g = null;
        }

        if (u_z_E) {
            if (u_od_c != null) {
                u_od_c.um_f_172();
                u_od_c = null;
            }

            if (u_od_b_g != null) {
                u_od_b_g.um_f_172();
                u_od_b_g = null;
            }
        }

        if (u_aod_b != null) {
            for (int var9 = 0; var9 < u_aod_b.length; var9++) {
                if (u_aod_b[var9] != null) {
                    u_aod_b[var9].um_f_172();
                    u_aod_b[var9] = null;
                }
            }

            u_aod_b = null;
        }

        if (UCls_d.u_aai_a_d != null) {
            for (int var10 = 0; var10 < UCls_d.u_aai_a_d.length; var10++) {
                UCls_d.u_aai_a_d[var10] = null;
            }

            UCls_d.u_aai_a_d = null;
        }

        u_ai_B = null;
        if (u_aab_a_g != null) {
            for (int var11 = 0; var11 < u_aab_a_g.length; var11++) {
                u_aab_a_g[var11] = null;
            }

            u_aab_a_g = null;
        }

        if (u_aaimage_a_g != null) {
            for (int var12 = 0; var12 < u_aaimage_a_g.length; var12++) {
                u_aaimage_a_g[var12] = null;
            }

            u_aaimage_a_g = null;
        }

        UCls_b.um_b_126();

        for (int var13 = 0; var13 < 69; var13++) {
            if (u_aoa_a[var13] != null) {
                u_aoa_a[var13].um_b_126();
            }

            int var14 = var13;
            u_aoa_a[var14] = null;
        }

        u_ai_E = null;
        u_ab_i_g = null;
        u_aai_c = null;
        UCls_d.u_aab_a_d = null;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }
    }

    private static boolean um_d_160() throws Exception {
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }

        switch (u_i_ac_g) {
            case 1:
                UCls_b.um_a_78("/3");
                UCls_b.um_c_147(0);
                UCls_b.um_a_34();
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                break;
            case 5:
                UCls_b.um_a_78("/4");
                break;
            case 9:
                UCls_b.um_a_78("/5");
                break;
            case 15:
                um_a_67(36, true);
                um_a_67(58, true);
                break;
            case 16:
                UCls_b.um_a_34();
                break;
            case 17:
                return true;
        }

        u_i_ac_g++;
        return false;
    }

    static void um_a_40(int var0) {
        u_i_bp = var0;
        um_c_147(var0);
    }

    private static void um_m_198() {
        u_i_bq = 0;
        um_c_150(0, 0);
    }

    private static void um_c_150(int var0, int var1) {
        u_graphics_a.translate(var0 - u_i_bs, var1 - u_i_bt);
        u_i_bs = var0;
        u_i_bt = var1;
    }

    private static void um_n_202() {
        um_b_136(0, 50, 240, 270);
    }

    private static void um_b_136(int var0, int var1, int var2, int var3) {
        u_graphics_a.setClip(var0 - u_i_bs, var1 - u_i_bt, var2, var3);
    }

    private static void um_d_162(int var0, int var1) {
        u_i_r_g = var1;
        um_f_174(0);
        u_i_r_g |= 2048;
        boolean var2 = false;
        u_i_bN = u_i_bM = UCls_b.um_a_37(0);
    }

    private static void um_o_202() {
        if (u_i_bx == 1) {
            u_z_C = false;
        }

        um_c_150(0, 0);
        um_b_136(0, 0, 240, 320);
        if (u_i_bh > 0) {
            int var0 = u_aoa_a[55].um_a_37(3);
            u_aoa_a[55].um_a_95(u_graphics_a, 3, u_i_R_g, 120, 140, 0);
            if (u_i_R_g < var0 - 1) {
                u_i_R_g++;
            }
        }

        if (u_z_b_g || !u_z_C || u_z_l_g) {
            u_graphics_a.setColor(u_i_at_g);
            um_a_51(0, 0, 240, 50);
            u_graphics_a.setColor(u_i_aC_g);
            um_a_51(0, 320, 240, 0);
            if (u_i_a_g != 103 || u_i_bf != 4) {
                um_s_210();
            }

            um_C_5();
            u_i_r_g = (u_i_r_g = u_i_v_g) | 2048;
            u_z_l_g = false;
            u_z_C = false;
            u_z_b_g = true;
        }

        if (u_i_bx != 0) {
            if ((u_i_r_g & 512) != 0) {
                u_graphics_a.setColor(u_i_at_g);
                um_a_51(0, 0, 240, 50);
            }

            if (u_i_bx == 2) {
                u_z_C = true;
            }

            switch (u_i_b_g) {
                case 0:
                    um_q_206();
                    return;
                case 1:
                    um_q_206();
                    return;
                case 2:
                    if ((u_i_r_g & 512) != 0) {
                        um_r_208();
                        um_e_167(512);
                        String text = "" + u_ai_aE[u_i_bY];
                        u_aoa_b[0].um_a_40(1);
                        u_aoa_b[0].um_a_100(u_graphics_a, text, 240, 1, 24, true);
                    }

                    if (!u_z_c_g) {
                        um_a_85("" + (u_i_y_g + u_i_z_g), 0, 120, 160, 3);
                    }

                    return;
                case 3:
                    um_p_204();
                    return;
                case 4:
                    if ((u_i_r_g & 512) != 0) {
                        um_e_167(512);
                    }

                    u_aoa_b[0].um_a_40(2);
                    u_aoa_b[0].um_a_100(u_graphics_a, UCls_b.um_a_38(42), 230, 10, 24, true);
                    u_aoa_b[0].um_a_82(UCls_b.um_a_38(42), 0, -1);
                    int var2 = UCls_a.um_c_144();
                    u_graphics_a.setColor(16777215);
                    u_graphics_a.drawRect(240 - var2 - 10, 23, 60, 25);
                    u_graphics_a.drawRect(240 - var2 - 10 + 1, 24, 60, 25);
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(240 - var2 - 10 + 2, 25, 58, 23);
                    u_aoa_b[0].um_a_100(u_graphics_a, u_od_a_g.u_i_z + "/" + u_ai_aC[u_i_bY], 240 - var2 - 10 + 2 + 29, 33, 17, true);
                    return;
                case 5:
                    if (u_od_a_g.u_i_r > 0 && !u_z_c_g) {
                        byte var3 = 0;
                        if (u_i_A_g == 0) {
                            var3 = 8;
                        }

                        if (u_i_A_g == 1) {
                            var3 = 9;
                        }

                        if (u_i_A_g == 2) {
                            var3 = 7;
                        }

                        u_aoa_a[55].um_a_94(u_graphics_a, var3, 240 - u_aoa_a[55].um_b_129(var3) - 5, 100, 0);
                        um_p_204();
                    }

                    return;
                case 6:
                    um_q_206();
            }
        }
    }

    private static String um_a_38(int var0) {
        String text = "" + var0 % 1000;
        if (var0 % 1000 < 9) {
            text = "00" + var0 % 1000;
        } else if (var0 % 1000 < 100) {
            text = "0" + var0 % 1000;
        }

        String text2 = "" + var0 / 1000 % 60;
        if (var0 / 1000 % 60 < 10) {
            text2 = "0" + text2;
        }

        String text3 = "" + var0 / 1000 / 60;
        if (var0 / 1000 / 60 < 10) {
            text3 = "0" + text3;
        }

        return text3 + ":" + text2 + "," + text;
    }

    private static void um_p_204() {
        if ((u_i_r_g & 512) != 0) {
            um_r_208();
            int var0 = 0;
            if (u_i_b_g == 5) {
                var0 = u_ai_aF[u_i_bY];
            } else {
                var0 = u_ai_ax[u_i_bY];
            }

            String text = um_a_38(var0);
            u_aoa_b[0].um_a_40(1);
            u_aoa_b[0].um_a_100(u_graphics_a, text, 240, 1, 24, true);
            um_e_167(512);
        }

        if (u_i_a_g == 100 && !u_z_c_g) {
            int var2 = 0;
            if (u_od_a_g.u_i_r >= 1) {
                var2 = u_ai_Z[u_od_a_g.u_i_r - 1] * 1000 >> 12;
                if (u_i_b_g == 5) {
                    var2 += u_i_dJ;
                }
            }

            String text2 = um_a_38(var2);
            u_aoa_b[0].um_a_40(2);
            u_aoa_b[0].um_a_100(u_graphics_a, text2, 120, 160, 17, true);
        }
    }

    private static void um_q_206() {
        u_aoa_b[0].um_a_40(1);
        if ((u_i_r_g & 1) != 0) {
            int var0 = 10 > u_aoa_b[0].um_a_33() ? 10 : u_aoa_b[0].um_a_33();
            int[] ints = new int[4];
            int var2 = u_i_p_g;
            u_aoa_a[56].um_a_123(ints, var2, 0, 0, 0);
            int var3 = ints[3];
            if (var2 >= 3) {
                var2 = 3;
            }

            int var4 = var2 + 7;
            u_aoa_a[56].um_a_123(ints, var4, 0, 0, 0);
            int var5 = ints[2];
            var2 = ints[3];
            u_aoa_a[56].um_a_94(u_graphics_a, 1 + u_i_p_g, 238 - var5 - 2, 320 - var0 - 4 - (var3 >> 1), 0);
            u_aoa_a[56].um_a_94(u_graphics_a, var4, 240 - var5 - 2, 320 - var0 - 4 - (var2 >> 1), 0);
            if (u_i_b_g == 6 && !u_z_c_g) {
                um_a_85(UCls_b.um_a_38(45) + u_i_dK / 1000, 0, 120, 160, 65);
            }
        }

        if ((u_i_r_g & 512) != 0) {
            um_r_208();
            int var6 = u_od_a_g.u_i_r;
            if (u_od_a_g.u_i_r == 0) {
                var6 = 1;
            } else if (u_od_a_g.u_i_r > u_i_bk) {
                var6 = u_i_bk;
            }

            String text = "/" + u_i_bk;
            u_aoa_b[0].um_a_82(text, 0, -1);
            int var8 = UCls_a.um_c_144();
            int var9 = UCls_a.um_d_158() + 1;
            u_graphics_a.setColor(16777215);
            u_graphics_a.fillRect(240 - var8 - 5, 7, var8 + 4, var9 + 4);
            u_graphics_a.setColor(153);
            u_graphics_a.fillRect(240 - var8 - 3, 9, var8, var9);
            u_aoa_b[0].um_a_99(u_graphics_a, text, 240 - var8 - 3, 9, 20);
            int[] ints2 = new int[4];
            u_aoa_a[56].um_a_123(ints2, 2, 0, 0, 0);
            u_aoa_a[56].um_a_94(u_graphics_a, var6, 240 - var8 - 7 - (ints2[2] - ints2[0]) / 2, 19, 0);
            text = UCls_b.um_a_38(27);
            u_aoa_b[0].um_a_82(text, 0, -1);
            int var11 = UCls_a.um_c_144();
            var8 = 240 - var8 - 15 - (ints2[2] - ints2[0]) - var11;
            u_graphics_a.setColor(16777215);
            u_graphics_a.fillRect(var8, 7, var11 + 4, var9 + 4);
            u_graphics_a.setColor(153);
            u_graphics_a.fillRect(var8 + 2, 9, var11, var9);
            u_aoa_b[0].um_a_99(u_graphics_a, text, var8 + 2, 9, 20);
            if (u_i_b_g == 6) {
                int[] ints3 = new int[4];
                u_aoa_a[56].um_a_123(ints3, 1, 0, 0, 0);
                String text2 = "" + u_ai_aG[u_i_bY];
                u_aoa_b[0].um_a_40(1);
                u_aoa_b[0].um_a_100(u_graphics_a, text2, 120, 50 - u_aoa_b[0].um_a_33() - 1, 17, true);
            }

            um_e_167(512);
        }
    }

    private static void um_e_167(int var0) {
        if (u_i_bx == 2) {
            u_i_r_g &= -513;
        }
    }

    private static boolean um_a_41(int var0) {
        return 2 == u_i_bx;
    }

    private static void um_f_174(int var0) {
        switch (var0) {
            case 0:
            case 1:
                u_i_bw = 100;
                u_i_bv = 800;
                break;
            case 2:
                u_i_bw = 0;
                u_i_bv = 0;
        }

        u_i_bx = var0;
    }

    private static void um_g_180(int var0) {
        if (u_od_a_g.u_i_m != u_i_bu) {
            u_i_bu = u_od_a_g.u_i_m;
        }

        switch (u_i_bx) {
            case 1:
                u_i_bv -= var0;
                u_i_bw = 100 * u_i_bv / 800;
                if (u_i_bv <= 0) {
                    u_i_bv = 0;
                    um_f_174(2);
                    return;
                }
                break;
            case 2:
                if ((u_i_r_g & 2) != 0) {
                    var0 = var0;
                    if ((u_i_bK -= var0) < 0) {
                        u_i_bK = 0;
                    }

                    if (u_i_bL > 0) {
                        u_i_bL -= var0;
                    }
                }

                if ((u_i_r_g & 16) != 0 && u_i_bN > u_i_bM && (u_i_bM = u_i_bM + u_i_bO) > u_i_bN) {
                    u_i_bM = u_i_bN;
                }

                if ((u_i_r_g & 2048) != 0 && !u_z_c_g) {
                    if (u_od_a_g.u_i_g_d < u_od_a_g.u_i_h_d) {
                        u_z_D = false;
                        u_j_l = 0L;
                    }

                    if (u_od_a_g.u_i_q <= 0) {
                        u_i_bD = 0;
                    }

                    if (u_i_by == -1) {
                        u_i_by = u_i_p_g;
                    }

                    if (u_od_a_g.u_i_l == 0) {
                        u_i_bA = 0;
                    }

                    if (u_z_f_g) {
                        if (u_i_b_g == 1) {
                            um_a_63(4, "", UIfc_c.u_i_b_c * 3, -250, 2);
                        } else {
                            um_a_63(4, " ", UIfc_c.u_i_b_c * 3, -250, 2);
                        }

                        u_z_f_g = false;
                    } else if (u_i_p_g < u_i_by) {
                        u_i_by = u_i_p_g;
                        um_a_63(0, "", UIfc_c.u_i_b_c, 50, 1);
                    } else if (u_od_a_g.u_i_q > 0 && !u_od_a_g.u_z_c) {
                        if (u_od_a_g.u_i_m != u_i_bC) {
                            u_i_bC = u_od_a_g.u_i_m;
                            u_i_bD++;
                            um_a_63(1, "", UIfc_c.u_i_b_c, 50, 2);
                        }
                    } else if (u_od_a_g.u_i_l != 0) {
                        if (u_od_a_g.u_i_m != u_i_bz) {
                            u_i_bz = u_od_a_g.u_i_m;
                            u_i_bA++;
                            u_i_bB++;
                            var0 = u_od_a_g.u_i_g_d > u_i_bE ? 100 : 50;
                            um_a_63(2, "", UIfc_c.u_i_b_c, var0, 2);
                        }
                    } else if (u_od_a_g.u_i_g_d >= u_od_a_g.u_i_h_d && !u_z_D) {
                        if (u_j_l == 0L) {
                            u_j_l = System.currentTimeMillis() + 3000L;
                        }

                        if (System.currentTimeMillis() >= u_j_l) {
                            u_z_D = true;
                            um_a_63(3, "", UIfc_c.u_i_b_c, 50, 1);
                        }
                    }

                    if (u_i_bG > 0) {
                        u_i_bG = u_i_bG - u_i_L_g;
                        return;
                    }

                    if ((u_i_r_g & 16) != 0 && u_i_bH > 0) {
                        um_h_185(u_i_bH);
                        u_i_bH = 0;
                    }

                    u_i_bF = -1;
                    u_i_bJ = -1;
                }
        }
    }

    private static void um_r_208() {
        u_aoa_a[55].um_a_94(u_graphics_a, 23, 0, 0, 0);
        int var0 = u_aoa_a[55].um_c_146(23);
        int var1 = u_aoa_a[55].um_b_129(23);
        if (u_i_b_g != 4 && u_od_a_g.u_i_z > 10) {
            u_od_a_g.u_i_z = 10;
        }

        um_a_85("X" + u_od_a_g.u_i_z, 0, var1 + 1, var0 - u_aoa_b[0].um_a_33(), 20);
        u_aoa_a[56].um_a_94(u_graphics_a, 18, 0, var0, 0);
        if (u_od_a_g.u_i_z > 0) {
            var1 = u_aoa_a[56].um_b_129(19);
            var1 = u_od_a_g.u_i_z * var1 / 10;
            u_graphics_a.setClip(0, var0, var1, u_aoa_a[56].um_c_146(19));
            u_aoa_a[56].um_a_94(u_graphics_a, 19, 0, var0, 0);
            u_graphics_a.setClip(0, 0, 240, 320);
        }
    }

    private static int um_a_50(int var0, int var1, int var2, int var3) {
        var1 = 15 * (var0 + 1) + 16;
        var0 = (320 - u_aoa_b[0].um_a_33() - var1) / 2;
        u_graphics_a.setColor(0);
        um_a_51(3, var0, 234, var1);
        if (u_i_a_g == 44) {
            u_graphics_a.setColor(7829367);
            u_graphics_a.fillRect(3, var0, 234, var1);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, var0 - 1, 235, var1 + 1);
            u_graphics_a.fillRect(3, var0, 234, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, var0 + 7, 234, 7);
            u_graphics_a.setColor(0);
        } else if (u_i_a_g == 45 || u_i_a_g == 47) {
            u_graphics_a.setColor(7829367);
            u_graphics_a.fillRect(3, var0, 234, var1);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, var0 - 1, 235, var1 + 1);
            u_graphics_a.fillRect(3, var0, 234, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, var0 + 7, 234, 7);
            u_graphics_a.setColor(0);
        }

        try {
            if (var3 >= 0) {
                UCls_b.um_a_38(var3);
            }

            if (var2 >= 0) {
                UCls_b.um_a_38(var2);
            }
        } catch (Exception e) {
        }

        return var0;
    }

    private static void um_s_210() {
        if (u_i_a_g != 44 && u_i_a_g != 45 && u_i_a_g != 47 && u_i_a_g != 42) {
            u_aoa_a[36].um_a_94(u_graphics_a, 3, 1, 314, 0);
        }
    }

    private static void um_t_212() {
        u_i_bF = -1;
        u_i_bG = 0;
        u_i_bH = 0;
        u_i_bI = 0;
        u_i_bJ = -1;
        u_i_by = -1;
        u_j_l = 0L;
        u_i_bA = 0;
        u_i_bB = 0;
        u_i_bD = 0;
        u_i_bC = 0;
        u_z_f_g = false;
    }

    private static void um_a_63(int var0, String text, int var2, int var3, int var4) {
        if (var4 >= u_i_bF) {
            if (var0 != u_i_bJ) {
                if ((u_i_r_g & 16) != 0 && u_i_bH > 0) {
                    um_h_185(u_i_bH);
                }

                u_i_bH = 0;
            }

            u_i_bJ = var0;
            u_i_bI = 0;
            u_i_bH += var3;
            u_i_bG = var2;
            u_i_bF = var4;
        }
    }

    private static void um_h_185(int var0) {
        u_i_bN += var0;
    }

    private static void um_i_188(int var0) {
        u_z_e_g = false;
        if (u_ai_b_g[u_od_a_g.u_i_m] != 0) {
            boolean var1 = false;

            for (int var2 = 1; var2 <= 8; var2++) {
                int var3 = u_ai_b_g[(u_od_a_g.u_i_m + var2) % u_i_m_g];
                if (u_ai_b_g[u_od_a_g.u_i_m] * var3 <= 0) {
                    var1 = true;
                    break;
                }
            }

            if (!var1) {
                u_z_e_g = true;
            }
        }

        for (int var4 = 0; var4 < u_aod_a.length; var4++) {
            u_aod_a[var4].um_g_182(var0);
        }

        if (!u_z_c_g) {
            u_i_dK = u_i_dK + (var0 * 1000 >> 12) * (u_i_p_g + 1);
        }

        u_od_a_g.um_c_147(var0);
        u_od_a_g.um_f_174(var0);
        if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
            u_od_c.um_b_130(var0);
            u_od_c.um_f_174(var0);
            u_od_b_g.um_b_130(var0);
            u_od_b_g.um_f_174(var0);
            int var5;
            if ((var5 = UCls_d.um_a_54(u_od_c.u_i_r, u_od_c.u_i_m, u_od_c.u_i_p, u_od_b_g.u_i_r, u_od_b_g.u_i_m, u_od_b_g.u_i_p)) > 0
                    && u_od_c.u_i_b_d > u_od_b_g.u_i_b_d
                || var5 <= 0 && u_od_c.u_i_b_d <= u_od_b_g.u_i_b_d) {
                int var6 = u_ai_n[u_od_c.u_i_b_d];
                u_ai_n[u_od_c.u_i_b_d] = u_ai_n[u_od_b_g.u_i_b_d];
                u_ai_n[u_od_b_g.u_i_b_d] = var6;
                int var7 = u_od_c.u_i_b_d;
                u_od_c.u_i_b_d = u_od_b_g.u_i_b_d;
                u_od_b_g.u_i_b_d = var7;
            }
        }

        u_od_a_g.um_a_34();
        if (!u_od_a_g.u_z_c && u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
            if (u_od_c.u_z_a_d) {
                u_od_c.um_a_34();
                u_od_c.um_a_35();
            }

            if (u_od_b_g.u_z_a_d) {
                u_od_b_g.um_a_34();
                u_od_b_g.um_a_35();
            }
        }

        label132: {
            if (u_z_E) {
                if (u_z_c_g) {
                    break label132;
                }

                if (u_i_b_g != 4) {
                    if (u_i_b_g == 3) {
                        if (u_i_bd < u_ai_y[2]) {
                            for (int var8 = 0; var8 < 3; var8++) {
                                int var9 = u_ai_y[var8 + 0];
                                if (u_i_bd <= var9) {
                                    u_i_p_g = var8;
                                    break;
                                }
                            }
                        } else {
                            u_i_p_g = 3;
                        }

                        if (u_i_W_g != u_i_p_g) {
                            u_z_b_g = true;
                        }
                    } else {
                        UCls_d var10 = u_od_c.u_i_b_d > u_od_b_g.u_i_b_d ? u_od_c : u_od_b_g;
                        UCls_d var11;
                        u_i_p_g = (var11 = u_od_c.u_i_b_d <= u_od_b_g.u_i_b_d ? u_od_c : u_od_b_g).u_i_b_d;
                        if (var11.u_z_a_d && var11.um_a_73(u_od_a_g) > 0) {
                            u_i_p_g++;
                            u_i_p_g = var10.u_i_b_d;
                            if (var10.u_z_a_d && var10.um_a_73(u_od_a_g) > 0) {
                                u_i_p_g++;
                            }
                        }
                    }
                    break label132;
                }

                if (u_od_c.u_z_a_d) {
                    u_i_p_g = 0;
                    if (u_od_c.um_a_73(u_od_a_g) > -100) {
                        u_i_p_g++;
                    }
                } else if (u_od_c.um_a_33() <= 0) {
                    u_i_p_g = 0;
                } else {
                    u_i_p_g = 1;
                }

                if (u_od_b_g.u_z_a_d) {
                    u_i_p_g = 0;
                    if (u_od_b_g.um_a_73(u_od_a_g) > -100) {
                        u_i_p_g++;
                    }
                    break label132;
                }

                if (u_od_b_g.um_a_33() > 0) {
                    u_i_p_g = 1;
                    break label132;
                }
            }

            u_i_p_g = 0;
        }

        if (u_i_W_g != u_i_p_g) {
            u_i_r_g |= 1;
            u_i_W_g = u_i_p_g;
        }

        u_i_i_g = 200 + (u_i_as_g >> 1);
        u_i_al_g = 0;
        u_i_am_g = u_i_am_g + (Math.min(Math.max(var0 * 5, 0), 4096) * (u_od_a_g.u_i_q - u_i_am_g) >> 12);
        u_i_ai_g = u_od_a_g.u_i_m;
        if ((u_i_aj_g = u_od_a_g.u_i_p - (1137 + u_i_af_g)) < 0) {
            u_i_aj_g += 1024;
            if (--u_i_ai_g < 0) {
                u_i_ai_g = u_i_ai_g + u_i_m_g;
            }

            u_i_ag_g = -(u_ai_b_g[u_od_a_g.u_i_m] * u_od_a_g.u_i_p) >> 10;
            u_i_ak_g = (u_i_ak_g = (u_i_ak_g = u_od_a_g.u_i_o) - (UCls_b.u_as_a_b[512 - u_i_ag_g & 2047] << 10 >> 12))
                - (UCls_b.u_as_a_b[512 - (u_i_ag_g + u_ai_b_g[u_od_a_g.u_i_m]) & 2047] * u_od_a_g.u_i_p >> 12);
        } else {
            u_i_ag_g = u_ai_b_g[u_od_a_g.u_i_m] * (1024 - u_od_a_g.u_i_p) >> 10;
            u_i_ak_g = u_od_a_g.u_i_o - (UCls_b.u_as_a_b[512 - u_i_ag_g & 2047] * u_od_a_g.u_i_p >> 12);
        }

        u_i_ak_g = u_i_ak_g;
        u_i_ah_g = u_i_ah_g + (Math.min(Math.max(var0 * 3, 0), 4096) * (u_ai_c_g[u_i_ai_g] - u_i_ah_g) >> 12);
        u_i_ap_g = u_ai_P[u_ai_P.length - 1] - 130;
        var0 = var0;
        if (!u_z_y && u_i_bq > 0) {
            int var12 = (0 << 12) / u_i_bp;
            int var13 = (var12 * 0 >> 12) * u_i_br;
            var12 = (var12 * 0 >> 12) * u_i_br;
            um_c_150(var13, var12);
            u_i_br = -u_i_br;
            if ((u_i_bq -= var0) <= 0) {
                um_c_150(0, 0);
            }
        }
    }

    private static void um_u_214() {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = u_i_ai_g;
        int var5 = u_i_ag_g;
        int var6 = u_ai_c_g[var4] - u_i_ah_g;
        int var7 = -u_i_ak_g;
        int var8 = -u_i_aj_g;
        int var9 = -u_i_ae_g;
        int var10 = u_od_a_g.u_i_p * UCls_b.u_as_a_b[512 - (u_ai_c_g[u_od_a_g.u_i_m] - u_i_ah_g) & 2047] >> 12;
        if (u_od_a_g.u_i_m != u_i_ai_g) {
            var10 += UCls_b.u_as_a_b[512 - (u_ai_c_g[u_i_ai_g] - u_i_ah_g) & 2047] << 10 >> 12;
        }

        var9 -= var10 + u_i_am_g;
        var0 = u_i_j_g << 1;
        var10 = 0;

        int var11;
        for (var11 = 0; var11 < 15; var11++) {
            u_as_f[var11] = 0;
            u_as_g[var11] = 0;
            var2 = -UCls_b.u_as_a_b[512 - var5 & 2047];
            var10 = UCls_b.u_as_a_b[var5 & 2047] * UCls_b.u_as_a_b[var6 & 2047] >> 12;
            int var12 = UCls_b.u_as_a_b[512 - var6 & 2047];
            u_ai_J[var11] = var4;
            u_ai_h_g[var11] = var7;
            u_ai_i_g[var11] = var8;
            u_ai_j[var11] = var9;
            u_ai_k[var11] = var2;
            u_ai_l[var11] = var10;
            u_ai_m[var11] = var12;
            int var13 = var7 - u_i_j_g;
            int var14 = var8;
            int var15 = var9;
            var7 += var2 >> 2;
            var8 += var10 >> 2;
            var9 += var12 >> 2;
            var1 = var7 - u_i_j_g;
            var2 = var8;
            var3 = var9;
            u_ai_Q[var11] = 0;
            u_ai_K[var11] = 0;
            if (var2 >= 500) {
                if (var14 < 500) {
                    var13 += (var1 - var13) * (500 - var14) / (var2 - var14);
                    var15 += (var3 - var15) * (500 - var14) / (var2 - var14);
                    var14 = 500;
                }

                int var16 = (u_i_e_g << 12) / var14;
                var15 = u_i_i_g - (var15 * var16 >> 12);
                var12 = 120 + (var13 * var16 >> 12);
                int var17 = var0 * var16 >> 12;
                var15 = var15 + 1 & -2;
                if (var17 < 22) {
                    var12 += var17 - 22 >> 1;
                    var17 = 22;
                } else if (var17 > 1040) {
                    int var18 = var17 - 1040;
                    var12 += (var18 >> 1) + var18 * u_i_ak_g / (u_i_j_g << 1);
                    var17 = 1040;
                }

                u_ai_O[var11] = var12;
                u_ai_P[var11] = var15;
                u_ai_Q[var11] = var17;
                u_ai_K[var11] = var16;
            }

            if (++var4 >= u_i_m_g) {
                var4 = 0;
            }

            var5 += u_ai_b_g[var4];
            var6 = u_ai_c_g[var4] - u_i_ah_g;
        }

        u_ai_Q[var11] = 0;
        u_ai_K[var11] = 0;
        if (var2 >= 500 && var10 > 0) {
            int var19 = (u_i_e_g << 12) / var2;
            int var20 = u_i_i_g - (var3 * var19 >> 12);
            int var21 = 120 + (var1 * var19 >> 12);
            int var22 = var0 * var19 >> 12;
            var20 = var20 + 1 & -2;
            u_ai_h_g[var11] = var7;
            u_ai_i_g[var11] = var8;
            u_ai_j[var11] = var9;
            if (var22 < 22) {
                var21 += var22 - 22 >> 1;
                var22 = 22;
            }

            u_ai_O[var11] = var21;
            u_ai_P[var11] = var20;
            u_ai_Q[var11] = var22;
            u_ai_K[var11] = var19;
        }

        um_n_202();
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        short var28 = 0;
        boolean var29 = false;
        int var30 = 0;
        var6 = u_i_ai_g;
        u_i_aM = 320;
        var11 = 320;
        int var31 = 0 - u_i_bs;
        var4 = 240;
        var5 = var31 + 240;
        u_graphics_a.setColor(16711680);
        um_n_202();

        for (int var32 = 0; var32 < 15; var32++) {
            int var33 = 0;
            boolean var34 = false;
            if (u_ai_Q[var32] != 0 && u_ai_Q[var32 + 1] != 0) {
                u_ai_L[var32] = var11;
                u_ai_M[var32] = var31;
                u_ai_N[var32] = var4;
                var7 = u_ai_O[var32];
                var8 = u_ai_P[var32];
                var9 = u_ai_Q[var32];
                var2 = u_ai_O[var32 + 1];
                var10 = u_ai_P[var32 + 1];
                int var35 = u_ai_Q[var32 + 1];
                var24 = u_ab_b_g[var6] >> 2 & 3;
                var25 = u_ab_b_g[var6] >> 4 & 3;
                int var36;
                int var37;
                if (var24 <= 0 && var25 <= 0) {
                    var36 = var7;
                    var37 = var2;
                    var0 = var9;
                    var1 = var35;
                } else if (var24 + var25 >= u_b_b_g) {
                    var36 = var7 + (var9 >> 1);
                    var37 = var2 + (var35 >> 1);
                    var0 = 0;
                    var1 = 0;
                } else {
                    var0 = var9 / u_b_b_g;
                    int var38 = var35 / u_b_b_g;
                    int var39 = var0 * var24;
                    var3 = var38 * var24;
                    var36 = var7 + var39;
                    var0 = var9 - (var39 + var0 * var25);
                    var37 = var2 + var3;
                    var1 = var35 - (var3 + var38 * var25);
                }

                if (var24 != var26 || var25 != var27) {
                    var28 = 0;
                }

                var26 = var24;
                var27 = var25;
                byte var40 = u_ab_d_g[var6];
                if (var8 >= 50 && var10 <= 320) {
                    int var41;
                    if ((var41 = u_ai_i_g[var32]) > u_i_ax_g) {
                        var23 = (var41 - u_i_ax_g << 8) / (15360 - u_i_ax_g);
                    } else {
                        var23 = 0;
                    }

                    if ((var40 & 192) == 128) {
                        if ((var28 == 0)) {
                            var29 = (var40 & 1) != 0;
                            var30 = (var40 & 2);
                        }

                        var41 = (var6 & 1) == 0 ? u_i_ba : u_i_bb;
                        var41 = um_a_47(u_i_aw_g, var41, var23);
                        u_graphics_a.setColor(var41);
                        var41 = u_i_aM;
                        if (var29) {
                            int var42;
                            if (var36 < var37) {
                                var42 = var36;
                                var3 = var37;
                            } else {
                                var42 = var37;
                                var3 = var36;
                                if (var36 > var31) {
                                    u_ai_N[var32] = u_ai_N[var32] + (u_ai_M[var32] - var3);
                                    u_ai_M[var32] = var3;
                                }
                            }

                            if (var3 > var5) {
                                var3 = var5;
                            }

                            if (var3 > var31) {
                                if ((var28 == 0) || var32 == 0) {
                                    var42 = 0 - u_i_bs;
                                }

                                if (var42 < var31) {
                                    var42 = var31;
                                }

                                u_graphics_a.fillRect(var42, 50, var3 - var42, var41 - 50);
                                var4 += var31 - var3;
                                var31 = var3;
                            }

                            var33 = 1;
                        }

                        if (((var30) != 0)) {
                            int var43 = var36 + var0;
                            if ((var3 = var37 + var1) > var43) {
                                int var44 = var43;
                                var43 = var3;
                                var3 = var44;
                                if (var44 < var5) {
                                    u_ai_N[var32] = var3 - u_ai_M[var32];
                                }
                            }

                            if (var3 < var31) {
                                var3 = var31;
                            }

                            if (var3 < var5) {
                                if ((var28 == 0) || var32 == 0) {
                                    var43 = 240 - u_i_bs;
                                }

                                if (var43 > var5) {
                                    var43 = var5;
                                }

                                u_graphics_a.fillRect(var3, 50, var43 - var3, var41 - 50);
                                var4 = var3 - var31;
                            }

                            var34 = true;
                        }

                        var28 = 1;
                    }

                    var5 = var31 + var4;
                    if (var8 < var10) {
                        if (var8 < var11) {
                            var11 = var8 + 1;
                        }

                        u_ai_L[var32] = var11;
                    } else if (var8 >= var10) {
                        var3 = var8;
                        if (var8 >= u_i_aM) {
                            var3 = u_i_aM - 2;
                        } else if (var3 >= 320) {
                            var3 = 318;
                        }

                        if (var10 < 50) {
                            var10 = 50;
                        }

                        if (var3 >= var10 && u_ai_N[var32] > 0) {
                            int var45 = (var6 & 1) == 0 ? u_i_ay_g : u_i_az_g;
                            int var46;
                            int var47 = var46 = um_a_47(u_i_av_g, var45, var23);
                            int var48 = var46;
                            if ((var40 & 192) == 64) {
                                var48 = var40 & 15;
                                var47 = u_aai_c[var48][0];
                                var47 = um_a_47(u_i_aw_g, var47, var23);
                                var48 = u_aai_c[var48][1];
                                var48 = um_a_47(u_i_aw_g, var48, var23);
                            }

                            if ((var33 == 0)) {
                                int var49 = Math.min(Math.max(var36, var37) + 4, var5);
                                if (var31 < var49) {
                                    u_graphics_a.setColor(var47);
                                    u_graphics_a.fillRect(var31, var10, var49 - var31, var8 - var10);
                                }
                            }

                            if (!var34) {
                                int var50 = Math.max(Math.min(var36 + var0, var37 + var1) - 4, var31);
                                if (var5 > var50) {
                                    u_graphics_a.setColor(var48);
                                    u_graphics_a.fillRect(var50, var10, var5 - var50, var8 - var10);
                                }
                            }

                            var37 = (var2 - var7 << 16) / (var10 - var8 - 1);
                            var48 = (var35 - var9 << 16) / (var10 - var8 - 1);
                            var2 = (var7 << 16) + (var3 - var8) * var37;
                            var35 = (var9 << 16) + (var3 - var8) * var48;
                            var37 <<= 1;
                            var48 <<= 1;
                            if (var24 + var25 < u_b_b_g) {
                                Image[] images = u_aaimage_b[0];

                                while (var3 >= var10) {
                                    var41 = var47 = var35 >> 16;
                                    var47 -= 22;
                                    var47 >>= 3;
                                    var8 = (var33 = images[var47].getWidth()) - var41;
                                    var0 = (var2 >> 16) - (var8 >> 1);
                                    var45 = u_as_e_g[var47] * var24;
                                    var0 += var45;
                                    var33 -= var45 + u_as_e_g[var47] * var25;
                                    int var52;
                                    if ((var52 = var0 - u_ai_M[var32]) < 0) {
                                        var33 += var52;
                                        var45 -= var52;
                                        var0 = u_ai_M[var32];
                                    }

                                    if ((var52 = u_ai_M[var32] + u_ai_N[var32] - (var0 + var33)) < 0) {
                                        var33 += var52;
                                    }

                                    if (var33 > 0) {
                                        u_graphics_a.drawRegion(images[var47], var45, 0, var33, 2, 0, var0, var3, 20);
                                    }

                                    var3 -= 2;
                                    var2 -= var37;
                                    var35 -= var48;
                                }

                                u_i_aM = var3 + 2;
                            } else {
                                u_i_aM = var10;
                            }
                        }
                    }
                }

                if (++var6 >= u_i_m_g) {
                    var6 = 0;
                }

                if ((var40 & 32) != 0) {
                    var28 = 0;
                }
            } else if (++var6 >= u_i_m_g) {
                var6 = 0;
            }
        }

        u_ai_M[15] = var31;
        u_ai_N[15] = var4;
        um_n_202();
        u_oa_c.um_a_123(UCls_a.u_ai_c, 0, 0, 0, 0);
        var11 = UCls_a.u_ai_c[3] - UCls_a.u_ai_c[1];
        if ((var31 = u_i_ap_g + var11) > u_i_aM) {
            var11 = u_i_aM - u_i_ap_g;
            var31 = u_i_aM;
        }

        if (u_ai_N[15] > 0) {
            um_n_202();
            if (u_i_bt > 0) {
                u_graphics_a.setColor(u_i_at_g);
                u_graphics_a.fillRect(0 - u_i_bs, 50 - u_i_bt, 240, u_i_bt);
            } else if (u_i_bt < 0) {
                u_graphics_a.setColor(u_i_aC_g);
                u_graphics_a.fillRect(0 - u_i_bs, 320, 240, -u_i_bt);
            }

            u_graphics_a.clipRect(u_ai_M[15], 50, u_ai_N[15], 270);
            if (var11 > 0) {
                um_n_202();
                u_graphics_a.setColor(u_i_at_g);
                u_graphics_a.fillRect(0, 50, 240, u_i_ap_g + var11 - 50);
                if (u_oa_d != null) {
                    int[] ints = new int[4];
                    int[] ints2 = new int[4];
                    u_oa_d.um_a_123(ints2, 0, 0, 0, 0);
                    u_oa_c.um_a_123(ints, 0, 0, 0, 0);
                    u_oa_d.um_a_94(u_graphics_a, 0, 120, u_i_ap_g + 130 - (ints[3] - ints[1]) + (ints2[3] - ints2[1] >> 1) - 5, 0);
                }

                u_graphics_a.clipRect(0, u_i_ap_g, 240, var11);
                u_oa_c.um_a_94(u_graphics_a, 0, 0 - UCls_a.u_ai_c[0], u_i_ap_g + 130, 0);
                u_graphics_a.setClip(u_ai_M[15], 50, u_ai_N[15], 270);
            }

            if (var31 < u_i_aM) {
                u_graphics_a.setColor(u_i_av_g);
                u_graphics_a.fillRect(0 - u_i_bs, var31, 240, u_i_aM - var31);
            }
        }

        if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
            um_a_74(u_od_c);
            um_a_74(u_od_b_g);
        }

        um_a_74(u_od_a_g);

        for (int var55 = 0; var55 < u_aod_a.length; var55++) {
            UCls_d var56;
            if ((var56 = u_aod_a[var55]).u_z_a_d) {
                if ((var31 = var56.u_i_m + 1 - u_ai_J[0]) < 0) {
                    var31 += u_i_m_g;
                }

                if ((var31 < 14 || var31 == 14 && var56.u_i_p < u_i_aj_g) && var56.um_a_41(var31)) {
                    short var57 = u_as_f[var31];
                    UCls_d[] var58 = u_aaod_a[var31];
                    var6 = 0;
                    if (var57 < var58.length) {
                        while (var6 < var57 && var58[var6].u_i_p >= var56.u_i_p) {
                            var6++;
                        }

                        for (int var59 = var57; var59 > var6; var59--) {
                            var58[var59] = var58[var59 - 1];
                        }

                        var58[var6] = var56;
                        u_as_f[var31]++;
                    }
                }
            }
        }

        var23 = 0;
        var24 = 0;
        var25 = 0;
        boolean var60 = false;
        u_i_bl = (u_ai_h_g[3] - u_ai_h_g[0]) / 10;

        label510:
        for (int var61 = 14; var61 >= 0; var61--) {
            um_n_202();
            u_graphics_a.clipRect(u_ai_M[var61], 50, u_ai_N[var61], u_ai_L[var61] - 50);
            var31 = u_ai_J[var61];
            var5 = u_ai_h_g[var61];
            var9 = u_ai_i_g[var61];
            int var62 = u_ai_j[var61];
            var1 = u_ai_K[var61];
            if (var9 > u_i_ax_g) {
                var7 = (var9 - u_i_ax_g << 8) / (15360 - u_i_ax_g);
            } else {
                var7 = 0;
            }

            if ((var31 == 0 || var31 == u_i_bW || var31 == u_i_bX) && var9 > 500) {
                if (var31 == u_i_bW) {
                    var27 = 65280;
                } else {
                    var27 = 16711680;
                }

                if (var7 > 0) {
                    var27 = um_a_47(u_i_aw_g, var27, var7);
                }

                int var63 = u_b_b_g >> 1;
                var8 = u_ab_b_g[var61] & 3;
                var0 = u_ab_b_g[var61] >> 2 & 3;
                int var64 = (u_i_j_g << 1) / u_b_b_g;
                int var65 = u_ai_h_g[var61] + (var63 - var8) * -var64;
                int var66 = u_ai_h_g[var61] + (var63 - var0) * var64;
                if ((var8 = u_ai_i_g[var61]) == 0) {
                    var8 = 1;
                }

                int var67 = UCls_b.um_a_37(u_i_e_g) / var8;
                int var68 = 120 + UCls_b.um_b_129(var65 * var67);
                int var69 = 120 + UCls_b.um_b_129(var66 * var67);
                var8 = u_i_i_g - UCls_b.um_b_129(u_ai_j[var61] * var67);
                if ((var6 = UCls_b.um_b_129(u_ai_l[var61] * 30) + u_ai_i_g[var61]) == 0) {
                    var6 = 1;
                }

                int var70 = UCls_b.um_a_37(u_i_e_g) / var6;
                var64 = 120 + UCls_b.um_b_129(var65 * var70);
                var10 = 120 + UCls_b.um_b_129(var66 * var70);
                var6 = u_i_i_g - UCls_b.um_b_129(u_ai_j[var61] * var70);
                u_graphics_a.setColor(var27);
                u_graphics_a.fillTriangle(var68, var8, var64, var6, var10, var6);
                u_graphics_a.fillTriangle(var68, var8, var10, var6, var69, var8);
            }

            if (var31 == 0 && var9 > 500) {
                int var71 = var62 + 800;
                int var72;
                int var73 = (var72 = u_ai_O[var61]) + u_ai_Q[var61];
                var8 = u_i_i_g - (var71 * var1 >> 12);
                u_graphics_a.setColor(0);
                u_graphics_a.drawLine(var72, var8, var72, u_ai_P[var61]);
                u_graphics_a.drawLine(var73, var8, var73, u_ai_P[var61]);
            }

            int var74;
            if ((var74 = u_ab_d_g[var31]) != 0 && (var74 & 192) == 192) {
                int var75;
                int var76;
                if (var61 == 0) {
                    var75 = 0 - u_i_bs;
                    var76 = 240 - u_i_bs;
                    var8 = 50;
                } else {
                    var76 = (var75 = u_ai_O[var61]) + u_ai_Q[var61];
                    var8 = u_i_i_g - ((var62 + u_i_aZ) * var1 >> 12);
                }

                if (var60) {
                    int var77;
                    if ((var31 & 1) == 0) {
                        var27 = u_i_aS;
                        var77 = u_i_aT;
                    } else {
                        var27 = u_i_aU;
                        var77 = u_i_aV;
                    }

                    if (var7 > 0) {
                        var27 = um_a_47(u_i_aw_g, var27, var7);
                        var77 = um_a_47(u_i_aw_g, var77, var7);
                    }

                    var6 = u_ai_P[var61 + 1];
                    u_graphics_a.setColor(var77);
                    um_a_51(var75, var8, var76 - var75, var25 - var8);
                    u_graphics_a.setColor(var27);
                    um_a_51(var75, var25, var23 - var75, var6 - var25);
                    um_a_51(var24, var25, var76 - var24, var6 - var25);
                }

                var23 = var75;
                var24 = var76;
                var25 = var8;
                var60 = true;
                if ((var74 & 16) != 0) {
                    int var78 = (var76 - var75) * u_i_aX >> 10;
                    int var79 = u_ai_P[var61];
                    var6 = var8 - (var79 - var8) * u_i_aY / u_i_aZ;
                    var27 = u_i_aW;
                    if (var7 > 0) {
                        var27 = um_a_47(u_i_aw_g, var27, var7);
                    }

                    u_graphics_a.setColor(var27);
                    um_a_51(var75 - var78, var6, var78, var79 - var6);
                    um_a_51(var76, var6, var78, var79 - var6);
                    um_a_51(var75, var6, var76 - var75, var8 - var6);
                    var60 = false;
                }
            }

            var74 = u_as_c_g[var31];
            if (u_as_b_g[var31] == 0 && var74 != 0 && var9 > 500) {
                if ((var74 & '\uf000') == 12288 && var61 != 0 && var61 < 15) {
                    boolean var80 = (var74 & 2048) != 0;
                    var30 = var74 & 2047;
                    var27 = 0;

                    for (int var81 = 0; var81 < u_ab_h_g[var30]; var81++) {
                        short[] shorts;
                        if ((shorts = u_aaas_a[var30][var81])[0] == 0) {
                            var27 = shorts[3] + (shorts[2] << 8) + (shorts[1] << 16);
                            if (var7 != 0) {
                                var27 = um_a_47(u_i_aw_g, var27, var7);
                            }
                        } else if (shorts[0] == 1) {
                            int var83;
                            int var84;
                            if (var80) {
                                var83 = (var84 = -shorts[1] + var5) - shorts[3];
                            } else {
                                var84 = (var83 = shorts[1] + var5) + shorts[3];
                            }

                            var8 = (var6 = shorts[2] + var62) + shorts[4];
                            var83 = 120 + (var83 * var1 >> 12);
                            var84 = 120 + (var84 * var1 >> 12);
                            var8 = u_i_i_g - (var8 * var1 >> 12);
                            var6 = u_i_i_g - (var6 * var1 >> 12);
                            u_graphics_a.setColor(var27);
                            um_a_51(var83, var8, var84 - var83, var6 - var8);
                        } else if (shorts[0] == 2) {
                            int var85 = var61 + (shorts[2] >> 14);
                            int var86 = var61 + (shorts[4] >> 14);
                            int var87 = var61 + (shorts[6] >> 14);
                            if (var85 < 15 && var86 < 15 && var87 < 15) {
                                var2 = u_ai_K[var85];
                                var3 = u_ai_K[var86];
                                int var88 = u_ai_K[var87];
                                if (var2 != 0 && var3 != 0 && var88 != 0) {
                                    var8 = (shorts[2] & 8191) + u_ai_j[var85];
                                    var6 = (shorts[4] & 8191) + u_ai_j[var86];
                                    int var89 = (shorts[6] & 8191) + u_ai_j[var87];
                                    int var90;
                                    if (var80) {
                                        var90 = -shorts[1] + u_ai_h_g[var85];
                                        var85 = -shorts[3] + u_ai_h_g[var86];
                                        var86 = -shorts[5] + u_ai_h_g[var87];
                                    } else {
                                        var90 = shorts[1] + u_ai_h_g[var85];
                                        var85 = shorts[3] + u_ai_h_g[var86];
                                        var86 = shorts[5] + u_ai_h_g[var87];
                                    }

                                    var90 = 120 + (var90 * var2 >> 12);
                                    var85 = 120 + (var85 * var3 >> 12);
                                    var86 = 120 + (var86 * var88 >> 12);
                                    var8 = u_i_i_g - (var8 * var2 >> 12);
                                    var6 = u_i_i_g - (var6 * var3 >> 12);
                                    var89 = u_i_i_g - (var89 * var88 >> 12);
                                    u_graphics_a.setColor(var27);
                                    um_a_55(var90, var8, var85, var6, var86, var89);
                                }
                            }
                        } else if (shorts[0] == 3) {
                            int var91 = var61 + (shorts[2] >> 14);
                            int var92 = var61 + (shorts[4] >> 14);
                            if (var91 <= 15 && var92 <= 15) {
                                var2 = u_ai_K[var91];
                                var3 = u_ai_K[var92];
                                if (var2 != 0 && var3 != 0) {
                                    var8 = (shorts[2] & 8191) + u_ai_j[var91];
                                    var6 = (shorts[4] & 8191) + u_ai_j[var92];
                                    int var93;
                                    if (var80) {
                                        var93 = -shorts[1] + u_ai_h_g[var91];
                                        var91 = -shorts[3] + u_ai_h_g[var92];
                                    } else {
                                        var93 = shorts[1] + u_ai_h_g[var91];
                                        var91 = shorts[3] + u_ai_h_g[var92];
                                    }

                                    var93 = 120 + (var93 * var2 >> 12);
                                    var91 = 120 + (var91 * var3 >> 12);
                                    var8 = u_i_i_g - (var8 * var2 >> 12);
                                    var6 = u_i_i_g - (var6 * var3 >> 12);
                                    u_graphics_a.setColor(var27);
                                    u_graphics_a.drawLine(var93, var8, var91, var6);
                                }
                            }
                        }
                    }
                }

                if ((var74 & '\uf000') == 8192) {
                    if (var61 >= 14) {
                        continue;
                    }

                    boolean var94 = (var74 & 2048) != 0;
                    var0 = var74 & 2047;
                    int var95 = u_i_j_g + u_i_aN;
                    var28 = u_as_h[var0];
                    if (var94) {
                        var95 = -var95 - var28;
                    }

                    var31 = var95 + var28;
                    int var96 = 120 + ((var5 + var95) * var1 >> 12);
                    int var97 = 120 + ((var5 + var31) * var1 >> 12);
                    var8 = u_i_i_g - ((var62 + u_as_i[var0]) * var1 >> 12);
                    var6 = u_i_i_g - (var62 * var1 >> 12);
                    var2 = u_ai_K[var61 + 1];
                    int var98 = u_ai_j[var61 + 1];
                    int var99 = u_i_i_g - ((var98 + u_as_i[var0]) * var2 >> 12);
                    var3 = u_i_i_g - (var98 * var2 >> 12);
                    var27 = um_a_47(u_ai_R[var0], 0, u_i_aO);
                    if (var7 != 0) {
                        var27 = um_a_47(u_i_aw_g, var27, var7);
                    }

                    u_graphics_a.setColor(var27);
                    um_a_51(var96, var8, var97 - var96, var6 - var8);
                    int var100 = 120 + ((u_ai_h_g[var61 + 1] + var31) * var2 >> 12);
                    var10 = 120 + ((u_ai_h_g[var61 + 1] + var95) * var2 >> 12);
                    if (var100 > var97) {
                        var27 = um_a_47(u_ai_R[var0], 16777215, u_i_aQ);
                        if (var7 != 0) {
                            var27 = um_a_47(u_i_aw_g, var27, var7);
                        }

                        u_graphics_a.setColor(var27);
                        um_a_55(var97, var8, var100, var99, var97, var6);
                        um_a_55(var100, var99, var97, var6, var100, var3);
                    } else {
                        var27 = um_a_47(u_ai_R[var0], 0, u_i_aP);
                        if (var7 != 0) {
                            var27 = um_a_47(u_i_aw_g, var27, var7);
                        }

                        u_graphics_a.setColor(var27);
                        um_a_55(var10, var99, var96, var8, var10, var3);
                        um_a_55(var96, var8, var10, var3, var96, var6);
                    }
                }

                if (u_z_g_g && (var74 & '\uf000') == 4096) {
                    boolean var101 = (var74 & 2048) != 0;
                    var10 = var74 & 2047;
                    int var102 = u_as_a_g[var10];
                    if ((var10 = u_ab_c_g[var10] & 255) == 1 && u_i_n_g == 0) {
                        for (int var103 = 0; var103 < u_as_f[var61]; var103++) {
                            if (u_aaod_a[var61][var103].u_i_a_d == 0) {
                                u_aaod_a[var61][var103].um_b_126();
                                continue label510;
                            }
                        }
                        continue;
                    }

                    var102 += var5;
                    int var104 = u_ai_d_g[var10] + var62;
                    var2 = Math.min(4096, (1137 + u_i_af_g << 12) / var9);
                    var102 = 120 + (var102 * var1 >> 12);
                    var8 = u_i_i_g - (var104 * var1 >> 12);
                    int var105 = um_b_129(var74 & 2047);
                    if (u_ai_f_g[var105] == 0) {
                        um_a_52(var10 + 16, var2, var102, var8, var101 ? 1 : 0);
                    }
                }

                if (u_z_h_g && (var74 & '\uf000') == 16384) {
                    boolean var106 = (var74 & 2048) != 0;
                    var10 = var74 & 2047;
                    int var107 = u_as_a_g[var10];
                    var10 = u_ab_c_g[var10] & 255;
                    var107 += var5;
                    int var108 = u_ai_d_g[var10] + var62;
                    var2 = Math.min(4096, (1137 + u_i_af_g << 12) / var9);
                    var107 = 120 + (var107 * var1 >> 12);
                    var8 = u_i_i_g - (var108 * var1 >> 12);
                    int var109 = um_c_146(var74 & 2047);
                    if (u_ai_g_g[var109] == 0) {
                        um_a_52(var10 + 16, var2, var107, var8, var106 ? 1 : 0);
                    }
                }
            }

            if (var61 <= 12) {
                Object obj = null;
                short var111 = 0;
                obj = u_aaod_a[var61];
                var111 = u_as_f[var61];

                for (int var112 = 0; var112 < var111; var112++) {
                    ((UCls_d)((Object[])obj)[var112]).um_b_126();
                }
            }
        }

        um_n_202();
        if (u_od_a_g.u_i_f_d > 1 || (u_od_a_g.um_b_131(2) || u_od_a_g.um_b_131(1)) && u_od_a_g.u_i_g_d != 0) {
            um_n_202();
            short var113 = 268;
            int var114 = 238;
            int var115 = 51;
            int var116 = 1;
            u_graphics_a.clipRect(1 - u_i_bs, 51 - u_i_bt, 238, 268);

            for (int var117 = 0; var117 < 55; var117++) {
                var116 = UCls_b.u_as_a_b[512 - u_aai_d[var117][0] & 2047] << 4;
                var115 = UCls_b.u_as_a_b[u_aai_d[var117][0] & 2047] << 4;
                var114 = (60 - u_i_as_g + u_aai_d[var117][1]) / 10;
                if (u_aai_d[var117][0] >= 624 && u_aai_d[var117][0] <= 1416) {
                    u_graphics_a.setColor(u_i_aA_g);
                } else {
                    u_graphics_a.setColor(u_i_aB_g);
                }

                u_graphics_a.drawLine(
                    120 + (var116 * 20 >> 12), 170 + u_i_as_g + (var115 * 20 >> 12), 120 + u_i_bl + (var116 * var114 >> 12), 170 + u_i_as_g + (var115 * var114 >> 12)
                );
            }
        }
    }

    private static void um_a_74(UCls_d var0) {
        if (var0.u_z_a_d) {
            int var1;
            if ((var1 = var0.u_i_m - u_ai_J[0]) < 0) {
                var1 += u_i_m_g;
            }

            if ((var1 < 14 || var1 == 14 && var0.u_i_p < u_i_aj_g) && var0.um_a_41(var1)) {
                short var2 = u_as_f[var1];
                UCls_d[] var3 = u_aaod_a[var1];
                int var4 = 0;
                if (var2 < var3.length) {
                    while (var4 < var2 && var3[var4].u_i_p >= var0.u_i_p) {
                        var4++;
                    }

                    for (int var5 = var2; var5 > var4; var5--) {
                        var3[var5] = var3[var5 - 1];
                    }

                    var3[var4] = var0;
                    u_as_f[var1]++;
                }

                if (var0.u_i_a_d == 0 || var0.u_i_a_d == 4) {
                    u_aaod_b[var1][u_as_g[var1]] = var0;
                    u_as_g[var1]++;
                }
            }
        }
    }

    private static void um_v_216() {
        if (u_z_G) {
            u_i_u_g = u_i_n_g;
        }

        u_i_e_g = 200;
        u_i_ae_g = 426;
        u_i_as_g = 0;
        u_z_O = false;
        u_z_c_g = false;

        for (int var0 = 0; var0 < 2; var0++) {
            u_aod_b[var0].u_z_a_d = false;
        }

        if (u_z_E && u_i_b_g != 3) {
            u_od_c.u_z_a_d = false;
            u_od_b_g.u_z_a_d = false;
        }

        if (u_i_b_g != 1 && u_i_b_g != 0 && u_i_b_g != 6) {
            u_od_a_g.um_a_51(0, u_i_m_g - 12, 512, 0);
        } else if (u_i_b_g == 1) {
            if (u_i_u_g >= 2) {
                u_od_a_g.um_a_51(0, u_i_m_g - 12, 1023, 0);
            } else if (u_i_u_g == 1) {
                u_od_a_g.um_a_51(0, u_i_m_g - 12, 1023, 0);
            } else if (u_i_u_g == 0) {
                u_od_a_g.um_a_51(0, u_i_m_g - 2, 512, 0);
            }
        } else {
            u_od_a_g.um_a_51(0, u_i_m_g - 12, 1023, 0);
        }

        u_od_a_g.u_i_j_d = 0;
        u_od_a_g.u_i_k_d = 0;
        u_od_a_g.u_z_a_d = true;
        UCls_d.u_i_v = 0;
        UCls_d.u_i_y = -1;
        u_i_ag_g = 0;
        u_i_ah_g = -25;
        u_i_ai_g = u_od_a_g.u_i_m;
        u_i_aj_g = u_od_a_g.u_i_p - 1137;
        u_i_ak_g = u_od_a_g.u_i_o;
        u_i_al_g = 0;
        u_i_f_g = 0;
        u_i_g_g = 0;
        if (u_i_aj_g < 0) {
            u_i_aj_g += 1024;
            if (--u_i_ai_g < 0) {
                u_i_ai_g = u_i_ai_g + u_i_m_g;
            }
        }

        u_i_i_g = 200;
        u_i_S_g = 1024;
        u_i_c_g = 0;
        u_i_be = 0;
        u_i_bf = 0;
        u_i_bg = 0;
        u_z_d_g = false;
        u_i_ak_g = u_od_a_g.u_i_o;

        for (int var1 = 0; var1 < 5; var1++) {
            if (var1 < 3) {
                UCls_d.u_aai_a_d[var1][1] = 30 * u_i_aG >> 7;
            } else {
                UCls_d.u_aai_a_d[var1][1] = 20 * u_i_aG >> 7;
            }

            UCls_d.u_aai_a_d[var1][0] = UCls_d.u_aai_a_d[var1][1];
        }

        if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6)) {
            UCls_d.um_e_165();
        }

        if (u_i_b_g == 4) {
            u_i_p_g = 1;
        } else if (u_i_b_g == 3) {
            u_i_p_g = 0;
        } else {
            u_i_p_g = u_i_u_g;
        }

        u_i_by = u_i_p_g;
        um_W_32();
        u_j_g = 0L;

        for (int var2 = 0; var2 < u_ai_a_g.length; var2++) {
            u_ai_a_g[var2] = 0;
        }

        u_od_a_g.u_i_f_d = 0;
        UCls_d.u_i_x = 1;
        if (u_i_b_g == 4) {
            u_i_bj = 20;
        }

        if (u_i_b_g == 3 || u_i_b_g == 4 || u_i_b_g == 2 || u_i_b_g == 5) {
            u_od_a_g.um_a_51(0, u_i_m_g - 2, 1023, 0);
            u_od_a_g.u_i_g_d = 68266;
            u_j_h = 0L;
            u_od_a_g.u_i_f_d = 0;
        }

        u_i_bd = 0;
        u_z_x = false;

        for (int var3 = 0; var3 < 1; var3++) {
            u_ai_B[var3] = 0;
        }

        u_i_Z_g = 0;
        u_i_aa_g = 0;
        u_i_ap_g = u_i_ao_g;
        UCls_d.um_c_145();
        u_i_ab_g = 0;
        u_z_y = false;
        u_i_T_g = u_i_S_g;
        u_i_V_g = u_i_S_g;
        u_i_U_g = u_i_S_g;
        u_i_W_g = u_i_p_g;
        u_i_Y_g = UIfc_c.u_i_a_c;
        u_i_af_g = 0;
        um_m_198();
        u_i_q_g = 0;
        u_i_h_g = 0;
        u_i_am_g = 0;
        UCls_d.u_i_w = 0;
        UCls_d.u_i_A = 0;
        u_z_e_g = false;
        u_i_bW = -1;
        u_i_bX = -1;
        u_i_ca = 0;
    }

    private static void um_j_191(int var0) {
        u_aaj_a[var0][0] = System.currentTimeMillis();
    }

    private static void um_k_194(int var0) {
        long var1 = System.currentTimeMillis();
        u_aaj_a[var0][1] = u_aaj_a[var0][1] + (var1 - u_aaj_a[var0][0]);
    }

    private static void um_w_220() {
        if (u_i_b_g == 1 || u_i_b_g == 0) {
            if (u_ab_a_g[u_ai_W[u_i_bR]] > 0 && ++u_i_bR == u_ai_W.length) {
                u_z_c_g = true;
                u_i_p_g = 0;
                u_i_bR = 0;
                u_z_O = true;
            }

            if (u_ab_a_g[u_ai_X[u_i_bR]] > 0 && ++u_i_bR == u_ai_X.length) {
                u_z_c_g = true;
                u_i_p_g = 3;
                u_i_bR = 0;
                u_z_O = false;
            }
        }
    }

    private static void um_x_220() throws Exception {
        um_j_191(3);
        if ((u_i_bP != u_i_b_g || u_i_bQ != u_i_bU && u_i_b_g == 1) && u_i_a_g >= 100) {
            u_i_bP = u_i_b_g;
            String text = null;
            switch (u_i_b_g) {
                case 0:
                    text = "Game mode: NORMAL";
                    break;
                case 1:
                    u_i_bQ = u_i_bU;
                    text = "Game mode: CHALLENGE\t\t";
                    break;
                case 2:
                    text = "Game mode: DRAG RACE";
                    break;
                case 3:
                    text = "Game mode: TIME ATTACK";
                    break;
                case 4:
                    text = "Game mode: DUEL";
                    break;
                case 5:
                    text = "Game mode: FREE RIDE";
            }

            if (text != null) {
                System.out.println(text);
            }
        }

        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        if (u_z_n_g) {
            u_i_L_g = 273;
        } else {
            u_i_L_g = (u_i_H_g << 12) / 1000;
        }

        if (u_i_a_g >= 100 && (u_z_n_g || u_ab_a_g[18] > 0)) {
            if (u_z_n_g && u_z_c_g) {
                u_i_ce = 0;
            }

            UCls_b.um_i_190(0);
            if (u_i_b_g != 2 && u_i_b_g != 3 && u_i_b_g != 4 && u_i_b_g != 5 && u_i_b_g != 6 || u_i_a_g != 100 || !u_z_c_g || u_i_cd <= 2) {
                u_i_K_g = u_i_a_g;
                u_z_o = true;
                um_d_160(44);
            }

            um_d_157();
        }

        switch (u_i_a_g) {
            case 0:
                if (u_b_a_g == 0) {
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 0, 240, 320);
                    um_a_59(-1, -1, false);
                    if (UCls_b.u_ai_a_b[0] < 6) {
                        UCls_b.um_c_144();
                    }

                    u_b_a_g++;
                } else if (u_b_a_g == 1) {
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (!UCls_b.um_a_41(0)) {
                        u_b_a_g++;
                    }
                } else if (u_b_a_g > 2) {
                    u_i_a_g = -1;
                }
                break;
            case 1:
                u_graphics_a.setColor(0);
                u_graphics_a.fillRect(0, 0, 240, 320);
                u_aimage_b_g = new Image[21];
                if (u_b_a_g == 1) {
                    um_h_183();
                    UCls_b.um_a_78("/4");
                    u_image_b_g = UCls_b.um_a_39(0);
                    UCls_b.um_a_34();
                    u_j_f = 0L;
                    um_d_160(2);
                }

                u_b_a_g++;
                break;
            case 2:
                var1 = u_image_b_g.getWidth();
                var2 = u_image_b_g.getHeight() >> 1;
                um_b_136(0, 0, 240, 320);
                u_graphics_a.setColor(16777215);
                um_a_51(0, 0, 240, 320);
                um_b_136(240 - var1 >> 1, 320 - var2 >> 1, var1, var2);
                if (!u_z_q) {
                    u_graphics_a.drawImage(u_image_b_g, 240 - var1 >> 1, 320 - var2 >> 1, 20);
                } else {
                    u_graphics_a.drawImage(u_image_b_g, 240 - var1 >> 1, (320 - var2 >> 1) - var2, 20);
                }

                switch (u_i_ac_g) {
                    case 1:
                        um_R_27();
                        InGamePromotion.um_a_104(GloftSORA.u_gloftSORA_a, GloftSORA.u_og_a, 240, 320);
                        break;
                    case 2:
                        UCls_b.um_a_78("/1");
                        break;
                    case 3:
                        UCls_b.um_a_48(0, -1, -1);
                        break;
                    case 4:
                        um_j_190();
                        UCls_b.um_a_34();
                        break;
                    case 5:
                        UCls_b.um_a_78("/3");
                        break;
                    case 6:
                        UCls_b.um_c_147(2);
                        if (u_str_h_g == null || u_str_i_g == null) {
                            u_str_h_g = (u_str_h_g = UCls_b.um_a_38(10)).toUpperCase();
                            u_str_i_g = (u_str_i_g = UCls_b.um_a_38(11)).toUpperCase();
                        }

                        UCls_b.um_a_34();
                    case 7:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    default:
                        break;
                    case 8:
                        UCls_b.um_a_78("/5");
                        u_aoa_a[37] = um_a_69(37, true, 0, -1);
                        break;
                    case 9:
                        um_b_134(0, 0);
                        u_aoa_b[0].um_a_51(1, 0, -1, -1);
                        u_aoa_b[0].um_a_51(2, 0, -1, -1);
                        u_aoa_b[0].um_a_51(3, 0, -1, -1);
                        u_aoa_b[0].um_a_34();
                }

                u_j_f = u_j_f + u_i_L_g;
                if (u_i_ac_g <= 13) {
                    u_i_ac_g++;
                } else if (u_j_f > 14336L) {
                    if (!u_z_q) {
                        u_z_q = true;
                        u_j_f = 0L;
                    } else {
                        u_str_a_g = UCls_b.um_a_38(9);
                        um_a_44(12, 51);
                        u_image_b_g = null;
                        u_j_f = System.currentTimeMillis() + 6000L;
                    }
                }
            case 3:
            case 5:
            case 9:
            case 10:
            case 11:
            case 16:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 48:
            case 49:
            case 50:
            case 53:
            case 54:
            case 55:
            case 56:
            case 58:
            case 63:
            case 64:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 96:
            case 97:
            case 98:
            case 102:
            default:
                break;
            case 4:
            case 7:
                (u_ab_f_g = new byte[20])[0] = 0;
                u_ab_f_g[11] = 21;
                u_ab_f_g[12] = 32;
                u_ab_f_g[13] = 23;
                u_ab_f_g[14] = 24;
                u_ab_f_g[15] = 25;
                u_ab_f_g[3] = 21;
                u_ab_f_g[5] = 23;
                u_ab_f_g[6] = 25;
                u_ab_f_g[7] = 24;
                u_ab_f_g[9] = 32;
                u_ab_f_g[16] = 0;
                u_ab_f_g[18] = 25;
                u_ab_f_g[19] = 26;
                um_k_193();
                InGamePromotion.um_a_79(u_str_a_g, 0);
                u_z_r = false;
                um_i_187();
                um_d_160(6);
                break;
            case 6:
            case 8:
                byte var4 = 0;

                for (int var5 = 0; var5 != u_ab_f_g.length; var5++) {
                    if (u_ab_a_g[var5] < 0) {
                        var4 = u_ab_f_g[var5];
                    }
                }

                InGamePromotion.um_a_93(u_graphics_a);
                if (InGamePromotion.um_a_41(var4)) {
                    u_ab_f_g = null;
                    um_a_44(12, 18);
                }
                break;
            case 12:
                u_graphics_a.setColor(16755200);
                u_graphics_a.setClip(0, 0, 240, 320);
                u_graphics_a.fillRect(0, 0, 240, 320);
                UCls_b.um_c_144();
                if (u_b_a_g == 0) {
                    if (u_i_J_g != 51) {
                        um_G_13();
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 240, 320);
                        u_graphics_a.fillRect(0, 0, 240, 320);
                    }

                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    if (u_i_J_g != 51) {
                        um_G_13();
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 240, 320);
                        u_graphics_a.fillRect(0, 0, 240, 320);
                    }

                    u_i_ad_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_i_J_g != 51) {
                        um_c_152(120, 320, u_i_ac_g, u_i_J_g == 59 ? 30 : 21);
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 240, 320);
                        u_graphics_a.fillRect(0, 0, 240, 320);
                        u_aoa_b[0].um_a_40(1);
                        if ((u_i_bS = u_i_bS + u_i_L_g) < 7168) {
                            u_aoa_b[0].um_a_98(u_graphics_a, u_str_h_g, 120, 160, 3);
                        } else {
                            u_aoa_b[0].um_a_98(u_graphics_a, u_str_i_g, 120, 160, 3);
                        }
                    }

                    if (u_z_A) {
                        if (um_d_160() && System.currentTimeMillis() >= u_j_f && u_i_bS >= 14336) {
                            um_d_157();
                            um_f_174();
                            u_j_f = 0L;
                        }
                    } else if (um_b_127()) {
                        if (u_i_J_g == 59) {
                            if ((u_z_u || !um_a_106(true)) && (!u_z_u || !um_b_142(true))) {
                                break;
                            }
                        } else if (u_i_J_g != 51 && u_i_J_g != 20) {
                            UCls_b.um_a_49(0, 0, 1);
                        }

                        if (u_i_J_g != 51) {
                            u_z_t = true;
                        }

                        um_d_157();
                        um_f_174();
                        u_aoa_a[8].um_a_51(0, 0, -1, -1);
                        u_aoa_a[8].um_a_34();
                    }
                }
                break;
            case 13:
                UCls_b.um_c_144();
                if (u_b_a_g == 0) {
                    um_G_13();
                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    um_G_13();
                    u_i_ad_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_z_b_g) {
                        if (Runtime.getRuntime().freeMemory() < 500000L) {
                            System.gc();
                        }

                        u_i_ac_g = 0;
                        u_i_ad_g = 0;
                        u_z_b_g = false;
                    }

                    um_c_152(120, 320, u_i_ac_g, 14);
                    if (um_a_106(false)) {
                        um_d_157();
                        um_f_174();
                    }
                }
                break;
            case 14:
                UCls_b.um_c_144();
                if (u_b_a_g == 0) {
                    um_G_13();
                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    um_G_13();
                    u_i_ad_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_z_b_g) {
                        if (Runtime.getRuntime().freeMemory() < 500000L) {
                            System.gc();
                        }

                        u_i_ac_g = 0;
                        u_i_ad_g = 0;
                        u_z_b_g = false;
                    }

                    um_c_152(120, 320, u_i_ac_g, 9);
                    if (um_b_142(false)) {
                        um_d_157();
                        um_f_174();
                    }
                }
                break;
            case 15:
                u_oa_b = null;
                um_G_13();
                um_k_193();
                um_f_174();
                break;
            case 17:
                um_b_136(0, 0, 240, 320);
                if (u_i_G_g % 8 == 0 || u_i_G_g % 8 == 4 || u_z_b_g) {
                    int[] ints = new int[4];
                    u_oa_b.um_a_123(ints, 0, 0, 0, 0);
                    u_oa_b.um_a_94(u_graphics_a, 0, -ints[0], -ints[1], 0);
                }

                if (u_i_G_g % 8 == 0 || u_z_b_g) {
                    u_aoa_b[0].um_a_40(2);
                    um_a_53(19, 0, 120, 270, 33);
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    if (u_oa_b != null) {
                        u_oa_b.um_b_126();
                        u_oa_b = null;
                    }

                    um_d_160(18);
                    um_d_157();
                }

                u_z_b_g = false;
                break;
            case 18:
                try {
                    um_n_203(0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 40:
                if (u_z_u && u_i_b_g == 0) {
                    u_i_bk = u_i_dp;
                    u_z_g_g = true;
                    u_z_h_g = true;
                    u_z_F = false;
                    u_z_E = true;
                    u_i_n_g = 5;
                    u_i_b_g = 0;
                } else {
                    label1409: {
                        if (u_i_b_g != 3) {
                            if (u_i_b_g == 1) {
                                u_i_bk = 0;
                                u_z_g_g = true;
                                u_z_h_g = true;
                                u_z_F = false;
                                u_z_E = true;
                                u_i_n_g = 5;
                                u_i_b_g = 1;
                                break label1409;
                            }

                            if (u_i_b_g == 6) {
                                u_i_bk = 0;
                                u_z_g_g = true;
                                u_z_h_g = true;
                                u_z_F = false;
                                u_z_E = true;
                                u_i_n_g = 5;
                                u_i_b_g = 6;
                                break label1409;
                            }
                        }

                        u_i_bk = 0;
                        u_z_g_g = true;
                        u_z_h_g = true;
                        u_z_F = false;
                        u_z_E = false;
                        u_i_n_g = 0;
                    }
                }

                if (u_i_b_g != 1) {
                    um_B_3();
                }

                if (UCls_b.u_ai_a_b[0] == 0 || !UCls_b.um_a_41(0)) {
                    UCls_b.um_f_174(0);
                }

                u_ab_g_g[1] = (byte)u_i_bY;
                u_ab_g_g[0] = (byte)u_i_w_g;
                u_ab_g_g[2] = 0;
                u_ab_g_g[5] = (byte)((u_ab_g_g[5] + 1) % 3);
                byte var8 = u_ab_g_g[1];
                byte var9 = u_ab_g_g[2];
                u_ai_y[0] = u_aaai_a[var8][var9][6];
                u_ai_y[1] = u_aaai_a[var8][var9][7];
                u_ai_y[2] = u_aaai_a[var8][var9][8];
                if (u_i_bk <= 0) {
                    u_i_bk = u_aaai_a[var8][var9][9];
                }

                u_i_aG = u_aaai_a[var8][var9][5];
                u_str_d_g = UCls_b.um_a_38(u_aai_a_g[var8][1]);
                u_ai_Z = new int[u_i_bk];
                u_i_cb = 0;
                um_G_13();
                u_i_ad_g = 0;
                um_a_44(15, 41);
                break;
            case 41:
                UCls_b.um_c_144();
                if (u_z_n_g) {
                    um_c_152(120, 320, u_i_ac_g, 23);
                }

                if (u_b_a_g == 0) {
                    if (u_i_ad_g == 0) {
                        um_c_152(120, 320, u_i_ac_g, 23);
                        u_b_a_g++;
                        u_i_ad_g = 0;
                    }
                } else {
                    um_c_152(120, 320, u_i_ac_g, 23);
                    if (um_c_145()) {
                        u_aoa_a[56].um_a_51(0, 0, -1, -1);
                        u_aoa_a[56].um_a_34();
                        um_d_160(103);
                        u_z_l_g = true;
                    }
                }
                break;
            case 42:
                if (u_aoa_a[37] == null) {
                    u_graphics_a.setColor(16755200);
                    um_a_59(-1, -1, false);
                    um_G_13();
                }

                if (u_aoa_a[37] != null) {
                    um_G_13();
                }

                if (u_b_a_g == 1) {
                    um_l_196();
                    if (u_aoa_a[37] == null) {
                        UCls_b.um_a_78("/5");
                        um_a_67(37, true);
                        UCls_b.um_a_34();
                    }

                    u_str_d_g = null;
                    if (u_i_J_g == 40) {
                        um_d_160(40);
                        u_i_J_g = -1;
                        UCls_b.um_a_78("/3");
                        UCls_b.um_c_147(0);
                        UCls_b.um_a_34();
                    } else if (!u_z_c_g) {
                        um_a_44(12, 18);
                    } else {
                        um_a_44(12, 59);
                    }

                    if (u_aoa_a[37] == null) {
                        UCls_b.um_a_78("/5");
                        um_a_67(37, true);
                        u_aoa_a[37].um_a_34();
                    }
                } else if (!UCls_b.um_a_41(0)) {
                    u_b_a_g++;
                }
                break;
            case 43:
                um_A_1();
                um_a_59(-1, -1, false);
                if (u_z_n_g) {
                    um_d_160(44);
                    um_d_157();
                } else {
                    um_d_160(u_i_K_g);
                    um_d_157();
                }
                break;
            case 44:
                um_z_224();
                break;
            case 45:
                if (u_z_o) {
                    u_z_b_g = true;
                }

                um_a_59(17, 16, false);
                if (u_z_b_g) {
                    if (u_z_n_g || u_z_o) {
                        um_u_214();
                        um_o_202();
                    }

                    u_ai_x[1] = 0;
                    u_az_a_g[1] = true;
                    u_z_b_g = false;
                }

                if (u_az_a_g[1]) {
                    um_b_136(0, 0, 240, 320);
                    var3 = um_a_50(2, 0, 17, 16);
                    var3 += 7;
                    if (u_ai_x[0] == 2) {
                        u_aoa_b[0].um_a_40(1);
                        um_a_53(u_ai_p[u_ai_x[0]], 0, 120, var3, 3);
                    } else if (u_ai_x[0] != 2) {
                        u_aoa_b[0].um_a_40(1);
                        um_a_53(11, 0, 126, var3, 3);
                    }

                    var3 += 22;
                    u_aoa_b[0].um_a_40(1);

                    for (int var10 = 0; var10 < 2; var10++) {
                        if (var10 == u_ai_x[1]) {
                            u_aoa_b[0].um_a_40(2);
                        } else {
                            u_aoa_b[0].um_a_40(1);
                        }

                        if (u_ai_x[0] == 2) {
                            um_a_85(var10 == 0 ? UCls_b.um_a_38(4) : UCls_b.um_a_38(9), 0, 6, var3 + 15 * var10, 6);
                            um_a_85(var10 == 0 ? UCls_b.um_a_38(u_z_w ? 54 : 55) : UCls_b.um_a_38(u_z_i_g ? 54 : 55), 0, 234, var3 + var10 * 15, 10);
                        } else {
                            um_a_53(var10 == 0 ? 13 : 14, 0, 120, var3 + 15 * var10, 3);
                        }
                    }

                    u_az_a_g[1] = false;
                }

                if (u_ab_a_g[19] > 0) {
                    um_d_160(44);
                } else {
                    if (u_ai_x[0] == 1 && u_ai_x[1] != 0) {
                        u_z_t = false;
                    } else {
                        u_z_t = true;
                    }

                    if (um_a_57(1, 2, 11, 12, true)) {
                        u_z_t = true;
                        if (u_ai_x[1] == 0) {
                            um_d_160(44);
                        } else {
                            u_z_O = false;
                            u_z_c_g = false;
                            if (u_ai_x[0] == 4) {
                                um_d_160(42);
                            } else if (u_ai_x[0] == 5) {
                                um_d_160(0);
                            } else if (u_ai_x[0] == 1) {
                                u_i_dK = 0;
                                u_i_y_g = 0;
                                u_i_z_g = 0;
                                u_i_A_g = 0;
                                u_i_dJ = 0;
                                u_ai_Z[0] = 0;
                                u_od_a_g.u_i_B = -1;
                                um_v_216();
                                um_a_59(-1, -1, false);
                                u_i_r_g = 0;
                                um_C_5();
                                um_d_162(u_i_cC, u_i_v_g);
                                if (u_i_b_g == 1) {
                                    u_i_ca = 0;
                                }

                                um_d_160(103);
                                u_z_l_g = true;
                            }
                        }
                    }
                }
                break;
            case 46:
                if (u_z_b_g) {
                    UCls_b.um_f_174(0);
                    um_u_214();
                    u_ai_x[1] = 1;
                    u_az_a_g[1] = true;
                    u_z_b_g = false;
                }

                if (u_az_a_g[1]) {
                    um_b_136(0, 0, 240, 320);
                    var3 = um_a_50(3, 0, -1, 16);
                    var3 += 15;
                    um_a_59(-1, 16, false);
                    um_a_120(um_a_116(UCls_b.um_b_132(28), 0, 240), 0, 120, var3, 3);
                    var3 += 22;

                    for (int var11 = 0; var11 < 2; var11++) {
                        if (var11 == u_ai_x[1]) {
                            u_aoa_a[36].um_a_94(u_graphics_a, 0, 50, var3 + 2 + var11 * 15, 0);
                            u_aoa_b[0].um_a_40(2);
                        } else {
                            u_aoa_b[0].um_a_40(1);
                        }

                        um_a_53(var11 == 0 ? 13 : 14, 0, 120, var3 + 15 * var11, 3);
                    }

                    u_az_a_g[1] = false;
                }

                u_z_t = u_ai_x[1] == 0;
                if (um_a_57(1, 2, 11, 12, true)) {
                    u_z_t = true;
                    if (u_ai_x[1] == 0) {
                        um_d_160(42);
                    } else {
                        um_v_216();
                        um_d_160(103);
                        u_z_l_g = true;
                    }
                }
                break;
            case 47:
                if (u_z_o) {
                    u_z_b_g = true;
                }

                if (u_z_b_g) {
                    um_a_59(17, -1, false);
                    if (u_z_o) {
                        u_ai_x[1] = 0;
                    }

                    if (u_z_n_g || u_z_o) {
                        um_u_214();
                        um_o_202();
                    }

                    u_az_a_g[1] = true;
                    u_z_b_g = false;
                }

                if (u_az_a_g[1]) {
                    byte[] bytes = null;
                    if (u_ai_x[1] == 0) {
                        bytes = UCls_b.um_b_132(22);
                    }

                    bytes = um_a_116(bytes, 0, 230);
                    var2 = 0;

                    for (int var13 = 0; var13 < bytes.length; var13++) {
                        if (bytes[var13] == 10) {
                            var2++;
                        }
                    }

                    u_z_b_g = true;
                    u_z_b_g = false;
                    um_b_136(0, 0, 240, 320);
                    var3 = um_a_50(var2, 0, 17, -1);
                    var3 += 7;
                    u_aoa_b[0].um_a_40(1);
                    um_a_53(u_ai_p[u_ai_x[0]], 0, 120, var3, 3);
                    var3 += var2 * 15 / 2 + 15;
                    u_aoa_b[0].um_a_40(1);
                    um_a_118(bytes, 0, 6, var3, 6);
                    u_az_a_g[1] = false;
                }

                int var14 = u_i_G_g % 6 - 3;
                var1 = u_aoa_a[36].um_c_146(1);
                var2 = u_aoa_a[36].um_b_129(0);
                var14 = var14 > 0 ? var14 : -var14;
                u_graphics_a.setColor(0);
                if (u_ai_x[1] >= 1) {
                    u_graphics_a.fillRect(0, 160 - var1, var2 << 1, var1 * 3);
                    u_aoa_a[36].um_a_94(u_graphics_a, 1, 12 - var14, 160, 1);
                }

                if ((u_ab_a_g[13] < 0 || u_ab_a_g[5] < 0) && u_ai_x[1] >= 1) {
                    u_ai_x[1]--;
                    u_az_a_g[1] = true;
                }

                if ((u_ab_a_g[14] < 0 || u_ab_a_g[7] < 0) && u_ai_x[1] < 0) {
                    u_ai_x[1]++;
                    u_az_a_g[1] = true;
                }

                if (u_ab_a_g[19] > 0) {
                    um_g_180();
                }
                break;
            case 51:
                try {
                    um_J_19();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 52:
                try {
                    um_Q_26();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
            case 57:
                um_F_11();
                break;
            case 59:
                um_l_197(0);
                break;
            case 60:
                um_T_29();
                break;
            case 61:
                um_U_30();
                break;
            case 62:
                um_y_222();
                break;
            case 65:
                try {
                    um_x_221(0);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                break;
            case 66:
                try {
                    um_s_211(0);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
                break;
            case 67:
                try {
                    um_v_217(0);
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
                break;
            case 68:
                try {
                    um_p_205(0);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                break;
            case 69:
                try {
                    um_L_21();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                break;
            case 76:
                um_G_14(0);
                break;
            case 77:
                um_H_16(0);
                break;
            case 78:
                um_m_199(0);
                break;
            case 79:
                try {
                    um_M_22();
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                break;
            case 85:
                try {
                    um_y_223(0);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                break;
            case 95:
                try {
                    um_K_20();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                break;
            case 99:
                try {
                    um_O_24();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                break;
            case 100:
                um_w_220();
                u_i_dH = 0;
                u_z_L = true;
                if (!u_z_c_g) {
                    u_z_c_g = u_od_a_g.u_i_r > u_i_bk;
                }

                if (!u_z_c_g && u_od_a_g.u_i_f_d != -1 && (u_i_b_g == 3 || u_i_b_g == 4 || u_i_b_g == 5)) {
                    u_i_bd = u_i_bd + u_i_H_g;
                }

                if (u_i_bh >= 0 && (u_i_bh = u_i_bh - u_i_L_g) < 0) {
                    for (int var26 = 0; var26 < u_ai_f_g.length; var26++) {
                        u_ai_f_g[var26] = 0;
                    }

                    if (UCls_b.um_a_41(0)) {
                        UCls_b.um_f_174(0);
                    }

                    UCls_b.um_a_49(u_i_bZ, 0, 1);
                }

                if (u_i_ab_g > 0) {
                    if ((u_i_ab_g = u_i_ab_g - u_i_L_g) > 0 && !u_z_c_g) {
                        u_i_L_g /= 3;
                        u_z_y = true;
                    } else {
                        u_i_ab_g = 0;
                        u_z_b_g = true;
                        u_z_y = false;
                    }
                }

                if (u_i_aa_g > 0 && (u_i_aa_g = u_i_aa_g - u_i_L_g) <= 0) {
                    var2 = 0;

                    while (0 > u_ai_o[var2] && var2 < u_ai_o.length - 1) {
                        var2++;
                    }

                    u_i_c_g = u_i_c_g + u_ai_o[var2];
                    u_ai_a_g[13] = u_ai_a_g[13] + u_ai_o[var2];
                    u_i_Z_g = 0;
                }

                if (u_i_af_g > 0 && (u_i_af_g = u_i_af_g - (200 * u_i_L_g >> 12)) < 0) {
                    u_i_af_g = 0;
                }

                um_j_191(0);
                u_i_s_g = -1;
                u_i_t_g = -1;
                um_i_188(u_i_L_g);
                um_g_180(u_i_L_g);
                um_k_194(0);
                if (!u_z_c_g) {
                    if (u_i_b_g == 1) {
                        um_D_7();
                    }

                    if (u_od_a_g.u_i_r > u_i_bk) {
                        if (u_i_b_g == 0) {
                            u_z_O = um_e_166();
                        } else if (u_i_b_g == 5) {
                            u_i_dI = (u_ai_Z[0] * 1000 >> 12) + u_i_dJ;
                            u_i_dJ = 0;
                            if (u_ai_aF[u_i_bY] >= u_i_dI) {
                                u_z_O = true;
                            } else {
                                u_z_O = false;
                            }
                        } else if (u_i_b_g == 3) {
                            uu_i_dI = u_ai_Z[0] * 1000 >> 12;
                            if (u_ai_ax[u_i_bY] >= uu_i_dI) {
                                u_z_O = true;
                            } else {
                                u_z_O = false;
                            }
                        } else if (u_i_b_g == 2) {
                            u_i_y_g = u_i_y_g + u_i_z_g;
                            u_i_z_g = 0;
                            if (u_ai_aE[u_i_bY] <= u_i_y_g) {
                                u_z_O = true;
                            } else {
                                u_z_O = false;
                            }
                        } else if (u_i_b_g == 4) {
                            uu_i_dJ = u_od_a_g.u_i_z;
                            if (u_ai_aC[u_i_bY] <= uu_i_dJ) {
                                u_z_O = true;
                            } else {
                                u_z_O = false;
                            }
                        } else if (u_i_b_g == 6) {
                            u_i_dK /= 1000;
                            if (u_ai_aG[u_i_bY] <= u_i_dK && u_i_p_g == 0) {
                                u_z_O = true;
                            } else {
                                u_z_O = false;
                            }
                        }

                        um_E_9();
                    }
                }

                if (!u_z_c_g && u_od_a_g.u_i_r > 0) {
                    var2 = u_ai_Z[u_od_a_g.u_i_r - 1] * 1000 >> 12;
                    u_ai_Z[u_od_a_g.u_i_r - 1] = u_ai_Z[u_od_a_g.u_i_r - 1] + u_i_L_g;
                    var3 = u_ai_Z[u_od_a_g.u_i_r - 1] * 1000 >> 12;
                    if (u_i_A_g == 0) {
                        var2 %= 11000;
                        var3 %= 11000;
                        if (var2 % 5000 > var3 % 5000) {
                            u_i_A_g = 1;
                        }
                    }

                    if (u_i_A_g == 1) {
                        var2 %= 11000;
                        var3 %= 11000;
                        if (var2 % 9000 > var3 % 9000) {
                            u_i_A_g = 2;
                            if (u_od_a_g.u_i_g_d != 0) {
                                u_i_dJ += 10000;
                            }
                        }
                    }

                    if (u_i_A_g == 2) {
                        var2 %= 11000;
                        var3 %= 11000;
                        if (var2 % 11000 > var3 % 11000) {
                            u_i_A_g = 0;
                        }
                    }

                    if (u_od_a_g.u_i_r == 1) {
                        u_i_cb = u_i_cb + u_i_L_g;
                    }
                }

                if (u_od_a_g.u_i_s != u_od_a_g.u_i_r && u_od_a_g.u_i_r > 1) {
                    var2 = u_ai_Z[u_od_a_g.u_i_r - 2];
                    if (u_i_cb > var2) {
                        u_i_cb = var2;
                    }
                }

                um_W_32();
                if (u_z_c_g) {
                    u_i_T_g = u_i_S_g;
                    u_i_U_g = u_i_S_g;
                    u_i_V_g = u_i_S_g;
                } else {
                    label1427: {
                        if (u_z_y || UCls_d.u_i_A > 0) {
                            label1053: {
                                u_i_T_g = u_i_S_g;
                                if (u_z_y) {
                                    if ((var2 = u_i_T_g - u_i_U_g) > 0) {
                                        u_i_U_g = u_i_U_g + u_i_L_g * var2 / u_i_ab_g;
                                    }

                                    if (u_i_U_g <= u_i_T_g) {
                                        break label1053;
                                    }
                                }

                                u_i_U_g = u_i_T_g;
                            }

                            if (UCls_d.u_i_A <= 0) {
                                u_i_V_g = u_i_T_g;
                                break label1427;
                            }

                            if ((var2 = u_i_V_g - u_i_T_g) > 0) {
                                var2 = (var2 << 12) / UCls_d.u_i_A;
                                u_i_V_g = u_i_V_g - (var2 * u_i_L_g >> 12);
                            }

                            if (u_i_V_g >= u_i_T_g) {
                                break label1427;
                            }
                        } else if (u_i_T_g != u_i_S_g) {
                            u_i_T_g = u_i_S_g;
                        } else {
                            u_i_U_g = u_i_T_g;
                        }

                        u_i_V_g = u_i_T_g;
                    }
                }

                um_j_191(1);
                um_u_214();
                um_k_194(1);
                um_j_191(2);
                um_o_202();
                um_k_194(2);
                if (u_i_h_g > 0) {
                    if ((u_i_h_g = u_i_h_g - u_i_L_g) < 0) {
                        u_i_h_g = 0;
                    }

                    u_i_ae_g = (var1 = u_ai_S[u_od_a_g.u_i_f_d]) + (u_i_ae_g - var1) * u_i_h_g / 6144;
                    u_i_e_g = (var1 = u_ai_T[u_od_a_g.u_i_f_d]) + (u_i_e_g - var1) * u_i_h_g / 6144;
                    u_i_as_g = (var1 = u_ai_U[u_od_a_g.u_i_f_d]) + (u_i_as_g - var1) * u_i_h_g / 6144;
                }

                if (u_z_c_g) {
                    if (u_i_b_g != 1 && u_i_b_g != 0) {
                        um_a_66(u_i_b_g, u_z_O);
                    } else {
                        um_n_202();
                        u_graphics_a.setColor(16777215);
                        if (u_z_O) {
                            u_aoa_b[0].u_i_b = 1;
                            if (u_i_b_g != 1) {
                                u_aoa_a[58].um_a_94(u_graphics_a, u_i_p_g, 120, 160, 0);
                            }
                        } else {
                            u_aoa_b[0].u_i_b = 1;
                            u_aoa_a[58].um_a_94(u_graphics_a, u_i_p_g, 120, 160, 0);
                        }

                        if (u_j_g == 0L && u_z_w && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(u_i_bZ, 0, 1);
                        }

                        if (u_od_a_g.u_i_g_d == 0) {
                            if (!UCls_b.um_a_41(0) && u_j_g > 20480L || u_j_g > 40960L) {
                                UCls_b.um_f_174(0);
                                if (!u_z_O && !u_z_u) {
                                    um_d_160(42);
                                    break;
                                }

                                if (u_i_b_g == 1) {
                                    if (++u_i_cK < 2) {
                                        um_B_3();
                                        u_z_l_g = true;
                                    } else {
                                        um_d_160(42);
                                    }
                                } else {
                                    um_d_160(42);
                                }
                                break;
                            }

                            u_j_g = u_j_g + u_i_L_g;
                        }
                    }
                }

                if (u_i_a_g != 103) {
                    u_z_b_g = false;
                }

                if (u_i_b_g != 2 && u_i_b_g != 3 && u_i_b_g != 4 && u_i_b_g != 5 && u_i_b_g != 6 || u_i_a_g != 100 || !u_z_c_g || u_i_cd <= 2) {
                    um_s_210();
                }
                break;
            case 101:
                um_m_198();
                um_u_214();
                if ((u_i_bi = u_i_bi - u_i_L_g) <= 0) {
                    u_ab_a_g[15] = 0;
                    u_z_d_g = false;
                    u_i_d_g = 819;
                    um_a_44(104, 100);
                    if (u_ab_g_g[4] == 1) {
                        var1 = 1;
                    } else {
                        var1 = u_i_c_g / 2;
                    }

                    u_i_c_g -= var1;
                    u_ai_a_g[14] = u_ai_a_g[14] - var1;
                    u_ai_a_g[15]++;
                }
                break;
            case 103:
                um_w_220();
                if (u_i_bf >= 3) {
                    u_i_be = u_i_be + u_i_L_g;
                }

                UCls_d.um_a_40(u_i_L_g);
                byte var27 = -1;
                u_i_bh = 0;
                u_od_a_g.u_i_o = 200;
                switch (u_i_bf) {
                    case 0:
                        u_ai_Z = null;
                        u_ai_Z = new int[u_i_bk];
                        u_i_cb = 0;

                        for (int var28 = 0; var28 < u_i_aJ; var28++) {
                            u_ai_f_g[var28] = 0;
                        }

                        for (int var29 = 0; var29 < u_i_aK; var29++) {
                            u_ai_g_g[var29] = 0;
                        }

                        u_i_bh = 0;
                        u_i_bf++;
                        u_i_X_g = UIfc_c.u_i_a_c;
                        um_B_3();
                        if (u_i_b_g == 1 || u_i_b_g == 0 || u_i_b_g == 6) {
                            u_i_aj_g = u_i_aj_g + (um_a_33() << 12 >> 12);
                        }

                        while (u_i_aj_g >= 1024) {
                            u_i_aj_g -= 1024;
                            if (++u_i_ai_g >= u_i_m_g) {
                                u_i_ai_g = u_i_ai_g - u_i_m_g;
                            }
                        }

                        while (u_i_aj_g < 0) {
                            u_i_aj_g += 1024;
                            if (--u_i_ai_g < 0) {
                                u_i_ai_g = u_i_ai_g + u_i_m_g;
                            }
                        }
                        break;
                    case 1:
                        if (UCls_b.um_a_41(0)) {
                            UCls_b.um_f_174(0);
                        }

                        UCls_b.um_a_49(u_i_bZ, 0, 1);
                        u_i_bf++;
                        u_i_R_g = 0;
                        break;
                    case 2:
                        u_i_bf++;
                        u_i_R_g = 0;
                        u_i_be = 0;
                        break;
                    case 3:
                        u_i_ae_g = 426;
                        u_od_a_g.u_i_B = -1;
                        u_i_ai_g = u_od_a_g.u_i_m;
                        if ((u_i_aj_g = u_od_a_g.u_i_p - 1137) < 0) {
                            u_i_aj_g += 1024;
                            if (--u_i_ai_g < 0) {
                                u_i_ai_g = u_i_ai_g + u_i_m_g;
                            }
                        }

                        if ((var2 = (u_i_be << 12) / 20480) > 4096) {
                            var2 = 4096;
                        }

                        int var30;
                        var2 = (var30 = 4096 - var2) * var30 >> 12;
                        if (u_i_b_g == 1 || u_i_b_g == 0 || u_i_b_g == 6) {
                            u_i_aj_g = u_i_aj_g + (um_a_33() * var2 >> 12);
                        }

                        while (u_i_aj_g >= 1024) {
                            u_i_aj_g -= 1024;
                            if (++u_i_ai_g >= u_i_m_g) {
                                u_i_ai_g = u_i_ai_g - u_i_m_g;
                            }
                        }

                        while (u_i_aj_g < 0) {
                            u_i_aj_g += 1024;
                            if (--u_i_ai_g < 0) {
                                u_i_ai_g = u_i_ai_g + u_i_m_g;
                            }
                        }

                        if (u_i_ae_g < 426) {
                            u_i_ae_g = 426;
                        }

                        if (u_od_a_g.u_i_f_d != -1) {
                            u_od_a_g.u_i_f_d = 0;
                        }

                        if (u_i_be <= 20480 && um_a_33() != 0) {
                            if (u_i_b_g != 1 && u_i_b_g != 0 && u_i_b_g != 6) {
                                u_i_be = 0;
                                u_i_bf = ++u_i_bf + 1;
                                u_i_R_g = 0;
                                var27 = 0;
                            }
                            break;
                        }

                        if (u_ab_g_g[4] == 0) {
                            u_i_U_g = 4096;
                            u_i_S_g = 4096;
                        }

                        u_i_be = 0;
                        u_i_bf++;
                        u_i_R_g = 0;
                        break;
                    case 4:
                        u_i_ae_g = 426;
                        if (u_i_bg < 3276) {
                            if (u_i_T_g < u_i_U_g) {
                                u_i_be = 0;
                                if ((u_i_T_g = u_i_T_g + (u_i_L_g >> 1)) > u_i_U_g) {
                                    u_i_T_g = u_i_U_g;
                                }

                                u_i_V_g = u_i_T_g;
                            }

                            u_i_bg = u_i_bg + (u_i_L_g >> 1);
                        } else {
                            if (u_i_be <= 0 || (u_str_f_g != null || u_str_g_g != null) && u_i_ca <= 1) {
                                break;
                            }

                            u_i_be = 0;
                            if (u_i_b_g != 1 && u_i_b_g != 0 && u_i_b_g != 6) {
                                u_i_bf = 5;
                                UCls_b.um_b_134(7, 0);
                                UCls_b.um_a_49(7, 0, 1);
                                u_i_R_g = 0;
                                break;
                            }

                            u_i_bf++;
                            UCls_b.um_b_134(7, 0);
                            UCls_b.um_a_49(7, 0, 1);
                            u_i_R_g = 0;
                        }
                        break;
                    case 5:
                        u_i_ae_g = 426;
                        var27 = 0;
                        if (u_i_be <= 4096) {
                            break;
                        }

                        u_i_be = 0;
                        u_i_bf++;
                        UCls_b.um_f_174(0);
                        UCls_b.um_a_49(7, 0, 1);
                        Thread.sleep(100L);
                        u_i_R_g = 0;
                    case 6:
                        u_i_ae_g = 426;
                        var27 = 1;
                        if (u_i_be <= 4096) {
                            break;
                        }

                        u_i_be = 0;
                        u_i_bf++;
                        UCls_b.um_a_49(7, 0, 1);
                        u_i_R_g = 0;
                    case 7:
                        if (u_od_a_g.u_i_f_d != -1) {
                            u_od_a_g.u_i_f_d = 1;
                        }

                        var27 = 2;
                        if (u_i_be > 4096) {
                            u_i_be = 0;
                            u_i_bf++;
                            UCls_b.um_a_49(8, 0, 1);
                            u_i_R_g = 0;
                            var27 = -1;
                        }
                        break;
                    case 8:
                        um_t_212();
                        var27 = -1;
                        if (u_i_b_g == 1 || u_i_b_g == 4 || u_i_b_g == 0 || u_i_b_g == 2 || u_i_b_g == 6) {
                            u_od_a_g.u_i_g_d = 0;
                        }

                        u_i_bh = 3000;
                        if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                            u_od_a_g.um_h_185(7);
                        }

                        u_i_R_g = 0;
                        if ((var2 = (u_i_Y_g - UIfc_c.u_i_a_c << 12) / 512) >= 2048 && var2 <= 4096) {
                            u_i_S_g = 4096;
                        }

                        um_d_160(100);
                        um_C_5();
                        um_d_162(u_i_cC, u_i_v_g);
                        if (!um_a_41(2)) {
                            um_f_174(1);
                        }
                }

                int var31 = 0;
                u_i_ap_g = u_ai_P[u_ai_P.length - 1] - 130;
                um_j_191(1);
                um_u_214();
                um_k_194(1);
                um_j_191(2);
                um_o_202();
                um_k_194(2);
                um_s_210();
                if (var27 != -1 && u_od_a_g.u_i_f_d != -1) {
                    var31 = u_aoa_a[55].um_a_37(var27);
                    u_aoa_a[55].um_a_95(u_graphics_a, var27, u_i_R_g++ / 2 % var31, 120, 140, 0);
                }

                if ((u_str_f_g != null || u_str_g_g != null) && u_i_bf == 4) {
                    String text2 = null;
                    if (u_i_ca == 0) {
                        if (u_str_f_g != null && !"".equals(u_str_f_g)) {
                            text2 = u_str_f_g;
                        } else if (u_str_g_g != null && !"".equals(u_str_g_g)) {
                            text2 = u_str_g_g;
                        } else {
                            u_i_ca = 3;
                        }
                    } else if (u_i_ca == 1) {
                        if (u_str_f_g == null || "".equals(u_str_f_g)) {
                            u_i_ca = 3;
                        } else if (u_str_g_g != null && !"".equals(u_str_g_g)) {
                            text2 = u_str_g_g;
                        } else {
                            u_i_ca = 3;
                        }
                    }

                    if (text2 != null) {
                        if (u_str_f_g != null && u_str_g_g != null && u_i_ca == 0) {
                            um_a_59(18, 3, false);
                        } else {
                            um_a_59(18, -1, false);
                        }

                        u_graphics_a.setColor(16777215);
                        u_graphics_a.fillRect(0, 36, 240, 49);
                        UCls_b.um_a_96(u_graphics_a, 0, 38, 240, 45, 4653570, 15155778);
                        u_aoa_b[0].um_a_40(1);
                        um_a_84(um_a_81(text2, 0, 228), 0, 120, 60, 3);
                        if (u_ab_a_g[19] > 0) {
                            u_i_ca = 3;
                        }
                    }
                }

                if (u_i_bf > 4) {
                    um_a_59(-1, -1, false);
                    if (u_ab_a_g[15] <= 0 && u_ab_a_g[11] <= 0 && u_ab_a_g[6] <= 0 && u_ab_a_g[3] <= 0) {
                        u_i_X_g = u_i_X_g + (Math.min(Math.max(u_i_L_g * 3, 0), 4096) * (UIfc_c.u_i_a_c - u_i_X_g) >> 12);
                    } else {
                        if (u_ab_a_g[15] == 1 || u_ab_a_g[11] == 1 || u_ab_a_g[6] == 1 || u_ab_a_g[3] == 1) {
                            UCls_d.um_a_60(18, 4096, false, 10);
                        }

                        u_od_a_g.um_d_162(u_i_L_g);
                        u_i_X_g = u_i_X_g + (Math.min(Math.max(u_i_L_g * 3, 0), 4096) * (0 - u_i_X_g) >> 12);
                    }
                }
                break;
            case 104:
                u_graphics_a.setColor(0);
                um_b_136(0, 0, 240, 320);
                u_graphics_a.fillRect(0, 0, 240, 320);
                if ((u_i_d_g = u_i_d_g - u_i_L_g) < 0) {
                    u_od_a_g.um_a_51(u_od_a_g.u_i_r, u_od_a_g.u_i_m, u_od_a_g.u_i_p, 0);

                    while ((u_as_c_g[u_od_a_g.u_i_m] & '\uf000') == 32768) {
                        u_od_a_g.um_e_167(1024);
                    }

                    u_i_ak_g = u_od_a_g.u_i_o;
                    u_od_a_g.u_z_b_d = false;
                    u_od_a_g.u_z_c = false;
                    u_od_a_g.u_i_u = 0;
                    UCls_d.u_i_A = 0;
                    UCls_d.u_i_y = -1;
                    UCls_d.um_c_145();
                    if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6) && u_od_c.u_z_a_d) {
                        u_od_c.um_a_51(u_od_a_g.u_i_r, u_od_a_g.u_i_m, u_od_a_g.u_i_p, 4096);
                        u_od_c.u_i_g_d = 0;
                        u_od_c.u_i_o = 0;
                        u_od_c.um_d_157();
                    }

                    if (u_z_E && (u_i_b_g == 0 || u_i_b_g == 1 || u_i_b_g == 6) && u_od_b_g.u_z_a_d) {
                        u_od_b_g.um_a_51(u_od_a_g.u_i_r, u_od_a_g.u_i_m, u_od_a_g.u_i_p, 8192);
                        u_od_b_g.u_i_g_d = 0;
                        u_od_b_g.u_i_o = 0;
                        u_od_b_g.um_d_157();
                    }

                    if (u_i_b_g == 4 && u_od_a_g.u_i_r < 2) {
                        u_i_bj += 30;
                    }

                    um_d_157();
                    um_f_174();
                }
        }

        u_i_q_g++;
        um_k_194(3);
    }

    private static void um_y_222() {
        if (u_z_o) {
            um_a_61(-1, 39, u_ai_t);
            um_a_59(2, 0, true);
            u_i_cz = -1;
            um_o_205(-16777216);
            u_z_N = true;
            um_f_176(3, 5);
            u_i_dM = 235;
        }

        u_ai_s[3] = u_i_E_g;
        if (u_ab_a_g[18] <= 0 && u_ab_a_g[15] <= 0 && u_ab_a_g[6] <= 0) {
            if (u_ab_a_g[13] > 0 || u_ab_a_g[5] > 0) {
                if (--u_i_E_g < 0) {
                    u_i_E_g += 3;
                }

                u_i_dM = 235;
                u_z_N = true;
            } else if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                u_i_E_g = (u_i_E_g + 1) % 3;
                u_i_dM = 235;
                u_z_N = true;
            } else if (u_ab_a_g[19] > 0) {
                u_i_cz = 61;
            }
        } else if (u_az_c[u_i_E_g]) {
            u_i_bT = u_i_E_g;
            u_i_cz = 67;

            try {
                if (!UCls_b.um_a_41(0)) {
                    UCls_b.um_a_49(6, 0, 1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            int var1 = u_aoa_a[60].um_c_146(0) / 2;
            if (u_z_N || u_z_n_g) {
                um_e_171(false);
                int var2 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
                int var3 = u_aoa_a[59].um_c_146(6);
                int var4 = u_aoa_a[59].um_b_129(6);
                u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var4 - 2, 320 - var3 - var2 - 20, 0);
                u_z_N = false;
            }

            int[] ints = new int[4];
            u_aoa_a[60].um_a_123(ints, u_i_E_g, 0, 0, 0);
            int var6 = ints[3] - ints[1];
            int var7 = ints[2] - ints[0];

            for (int var8 = 0; var8 < 3; var8++) {
                if (u_i_E_g == var8) {
                    u_graphics_a.setColor(255);
                    u_graphics_a.fillRoundRect(
                        120 + (var8 - 1) * (var7 + 10) - var7 / 2 - 3, 100 + (var8 - 1) * var6 / 2 - var6 / 2 - 3, var7 + 6, var6 + 6, 5, 5
                    );
                    if (u_az_c[u_i_E_g]) {
                        um_a_59(2, 0, true);
                    } else {
                        um_a_59(2, -1, true);
                    }
                }

                if (u_az_c[var8]) {
                    u_aoa_a[60].um_a_94(u_graphics_a, var8, 120 + (var8 - 1) * (var7 + 10), 100 + (var8 - 1) * var6 / 2, 0);
                } else {
                    u_aoa_a[60].um_a_94(u_graphics_a, var8, 120 + (var8 - 1) * (var7 + 10), 100 + (var8 - 1) * var6 / 2, 0);
                    u_aoa_a[40].um_a_94(u_graphics_a, 0, 120 + (var8 - 1) * (var7 + 10), 100 + (var1 >> 1) + (var8 - 1) * var6 / 2, 0);
                    if (u_i_E_g == var8) {
                        u_z_U = true;
                        u_i_dL = u_ai_aH[u_i_E_g];
                    }
                }
            }
        }
    }

    private static void um_z_224() {
        if (u_z_o) {
            u_z_b_g = true;
        }

        if (u_z_o) {
            um_c_147(0);
        }

        um_a_59(17, 16, false);
        boolean var0 = false;
        int var1 = 0;
        if (u_z_b_g) {
            if (u_z_o || u_z_p) {
                u_ai_x[0] = u_ai_x[1] = 0;
            }

            u_az_a_g[0] = true;
        }

        try {
            Thread.sleep(50L);
        } catch (Exception e) {
        }

        label86: {
            if (u_z_b_g) {
                if (u_z_n_g || u_z_o) {
                    um_u_214();
                    um_o_202();
                }

                um_b_136(0, 0, 240, 320);
                u_aoa_b[0].um_a_40(1);
                var1 = um_a_50(6, 0, 17, 16);
                var1 += 15;
                u_aoa_b[0].um_a_40(1);
                um_a_53(0, 0, 120, var1 - 7, 3);
                var1 += 15;

                for (int var3 = 0; var3 < 6; var3++) {
                    um_e_171(var1, var3);
                    var1 += 15;
                }

                u_z_b_g = false;
            } else {
                if (!u_az_a_g[0]) {
                    break label86;
                }

                u_graphics_a.setColor(7829367);
                var1 = (320 - u_aoa_b[0].um_a_33() - 121) / 2;
                var1 += 23;
                if (u_az_a_g[1]) {
                    u_graphics_a.fillRect(65, var1 + u_ai_x[0] * 15, 175, 15);
                }

                var1 += 7;
                um_e_171(var1 + u_ai_x[0] * 15, u_ai_x[0]);
                if (u_ai_x[0] != u_ai_x[1]) {
                    um_e_171(var1 + u_ai_x[1] * 15, u_ai_x[1]);
                }
            }

            u_az_a_g[0] = false;
        }

        u_z_t = u_ai_x[0] != 0;
        u_ai_x[1] = u_ai_x[0];
        if (um_a_57(0, u_ai_p.length, 11, 12, true)) {
            u_z_b_g = true;
            u_z_o = true;
            var0 = false;
            switch (u_ai_x[0]) {
                case 0:
                    u_z_t = true;
                    um_d_160(43);
                    var0 = true;
                    break;
                case 1:
                    um_d_160(45);
                    break;
                case 2:
                    um_d_160(45);
                    break;
                case 3:
                    um_d_160(47);
                    break;
                case 4:
                    um_d_160(45);
                    break;
                case 5:
                    um_d_160(45);
            }

            try {
                if (!UCls_b.um_a_41(0) && u_z_w) {
                    UCls_b.um_a_49(6, 0, 1);
                    if (var0) {
                        Thread.sleep(500L);
                    }
                }
            } catch (Exception e2) {
            }
        }

        if (u_ab_a_g[19] > 0) {
            um_d_160(43);
        }
    }

    private static void um_e_171(int var0, int var1) {
        if (u_ai_x[0] == var1) {
            u_aoa_b[0].um_a_40(2);
        } else {
            u_aoa_b[0].um_a_40(1);
        }

        um_a_85(UCls_b.um_a_38(u_ai_p[var1]), 0, 120, var0, 3);
    }

    private static void um_A_1() throws Exception {
        UCls_b.um_c_150(0, u_z_w ? 100 : 0);
    }

    private static void um_a_103(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, 0, var6, 0, 0, var6, var7);
        if ((var3 = (var4 = var3 - var6) * var7) != 0) {
            for (int var8 = var7 - 1; var8 >= 0; var8--) {
                var3 -= var4;
                var5 = var8 * var6;

                for (int var9 = 0; var9 < var6; var9++) {
                    ints[var5 + var3 + var9] = ints[var5 + var9];
                    ints[var5 + var9] = 0;
                }
            }
        }
    }

    private static void um_B_3() {
        if (u_i_b_g == 1) {
            u_i_bV = 0;
            u_j_m = 0L;
            u_z_O = false;
        } else {
            if (u_i_b_g == 3 || u_i_b_g == 4 || u_i_b_g == 2 || u_i_b_g == 5) {
                u_i_bk = 1;
            }
        }
    }

    private static void um_C_5() {
        byte var0 = 0;
        short var1 = 0;
        if (u_z_u || u_i_b_g == 0) {
            var0 = 0;
            var1 = 13097;
        } else if (u_i_b_g != 1) {
            if (u_i_b_g == 5) {
                var0 = 3;
                var1 = 13496;
            } else if (u_i_b_g == 3) {
                var0 = 0;
                var1 = 12584;
            } else if (u_i_b_g == 2 || u_i_b_g == 4) {
                var0 = 0;
                var1 = 13097;
                u_i_r_g &= -257;
            }
        }

        u_i_cC = var0;
        u_i_v_g = var1;
    }

    private static int um_a_33() {
        if (u_i_b_g == 1) {
            if (u_i_u_g == 0) {
                u_i_cc = 0;
            }

            if (u_i_u_g == 1) {
                u_i_cc = 1;
            }

            if (u_i_u_g >= 2) {
                u_i_cc = 2;
            }
        }

        if (u_i_cc == 0) {
            return 0;
        } else {
            return u_i_cc == 1 ? 10240 : 10240;
        }
    }

    private static void um_D_7() {
        if (u_od_a_g.u_i_r >= 1) {
            if (u_od_a_g.u_i_r > u_i_bk) {
                u_z_O = false;
                um_E_9();
            } else {
                if (0L > 0L && System.currentTimeMillis() >= 0L) {
                    u_z_O = false;
                    um_E_9();
                    u_j_m = 0L;
                }
            }
        }
    }

    static int um_a_37(int var0) {
        return UCls_b.um_a_37(var0) / 1000;
    }

    private static String um_a_92(String text, String[] strings) {
        String text2 = "";
        if (text.indexOf(37) < 0) {
            return text;
        }

        int var3 = 0;
        int var4 = 0;

        do {
            if ((var4 = text.indexOf(37, var4)) < 0 || var4 == text.length() - 1) {
                text2 = text2 + text.substring(var3);
                var4 = -1;
            } else {
                int var5;
                if ((var5 = text.charAt(var4 + 2) - '0') >= 0 && var5 <= 9) {
                    text2 = text2 + text.substring(var3, var4);
                    text2 = text2 + strings[var5];
                    var4 = var3 = var4 + 3;
                } else {
                    var4++;
                }
            }
        } while (var4 >= 0);

        return text2;
    }

    private static byte um_b_128(int var0) {
        return var0 >= 0 && var0 <= u_ai_n.length ? u_ab_k_g[var0] : 0;
    }

    private static boolean um_e_166() {
        u_i_u_g = u_i_p_g;
        if (u_i_b_g == 1) {
            for (int var0 = 0; var0 < u_ai_n.length; var0++) {
                u_ai_aB[var0] = u_ai_n[var0];
            }

            for (int var1 = 0; var1 < u_ai_n.length + 1; var1++) {
                if (var1 == u_i_u_g) {
                    u_ai_aA[u_i_w_g] = um_b_128(var1);
                } else if (var1 < u_i_u_g) {
                    u_ai_aA[u_ai_n[var1] - 10] = um_b_128(var1);
                } else {
                    u_ai_aA[u_ai_n[var1 - 1] - 10] = um_b_128(var1);
                }
            }

            u_ai_aA[u_i_w_g] = um_b_128(u_i_u_g);

            for (int var2 = 0; var2 < u_ai_aA.length; var2++) {
                u_ai_az[var2] = u_ai_az[var2] + u_ai_aA[var2];
            }
        }

        return u_i_p_g < 3;
    }

    private static void um_E_9() {
        u_z_c_g = true;
        u_od_a_g.u_i_B = -1;
        UCls_b.um_c_144();
    }

    private static int um_a_66(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        switch (u_i_cd) {
            case 0:
                u_od_a_g.u_i_B = -1;
                UCls_f var2 = u_of_a_g = new UCls_f(u_aoa_a[58], 120, 160, null);
                var1 = 0;
                byte var3 = -1;
                byte var4 = 0;
                UCls_f var5 = var2;
                var2.u_i_c_f = var4;
                var5.u_i_d_f = 0;
                var5.u_i_e_f = var5.u_oa_a_f.um_a_43(var5.u_i_c_f, var5.u_i_d_f);
                var5.u_z_b_f = false;
                var5.u_z_a_f = false;
                u_i_cd = 1;
                break;
            case 1:
                UCls_f var6 = u_of_a_g;
                if (!u_of_a_g.u_z_a_f) {
                    UCls_f var7 = u_of_a_g;
                    if (u_of_a_g.u_i_e_f >= 0 && (var1 = ((var7.u_oa_a_f.um_a_43(var7.u_i_c_f, var7.u_i_d_f)))) != 0) {
                        var7.u_i_e_f++;
                        if (var1 <= var7.u_i_e_f) {
                            var7.u_i_e_f = 0;
                            var7.u_i_d_f++;
                            if (var7.u_i_d_f >= var7.u_oa_a_f.um_a_37(var7.u_i_c_f)) {
                                if (var7.u_z_b_f) {
                                    var7.u_i_c_f = (short)(var7.u_oa_a_f.um_a_37(var7.u_i_c_f) - 1);
                                } else {
                                    var7.u_i_d_f = 0;
                                    var7.u_z_a_f = true;
                                }
                            }
                        }
                    }

                    UCls_f var8 = u_of_a_g;
                    if (u_of_a_g.u_i_c_f >= 0) {
                        Graphics g = u_graphics_a;
                        UCls_f var10 = var8;
                        if (var8.u_oa_a_f != null) {
                            int var11 = var10.u_i_a_f;
                            int var12 = var10.u_i_b_f;

                            for (UCls_f var13 = var10.u_of_a; var13 != null; var13 = var13.u_of_a) {
                                var11 += var13.u_i_a_f;
                                var12 += var13.u_i_b_f;
                            }

                            if (var10.u_i_e_f >= 0) {
                                var10.u_oa_a_f.um_a_95(g, var10.u_i_c_f, var10.u_i_d_f, var11, var12, 0);
                            } else if (var10.u_i_c_f >= 0) {
                                var10.u_oa_a_f.um_b_140(g, var10.u_i_c_f, var11, var12, 0);
                            } else if (var10.u_i_d_f >= 0) {
                                var10.u_oa_a_f.um_a_94(g, var10.u_i_d_f, var11, var12, 0);
                            }
                        }
                    }
                } else {
                    u_of_a_g = null;
                    u_i_cd = 2;
                }
                break;
            case 2:
                if (u_i_G_g % 16 < 8) {
                    u_aoa_b[0].um_a_40(1);
                    UCls_a var14 = u_aoa_b[0];
                    byte var15 = 47;
                    var14.um_a_99(u_graphics_a, UCls_b.um_a_38(47), 120, 160 + u_aoa_a[58].um_c_146(12) + 5, 17);
                }

                if (((var1) != 0)) {
                    u_aoa_a[58].um_a_94(u_graphics_a, 12, 120, 160, 0);
                    if (u_ab_a_g[15] < 0 || u_ab_a_g[6] < 0) {
                        if (var0 != 3 && var0 != 4 && var0 != 2 && var0 != 6 && var0 != 5) {
                            u_i_cd = 6;
                        } else {
                            u_i_cd = 3;
                        }
                    }
                } else {
                    u_aoa_a[58].um_a_94(u_graphics_a, 11, 120, 160, 0);
                    if (u_ab_a_g[15] < 0 || u_ab_a_g[6] < 0) {
                        u_i_cd = 5;
                    }
                }
                break;
            case 3:
                String text = um_a_72(uu_i_dI, 31);
                String text2 = um_a_72(u_ai_ax[u_i_bY], 31);
                if (u_i_b_g == 4) {
                    text = "" + uu_i_dJ;
                    text2 = "" + u_ai_aC[u_i_bY];
                } else if (u_i_b_g == 2) {
                    text = "" + u_i_y_g;
                    text2 = "" + u_ai_aE[u_i_bY];
                } else if (u_i_b_g == 5) {
                    text = um_a_72(u_i_dI, 31);
                    text2 = um_a_72(u_ai_aF[u_i_bY], 31);
                } else if (u_i_b_g == 6) {
                    text = "" + u_i_dK;
                    text2 = "" + u_ai_aG[u_i_bY];
                }

                u_graphics_a.setColor(2236962);
                u_graphics_a.fillRect(2, 122, 236, 75);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(3, 134, 234, 12);
                u_aoa_b[0].um_a_40(1);
                UCls_a var18 = u_aoa_b[0];
                byte var19 = 51;
                var18.um_a_99(u_graphics_a, UCls_b.um_a_38(51), 120, 134, 3);
                var18 = u_aoa_b[0];
                var19 = 44;
                var18.um_a_99(u_graphics_a, UCls_b.um_a_38(44), 5, 159, 6);
                u_aoa_b[0].um_a_99(u_graphics_a, text, 235, 159, 10);
                if (u_i_b_g != 3 && u_i_b_g != 5) {
                    var18 = u_aoa_b[0];
                    var19 = 46;
                    var18.um_a_99(u_graphics_a, UCls_b.um_a_38(46), 5, 184, 6);
                } else {
                    var18 = u_aoa_b[0];
                    var19 = 43;
                    var18.um_a_99(u_graphics_a, UCls_b.um_a_38(43), 5, 184, 6);
                }

                u_aoa_b[0].um_a_99(u_graphics_a, text2, 235, 184, 10);
                if (u_i_G_g % 16 < 8) {
                    var18 = u_aoa_b[0];
                    var19 = 47;
                    var18.um_a_99(u_graphics_a, UCls_b.um_a_38(47), 120, 290, 17);
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    u_i_cd = 5;
                    um_d_157();
                    if (u_z_O) {
                        if (u_i_b_g == 3) {
                            u_ai_ax[u_i_bY] = uu_i_dI;
                        } else if (u_i_b_g == 4) {
                            u_ai_aC[u_i_bY] = uu_i_dJ;
                        } else if (u_i_b_g == 2) {
                            u_ai_aE[u_i_bY] = u_i_y_g;
                            u_i_y_g = 0;
                        } else if (u_i_b_g == 5) {
                            u_i_dJ = 0;
                            u_ai_aF[u_i_bY] = u_i_dI;
                        } else if (u_i_b_g == 6) {
                            u_ai_aG[u_i_bY] = u_i_dK;
                        }
                    }

                    u_i_r_g |= 512;
                    um_i_187();
                }
            case 4:
            default:
                break;
            case 5:
                u_i_y_g = 0;
                u_graphics_a.setColor(2236962);
                u_graphics_a.fillRect(2, 122, 236, 75);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(3, 134, 234, 12);
                u_aoa_b[0].um_a_40(1);
                UCls_a var20 = u_aoa_b[0];
                byte var21 = 12;
                var20.um_a_99(u_graphics_a, UCls_b.um_a_38(12), 120, 134, 3);
                u_graphics_a.setColor(7829367);
                u_graphics_a.fillRect(3, 122 + 25 * (1 + u_i_ce) + 1, 234, 23);
                if (u_i_ce == 0) {
                    var20 = u_aoa_b[0];
                    var21 = 6;
                    var20.um_a_99(u_graphics_a, UCls_b.um_a_38(6), 120, 184, 3);
                    u_aoa_b[0].um_a_40(2);
                    var20 = u_aoa_b[0];
                    var21 = 62;
                    var20.um_a_99(u_graphics_a, UCls_b.um_a_38(62), 120, 159, 3);
                    boolean var22 = false;
                    u_graphics_a.setColor(61440);
                    u_graphics_a.fillTriangle(12, 154, 12, 162, 18, 158);
                    um_c_154(12, 154, 12, 162, 18, 158);
                } else {
                    var20 = u_aoa_b[0];
                    var21 = 62;
                    var20.um_a_99(u_graphics_a, UCls_b.um_a_38(62), 120, 159, 3);
                    u_aoa_b[0].um_a_40(2);
                    var20 = u_aoa_b[0];
                    var21 = 6;
                    var20.um_a_99(u_graphics_a, UCls_b.um_a_38(6), 120, 184, 3);
                    boolean var23 = false;
                    u_graphics_a.setColor(61440);
                    u_graphics_a.fillTriangle(12, 179, 12, 187, 18, 183);
                    um_c_154(12, 179, 12, 187, 18, 183);
                }

                if (u_i_ce == 1) {
                    u_aoa_b[0].um_a_40(2);
                }

                if (u_ab_a_g[11] < 0 || u_ab_a_g[3] < 0 || u_ab_a_g[12] < 0 || u_ab_a_g[9] < 0) {
                    u_i_ce = (u_i_ce + 1) % 2;
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    if (u_i_ce == 0) {
                        u_z_c_g = false;
                        u_i_cd = 0;

                        try {
                            um_v_216();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        um_a_59(-1, -1, false);
                        u_i_r_g = 0;
                        um_C_5();
                        um_d_162(u_i_cC, u_i_v_g);
                        if (u_i_b_g == 1) {
                            u_i_ca = 0;
                        }

                        um_d_160(103);
                        u_z_l_g = true;
                    } else {
                        u_i_cd = 0;
                        u_z_c_g = false;
                        um_d_160(42);
                    }

                    u_i_ce = 0;
                }
                break;
            case 6:
                u_i_cd = 0;
                u_z_c_g = false;
                um_d_160(42);
        }

        return 0;
    }

    private static boolean um_b_131(int var0) {
        if (var0 >= u_ai_aa.length) {
            u_i_cg = 0;
            return false;
        }

        if (var0 == 7) {
            u_i_cg = u_ai_aa[var0] * UCls_b.um_b_129(0);
        } else {
            u_i_cg = u_ai_aa[var0];
        }

        for (int var1 = u_i_cf; var1 <= var0; var1++) {
            switch (var1) {
                case 0:
                    u_i_ch = 0;
                case 1:
                case 6:
                case 7:
                case 8:
                default:
                    break;
                case 2:
                    u_i_ci = 0;
                    u_i_ch = u_i_cj;
                    break;
                case 3:
                    u_i_ci = u_i_cj;
                    u_i_ch = u_i_cj + u_i_ck;
                    break;
                case 4:
                    u_i_ci = u_i_cj + u_i_ck;
                    u_i_ch = u_i_cj + u_i_ck + u_i_cl;
                    break;
                case 5:
                    u_i_ci = u_i_ch = u_i_ci = u_i_cj + u_i_ck + u_i_cl;
                    u_i_ch = u_i_ch + u_i_bM;
            }
        }

        u_i_cf = var0;
        return true;
    }

    private static void um_l_197(int var0) throws Exception { int var13 = 0;
        if (u_z_o) {
            um_e_166();
            um_b_131(0);
            var0 = 0;

            for (byte var1 = 0; var1 < u_ai_al.length; var1 += 5) {
                if (u_ai_al[var1 + 4] == u_i_bY) {
                    var0 = u_ai_al[var1];
                    break;
                }
            }

            if ((u_i_v_g & 1) != 0) {
                u_i_cj = u_i_u_g >= u_ai_ab.length ? 0 : u_ai_ab[u_i_u_g];
            } else {
                u_i_cj = 0;
            }

            int var2 = 0;

            for (int var3 = 0; var3 < u_ai_Z.length; var3++) {
                var2 += u_ai_Z[var3];
            }

            int var4 = 0;

            int var5;
            while (true) {
                if (var4 >= u_aai_f[u_i_bY].length) {
                    var5 = 0;
                    break;
                }

                if (var2 < um_a_37(u_aai_f[u_i_bY][var4] * 1000) * 3) {
                    var5 = u_ai_ac[var4];
                    break;
                }

                var4++;
            }

            u_i_ck = var5;
            u_i_cl = u_i_bM;
            u_i_ch = 0;
            int var6 = 654311423;
            int var7 = 16;
            int var8 = 16;
            int[] ints = new int[256];
            ;

            for (int var10 = 0; var10 < ints.length; var10++) {
                ints[var10] = var6;
            }

            Image image = Image.createRGBImage(ints, 16, 16, true);
            um_a_48(4, 321, var0);
            um_a_59(-1, 1, false);
            var7 = u_i_u_g;
            var8 = u_i_bY;
            um_j_194(-1, -1);
            boolean var12 = false;
            if (var7 <= 1) {
                for (var13 = 0; var13 < u_ai_aw.length; var13 += 3) {
                    if (var8 == u_ai_aw[var13]) {
                        var12 = true;
                        break;
                    }
                }

                if (var12) {
                    var8 = u_ai_aw[var13 + 1];
                    int var14 = u_ai_aw[var13 + 2];
                    if (var7 == 0 && var8 != -1 && !um_d_163(var8)) {
                        um_D_8(var8);
                    } else {
                        var8 = -1;
                    }

                    if ((var7 == 0 || var7 == 1) && var14 != -1 && !um_c_149(var14)) {
                        um_B_4(var14);
                    } else {
                        var14 = -1;
                    }

                    um_j_194(var8, var14);
                    u_i_dB = var8;
                    u_i_dC = var14;
                }
            }

            u_z_N = true;
        }

        um_a_107(false, 4);
        int var15 = u_i_H_g;
        u_i_cg -= var15;
        boolean var16 = false;
        u_z_N = true;
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!UCls_b.um_a_41(0)) {
                    UCls_b.um_a_49(6, 0, 1);
                }
            } catch (Exception e) {
            }

            label286: {
                if (u_i_b_g == 1) {
                    if (u_i_cf == 0) {
                        um_b_131(1);
                        var16 = true;
                        break label286;
                    }

                    if (u_i_cf != 1) {
                        var16 = false;
                        break label286;
                    }
                }

                var16 = false;
            }

            if (!var16) {
                if (u_i_b_g == 1) {
                    if (++u_b_d_g < 3) {
                        u_i_bY = u_ai_ay[u_b_c_g * 3 + u_b_d_g];
                        um_d_160(41);
                        u_z_G = false;
                    } else {
                        u_z_G = true;
                        int var18 = 0;
                        var18 = u_i_w_g;

                        for (int var19 = 0; var19 < u_ai_az.length; var19++) {
                            if (var19 != var18 && u_ai_az[var18] >= u_ai_az[var19]) {
                                u_i_co++;
                            }
                        }

                        if (u_i_co >= 5) {
                            switch (u_i_bT) {
                                case 0:
                                    u_az_d[u_i_bY - 2] = true;
                                    if (u_az_d[0] && u_az_d[1] && u_az_d[2] && u_az_d[3] && !u_z_I) {
                                        u_z_I = true;
                                        u_i_cz = 57;
                                    } else {
                                        u_i_cz = 12;
                                        u_i_J_g = 18;
                                    }

                                    if (u_i_bY < 5 && u_i_bY + 1 > u_i_cn) {
                                        um_E_10(u_i_bY + 1);
                                        u_i_cn = u_i_bY + 1;
                                        u_i_cz = 57;
                                    }

                                    um_i_187();
                                    break;
                                case 1:
                                    u_az_e[u_i_bY - 2] = true;
                                    if (u_az_e[0] && u_az_e[1] && u_az_e[2] && u_az_e[3] && !u_z_J) {
                                        u_z_J = true;
                                        u_az_c[2] = true;
                                        u_i_cz = 57;
                                    } else {
                                        u_i_cz = 12;
                                        u_i_J_g = 18;
                                    }

                                    if (u_i_bY < 5 && u_i_bY + 1 > u_i_cn) {
                                        um_E_10(u_i_bY + 1);
                                        u_i_cn = u_i_bY + 1;
                                        u_i_cz = 57;
                                    }

                                    um_i_187();
                                    break;
                                case 2:
                                    u_az_f[u_i_bY - 2] = true;
                                    if (u_az_f[0] && u_az_f[1] && u_az_f[2] && u_az_f[3] && !u_z_K) {
                                        u_z_K = true;
                                        u_i_cz = 57;
                                    } else {
                                        u_i_cz = 12;
                                        u_i_J_g = 18;
                                    }

                                    um_i_187();
                            }
                        } else {
                            u_i_cz = 12;
                            u_i_J_g = 18;
                        }

                        u_i_co = 0;
                    }
                } else {
                    label378: {
                        if (u_z_O) {
                            if (u_i_bY + 1 > u_i_cn || u_i_bY >= 5) {
                                if (u_i_bY == 5) {
                                    u_i_cz = 12;
                                    u_i_J_g = 18;
                                } else {
                                    u_i_cz = 77;
                                    u_z_O = false;
                                }
                                break label378;
                            }

                            u_i_bY++;
                        }

                        u_i_cz = 77;
                    }
                }

                um_d_160(u_i_cz);
                Thread.sleep(200L);
            }
        }

        var0 = 0;

        for (byte var20 = 0; var20 < u_ai_al.length; var20 += 5) {
            if (u_ai_al[var20 + 4] == u_i_bY) {
                var0 = u_ai_al[var20];
                break;
            }
        }

        if (u_i_b_g != 1) {
            String text = UCls_b.um_a_38(var0);
            u_astr_c_g[0] = text;
        } else {
            String text2 = UCls_b.um_a_38(u_i_dn);
            u_astr_c_g[0] = text2;
        }

        if (u_z_N | u_z_n_g) {
            um_e_171(false);
            int var23 = u_aoa_a[35].um_b_129(u_i_u_g);
            var0 = u_aoa_a[35].um_c_146(u_i_u_g);
            var15 = (320 - var0 * 7 >> 1) + 7;
            boolean var24 = false;
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(28, var15 - 2, 183, var0 * 7 + 6 - (var0 >> 1));
            u_graphics_a.drawRect(29, var15 - 1, 181, var0 * 7 + 4 - (var0 >> 1));
            u_graphics_a.fillRect(30, var15, 180, (var0 >> 2) - 1);
            u_graphics_a.setColor(6293504);
            u_graphics_a.drawLine(30, var15 + (var0 >> 2) - 1, 210, var15 + (var0 >> 2) - 1);
            u_graphics_a.setColor(14155776);
            u_graphics_a.drawLine(30, var15 + (var0 >> 2), 210, var15 + (var0 >> 2));
            u_graphics_a.setColor(10489864);
            u_graphics_a.drawLine(30, var15 + (var0 >> 2) + 1, 210, var15 + (var0 >> 2) + 1);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(30, var15 + (var0 >> 2) + 2, 180, (var0 >> 2) - 2);

            for (int var25 = 0; var25 < 6; var25++) {
                int[] ints2 = new int[]{2173458, 3754008, 5594180, 12375950};
                u_graphics_a.setColor(ints2[var25 % 2 << 1]);
                u_graphics_a.fillRect(30, var15 + (var0 >> 1) + var25 * var0, var23, var0 + 4);
                u_graphics_a.setColor(ints2[(var25 % 2 << 1) + 1]);
                u_graphics_a.fillRect(var23 + 30, var15 + (var0 >> 1) + var25 * var0, 180 - var23, var0 + 4);
            }

            u_aoa_b[0].um_a_40(1);
            u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(320), 120, var15 + (var0 >> 2), 3);
            int var27 = 0;

            for (int var28 = 0; var28 < u_ai_Z.length; var28++) {
                var27 += u_ai_Z[var28];
            }

            int var29;
            var27 = ((var29 = var27 * 1000) >> 12) / 1000;

            for (int var30 = 0; var30 < 6; var30++) {
                if (var30 == u_i_u_g) {
                    u_aoa_b[0].um_a_40(2);
                    u_aoa_a[35].um_a_94(u_graphics_a, u_i_w_g, var23 + 30 + 5, var15 + (var0 >> 1) + var30 * var0, 0);
                } else {
                    u_aoa_b[0].um_a_40(1);
                    if (var30 < u_i_u_g) {
                        u_aoa_a[35].um_a_94(u_graphics_a, u_ai_n[var30] - 10, var23 + 30 + 5, var15 + (var0 >> 1) + var30 * var0, 0);
                    } else {
                        u_aoa_a[35].um_a_94(u_graphics_a, u_ai_n[var30 - 1] - 10, var23 + 30 + 5, var15 + (var0 >> 1) + var30 * var0, 0);
                    }
                }

                u_aoa_b[0].um_a_99(u_graphics_a, "" + (var30 + 1), 33, var15 + (1 + var30) * var0, 6);
                u_aoa_b[0].um_a_40(2);
                if (u_i_b_g == 0 || u_i_b_g == 1 && u_i_cf == 0) {
                    if (var30 == u_i_u_g) {
                        u_aoa_b[0]
                            .um_a_99(
                                u_graphics_a,
                                "" + var27 / 60 + ":" + var27 % 60 / 10 + var27 % 60 % 10 + "'",
                                var23 + 30 + 5 + var23 + 5 + 30,
                                var15 + (var30 + 1) * var0,
                                6
                            );
                    } else {
                        int var31 = var27;
                        if (u_z_L) {
                            int var32 = var27 / 10;
                            u_i_cp = u_i_cq = UCls_b.um_b_133(1, var32);
                            u_z_L = false;
                        }

                        if (var30 < u_i_u_g) {
                            var31 -= (u_i_u_g - var30) * u_i_cq;
                            if (--u_i_cq < 1) {
                                u_i_cq = 1;
                            }
                        } else {
                            var31 += (var30 - u_i_u_g) * u_i_cq;
                            u_i_cq++;
                        }

                        u_aoa_b[0]
                            .um_a_99(
                                u_graphics_a,
                                "" + var31 / 60 + ":" + var31 % 60 / 10 + var31 % 60 % 10 + "'",
                                var23 + 30 + 5 + var23 + 5 + 30,
                                var15 + (var30 + 1) * var0,
                                6
                            );
                    }
                } else if (u_i_b_g == 1 && u_i_cf == 1) {
                    int var33 = 0;
                    if (var30 == u_i_u_g) {
                        var33 = u_i_w_g;
                    } else if (var30 < u_i_u_g) {
                        var33 = u_ai_n[var30] - 10;
                    } else {
                        var33 = u_ai_n[var30 - 1] - 10;
                    }

                    u_aoa_b[0]
                        .um_a_99(u_graphics_a, "" + u_ai_aA[var33] + ":" + u_ai_az[var33] + "", var23 + 30 + 5 + var23 + 5 + 30, var15 + (var30 + 1) * var0, 6);
                }
            }

            u_i_cq = u_i_cp;
            u_z_N = false;
        }
    }

    private static void um_F_11() {
        int[] ints = new int[4];
        u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        if (u_z_H) {
            um_a_59(-1, 0, false);
            um_a_84(UCls_b.um_a_38(104), 0, 120, 160, 65);
            if (u_ab_a_g[18] > 0) {
                u_z_H = false;
                u_i_cz = 4;
                um_d_160(4);
                um_a_59(-1, -1, false);
                return;
            }
        } else {
            um_a_59(-1, -1, false);
            if (u_i_bY + 1 == 4) {
                u_i_cm = 14;
            }

            if (u_i_bY + 1 == 5) {
                u_i_cm = 19;
            }

            u_graphics_a.setColor(16769024);
            u_graphics_a.drawArc(105, 40, 30, 30, 0, 360);
            u_graphics_a.drawArc(104, 40, 30, 30, 0, 360);
            u_graphics_a.drawArc(106, 40, 30, 30, 0, 360);
            u_graphics_a.drawArc(105, 41, 30, 30, 0, 360);
            u_graphics_a.drawArc(105, 39, 30, 30, 0, 360);
            u_graphics_a.drawArc(104, 39, 32, 32, 0, 360);
            u_graphics_a.drawArc(103, 39, 32, 32, 0, 360);
            u_graphics_a.drawArc(105, 39, 32, 32, 0, 360);
            u_graphics_a.drawArc(104, 40, 32, 32, 0, 360);
            u_graphics_a.drawArc(104, 38, 32, 32, 0, 360);
            u_graphics_a.drawArc(103, 38, 34, 34, 0, 360);
            switch (u_i_bT) {
                case 0:
                    if (!u_z_I) {
                        um_a_84(
                            UCls_b.um_a_38(36) + " " + UCls_b.um_a_38(u_ai_al[(u_i_bY + 1) * 5]) + " & " + UCls_b.um_a_38(u_ai_aK[u_i_bY - 1]), 0, 120, 190, 65
                        );
                        um_a_102(u_aimage_b_g[u_i_cm], 120, 112, 3);
                    } else {
                        um_a_84(UCls_b.um_a_38(35) + " " + UCls_b.um_a_38(u_ai_af[30]), 0, 120, 160, 65);
                    }
                    break;
                case 1:
                    if (!u_z_J) {
                        um_a_84(
                            UCls_b.um_a_38(36) + " " + UCls_b.um_a_38(u_ai_al[(u_i_bY + 1) * 5]) + " & " + UCls_b.um_a_38(u_ai_aK[u_i_bY - 1]), 0, 120, 190, 65
                        );
                        um_a_102(u_aimage_b_g[u_i_cm], 120, 112, 3);
                    } else {
                        um_a_84(UCls_b.um_a_38(35) + " " + UCls_b.um_a_38(u_ai_af[40]) + " & " + UCls_b.um_a_38(42), 0, 120, 160, 65);
                    }
                    break;
                case 2:
                    um_a_84(UCls_b.um_a_38(35) + " " + UCls_b.um_a_38(u_ai_af[50]), 0, 120, 160, 65);
            }

            u_aoa_b[0].um_a_40(2);
            um_a_86(UCls_b.um_a_38(77), 0, 120, 25, 65, true);
            if (0 <= u_i_dH % 10 && u_i_dH % 10 <= 3) {
                um_a_56(19, 0, 120, 300, 65, true);
            }

            u_i_dH++;
            if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                if (InGamePromotion.isAvailable() && u_z_I && u_z_J && u_z_K) {
                    u_z_H = true;
                    return;
                }

                u_i_cz = 12;
                u_i_J_g = 18;
                um_d_160(u_i_cz);
            }
        }
    }

    private static void um_m_199(int var0) {
        if (u_z_o) {
            u_i_cr = 0;
            um_a_59(-1, 1, false);
            u_z_N = true;
        }

        um_a_107(false, 7);
        if (u_ab_a_g[18] <= 0 && u_ab_a_g[15] <= 0 && u_ab_a_g[6] <= 0) {
            if (u_z_N | u_z_n_g) {
                int var1 = 0;
                u_graphics_a.setColor(var1);
                um_e_170(0, 0, 240, 320);
                u_aoa_a[57].um_b_129(0);
                var1 = u_aoa_a[57].um_c_146(0);
                var1 = 320 - (320 - var1 >> 1);
                u_aoa_a[57].um_a_40(0);
                u_aoa_a[57].um_a_94(u_graphics_a, 0, 120, var1, 0);
                var1 += 5;
                u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(77), 120, var1, 17);
                u_z_N = false;
            }
        } else {
            if (UCls_b.um_b_129(0) / 20 != UCls_b.um_b_129(0) / 20) {
                um_d_160(64);
            } else {
                um_d_160(65);
            }

            byte var2 = 57;
            u_aoa_a[var2] = null;
        }
    }

    static int um_b_129(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_aJ; var2++) {
            if (u_ai_G[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    static int um_c_146(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_aK; var2++) {
            if (u_ai_I[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    private static void um_G_13() {
        um_a_59(-1, -1, false);
        um_b_136(0, 0, 240, 320);
        if (u_z_o || u_z_n_g || u_i_a_g == 12) {
            for (int var0 = 0; var0 < 17; var0++) {
                for (int var1 = 0; var1 < 13; var1++) {
                    if ((var0 % 2 != 0 || var1 % 2 != 0) && (var0 % 2 == 0 || var1 % 2 == 0)) {
                        u_graphics_a.setColor(11455406);
                        u_graphics_a.fillRect(var1 * 20, var0 * 20, 20, 20);
                    } else {
                        u_graphics_a.setColor(8823710);
                        u_graphics_a.fillRect(var1 * 20, var0 * 20, 20, 20);
                    }
                }
            }
        }

        if (u_i_a_g == 15 || u_i_a_g == 40) {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 240, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 7, 240, 7);
            u_aoa_b[0].um_a_40(1);
            u_aoa_b[0].um_a_99(u_graphics_a, u_astr_c_g[u_i_cE], 120, 3, 17);
            u_aoa_b[0].um_a_99(u_graphics_a, u_astr_c_g[u_i_cE], 120, 3, 17);
            u_aoa_b[0].um_a_98(u_graphics_a, u_str_k, 120, 160, 17);
        }
    }

    private static void um_c_152(int var0, int var1, int var2, int var3) {
        u_aoa_b[0].um_a_40(1);
        if (u_z_o || u_z_n_g || u_i_a_g == 12) {
            for (int var4 = 0; var4 < 17; var4++) {
                for (int var5 = 0; var5 < 13; var5++) {
                    if ((var4 % 2 != 0 || var5 % 2 != 0) && (var4 % 2 == 0 || var5 % 2 == 0)) {
                        u_graphics_a.setColor(11455406);
                        u_graphics_a.fillRect(var5 * 20, var4 * 20, 20, 20);
                    } else {
                        u_graphics_a.setColor(8823710);
                        u_graphics_a.fillRect(var5 * 20, var4 * 20, 20, 20);
                    }
                }
            }
        }

        if (u_i_a_g == 41) {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 240, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 7, 240, 7);
            u_aoa_b[0].um_a_99(u_graphics_a, u_astr_c_g[u_i_cE], 120, 3, 17);
            u_aoa_b[0].um_a_98(u_graphics_a, u_str_k, 120, 160, 17);
        }

        if (var2 > 0) {
            u_graphics_a.setColor(8491153);
            um_a_51(0, 316, 240, 4);
            u_graphics_a.setColor(16711680);
            um_a_51(0, 317, (var2 + 1) * 240 / var3, 2);
        }

        u_aoa_b[0].um_a_40(1);
        um_a_85(u_str_a_g, 0, 2, 316, 36);
    }

    private static String um_a_72(long var0, int var1) {
        var1 = (int)(var0 / 60000L);
        int var2 = (int)(var0 % 60000L / 1000L);
        int var3 = (int)(var0 % 1000L);
        Object obj = null;
        obj = (var1 < 10 ? "0" : "") + var1;
        obj = obj + ":" + (var2 < 10 ? "0" : "") + var2;
        return obj + "." + (var3 < 10 ? "00" : (var3 < 100 ? "0" : "")) + var3;
    }

    private static void um_H_15() {
        u_graphics_c = u_graphics_a;
        u_graphics_a = u_graphics_b;
    }

    private static void um_I_17() {
        u_graphics_a = u_graphics_c;
        u_graphics_c = null;
    }

    private static boolean um_a_57(int var0, int var1, int var2, int var3, boolean var4) {
        if (u_ai_x[0] == 2 && u_i_a_g == 45) {
            u_az_a_g[1] = true;
            if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0 || u_ab_a_g[18] > 0) {
                if (u_ai_x[1] == 0) {
                    if (u_z_w) {
                        u_z_w = false;
                    } else {
                        u_z_w = true;

                        try {
                            if (!UCls_b.um_a_41(0)) {
                                um_A_1();
                                UCls_b.um_a_49(6, 0, 1);
                            }
                        } catch (Exception e) {
                        }
                    }
                } else if (u_ai_x[1] == 1) {
                    if (u_z_i_g = !u_z_i_g) {
                        um_c_147(1638);
                    }

                    um_i_187();
                }

                um_e_165();
                return false;
            }
        }

        if (u_ai_x[0] == 2 && u_i_a_g == 45 || !u_z_s || u_ab_a_g[15] >= 0 && u_ab_a_g[18] <= 0 && u_ab_a_g[6] >= 0) {
            if (u_ab_a_g[11] < 0 || u_ab_a_g[3] < 0) {
                if (u_ai_x[var0] == 0) {
                    u_ai_x[var0] = var1 - 1;
                } else {
                    u_ai_x[var0]--;
                }

                u_az_a_g[var0] = true;
            }

            if (u_ab_a_g[12] < 0 || u_ab_a_g[9] < 0) {
                if (u_ai_x[var0] == var1 - 1) {
                    u_ai_x[var0] = 0;
                } else {
                    u_ai_x[var0]++;
                }

                u_az_a_g[var0] = true;
            }

            return false;
        } else {
            if (u_z_t && u_z_w) {
                try {
                    try {
                        if (!UCls_b.um_a_41(0) && u_i_a_g != 44) {
                            UCls_b.um_a_49(6, 0, 1);
                        }
                    } catch (Exception e2) {
                    }
                } catch (Exception e3) {
                }
            }

            return true;
        }
    }

    private static void um_J_19() throws Exception {
        if (u_z_o || u_z_n_g) {
            u_ai_x[0] = 0;
        }

        um_a_59(-1, 0, false);
        int[] ints = new int[4];
        u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        u_graphics_a.setColor(0);
        u_graphics_a.fillRect(3, 112, 234, 16);
        u_graphics_a.setColor(16711680);
        u_graphics_a.fillRect(3, 128, 234, 16);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(2, 112 + u_graphics_a.getTranslateY(), 235, 96);
        u_graphics_a.setColor(2236962);
        um_a_51(3, 144, 234, 64);
        u_graphics_a.setColor(7829367);
        um_a_51(3, 112 + 96 * (1 + u_ai_x[0]) / 3, 234, 32);
        u_aoa_b[0].u_i_b = 1;
        um_a_118(um_a_116(UCls_b.um_b_132(9), 0, 240), 0, 120, 128, 3);
        boolean var1 = false;
        int var2;
        if (u_ai_x[0] == 0) {
            u_aoa_b[0].u_i_b = 2;
            um_a_56(7, 0, 120, 160, 3, false);
            u_aoa_b[0].u_i_b = 1;
            um_a_56(6, 0, 120, 192, 3, false);
            var2 = UCls_a.um_c_144();
        } else {
            u_aoa_b[0].u_i_b = 2;
            um_a_56(6, 0, 120, 192, 3, false);
            var2 = UCls_a.um_c_144();
            u_aoa_b[0].u_i_b = 1;
            um_a_56(7, 0, 120, 160, 3, false);
        }

        u_aoa_a[36].um_a_94(u_graphics_a, 0, (240 - var2 >> 1) - u_aoa_a[36].um_b_129(0) - 25, 128 + 96 * (1 + u_ai_x[0]) / 3 - 2, 0);
        if (um_a_57(0, 2, 11, 12, true)) {
            u_z_w = u_ai_x[0] == 1;
            um_A_1();
            u_z_t = true;
            um_a_44(12, 17);
            if (u_z_w) {
                UCls_b.um_a_78("/7");
                UCls_b.um_d_160(6);
                UCls_b.um_a_49(6, 0, 1);
            }

            u_z_A = false;
        }
    }

    private static void um_n_203(int var0) throws Exception {
        if (u_z_o) {
            um_a_61(-1, 23, u_ai_t);
            if (InGamePromotion.isAvailable()) {
                if (InGamePromotion.getAvailabilityStatus() == 2) {
                    u_i_F_g = 30;
                } else if (InGamePromotion.getAvailabilityStatus() == 0) {
                    u_i_F_g = 28;
                } else if (InGamePromotion.getAvailabilityStatus() == 1) {
                    u_i_F_g = 31;
                }

                u_ai_u[1] = u_i_F_g;
                um_a_70(0, u_ai_u, 5);
            } else {
                um_a_70(0, u_ai_v, 5);
            }

            um_d_163(2, 65, 25, 2);
            um_a_59(-1, 0, true);
            u_i_cz = -1;
            um_o_205(-16777216);
            u_z_N = true;
            u_i_b_g = 0;
            u_z_u = false;
            u_str_f_g = null;
            u_str_g_g = null;
            u_z_Q = true;
            u_z_R = false;
            u_i_cS = 0;
        }

        if (u_z_Q) {
            um_e_171(false);
            var0 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
            int var1 = u_aoa_a[59].um_c_146(6);
            int var2 = u_aoa_a[59].um_b_129(6);
            u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var2 - 2, 320 - var1 - var0 - 20, 0);
            int var3 = 0;
            var1 = u_i_ct < u_i_cu ? u_i_ct : u_i_cu;
            String text = "";

            for (int var5 = 0; var5 < u_i_cS / 2; var5++) {
                var3 = u_i_cw + u_i_cx * var5;
                int var6;
                if ((var6 = (u_i_cs + var5) % u_i_ct) >= 0) {
                    String text2;
                    if (u_ai_ae != null) {
                        text2 = UCls_b.um_a_38(u_ai_ae[var6] & 268435455);
                    } else {
                        StringBuffer buffer = new StringBuffer();
                        boolean var9 = false;
                        text2 = buffer.append(UCls_b.um_a_38(0)).append(" ").append(var6 + 1).toString();
                    }

                    text = text2;
                }

                if (var6 >= 0 && var6 != u_i_E_g) {
                    um_a_91(text, false, u_i_cv, var3);
                } else if (var6 >= 0 && var6 == u_i_E_g) {
                    um_a_91(text, true, u_i_cv, var3);
                }
            }

            for (int var10 = u_i_cS / 2; var10 < var1; var10++) {
                var3 = u_i_cw + u_i_cx * var10;
                int var11;
                if ((var11 = (u_i_cs + var10) % u_i_ct) >= 0) {
                    String text3;
                    if (u_ai_ae != null) {
                        text3 = UCls_b.um_a_38(u_ai_ae[var11] & 268435455);
                    } else {
                        StringBuffer buffer2 = new StringBuffer();
                        boolean var14 = false;
                        text3 = buffer2.append(UCls_b.um_a_38(0)).append(" ").append(var11 + 1).toString();
                    }

                    text = text3;
                }

                if (var10 == u_i_cS / 2 && u_i_cS % 2 == 1) {
                    if (var11 >= 0 && var11 != u_i_E_g) {
                        um_a_91(text, false, u_i_cv + (u_aoa_a[38].um_b_129(0) >> 1), var3);
                    } else if (var11 >= 0 && var11 == u_i_E_g) {
                        um_a_91(text, true, u_i_cv + (u_aoa_a[38].um_b_129(0) >> 1), var3);
                    }
                } else if (var11 >= 0 && var11 != u_i_E_g) {
                    um_a_91(text, false, 290, var3);
                } else if (var11 >= 0 && var11 == u_i_E_g) {
                    um_a_91(text, true, 290, var3);
                }
            }

            if (++u_i_cS > var1 * 2) {
                u_i_cS = 0;
                u_z_Q = false;
            }
        } else if (u_z_R) {
            um_e_171(false);
            var0 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
            int var15 = u_aoa_a[59].um_c_146(6);
            int var16 = u_aoa_a[59].um_b_129(6);
            u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var16 - 2, 320 - var15 - var0 - 20, 0);
            int var17 = 0;
            var15 = u_i_ct < u_i_cu ? u_i_ct : u_i_cu;
            String text4 = "";

            for (int var19 = u_i_cS / 2; var19 < var15; var19++) {
                var17 = u_i_cw + u_i_cx * var19;
                int var20;
                if ((var20 = (u_i_cs + var19) % u_i_ct) >= 0) {
                    String text5;
                    if (u_ai_ae != null) {
                        text5 = UCls_b.um_a_38(u_ai_ae[var20] & 268435455);
                    } else {
                        StringBuffer buffer3 = new StringBuffer();
                        boolean var23 = false;
                        text5 = buffer3.append(UCls_b.um_a_38(0)).append(" ").append(var20 + 1).toString();
                    }

                    text4 = text5;
                }

                if (var19 == u_i_cS / 2 && u_i_cS % 2 == 1) {
                    if (var20 >= 0 && var20 != u_i_E_g) {
                        um_a_91(text4, false, u_i_cv - (u_aoa_a[38].um_b_129(0) >> 1), var17);
                    } else if (var20 >= 0 && var20 == u_i_E_g) {
                        um_a_91(text4, true, u_i_cv - (u_aoa_a[38].um_b_129(0) >> 1), var17);
                    }
                } else if (var20 >= 0 && var20 != u_i_E_g) {
                    um_a_91(text4, false, u_i_cv, var17);
                } else if (var20 >= 0 && var20 == u_i_E_g) {
                    um_a_91(text4, true, u_i_cv, var17);
                }
            }

            if (++u_i_cS > var15 * 2) {
                u_z_R = false;
                u_i_cS = 0;
                if (u_i_cz != -1) {
                    if (u_i_cz == 61) {
                        um_a_44(14, 61);
                        return;
                    }

                    if (u_i_cz != 65 && u_i_cz != 84 && u_i_cz != 64) {
                        um_d_160(u_i_cz);
                        return;
                    }

                    um_a_44(13, u_i_cz);
                    return;
                }
            }
        } else {
            um_a_107(true, 0);
            if (u_ab_a_g[u_ai_ad[u_i_bm]] > 0) {
                u_i_bm++;
            } else if (um_a_35()) {
                u_i_bm = 0;
            }

            if (u_i_bm == u_ai_ad.length) {
                u_i_bm = 0;
                if (u_z_z = !u_z_z) {
                    u_i_dz = -1;
                    u_i_dA = -1;
                    u_i_cn = 5;
                    u_z_I = true;
                    u_z_J = true;
                    u_z_K = true;
                    u_az_c[0] = true;
                    u_az_c[1] = true;
                    u_az_c[2] = true;
                    u_az_d[0] = true;
                    u_az_d[1] = true;
                    u_az_d[2] = true;
                    u_az_d[3] = true;
                    u_az_e[0] = true;
                    u_az_e[1] = true;
                    u_az_e[2] = true;
                    u_az_e[3] = true;
                    u_az_f[0] = true;
                    u_az_f[1] = true;
                    u_az_f[2] = true;
                    u_az_f[3] = true;
                }

                u_z_N = true;
            } else {
                if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    u_i_cU = 2;

                    try {
                        if ((u_ai_ae[u_i_E_g] & 268435455) != 20 && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(6, 0, 1);
                        }
                    } catch (Exception e) {
                    }

                    u_z_R = true;
                    if ((u_ai_ae[u_i_E_g] & 268435455) == 94) {
                        u_z_u = true;
                        u_i_bU = -1;
                        u_i_dB = -1;
                        u_i_dC = -1;
                        u_i_cz = 61;
                    } else if ((u_ai_ae[u_i_E_g] & 268435455) != 25) {
                        if ((u_ai_ae[u_i_E_g] & 268435455) == u_i_F_g) {
                            u_i_cz = 4;
                            UCls_b.um_c_144();
                        } else if ((u_ai_ae[u_i_E_g] & 268435455) == 13) {
                            u_i_cz = 68;
                        } else if ((u_ai_ae[u_i_E_g] & 268435455) == 17) {
                            u_i_cz = 69;
                            u_i_di = 0;
                        } else if ((u_ai_ae[u_i_E_g] & 268435455) == 143) {
                            u_i_cz = 95;
                        } else if ((u_ai_ae[u_i_E_g] & 268435455) == 20) {
                            u_i_cz = 52;
                            UCls_b.um_c_144();
                            Thread.sleep(500L);
                            UCls_b.um_a_49(6, 0, 1);
                        }
                    }
                }

                um_P_25();
                if (InGamePromotion.isAvailable() && u_z_r && u_i_G_g % 8 == 0) {
                    if (u_z_S = !u_z_S) {
                        um_f_177(230 - u_aoa_a[52].um_b_129(0), u_i_cW, u_aoa_a[52].um_b_129(0), u_aoa_a[52].um_c_146(0));
                        int[] ints = new int[4];
                        u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
                        u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
                        u_graphics_a.setColor(0);
                        u_graphics_a.fillRect(0, 0, 240, 7);
                        u_graphics_a.setColor(16711680);
                        u_graphics_a.fillRect(0, 7, 240, 7);
                        u_aoa_b[0].um_a_40(1);
                        UCls_a var26 = u_aoa_b[0];
                        int var27 = 23;
                        var26.um_a_99(u_graphics_a, UCls_b.um_a_38(23), 120, 3, 17);
                        int var28 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
                        var27 = u_aoa_a[59].um_c_146(6);
                        var0 = u_aoa_a[59].um_b_129(6);
                        u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var0 - 2, 320 - var27 - var28 - 2, 0);
                    } else {
                        u_aoa_a[52].um_a_94(u_graphics_a, 0, 230 - u_aoa_a[52].um_b_129(0), u_i_cW, 0);
                    }

                    um_f_177(0, 0, 240, 320);
                }
            }
        }
    }

    private static void um_a_61(int var0, int var1, int[] ints) {
        u_i_cF = var0;
        u_str_j_g = UCls_b.um_a_38(var1);
        var0 = UCls_a.um_c_144() + 6 + 31;
        if (u_i_cF != -1) {
            var0 += u_aoa_a[33].um_b_129(u_i_cF) + 1 + 6;
        } else {
            var0 += 6;
        }

        if (var0 > u_aoa_a[34].um_b_129(1)) {
            u_i_cD = var0 - u_aoa_a[34].um_b_129(1);
        }

        if (u_i_cD > 0) {
            u_i_cD = 0;
        }

        u_astr_c_g = new String[ints.length];

        for (int var3 = 0; var3 < u_astr_c_g.length; var3++) {
            u_astr_c_g[var3] = UCls_b.um_a_38(ints[var3]);
        }

        u_i_cE = 0;
    }

    private static void um_a_48(int var0, int var1, int var2) {
        int[] ints;
        (ints = new int[1])[0] = var2;
        um_a_61(var0, var1, ints);
    }

    private static void um_a_70(int var0, int[] ints, int var2) {
        u_ai_ae = ints;
        u_i_ct = ints.length;
        um_f_176(var0, 5);
        u_astr_b_g = null;
    }

    private static void um_f_176(int var0, int var1) {
        u_i_cu = var1;
        if ((u_i_E_g = var0 < 0 ? 0 : u_ai_s[var0]) > u_i_ct) {
            u_i_E_g = 0;
        }

        u_i_cs = 0;
        if (u_i_E_g > u_i_cu - 1) {
            u_i_cs = u_i_E_g - (u_i_cu - 1);
        }
    }

    private static void um_d_163(int var0, int var1, int var2, int var3) {
        u_i_cv = 2;
        u_i_cw = 65;
        u_i_cx = 25;
        u_i_cy = 2;
    }

    private static void um_a_59(int var0, int var1, boolean var2) {
        u_i_cA = var1;
        u_i_cB = var0;
        u_z_M = var2;
    }

    private static void um_o_205(int var0) {
        u_ai_ag = new int[u_i_cT * u_i_cT];

        for (int var1 = 0; var1 < u_ai_ag.length; var1++) {
            u_ai_ag[var1] = var0;
        }
    }

    private static void um_a_107(boolean var0, int var1) {
        if (var0) {
            if (u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) {
                do {
                    if (--u_i_E_g < u_i_cs) {
                        u_i_cs--;
                    }

                    if (u_i_E_g < 0) {
                        u_i_E_g = u_i_ct - 1;
                        u_i_cs = 0 > u_i_ct - u_i_cu ? 0 : u_i_ct - u_i_cu;
                    }
                } while ((u_ai_ae[u_i_E_g] & -2147483648) == Integer.MIN_VALUE);

                u_z_N = true;
            }

            if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                do {
                    if (++u_i_E_g > u_i_cs + u_i_cu - 1) {
                        u_i_cs++;
                    }

                    if (u_i_E_g == u_i_ct) {
                        u_i_E_g = 0;
                        u_i_cs = 0;
                    }
                } while ((u_ai_ae[u_i_E_g] & -2147483648) == Integer.MIN_VALUE);

                u_z_N = true;
            }
        }

        if ((u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0 || u_ab_a_g[18] > 0) && (var1 & 4) != 0) {
            try {
                UCls_b.um_c_144();
                UCls_b.um_a_49(6, 0, 1);
                return;
            } catch (Exception e) {
            }
        }
    }

    private static void um_b_141(boolean param0) { int var0 = param0 ? 1 : 0;
        int var1 = u_i_cw;
        if (((var0) != 0)) {
            if (u_i_I_g == 60 && u_z_T) {
                u_i_E_g = 3;
                u_z_T = false;
            }

            int var2 = (u_i_ct < u_i_cu ? u_i_ct : u_i_cu) - 1;
            u_i_cW = -100;

            for (int var3 = 0; var3 <= var2; var3++) {
                int var4;
                if ((var4 = (u_i_cs + var3) % u_i_ct) >= 0 && var4 != u_i_E_g) {
                    String text = null;
                    String text2;
                    if (u_ai_ae != null) {
                        text2 = UCls_b.um_a_38(u_ai_ae[var4] & 268435455);
                    } else {
                        StringBuffer buffer = new StringBuffer();
                        ;
                        text2 = buffer.append(UCls_b.um_a_38(0)).append(" ").append(var4 + 1).toString();
                    }

                    text = text2;
                    um_a_91(text2, false, u_i_cv, var1);
                    if (InGamePromotion.isAvailable() && text.compareTo(UCls_b.um_a_38(u_i_F_g)) == 0) {
                        u_i_cW = var1 + 3;
                    }
                }

                var1 += u_i_cx;
            }

            if (u_i_a_g == 18 && u_i_ct > u_i_cu) {
                u_aoa_a[36].um_a_94(u_graphics_a, 2, u_i_cv + 13, u_i_cw - u_aoa_a[36].um_c_146(2) - 1, 0);
                u_aoa_a[36].um_a_94(u_graphics_a, 3, u_i_cv + 13, var1 - 1, 0);
            }
        }

        var1 = u_i_E_g;
        if (u_i_E_g >= 0) {
            String text3;
            if (u_ai_ae != null) {
                text3 = UCls_b.um_a_38(u_ai_ae[var1] & 268435455);
            } else {
                StringBuffer buffer2 = new StringBuffer();
                boolean var10 = false;
                text3 = buffer2.append(UCls_b.um_a_38(0)).append(" ").append(var1 + 1).toString();
            }

            String text4 = text3;
            var1 = u_i_cw + u_i_cx * (u_i_E_g - u_i_cs);
            if (((var0) != 0)) {
                um_a_91(text4, true, u_i_cv, var1);
                return;
            }

            int clipX = u_graphics_a.getClipX();
            int clipY = u_graphics_a.getClipY();
            int clipWidth = u_graphics_a.getClipWidth();
            var0 = u_graphics_a.getClipHeight();
            um_f_177(0, var1, 240, 13);
            um_a_91(text4, true, u_i_cv, var1);
            um_f_177(clipX, clipY, clipWidth, var0);
        }
    }

    private static void um_a_91(String text, boolean var1, int var2, int var3) {
        int[] ints = new int[4];
        int[] ints2 = new int[4];
        u_aoa_a[38].um_a_123(ints, 0, 0, 0, 0);
        u_aoa_a[38].um_a_122(ints2, 0, 0);
        if (u_i_cU > 0) {
            u_i_cU--;
        }

        if (var1) {
            u_aoa_a[38].um_a_94(u_graphics_a, 0, -ints[0], var3, 0);
            if (u_i_cU % 2 == 0) {
                u_aoa_b[0].um_a_40(2);
            } else {
                u_aoa_b[0].um_a_40(1);
            }
        } else {
            u_aoa_a[38].um_a_94(u_graphics_a, 0, -ints[0] - (ints2[2] - ints2[0]), var3, 0);
            u_aoa_b[0].um_a_40(1);
        }

        int var6 = 16777215;
        u_graphics_a.setColor(var6);
        if (InGamePromotion.isAvailable() && text.compareTo(UCls_b.um_a_38(u_i_F_g)) == 0) {
            u_i_cW = var3 + 3;
            if (var1) {
                u_aoa_b[0].um_a_40(2);
            } else {
                u_aoa_b[0].um_a_40(3);
            }
        }

        int var7 = 0;
        if (var1) {
            u_graphics_a.setClip(ints2[2] - ints2[0] + 3, 0, ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 3, 320);
        } else {
            u_graphics_a.setClip(3, 0, ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 3, 320);
        }

        var7 = ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 6;
        u_aoa_b[0].um_a_82(text, 0, -1);
        int var8;
        if ((var8 = UCls_a.um_c_144()) > var7 && var1) {
            var2 += u_i_cV;
            if ((u_i_cV -= 2) < -var8) {
                u_i_cV = ints[2] - ints[0] - (ints2[2] - ints2[0]) - 33;
            }
        } else if (var8 > var7) {
            int var9 = 0;

            while (UCls_a.um_c_144() > var7) {
                var9++;
                u_aoa_b[0].um_a_82(text, 0, text.length() - var9);
            }

            int var10 = text.length() - var9;
            text = text.substring(0, var10 - 3) + "...";
        }

        if (var1) {
            u_aoa_b[0].um_a_99(u_graphics_a, text, var2 + (ints2[2] - ints2[0]) + 2, var3 + 4, 20);
        } else {
            u_aoa_b[0].um_a_99(u_graphics_a, text, 2, var3 + 4, 20);
        }

        u_graphics_a.setClip(0, 0, 240, 320);
    }

    private static void um_p_205(int var0) throws Exception {
        if (u_z_o) {
            um_a_48(0, 13, 14);
            um_a_121(u_ai_aj);
            u_i_cz = -1;
            um_a_59(2, 0, true);
            u_z_N = true;
        }

        um_a_68(u_i_H_g, true, 1);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            if ((u_ai_ai[u_i_cZ] & 268435455) == 12) {
                u_z_w = !u_z_w;
                um_A_1();
                u_z_N = true;
            } else if ((u_ai_ai[u_i_cZ] & 268435455) == 92) {
                if (u_z_i_g = !u_z_i_g) {
                    um_c_147(1638);
                }

                um_i_187();
                u_z_N = true;
            } else if ((u_ai_ai[u_i_cZ] & 268435455) == 16) {
                u_i_cz = 99;
            }

            try {
                if (!UCls_b.um_a_41(0) && (u_ai_ai[u_i_cZ] & 268435455) != 92) {
                    UCls_b.um_a_49(6, 0, 1);
                }
            } catch (Exception e) {
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cz = 18;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            boolean var2 = u_z_N | u_z_n_g;
            um_e_171(false);
            byte var3 = 0;
            if (u_i_a_g == 68) {
                if (u_i_cZ == 0) {
                    u_i_cX = 7829367;
                    u_i_cY = 2236962;
                } else if (u_i_cZ == 1) {
                    u_i_cY = 7829367;
                    u_i_cX = 2236962;
                } else {
                    u_i_cX = 2236962;
                    u_i_cY = 2236962;
                }

                var3 = 96;
                byte var4 = 96;
                var4 = 112;
                var4 = 3;

                for (int var5 = 0; var5 < u_ai_aj.length; var5++) {
                    u_graphics_a.setColor(u_i_cZ == var5 ? 7829367 : 2236962);
                    um_a_51(3, 112 + var5 * 96 / u_ai_aj.length, 234, 96 / u_ai_aj.length);
                }

                u_graphics_a.setColor(0);
                u_graphics_a.drawRect(2, 111, 235, 97);
            }

            if (u_i_a_g != 99 && u_i_a_g != 98) {
                um_g_181(120, (320 - var3) / 2 + var3 / (2 * u_ai_aj.length));
            }

            if (var2) {
                u_z_N = false;
            }
        }
    }

    private static void um_a_121(int[] ints) {
        u_i_cZ = 0;
        u_ai_ai = ints;
    }

    private static void um_a_68(int var0, boolean var1, int var2) {
        if (u_ab_a_g[11] <= 0 && u_ab_a_g[3] <= 0) {
            if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                if (++u_i_cZ >= u_ai_ai.length) {
                    u_i_cZ = 0;
                }

                u_z_N = true;
            }
        } else {
            if (--u_i_cZ < 0) {
                u_i_cZ = u_ai_ai.length - 1;
            }

            u_z_N = true;
        }
    }

    private static void um_g_181(int var0, int var1) {
        var0 = var1;

        for (int var2 = 0; var2 < u_ai_ai.length; var2++) {
            if (var2 == u_i_cZ) {
                if (u_i_a_g == 99 || u_i_a_g == 52) {
                    u_aoa_a[36].um_a_94(u_graphics_a, 0, 33, var0 - 2, 0);
                }

                u_aoa_b[0].um_a_40(2);
            } else {
                u_aoa_b[0].um_a_40(1);
            }

            byte var3 = -1;
            if (u_ai_ai[var2] == 4) {
                var3 = (byte)(u_z_w ? 10 : 11);
            } else if (u_ai_ai[var2] == 9) {
                var3 = (byte)(u_z_v ? 11 : 10);
            } else if (u_ai_ai[var2] == 12) {
                var3 = (byte)(u_z_w ? 10 : 11);
            } else if (u_ai_ai[var2] == 92) {
                var3 = (byte)(u_z_i_g ? 10 : 11);
            }

            if (u_i_a_g != 99 && u_i_a_g != 52) {
                String text = "";
                text = text + UCls_b.um_a_38(u_ai_ai[var2]);
                if (var3 != -1) {
                    text = text + "  " + UCls_b.um_a_38(var3);
                }

                u_aoa_b[0].um_a_99(u_graphics_a, text, 120, var0, 3);
            } else if (var3 == -1) {
                u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(u_ai_ai[var2]), 120, var0, 3);
            } else {
                u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(u_ai_ai[var2]) + " " + UCls_b.um_a_38(var3), 120, var0, 3);
            }

            var0 += 32;
        }
    }

    private static void um_K_20() {
        if (u_z_o) {
            u_i_x_g = 0;
            u_graphics_b = (u_image_a_g = Image.createImage(240, 320)).getGraphics();
            um_a_48(-1, 143, 0);
            u_i_dq = 2;
            u_i_P_g = -1;
            u_i_O_g = 144;
            u_i_N_g = 0;
            u_str_b_g = (u_str_b_g = UCls_b.um_a_38(u_i_O_g)).replace('^', '\n');
            u_i_Q_g = 0;
            if ((u_str_c_g = GloftSORA.u_gloftSORA_a.getAppProperty("MIDlet-Version")) == null || u_str_c_g.length() == 0) {
                u_str_c_g = "0.0.0";
            }

            um_a_59(2, -1, true);
            um_H_15();
            byte var0 = 0;
            u_graphics_a.setColor(var0);
            um_e_170(0, 0, 240, 320);
            um_I_17();
        }

        if (u_ab_a_g[19] > 0) {
            um_d_160(18);
        } else {
            if ((u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) && u_i_dq < 10) {
                u_i_dq++;
            } else if ((u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) && u_i_dq > 0) {
                u_i_dq--;
            }

            int var1;
            int var2 = (var1 = (u_i_P_g + u_i_dq) % 260) / 20;
            if (u_i_Q_g > 0) {
                um_H_15();
                if (u_i_Q_g == 79) {
                    um_a_51(0, var1, 240, 79);
                    u_i_N_g = u_str_b_g.length() + 1;
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(65, var1, 110, 30);
                    if (var1 + u_i_Q_g > 320) {
                        int var3 = 320 - var1 - u_aoa_b[0].u_as_b[1];
                        u_graphics_a.setColor(0);
                        um_a_51(0, 0, 240, 79 - var3);
                        u_graphics_a.setColor(0);
                        um_a_51(65, 0, 110, 30 - var3);
                    }

                    u_graphics_a.setColor(0);
                }

                um_I_17();
                u_i_Q_g--;
            } else if (u_i_P_g / 20 != var2) {
                if (u_i_N_g >= u_str_b_g.length()) {
                    if (++u_i_O_g <= 190) {
                        u_str_b_g = null;
                        String text = UCls_b.um_a_38(u_i_O_g);
                        if (u_i_O_g == 145) {
                            text = text + "  " + u_str_c_g;
                        }

                        u_str_b_g = text;
                        u_i_N_g = 0;
                    } else if (u_i_O_g > 203) {
                        u_i_P_g = -1;
                        u_i_O_g = 144;
                        u_i_N_g = 0;
                        u_str_b_g = UCls_b.um_a_38(u_i_O_g);
                    }

                    u_str_b_g = u_str_b_g.replace('^', '\n');
                }

                um_H_15();
                var2 *= 20;
                um_a_51(0, var2, 240, 20);
                if (u_str_b_g.length() != 0 && u_i_O_g <= 190 && u_i_Q_g == 0) {
                    int var5 = u_i_N_g;

                    while (var5 < u_str_b_g.length() && u_str_b_g.charAt(var5) == ' ') {
                        var5++;
                    }

                    u_i_N_g = um_a_83(u_str_b_g, 0, var5, 240);
                    UCls_a.u_i_d = var5;
                    UCls_a.u_i_e = u_i_N_g;
                    if (u_str_b_g.charAt(0) == 165 && UCls_a.u_i_d == 0) {
                        UCls_a.u_i_d++;
                    }

                    if (u_i_x_g != 0) {
                        u_aoa_b[0].um_a_40(u_i_x_g);
                    }

                    um_a_85(u_str_b_g, 0, 120, var2 + u_aoa_b[0].u_as_b[1], 17);
                    UCls_a.u_i_d = -1;
                    UCls_a.u_i_e = -1;
                    u_i_N_g++;
                }

                um_I_17();
            }

            u_graphics_a.setClip(0, 0, 240, 320);
            int var6 = 0;
            u_graphics_a.setColor(var6);
            um_e_170(0, 0, 240, 320);
            um_e_171(false);
            u_i_P_g = var1;
            if (var1 < 240) {
                um_b_136(0, 40, 240, 240 - var1);
                u_graphics_a.drawImage(u_image_a_g, 0, 40 - var1 - 20, 0);
            }

            var6 = Math.min(var1, 240);
            um_b_136(0, 280 - var6, 240, var6);
            u_graphics_a.drawImage(u_image_a_g, 0, 280 - var1, 0);
            u_graphics_a.setClip(0, 0, 240, 320);
        }
    }

    private static void um_L_21() {
        if (u_z_o) {
            um_a_48(-1, 17, 0);
            um_a_59(2, -1, true);
            um_h_188(0, u_ai_ak.length / 2);
            um_c_157(true);
            u_i_de = 1;
        }

        if (u_z_o || u_z_n_g) {
            um_e_171(false);
        }

        um_f_175();
        if (u_ab_a_g[19] > 0) {
            um_d_160(18);
        }

        if (u_i_dc == u_i_di && !u_z_o) {
            if (u_i_db < 10) {
                u_i_db++;
                return;
            }
        } else {
            u_i_dd = 0;
            String text = (um_a_81(UCls_b.um_a_38(u_ai_ak[u_i_di << 1]), 0, 200) + "\n\n" + um_a_81(UCls_b.um_a_38(u_ai_ak[(u_i_di << 1) + 1]), 0, 200))
                .replace('°', 'º');
            int var1 = 1;
            int var2 = 0;
            int var3 = 0;

            while (var2 < text.length()) {
                if (text.charAt(var2) == '\n') {
                    var1++;
                }

                var2++;
            }

            u_astr_d_g = new String[var1];
            int var4 = 0;
            var3 = 0;

            while (var4 < var1) {
                if ((var2 = text.indexOf("\n", var3)) < 0) {
                    var2 = text.length();
                }

                u_astr_d_g[var4++] = text.substring(var3, var2);
                var3 = var2 + 1;
            }

            u_i_dc = u_i_di;
            u_i_da = 0;
            u_i_db = 0;
        }

        um_f_177(0, 28, 240, 292);
        byte var5 = 0;
        u_graphics_a.setColor(var5);
        um_e_170(0, 28, 240, 264);
        um_f_177(0, 28, 240, 264 - u_aoa_b[0].um_a_33() - 5);
        if ((u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) && u_i_de < 10) {
            u_i_de++;
        } else if ((u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) && u_i_de > 0) {
            u_i_de--;
        }

        int var6 = 5;

        for (int i = 0; var6 <= 264 - u_aoa_b[0].um_a_33() - 3 && i + u_i_dd < u_astr_d_g.length; var6 += u_aas_c[0][1] + u_aas_c[0][2]) {
            if (u_i_da >= u_aas_c[0][1] + u_aas_c[0][2] + 3) {
                u_i_da = 3;
                u_aoa_b[0].um_a_40(u_i_df);
                u_aoa_b[0].um_a_99(u_graphics_a, u_astr_d_g[u_i_dd], 0, 320, 0);
                u_i_df = u_aoa_b[0].um_b_125();
                u_i_dd++;
            }

            if (u_i_dd == u_astr_d_g.length) {
                u_i_dd = 0;
                u_i_da = 36 - (292 - u_aoa_b[0].um_a_33() - 3);
                break;
            }

            if (i == 0) {
                u_aoa_b[0].um_a_40(u_i_df);
            }

            if (u_i_dd + i - 1 >= 0) {
                u_aoa_b[0].um_a_40(UCls_a.um_a_75(u_astr_d_g[u_i_dd + i - 1]));
            }

            u_aoa_b[0].um_a_100(u_graphics_a, u_astr_d_g[u_i_dd + i++], 120, 31 - u_i_da + var6, 17, false);
            if (i == 0) {
                u_i_df = u_aoa_b[0].um_b_125();
            }
        }

        if (var6 >= 264 - u_aoa_b[0].um_a_33() - 3 || u_i_dd != 0) {
            u_i_da = u_i_da + u_i_de;
        }

        u_aoa_b[0].um_a_40(2);
        um_f_177(0, 0, 240, 320);
        um_a_85("< " + (u_i_di + 1) + "/" + u_ai_ak.length / 2 + " >", 0, 120, 290 - u_aoa_b[0].um_a_33(), 1);
    }

    private static void um_h_188(int var0, int var1) {
        u_i_di = var0;
        u_i_dj = var1;
        byte var2 = 36;
        u_oa_e = u_aoa_a[36];
        u_i_dk = 1;
        uu_z_T = true;
    }

    private static void um_c_157(boolean var0) {
        um_c_153(0, var0);
        um_c_153(1, var0);
    }

    private static void um_d_164(boolean var0) {
        u_z_P = var0;
        um_c_153(2, var0);
        um_c_153(3, var0);
    }

    private static void um_b_138(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        int var2 = 0;
        u_aoa_a[41].um_b_129(14);
        u_aoa_a[41].um_c_146(14);
        int var3 = 0;
        var1 = var3 + 0;
        var3 = (byte)3;
        int var4 = var3 + 0;
        switch (um_d_159(2)) {
            case 1:
                var3 = (byte)1;
                var1 = var3 + 0;
                break;
            case 2:
                if (u_i_E_g > 0) {
                    var3 = (byte)2;
                    var1 = var3 + 0;
                }
        }

        switch (um_d_159(3)) {
            case 1:
                var3 = (byte)4;
                var4 = var3 + 0;
                break;
            case 2:
                if (u_i_E_g < ((Object[])null).length / 2 - 1 && um_f_175(6)) {
                    var3 = (byte)5;
                    var4 = var3 + 0;
                }
        }

        ;
        if (((int[])null)[0] != -1) {
            UCls_a var5 = u_aoa_a[33];
            int var6 = 1;
            if (u_i_a_g != 87 || u_i_cG != 0) {
                int var7 = 0 + u_i_E_g * 14;
                int var8 = 13;
                var8 = (byte)13;
                var8 = (short)136;
                var8 = var7;
                var3 = 2251907;
                u_graphics_a.setColor(var3);
                um_e_170(var8, 136, 14, 13);
                var3 = 7136511;
                u_graphics_a.setColor(var3);
                um_g_182(var8, 136, var8 + 13 - 1, 136);
                um_g_182(var8, 136, var8, 148);
                um_g_182(var8 + 13, 136, var8 + 13, 148);
                um_g_182(var8, 148, var8 + 13, 148);
            }

            for (byte var9 = 0; var9 < ((Object[])null).length; var6++) {
                int var10 = ((int[])null)[var9];
                int var11 = var2 + (14 - var5.um_b_129(var10) >> 1);
                var3 = 136 + (15 - var5.um_c_146(var10) >> 1);
                int var12 = 0 + (14 - var5.um_b_129(var10) >> 1);
                if (um_f_175(var6)) {
                    var5.um_a_40(0);
                } else {
                    var5.um_a_40(1);
                }

                if (var10 == 0) {
                }

                var5.um_a_94(u_graphics_a, var10, var11, var3, 0);
                if (var10 == 0) {
                }

                var9 += 2;
                var2 += 14;
            }

            ;
            if (u_z_P) {
                return;
            }
        } else {
            ;
        }
    }

    private static void um_i_189(int var0, int var1) {
        um_a_58(0, var1 + 10, 1, true);
        um_a_58(240, var1 + 10, 0, false);
    }

    private static boolean um_f_175() {
        if (u_i_do == 0) {
            if (um_d_159(1) == 2 && um_d_159(0) == 2) {
                if (uu_z_T) {
                    if ((u_i_dl = u_i_dl - u_i_dk) <= UCls_b.um_a_37(2)) {
                        u_i_dl = UCls_b.um_a_37(2);
                        u_i_dk = -1;
                        uu_z_T = false;
                    }
                } else {
                    u_i_dk = UCls_b.um_b_129(u_i_dk);
                    if ((u_i_dl = u_i_dl + u_i_dk) >= UCls_b.um_a_37(12)) {
                        u_i_dl = UCls_b.um_a_37(12);
                        u_i_dk = 1;
                        uu_z_T = true;
                    }
                }
            }

            if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
                if (u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
                    if (u_i_a_g == 69 || (!u_z_u || !um_c_149(u_i_di)) && (u_i_b_g != 1 || uu_ai_ae == null || !um_e_168(u_ai_af[uu_ai_ae[u_i_di] + 2]))) {
                        return um_g_179();
                    } else if (u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) {
                        u_z_N = true;
                        return true;
                    } else if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                        u_z_N = true;
                        return true;
                    } else {
                        return um_g_179();
                    }
                } else {
                    if (u_i_di < u_i_dj - 1) {
                        u_i_di++;
                    } else {
                        u_i_di = 0;
                    }

                    u_i_dM = 235;
                    u_i_dm = 0;
                    um_q_209(1);
                    u_z_N = true;
                    return true;
                }
            } else {
                if (u_i_di > 0) {
                    u_i_di--;
                } else {
                    u_i_di = u_i_dj - 1;
                }

                u_i_dM = 235;
                u_i_dm = 0;
                um_q_209(0);
                u_z_N = true;
                return true;
            }
        } else {
            return um_g_179();
        }
    }

    private static boolean um_g_179() {
        if (u_i_dg != -1) {
            u_j_n = u_j_n + u_i_H_g;
            u_ai_am[u_i_dg] = 2;
            u_i_dg = -1;
            return true;
        } else {
            return false;
        }
    }

    private static void um_q_209(int var0) {
        if (var0 < u_ai_am.length && var0 >= 0) {
            if (var0 != u_i_dg) {
                if (u_i_dg != -1) {
                    u_ai_am[u_i_dg] = 2;
                }

                u_i_dg = var0;
                u_ai_am[u_i_dg] = 1;
                u_j_n = 0L;
            }
        }
    }

    private static int um_d_159(int var0) {
        return var0 < u_ai_am.length && var0 >= 0 ? u_ai_am[var0] : 0;
    }

    private static void um_c_153(int var0, boolean var1) {
        if (var0 < u_ai_am.length && var0 >= 0) {
            u_ai_am[var0] = var1 ? 2 : 0;
        }
    }

    private static void um_a_58(int var0, int var1, int var2, boolean var3) {
        var0 += var3 ? -UCls_b.um_b_129(u_i_dl) : UCls_b.um_b_129(u_i_dl);
        u_oa_e.um_a_94(u_graphics_a, var2, var0, var1, 0);
    }

    private static void um_r_209(int var0) {
        if (u_astr_c_g != null && u_astr_c_g.length == 1) {
            u_astr_c_g[0] = UCls_b.um_a_38(var0);
        }
    }

    private static void um_e_171(boolean var0) {
        if (u_i_a_g != 95 && u_aoa_a[37] != null) {
            int[] ints = new int[4];
            u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
            u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
            if (u_i_a_g == 61) {
                int var2 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
                int var3 = u_aoa_a[59].um_c_146(6);
                int var4 = u_aoa_a[59].um_b_129(6);
                u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var4 - 2, 320 - var3 - var2 - 20, 0);
            }
        }

        short var5 = 0;
        u_graphics_a.setColor(0);
        u_graphics_a.fillRect(0, 0, 240, 14);
        u_graphics_a.fillRect(0, 292, 240, 14);
        u_graphics_a.setColor(16711680);
        u_graphics_a.fillRect(0, 14, 240, 14);
        u_graphics_a.fillRect(0, 306, 240, 14);
        u_aoa_b[0].um_a_40(1);
        u_aoa_b[0].um_a_99(u_graphics_a, u_str_j_g, 120, 14, 3);
        if (var0) {
            if (u_aoa_a[59] != null) {
                if (u_i_a_g == 66) {
                    var5 = 64;
                    u_graphics_a.setColor(4473924);
                    u_graphics_a.fillRect(0, 64, 240, 20);
                } else if (u_i_a_g == 67) {
                    var5 = 116;
                    u_aoa_a[59].um_a_94(u_graphics_a, 1, 0, 116, 0);
                } else {
                    var5 = 160;
                    u_aoa_a[59].um_a_94(u_graphics_a, 1, 0, 160, 0);
                }
            }

            if (u_i_a_g == 67) {
                int var6;
                u_str_k = UCls_b.um_a_38(var6 = 325 + UCls_b.um_b_133(0, 1000) % 6);
            }

            int[] ints2 = new int[4];
            u_aoa_a[59].um_a_123(ints2, 1, 0, 0, 0);
            u_aoa_b[0].um_a_82(u_astr_c_g[u_i_cE], 0, -1);
            int var8;
            if ((var8 = UCls_a.um_c_144()) > ints2[2] - ints2[0] - 25 && --u_i_dm < -var8) {
                u_i_dm = ints2[2] - ints2[0] - 25;
            }

            u_graphics_a.setClip(0, 0, ints2[2] - ints2[0] - 20, 320);
            if (u_i_b_g == 1 && u_i_a_g == 66 && u_i_di == 0) {
                u_astr_c_g[u_i_cE] = UCls_b.um_a_38(128);
            }

            if (u_i_a_g == 66) {
                u_graphics_a.setClip(0, 0, 240, 320);
                u_aoa_b[0].um_a_99(u_graphics_a, u_astr_c_g[u_i_cE], 120, var5 + 10, 3);
            } else {
                u_aoa_b[0].um_a_99(u_graphics_a, u_astr_c_g[u_i_cE], u_i_dm + 5, var5 + 2, 20);
            }

            u_graphics_a.setClip(0, 0, 240, 320);
        }
    }

    private static void um_s_211(int var0) {
        if (u_i_b_g == 1) {
            um_E_10(u_i_cn - 2);
        } else {
            um_E_10(u_i_cn);
        }

        if (u_z_o) {
            u_i_do = 0;
            um_D_8(u_ai_aw[1]);
            um_B_4(u_ai_aw[2]);
            if (u_i_dB != -1 && um_d_163(u_i_dB)) {
                u_i_di = u_i_dB;
            } else {
                u_i_di = 0;
            }

            u_i_E_g = u_i_di;
            int var1 = 0;
            u_i_dh = 0;
            um_a_59(2, 0, true);
            u_i_cz = -1;
            var1 = 5 * u_i_di;
            um_a_48(6, 27, u_ai_al[var1]);
            um_t_213(u_ai_al[var1 + 3]);
            if (u_i_b_g == 1) {
                um_h_188(u_i_di, u_ai_ay.length / 3);
                u_i_dn = u_ai_aK[u_i_di];
            } else {
                um_h_188(u_i_di, u_ai_al.length / 5);
            }

            um_c_157(true);
            u_z_N = true;
            u_z_u = true;
            u_i_dM = 235;
            u_i_dm = 0;
        }

        um_a_107(false, 0);
        int var2 = 0;
        if (um_f_175()) {
            u_z_N = true;
            if (u_i_b_g == 1) {
                um_r_209(u_ai_aK[u_i_di]);
                um_t_213(u_ai_aK[u_i_di]);
            } else {
                var2 = 5 * u_i_di;
                um_r_209(u_ai_al[var2]);
                um_t_213(u_ai_al[var2 + 3]);
            }

            boolean var3 = true;
            u_i_dh = 1;
        } else if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!UCls_b.um_a_41(0) && um_d_163(u_i_bY)) {
                    UCls_b.um_a_49(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if (u_i_b_g == 1) {
                u_i_dn = u_ai_aK[u_i_di];
            }

            var2 = 5 * u_i_di;
            if (!um_d_163(u_i_bY = u_ai_al[var2 + 4])) {
                u_z_U = true;
                um_V_31();
                return;
            }

            u_i_cC = 0;
            u_i_v_g = 13097;
            if (u_i_b_g == 1) {
                u_b_c_g = (byte)u_i_di;
            }

            u_i_cz = 40;
            u_i_do = 0;
        } else if (u_ab_a_g[19] > 0) {
            u_i_cz = 67;
            u_i_do = 0;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            int var5;
            if ((var5 = ((u_z_N | u_z_n_g) ? 1 : 0)) != 0) {
                var5 = 5 * u_i_di;
                int var6 = u_ai_al[var5 + 4];
                um_e_171(true);
                int var7 = 128;
                if (u_i_b_g == 1) {
                    int[] ints = new int[4];
                    u_aoa_a[40].um_a_123(ints, 0, 0, 0, 0);
                    var7 = 140 - (ints[3] - ints[1]) - 2;
                    um_i_189(18, 108);
                    int var9 = 5 * u_ai_ay[u_i_di * 3];
                    var9 = u_ai_al[var9 + 1];
                    um_a_102(u_aimage_b_g[var9], (240 - (u_aimage_b_g[var9].getWidth() << 1)) / 3, 140, 20);
                    var9 = 5 * u_ai_ay[u_i_di * 3 + 1];
                    var9 = u_ai_al[var9 + 1];
                    um_a_102(u_aimage_b_g[var9], 240 - (240 - (u_aimage_b_g[var9].getWidth() << 1)) / 3, 140, 24);
                    var9 = 5 * u_ai_ay[u_i_di * 3 + 2];
                    var9 = u_ai_al[var9 + 1];
                    um_a_102(u_aimage_b_g[var9], 120 - u_aimage_b_g[var9].getWidth() / 2, 155, 20);
                } else {
                    if (u_i_b_g == 0) {
                        um_i_189(18, 140 + u_i_do * u_aimage_b_g[u_ai_al[var5 + 1]].getHeight());
                        if (u_ab_a_g[12] > 0 || u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0 || u_ab_a_g[9] > 0) {
                            if (u_i_do == 0) {
                                u_i_do = 1;
                            } else {
                                u_i_do = 0;
                            }
                        }

                        if (u_i_do == 1) {
                            if (u_ab_a_g[13] > 0 || u_ab_a_g[5] > 0) {
                                if (u_i_dp > 0) {
                                    u_i_dp--;
                                }

                                if (u_i_dp == 0) {
                                    u_i_dp = 5;
                                }
                            }

                            if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                                if (u_i_dp < 6) {
                                    u_i_dp++;
                                }

                                if (u_i_dp == 6) {
                                    u_i_dp = 1;
                                }
                            }
                        }

                        um_a_86(UCls_b.um_a_38(43) + "  " + u_i_dp, 0, 120, 140 + u_aimage_b_g[u_ai_al[var5 + 1]].getHeight() + 7, 65, true);
                    } else {
                        um_i_189(18, 108);
                    }

                    switch (u_i_dh) {
                        case 0:
                            um_a_102(u_aimage_b_g[u_ai_al[var5 + 1]], 120 - u_aimage_b_g[u_ai_al[var5 + 1]].getWidth() / 2, 140, 20);
                            break;
                        case 1:
                            um_a_102(u_aimage_b_g[u_ai_al[var5 + 1]], 120 - u_aimage_b_g[u_ai_al[var5 + 1]].getWidth() / 2, 140, 20);
                    }
                }

                if (u_i_b_g == 3) {
                    u_aoa_b[0].um_a_99(u_graphics_a, "" + um_a_38(u_ai_ax[u_i_di]), 120, 140 + u_aimage_b_g[u_ai_al[var5 + 1]].getHeight() / 2, 17);
                }

                if (!um_d_163(var6)) {
                    u_aoa_a[40].um_a_94(u_graphics_a, 0, 120, var7, 1);
                    um_a_59(2, -1, true);
                    u_z_U = true;
                    um_V_31();
                    return;
                }

                if (u_i_b_g == 1) {
                    switch (u_i_bT) {
                        case 0:
                            if (u_az_d[u_i_di]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(105, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(106, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 + 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 2, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 2, 34, 34, 0, 360);
                            }
                            break;
                        case 1:
                            if (u_az_e[u_i_di]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(105, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(106, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 + 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 2, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 2, 34, 34, 0, 360);
                            }
                            break;
                        case 2:
                            if (u_az_f[u_i_di]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(105, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(106, var7 - 15, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 + 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 30, 30, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(105, var7 - 15 - 1, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15, 32, 32, 0, 360);
                                u_graphics_a.drawArc(104, var7 - 15 - 2, 32, 32, 0, 360);
                                u_graphics_a.drawArc(103, var7 - 15 - 2, 34, 34, 0, 360);
                            }
                    }
                }

                um_a_59(2, 0, true);
                u_z_U = false;
            }
        }
    }

    private static void um_t_213(int var0) {
        byte var1 = 8;
        boolean var2 = true;
        byte var3 = 30;
        u_str_l = UCls_b.um_a_38(var0);
        u_i_dq = 1;
        u_aoa_b[0].um_a_82(u_str_l, 0, u_str_l.length());
    }

    private static void um_u_215(int var0) {
        switch (var0) {
            case 0:
                u_i_cH = 0;
                u_i_cJ = u_i_cR;
                break;
            case 1:
                u_i_cH = 0;
        }

        u_i_cI = var0;
    }

    private static int um_b_125() {
        if (uu_ai_ae == null) {
            return 0;
        }

        int var0 = uu_ai_ae[u_i_di];
        return u_ai_af[var0];
    }

    private static int um_c_144_d() {
        if (uu_ai_ae == null) {
            return 0;
        }

        int var0 = uu_ai_ae[u_i_di];
        return u_ai_af[var0 + 1];
    }

    private static void um_v_217(int var0) throws Exception { boolean var9 = false;
        if (u_z_I && !u_z_J && !u_z_K) {
            um_C_6(3);
        } else if (u_z_I && u_z_J && !u_z_K) {
            um_C_6(4);
        } else if (u_z_I && u_z_J && u_z_K) {
            um_C_6(5);
        } else if (!u_z_I && u_z_J && u_z_K) {
            um_B_4(4);
            um_B_4(5);
            u_i_dz = 55;
        } else if (!u_z_I && u_z_J && !u_z_K) {
            um_B_4(4);
            u_i_dz = 23;
        } else if (!u_z_I && !u_z_J && !u_z_K) {
            um_C_6(2);
        }

        if (u_z_o) {
            if (u_i_dC != -1 && um_c_149(u_i_dC)) {
                u_i_di = u_i_dC;
            } else {
                u_i_di = 0;
            }

            int var1 = u_ai_s[8];
            boolean var2 = true;
            int var3 = 1;
            int var4 = 0;
            var3 = var1;
            u_i_cG = -1;
            int var5 = 0;
            uu_ai_ae = new int[u_ai_af.length / 10];
            UCls_b.um_a_78("/5");

            for (byte var6 = 0; var6 < u_ai_af.length; var6 += 10) {
                int var7;
                var4 = var7 = u_ai_af[var6 + 2];
                int var8 = 0;

                while (true) {
                    if (var8 >= u_ai_aw.length) {
                        var9 = false;
                        break;
                    }

                    if (var4 == u_ai_aw[var8 + 2]) {
                        var9 = true;
                        break;
                    }

                    var8 += 3;
                }

                if (var9) {
                    uu_ai_ae[var5++] = var6;
                    int var10 = u_ai_af[var6 + 3];
                    if (u_aoa_a[var10] == null) {
                        um_a_67(var10, false);
                    }
                }
            }

            UCls_b.um_a_34();
            um_h_188(var3, var5);
            um_u_215(0);
            um_a_48(4, 38, um_b_125());
            um_a_59(2, 0, true);
            u_ai_s[17] = 1;
            um_t_213(um_c_144_d());
            boolean var11 = false;
            if (u_i_cG == 0) {
                boolean var12 = false;
            } else {
                u_i_cG = 0;
                if (true) {
                    um_c_157(true);
                    um_d_164(false);
                } else if (u_i_cG == 1) {
                    um_c_157(false);
                    um_d_164(true);
                }

                boolean var13 = true;
            }

            u_i_cz = -1;
            u_z_N = true;
            u_i_dM = 235;
            u_i_dm = 0;
        }

        um_a_107(false, 0);
        var0 = u_i_H_g;
        int var14;
        if (u_i_cI == 1) {
            var14 = 1;
        } else {
            u_i_cJ -= var0;
            switch (u_i_cI) {
                case 0:
                    if ((u_i_cH = 0 + 0 * (u_i_cR - u_i_cJ) / u_i_cR) >= 0) {
                        u_i_cH = 0;
                        um_u_215(u_i_cI + 1);
                    }

                    u_z_N = true;
                default:
                    var14 = 0;
            }
        }

        if (((var14) != 0)) {
            if (um_f_175()) {
                um_t_213(um_c_144_d());
                um_r_209(um_b_125());
                u_z_N = true;
            }

            if (u_ab_a_g[18] <= 0 && u_ab_a_g[15] <= 0 && u_ab_a_g[6] <= 0) {
                if (u_ab_a_g[19] > 0) {
                    if (u_i_I_g == 60) {
                        u_i_cz = 60;
                    } else if (u_i_b_g != 0 && u_i_b_g != 1) {
                        u_i_cz = 61;
                    } else {
                        u_i_cz = 62;
                    }
                }
            } else {
                if (uu_ai_ae == null) {
                    var14 = 0;
                } else {
                    var0 = uu_ai_ae[u_i_di];
                    var14 = (u_ai_af[var0 + 2]);
                }

                u_i_w_g = var14;
                if (!um_c_149(var14)) {
                    u_z_U = true;
                    u_i_dL = u_ai_aI[u_i_w_g - 3];
                    return;
                }

                u_i_cz = 66;

                try {
                    if (!UCls_b.um_a_41(0)) {
                        UCls_b.um_a_49(6, 0, 1);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (u_i_cz != -1) {
                um_d_160(u_i_cz);
            } else {
                if (u_z_N | u_z_n_g) {
                    um_e_171(true);
                    u_i_dy = uu_ai_ae[u_i_di];
                    var0 = u_ai_af[u_i_dy + 2];
                    int var16 = u_ai_af[u_i_dy + 3];
                    int var17 = u_aoa_a[35].um_b_129(0);
                    int var18 = u_aoa_a[35].um_c_146(0);
                    int var19 = u_aoa_a[35].um_b_129(6 + u_i_di);
                    int var20 = 240 - var17 * 6 >> 1;
                    int var21 = u_aoa_a[40].um_b_129(0);

                    for (u_i_dr = 0; u_i_dr < 6; u_i_dr++) {
                        if (u_i_dr != u_i_di) {
                            u_aoa_a[35].um_a_94(u_graphics_a, u_i_dr, var20 + u_i_dr * var17, 50, 0);
                            int var22 = uu_ai_ae[u_i_dr];
                            if (!um_c_149(var22 = u_ai_af[var22 + 2])) {
                                u_aoa_a[40].um_a_94(u_graphics_a, 0, var20 + u_i_dr * var17 + (var17 >> 2), 50 + var18 + var21, 0);
                            }
                        }
                    }

                    u_aoa_a[35].um_a_94(u_graphics_a, 6 + u_i_di, var20 + u_i_di * var17 - (var19 - var17) / 2, 44, 0);
                    if (!um_c_149(var0)) {
                        u_aoa_a[40].um_a_94(u_graphics_a, 0, var20 + u_i_di * var17 + (var19 >> 2) - (var21 >> 1), 50 + (var19 - 2), 0);
                    }

                    u_aoa_a[var16].um_a_94(u_graphics_a, 0, 5, 160, 0);
                    if (!um_c_149(var0)) {
                        u_aoa_a[40].um_a_94(u_graphics_a, 0, 5 + u_aoa_a[var16].um_b_129(0) >> 1, 160 + u_aoa_a[var16].um_c_146(0) - 10, 1);
                        um_a_59(2, -1, true);
                        u_z_U = true;
                        u_i_dL = u_ai_aI[var0 - 3];
                    } else {
                        um_a_59(2, 0, true);
                        u_z_U = false;
                    }

                    int[] ints = new int[]{2, 4, 1};
                    var0 = 155;
                    var16 = u_aoa_b[0].um_a_33();

                    for (u_i_dr = 0; u_i_dr < u_ai_an.length; u_i_dr++) {
                        label185: {
                            int var24 = var0 + 3;
                            u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(u_ai_an[u_i_dr]), 155, var24, 0);
                            var0 = var24 + var16 + 3;
                            var19 = u_i_di;
                            var18 = var0;
                            int var25 = 175;
                            var25 = 16737792;
                            switch (var19) {
                                case 0:
                                    u_graphics_a.setColor(65280);
                                    if (u_ai_an[u_i_dr] == 123) {
                                        u_graphics_a.fillRect(175, var18, 6 * u_i_ds, 6);
                                    } else if (u_ai_an[u_i_dr] == 121) {
                                        u_graphics_a.fillRect(175, var18, 6 * u_i_ds, 6);
                                    } else {
                                        u_graphics_a.fillRect(175, var18, u_i_ds << 3, 6);
                                    }
                                    break label185;
                                case 1:
                                    if (u_ai_an[u_i_dr] == 123) {
                                        u_graphics_a.setColor(var25);
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 3, 6);
                                    } else if (u_ai_an[u_i_dr] == 121) {
                                        u_graphics_a.setColor(65280);
                                        u_graphics_a.fillRect(175, var18, u_i_ds << 3, 6);
                                    } else {
                                        u_graphics_a.setColor(var25);
                                        u_graphics_a.fillRect(175, var18, u_i_ds << 1, 6);
                                    }
                                    break label185;
                                case 2:
                                    u_graphics_a.setColor(65280);
                                    if (u_ai_an[u_i_dr] == 123) {
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 5, 6);
                                    } else if (u_ai_an[u_i_dr] == 121) {
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 5, 6);
                                    } else {
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 7, 6);
                                    }
                                    break label185;
                                case 3:
                                    if (u_ai_an[u_i_dr] != 123) {
                                        if (u_ai_an[u_i_dr] == 121) {
                                            u_graphics_a.setColor(var25);
                                            u_graphics_a.fillRect(175, var18, u_i_ds * 3, 6);
                                        } else {
                                            u_graphics_a.setColor(65280);
                                            u_graphics_a.fillRect(175, var18, u_i_ds * 9, 6);
                                        }
                                        break label185;
                                    }
                                    break;
                                case 4:
                                    if (u_ai_an[u_i_dr] == 123) {
                                        u_graphics_a.setColor(var25);
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 3, 6);
                                    } else if (u_ai_an[u_i_dr] == 121) {
                                        u_graphics_a.setColor(65280);
                                        u_graphics_a.fillRect(175, var18, u_i_ds * 5, 6);
                                    } else {
                                        u_graphics_a.setColor(var25);
                                        u_graphics_a.fillRect(175, var18, u_i_ds << 2, 6);
                                    }
                                    break label185;
                                case 5:
                                    if (u_ai_an[u_i_dr] != 123) {
                                        if (u_ai_an[u_i_dr] == 121) {
                                            u_graphics_a.setColor(var25);
                                            u_graphics_a.fillRect(175, var18, u_i_ds, 6);
                                            break label185;
                                        }
                                        break;
                                    } else {
                                        u_graphics_a.setColor(65280);
                                        u_graphics_a.fillRect(175, var18, u_i_ds << 3, 6);
                                    }
                                default:
                                    break label185;
                            }

                            u_graphics_a.setColor(65280);
                            u_graphics_a.fillRect(175, var18, u_i_ds * 6, 6);
                        }

                        var0 += 6;
                    }

                    u_z_N = true;
                }
            }
        }
    }

    private static void um_w_219(int var0) {
        if (var0 >= 0 && var0 < u_astr_c_g.length) {
            u_i_cE = var0;
        }
    }

    private static boolean um_h_184() {
        if (!u_z_P) {
            return false;
        }

        if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
            if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                for (int var0 = u_i_E_g + 1; var0 < 6; var0++) {
                    if (um_f_175(var0 + 1)) {
                        u_i_E_g = var0;
                        um_q_209(3);
                        return true;
                    }
                }
            }
        } else {
            for (int var1 = u_i_E_g - 1; var1 >= 0; var1--) {
                if (um_f_175(var1 + 1)) {
                    u_i_E_g = var1;
                    um_q_209(2);
                    return true;
                }
            }
        }

        return um_g_179();
    }

    private static void um_x_221(int var0) {
        if (u_z_o) {
            var0 = u_ai_s[11];
            u_i_E_g = 0;
            um_a_59(2, 0, true);
            um_w_219(var0);
            var0 = u_i_dw;
            int var1 = -1;
            u_i_dv = var0 << 1;
            uu_z_U = true;
            u_i_du = var0;
            um_d_164(true);
            int[] ints = new int[var0 = u_ai_af.length / 10];
            int var3 = 0;
            int var4 = 0;

            for (byte var5 = 0; var5 < u_ai_af.length; var5 += 10) {
                int var6;
                if ((var6 = u_ai_af[var5 + 8]) > 0 && var6 != var4) {
                    ints[var3++] = var6;
                    var4 = var6;
                }
            }

            int[] ints2 = new int[var0];
            var3 = 0;

            for (byte var8 = 0; var8 < u_ai_af.length; var8 += 10) {
                var4 = u_ai_af[var8 + 2];
                int var9 = u_ai_af[var8 + 8];
                if (!um_e_168(var4) && var9 > 0) {
                    ints2[var3++] = var8;
                }
            }

            Vector list = new Vector();

            for (int var11 = 0; var11 < ints.length; var11++) {
                for (int var12 = 0; var12 < var3; var12++) {
                    int var13 = ints2[var12];
                    int var14;
                    if ((var14 = u_ai_af[var13 + 8]) == ints[var11]) {
                        list.addElement(new Integer(var13));
                    }
                }
            }

            for (int i = 0; i < list.size(); i++) {
                list.elementAt(i);
            }

            u_ai_au = new int[UCls_b.um_c_149(list.size(), 10)];
            var1 = 0;

            for (int i2 = 0; i2 < u_ai_au.length && list.size() != 0; i2++) {
                int var17 = var1;
                int var18 = ((Integer)list.elementAt(var1)).intValue();
                int var19 = u_ai_af[var18 + 8];

                while (var1 < list.size()) {
                    var18 = ((Integer)list.elementAt(var1)).intValue();
                    if (u_ai_af[var18 + 8] != var19) {
                        break;
                    }

                    var1++;
                }

                int var20 = UCls_b.um_b_133(var17, var1);
                var3 = ((Integer)list.elementAt(var20)).intValue();
                u_ai_au[i2] = var3;
                list.removeElementAt(var20);
                if (var1 >= list.size() - 1) {
                    var1 = 0;
                }
            }

            if (u_i_cM == 2 && !um_f_175(6)) {
                um_I_18(6);
            }

            u_z_N = true;
            u_str_m = null;
        }

        var0 = um_a_37(u_i_H_g);
        if (um_h_184()) {
            u_z_N = true;
            um_w_219(u_i_E_g);
        }

        label140: {
            int var21 = var0;
            if ((u_i_dv -= var21) < 0) {
                if (!uu_z_U) {
                    u_i_dv = 0;
                    boolean var22 = true;
                    break label140;
                }

                u_i_dv = u_i_dv + (u_i_du << 1);
            }

            boolean var23 = false;
        }

        um_a_107(false, 7);
        if (u_ab_a_g[u_ai_ad[u_i_bm]] > 0) {
            if (++u_i_bm == u_ai_ad.length) {
                u_i_bm = 0;
                u_z_z = true;
            }
        } else if (um_a_35()) {
            u_i_bm = 0;
            u_z_z = false;
        }

        if (u_z_z) {
            if (u_ab_a_g[2] > 0) {
                u_z_O = true;
                if (u_i_cM == 2) {
                    u_i_cK = 2;
                }

                um_b_135(1, 1, 0);
                u_str_m = "Cheat: Win - Date: " + u_stringBuffer_a.toString();
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[3] > 0) {
                u_z_O = false;
                um_b_135(1, 1, 0);
                u_str_m = "Cheat: Loose - Date: " + u_stringBuffer_a.toString();
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[4] > 0) {
                u_i_cM = 4;
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[5] > 0) {
                u_i_cQ++;
                u_i_cM = 4;
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[6] > 0) {
                u_i_cO++;
                u_i_cM = 4;
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[7] > 0) {
                u_i_cN++;
                u_i_cM = 4;
                u_i_bm = 0;
                u_z_N = true;
            } else if (u_ab_a_g[7] > 0) {
                u_i_cP++;
                u_i_cM = 4;
                u_i_bm = 0;
                u_z_N = true;
            } else if (um_a_35()) {
                u_i_bm = 0;
            }
        }

        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            switch (((int[])null)[u_i_E_g << 1]) {
                case 0:
                    um_d_160(81);
                    break;
                case 1:
                    um_d_160(80);
                    u_i_cz = 80;
                    break;
                case 2:
                    um_d_160(85);
                    break;
                case 3:
                    um_d_160(79);
                case 4:
                default:
                    break;
                case 5:
                    um_d_160(82);
                    break;
                case 6:
                    um_d_160(87);
            }
        } else if (u_ab_a_g[19] > 0) {
            um_d_160(18);
        }

        u_z_N = true;
        int var24;
        if ((var24 = ((true | u_z_n_g) ? 1 : 0)) != 0) {
            u_aoa_a[51].um_a_94(u_graphics_a, 0, 120, 30, 0);
            var24 = u_i_E_g * 3;
            u_aoa_a[41].um_a_94(u_graphics_a, u_ai_ao[var24], u_ai_ao[var24 + 1], u_ai_ao[var24 + 2], 0);
            u_aoa_a[34].um_a_94(u_graphics_a, 2, 0, 138, 0);
            um_e_171(true);
            um_b_138(136, false);
            u_z_N = false;
        }

        if (u_str_m != null) {
            u_aoa_b[0].um_a_99(u_graphics_a, u_str_m, 120, 4, 17);
        }
    }

    private static void um_M_22() {
        if (u_z_o) {
            u_z_N = true;
        }

        um_a_107(false, 1);
        um_a_37(u_i_H_g);
        if (u_ab_a_g[19] > 0) {
            u_i_cz = 65;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            if (u_z_N | u_z_n_g) {
                um_e_171(true);
                u_z_N = true;
            }

            u_aoa_a[34].um_a_94(u_graphics_a, 2, 0, 138, 0);
        }
    }

    private static void um_b_135(int var0, int var1, int var2) {
        u_stringBuffer_a.delete(0, u_stringBuffer_a.length());
        if (var0 < 10) {
            u_stringBuffer_a.append("0");
        }

        u_stringBuffer_a.append(var0);
        u_stringBuffer_a.append("/");
        if (var1 < 10) {
            u_stringBuffer_a.append("0");
        }

        u_stringBuffer_a.append(var1);
        u_stringBuffer_a.append("/");
        if (var2 < 10) {
            u_stringBuffer_a.append("0");
        }

        u_stringBuffer_a.append(var2);
    }

    private static void um_N_23() {
        switch (u_i_dx) {
            case 0:
                u_i_E_g = 0;
                return;
            case 1:
                u_i_E_g = 0;
                return;
            case 2:
                u_i_E_g = 0;
        }
    }

    private static void um_y_223(int var0) {
        if (u_z_o) {
            u_z_N = true;
        }

        if (u_z_N | u_z_n_g) {
            var0 = u_i_E_g * 10;
            um_e_171(true);
            u_aoa_a[34].um_c_146(0);
            u_aoa_a[47].um_a_94(u_graphics_a, 0 + u_i_dx, 64, 103, 0);
            if (u_i_dx != 0) {
                u_stringBuffer_a.delete(0, u_stringBuffer_a.length());
                if ((var0 = u_ai_ap[var0 + 6]) != -1) {
                    u_stringBuffer_a.append(UCls_b.um_a_38(var0));
                }
            }

            u_aoa_a[34].um_a_94(u_graphics_a, 2, 0, 138, 0);
            byte var1 = 8;
            byte var2 = 11;
            switch (um_d_159(2)) {
                case 1:
                    var1 = 9;
                    break;
                case 2:
                    var1 = 10;
            }

            switch (um_d_159(3)) {
                case 1:
                    var2 = 12;
                    break;
                case 2:
                    var2 = 13;
            }

            if (u_i_E_g > 0) {
                u_aoa_a[41].um_a_94(u_graphics_a, var1, 15, 140, 0);
            }

            if (u_i_E_g < -1) {
                u_aoa_a[41].um_a_94(u_graphics_a, var2, 224, 140, 0);
            }
        }

        um_a_37(u_i_H_g);
        if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0 && u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
            if (u_ab_a_g[11] <= 0 && u_ab_a_g[3] <= 0) {
                if (u_ab_a_g[12] <= 0 && u_ab_a_g[9] <= 0) {
                    if (u_ab_a_g[19] > 0) {
                        u_i_cz = 65;
                    }
                } else if (u_i_dx < 2) {
                    u_i_dx++;
                    um_N_23();
                    u_z_N = true;
                }
            } else if (u_i_dx > 0) {
                u_i_dx--;
                um_N_23();
                u_z_N = true;
            }
        } else {
            boolean var3;
            if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
                if (u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
                    var3 = false;
                } else {
                    if (u_i_E_g < -1) {
                        u_i_E_g++;
                    }

                    um_q_209(3);
                    var3 = true;
                }
            } else {
                if (u_i_E_g > 0) {
                    u_i_E_g--;
                }

                um_q_209(2);
                var3 = true;
            }

            if (var3) {
                if (u_i_E_g >= 0) {
                    u_i_dx = 2;
                } else if (u_i_E_g >= 0) {
                    u_i_dx = 1;
                } else {
                    u_i_dx = 0;
                }

                u_z_N = true;
            }
        }

        if (um_g_179()) {
            u_z_N = true;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        }
    }

    private static void um_z_227(int var0) throws Exception {
        UCls_b.um_a_78("/8");
        UCls_b.um_a_40(0);
        UCls_b.um_b_125();
        UCls_b.um_b_125();
        int var1;
        if ((var1 = UCls_b.um_b_125()) > 0) {
            u_ai_aq = new int[var1];

            for (byte var2 = 0; var2 < var1; var2 += 3) {
                u_ai_aq[var2] = UCls_b.um_b_125();
                u_ai_aq[var2 + 1] = UCls_b.um_b_125();
                u_ai_aq[var2 + 2] = UCls_b.um_b_125();
            }
        }

        if ((var1 = UCls_b.um_b_125()) > 0) {
            u_ai_ar = new int[var1];

            for (int var3 = 0; var3 < var1; var3++) {
                u_ai_ar[var3] = UCls_b.um_b_125();
            }
        }

        if ((var1 = UCls_b.um_b_125()) > 0) {
            u_ai_as = new int[var1];

            for (byte var4 = 0; var4 < var1; var4 += 3) {
                u_ai_as[var4] = UCls_b.um_b_125();
                u_ai_as[var4 + 1] = UCls_b.um_b_125();
                u_ai_as[var4 + 2] = UCls_b.um_b_125();
            }
        }

        if ((var1 = UCls_b.um_b_125()) > 0) {
            u_ai_at = new int[var1];

            for (int var5 = 0; var5 < var1; var5++) {
                u_ai_at[var5] = UCls_b.um_b_125();
            }
        }

        UCls_b.um_a_34();
    }

    private static void um_a_102(Image image, int var1, int var2, int var3) {
        try {
            u_graphics_a.drawImage(image, var1, var2, var3);
        } catch (Exception e) {
        }
    }

    static final void um_b_130(int var0) {
        u_graphics_a.setColor(var0);
    }

    private static void um_e_170(int var0, int var1, int var2, int var3) {
        u_graphics_a.fillRect(var0, var1, var2, var3);
    }

    private static void um_f_177(int var0, int var1, int var2, int var3) {
        u_graphics_a.setClip(var0, var1, var2, var3);
    }

    private static void um_g_182(int var0, int var1, int var2, int var3) {
        u_graphics_a.drawLine(var0, var1, var2, var3);
    }

    private static void um_c_154(int var0, int var1, int var2, int var3, int var4, int var5) {
        u_graphics_a.drawLine(12, var1, 12, var3);
        u_graphics_a.drawLine(18, var5, 12, var3);
        u_graphics_a.drawLine(18, var5, 12, var1);
    }

    private static void um_O_24() {
        if (u_z_o) {
            u_z_N = true;
            um_a_59(2, 1, true);
            um_a_121(u_ai_av);
            u_i_cz = -1;
        }

        um_a_68(u_i_H_g, true, 1);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!UCls_b.um_a_41(0)) {
                    UCls_b.um_a_49(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if ((u_ai_ai[u_i_cZ] & 268435455) == 7) {
                u_i_cz = 68;
            } else if ((u_ai_ai[u_i_cZ] & 268435455) == 6) {
                u_i_dA = 0;
                um_E_10(2);
                u_i_cn = 2;
                u_z_I = false;
                u_z_J = false;
                u_z_K = false;
                u_az_d[0] = false;
                u_az_d[1] = false;
                u_az_d[2] = false;
                u_az_d[3] = false;
                u_az_e[0] = false;
                u_az_e[1] = false;
                u_az_e[2] = false;
                u_az_e[3] = false;
                u_az_f[0] = false;
                u_az_f[1] = false;
                u_az_f[2] = false;
                u_az_f[3] = false;
                u_az_c[0] = true;
                u_az_c[1] = true;
                u_az_c[2] = false;
                u_ai_ax = new int[]{150000, 150000, 150000, 150000, 150000, 150000};
                u_ai_aC = new int[]{5, 5, 5, 5, 5, 5, 5};
                u_ai_aE = new int[]{200, 200, 200, 200, 200, 200};
                u_ai_aF = new int[]{240000, 240000, 240000, 240000, 240000, 240000};
                u_ai_aG = new int[]{100, 200, 300, 400, 500, 600};
                um_i_187();
                u_i_cz = 68;
                um_R_27();
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cz = 68;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            boolean var1;
            if (var1 = u_z_N | u_z_n_g) {
                um_P_25();
                um_e_171(false);
                if (u_i_cZ == 0) {
                    u_i_cX = 7829367;
                    u_i_cY = 2236962;
                } else {
                    u_i_cY = 7829367;
                    u_i_cX = 2236962;
                }

                um_c_152(3, 112, 96);
                um_A_2(21);
            }
        }
    }

    private static void um_c_152(int var0, int var1, int var2) {
        u_graphics_a.setColor(0);
        um_a_51(3, 112, 234, 16);
        u_graphics_a.setColor(16711680);
        um_a_51(3, 128, 234, 16);
        u_graphics_a.setColor(u_i_cX);
        um_a_51(3, 144, 234, 64);
        u_graphics_a.setColor(u_i_cY);
        um_a_51(3, 176, 234, 32);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(2, 111, 235, 97);
    }

    private static void um_A_2(int var0) {
        String text = um_a_81(UCls_b.um_a_38(21), 0, 236);
        u_aoa_b[0].um_a_99(u_graphics_a, text, 120, 128, 3);
        um_g_181(120, 160);
    }

    private static void um_P_25() {
        boolean var0 = u_z_N | u_z_n_g;
        u_aoa_a[34].um_c_146(0);
        if (var0) {
            int[] ints = new int[4];
            u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
            u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 240, 14);
            u_graphics_a.fillRect(0, 292, 240, 14);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 14, 240, 14);
            u_graphics_a.fillRect(0, 306, 240, 14);
            u_aoa_b[0].um_a_40(1);
            UCls_a var2 = u_aoa_b[0];
            byte var3 = 23;
            var2.um_a_99(u_graphics_a, UCls_b.um_a_38(23), 120, 14, 3);
            int var4 = 28 > u_aoa_b[0].um_a_33() ? 28 : u_aoa_b[0].um_a_33();
            int var5 = u_aoa_a[59].um_c_146(6);
            int var6 = u_aoa_a[59].um_b_129(6);
            u_aoa_a[59].um_a_94(u_graphics_a, 6, 240 - var6 - 2, 320 - var5 - var4 - 20, 0);
            if (u_z_z) {
                u_aoa_b[0].um_a_99(u_graphics_a, "CHEAT ENABLED", 100, 16, 20);
            }

            u_z_N = false;
        }

        if (u_i_a_g != 99 && u_i_a_g != 52 && u_i_a_g != 98 && !u_z_Q && !u_z_R) {
            um_b_141(var0);
        }
    }

    private static void um_Q_26() {
        if (u_z_o) {
            u_z_N = true;
            um_a_48(-1, 20, 0);
            um_a_59(2, 1, true);
            um_a_121(u_ai_av);
            u_i_cz = -1;
        }

        um_a_68(u_i_H_g, true, 1);
        UCls_b.um_c_144();
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                UCls_b.um_a_41(0);
            } catch (Exception e) {
            }

            if ((u_ai_ai[u_i_cZ] & 268435455) == 7) {
                u_i_cz = 18;
            } else if ((u_ai_ai[u_i_cZ] & 268435455) == 6) {
                UCls_b.um_c_144();
                GloftSORA.u_gloftSORA_a.destroyApp(true);
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cz = 18;
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        } else {
            boolean var1;
            if (var1 = u_z_N | u_z_n_g) {
                um_P_25();
                um_e_171(false);
                if (u_i_cZ == 0) {
                    u_i_cX = 7829367;
                    u_i_cY = 2236962;
                } else {
                    u_i_cY = 7829367;
                    u_i_cX = 2236962;
                }

                um_c_152(3, 112, 96);
                um_A_2(21);
            }
        }
    }

    private static void um_R_27() {
        for (int var0 = 0; var0 < 3; var0++) {
            um_B_4(u_ai_aw[var0 * 3 + 2]);
            um_D_8(u_ai_aw[var0 * 3 + 1]);
        }
    }

    private static void um_B_4(int var0) {
        u_i_dz |= 1 << var0;
    }

    private static boolean um_c_149(int var0) {
        return (u_i_dz & 1 << var0) != 0;
    }

    private static void um_C_6(int var0) {
        u_i_dz = 0;

        for (int var1 = 0; var1 <= var0; var1++) {
            um_B_4(var1);
        }
    }

    private static void um_D_8(int var0) {
        u_i_dA |= 1 << var0;
    }

    private static void um_E_10(int var0) {
        u_i_dA = 0;

        for (int var1 = 0; var1 <= var0; var1++) {
            um_D_8(var1);
        }
    }

    private static boolean um_d_163(int var0) {
        return (u_i_dA & 1 << var0) != 0;
    }

    private static void um_j_194(int var0, int var1) {
        u_i_dD = var0;
        u_i_dE = var1;
    }

    private static void um_F_12(int var0) throws Exception {
        if (var0 == 1 || var0 == 2) {
            if (u_i_dD < 0) {
                var0 = 3;
            } else if (u_i_dF != 1) {
                for (byte var1 = 0; var1 < u_ai_al.length; var1 += 5) {
                    int var2 = u_ai_al[var1 + 4];
                    int var3 = u_ai_al[var1 + 1];
                    if (u_i_dD == var2) {
                        var2 = u_ai_al[var1];
                        String[] strings = new String[]{UCls_b.um_a_38(var2)};
                        u_str_n = um_a_81(u_str_n = um_a_92(UCls_b.um_a_38(36), strings), 0, 240);
                        UCls_b.um_a_78("/4");
                        uu_image_e_g = UCls_b.um_a_39(var3);
                        UCls_b.um_a_34();
                    }
                }
            }
        }

        if (var0 == 3 || var0 == 4) {
            if (u_i_dE < 0) {
                var0 = 5;
            } else if (u_i_dF != 3) {
                for (byte var5 = 0; var5 < u_ai_af.length; var5 += 10) {
                    int var6 = u_ai_af[var5 + 2];
                    if (u_i_dE == var6) {
                        int var7 = u_ai_af[var5];
                        var6 = u_ai_af[var5 + 3];
                        String[] strings2 = new String[]{UCls_b.um_a_38(var7)};
                        u_str_n = um_a_81(u_str_n = um_a_92(UCls_b.um_a_38(35), strings2), 0, 240);
                        UCls_b.um_a_78("/5");
                        um_a_69(var6, true, 0, -1);
                        UCls_b.um_a_34();
                    }
                }
            }
        }

        u_i_dG = 1000;
        u_i_dF = var0;
    }

    private static void um_S_28() {
        u_str_n = null;
        uu_image_e_g = null;
    }

    private static void um_G_14(int var0) throws Exception {
        if (u_z_o) {
            um_a_59(-1, 1, true);
            u_z_N = true;
            um_F_12(1);
            u_i_cz = -1;
        }

        um_a_107(false, 7);
        if ((u_i_dG = u_i_dG - u_i_H_g) <= 0 && u_i_dF != 5 && u_i_dF != 2) {
            um_F_12(u_i_dF + 1);
            u_z_N = true;
        }

        if (u_i_dF == 1 || u_i_dF == 3) {
            u_z_N = true;
        }

        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            switch (u_i_dF) {
                case 1:
                    um_F_12(u_i_dF + 1);
                    break;
                case 2:
                case 3:
                    if (u_i_dE < 0) {
                        if (u_i_bY >= 0) {
                            u_i_cz = 77;
                        } else {
                            u_i_bY = 0;
                            u_i_cz = 18;
                        }
                    } else {
                        um_F_12(u_i_dF + 1);
                    }
                    break;
                case 4:
                case 5:
                    if (u_i_bY >= 0) {
                        u_i_cz = 77;
                    } else {
                        u_i_bY = 0;
                        u_i_cz = 18;
                    }
            }
        }

        if (u_i_cz != -1) {
            um_d_160(u_i_cz);
        }

        if (u_z_N | u_z_n_g) {
            byte var1 = 0;
            u_graphics_a.setColor(var1);
            um_e_170(0, 0, 240, 320);
            if (u_i_dF == 1 || u_i_dF == 2) {
                u_graphics_a.drawImage(uu_image_e_g, 240 - uu_image_e_g.getWidth() >> 1, 320 - uu_image_e_g.getHeight() >> 2, 20);
            }

            if (u_i_dF == 2 || u_i_dF == 4 || u_i_dF == 5) {
                int var2 = 0;
                u_aoa_b[0].um_a_40(2);
                u_aoa_b[0].um_a_99(u_graphics_a, UCls_b.um_a_38(77), 120, 215, 17);
                var2 = 215 + (u_aoa_b[0].um_a_33() << 1);
                u_aoa_b[0].um_a_40(1);
                u_aoa_b[0].um_a_99(u_graphics_a, u_str_n, 120, var2, 17);
            }

            u_z_N = false;
        }

        um_d_160(77);
    }

    private static void um_H_16(int var0) {
        if (u_z_o) {
            um_a_59(-1, 1, false);
        }

        if (u_z_n_g) {
            u_i_cZ = 0;
        }

        u_z_b_g = true;
        boolean var1 = false;
        int var2 = 0;
        if (u_z_b_g) {
            int[] ints = new int[4];
            u_aoa_a[37].um_a_123(ints, 0, 0, 0, 0);
            u_aoa_a[37].um_a_94(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
            if (!u_z_O) {
                u_graphics_a.setColor(0);
                u_graphics_a.fillRect(3, 112, 234, 16);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(3, 128, 234, 17);
                u_graphics_a.setColor(0);
                u_graphics_a.drawRect(2, 112 + u_graphics_a.getTranslateY(), 235, 96);
                u_graphics_a.setColor(2236962);
                um_a_51(3, 144, 234, 64);
                u_graphics_a.setColor(7829367);
                um_a_51(3, 112 + 96 * (1 + u_ai_x[0]) / 3, 234, 32);
            } else {
                u_graphics_a.setColor(0);
                u_graphics_a.fillRect(3, 112, 234, 12);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(3, 124, 234, 13);
                u_graphics_a.setColor(0);
                u_graphics_a.drawRect(2, 112 + u_graphics_a.getTranslateY(), 235, 96);
                u_graphics_a.setColor(2236962);
                um_a_51(3, 136, 234, 72);
                u_graphics_a.setColor(7829367);
                um_a_51(3, 112 + 96 * (1 + u_ai_x[0]) / 4, 234, 24);
            }

            if (u_z_o || u_z_p) {
                u_ai_x[0] = u_ai_x[1] = 0;
            }

            u_az_a_g[0] = true;
        }

        label96: {
            if (u_z_b_g) {
                u_aoa_b[0].um_a_40(1);
                var2 = (var2 = 0 + 96 / (u_z_O ? 8 : 6)) + 112;
                u_aoa_b[0].um_a_99(u_graphics_a, u_z_O ? UCls_b.um_a_38(346) : UCls_b.um_a_38(345), 120, var2, 3);
                var2 += 96 / (u_z_O ? 4 : 3);

                for (int i = 0; i < (u_z_O ? 3 : 2); i++) {
                    um_k_195(var2, i);
                    var2 += 96 / (u_z_O ? 4 : 3);
                }

                u_z_b_g = false;
            } else {
                if (!u_az_a_g[0]) {
                    break label96;
                }

                um_k_195(0 + u_ai_x[0] * 96 / (u_z_O ? 4 : 3), u_ai_x[0]);
                if (u_ai_x[0] != u_ai_x[1]) {
                    um_k_195(0 + u_ai_x[1] * 96 / (u_z_O ? 4 : 3), u_ai_x[1]);
                }
            }

            u_az_a_g[0] = false;
        }

        u_ai_x[1] = u_ai_x[0];
        if (u_z_O) {
            if (um_a_57(0, u_ai_q.length, 11, 12, true)) {
                switch (u_ai_x[0]) {
                    case 0:
                        um_d_160(40);
                        break;
                    case 1:
                        u_i_bY--;
                        String text = UCls_b.um_a_38(u_ai_al[u_i_bY * 5]);
                        u_astr_c_g[0] = text;
                        um_d_160(40);
                        break;
                    case 2:
                        um_a_44(12, 18);
                }

                um_S_28();
                return;
            }
        } else if (um_a_57(0, u_ai_r.length, 11, 12, true)) {
            switch (u_ai_x[0]) {
                case 0:
                    um_d_160(40);
                    break;
                case 1:
                    um_a_44(12, 18);
            }

            um_S_28();
        }
    }

    private static void um_k_195(int var0, int var1) {
        if (u_ai_x[0] == var1) {
            u_graphics_a.setColor(61440);
            u_graphics_a.fillTriangle(12, var0 + 2 - 7, 12, var0 + 2 + 1, 18, var0 + 2 - 3);
            um_c_154(12, var0 + 2 - 7, 12, var0 + 2 + 1, 18, var0 + 2 - 3);
            u_aoa_b[0].um_a_40(2);
        } else {
            u_aoa_b[0].um_a_40(1);
        }

        if (!u_z_O) {
            um_a_53(u_ai_r[var1], 0, 120, var0, 3);
        } else {
            um_a_53(u_ai_q[var1], 0, 120, var0, 3);
        }
    }

    private static boolean um_e_168(int var0) {
        return (0 & 1 << var0) != 0;
    }

    private static void um_I_18(int var0) {
        u_i_cL |= 1 << var0;
    }

    private static boolean um_f_175(int var0) {
        return (u_i_cL & 1 << var0) != 0;
    }

    private static void um_T_29() {
        um_U_30();
    }

    private static void um_U_30() {
        u_z_G = true;
        if (u_z_o) {
            u_i_E_g = 0;
            u_b_c_g = 0;
            u_b_d_g = 0;
            u_ai_az = new int[6];
            u_ai_aA = new int[6];
            u_ai_aB = new int[5];
            um_a_48(-1, 94, 0);
            if (u_i_a_g == 61) {
                um_a_70(1, u_ai_w, 5);
            } else if (u_i_a_g == 60) {
                um_a_70(2, u_ai_ah, 5);
            }

            um_d_163(2, 65, 25, 2);
            um_a_59(2, 0, true);
            u_i_cz = -1;
            um_o_205(-16777216);
            u_z_N = true;
            u_z_Q = true;
            u_z_R = false;
            u_i_cS = 0;
        }

        if (u_i_E_g < 0 || u_i_E_g >= u_ai_w.length) {
            u_i_E_g = 0;
        }

        if (u_i_a_g == 61) {
            u_ai_s[1] = u_i_E_g;
        } else if (u_i_a_g == 60) {
            u_ai_s[2] = u_i_E_g;
        }

        if (u_z_Q) {
            um_e_171(false);
            int var0 = 0;
            int var1 = u_i_ct < u_i_cu ? u_i_ct : u_i_cu;
            String text = "";

            for (int var3 = 0; var3 < u_i_cS / 2; var3++) {
                var0 = u_i_cw + u_i_cx * var3;
                int var4;
                if ((var4 = (u_i_cs + var3) % u_i_ct) >= 0) {
                    String text2;
                    if (u_ai_ae != null) {
                        text2 = UCls_b.um_a_38(u_ai_ae[var4] & 268435455);
                    } else {
                        StringBuffer buffer = new StringBuffer();
                        boolean var7 = false;
                        text2 = buffer.append(UCls_b.um_a_38(0)).append(" ").append(var4 + 1).toString();
                    }

                    text = text2;
                }

                if (var4 >= 0 && var4 != u_i_E_g) {
                    um_a_91(text, false, u_i_cv, var0);
                } else if (var4 >= 0 && var4 == u_i_E_g) {
                    um_a_91(text, true, u_i_cv, var0);
                }
            }

            for (int var8 = u_i_cS / 2; var8 < var1; var8++) {
                var0 = u_i_cw + u_i_cx * var8;
                int var9;
                if ((var9 = (u_i_cs + var8) % u_i_ct) >= 0) {
                    String text3;
                    if (u_ai_ae != null) {
                        text3 = UCls_b.um_a_38(u_ai_ae[var9] & 268435455);
                    } else {
                        StringBuffer buffer2 = new StringBuffer();
                        boolean var12 = false;
                        text3 = buffer2.append(UCls_b.um_a_38(0)).append(" ").append(var9 + 1).toString();
                    }

                    text = text3;
                }

                if (var8 == u_i_cS / 2 && u_i_cS % 2 == 1) {
                    if (var9 >= 0 && var9 != u_i_E_g) {
                        um_a_91(text, false, u_i_cv + (u_aoa_a[38].um_b_129(0) >> 1), var0);
                    } else if (var9 >= 0 && var9 == u_i_E_g) {
                        um_a_91(text, true, u_i_cv + (u_aoa_a[38].um_b_129(0) >> 1), var0);
                    }
                } else if (var9 >= 0 && var9 != u_i_E_g) {
                    um_a_91(text, false, 290, var0);
                } else if (var9 >= 0 && var9 == u_i_E_g) {
                    um_a_91(text, true, 290, var0);
                }
            }

            if (++u_i_cS > var1 * 2) {
                u_i_cS = 0;
                u_z_Q = false;
            }
        } else if (u_z_R) {
            um_e_171(false);
            int var13 = 0;
            int var14 = u_i_ct < u_i_cu ? u_i_ct : u_i_cu;
            String text4 = "";

            for (int var16 = u_i_cS / 2; var16 < var14; var16++) {
                var13 = u_i_cw + u_i_cx * var16;
                int var17;
                if ((var17 = (u_i_cs + var16) % u_i_ct) >= 0) {
                    String text5;
                    if (u_ai_ae != null) {
                        text5 = UCls_b.um_a_38(u_ai_ae[var17] & 268435455);
                    } else {
                        StringBuffer buffer3 = new StringBuffer();
                        boolean var20 = false;
                        text5 = buffer3.append(UCls_b.um_a_38(0)).append(" ").append(var17 + 1).toString();
                    }

                    text4 = text5;
                }

                if (var16 == u_i_cS / 2 && u_i_cS % 2 == 1) {
                    if (var17 >= 0 && var17 != u_i_E_g) {
                        um_a_91(text4, false, u_i_cv - (u_aoa_a[38].um_b_129(0) >> 1), var13);
                    } else if (var17 >= 0 && var17 == u_i_E_g) {
                        um_a_91(text4, true, u_i_cv - (u_aoa_a[38].um_b_129(0) >> 1), var13);
                    }
                } else if (var17 >= 0 && var17 != u_i_E_g) {
                    um_a_91(text4, false, u_i_cv, var13);
                } else if (var17 >= 0 && var17 == u_i_E_g) {
                    um_a_91(text4, true, u_i_cv, var13);
                }
            }

            if (++u_i_cS > var14 * 2) {
                u_z_R = false;
                u_i_cS = 0;
                if (u_i_cz != -1) {
                    um_d_160(u_i_cz);
                    return;
                }
            }
        } else {
            um_a_107(true, 6);
            if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                u_i_cU = 2;
                u_z_R = true;

                try {
                    if (!UCls_b.um_a_41(0)) {
                        UCls_b.um_a_49(6, 0, 1);
                    }
                } catch (Exception e) {
                }

                if ((u_ai_ae[u_i_E_g] & 268435455) == 26
                    || (u_ai_ae[u_i_E_g] & 268435455) == 231
                    || (u_ai_ae[u_i_E_g] & 268435455) == 96
                    || u_i_a_g == 60
                        && (
                            (u_ai_ah[u_i_E_g] & 268435455) == 97
                                || (u_ai_ah[u_i_E_g] & 268435455) == 98
                                || (u_ai_ah[u_i_E_g] & 268435455) == 99
                                || (u_ai_ah[u_i_E_g] & 268435455) == 101
                        )) {
                    if ((u_ai_ae[u_i_E_g] & 268435455) == 26) {
                        u_i_b_g = 0;
                    }

                    if ((u_ai_ae[u_i_E_g] & 268435455) == 231) {
                        u_i_b_g = 1;
                        u_b_c_g = 0;
                        u_b_d_g = 0;
                        u_ai_az = new int[6];
                        u_ai_aA = new int[6];
                        u_ai_aB = new int[5];
                    }

                    if ((u_ai_ae[u_i_E_g] & 268435455) == 96) {
                        u_i_b_g = 3;
                    }

                    if (u_i_a_g == 60) {
                        if ((u_ai_ah[u_i_E_g] & 268435455) == 97) {
                            u_i_b_g = 4;
                        }

                        if ((u_ai_ah[u_i_E_g] & 268435455) == 98) {
                            u_i_b_g = 2;
                            u_i_y_g = 0;
                            u_i_z_g = 0;
                        }

                        if ((u_ai_ah[u_i_E_g] & 268435455) == 99) {
                            u_i_b_g = 5;
                            u_i_A_g = 0;
                            u_i_dJ = 0;
                        }

                        if ((u_ai_ah[u_i_E_g] & 268435455) == 101) {
                            u_i_b_g = 6;
                            u_i_dK = 0;
                        }
                    }

                    u_z_u = true;
                    u_i_bU = -1;
                    u_i_dB = -1;
                    u_i_dC = -1;
                    u_i_cz = 67;
                    if (u_i_b_g == 0 || u_i_b_g == 1) {
                        u_i_cz = 62;
                    }
                } else if ((u_ai_ae[u_i_E_g] & 268435455) == 126) {
                    u_z_u = true;
                    u_i_bU = -1;
                    u_i_dB = -1;
                    u_i_dC = -1;
                    u_i_cz = 60;
                }
            } else if (u_ab_a_g[19] > 0) {
                u_z_R = true;
                if (u_i_a_g == 60) {
                    u_z_T = true;
                    u_i_cz = 61;
                } else {
                    u_i_cz = 18;
                }
            }

            if (u_z_n_g) {
                u_z_N = true;
            }

            if (u_z_N) {
                um_e_171(false);
            }

            um_b_141(u_z_N);
            u_z_N = false;
        }
    }

    private static void um_V_31() {
        if (u_i_b_g == 1) {
            u_i_dL = u_ai_aJ[u_i_di - 1];
        } else {
            u_i_dL = u_ai_aJ[u_i_di - 3];
        }
    }

    private static void um_W_32() {
        for (int var0 = 0; var0 < 55; var0++) {
            u_aai_d[var0][0] = UCls_b.um_b_133(0, 2048);
            u_aai_d[var0][1] = UCls_b.um_b_133(0, 50);
        }
    }

    static {
        int[] ints = new int[]{26, 25, -1, 13, 17, 143, 20};
        ints = new int[]{94, -1, 12, 17, 143, 20};
        ints = new int[]{94, 12, 17, 143, 20};
        System.currentTimeMillis();
        short var1 = 200;
        u_i_bE = u_z_v ? var1 : UCls_b.um_a_37(var1) * 10 / 36;
        ints = new int[]{1, 2, 3, 4, 5, 6, 7};
        ints = new int[]{8, 9, 10, 11, 12, 13, 14, 15, 16, 17};
        ints = new int[]{-15, -20, 15, 16, -20, 5, -9, -24, 2, 10, -24, 2, -4, -24, 2, 5, -24, 2, 0, -24, 2, -13, -20, 5, 14, -20, 15};
        int[][] ints2 = new int[][]{{2, 5, 7, 8}, {3, 4}, {0, 6}, {5, 8}, {1, 2}, {0, 8}, {4, 5, 7, 8}, {0, 1, 2, 3, 6}};
        char[][] chars = new char[][]{
            {'.', ',', '-'},
            {'A', 'B', 'C'},
            {'D', 'E', 'F'},
            {'G', 'H', 'I'},
            {'J', 'K', 'L'},
            {'M', 'N', 'O'},
            {'P', 'Q', 'R', 'S'},
            {'T', 'U', 'V'},
            {'W', 'X', 'Y', 'Z'}
        };
        ints = new int[]{870, 900, 960};
        ints = new int[]{480, 540, 600};
        int[][] ints3 = new int[][]{{5399}, {5999}, {5899}, {4899}, {5499}, {5599}};
        int[][] ints4 = new int[][]{{0, 2, 2, 2, 0, 0}, {2, 0, 3, 3, 0, 0}, {2, 2, 0, 2, 0, 0}, {2, 3, 2, 0, 0, 0}, {0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0}};
        ints = new int[]{10, 8, 4, 2, 16};
        ints = new int[]{0, 0, 0, 0, 3};
        ints = new int[]{0, 0, 0, 0, 2976};
        ints = new int[]{2705603, 745514, 3415742, 2167994, 0};
        ints = new int[]{-753, -800, 1157, -300, 0};
        ints = new int[]{12};
        ints = new int[]{10, 11};
        ints = new int[]{6, 7};
        ints = new int[]{0, 45, 1, 47, 2, 48, 3, 46, 4, 44};
        ints = new int[]{
            2004,
            1350,
            315,
            4307,
            40,
            6,
            1984,
            1506,
            290,
            4943,
            58,
            6,
            2002,
            1255,
            360,
            5998,
            36,
            6,
            1987,
            1100,
            324,
            2936,
            41,
            6,
            1994,
            1350,
            295,
            3495,
            47,
            6,
            2006,
            1580,
            330,
            5999,
            37,
            6,
            1985,
            1263,
            263,
            3185,
            64,
            6,
            1962,
            880,
            260,
            2953,
            33,
            6
        };
        ints = new int[]{
            16711680, 12582912, 10687295, 7210536, 7210536, 16776960, 13948486, 13553358, 15197155, 4802375, 12437181, 9419151, 16711680, 25344, 2179617
        };
        ints = new int[]{1, 4, 3};
        char[][] chars2 = new char[][]{
            {'.', ',', '-'},
            {'a', 'b', 'c'},
            {'d', 'e', 'f'},
            {'g', 'h', 'i'},
            {'j', 'k', 'l'},
            {'m', 'n', 'o'},
            {'p', 'q', 'r', 's'},
            {'t', 'u', 'v'},
            {'w', 'x', 'y', 'z'}
        };
        ints = new int[]{
            2,
            0,
            0,
            2,
            -1,
            2,
            0,
            1,
            1,
            -1,
            3,
            0,
            0,
            5,
            -1,
            3,
            0,
            1,
            5,
            -1,
            3,
            1,
            0,
            4,
            -1,
            3,
            1,
            3,
            1,
            -1,
            3,
            1,
            1,
            2,
            -1,
            3,
            2,
            0,
            3,
            -1,
            3,
            2,
            1,
            6,
            -1,
            3,
            3,
            3,
            2,
            -1,
            3,
            3,
            1,
            3,
            -1,
            3,
            4,
            1,
            7,
            -1,
            3,
            5,
            3,
            3,
            -1,
            3,
            5,
            1,
            4,
            -1,
            3,
            6,
            1,
            8,
            -1
        };
    }
}
