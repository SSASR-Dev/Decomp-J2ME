import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class UCls_a {
    static int[] u_ai_a = new int[]{0, 2, 1, 3};
    int u_i_a;
    static int[] u_ai_b;
    static int[] u_ai_c = new int[4];
    static byte[] u_ab_a = new byte[40960];
    int u_i_b;
    byte[] u_ab_b;
    byte[] u_ab_c;
    byte[] u_ab_d;
    byte[] u_ab_e;
    byte[] u_ab_f;
    int[] u_ai_d;
    byte[] u_ab_g;
    short[] u_as_a;
    byte[] u_ab_h;
    byte[] u_ab_i;
    byte[] u_ab_j;
    byte[] u_ab_k;
    short[] u_as_b;
    byte[] u_ab_l;
    int[] u_ai_e;
    int[] u_ai_f;
    int[] u_ai_g;
    int[] u_ai_h;
    int[] u_ai_i;
    int[][] u_aai_a;
    int u_i_c;
    int u_i_d;
    boolean u_z_a;
    short u_s_a;
    int u_i_e;
    int u_i_f;
    byte[] u_ab_m;
    short[] u_as_c;
    Image[][] u_aaimage_a;
    static boolean u_z_b;
    static int u_i_g;
    static int u_i_h;
    static int u_i_i;
    static int[] u_ai_j = new int[400];
    static int[] u_ai_k = new int[400];
    static byte[] u_ab_n = new byte[400];
    short[] u_as_d;
    short[] u_as_e;
    static int u_i_j = -1;
    static int u_i_k = -1;
    static int u_i_l = -1;
    static byte[] u_ab_o;
    static int u_i_m;
    static int u_i_n;
    protected static final byte[] u_ab_p = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    protected static final byte[] u_ab_q = new byte[]{73, 72, 68, 82};
    protected static final byte[] u_ab_r = new byte[]{80, 76, 84, 69};
    protected static final byte[] u_ab_s = new byte[]{116, 82, 78, 83};
    protected static final byte[] u_ab_t = new byte[]{73, 68, 65, 84};
    protected static final byte[] u_ab_u = new byte[]{8, 3, 0, 0, 0};
    protected static final byte[] u_ab_v = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    public static int[] u_ai_l = null;

    final void um_a_72(byte[] bytes, int var1) {
        try {
            var1++;
            var1++;
            boolean var2 = false;
            this.u_i_a = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
            this.u_i_b = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8);
            if (this.u_i_b > 0) {
                if ((this.u_i_a & 2) != 0) {
                    this.u_ab_b = new byte[this.u_i_b];
                    this.u_ab_c = new byte[this.u_i_b];
                }

                this.u_ab_d = new byte[this.u_i_b];
                this.u_ab_e = new byte[this.u_i_b];

                for (int var3 = 0; var3 < this.u_i_b; var3++) {
                    boolean var4 = false;
                    boolean var5 = false;
                    if ((bytes[var1] & 255) == 0) {
                        var5 = true;
                    } else {
                        if (this.u_ab_f == null) {
                            this.u_ab_f = new byte[this.u_i_b];
                            this.u_ai_d = new int[this.u_i_b];
                        }

                        if ((bytes[var1] & 255) == 254) {
                            this.u_ab_f[var3] = 2;
                            var4 = true;
                        }
                    }

                    var1++;
                    if (var4) {
                        this.u_ai_d[var3] = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
                    }

                    if ((this.u_i_a & 2) != 0 && var5) {
                        this.u_ab_b[var3] = bytes[var1++];
                        this.u_ab_c[var3] = bytes[var1++];
                    }

                    this.u_ab_d[var3] = bytes[var1++];
                    if (this.u_ab_d[var3] == -1) {
                        var1 += 6;
                    } else {
                        this.u_ab_e[var3] = bytes[var1++];
                    }
                }
            }

            int var6;
            if ((var6 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_j = new byte[var6 << 2];
                System.arraycopy(bytes, var1, this.u_ab_j, 0, this.u_ab_j.length);
                var1 += this.u_ab_j.length;
            }

            int var7;
            if ((var7 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_g = new byte[var7];
                this.u_as_a = new short[var7];

                for (int var8 = 0; var8 < var7; var8++) {
                    this.u_ab_g[var8] = bytes[var1++];
                    int var9 = ++var1;
                    var1++;
                    this.u_as_a[var8] = (short)((bytes[var9] & 255) + ((bytes[var1++] & 255) << 8));
                }

                if ((this.u_i_a & 4096) == 0) {
                    var1 += var7 << 2;
                }
            }

            int var10;
            if ((var10 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_l = new byte[var10 * 5];
                System.arraycopy(bytes, var1, this.u_ab_l, 0, this.u_ab_l.length);
                var1 += this.u_ab_l.length;
            }

            int var11;
            if ((var11 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_k = new byte[var11];
                this.u_as_b = new short[var11];

                for (int var12 = 0; var12 < var11; var12++) {
                    this.u_ab_k[var12] = bytes[var1++];
                    int var13 = ++var1;
                    var1++;
                    this.u_as_b[var12] = (short)((bytes[var13] & 255) + ((bytes[var1++] & 255) << 8));
                }
            }

            if (this.u_i_b > 0) {
                if ((this.u_i_a & 16777216) != 0) {
                    short var14 = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    this.u_i_c = bytes[var1++] & 255;
                    int var15;
                    if ((var15 = bytes[var1++] & 255) == 0) {
                        var15 = 256;
                    }

                    this.u_aai_a = new int[16][];

                    for (int var16 = 0; var16 < this.u_i_c; var16++) {
                        this.u_aai_a[var16] = new int[var15];
                        if (var14 == 17476) {
                            for (int var17 = 0; var17 < var15; var17++) {
                                int var18;
                                if (((var18 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) & 61440) != 61440) {
                                    this.u_z_a = true;
                                }

                                this.u_aai_a[var16][var17] = (var18 & 61440) << 16
                                    | (var18 & 61440) << 12
                                    | (var18 & 3840) << 12
                                    | (var18 & 3840) << 8
                                    | (var18 & 240) << 8
                                    | (var18 & 240) << 4
                                    | (var18 & 15) << 4
                                    | var18 & 15;
                            }
                        }
                    }

                    this.u_s_a = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    if (this.u_s_a == 25840) {
                        int var19 = var15 - 1;
                        this.u_i_e = 1;
                        UCls_a var20 = this;
                        int var21 = 0;

                        while (true) {
                            var20.u_i_f = var21;
                            if (var19 == 0) {
                                this.u_i_e--;
                                break;
                            }

                            var19 >>= 1;
                            this.u_i_e <<= 1;
                            var20 = this;
                            var21 = this.u_i_f + 1;
                        }
                    }

                    if (this.u_i_b > 0) {
                        this.u_as_c = new short[this.u_i_b];
                        int var22 = 0;
                        int var23 = var1;
                        int var24 = 0;

                        while (var24 < this.u_i_b) {
                            int var25 = (bytes[var23] & 255) + ((bytes[var23 + 1] & 255) << 8);
                            var23 += 2;
                            this.u_as_c[var24++] = (short)var22;
                            var23 += var25;
                            var22 += var25;
                        }

                        while (var24 < this.u_i_b) {
                            this.u_as_c[var24++] = -1;
                        }

                        this.u_ab_m = new byte[var22];

                        for (int var26 = 0; var26 < this.u_i_b; var26++) {
                            int var27 = (bytes[var1] & 255) + ((bytes[var1 + 1] & 255) << 8);
                            var1 += 2;
                            if (this.u_as_c[var26] != -1) {
                                System.arraycopy(bytes, var1, this.u_ab_m, this.u_as_c[var26] & 65535, var27);
                            }

                            var1 += var27;
                        }

                        if ((this.u_i_a & 33554432) != 0) {
                            this.u_ai_e = new int[this.u_i_c];
                            this.u_ai_f = new int[this.u_i_c];
                            this.u_ai_g = new int[this.u_i_b];
                            this.u_ai_h = new int[this.u_i_b];
                            this.u_ai_i = new int[this.u_i_b];

                            for (int var28 = 0; var28 < this.u_i_c; var28++) {
                                this.u_ai_e[var28] = (bytes[var1++] & 255)
                                    + ((bytes[var1++] & 255) << 8)
                                    + ((bytes[var1++] & 255) << 16)
                                    + ((bytes[var1++] & 255) << 24);
                            }

                            for (int var29 = 0; var29 < this.u_i_c; var29++) {
                                this.u_ai_f[var29] = (bytes[var1++] & 255)
                                    + ((bytes[var1++] & 255) << 8)
                                    + ((bytes[var1++] & 255) << 16)
                                    + ((bytes[var1++] & 255) << 24);
                            }

                            for (int var30 = 0; var30 < this.u_i_b; var30++) {
                                this.u_ai_g[var30] = (bytes[var1++] & 255)
                                    + ((bytes[var1++] & 255) << 8)
                                    + ((bytes[var1++] & 255) << 16)
                                    + ((bytes[var1++] & 255) << 24);
                            }

                            for (int var31 = 0; var31 < this.u_i_b; var31++) {
                                this.u_ai_h[var31] = (bytes[var1++] & 255)
                                    + ((bytes[var1++] & 255) << 8)
                                    + ((bytes[var1++] & 255) << 16)
                                    + ((bytes[var1++] & 255) << 24);
                            }

                            for (int var32 = 0; var32 < this.u_i_b; var32++) {
                                this.u_ai_i[var32] = (bytes[var1++] & 255)
                                    + ((bytes[var1++] & 255) << 8)
                                    + ((bytes[var1++] & 255) << 16)
                                    + ((bytes[var1++] & 255) << 24);
                            }
                        }
                    }
                }

                if ((this.u_i_a & 536870912) != 0) {
                    int var33 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8);
                    int var34 = var1;
                    this.u_ab_m = new byte[var33];
                    System.arraycopy(bytes, var1, this.u_ab_m, 0, var33);
                    var1 += var33;
                    this.u_i_c = bytes[var1++] & 255;
                    int var35;
                    if ((var35 = bytes[var1++] & 255) == 0) {
                        var35 = 256;
                    }

                    int var36 = var35 * 3 + 4 + var35 + 4;
                    byte[] bytes2 = new byte[this.u_i_c * var36];
                    System.arraycopy(bytes, var1, bytes2, 0, this.u_i_c * var36);
                    this.u_aaimage_a = new Image[this.u_i_c][];

                    for (int var38 = 0; var38 < this.u_i_c; var38++) {
                        int var39 = var35 * 3 + 4;
                        int var40 = var35 + 4;
                        System.arraycopy(bytes2, var38 * (var39 + var40), bytes, 41 + var34, var39);
                        System.arraycopy(bytes2, var38 * (var39 + var40) + var39, bytes, 41 + var39 + 8 + var34, var40);
                        this.u_aaimage_a[var38] = new Image[1];
                        System.arraycopy(bytes, var34, u_ab_a, 0, var33);
                        this.u_aaimage_a[var38][0] = Image.createImage(u_ab_a, 0, var33);
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    final void um_a_33(int var0, int var1, int var2, int var3) {
        if ((this.u_i_a & 536870912) == 0) {
            if (this.u_i_b != 0) {
                if (var2 == -1) {
                    var2 = this.u_i_b - 1;
                }

                if (this.u_aaimage_a == null) {
                    this.u_aaimage_a = new Image[this.u_i_c][];
                }

                if (this.u_aaimage_a[var0] == null) {
                    this.u_aaimage_a[var0] = new Image[this.u_i_b];
                }

                if (var3 >= 0) {
                    for (int var4 = var1; var4 <= var2; var4++) {
                        this.u_aaimage_a[var0][var4] = this.u_aaimage_a[var3][var4];
                    }
                } else {
                    int var5 = this.u_i_d;
                    this.u_i_d = var0;

                    for (int var6 = var1; var6 <= var2; var6++) {
                        if (this.u_ab_f == null || this.u_ab_f[var6] == 0) {
                            int var7 = this.u_ab_d[var6] & 255;
                            int var8 = this.u_ab_e[var6] & 255;
                            if (var7 > 0 && var8 > 0) {
                                byte[] bytes = null;
                                if (!u_z_b) {
                                    bytes = this.um_a_25(var6);
                                }

                                this.u_aaimage_a[var0][var6] = Image.createImage(
                                    this.um_a_81(this.u_aai_a[var0], u_z_b, var0, bytes, var7, var8, false, var6), 0, u_i_m
                                );
                            }
                        }
                    }

                    this.u_i_d = var5;
                }
            }
        }
    }

    final void um_a_17() {
        this.u_aai_a = (int[][])null;
        this.u_ab_m = null;
        this.u_as_c = null;
        this.u_ai_e = null;
        this.u_ai_g = null;
        this.u_ai_i = null;
        this.u_ai_h = null;
        this.u_ai_f = null;
        u_ab_o = null;
    }

    final int um_a_20(int var0) {
        return this.u_ab_k[var0] & 0xFF;
    }

    final int um_b_84(int var0) {
        return this.u_ab_d[var0] & 0xFF;
    }

    final int um_c_105(int var0) {
        return this.u_ab_e[var0] & 0xFF;
    }

    final int um_d_118(int var0) {
        int[] ints = u_ai_c;
        this.um_a_79(ints, var0, 0, 0, 0);
        return ints[2] - ints[0];
    }

    final int um_e_129(int var0) {
        this.um_a_79(u_ai_c, var0, 0, 0, 0);
        return u_ai_c[3] - u_ai_c[1];
    }

    private int um_a_26(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        return this.u_ab_j[var2 + 1];
    }

    private int um_b_87(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        return this.u_ab_j[var2 + 2];
    }

    private int um_c_108(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        int var3 = this.u_ab_j[var2] & 255;
        return this.u_ab_d[var3] & 0xFF;
    }

    private int um_d_121(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        int var3 = this.u_ab_j[var2] & 255;
        return this.u_ab_e[var3] & 0xFF;
    }

    private void um_a_80(int[] ints, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (this.u_as_b[var1] + var2) * 5;
        int var7 = this.u_ab_l[var6] & 255;
        var3 += this.u_ab_l[var6 + 2];
        var4 += this.u_ab_l[var6 + 3];
        this.um_a_79(ints, var7, var3, var4, var5 ^ this.u_ab_l[var6 + 4] & 15);
    }

    final void um_a_79(int[] ints, int var1, int var2, int var3, int var4) {
        if (this.u_ab_h == null) {
            this.u_ab_h = new byte[this.u_ab_g.length << 2];
            this.u_ab_i = new byte[this.u_ab_g.length];

            for (int var5 = 0; var5 < this.u_ab_i.length; var5++) {
                this.u_ab_i[var5] = 0;
            }
        }

        int[] ints2;
        byte var7;
        int var8;
        if (this.u_ab_i[var1] == 0) {
            int var9;
            if ((var9 = this.u_ab_g[var1] & 255) == 0) {
                ints2 = ints;
                var7 = 0;
                var8 = ints[1] = ints[2] = ints[3] = 0;
            } else {
                this.um_b_102(ints, var1, 0, 0, 0);
                int var10 = ints[0];
                int var11 = ints[1];
                int var12 = ints[2] - ints[0];
                int var13 = ints[3] - ints[1];

                for (int var14 = 1; var14 < var9; var14++) {
                    this.um_b_102(ints, var1, var14, 0, 0);
                    if (ints[0] < var10) {
                        var12 += var10 - ints[0];
                        var10 = ints[0];
                    }

                    if (ints[1] < var11) {
                        var13 += var11 - ints[1];
                        var11 = ints[1];
                    }

                    if (ints[2] > var10 + var12) {
                        var12 = ints[2] - var10;
                    }

                    if (ints[3] > var11 + var13) {
                        var13 = ints[3] - var11;
                    }
                }

                ints[0] = var10;
                ints[1] = var11;
                ints[2] = ints[0] + var12;
                ints2 = ints;
                var7 = 3;
                var8 = ints[1] + var13;
            }

            ints2[var7] = var8;
            this.u_ab_h[(var1 << 2) + 0] = (byte)ints[0];
            this.u_ab_h[(var1 << 2) + 1] = (byte)ints[1];
            this.u_ab_h[(var1 << 2) + 2] = (byte)ints[2];
            this.u_ab_h[(var1 << 2) + 3] = (byte)ints[3];
            this.u_ab_i[var1] = 1;
            ints[0] += var2;
            ints[1] += var3;
            ints[2] += var2;
            ints2 = ints;
            var7 = 3;
            var8 = ints[3];
        } else {
            ints[0] = this.u_ab_h[(var1 << 2) + 0] + var2;
            ints[1] = this.u_ab_h[(var1 << 2) + 1] + var3;
            ints[2] = this.u_ab_h[(var1 << 2) + 2] + var2;
            ints2 = ints;
            var7 = 3;
            var8 = this.u_ab_h[(var1 << 2) + 3];
        }

        ints2[var7] = var8 + var3;
    }

    private void um_b_102(int[] ints, int var1, int var2, int var3, int var4) {
        ints[0] = this.um_a_26(var1, var2) + var3;
        ints[1] = this.um_b_87(var1, var2) + var4;
        int var5 = this.um_c_108(var1, var2);
        int var6 = this.um_d_121(var1, var2);
        ints[2] = ints[0] + var5;
        ints[3] = ints[1] + var6;
    }

    final void um_a_64(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (this.u_as_b[var1] + var2) * 5;
        int var7 = this.u_ab_l[var6] & 255;
        var3 = (var5 & 1) != 0 ? var3 - this.u_ab_l[var6 + 2] : var3 + this.u_ab_l[var6 + 2];
        var4 = (var5 & 2) != 0 ? var4 - this.u_ab_l[var6 + 3] : var4 + this.u_ab_l[var6 + 3];
        this.um_b_96(g, var7, var3, var4, var5 ^ this.u_ab_l[var6 + 4] & 15);
    }

    final void um_a_63(Graphics g, int var1, int var2, int var3, int var4) {
        this.um_b_96(g, var1, var2, var3, var4);
    }

    final void um_b_96(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_g[var1] & 255;

        for (int var6 = 0; var6 < var5; var6++) {
            this.um_b_97(g, var1, var6, var2, var3, var4);
        }
    }

    private void um_b_97(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int var6 = this.u_as_a[var1] + var2 << 2;
        int var7 = this.u_ab_j[var6 + 3] & 255;
        int var8 = this.u_ab_j[var6] & 255;
        var3 = (var5 & 1) != 0 ? var3 - ((this.u_ab_d[var8] & 255) + this.u_ab_j[var6 + 1]) : var3 + this.u_ab_j[var6 + 1];
        var4 = (var5 & 2) != 0 ? var4 - ((this.u_ab_e[var8] & 255) + this.u_ab_j[var6 + 2]) : var4 + this.u_ab_j[var6 + 2];
        this.um_c_113(g, var8, var3, var4, var5 ^ var7 & 15);
    }

    private void um_c_113(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_d[var1] & 255;
        int var6 = this.u_ab_e[var1] & 255;
        if (var5 != 255) {
            Image image;
            label42: {
                image = null;
                Image[] images;
                int var9;
                if ((this.u_i_a & 536870912) != 0) {
                    images = this.u_aaimage_a[this.u_i_d];
                    var9 = 0;
                } else {
                    if (this.u_aaimage_a == null || this.u_aaimage_a[this.u_i_d] == null) {
                        break label42;
                    }

                    images = this.u_aaimage_a[this.u_i_d];
                    var9 = var1;
                }

                image = images[var9];
            }

            if (image == null) {
                if (this.u_ab_f != null && this.u_ab_f[var1] == 2) {
                    g.setColor(this.u_ai_d[var1]);
                    g.fillRect(var2, var3, var5, var6);
                    return;
                }

                int[] ints;
                if ((ints = this.um_a_29(var1, 0)) == null) {
                    return;
                }

                if (var4 == 0) {
                    g.drawRGB(ints, 0, var5, var2, var3, var5, var6, this.u_z_a);
                    return;
                }

                image = Image.createRGBImage(ints, var5, var6, this.u_z_a);
            }

            byte var11 = 0;
            byte var12 = 0;
            if ((this.u_i_a & 2) != 0) {
                var11 = this.u_ab_b[var1];
                var12 = this.u_ab_c[var1];
            }

            g.drawRegion(image, var11, var12, var5, var6, u_ai_a[var4], var2, var3, 0);
        }
    }

    private int[] um_a_29(int var0, int var1) {
        if (this.u_ab_m != null && this.u_as_c != null) {
            int var2 = this.u_ab_d[var0] & 255;
            int var3 = this.u_ab_e[var0] & 255;
            int[] ints = u_ai_b;
            int[] ints2;
            if ((ints2 = this.u_aai_a[this.u_i_d]) == null) {
                return null;
            }

            byte[] bytes = this.u_ab_m;
            int var7 = this.u_as_c[var0] & '\uffff';
            int var8 = var1;
            int var9 = var1 + var2 * var3;
            if (this.u_s_a != 10225) {
                if (this.u_s_a == 5632) {
                    while (var8 < var9) {
                        ints[var8++] = ints2[bytes[var7] >> 4 & 15];
                        ints[var8++] = ints2[bytes[var7] & 15];
                        var7++;
                    }
                } else if (this.u_s_a == 1024) {
                    while (var8 < var9) {
                        ints[var8++] = ints2[bytes[var7] >> 6 & 3];
                        ints[var8++] = ints2[bytes[var7] >> 4 & 3];
                        ints[var8++] = ints2[bytes[var7] >> 2 & 3];
                        ints[var8++] = ints2[bytes[var7] & 3];
                        var7++;
                    }
                }
            } else {
                while (var8 < var9) {
                    int var10;
                    if ((var10 = bytes[var7++] & 255) > 127) {
                        int var11 = bytes[var7++] & 255;
                        int var12 = ints2[var11];
                        var10 -= 128;

                        while (var10-- > 0) {
                            ints[var8++] = var12;
                        }
                    } else {
                        ints[var8++] = ints2[var10];
                    }
                }
            }

            return ints;
        } else {
            return null;
        }
    }

    final void um_a_51(String text) {
        this.um_a_56(text, -1, -1);
    }

    final void um_a_56(String text, int var1, int var2) {
        this.um_a_58(text, var1, var2, -1);
    }

    final String um_a_58(String text, int var1, int var2, int var3) {
        StringBuffer buffer = new StringBuffer(text);
        u_i_g = 0;
        u_i_h = 0;
        int var5 = 0;
        int[] ints = new int[4];
        if (var1 < 0) {
            var1 = 0;
        }

        if (var2 < 0) {
            var2 = text.length();
        }

        int var7 = 0;
        int var8 = var1;
        int var9 = var1;
        int var10 = 0;
        boolean var11 = false;

        for (int var12 = var1; var12 < var2; var12++) {
            int var13;
            if ((var13 = text.charAt(var12) & '\uffff') == 176) {
                var13 = 186;
            }

            if (var13 != 165) {
                if (var13 > 32) {
                    if (var13 >= 97 && var13 <= 122) {
                        var13 -= 32;
                    }

                    if (var13 == 169) {
                        var13 = 145;
                    } else if (var13 == 9671) {
                        var13 = 146;
                    } else if (var13 == 9651) {
                        var13 = 147;
                    } else if (var13 == 8211) {
                        var13 = 25;
                    } else if (var13 == 205) {
                        var13 = 163;
                    } else {
                        if (var13 >= 1072 && var13 <= 1103 || var13 == 1105) {
                            var13 -= 32;
                        }

                        if (var13 > this.u_as_d.length) {
                            var13 = 63;
                        }

                        var13 = this.u_as_d[var13] & 255;
                    }

                    if (var7 >= u_ai_j.length) {
                        System.err.println("java.lang.ArrayIndexOutOfBoundsException: " + u_ai_j.length);
                        System.err.println(text);
                        break;
                    }

                    u_ai_j[var7] = var5;
                    u_ai_k[var7] = u_i_h;
                    u_ab_n[var7] = (byte)var13;
                    var7++;
                    if (text.charAt(var12) == '\\') {
                        u_ab_n[var7 - 1] = -1;
                        var12++;
                        u_ab_n[var7] = (byte)(text.charAt(var12) - '0');
                        var7++;
                    } else {
                        int var14;
                        int var15;
                        if (u_i_l != -1) {
                            var14 = var5;
                            var15 = u_i_l;
                        } else {
                            this.um_a_80(ints, 0, var13, 0, 0, 0);
                            var14 = var5;
                            var15 = ints[2] - ints[0];
                        }

                        if ((var5 = var14 + var15 + this.u_as_e[0]) > var3 && (text.charAt(var9) & '\uffff') == 32) {
                            var11 = true;
                        }
                    }
                } else if (var13 != 32 && !var11) {
                    if (var13 == 10) {
                        if (var5 > u_i_g) {
                            u_i_g = var5;
                        }

                        var5 = 0;
                        u_i_h = u_i_h + this.u_as_e[1] + this.u_as_e[2];
                    }
                } else if (var3 <= 0) {
                    var5 += this.u_as_e[3];
                } else {
                    if (var5 + 1 < var3 && !var11) {
                        var5 += this.u_as_e[3];
                        var8 = var9;
                        var9 = var12;
                    } else {
                        int var16;
                        int var17;
                        if (var9 > var8) {
                            buffer.setCharAt(var9, '\n');
                            var8 = var9;
                            var9 = var12;
                            var16 = var10;
                            var17 = var5 - var16;
                        } else {
                            var9 = var12;
                            buffer.setCharAt(var9, '\n');
                            var8 = var9;
                            var16 = var5;
                            var17 = 0;
                        }

                        var5 = var17;
                        if (var16 > u_i_g) {
                            u_i_g = var16;
                        }

                        u_i_h = u_i_h + this.u_as_e[1] + this.u_as_e[2];
                        var11 = false;
                    }

                    var10 = var5;
                }
            }
        }

        if (var3 > 0 && var5 > var3 && var9 > var8) {
            buffer.setCharAt(var9, '\n');
            int var18 = var10;
            var5 -= var18;
            if (var18 > u_i_g) {
                u_i_g = var18;
            }

            u_i_h = u_i_h + this.u_as_e[1] + this.u_as_e[2];
        }

        if (var5 > u_i_g) {
            u_i_g = var5;
        }

        if (u_i_g > 0) {
            u_i_g = u_i_g - this.u_as_e[0];
        }

        u_i_h = u_i_h + this.u_as_e[2];
        u_i_i = var7;
        return buffer.toString();
    }

    final void um_a_66(Graphics g, String text, int var2, int var3, int var4) {
        this.um_b_98(g, text, var2, var3, var4);
    }

    final void um_b_98(Graphics g, String text, int var2, int var3, int var4) {
        label42: {
            this.um_a_56(text, 0, text.length());
            int var5;
            int var6;
            if ((var4 & 8) != 0) {
                var5 = var2;
                var6 = u_i_g;
            } else {
                if ((var4 & 1) == 0) {
                    break label42;
                }

                var5 = var2;
                var6 = u_i_g >> 1;
            }

            var2 = var5 - var6;
        }

        label36: {
            int var7;
            int var8;
            if ((var4 & 32) != 0) {
                var7 = var3;
                var8 = u_i_h;
            } else {
                if ((var4 & 2) == 0) {
                    break label36;
                }

                var7 = var3;
                var8 = u_i_h >> 1;
            }

            var3 = var7 - var8;
        }

        for (int var9 = 0; var9 < u_i_i; var9++) {
            if ((u_ab_n[var9] & 255) == 255) {
                this.u_i_d = u_ab_n[++var9];
                if (this.u_i_d == 2) {
                    this.u_i_d = 1;
                } else if (this.u_i_d == 3) {
                    this.u_i_d = 1;
                }
            } else {
                this.um_a_64(g, 0, u_ab_n[var9] & 255, var2 + u_ai_j[var9], var3 + u_ai_k[var9], 0);
            }
        }
    }

    final void um_c_114(Graphics g, String text, int var2, int var3, int var4) {
        int var5 = 0;
        int var6 = text.length();
        int[] ints = new int[100];

        for (int var8 = 0; var8 < var6; var8++) {
            if (text.charAt(var8) == '\n') {
                ints[var5++] = var8;
            }
        }

        short var9;
        int var10;
        int var11;
        short var12;
        label40: {
            ints[var5++] = var6;
            var12 = this.u_as_e[2];
            var9 = this.u_as_e[1];
            var10 = g.getClipY();
            var11 = g.getClipHeight();
            int var13 = var12 * var5 + var9 * (var5 - 1);
            int var14;
            int var15;
            if ((var4 & 32) != 0) {
                var15 = var3;
                var14 = var13;
            } else {
                if ((var4 & 2) == 0) {
                    break label40;
                }

                var15 = var3;
                var14 = var13 >> 1;
            }

            var3 = var15 - var14;
        }

        var4 = 16 | var4 & 13;

        for (int var16 = 0; var16 < var5; var16++) {
            if (var10 <= var3 + var16 * (var12 + var9) + var12 && var3 + var16 * (var12 + var9) <= var10 + var11) {
                u_i_j = var16 > 0 ? ints[var16 - 1] + 1 : 0;
                u_i_k = ints[var16];
                this.um_b_98(g, text.substring(u_i_j, u_i_k), var2, var3 + var16 * (var12 + var9), var4);
            }
        }

        u_i_j = -1;
        u_i_k = -1;
    }

    private static void um_a_70(byte[] bytes) {
        System.arraycopy(bytes, 0, u_ab_o, u_i_m, bytes.length);
        u_i_m += bytes.length;
    }

    private static void um_a_23(int var0) {
        u_ab_o[u_i_m++] = (byte)(var0 >> 24 & 0xFF);
        u_ab_o[u_i_m++] = (byte)(var0 >> 16 & 0xFF);
        u_ab_o[u_i_m++] = (byte)(var0 >> 8 & 0xFF);
        u_ab_o[u_i_m++] = (byte)(var0 & 0xFF);
    }

    private static void um_b_100(byte[] bytes, int var1) {
        um_a_23(var1);
        u_i_n = u_i_m;
        um_a_70(bytes);
    }

    private static int um_a_75(byte[] bytes, int var1, int var2, int var3) {
        int var4 = var3;
        int var5 = -1;

        while (true) {
            var3 = var4 ^ var5;
            if (var2-- == 0) {
                return ~var3;
            }

            var4 = u_ai_l[(var3 ^ bytes[var1++]) & 0xFF];
            var5 = var3 >>> 8;
        }
    }

    private static boolean um_a_18() {
        if (u_ai_l != null) {
            return false;
        }

        u_ai_l = new int[256];

        for (int var0 = 0; var0 < 256; var0++) {
            int var1 = var0;

            for (int var2 = 8; var2 > 0; var2--) {
                var1 = (var1 & 1) == 1 ? var1 >>> 1 ^ -306674912 : var1 >>> 1;
            }

            u_ai_l[var0] = var1;
        }

        return true;
    }

    private static long um_a_47(long var0, byte[] bytes, int var2, int var3) {
        long var4 = var0 & 65535L;
        long var5 = var0 >> 16 & 65535L;

        while (true) {
            long var6 = var5;
            if (var3-- <= 0) {
                return var6 << 16 | var4;
            }

            var4 += bytes[var2++] & 0xFF;
            var6 += var4;
            var4 %= 65521L;
            var5 = var6 % 65521L;
        }
    }

    public final byte[] um_a_81(int[] ints, boolean var1, int var2, byte[] bytes, int var4, int var5, boolean var6, int var7) {
        long var8 = 0L;
        if (u_ab_o == null) {
            u_ab_o = new byte[40960];
        }

        um_a_18();
        int var9 = u_i_m;
        u_i_m = 0;
        if (var1) {
            u_i_m = 33;
        } else {
            um_a_70(u_ab_p);
            um_b_100(u_ab_q, 13);
            um_a_23(var4);
            um_a_23(var5);
            um_a_70(u_ab_u);
            um_a_23(!var6 && this.u_ai_g != null ? this.u_ai_g[var7] : um_a_75(u_ab_o, u_i_n, u_i_m - u_i_n, 0));
        }

        um_b_100(u_ab_r, ints.length * 3);

        for (int var10 = 0; var10 < ints.length; var10++) {
            int var11 = ints[var10];
            u_ab_o[u_i_m++] = (byte)((var11 & 0xFF0000) >>> 16);
            u_ab_o[u_i_m++] = (byte)((var11 & 0xFF00) >>> 8);
            u_ab_o[u_i_m++] = (byte)(var11 & 0xFF);
        }

        um_a_23(this.u_ai_e != null && var2 >= 0 ? this.u_ai_e[var2] : um_a_75(u_ab_o, u_i_n, u_i_m - u_i_n, 0));
        if (var1) {
            u_i_m = var9;
        } else {
            um_b_100(u_ab_s, ints.length);

            for (int var12 = 0; var12 < ints.length; var12++) {
                u_ab_o[u_i_m++] = (byte)((ints[var12] & 0xFF000000) >> 24);
            }

            um_a_23(this.u_ai_f != null && var2 >= 0 ? this.u_ai_f[var2] : um_a_75(u_ab_o, u_i_n, u_i_m - u_i_n, 0));
            int var13 = var4 * var5 + var5;
            um_b_100(u_ab_t, var13 + 11);
            u_ab_o[u_i_m++] = 120;
            u_ab_o[u_i_m++] = -100;
            u_ab_o[u_i_m++] = 1;
            u_ab_o[u_i_m++] = (byte)var13;
            u_ab_o[u_i_m++] = (byte)(var13 >>> 8);
            u_ab_o[u_i_m++] = (byte)(~var13);
            u_ab_o[u_i_m++] = (byte)(~var13 >>> 8);
            int var14 = u_i_m;

            for (int var15 = 0; var15 < var5; var15++) {
                u_ab_o[u_i_m++] = 0;
                System.arraycopy(bytes, var15 * var4, u_ab_o, u_i_m, var4);
                u_i_m += var4;
            }

            um_a_23((int)(!var6 && this.u_ai_h != null ? this.u_ai_h[var7] : um_a_47(1L, u_ab_o, var14, var13)));
            um_a_23(!var6 && this.u_ai_i != null ? this.u_ai_i[var7] : um_a_75(u_ab_o, u_i_n, u_i_m - u_i_n, 0));
            um_a_70(u_ab_v);
        }

        Thread.yield();
        return u_ab_o;
    }

    private byte[] um_a_25(int var0) {
        if (u_ab_a == null) {
            u_ab_a = new byte[40960];
        }

        if (this.u_ab_m != null && this.u_as_c != null) {
            int var1 = this.u_ab_d[var0] & 255;
            int var2 = this.u_ab_e[var0] & 255;
            byte[] bytes = u_ab_a;
            byte[] bytes2 = this.u_ab_m;
            int var5 = this.u_as_c[var0] & '\uffff';
            int var6 = 0;
            int var7 = var1 * var2;
            if (this.u_s_a != 10225) {
                if (this.u_s_a == 5632) {
                    while (var6 < var7) {
                        bytes[var6++] = (byte)(bytes2[var5] >> 4 & 15);
                        bytes[var6++] = (byte)(bytes2[var5] & 15);
                        var5++;
                    }
                } else if (this.u_s_a == 1024) {
                    while (var6 < var7) {
                        bytes[var6++] = (byte)(bytes2[var5] >> 6 & 3);
                        bytes[var6++] = (byte)(bytes2[var5] >> 4 & 3);
                        bytes[var6++] = (byte)(bytes2[var5] >> 2 & 3);
                        bytes[var6++] = (byte)(bytes2[var5] & 3);
                        var5++;
                    }
                }
            } else {
                while (var6 < var7) {
                    int var8;
                    if ((var8 = (byte)(bytes2[var5++] & 0xFF)) < 0) {
                        byte var9 = (byte)(bytes2[var5++] & 0xFF);
                        var8 = (byte)(var8 + 128);

                        while (var8-- > 0) {
                            bytes[var6++] = var9;
                        }
                    } else {
                        bytes[var6++] = (byte)(var8);
                    }
                }
            }

            return bytes;
        } else {
            return null;
        }
    }

    final void um_a_76(byte[] bytes, int var1, int var2, int var3, int var4, int var5) {
        int var6 = this.u_ab_g[var3] & 255;

        for (int var7 = 0; var7 < var6; var7++) {
            this.um_a_77(bytes, var1, var2, var3, var7, var4, var5);
        }
    }

    private void um_a_77(byte[] bytes, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = this.u_as_a[var3] + var4 << 2;
        int var8 = this.u_ab_j[var7 + 3] & 255;
        int var9 = this.u_ab_j[var7] & 255;
        var5 += this.u_ab_j[var7 + 1];
        var6 += this.u_ab_j[var7 + 2];
        this.um_a_25(var9);
        this.um_a_78(bytes, var1, u_ab_a, this.u_ab_d[var9], this.u_ab_e[var9], var5, var6, var8);
    }

    private void um_a_78(byte[] bytes, int var1, byte[] bytes2, int var3, int var4, int var5, int var6, int var7) {
        if ((var7 & 1) != 0) {
            um_a_74(bytes2, var3, var4);
        }

        if ((var7 & 2) != 0) {
            um_b_101(bytes2, var3, var4);
        }

        int var8 = var6;
        int var9 = var5;
        int var10 = 0;
        int var11 = 0;
        int var12 = var6 + var4;
        int var13 = var5 + var3;

        while (var8 < var12) {
            while (var9 < var13) {
                try {
                    int var14 = var10 * var3;
                    if (bytes2[var14 + var11] != 0) {
                        int var15 = var8 * var1;
                        bytes[var15 + var9] = bytes2[var14 + var11];
                    }
                } catch (Exception e) {
                }

                var9++;
                var11++;
            }

            var8++;
            var10++;
            var9 = var5;
            var11 = 0;
        }
    }

    private static void um_a_74(byte[] bytes, int var1, int var2) {
        int var3 = var1 * var2;
        int var4 = 0;
        int var5 = 0;
        int var6 = var1 / 2;

        while (var5 < var3) {
            while (var4 < var6) {
                byte var7 = bytes[var5 + var4];
                bytes[var5 + var4] = bytes[var5 + var1 - 1 - var4];
                bytes[var5 + var1 - 1 - var4] = var7;
                var4++;
            }

            var5 += var1;
            var4 = 0;
        }
    }

    private static void um_b_101(byte[] bytes, int var1, int var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = var2 / 2;

        while (var4 < var1) {
            while (var3 < var5) {
                int var6 = var3 * var1;
                byte var7 = bytes[var6 + var4];
                bytes[var6 + var4] = bytes[(var2 - var3 - 1) * var1 + var4];
                bytes[(var2 - var3 - 1) * var1 + var4] = var7;
                var3++;
            }

            var4++;
            var3 = 0;
        }
    }

    static void um_a_65(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        if (Math.max(Math.max(var2, var4), var6) - Math.min(Math.min(var2, var4), var6)
            < Math.max(Math.max(var1, var3), var5) - Math.min(Math.min(var1, var3), var5)) {
            if (var6 < var4) {
                int var7 = var3;
                var3 = var5;
                var5 = var7;
                var7 = var4;
                var4 = var6;
                var6 = var7;
            }

            if (var4 < var2) {
                int var8 = var1;
                var1 = var3;
                var3 = var8;
                var8 = var2;
                var2 = var4;
                var4 = var8;
            }

            if (var6 < var4) {
                int var9 = var3;
                var3 = var5;
                var5 = var9;
                var9 = var4;
                var4 = var6;
                var6 = var9;
            }

            int var10 = var2;
            int var11 = var4 - var2;
            int var12 = var6 - var4;
            int var13 = var6 - var2;
            int var14 = var3 - var1;
            int var15 = var5 - var3;
            int var16 = var5 - var1;

            while (var10 <= var4) {
                int var17 = var10 - var2;
                int var18;
                int var19;
                if (var11 == 0) {
                    var18 = var1;
                    var19 = var14;
                } else {
                    var18 = var1;
                    var19 = var17 * var14 / var11;
                }

                int var20 = var18 + var19;
                if (var13 == 0) {
                    var18 = var1;
                    var19 = var16;
                } else {
                    var18 = var1;
                    var19 = var17 * var16 / var13;
                }

                int var21 = var18 + var19;
                int var22 = Math.abs(var20 - var21) + 1;
                int var23 = Math.min(var20, var21);
                g.fillRect(var23, var10, var22, 1);
                var10++;
            }

            for (int var24 = var6; var24 > var4; var24--) {
                int var25 = var24 - var6;
                int var26 = var5 + var25 * var15 / var12;
                int var27 = var5 + var25 * var16 / var13;
                int var28 = Math.abs(var26 - var27) + 1;
                int var29 = Math.min(var26, var27);
                g.fillRect(var29, var24, var28, 1);
            }
        } else {
            if (var5 < var3) {
                int var30 = var3;
                var3 = var5;
                var5 = var30;
                var30 = var4;
                var4 = var6;
                var6 = var30;
            }

            if (var3 < var1) {
                int var31 = var1;
                var1 = var3;
                var3 = var31;
                var31 = var2;
                var2 = var4;
                var4 = var31;
            }

            if (var5 < var3) {
                int var32 = var3;
                var3 = var5;
                var5 = var32;
                var32 = var4;
                var4 = var6;
                var6 = var32;
            }

            int var33 = var1;
            int var34 = var4 - var2;
            int var35 = var6 - var4;
            int var36 = var6 - var2;
            int var37 = var3 - var1;
            int var38 = var5 - var3;
            int var39 = var5 - var1;

            while (var33 <= var3) {
                int var40 = var33 - var1;
                int var41;
                int var42;
                if (var37 == 0) {
                    var41 = var2;
                    var42 = var34;
                } else {
                    var41 = var2;
                    var42 = var40 * var34 / var37;
                }

                int var43 = var41 + var42;
                if (var39 == 0) {
                    var41 = var2;
                    var42 = var34;
                } else {
                    var41 = var2;
                    var42 = var40 * var36 / var39;
                }

                int var44 = var41 + var42;
                int var45 = Math.abs(var43 - var44) + 1;
                int var46 = Math.min(var43, var44);
                g.fillRect(var33, var46, 1, var45);
                var33++;
            }

            for (int var47 = var5; var47 > var3; var47--) {
                int var48 = var47 - var5;
                int var49 = var6 + var48 * var35 / var38;
                int var50 = var6 + var48 * var36 / var39;
                int var51 = Math.abs(var49 - var50) + 1;
                int var52 = Math.min(var49, var50);
                g.fillRect(var47, var52, 1, var51);
            }
        }
    }

    static {
        byte[] bytes = new byte[]{73, 69, 78, 68};
        bytes = new byte[]{8, 6, 0, 0, 0};
        bytes = new byte[]{0, 0, 0, 1, 116, 82, 78, 83, 0, 64, -26, -40, 102};
        bytes = new byte[]{0, 0, 0, 1, 116, 82, 78, 83, -1, 64, -26, -40, 102};
    }
}
