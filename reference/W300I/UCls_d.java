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
    int u_i_h_d;
    int u_i_i_d;
    int u_i_j_d;
    int u_i_k_d;
    int u_i_l;
    int u_i_m;
    int u_i_n;
    int u_i_o;
    int u_i_p;
    boolean u_z_b_d;
    boolean u_z_c_d;
    int u_i_q;
    int u_i_r;
    int u_i_s;
    int u_i_t;
    int u_i_u;
    int u_i_v;
    int u_i_w;
    int u_i_x;
    int u_i_y;
    int u_i_z;
    int u_i_A;
    int u_i_B;
    int u_i_C;
    int u_i_D;
    int u_i_E;
    int u_i_F;
    boolean u_z_d;
    int u_i_G;
    int u_i_H;
    boolean u_z_e;
    int u_i_I;
    boolean u_z_f;
    boolean u_z_g;
    static byte[][] u_aab_a_d;
    static int u_i_J;
    static int u_i_K;
    static int u_i_L;
    static int u_i_M;
    static int u_i_N;
    static int u_i_O;
    static int u_i_P;
    static int u_i_Q;
    static int u_i_R;
    static int u_i_S;
    static int u_i_T;
    static int u_i_U;
    static boolean u_z_h;
    static int u_i_V;
    static int u_i_W;
    static int u_i_X;
    int u_i_Y;
    static int[][] u_aai_a_d;
    static AnimatedSprite u_oa_a = null;
    static int u_i_Z;
    static int u_i_aa;
    static int[] u_ai_c_d = new int[5];
    static int[] u_ai_d_d = new int[5];
    static int[] u_ai_e_d = new int[5];
    static int[] u_ai_f_d = new int[5];
    static int u_i_ab = 0;
    static int u_i_ac = 0;
    static boolean u_z_i = false;
    byte u_b_a = 0;
    int[] u_ai_g_d = new int[20];
    int u_i_ad = 1000;
    public int u_i_ae = -1;
    public int u_i_af;
    UCls_d u_od_a;
    UCls_d u_od_b;
    static int u_i_ag = 20;
    int u_i_ah = 100;
    int u_i_ai = 10000;
    int u_i_aj = 0;
    int u_i_ak = 0;
    public int u_i_al = 0;
    static int[] u_ai_h_d = new int[]{0, 0, 0, 0, 0, 0, 0};
    static int[] u_ai_i_d = new int[]{0, 341, 682, 1024, 1365, 1706, 2048};
    static int u_i_am = 0;
    static int u_i_an = 4;
    static int u_i_ao = 100;
    static int u_i_ap = 0;
    public static byte u_b_b = 2;
    public static byte u_b_c = 3;
    public static byte u_b_d = 4;
    public static byte u_b_e = 5;
    public static byte u_b_f = 6;
    public static byte u_b_g = 7;
    public static byte u_b_h = 9;
    int u_i_aq = 0;
    static int u_i_ar = 3;

    UCls_d(int var0) {
        this.u_i_a_d = (byte)var0;
        this.u_ai_a_d = new int[4];
    }

    final void um_a_93(UCls_d var0) {
        this.um_a_67(0, 0, 0, 0);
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

        this.u_i_l = var0.u_i_l;
        this.u_i_c_d = var0.u_i_c_d;
    }

    final boolean um_a_50() throws Exception {
        if (this.u_z_e) {
            return false;
        }

        UCls_d var0 = RacingGame.u_od_a_g;
        if (RacingGame.u_z_n_g) {
            return false;
        }

        if (Math.abs(this.u_i_w - var0.u_i_w) > 100) {
            return false;
        }

        short var1;
        short var2;
        short var3;
        if (this.u_i_a_d == 4 && RacingGame.u_z_G) {
            var1 = 150;
            var2 = 150;
            var3 = 200;
        } else {
            var1 = this.u_as_a_d[6 + this.u_i_n];
            var2 = this.u_as_a_d[6 - this.u_i_n];
            var3 = this.u_as_a_d[9];
        }

        short var4 = var0.u_as_a_d[6 + var0.u_i_n];
        short var5 = var0.u_as_a_d[6 - var0.u_i_n];
        short var6 = var0.u_as_a_d[9];
        int var7 = this.um_a_92(var0);
        int var8 = this.um_b_209(var0);
        short var9 = var6;
        int var10;
        int var11;
        if (var8 > var7) {
            var10 = var7;
            var11 = var8 + var3;
        } else {
            var10 = var8;
            var11 = var7 + var3;
        }

        if (var9 >= var10 && var11 >= 0) {
            int var12 = this.u_i_s - var1;
            int var13 = this.u_i_s + var2;
            int var14;
            int var15;
            if (var0.u_i_s < var0.u_i_t) {
                var14 = var0.u_i_s - var4;
                var15 = var0.u_i_t + var5;
            } else {
                var14 = var0.u_i_t - var4;
                var15 = var0.u_i_s + var5;
            }

            if (var15 < var12 || var13 < var14) {
                return false;
            }

            if (this.u_i_a_d == 4 && RacingGame.u_z_G) {
                this.u_z_e = true;
                switch (this.u_i_E) {
                    case 0:
                    case 1:
                    default:
                        break;
                    case 2:
                        RacingGame.u_i_t_g = RacingGame.u_i_t_g + RacingGame.u_ai_Y[11];
                        RacingGame.u_ai_k_g[13] = RacingGame.u_ai_k_g[13] + RacingGame.u_ai_Y[11];
                        break;
                    case 3:
                        RacingGame.u_i_t_g = RacingGame.u_i_t_g + RacingGame.u_ai_Y[8];
                        RacingGame.u_ai_k_g[13] = RacingGame.u_ai_k_g[13] + RacingGame.u_ai_Y[8];
                        RacingGame.u_ai_y[RacingGame.u_i_bT] = 1;
                }

                this.u_i_D = var0.u_i_s - this.u_i_s;
                this.u_i_l = -this.um_a_92(var0);
                return true;
            } else {
                if (this.u_i_h_d < 0) {
                    var0.um_j_289(3);
                    return true;
                }

                int var16 = this.u_i_s - this.u_i_t;
                int var17 = this.u_i_j_d;
                int var18 = var0.u_i_s - var0.u_i_t;
                int var19 = var0.u_i_j_d;
                int var20 = var16 - var18;
                int var21 = var17 - var19;
                int var22;
                if ((var22 = var20 * var20 + var21 * var21) == 0) {
                    var21 = 1;
                    var22 = 1;
                }

                int var23 = (var20 * var20 << 12) / var22;
                int var24 = (var21 * var21 << 12) / var22;
                int var25;
                if ((var25 = (Math.abs(this.u_i_m - (var0.u_i_m + u_i_Z)) * var23 >> 12) * 2048 >> 12) < 500) {
                    var25 = 500;
                }

                if (var20 < 0) {
                    var25 = -var25;
                }

                int var26 = (Math.abs(this.u_i_g_d - var0.u_i_g_d) * var24 >> 12) * 4096 >> 12;
                if (var21 != 0 && var26 < 11377) {
                    var26 = 11377;
                }

                if (var21 < 0) {
                    var26 = -var26;
                }

                if (var26 < -79644) {
                    var26 = -79644;
                }

                this.u_i_m -= var25;
                var0.u_i_m += var25;
                this.u_i_g_d -= var26;
                var0.u_i_g_d += var26;
                if (var26 < 0 && var0.u_i_g_d > this.u_i_g_d) {
                    this.u_i_g_d = var0.u_i_g_d + 22755;
                }

                boolean var27 = false;
                if (var24 > 1024) {
                    if (this.u_i_s + var2 > var0.u_i_s - var4 && this.u_i_s - var1 < var0.u_i_s + var5) {
                        if (var8 > 0 && var7 < var6) {
                            this.um_e_248(var6 - var7);
                        } else if (var8 < 0 && var7 > 0) {
                            this.um_e_248(-var7);
                        }
                    }
                } else if (var7 >= 0 && var7 <= var6) {
                    if (this.u_i_t < var0.u_i_t) {
                        this.u_i_s = var0.u_i_s - var4 * 2 - var2 * 2;
                    } else {
                        this.u_i_s = var0.u_i_s + var5 * 2 + var1 * 2;
                    }

                    var27 = true;
                }

                if (var0.u_i_f_d == 2) {
                    this.um_k_296(6);
                } else if (var0.u_i_f_d == 3) {
                    this.um_k_296(9);
                } else {
                    this.um_k_296(3);
                }

                int var28 = this.um_a_48();
                if (this.u_i_s < var0.u_i_s) {
                    if (var28 > 0 && var27) {
                        this.um_j_289(2);
                    } else {
                        this.um_j_289(3);
                    }

                    var0.um_j_289(1);
                } else {
                    if (var28 > 0 && var27) {
                        this.um_j_289(1);
                    } else {
                        this.um_j_289(3);
                    }

                    var0.um_j_289(2);
                }

                return true;
            }
        } else {
            return false;
        }
    }

    private void um_i_282(int var0) {
        if (var0 == 3) {
            try {
                if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(11, 0, 1);
                }
            } catch (Exception e) {
            }

            this.um_L_23();
        } else if (var0 == 2) {
            if (this == RacingGame.u_od_a_g && this.u_i_Y != 0 && !this.um_b_201(3) && !this.um_b_201(1)) {
                this.u_b_a = 3;
                this.um_H_15();
                RacingGame.u_i_bo |= 512;
            }

            try {
                if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(10, 0, 1);
                }
            } catch (Exception e2) {
            }

            this.um_J_19();
            this.u_ai_g_d[5] = this.u_ai_g_d[5] >> 2;
        } else if (var0 == 1) {
            if (this != RacingGame.u_od_a_g) {
                this.u_i_ae = this.um_f_256();
                this.um_p_321(this.u_i_ae);
                this.u_i_ae = -1;
            } else {
                if (this.u_i_ae == -1) {
                    this.um_E_9();
                }

                u_i_ao = 0;
                u_i_ap = 16777215;

                try {
                    if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                        GameEngine.um_a_65(-1, 0, 1);
                    }
                } catch (Exception e3) {
                }
            }
        } else if (var0 == 4) {
            try {
                if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(6, 0, 1);
                }
            } catch (Exception e4) {
            }

            this.u_i_Y++;
            if (this == RacingGame.u_od_a_g) {
                u_i_ao = 0;
                u_i_ap = 16776960;
            }

            RacingGame.u_i_bo |= 512;
        } else {
            if (var0 == 5 && this.u_i_w == 0) {
                if (this == RacingGame.u_od_a_g && this.u_i_Y != 0 && !this.um_b_201(3) && !this.um_b_201(1)) {
                    this.u_b_a = 3;
                    RacingGame.u_i_bo |= 512;
                }

                this.um_I_17();
                this.um_H_15();
            }
        }
    }

    final void um_a_49() throws Exception {
        if (!RacingGame.u_z_n_g) {
            if (!this.u_z_f) {
                short var0 = this.u_as_a_d[6 + this.u_i_n];
                short var1 = this.u_as_a_d[6 - this.u_i_n];
                int var2 = this.u_i_s - var0;
                int var3 = this.u_i_s + var1;
                int var4 = this.u_i_r;

                while (var4 != this.u_i_q) {
                    var4 = (var4 + 1) % RacingGame.u_i_aq_g;
                    short var5;
                    int var6 = (var5 = RacingGame.u_as_d_g[var4]) & '\uf000';
                    short var7;
                    int var8 = (var7 = RacingGame.u_as_e_g[var4]) & '\uf000';
                    if (var6 == 28672 && this.u_i_w == 0) {
                        int var9 = var5 & 4095;
                        if (this.u_i_g_d < 227555) {
                            this.u_i_F = var9 * this.u_i_g_d / 227555 << 12;
                        } else {
                            this.u_i_F = var9 << 12;
                        }

                        this.u_i_w = 1;
                    }

                    if (this.u_i_a_d == 0 || this.u_i_a_d == 1) {
                        if ((RacingGame.u_ab_i_g[var4] & 255) == 208 && this.u_i_G != 0) {
                            this.um_j_289(3);
                        }

                        if (var8 == 12288) {
                            int var10 = var7 & 2047;
                            short[] shorts;
                            if ((shorts = RacingGame.u_aas_b[var10]) != null) {
                                int var12 = var7 & 2048;
                                int length = shorts.length;

                                for (byte var14 = 0; var14 < length; var14 += 2) {
                                    int var15 = shorts[var14];
                                    int var16 = shorts[var14 + 1];
                                    if (var12 != 0) {
                                        int var17 = var15;
                                        var15 = -var16;
                                        var16 = -var17;
                                    }

                                    int var18 = var16 - var2;
                                    int var19 = var3 - var15;
                                    if (var18 > 0 && var19 > 0) {
                                        UCls_d var20;
                                        byte var21;
                                        if (var18 < var19) {
                                            this.u_i_s += var18 + 1;
                                            this.u_i_t = this.u_i_s;
                                            var20 = this;
                                            var21 = 1;
                                        } else {
                                            label182: {
                                                if (var19 <= var18) {
                                                    this.u_i_s -= var19 + 1;
                                                    this.u_i_t = this.u_i_s;
                                                    var20 = this;
                                                } else {
                                                    this.um_e_248(-this.u_i_u + (this.u_i_q - var4 << 10));
                                                    var20 = this;
                                                    if (var19 > var18) {
                                                        var21 = 1;
                                                        break label182;
                                                    }
                                                }

                                                var21 = 2;
                                            }
                                        }

                                        var20.um_j_289(var21);
                                    }
                                }
                            }
                        }

                        if (RacingGame.u_z_E && var6 == 4096) {
                            int var22 = var5 & 2047;
                            short var23 = RacingGame.u_as_c_g[var22];
                            int var24;
                            if ((var24 = RacingGame.u_ab_h_g[var22] & 255) != 1 || RacingGame.u_i_as_g != 0) {
                                int var25;
                                if ((var25 = RacingGame.u_ai_u[var24]) == 0) {
                                    return;
                                }

                                RacingGame.u_i_bS = RacingGame.um_b_198(var22);
                                if (RacingGame.u_i_bS == -1 || RacingGame.u_ai_v[RacingGame.u_i_bS] != 0) {
                                    return;
                                }

                                int var26 = var23 - (var25 >> 1);
                                int var27;
                                int var28 = (var27 = var23 + (var25 >> 1)) - var2;
                                int var29 = var3 - var26;
                                if (var28 > 0 && var29 > 0) {
                                    if (var24 != 3 && var24 != 2 && var24 != 0 && var24 != 5) {
                                        RacingGame.u_ai_v[RacingGame.u_i_bS] = 1;
                                    }

                                    this.um_i_282(var24);
                                }
                            }
                        } else if (RacingGame.u_z_G && var6 == 16384) {
                            int var30;
                            RacingGame.u_i_bT = RacingGame.um_c_221(var30 = var5 & 2047);
                            if (RacingGame.u_i_bT == -1 || RacingGame.u_ai_y[RacingGame.u_i_bT] != 0) {
                                return;
                            }

                            int var31 = var5 & 2047;
                            short var32 = RacingGame.u_as_c_g[var31];
                            int var33 = RacingGame.u_ab_h_g[var31] & 255;
                            UCls_d var34;
                            (var34 = RacingGame.u_aod_b[0]).u_z_a_d = true;
                            var34.u_z_e = false;
                            var34.u_i_q = var4;
                            var34.u_i_y = this.u_i_y;
                            if (var34.u_i_q >= RacingGame.u_i_aq_g) {
                                var34.u_i_q = var34.u_i_q - RacingGame.u_i_aq_g;
                                var34.u_i_y++;
                            }

                            var34.u_i_u = 0;
                            var34.u_i_s = var32;
                            var34.u_i_w = RacingGame.u_ai_t[var33];
                            var34.u_i_r = var34.u_i_q;
                            var34.u_i_v = var34.u_i_u;
                            var34.u_i_t = var34.u_i_s;
                            var34.u_i_z = var34.u_i_y;
                            var34.u_i_n = 16 + var33;
                            var34.u_i_E = RacingGame.u_aas_c[var33][1];
                            var34.u_i_l = var4;
                            var34.um_a_50();
                        } else if (var6 == 32768 && this.u_i_w == 0) {
                            this.um_j_289(4);
                        }
                    }
                }

                if (!this.u_z_f && this.u_i_G != 0) {
                    int var35;
                    boolean var36 = (var35 = RacingGame.u_ab_e_g[this.u_i_q] & 3) == 3 || var35 == 1;
                    boolean var37 = var35 == 3 || var35 == 2;
                    if (this.u_i_a_d == 0) {
                        if (this.u_i_H == 1 && var36) {
                            this.u_i_s = this.um_d_232() + var0;
                            this.um_j_289(1);
                        }

                        if (this.u_i_H == 2 && var37) {
                            this.u_i_s = this.um_e_244() - var1;
                            this.um_j_289(2);
                        }
                    }
                }
            }
        }
    }

    private void um_j_289(int var0) {
        if (!this.u_z_f) {
            this.u_z_e = true;
            this.u_z_f = false;
            if (this.u_i_a_d == 0) {
                u_z_i = false;
                this.um_i_280();
            }

            if (var0 == 1) {
                if (this.u_i_a_d == 0) {
                    if (this.u_i_m + u_i_Z < 50) {
                        this.u_i_m = 50 - u_i_Z;
                    }

                    um_a_77(4, 819, false, 10);
                    RacingGame.um_a_55(1638);

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(10, 0, 1);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    this.u_i_n = -1;
                }

                this.u_i_I = 1638;
            } else if (var0 == 2) {
                if (this.u_i_a_d == 0) {
                    if (this.u_i_m + u_i_Z > -50) {
                        this.u_i_m = -50 - u_i_Z;
                    }

                    um_a_77(5, 819, false, 10);
                    RacingGame.um_a_55(1638);

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(10, 0, 1);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    this.u_i_n = 1;
                }

                this.u_i_I = 1638;
            } else if (var0 == 0 && this.u_i_a_d == 0) {
                this.u_z_f = true;
                this.u_i_I = 12288;
                this.u_i_m = (-(this.u_i_s * 2) << 12) / this.u_i_I;
                if (this.u_i_w == 0) {
                    this.u_i_F = GameEngine.randomRange(600, 1000) << 12;
                    this.u_i_w = 1;
                }

                if (this.u_i_a_d == 0) {
                    this.u_i_f_d = 1;
                    RacingGame.u_i_T_g = 6144;
                    u_i_aa = 0;
                    RacingGame.um_a_55(1638);

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(10, 0, 1);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    GameEngine.randomRange(-1, 2);
                    GameEngine.randomRange(-1, 2);
                    RacingGame.um_a_55(2457);

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(10, 0, 1);
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            } else if (var0 == 4) {
                this.u_z_f = false;
                this.u_i_I = 12288;
            } else {
                this.u_i_I = 1638;
            }
        }
    }

    final boolean um_a_56(int var0) {
        int var1;
        if ((var1 = (RacingGame.u_ai_G[var0] * this.u_i_u >> 12) + RacingGame.u_ai_D[var0]) <= 0) {
            return false;
        }

        int var2 = (RacingGame.u_ai_F[var0] * this.u_i_u >> 12) + this.u_i_s + RacingGame.u_ai_C[var0];
        int var3 = (RacingGame.u_ai_H[var0] * this.u_i_u >> 12) + RacingGame.u_ai_E[var0];
        var2 = 64 + var2 * RacingGame.u_i_H_g / var1;
        int var4 = RacingGame.u_i_U_g - var3 * RacingGame.u_i_H_g / var1;
        int var5;
        if (this.u_i_w == 0) {
            var5 = var4;
        } else {
            var3 += this.u_i_w;
            var5 = RacingGame.u_i_U_g - var3 * RacingGame.u_i_H_g / var1;
        }

        int var6 = 2621440 / var1;
        this.u_i_A = var2;
        this.u_i_B = var5;
        this.u_i_C = var6;
        return true;
    }

    final void um_b_195() throws Exception {
        switch (this.u_i_a_d) {
            case 0:
                this.um_a_59(this.u_i_A, this.u_i_B);
                return;
            case 1:
                this.um_b_205(this.u_i_A, this.u_i_B, this.u_i_C);
                return;
            case 6:
                if (this.u_i_af != -1) {
                    this.um_k_294();
                }

                return;
        }
    }

    private static boolean um_a_91(AnimatedSprite sprite, int var1, int var2, int var3, int var4, int var5) {
        boolean var6 = false;
        int var7 = sprite.um_a_52(var1);
        int var8;
        if ((var8 = var4 * var7 / var5) > var7 - 1) {
            var8 = var7 - 1;
            var6 = true;
        }

        sprite.um_a_116(RacingGame.u_graphics_a, var1, var8, var2, var3, 0);
        return var6;
    }

    private void um_a_64(int var0, int var1, int var2) {
        int var3 = this.um_a_92(RacingGame.u_od_a_g);
        if (this.u_i_a_d == 1) {
            RacingGame.u_graphics_a.setColor(16711680);
        } else {
            RacingGame.u_graphics_a.setColor(255);
        }

        if (!RacingGame.u_z_t) {
            if (var3 > -300) {
                boolean var4 = false;
                if (var3 < 1000) {
                    if (var0 >= 128) {
                        var4 = true;
                        RacingGame.um_a_71(116, 134, 116, 122, 128, 128);
                    } else if (var0 <= 0) {
                        var4 = true;
                        RacingGame.um_a_71(12, 134, 12, 122, 0, 128);
                    }
                }

                if (!var4 && this.u_i_a_d == 1) {
                    int var5 = 0 + this.u_i_b_d;
                    if (RacingGame.u_i_aR == this.u_i_b_d) {
                        var5++;
                    }

                    int var6 = RacingGame.u_oa_b.um_b_198(var5);
                    int var7 = RacingGame.u_oa_b.um_c_221(var5);
                    int var8 = var0 - (var6 >> 1);
                    int var9;
                    var9 = (var9 = var1 + (-32 * var2 >> 12)) - var7 - 6;
                    RacingGame.u_oa_b.um_a_115(RacingGame.u_graphics_a, var5, var8, var9, 0);
                    return;
                }
            } else {
                if (var2 > 8192) {
                    var0 = (var0 << 13) / var2;
                }

                RacingGame.um_a_71(var0, 160, var0 + 6, 154, var0 - 6, 154);
            }
        }
    }

    static void um_a_77(int var0, int var1, boolean var2, int var3) {
        if (u_i_S == -1 || u_i_V > var3) {
            u_i_S = var0;
            u_i_T = 0;
            u_i_U = var1;
            u_z_h = var2;
            u_i_V = var3;
        }
    }

    static void um_a_55(int var0) {
        if (u_i_S >= 0) {
            u_i_T += var0;
            if (u_i_T > u_i_U) {
                if (u_z_h) {
                    u_i_T = u_i_T - u_i_U;
                    return;
                }

                um_c_219();
            }
        }
    }

    static void um_c_219() {
        u_i_S = -1;
        u_i_T = 0;
        u_i_V = 100;
    }

    final int um_a_48() {
        return this.u_i_a_d == 1 ? u_aai_a_d[this.u_i_b_d][0] : 100;
    }

    private void um_k_296(int var0) {
        if (this.u_i_a_d == 1 && this.u_i_I <= 0) {
            u_aai_a_d[this.u_i_b_d][0] = u_aai_a_d[this.u_i_b_d][0] - var0;
            if (u_aai_a_d[this.u_i_b_d][0] < 0) {
                u_aai_a_d[this.u_i_b_d][0] = 0;
            }
        }
    }

    final void um_d_233() {
        if (this.u_i_b_d == -1) {
            this.u_i_b_d = 0;
        }

        u_aai_a_d[this.u_i_b_d][0] = u_aai_a_d[this.u_i_b_d][1];
    }

    private int um_a_52(int var0) {
        short var1 = this.u_as_a_d[6];
        int var2 = this.um_d_232() + var1;
        int var3 = this.um_e_244() - var1;
        if (var0 < var2) {
            var0 = var2;
        } else if (var0 > var3) {
            var0 = var3;
        }

        int var4 = var0 - this.u_i_s;
        this.u_i_l = var4 >> 6;
        return var4;
    }

    static void um_e_245() throws Exception {
        UCls_d var0 = RacingGame.u_od_c;
        UCls_d var1 = RacingGame.u_od_b_g;
        int var2 = RacingGame.u_i_n_g;
        if (RacingGame.u_i_n_g == 0 || var2 == 1 || RacingGame.u_i_n_g == 6) {
            var0.um_a_67(RacingGame.u_od_a_g.u_i_y, RacingGame.u_od_a_g.u_i_q, RacingGame.u_od_a_g.u_i_u, 2560);
            var0.u_i_b_d = RacingGame.u_i_as_g - 1;
            var0.u_z_a_d = true;
            var0.u_i_s = 0;
            var0.u_i_g_d = 0;
            var0.um_d_233();
            var1.um_a_67(RacingGame.u_od_a_g.u_i_y, RacingGame.u_od_a_g.u_i_q, RacingGame.u_od_a_g.u_i_u, 5120);
            var1.u_i_b_d = RacingGame.u_i_as_g - 2;
            var1.u_z_a_d = true;
            var1.u_i_s = 0;
            var1.u_i_g_d = 0;
            var1.um_d_233();
            if (RacingGame.u_i_n_g == 1) {
                if (RacingGame.u_i_ce >= 2) {
                    var0.um_a_67(0, RacingGame.u_i_aq_g - 12, 1023, 2560);
                    var0.u_i_b_d = RacingGame.u_i_ce - 1;
                    var0.u_z_a_d = true;
                    var0.u_i_s = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_233();
                    var1.um_a_67(0, RacingGame.u_i_aq_g - 12, 1023, 5120);
                    var1.u_i_b_d = RacingGame.u_i_ce - 2;
                    var1.u_z_a_d = true;
                    var1.u_i_s = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_233();
                    return;
                }

                if (RacingGame.u_i_ce == 1) {
                    var0.um_a_67(0, RacingGame.u_i_aq_g - 16, 1023, 0);
                    var0.u_i_b_d = RacingGame.u_i_ce;
                    var0.u_z_a_d = true;
                    var0.u_i_s = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_233();
                    var1.um_a_67(0, RacingGame.u_i_aq_g - 12, 1023, 5120);
                    var1.u_i_b_d = RacingGame.u_i_ce - 1;
                    var1.u_z_a_d = true;
                    var1.u_i_s = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_233();
                    return;
                }

                if (RacingGame.u_i_ce == 0) {
                    var0.um_a_67(0, RacingGame.u_i_aq_g - 12, 1023, 0);
                    var0.u_i_b_d = RacingGame.u_i_ce + 1;
                    var0.u_z_a_d = true;
                    var0.u_i_s = 0;
                    var0.u_i_g_d = 0;
                    var0.um_d_233();
                    var1.um_a_67(0, RacingGame.u_i_aq_g - 12, 1023, 2560);
                    var1.u_i_b_d = RacingGame.u_i_ce;
                    var1.u_z_a_d = true;
                    var1.u_i_s = 0;
                    var1.u_i_g_d = 0;
                    var1.um_d_233();
                }
            }
        }
    }

    private static int um_b_194() {
        int var0 = 0;
        if (RacingGame.u_od_c.u_i_b_d > RacingGame.u_od_b_g.u_i_b_d) {
            var0 = RacingGame.u_od_b_g.u_i_b_d - 1;
        } else if (RacingGame.u_od_c.u_i_b_d < RacingGame.u_od_b_g.u_i_b_d) {
            var0 = RacingGame.u_od_c.u_i_b_d - 1;
        } else {
            System.out.println("the is a error in change car");
        }

        return var0 >= 0 && var0 <= RacingGame.u_i_as_g - 1 ? var0 : -1;
    }

    private static int um_c_218() {
        int var0 = 0;
        if (RacingGame.u_od_c.u_i_b_d > RacingGame.u_od_b_g.u_i_b_d) {
            var0 = RacingGame.u_od_c.u_i_b_d + 1;
        } else if (RacingGame.u_od_c.u_i_b_d < RacingGame.u_od_b_g.u_i_b_d) {
            var0 = RacingGame.u_od_b_g.u_i_b_d + 1;
        } else {
            System.out.println("the is a error in change car");
        }

        return var0 >= 0 && var0 <= RacingGame.u_i_as_g - 1 ? var0 : -1;
    }

    private void um_a_133(boolean var0, boolean var1) throws Exception {
        if (RacingGame.u_i_n_g == 0 || RacingGame.u_i_n_g == 1 || RacingGame.u_i_n_g == 6) {
            int var2 = 0;
            int var3 = 0;
            if (RacingGame.u_od_c.u_i_b_d > RacingGame.u_od_b_g.u_i_b_d) {
                var2 = RacingGame.u_od_b_g.u_i_b_d - 1;
                var3 = RacingGame.u_od_c.u_i_b_d + 1;
            } else if (RacingGame.u_od_c.u_i_b_d < RacingGame.u_od_b_g.u_i_b_d) {
                var2 = RacingGame.u_od_c.u_i_b_d - 1;
                var3 = RacingGame.u_od_b_g.u_i_b_d + 1;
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

            this.um_a_67(RacingGame.u_od_a_g.u_i_z, RacingGame.u_od_a_g.u_i_r, RacingGame.u_od_a_g.u_i_v, var0 ? 5120 : -1000);
            this.u_i_s = 0;
            this.u_z_a_d = true;
            this.u_i_g_d = RacingGame.u_od_a_g.u_i_g_d;
            this.um_d_233();
        }
    }

    private static int um_b_198(int var0) {
        return var0 + (var0 > 0 ? -500 : 500) * 3;
    }

    final void um_b_200(int var0) throws Exception {
        if (this.u_z_a_d) {
            if (RacingGame.u_z_n_g) {
                this.u_i_g_d = this.u_i_h_d = RacingGame.u_od_a_g.u_i_g_d;
                this.u_i_m = 0;
                this.um_a_76(var0, 0, false);
                this.u_i_n = 0;
            } else if (this.u_z_f) {
                this.um_a_76(var0, 0, false);
            } else {
                UCls_d var1 = RacingGame.u_od_a_g;
                int var2 = RacingGame.u_od_a_g.u_i_s;
                int var3 = um_a_70(this.u_i_y, this.u_i_q, this.u_i_u, var1.u_i_z, var1.u_i_r, var1.u_i_v);
                int var4;
                if (this.u_z_g) {
                    var4 = RacingGame.u_od_a_g.u_ai_a_d[2];
                } else {
                    var4 = RacingGame.u_od_a_g.u_ai_a_d[1] * (28 - (this.u_i_b_d >> 1)) >> 5;
                }

                int var5;
                if (var3 < 0) {
                    var5 = um_b_198(var2);
                } else {
                    var5 = var2;
                }

                if (var3 > 5620 && this.u_i_b_d <= RacingGame.u_od_c.u_i_b_d && this.u_i_b_d <= RacingGame.u_od_b_g.u_i_b_d) {
                    int var6 = um_c_218();
                    if ((this.u_i_b_d == RacingGame.u_i_as_g - 1 || this.u_i_b_d == RacingGame.u_i_as_g - 2) && var6 == -1) {
                        var4 >>= 4;
                    } else {
                        this.um_a_133(false, false);
                    }
                } else if (var3 > 2048) {
                    this.u_z_g = false;
                } else if (var3 <= -1000 && var3 < -1500 && this.u_i_b_d >= RacingGame.u_od_c.u_i_b_d && this.u_i_b_d >= RacingGame.u_od_b_g.u_i_b_d) {
                    int var7 = um_b_194();
                    if ((this.u_i_b_d == 0 || this.u_i_b_d == 1) && var7 == -1) {
                        this.u_i_h_d = var1.u_i_g_d;
                    } else {
                        this.um_a_133(true, false);
                    }
                }

                if (!this.u_z_e) {
                    this.u_i_s = this.u_i_s + (var0 * (-this.u_i_s * 12 >> 4) >> 12);
                    this.u_i_h_d = var4;
                }

                this.um_a_76(var0, this.um_a_52(var5), false);
            }
        }
    }

    private void um_b_205(int var0, int var1, int var2) {
        int var3 = 0;
        int var4 = 0;
        if (!this.u_z_f) {
            int var5;
            if (var2 < 4096) {
                var3 = RacingGame.u_ai_T[this.u_i_b_d];
                var5 = 0;
            } else {
                var3 = RacingGame.u_ai_T[this.u_i_b_d];
                var5 = this.u_i_n < 0 ? 0 : 1;
            }

            var4 = var5;
            RacingGame.um_a_68(var3, var2, var0, var1, var4);
            if (!RacingGame.u_z_n_g && this.u_i_b_d >= 0) {
                this.um_a_64(var0, var1, var2);
            }
        }

        if (this.um_b_201(4)) {
            this.um_w_334();
            this.um_x_336();
        }

        if (this.um_b_201(3)) {
            this.um_M_25();
            this.um_N_27();
        }

        if (this.um_b_201(7)) {
            this.um_z_340();
            this.um_A_1();
        }

        if (this.um_b_201(1)) {
            this.um_o_317();
            this.um_p_320();
        }
    }

    final void um_a_67(int var0, int var1, int var2, int var3) {
        this.u_i_s = 200;
        this.u_i_t = this.u_i_s;
        this.u_i_y = var0;
        this.u_i_q = var1;
        this.u_i_u = var2;
        this.um_e_248(var3);
        this.u_i_z = this.u_i_y;
        this.u_i_v = this.u_i_u;
        this.u_i_r = this.u_i_q;
        this.u_i_w = 0;
        this.u_i_F = 0;
        this.u_i_D = 0;
        this.u_i_E = 0;
        this.u_i_g_d = 0;
        this.u_i_i_d = 0;
        this.u_i_j_d = 0;
        this.u_i_f_d = 1;
        this.u_i_h_d = this.u_ai_a_d[this.u_i_f_d];
        this.u_z_e = false;
        this.u_i_I = 0;
        this.u_z_f = false;
        this.u_i_m = 0;
        this.u_i_n = 0;
        this.u_i_o = this.u_i_n;
        if (this.u_i_a_d == 0) {
            u_i_J = 0;
            u_i_K = 1228;
            this.u_i_b_d = 2;
        }

        this.u_i_G = 0;
        this.u_i_Y = 0;
        RacingGame.u_i_bo |= 512;
        this.um_j_287();
        this.u_i_af = -1;
    }

    final void um_f_257() {
        this.u_ai_a_d = null;
        this.u_as_a_d = null;
        System.gc();
    }

    private static boolean um_b_196() {
        boolean var0 = false;
        if (RacingGame.u_ab_a_g[13] > 0 || RacingGame.u_ab_a_g[5] > 0) {
            var0 = true;
        }

        return var0;
    }

    private static boolean um_c_220() {
        boolean var0 = false;
        if (RacingGame.u_ab_a_g[14] > 0 || RacingGame.u_ab_a_g[7] > 0) {
            var0 = true;
        }

        return var0;
    }

    final void um_c_222(int var0) throws Exception {
        this.u_i_o = this.u_i_n;
        um_a_55(var0);
        if (u_i_M > 0) {
            u_i_M -= var0;
        }

        if (RacingGame.u_z_n_g) {
            this.u_i_m = 0;
            u_i_aa = 0;
            this.u_i_g_d -= 113777 * var0 >> 12;
            if (this.u_i_g_d < 0) {
                this.u_i_g_d = 0;
            }

            this.u_i_h_d = this.u_i_g_d;
            this.um_a_76(var0, 0, false);
            u_i_X += var0;
            if (!this.u_z_f) {
                this.u_i_f_d = 1;
                if (this.u_i_g_d > 68266) {
                    label337: {
                        byte var1;
                        if (this.u_i_n == 0) {
                            if (u_i_X > 1228) {
                                if (this.u_i_s > 0) {
                                    this.u_i_n = -1;
                                } else {
                                    this.u_i_n = 1;
                                }

                                u_i_X = 0;
                            }

                            var1 = -1;
                        } else {
                            if (u_i_X <= 819) {
                                break label337;
                            }

                            u_i_X = 0;
                            if (this.u_i_n < 0) {
                                if (this.u_i_n > -2) {
                                    this.u_i_n--;
                                }
                            } else if (this.u_i_n > 0 && this.u_i_n < 2) {
                                this.u_i_n++;
                            }

                            var1 = (byte)(this.u_i_n < 0 ? 11 : 13);
                        }

                        u_i_W = var1;
                    }

                    if (this.u_i_w == 0) {
                        this.um_a_75(var0, 2048, 1, this.u_i_n != 0 || u_i_L > 2048);
                    }
                } else {
                    um_g_266();
                    u_i_W = -1;
                }
            }

            RacingGame.u_i_bo |= 4096;

            while (u_i_R > 1 && this.u_i_g_d < this.u_ai_b_d[u_i_R - 1]) {
                u_i_R--;
            }
        } else {
            int var2;
            boolean var3;
            if (var3 = this.u_i_w == 0) {
                var2 = 0;
            } else {
                var2 = this.u_i_m + ((this.u_i_m >> 4) * var0 >> 12);
            }

            if (!this.u_z_f && this.u_i_f_d != -1) {
                boolean var4 = false;
                if (this.um_b_201(4)) {
                    var4 = true;
                }

                if (!this.um_b_201(5)) {
                    if (um_b_196()) {
                        if (!var4) {
                            var2 = -this.u_i_l;
                        } else {
                            var2 = this.u_i_l;
                        }
                    } else if (um_c_220()) {
                        if (!var4) {
                            var2 = this.u_i_l;
                        } else {
                            var2 = -this.u_i_l;
                        }
                    } else {
                        label508: {
                            if (RacingGame.u_ab_a_g[2] > 0) {
                                if (var4) {
                                    this.um_l_303(2);
                                    break label508;
                                }
                            } else {
                                if (RacingGame.u_ab_a_g[4] <= 0) {
                                    break label508;
                                }

                                if (!var4) {
                                    this.um_l_303(2);
                                    break label508;
                                }
                            }

                            this.um_l_303(1);
                        }
                    }
                }

                if (RacingGame.u_ab_a_g[12] <= 0 && RacingGame.u_ab_a_g[9] <= 0) {
                    if (u_i_aa <= 0) {
                        this.u_i_f_d = 1;
                    }
                } else if (this.u_i_f_d != 0 && this.u_i_p == 0) {
                    u_i_L = 3276;
                    if (this.u_i_f_d > 1) {
                        u_i_aa = 0;
                    }

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(12, 0, 1);
                        }
                    } catch (Exception e) {
                    }

                    this.u_i_f_d = 0;
                    RacingGame.u_i_T_g = 6144;
                }

                if (RacingGame.u_i_n_g == 5) {
                    if (RacingGame.u_i_dv == 2) {
                        this.u_i_f_d = 0;
                        this.u_i_g_d = 0;
                    } else if (RacingGame.u_ab_a_g[12] <= 0 && RacingGame.u_ab_a_g[9] <= 0) {
                        this.u_i_f_d = 1;
                    }
                }

                if ((RacingGame.u_ab_a_g[3] > 0 || RacingGame.u_ab_a_g[11] > 0) && this.u_i_Y >= 1 && RacingGame.u_i_n_g != 4) {
                    if (this.u_i_Y > 10) {
                        this.u_i_Y = 10;
                    }

                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(11, 0, 1);
                        }
                    } catch (Exception e2) {
                    }

                    this.um_h_275(30 * this.u_i_Y / 10);
                    this.u_i_Y = 0;
                    RacingGame.u_i_bo |= 512;
                }
            }

            if (RacingGame.u_i_n_g == 3 && this.u_i_f_d == -1 && this.u_i_q >= 0 && this.u_i_y == 1) {
                this.u_i_f_d = 1;
                RacingGame.u_z_d_g = true;
            }

            if (u_i_aa > 0) {
                u_i_aa -= var0;
                if (u_i_aa <= 0) {
                    this.u_i_f_d = 1;
                    RacingGame.u_i_T_g = 6144;
                }
            }

            if (this.u_i_f_d != -1) {
                if (!var3) {
                    this.u_i_h_d = this.u_i_g_d;
                } else {
                    this.u_i_h_d = this.u_ai_a_d[this.u_i_f_d];
                }
            }

            if (this.u_i_G != 0 && this.u_i_f_d != 0 && var3) {
                if (this.u_i_f_d >= 2) {
                    this.u_i_h_d = this.u_i_h_d * 3 >> 2;
                } else if (this.u_i_G == 1) {
                    this.u_i_h_d = 136533;
                } else {
                    this.u_i_h_d = 56888;
                }
            }

            if (this.u_i_f_d > 0 && this.u_i_g_d == 0) {
                um_a_77(18, 4096, false, 10);
            }

            this.um_a_76(var0, var2, var3 && !this.u_z_f);
            if (this.u_i_z != this.u_i_y && (RacingGame.u_i_cE & 512) != 0 && RacingGame.u_i_n_g != 3) {
                RacingGame.u_i_bo |= 512;
            }

            var3 = this.u_i_w == 0;
            label436:
            if (this.u_i_g_d > 0 && var3) {
                byte var7;
                if (this.u_i_G == 2) {
                    var7 = 17;
                } else {
                    if (this.u_i_G != 1) {
                        break label436;
                    }

                    var7 = (byte)(this.u_i_H == 1 ? 15 : 16);
                }

                um_a_77(var7, 2048, false, 10);
            }

            if (this.u_i_f_d == 0 || this.u_i_g_d == 0) {
                this.u_i_n = 0;
            } else if (this.u_i_p != 0) {
                if (this.u_i_p == 1) {
                    if (!this.u_z_b_d && !this.u_z_c_d) {
                        this.u_i_n = -2;
                    } else {
                        this.u_i_n = -1;
                    }
                } else if (!this.u_z_b_d && !this.u_z_c_d) {
                    this.u_i_n = 2;
                } else {
                    this.u_i_n = 1;
                }

                u_z_i = true;
                if (this.u_z_b_d) {
                    this.u_z_b_d = false;
                }

                if (this.u_z_c_d) {
                    this.um_i_280();
                }
            } else {
                int var8 = this.u_i_m;
                int var9 = this.u_i_l * 200 >> 10;
                int var10 = this.u_i_l * 800 >> 10;
                int var11 = this.u_i_l * 150 >> 10;
                int var12 = this.u_i_l * 700 >> 10;
                if (var8 <= -var10 || var8 <= -var12 && this.u_i_o == -2) {
                    if (RacingGame.u_ai_q[this.u_i_q] == 0 && RacingGame.u_ai_q[this.u_i_r] == 0) {
                        this.u_i_n = -1;
                    } else {
                        this.u_i_n = -2;
                    }
                } else if (var8 >= var10 || var8 >= var12 && this.u_i_o == 2) {
                    if (RacingGame.u_ai_q[this.u_i_q] == 0 && RacingGame.u_ai_q[this.u_i_r] == 0) {
                        this.u_i_n = 1;
                    } else {
                        this.u_i_n = 2;
                    }
                } else if (var8 > -var9 && (var8 > -var11 || this.u_i_o != -1)) {
                    if (var8 < var9 && (var8 < var11 || this.u_i_o != 1)) {
                        if (this.u_i_n > 0) {
                            this.u_i_n--;
                        } else if (this.u_i_n < 0) {
                            this.u_i_n++;
                        }
                    } else {
                        this.u_i_n = 1;
                    }
                } else {
                    this.u_i_n = -1;
                }
            }

            if (this.u_z_d) {
                if (this.u_z_f) {
                    if (this.u_i_w == 0) {
                        um_a_77(20, 6144, false, 0);
                    } else {
                        um_a_77(19, 2457, false, 1);
                    }
                } else {
                    int var13;
                    if ((var13 = (this.u_i_x << 12) / 300) > 4096) {
                        var13 = 4096;
                    }

                    RacingGame.um_a_55(819 + (1638 * var13 >> 12));
                    um_a_77(8, 2048, false, 10);
                }
            }

            if (this.u_i_g_d << 1 >> 12 != this.u_i_g_d - this.u_i_i_d << 1 >> 12) {
                RacingGame.u_i_bo |= 4096;
            }

            if (this.u_i_s >= RacingGame.u_i_ai_g + RacingGame.u_i_aj_g) {
                this.u_i_s = RacingGame.u_i_ai_g + RacingGame.u_i_aj_g;
                if (this.u_i_p != 0) {
                    this.u_z_c_d = true;
                }
            } else if (this.u_i_s <= -(RacingGame.u_i_ai_g + RacingGame.u_i_aj_g)) {
                this.u_i_s = -(RacingGame.u_i_ai_g + RacingGame.u_i_aj_g);
                if (this.u_i_p != 0) {
                    this.u_z_c_d = true;
                }
            }

            if ((this.u_i_s >= RacingGame.u_i_ai_g || this.u_i_s <= -RacingGame.u_i_ai_g) && this.u_i_g_d > this.u_i_k_d / 2) {
                this.u_i_g_d = this.u_i_g_d - this.u_i_k_d / 4;
            }

            while (u_i_R < this.u_ai_b_d.length - 1 && this.u_i_g_d > this.u_ai_b_d[u_i_R]) {
                u_i_R++;
            }

            while (u_i_R > 1 && this.u_i_g_d < this.u_ai_b_d[u_i_R - 1]) {
                u_i_R--;
            }

            if (var3) {
                if (this.u_i_o != this.u_i_n) {
                    if (Math.abs(this.u_i_n) == 2) {
                        u_i_W = this.u_i_n < 0 ? 11 : 13;
                        u_i_X = 0;
                        this.um_l_303(this.u_i_n < 0 ? 1 : 2);
                        this.u_z_b_d = false;
                    } else if (Math.abs(this.u_i_o) == 2) {
                        u_i_W = -1;
                    }
                }
            } else if (u_i_W >= 0) {
                u_i_W = -1;
            }

            if (u_i_W >= 0) {
                u_i_X += var0;
                RacingGame.u_i_ds = (u_i_X * 1000 >> 12) / 10;
            } else {
                RacingGame.u_i_dr = RacingGame.u_i_dr + RacingGame.u_i_ds;
                RacingGame.u_i_ds = 0;
            }

            if (this.u_i_y != this.u_i_z) {
                for (int var14 = 0; var14 < RacingGame.u_ai_v.length; var14++) {
                    RacingGame.u_ai_v[var14] = 0;
                }
            }
        }
    }

    final void um_d_236(int var0) {
        u_i_K -= var0;
        if (u_i_K <= 0) {
            u_i_J = GameEngine.randomRange(-1, 2);
            if (this.u_i_n == 0) {
                u_i_K += 1228;
                return;
            }

            if (Math.abs(this.u_i_n) == 1) {
                u_i_K += 819;
                return;
            }

            u_i_K += 409;
        }
    }

    private void um_a_59(int var0, int var1) {
        if (u_i_M > 0) {
            um_a_91(RacingGame.u_aoa_a[u_i_N], u_i_O, var0 + u_i_P, var1, 1638 - u_i_M, 1638);
        }

        var1 += u_i_J;
        if (!this.u_z_f) {
            short var2;
            int var3;
            if (this.u_i_n == 0) {
                var3 = this.u_i_f_d == 0 ? 5 : 2;
                var2 = -1;
            } else {
                var3 = 2 + this.u_i_n;
                var2 = this.u_as_a_d[(this.u_i_n & 1) == 1 ? 10 : 11];
            }

            if (this.um_b_201(5)) {
                GameEngine.randomRange(0, 1000);
                boolean var4 = false;
                var3 = this.um_c_221(5) % 5 + 0;
            }

            label187:
            if (!this.um_b_201(3)) {
                if (this.um_b_201(1)) {
                    this.um_o_317();
                    if (RacingGame.u_i_cF == 0) {
                        if (this.u_i_n < 0) {
                            var3 = 13;
                        } else if (this.u_i_n == 0) {
                            var3 = 14;
                        } else if (this.u_i_n > 0) {
                            var3 = 15;
                        }

                        try {
                            this.um_b_206(var0, var1 - 0, var3, -1);
                        } catch (Exception e) {
                        }
                        break label187;
                    }

                    this.um_p_320();
                } else if (this.u_i_aq > 0) {
                    var3 = this.u_i_aq + 2 - 1;
                    this.u_i_aq--;
                }

                this.um_b_206(var0, var1 - 0, var3, var2);
            }

            int var6 = RacingGame.u_aoa_a[20].um_a_52(2);
            if (this.u_i_ad < 2 * var6) {
                int var7 = RacingGame.u_aoa_a[20].um_f_262(2, this.u_i_ad % 2);
                RacingGame.u_aoa_a[20].um_a_115(RacingGame.u_graphics_a, var7, var0, var1, 0);
                this.u_i_ad++;
            }

            if (this.u_b_a > 0) {
                if (this.u_i_Y != 0) {
                    RacingGame.u_i_bo |= 512;
                }

                this.u_i_Y = 0;
                this.u_b_a--;
                var6 = RacingGame.u_aoa_a[24].um_a_52(1);
                if (this.u_b_a < var6) {
                    int var8 = RacingGame.u_aoa_a[24].um_f_262(1, var6 - this.u_b_a - 1);
                    RacingGame.u_aoa_a[24].um_a_115(RacingGame.u_graphics_a, var8, var0, var1, 0);
                }
            }
        }

        if ((RacingGame.u_ab_a_g[15] > 0 || RacingGame.u_ab_a_g[6] > 0) && !RacingGame.u_z_n_g && !this.um_b_201(6) && !this.um_b_201(5)) {
            this.um_p_321(this.u_i_ae);

            try {
                if (this.u_i_ae != -1
                    && this.u_i_ae != 4
                    && this.u_i_ae != 6
                    && this.u_i_ae != -1
                    && this.u_i_ae != 1
                    && this.u_i_ae != -1
                    && !GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(8, 0, 1);
                }
            } catch (Exception e2) {
            }

            this.u_i_ae = -1;
        }

        if (this.um_b_201(6)) {
            this.um_C_5();
            this.um_D_7();
        }

        if (this.um_b_201(4)) {
            this.um_w_334();
            this.um_x_336();
        }

        if (this.um_b_201(3)) {
            this.um_M_25();
            short var10;
            int var11;
            if (this.u_i_n == 0) {
                var11 = this.u_i_f_d == 0 ? 5 : 2;
                var10 = -1;
            } else {
                var11 = 2 + this.u_i_n;
                var10 = this.u_as_a_d[(this.u_i_n & 1) == 1 ? 10 : 11];
            }

            if (this.um_b_201(5)) {
                GameEngine.randomRange(0, 1000);
                boolean var12 = false;
                var11 = this.um_c_221(5) % 5 + 0;
            }

            this.um_b_206(var0, var1 - 0, var11, var10);
            this.um_N_27();
        }

        if (this.um_b_201(7)) {
            this.um_z_340();
            this.um_A_1();
        }

        if (u_i_ao < 10) {
            u_i_ao++;
            um_c_226(u_i_ao, this.u_i_A, this.u_i_B);
        }

        if (this.u_i_ah < u_i_ag) {
            RacingGame.u_aoa_a[20].um_a_115(RacingGame.u_graphics_a, 16, this.u_i_A, this.u_i_B + 20, 0);
            this.u_i_ah++;
            if (this.u_i_ah >= u_i_ag && !this.um_b_201(7) && !this.um_b_201(1)) {
                try {
                    if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                        GameEngine.um_a_65(10, 0, 1);
                    }
                } catch (Exception e3) {
                }

                this.um_I_17();
                this.um_G_13();
                this.um_H_15();
            }

            if (this.u_i_s > this.u_i_aj) {
                this.u_i_aj = this.u_i_aj + this.u_i_ak;
            }

            if (this.u_i_s < this.u_i_aj) {
                this.u_i_aj = this.u_i_aj - this.u_i_ak;
            }

            RacingGame.u_aoa_a[20]
                .um_a_115(RacingGame.u_graphics_a, 17, 64 + (this.u_i_aj - this.u_i_s) * 128 / 2 / (RacingGame.u_i_ai_g + RacingGame.u_i_aj_g), 150, 0);
        }

        if (this.u_i_ai != 10000 && this.u_i_B - this.u_i_ai * 10 > 0) {
            RacingGame.u_aoa_a[20].um_a_115(RacingGame.u_graphics_a, 14, this.u_i_A, this.u_i_B - this.u_i_ai * 10, 0);
            this.u_i_ai++;
            if (this.u_i_B - this.u_i_ai * 10 <= 0) {
                this.u_i_ai = 10000;
            }
        }

        if (this.u_i_ae != -1) {
            this.um_D_7();
        }
    }

    private void um_b_206(int var0, int var1, int var2, int var3) {
        int var4 = RacingGame.u_i_bc & 1;
        if (this.u_i_g_d == 0) {
            var4 = 0;
        }

        if (this.um_b_201(1)) {
            var4 = 0;
        }

        u_oa_a.um_a_116(RacingGame.u_graphics_a, var2, var4, var0, var1, 0);
    }

    private static void um_g_266() {
        for (int var0 = 0; var0 < 5; var0++) {
            u_ai_c_d[var0] = 0;
        }

        u_i_ab = 0;
        u_i_ac = 0;
    }

    private void um_a_75(int var0, int var1, int var2, boolean var3) {
        for (int var4 = 0; var4 < 5; var4++) {
            if (u_ai_c_d[var4] > 0) {
                u_ai_c_d[var4] = u_ai_c_d[var4] - var0;
            }
        }

        if (var3) {
            if (u_i_ab > 0) {
                u_i_ab -= var0;
            }

            if (u_i_ab <= 0) {
                u_ai_c_d[u_i_ac] = var1;
                u_ai_d_d[u_i_ac] = var1;
                u_i_ab = 409;
                u_ai_e_d[u_i_ac] = this.u_i_A + GameEngine.randomRange(-var2, var2 + 1);
                u_ai_f_d[u_i_ac] = this.u_i_B;
                u_i_ac = (u_i_ac + 1) % 5;
            }
        }
    }

    final int um_a_92(UCls_d var0) {
        return um_a_70(this.u_i_y, this.u_i_q, this.u_i_u, var0.u_i_y, var0.u_i_q, var0.u_i_u);
    }

    private int um_b_209(UCls_d var0) {
        return um_a_70(this.u_i_z, this.u_i_r, this.u_i_v, var0.u_i_z, var0.u_i_r, var0.u_i_v);
    }

    static int um_a_70(int var0, int var1, int var2, int var3, int var4, int var5) {
        return ((var0 - var3) * RacingGame.u_i_aq_g + (var1 - var4) << 10) + var2 - var5;
    }

    final void um_e_248(int var0) {
        this.u_i_u += var0 * 66 / 100;

        while (this.u_i_u >= 1024) {
            if (this.u_i_a_d == 0) {
                RacingGame.u_i_R_g = RacingGame.u_i_R_g + RacingGame.u_ai_q[this.u_i_q];
                RacingGame.u_i_S_g = RacingGame.u_i_S_g + RacingGame.u_ai_r[this.u_i_q];
            }

            this.u_i_u -= 1024;
            this.u_i_q++;
            if (this.u_i_q == RacingGame.u_i_aq_g) {
                this.u_i_y++;
                this.u_i_q = 0;
            }
        }

        while (this.u_i_u < 0) {
            this.u_i_u += 1024;
            this.u_i_q--;
            if (this.u_i_q < 0) {
                this.u_i_q = RacingGame.u_i_aq_g - 1;
                this.u_i_y--;
            }
        }
    }

    private void um_a_76(int var0, int var1, boolean var2) throws Exception {
        this.u_i_t = this.u_i_s;
        this.u_i_v = this.u_i_u;
        this.u_i_r = this.u_i_q;
        this.u_i_z = this.u_i_y;
        if (this.um_b_201(5)) {
            this.um_F_11();
        }

        if (this.um_b_201(2)) {
            this.um_K_21();
        }

        if (!this.u_z_e) {
            if (this.u_i_h_d == 0) {
                this.u_i_i_d = -(this.u_i_e_d * var0 >> 12);
                if (this.u_i_f_d == -1) {
                    this.u_i_i_d = 0;
                }

                this.u_i_g_d = this.u_i_g_d + this.u_i_i_d;
                if (this.u_i_g_d < 0) {
                    this.u_i_g_d = 0;
                }
            } else if (this.u_i_f_d != -1) {
                int var3 = this.u_i_d_d;
                int var4 = this.u_i_g_d;
                this.u_i_i_d = this.u_i_g_d;
                this.u_i_g_d = this.u_i_g_d + (Math.min(Math.max(var0 * var3 >> 12, 0), 4096) * (this.u_i_h_d - this.u_i_g_d) >> 12);
                this.u_i_i_d = this.u_i_g_d - this.u_i_i_d;
                this.u_i_g_d += 2000 * var0 >> 12;
                int var5 = RacingGame.u_od_a_g.u_i_k_d;
                if (this.um_b_201(2) || this.um_b_201(1)) {
                    var5 = var5 * 110 / 100;
                }

                if (this.u_i_g_d > var5) {
                    this.u_i_g_d = var5;
                }

                if (var4 == 0 && this.u_i_g_d != 0) {
                    try {
                        if (this == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                            GameEngine.um_a_65(-1, 0, 1);
                        }
                    } catch (Exception e) {
                    }
                }

                if (this.u_i_p != 0 && this.u_i_g_d < 102400) {
                    this.u_z_c_d = true;
                }
            }

            if (this.u_i_g_d == 0) {
                this.u_i_m = 0;
                if (this.u_i_a_d == 0) {
                    u_i_Z = 0;
                }
            } else {
                label223: {
                    if (this.u_i_p != 0) {
                        int var7;
                        if ((var7 = this.u_i_q - 1) < 0) {
                            var7 += RacingGame.u_i_aq_g;
                        }

                        int var8 = RacingGame.u_ai_q[this.u_i_q];
                        int var9 = RacingGame.u_ai_q[var7];
                        if (var8 == 0 || ((var8 ^ var9) & -2147483648) != 0) {
                            this.u_z_c_d = true;
                        }
                    }

                    int var10;
                    if (var1 == 0) {
                        if (Math.abs(var10 = var0 * this.u_i_l / this.u_as_a_d[1]) >= Math.abs(this.u_i_m)) {
                            this.u_i_m = 0;
                            break label223;
                        }

                        if (this.u_i_m >= 0) {
                            if (this.u_i_m > 0) {
                                this.u_i_m -= var10;
                            }
                            break label223;
                        }
                    } else {
                        if (this.u_i_p != 0) {
                            var1 >>= 4;
                        }

                        var10 = var0 * (var1 - this.u_i_m) / this.u_as_a_d[0];
                        if (this.u_i_m != var1 && var10 == 0) {
                            var10 = var1 >= 0 ? 1 : -1;
                        }

                        if (this.u_i_w != 0) {
                            var10 <<= 1;
                        }
                    }

                    this.u_i_m += var10;
                }
            }
        }

        int var11 = this.u_i_g_d;
        if (this.u_i_a_d == 0) {
            if (var11 > 261688) {
                u_i_Q = var11 - 261688 - (var11 - 261688 >> 1);
            } else {
                u_i_Q = 0;
            }
        }

        if (this.u_i_a_d != 0 && u_i_Q > 0) {
            var11 -= u_i_Q * 2;
        }

        if (var2 && this.u_i_p == 0) {
            int var12 = (RacingGame.u_ai_q[this.u_i_q] << 12) / 91;
            int var13 = (var11 << 12) / 91022;
            int var14 = (1100 * var13 >> 12) * var12 >> 12;
            if (this.um_b_201(4) && this.u_i_a_d != 0) {
                this.u_i_s -= var14 * var0 >> 12;
            } else {
                this.u_i_s += var14 * var0 >> 12;
            }

            u_i_Z = var14;
        }

        if (this.u_i_w == 0) {
            if (this.um_b_201(4) && this.u_i_a_d != 0) {
                this.u_i_s = this.u_i_s - (this.u_i_m * var0 >> 12);
            } else {
                this.u_i_s = this.u_i_s + (this.u_i_m * var0 >> 12);
            }
        } else if (this.um_b_201(4) && this.u_i_a_d != 0) {
            this.u_i_s = this.u_i_s - ((this.u_i_m >> 1) * var0 >> 12);
        } else {
            this.u_i_s = this.u_i_s + ((this.u_i_m >> 1) * var0 >> 12);
        }

        this.u_i_j_d = (var11 * var0 >> 12) / 40;
        int var15 = RacingGame.u_ai_r[this.u_i_q];
        this.um_e_248(this.u_i_j_d);
        this.u_i_D = RacingGame.u_ai_r[this.u_i_q];
        this.u_z_d = false;
        if (this.u_i_w == 0) {
            boolean var16 = false;
            int var17;
            short var18;
            if ((var18 = RacingGame.u_as_e_g[this.u_i_q]) != 0 && (var18 & '\uf000') == 12288 && (var17 = var18 & 2047) == 0) {
                var16 = true;
            }

            if (var16 || RacingGame.u_ab_a_g[1] > 0 && this.u_i_a_d == 0) {
                this.u_i_F = 3145728;
                this.u_i_w = (this.u_i_F >> 12) * var0 >> 12;
                this.u_i_x = this.u_i_w;
            }

            int var19;
            if ((var19 = var15 - this.u_i_D) > 22) {
                this.u_i_F = GameEngine.u_as_a_b[512 - var15 & 2047] * this.u_i_j_d / var0;
                this.u_i_w = (this.u_i_F >> 12) * var0 >> 12;
                this.u_i_w = this.u_i_w - (GameEngine.u_as_a_b[512 - this.u_i_D & 2047] * this.u_i_u >> 12);
                this.u_i_x = this.u_i_w;
            }
        } else {
            this.u_i_w = this.u_i_w + ((this.u_i_F >> 12) * var0 >> 12);
            this.u_i_w = this.u_i_w - (GameEngine.u_as_a_b[512 - this.u_i_D & 2047] * this.u_i_j_d >> 12);
            if (this.u_i_w > this.u_i_x) {
                this.u_i_x = this.u_i_w;
            }

            this.u_i_F -= var0 * 2200;
            if (this.u_i_w <= 0) {
                this.u_z_d = true;
                if (this.u_z_f && this.u_i_g_d > 0 && this.u_i_F < -4915200) {
                    this.u_i_F = -this.u_i_F / 4;
                    this.u_i_w = 1;
                } else if (this.u_i_F < -4915200 && this.u_i_D == 0) {
                    this.u_i_F = -(this.u_i_F / 3);
                    this.u_i_w = 1;
                } else {
                    this.u_i_F = 0;
                    this.u_i_w = 0;
                }
            }
        }

        this.um_h_273();
    }

    private int um_d_232() {
        int var0 = RacingGame.u_ab_e_g[this.u_i_q] >> 2 & 3;
        return -RacingGame.u_i_ai_g + var0 * RacingGame.u_i_an_g;
    }

    private int um_e_244() {
        int var0 = RacingGame.u_ab_e_g[this.u_i_q] >> 4 & 3;
        return RacingGame.u_i_ai_g - var0 * RacingGame.u_i_an_g;
    }

    private void um_h_273() {
        this.u_i_G = 0;
        int var0 = this.u_i_s - this.u_as_a_d[6 + this.u_i_n];
        int var1 = this.u_i_s + this.u_as_a_d[6 - this.u_i_n];
        int var2 = this.um_d_232();
        if (var0 < var2) {
            this.u_i_H = 1;
            if (var1 < var2) {
                this.u_i_G = 2;
            } else {
                this.u_i_G = 1;
            }
        }

        var2 = this.um_e_244();
        if (var1 > var2) {
            this.u_i_H = 2;
            if (var0 > var2) {
                this.u_i_G = 2;
                return;
            }

            this.u_i_G = 1;
        }
    }

    private void um_i_280() {
        this.u_i_p = 0;
        this.u_z_b_d = false;
        this.u_z_c_d = false;
    }

    private void um_l_303(int var0) {
        if (this.u_i_g_d >= 102400
            && !this.u_z_e
            && RacingGame.u_z_v
            && this.u_i_w <= 0
            && this.u_i_p == 0
            && (RacingGame.u_ai_q[this.u_i_q] <= 0 || var0 != 2)
            && (RacingGame.u_ai_q[this.u_i_q] >= 0 || var0 != 1)) {
            this.u_i_p = var0;
            this.u_z_b_d = true;
            this.u_z_c_d = false;
            this.u_i_m = 0;
        }
    }

    final void um_f_260(int var0) throws Exception {
        if (this.u_z_f) {
            if (this.u_i_I > var0) {
                this.u_i_I -= var0;
            } else {
                this.u_i_I = 0;
            }

            if (this.u_i_a_d == 0) {
                this.u_i_g_d = this.u_i_g_d + (Math.min(Math.max(var0 * 3 >> 1, 0), 4096) * (0 - this.u_i_g_d) >> 12);
                this.u_i_m = this.u_i_m + (Math.min(Math.max(var0 * 3 >> 1, 0), 4096) * (0 - this.u_i_m) >> 12);
                if (this.u_i_g_d < 11377 && Math.abs(this.u_i_m) < 50 && this.u_i_w == 0 && this.u_i_I == 0 && !RacingGame.u_z_n_g) {
                    RacingGame.u_z_B = true;
                    RacingGame.u_i_D_g = 819;
                    RacingGame.um_a_59(104, 100);
                    return;
                }
            } else if (!RacingGame.u_z_n_g) {
                int var1;
                if ((var1 = (RacingGame.u_od_a_g.u_i_g_d * 28 >> 5) - 5688) < this.u_i_g_d) {
                    this.u_i_g_d = var1;
                }

                if (this.u_i_g_d <= 0) {
                    this.u_i_g_d = 0;
                    this.u_i_m = 0;
                }

                if (this.um_a_92(RacingGame.u_od_a_g) < -1024) {
                    this.u_z_e = false;
                    this.u_z_f = false;
                    if (this.u_i_a_d == 1) {
                        this.um_a_133(true, true);
                        return;
                    }
                }
            }
        } else if (this.u_i_I > 0) {
            this.u_i_I -= var0;
            if (this.u_i_I <= 0) {
                this.u_z_e = false;
                if (this.u_i_a_d != 0) {
                    this.u_i_n = 0;
                }
            }
        }
    }

    private int um_c_221(int var0) {
        return this.u_ai_g_d[var0];
    }

    public final boolean um_b_201(int var0) {
        return this.u_ai_g_d[var0] > 0;
    }

    private void um_b_204(int var0, int var1) {
        this.u_ai_g_d[var0] = var1;
    }

    private void um_j_287() {
        for (int var0 = 0; var0 < this.u_ai_g_d.length; var0++) {
            this.u_ai_g_d[var0] = 0;
        }
    }

    private void um_m_309(int var0) {
        if (this.u_ai_g_d[var0] > 0) {
            this.u_ai_g_d[var0]--;
        }
    }

    private void um_n_315(int var0) {
        this.u_ai_g_d[var0] = 0;
    }

    public final void um_g_268(int var0) {
        switch (this.u_i_af) {
            case 0:
                this.um_l_301();
                return;
            case 1:
                this.um_o_317();
                return;
            case 2:
                this.um_o_318(var0);
                return;
            case 3:
                this.um_w_334();
                return;
            case 4:
                this.um_z_340();
                return;
            case 5:
                this.um_K_21();
                return;
            case 6:
                this.um_M_25();
                return;
            case 7:
                this.um_F_11();
        }
    }

    private void um_k_294() {
        switch (this.u_i_af) {
            case 0:
                this.um_m_307();
                return;
            case 1:
                this.um_p_320();
                return;
            case 2:
                this.um_r_324();
                return;
            case 3:
                this.um_x_336();
                return;
            case 4:
                this.um_A_1();
                return;
            case 5:
                return;
            case 6:
                this.um_N_27();
            case 7:
        }
    }

    private void um_l_301() {
        if (this.u_z_a_d) {
            int var0 = um_a_70(RacingGame.u_od_c.u_i_y, RacingGame.u_od_c.u_i_q, RacingGame.u_od_c.u_i_u, this.u_i_y, this.u_i_q, this.u_i_u);
            int var1 = um_a_70(RacingGame.u_od_b_g.u_i_y, RacingGame.u_od_b_g.u_i_q, RacingGame.u_od_b_g.u_i_u, this.u_i_y, this.u_i_q, this.u_i_u);
            if (var0 * var1 > 0) {
                if (var0 < 0) {
                    this.u_od_a = null;
                } else if (var0 > 0) {
                    if (var0 > var1) {
                        this.u_od_a = RacingGame.u_od_b_g;
                    } else {
                        this.u_od_a = RacingGame.u_od_c;
                    }
                } else {
                    this.u_od_a = null;
                }
            } else if (var0 * var1 < 0) {
                if (var0 > 0) {
                    this.u_od_a = RacingGame.u_od_c;
                } else {
                    this.u_od_a = RacingGame.u_od_b_g;
                }
            }

            try {
                this.um_e_248(1228);
            } catch (Exception e) {
            }

            if (this.u_od_b != RacingGame.u_od_a_g) {
                var0 = um_a_70(RacingGame.u_od_a_g.u_i_y, RacingGame.u_od_a_g.u_i_q, RacingGame.u_od_a_g.u_i_u, this.u_i_z, this.u_i_r, this.u_i_v);
                var1 = um_a_70(RacingGame.u_od_a_g.u_i_y, RacingGame.u_od_a_g.u_i_q, RacingGame.u_od_a_g.u_i_u, this.u_i_y, this.u_i_q, this.u_i_u);
                if (var0 * var1 <= 0) {
                    this.u_z_a_d = false;
                }
            }

            if (this.u_od_a != null) {
                var0 = um_a_70(this.u_od_a.u_i_y, this.u_od_a.u_i_q, this.u_od_a.u_i_u, this.u_i_z, this.u_i_r, this.u_i_v);
                var1 = um_a_70(this.u_od_a.u_i_y, this.u_od_a.u_i_q, this.u_od_a.u_i_u, this.u_i_y, this.u_i_q, this.u_i_u);
                if (var0 * var1 <= 0) {
                    this.u_z_a_d = false;
                    if (!this.u_od_a.um_b_201(7)) {
                        this.u_od_a.um_G_13();
                        this.u_od_a.um_I_17();
                        this.u_od_a.um_H_15();
                    } else {
                        this.u_od_b.um_G_13();
                        this.u_od_b.um_I_17();
                        this.u_od_b.um_H_15();
                    }
                } else {
                    Math.abs(var1);
                    Math.abs(var0);
                    int var3 = 0;
                    if (this.u_od_b == RacingGame.u_od_a_g) {
                        if ((var3 = (this.u_od_a.u_i_s - this.u_i_s) / 3) > 50) {
                            this.u_i_s += 50;
                        } else if (var3 < -50) {
                            this.u_i_s -= 50;
                        }
                    } else {
                        this.u_i_s = this.u_i_s + (this.u_od_a.u_i_s - this.u_i_s) / 3;
                    }

                    if (this.u_od_a.u_i_s - this.u_i_s < 20) {
                        this.u_i_s = this.u_od_a.u_i_s;
                    }
                }

                int var4;
                if ((var4 = (this.u_i_q - RacingGame.u_od_a_g.u_i_q + RacingGame.u_i_aq_g) % RacingGame.u_i_aq_g) >= 9) {
                    if (RacingGame.u_i_aq_g - var4 < 9) {
                        return;
                    }

                    this.u_z_a_d = false;
                    if (!this.u_od_a.um_b_201(7)) {
                        this.u_od_a.um_G_13();
                        this.u_od_a.um_I_17();
                        this.u_od_a.um_H_15();
                        return;
                    }

                    this.u_od_b.um_G_13();
                    this.u_od_b.um_I_17();
                    this.u_od_b.um_H_15();
                    return;
                }
            } else if (Math.abs(um_a_70(this.u_od_b.u_i_y, this.u_od_b.u_i_q, this.u_od_b.u_i_u, this.u_i_y, this.u_i_q, this.u_i_u)) > 8192) {
                this.u_z_a_d = false;
            }
        }
    }

    private void um_m_307() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this.u_i_C > 4096) {
            var2 = 4096;
        }

        RacingGame.um_a_68(RacingGame.u_i_aQ + 0, var2, var0, var1, 0);
    }

    private void um_n_313() {
        UCls_d[] var0 = RacingGame.u_aod_a;
        UCls_d var1 = null;

        for (int var2 = 0; var2 < var0.length; var2++) {
            if (!var0[var2].u_z_a_d) {
                var1 = var0[var2];
                break;
            }
        }

        if (var1 != null) {
            var1.u_i_a_d = 6;
            var1.u_i_af = 0;
            var1.u_i_g_d = this.u_i_k_d * 2;
            var1.u_i_k_d = this.u_i_k_d * 2;
            var1.u_z_a_d = true;
            var1.u_i_w = this.u_i_w;
            var1.u_i_s = this.u_i_s;
            var1.u_i_u = this.u_i_u;
            var1.u_i_q = (this.u_i_q + 1) % RacingGame.u_i_aq_g;
            var1.u_od_a = null;
            var1.u_od_b = this;
            var1.u_i_y = this.u_i_y;
            UCls_d var3 = null;
            UCls_d var4 = null;
            if (this == RacingGame.u_od_c) {
                var3 = RacingGame.u_od_a_g;
                var4 = RacingGame.u_od_b_g;
            } else if (this == RacingGame.u_od_b_g) {
                var3 = RacingGame.u_od_a_g;
                var4 = RacingGame.u_od_c;
            } else {
                if (this != RacingGame.u_od_a_g) {
                    var1.u_z_a_d = false;
                    System.out.println("trigger rocket error master");
                    return;
                }

                var3 = RacingGame.u_od_b_g;
                var4 = RacingGame.u_od_c;
            }

            int var5 = this.um_a_92(var3) - 1024;
            int var6 = this.um_a_92(var4) - 1024;
            if (var5 < 0 && var6 < 0) {
                if (var5 < var6) {
                    var1.u_od_a = var3;
                } else {
                    var1.u_od_a = var4;
                }
            } else {
                label90: {
                    if (var5 <= 0 || var6 <= 0) {
                        if (var5 < 0 && var6 > 0) {
                            var1.u_od_a = var3;
                            break label90;
                        }

                        if (var5 > 0 && var6 < 0) {
                            var1.u_od_a = var4;
                            break label90;
                        }
                    }

                    var1.u_od_a = null;
                }
            }

            if (var1.u_od_a == RacingGame.u_od_a_g
                || this != RacingGame.u_od_a_g && RacingGame.u_i_aR != RacingGame.u_i_as_g && GameEngine.randomRange(0, 300) % 2 == 1) {
                if (var1.u_od_a == RacingGame.u_od_a_g) {
                    var1.u_z_a_d = false;
                }

                RacingGame.u_od_a_g.u_i_ah = 0;
                RacingGame.u_od_a_g.u_i_aj = GameEngine.randomRange(0, 2 * (RacingGame.u_i_ai_g + RacingGame.u_i_aj_g))
                    - (RacingGame.u_i_ai_g + RacingGame.u_i_aj_g);
                RacingGame.u_od_a_g.u_i_ak = 2 * (RacingGame.u_i_ai_g + RacingGame.u_i_aj_g) / u_i_ag;
            }
        }
    }

    private void um_o_317() {
        try {
            if (!GameEngine.um_a_56(0) && RacingGame.u_i_h_g == 100 && this == RacingGame.u_od_a_g) {
                GameEngine.um_a_65(5, 0, 1);
            }
        } catch (Exception e) {
        }

        this.um_m_309(1);
        if (this.um_c_221(1) > 3) {
            if (this == RacingGame.u_od_a_g) {
                this.u_i_g_d = RacingGame.u_od_a_g.u_i_k_d;
            } else {
                this.u_i_g_d = RacingGame.u_od_a_g.u_i_k_d * 80 / 100;
            }
        } else if (this.um_c_221(1) <= 3 && this.um_c_221(1) > 0) {
            this.u_i_g_d = this.u_i_g_d - (this.u_i_g_d >> 2);
        } else if (this.um_c_221(1) <= 0) {
            this.um_n_315(1);
            GameEngine.um_f_260(0);
        }

        if (RacingGame.u_i_n_g == 5 && RacingGame.u_i_dv == 2) {
            this.u_i_g_d = 0;
        }
    }

    private void um_p_320() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this == RacingGame.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5;
        if ((var5 = (var4 = (images = RacingGame.u_aaimage_a_g[RacingGame.u_i_aQ + 4]).length) * var2 - 1 >> 12) > var4 - 1) {
            var5 = var4 - 1;
        } else if (var5 < 0) {
            var5 = 0;
        }

        int[] ints = new int[]{65280, 16711935, 15790080, 8978312, 8913032};
        int var7 = RacingGame.u_i_cF % ints.length;
        RacingGame.u_graphics_a.setColor(ints[var7]);
        int var8 = 20 * var5;
        RacingGame.u_graphics_a.drawArc(var0 - var8 / 2, var1 - var8 / 2, var8, var8, 0, 360);
    }

    private void um_q_322() {
        this.um_b_204(1, 60);
        this.um_n_315(3);
        this.um_n_315(4);
        if (this == RacingGame.u_od_a_g) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(5, 0, 1);
                }

                return;
            } catch (Exception e) {
            }
        }
    }

    private void um_o_318(int var0) {
        try {
            this.um_t_328();
        } catch (Exception e) {
            this.u_z_a_d = false;
        }
    }

    private void um_r_324() {
        this.um_u_330();
    }

    private void um_s_326() {
        u_i_am = 0;
        this.u_i_al = 0;
        UCls_d[] var0 = RacingGame.u_aod_a;
        UCls_d var1 = null;

        for (int var2 = 0; var2 < var0.length; var2++) {
            if (!var0[var2].u_z_a_d) {
                var1 = var0[var2];
                break;
            }
        }

        if (var1 != null) {
            var1.u_i_a_d = 6;
            var1.u_i_af = 2;
            var1.u_i_al = this.u_i_B;
            var1.u_i_g_d = this.u_i_k_d;
            var1.u_i_k_d = this.u_i_k_d;
            var1.u_z_a_d = true;
            var1.u_i_w = this.u_i_w;
            var1.u_i_s = this.u_i_s;
            var1.u_i_u = this.u_i_u;
            var1.u_i_q = this.u_i_q;
            var1.u_i_y = this.u_i_y;
            var1.u_od_b = this;
            var1.u_i_al = 0;
        }
    }

    private void um_t_328() {
        if (this.u_z_a_d) {
            this.u_i_q = this.u_od_b.u_i_q;
            this.u_i_s = this.u_od_b.u_i_s;
            this.u_i_u = this.u_od_b.u_i_u + u_ai_i_d[this.u_i_al];
            this.u_i_w = this.u_od_b.u_i_w + u_ai_h_d[this.u_i_al];
            this.u_i_x = this.u_od_b.u_i_x;

            while (this.u_i_u >= 1024) {
                this.u_i_u -= 1024;
                this.u_i_q++;
                if (this.u_i_q >= RacingGame.u_i_aq_g) {
                    this.u_i_q = this.u_i_q - RacingGame.u_i_aq_g;
                }
            }

            this.u_i_al++;
            if (this.u_i_al >= u_ai_i_d.length && u_i_am <= 0) {
                this.u_i_al--;
                if (RacingGame.u_od_c != null
                    && this.u_od_b != RacingGame.u_od_c
                    && (Math.abs(RacingGame.u_od_c.u_i_q - this.u_i_q) <= 2 || Math.abs(RacingGame.u_od_c.u_i_q - this.u_i_q) >= RacingGame.u_i_aq_g - 2)) {
                    if (!RacingGame.u_od_c.um_b_201(7)) {
                        RacingGame.u_od_c.um_G_13();
                        RacingGame.u_od_c.um_I_17();
                        RacingGame.u_od_c.um_H_15();
                    } else {
                        try {
                            if (RacingGame.u_od_a_g != null && this.u_od_b == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                                GameEngine.um_a_65(10, 0, 1);
                            }
                        } catch (Exception e) {
                        }

                        this.u_od_b.um_G_13();
                        this.u_od_b.um_I_17();
                        this.u_od_b.um_H_15();
                    }
                }

                if (RacingGame.u_od_b_g != null
                    && this.u_od_b != RacingGame.u_od_b_g
                    && (Math.abs(RacingGame.u_od_b_g.u_i_q - this.u_i_q) <= 2 || Math.abs(RacingGame.u_od_b_g.u_i_q - this.u_i_q) >= RacingGame.u_i_aq_g - 2)) {
                    if (!RacingGame.u_od_b_g.um_b_201(7)) {
                        RacingGame.u_od_b_g.um_G_13();
                        RacingGame.u_od_b_g.um_I_17();
                        RacingGame.u_od_b_g.um_H_15();
                    } else {
                        try {
                            if (RacingGame.u_od_a_g != null && this.u_od_b == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                                GameEngine.um_a_65(10, 0, 1);
                            }
                        } catch (Exception e2) {
                        }

                        this.u_od_b.um_G_13();
                        this.u_od_b.um_I_17();
                        this.u_od_b.um_H_15();
                    }
                }

                if (RacingGame.u_od_a_g != null
                    && this.u_od_b != RacingGame.u_od_a_g
                    && (Math.abs(RacingGame.u_od_a_g.u_i_q - this.u_i_q) <= 2 || Math.abs(RacingGame.u_od_a_g.u_i_q - this.u_i_q) >= RacingGame.u_i_aq_g - 2)) {
                    if (RacingGame.u_od_a_g.um_b_201(7)) {
                        RacingGame.u_od_a_g.um_G_13();
                        RacingGame.u_od_a_g.um_I_17();
                        RacingGame.u_od_a_g.um_H_15();

                        try {
                            if (RacingGame.u_od_a_g != null && this.u_od_b == RacingGame.u_od_a_g && !GameEngine.um_a_56(0)) {
                                GameEngine.um_a_65(10, 0, 1);
                            }
                        } catch (Exception e3) {
                        }
                    } else {
                        this.u_od_b.um_G_13();
                        this.u_od_b.um_I_17();
                        this.u_od_b.um_H_15();
                    }
                }

                u_i_am = 1000;
            }
        }
    }

    private void um_u_330() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this.u_i_C > 4096) {
            var2 = 4096;
        }

        RacingGame.um_a_68(RacingGame.u_i_aQ + 2, var2, var0, var1, 0);
        int var3 = RacingGame.u_aoa_a[20].um_a_52(2);
        if (u_i_am > 0) {
            RacingGame.u_graphics_a.setClip(0, 0, 128, 160);
            if (u_i_am > var3) {
                u_i_am = var3 - 1;
            }

            int var4 = var3 - u_i_am - 1;
            if (this.u_i_A > 0 && this.u_i_A < 128 && this.u_i_B > 0 && this.u_i_B < 160) {
                int var5 = RacingGame.u_aoa_a[20].um_f_262(2, var4);
                RacingGame.u_aoa_a[20].um_a_115(RacingGame.u_graphics_a, var5, this.u_i_A, this.u_i_B, 0);
            }

            u_i_am--;
            if (u_i_am <= 0) {
                this.u_z_a_d = false;
            }
        }
    }

    private void um_v_332() {
        this.um_s_326();
    }

    private void um_w_334() {
        this.um_m_309(4);
        if (this.um_c_221(4) <= 0) {
            this.um_n_315(4);
        }
    }

    private void um_x_336() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this == RacingGame.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = (var4 = (images = RacingGame.u_aaimage_a_g[RacingGame.u_i_aQ + 3]).length) * var2 - 1 >> 12;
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

        RacingGame.um_a_68(RacingGame.u_i_aQ + 3, var2, var0, var1 - var6, 0);
    }

    private void um_y_338() {
        UCls_d var0 = null;
        UCls_d var1 = null;
        UCls_d var2 = null;
        if (this == RacingGame.u_od_c) {
            var0 = RacingGame.u_od_a_g;
            var1 = RacingGame.u_od_b_g;
        } else if (this == RacingGame.u_od_b_g) {
            var0 = RacingGame.u_od_a_g;
            var1 = RacingGame.u_od_c;
        } else {
            if (this != RacingGame.u_od_a_g) {
                System.out.println("trigger rocket error master");
                return;
            }

            this.u_i_ai = 0;
            var0 = RacingGame.u_od_b_g;
            var1 = RacingGame.u_od_c;
        }

        int var3 = this.um_a_92(var0);
        int var4 = this.um_a_92(var1);
        if (var3 < 0 && var4 < 0) {
            if (var3 < var4) {
                var2 = var1;
            } else {
                var2 = var0;
            }
        } else {
            label63: {
                if (var3 <= 0 || var4 <= 0) {
                    if (var3 < 0 && var4 > 0) {
                        var2 = var0;
                        break label63;
                    }

                    if (var3 > 0 && var4 < 0) {
                        var2 = var1;
                        break label63;
                    }
                }

                var2 = null;
            }
        }

        if (var2 != null && !var2.um_b_201(3) && !var2.um_b_201(1)) {
            var2.um_b_204(4, 30);
        }
    }

    private void um_z_340() {
        this.um_m_309(7);
        if (this.um_c_221(7) <= 0) {
            this.um_n_315(7);
        }
    }

    private void um_A_1() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this == RacingGame.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = (var4 = (images = RacingGame.u_aaimage_a_g[RacingGame.u_i_aQ + 4]).length) * var2 - 1 >> 12;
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

        RacingGame.um_a_68(RacingGame.u_i_aQ + 4, var2, var0, var1 - var6, 0);
    }

    private static void um_c_226(int var0, int var1, int var2) {
        if (var0 < u_i_an) {
            RacingGame.u_graphics_a.setColor(u_i_ap);

            for (int var3 = 0; var3 < u_i_an - var0; var3++) {
                int var4 = 30 + var0 * 5 - var3 * 2;
                RacingGame.u_graphics_a.drawArc(var1 - var4 / 2, var2 - var4 / 2, var4, var4, 0, 360);
            }
        }
    }

    private void um_B_3() {
        this.um_b_204(7, 30);
        if (this == RacingGame.u_od_a_g) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(14, 0, 1);
                }

                return;
            } catch (Exception e) {
            }
        }
    }

    private void um_C_5() {
        this.um_m_309(6);
        if (this.um_c_221(6) > 0 && RacingGame.u_ab_a_g[15] <= 0 && RacingGame.u_ab_a_g[6] <= 0) {
            this.u_i_ae = this.um_c_221(6) % 7;
            this.um_f_256();
        } else {
            if (this.um_c_221(6) > 0) {
                RacingGame.u_ab_a_g[15] = 0;
                RacingGame.u_ab_a_g[6] = 0;
            }

            this.um_n_315(6);
            this.u_i_ae = this.um_f_256();
        }
    }

    private void um_D_7() {
        byte var0 = -1;
        if (this.u_i_ae == 0) {
            var0 = u_b_d;
        }

        if (this.u_i_ae == 1) {
            var0 = u_b_h;
        }

        if (this.u_i_ae == 2) {
            var0 = u_b_g;
        }

        if (this.u_i_ae == 3) {
            var0 = u_b_f;
        }

        if (this.u_i_ae == 4) {
            var0 = u_b_e;
        }

        if (this.u_i_ae == 5) {
            var0 = u_b_c;
        }

        if (this.u_i_ae == 6) {
            var0 = u_b_b;
        }

        if (var0 != -1) {
            int var1 = u_oa_a.um_b_198(0);
            int var2 = u_oa_a.um_c_221(0);
            int var3 = RacingGame.u_aoa_a[19].um_b_198(23);
            int var4 = RacingGame.u_aoa_a[19].um_c_221(23);
            RacingGame.u_aoa_a[19].um_a_115(RacingGame.u_graphics_a, 23, (128 - var1 >> 1) - var3 - 5 - 15, 160 - var2 - var4 + 10, 0);
            RacingGame.u_aoa_a[19].um_a_115(RacingGame.u_graphics_a, var0, (128 - var1 >> 1) - var3 - 5 - 15, 160 - var2 - var4 + 10, 0);
        }
    }

    private int um_f_256() {
        this.u_i_ae = GameEngine.randomRange(0, 100000) % 7;
        return this.u_i_ae;
    }

    private void um_E_9() {
        this.um_b_204(6, 15);
    }

    private void um_F_11() {
        this.um_m_309(5);
        this.u_i_g_d = 0;
        if (this.um_c_221(5) <= 0) {
            this.um_n_315(5);
        }
    }

    private void um_G_13() {
        if (!this.um_b_201(3) && !this.um_b_201(1)) {
            if (this == RacingGame.u_od_a_g) {
                this.u_i_ad = 0;
            }
        }
    }

    private void um_H_15() {
        if (!this.um_b_201(3) && !this.um_b_201(1)) {
            if (this == RacingGame.u_od_a_g && RacingGame.u_od_a_g.u_i_Y != 0) {
                this.u_b_a = 3;
            }
        }
    }

    private void um_I_17() {
        if (!this.um_b_201(3) && !this.um_b_201(1)) {
            this.u_i_aq = u_i_ar;
            this.u_i_g_d >>= 3;
        }
    }

    private void um_J_19() {
        if (!this.um_b_201(3) && !this.um_b_201(1)) {
            this.um_n_315(2);
            this.um_b_204(5, 30);
        }
    }

    private void um_K_21() {
        this.um_m_309(2);
        if (this.um_c_221(2) > 3) {
            if (this == RacingGame.u_od_a_g) {
                this.u_i_g_d = RacingGame.u_od_a_g.u_i_k_d;
            } else {
                this.u_i_g_d = RacingGame.u_od_a_g.u_i_k_d * 80 / 100;
            }
        } else if (this.um_c_221(2) <= 3 && this.um_c_221(2) > 0) {
            this.u_i_g_d = this.u_i_g_d - (this.u_i_g_d >> 2);
        } else if (this.um_c_221(2) <= 0) {
            this.um_n_315(2);
        }

        if (RacingGame.u_i_n_g == 5 && RacingGame.u_i_dv == 2) {
            this.u_i_g_d = 0;
        }
    }

    public final void um_h_275(int var0) {
        if (var0 > 0) {
            this.um_n_315(5);
            this.um_b_204(2, var0);
        }
    }

    private void um_L_23() {
        this.um_n_315(5);
        this.um_b_204(2, 30);
    }

    private void um_M_25() {
        this.um_m_309(3);
        if (this.um_c_221(3) <= 0) {
            this.um_n_315(3);
        }
    }

    private void um_N_27() {
        int var0 = this.u_i_A;
        int var1 = this.u_i_B;
        int var2 = this.u_i_C;
        if (this == RacingGame.u_od_a_g) {
            var2 = 4096;
        }

        if (var2 > 4096) {
            var2 = 4096;
        }

        Image[] images;
        int var4;
        int var5 = (var4 = (images = RacingGame.u_aaimage_a_g[RacingGame.u_i_aQ + 6]).length) * var2 - 1 >> 12;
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

        RacingGame.um_a_68(RacingGame.u_i_aQ + 6, var2, var0, var1 - var6, 0);
    }

    private void um_O_29() {
        this.um_b_204(3, 30);
        this.um_n_315(1);
        if (this == RacingGame.u_od_a_g) {
            try {
                if (!GameEngine.um_a_56(0)) {
                    GameEngine.um_a_65(13, 0, 1);
                }

                return;
            } catch (Exception e) {
            }
        }
    }

    private void um_p_321(int var0) {
        this.u_i_af = var0;
        switch (this.u_i_af) {
            case 0:
                this.um_n_313();
                return;
            case 1:
                this.um_q_322();
                return;
            case 2:
                this.um_v_332();
                return;
            case 3:
                this.um_y_338();
                return;
            case 4:
                this.um_B_3();
                return;
            case 5:
                this.um_L_23();
                return;
            case 6:
                this.um_O_29();
                return;
            case 7:
                this.um_H_15();
                this.um_J_19();
        }
    }
}
