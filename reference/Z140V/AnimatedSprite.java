import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class AnimatedSprite {
    private static byte[] u_ab_i = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static byte[] u_ab_j = new byte[]{73, 72, 68, 82};
    private static byte[] u_ab_k = new byte[]{80, 76, 84, 69};
    private static byte[] u_ab_l = new byte[]{116, 82, 78, 83};
    private static byte[] u_ab_m = new byte[]{73, 68, 65, 84};
    private static byte[] u_ab_n = new byte[]{8, 3, 0, 0, 0};
    private static byte[] u_ab_o = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    private static byte[] u_ab_p = new byte[]{120, -100, 1};
    private static int[] u_ai_d = new int[256];
    public static boolean u_z_a = false;
    private static boolean u_z_c = false;
    private static int u_i_f = 0;
    private static int u_i_g = 0;
    private int u_i_h = -1;
    private int u_i_i = -1;
    private int u_i_j = -1;
    private static final boolean u_z_d = false;
    private static int[] u_ai_e = null;
    private boolean u_z_e = false;
    private static int u_i_k;
    static int textWidth;
    private static int u_i_l;
    int u_i_b;
    private int u_i_m;
    private int u_i_n;
    private int u_i_o;
    private int u_i_p;
    private boolean u_z_f = false;
    private boolean u_z_g = false;
    private byte[] u_ab_q = null;
    private short[][] u_aas_b;
    private short u_s_b;
    private int u_i_q = -1;
    private int[] u_ai_f = new int[4];
    private static short[] u_as_e;
    private static int u_i_r = -1;
    private static int u_i_s = -1;
    private static int u_i_t = -1;
    private static int u_i_u = -1;
    private static int u_i_v = -1;
    private static int u_i_w = 0;
    static int[] u_ai_a;
    private static byte[] u_ab_r;
    private static int[] u_ai_g;
    private int u_i_x;
    private byte[] u_ab_s;
    private byte[] u_ab_t;
    private short[] u_as_f;
    private short[] u_as_g;
    byte[] u_ab_a;
    byte[] u_ab_b;
    private short[] u_as_h;
    private short[] u_as_i;
    byte[] u_ab_c;
    short[] u_as_a;
    private byte[] u_ab_u;
    private short[] u_as_j;
    private byte[] u_ab_v;
    private short[] u_as_k;
    private byte[] u_ab_w;
    private short[] u_as_l;
    private short[] u_as_m;
    private byte[] u_ab_x;
    byte[] u_ab_d;
    byte[] u_ab_e;
    short[] u_as_b;
    short[] u_as_c;
    private byte[] u_ab_y;
    private byte[] u_ab_z;
    private byte[] u_ab_A;
    short[] u_as_d;
    private byte[] u_ab_B;
    private byte[] u_ab_C;
    private byte[] u_ab_D;
    private short[] u_as_n;
    private short[] u_as_o;
    private byte[] u_ab_E;
    private byte[] u_ab_F;
    byte[] u_ab_f;
    private short[][] u_aas_c;
    byte[] u_ab_g;
    int[] u_ai_b;
    private int u_i_y;
    short[][] u_aas_a;
    int[][] palettes;
    private byte[] u_ab_G;
    int paletteCount;
    private int u_i_z;
    private int u_i_A;
    private boolean u_z_h;
    private boolean u_z_i;
    short u_s_a;
    int u_i_d;
    int u_i_e;
    private Image[][][] u_aaaimage_a;
    private int[][][] u_aaai_a;
    Image[][] u_aaimage_a;
    private Image[] u_aimage_a;
    private int[] u_ai_h;
    private int[] u_ai_i;
    private int[] u_ai_j;
    private int[] u_ai_k;
    private int[] u_ai_l;
    static final int[] u_ai_c = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
    private static int[] u_ai_m = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
    private static int[] u_ai_n = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
    private static int[] u_ai_o = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
    byte[] u_ab_h;
    private int[] u_ai_p;
    private static int u_i_B;
    private static int u_i_C;
    private static int u_i_D;
    private static int u_i_E;
    private static int[] u_ai_q = new int[4];
    private static boolean u_z_j = true;
    static boolean u_z_b = false;

    final void um_a_65() {
        if (DeviceConfig.useShortModuleHotspots) {
            this.u_as_g = null;
            this.u_as_f = null;
        } else {
            this.u_ab_s = null;
            this.u_ab_t = null;
        }

        this.u_ab_a = null;
        this.u_ab_b = null;
        this.u_ab_d = null;
        this.u_ab_c = null;
        this.u_ab_C = null;
        this.u_ab_A = null;
        this.u_as_a = null;
        this.u_ab_u = null;
        this.u_as_j = null;
        this.u_ab_v = null;
        this.u_as_k = null;
        this.u_ab_w = null;
        this.u_as_l = null;
        this.u_as_m = null;
        this.u_ab_x = null;
        this.u_as_d = null;
        this.u_ab_B = null;
        if (this.u_aas_c != null) {
            for (int var0 = 0; var0 < this.u_aas_c.length; var0++) {
                this.u_aas_c[var0] = null;
            }

            this.u_aas_c = null;
        }

        if (DeviceConfig.useArgbIntPixelBuffer && this.palettes != null) {
            for (int var1 = 0; var1 < this.palettes.length; var1++) {
                this.palettes[var1] = null;
            }

            this.palettes = null;
        }

        AnimatedSprite var2 = this;
        if (this.u_aaimage_a != null) {
            for (int var3 = 0; var3 < var2.u_aaimage_a.length; var3++) {
                var2.u_aaimage_a[var3] = null;
            }

            var2.u_aaimage_a = null;
        }

        this.u_aimage_a = null;
        this.u_ai_h = null;
        this.u_ai_i = null;
        this.u_ai_j = null;
        this.u_ai_k = null;
        this.u_ai_l = null;
    }

    final void um_a_197(byte[] bytes, int var1) {
        Object obj = null;
        boolean var3 = true;
        int var4 = 16777215;
        var1 = 0;
        bytes = bytes;
        if (bytes != null) {
            try {
                if (u_z_j) {
                    System.gc();
                }

                var1++;
                int var5 = ++var1;
                var1++;
                this.u_i_y = (bytes[var5] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
                byte[] bytes2 = bytes;
                int var7 = var1;
                AnimatedSprite var8 = this;
                this.u_i_x = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                if (var8.u_i_x > 0) {
                    if (DeviceConfig.useShortModuleHotspots && (!DeviceConfig.usePerSpriteFeatureFlags || (var8.u_i_y & 32) != 0)) {
                        var8.u_as_f = new short[var8.u_i_x];
                        var8.u_as_g = new short[var8.u_i_x];
                    }

                    var8.u_ab_a = new byte[var8.u_i_x];
                    var8.u_ab_b = new byte[var8.u_i_x];
                    int var9 = 0;
                    int var10 = 0;
                    short[][] shorts = null;
                    if (DeviceConfig.hasShapeModules) {
                        var8.u_ab_h = new byte[var8.u_i_x];
                        var8.u_ai_p = new int[var8.u_i_x];
                    }

                    boolean var12 = false;
                    boolean var13 = false;
                    boolean var14 = false;

                    for (int var15 = 0; var15 < var8.u_i_x; var15++) {
                        boolean var16 = false;
                        boolean var17 = false;
                        if (DeviceConfig.hasShapeModules) {
                            if ((bytes2[var7] & 255) == 0) {
                                var7++;
                                var8.u_ab_h[var15] = 0;
                                var12 = false;
                                var13 = true;
                                var14 = true;
                            } else if ((bytes2[var7] & 255) == 255) {
                                var7++;
                                var8.u_ab_h[var15] = 1;
                                var12 = true;
                                var13 = false;
                                var14 = true;
                            } else if ((bytes2[var7] & 255) == 254) {
                                var7++;
                                var8.u_ab_h[var15] = 2;
                                var12 = true;
                                var13 = false;
                                var14 = true;
                            } else if ((bytes2[var7] & 255) == 253) {
                                var7++;
                                var8.u_ab_h[var15] = 5;
                                var12 = false;
                                var13 = false;
                                var14 = true;
                            } else if ((bytes2[var7] & 255) == 252) {
                                var7++;
                                var8.u_ab_h[var15] = 3;
                                var12 = true;
                                var13 = false;
                                var14 = true;
                                var16 = true;
                            } else if ((bytes2[var7] & 255) == 251) {
                                var7++;
                                var8.u_ab_h[var15] = 4;
                                var12 = true;
                                var13 = false;
                                var14 = true;
                                var16 = true;
                            } else if ((bytes2[var7] & 255) == 250) {
                                var7++;
                                var8.u_ab_h[var15] = 6;
                                var12 = true;
                                var13 = false;
                                var14 = false;
                                var17 = true;
                            } else if ((bytes2[var7] & 255) == 249) {
                                var7++;
                                var8.u_ab_h[var15] = 7;
                                var12 = true;
                                var13 = false;
                                var14 = false;
                                var17 = true;
                            }
                        } else if ((bytes2[var7] & 255) == 0) {
                            var7++;
                            var12 = false;
                            var13 = true;
                            var14 = true;
                        }

                        if (DeviceConfig.hasShapeModules && var12) {
                            var8.u_ai_p[var15] = (bytes2[var7++] & 255)
                                + ((bytes2[var7++] & 255) << 8)
                                + ((bytes2[var7++] & 255) << 16)
                                + ((bytes2[var7++] & 255) << 24);
                        }

                        if (var13 && DeviceConfig.useShortModuleHotspots && (!DeviceConfig.usePerSpriteFeatureFlags || (var8.u_i_y & 32) != 0)) {
                            var8.u_as_f[var15] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            var8.u_as_g[var15] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        }

                        if (var14) {
                            var8.u_ab_a[var15] = bytes2[var7++];
                            var8.u_ab_b[var15] = bytes2[var7++];
                        }

                        if (DeviceConfig.hasShapeModules) {
                            if (var16) {
                                if (shorts == null) {
                                    shorts = new short[var8.u_i_x][];
                                }

                                short[] shorts2;
                                (shorts2 = new short[2])[0] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts2[1] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts[var15] = shorts2;
                                var9++;
                                var10 += 2;
                            }

                            if (var17) {
                                if (shorts == null) {
                                    shorts = new short[var8.u_i_x][];
                                }

                                short[] shorts3;
                                (shorts3 = new short[4])[0] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts3[1] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts3[2] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts3[3] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                shorts[var15] = shorts3;
                                var9++;
                                var10 += 4;
                            }
                        }
                    }

                    if (DeviceConfig.hasShapeModules && var9 > 0) {
                        var8.u_as_h = new short[var10];
                        var8.u_as_i = new short[var9 << 1];
                        int var20 = 0;
                        int var21 = 0;

                        for (short var22 = 0; var22 < var8.u_i_x; var22++) {
                            byte var23;
                            if (var8.u_ab_h[var22] == 3 || var8.u_ab_h[var22] == 4) {
                                var23 = 2;
                            } else if (var8.u_ab_h[var22] != 6 && var8.u_ab_h[var22] != 7) {
                                var23 = -1;
                            } else {
                                var23 = 4;
                            }

                            if (var23 > 0) {
                                var8.u_as_i[var20 << 1] = var22;
                                var8.u_as_i[(var20 << 1) + 1] = (short)(var21);

                                for (int var24 = 0; var24 < var23; var24++) {
                                    var8.u_as_h[var21] = shorts[var22][var24];
                                    var21++;
                                }

                                shorts[var22] = null;
                                var20++;
                            }
                        }
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var25 = this;
                short var26;
                if ((var26 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var25.u_ab_d = new byte[var26];
                    if (DeviceConfig.useShortFrameModuleOffsets) {
                        var25.u_as_b = new short[var26];
                        var25.u_as_c = new short[var26];
                    } else {
                        var25.u_ab_y = new byte[var26];
                        var25.u_ab_z = new byte[var26];
                    }

                    var25.u_ab_e = new byte[var26];

                    for (int var27 = 0; var27 < var26; var27++) {
                        var25.u_ab_d[var27] = bytes2[var7++];
                        if (DeviceConfig.useShortFrameModuleOffsets) {
                            if (DeviceConfig.usePerSpriteFeatureFlags && (var25.u_i_y & 1024) == 0) {
                                var25.u_as_b[var27] = bytes2[var7++];
                                var25.u_as_c[var27] = bytes2[var7++];
                            } else {
                                var25.u_as_b[var27] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                var25.u_as_c[var27] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            }
                        } else {
                            var25.u_ab_y[var27] = bytes2[var7++];
                            var25.u_ab_z[var27] = bytes2[var7++];
                        }

                        var25.u_ab_e[var27] = bytes2[var7++];
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var28 = this;
                if (DeviceConfig.hasFrameRects && (var28.u_i_y & 32768) != 0) {
                    var26 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                    if ((var28.u_i_y & 1024) == 0) {
                        var28.u_ab_w = new byte[var26 << 2];
                        System.arraycopy(bytes2, var7, var28.u_ab_w, 0, var26 << 2);
                        var7 += var26 << 2;
                    } else {
                        var28.u_as_l = new short[var26 << 2];
                        var7 = um_a_204(bytes2, var7, var28.u_as_l, 0, var26 << 2, false);
                    }
                }

                if ((var26 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var28.u_ab_c = new byte[var26];
                    var28.u_as_a = new short[var26];
                    if (DeviceConfig.hasFrameRects && (var28.u_i_y & 32768) != 0) {
                        var28.u_as_m = new short[var26 + 1];
                    }

                    short var29 = 0;

                    for (int var30 = 0; var30 < var26; var30++) {
                        var28.u_ab_c[var30] = bytes2[var7++];
                        var28.u_as_a[var30] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                        if (DeviceConfig.hasFrameRects && (var28.u_i_y & 32768) != 0 && (var28.u_i_y & 32768) != 0) {
                            var28.u_as_m[var30] = var29;
                            var29 = (short)(var29 + bytes2[var7++]);
                        }
                    }

                    if (DeviceConfig.hasFrameRects && (var28.u_i_y & 32768) != 0) {
                        var28.u_as_m[var28.u_as_m.length - 1] = var29;
                    }

                    if (!DeviceConfig.alwaysPrecomputeFrameBounds && (var28.u_i_y & 4096) == 0) {
                        if (DeviceConfig.hasPrecomputedFrameBounds) {
                            int var31 = var26 << 2;
                            if ((var28.u_i_y & 1024) == 0) {
                                var28.u_ab_u = new byte[var31];

                                for (int var32 = 0; var32 < var31; var32++) {
                                    var28.u_ab_u[var32] = bytes2[var7++];
                                }
                            } else {
                                var28.u_as_j = new short[var31];

                                for (int var33 = 0; var33 < var31; var33++) {
                                    var28.u_as_j[var33] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                }
                            }
                        } else if ((var28.u_i_y & 1024) == 0) {
                            var7 += var26 << 2;
                        } else {
                            var7 += var26 << 3;
                        }
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var34 = this;
                if ((var26 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var34.u_ab_C = new byte[var26];
                    var34.u_ab_D = new byte[var26];
                    if (DeviceConfig.useShortAnimationFrameOffsets) {
                        var34.u_as_n = new short[var26];
                        var34.u_as_o = new short[var26];
                    } else {
                        var34.u_ab_E = new byte[var26];
                        var34.u_ab_F = new byte[var26];
                    }

                    var34.u_ab_f = new byte[var26];

                    for (int var35 = 0; var35 < var26; var35++) {
                        var34.u_ab_C[var35] = bytes2[var7++];
                        var34.u_ab_D[var35] = bytes2[var7++];
                        if (DeviceConfig.useShortAnimationFrameOffsets) {
                            if (DeviceConfig.usePerSpriteFeatureFlags && (var34.u_i_y & 262144) == 0) {
                                var34.u_as_n[var35] = bytes2[var7++];
                                var34.u_as_o[var35] = bytes2[var7++];
                            } else {
                                var34.u_as_n[var35] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                var34.u_as_o[var35] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            }
                        } else {
                            var34.u_ab_E[var35] = bytes2[var7++];
                            var34.u_ab_F[var35] = bytes2[var7++];
                        }

                        var34.u_ab_f[var35] = bytes2[var7++];
                    }
                }

                var1 = var7;
                bytes2 = bytes;
                var7 = var1;
                AnimatedSprite var36 = this;
                if ((var26 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8))) > 0) {
                    var36.u_ab_A = new byte[var26];
                    var36.u_as_d = new short[var26];

                    for (int var37 = 0; var37 < var26; var37++) {
                        var36.u_ab_A[var37] = bytes2[var7++];
                        var36.u_as_d[var37] = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                    }
                }

                var1 = var7;
                if (this.u_i_x <= 0) {
                    if (u_z_j) {
                        System.gc();
                    }
                } else {
                    if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.u_i_y & 16777216) != 0)) {
                        int var38 = 1;
                        bytes2 = bytes;
                        var7 = var1;
                        AnimatedSprite var39 = this;
                        if ((!DeviceConfig.usePerSpriteFeatureFlags || (var39.u_i_y & 16777216) != 0) && var7 < bytes2.length) {
                            short var40 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            var39.paletteCount = bytes2[var7++] & 255;
                            var39.u_i_z = bytes2[var7++] & 255;
                            if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var39.u_i_z == 0) {
                                var39.u_i_z = 256;
                            }

                            if (var39.palettes == null) {
                                var39.palettes = new int[DeviceConfig.maxPaletteCount][];
                            }

                            for (int var41 = 0; var41 < var39.paletteCount; var41++) {
                                var39.palettes[var41] = new int[var39.u_i_z];
                                if (DeviceConfig.supportsPaletteArgb8888 && var40 == -30584) {
                                    for (int var42 = 0; var42 < var39.u_i_z; var42++) {
                                        int var43;
                                        if ((
                                                (
                                                        var43 = (bytes2[var7++] & 255)
                                                            + ((bytes2[var7++] & 255) << 8)
                                                            + ((bytes2[var7++] & 255) << 16)
                                                            + ((bytes2[var7++] & 255) << 24)
                                                    )
                                                    & 0xFF000000
                                            )
                                            != -16777216) {
                                            var39.u_z_h = true;
                                            if ((var43 & 0xFF000000) != 0) {
                                                var39.u_z_i = true;
                                            }
                                        }

                                        var39.palettes[var41][var42] = var43;
                                    }
                                } else if (DeviceConfig.supportsPaletteArgb1555 && var40 == 21781) {
                                    for (int var44 = 0; var44 < var39.u_i_z; var44++) {
                                        short var45 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                        int var46 = -16777216;
                                        if ((var45 & '耀') != 32768) {
                                            var46 = 0;
                                            var39.u_z_h = true;
                                        }

                                        int var47;
                                        if ((var47 = var46 | (var45 & 31744) << 9 | (var45 & 992) << 6 | (var45 & 31) << 3) == 16253176) {
                                            var47 = 16711935;
                                        }

                                        var39.palettes[var41][var44] = var47;
                                    }
                                }
                            }

                            var39.u_s_a = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            if (DeviceConfig.supportsPixelCodecIndexRun && (var39.u_s_a == 25840 || var39.u_s_a == -22976)) {
                                int var48 = var39.u_i_z - 1;
                                var39.u_i_d = 1;

                                for (var39.u_i_e = 0; var48 != 0; var39.u_i_e++) {
                                    var48 >>= 1;
                                    var39.u_i_d <<= 1;
                                }

                                var39.u_i_d--;
                            }

                            if (var39.u_i_x > 0) {
                                var39.u_ai_b = new int[var39.u_i_x];
                                int var49 = 0;
                                int var50 = var7;

                                for (int var51 = 0; var51 < var39.u_i_x; var51++) {
                                    int var52;
                                    if ((var39.u_i_y & 128) != 0) {
                                        var52 = (bytes2[var7++] & 255)
                                            + ((bytes2[var7++] & 255) << 8)
                                            + ((bytes2[var7++] & 255) << 16)
                                            + ((bytes2[var7++] & 255) << 24);
                                    } else {
                                        var52 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                    }

                                    var39.u_ai_b[var51] = var49;
                                    var49 += var52;
                                    var7 += var52;
                                }

                                var7 = var50;
                                var39.u_ab_g = new byte[var49];

                                for (int var53 = 0; var53 < var39.u_i_x; var53++) {
                                    if ((var39.u_i_y & 128) != 0) {
                                        var50 = (bytes2[var7++] & 255)
                                            + ((bytes2[var7++] & 255) << 8)
                                            + ((bytes2[var7++] & 255) << 16)
                                            + ((bytes2[var7++] & 255) << 24);
                                    } else {
                                        var50 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                                    }

                                    var38 = var53;
                                    System.arraycopy(bytes2, var7, var39.u_ab_g, var39.u_ai_b[var38], var50);
                                    var7 += var50;
                                }
                            }
                        }

                        var1 = var7;
                    }

                    if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.u_i_y & 536870912) != 0)) {
                        bytes2 = bytes;
                        var7 = var1;
                        AnimatedSprite var54 = this;
                        if (!DeviceConfig.usePerSpriteFeatureFlags || (var54.u_i_y & 536870912) != 0) {
                            int var55;
                            if ((var54.u_i_y & 128) != 0) {
                                var55 = (bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8) + ((bytes2[var7++] & 255) << 16) + ((bytes2[var7++] & 255) << 24);
                            } else {
                                var55 = (short)((bytes2[var7++] & 255) + ((bytes2[var7++] & 255) << 8));
                            }

                            var54.u_ab_g = new byte[var55];
                            System.arraycopy(bytes2, var7, var54.u_ab_g, 0, var55);
                            var7 += var55;
                            var54.paletteCount = bytes2[var7++] & 255;
                            var54.u_i_z = bytes2[var7++] & 255;
                            if (var54.u_i_z == 0) {
                                var54.u_i_z = 256;
                            }

                            int var56 = var54.u_i_z * 3 + 4;
                            int var57 = var54.u_i_z + 4;
                            int var58 = var56 + var57;
                            var54.u_ab_G = new byte[var54.paletteCount * var58];
                            System.arraycopy(var54.u_ab_g, 41, var54.u_ab_G, 0, var56);
                            System.arraycopy(var54.u_ab_g, var56 + 41 + 8, var54.u_ab_G, var56, var57);
                            System.arraycopy(bytes2, var7, var54.u_ab_G, var58, (var54.paletteCount - 1) * var58);
                            var7 += (var54.paletteCount - 1) * var58;
                        }
                    }

                    int var59;
                    if (DeviceConfig.hasPrecomputedFrameBounds
                        && (DeviceConfig.alwaysPrecomputeFrameBounds || (this.u_i_y & 4096) != 0)
                        && (var59 = this.um_a_64()) > 0) {
                        var1 = 0;
                        if ((this.u_i_y & 1024) == 0) {
                            this.u_ab_u = new byte[var59 << 2];

                            for (int var60 = 0; var60 < var59; var60++) {
                                this.um_a_211(u_ai_q, var60, 0, 0, 0);
                                this.u_ab_u[var1++] = (byte)u_ai_q[0];
                                this.u_ab_u[var1++] = (byte)u_ai_q[1];
                                this.u_ab_u[var1++] = (byte)(u_ai_q[2] - u_ai_q[0]);
                                this.u_ab_u[var1++] = (byte)(u_ai_q[3] - u_ai_q[1]);
                            }
                        } else {
                            this.u_as_j = new short[var59 << 2];

                            for (int var61 = 0; var61 < var59; var61++) {
                                this.um_a_211(u_ai_q, var61, 0, 0, 0);
                                this.u_as_j[var1++] = (short)u_ai_q[0];
                                this.u_as_j[var1++] = (short)u_ai_q[1];
                                this.u_as_j[var1++] = (short)(u_ai_q[2] - u_ai_q[0]);
                                this.u_as_j[var1++] = (short)(u_ai_q[3] - u_ai_q[1]);
                            }
                        }
                    }

                    if (u_z_j) {
                        System.gc();
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    final void um_b_224() {
        if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.u_i_y & 536870912) != 0)) {
            this.u_ab_G = null;
        }

        this.u_ab_G = null;
        this.u_aas_a = null;
        this.palettes = null;
        this.u_ab_g = null;
        this.u_ai_b = null;
        if (u_z_j) {
            System.gc();
        }
    }

    final int um_a_78(int var0, int var1) {
        return this.u_ab_D[this.u_as_d[var0] + var1] & 0xFF;
    }

    final int um_a_68(int var0) {
        return this.u_ab_A[var0] & 0xFF;
    }

    private int um_h_325(int var0) {
        return this.u_ab_c[var0] & 0xFF;
    }

    final int um_b_226(int var0) {
        return this.u_ab_a[var0] & 0xFF;
    }

    final int um_c_262(int var0) {
        return this.u_ab_b[var0] & 0xFF;
    }

    final int um_d_283(int var0) {
        return DeviceConfig.useShortAnimationFrameOffsets ? this.u_as_n[var0] : this.u_ab_E[var0];
    }

    final int um_e_300(int var0) {
        return DeviceConfig.useShortAnimationFrameOffsets ? this.u_as_o[var0] : this.u_ab_F[var0];
    }

    private int um_i_333(int var0) {
        return DeviceConfig.useShortFrameModuleOffsets ? this.u_as_b[var0] : this.u_ab_y[var0];
    }

    private int um_j_340(int var0) {
        return DeviceConfig.useShortFrameModuleOffsets ? this.u_as_c[var0] : this.u_ab_z[var0];
    }

    final int um_f_309(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.u_i_y & 1024) == 0 ? this.u_ab_u[(var0 << 2) + 2] & 0xFF : this.u_as_j[(var0 << 2) + 2] & 65535;
        }

        this.um_a_211(u_ai_q, var0, 0, 0, 0);
        return u_ai_q[2] - u_ai_q[0];
    }

    final int um_g_317(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.u_i_y & 1024) == 0 ? this.u_ab_u[(var0 << 2) + 3] & 0xFF : this.u_as_j[(var0 << 2) + 3] & 65535;
        }

        this.um_a_211(u_ai_q, var0, 0, 0, 0);
        return u_ai_q[3] - u_ai_q[1];
    }

    final int um_b_231(int var0, int var1) {
        return this.um_i_333(this.u_as_a[var0] + var1);
    }

    final int um_c_267(int var0, int var1) {
        return this.um_j_340(this.u_as_a[var0] + var1);
    }

    final int um_d_287(int var0, int var1) {
        var0 = this.u_as_d[var0] + var1;
        return this.u_ab_C[var0] & 0xFF;
    }

    final void um_a_211(int[] ints, int var1, int var2, int var3, int var4) {
        u_i_B = Integer.MAX_VALUE;
        u_i_C = Integer.MAX_VALUE;
        u_i_D = Integer.MIN_VALUE;
        u_i_E = Integer.MIN_VALUE;
        u_i_w = 1;
        this.um_a_169(null, var1, 0, 0, 0, 0, 0);
        u_i_w = 0;
        ints[0] = u_i_B;
        ints[1] = u_i_C;
        ints[2] = u_i_D;
        ints[3] = u_i_E;
    }

    final Object um_a_69(int var0) {
        return var0 >= 0 && var0 < this.paletteCount && this.palettes != null && var0 < this.palettes.length ? this.palettes[var0] : null;
    }

    final int um_a_64() {
        return this.u_ab_c == null ? 0 : this.u_ab_c.length;
    }

    private boolean um_a_74(int var0) {
        return this.u_ai_b == null ? false : this.u_ab_g != null;
    }

    final void um_a_114(int var0, int var1, int[] ints, int var3) {
        if (DeviceConfig.hasFrameRects && this.u_as_m != null && ints != null) {
            int var4 = this.u_as_m[var0];
            int var5;
            if ((var5 = (var5 = this.u_as_m[var0 + 1]) - var4) > 0 && var1 < var5) {
                var4 = var4 + var1 << 2;
                if (!DeviceConfig.useShortFrameModuleOffsets || (this.u_i_y & 1024) == 0) {
                    if (this.u_ab_w != null) {
                        ints[0] = this.u_ab_w[var4];
                        ints[1] = this.u_ab_w[var4 + 1];
                        ints[2] = this.u_ab_w[var4 + 2] & 255;
                        ints[3] = this.u_ab_w[var4 + 3] & 255;
                    }

                    return;
                }

                if (this.u_as_l == null) {
                    return;
                }

                ints[0] = this.u_as_l[var4];
                ints[1] = this.u_as_l[var4 + 1];
                ints[2] = this.u_as_l[var4 + 2] & '\uffff';
                ints[3] = this.u_as_l[var4 + 3] & '\uffff';
            } else {
                ints[0] = 0;
                ints[1] = 0;
                ints[2] = 0;
                ints[3] = 0;
            }
        }
    }

    public static int[] um_a_206(int[] ints) {
        if (ints != null && ints == u_ai_a) {
            if (ints != null && ints == u_ai_g) {
                return null;
            }

            if (u_ai_g == null) {
                if (DeviceConfig.spriteSecondaryScratchBufferSize > 0) {
                    u_ai_g = new int[DeviceConfig.spriteSecondaryScratchBufferSize];
                } else {
                    u_ai_g = new int[DeviceConfig.spriteScratchBufferSize];
                }
            }

            return u_ai_g;
        } else {
            if (u_ai_a == null) {
                u_ai_a = new int[DeviceConfig.spriteScratchBufferSize];
            }

            return u_ai_a;
        }
    }

    final void um_a_130(int var0, int[] ints) {
        this.palettes[1] = ints;
    }

    final void um_a_170(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (DeviceConfig.maybeUseParallelFrameModuleArrays) {
            var1 = this.u_as_d[var1] + var2;
            var2 = this.u_ab_C[var1] & 255;
            var6 = this.um_d_283(var1);
            var7 = this.um_e_300(var1);
            int var8 = this.u_ab_f[var1] & 15;
            if ((var5 & 1) != 0) {
                var8 = u_ai_m[var8 & 7] | var8 & -8;
                var6 = -var6;
            }

            if ((var5 & 2) != 0) {
                var8 = u_ai_n[var8 & 7] | var8 & -8;
                var7 = -var7;
            }

            if ((var5 & 4) != 0) {
                var8 = u_ai_o[var8 & 7] | var8 & -8;
                var1 = var6;
                var6 = -var7;
                var7 = var1;
            }

            this.um_a_169(g, var2, var3 + var6, var4 + var7, var8, 0, 0);
        } else {
            var1 = this.u_as_d[var1] + var2;
            var2 = this.u_ab_C[var1] & 255;
            if (DeviceConfig.usePrerenderedFlipVariants) {
                if ((var5 & 1) != 0) {
                    var6 = 0 + this.um_d_283(var1);
                } else {
                    var6 = 0 - this.um_d_283(var1);
                }

                if ((var5 & 2) != 0) {
                    var7 = 0 + this.um_e_300(var1);
                } else {
                    var7 = 0 - this.um_e_300(var1);
                }
            } else {
                var6 = 0 - this.um_d_283(var1);
                var7 = 0 - this.um_e_300(var1);
            }

            this.um_a_169(g, var2, var3 - var6, var4 - var7, var5 ^ this.u_ab_f[var1] & 15, var6, var7);
        }
    }

    final void um_a_169(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7;
        if ((var7 = this.um_h_325(var1)) > 0) {
            for (int var8 = 0; var8 < var7; var8++) {
                this.um_b_256(g, var1, var8, var2, var3, var4, var5, var6);
            }
        }
    }

    private void um_b_256(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var1 = this.u_as_a[var1] + var2;
        var2 = this.u_ab_e[var1] & 255;
        var6 = this.u_ab_d[var1] & 255;
        int var8 = 0;
        int var9 = 0;
        var8 = this.um_b_226(var6);
        var9 = this.um_c_262(var6);
        int var10;
        if (DeviceConfig.maybeUseParallelFrameModuleArrays) {
            var10 = this.um_i_333(var1);
            var1 = this.um_j_340(var1);
            if ((var2 & 4) != 0) {
                var7 = var8;
                var8 = var9;
                var9 = var7;
            }

            if ((var5 & 1) != 0) {
                var2 = u_ai_m[var2 & 7] | var2 & -8;
                var10 = -var10 - var8;
            }

            if ((var5 & 2) != 0) {
                var2 = u_ai_n[var2 & 7] | var2 & -8;
                var1 = -var1 - var9;
            }

            if ((var5 & 4) != 0) {
                var2 = u_ai_o[var2 & 7] | var2 & -8;
                var7 = var10;
                var10 = -var1 - var9;
                var1 = var7;
            }
        } else {
            if (((var2 ^= var5) & 4) != 0) {
                var7 = var8;
                var8 = var9;
                var9 = var7;
            }

            if (DeviceConfig.usePrerenderedFlipVariants) {
                if ((var5 & 1) != 0) {
                    var10 = -(this.um_i_333(var1) + var8);
                } else {
                    var10 = this.um_i_333(var1);
                }

                if ((var5 & 2) != 0) {
                    var1 = -(this.um_j_340(var1) + var9);
                } else {
                    var1 = this.um_j_340(var1);
                }
            } else {
                var10 = this.um_i_333(var1);
                var1 = this.um_j_340(var1);
            }
        }

        var3 += var10;
        var4 += var1;
        int var11 = var2 & 15;
        int var12 = var4;
        var2 = var3;
        var1 = var6;
        g = g;
        AnimatedSprite var13 = this;
        var5 = this.um_b_226(var1);
        var6 = var13.um_c_262(var1);
        var7 = var5;
        var10 = var6;
        if ((var11 & 4) != 0) {
            var5 = var6;
            var6 = var7;
        }

        if (DeviceConfig.hasShapeModules && var13.u_ab_h[var1] != 0 && g != null) {
            g.setColor(var13.u_ai_p[var1]);
            switch (var13.u_ab_h[var1]) {
                case 1:
                    GameEngine.um_d_292(var2, var12, --var5, --var6);
                    break;
                case 2:
                    if ((var13.u_ai_p[var1] & 0xFF000000) != -16777216 && (var13.u_ai_p[var1] & 0xFF000000) != 0) {
                        GameEngine.um_d_285(var13.u_ai_p[var1]);
                        GameEngine.fillRectTranslucent(g, var2, var12, var5, var6);
                    } else {
                        GameEngine.um_c_278(g, var2, var12, var5, var6);
                    }
                    break;
                case 3:
                case 4:
                    if ((var8 = var13.um_k_347(var1)) != -1) {
                        var9 = var13.u_as_h[var8];
                        int var14 = var13.u_as_h[var8 + 1];
                        if ((var11 & 1) != 0) {
                            var9 = 90 - var9;
                        }

                        if ((var11 & 2) != 0) {
                            var9 = -var9;
                            var14 = -var14;
                        }

                        if ((var11 & 4) != 0) {
                            var9 -= 90;
                        }

                        if (var13.u_ab_h[var1] == 3) {
                            g.drawArc(var2, var12, var5, var6, var9, var14);
                            return;
                        }

                        g.fillArc(var2, var12, var5, var6, var9, var14);
                    }
                    break;
                case 5:
                default:
                    return;
                case 6:
                case 7:
                    if ((var8 = var13.um_k_347(var1)) == -1) {
                        return;
                    }

                    short var15 = var13.u_as_h[var8];
                    short var16 = var13.u_as_h[var8 + 1];
                    short var17 = var13.u_as_h[var8 + 2];
                    short var18 = var13.u_as_h[var8 + 3];
                    if (var13.u_ab_h[var1] != 6) {
                        g.fillTriangle(var2, var12, var2 + var15, var12 + var16, var2 + var17, var12 + var18);
                        return;
                    }

                    g.drawLine(var2, var12, var2 + var15, var12 + var16);
                    g.drawLine(var2 + var15, var12 + var16, var2 + var17, var12 + var18);
                    g.drawLine(var2, var12, var2 + var17, var12 + var18);
            }
        } else {
            if (DeviceConfig.trackBoundsInBoundsMode && u_i_w == 1) {
                if (var2 < u_i_B) {
                    u_i_B = var2;
                }

                if (var12 < u_i_C) {
                    u_i_C = var12;
                }

                if (var2 + var5 > u_i_D) {
                    u_i_D = var2 + var5;
                }

                if (var12 + var6 > u_i_E) {
                    u_i_E = var12 + var6;
                }

                return;
            }

            if (var5 <= 0 || var6 <= 0) {
                return;
            }

            if (GameEngine.um_a_166(g)) {
                var8 = GameEngine.um_a_164(g);
                var9 = GameEngine.um_b_253(g);
                int var19 = GameEngine.um_c_276(g);
                int var20 = GameEngine.um_d_295(g);
                if (var2 + var5 < var8 || var12 + var6 < var9 || var2 >= var8 + var19 || var12 >= var9 + var20) {
                    return;
                }
            }

            int[] ints = null;
            Image image = null;
            if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (var13.u_i_y & 536870912) != 0)) {
                if ((var11 & 4) != 0) {
                    int var23 = var5;
                    var5 = var6;
                    var6 = var23;
                }

                if (!DeviceConfig.usePerSpriteFeatureFlags || (var13.u_i_y & 536870912) != 0) {
                    if (var13.u_aaimage_a == null || var13.u_aaimage_a[var13.u_i_A] == null) {
                        var13.um_a_85(var13.u_i_A, 0, 0, 0);
                    }

                    short var24 = 0;
                    short var25 = 0;
                    if (DeviceConfig.useShortModuleHotspots && (!DeviceConfig.usePerSpriteFeatureFlags || (var13.u_i_y & 32) != 0)) {
                        var24 = var13.u_as_f[var1];
                        var25 = var13.u_as_g[var1];
                    }

                    image = var13.u_aaimage_a[var13.u_i_A][0];
                    int var26 = u_ai_c[var11 & 7];
                    Image image2 = image;
                    if (image2 != null) {
                        g.drawRegion(image, var24, var25, var5, var6, u_ai_c[var11 & 7], var2, var12, 0);
                    }
                }
            }

            if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (var13.u_i_y & 16777224) != 0)) {
                if (var13.u_aaimage_a != null && var13.u_aaimage_a[var13.u_i_A] != null) {
                    image = var13.u_aaimage_a[var13.u_i_A][var1];
                }

                if (var13.u_aaai_a != null && var13.u_aaai_a[var13.u_i_A] != null) {
                    ints = var13.u_aaai_a[var13.u_i_A][var1];
                }

                boolean var28 = var13.u_z_h;
                if (image == null) {
                    int[] ints2 = ints;
                    if (ints == null) {
                        ints2 = var13.um_a_76(var1);
                    }

                    if (ints2 == null) {
                        return;
                    }

                    if (DeviceConfig.maybeUseRgbFrameDrawPath || GameEngine.u_z_i && (GameEngine.u_i_m2 & 3552) != 0) {
                        if (GameEngine.u_z_i && (GameEngine.u_i_m2 & 3552) != 0) {
                            if ((ints2 = GameEngine.um_a_177(g, ints2, var2, var12, var7, var10, var11, var28, var13.u_z_i)) == null) {
                                return;
                            }

                            var28 = GameEngine.u_z_j;
                            var5 = GameEngine.u_i_aU;
                            var6 = GameEngine.u_i_n2;
                            var11 = 0;
                            var7 = var5;
                            var10 = var6;
                        }

                        if (!DeviceConfig.maybeUseLazyFrameImageCache || var13.u_i_h < 0) {
                            GameEngine.um_a_176(g, ints2, 0, var7, var2, var12, var7, var10, var28, var28, var11);
                            return;
                        }

                        if (var13.u_aaimage_a == null) {
                            var13.u_aaimage_a = new Image[var13.paletteCount][];

                            for (int var30 = 0; var30 < var13.paletteCount; var30++) {
                                var13.u_aaimage_a[var30] = new Image[var13.u_i_x];
                            }
                        }

                        Image image3;
                        if ((var11 & 4) != 0) {
                            image3 = GameEngine.createRgbImage(ints2, var6, var5, var13.u_z_h);
                        } else {
                            image3 = GameEngine.createRgbImage(ints2, var5, var6, var13.u_z_h);
                        }

                        var13.um_a_118(var1, image3);
                        int var32 = u_ai_c[var11 & 7];
                        boolean var33 = false;
                        var33 = false;
                        Image image4 = image3;
                        if (image4 == null) {
                            return;
                        }

                        if (u_ai_c[var11 & 7] == 0) {
                            g.drawImage(image3, var2, var12, 0);
                        } else {
                            if ((var11 & 4) == 0) {
                                g.drawRegion(image3, 0, 0, var5, var6, u_ai_c[var11 & 7], var2, var12, 0);
                                return;
                            }

                            g.drawRegion(image3, 0, 0, var6, var5, u_ai_c[var11 & 7], var2, var12, 0);
                        }

                        return;
                    }

                    if ((var11 & 4) != 0) {
                        image = GameEngine.createRgbImage(ints2, var6, var5, var13.u_z_h);
                    } else {
                        image = GameEngine.createRgbImage(ints2, var5, var6, var13.u_z_h);
                    }
                }

                if (GameEngine.u_z_i && (GameEngine.u_i_m2 & 3552) != 0) {
                    int[] ints3;
                    if ((ints3 = GameEngine.applyImageEffectsToImage(g, image, var2, var12, var7, var10, var11, var28, var13.u_z_i)) != null) {
                        var28 = GameEngine.u_z_j;
                        var5 = GameEngine.u_i_aU;
                        var6 = GameEngine.u_i_n2;
                        var7 = var5;
                        var10 = var6;
                        boolean var36 = var28;
                        var5 = var10;
                        var4 = var7;
                        var1 = var7;
                        int[] ints4 = ints3;
                        GameEngine.um_a_176(g, ints4, 0, var1, var2, var12, var4, var5, var36, true, 0);
                        return;
                    }
                } else {
                    var5 = image.getWidth();
                    var6 = image.getHeight();
                    var13.um_a_118(var1, image);
                    int var38 = u_ai_c[var11 & 7];
                    boolean var39 = false;
                    var39 = false;
                    Image image5 = image;
                    if (image5 != null) {
                        if (u_ai_c[var11 & 7] == 0) {
                            g.drawImage(image, var2, var12, 0);
                            return;
                        }

                        g.drawRegion(image, 0, 0, var5, var6, u_ai_c[var11 & 7], var2, var12, 0);
                    }
                }
            }
        }
    }

    final void um_a_85(int var0, int var1, int var2, int var3) {
        this.um_b_229(var0);
        if (this.u_i_x != 0) {
            if (var2 == -1) {
                var2 = this.u_i_x - 1;
            }

            if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.u_i_y & 16777224) != 0)) {
                if (var3 >= 0) {
                    for (int var4 = var1; var4 <= var2; var4++) {
                        this.u_aaimage_a[var0][var4] = this.u_aaimage_a[var3][var4];
                    }
                } else {
                    var3 = this.u_i_A;
                    this.u_i_A = var0;
                    if (u_z_j) {
                        System.gc();
                    }

                    for (int var5 = var1; var5 <= var2; var5++) {
                        if (!DeviceConfig.hasShapeModules || this.u_ab_h[var5] == 0) {
                            int var6 = this.um_b_226(var5);
                            int var7 = this.um_c_262(var5);
                            int[] ints;
                            if (var6 > 0 && var7 > 0 && (ints = this.um_a_76(var5)) != null) {
                                int var9 = var5;
                                int var10 = var0;
                                int var11 = var7;
                                int var12 = var6;
                                int[] ints2 = ints;
                                AnimatedSprite var14 = this;
                                int var15 = var12 * var11;
                                boolean var16 = false;

                                for (int var17 = 0; var17 < var15; var17++) {
                                    if ((ints2[var17] & 0xFF000000) != -16777216) {
                                        var16 = true;
                                        break;
                                    }
                                }

                                var14.u_aaimage_a[var10][var9] = GameEngine.createRgbImage(ints2, var12, var11, var16);
                            }
                        }
                    }

                    if (u_z_j) {
                        System.gc();
                    }

                    this.u_i_A = var3;
                }
            }

            if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.u_i_y & 536870912) != 0)) {
                try {
                    if (this.u_aaimage_a[var0] == null) {
                        this.u_aaimage_a[var0] = new Image[1];
                    }

                    var1 = this.u_i_z * 3 + 4;
                    var2 = this.u_i_z + 4;
                    boolean var18 = false;
                    byte[] bytes = this.u_ab_g;
                    System.arraycopy(this.u_ab_G, var0 * (var1 + var2), bytes, 41, var1);
                    System.arraycopy(this.u_ab_G, var0 * (var1 + var2) + var1, bytes, var1 + 41 + 8, var2);
                    this.u_aaimage_a[var0][0] = GameEngine.um_a_200(this.u_ab_g, 0, bytes.length);
                } catch (Exception e) {
                    new StringBuffer().append("exception ").append(e);
                }
            }

            if (u_z_j) {
                System.gc();
            }
        }
    }

    final void um_a_82(int var0, int var1, int var2) {
        boolean var3 = u_z_j;
        if (u_z_j) {
            System.gc();
            u_z_j = false;
        }

        int var4 = this.um_h_325(var1);

        for (int var5 = 0; var5 < var4; var5++) {
            int var6 = var5;
            int var7 = var1;
            AnimatedSprite var8 = this;
            int var9 = this.u_as_a[var7] + var6;
            var9 = var8.u_ab_d[var9] & 255;
            var6 = var0;
            var7 = var9;
            var8 = this;
            if ((
                    this.u_aaimage_a != null
                            && var6 >= 0
                            && var6 < var8.u_aaimage_a.length
                            && var8.u_aaimage_a[var6] != null
                            && var7 >= 0
                            && var7 < var8.u_aaimage_a[var6].length
                        ? var8.u_aaimage_a[var6][var7]
                        : (
                            var8.u_aaaimage_a != null
                                    && var6 >= 0
                                    && var6 < var8.u_aaaimage_a.length
                                    && var8.u_aaaimage_a[var6] != null
                                    && var7 >= 0
                                    && var7 < var8.u_aaaimage_a[var6].length
                                ? var8.u_aaaimage_a[var6][var7][0]
                                : null
                        )
                )
                == null) {
                this.um_a_85(var0, var9, var9, -1);
            }
        }

        u_z_j = var3;
        if (var3) {
            System.gc();
        }
    }

    private void um_b_229(int var0) {
        if (this.u_aaimage_a == null) {
            this.u_aaimage_a = new Image[this.paletteCount][];
        }

        if (this.u_aaimage_a[var0] == null) {
            this.u_aaimage_a[var0] = new Image[this.u_i_x];
        }
    }

    final void um_c_260() {
    }

    private int um_k_347(int var0) {
        if (this.u_as_i != null) {
            for (byte var1 = 0; var1 < this.u_as_i.length; var1 += 2) {
                if (this.u_as_i[var1] == var0) {
                    return this.u_as_i[var1 + 1];
                }
            }
        }

        return -1;
    }

    private void um_a_118(int var0, Object obj) {
        if (DeviceConfig.maybeUseLazyFrameImageCache && this.u_i_h >= 0) {
            if (this.u_aaimage_a[this.u_i_A][var0] != null) {
                return;
            }

            int var2 = ((int[])null)[this.u_i_h];
            short var3 = (short)((var0 & 1023) + (this.u_i_A << 10));
            ((short[])null)[var2] = var3;
            ((Object[])null)[var2] = this;
            ((int[])null)[this.u_i_h] = (((int[])null)[this.u_i_h] + 1) % ((int[])null)[this.u_i_h];
            this.u_aaimage_a[this.u_i_A][var0] = (Image)obj;
        }
    }

    private int[] um_a_76(int var0) {
        if (DeviceConfig.useArgbIntPixelBuffer && this.um_a_74(var0)) {
            int var1 = var0;
            if (this.um_a_202(this.u_ab_g, this.u_ai_b[var1], this.um_b_226(var0), this.um_c_262(var0))) {
                return u_ai_a;
            }
        }

        return null;
    }

    private boolean um_a_202(byte[] bytes, int var1, int var2, int var3) {
        int var4 = 0;
        var2 *= var3;
        if (DeviceConfig.useArgbIntPixelBuffer) {
            if (u_ai_a == null) {
                u_ai_a = new int[DeviceConfig.spriteScratchBufferSize];
            }
        } else if (u_ab_r == null) {
            u_ab_r = new byte[DeviceConfig.spriteScratchBufferSize];
        }

        int[] ints = null;
        if (DeviceConfig.useArgbIntPixelBuffer) {
            if (this.palettes == null) {
                return false;
            }

            if ((ints = this.palettes[this.u_i_A]) == null) {
                return false;
            }
        }

        int var6 = 0;
        byte var7 = 0;
        if (DeviceConfig.supportsPixelCodecIndexRun && this.u_s_a == 25840) {
            while (var4 < var2) {
                int var8 = bytes[var1++] & 255;
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    var6 = ints[var8 & this.u_i_d];
                } else {
                    var7 = (byte)(var8 & this.u_i_d);
                }

                var8 >>= this.u_i_e;

                while (var8-- >= 0) {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        u_ai_a[var4++] = var6;
                    } else {
                        u_ab_r[var4++] = var7;
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && this.u_s_a == 10225) {
            while (var4 < var2) {
                int var9;
                if ((var9 = bytes[var1++] & 255) > 127) {
                    int var10 = bytes[var1++] & 255;
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var6 = ints[var10];
                    } else {
                        var7 = (byte)var10;
                    }

                    var9 -= 128;

                    while (var9-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            u_ai_a[var4++] = var6;
                        } else {
                            u_ab_r[var4++] = var7;
                        }
                    }
                } else if (DeviceConfig.useArgbIntPixelBuffer) {
                    u_ai_a[var4++] = ints[var9];
                } else {
                    u_ab_r[var4++] = (byte)var9;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && this.u_s_a == 22258) {
            while (var4 < var2) {
                int var11;
                if ((var11 = bytes[var1++] & 255) > 127) {
                    var11 -= 128;

                    while (var11-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            u_ai_a[var4++] = ints[bytes[var1++] & 0xFF];
                        } else {
                            u_ab_r[var4++] = (byte)bytes[var1++];
                        }
                    }
                } else {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var6 = ints[bytes[var1++] & 0xFF];
                    } else {
                        var7 = (byte)bytes[var1++];
                    }

                    while (var11-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            u_ai_a[var4++] = var6;
                        } else {
                            u_ab_r[var4++] = var7;
                        }
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodec4Bpp && this.u_s_a == 5632) {
            int var12;
            var2 = (var12 = var2 + ((var2 & 1) == 0 ? 0 : 2)) >> 1;

            while (--var2 >= 0) {
                byte var13 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    u_ai_a[var4++] = ints[var13 >> 4 & 15];
                    u_ai_a[var4++] = ints[var13 & 15];
                } else {
                    u_ab_r[var4++] = (byte)(var13 >> 4 & 15);
                    u_ab_r[var4++] = (byte)(var13 & 15);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec2Bpp && this.u_s_a == 1024) {
            int var14;
            var2 = (var14 = var2 + ((var2 & 3) == 0 ? 0 : 4)) >> 2;

            while (--var2 >= 0) {
                byte var15 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    u_ai_a[var4++] = ints[var15 >> 6 & 3];
                    u_ai_a[var4++] = ints[var15 >> 4 & 3];
                    u_ai_a[var4++] = ints[var15 >> 2 & 3];
                    u_ai_a[var4++] = ints[var15 & 3];
                } else {
                    u_ab_r[var4++] = (byte)(var15 >> 6 & 3);
                    u_ab_r[var4++] = (byte)(var15 >> 4 & 3);
                    u_ab_r[var4++] = (byte)(var15 >> 2 & 3);
                    u_ab_r[var4++] = (byte)(var15 & 3);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec1Bpp && this.u_s_a == 512) {
            int var16;
            var2 = (var16 = var2 + ((var2 & 7) == 0 ? 0 : 8)) >> 3;

            while (--var2 >= 0) {
                byte var17 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    u_ai_a[var4++] = ints[var17 >> 7 & 1];
                    u_ai_a[var4++] = ints[var17 >> 6 & 1];
                    u_ai_a[var4++] = ints[var17 >> 5 & 1];
                    u_ai_a[var4++] = ints[var17 >> 4 & 1];
                    u_ai_a[var4++] = ints[var17 >> 3 & 1];
                    u_ai_a[var4++] = ints[var17 >> 2 & 1];
                    u_ai_a[var4++] = ints[var17 >> 1 & 1];
                    u_ai_a[var4++] = ints[var17 & 1];
                } else {
                    u_ab_r[var4++] = (byte)(var17 >> 7 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 6 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 5 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 4 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 3 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 2 & 1);
                    u_ab_r[var4++] = (byte)(var17 >> 1 & 1);
                    u_ab_r[var4++] = (byte)(var17 & 1);
                }
            }
        }

        return true;
    }

    final void um_a_215(short[] shorts) {
        if (DeviceConfig.useFrameBasedFont) {
            this.u_s_b = shorts[0];
            this.u_aas_b = new short[this.u_s_b][];
            int var1 = 1;

            for (int var2 = 0; var2 < this.u_s_b; var2++) {
                this.u_aas_b[var2] = new short[2];
                this.u_aas_b[var2][0] = shorts[var1++];
                this.u_aas_b[var2][1] = shorts[var1++];
            }

            int var3 = var1;

            while (var3 < shorts.length) {
                short var4 = shorts[var3++];
                short var5;
                short[] shorts2;
                (shorts2 = new short[((var5 = shorts[var3++]) << 1) + 2])[0] = this.u_aas_b[var4][0];
                shorts2[1] = this.u_aas_b[var4][1];

                for (int var7 = 0; var7 < var5; var7++) {
                    shorts2[(var7 << 1) + 2] = shorts[var3++];
                    shorts2[(var7 << 1) + 3] = shorts[var3++];
                }

                this.u_aas_b[var4] = shorts2;
            }

            AnimatedSprite sprite;
            (sprite = this).u_i_p = -sprite.um_c_267(0, 0);
            int var9 = sprite.um_c_267(0, 1);
            sprite.u_i_b = sprite.u_i_p + var9;
            AnimatedSprite sprite2 = sprite;
            if (DeviceConfig.useFrameBasedFont) {
                sprite2.u_i_m = sprite2.um_c_267(0, 2) - sprite2.um_c_267(0, 1);
            } else {
                sprite2.u_i_m = sprite2.um_c_262(0) >> 1;
            }

            AnimatedSprite sprite3 = sprite;
            if (DeviceConfig.useFrameBasedFont) {
                sprite3.u_i_o = sprite3.um_b_231(sprite3.um_l_354(32), 0);
                return;
            }

            sprite3.u_i_o = sprite3.um_b_226(0);
        }
    }

    private int um_l_354(int var0) {
        int var1 = var0 % this.u_s_b;
        if (this.u_aas_b[var1][0] == var0) {
            return this.u_aas_b[var1][1];
        }

        int var2 = 2;
        int var3 = this.u_aas_b[var1].length;

        while (var2 < var3 && this.u_aas_b[var1][var2] != var0) {
            var2 += 2;
        }

        return var2 >= var3 ? 1 : this.u_aas_b[var1][var2 + 1];
    }

    final int um_b_223() {
        return this.u_i_m;
    }

    final int um_c_259() {
        return DeviceConfig.useFrameBasedFont ? this.u_i_b : this.u_ab_b[0] & 0xFF;
    }

    final int um_d_280() {
        return this.u_i_b;
    }

    final void um_d_281() {
        if (DeviceConfig.useFrameBasedFont) {
            this.u_i_b = -this.um_c_267(0, 0) + this.um_c_267(0, 1);
        } else {
            this.u_i_b = this.um_c_262(0);
        }
    }

    final short[] um_a_154(String text, int var1) {
        if (u_as_e == null) {
            u_as_e = new short[DeviceConfig.wrapLinesBufferSize];
        }

        int var2 = text.length();
        short var3 = 0;
        int var4 = 1;
        int var5 = 0;
        boolean var6 = this.u_z_g;
        boolean var7 = false;
        short var8 = 0;
        boolean var9 = this.u_z_g;

        for (int var10 = 0; var10 < var2; var10++) {
            int var11;
            if ((var11 = text.charAt(var10)) == 32) {
                if (var11 == 32) {
                    var3 = (short)(var3 + this.u_i_o);
                }

                var5 = (short)var10;
                var6 = var9;
                var7 = true;
                var8 = 0;
                if (var3 > var1) {
                    var7 = false;

                    for (int i = var5; i >= 0 && text.charAt(i) == ' '; i--) {
                        if (text.charAt(i) == ' ') {
                            var3 = (short)(var3 - this.u_i_o);
                        }
                    }

                    while (var5 < var2 && text.charAt(var5) == ' ') {
                        var5++;
                    }

                    var10 = --var5;
                    var9 = var6;
                    u_as_e[var4++] = (short)(var5 + 1);
                    u_as_e[var4++] = (short)var3;
                    var3 = 0;
                }
            } else if (DeviceConfig.supportsBackslashEscapeInText && var11 == 92) {
                if (text.charAt(++var10) == '^') {
                    var9 = !var9;
                }
            } else if (var11 == 10) {
                u_as_e[var4++] = (short)var10;
                u_as_e[var4++] = var3;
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
                } else if (DeviceConfig.useFrameBasedFont) {
                    var11 = this.um_l_354(var11);
                } else {
                    var11 = (char)(this.u_ab_q[var11] & 255);
                }

                if (DeviceConfig.useFrameBasedFont) {
                    if (var11 > this.um_a_64()) {
                        var11 = 0;
                    }

                    var11 = (char)(this.um_m_359(var11) + this.u_i_n);
                } else {
                    if (var11 >= this.um_h_325(0)) {
                        var11 = 0;
                    }

                    var11 = (char)(this.um_m_359(var11) + this.u_i_n);
                }

                if (var9) {
                    var11++;
                }

                var8 = (short)(var8 + var11);
                if ((var3 = (short)(var3 + var11)) > var1 && var7) {
                    var7 = false;

                    for (int i2 = var5; i2 >= 0 && text.charAt(i2) == ' '; i2--) {
                        if (text.charAt(i2) == ' ') {
                            var3 = (short)(var3 - this.u_i_o);
                        }
                    }

                    u_as_e[var4++] = (short)(var5 + 1);
                    u_as_e[var4++] = (short)(var3 - var8);
                    var3 = 0;
                    var10 = var5;
                    var9 = var6;
                }
            }
        }

        u_as_e[var4++] = (short)var2;
        u_as_e[var4++] = var3;
        u_as_e[0] = (short)(var4 / 2);
        return u_as_e;
    }

    final String um_a_151(String text, int var1) {
        String text2 = "";
        short var3 = 0;
        short[] shorts = this.um_a_154(text, 168);

        for (int var5 = 0; var5 < shorts[0]; var5++) {
            if (var3 != 0 && (var3 >= text.length() || text.charAt(var3) != '\n')) {
                text2 = text2 + "\n";
            }

            text2 = text2 + text.substring(var3, shorts[(var5 << 1) + 1]);
            var3 = shorts[(var5 << 1) + 1];
        }

        return text2;
    }

    final void um_a_173(Graphics g, String text, short[] shorts, int var3, int var4, int var5, int var6, int var7, int var8) {
        short var9 = shorts[0];
        var8 = this.u_i_b;
        short var10 = var9;
        if (var10 + 0 > var10) {
            var10 = var10;
        }

        var8 = this.u_i_m + var8;
        if ((var7 & 32) != 0) {
            var4 -= var8 * (var10 - 1);
        } else if ((var7 & 2) != 0) {
            var4 -= var8 * (var10 - 1) >> 1;
        }

        u_i_k = this.u_i_A;
        int var11 = 0;

        for (int var12 = 0; var12 < var9 && var11 <= var10 - 1; var11++) {
            u_i_r = var12 > 0 ? shorts[(var12 - 1 << 1) + 1] : 0;
            u_i_s = shorts[(var12 << 1) + 1];
            if (u_i_r < text.length() && text.charAt(u_i_r) == '\n') {
                u_i_r++;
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
                    if (DeviceConfig.useFrameBasedFont) {
                        var14 -= this.u_i_b;
                    } else {
                        var14 -= this.um_c_262(1);
                    }
                } else if ((var7 & 2) != 0) {
                    if (DeviceConfig.useFrameBasedFont) {
                        var14 -= this.u_i_b >> 1;
                    } else {
                        var14 -= this.um_c_262(1) >> 1;
                    }
                }
            }

            this.um_a_172(g, text, var13, var14, 0, false);
            var12++;
        }

        u_i_r = -1;
        u_i_s = -1;
        u_i_t = -1;
        this.u_i_A = u_i_k;
    }

    final void um_a_163(String text, char[] chars) {
        if (text != null || chars != null) {
            textWidth = 0;
            u_i_l = this.u_i_b;
            int var2 = 0;
            boolean var3 = text != null;
            int var4 = u_i_r >= 0 ? u_i_r : 0;
            int var5;
            if (var3) {
                var5 = u_i_s >= 0 ? u_i_s : text.length();
            } else {
                var5 = u_i_s >= 0 ? u_i_s : chars.length;
            }

            boolean var6 = this.u_z_g;

            for (int var7 = var4; var7 < var5; var7++) {
                int var8 = var3 ? text.charAt(var7) : chars[var7];
                if (DeviceConfig.supportsBackslashEscapeInText && var8 == 92) {
                    var7++;
                    if ((var3 ? text.charAt(var7) : chars[var7]) == '^') {
                        var6 = !var6;
                    }
                } else {
                    int var9;
                    if (var8 > 32) {
                        var9 = DeviceConfig.useFrameBasedFont ? this.um_l_354(var8) : this.u_ab_q[var8] & 255;
                    } else {
                        if (var8 == 32) {
                            if (var8 == 32) {
                                var2 += this.u_i_o;
                            }
                            continue;
                        }

                        if (var8 == 32) {
                            var2 += this.u_i_o;
                            continue;
                        }

                        if (var8 == 10) {
                            if (var2 > textWidth) {
                                textWidth = var2;
                            }

                            var2 = 0;
                            u_i_l = u_i_l + this.u_i_m + this.u_i_b;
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
                    if (DeviceConfig.useFrameBasedFont) {
                        var2 += this.um_m_359(var8);
                    } else {
                        var2 += this.um_m_359(var8) + this.u_i_n;
                    }

                    if (var6) {
                        var2++;
                    }
                }
            }

            if (var2 > textWidth) {
                textWidth = var2;
            }

            if (DeviceConfig.useFrameBasedFont) {
                if (textWidth > 0) {
                    textWidth = textWidth - this.u_i_n;
                    return;
                }
            } else if (textWidth > 0) {
                textWidth = textWidth - this.u_i_n;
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
            if (DeviceConfig.useFrameBasedFont) {
                var3 += this.u_i_p;
            } else {
                var3 -= this.um_j_340(0);
            }

            boolean var7 = text != null;
            this.um_a_163(text, null);
            if ((var4 & 43) != 0) {
                if ((var4 & 8) != 0) {
                    var2 -= textWidth;
                } else if ((var4 & 1) != 0) {
                    var2 -= textWidth >> 1;
                }

                if ((var4 & 32) != 0) {
                    var3 -= u_i_l;
                } else if ((var4 & 2) != 0) {
                    var3 -= u_i_l >> 1;
                }
            }

            var4 = var2;
            var3 = var3;
            if (var5) {
                u_i_k = this.u_i_A;
            }

            int var8 = u_i_r >= 0 ? u_i_r : 0;
            int var9;
            if (var7) {
                var9 = u_i_s >= 0 ? u_i_s : text.length();
            } else {
                var9 = u_i_s >= 0 ? u_i_s : ((Object[])null).length;
            }

            if (u_i_t >= 0 && var9 > u_i_t) {
                var9 = u_i_t;
            }

            for (int var10 = var8; var10 < var9; var10++) {
                int var11 = var7 ? text.charAt(var10) : (char) 0;
                if (DeviceConfig.supportsBackslashEscapeInText && var11 == 92) {
                    var10++;
                    char var12;
                    if ((var12 = var7 ? text.charAt(var10) : (char) 0) == '_') {
                        this.u_z_f = !this.u_z_f;
                    } else if (var12 == '^') {
                        this.u_z_g = !this.u_z_g;
                    } else {
                        var11 = var12 & 255;
                        this.um_a_73(var11 - 48);
                    }
                } else {
                    int var13;
                    if (var11 > 32) {
                        var13 = DeviceConfig.useFrameBasedFont ? this.um_l_354(var11) : this.u_ab_q[var11] & 255;
                    } else {
                        if (var11 == 32) {
                            if (this.u_z_f) {
                                if (DeviceConfig.useFrameBasedFont) {
                                    int var14 = this.um_l_354(95);
                                    var8 = var4 + (this.u_i_o - this.um_m_359(var14) >> 1);
                                    int var15 = var3;
                                    int var16 = var8;
                                    var11 = var14;
                                    Graphics g2 = g;
                                    this.um_a_169(g2, var11, var16, var15, 0, 0, 0);
                                } else {
                                    int var18 = this.u_ab_q[95] & 255;
                                    var8 = var4 + (this.u_i_o - this.um_m_359(var18) >> 1);
                                    this.um_b_256(g, 0, var18, var8, var3, 0, 0, 0);
                                }
                            }

                            var4 += this.u_i_o;
                            continue;
                        }

                        if (var11 == 10) {
                            var4 = var2;
                            var3 += this.u_i_m + this.u_i_b;
                            continue;
                        }

                        if (var11 == 1) {
                            var10++;
                            char var19;
                            if ((var19 = var7 ? text.charAt(var10) : (char) 0) < this.paletteCount) {
                                this.um_a_73(var19);
                            }

                            if (var19 == 255) {
                                this.u_i_A = u_i_k;
                            }
                            continue;
                        }

                        if (var11 != 2) {
                            continue;
                        }

                        var10++;
                        var13 = var7 ? text.charAt(var10) : (char) 0;
                    }

                    var11 = var13;
                    if (DeviceConfig.useFrameBasedFont) {
                        int var20 = var3;
                        int var21 = var4;
                        int var22 = var11;
                        Graphics g3 = g;
                        this.um_a_169(g3, var22, var21, var20, 0, 0, 0);
                        if (this.u_z_f) {
                            int var24 = this.um_l_354(95);
                            var8 = var4 + (this.um_m_359(var11) - this.um_m_359(var24) >> 1);
                            var20 = var3;
                            var21 = var8;
                            var22 = var24;
                            g3 = g;
                            this.um_a_169(g3, var22, var21, var20, 0, 0, 0);
                        }

                        if (this.u_z_g) {
                            var4++;
                            var20 = var3;
                            var21 = var4;
                            var22 = var11;
                            g3 = g;
                            this.um_a_169(g3, var22, var21, var20, 0, 0, 0);
                        }

                        var4 += this.um_m_359(var11) + this.u_i_n;
                    } else {
                        if (this.u_z_f) {
                            int var25 = this.u_ab_q[95] & 255;
                            var8 = var4 + (this.um_m_359(var11) - this.um_m_359(var25) >> 1);
                            this.um_b_256(g, 0, var25, var8, var3, 0, 0, 0);
                        }

                        this.um_b_256(g, 0, var11, var4, var3, 0, 0, 0);
                        var4 += this.um_m_359(var11) + this.u_i_n;
                    }
                }
            }

            if (var5) {
                this.u_i_A = u_i_k;
            }
        }
    }

    private final int um_m_359(int var0) {
        if (DeviceConfig.useFrameBasedFont) {
            return this.um_b_231(var0, 0);
        }

        int var1;
        return (var1 = this.u_ab_d[var0] & 0xFF) >= this.u_i_x ? 0 : this.um_b_226(var1) - this.um_i_333(var0);
    }

    final void um_a_73(int var0) {
        if (var0 < this.paletteCount && var0 >= 0) {
            this.u_i_A = var0;
        }
    }

    final int um_e_298() {
        return this.u_i_A;
    }

    static int[] um_a_131(int var0, int[] ints) {
        int[] ints2 = new int[ints.length];
        return um_a_133(4, ints, ints2);
    }

    final int[] um_a_132(int var0, int[] ints, int var2) {
        return um_a_133(4, ints, (int[])this.um_a_69(1));
    }

    private static int[] um_a_133(int var0, int[] ints, int[] ints2) {
        if (var0 < 0) {
            return ints;
        }

        if (var0 == 0) {
            return null;
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 2) != 0 && var0 == 1) {
            for (int var3 = 0; var3 < ints.length; var3++) {
                ints2[var3] = (ints[var3] | 16724736) & -256;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 4) != 0 && var0 == 2) {
            for (int var4 = 0; var4 < ints.length; var4++) {
                ints2[var4] = (ints[var4] | 13311) & -16711681;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 8) != 0 && var0 == 3) {
            for (int var5 = 0; var5 < ints.length; var5++) {
                ints2[var5] = ints[var5] & -16711936;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 16) != 0 && var0 == 4) {
            for (int var6 = 0; var6 < ints.length; var6++) {
                int var7 = ints[var6] >> 16 & 0xFF;
                int var8 = ints[var6] >> 8 & 0xFF;
                int var9 = ints[var6] & 0xFF;
                var7 = (var7 + var8 + var9) / 3 & 0xFF;
                ints2[var6] = ints[var6] & 0xFF000000 | var7 << 16 | var7 << 8 | var7;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 32) != 0 && var0 == 5) {
            for (int var10 = 0; var10 < ints.length; var10++) {
                int var11 = ints[var10] & 0xFF000000;
                int var12 = (ints[var10] & 16515072) >> 2;
                int var13 = (ints[var10] & 64512) >> 2;
                var0 = (ints[var10] & 252) >> 2;
                ints2[var10] = var11 | var12 | var13 | var0;
            }
        }

        return ints2;
    }

    final void um_a_79(int var0, int var1) {
        int var2 = ((this.u_z_i) ? 1 : 0);
        boolean var3 = this.u_z_h;
        int var4 = 187;
        byte var5 = 0;
        AnimatedSprite var6 = this;
        int var7 = this.palettes[var5].length;
        if (((var2) != 0)) {
            for (int var8 = var7 - 1; var8 >= 0; var8--) {
                var2 = ((var6.palettes[var5][var8] >>> 24) * var4 >> 8 & 0xFF) << 24;
                var6.palettes[var5][var8] = var2 | var6.palettes[var5][var8] & 16777215;
            }
        } else if (var3) {
            var4 = (var4 & 0xFF) << 24;

            for (int var9 = var7 - 1; var9 >= 0; var9--) {
                if ((var6.palettes[var5][var9] & 16777215) != 16711935 && var6.palettes[var5][var9] >> 24 != 0) {
                    var6.palettes[var5][var9] = var4 | var6.palettes[var5][var9] & 16777215;
                }
            }
        } else {
            var4 = (var4 & 0xFF) << 24;

            for (int var10 = var7 - 1; var10 >= 0; var10--) {
                var6.palettes[var5][var10] = var4 | var6.palettes[var5][var10] & 16777215;
            }
        }
    }

    final void um_b_232(int var0, int var1) {
        this.u_z_h = true;
        this.u_z_i = true;

        for (int var2 = 0; var2 < this.palettes[0].length; var2++) {
            if ((this.palettes[0][var2] & 16777215) != 16711935 && this.palettes[0][var2] >> 24 != 0) {
                this.palettes[0][var2] = this.palettes[0][var2] & 16777215;
                this.palettes[0][var2] = this.palettes[0][var2] | (this.palettes[1][var2] & 0xFF0000) << 8;
            }
        }
    }

    final boolean um_a_83(int var0, int var1, int var2) {
        int var3 = ((this.u_z_i) ? 1 : 0);
        int var4 = ((this.u_z_h) ? 1 : 0);
        byte var5 = 127;
        byte var6 = 1;
        byte var7 = 0;
        boolean var8 = false;
        int[] ints = this.palettes[var7];
        int[] ints2 = this.palettes[var6];
        if (((var3) != 0)) {
            var3 = this.u_i_z;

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
            var3 = this.u_i_z;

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
            var3 = this.u_i_z;

            while (--var3 >= 0) {
                ints2[var3] = var4 | ints[var3] & 16777215;
            }
        }

        return var8 || this.u_z_h;
    }

    private static int um_a_204(byte[] bytes, int var1, short[] shorts, int var3, int var4, boolean var5) {
        for (int var6 = 0; var6 < var4; var6++) {
            shorts[var6] = var5 ? bytes[var1++] : (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
        }

        return var1;
    }

    static final int[] um_a_210(int[] ints, int var1, int var2, int var3) {
        if ((var3 & 7) == 0) {
            return ints;
        }

        int[] ints2 = um_a_206(ints);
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

    static final int[] um_a_209(int[] ints, int var1, int var2) {
        return um_a_206(ints);
    }

    AnimatedSprite() {
    }

    static {
        byte[] bytes = new byte[]{73, 69, 78, 68};
        bytes = new byte[]{8, 6, 0, 0, 0};
    }
}
