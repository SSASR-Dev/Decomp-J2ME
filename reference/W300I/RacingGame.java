import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class RacingGame extends Canvas implements Runnable {
    static final int[] u_ai_a_g = new int[]{1, 5, 4, 3, 6, 8};
    static final int[] u_ai_b_g = new int[]{3, 341, 342};
    static final int[] u_ai_c_g = new int[]{341, 342};
    static final int[][] u_aai_a_g = new int[][]{
        {0, 45, 0, 45, 0}, {1, 47, 0, 47, 0}, {2, 48, 0, 48, 0}, {3, 46, 0, 46, 0}, {4, 44, 0, 44, 0}, {5, 49, 0, 49, 0}
    };
    static final int u_i_a_g = u_aai_a_g.length;
    static final int u_i_b_g = u_i_a_g - 1;
    static final int[][] u_aai_b_g = new int[][]{
        {0, 0, 8, 0, 2, 0, 0, 350000},
        {1, 0, 9, 0, 2, 0, 2, 0},
        {2, 0, 10, 0, 2, 0, 1, 65000},
        {3, 0, 11, 0, 2, 0, 1, 105000},
        {4, 0, 12, 0, 2, 0, 0, 135000},
        {5, 0, 13, 0, 2, 0, 0, 240000}
    };
    static final int u_i_c_g = u_aai_b_g.length;
    public static int[] u_ai_d_g = new int[19];
    public static int u_i_d_g;
    public static int[] u_ai_e_g = new int[]{24, 24, 24, 24, 24, 24};
    public static int u_i_e_g = 0;
    public static int[] u_ai_f_g = new int[]{94, -1, 13, 17, 143, 20};
    public static int[] u_ai_g_g = new int[]{94, 13, 17, 143, 20};
    public static int[] u_ai_h_g = new int[]{229, 26, 96, 126};
    static boolean u_z_a_g = false;
    static Graphics u_graphics_a = null;
    static Image u_image_a_g = null;
    static Graphics u_graphics_b = null;
    static long u_j_a;
    static byte[] u_ab_a_g;
    static byte[] u_ab_b_g;
    static byte[] u_ab_c_g;
    static boolean u_z_b_g = false;
    static long u_j_b;
    static boolean u_z_c_g = false;
    static int u_i_f_g = 0;
    static int u_i_g_g = 0;
    private static long u_j_m = 0L;
    static long u_j_c = 0L;
    static int u_i_h_g;
    static int u_i_i_g;
    static int u_i_j_g;
    static int u_i_k_g;
    static byte u_b_a_g;
    static boolean u_z_d_g;
    static boolean u_z_e_g;
    static boolean u_z_f_g;
    static boolean u_z_g_g;
    static boolean u_z_h_g;
    static boolean u_z_i_g;
    static int u_i_l_g;
    static Graphics u_graphics_c = null;
    static int u_i_m_g;
    static long u_j_d;
    static boolean u_z_j_g = false;
    static Image u_image_b_g;
    static AnimatedSprite u_oa_a_g;
    static String u_str_a_g;
    static boolean u_z_k_g;
    static int[] u_ai_i_g;
    static boolean u_z_l_g;
    static boolean u_z_m_g;
    static boolean[] u_az_a_g;
    static byte[] u_ab_d_g;
    static int u_i_n_g;
    static int[] u_ai_j_g = new int[3];
    static boolean u_z_n_g;
    static int[] u_ai_k_g;
    static String u_str_b_g;
    static String u_str_c_g;
    static int u_i_o_g;
    static int u_i_p_g;
    static int u_i_q_g;
    static int u_i_r_g;
    static boolean u_z_o;
    static byte[][][] u_aaab_a;
    static int[][][] u_aaai_a;
    static int[] u_ai_l;
    static boolean u_z_p;
    static boolean u_z_q;
    static int u_i_s_g;
    static int u_i_t_g;
    static int u_i_u_g;
    static long u_j_e;
    static int u_i_v_g;
    static int u_i_w_g;
    static int u_i_x_g;
    static int u_i_y_g;
    static int u_i_z_g;
    static int u_i_A_g;
    static boolean u_z_r;
    static AnimatedSprite[] u_aoa_a;
    static int[] u_ai_m;
    static byte[][] u_aab_a_g;
    static Image[][] u_aaimage_a_g;
    static int[][] u_aai_c;
    static int[] u_ai_n;
    static int u_i_B_g;
    static int u_i_C_g;
    static int u_i_D_g;
    static AnimatedSprite[] u_aoa_b;
    static AnimatedSprite u_oa_b;
    static int u_i_E_g;
    static boolean u_z_s;
    static short[] u_as_a_g;
    static short[][] u_aas_a;
    static String u_str_d_g;
    static int u_i_F_g;
    static int u_i_G_g;
    static int u_i_H_g;
    static int u_i_I_g;
    static int u_i_J_g;
    static int u_i_K_g;
    static int u_i_L_g;
    static int u_i_M_g;
    static int u_i_N_g;
    static int u_i_O_g;
    static int u_i_P_g;
    static int u_i_Q_g;
    static int u_i_R_g;
    static int u_i_S_g;
    static int u_i_T_g;
    static int u_i_U_g;
    static int[] u_ai_o;
    static int[] u_ai_p;
    static Image[] u_aimage_a_g;
    static AnimatedSprite u_oa_c;
    static int u_i_V_g;
    static int u_i_W_g;
    static int u_i_X_g;
    static int u_i_Y_g;
    static int u_i_Z_g;
    static int u_i_aa_g;
    static int u_i_ab_g;
    static int u_i_ac_g;
    static int u_i_ad_g;
    static int u_i_ae_g;
    static int u_i_af_g;
    static Image[][] u_aaimage_b;
    static int u_i_ag_g;
    static int u_i_ah_g;
    static int u_i_ai_g;
    static int u_i_aj_g;
    static int u_i_ak_g;
    static int u_i_al_g;
    static int u_i_am_g;
    static byte u_b_b_g;
    static short[] u_as_b_g;
    static int u_i_an_g;
    static int u_i_ao_g;
    static int u_i_ap_g;
    static int u_i_aq_g;
    static int[] u_ai_q;
    static int[] u_ai_r;
    static byte[] u_ab_e_g;
    static int u_i_ar_g;
    static int u_i_as_g;
    static int u_i_at_g;
    static int u_i_au_g;
    static byte[] u_ab_f_g;
    static short[][][] u_aaas_a;
    static short[][] u_aas_b;
    static int u_i_av_g;
    static int[] u_ai_s;
    static int[][] u_aai_d;
    static byte[] u_ab_g_g;
    static short[][] u_aas_c;
    static short[][] u_aas_d;
    static int[] u_ai_t;
    static int[] u_ai_u;
    static int u_i_aw_g;
    static int[] u_ai_v;
    static int[] u_ai_w;
    static int[] u_ai_x;
    static int u_i_ax_g;
    static int[] u_ai_y;
    static int[] u_ai_z;
    static int[] u_ai_A;
    static int u_i_ay_g;
    static byte[] u_ab_h_g;
    static short[] u_as_c_g;
    static short[] u_as_d_g;
    static short[] u_as_e_g;
    static byte[] u_ab_i_g;
    static int[] u_ai_B;
    static int[] u_ai_C;
    static int[] u_ai_D;
    static int[] u_ai_E;
    static int[] u_ai_F;
    static int[] u_ai_G;
    static int[] u_ai_H;
    static int[] u_ai_I;
    static int[] u_ai_J;
    static int[] u_ai_K;
    static int[] u_ai_L;
    static short[] u_as_f;
    static UCls_d[][] u_aaod_a;
    static short[] u_as_g;
    static UCls_d[][] u_aaod_b;
    static int u_i_az_g;
    static UCls_d[] u_aod_a;
    static int[] u_ai_M;
    static int[] u_ai_N;
    static int[] u_ai_O;
    static int u_i_aA_g;
    static int u_i_aB_g;
    static int u_i_aC_g;
    static int u_i_aD;
    static int u_i_aE;
    static int[] u_ai_P;
    static short[] u_as_h;
    static short[] u_as_i;
    static int u_i_aF;
    static int u_i_aG;
    static int u_i_aH;
    static int u_i_aI;
    static int u_i_aJ;
    static int u_i_aK;
    static int u_i_aL;
    static int u_i_aM;
    static int u_i_aN;
    static int u_i_aO;
    static int[] u_ai_Q;
    static int[] u_ai_R;
    static int[] u_ai_S;
    static int u_i_aP;
    static UCls_d u_od_a_g;
    static UCls_d u_od_b_g;
    static int u_i_aQ = 0;
    static int[] u_ai_T;
    static UCls_d u_od_c;
    static UCls_d[] u_aod_b;
    static int u_i_aR;
    static int u_i_aS;
    static long u_j_f;
    static int u_i_aT;
    static int u_i_aU;
    static int u_i_aV;
    static int u_i_aW;
    static boolean u_z_t;
    static int u_i_aX;
    static int u_i_aY;
    static int u_i_aZ;
    static int[][] u_aai_e = new int[55][2];
    static int u_i_ba = 0;
    static int u_i_bb;
    static boolean u_z_u;
    static int u_i_bc;
    static boolean u_z_v;
    static boolean u_z_w = true;
    static Image u_image_c_g;
    static Graphics u_graphics_d;
    static int[] u_ai_U;
    static String u_str_e_g = "sonic";
    static byte[] u_ab_j_g = new byte[141];
    static int u_i_bd = 20;
    static boolean u_z_x = true;
    static final short[] u_as_j = new short[]{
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
    static boolean[] u_az_b_g = null;
    static long u_j_g = 0L;
    static long u_j_h = 0L;
    static long u_j_i = 0L;
    public static int u_i_be = 0;
    static int u_i_bf;
    static int u_i_bg;
    static int u_i_bh;
    static int u_i_bi;
    static int u_i_bj;
    static int u_i_bk;
    static int u_i_bl = 0;
    static int u_i_bm = 0;
    static boolean u_z_y;
    static int u_i_bn;
    static boolean u_z_z;
    public static int u_i_bo;
    private static int u_i_dz;
    private static int u_i_dA;
    private static int u_i_dB;
    private static int u_i_dC;
    static boolean u_z_A;
    static int u_i_bp;
    static long u_j_j;
    static int u_i_bq;
    static int u_i_br;
    static int u_i_bs;
    static int u_i_bt;
    static int u_i_bu;
    static final int u_i_bv = um_d_235(200);
    static int u_i_bw;
    static int u_i_bx;
    static int u_i_by;
    static int u_i_bz;
    static int u_i_bA;
    static boolean u_z_B;
    static int u_i_bB;
    static int u_i_bC;
    static int u_i_bD;
    static int u_i_bE;
    static boolean u_z_C;
    static int u_i_bF;
    static int u_i_bG;
    static int u_i_bH;
    static final int u_i_bI = GameEngine.um_a_52(23);
    static int u_i_bJ = -1;
    static int u_i_bK = -1;
    static String[] u_astr_a_g = new String[]{"object", "pc_c_u", "em_c_u", "pc_offroad", "em_offroad", "all_update"};
    static long[][] u_aaj_a = new long[u_astr_a_g.length][2];
    static int u_i_bL = 0;
    public static int u_i_bM;
    public static boolean[] u_az_c = new boolean[]{true, true, false};
    static int u_i_bN = -1;
    static int u_i_bO;
    static int u_i_bP;
    static String u_str_f_g = "";
    static String u_str_g_g = "";
    static long u_j_k;
    static int u_i_bQ;
    static int u_i_bR;
    static int u_i_bS;
    static int u_i_bT;
    static boolean u_z_D;
    static boolean u_z_E;
    static boolean u_z_F;
    static boolean u_z_G;
    static int u_i_bU;
    static int u_i_bV;
    static int[] u_ai_V = new int[]{1, 2, 3, 4, 1, 3};
    static int u_i_bW;
    static boolean u_z_H;
    static int[] u_ai_W;
    static int u_i_bX;
    static int[] u_ai_X;
    static int u_i_bY;
    static int u_i_bZ = 2;
    static final int[] u_ai_Y = new int[]{5, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 5000, 10000, 15000, 20000, 30000, 50000};
    static byte[] u_ab_k_g = new byte[]{8, 6, 4, 3, 2, 1, 1, 1, 1, 1, 1};
    static UCls_f u_of_a_g = null;
    static int u_i_ca = 0;
    static int u_i_cb = 0;
    static int[][] u_aai_f = new int[][]{
        {40}, {15}, {45}, {5}, {2}, {600}, {10}, {45}, {10}, {4}, {200}, {5}, {45}, {6}, {15}, {6}, {200}, {30}, {5}, {45}, {20}, {8}, {200}, {45}
    };
    static final int[] u_ai_Z = new int[]{500, 500, 1000, 1000, 1000, 500, 500, 750, 500, 500, 500};
    static int u_i_cc;
    static int u_i_cd;
    static boolean u_z_I = true;
    static int u_i_ce;
    static int u_i_cf;
    static int u_i_cg;
    static int u_i_ch;
    static int u_i_ci;
    static int u_i_cj;
    static int u_i_ck;
    static int u_i_cl;
    static final int[] u_ai_aa = new int[]{10000, 3000, 1000};
    static final int[][] u_aai_g = new int[][]{{54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}, {54, 58, 62}};
    static final int[] u_ai_ab = new int[]{10000, 3000, 1000};
    static boolean[] u_az_d = new boolean[]{false, false, false, false};
    static boolean[] u_az_e = new boolean[]{false, false, false, false};
    static boolean[] u_az_f = new boolean[]{false, false, false, false};
    static boolean u_z_J = false;
    static int u_i_cm = 16;
    static int u_i_cn = 2;
    static boolean u_z_K = false;
    static boolean u_z_L = false;
    static boolean u_z_M = false;
    static int u_i_co = 0;
    public static boolean u_z_N = true;
    public static int u_i_cp = 0;
    public static int u_i_cq = 0;
    static int u_i_cr;
    static int u_i_cs;
    private static String u_str_k;
    private static String u_str_l;
    static final int[] u_ai_ac = new int[]{2, 4, 8, 10, 16};
    public static int[] u_ai_ad;
    public static int u_i_ct;
    public static int u_i_cu;
    public static int u_i_cv;
    public static String[] u_astr_b_g;
    public static int u_i_cw;
    public static int u_i_cx;
    public static int u_i_cy;
    public static int u_i_cz;
    public static int u_i_cA;
    public static int u_i_cB = -1;
    public static int u_i_cC = -1;
    public static boolean u_z_O = false;
    static Image[] u_aimage_b_g;
    static Image u_image_d_g;
    static Image u_image_e_g;
    static boolean u_z_P;
    static int u_i_cD;
    static int u_i_cE;
    private static String u_str_m;
    private static int u_i_dD;
    private static String[] u_astr_d_g;
    private static int u_i_dE;
    private static int u_i_dF;
    static boolean u_z_Q;
    private static boolean u_z_U;
    private static int[] u_ai_aC;
    private static int u_i_dG;
    private static int u_i_dH;
    private static int u_i_dI;
    private static int u_i_dJ;
    static int u_i_cF;
    static int u_i_cG;
    private static int u_i_dK;
    private static int u_i_dL;
    private static int u_i_dM;
    private static int u_i_dN;
    private static int u_i_dO;
    private static int u_i_dP;
    static int u_i_cH;
    static int u_i_cI;
    static int u_i_cJ;
    static int u_i_cK;
    private static int[] u_ai_aD = new int[]{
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
    private static int u_i_dQ = 800;
    public static boolean u_z_R = false;
    private static int[] u_ai_aE;
    private static int u_i_dR = 16;
    public static int u_i_cL;
    public static int[] u_ai_ae = new int[]{97, 98, 99, 101};
    static int u_i_cM = 0;
    static int u_i_cN = 56;
    static int u_i_cO = 0;
    static int u_i_cP = 7829367;
    static int u_i_cQ = 2236962;
    private static int[] u_ai_aF;
    private static int u_i_dS;
    private static final int[] u_ai_aG = new int[]{12, 16};
    static int u_i_cR = 0;
    static final int[] u_ai_af = new int[]{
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
    static int u_i_cS = 0;
    static int u_i_cT = 10;
    static int u_i_cU = 0;
    static String[] u_astr_c_g;
    static int u_i_cV;
    static int u_i_cW;
    public static int[] u_ai_ag = new int[]{45, 15, 2, 1, 0, 47, 17, 3, 1, 1, 48, 18, 1, 1, 2, 44, 16, 4, 1, 3, 46, 14, 0, 1, 4, 49, 19, 6, 1, 5};
    public static int[] u_ai_ah;
    public static long u_j_l = 0L;
    public static int u_i_cX = -1;
    private static int u_i_dT;
    private static int u_i_dU;
    private static int u_i_dV;
    private static int u_i_dW;
    private static int u_i_dX;
    private static boolean u_z_V;
    private static AnimatedSprite u_oa_d;
    public static int u_i_cY = 0;
    public static String u_str_h_g;
    static int u_i_cZ = 0;
    static int u_i_da = 0;
    static int u_i_db = 3;
    private static String u_str_n;
    private static int u_i_dY;
    static int u_i_dc = 0;
    static int[] u_ai_ai = new int[]{123, 121, 122};
    static int u_i_dd = 5;
    private static final int u_i_dZ = um_a_52(500);
    private static int[] u_ai_aH;
    private static int u_i_ea;
    private static int u_i_eb;
    private static int u_i_ec;
    private static int u_i_ed;
    private static int u_i_ee;
    private static int u_i_ef;
    private static int u_i_eg;
    private static int u_i_eh;
    private static int u_i_ei;
    private static int u_i_ej;
    private static int u_i_ek;
    private static int u_i_el;
    private static String u_str_o;
    private static int[] u_ai_aI;
    private static int u_i_em;
    private static AnimatedSprite u_oa_e;
    private static int u_i_en;
    private static boolean u_z_W;
    private static int u_i_eo;
    private static int u_i_ep;
    private static int u_i_eq;
    private static boolean u_z_X;
    private static final int u_i_er = um_a_52(500);
    public static int[] u_ai_aj = new int[]{4, 19, 123, 1, 3, 64, 2, 34, 76, 5, 40, 24, 3, -15, 110, 6, 102, 57};
    static String u_str_i_g;
    private static int[] u_ai_aJ = new int[]{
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
    private static int u_i_es;
    private static int u_i_et;
    private static int u_i_eu;
    private static int u_i_ev;
    public static int[] u_ai_ak;
    public static int[] u_ai_al;
    public static int[] u_ai_am;
    public static int[] u_ai_an;
    private static int[] u_ai_aK = null;
    public static StringBuffer u_stringBuffer_a = new StringBuffer();
    private static final int[] u_ai_aL = new int[]{7, 6};
    public static int u_i_de = 0;
    static final int[] u_ai_ao = new int[]{-1, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, -1, -1};
    static int u_i_df;
    static int u_i_dg;
    static int u_i_dh;
    static int u_i_di;
    static int u_i_dj;
    static int u_i_dk;
    static int u_i_dl;
    static int u_i_dm;
    static String u_str_j_g;
    static Image u_image_f_g;
    static int u_i_dn = 0;
    static int u_i_do;
    static int u_i_dp = 0;
    static int[] u_ai_ap = new int[]{150000, 150000, 150000, 150000, 150000, 150000};
    static int[] u_ai_aq = new int[]{0, 1, 2, 1, 2, 3, 2, 3, 4, 3, 4, 5};
    static int[] u_ai_ar;
    static int[] u_ai_as;
    static int[] u_ai_at;
    static byte u_b_c_g = 0;
    static byte u_b_d_g = 0;
    static int u_i_dq = 0;
    static int[] u_ai_au = new int[]{5, 5, 5, 5, 5, 5};
    static int u_i_dr = 0;
    static int u_i_ds = 0;
    static int[] u_ai_av = new int[]{200, 200, 200, 200, 200, 200};
    static int u_i_dt = 0;
    static int u_i_du = 0;
    static int[] u_ai_aw = new int[]{240000, 240000, 240000, 240000, 240000, 240000};
    static int u_i_dv = 0;
    static int u_i_dw = 0;
    static int[] u_ai_ax = new int[]{100, 200, 300, 400, 500, 600};
    static boolean u_z_S = false;
    static final int[] u_ai_ay = new int[]{53, 54, 55};
    static final int[] u_ai_az = new int[]{89, 90, 91};
    static final int[] u_ai_aA = new int[]{50, 51, 52};
    static final int[] u_ai_aB = new int[]{128, 129, 130, 131};
    public static int u_i_dx = -1;
    public static boolean u_z_T = false;
    public static int u_i_dy = 123;

    private static void um_c_222(int var0) {
        if (u_z_a_g) {
            try {
                Display.getDisplay(GloftSORA.u_gloftSORA_a).vibrate(var0);
                return;
            } catch (Exception e) {
            }
        }
    }

    RacingGame() {
        u_ab_a_g = new byte[20];
        u_ab_b_g = new byte[20];
        um_d_236(1);
        u_i_i_g = -1;
        u_i_j_g = -1;
        u_i_k_g = -1;
        u_b_a_g = 0;
        u_z_d_g = true;
        this.setFullScreenMode(true);
    }

    public final void hideNotify() {
        um_b_195();
    }

    public final void showNotify() {
        um_c_219();
    }

    private static void um_b_195() {
        u_z_b_g = true;
        um_e_245();

        try {
            if (GameEngine.um_a_56(0)) {
                if (GameEngine.u_ai_d_b[0] < 6) {
                    if (u_i_h_g == 17) {
                        GameEngine.um_f_260(0);
                    } else {
                        GameEngine.um_g_268(0);
                    }

                    return;
                }

                GameEngine.um_f_260(0);
            }
        } catch (Exception e) {
        }
    }

    private static void um_c_219() {
        if (u_i_h_g == 99 || u_i_h_g == 52 || u_i_h_g == 98) {
            u_i_dS = 0;
            u_z_h_g = true;
        }

        u_z_d_g = true;
        u_z_f_g = true;
        um_e_245();
        u_j_m = System.currentTimeMillis();
        u_j_a = u_j_m;

        try {
            if (u_i_h_g < 44) {
                GameEngine.um_h_275(0);
            } else if (u_i_h_g >= 100 && GameEngine.um_a_56(0)) {
                GameEngine.um_f_260(0);
            }
        } catch (Exception e) {
        }

        u_z_b_g = false;

        try {
            Thread.sleep(500L);
        } catch (Exception e2) {
        }
    }

    static void um_a_49() {
        u_i_h_g = -1;
    }

    public final void run() {
        try {
            this.setCommandListener(null);
            u_z_c_g = true;

            while (u_i_h_g >= 0) {
                if (!u_z_b_g) {
                    u_j_a = System.currentTimeMillis();
                    this.repaint();
                    this.serviceRepaints();
                    long var0;
                    Thread.sleep((var0 = 100L - (System.currentTimeMillis() - u_j_a)) < 1L ? 1L : var0);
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
        um_M_25();
        um_q_323(4);
        um_a_114(g);
    }

    private static void um_a_114(Graphics g) {
        if (u_z_c_g) {
            if (!u_z_b_g) {
                u_z_g_g = u_z_f_g;
                u_z_f_g = false;
                u_j_b = System.currentTimeMillis();
                u_i_g_g = (int)(u_j_b - u_j_m);
                if (u_i_g_g < 0) {
                    u_i_g_g = 0;
                }

                if (u_i_g_g > 1000) {
                    u_i_g_g = 1000;
                }

                u_j_m = u_j_b;
                u_j_c = u_j_c + u_i_g_g;
                u_i_f_g++;

                try {
                    u_graphics_a = g;
                    um_N_27();
                    um_b_213(g);
                    g.setClip(0, 0, 128, 165);
                    g.setColor(0);
                    g.fillRect(0, 160, 128, 5);
                } catch (Exception e) {
                    e.printStackTrace();
                    u_graphics_a.setColor(16711680);
                    String text = e.toString().substring(0, 15);
                    String text2 = e.toString().substring(16, e.toString().length() - 1);
                    u_graphics_a.drawString(text + "__" + u_i_F_g + "__" + u_i_be, 0, 40, 0);
                    u_graphics_a.drawString(text2, 0, 60, 0);
                    u_graphics_a.drawString(e.getMessage(), 0, 80, 0);
                }

                System.currentTimeMillis();
                um_r_325(4);
                if (Runtime.getRuntime().freeMemory() < 20000L) {
                    System.gc();
                }

                um_d_233();
                if (u_i_h_g > 56 && u_i_h_g <= 99 && u_i_h_g != 77 || u_i_h_g == 18 || u_i_h_g == 52) {
                    um_f_257();
                }

                u_z_h_g = u_z_i_g;
                u_z_i_g = false;
            }
        }
    }

    protected final void keyPressed(int var0) {
        byte var1 = um_a_51(var0);
        if (u_ab_b_g[var1] <= 0) {
            for (int var2 = 0; var2 < 20; var2++) {
                if (u_ab_b_g[var2] > 0 && var1 != var2) {
                    u_ab_b_g[var2] = (byte)(u_ab_b_g[var2] * -1);
                }
            }

            u_ab_b_g[var1] = 1;
        }
    }

    protected final void keyRepeated(int var0) {
    }

    protected final void keyReleased(int var0) {
        if ((u_i_h_g < 56 || u_i_h_g > 99 || u_i_h_g == 77) && u_i_h_g != 18 && u_i_h_g != 52 && u_i_h_g != 17) {
            byte var1 = um_a_51(var0);
            if (u_ab_b_g[var1] > 0) {
                u_ab_b_g[var1] = (byte)(u_ab_b_g[var1] * -1);
            }
        }
    }

    private static byte um_a_51(int var0) {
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

    private static void um_d_233() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_a_g[var0] = u_ab_b_g[var0];
            if (u_ab_b_g[var0] != 0) {
                if (u_ab_b_g[var0] < 0) {
                    u_ab_b_g[var0] = 0;
                } else if (u_ab_b_g[var0] < 126) {
                    u_ab_b_g[var0]++;
                    if (var0 >= 18) {
                        u_ab_b_g[var0] = (byte)(u_ab_b_g[var0] * -1);
                    }
                }
            }
        }
    }

    private static void um_e_245() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_a_g[var0] = 0;
            u_ab_b_g[var0] = 0;
        }
    }

    private static void um_f_257() {
        for (int var0 = 0; var0 < 20; var0++) {
            u_ab_b_g[var0] = 0;
        }
    }

    private static boolean um_a_50() {
        for (int var0 = 1; var0 < 20; var0++) {
            if (u_ab_a_g[var0] < 0) {
                return true;
            }
        }

        return false;
    }

    private static void um_d_236(int var0) {
        u_i_i_g = u_i_h_g;
        u_i_h_g = var0;
        u_b_a_g = 0;
        u_z_d_g = true;
        u_z_i_g = true;
        if (u_i_h_g == 12 || u_i_h_g == 41) {
            u_i_G_g = 0;
            u_i_F_g = 0;
        }
    }

    static void um_a_59(int var0, int var1) {
        um_d_236(var0);
        u_i_j_g = var1;
    }

    private static void um_g_266() {
        um_d_236(u_i_j_g);
    }

    private static void um_h_273() {
        um_d_236(u_i_i_g);
    }

    private static void um_i_280() throws Exception {
        UCls_d.u_aai_a_d = (int[][])null;
        u_i_E_g = 0;
        u_z_s = false;
        u_z_Q = false;
        u_z_n_g = true;
        u_aoa_a = new AnimatedSprite[61];
        u_aoa_b = new AnimatedSprite[2];
        u_ai_m = new int[6000];
        AnimatedSprite.u_ai_b = u_ai_m;
        u_ab_d_g = new byte[6];
        u_ai_k_g = new int[22];
        um_ac_170();
        u_i_m_g = -1;
        GameEngine.um_a_59(15, 100);
        u_z_m_g = false;
        u_z_q = false;
        um_j_287();
        u_z_k_g = true;
    }

    private static void um_j_287() {
        u_i_s_g = 0;
        u_ab_d_g[4] = -1;
        u_ab_d_g[1] = 0;
        u_ab_d_g[2] = 0;
        u_ab_d_g[0] = 1;
        u_ab_d_g[3] = 0;
        u_ab_d_g[5] = 0;
        u_z_p = true;
        u_i_bb = 0;
        u_z_u = false;
    }

    private static void um_b_207(int var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = 0;
        int var7 = 0;
        int[] ints = new int[4];
        u_aoa_a[var1].um_a_149(ints, var2, 0, 0, 0);
        int var9 = ints[0];
        int var10 = ints[1];
        int var11 = ints[2] - var9;
        int var12 = ints[3] - var10;
        if (var3 >= 0) {
            u_aoa_a[var3].um_a_149(ints, var4, 0, 0, 0);
            var6 = var9;
            var7 = var10;
            ints[0] += var6;
            ints[2] += var6;
            ints[1] += var7;
            ints[3] += var7;
            if (ints[0] < var9) {
                var11 += var9 - ints[0];
                var9 = ints[0];
            }

            if (ints[1] < var10) {
                var12 += var10 - ints[1];
                var10 = ints[1];
            }

            if (ints[2] > var9 + var11) {
                var11 = ints[2] - var9;
            }

            if (ints[3] > var10 + var12) {
                var12 = ints[3] - var10;
            }
        }

        if (u_image_c_g == null) {
            u_image_c_g = Image.createImage(92, 77);
            u_graphics_d = u_image_c_g.getGraphics();
        }

        int displayColor = u_graphics_d.getDisplayColor(16711935) & 16777215;
        u_graphics_d.setColor(16711935);
        u_graphics_d.fillRect(0, 0, var11, var12);
        if (var3 >= 0) {
            u_aoa_a[var3].um_a_115(u_graphics_d, var4, -var9 + var6, -var10 + var7, 0);
        }

        u_aoa_a[var1].um_a_115(u_graphics_d, var2, -var9, -var10, 0);
        getImageRgb(u_image_c_g, u_ai_m, 0, var11, 0, 0, var11, var12);
        int var14 = var11 * var12;

        for (int var15 = 0; var15 < var14; var15++) {
            if ((u_ai_m[var15] & 16777215) == displayColor) {
                u_ai_m[var15] = 16711935;
            }
        }

        if (u_ai_U == null) {
            u_ai_U = new int[5555];
        }

        byte[] bytes = new byte[var5 << 1];
        Image[] images = new Image[var5];

        for (int var18 = 0; var18 < var5; var18++) {
            int var19 = (var18 + 1 << 12) / var5;
            int var20 = var11 * var19 >> 12;
            int var21 = var12 * var19 >> 12;
            if (var20 < 1) {
                var20 = 1;
            }

            if (var21 < 1) {
                var21 = 1;
            }

            bytes[var18 << 1] = (byte)(ints[0] * var19 >> 12);
            bytes[(var18 << 1) + 1] = (byte)(ints[1] * var19 >> 12);

            try {
                int var22 = var11 >> 1;
                int var23 = var12 >> 1;
                int var24 = var20 >> 1;
                int var25 = var21 >> 1;

                for (int var26 = 0; var26 < var21; var26++) {
                    for (int var27 = 0; var27 < var20; var27++) {
                        var9 = (var27 - var24 << 12) / var19 + var22;
                        var10 = (var26 - var25 << 12) / var19 + var23;
                        u_ai_U[var27 + var26 * var20] = u_ai_m[var9 + var10 * var11];
                    }
                }
            } catch (Exception e) {
            }

            images[var18] = Image.createRGBImage(u_ai_U, var20, var21, true);
        }

        u_aab_a_g[var0] = bytes;
        u_aaimage_a_g[var0] = images;
        System.gc();
    }

    static int um_a_68(int var0, int var1, int var2, int var3, int var4) {
        Image[] images;
        int var6 = (images = u_aaimage_a_g[var0]).length;
        if (var1 > 4096) {
            var1 = 4096;
        }

        int var7;
        if ((var7 = (var6 + 1) * var1 - 1 >> 12) > var6 - 1) {
            var7 = var6 - 1;
        }

        int var8 = var7 << 1;
        byte[] bytes = u_aab_a_g[var0];
        var2 += bytes[var8];
        var3 += bytes[var8 + 1];
        Image image = images[var7];
        var3 += 3;
        u_graphics_a.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), AnimatedSprite.u_ai_a[var4], var2, var3, 0);
        return var7;
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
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

    static void um_a_71(int var0, int var1, int var2, int var3, int var4, int var5) {
        u_graphics_a.fillTriangle(var0, var1, var2, var3, var4, var5);
    }

    private static int um_a_103(String text, int var1, int var2, int var3) {
        int var4 = var2;
        int var5 = text.length();
        boolean var6 = true;
        int var7 = 0;
        int var8 = var4;
        int var9 = var4;

        while (var7 < var3) {
            if (var4 == var5 || text.charAt(var4) == '\n') {
                if (var6) {
                    u_aoa_b[var1].um_a_102(text, var9, var4);
                    var7 += AnimatedSprite.u_i_g;
                }

                if (var7 < var3 || var8 == var2) {
                    var8 = var4;
                }

                return var8;
            }

            if (var6) {
                if (text.charAt(var4) == ' ') {
                    u_aoa_b[var1].um_a_102(text, var9, var4);
                    if ((var7 += AnimatedSprite.u_i_g) >= var3) {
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
                var7 += u_aoa_b[var1].u_as_e[3];
                var4++;
            } else {
                var9 = var4;
                var6 = true;
            }
        }

        return var8;
    }

    private static byte[] um_a_142(byte[] bytes, int var1, int var2) {
        try {
            return um_a_101(new String(bytes, "UTF-8"), var1, var2).getBytes("UTF-8");
        } catch (Exception e) {
            return null;
        }
    }

    private static String um_a_101(String text, int var1, int var2) {
        int var3 = 0;
        int var4 = text.length();
        String text2 = new String(text);

        while (var3 < var4) {
            int var6;
            if ((var6 = um_a_103(text, var1, var3, var2)) == var3 && text.charAt(var6) != '\n') {
                var6 = var4;
            }

            if (var6 < var4) {
                text2 = text2.substring(0, var6) + '\n' + text2.substring(var6 + 1);
            }

            var3 = var6 + 1;
        }

        return text2;
    }

    private static void um_a_69(int var0, int var1, int var2, int var3, int var4) {
        u_aoa_b[var1].um_a_122(u_graphics_a, GameEngine.um_a_53(var0), var2, var3, var4, false);
    }

    private static void um_a_72(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        u_aoa_b[var1].um_a_122(u_graphics_a, GameEngine.um_a_53(var0), var2, var3, var4, var5);
    }

    private static void um_a_105(String text, int var1, int var2, int var3, int var4) {
        u_aoa_b[var1].um_a_122(u_graphics_a, text, var2, var3, var4, false);
    }

    private static void um_a_106(String text, int var1, int var2, int var3, int var4, boolean var5) {
        u_aoa_b[var1].um_a_122(u_graphics_a, text, var2, var3, var4, var5);
    }

    private static void um_a_146(byte[] bytes, int var1, int var2, int var3, int var4) {
        try {
            u_aoa_b[var1].um_a_122(u_graphics_a, new String(bytes, "UTF-8"), var2, var3, var4, false);
        } catch (Exception e) {
        }
    }

    private static int um_a_144(byte[] bytes, int var1, int var2, int var3, int var4) {
        try {
            return u_aoa_b[var1].um_a_120(u_graphics_a, new String(bytes, "UTF-8"), var2, var3, var4);
        } catch (Exception e) {
            return 0;
        }
    }

    private static int um_a_104(String text, int var1, int var2, int var3, int var4) {
        return u_aoa_b[var1].um_a_120(u_graphics_a, text, var2, var3, var4);
    }

    private static int um_a_138(byte[] bytes, int var1) {
        return bytes[var1] << 24 & 0xFF000000 | bytes[var1 + 1] << 16 & 0xFF0000 | bytes[var1 + 2] << 8 & 0xFF00 | bytes[var1 + 3] & 0xFF;
    }

    private static void um_a_141(byte[] bytes, int var1, int var2) {
        bytes[var1] = (byte)((var2 & 0xFF000000) >> 24);
        bytes[var1 + 1] = (byte)((var2 & 0xFF0000) >> 16);
        bytes[var1 + 2] = (byte)((var2 & 0xFF00) >> 8);
        bytes[var1 + 3] = (byte)(var2 & 0xFF);
    }

    private static void um_k_294() {
        try {
            RecordStore store = null;
            store = RecordStore.openRecordStore(u_str_e_g, true);
            u_ab_j_g[0] = (byte)u_i_cn;
            u_ab_j_g[1] = (byte)(u_z_K ? 1 : 0);
            u_ab_j_g[2] = (byte)(u_z_L ? 1 : 0);
            u_ab_j_g[3] = (byte)(u_z_M ? 1 : 0);
            u_ab_j_g[4] = (byte)(u_az_c[0] ? 1 : 0);
            u_ab_j_g[5] = (byte)(u_az_c[1] ? 1 : 0);
            u_ab_j_g[6] = (byte)(u_az_c[2] ? 1 : 0);
            u_ab_j_g[7] = (byte)(u_z_a_g ? 1 : 0);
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
                um_a_141(u_ab_j_g, u_i_bd, u_ai_ap[var1]);
                u_i_bd += 4;
            }

            for (int var2 = 0; var2 < 6; var2++) {
                um_a_141(u_ab_j_g, u_i_bd, u_ai_au[var2]);
                u_i_bd += 4;
            }

            for (int var3 = 0; var3 < 6; var3++) {
                um_a_141(u_ab_j_g, u_i_bd, u_ai_av[var3]);
                u_i_bd += 4;
            }

            for (int var4 = 0; var4 < 6; var4++) {
                um_a_141(u_ab_j_g, u_i_bd, u_ai_aw[var4]);
                u_i_bd += 4;
            }

            for (int var5 = 0; var5 < 6; var5++) {
                um_a_141(u_ab_j_g, u_i_bd, u_ai_ax[var5]);
                u_i_bd += 4;
            }

            u_ab_j_g[140] = (byte)(u_z_k_g ? 1 : 0);
            u_i_bd = 20;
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

    private static void um_l_301() {
        try {
            RecordStore store = null;
            if ((store = RecordStore.openRecordStore(u_str_e_g, true)).getNumRecords() > 0) {
                u_ab_j_g = store.getRecord(1);
                u_i_cn = u_ab_j_g[0];
                u_z_K = u_ab_j_g[1] == 1;
                u_z_L = u_ab_j_g[2] == 1;
                u_z_M = u_ab_j_g[3] == 1;
                u_az_c[0] = u_ab_j_g[4] == 1;
                u_az_c[1] = u_ab_j_g[5] == 1;
                u_az_c[2] = u_ab_j_g[6] == 1;
                u_z_a_g = u_ab_j_g[7] == 1;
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
                    u_ai_ap[var1] = um_a_138(u_ab_j_g, u_i_bd);
                    u_i_bd += 4;
                }

                for (int var2 = 0; var2 < 6; var2++) {
                    u_ai_au[var2] = um_a_138(u_ab_j_g, u_i_bd);
                    u_i_bd += 4;
                }

                for (int var3 = 0; var3 < 6; var3++) {
                    u_ai_av[var3] = um_a_138(u_ab_j_g, u_i_bd);
                    u_i_bd += 4;
                }

                for (int var4 = 0; var4 < 6; var4++) {
                    u_ai_aw[var4] = um_a_138(u_ab_j_g, u_i_bd);
                    u_i_bd += 4;
                }

                for (int var5 = 0; var5 < 6; var5++) {
                    u_ai_ax[var5] = um_a_138(u_ab_j_g, u_i_bd);
                    u_i_bd += 4;
                }

                u_z_k_g = u_ab_j_g[140] == 1;
                u_i_bd = 20;
            }

            store.closeRecordStore();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int um_a_79(int var0, UCls_d var1) {
        int var2 = -1;

        try {
            GameEngine.um_a_98("/6");
            GameEngine.um_a_55(var0);
            var1.um_a_67(0, 0, 0, 0);
            var2 = GameEngine.um_a_48();
            GameEngine.um_a_48();
            var1.u_i_e_d = GameEngine.um_b_194() << 12;
            var1.u_i_d_d = GameEngine.um_a_58(GameEngine.um_b_194() * (u_i_bM + 8) / 10, 8);

            for (int var3 = 0; var3 < 4; var3++) {
                int var4 = GameEngine.um_b_194();
                var1.u_ai_a_d[var3] = (var4 << 12) * 10 / 36;
            }

            var1.u_i_k_d = var1.u_ai_a_d[1] * (u_i_bM + 8) / 10;
            int var5 = GameEngine.um_a_48();
            var1.u_ai_b_d = new int[var5 + 1];
            var1.u_ai_b_d[0] = 0;

            for (int var6 = 0; var6 < var5; var6++) {
                int var7 = GameEngine.um_b_194();
                var1.u_ai_b_d[var6 + 1] = (var7 << 12) * 10 / 36;
            }

            var1.u_as_a_d = new short[12];
            int var8 = (GameEngine.um_a_48() * 10 << 12) / 1000;
            var1.u_as_a_d[0] = (short)var8;
            var8 = (GameEngine.um_a_48() * 10 << 12) / 1000;
            var1.u_as_a_d[1] = (short)var8;
            var1.u_as_a_d[2] = (short)(GameEngine.um_a_48() * 100);
            var1.u_i_l = var1.u_as_a_d[2];
            var1.u_as_a_d[4] = (short)GameEngine.um_a_48();
            var1.u_as_a_d[5] = (short)GameEngine.um_a_48();
            var1.u_as_a_d[6] = (short)GameEngine.um_a_48();
            var1.u_as_a_d[7] = (short)GameEngine.um_a_48();
            var1.u_as_a_d[8] = (short)GameEngine.um_a_48();
            int var9 = GameEngine.um_a_48();
            var1.u_as_a_d[9] = (short)(var9 * 10);
            var1.u_as_a_d[10] = (short)GameEngine.um_a_48();
            var1.u_as_a_d[11] = (short)GameEngine.um_a_48();
            if (var1.u_i_a_d == 0) {
                UCls_d.u_aab_a_d = new byte[6][];

                for (int var10 = 0; var10 < 6; var10++) {
                    int var11 = GameEngine.um_a_48();
                    UCls_d.u_aab_a_d[var10] = new byte[var11 * 3];
                    if (var11 > 0) {
                        GameEngine.um_a_139(UCls_d.u_aab_a_d[var10], 0, var11 * 3);
                    }
                }
            } else {
                for (int var12 = 0; var12 < 6; var12++) {
                    GameEngine.um_b_200(GameEngine.um_a_48() * 3);
                }
            }

            var1.u_i_c_d = (byte)GameEngine.um_a_48();
        } catch (Exception e) {
        }

        return var2;
    }

    private static void um_e_248(int var0) throws Exception {
        GameEngine.um_a_55(u_aai_b_g[var0][0]);
        u_ai_l[var0] = GameEngine.um_a_48();
        GameEngine.um_b_200(13);
        int var1 = GameEngine.um_a_48();
        GameEngine.um_b_200(2 * var1 + 11);

        for (int var2 = 0; var2 < 6; var2++) {
            GameEngine.um_b_200(GameEngine.um_a_48() * 3);
        }

        GameEngine.um_a_48();
        int var3 = GameEngine.um_a_48();

        for (int var4 = 0; var4 < var3; var4++) {
            GameEngine.um_a_48();
        }
    }

    private static void um_m_307() {
        u_as_a_g = new short[1072];
        u_aas_a = new short[2][4];

        try {
            int length = u_as_j.length;

            for (int var1 = 0; var1 < u_as_a_g.length; var1++) {
                u_as_a_g[var1] = 0;
            }

            for (int var2 = 0; var2 < length; var2++) {
                u_as_a_g[u_as_j[var2]] = (byte)var2;
            }

            for (int var3 = 0; var3 < 2; var3++) {
                GameEngine.um_a_55(1 + var3);

                for (int var4 = 0; var4 < 4; var4++) {
                    u_aas_a[var3][var4] = (short)GameEngine.um_b_194();
                }
            }
        } catch (Exception e) {
        }
    }

    private static void um_b_204(int var0, int var1) throws Exception {
        u_aoa_b[var1] = new AnimatedSprite();
        u_aoa_b[var1].um_a_143(GameEngine.um_a_57(var0), 0, 0, -1);
        u_aoa_b[var1].u_as_d = u_as_a_g;
        u_aoa_b[var1].u_as_e = u_aas_a[var1];
    }

    private static void um_c_225(int var0, int var1) {
        try {
            GameEngine.um_a_98("/2");
            GameEngine.um_a_55(var0);
            int var2 = GameEngine.um_a_48();
            int var3 = 0;

            for (int var4 = 0; var4 < var2; var4++) {
                GameEngine.um_b_200(7);
                if (var4 == var1) {
                    var3 = GameEngine.um_a_48();
                } else {
                    GameEngine.um_a_48();
                }

                GameEngine.um_b_200(38);
                int var5 = GameEngine.um_a_48();
                GameEngine.um_b_200(5 * var5);
                int var6 = GameEngine.um_b_194();
                if (var4 == var1) {
                    u_as_d_g = new short[var6];
                    u_as_e_g = new short[var6];

                    for (int var7 = 0; var7 < var6; var7++) {
                        short var8 = (short)GameEngine.um_b_194();
                        u_as_d_g[var7] = var8;
                        u_as_e_g[var7] = 0;
                    }
                } else {
                    GameEngine.um_b_200(var6 * 2);
                }
            }

            u_ai_o = new int[7];
            u_ai_o[0] = GameEngine.um_a_48();
            u_ai_o[1] = GameEngine.um_a_48();
            u_i_V_g = 0 + GameEngine.um_a_48();
            u_i_W_g = 0 + GameEngine.um_a_48();
            u_i_Y_g = GameEngine.um_a_48();
            u_i_Z_g = GameEngine.um_a_48();
            u_i_ab_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            u_i_ac_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_ad_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_ae_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_af_g = GameEngine.um_b_194();
            u_ai_o[2] = GameEngine.um_a_48();
            u_ai_o[3] = GameEngine.um_a_48();
            u_ai_o[4] = GameEngine.um_b_194();
            u_ai_o[5] = GameEngine.um_b_194();
            u_ai_o[6] = GameEngine.um_b_194();
            u_i_ag_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_ah_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            u_i_ai_g = GameEngine.um_b_194();
            u_i_aj_g = GameEngine.um_b_194();
            u_i_ak_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_al_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            byte var9;
            u_b_b_g = (byte)(((var9 = (byte)GameEngine.um_a_48()) & 112) >> 4);
            u_i_ap_g = (byte)(var9 & 15);
            u_i_an_g = u_i_ai_g * 2 / u_b_b_g;
            u_i_ao_g = 0;

            for (int var10 = 0; var10 < u_b_b_g; var10++) {
                if ((u_i_ap_g >> var10 & 1) == 1) {
                    u_i_ao_g++;
                }
            }

            u_i_am_g = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            GameEngine.um_a_48();
            u_i_ar_g = GameEngine.um_a_48();
            if (u_i_ar_g == 255) {
                u_i_ar_g = -1;
            }

            u_i_aF = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aG = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aH = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aI = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aJ = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aM = GameEngine.um_b_194();
            u_i_aL = GameEngine.um_b_194();
            u_i_aK = GameEngine.um_b_194();
            u_i_aN = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aO = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
            u_i_aA_g = GameEngine.um_b_194();
            u_i_aB_g = GameEngine.um_a_48();
            u_i_aC_g = GameEngine.um_a_48();
            u_i_aD = GameEngine.um_a_48();
            u_i_aE = GameEngine.um_a_48();
            if (u_i_aE != 0) {
                u_ai_P = new int[u_i_aE];
                u_as_h = new short[u_i_aE];
                u_as_i = new short[u_i_aE];

                for (int var11 = 0; var11 < u_i_aE; var11++) {
                    u_ai_P[var11] = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
                    u_as_h[var11] = (short)GameEngine.um_b_194();
                    u_as_i[var11] = (short)GameEngine.um_b_194();
                }
            } else {
                u_ai_P = null;
                u_as_h = null;
                u_as_i = null;
            }

            int var12;
            if ((var12 = GameEngine.um_b_194()) > 0) {
                u_ai_t = new int[var12];
                u_ai_u = new int[var12];
                u_aas_c = new short[var12][];
                u_aas_d = new short[var12][];

                for (int var13 = 0; var13 < var12; var13++) {
                    int var14;
                    var14 = (var14 = GameEngine.um_a_48()) == 255 ? -1 : var14;
                    int var15;
                    var15 = (var15 = GameEngine.um_a_48()) == 255 ? -1 : var15;
                    int var16;
                    var16 = (var16 = GameEngine.um_a_48()) == 255 ? -1 : var16;
                    int var17;
                    var17 = (var17 = GameEngine.um_a_48()) == 255 ? -1 : var17;
                    if (var14 >= 0 && var15 >= 0) {
                        u_aas_c[var13] = new short[2];
                        u_aas_c[var13][0] = (short)var14;
                        u_aas_c[var13][1] = (short)var15;
                    }

                    if (var16 >= 0 && var17 >= 0) {
                        u_aas_d[var13] = new short[3];
                        u_aas_d[var13][0] = (short)var16;
                        u_aas_d[var13][1] = (short)var17;
                        u_aas_d[var13][2] = 0;
                    }

                    u_ai_t[var13] = GameEngine.um_b_194();
                    u_ai_u[var13] = GameEngine.um_b_194();
                }
            }

            u_i_au_g = GameEngine.um_b_194();
            if (u_i_au_g > 0) {
                u_ab_f_g = new byte[u_i_au_g];
                u_aaas_a = new short[u_i_au_g][][];
                u_aas_b = new short[u_i_au_g][];

                for (int var18 = 0; var18 < u_i_au_g; var18++) {
                    int var19;
                    if ((var19 = GameEngine.um_a_48()) > 0) {
                        u_aas_b[var18] = new short[var19 * 2];

                        for (int var20 = 0; var20 < u_aas_b[var18].length; var20++) {
                            u_aas_b[var18][var20] = (short)GameEngine.um_b_194();
                        }
                    }

                    u_ab_f_g[var18] = (byte)GameEngine.um_a_48();
                    u_aaas_a[var18] = new short[u_ab_f_g[var18]][];

                    for (int var21 = 0; var21 < u_ab_f_g[var18]; var21++) {
                        byte var22;
                        if ((var22 = (byte)GameEngine.um_a_48()) == 0) {
                            u_aaas_a[var18][var21] = new short[4];
                            u_aaas_a[var18][var21][0] = var22;
                            u_aaas_a[var18][var21][1] = (short)GameEngine.um_a_48();
                            u_aaas_a[var18][var21][2] = (short)GameEngine.um_a_48();
                            u_aaas_a[var18][var21][3] = (short)GameEngine.um_a_48();
                        } else if (var22 == 1) {
                            u_aaas_a[var18][var21] = new short[5];
                            u_aaas_a[var18][var21][0] = var22;
                            u_aaas_a[var18][var21][1] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][2] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][3] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][4] = (short)GameEngine.um_b_194();
                        } else if (var22 == 2) {
                            u_aaas_a[var18][var21] = new short[7];
                            u_aaas_a[var18][var21][0] = var22;
                            u_aaas_a[var18][var21][1] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][2] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][3] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][4] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][5] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][6] = (short)GameEngine.um_b_194();
                        } else if (var22 == 3) {
                            u_aaas_a[var18][var21] = new short[5];
                            u_aaas_a[var18][var21][0] = var22;
                            u_aaas_a[var18][var21][1] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][2] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][3] = (short)GameEngine.um_b_194();
                            u_aaas_a[var18][var21][4] = (short)GameEngine.um_b_194();
                        }
                    }
                }
            }

            u_i_av_g = GameEngine.um_b_194();
            if (u_i_av_g > 0) {
                u_ai_s = new int[u_i_av_g];
                u_ab_g_g = new byte[u_i_av_g];
                u_aai_d = new int[u_i_av_g][2];

                for (int var23 = 0; var23 < u_i_av_g; var23++) {
                    u_ai_s[var23] = GameEngine.um_b_194();
                    u_ab_g_g[var23] = (byte)GameEngine.um_a_48();

                    for (int var24 = 0; var24 < 2; var24++) {
                        u_aai_d[var23][var24] = 0xFF000000 | GameEngine.um_a_48() << 16 | (GameEngine.um_a_48() & 0xFF) << 8 | GameEngine.um_a_48() & 0xFF;
                    }
                }
            }

            u_i_ay_g = GameEngine.um_b_194();
            if (u_i_ay_g > 0) {
                u_ab_h_g = new byte[u_i_ay_g];
                u_as_c_g = new short[u_i_ay_g];

                for (int var25 = 0; var25 < u_i_ay_g; var25++) {
                    u_ab_h_g[var25] = (byte)GameEngine.um_a_48();
                    u_as_c_g[var25] = (short)GameEngine.um_b_194();
                }
            }

            UCls_d.u_aai_a_d = new int[6][];

            for (int var26 = 0; var26 < 6; var26++) {
                UCls_d.u_aai_a_d[var26] = new int[2];
            }

            GameEngine.um_a_48();

            for (int var27 = 0; var27 < var3; var27++) {
                u_i_aq_g = GameEngine.um_b_194();
                GameEngine.um_b_200(u_i_aq_g * 5);
            }

            u_i_aq_g = GameEngine.um_b_194();
            u_ai_q = new int[u_i_aq_g];
            u_ai_r = new int[u_i_aq_g];
            u_ab_e_g = new byte[u_i_aq_g];

            for (int var28 = 0; var28 < u_i_aq_g; var28++) {
                int var29;
                int var30;
                if ((var30 = (var29 = GameEngine.um_b_194()) >> 11 & 31) > 15) {
                    var30 -= 32;
                }

                u_ai_q[var28] = (var30 << 11) / 360 * 3 / 2;
                if ((var30 = var29 >> 6 & 31) > 15) {
                    var30 -= 32;
                }

                u_ai_r[var28] = (var30 << 11) / 360;
                var30 = var29 & 63;
                u_ab_e_g[var28] = (byte)var30;
            }

            u_i_aw_g = 0;
            u_i_ax_g = 0;
            int[] ints = new int[u_i_aq_g];
            int[] ints2 = new int[u_i_aq_g];
            int[] ints3 = new int[u_i_aq_g];
            int[] ints4 = new int[u_i_aq_g];
            int[] ints5 = new int[u_i_aq_g];
            int[] ints6 = new int[u_i_aq_g];

            for (int var37 = 0; var37 < u_i_aq_g; var37++) {
                short var38 = (short)GameEngine.um_b_194();
                if (u_as_e_g[var37] == 0) {
                    u_as_e_g[var37] = var38;
                }

                if ((u_as_d_g[var37] & '\uf000') == 4096) {
                    ints[u_i_aw_g] = 0;
                    ints2[u_i_aw_g] = var37;
                    ints3[u_i_aw_g] = u_as_d_g[var37] & 2047;
                    u_i_aw_g++;
                }

                if ((u_as_d_g[var37] & '\uf000') == 16384) {
                    int var39 = u_ab_h_g[u_as_d_g[var37] & 2047] & 255;
                    if (u_aas_c[var39][1] == 3) {
                        ints4[u_i_ax_g] = 0;
                        ints5[u_i_ax_g] = var37;
                        ints6[u_i_ax_g] = u_as_d_g[var37] & 2047;
                        u_i_ax_g++;
                    }
                }
            }

            u_ai_v = new int[u_i_aw_g];
            u_ai_w = new int[u_i_aw_g];
            u_ai_x = new int[u_i_aw_g];

            for (int var40 = 0; var40 < u_i_aw_g; var40++) {
                u_ai_v[var40] = ints[var40];
                u_ai_w[var40] = ints2[var40];
                u_ai_x[var40] = ints3[var40];
            }

            u_ai_y = new int[u_i_ax_g];
            u_ai_z = new int[u_i_ax_g];
            u_ai_A = new int[u_i_ax_g];

            for (int var41 = 0; var41 < u_i_ax_g; var41++) {
                u_ai_y[var41] = ints4[var41];
                u_ai_z[var41] = ints5[var41];
                u_ai_A[var41] = ints6[var41];
            }

            u_ab_i_g = new byte[u_i_aq_g];

            for (int var42 = 0; var42 < u_i_aq_g; var42++) {
                u_ab_i_g[var42] = (byte)GameEngine.um_a_48();
            }

            int var43;
            u_i_aQ = var43 = 16 + var12;
            var43 += 13;
            u_aaimage_a_g = new Image[var43][];
            u_aab_a_g = new byte[var43][];
            u_ai_Q = new int[4];
            u_ai_Q[0] = 280;
            u_ai_Q[1] = 280;
            u_ai_Q[2] = 260;
            u_ai_Q[3] = 250;
            u_ai_R = new int[4];
            u_ai_R[0] = 128;
            u_ai_R[1] = 128;
            u_ai_R[2] = 120;
            u_ai_R[3] = 115;
            u_ai_S = new int[4];
            u_ai_S[0] = 0;
            u_ai_S[1] = 0;
            u_ai_S[2] = 10;
            u_ai_S[3] = 20;
            GameEngine.um_a_49();
        } catch (Exception e) {
        }
    }

    private static void um_a_129(boolean var0) {
        for (int var1 = 0; var1 < u_aas_c.length; var1++) {
            if (u_aas_c[var1] != null) {
                short var2 = u_aas_c[var1][0];
                short var3 = u_aas_c[var1][1];
                if (var0) {
                    um_b_207(16 + var1, var2, var3, -1, -1, 4);
                } else {
                    um_g_268(var2);
                }

                short var4;
                if (u_aas_d[var1] != null && (var4 = u_aas_d[var1][0]) >= 0 && !var0) {
                    um_g_268(var4);
                }
            }
        }

        if (var0) {
            for (int var5 = 0; var5 < u_aas_c.length; var5++) {
                short var6;
                if (u_aas_c[var5] != null && (var6 = u_aas_c[var5][0]) != 19 && var6 != 24) {
                    unloadRaceSprite(var6);
                }

                AnimatedSprite sprite;
                if (u_aas_d[var5] != null && (sprite = u_aoa_a[u_aas_d[var5][0]]).u_ab_l != null) {
                    sprite.um_a_67(0, 0, -1, -1);
                    sprite.um_a_49();
                }
            }
        }

        System.gc();
    }

    private static void um_f_260(int var0) throws Exception {
        getImageRgb(u_aimage_a_g[var0], u_ai_p, 0, 64, 0, 0, 64, 16);
        u_aimage_a_g[var0] = null;
        System.gc();
        km_a_308(u_ai_p, u_aaimage_b[var0], 22, 518, u_i_ac_g, u_i_ad_g, u_ai_o[5], u_ai_o[6], u_ai_o[4]);
    }

    private static void km_a_308(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        boolean var9 = false;
        int var10 = 0;

        for (int var11 = var2; var11 <= var3; var11 += 8) {
            int var12 = 0;
            int var13 = 0;
            if (var11 >= var7) {
                var12 = (var11 - var7 << 8) / (var3 - var7);
                var13 = var4;
            } else if (var11 <= var6) {
                var12 = (var11 - var6 << 8) / (var2 - var6);
                var13 = var5;
            }

            int var14;
            int var15 = (var14 = 256000 / var11) * 15 / var8 % 16;
            um_a_151(ints, u_ai_m, var11, var15, 2, var13, var12);
            images[var10++] = Image.createRGBImage(u_ai_m, var11, 2, false);
        }
    }

    private static void um_a_151(int[] ints, int[] ints2, int var2, int var3, int var4, int var5, int var6) {
        for (int var7 = 0; var7 < var4; var7++) {
            int var8;
            var8 = (var8 = var3 + var7) % 16;
            int var9 = 64 * var8 << 8;
            int var10 = var7 * var2;
            int var11 = 0;
            int var12 = var2 >> 1;
            int var13 = var9 >> 8;

            while (var11 < var12) {
                int var14 = ints[var11 * 64 / var12 + var13];
                int var15 = (var5 & 0xFF0000) * var6 + (var14 & 0xFF0000) * (256 - var6) >> 8 & 0xFF0000
                    | (var5 & 0xFF00) * var6 + (var14 & 0xFF00) * (256 - var6) >> 8 & 0xFF00
                    | (var5 & 0xFF) * var6 + (var14 & 0xFF) * (256 - var6) >> 8 & 0xFF
                    | 0xFF000000;
                ints2[var10 + var11] = var15;
                ints2[var10 + (var2 - var11 - 1)] = var15;
                var11++;
            }
        }
    }

    private static int blendColors(int var0, int var1, int var2) {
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

    private static void um_g_268(int var0) {
        u_az_b_g[var0] = true;
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) throws Exception {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_143(GameEngine.um_a_57(var0), 0, var2, var3);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_67(var5, var2, var3, -1);
            }

            sprite.um_a_49();
        }

        return sprite;
    }

    private static void um_a_84(int var0, boolean var1) throws Exception {
        if (u_aoa_a[var0] == null) {
            u_aoa_a[var0] = loadSpriteSimple(var0, var1, 0, -1);
        }
    }

    private static void unloadRaceSprite(int var0) {
        u_aoa_a[var0] = null;
    }

    private static boolean um_a_130(boolean var0) throws Exception {
        if (!u_z_o) {
            switch (var0 ? u_i_F_g : u_i_F_g + 21) {
                case 21:
                    um_n_313();
                    break;
                case 22:
                    GameEngine.um_a_98("/5");
                    break;
                case 23:
                    um_a_84(51, true);
                    break;
                case 24:
                    um_a_84(50, true);
                    break;
                case 25:
                    um_a_84(41, true);
                    break;
                case 26:
                    um_a_84(43, true);
                    break;
                case 27:
                    um_a_84(45, true);
                    break;
                case 28:
                    um_a_84(44, true);
                    break;
                case 29:
                    um_a_84(48, true);
                    break;
                case 30:
                    um_a_84(42, true);
                    break;
                case 31:
                    um_a_84(46, true);
                case 32:
                case 33:
                default:
                    break;
                case 34:
                    um_K_22(0);
                    um_a_84(57, false);
                    GameEngine.um_a_49();
                    System.gc();
                    return true;
            }
        }

        u_i_F_g++;
        System.gc();
        return false;
    }

    private static boolean um_b_217(boolean var0) throws Exception {
        if (u_z_o) {
            switch (var0 ? u_i_F_g : u_i_F_g + 21) {
                case 21:
                    um_o_317();
                    break;
                case 22:
                    GameEngine.um_a_98("/5");
                    break;
                case 23:
                    GameEngine.um_a_49();
                    break;
                case 24:
                    GameEngine.um_a_98("/4");
                    break;
                case 25:
                    u_aimage_b_g[14] = GameEngine.um_a_54(14);
                    break;
                case 26:
                    u_aimage_b_g[15] = GameEngine.um_a_54(15);
                    break;
                case 27:
                    u_aimage_b_g[16] = GameEngine.um_a_54(16);
                    break;
                case 28:
                    u_aimage_b_g[17] = GameEngine.um_a_54(17);
                    break;
                case 29:
                    u_aimage_b_g[18] = GameEngine.um_a_54(18);
                    break;
                case 30:
                    u_aimage_b_g[19] = GameEngine.um_a_54(19);
                    break;
                case 31:
                    GameEngine.um_a_49();
                    GameEngine.um_a_98("/5");
                    um_a_84(59, false);
                    System.gc();
                    return true;
            }
        }

        u_i_F_g++;
        System.gc();
        return false;
    }

    private static void um_n_313() throws Exception {
        if (u_image_d_g != null) {
            u_image_d_g = null;
        }

        if (u_image_e_g != null) {
            u_image_e_g = null;
        }

        for (int var0 = 14; var0 < 20; var0++) {
            u_aimage_b_g[var0] = null;
        }
    }

    private static void um_o_317() throws Exception {
        if (u_aoa_a[51] != null) {
            u_aoa_a[51].um_b_195();
            unloadRaceSprite(51);
        }

        if (u_aoa_a[50] != null) {
            u_aoa_a[50].um_b_195();
            unloadRaceSprite(50);
        }

        if (u_aoa_a[41] != null) {
            u_aoa_a[41].um_b_195();
            unloadRaceSprite(41);
        }

        if (u_aoa_a[43] != null) {
            u_aoa_a[43].um_b_195();
            unloadRaceSprite(43);
        }

        if (u_aoa_a[45] != null) {
            u_aoa_a[45].um_b_195();
            unloadRaceSprite(45);
        }

        if (u_aoa_a[44] != null) {
            u_aoa_a[44].um_b_195();
            unloadRaceSprite(44);
        }

        if (u_aoa_a[42] != null) {
            u_aoa_a[42].um_b_195();
            unloadRaceSprite(42);
        }

        if (u_aoa_a[48] != null) {
            u_aoa_a[48].um_b_195();
            unloadRaceSprite(48);
        }

        if (u_aoa_a[46] != null) {
            u_aoa_a[46].um_b_195();
            unloadRaceSprite(46);
        }
    }

    private static boolean um_b_196() throws Exception {
        switch (u_i_F_g) {
            case 1:
                if (u_z_x) {
                    um_l_301();
                    u_z_x = false;
                }

                GameEngine.um_a_98("/3");
                GameEngine.um_c_222(0);
                GameEngine.um_a_49();
                break;
            case 2:
                um_ah_175();
                break;
            case 3:
                u_ai_l = new int[u_i_c_g];
                GameEngine.um_a_98("/6");
                u_i_G_g = 0;
                break;
            case 4:
                if (u_i_G_g < u_i_c_g) {
                    um_e_248(u_i_G_g);
                    u_i_F_g--;
                    u_i_G_g++;
                } else {
                    GameEngine.um_a_49();
                }
                break;
            case 5:
                GameEngine.um_a_98("/4");
                break;
            case 6:
                if (u_i_j_g == 17) {
                    u_oa_a_g = new AnimatedSprite();
                    u_oa_a_g = loadSpriteSimple(1, true, 0, -1);
                    u_oa_a_g.um_a_55(0);
                }
            case 7:
            case 18:
            case 19:
            case 20:
                break;
            case 8:
            default:
                if (u_i_j_g == 59) {
                    return true;
                }
                break;
            case 9:
                GameEngine.um_a_98("/5");
                break;
            case 10:
                if (u_i_G_g < u_i_c_g) {
                    u_i_F_g--;
                    u_i_G_g++;
                } else {
                    u_i_G_g = 0;
                }
                break;
            case 11:
                if (u_i_G_g < u_i_c_g) {
                    um_a_84(u_aai_b_g[u_i_G_g][2], false);
                    u_i_G_g++;
                    u_i_F_g--;
                } else if (u_i_G_g == u_i_c_g) {
                    um_a_84(59, false);
                    u_i_G_g++;
                    u_i_F_g--;
                } else {
                    boolean var0 = false;
                    u_i_G_g = 0;
                }
                break;
            case 12:
                um_a_84(36, true);
                um_a_84(60, true);
                um_a_84(58, false);
                break;
            case 13:
                um_a_84(34, true);
                um_a_84(38, true);
                if (InGamePromotion.isAvailable() && u_z_k_g) {
                    um_a_84(52, true);
                }

                um_a_84(33, true);
                um_a_84(35, true);
                um_a_84(40, true);
                um_a_84(19, false);
                u_aoa_a[19].um_a_67(0, 5, 10, -1);
                um_a_84(37, true);
                break;
            case 14:
                boolean var1 = false;
                Math.max(Math.max(0, u_i_c_g), u_i_b_g);
                break;
            case 15:
                u_aaab_a = new byte[u_i_a_g][][];
                u_aaai_a = new int[u_i_a_g][][];
                GameEngine.um_a_98("/2");

                for (int var2 = 0; var2 < u_i_a_g; var2++) {
                    GameEngine.um_a_55(u_aai_a_g[var2][0]);
                    int var3 = GameEngine.um_a_48();
                    u_aaab_a[var2] = new byte[var3][32];
                    u_aaai_a[var2] = new int[var3][10];

                    for (int var4 = 0; var4 < var3; var4++) {
                        u_aaai_a[var2][var4][0] = GameEngine.um_a_48();
                        u_aaai_a[var2][var4][6] = GameEngine.um_b_194();
                        u_aaai_a[var2][var4][7] = GameEngine.um_b_194();
                        u_aaai_a[var2][var4][8] = GameEngine.um_b_194();
                        u_aaai_a[var2][var4][1] = GameEngine.um_a_48();
                        u_aaai_a[var2][var4][9] = GameEngine.um_a_48();
                        u_aaai_a[var2][var4][2] = GameEngine.um_a_48();
                        u_aaai_a[var2][var4][3] = GameEngine.um_b_194();
                        u_aaai_a[var2][var4][4] = GameEngine.um_a_48();
                        u_aaai_a[var2][var4][5] = GameEngine.um_a_48();
                        GameEngine.um_a_139(u_aaab_a[var2][var4], 0, 32);
                        int var5 = GameEngine.um_a_48();
                        GameEngine.um_b_200(5 * var5);
                        GameEngine.um_b_200(GameEngine.um_b_194() * 2);
                        if (u_aaai_a[var2][var4][0] == 3) {
                            u_aaai_a[var2][var4][6] = u_aaai_a[var2][var4][6] * 1000;
                            u_aaai_a[var2][var4][7] = u_aaai_a[var2][var4][7] * 1000;
                            u_aaai_a[var2][var4][8] = u_aaai_a[var2][var4][8] * 1000;
                        }
                    }
                }

                GameEngine.um_a_49();
                break;
            case 16:
                GameEngine.um_a_98("/7");
                GameEngine.um_d_236(0);
                GameEngine.um_d_236(6);
                GameEngine.um_a_49();
                break;
            case 17:
                GameEngine.um_b_204(0, 0);
                um_Q_33();
                break;
            case 21:
                um_K_22(0);
                u_i_F_g++;
                System.gc();
                return true;
        }

        u_i_F_g++;
        System.gc();
        return false;
    }

    private static void um_p_320() throws Exception {
        u_graphics_b = null;
        u_image_a_g = null;

        for (int var0 = 0; var0 < 61; var0++) {
            if (u_aoa_a[var0] != null) {
                u_aoa_a[var0].um_b_195();
            }

            unloadRaceSprite(var0);
        }

        for (int var1 = 14; var1 < 20; var1++) {
            u_aimage_b_g[var1] = null;
        }

        u_image_e_g = null;
        u_image_d_g = null;
        GameEngine.um_f_260(0);
        GameEngine.um_i_282(0);
        GameEngine.um_e_248(0);
        GameEngine.um_e_248(6);
        u_aaab_a = (byte[][][])null;
        u_ai_l = null;
        GameEngine.um_b_195();
        u_str_c_g = null;
    }

    private static boolean um_c_220() throws Exception {
        switch (u_i_F_g) {
            case 1:
                GameEngine.um_a_98("/5");
                u_az_b_g = new boolean[61];
                GameEngine.um_a_98("/3");
                GameEngine.um_c_222(1);
                break;
            case 2:
                GameEngine.um_a_98("/7");
                u_i_bV = u_ai_V[u_i_bU % u_ai_V.length];
                GameEngine.um_d_236(u_i_bV);
                GameEngine.um_d_236(6);
                GameEngine.um_d_236(7);
                GameEngine.um_d_236(9);
                GameEngine.um_d_236(8);
                GameEngine.um_d_236(5);
                GameEngine.um_d_236(10);
                GameEngine.um_d_236(11);
                GameEngine.um_d_236(12);
                GameEngine.um_d_236(13);
                GameEngine.um_d_236(14);
                GameEngine.um_d_236(-1);
                GameEngine.um_d_236(-1);
                GameEngine.um_b_204(u_i_bV, 0);
                u_ai_B = new int[8];
                u_ai_C = new int[9];
                u_ai_D = new int[9];
                u_ai_E = new int[9];
                u_ai_F = new int[8];
                u_ai_G = new int[8];
                u_ai_H = new int[8];
                u_ai_I = new int[9];
                u_ai_J = new int[8];
                u_ai_K = new int[9];
                u_ai_L = new int[9];
                u_as_f = new short[8];
                u_aaod_a = new UCls_d[8][10];
                u_as_g = new short[8];
                u_aaod_b = new UCls_d[8][10];
                u_ai_M = new int[9];
                u_ai_N = new int[9];
                u_ai_O = new int[9];
                break;
            case 3:
                um_c_225(u_i_bU, 0);
                break;
            case 4:
                GameEngine.um_a_98("/4");
                u_oa_c = loadSpriteSimple(u_ai_o[1], true, 0, -1);
                u_ai_p = new int[1024];
                u_aimage_a_g = new Image[2];
                u_aaimage_b = new Image[2][63];
                u_i_G_g = 0;
                break;
            case 5:
                u_aimage_a_g[u_i_G_g] = GameEngine.um_a_54(u_ai_o[2 + u_i_G_g]);
                u_i_G_g++;
                u_i_G_g = 0;
                break;
            case 6:
                u_j_g = System.currentTimeMillis();
                um_f_260(u_i_G_g);
                u_j_g = System.currentTimeMillis() - u_j_g;
                break;
            case 7:
                u_as_b_g = new short[63];

                for (int var0 = 0; var0 < 63; var0++) {
                    if (u_aaimage_b[0][var0] != null) {
                        u_as_b_g[var0] = (short)(u_aaimage_b[0][var0].getWidth() / u_b_b_g);
                    }
                }

                u_ai_o = null;
                u_ai_p = null;
                System.gc();
                break;
            case 8:
                GameEngine.um_a_49();
                break;
            case 9:
                um_a_129(false);
                break;
            case 10:
                um_g_268(53);
                um_g_268(54);
                um_g_268(56);
                break;
            case 11:
                um_g_268(55);
                um_g_268(36);
                um_g_268(58);
                um_g_268(19);
                um_g_268(21);
                um_g_268(24);
                um_g_268(20);
                um_g_268(32);
                break;
            case 12:
                u_od_a_g = new UCls_d(0);
                if (u_i_n_g != 1 && u_i_n_g != 0) {
                    u_i_bM = 1;
                }

                if (u_i_bM < 0 || u_i_bM > 2) {
                    u_i_bM = 1;
                }

                u_i_aP = um_a_79(u_aai_b_g[u_ab_d_g[0]][0], u_od_a_g);
                um_g_268(u_i_aP);
                um_g_268(2);
                um_g_268(3);
                um_g_268(4);
                um_g_268(5);
                um_g_268(6);
                um_g_268(7);
                u_aod_b = new UCls_d[2];

                for (int var1 = 0; var1 < 2; var1++) {
                    u_aod_b[var1] = new UCls_d(4);
                }

                if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
                    boolean var2 = false;
                    u_od_c = new UCls_d(1);
                    u_od_c.um_a_93(u_od_a_g);
                    u_od_c.u_as_a_d[9] = (short)(u_od_c.u_as_a_d[9] / 2);
                    u_od_b_g = new UCls_d(1);
                    u_od_b_g.um_a_93(u_od_a_g);
                    u_od_b_g.u_as_a_d[9] = (short)(u_od_b_g.u_as_a_d[9] / 2);
                }

                System.gc();
                um_g_268(0);
                u_i_G_g = 0;
                u_j_h = System.currentTimeMillis();
                GameEngine.um_a_98("/5");
                break;
            case 13:
                while (u_i_G_g < 61 && !u_az_b_g[u_i_G_g]) {
                    u_i_G_g++;
                }

                if (u_i_G_g < 61) {
                    if (u_i_G_g != 53 && u_i_G_g != 54 && u_i_G_g != 36) {
                        um_a_84(u_i_G_g, false);
                    } else {
                        um_a_84(u_i_G_g, true);
                        u_aoa_a[u_i_G_g].um_a_49();
                    }

                    u_i_G_g++;
                    u_i_F_g--;
                } else {
                    u_i_G_g = 0;
                    GameEngine.um_a_49();
                }
                break;
            case 14:
                u_j_h = System.currentTimeMillis() - u_j_h;
                break;
            case 15:
                u_aoa_a[24].um_a_67(0, 1, 1, -1);
                u_aoa_a[55].um_a_67(0, 0, 5, -1);
                if (u_i_n_g == 5) {
                    u_aoa_a[55].um_a_67(0, 6, 9, -1);
                }

                u_aoa_a[55].um_a_67(0, 19, 19, -1);
                u_aoa_a[56].um_a_67(0, 0, -1, -1);
                u_aoa_a[56].um_a_49();
                break;
            case 16:
                u_oa_b = u_aoa_a[55];
                UCls_d.u_oa_a = u_aoa_a[u_i_aP];
                break;
            case 17:
                u_aoa_a[19].um_a_67(0, 2, 2, -1);
                u_aoa_a[19].um_a_67(0, 5, 10, -1);
                u_aoa_a[19].um_a_67(0, 15, 15, -1);
                u_j_i = System.currentTimeMillis();
                um_b_207(u_i_aQ + 0, 20, 7, -1, -1, 4);
                um_b_207(u_i_aQ + 2, 20, 8, -1, -1, 4);
                um_b_207(u_i_aQ + 4, 20, 19, -1, -1, 4);
                um_b_207(u_i_aQ + 3, 20, 10, -1, -1, 4);
                um_b_207(u_i_aQ + 6, 32, 0, -1, -1, 4);
                u_aoa_a[32].um_a_49();
                um_a_129(true);
                u_aoa_a[19].um_a_49();
                if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
                    int var3 = u_aoa_a[u_i_aP].um_f_262(2, 0);
                    u_ai_T = new int[u_i_as_g];
                    int var4 = 0;
                    int var5 = 0;

                    while (var4 < u_i_as_g) {
                        if (2 + var5 == u_i_aP) {
                            var5++;
                        }

                        um_b_207(10 + var5, 2 + var5, var3, -1, -1, 4);
                        u_ai_T[var4] = 10 + var5;
                        u_aoa_a[2 + var5].um_a_49();
                        var5++;
                        var4++;
                    }

                    if (u_i_n_g != 1 || u_b_d_g == 0 && u_i_n_g == 1) {
                        for (int var6 = 0; var6 < 10; var6++) {
                            var5 = GameEngine.randomRange(0, 1000) % u_ai_T.length;
                            int var7 = GameEngine.randomRange(0, 1000) % u_ai_T.length;
                            if (var5 != var7) {
                                int var8 = u_ai_T[var5];
                                u_ai_T[var5] = u_ai_T[var7];
                                u_ai_T[var7] = var8;
                            }
                        }
                    } else {
                        for (int var9 = 0; var9 < u_ai_T.length; var9++) {
                            u_ai_T[var9] = u_ai_at[var9];
                        }
                    }
                }

                u_i_G_g = 0;
                break;
            case 18:
                u_image_c_g = null;
                u_graphics_d = null;
                u_ai_U = null;
                System.gc();
                u_j_i = System.currentTimeMillis() - u_j_i;
                break;
            case 19:
                u_aoa_a[u_i_aP].um_a_67(0, 0, -1, -1);
                u_aoa_a[u_i_aP].um_a_49();
                break;
            case 20:
                System.gc();
                break;
            case 21:
                u_aod_a = new UCls_d[13];

                for (int var10 = 0; var10 < 13; var10++) {
                    u_aod_a[var10] = new UCls_d(6);
                }

                for (int var11 = 0; var11 < u_aod_a.length; var11++) {
                    u_aod_a[var11].u_z_a_d = false;
                }

                u_aoa_a[20].um_a_67(0, 1, 3, -1);
                u_aoa_a[20].um_a_67(0, 11, 12, -1);
                u_aoa_a[20].um_a_67(0, 6, 6, -1);
                u_aoa_a[20].um_a_49();
                break;
            case 22:
                u_ai_n = new int[1];
                um_L_23();
                break;
            case 23:
                u_az_b_g = null;
                System.gc();
                return true;
        }

        u_i_F_g++;
        System.gc();
        return false;
    }

    private static void um_q_322() throws Exception {
        u_ai_o = null;
        u_i_dC = 0;
        GameEngine.um_f_260(0);
        GameEngine.um_i_282(0);
        GameEngine.um_e_248(u_i_bV);
        GameEngine.um_e_248(5);
        GameEngine.um_e_248(6);
        GameEngine.um_e_248(7);
        GameEngine.um_e_248(9);
        GameEngine.um_e_248(8);
        GameEngine.um_e_248(10);
        GameEngine.um_e_248(11);
        GameEngine.um_e_248(12);
        GameEngine.um_e_248(13);
        GameEngine.um_e_248(14);
        GameEngine.um_e_248(-1);
        GameEngine.um_e_248(-1);
        u_ai_B = null;
        u_ai_C = null;
        u_ai_D = null;
        u_ai_E = null;
        u_ai_F = null;
        u_ai_G = null;
        u_ai_H = null;
        u_ai_I = null;
        u_ai_J = null;
        u_ai_K = null;
        u_ai_L = null;
        u_as_f = null;
        u_as_g = null;
        if (u_aaod_a != null) {
            for (int var0 = 0; var0 < u_aaod_a.length; var0++) {
                u_aaod_a[var0] = null;
            }

            u_aaod_a = (UCls_d[][])null;
        }

        if (u_aaod_b != null) {
            for (int var1 = 0; var1 < u_aaod_b.length; var1++) {
                u_aaod_b[var1] = null;
            }

            u_aaod_b = (UCls_d[][])null;
        }

        u_ai_M = null;
        u_ai_N = null;
        u_ai_O = null;
        u_oa_c = null;
        u_ai_q = null;
        u_ai_r = null;
        u_ab_e_g = null;
        u_ai_P = null;
        u_as_h = null;
        u_as_i = null;
        u_ai_t = null;
        u_ai_u = null;
        u_as_b_g = null;
        if (u_aas_c != null) {
            for (int var2 = 0; var2 < u_aas_c.length; var2++) {
                u_aas_c[var2] = null;
            }

            u_aas_c = (short[][])null;
        }

        if (u_aas_d != null) {
            for (int var3 = 0; var3 < u_aas_d.length; var3++) {
                u_aas_d[var3] = null;
            }

            u_aas_d = (short[][])null;
        }

        if (u_aod_a != null) {
            for (int var4 = 0; var4 < u_aod_a.length; var4++) {
                if (u_aod_a[var4] != null) {
                    u_aod_a[var4].um_f_257();
                    u_aod_a[var4] = null;
                }
            }

            u_aod_a = null;
        }

        u_ab_h_g = null;
        u_as_c_g = null;
        u_as_d_g = null;
        u_as_e_g = null;
        u_ab_i_g = null;
        if (u_aaimage_b != null) {
            for (int var5 = 0; var5 < u_aaimage_b.length; var5++) {
                if (u_aaimage_b[var5] != null) {
                    for (int var6 = 0; var6 < u_aaimage_b[var5].length; var6++) {
                        u_aaimage_b[var5][var6] = null;
                    }
                }

                u_aaimage_b[var5] = null;
            }

            u_aaimage_b = (Image[][])null;
        }

        u_ab_f_g = null;
        u_aas_b = (short[][])null;
        if (u_aaas_a != null) {
            for (int var7 = 0; var7 < u_aaas_a.length; var7++) {
                if (u_aaas_a[var7] != null) {
                    for (int var8 = 0; var8 < u_aaas_a[var7].length; var8++) {
                        u_aaas_a[var7][var8] = null;
                    }

                    u_aaas_a[var7] = (short[][])null;
                }
            }

            u_aaas_a = (short[][][])null;
        }

        u_ai_Q = null;
        u_ai_R = null;
        u_ai_S = null;
        UCls_d.u_oa_a = null;
        u_oa_b = null;
        if (u_od_a_g != null) {
            u_od_a_g.um_f_257();
            u_od_a_g = null;
        }

        if (u_z_D) {
            if (u_od_c != null) {
                u_od_c.um_f_257();
                u_od_c = null;
            }

            if (u_od_b_g != null) {
                u_od_b_g.um_f_257();
                u_od_b_g = null;
            }
        }

        if (u_aod_b != null) {
            for (int var9 = 0; var9 < u_aod_b.length; var9++) {
                if (u_aod_b[var9] != null) {
                    u_aod_b[var9].um_f_257();
                    u_aod_b[var9] = null;
                }
            }

            u_aod_b = null;
        }

        if (UCls_d.u_aai_a_d != null) {
            for (int var10 = 0; var10 < UCls_d.u_aai_a_d.length; var10++) {
                UCls_d.u_aai_a_d[var10] = null;
            }

            UCls_d.u_aai_a_d = (int[][])null;
        }

        u_ai_n = null;
        if (u_aab_a_g != null) {
            for (int var11 = 0; var11 < u_aab_a_g.length; var11++) {
                u_aab_a_g[var11] = null;
            }

            u_aab_a_g = (byte[][])null;
        }

        if (u_aaimage_a_g != null) {
            for (int var12 = 0; var12 < u_aaimage_a_g.length; var12++) {
                u_aaimage_a_g[var12] = null;
            }

            u_aaimage_a_g = (Image[][])null;
        }

        if (u_aai_c != null) {
            for (int var13 = 0; var13 < u_aai_c.length; var13++) {
                u_aai_c[var13] = null;
            }

            u_aai_c = (int[][])null;
        }

        GameEngine.um_b_195();

        for (int var14 = 0; var14 < 61; var14++) {
            if (u_aoa_a[var14] != null) {
                u_aoa_a[var14].um_b_195();
            }

            unloadRaceSprite(var14);
        }

        u_ai_s = null;
        u_ab_g_g = null;
        u_aai_d = (int[][])null;
        UCls_d.u_aab_a_d = (byte[][])null;
        System.gc();
    }

    private static boolean um_d_234() throws Exception {
        System.gc();
        switch (u_i_F_g) {
            case 1:
                GameEngine.um_a_98("/3");
                GameEngine.um_c_222(0);
                GameEngine.um_a_49();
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
                GameEngine.um_a_98("/4");
                break;
            case 9:
                GameEngine.um_a_98("/5");
                break;
            case 15:
                um_a_84(36, true);
                um_a_84(58, true);
                break;
            case 16:
                GameEngine.um_a_49();
                break;
            case 17:
                return true;
        }

        u_i_F_g++;
        return false;
    }

    static void um_a_55(int var0) {
        u_i_bf = var0;
        um_c_222(u_i_bf);
    }

    private static void um_r_324() {
        u_i_bg = 0;
        um_d_239(0, 0);
    }

    private static void um_i_282(int var0) throws Exception {
        if (!u_z_s) {
            if (!u_z_t) {
                if (u_i_bg > 0) {
                    int var1 = (u_i_bg * u_i_bk << 12) / u_i_bf;
                    int var2 = (u_i_bh * var1 >> 12) * u_i_bj;
                    int var3 = (u_i_bi * var1 >> 12) * u_i_bj;
                    um_d_239(var2, var3);
                    u_i_bj = -u_i_bj;
                    u_i_bg -= var0;
                    if (u_i_bg <= 0) {
                        um_d_239(0, 0);
                        return;
                    }
                }
            }
        }
    }

    private static void um_d_239(int var0, int var1) {
        u_graphics_a.translate(var0 - u_i_bl, var1 - u_i_bm);
        u_i_bl = var0;
        u_i_bm = var1;
    }

    private static void um_s_326() {
        um_b_206(0, 30, 128, 130);
    }

    private static void um_b_206(int var0, int var1, int var2, int var3) {
        u_graphics_a.setClip(var0 - u_i_bl, var1 - u_i_bm, var2, var3);
    }

    private static void um_c_227(int var0, int var1, int var2, int var3) {
        u_graphics_a.clipRect(var0 - u_i_bl, var1 - u_i_bm, var2, var3);
    }

    private static void um_e_251(int var0, int var1) {
        u_i_bo = var1;
        um_k_296(0);
        u_i_bo |= 2048;
        um_n_315(0);
    }

    private static void um_t_328() throws Exception {
        if (u_i_dC == 1) {
            u_z_z = false;
        }

        um_d_239(0, 0);
        um_b_206(0, 0, 128, 160);
        if (u_i_aW > 0) {
            int var0 = u_aoa_a[55].um_a_52(3);
            u_aoa_a[55].um_a_116(u_graphics_a, 3, u_i_s_g, 64, 60, 0);
            if (u_i_s_g < var0 - 1) {
                u_i_s_g++;
            }
        }

        if (u_z_d_g || !u_z_z || u_z_e_g) {
            u_graphics_a.setColor(u_i_ab_g);
            fillRectClipped(0, 0, 128, 30);
            u_graphics_a.setColor(u_i_am_g);
            fillRectClipped(0, 160, 128, 0);
            if (u_i_h_g != 103 || u_i_aU != 4) {
                um_D_7();
            }

            um_S_37();
            u_i_bo = u_i_cE;
            u_i_bo |= 2048;
            u_z_e_g = false;
            u_z_z = false;
            u_z_d_g = true;
        }

        if (u_i_dC != 0) {
            if ((u_i_bo & 512) != 0) {
                u_graphics_a.setColor(u_i_ab_g);
                fillRectClipped(0, 0, 128, 30);
            }

            if (u_i_dC == 2) {
                u_z_z = true;
            }

            switch (u_i_n_g) {
                case 0:
                    um_z_340();
                    return;
                case 1:
                    um_z_340();
                    return;
                case 2:
                    um_v_332();
                    return;
                case 3:
                    um_y_338();
                    return;
                case 4:
                    um_x_336();
                    return;
                case 5:
                    um_w_334();
                    return;
                case 6:
                    um_u_330();
            }
        }
    }

    private static void um_u_330() {
        um_z_340();
    }

    private static void um_v_332() {
        if ((u_i_bo & 512) != 0) {
            um_B_3();
            um_j_289(512);
            String text = "" + u_ai_av[u_i_bU];
            u_aoa_b[0].um_a_55(1);
            u_aoa_b[0].um_a_122(u_graphics_a, text, 128, 1, 24, true);
        }

        if (!u_z_n_g) {
            um_a_105("" + (u_i_dr + u_i_ds), 0, 64, 80, 3);
        }
    }

    private static void um_w_334() {
        if (u_od_a_g.u_i_y > 0 && !u_z_n_g) {
            byte var0 = 0;
            if (u_i_dv == 0) {
                var0 = 8;
            }

            if (u_i_dv == 1) {
                var0 = 9;
            }

            if (u_i_dv == 2) {
                var0 = 7;
            }

            u_aoa_a[55].um_a_115(u_graphics_a, var0, 128 - u_aoa_a[55].um_b_198(var0) - 5, 100, 0);
            um_y_338();
        }
    }

    private static void um_x_336() {
        if ((u_i_bo & 512) != 0) {
            um_j_289(512);
        }

        u_aoa_b[0].um_a_55(2);
        u_aoa_b[0].um_a_122(u_graphics_a, GameEngine.um_a_53(42), 118, 10, 24, true);
        u_aoa_b[0].um_a_102(GameEngine.um_a_53(42), 0, -1);
        int var0 = AnimatedSprite.um_b_194();
        u_graphics_a.setColor(16777215);
        u_graphics_a.drawRect(128 - var0 - 10, 23, 40, 25);
        u_graphics_a.drawRect(128 - var0 - 10 + 1, 24, 40, 25);
        u_graphics_a.setColor(0);
        u_graphics_a.fillRect(128 - var0 - 10 + 2, 25, 38, 23);
        u_aoa_b[0].um_a_122(u_graphics_a, u_od_a_g.u_i_Y + "/" + u_ai_au[u_i_bU], 128 - var0 - 10 + 2 + 19, 33, 17, true);
    }

    private static String um_a_53(int var0) {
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

    private static void um_y_338() {
        if ((u_i_bo & 512) != 0) {
            um_B_3();
            int var0 = 0;
            if (u_i_n_g == 5) {
                var0 = u_ai_aw[u_i_bU];
            } else {
                var0 = u_ai_ap[u_i_bU];
            }

            String text = um_a_53(var0);
            u_aoa_b[0].um_a_55(1);
            u_aoa_b[0].um_a_122(u_graphics_a, text, 128, 1, 24, true);
            um_j_289(512);
        }

        if (u_i_h_g == 100 && !u_z_n_g) {
            int var2 = 0;
            if (u_od_a_g.u_i_y >= 1) {
                var2 = u_ai_X[u_od_a_g.u_i_y - 1] * 1000 >> 12;
                if (u_i_n_g == 5) {
                    var2 += u_i_du;
                }
            }

            String text2 = um_a_53(var2);
            u_aoa_b[0].um_a_55(2);
            u_aoa_b[0].um_a_122(u_graphics_a, text2, 64, 80, 17, true);
        }
    }

    private static void um_z_340() {
        u_aoa_b[0].um_a_55(1);
        if ((u_i_bo & 1) != 0) {
            um_A_1();
        }

        if ((u_i_bo & 512) != 0) {
            um_B_3();
            um_C_5();
            if (u_i_n_g == 6) {
                int[] ints = new int[4];
                u_aoa_a[56].um_a_149(ints, 1, 0, 0, 0);
                String text = "" + u_ai_ax[u_i_bU];
                u_aoa_b[0].um_a_55(1);
                u_aoa_b[0].um_a_122(u_graphics_a, text, 64, 30 - u_aoa_b[0].um_a_48() - 1, 17, true);
            }

            um_j_289(512);
        }
    }

    private static void um_j_289(int var0) {
        if (u_i_dC == 2) {
            u_i_bo &= ~var0;
        }
    }

    private static boolean isHudBannerState(int var0) {
        return var0 == u_i_dC;
    }

    private static void um_k_296(int var0) {
        switch (var0) {
            case 0:
            case 1:
                u_i_dB = 100;
                u_i_dA = 800;
                break;
            case 2:
                u_i_dB = 0;
                u_i_dA = 0;
        }

        u_i_dC = var0;
    }

    private static void um_l_303(int var0) {
        if (u_od_a_g.u_i_q != u_i_dz) {
            u_i_dz = u_od_a_g.u_i_q;
        }

        switch (u_i_dC) {
            case 1:
                u_i_dA -= var0;
                u_i_dB = 100 * u_i_dA / 800;
                if (u_i_dA <= 0) {
                    u_i_dA = 0;
                    um_k_296(2);
                    return;
                }
                break;
            case 2:
                if ((u_i_bo & 2) != 0) {
                    um_m_309(var0);
                }

                if ((u_i_bo & 16) != 0) {
                    um_G_13();
                }

                if ((u_i_bo & 2048) != 0) {
                    um_F_11();
                }

                if (u_z_y && u_i_bn == -1) {
                    um_ai_176();
                }
        }
    }

    private static void um_A_1() {
        int var0 = 10 > u_aoa_b[0].um_a_48() ? 10 : u_aoa_b[0].um_a_48();
        int[] ints = new int[4];
        int var2 = u_i_aR;
        u_aoa_a[56].um_a_149(ints, var2, 0, 0, 0);
        int var3 = ints[3];
        if (var2 >= 3) {
            var2 = 3;
        }

        int var4 = 7 + var2;
        u_aoa_a[56].um_a_149(ints, var4, 0, 0, 0);
        int var5 = ints[2];
        int var6 = ints[3];
        u_aoa_a[56].um_a_115(u_graphics_a, 1 + u_i_aR, 126 - var5 - 2, 160 - var0 - 4 - (var3 >> 1), 0);
        u_aoa_a[56].um_a_115(u_graphics_a, var4, 128 - var5 - 2, 160 - var0 - 4 - (var6 >> 1), 0);
        if (u_i_n_g == 6 && !u_z_n_g) {
            um_a_105(GameEngine.um_a_53(45) + u_i_dw / 1000, 0, 64, 80, 65);
        }
    }

    private static void um_B_3() {
        u_aoa_a[55].um_a_115(u_graphics_a, 23, 0, 0, 0);
        int var0 = u_aoa_a[55].um_c_221(23);
        int var1 = u_aoa_a[55].um_b_198(23);
        if (u_i_n_g != 4 && u_od_a_g.u_i_Y > 10) {
            u_od_a_g.u_i_Y = 10;
        }

        um_a_105("X" + u_od_a_g.u_i_Y, 0, var1 + 1, var0 - u_aoa_b[0].um_a_48(), 20);
        u_aoa_a[56].um_a_115(u_graphics_a, 18, 0, var0, 0);
        if (u_od_a_g.u_i_Y > 0) {
            var1 = u_aoa_a[56].um_b_198(19);
            var1 = u_od_a_g.u_i_Y * var1 / 10;
            u_graphics_a.setClip(0, var0, var1, u_aoa_a[56].um_c_221(19));
            u_aoa_a[56].um_a_115(u_graphics_a, 19, 0, var0, 0);
            u_graphics_a.setClip(0, 0, 128, 160);
        }
    }

    private static void um_C_5() {
        int var0 = u_od_a_g.u_i_y;
        if (u_od_a_g.u_i_y == 0) {
            var0 = 1;
        } else if (u_od_a_g.u_i_y > u_i_aZ) {
            var0 = u_i_aZ;
        }

        String text = "/" + u_i_aZ;
        u_aoa_b[0].um_a_102(text, 0, -1);
        int var2 = AnimatedSprite.um_b_194();
        int var3 = AnimatedSprite.um_c_218() + 1;
        u_graphics_a.setColor(16777215);
        u_graphics_a.fillRect(128 - var2 - 5, 7, var2 + 4, var3 + 4);
        u_graphics_a.setColor(153);
        u_graphics_a.fillRect(128 - var2 - 3, 9, var2, var3);
        u_aoa_b[0].um_a_121(u_graphics_a, text, 128 - var2 - 3, 9, 20);
        int[] ints = new int[4];
        u_aoa_a[56].um_a_149(ints, 2, 0, 0, 0);
        u_aoa_a[56].um_a_115(u_graphics_a, var0, 128 - var2 - 7 - (ints[2] - ints[0]) / 2, 19, 0);
        text = GameEngine.um_a_53(27);
        u_aoa_b[0].um_a_102(text, 0, -1);
        int var5 = AnimatedSprite.um_b_194();
        int var6 = 128 - var2 - 15 - (ints[2] - ints[0]) - var5;
        u_graphics_a.setColor(16777215);
        u_graphics_a.fillRect(var6, 7, var5 + 4, var3 + 4);
        u_graphics_a.setColor(153);
        u_graphics_a.fillRect(var6 + 2, 9, var5, var3);
        u_aoa_b[0].um_a_121(u_graphics_a, text, var6 + 2, 9, 20);
    }

    private static int um_a_66(int var0, int var1, int var2, int var3) {
        int var4 = 12 * (var0 + 1) + 16;
        int var5 = (160 - u_aoa_b[0].um_a_48() - var4) / 2;
        u_graphics_a.setColor(var1);
        fillRectClipped(3, var5, 122, var4);
        if (u_i_h_g == 44) {
            u_graphics_a.setColor(7829367);
            u_graphics_a.fillRect(3, var5, 122, var4);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, var5 - 1, 123, var4 + 1);
            u_graphics_a.fillRect(3, var5, 122, 6);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, var5 + 6, 122, 6);
            u_graphics_a.setColor(var1);
        } else if (u_i_h_g == 45 || u_i_h_g == 47) {
            u_graphics_a.setColor(7829367);
            u_graphics_a.fillRect(3, var5, 122, var4);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, var5 - 1, 123, var4 + 1);
            u_graphics_a.fillRect(3, var5, 122, 6);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, var5 + 6, 122, 6);
            u_graphics_a.setColor(var1);
        }

        try {
            if (var3 >= 0) {
                GameEngine.um_a_53(var3);
            }

            if (var2 >= 0) {
                GameEngine.um_a_53(var2);
            }
        } catch (Exception e) {
        }

        return var5;
    }

    private static void um_D_7() {
        if (u_i_h_g != 44 && u_i_h_g != 45 && u_i_h_g != 47 && u_i_h_g != 42) {
            u_aoa_a[36].um_a_115(u_graphics_a, 3, 1, 154, 0);
        }
    }

    private static void um_E_9() {
        u_i_bw = -1;
        u_i_bx = 0;
        u_i_by = 0;
        u_i_bz = 0;
        u_i_bA = -1;
        u_i_bp = -1;
        u_j_j = 0L;
        u_i_br = 0;
        u_i_bs = 0;
        u_i_bu = 0;
        u_i_bt = 0;
        u_z_B = false;
    }

    private static void um_F_11() {
        if (!u_z_n_g) {
            if (u_od_a_g.u_i_g_d < u_od_a_g.u_i_k_d) {
                u_z_A = false;
                u_j_j = 0L;
            }

            if (u_od_a_g.u_i_w <= 0) {
                u_i_bu = 0;
            }

            if (u_i_bp == -1) {
                u_i_bp = u_i_aR;
            }

            if (u_od_a_g.u_i_p == 0) {
                u_i_br = 0;
            }

            if (u_z_B) {
                if (u_i_n_g == 1) {
                    um_a_80(4, "", UIfc_c.u_i_b_c * 3, -250, 2);
                } else {
                    um_a_80(4, " ", UIfc_c.u_i_b_c * 3, -250, 2);
                }

                u_z_B = false;
            } else if (u_i_aR < u_i_bp) {
                u_i_bp = u_i_aR;
                um_a_80(0, "", UIfc_c.u_i_b_c, 50, 1);
            } else if (u_od_a_g.u_i_w > 0 && !u_od_a_g.u_z_f) {
                if (u_od_a_g.u_i_q != u_i_bt) {
                    u_i_bt = u_od_a_g.u_i_q;
                    u_i_bu++;
                    um_a_80(1, "", UIfc_c.u_i_b_c, 50, 2);
                }
            } else if (u_od_a_g.u_i_p != 0) {
                if (u_od_a_g.u_i_q != u_i_bq) {
                    u_i_bq = u_od_a_g.u_i_q;
                    u_i_br++;
                    u_i_bs++;
                    int var0 = u_od_a_g.u_i_g_d > u_i_bv ? 100 : 50;
                    um_a_80(2, "", UIfc_c.u_i_b_c, var0, 2);
                }
            } else if (u_od_a_g.u_i_g_d >= u_od_a_g.u_i_k_d && !u_z_A) {
                if (u_j_j == 0L) {
                    u_j_j = System.currentTimeMillis() + 3000L;
                }

                if (System.currentTimeMillis() >= u_j_j) {
                    u_z_A = true;
                    um_a_80(3, "", UIfc_c.u_i_b_c, 50, 1);
                }
            }

            if (u_i_bx > 0) {
                u_i_bx = u_i_bx - u_i_l_g;
            } else {
                if ((u_i_bo & 16) != 0 && u_i_by > 0) {
                    um_o_318(u_i_by);
                    u_i_by = 0;
                }

                u_i_bw = -1;
                u_i_bA = -1;
            }
        }
    }

    private static void um_a_80(int var0, String text, int var2, int var3, int var4) {
        if (var4 >= u_i_bw) {
            if (var0 != u_i_bA || u_i_bz > 0) {
                if ((u_i_bo & 16) != 0 && u_i_by > 0) {
                    um_o_318(u_i_by);
                }

                u_i_by = 0;
            }

            u_i_bA = var0;
            u_i_bz = 0;
            u_i_by += var3;
            u_i_bx = var2;
            u_i_bw = var4;
        }
    }

    private static void um_m_309(int var0) {
        switch (u_i_bB) {
            case 0:
                if (!u_z_C) {
                    u_i_bC -= var0;
                    if (u_i_bC < 0) {
                        u_i_bC = 0;
                    }
                }
                break;
            case 1:
                if (u_i_bE > u_i_bC) {
                    u_i_bC = u_i_bC + u_i_bD;
                    if (u_i_bC >= u_i_bE) {
                        u_i_bC = u_i_bE;
                    }
                }
                break;
            case 2:
                if (u_i_bE < u_i_bC) {
                    u_i_bC = u_i_bC - u_i_bD;
                    if (u_i_bC <= u_i_bE) {
                        u_i_bC = u_i_bE;
                    }
                }
        }

        if (u_i_bF > 0) {
            u_i_bF -= var0;
        }
    }

    private static void um_n_315(int var0) {
        u_i_bG = GameEngine.um_a_52(var0);
        u_i_bH = u_i_bG;
    }

    private static void um_o_318(int var0) {
        u_i_bH += var0;
    }

    private static void um_G_13() {
        if (u_i_bH > u_i_bG) {
            u_i_bG = u_i_bG + u_i_bI;
            if (u_i_bG > u_i_bH) {
                u_i_bG = u_i_bH;
            }
        }
    }

    private static void um_H_15() throws Exception {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = u_i_M_g;
        int var5 = u_i_K_g;
        int var6 = u_ai_r[var4] - u_i_L_g;
        int var7 = -u_i_O_g;
        int var8 = -u_i_N_g;
        int var9 = -u_i_I_g;
        int var10 = u_od_a_g.u_i_u * GameEngine.u_as_a_b[512 - (u_ai_r[u_od_a_g.u_i_q] - u_i_L_g) & 2047] >> 12;
        if (u_od_a_g.u_i_q != u_i_M_g) {
            var10 += GameEngine.u_as_a_b[512 - (u_ai_r[u_i_M_g] - u_i_L_g) & 2047] << 10 >> 12;
        }

        var9 -= var10 + u_i_Q_g;
        var0 = u_i_ai_g << 1;
        int var11 = 0;

        int var12;
        for (var12 = 0; var12 < 8; var12++) {
            u_as_f[var12] = 0;
            u_as_g[var12] = 0;
            int var13 = -GameEngine.u_as_a_b[512 - var5 & 2047];
            var11 = GameEngine.u_as_a_b[var5 & 2047] * GameEngine.u_as_a_b[var6 & 2047] >> 12;
            short var14 = GameEngine.u_as_a_b[512 - var6 & 2047];
            u_ai_B[var12] = var4;
            u_ai_C[var12] = var7;
            u_ai_D[var12] = var8;
            u_ai_E[var12] = var9;
            u_ai_F[var12] = var13;
            u_ai_G[var12] = var11;
            u_ai_H[var12] = var14;
            int var15 = var7 - u_i_ai_g;
            int var16 = var8;
            int var17 = var9;
            var7 += var13 >> 2;
            var8 += var11 >> 2;
            var9 += var14 >> 2;
            var1 = var7 - u_i_ai_g;
            var2 = var8;
            var3 = var9;
            u_ai_O[var12] = 0;
            u_ai_I[var12] = 0;
            if (var2 >= 500) {
                if (var16 < 500) {
                    var15 += (var1 - var15) * (500 - var16) / (var2 - var16);
                    var17 += (var3 - var17) * (500 - var16) / (var2 - var16);
                    var16 = 500;
                }

                int var18 = (u_i_H_g << 12) / var16;
                int var19 = u_i_U_g - (var17 * var18 >> 12);
                int var20 = 64 + (var15 * var18 >> 12);
                int var21 = var0 * var18 >> 12;
                var19 = var19 + 1 & -2;
                if (var21 < 22) {
                    var20 += var21 - 22 >> 1;
                    var21 = 22;
                } else if (var21 > 518) {
                    int var22 = var21 - 518;
                    var20 += (var22 >> 1) + var22 * u_i_O_g / (u_i_ai_g << 1);
                    var21 = 518;
                }

                u_ai_M[var12] = var20;
                u_ai_N[var12] = var19;
                u_ai_O[var12] = var21;
                u_ai_I[var12] = var18;
            }

            if (++var4 >= u_i_aq_g) {
                var4 = 0;
            }

            var5 += u_ai_q[var4];
            var6 = u_ai_r[var4] - u_i_L_g;
        }

        u_ai_O[var12] = 0;
        u_ai_I[var12] = 0;
        if (var2 >= 500 && var11 > 0) {
            int var23 = (u_i_H_g << 12) / var2;
            int var24 = u_i_U_g - (var3 * var23 >> 12);
            int var25 = 64 + (var1 * var23 >> 12);
            int var26 = var0 * var23 >> 12;
            var24 = var24 + 1 & -2;
            u_ai_C[var12] = var7;
            u_ai_D[var12] = var8;
            u_ai_E[var12] = var9;
            if (var26 < 22) {
                var25 += var26 - 22 >> 1;
                var26 = 22;
            }

            u_ai_M[var12] = var25;
            u_ai_N[var12] = var24;
            u_ai_O[var12] = var26;
            u_ai_I[var12] = var23;
        }
    }

    private static void um_I_17() {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        boolean var5 = false;
        boolean var6 = false;
        boolean var7 = false;
        int var8 = u_i_M_g;
        u_i_az_g = 160;
        int var9 = 160;
        int var10 = 0 - u_i_bl;
        int var11 = 128;
        int var12 = var10 + 128;
        u_graphics_a.setColor(16711680);
        um_s_326();

        for (int var13 = 0; var13 < 8; var13++) {
            boolean var14 = false;
            boolean var15 = false;
            if (u_ai_O[var13] != 0 && u_ai_O[var13 + 1] != 0) {
                u_ai_J[var13] = var9;
                u_ai_K[var13] = var10;
                u_ai_L[var13] = var11;
                int var16 = u_ai_M[var13];
                int var17 = u_ai_N[var13];
                int var18 = u_ai_O[var13];
                int var19 = u_ai_M[var13 + 1];
                int var20 = u_ai_N[var13 + 1];
                int var21 = u_ai_O[var13 + 1];
                var1 = u_ab_e_g[var8] >> 2 & 3;
                var2 = u_ab_e_g[var8] >> 4 & 3;
                int var22;
                int var23;
                int var24;
                int var25;
                if (var1 <= 0 && var2 <= 0) {
                    var22 = var16;
                    var23 = var19;
                    var24 = var18;
                    var25 = var21;
                } else if (var1 + var2 >= u_b_b_g) {
                    var22 = var16 + (var18 >> 1);
                    var23 = var19 + (var21 >> 1);
                    var24 = 0;
                    var25 = 0;
                } else {
                    int var26 = var18 / u_b_b_g;
                    int var27 = var21 / u_b_b_g;
                    int var28 = var26 * var1;
                    int var29 = var27 * var1;
                    var22 = var16 + var28;
                    var24 = var18 - (var28 + var26 * var2);
                    var23 = var19 + var29;
                    var25 = var21 - (var29 + var27 * var2);
                }

                if (var1 != var3 || var2 != var4) {
                    var5 = false;
                }

                var3 = var1;
                var4 = var2;
                byte var30 = u_ab_i_g[var8];
                if (var17 >= 30 && var20 <= 160) {
                    int var31;
                    if ((var31 = u_ai_D[var13]) > u_i_af_g) {
                        var0 = (var31 - u_i_af_g << 8) / (8192 - u_i_af_g);
                    } else {
                        var0 = 0;
                    }

                    if ((var30 & 192) == 128) {
                        if (!var5) {
                            var6 = (var30 & 1) != 0;
                            var7 = (var30 & 2) != 0;
                        }

                        int var32 = (var8 & 1) == 0 ? u_i_aN : u_i_aO;
                        var32 = blendColors(u_i_ae_g, var32, var0);
                        u_graphics_a.setColor(var32);
                        var31 = u_i_az_g;
                        if (var6) {
                            int var33;
                            int var34;
                            if (var22 < var23) {
                                var33 = var22;
                                var34 = var23;
                            } else {
                                var33 = var23;
                                var34 = var22;
                                if (var22 > var10) {
                                    u_ai_L[var13] = u_ai_L[var13] + (u_ai_K[var13] - var34);
                                    u_ai_K[var13] = var34;
                                }
                            }

                            if (var34 > var12) {
                                var34 = var12;
                            }

                            if (var34 > var10) {
                                if (!var5 || var13 == 0) {
                                    var33 = 0 - u_i_bl;
                                }

                                if (var33 < var10) {
                                    var33 = var10;
                                }

                                u_graphics_a.fillRect(var33, 30, var34 - var33, var31 - 30);
                                var11 += var10 - var34;
                                var10 = var34;
                            }

                            var14 = true;
                        }

                        if (var7) {
                            int var35 = var22 + var24;
                            int var36;
                            if ((var36 = var23 + var25) > var35) {
                                int var37 = var35;
                                var35 = var36;
                                var36 = var37;
                                if (var37 < var12) {
                                    u_ai_L[var13] = var36 - u_ai_K[var13];
                                }
                            }

                            if (var36 < var10) {
                                var36 = var10;
                            }

                            if (var36 < var12) {
                                if (!var5 || var13 == 0) {
                                    var35 = 128 - u_i_bl;
                                }

                                if (var35 > var12) {
                                    var35 = var12;
                                }

                                u_graphics_a.fillRect(var36, 30, var35 - var36, var31 - 30);
                                var11 = var36 - var10;
                            }

                            var15 = true;
                        }

                        var5 = true;
                    }

                    var12 = var10 + var11;
                    if (var17 < var20) {
                        if (var17 < var9) {
                            var9 = var17 + 1;
                        }

                        u_ai_J[var13] = var9;
                    } else if (var17 >= var20) {
                        int var38 = var17;
                        if (var17 >= u_i_az_g) {
                            var38 = u_i_az_g - 2;
                        } else if (var38 >= 160) {
                            var38 = 158;
                        }

                        if (var20 < 30) {
                            var20 = 30;
                        }

                        if (var38 >= var20 && u_ai_L[var13] > 0) {
                            int var39 = (var8 & 1) == 0 ? u_i_ag_g : u_i_ah_g;
                            int var40;
                            int var41 = var40 = blendColors(u_i_ad_g, var39, var0);
                            int var42 = var40;
                            if ((var30 & 192) == 64) {
                                int var43 = var30 & 15;
                                var41 = u_aai_d[var43][0];
                                var41 = blendColors(u_i_ae_g, var41, var0);
                                var42 = u_aai_d[var43][1];
                                var42 = blendColors(u_i_ae_g, var42, var0);
                            }

                            if (!var14) {
                                int var44 = Math.min(Math.max(var22, var23) + 4, var12);
                                if (var10 < var44) {
                                    u_graphics_a.setColor(var41);
                                    u_graphics_a.fillRect(var10, var20, var44 - var10, var17 - var20);
                                }
                            }

                            if (!var15) {
                                int var45 = Math.max(Math.min(var22 + var24, var23 + var25) - 4, var10);
                                if (var12 > var45) {
                                    u_graphics_a.setColor(var42);
                                    u_graphics_a.fillRect(var45, var20, var12 - var45, var17 - var20);
                                }
                            }

                            int var46 = (var19 - var16 << 16) / (var20 - var17 - 1);
                            int var47 = (var21 - var18 << 16) / (var20 - var17 - 1);
                            int var48 = (var16 << 16) + (var38 - var17) * var46;
                            int var49 = (var18 << 16) + (var38 - var17) * var47;
                            var46 <<= 1;
                            var47 <<= 1;
                            if (var1 + var2 < u_b_b_g) {
                                Image[] images = u_aaimage_b[0];

                                while (var38 >= var20) {
                                    int var51;
                                    int var52 = var51 = var49 >> 16;
                                    var51 -= 22;
                                    var51 >>= 3;
                                    int var53;
                                    int var54 = (var53 = images[var51].getWidth()) - var52;
                                    int var55 = (var48 >> 16) - (var54 >> 1);
                                    int var56 = u_as_b_g[var51] * var1;
                                    var55 += var56;
                                    var53 -= var56 + u_as_b_g[var51] * var2;
                                    int var57;
                                    if ((var57 = var55 - u_ai_K[var13]) < 0) {
                                        var53 += var57;
                                        var56 -= var57;
                                        var55 = u_ai_K[var13];
                                    }

                                    if ((var57 = u_ai_K[var13] + u_ai_L[var13] - (var55 + var53)) < 0) {
                                        var53 += var57;
                                    }

                                    if (var53 > 0) {
                                        u_graphics_a.drawRegion(images[var51], var56, 0, var53, 2, 0, var55, var38, 20);
                                    }

                                    var38 -= 2;
                                    var48 -= var46;
                                    var49 -= var47;
                                }

                                u_i_az_g = var38 + 2;
                            } else {
                                u_i_az_g = var20;
                            }
                        }
                    }
                }

                if (++var8 >= u_i_aq_g) {
                    var8 = 0;
                }

                if ((var30 & 32) != 0) {
                    var5 = false;
                }
            } else if (++var8 >= u_i_aq_g) {
                var8 = 0;
            }
        }

        u_ai_K[8] = var10;
        u_ai_L[8] = var11;
    }

    private static void um_p_321(int var0) throws Exception {
        u_z_v = false;
        if (u_ai_q[u_od_a_g.u_i_q] != 0) {
            boolean var1 = false;

            for (int var2 = 1; var2 <= 8; var2++) {
                int var3 = u_ai_q[(u_od_a_g.u_i_q + var2) % u_i_aq_g];
                if (u_ai_q[u_od_a_g.u_i_q] * var3 <= 0) {
                    var1 = true;
                    break;
                }
            }

            if (!var1) {
                u_z_v = true;
            }
        }

        for (int var4 = 0; var4 < u_aod_a.length; var4++) {
            u_aod_a[var4].um_g_268(var0);
        }

        if (!u_z_n_g) {
            u_i_dw = u_i_dw + (var0 * 1000 >> 12) * (u_i_aR + 1);
        }

        u_od_a_g.um_c_222(var0);
        u_od_a_g.um_f_260(var0);
        if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
            u_od_c.um_b_200(var0);
            u_od_c.um_f_260(var0);
            u_od_b_g.um_b_200(var0);
            u_od_b_g.um_f_260(var0);
            int var5;
            if ((var5 = UCls_d.um_a_70(u_od_c.u_i_y, u_od_c.u_i_q, u_od_c.u_i_u, u_od_b_g.u_i_y, u_od_b_g.u_i_q, u_od_b_g.u_i_u)) > 0
                    && u_od_c.u_i_b_d > u_od_b_g.u_i_b_d
                || var5 <= 0 && u_od_c.u_i_b_d <= u_od_b_g.u_i_b_d) {
                int var6 = u_ai_T[u_od_c.u_i_b_d];
                u_ai_T[u_od_c.u_i_b_d] = u_ai_T[u_od_b_g.u_i_b_d];
                u_ai_T[u_od_b_g.u_i_b_d] = var6;
                int var7 = u_od_c.u_i_b_d;
                u_od_c.u_i_b_d = u_od_b_g.u_i_b_d;
                u_od_b_g.u_i_b_d = var7;
            }
        }

        u_od_a_g.um_a_49();
        if (!u_od_a_g.u_z_f && u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
            if (u_od_c.u_z_a_d) {
                u_od_c.um_a_49();
                u_od_c.um_a_50();
            }

            if (u_od_b_g.u_z_a_d) {
                u_od_b_g.um_a_49();
                u_od_b_g.um_a_50();
            }
        }

        label129: {
            if (u_z_D) {
                if (u_z_n_g) {
                    break label129;
                }

                if (u_i_n_g != 4) {
                    if (u_i_n_g == 3) {
                        if (u_i_aS + u_j_f * 1000L < u_ai_j_g[2]) {
                            for (int var8 = 0; var8 < 3; var8++) {
                                int var9 = u_ai_j_g[0 + var8];
                                if (u_i_aS + u_j_f * 1000L <= var9) {
                                    u_i_aR = var8;
                                    break;
                                }
                            }
                        } else {
                            u_i_aR = 3;
                        }

                        if (u_i_y_g != u_i_aR) {
                            u_z_d_g = true;
                        }
                    } else {
                        UCls_d var10 = u_od_c.u_i_b_d > u_od_b_g.u_i_b_d ? u_od_c : u_od_b_g;
                        UCls_d var11;
                        u_i_aR = (var11 = u_od_c.u_i_b_d <= u_od_b_g.u_i_b_d ? u_od_c : u_od_b_g).u_i_b_d;
                        if (var11.u_z_a_d && var11.um_a_92(u_od_a_g) > 0) {
                            u_i_aR++;
                            u_i_aR = var10.u_i_b_d;
                            if (var10.u_z_a_d && var10.um_a_92(u_od_a_g) > 0) {
                                u_i_aR++;
                            }
                        }
                    }
                    break label129;
                }

                if (u_od_c.u_z_a_d) {
                    u_i_aR = 0;
                    if (u_od_c.um_a_92(u_od_a_g) > -100) {
                        u_i_aR++;
                    }
                } else if (u_od_c.um_a_48() <= 0) {
                    u_i_aR = 0;
                } else {
                    u_i_aR = 1;
                }

                if (u_od_b_g.u_z_a_d) {
                    u_i_aR = 0;
                    if (u_od_b_g.um_a_92(u_od_a_g) > -100) {
                        u_i_aR++;
                    }
                    break label129;
                }

                if (u_od_b_g.um_a_48() > 0) {
                    u_i_aR = 1;
                    break label129;
                }
            }

            u_i_aR = 0;
        }

        if (u_i_y_g != u_i_aR) {
            u_i_bo |= 1;
            u_i_y_g = u_i_aR;
        }

        u_i_U_g = 90 + (u_i_aa_g >> 1);
        u_i_P_g = 0;
        u_i_Q_g = u_i_Q_g + (Math.min(Math.max(var0 * 5, 0), 4096) * (u_od_a_g.u_i_w - u_i_Q_g) >> 12);
        u_i_M_g = u_od_a_g.u_i_q;
        u_i_N_g = u_od_a_g.u_i_u - (640 + u_i_J_g);
        if (u_i_N_g < 0) {
            u_i_N_g += 1024;
            u_i_M_g--;
            if (u_i_M_g < 0) {
                u_i_M_g = u_i_M_g + u_i_aq_g;
            }

            u_i_K_g = -(u_ai_q[u_od_a_g.u_i_q] * u_od_a_g.u_i_u) >> 10;
            u_i_O_g = u_od_a_g.u_i_s;
            u_i_O_g = u_i_O_g - (GameEngine.u_as_a_b[512 - u_i_K_g & 2047] << 10 >> 12);
            u_i_O_g = u_i_O_g - (GameEngine.u_as_a_b[512 - (u_i_K_g + u_ai_q[u_od_a_g.u_i_q]) & 2047] * u_od_a_g.u_i_u >> 12);
        } else {
            u_i_K_g = u_ai_q[u_od_a_g.u_i_q] * (1024 - u_od_a_g.u_i_u) >> 10;
            u_i_O_g = u_od_a_g.u_i_s - (GameEngine.u_as_a_b[512 - u_i_K_g & 2047] * u_od_a_g.u_i_u >> 12);
        }

        if (!u_z_r) {
            u_i_O_g = u_i_O_g + u_i_P_g;
        }

        u_i_L_g = u_i_L_g + (Math.min(Math.max(var0 * 3, 0), 4096) * (u_ai_r[u_i_M_g] - u_i_L_g) >> 12);
        u_i_X_g = u_ai_N[u_ai_N.length - 1] - 150;
        um_i_282(var0);
    }

    private static void um_J_19() throws Exception {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        boolean var3 = false;
        u_i_ba = (u_ai_C[3] - u_ai_C[0]) / 10;

        for (int var4 = 7; var4 >= 0; var4--) {
            um_s_326();
            u_graphics_a.clipRect(u_ai_K[var4], 30, u_ai_L[var4], u_ai_J[var4] - 30);
            int var5 = u_ai_B[var4];
            int var6 = u_ai_C[var4];
            int var7 = u_ai_D[var4];
            int var8 = u_ai_E[var4];
            int var9 = u_ai_I[var4];
            int var10;
            if (var7 > u_i_af_g) {
                var10 = (var7 - u_i_af_g << 8) / (8192 - u_i_af_g);
            } else {
                var10 = 0;
            }

            if ((var5 == 0 || var5 == u_i_bQ || var5 == u_i_bR) && var7 > 500) {
                int var11;
                if (var5 == u_i_bQ) {
                    var11 = 65280;
                } else {
                    if (var5 == u_i_bR) {
                    }

                    var11 = 16711680;
                }

                if (var10 > 0) {
                    var11 = blendColors(u_i_ae_g, var11, var10);
                }

                int var12 = u_b_b_g >> 1;
                int var13 = u_ab_e_g[var4] & 3;
                int var14 = u_ab_e_g[var4] >> 2 & 3;
                int var15 = (u_i_ai_g << 1) / u_b_b_g;
                int var16 = u_ai_C[var4] + (var12 - var13) * -var15;
                int var17 = u_ai_C[var4] + (var12 - var14) * var15;
                int var18;
                if ((var18 = u_ai_D[var4]) == 0) {
                    var18 = 1;
                }

                int var19 = GameEngine.um_a_52(u_i_H_g) / var18;
                int var20 = 64 + GameEngine.um_b_198(var16 * var19);
                int var21 = 64 + GameEngine.um_b_198(var17 * var19);
                var18 = u_i_U_g - GameEngine.um_b_198(u_ai_E[var4] * var19);
                int var22;
                if ((var22 = GameEngine.um_b_198(u_ai_G[var4] * 30) + u_ai_D[var4]) == 0) {
                    var22 = 1;
                }

                int var23 = GameEngine.um_a_52(u_i_H_g) / var22;
                int var24 = 64 + GameEngine.um_b_198(var16 * var23);
                int var25 = 64 + GameEngine.um_b_198(var17 * var23);
                var22 = u_i_U_g - GameEngine.um_b_198(u_ai_E[var4] * var23);
                u_graphics_a.setColor(var11);
                int var26;
                byte var27;
                var26 = (var27 = (byte)((var26 = var20 > var21 ? var21 : var20) > var24 ? var24 : var26)) > var25 ? var25 : var27;
                int var28;
                byte var29;
                var28 = (var29 = (byte)((var28 = var20 < var21 ? var21 : var20) < var24 ? var24 : var28)) < var25 ? var25 : var29;
                int var30 = (var18 > var22 ? var18 - var22 : var22 - var18) + 1;
                u_graphics_a.fillRect(var26, var18, var28 - var26, var30);
            }

            if (var5 == 0 && var7 > 500) {
                int var31 = var8 + 800;
                int var32;
                int var33 = (var32 = u_ai_M[var4]) + u_ai_O[var4];
                int var34 = u_i_U_g - (var31 * var9 >> 12);
                u_graphics_a.setColor(0);
                u_graphics_a.drawLine(var32, var34, var32, u_ai_N[var4]);
                u_graphics_a.drawLine(var33, var34, var33, u_ai_N[var4]);
            }

            int var35;
            if ((var35 = u_ab_i_g[var5]) != 0 && (var35 & 192) == 192) {
                int var36;
                int var37;
                int var38;
                if (var4 == 0) {
                    var36 = 0 - u_i_bl;
                    var37 = 128 - u_i_bl;
                    var38 = 30;
                } else {
                    var37 = (var36 = u_ai_M[var4]) + u_ai_O[var4];
                    var38 = u_i_U_g - ((var8 + u_i_aM) * var9 >> 12);
                }

                if (var3) {
                    int var39;
                    int var40;
                    if ((var5 & 1) == 0) {
                        var40 = u_i_aF;
                        var39 = u_i_aG;
                    } else {
                        var40 = u_i_aH;
                        var39 = u_i_aI;
                    }

                    if (var10 > 0) {
                        var40 = blendColors(u_i_ae_g, var40, var10);
                        var39 = blendColors(u_i_ae_g, var39, var10);
                    }

                    int var41 = u_ai_N[var4 + 1];
                    u_graphics_a.setColor(var39);
                    fillRectClipped(var36, var38, var37 - var36, var2 - var38);
                    u_graphics_a.setColor(var40);
                    fillRectClipped(var36, var2, var0 - var36, var41 - var2);
                    fillRectClipped(var1, var2, var37 - var1, var41 - var2);
                }

                var0 = var36;
                var1 = var37;
                var2 = var38;
                var3 = true;
                if ((var35 & 16) != 0) {
                    int var42 = (var37 - var36) * u_i_aK >> 10;
                    int var43 = u_ai_N[var4];
                    int var44 = var38 - (var43 - var38) * u_i_aL / u_i_aM;
                    int var45 = u_i_aJ;
                    if (var10 > 0) {
                        var45 = blendColors(u_i_ae_g, var45, var10);
                    }

                    u_graphics_a.setColor(var45);
                    fillRectClipped(var36 - var42, var44, var42, var43 - var44);
                    fillRectClipped(var37, var44, var42, var43 - var44);
                    fillRectClipped(var36, var44, var37 - var36, var38 - var44);
                    var3 = false;
                }
            }

            var35 = u_as_d_g[var5];

            for (int var46 = 0; var46 < 2; var46++) {
                if (var46 == 1) {
                    var35 = (byte)(u_as_e_g[var5]);
                }

                if (var35 != 0 && var7 > 500) {
                    if ((var35 & '\uf000') == 12288 && var4 != 0 && var4 < 15) {
                        boolean var47 = (var35 & 2048) != 0;
                        int var48 = var35 & 2047;
                        int var49 = 0;

                        for (int var50 = 0; var50 < u_ab_f_g[var48]; var50++) {
                            short[] shorts;
                            if ((shorts = u_aaas_a[var48][var50])[0] == 0) {
                                var49 = shorts[3] + (shorts[2] << 8) + (shorts[1] << 16);
                                if (var10 != 0) {
                                    var49 = blendColors(u_i_ae_g, var49, var10);
                                }
                            } else if (shorts[0] == 1) {
                                int var52;
                                int var53;
                                if (var47) {
                                    var52 = (var53 = -shorts[1] + var6) - shorts[3];
                                } else {
                                    var53 = (var52 = shorts[1] + var6) + shorts[3];
                                }

                                int var54;
                                int var55 = (var54 = shorts[2] + var8) + shorts[4];
                                var52 = 64 + (var52 * var9 >> 12);
                                var53 = 64 + (var53 * var9 >> 12);
                                var55 = u_i_U_g - (var55 * var9 >> 12);
                                var54 = u_i_U_g - (var54 * var9 >> 12);
                                u_graphics_a.setColor(var49);
                                fillRectClipped(var52, var55, var53 - var52, var54 - var55);
                            } else if (shorts[0] == 2) {
                                int var56 = var4 + (shorts[2] >> 14);
                                int var57 = var4 + (shorts[4] >> 14);
                                int var58 = var4 + (shorts[6] >> 14);
                                if (var56 < 8 && var57 < 8 && var58 < 8) {
                                    int var59 = u_ai_I[var56];
                                    int var60 = u_ai_I[var57];
                                    int var61 = u_ai_I[var58];
                                    if (var59 != 0 && var60 != 0 && var61 != 0) {
                                        int var62 = (shorts[2] & 8191) + u_ai_E[var56];
                                        int var63 = (shorts[4] & 8191) + u_ai_E[var57];
                                        int var64 = (shorts[6] & 8191) + u_ai_E[var58];
                                        int var65;
                                        int var66;
                                        int var67;
                                        if (var47) {
                                            var65 = -shorts[1] + u_ai_C[var56];
                                            var66 = -shorts[3] + u_ai_C[var57];
                                            var67 = -shorts[5] + u_ai_C[var58];
                                        } else {
                                            var65 = shorts[1] + u_ai_C[var56];
                                            var66 = shorts[3] + u_ai_C[var57];
                                            var67 = shorts[5] + u_ai_C[var58];
                                        }

                                        var65 = 64 + (var65 * var59 >> 12);
                                        var66 = 64 + (var66 * var60 >> 12);
                                        var67 = 64 + (var67 * var61 >> 12);
                                        var62 = u_i_U_g - (var62 * var59 >> 12);
                                        var63 = u_i_U_g - (var63 * var60 >> 12);
                                        var64 = u_i_U_g - (var64 * var61 >> 12);
                                        u_graphics_a.setColor(var49);
                                        um_a_71(var65, var62, var66, var63, var67, var64);
                                    }
                                }
                            } else if (shorts[0] == 3) {
                                int var68 = var4 + (shorts[2] >> 14);
                                int var69 = var4 + (shorts[4] >> 14);
                                if (var68 <= 8 && var69 <= 8) {
                                    int var70 = u_ai_I[var68];
                                    int var71 = u_ai_I[var69];
                                    if (var70 != 0 && var71 != 0) {
                                        int var72 = (shorts[2] & 8191) + u_ai_E[var68];
                                        int var73 = (shorts[4] & 8191) + u_ai_E[var69];
                                        int var74;
                                        int var75;
                                        if (var47) {
                                            var74 = -shorts[1] + u_ai_C[var68];
                                            var75 = -shorts[3] + u_ai_C[var69];
                                        } else {
                                            var74 = shorts[1] + u_ai_C[var68];
                                            var75 = shorts[3] + u_ai_C[var69];
                                        }

                                        var74 = 64 + (var74 * var70 >> 12);
                                        var75 = 64 + (var75 * var71 >> 12);
                                        var72 = u_i_U_g - (var72 * var70 >> 12);
                                        var73 = u_i_U_g - (var73 * var71 >> 12);
                                        u_graphics_a.setColor(var49);
                                        u_graphics_a.drawLine(var74, var72, var75, var73);
                                    }
                                }
                            }
                        }
                    }

                    if ((var35 & '\uf000') == 8192) {
                        if (var4 >= 7) {
                            continue;
                        }

                        boolean var76 = (var35 & 2048) != 0;
                        int var77 = var35 & 2047;
                        int var78 = u_i_ai_g + u_i_aA_g;
                        short var79 = u_as_h[var77];
                        if (var76) {
                            var78 = -var78 - var79;
                        }

                        int var80 = var78 + var79;
                        int var81 = 64 + ((var6 + var78) * var9 >> 12);
                        int var82 = 64 + ((var6 + var80) * var9 >> 12);
                        int var83 = u_i_U_g - ((var8 + u_as_i[var77]) * var9 >> 12);
                        int var84 = u_i_U_g - (var8 * var9 >> 12);
                        int var85 = u_ai_I[var4 + 1];
                        int var86 = u_ai_E[var4 + 1];
                        int var87 = u_i_U_g - ((var86 + u_as_i[var77]) * var85 >> 12);
                        int var88 = u_i_U_g - (var86 * var85 >> 12);
                        int var89 = blendColors(u_ai_P[var77], 0, u_i_aB_g);
                        if (var10 != 0) {
                            var89 = blendColors(u_i_ae_g, var89, var10);
                        }

                        u_graphics_a.setColor(var89);
                        fillRectClipped(var81, var83, var82 - var81, var84 - var83);
                        int var90 = 64 + ((u_ai_C[var4 + 1] + var80) * var85 >> 12);
                        int var91 = 64 + ((u_ai_C[var4 + 1] + var78) * var85 >> 12);
                        if (var90 > var82) {
                            var89 = blendColors(u_ai_P[var77], 16777215, u_i_aD);
                            if (var10 != 0) {
                                var89 = blendColors(u_i_ae_g, var89, var10);
                            }

                            u_graphics_a.setColor(var89);
                            um_a_71(var82, var83, var90, var87, var82, var84);
                            um_a_71(var90, var87, var82, var84, var90, var88);
                        } else {
                            var89 = blendColors(u_ai_P[var77], 0, u_i_aC_g);
                            if (var10 != 0) {
                                var89 = blendColors(u_i_ae_g, var89, var10);
                            }

                            u_graphics_a.setColor(var89);
                            um_a_71(var91, var87, var81, var83, var91, var88);
                            um_a_71(var81, var83, var91, var88, var81, var84);
                        }
                    }

                    if (u_z_E && (var35 & '\uf000') == 4096) {
                        boolean var92 = (var35 & 2048) != 0;
                        int var93 = var35 & 2047;
                        int var94 = u_as_c_g[var93];
                        if ((var93 = u_ab_h_g[var93] & 255) == 1 && u_i_as_g == 0) {
                            continue;
                        }

                        var94 += var6;
                        int var95 = u_ai_t[var93] + var8;
                        int var96 = Math.min(4096, (640 + u_i_J_g << 12) / var7);
                        var94 = 64 + (var94 * var9 >> 12);
                        int var97 = u_i_U_g - (var95 * var9 >> 12);
                        int var98 = um_b_198(var35 & 2047);
                        if (u_ai_v[var98] == 0) {
                            um_a_68(16 + var93, var96, var94, var97, var92 ? 1 : 0);
                        }
                    }

                    if (u_z_G && (var35 & '\uf000') == 16384) {
                        boolean var99 = (var35 & 2048) != 0;
                        int var100 = var35 & 2047;
                        int var101 = u_as_c_g[var100];
                        var100 = u_ab_h_g[var100] & 255;
                        var101 += var6;
                        int var102 = u_ai_t[var100] + var8;
                        int var103 = Math.min(4096, (640 + u_i_J_g << 12) / var7);
                        var101 = 64 + (var101 * var9 >> 12);
                        int var104 = u_i_U_g - (var102 * var9 >> 12);
                        int var105 = um_c_221(var35 & 2047);
                        if (u_ai_y[var105] == 0) {
                            um_a_68(16 + var100, var103, var101, var104, var99 ? 1 : 0);
                        }
                    }
                }
            }

            if (var4 <= 12) {
                Object obj = null;
                obj = u_aaod_a[var4];
                short var107 = u_as_f[var4];

                for (int var108 = 0; var108 < var107; var108++) {
                    ((UCls_d)((Object[])obj)[var108]).um_b_195();
                }
            }
        }

        um_s_326();
    }

    private static void um_K_21() throws Exception {
        um_H_15();
        um_s_326();
        um_I_17();
        um_s_326();
        u_oa_c.um_a_149(AnimatedSprite.u_ai_d, 0, 0, 0, 0);
        int var0 = AnimatedSprite.u_ai_d[3] - AnimatedSprite.u_ai_d[1];
        int var1;
        if ((var1 = u_i_X_g + var0) > u_i_az_g) {
            var0 = u_i_az_g - u_i_X_g;
            var1 = u_i_az_g;
        }

        if (u_ai_L[8] > 0) {
            um_s_326();
            if (u_i_bm > 0) {
                u_graphics_a.setColor(u_i_ab_g);
                u_graphics_a.fillRect(0 - u_i_bl, 30 - u_i_bm, 128, u_i_bm);
            } else if (u_i_bm < 0) {
                u_graphics_a.setColor(u_i_am_g);
                u_graphics_a.fillRect(0 - u_i_bl, 160, 128, -u_i_bm);
            }

            u_graphics_a.clipRect(u_ai_K[8], 30, u_ai_L[8], 130);
            if (var0 > 0) {
                um_s_326();
                u_graphics_a.setColor(u_i_ab_g);
                u_graphics_a.clipRect(0, u_i_X_g, 128, var0);
                u_oa_c.um_a_115(u_graphics_a, 0, 0 - AnimatedSprite.u_ai_d[0], u_i_X_g + 150, 0);
                u_graphics_a.setClip(u_ai_K[8], 30, u_ai_L[8], 130);
            }

            if (var1 < u_i_az_g) {
                u_graphics_a.setColor(u_i_ad_g);
            }
        }

        if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
            um_b_210(u_od_c);
            um_b_210(u_od_b_g);
        }

        um_b_210(u_od_a_g);

        for (int var2 = 0; var2 < u_aod_a.length; var2++) {
            um_a_93(u_aod_a[var2]);
        }

        um_J_19();
        if (!u_z_t && (u_od_a_g.u_i_f_d > 1 || (u_od_a_g.um_b_201(2) || u_od_a_g.um_b_201(1)) && u_od_a_g.u_i_g_d != 0)) {
            um_s_326();
            um_c_227(1, 31, 126, 128);

            for (int var3 = 0; var3 < 55; var3++) {
                int var4 = GameEngine.u_as_a_b[512 - u_aai_e[var3][0] & 2047] << 4;
                int var5 = GameEngine.u_as_a_b[u_aai_e[var3][0] & 2047] << 4;
                int var6 = (60 - u_i_aa_g + u_aai_e[var3][1]) / 10;
                if (u_aai_e[var3][0] >= 624 && u_aai_e[var3][0] <= 1416) {
                    u_graphics_a.setColor(u_i_ak_g);
                } else {
                    u_graphics_a.setColor(u_i_al_g);
                }

                u_graphics_a.drawLine(
                    64 + (var4 * 4 >> 12), 90 + u_i_aa_g + (var5 * 4 >> 12), 64 + u_i_ba + (var4 * var6 >> 12), 90 + u_i_aa_g + (var5 * var6 >> 12)
                );
            }
        }
    }

    private static void um_a_93(UCls_d var0) {
        if (var0.u_z_a_d) {
            int var1;
            if ((var1 = var0.u_i_q + 1 - u_ai_B[0]) < 0) {
                var1 += u_i_aq_g;
            }

            if ((var1 < 7 || var1 == 7 && var0.u_i_u < u_i_N_g) && var0.um_a_56(var1)) {
                short var2 = u_as_f[var1];
                UCls_d[] var3 = u_aaod_a[var1];
                int var4 = 0;
                if (var2 < var3.length) {
                    while (var4 < var2 && var3[var4].u_i_u >= var0.u_i_u) {
                        var4++;
                    }

                    for (int var5 = var2; var5 > var4; var5--) {
                        var3[var5] = var3[var5 - 1];
                    }

                    var3[var4] = var0;
                    u_as_f[var1]++;
                }
            }
        }
    }

    private static void um_b_210(UCls_d var0) {
        if (var0.u_z_a_d) {
            int var1;
            if ((var1 = var0.u_i_q - u_ai_B[0]) < 0) {
                var1 += u_i_aq_g;
            }

            if ((var1 < 7 || var1 == 7 && var0.u_i_u < u_i_N_g) && var0.um_a_56(var1)) {
                short var2 = u_as_f[var1];
                UCls_d[] var3 = u_aaod_a[var1];
                int var4 = 0;
                if (var2 < var3.length) {
                    while (var4 < var2 && var3[var4].u_i_u >= var0.u_i_u) {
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

    private static void um_L_23() throws Exception {
        if (u_z_I) {
            u_i_ce = u_i_as_g;
        }

        u_i_H_g = 128;
        u_i_I_g = 280;
        u_i_aa_g = 0;
        u_z_Q = false;
        u_z_n_g = false;

        for (int var0 = 0; var0 < 2; var0++) {
            u_aod_b[var0].u_z_a_d = false;
        }

        if (u_z_D && u_i_n_g != 3) {
            u_od_c.u_z_a_d = false;
            u_od_b_g.u_z_a_d = false;
        }

        if (u_i_n_g != 1 && u_i_n_g != 0 && u_i_n_g != 6) {
            u_od_a_g.um_a_67(0, u_i_aq_g - 12, 512, 0);
        } else if (u_i_n_g == 1) {
            if (u_i_ce >= 2) {
                u_od_a_g.um_a_67(0, u_i_aq_g - 12, 1023, 0);
            } else if (u_i_ce == 1) {
                u_od_a_g.um_a_67(0, u_i_aq_g - 12, 1023, 0);
            } else if (u_i_ce == 0) {
                u_od_a_g.um_a_67(0, u_i_aq_g - 2, 512, 0);
            }
        } else {
            u_od_a_g.um_a_67(0, u_i_aq_g - 12, 1023, 0);
        }

        u_od_a_g.u_i_m = 0;
        u_od_a_g.u_i_n = 0;
        u_od_a_g.u_z_a_d = true;
        UCls_d.u_i_L = 0;
        UCls_d.u_i_W = -1;
        u_i_K_g = 0;
        u_i_L_g = 0;
        u_i_M_g = u_od_a_g.u_i_q;
        u_i_N_g = u_od_a_g.u_i_u - 640;
        u_i_O_g = u_od_a_g.u_i_s;
        u_i_P_g = 0;
        u_i_R_g = 0;
        u_i_S_g = 0;
        if (u_i_N_g < 0) {
            u_i_N_g += 1024;
            u_i_M_g--;
            if (u_i_M_g < 0) {
                u_i_M_g = u_i_M_g + u_i_aq_g;
            }
        }

        u_i_U_g = 90;
        u_i_u_g = 1024;
        u_i_t_g = 0;
        u_i_aT = 0;
        u_i_aU = 0;
        u_i_aV = 0;
        u_z_t = false;
        u_i_O_g = u_od_a_g.u_i_s;

        for (int var1 = 0; var1 < 5; var1++) {
            if (var1 < 3) {
                UCls_d.u_aai_a_d[var1][1] = 30 * u_i_at_g >> 7;
            } else {
                UCls_d.u_aai_a_d[var1][1] = 20 * u_i_at_g >> 7;
            }

            UCls_d.u_aai_a_d[var1][0] = UCls_d.u_aai_a_d[var1][1];
        }

        if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6)) {
            UCls_d.um_e_245();
        }

        if (u_i_n_g == 4) {
            u_i_aR = 1;
        } else if (u_i_n_g == 3) {
            u_i_aR = 0;
        } else {
            u_i_aR = u_i_ce;
        }

        u_i_bp = u_i_aR;
        randomizeSpeedLines();
        u_j_e = 0L;

        for (int var2 = 0; var2 < u_ai_k_g.length; var2++) {
            u_ai_k_g[var2] = 0;
        }

        u_od_a_g.u_i_f_d = 0;
        UCls_d.u_i_R = 1;
        if (u_i_n_g == 4) {
            u_i_aY = 20;
        }

        if (u_i_n_g == 3 || u_i_n_g == 4 || u_i_n_g == 2 || u_i_n_g == 5) {
            u_od_a_g.um_a_67(0, u_i_aq_g - 2, 1023, 0);
            u_od_a_g.u_i_g_d = 68266;
            u_j_f = 0L;
            u_od_a_g.u_i_f_d = 0;
        }

        u_i_aS = 0;
        u_z_r = false;

        for (int var3 = 0; var3 < 1; var3++) {
            u_ai_n[0] = 0;
        }

        u_i_B_g = 0;
        u_i_C_g = 0;
        u_i_X_g = u_i_W_g;
        UCls_d.um_c_219();
        u_i_E_g = 0;
        u_z_s = false;
        u_i_v_g = u_i_u_g;
        u_i_x_g = u_i_u_g;
        u_i_w_g = u_i_u_g;
        u_i_y_g = u_i_aR;
        u_i_A_g = UIfc_c.u_i_a_c;
        u_i_J_g = 0;
        um_r_324();
        u_i_bc = 0;
        u_i_T_g = 0;
        u_i_Q_g = 0;
        UCls_d.u_i_M = 0;
        UCls_d.u_i_aa = 0;
        u_z_v = false;
        u_i_bQ = -1;
        u_i_bR = -1;
        u_i_bW = 0;
    }

    private static void um_M_25() {
        for (int var0 = 0; var0 < u_aaj_a.length; var0++) {
            u_aaj_a[var0][0] = 0L;
            u_aaj_a[var0][1] = 0L;
        }
    }

    private static void um_q_323(int var0) {
        u_aaj_a[var0][0] = System.currentTimeMillis();
    }

    private static void um_r_325(int var0) {
        long var1 = System.currentTimeMillis();
        u_aaj_a[var0][1] = u_aaj_a[var0][1] + (var1 - u_aaj_a[var0][0]);
    }

    private static void um_N_27() throws Exception {
        um_q_323(3);
        if ((u_i_bJ != u_i_n_g || u_i_bK != u_i_bN && u_i_n_g == 1) && u_i_h_g >= 100) {
            u_i_bJ = u_i_n_g;
            String text = null;
            switch (u_i_n_g) {
                case 0:
                    text = "Game mode: NORMAL";
                    break;
                case 1:
                    u_i_bK = u_i_bN;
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
        if (u_z_g_g) {
            u_i_l_g = 273;
        } else {
            u_i_l_g = (u_i_g_g << 12) / 1000;
        }

        if (u_i_h_g >= 100 && (u_z_g_g || u_ab_a_g[18] > 0)) {
            if (u_z_g_g && u_z_n_g) {
                u_i_cb = 0;
            }

            GameEngine.um_f_260(0);
            if (u_i_n_g != 2 && u_i_n_g != 3 && u_i_n_g != 4 && u_i_n_g != 5 && u_i_n_g != 6 || u_i_h_g != 100 || !u_z_n_g || u_i_ca <= 2) {
                u_i_k_g = u_i_h_g;
                u_z_h_g = true;
                um_d_236(44);
            }

            um_e_245();
        }

        switch (u_i_h_g) {
            case 0:
                if (u_b_a_g == 0) {
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(0, 0, 128, 160);
                    um_a_76(-1, -1, false);
                    if (GameEngine.u_ai_d_b[0] < 6) {
                        GameEngine.um_c_219();
                    }

                    u_b_a_g++;
                    GloftSORA.u_gloftSORA_a.destroyApp(true);
                    u_b_a_g++;
                    u_b_a_g++;
                } else if (u_b_a_g == 1) {
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (!GameEngine.um_a_56(0)) {
                        u_b_a_g++;
                    }
                } else if (u_b_a_g > 2) {
                    u_i_h_g = -1;
                }
                break;
            case 1:
                u_graphics_a.setColor(0);
                u_graphics_a.fillRect(0, 0, 128, 160);
                u_aimage_b_g = new Image[20];
                if (u_b_a_g == 1) {
                    um_i_280();
                    GameEngine.um_a_98("/4");
                    u_image_b_g = GameEngine.um_a_54(0);
                    GameEngine.um_a_49();
                    u_j_d = 0L;
                    um_d_236(2);
                }

                u_b_a_g++;
                break;
            case 2:
                int width = u_image_b_g.getWidth();
                int height = u_image_b_g.getHeight() >> 1;
                um_b_206(0, 0, 128, 160);
                u_graphics_a.setColor(16777215);
                fillRectClipped(0, 0, 128, 160);
                um_b_206(128 - width >> 1, 160 - height >> 1, width, height);
                if (!u_z_j_g) {
                    u_graphics_a.drawImage(u_image_b_g, 128 - width >> 1, 160 - height >> 1, 20);
                } else {
                    u_graphics_a.drawImage(u_image_b_g, 128 - width >> 1, (160 - height >> 1) - height, 20);
                }

                switch (u_i_F_g) {
                    case 1:
                        um_aB_155();
                        InGamePromotion.initialize(GloftSORA.u_gloftSORA_a, GloftSORA.u_og_a, 128, 160);
                        break;
                    case 2:
                        GameEngine.um_a_98("/1");
                        break;
                    case 3:
                        GameEngine.um_a_64(0, -1, -1);
                        break;
                    case 4:
                        um_m_307();
                        GameEngine.um_a_49();
                        break;
                    case 5:
                        GameEngine.um_a_98("/3");
                        break;
                    case 6:
                        GameEngine.um_c_222(2);
                        if (u_str_k == null || u_str_l == null) {
                            u_str_k = GameEngine.um_a_53(10);
                            u_str_k = u_str_k.toUpperCase();
                            u_str_l = GameEngine.um_a_53(11);
                            u_str_l = u_str_l.toUpperCase();
                        }

                        GameEngine.um_a_49();
                    case 7:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    default:
                        break;
                    case 8:
                        GameEngine.um_a_98("/5");
                        u_aoa_a[37] = loadSpriteSimple(37, true, 0, -1);
                        break;
                    case 9:
                        um_b_204(0, 0);
                        u_aoa_b[0].um_a_67(1, 0, -1, -1);
                        u_aoa_b[0].um_a_67(2, 0, -1, -1);
                        u_aoa_b[0].um_a_67(3, 0, -1, -1);
                        u_aoa_b[0].um_a_49();
                }

                u_j_d = u_j_d + u_i_l_g;
                if (u_i_F_g <= 13) {
                    u_i_F_g++;
                } else if (u_j_d > 8192L) {
                    if (!u_z_j_g) {
                        u_z_j_g = true;
                        u_j_d = 0L;
                    } else {
                        u_str_a_g = GameEngine.um_a_53(9);
                        um_a_59(12, 51);
                        u_image_b_g = null;
                        u_j_d = System.currentTimeMillis() + 6000L;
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
                u_ab_c_g = new byte[20];
                u_ab_c_g[0] = 0;
                u_ab_c_g[11] = 21;
                u_ab_c_g[12] = 32;
                u_ab_c_g[13] = 23;
                u_ab_c_g[14] = 24;
                u_ab_c_g[15] = 25;
                u_ab_c_g[3] = 21;
                u_ab_c_g[5] = 23;
                u_ab_c_g[6] = 25;
                u_ab_c_g[7] = 24;
                u_ab_c_g[9] = 32;
                u_ab_c_g[16] = 0;
                u_ab_c_g[18] = 25;
                u_ab_c_g[19] = 26;
                um_p_320();
                InGamePromotion.um_a_99(u_str_a_g, 0);
                boolean var6 = false;
                u_z_k_g = false;
                um_k_294();
                um_d_236(6);
                break;
            case 6:
            case 8:
                byte var7 = 0;

                for (int var8 = 0; var8 != u_ab_c_g.length; var8++) {
                    if (u_ab_a_g[var8] < 0) {
                        var7 = u_ab_c_g[var8];
                    }
                }

                InGamePromotion.paint(u_graphics_a);
                if (InGamePromotion.um_a_56(var7)) {
                    u_ab_c_g = null;
                    um_a_59(12, 18);
                }
                break;
            case 12:
                u_graphics_a.setColor(16755200);
                u_graphics_a.setClip(0, 0, 128, 160);
                u_graphics_a.fillRect(0, 0, 128, 160);
                GameEngine.um_c_219();
                if (u_b_a_g == 0) {
                    if (u_i_j_g != 51) {
                        um_Z_47();
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 128, 160);
                        u_graphics_a.fillRect(0, 0, 128, 160);
                    }

                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    if (u_i_j_g != 51) {
                        um_Z_47();
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 128, 160);
                        u_graphics_a.fillRect(0, 0, 128, 160);
                    }

                    u_i_G_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_i_j_g != 51) {
                        um_d_241(64, 154, u_i_F_g, u_i_j_g == 59 ? 30 : 21);
                    } else {
                        u_graphics_a.setColor(0);
                        u_graphics_a.setClip(0, 0, 128, 160);
                        u_graphics_a.fillRect(0, 0, 128, 160);
                        u_aoa_b[0].um_a_55(1);
                        u_i_bL = u_i_bL + u_i_l_g;
                        if (u_i_bL < 4096) {
                            u_aoa_b[0].um_a_120(u_graphics_a, u_str_k, 64, 80, 3);
                        } else {
                            u_aoa_b[0].um_a_120(u_graphics_a, u_str_l, 64, 80, 3);
                        }
                    }

                    if (u_z_w) {
                        if (um_d_234() && System.currentTimeMillis() >= u_j_d && u_i_bL >= 8192) {
                            um_e_245();
                            um_g_266();
                            u_j_d = 0L;
                        }
                    } else if (um_b_196()) {
                        if (u_i_j_g == 59) {
                            if ((u_z_o || !um_a_130(true)) && (!u_z_o || !um_b_217(true))) {
                                break;
                            }
                        } else if (u_i_j_g != 51 && u_i_j_g != 20) {
                            GameEngine.um_a_65(0, 0, 1);
                        }

                        if (u_i_j_g != 51) {
                            u_z_m_g = true;
                        }

                        um_e_245();
                        um_g_266();
                        u_aoa_a[8].um_a_67(0, 0, -1, -1);
                        u_aoa_a[8].um_a_49();
                    }
                }
                break;
            case 13:
                GameEngine.um_c_219();
                if (u_b_a_g == 0) {
                    um_Z_47();
                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    um_Z_47();
                    u_i_G_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_z_d_g) {
                        System.gc();
                        u_i_F_g = 0;
                        u_i_G_g = 0;
                        u_z_d_g = false;
                    }

                    um_d_241(64, 154, u_i_F_g, 14);
                    if (um_a_130(false)) {
                        um_e_245();
                        um_g_266();
                    }
                }
                break;
            case 14:
                GameEngine.um_c_219();
                if (u_b_a_g == 0) {
                    um_Z_47();
                    u_b_a_g = 1;
                } else if (u_b_a_g == 1) {
                    um_Z_47();
                    u_i_G_g = 0;
                    u_b_a_g++;
                } else if (u_b_a_g == 2) {
                    if (u_z_d_g) {
                        System.gc();
                        u_i_F_g = 0;
                        u_i_G_g = 0;
                        u_z_d_g = false;
                    }

                    um_d_241(64, 154, u_i_F_g, 9);
                    if (um_b_217(false)) {
                        um_e_245();
                        um_g_266();
                    }
                }
                break;
            case 15:
                u_oa_a_g = null;
                um_Z_47();
                um_p_320();
                um_g_266();
                break;
            case 17:
                um_b_206(0, 0, 128, 160);
                if (u_i_f_g % 8 == 0 || u_i_f_g % 8 == 4 || u_z_d_g) {
                    int[] ints = new int[4];
                    u_oa_a_g.um_a_149(ints, 0, 0, 0, 0);
                    u_oa_a_g.um_a_115(u_graphics_a, 0, -ints[0], -ints[1], 0);
                }

                if (u_i_f_g % 8 == 0 || u_z_d_g) {
                    u_aoa_b[0].um_a_55(2);
                    um_a_69(19, 0, 64, 110, 33);
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    if (u_oa_a_g != null) {
                        u_oa_a_g.um_b_195();
                        u_oa_a_g = null;
                    }

                    um_d_236(18);
                    um_e_245();
                }

                u_z_d_g = false;
                break;
            case 18:
                try {
                    um_u_331(0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 40:
                if (u_z_o && u_i_n_g == 0) {
                    u_i_aZ = u_i_db;
                    u_z_E = true;
                    u_z_G = true;
                    u_z_F = false;
                    u_z_D = true;
                    u_i_as_g = 5;
                    u_i_n_g = 0;
                } else {
                    label1389: {
                        if (u_i_n_g != 3) {
                            if (u_i_n_g == 1) {
                                u_i_aZ = 0;
                                u_z_E = true;
                                u_z_G = true;
                                u_z_F = false;
                                u_z_D = true;
                                u_i_as_g = 5;
                                u_i_n_g = 1;
                                break label1389;
                            }

                            if (u_i_n_g == 6) {
                                u_i_aZ = 0;
                                u_z_E = true;
                                u_z_G = true;
                                u_z_F = false;
                                u_z_D = true;
                                u_i_as_g = 5;
                                u_i_n_g = 6;
                                break label1389;
                            }
                        }

                        u_i_aZ = 0;
                        u_z_E = true;
                        u_z_G = true;
                        u_z_F = false;
                        u_z_D = false;
                        u_i_as_g = 0;
                    }
                }

                if (u_i_n_g != 1) {
                    um_R_35();
                }

                if (GameEngine.u_ai_d_b[0] == 0 || !GameEngine.um_a_56(0)) {
                    GameEngine.um_f_260(0);
                }

                u_ab_d_g[1] = (byte)u_i_bU;
                u_ab_d_g[0] = (byte)u_i_cF;
                u_ab_d_g[2] = 0;
                u_ab_d_g[5] = (byte)((u_ab_d_g[5] + 1) % 3);
                byte var11 = u_ab_d_g[1];
                byte var12 = u_ab_d_g[2];
                u_ai_j_g[0] = u_aaai_a[var11][var12][6];
                u_ai_j_g[1] = u_aaai_a[var11][var12][7];
                u_ai_j_g[2] = u_aaai_a[var11][var12][8];
                if (u_i_aZ <= 0) {
                    u_i_aZ = u_aaai_a[var11][var12][9];
                }

                u_i_at_g = u_aaai_a[var11][var12][5];
                u_str_d_g = GameEngine.um_a_53(u_aai_a_g[var11][1]);
                u_ai_X = new int[u_i_aZ];
                u_i_bY = 0;
                boolean var13 = false;
                um_Z_47();
                u_i_G_g = 0;
                um_a_59(15, 41);
                break;
            case 41:
                GameEngine.um_c_219();
                if (u_z_g_g) {
                    um_d_241(64, 154, u_i_F_g, 23);
                }

                if (u_b_a_g == 0) {
                    if (u_i_G_g == 0) {
                        um_d_241(64, 154, u_i_F_g, 23);
                        u_b_a_g++;
                        u_i_G_g = 0;
                    }
                } else {
                    um_d_241(64, 154, u_i_F_g, 23);
                    if (um_c_220()) {
                        u_aoa_a[56].um_a_67(0, 0, -1, -1);
                        u_aoa_a[56].um_a_49();
                        um_d_236(103);
                        u_graphics_a.setColor(u_i_ab_g);
                        u_graphics_a.setClip(0, 0, 128, 160);
                        u_graphics_a.fillRect(0, 0, 128, 160);
                        u_z_e_g = true;
                    }
                }
                break;
            case 42:
                if (u_aoa_a[37] == null) {
                    u_graphics_a.setColor(16755200);
                    um_a_76(-1, -1, false);
                    boolean var14 = false;
                    boolean var15 = false;
                    um_Z_47();
                }

                if (u_aoa_a[37] != null) {
                    um_Z_47();
                }

                if (u_b_a_g == 1) {
                    um_q_322();
                    if (u_aoa_a[37] == null) {
                        GameEngine.um_a_98("/5");
                        um_a_84(37, true);
                        GameEngine.um_a_49();
                    }

                    u_str_d_g = null;
                    if (u_i_j_g == 40) {
                        um_d_236(40);
                        u_i_j_g = -1;
                        GameEngine.um_a_98("/3");
                        GameEngine.um_c_222(0);
                        GameEngine.um_a_49();
                    } else if (!u_z_n_g) {
                        um_a_59(12, 18);
                    } else {
                        um_a_59(12, 59);
                    }

                    if (u_aoa_a[37] == null) {
                        GameEngine.um_a_98("/5");
                        um_a_84(37, true);
                        u_aoa_a[37].um_a_49();
                    }
                } else if (!GameEngine.um_a_56(0)) {
                    u_b_a_g++;
                }
                break;
            case 43:
                um_Q_33();
                um_a_76(-1, -1, false);
                if (u_z_g_g) {
                    um_d_236(44);
                    um_e_245();
                } else {
                    boolean var16 = false;
                    um_d_236(u_i_k_g);
                    um_e_245();
                }
                break;
            case 44:
                um_P_31();
                break;
            case 45:
                um_a_76(17, 16, false);
                if (u_z_d_g) {
                    if (u_z_g_g || u_z_h_g) {
                        um_K_21();
                        um_t_328();
                    }

                    u_ai_i_g[1] = 0;
                    u_az_a_g[1] = true;
                    u_z_d_g = false;
                }

                um_b_206(0, 0, 128, 160);
                var3 = um_a_66(2, 0, 17, 16);
                var3 += 6;
                if (u_ai_i_g[0] == 4) {
                }

                u_aoa_b[0].um_a_55(1);
                um_a_69(11, 0, 70, var3, 3);
                var3 += 18;
                u_aoa_b[0].um_a_55(1);

                for (int var17 = 0; var17 < 2; var17++) {
                    if (var17 == u_ai_i_g[1]) {
                        u_aoa_b[0].um_a_55(2);
                    } else {
                        u_aoa_b[0].um_a_55(1);
                    }

                    um_a_69(var17 == 0 ? 13 : 14, 0, 64, var3 + 12 * var17, 3);
                }

                u_az_a_g[1] = false;
                if (u_ab_a_g[19] > 0) {
                    um_d_236(44);
                } else {
                    if (u_ai_i_g[0] == 1 && u_ai_i_g[1] != 0) {
                        u_z_m_g = false;
                    } else {
                        u_z_m_g = true;
                    }

                    if (um_a_74(1, 2, 11, 12, true)) {
                        u_z_m_g = true;
                        if (u_ai_i_g[1] == 0) {
                            um_d_236(44);
                        } else {
                            u_z_Q = false;
                            u_z_n_g = false;
                            if (u_ai_i_g[0] == 4) {
                                um_d_236(42);
                            } else if (u_ai_i_g[0] == 5) {
                                um_d_236(0);
                            } else if (u_ai_i_g[0] == 1) {
                                u_i_dw = 0;
                                u_i_dr = 0;
                                u_i_ds = 0;
                                u_i_dv = 0;
                                u_i_du = 0;
                                u_ai_X[0] = 0;
                                u_od_a_g.u_i_ae = -1;
                                um_L_23();
                                um_a_76(-1, -1, false);
                                u_i_bo = 0;
                                um_S_37();
                                um_e_251(u_i_cD, u_i_cE);
                                if (u_i_n_g == 1) {
                                    u_i_bW = 0;
                                }

                                um_d_236(103);
                                u_z_e_g = true;
                            }
                        }
                    }
                }
                break;
            case 46:
                if (u_z_d_g) {
                    GameEngine.um_f_260(0);
                    um_K_21();
                    u_ai_i_g[1] = 1;
                    u_az_a_g[1] = true;
                    u_z_d_g = false;
                }

                if (u_az_a_g[1]) {
                    um_b_206(0, 0, 128, 160);
                    var3 = um_a_66(3, 0, -1, 16);
                    var3 += 14;
                    um_a_76(-1, 16, false);
                    um_a_146(um_a_142(GameEngine.um_b_202(28), 0, 128), 0, 64, var3, 3);
                    var3 += 18;

                    for (int var18 = 0; var18 < 2; var18++) {
                        if (var18 == u_ai_i_g[1]) {
                            u_aoa_a[36].um_a_115(u_graphics_a, 0, 30, var3 + -4 + 12 * var18, 0);
                            u_aoa_b[0].um_a_55(2);
                        } else {
                            u_aoa_b[0].um_a_55(1);
                        }

                        um_a_69(var18 == 0 ? 13 : 14, 0, 64, var3 + 12 * var18, 3);
                    }

                    u_az_a_g[1] = false;
                }

                u_z_m_g = u_ai_i_g[1] == 0;
                if (um_a_74(1, 2, 11, 12, true)) {
                    u_z_m_g = true;
                    if (u_ai_i_g[1] == 0) {
                        um_d_236(42);
                    } else {
                        um_L_23();
                        um_d_236(103);
                        u_z_e_g = true;
                    }
                }
                break;
            case 47:
                if (u_z_d_g) {
                    um_a_76(17, -1, false);
                    if (u_z_h_g) {
                        u_ai_i_g[1] = 0;
                    }

                    if (u_z_g_g || u_z_h_g) {
                        um_K_21();
                        um_t_328();
                    }

                    u_az_a_g[1] = true;
                    u_z_d_g = false;
                }

                if (u_az_a_g[1]) {
                    byte[] bytes = null;
                    if (u_ai_i_g[1] == 0) {
                        bytes = GameEngine.um_b_202(22);
                    }

                    bytes = um_a_142(bytes, 0, 103);
                    var2 = 0;

                    for (int var20 = 0; var20 < bytes.length; var20++) {
                        if (bytes[var20] == 10) {
                            var2++;
                        }
                    }

                    u_z_d_g = true;
                    u_z_d_g = false;
                    um_b_206(0, 0, 128, 160);
                    var3 = um_a_66(var2, 0, 17, -1);
                    var3 += 6;
                    u_aoa_b[0].um_a_55(1);
                    um_a_69(u_ai_a_g[u_ai_i_g[0]], 0, 64, var3 + 0, 3);
                    var3 += 12 * var2 / 2 + 12;
                    u_aoa_b[0].um_a_55(1);
                    um_a_144(bytes, 0, 6, var3, 6);
                    u_az_a_g[1] = false;
                }

                int var21 = u_i_f_g % 6 - 3;
                int var22 = u_aoa_a[36].um_c_221(1);
                int var23 = u_aoa_a[36].um_b_198(0);
                var21 = var21 > 0 ? var21 : -var21;
                u_graphics_a.setColor(0);
                if (u_ai_i_g[1] >= 1) {
                    u_graphics_a.fillRect(0, 80 - var22, var23 * 2, 3 * var22);
                    u_aoa_a[36].um_a_115(u_graphics_a, 1, 12 - var21, 80, 1);
                }

                if ((u_ab_a_g[13] < 0 || u_ab_a_g[5] < 0) && u_ai_i_g[1] >= 1) {
                    u_ai_i_g[1]--;
                    u_az_a_g[1] = true;
                }

                if ((u_ab_a_g[14] < 0 || u_ab_a_g[7] < 0) && u_ai_i_g[1] < 0) {
                    u_ai_i_g[1]++;
                    u_az_a_g[1] = true;
                }

                if (u_ab_a_g[19] > 0) {
                    um_h_273();
                }
                break;
            case 51:
                try {
                    um_ad_171();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 52:
                try {
                    um_aA_154();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
            case 57:
                um_W_44();
                break;
            case 59:
                um_s_327(0);
                break;
            case 60:
                um_aK_164();
                break;
            case 61:
                um_aL_165();
                break;
            case 62:
                um_O_29();
                break;
            case 65:
                try {
                    um_I_18(0);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                break;
            case 66:
                try {
                    um_C_6(0);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
                break;
            case 67:
                try {
                    um_G_14(0);
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
                break;
            case 68:
                try {
                    um_w_335(0);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                break;
            case 69:
                try {
                    um_ag_174();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                break;
            case 76:
                um_R_36(0);
                break;
            case 77:
                um_S_38(0);
                break;
            case 78:
                um_t_329(0);
                break;
            case 79:
                try {
                    um_at_187();
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                break;
            case 85:
                try {
                    um_J_20(0);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                break;
            case 95:
                try {
                    um_af_173();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                break;
            case 99:
                try {
                    um_ay_192();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                break;
            case 100:
                u_i_dn = 0;
                u_z_N = true;
                if (!u_z_n_g) {
                    u_z_n_g = u_od_a_g.u_i_y > u_i_aZ;
                }

                if (!u_z_n_g && u_od_a_g.u_i_f_d != -1 && (u_i_n_g == 3 || u_i_n_g == 4 || u_i_n_g == 5)) {
                    u_i_aS = u_i_aS + u_i_g_g;
                }

                if (u_i_aW >= 0) {
                    u_i_aW = u_i_aW - u_i_l_g;
                    if (u_i_aW < 0) {
                        for (int var35 = 0; var35 < u_ai_v.length; var35++) {
                            u_ai_v[var35] = 0;
                        }

                        if (GameEngine.um_a_56(0)) {
                            GameEngine.um_f_260(0);
                        }

                        GameEngine.um_a_65(u_i_bV, 0, 1);
                    }
                }

                if (u_i_E_g > 0) {
                    u_i_E_g = u_i_E_g - u_i_l_g;
                    if (u_i_E_g > 0 && !u_z_n_g) {
                        u_i_l_g /= 3;
                        u_z_s = true;
                    } else {
                        u_i_E_g = 0;
                        u_z_d_g = true;
                        u_z_s = false;
                    }
                }

                if (u_i_C_g > 0) {
                    u_i_C_g = u_i_C_g - u_i_l_g;
                    if (u_i_C_g <= 0) {
                        int var36 = 0;

                        while (u_i_B_g > u_ai_Y[var36] && var36 < u_ai_Y.length - 1) {
                            var36++;
                        }

                        u_i_t_g = u_i_t_g + (u_ai_Y[var36] - u_i_B_g);
                        u_ai_k_g[13] = u_ai_k_g[13] + (u_ai_Y[var36] - u_i_B_g);
                        u_i_B_g = 0;
                    }
                }

                if (u_i_J_g > 0) {
                    u_i_J_g = u_i_J_g - (200 * u_i_l_g >> 12);
                    if (u_i_J_g < 0) {
                        u_i_J_g = 0;
                    }
                }

                um_q_323(0);
                u_i_bS = -1;
                u_i_bT = -1;
                if (!u_z_H) {
                    um_p_321(u_i_l_g);
                }

                um_l_303(u_i_l_g);
                um_r_325(0);
                if (!u_z_n_g) {
                    if (u_i_n_g == 1) {
                        um_U_41();
                    }

                    if (u_od_a_g.u_i_y > u_i_aZ) {
                        if (u_i_n_g == 0) {
                            u_z_Q = um_f_258();
                        } else if (u_i_n_g == 5) {
                            u_i_dt = (u_ai_X[0] * 1000 >> 12) + u_i_du;
                            u_i_du = 0;
                            if (u_ai_aw[u_i_bU] >= u_i_dt) {
                                u_z_Q = true;
                            } else {
                                u_z_Q = false;
                            }
                        } else if (u_i_n_g == 3) {
                            u_i_dp = u_ai_X[0] * 1000 >> 12;
                            if (u_ai_ap[u_i_bU] >= u_i_dp) {
                                u_z_Q = true;
                            } else {
                                u_z_Q = false;
                            }
                        } else if (u_i_n_g == 2) {
                            u_i_dr = u_i_dr + u_i_ds;
                            u_i_ds = 0;
                            if (u_ai_av[u_i_bU] <= u_i_dr) {
                                u_z_Q = true;
                            } else {
                                u_z_Q = false;
                            }
                        } else if (u_i_n_g == 4) {
                            u_i_dq = u_od_a_g.u_i_Y;
                            if (u_ai_au[u_i_bU] <= u_i_dq) {
                                u_z_Q = true;
                            } else {
                                u_z_Q = false;
                            }
                        } else if (u_i_n_g == 6) {
                            u_i_dw /= 1000;
                            if (u_ai_ax[u_i_bU] <= u_i_dw && u_i_aR == 0) {
                                u_z_Q = true;
                            } else {
                                u_z_Q = false;
                            }
                        }

                        um_V_43();
                    }
                }

                if (!u_z_n_g && u_od_a_g.u_i_y > 0) {
                    int var37 = u_ai_X[u_od_a_g.u_i_y - 1] * 1000 >> 12;
                    u_ai_X[u_od_a_g.u_i_y - 1] = u_ai_X[u_od_a_g.u_i_y - 1] + u_i_l_g;
                    int var38 = u_ai_X[u_od_a_g.u_i_y - 1] * 1000 >> 12;
                    if (u_i_dv == 0) {
                        var37 %= 11000;
                        var38 %= 11000;
                        if (var37 % 5000 > var38 % 5000) {
                            u_i_dv = 1;
                        }
                    }

                    if (u_i_dv == 1) {
                        var37 %= 11000;
                        var38 %= 11000;
                        if (var37 % 9000 > var38 % 9000) {
                            u_i_dv = 2;
                            if (u_od_a_g.u_i_g_d != 0) {
                                u_i_du += 10000;
                            }
                        }
                    }

                    if (u_i_dv == 2) {
                        var37 %= 11000;
                        var38 %= 11000;
                        if (var37 % 11000 > var38 % 11000) {
                            u_i_dv = 0;
                        }
                    }

                    if (u_od_a_g.u_i_y == 1) {
                        u_i_bY = u_i_bY + u_i_l_g;
                    }
                }

                if (u_od_a_g.u_i_z != u_od_a_g.u_i_y && u_od_a_g.u_i_y > 1) {
                    int var39 = u_ai_X[u_od_a_g.u_i_y - 2];
                    if (u_i_bY > var39) {
                        u_i_bY = var39;
                    }
                }

                if (!u_z_H) {
                    randomizeSpeedLines();
                }

                if (u_z_n_g) {
                    u_i_v_g = u_i_u_g;
                    u_i_w_g = u_i_u_g;
                    u_i_x_g = u_i_u_g;
                } else {
                    label1405: {
                        if (u_z_s || UCls_d.u_i_aa > 0) {
                            label1030: {
                                u_i_v_g = u_i_u_g;
                                if (u_z_s) {
                                    int var40;
                                    if ((var40 = u_i_v_g - u_i_w_g) > 0) {
                                        u_i_w_g = u_i_w_g + u_i_l_g * var40 / u_i_E_g;
                                    }

                                    if (u_i_w_g <= u_i_v_g) {
                                        break label1030;
                                    }
                                }

                                u_i_w_g = u_i_v_g;
                            }

                            if (UCls_d.u_i_aa <= 0) {
                                u_i_x_g = u_i_v_g;
                                break label1405;
                            }

                            int var41;
                            if ((var41 = u_i_x_g - u_i_v_g) > 0) {
                                var41 = (var41 << 12) / UCls_d.u_i_aa;
                                u_i_x_g = u_i_x_g - (var41 * u_i_l_g >> 12);
                            }

                            if (u_i_x_g >= u_i_v_g) {
                                break label1405;
                            }
                        } else if (u_i_v_g != u_i_u_g) {
                            u_i_v_g = u_i_u_g;
                        } else {
                            u_i_w_g = u_i_v_g;
                        }

                        u_i_x_g = u_i_v_g;
                    }
                }

                um_q_323(1);
                um_K_21();
                um_r_325(1);
                um_q_323(2);
                um_t_328();
                um_r_325(2);
                if (u_i_T_g > 0) {
                    u_i_T_g = u_i_T_g - u_i_l_g;
                    if (u_i_T_g < 0) {
                        u_i_T_g = 0;
                    }

                    u_i_I_g = (var1 = u_ai_Q[u_od_a_g.u_i_f_d]) + (u_i_I_g - var1) * u_i_T_g / 6144;
                    u_i_H_g = (var1 = u_ai_R[u_od_a_g.u_i_f_d]) + (u_i_H_g - var1) * u_i_T_g / 6144;
                    u_i_aa_g = (var1 = u_ai_S[u_od_a_g.u_i_f_d]) + (u_i_aa_g - var1) * u_i_T_g / 6144;
                }

                if (u_z_H) {
                    u_graphics_a.setColor(16777215);
                    u_graphics_a.fillRect(0, 48, 128, 64);
                    u_graphics_a.setColor(9437184);
                    u_graphics_a.fillRect(0, 50, 128, 60);
                    u_aoa_b[0].um_a_55(1);
                    um_a_104(um_a_101(GameEngine.um_a_53(u_ai_W[u_i_bX]), 0, 116), 0, 64, 80, 3);
                    if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                        u_i_bX += 2;
                        if (u_i_bX == u_ai_W.length) {
                            u_z_H = false;
                            u_i_bO++;
                            u_i_bX = 0;
                            if (u_i_bO == u_aai_f.length || u_i_bO >= u_aai_f[u_i_bP].length) {
                                u_i_bO = -1;
                            }
                        }
                    }
                }

                if (u_z_n_g) {
                    if (u_i_n_g != 1 && u_i_n_g != 0) {
                        um_a_83(u_i_n_g, u_z_Q);
                    } else {
                        um_s_326();
                        u_graphics_a.setColor(16777215);
                        if (u_z_Q) {
                            u_aoa_b[0].u_i_d = 1;
                            if (u_i_n_g != 1) {
                                u_aoa_a[58].um_a_115(u_graphics_a, u_i_aR, 64, 80, 0);
                            }
                        } else {
                            u_aoa_b[0].u_i_d = 1;
                            u_aoa_a[58].um_a_115(u_graphics_a, u_i_aR, 64, 80, 0);
                        }

                        if (u_j_e == 0L && u_z_q && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(u_i_bV, 0, 1);
                        }

                        if (u_od_a_g.u_i_g_d == 0) {
                            if (!GameEngine.um_a_56(0) && u_j_e > 20480L || u_j_e > 40960L) {
                                GameEngine.um_f_260(0);
                                if (!u_z_Q && !u_z_o) {
                                    um_d_236(42);
                                    break;
                                }

                                if (u_i_n_g == 1) {
                                    u_i_cG++;
                                    if (u_i_cG < 2) {
                                        um_R_35();
                                        u_z_e_g = true;
                                    } else {
                                        um_d_236(42);
                                    }
                                } else {
                                    um_d_236(42);
                                }
                                break;
                            }

                            u_j_e = u_j_e + u_i_l_g;
                        }
                    }
                }

                if (u_i_h_g != 103) {
                    u_z_d_g = false;
                }

                if (u_i_n_g != 2 && u_i_n_g != 3 && u_i_n_g != 4 && u_i_n_g != 5 && u_i_n_g != 6 || u_i_h_g != 100 || !u_z_n_g || u_i_ca <= 2) {
                    um_D_7();
                }
                break;
            case 101:
                um_r_324();
                um_K_21();
                u_i_aX = u_i_aX - u_i_l_g;
                if (u_i_aX <= 0) {
                    u_ab_a_g[15] = 0;
                    u_z_t = false;
                    u_i_D_g = 819;
                    um_a_59(104, 100);
                    if (u_ab_d_g[4] == 1) {
                        var1 = 1;
                    } else {
                        var1 = u_i_t_g / 2;
                    }

                    u_i_t_g -= var1;
                    u_ai_k_g[14] = u_ai_k_g[14] - var1;
                    u_ai_k_g[15]++;
                }
                break;
            case 103:
                if (u_i_aU >= 3) {
                    u_i_aT = u_i_aT + u_i_l_g;
                }

                UCls_d.um_a_55(u_i_l_g);
                byte var42 = -1;
                u_i_aW = 0;
                u_od_a_g.u_i_s = 200;
                switch (u_i_aU) {
                    case 0:
                        u_ai_X = null;
                        u_ai_X = new int[u_i_aZ];
                        u_i_bY = 0;

                        for (int var43 = 0; var43 < u_i_aw_g; var43++) {
                            u_ai_v[var43] = 0;
                        }

                        for (int var44 = 0; var44 < u_i_ax_g; var44++) {
                            u_ai_y[var44] = 0;
                        }

                        u_i_aW = 0;
                        u_i_aU++;
                        u_i_z_g = UIfc_c.u_i_a_c;
                        um_R_35();
                        if (u_i_n_g == 1 || u_i_n_g == 0 || u_i_n_g == 6) {
                            u_i_N_g = u_i_N_g + (um_a_48() * 4096 >> 12);
                        }

                        while (u_i_N_g >= 1024) {
                            u_i_N_g -= 1024;
                            u_i_M_g++;
                            if (u_i_M_g >= u_i_aq_g) {
                                u_i_M_g = u_i_M_g - u_i_aq_g;
                            }
                        }

                        while (u_i_N_g < 0) {
                            u_i_N_g += 1024;
                            u_i_M_g--;
                            if (u_i_M_g < 0) {
                                u_i_M_g = u_i_M_g + u_i_aq_g;
                            }
                        }
                        break;
                    case 1:
                        if (GameEngine.um_a_56(0)) {
                            GameEngine.um_f_260(0);
                        }

                        u_i_aU++;
                        u_i_s_g = 0;
                        break;
                    case 2:
                        u_i_aU++;
                        u_i_s_g = 0;
                        u_i_aT = 0;
                        break;
                    case 3:
                        u_i_I_g = 280;
                        u_od_a_g.u_i_ae = -1;
                        u_i_M_g = u_od_a_g.u_i_q;
                        u_i_N_g = u_od_a_g.u_i_u - 640;
                        if (u_i_N_g < 0) {
                            u_i_N_g += 1024;
                            u_i_M_g--;
                            if (u_i_M_g < 0) {
                                u_i_M_g = u_i_M_g + u_i_aq_g;
                            }
                        }

                        int var45;
                        if ((var45 = (u_i_aT << 12) / 20480) > 4096) {
                            var45 = 4096;
                        }

                        int var46;
                        var45 = (var46 = 4096 - var45) * var46 >> 12;
                        if (u_i_n_g == 1 || u_i_n_g == 0 || u_i_n_g == 6) {
                            u_i_N_g = u_i_N_g + (um_a_48() * var45 >> 12);
                        }

                        while (u_i_N_g >= 1024) {
                            u_i_N_g -= 1024;
                            u_i_M_g++;
                            if (u_i_M_g >= u_i_aq_g) {
                                u_i_M_g = u_i_M_g - u_i_aq_g;
                            }
                        }

                        while (u_i_N_g < 0) {
                            u_i_N_g += 1024;
                            u_i_M_g--;
                            if (u_i_M_g < 0) {
                                u_i_M_g = u_i_M_g + u_i_aq_g;
                            }
                        }

                        if (u_i_I_g < 280) {
                            u_i_I_g = 280;
                        }

                        if (u_od_a_g.u_i_f_d != -1) {
                            u_od_a_g.u_i_f_d = 0;
                        }

                        if (u_i_aT <= 20480 && um_a_48() != 0) {
                            if (u_i_n_g != 1 && u_i_n_g != 0 && u_i_n_g != 6) {
                                u_i_aT = 0;
                                u_i_aU++;
                                u_i_aU++;
                                u_i_s_g = 0;
                                var42 = 0;
                            }
                            break;
                        }

                        if (u_ab_d_g[4] == 0) {
                            u_i_w_g = 4096;
                            u_i_u_g = 4096;
                        }

                        u_i_aT = 0;
                        u_i_aU++;
                        u_i_s_g = 0;
                        break;
                    case 4:
                        u_i_I_g = 280;
                        if (u_i_aV < 3276) {
                            if (u_i_v_g < u_i_w_g) {
                                u_i_aT = 0;
                                u_i_v_g = u_i_v_g + (u_i_l_g >> 1);
                                if (u_i_v_g > u_i_w_g) {
                                    u_i_v_g = u_i_w_g;
                                }

                                u_i_x_g = u_i_v_g;
                            }

                            u_i_aV = u_i_aV + (u_i_l_g >> 1);
                        } else {
                            if (u_i_aT <= 0 || (u_str_f_g != null || u_str_g_g != null) && u_i_bW <= 1) {
                                break;
                            }

                            u_i_aT = 0;
                            if (u_i_n_g != 1 && u_i_n_g != 0 && u_i_n_g != 6) {
                                u_i_aU = 5;
                                GameEngine.um_b_204(7, 0);
                                GameEngine.um_a_65(7, 0, 1);
                                u_i_s_g = 0;
                                break;
                            }

                            u_i_aU++;
                            GameEngine.um_b_204(7, 0);
                            GameEngine.um_a_65(7, 0, 1);
                            u_i_s_g = 0;
                        }
                        break;
                    case 5:
                        u_i_I_g = 280;
                        var42 = 0;
                        if (u_i_aT <= 4096) {
                            break;
                        }

                        u_i_aT = 0;
                        u_i_aU++;
                        GameEngine.um_a_65(7, 0, 1);
                        u_i_s_g = 0;
                    case 6:
                        u_i_I_g = 280;
                        var42 = 1;
                        if (u_i_aT <= 4096) {
                            break;
                        }

                        u_i_aT = 0;
                        u_i_aU++;
                        GameEngine.um_a_65(7, 0, 1);
                        u_i_s_g = 0;
                    case 7:
                        if (u_od_a_g.u_i_f_d != -1) {
                            u_od_a_g.u_i_f_d = 1;
                        }

                        var42 = 2;
                        if (u_i_aT > 4096) {
                            u_i_aT = 0;
                            u_i_aU++;
                            GameEngine.um_a_65(9, 0, 1);
                            u_i_s_g = 0;
                            var42 = -1;
                        }
                        break;
                    case 8:
                        um_E_9();
                        var42 = -1;
                        if (u_i_n_g == 1 || u_i_n_g == 4 || u_i_n_g == 0 || u_i_n_g == 2 || u_i_n_g == 6) {
                            u_od_a_g.u_i_g_d = 0;
                        }

                        u_i_aW = 3000;
                        if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                            u_od_a_g.um_h_275(7);
                        }

                        u_i_s_g = 0;
                        int var47;
                        if ((var47 = (u_i_A_g - UIfc_c.u_i_a_c << 12) / 512) >= 2048 && var47 <= 4096) {
                            u_i_u_g = 4096;
                        }

                        um_d_236(100);
                        um_S_37();
                        um_e_251(u_i_cD, u_i_cE);
                        if (!isHudBannerState(2)) {
                            um_k_296(1);
                        }
                }

                u_i_X_g = u_ai_N[u_ai_N.length - 1] - 150;
                if (u_ai_N[u_ai_N.length - 1] == 0) {
                    u_i_X_g = -10;
                }

                um_q_323(1);
                um_K_21();
                um_r_325(1);
                um_q_323(2);
                um_t_328();
                um_r_325(2);
                um_D_7();
                if (var42 != -1 && u_od_a_g.u_i_f_d != -1) {
                    int var48 = u_aoa_a[55].um_a_52(var42);
                    u_aoa_a[55].um_a_116(u_graphics_a, var42, u_i_s_g++ / 2 % var48, 64, 60, 0);
                }

                if ((u_str_f_g != null || u_str_g_g != null) && u_i_aU == 4) {
                    String text2 = null;
                    if (u_i_bW == 0) {
                        if (u_str_f_g != null && !"".equals(u_str_f_g)) {
                            text2 = u_str_f_g;
                        } else if (u_str_g_g != null && !"".equals(u_str_g_g)) {
                            text2 = u_str_g_g;
                        } else {
                            u_i_bW = 3;
                        }
                    } else if (u_i_bW == 1) {
                        if (u_str_f_g == null || "".equals(u_str_f_g)) {
                            u_i_bW = 3;
                        } else if (u_str_g_g != null && !"".equals(u_str_g_g)) {
                            text2 = u_str_g_g;
                        } else {
                            u_i_bW = 3;
                        }
                    }

                    if (text2 != null) {
                        if (u_str_f_g != null && u_str_g_g != null && u_i_bW == 0) {
                            um_a_76(18, 3, false);
                        } else {
                            um_a_76(18, -1, false);
                        }

                        u_graphics_a.setColor(16777215);
                        u_graphics_a.fillRect(0, 38, 128, 84);
                        GameEngine.um_a_117(u_graphics_a, 0, 40, 128, 80, 4653570, 15155778);
                        u_aoa_b[0].um_a_55(1);
                        um_a_104(um_a_101(text2, 0, 116), 0, 64, 80, 3);
                        if (u_ab_a_g[19] > 0) {
                            u_i_bW = 3;
                        }
                    }
                }

                if (u_i_aU > 4) {
                    um_a_76(-1, -1, false);
                    if (u_ab_a_g[15] <= 0 && u_ab_a_g[11] <= 0 && u_ab_a_g[6] <= 0 && u_ab_a_g[3] <= 0) {
                        u_i_z_g = u_i_z_g + (Math.min(Math.max(u_i_l_g * 3, 0), 4096) * (UIfc_c.u_i_a_c - u_i_z_g) >> 12);
                    } else {
                        if (u_ab_a_g[15] == 1 || u_ab_a_g[11] == 1 || u_ab_a_g[6] == 1 || u_ab_a_g[3] == 1) {
                            UCls_d.um_a_77(18, 4096, false, 10);
                        }

                        u_od_a_g.um_d_236(u_i_l_g);
                        u_i_z_g = u_i_z_g + (Math.min(Math.max(u_i_l_g * 3, 0), 4096) * (0 - u_i_z_g) >> 12);
                    }
                }
                break;
            case 104:
                u_graphics_a.setColor(0);
                um_b_206(0, 0, 128, 160);
                u_graphics_a.fillRect(0, 0, 128, 160);
                u_i_D_g = u_i_D_g - u_i_l_g;
                if (u_i_D_g < 0) {
                    u_od_a_g.um_a_67(u_od_a_g.u_i_y, u_od_a_g.u_i_q, u_od_a_g.u_i_u, 0);

                    while ((u_as_d_g[u_od_a_g.u_i_q] & '\uf000') == 32768) {
                        u_od_a_g.um_e_248(1024);
                    }

                    u_i_O_g = u_od_a_g.u_i_s;
                    u_od_a_g.u_z_e = false;
                    u_od_a_g.u_z_f = false;
                    u_od_a_g.u_i_I = 0;
                    UCls_d.u_i_aa = 0;
                    UCls_d.u_i_W = -1;
                    UCls_d.um_c_219();
                    if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6) && u_od_c.u_z_a_d) {
                        u_od_c.um_a_67(u_od_a_g.u_i_y, u_od_a_g.u_i_q, u_od_a_g.u_i_u, 2560);
                        u_od_c.u_i_g_d = 0;
                        u_od_c.u_i_s = 0;
                        u_od_c.um_d_233();
                    }

                    if (u_z_D && (u_i_n_g == 0 || u_i_n_g == 1 || u_i_n_g == 6) && u_od_b_g.u_z_a_d) {
                        u_od_b_g.um_a_67(u_od_a_g.u_i_y, u_od_a_g.u_i_q, u_od_a_g.u_i_u, 5120);
                        u_od_b_g.u_i_g_d = 0;
                        u_od_b_g.u_i_s = 0;
                        u_od_b_g.um_d_233();
                    }

                    if (u_i_n_g == 4 && u_od_a_g.u_i_y < 2) {
                        u_i_aY += 30;
                    }

                    um_e_245();
                    um_g_266();
                }
        }

        u_i_bc++;
        um_r_325(3);
    }

    private static void um_O_29() {
        u_z_P = true;
        if (u_z_h_g) {
            um_a_78(-1, 39, u_ai_e_g);
            um_a_76(2, 0, true);
            u_i_cA = -1;
            um_v_333(-16777216);
            u_z_P = true;
            um_g_270(3, 5);
            u_i_dy = 123;
        }

        u_ai_d_g[3] = u_i_d_g;
        if (u_ab_a_g[18] <= 0 && u_ab_a_g[15] <= 0 && u_ab_a_g[6] <= 0) {
            if (u_ab_a_g[13] > 0 || u_ab_a_g[5] > 0) {
                u_i_d_g--;
                if (u_i_d_g < 0) {
                    u_i_d_g += 3;
                }

                u_i_dy = 123;
                u_z_P = true;
            } else if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                u_i_d_g = (u_i_d_g + 1) % 3;
                u_i_dy = 123;
                u_z_P = true;
            } else if (u_ab_a_g[19] > 0) {
                u_i_cA = 61;
            }
        } else if (u_az_c[u_i_d_g]) {
            u_i_bM = u_i_d_g;
            u_i_cA = 67;

            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        } else {
            u_aoa_a[60].um_c_221(0);
            boolean var1 = false;
            if (u_z_P || u_z_g_g) {
                um_e_255(false);
                int var2 = 22 > u_aoa_b[0].um_a_48() ? 22 : u_aoa_b[0].um_a_48();
                int var3 = u_aoa_a[59].um_c_221(6);
                int var4 = u_aoa_a[59].um_b_198(6);
                boolean var5 = false;
                u_aoa_a[59].um_a_115(u_graphics_a, 6, 128 - var4 - 2, 160 - var3 - var2 - 10, 0);
                u_z_P = false;
            }

            int[] ints = new int[4];
            u_aoa_a[60].um_a_149(ints, u_i_d_g, 0, 0, 0);
            int var7 = ints[3] - ints[1];
            int var8 = ints[2] - ints[0];

            for (int var9 = 0; var9 < 3; var9++) {
                if (u_i_d_g == var9) {
                    u_graphics_a.setColor(255);
                    u_graphics_a.fillRoundRect(
                        64 + (var9 - 1) * (var8 + 5) - var8 / 2 - 2, 48 + (var9 - 1) * (var7 / 5) - var7 / 2 - 1, var8 + 4, var7 + 4, 5, 5
                    );
                    if (u_az_c[u_i_d_g]) {
                        um_a_76(2, 0, true);
                    } else {
                        um_a_76(2, -1, true);
                    }
                }

                if (u_az_c[var9]) {
                    u_aoa_a[60].um_a_115(u_graphics_a, var9, 64 + (var9 - 1) * (var8 + 5), 48 + (var9 - 1) * (var7 / 5), 0);
                } else {
                    u_aoa_a[60].um_a_115(u_graphics_a, var9, 64 + (var9 - 1) * (var8 + 5), 48 + (var9 - 1) * (var7 / 5), 0);
                    u_aoa_a[40].um_a_149(ints, 0, 0, 0, 0);
                    u_aoa_a[40].um_a_115(u_graphics_a, 0, 64 + (var9 - 1) * (var8 + 5), 48 + (var9 - 1) * (var7 / 5) + var7 / 2 - 10, 0);
                    if (u_i_d_g == var9) {
                        u_z_T = true;
                        u_i_dx = u_ai_ay[u_i_d_g];
                    }
                }
            }
        }
    }

    private static void um_P_31() throws Exception {
        if (u_z_h_g) {
            um_c_222(0);
        }

        um_a_76(17, 16, false);
        boolean var0 = false;
        int var1 = 0;
        if (u_z_d_g) {
            if (u_z_h_g || u_z_i_g) {
                u_ai_i_g[0] = u_ai_i_g[1] = 0;
            }

            u_az_a_g[0] = true;
        }

        try {
            Thread.sleep(50L);
        } catch (Exception e) {
        }

        u_z_d_g = true;
        if (u_z_d_g || u_az_a_g[0]) {
            if (u_z_g_g || u_z_h_g) {
                um_K_21();
                um_t_328();
            }

            um_b_206(0, 0, 128, 160);
            u_aoa_b[0].um_a_55(1);
            var1 = um_a_66(6, 0, 17, 16);
            var1 += 14;
            u_aoa_b[0].um_a_55(1);
            um_a_69(0, 0, 64, var1 - 6, 3);
            var1 += 12;

            for (int var3 = 0; var3 < 6; var3++) {
                um_f_263(var1, var3);
                var1 += 12;
            }

            u_z_d_g = false;
            u_az_a_g[0] = false;
            u_graphics_a.setColor(7829367);
            boolean var4 = false;
            var1 = (160 - u_aoa_b[0].um_a_48() - 100) / 2;
            var1 += 20;
            if (u_az_a_g[1]) {
                u_graphics_a.fillRect(29, var1 + u_ai_i_g[0] * 12, 99, 12);
            }

            var1 += 6;
            um_f_263(var1 + u_ai_i_g[0] * 12, u_ai_i_g[0]);
            if (u_ai_i_g[0] != u_ai_i_g[1]) {
                um_f_263(var1 + u_ai_i_g[1] * 12, u_ai_i_g[1]);
            }

            u_az_a_g[0] = false;
        }

        if (u_ai_i_g[0] == 2) {
            u_az_a_g[0] = true;
        }

        u_z_m_g = u_ai_i_g[0] != 0;
        u_ai_i_g[1] = u_ai_i_g[0];
        if (um_a_74(0, u_ai_a_g.length, 11, 12, true)) {
            u_z_d_g = true;
            u_z_h_g = true;
            boolean var5 = false;
            switch (u_ai_i_g[0]) {
                case 0:
                    u_z_m_g = true;
                    um_d_236(43);
                    var5 = true;
                    break;
                case 1:
                    um_d_236(45);
                    break;
                case 2:
                    u_z_q = !u_z_q;
                    um_Q_33();
                    break;
                case 3:
                    um_d_236(47);
                    break;
                case 4:
                    um_d_236(45);
                    break;
                case 5:
                    um_d_236(45);
            }

            try {
                if (!GameEngine.um_a_56(0) && u_z_q) {
                    GameEngine.um_a_65(6, 0, 1);
                    if (var5) {
                        Thread.sleep(500L);
                    }
                }
            } catch (Exception e2) {
            }
        }

        if (u_ab_a_g[19] > 0) {
            um_d_236(43);
        }
    }

    private static void um_f_263(int var0, int var1) {
        if (u_ai_i_g[0] == var1) {
            u_aoa_b[0].um_a_55(2);
        } else {
            u_aoa_b[0].um_a_55(1);
        }

        if (var1 == 2) {
            um_a_105(GameEngine.um_a_53(u_ai_a_g[var1]) + GameEngine.um_a_53(u_z_q ? 54 : 55), 0, 64, var0, 3);
        } else {
            um_a_105(GameEngine.um_a_53(u_ai_a_g[var1]), 0, 64, var0, 3);
        }
    }

    private static void um_Q_33() throws Exception {
        GameEngine.um_c_225(0, u_z_q ? 100 : 0);
    }

    private static void getImageRgb(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, 0, var6, var4, var5, var6, var7);
        int var8;
        int var9;
        if ((var8 = (var9 = var3 - var6) * var7 + var2) != 0) {
            for (int var10 = var7 - 1; var10 >= 0; var10--) {
                var8 -= var9;
                int var11 = var10 * var6;

                for (int var12 = 0; var12 < var6; var12++) {
                    ints[var11 + var8 + var12] = ints[var11 + var12];
                    ints[var11 + var12] = 0;
                }
            }
        }
    }

    private static void um_R_35() {
        if (u_i_n_g == 1) {
            um_T_39();
        } else {
            if (u_i_n_g == 3 || u_i_n_g == 4 || u_i_n_g == 2 || u_i_n_g == 5) {
                u_i_aZ = 1;
            }
        }
    }

    private static void um_S_37() {
        byte var0 = 0;
        short var1 = 0;
        if (u_z_o || u_i_n_g == 0) {
            var0 = 0;
            var1 = 13097;
        } else if (u_i_n_g != 1) {
            if (u_i_n_g == 5) {
                var0 = 3;
                var1 = 13496;
            } else if (u_i_n_g == 3) {
                var0 = 0;
                var1 = 12584;
            } else if (u_i_n_g == 2 || u_i_n_g == 4) {
                var0 = 0;
                var1 = 13097;
                u_i_bo &= -257;
            }
        }

        u_i_cD = var0;
        u_i_cE = var1;
    }

    private static int um_a_48() {
        if (u_i_n_g == 1) {
            if (u_i_ce == 0) {
                u_i_bZ = 0;
            }

            if (u_i_ce == 1) {
                u_i_bZ = 1;
            }

            if (u_i_ce >= 2) {
                u_i_bZ = 2;
            }
        }

        if (u_i_bZ == 0) {
            return 0;
        } else {
            return u_i_bZ == 1 ? 10240 : 10240;
        }
    }

    private static void um_T_39() {
        u_i_bO = 0;
        u_j_k = 0L;
        u_z_Q = false;
    }

    private static void um_U_41() throws Exception {
        if (u_od_a_g.u_i_y >= 1) {
            if (u_od_a_g.u_i_y > u_i_aZ) {
                u_z_Q = um_e_246();
                um_V_43();
            } else {
                if (u_j_k > 0L && System.currentTimeMillis() >= u_j_k) {
                    u_z_Q = um_e_246();
                    um_V_43();
                    u_j_k = 0L;
                }
            }
        }
    }

    private static boolean um_e_246() {
        return false;
    }

    static int um_a_52(int var0) {
        return GameEngine.um_a_52(var0) / 1000;
    }

    private static int um_d_235(int var0) {
        return u_z_p ? var0 : GameEngine.um_a_52(var0) * 10 / 36;
    }

    private static String um_a_113(String text, String[] strings) {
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

    private static byte um_b_197(int var0) {
        return var0 >= 0 && var0 <= u_ai_T.length ? u_ab_k_g[var0] : 0;
    }

    private static boolean um_f_258() {
        u_i_ce = u_i_aR;
        if (u_i_n_g == 1) {
            for (int var0 = 0; var0 < u_ai_T.length; var0++) {
                u_ai_at[var0] = u_ai_T[var0];
            }

            for (int var1 = 0; var1 < u_ai_T.length + 1; var1++) {
                if (var1 == u_i_ce) {
                    u_ai_as[u_i_cF] = um_b_197(var1);
                } else if (var1 < u_i_ce) {
                    u_ai_as[u_ai_T[var1] - 10] = um_b_197(var1);
                } else {
                    u_ai_as[u_ai_T[var1 - 1] - 10] = um_b_197(var1);
                }
            }

            u_ai_as[u_i_cF] = um_b_197(u_i_ce);

            for (int var2 = 0; var2 < u_ai_as.length; var2++) {
                u_ai_ar[var2] = u_ai_ar[var2] + u_ai_as[var2];
            }
        }

        return u_i_aR < 3;
    }

    private static void um_V_43() throws Exception {
        u_z_n_g = true;
        u_od_a_g.u_i_ae = -1;
        GameEngine.um_c_219();
    }

    private static int um_a_83(int var0, boolean var1) {
        switch (u_i_ca) {
            case 0:
                u_od_a_g.u_i_ae = -1;
                u_of_a_g = new UCls_f(u_aoa_a[58], 64, 80, null);
                u_of_a_g.um_a_55(0);
                u_i_ca = 1;
                break;
            case 1:
                if (!u_of_a_g.u_z_a_f) {
                    u_of_a_g.um_b_195();
                    u_of_a_g.um_a_49();
                } else {
                    u_of_a_g = null;
                    u_i_ca = 2;
                }
                break;
            case 2:
                if (u_i_f_g % 16 < 8) {
                    u_aoa_b[0].um_a_55(1);
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(47), 64, 80 + u_aoa_a[58].um_c_221(12) + 5, 17);
                }

                if (var1) {
                    u_aoa_a[58].um_a_115(u_graphics_a, 12, 64, 80, 0);
                    if (u_ab_a_g[15] < 0 || u_ab_a_g[6] < 0) {
                        if (var0 != 3 && var0 != 4 && var0 != 2 && var0 != 6 && var0 != 5) {
                            u_i_ca = 6;
                        } else {
                            u_i_ca = 3;
                        }
                    }
                } else {
                    u_aoa_a[58].um_a_115(u_graphics_a, 11, 64, 80, 0);
                    if (u_ab_a_g[15] < 0 || u_ab_a_g[6] < 0) {
                        u_i_ca = 5;
                    }
                }
                break;
            case 3:
                String text = um_a_90(u_i_dp, 31);
                String text2 = um_a_90(u_ai_ap[u_i_bU], 31);
                if (u_i_n_g == 4) {
                    text = "" + u_i_dq;
                    text2 = "" + u_ai_au[u_i_bU];
                } else if (u_i_n_g == 2) {
                    text = "" + u_i_dr;
                    text2 = "" + u_ai_av[u_i_bU];
                } else if (u_i_n_g == 5) {
                    text = um_a_90(u_i_dt, 31);
                    text2 = um_a_90(u_ai_aw[u_i_bU], 31);
                } else if (u_i_n_g == 6) {
                    text = "" + u_i_dw;
                    text2 = "" + u_ai_ax[u_i_bU];
                }

                u_graphics_a.setColor(2236962);
                u_graphics_a.fillRect(4, 56, 120, 48);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(5, 64, 118, 8);
                u_aoa_b[0].um_a_55(1);
                u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(51), 64, 64, 3);
                u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(44), 7, 80, 6);
                u_aoa_b[0].um_a_121(u_graphics_a, text, 121, 80, 10);
                if (u_i_n_g != 3 && u_i_n_g != 5) {
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(46), 7, 96, 6);
                } else {
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(43), 7, 96, 6);
                }

                u_aoa_b[0].um_a_121(u_graphics_a, text2, 121, 96, 10);
                if (u_i_f_g % 16 < 8) {
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(47), 64, 130, 17);
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    u_i_ca = 5;
                    um_e_245();
                    if (u_z_Q) {
                        if (u_i_n_g == 3) {
                            u_ai_ap[u_i_bU] = u_i_dp;
                        } else if (u_i_n_g == 4) {
                            u_ai_au[u_i_bU] = u_i_dq;
                        } else if (u_i_n_g == 2) {
                            u_ai_av[u_i_bU] = u_i_dr;
                            u_i_dr = 0;
                        } else if (u_i_n_g == 5) {
                            u_i_du = 0;
                            u_ai_aw[u_i_bU] = u_i_dt;
                        } else if (u_i_n_g == 6) {
                            u_ai_ax[u_i_bU] = u_i_dw;
                        }
                    }

                    u_i_bo |= 512;
                    um_k_294();
                }
            case 4:
            default:
                break;
            case 5:
                u_i_dr = 0;
                u_graphics_a.setColor(2236962);
                u_graphics_a.fillRect(4, 56, 120, 48);
                u_graphics_a.setColor(16711680);
                u_graphics_a.fillRect(5, 64, 118, 8);
                u_aoa_b[0].um_a_55(1);
                u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(12), 64, 64, 3);
                u_graphics_a.setColor(7829367);
                u_graphics_a.fillRect(5, 56 + 16 * (1 + u_i_cb) + 1, 118, 14);
                if (u_i_cb == 0) {
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(6), 64, 96, 3);
                    u_aoa_b[0].um_a_55(2);
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(62), 64, 80, 3);
                } else {
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(62), 64, 80, 3);
                    u_aoa_b[0].um_a_55(2);
                    u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(6), 64, 96, 3);
                }

                if (u_i_cb == 1) {
                    u_aoa_b[0].um_a_55(2);
                }

                if (u_ab_a_g[11] < 0 || u_ab_a_g[3] < 0 || u_ab_a_g[12] < 0 || u_ab_a_g[9] < 0) {
                    u_i_cb = (u_i_cb + 1) % 2;
                }

                if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                    if (u_i_cb == 0) {
                        u_z_n_g = false;
                        u_i_ca = 0;

                        try {
                            um_L_23();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        um_a_76(-1, -1, false);
                        u_i_bo = 0;
                        um_S_37();
                        um_e_251(u_i_cD, u_i_cE);
                        if (u_i_n_g == 1) {
                            u_i_bW = 0;
                        }

                        um_d_236(103);
                        u_z_e_g = true;
                    } else {
                        u_i_ca = 0;
                        u_z_n_g = false;
                        um_d_236(42);
                    }

                    u_i_cb = 0;
                }
                break;
            case 6:
                u_i_ca = 0;
                u_z_n_g = false;
                um_d_236(42);
        }

        return 0;
    }

    private static boolean um_g_267() {
        return GameEngine.um_b_198(u_i_cl) / 20 != GameEngine.um_b_198(u_i_ck) / 20;
    }

    private static int um_b_194() {
        return u_i_ce >= u_ai_aa.length ? 0 : u_ai_aa[u_i_ce];
    }

    private static int um_c_218() {
        int var0 = 0;

        for (int var1 = 0; var1 < u_ai_X.length; var1++) {
            var0 += u_ai_X[var1];
        }

        for (int var2 = 0; var2 < u_aai_g[u_i_bU].length; var2++) {
            if (var0 < um_a_52(u_aai_g[u_i_bU][var2] * 1000) * 3) {
                return u_ai_ab[var2];
            }
        }

        return 0;
    }

    private static int um_d_232() {
        return u_i_bG;
    }

    private static boolean um_b_201(int var0) {
        if (var0 >= u_ai_Z.length) {
            u_i_cd = 0;
            return false;
        }

        if (var0 == 7) {
            u_i_cd = u_ai_Z[var0] * GameEngine.um_b_198(u_i_cl - u_i_ck);
        } else {
            u_i_cd = u_ai_Z[var0];
        }

        for (int var1 = u_i_cc; var1 <= var0; var1++) {
            switch (var1) {
                case 0:
                    u_i_cf = 0;
                case 1:
                case 6:
                case 7:
                case 8:
                default:
                    break;
                case 2:
                    u_i_cg = 0;
                    u_i_cf = u_i_ch;
                    break;
                case 3:
                    u_i_cg = u_i_ch;
                    u_i_cf = u_i_ch + u_i_ci;
                    break;
                case 4:
                    u_i_cg = u_i_ch + u_i_ci;
                    u_i_cf = u_i_ch + u_i_ci + u_i_cj;
                    break;
                case 5:
                    u_i_cg = u_i_ch + u_i_ci + u_i_cj;
                    u_i_cf = u_i_cg;
                    u_i_cg = u_i_cf;
                    u_i_cf = u_i_cf + um_d_232();
            }
        }

        u_i_cc = var0;
        return true;
    }

    private static boolean um_c_223(int var0) {
        u_i_cd -= var0;
        return false;
    }

    private static boolean um_h_274() {
        if (u_i_n_g == 1) {
            if (u_i_cc == 0) {
                um_b_201(1);
                return true;
            } else {
                return u_i_cc == 1 ? false : false;
            }
        } else {
            return false;
        }
    }

    private static void um_s_327(int var0) throws Exception {
        if (u_z_h_g) {
            um_f_258();
            um_b_201(0);
            int var1 = 0;

            for (byte var2 = 0; var2 < u_ai_ag.length; var2 += 5) {
                if (u_ai_ag[var2 + 4] == u_i_bU) {
                    var1 = u_ai_ag[var2 + 0];
                    break;
                }
            }

            if ((u_i_cE & 1) != 0) {
                u_i_ch = um_b_194();
            } else {
                u_i_ch = 0;
            }

            u_i_ci = um_c_218();
            u_i_cj = um_d_232();
            u_i_cf = 0;
            um_a_63(16, 16, 654311423);
            um_a_64(4, 319, var1);
            um_a_76(-1, 1, false);
            um_k_298(u_i_bU, u_i_ce);
            u_z_P = true;
        }

        um_a_131(false, 4);
        if (!um_c_223(u_i_g_g)) {
            u_z_P = true;
        }

        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if (!um_h_274()) {
                if (u_i_n_g == 1) {
                    u_b_d_g++;
                    if (u_b_d_g < 3) {
                        u_i_bU = u_ai_aq[u_b_c_g * 3 + u_b_d_g];
                        um_d_236(41);
                        u_z_I = false;
                    } else {
                        u_z_I = true;
                        if (um_e_244() >= 5) {
                            switch (u_i_bM) {
                                case 0:
                                    u_az_d[u_i_bU - 2] = true;
                                    if (u_az_d[0] && u_az_d[1] && u_az_d[2] && u_az_d[3] && !u_z_K) {
                                        u_z_K = true;
                                        u_i_cA = 57;
                                    } else {
                                        u_i_cA = 12;
                                        u_i_j_g = 18;
                                    }

                                    if (u_i_bU < 5 && u_i_bU + 1 > u_i_cn) {
                                        um_P_32(u_i_bU + 1);
                                        u_i_cn = u_i_bU + 1;
                                        u_i_cA = 57;
                                    }

                                    um_k_294();
                                    break;
                                case 1:
                                    u_az_e[u_i_bU - 2] = true;
                                    if (u_az_e[0] && u_az_e[1] && u_az_e[2] && u_az_e[3] && !u_z_L) {
                                        u_z_L = true;
                                        u_az_c[2] = true;
                                        u_i_cA = 57;
                                    } else {
                                        u_i_cA = 12;
                                        u_i_j_g = 18;
                                    }

                                    if (u_i_bU < 5 && u_i_bU + 1 > u_i_cn) {
                                        um_P_32(u_i_bU + 1);
                                        u_i_cn = u_i_bU + 1;
                                        u_i_cA = 57;
                                    }

                                    um_k_294();
                                    break;
                                case 2:
                                    u_az_f[u_i_bU - 2] = true;
                                    if (u_az_f[0] && u_az_f[1] && u_az_f[2] && u_az_f[3] && !u_z_M) {
                                        u_z_M = true;
                                        u_i_cA = 57;
                                    } else {
                                        u_i_cA = 12;
                                        u_i_j_g = 18;
                                    }

                                    um_k_294();
                            }
                        } else {
                            u_i_cA = 12;
                            u_i_j_g = 18;
                        }

                        u_i_co = 0;
                    }
                } else {
                    label183: {
                        if (u_z_Q) {
                            if (u_i_bU + 1 > u_i_cn || u_i_bU >= 5) {
                                if (u_i_bU == 5) {
                                    u_i_cA = 12;
                                    u_i_j_g = 18;
                                } else {
                                    u_i_cA = 77;
                                    u_z_Q = false;
                                }
                                break label183;
                            }

                            u_i_bU++;
                        }

                        u_i_cA = 77;
                    }
                }

                um_d_236(u_i_cA);
                Thread.sleep(200L);
            }
        }

        int var4 = 0;

        for (byte var5 = 0; var5 < u_ai_ag.length; var5 += 5) {
            if (u_ai_ag[var5 + 4] == u_i_bU) {
                var4 = u_ai_ag[var5 + 0];
                break;
            }
        }

        if (u_i_n_g != 1) {
            um_a_97(GameEngine.um_a_53(var4));
        } else {
            um_a_97(GameEngine.um_a_53(u_i_cZ));
        }

        if (u_z_P | u_z_g_g) {
            um_Y_46();
            u_z_P = false;
        }
    }

    private static void um_W_44() {
        um_X_45();
    }

    private static void um_X_45() {
        int[] ints = new int[4];
        u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        if (u_z_J) {
            um_a_76(-1, 0, false);
            um_a_104(GameEngine.um_a_53(104), 0, 64, 70, 65);
            if (u_ab_a_g[18] > 0) {
                u_z_J = false;
                u_i_cA = 4;
                um_d_236(u_i_cA);
                um_a_76(-1, -1, false);
                return;
            }
        } else {
            um_a_76(-1, -1, false);
            if (u_i_bU + 1 == 4) {
                u_i_cm = 14;
            }

            if (u_i_bU + 1 == 5) {
                u_i_cm = 19;
            }

            u_graphics_a.setColor(16769024);
            u_graphics_a.drawArc(49, 30, 30, 30, 0, 360);
            u_graphics_a.drawArc(48, 30, 30, 30, 0, 360);
            u_graphics_a.drawArc(50, 30, 30, 30, 0, 360);
            u_graphics_a.drawArc(49, 31, 30, 30, 0, 360);
            u_graphics_a.drawArc(49, 29, 30, 30, 0, 360);
            u_graphics_a.drawArc(48, 29, 32, 32, 0, 360);
            u_graphics_a.drawArc(47, 29, 32, 32, 0, 360);
            u_graphics_a.drawArc(49, 29, 32, 32, 0, 360);
            u_graphics_a.drawArc(48, 30, 32, 32, 0, 360);
            u_graphics_a.drawArc(48, 28, 32, 32, 0, 360);
            u_graphics_a.drawArc(47, 28, 34, 34, 0, 360);
            switch (u_i_bM) {
                case 0:
                    if (!u_z_K) {
                        um_a_104(
                            GameEngine.um_a_53(36) + " " + GameEngine.um_a_53(u_ai_ag[(u_i_bU + 1) * 5]) + " & " + GameEngine.um_a_53(u_ai_aB[u_i_bU - 1]),
                            0,
                            64,
                            100,
                            65
                        );
                        um_a_125(u_aimage_b_g[u_i_cm], 64, 68, 17);
                    } else {
                        um_a_104(GameEngine.um_a_53(35) + " " + GameEngine.um_a_53(u_ai_aD[30]), 0, 64, 70, 65);
                    }
                    break;
                case 1:
                    if (!u_z_L) {
                        um_a_104(
                            GameEngine.um_a_53(36) + " " + GameEngine.um_a_53(u_ai_ag[(u_i_bU + 1) * 5]) + " & " + GameEngine.um_a_53(u_ai_aB[u_i_bU - 1]),
                            0,
                            64,
                            100,
                            65
                        );
                        um_a_125(u_aimage_b_g[u_i_cm], 64, 68, 17);
                    } else {
                        um_a_104(GameEngine.um_a_53(35) + " " + GameEngine.um_a_53(u_ai_aD[40]) + " & " + GameEngine.um_a_53(42), 0, 64, 70, 65);
                    }
                    break;
                case 2:
                    um_a_104(GameEngine.um_a_53(35) + " " + GameEngine.um_a_53(u_ai_aD[50]), 0, 64, 70, 65);
            }

            u_aoa_b[0].um_a_55(2);
            um_a_106(GameEngine.um_a_53(77), 0, 64, 15, 65, true);
            if (0 <= u_i_dn % 10 && u_i_dn % 10 <= 3) {
                um_a_72(19, 0, 64, 158, 33, true);
            }

            u_i_dn++;
            if (u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                if (InGamePromotion.isAvailable() && u_z_K && u_z_L && u_z_M) {
                    u_z_J = true;
                    return;
                }

                u_i_cA = 12;
                u_i_j_g = 18;
                um_d_236(u_i_cA);
            }
        }
    }

    private static int um_e_244() {
        int var0 = 0;
        var0 = u_i_cF;

        for (int var1 = 0; var1 < u_ai_ar.length; var1++) {
            if (var1 != var0 && u_ai_ar[var0] >= u_ai_ar[var1]) {
                u_i_co++;
            }
        }

        return u_i_co;
    }

    private static void um_Y_46() {
        int var0 = u_aoa_a[35].um_c_221(0);
        int var1 = 160 - 7 * var0 - u_aoa_b[0].um_c_221(0) >> 1;
        boolean var2 = false;
        int[] ints = new int[4];
        u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(14, var1 - 2, 99, var0 * 7 + 3);
        u_graphics_a.drawRect(15, var1 - 1, 97, var0 * 7 + 1);
        u_graphics_a.fillRect(16, var1, 96, (var0 >> 1) - 1);
        u_graphics_a.setColor(6293504);
        u_graphics_a.drawLine(16, var1 + (var0 >> 1) - 1, 111, var1 + (var0 >> 1) - 1);
        u_graphics_a.setColor(14155776);
        u_graphics_a.drawLine(16, var1 + (var0 >> 1), 111, var1 + (var0 >> 1));
        u_graphics_a.setColor(10489864);
        u_graphics_a.drawLine(16, var1 + (var0 >> 1) + 1, 111, var1 + (var0 >> 1) + 1);
        u_graphics_a.setColor(16711680);
        u_graphics_a.fillRect(16, var1 + (var0 >> 1) + 2, 96, (var0 >> 1) - 2);

        for (int var4 = 0; var4 < 6; var4++) {
            int[] ints2 = new int[]{2173458, 3754008, 5594180, 12375950};
            u_graphics_a.setColor(ints2[var4 % 2 * 2 + 0]);
            u_graphics_a.fillRect(16, var1 + var0 + var4 * var0, 15, var0);
            u_graphics_a.setColor(ints2[var4 % 2 * 2 + 1]);
            u_graphics_a.fillRect(31, var1 + var0 + var4 * var0, 81, var0);
        }

        u_aoa_b[0].um_a_55(1);
        u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(318), 64, var1 + 10, 17);
        int var6 = 0;

        for (int var7 = 0; var7 < u_ai_X.length; var7++) {
            var6 += u_ai_X[var7];
        }

        int var8;
        var6 = ((var8 = var6 * 1000) >> 12) / 1000;

        for (int var9 = 0; var9 < 6; var9++) {
            if (var9 == u_i_ce) {
                u_aoa_b[0].um_a_55(2);
                u_aoa_a[35].um_a_115(u_graphics_a, u_i_cF, 36, var1 + var0 + var9 * var0, 0);
            } else {
                u_aoa_b[0].um_a_55(1);
                if (var9 < u_i_ce) {
                    u_aoa_a[35].um_a_115(u_graphics_a, u_ai_T[var9] - 10, 36, var1 + var0 + var9 * var0, 0);
                } else {
                    u_aoa_a[35].um_a_115(u_graphics_a, u_ai_T[var9 - 1] - 10, 36, var1 + var0 + var9 * var0, 0);
                }
            }

            u_aoa_b[0].um_a_121(u_graphics_a, "" + (var9 + 1), 19, var1 + var0 + var9 * var0 + 5, 20);
            u_aoa_b[0].um_a_55(2);
            if (u_i_n_g == 0 || u_i_n_g == 1 && u_i_cc == 0) {
                if (var9 == u_i_ce) {
                    u_aoa_b[0].um_a_121(u_graphics_a, "" + var6 / 60 + ":" + var6 % 60 / 10 + var6 % 60 % 10 + "'", 82, var1 + var0 + var9 * var0 + 5, 24);
                } else {
                    int var10 = var6;
                    if (u_z_N) {
                        int var11 = var6 / 10;
                        u_i_cq = GameEngine.randomRange(1, var11);
                        u_i_cp = u_i_cq;
                        u_z_N = false;
                    }

                    if (var9 < u_i_ce) {
                        var10 -= (u_i_ce - var9) * u_i_cq;
                        u_i_cq--;
                        if (u_i_cq < 1) {
                            u_i_cq = 1;
                        }
                    } else {
                        var10 += (var9 - u_i_ce) * u_i_cq;
                        u_i_cq++;
                    }

                    u_aoa_b[0].um_a_121(u_graphics_a, "" + var10 / 60 + ":" + var10 % 60 / 10 + var10 % 60 % 10 + "'", 82, var1 + var0 + var9 * var0 + 5, 24);
                }
            } else if (u_i_n_g == 1 && u_i_cc == 1) {
                int var12 = 0;
                if (var9 == u_i_ce) {
                    var12 = u_i_cF;
                } else if (var9 < u_i_ce) {
                    var12 = u_ai_T[var9] - 10;
                } else {
                    var12 = u_ai_T[var9 - 1] - 10;
                }

                u_aoa_b[0].um_a_121(u_graphics_a, "" + u_ai_as[var12] + ":" + u_ai_ar[var12] + "", 82, var1 + var0 + var9 * var0 + 5, 24);
            }
        }

        u_i_cq = u_i_cp;
    }

    private static void um_t_329(int var0) throws Exception {
        if (u_z_h_g) {
            u_i_cs = 0;
            um_a_76(-1, 1, false);
            u_z_P = true;
        }

        um_a_131(false, 7);
        if (u_ab_a_g[18] <= 0 && u_ab_a_g[15] <= 0 && u_ab_a_g[6] <= 0) {
            if (u_z_P | u_z_g_g) {
                um_b_200(0);
                um_h_278(0, 0, um_j_286(), um_k_293());
                u_aoa_a[57].um_b_198(u_i_cs);
                int var1 = u_aoa_a[57].um_c_221(u_i_cs);
                int var2 = um_k_293() - (um_k_293() - var1 >> 1);
                u_aoa_a[57].um_a_55(u_i_cr);
                u_aoa_a[57].um_a_115(u_graphics_a, u_i_cs, um_j_286() >> 1, var2, 0);
                var2 += 5;
                u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(77), um_j_286() >> 1, var2, 17);
                u_z_P = false;
            }
        } else {
            if (um_g_267()) {
                um_d_236(64);
            } else {
                um_d_236(65);
            }

            unloadRaceSprite(57);
        }
    }

    static int um_b_198(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_aw_g; var2++) {
            if (u_ai_x[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    static int um_c_221(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_ax_g; var2++) {
            if (u_ai_A[var2] == var0) {
                var1 = var2;
                break;
            }
        }

        return var1;
    }

    private static void um_Z_47() {
        um_a_76(-1, -1, false);
        um_b_206(0, 0, 128, 160);
        if (u_z_h_g || u_z_g_g || u_i_h_g == 12) {
            for (int var0 = 0; var0 < 9; var0++) {
                for (int var1 = 0; var1 < 7; var1++) {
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

        if (u_i_h_g == 15 || u_i_h_g == 40) {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 128, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 7, 128, 7);
            u_aoa_b[0].um_a_55(1);
            u_aoa_b[0].um_a_121(u_graphics_a, u_astr_d_g[u_i_dE], 64, 3, 17);
            u_aoa_b[0].um_a_121(u_graphics_a, u_astr_d_g[u_i_dE], 64, 3, 17);
            u_aoa_b[0].um_a_120(u_graphics_a, u_str_h_g, um_j_286() / 2, um_k_293() / 2, 17);
        }
    }

    private static void um_d_241(int var0, int var1, int var2, int var3) {
        u_aoa_b[0].um_a_55(1);
        if (u_z_h_g || u_z_g_g || u_i_h_g == 12) {
            for (int var4 = 0; var4 < 9; var4++) {
                for (int var5 = 0; var5 < 7; var5++) {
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

        if (u_i_h_g == 41) {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 128, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 7, 128, 7);
            u_aoa_b[0].um_a_121(u_graphics_a, u_astr_d_g[u_i_dE], 64, 3, 17);
            u_aoa_b[0].um_a_120(u_graphics_a, u_str_h_g, um_j_286() / 2, um_k_293() / 2, 17);
        }

        if (var2 > 0) {
            u_graphics_a.setColor(8491153);
            fillRectClipped(0, 156, 128, 4);
            u_graphics_a.setColor(16711680);
            fillRectClipped(0, 157, (var2 + 1) * 128 / var3, 2);
        }

        u_aoa_b[0].um_a_55(1);
        um_a_105(u_str_a_g, 0, 2, 156, 36);
    }

    private static String um_a_90(long var0, int var1) {
        int var2 = (int)(var0 / 60000L);
        int var3 = (int)(var0 % 60000L / 1000L);
        int var4 = (int)(var0 / 1000L);
        int var5 = (int)var0 / 10;
        int var6 = (int)var0 / 100;
        int var7 = (int)(var0 % 1000L);
        int var8 = (int)(var0 % 1000L) / 10;
        int var9 = (int)(var0 % 1000L) / 100;
        String text = "";
        if (var1 == 0) {
            text = text + var0;
        } else {
            if ((var1 & 1) != 0) {
                text = (var2 < 10 ? "0" : "") + var2;
            }

            if ((var1 & 2) != 0) {
                if ((var1 & 1) != 0) {
                    text = text + ":" + (var3 < 10 ? "0" : "") + var3;
                } else {
                    text = "" + var4;
                }
            }

            if ((var1 & 4) != 0) {
                if ((var1 & 2) != 0) {
                    text = text + "." + (var7 < 10 ? "00" : (var7 < 100 ? "0" : "")) + var7;
                } else {
                    text = "" + var0;
                }
            } else if ((var1 & 8) != 0) {
                if ((var1 & 2) != 0) {
                    text = text + "." + (var8 < 10 ? "0" : "") + var8;
                } else {
                    text = "" + var5;
                }
            } else if ((var1 & 16) != 0) {
                if ((var1 & 2) != 0) {
                    text = text + "." + var9;
                } else {
                    text = "" + var6;
                }
            }
        }

        return text;
    }

    private static void um_aa_168() {
        u_graphics_c = u_graphics_a;
        u_graphics_a = u_graphics_b;
    }

    private static void um_ab_169() {
        u_graphics_a = u_graphics_c;
        u_graphics_c = null;
    }

    private static boolean um_a_74(int var0, int var1, int var2, int var3, boolean var4) {
        if (!u_z_l_g || u_ab_a_g[15] >= 0 && u_ab_a_g[18] <= 0 && u_ab_a_g[6] >= 0) {
            if ((var2 == 11 || var2 == 3) && (u_ab_a_g[11] < 0 || u_ab_a_g[3] < 0)) {
                if (u_ai_i_g[var0] == 0) {
                    if (var4) {
                        u_ai_i_g[var0] = var1 - 1;
                    }
                } else {
                    u_ai_i_g[var0]--;
                }

                u_az_a_g[var0] = true;
            }

            if ((var2 == 13 || var2 == 5) && (u_ab_a_g[13] < 0 || u_ab_a_g[5] < 0)) {
                if (u_ai_i_g[var0] == 0) {
                    if (var4) {
                        u_ai_i_g[var0] = var1 - 1;
                    }
                } else {
                    u_ai_i_g[var0]--;
                }

                u_az_a_g[var0] = true;
            }

            if ((var3 == 12 || var3 == 9) && (u_ab_a_g[12] < 0 || u_ab_a_g[9] < 0)) {
                if (u_ai_i_g[var0] == var1 - 1) {
                    if (var4) {
                        u_ai_i_g[var0] = 0;
                    }
                } else {
                    u_ai_i_g[var0]++;
                }

                u_az_a_g[var0] = true;
            }

            if ((var3 == 14 || var3 == 7) && (u_ab_a_g[14] < 0 || u_ab_a_g[7] < 0)) {
                if (u_ai_i_g[var0] == var1 - 1) {
                    if (var4) {
                        u_ai_i_g[var0] = 0;
                    }
                } else {
                    u_ai_i_g[var0]++;
                }

                u_az_a_g[var0] = true;
            }

            return false;
        } else {
            if (u_z_m_g && u_z_q) {
                try {
                    try {
                        if (!GameEngine.um_a_56(0) && u_i_h_g != 44) {
                            GameEngine.um_a_65(6, 0, 1);
                        }
                    } catch (Exception e) {
                    }
                } catch (Exception e2) {
                }
            }

            return true;
        }
    }

    private static void um_ac_170() {
        u_ai_i_g = new int[10];
        u_az_a_g = new boolean[10];
        u_z_l_g = true;
    }

    private static void um_ad_171() throws Exception {
        if (u_z_h_g || u_z_g_g) {
            u_ai_i_g[0] = 0;
        }

        um_a_76(-1, 0, false);
        int[] ints = new int[4];
        u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        u_graphics_a.setColor(0);
        u_graphics_a.fillRect(3, 50, 122, 10);
        u_graphics_a.setColor(16711680);
        u_graphics_a.fillRect(3, 60, 122, 10);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(2, 50 + u_graphics_a.getTranslateY(), 123, 60);
        u_graphics_a.setColor(2236962);
        fillRectClipped(3, 70, 122, 40);
        u_graphics_a.setColor(7829367);
        fillRectClipped(3, 50 + 60 * (1 + u_ai_i_g[0]) / 3, 122, 20);
        u_aoa_b[0].u_i_d = 1;
        um_a_144(um_a_142(GameEngine.um_b_202(9), 0, 128), 0, 64, 60, 3);
        int var1 = 0;
        if (u_ai_i_g[0] == 0) {
            u_aoa_b[0].u_i_d = 2;
            um_a_72(7, 0, 64, 80, 3, false);
            u_aoa_b[0].u_i_d = 1;
            um_a_72(6, 0, 64, 100, 3, false);
            var1 = AnimatedSprite.um_b_194();
        } else {
            u_aoa_b[0].u_i_d = 2;
            um_a_72(6, 0, 64, 100, 3, false);
            var1 = AnimatedSprite.um_b_194();
            u_aoa_b[0].u_i_d = 1;
            um_a_72(7, 0, 64, 80, 3, false);
        }

        u_aoa_a[36].um_a_115(u_graphics_a, 0, (128 - var1 >> 1) - u_aoa_a[36].um_b_198(0) - 25, 60 + 60 * (1 + u_ai_i_g[0]) / 3 - 2, 0);
        if (um_a_74(0, 2, 11, 12, true)) {
            u_z_q = u_ai_i_g[0] == 1;
            um_Q_33();
            u_z_m_g = true;
            um_a_59(12, 17);
            if (u_z_q) {
                GameEngine.um_a_98("/7");
                GameEngine.um_d_236(6);
                GameEngine.um_a_65(6, 0, 1);
            }

            u_z_w = false;
        }
    }

    private static void um_u_331(int var0) throws Exception {
        u_z_P = true;
        if (u_z_h_g) {
            um_a_78(-1, 23, u_ai_e_g);
            if (InGamePromotion.isAvailable()) {
                if (InGamePromotion.getAvailabilityStatus() == 2) {
                    u_i_e_g = 30;
                } else if (InGamePromotion.getAvailabilityStatus() == 0) {
                    u_i_e_g = 28;
                } else if (InGamePromotion.getAvailabilityStatus() == 1) {
                    u_i_e_g = 31;
                }

                u_ai_f_g[1] = u_i_e_g;
                um_a_88(0, u_ai_f_g, 5);
            } else {
                um_a_88(0, u_ai_g_g, 5);
            }

            um_e_253(4, 20, 16, 2);
            um_a_76(-1, 0, true);
            u_i_cA = -1;
            um_v_333(-16777216);
            u_z_P = true;
            u_i_n_g = 0;
            u_z_o = false;
            u_str_f_g = null;
            u_str_g_g = null;
        }

        if (var0 == 3) {
            u_ai_d_g[0] = u_i_d_g;
        }

        um_a_131(true, 0);
        if (u_ab_a_g[u_ai_ac[u_i_bb]] > 0) {
            u_i_bb++;
        } else if (um_a_50()) {
            u_i_bb = 0;
        }

        if (u_i_bb == u_ai_ac.length) {
            u_i_bb = 0;
            u_z_u = !u_z_u;
            if (u_z_u) {
                um_aC_156();
            }

            u_z_P = true;
        } else {
            if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                u_i_cM = 2;

                try {
                    if (!GameEngine.um_a_56(0)) {
                        GameEngine.um_a_65(6, 0, 1);
                    }
                } catch (Exception e) {
                }

                if ((u_ai_ad[u_i_d_g] & 268435455) == 94) {
                    u_z_o = true;
                    u_i_bN = -1;
                    u_i_dh = -1;
                    u_i_di = -1;
                    u_i_cA = 61;
                } else if ((u_ai_ad[u_i_d_g] & 268435455) != 25) {
                    if ((u_ai_ad[u_i_d_g] & 268435455) == u_i_e_g) {
                        u_i_cA = 4;
                    } else if ((u_ai_ad[u_i_d_g] & 268435455) == 13) {
                        u_i_cA = 68;
                    } else if ((u_ai_ad[u_i_d_g] & 268435455) == 17) {
                        u_i_cA = 69;
                        u_i_dU = 0;
                    } else if ((u_ai_ad[u_i_d_g] & 268435455) == 143) {
                        u_i_cA = 95;
                    } else if ((u_ai_ad[u_i_d_g] & 268435455) == 20) {
                        u_i_cA = 52;
                    }
                }
            }

            if (u_i_cA == -1 || u_i_cM != 0) {
                um_az_193();
                if (InGamePromotion.isAvailable() && u_z_k_g && u_i_f_g % 8 == 0) {
                    u_z_R = !u_z_R;
                    if (u_z_R) {
                        um_i_285(118 - u_aoa_a[52].um_b_198(0), u_i_cO, u_aoa_a[52].um_b_198(0), u_aoa_a[52].um_c_221(0));
                        int[] ints = new int[4];
                        u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
                        u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
                        u_graphics_a.setColor(0);
                        u_graphics_a.fillRect(0, 0, 128, 7);
                        u_graphics_a.setColor(16711680);
                        u_graphics_a.fillRect(0, 7, 128, 7);
                        u_aoa_b[0].um_a_55(1);
                        u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(23), 64, 3, 17);
                        int var3 = 22 > u_aoa_b[0].um_a_48() ? 22 : u_aoa_b[0].um_a_48();
                        int var4 = u_aoa_a[59].um_c_221(6);
                        int var5 = u_aoa_a[59].um_b_198(6);
                        u_aoa_a[59].um_a_115(u_graphics_a, 6, 128 - var5 - 2, 160 - var4 - var3 - 2, 0);
                    } else {
                        u_aoa_a[52].um_a_115(u_graphics_a, 0, 118 - u_aoa_a[52].um_b_198(0), u_i_cO, 0);
                    }

                    um_i_285(0, 0, 128, 160);
                }
            } else if (u_i_cA == 61) {
                um_a_59(14, 61);
            } else if (u_i_cA != 65 && u_i_cA != 84 && u_i_cA != 64) {
                um_d_236(u_i_cA);
            } else {
                um_a_59(13, u_i_cA);
            }
        }
    }

    private static void um_a_78(int var0, int var1, int[] ints) {
        u_i_dF = var0;
        u_str_m = GameEngine.um_a_53(var1);
        int var3 = AnimatedSprite.um_b_194() + 6 + 31;
        if (u_i_dF != -1) {
            var3 += u_aoa_a[33].um_b_198(u_i_dF) + 1 + 6;
        } else {
            var3 += 6;
        }

        if (var3 > u_aoa_a[34].um_b_198(1)) {
            u_i_dD = var3 - u_aoa_a[34].um_b_198(1);
        }

        if (u_i_dD > 0) {
            u_i_dD = 0;
        }

        u_astr_d_g = new String[ints.length];

        for (int var4 = 0; var4 < u_astr_d_g.length; var4++) {
            u_astr_d_g[var4] = GameEngine.um_a_53(ints[var4]);
        }

        u_i_dE = 0;
    }

    private static void um_a_64(int var0, int var1, int var2) {
        int[] ints;
        (ints = new int[1])[0] = var2;
        um_a_78(var0, var1, ints);
    }

    private static void um_a_88(int var0, int[] ints, int var2) {
        u_ai_ad = ints;
        u_i_cu = u_ai_ad.length;
        um_g_270(var0, var2);
        u_astr_b_g = null;
    }

    private static void um_g_270(int var0, int var1) {
        u_i_cv = var1;
        u_i_d_g = var0 < 0 ? 0 : u_ai_d_g[var0];
        if (u_i_d_g > u_i_cu) {
            u_i_d_g = 0;
        }

        u_i_ct = 0;
        if (u_i_d_g > u_i_cv - 1) {
            u_i_ct = u_i_d_g - (u_i_cv - 1);
        }
    }

    private static void um_e_253(int var0, int var1, int var2, int var3) {
        u_i_cw = var0;
        u_i_cx = var1;
        u_i_cy = var2;
        u_i_cz = var3;
    }

    private static void um_a_76(int var0, int var1, boolean var2) {
        u_i_cB = var1;
        u_i_cC = var0;
        u_z_O = var2;
    }

    private static void um_b_213(Graphics g) {
        if (u_aoa_b != null) {
            if (u_aoa_a[36] != null) {
                if (u_z_O) {
                    u_graphics_a.setColor(0);
                    fillRectClipped(0, 138, 128, 12);
                    u_graphics_a.setColor(16711680);
                    fillRectClipped(0, 149, 128, 12);
                    if (u_i_h_g == 69 && u_i_dU != 0) {
                        byte var1 = -1;
                        if (u_ai_af[u_i_dU * 2] == 202) {
                            var1 = 3;
                        }

                        if (u_ai_af[u_i_dU * 2] == 204) {
                            var1 = 4;
                        }

                        if (u_ai_af[u_i_dU * 2] == 206) {
                            var1 = 7;
                        }

                        if (u_ai_af[u_i_dU * 2] == 208) {
                            var1 = 2;
                        }

                        if (u_ai_af[u_i_dU * 2] == 210) {
                            var1 = 5;
                        }

                        if (u_ai_af[u_i_dU * 2] == 212) {
                            var1 = 6;
                        }

                        if (u_ai_af[u_i_dU * 2] == 214) {
                            var1 = 9;
                        }

                        if (var1 != -1) {
                            int var2 = um_l_300();
                            int var3 = um_m_306();
                            int var4 = um_n_312();
                            int var5 = um_o_316();
                            um_i_285(0, 0, um_j_286(), um_k_293());
                            u_aoa_a[19]
                                .um_a_115(
                                    u_graphics_a, var1, um_j_286() - u_aoa_a[19].um_b_198(var1) - 2, um_k_293() - 22 - u_aoa_a[19].um_c_221(var1) / 2 - 2, 0
                                );
                            um_i_285(var2, var3, var4, var5);
                        }
                    }

                    if (u_z_T) {
                        um_U_42(u_i_dx);
                        u_z_T = false;
                    }
                }

                if (u_aoa_b[0] != null) {
                    u_aoa_b[0].um_a_55(1);
                    if (u_i_cB != -1) {
                        if (u_i_cB == -2) {
                            um_b_200(16777215);
                            u_graphics_a.fillTriangle(0, um_k_293() - 10 + 1, 10, um_k_293() - 10 + 1, 5, um_k_293() - 1);
                        } else {
                            u_aoa_b[0].um_a_121(g, um_b_199(u_i_cB), 1, 160 - u_aoa_b[0].um_a_48() - 2, 0);
                        }
                    }

                    if (u_i_cC != -1) {
                        if (u_i_cC == -2) {
                            um_b_200(16777215);
                            u_graphics_a.fillTriangle(
                                um_j_286() - 10 + 1, um_k_293() - 10 + 1, um_j_286() - 1, um_k_293() - 10 + 1, um_j_286() - 5 + 1, um_k_293() - 1
                            );
                            return;
                        }

                        u_aoa_b[0].um_a_121(g, um_b_199(u_i_cC), 127, 160 - u_aoa_b[0].um_a_48() - 2, 24);
                    }
                }
            }
        }
    }

    private static void um_v_333(int var0) {
        u_ai_aE = new int[u_i_dR * u_i_dR];

        for (int var1 = 0; var1 < u_ai_aE.length; var1++) {
            u_ai_aE[var1] = var0;
        }
    }

    private static void um_a_131(boolean var0, int var1) {
        if (var0) {
            if (u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) {
                do {
                    u_i_d_g--;
                    if (u_i_d_g < u_i_ct) {
                        u_i_ct--;
                    }

                    if (u_i_d_g < 0) {
                        u_i_d_g = u_i_cu - 1;
                        u_i_ct = 0 > u_i_cu - u_i_cv ? 0 : u_i_cu - u_i_cv;
                    }
                } while ((u_ai_ad[u_i_d_g] & -2147483648) == Integer.MIN_VALUE);

                u_z_P = true;
            }

            if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                do {
                    u_i_d_g++;
                    if (u_i_d_g > u_i_ct + u_i_cv - 1) {
                        u_i_ct++;
                    }

                    if (u_i_d_g == u_i_cu) {
                        u_i_d_g = 0;
                        u_i_ct = 0;
                    }
                } while ((u_ai_ad[u_i_d_g] & -2147483648) == Integer.MIN_VALUE);

                u_z_P = true;
            }
        }

        if ((u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0 || u_ab_a_g[18] > 0) && (var1 & 4) != 0) {
            try {
                GameEngine.um_c_219();
                GameEngine.um_a_65(6, 0, 1);
                return;
            } catch (Exception e) {
            }
        }
    }

    private static void um_b_216(boolean var0) {
        int var1 = u_i_cx;
        if (var0) {
            boolean var2 = false;
            if (u_i_i_g == 60 && u_z_S) {
                u_i_d_g = 3;
                u_z_S = false;
            }

            int var3 = (u_i_cu < u_i_cv ? u_i_cu : u_i_cv) - 1;
            u_i_cO = -100;

            for (int var4 = 0; var4 <= var3; var4++) {
                int var5;
                if ((var5 = (u_i_ct + var4) % u_i_cu) >= 0 && var5 != u_i_d_g) {
                    String text = u_ai_ad != null ? um_b_199(u_ai_ad[var5] & 268435455) : um_b_199(u_i_cL) + " " + (var5 + 1);
                    if (u_ai_ad != null && u_astr_b_g != null && var5 < u_astr_b_g.length) {
                        text = u_astr_b_g[var5] + text;
                    }

                    um_a_112(text, false, u_i_cw, var1);
                    if (InGamePromotion.isAvailable() && text.compareTo(GameEngine.um_a_53(u_i_e_g)) == 0) {
                        u_i_cO = var1 + 3;
                    }
                }

                var1 += u_i_cy;
            }

            if (u_i_h_g == 18 && u_i_cu > u_i_cv) {
                u_aoa_a[36].um_a_115(u_graphics_a, 2, u_i_cw + 13, u_i_cx - u_aoa_a[36].um_c_221(2) - 1, 0);
                u_aoa_a[36].um_a_115(u_graphics_a, 3, u_i_cw + 13, var1 - 1, 0);
            }
        }

        int var7 = u_i_d_g;
        if (u_i_d_g >= 0) {
            String text2 = u_ai_ad != null ? um_b_199(u_ai_ad[var7] & 268435455) : um_b_199(u_i_cL) + " " + (var7 + 1);
            if (u_ai_ad != null && u_astr_b_g != null && var7 < u_astr_b_g.length) {
                text2 = u_astr_b_g[var7] + text2;
            }

            var1 = u_i_cx + u_i_cy * (u_i_d_g - u_i_ct);
            if (var0) {
                um_a_112(text2, true, u_i_cw, var1);
                return;
            }

            int var9 = um_l_300();
            int var10 = um_m_306();
            int var11 = um_n_312();
            int var12 = um_o_316();
            um_i_285(0, var1, um_j_286(), 13);
            um_a_112(text2, true, u_i_cw, var1);
            um_i_285(var9, var10, var11, var12);
        }
    }

    private static void um_a_112(String text, boolean var1, int var2, int var3) {
        int[] ints = new int[4];
        int[] ints2 = new int[4];
        if (u_i_h_g == 18) {
            u_aoa_a[38].um_a_149(ints, 0, 0, 0, 0);
            u_aoa_a[38].um_a_148(ints2, 0, 0);
        } else if (u_i_h_g == 61 || u_i_h_g == 60) {
            u_aoa_a[38].um_a_149(ints, 1, 0, 0, 0);
            u_aoa_a[38].um_a_148(ints2, 1, 0);
        }

        if (u_i_cM > 0) {
            u_i_cM--;
        }

        if (var1) {
            if (u_i_h_g != 61 && u_i_h_g != 60) {
                u_aoa_a[38].um_a_115(u_graphics_a, 0, -ints[0], var3, 0);
            } else {
                u_aoa_a[38].um_a_115(u_graphics_a, 1, -ints[0], var3, 0);
            }

            if (u_i_cM % 2 == 0) {
                u_aoa_b[0].um_a_55(2);
            } else {
                u_aoa_b[0].um_a_55(1);
            }
        } else {
            if (u_i_h_g != 61 && u_i_h_g != 60) {
                u_aoa_a[38].um_a_115(u_graphics_a, 0, -ints[0] - (ints2[2] - ints2[0]), var3, 0);
            } else {
                u_aoa_a[38].um_a_115(u_graphics_a, 1, -ints[0] - (ints2[2] - ints2[0]), var3, 0);
            }

            u_aoa_b[0].um_a_55(1);
        }

        um_b_200(16777215);
        if (InGamePromotion.isAvailable() && text.compareTo(GameEngine.um_a_53(u_i_e_g)) == 0) {
            u_i_cO = var3 + 3;
            if (var1) {
                u_aoa_b[0].um_a_55(2);
            } else {
                u_aoa_b[0].um_a_55(3);
            }
        }

        int var6 = 0;
        if (var1) {
            u_graphics_a.setClip(ints2[2] - ints2[0] + 3, 0, ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 3, 160);
        } else {
            u_graphics_a.setClip(3, 0, ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 3, 160);
        }

        var6 = ints[2] - ints[0] - 2 * (ints2[2] - ints2[0]) - 6;
        u_aoa_b[0].um_a_102(text, 0, -1);
        int var7;
        if ((var7 = AnimatedSprite.um_b_194()) > var6 && var1) {
            var2 += u_i_cN;
            u_i_cN -= 2;
            if (u_i_cN < -var7) {
                u_i_cN = ints[2] - ints[0] - (ints2[2] - ints2[0]) - 33;
            }
        } else if (var7 > var6) {
            int var8 = 0;

            while (AnimatedSprite.um_b_194() > var6) {
                var8++;
                u_aoa_b[0].um_a_102(text, 0, text.length() - var8);
            }

            var8 = text.length() - var8;
            text = text.substring(0, var8 - 3) + "...";
        }

        if (var1) {
            u_aoa_b[0].um_a_121(u_graphics_a, text, var2 + (ints2[2] - ints2[0]) + 2, var3 + 3, 20);
        } else {
            u_aoa_b[0].um_a_121(u_graphics_a, text, 2, var3 + 3, 20);
        }

        u_graphics_a.setClip(0, 0, 128, 160);
    }

    private static void um_w_335(int var0) throws Exception {
        if (u_z_h_g) {
            um_a_64(0, 13, 14);
            um_a_147(u_ai_aG);
            u_i_cA = -1;
            um_a_76(2, 0, true);
            u_z_P = true;
        }

        if (var0 == 3) {
            u_ai_d_g[4] = u_i_d_g;
        }

        um_a_85(u_i_g_g, true, 1);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            if ((u_ai_aF[u_i_dS] & 268435455) == 12) {
                u_z_q = !u_z_q;
                um_Q_33();
                u_z_P = true;
            } else if ((u_ai_aF[u_i_dS] & 268435455) == 92) {
                u_z_a_g = !u_z_a_g;
                if (u_z_a_g) {
                    um_c_222(1638);
                }

                um_k_294();
                u_z_P = true;
            } else if ((u_ai_aF[u_i_dS] & 268435455) == 16) {
                u_i_cA = 99;
            }

            try {
                if (!GameEngine.um_a_56(0) && (u_ai_aF[u_i_dS] & 268435455) != 92) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cA = 18;
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        } else {
            boolean var2 = u_z_P | u_z_g_g;
            um_ae_172();
            if (var2) {
                u_z_P = false;
            }
        }
    }

    private static void um_ae_172() {
        um_e_255(false);
        byte var0 = 0;
        if (u_i_h_g == 68) {
            if (u_i_dS == 0) {
                u_i_cP = 7829367;
                u_i_cQ = 2236962;
            } else if (u_i_dS == 1) {
                u_i_cQ = 7829367;
                u_i_cP = 2236962;
            } else {
                u_i_cP = 2236962;
                u_i_cQ = 2236962;
            }

            var0 = 40;
            um_b_205(3, 60, 40);
        }

        if (u_i_h_g != 99 && u_i_h_g != 98) {
            um_h_277(64, (160 - var0) / 2 + var0 / (2 * u_ai_aG.length));
        }
    }

    private static void um_b_205(int var0, int var1, int var2) {
        for (int var3 = 0; var3 < u_ai_aG.length; var3++) {
            u_graphics_a.setColor(u_i_dS == var3 ? 7829367 : 2236962);
            fillRectClipped(var0, var1 + var3 * var2 / u_ai_aG.length, 128 - var0 * 2, var2 / u_ai_aG.length);
        }

        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(var0 - 1, var1 - 1, 128 - var0 * 2 + 1, var2 + 1);
    }

    private static void um_a_147(int[] ints) {
        u_i_dS = 0;
        u_ai_aF = ints;
    }

    private static void um_a_85(int var0, boolean var1, int var2) {
        if (var1) {
            if (u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) {
                u_i_dS--;
                if (u_i_dS < 0) {
                    u_i_dS = u_ai_aF.length - 1;
                }

                u_z_P = true;
            } else if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                u_i_dS++;
                if (u_i_dS >= u_ai_aF.length) {
                    u_i_dS = 0;
                }

                u_z_P = true;
            }
        }

        if ((u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) && (var2 & 4) != 0) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }

                return;
            } catch (Exception e) {
            }
        }
    }

    private static void um_h_277(int var0, int var1) {
        int var2 = var0;
        int var3 = var1;

        for (int var4 = 0; var4 < u_ai_aF.length; var4++) {
            if (var4 == u_i_dS) {
                if (u_i_h_g == 99 || u_i_h_g == 52) {
                    u_aoa_a[36].um_a_115(u_graphics_a, 0, 33, var3 - 2, 0);
                }

                u_aoa_b[0].um_a_55(2);
            } else {
                u_aoa_b[0].um_a_55(1);
            }

            byte var5 = -1;
            if (u_ai_aF[var4] == 4) {
                var5 = (byte)(u_z_q ? 10 : 11);
            } else if (u_ai_aF[var4] == 9) {
                var5 = (byte)(u_z_p ? 11 : 10);
            } else if (u_ai_aF[var4] == 12) {
                var5 = (byte)(u_z_q ? 10 : 11);
            } else if (u_ai_aF[var4] == 92) {
                var5 = (byte)(u_z_a_g ? 10 : 11);
            }

            if (u_i_h_g != 99 && u_i_h_g != 52) {
                String text = "";
                text = text + GameEngine.um_a_53(u_ai_aF[var4]);
                if (var5 != -1) {
                    text = text + "  " + GameEngine.um_a_53(var5);
                }

                u_aoa_b[0].um_a_121(u_graphics_a, text, 64, var3, 3);
            } else if (var5 == -1) {
                u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(u_ai_aF[var4]), var2, var3, 3);
            } else {
                u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(u_ai_aF[var4]) + " " + GameEngine.um_a_53(var5), var2, var3, 3);
            }

            var3 += 20;
        }
    }

    private static void um_af_173() throws Exception {
        if (u_z_h_g) {
            u_i_cR = 0;
            u_image_a_g = Image.createImage(128, 160);
            u_graphics_b = u_image_a_g.getGraphics();
            um_a_64(-1, 143, 0);
            u_i_dY = 2;
            u_i_q_g = -1;
            u_i_p_g = 144;
            u_i_o_g = 0;
            u_str_b_g = GameEngine.um_a_53(u_i_p_g);
            u_str_b_g = u_str_b_g.replace('^', '\n');
            u_i_r_g = 0;
            u_str_c_g = GloftSORA.u_gloftSORA_a.getAppProperty("MIDlet-Version");
            if (u_str_c_g == null || u_str_c_g.length() == 0) {
                u_str_c_g = "0.0.0";
            }

            um_a_76(2, -1, true);
            um_aa_168();
            um_b_200(0);
            um_h_278(0, 0, um_j_286(), um_k_293());
            um_ab_169();
        }

        if (u_ab_a_g[19] > 0) {
            um_d_236(18);
        } else {
            if ((u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) && u_i_dY < 8) {
                u_i_dY++;
            } else if ((u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) && u_i_dY > 0) {
                u_i_dY--;
            }

            int var0;
            int var1 = (var0 = (u_i_q_g + u_i_dY) % 143) / 11;
            if (u_i_r_g > 0) {
                um_aa_168();
                if (u_i_r_g == 43) {
                    fillRectClipped(0, var0, 128, 43);
                    u_i_o_g = u_str_b_g.length() + 1;
                    u_graphics_a.setColor(0);
                    u_graphics_a.fillRect(9, var0, 110, 30);
                    if (var0 + u_i_r_g > 160) {
                        int var2 = 160 - var0 - u_aoa_b[0].u_as_e[1];
                        u_graphics_a.setColor(0);
                        fillRectClipped(0, 0, 128, 43 - var2);
                        u_graphics_a.setColor(0);
                        fillRectClipped(9, 0, 110, 30 - var2);
                    }

                    u_graphics_a.setColor(0);
                }

                um_ab_169();
                u_i_r_g--;
            } else if (u_i_q_g / 11 != var1) {
                if (u_i_o_g >= u_str_b_g.length()) {
                    u_i_p_g++;
                    if (u_i_p_g <= 190) {
                        u_str_b_g = null;
                        String text = GameEngine.um_a_53(u_i_p_g);
                        if (u_i_p_g == 145) {
                            text = text + "  " + u_str_c_g;
                        }

                        u_str_b_g = text;
                        u_i_o_g = 0;
                    } else if (u_i_p_g > 203) {
                        u_i_q_g = -1;
                        u_i_p_g = 144;
                        u_i_o_g = 0;
                        u_str_b_g = GameEngine.um_a_53(u_i_p_g);
                    }

                    u_str_b_g = u_str_b_g.replace('^', '\n');
                }

                um_aa_168();
                var1 *= 11;
                fillRectClipped(0, var1, 128, 11);
                if (u_str_b_g.length() != 0 && u_i_p_g <= 190 && u_i_r_g == 0) {
                    int var4 = u_i_o_g;

                    while (var4 < u_str_b_g.length() && u_str_b_g.charAt(var4) == ' ') {
                        var4++;
                    }

                    u_i_o_g = um_a_103(u_str_b_g, 0, var4, 128);
                    AnimatedSprite.u_i_j = var4;
                    AnimatedSprite.u_i_k = u_i_o_g;
                    if (u_str_b_g.charAt(0) == 165 && AnimatedSprite.u_i_j == 0) {
                        AnimatedSprite.u_i_j++;
                    }

                    if (u_i_cR != 0) {
                        u_aoa_b[0].um_a_55(u_i_cR);
                    }

                    um_a_105(u_str_b_g, 0, 64, var1 + u_aoa_b[0].u_as_e[1], 17);
                    AnimatedSprite.u_i_j = -1;
                    AnimatedSprite.u_i_k = -1;
                    u_i_o_g++;
                }

                um_ab_169();
            }

            u_graphics_a.setClip(0, 0, 128, 160);
            um_b_200(0);
            um_h_278(0, 0, um_j_286(), um_k_293());
            um_e_255(false);
            u_i_q_g = var0;
            if (var0 < 125) {
                um_b_206(0, 25, 128, 125 - var0);
                u_graphics_a.drawImage(u_image_a_g, 0, 25 - var0 - 18, 0);
            }

            var1 = Math.min(var0, 125);
            um_b_206(0, 150 - var1, 128, var1);
            u_graphics_a.drawImage(u_image_a_g, 0, 150 - var0, 0);
            u_graphics_a.setClip(0, 0, 128, 160);
        }
    }

    private static void um_ag_174() throws Exception {
        if (u_z_h_g) {
            um_a_64(-1, 17, 0);
            um_a_76(2, -1, true);
            um_i_284(0, u_ai_af.length / 2);
            um_c_231(true);
            u_i_cW = 1;
        }

        if (u_z_h_g || u_z_g_g) {
            um_e_255(false);
        }

        um_i_281();
        if (u_ab_a_g[19] > 0) {
            um_d_236(18);
        }

        if (u_i_cU == u_i_dU && !u_z_h_g) {
            if (u_i_cT < 10) {
                u_i_cT++;
                return;
            }
        } else {
            u_i_cV = 0;
            String text = (um_a_101(GameEngine.um_a_53(u_ai_af[u_i_dU * 2]), 0, 100) + "\n\n" + um_a_101(GameEngine.um_a_53(u_ai_af[u_i_dU * 2 + 1]), 0, 100))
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

            u_astr_c_g = new String[var1];
            int var4 = 0;
            var3 = 0;

            while (var4 < var1) {
                if ((var2 = text.indexOf("\n", var3)) < 0) {
                    var2 = text.length();
                }

                u_astr_c_g[var4++] = text.substring(var3, var2);
                var3 = var2 + 1;
            }

            u_i_cU = u_i_dU;
            u_i_cS = 0;
            u_i_cT = 0;
        }

        boolean var5 = false;
        um_i_285(0, 28, um_j_286(), um_k_293() - 28);
        um_b_200(0);
        um_h_278(0, 28, um_j_286(), um_k_293() - 28 - 22);
        um_i_285(0, 28, um_j_286(), um_k_293() - 28 - 22 - u_aoa_b[0].um_a_48() - 5);
        if ((u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) && u_i_cW < 10) {
            u_i_cW++;
        } else if ((u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) && u_i_cW > 0) {
            u_i_cW--;
        }

        int var6 = 5;

        for (int i = 0; var6 <= 110 - u_aoa_b[0].um_a_48() - 3 && i + u_i_cV < u_astr_c_g.length; var6 += u_aas_a[0][1] + u_aas_a[0][2]) {
            if (u_i_cS >= u_aas_a[0][1] + u_aas_a[0][2] + 3) {
                u_i_cS = 3;
                u_i_cV++;
            }

            if (u_i_cV == u_astr_c_g.length) {
                u_i_cV = 0;
                u_i_cS = 36 - (um_k_293() - 22 - u_aoa_b[0].um_a_48() - 3);
                break;
            }

            if (u_i_cV + i - 1 >= 0) {
                u_aoa_b[0].um_a_55(AnimatedSprite.um_a_94(u_astr_c_g[u_i_cV + i - 1]));
            }

            u_aoa_b[0].um_a_122(u_graphics_a, u_astr_c_g[u_i_cV + i++], um_j_286() / 2, 31 - u_i_cS + var6, 17, false);
        }

        if (var6 >= 110 - u_aoa_b[0].um_a_48() - 3 || u_i_cV != 0) {
            u_i_cS = u_i_cS + u_i_cW;
        }

        u_aoa_b[0].um_a_55(2);
        um_i_285(0, 0, um_j_286(), um_k_293());
        um_a_105("< " + (u_i_dU + 1) + "/" + u_ai_af.length / 2 + " >", 0, um_j_286() >> 1, um_k_293() - 22 - 2 - u_aoa_b[0].um_a_48(), 1);
    }

    private static void um_i_284(int var0, int var1) {
        u_i_dU = var0;
        u_i_dV = var1;
        um_A_2(36);
    }

    private static void um_c_231(boolean var0) {
        um_c_228(0, var0);
        um_c_228(1, var0);
    }

    private static void um_d_243(boolean var0) {
        u_z_U = var0;
        um_c_228(2, var0);
        um_c_228(3, var0);
    }

    private static int um_e_247(int var0) {
        return u_i_en + var0;
    }

    private static void um_x_337(int var0) {
        u_aoa_a[41].um_b_198(14);
        u_aoa_a[41].um_c_221(14);
    }

    private static void um_b_208(int var0, boolean var1) {
        int var2 = u_i_em;
        u_aoa_a[41].um_b_198(14);
        u_aoa_a[41].um_c_221(14);
        int var3 = um_e_247(0);
        int var4 = um_e_247(3);
        switch (um_f_259(2)) {
            case 1:
                var3 = um_e_247(1);
                break;
            case 2:
                if (u_i_d_g > 0 || u_z_W) {
                    var3 = um_e_247(2);
                }
        }

        switch (um_f_259(3)) {
            case 1:
                var4 = um_e_247(4);
                break;
            case 2:
                if (u_i_d_g < u_ai_aI.length / 2 - 1 && um_m_310(6) || u_z_W) {
                    var4 = um_e_247(5);
                }
        }

        if (u_i_eo == -1) {
            u_oa_e.um_a_115(u_graphics_a, var3, var2, var0 + 4, 0);
        } else {
            u_oa_e.um_a_115(u_graphics_a, var3, u_i_eo, var0 + 4, 0);
        }

        if (u_ai_aI[0] != -1) {
            AnimatedSprite sprite = u_aoa_a[33];
            int var6 = 1;
            if (u_i_h_g != 87 || u_i_dG != 0) {
                um_k_299(var2 + u_i_d_g * 14, 136, 13, 13);
            }

            for (byte var7 = 0; var7 < u_ai_aI.length; var6++) {
                int var8 = u_ai_aI[var7 + 0];
                int var9 = var2 + (14 - sprite.um_b_198(var8) >> 1);
                int var10 = var0 + (15 - sprite.um_c_221(var8) >> 1);
                int var11 = u_i_em + (14 - sprite.um_b_198(var8) >> 1);
                if (um_m_310(var6)) {
                    sprite.um_a_55(0);
                } else {
                    sprite.um_a_55(1);
                }

                if (var8 == 0 && um_p_319() > 0 && !um_m_308()) {
                    u_graphics_a.setClip(var11, var10, sprite.um_b_198(var8), 15);
                    u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
                    u_graphics_a.setClip(0, 0, 128, 160);
                }

                sprite.um_a_115(u_graphics_a, var8, var9, var10, 0);
                if (var8 == 0 && um_p_319() > 0 && um_m_308()) {
                    sprite.um_a_115(u_graphics_a, 10, var11, var10, 0);
                }

                var7 += 2;
                var2 += 14;
            }

            if (u_i_eo == -1) {
                u_oa_e.um_a_115(u_graphics_a, var4, var2, var0 + 4, 0);
            } else {
                u_oa_e.um_a_115(u_graphics_a, var4, um_j_286() - u_i_eo, var0 + 4, 0);
            }

            if (u_z_U && var1) {
                um_x_337(var0);
            }
        } else {
            var2 += 14 * (u_ai_aI.length / 2);
            if (u_i_eo == -1) {
                u_oa_e.um_a_115(u_graphics_a, var4, var2, var0 + 4, 0);
            } else {
                u_oa_e.um_a_115(u_graphics_a, var4, um_j_286() - u_i_eo, var0 + 4, 0);
            }
        }

        boolean var12 = false;
    }

    private static void um_y_339(int var0) {
        um_a_75(3, var0 + 10, 1, true);
        um_a_75(125 - u_oa_d.um_b_198(0), var0 + 10, 0, false);
    }

    private static boolean um_i_281() {
        if (u_i_da == 0) {
            if (um_f_259(1) == 2 && um_f_259(0) == 2) {
                um_ai_176();
            }

            if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
                if (u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
                    if (u_i_h_g == 69 || (!u_z_o || !um_i_283(u_i_dU)) && (u_i_n_g != 1 || u_ai_aC == null || !um_l_304(u_ai_aD[u_ai_aC[u_i_dU] + 2]))) {
                        return um_j_288();
                    } else if (u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0) {
                        u_z_P = true;
                        return true;
                    } else if (u_ab_a_g[12] > 0 || u_ab_a_g[9] > 0) {
                        u_z_P = true;
                        return true;
                    } else {
                        return um_j_288();
                    }
                } else {
                    if (u_i_dU < u_i_dV - 1) {
                        u_i_dU++;
                    } else {
                        u_i_dU = 0;
                    }

                    u_i_dy = 123;
                    u_i_cY = 0;
                    um_z_341(1);
                    u_z_P = true;
                    return true;
                }
            } else {
                if (u_i_dU > 0) {
                    u_i_dU--;
                } else {
                    u_i_dU = u_i_dV - 1;
                }

                u_i_dy = 123;
                u_i_cY = 0;
                um_z_341(0);
                u_z_P = true;
                return true;
            }
        } else {
            return um_j_288();
        }
    }

    private static void um_ah_175() {
        u_ai_ah = new int[6];
    }

    private static boolean um_j_288() {
        if (u_i_cX != -1) {
            u_j_l = u_j_l + u_i_g_g;
            u_ai_ah[u_i_cX] = 2;
            u_i_cX = -1;
            return true;
        } else {
            return false;
        }
    }

    private static void um_z_341(int var0) {
        if (var0 < u_ai_ah.length && var0 >= 0) {
            if (var0 != u_i_cX) {
                if (u_i_cX != -1) {
                    u_ai_ah[u_i_cX] = 2;
                }

                u_i_cX = var0;
                u_ai_ah[u_i_cX] = 1;
                u_j_l = 0L;
            }
        }
    }

    private static int um_f_259(int var0) {
        return var0 < u_ai_ah.length && var0 >= 0 ? u_ai_ah[var0] : 0;
    }

    private static void um_c_228(int var0, boolean var1) {
        if (var0 < u_ai_ah.length && var0 >= 0) {
            u_ai_ah[var0] = var1 ? 2 : 0;
        }
    }

    private static void um_A_2(int var0) {
        u_oa_d = u_aoa_a[var0];
        u_i_dW = 1;
        u_z_V = true;
    }

    private static void um_ai_176() {
        if (u_z_V) {
            u_i_dX = u_i_dX - u_i_dW;
            if (u_i_dX <= GameEngine.um_a_52(2)) {
                u_i_dX = GameEngine.um_a_52(2);
                u_i_dW = -1;
                u_z_V = false;
                return;
            }
        } else {
            u_i_dW = GameEngine.um_b_198(u_i_dW * 1);
            u_i_dX = u_i_dX + u_i_dW;
            if (u_i_dX >= GameEngine.um_a_52(12)) {
                u_i_dX = GameEngine.um_a_52(12);
                u_i_dW = 1;
                u_z_V = true;
            }
        }
    }

    private static void um_a_75(int var0, int var1, int var2, boolean var3) {
        var0 += var3 ? -GameEngine.um_b_198(u_i_dX) : GameEngine.um_b_198(u_i_dX);
        u_oa_d.um_a_115(u_graphics_a, var2, var0, var1, 0);
    }

    private static void um_B_4(int var0) {
        if (u_astr_d_g != null && u_astr_d_g.length == 1) {
            u_astr_d_g[0] = GameEngine.um_a_53(var0);
        }
    }

    private static void um_a_97(String text) {
        u_astr_d_g[0] = text;
    }

    private static void um_aj_177() {
        um_e_255(true);
    }

    private static void um_e_255(boolean var0) {
        if (u_aoa_a[37] != null) {
            int[] ints = new int[4];
            u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
            u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
            if (u_i_h_g == 61) {
                int var2 = 22 > u_aoa_b[0].um_a_48() ? 22 : u_aoa_b[0].um_a_48();
                int var3 = u_aoa_a[59].um_c_221(6);
                int var4 = u_aoa_a[59].um_b_198(6);
                u_aoa_a[59].um_a_115(u_graphics_a, 6, 128 - var4 - 2, 160 - var3 - var2 - 2, 0);
            }
        }

        u_graphics_a.setColor(0);
        u_graphics_a.fillRect(0, 0, 128, 11);
        u_graphics_a.setColor(16711680);
        u_graphics_a.drawLine(0, 7, 127, 7);
        u_graphics_a.drawLine(0, 9, 127, 9);
        u_graphics_a.fillRect(0, 11, 128, 7);
        u_aoa_b[0].um_a_55(1);
        u_aoa_b[0].um_a_121(u_graphics_a, u_str_m, 64, 4, 17);
        if (var0) {
            int var5 = 55;
            if (66 == u_i_h_g) {
                var5 -= 10;
            }

            if (u_aoa_a[59] != null) {
                if (u_i_h_g == 66 && u_i_n_g == 1) {
                    var5 = 40;
                }

                u_aoa_a[59].um_a_115(u_graphics_a, 1, 0, var5, 0);
            }

            if (u_i_h_g == 67) {
                int var6;
                u_str_h_g = GameEngine.um_a_53(var6 = 323 + GameEngine.randomRange(0, 1000) % 6);
            }

            int[] ints2 = new int[4];
            u_aoa_a[59].um_a_149(ints2, 1, 0, 0, 0);
            u_aoa_b[0].um_a_102(u_astr_d_g[u_i_dE], 0, -1);
            int var8;
            if ((var8 = AnimatedSprite.um_b_194()) > ints2[2] - ints2[0] - 25) {
                u_i_cY--;
                if (u_i_cY < -var8) {
                    u_i_cY = ints2[2] - ints2[0] - 25;
                }
            }

            u_graphics_a.setClip(0, 0, ints2[2] - ints2[0] - 20, 160);
            if (u_i_n_g == 1 && u_i_h_g == 66 && u_i_dU == 0) {
                u_astr_d_g[u_i_dE] = GameEngine.um_a_53(128);
            }

            u_aoa_b[0].um_a_121(u_graphics_a, u_astr_d_g[u_i_dE], u_i_cY + 5, var5 + 3, 20);
            u_graphics_a.setClip(0, 0, 128, 160);
        }
    }

    private static void um_C_6(int var0) throws Exception {
        if (u_i_n_g == 1) {
            um_P_32(u_i_cn - 2);
        } else {
            um_P_32(u_i_cn);
        }

        if (u_z_h_g) {
            u_i_da = 0;
            um_O_30(u_ai_ao[1]);
            um_M_26(u_ai_ao[2]);
            if (u_i_dh != -1 && um_j_290(u_i_dh)) {
                u_i_dU = u_i_dh;
            } else {
                u_i_dU = 0;
            }

            u_i_d_g = u_i_dU;
            um_D_8(0);
            um_a_76(2, 0, true);
            u_i_cA = -1;
            int var1 = 5 * u_i_dU;
            um_a_64(6, 27, u_ai_ag[var1 + 0]);
            um_E_10(u_ai_ag[var1 + 3]);
            if (u_i_n_g == 1) {
                um_i_284(u_i_dU, u_ai_aq.length / 3);
                u_i_cZ = u_ai_aB[u_i_dU];
            } else {
                um_i_284(u_i_dU, u_ai_ag.length / 5);
            }

            um_c_231(true);
            u_z_P = true;
            u_z_o = true;
            u_i_dy = 123;
            u_i_cY = 0;
        }

        if (var0 == 3) {
            u_ai_d_g[7] = u_i_dU;
            u_image_d_g = null;
            u_image_e_g = null;
        }

        um_a_131(false, 0);
        if (um_i_281()) {
            u_z_P = true;
            if (u_i_n_g == 1) {
                um_B_4(u_ai_aB[u_i_dU]);
                um_E_10(u_ai_aB[u_i_dU]);
            } else {
                int var2 = 5 * u_i_dU;
                um_B_4(u_ai_ag[var2 + 0]);
                um_E_10(u_ai_ag[var2 + 3]);
            }

            um_D_8(1);
        } else if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!GameEngine.um_a_56(0) && um_j_290(u_i_bU)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if (u_i_n_g == 1) {
                u_i_cZ = u_ai_aB[u_i_dU];
            }

            int var4 = 5 * u_i_dU;
            u_i_bU = u_ai_ag[var4 + 4];
            if (!um_j_290(u_i_bU)) {
                u_z_T = true;
                um_aM_166();
                return;
            }

            u_i_cD = 0;
            u_i_cE = 13097;
            if (u_i_n_g == 1) {
                u_b_c_g = (byte)u_i_dU;
            }

            u_i_cA = 40;
            u_i_da = 0;
        } else if (u_ab_a_g[19] > 0) {
            u_i_cA = 67;
            u_i_da = 0;
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        } else {
            boolean var5;
            if (var5 = u_z_P | u_z_g_g) {
                boolean var6 = false;
                int var7 = 0;
                int var8 = 5 * u_i_dU;
                int var9 = u_ai_ag[var8 + 4];
                um_aj_177();
                var7 = 140;
                int var10 = 128;
                if (u_i_n_g == 1) {
                    int[] ints = new int[4];
                    u_aoa_a[40].um_a_149(ints, 0, 0, 0, 0);
                    var10 = 95 - (ints[3] - ints[1]) - 2;
                    um_y_339(63);
                    int var12 = 5 * u_ai_aq[u_i_dU * 3 + 0];
                    int var13 = u_ai_ag[var12 + 1];
                    um_a_125(u_aimage_b_g[var13], (128 - u_aimage_b_g[var13].getWidth() * 2) / 3, 84, 20);
                    int var14 = 5 * u_ai_aq[u_i_dU * 3 + 1];
                    int var15 = u_ai_ag[var14 + 1];
                    um_a_125(u_aimage_b_g[var15], 128 - (128 - u_aimage_b_g[var15].getWidth() * 2) / 3, 84, 24);
                    int var16 = 5 * u_ai_aq[u_i_dU * 3 + 2];
                    int var17 = u_ai_ag[var16 + 1];
                    um_a_125(u_aimage_b_g[var17], 64 - u_aimage_b_g[var17].getWidth() / 2, 99, 20);
                } else {
                    var7 -= 8;
                    var10 -= 20;
                    if (u_i_n_g == 0) {
                        um_y_339(88 + u_i_da * u_aimage_b_g[u_ai_ag[var8 + 1]].getHeight());
                        if (u_ab_a_g[12] > 0 || u_ab_a_g[11] > 0 || u_ab_a_g[3] > 0 || u_ab_a_g[9] > 0) {
                            if (u_i_da == 0) {
                                u_i_da = 1;
                            } else {
                                u_i_da = 0;
                            }
                        }

                        if (u_i_da == 1) {
                            if (u_ab_a_g[13] > 0 || u_ab_a_g[5] > 0) {
                                if (u_i_db > 0) {
                                    u_i_db--;
                                }

                                if (u_i_db == 0) {
                                    u_i_db = 5;
                                }
                            }

                            if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                                if (u_i_db < 6) {
                                    u_i_db++;
                                }

                                if (u_i_db == 6) {
                                    u_i_db = 1;
                                }
                            }
                        }

                        um_a_106(GameEngine.um_a_53(43) + "  " + u_i_db, 0, 64, 88 + u_aimage_b_g[u_ai_ag[var8 + 1]].getHeight() + 7, 65, true);
                    } else {
                        um_y_339(88);
                    }

                    switch (u_i_dT) {
                        case 0:
                            um_a_125(u_aimage_b_g[u_ai_ag[var8 + 1]], 64 - u_aimage_b_g[u_ai_ag[var8 + 1]].getWidth() / 2, 92, 20);
                            break;
                        case 1:
                            um_a_125(u_aimage_b_g[u_ai_ag[var8 + 1]], 64 - u_aimage_b_g[u_ai_ag[var8 + 1]].getWidth() / 2, 92, 20);
                    }
                }

                if (u_i_n_g == 3) {
                    u_aoa_b[0].um_a_121(u_graphics_a, "" + um_a_53(u_ai_ap[u_i_dU]), 64, var7 + u_aimage_b_g[u_ai_ag[var8 + 1]].getHeight() / 2 - 20, 17);
                }

                if (!um_j_290(var9)) {
                    u_aoa_a[40].um_a_115(u_graphics_a, 0, 64, var10 - 8, 1);
                    um_a_76(2, -1, true);
                    u_z_T = true;
                    um_aM_166();
                    return;
                }

                if (u_i_n_g == 1) {
                    boolean var18 = false;
                    if (u_i_n_g != 1) {
                        var10 = var7 - 44 - 13 - 1;
                    } else {
                        var10 -= 13;
                    }

                    switch (u_i_bM) {
                        case 0:
                            if (u_az_d[u_i_dU]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(51, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(52, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 + 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 2, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 2, 30, 30, 0, 360);
                            }
                            break;
                        case 1:
                            if (u_az_e[u_i_dU]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(51, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(52, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 + 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 2, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 2, 30, 30, 0, 360);
                            }
                            break;
                        case 2:
                            if (u_az_f[u_i_dU]) {
                                u_graphics_a.setColor(16769024);
                                u_graphics_a.drawArc(51, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(52, var10 - 13, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 + 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 26, 26, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(51, var10 - 13 - 1, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13, 28, 28, 0, 360);
                                u_graphics_a.drawArc(50, var10 - 13 - 2, 28, 28, 0, 360);
                                u_graphics_a.drawArc(49, var10 - 13 - 2, 30, 30, 0, 360);
                            }
                    }
                }

                um_a_76(2, 0, true);
                u_z_T = false;
            }
        }
    }

    private static Image um_a_63(int var0, int var1, int var2) {
        int[] ints = new int[var0 * var1];
        Object obj = null;

        for (int var5 = 0; var5 < ints.length; var5++) {
            ints[var5] = var2;
        }

        return Image.createRGBImage(ints, var0, var1, true);
    }

    private static void um_D_8(int var0) {
        u_i_dT = var0;
    }

    private static void um_E_10(int var0) {
        um_f_264(var0, 30, 1, 8);
    }

    private static void um_f_264(int var0, int var1, int var2, int var3) {
        u_str_n = GameEngine.um_a_53(var0);
        u_i_dY = var2;
        u_aoa_b[0].um_a_102(u_str_n, 0, u_str_n.length());
    }

    private static void um_a_87(int var0, boolean var1, boolean var2, boolean var3) throws Exception {
        u_i_dG = -1;
        int var4 = 0;
        u_ai_aC = new int[u_ai_aD.length / 10];
        GameEngine.um_a_98("/5");

        for (byte var5 = 0; var5 < u_ai_aD.length; var5 += 10) {
            int var6 = u_ai_aD[var5 + 2];
            if ((!var1 || (!var3 || um_i_283(var6)) && um_l_304(var6)) && (!var2 || um_k_297(var6))) {
                u_ai_aC[var4++] = var5;
                int var7 = u_ai_aD[var5 + 3];
                if (u_aoa_a[var7] == null) {
                    um_a_84(var7, false);
                }
            }
        }

        GameEngine.um_a_49();
        um_i_284(var0, var4);
        um_F_12(0);
    }

    private static void um_F_12(int var0) {
        switch (var0) {
            case 0:
                u_i_dH = 0;
                u_i_dJ = u_i_dQ;
                break;
            case 1:
                u_i_dH = 0;
        }

        u_i_dI = var0;
    }

    private static boolean um_d_237(int var0) {
        if (u_i_dI == 1) {
            return true;
        }

        u_i_dJ -= var0;
        switch (u_i_dI) {
            case 0:
                u_i_dH = 0 + 0 * (u_i_dQ - u_i_dJ) / u_i_dQ;
                if (u_i_dH >= 0) {
                    u_i_dH = 0;
                    um_F_12(u_i_dI + 1);
                }

                u_z_P = true;
            default:
                return false;
        }
    }

    private static void um_ak_178() {
        u_i_de = u_ai_aC[u_i_dU];
        int var0 = u_ai_aD[u_i_de + 2];
        int var1 = u_ai_aD[u_i_de + 3];
        int var2 = u_aoa_a[35].um_b_198(0);
        int var3 = u_aoa_a[35].um_c_221(0);
        int var4 = u_aoa_a[35].um_b_198(6 + u_i_dU);
        int var5 = 128 - 6 * var2 >> 1;
        int var6 = u_aoa_a[40].um_b_198(0);

        for (u_i_dc = 0; u_i_dc < 6; u_i_dc++) {
            if (u_i_dc != u_i_dU) {
                u_aoa_a[35].um_a_115(u_graphics_a, u_i_dc, var5 + u_i_dc * var2, 24, 0);
                int var7 = u_ai_aC[u_i_dc];
                int var8;
                if (!um_i_283(var8 = u_ai_aD[var7 + 2])) {
                    u_aoa_a[40].um_a_115(u_graphics_a, 0, var5 + u_i_dc * var2 + var2 - 5, 24 + var3 + var6 - 9, 0);
                }
            }
        }

        if (u_i_dU == 0) {
            u_aoa_a[35].um_a_115(u_graphics_a, 6 + u_i_dU, 0, 21, 0);
        } else if (u_i_dU == 5) {
            u_aoa_a[35].um_a_115(u_graphics_a, 6 + u_i_dU, 128 - var4, 21, 0);
        } else {
            u_aoa_a[35].um_a_115(u_graphics_a, 6 + u_i_dU, var5 + u_i_dU * var2 - (var4 - var2) / 2, 21, 0);
        }

        boolean var9 = false;
        boolean var10 = false;
        u_aoa_a[var1].um_a_115(u_graphics_a, 0, 2, 80, 0);
        if (!um_i_283(var0)) {
            u_aoa_a[40].um_a_115(u_graphics_a, 0, 2 + u_aoa_a[var1].um_b_198(0) >> 1, 80 + u_aoa_a[var1].um_c_221(0) - 10, 1);
            um_a_76(2, -1, true);
            u_z_T = true;
            u_i_dx = u_ai_az[var0 - 3];
        } else {
            um_a_76(2, 0, true);
            u_z_T = false;
        }

        int[] ints = new int[]{2, 4, 1};
        int var12 = 75;
        int var13 = u_aoa_b[0].um_a_48();

        for (u_i_dc = 0; u_i_dc < u_ai_ai.length; u_i_dc++) {
            var12 += 3;
            u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(u_ai_ai[u_i_dc]), 59, var12, 0);
            var12 += var13 + 3;
            um_c_226(79, var12, u_i_dU);
            var12 += 6;
        }

        u_z_P = true;
    }

    private static void um_c_226(int var0, int var1, int var2) {
        int var3 = 16737792;
        switch (var2) {
            case 0:
                u_graphics_a.setColor(65280);
                if (u_ai_ai[u_i_dc] == 123) {
                    u_graphics_a.fillRect(var0, var1, 6 * u_i_dd, 6);
                    return;
                }

                if (u_ai_ai[u_i_dc] == 121) {
                    u_graphics_a.fillRect(var0, var1, 6 * u_i_dd, 6);
                    return;
                }

                u_graphics_a.fillRect(var0, var1, u_i_dd * 8, 6);
                return;
            case 1:
                if (u_ai_ai[u_i_dc] == 123) {
                    u_graphics_a.setColor(var3);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 3, 6);
                    return;
                }

                if (u_ai_ai[u_i_dc] == 121) {
                    u_graphics_a.setColor(65280);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 8, 6);
                    return;
                }

                u_graphics_a.setColor(var3);
                u_graphics_a.fillRect(var0, var1, u_i_dd * 2, 6);
                return;
            case 2:
                u_graphics_a.setColor(65280);
                if (u_ai_ai[u_i_dc] == 123) {
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 5, 6);
                    return;
                }

                if (u_ai_ai[u_i_dc] == 121) {
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 5, 6);
                    return;
                }

                u_graphics_a.fillRect(var0, var1, u_i_dd * 7, 6);
                return;
            case 3:
                if (u_ai_ai[u_i_dc] != 123) {
                    if (u_ai_ai[u_i_dc] == 121) {
                        u_graphics_a.setColor(var3);
                        u_graphics_a.fillRect(var0, var1, u_i_dd * 3, 6);
                        return;
                    }

                    u_graphics_a.setColor(65280);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 9, 6);
                    return;
                }
                break;
            case 4:
                if (u_ai_ai[u_i_dc] == 123) {
                    u_graphics_a.setColor(var3);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 3, 6);
                    return;
                }

                if (u_ai_ai[u_i_dc] == 121) {
                    u_graphics_a.setColor(65280);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 5, 6);
                    return;
                }

                u_graphics_a.setColor(var3);
                u_graphics_a.fillRect(var0, var1, u_i_dd * 4, 6);
                return;
            case 5:
                if (u_ai_ai[u_i_dc] == 123) {
                    u_graphics_a.setColor(65280);
                    u_graphics_a.fillRect(var0, var1, u_i_dd * 8, 6);
                    return;
                }

                if (u_ai_ai[u_i_dc] == 121) {
                    u_graphics_a.setColor(var3);
                    u_graphics_a.fillRect(var0, var1, u_i_dd, 6);
                    return;
                }
                break;
            default:
                return;
        }

        u_graphics_a.setColor(65280);
        u_graphics_a.fillRect(var0, var1, u_i_dd * 6, 6);
    }

    private static boolean um_e_249(int var0) {
        if (u_i_dG == var0) {
            return false;
        }

        u_i_dG = var0;
        if (u_i_dG == 0) {
            um_c_231(true);
            um_d_243(false);
        } else if (u_i_dG == 1) {
            um_c_231(false);
            um_d_243(true);
        }

        return true;
    }

    private static int um_f_256() {
        if (u_ai_aC == null) {
            return 0;
        }

        int var0 = u_ai_aC[u_i_dU];
        return u_ai_aD[var0 + 0];
    }

    private static int um_g_265() {
        if (u_ai_aC == null) {
            return 0;
        }

        int var0 = u_ai_aC[u_i_dU];
        return u_ai_aD[var0 + 1];
    }

    private static void um_al_179() {
        for (int var0 = 0; var0 < u_ai_aC.length; var0++) {
            int var1 = u_ai_aD[u_ai_aC[var0] + 3];
            u_aoa_a[var1] = null;
        }

        u_ai_aC = null;
    }

    private static int um_h_272() {
        if (u_ai_aC == null) {
            return 0;
        }

        int var0 = u_ai_aC[u_i_dU];
        return u_ai_aD[var0 + 2];
    }

    private static void um_am_180() {
        if (u_z_K && !u_z_L && !u_z_M) {
            um_N_28(3);
        } else if (u_z_K && u_z_L && !u_z_M) {
            um_N_28(4);
        } else if (u_z_K && u_z_L && u_z_M) {
            um_N_28(5);
        } else if (!u_z_K && u_z_L && u_z_M) {
            um_M_26(4);
            um_M_26(5);
            u_i_df = 55;
        } else if (!u_z_K && u_z_L && !u_z_M) {
            um_M_26(4);
            u_i_df = 23;
        } else {
            if (!u_z_K && !u_z_L && !u_z_M) {
                um_N_28(2);
            }
        }
    }

    private static void um_G_14(int var0) throws Exception {
        um_am_180();
        if (u_z_h_g) {
            if (u_i_di != -1 && um_i_283(u_i_di)) {
                u_i_dU = u_i_di;
            } else {
                u_i_dU = 0;
            }

            um_a_87(u_ai_d_g[8], false, true, true);
            um_a_64(4, 38, um_f_256());
            um_a_76(2, 0, true);
            u_ai_d_g[17] = 1;
            um_E_10(um_g_265());
            um_e_249(0);
            u_i_cA = -1;
            u_z_P = true;
            u_i_dy = 123;
            u_i_cY = 0;
        }

        if (var0 == 3) {
            um_al_179();
        }

        um_a_131(false, 0);
        if (um_d_237(u_i_g_g)) {
            if (um_i_281()) {
                um_E_10(um_g_265());
                um_B_4(um_f_256());
                u_z_P = true;
            }

            if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                u_i_cF = um_h_272();
                if (!um_i_283(u_i_cF)) {
                    u_z_T = true;
                    u_i_dx = u_ai_az[u_i_cF - 3];
                    return;
                }

                u_i_cA = 66;

                try {
                    if (!GameEngine.um_a_56(0)) {
                        GameEngine.um_a_65(6, 0, 1);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (u_ab_a_g[19] > 0) {
                if (u_i_i_g == 60) {
                    u_i_cA = 60;
                } else if (u_i_n_g != 0 && u_i_n_g != 1) {
                    u_i_cA = 61;
                } else {
                    u_i_cA = 62;
                }
            }

            if (u_i_cA != -1) {
                um_d_236(u_i_cA);
            } else {
                if (u_z_P | u_z_g_g) {
                    boolean var2 = false;
                    um_aj_177();
                    um_ak_178();
                }
            }
        }
    }

    private static void um_g_271(int var0, int var1, int var2, int var3) {
        u_i_ee = 1;
        u_i_ef = u_i_dZ;
        u_i_eg = var0;
        u_i_eh = var1;
        u_i_ei = 0;
        u_i_ej = 0;
        u_i_ek = var2;
        u_i_el = var3;
        u_str_o = null;
    }

    private static void um_a_73(int var0, int var1, int var2, int var3, String text, int var5) {
        um_g_271(var0, var1, var2, var3);
        u_str_o = um_a_101(text, 0, var2 - (var5 << 1));
    }

    private static boolean um_f_261(int var0) {
        switch (u_i_ee) {
            case 1:
                u_i_ef -= var0;
                if (u_i_ef <= 0) {
                    u_i_ef = 0;
                    u_i_ee = 2;
                }

                int var1;
                u_i_ei = (var1 = u_i_dZ - u_i_ef) * u_i_ek / u_i_dZ;
                u_i_ej = var1 * u_i_el / u_i_dZ;
                return true;
            default:
                return false;
        }
    }

    private static void um_an_181() {
        u_i_ee = 0;
    }

    private static boolean um_k_295() {
        return u_i_ee == 2;
    }

    private static void um_ao_182() {
        u_i_ei = u_i_ek;
        u_i_ej = u_i_el;
        u_i_ef = 0;
        u_i_ee = 2;
    }

    private static void um_ap_183() {
        if (u_i_ee != 0) {
            int var0 = u_i_eg - (u_i_ei >> 1);
            int var1 = u_i_eh - (u_i_ej >> 1);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(var0 - 1, var1 - 1, u_i_ei + 1, u_i_ej + 1);
            u_graphics_a.setColor(14695477);
            u_graphics_a.fillRect(var0, var1, u_i_ei, u_i_ej);
            if (u_i_ee == 2 && u_str_o != null) {
                u_aoa_b[0].um_a_55(1);
                u_aoa_b[0].um_a_121(u_graphics_a, u_str_o, u_i_eg, u_i_eh, 3);
            }
        }
    }

    private static void um_H_16(int var0) {
        if (var0 >= 0 && var0 < u_astr_d_g.length) {
            u_i_dE = var0;
        }
    }

    private static boolean um_l_302() {
        if (!u_z_U) {
            return false;
        }

        if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
            if (u_ab_a_g[14] > 0 || u_ab_a_g[7] > 0) {
                for (int var0 = u_i_d_g + 1; var0 < 6; var0++) {
                    if (um_m_310(var0 + 1)) {
                        u_i_d_g = var0;
                        um_z_341(3);
                        return true;
                    }
                }
            }
        } else {
            for (int var1 = u_i_d_g - 1; var1 >= 0; var1--) {
                if (um_m_310(var1 + 1)) {
                    u_i_d_g = var1;
                    um_z_341(2);
                    return true;
                }
            }
        }

        return um_j_288();
    }

    private static void um_aq_184() {
        um_j_291(-1, u_i_er);
    }

    private static void um_j_291(int var0, int var1) {
        if (var0 == -1) {
            u_i_eq = var1 << 1;
            u_z_X = true;
        } else {
            u_i_eq = var0;
            u_z_X = false;
        }

        u_i_ep = var1;
    }

    private static boolean um_m_308() {
        if (u_z_X) {
            return u_i_eq > u_i_ep;
        } else {
            return u_i_eq > 0 ? u_i_eq / u_i_ep % 2 == 0 : false;
        }
    }

    private static boolean um_g_269(int var0) {
        u_i_eq -= var0;
        if (u_i_eq < 0) {
            if (!u_z_X) {
                u_i_eq = 0;
                return true;
            }

            u_i_eq = u_i_eq + (u_i_ep << 1);
        }

        return false;
    }

    private static boolean um_h_276(int var0) {
        if (u_ai_aH == null) {
            return true;
        }

        label24:
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            if (um_k_295()) {
                if (u_i_ea + 1 >= u_ai_aH.length) {
                    um_an_181();
                    u_ai_aH = null;
                    um_T_40(u_i_eb);
                    u_i_cB = u_i_ec;
                    u_i_cC = u_i_ed;
                    break label24;
                }

                u_i_ea++;
                um_a_73(65, 80, 110, 90, GameEngine.um_a_53(u_ai_aH[u_i_ea]), 4);
            }

            um_ao_182();
        }

        um_f_261(var0);
        return false;
    }

    private static void um_ar_185() {
        if (u_ai_aH != null) {
            um_ap_183();
        }
    }

    private static int um_i_279() {
        return u_ai_aI[u_i_d_g * 2 + 0];
    }

    private static void um_as_186() {
        if (u_i_dP == 2 && !um_m_310(6)) {
            um_T_40(6);
        }
    }

    private static void um_I_18(int var0) throws Exception {
        if (u_z_h_g) {
            int var1 = u_ai_d_g[11];
            u_i_d_g = 0;
            um_a_76(2, 0, true);
            um_H_16(var1);
            um_aq_184();
            um_d_243(true);
            um_ax_191();
            um_as_186();
            u_z_P = true;
            u_str_i_g = null;
        }

        if (var0 == 3) {
            u_ai_d_g[11] = u_i_d_g;
        }

        int var2 = um_a_52(u_i_g_g);
        if (um_l_302()) {
            u_z_P = true;
            um_H_16(u_i_d_g);
        }

        um_g_269(var2);
        if (!um_h_276(var2)) {
            um_a_131(false, 1);
            um_d_243(true);
            um_T_40(1);
            u_aoa_a[51].um_a_115(u_graphics_a, 0, 64, 30, 0);
            u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
            int var3 = u_i_d_g * 3;
            u_aoa_a[41].um_a_115(u_graphics_a, u_ai_aj[var3 + 0], u_ai_aj[var3 + 1], u_ai_aj[var3 + 2], 0);
            um_e_255(true);
            um_ar_185();
            u_z_P = true;
        } else {
            um_a_131(false, 7);
            if (u_ab_a_g[u_ai_ac[u_i_bb]] > 0) {
                u_i_bb++;
                if (u_i_bb == u_ai_ac.length) {
                    u_i_bb = 0;
                    u_z_u = true;
                }
            } else if (um_a_50()) {
                u_i_bb = 0;
                u_z_u = false;
            }

            if (u_z_u) {
                if (u_ab_a_g[2] > 0) {
                    u_z_Q = true;
                    if (u_i_dP == 2) {
                        u_i_cG = 2;
                    }

                    um_d_240(u_i_dM + 1, u_i_dN + 1, u_i_dO);
                    u_str_i_g = "Cheat: Win - Date: " + u_stringBuffer_a.toString();
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[3] > 0) {
                    u_z_Q = false;
                    um_d_240(u_i_dM + 1, u_i_dN + 1, u_i_dO);
                    u_str_i_g = "Cheat: Loose - Date: " + u_stringBuffer_a.toString();
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[4] > 0) {
                    u_i_dP = 4;
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[5] > 0) {
                    u_i_cK++;
                    u_i_dP = 4;
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[6] > 0) {
                    u_i_cI++;
                    u_i_dP = 4;
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[7] > 0) {
                    u_i_cH++;
                    u_i_dP = 4;
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (u_ab_a_g[7] > 0) {
                    u_i_cJ++;
                    u_i_dP = 4;
                    u_i_bb = 0;
                    u_z_P = true;
                } else if (um_a_50()) {
                    u_i_bb = 0;
                }
            }

            if (um_p_319() > 0) {
                u_z_P = true;
            }

            if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
                switch (um_i_279()) {
                    case 0:
                        um_d_236(81);
                        break;
                    case 1:
                        um_d_236(80);
                        u_i_cA = 80;
                        break;
                    case 2:
                        um_d_236(85);
                        break;
                    case 3:
                        um_d_236(79);
                    case 4:
                    default:
                        break;
                    case 5:
                        um_d_236(82);
                        break;
                    case 6:
                        um_d_236(87);
                }
            } else if (u_ab_a_g[19] > 0) {
                um_d_236(18);
            }

            u_z_P = true;
            boolean var4;
            if (var4 = u_z_P | u_z_g_g) {
                u_aoa_a[51].um_a_115(u_graphics_a, 0, 64, 30, 0);
                int var5 = u_i_d_g * 3;
                u_aoa_a[41].um_a_115(u_graphics_a, u_ai_aj[var5 + 0], u_ai_aj[var5 + 1], u_ai_aj[var5 + 2], 0);
                u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
                um_e_255(true);
                um_b_208(136, false);
                um_ar_185();
                u_z_P = false;
            }

            if (u_str_i_g != null) {
                u_aoa_b[0].um_a_121(u_graphics_a, u_str_i_g, 64, 4, 17);
            }
        }
    }

    private static void um_at_187() throws Exception {
        if (u_z_h_g) {
            u_z_P = true;
        }

        um_a_131(false, 1);
        if (!um_h_276(um_a_52(u_i_g_g))) {
            u_z_P = true;
            int var0 = 0;
            um_aj_177();
            var0 = 0 + u_aoa_a[34].um_c_221(0);
            GameEngine.um_a_117(u_graphics_a, 0, var0, 128, 160 - var0, 4653570, 15155778);
            u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
            if (u_ai_aH != null && u_ai_aH[0] != -1) {
                um_ar_185();
            }

            um_a_76(-1, 0, true);
        } else {
            if (u_ab_a_g[19] > 0) {
                u_i_cA = 65;
            }

            if (u_i_cA != -1) {
                um_d_236(u_i_cA);
            } else {
                if (u_z_P | u_z_g_g) {
                    um_aj_177();
                    u_z_P = true;
                }

                u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
            }
        }
    }

    private static void um_d_240(int var0, int var1, int var2) {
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

    private static boolean um_n_314() {
        if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0) {
            if (u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
                return false;
            }

            if (u_i_d_g < u_i_es - 1) {
                u_i_d_g++;
            }

            um_z_341(3);
            return true;
        } else {
            if (u_i_d_g > 0) {
                u_i_d_g--;
            }

            um_z_341(2);
            return true;
        }
    }

    private static void um_au_188() {
        byte var0 = 8;
        byte var1 = 11;
        switch (um_f_259(2)) {
            case 1:
                var0 = 9;
                break;
            case 2:
                var0 = 10;
        }

        switch (um_f_259(3)) {
            case 1:
                var1 = 12;
                break;
            case 2:
                var1 = 13;
        }

        if (u_i_d_g > 0) {
            u_aoa_a[41].um_a_115(u_graphics_a, var0, 15, 140, 0);
        }

        if (u_i_d_g < u_i_es - 1) {
            u_aoa_a[41].um_a_115(u_graphics_a, var1, 112, 140, 0);
        }
    }

    private static void um_av_189() {
        if (u_i_d_g >= u_i_ev) {
            u_i_et = 2;
        } else if (u_i_d_g >= u_i_eu) {
            u_i_et = 1;
        } else {
            u_i_et = 0;
        }
    }

    private static void um_aw_190() {
        switch (u_i_et) {
            case 0:
                u_i_d_g = 0;
                return;
            case 1:
                u_i_d_g = u_i_eu;
                return;
            case 2:
                u_i_d_g = u_i_ev;
        }
    }

    private static void um_J_20(int var0) throws Exception {
        if (u_z_h_g) {
            u_z_P = true;
        }

        if (u_z_P | u_z_g_g) {
            Object obj = null;
            int var2 = u_i_d_g * 10;
            um_aj_177();
            u_aoa_a[34].um_c_221(0);
            u_aoa_a[47].um_a_115(u_graphics_a, 0 + u_i_et, 64, 103, 0);
            if (u_i_et != 0) {
                u_stringBuffer_a.delete(0, u_stringBuffer_a.length());
                int var3;
                if ((var3 = u_ai_aJ[var2 + 6 + 0]) != -1) {
                    u_stringBuffer_a.append(GameEngine.um_a_53(var3));
                }
            }

            u_aoa_a[34].um_a_115(u_graphics_a, 2, 0, 138, 0);
            um_au_188();
            um_ar_185();
        }

        if (!um_h_276(um_a_52(u_i_g_g))) {
            u_z_P = true;
            um_aj_177();
            um_ar_185();
        } else {
            if (u_ab_a_g[13] <= 0 && u_ab_a_g[5] <= 0 && u_ab_a_g[14] <= 0 && u_ab_a_g[7] <= 0) {
                if (u_ab_a_g[11] <= 0 && u_ab_a_g[3] <= 0) {
                    if (u_ab_a_g[12] <= 0 && u_ab_a_g[9] <= 0) {
                        if (u_ab_a_g[19] > 0) {
                            u_i_cA = 65;
                        }
                    } else if (u_i_et < 2) {
                        u_i_et++;
                        um_aw_190();
                        u_z_P = true;
                    }
                } else if (u_i_et > 0) {
                    u_i_et--;
                    um_aw_190();
                    u_z_P = true;
                }
            } else if (um_n_314()) {
                um_av_189();
                u_z_P = true;
            }

            if (um_j_288()) {
                u_z_P = true;
            }

            if (u_i_cA != -1) {
                um_d_236(u_i_cA);
            }
        }
    }

    private static void um_K_22(int var0) throws Exception {
        GameEngine.um_a_98("/8");
        GameEngine.um_a_55(var0);
        GameEngine.um_b_194();
        GameEngine.um_b_194();
        int var1;
        if ((var1 = GameEngine.um_b_194()) > 0) {
            u_ai_ak = new int[var1];

            for (byte var2 = 0; var2 < var1; var2 += 3) {
                u_ai_ak[var2 + 0] = GameEngine.um_b_194();
                u_ai_ak[var2 + 1] = GameEngine.um_b_194();
                u_ai_ak[var2 + 2] = GameEngine.um_b_194();
            }
        }

        if ((var1 = GameEngine.um_b_194()) > 0) {
            u_ai_al = new int[var1];

            for (int var3 = 0; var3 < var1; var3++) {
                u_ai_al[var3 + 0] = GameEngine.um_b_194();
            }
        }

        if ((var1 = GameEngine.um_b_194()) > 0) {
            u_ai_am = new int[var1];

            for (byte var4 = 0; var4 < var1; var4 += 3) {
                u_ai_am[var4 + 0] = GameEngine.um_b_194();
                u_ai_am[var4 + 1] = GameEngine.um_b_194();
                u_ai_am[var4 + 2] = GameEngine.um_b_194();
            }
        }

        if ((var1 = GameEngine.um_b_194()) > 0) {
            u_ai_an = new int[var1];

            for (int var5 = 0; var5 < var1; var5++) {
                u_ai_an[var5] = GameEngine.um_b_194();
            }
        }

        GameEngine.um_a_49();
    }

    private static void um_ax_191() {
        int var0;
        int[] ints = new int[var0 = u_ai_aD.length / 10];
        int var2 = 0;
        int var3 = 0;

        for (byte var4 = 0; var4 < u_ai_aD.length; var4 += 10) {
            int var5;
            if ((var5 = u_ai_aD[var4 + 8]) > 0 && var5 != var3) {
                ints[var2++] = var5;
                var3 = var5;
            }
        }

        int[] ints2 = new int[var0];
        int var7 = 0;

        for (byte var8 = 0; var8 < u_ai_aD.length; var8 += 10) {
            int var9 = u_ai_aD[var8 + 2];
            int var10 = u_ai_aD[var8 + 8];
            if (!um_l_304(var9) && var10 > 0) {
                ints2[var7++] = var8;
            }
        }

        Vector list = new Vector();

        for (int var12 = 0; var12 < ints.length; var12++) {
            for (int var13 = 0; var13 < var7; var13++) {
                int var14 = ints2[var13];
                int var15;
                if ((var15 = u_ai_aD[var14 + 8]) == ints[var12]) {
                    list.addElement(new Integer(var14));
                }
            }
        }

        for (int i = 0; i < list.size(); i++) {
            list.elementAt(i);
        }

        u_ai_aK = new int[GameEngine.um_c_224(list.size(), 10)];
        int var17 = 0;

        for (int i2 = 0; i2 < u_ai_aK.length && list.size() != 0; i2++) {
            int var19 = var17;
            int var20 = ((Integer)list.elementAt(var17)).intValue();
            int var21 = u_ai_aD[var20 + 8];

            while (true) {
                if (var17 < list.size()) {
                    var20 = ((Integer)list.elementAt(var17)).intValue();
                    if (u_ai_aD[var20 + 8] == var21) {
                        var17++;
                        continue;
                    }
                }

                int var22 = GameEngine.randomRange(var19, var17);
                int var23 = ((Integer)list.elementAt(var22)).intValue();
                u_ai_aK[i2] = var23;
                list.removeElementAt(var22);
                if (var17 >= list.size() - 1) {
                    var17 = 0;
                }
                break;
            }
        }
    }

    private static void um_a_125(Image image, int var1, int var2, int var3) {
        try {
            u_graphics_a.drawImage(image, var1, var2, var3);
        } catch (Exception e) {
        }
    }

    static final void um_b_200(int var0) {
        u_graphics_a.setColor(var0);
    }

    private static void um_h_278(int var0, int var1, int var2, int var3) {
        u_graphics_a.fillRect(var0, var1, var2, var3);
    }

    private static int um_j_286() {
        return 128;
    }

    private static int um_k_293() {
        return 160;
    }

    private static void um_i_285(int var0, int var1, int var2, int var3) {
        u_graphics_a.setClip(var0, var1, var2, var3);
    }

    private static int um_l_300() {
        return u_graphics_a.getClipX();
    }

    private static int um_m_306() {
        return u_graphics_a.getClipY();
    }

    private static int um_n_312() {
        return u_graphics_a.getClipWidth();
    }

    private static int um_o_316() {
        return u_graphics_a.getClipHeight();
    }

    private static void um_j_292(int var0, int var1, int var2, int var3) {
        u_graphics_a.drawLine(var0, var1, var2, var3);
    }

    private static String um_b_199(int var0) {
        return GameEngine.um_a_53(var0);
    }

    private static void um_k_299(int var0, int var1, int var2, int var3) {
        um_b_200(2251907);
        um_h_278(var0, var1, var2 + 1, var3);
        um_b_200(7136511);
        um_j_292(var0, var1, var0 + var2 - 1, var1);
        um_j_292(var0, var1, var0, var1 + var3 - 1);
        um_j_292(var0 + var2, var1, var0 + var2, var1 + var3 - 1);
        um_j_292(var0, var1 + var3 - 1, var0 + var2, var1 + var3 - 1);
    }

    private static void um_ay_192() throws Exception {
        u_z_P = true;
        if (u_z_h_g) {
            u_z_P = true;
            um_a_76(2, 1, true);
            um_a_147(u_ai_aL);
            u_i_cA = -1;
        }

        um_a_85(u_i_g_g, true, 1);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if ((u_ai_aF[u_i_dS] & 268435455) == 7) {
                u_i_cA = 68;
            } else if ((u_ai_aF[u_i_dS] & 268435455) == 6) {
                um_aE_158();
                um_aD_157();
                um_aF_159();
                u_ai_ap = new int[]{150000, 150000, 150000, 150000, 150000, 150000};
                u_ai_au = new int[]{5, 5, 5, 5, 5, 5, 5};
                u_ai_av = new int[]{200, 200, 200, 200, 200, 200};
                u_ai_aw = new int[]{240000, 240000, 240000, 240000, 240000, 240000};
                u_ai_ax = new int[]{100, 200, 300, 400, 500, 600};
                um_k_294();
                u_i_cA = 68;
                um_aB_155();
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cA = 68;
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        } else {
            boolean var1;
            if (var1 = u_z_P | u_z_g_g) {
                um_az_193();
                um_e_255(false);
                if (u_i_dS == 0) {
                    u_i_cP = 7829367;
                    u_i_cQ = 2236962;
                } else {
                    u_i_cQ = 7829367;
                    u_i_cP = 2236962;
                }

                um_e_252(3, 50, 60);
                um_L_24(21);
            }
        }
    }

    private static void um_e_252(int var0, int var1, int var2) {
        u_graphics_a.setColor(0);
        fillRectClipped(var0, var1, 128 - var0 * 2, var2 / 6);
        u_graphics_a.setColor(16711680);
        fillRectClipped(var0, var1 + var2 / 6, 128 - var0 * 2, var2 / 6);
        u_graphics_a.setColor(u_i_cP);
        fillRectClipped(var0, var1 + var2 / 3, 128 - var0 * 2, var2 * 2 / 3);
        u_graphics_a.setColor(u_i_cQ);
        fillRectClipped(var0, var1 + var2 * 2 / 3, 128 - var0 * 2, var2 / 3);
        u_graphics_a.setColor(0);
        u_graphics_a.drawRect(var0 - 1, var1 - 1, 128 - var0 * 2 + 1, var2 + 1);
    }

    private static void um_L_24(int var0) {
        String text = um_a_101(GameEngine.um_a_53(var0), 0, um_j_286() - 4);
        u_aoa_b[0].um_a_121(u_graphics_a, text, um_j_286() >> 1, 60, 3);
        um_h_277(64, 80);
    }

    private static void um_az_193() {
        boolean var0 = u_z_P | u_z_g_g;
        u_aoa_a[34].um_c_221(0);
        if (var0) {
            int[] ints = new int[4];
            u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
            u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(0, 0, 128, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(0, 7, 128, 7);
            u_aoa_b[0].um_a_55(1);
            u_aoa_b[0].um_a_121(u_graphics_a, um_b_199(23), 64, 3, 17);
            int var2 = 22 > u_aoa_b[0].um_a_48() ? 22 : u_aoa_b[0].um_a_48();
            int var3 = u_aoa_a[59].um_c_221(6);
            int var4 = u_aoa_a[59].um_b_198(6);
            u_aoa_a[59].um_a_115(u_graphics_a, 6, 128 - var4 - 2, 160 - var3 - var2 - 1, 0);
            if (u_z_u) {
                u_aoa_b[0].um_a_121(u_graphics_a, "CHEAT ENABLED", 100, 16, 20);
            }

            u_z_P = false;
        }

        if (u_i_h_g != 99 && u_i_h_g != 52 && u_i_h_g != 98) {
            um_b_216(var0);
        }
    }

    private static void um_aA_154() throws Exception {
        if (u_z_h_g) {
            u_z_P = true;
            um_a_64(-1, 20, 0);
            um_a_76(2, 1, true);
            um_a_147(u_ai_aL);
            u_i_cA = -1;
        }

        um_a_85(u_i_g_g, true, 1);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if ((u_ai_aF[u_i_dS] & 268435455) == 7) {
                u_i_cA = 18;
            } else if ((u_ai_aF[u_i_dS] & 268435455) == 6) {
                GameEngine.um_c_219();
                GloftSORA.u_gloftSORA_a.destroyApp(true);
            }
        } else if (u_ab_a_g[19] > 0) {
            u_i_cA = 18;
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        } else {
            boolean var1 = false;
            um_az_193();
            um_e_255(false);
            if (u_i_dS == 0) {
                u_i_cP = 7829367;
                u_i_cQ = 2236962;
            } else {
                u_i_cQ = 7829367;
                u_i_cP = 2236962;
            }

            um_e_252(3, 50, 60);
            um_L_24(21);
        }
    }

    private static void um_aB_155() {
        for (int var0 = 0; var0 < 3; var0++) {
            um_M_26(u_ai_ao[3 * var0 + 2]);
            um_O_30(u_ai_ao[3 * var0 + 1]);
        }
    }

    private static void um_aC_156() {
        u_i_df = -1;
        u_i_dg = -1;
        u_i_cn = 5;
        u_z_K = true;
        u_z_L = true;
        u_z_M = true;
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

    private static void um_M_26(int var0) {
        u_i_df |= 1 << var0;
    }

    private static boolean um_i_283(int var0) {
        return (u_i_df & 1 << var0) != 0;
    }

    private static void um_N_28(int var0) {
        u_i_df = 0;

        for (int var1 = 0; var1 <= var0; var1++) {
            um_M_26(var1);
        }
    }

    private static void um_aD_157() {
        u_z_K = false;
        u_z_L = false;
        u_z_M = false;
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
    }

    private static void um_O_30(int var0) {
        u_i_dg |= 1 << var0;
    }

    private static void um_P_32(int var0) {
        u_i_dg = 0;

        for (int var1 = 0; var1 <= var0; var1++) {
            um_O_30(var1);
        }
    }

    private static void um_aE_158() {
        u_i_dg = 0;
        um_P_32(2);
        u_i_cn = 2;
    }

    private static void um_aF_159() {
        u_az_c[0] = true;
        u_az_c[1] = true;
        u_az_c[2] = false;
    }

    private static boolean um_j_290(int var0) {
        return (u_i_dg & 1 << var0) != 0;
    }

    private static boolean um_k_297(int var0) {
        for (byte var1 = 0; var1 < u_ai_ao.length; var1 += 3) {
            if (var0 == u_ai_ao[var1 + 2]) {
                return true;
            }
        }

        return false;
    }

    private static void um_k_298(int var0, int var1) {
        um_l_305(-1, -1);
        boolean var2 = false;
        if (var1 <= 1) {
            int var3;
            for (var3 = 0; var3 < u_ai_ao.length; var3 += 3) {
                if (var0 == u_ai_ao[var3 + 0]) {
                    var2 = true;
                    break;
                }
            }

            if (var2) {
                int var4 = u_ai_ao[var3 + 1];
                int var5 = u_ai_ao[var3 + 2];
                if (var1 == 0 && var4 != -1 && !um_j_290(var4)) {
                    um_O_30(var4);
                } else {
                    var4 = -1;
                }

                if ((var1 == 0 || var1 == 1) && var5 != -1 && !um_i_283(var5)) {
                    um_M_26(var5);
                } else {
                    var5 = -1;
                }

                um_l_305(var4, var5);
                u_i_dh = var4;
                u_i_di = var5;
            }
        }
    }

    private static void um_l_305(int var0, int var1) {
        u_i_dj = var0;
        u_i_dk = var1;
    }

    private static void um_aG_160() {
        if (u_z_P | u_z_g_g) {
            um_b_200(0);
            um_h_278(0, 0, um_j_286(), um_k_293());
            if (u_i_dl == 1 || u_i_dl == 2) {
                u_graphics_a.drawImage(u_image_f_g, 128 - u_image_f_g.getWidth() >> 1, 160 - u_image_f_g.getHeight() >> 2, 20);
            }

            if (u_i_dl == 2 || u_i_dl == 4 || u_i_dl == 5) {
                int var0 = (um_k_293() >> 1) + 50 + 5;
                u_aoa_b[0].um_a_55(2);
                u_aoa_b[0].um_a_121(u_graphics_a, GameEngine.um_a_53(77), um_j_286() >> 1, var0, 17);
                var0 += u_aoa_b[0].um_a_48() * 2;
                u_aoa_b[0].um_a_55(1);
                u_aoa_b[0].um_a_121(u_graphics_a, u_str_j_g, um_j_286() >> 1, var0, 17);
            }

            u_z_P = false;
        }
    }

    private static void um_Q_34(int var0) throws Exception {
        if (var0 == 1 || var0 == 2) {
            if (u_i_dj < 0) {
                var0 = 3;
            } else if (u_i_dl != 1) {
                for (byte var1 = 0; var1 < u_ai_ag.length; var1 += 5) {
                    int var2 = u_ai_ag[var1 + 4];
                    int var3 = u_ai_ag[var1 + 1];
                    if (u_i_dj == var2) {
                        int var4 = u_ai_ag[var1 + 0];
                        String[] strings = new String[]{GameEngine.um_a_53(var4)};
                        u_str_j_g = um_a_113(GameEngine.um_a_53(36), strings);
                        u_str_j_g = um_a_101(u_str_j_g, 0, um_j_286());
                        GameEngine.um_a_98("/4");
                        u_image_f_g = GameEngine.um_a_54(var3);
                        GameEngine.um_a_49();
                    }
                }
            }
        }

        if (var0 == 3 || var0 == 4) {
            if (u_i_dk < 0) {
                var0 = 5;
            } else if (u_i_dl != 3) {
                for (byte var6 = 0; var6 < u_ai_aD.length; var6 += 10) {
                    int var7 = u_ai_aD[var6 + 2];
                    if (u_i_dk == var7) {
                        int var8 = u_ai_aD[var6 + 0];
                        int var9 = u_ai_aD[var6 + 3];
                        String[] strings2 = new String[]{GameEngine.um_a_53(var8)};
                        u_str_j_g = um_a_113(GameEngine.um_a_53(35), strings2);
                        u_str_j_g = um_a_101(u_str_j_g, 0, um_j_286());
                        GameEngine.um_a_98("/5");
                        loadSpriteSimple(var9, true, 0, -1);
                        GameEngine.um_a_49();
                    }
                }
            }
        }

        u_i_dm = 1000;
        u_i_dl = var0;
    }

    private static void um_aH_161() {
        u_str_j_g = null;
        u_image_f_g = null;
    }

    private static void um_R_36(int var0) throws Exception {
        if (u_z_h_g) {
            um_a_76(-1, 1, true);
            u_z_P = true;
            um_Q_34(1);
            u_i_cA = -1;
        }

        um_a_131(false, 7);
        u_i_dm = u_i_dm - u_i_g_g;
        if (u_i_dm <= 0 && u_i_dl != 5 && u_i_dl != 2) {
            um_Q_34(u_i_dl + 1);
            u_z_P = true;
        }

        if (u_i_dl == 1 || u_i_dl == 3) {
            u_z_P = true;
        }

        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            switch (u_i_dl) {
                case 1:
                    um_Q_34(u_i_dl + 1);
                    break;
                case 2:
                case 3:
                    if (u_i_dk < 0) {
                        if (u_i_bU >= 0) {
                            u_i_cA = 77;
                        } else {
                            u_i_bU = 0;
                            u_i_cA = 18;
                        }
                    } else {
                        um_Q_34(u_i_dl + 1);
                    }
                    break;
                case 4:
                case 5:
                    if (u_i_bU >= 0) {
                        u_i_cA = 77;
                    } else {
                        u_i_bU = 0;
                        u_i_cA = 18;
                    }
            }
        }

        if (u_i_cA != -1) {
            um_d_236(u_i_cA);
        }

        um_aG_160();
        um_d_236(77);
    }

    private static void um_S_38(int var0) throws Exception {
        if (u_z_h_g) {
            um_a_76(-1, 1, false);
        }

        if (var0 == 3) {
            um_aH_161();
        }

        if (u_z_g_g) {
            u_i_dS = 0;
        }

        u_z_d_g = true;
        um_aJ_163();
    }

    private static void um_aI_162() {
        int[] ints = new int[4];
        u_aoa_a[37].um_a_149(ints, 0, 0, 0, 0);
        u_aoa_a[37].um_a_115(u_graphics_a, 0, 0 - ints[0], 0 - ints[1], 0);
        if (!u_z_Q) {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(3, 50, 122, 10);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, 60, 122, 11);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, 50 + u_graphics_a.getTranslateY(), 123, 60);
            u_graphics_a.setColor(2236962);
            fillRectClipped(3, 70, 122, 40);
            u_graphics_a.setColor(7829367);
            fillRectClipped(3, 50 + 60 * (1 + u_ai_i_g[0]) / 3, 122, 20);
        } else {
            u_graphics_a.setColor(0);
            u_graphics_a.fillRect(3, 50, 122, 7);
            u_graphics_a.setColor(16711680);
            u_graphics_a.fillRect(3, 57, 122, 8);
            u_graphics_a.setColor(0);
            u_graphics_a.drawRect(2, 50 + u_graphics_a.getTranslateY(), 123, 60);
            u_graphics_a.setColor(2236962);
            fillRectClipped(3, 65, 122, 45);
            u_graphics_a.setColor(7829367);
            fillRectClipped(3, 50 + 60 * (1 + u_ai_i_g[0]) / 4, 122, 15);
        }
    }

    private static void um_aJ_163() throws Exception {
        boolean var0 = false;
        int var1 = 0;
        if (u_z_d_g) {
            um_aI_162();
            if (u_z_h_g || u_z_i_g) {
                u_ai_i_g[0] = u_ai_i_g[1] = 0;
            }

            u_az_a_g[0] = true;
        }

        label87: {
            if (u_z_d_g) {
                u_aoa_b[0].um_a_55(1);
                var1 = (var1 = 0 + 60 / (u_z_Q ? 8 : 6) + 0) + 50;
                u_aoa_b[0].um_a_121(u_graphics_a, u_z_Q ? GameEngine.um_a_53(344) : GameEngine.um_a_53(343), 64, var1, 3);
                var1 += 60 / (u_z_Q ? 4 : 3) + 0;

                for (int i = 0; i < (u_z_Q ? 3 : 2); i++) {
                    um_m_311(var1, i);
                    var1 += 60 / (u_z_Q ? 4 : 3);
                }

                u_z_d_g = false;
            } else {
                if (!u_az_a_g[0]) {
                    break label87;
                }

                um_m_311(0 + u_ai_i_g[0] * 60 / (u_z_Q ? 4 : 3), u_ai_i_g[0]);
                if (u_ai_i_g[0] != u_ai_i_g[1]) {
                    um_m_311(0 + u_ai_i_g[1] * 60 / (u_z_Q ? 4 : 3), u_ai_i_g[1]);
                }
            }

            u_az_a_g[0] = false;
        }

        u_ai_i_g[1] = u_ai_i_g[0];
        if (u_z_Q) {
            if (um_a_74(0, u_ai_b_g.length, 11, 12, true)) {
                switch (u_ai_i_g[0]) {
                    case 0:
                        um_d_236(40);
                        break;
                    case 1:
                        u_i_bU--;
                        um_a_97(GameEngine.um_a_53(u_ai_ag[u_i_bU * 5 + 0]));
                        um_d_236(40);
                        break;
                    case 2:
                        um_a_59(12, 18);
                }

                um_aH_161();
                return;
            }
        } else if (um_a_74(0, u_ai_c_g.length, 11, 12, true)) {
            switch (u_ai_i_g[0]) {
                case 0:
                    um_d_236(40);
                    break;
                case 1:
                    um_a_59(12, 18);
            }

            um_aH_161();
        }
    }

    private static void um_m_311(int var0, int var1) {
        if (u_ai_i_g[0] == var1) {
            u_graphics_a.setColor(61440);
            u_graphics_a.fillTriangle(-21, var0 + -4 - 7, -21, var0 + -4 + 1, -15, var0 + -4 - 3);
            u_aoa_b[0].um_a_55(2);
        } else {
            u_aoa_b[0].um_a_55(1);
        }

        if (!u_z_Q) {
            um_a_69(u_ai_c_g[var1], 0, 64, var0, 3);
        } else {
            um_a_69(u_ai_b_g[var1], 0, 64, var0, 3);
        }
    }

    private static boolean um_l_304(int var0) {
        return (u_i_dK & 1 << var0) != 0;
    }

    private static void um_T_40(int var0) {
        u_i_dL |= 1 << var0;
    }

    private static boolean um_m_310(int var0) {
        return (u_i_dL & 1 << var0) != 0;
    }

    private static int um_p_319() {
        return u_i_do;
    }

    private static void um_aK_164() {
        um_aL_165();
    }

    private static void um_aL_165() {
        u_z_P = true;
        u_z_I = true;
        if (u_z_h_g) {
            u_i_d_g = 0;
            u_b_c_g = 0;
            u_b_d_g = 0;
            u_ai_ar = new int[6];
            u_ai_as = new int[6];
            u_ai_at = new int[5];
            um_a_64(-1, 94, 0);
            if (u_i_h_g == 61) {
                um_a_88(1, u_ai_h_g, 5);
            } else if (u_i_h_g == 60) {
                um_a_88(2, u_ai_ae, 5);
            }

            um_e_253(4, 20, 16, 2);
            um_a_76(2, 0, true);
            u_i_cA = -1;
            um_v_333(-16777216);
            u_z_P = true;
        }

        if (u_i_d_g < 0 || u_i_d_g >= u_ai_h_g.length) {
            u_i_d_g = 0;
        }

        if (u_i_h_g == 61) {
            u_ai_d_g[1] = u_i_d_g;
        } else if (u_i_h_g == 60) {
            u_ai_d_g[2] = u_i_d_g;
        }

        um_a_131(true, 6);
        if (u_ab_a_g[18] > 0 || u_ab_a_g[15] > 0 || u_ab_a_g[6] > 0) {
            u_i_cM = 2;

            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e) {
            }

            if ((u_ai_ad[u_i_d_g] & 268435455) == 26
                || (u_ai_ad[u_i_d_g] & 268435455) == 229
                || (u_ai_ad[u_i_d_g] & 268435455) == 96
                || u_i_h_g == 60
                    && (
                        (u_ai_ae[u_i_d_g] & 268435455) == 97
                            || (u_ai_ae[u_i_d_g] & 268435455) == 98
                            || (u_ai_ae[u_i_d_g] & 268435455) == 99
                            || (u_ai_ae[u_i_d_g] & 268435455) == 101
                    )) {
                if ((u_ai_ad[u_i_d_g] & 268435455) == 26) {
                    u_i_n_g = 0;
                }

                if ((u_ai_ad[u_i_d_g] & 268435455) == 229) {
                    u_i_n_g = 1;
                    u_b_c_g = 0;
                    u_b_d_g = 0;
                    u_ai_ar = new int[6];
                    u_ai_as = new int[6];
                    u_ai_at = new int[5];
                }

                if ((u_ai_ad[u_i_d_g] & 268435455) == 96) {
                    u_i_n_g = 3;
                }

                if (u_i_h_g == 60) {
                    if ((u_ai_ae[u_i_d_g] & 268435455) == 97) {
                        u_i_n_g = 4;
                    }

                    if ((u_ai_ae[u_i_d_g] & 268435455) == 98) {
                        u_i_n_g = 2;
                        u_i_dr = 0;
                        u_i_ds = 0;
                    }

                    if ((u_ai_ae[u_i_d_g] & 268435455) == 99) {
                        u_i_n_g = 5;
                        u_i_dv = 0;
                        u_i_du = 0;
                    }

                    if ((u_ai_ae[u_i_d_g] & 268435455) == 101) {
                        u_i_n_g = 6;
                        u_i_dw = 0;
                    }
                }

                u_z_o = true;
                u_i_bN = -1;
                u_i_dh = -1;
                u_i_di = -1;
                u_i_cA = 67;
                if (u_i_n_g == 0 || u_i_n_g == 1) {
                    u_i_cA = 62;
                }
            } else if ((u_ai_ad[u_i_d_g] & 268435455) == 126) {
                u_z_o = true;
                u_i_bN = -1;
                u_i_dh = -1;
                u_i_di = -1;
                u_i_cA = 60;
            }
        } else if (u_ab_a_g[19] > 0) {
            if (u_i_h_g == 60) {
                u_z_S = true;
                u_i_cA = 61;
            } else {
                u_i_cA = 18;
            }
        }

        if (u_i_cA != -1 && u_i_cM == 0) {
            um_d_236(u_i_cA);
        } else {
            if (u_z_g_g) {
                u_z_P = true;
            }

            if (u_z_P) {
                um_e_255(false);
            }

            um_b_216(u_z_P);
            u_z_P = false;
        }
    }

    private static void um_U_42(int var0) {
        if (var0 >= 0) {
            String text;
            um_a_105(text = GameEngine.um_a_53(var0), 0, u_i_dy, 150, 36);
            u_aoa_b[0].um_a_102(text, 0, -1);
            int var2 = AnimatedSprite.um_b_194();
            u_i_dy -= 2;
            if (u_i_dy < -var2) {
                u_i_dy = 123;
            }
        }
    }

    private static void um_aM_166() {
        if (u_i_n_g == 1) {
            u_i_dx = u_ai_aA[u_i_dU - 1];
        } else {
            u_i_dx = u_ai_aA[u_i_dU - 3];
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 55; var0++) {
            u_aai_e[var0][0] = GameEngine.randomRange(0, 2048);
            u_aai_e[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    static {
        int[] ints = new int[]{26, 25, -1, 13, 17, 143, 20};
        ints = new int[]{94, -1, 12, 17, 143, 20};
        ints = new int[]{94, 12, 17, 143, 20};
        System.currentTimeMillis();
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
