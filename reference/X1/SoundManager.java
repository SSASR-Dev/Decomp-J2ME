import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class SoundManager implements Runnable {
    private int x;
    private int y;
    private int drawFlags;
    AnimatedSprite sprite;
    private int u_i_d;
    private int u_i_e;
    private int u_i_f;
    private int u_i_g;
    private boolean u_z_a;
    private static int u_i_h = 1000 / DeviceConfig.soundThreadRate;
    private static final int u_i_i = DeviceConfig.maxSoundChannels;
    private static int u_i_j;
    private static int u_i_k;
    private static boolean u_z_b;
    private static byte[][] u_aab_a;
    private static int[] u_ai_a;
    private static boolean u_z_c = false;
    private static Player[] u_aplayer_a;
    private static Player[] u_aplayer_b;
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_ow_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;

    SoundManager() {
        this.reset();
    }

    SoundManager(AnimatedSprite sprite2, int var1, int var2) {
        this.reset();
        this.x = var1;
        this.y = var2;
        sprite2 = sprite2;
        SoundManager var3 = this;
        this.sprite = sprite2;
        var3.um_a_82(-1, -1);
    }

    private void reset() {
        this.x = 0;
        this.y = 0;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.sprite = null;
        this.drawFlags = 0;
        this.u_i_f = 0;
        this.u_i_g = 1;
        this.u_z_a = true;
    }

    final void um_a_82(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_71(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
        }
    }

    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_81(this.u_i_d, this.u_i_e) * u_i_h : 0;
    }

    final boolean isAnimationFinished() {
        if (this.u_i_d < 0) {
            return true;
        } else {
            return this.u_i_g < 0 ? false : this.u_z_a;
        }
    }

    final void um_a_68() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_170(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
            }
        }
    }

    final void um_a_76(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.storeModuleDataPerModule || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_71(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
                        }

                        if (this.u_i_g > 0) {
                            this.u_i_g--;
                        }

                        this.u_i_e = 0;
                    }

                    var0 = this.getFrameDurationMs();
                    if (DeviceConfig.storeModuleDataPerModule && var0 == 0) {
                        break;
                    }
                }

                this.u_i_f += 50;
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
        if (u_z_b) {
            int var6 = u_ai_h[var0];
            int var7 = u_ai_i[var0];
            var6 = wrapRingIndex(var6 + var7);

            for (int var8 = 0; var8 < var7; var8++) {
                int var9 = wrapRingIndex(var6 - var8 - 1);
                var9 = ringOffset(var0, var9);
                if (u_ai_g[var9] == var1 && (var1 != 3 && var1 != 1 || u_ai_g[var9 + 2] >= var3)) {
                    u_ai_g[var9] = 0;
                }
            }

            int var10 = ringOffset(var0, var6);
            u_ai_g[var10] = var1;
            u_ai_g[var10 + 1] = var2;
            u_ai_g[var10 + 2] = var3;
            u_ai_g[var10 + 3] = var4;
            u_ai_g[var10 + 4] = var5;
            u_ai_i[var0]++;
        }
    }

    private static void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
        enqueueCommand(var0, var1, var2, var3, var4, var5);
    }

    private static void dequeueCommand(int var0, int[] ints) {
        ints[5] = u_ai_i[var0];
        if (u_ai_i[var0] > 0) {
            int var2 = ringOffset(var0, u_ai_h[var0]);
            System.arraycopy(u_ai_g, var2, ints, 0, 5);
            u_ai_h[var0] = wrapRingIndex(u_ai_h[var0] + 1);
            u_ai_i[var0]--;
        }
    }

    static void um_b_246(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
            if (DeviceConfig.preloadSoundPlayers) {
                u_aplayer_b = new Player[23];
            }

            u_ai_b = new int[u_i_i];
            u_ai_c = new int[u_i_i];
            u_ai_d = new int[u_i_i];
            u_ai_e = new int[u_i_i];
            u_ai_f = new int[u_i_i];
            u_ai_g = new int[u_i_i * 7 * 5];
            u_ai_h = new int[u_i_i];
            u_ai_i = new int[u_i_i];
            u_ai_j = new int[6];

            for (int var1 = 0; var1 < u_i_i; var1++) {
                u_ai_b[var1] = -1;
                u_ai_h[var1] = 0;
                u_ai_i[var1] = 0;
            }

            u_i_k = 23;
            u_aab_a = new byte[23][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_ow_a = new SoundManager();
                (u_thread_a = new Thread(u_ow_a)).start();
            }
        }
    }

    static void um_a_157(String text, int var1, boolean param2) throws Exception { int var2 = param2 ? 1 : 0;
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                if (var1 >= 0) {
                    GameEngine.um_a_149(text);
                    byte[] bytes = GameEngine.um_a_78(var1);
                    boolean var4 = (var2 != 0);
                    var2 = var1;
                    var1 = GameEngine.u_i_j2;
                    byte[] bytes2 = bytes;
                    if (DeviceConfig.hasSound && u_z_b) {
                        u_aab_a[var2] = bytes2;
                        u_ai_a[var2] = var1;
                        if (DeviceConfig.preloadSoundPlayers && var4) {
                            u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var2]), GameEngine.getMimeType(u_ai_a[var2]));
                            if (DeviceConfig.realizePlayersOnLoad) {
                                u_aplayer_b[var2].realize();
                                if (DeviceConfig.prefetchPlayersOnLoad) {
                                    u_aplayer_b[var2].prefetch();
                                }
                            }

                            u_aab_a[var2] = null;
                        }
                    }
                }
            }
        }
    }

    static final void postRelease(int var0) {
        if (DeviceConfig.hasSound) {
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void postPrepare(int var0, int var1, int var2) {
        if (DeviceConfig.hasSound) {
            if (var1 >= 0) {
                enqueueCommandSync(var0, 1, var1, var2, -1, -1);
            }
        }
    }

    static void um_a_93(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_303(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void prepareChannel(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (DeviceConfig.preloadSoundPlayers) {
                        u_aplayer_a[var0] = u_aplayer_b[var1];
                    }

                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }

                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        if (!DeviceConfig.realizePlayersOnLoad) {
                            u_aplayer_a[var0].realize();
                        }

                        if (!DeviceConfig.prefetchPlayersOnLoad) {
                            u_aplayer_a[var0].prefetch();
                        }

                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void setMasterVolume(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;

                try {
                    for (int var1 = 0; var1 < u_i_i; var1++) {
                        if (u_aplayer_a[var1] != null && u_aplayer_a[var1] != null && DeviceConfig.setVolumeViaVolumeControl) {
                            ((VolumeControl)u_aplayer_a[var1].getControl("VolumeControl")).setLevel(u_ai_e[var1] * u_i_j * 100 / 10000);
                        }
                    }
                } catch (Exception e) {
                }
            }
        }
    }

    static void update() {
        if (DeviceConfig.useSoundCommandThread) {
            if (u_thread_a != null && !u_thread_a.isAlive()) {
                u_thread_a.start();
                return;
            }
        } else {
            um_e_317();
        }
    }

    private static void um_e_317() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] ints = u_ai_j;
                dequeueCommand(var0, ints);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
                        try {
                            var2 = um_a_77(var0);
                        } catch (Exception e) {
                            var2 = false;
                        }

                        if (!var2) {
                            u_ai_d[var0] = 1;
                        }
                    }

                    while (u_ai_j[5] > 0) {
                        try {
                            switch (u_ai_j[0]) {
                                case 1:
                                    prepareChannel(var0, u_ai_j[1], u_ai_j[2]);
                                    break;
                                case 2:
                                    releaseChannel(var0);
                                    break;
                                case 3:
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.isPaused) {
                                        prepareChannel(var11, var10, var9);
                                        if (!GameEngine.isPaused && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            if (DeviceConfig.setVolumeViaVolumeControl) {
                                                ((VolumeControl)u_aplayer_a[var11].getControl("VolumeControl")).setLevel(var7 * u_i_j * 100 / 10000);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
                                    break;
                                case 4:
                                    int var12 = var0;
                                    if (u_aplayer_a[var12] != null) {
                                        u_aplayer_a[var12].stop();
                                        u_ai_d[var12] = 1;
                                        if (DeviceConfig.releasePlayerWhenStopped) {
                                            releaseChannel(var12);
                                        }
                                    }
                                    break;
                                case 5:
                                    int var13 = var0;
                                    if (u_ai_d[var13] == 2 && u_aplayer_a[var13] != null) {
                                        u_aplayer_a[var13].stop();
                                        u_ai_d[var13] = 3;
                                    }
                                    break;
                                case 6:
                                    int var14 = var0;
                                    if (u_ai_d[var14] == 3 && u_aplayer_a[var14] != null) {
                                        u_aplayer_a[var14].start();
                                        u_ai_d[var14] = 2;
                                    }
                            }
                        } catch (Exception e2) {
                        }

                        ints = u_ai_j;
                        dequeueCommand(var0, ints);
                    }
                }
            }

            if (DeviceConfig.useSoundCommandThread) {
                u_z_d = false;
            }
        }
    }

    public final void run() {
        while (u_thread_a != null) {
            um_e_317();

            try {
                Thread.sleep(1000 / DeviceConfig.targetFramesPerSecond);
            } catch (Exception e) {
            }
        }
    }

    protected static boolean um_a_77(int var0) {
        if (!DeviceConfig.hasSound || !u_z_b) {
            return false;
        } else {
            return var0 < u_i_i && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
        }
    }

    private static void releaseChannel(int var0) throws Exception {
        if (DeviceConfig.hasSound && u_z_b) {
            if (u_aplayer_a[var0] != null) {
                u_aplayer_a[var0].stop();
                if (!DeviceConfig.prefetchPlayersOnLoad) {
                    u_aplayer_a[var0].deallocate();
                }

                int var1;
                if (!DeviceConfig.preloadSoundPlayers || (var1 = u_ai_b[var0]) < 0 || u_aplayer_b[var1] == null) {
                    u_aplayer_a[var0].close();
                }

                u_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
        }
    }

    static int getChannelSoundId(int var0) {
        if (!u_z_b) {
            return -1;
        } else {
            return u_ai_b != null ? u_ai_b[var0] : -1;
        }
    }

    static void um_c_277() {
        if (DeviceConfig.stopSoundsOnPause) {
            try {
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_303(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.isPaused) {
                    um_e_317();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    um_e_317();
                }

                return;
            } catch (Exception e) {
            }
        }
    }
}
