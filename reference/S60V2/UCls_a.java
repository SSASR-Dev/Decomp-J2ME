import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class UCls_a {
    static int[] u_ai_a = new int[]{0, 2, 1, 3};
    static int[] u_ai_b;
    private int u_i_f;
    private byte[] u_ab_b;
    private byte[] u_ab_c;
    private byte[] u_ab_d;
    private byte[] u_ab_e;
    private int u_i_g;
    private int[] u_ai_d;
    private byte[] u_ab_f;
    private byte[] u_ab_g;
    private byte[] u_ab_h;
    private byte[] u_ab_i;
    private short[] u_as_c;
    private byte[] u_ab_j;
    private byte[] u_ab_k;
    private short[] u_as_d;
    private byte[] u_ab_l;
    private int[][] u_aai_a;
    int u_i_a;
    int u_i_b;
    private boolean u_z_a;
    private int u_i_h;
    private short u_s_a;
    byte[] u_ab_a;
    private short[] u_as_e;
    private Image[][] u_aaimage_a;
    static int[] u_ai_c = null;
    private int u_i_i = -1;
    private static int[] u_ai_e = new int[]{16777215, 4210752, 16289792};
    private static boolean u_z_b = false;
    static int u_i_c;
    private static int u_i_j;
    private static int u_i_k;
    private static int[] u_ai_f = new int[600];
    private static int[] u_ai_g = new int[600];
    private static byte[] u_ab_m = new byte[600];
    short[] u_as_a;
    short[] u_as_b;
    static int u_i_d = -1;
    static int u_i_e = -1;

    final void um_a_117(byte[] bytes, int var1, int var2, int var3) {
        try {
            System.gc();
            var1++;
            var1++;
            var1++;
            int var4 = bytes[2] & 255;
            var1++;
            var4 += (bytes[3] & 255) << 8;
            var1++;
            var4 += (bytes[4] & 255) << 16;
            var1++;
            this.u_i_h = var4 + ((bytes[5] & 255) << 24);
            var1++;
            var4 = bytes[6] & 255;
            var1++;
            this.u_i_f = var4 + ((bytes[7] & 255) << 8);
            if (var3 == -1) {
                var3 = this.u_i_f - 1;
            }

            if (this.u_i_f > 0) {
                if ((this.u_i_h & 2) != 0) {
                    this.u_ab_b = new byte[this.u_i_f];
                    this.u_ab_c = new byte[this.u_i_f];
                }

                this.u_ab_d = new byte[this.u_i_f];
                this.u_ab_e = new byte[this.u_i_f];
                this.u_ab_h = new byte[this.u_i_f];
                this.u_i_g = 0;

                for (int var5 = 0; var5 < this.u_i_f; var5++) {
                    if ((this.u_i_h & 2) != 0) {
                        this.u_ab_b[var5] = bytes[var1++];
                        this.u_ab_c[var5] = bytes[var1++];
                    }

                    if ((bytes[var1] & 255) != 254 && (bytes[var1] & 255) != 255) {
                        this.u_ab_h[var5] = 0;
                        this.u_ab_d[var5] = bytes[var1++];
                        if (this.u_ab_d[var5] == -1) {
                            var1 += 6;
                        } else {
                            this.u_ab_e[var5] = bytes[var1++];
                        }

                        this.u_i_g++;
                    } else {
                        this.u_ab_h[var5] = (byte)((bytes[var1] & 255) == 254 ? 2 : 1);
                        if (this.u_ai_d == null) {
                            int var6 = this.u_i_f - this.u_i_g;
                            this.u_ai_d = new int[var6];
                            this.u_ab_f = new byte[var6];
                            this.u_ab_g = new byte[var6];
                        }

                        int var7 = var5 - this.u_i_g;
                        int var8 = ++var1;
                        var1++;
                        this.u_ai_d[var7] = (bytes[var8] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 32);
                        this.u_ab_f[var7] = bytes[var1++];
                        this.u_ab_g[var7] = bytes[var1++];
                        this.u_ab_d[var5] = this.u_ab_f[var7];
                        this.u_ab_e[var5] = this.u_ab_g[var7];
                    }
                }

                if (var3 > this.u_i_g - 1) {
                    var3 = this.u_i_g - 1;
                }
            }

            int var9;
            if ((var9 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_j = new byte[var9 << 2];
                System.arraycopy(bytes, var1, this.u_ab_j, 0, this.u_ab_j.length);
                var1 += this.u_ab_j.length;
            }

            int var10;
            if ((var10 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_i = new byte[var10];
                this.u_as_c = new short[var10];

                for (int var11 = 0; var11 < var10; var11++) {
                    this.u_ab_i[var11] = bytes[var1++];
                    int var12 = ++var1;
                    var1++;
                    this.u_as_c[var11] = (short)((bytes[var12] & 255) + ((bytes[var1++] & 255) << 8));
                }

                if (u_ai_c == null) {
                    u_ai_c = new int[4];
                }

                var1 += var10 << 2;
            }

            if ((var9 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_l = new byte[var9 * 5];
                System.arraycopy(bytes, var1, this.u_ab_l, 0, this.u_ab_l.length);
                var1 += this.u_ab_l.length;
            }

            if ((var9 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_k = new byte[var9];
                this.u_as_d = new short[var9];

                for (int var13 = 0; var13 < var9; var13++) {
                    this.u_ab_k[var13] = bytes[var1++];
                    int var14 = ++var1;
                    var1++;
                    this.u_as_d[var13] = (short)((bytes[var14] & 255) + ((bytes[var1++] & 255) << 8));
                }
            }

            if (this.u_i_g <= 0) {
                System.gc();
            } else {
                var10 = this.u_i_g;
                if ((this.u_i_h & 16777216) != 0) {
                    short var15 = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    this.u_i_a = bytes[var1++] & 255;
                    int var16;
                    if ((var16 = bytes[var1++] & 255) == 0) {
                        var16 = 256;
                    }

                    this.u_aai_a = new int[16][];

                    for (int var17 = 0; var17 < this.u_i_a; var17++) {
                        this.u_aai_a[var17] = new int[var16];
                        if (var15 == 21781) {
                            for (int var18 = 0; var18 < var16; var18++) {
                                int var19 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8);
                                int var20 = -16777216;
                                if ((var19 & 32768) != 32768) {
                                    var20 = 0;
                                    this.u_z_a = true;
                                }

                                this.u_aai_a[var17][var18] = var20 | (var19 & 31744) << 9 | (var19 & 992) << 6 | (var19 & 31) << 3;
                            }
                        }
                    }

                    this.u_s_a = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    if (var10 > 0) {
                        this.u_as_e = new short[var10];
                        int var21 = 0;
                        int var22 = var1;

                        int var23;
                        for (var23 = 0; var23 < var2; this.u_as_e[var23++] = -1) {
                            int var24 = (bytes[var22] & 255) + ((bytes[var22 + 1] & 255) << 8);
                            var22 += 2;
                            var22 += var24;
                        }

                        while (var23 <= var3) {
                            int var25 = (bytes[var22] & 255) + ((bytes[var22 + 1] & 255) << 8);
                            var22 += 2;
                            this.u_as_e[var23++] = (short)var21;
                            var22 += var25;
                            var21 += var25;
                        }

                        while (var23 < var10) {
                            this.u_as_e[var23++] = -1;
                        }

                        this.u_ab_a = new byte[var21];

                        for (int var26 = 0; var26 < var10; var26++) {
                            int var27 = (bytes[var1] & 255) + ((bytes[var1 + 1] & 255) << 8);
                            var1 += 2;
                            if (this.u_as_e[var26] != -1) {
                                System.arraycopy(bytes, var1, this.u_ab_a, this.u_as_e[var26] & 65535, var27);
                            }

                            var1 += var27;
                        }
                    }

                    System.gc();
                }
            }
        } catch (Exception e) {
        }
    }

    final void um_a_51(int var0, int var1, int var2, int var3) {
        if (this.u_i_g != 0) {
            if (var2 == -1) {
                var2 = this.u_i_g - 1;
            }

            if (this.u_aaimage_a == null) {
                this.u_aaimage_a = new Image[this.u_i_a][];
            }

            if (this.u_aaimage_a[var0] == null) {
                this.u_aaimage_a[var0] = new Image[this.u_i_g];
            }

            var3 = this.u_i_b;
            this.u_i_b = var0;
            System.gc();

            for (int var4 = var1; var4 <= var2; var4++) {
                if (this.u_ab_d[var4] != -1) {
                    int var5 = this.u_ab_d[var4] & 255;
                    int var6 = this.u_ab_e[var4] & 255;
                    int[] ints;
                    if (var5 != 0 && var6 != 0 && (ints = this.um_a_46(var4, 0)) != null) {
                        boolean var8 = false;
                        int var9 = var5 * var6;

                        for (int var10 = 0; var10 < var9; var10++) {
                            if ((ints[var10] & 0xFF000000) != -16777216) {
                                var8 = true;
                                break;
                            }
                        }

                        this.u_aaimage_a[var0][var4] = Image.createRGBImage(ints, var5, var6, var8);
                    }
                }
            }

            System.gc();
            this.u_i_b = var3;
            System.gc();
        }
    }

    final void um_a_34() {
        this.u_aai_a = null;
        this.u_ab_a = null;
        this.u_as_e = null;
        System.gc();
    }

    final void um_b_126() {
        if (this.u_aaimage_a != null) {
            this.u_aaimage_a = null;
        }

        this.um_a_34();
    }

    final int um_a_43(int var0, int var1) {
        return this.u_ab_l[(this.u_as_d[var0] + var1) * 5 + 1] & 0xFF;
    }

    final int um_a_37(int var0) {
        return this.u_ab_k[var0] & 0xFF;
    }

    final int um_a_33() {
        return this.u_ab_e[0] & 0xFF;
    }

    final int um_b_129(int var0) {
        this.um_a_123(u_ai_c, var0, 0, 0, 0);
        return u_ai_c[2] & 0xFF;
    }

    final int um_c_146(int var0) {
        this.um_a_123(u_ai_c, var0, 0, 0, 0);
        return u_ai_c[3] & 0xFF;
    }

    final int um_b_133(int var0, int var1) {
        var0 = (this.u_as_d[var0] + var1) * 5;
        return this.u_ab_l[var0] & 0xFF;
    }

    private void um_a_124(int[] ints, int var1, int var2, int var3, int var4, int var5) {
        var1 = (this.u_as_d[0] + var2) * 5;
        var2 = this.u_ab_l[var1] & 255;
        this.um_a_123(ints, var2, 0, 0, 0 ^ this.u_ab_l[var1 + 4] & 15);
    }

    final void um_a_123(int[] ints, int var1, int var2, int var3, int var4) {
        this.um_a_122(ints, var1, 0);
        int var5 = this.u_ab_i[var1] & 255;
        int var6 = ints[0];
        int var7 = ints[1];
        int var8 = ints[2] - ints[0];
        int var9 = ints[3] - ints[1];

        for (int var10 = 1; var10 < var5; var10++) {
            this.um_a_122(ints, var1, var10);
            if (ints[0] < var6) {
                var8 += var6 - ints[0];
                var6 = ints[0];
            }

            if (ints[1] < var7) {
                var9 += var7 - ints[1];
                var7 = ints[1];
            }

            if (ints[2] > var6 + var8) {
                var8 = ints[2] - var6;
            }

            if (ints[3] > var7 + var9) {
                var9 = ints[3] - var7;
            }
        }

        if ((var4 & 1) != 0) {
            var2 -= var6 + var8;
        } else {
            var2 += var6;
        }

        if ((var4 & 2) != 0) {
            var3 -= var7 + var9;
        } else {
            var3 += var7;
        }

        ints[0] = var2;
        ints[1] = var3;
        ints[2] = ints[0] + var8;
        ints[3] = ints[1] + var9;
    }

    final void um_a_122(int[] ints, int var1, int var2) {
        int var3 = var2;
        int var4 = var1;
        UCls_a var5 = this;
        var4 = this.u_as_c[var4] + var3 << 2;
        ints[0] = var5.u_ab_j[var4 + 1];
        var3 = var2;
        var4 = var1;
        var5 = this;
        var4 = this.u_as_c[var4] + var3 << 2;
        ints[1] = var5.u_ab_j[var4 + 2];
        int var6 = ints[0];
        var3 = var2;
        var4 = var1;
        var5 = this;
        var4 = this.u_as_c[var4] + var3 << 2;
        var4 = var5.u_ab_j[var4] & 255;
        ints[2] = var6 + (var5.u_ab_d[var4] & 255);
        var6 = ints[1];
        var3 = var2;
        var4 = var1;
        var5 = this;
        var4 = this.u_as_c[var4] + var3 << 2;
        var4 = var5.u_ab_j[var4] & 255;
        ints[3] = var6 + (var5.u_ab_e[var4] & 255);
    }

    final void um_a_95(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        var1 = (this.u_as_d[var1] + var2) * 5;
        var2 = this.u_ab_l[var1] & 255;
        if ((var5 & 1) != 0) {
            var3 -= this.u_ab_l[var1 + 2];
        } else {
            var3 += this.u_ab_l[var1 + 2];
        }

        if ((var5 & 2) != 0) {
            var4 -= this.u_ab_l[var1 + 3];
        } else {
            var4 += this.u_ab_l[var1 + 3];
        }

        this.um_a_94(g, var2, var3, var4, var5 ^ this.u_ab_l[var1 + 4] & 15);
    }

    final void um_a_94(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_i[var1] & 255;

        for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var4;
            int var8 = var3;
            int var9 = var2;
            int var10 = var6;
            int var11 = var1;
            Graphics g2 = g;
            UCls_a var13 = this;
            var11 = this.u_as_c[var11] + var10 << 2;
            var10 = var13.u_ab_j[var11 + 3] & 255;
            int var14 = var13.u_ab_j[var11] & 255;
            if ((var7 & 1) != 0) {
                var9 -= (var13.u_ab_d[var14] & 255) + var13.u_ab_j[var11 + 1];
            } else {
                var9 += var13.u_ab_j[var11 + 1];
            }

            if ((var7 & 2) != 0) {
                var8 -= (var13.u_ab_e[var14] & 255) + var13.u_ab_j[var11 + 2];
            } else {
                var8 += var13.u_ab_j[var11 + 2];
            }

            var13.um_b_140(g2, var14, var9, var8, var7 ^ var10 & 15);
        }
    }

    final void um_b_140(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_d[var1] & 255;
        int var6 = this.u_ab_e[var1] & 255;
        if (var5 != 255) {
            if (var1 >= this.u_i_g) {
                int var7 = var1 - this.u_i_g;
                if (this.u_ab_h[var1] == 1) {
                    if (var5 == 1 && var6 == 1) {
                        this.u_i_i = this.u_ai_d[var7];
                        return;
                    }
                } else {
                    if (this.u_i_i != -1) {
                        UCls_b.um_a_96(g, var2, var3, var5, var6, this.u_ai_d[var7], this.u_i_i);
                        this.u_i_i = -1;
                        return;
                    }

                    UCls_g.um_b_130(this.u_ai_d[var7]);
                    g.fillRect(var2, var3, this.u_ab_f[var7] & 255, this.u_ab_g[var7] & 255);
                }
            } else {
                Image image = null;
                if (this.u_aaimage_a != null && this.u_aaimage_a[this.u_i_b] != null) {
                    image = this.u_aaimage_a[this.u_i_b][var1];
                }

                if (image == null) {
                    int[] ints;
                    if ((ints = this.um_a_46(var1, 0)) == null) {
                        return;
                    }

                    if (var4 == 0) {
                        try {
                            g.drawRGB(ints, 0, var5, var2, var3, var5, var6, this.u_z_a);
                            return;
                        } catch (Exception e) {
                            return;
                        }
                    }

                    image = Image.createRGBImage(ints, var5, var6, this.u_z_a);
                }

                um_a_102(g, image, 0, 0, var5, var6, u_ai_a[var4], var2, var3, 0);
            }
        }
    }

    private int[] um_a_46(int var0, int var1) {
        if (this.u_ab_a != null && this.u_as_e != null) {
            var1 = this.u_ab_d[var0] & 255;
            int var2 = this.u_ab_e[var0] & 255;
            int[] ints = u_ai_b;
            int[] ints2;
            if ((ints2 = this.u_aai_a[this.u_i_b]) == null) {
                return null;
            }

            byte[] bytes = this.u_ab_a;
            var0 = this.u_as_e[var0] & '\uffff';
            int var6 = 0;
            var1 = 0 + var1 * var2;
            if (this.u_s_a != 10225) {
                if (this.u_s_a == 5632) {
                    while (var6 < var1) {
                        ints[var6++] = ints2[bytes[var0] >> 4 & 15];
                        ints[var6++] = ints2[bytes[var0] & 15];
                        var0++;
                    }
                } else if (this.u_s_a == 1024) {
                    while (var6 < var1) {
                        ints[var6++] = ints2[bytes[var0] >> 6 & 3];
                        ints[var6++] = ints2[bytes[var0] >> 4 & 3];
                        ints[var6++] = ints2[bytes[var0] >> 2 & 3];
                        ints[var6++] = ints2[bytes[var0] & 3];
                        var0++;
                    }
                } else if (this.u_s_a == 512) {
                    while (var6 < var1) {
                        ints[var6++] = ints2[bytes[var0] >> 7 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 6 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 5 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 4 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 3 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 2 & 1];
                        ints[var6++] = ints2[bytes[var0] >> 1 & 1];
                        ints[var6++] = ints2[bytes[var0] & 1];
                        var0++;
                    }
                } else if (this.u_s_a == 22018) {
                    while (var6 < var1) {
                        ints[var6++] = ints2[bytes[var0++] & 0xFF];
                    }
                }
            } else {
                while (var6 < var1) {
                    int var7;
                    if ((var7 = bytes[var0++] & 255) > 127) {
                        var2 = bytes[var0++] & 255;
                        var2 = ints2[var2];
                        int var8 = var7 - 128;

                        while (var8-- > 0) {
                            ints[var6++] = var2;
                        }
                    } else {
                        ints[var6++] = ints2[var7];
                    }
                }
            }

            return ints;
        } else {
            return null;
        }
    }

    final void um_a_40(int var0) {
        if (var0 < this.u_i_a) {
            this.u_i_b = var0;
        }
    }

    static int um_b_126_d() {
        return u_i_c;
    }

    static int um_c_144() {
        return u_i_j;
    }

    final void um_a_82(String text, int var1, int var2) {
        u_i_c = 0;
        u_i_j = 0;
        int var3 = 0;
        int[] ints = new int[4];
        var1 = var1 >= 0 ? var1 : 0;
        var2 = var2 >= 0 ? var2 : text.length();
        int var5 = 0;

        for (int var6 = var1; var6 < var2; var6++) {
            int var7;
            if ((var7 = text.charAt(var6)) != 92
                || var6 + 1 >= var2
                || text.charAt(var6 + 1) != '2' && text.charAt(var6 + 1) != '0' && text.charAt(var6 + 1) != '1' && text.charAt(var6 + 1) != '3') {
                if (var7 > 32) {
                    if (var7 >= 97 && var7 <= 122) {
                        var7 -= 32;
                    }

                    if (var7 == 169) {
                        var7 = 145;
                    } else if (var7 == 9671) {
                        var7 = 146;
                    } else if (var7 == 9651) {
                        var7 = 147;
                    } else if (var7 == 8211) {
                        var7 = 25;
                    } else if (var7 == 205) {
                        var7 = 141;
                    } else {
                        if (var7 >= 1072 && var7 <= 1103 || var7 == 1105) {
                            var7 -= 32;
                        }

                        if (var7 > this.u_as_a.length) {
                            var7 = 63;
                        }

                        var7 = this.u_as_a[var7] & 255;
                    }

                    u_ai_f[var5] = var3;
                    u_ai_g[var5] = u_i_j;
                    u_ab_m[var5] = (byte)var7;
                    var5++;
                    this.um_a_124(ints, 0, var7, 0, 0, 0);
                    var3 += ints[2] - ints[0] - ints[0] + this.u_as_b[0];
                    if (u_z_b) {
                        var3++;
                    }
                } else if (var7 == 32) {
                    var3 += this.u_as_b[3] - this.u_as_b[0];
                } else if (var7 == 10) {
                    if (var3 > u_i_c) {
                        u_i_c = var3;
                    }

                    var3 = 0;
                    u_i_j = u_i_j + this.u_as_b[1] + this.u_as_b[2];
                }
            } else {
                var6++;
            }
        }

        if (var3 > u_i_c) {
            u_i_c = var3;
        }

        if (u_i_c > 0) {
            u_i_c = u_i_c - this.u_as_b[0];
        }

        u_i_j = u_i_j + this.u_as_b[2];
        u_i_k = var5;
    }

    final void um_a_99(Graphics g, String text, int var2, int var3, int var4) {
        this.um_a_100(g, text, var2, var3, var4, false);
    }

    static int um_a_75(String text) {
        if (text == null) {
            return 1;
        }

        int var1 = 1;
        int var2 = 0;
        if (u_i_d > 0) {
            var2 = u_i_d;
        }

        int var3 = text.length();

        for (int var4 = 0; var4 < var3; var4++) {
            if (text.charAt(var2 + var4) == '\\' && var4 + 1 < var3 && text.charAt(var2 + var4 + 1) >= '0' && text.charAt(var2 + var4 + 1) <= '3') {
                var1 = UCls_g.u_i_x_g = new int[]{1, 1, 2, 3}[text.charAt(var2 + var4 + 1) - '0'];
                var4++;
            }
        }

        return var1;
    }

    final void um_a_100(Graphics g, String text, int var2, int var3, int var4, boolean var5) {
        if (text != null) {
            u_z_b = var5;
            int var6 = 0;
            this.um_a_82(text, u_i_d, u_i_e);
            if ((var4 & 8) != 0) {
                var2 -= u_i_c;
            } else if ((var4 & 1) != 0) {
                var2 -= u_i_c >> 1;
            }

            if ((var4 & 32) != 0) {
                var3 -= u_i_j;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_j >> 1;
            }

            int var7 = 0;
            if (u_i_d > 0) {
                var7 = u_i_d;
            }

            int var8 = (u_i_e >= 0 ? u_i_e : text.length()) - var7;

            for (int var9 = 0; var9 < var8; var9++) {
                char var10;
                if ((var10 = text.charAt(var7 + var9)) == '\\') {
                    if (var9 + 1 < var8 && text.charAt(var7 + var9 + 1) >= '0' && text.charAt(var7 + var9 + 1) <= '3') {
                        UCls_g.u_i_x_g = new int[]{1, 1, 2, 3}[text.charAt(var7 + var9 + 1) - '0'];
                        this.um_a_40(UCls_g.u_i_x_g);
                        var9++;
                        var6 += 2;
                    }
                } else if (var10 != '\n' && var10 != ' ') {
                    if (var9 - var6 < u_i_k) {
                        this.um_a_95(g, 0, u_ab_m[var9 - var6] & 255, var2 + u_ai_f[var9 - var6], var3 + u_ai_g[var9 - var6], 0);
                        if (var5) {
                            this.um_a_95(g, 0, u_ab_m[var9 - var6] & 255, var2 + u_ai_f[var9 - var6] + 1, var3 + u_ai_g[var9 - var6], 0);
                            u_z_b = false;
                        }
                    }
                } else {
                    var6++;
                }
            }
        }
    }

    final int um_a_98(Graphics g, String text, int var2, int var3, int var4) {
        if (text != null && text.length() != 0) {
            int var5 = 0;
            int var6 = text.length();
            int var7 = 0;
            int var8 = -1;
            int var9 = 0;
            int[] ints = new int[150];

            for (int var11 = 0; var11 < var6; var11++) {
                int var12;
                if ((var12 = text.charAt(var11)) == 10) {
                    var9 = 0;
                    ints[var5++] = var11;
                    var7 = var11;
                } else if (var12 == 32) {
                    var9 += this.u_as_b[3] - this.u_as_b[0];
                    if (var11 + 1 < var6 && text.charAt(var11 + 1) != '!' && text.charAt(var11 + 1) != '?') {
                        var7 = var11;
                        var8 = var5;
                    }
                } else {
                    if (var12 >= 97 && var12 <= 122) {
                        var12 -= 32;
                    }

                    if (var12 == 8482) {
                        var12 = 164;
                    }

                    if (var12 == 169) {
                        var12 = 145;
                    } else if (var12 == 9671) {
                        var12 = 146;
                    } else if (var12 == 9651) {
                        var12 = 147;
                    } else if (var12 == 8211) {
                        var12 = 25;
                    } else {
                        if (var12 > this.u_as_a.length) {
                            var12 = 63;
                        }

                        var12 = this.u_as_a[var12] & 255;
                    }

                    int[] ints2 = new int[4];
                    this.um_a_124(ints2, 0, var12, 0, 0, 0);
                    var9 += ints2[2] - ints2[0] - ints2[0] + this.u_as_b[0];
                    if (u_z_b) {
                        var9++;
                    }
                }

                if (var9 > 166) {
                    var9 = 0;
                    if (var8 != var5) {
                        var7 = var11 - 1;
                    }

                    ints[var5++] = var7;
                    var11 = var7 + 1;
                }
            }

            ints[var5++] = var6;
            short var14 = this.u_as_b[2];
            short var15 = this.u_as_b[1];
            int var16 = var14 * var5 + var15 * (var5 - 1);
            if ((var4 & 32) != 0) {
                var3 -= var16;
            } else if ((var4 & 2) != 0) {
                var3 -= var16 >> 1;
            }

            var4 = 16 | var4 & 13;

            for (int var17 = 0; var17 < var5; var17++) {
                u_i_d = var17 > 0 ? ints[var17 - 1] + 1 : 0;
                if (var17 > 0 && text.charAt(ints[var17 - 1]) != ' ' && text.charAt(ints[var17 - 1]) != '\n') {
                    u_i_d--;
                }

                u_i_e = ints[var17];
                this.um_a_100(g, text, var2, var3 + var17 * (var14 + var15), var4, false);
            }

            u_i_d = -1;
            u_i_e = -1;
            return var16;
        } else {
            return 0;
        }
    }

    public static void um_a_102(Graphics g, Image image, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var6 == 0) {
            g.drawRegion(image, var2, 0, var4, var5, var6, var7, var8, var9);
        } else {
            if (var2 == 0 && var4 == image.getWidth() && var5 == image.getHeight()) {
                int[] ints = new int[image.getWidth() * image.getHeight()];
                int[] ints2 = new int[image.getWidth() * image.getHeight()];
                image.getRGB(ints, 0, image.getWidth(), 0, 0, image.getWidth(), image.getHeight());
                var9 = image.getWidth();
                int height = image.getHeight();

                try {
                    if (var6 == 2) {
                        for (int var13 = 0; var13 < var9; var13++) {
                            for (int var14 = 0; var14 < height; var14++) {
                                ints2[var13 + var14 * var9] = ints[var9 - var13 - 1 + var14 * var9];
                            }
                        }

                        g.drawRGB(ints2, 0, var9, var7, var8, var4, var5, true);
                    } else if (var6 == 3) {
                        for (int var15 = 0; var15 < var9; var15++) {
                            for (int var16 = 0; var16 < height; var16++) {
                                ints2[var15 + var16 * var9] = ints[var9 - var15 - 1 + (height - var16 - 1) * var9];
                            }
                        }

                        g.drawRGB(ints2, 0, var9, var7, var8, var4, var5, true);
                    } else {
                        if (var6 != 1) {
                            System.out.println("why!!!!????? because I need more time to complete this function.");
                            return;
                        }

                        for (int var17 = 0; var17 < var9; var17++) {
                            for (int var18 = 0; var18 < height; var18++) {
                                ints2[var17 + var18 * var9] = ints[var17 + (height - var18 - 1) * var9];
                            }
                        }

                        g.drawRGB(ints2, 0, var9, var7, var8, var4, var5, true);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                System.out.println("why!!!!????? because I need more time to complete this function.");
            }
        }
    }

    static {
        int[] ints = new int[]{0, 2, 1, 3};
        ints = new int[]{0, 8192, 16384, 24576};
    }
}
