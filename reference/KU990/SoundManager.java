import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class SoundManager implements Runnable {
    int x;
    int y;
    int drawFlags;
    AnimatedSprite sprite;
    int k_i_d;
    int k_i_e;
    public int k_i_f;
    private int k_i_k;
    private boolean k_z_a;
    int k_i_g;
    int k_i_h;
    private static int k_i_l = 1000 / DeviceConfig.soundThreadRate;
    private static final int k_i_m = DeviceConfig.maxSoundChannels;
    static int k_i_i;
    static int k_i_j;
    private static boolean k_z_b;
    private static byte[][] k_aab_a;
    private static int[] k_ai_a;
    private static int[] k_ai_b;
    private static String[] k_astr_a;
    private static boolean k_z_c = false;
    private static Player[] k_aplayer_a;
    private static Player[] k_aplayer_b;
    private static long[] k_aj_a;
    private static int[] k_ai_c;
    private static int[] k_ai_d;
    private static int[] k_ai_e;
    private static int[] k_ai_f;
    private static int[] k_ai_g;
    private static Thread k_thread_a;
    private static SoundManager k_ow_a;
    private static int[] k_ai_h;
    private static int[] k_ai_i;
    private static int[] k_ai_j;
    private static boolean k_z_d;
    private static int[] k_ai_k;

    SoundManager() {
        this.reset();
    }

    SoundManager(AnimatedSprite sprite2, int var1, int var2) {
        this.reset();
        this.x = var1;
        this.y = var2;
        this.setSprite(sprite2);
    }

    private void reset() {
        this.x = 0;
        this.y = 0;
        this.k_i_d = -1;
        this.k_i_e = 0;
        this.sprite = null;
        this.drawFlags = 0;
        this.k_i_f = 0;
        this.k_i_k = 1;
        this.k_z_a = true;
        if (DeviceConfig.hasScaleAlphaEffect) {
            this.k_i_h = -1;
        }

        if (DeviceConfig.hasConstantAlphaEffect) {
            this.k_i_g = -1;
        }
    }

    private void setSprite(AnimatedSprite sprite2) {
        this.sprite = sprite2;
        this.setAnimation(-1, -1);
    }

    final void setAnimation(int var0, int var1) {
        if (this.k_z_a || var0 != this.k_i_d) {
            this.k_i_d = var0;
            this.setFrame(0);
            this.k_i_k = var1 - 1;
            this.k_z_a = false;
        }
    }

    private int setFrame(int var0) {
        if (this.k_i_d < 0) {
            return -1;
        }

        int frameCount = this.getFrameCount();

        while (var0 > frameCount) {
            var0 -= frameCount;
        }

        this.k_i_e = var0;
        this.k_i_f = 0;
        return var0;
    }

    private int getFrameCount() {
        return this.k_i_d >= 0 ? this.sprite.getAnimationFrameCount(this.k_i_d) : -1;
    }

    private int getFrameDurationMs() {
        return this.k_i_d >= 0 ? this.sprite.getAnimationFrameDuration(this.k_i_d, this.k_i_e) * k_i_l : 0;
    }

    final boolean isAnimationFinished() {
        if (this.k_i_d < 0) {
            return true;
        } else {
            return this.k_i_k < 0 ? false : this.k_z_a;
        }
    }

    final void draw() {
        if (this.k_i_d >= 0 && (DeviceConfig.drawFinishedAnimation || !this.k_z_a)) {
            if (DeviceConfig.hasScaleAlphaEffect || DeviceConfig.hasConstantAlphaEffect) {
                if (DeviceConfig.hasScaleAlphaEffect && this.k_i_h != -1) {
                    GameEngine.enableImageEffect(11, false);
                    int var0 = this.k_i_h;
                    GameEngine.effectParams[11][1] = var0;
                    if (DeviceConfig.hasConstantAlphaEffect && this.k_i_g != -1) {
                        int var1 = this.k_i_g;
                        GameEngine.effectParams[11][2] = var1;
                    }
                } else if (DeviceConfig.hasConstantAlphaEffect && this.k_i_g != -1) {
                    GameEngine.enableImageEffect(10, false);
                    int var2 = this.k_i_g;
                    GameEngine.effectParams[10][1] = var2;
                }
            }

            this.sprite.drawAnimationFrame(GameEngine.graphics, this.k_i_d, this.k_i_e, this.x, this.y, this.drawFlags, 0, 0);
            if (DeviceConfig.hasScaleAlphaEffect || DeviceConfig.hasConstantAlphaEffect) {
                GameEngine.enabledEffectMask &= -3553;
            }
        }
    }

    final void update(int var0) {
        if (!this.k_z_a && this.k_i_d >= 0) {
            int frameDurationMs = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || frameDurationMs != 0) {
                if (DeviceConfig.advanceOneAnimationFramePerUpdate) {
                    if (this.k_i_f >= frameDurationMs) {
                        this.k_i_f -= frameDurationMs;
                        if (this.k_i_e < this.sprite.getAnimationFrameCount(this.k_i_d) - 1) {
                            this.k_i_e++;
                        } else if (this.k_i_k == 0) {
                            this.k_z_a = true;
                        } else {
                            if (this.k_i_k > 0) {
                                this.k_i_k--;
                            }

                            this.k_i_e = 0;
                        }
                    }
                } else {
                    while (this.k_i_f >= frameDurationMs) {
                        this.k_i_f -= frameDurationMs;
                        if (this.k_i_e < this.sprite.getAnimationFrameCount(this.k_i_d) - 1) {
                            this.k_i_e++;
                        } else {
                            if (this.k_i_k == 0) {
                                this.k_z_a = true;
                                break;
                            }

                            if (this.k_i_k > 0) {
                                this.k_i_k--;
                            }

                            this.k_i_e = 0;
                        }

                        frameDurationMs = this.getFrameDurationMs();
                        if (DeviceConfig.zeroDurationFrameHolds && frameDurationMs == 0) {
                            break;
                        }
                    }
                }

                this.k_i_f += var0;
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
        if (k_z_b) {
            int var6 = k_ai_i[var0];
            int var7 = k_ai_j[var0];
            int var8 = wrapRingIndex(var6 + var7);

            for (int var9 = 0; var9 < var7; var9++) {
                int var10 = wrapRingIndex(var8 - var9 - 1);
                var10 = ringOffset(var0, var10);
                if (k_ai_h[var10 + 0] == var1 && (var1 != 3 && var1 != 1 || k_ai_h[var10 + 2] >= var3)) {
                    k_ai_h[var10 + 0] = 0;
                }
            }

            int var11 = ringOffset(var0, var8);
            k_ai_h[var11 + 0] = var1;
            k_ai_h[var11 + 1] = var2;
            k_ai_h[var11 + 2] = var3;
            k_ai_h[var11 + 3] = var4;
            k_ai_h[var11 + 4] = var5;
            k_ai_j[var0]++;
        }
    }

    private static synchronized void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
        enqueueCommand(var0, var1, var2, var3, var4, var5);
    }

    private static void postCommand(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.useSoundCommandThread && DeviceConfig.synchronizeSoundQueue) {
            enqueueCommandSync(var0, var1, var2, var3, var4, var5);
        } else {
            enqueueCommand(var0, var1, var2, var3, var4, var5);
        }
    }

    private static final void postSimpleCommand(int var0, int var1) {
        postCommand(var0, var1, -1, -1, -1, -1);
    }

    private static void dequeueCommand(int var0, int[] ints) {
        ints[5] = k_ai_j[var0];
        if (k_ai_j[var0] > 0) {
            int var2 = ringOffset(var0, k_ai_i[var0]);
            System.arraycopy(k_ai_h, var2, ints, 0, 5);
            k_ai_i[var0] = wrapRingIndex(k_ai_i[var0] + 1);
            k_ai_j[var0]--;
        }
    }

    private static synchronized void dequeueCommandSync(int var0, int[] ints) {
        dequeueCommand(var0, ints);
    }

    private static void fetchCommand(int var0, int[] ints) {
        if (DeviceConfig.useSoundCommandThread && DeviceConfig.synchronizeSoundQueue) {
            dequeueCommandSync(var0, ints);
        } else {
            dequeueCommand(var0, ints);
        }
    }

    static void init(int var0) throws Exception {
        if (DeviceConfig.hasSound) {
            k_aplayer_a = new Player[k_i_m];
            if (DeviceConfig.preloadSoundPlayers) {
                k_aplayer_b = new Player[var0];
            }

            k_ai_c = new int[k_i_m];
            k_ai_d = new int[k_i_m];
            k_ai_e = new int[k_i_m];
            k_ai_f = new int[k_i_m];
            k_ai_g = new int[k_i_m];
            k_ai_h = new int[k_i_m * 7 * 5];
            k_ai_i = new int[k_i_m];
            k_ai_j = new int[k_i_m];
            k_ai_k = new int[6];

            for (int var1 = 0; var1 < k_i_m; var1++) {
                k_ai_c[var1] = -1;
                k_ai_i[var1] = 0;
                k_ai_j[var1] = 0;
            }

            k_i_j = var0;
            k_aab_a = new byte[k_i_j][];
            k_ai_a = new int[k_i_j];
            if (DeviceConfig.createPlayersFromUrl) {
                k_astr_a = new String[k_i_j];
            }

            if (DeviceConfig.trackPlayerStartTime) {
                k_ai_b = new int[k_i_j];
                k_aj_a = new long[k_i_m];
            }

            k_i_i = 100;
            k_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                k_ow_a = new SoundManager();
                k_thread_a = new Thread(k_ow_a);
                k_thread_a.start();
            }
        }
    }

    static void storeSound(byte[] bytes, int var1, int var2, boolean var3) throws Exception {
        if (DeviceConfig.hasSound && k_z_b) {
            k_aab_a[var2] = bytes;
            k_ai_a[var2] = var1;
            if (DeviceConfig.preloadSoundPlayers && var3) {
                k_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(k_aab_a[var2]), GameEngine.getMimeType(k_ai_a[var2]));
                if (DeviceConfig.realizePlayersOnLoad) {
                    k_aplayer_b[var2].realize();
                    if (DeviceConfig.prefetchPlayersOnLoad) {
                        k_aplayer_b[var2].prefetch();
                    }
                }

                k_aab_a[var2] = null;
            }
        }
    }

    static final void postRelease(int var0) {
        if (DeviceConfig.hasSound) {
            postCommand(var0, 2, -1, -1, -1, -1);
        }
    }

    static void postPlay(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0 || var3 == 0) {
                return;
            }

            postCommand(var0, 3, var1, var4, var3, var2);
        }
    }

    static final void postStop(int var0) {
        if (DeviceConfig.hasSound) {
            postSimpleCommand(var0, 4);
        }
    }

    private static void prepareChannel(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound && (k_ai_e[var0] != 2 || k_ai_d[var0] >= var2) && (k_ai_c[var0] != var1 || k_ai_e[var0] == 0)) {
            releaseChannel(var0);
            if (DeviceConfig.preloadSoundPlayers) {
                k_aplayer_a[var0] = k_aplayer_b[var1];
            }

            if (DeviceConfig.createPlayersFromUrl && k_aplayer_a[var0] == null && k_astr_a[var1] != null) {
                k_z_c = true;
                k_aplayer_a[var0] = Manager.createPlayer(k_astr_a[var1]);
                k_z_c = false;
            }

            if (k_aplayer_a[var0] == null) {
                if (k_aab_a[var1] == null) {
                    return;
                }

                k_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(k_aab_a[var1]), GameEngine.getMimeType(k_ai_a[var1]));
            }

            if (k_aplayer_a[var0] != null) {
                if (!DeviceConfig.realizePlayersOnLoad) {
                    k_aplayer_a[var0].realize();
                }

                if (!DeviceConfig.prefetchPlayersOnLoad) {
                    k_aplayer_a[var0].prefetch();
                }

                k_ai_e[var0] = 1;
                k_ai_c[var0] = var1;
            }
        }
    }

    private static void startChannel(int var0, int var1, int var2, int var3, int var4) throws Exception {
        if (DeviceConfig.hasSound && !GameEngine.isPaused) {
            prepareChannel(var0, var1, var2);
            if (!GameEngine.isPaused && k_ai_e[var0] == 1 && k_aplayer_a[var0] != null) {
                if (var3 == 0) {
                    k_aplayer_a[var0].setLoopCount(-1);
                } else {
                    k_aplayer_a[var0].setLoopCount(var3);
                }

                if (DeviceConfig.setVolumeViaVolumeControl) {
                    ((VolumeControl)k_aplayer_a[var0].getControl("VolumeControl")).setLevel(var4 * k_i_i * 100 / 10000);
                }

                if (DeviceConfig.rewindPlayerBeforeStart) {
                    k_aplayer_a[var0].setMediaTime(0L);
                }

                k_aplayer_a[var0].start();
                k_ai_e[var0] = 2;
                k_ai_f[var0] = var4;
                k_ai_g[var0] = var3;
                k_ai_d[var0] = var2;
                k_ai_c[var0] = var1;
                if (DeviceConfig.trackPlayerStartTime) {
                    k_aj_a[var0] = System.currentTimeMillis();
                }
            }
        }
    }

    static void setMasterVolume(int var0) throws Exception {
        if (DeviceConfig.hasSound && k_z_b) {
            k_i_i = var0;

            try {
                for (int var1 = 0; var1 < k_i_m; var1++) {
                    if (k_aplayer_a[var1] != null && k_aplayer_a[var1] != null && DeviceConfig.setVolumeViaVolumeControl) {
                        ((VolumeControl)k_aplayer_a[var1].getControl("VolumeControl")).setLevel(k_ai_f[var1] * k_i_i * 100 / 10000);
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    private static void stopPlayer(int var0) throws Exception {
        if (k_aplayer_a[var0] != null) {
            k_aplayer_a[var0].stop();
            k_ai_e[var0] = 1;
            if (DeviceConfig.releasePlayerWhenStopped) {
                releaseChannel(var0);
            }

            if (DeviceConfig.trackPlayerStartTime) {
                k_aj_a[var0] = 0L;
            }
        }
    }

    private static void pausePlayer(int var0) throws Exception {
        if (k_ai_e[var0] == 2 && k_aplayer_a[var0] != null) {
            k_aplayer_a[var0].stop();
            k_ai_e[var0] = 3;
        }
    }

    private static void resumePlayer(int var0) throws Exception {
        if (k_ai_e[var0] == 3 && k_aplayer_a[var0] != null) {
            k_aplayer_a[var0].start();
            k_ai_e[var0] = 2;
        }
    }

    static void km_b_407() {
        if (DeviceConfig.useSoundCommandThread) {
            if (k_thread_a != null && !k_thread_a.isAlive()) {
                k_thread_a.start();
                return;
            }
        } else {
            processCommands();
        }
    }

    private static void processCommands() {
        if (DeviceConfig.hasSound && k_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (k_z_d) {
                    return;
                }

                k_z_d = true;
            }

            for (int var0 = 0; var0 < k_i_m; var0++) {
                fetchCommand(var0, k_ai_k);
                if (k_ai_k[5] > 0) {
                    if (k_ai_e[var0] == 2) {
                        boolean var1;
                        try {
                            var1 = isChannelPlaying(var0);
                        } catch (Exception e) {
                            var1 = false;
                        }

                        if (!var1) {
                            k_ai_e[var0] = 1;
                        }
                    }

                    for (; k_ai_k[5] > 0; fetchCommand(var0, k_ai_k)) {
                        try {
                            switch (k_ai_k[0]) {
                                case 1:
                                    prepareChannel(var0, k_ai_k[1], k_ai_k[2]);
                                    break;
                                case 2:
                                    releaseChannel(var0);
                                    break;
                                case 3:
                                    startChannel(var0, k_ai_k[1], k_ai_k[2], k_ai_k[4], k_ai_k[3]);
                                    break;
                                case 4:
                                    stopPlayer(var0);
                                    break;
                                case 5:
                                    pausePlayer(var0);
                                    break;
                                case 6:
                                    resumePlayer(var0);
                            }
                        } catch (Exception e2) {
                        }
                    }
                }
            }

            if (DeviceConfig.useSoundCommandThread) {
                k_z_d = false;
            }
        }
    }

    public final void run() {
        while (k_thread_a != null) {
            processCommands();

            try {
                Thread.sleep(1000 / DeviceConfig.targetFramesPerSecond);
            } catch (Exception e) {
            }
        }
    }

    protected static boolean isChannelPlaying(int var0) throws Exception {
        if (!DeviceConfig.hasSound || !k_z_b) {
            return false;
        }

        if (var0 < k_i_m && k_aplayer_a[var0] != null) {
            if (DeviceConfig.trackPlayerStartTime) {
                int var1;
                if ((var1 = getChannelSoundId(var0)) < 0) {
                    return false;
                }

                if (k_ai_g[var0] != 0 && System.currentTimeMillis() - k_aj_a[var0] > k_ai_b[var1] * k_ai_g[var0]) {
                    return false;
                }
            } else if (k_aplayer_a[var0].getState() != 400) {
                return false;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void releaseChannel(int var0) throws Exception {
        if (DeviceConfig.hasSound && k_z_b) {
            if (k_aplayer_a[var0] != null) {
                k_aplayer_a[var0].stop();
                if (!DeviceConfig.prefetchPlayersOnLoad) {
                    k_aplayer_a[var0].deallocate();
                }

                int var1;
                if (!DeviceConfig.preloadSoundPlayers || (var1 = k_ai_c[var0]) < 0 || k_aplayer_b[var1] == null) {
                    k_aplayer_a[var0].close();
                }

                k_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            k_ai_e[var0] = 0;
            k_ai_c[var0] = -1;
        }
    }

    private static void stopAllChannels() {
        for (int var0 = 0; var0 < k_i_m; var0++) {
            postStop(var0);
        }

        if (!DeviceConfig.useSoundCommandThread) {
            km_b_407();
        } else if (GameEngine.isPaused) {
            processCommands();
        }
    }

    static int getChannelSoundId(int var0) {
        if (!k_z_b) {
            return -1;
        } else {
            return k_ai_c != null ? k_ai_c[var0] : -1;
        }
    }

    static void onGamePaused() {
        if (DeviceConfig.stopSoundsOnPause && (!k_z_c || !DeviceConfig.createPlayersFromUrl)) {
            try {
                stopAllChannels();
                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    processCommands();
                }

                return;
            } catch (Exception e) {
            }
        }
    }
}
