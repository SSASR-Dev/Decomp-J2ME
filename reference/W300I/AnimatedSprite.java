import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class AnimatedSprite {
    static int[] u_ai_a = new int[]{0, 2, 1, 3};
    static int[] u_ai_b;
    int u_i_a;
    byte[] u_ab_a;
    byte[] u_ab_b;
    byte[] u_ab_c;
    byte[] u_ab_d;
    int u_i_b;
    int[] u_ai_c;
    byte[] u_ab_e;
    byte[] u_ab_f;
    byte[] u_ab_g;
    byte[] u_ab_h;
    short[] u_as_a;
    byte[] u_ab_i;
    byte[] u_ab_j;
    short[] u_as_b;
    byte[] u_ab_k;
    int[][] u_aai_a;
    int paletteCount;
    int u_i_d;
    boolean u_z_a;
    int u_i_e;
    short u_s_a;
    byte[] u_ab_l;
    short[] u_as_c;
    Image[][] u_aaimage_a;
    static int[] u_ai_d = null;
    int u_i_f = -1;
    static int[] u_ai_e = new int[]{16777215, 4210752, 16289792};
    static boolean u_z_b;
    static boolean u_z_c = false;
    static int u_i_g;
    static int u_i_h;
    static int u_i_i;
    static int[] u_ai_f = new int[600];
    static int[] u_ai_g = new int[600];
    static byte[] u_ab_m = new byte[600];
    short[] u_as_d;
    short[] u_as_e;
    static int u_i_j = -1;
    static int u_i_k = -1;

    final void um_a_143(byte[] bytes, int var1, int var2, int var3) {
        try {
            System.gc();
            var1++;
            var1++;
            boolean var4 = false;
            this.u_i_e = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
            this.u_i_a = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8);
            if (var3 == -1) {
                var3 = this.u_i_a - 1;
            }

            if (this.u_i_a > 0) {
                if ((this.u_i_e & 2) != 0) {
                    this.u_ab_a = new byte[this.u_i_a];
                    this.u_ab_b = new byte[this.u_i_a];
                }

                this.u_ab_c = new byte[this.u_i_a];
                this.u_ab_d = new byte[this.u_i_a];
                this.u_ab_g = new byte[this.u_i_a];
                this.u_i_b = 0;

                for (int var5 = 0; var5 < this.u_i_a; var5++) {
                    if ((this.u_i_e & 2) != 0) {
                        this.u_ab_a[var5] = bytes[var1++];
                        this.u_ab_b[var5] = bytes[var1++];
                    }

                    if ((bytes[var1] & 255) != 254 && (bytes[var1] & 255) != 255) {
                        this.u_ab_g[var5] = 0;
                        this.u_ab_c[var5] = bytes[var1++];
                        if (this.u_ab_c[var5] == -1) {
                            var1 += 6;
                        } else {
                            this.u_ab_d[var5] = bytes[var1++];
                        }

                        this.u_i_b++;
                    } else {
                        this.u_ab_g[var5] = (byte)((bytes[var1] & 255) == 254 ? 2 : 1);
                        if (this.u_ai_c == null) {
                            int var6 = this.u_i_a - this.u_i_b;
                            this.u_ai_c = new int[var6];
                            this.u_ab_e = new byte[var6];
                            this.u_ab_f = new byte[var6];
                        }

                        int var7 = var5 - this.u_i_b;
                        int var8 = ++var1;
                        var1++;
                        this.u_ai_c[var7] = (bytes[var8] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 32);
                        this.u_ab_e[var7] = bytes[var1++];
                        this.u_ab_f[var7] = bytes[var1++];
                        this.u_ab_c[var5] = this.u_ab_e[var7];
                        this.u_ab_d[var5] = this.u_ab_f[var7];
                    }
                }

                if (var3 > this.u_i_b - 1) {
                    var3 = this.u_i_b - 1;
                }
            }

            int var9;
            if ((var9 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_i = new byte[var9 << 2];
                System.arraycopy(bytes, var1, this.u_ab_i, 0, this.u_ab_i.length);
                var1 += this.u_ab_i.length;
            }

            int var10;
            if ((var10 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_h = new byte[var10];
                this.u_as_a = new short[var10];

                for (int var11 = 0; var11 < var10; var11++) {
                    this.u_ab_h[var11] = bytes[var1++];
                    int var12 = ++var1;
                    var1++;
                    this.u_as_a[var11] = (short)((bytes[var12] & 255) + ((bytes[var1++] & 255) << 8));
                }

                if (u_ai_d == null) {
                    u_ai_d = new int[4];
                }

                var1 += var10 << 2;
            }

            int var13;
            if ((var13 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_k = new byte[var13 * 5];
                System.arraycopy(bytes, var1, this.u_ab_k, 0, this.u_ab_k.length);
                var1 += this.u_ab_k.length;
            }

            int var14;
            if ((var14 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8)) > 0) {
                this.u_ab_j = new byte[var14];
                this.u_as_b = new short[var14];

                for (int var15 = 0; var15 < var14; var15++) {
                    this.u_ab_j[var15] = bytes[var1++];
                    int var16 = ++var1;
                    var1++;
                    this.u_as_b[var15] = (short)((bytes[var16] & 255) + ((bytes[var1++] & 255) << 8));
                }
            }

            if (this.u_i_b <= 0) {
                System.gc();
            } else {
                int var17 = this.u_i_b;
                if ((this.u_i_e & 16777216) != 0) {
                    short var18 = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    this.paletteCount = bytes[var1++] & 255;
                    int var19;
                    if ((var19 = bytes[var1++] & 255) == 0) {
                        var19 = 256;
                    }

                    this.u_aai_a = new int[16][];

                    for (int var20 = 0; var20 < this.paletteCount; var20++) {
                        this.u_aai_a[var20] = new int[var19];
                        if (var18 == 21781) {
                            for (int var21 = 0; var21 < var19; var21++) {
                                int var22 = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8);
                                int var23 = -16777216;
                                if ((var22 & 32768) != 32768) {
                                    var23 = 0;
                                    this.u_z_a = true;
                                }

                                this.u_aai_a[var20][var21] = var23 | (var22 & 31744) << 9 | (var22 & 992) << 6 | (var22 & 31) << 3;
                            }
                        }
                    }

                    this.u_s_a = (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
                    if (var17 > 0) {
                        this.u_as_c = new short[var17];
                        int var24 = 0;
                        int var25 = var1;

                        int var26;
                        for (var26 = 0; var26 < var2; this.u_as_c[var26++] = -1) {
                            int var27 = (bytes[var25] & 255) + ((bytes[var25 + 1] & 255) << 8);
                            var25 += 2;
                            var25 += var27;
                        }

                        while (var26 <= var3) {
                            int var28 = (bytes[var25] & 255) + ((bytes[var25 + 1] & 255) << 8);
                            var25 += 2;
                            this.u_as_c[var26++] = (short)var24;
                            var25 += var28;
                            var24 += var28;
                        }

                        while (var26 < var17) {
                            this.u_as_c[var26++] = -1;
                        }

                        this.u_ab_l = new byte[var24];

                        for (int var29 = 0; var29 < var17; var29++) {
                            int var30 = (bytes[var1] & 255) + ((bytes[var1 + 1] & 255) << 8);
                            var1 += 2;
                            if (this.u_as_c[var29] != -1) {
                                System.arraycopy(bytes, var1, this.u_ab_l, this.u_as_c[var29] & 65535, var30);
                            }

                            var1 += var30;
                        }
                    }

                    System.gc();
                }
            }
        } catch (Exception e) {
        }
    }

    final void um_a_67(int var0, int var1, int var2, int var3) {
        if (this.u_i_b != 0) {
            if (var2 == -1) {
                var2 = this.u_i_b - 1;
            }

            if (this.u_aaimage_a == null) {
                this.u_aaimage_a = new Image[this.paletteCount][];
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
                System.gc();

                for (int var6 = var1; var6 <= var2; var6++) {
                    if (this.u_ab_c[var6] != -1) {
                        int var7 = this.u_ab_c[var6] & 255;
                        int var8 = this.u_ab_d[var6] & 255;
                        int[] ints;
                        if (var7 != 0 && var8 != 0 && (ints = this.um_a_61(var6, 0)) != null) {
                            boolean var10 = false;
                            int var11 = var7 * var8;

                            for (int var12 = 0; var12 < var11; var12++) {
                                if ((ints[var12] & 0xFF000000) != -16777216) {
                                    var10 = true;
                                    break;
                                }
                            }

                            this.u_aaimage_a[var0][var6] = Image.createRGBImage(ints, var7, var8, var10);
                        }
                    }
                }

                System.gc();
                this.u_i_d = var5;
            }

            System.gc();
        }
    }

    final void um_a_49() {
        this.u_aai_a = (int[][])null;
        this.u_ab_l = null;
        this.u_as_c = null;
        System.gc();
    }

    final void um_b_195() {
        if (this.u_aaimage_a != null) {
            this.u_aaimage_a = (Image[][])null;
        }

        this.um_a_49();
    }

    final int um_a_58(int var0, int var1) {
        return this.u_ab_k[(this.u_as_b[var0] + var1) * 5 + 1] & 0xFF;
    }

    final int um_a_52(int var0) {
        return this.u_ab_j[var0] & 0xFF;
    }

    final int um_a_48() {
        return this.u_ab_d[0] & 0xFF;
    }

    final int um_b_198(int var0) {
        this.um_a_149(u_ai_d, var0, 0, 0, 0);
        return u_ai_d[2] & 0xFF;
    }

    final int um_c_221(int var0) {
        this.um_a_149(u_ai_d, var0, 0, 0, 0);
        return u_ai_d[3] & 0xFF;
    }

    final int um_b_203(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        return this.u_ab_i[var2 + 1];
    }

    final int um_c_224(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        return this.u_ab_i[var2 + 2];
    }

    final int um_d_238(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        int var3 = this.u_ab_i[var2] & 255;
        return this.u_ab_c[var3] & 0xFF;
    }

    final int um_e_250(int var0, int var1) {
        int var2 = this.u_as_a[var0] + var1 << 2;
        int var3 = this.u_ab_i[var2] & 255;
        return this.u_ab_d[var3] & 0xFF;
    }

    final int um_f_262(int var0, int var1) {
        int var2 = (this.u_as_b[var0] + var1) * 5;
        return this.u_ab_k[var2] & 0xFF;
    }

    private void um_a_150(int[] ints, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (this.u_as_b[var1] + var2) * 5;
        int var7 = this.u_ab_k[var6] & 255;
        if ((var5 & 32) != 0) {
            if ((var5 & 1) != 0) {
                var3 += this.u_ab_k[var6 + 2];
            } else {
                var3 -= this.u_ab_k[var6 + 2];
            }

            if ((var5 & 2) != 0) {
                var4 += this.u_ab_k[var6 + 3];
            } else {
                var4 -= this.u_ab_k[var6 + 3];
            }
        }

        this.um_a_149(ints, var7, var3, var4, var5 ^ this.u_ab_k[var6 + 4] & 15);
    }

    final void um_a_149(int[] ints, int var1, int var2, int var3, int var4) {
        this.um_a_148(ints, var1, 0);
        int var5 = this.u_ab_h[var1] & 255;
        int var6 = ints[0];
        int var7 = ints[1];
        int var8 = ints[2] - ints[0];
        int var9 = ints[3] - ints[1];

        for (int var10 = 1; var10 < var5; var10++) {
            this.um_a_148(ints, var1, var10);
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

    final void um_a_148(int[] ints, int var1, int var2) {
        ints[0] = this.um_b_203(var1, var2);
        ints[1] = this.um_c_224(var1, var2);
        ints[2] = ints[0] + this.um_d_238(var1, var2);
        ints[3] = ints[1] + this.um_e_250(var1, var2);
    }

    final void um_a_116(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int var6 = (this.u_as_b[var1] + var2) * 5;
        int var7 = this.u_ab_k[var6] & 255;
        if ((var5 & 1) != 0) {
            var3 -= this.u_ab_k[var6 + 2];
        } else {
            var3 += this.u_ab_k[var6 + 2];
        }

        if ((var5 & 2) != 0) {
            var4 -= this.u_ab_k[var6 + 3];
        } else {
            var4 += this.u_ab_k[var6 + 3];
        }

        this.um_a_115(g, var7, var3, var4, var5 ^ this.u_ab_k[var6 + 4] & 15);
    }

    final void um_a_115(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_h[var1] & 255;

        for (int var6 = 0; var6 < var5; var6++) {
            this.um_b_215(g, var1, var6, var2, var3, var4);
        }
    }

    private void um_b_215(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int var6 = this.u_as_a[var1] + var2 << 2;
        int var7 = this.u_ab_i[var6 + 3] & 255;
        int var8 = this.u_ab_i[var6] & 255;
        if ((var5 & 1) != 0) {
            var3 -= (this.u_ab_c[var8] & 255) + this.u_ab_i[var6 + 1];
        } else {
            var3 += this.u_ab_i[var6 + 1];
        }

        if ((var5 & 2) != 0) {
            var4 -= (this.u_ab_d[var8] & 255) + this.u_ab_i[var6 + 2];
        } else {
            var4 += this.u_ab_i[var6 + 2];
        }

        this.um_b_214(g, var8, var3, var4, var5 ^ var7 & 15);
    }

    final void um_b_214(Graphics g, int var1, int var2, int var3, int var4) {
        int var5 = this.u_ab_c[var1] & 255;
        int var6 = this.u_ab_d[var1] & 255;
        if (var5 != 255) {
            if (var1 < this.u_i_b) {
                Image image = null;
                if (this.u_aaimage_a != null && this.u_aaimage_a[this.u_i_d] != null) {
                    image = this.u_aaimage_a[this.u_i_d][var1];
                }

                if (image == null) {
                    int[] ints;
                    if ((ints = this.um_a_61(var1, 0)) == null) {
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

                g.drawRegion(image, 0, 0, var5, var6, u_ai_a[var4], var2, var3, 0);
            } else {
                int var10 = var1 - this.u_i_b;
                if (this.u_ab_g[var1] == 1) {
                    if (var5 == 1 && var6 == 1) {
                        this.u_i_f = this.u_ai_c[var10];
                        return;
                    }
                } else {
                    if (this.u_i_f != -1) {
                        GameEngine.um_a_117(g, var2, var3, var5, var6, this.u_ai_c[var10], this.u_i_f);
                        this.u_i_f = -1;
                        return;
                    }

                    if (u_z_b && this.u_i_d > 0) {
                        RacingGame.um_b_200(u_ai_e[this.u_i_d - 1]);
                    } else {
                        RacingGame.um_b_200(this.u_ai_c[var10]);
                    }

                    g.fillRect(var2, var3 + (u_z_b ? 2 : 0), this.u_ab_e[var10] & 255, this.u_ab_f[var10] & 255);
                }
            }
        }
    }

    private int[] um_a_61(int var0, int var1) {
        if (this.u_ab_l != null && this.u_as_c != null) {
            int var2 = this.u_ab_c[var0] & 255;
            int var3 = this.u_ab_d[var0] & 255;
            int[] ints = u_ai_b;
            int[] ints2;
            if ((ints2 = this.u_aai_a[this.u_i_d]) == null) {
                return null;
            }

            byte[] bytes = this.u_ab_l;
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
                } else if (this.u_s_a == 512) {
                    while (var8 < var9) {
                        ints[var8++] = ints2[bytes[var7] >> 7 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 6 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 5 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 4 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 3 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 2 & 1];
                        ints[var8++] = ints2[bytes[var7] >> 1 & 1];
                        ints[var8++] = ints2[bytes[var7] & 1];
                        var7++;
                    }
                } else if (this.u_s_a == 22018) {
                    while (var8 < var9) {
                        ints[var8++] = ints2[bytes[var7++] & 0xFF];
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

    final void um_a_55(int var0) {
        if (var0 < this.paletteCount) {
            this.u_i_d = var0;
        }
    }

    static int um_b_194() {
        return u_i_g;
    }

    static int um_c_218() {
        return u_i_h;
    }

    final void um_a_102(String text, int var1, int var2) {
        u_i_g = 0;
        u_i_h = 0;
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

                        if (var7 > this.u_as_d.length) {
                            var7 = 63;
                        }

                        var7 = this.u_as_d[var7] & 255;
                    }

                    u_ai_f[var5] = var3;
                    u_ai_g[var5] = u_i_h;
                    u_ab_m[var5] = (byte)var7;
                    var5++;
                    this.um_a_150(ints, 0, var7, 0, 0, 0);
                    var3 += ints[2] - ints[0] - ints[0] + this.u_as_e[0];
                    if (u_z_c) {
                        var3++;
                    }
                } else if (var7 == 32) {
                    var3 += this.u_as_e[3] - this.u_as_e[0];
                } else if (var7 == 10) {
                    if (var3 > u_i_g) {
                        u_i_g = var3;
                    }

                    var3 = 0;
                    u_i_h = u_i_h + this.u_as_e[1] + this.u_as_e[2];
                }
            } else {
                var6++;
            }
        }

        if (var3 > u_i_g) {
            u_i_g = var3;
        }

        if (u_i_g > 0) {
            u_i_g = u_i_g - this.u_as_e[0];
        }

        u_i_h = u_i_h + this.u_as_e[2];
        u_i_i = var5;
    }

    final void um_a_121(Graphics g, String text, int var2, int var3, int var4) {
        this.um_a_122(g, text, var2, var3, var4, false);
    }

    static int um_a_94(String text) {
        if (text == null) {
            return 1;
        }

        int var1 = 1;
        int var2 = 0;
        if (u_i_j > 0) {
            var2 = u_i_j;
        }

        int var3 = text.length();

        for (int var4 = 0; var4 < var3; var4++) {
            if (text.charAt(var2 + var4) == '\\' && var4 + 1 < var3 && text.charAt(var2 + var4 + 1) >= '0' && text.charAt(var2 + var4 + 1) <= '3') {
                RacingGame.u_i_cR = new int[]{1, 1, 2, 3}[text.charAt(var2 + var4 + 1) - '0'];
                var1 = RacingGame.u_i_cR;
                var4++;
            }
        }

        return var1;
    }

    final void um_a_122(Graphics g, String text, int var2, int var3, int var4, boolean var5) {
        if (text != null) {
            u_z_c = var5;
            int var6 = 0;
            this.um_a_102(text, u_i_j, u_i_k);
            if ((var4 & 8) != 0) {
                var2 -= u_i_g;
            } else if ((var4 & 1) != 0) {
                var2 -= u_i_g >> 1;
            }

            if ((var4 & 32) != 0) {
                var3 -= u_i_h;
            } else if ((var4 & 2) != 0) {
                var3 -= u_i_h >> 1;
            }

            int var7 = 0;
            if (u_i_j > 0) {
                var7 = u_i_j;
            }

            int var8 = (u_i_k >= 0 ? u_i_k : text.length()) - var7;

            for (int var9 = 0; var9 < var8; var9++) {
                char var10;
                if ((var10 = text.charAt(var7 + var9)) == '\\') {
                    if (var9 + 1 < var8 && text.charAt(var7 + var9 + 1) >= '0' && text.charAt(var7 + var9 + 1) <= '3') {
                        RacingGame.u_i_cR = new int[]{1, 1, 2, 3}[text.charAt(var7 + var9 + 1) - '0'];
                        this.um_a_55(RacingGame.u_i_cR);
                        var9++;
                        var6 += 2;
                    }
                } else if (var10 != '\n' && var10 != ' ') {
                    if (var9 - var6 < u_i_i) {
                        this.um_a_116(g, 0, u_ab_m[var9 - var6] & 255, var2 + u_ai_f[var9 - var6], var3 + u_ai_g[var9 - var6], 0);
                        if (var5) {
                            this.um_a_116(g, 0, u_ab_m[var9 - var6] & 255, var2 + u_ai_f[var9 - var6] + 1, var3 + u_ai_g[var9 - var6], 0);
                            u_z_c = false;
                        }
                    }
                } else {
                    var6++;
                }
            }
        }
    }

    final int um_a_120(Graphics g, String text, int var2, int var3, int var4) {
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
                    var9 += this.u_as_e[3] - this.u_as_e[0];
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
                        if (var12 > this.u_as_d.length) {
                            var12 = 63;
                        }

                        var12 = this.u_as_d[var12] & 255;
                    }

                    int[] ints2 = new int[4];
                    this.um_a_150(ints2, 0, var12, 0, 0, 0);
                    var9 += ints2[2] - ints2[0] - ints2[0] + this.u_as_e[0];
                    if (u_z_c) {
                        var9++;
                    }
                }

                if (var9 > 118) {
                    var9 = 0;
                    if (var8 != var5) {
                        var7 = var11 - 1;
                    }

                    ints[var5++] = var7;
                    var11 = var7 + 1;
                }
            }

            ints[var5++] = var6;
            short var14 = this.u_as_e[2];
            short var15 = this.u_as_e[1];
            int var16 = var14 * var5 + var15 * (var5 - 1);
            if ((var4 & 32) != 0) {
                var3 -= var16;
            } else if ((var4 & 2) != 0) {
                var3 -= var16 >> 1;
            }

            var4 = 16 | var4 & 13;

            for (int var17 = 0; var17 < var5; var17++) {
                u_i_j = var17 > 0 ? ints[var17 - 1] + 1 : 0;
                if (var17 > 0 && text.charAt(ints[var17 - 1]) != ' ' && text.charAt(ints[var17 - 1]) != '\n') {
                    u_i_j--;
                }

                u_i_k = ints[var17];
                this.um_a_122(g, text, var2, var3 + var17 * (var14 + var15), var4, false);
            }

            u_i_j = -1;
            u_i_k = -1;
            return var16;
        } else {
            return 0;
        }
    }
}
