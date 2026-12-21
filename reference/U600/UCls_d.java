import javax.microedition.lcdui.Image;

final class UCls_d {
    int u_i_a_d;
    boolean u_z_a_d;
    int u_i_b_d;
    short[] u_as_a_d;
    int u_i_c_d;
    int u_i_d_d;
    int u_i_e_d;
    int[] u_ai_a_d;
    int[] u_ai_b_d;
    int u_i_f_d;
    int u_i_g_d;
    private int u_i_C;
    private int u_i_D;
    private int u_i_E;
    int u_i_h_d;
    int u_i_i_d;
    int u_i_j_d;
    int u_i_k_d;
    private int u_i_F;
    int u_i_l;
    private boolean u_z_d;
    private boolean u_z_e;
    int u_i_m;
    int u_i_n;
    int u_i_o;
    private int u_i_G;
    int u_i_p;
    private int u_i_H;
    int u_i_q;
    private int u_i_I;
    int u_i_r;
    int u_i_s;
    private int u_i_J;
    private int u_i_K;
    private int u_i_L;
    private int u_i_M;
    private int u_i_N;
    private int u_i_O;
    private int u_i_P;
    private boolean u_z_f;
    int u_i_t;
    private int uu_i_Q;
    boolean u_z_b_d;
    int u_i_u;
    boolean u_z_c;
    private boolean u_z_g;
    static byte[][] u_aab_a_d;
    private static int u_i_Q;
    private static int u_i_R;
    static int u_i_v;
    static int u_i_w;
    private static int u_i_S;
    static int u_i_x;
    private static int u_i_T;
    private static int u_i_U;
    private static int u_i_V;
    private static boolean u_z_h;
    private static int u_i_W;
    static int u_i_y;
    private static int u_i_X;
    int u_i_z;
    static int[][] u_aai_a_d;
    static UCls_a u_oa_a = null;
    private static int u_i_Y;
    static int u_i_A;
    private static int[] u_ai_c_d = new int[]{-1400, -700, 0, 700, 1400};
    private static int[] u_ai_d_d = new int[5];
    private static int[] u_ai_e_d = new int[5];
    private static int[] u_ai_f_d = new int[5];
    private static int[] u_ai_g_d = new int[5];
    private static int u_i_aa = 0;
    private static int u_i_ab = 0;
    private static boolean u_z_i = false;
    private byte u_b_a = 0;
    private int[] u_ai_h_d = new int[20];
    private int u_i_ac = 1000;
    public int u_i_B = -1;
    private int u_i_ad;
    private UCls_d u_od_a;
    private UCls_d u_od_b;
    private int u_i_ae = 0;
    private int u_i_af = 10;
    private static int u_i_ag = 20;
    private int u_i_ah = 100;
    private int u_i_ai = 0;
    private int u_i_aj = 0;
    private boolean u_z_j = false;
    private int u_i_ak = 0;
    private static int[] u_ai_i_d = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private static int[] u_ai_j = new int[]{614, 1228, 1843, 2457, 3072, 3686, 4300, 4915, 5529, 6144};
    private static int[] u_ai_k = new int[]{
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
    };
    private static int[] u_ai_l = new int[]{
        307, 614, 921, 1228, 1536, 1843, 2150, 2457, 2764, 3072, 3379, 3686, 3993, 4300, 4608, 4915, 5222, 5529, 5836, 6144
    };
    private int u_i_al = 0;
    private static int u_i_am = 4;
    private static int u_i_an = 100;
    private static int u_i_ao = 0;
    private static byte u_b_b = 0;
    private static byte u_b_c = 2;
    private static byte u_b_d = 3;
    private static byte u_b_e = 4;
    private static byte u_b_f = 5;
    private static byte u_b_g = 6;
    private static byte u_b_h = 7;
    private static byte u_b_i = 9;
    private int u_i_ap = 0;
    private static int u_i_aq = 3;
    private int u_i_ar = 0;
    private static int u_i_as = 30;

    UCls_d(int var0) {
        this.u_i_a_d = (byte)var0;
        this.u_ai_a_d = new int[4];
    }

    final void um_a_74(UCls_d var0) {
        this.um_a_51(0, 0, 0, 0);
        this.u_i_e_d = var0.u_i_e_d;
        this.u_i_d_d = var0.u_i_d_d;

        for (int var1 = 0; var1 < 4; var1++) {
            this.u_ai_a_d[var1] = var0.u_ai_a_d[var1];
        }

        this.u_ai_b_d = new int[var0.u_ai_b_d.length];

        for (int var2 = 0; var2 < var0.u_ai_b_d.length; var2++) {
            this.u_ai_b_d[var2] = var0.u_ai_b_d[var2];
        }

        this.u_as_a_d = new short[12];

        for (int var3 = 0; var3 < 12; var3++) {
            this.u_as_a_d[var3] = var0.u_as_a_d[var3];
        }

        this.u_i_i_d = var0.u_i_i_d;
        this.u_i_c_d = var0.u_i_c_d;
    }

    final boolean um_a_35() {
        if (this.u_z_b_d) {
            return false;
        }

        UCls_d var0 = UCls_g.u_od_a_g;
        if (UCls_g.u_z_c_g) {
            return false;
        }

        if (Math.abs(this.u_i_q - var0.u_i_q) > 100) {
            return false;
        }

        int var1;
        short var2;
        int var3;
        if (this.u_i_a_d == 4 && UCls_g.u_z_h_g) {
            var1 = 150;
            var2 = 150;
            var3 = 200;
        } else {
            var1 = this.u_as_a_d[6 + this.u_i_k_d];
            var2 = this.u_as_a_d[6 - this.u_i_k_d];
            var3 = this.u_as_a_d[9];
        }

        short var4 = var0.u_as_a_d[6 + var0.u_i_k_d];
        short var5 = var0.u_as_a_d[6 - var0.u_i_k_d];
        short var6 = var0.u_as_a_d[9];
        int var7 = this.um_a_73(var0);
        UCls_d var8 = var0;
        UCls_d var9 = this;
        int var10 = um_a_54(this.u_i_s, var9.u_i_n, var9.u_i_H, var8.u_i_s, var8.u_i_n, var8.u_i_H);
        int var11 = var6;
        int var12;
        if (var10 > var7) {
            var12 = var7;
            var3 = var10 + var3;
        } else {
            var12 = var10;
            var3 = var7 + var3;
        }

        if (var11 >= var12 && var3 >= 0) {
            var3 = this.u_i_o - var1;
            int var13 = this.u_i_o + var2;
            int var14;
            if (var0.u_i_o < var0.u_i_G) {
                var11 = var0.u_i_o - var4;
                var14 = var0.u_i_G + var5;
            } else {
                var11 = var0.u_i_G - var4;
                var14 = var0.u_i_o + var5;
            }

            if (var14 < var3 || var13 < var11) {
                return false;
            }

            if (this.u_i_a_d == 4 && UCls_g.u_z_h_g) {
                this.u_z_b_d = true;
                switch (this.u_i_O) {
                    case 0:
                    case 1:
                    default:
                        break;
                    case 2:
                        UCls_g.u_i_c_g = UCls_g.u_i_c_g + UCls_g.u_ai_o[11];
                        UCls_g.u_ai_a_g[13] = UCls_g.u_ai_a_g[13] + UCls_g.u_ai_o[11];
                        break;
                    case 3:
                        UCls_g.u_i_c_g = UCls_g.u_i_c_g + UCls_g.u_ai_o[8];
                        UCls_g.u_ai_a_g[13] = UCls_g.u_ai_a_g[13] + UCls_g.u_ai_o[8];
                        UCls_g.u_ai_g_g[UCls_g.u_i_t_g] = 1;
                }

                this.u_i_N = var0.u_i_o - this.u_i_o;
                this.u_i_i_d = -this.um_a_73(var0);
                return true;
            } else {
                if (this.u_i_C < 0) {
                    var0.um_i_188(3);
                    return true;
                }

                var3 = this.u_i_o - this.u_i_G;
                int var15 = this.u_i_E;
                var11 = var0.u_i_o - var0.u_i_G;
                var14 = var0.u_i_E;
                var3 -= var11;
                int var16 = var15 - var14;
                if ((var11 = var3 * var3 + var16 * var16) == 0) {
                    var16 = 1;
                    var11 = 1;
                }

                var14 = (var3 * var3 << 12) / var11;
                var11 = (var16 * var16 << 12) / var11;
                if ((var14 = Math.abs(this.u_i_j_d - (var0.u_i_j_d + u_i_Y)) * var14 >> 12 << 11 >> 12) < 500) {
                    var14 = 500;
                }

                if (var3 < 0) {
                    var14 = -var14;
                }

                var3 = Math.abs(this.u_i_g_d - var0.u_i_g_d) * var11 >> 12 << 12 >> 12;
                if (var16 != 0 && var3 < 11377) {
                    var3 = 11377;
                }

                if (var16 < 0) {
                    var3 = -var3;
                }

                if (var3 < -79644) {
                    var3 = -79644;
                }

                this.u_i_j_d -= var14;
                var0.u_i_j_d += var14;
                this.u_i_g_d -= var3;
                var0.u_i_g_d += var3;
                if (var3 < 0 && var0.u_i_g_d > this.u_i_g_d) {
                    this.u_i_g_d = var0.u_i_g_d + 22755;
                }

                boolean var17 = false;
                if (var11 > 1024) {
                    if (this.u_i_o + var2 > var0.u_i_o - var4 && this.u_i_o - var1 < var0.u_i_o + var5) {
                        if (var10 > 0 && var7 < var6) {
                            this.um_e_167(var6 - var7);
                        } else if (var10 < 0 && var7 > 0) {
                            this.um_e_167(-var7);
                        }
                    }
                } else if (var7 >= 0 && var7 <= var6) {
                    if (this.u_i_G < var0.u_i_G) {
                        this.u_i_o = var0.u_i_o - (var4 << 1) - (var2 << 1);
                    } else {
                        this.u_i_o = var0.u_i_o + (var5 << 1) + (var1 << 1);
                    }

                    var17 = true;
                }

                if (var0.u_i_f_d == 2) {
                    this.um_j_191(6);
                } else if (var0.u_i_f_d == 3) {
                    this.um_j_191(9);
                } else {
                    this.um_j_191(3);
                }

                var1 = this.um_a_33();
                if (this.u_i_o < var0.u_i_o) {
                    if (var1 > 0 && var17) {
                        this.um_i_188(2);
                    } else {
                        this.um_i_188(3);
                    }

                    var0.um_i_188(1);
                } else {
                    if (var1 > 0 && var17) {
                        this.um_i_188(1);
                    } else {
                        this.um_i_188(3);
                    }

                    var0.um_i_188(2);
                }

                return true;
            }
        } else {
            return false;
        }
    }

    final void um_a_34() {
        if (!UCls_g.u_z_c_g) {
            if (!this.u_z_c) {
                short var0 = this.u_as_a_d[6 + this.u_i_k_d];
                short var1 = this.u_as_a_d[6 - this.u_i_k_d];
                int var2 = this.u_i_o - var0;
                int var3 = this.u_i_o + var1;
                int var4 = this.u_i_n;

                while (var4 != this.u_i_m) {
                    var4 = (var4 + 1) % UCls_g.u_i_m_g;
                    if (UCls_g.u_as_b_g[var4] == 0) {
                        int var5;
                        int var6;
                        if ((var6 = (var5 = UCls_g.u_as_c_g[var4]) & 61440) == 28672 && this.u_i_q == 0) {
                            int var7 = var5 & 4095;
                            if (this.u_i_g_d < 227555) {
                                this.u_i_P = var7 * this.u_i_g_d / 227555 << 12;
                            } else {
                                this.u_i_P = var7 << 12;
                            }

                            this.u_i_q = 1;
                        }

                        if (this.u_i_a_d == 0) {
                            for (int var8 = 0; var8 < UCls_g.u_as_b_g.length; var8++) {
                                if (UCls_g.u_as_b_g[var8] > 0) {
                                    UCls_g.u_as_b_g[var8]--;
                                }
                            }
                        }

                        if (this.u_i_a_d == 0 || this.u_i_a_d == 1) {
                            if ((UCls_g.u_ab_d_g[var4] & 255) == 208 && this.u_i_t != 0) {
                                this.um_i_188(3);
                            }

                            if (var6 == 12288) {
                                int var9 = var5 & 2047;
                                short[] shorts;
                                if ((shorts = UCls_g.u_aas_a[var9]) == null) {
                                    return;
                                }

                                var5 &= 2048;
                                int length = shorts.length;

                                for (byte var12 = 0; var12 < length; var12 += 2) {
                                    var9 = shorts[var12];
                                    int var13 = shorts[var12 + 1];
                                    if (var5 != 0) {
                                        int var14 = var9;
                                        var9 = -var13;
                                        var13 = -var14;
                                    }

                                    int var15 = var13 - var2;
                                    var9 = var3 - var9;
                                    if (var15 > 0 && var9 > 0) {
                                        UCls_d var16;
                                        byte var17;
                                        if (var15 < var9) {
                                            this.u_i_o += var15 + 1;
                                            this.u_i_G = this.u_i_o;
                                            var16 = this;
                                            var17 = 1;
                                        } else {
                                            label311: {
                                                if (var9 <= var15) {
                                                    this.u_i_o -= var9 + 1;
                                                    this.u_i_G = this.u_i_o;
                                                    var16 = this;
                                                } else {
                                                    this.um_e_167(-this.u_i_p + (this.u_i_m - var4 << 10));
                                                    var16 = this;
                                                    if (var9 > var15) {
                                                        var17 = 1;
                                                        break label311;
                                                    }
                                                }

                                                var17 = 2;
                                            }
                                        }

                                        var16.um_i_188(var17);
                                    }
                                }
                            } else if (UCls_g.u_z_g_g && var6 == 4096) {
                                int var18 = var5 & 2047;
                                int var19 = UCls_g.u_as_a_g[var18];
                                if ((var5 = UCls_g.u_ab_c_g[var18] & 255) != 1 || UCls_g.u_i_n_g != 0) {
                                    int var20;
                                    if ((var20 = UCls_g.u_ai_e_g[var5]) == 0) {
                                        return;
                                    }

                                    if ((UCls_g.u_i_s_g = UCls_g.um_b_129(var18)) == -1 || UCls_g.u_ai_f_g[UCls_g.u_i_s_g] != 0) {
                                        return;
                                    }

                                    var18 = var19 - (var20 >> 1);
                                    int var21;
                                    int var22 = (var21 = var19 + (var20 >> 1)) - var2;
                                    var18 = var3 - var18;
                                    if (var22 > 0 && var18 > 0) {
                                        if (var5 != 3 && var5 != 2 && var5 != 0 && var5 != 5) {
                                            UCls_g.u_ai_f_g[UCls_g.u_i_s_g] = 1;
                                        }

                                        var19 = var5;
                                        UCls_d var23 = this;
                                        if (var19 == 3) {
                                            try {
                                                if (var23 == UCls_g.u_od_a_g) {
                                                    UCls_b.um_a_49(10, 0, 1);
                                                }
                                            } catch (Exception e) {
                                            }

                                            var23.um_w_218();
                                        } else if (var19 == 2) {
                                            if (var23 == UCls_g.u_od_a_g && var23.u_i_z != 0 && !var23.um_b_131(3) && !var23.um_b_131(1)) {
                                                var23.u_b_a = 3;
                                                var23.um_s_210();
                                                UCls_g.u_i_r_g |= 512;
                                            }

                                            try {
                                                if (var23 == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                                    UCls_b.um_a_49(15, 0, 1);
                                                }
                                            } catch (Exception e2) {
                                            }

                                            var23.um_u_214();
                                            var23.u_ai_h_d[5] = var23.u_ai_h_d[5] >> 2;
                                            UCls_g.u_as_b_g[var23.u_i_m] = 100;
                                        } else if (var19 == 1) {
                                            UCls_g.u_as_b_g[var23.u_i_m] = 100;
                                            if (var23 != UCls_g.u_od_a_g) {
                                                var23.u_i_B = var23.um_d_156();
                                                var23.um_m_201(var23.u_i_B);
                                                var23.u_i_B = -1;
                                            } else {
                                                if (var23.u_i_B == -1) {
                                                    UCls_d var26 = var23;
                                                    byte var27 = 15;
                                                    byte var28 = 6;
                                                    var23.u_ai_h_d[var28] = var27;

                                                    try {
                                                        if (var26 == UCls_g.u_od_a_g) {
                                                            UCls_b.um_a_49(9, 0, 100);
                                                        }
                                                    } catch (Exception e3) {
                                                    }
                                                }

                                                u_i_an = 0;
                                                u_i_ao = 16777215;

                                                try {
                                                    if (var23 == UCls_g.u_od_a_g) {
                                                        UCls_b.um_a_49(11, 0, 1);
                                                    }
                                                } catch (Exception e4) {
                                                }
                                            }
                                        } else if (var19 == 4) {
                                            UCls_g.u_as_b_g[var23.u_i_m] = 100;

                                            try {
                                                if (var23 == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                                    UCls_b.um_a_49(6, 0, 1);
                                                }
                                            } catch (Exception e5) {
                                            }

                                            var23.u_i_z++;
                                            if (var23 == UCls_g.u_od_a_g) {
                                                u_i_an = 0;
                                                u_i_ao = 16776960;
                                            }

                                            UCls_g.u_i_r_g |= 512;
                                        } else if (var19 == 5 && var23.u_i_q == 0) {
                                            if (var23 == UCls_g.u_od_a_g && var23.u_i_z != 0 && !var23.um_b_131(3) && !var23.um_b_131(1)) {
                                                var23.u_b_a = 3;
                                                UCls_g.u_i_r_g |= 512;
                                            }

                                            var23.um_t_212();
                                            var23.um_s_210();
                                        }
                                    }
                                }
                            } else if (UCls_g.u_z_h_g && var6 == 16384) {
                                int var32;
                                if ((UCls_g.u_i_t_g = UCls_g.um_c_146(var32 = var5 & 2047)) == -1 || UCls_g.u_ai_g_g[UCls_g.u_i_t_g] != 0) {
                                    return;
                                }

                                var6 = var5 & 2047;
                                short var33 = UCls_g.u_as_a_g[var6];
                                int var34 = UCls_g.u_ab_c_g[var6] & 255;
                                UCls_d var35;
                                (var35 = UCls_g.u_aod_b[0]).u_z_a_d = true;
                                var35.u_z_b_d = false;
                                var35.u_i_m = var4;
                                var35.u_i_r = this.u_i_r;
                                if (var35.u_i_m >= UCls_g.u_i_m_g) {
                                    var35.u_i_m = var35.u_i_m - UCls_g.u_i_m_g;
                                    var35.u_i_r++;
                                }

                                var35.u_i_p = 0;
                                var35.u_i_o = var33;
                                var35.u_i_q = UCls_g.u_ai_d_g[var34];
                                var35.u_i_n = var35.u_i_m;
                                var35.u_i_H = var35.u_i_p;
                                var35.u_i_G = var35.u_i_o;
                                var35.u_i_s = var35.u_i_r;
                                var35.u_i_k_d = var34 + 16;
                                var35.u_i_O = UCls_g.u_aas_b[var34][1];
                                var35.u_i_i_d = var4;
                                var35.um_a_35();
                            } else if (var6 == 32768 && this.u_i_q == 0) {
                                this.um_i_188(4);
                            }
                        }
                    }
                }

                if (!this.u_z_c && this.u_i_t != 0) {
                    int var36;
                    boolean var37 = (var36 = UCls_g.u_ab_b_g[this.u_i_m] & 3) == 3 || var36 == 1;
                    boolean var38 = var36 == 3 || var36 == 2;
                    if (this.u_i_a_d == 0) {
                        if (this.uu_i_Q == 1 && var37) {
                            this.u_i_o = this.um_b_125() + var0;
                            this.um_i_188(1);
                        }

                        if (this.uu_i_Q == 2 && var38) {
                            this.u_i_o = this.um_c_143() - var1;
                            this.um_i_188(2);
                        }
                    }
                }
            }
        }
    }

    private void um_i_188(int var0) {
        if (!this.u_z_c) {
            this.u_z_b_d = true;
            this.u_z_c = false;
            if (this.u_i_a_d == 0) {
                u_z_i = false;
                this.um_g_178();
            }

            if (var0 == 1) {
                if (this.u_i_a_d == 0) {
                    if (this.u_i_j_d + u_i_Y < 50) {
                        this.u_i_j_d = 50 - u_i_Y;
                    }

                    um_a_60(4, 819, false, 10);
                    UCls_g.um_a_40(1638);

                    try {
                        if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(15, 0, 1);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    this.u_i_k_d = -1;
                }

                this.u_i_u = 1638;
            } else if (var0 == 2) {
                if (this.u_i_a_d == 0) {
                    if (this.u_i_j_d + u_i_Y > -50) {
                        this.u_i_j_d = -50 - u_i_Y;
                    }

                    um_a_60(5, 819, false, 10);
                    UCls_g.um_a_40(1638);

                    try {
                        if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(15, 0, 1);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    this.u_i_k_d = 1;
                }

                this.u_i_u = 1638;
            } else if (var0 == 0 && this.u_i_a_d == 0) {
                this.u_z_c = true;
                this.u_i_u = 12288;
                this.u_i_j_d = (-(this.u_i_o << 1) << 12) / this.u_i_u;
                if (this.u_i_q == 0) {
                    this.u_i_P = UCls_b.um_b_133(600, 1000) << 12;
                    this.u_i_q = 1;
                }

                if (this.u_i_a_d == 0) {
                    this.u_i_f_d = 1;
                    UCls_g.u_i_h_g = 6144;
                    u_i_A = 0;
                    UCls_g.um_a_40(1638);

                    try {
                        if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(15, 0, 1);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    UCls_b.um_b_133(-1, 2);
                    UCls_b.um_b_133(-1, 2);
                    UCls_g.um_a_40(2457);

                    try {
                        if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(15, 0, 1);
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            } else if (var0 == 4) {
                this.u_z_c = false;
                this.u_i_u = 12288;
            } else {
                this.u_i_u = 1638;
            }
        }
    }

    final boolean um_a_41(int var0) {
        int var1;
        if ((var1 = (UCls_g.u_ai_l[var0] * this.u_i_p >> 12) + UCls_g.u_ai_i_g[var0]) <= 0) {
            return false;
        }

        int var2 = (UCls_g.u_ai_k[var0] * this.u_i_p >> 12) + this.u_i_o + UCls_g.u_ai_h_g[var0];
        var0 = (UCls_g.u_ai_m[var0] * this.u_i_p >> 12) + UCls_g.u_ai_j[var0];
        var2 = 120 + var2 * UCls_g.u_i_e_g / var1;
        int var3 = UCls_g.u_i_i_g - var0 * UCls_g.u_i_e_g / var1;
        if (this.u_i_q == 0) {
            var0 = var3;
        } else {
            var0 += this.u_i_q;
            var0 = UCls_g.u_i_i_g - var0 * UCls_g.u_i_e_g / var1;
        }

        var1 = 4657152 / var1;
        this.u_i_J = var2;
        this.u_i_K = var0;
        this.u_i_L = var3;
        this.u_i_M = var1;
        return true;
    }

    final void um_b_126() {
        switch (this.u_i_a_d) {
            case 0:
                int var0 = this.u_i_K;
                int var1 = this.u_i_J;
                if (u_i_w > 0) {
                    UCls_a var2 = UCls_g.u_aoa_a[0];
                    int var3 = 1638 - u_i_w;
                    short var4 = 1638;
                    int var5 = var3;
                    int var6 = var0;
                    int var7 = var1;
                    byte var8 = 0;
                    UCls_a var9 = var2;
                    boolean var10 = false;
                    int var11 = var9.um_a_37(var8);
                    if ((var5 = var5 * var11 / 1638) > var11 - 1) {
                        var5 = var11 - 1;
                        var10 = true;
                    }

                    var9.um_a_95(UCls_g.u_graphics_a, var8, var5, var7, var6, 0);
                }

                var0 += u_i_Q;
                if (!this.u_z_c) {
                    short var12;
                    int var13;
                    if (this.u_i_k_d == 0) {
                        var13 = this.u_i_f_d == 0 ? 5 : 2;
                        var12 = -1;
                    } else {
                        var13 = 2 + this.u_i_k_d;
                        var12 = this.u_as_a_d[(this.u_i_k_d & 1) == 1 ? 10 : 11];
                    }

                    if (this.um_b_131(5)) {
                        UCls_b.um_b_133(0, 1000);
                        byte var14 = 5;
                        var13 = this.u_ai_h_d[var14] % 5;
                    }

                    if (!this.um_b_131(3)) {
                        if (this.um_b_131(1)) {
                            this.um_h_183();
                            if (UCls_g.u_i_w_g != 0 && UCls_g.u_i_w_g != 1) {
                                this.um_b_136(var1, var0, var13, var12);
                                int var15 = this.u_ai_h_d[1];
                                switch (UCls_g.u_i_w_g) {
                                    case 2:
                                        UCls_g.u_aoa_a[62].um_a_95(UCls_g.u_graphics_a, 0, var15 % 3, var1, var0, 0);
                                        break;
                                    case 3:
                                        UCls_g.u_aoa_a[63].um_a_95(UCls_g.u_graphics_a, 0, var15 % 3, var1, var0 + 20, 0);
                                        break;
                                    case 4:
                                        UCls_g.u_aoa_a[64].um_a_95(UCls_g.u_graphics_a, 0, var15 % 3, var1, var0, 0);
                                        break;
                                    case 5:
                                        UCls_g.u_aoa_a[65].um_a_95(UCls_g.u_graphics_a, 0, var15 % 5, var1, var0 + 20, 0);
                                }
                            } else {
                                if (this.u_i_k_d < 0) {
                                    var13 = 13;
                                } else if (this.u_i_k_d == 0) {
                                    var13 = 14;
                                } else if (this.u_i_k_d > 0) {
                                    var13 = 15;
                                }

                                try {
                                    this.um_b_136(var1, var0, var13 + UCls_g.u_i_w_g, -1);
                                } catch (Exception e) {
                                }
                            }
                        } else {
                            if (this.u_i_ap > 0) {
                                var13 = this.u_i_ap + 2 - 1;
                                this.u_i_ap--;
                            }

                            this.um_b_136(var1, var0, var13, var12);
                        }
                    }

                    int var17 = UCls_g.u_aoa_a[67].um_a_37(0);
                    if (this.u_i_ac < var17 * 4) {
                        UCls_g.um_a_52(UCls_g.u_i_o_g + 9 + this.u_i_ac / 4, 4096, var1, var0, 0);
                        this.u_i_ac++;
                    }

                    if (this.u_b_a > 0) {
                        if (this.u_i_z != 0) {
                            UCls_g.u_i_r_g |= 512;
                        }

                        this.u_i_z = 0;
                        this.u_b_a--;
                        var17 = UCls_g.u_aoa_a[24].um_a_37(1);
                        if (this.u_b_a < var17) {
                            var13 = UCls_g.u_aoa_a[24].um_b_133(1, var17 - this.u_b_a - 1);
                            UCls_g.u_aoa_a[24].um_a_94(UCls_g.u_graphics_a, var13, var1, var0, 0);
                        }
                    }
                }

                if ((UCls_g.u_ab_a_g[15] > 0 || UCls_g.u_ab_a_g[6] > 0) && !UCls_g.u_z_c_g && !this.um_b_131(6) && !this.um_b_131(5)) {
                    this.um_m_201(this.u_i_B);

                    try {
                        if (this.u_i_B != -1 && this.u_i_B != 4 && this.u_i_B != 6) {
                            UCls_b.um_a_49(12, 0, 1);
                        }
                    } catch (Exception e2) {
                    }

                    this.u_i_B = -1;
                }

                if (this.um_b_131(6)) {
                    this.um_o_202();
                    this.um_p_204();
                }

                if (this.um_b_131(4)) {
                    this.um_k_193();
                    this.um_k_195();
                }

                if (this.um_b_131(3)) {
                    this.um_x_220();
                    short var19;
                    int var20;
                    if (this.u_i_k_d == 0) {
                        var20 = this.u_i_f_d == 0 ? 5 : 2;
                        var19 = -1;
                    } else {
                        var20 = 2 + this.u_i_k_d;
                        var19 = this.u_as_a_d[(this.u_i_k_d & 1) == 1 ? 10 : 11];
                    }

                    if (this.um_b_131(5)) {
                        UCls_b.um_b_133(0, 1000);
                        byte var21 = 5;
                        var20 = this.u_ai_h_d[var21] % 5;
                    }

                    this.um_b_136(var1, var0, var20, var19);
                    byte var22 = 3;
                    if (this.u_ai_h_d[var22] % 2 == 0) {
                        UCls_g.u_aoa_a[68].um_a_94(UCls_g.u_graphics_a, 0, var1, var0, 0);
                    } else {
                        UCls_g.u_aoa_a[68].um_a_94(UCls_g.u_graphics_a, 1, var1, var0, 0);
                    }
                }

                if (this.um_b_131(7)) {
                    this.um_m_198();
                    this.um_n_202();
                }

                if (u_i_an < 10) {
                    int var23 = ++u_i_an;
                    int var24 = this.u_i_K;
                    int var25 = this.u_i_J;
                    int var26 = var23;
                    if (var23 < u_i_am) {
                        UCls_g.u_graphics_a.setColor(u_i_ao);

                        for (int var27 = 0; var27 < u_i_am - var26; var27++) {
                            int var28 = 30 + var26 * 5 - (var27 << 1);
                            UCls_g.u_graphics_a.drawArc(var25 - var28 / 2, var24 - var28 / 2, var28, var28, 0, 360);
                        }
                    }
                }

                if (this.u_i_ah < u_i_ag) {
                    UCls_g.u_aoa_a[20].um_a_94(UCls_g.u_graphics_a, 16, this.u_i_J, this.u_i_K + 20, 0);
                    this.u_i_ah++;
                    if (this.u_i_ah >= u_i_ag && !this.um_b_131(7) && !this.um_b_131(1)) {
                        try {
                            if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                UCls_b.um_a_49(15, 0, 1);
                            }
                        } catch (Exception e3) {
                        }

                        this.um_t_212();
                        this.um_r_210();
                        this.um_s_210();
                    }

                    if (this.u_i_o > this.u_i_ai) {
                        this.u_i_ai = this.u_i_ai + this.u_i_aj;
                    }

                    if (this.u_i_o < this.u_i_ai) {
                        this.u_i_ai = this.u_i_ai - this.u_i_aj;
                    }

                    UCls_g.u_aoa_a[20].um_a_94(UCls_g.u_graphics_a, 17, 120 + (this.u_i_ai - this.u_i_o) * 240 / 2 / (UCls_g.u_i_j_g + UCls_g.u_i_k_g), 310, 0);
                }

                if (this.u_i_B != -1) {
                    this.um_p_204();
                }

                return;
            case 1:
                int var30 = this.u_i_M;
                int var31 = this.u_i_K;
                int var32 = this.u_i_J;
                int var33 = 0;
                int var34 = 0;
                if (!this.u_z_c) {
                    int var35;
                    if (var30 < 4096) {
                        var33 = UCls_g.u_ai_n[this.u_i_b_d];
                        var35 = 0;
                    } else {
                        var33 = UCls_g.u_ai_n[this.u_i_b_d];
                        var35 = this.u_i_k_d < 0 ? 0 : 1;
                    }

                    var34 = var35;
                    UCls_g.um_a_52(var33, var30, var32, var31, var34);
                    var33 = UCls_g.u_aoa_a[67].um_a_37(0);
                    if (this.u_i_ac < var33 * 7) {
                        UCls_g.um_a_52(UCls_g.u_i_o_g + 9 + this.u_i_ac / 7, var30, var32, var31, var34);
                        this.u_i_ac++;
                    }

                    if (!UCls_g.u_z_c_g && this.u_i_b_d >= 0) {
                        int var36 = var30;
                        var34 = var31;
                        var33 = var32;
                        UCls_d var37 = this;
                        int var38 = this.um_a_73(UCls_g.u_od_a_g);
                        if (var37.u_i_a_d == 1) {
                            UCls_g.u_graphics_a.setColor(16711680);
                        } else {
                            UCls_g.u_graphics_a.setColor(255);
                        }

                        if (var38 > -300) {
                            boolean var39 = false;
                            if (var38 < 1000) {
                                if (var33 >= 240) {
                                    var39 = true;
                                    UCls_g.um_a_55(228, 259, 228, 247, 240, 253);
                                } else if (var33 <= 0) {
                                    var39 = true;
                                    UCls_g.um_a_55(12, 259, 12, 247, 0, 253);
                                }
                            }

                            if (!var39 && var37.u_i_a_d == 1) {
                                var38 = 0 + var37.u_i_b_d;
                                if (UCls_g.u_i_p_g == var37.u_i_b_d) {
                                    var38++;
                                }

                                var31 = UCls_g.u_oa_a_g.um_b_129(var38);
                                var32 = UCls_g.u_oa_a_g.um_c_146(var38);
                                var31 = var33 - (var31 >> 1);
                                var30 = (var30 = var34 + (var36 * -32 >> 12)) - var32 - 6;
                                UCls_g.u_oa_a_g.um_a_94(UCls_g.u_graphics_a, var38, var31, var30, 0);
                            }
                        } else {
                            if (var36 > 8192) {
                                var33 = (var33 << 13) / var36;
                            }

                            UCls_g.um_a_55(var33, 320, var33 + 6, 314, var33 - 6, 314);
                        }
                    }
                }

                if (this.um_b_131(4)) {
                    this.um_k_193();
                    this.um_k_195();
                }

                if (this.um_b_131(3)) {
                    this.um_x_220();
                    byte var40 = 3;
                    if (this.u_ai_h_d[var40] % 2 == 0) {
                        this.um_z_226();
                    } else {
                        this.um_w_220();
                    }
                }

                if (this.um_b_131(7)) {
                    this.um_m_198();
                    this.um_n_202();
                }

                if (this.um_b_131(1)) {
                    this.um_h_183();
                }

                return;
            case 6:
                if (this.u_i_ad != -1) {
                    switch (this.u_i_ad) {
                        case 0:
                            UCls_d var41 = this;
                            int var42 = this.u_i_J;
                            int var43 = var41.u_i_K;
                            int var44 = var41.u_i_M;
                            if (var41.u_i_M > 4096) {
                                var44 = 4096;
                            }

                            UCls_g.um_a_52(UCls_g.u_i_o_g, var44, var42, var43, 0);
                            return;
                        case 1:
                            UCls_d var45 = this;
                            int var46 = this.u_i_J;
                            int var47 = var45.u_i_K;
                            int var48 = var45.u_i_M;
                            if (var45 == UCls_g.u_od_a_g) {
                                var48 = 4096;
                            }

                            if (var48 > 4096) {
                                var48 = 4096;
                            }

                            Image[] images;
                            int var50;
                            if ((var48 = (var50 = (images = UCls_g.u_aaimage_a_g[UCls_g.u_i_o_g + 4]).length) * var48 - 1 >> 12) > var50 - 1) {
                                var48 = var50 - 1;
                            } else if (var48 < 0) {
                                var48 = 0;
                            }

                            int[] ints = new int[]{65280, 16711935, 15790080, 8978312, 8913032};
                            var50 = UCls_g.u_i_w_g % ints.length;
                            UCls_g.u_graphics_a.setColor(ints[var50]);
                            int var52 = var48 * 20;
                            UCls_g.u_graphics_a.drawArc(var46 - var52 / 2, var47 - var52 / 2, var52, var52, 0, 360);
                            return;
                        case 2:
                            UCls_d var53 = this;
                            int var54 = this.u_i_J;
                            int var55 = var53.u_i_K;
                            int var56 = var53.u_i_M;
                            if (var53.u_i_M > 4096) {
                                var56 = 4096;
                            }

                            if (var53.u_i_al <= 0) {
                                UCls_g.um_a_52(UCls_g.u_i_o_g + 2, var56, var54, var55, 0);
                            }

                            int var57 = UCls_g.u_aoa_a[66].um_a_37(0);
                            if (var53.u_i_al > 0) {
                                UCls_g.u_graphics_a.setClip(0, 0, 240, 320);
                                if (var53.u_i_al > var57 * 4) {
                                    var53.u_i_al = var57 * 4 - 1;
                                }

                                int var58 = var57 * 4 - var53.u_i_al - 1;
                                if (var53.u_i_J > 0 && var53.u_i_J < 240 && var53.u_i_K > 0 && var53.u_i_K < 320) {
                                    var55 = UCls_g.u_aoa_a[66].um_b_133(0, var58 / 4);
                                    UCls_g.u_aoa_a[66].um_a_94(UCls_g.u_graphics_a, var55, var53.u_i_J, var53.u_i_K, 0);
                                }

                                var53.u_i_al--;
                                if (var53.u_i_al <= 0) {
                                    var53.u_z_a_d = false;
                                }
                            }

                            return;
                        case 3:
                            this.um_k_195();
                            return;
                        case 4:
                            this.um_n_202();
                            return;
                        case 5:
                            this.um_w_220();
                            return;
                        case 6:
                            this.um_z_226();
                            return;
                        case 7:
                            UCls_d var59 = this;
                            int var60 = this.u_i_J;
                            int var61 = var59.u_i_K;
                            int var62 = var59.u_i_M;
                            if (var59.u_i_M > 4096) {
                                var62 = 4096;
                            }

                            UCls_g.um_a_52(UCls_g.u_i_o_g + 7, var62, var60, var61, 0);
                            break;
                        case 8:
                            return;
                        case 9:
                        case 10:
                        case 11:
                        default:
                            break;
                        case 12:
                            UCls_d var63 = this;
                            int var64 = this.u_i_J;
                            int var65 = var63.u_i_K;
                            int var66 = var63.u_i_M;
                            if (var63.u_i_M > 4096) {
                                var66 = 4096;
                            }

                            UCls_g.um_a_52(UCls_g.u_i_o_g + 12, var66, var64, var65, 0);
                            return;
                        case 13:
                            UCls_d var67 = this;
                            if (this.u_z_j) {
                                var67.u_i_ak -= 20;
                                var67.u_i_K = var67.u_i_ak;
                                var67.u_i_M = 4096;
                                var67.u_i_J = var67.u_od_b.u_i_J;
                                if (var67.u_i_K < 0) {
                                    var67.u_z_j = false;
                                    var67.u_i_q = 1800;
                                    var67.u_i_ak = 0;
                                }
                            }

                            if (var67.u_i_K < 0) {
                                var67.u_z_j = false;
                            }

                            int var68 = var67.u_i_J;
                            int var69 = var67.u_i_K;
                            int var70 = var67.u_i_M;
                            if (var67.u_i_M > 4096) {
                                var70 = 4096;
                            }

                            UCls_g.um_a_52(UCls_g.u_i_o_g + 13, var70, var68, var69, 0);
                            return;
                    }
                }

                return;
        }
    }

    static void um_a_60(int var0, int var1, boolean var2, int var3) {
        if (u_i_T == -1 || u_i_W > var3) {
            u_i_T = var0;
            u_i_U = 0;
            u_i_V = var1;
            u_z_h = false;
            u_i_W = var3;
        }
    }

    static void um_a_40(int var0) {
        if (u_i_T >= 0 && (u_i_U += var0) > u_i_V) {
            if (u_z_h) {
                u_i_U = u_i_U - u_i_V;
                return;
            }

            um_c_145();
        }
    }

    static void um_c_145() {
        u_i_T = -1;
        u_i_U = 0;
        u_i_W = 100;
    }

    final int um_a_33() {
        return this.u_i_a_d == 1 ? u_aai_a_d[this.u_i_b_d][0] : 100;
    }

    private void um_j_191(int var0) {
        if (this.u_i_a_d == 1 && this.u_i_u <= 0) {
            u_aai_a_d[this.u_i_b_d][0] = u_aai_a_d[this.u_i_b_d][0] - var0;
            if (u_aai_a_d[this.u_i_b_d][0] < 0) {
                u_aai_a_d[this.u_i_b_d][0] = 0;
            }
        }
    }

    final void um_d_157() {
        if (this.u_i_b_d == -1) {
            this.u_i_b_d = 0;
        }

        u_aai_a_d[this.u_i_b_d][0] = u_aai_a_d[this.u_i_b_d][1];
    }

    static void um_e_165() {
        UCls_d var0 = UCls_g.u_od_c;
        UCls_d var1 = UCls_g.u_od_b_g;
        int var2 = UCls_g.u_i_b_g;
        if (UCls_g.u_i_b_g == 0 || var2 == 1 || UCls_g.u_i_b_g == 6) {
            var0.um_a_51(UCls_g.u_od_a_g.u_i_r, UCls_g.u_od_a_g.u_i_m, UCls_g.u_od_a_g.u_i_p, 4096);
            var0.u_i_b_d = UCls_g.u_i_n_g - 1;
            var0.u_z_a_d = true;
            var0.u_i_o = 0;
            var0.u_i_g_d = 0;
            var0.um_d_157();
            var1.um_a_51(UCls_g.u_od_a_g.u_i_r, UCls_g.u_od_a_g.u_i_m, UCls_g.u_od_a_g.u_i_p, 8192);
            var1.u_i_b_d = UCls_g.u_i_n_g - 2;
            var1.u_z_a_d = true;
            var1.u_i_o = 0;
            var1.u_i_g_d = 0;
            var1.um_d_157();
            if (UCls_g.u_i_b_g == 1) {
                if (UCls_g.u_i_u_g >= 2) {
                    var0.um_a_51(0, UCls_g.u_i_m_g - 12, 1023, 4096);
                    var0.u_i_b_d = UCls_g.u_i_u_g - 1;
                    var0.u_z_a_d = true;
                    var0.u_i_o = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_157();
                    var1.um_a_51(0, UCls_g.u_i_m_g - 12, 1023, 8192);
                    var1.u_i_b_d = UCls_g.u_i_u_g - 2;
                    var1.u_z_a_d = true;
                    var1.u_i_o = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_157();
                    return;
                }

                if (UCls_g.u_i_u_g == 1) {
                    var0.um_a_51(0, UCls_g.u_i_m_g - 16, 1023, 0);
                    var0.u_i_b_d = UCls_g.u_i_u_g;
                    var0.u_z_a_d = true;
                    var0.u_i_o = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_157();
                    var1.um_a_51(0, UCls_g.u_i_m_g - 12, 1023, 8192);
                    var1.u_i_b_d = UCls_g.u_i_u_g - 1;
                    var1.u_z_a_d = true;
                    var1.u_i_o = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_157();
                    return;
                }

                if (UCls_g.u_i_u_g == 0) {
                    var0.um_a_51(0, UCls_g.u_i_m_g - 12, 1023, 0);
                    var0.u_i_b_d = UCls_g.u_i_u_g + 1;
                    var0.u_z_a_d = true;
                    var0.u_i_o = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_157();
                    var1.um_a_51(0, UCls_g.u_i_m_g - 12, 1023, 4096);
                    var1.u_i_b_d = UCls_g.u_i_u_g;
                    var1.u_z_a_d = true;
                    var1.u_i_o = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_157();
                }
            }
        }
    }

    private void um_a_108(boolean var0, boolean var1) {
        if (UCls_g.u_i_b_g == 0 || UCls_g.u_i_b_g == 1 || UCls_g.u_i_b_g == 6) {
            int var2 = 0;
            int var3 = 0;
            if (UCls_g.u_od_c.u_i_b_d > UCls_g.u_od_b_g.u_i_b_d) {
                var2 = UCls_g.u_od_b_g.u_i_b_d - 1;
                var3 = UCls_g.u_od_c.u_i_b_d + 1;
            } else if (UCls_g.u_od_c.u_i_b_d < UCls_g.u_od_b_g.u_i_b_d) {
                var2 = UCls_g.u_od_c.u_i_b_d - 1;
                var3 = UCls_g.u_od_b_g.u_i_b_d + 1;
            } else {
                System.out.println("the is a error in change car");
            }

            label43: {
                UCls_d var4;
                int var5;
                if (var1) {
                    if (this.u_i_b_d == 0 || var2 == -1) {
                        var0 = false;
                        break label43;
                    }

                    var0 = true;
                    this.u_i_b_d--;
                    var4 = this;
                    var5 = var2;
                } else {
                    this.u_i_b_d += var0 ? -1 : 1;
                    var4 = this;
                    var5 = var0 ? var2 : var3;
                }

                var4.u_i_b_d = var5;
            }

            this.um_a_51(UCls_g.u_od_a_g.u_i_s, UCls_g.u_od_a_g.u_i_n, UCls_g.u_od_a_g.u_i_H, var0 ? 8192 : -1000);
            this.u_i_o = 0;
            this.u_z_a_d = true;
            this.u_i_g_d = UCls_g.u_od_a_g.u_i_g_d;
            this.um_d_157();
        }
    }

    final void um_b_130(int var0) {
        if (this.u_z_a_d) {
            if (UCls_g.u_z_c_g) {
                this.u_i_g_d = this.u_i_C = UCls_g.u_od_a_g.u_i_g_d;
                this.u_i_j_d = 0;
                this.um_a_59(var0, 0, false);
                this.u_i_k_d = 0;
            } else if (this.u_z_c) {
                this.um_a_59(var0, 0, false);
            } else {
                UCls_d var1 = UCls_g.u_od_a_g;
                int var2 = u_ai_c_d[(this.u_i_b_d << 1) % u_ai_c_d.length];
                int var3 = um_a_54(this.u_i_r, this.u_i_m, this.u_i_p, var1.u_i_s, var1.u_i_n, var1.u_i_H);
                int var4 = UCls_g.u_od_a_g.u_ai_a_d[1] * (40 - (this.u_i_b_d >> 1)) >> 5;
                if (var3 < 0) {
                    int var5 = var2;
                    var2 += (var5 > 0 ? -500 : 500) * 3;
                } else {
                    var2 = var2;
                }

                if (var3 > 8692 && this.u_i_b_d <= UCls_g.u_od_c.u_i_b_d && this.u_i_b_d <= UCls_g.u_od_b_g.u_i_b_d) {
                    int var6 = 0;
                    if (UCls_g.u_od_c.u_i_b_d > UCls_g.u_od_b_g.u_i_b_d) {
                        var6 = UCls_g.u_od_c.u_i_b_d + 1;
                    } else if (UCls_g.u_od_c.u_i_b_d < UCls_g.u_od_b_g.u_i_b_d) {
                        var6 = UCls_g.u_od_b_g.u_i_b_d + 1;
                    } else {
                        System.out.println("the is a error in change car");
                    }

                    var3 = var6 >= 0 && var6 <= UCls_g.u_i_n_g - 1 ? var6 : -1;
                    if ((this.u_i_b_d == UCls_g.u_i_n_g - 1 || this.u_i_b_d == UCls_g.u_i_n_g - 2) && var3 == -1) {
                        var4 >>= 2;
                    } else {
                        this.um_a_108(false, false);
                    }
                } else if (var3 > 2048) {
                    this.u_z_g = false;
                } else if (var3 <= -1000 && var3 < -1500 && this.u_i_b_d >= UCls_g.u_od_c.u_i_b_d && this.u_i_b_d >= UCls_g.u_od_b_g.u_i_b_d) {
                    int var7 = 0;
                    if (UCls_g.u_od_c.u_i_b_d > UCls_g.u_od_b_g.u_i_b_d) {
                        var7 = UCls_g.u_od_b_g.u_i_b_d - 1;
                    } else if (UCls_g.u_od_c.u_i_b_d < UCls_g.u_od_b_g.u_i_b_d) {
                        var7 = UCls_g.u_od_c.u_i_b_d - 1;
                    } else {
                        System.out.println("the is a error in change car");
                    }

                    var3 = var7 >= 0 && var7 <= UCls_g.u_i_n_g - 1 ? var7 : -1;
                    if ((this.u_i_b_d == 0 || this.u_i_b_d == 1) && var3 == -1) {
                        this.u_i_C = var1.u_i_g_d;
                    } else {
                        this.um_a_108(true, false);
                    }
                }

                if (!this.u_z_b_d) {
                    this.u_i_o = this.u_i_o + (var0 * (-this.u_i_o * 12 >> 4) >> 12);
                    this.u_i_C = var4;
                }

                if (this.u_i_ar > 0) {
                    this.u_i_g_d >>= 3;
                    this.u_i_ar--;
                }

                int var8 = var2;
                UCls_d var9 = this;
                short var10 = this.u_as_a_d[6];
                var0 = var9.um_b_125() + var10;
                int var11 = var9.um_c_143() - var10;
                if (var8 < var0) {
                    var8 = var0;
                } else if (var8 > var11) {
                    var8 = var11;
                }

                int var12 = var8 - var9.u_i_o;
                var9.u_i_i_d = var12 >> 6;
                this.um_a_59(var0, var12, false);
            }
        }
    }

    final void um_a_51(int var0, int var1, int var2, int var3) {
        this.u_i_o = 200;
        this.u_i_G = this.u_i_o;
        this.u_i_r = var0;
        this.u_i_m = var1;
        this.u_i_p = var2;
        this.um_e_167(var3);
        this.u_i_s = this.u_i_r;
        this.u_i_H = this.u_i_p;
        this.u_i_n = this.u_i_m;
        this.u_i_q = 0;
        this.u_i_P = 0;
        this.u_i_N = 0;
        this.u_i_O = 0;
        this.u_i_g_d = 0;
        this.u_i_D = 0;
        this.u_i_E = 0;
        this.u_i_f_d = 1;
        this.u_i_C = this.u_ai_a_d[this.u_i_f_d];
        this.u_z_b_d = false;
        this.u_i_u = 0;
        this.u_z_c = false;
        this.u_i_j_d = 0;
        this.u_i_k_d = 0;
        this.u_i_F = this.u_i_k_d;
        if (this.u_i_a_d == 0) {
            u_i_Q = 0;
            u_i_R = 1228;
            this.u_i_b_d = 2;
        }

        this.u_i_t = 0;
        this.u_i_z = 0;
        UCls_g.u_i_r_g |= 512;
        UCls_d var4 = this;

        for (int var5 = 0; var5 < var4.u_ai_h_d.length; var5++) {
            var4.u_ai_h_d[var5] = 0;
        }

        this.u_i_ad = -1;
    }

    final void um_f_172() {
        this.u_ai_a_d = null;
        this.u_as_a_d = null;
        if (Runtime.getRuntime().freeMemory() < 500000L) {
            System.gc();
        }
    }

    final void um_c_147(int var0) {
        this.u_i_F = this.u_i_k_d;
        um_a_40(var0);
        if (u_i_w > 0) {
            u_i_w -= var0;
        }

        if (UCls_g.u_z_c_g) {
            this.u_i_j_d = 0;
            u_i_A = 0;
            this.u_i_g_d -= var0 * 113777 >> 12;
            if (this.u_i_g_d < 0) {
                this.u_i_g_d = 0;
            }

            this.u_i_C = this.u_i_g_d;
            this.um_a_59(var0, 0, false);
            u_i_X += var0;
            if (!this.u_z_c) {
                this.u_i_f_d = 1;
                if (this.u_i_g_d > 68266) {
                    label365: {
                        byte var1;
                        if (this.u_i_k_d == 0) {
                            if (u_i_X > 1228) {
                                if (this.u_i_o > 0) {
                                    this.u_i_k_d = -1;
                                } else {
                                    this.u_i_k_d = 1;
                                }

                                u_i_X = 0;
                            }

                            var1 = -1;
                        } else {
                            if (u_i_X <= 819) {
                                break label365;
                            }

                            u_i_X = 0;
                            if (this.u_i_k_d < 0) {
                                if (this.u_i_k_d > -2) {
                                    this.u_i_k_d--;
                                }
                            } else if (this.u_i_k_d > 0 && this.u_i_k_d < 2) {
                                this.u_i_k_d++;
                            }

                            var1 = (byte)(this.u_i_k_d < 0 ? 11 : 13);
                        }

                        u_i_y = var1;
                    }

                    if (this.u_i_q == 0) {
                        boolean var2 = this.u_i_k_d != 0 || u_i_v > 2048;
                        boolean var3 = true;
                        short var4 = 2048;
                        var0 = var0;
                        UCls_d var5 = this;

                        for (int var6 = 0; var6 < 5; var6++) {
                            if (u_ai_d_d[var6] > 0) {
                                u_ai_d_d[var6] = u_ai_d_d[var6] - var0;
                            }
                        }

                        if (var2) {
                            if (u_i_aa > 0) {
                                u_i_aa -= var0;
                            }

                            if (u_i_aa <= 0) {
                                u_ai_d_d[u_i_ab] = 2048;
                                u_ai_e_d[u_i_ab] = 2048;
                                u_i_aa = 409;
                                u_ai_f_d[u_i_ab] = var5.u_i_J + UCls_b.um_b_133(-1, 2);
                                u_ai_g_d[u_i_ab] = var5.u_i_K;
                                u_i_ab = (u_i_ab + 1) % 5;
                            }
                        }
                    }
                } else {
                    for (int var7 = 0; var7 < 5; var7++) {
                        u_ai_d_d[var7] = 0;
                    }

                    u_i_aa = 0;
                    u_i_ab = 0;
                    u_i_y = -1;
                }
            }

            UCls_g.u_i_r_g |= 4096;

            while (u_i_x > 1 && this.u_i_g_d < this.u_ai_b_d[u_i_x - 1]) {
                u_i_x--;
            }
        } else {
            int var8;
            boolean var9;
            if (var9 = this.u_i_q == 0) {
                var8 = 0;
            } else {
                var8 = this.u_i_j_d + ((this.u_i_j_d >> 4) * var0 >> 12);
            }

            if (!this.u_z_c && this.u_i_f_d != -1) {
                boolean var10 = false;
                if (this.um_b_131(4)) {
                    var10 = true;
                }

                if (!this.um_b_131(5)) {
                    boolean var11 = false;
                    if (UCls_g.u_ab_a_g[13] > 0 || UCls_g.u_ab_a_g[5] > 0) {
                        var11 = true;
                    }

                    if (var11) {
                        if (!var10) {
                            var8 = -this.u_i_i_d;
                        } else {
                            var8 = this.u_i_i_d;
                        }
                    } else {
                        var11 = false;
                        if (UCls_g.u_ab_a_g[14] > 0 || UCls_g.u_ab_a_g[7] > 0) {
                            var11 = true;
                        }

                        if (var11) {
                            if (!var10) {
                                var8 = this.u_i_i_d;
                            } else {
                                var8 = -this.u_i_i_d;
                            }
                        } else {
                            label555: {
                                if (UCls_g.u_ab_a_g[2] > 0) {
                                    if (var10) {
                                        this.um_k_194(2);
                                        break label555;
                                    }
                                } else {
                                    if (UCls_g.u_ab_a_g[4] <= 0) {
                                        break label555;
                                    }

                                    if (!var10) {
                                        this.um_k_194(2);
                                        break label555;
                                    }
                                }

                                this.um_k_194(1);
                            }
                        }
                    }
                }

                if (UCls_g.u_ab_a_g[12] <= 0 && UCls_g.u_ab_a_g[9] <= 0) {
                    if (u_i_A <= 0) {
                        this.u_i_f_d = 1;
                    }
                } else if (this.u_i_f_d != 0 && this.u_i_l == 0) {
                    u_i_v = 3276;
                    if (this.u_i_f_d > 1) {
                        u_i_A = 0;
                    }

                    try {
                        if (this == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                            UCls_b.um_a_49(17, 0, 1);
                        }
                    } catch (Exception e) {
                    }

                    this.u_i_f_d = 0;
                    UCls_g.u_i_h_g = 6144;
                }

                if (UCls_g.u_i_b_g == 5) {
                    if (UCls_g.u_i_A_g == 2) {
                        this.u_i_f_d = 0;
                        this.u_i_g_d = 0;
                    } else if (UCls_g.u_ab_a_g[12] <= 0 && UCls_g.u_ab_a_g[9] <= 0) {
                        this.u_i_f_d = 1;
                    }
                }

                if ((UCls_g.u_ab_a_g[3] > 0 || UCls_g.u_ab_a_g[11] > 0) && this.u_i_z >= 1 && UCls_g.u_i_b_g != 4) {
                    if (this.u_i_z > 10) {
                        this.u_i_z = 10;
                    }

                    try {
                        if (this == UCls_g.u_od_a_g) {
                            UCls_b.um_a_49(10, 0, 1);
                        }
                    } catch (Exception e2) {
                    }

                    this.um_h_185(30 * this.u_i_z / 10);
                    this.u_i_z = 0;
                    UCls_g.u_i_r_g |= 512;
                }
            }

            if (UCls_g.u_i_b_g == 3 && this.u_i_f_d == -1 && this.u_i_m >= 0 && this.u_i_r == 1) {
                this.u_i_f_d = 1;
                UCls_g.u_z_b_g = true;
            }

            if (u_i_A > 0 && (u_i_A -= var0) <= 0) {
                this.u_i_f_d = 1;
                UCls_g.u_i_h_g = 6144;
            }

            if (this.u_i_f_d != -1) {
                if (!var9) {
                    this.u_i_C = this.u_i_g_d;
                } else {
                    this.u_i_C = this.u_ai_a_d[this.u_i_f_d];
                }
            }

            if (this.u_i_t != 0 && this.u_i_f_d != 0 && var9) {
                if (this.u_i_f_d >= 2) {
                    this.u_i_C = this.u_i_C * 3 >> 2;
                } else if (this.u_i_t == 1) {
                    this.u_i_C = 136533;
                } else {
                    this.u_i_C = 56888;
                }
            }

            if (this.u_i_f_d > 0 && this.u_i_g_d == 0) {
                um_a_60(18, 4096, false, 10);
            }

            this.um_a_59(var0, var8, var9 && !this.u_z_c);
            if (this.u_i_s != this.u_i_r && (UCls_g.u_i_v_g & 512) != 0 && UCls_g.u_i_b_g != 3) {
                UCls_g.u_i_r_g |= 512;
            }

            var9 = this.u_i_q == 0;
            label470:
            if (this.u_i_g_d > 0 && var9) {
                byte var14;
                if (this.u_i_t == 2) {
                    var14 = 17;
                } else {
                    if (this.u_i_t != 1) {
                        break label470;
                    }

                    var14 = (byte)(this.uu_i_Q == 1 ? 15 : 16);
                }

                um_a_60(var14, 2048, false, 10);
            }

            if (this.u_i_f_d == 0 || this.u_i_g_d == 0) {
                this.u_i_k_d = 0;
            } else if (this.u_i_l != 0) {
                if (this.u_i_l == 1) {
                    if (!this.u_z_d && !this.u_z_e) {
                        this.u_i_k_d = -2;
                    } else {
                        this.u_i_k_d = -1;
                    }
                } else if (!this.u_z_d && !this.u_z_e) {
                    this.u_i_k_d = 2;
                } else {
                    this.u_i_k_d = 1;
                }

                u_z_i = true;
                if (this.u_z_d) {
                    this.u_z_d = false;
                }

                if (this.u_z_e) {
                    this.um_g_178();
                }
            } else {
                int var15 = this.u_i_j_d;
                var8 = this.u_i_i_d * 200 >> 10;
                int var16 = this.u_i_i_d * 800 >> 10;
                int var17 = this.u_i_i_d * 150 >> 10;
                int var18 = this.u_i_i_d * 700 >> 10;
                if (var15 <= -var16 || var15 <= -var18 && this.u_i_F == -2) {
                    if (UCls_g.u_ai_b_g[this.u_i_m] == 0 && UCls_g.u_ai_b_g[this.u_i_n] == 0) {
                        this.u_i_k_d = -1;
                    } else {
                        this.u_i_k_d = -2;
                    }
                } else if (var15 >= var16 || var15 >= var18 && this.u_i_F == 2) {
                    if (UCls_g.u_ai_b_g[this.u_i_m] == 0 && UCls_g.u_ai_b_g[this.u_i_n] == 0) {
                        this.u_i_k_d = 1;
                    } else {
                        this.u_i_k_d = 2;
                    }
                } else if (var15 > -var8 && (var15 > -var17 || this.u_i_F != -1)) {
                    if (var15 < var8 && (var15 < var17 || this.u_i_F != 1)) {
                        if (this.u_i_k_d > 0) {
                            this.u_i_k_d--;
                        } else if (this.u_i_k_d < 0) {
                            this.u_i_k_d++;
                        }
                    } else {
                        this.u_i_k_d = 1;
                    }
                } else {
                    this.u_i_k_d = -1;
                }
            }

            if (this.u_z_f) {
                if (this.u_z_c) {
                    if (this.u_i_q == 0) {
                        um_a_60(20, 6144, false, 0);
                    } else {
                        um_a_60(19, 2457, false, 1);
                    }
                } else {
                    if ((var8 = (this.u_i_I << 12) / 300) > 4096) {
                        var8 = 4096;
                    }

                    UCls_g.um_a_40(819 + (var8 * 1638 >> 12));
                    um_a_60(8, 2048, false, 10);
                }
            }

            if (this.u_i_g_d << 1 >> 12 != this.u_i_g_d - this.u_i_D << 1 >> 12) {
                UCls_g.u_i_r_g |= 4096;
            }

            if (this.u_i_o >= UCls_g.u_i_j_g + UCls_g.u_i_k_g) {
                this.u_i_o = UCls_g.u_i_j_g + UCls_g.u_i_k_g;
                if (this.u_i_l != 0) {
                    this.u_z_e = true;
                }
            } else if (this.u_i_o <= -(UCls_g.u_i_j_g + UCls_g.u_i_k_g)) {
                this.u_i_o = -(UCls_g.u_i_j_g + UCls_g.u_i_k_g);
                if (this.u_i_l != 0) {
                    this.u_z_e = true;
                }
            }

            if ((this.u_i_o >= UCls_g.u_i_j_g || this.u_i_o <= -UCls_g.u_i_j_g) && this.u_i_g_d > this.u_i_h_d / 2) {
                this.u_i_g_d = this.u_i_g_d - this.u_i_h_d / 4;
            }

            while (u_i_x < this.u_ai_b_d.length - 1 && this.u_i_g_d > this.u_ai_b_d[u_i_x]) {
                u_i_x++;
            }

            while (u_i_x > 1 && this.u_i_g_d < this.u_ai_b_d[u_i_x - 1]) {
                u_i_x--;
            }

            if (var9) {
                if (this.u_i_F != this.u_i_k_d) {
                    if (Math.abs(this.u_i_k_d) == 2) {
                        u_i_y = this.u_i_k_d < 0 ? 11 : 13;
                        u_i_X = 0;
                        this.um_k_194(this.u_i_k_d < 0 ? 1 : 2);
                        this.u_z_d = false;
                    } else if (Math.abs(this.u_i_F) == 2) {
                        u_i_y = -1;
                    }
                }
            } else if (u_i_y >= 0) {
                u_i_y = -1;
            }

            if (u_i_y >= 0) {
                UCls_g.u_i_z_g = ((u_i_X += var0) * 1000 >> 12) / 10;
            } else {
                UCls_g.u_i_y_g = UCls_g.u_i_y_g + UCls_g.u_i_z_g;
                UCls_g.u_i_z_g = 0;
            }

            if (this.u_i_r != this.u_i_s) {
                for (int var19 = 0; var19 < UCls_g.u_ai_f_g.length; var19++) {
                    UCls_g.u_ai_f_g[var19] = 0;
                }
            }
        }
    }

    final void um_d_162(int var0) {
        if ((u_i_R -= var0) <= 0) {
            u_i_Q = UCls_b.um_b_133(-1, 2);
            if (this.u_i_k_d == 0) {
                u_i_R += 1228;
                return;
            }

            if (Math.abs(this.u_i_k_d) == 1) {
                u_i_R += 819;
                return;
            }

            u_i_R += 409;
        }
    }

    private void um_b_136(int var0, int var1, int var2, int var3) {
        var3 = UCls_g.u_i_q_g & 1;
        if (this.u_i_g_d == 0) {
            var3 = 0;
        }

        if (this.um_b_131(1)) {
            var3 = 0;
        }

        if ((UCls_g.u_i_w_g == 0 || UCls_g.u_i_w_g == 1) && this.um_b_131(1)) {
            UCls_g.u_aoa_a[61].um_a_94(UCls_g.u_graphics_a, 12, var0, this.u_i_L, 0);
        } else if (UCls_g.u_i_w_g == 5) {
            UCls_g.u_aoa_a[61].um_a_94(UCls_g.u_graphics_a, var2 * 2 + 1, var0, this.u_i_L, 0);
        } else {
            UCls_g.u_aoa_a[61].um_a_94(UCls_g.u_graphics_a, var2 * 2, var0, this.u_i_L, 0);
        }

        u_oa_a.um_a_95(UCls_g.u_graphics_a, var2, var3, var0, var1, 0);
    }

    final int um_a_73(UCls_d var0) {
        return um_a_54(this.u_i_r, this.u_i_m, this.u_i_p, var0.u_i_r, var0.u_i_m, var0.u_i_p);
    }

    static int um_a_54(int var0, int var1, int var2, int var3, int var4, int var5) {
        return ((var0 - var3) * UCls_g.u_i_m_g + (var1 - var4) << 10) + var2 - var5;
    }

    final void um_e_167(int var0) {
        if (this != UCls_g.u_od_a_g && UCls_g.u_i_p_g == 0) {
            var0 = var0 * 110 / 100;
        } else if (this != UCls_g.u_od_a_g) {
            var0 = var0 * 105 / 100;
        }

        this.u_i_p += var0 * 66 / 100;

        while (this.u_i_p >= 1024) {
            if (this.u_i_a_d == 0) {
                UCls_g.u_i_f_g = UCls_g.u_i_f_g + UCls_g.u_ai_b_g[this.u_i_m];
                UCls_g.u_i_g_g = UCls_g.u_i_g_g + UCls_g.u_ai_c_g[this.u_i_m];
            }

            this.u_i_p -= 1024;
            this.u_i_m++;
            if (this.u_i_m == UCls_g.u_i_m_g) {
                this.u_i_r++;
                this.u_i_m = 0;
            }
        }

        while (this.u_i_p < 0) {
            this.u_i_p += 1024;
            this.u_i_m--;
            if (this.u_i_m < 0) {
                this.u_i_m = UCls_g.u_i_m_g - 1;
                this.u_i_r--;
            }
        }
    }

    private void um_a_59(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        this.u_i_G = this.u_i_o;
        this.u_i_H = this.u_i_p;
        this.u_i_n = this.u_i_m;
        this.u_i_s = this.u_i_r;
        if (this.um_b_131(5)) {
            this.um_q_206();
        }

        if (this.um_b_131(2)) {
            this.um_v_216();
        }

        if (!this.u_z_b_d) {
            if (this.u_i_C == 0) {
                this.u_i_D = -(this.u_i_e_d * var0 >> 12);
                if (this.u_i_f_d == -1) {
                    this.u_i_D = 0;
                }

                this.u_i_g_d = this.u_i_g_d + this.u_i_D;
                if (this.u_i_g_d < 0) {
                    this.u_i_g_d = 0;
                }
            } else if (this.u_i_f_d != -1) {
                int var3 = this.u_i_d_d;
                this.u_i_D = this.u_i_g_d;
                this.u_i_g_d = this.u_i_g_d + (Math.min(Math.max(var0 * var3 >> 12, 0), 4096) * (this.u_i_C - this.u_i_g_d) >> 12);
                this.u_i_D = this.u_i_g_d - this.u_i_D;
                this.u_i_g_d += var0 * 2000 >> 12;
                int var4 = UCls_g.u_od_a_g.u_i_h_d;
                if (this.um_b_131(2) || this.um_b_131(1)) {
                    var4 = var4 * 110 / 100;
                }

                if (this.u_i_g_d > var4) {
                    this.u_i_g_d = var4;
                }

                if (this.u_i_l != 0 && this.u_i_g_d < 102400) {
                    this.u_z_e = true;
                }
            }

            if (this.u_i_g_d == 0) {
                this.u_i_j_d = 0;
                if (this.u_i_a_d == 0) {
                    u_i_Y = 0;
                }
            } else {
                label222: {
                    if (this.u_i_l != 0) {
                        int var5;
                        if ((var5 = this.u_i_m - 1) < 0) {
                            var5 += UCls_g.u_i_m_g;
                        }

                        int var6 = UCls_g.u_ai_b_g[this.u_i_m];
                        int var7 = UCls_g.u_ai_b_g[var5];
                        if (var6 == 0 || ((var6 ^ var7) & -2147483648) != 0) {
                            this.u_z_e = true;
                        }
                    }

                    int var8;
                    if (var1 == 0) {
                        if (Math.abs(var8 = var0 * this.u_i_i_d / this.u_as_a_d[1]) >= Math.abs(this.u_i_j_d)) {
                            this.u_i_j_d = 0;
                            break label222;
                        }

                        if (this.u_i_j_d >= 0) {
                            if (this.u_i_j_d > 0) {
                                this.u_i_j_d -= var8;
                            }
                            break label222;
                        }
                    } else {
                        if (this.u_i_l != 0) {
                            var1 >>= 4;
                        }

                        var8 = var0 * (var1 - this.u_i_j_d) / this.u_as_a_d[0];
                        if (this.u_i_j_d != var1 && var8 == 0) {
                            var8 = var1 >= 0 ? 1 : -1;
                        }

                        if (this.u_i_q != 0) {
                            var8 <<= 1;
                        }
                    }

                    this.u_i_j_d += var8;
                }
            }
        }

        int var9 = this.u_i_g_d;
        if (this.u_i_a_d == 0) {
            if (var9 > 261688) {
                u_i_S = var9 - 261688 - (var9 - 261688 >> 1);
            } else {
                u_i_S = 0;
            }
        }

        if (this.u_i_a_d != 0 && u_i_S > 0) {
            var9 -= u_i_S << 1;
        }

        if ((var2 != 0) && this.u_i_l == 0) {
            int var10 = (UCls_g.u_ai_b_g[this.u_i_m] << 12) / 91;
            int var11 = (var9 << 12) / 91022;
            var1 = (var11 * 1100 >> 12) * var10 >> 12;
            if (this.um_b_131(4) && this.u_i_a_d != 0) {
                this.u_i_o -= var1 * var0 >> 12;
            } else {
                this.u_i_o += var1 * var0 >> 12;
            }

            u_i_Y = var1;
        }

        if (this.u_i_q == 0) {
            if (this.um_b_131(4) && this.u_i_a_d != 0) {
                this.u_i_o = this.u_i_o - (this.u_i_j_d * var0 >> 12);
            } else {
                this.u_i_o = this.u_i_o + (this.u_i_j_d * var0 >> 12);
            }
        } else if (this.um_b_131(4) && this.u_i_a_d != 0) {
            this.u_i_o = this.u_i_o - ((this.u_i_j_d >> 1) * var0 >> 12);
        } else {
            this.u_i_o = this.u_i_o + ((this.u_i_j_d >> 1) * var0 >> 12);
        }

        this.u_i_E = (var9 * var0 >> 12) / 40;
        var2 = UCls_g.u_ai_c_g[this.u_i_m];
        this.um_e_167(this.u_i_E);
        this.u_i_N = UCls_g.u_ai_c_g[this.u_i_m];
        this.u_z_f = false;
        if (this.u_i_q == 0) {
            boolean var12 = false;
            short var13;
            if ((var13 = UCls_g.u_as_c_g[this.u_i_m]) != 0 && (var13 & '\uf000') == 12288 && (var1 = var13 & 2047) == 0) {
                var12 = true;
            }

            if (var12 || UCls_g.u_ab_a_g[1] > 0 && this.u_i_a_d == 0) {
                this.u_i_P = 3145728;
                this.u_i_q = (this.u_i_P >> 12) * var0 >> 12;
                this.u_i_I = this.u_i_q;
            }

            if ((var1 = var2 - this.u_i_N) > 22) {
                this.u_i_P = UCls_b.u_as_a_b[512 - var2 & 2047] * this.u_i_E / var0;
                this.u_i_q = (this.u_i_P >> 12) * var0 >> 12;
                this.u_i_q = this.u_i_q - (UCls_b.u_as_a_b[512 - this.u_i_N & 2047] * this.u_i_p >> 12);
                this.u_i_I = this.u_i_q;
            }
        } else {
            this.u_i_q = this.u_i_q + ((this.u_i_P >> 12) * var0 >> 12);
            this.u_i_q = this.u_i_q - (UCls_b.u_as_a_b[512 - this.u_i_N & 2047] * this.u_i_E >> 12);
            if (this.u_i_q > this.u_i_I) {
                this.u_i_I = this.u_i_q;
            }

            this.u_i_P -= var0 * 2200;
            if (this.u_i_q <= 0) {
                this.u_z_f = true;
                if (this.u_z_c && this.u_i_g_d > 0 && this.u_i_P < -4915200) {
                    this.u_i_P = -this.u_i_P / 4;
                    this.u_i_q = 1;
                } else if (this.u_i_P < -4915200 && this.u_i_N == 0) {
                    this.u_i_P = -(this.u_i_P / 3);
                    this.u_i_q = 1;
                } else {
                    this.u_i_P = 0;
                    this.u_i_q = 0;
                }
            }
        }

        UCls_d var14;
        (var14 = this).u_i_t = 0;
        var1 = var14.u_i_o - var14.u_as_a_d[6 + var14.u_i_k_d];
        var2 = var14.u_i_o + var14.u_as_a_d[6 - var14.u_i_k_d];
        var0 = var14.um_b_125();
        if (var1 < var0) {
            var14.uu_i_Q = 1;
            if (var2 < var0) {
                var14.u_i_t = 2;
            } else {
                var14.u_i_t = 1;
            }
        }

        var0 = var14.um_c_143();
        if (var2 > var0) {
            var14.uu_i_Q = 2;
            if (var1 > var0) {
                var14.u_i_t = 2;
                return;
            }

            var14.u_i_t = 1;
        }
    }

    private int um_b_125() {
        int var0 = UCls_g.u_ab_b_g[this.u_i_m] >> 2 & 3;
        return -UCls_g.u_i_j_g + var0 * UCls_g.u_i_l_g;
    }

    private int um_c_143() {
        int var0 = UCls_g.u_ab_b_g[this.u_i_m] >> 4 & 3;
        return UCls_g.u_i_j_g - var0 * UCls_g.u_i_l_g;
    }

    private void um_g_178() {
        this.u_i_l = 0;
        this.u_z_d = false;
        this.u_z_e = false;
    }

    private void um_k_194(int var0) {
        if (this.u_i_g_d >= 102400
            && !this.u_z_b_d
            && UCls_g.u_z_e_g
            && this.u_i_q <= 0
            && this.u_i_l == 0
            && (UCls_g.u_ai_b_g[this.u_i_m] <= 0 || var0 != 2)
            && (UCls_g.u_ai_b_g[this.u_i_m] >= 0 || var0 != 1)) {
            this.u_i_l = var0;
            this.u_z_d = true;
            this.u_z_e = false;
            this.u_i_j_d = 0;
        }
    }

    final void um_f_174(int var0) {
        if (this.u_z_c) {
            if (this.u_i_u > var0) {
                this.u_i_u -= var0;
            } else {
                this.u_i_u = 0;
            }

            if (this.u_i_a_d == 0) {
                this.u_i_g_d = this.u_i_g_d + (Math.min(Math.max(var0 * 3 >> 1, 0), 4096) * (0 - this.u_i_g_d) >> 12);
                this.u_i_j_d = this.u_i_j_d + (Math.min(Math.max(var0 * 3 >> 1, 0), 4096) * (0 - this.u_i_j_d) >> 12);
                if (this.u_i_g_d < 11377 && Math.abs(this.u_i_j_d) < 50 && this.u_i_q == 0 && this.u_i_u == 0 && !UCls_g.u_z_c_g) {
                    UCls_g.u_z_f_g = true;
                    UCls_g.u_i_d_g = 819;
                    UCls_g.um_a_44(104, 100);
                    return;
                }
            } else if (!UCls_g.u_z_c_g) {
                if ((var0 = (UCls_g.u_od_a_g.u_i_g_d * 28 >> 5) - 5688) < this.u_i_g_d) {
                    this.u_i_g_d = var0;
                }

                if (this.u_i_g_d <= 0) {
                    this.u_i_g_d = 0;
                    this.u_i_j_d = 0;
                }

                if (this.um_a_73(UCls_g.u_od_a_g) < -1024) {
                    this.u_z_b_d = false;
                    this.u_z_c = false;
                    if (this.u_i_a_d == 1) {
                        this.um_a_108(true, true);
                        return;
                    }
                }
            }
        } else if (this.u_i_u > 0) {
            this.u_i_u -= var0;
            if (this.u_i_u <= 0) {
                this.u_z_b_d = false;
                if (this.u_i_a_d != 0) {
                    this.u_i_k_d = 0;
                }
            }
        }
    }

    public final boolean um_b_131(int var0) {
        return this.u_ai_h_d[var0] > 0;
    }

    private void um_l_197(int var0) {
        if (this.u_ai_h_d[var0] > 0) {
            this.u_ai_h_d[var0]--;
        }
    }

    public final void um_g_182(int var0) {
        switch (this.u_i_ad) {
            case 0:
                if (!this.u_z_a_d) {
                    return;
                }

                var0 = um_a_54(UCls_g.u_od_c.u_i_r, UCls_g.u_od_c.u_i_m, UCls_g.u_od_c.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p);
                int var1 = um_a_54(UCls_g.u_od_b_g.u_i_r, UCls_g.u_od_b_g.u_i_m, UCls_g.u_od_b_g.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p);
                if (var0 * var1 > 0) {
                    if (var0 < 0) {
                        this.u_od_a = null;
                    } else if (var0 > 0) {
                        if (var0 > var1) {
                            this.u_od_a = UCls_g.u_od_b_g;
                        } else {
                            this.u_od_a = UCls_g.u_od_c;
                        }
                    } else {
                        this.u_od_a = null;
                    }
                } else if (var0 * var1 < 0) {
                    if (var0 > 0) {
                        this.u_od_a = UCls_g.u_od_c;
                    } else {
                        this.u_od_a = UCls_g.u_od_b_g;
                    }
                }

                try {
                    this.um_e_167(2048);
                    UCls_d var2 = this;
                    UCls_d var3 = this;
                    UCls_d[] var4 = UCls_g.u_aod_a;
                    UCls_d var5 = null;
                    int var6 = 0;

                    while (true) {
                        if (var6 < var4.length) {
                            if (var4[var6].u_z_a_d) {
                                var6++;
                                continue;
                            }

                            var5 = var4[var6];
                        }

                        if (var5 != null) {
                            var5.u_i_a_d = 6;
                            var5.u_i_ad = 12;
                            var5.u_i_ae = var3.u_i_af;
                            var5.u_i_g_d = 0;
                            var5.u_i_h_d = 0;
                            var5.u_z_a_d = true;
                            var5.u_i_q = var3.u_i_q;
                            var5.u_i_o = var3.u_i_o;
                            var5.u_i_p = var3.u_i_p;
                            var5.u_i_m = var3.u_i_m;
                            var5.u_od_a = null;
                            var5.u_od_b = var2;
                            var5.u_i_r = var3.u_i_r;
                        }
                        break;
                    }
                } catch (Exception e) {
                }

                if (this.u_od_b != UCls_g.u_od_a_g) {
                    var0 = um_a_54(UCls_g.u_od_a_g.u_i_r, UCls_g.u_od_a_g.u_i_m, UCls_g.u_od_a_g.u_i_p, this.u_i_s, this.u_i_n, this.u_i_H);
                    var1 = um_a_54(UCls_g.u_od_a_g.u_i_r, UCls_g.u_od_a_g.u_i_m, UCls_g.u_od_a_g.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p);
                    if (var0 * var1 <= 0) {
                        this.u_z_a_d = false;
                    }
                }

                if (this.u_od_a == null) {
                    if (Math.abs(um_a_54(this.u_od_b.u_i_r, this.u_od_b.u_i_m, this.u_od_b.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p)) > 15360) {
                        this.u_z_a_d = false;
                    }

                    return;
                }

                var0 = um_a_54(this.u_od_a.u_i_r, this.u_od_a.u_i_m, this.u_od_a.u_i_p, this.u_i_s, this.u_i_n, this.u_i_H);
                var1 = um_a_54(this.u_od_a.u_i_r, this.u_od_a.u_i_m, this.u_od_a.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p);
                if (var0 * var1 <= 0) {
                    this.u_z_a_d = false;
                    if (!this.u_od_a.um_b_131(7)) {
                        this.u_od_a.um_r_210();
                        this.u_od_a.um_t_212();
                        this.u_od_a.um_s_210();
                    } else {
                        this.u_od_b.um_r_210();
                        this.u_od_b.um_t_212();
                        this.u_od_b.um_s_210();
                    }
                } else {
                    Math.abs(var1);
                    Math.abs(var0);
                    if (this.u_od_b == UCls_g.u_od_a_g) {
                        if ((var0 = (this.u_od_a.u_i_o - this.u_i_o) / 3) > 50) {
                            this.u_i_o += 50;
                        } else if (var0 < -50) {
                            this.u_i_o -= 50;
                        }
                    } else {
                        this.u_i_o = this.u_i_o + (this.u_od_a.u_i_o - this.u_i_o) / 3;
                    }

                    if (this.u_od_a.u_i_o - this.u_i_o < 20) {
                        this.u_i_o = this.u_od_a.u_i_o;
                    }
                }

                if ((var0 = (this.u_i_m - UCls_g.u_od_a_g.u_i_m + UCls_g.u_i_m_g) % UCls_g.u_i_m_g) < 16 || UCls_g.u_i_m_g - var0 < 16) {
                    return;
                }

                this.u_z_a_d = false;
                if (!this.u_od_a.um_b_131(7)) {
                    this.u_od_a.um_r_210();
                    this.u_od_a.um_t_212();
                    this.u_od_a.um_s_210();
                } else {
                    this.u_od_b.um_r_210();
                    this.u_od_b.um_t_212();
                    this.u_od_b.um_s_210();
                }
                break;
            case 1:
                this.um_h_183();
                return;
            case 2:

                try {
                    this.um_j_190();
                    break;
                } catch (Exception e2) {
                    this.u_z_a_d = false;
                    return;
                }
            case 3:
                this.um_k_193();
                return;
            case 4:
                this.um_m_198();
                return;
            case 5:
                this.um_v_216();
                return;
            case 6:
                this.um_x_220();
                return;
            case 7:
                if (this.u_z_a_d) {
                    this.u_i_m = this.u_od_b.u_i_m;
                    this.u_i_o = this.u_od_b.u_i_o;
                    this.u_i_p = this.u_od_b.u_i_p + u_ai_l[this.u_i_ak];
                    this.u_i_q = this.u_od_b.u_i_q + u_ai_k[this.u_i_ak];
                    this.u_i_I = this.u_od_b.u_i_I;

                    while (this.u_i_p >= 1024) {
                        this.u_i_p -= 1024;
                        this.u_i_m++;
                        if (this.u_i_m >= UCls_g.u_i_m_g) {
                            this.u_i_m = this.u_i_m - UCls_g.u_i_m_g;
                        }
                    }

                    this.u_i_ak++;
                    if (this.u_i_ak >= u_ai_l.length) {
                        this.u_i_ak--;
                        this.u_z_a_d = false;
                        this.u_i_al = 1000;
                        return;
                    }

                    if (this.u_od_a != null) {
                        var0 = um_a_54(this.u_od_a.u_i_r, this.u_od_a.u_i_m, this.u_od_a.u_i_p, this.u_i_s, this.u_i_n, this.u_i_H);
                        int var9 = um_a_54(this.u_od_a.u_i_r, this.u_od_a.u_i_m, this.u_od_a.u_i_p, this.u_i_r, this.u_i_m, this.u_i_p);
                        if (var0 * var9 <= 0) {
                            this.u_z_a_d = false;
                            if (!this.u_od_a.um_b_131(7)) {
                                this.u_od_a.um_t_212();
                                this.u_od_a.um_s_210();
                            } else {
                                this.u_od_b.um_t_212();
                                this.u_od_b.um_s_210();
                            }
                        } else {
                            Math.abs(var9);
                            Math.abs(var0);
                            if (this.u_od_b == UCls_g.u_od_a_g) {
                                if ((var0 = (this.u_od_a.u_i_o - this.u_i_o) / 3) > 50) {
                                    this.u_i_o += 50;
                                } else if (var0 < -50) {
                                    this.u_i_o -= 50;
                                }
                            } else {
                                this.u_i_o = this.u_i_o + (this.u_od_a.u_i_o - this.u_i_o) / 3;
                            }

                            if (this.u_od_a.u_i_o - this.u_i_o < 20) {
                                this.u_i_o = this.u_od_a.u_i_o;
                            }
                        }

                        if ((var0 = (this.u_i_m - UCls_g.u_od_a_g.u_i_m + UCls_g.u_i_m_g) % UCls_g.u_i_m_g) >= 16 && UCls_g.u_i_m_g - var0 >= 16) {
                            this.u_z_a_d = false;
                            if (!this.u_od_a.um_b_131(7)) {
                                this.u_od_a.um_t_212();
                                this.u_od_a.um_s_210();
                                return;
                            }

                            this.u_od_b.um_t_212();
                            this.u_od_b.um_s_210();
                        }
                    }
                }
                break;
            case 8:
                this.um_q_206();
                return;
            case 9:
            case 10:
            case 11:
            default:
                break;
            case 12:
                if (this.u_i_ae <= 0) {
                    this.u_z_a_d = false;
                    return;
                }

                this.u_i_ae--;
                break;
            case 13:
                if (!this.u_z_a_d) {
                    return;
                }

                if (this.u_z_j) {
                    this.u_i_m = this.u_od_b.u_i_m;
                    this.u_i_o = this.u_od_b.u_i_o;
                    this.u_i_p = this.u_od_b.u_i_p;
                    this.u_i_q = this.u_i_q - this.u_od_b.u_i_q;
                    return;
                }

                if (this.u_od_a != null) {
                    this.u_i_m = this.u_od_a.u_i_m;
                    this.u_i_o = this.u_od_a.u_i_o;
                    this.u_i_p = this.u_od_a.u_i_p;
                    this.u_i_q -= 248;
                    this.u_i_I = this.u_od_a.u_i_I;
                    if (this.u_z_j || this.u_i_q >= 0) {
                        return;
                    }

                    if (!this.u_od_a.um_b_131(7)) {
                        this.u_od_a.um_l_198();
                    } else {
                        this.u_od_b.um_l_198();
                    }

                    this.u_z_a_d = false;
                } else {
                    this.u_z_a_d = false;
                }
        }
    }

    private void um_b_139(UCls_d var0) {
        this.u_i_ak = 0;
        UCls_d[] var1 = UCls_g.u_aod_a;
        UCls_d var2 = null;

        for (int var3 = 0; var3 < var1.length; var3++) {
            if (!var1[var3].u_z_a_d) {
                var2 = var1[var3];
                break;
            }
        }

        if (var2 != null) {
            var2.u_z_j = true;
            var2.u_i_a_d = 6;
            var2.u_i_ad = 13;
            var2.u_i_ak = this.u_i_K;
            var2.u_i_g_d = this.u_i_h_d;
            var2.u_i_h_d = this.u_i_h_d;
            var2.u_z_a_d = true;
            var2.u_i_q = this.u_i_q;
            var2.u_i_o = this.u_i_o;
            var2.u_i_p = this.u_i_p;
            var2.u_i_m = this.u_i_m;
            var2.u_i_r = this.u_i_r;
            var2.u_od_a = null;
            var2.u_od_b = this;
            var2.u_od_a = var0;
            if (this != UCls_g.u_od_a_g) {
                var2.u_z_j = false;
                var2.u_i_q = 1800;
                var2.u_i_ak = 0;
            }
        }
    }

    private void um_h_183() {
        try {
            if (!UCls_b.um_a_41(0) && UCls_g.u_i_a_g == 100 && this == UCls_g.u_od_a_g) {
                UCls_b.um_a_49(5, 0, 1);
            }
        } catch (Exception e) {
        }

        this.um_l_197(1);
        byte var1 = 1;
        if (this.u_ai_h_d[var1] > 3) {
            if (this == UCls_g.u_od_a_g) {
                this.u_i_g_d = UCls_g.u_od_a_g.u_i_h_d;
            } else {
                this.u_i_g_d = UCls_g.u_od_a_g.u_i_h_d * 80 / 100;
            }
        } else {
            label37: {
                var1 = 1;
                if (this.u_ai_h_d[var1] <= 3) {
                    var1 = 1;
                    if (this.u_ai_h_d[var1] > 0) {
                        this.u_i_g_d = this.u_i_g_d - (this.u_i_g_d >> 2);
                        break label37;
                    }
                }

                var1 = 1;
                if (this.u_ai_h_d[var1] <= 0) {
                    var1 = 1;
                    this.u_ai_h_d[var1] = 0;
                    UCls_b.um_f_174(0);
                }
            }
        }

        if (UCls_g.u_i_b_g == 5 && UCls_g.u_i_A_g == 2) {
            this.u_i_g_d = 0;
        }
    }

    private void um_j_190() {
        if (this.u_z_a_d) {
            this.u_i_m = this.u_od_b.u_i_m;
            this.u_i_o = this.u_od_b.u_i_o;
            this.u_i_p = this.u_od_b.u_i_p + u_ai_j[this.u_i_ak > u_ai_j.length - 1 ? u_ai_j.length - 1 : this.u_i_ak];
            this.u_i_q = this.u_od_b.u_i_q + u_ai_i_d[this.u_i_ak > u_ai_i_d.length - 1 ? u_ai_i_d.length - 1 : this.u_i_ak];
            this.u_i_I = this.u_od_b.u_i_I;

            while (this.u_i_p >= 1024) {
                this.u_i_p -= 1024;
                this.u_i_m++;
                if (this.u_i_m >= UCls_g.u_i_m_g) {
                    this.u_i_m = this.u_i_m - UCls_g.u_i_m_g;
                }
            }

            this.u_i_ak++;
            if (this.u_i_ak >= u_ai_j.length && this.u_i_al <= 0) {
                this.u_i_ak--;
                if (UCls_g.u_od_c != null
                    && this.u_od_b != UCls_g.u_od_c
                    && (Math.abs(UCls_g.u_od_c.u_i_m - this.u_i_m) <= 2 || Math.abs(UCls_g.u_od_c.u_i_m - this.u_i_m) >= UCls_g.u_i_m_g - 2)) {
                    if (!UCls_g.u_od_c.um_b_131(7)) {
                        UCls_g.u_od_c.um_t_212();
                        UCls_g.u_od_c.um_s_210();
                    } else {
                        try {
                            if (UCls_g.u_od_a_g != null && this.u_od_b == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                UCls_b.um_a_49(15, 0, 1);
                            }
                        } catch (Exception e) {
                        }

                        this.u_od_b.um_t_212();
                        this.u_od_b.um_s_210();
                    }
                }

                if (UCls_g.u_od_b_g != null
                    && this.u_od_b != UCls_g.u_od_b_g
                    && (Math.abs(UCls_g.u_od_b_g.u_i_m - this.u_i_m) <= 2 || Math.abs(UCls_g.u_od_b_g.u_i_m - this.u_i_m) >= UCls_g.u_i_m_g - 2)) {
                    if (!UCls_g.u_od_b_g.um_b_131(7)) {
                        UCls_g.u_od_b_g.um_t_212();
                        UCls_g.u_od_b_g.um_s_210();
                    } else {
                        try {
                            if (UCls_g.u_od_a_g != null && this.u_od_b == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                UCls_b.um_a_49(15, 0, 1);
                            }
                        } catch (Exception e2) {
                        }

                        this.u_od_b.um_t_212();
                        this.u_od_b.um_s_210();
                    }
                }

                if (UCls_g.u_od_a_g != null
                    && this.u_od_b != UCls_g.u_od_a_g
                    && (Math.abs(UCls_g.u_od_a_g.u_i_m - this.u_i_m) <= 2 || Math.abs(UCls_g.u_od_a_g.u_i_m - this.u_i_m) >= UCls_g.u_i_m_g - 2)) {
                    if (UCls_g.u_od_a_g.um_b_131(7)) {
                        UCls_g.u_od_a_g.um_t_212();
                        UCls_g.u_od_a_g.um_s_210();

                        try {
                            if (UCls_g.u_od_a_g != null && this.u_od_b == UCls_g.u_od_a_g && !UCls_b.um_a_41(0)) {
                                UCls_b.um_a_49(15, 0, 1);
                            }
                        } catch (Exception e3) {
                        }
                    } else {
                        this.u_od_b.um_t_212();
                        this.u_od_b.um_s_210();
                    }
                }

                this.u_i_al = 1000;
            }
        }
    }

    private void um_k_193() {
        this.um_l_197(4);
        byte var0 = 4;
        if (this.u_ai_h_d[var0] <= 0) {
            var0 = 4;
            this.u_ai_h_d[var0] = 0;
        }
    }

    private void um_k_195() {
        int var0 = this.u_i_J;
        int var1 = this.u_i_K;
        int var2 = this.u_i_M;
        if (this == UCls_g.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = ((var4 = (images = UCls_g.u_aaimage_a_g[UCls_g.u_i_o_g + 3]).length) - 1) * var2 - 1 >> 12;
        byte var6 = 0;
        if (var5 > var4 - 2) {
            var5 = var4 - 2;
        } else if (var5 < 0) {
            var5 = 0;
        }

        if (var5 == 0) {
            var6 = 5;
        } else if (var5 == 1) {
            var6 = 10;
        } else if (var5 == 2) {
            var6 = 15;
        } else {
            var6 = 20;
        }

        UCls_g.um_a_52(UCls_g.u_i_o_g + 3, var2, var0, var1 - var6 - 40, 0);
    }

    private void um_l_198() {
        if (!this.um_b_131(3) && !this.um_b_131(1)) {
            byte var0 = 30;
            byte var1 = 4;
            this.u_ai_h_d[var1] = var0;
        }
    }

    private void um_m_198() {
        this.um_l_197(7);
        byte var0 = 7;
        if (this.u_ai_h_d[var0] <= 0) {
            var0 = 7;
            this.u_ai_h_d[var0] = 0;
        }
    }

    private void um_n_202() {
        int var0 = this.u_i_J;
        int var1 = this.u_i_K;
        int var2 = this.u_i_M;
        if (this == UCls_g.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4 = (images = UCls_g.u_aaimage_a_g[UCls_g.u_i_o_g + 4]).length;
        UCls_g.u_graphics_a.setColor(3182847);
        if ((var2 = var4 * var2 - 1 >> 12) > var4 - 2) {
            var2 = var4 - 2;
        } else if (var2 < 0) {
            var2 = 0;
        }

        int var5;
        int var6 = ((var5 = this.u_ai_h_d[7]) << 1) / 3;
        UCls_g.u_graphics_a
            .drawArc(var0 - var2 * 2 * (9 - var6 % 10), var1 - var2 * 2 * (9 - var6 % 10), var2 * 4 * (9 - var6 % 10), var2 * 4 * (9 - var6 % 10), 0, 360);
        UCls_g.u_graphics_a
            .drawArc(
                var0 - var2 * 2 * (9 - var6 % 10) - 5,
                var1 - var2 * 2 * (9 - var6 % 10) - 5,
                var2 * 4 * (9 - var6 % 10) + 10,
                var2 * 4 * (9 - var6 % 10) + 10,
                0,
                360
            );
        UCls_g.u_graphics_a
            .drawArc(
                var0 - var2 * 2 * (9 - var6 % 10) - 10,
                var1 - var2 * 2 * (9 - var6 % 10) - 10,
                var2 * 4 * (9 - var6 % 10) + 20,
                var2 * 4 * (9 - var6 % 10) + 20,
                0,
                360
            );
    }

    private void um_o_202() {
        this.um_l_197(6);
        byte var0 = 6;
        if (this.u_ai_h_d[var0] > 0 && UCls_g.u_ab_a_g[15] <= 0 && UCls_g.u_ab_a_g[6] <= 0) {
            var0 = 6;
            this.u_i_B = this.u_ai_h_d[var0] % 8;
            this.um_d_156();

            try {
                if (!UCls_b.um_a_41(0) && UCls_g.u_i_a_g == 100 && this == UCls_g.u_od_a_g && !UCls_g.u_z_c_g) {
                    UCls_b.um_a_49(9, 0, 1);
                }
            } catch (Exception e) {
            }
        } else {
            var0 = 6;
            if (this.u_ai_h_d[var0] > 0) {
                UCls_g.u_ab_a_g[15] = 0;
                UCls_g.u_ab_a_g[6] = 0;
            }

            var0 = 6;
            this.u_ai_h_d[var0] = 0;
            this.u_i_B = this.um_d_156();

            try {
                if (UCls_b.u_ai_a_b[0] == 9) {
                    UCls_b.um_i_190(0);
                }
            } catch (Exception e2) {
            }
        }
    }

    private void um_p_204() {
        byte var0 = -1;
        if (this.u_i_B == 0) {
            var0 = u_b_e;
        }

        if (this.u_i_B == 1) {
            var0 = u_b_i;
        }

        if (this.u_i_B == 2) {
            var0 = u_b_h;
        }

        if (this.u_i_B == 3) {
            var0 = u_b_g;
        }

        if (this.u_i_B == 4) {
            var0 = u_b_f;
        }

        if (this.u_i_B == 5) {
            var0 = u_b_d;
        }

        if (this.u_i_B == 6) {
            var0 = u_b_c;
        }

        if (this.u_i_B == 7) {
            var0 = 0;
        }

        if (var0 != -1) {
            u_oa_a.um_b_129(0);
            int var1 = u_oa_a.um_c_146(0);
            int var2 = UCls_g.u_aoa_a[19].um_b_129(23);
            int var3 = UCls_g.u_aoa_a[19].um_c_146(23);
            UCls_g.u_aoa_a[19].um_a_94(UCls_g.u_graphics_a, 23, var2 >> 1, 320 - var1 - var3 + 10, 0);
            UCls_g.u_aoa_a[19].um_a_94(UCls_g.u_graphics_a, var0, var2 >> 1, 320 - var1 - var3 + 10, 0);
        }
    }

    private int um_d_156() {
        this.u_i_B = UCls_b.um_b_133(0, 100000) % 8;
        return this.u_i_B;
    }

    private void um_q_206() {
        this.um_l_197(5);
        this.u_i_g_d = 0;
        byte var0 = 5;
        if (this.u_ai_h_d[var0] <= 0) {
            var0 = 5;
            this.u_ai_h_d[var0] = 0;
        }
    }

    private void um_r_210() {
        if (!this.um_b_131(3) && !this.um_b_131(1)) {
            this.u_i_ac = 0;
        }
    }

    private void um_s_210() {
        if (!this.um_b_131(3) && !this.um_b_131(1)) {
            if (this == UCls_g.u_od_a_g && UCls_g.u_od_a_g.u_i_z != 0) {
                this.u_b_a = 3;
            }
        }
    }

    private void um_t_212() {
        if (!this.um_b_131(3) && !this.um_b_131(1)) {
            this.u_i_ap = u_i_aq;
            this.u_i_g_d >>= 3;
            this.u_i_ar = u_i_as;
        }
    }

    private void um_u_214() {
        if (!this.um_b_131(3) && !this.um_b_131(1)) {
            byte var0 = 2;
            this.u_ai_h_d[var0] = 0;
            byte var1 = 30;
            var0 = 5;
            this.u_ai_h_d[var0] = var1;
        }
    }

    private void um_v_216() {
        this.um_l_197(2);
        byte var0 = 2;
        if (this.u_ai_h_d[var0] > 3) {
            if (this == UCls_g.u_od_a_g) {
                this.u_i_g_d = UCls_g.u_od_a_g.u_i_h_d;
            } else {
                this.u_i_g_d = UCls_g.u_od_a_g.u_i_h_d * 80 / 100;
            }
        } else {
            label25: {
                var0 = 2;
                if (this.u_ai_h_d[var0] <= 3) {
                    var0 = 2;
                    if (this.u_ai_h_d[var0] > 0) {
                        this.u_i_g_d = this.u_i_g_d - (this.u_i_g_d >> 2);
                        break label25;
                    }
                }

                var0 = 2;
                if (this.u_ai_h_d[var0] <= 0) {
                    var0 = 2;
                    this.u_ai_h_d[var0] = 0;
                }
            }
        }

        if (UCls_g.u_i_b_g == 5 && UCls_g.u_i_A_g == 2) {
            this.u_i_g_d = 0;
        }
    }

    private void um_w_220() {
        int var0 = this.u_i_J;
        int var1 = this.u_i_K;
        int var2 = this.u_i_M;
        if (this == UCls_g.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = (var4 = (images = UCls_g.u_aaimage_a_g[UCls_g.u_i_o_g + 5]).length) * var2 - 1 >> 12;
        byte var6 = 0;
        if (var5 > var4 - 1) {
            var5 = var4 - 1;
        } else if (var5 < 0) {
            var5 = 0;
        }

        if (var5 == 0) {
            var6 = 5;
        } else if (var5 == 1) {
            var6 = 10;
        } else if (var5 == 2) {
            var6 = 15;
        } else {
            var6 = 20;
        }

        UCls_g.um_a_52(UCls_g.u_i_o_g + 5, var2, var0, var1 - var6, 0);
    }

    public final void um_h_185(int var0) {
        if (var0 > 0) {
            byte var1 = 5;
            this.u_ai_h_d[var1] = 0;
            int var2 = var0;
            var1 = 2;
            this.u_ai_h_d[var1] = var2;
        }
    }

    private void um_w_218() {
        byte var0 = 5;
        this.u_ai_h_d[var0] = 0;
        byte var1 = 30;
        var0 = 2;
        this.u_ai_h_d[var0] = var1;
    }

    private void um_x_220() {
        this.um_l_197(3);
        byte var0 = 3;
        if (this.u_ai_h_d[var0] <= 0) {
            var0 = 3;
            this.u_ai_h_d[var0] = 0;
        }
    }

    private void um_z_226() {
        int var0 = this.u_i_J;
        int var1 = this.u_i_K;
        int var2 = this.u_i_M;
        if (this == UCls_g.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = (var4 = (images = UCls_g.u_aaimage_a_g[UCls_g.u_i_o_g + 6]).length) * var2 - 1 >> 12;
        byte var6 = 0;
        if (var5 > var4 - 1) {
            var5 = var4 - 1;
        } else if (var5 < 0) {
            var5 = 0;
        }

        if (var5 == 0) {
            var6 = 5;
        } else if (var5 == 1) {
            var6 = 10;
        } else if (var5 == 2) {
            var6 = 15;
        } else {
            var6 = 20;
        }

        UCls_g.um_a_52(UCls_g.u_i_o_g + 6, var2, var0, var1 - var6, 0);
    }

    private void um_m_201(int var0) {
        this.u_i_ad = var0;
        switch (this.u_i_ad) {
            case 0:
                UCls_d[] var1 = UCls_g.u_aod_a;
                UCls_d var2 = null;

                for (int var3 = 0; var3 < var1.length; var3++) {
                    if (!var1[var3].u_z_a_d) {
                        var2 = var1[var3];
                        break;
                    }
                }

                if (var2 == null) {
                    return;
                }

                var2.u_i_a_d = 6;
                var2.u_i_ad = 0;
                var2.u_i_g_d = this.u_i_h_d << 1;
                var2.u_i_h_d = this.u_i_h_d << 1;
                var2.u_z_a_d = true;
                var2.u_i_q = this.u_i_q;
                var2.u_i_o = this.u_i_o;
                var2.u_i_p = this.u_i_p;
                var2.u_i_m = (this.u_i_m + 1) % UCls_g.u_i_m_g;
                var2.u_od_a = null;
                var2.u_od_b = this;
                var2.u_i_r = this.u_i_r;
                var1 = null;
                UCls_d var4 = null;
                UCls_d var5;
                if (this == UCls_g.u_od_c) {
                    var5 = UCls_g.u_od_a_g;
                    var4 = UCls_g.u_od_b_g;
                } else if (this == UCls_g.u_od_b_g) {
                    var5 = UCls_g.u_od_a_g;
                    var4 = UCls_g.u_od_c;
                } else {
                    if (this != UCls_g.u_od_a_g) {
                        var2.u_z_a_d = false;
                        System.out.println("trigger rocket error master");
                        break;
                    }

                    var5 = UCls_g.u_od_b_g;
                    var4 = UCls_g.u_od_c;
                }

                int var6 = this.um_a_73(var5) - 1024;
                int var7 = this.um_a_73(var4) - 1024;
                if (var6 < 0 && var7 < 0) {
                    if (var6 < var7) {
                        var2.u_od_a = var5;
                    } else {
                        var2.u_od_a = var4;
                    }
                } else {
                    label256: {
                        if (var6 <= 0 || var7 <= 0) {
                            if (var6 < 0 && var7 > 0) {
                                var2.u_od_a = var5;
                                break label256;
                            }

                            if (var6 > 0 && var7 < 0) {
                                var2.u_od_a = var4;
                                break label256;
                            }
                        }

                        var2.u_od_a = null;
                    }
                }

                if (var2.u_od_a != UCls_g.u_od_a_g && (this == UCls_g.u_od_a_g || UCls_g.u_i_p_g == UCls_g.u_i_n_g || UCls_b.um_b_133(0, 300) % 2 != 1)) {
                    return;
                }

                if (var2.u_od_a == UCls_g.u_od_a_g) {
                    var2.u_z_a_d = false;
                }

                UCls_g.u_od_a_g.u_i_ah = 0;
                UCls_g.u_od_a_g.u_i_ai = UCls_b.um_b_133(0, 2 * (UCls_g.u_i_j_g + UCls_g.u_i_k_g)) - (UCls_g.u_i_j_g + UCls_g.u_i_k_g);
                UCls_g.u_od_a_g.u_i_aj = 2 * (UCls_g.u_i_j_g + UCls_g.u_i_k_g) / u_i_ag;
                return;
            case 1:
                UCls_d var8;
                UCls_d var9 = var8 = this;
                byte var10 = 60;
                byte var11 = 1;
                var9.u_ai_h_d[var11] = var10;
                var11 = 3;
                var8.u_ai_h_d[var11] = 0;
                var11 = 4;
                var8.u_ai_h_d[var11] = 0;
                if (var8 != UCls_g.u_od_a_g) {
                    return;
                }

                try {
                    if (!UCls_b.um_a_41(0)) {
                        UCls_b.um_a_49(5, 0, 1);
                    }
                    break;
                } catch (Exception e) {
                    return;
                }
            case 2:
                UCls_d var13;
                (var13 = this).u_i_al = 0;
                var13.u_i_ak = 0;
                UCls_d[] var14 = UCls_g.u_aod_a;
                UCls_d var15 = null;

                for (int var16 = 0; var16 < var14.length; var16++) {
                    if (!var14[var16].u_z_a_d) {
                        var15 = var14[var16];
                        break;
                    }
                }

                if (var15 != null) {
                    var15.u_z_j = true;
                    var15.u_i_a_d = 6;
                    var15.u_i_ad = 2;
                    var15.u_i_ak = var13.u_i_K;
                    var15.u_i_g_d = var13.u_i_h_d;
                    var15.u_i_h_d = var13.u_i_h_d;
                    var15.u_z_a_d = true;
                    var15.u_i_q = var13.u_i_q;
                    var15.u_i_o = var13.u_i_o;
                    var15.u_i_p = var13.u_i_p;
                    var15.u_i_m = var13.u_i_m;
                    var15.u_i_r = var13.u_i_r;
                    var15.u_od_b = var13;
                    var15.u_i_ak = 0;
                }

                return;
            case 3:
                if (this == UCls_g.u_od_a_g) {
                    this.um_b_139(UCls_g.u_od_c);
                    this.um_b_139(UCls_g.u_od_b_g);
                    return;
                }

                if (this == UCls_g.u_od_c) {
                    this.um_b_139(UCls_g.u_od_a_g);
                    this.um_b_139(UCls_g.u_od_b_g);
                    return;
                }

                if (this == UCls_g.u_od_b_g) {
                    this.um_b_139(UCls_g.u_od_a_g);
                    this.um_b_139(UCls_g.u_od_c);
                    return;
                }
                break;
            case 4:
                UCls_d var17;
                UCls_d var18 = var17 = this;
                byte var19 = 30;
                byte var20 = 7;
                var18.u_ai_h_d[var20] = var19;
                if (var17 != UCls_g.u_od_a_g) {
                    return;
                }

                try {
                    UCls_b.um_a_49(14, 0, 1);
                    break;
                } catch (Exception e2) {
                    return;
                }
            case 5:
                this.um_w_218();
                return;
            case 6:
                UCls_d var22;
                UCls_d var23 = var22 = this;
                byte var24 = 30;
                byte var25 = 3;
                var23.u_ai_h_d[var25] = var24;
                var25 = 1;
                var22.u_ai_h_d[var25] = 0;
                if (var22 != UCls_g.u_od_a_g) {
                    return;
                }

                try {
                    UCls_b.um_a_49(13, 0, 1);
                    break;
                } catch (Exception e3) {
                    return;
                }
            case 7:
                UCls_d var27;
                (var27 = this).u_i_al = 0;
                var27.u_i_ak = 0;
                UCls_d[] var28 = UCls_g.u_aod_a;
                UCls_d var29 = null;

                for (int var30 = 0; var30 < var28.length; var30++) {
                    if (!var28[var30].u_z_a_d) {
                        var29 = var28[var30];
                        break;
                    }
                }

                if (var29 != null) {
                    var29.u_z_j = true;
                    var29.u_i_a_d = 6;
                    var29.u_i_ad = 7;
                    var29.u_i_ak = var27.u_i_K;
                    var29.u_i_g_d = var27.u_i_h_d;
                    var29.u_i_h_d = var27.u_i_h_d;
                    var29.u_z_a_d = true;
                    var29.u_i_q = var27.u_i_q;
                    var29.u_i_o = var27.u_i_o;
                    var29.u_i_p = var27.u_i_p;
                    var29.u_i_m = var27.u_i_m;
                    var29.u_i_r = var27.u_i_r;
                    var29.u_od_b = var27;
                    var29.u_i_ak = 0;
                    var28 = null;
                    UCls_d var31 = null;
                    UCls_d var32;
                    if (var27 == UCls_g.u_od_c) {
                        var32 = UCls_g.u_od_a_g;
                        var31 = UCls_g.u_od_b_g;
                    } else if (var27 == UCls_g.u_od_b_g) {
                        var32 = UCls_g.u_od_a_g;
                        var31 = UCls_g.u_od_c;
                    } else {
                        if (var27 != UCls_g.u_od_a_g) {
                            var29.u_z_a_d = false;
                            System.out.println("trigger rocket error master");
                            return;
                        }

                        var32 = UCls_g.u_od_b_g;
                        var31 = UCls_g.u_od_c;
                    }

                    int var33 = var27.um_a_73(var32) - 1024;
                    int var34 = var27.um_a_73(var31) - 1024;
                    if (var33 < 0 && var34 < 0) {
                        if (var33 < var34) {
                            var29.u_od_a = var32;
                        } else {
                            var29.u_od_a = var31;
                        }
                    } else {
                        label254: {
                            if (var33 <= 0 || var34 <= 0) {
                                if (var33 < 0 && var34 > 0) {
                                    var29.u_od_a = var32;
                                    break label254;
                                }

                                if (var33 > 0 && var34 < 0) {
                                    var29.u_od_a = var31;
                                    break label254;
                                }
                            }

                            var29.u_od_a = null;
                        }
                    }

                    if (var29.u_od_a == UCls_g.u_od_a_g || var27 != UCls_g.u_od_a_g && UCls_g.u_i_p_g != UCls_g.u_i_n_g && UCls_b.um_b_133(0, 300) % 2 == 1) {
                        if (var29.u_od_a == UCls_g.u_od_a_g) {
                            var29.u_z_a_d = false;
                        }

                        UCls_g.u_od_a_g.u_i_ai = UCls_b.um_b_133(0, 2 * (UCls_g.u_i_j_g + UCls_g.u_i_k_g)) - (UCls_g.u_i_j_g + UCls_g.u_i_k_g);
                        UCls_g.u_od_a_g.u_i_aj = 2 * (UCls_g.u_i_j_g + UCls_g.u_i_k_g) / u_i_ag;
                    }
                }
                break;
            case 8:
                this.um_s_210();
                this.um_u_214();
                return;
        }
    }
}
