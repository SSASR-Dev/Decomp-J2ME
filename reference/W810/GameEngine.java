import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public abstract class GameEngine extends Canvas implements Runnable {
    public static Graphics graphics = null;
    private static Graphics screenGraphics = null;
    static boolean isPaused;
    static int loopState;
    static long frameStartTimeMs;
    static long lastPaintTimeMs;
    static boolean hasJustResumed;
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    static Display display;
    private static boolean isFrameInProgress;
    static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long previousFrameTimeMs;
    static int totalElapsedMs;
    static int frameCounter;
    static GameEngine instance;
    static byte[] frameKeyStates;
    static byte[] liveKeyStates;
    static int justPressedMask;
    static int justReleasedMask;
    static int heldKeyMask;
    static int heldMask;
    static int pressedSinceFrameMask;
    static int releasedSinceFrameMask;
    static int currentKeyCode = -9999;
    static int maybeKeyBlockTimeMs;
    private static Hashtable keyCodeToLogicalKey;
    private static Hashtable navKeyToLogicalKey;
    static final int FIXED_ONE = 1 << DeviceConfig.fixedPointShift;
    static final int FIXED_HALF = FIXED_ONE >> 1;
    static Random random;
    static int intersectionX;
    static int intersectionY;
    private static int[] cosTable;
    private static int[] atanTable;
    static final int ANGLE_FULL_CIRCLE = 1 << DeviceConfig.angleShift;
    static final int ANGLE_90 = 90 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_180 = 180 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_270 = 270 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_360 = 360 * ANGLE_FULL_CIRCLE / 360;
    static final int FIXED_PI = 1686629713 >> 29 - DeviceConfig.fixedPointShift;
    static final int maybeAngleUnitsPerDegree = fixedDivide(1 << DeviceConfig.angleShift, 360);
    static int[][] clippedLinePoints = new int[2][2];
    private static String currentPackName;
    private static InputStream packStream;
    private static int packStreamPosition;
    private static short packEntryCount;
    private static int[] partEntryOffsets;
    private static short packPartCount;
    private static short[] packPartFirstEntry;
    private static int currentPackPart;
    static int entryTypeId;
    private static boolean isEntryCompressed;
    private static byte[] skipBuffer;
    static byte[][] mimeTypeTable;
    private static byte[][] resourceCache;
    private static Hashtable resourceIdByName;
    private static Hashtable resourceSizeByName;
    static byte[] lzmaInput;
    static int lzmaInputLength;
    static long lzmaRange;
    static long lzmaCode;
    static byte[] decompressedEntry;
    static int lzmaInputPos;
    private static short[] lzmaProbabilities;
    private static long vibrationBlockedUntilMs;
    private static int typedReadByteCount = 0;
    static int stringCount;
    static String textEncoding = "UTF-8";
    private static byte[] stringData;
    private static int[] stringOffsets;
    private static String[] stringCache;
    private static int[] tableSlotByEntry;
    private static byte[][] tableData;
    static int[] tableStringCount;
    private static int[][] tableOffsets;
    private static String[][] tableStringCache;
    private static RecordStore currentRecordStore;
    private static byte[] rmsPackData;
    private static String rmsAuthorizationMode;
    private static String rmsSuiteName;
    private static int translucentFillColor;
    private static int[] fillBuffer;
    private static Image fillImage;
    static final boolean hasScreenCaptureEffects = DeviceConfig.hasImageEffects
        && (
            DeviceConfig.hasScreenEffect0
                || DeviceConfig.hasScreenEffect1
                || DeviceConfig.hasScreenEffect2
                || DeviceConfig.hasScreenEffect3
                || DeviceConfig.hasScreenEffect4
                || DeviceConfig.hasScreenEffect9
                || DeviceConfig.hasBlendEffect5
                || DeviceConfig.hasBlendEffect6
        );
    static final boolean hasPixelEffects = DeviceConfig.hasBlendEffect5
        || DeviceConfig.hasBlendEffect6
        || DeviceConfig.hasGrayscaleEffect
        || DeviceConfig.hasHighlightBandEffect
        || DeviceConfig.hasConstantAlphaEffect
        || DeviceConfig.hasScaleAlphaEffect;
    static boolean maybeIsEffectFrameActive = false;
    static int enabledEffectMask = 0;
    static int[][] effectParams = (int[][])null;
    static boolean resultHasAlpha;
    static int resultWidth;
    static int resultHeight;
    static Image effectFrameImage = null;
    static Graphics effectFrameGraphics = null;
    static int pendingEffectMask = 0;
    static int maybeEffectFrameCounter = 0;

    abstract void updateAndRender() throws Exception;

    public GameEngine(Object obj, Object obj2) {
        instance = this;
        loopState = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)obj;
        display = (Display)obj2;
        this.showOnDisplay();
        initKeyMaps();
        previousFrameTimeMs = System.currentTimeMillis();
        this.lastLoopTimeMs = previousFrameTimeMs;
    }

    protected final void start() {
        if (loopState < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.trackKeyHoldFrames) {
                frameKeyStates = new byte[24];
                liveKeyStates = new byte[24];
            }

            if (DeviceConfig.hasOffscreenBuffer) {
                if (DeviceConfig.squareOffscreenBuffer) {
                    byte var0;
                    backBuffer = Image.createImage(var0 = (byte)(this.getWidth() > this.getHeight() ? this.getWidth() : this.getHeight()), var0);
                } else {
                    backBuffer = Image.createImage(this.getWidth(), this.getHeight());
                }

                backBufferGraphics = backBuffer.getGraphics();
            }

            seedRandom(System.currentTimeMillis());
            loopState = 0;
            if (DeviceConfig.useCallSerially) {
                if (display != null) {
                    display.callSerially(this);
                    return;
                }
            } else {
                new Thread(this).start();
            }
        }
    }

    protected static void releaseResources() {
        if (DeviceConfig.trackKeyHoldFrames) {
            frameKeyStates = null;
            liveKeyStates = null;
        }

        if (DeviceConfig.hasOffscreenBuffer) {
            backBuffer = null;
            backBufferGraphics = null;
        }

        mimeTypeTable = (byte[][])null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    protected void pause() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.onGamePaused();
        }
    }

    protected void resume() {
        if (isPaused) {
            long var0;
            frameStartTimeMs = var0 = System.currentTimeMillis();
            previousFrameTimeMs = var0;
            this.lastLoopTimeMs = var0;
            isPaused = false;
            this.showOnDisplay();
            hasJustResumed = true;
            if (DeviceConfig.repaintOnResume && !isFrameInProgress) {
                this.repaint();
            }

            clearKeyStates();
        }
    }

    public void hideNotify() {
        this.pause();
    }

    public void showNotify() {
        this.resume();
    }

    public void sizeChanged(int var0, int var1) {
        canvasWidth = var0;
        canvasHeight = var1;
    }

    protected final void showOnDisplay() {
        if (display != null && display.getCurrent() != this) {
            display.setCurrent(this);
        }

        if (!DeviceConfig.skipFullScreenMode) {
            this.setFullScreenMode(true);
        }
    }

    protected static void initKeyMaps() {
        resetKeyMaps();
        keyCodeToLogicalKey.put(new Integer(48), new Integer(6));
        keyCodeToLogicalKey.put(new Integer(49), new Integer(7));
        keyCodeToLogicalKey.put(new Integer(50), new Integer(1));
        keyCodeToLogicalKey.put(new Integer(51), new Integer(9));
        keyCodeToLogicalKey.put(new Integer(52), new Integer(3));
        keyCodeToLogicalKey.put(new Integer(53), new Integer(5));
        keyCodeToLogicalKey.put(new Integer(54), new Integer(4));
        keyCodeToLogicalKey.put(new Integer(55), new Integer(13));
        keyCodeToLogicalKey.put(new Integer(56), new Integer(2));
        keyCodeToLogicalKey.put(new Integer(57), new Integer(15));
        keyCodeToLogicalKey.put(new Integer(35), new Integer(17));
        keyCodeToLogicalKey.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        if (DeviceConfig.hasExtraKeys) {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keyExtra1), new Integer(22));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keyExtra2), new Integer(23));
        }

        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyRight), new Integer(4));
    }

    public void run() {
        try {
            if (!DeviceConfig.useCallSerially) {
                this.showOnDisplay();
            }

            isFrameInProgress = false;

            while (loopState >= 0) {
                if (!isPaused) {
                    this.repaint();
                    if (DeviceConfig.callServiceRepaints) {
                        this.serviceRepaints();
                    }

                    hasJustResumed = false;
                    long var0 = System.currentTimeMillis();
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                    if (DeviceConfig.allowFrameDelayOverride && maybeLoopDelayMs >= 0) {
                        if (maybeLoopDelayMs == 0) {
                            Thread.yield();
                        } else {
                            Thread.sleep(maybeLoopDelayMs);
                        }
                    } else if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(Math.max(1L, frameIntervalMs - (var0 - this.lastLoopTimeMs)));
                    } else {
                        while (var0 - this.lastLoopTimeMs < frameIntervalMs) {
                            Thread.yield();
                            var0 = System.currentTimeMillis();
                            this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                        }
                    }

                    this.lastLoopTimeMs = System.currentTimeMillis();
                } else {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                }

                if (DeviceConfig.useCallSerially) {
                    display.callSerially(this);
                    return;
                }
            }
        } catch (Exception e) {
            loopState = -1;
        }

        releaseResources();
        if (!DeviceConfig.skipNotifyDestroyedOnExit) {
            midlet.notifyDestroyed();
        }
    }

    public void paint(Graphics g) {
        this.paintFrame(g);
    }

    private void paintFrame(Graphics g) {
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.pause();
                this.resume();
            }
        }

        if (!isPaused && !isFrameInProgress) {
            isFrameInProgress = true;
            updateKeyStates();
            if (DeviceConfig.hasDrawSuppressDebugKey && isKeyJustPressed(6)) {
                AnimatedSprite.isDrawSuppressed = !AnimatedSprite.isDrawSuppressed;
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                frameDeltaMs = (int)(frameStartTimeMs - previousFrameTimeMs);
                if (frameDeltaMs < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                previousFrameTimeMs = frameStartTimeMs;
                totalElapsedMs = totalElapsedMs + frameDeltaMs;
            }

            frameCounter++;

            try {
                if (DeviceConfig.hasOffscreenBuffer && isBackBufferEnabled) {
                    graphics = screenGraphics = backBufferGraphics;
                    this.updateAndRender();
                    if (DeviceConfig.useCustomOffscreenBlit) {
                        AnimatedSprite.drawScaledScreen(g, backBuffer);
                    } else {
                        g.drawImage(backBuffer, 0, 0, 20);
                    }
                } else {
                    if (hasScreenCaptureEffects && hasPendingEffectRedraw()) {
                        graphics = screenGraphics = effectFrameGraphics;
                    } else {
                        screenGraphics = g;
                        graphics = g;
                    }

                    this.updateAndRender();
                    if (hasScreenCaptureEffects && maybeIsEffectFrameActive) {
                        boolean var2 = false;
                        if (DeviceConfig.hasScreenEffect1) {
                            if (effectParams[1][4] != 0) {
                                var2 = true;
                            }

                            effectParams[1][4] = 0;
                        }

                        if (hasPendingEffectRedraw()) {
                            if (!var2) {
                                g.drawImage(effectFrameImage, 0, 0, 20);
                            }

                            maybeEffectFrameCounter = 0;
                        }
                    }
                }
            } catch (Exception e) {
                loopState = -1;
            }

            if (DeviceConfig.lowMemoryGcThresholdBytes > 0 && Runtime.getRuntime().freeMemory() < DeviceConfig.lowMemoryGcThresholdBytes) {
                System.gc();
            }

            isFrameInProgress = false;
        }
    }

    protected void keyPressed(int var0) {
        if (DeviceConfig.releasePreviousKeyOnNewPress) {
            if (currentKeyCode != var0 && currentKeyCode != -9999) {
                this.keyReleased(currentKeyCode);
            }

            currentKeyCode = var0;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
            byte var1 = translateKeyCode(var0);
            if (liveKeyStates != null && liveKeyStates[var1] <= 0) {
                if (liveKeyStates[var1] < 0) {
                    liveKeyStates[var1] = 0;
                }

                if (liveKeyStates[var1] < 126) {
                    liveKeyStates[var1]++;
                }
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
            pressedSinceFrameMask |= var2;
            heldMask |= var2;
        }
    }

    protected void keyReleased(int var0) {
        if (DeviceConfig.releasePreviousKeyOnNewPress && var0 == currentKeyCode) {
            currentKeyCode = -9999;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
            byte var1 = translateKeyCode(var0);
            if (liveKeyStates != null && liveKeyStates[var1] > 0) {
                liveKeyStates[var1] = (byte)(liveKeyStates[var1] * -1);
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
            releasedSinceFrameMask |= var2;
            heldMask &= ~var2;
        }
    }

    private static void updateKeyStates() {
        if (DeviceConfig.trackKeyHoldFrames) {
            for (int var0 = 0; var0 < 24; var0++) {
                frameKeyStates[var0] = liveKeyStates[var0];
                if (liveKeyStates[var0] != 0) {
                    if (liveKeyStates[var0] < 0) {
                        liveKeyStates[var0] = 0;
                    } else if (liveKeyStates[var0] < 126) {
                        liveKeyStates[var0]++;
                        if (var0 >= 18) {
                            liveKeyStates[var0] = (byte)(liveKeyStates[var0] * -1);
                        }
                    }
                }
            }
        } else {
            justPressedMask = pressedSinceFrameMask;
            justReleasedMask = releasedSinceFrameMask;
            heldKeyMask = heldMask;
            pressedSinceFrameMask = 0;
            releasedSinceFrameMask = 0;
        }

        if (maybeKeyBlockTimeMs > 0) {
            if (DeviceConfig.trackElapsedFrameTime && maybeKeyBlockTimeMs != Integer.MAX_VALUE) {
                maybeKeyBlockTimeMs = maybeKeyBlockTimeMs - frameDeltaMs;
            }

            clearKeyStates();
        }
    }

    public static void resetKeyMaps() {
        navKeyToLogicalKey = new Hashtable();
        keyCodeToLogicalKey = new Hashtable();
    }

    public static void mapKey(boolean var0, int var1, int var2) {
        Hashtable table = null;
        Integer var4 = new Integer(var1);
        if (var0) {
            table = navKeyToLogicalKey;
        } else {
            table = keyCodeToLogicalKey;
        }

        if ((Integer)table.get(var4) != null) {
            table.remove(var4);
        }

        table.put(var4, new Integer(var2));
    }

    private static byte translateKeyCode(int var0) {
        if (DeviceConfig.negateNegativeKeyCodes && var0 < 0) {
            var0 *= -1;
        }

        Integer var1 = new Integer(var0);
        if (keyCodeToLogicalKey == null) {
            return 0;
        } else {
            Integer var2;
            if ((var2 = (Integer)keyCodeToLogicalKey.get(var1)) != null) {
                return var2.byteValue();
            } else {
                return (var2 = (Integer)navKeyToLogicalKey.get(var1)) != null ? var2.byteValue() : 0;
            }
        }
    }

    public static void clearKeyStates() {
        if (DeviceConfig.trackKeyHoldFrames) {
            if (frameKeyStates != null && liveKeyStates != null) {
                for (int var0 = 0; var0 < 24; var0++) {
                    frameKeyStates[var0] = 0;
                    liveKeyStates[var0] = 0;
                }

                return;
            }
        } else {
            justPressedMask = 0;
            justReleasedMask = 0;
            heldKeyMask = 0;
            heldMask = 0;
            pressedSinceFrameMask = 0;
            releasedSinceFrameMask = 0;
        }
    }

    public static boolean isKeyHeld(int var0) {
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] > 0 : (heldKeyMask & 1 << var0) != 0;
    }

    public static int getJustPressedKey() {
        if (DeviceConfig.trackKeyHoldFrames) {
            int var0 = 24;

            while (--var0 >= 0) {
                if (frameKeyStates[var0] == 1) {
                    return var0;
                }
            }

            return -1;
        } else {
            if (justPressedMask == 0) {
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
                if ((justPressedMask & 1 << var1) != 0) {
                    return var1;
                }
            }

            return -1;
        }
    }

    public static int getJustReleasedKey() {
        if (DeviceConfig.trackKeyHoldFrames) {
            int var0 = 24;

            while (--var0 >= 0) {
                if (frameKeyStates[var0] < 0) {
                    return var0;
                }
            }

            return -1;
        } else {
            if (justReleasedMask == 0) {
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
                if ((justReleasedMask & 1 << var1) != 0) {
                    return var1;
                }
            }

            return -1;
        }
    }

    public static boolean isKeyJustPressed(int var0) {
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] == 1 : (justPressedMask & 1 << var0) != 0;
    }

    public static boolean isKeyJustReleased(int var0) {
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] < 0 : (justReleasedMask & 1 << var0) != 0;
    }

    static void loadTrigTables(String text, int var1, int var2) throws Exception {
        openPack(text);
        if (var1 >= 0) {
            cosTable = (int[])readPackEntryAsArray(var1);
        } else {
            cosTable = null;
        }

        if (var2 >= 0) {
            readPackEntryAsArray(var2);
        }

        closePackStream();
    }

    static final int fixedToInt(int var0) {
        return var0 + (FIXED_ONE >> 1) >> DeviceConfig.fixedPointShift;
    }

    static final boolean haveSameSign(long var0, long var1) {
        return (var0 ^ var1) >= 0L;
    }

    static final void seedRandom(long var0) {
        if (random == null) {
            random = new Random(var0);
        } else {
            random.setSeed(var0);
        }
    }

    static int randomRange(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = random.nextInt()) < 0) {
                var2 *= -1;
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int cos(int var0) {
        if (var0 < 0) {
            var0 *= -1;
        }

        if ((var0 = var0 & ANGLE_360 - 1) <= ANGLE_90) {
            return cosTable[var0];
        } else if (var0 < ANGLE_180) {
            var0 = ANGLE_180 - var0;
            return -cosTable[var0];
        } else if (var0 <= ANGLE_270) {
            var0 -= ANGLE_180;
            return -cosTable[var0];
        } else {
            var0 = ANGLE_360 - var0;
            return cosTable[var0];
        }
    }

    static int tan(int var0) {
        int var1;
        if ((var1 = cos(var0)) == 0) {
            return Integer.MAX_VALUE;
        }

        int var2 = var0;
        return (cos(ANGLE_90 - var2) << DeviceConfig.fixedPointShift) / var1;
    }

    private static int findAngleForTan(int var0, int var1, int var2) {
        for (int var3 = var0; var3 < var1; var3++) {
            if (tan(var3) <= var2 && var2 < tan(var3 + 1)) {
                return var3;
            }
        }

        if (var0 != ANGLE_90 && var1 != ANGLE_90) {
            return var0 != ANGLE_270 && var1 != ANGLE_270 ? 0 : ANGLE_270;
        } else {
            return ANGLE_90;
        }
    }

    static int atan2Search(int var0, int var1) {
        if (var0 > 0) {
            if (var1 > 0) {
                return findAngleForTan(0, ANGLE_90, var1 * FIXED_ONE / var0);
            } else {
                return var1 == 0 ? 0 : findAngleForTan(ANGLE_270, ANGLE_360, var1 * FIXED_ONE / var0);
            }
        } else if (var0 == 0) {
            if (var1 > 0) {
                return ANGLE_90;
            } else {
                return var1 == 0 ? 0 : ANGLE_270;
            }
        } else if (var1 > 0) {
            return findAngleForTan(ANGLE_90, ANGLE_180, var1 * FIXED_ONE / var0);
        } else {
            return var1 == 0 ? ANGLE_180 : findAngleForTan(ANGLE_180, ANGLE_270, var1 * FIXED_ONE / var0);
        }
    }

    static int atan2(int var0, int var1) {
        if (!DeviceConfig.useAtanLookupTable) {
            return atan2Search(var0, var1);
        }

        if (atanTable == null) {
            atanTable = new int[FIXED_ONE + 1];

            for (int var2 = 0; var2 < FIXED_ONE + 1; var2++) {
                atanTable[var2] = atan2Search(FIXED_ONE, var2);
            }
        }

        if (var0 == 0) {
            if (var1 > 0) {
                return ANGLE_90;
            } else {
                return var1 == 0 ? 0 : ANGLE_270;
            }
        } else if (var0 > 0) {
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var3 = var1 * FIXED_ONE / var0;
                    return atanTable[var3];
                } else {
                    int var4 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 - atanTable[var4];
                }
            } else {
                var1 *= -1;
                if (var0 >= var1) {
                    int var5 = var1 * FIXED_ONE / var0;
                    return ANGLE_360 - atanTable[var5];
                } else {
                    int var6 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 + atanTable[var6];
                }
            }
        } else {
            var0 *= -1;
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var7 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 - atanTable[var7];
                } else {
                    int var8 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 + atanTable[var8];
                }
            } else {
                var1 *= -1;
                if (var0 >= var1) {
                    int var9 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 + atanTable[var9];
                } else {
                    int var10 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 - atanTable[var10];
                }
            }
        }
    }

    static int intersectSegments(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        long var8 = var2 - var0;
        long var9 = var4 - var6;
        int var10;
        int var11;
        if (var8 < 0L) {
            var10 = var2;
            var11 = var0;
        } else {
            var11 = var2;
            var10 = var0;
        }

        if (var9 > 0L) {
            if (var11 < var6 || var4 < var10) {
                return 0;
            }
        } else if (var11 < var4 || var6 < var10) {
            return 0;
        }

        long var12 = var3 - var1;
        long var13 = var5 - var7;
        int var14;
        int var15;
        if (var12 < 0L) {
            var14 = var3;
            var15 = var1;
        } else {
            var15 = var3;
            var14 = var1;
        }

        if (var13 > 0L) {
            if (var15 < var7 || var5 < var14) {
                return 0;
            }
        } else if (var15 < var5 || var7 < var14) {
            return 0;
        }

        long var16 = var0 - var4;
        long var17 = var1 - var5;
        long var18 = var13 * var16 - var9 * var17;
        long var19;
        if ((var19 = var12 * var9 - var8 * var13) > 0L) {
            if (var18 < 0L || var18 > var19) {
                return 0;
            }
        } else if (var18 > 0L || var18 < var19) {
            return 0;
        }

        long var20 = var8 * var17 - var12 * var16;
        if (var19 > 0L) {
            if (var20 < 0L || var20 > var19) {
                return 0;
            }
        } else if (var20 > 0L || var20 < var19) {
            return 0;
        }

        if (var19 == 0L) {
            return -1;
        }

        long var21;
        long var22 = haveSameSign(var21 = var18 * var8, var19) ? var19 >> 1 : -var19 >> 1;
        intersectionX = (int)(var0 + (var21 + var22) / var19);
        var22 = haveSameSign(var21 = var18 * var12, var19) ? var19 >> 1 : -var19 >> 1;
        intersectionY = (int)(var1 + (var21 + var22) / var19);
        return 1;
    }

    static int addInt(int var0, int var1) {
        return (int)((long)var0 + var1);
    }

    static int subtractInt(int var0, int var1) {
        return (int)((long)var0 - var1);
    }

    static int fixedMultiply(int var0, int var1) {
        return (int)((long)var0 * var1 + (FIXED_ONE >> 1) >> DeviceConfig.fixedPointShift);
    }

    static int fixedDivide(int var0, int var1) {
        return (int)(((long)var0 << DeviceConfig.fixedPointShift << 1) / var1 + 1L) >> 1;
    }

    static int intersectLineWithRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        int var8 = var4;
        int var9 = var4 + var6;
        int var10 = var5;
        int var11 = var5 + var7;
        int var12;
        int var13;
        int var14;
        int var15;
        if (var0 - var2 == 0) {
            if (var2 < var8 || var2 > var9) {
                return 0;
            }

            var12 = var2;
            var13 = var10;
            var14 = var2;
            var15 = var11;
        } else {
            int var16;
            if ((var16 = fixedDivide(var1 - var3, var0 - var2)) == 0) {
                if (var3 < var10 || var3 > var11) {
                    return 0;
                }

                var12 = var8;
                var13 = var3;
                var14 = var9;
                var15 = var3;
            } else {
                int var17 = -fixedMultiply(var16, var2) + var3;
                var12 = var8;
                if ((var13 = fixedMultiply(var16, var12) + var17) < var10 || var13 > var11) {
                    var13 = var13 < var10 ? var10 : var11;
                    if ((var12 = fixedDivide(var17 - var13, -var16)) < var8 || var12 > var9) {
                        return 0;
                    }
                }

                var14 = var9;
                if ((var15 = fixedMultiply(var16, var14) + var17) < var10 || var15 > var11) {
                    var15 = var15 < var10 ? var10 : var11;
                    if ((var14 = fixedDivide(var17 - var15, -var16)) < var8 || var14 > var9) {
                        return 0;
                    }
                }
            }
        }

        clippedLinePoints[0][0] = var12;
        clippedLinePoints[0][1] = var13;
        clippedLinePoints[1][0] = var14;
        clippedLinePoints[1][1] = var15;
        return var12 == var14 && var13 == var15 ? 2 : 4;
    }

    public static InputStream getResourceStream(String text) {
        return "".getClass().getResourceAsStream(text);
    }

    static void openPack(String text) {
        if (currentPackName == null || text.compareTo(currentPackName) != 0) {
            closePackStream();
            currentPackName = text;
            packStream = openResource(currentPackName);
            packEntryCount = (short)readShortLE();
            packPartCount = (short)readShortLE();
            packPartFirstEntry = new short[packPartCount];

            for (int var1 = 0; var1 < packPartCount; var1++) {
                packPartFirstEntry[var1] = (short)readShortLE();
            }

            currentPackPart = 0;
            readPartOffsets();
        }
    }

    private static InputStream openResource(String text) {
        InputStream in;
        if (DeviceConfig.readResourcesFromRecordStore && !text.startsWith("/")) {
            in = openRmsAsStream(text);
        } else if (DeviceConfig.cacheResourcesInMemory) {
            if (resourceIdByName == null) {
                resourceIdByName = new Hashtable();
                resourceSizeByName = new Hashtable();

                try {
                    packStream = getResourceStream("/999");
                    int var2;
                    resourceCache = new byte[var2 = readIntLE()][];

                    for (int var3 = 0; var3 < var2; var3++) {
                        byte[] bytes = new byte[readIntLE()];
                        packStream.read(bytes);
                        String text2 = new String(bytes);
                        int var6 = readIntLE();
                        resourceIdByName.put("/" + text2, new Integer(var3));
                        resourceSizeByName.put("/" + text2, new Integer(var6));
                    }

                    closePackStream();
                } catch (Exception e) {
                }
            }

            int var8 = ((Integer)resourceIdByName.get(text)).intValue();
            if (resourceCache[var8] == null) {
                int var9 = ((Integer)resourceSizeByName.get(text)).intValue();
                resourceCache[var8] = new byte[var9];

                try {
                    packStream = getResourceStream(text);
                    packStream.read(resourceCache[var8]);
                    packStream.close();
                    packStream = null;
                } catch (Exception e2) {
                    new StringBuffer().append("   Exception while reading file to cache : ").append(text);
                }
            }

            in = new ByteArrayInputStream(resourceCache[var8]);
        } else {
            in = getResourceStream(text);
        }

        return in;
    }

    private static void readPartOffsets() {
        int var0;
        if (currentPackPart == packPartCount - 1) {
            var0 = packEntryCount - packPartFirstEntry[currentPackPart];
        } else {
            var0 = packPartFirstEntry[currentPackPart + 1] - packPartFirstEntry[currentPackPart];
        }

        partEntryOffsets = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            partEntryOffsets[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (packStream != null) {
            try {
                packStream.close();
            } catch (Exception e) {
            }

            packStream = null;
        }

        packStreamPosition = 0;
        if (DeviceConfig.readResourcesFromRecordStore) {
            rmsPackData = null;
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int openPackEntry(int var0) {
        int var1 = packPartCount - 1;

        while (var1 >= 0 && packPartFirstEntry[var1] > var0) {
            var1--;
        }

        if (currentPackPart != var1) {
            currentPackPart = var1;
            closePackStream();
            if (currentPackPart == 0) {
                String currentPackName2 = currentPackName;
                currentPackName = null;
                openPack(currentPackName2);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
                readPartOffsets();
            }
        } else if (packStream == null) {
            if (currentPackPart == 0) {
                String currentPackName3 = currentPackName;
                currentPackName = null;
                openPack(currentPackName3);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
            }
        }

        var0 -= packPartFirstEntry[currentPackPart];
        int var4 = partEntryOffsets[var0];
        int var5 = partEntryOffsets[var0 + 1] - partEntryOffsets[var0];
        seekPackStream(var4);
        isEntryCompressed = false;
        if (var5 > 0) {
            entryTypeId = readByte() & 0xFF;
            if (DeviceConfig.hasLzmaCompressedResources && entryTypeId >= 127) {
                entryTypeId -= 127;
                isEntryCompressed = true;
            }

            var5--;
        }

        return var5;
    }

    static byte[] readPackEntry(int var0) {
        int var1 = openPackEntry(var0);
        byte[] bytes = null;
        if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
            try {
                decompressLzmaEntry(packStream, var1);
                packStreamPosition += var1;
                bytes = decompressedEntry;
                decompressedEntry = null;
            } catch (Exception e) {
            }
        } else {
            readFully(bytes = new byte[var1], 0, bytes.length);
        }

        return bytes;
    }

    static void seekPackStream(int var0) {
        if (packStreamPosition != var0) {
            if (packStreamPosition > var0) {
                closePackStream();
                if (currentPackPart == 0) {
                    packStream = openResource(currentPackName);
                } else {
                    packStream = openResource(currentPackName + "." + currentPackPart);
                }
            } else {
                var0 -= packStreamPosition;
            }

            skipPackBytes(var0);
        }
    }

    static void skipPackBytes(int var0) {
        if (var0 != 0) {
            if (DeviceConfig.readSkipBufferSize == 0) {
                packStreamPosition += var0;

                try {
                    while (var0 > 0) {
                        var0 = (int)(var0 - packStream.skip(var0));
                    }
                } catch (Exception e) {
                }
            } else {
                if (skipBuffer == null) {
                    skipBuffer = new byte[DeviceConfig.readSkipBufferSize];
                }

                while (var0 > DeviceConfig.readSkipBufferSize) {
                    readFully(skipBuffer, 0, DeviceConfig.readSkipBufferSize);
                    var0 -= DeviceConfig.readSkipBufferSize;
                }

                if (var0 > 0) {
                    readFully(skipBuffer, 0, var0);
                }
            }
        }
    }

    static int readByte() {
        int var0 = 0;

        try {
            var0 = packStream.read();
        } catch (Exception e) {
        }

        packStreamPosition++;
        return var0;
    }

    static int readShortLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8;
    }

    static int readIntLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8 | (readByte() & 0xFF) << 16 | (readByte() & 0xFF) << 24;
    }

    static int readFully(byte[] bytes, int var1, int var2) {
        int var3 = var1;
        int var4 = var2;
        int var5 = 0;

        try {
            while (var4 > 0) {
                var5 = packStream.read(bytes, var3, var4);
                var4 -= var5;
                var3 += var5;
            }
        } catch (Exception e) {
        }

        packStreamPosition += var2;
        return var2;
    }

    static Object readPackEntryAsArray(int var0) {
        openPackEntry(var0);
        typedReadByteCount = 0;
        Object obj;
        if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
            byte[] bytes = readPackEntry(var0);
            obj = readTypedArray(new ByteArrayInputStream(bytes));
        } else {
            obj = readTypedArray(packStream);
            packStreamPosition = packStreamPosition + typedReadByteCount;
        }

        return obj;
    }

    static void loadMimeTypeTable(String text) {
        if (mimeTypeTable == null) {
            InputStream packStream2 = packStream;
            packStream = openResource(text);
            int var2;
            mimeTypeTable = new byte[var2 = readByte()][];

            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = readByte();
                mimeTypeTable[var3] = new byte[var4];
                readFully(mimeTypeTable[var3], 0, var4);
            }

            try {
                packStream.close();
            } catch (Exception e) {
            }

            packStream = packStream2;
        }
    }

    static String getMimeType(int var0) {
        if (var0 >= mimeTypeTable.length) {
            return "";
        }

        try {
            return new String(mimeTypeTable[var0], "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }

    private static int lzmaReadByte() {
        return lzmaInputPos == lzmaInputLength ? 255 : lzmaInput[lzmaInputPos++] & 0xFF;
    }

    private static void initLzmaDecoder(byte[] bytes, int var1) {
        lzmaInput = bytes;
        lzmaInputLength = var1;
        lzmaInputPos = 0;
        lzmaCode = 0L;
        lzmaRange = 4294967295L;

        for (int var2 = 0; var2 < 5; var2++) {
            lzmaCode = lzmaCode << 8 | lzmaReadByte();
        }
    }

    private static int lzmaDecodeBit(int var0) {
        long var1 = (lzmaRange >> 11) * lzmaProbabilities[var0];
        if (lzmaCode < var1) {
            lzmaRange = var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] + (2048 - lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | lzmaReadByte();
                lzmaRange <<= 8;
            }

            return 0;
        } else {
            lzmaRange -= var1;
            lzmaCode -= var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] - (lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | lzmaReadByte();
                lzmaRange <<= 8;
            }

            return 1;
        }
    }

    private static int lzmaDecodeMatchedLiteral(int var0, byte var1) {
        int var2 = 1;

        do {
            int var3 = var1 >> 7 & 1;
            var1 = (byte)(var1 << 1);
            int var4 = lzmaDecodeBit(var0 + (1 + var3 << 8) + var2);
            var2 = var2 << 1 | var4;
            if (var3 != var4) {
                while (var2 < 256) {
                    var2 = var2 << 1 | lzmaDecodeBit(var0 + var2);
                }
                break;
            }
        } while (var2 < 256);

        return var2;
    }

    private static int lzmaDecodeByteTree(int var0) {
        int var1 = 1;

        while ((var1 = var1 << 1 | lzmaDecodeBit(var0 + var1)) < 256) {
        }

        return var1;
    }

    private static int lzmaDecodeBitTree(int var0, int var1) {
        int var2 = 1;

        for (int var3 = var1; var3 > 0; var3--) {
            var2 = (var2 << 1) + lzmaDecodeBit(var0 + var2);
        }

        return var2 - (1 << var1);
    }

    private static int lzmaDecodeLength(int var0, int var1) {
        if (lzmaDecodeBit(var0 + 0) == 0) {
            return lzmaDecodeBitTree(var0 + 2 + (var1 << 3), 3);
        } else {
            return lzmaDecodeBit(var0 + 1) == 0 ? 8 + lzmaDecodeBitTree(var0 + 130 + (var1 << 3), 3) : 16 + lzmaDecodeBitTree(var0 + 258, 8);
        }
    }

    private static int lzmaDecodeReverseBitTree(int var0, int var1) {
        int var2 = 1;
        int var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = lzmaDecodeBit(var0 + var2);
            var2 = (var2 << 1) + var5;
            var3 |= var5 << var4;
        }

        return var3;
    }

    private static int lzmaDecodeDirectBits(int var0) {
        long lzmaRange2 = lzmaRange;
        long lzmaCode2 = lzmaCode;
        byte var3 = 0;

        for (int var4 = var0; var4 > 0; var4--) {
            lzmaRange2 >>= 1;
            var3 = (byte)(var3 << 1);
            if (lzmaCode2 >= lzmaRange2) {
                lzmaCode2 -= lzmaRange2;
                var3 = (byte)(var3 | 1);
            }

            if (lzmaRange2 < 16777216L) {
                lzmaRange2 <<= 8;
                lzmaCode2 = lzmaCode2 << 8 | lzmaReadByte();
            }
        }

        lzmaRange = lzmaRange2;
        lzmaCode = lzmaCode2;
        return var3;
    }

    private static void lzmaDecode(int var0, int var1, int var2, int var3, byte[] bytes, int var5) {
        int length = bytes.length;
        int var7 = 1846 + (768 << var1 + var2);
        short[] lzmaProbabilities2 = lzmaProbabilities;
        byte var9 = 0;
        boolean var10 = false;
        int var11 = 0;
        int var12 = 1;
        int var13 = 1;
        int var14 = 1;
        int var15 = 1;
        int var16 = 0;
        int var17 = (1 << var3) - 1;
        int var18 = (1 << var2) - 1;
        int var19 = 0;
        if (var0 >= var7 << 1) {
            for (int var20 = 0; var20 < var7; var20++) {
                lzmaProbabilities2[var20] = 1024;
            }

            initLzmaDecoder(bytes, length);

            while (var16 < var5) {
                int var21 = var16 & var17;
                if (lzmaDecodeBit(0 + (var9 << 4) + var21) == 0) {
                    int var22 = 1846 + 768 * (((var16 & var18) << var1) + ((var11 & 0xFF) >> 8 - var1));
                    if (var9 < 4) {
                        var9 = 0;
                    } else if (var9 < 10) {
                        var9 = (byte)(var9 - 3);
                    } else {
                        var9 = (byte)(var9 - 6);
                    }

                    if (var10) {
                        byte var23 = decompressedEntry[var16 - var12];
                        var11 = lzmaDecodeMatchedLiteral(var22, var23) & 0xFF;
                        var10 = false;
                    } else {
                        var11 = lzmaDecodeByteTree(var22) & 0xFF;
                    }

                    decompressedEntry[var16++] = (byte)var11;
                } else {
                    var10 = true;
                    if (lzmaDecodeBit(192 + var9) == 1) {
                        if (lzmaDecodeBit(204 + var9) == 0) {
                            if (lzmaDecodeBit(240 + (var9 << 4) + var21) == 0) {
                                var9 = (byte)(var9 < 7 ? 9 : 11);
                                var11 = decompressedEntry[var16 - var12] & 255;
                                decompressedEntry[var16++] = (byte)var11;
                                continue;
                            }
                        } else {
                            int var24;
                            if (lzmaDecodeBit(216 + var9) == 0) {
                                var24 = var13;
                            } else {
                                if (lzmaDecodeBit(228 + var9) == 0) {
                                    var24 = var14;
                                } else {
                                    var24 = var15;
                                    var15 = var14;
                                }

                                var14 = var13;
                            }

                            var13 = var12;
                            var12 = var24;
                        }

                        var19 = lzmaDecodeLength(1332, var21);
                        var9 = (byte)(var9 < 7 ? 8 : 11);
                    } else {
                        var15 = var14;
                        var14 = var13;
                        var13 = var12;
                        var9 = (byte)(var9 < 7 ? 7 : 10);
                        var19 = lzmaDecodeLength(818, var21);
                        int var25;
                        if ((var25 = lzmaDecodeBitTree(432 + ((var19 < 4 ? var19 : 3) << 6), 6)) >= 4) {
                            int var26 = (var25 >> 1) - 1;
                            var12 = (2 | var25 & 1) << var26;
                            if (var25 < 14) {
                                var12 += lzmaDecodeReverseBitTree(688 + var12 - var25 - 1, var26);
                            } else {
                                int var27;
                                var12 = (var27 = var12 + (lzmaDecodeDirectBits(var26 - 4) << 4)) + lzmaDecodeReverseBitTree(802, 4);
                            }
                        } else {
                            var12 = var25;
                        }

                        var12++;
                    }

                    var19 += 2;

                    while (true) {
                        var11 = decompressedEntry[var16 - var12] & 255;
                        decompressedEntry[var16++] = (byte)var11;
                        if (--var19 <= 0 || var16 >= var5) {
                            break;
                        }
                    }
                }
            }
        }
    }

    private static void decompressLzmaEntry(InputStream in, int var1) throws Exception {
        if (DeviceConfig.hasLzmaCompressedResources) {
            byte[] bytes = new byte[13];
            byte[] bytes2 = new byte[var1 - 13];
            readFullyCounted(in, bytes, 0, 13);
            readFullyCounted(in, bytes2, 0, var1 - 13);
            int[] ints = new int[5];

            for (int var5 = 0; var5 < 5; var5++) {
                ints[var5] = bytes[var5] & 255;
            }

            int var6 = 0;

            for (int var7 = 0; var7 < 4; var7++) {
                var6 += (bytes[var7 + 5] & 255) << (var7 << 3);
            }

            int var8;
            int var9 = (var8 = ints[0]) / 45;
            int var10;
            int var11 = (var10 = var8 % 45) / 9;
            int var12 = var10 % 9;
            int var13 = 1846 + (768 << var12 + var11);
            decompressedEntry = new byte[var6];
            lzmaProbabilities = new short[var13];
            lzmaDecode(var13 * 2, var12, var11, var9, bytes2, var6);
            lzmaProbabilities = null;
            lzmaInput = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static final void setColorRgb(int var0, int var1, int var2) {
        graphics.setColor(0xFF000000 | var0 << 16 | var1 << 8 | var2);
    }

    static final void setColorRgbPlain(int var0, int var1, int var2) {
        graphics.setColor(var0 << 16 | var1 << 8 | var2);
    }

    static final int getClipX(Graphics g) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipX : g.getClipX();
    }

    static final int getClipY(Graphics g) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipY : g.getClipY();
    }

    static final int getClipWidth(Graphics g) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipWidth : g.getClipWidth();
    }

    static final int getClipHeight(Graphics g) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipHeight : g.getClipHeight();
    }

    static final void clipRect(Graphics g, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth + AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight + AnimatedSprite.softwareClipY;
            var3 += var1;
            var4 += var2;
            AnimatedSprite.softwareClipX = AnimatedSprite.softwareClipX > var1 ? AnimatedSprite.softwareClipX : var1;
            AnimatedSprite.softwareClipY = AnimatedSprite.softwareClipY > var2 ? AnimatedSprite.softwareClipY : var2;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth < var3 ? AnimatedSprite.softwareClipWidth : var3;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight < var4 ? AnimatedSprite.softwareClipHeight : var4;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth - AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight - AnimatedSprite.softwareClipY;
        } else {
            g.clipRect(var1, var2, var3, var4);
        }
    }

    static final void setClip(Graphics g, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipX = var1;
            AnimatedSprite.softwareClipY = var2;
            AnimatedSprite.softwareClipWidth = var3;
            AnimatedSprite.softwareClipHeight = var4;
        } else {
            g.setClip(var1, var2, var3, var4);
            if (DeviceConfig.clipRectAfterSetClip) {
                g.clipRect(var1, var2, var3, var4);
            }
        }
    }

    static final boolean hasDrawTarget(Graphics g) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? true : g != null;
    }

    static final void drawLine(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawLineInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
                var0 = AnimatedSprite.scaleX(var0);
                var1 = AnimatedSprite.scaleY(var1);
                var2 = AnimatedSprite.scaleX(var2);
                var3 = AnimatedSprite.scaleY(var3);
            }

            if (DeviceConfig.maybeSortLineEndpointsByY && var1 > var3) {
                int var4 = var0;
                var0 = var2;
                var2 = var4;
                var4 = var1;
                var1 = var3;
                var3 = var4;
            }

            graphics.drawLine(var0, var1, var2, var3);
        }
    }

    static final void fillRect(Graphics g, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.fillRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var1,
                var2,
                var3,
                var4,
                0xFF000000 | g.getColor()
            );
        } else if (DeviceConfig.maybeFillAlphaRectViaImage) {
            Image image;
            Graphics g2;
            (g2 = (image = Image.createImage(var3, var4)).getGraphics()).setColor(g.getColor());
            g2.fillRect(0, 0, var3, var4);
            g.drawImage(image, var1, var2, 0);
        } else {
            g.fillRect(var1, var2, var3, var4);
        }
    }

    static final void drawRect(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var0 = AnimatedSprite.scaleX(var0);
            var1 = AnimatedSprite.scaleY(var1);
            var2 = AnimatedSprite.scaleX(var2);
            var3 = AnimatedSprite.scaleY(var3);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            graphics.drawRect(var0, var1, var2, var3);
        }
    }

    static final void drawArc(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var0 = AnimatedSprite.scaleX(var0);
            var1 = AnimatedSprite.scaleY(var1);
            var2 = AnimatedSprite.scaleX(var2);
            var3 = AnimatedSprite.scaleY(var3);
        }

        graphics.drawArc(var0, var1, var2, var3, var4, var5);
    }

    static final void drawImage(Graphics g, Image image, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            int width = image.getWidth();
            int height = image.getHeight();
            if ((var4 & 8) == 8) {
                var2 -= width;
            } else if ((var4 & 1) == 1) {
                var2 -= width >> 1;
            }

            if ((var4 & 32) == 32) {
                var3 -= height;
            } else if ((var4 & 2) == 2) {
                var3 -= height >> 1;
            }

            int[] ints;
            int var8 = (ints = AnimatedSprite.getSharedDecodeBuffer(null)).length / width;

            for (int var9 = 0; var8 != 0; var9 += var8) {
                var8 = var8 < height - var9 ? var8 : height - var9;
                getRgb(image, ints, 0, width, 0, var9, width, var8);
                int var10 = var3 + var9;
                int var11 = var8;
                int var12 = width;
                int var13 = var10;
                int var14 = var2;
                int var15 = width;
                int[] ints2 = ints;
                drawRgb(g, ints2, 0, var15, var14, var13, var12, var11, false, true, 0);
            }
        } else {
            try {
                g.drawImage(image, var2, var3, var4);
            } catch (Exception e) {
            }
        }
    }

    static final void drawRegion(Image image, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= image.getWidth()) {
                var3 += image.getWidth() - (var1 + var3);
            }

            if (var2 < 0) {
                var4 += var2;
                var2 = 0;
            }

            if (var2 + var4 >= image.getHeight()) {
                var4 += image.getHeight() - (var2 + var4);
            }

            if (var4 <= 0 || var3 <= 0) {
                return;
            }
        }

        try {
            if (!DeviceConfig.emulateDrawRegionViaCreateImage) {
                graphics.drawRegion(image, var1, var2, var3, var4, var5, var6, var7, var8);
                return;
            }

            Image image2 = Image.createImage(image, var1, var2, var3, var4, var5);
            graphics.drawImage(image2, var6, var7, var8);
        } catch (Exception e) {
        }
    }

    static final Image createRgbImage(int[] ints, int var1, int var2, boolean var3) {
        Image image = null;
        if (DeviceConfig.forceAlphaInRgbImages) {
            image = Image.createRGBImage(ints, var1, var2, true);
        } else {
            image = Image.createRGBImage(ints, var1, var2, var3);
        }

        return image;
    }

    static final void drawRgb(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRgbToBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var4,
                var5,
                ints,
                var6,
                var7,
                var8 ? (var9 ? 2 : 1) : 0,
                var10
            );
        } else {
            if (var10 != 0) {
                if ((var10 & 4) != 0) {
                    var3 = var6;
                    var6 = var7;
                    var7 = var3;
                    var3 = var6;
                }

                ints = AnimatedSprite.transformPixels(ints, var6, var7, var10);
            }

            if (DeviceConfig.drawRgbViaImage) {
                Image image = createRgbImage(ints, var6, var7, var8);
                g.drawImage(image, var4, var5, 0);
            } else if (DeviceConfig.clipRgbDrawToScreenManually || DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                boolean var14 = var8;
                int var15 = var7;
                int var16 = var6;
                int var17 = var5;
                int var18 = var4;
                int var19 = var13;
                int var20 = var12;
                int var21 = var3;
                int[] ints2 = ints;
                drawRgbClipped(g, canvasWidth, canvasHeight, ints2, var21, var20, var19, var18, var17, var16, var15, var14);
            } else if (DeviceConfig.compensateRgbDrawTranslate) {
                int translateX = g.getTranslateX();
                int translateY = g.getTranslateY();
                g.translate(-translateX, -translateY);
                g.drawRGB(ints, var2, var3, var4 + translateX, var5 + translateY, var6, var7, var8);
                g.translate(translateX, translateY);
            } else {
                g.drawRGB(ints, var2, var3, var4, var5, var6, var7, var8);
            }
        }
    }

    public static final void drawRgbClipped(
        Graphics g, int var1, int var2, int[] ints, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11
    ) {
        int var12 = 0;
        int var13 = 0;
        if (DeviceConfig.compensateRgbDrawTranslate) {
            var12 = g.getTranslateX();
            var13 = g.getTranslateY();
            g.translate(-var12, -var13);
            var7 += var12;
            var8 += var13;
        }

        int var14 = var5 + var6 * var4;
        if (g == screenGraphics || DeviceConfig.clipRgbDrawToGraphicsClip) {
            if (var7 >= var1 || var7 + var9 <= 0 || var8 >= var2 || var8 + var10 <= 0) {
                return;
            }

            if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                int clipX = getClipX(graphics);
                int clipY = getClipY(graphics);
                int clipWidth = getClipWidth(graphics);
                int clipHeight = getClipHeight(graphics);
                if (clipX >= var1 || clipX + clipWidth <= 0 || clipY >= var2 || clipY + clipHeight <= 0) {
                    return;
                }
            }

            if (var7 <= 0) {
                var14 -= var7;
                var9 += var7;
                var7 = 0;
            }

            if (var7 + var9 >= var1) {
                var9 = var1 - var7;
            }

            if (var8 + var10 >= var2) {
                var10 = var2 - var8;
            }

            if (var8 <= 0) {
                var14 -= var8 * var4;
                var10 += var8;
                var8 = 0;
            }
        }

        if (DeviceConfig.compactRgbArrayBeforeDraw && var14 > 0) {
            int length = ints.length;
            int var20 = 0;

            for (int var21 = var14; var21 < length; var21++) {
                ints[var20++] = ints[var21];
            }

            var14 = 0;
        }

        g.drawRGB(ints, var14, var4, var7, var8, var9, var10, var11);
        if (DeviceConfig.compensateRgbDrawTranslate) {
            g.translate(var12, var13);
        }
    }

    public static void vibrate(int var0) {
        try {
            if (vibrationBlockedUntilMs < frameStartTimeMs) {
                if (DeviceConfig.flashBacklightForVibration) {
                    display.flashBacklight(var0);
                } else {
                    display.vibrate(var0);
                }

                vibrationBlockedUntilMs = frameStartTimeMs + 200L;
            }
        } catch (Exception e) {
        }
    }

    public static final Image createImage(byte[] bytes, int var1, int var2) {
        return DeviceConfig.normalizeColorKeyOnCreateImage ? normalizeColorKey(Image.createImage(bytes, var1, var2)) : Image.createImage(bytes, var1, var2);
    }

    public static final Image normalizeColorKey(Image image) {
        int width = image.getWidth();
        int height = image.getHeight();
        int var3 = width * height;
        Image image2;
        Graphics g;
        (g = (image2 = Image.createImage(width, height)).getGraphics()).setColor(16711935);
        g.fillRect(0, 0, width, height);
        g.drawImage(image, 0, 0, 0);
        int[] sharedDecodeBuffer = AnimatedSprite.sharedDecodeBuffer;
        if (AnimatedSprite.sharedDecodeBuffer == null || sharedDecodeBuffer.length < var3) {
            sharedDecodeBuffer = new int[width * height];
        }

        getRgb(image2, sharedDecodeBuffer, 0, width, 0, 0, width, height);

        for (int var7 = var3 - 1; var7 >= 0; var7--) {
            if ((sharedDecodeBuffer[var7] & 16777215) == 16711935) {
                sharedDecodeBuffer[var7] = 16711935;
            }
        }

        return Image.createRGBImage(sharedDecodeBuffer, width, height, true);
    }

    public static final void getRgb(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, var2, var3, var4, var5, var6, var7);
        if (DeviceConfig.normalizeMagentaOnGetRgb) {
            int var8 = var2 + var6 * var7;

            while (var8-- > var2) {
                if ((ints[var8] & 16777215) == 16711935) {
                    ints[var8] = 16711935;
                }
            }
        }
    }

    static void copyArray(Object obj, int var1, Object obj2, int var3, int var4) throws Exception {
        System.arraycopy(obj, var1, obj2, var3, var4);
    }

    static Object readTypedArray(InputStream in) {
        Object obj = null;

        try {
            int var2;
            int var3 = (var2 = readByteCounted(in)) >> 4;
            int var4 = var2 & 7;
            int var5;
            if ((var2 & 8) != 0) {
                var5 = readShortLECounted(in);
            } else {
                var5 = readByteCounted(in);
            }

            switch (var4) {
                case 0:
                    byte[] bytes = new byte[var5];

                    for (int var7 = 0; var7 < var5; var7++) {
                        bytes[var7] = (byte)readByteCounted(in);
                    }

                    obj = bytes;
                    break;
                case 1:
                    short[] shorts = new short[var5];
                    if (var3 == 0) {
                        for (int var9 = 0; var9 < var5; var9++) {
                            shorts[var9] = (byte)readByteCounted(in);
                        }
                    } else {
                        for (int var10 = 0; var10 < var5; var10++) {
                            shorts[var10] = (short)readShortLECounted(in);
                        }
                    }

                    obj = shorts;
                    break;
                case 2:
                    int[] ints = new int[var5];
                    if (var3 == 0) {
                        for (int var12 = 0; var12 < var5; var12++) {
                            ints[var12] = (byte)readByteCounted(in);
                        }
                    } else if (var3 == 1) {
                        for (int var13 = 0; var13 < var5; var13++) {
                            ints[var13] = (short)readShortLECounted(in);
                        }
                    } else {
                        for (int var14 = 0; var14 < var5; var14++) {
                            ints[var14] = readIntLECounted(in);
                        }
                    }

                    obj = ints;
                    break;
                default:
                    Object[] var15;
                    switch (var4 = var4 & 3) {
                        case 0:
                            if (var3 == 2) {
                                var15 = (Object[])(new byte[var5][]);
                            } else {
                                var15 = (Object[])(new byte[var5][][]);
                            }
                            break;
                        case 1:
                            if (var3 == 2) {
                                var15 = (Object[])(new short[var5][]);
                            } else {
                                var15 = (Object[])(new short[var5][][]);
                            }
                            break;
                        default:
                            if (var3 == 2) {
                                var15 = (Object[])(new int[var5][]);
                            } else {
                                var15 = (Object[])(new int[var5][][]);
                            }
                    }

                    for (int var16 = 0; var16 < var5; var16++) {
                        var15[var16] = readTypedArray(in);
                    }

                    obj = var15;
            }
        } catch (Exception e) {
        }

        return obj;
    }

    static int readByteCounted(InputStream in) throws Exception {
        int var1;
        if ((var1 = in.read()) >= 0) {
            typedReadByteCount++;
        }

        return var1;
    }

    static int readShortLECounted(InputStream in) throws Exception {
        return readByteCounted(in) & 0xFF | (readByteCounted(in) & 0xFF) << 8;
    }

    static int readIntLECounted(InputStream in) throws Exception {
        return readByteCounted(in) & 0xFF | (readByteCounted(in) & 0xFF) << 8 | (readByteCounted(in) & 0xFF) << 16 | (readByteCounted(in) & 0xFF) << 24;
    }

    static int readFullyCounted(InputStream in, byte[] bytes, int var2, int var3) {
        int var4 = var2;
        int var5 = var3;
        int var6 = 0;

        try {
            while (var5 > 0) {
                var6 = in.read(bytes, var4, var5);
                var5 -= var6;
                var4 += var6;
            }
        } catch (Exception e) {
        }

        typedReadByteCount += var3;
        return var3;
    }

    private static int readStringTable(InputStream in) {
        if (DeviceConfig.useChunkedStringTable) {
            int var1 = 0;

            try {
                var1 = readByteCounted(in);
                tableStringCount[var1] = readIntLECounted(in);
                if (tableStringCount[var1] > 1 << DeviceConfig.stringChunkShift) {
                    tableStringCount[var1] = 1 << DeviceConfig.stringChunkShift;
                }

                tableOffsets[var1] = new int[tableStringCount[var1] + 1];

                for (int var2 = 1; var2 < tableStringCount[var1] + 1; var2++) {
                    tableOffsets[var1][var2] = readIntLECounted(in);
                }

                tableData[var1] = new byte[tableOffsets[var1][tableStringCount[var1]]];
                readFullyCounted(in, tableData[var1], 0, tableData[var1].length);
            } catch (Exception e) {
                new StringBuffer().append("exception during loading ").append(e);
            }

            return var1;
        } else {
            try {
                stringCount = readIntLECounted(in);
                stringOffsets = new int[stringCount + 1];

                for (int var4 = 1; var4 < stringCount + 1; var4++) {
                    stringOffsets[var4] = readIntLECounted(in);
                }

                stringData = new byte[stringOffsets[stringCount]];
                readFullyCounted(in, stringData, 0, stringData.length);
            } catch (Exception e2) {
            }

            return stringData.length + (stringCount + 1 << 2);
        }
    }

    static void loadStringTable(String text, int var1) {
        if (DeviceConfig.useChunkedStringTable) {
            unloadStringTable(var1);
        } else {
            unloadAllStrings();
        }

        openPack(text);
        openPackEntry(var1);
        if (DeviceConfig.useChunkedStringTable) {
            if (tableSlotByEntry == null) {
                tableSlotByEntry = new int[DeviceConfig.maxStringTableChunks];

                for (int var2 = 0; var2 < DeviceConfig.maxStringTableChunks; var2++) {
                    tableSlotByEntry[var2] = -1;
                }

                tableData = new byte[DeviceConfig.maxStringTableChunks][];
                tableOffsets = new int[DeviceConfig.maxStringTableChunks][];
                tableStringCount = new int[DeviceConfig.maxStringTableChunks];
                if (DeviceConfig.cacheDecodedStrings) {
                    tableStringCache = new String[DeviceConfig.maxStringTableChunks][];
                }
            }

            if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
                byte[] bytes = readPackEntry(var1);
                ByteArrayInputStream in = new ByteArrayInputStream(bytes);
                tableSlotByEntry[var1] = readStringTable(in);
            } else {
                tableSlotByEntry[var1] = readStringTable(packStream);
            }

            closePackStream();
            if (DeviceConfig.cacheDecodedStrings) {
                cacheStringTable(tableSlotByEntry[var1]);
                return;
            }
        } else {
            if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
                byte[] bytes2 = readPackEntry(var1);
                readStringTable(new ByteArrayInputStream(bytes2));
            } else {
                readStringTable(packStream);
            }

            closePackStream();
            if (DeviceConfig.cacheDecodedStrings) {
                cacheAllStrings();
            }
        }
    }

    static String decodeUtf8(byte[] bytes, int var1, int var2) {
        char[] chars = new char[var2];
        int var4 = 0;
        int var5 = var1;
        int var6 = var1 + var2;

        while (var5 < var6) {
            if ((bytes[var5] & 128) == 0) {
                chars[var4++] = (char)bytes[var5++];
            } else if ((bytes[var5] & 224) != 224 || var5 + 2 >= var6 || (bytes[var5 + 1] & 192) != 128 || (bytes[var5 + 2] & 192) != 128) {
                if ((bytes[var5] & 192) != 192 || var5 + 1 >= var6 || (bytes[var5 + 1] & 192) != 128) {
                    return "";
                }

                chars[var4++] = (char)((bytes[var5] & 31) << 6 | bytes[var5 + 1] & 63);
                var5 += 2;
            } else {
                chars[var4++] = (char)((bytes[var5] & 15) << 12 | (bytes[var5 + 1] & 63) << 6 | bytes[var5 + 2] & 63);
                var5 += 3;
            }
        }

        return new String(chars, 0, var4);
    }

    static String getString(int var0) {
        if (DeviceConfig.useChunkedStringTable) {
            int var1 = var0 >> DeviceConfig.stringChunkShift;
            int var2 = var0 & (1 << DeviceConfig.stringChunkShift) - 1;
            if (DeviceConfig.cacheDecodedStrings && tableStringCache != null && tableStringCache[var1] != null) {
                return tableStringCache[var1][var2];
            }

            try {
                int var3;
                if ((var3 = tableOffsets[var1][var2 + 1] - tableOffsets[var1][var2]) == 0) {
                    return null;
                } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                    return !textEncoding.equals("UTF-8")
                        ? new String(tableData[var1], tableOffsets[var1][var2], var3, textEncoding)
                        : decodeUtf8(tableData[var1], tableOffsets[var1][var2], var3);
                } else {
                    return new String(tableData[var1], tableOffsets[var1][var2], var3, textEncoding);
                }
            } catch (Exception e) {
                return null;
            }
        } else {
            if (DeviceConfig.cacheDecodedStrings && stringCache != null) {
                return stringCache[var0];
            }

            try {
                int var5;
                if ((var5 = stringOffsets[var0 + 1] - stringOffsets[var0]) == 0) {
                    return null;
                } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                    return !textEncoding.equals("UTF-8")
                        ? new String(stringData, stringOffsets[var0], var5, textEncoding)
                        : decodeUtf8(stringData, stringOffsets[var0], var5);
                } else {
                    return new String(stringData, stringOffsets[var0], var5, textEncoding);
                }
            } catch (Exception e2) {
                return null;
            }
        }
    }

    static void cacheAllStrings() {
        if (DeviceConfig.useChunkedStringTable) {
            for (int var0 = 0; var0 < DeviceConfig.maxStringTableChunks; var0++) {
                cacheStringTable(var0);
            }
        } else {
            boolean var1 = false;
            String[] strings = new String[stringCount];

            for (int var3 = 0; var3 < stringCount; var3++) {
                strings[var3] = getString(var3);
            }

            stringCache = strings;
            stringOffsets = null;
            stringData = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static void cacheStringTable(int var0) {
        if (DeviceConfig.useChunkedStringTable && tableStringCount[var0] != 0) {
            String[] strings = new String[tableStringCount[var0]];

            for (int var2 = 0; var2 < tableStringCount[var0]; var2++) {
                strings[var2] = getString(var2 + (var0 << DeviceConfig.stringChunkShift));
            }

            tableStringCache[var0] = strings;
            tableOffsets[var0] = null;
            tableData[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static void unloadAllStrings() {
        if (DeviceConfig.useChunkedStringTable) {
            for (int var0 = 0; var0 < DeviceConfig.maxStringTableChunks; var0++) {
                unloadStringTable(var0);
            }
        } else {
            if (stringCache != null) {
                for (int var1 = 0; var1 < stringCount; var1++) {
                    stringCache[var1] = null;
                }

                stringCache = null;
            }

            stringOffsets = null;
            stringData = null;
            stringCount = 0;
        }
    }

    static void unloadStringTable(int var0) {
        if (DeviceConfig.useChunkedStringTable && tableSlotByEntry != null) {
            int var1;
            if ((var1 = tableSlotByEntry[var0]) == -1) {
                return;
            }

            if (tableStringCache[var1] != null) {
                for (int var2 = 0; var2 < tableStringCount[var1]; var2++) {
                    tableStringCache[var1][var2] = null;
                }

                tableStringCache[var1] = null;
            }

            tableOffsets[var1] = null;
            tableData[var1] = null;
            tableStringCount[var1] = 0;
            tableSlotByEntry[var0] = -1;
        }
    }

    private static void closeRecordStore() {
        if (currentRecordStore != null) {
            try {
                currentRecordStore.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            currentRecordStore = null;
        }
    }

    private static void openRecordStore(String text) throws RecordStoreException {
        if (DeviceConfig.openRecordStoreWithVendor && rmsAuthorizationMode != null && rmsSuiteName != null) {
            currentRecordStore = RecordStore.openRecordStore(text, rmsAuthorizationMode, rmsSuiteName);
        } else {
            currentRecordStore = RecordStore.openRecordStore(text, true);
        }
    }

    static byte[] loadRms(String text) {
        if (DeviceConfig.recordChunkSize <= 0) {
            return readRmsSingleRecord(text);
        }

        boolean var1 = false;
        int var2 = 0;
        int var3 = 0;

        try {
            for (; !var1; closeRecordStore()) {
                openRecordStore(text + var2);
                if (currentRecordStore.getNumRecords() > 0) {
                    var3 += currentRecordStore.getRecordSize(1);
                    var2++;
                } else {
                    var1 = true;
                }
            }
        } catch (Exception e) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(e);
        }

        if (var3 <= 0) {
            return null;
        }

        byte[] bytes = new byte[var3];
        int var6 = 0;

        for (int var7 = 0; var7 < var2; var7++) {
            byte[] bytes2;
            System.arraycopy(bytes2 = loadRms(text + var7), 0, bytes, var6, bytes2.length);
            var6 += bytes2.length;
        }

        return bytes;
    }

    private static byte[] readRmsSingleRecord(String text) {
        byte[] bytes = null;

        try {
            openRecordStore(text);
            if (currentRecordStore.getNumRecords() > 0) {
                bytes = currentRecordStore.getRecord(1);
            }
        } catch (RecordStoreException var2) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var2);
            bytes = null;
        }

        closeRecordStore();
        return bytes;
    }

    static void saveRms(String text, byte[] bytes) {
        if (DeviceConfig.recordChunkSize > 0) {
            int var2 = 0;
            int length = bytes.length;

            for (int var4 = 0; length > 0; var4++) {
                writeRmsRecord(text + var4, bytes, var2, DeviceConfig.recordChunkSize < length ? DeviceConfig.recordChunkSize : length);
                var2 += DeviceConfig.recordChunkSize;
                length -= DeviceConfig.recordChunkSize;
            }
        } else {
            writeRmsRecord(text, bytes, 0, bytes.length);
        }
    }

    private static void writeRmsRecord(String text, byte[] bytes, int var2, int var3) {
        try {
            openRecordStore(text);
            if (currentRecordStore.getNumRecords() > 0) {
                currentRecordStore.setRecord(1, bytes, var2, var3);
            } else {
                currentRecordStore.addRecord(bytes, var2, var3);
            }
        } catch (RecordStoreException var4) {
        }

        closeRecordStore();
    }

    private static InputStream openRmsAsStream(String text) {
        rmsPackData = null;

        try {
            rmsPackData = loadRms(text);
        } catch (Exception e) {
        }

        return rmsPackData != null ? new ByteArrayInputStream(rmsPackData) : null;
    }

    public static void setTranslucentFillColor(int var0) {
        if (var0 != translucentFillColor
            || DeviceConfig.useImageForTranslucentFillTile && fillImage == null
            || !DeviceConfig.useImageForTranslucentFillTile && fillBuffer == null) {
            translucentFillColor = var0;
            if (DeviceConfig.useImageForTranslucentFillTile
                && DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize < DeviceConfig.spriteScratchBufferSize) {
                fillBuffer = AnimatedSprite.sharedDecodeBuffer;
            }

            if (fillBuffer == null) {
                fillBuffer = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
            }

            int var1 = DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize;

            while (var1 > 0) {
                fillBuffer[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                fillImage = createRgbImage(fillBuffer, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
            }
        }
    }

    public static void fillRectTranslucent(Graphics g, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        int clipX = getClipX(g);
        int clipY = getClipY(g);
        int clipWidth = getClipWidth(g);
        int clipHeight = getClipHeight(g);
        int var9 = var1 > clipX ? var1 : clipX;
        int var10 = var2 > clipY ? var2 : clipY;
        int var11 = (var1 + var3 < clipX + clipWidth ? var1 + var3 : clipX + clipWidth) - var9;
        int var12 = (var2 + var4 < clipY + clipHeight ? var2 + var4 : clipY + clipHeight) - var10;
        if (var11 > 0 && var12 > 0) {
            setClip(g, var9, var10, var11, var12);
            if (!DeviceConfig.useImageForTranslucentFillTile && var11 * var12 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var13 = var12;
                int var14 = var11;
                int var15 = var10;
                int var16 = var9;
                int var17 = var11;
                int[] fillBuffer2 = fillBuffer;
                drawRgb(g, fillBuffer2, 0, var17, var16, var15, var14, var13, true, true, 0);
            } else {
                var11 += var9;
                var12 += var10;

                for (int var19 = var9; var19 < var11; var19 += DeviceConfig.translucentFillTileSize) {
                    for (int var20 = var10; var20 < var12; var20 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            drawImage(g, fillImage, var19, var20, 20);
                        } else {
                            int translucentFillTileSize = DeviceConfig.translucentFillTileSize;
                            int translucentFillTileSize2 = DeviceConfig.translucentFillTileSize;
                            int var23 = var20;
                            int var24 = var19;
                            int translucentFillTileSize3 = DeviceConfig.translucentFillTileSize;
                            int[] fillBuffer3 = fillBuffer;
                            drawRgb(g, fillBuffer3, 0, translucentFillTileSize3, var24, var23, translucentFillTileSize2, translucentFillTileSize, true, true, 0);
                        }
                    }
                }
            }

            setClip(g, clipX, clipY, clipWidth, clipHeight);
        }
    }

    static void drawAlphaRect(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int var6 = var5 >> 24 & 0xFF;
        var5 &= 16777215;
        drawAlphaLine(g, var1 + 1, var2, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(g, var1, var2, var1, var2 + var4, var5, var6, var6);
        drawAlphaLine(g, var1 + var3, var2 + var4, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(g, var1 + var3 + 1, var2 + var4, var1, var2 + var4, var5, var6, var6);
    }

    private static final void blendAdditive(int[] ints, int var1, int var2, int var3, int[] ints2, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = ints[var12];
                int var15 = ints2[var10];
                int var16 = var14 & 0xFF0000;
                int var17 = var14 & 0xFF00;
                int var18 = var14 & 0xFF;
                int var19 = var15 & 0xFF0000;
                int var20 = var15 & 0xFF00;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = var16 + var19) > 16711680) {
                    var22 = 16711680;
                }

                int var23;
                if ((var23 = var17 + var20) > 65280) {
                    var23 = 65280;
                }

                int var24;
                if ((var24 = var18 + var21) > 255) {
                    var24 = 255;
                }

                ints2[var10] = 0xFF000000 | var22 | var23 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final void blendModulate(int[] ints, int var1, int var2, int var3, int[] ints2, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = ints[var12];
                int var15 = ints2[var10];
                int var16 = (var14 & 0xFF0000) >> 16;
                int var17 = (var14 & 0xFF00) >> 8;
                int var18 = var14 & 0xFF;
                int var19 = (var15 & 0xFF0000) >> 16;
                int var20 = (var15 & 0xFF00) >> 8;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = (var16 * var19 >> 6) + var19) > 255) {
                    var22 = 255;
                }

                int var23;
                if ((var23 = (var17 * var20 >> 6) + var20) > 255) {
                    var23 = 255;
                }

                int var24;
                if ((var24 = (var18 * var21 >> 6) + var21) > 255) {
                    var24 = 255;
                }

                ints2[var10] = 0xFF000000 | var22 << 16 | var23 << 8 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final int[] applyGrayscale(int[] ints, int[] ints2, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var2;
        if (var4 < 0) {
            if (var3 <= 0) {
                while (var7 != 0) {
                    int var8;
                    int var9 = ((var8 = ints[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    ints2[var7] = var8 & -65536 | var9 << 8 | var9;
                }
            } else if (var3 < 255) {
                while (var7 != 0) {
                    int var10;
                    int var11 = ((var10 = ints[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    ints2[var7] = var10 & -65536;
                    int var12 = (var10 & 0xFF00) >> 8 & 0xFF;
                    int var13 = var11 + ((var12 - var11) * var3 >> 8);
                    ints2[var7] |= (var13 & 0xFF) << 8;
                    var12 = var10 & 0xFF;
                    int var14 = var11 + ((var12 - var11) * var3 >> 8);
                    ints2[var7] |= var14 & 0xFF;
                }
            } else {
                ints2 = ints;
            }
        } else {
            resultHasAlpha = true;
            if (var6) {
                while (var7 != 0) {
                    int var15;
                    int var16 = ((var15 = ints[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    int var17 = ((ints[var7] >> 24 & 0xFF) * var4 >> 8 & 0xFF) << 24;
                    ints2[var7] = var17 | var16 << 16 | var16 << 8 | var16;
                }
            } else if (var5) {
                var4 <<= 24;

                while (var7 != 0) {
                    int var18;
                    if (((var18 = ints[--var7]) & 16711935) != 16711935) {
                        int var19 = (var18 & 0xFF0000) >> 16 & 0xFF;
                        ints2[var7] = var4 | var19 << 16 | var19 << 8 | var19;
                    } else {
                        ints2[var7] = 0;
                    }
                }
            } else {
                var4 <<= 24;

                while (var7 != 0) {
                    int var20;
                    int var21 = ((var20 = ints[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    ints2[var7] = var4 | var21 << 16 | var21 << 8 | var21;
                }
            }
        }

        return ints2;
    }

    private static final int[] applyConstantAlpha(int[] ints, int[] ints2, int var2, int var3, boolean var4, boolean var5) {
        var3 = (var3 < 0 ? 0 : (var3 > 255 ? 255 : var3)) & 0xFF;
        if (var5) {
            while (var2 > 0) {
                int var6 = ((ints[--var2] >> 24 & 0xFF) * var3 >> 8 & 0xFF) << 24;
                ints2[var2] = ints[var2] & 16777215 | var6;
            }
        } else if (var4) {
            var3 <<= 24;

            while (var2 > 0) {
                if ((ints[--var2] & 16777215) != 16711935) {
                    ints2[var2] = ints[var2] & 16777215 | var3;
                } else {
                    ints2[var2] = 0;
                }
            }
        } else {
            var3 <<= 24;

            while (var2 > 0) {
                ints2[--var2] = ints[var2] & 16777215 | var3;
            }
        }

        resultHasAlpha = true;
        return ints2;
    }

    private static final int[] applyScaleAndAlpha(
        Graphics g, int[] ints, int[] ints2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10
    ) {
        int length = ints.length;
        int var12 = 0;
        int var13 = var5 * var7 / 100 + 1;
        int var14 = var6 * var7 / 100 + 1;
        int var15;
        int var16 = var15 = ints2.length / var13;
        int var17 = var4;
        if (var8 < 0) {
            for (int var18 = 0; var18 < var14; var18++) {
                int var19 = var14;
                int var20 = var6;
                int var21 = var18 * var20 / var19 * var5;

                for (int var22 = 0; var22 < var13; var22++) {
                    int var23 = var13;
                    int var24 = var5;
                    int var25;
                    if ((var25 = var21 + var22 * var24 / var23) < length) {
                        ints2[var12++] = ints[var25];
                    } else {
                        ints2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(g, ints2, 0, var13, var3, var17, var13, var15, var9);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && !var9) {
            var9 = true;
            var8 <<= 24;

            for (int var26 = 0; var26 < var14; var26++) {
                int var27 = var14;
                int var28 = var6;
                int var29 = var26 * var28 / var27 * var5;

                for (int var30 = 0; var30 < var13; var30++) {
                    int var31 = var13;
                    int var32 = var5;
                    int var33;
                    if ((var33 = var29 + var30 * var32 / var31) < length) {
                        ints2[var12++] = var8 | ints[var33] & 16777215;
                    } else {
                        ints2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(g, ints2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && var9) {
            var9 = true;
            var8 <<= 24;

            for (int var34 = 0; var34 < var14; var34++) {
                int var35 = var14;
                int var36 = var6;
                int var37 = var34 * var36 / var35 * var5;

                for (int var38 = 0; var38 < var13; var38++) {
                    int var39 = var13;
                    int var40 = var5;
                    int var41;
                    if ((var41 = var37 + var38 * var40 / var39) < length) {
                        int var42;
                        if ((var42 = ints[var41] & 16777215) != 16711935) {
                            ints2[var12++] = var8 | var42;
                        } else {
                            ints2[var12++] = 0;
                        }
                    } else {
                        ints2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(g, ints2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else {
            var9 = true;

            for (int var43 = 0; var43 < var14; var43++) {
                int var44 = var14;
                int var45 = var6;
                int var46 = var43 * var45 / var44 * var5;

                for (int var47 = 0; var47 < var13; var47++) {
                    int var48 = var13;
                    int var49 = var5;
                    int var50;
                    if ((var50 = var46 + var47 * var49 / var48) < length) {
                        int var51 = ((ints[var50] >> 24 & 0xFF) * var8 >> 8 & 0xFF) << 24;
                        ints2[var12++] = var51 | ints[var50] & 16777215;
                    } else {
                        ints2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(g, ints2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        }

        if (var16 != var15) {
            drawRgbSimple(g, ints2, 0, var13, var3, var17, var13, var15 - var16, var9);
        }

        return null;
    }

    private static final int[] applyHighlightBand(Graphics g, int[] ints, int[] ints2, int var3, int var4, int var5, int var6, boolean var7) {
        if (DeviceConfig.hasHighlightBandEffect) {
            int var8 = effectParams[8][1];
            int var9 = effectParams[8][2];
            int var10 = effectParams[8][3] & 16777215;
            int var11 = effectParams[8][5];
            int var12 = (1 << var11) - 1;
            int var13 = 0;
            if (effectParams[8][4] != 0) {
                int var14;
                var8 = (var14 = var8 - var3) - (var9 >> 1);
            }

            drawRgbSimple(g, ints, 0, var5, var3, var4, var5, var6, true);
            if (!var7) {
                for (int var15 = 0; var15 < var6; var15++) {
                    for (int var16 = 0; var16 < var5; var16++) {
                        int var17 = 0;
                        if (var16 > var8 && var16 < var8 + var9 && (ints[var13] & 0xFF000000) != 0) {
                            var17 = var12
                                - (((var16 - (var8 + (var9 >> 1)) < 0 ? -(var16 - (var8 + (var9 >> 1))) : var16 - (var8 + (var9 >> 1))) << var11) - 1)
                                    / (var9 >> 1);
                        }

                        ints2[var13] = (var17 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            } else {
                for (int var18 = 0; var18 < var6; var18++) {
                    for (int var19 = 0; var19 < var5; var19++) {
                        int var20 = 0;
                        if (var19 > var8 && var19 < var8 + var9 && (ints[var13] & 0xFF000000) != 0) {
                            var20 = var12
                                - ((var19 - (var8 + (var9 >> 1)) < 0 ? -(var19 - (var8 + (var9 >> 1))) : var19 - (var8 + (var9 >> 1))) << var11) / (var9 >> 1);
                        }

                        int var21 = (ints[var13] >> 24 & 0xFF) * var20 >> 8;
                        ints2[var13] = (var21 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            }

            resultHasAlpha = true;
            return ints2;
        } else {
            return null;
        }
    }

    static final void applyAlphaGradient(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var3 != 32 && var3 != 16) {
            if (var3 == 4 || var3 == 8) {
                if (var6 < 0) {
                    var6 = (var6 < 0 ? -var6 : var6) * var1 / 100;
                }

                if (var7 < 0) {
                    var7 = (var7 < 0 ? -var7 : var7) * var1 / 100;
                }

                if (var3 == 8) {
                    int var8 = var4;
                    var4 = var5;
                    var5 = var8;
                    var8 = var6;
                    var6 = var7;
                    var7 = var8;
                }

                int var9 = var5 - var4;
                int var10 = var4;
                int var11 = var1 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
                var6 = var1 - var6;
                var9 = var11 == 0 ? 0 : (var9 << 16) / var11;
                int var12;
                int var13 = (var12 = var10 << 16) << 8 & 0xFF000000;
                int var14 = var1 * var2;
                int var15 = var1;

                while (var15 > 0) {
                    var15--;

                    for (int var16 = --var14; var16 >= 0; var16 -= var1) {
                        if ((ints[var16] & 0xFF000000) != 0) {
                            ints[var16] = var13 | ints[var16] & 16777215;
                        }
                    }

                    if (var15 >= var7 && var15 <= var6) {
                        var13 = (var12 += var9) << 8 & 0xFF000000;
                    }
                }
            }
        } else {
            if (var6 < 0) {
                var6 = (var6 < 0 ? -var6 : var6) * var2 / 100;
            }

            if (var7 < 0) {
                var7 = (var7 < 0 ? -var7 : var7) * var2 / 100;
            }

            if (var3 == 32) {
                int var17 = var4;
                var4 = var5;
                var5 = var17;
                var17 = var6;
                var6 = var7;
                var7 = var17;
            }

            int var18 = var5 - var4;
            int var19 = var4;
            int var20 = var2 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
            var6 = var2 - var6;
            var18 = var20 == 0 ? 0 : (var18 << 16) / var20;
            int var21;
            int var22 = (var21 = var19 << 16) << 8 & 0xFF000000;
            int var23 = var1 * var2;
            int var24 = var2;

            while (var24 > 0) {
                var24--;
                int var25 = var1;

                while (var25 > 0) {
                    var25--;
                    if ((ints[--var23] & 0xFF000000) != 0) {
                        ints[var23] = var22 | ints[var23] & 16777215;
                    }
                }

                if (var24 >= var7 && var24 <= var6) {
                    var22 = (var21 += var18) << 8 & 0xFF000000;
                }
            }
        }
    }

    static final int grayscaleFromRed(int var0) {
        int var1 = (var0 & 0xFF0000) >> 16 & 0xFF;
        return var0 & -65536 | var1 << 8 | var1;
    }

    private static final void captureScreenRegion(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.copyBufferRegion(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                ints,
                var1,
                var2,
                var3,
                var4,
                var5,
                var6
            );
        } else if (hasScreenCaptureEffects) {
            getRgb(effectFrameImage, ints, var1, var2, var3, var4, var5, var6);
        }
    }

    private static final void drawRgbSimple(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
        boolean var9 = var8;
        int var10 = var7;
        int var11 = var6;
        int var12 = var5;
        int var13 = var4;
        int var14 = var3;
        int var15 = var2;
        int[] ints2 = ints;
        drawRgb(g, ints2, var15, var14, var13, var12, var11, var10, var9, true, 0);
    }

    static final void resetImageEffectParams(int var0) {
        switch (var0) {
            case 0:
                if (DeviceConfig.hasScreenEffect0) {
                    effectParams[0][4] = 250;
                    return;
                }
                break;
            case 1:
                if (DeviceConfig.hasScreenEffect1) {
                    effectParams[1][3] = 250;
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                break;
            case 7:
                if (DeviceConfig.hasGrayscaleEffect) {
                    effectParams[7][1] = -1;
                    effectParams[7][0] = -1;
                    effectParams[7][2] = 0;
                    return;
                }
                break;
            case 8:
                if (DeviceConfig.hasHighlightBandEffect) {
                    effectParams[8][1] = 0;
                    effectParams[8][2] = 40;
                    effectParams[8][3] = 16777215;
                    effectParams[8][4] = 0;
                    effectParams[8][5] = 8;
                    effectParams[8][0] = -1;
                    return;
                }
                break;
            case 9:
                if (DeviceConfig.hasScreenEffect9) {
                    effectParams[9][0] = 172;
                    effectParams[9][1] = 104;
                    effectParams[9][2] = 2;
                    effectParams[9][3] = 0;
                    effectParams[9][4] = 0;
                    effectParams[9][5] = 0;
                    effectParams[9][6] = 1 << DeviceConfig.fixedPointShift;
                    effectParams[9][7] = 2 << DeviceConfig.fixedPointShift;
                    effectParams[9][8] = 4;
                    effectParams[9][9] = 4;
                    effectParams[9][10] = 16;
                    effectParams[9][11] = 112;
                    effectParams[9][12] = 64;
                    effectParams[9][13] = 72;
                    effectParams[9][14] = 3;
                    return;
                }
                break;
            case 10:
                if (DeviceConfig.hasConstantAlphaEffect) {
                    effectParams[10][1] = 255;
                    effectParams[10][0] = -1;
                    return;
                }
                break;
            case 11:
                if (DeviceConfig.hasScaleAlphaEffect) {
                    effectParams[11][1] = 100;
                    effectParams[11][2] = -1;
                    effectParams[11][0] = -1;
                }
        }
    }

    static final void requestEffectRedraw(int var0) {
        pendingEffectMask |= 1 << var0;
    }

    static final boolean hasPendingEffectRedraw() {
        return maybeEffectFrameCounter != 0 || pendingEffectMask != 0;
    }

    static final void enableImageEffect(int var0, boolean var1) {
        enabledEffectMask |= 1 << var0;
        if (!hasScreenCaptureEffects && !DeviceConfig.hasSoftwareFrameBuffer && (1 << var0 & 639) != 0) {
            enabledEffectMask &= -640;
        }

        if ((1 << var0 & 31) != 0) {
            requestEffectRedraw(var0);
        }

        if (var1) {
            resetImageEffectParams(var0);
        }
    }

    static final boolean isImageEffectEnabled(int var0) {
        return (enabledEffectMask & 1 << var0) != 0;
    }

    private static final boolean resolveTriState(boolean var0, int var1) {
        if (var1 == 1) {
            return false;
        } else {
            return var1 == 2 ? true : var0;
        }
    }

    static final int[] applyImageEffectsToImage(Graphics g, Image image, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        int[] sharedDecodeBuffer = AnimatedSprite.getSharedDecodeBuffer(null);
        getRgb(image, sharedDecodeBuffer, 0, var4, 0, 0, var4, var5);
        return applyImageEffects(g, sharedDecodeBuffer, var2, var3, var4, var5, var6, var7, var8);
    }

    static final int[] applyImageEffects(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        resultHasAlpha = var7;
        resultWidth = var4;
        resultHeight = var5;
        if ((enabledEffectMask & 3456) != 0) {
            if ((var6 & 4) != 0) {
                resultWidth = var5;
                resultHeight = var4;
                var4 = resultWidth;
                var5 = resultHeight;
            }

            ints = AnimatedSprite.transformPixels(ints, var4, var5, var6);
        }

        int[] transformTarget = AnimatedSprite.getTransformTarget(ints, var4, var5);
        if ((enabledEffectMask & 2048) != 0) {
            if (DeviceConfig.hasScaleAlphaEffect) {
                var8 = resolveTriState(var8, effectParams[11][0]);
                if (effectParams[11][1] == 100 && effectParams[11][2] == -1) {
                    return ints;
                }

                return applyScaleAndAlpha(g, ints, transformTarget, var2, var3, var4, var5, effectParams[11][1], effectParams[11][2], var7, var8);
            }
        } else if ((enabledEffectMask & 1024) != 0) {
            if (DeviceConfig.hasConstantAlphaEffect) {
                var8 = resolveTriState(var8, effectParams[10][0]);
                return applyConstantAlpha(ints, transformTarget, var4 * var5, effectParams[10][1], var7, var8);
            }
        } else if ((enabledEffectMask & 128) != 0) {
            if (DeviceConfig.hasGrayscaleEffect) {
                var8 = resolveTriState(var8, effectParams[7][0]);
                return applyGrayscale(ints, transformTarget, var4 * var5, effectParams[7][2], effectParams[7][1], var7, var8);
            }
        } else if ((enabledEffectMask & 256) != 0) {
            if (DeviceConfig.hasHighlightBandEffect) {
                var8 = resolveTriState(var8, effectParams[8][0]);
                return applyHighlightBand(g, ints, transformTarget, var2, var3, var4, var5, var8);
            }
        } else if ((enabledEffectMask & 32) != 0) {
            if (DeviceConfig.hasBlendEffect5) {
                return blendWithBackground(g, ints, transformTarget, var2, var3, var4, var5, var6, (enabledEffectMask & 32) != 0, (enabledEffectMask & 64) != 0, true);
            }
        } else if ((enabledEffectMask & 64) != 0 && DeviceConfig.hasBlendEffect6) {
            return blendWithBackground(g, ints, transformTarget, var2, var3, var4, var5, var6, (enabledEffectMask & 32) != 0, (enabledEffectMask & 64) != 0, true);
        }

        return null;
    }

    static final int[] blendWithBackground(
        Graphics g, int[] ints, int[] ints2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10
    ) {
        int var11 = 0;
        int var12 = 0;
        int var13 = var5;
        int var14 = var6;
        int var15 = var5;
        int var16 = var6;
        int clipX = getClipX(g);
        int clipY = getClipY(g);
        int clipWidth = getClipWidth(g);
        int clipHeight = getClipHeight(g);
        if ((var7 & 4) != 0) {
            var13 = var16;
            var14 = var15;
        }

        var15 = var13;
        var16 = var14;
        if (var4 + var16 > clipHeight + clipY) {
            var16 = clipHeight + clipY - var4;
        }

        if (var3 + var15 > clipWidth + clipX) {
            var15 = clipWidth + clipX - var3;
        }

        if (var3 < clipX) {
            var11 = clipX - var3;
            var15 = var13 - var11;
            var3 = 0;
        }

        if (var4 < clipY) {
            var12 = clipY - var4;
            var16 = var14 - var12;
            var4 = 0;
        }

        if (var13 <= 0 || var15 <= 0) {
            return ints;
        }

        if (var14 > 0 && var16 > 0) {
            if (var10) {
                captureScreenRegion(ints2, 0, var15, var3, var4, var15, var16);
            }

            if (var15 != var13 || var16 != var14) {
                for (int var21 = var16 - 1; var21 >= 0; var21--) {
                    System.arraycopy(ints2, var21 * var15, ints2, var11 + (var21 + var12) * var13, var15);
                }
            }

            if ((var7 & 4) != 0) {
                int var22 = 0;
                int var23 = var14;
                byte var24 = 1;
                if ((var7 & 1) != 0) {
                    var22 = var14 - 1;
                    var23 = -1;
                    var24 = -1;
                }

                int var25 = var13 - 1;
                int var26 = -var14;
                int var27 = (var13 - 1) * var14;
                if ((var7 & 2) != 0) {
                    var26 = var14;
                    var27 = 0;
                }

                byte var28 = var24;
                int var29 = var22;
                if (var8) {
                    blendAdditive(ints, var29, var27, var28, ints2, var22, var24, var23, var25, var26);
                }

                if (var9) {
                    blendModulate(ints, var29, var27, var28, ints2, var22, var24, var23, var25, var26);
                }
            } else {
                int var30 = 0;
                int var31 = var14;
                byte var32 = 1;
                if ((var7 & 2) != 0) {
                    var30 = var14 - 1;
                    var31 = -1;
                    var32 = -1;
                }

                int var33 = var13 - 1;
                byte var34 = 1;
                int var35 = 0;
                if ((var7 & 1) != 0) {
                    var34 = -1;
                    var35 = var13 - 1;
                }

                int var36 = var32 * var5;
                int var37 = var30 * var5;
                if (var8) {
                    blendAdditive(ints, var37, var35, var36, ints2, var30, var32, var31, var33, var34);
                }

                if (var9) {
                    blendModulate(ints, var37, var35, var36, ints2, var30, var32, var31, var33, var34);
                }
            }

            resultWidth = var13;
            resultHeight = var14;
            resultHasAlpha = false;
            return ints2;
        } else {
            return ints;
        }
    }

    public static void fillGradientRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = var4 >> 16 & 0xFF;
        int var8 = var4 >> 8 & 0xFF;
        int var9 = var4 >> 0 & 0xFF;
        int var10 = var5 >> 16 & 0xFF;
        int var11 = var5 >> 8 & 0xFF;
        int var12 = var5 >> 0 & 0xFF;
        int var13 = var10 - var7;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var0 + var2 - 1;
        int var17 = var1 + var3 - 1;
        var7 <<= 16;
        var8 <<= 16;
        var9 <<= 16;
        if (var6 == 4) {
            int var18 = var16 - var0;
            var13 = (var13 << 16) / var18;
            var14 = (var14 << 16) / var18;
            var15 = (var15 << 16) / var18;

            for (int var19 = var16; var19 >= var0; var19--) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var19, var1, var19, var17);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 8) {
            int var20 = var16 - var0;
            var13 = (var13 << 16) / var20;
            var14 = (var14 << 16) / var20;
            var15 = (var15 << 16) / var20;

            for (int var21 = var0; var21 <= var16; var21++) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var21, var1, var21, var17);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 16) {
            int var22 = var17 - var1;
            var13 = (var13 << 16) / var22;
            var14 = (var14 << 16) / var22;
            var15 = (var15 << 16) / var22;

            for (int var23 = var17; var23 >= var1; var23--) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var0, var23, var16, var23);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 32) {
            int var24 = var17 - var1;
            var13 = (var13 << 16) / var24;
            var14 = (var14 << 16) / var24;
            var15 = (var15 << 16) / var24;

            for (int var25 = var1; var25 <= var17; var25++) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var0, var25, var16, var25);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        }
    }

    public static void fillGradientRectAlpha(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = var2;
        int var8 = var3;
        if (var6 == 16 || var6 == 32) {
            var7 = var3;
            var8 = var2;
        }

        if (var6 == 4 || var6 == 16) {
            int var9 = var4;
            var4 = var5;
            var5 = var9;
        }

        int[] sharedDecodeBuffer = AnimatedSprite.getSharedDecodeBuffer(null);
        int var11 = var8 < sharedDecodeBuffer.length / var7 ? var8 : sharedDecodeBuffer.length / var7;
        int var12 = var4 >> 24 & 0xFF;
        int var13 = var4 >> 16 & 0xFF;
        int var14 = var4 >> 8 & 0xFF;
        int var15 = var4 >> 0 & 0xFF;
        int var16 = var5 >> 24 & 0xFF;
        int var17 = var5 >> 16 & 0xFF;
        int var18 = var5 >> 8 & 0xFF;
        int var19 = var5 >> 0 & 0xFF;
        var7--;
        int var20 = (var16 - var12 << 16) / var7;
        int var21 = (var17 - var13 << 16) / var7;
        int var22 = (var18 - var14 << 16) / var7;
        int var23 = (var19 - var15 << 16) / var7;
        var7++;
        var12 <<= 16;
        var13 <<= 16;
        var14 <<= 16;
        var15 <<= 16;
        if (var6 != 4 && var6 != 8) {
            var18 = 1;
            var19 = 0;
        } else {
            var18 = var2;
            var19 = -(var2 * var11) + 1;
        }

        int var24 = 0;

        for (int var25 = 0; var25 < var7; var25++) {
            for (int var26 = var11; --var26 >= 0; var24 += var18) {
                sharedDecodeBuffer[var24] = var4;
            }

            var12 += var20;
            var13 += var21;
            var14 += var22;
            var15 += var23;
            var4 = var12 << 8 & 0xFF000000 | var13 & 0xFF0000 | var14 >> 8 & 0xFF00 | var15 >> 16 & 0xFF;
            var24 += var19;
        }

        if (var6 != 4 && var6 != 8) {
            if (var6 == 16 || var6 == 32) {
                while (var8 > 0) {
                    int var27 = var11 < var8 ? var11 : var8;
                    int var28 = var3;
                    int var29 = var27;
                    int var30 = var1;
                    int var31 = var0;
                    int var32 = var11;
                    int[] ints = sharedDecodeBuffer;
                    Graphics graphics2 = graphics;
                    drawRgb(graphics, ints, 0, var32, var31, var30, var29, var28, true, true, 0);
                    var0 += var11;
                    var8 -= var11;
                }
            }
        } else {
            while (var8 > 0) {
                int var35 = var11 < var8 ? var11 : var8;
                int var36 = var2;
                int var37 = var1;
                int var38 = var0;
                int var39 = var2;
                int[] ints2 = sharedDecodeBuffer;
                Graphics graphics3 = graphics;
                drawRgb(graphics, ints2, 0, var39, var38, var37, var36, var35, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }

    static void drawAlphaLine(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        int var8 = var3 - var1;
        int var9 = var4 - var2;
        if ((var8 < 0 ? -var8 : var8) > (var9 < 0 ? -var9 : var9)) {
            if (var3 < var1) {
                int var10 = var1;
                var1 = var3;
                var3 = var10;
                var10 = var2;
                var2 = var4;
                var4 = var10;
                var10 = var6;
                var6 = var7;
                var7 = var10;
            }

            var8 = var3 - var1;
            var9 = var4 - var2;
            int var11 = 0;
            if (var8 != 0) {
                var11 = (var9 << 16) / var8;
            }

            int var12 = var1;
            int var13 = (var2 << 16) + var11 * (var12 - var1);
            int var14 = var12;
            int var15 = var13 + var11;
            int var16 = var3;
            int var17 = 0;
            if (var8 != 0) {
                var17 = (var7 - var6 << 16) / var8;
            }

            int[] sharedDecodeBuffer = AnimatedSprite.getSharedDecodeBuffer(null);
            var6 <<= 16;

            for (int var19 = var14; var19 < var16; var19++) {
                int var20 = var15 >> 16;
                int var21 = var15 & 65535;
                int var22;
                int var23 = ((var22 = 65535 - var21) >> 8) * var6 & 0xFF000000;
                sharedDecodeBuffer[0] = var23 | var5;
                var23 = (var21 >> 8) * var6 & 0xFF000000;
                sharedDecodeBuffer[1] = var23 | var5;
                int var24 = var20;
                int var25 = var19;
                int[] ints = sharedDecodeBuffer;
                drawRgb(g, ints, 0, 1, var25, var24, 1, 2, true, true, 0);
                var15 += var11;
                var6 += var17;
            }
        } else {
            if (var4 < var2) {
                int var27 = var1;
                var1 = var3;
                var3 = var27;
                var27 = var2;
                var2 = var4;
                var4 = var27;
                var27 = var6;
                var6 = var7;
                var7 = var27;
            }

            var8 = var3 - var1;
            var9 = var4 - var2;
            int var28 = 0;
            if (var9 != 0) {
                var28 = (var8 << 16) / var9;
            }

            int var29 = var2;
            int var30 = (var1 << 16) + var28 * (var29 - var2);
            int var31 = var29;
            int var32 = var30 + var28;
            int var33 = var4;
            int var34 = 0;
            if (var9 != 0) {
                var34 = (var7 - var6 << 16) / var9;
            }

            var6 <<= 16;
            int[] sharedDecodeBuffer2 = AnimatedSprite.sharedDecodeBuffer;

            for (int var36 = var31; var36 < var33; var36++) {
                int var37 = var32 >> 16;
                int var38 = var32 & 65535;
                int var39;
                int var40 = ((var39 = 65535 - var38) >> 8) * var6 & 0xFF000000;
                sharedDecodeBuffer2[0] = var40 | var5;
                var40 = (var38 >> 8) * var6 & 0xFF000000;
                sharedDecodeBuffer2[1] = var40 | var5;
                int var41 = var36;
                int var42 = var37;
                int[] ints2 = sharedDecodeBuffer2;
                drawRgb(g, ints2, 0, 2, var42, var41, 2, 1, true, true, 0);
                var32 += var28;
                var6 += var34;
            }
        }
    }
}
