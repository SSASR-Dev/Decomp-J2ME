import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class SoundManager implements Runnable {
    private int x;
    private int y;
    private int drawFlags;
    AnimatedSprite sprite;
//#if DEV_W910I_1MB || DEV_W910I_600KB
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
//#else
    private int u_i_d_n;
    private int u_i_e_n;
    private int u_i_f_n;
    private int u_i_g_n;
    private boolean u_z_a_n;
    private static int u_i_h_n = 40;
    private int u_i_i_n;
    private static int u_i_j_n = -1;
    private static final int u_i_k_n = 3;
    private static int u_i_l_n;
    private static int u_i_m_n;
    private static boolean u_z_b_n;
    private static byte[][] u_aab_a_n;
    private static int[] u_ai_a_n;
    private static boolean u_z_c_n = false;
//#endif
    private static Player[] u_aplayer_a;
    private static Player[] u_aplayer_b;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int[] u_ai_b_q;
    private static int[] u_ai_c_q;
    private static int[] u_ai_d_q;
    private static int[] u_ai_e_q;
    private static int[] u_ai_f_q;
//#else
    private static int[] u_ai_b_n;
    private static int[] u_ai_c_n;
    private static int[] u_ai_d_n;
    private static int[] u_ai_e_n;
    private static int[] u_ai_f_n;
//#endif
    private static Thread u_thread_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static SoundManager u_oq_a_q;
    private static int[] u_ai_g_q;
    private static int[] u_ai_h_q;
    private static int[] u_ai_i_q;
    private static boolean u_z_d_q;
    private static int[] u_ai_j_q;
//#else
    private static SoundManager u_on_a_n;
    private static int[] u_ai_g_n;
    private static int[] u_ai_h_n;
    private static int[] u_ai_i_n;
    private static boolean u_z_d_n;
    private static int[] u_ai_j_n;
//#endif

    SoundManager() {
        this.um_d_273();
    }

    SoundManager(AnimatedSprite var0, int var1, int var2) {
        this.um_d_273();
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var3.um_a_80(u_i_j_q, -1);
//#else
        var3.um_a_80(u_i_j_n, -1);
//#endif
    }

    private void um_d_273() {
        this.x = 0;
        this.y = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_i_d_q = u_i_j_q;
        this.u_i_e_q = 0;
//#else
        this.u_i_d_n = u_i_j_n;
        this.u_i_e_n = 0;
//#endif
        this.sprite = null;
        this.drawFlags = 0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        this.u_i_f_q = 0;
        this.u_i_g_q = 1;
        this.u_i_i_q = -1;
        this.u_z_a_q = true;
//#else
        this.u_i_f_n = 0;
        this.u_i_g_n = 1;
        this.u_i_i_n = -1;
        this.u_z_a_n = true;
//#endif
    }

    final void um_a_80(int var0, int var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_z_a_q || var0 != this.u_i_d_q) {
            this.u_i_d_q = var0;
//#else
        if (this.u_z_a_n || var0 != this.u_i_d_n) {
            this.u_i_d_n = var0;
//#endif
            int var2 = 0;
            SoundManager var3 = this;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (this.u_i_d_q < 0) {
//#else
            if (this.u_i_d_n < 0) {
//#endif
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                int var6 = var3.u_i_d_q >= 0 ? var5.sprite.um_a_69(var5.u_i_d_q) : -1;
//#else
                int var6 = var3.u_i_d_n >= 0 ? var5.sprite.um_a_69(var5.u_i_d_n) : -1;
//#endif

                while (var2 > var6) {
                    var2 -= var6;
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                var3.u_i_e_q = var2;
                var3.u_i_f_q = 0;
//#else
                var3.u_i_e_n = var2;
                var3.u_i_f_n = 0;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            this.u_i_g_q = var1 - 1;
            this.u_z_a_q = false;
//#else
            this.u_i_g_n = var1 - 1;
            this.u_z_a_n = false;
//#endif
        }
    }

    private int um_a_65() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        return this.u_i_d_q >= 0 ? this.sprite.um_a_79(this.u_i_d_q, this.u_i_e_q) * u_i_h_q : 0;
//#else
        return this.u_i_d_n >= 0 ? this.sprite.um_a_79(this.u_i_d_n, this.u_i_e_n) * u_i_h_n : 0;
//#endif
    }

    final boolean isAnimationFinished() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_i_d_q < 0) {
//#else
        if (this.u_i_d_n < 0) {
//#endif
            return true;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return this.u_i_g_q < 0 ? false : this.u_z_a_q;
//#else
            return this.u_i_g_n < 0 ? false : this.u_z_a_n;
//#endif
        }
    }

    final void um_a_66() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (this.u_i_d_q >= 0) {
            if (!this.u_z_a_q) {
                if (this.u_i_i_q != -1) {
//#else
        if (this.u_i_d_n >= 0) {
            if (!this.u_z_a_n) {
                if (this.u_i_i_n != -1) {
//#endif
                    int var0 = this.sprite.um_e_291();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.sprite.um_a_74(this.u_i_i_q);
                    this.sprite.um_a_166(GameEngine.graphics, this.u_i_d_q, this.u_i_e_q, this.x, this.y, 0, 0, 0);
//#else
                    this.sprite.um_a_74(this.u_i_i_n);
                    this.sprite.um_a_170(GameEngine.graphics, this.u_i_d_n, this.u_i_e_n, this.x, this.y, 0, 0, 0);
//#endif
                    this.sprite.um_a_74(var0);
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    this.sprite.um_a_166(GameEngine.graphics, this.u_i_d_q, this.u_i_e_q, this.x, this.y, 0, 0, 0);
//#else
                    this.sprite.um_a_170(GameEngine.graphics, this.u_i_d_n, this.u_i_e_n, this.x, this.y, 0, 0, 0);
//#endif
                }
            }
        }
    }

    final void um_a_74(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!this.u_z_a_q && this.u_i_d_q >= 0) {
//#else
        if (!this.u_z_a_n && this.u_i_d_n >= 0) {
//#endif
            if ((var0 = this.um_a_65()) != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                while (this.u_i_f_q >= var0) {
                    this.u_i_f_q -= var0;
                    if (this.u_i_e_q < this.sprite.um_a_69(this.u_i_d_q) - 1) {
                        this.u_i_e_q++;
//#else
                while (this.u_i_f_n >= var0) {
                    this.u_i_f_n -= var0;
                    if (this.u_i_e_n < this.sprite.um_a_69(this.u_i_d_n) - 1) {
                        this.u_i_e_n++;
//#endif
                    } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (this.u_i_g_q == 0) {
                            this.u_z_a_q = true;
//#else
                        if (this.u_i_g_n == 0) {
                            this.u_z_a_n = true;
//#endif
                            break;
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        if (this.u_i_g_q > 0) {
                            this.u_i_g_q--;
//#else
                        if (this.u_i_g_n > 0) {
                            this.u_i_g_n--;
//#endif
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        this.u_i_e_q = 0;
//#else
                        this.u_i_e_n = 0;
//#endif
                    }

                    if ((var0 = this.um_a_65()) == 0) {
                        break;
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                this.u_i_f_q += 50;
//#else
                this.u_i_f_n += 50;
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_b_q) {
            int var6 = u_ai_h_q[var0];
            int var7 = u_ai_i_q[var0];
//#else
        if (u_z_b_n) {
            int var6 = u_ai_h_n[var0];
            int var7 = u_ai_i_n[var0];
//#endif
            var6 = wrapRingIndex(var6 + var7);

            for (int var8 = 0; var8 < var7; var8++) {
                int var9 = wrapRingIndex(var6 - var8 - 1);
                var9 = ringOffset(var0, var9);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_ai_g_q[var9] == var1 && (var1 != 3 && var1 != 1 || u_ai_g_q[var9 + 2] >= var3)) {
                    u_ai_g_q[var9] = 0;
//#else
                if (u_ai_g_n[var9] == var1 && (var1 != 3 && var1 != 1 || u_ai_g_n[var9 + 2] >= var3)) {
                    u_ai_g_n[var9] = 0;
//#endif
                }
            }

            int var10 = ringOffset(var0, var6);
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_g_q[var10] = var1;
            u_ai_g_q[var10 + 1] = var2;
            u_ai_g_q[var10 + 2] = var3;
            u_ai_g_q[var10 + 3] = var4;
            u_ai_g_q[var10 + 4] = var5;
            u_ai_i_q[var0]++;
//#else
            u_ai_g_n[var10] = var1;
            u_ai_g_n[var10 + 1] = var2;
            u_ai_g_n[var10 + 2] = var3;
            u_ai_g_n[var10 + 3] = var4;
            u_ai_g_n[var10 + 4] = var5;
            u_ai_i_n[var0]++;
//#endif
        }
    }

    private static void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
        enqueueCommand(var0, var1, var2, var3, var4, var5);
    }

    private static void dequeueCommand(int var0, int[] var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        var1[5] = u_ai_i_q[var0];
        if (u_ai_i_q[var0] > 0) {
            int var2 = ringOffset(var0, u_ai_h_q[var0]);
            System.arraycopy(u_ai_g_q, var2, var1, 0, 5);
            u_ai_h_q[var0] = wrapRingIndex(u_ai_h_q[var0] + 1);
            u_ai_i_q[var0]--;
//#else
        var1[5] = u_ai_i_n[var0];
        if (u_ai_i_n[var0] > 0) {
            int var2 = ringOffset(var0, u_ai_h_n[var0]);
            System.arraycopy(u_ai_g_n, var2, var1, 0, 5);
            u_ai_h_n[var0] = wrapRingIndex(u_ai_h_n[var0] + 1);
            u_ai_i_n[var0]--;
//#endif
        }
    }

    static void um_b_224(int var0) {
//#if DEV_W910I_1MB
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
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        u_aplayer_a = new Player[u_i_k_n];
        u_aplayer_b = new Player[23];
        u_ai_b_n = new int[u_i_k_n];
        u_ai_c_n = new int[u_i_k_n];
        u_ai_d_n = new int[u_i_k_n];
        u_ai_e_n = new int[u_i_k_n];
        u_ai_f_n = new int[u_i_k_n];
        u_ai_g_n = new int[u_i_k_n * 7 * 5];
        u_ai_h_n = new int[u_i_k_n];
        u_ai_i_n = new int[u_i_k_n];
        u_ai_j_n = new int[6];
//#elif DEV_W910I_600KB
        u_aplayer_a = new Player[u_i_k_q];
        u_aplayer_b = new Player[23];
        u_ai_b_q = new int[u_i_k_q];
        u_ai_c_q = new int[u_i_k_q];
        u_ai_d_q = new int[u_i_k_q];
        u_ai_e_q = new int[u_i_k_q];
        u_ai_f_q = new int[u_i_k_q];
        u_ai_g_q = new int[u_i_k_q * 7 * 5];
        u_ai_h_q = new int[u_i_k_q];
        u_ai_i_q = new int[u_i_k_q];
        u_ai_j_q = new int[6];
//#else
        u_aplayer_a = new Player[u_i_k_n];
        u_aplayer_b = new Player[28];
        u_ai_b_n = new int[u_i_k_n];
        u_ai_c_n = new int[u_i_k_n];
        u_ai_d_n = new int[u_i_k_n];
        u_ai_e_n = new int[u_i_k_n];
        u_ai_f_n = new int[u_i_k_n];
        u_ai_g_n = new int[u_i_k_n * 7 * 5];
        u_ai_h_n = new int[u_i_k_n];
        u_ai_i_n = new int[u_i_k_n];
        u_ai_j_n = new int[6];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var1 = 0; var1 < u_i_k_q; var1++) {
            u_ai_b_q[var1] = -1;
            u_ai_h_q[var1] = 0;
            u_ai_i_q[var1] = 0;
//#else
        for (int var1 = 0; var1 < u_i_k_n; var1++) {
            u_ai_b_n[var1] = -1;
            u_ai_h_n[var1] = 0;
            u_ai_i_n[var1] = 0;
//#endif
        }

//#if DEV_W910I_1MB
        u_i_m_q = 28;
        u_aab_a_q = new byte[28][];
        u_ai_a_q = new int[u_i_m_q];
        u_i_l_q = 100;
        u_z_b_q = true;
        u_oq_a_q = new SoundManager();
        (u_thread_a = new Thread(u_oq_a_q)).start();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        u_i_m_n = 23;
        u_aab_a_n = new byte[23][];
        u_ai_a_n = new int[u_i_m_n];
        u_i_l_n = 100;
        u_z_b_n = true;
        u_on_a_n = new SoundManager();
        (u_thread_a = new Thread(u_on_a_n)).start();
//#elif DEV_W910I_600KB
        u_i_m_q = 23;
        u_aab_a_q = new byte[23][];
        u_ai_a_q = new int[u_i_m_q];
        u_i_l_q = 100;
        u_z_b_q = true;
        u_oq_a_q = new SoundManager();
        (u_thread_a = new Thread(u_oq_a_q)).start();
//#else
        u_i_m_n = 28;
        u_aab_a_n = new byte[28][];
        u_ai_a_n = new int[u_i_m_n];
        u_i_l_n = 100;
        u_z_b_n = true;
        u_on_a_n = new SoundManager();
        (u_thread_a = new Thread(u_on_a_n)).start();
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_154(String var0, int var1, boolean param2) throws Exception { int var2 = param2 ? 1 : 0;
        if (u_z_b_q) {
//#else
    static void um_a_158(String var0, int var1, boolean param2) throws Exception { int var2 = param2 ? 1 : 0;
        if (u_z_b_n) {
//#endif
            if (var1 >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                GameEngine.um_a_147(var0);
//#else
                GameEngine.um_a_151(var0);
//#endif
                byte[] var3 = GameEngine.um_a_76(var1);
                boolean var4 = (var2 != 0);
                var2 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 = GameEngine.u_i_aT;
//#else
                var1 = GameEngine.u_i_aT_w;
//#endif
                byte[] var5 = var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_z_b_q) {
                    u_aab_a_q[var2] = var5;
                    u_ai_a_q[var2] = var1;
//#else
                if (u_z_b_n) {
                    u_aab_a_n[var2] = var5;
                    u_ai_a_n[var2] = var1;
//#endif
                    if (var4) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_q[var2]), GameEngine.getMimeType(u_ai_a_q[var2]));
                        u_aab_a_q[var2] = null;
//#elif DEV_K850I_600KB
                        u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_n[var2]), GameEngine.getMimeType(u_ai_a_n[var2]));
                        u_aplayer_b[var2].realize();
                        u_aab_a_n[var2] = null;
//#else
                        u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_n[var2]), GameEngine.getMimeType(u_ai_a_n[var2]));
                        u_aab_a_n[var2] = null;
//#endif
                    }
                }
            }
        }
    }

    static void um_c_257(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_b_q) {
//#else
        if (u_z_b_n) {
//#endif
            if (var0 >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aab_a_q[var0] = null;
//#else
                u_aab_a_n[var0] = null;
//#endif
                if (u_aplayer_b != null && u_aplayer_b[var0] != null) {
                    u_aplayer_b[var0].close();
                }

                u_aplayer_b[var0] = null;

//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var1 = 0; var1 < u_i_k_q; var1++) {
//#else
                for (int var1 = 0; var1 < u_i_k_n; var1++) {
//#endif
                    if (var0 == getChannelSoundId(var1)) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        u_ai_d_q[var1] = 0;
//#else
                        u_ai_d_n[var1] = 0;
//#endif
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
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_ai_d_q[var0] != 2 || u_ai_c_q[var0] >= var2) {
            if (u_ai_b_q[var0] != var1 || u_ai_d_q[var0] == 0) {
//#else
        if (u_ai_d_n[var0] != 2 || u_ai_c_n[var0] >= var2) {
            if (u_ai_b_n[var0] != var1 || u_ai_d_n[var0] == 0) {
//#endif
                releaseChannel(var0);
                u_aplayer_a[var0] = u_aplayer_b[var1];
                if (u_aplayer_a[var0] == null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_aab_a_q[var1] == null) {
//#else
                    if (u_aab_a_n[var1] == null) {
//#endif
                        return;
                    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_q[var1]), GameEngine.getMimeType(u_ai_a_q[var1]));
//#else
                    u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a_n[var1]), GameEngine.getMimeType(u_ai_a_n[var1]));
//#endif
                }

                if (u_aplayer_a[var0] != null) {
//#if DEV_K850I_600KB
//#else
                    u_aplayer_a[var0].realize();
//#endif
                    u_aplayer_a[var0].prefetch();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_ai_d_q[var0] = 1;
                    u_ai_b_q[var0] = var1;
//#else
                    u_ai_d_n[var0] = 1;
                    u_ai_b_n[var0] = var1;
//#endif
                }
            }
        }
    }

    static void setMasterVolume(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_b_q) {
            u_i_l_q = 100;
//#else
        if (u_z_b_n) {
            u_i_l_n = 100;
//#endif

            try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var1 = 0; var1 < u_i_k_q; var1++) {
//#else
                for (int var1 = 0; var1 < u_i_k_n; var1++) {
//#endif
                    if (u_aplayer_a[var1] != null && u_aplayer_a[var1] != null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        ((VolumeControl)u_aplayer_a[var1].getControl("VolumeControl")).setLevel(u_ai_e_q[var1] * u_i_l_q * 100 / 10000);
//#else
                        ((VolumeControl)u_aplayer_a[var1].getControl("VolumeControl")).setLevel(u_ai_e_n[var1] * u_i_l_n * 100 / 10000);
//#endif
                    }
                }
            } catch (Exception var2) {
            }
        }
    }

    static void update() {
        if (u_thread_a != null && !u_thread_a.isAlive()) {
            u_thread_a.start();
        }
    }

    private static void um_e_292() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_b_q) {
            if (!u_z_d_q) {
                u_z_d_q = true;
//#else
        if (u_z_b_n) {
            if (!u_z_d_n) {
                u_z_d_n = true;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
                for (int var0 = 0; var0 < u_i_k_q; var0++) {
                    int[] var1 = u_ai_j_q;
//#else
                for (int var0 = 0; var0 < u_i_k_n; var0++) {
                    int[] var1 = u_ai_j_n;
//#endif
                    dequeueCommand(var0, var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    if (u_ai_j_q[5] > 0) {
                        if (u_ai_d_q[var0] == 2) {
//#else
                    if (u_ai_j_n[5] > 0) {
                        if (u_ai_d_n[var0] == 2) {
//#endif
                            boolean var2;
                            try {
                                var2 = um_a_75(var0);
                            } catch (Exception var3) {
                                var2 = false;
                            }

                            if (!var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                u_ai_d_q[var0] = 1;
//#else
                                u_ai_d_n[var0] = 1;
//#endif
                            }
                        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                        while (u_ai_j_q[5] > 0) {
//#else
                        while (u_ai_j_n[5] > 0) {
//#endif
                            try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                switch (u_ai_j_q[0]) {
//#else
                                switch (u_ai_j_n[0]) {
//#endif
                                    case 1:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        um_b_230(var0, u_ai_j_q[1], u_ai_j_q[2]);
//#else
                                        um_b_230(var0, u_ai_j_n[1], u_ai_j_n[2]);
//#endif
                                        break;
                                    case 2:
                                        releaseChannel(var0);
                                        break;
                                    case 3:
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        int var4 = u_ai_j_q[1];
                                        int var5 = u_ai_j_q[2];
                                        int var6 = u_ai_j_q[4];
                                        int var7 = u_ai_j_q[3];
//#else
                                        int var4 = u_ai_j_n[1];
                                        int var5 = u_ai_j_n[2];
                                        int var6 = u_ai_j_n[4];
                                        int var7 = u_ai_j_n[3];
//#endif
                                        int var8 = var6;
                                        int var9 = var5;
                                        int var10 = var4;
                                        int var11 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        if (!GameEngine.u_z_h_k) {
//#else
                                        if (!GameEngine.u_z_h_w) {
//#endif
                                            um_b_230(var11, var10, var9);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            if (!GameEngine.u_z_h_k && u_ai_d_q[var11] == 1 && u_aplayer_a[var11] != null) {
//#else
                                            if (!GameEngine.u_z_h_w && u_ai_d_n[var11] == 1 && u_aplayer_a[var11] != null) {
//#endif
                                                if (var8 == 0) {
                                                    u_aplayer_a[var11].setLoopCount(-1);
                                                } else {
                                                    u_aplayer_a[var11].setLoopCount(var8);
                                                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                                                ((VolumeControl)u_aplayer_a[var11].getControl("VolumeControl")).setLevel(var7 * u_i_l_q * 100 / 10000);
                                                u_aplayer_a[var11].setMediaTime(0L);
//#elif DEV_K850I_600KB
                                                ((VolumeControl)u_aplayer_a[var11].getControl("VolumeControl")).setLevel(var7 * u_i_l_n * 100 / 10000);
//#else
                                                ((VolumeControl)u_aplayer_a[var11].getControl("VolumeControl")).setLevel(var7 * u_i_l_n * 100 / 10000);
                                                u_aplayer_a[var11].setMediaTime(0L);
//#endif
                                                u_aplayer_a[var11].start();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                                u_ai_d_q[var11] = 2;
                                                u_ai_e_q[var11] = var7;
                                                u_ai_f_q[var11] = var8;
                                                u_ai_c_q[var11] = var9;
                                                u_ai_b_q[var11] = var10;
//#else
                                                u_ai_d_n[var11] = 2;
                                                u_ai_e_n[var11] = var7;
                                                u_ai_f_n[var11] = var8;
                                                u_ai_c_n[var11] = var9;
                                                u_ai_b_n[var11] = var10;
//#endif
                                            }
                                        }
                                        break;
                                    case 4:
                                        int var12 = var0;
                                        if (u_aplayer_a[var12] != null) {
                                            u_aplayer_a[var12].stop();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            u_ai_d_q[var12] = 1;
//#else
                                            u_ai_d_n[var12] = 1;
//#endif
                                        }
                                        break;
                                    case 5:
                                        int var13 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        if (u_ai_d_q[var13] == 2 && u_aplayer_a[var13] != null) {
//#else
                                        if (u_ai_d_n[var13] == 2 && u_aplayer_a[var13] != null) {
//#endif
                                            u_aplayer_a[var13].stop();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            u_ai_d_q[var13] = 3;
//#else
                                            u_ai_d_n[var13] = 3;
//#endif
                                        }
                                        break;
                                    case 6:
                                        int var14 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                        if (u_ai_d_q[var14] == 3 && u_aplayer_a[var14] != null) {
//#else
                                        if (u_ai_d_n[var14] == 3 && u_aplayer_a[var14] != null) {
//#endif
                                            u_aplayer_a[var14].start();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                                            u_ai_d_q[var14] = 2;
//#else
                                            u_ai_d_n[var14] = 2;
//#endif
                                        }
                                }
                            } catch (Exception var15) {
                            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                            var1 = u_ai_j_q;
//#else
                            var1 = u_ai_j_n;
//#endif
                            dequeueCommand(var0, var1);
                        }
                    }
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_z_d_q = false;
//#else
                u_z_d_n = false;
//#endif
            }
        }
    }

    public final void run() {
        while (u_thread_a != null) {
            um_e_292();

            try {
                Thread.sleep(83);
            } catch (Exception var0) {
            }
        }
    }

    protected static boolean um_a_75(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_z_b_q) {
//#else
        if (!u_z_b_n) {
//#endif
            return false;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return var0 < u_i_k_q && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
//#else
            return var0 < u_i_k_n && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
//#endif
        }
    }

    private static void releaseChannel(int var0) throws Exception {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_b_q) {
//#else
        if (u_z_b_n) {
//#endif
            if (u_aplayer_a[var0] != null) {
                u_aplayer_a[var0].stop();
                u_aplayer_a[var0].deallocate();
                int var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if ((var1 = u_ai_b_q[var0]) < 0 || u_aplayer_b[var1] == null) {
//#else
                if ((var1 = u_ai_b_n[var0]) < 0 || u_aplayer_b[var1] == null) {
//#endif
                    u_aplayer_a[var0].close();
                }

                u_aplayer_a[var0] = null;
                System.gc();
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_d_q[var0] = 0;
            u_ai_b_q[var0] = -1;
//#else
            u_ai_d_n[var0] = 0;
            u_ai_b_n[var0] = -1;
//#endif
        }
    }

    static int getChannelSoundId(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_z_b_q) {
//#else
        if (!u_z_b_n) {
//#endif
            return -1;
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return u_ai_b_q != null ? u_ai_b_q[var0] : -1;
//#else
            return u_ai_b_n != null ? u_ai_b_n[var0] : -1;
//#endif
        }
    }

    static void um_c_252() {
        try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var0 = 0; var0 < u_i_k_q; var0++) {
//#else
            for (int var0 = 0; var0 < u_i_k_n; var0++) {
//#endif
                um_e_294(var0);
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (GameEngine.u_z_h_k) {
//#else
            if (GameEngine.u_z_h_w) {
//#endif
                um_e_292();
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (GameEngine.u_z_h_k) {
//#else
            if (GameEngine.u_z_h_w) {
//#endif
                um_e_292();
            }
        } catch (Exception var1) {
        }
    }
}
