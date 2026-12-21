import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class UCls_c {
    int u_i_a_c;
    boolean u_z_a_c;
    int u_i_b_c;
    short[] u_as_a_c;
    int u_i_c_c;
    int u_i_d_c;
    int u_i_e_c;
    int[] u_ai_a_c;
    int[] u_ai_b_c;
    int u_i_f_c;
    int u_i_g_c;
    int u_i_h_c;
    int u_i_i_c;
    int u_i_j_c;
    int u_i_k_c;
    int u_i_l_c;
    int u_i_m_c;
    int u_i_n_c;
    int u_i_o;
    boolean u_z_b_c;
    boolean u_z_c;
    static boolean u_z_d;
    static boolean u_z_e;
    int u_i_p;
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
    boolean u_z_f;
    int u_i_E;
    int u_i_F;
    boolean u_z_g;
    int u_i_G;
    boolean u_z_h;
    static int u_i_H;
    static int u_i_I;
    static byte[] u_ab_a_c;
    static byte[] u_ab_b_c;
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
    static boolean u_z_i;
    static int u_i_T;
    static int u_i_U;
    static int[][] u_aai_a_c;
    static UCls_a u_oa_a = null;
    static int u_i_V;
    static int u_i_W;
    int u_i_X = 0;
    static int[] u_ai_c_c = new int[4];
    static boolean[] u_az_a = new boolean[4];
    static int u_i_Y;
    static int u_i_Z;
    static int u_i_aa;
    byte u_b_a = 0;
    byte u_b_b = 0;
    byte u_b_c = 0;
    byte u_b_d = 9;
    byte u_b_e = 0;
    byte u_b_f = 0;
    byte u_b_g = 0;
    byte u_b_h = 0;

    private void um_g_143() {
        this.u_i_o = 0;
        this.u_z_b_c = false;
        this.u_z_c = false;
        UCls_d.u_i_aO = UCls_d.u_i_aO + UCls_d.u_ai_j_d[19];
        UCls_d.u_ai_j_d[19] = 0;
    }

    static void um_a_17() {
        u_z_d = false;
        u_z_e = false;
        UCls_d.u_i_aO = UCls_d.u_i_aO + UCls_d.u_ai_j_d[2];
        UCls_d.u_ai_j_d[2] = 0;
    }

    private void um_g_144(int var0) {
        UCls_d.u_ai_j_d[10] = UCls_d.u_ai_j_d[10] + 100;
        if (this.u_i_f_c == 1 && this.u_i_g_c >= 102400 && !this.u_z_g && UCls_d.u_ai_n[this.u_i_p] != 0 && this.u_i_v <= 0 && this.u_i_o == 0) {
            this.u_i_o = var0;
            this.u_z_b_c = true;
            this.u_z_c = false;
            if (UCls_d.u_i_o_d == 2) {
                UCls_d.um_c_104();
            }
        }
    }

    UCls_c(int var0) {
        this.u_i_a_c = (byte)var0;
        this.u_ai_a_c = new int[4];
    }

    final void um_a_50(UCls_c var0) {
        this.um_a_33(0, 0, 0, 0);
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

        this.u_i_k_c = var0.u_i_k_c;
        this.u_i_c_c = var0.u_i_c_c;
    }

    final boolean um_a_18() throws Exception {
        if (this.u_z_g) {
            return false;
        }

        UCls_c var0 = UCls_d.u_oc_a;
        if (UCls_d.u_z_k) {
            return false;
        }

        if (Math.abs(this.u_i_v - var0.u_i_v) > 100) {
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

        short var3 = (short)var2;
        int var4 = var0.u_as_a_c[4] >> 1;
        short var5 = var0.u_as_a_c[5];
        int var6 = this.um_a_49(var0);
        int var7 = this.um_b_93(var0);
        short var8 = var5;
        int var9;
        if (var7 > var6) {
            var9 = var6;
            var2 = var7;
        } else {
            var9 = var7;
            var2 = (short)(var6);
        }

        int var10 = var2 + var3;
        if (var8 >= var9 && var10 >= 0) {
            int var11 = this.u_i_r - var1;
            int var12 = this.u_i_r + var1;
            int var13;
            if (var0.u_i_r < var0.u_i_s) {
                var13 = var0.u_i_r - var4;
                var2 = (short)(var0.u_i_s);
            } else {
                var13 = var0.u_i_s - var4;
                var2 = (short)(var0.u_i_r);
            }

            if (var2 + var4 < var11 || var12 < var13) {
                return false;
            }

            if (this.u_i_h_c < 0) {
                this.u_i_g_c >>= 2;
                this.um_h_147(3);
                return true;
            }

            int var14 = this.u_i_r - this.u_i_s;
            int var15 = this.u_i_j_c;
            int var16 = var0.u_i_r - var0.u_i_s;
            int var17 = var0.u_i_j_c;
            int var18 = var14 - var16;
            int var19 = var15 - var17;
            int var20;
            if ((var20 = var18 * var18 + var19 * var19) == 0) {
                var19 = 1;
                var20 = 1;
            }

            int var21 = (var18 * var18 << 12) / var20;
            int var22 = (var19 * var19 << 12) / var20;
            int var23;
            if ((var23 = (Math.abs(this.u_i_l_c - (var0.u_i_l_c + u_i_V)) * var21 >> 12) * 1024 >> 12) < 500) {
                var23 = 500;
            }

            if (var18 < 0) {
                var23 = -var23;
            }

            int var24 = (Math.abs(this.u_i_g_c - var0.u_i_g_c) * var22 >> 12) * 4096 >> 12;
            if (var19 != 0 && var24 < 11377) {
                var24 = 11377;
            }

            if (var19 < 0) {
                var24 = -var24;
            }

            if (var24 < -79644) {
                var24 = -79644;
            }

            this.u_i_l_c -= var23;
            var0.u_i_l_c += var23 >> 1;
            this.u_i_g_c -= var24;
            var0.u_i_g_c += var24;
            boolean var25 = false;
            if (var22 > 1024) {
                if (this.u_i_r > var0.u_i_r - var4 - var1 && this.u_i_r < var0.u_i_r + var4 + var1) {
                    if (var7 > 0 && var6 < var5) {
                        this.um_j_153(var5 - var6);
                    } else if (var7 < 0 && var6 > 0) {
                        this.um_j_153(-var6);
                    }
                }
            } else if (var6 >= 0 && var6 <= var5) {
                UCls_c var26;
                int var27;
                if (var18 < 0) {
                    var26 = this;
                    var27 = var0.u_i_r + var4 + var1;
                } else {
                    var26 = this;
                    var27 = var0.u_i_r - var4 - var1;
                }

                var26.u_i_r = var27;
                var25 = true;
            }

            this.um_i_150(3);
            int var28 = um_a_16();
            UCls_c var29;
            byte var30;
            if (this.u_i_r < var0.u_i_r) {
                UCls_c var31;
                if (var28 <= 0) {
                    var31 = this;
                    var30 = 4;
                } else if (var25) {
                    var31 = this;
                    var30 = 2;
                } else {
                    var31 = this;
                    var30 = 3;
                }

                var31.um_h_147(var30);
                var29 = var0;
                var30 = 1;
            } else {
                UCls_c var32;
                if (var28 <= 0) {
                    var32 = this;
                    var30 = 4;
                } else if (var25) {
                    var32 = this;
                    var30 = 1;
                } else {
                    var32 = this;
                    var30 = 3;
                }

                var32.um_h_147(var30);
                var29 = var0;
                var30 = 2;
            }

            var29.um_h_147(var30);
            return true;
        } else {
            return false;
        }
    }

    final void um_b_83() throws Exception {
        if (!UCls_d.u_z_k) {
            int var0 = this.u_as_a_c[4] >> 1;
            int var1;
            int var2;
            if (this.u_i_r > this.u_i_s) {
                var1 = this.u_i_s - var0;
                var2 = this.u_i_r;
            } else {
                var1 = this.u_i_r - var0;
                var2 = this.u_i_s;
            }

            int var3 = var2 + var0;
            int var4 = this.u_i_q;

            while (var4 != this.u_i_p) {
                var4 = (var4 + 1) % UCls_d.u_i_ao;
                short var5;
                int var6;
                if ((var6 = (var5 = UCls_d.u_as_d_d[var4]) & '\uf000') == 28672 && this.u_i_v == 0) {
                    UCls_c var7;
                    int var8;
                    if (this.u_i_g_c < 227555) {
                        var7 = this;
                        var8 = 767 * this.u_i_g_c / 227555;
                    } else {
                        var7 = this;
                        var8 = 767;
                    }

                    var7.u_i_D = var8 << 12;
                    this.u_i_v = 1;
                }

                if (this.u_i_a_c == 0) {
                    if ((UCls_d.u_ab_i_d[var4] & 255) == 208 && this.u_i_E != 0) {
                        this.u_i_g_c >>= 2;
                    }

                    if (var6 == 12288) {
                        int var9 = var5 & 2047;
                        short[] shorts;
                        if ((shorts = UCls_d.u_aas_c[var9]) == null) {
                            return;
                        }

                        int var11 = var5 & 2048;
                        int length = shorts.length;

                        for (byte var13 = 0; var13 < length; var13 += 2) {
                            int var14 = shorts[var13];
                            int var15 = shorts[var13 + 1];
                            if (var11 != 0) {
                                int var16 = var14;
                                var14 = -var15;
                                var15 = -var16;
                            }

                            int var17 = var15 - var1;
                            int var18 = var3 - var14;
                            if (var17 > 0 && var18 > 0) {
                                if (var17 < 100) {
                                    this.u_i_r = var14 + var0;
                                    this.u_i_s = this.u_i_r;
                                    this.um_h_147(1);
                                } else if (var18 < 100) {
                                    this.u_i_r = var15 - var0;
                                    this.u_i_s = this.u_i_r;
                                    this.um_h_147(2);
                                } else {
                                    this.um_j_153(-this.u_i_t + (this.u_i_p - var4 << 10));
                                }
                            }
                        }
                    } else if (var6 == 4096) {
                        int var19 = var5 & 2047;
                        short var20 = UCls_d.u_as_a_d[var19];
                        int var21 = UCls_d.u_ab_g_d[var19] & 255;
                        int var22;
                        if ((var22 = UCls_d.u_ai_r[var21]) == 0) {
                            return;
                        }

                        UCls_d.u_i_bo = UCls_d.um_a_20(var19);
                        if (UCls_d.u_i_bo == -1 || UCls_d.u_ai_s[UCls_d.u_i_bo] != 0) {
                            return;
                        }

                        int var23 = var20 - (var22 >> 1);
                        int var24;
                        int var25 = (var24 = var20 + (var22 >> 1)) - var1;
                        int var26 = var3 - var23;
                        if (var25 > 0 && var26 > 0) {
                            UCls_d.u_ai_s[UCls_d.u_i_bo] = 1;
                            if (UCls_d.u_aas_e[var21] == null) {
                                if (var25 < 100) {
                                    this.u_i_r = var23 + var0;
                                    this.u_i_s = this.u_i_r;
                                    this.um_h_147(1);
                                } else if (var26 < 100) {
                                    this.u_i_r = var24 - var0;
                                    this.u_i_s = this.u_i_r;
                                    this.um_h_147(2);
                                } else {
                                    this.um_j_153(-this.u_i_t + (this.u_i_p - var4 << 10));
                                    this.u_i_g_c >>= 2;
                                }
                            } else if (var21 == 0) {
                                if (this.u_i_X < 10) {
                                    this.u_i_X++;
                                }

                                this.u_b_d = 0;
                                UCls_d.u_z_g_d = true;

                                try {
                                    if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(4, 0)) {
                                        UCls_b.um_d_117();
                                        UCls_b.um_b_88(4, 1);
                                    }
                                } catch (Exception e) {
                                }
                            } else {
                                this.um_a_23(var21);
                            }
                        }
                    } else if (var6 == 32768) {
                        if (this.u_i_v == 0) {
                            this.um_h_147(4);
                        }
                    } else if (var6 != 20480 && var6 == 24576 && this.u_i_x <= UCls_d.u_i_aM) {
                        int var28;
                        UCls_d.um_a_54(UCls_b.um_a_21(var28 = var5 & 4095), 0);
                    }
                } else if (var6 == 4096) {
                    int var29 = var5 & 2047;
                    short var30 = UCls_d.u_as_a_d[var29];
                    int var31 = UCls_d.u_ab_g_d[var29] & 255;
                    int var32;
                    if ((var32 = UCls_d.u_ai_r[var31]) == 0) {
                        return;
                    }

                    UCls_d.u_i_bo = UCls_d.um_a_20(var29);
                    if (UCls_d.u_i_bo == -1 || UCls_d.u_ai_s[UCls_d.u_i_bo] != 0) {
                        return;
                    }

                    int var33 = var30 - (var32 >> 1);
                    int var34;
                    int var35 = (var34 = var30 + (var32 >> 1)) - var1;
                    int var36 = var3 - var33;
                    if (var35 > 0 && var36 > 0) {
                        UCls_d.u_ai_s[UCls_d.u_i_bo] = 1;
                        if (UCls_d.u_aas_e[var31] != null) {
                            this.um_a_23(var31);
                        }
                    }
                }
            }

            if (this.u_i_E != 0) {
                int var37;
                boolean var38 = (var37 = UCls_d.u_ab_d_d[this.u_i_p] & 3) == 3 || var37 == 1;
                boolean var39 = var37 == 3 || var37 == 2;
                if (this.u_i_a_c == 0) {
                    if (this.u_i_F == 1 && var38) {
                        this.u_i_r = this.um_b_82() + (this.u_as_a_c[4] >> 1);
                        this.um_h_147(1);
                    }

                    if (this.u_i_F == 2 && var39) {
                        this.u_i_r = this.um_c_103() - (this.u_as_a_c[4] >> 1);
                        this.um_h_147(2);
                        return;
                    }
                } else if (this.u_z_g && (this.u_i_E == 1 && this.u_i_F == 1 && var38 || this.u_i_E == 1 && this.u_i_F == 2 && var39 || this.u_i_E == 2)) {
                    this.um_i_150(um_a_16());
                    this.u_i_g_c >>= 2;
                }
            }

            return;
        }
    }

    final void um_a_23(int var0) {
        if (var0 == 1) {
            if ((this.u_b_a != 0 || this.u_b_b == 2) && this.u_b_b != 4) {
                UCls_d.u_ai_s[UCls_d.u_i_bo] = 0;
            } else {
                this.u_b_d = 0;
                UCls_c var1;
                byte var2;
                if (this.u_i_a_c == 0) {
                    var1 = this;
                    var2 = 30;
                } else {
                    var1 = this;
                    var2 = 15;
                }

                var1.u_b_a = var2;
                this.u_b_b = 1;
            }
        } else {
            if (var0 == 2 || var0 == 3 || var0 == 4) {
                if (var0 == 2 || var0 == 3) {
                    UCls_d.u_ai_s[UCls_d.u_i_bo] = 0;
                }

                if (this.u_b_f > 0 && (this.u_b_f & 64) == 64 && (this.u_b_f & 63) >= 32 || this.u_b_f > 0 && (this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 8
                    )
                 {
                    return;
                }

                if (this.u_i_a_c == 0) {
                    u_i_W = 2000;
                    UCls_d.u_oc_a.u_i_f_c = 0;
                }

                this.u_i_G = 14000;
                UCls_d.u_z_g_d = true;
                this.u_i_X = 0;
                if (this.u_i_a_c == 0) {
                    UCls_d.u_z_g_d = true;
                }
            }
        }
    }

    private void um_h_147(int var0) {
        this.u_z_g = true;
        if (this.u_i_a_c == 0) {
            this.um_g_143();
        }

        if (var0 == 1) {
            UCls_d.u_i_bi -= 300;
            if (this.u_i_a_c == 0) {
                if (this.u_i_l_c + u_i_V < 50) {
                    this.u_i_l_c = 50 - u_i_V;
                }

                UCls_d.um_a_33(1600, 1, 0, 2);
            } else {
                this.u_i_m_c = -1;
            }

            this.u_i_G = 1600;
        } else if (var0 == 2) {
            UCls_d.u_i_bi -= 300;
            if (this.u_i_a_c == 0) {
                if (this.u_i_l_c + u_i_V > -50) {
                    this.u_i_l_c = -50 - u_i_V;
                }

                UCls_d.um_a_33(1600, 1, 0, 2);
            } else {
                this.u_i_m_c = 1;
            }

            this.u_i_G = 1600;
        } else if (var0 == 4) {
            this.u_i_G = 12000;
            UCls_d.u_i_bi -= 1000;
        } else {
            this.u_i_G = 1600;
        }

        try {
            if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(1, 0)) {
                UCls_b.um_d_117();
                UCls_b.um_b_88(1, 0);
            }
        } catch (Exception e) {
        }
    }

    final boolean um_a_24(int var0) {
        int var1;
        if ((var1 = (UCls_d.u_ai_A[var0] * this.u_i_t >> 12) + UCls_d.u_ai_x[var0]) <= 0) {
            return false;
        }

        int var2 = (UCls_d.u_ai_z[var0] * this.u_i_t >> 12) + this.u_i_r + UCls_d.u_ai_w[var0];
        int var3 = (UCls_d.u_ai_B[var0] * this.u_i_t >> 12) + UCls_d.u_ai_y[var0];
        var2 = 88 + var2 * UCls_d.u_i_H_d / var1;
        int var4 = UCls_d.u_i_U_d - var3 * UCls_d.u_i_H_d / var1;
        int var5;
        if (this.u_i_v == 0) {
            var5 = var4;
        } else {
            var3 += this.u_i_v;
            var5 = UCls_d.u_i_U_d - var3 * UCls_d.u_i_H_d / var1;
        }

        int var6 = var5;
        int var7 = 2621440 / var1;
        this.u_i_z = var2;
        this.u_i_A = var6;
        this.u_i_B = var7;
        return true;
    }

    final void um_c_104() throws Exception {
        UCls_d.um_b_83();
        switch (this.u_i_a_c) {
            case 0:
                this.um_a_27(this.u_i_z, this.u_i_A);
                return;
            case 1:
                this.um_b_89(this.u_i_z, this.u_i_A, this.u_i_B);
                return;
        }
    }

    private static boolean um_a_48(UCls_a var0, int var1, int var2, int var3, int var4, int var5) {
        boolean var6 = false;
        int var7 = var0.um_a_20(var1);
        int var8;
        if ((var8 = var4 * var7 / var5) > var7 - 1) {
            var8 = var7 - 1;
            var6 = true;
        }

        var0.um_a_64(UCls_d.u_graphics_a, var1, var8, var2, var3, 0);
        return var6;
    }

    private void um_a_31(int var0, int var1, int var2) {
        int var3 = this.um_a_49(UCls_d.u_oc_a);
        Graphics g;
        int var5;
        if (this.u_i_a_c == 1) {
            g = UCls_d.u_graphics_a;
            var5 = 16711680;
        } else {
            g = UCls_d.u_graphics_a;
            var5 = 255;
        }

        g.setColor(var5);
        int var6;
        short var7;
        int var8;
        short var9;
        int var10;
        short var11;
        if (var3 > -300) {
            if (var0 >= 176) {
                var6 = 164;
                var7 = 146;
                var8 = 164;
                var9 = 134;
                var10 = 176;
                var11 = 140;
            } else {
                if (var0 > 0) {
                    if (this.u_i_a_c == 1) {
                        int var12 = Math.min(Math.max(-40 * var2 >> 12, -20), 0);
                        UCls_a var13 = UCls_d.u_aoa_c[0];
                        int var14 = u_aai_a_c[this.u_i_b_c][2];
                        if (UCls_d.u_i_aK == u_aai_a_c[this.u_i_b_c][2]) {
                            var14++;
                        }

                        int var15 = 1 + var14;
                        UCls_a var16;
                        byte var17;
                        if (var14 < 3) {
                            var16 = var13;
                            var17 = 1;
                        } else {
                            var16 = var13;
                            var17 = 0;
                        }

                        var16.u_i_d = var17;
                        var12 -= var13.u_as_e[2] + var13.u_as_e[1];
                        var13.um_b_96(UCls_d.u_graphics_a, var15 + 2, var0 + -3, var1 + var12, 0);
                        var13.u_i_d = 0;
                        return;
                    }

                    return;
                }

                var6 = 12;
                var7 = 146;
                var8 = 12;
                var9 = 134;
                var10 = 0;
                var11 = 140;
            }
        } else {
            if (var2 > 8192) {
                var0 = (var0 << 13) / var2;
            }

            var6 = var0;
            var7 = 180;
            var8 = var0 + 6;
            var9 = 174;
            var10 = var0 - 6;
            var11 = 174;
        }

        UCls_d.um_a_37(var6, var7, var8, var9, var10, var11);
    }

    static void um_b_85(int var0) {
        if (u_i_Q >= 0) {
            u_i_R += var0;
            if (u_i_R > u_i_S) {
                if (u_z_i) {
                    u_i_R = u_i_R - u_i_S;
                    return;
                }

                um_d_117();
            }
        }
    }

    static void um_d_117() {
        u_i_Q = -1;
        u_i_R = 0;
    }

    private static int um_a_16() {
        return 100;
    }

    private void um_i_150(int var0) {
        if (this.u_i_a_c == 1 || this.u_i_a_c == 3 && this.u_i_G <= 0) {
            u_aai_a_c[this.u_i_b_c][0] = u_aai_a_c[this.u_i_b_c][0] - var0;
            if (u_aai_a_c[this.u_i_b_c][0] < 0) {
                u_aai_a_c[this.u_i_b_c][0] = 0;
            }
        }
    }

    private void um_h_146() {
        u_aai_a_c[this.u_i_b_c][0] = u_aai_a_c[this.u_i_b_c][1];
    }

    static void um_e_128() throws Exception {
        UCls_c var0 = UCls_d.u_oc_b;
        int var1 = UCls_d.u_i_o_d;
        if (UCls_d.u_i_o_d != 1 && var1 != 2) {
            if (var1 == 0 || var1 == 3 || var1 == 5 || var1 == 8) {
                var0.um_a_33(UCls_d.u_oc_a.u_i_x, UCls_d.u_oc_a.u_i_p, UCls_d.u_oc_a.u_i_t, 4608);
                var0.u_i_b_c = UCls_d.u_i_aq - 1;
                var0.u_z_a_c = true;
                var0.u_i_r = 0;
                var0.u_i_g_c = 0;
                var0.um_h_146();
            }
        }
    }

    private void um_a_67(boolean var0) throws Exception {
        if (UCls_d.u_i_o_d == 0 || UCls_d.u_i_o_d == 3 || UCls_d.u_i_o_d == 5 || UCls_d.u_i_o_d == 8) {
            int var1 = this.u_i_b_c;
            if ((var1 = this.u_i_b_c + (var0 ? -1 : 1)) < 0 || var1 >= UCls_d.u_i_aq) {
                return;
            }

            int var2 = this.u_i_b_c;
            this.um_a_33(UCls_d.u_oc_a.u_i_y, UCls_d.u_oc_a.u_i_q, UCls_d.u_oc_a.u_i_u, var0 ? 9216 : -1000);
            u_aai_a_c[var1][2] = u_aai_a_c[var2][2] + (var0 ? -1 : 1);
            this.u_i_b_c = var1;
            this.um_b_99(false);
            this.u_i_r = um_b_84(0);
            this.u_z_a_c = true;
            this.u_i_g_c = UCls_d.u_oc_a.u_i_g_c;
            this.um_h_146();
        }
    }

    private int um_a_20(int var0) {
        int var1 = this.u_i_r - this.u_as_a_c[4] / 2;
        int var2 = this.u_i_r + this.u_as_a_c[4] / 2;

        for (int var3 = 0; var3 < u_i_Y; var3++) {
            int var4 = u_ai_c_c[var3] - UCls_d.u_i_ak / 2;
            int var5 = u_ai_c_c[var3] + UCls_d.u_i_ak / 2;
            if (var1 >= var4 && var2 <= var5) {
                return var3;
            }
        }

        return var0;
    }

    private void um_b_99(boolean var0) {
        byte var1 = UCls_d.u_b_c_d;
        int var2 = UCls_d.u_i_ak;
        int var3 = UCls_d.u_i_al;
        u_i_Y = var1;
        u_ai_c_c[0] = var3;

        for (int var4 = 1; var4 < u_i_Y; var4++) {
            u_ai_c_c[var4] = u_ai_c_c[var4 - 1] + var2;
        }

        u_i_Z = this.um_a_20(u_i_Z);
        u_i_aa = UCls_d.u_oc_a.um_a_20(u_i_aa);
        int var5 = UCls_d.u_ab_d_d[this.u_i_p] >> 2 & 3;

        for (int var6 = 0; var6 < var5; var6++) {
            u_az_a[var6] = true;
        }

        var5 = UCls_d.u_ab_d_d[this.u_i_p] >> 4 & 3;

        for (int var7 = UCls_d.u_b_c_d - 1; var7 >= UCls_d.u_b_c_d - var5; var7--) {
            u_az_a[var7] = true;
        }

        if (var0) {
            int var8 = this.u_i_r;
            int var9 = UCls_d.u_oc_a.u_i_r;
            short var10 = UCls_d.u_oc_a.u_as_a_c[4];
            if (this.um_b_93(UCls_d.u_oc_a) == 0) {
                if (var8 > var9) {
                    for (int var11 = 0; var11 < u_i_Y; var11++) {
                        if (u_ai_c_c[var11] <= var9 + var10 / 2 && var11 != u_i_aa) {
                            u_az_a[var11] = true;
                        }
                    }
                } else {
                    for (int var12 = 0; var12 < u_i_Y; var12++) {
                        if (u_ai_c_c[var12] >= var9 + var10 / 2 && var12 != u_i_aa) {
                            u_az_a[var12] = true;
                        }
                    }
                }
            } else {
                u_az_a[u_i_aa] = true;
            }
        }
    }

    private static int um_b_84(int var0) {
        int var1 = -1;

        for (int var2 = 0; var2 < u_i_Y; var2++) {
            if (!u_az_a[var2]) {
                if (var1 != -1) {
                    int var3 = Math.abs(var0 - var2);
                    int var4 = Math.abs(var0 - var1);
                    if (var3 >= var4 && var3 != var4) {
                        continue;
                    }
                }

                var1 = var2;
            }
        }

        return var1;
    }

    final void um_c_106(int var0) throws Exception {
        if (this.u_z_a_c) {
            this.um_i_149();
            if (UCls_d.u_z_k) {
                this.u_i_g_c = this.u_i_h_c = UCls_d.u_oc_a.u_i_g_c;
                this.u_i_l_c = 0;
                this.um_a_42(var0, 0, false);
                this.u_i_m_c = -1;
            } else {
                int var1 = um_a_36(this.u_i_x, this.u_i_p, this.u_i_t, UCls_d.u_oc_a.u_i_y, UCls_d.u_oc_a.u_i_q, UCls_d.u_oc_a.u_i_u);
                int var2;
                byte var3;
                if (this.u_z_h) {
                    var2 = UCls_d.u_oc_a.u_ai_a_c[1];
                    var3 = 28;
                } else {
                    var2 = UCls_d.u_oc_a.u_ai_a_c[1];
                    var3 = 26;
                }

                int var4;
                label45: {
                    var4 = var2 * (var3 - (this.u_i_b_c >> 1)) >> 5;
                    UCls_c var5;
                    boolean var6;
                    if (var1 > 9716) {
                        var4 >>= 4;
                        var5 = this;
                        var6 = false;
                    } else {
                        if (var1 > 2048 || var1 > -1000 || var1 >= -1500) {
                            break label45;
                        }

                        var5 = this;
                        var6 = true;
                    }

                    var5.um_a_67(var6);
                }

                if (!this.u_z_g) {
                    this.u_i_r = this.u_i_r + (var0 * (-this.u_i_r * 12 >> 4) >> 12);
                    this.u_i_h_c = var4;
                    if (this.u_b_h > 0) {
                        this.u_i_h_c = this.u_i_h_c + this.u_i_h_c * this.u_b_h / 100;
                    }

                    if (UCls_d.u_oc_a.u_b_h < 0) {
                        this.u_i_h_c = this.u_i_h_c + this.u_i_h_c * UCls_d.u_oc_a.u_b_h / 100;
                    }
                }

                if (this.u_i_G > 0) {
                    this.u_i_G--;
                    this.u_i_h_c >>= 2;
                }

                this.um_a_42(var0, 0, false);
            }
        }
    }

    private void um_b_89(int var0, int var1, int var2) {
        byte var3 = 0;
        int var4 = 0;
        int var5;
        if ((var5 = this.u_i_p - UCls_d.u_ai_v[0]) < 0) {
            var5 = this.u_i_p + UCls_d.u_i_ao - UCls_d.u_ai_v[0];
        }

        label35: {
            int var6 = UCls_d.u_ai_C[var5] - UCls_d.u_i_K_d;
            int var7 = this.u_i_r - UCls_d.u_oc_a.u_i_r;
            int var8;
            if (var2 < 1877) {
                var3 = 0;
                var8 = 0;
            } else if (Math.abs(var6) < 68) {
                if (Math.abs(var7) >= var5 * 10) {
                    var3 = 1;
                    var4 = var7 < 0 ? 0 : 1;
                    break label35;
                }

                var3 = 0;
                var8 = 0;
            } else {
                var3 = 1;
                var8 = var7 < 0 ? 0 : 1;
            }

            var4 = var8;
        }

        UCls_d.um_a_34(var3, var2, var0, var1, var4);
        if (!UCls_d.u_z_k && this.u_i_b_c >= 0) {
            this.um_a_31(var0, var1, var2);
        }
    }

    final void um_a_33(int var0, int var1, int var2, int var3) {
        this.u_z_h = false;
        this.u_i_r = 0;
        this.u_i_s = this.u_i_r;
        this.u_i_x = var0;
        this.u_i_p = var1;
        this.u_i_t = var2;
        this.um_j_153(var3);
        this.u_i_y = this.u_i_x;
        this.u_i_u = this.u_i_t;
        this.u_i_q = this.u_i_p;
        this.u_i_v = 0;
        this.u_i_D = 0;
        this.u_i_C = 0;
        this.u_i_g_c = 0;
        this.u_i_i_c = 0;
        this.u_i_j_c = 0;
        this.u_i_f_c = 1;
        this.u_i_h_c = this.u_ai_a_c[this.u_i_f_c];
        this.u_z_g = false;
        this.u_i_G = 0;
        this.u_i_l_c = 0;
        this.u_i_m_c = 0;
        this.u_i_n_c = this.u_i_m_c;
        this.u_i_b_c = -1;
        if (this.u_i_a_c == 0) {
            u_i_J = 0;
            u_i_K = 1200;
            this.u_i_b_c = 2;
        }

        this.u_i_E = 0;
    }

    final void um_f_137() {
        this.u_ai_a_c = null;
        this.u_as_a_c = null;
    }

    private void um_i_149() {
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
                this.u_b_c = (byte)UCls_b.randomRange(0, 7);
                if (this.u_b_c == 6) {
                    this.u_b_c = (byte)(this.u_b_c + (byte)UCls_d.u_i_bz);
                }
            } else if (this.u_b_a <= 0 && this.u_b_b == 2) {
                if (this.u_i_a_c != 0) {
                    this.um_c_110(this.u_i_p, this.u_i_r, this.u_i_v);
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

        if (this.u_i_a_c != 0 && this.u_i_G <= 0) {
            this.u_z_g = false;
            this.u_i_g_c = this.u_i_h_c;
        }
    }

    final void um_d_119(int var0) throws Exception {
        this.u_i_n_c = this.u_i_m_c;
        this.um_i_149();
        if (UCls_d.u_z_t) {
            if (UCls_d.u_i_aK == 3 || (this.u_b_f & 64) == 64 && ((this.u_b_f & 63) >= 31 || (this.u_b_f & 63) >= 32 || (this.u_b_f & 63) == 8)) {
                UCls_d.u_z_t = false;
                UCls_d.u_i_aY = 0;
            }
        } else if (!UCls_d.u_z_k && UCls_d.u_i_aM == 3 && UCls_d.u_i_o_d != 8 && !UCls_d.u_z_t && this.u_b_f == 0 && UCls_d.u_i_aK < 3 && 3 > UCls_d.u_i_aW) {
            int var1;
            label477: {
                var1 = UCls_b.randomRange(0, 200);
                byte var2;
                if (UCls_d.um_a_16() - UCls_d.u_j_i > 15000 * (UCls_d.u_i_aW + 1)) {
                    var2 = 29;
                } else {
                    if (UCls_d.um_a_16() - UCls_d.u_j_i >= 15000 * (UCls_d.u_i_aW + 1)) {
                        break label477;
                    }

                    var2 = 30;
                }

                var1 = var2;
            }

            if (var1 > 28 && var1 < 30) {
                UCls_d.u_z_t = true;
                UCls_d.u_i_aX = 15;
                UCls_d.u_i_aY = (var1 + UCls_d.u_i_aW) % 2;
                UCls_d.u_i_aW++;
            }
        }

        um_b_85(var0);
        if (u_i_L > 0) {
            u_i_L -= var0;
        }

        if (UCls_d.u_z_k) {
            if (this.u_i_o != 0) {
                this.um_g_143();
            }

            this.u_i_l_c = 0;
            u_i_W = 0;
            this.u_i_g_c -= 113777 * var0 >> 12;
            if (this.u_i_g_c < 0) {
                this.u_i_g_c = 0;
            }

            this.u_i_h_c = this.u_i_g_c;
            this.um_a_42(var0, 0, false);
            u_i_U += var0;
            if (this.u_i_G > 0) {
                this.u_i_G -= var0;
            }

            label338:
            if (this.u_i_G < 0) {
                this.u_i_f_c = 1;
                byte var3;
                if (this.u_i_g_c > 68266) {
                    if (this.u_i_m_c != 0) {
                        if (u_i_U > 800) {
                            u_i_U = 0;
                            if (this.u_i_m_c < 0) {
                                if (this.u_i_m_c > -2) {
                                    this.u_i_m_c--;
                                }
                            } else if (this.u_i_m_c > 0 && this.u_i_m_c < 2) {
                                this.u_i_m_c++;
                            }
                        }
                        break label338;
                    }

                    if (u_i_U > 1200) {
                        UCls_c var4;
                        byte var5;
                        if (this.u_i_r > 0) {
                            var4 = this;
                            var5 = -1;
                        } else {
                            var4 = this;
                            var5 = 1;
                        }

                        var4.u_i_m_c = var5;
                        u_i_U = 0;
                    }

                    var3 = -1;
                } else {
                    var3 = -1;
                }

                u_i_T = var3;
            }

            UCls_d.u_i_B_d |= 65536;
        } else {
            boolean var6;
            int var7 = (var6 = this.u_i_v == 0) ? 0 : this.u_i_l_c + ((this.u_i_l_c >> 4) * var0 >> 12);
            if (UCls_d.u_i_f_d != 50) {
                if (UCls_d.u_ab_a_d[5] > 0) {
                    var7 = -this.u_i_k_c;
                    if (this.u_i_o != 0) {
                        var7 >>= 2;
                    }

                    if ((this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 5) {
                        var7 = this.u_i_k_c;
                    }
                } else if (UCls_d.u_ab_a_d[7] > 0) {
                    var7 = this.u_i_k_c;
                    if (this.u_i_o != 0) {
                        var7 >>= 2;
                    }

                    if ((this.u_b_f & 64) == 64 && (this.u_b_f & 63) == 5) {
                        var7 = -this.u_i_k_c;
                    }
                } else if (UCls_d.u_ab_a_d[3] <= 0 || UCls_d.u_i_o_d == 7 && UCls_d.u_i_aT == 2) {
                    if (UCls_d.u_ab_a_d[1] > 0) {
                        if (this.u_i_v == 0) {
                            boolean var8 = false;
                            UCls_c var9;
                            int var10;
                            if (this.u_i_g_c < 227555) {
                                var9 = this;
                                var10 = 767 * this.u_i_g_c / 227555;
                            } else {
                                var9 = this;
                                var10 = 767;
                            }

                            var9.u_i_D = var10 << 12;
                            this.u_i_v = 1;
                        }
                    } else if (UCls_d.u_ab_a_d[6] > 0 && (this.u_b_a > 0 && this.u_b_b == 1 || this.u_b_b == 2)) {
                        if (1 == this.u_b_b) {
                            this.u_b_a = 0;
                            this.u_b_b = 2;
                            if (this.u_b_c == 6) {
                                this.u_b_c = (byte)(this.u_b_c + (byte)UCls_d.u_i_bz);
                            }
                        } else if (this.u_b_b == 2) {
                            this.um_c_110(this.u_i_p, this.u_i_r, this.u_i_v);
                            this.u_b_b = -1;
                            this.u_b_e = 1;
                            this.u_b_a = 0;
                        }
                    }
                } else if (UCls_d.u_i_o_d != 6 && UCls_d.u_oc_a.u_i_X > 0) {
                    this.u_b_g = (byte)(50 * Math.min(UCls_d.u_oc_a.u_i_X, 10) / 10);
                    this.u_b_f = 94;
                    this.u_b_h = 30;
                    this.u_i_X = 0;
                    UCls_d.u_z_g_d = true;

                    try {
                        if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(2, 0)) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(2, 0);
                        }
                    } catch (Exception e) {
                    }
                }

                if (UCls_d.u_ab_a_d[9] > 0 || UCls_d.u_i_o_d == 7 && UCls_d.u_i_aT == 2) {
                    if (this.u_i_f_c != 0) {
                        if (this.u_i_f_c > 1) {
                            u_i_W = 0;
                        }

                        this.u_i_f_c = 0;

                        try {
                            if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(3, 0)) {
                                UCls_b.um_d_117();
                                UCls_b.um_b_88(3, 0);
                            }
                        } catch (Exception e2) {
                        }

                        UCls_d.u_i_T_d = 6000;
                    }
                } else if (u_i_W <= 0) {
                    this.u_i_f_c = 1;

                    try {
                        if (this.u_i_g_c == 0 && !UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(-1, 0)) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(-1, 0);
                        }
                    } catch (Exception e3) {
                    }
                }

                if (u_i_W > 0) {
                    u_i_W -= var0;
                    if (u_i_W <= 0) {
                        this.u_i_f_c = 1;
                        UCls_d.u_i_T_d = 6000;
                    }
                }

                UCls_c var14;
                int var15;
                if (!var6) {
                    var14 = this;
                    var15 = this.u_i_g_c;
                } else if (u_i_P == 0) {
                    var14 = this;
                    var15 = 0;
                } else {
                    var14 = this;
                    var15 = this.u_ai_a_c[this.u_i_f_c];
                }

                var14.u_i_h_c = var15;
                if (this.u_i_E != 0 && this.u_i_f_c != 0 && var6) {
                    if (this.u_i_E == 1) {
                        var14 = this;
                        var15 = 136533;
                    } else {
                        var14 = this;
                        var15 = 56888;
                    }

                    var14.u_i_h_c = var15;
                    UCls_d.u_i_bi -= 7;
                }

                this.um_a_42(var0, var7, var6);
                if (this.u_i_y != this.u_i_x) {
                    UCls_d.u_i_B_d |= 8;
                }

                label525: {
                    var6 = this.u_i_v == 0;
                    if (this.u_i_f_c == 0 && this.u_i_o == 0) {
                        var14 = this;
                        var15 = 0;
                    } else {
                        if (this.u_i_o != 0) {
                            byte var16;
                            if (this.u_i_o == 1) {
                                if (!this.u_z_b_c && !this.u_z_c) {
                                    var14 = this;
                                    var16 = -2;
                                } else {
                                    var14 = this;
                                    var16 = -1;
                                }
                            } else if (!this.u_z_b_c && !this.u_z_c) {
                                var14 = this;
                                var16 = 2;
                            } else {
                                var14 = this;
                                var16 = 1;
                            }

                            var14.u_i_m_c = var16;
                            if (this.u_z_b_c) {
                                this.u_z_b_c = false;
                            }

                            if (this.u_z_c) {
                                this.um_g_143();
                            }
                            break label525;
                        }

                        int var17 = this.u_i_l_c;
                        int var18 = this.u_i_k_c * 200 >> 10;
                        int var19 = this.u_i_k_c * 500 >> 10;
                        int var20 = this.u_i_k_c * 50 >> 10;
                        int var21 = this.u_i_k_c * 100 >> 10;
                        if (var17 <= -var19 || var17 <= -var21 && this.u_i_n_c == -2) {
                            this.um_g_144(1);
                            break label525;
                        }

                        if (var17 >= var19 || var17 >= var21 && this.u_i_n_c == 2) {
                            this.um_g_144(2);
                            break label525;
                        }

                        if (var17 > -var18 && (var17 > -var20 || this.u_i_n_c != -1)) {
                            if (var17 < var18 && (var17 < var20 || this.u_i_n_c != 1)) {
                                if (this.u_i_m_c > 0) {
                                    var14 = this;
                                    var15 = this.u_i_m_c - 1;
                                } else {
                                    if (this.u_i_m_c >= 0) {
                                        break label525;
                                    }

                                    var14 = this;
                                    var15 = this.u_i_m_c + 1;
                                }
                            } else {
                                var14 = this;
                                var15 = 1;
                            }
                        } else {
                            var14 = this;
                            var15 = -1;
                        }
                    }

                    var14.u_i_m_c = var15;
                }

                if (this.u_z_f) {
                    int var22;
                    if ((var22 = (this.u_i_w << 12) / 300) > 4096) {
                        var22 = 4096;
                    }

                    UCls_d.um_a_33(800 + (1600 * var22 >> 12), 0, 1, 6 * var22 >> 12);
                }

                if (this.u_i_g_c << 1 >> 12 != this.u_i_g_c - this.u_i_i_c << 1 >> 12) {
                    UCls_d.u_i_B_d |= 65536;
                }

                label375: {
                    if (this.u_i_r >= UCls_d.u_i_ah + UCls_d.u_i_ai) {
                        this.u_i_r = UCls_d.u_i_ah + UCls_d.u_i_ai;
                        if (this.u_i_o == 0) {
                            break label375;
                        }
                    } else {
                        if (this.u_i_r > -(UCls_d.u_i_ah + UCls_d.u_i_ai)) {
                            break label375;
                        }

                        this.u_i_r = -(UCls_d.u_i_ah + UCls_d.u_i_ai);
                        if (this.u_i_o == 0) {
                            break label375;
                        }
                    }

                    this.u_z_c = true;
                    UCls_d.u_i_bu = (int)(UCls_d.u_i_bu + (System.currentTimeMillis() - UCls_d.u_j_j));
                }

                while (u_i_P < this.u_ai_b_c.length - 1 && this.u_i_g_c > this.u_ai_b_c[u_i_P]) {
                    u_i_P++;
                }

                while (u_i_P > 1 && this.u_i_g_c < this.u_ai_b_c[u_i_P - 1]) {
                    u_i_P--;
                }

                label353: {
                    if (var6) {
                        if (this.u_i_n_c == this.u_i_m_c && !this.u_z_f) {
                            break label353;
                        }

                        if (Math.abs(this.u_i_m_c) == 2) {
                            u_i_U = 0;
                            break label353;
                        }

                        if (Math.abs(this.u_i_n_c) != 2) {
                            break label353;
                        }
                    } else if (u_i_T < 0) {
                        break label353;
                    }

                    u_i_T = -1;
                }

                if (u_i_T >= 0) {
                    u_i_U += var0;
                }

                if (this.u_i_o != 0 && UCls_d.u_i_o_d == 2) {
                    UCls_d.u_ai_j_d[19] = UCls_d.um_a_16();
                }

                if (u_z_d && !u_z_e) {
                    UCls_d.u_ai_j_d[2] = UCls_d.um_a_16();
                }

                if (this.u_i_o != 0) {
                    UCls_d.u_i_z_d = UCls_d.u_i_z_d + Math.abs(UCls_d.u_i_A_d * (UCls_d.u_i_j_d << 12) / 10000 >> 12);
                    if (UCls_d.u_i_z_d > UCls_d.u_i_A_d) {
                        UCls_d.u_i_z_d = UCls_d.u_i_A_d;
                    }
                }

                if (this.u_i_g_c > this.u_ai_a_c[1]) {
                    this.u_i_g_c = this.u_ai_a_c[1];
                }

                if (this.u_b_h > 0) {
                    this.u_i_g_c = this.u_i_g_c + this.u_i_g_c * this.u_b_h / 100;
                }

                if (UCls_d.u_oc_b != null && UCls_d.u_oc_b.u_b_h < 0) {
                    this.u_i_g_c = this.u_i_g_c + this.u_i_g_c * UCls_d.u_oc_b.u_b_h / 100;
                }

                if (UCls_d.u_i_o_d == 7 && UCls_d.u_i_aT == 2) {
                    if (this.u_i_g_c > 0) {
                        if (!UCls_d.u_z_u) {
                            UCls_d.u_i_aZ += 10000;
                            UCls_d.u_z_u = true;
                        }

                        UCls_d.u_i_aV++;
                        UCls_d.u_i_aV++;
                        UCls_d.u_i_aV++;
                        UCls_d.u_i_aV++;
                        this.u_i_g_c = this.u_i_g_c >> UCls_d.u_i_aV++;
                    } else {
                        UCls_d.u_z_u = true;
                    }
                }

                if (this.u_i_G > 0) {
                    this.u_i_g_c = this.u_i_g_c - (this.u_i_g_c >> 3);
                }
            }
        }
    }

    final void um_e_130(int var0) {
        u_i_K -= var0;
        if (u_i_K <= 0) {
            u_i_J = UCls_b.randomRange(-1, 2);
            int var1;
            short var2;
            if (this.u_i_m_c == 0) {
                var1 = u_i_K;
                var2 = 1200;
            } else if (Math.abs(this.u_i_m_c) == 1) {
                var1 = u_i_K;
                var2 = 800;
            } else {
                var1 = u_i_K;
                var2 = 400;
            }

            u_i_K = var1 + var2;
        }
    }

    private void um_a_27(int var0, int var1) {
        if (u_i_L > 0) {
            um_a_48(UCls_d.u_aoa_a[u_i_M], u_i_N, var0 + u_i_O, var1, 1600 - u_i_L, 1600);
        }

        if (UCls_d.u_i_f_d == 50) {
            u_i_J = 0;
        }

        var1 += u_i_J;
        this.um_b_88(var0, var1);
    }

    private void um_b_88(int var0, int var1) {
        if (UCls_d.u_oc_a.u_b_f != 0 && (UCls_d.u_oc_a.u_b_f & 64) == 64) {
            boolean var2 = false;
            switch (UCls_d.u_oc_a.u_b_f & 63) {
                case 32:
                    int var3 = 2 + (this.u_i_m_c > 0 ? 1 : (this.u_i_m_c < 0 ? -1 : 0));
                    u_oa_a.um_b_96(UCls_d.u_graphics_a, 6 + var3, var0, var1, 0);
                    return;
            }
        }

        label85: {
            UCls_a var4;
            Graphics g;
            int var6;
            switch (this.u_i_m_c) {
                case -2:
                    int var7 = 2 + this.u_i_m_c;
                    var4 = u_oa_a;
                    g = UCls_d.u_graphics_a;
                    var6 = var7;
                    break;
                case -1:
                case 1:
                    var4 = u_oa_a;
                    g = UCls_d.u_graphics_a;
                    var6 = 2 + this.u_i_m_c;
                    break;
                case 0:
                    int var8 = this.u_i_f_c == 0 ? 5 : 2;
                    var4 = u_oa_a;
                    g = UCls_d.u_graphics_a;
                    var6 = var8;
                    break;
                case 2:
                    int var9 = 2 + this.u_i_m_c;
                    var4 = u_oa_a;
                    g = UCls_d.u_graphics_a;
                    var6 = var9;
                    break;
                default:
                    break label85;
            }

            var4.um_a_64(g, var6, 0, var0, var1, 0);
        }

        if (UCls_d.u_oc_a.u_b_f != 0 && (UCls_d.u_oc_a.u_b_f & 64) == 64) {
            int var10 = 0;
            switch (UCls_d.u_oc_a.u_b_f & 63) {
                case 5:
                    UCls_d.u_aoa_a[8].um_b_96(UCls_d.u_graphics_a, 1, var0 - 20, var1 - 38, 0);
                    break;
                case 8:
                    Image image = UCls_d.u_aaimage_a_d[14][2];
                    UCls_d.u_graphics_a.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 0, var0 - 23, var1 - 31, 0);
                    break;
                case 31:
                    UCls_d.u_aoa_a[8].um_b_96(UCls_d.u_graphics_a, 3, var0, var1 - 38, 0);
                    break;
                case 33:
                    var10 = 16744640;
                case 34:
                    if (var10 == 0) {
                        var10 = 16776960;
                    }
                case 35:
                    if (var10 == 0) {
                        var10 = 12632256;
                    }

                    UCls_d.u_graphics_a.setColor(var10);
                    UCls_d.u_graphics_a.drawArc(var0 - 32, var1 - 32 - 5, 65, 65, 0, 360);
                    UCls_d.u_graphics_a.drawArc(var0 - 31, var1 - 31 - 5, 63, 63, 0, 360);
                    UCls_d.u_graphics_a.drawArc(var0 - 30, var1 - 30 - 5, 61, 61, 0, 360);
            }
        }

        if (UCls_d.u_oc_a.u_b_d < 9) {
            int var12 = UCls_d.u_oc_a.u_b_d * 3 + 2;
            UCls_d.u_graphics_a.setColor(15773744);
            UCls_d.u_graphics_a.drawArc(var0 - (var12 >> 1), var1 - (var12 >> 1) - 5, var12, var12, 0, 360);
        }

        if (UCls_d.u_z_t) {
            UCls_d.u_i_aX--;
            if (UCls_d.u_i_aX <= -2) {
                UCls_d.u_z_t = false;
                this.u_i_X = 0;
                this.u_i_g_c = 0;
                UCls_d.u_z_g_d = true;
                return;
            }

            if (UCls_d.u_i_aX > 0) {
                if (UCls_d.u_i_aY == 0) {
                    UCls_d.u_aoa_a[8].um_b_96(UCls_d.u_graphics_a, 2, var0, var1, 0);
                    return;
                }
            } else {
                if (UCls_d.u_i_aX == 0) {
                    try {
                        if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0) && !UCls_b.um_a_28(1, 0)) {
                            UCls_b.um_d_117();
                            UCls_b.um_b_88(1, 0);
                        }
                    } catch (Exception e) {
                    }
                }

                int[] ints = new int[]{4, 7};
                UCls_d.um_a_34(6 + ints[UCls_d.u_i_aY], 1000000, var0 - 13, var1 - 35, 0);
            }
        }
    }

    private void um_c_110(int var0, int var1, int var2) {
        this.u_b_d = 9;
        this.u_b_g = 50;
        if (this.u_i_a_c != 1 || this.u_b_c <= 3 && this.u_i_b_c <= UCls_d.u_i_aK) {
            byte var3 = -1;
            if (this.u_i_a_c != 1) {
                try {
                    if (!UCls_b.um_a_28(5 + UCls_d.u_i_bv, 0)) {
                        UCls_b.um_d_117();
                        if (this.u_b_c == 4) {
                            UCls_b.um_b_88(2, 0);
                        } else if (this.u_b_c == 2) {
                            UCls_b.um_b_88(12, 0);
                        } else if (this.u_b_c == 5) {
                            UCls_b.um_b_88(11, 0);
                        } else {
                            UCls_b.um_b_88(10, 0);
                        }
                    }
                } catch (Exception e) {
                }
            }

            label118: {
                byte var5;
                switch (this.u_b_c) {
                    case 0:
                    case 1:
                        int var6 = var0;
                        byte var7 = 4;
                        switch (this.u_b_c) {
                            case 0:
                                var7 = 4;
                                break;
                            case 1:
                                var7 = 7;
                                var2 = 0;
                        }

                        int var8 = 0;

                        while (true) {
                            if (var8 >= UCls_d.u_aai_f.length) {
                                break label118;
                            }

                            if (UCls_d.u_aai_f[var8][0] == -1) {
                                UCls_d.u_aai_f[var8][0] = var6 & 4095 | (Math.max(var6 - UCls_d.u_oc_a.u_i_p, 0) & 15) << 12 | (var7 & '\uffff') << 16;
                                UCls_d.u_aai_f[var8][1] = var1 & 65535 | (var2 & 65535) << 16;
                                UCls_c var9 = this.u_i_a_c == 1 ? UCls_d.u_oc_a : UCls_d.u_oc_b;
                                if ((this.u_i_a_c == 1 || var9.u_z_a_c) && (var9.u_i_p - this.u_i_p + UCls_d.u_i_ao) % UCls_d.u_i_ao < 20) {
                                    if (this.u_i_a_c == 1) {
                                        UCls_d.u_aai_f[var8][0] = -1;
                                        UCls_d.u_aai_f[var8][1] = UCls_d.u_aai_f[var8][1] | 536870912;
                                    } else {
                                        UCls_d.u_aai_f[var8][1] = UCls_d.u_aai_f[var8][1] | 1073741824;
                                    }
                                }
                                break label118;
                            }

                            var8++;
                        }
                    case 2:
                        this.u_b_f = 72;
                        break label118;
                    case 3:
                        if (this.u_i_a_c == 1
                                && (
                                    UCls_d.u_oc_a.u_b_f <= 0
                                        || (UCls_d.u_oc_a.u_b_f & 64) != 64
                                        || (UCls_d.u_oc_a.u_b_f & 63) != 8 && (UCls_d.u_oc_a.u_b_f & 63) != 31 && (UCls_d.u_oc_a.u_b_f & 63) < 32
                                )
                            || this.u_i_a_c == 0 && (UCls_d.u_oc_b.u_b_f <= 0 || (UCls_d.u_oc_b.u_b_f & 64) != 64 || (UCls_d.u_oc_b.u_b_f & 63) != 8)) {
                            UCls_c var10;
                            (var10 = this.u_i_a_c == 1 ? UCls_d.u_oc_a : UCls_d.u_oc_b).u_b_f = 69;
                            var10.u_b_g = 50;
                            this.u_b_f = 64;
                        }
                        break label118;
                    case 4:
                        this.u_b_f = 94;
                        this.u_b_h = 20;
                        break label118;
                    case 5:
                        this.u_b_f = 95;
                        UCls_c var11;
                        if ((var11 = this.u_i_a_c == 1 ? UCls_d.u_oc_a : UCls_d.u_oc_b).u_b_h < 0) {
                            this.u_b_h = var11.u_b_h;
                            var11.u_b_h = 0;
                        }
                        break label118;
                    case 6:
                        var5 = 32;
                        break;
                    case 7:
                        var5 = 33;
                        break;
                    case 8:
                        var5 = 34;
                        break;
                    case 9:
                        var5 = 35;
                        break;
                    default:
                        break label118;
                }

                var3 = var5;
            }

            if (var3 != -1) {
                this.u_b_f = (byte)(var3 & 63 | 64);
                this.u_b_h = 30;
            }
        }
    }

    final int um_a_49(UCls_c var0) {
        return um_a_36(this.u_i_x, this.u_i_p, this.u_i_t, var0.u_i_x, var0.u_i_p, var0.u_i_t);
    }

    private int um_b_93(UCls_c var0) {
        return um_a_36(this.u_i_y, this.u_i_q, this.u_i_u, var0.u_i_y, var0.u_i_q, var0.u_i_u);
    }

    private static int um_a_36(int var0, int var1, int var2, int var3, int var4, int var5) {
        return ((var0 - var3) * UCls_d.u_i_ao + (var1 - var4) << 10) + var2 - var5;
    }

    private void um_j_153(int var0) {
        this.u_i_t += var0;

        while (this.u_i_t >= 1024) {
            if (this.u_i_a_c == 0) {
                UCls_d.u_i_R_d = UCls_d.u_i_R_d + UCls_d.u_ai_n[this.u_i_p];
                UCls_d.u_i_S_d = UCls_d.u_i_S_d + UCls_d.u_ai_o[this.u_i_p];
            }

            this.u_i_t -= 1024;
            this.u_i_p++;
            if (this.u_i_p == UCls_d.u_i_ao) {
                this.u_i_x++;
                this.u_i_p = 0;
                UCls_d.u_z_g_d = true;
            }
        }

        while (this.u_i_t < 0) {
            this.u_i_t += 1024;
            this.u_i_p--;
            if (this.u_i_p < 0) {
                this.u_i_p = UCls_d.u_i_ao - 1;
                this.u_i_x--;
            }
        }
    }

    private void um_a_42(int var0, int var1, boolean var2) throws Exception {
        this.u_i_s = this.u_i_r;
        this.u_i_u = this.u_i_t;
        this.u_i_q = this.u_i_p;
        this.u_i_y = this.u_i_x;
        if (!this.u_z_g) {
            int var3 = 102400;
            if (this.u_i_h_c == 0) {
                this.u_i_i_c = -(this.u_i_e_c * var0 >> 12);
                if (this.u_i_o != 0) {
                    this.u_i_i_c >>= 2;
                }

                this.u_i_g_c = this.u_i_g_c + this.u_i_i_c;
                if (this.u_i_g_c < 0) {
                    this.u_i_g_c = 0;
                }

                var3 += var3 >> 1;
            } else {
                int var4 = this.u_i_d_c;
                this.u_i_i_c = this.u_i_g_c;
                this.u_i_g_c = this.u_i_g_c + (Math.min(Math.max(var0 * var4 >> 12, 0), 4096) * (this.u_i_h_c - this.u_i_g_c) >> 12);
                this.u_i_i_c = this.u_i_g_c - this.u_i_i_c;
                this.u_i_g_c += 2000 * var0 >> 12;
            }

            if (this.u_i_o != 0 && this.u_i_g_c < var3) {
                this.u_z_c = true;
                UCls_d.u_i_bu = (int)(UCls_d.u_i_bu + (System.currentTimeMillis() - UCls_d.u_j_j));
            }

            if (this.u_i_g_c == 0) {
                this.u_i_m_c = 0;
                this.u_i_l_c = 0;
                if (this.u_i_a_c == 0) {
                    u_i_V = 0;
                }
            } else {
                label156: {
                    if (this.u_i_o != 0) {
                        int var5;
                        if ((var5 = this.u_i_p - 1) < 0) {
                            var5 += UCls_d.u_i_ao;
                        }

                        int var6 = UCls_d.u_ai_n[this.u_i_p];
                        int var7 = UCls_d.u_ai_n[var5];
                        if (var6 == 0 || ((var6 ^ var7) & -2147483648) != 0) {
                            this.u_z_c = true;
                            UCls_d.u_i_bu = (int)(UCls_d.u_i_bu + (System.currentTimeMillis() - UCls_d.u_j_j));
                        }
                    }

                    UCls_c var8;
                    int var9;
                    label132: {
                        int var10;
                        if (var1 == 0) {
                            if (Math.abs(var10 = var0 * this.u_i_k_c / this.u_as_a_c[1]) >= Math.abs(this.u_i_l_c)) {
                                var8 = this;
                                var9 = 0;
                                break label132;
                            }

                            if (this.u_i_l_c >= 0) {
                                if (this.u_i_l_c <= 0) {
                                    break label156;
                                }

                                var8 = this;
                                var9 = this.u_i_l_c - var10;
                                break label132;
                            }
                        } else {
                            var10 = var0 * (var1 - this.u_i_l_c) / this.u_as_a_c[0];
                            if (this.u_i_l_c != var1 && var10 == 0) {
                                var10 = var1 >= 0 ? 1 : -1;
                            }

                            if (this.u_i_v != 0) {
                                var10 <<= 1;
                            }

                            var10 >>= 1;
                        }

                        var8 = this;
                        var9 = this.u_i_l_c + var10;
                    }

                    var8.u_i_l_c = var9;
                }
            }
        }

        boolean var11 = true;
        if (this.u_i_o == 1 && UCls_d.u_ai_n[this.u_i_p] > 0 || this.u_i_o == 2 && UCls_d.u_ai_n[this.u_i_p] < 0) {
            var11 = false;
        }

        if (var2 && var11) {
            if (this.u_i_o != 0 && !this.u_z_c) {
                this.u_i_l_c = this.u_i_o == 1 ? -this.u_i_k_c : this.u_i_k_c;
                this.u_i_l_c = this.u_i_l_c * var0 / this.u_as_a_c[0];
            }

            int var12 = (UCls_d.u_ai_n[this.u_i_p] << 12) / 91;
            int var13 = (this.u_i_g_c << 12) / 91022;
            int var14 = (1100 * var13 >> 12) * var12 >> 12;
            UCls_c var15;
            int var16;
            int var17;
            byte var18;
            if (var1 == 0) {
                var15 = this;
                var16 = this.u_i_r;
                var17 = var14 * var0 >> 12;
                var18 = 2;
            } else {
                var15 = this;
                var16 = this.u_i_r;
                var17 = var14 * var0;
                var18 = 12;
            }

            var15.u_i_r = var16 + (var17 >> var18);
            u_i_V = var14;
        }

        UCls_c var19;
        int var20;
        int var21;
        if (this.u_i_v == 0) {
            var19 = this;
            var20 = this.u_i_r;
            var21 = this.u_i_l_c;
        } else {
            var19 = this;
            var20 = this.u_i_r;
            var21 = this.u_i_l_c >> 1;
        }

        var19.u_i_r = var20 + (var21 * var0 >> 12);
        this.u_i_j_c = (this.u_i_g_c * var0 >> 12) / 40;
        int var22 = UCls_d.u_ai_o[this.u_i_p];
        this.um_j_153(this.u_i_j_c);
        this.u_i_C = UCls_d.u_ai_o[this.u_i_p];
        this.u_z_f = false;
        if (this.u_i_v == 0) {
            int var23;
            if ((var23 = var22 - this.u_i_C) > 22) {
                this.u_i_D = UCls_b.um_a_20(512 - var22) * this.u_i_j_c / var0;
                this.u_i_v = (this.u_i_D >> 12) * var0 >> 12;
                this.u_i_v = this.u_i_v - (UCls_b.um_a_20(512 - this.u_i_C) * this.u_i_t >> 12);
                this.u_i_w = this.u_i_v;
                UCls_d.u_ai_j_d[12] = UCls_d.u_ai_j_d[12] + 100;
            }
        } else {
            this.u_i_v = this.u_i_v + ((this.u_i_D >> 12) * var0 >> 12);
            this.u_i_v = this.u_i_v - (UCls_b.um_a_20(512 - this.u_i_C) * this.u_i_j_c >> 12);
            if (this.u_i_v > this.u_i_w) {
                this.u_i_w = this.u_i_v;
            }

            this.u_i_D -= var0 * 2200;
            if (this.u_i_v <= 0) {
                this.u_z_f = true;
                byte var24;
                if (this.u_i_D < -4915200 && this.u_i_C == 0) {
                    this.u_i_D = -(this.u_i_D / 3);
                    var19 = this;
                    var24 = 1;
                } else {
                    this.u_i_D = 0;
                    var19 = this;
                    var24 = 0;
                }

                var19.u_i_v = var24;
            }
        }

        this.um_j_152();
    }

    private int um_b_82() {
        int var0 = UCls_d.u_ab_d_d[this.u_i_p] >> 2 & 3;
        return -UCls_d.u_i_ah + var0 * UCls_d.u_i_ak;
    }

    private int um_c_103() {
        int var0 = UCls_d.u_ab_d_d[this.u_i_p] >> 4 & 3;
        return UCls_d.u_i_ah - var0 * UCls_d.u_i_ak;
    }

    private void um_j_152() {
        this.u_i_E = 0;
        int var0 = this.u_as_a_c[4] >> 1;
        int var1 = this.um_b_82();
        if (this.u_i_r - var0 < var1) {
            this.u_i_F = 1;
            UCls_c var2;
            byte var3;
            if (this.u_i_r + var0 < var1) {
                var2 = this;
                var3 = 2;
            } else {
                var2 = this;
                var3 = 1;
            }

            var2.u_i_E = var3;
        }

        var1 = this.um_c_103();
        if (this.u_i_r + var0 > var1) {
            this.u_i_F = 2;
            UCls_c var4;
            byte var5;
            if (this.u_i_r - var0 > var1) {
                var4 = this;
                var5 = 2;
            } else {
                var4 = this;
                var5 = 1;
            }

            var4.u_i_E = var5;
        }
    }

    final void um_f_138(int var0) throws Exception {
        if (this.u_i_G > 0) {
            this.u_i_G -= var0;
            if (this.u_i_G <= 0) {
                this.u_z_g = false;
                if (this.u_i_a_c != 0) {
                    this.u_i_m_c = 0;
                }
            }
        }
    }
}
