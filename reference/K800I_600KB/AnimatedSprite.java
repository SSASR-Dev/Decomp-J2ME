import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class AnimatedSprite {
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
    static int textWidth;
    private static int u_i_l_q;
    int u_i_b_q;
    private int u_i_m_q;
    private int u_i_n_q;
    private int u_i_o_q;
    private boolean u_z_f_q = false;
    private boolean u_z_g_q = false;
    private byte[] u_ab_q_q = null;
    private short[][] u_aas_b_q;
    private short u_s_b;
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
    private byte[] u_ab_v;
    private short[] u_as_j_q;
    private short[] u_as_k_q;
    private byte[] u_ab_w;
    byte[] u_ab_d_q;
    byte[] u_ab_e_q;
    short[] u_as_b_q;
    short[] u_as_c_q;
    private byte[] u_ab_x;
    short[] u_as_d_q;
    private byte[] u_ab_y;
    private byte[] u_ab_z;
    private byte[] u_ab_A;
    private short[] u_as_l_q;
    private short[] u_as_m_q;
    byte[] u_ab_f;
    byte[] u_ab_g_q;
    int[] u_ai_b_q;
    private int u_i_x_q;
    short[][] u_aas_a_q;
    int[][] palettes;
    private byte[] u_ab_B;
    int paletteCount;
    private int u_i_y_q;
    private int u_i_z_q;
    private boolean u_z_h_q;
    private boolean u_z_i_q;
    short u_s_a;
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

    final void um_a_66() {
        this.u_ab_r_q = null;
        this.u_ab_s_q = null;
        this.u_ab_a_q = null;
        this.u_ab_b_q = null;
        this.u_ab_d_q = null;
        this.u_ab_c_q = null;
        this.u_ab_z = null;
        this.u_ab_x = null;
        this.u_as_a_q = null;
        this.u_ab_t_q = null;
        this.u_as_h_q = null;
        this.u_ab_u_q = null;
        this.u_as_i_q = null;
        this.u_ab_v = null;
        this.u_as_j_q = null;
        this.u_as_k_q = null;
        this.u_ab_w = null;
        this.u_as_d_q = null;
        this.u_ab_y = null;
        if (this.palettes != null) {
            for (int var0 = 0; var0 < this.palettes.length; var0++) {
                this.palettes[var0] = null;
            }

            this.palettes = null;
        }

        AnimatedSprite var1 = this;
        if (this.u_aaimage_a_q != null) {
            for (int var2 = 0; var2 < var1.u_aaimage_a_q.length; var2++) {
                var1.u_aaimage_a_q[var2] = null;
            }

            var1.u_aaimage_a_q = null;
        }

        this.u_aimage_a_q = null;
        this.u_ai_h_q = null;
        this.u_ai_i_q = null;
        this.u_ai_j_q = null;
        this.u_ai_k_q = null;
        this.u_ai_l_q = null;
    }

    final void um_a_189(byte[] bytes, int var1) {
        Object obj = null;
        boolean var3 = true;
        int var4 = 16777215;
        var1 = 0;
        bytes = bytes;
        if (bytes != null) {
            try {
                if (u_z_j_q) {
                    System.gc();
                }

                var1++;
                int var5 = ++var1;
                var1++;
                this.u_i_x_q = (bytes[var5] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
                byte[] bytes2 = bytes;
                int var7 = var1;
                AnimatedSprite var8 = this;
                this.u_i_w_q = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                if (var8.u_i_w_q > 0) {
                    var8.u_ab_a_q = new byte[var8.u_i_w_q];
                    var8.u_ab_b_q = new byte[var8.u_i_w_q];
                    int var9 = 0;
                    int var10 = 0;
                    short[][] shorts = null;
                    var8.u_ab_h_q = new byte[var8.u_i_w_q];
                    var8.u_ai_p_q = new int[var8.u_i_w_q];
                    boolean var12 = false;
                    boolean var13 = false;

                    for (int var14 = 0; var14 < var8.u_i_w_q; var14++) {
                        boolean var15 = false;
                        boolean var16 = false;
                        if ((bytes2[var7] & 255) == 0) {
                            var7++;
                            var8.u_ab_h_q[var14] = 0;
                            var12 = false;
                            var13 = true;
                        } else if ((bytes2[var7] & 255) == 255) {
                            var7++;
                            var8.u_ab_h_q[var14] = 1;
                            var12 = true;
                            var13 = true;
                        } else if ((bytes2[var7] & 255) == 254) {
                            var7++;
                            var8.u_ab_h_q[var14] = 2;
                            var12 = true;
                            var13 = true;
                        } else if ((bytes2[var7] & 255) == 253) {
                            var7++;
                            var8.u_ab_h_q[var14] = 5;
                            var12 = false;
                            var13 = true;
                        } else if ((bytes2[var7] & 255) == 252) {
                            var7++;
                            var8.u_ab_h_q[var14] = 3;
                            var12 = true;
                            var13 = true;
                            var15 = true;
                        } else if ((bytes2[var7] & 255) == 251) {
                            var7++;
                            var8.u_ab_h_q[var14] = 4;
                            var12 = true;
                            var13 = true;
                            var15 = true;
                        } else if ((bytes2[var7] & 255) == 250) {
                            var7++;
                            var8.u_ab_h_q[var14] = 6;
                            var12 = true;
                            var13 = false;
                            var16 = true;
                        } else if ((bytes2[var7] & 255) == 249) {
                            var7++;
                            var8.u_ab_h_q[var14] = 7;
                            var12 = true;
                            var13 = false;
                            var16 = true;
                        }

                        if (var12) {
                            var8.u_ai_p_q[var14] = (bytes2[var7++] & 255)
                                + ((bytes2[var7++] & 255) << 8)
                                + ((bytes2[var7++] & 255) << 16)
                                + ((bytes2[var7++] & 255) << 24);
                        }

                        if (var13) {
                            var8.u_ab_a_q[var14] = bytes2[var7++];
                            var8.u_ab_b_q[var14] = bytes2[var7++];
                        }

                        if (var15) {
                            if (shorts == null) {
                                shorts = new short[var8.u_i_w_q][];
                            }

                            short[] shorts2;
                            (shorts2 = new short[2])[0] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts2[1] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts[var14] = shorts2;
                            var9++;
                            var10 += 2;
                        }

                        if (var16) {
                            if (shorts == null) {
                                shorts = new short[var8.u_i_w_q][];
                            }

                            short[] shorts3;
                            (shorts3 = new short[4])[0] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts3[1] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts3[2] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts3[3] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            shorts[var14] = shorts3;
                            var9++;
                            var10 += 4;
                        }
                    }

                    if (var9 > 0) {
                        var8.u_as_f_q = new short[var10];
                        var8.u_as_g_q = new short[var9 << 1];
                        int var19 = 0;
                        int var20 = 0;

                        for (short var21 = 0; var21 < var8.u_i_w_q; var21++) {
                            byte var22;
                            if (var8.u_ab_h_q[var21] == 3 || var8.u_ab_h_q[var21] == 4) {
                                var22 = 2;
                            } else if (var8.u_ab_h_q[var21] != 6 && var8.u_ab_h_q[var21] != 7) {
                                var22 = -1;
                            } else {
                                var22 = 4;
                            }

                            if (var22 > 0) {
                                var8.u_as_g_q[var19 << 1] = var21;
                                var8.u_as_g_q[(var19 << 1) + 1] = (short)(var20);

                                for (int var23 = 0; var23 < var22; var23++) {
                                    var8.u_as_f_q[var20] = shorts[var21][var23];
                                    var20++;
                                }

                                shorts[var21] = null;
                                var19++;
                            }
                        }
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var24 = this;
                short var25;
                if ((var25 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var24.u_ab_d_q = new byte[var25];
                    var24.u_as_b_q = new short[var25];
                    var24.u_as_c_q = new short[var25];
                    var24.u_ab_e_q = new byte[var25];

                    for (int var26 = 0; var26 < var25; var26++) {
                        var24.u_ab_d_q[var26] = bytes2[var7++];
                        var24.u_as_b_q[var26] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        var24.u_as_c_q[var26] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        var24.u_ab_e_q[var26] = bytes2[var7++];
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var27 = this;
                if ((this.u_i_x_q & 32768) != 0) {
                    var25 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                    if ((var27.u_i_x_q & 1024) == 0) {
                        var27.u_ab_v = new byte[var25 << 2];
                        System.arraycopy(bytes2, var7, var27.u_ab_v, 0, var25 << 2);
                        var7 += var25 << 2;
                    } else {
                        var27.u_as_j_q = new short[var25 << 2];
                        var7 = um_a_195(bytes2, var7, var27.u_as_j_q, 0, var25 << 2, false);
                    }
                }

                if ((var25 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var27.u_ab_c_q = new byte[var25];
                    var27.u_as_a_q = new short[var25];
                    if ((var27.u_i_x_q & 32768) != 0) {
                        var27.u_as_k_q = new short[var25 + 1];
                    }

                    short var28 = 0;

                    for (int var29 = 0; var29 < var25; var29++) {
                        var27.u_ab_c_q[var29] = bytes2[var7++];
                        var27.u_as_a_q[var29] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        if ((var27.u_i_x_q & 32768) != 0 && (var27.u_i_x_q & 32768) != 0) {
                            var27.u_as_k_q[var29] = var28;
                            var28 = (short)(var28 + bytes2[var7++]);
                        }
                    }

                    if ((var27.u_i_x_q & 32768) != 0) {
                        var27.u_as_k_q[var27.u_as_k_q.length - 1] = var28;
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var30 = this;
                if ((var25 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var30.u_ab_z = new byte[var25];
                    var30.u_ab_A = new byte[var25];
                    var30.u_as_l_q = new short[var25];
                    var30.u_as_m_q = new short[var25];
                    var30.u_ab_f = new byte[var25];

                    for (int var31 = 0; var31 < var25; var31++) {
                        var30.u_ab_z[var31] = bytes2[var7++];
                        var30.u_ab_A[var31] = bytes2[var7++];
                        var30.u_as_l_q[var31] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        var30.u_as_m_q[var31] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        var30.u_ab_f[var31] = bytes2[var7++];
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var32 = this;
                if ((var25 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var32.u_ab_x = new byte[var25];
                    var32.u_as_d_q = new short[var25];

                    for (int var33 = 0; var33 < var25; var33++) {
                        var32.u_ab_x[var33] = bytes2[var7++];
                        var32.u_as_d_q[var33] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                    }
                }

                var1 = var7;
                if (this.u_i_w_q <= 0) {
                    if (u_z_j_q) {
                        System.gc();
                    }
                } else {
                    boolean var34 = true;
                    bytes2 = bytes;
                    var7 = var1;
                    AnimatedSprite var35 = this;
                    if (var7 < bytes2.length) {
                        short var36 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        var35.paletteCount = bytes2[var7++] & 255;
                        var35.u_i_y_q = bytes2[var7++] & 255;
                        if (var35.u_i_y_q == 0) {
                            var35.u_i_y_q = 256;
                        }

                        if (var35.palettes == null) {
                            var35.palettes = new int[16][];
                        }

                        for (int var37 = 0; var37 < var35.paletteCount; var37++) {
                            var35.palettes[var37] = new int[var35.u_i_y_q];
                            if (var36 == -30584) {
                                for (int var38 = 0; var38 < var35.u_i_y_q; var38++) {
                                    int var39;
                                    if ((
                                            (
                                                    var39 = (bytes2[var7++] & 255)
                                                        + ((bytes2[var7++] & 255) << 8)
                                                        + ((bytes2[var7++] & 255) << 16)
                                                        + ((bytes2[var7++] & 255) << 24)
                                                )
                                                & 0xFF000000
                                        )
                                        != -16777216) {
                                        var35.u_z_h_q = true;
                                        if ((var39 & 0xFF000000) != 0) {
                                            var35.u_z_i_q = true;
                                        }
                                    }

                                    var35.palettes[var37][var38] = var39;
                                }
                            } else if (var36 == 21781) {
                                for (int var40 = 0; var40 < var35.u_i_y_q; var40++) {
                                    short var41 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                    int var42 = -16777216;
                                    if ((var41 & '耀') != 32768) {
                                        var42 = 0;
                                        var35.u_z_h_q = true;
                                    }

                                    int var43;
                                    if ((var43 = var42 | (var41 & 31744) << 9 | (var41 & 992) << 6 | (var41 & 31) << 3) == 16253176) {
                                        var43 = 16711935;
                                    }

                                    var35.palettes[var37][var40] = var43;
                                }
                            }
                        }

                        var35.u_s_a = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        if (var35.u_s_a == 25840 || var35.u_s_a == -22976) {
                            int var44 = var35.u_i_y_q - 1;
                            var35.u_i_d_q = 1;

                            for (var35.u_i_e_q = 0; var44 != 0; var35.u_i_e_q++) {
                                var44 >>= 1;
                                var35.u_i_d_q <<= 1;
                            }

                            var35.u_i_d_q--;
                        }

                        if (var35.u_i_w_q > 0) {
                            var35.u_ai_b_q = new int[var35.u_i_w_q];
                            int var45 = 0;
                            int var46 = var7;

                            for (int var47 = 0; var47 < var35.u_i_w_q; var47++) {
                                int var48;
                                if ((var35.u_i_x_q & 128) != 0) {
                                    var48 = (bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8) + ((bytes2[var7++] & 255) << 16) + ((bytes2[var7++] & 255) << 24);
                                } else {
                                    var48 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                }

                                var35.u_ai_b_q[var47] = var45;
                                var45 += var48;
                                var7 += var48;
                            }

                            var7 = var46;
                            var35.u_ab_g_q = new byte[var45];

                            for (int var49 = 0; var49 < var35.u_i_w_q; var49++) {
                                int var50;
                                if ((var35.u_i_x_q & 128) != 0) {
                                    var50 = (bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8) + ((bytes2[var7++] & 255) << 16) + ((bytes2[var7++] & 255) << 24);
                                } else {
                                    var50 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                }

                                var4 = var49;
                                System.arraycopy(bytes2, var7, var35.u_ab_g_q, var35.u_ai_b_q[var4], var50);
                                var7 += var50;
                            }
                        }
                    }

                    if (u_z_j_q) {
                        System.gc();
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    final void um_a_182(boolean var0) {
        this.u_ab_B = null;
        this.u_aas_a_q = null;
        this.palettes = null;
        this.u_ab_g_q = null;
        this.u_ai_b_q = null;
        if (u_z_j_q) {
            System.gc();
        }
    }

    final int um_a_79(int var0, int var1) {
        return this.u_ab_A[this.u_as_d_q[var0] + var1] & 0xFF;
    }

    final int um_a_69(int var0) {
        return this.u_ab_x[var0] & 0xFF;
    }

    final int um_b_221(int var0) {
        return this.u_ab_a_q[var0] & 0xFF;
    }

    final int um_c_254(int var0) {
        return this.u_ab_b_q[var0] & 0xFF;
    }

    final int um_d_275(int var0) {
        return this.u_as_l_q[var0];
    }

    final int um_e_293(int var0) {
        return this.u_as_m_q[var0];
    }

    final int um_f_302(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[2] - u_ai_q_q[0];
    }

    final int um_g_310(int var0) {
        this.um_a_202(u_ai_q_q, var0, 0, 0, 0);
        return u_ai_q_q[3] - u_ai_q_q[1];
    }

    final int um_b_226(int var0, int var1) {
        var0 = this.u_as_a_q[var0] + var1;
        return this.u_as_b_q[var0];
    }

    final int um_c_259(int var0, int var1) {
        var0 = this.u_as_a_q[var0] + var1;
        return this.u_as_c_q[var0];
    }

    final int um_d_280(int var0, int var1) {
        var0 = this.u_as_d_q[var0] + var1;
        return this.u_ab_z[var0] & 0xFF;
    }

    final void um_a_202(int[] ints, int var1, int var2, int var3, int var4) {
        u_i_A_q = Integer.MAX_VALUE;
        u_i_B_q = Integer.MAX_VALUE;
        u_i_C_q = Integer.MIN_VALUE;
        u_i_D_q = Integer.MIN_VALUE;
        u_i_v_q = 1;
        this.um_a_169(null, var1, 0, 0, 0, 0, 0);
        u_i_v_q = 0;
        ints[0] = u_i_A_q;
        ints[1] = u_i_B_q;
        ints[2] = u_i_C_q;
        ints[3] = u_i_D_q;
    }

    final Object um_a_71(int var0) {
        return var0 >= 0 && var0 < this.paletteCount && this.palettes != null && var0 < this.palettes.length ? this.palettes[var0] : null;
    }

    final int um_a_65() {
        return this.u_ab_c_q == null ? 0 : this.u_ab_c_q.length;
    }

    private boolean um_a_75(int var0) {
        return this.u_ai_b_q == null ? false : this.u_ab_g_q != null;
    }

    final void um_a_113(int var0, int var1, int[] ints, int var3) {
        if (this.u_as_k_q != null && ints != null) {
            int var4 = this.u_as_k_q[var0];
            int var5;
            if ((var5 = (var5 = this.u_as_k_q[var0 + 1]) - var4) > 0 && var1 < var5) {
                var4 = var4 + var1 << 2;
                if ((this.u_i_x_q & 1024) == 0) {
                    if (this.u_ab_v != null) {
                        ints[0] = this.u_ab_v[var4];
                        ints[1] = this.u_ab_v[var4 + 1];
                        ints[2] = this.u_ab_v[var4 + 2] & 255;
                        ints[3] = this.u_ab_v[var4 + 3] & 255;
                    }

                    return;
                }

                if (this.u_as_j_q == null) {
                    return;
                }

                ints[0] = this.u_as_j_q[var4];
                ints[1] = this.u_as_j_q[var4 + 1];
                ints[2] = this.u_as_j_q[var4 + 2] & '\uffff';
                ints[3] = this.u_as_j_q[var4 + 3] & '\uffff';
            } else {
                ints[0] = 0;
                ints[1] = 0;
                ints[2] = 0;
                ints[3] = 0;
            }
        }
    }

    public static int[] um_a_197(int[] ints) {
        if (ints != null && ints == u_ai_a_q) {
            if (ints != null && ints == u_ai_g_q) {
                return null;
            }

            if (u_ai_g_q == null) {
                u_ai_g_q = new int[10000];
            }

            return u_ai_g_q;
        } else {
            if (u_ai_a_q == null) {
                u_ai_a_q = new int[67200];
            }

            return u_ai_a_q;
        }
    }

    final void um_a_127(int var0, int[] ints) {
        this.palettes[1] = ints;
    }

    final void um_a_170(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var1 = this.u_as_d_q[var1] + var2;
        var2 = this.u_ab_z[var1] & 255;
        if ((var5 & 1) != 0) {
            int var8 = var1;
            var6 = 0 + this.u_as_l_q[var8];
        } else {
            int var9 = var1;
            var6 = 0 - this.u_as_l_q[var9];
        }

        if ((var5 & 2) != 0) {
            int var10 = var1;
            var7 = 0 + this.u_as_m_q[var10];
        } else {
            int var11 = var1;
            var7 = 0 - this.u_as_m_q[var11];
        }

        this.um_a_169(g, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f[var1] & 15, var6, var7);
    }

    final void um_a_169(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = var1;
        int var8;
        if ((var8 = this.u_ab_c_q[var7] & 255) > 0) {
            for (int var9 = 0; var9 < var8; var9++) {
                int var10 = var4;
                int var11 = var3;
                int var12 = var2;
                int var13 = var9;
                int var14 = var1;
                Graphics g2 = g;
                AnimatedSprite var16 = this;
                var14 = this.u_as_a_q[var14] + var13;
                var13 = var16.u_ab_e_q[var14] & 255;
                int var17 = var16.u_ab_d_q[var14] & 255;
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
                    var21 = -(var16.u_as_b_q[var22] + var18);
                } else {
                    int var23 = var14;
                    var21 = var16.u_as_b_q[var23];
                }

                if ((var10 & 2) != 0) {
                    int var24 = var14;
                    var14 = -(var16.u_as_c_q[var24] + var19);
                } else {
                    int var25 = var14;
                    var14 = var16.u_as_c_q[var25];
                }

                var12 += var21;
                var11 += var14;
                int var26 = var13 & 15;
                int var27 = var11;
                var13 = var12;
                var14 = var17;
                Graphics g3 = g2;
                AnimatedSprite sprite = var16;
                var10 = var16.um_b_221(var14);
                var17 = sprite.um_c_254(var14);
                var21 = var10;
                var18 = var17;
                if ((var26 & 4) != 0) {
                    var10 = var17;
                    var17 = var21;
                }

                if (sprite.u_ab_h_q[var14] != 0 && g3 != null) {
                    g3.setColor(sprite.u_ai_p_q[var14]);
                    switch (sprite.u_ab_h_q[var14]) {
                        case 1:
                            GameEngine.um_d_285(var13, var27, --var10, --var17);
                            break;
                        case 2:
                            if ((sprite.u_ai_p_q[var14] & 0xFF000000) != -16777216 && (sprite.u_ai_p_q[var14] & 0xFF000000) != 0) {
                                GameEngine.um_e_294(sprite.u_ai_p_q[var14]);
                                GameEngine.fillRectTranslucent(g3, var13, var27, var10, var17);
                            } else {
                                GameEngine.um_c_270(g3, var13, var27, var10, var17);
                            }
                            break;
                        case 3:
                        case 4:
                            if ((var19 = sprite.um_h_318(var14)) != -1) {
                                int var30 = sprite.u_as_f_q[var19];
                                int var31 = sprite.u_as_f_q[var19 + 1];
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

                                if (sprite.u_ab_h_q[var14] == 3) {
                                    g3.drawArc(var13, var27, var10, var17, var30, var31);
                                } else {
                                    g3.fillArc(var13, var27, var10, var17, var30, var31);
                                }
                            }
                        case 5:
                        default:
                            break;
                        case 6:
                        case 7:
                            if ((var19 = sprite.um_h_318(var14)) != -1) {
                                short var32 = sprite.u_as_f_q[var19];
                                short var33 = sprite.u_as_f_q[var19 + 1];
                                short var34 = sprite.u_as_f_q[var19 + 2];
                                short var35 = sprite.u_as_f_q[var19 + 3];
                                if (sprite.u_ab_h_q[var14] == 6) {
                                    g3.drawLine(var13, var27, var13 + var32, var27 + var33);
                                    g3.drawLine(var13 + var32, var27 + var33, var13 + var34, var27 + var35);
                                    g3.drawLine(var13, var27, var13 + var34, var27 + var35);
                                } else {
                                    g3.fillTriangle(var13, var27, var13 + var32, var27 + var33, var13 + var34, var27 + var35);
                                }
                            }
                    }
                } else if (u_i_v_q == 1) {
                    if (var13 < u_i_A_q) {
                        u_i_A_q = var13;
                    }

                    if (var27 < u_i_B_q) {
                        u_i_B_q = var27;
                    }

                    if (var13 + var10 > u_i_C_q) {
                        u_i_C_q = var13 + var10;
                    }

                    if (var27 + var17 > u_i_D_q) {
                        u_i_D_q = var27 + var17;
                    }
                } else if (var10 > 0 && var17 > 0) {
                    if (GameEngine.um_a_167(g3)) {
                        var19 = GameEngine.um_a_165(g3);
                        int var36 = GameEngine.um_b_247(g3);
                        int var37 = GameEngine.um_c_268(g3);
                        int var38 = GameEngine.um_d_288(g3);
                        if (var13 + var10 < var19 || var27 + var17 < var36 || var13 >= var19 + var37 || var27 >= var36 + var38) {
                            continue;
                        }
                    }

                    int[] ints = null;
                    Image image = null;
                    if (sprite.u_aaimage_a_q != null && sprite.u_aaimage_a_q[sprite.u_i_z_q] != null) {
                        image = sprite.u_aaimage_a_q[sprite.u_i_z_q][var14];
                    }

                    if (sprite.u_aaai_a_q != null && sprite.u_aaai_a_q[sprite.u_i_z_q] != null) {
                        ints = sprite.u_aaai_a_q[sprite.u_i_z_q][var14];
                    }

                    boolean var41 = sprite.u_z_h_q;
                    if (image == null) {
                        int[] ints2 = ints;
                        if (ints == null) {
                            ints2 = sprite.um_a_77(var14);
                        }

                        if (ints2 != null) {
                            GameEngine.um_a_175(g3, ints2, 0, var21, var13, var27, var21, var18, var41, var41, var26);
                        }
                    } else {
                        var10 = image.getWidth();
                        var17 = image.getHeight();
                        int var43 = u_ai_c_q[var26 & 7];
                        boolean var44 = false;
                        boolean var45 = false;
                        Image image2 = image;
                        if (image2 != null) {
                            if (u_ai_c_q[var26 & 7] == 0) {
                                g3.drawImage(image, var13, var27, 0);
                            } else {
                                g3.drawRegion(image, 0, 0, var10, var17, u_ai_c_q[var26 & 7], var13, var27, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    final void um_a_86(int var0, int var1, int var2, int var3) {
        this.um_b_224(var0);
        if (this.u_i_w_q != 0) {
            if (var2 == -1) {
                var2 = this.u_i_w_q - 1;
            }

            var3 = this.u_i_z_q;
            this.u_i_z_q = var0;
            if (u_z_j_q) {
                System.gc();
            }

            for (int var4 = var1; var4 <= var2; var4++) {
                if (this.u_ab_h_q[var4] == 0) {
                    int var5 = this.um_b_221(var4);
                    int var6 = this.um_c_254(var4);
                    int[] ints;
                    if (var5 > 0 && var6 > 0 && (ints = this.um_a_77(var4)) != null) {
                        int var8 = var4;
                        int var9 = var0;
                        int var10 = var6;
                        int var11 = var5;
                        int[] ints2 = ints;
                        AnimatedSprite var13 = this;
                        int var14 = var11 * var10;
                        boolean var15 = false;

                        for (int var16 = 0; var16 < var14; var16++) {
                            if ((ints2[var16] & 0xFF000000) != -16777216) {
                                var15 = true;
                                break;
                            }
                        }

                        var13.u_aaimage_a_q[var9][var8] = GameEngine.um_a_204(ints2, var11, var10, var15);
                    }
                }
            }

            if (u_z_j_q) {
                System.gc();
            }

            this.u_i_z_q = var3;
            if (u_z_j_q) {
                System.gc();
            }
        }
    }

    private void um_b_224(int var0) {
        if (this.u_aaimage_a_q == null) {
            this.u_aaimage_a_q = new Image[this.paletteCount][];
        }

        if (this.u_aaimage_a_q[var0] == null) {
            this.u_aaimage_a_q[var0] = new Image[this.u_i_w_q];
        }
    }

    final void um_b_219() {
    }

    private int um_h_318(int var0) {
        if (this.u_as_g_q != null) {
            for (byte var1 = 0; var1 < this.u_as_g_q.length; var1 += 2) {
                if (this.u_as_g_q[var1] == var0) {
                    return this.u_as_g_q[var1 + 1];
                }
            }
        }

        return -1;
    }

    private int[] um_a_77(int var0) {
        if (this.um_a_75(var0)) {
            int var1 = var0;
            if (this.um_a_193(this.u_ab_g_q, this.u_ai_b_q[var1], this.um_b_221(var0), this.um_c_254(var0))) {
                return u_ai_a_q;
            }
        }

        return null;
    }

    private boolean um_a_193(byte[] bytes, int var1, int var2, int var3) {
        int var4 = 0;
        var2 *= var3;
        if (u_ai_a_q == null) {
            u_ai_a_q = new int[67200];
        }

        Object obj = null;
        if (this.palettes == null) {
            return false;
        }

        if ((obj = this.palettes[this.u_i_z_q]) == null) {
            return false;
        }

        int var6 = 0;
        if (this.u_s_a != 25840) {
            if (this.u_s_a == 10225) {
                while (var4 < var2) {
                    int var7;
                    if ((var7 = bytes[var1++] & 255) > 127) {
                        int var8 = bytes[var1++] & 255;
                        var6 = (int)((int[])obj)[var8];
                        var7 -= 128;

                        while (var7-- > 0) {
                            u_ai_a_q[var4++] = var6;
                        }
                    } else {
                        u_ai_a_q[var4++] = (int)((int[])obj)[var7];
                    }
                }
            } else if (this.u_s_a == 22258) {
                var1--;
                var4--;
                var2--;

                while (var4 < var2) {
                    int var9;
                    if ((var9 = bytes[++var1]) < 0) {
                        var9 += 128;

                        while (true) {
                            u_ai_a_q[++var4] = (int)((int[])obj)[bytes[++var1] & 0xFF];
                            if (--var9 <= 0) {
                                break;
                            }
                        }
                    } else {
                        var6 = (int)((int[])obj)[bytes[++var1] & 0xFF];

                        while (true) {
                            u_ai_a_q[++var4] = var6;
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
                    byte var11 = bytes[var1++];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var11 >> 4 & 15];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var11 & 15];
                }
            } else if (this.u_s_a == 1024) {
                int var12;
                var2 = (var12 = var2 + ((var2 & 3) == 0 ? 0 : 4)) >> 2;

                while (--var2 >= 0) {
                    byte var13 = bytes[var1++];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var13 >> 6 & 3];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var13 >> 4 & 3];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var13 >> 2 & 3];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var13 & 3];
                }
            } else if (this.u_s_a == 512) {
                int var14;
                var2 = (var14 = var2 + ((var2 & 7) == 0 ? 0 : 8)) >> 3;

                while (--var2 >= 0) {
                    byte var15 = bytes[var1++];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 7 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 6 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 5 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 4 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 3 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 2 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 >> 1 & 1];
                    u_ai_a_q[var4++] = (int)((int[])obj)[var15 & 1];
                }
            }
        } else {
            while (var4 < var2) {
                int var16 = bytes[var1++] & 255;
                var6 = (int)((int[])obj)[var16 & this.u_i_d_q];
                var16 >>= this.u_i_e_q;

                while (var16-- >= 0) {
                    u_ai_a_q[var4++] = var6;
                }
            }
        }

        return true;
    }

    final void um_a_205(short[] shorts) {
        this.u_s_b = shorts[0];
        this.u_aas_b_q = new short[this.u_s_b][];
        int var1 = 1;

        for (int var2 = 0; var2 < this.u_s_b; var2++) {
            this.u_aas_b_q[var2] = new short[2];
            this.u_aas_b_q[var2][0] = shorts[var1++];
            this.u_aas_b_q[var2][1] = shorts[var1++];
        }

        int var3 = var1;

        while (var3 < shorts.length) {
            short var4 = shorts[var3++];
            short var5;
            short[] shorts2;
            (shorts2 = new short[((var5 = shorts[var3++]) << 1) + 2])[0] = this.u_aas_b_q[var4][0];
            shorts2[1] = this.u_aas_b_q[var4][1];

            for (int var7 = 0; var7 < var5; var7++) {
                shorts2[(var7 << 1) + 2] = shorts[var3++];
                shorts2[(var7 << 1) + 3] = shorts[var3++];
            }

            this.u_aas_b_q[var4] = shorts2;
        }

        AnimatedSprite sprite;
        (sprite = this).u_i_o_q = -sprite.um_c_259(0, 0);
        int var9 = sprite.um_c_259(0, 1);
        sprite.u_i_b_q = sprite.u_i_o_q + var9;
        AnimatedSprite sprite2 = sprite;
        sprite.u_i_m_q = sprite2.um_c_259(0, 2) - sprite2.um_c_259(0, 1);
        AnimatedSprite sprite3 = sprite;
        sprite.u_i_n_q = sprite3.um_b_226(sprite3.um_i_326(32), 0);
    }

    private int um_i_326(int var0) {
        if (this.u_aas_b_q == null) {
            return 0;
        }

        int var1 = var0 % this.u_s_b;
        if (this.u_aas_b_q[var1][0] == var0) {
            return this.u_aas_b_q[var1][1];
        }

        int var2 = 2;
        int var3 = this.u_aas_b_q[var1].length;

        while (var2 < var3 && this.u_aas_b_q[var1][var2] != var0) {
            var2 += 2;
        }

        return var2 >= var3 ? 1 : this.u_aas_b_q[var1][var2 + 1];
    }

    final int um_b_218() {
        return this.u_i_m_q;
    }

    final int um_c_251() {
        return this.u_i_b_q;
    }

    final int um_d_272() {
        return this.u_i_b_q;
    }

    final void um_c_252() {
        this.u_i_b_q = -this.um_c_259(0, 0) + this.um_c_259(0, 1);
    }

    final short[] um_a_159(String text, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (u_as_e_q == null) {
            u_as_e_q = new short[100];
        }

        var2 = text.length();
        short var3 = 0;
        int var4 = 1;
        int var5 = 0;
        boolean var6 = this.u_z_g_q;
        boolean var7 = false;
        short var8 = 0;
        boolean var9 = this.u_z_g_q;

        for (int var10 = 0; var10 < var2; var10++) {
            int var11;
            if ((var11 = text.charAt(var10)) == 32) {
                if (var11 == 32) {
                    var3 = (short)(var3 + this.u_i_n_q);
                }

                var5 = (short)var10;
                var6 = var9;
                var7 = true;
                var8 = 0;
                if (var3 > var1) {
                    var7 = false;

                    for (int i = var5; i >= 0 && text.charAt(i) == ' '; i--) {
                        if (text.charAt(i) == ' ') {
                            var3 = (short)(var3 - this.u_i_n_q);
                        }
                    }

                    while (var5 < var2 && text.charAt(var5) == ' ') {
                        var5++;
                    }

                    var10 = --var5;
                    var9 = var6;
                    u_as_e_q[var4++] = (short)(var5 + 1);
                    u_as_e_q[var4++] = (short)var3;
                    var3 = 0;
                }
            } else if (var11 == 92) {
                if (text.charAt(++var10) == '^') {
                    var9 = !var9;
                }
            } else if (var11 == 10) {
                u_as_e_q[var4++] = (short)var10;
                u_as_e_q[var4++] = var3;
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

                    var11 = text.charAt(++var10);
                } else {
                    var11 = this.um_i_326(var11);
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

                    for (int i2 = var5; i2 >= 0 && text.charAt(i2) == ' '; i2--) {
                        if (text.charAt(i2) == ' ') {
                            var3 = (short)(var3 - this.u_i_n_q);
                        }
                    }

                    u_as_e_q[var4++] = (short)(var5 + 1);
                    u_as_e_q[var4++] = (short)(var3 - var8);
                    var3 = 0;
                    var10 = var5;
                    var9 = var6;
                }
            }
        }

        u_as_e_q[var4++] = (short)var2;
        u_as_e_q[var4++] = var3;
        u_as_e_q[0] = (short)(var4 / 2);
        return u_as_e_q;
    }

    final String um_a_153(String text, int var1) {
        String text2 = "";
        short var3 = 0;
        String text3 = text;
        short[] shorts = this.um_a_159(text3, 218, false);

        for (int var6 = 0; var6 < shorts[0]; var6++) {
            if (var3 != 0 && (var3 >= text.length() || text.charAt(var3) != '\n')) {
                text2 = text2 + "\n";
            }

            text2 = text2 + text.substring(var3, shorts[(var6 << 1) + 1]);
            var3 = shorts[(var6 << 1) + 1];
        }

        return text2;
    }

    final void um_a_173(Graphics g, String text, short[] shorts, int var3, int var4, int var5, int var6, int var7, int var8) {
        short var9 = shorts[0];
        var8 = this.u_i_b_q;
        short var10 = var9;
        if (var10 + 0 > var10) {
            var10 = var10;
        }

        var8 = this.u_i_m_q + var8;
        if ((var7 & 32) != 0) {
            var4 -= var8 * (var10 - 1);
        } else if ((var7 & 2) != 0) {
            var4 -= var8 * (var10 - 1) >> 1;
        }

        u_i_k_q = this.u_i_z_q;
        int var11 = 0;

        for (int var12 = 0; var12 < var9 && var11 <= var10 - 1; var11++) {
            u_i_q_q = var12 > 0 ? shorts[(var12 - 1 << 1) + 1] : 0;
            u_i_r_q = shorts[(var12 << 1) + 1];
            if (u_i_q_q < text.length() && text.charAt(u_i_q_q) == '\n') {
                u_i_q_q++;
            }

            int var13 = var3;
            int var14 = var4 + var11 * var8;
            if ((var7 & 43) != 0) {
                if ((var7 & 8) != 0) {
                    var13 = var3 - shorts[var12 + 1 << 1];
                } else if ((var7 & 1) != 0) {
                    var13 = var3 - (shorts[var12 + 1 << 1] >> 1);
                }

                if ((var7 & 32) != 0) {
                    var14 -= this.u_i_b_q;
                } else if ((var7 & 2) != 0) {
                    var14 -= this.u_i_b_q >> 1;
                }
            }

            this.um_a_172(g, text, var13, var14, 0, false);
            var12++;
        }

        u_i_q_q = -1;
        u_i_r_q = -1;
        u_i_s_q = -1;
        this.u_i_z_q = u_i_k_q;
    }

    final void um_a_164(String text, char[] chars) {
        if (text != null || chars != null) {
            textWidth = 0;
            u_i_l_q = this.u_i_b_q;
            int var2 = 0;
            boolean var3 = text != null;
            int var4 = u_i_q_q >= 0 ? u_i_q_q : 0;
            int var5;
            if (var3) {
                var5 = u_i_r_q >= 0 ? u_i_r_q : text.length();
            } else {
                var5 = u_i_r_q >= 0 ? u_i_r_q : chars.length;
            }

            boolean var6 = this.u_z_g_q;

            for (int var7 = var4; var7 < var5; var7++) {
                int var8;
                if ((var8 = var3 ? text.charAt(var7) : chars[var7]) == 92) {
                    var7++;
                    if ((var3 ? text.charAt(var7) : chars[var7]) == '^') {
                        var6 = !var6;
                    }
                } else {
                    int var9;
                    if (var8 > 32) {
                        var9 = this.um_i_326(var8);
                    } else {
                        if (var8 == 32) {
                            if (var8 == 32) {
                                var2 += this.u_i_n_q;
                            }
                            continue;
                        }

                        if (var8 == 32) {
                            var2 += this.u_i_n_q;
                            continue;
                        }

                        if (var8 == 10) {
                            if (var2 > textWidth) {
                                textWidth = var2;
                            }

                            var2 = 0;
                            u_i_l_q = u_i_l_q + this.u_i_m_q + this.u_i_b_q;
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
                        var9 = var3 ? text.charAt(var7) : chars[var7];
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

    final void um_a_172(Graphics g, String text, int var2, int var3, int var4, boolean var5) {
        var5 = var5;
        var4 = var4;
        var3 = var3;
        var2 = var2;
        Object obj = null;
        text = text;
        g = g;
        if (text != null) {
            var3 += this.u_i_o_q;
            boolean var7 = text != null;
            this.um_a_164(text, null);
            if ((var4 & 43) != 0) {
                if ((var4 & 8) != 0) {
                    var2 -= textWidth;
                } else if ((var4 & 1) != 0) {
                    var2 -= textWidth >> 1;
                }

                if ((var4 & 32) != 0) {
                    var3 -= u_i_l_q;
                } else if ((var4 & 2) != 0) {
                    var3 -= u_i_l_q >> 1;
                }
            }

            var4 = var2;
            var3 = var3;
            if (var5) {
                u_i_k_q = this.u_i_z_q;
            }

            int var8 = u_i_q_q >= 0 ? u_i_q_q : 0;
            int var9;
            if (var7) {
                var9 = u_i_r_q >= 0 ? u_i_r_q : text.length();
            } else {
                var9 = u_i_r_q >= 0 ? u_i_r_q : ((Object[])null).length;
            }

            if (u_i_s_q >= 0 && var9 > u_i_s_q) {
                var9 = u_i_s_q;
            }

            for (int var10 = var8; var10 < var9; var10++) {
                int var11;
                if ((var11 = var7 ? text.charAt(var10) : (char) 0) == 92) {
                    var10++;
                    char var12;
                    if ((var12 = var7 ? text.charAt(var10) : (char) 0) == '_') {
                        this.u_z_f_q = !this.u_z_f_q;
                    } else if (var12 == '^') {
                        this.u_z_g_q = !this.u_z_g_q;
                    } else {
                        var11 = var12 & 255;
                        this.um_a_74(var11 - 48);
                    }
                } else {
                    int var13;
                    if (var11 > 32) {
                        var13 = this.um_i_326(var11);
                    } else {
                        if (var11 == 32) {
                            if (this.u_z_f_q) {
                                int var14 = this.um_i_326(95);
                                int var15 = var14;
                                var8 = var4 + (this.u_i_n_q - this.um_b_226(var15, 0) >> 1);
                                int var16 = var3;
                                var15 = var8;
                                var11 = (char)(var14);
                                Graphics g2 = g;
                                this.um_a_169(g2, var11, var15, var16, 0, 0, 0);
                            }

                            var4 += this.u_i_n_q;
                            continue;
                        }

                        if (var11 == 10) {
                            var4 = var2;
                            var3 += this.u_i_m_q + this.u_i_b_q;
                            continue;
                        }

                        if (var11 == 1) {
                            var10++;
                            char var18;
                            if ((var18 = var7 ? text.charAt(var10) : (char) 0) < this.paletteCount) {
                                this.um_a_74(var18);
                            }

                            if (var18 == 255) {
                                this.u_i_z_q = u_i_k_q;
                            }
                            continue;
                        }

                        if (var11 != 2) {
                            continue;
                        }

                        var10++;
                        var13 = var7 ? text.charAt(var10) : (char) 0;
                    }

                    var11 = (char)(var13);
                    int var19 = var3;
                    int var20 = var4;
                    int var21 = var11;
                    Graphics g3 = g;
                    this.um_a_169(g3, var21, var20, var19, 0, 0, 0);
                    if (this.u_z_f_q) {
                        int var23 = this.um_i_326(95);
                        var21 = var11;
                        int var24 = this.um_b_226(var21, 0);
                        var21 = var23;
                        var8 = var4 + (var24 - this.um_b_226(var21, 0) >> 1);
                        var19 = var3;
                        var20 = var8;
                        var21 = var23;
                        g3 = g;
                        this.um_a_169(g3, var21, var20, var19, 0, 0, 0);
                    }

                    if (this.u_z_g_q) {
                        var4++;
                        var19 = var3;
                        var20 = var4;
                        var21 = var11;
                        g3 = g;
                        this.um_a_169(g3, var21, var20, var19, 0, 0, 0);
                    }

                    var21 = var11;
                    var4 += this.um_b_226(var21, 0);
                }
            }

            if (var5) {
                this.u_i_z_q = u_i_k_q;
            }
        }
    }

    final void um_a_74(int var0) {
        if (var0 < this.paletteCount && var0 >= 0) {
            this.u_i_z_q = var0;
        }
    }

    final int um_e_291() {
        return this.u_i_z_q;
    }

    static int[] um_a_128(int var0, int[] ints) {
        int[] ints2 = new int[ints.length];
        return um_a_130(4, ints, ints2);
    }

    final int[] um_a_129(int var0, int[] ints, int var2) {
        return um_a_130(4, ints, (int[])this.um_a_71(1));
    }

    private static int[] um_a_130(int var0, int[] ints, int[] ints2) {
        if (var0 < 0) {
            return ints;
        }

        if (var0 == 0) {
            return null;
        }

        if (var0 == 4) {
            for (int var3 = 0; var3 < ints.length; var3++) {
                int var4 = ints[var3] >> 16 & 0xFF;
                int var5 = ints[var3] >> 8 & 0xFF;
                int var6 = ints[var3] & 0xFF;
                var4 = (var4 + var5 + var6) / 3 & 0xFF;
                ints2[var3] = ints[var3] & 0xFF000000 | var4 << 16 | var4 << 8 | var4;
            }
        }

        return ints2;
    }

    final void um_a_80(int var0, int var1) {
        int var2 = ((this.u_z_i_q) ? 1 : 0);
        boolean var3 = this.u_z_h_q;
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
        this.u_z_h_q = true;
        this.u_z_i_q = true;

        for (int var2 = 0; var2 < this.palettes[0].length; var2++) {
            if ((this.palettes[0][var2] & 16777215) != 16711935 && this.palettes[0][var2] >> 24 != 0) {
                this.palettes[0][var2] = this.palettes[0][var2] & 16777215;
                this.palettes[0][var2] = this.palettes[0][var2] | (this.palettes[1][var2] & 0xFF0000) << 8;
            }
        }
    }

    final boolean um_a_84(int var0, int var1, int var2) {
        int var3 = ((this.u_z_i_q) ? 1 : 0);
        int var4 = ((this.u_z_h_q) ? 1 : 0);
        byte var5 = 127;
        byte var6 = 1;
        byte var7 = 0;
        boolean var8 = false;
        int[] ints = this.palettes[var7];
        int[] ints2 = this.palettes[var6];
        if (((var3) != 0)) {
            var3 = this.u_i_y_q;

            while (--var3 >= 0) {
                if ((ints[var3] & 16777215) == 16711935) {
                    var8 = true;
                    ints2[var3] = 16711935;
                } else {
                    if ((var4 = (ints[var3] >> 24 & 0xFF) * var5 >> 8) != 255) {
                        var8 = true;
                    }

                    ints2[var3] = var4 << 24 | ints[var3] & 16777215;
                }
            }
        } else if (((var4) != 0)) {
            var4 = var5 << 24;
            var3 = this.u_i_y_q;

            while (--var3 >= 0) {
                if ((ints[var3] & 16777215) == 16711935) {
                    var8 = true;
                    ints2[var3] = 16711935;
                } else {
                    ints2[var3] = var4 | ints[var3] & 16777215;
                }
            }
        } else {
            var4 = var5 << 24;
            var3 = this.u_i_y_q;

            while (--var3 >= 0) {
                ints2[var3] = var4 | ints[var3] & 16777215;
            }
        }

        return var8 || this.u_z_h_q;
    }

    private static int um_a_195(byte[] bytes, int var1, short[] shorts, int var3, int var4, boolean var5) {
        for (int var6 = 0; var6 < var4; var6++) {
            shorts[var6] = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
        }

        return var1;
    }

    static final int[] um_a_201(int[] ints, int var1, int var2, int var3) {
        if ((var3 & 7) == 0) {
            return ints;
        }

        int[] ints2 = um_a_197(ints);
        int var5 = 0;
        int var6 = 0;
        switch (var3 & 7) {
            case 1:
                var5 = var1 * var2;
                var6 = var1 * (var2 - 1);

                for (int var7 = var2; --var7 >= 0; var6 -= var1 << 1) {
                    for (int var8 = var1; --var8 >= 0; ints2[var5] = ints[var6++]) {
                        var5--;
                    }
                }
                break;
            case 2:
                var5 = (var2 - 1) * var1;

                for (int var9 = var2; --var9 >= 0; var6 += var1) {
                    System.arraycopy(ints, var6, ints2, var5, var1);
                    var5 -= var1;
                }
                break;
            case 3:
                var6 = var1 * var2 - 1;

                while (var6 >= 0) {
                    ints2[var5++] = ints[var6--];
                }
                break;
            case 4:
                var5 = var1 * var2;
                int var10 = var2;

                while (--var10 >= 0) {
                    var6 = var10;

                    for (int var11 = var1; --var11 >= 0; var6 += var2) {
                        ints2[--var5] = ints[var6];
                    }
                }
                break;
            case 5:
                var5 = var1 * var2;
                int var12 = var2;

                while (--var12 >= 0) {
                    var6 = var2 - 1 - var12;

                    for (int var13 = var1; --var13 >= 0; var6 += var2) {
                        ints2[--var5] = ints[var6];
                    }
                }
                break;
            case 6:
                int var14 = (var5 = var1 * var2) - 1;
                int var15 = var2;

                while (--var15 >= 0) {
                    var6 = var14--;

                    for (int var16 = var1; --var16 >= 0; var6 -= var2) {
                        ints2[--var5] = ints[var6];
                    }
                }
                break;
            case 7:
                int var17 = (var5 = var1 * var2) - var2;
                int var18 = var2;

                while (--var18 >= 0) {
                    var6 = var17++;

                    for (int var19 = var1; --var19 >= 0; var6 -= var2) {
                        ints2[--var5] = ints[var6];
                    }
                }
        }

        return ints2;
    }

    AnimatedSprite() {
    }

    static {
        byte[] bytes = new byte[]{73, 69, 78, 68};
        bytes = new byte[]{8, 6, 0, 0, 0};
    }
}
