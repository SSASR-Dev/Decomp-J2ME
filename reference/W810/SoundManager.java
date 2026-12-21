import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

final class SoundManager implements Runnable {
    int x;
    int y;
    int drawFlags;
    AnimatedSprite sprite;
    int animationId;
    int frameIndex;
    public int frameTimeMs;
    private int remainingLoops;
    private boolean isFinished;
    int constantAlphaEffectParam;
    int scaleAlphaEffectParam;
    private static int threadSleepMs = 1000 / DeviceConfig.soundThreadRate;
    private static final int CHANNEL_COUNT = DeviceConfig.maxSoundChannels;
    static int masterVolume;
    static int soundCount;
    private static boolean isInitialised;
    private static byte[][] soundData;
    private static int[] soundFormats;
    private static int[] soundDurationsMs;
    private static String[] soundUrls;
    private static boolean isCreatingFromUrl = false;
    private static Player[] channelPlayers;
    private static Player[] preloadedPlayers;
    private static long[] channelStartTimeMs;
    private static int[] channelSoundId;
    private static int[] channelPriority;
    private static int[] channelState;
    private static int[] channelVolume;
    private static int[] channelLoopCount;
    private static Thread soundThread;
    private static SoundManager threadRunnable;
    private static int[] commandRing;
    private static int[] commandRingHead;
    private static int[] commandRingCount;
    private static boolean isProcessingCommands;
    private static int[] currentCommand;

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
        this.animationId = -1;
        this.frameIndex = 0;
        this.sprite = null;
        this.drawFlags = 0;
        this.frameTimeMs = 0;
        this.remainingLoops = 1;
        this.isFinished = true;
        if (DeviceConfig.hasScaleAlphaEffect) {
            this.scaleAlphaEffectParam = -1;
        }

        if (DeviceConfig.hasConstantAlphaEffect) {
            this.constantAlphaEffectParam = -1;
        }
    }

    private void setSprite(AnimatedSprite sprite2) {
        this.sprite = sprite2;
        this.setAnimation(-1, -1);
    }

    final void setAnimation(int var0, int var1) {
        if (this.isFinished || var0 != this.animationId) {
            this.animationId = var0;
            this.setFrame(0);
            this.remainingLoops = var1 - 1;
            this.isFinished = false;
        }
    }

    private int setFrame(int var0) {
        if (this.animationId < 0) {
            return -1;
        }

        int frameCount = this.getFrameCount();

        while (var0 > frameCount) {
            var0 -= frameCount;
        }

        this.frameIndex = var0;
        this.frameTimeMs = 0;
        return var0;
    }

    private int getFrameCount() {
        return this.animationId >= 0 ? this.sprite.getAnimationFrameCount(this.animationId) : -1;
    }

    private int getFrameDurationMs() {
        return this.animationId >= 0 ? this.sprite.getAnimationFrameDuration(this.animationId, this.frameIndex) * threadSleepMs : 0;
    }

    final boolean isAnimationFinished() {
        if (this.animationId < 0) {
            return true;
        } else {
            return this.remainingLoops < 0 ? false : this.isFinished;
        }
    }

    final void draw() {
        if (this.animationId >= 0 && (DeviceConfig.drawFinishedAnimation || !this.isFinished)) {
            if (DeviceConfig.hasScaleAlphaEffect || DeviceConfig.hasConstantAlphaEffect) {
                if (DeviceConfig.hasScaleAlphaEffect && this.scaleAlphaEffectParam != -1) {
                    GameEngine.enableImageEffect(11, false);
                    int scaleAlphaEffectParam2 = this.scaleAlphaEffectParam;
                    GameEngine.effectParams[11][1] = scaleAlphaEffectParam2;
                    if (DeviceConfig.hasConstantAlphaEffect && this.constantAlphaEffectParam != -1) {
                        int constantAlphaEffectParam2 = this.constantAlphaEffectParam;
                        GameEngine.effectParams[11][2] = constantAlphaEffectParam2;
                    }
                } else if (DeviceConfig.hasConstantAlphaEffect && this.constantAlphaEffectParam != -1) {
                    GameEngine.enableImageEffect(10, false);
                    int constantAlphaEffectParam3 = this.constantAlphaEffectParam;
                    GameEngine.effectParams[10][1] = constantAlphaEffectParam3;
                }
            }

            this.sprite.drawAnimationFrame(GameEngine.graphics, this.animationId, this.frameIndex, this.x, this.y, this.drawFlags, 0, 0);
            if (DeviceConfig.hasScaleAlphaEffect || DeviceConfig.hasConstantAlphaEffect) {
                GameEngine.enabledEffectMask &= -3553;
            }
        }
    }

    final void update(int var0) {
        if (!this.isFinished && this.animationId >= 0) {
            int frameDurationMs = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || frameDurationMs != 0) {
                if (DeviceConfig.advanceOneAnimationFramePerUpdate) {
                    if (this.frameTimeMs >= frameDurationMs) {
                        this.frameTimeMs -= frameDurationMs;
                        if (this.frameIndex < this.sprite.getAnimationFrameCount(this.animationId) - 1) {
                            this.frameIndex++;
                        } else if (this.remainingLoops == 0) {
                            this.isFinished = true;
                        } else {
                            if (this.remainingLoops > 0) {
                                this.remainingLoops--;
                            }

                            this.frameIndex = 0;
                        }
                    }
                } else {
                    while (this.frameTimeMs >= frameDurationMs) {
                        this.frameTimeMs -= frameDurationMs;
                        if (this.frameIndex < this.sprite.getAnimationFrameCount(this.animationId) - 1) {
                            this.frameIndex++;
                        } else {
                            if (this.remainingLoops == 0) {
                                this.isFinished = true;
                                break;
                            }

                            if (this.remainingLoops > 0) {
                                this.remainingLoops--;
                            }

                            this.frameIndex = 0;
                        }

                        frameDurationMs = this.getFrameDurationMs();
                        if (DeviceConfig.zeroDurationFrameHolds && frameDurationMs == 0) {
                            break;
                        }
                    }
                }

                this.frameTimeMs += var0;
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
        if (isInitialised) {
            int var6 = commandRingHead[var0];
            int var7 = commandRingCount[var0];
            int var8 = wrapRingIndex(var6 + var7);

            for (int var9 = 0; var9 < var7; var9++) {
                int var10 = wrapRingIndex(var8 - var9 - 1);
                var10 = ringOffset(var0, var10);
                if (commandRing[var10 + 0] == var1 && (var1 != 3 && var1 != 1 || commandRing[var10 + 2] >= var3)) {
                    commandRing[var10 + 0] = 0;
                }
            }

            int var11 = ringOffset(var0, var8);
            commandRing[var11 + 0] = var1;
            commandRing[var11 + 1] = var2;
            commandRing[var11 + 2] = var3;
            commandRing[var11 + 3] = var4;
            commandRing[var11 + 4] = var5;
            commandRingCount[var0]++;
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
        ints[5] = commandRingCount[var0];
        if (commandRingCount[var0] > 0) {
            int var2 = ringOffset(var0, commandRingHead[var0]);
            System.arraycopy(commandRing, var2, ints, 0, 5);
            commandRingHead[var0] = wrapRingIndex(commandRingHead[var0] + 1);
            commandRingCount[var0]--;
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
            channelPlayers = new Player[CHANNEL_COUNT];
            if (DeviceConfig.preloadSoundPlayers) {
                preloadedPlayers = new Player[var0];
            }

            channelSoundId = new int[CHANNEL_COUNT];
            channelPriority = new int[CHANNEL_COUNT];
            channelState = new int[CHANNEL_COUNT];
            channelVolume = new int[CHANNEL_COUNT];
            channelLoopCount = new int[CHANNEL_COUNT];
            commandRing = new int[CHANNEL_COUNT * 7 * 5];
            commandRingHead = new int[CHANNEL_COUNT];
            commandRingCount = new int[CHANNEL_COUNT];
            currentCommand = new int[6];

            for (int var1 = 0; var1 < CHANNEL_COUNT; var1++) {
                channelSoundId[var1] = -1;
                commandRingHead[var1] = 0;
                commandRingCount[var1] = 0;
            }

            soundCount = var0;
            soundData = new byte[soundCount][];
            soundFormats = new int[soundCount];
            if (DeviceConfig.createPlayersFromUrl) {
                soundUrls = new String[soundCount];
            }

            if (DeviceConfig.trackPlayerStartTime) {
                soundDurationsMs = new int[soundCount];
                channelStartTimeMs = new long[CHANNEL_COUNT];
            }

            masterVolume = 100;
            isInitialised = true;
            if (DeviceConfig.useSoundCommandThread) {
                threadRunnable = new SoundManager();
                soundThread = new Thread(threadRunnable);
                soundThread.start();
            }
        }
    }

    static void loadSoundFromPack(String text, int var1, boolean var2) throws Exception {
        if (DeviceConfig.hasSound && isInitialised && var1 >= 0) {
            GameEngine.openPack(text);
            storeSound(GameEngine.readPackEntry(var1), GameEngine.entryTypeId, var1, var2);
        }
    }

    private static void storeSound(byte[] bytes, int var1, int var2, boolean var3) throws Exception {
        if (DeviceConfig.hasSound && isInitialised) {
            soundData[var2] = bytes;
            soundFormats[var2] = var1;
            if (DeviceConfig.preloadSoundPlayers && var3) {
                preloadedPlayers[var2] = Manager.createPlayer(new ByteArrayInputStream(soundData[var2]), GameEngine.getMimeType(soundFormats[var2]));
                if (DeviceConfig.realizePlayersOnLoad) {
                    preloadedPlayers[var2].realize();
                    if (DeviceConfig.prefetchPlayersOnLoad) {
                        preloadedPlayers[var2].prefetch();
                    }
                }

                soundData[var2] = null;
            }
        }
    }

    static final void postRelease(int var0) {
        if (DeviceConfig.hasSound) {
            postCommand(var0, 2, -1, -1, -1, -1);
        }
    }

    static void postPrepare(int var0, int var1, int var2) {
        if (DeviceConfig.hasSound && var1 >= 0) {
            postCommand(var0, 1, var1, var2, -1, -1);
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
        if (DeviceConfig.hasSound && (channelState[var0] != 2 || channelPriority[var0] >= var2) && (channelSoundId[var0] != var1 || channelState[var0] == 0)) {
            releaseChannel(var0);
            if (DeviceConfig.preloadSoundPlayers) {
                channelPlayers[var0] = preloadedPlayers[var1];
            }

            if (DeviceConfig.createPlayersFromUrl && channelPlayers[var0] == null && soundUrls[var1] != null) {
                isCreatingFromUrl = true;
                channelPlayers[var0] = Manager.createPlayer(soundUrls[var1]);
                isCreatingFromUrl = false;
            }

            if (channelPlayers[var0] == null) {
                if (soundData[var1] == null) {
                    return;
                }

                channelPlayers[var0] = Manager.createPlayer(new ByteArrayInputStream(soundData[var1]), GameEngine.getMimeType(soundFormats[var1]));
            }

            if (channelPlayers[var0] != null) {
                if (!DeviceConfig.realizePlayersOnLoad) {
                    channelPlayers[var0].realize();
                }

                if (!DeviceConfig.prefetchPlayersOnLoad) {
                    channelPlayers[var0].prefetch();
                }

                channelState[var0] = 1;
                channelSoundId[var0] = var1;
            }
        }
    }

    private static void startChannel(int var0, int var1, int var2, int var3, int var4) throws Exception {
        if (DeviceConfig.hasSound && !GameEngine.isPaused) {
            prepareChannel(var0, var1, var2);
            if (!GameEngine.isPaused && channelState[var0] == 1 && channelPlayers[var0] != null) {
                if (var3 == 0) {
                    channelPlayers[var0].setLoopCount(-1);
                } else {
                    channelPlayers[var0].setLoopCount(var3);
                }

                if (DeviceConfig.setVolumeViaVolumeControl) {
                    ((VolumeControl)channelPlayers[var0].getControl("VolumeControl")).setLevel(var4 * masterVolume * 100 / 10000);
                }

                if (DeviceConfig.rewindPlayerBeforeStart) {
                    channelPlayers[var0].setMediaTime(0L);
                }

                channelPlayers[var0].start();
                channelState[var0] = 2;
                channelVolume[var0] = var4;
                channelLoopCount[var0] = var3;
                channelPriority[var0] = var2;
                channelSoundId[var0] = var1;
                if (DeviceConfig.trackPlayerStartTime) {
                    channelStartTimeMs[var0] = System.currentTimeMillis();
                }
            }
        }
    }

    static void setMasterVolume(int var0) throws Exception {
        if (DeviceConfig.hasSound && isInitialised) {
            masterVolume = var0;

            try {
                for (int var1 = 0; var1 < CHANNEL_COUNT; var1++) {
                    if (channelPlayers[var1] != null && channelPlayers[var1] != null && DeviceConfig.setVolumeViaVolumeControl) {
                        ((VolumeControl)channelPlayers[var1].getControl("VolumeControl")).setLevel(channelVolume[var1] * masterVolume * 100 / 10000);
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    private static void stopPlayer(int var0) throws Exception {
        if (channelPlayers[var0] != null) {
            channelPlayers[var0].stop();
            channelState[var0] = 1;
            if (DeviceConfig.releasePlayerWhenStopped) {
                releaseChannel(var0);
            }

            if (DeviceConfig.trackPlayerStartTime) {
                channelStartTimeMs[var0] = 0L;
            }
        }
    }

    private static void pausePlayer(int var0) throws Exception {
        if (channelState[var0] == 2 && channelPlayers[var0] != null) {
            channelPlayers[var0].stop();
            channelState[var0] = 3;
        }
    }

    private static void resumePlayer(int var0) throws Exception {
        if (channelState[var0] == 3 && channelPlayers[var0] != null) {
            channelPlayers[var0].start();
            channelState[var0] = 2;
        }
    }

    static void update() {
        if (DeviceConfig.useSoundCommandThread) {
            if (soundThread != null && !soundThread.isAlive()) {
                soundThread.start();
                return;
            }
        } else {
            processCommands();
        }
    }

    private static void processCommands() {
        if (DeviceConfig.hasSound && isInitialised) {
            if (DeviceConfig.useSoundCommandThread) {
                if (isProcessingCommands) {
                    return;
                }

                isProcessingCommands = true;
            }

            for (int var0 = 0; var0 < CHANNEL_COUNT; var0++) {
                fetchCommand(var0, currentCommand);
                if (currentCommand[5] > 0) {
                    if (channelState[var0] == 2) {
                        boolean var1;
                        try {
                            var1 = isChannelPlaying(var0);
                        } catch (Exception e) {
                            var1 = false;
                        }

                        if (!var1) {
                            channelState[var0] = 1;
                        }
                    }

                    for (; currentCommand[5] > 0; fetchCommand(var0, currentCommand)) {
                        try {
                            switch (currentCommand[0]) {
                                case 1:
                                    prepareChannel(var0, currentCommand[1], currentCommand[2]);
                                    break;
                                case 2:
                                    releaseChannel(var0);
                                    break;
                                case 3:
                                    startChannel(var0, currentCommand[1], currentCommand[2], currentCommand[4], currentCommand[3]);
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
                isProcessingCommands = false;
            }
        }
    }

    public final void run() {
        while (soundThread != null) {
            processCommands();

            try {
                Thread.sleep(1000 / DeviceConfig.targetFramesPerSecond);
            } catch (Exception e) {
            }
        }
    }

    protected static boolean isChannelPlaying(int var0) throws Exception {
        if (!DeviceConfig.hasSound || !isInitialised) {
            return false;
        }

        if (var0 < CHANNEL_COUNT && channelPlayers[var0] != null) {
            if (DeviceConfig.trackPlayerStartTime) {
                int var1;
                if ((var1 = getChannelSoundId(var0)) < 0) {
                    return false;
                }

                if (channelLoopCount[var0] != 0 && System.currentTimeMillis() - channelStartTimeMs[var0] > soundDurationsMs[var1] * channelLoopCount[var0]) {
                    return false;
                }
            } else if (channelPlayers[var0].getState() != 400) {
                return false;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void releaseChannel(int var0) throws Exception {
        if (DeviceConfig.hasSound && isInitialised) {
            if (channelPlayers[var0] != null) {
                channelPlayers[var0].stop();
                if (!DeviceConfig.prefetchPlayersOnLoad) {
                    channelPlayers[var0].deallocate();
                }

                int var1;
                if (!DeviceConfig.preloadSoundPlayers || (var1 = channelSoundId[var0]) < 0 || preloadedPlayers[var1] == null) {
                    channelPlayers[var0].close();
                }

                channelPlayers[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            channelState[var0] = 0;
            channelSoundId[var0] = -1;
        }
    }

    private static void stopAllChannels() {
        for (int var0 = 0; var0 < CHANNEL_COUNT; var0++) {
            postStop(var0);
        }

        if (!DeviceConfig.useSoundCommandThread) {
            update();
        } else if (GameEngine.isPaused) {
            processCommands();
        }
    }

    static int getChannelSoundId(int var0) {
        if (!isInitialised) {
            return -1;
        } else {
            return channelSoundId != null ? channelSoundId[var0] : -1;
        }
    }

    static void onGamePaused() {
        if (DeviceConfig.stopSoundsOnPause && (!isCreatingFromUrl || !DeviceConfig.createPlayersFromUrl)) {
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
