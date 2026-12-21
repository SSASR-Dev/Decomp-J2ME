final class UCls_c {
    int u_i_a_c;
    boolean u_z_a;
    int u_i_b_c;
    short[] u_as_a_c;
    int u_i_c_c;
    int u_i_d_c;
    int u_i_e_c;
    int[] u_ai_a_c;
    int[] u_ai_b_c;
    int u_i_f_c;
    int u_i_g_c;
    private int u_i_A;
    private int u_i_B;
    private int u_i_C;
    int u_i_h_c;
    int u_i_i_c;
    private int u_i_D;
    private int u_i_E;
    private int u_i_F;
    private boolean u_z_d;
    private boolean u_z_e;
    static boolean u_z_b;
    int u_i_j_c;
    int u_i_k_c;
    int u_i_l_c;
    private int u_i_G;
    int u_i_m_c;
    int u_i_n_c;
    int u_i_o;
    private int u_i_H;
    int u_i_p;
    int u_i_q;
    int u_i_r;
    private int u_i_I;
    private int u_i_J;
    private int u_i_K;
    private int u_i_L;
    private boolean u_z_f;
    private int u_i_M;
    private int u_i_N;
    boolean u_z_c;
    int u_i_s;
    static int u_i_t;
    static int u_i_u;
    static byte[] u_ab_a_c;
    static byte[] u_ab_b_c;
    private static int u_i_O;
    private static int u_i_P;
    static int u_i_v;
    static int u_i_w;
    private static int u_i_Q;
    private static int u_i_R;
    static int u_i_x;
    private static int u_i_S;
    static int[][] u_aai_a_c;
    static UCls_a u_oa_a = null;
    private static int u_i_T;
    static int u_i_y;
    int u_i_z = 0;
    private static int[] u_ai_c_c = new int[4];
    private static boolean[] u_az_a = new boolean[4];
    private static int u_i_U;
    private static int u_i_V;
    private static int u_i_W;
    byte u_b_a = 0;
    byte u_b_b = 0;
    byte u_b_c = 0;
    byte u_b_d = 9;
    byte u_b_e = 0;
    byte u_b_f = 0;
    byte u_b_g = 0;
    byte u_b_h = 0;

    private void um_g_109() {
        this.u_i_F = 0;
        this.u_z_d = false;
        this.u_z_e = false;
        GameEngine.u_i_v_e = GameEngine.u_i_v_e + GameEngine.u_ai_a_e[19];
        GameEngine.u_ai_a_e[19] = 0;
    }

    static void um_a_2() {
        u_z_b = false;
        GameEngine.u_i_v_e = GameEngine.u_i_v_e + GameEngine.u_ai_a_e[2];
        GameEngine.u_ai_a_e[2] = 0;
    }

    private void um_g_110(int var0) {
        GameEngine.u_ai_a_e[10] = GameEngine.u_ai_a_e[10] + 100;
        if (this.u_i_f_c == 1 && this.u_i_g_c >= 102400 && !this.u_z_c && GameEngine.u_ai_b_e[this.u_i_j_c] != 0 && this.u_i_o <= 0 && this.u_i_F == 0) {
            this.u_i_F = var0;
            this.u_z_d = true;
            this.u_z_e = false;
            if (GameEngine.u_i_c_e == 2) {
                GameEngine.um_c_89();
            }
        }
    }

    UCls_c(int var0) {
        this.u_i_a_c = (byte)var0;
        this.u_ai_a_c = new int[4];
    }

    final void um_a_32(UCls_c var0) {
        this.um_a_17(0, 0, 0, 0);
        this.u_i_e_c = var0.u_i_e_c;
        this.u_i_d_c = var0.u_i_d_c;

        for (int var1 = 0; var1 < 4; var1++) {
            this.u_ai_a_c[var1] = var0.u_ai_a_c[var1];
        }

        this.u_ai_b_c = new int[var0.u_ai_b_c.length];

        for (int var2 = 0; var2 < var0.u_ai_b_c.length; var2++) {
            this.u_ai_b_c[var2] = var0.u_ai_b_c[var2];
        }

        this.u_as_a_c = new short[9];

        for (int var3 = 0; var3 < 9; var3++) {
            this.u_as_a_c[var3] = var0.u_as_a_c[var3];
        }

        this.u_i_h_c = var0.u_i_h_c;
        this.u_i_c_c = var0.u_i_c_c;
    }

    final boolean um_a_3() {
        if (this.u_z_c) {
            return false;
        }

        UCls_c var0 = GameEngine.u_oc_a;
        if (GameEngine.u_z_b_e) {
            return false;
        }

        if (Math.abs(this.u_i_o - var0.u_i_o) > 100) {
            return false;
        }

        int var1;
        int var2;
        if (this.u_i_a_c == 4) {
            var1 = 150;
            var2 = 400;
        } else {
            var1 = this.u_as_a_c[4] >> 1;
            var2 = this.u_as_a_c[5];
        }

        int var3 = var0.u_as_a_c[4] >> 1;
        short var4 = var0.u_as_a_c[5];
        int var5 = this.um_a_31(var0);
        UCls_c var6 = var0;
        UCls_c var7 = this;
        int var8 = um_a_19(this.u_i_q, var7.u_i_k_c, var7.u_i_n_c, var6.u_i_q, var6.u_i_k_c, var6.u_i_n_c);
        int var9 = var4;
        int var10;
        if (var8 > var5) {
            var10 = var5;
            var2 = var8 + var2;
        } else {
            var10 = var8;
            var2 = var5 + var2;
        }

        if (var9 >= var10 && var2 >= 0) {
            var2 = this.u_i_l_c - var1;
            int var11 = this.u_i_l_c + var1;
            int var12;
            if (var0.u_i_l_c < var0.u_i_G) {
                var9 = var0.u_i_l_c - var3;
                var12 = var0.u_i_G + var3;
            } else {
                var9 = var0.u_i_G - var3;
                var12 = var0.u_i_l_c + var3;
            }

            if (var12 < var2 || var11 < var9) {
                return false;
            }

            if (this.u_i_A < 0) {
                this.u_i_g_c >>= 2;
                this.um_h_112(3);
                return true;
            }

            var2 = this.u_i_l_c - this.u_i_G;
            int var13 = this.u_i_C;
            var9 = var0.u_i_l_c - var0.u_i_G;
            var12 = var0.u_i_C;
            var2 -= var9;
            int var14 = var13 - var12;
            if ((var9 = var2 * var2 + var14 * var14) == 0) {
                var14 = 1;
                var9 = 1;
            }

            var12 = (var2 * var2 << 12) / var9;
            var9 = (var14 * var14 << 12) / var9;
            if ((var12 = Math.abs(this.u_i_i_c - (var0.u_i_i_c + u_i_T)) * var12 >> 12 << 10 >> 12) < 500) {
                var12 = 500;
            }

            if (var2 < 0) {
                var12 = -var12;
            }

            int var15 = Math.abs(this.u_i_g_c - var0.u_i_g_c) * var9 >> 12;
            int var16 = 0;
            var16 = var15 << 12 >> 12;
            if (var14 != 0 && var16 < 11377) {
                var16 = 11377;
            }

            if (var14 < 0) {
                var16 = -var16;
            }

            if (var16 < -79644) {
                var16 = -79644;
            }

            this.u_i_i_c -= var12;
            var0.u_i_i_c += var12 >> 1;
            this.u_i_g_c -= var16;
            var0.u_i_g_c += var16;
            boolean var17 = false;
            if (var9 > 1024) {
                if (this.u_i_l_c > var0.u_i_l_c - var3 - var1 && this.u_i_l_c < var0.u_i_l_c + var3 + var1) {
                    if (var8 > 0 && var5 < var4) {
                        this.um_j_116(var4 - var5);
                    } else if (var8 < 0 && var5 > 0) {
                        this.um_j_116(-var5);
                    }
                }
            } else if (var5 >= 0 && var5 <= var4) {
                if (var2 < 0) {
                    this.u_i_l_c = var0.u_i_l_c + var3 + var1;
                } else {
                    this.u_i_l_c = var0.u_i_l_c - var3 - var1;
                }

                var17 = true;
            }

            this.um_i_114(3);
            if (this.u_i_l_c < var0.u_i_l_c) {
                if (var17) {
                    this.um_h_112(2);
                } else {
                    this.um_h_112(3);
                }

                var0.um_h_112(1);
            } else {
                if (var17) {
                    this.um_h_112(1);
                } else {
                    this.um_h_112(3);
                }

                var0.um_h_112(2);
            }

            return true;
        } else {
            return false;
        }
    }

    final void um_b_71() {
        if (!GameEngine.u_z_b_e) {
            int var0 = this.u_as_a_c[4] >> 1;
            int var1;
            int var2;
            if (this.u_i_l_c > this.u_i_G) {
                var1 = this.u_i_G - var0;
                var2 = this.u_i_l_c + var0;
            } else {
                var1 = this.u_i_l_c - var0;
                var2 = this.u_i_G + var0;
            }

            int var3 = this.u_i_k_c;

            while (var3 != this.u_i_j_c) {
                var3 = (var3 + 1) % GameEngine.u_i_r_e;
                int var4;
                int var5;
                if ((var5 = (var4 = GameEngine.u_as_b_e[var3]) & 61440) == 28672 && this.u_i_o == 0) {
                    boolean var6 = false;
                    if (this.u_i_g_c < 227555) {
                        this.u_i_L = 767 * this.u_i_g_c / 227555 << 12;
                    } else {
                        this.u_i_L = 767 << 12;
                    }

                    this.u_i_o = 1;
                }

                if (this.u_i_a_c == 0) {
                    if ((GameEngine.u_ab_d_e[var3] & 255) == 208 && this.u_i_M != 0) {
                        this.u_i_g_c >>= 2;
                    }

                    if (var5 == 12288) {
                        int var7 = var4 & 2047;
                        short[] var8;
                        if ((var8 = GameEngine.u_aas_a[var7]) == null) {
                            return;
                        }

                        var4 &= 2048;
                        int var9 = var8.length;

                        for (byte var10 = 0; var10 < var9; var10 += 2) {
                            var7 = var8[var10];
                            int var11 = var8[var10 + 1];
                            if (var4 != 0) {
                                int var12 = var7;
                                var7 = -var11;
                                var11 = -var12;
                            }

                            int var13 = var11 - var1;
                            int var14 = var2 - var7;
                            if (var13 > 0 && var14 > 0) {
                                if (var13 < 100) {
                                    this.u_i_l_c = var7 + var0;
                                    this.u_i_G = this.u_i_l_c;
                                    this.um_h_112(1);
                                } else if (var14 < 100) {
                                    this.u_i_l_c = var11 - var0;
                                    this.u_i_G = this.u_i_l_c;
                                    this.um_h_112(2);
                                } else {
                                    this.um_j_116(-this.u_i_m_c + (this.u_i_j_c - var3 << 10));
                                }
                            }
                        }
                    } else if (var5 == 4096) {
                        int var15 = var4 & 2047;
                        short var16 = GameEngine.u_as_a_e[var15];
                        var4 = GameEngine.u_ab_c_e[var15] & 255;
                        int var17;
                        if ((var17 = GameEngine.u_ai_d_e[var4]) == 0) {
                            return;
                        }

                        if ((GameEngine.u_i_D_e = GameEngine.um_a_5(var15)) == -1 || GameEngine.u_ai_e_e[GameEngine.u_i_D_e] != 0) {
                            return;
                        }

                        var15 = var16 - (var17 >> 1);
                        int var18;
                        int var19 = (var18 = var16 + (var17 >> 1)) - var1;
                        int var20 = var2 - var15;
                        if (var19 > 0 && var20 > 0) {
                            GameEngine.u_ai_e_e[GameEngine.u_i_D_e] = 1;
                            if (GameEngine.u_aas_b[var4] == null) {
                                if (var19 < 100) {
                                    this.u_i_l_c = var15 + var0;
                                    this.u_i_G = this.u_i_l_c;
                                    this.um_h_112(1);
                                } else if (var20 < 100) {
                                    this.u_i_l_c = var18 - var0;
                                    this.u_i_G = this.u_i_l_c;
                                    this.um_h_112(2);
                                } else {
                                    this.um_j_116(-this.u_i_m_c + (this.u_i_j_c - var3 << 10));
                                    this.u_i_g_c >>= 2;
                                }
                            } else if (var4 == 0) {
                                if (this.u_i_z < 10) {
                                    this.u_i_z++;
                                }

                                this.u_b_d = 0;
                                GameEngine.u_z_a_e = true;
//#if DEV_S40V2AN6101
//#else

                                try {
                                    if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(4)) {
                                        UCls_b.um_f_107();
                                        UCls_b.um_g_110(4);
                                    }
                                } catch (Exception var21) {
                                }
//#endif
                            } else {
                                this.um_a_9(var4);
                            }
                        }
                    } else if (var5 == 32768) {
                        if (this.u_i_o == 0) {
                            this.um_h_112(4);
                        }
                    } else if (var5 != 20480 && var5 == 24576 && this.u_i_p <= GameEngine.u_i_u_e) {
//#if DEV_S40V2AN6101
                        int var21 = var4 & 4095;
                        boolean var22 = false;
                        GameEngine.um_a_35(UCls_b.um_a_6(var21));
//#else
                        int var22 = var4 & 4095;
                        boolean var23 = false;
                        GameEngine.um_a_35(UCls_b.um_a_6(var22));
//#endif
                    }
                } else if (var5 == 4096) {
//#if DEV_S40V2AN6101
                    int var23 = var4 & 2047;
                    short var24 = GameEngine.u_as_a_e[var23];
                    var4 = GameEngine.u_ab_c_e[var23] & 255;
                    int var25;
                    if ((var25 = GameEngine.u_ai_d_e[var4]) == 0) {
//#else
                    int var24 = var4 & 2047;
                    short var25 = GameEngine.u_as_a_e[var24];
                    var4 = GameEngine.u_ab_c_e[var24] & 255;
                    int var26;
                    if ((var26 = GameEngine.u_ai_d_e[var4]) == 0) {
//#endif
                        return;
                    }

//#if DEV_S40V2AN6101
                    if ((GameEngine.u_i_D_e = GameEngine.um_a_5(var23)) == -1 || GameEngine.u_ai_e_e[GameEngine.u_i_D_e] != 0) {
//#else
                    if ((GameEngine.u_i_D_e = GameEngine.um_a_5(var24)) == -1 || GameEngine.u_ai_e_e[GameEngine.u_i_D_e] != 0) {
//#endif
                        return;
                    }

//#if DEV_S40V2AN6101
                    var23 = var24 - (var25 >> 1);
                    int var26 = var24 + (var25 >> 1) - var1;
                    int var27 = var2 - var23;
                    if (var26 > 0 && var27 > 0) {
//#else
                    var24 = var25 - (var26 >> 1);
                    int var27 = var25 + (var26 >> 1) - var1;
                    int var28 = var2 - var24;
                    if (var27 > 0 && var28 > 0) {
//#endif
                        GameEngine.u_ai_e_e[GameEngine.u_i_D_e] = 1;
                        if (GameEngine.u_aas_b[var4] != null) {
                            this.um_a_9(var4);
                        }
                    }
                }
            }

            if (this.u_i_M != 0) {
//#if DEV_S40V2AN6101
                int var28;
                boolean var29 = (var28 = GameEngine.u_ab_b_e[this.u_i_j_c] & 3) == 3 || var28 == 1;
                boolean var30 = var28 == 3 || var28 == 2;
//#else
                int var29;
                boolean var30 = (var29 = GameEngine.u_ab_b_e[this.u_i_j_c] & 3) == 3 || var29 == 1;
                boolean var31 = var29 == 3 || var29 == 2;
//#endif
                if (this.u_i_a_c == 0) {
//#if DEV_S40V2AN6101
                    if (this.u_i_N == 1 && var29) {
//#else
                    if (this.u_i_N == 1 && var30) {
//#endif
                        this.u_i_l_c = this.um_a_1() + (this.u_as_a_c[4] >> 1);
                        this.um_h_112(1);
                    }

//#if DEV_S40V2AN6101
                    if (this.u_i_N == 2 && var30) {
//#else
                    if (this.u_i_N == 2 && var31) {
//#endif
                        this.u_i_l_c = this.um_b_70() - (this.u_as_a_c[4] >> 1);
                        this.um_h_112(2);
                        return;
                    }
//#if DEV_S40V2AN6101
                } else if (this.u_z_c && (this.u_i_M == 1 && this.u_i_N == 1 && var29 || this.u_i_M == 1 && this.u_i_N == 2 && var30 || this.u_i_M == 2)) {
//#else
                } else if (this.u_z_c && (this.u_i_M == 1 && this.u_i_N == 1 && var30 || this.u_i_M == 1 && this.u_i_N == 2 && var31 || this.u_i_M == 2)) {
//#endif
                    this.um_i_114(100);
                    this.u_i_g_c >>= 2;
                }
            }

            return;
        }
    }

    final void um_a_9(int var0) {
        if (var0 == 1) {
            if ((this.u_b_a != 0 || this.u_b_b == 2) && this.u_b_b != 4) {
                GameEngine.u_ai_e_e[GameEngine.u_i_D_e] = 0;
            } else {
                this.u_b_d = 0;
                if (this.u_i_a_c == 0) {
                    this.u_b_a = 30;
                } else {
                    this.u_b_a = 15;
                }

                this.u_b_b = 1;
            }
        } else {
            if (var0 == 2 || var0 == 3 || var0 == 4) {
                if (var0 == 2 || var0 == 3) {
                    GameEngine.u_ai_e_e[GameEngine.u_i_D_e] = 0;
                }

                if (this.u_b_f > 0 && (this.u_b_f & 64) == 64 && (this.u_b_f & 63) >= 32 || this.u_b_f > 0 && (this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 8
                    )
                 {
                    return;
                }

                if (this.u_i_a_c == 0) {
                    u_i_y = 2000;
                    GameEngine.u_oc_a.u_i_f_c = 0;
                }

                this.u_i_s = 14000;
                GameEngine.u_z_a_e = true;
                this.u_i_z = 0;
                if (this.u_i_a_c == 0) {
                    GameEngine.u_z_a_e = true;
                }
            }
        }
    }

    private void um_h_112(int var0) {
        this.u_z_c = true;
        if (this.u_i_a_c == 0) {
            this.um_g_109();
        }

        if (var0 == 1) {
            GameEngine.u_i_C_e -= 300;
            if (this.u_i_a_c == 0) {
                if (this.u_i_i_c + u_i_T < 50) {
                    this.u_i_i_c = 50 - u_i_T;
                }

                GameEngine.um_a_13(1600, 2);
            } else {
                this.u_i_D = -1;
            }

            this.u_i_s = 1600;
        } else if (var0 == 2) {
            GameEngine.u_i_C_e -= 300;
            if (this.u_i_a_c == 0) {
                if (this.u_i_i_c + u_i_T > -50) {
                    this.u_i_i_c = -50 - u_i_T;
                }

                GameEngine.um_a_13(1600, 2);
            } else {
                this.u_i_D = 1;
            }

            this.u_i_s = 1600;
        } else if (var0 == 4) {
            this.u_i_s = 12000;
            GameEngine.u_i_C_e -= 1000;
        } else {
            this.u_i_s = 1600;
        }
//#if DEV_S40V2AN6101
//#else

        try {
            if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(1)) {
                UCls_b.um_f_107();
                UCls_b.um_g_110(1);
            }
        } catch (Exception var1) {
        }
//#endif
    }

    final boolean um_a_10(int var0) {
        int var1;
        if ((var1 = (GameEngine.u_ai_k_e[var0] * this.u_i_m_c >> 12) + GameEngine.u_ai_h_e[var0]) <= 0) {
            return false;
        }

        int var2 = (GameEngine.u_ai_j_e[var0] * this.u_i_m_c >> 12) + this.u_i_l_c + GameEngine.u_ai_g_e[var0];
        var0 = (GameEngine.u_ai_l[var0] * this.u_i_m_c >> 12) + GameEngine.u_ai_i_e[var0];
        var2 = 64 + var2 * GameEngine.u_i_h_e / var1;
        int var3 = GameEngine.u_i_m_e - var0 * GameEngine.u_i_h_e / var1;
        if (this.u_i_o == 0) {
            var0 = var3;
        } else {
            var0 += this.u_i_o;
            var0 = GameEngine.u_i_m_e - var0 * GameEngine.u_i_h_e / var1;
        }

        var1 = 2621440 / var1;
        this.u_i_r = var2;
        this.u_i_I = var0;
        this.u_i_J = var1;
        return true;
    }

    final void um_c_89() {
        GameEngine.um_b_71();
        switch (this.u_i_a_c) {
            case 0:
                int var0 = this.u_i_I;
                int var1 = this.u_i_r;
                if (u_i_v > 0) {
                    UCls_a var2 = GameEngine.u_aoa_a[0];
                    int var3 = 1600 - u_i_v;
//#if DEV_S40V2AN6101
                    boolean var4 = false;
//#else
                    int var4 = 0;
//#endif
                    int var5 = var3;
                    int var6 = var0;
//#if DEV_S40V2AN6101
                    int var7 = var1;
                    boolean var8 = false;
                    UCls_a var9 = var2;
                    int var10 = var2.um_a_1();
                    if ((var5 = var5 * var10 / 1600) > var10 - 1) {
                        var5 = var10 - 1;
//#else
                    var4 = var1;
                    boolean var7 = false;
                    UCls_a var8 = var2;
                    int var9 = var2.um_a_1();
                    if ((var5 = var5 * var9 / 1600) > var9 - 1) {
                        var5 = var9 - 1;
//#endif
                    }

//#if DEV_S40V2AN6101
                    var9.um_a_49(GameEngine.u_graphics_a, 0, var5, var7, var6);
//#else
                    var8.um_a_49(GameEngine.u_graphics_a, 0, var5, var4, var6);
//#endif
                }

                if (GameEngine.u_i_a_e == 50) {
                    u_i_O = 0;
                }

                var0 += u_i_O;
//#if DEV_S40V2AN6101
                int var11 = var0;
                int var12 = var1;
                UCls_c var13 = this;
//#else
//#endif
                if (GameEngine.u_oc_a.u_b_f != 0 && (GameEngine.u_oc_a.u_b_f & 64) == 64) {
//#if DEV_S40V2AN6101
                    boolean var14 = false;
//#else
                    int var10 = 0;
//#endif
                    switch (GameEngine.u_oc_a.u_b_f & 63) {
                        case 8:
//#if DEV_S40V2AN6101
                            GameEngine.u_aoa_a[9].um_b_83(GameEngine.u_graphics_a, 2, var12 - 20, var11 - 30, 0);
//#else
                            GameEngine.u_aoa_a[9].um_b_83(GameEngine.u_graphics_a, 2, var1 - 20, var0 - 30, 0);
//#endif
                            return;
                        case 32:
//#if DEV_S40V2AN6101
                            int var15 = 2 + (var13.u_i_D > 0 ? 1 : (var13.u_i_D < 0 ? -1 : 0));
                            u_oa_a.um_b_83(GameEngine.u_graphics_a, var15 + 6, var12, var11, 0);
//#else
                            var10 = 2 + (this.u_i_D > 0 ? 1 : (this.u_i_D < 0 ? -1 : 0));
                            u_oa_a.um_b_83(GameEngine.u_graphics_a, var10 + 6, var1, var0, 0);
//#endif
                            return;
                    }
                }

//#if DEV_S40V2AN6101
                switch (var13.u_i_D) {
//#else
                switch (this.u_i_D) {
//#endif
                    case -2:
//#if DEV_S40V2AN6101
                        int var16 = 2 + var13.u_i_D;
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var16, 0, var12, var11);
//#else
                        int var11 = 2 + this.u_i_D;
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var11, 0, var1, var0);
//#endif
                        break;
                    case -1:
                    case 1:
//#if DEV_S40V2AN6101
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, 2 + var13.u_i_D, 0, var12, var11);
//#else
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, 2 + this.u_i_D, 0, var1, var0);
//#endif
                        break;
                    case 0:
//#if DEV_S40V2AN6101
                        boolean var17 = false;
                        byte var18;
                        if (var13.u_i_f_c == 0) {
                            var18 = 5;
//#else
                        byte var12 = 0;
                        if (this.u_i_f_c == 0) {
                            var12 = 5;
//#endif
                        } else {
//#if DEV_S40V2AN6101
                            var18 = 2;
//#else
                            var12 = 2;
//#endif
                        }

//#if DEV_S40V2AN6101
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var18, 0, var12, var11);
//#else
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var12, 0, var1, var0);
//#endif
                        break;
                    case 2:
//#if DEV_S40V2AN6101
                        int var19 = 2 + var13.u_i_D;
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var19, 0, var12, var11);
//#else
                        int var13 = 2 + this.u_i_D;
                        u_oa_a.um_a_49(GameEngine.u_graphics_a, var13, 0, var1, var0);
//#endif
                }

                if (GameEngine.u_oc_a.u_b_f != 0 && (GameEngine.u_oc_a.u_b_f & 64) == 64) {
//#if DEV_S40V2AN6101
                    boolean var20 = false;
                    int var21 = 0;
//#else
                    int var14 = 0;
                    var14 = 0;
//#endif
                    switch (GameEngine.u_oc_a.u_b_f & 63) {
                        case 5:
//#if DEV_S40V2AN6101
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 1, var12 - 20, var11 - 38, 0);
//#else
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 1, var1 - 20, var0 - 38, 0);
//#endif
                            break;
                        case 31:
//#if DEV_S40V2AN6101
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 3, var12, var11 - 38, 0);
//#else
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 3, var1, var0 - 38, 0);
//#endif
                            break;
                        case 33:
//#if DEV_S40V2AN6101
                            var21 = 16744640;
//#else
                            var14 = 16744640;
//#endif
                        case 34:
//#if DEV_S40V2AN6101
                            if (var21 == 0) {
                                var21 = 16776960;
//#else
                            if (var14 == 0) {
                                var14 = 16776960;
//#endif
                            }
                        case 35:
//#if DEV_S40V2AN6101
                            if (var21 == 0) {
                                var21 = 12632256;
//#else
                            if (var14 == 0) {
                                var14 = 12632256;
//#endif
                            }

//#if DEV_S40V2AN6101
                            GameEngine.u_graphics_a.setColor(var21);
                            GameEngine.u_graphics_a.drawArc(var12 - 25, var11 - 25 - 5, 50, 50, 0, 360);
                            GameEngine.u_graphics_a.drawArc(var12 - 24, var11 - 24 - 5, 48, 48, 0, 360);
                            GameEngine.u_graphics_a.drawArc(var12 - 23, var11 - 23 - 5, 46, 46, 0, 360);
//#else
                            GameEngine.u_graphics_a.setColor(var14);
                            GameEngine.u_graphics_a.drawArc(var1 - 25, var0 - 25 - 5, 50, 50, 0, 360);
                            GameEngine.u_graphics_a.drawArc(var1 - 24, var0 - 24 - 5, 48, 48, 0, 360);
                            GameEngine.u_graphics_a.drawArc(var1 - 23, var0 - 23 - 5, 46, 46, 0, 360);
//#endif
                    }
                }

                if (GameEngine.u_oc_a.u_b_d < 9) {
//#if DEV_S40V2AN6101
                    int var22 = GameEngine.u_oc_a.u_b_d * 3 + 2;
//#else
                    int var15 = GameEngine.u_oc_a.u_b_d * 3 + 2;
//#endif
                    GameEngine.u_graphics_a.setColor(15773744);
//#if DEV_S40V2AN6101
                    GameEngine.u_graphics_a.drawArc(var12 - (var22 >> 1), var11 - (var22 >> 1) - 5, var22, var22, 0, 360);
//#else
                    GameEngine.u_graphics_a.drawArc(var1 - (var15 >> 1), var0 - (var15 >> 1) - 5, var15, var15, 0, 360);
//#endif
                }

                if (GameEngine.u_z_c_e) {
                    if (--GameEngine.u_i_z_e <= -2) {
                        GameEngine.u_z_c_e = false;
//#if DEV_S40V2AN6101
                        var13.u_i_z = 0;
                        var13.u_i_g_c = 0;
//#else
                        this.u_i_z = 0;
                        this.u_i_g_c = 0;
//#endif
                        GameEngine.u_z_a_e = true;
                        return;
                    }

                    if (GameEngine.u_i_z_e > 0) {
                        if (GameEngine.u_i_A_e == 0) {
//#if DEV_S40V2AN6101
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 2, var12, var11, 0);
//#else
                            GameEngine.u_aoa_a[8].um_b_83(GameEngine.u_graphics_a, 2, var1, var0, 0);
//#endif
                            return;
                        }
                    } else {
//#if DEV_S40V2AN6101
                        int[] var23 = new int[]{4, 7};
                        GameEngine.um_a_18(6 + var23[GameEngine.u_i_A_e], 1000000, var12 - 13, var11 - 25, 0);
//#else
                        if (GameEngine.u_i_z_e == 0) {
                            try {
                                if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(1)) {
                                    UCls_b.um_f_107();
                                    UCls_b.um_g_110(1);
                                }
                            } catch (Exception var16) {
                            }
                        }

                        int[] var17 = new int[]{4, 7};
                        GameEngine.um_a_18(6 + var17[GameEngine.u_i_A_e], 1000000, var1 - 13, var0 - 25, 0);
//#endif
                    }
                }

                return;
            case 1:
//#if DEV_S40V2AN6101
                int var24 = this.u_i_J;
                int var25 = this.u_i_I;
                int var26 = this.u_i_r;
                byte var27 = 0;
                int var28 = 0;
                int var29;
                if ((var29 = this.u_i_j_c - GameEngine.u_ai_f_e[0]) < 0) {
                    var29 = this.u_i_j_c + GameEngine.u_i_r_e - GameEngine.u_ai_f_e[0];
//#else
                int var18 = this.u_i_J;
                int var19 = this.u_i_I;
                int var20 = this.u_i_r;
                byte var21 = 0;
                int var22 = 0;
                int var23;
                if ((var23 = this.u_i_j_c - GameEngine.u_ai_f_e[0]) < 0) {
                    var23 = this.u_i_j_c + GameEngine.u_i_r_e - GameEngine.u_ai_f_e[0];
//#endif
                }

//#if DEV_S40V2AN6101
                label148: {
                    int var30 = GameEngine.u_ai_m[var29] - GameEngine.u_i_i_e;
                    int var31 = this.u_i_l_c - GameEngine.u_oc_a.u_i_l_c;
                    int var32;
                    if (var24 < 1877) {
                        var27 = 0;
                        var32 = 0;
                    } else if (Math.abs(var30) < 68) {
                        if (Math.abs(var31) >= var29 * 10) {
                            var27 = 1;
                            var28 = var31 < 0 ? 0 : 1;
                            break label148;
//#else
                label161: {
                    int var24 = GameEngine.u_ai_m[var23] - GameEngine.u_i_i_e;
                    var22 = this.u_i_l_c - GameEngine.u_oc_a.u_i_l_c;
                    int var25;
                    if (var18 < 1877) {
                        var21 = 0;
                        var25 = 0;
                    } else if (Math.abs(var24) < 68) {
                        if (Math.abs(var22) >= var23 * 10) {
                            var21 = 1;
                            var22 = var22 < 0 ? 0 : 1;
                            break label161;
//#endif
                        }

//#if DEV_S40V2AN6101
                        var27 = 0;
                        var32 = 0;
//#else
                        var21 = 0;
                        var25 = 0;
//#endif
                    } else {
//#if DEV_S40V2AN6101
                        var27 = 1;
                        var32 = var31 < 0 ? 0 : 1;
//#else
                        var21 = 1;
                        var25 = var22 < 0 ? 0 : 1;
//#endif
                    }

//#if DEV_S40V2AN6101
                    var28 = var32;
//#else
                    var22 = var25;
//#endif
                }

//#if DEV_S40V2AN6101
                GameEngine.um_a_18(var27, var24, var26, var25, var28);
//#else
                GameEngine.um_a_18(var21, var18, var20, var19, var22);
//#endif
                if (!GameEngine.u_z_b_e && this.u_i_b_c >= 0) {
//#if DEV_S40V2AN6101
                    int var33 = var24;
                    int var34 = var25;
                    int var35 = var26;
                    UCls_c var36 = this;
                    var26 = this.um_a_31(GameEngine.u_oc_a);
                    if (var36.u_i_a_c == 1) {
//#else
                    int var26 = var18;
                    int var27 = var19;
                    int var28 = var20;
                    UCls_c var29 = this;
                    var20 = this.um_a_31(GameEngine.u_oc_a);
                    if (var29.u_i_a_c == 1) {
//#endif
                        GameEngine.u_graphics_a.setColor(16711680);
                    } else {
                        GameEngine.u_graphics_a.setColor(255);
                    }

//#if DEV_S40V2AN6101
                    if (var26 > -300) {
                        if (var35 >= 128) {
                            GameEngine.um_a_20(116, 110, 116, 98, 128, 104);
//#else
                    if (var20 > -300) {
                        if (var28 >= 128) {
                            GameEngine.um_a_20(116, 86, 116, 74, 128, 80);
//#endif
                            return;
                        }

//#if DEV_S40V2AN6101
                        if (var35 <= 0) {
                            GameEngine.um_a_20(12, 110, 12, 98, 0, 104);
//#else
                        if (var28 <= 0) {
                            GameEngine.um_a_20(12, 86, 12, 74, 0, 80);
//#endif
                            return;
                        }

//#if DEV_S40V2AN6101
                        if (var36.u_i_a_c == 1) {
                            var24 = Math.min(Math.max(var33 * -40 >> 12, -20), 0);
                            UCls_a var37 = GameEngine.u_aoa_b[0];
                            int var38 = u_aai_a_c[var36.u_i_b_c][2];
                            if (GameEngine.u_i_t_e == u_aai_a_c[var36.u_i_b_c][2]) {
                                var38++;
//#else
                        if (var29.u_i_a_c == 1) {
                            var18 = Math.min(Math.max(var26 * -40 >> 12, -20), 0);
                            UCls_a var30 = GameEngine.u_aoa_b[0];
                            int var31 = u_aai_a_c[var29.u_i_b_c][2];
                            if (GameEngine.u_i_t_e == u_aai_a_c[var29.u_i_b_c][2]) {
                                var31++;
//#endif
                            }

//#if DEV_S40V2AN6101
                            var26 = var38 + 1;
                            if (var38 < 3) {
                                var37.um_b_74(1);
//#else
                            var20 = var31 + 1;
                            if (var31 < 3) {
                                var30.um_b_74(1);
//#endif
                            } else {
//#if DEV_S40V2AN6101
                                var37.um_b_74(0);
//#else
                                var30.um_b_74(0);
//#endif
                            }

//#if DEV_S40V2AN6101
                            var24 -= var37.u_as_d[2] + var37.u_as_d[1];
                            var37.um_b_83(GameEngine.u_graphics_a, var26 + 2, var35 + -3, var34 + var24, 0);
                            var37.um_b_74(0);
//#else
                            var18 -= var30.u_as_d[2] + var30.u_as_d[1];
                            var30.um_b_83(GameEngine.u_graphics_a, var20 + 2, var28 + -3, var27 + var18, 0);
                            var30.um_b_74(0);
//#endif
                            return;
                        }
                    } else {
//#if DEV_S40V2AN6101
                        if (var33 > 8192) {
                            var35 = (var35 << 13) / var33;
//#else
                        if (var26 > 8192) {
                            var28 = (var28 << 13) / var26;
//#endif
                        }

//#if DEV_S40V2AN6101
                        GameEngine.um_a_20(var35, 132, var35 + 6, 126, var35 - 6, 126);
//#else
                        GameEngine.um_a_20(var28, 100, var28 + 6, 94, var28 - 6, 94);
//#endif
                    }
                }

                return;
        }
    }

    static void um_b_74(int var0) {
        if (u_i_Q >= 0 && (u_i_R += var0) > 0) {
            um_d_100();
        }
    }

    static void um_d_100() {
        u_i_Q = -1;
        u_i_R = 0;
    }

    private void um_i_114(int var0) {
        if (this.u_i_a_c == 1 || this.u_i_a_c == 3 && this.u_i_s <= 0) {
            u_aai_a_c[this.u_i_b_c][0] = u_aai_a_c[this.u_i_b_c][0] - var0;
            if (u_aai_a_c[this.u_i_b_c][0] < 0) {
                u_aai_a_c[this.u_i_b_c][0] = 0;
            }
        }
    }

    private void um_h_111() {
        u_aai_a_c[this.u_i_b_c][0] = u_aai_a_c[this.u_i_b_c][1];
    }

    static void um_e_104() {
        UCls_c var0 = GameEngine.u_oc_b;
        int var1 = GameEngine.u_i_c_e;
        if (GameEngine.u_i_c_e != 1 && var1 != 2) {
            if (var1 == 0 || var1 == 3 || var1 == 5 || var1 == 8) {
                var0.um_a_17(GameEngine.u_oc_a.u_i_p, GameEngine.u_oc_a.u_i_j_c, GameEngine.u_oc_a.u_i_m_c, 4608);
                var0.u_i_b_c = GameEngine.u_i_s_e - 1;
                var0.u_z_a = true;
                var0.u_i_l_c = 0;
                var0.u_i_g_c = 0;
                var0.um_h_111();
            }
        }
    }

    private void um_a_55(boolean param0) { int var0 = param0 ? 1 : 0;
        if (GameEngine.u_i_c_e == 0 || GameEngine.u_i_c_e == 3 || GameEngine.u_i_c_e == 5 || GameEngine.u_i_c_e == 8) {
            int var1 = 0;
            if ((var1 = this.u_i_b_c + (((var0) != 0) ? -1 : 1)) < 0 || var1 >= GameEngine.u_i_s_e) {
                return;
            }

            int var2 = this.u_i_b_c;
            this.um_a_17(GameEngine.u_oc_a.u_i_q, GameEngine.u_oc_a.u_i_k_c, GameEngine.u_oc_a.u_i_n_c, ((var0) != 0) ? 9216 : -1000);
            u_aai_a_c[var1][2] = u_aai_a_c[var2][2] + (((var0) != 0) ? -1 : 1);
            this.u_i_b_c = var1;
            UCls_c var3 = this;
            byte var4 = GameEngine.u_b_a_e;
            var2 = GameEngine.u_i_p_e;
            int var5 = GameEngine.u_i_q_e;
            u_i_U = var4;
            u_ai_c_c[0] = var5;

            for (int var6 = 1; var6 < u_i_U; var6++) {
                u_ai_c_c[var6] = u_ai_c_c[var6 - 1] + var2;
            }

            u_i_V = var3.um_a_5(u_i_V);
            u_i_W = GameEngine.u_oc_a.um_a_5(u_i_W);
            var2 = GameEngine.u_ab_b_e[var3.u_i_j_c] >> 2 & 3;

            for (int var7 = 0; var7 < var2; var7++) {
                u_az_a[var7] = true;
            }

            var2 = GameEngine.u_ab_b_e[var3.u_i_j_c] >> 4 & 3;

            for (int var8 = GameEngine.u_b_a_e - 1; var8 >= GameEngine.u_b_a_e - var2; var8--) {
                u_az_a[var8] = true;
            }

            var0 = 0;
            var0 = -1;

            for (int var9 = 0; var9 < u_i_U; var9++) {
                if (!u_az_a[var9]) {
                    if (var0 == -1) {
                        var0 = (var9);
                    } else {
                        var2 = Math.abs(0 - var9);
                        var5 = Math.abs(0 - var0);
                        if (var2 < var5) {
                            var0 = (var9);
                        } else if (var2 == var5) {
                            var0 = (var9);
                        }
                    }
                }
            }

            this.u_i_l_c = var0;
            this.u_z_a = true;
            this.u_i_g_c = GameEngine.u_oc_a.u_i_g_c;
            this.um_h_111();
        }
    }

    private int um_a_5(int var0) {
        int var1 = this.u_i_l_c - this.u_as_a_c[4] / 2;
        int var2 = this.u_i_l_c + this.u_as_a_c[4] / 2;

        for (int var3 = 0; var3 < u_i_U; var3++) {
            int var4 = u_ai_c_c[var3] - GameEngine.u_i_p_e / 2;
            int var5 = u_ai_c_c[var3] + GameEngine.u_i_p_e / 2;
            if (var1 >= var4 && var2 <= var5) {
                return var3;
            }
        }

        return var0;
    }

    final void um_c_90(int var0) {
        if (this.u_z_a) {
            this.um_i_113();
            if (GameEngine.u_z_b_e) {
                this.u_i_g_c = this.u_i_A = GameEngine.u_oc_a.u_i_g_c;
                this.u_i_i_c = 0;
                this.um_a_23(var0, 0, false);
                this.u_i_D = -1;
            } else {
                int var1 = um_a_19(this.u_i_p, this.u_i_j_c, this.u_i_m_c, GameEngine.u_oc_a.u_i_q, GameEngine.u_oc_a.u_i_k_c, GameEngine.u_oc_a.u_i_n_c);
                int var2 = GameEngine.u_oc_a.u_ai_a_c[1] * (26 - (this.u_i_b_c >> 1)) >> 5;
                if (var1 > 9716) {
                    var2 >>= 4;
                    this.um_a_55(false);
                } else if (var1 <= 2048 && var1 <= -1000 && var1 < -1500) {
                    this.um_a_55(true);
                }

                if (!this.u_z_c) {
                    this.u_i_l_c = this.u_i_l_c + (var0 * (-this.u_i_l_c * 12 >> 4) >> 12);
                    this.u_i_A = var2;
                    if (this.u_b_h > 0) {
                        this.u_i_A = this.u_i_A + this.u_i_A * this.u_b_h / 100;
                    }

                    if (GameEngine.u_oc_a.u_b_h < 0) {
                        this.u_i_A = this.u_i_A + this.u_i_A * GameEngine.u_oc_a.u_b_h / 100;
                    }
                }

                if (this.u_i_s > 0) {
                    this.u_i_s--;
                    this.u_i_A >>= 2;
                }

                this.um_a_23(var0, 0, false);
            }
        }
    }

    final void um_a_17(int var0, int var1, int var2, int var3) {
        this.u_i_l_c = 0;
        this.u_i_G = this.u_i_l_c;
        this.u_i_p = var0;
        this.u_i_j_c = var1;
        this.u_i_m_c = var2;
        this.um_j_116(var3);
        this.u_i_q = this.u_i_p;
        this.u_i_n_c = this.u_i_m_c;
        this.u_i_k_c = this.u_i_j_c;
        this.u_i_o = 0;
        this.u_i_L = 0;
        this.u_i_K = 0;
        this.u_i_g_c = 0;
        this.u_i_B = 0;
        this.u_i_C = 0;
        this.u_i_f_c = 1;
        this.u_i_A = this.u_ai_a_c[this.u_i_f_c];
        this.u_z_c = false;
        this.u_i_s = 0;
        this.u_i_i_c = 0;
        this.u_i_D = 0;
        this.u_i_E = this.u_i_D;
        this.u_i_b_c = -1;
        if (this.u_i_a_c == 0) {
            u_i_O = 0;
            u_i_P = 1200;
            this.u_i_b_c = 2;
        }

        this.u_i_M = 0;
    }

    final void um_f_107() {
        this.u_ai_a_c = null;
        this.u_as_a_c = null;
    }

    private void um_i_113() {
        if (this.u_b_d < 9) {
            this.u_b_d++;
        }

        if (this.u_b_a > 0 && this.u_b_b != -1) {
            this.u_b_a--;
            if (this.u_b_a <= 0 && this.u_b_b == 1) {
                this.u_b_a = 0;
                if (this.u_i_a_c != 0) {
                    this.u_b_a = 1;
                }

                this.u_b_b = 2;
                this.u_b_c = (byte)UCls_b.um_a_12(0, 7);
                if (this.u_b_c == 6) {
                    this.u_b_c = (byte)(this.u_b_c + (byte)GameEngine.u_i_G_e);
                }
            } else if (this.u_b_a <= 0 && this.u_b_b == 2) {
                if (this.u_i_a_c != 0) {
                    this.um_a_15(this.u_i_j_c, this.u_i_l_c, this.u_i_o);
                }

                this.u_b_a = 0;
                this.u_b_b = -1;
                this.u_b_e = 1;
            }
        } else if (this.u_b_g > 0 && this.u_b_f > 0) {
            this.u_b_g--;
            if (this.u_b_g <= 0) {
                this.u_b_f = 0;
                this.u_b_g = 0;
                this.u_b_h = 0;
            }
        }

        if (this.u_i_a_c != 0 && this.u_i_s <= 0) {
            this.u_z_c = false;
            this.u_i_g_c = this.u_i_A;
        }
    }

    final void um_d_101(int var0) {
        this.u_i_E = this.u_i_D;
        this.um_i_113();
        if (GameEngine.u_z_c_e) {
            if (GameEngine.u_i_t_e == 3 || (this.u_b_f & 64) == 64 && ((this.u_b_f & 63) >= 31 || (this.u_b_f & 63) >= 32 || (this.u_b_f & 63) == 8)) {
                GameEngine.u_z_c_e = false;
                GameEngine.u_i_A_e = 0;
            }
        } else if (!GameEngine.u_z_b_e
            && GameEngine.u_i_u_e == 3
            && GameEngine.u_i_c_e != 8
            && !GameEngine.u_z_c_e
            && this.u_b_f == 0
            && GameEngine.u_i_t_e < 3
            && 3 > GameEngine.u_i_y_e) {
            int var1 = UCls_b.um_a_12(0, 200);
            if (GameEngine.um_a_1() - GameEngine.u_j_a_e > 15000 * (GameEngine.u_i_y_e + 1)) {
                var1 = 29;
            } else if (GameEngine.um_a_1() - GameEngine.u_j_a_e < 15000 * (GameEngine.u_i_y_e + 1)) {
                var1 = 30;
            }

            if (var1 > 28 && var1 < 30) {
                GameEngine.u_z_c_e = true;
                GameEngine.u_i_z_e = 15;
                GameEngine.u_i_A_e = (var1 + GameEngine.u_i_y_e) % 2;
                GameEngine.u_i_y_e++;
            }
        }

        um_b_74(var0);
        if (u_i_v > 0) {
            u_i_v -= var0;
        }

        if (GameEngine.u_z_b_e) {
            if (this.u_i_F != 0) {
                this.um_g_109();
            }

            this.u_i_i_c = 0;
            u_i_y = 0;
            this.u_i_g_c -= var0 * 113777 >> 12;
            if (this.u_i_g_c < 0) {
                this.u_i_g_c = 0;
            }

            this.u_i_A = this.u_i_g_c;
            this.um_a_23(var0, 0, false);
            u_i_S += var0;
            if (this.u_i_s > 0) {
                this.u_i_s -= var0;
            }

            if (this.u_i_s < 0) {
                this.u_i_f_c = 1;
                if (this.u_i_g_c > 68266) {
                    if (this.u_i_D == 0) {
                        if (u_i_S > 1200) {
                            if (this.u_i_l_c > 0) {
                                this.u_i_D = -1;
                            } else {
                                this.u_i_D = 1;
                            }

                            u_i_S = 0;
                        }

                        u_i_x = -1;
                    } else if (u_i_S > 800) {
                        u_i_S = 0;
                        if (this.u_i_D < 0) {
                            if (this.u_i_D > -2) {
                                this.u_i_D--;
                            }
                        } else if (this.u_i_D > 0 && this.u_i_D < 2) {
                            this.u_i_D++;
                        }
                    }
                } else {
                    u_i_x = -1;
                }
            }

            GameEngine.u_i_g_e |= 65536;
        } else {
            boolean var2;
            int var3;
            if (var2 = this.u_i_o == 0) {
                var3 = 0;
            } else {
                var3 = this.u_i_i_c + ((this.u_i_i_c >> 4) * var0 >> 12);
            }

            if (GameEngine.u_i_a_e != 50) {
                if (GameEngine.u_ab_a_e[5] > 0) {
                    var3 = -this.u_i_h_c;
                    if (this.u_i_F != 0) {
                        var3 >>= 2;
                    }

                    if ((this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 5) {
                        var3 = this.u_i_h_c;
                    }
                } else if (GameEngine.u_ab_a_e[7] > 0) {
                    var3 = this.u_i_h_c;
                    if (this.u_i_F != 0) {
                        var3 >>= 2;
                    }

                    if ((this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 5) {
                        var3 = -this.u_i_h_c;
                    }
                } else if (GameEngine.u_ab_a_e[3] <= 0 || GameEngine.u_i_c_e == 7 && GameEngine.u_i_w_e == 2) {
                    if (GameEngine.u_ab_a_e[1] > 0) {
                        if (this.u_i_o == 0) {
                            boolean var4 = false;
                            if (this.u_i_g_c < 227555) {
                                this.u_i_L = 767 * this.u_i_g_c / 227555 << 12;
                            } else {
                                this.u_i_L = 767 << 12;
                            }

                            this.u_i_o = 1;
                        }
                    } else if (GameEngine.u_ab_a_e[6] > 0 && (this.u_b_a > 0 && this.u_b_b == 1 || this.u_b_b == 2)) {
                        if (1 == this.u_b_b) {
                            this.u_b_a = 0;
                            this.u_b_b = 2;
                            if (this.u_b_c == 6) {
                                this.u_b_c = (byte)(this.u_b_c + (byte)GameEngine.u_i_G_e);
                            }
                        } else if (this.u_b_b == 2) {
                            this.um_a_15(this.u_i_j_c, this.u_i_l_c, this.u_i_o);
                            this.u_b_b = -1;
                            this.u_b_e = 1;
                            this.u_b_a = 0;
                        }
                    }
                } else if (GameEngine.u_i_c_e != 6 && GameEngine.u_oc_a.u_i_z > 0) {
                    this.u_b_g = (byte)(50 * Math.min(GameEngine.u_oc_a.u_i_z, 10) / 10);
                    this.u_b_f = 94;
                    this.u_b_h = 30;
                    this.u_i_z = 0;
                    GameEngine.u_z_a_e = true;
//#if DEV_S40V2AN6101
//#else

                    try {
                        if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(2)) {
                            UCls_b.um_f_107();
                            UCls_b.um_g_110(2);
                        }
                    } catch (Exception var5) {
                    }
//#endif
                }

                if (GameEngine.u_ab_a_e[9] > 0 || GameEngine.u_i_c_e == 7 && GameEngine.u_i_w_e == 2) {
                    if (this.u_i_f_c != 0) {
                        if (this.u_i_f_c > 1) {
                            u_i_y = 0;
                        }

                        this.u_i_f_c = 0;
//#if DEV_S40V2AN6101
//#else

                        try {
                            if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(3)) {
                                UCls_b.um_f_107();
                                UCls_b.um_g_110(3);
                            }
                        } catch (Exception var6) {
                        }

//#endif
                        GameEngine.u_i_l_e = 6000;
                    }
                } else if (u_i_y <= 0) {
                    this.u_i_f_c = 1;
//#if DEV_S40V2AN6101
//#else

                    try {
                        if (this.u_i_g_c == 0 && !UCls_b.um_a_10(5 + GameEngine.u_i_F_e) && !UCls_b.um_a_10(-1)) {
                            UCls_b.um_f_107();
                            UCls_b.um_g_110(-1);
                        }
                    } catch (Exception var7) {
                    }
//#endif
                }

                if (u_i_y > 0 && (u_i_y -= var0) <= 0) {
                    this.u_i_f_c = 1;
                    GameEngine.u_i_l_e = 6000;
                }

                if (!var2) {
                    this.u_i_A = this.u_i_g_c;
                } else if (u_i_w == 0) {
                    this.u_i_A = 0;
                } else {
                    this.u_i_A = this.u_ai_a_c[this.u_i_f_c];
                }

                if (this.u_i_M != 0 && this.u_i_f_c != 0 && var2) {
                    if (this.u_i_M == 1) {
                        this.u_i_A = 136533;
                    } else {
                        this.u_i_A = 56888;
                    }

                    GameEngine.u_i_C_e -= 7;
                }

                this.um_a_23(var0, var3, var2);
                if (this.u_i_q != this.u_i_p) {
                    GameEngine.u_i_g_e |= 8;
                }

                var2 = this.u_i_o == 0;
                if (this.u_i_f_c == 0 && this.u_i_F == 0) {
                    this.u_i_D = 0;
                } else if (this.u_i_F != 0) {
                    if (this.u_i_F == 1) {
                        if (!this.u_z_d && !this.u_z_e) {
                            this.u_i_D = -2;
                        } else {
                            this.u_i_D = -1;
                        }
                    } else if (!this.u_z_d && !this.u_z_e) {
                        this.u_i_D = 2;
                    } else {
                        this.u_i_D = 1;
                    }

                    if (this.u_z_d) {
                        this.u_z_d = false;
                    }

                    if (this.u_z_e) {
                        this.um_g_109();
                    }
                } else {
//#if DEV_S40V2AN6101
                    int var5 = this.u_i_i_c;
//#else
                    int var8 = this.u_i_i_c;
//#endif
                    var3 = this.u_i_h_c * 200 >> 10;
//#if DEV_S40V2AN6101
                    int var6 = this.u_i_h_c * 500 >> 10;
                    int var7 = this.u_i_h_c * 50 >> 10;
                    int var8 = this.u_i_h_c * 100 >> 10;
                    if (var5 > -var6 && (var5 > -var8 || this.u_i_E != -2)) {
                        if (var5 < var6 && (var5 < var8 || this.u_i_E != 2)) {
                            if (var5 > -var3 && (var5 > -var7 || this.u_i_E != -1)) {
                                if (var5 < var3 && (var5 < var7 || this.u_i_E != 1)) {
//#else
                    int var9 = this.u_i_h_c * 500 >> 10;
                    int var10 = this.u_i_h_c * 50 >> 10;
                    int var11 = this.u_i_h_c * 100 >> 10;
                    if (var8 > -var9 && (var8 > -var11 || this.u_i_E != -2)) {
                        if (var8 < var9 && (var8 < var11 || this.u_i_E != 2)) {
                            if (var8 > -var3 && (var8 > -var10 || this.u_i_E != -1)) {
                                if (var8 < var3 && (var8 < var10 || this.u_i_E != 1)) {
//#endif
                                    if (this.u_i_D > 0) {
                                        this.u_i_D--;
                                    } else if (this.u_i_D < 0) {
                                        this.u_i_D++;
                                    }
                                } else {
                                    this.u_i_D = 1;
                                }
                            } else {
                                this.u_i_D = -1;
                            }
                        } else {
                            this.um_g_110(2);
                        }
                    } else {
                        this.um_g_110(1);
                    }
                }

                if (this.u_z_f) {
                    if ((var3 = (this.u_i_H << 12) / 300) > 4096) {
                        var3 = 4096;
                    }

                    GameEngine.um_a_13(800 + (var3 * 1600 >> 12), var3 * 6 >> 12);
                }

                if (this.u_i_g_c << 1 >> 12 != this.u_i_g_c - this.u_i_B << 1 >> 12) {
                    GameEngine.u_i_g_e |= 65536;
                }

                if (this.u_i_l_c >= GameEngine.u_i_n_e + GameEngine.u_i_o_e) {
                    this.u_i_l_c = GameEngine.u_i_n_e + GameEngine.u_i_o_e;
                    if (this.u_i_F != 0) {
                        this.u_z_e = true;
                        GameEngine.u_i_E_e = (int)(GameEngine.u_i_E_e + (System.currentTimeMillis() - GameEngine.u_j_b));
                    }
                } else if (this.u_i_l_c <= -(GameEngine.u_i_n_e + GameEngine.u_i_o_e)) {
                    this.u_i_l_c = -(GameEngine.u_i_n_e + GameEngine.u_i_o_e);
                    if (this.u_i_F != 0) {
                        this.u_z_e = true;
                        GameEngine.u_i_E_e = (int)(GameEngine.u_i_E_e + (System.currentTimeMillis() - GameEngine.u_j_b));
                    }
                }

                while (u_i_w < this.u_ai_b_c.length - 1 && this.u_i_g_c > this.u_ai_b_c[u_i_w]) {
                    u_i_w++;
                }

                while (u_i_w > 1 && this.u_i_g_c < this.u_ai_b_c[u_i_w - 1]) {
                    u_i_w--;
                }

                if (var2) {
                    if (this.u_i_E != this.u_i_D || this.u_z_f) {
                        if (Math.abs(this.u_i_D) == 2) {
                            u_i_S = 0;
                        } else if (Math.abs(this.u_i_E) == 2) {
                            u_i_x = -1;
                        }
                    }
                } else if (u_i_x >= 0) {
                    u_i_x = -1;
                }

                if (u_i_x >= 0) {
                    u_i_S += var0;
                }

                if (this.u_i_F != 0 && GameEngine.u_i_c_e == 2) {
                    GameEngine.u_ai_a_e[19] = GameEngine.um_a_1();
                }

                if (u_z_b) {
                    GameEngine.u_ai_a_e[2] = GameEngine.um_a_1();
                }

                if (this.u_i_F != 0
                    && (GameEngine.u_i_e_e = GameEngine.u_i_e_e + Math.abs(GameEngine.u_i_f_e * (GameEngine.u_i_b_e << 12) / 10000 >> 12)) > GameEngine.u_i_f_e
                    )
                 {
                    GameEngine.u_i_e_e = GameEngine.u_i_f_e;
                }

                if (this.u_i_g_c > this.u_ai_a_c[1]) {
                    this.u_i_g_c = this.u_ai_a_c[1];
                }

                if (this.u_b_h > 0) {
                    this.u_i_g_c = this.u_i_g_c + this.u_i_g_c * this.u_b_h / 100;
                }

                if (GameEngine.u_oc_b != null && GameEngine.u_oc_b.u_b_h < 0) {
                    this.u_i_g_c = this.u_i_g_c + this.u_i_g_c * GameEngine.u_oc_b.u_b_h / 100;
                }

                if (GameEngine.u_i_c_e == 7 && GameEngine.u_i_w_e == 2) {
                    if (this.u_i_g_c > 0) {
                        if (!GameEngine.u_z_d_e) {
                            GameEngine.u_i_B_e += 10000;
                            GameEngine.u_z_d_e = true;
                        }

                        GameEngine.u_i_x_e = (GameEngine.u_i_x_e = (GameEngine.u_i_x_e = ++GameEngine.u_i_x_e + 1) + 1) + 1;
                        this.u_i_g_c = this.u_i_g_c >> GameEngine.u_i_x_e++;
                    } else {
                        GameEngine.u_z_d_e = true;
                    }
                }

                if (this.u_i_s > 0) {
                    this.u_i_g_c = this.u_i_g_c - (this.u_i_g_c >> 3);
                }
            }
        }
    }

    final void um_e_105(int var0) {
        if ((u_i_P -= var0) <= 0) {
            u_i_O = UCls_b.um_a_12(-1, 2);
            if (this.u_i_D == 0) {
                u_i_P += 1200;
                return;
            }

            if (Math.abs(this.u_i_D) == 1) {
                u_i_P += 800;
                return;
            }

            u_i_P += 400;
        }
    }

    private void um_a_15(int var0, int var1, int var2) {
        this.u_b_d = 9;
        this.u_b_g = 50;
        if (this.u_i_a_c != 1 || this.u_b_c <= 3 && this.u_i_b_c <= GameEngine.u_i_t_e) {
//#if DEV_S40V2AN6101
            byte var3;
            var3 = -1;
            label95:
//#else
            byte var3 = -1;
            if (this.u_i_a_c != 1) {
                try {
                    if (!UCls_b.um_a_10(5 + GameEngine.u_i_F_e)) {
                        UCls_b.um_f_107();
                        if (this.u_b_c == 4) {
                            UCls_b.um_g_110(2);
                        } else if (this.u_b_c == 2) {
                            UCls_b.um_g_110(12);
                        } else if (this.u_b_c == 5) {
                            UCls_b.um_g_110(11);
                        } else {
                            UCls_b.um_g_110(10);
                        }
                    }
                } catch (Exception var4) {
                }
            }

            label114:
//#endif
            switch (this.u_b_c) {
                case 0:
                case 1:
//#if DEV_S40V2AN6101
                    byte var4 = 4;
//#else
                    byte var5 = 4;
//#endif
                    switch (this.u_b_c) {
                        case 0:
//#if DEV_S40V2AN6101
                            var4 = 4;
//#else
                            var5 = 4;
//#endif
                            break;
                        case 1:
//#if DEV_S40V2AN6101
                            var4 = 7;
//#else
                            var5 = 7;
//#endif
                            var2 = 0;
                    }

//#if DEV_S40V2AN6101
                    for (int var5 = 0; var5 < GameEngine.u_aai_a_e.length; var5++) {
                        if (GameEngine.u_aai_a_e[var5][0] == -1) {
                            GameEngine.u_aai_a_e[var5][0] = var0 & 4095 | (Math.max(var0 - GameEngine.u_oc_a.u_i_j_c, 0) & 15) << 12 | (var4 & '\uffff') << 16;
                            GameEngine.u_aai_a_e[var5][1] = var1 & 65535 | (var2 & 65535) << 16;
                            UCls_c var6 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b;
                            if ((this.u_i_a_c == 1 || var6.u_z_a) && (var6.u_i_j_c - this.u_i_j_c + GameEngine.u_i_r_e) % GameEngine.u_i_r_e < 20) {
//#else
                    for (int var6 = 0; var6 < GameEngine.u_aai_a_e.length; var6++) {
                        if (GameEngine.u_aai_a_e[var6][0] == -1) {
                            GameEngine.u_aai_a_e[var6][0] = var0 & 4095 | (Math.max(var0 - GameEngine.u_oc_a.u_i_j_c, 0) & 15) << 12 | (var5 & '\uffff') << 16;
                            GameEngine.u_aai_a_e[var6][1] = var1 & 65535 | (var2 & 65535) << 16;
                            UCls_c var7 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b;
                            if ((this.u_i_a_c == 1 || var7.u_z_a) && (var7.u_i_j_c - this.u_i_j_c + GameEngine.u_i_r_e) % GameEngine.u_i_r_e < 20) {
//#endif
                                if (this.u_i_a_c == 1) {
//#if DEV_S40V2AN6101
                                    GameEngine.u_aai_a_e[var5][0] = -1;
                                    GameEngine.u_aai_a_e[var5][1] = GameEngine.u_aai_a_e[var5][1] | 536870912;
//#else
                                    GameEngine.u_aai_a_e[var6][0] = -1;
                                    GameEngine.u_aai_a_e[var6][1] = GameEngine.u_aai_a_e[var6][1] | 536870912;
//#endif
                                } else {
//#if DEV_S40V2AN6101
                                    GameEngine.u_aai_a_e[var5][1] = GameEngine.u_aai_a_e[var5][1] | 1073741824;
//#else
                                    GameEngine.u_aai_a_e[var6][1] = GameEngine.u_aai_a_e[var6][1] | 1073741824;
//#endif
                                }
                            }
//#if DEV_S40V2AN6101
                            break label95;
//#else
                            break label114;
//#endif
                        }
                    }
                    break;
                case 2:
                    this.u_b_f = 72;
                    break;
                case 3:
                    if (this.u_i_a_c == 1
                            && (
                                GameEngine.u_oc_a.u_b_f <= 0
                                    || (GameEngine.u_oc_a.u_b_f & 64) != 64
                                    || (GameEngine.u_oc_a.u_b_f & 63) != 8 && (GameEngine.u_oc_a.u_b_f & 63) != 31 && (GameEngine.u_oc_a.u_b_f & 63) < 32
                            )
                        || this.u_i_a_c == 0 && (GameEngine.u_oc_b.u_b_f <= 0 || (GameEngine.u_oc_b.u_b_f & 64) != 64 || (GameEngine.u_oc_b.u_b_f & 63) != 8)) {
//#if DEV_S40V2AN6101
                        UCls_c var7;
                        (var7 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b).u_b_f = 69;
                        var7.u_b_g = 50;
//#else
                        UCls_c var8;
                        (var8 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b).u_b_f = 69;
                        var8.u_b_g = 50;
//#endif
                        this.u_b_f = 64;
                    }
                    break;
                case 4:
                    this.u_b_f = 94;
                    this.u_b_h = 20;
                    break;
                case 5:
                    this.u_b_f = 95;
//#if DEV_S40V2AN6101
                    UCls_c var8;
                    if ((var8 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b).u_b_h < 0) {
                        this.u_b_h = var8.u_b_h;
                        var8.u_b_h = 0;
//#else
                    UCls_c var9;
                    if ((var9 = this.u_i_a_c == 1 ? GameEngine.u_oc_a : GameEngine.u_oc_b).u_b_h < 0) {
                        this.u_b_h = var9.u_b_h;
                        var9.u_b_h = 0;
//#endif
                    }
                    break;
                case 6:
                    var3 = 32;
                    break;
                case 7:
                    var3 = 33;
                    break;
                case 8:
                    var3 = 34;
                    break;
                case 9:
                    var3 = 35;
            }

            if (var3 != -1) {
                this.u_b_f = (byte)(var3 & 63 | 64);
                this.u_b_h = 30;
            }
        }
    }

    final int um_a_31(UCls_c var0) {
        return um_a_19(this.u_i_p, this.u_i_j_c, this.u_i_m_c, var0.u_i_p, var0.u_i_j_c, var0.u_i_m_c);
    }

    private static int um_a_19(int var0, int var1, int var2, int var3, int var4, int var5) {
        return ((var0 - var3) * GameEngine.u_i_r_e + (var1 - var4) << 10) + var2 - var5;
    }

    private void um_j_116(int var0) {
        this.u_i_m_c += var0;

        while (this.u_i_m_c >= 1024) {
            if (this.u_i_a_c == 0) {
                GameEngine.u_i_j_e = GameEngine.u_i_j_e + GameEngine.u_ai_b_e[this.u_i_j_c];
                GameEngine.u_i_k_e = GameEngine.u_i_k_e + GameEngine.u_ai_c_e[this.u_i_j_c];
            }

            this.u_i_m_c -= 1024;
            this.u_i_j_c++;
            if (this.u_i_j_c == GameEngine.u_i_r_e) {
                this.u_i_p++;
                this.u_i_j_c = 0;
                GameEngine.u_z_a_e = true;
            }
        }

        while (this.u_i_m_c < 0) {
            this.u_i_m_c += 1024;
            this.u_i_j_c--;
            if (this.u_i_j_c < 0) {
                this.u_i_j_c = GameEngine.u_i_r_e - 1;
                this.u_i_p--;
            }
        }
    }

    private void um_a_23(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        this.u_i_G = this.u_i_l_c;
        this.u_i_n_c = this.u_i_m_c;
        this.u_i_k_c = this.u_i_j_c;
        this.u_i_q = this.u_i_p;
        if (!this.u_z_c) {
            int var3 = 102400;
            if (this.u_i_A == 0) {
                this.u_i_B = -(this.u_i_e_c * var0 >> 12);
                if (this.u_i_F != 0) {
                    this.u_i_B >>= 2;
                }

                this.u_i_g_c = this.u_i_g_c + this.u_i_B;
                if (this.u_i_g_c < 0) {
                    this.u_i_g_c = 0;
                }

                var3 += var3 >> 1;
            } else {
                int var4 = this.u_i_d_c;
                this.u_i_B = this.u_i_g_c;
                this.u_i_g_c = this.u_i_g_c + (Math.min(Math.max(var0 * var4 >> 12, 0), 4096) * (this.u_i_A - this.u_i_g_c) >> 12);
                this.u_i_B = this.u_i_g_c - this.u_i_B;
                this.u_i_g_c += var0 * 2000 >> 12;
            }

            if (this.u_i_F != 0 && this.u_i_g_c < var3) {
                this.u_z_e = true;
                GameEngine.u_i_E_e = (int)(GameEngine.u_i_E_e + (System.currentTimeMillis() - GameEngine.u_j_b));
            }

            if (this.u_i_g_c == 0) {
                this.u_i_D = 0;
                this.u_i_i_c = 0;
                if (this.u_i_a_c == 0) {
                    u_i_T = 0;
                }
            } else {
                if (this.u_i_F != 0) {
                    int var5;
                    if ((var5 = this.u_i_j_c - 1) < 0) {
                        var5 += GameEngine.u_i_r_e;
                    }

                    var3 = GameEngine.u_ai_b_e[this.u_i_j_c];
                    int var6 = GameEngine.u_ai_b_e[var5];
                    if (var3 == 0 || ((var3 ^ var6) & -2147483648) != 0) {
                        this.u_z_e = true;
                        GameEngine.u_i_E_e = (int)(GameEngine.u_i_E_e + (System.currentTimeMillis() - GameEngine.u_j_b));
                    }
                }

                if (var1 == 0) {
                    int var7;
                    if (Math.abs(var7 = var0 * this.u_i_h_c / this.u_as_a_c[1]) >= Math.abs(this.u_i_i_c)) {
                        this.u_i_i_c = 0;
                    } else if (this.u_i_i_c < 0) {
                        this.u_i_i_c += var7;
                    } else if (this.u_i_i_c > 0) {
                        this.u_i_i_c -= var7;
                    }
                } else {
                    int var8 = var0 * (var1 - this.u_i_i_c) / this.u_as_a_c[0];
                    if (this.u_i_i_c != var1 && var8 == 0) {
                        var8 = var1 >= 0 ? 1 : -1;
                    }

                    if (this.u_i_o != 0) {
                        var8 <<= 1;
                    }

                    var8 >>= 1;
                    this.u_i_i_c += var8;
                }
            }
        }

        boolean var9 = true;
        if (this.u_i_F == 1 && GameEngine.u_ai_b_e[this.u_i_j_c] > 0 || this.u_i_F == 2 && GameEngine.u_ai_b_e[this.u_i_j_c] < 0) {
            var9 = false;
        }

        if ((var2 != 0) && var9) {
            if (this.u_i_F != 0 && !this.u_z_e) {
                this.u_i_i_c = this.u_i_F == 1 ? -this.u_i_h_c : this.u_i_h_c;
                this.u_i_i_c = this.u_i_i_c * var0 / this.u_as_a_c[0];
            }

            int var10 = (GameEngine.u_ai_b_e[this.u_i_j_c] << 12) / 91;
            int var11 = (this.u_i_g_c << 12) / 91022 * 1100 >> 12;
            int var12 = 0;
            var12 = var11 * var10 >> 12;
            if (var1 == 0) {
                this.u_i_l_c += var12 * var0 >> 12 >> 2;
            } else {
                this.u_i_l_c += var12 * var0 >> 12;
            }

            u_i_T = var12;
        }

        if (this.u_i_o == 0) {
            this.u_i_l_c = this.u_i_l_c + (this.u_i_i_c * var0 >> 12);
        } else {
            this.u_i_l_c = this.u_i_l_c + ((this.u_i_i_c >> 1) * var0 >> 12);
        }

        this.u_i_C = (this.u_i_g_c * var0 >> 12) / 40;
        var2 = GameEngine.u_ai_c_e[this.u_i_j_c];
        this.um_j_116(this.u_i_C);
        this.u_i_K = GameEngine.u_ai_c_e[this.u_i_j_c];
        this.u_z_f = false;
        if (this.u_i_o == 0) {
            if (var2 - this.u_i_K > 22) {
                this.u_i_L = UCls_b.um_b_73(512 - var2) * this.u_i_C / var0;
                this.u_i_o = (this.u_i_L >> 12) * var0 >> 12;
                this.u_i_o = this.u_i_o - (UCls_b.um_b_73(512 - this.u_i_K) * this.u_i_m_c >> 12);
                this.u_i_H = this.u_i_o;
                GameEngine.u_ai_a_e[12] = GameEngine.u_ai_a_e[12] + 100;
            }
        } else {
            this.u_i_o = this.u_i_o + ((this.u_i_L >> 12) * var0 >> 12);
            this.u_i_o = this.u_i_o - (UCls_b.um_b_73(512 - this.u_i_K) * this.u_i_C >> 12);
            if (this.u_i_o > this.u_i_H) {
                this.u_i_H = this.u_i_o;
            }

            this.u_i_L -= var0 * 2200;
            if (this.u_i_o <= 0) {
                this.u_z_f = true;
                if (this.u_i_L < -4915200 && this.u_i_K == 0) {
                    this.u_i_L = -(this.u_i_L / 3);
                    this.u_i_o = 1;
                } else {
                    this.u_i_L = 0;
                    this.u_i_o = 0;
                }
            }
        }

        UCls_c var13;
        (var13 = this).u_i_M = 0;
        var1 = var13.u_as_a_c[4] >> 1;
        var0 = var13.um_a_1();
        if (var13.u_i_l_c - var1 < var0) {
            var13.u_i_N = 1;
            if (var13.u_i_l_c + var1 < var0) {
                var13.u_i_M = 2;
            } else {
                var13.u_i_M = 1;
            }
        }

        var0 = var13.um_b_70();
        if (var13.u_i_l_c + var1 > var0) {
            var13.u_i_N = 2;
            if (var13.u_i_l_c - var1 > var0) {
                var13.u_i_M = 2;
                return;
            }

            var13.u_i_M = 1;
        }
    }

    private int um_a_1() {
        int var0 = GameEngine.u_ab_b_e[this.u_i_j_c] >> 2 & 3;
        return -GameEngine.u_i_n_e + var0 * GameEngine.u_i_p_e;
    }

    private int um_b_70() {
        int var0 = GameEngine.u_ab_b_e[this.u_i_j_c] >> 4 & 3;
        return GameEngine.u_i_n_e - var0 * GameEngine.u_i_p_e;
    }

    final void um_f_108(int var0) {
        if (this.u_i_s > 0) {
            this.u_i_s -= var0;
            if (this.u_i_s <= 0) {
                this.u_z_c = false;
                if (this.u_i_a_c != 0) {
                    this.u_i_D = 0;
                }
            }
        }
    }
}
