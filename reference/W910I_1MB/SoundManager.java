import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class SoundManager implements Runnable {
    private int x;
    private int y;
    private int drawFlags;
    AnimatedSprite sprite;
    private int u_i_d_q;
    private int u_i_e_q;
    private int u_i_f_q;
    private int u_i_g_q;
    private boolean u_z_a_q;
    private static int u_i_h_q = 40;
    private int u_i_i_q;
    private static int u_i_j_q = -1;
    private static final int u_i_k_q = 3;
    private static int u_i_l_q;
    private static int u_i_m_q;
    private static boolean u_z_b_q;
    private static byte[][] u_aab_a_q;
    private static int[] u_ai_a_q;
    private static boolean u_z_c_q = false;
    private static Player[] u_aplayer_a;
    private static Player[] u_aplayer_b;
    private static int[] u_ai_b_q;
    private static int[] u_ai_c_q;
    private static int[] u_ai_d_q;
    private static int[] u_ai_e_q;
    private static int[] u_ai_f_q;
    private static Thread u_thread_a;
    private static SoundManager u_oq_a_q;
    private static int[] u_ai_g_q;
    private static int[] u_ai_h_q;
    private static int[] u_ai_i_q;
    private static boolean u_z_d_q;
    private static int[] u_ai_j_q;

    SoundManager() {
        this.um_d_273();
    }

    SoundManager(AnimatedSprite sprite2, int var1, int var2) {
        this.um_d_273();
        this.x = var1;
        this.y = var2;
        sprite2 = sprite2;
        SoundManager var3 = this;
        this.sprite = sprite2;
        var3.um_a_80(u_i_j_q, -1);
    }

    private void um_d_273() {
        this.x = 0;
        this.y = 0;
        this.u_i_d_q = u_i_j_q;
        this.u_i_e_q = 0;
        this.sprite = null;
        this.drawFlags = 0;
        this.u_i_f_q = 0;
        this.u_i_g_q = 1;
        this.u_i_i_q = -1;
        this.u_z_a_q = true;
    }

    final void um_a_80(int var0, int var1) {
        if (this.u_z_a_q || var0 != this.u_i_d_q) {
            this.u_i_d_q = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d_q < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d_q >= 0 ? var5.sprite.um_a_69(var5.u_i_d_q) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e_q = var2;
                var3.u_i_f_q = 0;
            }

            this.u_i_g_q = var1 - 1;
            this.u_z_a_q = false;
        }
    }

    private int um_a_65() {
        return this.u_i_d_q >= 0 ? this.sprite.um_a_79(this.u_i_d_q, this.u_i_e_q) * u_i_h_q : 0;
    }

    final boolean isAnimationFinished() {
        if (this.u_i_d_q < 0) {
            return true;
        } else {
            return this.u_i_g_q < 0 ? false : this.u_z_a_q;
        }
    }

    final void um_a_66() {
        if (this.u_i_d_q >= 0) {
            if (!this.u_z_a_q) {
                if (this.u_i_i_q != -1) {
                    int var0 = this.sprite.um_e_291();
                    this.sprite.um_a_74(this.u_i_i_q);
                    this.sprite.um_a_166(GameEngine.graphics, this.u_i_d_q, this.u_i_e_q, this.x, this.y, 0, 0, 0);
                    this.sprite.um_a_74(var0);
                } else {
                    this.sprite.um_a_166(GameEngine.graphics, this.u_i_d_q, this.u_i_e_q, this.x, this.y, 0, 0, 0);
                }
            }
        }
    }

    final void um_a_74(int var0) {
        if (!this.u_z_a_q && this.u_i_d_q >= 0) {
            if ((var0 = this.um_a_65()) != 0) {
                while (this.u_i_f_q >= var0) {
                    this.u_i_f_q -= var0;
                    if (this.u_i_e_q < this.sprite.um_a_69(this.u_i_d_q) - 1) {
                        this.u_i_e_q++;
                    } else {
                        if (this.u_i_g_q == 0) {
                            this.u_z_a_q = true;
                            break;
                        }

                        if (this.u_i_g_q > 0) {
                            this.u_i_g_q--;
                        }

                        this.u_i_e_q = 0;
                    }

                    if ((var0 = this.um_a_65()) == 0) {
                        break;
                    }
                }

                this.u_i_f_q += 50;
            }
        }
    }

    private static final int wrapRingIndex(int var0) {
        while (var0 >= 7) {
            var0 -= 7;
        }

        while (var0 < 0) {
            var0 += 7;
        }

        return var0;
    }

    private static final int ringOffset(int var0, int var1) {
        return var0 * 7 * 5 + var1 * 5;
    }

    private static void enqueueCommand(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (u_z_b_q) {
            int var6 = u_ai_h_q[var0];
            int var7 = u_ai_i_q[var0];
            var6 = wrapRingIndex(var6 + var7);

            for (int var8 = 0; var8 < var7; var8++) {
                int var9 = wrapRingIndex(var6 - var8 - 1);
                var9 = ringOffset(var0, var9);
                if (u_ai_g_q[var9] == var1 && (var1 != 3 && var1 != 1 || u_ai_g_q[var9 + 2] >= var3)) {
                    u_ai_g_q[var9] = 0;
                }
            }

            int var10 = ringOffset(var0, var6);
            u_ai_g_q[var10] = var1;
            u_ai_g_q[var10 + 1] = var2;
            u_ai_g_q[var10 + 2] = var3;
            u_ai_g_q[var10 + 3] = var4;
            u_ai_g_q[var10 + 4] = var5;
            u_ai_i_q[var0]++;
        }
    }

    private static void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
        enqueueCommand(var0, var1, var2, var3, var4, var5);
    }

    private static void dequeueCommand(int var0, int[] ints) {
        ints[5] = u_ai_i_q[var0];
        if (u_ai_i_q[var0] > 0) {
            int var2 = ringOffset(var0, u_ai_h_q[var0]);
            System.arraycopy(u_ai_g_q, var2, ints, 0, 5);
            u_ai_h_q[var0] = wrapRingIndex(u_ai_h_q[var0] + 1);
            u_ai_i_q[var0]--;
        }
    }

    static void um_b_224(int var0) {
        u_aplayer_a = new Player[u_i_k_q];
        u_aplayer_b = new Player[28];
        u_ai_b_q = new int[u_i_k_q];
        u_ai_c_q = new int[u_i_k_q];
        u_ai_d_q = new int[u_i_k_q];
        u_ai_e_q = new int[u_i_k_q];
        u_ai_f_q = new int[u_i_k_q];
        u_ai_g_q = new int[u_i_k_q * 7 * 5];
        u_ai_h_q = new int[u_i_k_q];
        u_ai_i_q = new int[u_i_k_q];
        u_ai_j_q = new int[6];

        for (int var1 = 0; var1 < u_i_k_q; var1++) {
            u_ai_b_q[var1] = -1;
            u_ai_h_q[var1] = 0;
            u_ai_i_q[var1] = 0;
        }

        u_i_m_q = 28;
        u_aab_a_q = new byte[28][];
        u_ai_a_q = new int[u_i_m_q];
        u_i_l_q = 100;
        u_z_b_q = true;
        u_oq_a_q = new SoundManager();
        (u_thread_a = new Thread(u_oq_a_q)).start();
    }

    static void um_a_154(String text, int var1, boolean param2) throws Exception { int var2 = param2 ? 1 : 0;
        if (u_z_b_q) {
            if (var1 >= 0) {
                GameEngine.um_a_147(text);
                byte[] bytes = GameEngine.um_a_76(var1);
                boolean var4 = (var2 != 0);
                var2 = var1;
                var1 = GameEngine.u_i_aT;
                byte[] bytes2 = bytes;
                if (u_z_b_q) {
                    u_aab_a_q[var2] = bytes2;
                    u_ai_a_q[var2] = var1;
                    if (var4) {
                        u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_q[var2]), GameEngine.getMimeType(u_ai_a_q[var2]));
                        u_aab_a_q[var2] = null;
                    }
                }
            }
        }
    }

    static void um_c_257(int var0) {
        if (u_z_b_q) {
            if (var0 >= 0) {
                u_aab_a_q[var0] = null;
                if (u_aplayer_b != null && u_aplayer_b[var0] != null) {
                    u_aplayer_b[var0].close();
                }

                u_aplayer_b[var0] = null;

                for (int var1 = 0; var1 < u_i_k_q; var1++) {
                    if (var0 == getChannelSoundId(var1)) {
                        u_ai_d_q[var1] = 0;
                        u_aplayer_a[var1] = null;
                    }
                }

                System.gc();
            }
        }
    }

    static final void um_d_278(int var0) {
        enqueueCommandSync(0, 2, -1, -1, -1, -1);
    }

    static void postPrepare(int var0, int var1, int var2) {
        if (var1 >= 0) {
            enqueueCommandSync(var0, 1, var1, var2, -1, -1);
        }
    }

    static void um_a_90(int var0, int var1, int var2, int var3, int var4) {
        if (var1 >= 0) {
            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_e_294(int var0) {
        byte var1 = 4;
        enqueueCommandSync(var0, 4, -1, -1, -1, -1);
    }

    private static void um_b_230(int var0, int var1, int var2) throws Exception {
        if (u_ai_d_q[var0] != 2 || u_ai_c_q[var0] >= var2) {
            if (u_ai_b_q[var0] != var1 || u_ai_d_q[var0] == 0) {
                releaseChannel(var0);
                u_aplayer_a[var0] = u_aplayer_b[var1];
                if (u_aplayer_a[var0] == null) {
                    if (u_aab_a_q[var1] == null) {
                        return;
                    }

                    u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_q[var1]), GameEngine.getMimeType(u_ai_a_q[var1]));
                }

                if (u_aplayer_a[var0] != null) {
                    u_aplayer_a[var0].realize();
                    u_aplayer_a[var0].prefetch();
                    u_ai_d_q[var0] = 1;
                    u_ai_b_q[var0] = var1;
                }
            }
        }
    }

    static void setMasterVolume(int var0) {
        if (u_z_b_q) {
            u_i_l_q = 100;

            try {
                for (int var1 = 0; var1 < u_i_k_q; var1++) {
                    if (u_aplayer_a[var1] != null && u_aplayer_a[var1] != null) {
                        ((VolumeControl)u_aplayer_a[var1].getControl("VolumeControl")).setLevel(u_ai_e_q[var1] * u_i_l_q * 100 / 10000);
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    static void update() {
        if (u_thread_a != null && !u_thread_a.isAlive()) {
            u_thread_a.start();
        }
    }

    private static void um_e_292() {
        if (u_z_b_q) {
            if (!u_z_d_q) {
                u_z_d_q = true;

                for (int var0 = 0; var0 < u_i_k_q; var0++) {
                    int[] ints = u_ai_j_q;
                    dequeueCommand(var0, ints);
                    if (u_ai_j_q[5] > 0) {
                        if (u_ai_d_q[var0] == 2) {
                            boolean var2;
                            try {
                                var2 = um_a_75(var0);
                            } catch (Exception e) {
                                var2 = false;
                            }

                            if (!var2) {
                                u_ai_d_q[var0] = 1;
                            }
                        }

                        while (u_ai_j_q[5] > 0) {
                            try {
                                switch (u_ai_j_q[0]) {
                                    case 1:
                                        um_b_230(var0, u_ai_j_q[1], u_ai_j_q[2]);
                                        break;
                                    case 2:
                                        releaseChannel(var0);
                                        break;
                                    case 3:
                                        int var4 = u_ai_j_q[1];
                                        int var5 = u_ai_j_q[2];
                                        int var6 = u_ai_j_q[4];
                                        int var7 = u_ai_j_q[3];
                                        int var8 = var6;
                                        int var9 = var5;
                                        int var10 = var4;
                                        int var11 = var0;
                                        if (!GameEngine.u_z_h_k) {
                                            um_b_230(var11, var10, var9);
                                            if (!GameEngine.u_z_h_k && u_ai_d_q[var11] == 1 && u_aplayer_a[var11] != null) {
                                                if (var8 == 0) {
                                                    u_aplayer_a[var11].setLoopCount(-1);
                                                } else {
                                                    u_aplayer_a[var11].setLoopCount(var8);
                                                }

                                                ((VolumeControl)u_aplayer_a[var11].getControl("VolumeControl")).setLevel(var7 * u_i_l_q * 100 / 10000);
                                                u_aplayer_a[var11].setMediaTime(0L);
                                                u_aplayer_a[var11].start();
                                                u_ai_d_q[var11] = 2;
                                                u_ai_e_q[var11] = var7;
                                                u_ai_f_q[var11] = var8;
                                                u_ai_c_q[var11] = var9;
                                                u_ai_b_q[var11] = var10;
                                            }
                                        }
                                        break;
                                    case 4:
                                        int var12 = var0;
                                        if (u_aplayer_a[var12] != null) {
                                            u_aplayer_a[var12].stop();
                                            u_ai_d_q[var12] = 1;
                                        }
                                        break;
                                    case 5:
                                        int var13 = var0;
                                        if (u_ai_d_q[var13] == 2 && u_aplayer_a[var13] != null) {
                                            u_aplayer_a[var13].stop();
                                            u_ai_d_q[var13] = 3;
                                        }
                                        break;
                                    case 6:
                                        int var14 = var0;
                                        if (u_ai_d_q[var14] == 3 && u_aplayer_a[var14] != null) {
                                            u_aplayer_a[var14].start();
                                            u_ai_d_q[var14] = 2;
                                        }
                                }
                            } catch (Exception e2) {
                            }

                            ints = u_ai_j_q;
                            dequeueCommand(var0, ints);
                        }
                    }
                }

                u_z_d_q = false;
            }
        }
    }

    public final void run() {
        while (u_thread_a != null) {
            um_e_292();

            try {
                Thread.sleep(83);
            } catch (Exception e) {
            }
        }
    }

    protected static boolean um_a_75(int var0) {
        if (!u_z_b_q) {
            return false;
        } else {
            return var0 < u_i_k_q && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
        }
    }

    private static void releaseChannel(int var0) throws Exception {
        if (u_z_b_q) {
            if (u_aplayer_a[var0] != null) {
                u_aplayer_a[var0].stop();
                u_aplayer_a[var0].deallocate();
                int var1;
                if ((var1 = u_ai_b_q[var0]) < 0 || u_aplayer_b[var1] == null) {
                    u_aplayer_a[var0].close();
                }

                u_aplayer_a[var0] = null;
                System.gc();
            }

            u_ai_d_q[var0] = 0;
            u_ai_b_q[var0] = -1;
        }
    }

    static int getChannelSoundId(int var0) {
        if (!u_z_b_q) {
            return -1;
        } else {
            return u_ai_b_q != null ? u_ai_b_q[var0] : -1;
        }
    }

    static void um_c_252() {
        try {
            for (int var0 = 0; var0 < u_i_k_q; var0++) {
                um_e_294(var0);
            }

            if (GameEngine.u_z_h_k) {
                um_e_292();
            }

            if (GameEngine.u_z_h_k) {
                um_e_292();
            }
        } catch (Exception e) {
        }
    }
}
