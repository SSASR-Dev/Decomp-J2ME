import com.nokia.mid.ui.DirectUtils;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class UCls_a {
    static int[] u_ai_a = new int[]{0, 8192, 16384, 24576, 270, 8282, 16474, 90};
    private int u_i_g;
    static short[] u_as_a;
    private static int[] u_ai_b = new int[4];
    static byte[] u_ab_a = new byte[40960];
    private int u_i_h;
    private byte[] u_ab_e;
    private byte[] u_ab_f;
    private byte[] u_ab_g;
    private byte[] u_ab_h;
    private byte[] u_ab_i;
    private int[] u_ai_c;
    byte[] u_ab_b;
    short[] u_as_b;
    private byte[] u_ab_j;
    private byte[] u_ab_k;
    byte[] u_ab_c;
    private byte[] u_ab_l;
    private short[] u_as_e;
    private byte[] u_ab_m;
    private int[] u_ai_d;
    private int[] u_ai_e;
    private int[] u_ai_f;
    private int[] u_ai_g;
    private int[] u_ai_h;
    int[][] u_aai_a;
    int u_i_a;
    int u_i_b;
    private short u_s_a;
    private int u_i_i;
    private int u_i_j;
    byte[] u_ab_d;
    private short[] u_as_f;
    Image[][] u_aaimage_a;
    static int u_i_c;
    static int u_i_d;
    private static int u_i_k;
    private static int[] u_ai_i = new int[400];
    private static int[] u_ai_j = new int[400];
    private static byte[] u_ab_n = new byte[400];
    short[] u_as_c;
    short[] u_as_d;
    private static int u_i_l = -1;
    private static int u_i_m = -1;
    static int u_i_e = -1;
    private static byte[] u_ab_o;
    static int u_i_f;
    private static int u_i_n;
    private static byte[] u_ab_p = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static byte[] u_ab_q = new byte[]{73, 72, 68, 82};
    private static byte[] u_ab_r = new byte[]{80, 76, 84, 69};
    private static byte[] u_ab_s = new byte[]{116, 82, 78, 83};
    private static byte[] u_ab_t = new byte[]{73, 68, 65, 84};
    private static byte[] u_ab_u = new byte[]{8, 3, 0, 0, 0};
    private static byte[] u_ab_v = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private static int[] u_ai_k = null;

    final void um_a_63(byte[] var0, int var1) {
        try {
            var1++;
            var1++;
            var1++;
            int var2 = var0[2] & 255;
            var1++;
            var2 += (var0[3] & 255) << 8;
            var1++;
            var2 += (var0[4] & 255) << 16;
            var1++;
            this.u_i_g = var2 + ((var0[5] & 255) << 24);
            var1++;
            var2 = var0[6] & 255;
            var1++;
            this.u_i_h = var2 + ((var0[7] & 255) << 8);
            if (this.u_i_h > 0) {
                if ((this.u_i_g & 2) != 0) {
                    this.u_ab_e = new byte[this.u_i_h];
                    this.u_ab_f = new byte[this.u_i_h];
                }

                this.u_ab_g = new byte[this.u_i_h];
                this.u_ab_h = new byte[this.u_i_h];

                for (int var3 = 0; var3 < this.u_i_h; var3++) {
                    boolean var4 = false;
                    boolean var5 = false;
                    if ((var0[var1] & 255) == 0) {
                        var5 = true;
                    } else {
                        if (this.u_ab_i == null) {
                            this.u_ab_i = new byte[this.u_i_h];
                            this.u_ai_c = new int[this.u_i_h];
                        }

                        if ((var0[var1] & 255) == 254) {
                            this.u_ab_i[var3] = 2;
                            var4 = true;
                        }
                    }

                    var1++;
                    if (var4) {
                        this.u_ai_c[var3] = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8) + ((var0[var1++] & 255) << 16) + ((var0[var1++] & 255) << 24);
                    }

                    if ((this.u_i_g & 2) != 0 && var5) {
                        this.u_ab_e[var3] = var0[var1++];
                        this.u_ab_f[var3] = var0[var1++];
                    }

                    this.u_ab_g[var3] = var0[var1++];
                    if (this.u_ab_g[var3] == -1) {
                        var1 += 6;
                    } else {
                        this.u_ab_h[var3] = var0[var1++];
                    }
                }
            }

            int var6;
            if ((var6 = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8)) > 0) {
                this.u_ab_c = new byte[var6 << 2];
                System.arraycopy(var0, var1, this.u_ab_c, 0, this.u_ab_c.length);
                var1 += this.u_ab_c.length;
            }

            int var7;
            if ((var7 = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8)) > 0) {
                this.u_ab_b = new byte[var7];
                this.u_as_b = new short[var7];

                for (int var8 = 0; var8 < var7; var8++) {
                    this.u_ab_b[var8] = var0[var1++];
                    int var9 = ++var1;
                    var1++;
                    this.u_as_b[var8] = (short)((var0[var9] & 255) + ((var0[var1++] & 255) << 8));
                }

                if ((this.u_i_g & 4096) == 0) {
                    var1 += var7 << 2;
                }
            }

            int var10;
            if ((var10 = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8)) > 0) {
                this.u_ab_m = new byte[var10 * 5];
                System.arraycopy(var0, var1, this.u_ab_m, 0, this.u_ab_m.length);
                var1 += this.u_ab_m.length;
            }

            if ((var6 = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8)) > 0) {
                this.u_ab_l = new byte[var6];
                this.u_as_e = new short[var6];

                for (int var11 = 0; var11 < var6; var11++) {
                    this.u_ab_l[var11] = var0[var1++];
                    int var12 = ++var1;
                    var1++;
                    this.u_as_e[var11] = (short)((var0[var12] & 255) + ((var0[var1++] & 255) << 8));
                }
            }

            if (this.u_i_h > 0) {
                if ((this.u_i_g & 16777216) != 0) {
                    short var13 = (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
                    this.u_i_a = var0[var1++] & 255;
                    if ((var6 = var0[var1++] & 255) == 0) {
                        var6 = 256;
                    }

                    this.u_aai_a = new int[16][];

                    for (int var14 = 0; var14 < this.u_i_a; var14++) {
                        this.u_aai_a[var14] = new int[var6];
                        if (var13 == 17476) {
                            for (int var15 = 0; var15 < var6; var15++) {
                                int var16 = var0[var1++] & 255;
                                int var17 = 0;
                                var17 = var16 + ((var0[var1++] & 255) << 8);
                                this.u_aai_a[var14][var15] = (var17 & 61440) << 16
                                    | (var17 & 61440) << 12
                                    | (var17 & 3840) << 12
                                    | (var17 & 3840) << 8
                                    | (var17 & 240) << 8
                                    | (var17 & 240) << 4
                                    | (var17 & 15) << 4
                                    | var17 & 15;
                            }
                        }
                    }

                    this.u_s_a = (short)((var0[var1++] & 255) + ((var0[var1++] & 255) << 8));
                    if (this.u_s_a == 25840) {
                        var10 = var6 - 1;
                        this.u_i_i = 1;

                        for (this.u_i_j = 0; var10 != 0; this.u_i_j++) {
                            var10 >>= 1;
                            this.u_i_i <<= 1;
                        }

                        this.u_i_i--;
                    }

                    if (this.u_i_h > 0) {
                        this.u_as_f = new short[this.u_i_h];
                        var10 = 0;
                        int var18 = var1;
                        int var19 = 0;

                        while (var19 < this.u_i_h) {
                            int var20 = (var0[var18] & 255) + ((var0[var18 + 1] & 255) << 8);
                            var18 += 2;
                            this.u_as_f[var19++] = (short)var10;
                            var18 += var20;
                            var10 += var20;
                        }

                        while (var19 < this.u_i_h) {
                            this.u_as_f[var19++] = -1;
                        }

                        this.u_ab_d = new byte[var10];

                        for (int var21 = 0; var21 < this.u_i_h; var21++) {
                            int var22 = (var0[var1] & 255) + ((var0[var1 + 1] & 255) << 8);
                            var1 += 2;
                            if (this.u_as_f[var21] != -1) {
                                System.arraycopy(var0, var1, this.u_ab_d, this.u_as_f[var21] & 65535, var22);
                            }

                            var1 += var22;
                        }

                        if ((this.u_i_g & 33554432) != 0) {
                            this.u_ai_d = new int[this.u_i_a];
                            this.u_ai_e = new int[this.u_i_a];
                            this.u_ai_f = new int[this.u_i_h];
                            this.u_ai_g = new int[this.u_i_h];
                            this.u_ai_h = new int[this.u_i_h];

                            for (int var23 = 0; var23 < this.u_i_a; var23++) {
                                this.u_ai_d[var23] = (var0[var1++] & 255)
                                    + ((var0[var1++] & 255) << 8)
                                    + ((var0[var1++] & 255) << 16)
                                    + ((var0[var1++] & 255) << 24);
                            }

                            for (int var24 = 0; var24 < this.u_i_a; var24++) {
                                this.u_ai_e[var24] = (var0[var1++] & 255)
                                    + ((var0[var1++] & 255) << 8)
                                    + ((var0[var1++] & 255) << 16)
                                    + ((var0[var1++] & 255) << 24);
                            }

                            for (int var25 = 0; var25 < this.u_i_h; var25++) {
                                this.u_ai_f[var25] = (var0[var1++] & 255)
                                    + ((var0[var1++] & 255) << 8)
                                    + ((var0[var1++] & 255) << 16)
                                    + ((var0[var1++] & 255) << 24);
                            }

                            for (int var26 = 0; var26 < this.u_i_h; var26++) {
                                this.u_ai_g[var26] = (var0[var1++] & 255)
                                    + ((var0[var1++] & 255) << 8)
                                    + ((var0[var1++] & 255) << 16)
                                    + ((var0[var1++] & 255) << 24);
                            }

                            for (int var27 = 0; var27 < this.u_i_h; var27++) {
                                this.u_ai_h[var27] = (var0[var1++] & 255)
                                    + ((var0[var1++] & 255) << 8)
                                    + ((var0[var1++] & 255) << 16)
                                    + ((var0[var1++] & 255) << 24);
                            }
                        }
                    }
                }

                if ((this.u_i_g & 536870912) != 0) {
                    var7 = (var0[var1++] & 255) + ((var0[var1++] & 255) << 8);
                    var6 = var1;
                    this.u_ab_d = new byte[var7];
                    System.arraycopy(var0, var1, this.u_ab_d, 0, var7);
                    var1 += var7;
                    this.u_i_a = var0[var1++] & 255;
                    if ((var10 = var0[var1++] & 255) == 0) {
                        var10 = 256;
                    }

                    int var28 = var10 * 3 + 4 + var10 + 4;
                    byte[] var29 = new byte[this.u_i_a * var28];
                    System.arraycopy(var0, var1, var29, 0, this.u_i_a * var28);
                    this.u_aaimage_a = new Image[this.u_i_a][];

                    for (int var30 = 0; var30 < this.u_i_a; var30++) {
                        var28 = var10 * 3 + 4;
                        var1 = var10 + 4;
                        System.arraycopy(var29, var30 * (var28 + var1), var0, var6 + 41, var28);
                        System.arraycopy(var29, var30 * (var28 + var1) + var28, var0, var28 + 41 + 8 + var6, var1);
                        this.u_aaimage_a[var30] = new Image[1];
                        System.arraycopy(var0, var6, u_ab_a, 0, var7);
                        this.u_aaimage_a[var30][0] = Image.createImage(u_ab_a, 0, var7);
                    }
                }
            }
        } catch (Exception var31) {
        }
    }

    final void um_a_17(int var0, int var1, int var2, int var3) {
        if ((this.u_i_g & 536870912) == 0) {
            if (this.u_i_h != 0) {
                var2 = this.u_i_h - 1;
                if (this.u_aaimage_a == null) {
                    this.u_aaimage_a = new Image[this.u_i_a][];
                }

                if (this.u_aaimage_a[var0] == null) {
                    this.u_aaimage_a[var0] = new Image[this.u_i_h];
                }

                var1 = this.u_i_b;
                this.u_i_b = var0;

                for (int var4 = 0; var4 <= var2; var4++) {
                    if (this.u_ab_i == null || this.u_ab_i[var4] == 0) {
                        int var5 = this.u_ab_g[var4] & 255;
                        int var6 = this.u_ab_h[var4] & 255;
                        if (var5 > 0 && var6 > 0) {
                            byte[] var7 = null;
                            var7 = this.um_a_11(var4);
                            this.u_aaimage_a[var0][var4] = Image.createImage(
                                this.um_a_69(this.u_aai_a[var0], false, var0, var7, var5, var6, false, var4), 0, u_i_f
                            );
                        }
                    }
                }

                this.u_i_b = var1;
            }
        }
    }

    final void um_a_2() {
        this.u_aai_a = null;
        this.u_ab_d = null;
        this.u_as_f = null;
        this.u_ai_d = null;
        this.u_ai_f = null;
        this.u_ai_h = null;
        this.u_ai_g = null;
        this.u_ai_e = null;
        u_ab_o = null;
    }

    final int um_a_1() {
        return this.u_ab_l[0] & 0xFF;
    }

    final int um_b_70() {
        return this.u_ab_g[1] & 0xFF;
    }

    final int um_c_88() {
        return this.u_ab_h[1] & 0xFF;
    }

    final int um_a_5(int var0) {
        int[] var1 = u_ai_b;
        this.um_a_68(var1, 0, 0, 0, 0);
        return var1[2] - var1[0];
    }

    final int um_b_73(int var0) {
        this.um_a_68(u_ai_b, var0, 0, 0, 0);
        return u_ai_b[3] - u_ai_b[1];
    }

    final void um_a_68(int[] var0, int var1, int var2, int var3, int var4) {
        if (this.u_ab_j == null) {
            this.u_ab_j = new byte[this.u_ab_b.length << 2];
            this.u_ab_k = new byte[this.u_ab_b.length];

            for (int var5 = 0; var5 < this.u_ab_k.length; var5++) {
                this.u_ab_k[var5] = 0;
            }
        }

        if (this.u_ab_k[var1] != 0) {
            var0[0] = this.u_ab_j[var1 << 2] + var2;
            var0[1] = this.u_ab_j[(var1 << 2) + 1] + var3;
            var0[2] = this.u_ab_j[(var1 << 2) + 2] + var2;
            var0[3] = this.u_ab_j[(var1 << 2) + 3] + var3;
        } else {
            if ((var4 = this.u_ab_b[var1] & 255) == 0) {
                var0[0] = var0[1] = var0[2] = var0[3] = 0;
            } else {
                this.um_b_87(var0, var1, 0, 0, 0);
                int var6 = var0[0];
                int var7 = var0[1];
                int var8 = var0[2] - var0[0];
                int var9 = var0[3] - var0[1];

                for (int var10 = 1; var10 < var4; var10++) {
                    this.um_b_87(var0, var1, var10, 0, 0);
                    if (var0[0] < var6) {
                        var8 += var6 - var0[0];
                        var6 = var0[0];
                    }

                    if (var0[1] < var7) {
                        var9 += var7 - var0[1];
                        var7 = var0[1];
                    }

                    if (var0[2] > var6 + var8) {
                        var8 = var0[2] - var6;
                    }

                    if (var0[3] > var7 + var9) {
                        var9 = var0[3] - var7;
                    }
                }

                var0[0] = var6;
                var0[1] = var7;
                var0[2] = var0[0] + var8;
                var0[3] = var0[1] + var9;
            }

            this.u_ab_j[var1 << 2] = (byte)var0[0];
            this.u_ab_j[(var1 << 2) + 1] = (byte)var0[1];
            this.u_ab_j[(var1 << 2) + 2] = (byte)var0[2];
            this.u_ab_j[(var1 << 2) + 3] = (byte)var0[3];
            this.u_ab_k[var1] = 1;
            var0[0] += var2;
            var0[1] += var3;
            var0[2] += var2;
            var0[3] += var3;
        }
    }

    private void um_b_87(int[] var0, int var1, int var2, int var3, int var4) {
        int var5 = var2;
        int var6 = var1;
        UCls_a var7 = this;
        var6 = this.u_as_b[var6] + var5 << 2;
        var0[0] = var7.u_ab_c[var6 + 1];
        var5 = var2;
        var6 = var1;
        UCls_a var8 = this;
        var6 = this.u_as_b[var6] + var5 << 2;
        var0[1] = var8.u_ab_c[var6 + 2];
        var5 = var2;
        var6 = var1;
        UCls_a var9 = this;
        var6 = this.u_as_b[var6] + var5 << 2;
        var6 = var9.u_ab_c[var6] & 255;
        var3 = var9.u_ab_g[var6] & 255;
        var5 = var2;
        var6 = var1;
        UCls_a var10 = this;
        var6 = this.u_as_b[var6] + var5 << 2;
        var6 = var10.u_ab_c[var6] & 255;
        int var11 = var10.u_ab_h[var6] & 255;
        var0[2] = var0[0] + var3;
        var0[3] = var0[1] + var11;
    }

    final void um_a_49(Graphics var0, int var1, int var2, int var3, int var4) {
        var1 = (this.u_as_e[var1] + var2) * 5;
        var2 = this.u_ab_m[var1] & 255;
        var3 += this.u_ab_m[var1 + 2];
        var4 += this.u_ab_m[var1 + 3];
        this.um_b_83(var0, var2, var3, var4, 0 ^ this.u_ab_m[var1 + 4] & 15);
    }

    final void um_a_48(Graphics var0, int var1, int var2, int var3) {
        this.um_b_83(var0, var1, var2, var3, 0);
    }

    final void um_b_83(Graphics var0, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_b[var1] & 255;

        for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var4;
            int var8 = var3;
            int var9 = var2;
            int var10 = var6;
            int var11 = var1;
            Graphics var12 = var0;
            UCls_a var13 = this;
            var11 = this.u_as_b[var11] + var10 << 2;
            var10 = var13.u_ab_c[var11 + 3] & 255;
            int var14 = var13.u_ab_c[var11] & 255;
            if ((var7 & 1) != 0) {
                var9 -= (var13.u_ab_g[var14] & 255) + var13.u_ab_c[var11 + 1];
            } else {
                var9 += var13.u_ab_c[var11 + 1];
            }

            if ((var7 & 2) != 0) {
                var8 -= (var13.u_ab_h[var14] & 255) + var13.u_ab_c[var11 + 2];
            } else {
                var8 += var13.u_ab_c[var11 + 2];
            }

            int var15 = var7 ^ var10 & 15;
            int var16 = var8;
            var10 = var9;
            var11 = var14;
            var12 = var12;
            UCls_a var17 = var13;
            var7 = var13.u_ab_g[var11] & 255;
            var14 = var17.u_ab_h[var11] & 255;
            if (var7 != 255) {
                int var18 = var12.getClipX();
                int var19 = var12.getClipY();
                int var20 = var12.getClipWidth();
                int var21 = var12.getClipHeight();
                if (var10 + var7 >= var18 && var16 + var14 >= var19 && var10 < var18 + var20 && var16 < var19 + var21) {
                    Image var22 = null;
                    if ((var17.u_i_g & 536870912) != 0) {
                        var22 = var17.u_aaimage_a[var17.u_i_b][0];
                    } else if (var17.u_aaimage_a != null && var17.u_aaimage_a[var17.u_i_b] != null) {
                        var22 = var17.u_aaimage_a[var17.u_i_b][var11];
                    }

                    if (var22 == null) {
                        if (var17.u_ab_i != null && var17.u_ab_i[var11] == 2) {
                            var12.setColor(var17.u_ai_c[var11]);
                            var12.fillRect(var10, var16, var7, var14);
                        } else {
                            boolean var23 = false;
                            var11 = var11;
                            var13 = var17;
                            short[] var24;
                            if (var17.u_ab_d != null && var13.u_as_f != null) {
                                var18 = var13.u_ab_g[var11] & 255;
                                var19 = var13.u_ab_h[var11] & 255;
                                short[] var25 = u_as_a;
                                int[] var26;
                                if ((var26 = var13.u_aai_a[var13.u_i_b]) == null) {
                                    var24 = null;
                                } else {
                                    byte[] var27 = var13.u_ab_d;
                                    var11 = var13.u_as_f[var11] & '\uffff';
                                    int var28 = 0;
                                    var18 = 0 + var18 * var19;
                                    if (var13.u_s_a != 10225) {
                                        if (var13.u_s_a == 5632) {
                                            while (var28 < var18) {
                                                var25[var28++] = um_a_8(var26[var27[var11] >> 4 & 15]);
                                                var25[var28++] = um_a_8(var26[var27[var11] & 15]);
                                                var11++;
                                            }
                                        } else if (var13.u_s_a == 1024) {
                                            while (var28 < var18) {
                                                var25[var28++] = um_a_8(var26[var27[var11] >> 6 & 3]);
                                                var25[var28++] = um_a_8(var26[var27[var11] >> 4 & 3]);
                                                var25[var28++] = um_a_8(var26[var27[var11] >> 2 & 3]);
                                                var25[var28++] = um_a_8(var26[var27[var11] & 3]);
                                                var11++;
                                            }
                                        }
                                    } else {
                                        while (var28 < var18) {
                                            int var29;
                                            if ((var29 = var27[var11++] & 255) > 127) {
                                                var19 = var27[var11++] & 255;
                                                short var30 = um_a_8(var26[var19]);
                                                int var31 = var29 - 128;

                                                while (var31-- > 0) {
                                                    var25[var28++] = var30;
                                                }
                                            } else {
                                                var25[var28++] = um_a_8(var26[var29]);
                                            }
                                        }
                                    }

                                    var24 = var25;
                                }
                            } else {
                                var24 = null;
                            }

                            short[] var32 = var24;
                            if (var24 != null) {
                                DirectUtils.getDirectGraphics(var12).drawPixels(var32, true, 0, var7, var10, var16, var7, var14, u_ai_a[var15 & 7], 4444);
                            }
                        }
                    } else {
                        var19 = 0;
                        var20 = 0;
                        var21 = 0;
                        int var33 = 0;
                        int var34 = 0;
                        int var35 = 0;
                        if ((var17.u_i_g & 2) != 0) {
                            var34 = var17.u_ab_e[var11];
                            var35 = var17.u_ab_f[var11];
                            var11 = var22.getWidth();
                            var19 = var22.getHeight();
                            if ((var15 & 1) != 0) {
                                var34 = var11 - var34 - var7;
                            }

                            if ((var15 & 2) != 0) {
                                var35 = var19 - var35 - var14;
                            }

                            var19 = var12.getClipX();
                            var20 = var12.getClipY();
                            var21 = var12.getClipWidth();
                            var33 = var12.getClipHeight();
                            var12.clipRect(var10, var16, var7, var14);
                            var10 -= var34;
                            var16 -= var35;
                        }

                        DirectUtils.getDirectGraphics(var12).drawImage(var22, var10, var16, 0, u_ai_a[var15 & 15]);
                        if ((var17.u_i_g & 2) != 0) {
                            var12.setClip(var19, var20, var21, var33);
                        }
                    }
                }
            }
        }
    }

    final void um_a_9(int var0) {
        this.u_i_b = var0;
    }

    final void um_b_74(int var0) {
        this.u_i_b = var0;
    }

    final void um_a_35(String var0) {
        this.um_a_39(var0, -1, -1);
    }

    final void um_a_39(String var0, int var1, int var2) {
        this.um_a_41(var0, var1, var2, -1);
    }

    final String um_a_41(String var0, int var1, int var2, int var3) {
        StringBuffer var4 = new StringBuffer(var0);
        u_i_c = 0;
        u_i_d = 0;
        int var5 = 0;
        int[] var6 = new int[4];
        if (var1 < 0) {
            var1 = 0;
        }

        if (var2 < 0) {
            var2 = var0.length();
        }

        int var7 = 0;
        int var8 = var1;
        int var9 = var1;
        int var10 = 0;
        boolean var11 = false;

        for (int var12 = var1; var12 < var2; var12++) {
            if ((var1 = var0.charAt(var12) & '\uffff') == 176) {
                var1 = 186;
            }

            if (var1 != 165) {
                if (var1 > 32) {
                    if (var1 >= 97 && var1 <= 122) {
                        var1 -= 32;
                    }

                    if (var1 == 169) {
                        var1 = 145;
                    } else if (var1 == 9671) {
                        var1 = 146;
                    } else if (var1 == 9651) {
                        var1 = 147;
                    } else if (var1 == 8211) {
                        var1 = 25;
                    } else if (var1 == 205) {
                        var1 = 163;
                    } else {
                        if (var1 >= 1072 && var1 <= 1103 || var1 == 1105) {
                            var1 -= 32;
                        }

                        if (var1 > this.u_as_c.length) {
                            var1 = 63;
                        }

                        var1 = this.u_as_c[var1] & 255;
                    }

                    if (var7 >= u_ai_i.length) {
                        System.err.println("java.lang.ArrayIndexOutOfBoundsException: " + u_ai_i.length);
                        System.err.println(var0);
                        break;
                    }

                    u_ai_i[var7] = var5;
                    u_ai_j[var7] = u_i_d;
                    u_ab_n[var7] = (byte)var1;
                    var7++;
                    if (var0.charAt(var12) == '\\') {
                        u_ab_n[var7 - 1] = -1;
                        var12++;
                        u_ab_n[var7] = (byte)(var0.charAt(var12) - '0');
                        var7++;
                    } else {
                        if (u_i_e != -1) {
                            var5 += u_i_e + this.u_as_d[0];
                        } else {
                            int var13 = 0;
                            int var14 = var1;
                            int[] var15 = var6;
                            UCls_a var16 = this;
                            int var17 = (this.u_as_e[0] + var14) * 5;
                            int var18 = var16.u_ab_m[var17] & 255;
                            var14 = 0 + var16.u_ab_m[var17 + 2];
                            var13 = 0 + var16.u_ab_m[var17 + 3];
                            var16.um_a_68(var15, var18, var14, var13, 0 ^ var16.u_ab_m[var17 + 4] & 15);
                            var5 += var6[2] - var6[0] + this.u_as_d[0];
                        }

                        if (var5 > var3 && (var0.charAt(var9) & '\uffff') == 32) {
                            var11 = true;
                        }
                    }
                } else if (var1 != 32 && !var11) {
                    if (var1 == 10) {
                        if (var5 > u_i_c) {
                            u_i_c = var5;
                        }

                        var5 = 0;
                        u_i_d = u_i_d + this.u_as_d[1] + this.u_as_d[2];
                    }
                } else if (var3 <= 0) {
                    var5 += this.u_as_d[3];
                } else {
                    if (var5 + 1 < var3 && !var11) {
                        var5 += this.u_as_d[3];
                        var8 = var9;
                        var9 = var12;
                    } else {
                        if (var9 > var8) {
                            var4.setCharAt(var9, '\n');
                            var8 = var9;
                            var9 = var12;
                            var1 = var10;
                            var5 -= var1;
                        } else {
                            var9 = var12;
                            var4.setCharAt(var9, '\n');
                            var8 = var9;
                            var1 = var5;
                            var5 = 0;
                        }

                        if (var1 > u_i_c) {
                            u_i_c = var1;
                        }

                        u_i_d = u_i_d + this.u_as_d[1] + this.u_as_d[2];
                        var11 = false;
                    }

                    var10 = var5;
                }
            }
        }

        if (var3 > 0 && var5 > var3 && var9 > var8) {
            var4.setCharAt(var9, '\n');
            int var19 = var10;
            var5 -= var19;
            if (var19 > u_i_c) {
                u_i_c = var19;
            }

            u_i_d = u_i_d + this.u_as_d[1] + this.u_as_d[2];
        }

        if (var5 > u_i_c) {
            u_i_c = var5;
        }

        if (u_i_c > 0) {
            u_i_c = u_i_c - this.u_as_d[0];
        }

        u_i_d = u_i_d + this.u_as_d[2];
        u_i_k = var7;
        return var4.toString();
    }

    final void um_a_52(Graphics var0, String var1, int var2, int var3, int var4) {
        this.um_b_84(var0, var1, var2, var3, var4);
    }

    final void um_b_84(Graphics var0, String var1, int var2, int var3, int var4) {
        this.um_a_39(var1, 0, var1.length());
        if ((var4 & 8) != 0) {
            var2 -= u_i_c;
        } else if ((var4 & 1) != 0) {
            var2 -= u_i_c >> 1;
        }

        if ((var4 & 32) != 0) {
            var3 -= u_i_d;
        } else if ((var4 & 2) != 0) {
            var3 -= u_i_d >> 1;
        }

        for (int var5 = 0; var5 < u_i_k; var5++) {
            if ((u_ab_n[var5] & 255) == 255) {
                this.u_i_b = u_ab_n[++var5];
                if (this.u_i_b == 2) {
                    this.u_i_b = 1;
                } else if (this.u_i_b == 3) {
                    this.u_i_b = 1;
                }
            } else {
                this.um_a_49(var0, 0, u_ab_n[var5] & 255, var2 + u_ai_i[var5], var3 + u_ai_j[var5]);
            }
        }
    }

    final void um_c_97(Graphics var0, String var1, int var2, int var3, int var4) {
        var2 = 0;
        int var5 = var1.length();
        int[] var6 = new int[100];

        for (int var7 = 0; var7 < var5; var7++) {
            if (var1.charAt(var7) == '\n') {
                var6[var2++] = var7;
            }
        }

        var6[var2++] = var5;
        short var8 = this.u_as_d[2];
        short var9 = this.u_as_d[1];
        int var10 = var0.getClipY();
        int var11 = var0.getClipHeight();
        int var12 = var8 * var2 + var9 * (var2 - 1);
        if ((var4 & 32) != 0) {
            var3 -= var12;
        } else if ((var4 & 2) != 0) {
            var3 -= var12 >> 1;
        }

        var4 = 16 | var4 & 13;

        for (int var13 = 0; var13 < var2; var13++) {
            if (var10 <= var3 + var13 * (var8 + var9) + var8 && var3 + var13 * (var8 + var9) <= var10 + var11) {
                u_i_l = var13 > 0 ? var6[var13 - 1] + 1 : 0;
                u_i_m = var6[var13];
                this.um_b_84(var0, var1.substring(u_i_l, u_i_m), 64, var3 + var13 * (var8 + var9), var4);
            }
        }

        u_i_l = -1;
        u_i_m = -1;
    }

    private static void um_a_59(byte[] var0) {
        System.arraycopy(var0, 0, u_ab_o, u_i_f, var0.length);
        u_i_f += var0.length;
    }

    private static void um_c_90(int var0) {
        u_ab_o[u_i_f++] = (byte)(var0 >> 24);
        u_ab_o[u_i_f++] = (byte)(var0 >> 16);
        u_ab_o[u_i_f++] = (byte)(var0 >> 8);
        u_ab_o[u_i_f++] = (byte)var0;
    }

    private static void um_b_86(byte[] var0, int var1) {
        um_c_90(var1);
        u_i_n = u_i_f;
        um_a_59(var0);
    }

    private static int um_a_65(byte[] var0, int var1, int var2, int var3) {
        var3 = -1;

        while (var2-- != 0) {
            var3 = u_ai_k[(var3 ^ var0[var1++]) & 0xFF] ^ var3 >>> 8;
        }

        return ~var3;
    }

    public final byte[] um_a_69(int[] var0, boolean param1, int var2, byte[] var3, int var4, int var5, boolean var6, int var7) { int var1 = param1 ? 1 : 0;
        long var8 = 0L;
        if (u_ab_o == null) {
            u_ab_o = new byte[40960];
        }

        if (u_ai_k == null) {
            u_ai_k = new int[256];

            for (int var9 = 0; var9 < 256; var9++) {
                int var10 = var9;

                for (int var11 = 8; var11 > 0; var11--) {
                    if ((var10 & 1) == 1) {
                        var10 = var10 >>> 1 ^ -306674912;
                    } else {
                        var10 >>>= 1;
                    }
                }

                u_ai_k[var9] = var10;
            }
        }

        u_i_f = 0;
        um_a_59(u_ab_p);
        um_b_86(u_ab_q, 13);
        um_c_90(var4);
        um_c_90(var5);
        um_a_59(u_ab_u);
        if (!var6 && this.u_ai_f != null) {
            um_c_90(this.u_ai_f[var7]);
        } else {
            um_c_90(um_a_65(u_ab_o, u_i_n, u_i_f - u_i_n, 0));
        }

        um_b_86(u_ab_r, var0.length * 3);

        for (int var12 = 0; var12 < var0.length; var12++) {
            var1 = var0[var12];
            u_ab_o[u_i_f++] = (byte)(var1 >>> 16);
            u_ab_o[u_i_f++] = (byte)(var1 >>> 8);
            u_ab_o[u_i_f++] = (byte)var1;
        }

        if (this.u_ai_d != null && var2 >= 0) {
            um_c_90(this.u_ai_d[var2]);
        } else {
            um_c_90(um_a_65(u_ab_o, u_i_n, u_i_f - u_i_n, 0));
        }

        um_b_86(u_ab_s, var0.length);

        for (int var13 = 0; var13 < var0.length; var13++) {
            u_ab_o[u_i_f++] = (byte)(var0[var13] >> 24);
        }

        if (this.u_ai_e != null && var2 >= 0) {
            um_c_90(this.u_ai_e[var2]);
        } else {
            um_c_90(um_a_65(u_ab_o, u_i_n, u_i_f - u_i_n, 0));
        }

        var1 = var4 * var5 + var5;
        um_b_86(u_ab_t, var1 + 11);
        u_ab_o[u_i_f++] = 120;
        u_ab_o[u_i_f++] = -100;
        u_ab_o[u_i_f++] = 1;
        u_ab_o[u_i_f++] = (byte)var1;
        u_ab_o[u_i_f++] = (byte)(var1 >>> 8);
        u_ab_o[u_i_f++] = (byte)(~var1);
        u_ab_o[u_i_f++] = (byte)(~var1 >>> 8);
        var2 = u_i_f;

        for (int var14 = 0; var14 < var5; var14++) {
            u_ab_o[u_i_f++] = 0;
            System.arraycopy(var3, var14 * var4, u_ab_o, u_i_f, var4);
            u_i_f += var4;
        }

        if (!var6 && this.u_ai_g != null) {
            var8 = this.u_ai_g[var7];
        } else {
            int var15 = var2;
            byte[] var16 = u_ab_o;
            long var17 = 1L;
            long var18 = 0L;

            while (var1-- > 0) {
                var17 += var16[var15++] & 0xFF;
                var18 += var17;
                var17 %= 65521L;
                var18 %= 65521L;
            }

            var8 = var18 << 16 | var17;
        }

        um_c_90((int)var8);
        if (!var6 && this.u_ai_h != null) {
            um_c_90(this.u_ai_h[var7]);
        } else {
            um_c_90(um_a_65(u_ab_o, u_i_n, u_i_f - u_i_n, 0));
        }

        um_a_59(u_ab_v);
        Thread.yield();
        return u_ab_o;
    }

    private byte[] um_a_11(int var0) {
        if (u_ab_a == null) {
            u_ab_a = new byte[40960];
        }

        if (this.u_ab_d != null && this.u_as_f != null) {
            int var1 = this.u_ab_g[var0] & 255;
            int var2 = this.u_ab_h[var0] & 255;
            byte[] var3 = u_ab_a;
            byte[] var4 = this.u_ab_d;
            var0 = this.u_as_f[var0] & '\uffff';
            int var5 = 0;
            var1 *= var2;
            if (this.u_s_a != 10225) {
                if (this.u_s_a == 5632) {
                    while (var5 < var1) {
                        var3[var5++] = (byte)(var4[var0] >> 4 & 15);
                        var3[var5++] = (byte)(var4[var0] & 15);
                        var0++;
                    }
                } else if (this.u_s_a == 1024) {
                    while (var5 < var1) {
                        var3[var5++] = (byte)(var4[var0] >> 6 & 3);
                        var3[var5++] = (byte)(var4[var0] >> 4 & 3);
                        var3[var5++] = (byte)(var4[var0] >> 2 & 3);
                        var3[var5++] = (byte)(var4[var0] & 3);
                        var0++;
                    }
                }
            } else {
                while (var5 < var1) {
                    byte var6;
                    if ((var6 = (byte)var4[var0++]) < 0) {
                        byte var7 = (byte)var4[var0++];
                        int var8 = (byte)(var6 + 128);

                        while (var8-- > 0) {
                            var3[var5++] = var7;
                        }
                    } else {
                        var3[var5++] = var6;
                    }
                }
            }

            return var3;
        } else {
            return null;
        }
    }

    final void um_a_67(byte[] var0, int var1, int var2, int var3, int var4, int var5) {
        var2 = this.u_ab_b[var3] & 255;

        for (int var6 = 0; var6 < var2; var6++) {
            int var7 = var5;
            int var8 = var4;
            int var9 = var6;
            int var10 = var3;
            int var11 = 0;
            int var12 = var1;
            byte[] var13 = var0;
            UCls_a var14 = this;
            var10 = this.u_as_b[var10] + var9 << 2;
            var9 = var14.u_ab_c[var10 + 3] & 255;
            int var15 = var14.u_ab_c[var10] & 255;
            var8 += var14.u_ab_c[var10 + 1];
            var7 += var14.u_ab_c[var10 + 2];
            var14.um_a_11(var15);
            byte var16 = var14.u_ab_g[var15];
            byte var17 = var14.u_ab_h[var15];
            int var18 = var9;
            var15 = var7;
            var7 = var8;
            int var19 = var17;
            byte var20 = var16;
            byte[] var21 = u_ab_a;
            var12 = var12;
            var13 = var13;
            if ((var18 & 1) != 0) {
                int var22 = var19;
                byte var23 = var20;
                byte[] var24 = var21;
                var22 = var23 * var22;
                int var25 = 0;
                int var26 = 0;
                int var27 = var23 / 2;

                while (var26 < var22) {
                    while (var25 < var27) {
                        byte var28 = var24[var26 + var25];
                        var24[var26 + var25] = var24[var26 + var23 - 1 - var25];
                        var24[var26 + var23 - 1 - var25] = var28;
                        var25++;
                    }

                    var26 += var23;
                    var25 = 0;
                }
            }

            if ((var18 & 2) != 0) {
                byte var29 = (byte)var19;
                byte var30 = var20;
                byte[] var31 = var21;
                int var32 = 0;
                int var33 = 0;
                int var34 = var29 / 2;

                while (var33 < var30) {
                    while (var32 < var34) {
                        int var35 = var32 * var30;
                        byte var36 = var31[var35 + var33];
                        var31[var35 + var33] = var31[(var29 - var32 - 1) * var30 + var33];
                        var31[(var29 - var32 - 1) * var30 + var33] = var36;
                        var32++;
                    }

                    var33++;
                    var32 = 0;
                }
            }

            var11 = var15;
            var18 = var7;
            int var37 = 0;
            int var38 = 0;
            var19 = var15 + var19;
            var15 = var7 + var20;

            while (var11 < var19) {
                while (var18 < var15) {
                    try {
                        int var39 = var37 * var20;
                        if (var21[var39 + var38] != 0) {
                            int var40 = var11 * var12;
                            var13[var40 + var18] = var21[var39 + var38];
                        }
                    } catch (Exception var41) {
                    }

                    var18++;
                    var38++;
                }

                var11++;
                var37++;
                var18 = var7;
                var38 = 0;
            }
        }
    }

    private static short um_a_8(int var0) {
        return (short)((short)((short)(((var0 & -268435456) >> 16) + ((var0 & 15728640) >>> 12)) + ((var0 & 61440) >>> 8)) + ((var0 & 240) >>> 4));
    }

    static void um_a_50(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
                var3 = var10 - var2;
                int var17 = var11 == 0 ? var1 + var14 : var1 + var3 * var14 / var11;
                var3 = var13 == 0 ? var1 + var16 : var1 + var3 * var16 / var13;
                int var18 = Math.abs(var17 - var3) + 1;
                var3 = Math.min(var17, var3);
                var0.fillRect(var3, var10, var18, 1);
                var10++;
            }

            for (int var19 = var6; var19 > var4; var19--) {
                var3 = var19 - var6;
                int var20 = var5 + var3 * var15 / var12;
                var3 = var5 + var3 * var16 / var13;
                int var21 = Math.abs(var20 - var3) + 1;
                var3 = Math.min(var20, var3);
                var0.fillRect(var3, var19, var21, 1);
            }
        } else {
            if (var5 < var3) {
                int var22 = var3;
                var3 = var5;
                var5 = var22;
                var22 = var4;
                var4 = var6;
                var6 = var22;
            }

            if (var3 < var1) {
                int var23 = var1;
                var1 = var3;
                var3 = var23;
                var23 = var2;
                var2 = var4;
                var4 = var23;
            }

            if (var5 < var3) {
                int var24 = var3;
                var3 = var5;
                var5 = var24;
                var24 = var4;
                var4 = var6;
                var6 = var24;
            }

            int var25 = var1;
            int var26 = var4 - var2;
            int var27 = var6 - var4;
            int var28 = var6 - var2;
            int var29 = var3 - var1;
            int var30 = var5 - var3;
            int var31 = var5 - var1;

            while (var25 <= var3) {
                var4 = var25 - var1;
                int var32 = var29 == 0 ? var2 + var26 : var2 + var4 * var26 / var29;
                var4 = var31 == 0 ? var2 + var26 : var2 + var4 * var28 / var31;
                int var33 = Math.abs(var32 - var4) + 1;
                var4 = Math.min(var32, var4);
                var0.fillRect(var25, var4, 1, var33);
                var25++;
            }

            for (int var34 = var5; var34 > var3; var34--) {
                var4 = var34 - var5;
                int var35 = var6 + var4 * var27 / var30;
                var4 = var6 + var4 * var28 / var31;
                int var36 = Math.abs(var35 - var4) + 1;
                var4 = Math.min(var35, var4);
                var0.fillRect(var34, var4, 1, var36);
            }
        }
    }

    static {
        int[] var0 = new int[]{0, 2, 1, 3};
        byte[] var1 = new byte[]{73, 69, 78, 68};
        var1 = new byte[]{8, 6, 0, 0, 0};
        var1 = new byte[]{0, 0, 0, 1, 116, 82, 78, 83, 0, 64, -26, -40, 102};
        var1 = new byte[]{0, 0, 0, 1, 116, 82, 78, 83, -1, 64, -26, -40, 102};
    }
}
