import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class AnimatedSprite {
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static byte[] u_ab_i_h = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static byte[] u_ab_j_h = new byte[]{73, 72, 68, 82};
    private static byte[] u_ab_k_h = new byte[]{80, 76, 84, 69};
    private static byte[] u_ab_l_h = new byte[]{116, 82, 78, 83};
    private static byte[] u_ab_m_h = new byte[]{73, 68, 65, 84};
    private static byte[] u_ab_n_h = new byte[]{8, 3, 0, 0, 0};
    private static byte[] u_ab_o_h = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private static byte[] u_ab_p_h = new byte[]{120, -100, 1};
    private static int[] u_ai_d_h = new int[256];
    public static boolean u_z_a_h = false;
    private static boolean u_z_c_h = false;
    private static int u_i_f_h = 0;
    private static int u_i_g_h = 0;
    private int u_i_h_h = -1;
    private int u_i_i_h = -1;
    private int u_i_j_h = -1;
    private static final boolean u_z_d_h = false;
    private static int[] u_ai_e_h = null;
    private boolean u_z_e_h = false;
    private static int u_i_k_h;
//#else
    private static byte[] u_ab_i_q = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static byte[] u_ab_j_q = new byte[]{73, 72, 68, 82};
    private static byte[] u_ab_k_q = new byte[]{80, 76, 84, 69};
    private static byte[] u_ab_l_q = new byte[]{116, 82, 78, 83};
    private static byte[] u_ab_m_q = new byte[]{73, 68, 65, 84};
    private static byte[] u_ab_n_q = new byte[]{8, 3, 0, 0, 0};
    private static byte[] u_ab_o_q = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private static byte[] u_ab_p_q = new byte[]{120, -100, 1};
    private static int[] u_ai_d_q = new int[256];
    public static boolean u_z_a_q = false;
    private static boolean u_z_c_q = false;
    private static int u_i_f_q = 0;
    private static int u_i_g_q = 0;
    private int u_i_h_q = -1;
    private int u_i_i_q = -1;
    private int u_i_j_q = -1;
    private static final boolean u_z_d_q = false;
    private static int[] u_ai_e_q = null;
    private boolean u_z_e_q = false;
    private static int u_i_k_q;
//#endif
    static int textWidth;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int u_i_l_h;
    int u_i_b_h;
    private int u_i_m_h;
    private int u_i_n_h;
    private int u_i_o_h;
    private boolean u_z_f_h = false;
    private boolean u_z_g_h = false;
    private byte[] u_ab_q_h = null;
    private short[][] u_aas_b_h;
//#else
    private static int u_i_l_q;
    int u_i_b_q;
    private int u_i_m_q;
    private int u_i_n_q;
    private int u_i_o_q;
    private boolean u_z_f_q = false;
    private boolean u_z_g_q = false;
    private byte[] u_ab_q_q = null;
    private short[][] u_aas_b_q;
//#endif
    private short u_s_b;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int u_i_p_h = -1;
    private int[] u_ai_f_h = new int[4];
    private static short[] u_as_e_h;
    private static int u_i_q_h = -1;
    private static int u_i_r_h = -1;
    private static int u_i_s_h = -1;
    private static int u_i_t_h = -1;
    private static int u_i_u_h = -1;
    private static int u_i_v_h = 0;
    static int[] u_ai_a_h;
    private static int[] u_ai_g_h;
    private int u_i_w_h;
    private byte[] u_ab_r_h;
    private byte[] u_ab_s_h;
    byte[] u_ab_a_h;
    byte[] u_ab_b_h;
    private short[] u_as_f_h;
    private short[] u_as_g_h;
    byte[] u_ab_c_h;
    short[] u_as_a_h;
    private byte[] u_ab_t_h;
    private short[] u_as_h_h;
    private byte[] u_ab_u_h;
    private short[] u_as_i_h;
//#else
    private int u_i_p_q = -1;
    private int[] u_ai_f_q = new int[4];
    private static short[] u_as_e_q;
    private static int u_i_q_q = -1;
    private static int u_i_r_q = -1;
    private static int u_i_s_q = -1;
    private static int u_i_t_q = -1;
    private static int u_i_u_q = -1;
    private static int u_i_v_q = 0;
    static int[] u_ai_a_q;
    private static int[] u_ai_g_q;
    private int u_i_w_q;
    private byte[] u_ab_r_q;
    private byte[] u_ab_s_q;
    byte[] u_ab_a_q;
    byte[] u_ab_b_q;
    private short[] u_as_f_q;
    private short[] u_as_g_q;
    byte[] u_ab_c_q;
    short[] u_as_a_q;
    private byte[] u_ab_t_q;
    private short[] u_as_h_q;
    private byte[] u_ab_u_q;
    private short[] u_as_i_q;
//#endif
    private byte[] u_ab_v;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private short[] u_as_j_h;
    private short[] u_as_k_h;
//#else
    private short[] u_as_j_q;
    private short[] u_as_k_q;
//#endif
    private byte[] u_ab_w;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    byte[] u_ab_d_h;
    byte[] u_ab_e_h;
    short[] u_as_b_h;
    short[] u_as_c_h;
//#else
    byte[] u_ab_d_q;
    byte[] u_ab_e_q;
    short[] u_as_b_q;
    short[] u_as_c_q;
//#endif
    private byte[] u_ab_x;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    short[] u_as_d_h;
//#else
    short[] u_as_d_q;
//#endif
    private byte[] u_ab_y;
    private byte[] u_ab_z;
    private byte[] u_ab_A;
//#if DEV_W910I_1MB
    private short[] u_as_l_h;
    private short[] u_as_m_h;
    byte[] u_ab_f_h;
    byte[] u_ab_g;
    int[] u_ai_b_h;
    private int u_i_x_h;
    short[][] u_aas_a_h;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    private short[] u_as_l_q;
    private short[] u_as_m_q;
    byte[] u_ab_f;
    byte[] u_ab_g_q;
    int[] u_ai_b_q;
    private int u_i_x_q;
    short[][] u_aas_a_q;
//#elif DEV_W910I_600KB
    private short[] u_as_l_h;
    private short[] u_as_m_h;
    byte[] u_ab_f;
    byte[] u_ab_g_h;
    int[] u_ai_b_h;
    private int u_i_x_h;
    short[][] u_aas_a_h;
//#else
    private short[] u_as_l_q;
    private short[] u_as_m_q;
    byte[] u_ab_f_q;
    byte[] u_ab_g;
    int[] u_ai_b_q;
    private int u_i_x_q;
    short[][] u_aas_a_q;
//#endif
    int[][] palettes;
    private byte[] u_ab_B;
    int paletteCount;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int u_i_y_h;
    private int u_i_z_h;
    private boolean u_z_h;
    private boolean u_z_i;
//#else
    private int u_i_y_q;
    private int u_i_z_q;
    private boolean u_z_h_q;
    private boolean u_z_i_q;
//#endif
    short u_s_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int u_i_d_h;
    int u_i_e_h;
    private int[][][] u_aaai_a_h;
    Image[][] u_aaimage_a;
    private Image[] u_aimage_a_h;
    private int[] u_ai_h_h;
    private int[] u_ai_i_h;
    private int[] u_ai_j_h;
    private int[] u_ai_k_h;
    private int[] u_ai_l_h;
    static final int[] u_ai_c_h = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
    private static int[] u_ai_m_h = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
    private static int[] u_ai_n_h = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
    private static int[] u_ai_o_h = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
    byte[] u_ab_h_h;
    private int[] u_ai_p_h;
    private static int u_i_A_h;
    private static int u_i_B_h;
    private static int u_i_C_h;
    private static int u_i_D_h;
    private static int[] u_ai_q_h = new int[4];
    private static boolean u_z_j = true;
    static boolean u_z_b_h = false;
//#else
    int u_i_d_q;
    int u_i_e_q;
    private int[][][] u_aaai_a_q;
    Image[][] u_aaimage_a_q;
    private Image[] u_aimage_a_q;
    private int[] u_ai_h_q;
    private int[] u_ai_i_q;
    private int[] u_ai_j_q;
    private int[] u_ai_k_q;
    private int[] u_ai_l_q;
    static final int[] u_ai_c_q = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
    private static int[] u_ai_m_q = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
    private static int[] u_ai_n_q = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
    private static int[] u_ai_o_q = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
    byte[] u_ab_h_q;
    private int[] u_ai_p_q;
    private static int u_i_A_q;
    private static int u_i_B_q;
    private static int u_i_C_q;
    private static int u_i_D_q;
    private static int[] u_ai_q_q = new int[4];
    private static boolean u_z_j_q = true;
    static boolean u_z_b_q = false;
//#endif

    final void um_a_66() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_ab_r_h = null;
        this.u_ab_s_h = null;
        this.u_ab_a_h = null;
        this.u_ab_b_h = null;
        this.u_ab_d_h = null;
        this.u_ab_c_h = null;
//#else
        this.u_ab_r_q = null;
        this.u_ab_s_q = null;
        this.u_ab_a_q = null;
        this.u_ab_b_q = null;
        this.u_ab_d_q = null;
        this.u_ab_c_q = null;
//#endif
        this.u_ab_z = null;
        this.u_ab_x = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_as_a_h = null;
        this.u_ab_t_h = null;
        this.u_as_h_h = null;
        this.u_ab_u_h = null;
        this.u_as_i_h = null;
//#else
        this.u_as_a_q = null;
        this.u_ab_t_q = null;
        this.u_as_h_q = null;
        this.u_ab_u_q = null;
        this.u_as_i_q = null;
//#endif
        this.u_ab_v = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_as_j_h = null;
        this.u_as_k_h = null;
//#else
        this.u_as_j_q = null;
        this.u_as_k_q = null;
//#endif
        this.u_ab_w = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_as_d_h = null;
//#else
        this.u_as_d_q = null;
//#endif
        this.u_ab_y = null;
        if (this.palettes != null) {
            for (int var0 = 0; var0 < this.palettes.length; var0++) {
                this.palettes[var0] = null;
            }

            this.palettes = null;
        }

        AnimatedSprite var1 = this;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_aaimage_a != null) {
            for (int var2 = 0; var2 < var1.u_aaimage_a.length; var2++) {
                var1.u_aaimage_a[var2] = null;
//#else
        if (this.u_aaimage_a_q != null) {
            for (int var2 = 0; var2 < var1.u_aaimage_a_q.length; var2++) {
                var1.u_aaimage_a_q[var2] = null;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            var1.u_aaimage_a = null;
//#else
            var1.u_aaimage_a_q = null;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_aimage_a_h = null;
        this.u_ai_h_h = null;
        this.u_ai_i_h = null;
        this.u_ai_j_h = null;
        this.u_ai_k_h = null;
        this.u_ai_l_h = null;
//#else
        this.u_aimage_a_q = null;
        this.u_ai_h_q = null;
        this.u_ai_i_q = null;
        this.u_ai_j_q = null;
        this.u_ai_k_q = null;
        this.u_ai_l_q = null;
//#endif
    }

    final void um_a_189(byte[] var0, int var1) {
        Object var2 = null;
        boolean var3 = true;
        int var4 = 16777215;
        var1 = 0;
        var0 = var0;
        if (var0 != null) {
            try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_z_j) {
//#else
                if (u_z_j_q) {
//#endif
                    System.gc();
                }

                var1++;
                int var5 = ++var1;
                var1++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_x_h = (var0[var5] & 255) + ((var0[var1++] & 255) << 8) + ((var0[var1++] & 255) << 16) + ((var0[var1++] & 255) << 24);
//#else
                this.u_i_x_q = (var0[var5] & 255) + ((var0[var1++] & 255) << 8) + ((var0[var1++] & 255) << 16) + ((var0[var1++] & 255) << 24);
//#endif
                byte[] var6 = var0;
                int var7 = var1;
                AnimatedSprite var8 = this;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_w_h = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                if (var8.u_i_w_h > 0) {
                    var8.u_ab_a_h = new byte[var8.u_i_w_h];
                    var8.u_ab_b_h = new byte[var8.u_i_w_h];
//#else
                this.u_i_w_q = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                if (var8.u_i_w_q > 0) {
                    var8.u_ab_a_q = new byte[var8.u_i_w_q];
                    var8.u_ab_b_q = new byte[var8.u_i_w_q];
//#endif
                    int var9 = 0;
                    int var10 = 0;
                    short[][] var11 = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var8.u_ab_h_h = new byte[var8.u_i_w_h];
                    var8.u_ai_p_h = new int[var8.u_i_w_h];
//#else
                    var8.u_ab_h_q = new byte[var8.u_i_w_q];
                    var8.u_ai_p_q = new int[var8.u_i_w_q];
//#endif
                    boolean var12 = false;
                    boolean var13 = false;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    for (int var14 = 0; var14 < var8.u_i_w_h; var14++) {
//#else
                    for (int var14 = 0; var14 < var8.u_i_w_q; var14++) {
//#endif
                        boolean var15 = false;
                        boolean var16 = false;
                        if ((var6[var7] & 255) == 0) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 0;
//#else
                            var8.u_ab_h_q[var14] = 0;
//#endif
                            var12 = false;
                            var13 = true;
                        } else if ((var6[var7] & 255) == 255) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 1;
//#else
                            var8.u_ab_h_q[var14] = 1;
//#endif
                            var12 = true;
                            var13 = true;
                        } else if ((var6[var7] & 255) == 254) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 2;
//#else
                            var8.u_ab_h_q[var14] = 2;
//#endif
                            var12 = true;
                            var13 = true;
                        } else if ((var6[var7] & 255) == 253) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 5;
//#else
                            var8.u_ab_h_q[var14] = 5;
//#endif
                            var12 = false;
                            var13 = true;
                        } else if ((var6[var7] & 255) == 252) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 3;
//#else
                            var8.u_ab_h_q[var14] = 3;
//#endif
                            var12 = true;
                            var13 = true;
                            var15 = true;
                        } else if ((var6[var7] & 255) == 251) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 4;
//#else
                            var8.u_ab_h_q[var14] = 4;
//#endif
                            var12 = true;
                            var13 = true;
                            var15 = true;
                        } else if ((var6[var7] & 255) == 250) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 6;
//#else
                            var8.u_ab_h_q[var14] = 6;
//#endif
                            var12 = true;
                            var13 = false;
                            var16 = true;
                        } else if ((var6[var7] & 255) == 249) {
                            var7++;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_h_h[var14] = 7;
//#else
                            var8.u_ab_h_q[var14] = 7;
//#endif
                            var12 = true;
                            var13 = false;
                            var16 = true;
                        }

                        if (var12) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ai_p_h[var14] = (var6[var7++] & 255)
//#else
                            var8.u_ai_p_q[var14] = (var6[var7++] & 255)
//#endif
                                + ((var6[var7++] & 255) << 8)
                                + ((var6[var7++] & 255) << 16)
                                + ((var6[var7++] & 255) << 24);
                        }

                        if (var13) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var8.u_ab_a_h[var14] = var6[var7++];
                            var8.u_ab_b_h[var14] = var6[var7++];
//#else
                            var8.u_ab_a_q[var14] = var6[var7++];
                            var8.u_ab_b_q[var14] = var6[var7++];
//#endif
                        }

                        if (var15) {
                            if (var11 == null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var11 = new short[var8.u_i_w_h][];
//#else
                                var11 = new short[var8.u_i_w_q][];
//#endif
                            }

                            short[] var17;
                            (var17 = new short[2])[0] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var17[1] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var11[var14] = var17;
                            var9++;
                            var10 += 2;
                        }

                        if (var16) {
                            if (var11 == null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var11 = new short[var8.u_i_w_h][];
//#else
                                var11 = new short[var8.u_i_w_q][];
//#endif
                            }

                            short[] var18;
                            (var18 = new short[4])[0] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var18[1] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var18[2] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var18[3] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                            var11[var14] = var18;
                            var9++;
                            var10 += 4;
                        }
                    }

                    if (var9 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var8.u_as_f_h = new short[var10];
                        var8.u_as_g_h = new short[var9 << 1];
//#else
                        var8.u_as_f_q = new short[var10];
                        var8.u_as_g_q = new short[var9 << 1];
//#endif
                        int var19 = 0;
                        int var20 = 0;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        for (short var21 = 0; var21 < var8.u_i_w_h; var21++) {
//#else
                        for (short var21 = 0; var21 < var8.u_i_w_q; var21++) {
//#endif
                            byte var22;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (var8.u_ab_h_h[var21] == 3 || var8.u_ab_h_h[var21] == 4) {
//#else
                            if (var8.u_ab_h_q[var21] == 3 || var8.u_ab_h_q[var21] == 4) {
//#endif
                                var22 = 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            } else if (var8.u_ab_h_h[var21] != 6 && var8.u_ab_h_h[var21] != 7) {
//#else
                            } else if (var8.u_ab_h_q[var21] != 6 && var8.u_ab_h_q[var21] != 7) {
//#endif
                                var22 = -1;
                            } else {
                                var22 = 4;
                            }

                            if (var22 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var8.u_as_g_h[var19 << 1] = var21;
                                var8.u_as_g_h[(var19 << 1) + 1] = (short)(var20);
//#else
                                var8.u_as_g_q[var19 << 1] = var21;
                                var8.u_as_g_q[(var19 << 1) + 1] = (short)(var20);
//#endif

                                for (int var23 = 0; var23 < var22; var23++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                    var8.u_as_f_h[var20] = var11[var21][var23];
//#else
                                    var8.u_as_f_q[var20] = var11[var21][var23];
//#endif
                                    var20++;
                                }

                                var11[var21] = null;
                                var19++;
                            }
                        }
                    }
                }

                var1 = var7;
                var6 = var0;
                var7 = var1;
                AnimatedSprite var24 = this;
                short var25;
                if ((var25 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8))) > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var24.u_ab_d_h = new byte[var25];
                    var24.u_as_b_h = new short[var25];
                    var24.u_as_c_h = new short[var25];
                    var24.u_ab_e_h = new byte[var25];
//#else
                    var24.u_ab_d_q = new byte[var25];
                    var24.u_as_b_q = new short[var25];
                    var24.u_as_c_q = new short[var25];
                    var24.u_ab_e_q = new byte[var25];
//#endif

                    for (int var26 = 0; var26 < var25; var26++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var24.u_ab_d_h[var26] = var6[var7++];
                        var24.u_as_b_h[var26] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var24.u_as_c_h[var26] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var24.u_ab_e_h[var26] = var6[var7++];
//#else
                        var24.u_ab_d_q[var26] = var6[var7++];
                        var24.u_as_b_q[var26] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var24.u_as_c_q[var26] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var24.u_ab_e_q[var26] = var6[var7++];
//#endif
                    }
                }

                var1 = var7;
                var6 = var0;
                var7 = var1;
                AnimatedSprite var27 = this;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if ((this.u_i_x_h & 32768) != 0) {
//#else
                if ((this.u_i_x_q & 32768) != 0) {
//#endif
                    var25 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if ((var27.u_i_x_h & 1024) == 0) {
//#else
                    if ((var27.u_i_x_q & 1024) == 0) {
//#endif
                        var27.u_ab_v = new byte[var25 << 2];
                        System.arraycopy(var6, var7, var27.u_ab_v, 0, var25 << 2);
                        var7 += var25 << 2;
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var27.u_as_j_h = new short[var25 << 2];
                        var7 = um_a_195(var6, var7, var27.u_as_j_h, 0, var25 << 2, false);
//#else
                        var27.u_as_j_q = new short[var25 << 2];
                        var7 = um_a_195(var6, var7, var27.u_as_j_q, 0, var25 << 2, false);
//#endif
                    }
                }

                if ((var25 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8))) > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var27.u_ab_c_h = new byte[var25];
                    var27.u_as_a_h = new short[var25];
                    if ((var27.u_i_x_h & 32768) != 0) {
                        var27.u_as_k_h = new short[var25 + 1];
//#else
                    var27.u_ab_c_q = new byte[var25];
                    var27.u_as_a_q = new short[var25];
                    if ((var27.u_i_x_q & 32768) != 0) {
                        var27.u_as_k_q = new short[var25 + 1];
//#endif
                    }

                    short var28 = 0;

                    for (int var29 = 0; var29 < var25; var29++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var27.u_ab_c_h[var29] = var6[var7++];
                        var27.u_as_a_h[var29] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        if ((var27.u_i_x_h & 32768) != 0 && (var27.u_i_x_h & 32768) != 0) {
                            var27.u_as_k_h[var29] = var28;
//#else
                        var27.u_ab_c_q[var29] = var6[var7++];
                        var27.u_as_a_q[var29] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        if ((var27.u_i_x_q & 32768) != 0 && (var27.u_i_x_q & 32768) != 0) {
                            var27.u_as_k_q[var29] = var28;
//#endif
                            var28 = (short)(var28 + var6[var7++]);
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if ((var27.u_i_x_h & 32768) != 0) {
                        var27.u_as_k_h[var27.u_as_k_h.length - 1] = var28;
//#else
                    if ((var27.u_i_x_q & 32768) != 0) {
                        var27.u_as_k_q[var27.u_as_k_q.length - 1] = var28;
//#endif
                    }
                }

                var1 = var7;
                var6 = var0;
                var7 = var1;
                AnimatedSprite var30 = this;
                if ((var25 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8))) > 0) {
                    var30.u_ab_z = new byte[var25];
                    var30.u_ab_A = new byte[var25];
//#if DEV_W910I_1MB
                    var30.u_as_l_h = new short[var25];
                    var30.u_as_m_h = new short[var25];
                    var30.u_ab_f_h = new byte[var25];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                    var30.u_as_l_q = new short[var25];
                    var30.u_as_m_q = new short[var25];
                    var30.u_ab_f = new byte[var25];
//#elif DEV_W910I_600KB
                    var30.u_as_l_h = new short[var25];
                    var30.u_as_m_h = new short[var25];
                    var30.u_ab_f = new byte[var25];
//#else
                    var30.u_as_l_q = new short[var25];
                    var30.u_as_m_q = new short[var25];
                    var30.u_ab_f_q = new byte[var25];
//#endif

                    for (int var31 = 0; var31 < var25; var31++) {
                        var30.u_ab_z[var31] = var6[var7++];
                        var30.u_ab_A[var31] = var6[var7++];
//#if DEV_W910I_1MB
                        var30.u_as_l_h[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_as_m_h[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_ab_f_h[var31] = var6[var7++];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                        var30.u_as_l_q[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_as_m_q[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_ab_f[var31] = var6[var7++];
//#elif DEV_W910I_600KB
                        var30.u_as_l_h[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_as_m_h[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_ab_f[var31] = var6[var7++];
//#else
                        var30.u_as_l_q[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_as_m_q[var31] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var30.u_ab_f_q[var31] = var6[var7++];
//#endif
                    }
                }

                var1 = var7;
                var6 = var0;
                var7 = var1;
                AnimatedSprite var32 = this;
                if ((var25 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8))) > 0) {
                    var32.u_ab_x = new byte[var25];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var32.u_as_d_h = new short[var25];
//#else
                    var32.u_as_d_q = new short[var25];
//#endif

                    for (int var33 = 0; var33 < var25; var33++) {
                        var32.u_ab_x[var33] = var6[var7++];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var32.u_as_d_h[var33] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
//#else
                        var32.u_as_d_q[var33] = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
//#endif
                    }
                }

                var1 = var7;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.u_i_w_h <= 0) {
                    if (u_z_j) {
//#else
                if (this.u_i_w_q <= 0) {
                    if (u_z_j_q) {
//#endif
                        System.gc();
                    }
                } else {
                    boolean var34 = true;
                    var6 = var0;
                    var7 = var1;
                    AnimatedSprite var35 = this;
                    if (var7 < var6.length) {
                        short var36 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        var35.paletteCount = var6[var7++] & 255;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var35.u_i_y_h = var6[var7++] & 255;
                        if (var35.u_i_y_h == 0) {
                            var35.u_i_y_h = 256;
//#else
                        var35.u_i_y_q = var6[var7++] & 255;
                        if (var35.u_i_y_q == 0) {
                            var35.u_i_y_q = 256;
//#endif
                        }

                        if (var35.palettes == null) {
                            var35.palettes = new int[16][];
                        }

                        for (int var37 = 0; var37 < var35.paletteCount; var37++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var35.palettes[var37] = new int[var35.u_i_y_h];
//#else
                            var35.palettes[var37] = new int[var35.u_i_y_q];
//#endif
                            if (var36 == -30584) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                for (int var38 = 0; var38 < var35.u_i_y_h; var38++) {
//#else
                                for (int var38 = 0; var38 < var35.u_i_y_q; var38++) {
//#endif
                                    int var39;
                                    if ((
                                            (
                                                    var39 = (var6[var7++] & 255)
                                                        + ((var6[var7++] & 255) << 8)
                                                        + ((var6[var7++] & 255) << 16)
                                                        + ((var6[var7++] & 255) << 24)
                                                )
                                                & 0xFF000000
                                        )
                                        != -16777216) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        var35.u_z_h = true;
//#else
                                        var35.u_z_h_q = true;
//#endif
                                        if ((var39 & 0xFF000000) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            var35.u_z_i = true;
//#else
                                            var35.u_z_i_q = true;
//#endif
                                        }
                                    }

                                    var35.palettes[var37][var38] = var39;
                                }
                            } else if (var36 == 21781) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                for (int var40 = 0; var40 < var35.u_i_y_h; var40++) {
//#else
                                for (int var40 = 0; var40 < var35.u_i_y_q; var40++) {
//#endif
                                    short var41 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                                    int var42 = -16777216;
                                    if ((var41 & '耀') != 32768) {
                                        var42 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        var35.u_z_h = true;
//#else
                                        var35.u_z_h_q = true;
//#endif
                                    }

                                    int var43;
                                    if ((var43 = var42 | (var41 & 31744) << 9 | (var41 & 992) << 6 | (var41 & 31) << 3) == 16253176) {
                                        var43 = 16711935;
                                    }

                                    var35.palettes[var37][var40] = var43;
                                }
                            }
                        }

                        var35.u_s_a = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                        if (var35.u_s_a == 25840 || var35.u_s_a == -22976) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            int var44 = var35.u_i_y_h - 1;
                            var35.u_i_d_h = 1;
//#else
                            int var44 = var35.u_i_y_q - 1;
                            var35.u_i_d_q = 1;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            for (var35.u_i_e_h = 0; var44 != 0; var35.u_i_e_h++) {
//#else
                            for (var35.u_i_e_q = 0; var44 != 0; var35.u_i_e_q++) {
//#endif
                                var44 >>= 1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var35.u_i_d_h <<= 1;
//#else
                                var35.u_i_d_q <<= 1;
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var35.u_i_d_h--;
//#else
                            var35.u_i_d_q--;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (var35.u_i_w_h > 0) {
                            var35.u_ai_b_h = new int[var35.u_i_w_h];
//#else
                        if (var35.u_i_w_q > 0) {
                            var35.u_ai_b_q = new int[var35.u_i_w_q];
//#endif
                            int var45 = 0;
                            int var46 = var7;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            for (int var47 = 0; var47 < var35.u_i_w_h; var47++) {
//#else
                            for (int var47 = 0; var47 < var35.u_i_w_q; var47++) {
//#endif
                                int var48;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if ((var35.u_i_x_h & 128) != 0) {
//#else
                                if ((var35.u_i_x_q & 128) != 0) {
//#endif
                                    var48 = (var6[var7++] & 255) + ((var6[var7++] & 255) << 8) + ((var6[var7++] & 255) << 16) + ((var6[var7++] & 255) << 24);
                                } else {
                                    var48 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var35.u_ai_b_h[var47] = var45;
//#else
                                var35.u_ai_b_q[var47] = var45;
//#endif
                                var45 += var48;
                                var7 += var48;
                            }

                            var7 = var46;
//#if DEV_K800I_600KB || DEV_K850I_600KB
                            var35.u_ab_g_q = new byte[var45];
//#elif DEV_W910I_600KB
                            var35.u_ab_g_h = new byte[var45];
//#else
                            var35.u_ab_g = new byte[var45];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            for (int var49 = 0; var49 < var35.u_i_w_h; var49++) {
//#else
                            for (int var49 = 0; var49 < var35.u_i_w_q; var49++) {
//#endif
                                int var50;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if ((var35.u_i_x_h & 128) != 0) {
//#else
                                if ((var35.u_i_x_q & 128) != 0) {
//#endif
                                    var50 = (var6[var7++] & 255) + ((var6[var7++] & 255) << 8) + ((var6[var7++] & 255) << 16) + ((var6[var7++] & 255) << 24);
                                } else {
                                    var50 = (short)((var6[var7++] & 255) + ((var6[var7++] & 255) << 8));
                                }

                                var4 = var49;
//#if DEV_W910I_1MB
                                System.arraycopy(var6, var7, var35.u_ab_g, var35.u_ai_b_h[var4], var50);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                                System.arraycopy(var6, var7, var35.u_ab_g_q, var35.u_ai_b_q[var4], var50);
//#elif DEV_W910I_600KB
                                System.arraycopy(var6, var7, var35.u_ab_g_h, var35.u_ai_b_h[var4], var50);
//#else
                                System.arraycopy(var6, var7, var35.u_ab_g, var35.u_ai_b_q[var4], var50);
//#endif
                                var7 += var50;
                            }
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_z_j) {
//#else
                    if (u_z_j_q) {
//#endif
                        System.gc();
                    }
                }
            } catch (Exception var51) {
            }
        }
    }

    final void um_a_182(boolean var0) {
        this.u_ab_B = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_aas_a_h = null;
//#else
        this.u_aas_a_q = null;
//#endif
        this.palettes = null;
//#if DEV_W910I_1MB
        this.u_ab_g = null;
        this.u_ai_b_h = null;
        if (u_z_j) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.u_ab_g_q = null;
        this.u_ai_b_q = null;
        if (u_z_j_q) {
//#elif DEV_W910I_600KB
        this.u_ab_g_h = null;
        this.u_ai_b_h = null;
        if (u_z_j) {
//#else
        this.u_ab_g = null;
        this.u_ai_b_q = null;
        if (u_z_j_q) {
//#endif
            System.gc();
        }
    }

    final int um_a_79(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_ab_A[this.u_as_d_h[var0] + var1] & 0xFF;
//#else
        return this.u_ab_A[this.u_as_d_q[var0] + var1] & 0xFF;
//#endif
    }

    final int um_a_69(int var0) {
        return this.u_ab_x[var0] & 0xFF;
    }

    final int um_b_221(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_ab_a_h[var0] & 0xFF;
//#else
        return this.u_ab_a_q[var0] & 0xFF;
//#endif
    }

    final int um_c_254(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_ab_b_h[var0] & 0xFF;
//#else
        return this.u_ab_b_q[var0] & 0xFF;
//#endif
    }

    final int um_d_275(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_as_l_h[var0];
//#else
        return this.u_as_l_q[var0];
//#endif
    }

    final int um_e_293(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_as_m_h[var0];
//#else
        return this.u_as_m_q[var0];
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final int um_f_303(int var0) {
        this.um_a_202(u_ai_q_h, var0, 0, 0, 0);
        return u_ai_q_h[2] - u_ai_q_h[0];
//#elif DEV_K850I_600KB
    final int um_f_303(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[2] - u_ai_q_q[0];
//#else
    final int um_f_302(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[2] - u_ai_q_q[0];
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final int um_g_311(int var0) {
        this.um_a_202(u_ai_q_h, var0, 0, 0, 0);
        return u_ai_q_h[3] - u_ai_q_h[1];
//#elif DEV_K850I_600KB
    final int um_g_312(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[3] - u_ai_q_q[1];
//#else
    final int um_g_310(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[3] - u_ai_q_q[1];
//#endif
    }

    final int um_b_226(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0 = this.u_as_a_h[var0] + var1;
        return this.u_as_b_h[var0];
//#else
        var0 = this.u_as_a_q[var0] + var1;
        return this.u_as_b_q[var0];
//#endif
    }

    final int um_c_259(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0 = this.u_as_a_h[var0] + var1;
        return this.u_as_c_h[var0];
//#else
        var0 = this.u_as_a_q[var0] + var1;
        return this.u_as_c_q[var0];
//#endif
    }

    final int um_d_280(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0 = this.u_as_d_h[var0] + var1;
//#else
        var0 = this.u_as_d_q[var0] + var1;
//#endif
        return this.u_ab_z[var0] & 0xFF;
    }

    final void um_a_202(int[] var0, int var1, int var2, int var3, int var4) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_A_h = Integer.MAX_VALUE;
        u_i_B_h = Integer.MAX_VALUE;
        u_i_C_h = Integer.MIN_VALUE;
        u_i_D_h = Integer.MIN_VALUE;
        u_i_v_h = 1;
        this.um_a_165(null, var1, 0, 0, 0, 0, 0);
        u_i_v_h = 0;
        var0[0] = u_i_A_h;
        var0[1] = u_i_B_h;
        var0[2] = u_i_C_h;
        var0[3] = u_i_D_h;
//#else
        u_i_A_q = Integer.MAX_VALUE;
        u_i_B_q = Integer.MAX_VALUE;
        u_i_C_q = Integer.MIN_VALUE;
        u_i_D_q = Integer.MIN_VALUE;
        u_i_v_q = 1;
        this.um_a_169(null, var1, 0, 0, 0, 0, 0);
        u_i_v_q = 0;
        var0[0] = u_i_A_q;
        var0[1] = u_i_B_q;
        var0[2] = u_i_C_q;
        var0[3] = u_i_D_q;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final Object um_a_70(int var0) {
//#else
    final Object um_a_71(int var0) {
//#endif
        return var0 >= 0 && var0 < this.paletteCount && this.palettes != null && var0 < this.palettes.length ? this.palettes[var0] : null;
    }

    final int um_a_65() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_ab_c_h == null ? 0 : this.u_ab_c_h.length;
//#else
        return this.u_ab_c_q == null ? 0 : this.u_ab_c_q.length;
//#endif
    }

    private boolean um_a_75(int var0) {
//#if DEV_W910I_1MB
        return this.u_ai_b_h == null ? false : this.u_ab_g != null;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        return this.u_ai_b_q == null ? false : this.u_ab_g_q != null;
//#elif DEV_W910I_600KB
        return this.u_ai_b_h == null ? false : this.u_ab_g_h != null;
//#else
        return this.u_ai_b_q == null ? false : this.u_ab_g != null;
//#endif
    }

    final void um_a_113(int var0, int var1, int[] var2, int var3) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_as_k_h != null && var2 != null) {
            int var4 = this.u_as_k_h[var0];
//#else
        if (this.u_as_k_q != null && var2 != null) {
            int var4 = this.u_as_k_q[var0];
//#endif
            int var5;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((var5 = (var5 = this.u_as_k_h[var0 + 1]) - var4) > 0 && var1 < var5) {
//#else
            if ((var5 = (var5 = this.u_as_k_q[var0 + 1]) - var4) > 0 && var1 < var5) {
//#endif
                var4 = var4 + var1 << 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if ((this.u_i_x_h & 1024) == 0) {
//#else
                if ((this.u_i_x_q & 1024) == 0) {
//#endif
                    if (this.u_ab_v != null) {
                        var2[0] = this.u_ab_v[var4];
                        var2[1] = this.u_ab_v[var4 + 1];
                        var2[2] = this.u_ab_v[var4 + 2] & 255;
                        var2[3] = this.u_ab_v[var4 + 3] & 255;
                    }

                    return;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.u_as_j_h == null) {
//#else
                if (this.u_as_j_q == null) {
//#endif
                    return;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2[0] = this.u_as_j_h[var4];
                var2[1] = this.u_as_j_h[var4 + 1];
                var2[2] = this.u_as_j_h[var4 + 2] & '\uffff';
                var2[3] = this.u_as_j_h[var4 + 3] & '\uffff';
//#else
                var2[0] = this.u_as_j_q[var4];
                var2[1] = this.u_as_j_q[var4 + 1];
                var2[2] = this.u_as_j_q[var4 + 2] & '\uffff';
                var2[3] = this.u_as_j_q[var4 + 3] & '\uffff';
//#endif
            } else {
                var2[0] = 0;
                var2[1] = 0;
                var2[2] = 0;
                var2[3] = 0;
            }
        }
    }

    public static int[] um_a_197(int[] var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var0 != null && var0 == u_ai_a_h) {
            if (var0 != null && var0 == u_ai_g_h) {
//#else
        if (var0 != null && var0 == u_ai_a_q) {
            if (var0 != null && var0 == u_ai_g_q) {
//#endif
                return null;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_ai_g_h == null) {
                u_ai_g_h = new int[10000];
//#else
            if (u_ai_g_q == null) {
                u_ai_g_q = new int[10000];
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            return u_ai_g_h;
//#else
            return u_ai_g_q;
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_ai_a_h == null) {
                u_ai_a_h = new int[67200];
//#else
            if (u_ai_a_q == null) {
                u_ai_a_q = new int[67200];
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            return u_ai_a_h;
//#else
            return u_ai_a_q;
//#endif
        }
    }

    final void um_a_127(int var0, int[] var1) {
        this.palettes[1] = var1;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var1 = this.u_as_d_h[var1] + var2;
//#else
    final void um_a_170(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var1 = this.u_as_d_q[var1] + var2;
//#endif
        var2 = this.u_ab_z[var1] & 255;
        if ((var5 & 1) != 0) {
            int var8 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var6 = 0 + this.u_as_l_h[var8];
//#else
            var6 = 0 + this.u_as_l_q[var8];
//#endif
        } else {
            int var9 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var6 = 0 - this.u_as_l_h[var9];
//#else
            var6 = 0 - this.u_as_l_q[var9];
//#endif
        }

        if ((var5 & 2) != 0) {
            int var10 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var7 = 0 + this.u_as_m_h[var10];
//#else
            var7 = 0 + this.u_as_m_q[var10];
//#endif
        } else {
            int var11 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var7 = 0 - this.u_as_m_h[var11];
//#else
            var7 = 0 - this.u_as_m_q[var11];
//#endif
        }

//#if DEV_W910I_1MB
        this.um_a_165(var0, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f_h[var1] & 15, var6, var7);
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        this.um_a_169(var0, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f[var1] & 15, var6, var7);
//#elif DEV_W910I_600KB
        this.um_a_165(var0, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f[var1] & 15, var6, var7);
//#else
        this.um_a_169(var0, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f_q[var1] & 15, var6, var7);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final void um_a_165(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
//#else
    final void um_a_169(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
//#endif
        int var7 = var1;
        int var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if ((var8 = this.u_ab_c_h[var7] & 255) > 0) {
//#else
        if ((var8 = this.u_ab_c_q[var7] & 255) > 0) {
//#endif
            for (int var9 = 0; var9 < var8; var9++) {
                int var10 = var4;
                int var11 = var3;
                int var12 = var2;
                int var13 = var9;
                int var14 = var1;
                Graphics var15 = var0;
                AnimatedSprite var16 = this;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var14 = this.u_as_a_h[var14] + var13;
                var13 = var16.u_ab_e_h[var14] & 255;
                int var17 = var16.u_ab_d_h[var14] & 255;
//#else
                var14 = this.u_as_a_q[var14] + var13;
                var13 = var16.u_ab_e_q[var14] & 255;
                int var17 = var16.u_ab_d_q[var14] & 255;
//#endif
                int var18 = 0;
                int var19 = 0;
                var18 = var16.um_b_221(var17);
                var19 = var16.um_c_254(var17);
                if (((var13 = var10 ^ var13) & 4) != 0) {
                    int var20 = var18;
                    var18 = var19;
                    var19 = var20;
                }

                int var21;
                if ((var10 & 1) != 0) {
                    int var22 = var14;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var21 = -(var16.u_as_b_h[var22] + var18);
//#else
                    var21 = -(var16.u_as_b_q[var22] + var18);
//#endif
                } else {
                    int var23 = var14;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var21 = var16.u_as_b_h[var23];
//#else
                    var21 = var16.u_as_b_q[var23];
//#endif
                }

                if ((var10 & 2) != 0) {
                    int var24 = var14;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var14 = -(var16.u_as_c_h[var24] + var19);
//#else
                    var14 = -(var16.u_as_c_q[var24] + var19);
//#endif
                } else {
                    int var25 = var14;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var14 = var16.u_as_c_h[var25];
//#else
                    var14 = var16.u_as_c_q[var25];
//#endif
                }

                var12 += var21;
                var11 += var14;
                int var26 = var13 & 15;
                int var27 = var11;
                var13 = var12;
                var14 = var17;
                Graphics var28 = var15;
                AnimatedSprite var29 = var16;
                var10 = var16.um_b_221(var14);
                var17 = var29.um_c_254(var14);
                var21 = var10;
                var18 = var17;
                if ((var26 & 4) != 0) {
                    var10 = var17;
                    var17 = var21;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (var29.u_ab_h_h[var14] != 0 && var28 != null) {
                    var28.setColor(var29.u_ai_p_h[var14]);
                    switch (var29.u_ab_h_h[var14]) {
//#else
                if (var29.u_ab_h_q[var14] != 0 && var28 != null) {
                    var28.setColor(var29.u_ai_p_q[var14]);
                    switch (var29.u_ab_h_q[var14]) {
//#endif
                        case 1:
                            GameEngine.um_d_285(var13, var27, --var10, --var17);
                            break;
                        case 2:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if ((var29.u_ai_p_h[var14] & 0xFF000000) != -16777216 && (var29.u_ai_p_h[var14] & 0xFF000000) != 0) {
                                GameEngine.um_e_294(var29.u_ai_p_h[var14]);
//#else
                            if ((var29.u_ai_p_q[var14] & 0xFF000000) != -16777216 && (var29.u_ai_p_q[var14] & 0xFF000000) != 0) {
                                GameEngine.um_e_294(var29.u_ai_p_q[var14]);
//#endif
                                GameEngine.fillRectTranslucent(var28, var13, var27, var10, var17);
                            } else {
                                GameEngine.um_c_270(var28, var13, var27, var10, var17);
                            }
                            break;
                        case 3:
                        case 4:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if ((var19 = var29.um_h_319(var14)) != -1) {
                                int var30 = var29.u_as_f_h[var19];
                                int var31 = var29.u_as_f_h[var19 + 1];
//#elif DEV_K850I_600KB
                            if ((var19 = var29.um_h_320(var14)) != -1) {
                                int var30 = var29.u_as_f_q[var19];
                                int var31 = var29.u_as_f_q[var19 + 1];
//#else
                            if ((var19 = var29.um_h_318(var14)) != -1) {
                                int var30 = var29.u_as_f_q[var19];
                                int var31 = var29.u_as_f_q[var19 + 1];
//#endif
                                if ((var26 & 1) != 0) {
                                    var30 = 90 - var30;
                                }

                                if ((var26 & 2) != 0) {
                                    var30 = -var30;
                                    var31 = -var31;
                                }

                                if ((var26 & 4) != 0) {
                                    var30 -= 90;
                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                if (var29.u_ab_h_h[var14] == 3) {
//#else
                                if (var29.u_ab_h_q[var14] == 3) {
//#endif
                                    var28.drawArc(var13, var27, var10, var17, var30, var31);
                                } else {
                                    var28.fillArc(var13, var27, var10, var17, var30, var31);
                                }
                            }
                        case 5:
                        default:
                            break;
                        case 6:
                        case 7:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if ((var19 = var29.um_h_319(var14)) != -1) {
                                short var32 = var29.u_as_f_h[var19];
                                short var33 = var29.u_as_f_h[var19 + 1];
                                short var34 = var29.u_as_f_h[var19 + 2];
                                short var35 = var29.u_as_f_h[var19 + 3];
                                if (var29.u_ab_h_h[var14] == 6) {
//#elif DEV_K850I_600KB
                            if ((var19 = var29.um_h_320(var14)) != -1) {
                                short var32 = var29.u_as_f_q[var19];
                                short var33 = var29.u_as_f_q[var19 + 1];
                                short var34 = var29.u_as_f_q[var19 + 2];
                                short var35 = var29.u_as_f_q[var19 + 3];
                                if (var29.u_ab_h_q[var14] == 6) {
//#else
                            if ((var19 = var29.um_h_318(var14)) != -1) {
                                short var32 = var29.u_as_f_q[var19];
                                short var33 = var29.u_as_f_q[var19 + 1];
                                short var34 = var29.u_as_f_q[var19 + 2];
                                short var35 = var29.u_as_f_q[var19 + 3];
                                if (var29.u_ab_h_q[var14] == 6) {
//#endif
                                    var28.drawLine(var13, var27, var13 + var32, var27 + var33);
                                    var28.drawLine(var13 + var32, var27 + var33, var13 + var34, var27 + var35);
                                    var28.drawLine(var13, var27, var13 + var34, var27 + var35);
                                } else {
                                    var28.fillTriangle(var13, var27, var13 + var32, var27 + var33, var13 + var34, var27 + var35);
                                }
                            }
                    }
//#if DEV_W910I_1MB || DEV_W910I_600KB
                } else if (u_i_v_h == 1) {
                    if (var13 < u_i_A_h) {
                        u_i_A_h = var13;
//#else
                } else if (u_i_v_q == 1) {
                    if (var13 < u_i_A_q) {
                        u_i_A_q = var13;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var27 < u_i_B_h) {
                        u_i_B_h = var27;
//#else
                    if (var27 < u_i_B_q) {
                        u_i_B_q = var27;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var13 + var10 > u_i_C_h) {
                        u_i_C_h = var13 + var10;
//#else
                    if (var13 + var10 > u_i_C_q) {
                        u_i_C_q = var13 + var10;
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var27 + var17 > u_i_D_h) {
                        u_i_D_h = var27 + var17;
//#else
                    if (var27 + var17 > u_i_D_q) {
                        u_i_D_q = var27 + var17;
//#endif
                    }
                } else if (var10 > 0 && var17 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (GameEngine.um_a_163(var28)) {
                        var19 = GameEngine.um_a_161(var28);
//#else
                    if (GameEngine.um_a_167(var28)) {
                        var19 = GameEngine.um_a_165(var28);
//#endif
                        int var36 = GameEngine.um_b_247(var28);
                        int var37 = GameEngine.um_c_268(var28);
                        int var38 = GameEngine.um_d_288(var28);
                        if (var13 + var10 < var19 || var27 + var17 < var36 || var13 >= var19 + var37 || var27 >= var36 + var38) {
                            continue;
                        }
                    }

                    int[] var39 = null;
                    Image var40 = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var29.u_aaimage_a != null && var29.u_aaimage_a[var29.u_i_z_h] != null) {
                        var40 = var29.u_aaimage_a[var29.u_i_z_h][var14];
//#else
                    if (var29.u_aaimage_a_q != null && var29.u_aaimage_a_q[var29.u_i_z_q] != null) {
                        var40 = var29.u_aaimage_a_q[var29.u_i_z_q][var14];
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (var29.u_aaai_a_h != null && var29.u_aaai_a_h[var29.u_i_z_h] != null) {
                        var39 = var29.u_aaai_a_h[var29.u_i_z_h][var14];
//#else
                    if (var29.u_aaai_a_q != null && var29.u_aaai_a_q[var29.u_i_z_q] != null) {
                        var39 = var29.u_aaai_a_q[var29.u_i_z_q][var14];
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    boolean var41 = var29.u_z_h;
//#else
                    boolean var41 = var29.u_z_h_q;
//#endif
                    if (var40 == null) {
                        int[] var42 = var39;
                        if (var39 == null) {
                            var42 = var29.um_a_77(var14);
                        }

                        if (var42 != null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            GameEngine.um_a_171(var28, var42, 0, var21, var13, var27, var21, var18, var41, var41, var26);
//#else
                            GameEngine.um_a_175(var28, var42, 0, var21, var13, var27, var21, var18, var41, var41, var26);
//#endif
                        }
                    } else {
                        var10 = var40.getWidth();
                        var17 = var40.getHeight();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        int var43 = u_ai_c_h[var26 & 7];
//#else
                        int var43 = u_ai_c_q[var26 & 7];
//#endif
                        boolean var44 = false;
                        boolean var45 = false;
                        Image var46 = var40;
                        if (var46 != null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (u_ai_c_h[var26 & 7] == 0) {
//#else
                            if (u_ai_c_q[var26 & 7] == 0) {
//#endif
                                var28.drawImage(var40, var13, var27, 0);
                            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var28.drawRegion(var40, 0, 0, var10, var17, u_ai_c_h[var26 & 7], var13, var27, 0);
//#else
                                var28.drawRegion(var40, 0, 0, var10, var17, u_ai_c_q[var26 & 7], var13, var27, 0);
//#endif
                            }
                        }
                    }
                }
            }
        }
    }

    final void um_a_86(int var0, int var1, int var2, int var3) {
        this.um_b_224(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_i_w_h != 0) {
//#else
        if (this.u_i_w_q != 0) {
//#endif
            if (var2 == -1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var2 = this.u_i_w_h - 1;
//#else
                var2 = this.u_i_w_q - 1;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = this.u_i_z_h;
            this.u_i_z_h = var0;
            if (u_z_j) {
//#else
            var3 = this.u_i_z_q;
            this.u_i_z_q = var0;
            if (u_z_j_q) {
//#endif
                System.gc();
            }

            for (int var4 = var1; var4 <= var2; var4++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (this.u_ab_h_h[var4] == 0) {
//#else
                if (this.u_ab_h_q[var4] == 0) {
//#endif
                    int var5 = this.um_b_221(var4);
                    int var6 = this.um_c_254(var4);
                    int[] var7;
                    if (var5 > 0 && var6 > 0 && (var7 = this.um_a_77(var4)) != null) {
                        int var8 = var4;
                        int var9 = var0;
                        int var10 = var6;
                        int var11 = var5;
                        int[] var12 = var7;
                        AnimatedSprite var13 = this;
                        int var14 = var11 * var10;
                        boolean var15 = false;

                        for (int var16 = 0; var16 < var14; var16++) {
                            if ((var12[var16] & 0xFF000000) != -16777216) {
                                var15 = true;
                                break;
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var13.u_aaimage_a[var9][var8] = GameEngine.um_a_204(var12, var11, var10, var15);
//#else
                        var13.u_aaimage_a_q[var9][var8] = GameEngine.um_a_204(var12, var11, var10, var15);
//#endif
                    }
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_z_j) {
//#else
            if (u_z_j_q) {
//#endif
                System.gc();
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_i_z_h = var3;
            if (u_z_j) {
//#else
            this.u_i_z_q = var3;
            if (u_z_j_q) {
//#endif
                System.gc();
            }
        }
    }

    private void um_b_224(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_aaimage_a == null) {
            this.u_aaimage_a = new Image[this.paletteCount][];
//#else
        if (this.u_aaimage_a_q == null) {
            this.u_aaimage_a_q = new Image[this.paletteCount][];
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_aaimage_a[var0] == null) {
            this.u_aaimage_a[var0] = new Image[this.u_i_w_h];
//#else
        if (this.u_aaimage_a_q[var0] == null) {
            this.u_aaimage_a_q[var0] = new Image[this.u_i_w_q];
//#endif
        }
    }

    final void um_b_219() {
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int um_h_319(int var0) {
        if (this.u_as_g_h != null) {
            for (byte var1 = 0; var1 < this.u_as_g_h.length; var1 += 2) {
                if (this.u_as_g_h[var1] == var0) {
                    return this.u_as_g_h[var1 + 1];
//#elif DEV_K850I_600KB
    private int um_h_320(int var0) {
        if (this.u_as_g_q != null) {
            for (byte var1 = 0; var1 < this.u_as_g_q.length; var1 += 2) {
                if (this.u_as_g_q[var1] == var0) {
                    return this.u_as_g_q[var1 + 1];
//#else
    private int um_h_318(int var0) {
        if (this.u_as_g_q != null) {
            for (byte var1 = 0; var1 < this.u_as_g_q.length; var1 += 2) {
                if (this.u_as_g_q[var1] == var0) {
                    return this.u_as_g_q[var1 + 1];
//#endif
                }
            }
        }

        return -1;
    }

    private int[] um_a_77(int var0) {
        if (this.um_a_75(var0)) {
            int var1 = var0;
//#if DEV_W910I_1MB
            if (this.um_a_193(this.u_ab_g, this.u_ai_b_h[var1], this.um_b_221(var0), this.um_c_254(var0))) {
                return u_ai_a_h;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (this.um_a_193(this.u_ab_g_q, this.u_ai_b_q[var1], this.um_b_221(var0), this.um_c_254(var0))) {
                return u_ai_a_q;
//#elif DEV_W910I_600KB
            if (this.um_a_193(this.u_ab_g_h, this.u_ai_b_h[var1], this.um_b_221(var0), this.um_c_254(var0))) {
                return u_ai_a_h;
//#else
            if (this.um_a_193(this.u_ab_g, this.u_ai_b_q[var1], this.um_b_221(var0), this.um_c_254(var0))) {
                return u_ai_a_q;
//#endif
            }
        }

        return null;
    }

    private boolean um_a_193(byte[] var0, int var1, int var2, int var3) {
        int var4 = 0;
        var2 *= var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_ai_a_h == null) {
            u_ai_a_h = new int[67200];
//#else
        if (u_ai_a_q == null) {
            u_ai_a_q = new int[67200];
//#endif
        }

        Object var5 = null;
        if (this.palettes == null) {
            return false;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if ((var5 = this.palettes[this.u_i_z_h]) == null) {
//#else
        if ((var5 = this.palettes[this.u_i_z_q]) == null) {
//#endif
            return false;
        }

        int var6 = 0;
        if (this.u_s_a != 25840) {
            if (this.u_s_a == 10225) {
                while (var4 < var2) {
                    int var7;
                    if ((var7 = var0[var1++] & 255) > 127) {
                        int var8 = var0[var1++] & 255;
                        var6 = (int)((int[])var5)[var8];
                        var7 -= 128;

                        while (var7-- > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_ai_a_h[var4++] = var6;
//#else
                            u_ai_a_q[var4++] = var6;
//#endif
                        }
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_ai_a_h[var4++] = (int)((int[])var5)[var7];
//#else
                        u_ai_a_q[var4++] = (int)((int[])var5)[var7];
//#endif
                    }
                }
            } else if (this.u_s_a == 22258) {
                var1--;
                var4--;
                var2--;

                while (var4 < var2) {
                    int var9;
                    if ((var9 = var0[++var1]) < 0) {
                        var9 += 128;

                        while (true) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_ai_a_h[++var4] = (int)((int[])var5)[var0[++var1] & 0xFF];
//#else
                            u_ai_a_q[++var4] = (int)((int[])var5)[var0[++var1] & 0xFF];
//#endif
                            if (--var9 <= 0) {
                                break;
                            }
                        }
                    } else {
                        var6 = (int)((int[])var5)[var0[++var1] & 0xFF];

                        while (true) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_ai_a_h[++var4] = var6;
//#else
                            u_ai_a_q[++var4] = var6;
//#endif
                            if (--var9 <= 0) {
                                break;
                            }
                        }
                    }
                }
            } else if (this.u_s_a == 5632) {
                int var10;
                var2 = (var10 = var2 + ((var2 & 1) == 0 ? 0 : 2)) >> 1;

                while (--var2 >= 0) {
                    byte var11 = var0[var1++];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_ai_a_h[var4++] = (int)((int[])var5)[var11 >> 4 & 15];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var11 & 15];
//#else
                    u_ai_a_q[var4++] = (int)((int[])var5)[var11 >> 4 & 15];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var11 & 15];
//#endif
                }
            } else if (this.u_s_a == 1024) {
                int var12;
                var2 = (var12 = var2 + ((var2 & 3) == 0 ? 0 : 4)) >> 2;

                while (--var2 >= 0) {
                    byte var13 = var0[var1++];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_ai_a_h[var4++] = (int)((int[])var5)[var13 >> 6 & 3];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var13 >> 4 & 3];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var13 >> 2 & 3];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var13 & 3];
//#else
                    u_ai_a_q[var4++] = (int)((int[])var5)[var13 >> 6 & 3];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var13 >> 4 & 3];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var13 >> 2 & 3];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var13 & 3];
//#endif
                }
            } else if (this.u_s_a == 512) {
                int var14;
                var2 = (var14 = var2 + ((var2 & 7) == 0 ? 0 : 8)) >> 3;

                while (--var2 >= 0) {
                    byte var15 = var0[var1++];
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 7 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 6 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 5 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 4 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 3 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 2 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 >> 1 & 1];
                    u_ai_a_h[var4++] = (int)((int[])var5)[var15 & 1];
//#else
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 7 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 6 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 5 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 4 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 3 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 2 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 >> 1 & 1];
                    u_ai_a_q[var4++] = (int)((int[])var5)[var15 & 1];
//#endif
                }
            }
        } else {
            while (var4 < var2) {
                int var16 = var0[var1++] & 255;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var6 = (int)((int[])var5)[var16 & this.u_i_d_h];
                var16 >>= this.u_i_e_h;
//#else
                var6 = (int)((int[])var5)[var16 & this.u_i_d_q];
                var16 >>= this.u_i_e_q;
//#endif

                while (var16-- >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_ai_a_h[var4++] = var6;
//#else
                    u_ai_a_q[var4++] = var6;
//#endif
                }
            }
        }

        return true;
    }

    final void um_a_205(short[] var0) {
        this.u_s_b = var0[0];
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_aas_b_h = new short[this.u_s_b][];
//#else
        this.u_aas_b_q = new short[this.u_s_b][];
//#endif
        int var1 = 1;

        for (int var2 = 0; var2 < this.u_s_b; var2++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_aas_b_h[var2] = new short[2];
            this.u_aas_b_h[var2][0] = var0[var1++];
            this.u_aas_b_h[var2][1] = var0[var1++];
//#else
            this.u_aas_b_q[var2] = new short[2];
            this.u_aas_b_q[var2][0] = var0[var1++];
            this.u_aas_b_q[var2][1] = var0[var1++];
//#endif
        }

        int var3 = var1;

        while (var3 < var0.length) {
            short var4 = var0[var3++];
            short var5;
            short[] var6;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            (var6 = new short[((var5 = var0[var3++]) << 1) + 2])[0] = this.u_aas_b_h[var4][0];
            var6[1] = this.u_aas_b_h[var4][1];
//#else
            (var6 = new short[((var5 = var0[var3++]) << 1) + 2])[0] = this.u_aas_b_q[var4][0];
            var6[1] = this.u_aas_b_q[var4][1];
//#endif

            for (int var7 = 0; var7 < var5; var7++) {
                var6[(var7 << 1) + 2] = var0[var3++];
                var6[(var7 << 1) + 3] = var0[var3++];
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_aas_b_h[var4] = var6;
//#else
            this.u_aas_b_q[var4] = var6;
//#endif
        }

        AnimatedSprite var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        (var8 = this).u_i_o_h = -var8.um_c_259(0, 0);
//#else
        (var8 = this).u_i_o_q = -var8.um_c_259(0, 0);
//#endif
        int var9 = var8.um_c_259(0, 1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var8.u_i_b_h = var8.u_i_o_h + var9;
//#else
        var8.u_i_b_q = var8.u_i_o_q + var9;
//#endif
        AnimatedSprite var10 = var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var8.u_i_m_h = var10.um_c_259(0, 2) - var10.um_c_259(0, 1);
//#else
        var8.u_i_m_q = var10.um_c_259(0, 2) - var10.um_c_259(0, 1);
//#endif
        AnimatedSprite var11 = var8;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var8.u_i_n_h = var11.um_b_226(var11.um_i_327(32), 0);
//#elif DEV_K850I_600KB
        var8.u_i_n_q = var11.um_b_226(var11.um_i_328(32), 0);
//#else
        var8.u_i_n_q = var11.um_b_226(var11.um_i_326(32), 0);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private int um_i_327(int var0) {
        if (this.u_aas_b_h == null) {
//#elif DEV_K850I_600KB
    private int um_i_328(int var0) {
        if (this.u_aas_b_q == null) {
//#else
    private int um_i_326(int var0) {
        if (this.u_aas_b_q == null) {
//#endif
            return 0;
        }

        int var1 = var0 % this.u_s_b;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_aas_b_h[var1][0] == var0) {
            return this.u_aas_b_h[var1][1];
//#else
        if (this.u_aas_b_q[var1][0] == var0) {
            return this.u_aas_b_q[var1][1];
//#endif
        }

        int var2 = 2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var3 = this.u_aas_b_h[var1].length;
//#else
        int var3 = this.u_aas_b_q[var1].length;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        while (var2 < var3 && this.u_aas_b_h[var1][var2] != var0) {
//#else
        while (var2 < var3 && this.u_aas_b_q[var1][var2] != var0) {
//#endif
            var2 += 2;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        return var2 >= var3 ? 1 : this.u_aas_b_h[var1][var2 + 1];
//#else
        return var2 >= var3 ? 1 : this.u_aas_b_q[var1][var2 + 1];
//#endif
    }

    final int um_b_218() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_i_m_h;
//#else
        return this.u_i_m_q;
//#endif
    }

    final int um_c_251() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_i_b_h;
//#else
        return this.u_i_b_q;
//#endif
    }

    final int um_d_272() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_i_b_h;
//#else
        return this.u_i_b_q;
//#endif
    }

    final void um_c_252() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_i_b_h = -this.um_c_259(0, 0) + this.um_c_259(0, 1);
//#else
        this.u_i_b_q = -this.um_c_259(0, 0) + this.um_c_259(0, 1);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final short[] um_a_155(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (u_as_e_h == null) {
            u_as_e_h = new short[100];
//#else
    final short[] um_a_159(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (u_as_e_q == null) {
            u_as_e_q = new short[100];
//#endif
        }

        var2 = var0.length();
        short var3 = 0;
        int var4 = 1;
        int var5 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        boolean var6 = this.u_z_g_h;
//#else
        boolean var6 = this.u_z_g_q;
//#endif
        boolean var7 = false;
        short var8 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        boolean var9 = this.u_z_g_h;
//#else
        boolean var9 = this.u_z_g_q;
//#endif

        for (int var10 = 0; var10 < var2; var10++) {
            int var11;
            if ((var11 = var0.charAt(var10)) == 32) {
                if (var11 == 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var3 = (short)(var3 + this.u_i_n_h);
//#else
                    var3 = (short)(var3 + this.u_i_n_q);
//#endif
                }

                var5 = (short)var10;
                var6 = var9;
                var7 = true;
                var8 = 0;
                if (var3 > var1) {
                    var7 = false;

                    for (int var12 = var5; var12 >= 0 && var0.charAt(var12) == ' '; var12--) {
                        if (var0.charAt(var12) == ' ') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var3 = (short)(var3 - this.u_i_n_h);
//#else
                            var3 = (short)(var3 - this.u_i_n_q);
//#endif
                        }
                    }

                    while (var5 < var2 && var0.charAt(var5) == ' ') {
                        var5++;
                    }

                    var10 = --var5;
                    var9 = var6;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_e_h[var4++] = (short)(var5 + 1);
                    u_as_e_h[var4++] = (short)var3;
//#else
                    u_as_e_q[var4++] = (short)(var5 + 1);
                    u_as_e_q[var4++] = (short)var3;
//#endif
                    var3 = 0;
                }
            } else if (var11 == 92) {
                if (var0.charAt(++var10) == '^') {
                    var9 = !var9;
                }
            } else if (var11 == 10) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_as_e_h[var4++] = (short)var10;
                u_as_e_h[var4++] = var3;
//#else
                u_as_e_q[var4++] = (short)var10;
                u_as_e_q[var4++] = var3;
//#endif
                var3 = 0;
                var8 = 0;
            } else {
                if (var11 < 32) {
                    if (var11 == 1) {
                        var10++;
                        continue;
                    }

                    if (var11 != 2) {
                        continue;
                    }

                    var11 = var0.charAt(++var10);
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var11 = this.um_i_327(var11);
//#elif DEV_K850I_600KB
                    var11 = this.um_i_328(var11);
//#else
                    var11 = this.um_i_326(var11);
//#endif
                }

                if (var11 > this.um_a_65()) {
                    var11 = 0;
                }

                var11 = var11;
                var11 = (char)(this.um_b_226(var11, 0));
                if (var9) {
                    var11++;
                }

                var8 = (short)(var8 + var11);
                if ((var3 = (short)(var3 + var11)) > var1 && var7) {
                    var7 = false;

                    for (int var13 = var5; var13 >= 0 && var0.charAt(var13) == ' '; var13--) {
                        if (var0.charAt(var13) == ' ') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var3 = (short)(var3 - this.u_i_n_h);
//#else
                            var3 = (short)(var3 - this.u_i_n_q);
//#endif
                        }
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_as_e_h[var4++] = (short)(var5 + 1);
                    u_as_e_h[var4++] = (short)(var3 - var8);
//#else
                    u_as_e_q[var4++] = (short)(var5 + 1);
                    u_as_e_q[var4++] = (short)(var3 - var8);
//#endif
                    var3 = 0;
                    var10 = var5;
                    var9 = var6;
                }
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_as_e_h[var4++] = (short)var2;
        u_as_e_h[var4++] = var3;
        u_as_e_h[0] = (short)(var4 / 2);
        return u_as_e_h;
//#else
        u_as_e_q[var4++] = (short)var2;
        u_as_e_q[var4++] = var3;
        u_as_e_q[0] = (short)(var4 / 2);
        return u_as_e_q;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final String um_a_149(String var0, int var1) {
//#else
    final String um_a_153(String var0, int var1) {
//#endif
        String var2 = "";
        short var3 = 0;
        String var4 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        short[] var5 = this.um_a_155(var4, 218, false);
//#else
        short[] var5 = this.um_a_159(var4, 218, false);
//#endif

        for (int var6 = 0; var6 < var5[0]; var6++) {
            if (var3 != 0 && (var3 >= var0.length() || var0.charAt(var3) != '\n')) {
                var2 = var2 + "\n";
            }

            var2 = var2 + var0.substring(var3, var5[(var6 << 1) + 1]);
            var3 = var5[(var6 << 1) + 1];
        }

        return var2;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final void um_a_169(Graphics var0, String var1, short[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
//#else
    final void um_a_173(Graphics var0, String var1, short[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
//#endif
        short var9 = var2[0];
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var8 = this.u_i_b_h;
//#else
        var8 = this.u_i_b_q;
//#endif
        short var10 = var9;
        if (var10 + 0 > var10) {
            var10 = var10;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        var8 = this.u_i_m_h + var8;
//#else
        var8 = this.u_i_m_q + var8;
//#endif
        if ((var7 & 32) != 0) {
            var4 -= var8 * (var10 - 1);
        } else if ((var7 & 2) != 0) {
            var4 -= var8 * (var10 - 1) >> 1;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_k_h = this.u_i_z_h;
//#else
        u_i_k_q = this.u_i_z_q;
//#endif
        int var11 = 0;

        for (int var12 = 0; var12 < var9 && var11 <= var10 - 1; var11++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_q_h = var12 > 0 ? var2[(var12 - 1 << 1) + 1] : 0;
            u_i_r_h = var2[(var12 << 1) + 1];
            if (u_i_q_h < var1.length() && var1.charAt(u_i_q_h) == '\n') {
                u_i_q_h++;
//#else
            u_i_q_q = var12 > 0 ? var2[(var12 - 1 << 1) + 1] : 0;
            u_i_r_q = var2[(var12 << 1) + 1];
            if (u_i_q_q < var1.length() && var1.charAt(u_i_q_q) == '\n') {
                u_i_q_q++;
//#endif
            }

            int var13 = var3;
            int var14 = var4 + var11 * var8;
            if ((var7 & 43) != 0) {
                if ((var7 & 8) != 0) {
                    var13 = var3 - var2[var12 + 1 << 1];
                } else if ((var7 & 1) != 0) {
                    var13 = var3 - (var2[var12 + 1 << 1] >> 1);
                }

                if ((var7 & 32) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var14 -= this.u_i_b_h;
//#else
                    var14 -= this.u_i_b_q;
//#endif
                } else if ((var7 & 2) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var14 -= this.u_i_b_h >> 1;
//#else
                    var14 -= this.u_i_b_q >> 1;
//#endif
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.um_a_168(var0, var1, var13, var14, 0, false);
//#else
            this.um_a_172(var0, var1, var13, var14, 0, false);
//#endif
            var12++;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_q_h = -1;
        u_i_r_h = -1;
        u_i_s_h = -1;
        this.u_i_z_h = u_i_k_h;
//#else
        u_i_q_q = -1;
        u_i_r_q = -1;
        u_i_s_q = -1;
        this.u_i_z_q = u_i_k_q;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final void um_a_160(String var0, char[] var1) {
//#else
    final void um_a_164(String var0, char[] var1) {
//#endif
        if (var0 != null || var1 != null) {
            textWidth = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_l_h = this.u_i_b_h;
//#else
            u_i_l_q = this.u_i_b_q;
//#endif
            int var2 = 0;
            boolean var3 = var0 != null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var4 = u_i_q_h >= 0 ? u_i_q_h : 0;
//#else
            int var4 = u_i_q_q >= 0 ? u_i_q_q : 0;
//#endif
            int var5;
            if (var3) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var5 = u_i_r_h >= 0 ? u_i_r_h : var0.length();
//#else
                var5 = u_i_r_q >= 0 ? u_i_r_q : var0.length();
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var5 = u_i_r_h >= 0 ? u_i_r_h : var1.length;
//#else
                var5 = u_i_r_q >= 0 ? u_i_r_q : var1.length;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            boolean var6 = this.u_z_g_h;
//#else
            boolean var6 = this.u_z_g_q;
//#endif

            for (int var7 = var4; var7 < var5; var7++) {
                int var8;
                if ((var8 = var3 ? var0.charAt(var7) : var1[var7]) == 92) {
                    var7++;
                    if ((var3 ? var0.charAt(var7) : var1[var7]) == '^') {
                        var6 = !var6;
                    }
                } else {
                    int var9;
                    if (var8 > 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var9 = this.um_i_327(var8);
//#elif DEV_K850I_600KB
                        var9 = this.um_i_328(var8);
//#else
                        var9 = this.um_i_326(var8);
//#endif
                    } else {
                        if (var8 == 32) {
                            if (var8 == 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var2 += this.u_i_n_h;
//#else
                                var2 += this.u_i_n_q;
//#endif
                            }
                            continue;
                        }

                        if (var8 == 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var2 += this.u_i_n_h;
//#else
                            var2 += this.u_i_n_q;
//#endif
                            continue;
                        }

                        if (var8 == 10) {
                            if (var2 > textWidth) {
                                textWidth = var2;
                            }

                            var2 = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_i_l_h = u_i_l_h + this.u_i_m_h + this.u_i_b_h;
//#else
                            u_i_l_q = u_i_l_q + this.u_i_m_q + this.u_i_b_q;
//#endif
                            continue;
                        }

                        if (var8 == 1) {
                            var7++;
                            continue;
                        }

                        if (var8 != 2) {
                            continue;
                        }

                        var7++;
                        var9 = var3 ? var0.charAt(var7) : var1[var7];
                    }

                    var8 = var9;
                    var2 = var8;
                    var2 += this.um_b_226(var2, 0);
                    if (var6) {
                        var2++;
                    }
                }
            }

            if (var2 > textWidth) {
                textWidth = var2;
            }

            if (textWidth > 0) {
                textWidth = textWidth;
            }
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    final void um_a_168(Graphics var0, String var1, int var2, int var3, int var4, boolean var5) {
//#else
    final void um_a_172(Graphics var0, String var1, int var2, int var3, int var4, boolean var5) {
//#endif
        var5 = var5;
        var4 = var4;
        var3 = var3;
        var2 = var2;
        Object var6 = null;
        var1 = var1;
        var0 = var0;
        if (var1 != null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 += this.u_i_o_h;
//#else
            var3 += this.u_i_o_q;
//#endif
            boolean var7 = var1 != null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.um_a_160(var1, null);
//#else
            this.um_a_164(var1, null);
//#endif
            if ((var4 & 43) != 0) {
                if ((var4 & 8) != 0) {
                    var2 -= textWidth;
                } else if ((var4 & 1) != 0) {
                    var2 -= textWidth >> 1;
                }

                if ((var4 & 32) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var3 -= u_i_l_h;
//#else
                    var3 -= u_i_l_q;
//#endif
                } else if ((var4 & 2) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    var3 -= u_i_l_h >> 1;
//#else
                    var3 -= u_i_l_q >> 1;
//#endif
                }
            }

            var4 = var2;
            var3 = var3;
            if (var5) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_k_h = this.u_i_z_h;
//#else
                u_i_k_q = this.u_i_z_q;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            int var8 = u_i_q_h >= 0 ? u_i_q_h : 0;
//#else
            int var8 = u_i_q_q >= 0 ? u_i_q_q : 0;
//#endif
            int var9;
            if (var7) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var9 = u_i_r_h >= 0 ? u_i_r_h : var1.length();
//#else
                var9 = u_i_r_q >= 0 ? u_i_r_q : var1.length();
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var9 = u_i_r_h >= 0 ? u_i_r_h : ((Object[])null).length;
//#else
                var9 = u_i_r_q >= 0 ? u_i_r_q : ((Object[])null).length;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_s_h >= 0 && var9 > u_i_s_h) {
                var9 = u_i_s_h;
//#else
            if (u_i_s_q >= 0 && var9 > u_i_s_q) {
                var9 = u_i_s_q;
//#endif
            }

            for (int var10 = var8; var10 < var9; var10++) {
                int var11;
                if ((var11 = var7 ? var1.charAt(var10) : (char) 0) == 92) {
                    var10++;
                    char var12;
                    if ((var12 = var7 ? var1.charAt(var10) : (char) 0) == '_') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.u_z_f_h = !this.u_z_f_h;
//#else
                        this.u_z_f_q = !this.u_z_f_q;
//#endif
                    } else if (var12 == '^') {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.u_z_g_h = !this.u_z_g_h;
//#else
                        this.u_z_g_q = !this.u_z_g_q;
//#endif
                    } else {
                        var11 = var12 & 255;
                        this.um_a_74(var11 - 48);
                    }
                } else {
                    int var13;
                    if (var11 > 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        var13 = this.um_i_327(var11);
//#elif DEV_K850I_600KB
                        var13 = this.um_i_328(var11);
//#else
                        var13 = this.um_i_326(var11);
//#endif
                    } else {
                        if (var11 == 32) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            if (this.u_z_f_h) {
                                int var14 = this.um_i_327(95);
//#elif DEV_K850I_600KB
                            if (this.u_z_f_q) {
                                int var14 = this.um_i_328(95);
//#else
                            if (this.u_z_f_q) {
                                int var14 = this.um_i_326(95);
//#endif
                                int var15 = var14;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                var8 = var4 + (this.u_i_n_h - this.um_b_226(var15, 0) >> 1);
//#else
                                var8 = var4 + (this.u_i_n_q - this.um_b_226(var15, 0) >> 1);
//#endif
                                int var16 = var3;
                                var15 = var8;
                                var11 = (char)(var14);
                                Graphics var17 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                this.um_a_165(var17, var11, var15, var16, 0, 0, 0);
//#else
                                this.um_a_169(var17, var11, var15, var16, 0, 0, 0);
//#endif
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var4 += this.u_i_n_h;
//#else
                            var4 += this.u_i_n_q;
//#endif
                            continue;
                        }

                        if (var11 == 10) {
                            var4 = var2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var3 += this.u_i_m_h + this.u_i_b_h;
//#else
                            var3 += this.u_i_m_q + this.u_i_b_q;
//#endif
                            continue;
                        }

                        if (var11 == 1) {
                            var10++;
                            char var18;
                            if ((var18 = var7 ? var1.charAt(var10) : (char) 0) < this.paletteCount) {
                                this.um_a_74(var18);
                            }

                            if (var18 == 255) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                this.u_i_z_h = u_i_k_h;
//#else
                                this.u_i_z_q = u_i_k_q;
//#endif
                            }
                            continue;
                        }

                        if (var11 != 2) {
                            continue;
                        }

                        var10++;
                        var13 = var7 ? var1.charAt(var10) : (char) 0;
                    }

                    var11 = (char)(var13);
                    int var19 = var3;
                    int var20 = var4;
                    int var21 = var11;
                    Graphics var22 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.um_a_165(var22, var21, var20, var19, 0, 0, 0);
                    if (this.u_z_f_h) {
                        int var23 = this.um_i_327(95);
//#elif DEV_K850I_600KB
                    this.um_a_169(var22, var21, var20, var19, 0, 0, 0);
                    if (this.u_z_f_q) {
                        int var23 = this.um_i_328(95);
//#else
                    this.um_a_169(var22, var21, var20, var19, 0, 0, 0);
                    if (this.u_z_f_q) {
                        int var23 = this.um_i_326(95);
//#endif
                        var21 = var11;
                        int var24 = this.um_b_226(var21, 0);
                        var21 = var23;
                        var8 = var4 + (var24 - this.um_b_226(var21, 0) >> 1);
                        var19 = var3;
                        var20 = var8;
                        var21 = var23;
                        var22 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.um_a_165(var22, var21, var20, var19, 0, 0, 0);
//#else
                        this.um_a_169(var22, var21, var20, var19, 0, 0, 0);
//#endif
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (this.u_z_g_h) {
//#else
                    if (this.u_z_g_q) {
//#endif
                        var4++;
                        var19 = var3;
                        var20 = var4;
                        var21 = var11;
                        var22 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.um_a_165(var22, var21, var20, var19, 0, 0, 0);
//#else
                        this.um_a_169(var22, var21, var20, var19, 0, 0, 0);
//#endif
                    }

                    var21 = var11;
                    var4 += this.um_b_226(var21, 0);
                }
            }

            if (var5) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_z_h = u_i_k_h;
//#else
                this.u_i_z_q = u_i_k_q;
//#endif
            }
        }
    }

    final void um_a_74(int var0) {
        if (var0 < this.paletteCount && var0 >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_i_z_h = var0;
//#else
            this.u_i_z_q = var0;
//#endif
        }
    }

    final int um_e_291() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_i_z_h;
//#else
        return this.u_i_z_q;
//#endif
    }

    static int[] um_a_128(int var0, int[] var1) {
        int[] var2 = new int[var1.length];
        return um_a_130(4, var1, var2);
    }

    final int[] um_a_129(int var0, int[] var1, int var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return um_a_130(4, var1, (int[])this.um_a_70(1));
//#else
        return um_a_130(4, var1, (int[])this.um_a_71(1));
//#endif
    }

    private static int[] um_a_130(int var0, int[] var1, int[] var2) {
        if (var0 < 0) {
            return var1;
        }

        if (var0 == 0) {
            return null;
        }

        if (var0 == 4) {
            for (int var3 = 0; var3 < var1.length; var3++) {
                int var4 = var1[var3] >> 16 & 0xFF;
                int var5 = var1[var3] >> 8 & 0xFF;
                int var6 = var1[var3] & 0xFF;
                var4 = (var4 + var5 + var6) / 3 & 0xFF;
                var2[var3] = var1[var3] & 0xFF000000 | var4 << 16 | var4 << 8 | var4;
            }
        }

        return var2;
    }

    final void um_a_80(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var2 = ((this.u_z_i) ? 1 : 0);
        boolean var3 = this.u_z_h;
//#else
        int var2 = ((this.u_z_i_q) ? 1 : 0);
        boolean var3 = this.u_z_h_q;
//#endif
        var1 = var1;
        byte var4 = 0;
        AnimatedSprite var5 = this;
        int var6 = this.palettes[var4].length;
        if (((var2) != 0)) {
            for (int var7 = var6 - 1; var7 >= 0; var7--) {
                var2 = ((var5.palettes[var4][var7] >>> 24) * var1 >> 8 & 0xFF) << 24;
                var5.palettes[var4][var7] = var2 | var5.palettes[var4][var7] & 16777215;
            }
        } else if (var3) {
            var1 = (var1 & 0xFF) << 24;

            for (int var8 = var6 - 1; var8 >= 0; var8--) {
                if ((var5.palettes[var4][var8] & 16777215) != 16711935 && var5.palettes[var4][var8] >> 24 != 0) {
                    var5.palettes[var4][var8] = var1 | var5.palettes[var4][var8] & 16777215;
                }
            }
        } else {
            var1 = (var1 & 0xFF) << 24;

            for (int var9 = var6 - 1; var9 >= 0; var9--) {
                var5.palettes[var4][var9] = var1 | var5.palettes[var4][var9] & 16777215;
            }
        }
    }

    final void um_b_227(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_z_h = true;
        this.u_z_i = true;
//#else
        this.u_z_h_q = true;
        this.u_z_i_q = true;
//#endif

        for (int var2 = 0; var2 < this.palettes[0].length; var2++) {
            if ((this.palettes[0][var2] & 16777215) != 16711935 && this.palettes[0][var2] >> 24 != 0) {
                this.palettes[0][var2] = this.palettes[0][var2] & 16777215;
                this.palettes[0][var2] = this.palettes[0][var2] | (this.palettes[1][var2] & 0xFF0000) << 8;
            }
        }
    }

    final boolean um_a_84(int var0, int var1, int var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        int var3 = ((this.u_z_i) ? 1 : 0);
        int var4 = ((this.u_z_h) ? 1 : 0);
//#else
        int var3 = ((this.u_z_i_q) ? 1 : 0);
        int var4 = ((this.u_z_h_q) ? 1 : 0);
//#endif
        byte var5 = 127;
        byte var6 = 1;
        byte var7 = 0;
        boolean var8 = false;
        int[] var9 = this.palettes[var7];
        int[] var10 = this.palettes[var6];
        if (((var3) != 0)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = this.u_i_y_h;
//#else
            var3 = this.u_i_y_q;
//#endif

            while (--var3 >= 0) {
                if ((var9[var3] & 16777215) == 16711935) {
                    var8 = true;
                    var10[var3] = 16711935;
                } else {
                    if ((var4 = (var9[var3] >> 24 & 0xFF) * var5 >> 8) != 255) {
                        var8 = true;
                    }

                    var10[var3] = var4 << 24 | var9[var3] & 16777215;
                }
            }
        } else if (((var4) != 0)) {
            var4 = var5 << 24;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = this.u_i_y_h;
//#else
            var3 = this.u_i_y_q;
//#endif

            while (--var3 >= 0) {
                if ((var9[var3] & 16777215) == 16711935) {
                    var8 = true;
                    var10[var3] = 16711935;
                } else {
                    var10[var3] = var4 | var9[var3] & 16777215;
                }
            }
        } else {
            var4 = var5 << 24;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var3 = this.u_i_y_h;
//#else
            var3 = this.u_i_y_q;
//#endif

            while (--var3 >= 0) {
                var10[var3] = var4 | var9[var3] & 16777215;
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        return var8 || this.u_z_h;
//#else
        return var8 || this.u_z_h_q;
//#endif
    }

    private static int um_a_195(byte[] var0, int var1, short[] var2, int var3, int var4, boolean var5) {
        for (int var6 = 0; var6 < var4; var6++) {
            var2[var6] = (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
        }

        return var1;
    }

    static final int[] um_a_201(int[] var0, int var1, int var2, int var3) {
        if ((var3 & 7) == 0) {
            return var0;
        }

        int[] var4 = um_a_197(var0);
        int var5 = 0;
        int var6 = 0;
        switch (var3 & 7) {
            case 1:
                var5 = var1 * var2;
                var6 = var1 * (var2 - 1);

                for (int var7 = var2; --var7 >= 0; var6 -= var1 << 1) {
                    for (int var8 = var1; --var8 >= 0; var4[var5] = var0[var6++]) {
                        var5--;
                    }
                }
                break;
            case 2:
                var5 = (var2 - 1) * var1;

                for (int var9 = var2; --var9 >= 0; var6 += var1) {
                    System.arraycopy(var0, var6, var4, var5, var1);
                    var5 -= var1;
                }
                break;
            case 3:
                var6 = var1 * var2 - 1;

                while (var6 >= 0) {
                    var4[var5++] = var0[var6--];
                }
                break;
            case 4:
                var5 = var1 * var2;
                int var10 = var2;

                while (--var10 >= 0) {
                    var6 = var10;

                    for (int var11 = var1; --var11 >= 0; var6 += var2) {
                        var4[--var5] = var0[var6];
                    }
                }
                break;
            case 5:
                var5 = var1 * var2;
                int var12 = var2;

                while (--var12 >= 0) {
                    var6 = var2 - 1 - var12;

                    for (int var13 = var1; --var13 >= 0; var6 += var2) {
                        var4[--var5] = var0[var6];
                    }
                }
                break;
            case 6:
                int var14 = (var5 = var1 * var2) - 1;
                int var15 = var2;

                while (--var15 >= 0) {
                    var6 = var14--;

                    for (int var16 = var1; --var16 >= 0; var6 -= var2) {
                        var4[--var5] = var0[var6];
                    }
                }
                break;
            case 7:
                int var17 = (var5 = var1 * var2) - var2;
                int var18 = var2;

                while (--var18 >= 0) {
                    var6 = var17++;

                    for (int var19 = var1; --var19 >= 0; var6 -= var2) {
                        var4[--var5] = var0[var6];
                    }
                }
        }

        return var4;
    }

    AnimatedSprite() {
    }

    static {
        byte[] var0 = new byte[]{73, 69, 78, 68};
        var0 = new byte[]{8, 6, 0, 0, 0};
    }
}
