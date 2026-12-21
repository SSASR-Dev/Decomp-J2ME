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
    private static Graphics u_graphics_b = null;
    static boolean u_z_h;
    static int u_i_a2;
    private static long u_j_a;
    static boolean hasJustResumed;
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_e2;
    static int u_i_f2;
    static GameEngine u_ok_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_c;
    private static int u_i_d;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i = -9999;
    private static int u_i_j;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
    static int intersectionX;
    static int intersectionY;
    private static int[] cosTable;
    private static int[] atanTable;
    static final int ANGLE_FULL_CIRCLE = 1 << DeviceConfig.angleShift;
    static final int ANGLE_90 = 90 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_180 = 180 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_270 = 270 * ANGLE_FULL_CIRCLE / 360;
    private static int ANGLE_360 = 360 * ANGLE_FULL_CIRCLE / 360;
    static final int FIXED_PI = 1686629713 >> 29 - DeviceConfig.fixedPointShift;
    static final int maybeAngleUnitsPerDegree = fixedDivide(1 << DeviceConfig.angleShift, 360);
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_l;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_m;
    static int u_i_aR;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static byte[] u_ab_c;
    private static int u_i_n;
    private static long u_j_d;
    private static long u_j_e;
    private static byte[] u_ab_d;
    private static int u_i_o;
    private static short[] u_as_b;
    private static long u_j_f;
    private static int u_i_p = 0;
    private static int u_i_q;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_e;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_r;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aS = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aT;
    static int u_i_aU;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_s = 0;
    private static int u_i_t = 0;

    abstract void um_f_299();

    public GameEngine(Object obj, Object obj2) {
        u_ok_a = this;
        u_i_a2 = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)obj;
        display = (Display)obj2;
        this.showOnDisplay();
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
        u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        u_j_c = System.currentTimeMillis();
        this.lastLoopTimeMs = u_j_c;
    }

    protected final void um_g_307() {
        if (u_i_a2 < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
            }

            long var0 = System.currentTimeMillis();
            if (random == null) {
                random = new Random(var0);
            } else {
                random.setSeed(var0);
            }

            u_i_a2 = 0;
            new Thread(this).start();
        }
    }

    protected void um_a_61() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_252();
        }
    }

    protected void um_b_217() {
        if (u_z_h) {
            long var0;
            u_j_a = var0 = System.currentTimeMillis();
            u_j_c = var0;
            this.lastLoopTimeMs = var0;
            u_z_h = false;
            this.showOnDisplay();
            hasJustResumed = true;
            if (DeviceConfig.repaintOnResume && !isFrameInProgress) {
                this.repaint();
            }

            um_h_315();
        }
    }

    public void hideNotify() {
        this.um_a_61();
    }

    public void showNotify() {
        this.um_b_217();
    }

    public void sizeChanged(int var0, int var1) {
        canvasWidth = var0;
        canvasHeight = var1;
    }

    private void showOnDisplay() {
        if (display != null && display.getCurrent() != this) {
            display.setCurrent(this);
        }

        this.setFullScreenMode(true);
    }

    public void run() {
        try {
            this.showOnDisplay();
            isFrameInProgress = false;

            while (u_i_a2 >= 0) {
                if (!u_z_h) {
                    this.repaint();
                    if (DeviceConfig.callServiceRepaints) {
                        this.serviceRepaints();
                    }

                    hasJustResumed = false;
                    long var0 = System.currentTimeMillis();
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                    if (DeviceConfig.sleepBetweenFrames) {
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
            }
        } catch (Exception e) {
            u_i_a2 = -1;
        }

        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            u_ab_f = null;
            u_ab_a = null;
        }

        u_aab_a = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        midlet.notifyDestroyed();
    }

    public void paint(Graphics g) {
        g = g;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_c = u_i_g;
                u_i_d = u_i_h;
                u_i_e = u_i_f;
                u_i_g = 0;
                u_i_h = 0;
            }

            if (u_i_j > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_j != Integer.MAX_VALUE) {
                    u_i_j = u_i_j - frameDeltaMs;
                }

                um_h_315();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_e2 = u_i_e2 + frameDeltaMs;
            }

            u_i_f2++;

            try {
                if (u_z_d && u_i_s != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = g;
                    graphics = g;
                }

                this.um_f_299();
            } catch (Exception e) {
                u_i_a2 = -1;
            }

            isFrameInProgress = false;
        }
    }

    protected void keyPressed(int var0) {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            byte var1 = translateKeyCode(var0);
            if (u_ab_a != null) {
                if (u_ab_a[var1] <= 0) {
                    if (u_ab_a[var1] < 0) {
                        u_ab_a[var1] = 0;
                    }

                    if (u_ab_a[var1] < 126) {
                        u_ab_a[var1]++;
                    }
                }
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
            u_i_g |= var2;
            u_i_f |= var2;
        }
    }

    protected void keyReleased(int var0) {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            byte var1 = translateKeyCode(var0);
            if (u_ab_a != null) {
                if (u_ab_a[var1] > 0) {
                    u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                }
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
            u_i_h |= var2;
            u_i_f &= ~var2;
        }
    }

    public static void mapKey(boolean var0, int var1, int var2) {
        Integer var3 = new Integer(var1);
        Hashtable table = u_hashtable_a;
        if ((Integer)u_hashtable_a.get(var3) != null) {
            table.remove(var3);
        }

        table.put(var3, new Integer(var2));
    }

    private static byte translateKeyCode(int var0) {
        Integer var1 = new Integer(var0);
        if (u_hashtable_a == null) {
            return 0;
        } else {
            Integer var2;
            if ((var2 = (Integer)u_hashtable_a.get(var1)) != null) {
                return var2.byteValue();
            } else {
                return (var2 = (Integer)u_hashtable_b.get(var1)) != null ? var2.byteValue() : 0;
            }
        }
    }

    public static void um_h_315() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
                for (int var0 = 0; var0 < 24; var0++) {
                    u_ab_f[var0] = 0;
                    u_ab_a[var0] = 0;
                }

                return;
            }
        } else {
            u_i_c = 0;
            u_i_d = 0;
            u_i_e = 0;
            u_i_f = 0;
            u_i_g = 0;
            u_i_h = 0;
        }
    }

    public static boolean isKeyHeld(int var0) {
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_e & 1 << var0) != 0;
    }

    public static int getJustPressedKey() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            int var0 = 24;

            while (--var0 >= 0) {
                if (u_ab_f[var0] == 1) {
                    return var0;
                }
            }

            return -1;
        } else {
            if (u_i_c == 0) {
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
                if ((u_i_c & 1 << var1) != 0) {
                    return var1;
                }
            }

            return -1;
        }
    }

    public static int getJustReleasedKey() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            int var0 = 24;

            while (--var0 >= 0) {
                if (u_ab_f[var0] < 0) {
                    return var0;
                }
            }

            return -1;
        } else {
            if (u_i_d == 0) {
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
                if ((u_i_d & 1 << var1) != 0) {
                    return var1;
                }
            }

            return -1;
        }
    }

    public static boolean isKeyJustPressed(int var0) {
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_c & 1 << var0) != 0;
    }

    public static boolean isKeyJustReleased(int var0) {
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_d & 1 << var0) != 0;
    }

    static void um_a_148(String text, int var1, int var2) {
        um_a_142(text);
        cosTable = (int[])um_a_65(0);
        um_a_65(1);
        closePackStream();
    }

    static final int fixedToInt(int var0) {
        return var0 + (FIXED_ONE >> 1) >> DeviceConfig.fixedPointShift;
    }

    private static boolean haveSameSign(long var0, long var1) {
        return (var0 ^ var1) >= 0L;
    }

    static int randomRange(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = random.nextInt()) < 0) {
                var2 = -var2;
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int cos(int var0) {
        if (var0 < 0) {
            var0 = -var0;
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
        return (var1 = cos(var0)) == 0 ? Integer.MAX_VALUE : (cos(ANGLE_90 - var0) << DeviceConfig.fixedPointShift) / var1;
    }

    private static int findAngleForTan(int var0, int var1, int var2) {
        for (int var3 = var0; var3 < var1; var3++) {
            if (tan(var3) <= var2 && var2 < tan(var3 + 1)) {
                return var3;
            }
        }

        if (var0 == ANGLE_90 || var1 == ANGLE_90) {
            return ANGLE_90;
        } else {
            return var0 != ANGLE_270 && var1 != ANGLE_270 ? 0 : ANGLE_270;
        }
    }

    private static int um_a_74(int var0, int var1) {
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
            return um_a_74(var0, var1);
        }

        if (atanTable == null) {
            atanTable = new int[FIXED_ONE + 1];

            for (int var2 = 0; var2 < FIXED_ONE + 1; var2++) {
                atanTable[var2] = um_a_74(FIXED_ONE, var2);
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
                var1 = -var1;
                if (var0 >= var1) {
                    int var5 = var1 * FIXED_ONE / var0;
                    return ANGLE_360 - atanTable[var5];
                } else {
                    int var6 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 + atanTable[var6];
                }
            }
        } else {
            var0 = -var0;
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var7 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 - atanTable[var7];
                } else {
                    int var8 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 + atanTable[var8];
                }
            } else {
                var1 = -var1;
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
        if (var8 < 0L) {
            var2 = var2;
            var10 = var0;
        } else {
            var10 = var2;
            var2 = var0;
        }

        if (var9 > 0L) {
            if (var10 < var6 || var4 < var2) {
                return 0;
            }
        } else if (var10 < var4 || var6 < var2) {
            return 0;
        }

        long var11 = var3 - var1;
        long var12 = var5 - var7;
        if (var11 < 0L) {
            var2 = var3;
            var3 = var1;
        } else {
            var3 = var3;
            var2 = var1;
        }

        if (var12 > 0L) {
            if (var3 < var7 || var5 < var2) {
                return 0;
            }
        } else if (var3 < var5 || var7 < var2) {
            return 0;
        }

        long var13 = var0 - var4;
        long var14 = var1 - var5;
        long var15 = var12 * var13 - var9 * var14;
        long var16;
        if ((var16 = var11 * var9 - var8 * var12) > 0L) {
            if (var15 < 0L || var15 > var16) {
                return 0;
            }
        } else if (var15 > 0L || var15 < var16) {
            return 0;
        }

        long var17 = var8 * var14 - var11 * var13;
        if (var16 > 0L) {
            if (var17 < 0L || var17 > var16) {
                return 0;
            }
        } else if (var17 > 0L || var17 < var16) {
            return 0;
        }

        if (var16 == 0L) {
            return -1;
        }

        long var18;
        long var19 = haveSameSign(var18 = var15 * var8, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionX = (int)(var0 + (var18 + var19) / var16);
        var19 = haveSameSign(var18 = var15 * var11, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionY = (int)(var1 + (var18 + var19) / var16);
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
        var6 = var4 + var6;
        var7 = var5 + var7;
        if (var0 - var2 == 0) {
            if (var2 < var4 || var2 > var6) {
                return 0;
            }

            var0 = var2;
            var1 = var5;
            var2 = var2;
            var3 = var7;
        } else {
            int var8;
            if ((var8 = fixedDivide(var1 - var3, var0 - var2)) == 0) {
                if (var3 < var5 || var3 > var7) {
                    return 0;
                }

                var0 = var4;
                var1 = var3;
                var2 = var6;
                var3 = var3;
            } else {
                int var9 = -fixedMultiply(var8, var2) + var3;
                var0 = var4;
                if ((var1 = fixedMultiply(var8, var4) + var9) < var5 || var1 > var7) {
                    var1 = var1 < var5 ? var5 : var7;
                    if ((var0 = fixedDivide(var9 - var1, -var8)) < var4 || var0 > var6) {
                        return 0;
                    }
                }

                var2 = var6;
                if ((var3 = fixedMultiply(var8, var2) + var9) < var5 || var3 > var7) {
                    var3 = var3 < var5 ? var5 : var7;
                    if ((var2 = fixedDivide(var9 - var3, -var8)) < var4 || var2 > var6) {
                        return 0;
                    }
                }
            }
        }

        u_aai_a[0][0] = var0;
        u_aai_a[0][1] = var1;
        u_aai_a[1][0] = var2;
        u_aai_a[1][1] = var3;
        return var0 == var2 && var1 == var3 ? 2 : 4;
    }

    static void um_a_142(String text) {
        if (u_str_b == null || text.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = text;
            u_inputStream_a = getResourceStream(text);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];

            for (int var1 = 0; var1 < u_s_b; var1++) {
                u_as_a[var1] = (short)readShortLE();
            }

            u_i_m = 0;
            readPartOffsets();
        }
    }

    private static InputStream getResourceStream(String text) {
        text = text;
        return "".getClass().getResourceAsStream(text);
    }

    private static void readPartOffsets() {
        int var0;
        if (u_i_m == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_m];
        } else {
            var0 = u_as_a[u_i_m + 1] - u_as_a[u_i_m];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception e) {
            }

            u_inputStream_a = null;
        }

        u_i_l = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_382(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_m != var1) {
            u_i_m = var1;
            closePackStream();
            if (u_i_m == 0) {
                String text = u_str_b;
                u_str_b = null;
                um_a_142(text);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_m == 0) {
                String text2 = u_str_b;
                u_str_b = null;
                um_a_142(text2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
            }
        }

        var0 -= u_as_a[u_i_m];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_l != var1) {
            if (u_i_l > var1) {
                closePackStream();
                if (u_i_m == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                }
            } else {
                var1 -= u_i_l;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aR = readByte() & 0xFF;
            if (DeviceConfig.hasLzmaCompressedResources && u_i_aR >= 127) {
                u_i_aR -= 127;
                u_z_c = true;
            }

            var0--;
        }

        return var0;
    }

    static byte[] um_a_71(int var0) {
        var0 = um_w_382(var0);
        byte[] bytes = null;
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            try {
                int var2 = var0;
                InputStream u_inputStream_a2 = u_inputStream_a;
                if (DeviceConfig.hasLzmaCompressedResources) {
                    byte[] bytes2 = new byte[13];
                    byte[] bytes3 = new byte[var2 - 13];
                    readFullyCounted(u_inputStream_a2, bytes2, 0, 13);
                    readFullyCounted(u_inputStream_a2, bytes3, 0, var2 - 13);
                    int[] ints = new int[5];

                    for (int var7 = 0; var7 < 5; var7++) {
                        ints[var7] = bytes2[var7] & 255;
                    }

                    var2 = 0;

                    for (int var8 = 0; var8 < 4; var8++) {
                        var2 += (bytes2[var8 + 5] & 255) << (var8 << 3);
                    }

                    int var9;
                    int var10 = (var9 = ints[0]) / 45;
                    int var11;
                    int var12 = (var11 = var9 % 45) / 9;
                    int var13 = var11 % 9;
                    var9 = 1846 + (768 << var13 + var12);
                    u_ab_d = new byte[var2];
                    u_as_b = new short[var9];
                    int var14 = var9 << 1;
                    int var15 = var2;
                    byte[] bytes4 = bytes3;
                    int var17 = var10;
                    int var18 = var12;
                    var2 = var13;
                    int var19 = var14;
                    int length = bytes4.length;
                    int var21 = 1846 + (768 << var2 + var18);
                    short[] shorts = u_as_b;
                    int var23 = 0;
                    boolean var24 = false;
                    int var25 = 0;
                    int var26 = 1;
                    int var27 = 1;
                    int var28 = 1;
                    int var29 = 1;
                    int var30 = 0;
                    int var31 = (1 << var17) - 1;
                    int var32 = (1 << var18) - 1;
                    if (var19 >= var21 << 1) {
                        for (int var33 = 0; var33 < var21; var33++) {
                            shorts[var33] = 1024;
                        }

                        int var34 = length;
                        u_ab_c = bytes4;
                        u_i_n = var34;
                        u_i_o = 0;
                        u_j_e = 0L;
                        u_j_d = 4294967295L;

                        for (int var35 = 0; var35 < 5; var35++) {
                            u_j_e = u_j_e << 8 | um_a_60();
                        }

                        while (var30 < var15) {
                            int var36 = var30 & var31;
                            if (lzmaDecodeBit(0 + (var23 << 4) + var36) == 0) {
                                var9 = 1846 + 768 * (((var30 & var32) << var2) + ((var25 & 0xFF) >> 8 - var2));
                                if (var23 < 4) {
                                    var23 = 0;
                                } else if (var23 < 10) {
                                    var23 -= 3;
                                } else {
                                    var23 -= 6;
                                }

                                if (var24) {
                                    byte var37 = u_ab_d[var30 - var26];
                                    byte var38 = var37;
                                    var9 = var9;
                                    int var39 = 1;

                                    do {
                                        int var40 = var38 >> 7 & 1;
                                        var38 = (byte)(var38 << 1);
                                        int var41 = lzmaDecodeBit(var9 + (var40 + 1 << 8) + var39);
                                        var39 = var39 << 1 | var41;
                                        if (var40 != var41) {
                                            while (var39 < 256) {
                                                var39 = var39 << 1 | lzmaDecodeBit(var9 + var39);
                                            }
                                            break;
                                        }
                                    } while (var39 < 256);

                                    var25 = var39 & 0xFF;
                                    var24 = false;
                                } else {
                                    var9 = var9;
                                    var34 = 1;

                                    while ((var34 = var34 << 1 | lzmaDecodeBit(var9 + var34)) < 256) {
                                    }

                                    var25 = var34 & 0xFF;
                                }

                                u_ab_d[var30++] = (byte)var25;
                            } else {
                                var24 = true;
                                int var42;
                                if (lzmaDecodeBit(var23 + 192) == 1) {
                                    if (lzmaDecodeBit(var23 + 204) == 0) {
                                        if (lzmaDecodeBit(240 + (var23 << 4) + var36) == 0) {
                                            var23 = (byte)(var23 < 7 ? 9 : 11);
                                            var25 = u_ab_d[var30 - var26] & 255;
                                            u_ab_d[var30++] = (byte)var25;
                                            continue;
                                        }
                                    } else {
                                        if (lzmaDecodeBit(var23 + 216) == 0) {
                                            var9 = var27;
                                        } else {
                                            if (lzmaDecodeBit(var23 + 228) == 0) {
                                                var9 = var28;
                                            } else {
                                                var9 = var29;
                                                var29 = var28;
                                            }

                                            var28 = var27;
                                        }

                                        var27 = var26;
                                        var26 = var9;
                                    }

                                    var42 = lzmaDecodeLength(1332, var36);
                                    var23 = (byte)(var23 < 7 ? 8 : 11);
                                } else {
                                    var29 = var28;
                                    var28 = var27;
                                    var27 = var26;
                                    var23 = (byte)(var23 < 7 ? 7 : 10);
                                    var42 = lzmaDecodeLength(818, var36);
                                    if ((var9 = lzmaDecodeBitTree(432 + ((var42 < 4 ? var42 : 3) << 6), 6)) < 4) {
                                        var26 = var9;
                                    } else {
                                        length = (var9 >> 1) - 1;
                                        var26 = (2 | var9 & 1) << length;
                                        if (var9 < 14) {
                                            var26 += lzmaDecodeReverseBitTree(var26 + 688 - var9 - 1, length);
                                        } else {
                                            var9 = length - 4;
                                            long var43 = u_j_d;
                                            long var44 = u_j_e;
                                            int var45 = 0;

                                            for (int var46 = var9; var46 > 0; var46--) {
                                                var43 >>= 1;
                                                var45 <<= 1;
                                                if (var44 >= var43) {
                                                    var44 -= var43;
                                                    var45 |= 1;
                                                }

                                                if (var43 < 16777216L) {
                                                    var43 <<= 8;
                                                    var44 = var44 << 8 | um_a_60();
                                                }
                                            }

                                            u_j_d = var43;
                                            u_j_e = var44;
                                            int var47;
                                            var26 = (var47 = var26 + (var45 << 4)) + lzmaDecodeReverseBitTree(802, 4);
                                        }
                                    }

                                    var26++;
                                }

                                int var48 = var42 + 2;

                                while (true) {
                                    var25 = u_ab_d[var30 - var26] & 255;
                                    u_ab_d[var30++] = (byte)var25;
                                    if (--var48 <= 0 || var30 >= var15) {
                                        break;
                                    }
                                }
                            }
                        }
                    }

                    u_as_b = null;
                    u_ab_c = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                u_i_l += var0;
                bytes = u_ab_d;
                u_ab_d = null;
            } catch (Exception e) {
            }
        } else {
            readFully(bytes = new byte[var0], 0, bytes.length);
        }

        return bytes;
    }

    static void skipPackBytes(int var0) {
        if (var0 != 0) {
            if (DeviceConfig.readSkipBufferSize == 0) {
                u_i_l += var0;

                try {
                    while (var0 > 0) {
                        var0 = (int)(var0 - u_inputStream_a.skip(var0));
                    }
                } catch (Exception e) {
                }
            } else {
                if (u_ab_b == null) {
                    u_ab_b = new byte[DeviceConfig.readSkipBufferSize];
                }

                while (var0 > DeviceConfig.readSkipBufferSize) {
                    readFully(u_ab_b, 0, DeviceConfig.readSkipBufferSize);
                    var0 -= DeviceConfig.readSkipBufferSize;
                }

                if (var0 > 0) {
                    readFully(u_ab_b, 0, var0);
                }
            }
        }
    }

    static int readByte() {
        int var0 = 0;

        try {
            var0 = u_inputStream_a.read();
        } catch (Exception e) {
        }

        u_i_l++;
        return var0;
    }

    static int readShortLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8;
    }

    static int readIntLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8 | (readByte() & 0xFF) << 16 | (readByte() & 0xFF) << 24;
    }

    private static int readFully(byte[] bytes, int var1, int var2) {
        var1 = 0;
        int var3 = var2;

        try {
            while (var3 > 0) {
                int var4 = u_inputStream_a.read(bytes, var1, var3);
                var3 -= var4;
                var1 += var4;
            }
        } catch (Exception e) {
        }

        u_i_l += var2;
        return var2;
    }

    static Object um_a_65(int var0) {
        um_w_382(var0);
        u_i_p = 0;
        Object obj;
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            byte[] bytes = um_a_71(var0);
            obj = readTypedArray(new ByteArrayInputStream(bytes));
        } else {
            obj = readTypedArray(u_inputStream_a);
            u_i_l = u_i_l + u_i_p;
        }

        return obj;
    }

    static void loadMimeTypeTable(String text) {
        if (u_aab_a == null) {
            InputStream u_inputStream_a2 = u_inputStream_a;
            u_inputStream_a = getResourceStream(text);
            int var2;
            u_aab_a = new byte[var2 = readByte()][];

            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = readByte();
                u_aab_a[var3] = new byte[var4];
                readFully(u_aab_a[var3], 0, var4);
            }

            try {
                u_inputStream_a.close();
            } catch (Exception e) {
            }

            u_inputStream_a = u_inputStream_a2;
        }
    }

    static String getMimeType(int var0) {
        if (var0 >= u_aab_a.length) {
            return "";
        }

        try {
            return new String(u_aab_a[var0], "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }

    private static int um_a_60() {
        return u_i_o == u_i_n ? 255 : u_ab_c[u_i_o++] & 0xFF;
    }

    private static int lzmaDecodeBit(int var0) {
        long var1 = (u_j_d >> 11) * u_as_b[var0];
        if (u_j_e < var1) {
            u_j_d = var1;
            u_as_b[var0] = (short)(u_as_b[var0] + (2048 - u_as_b[var0] >> 5));
            if (u_j_d < 16777216L) {
                u_j_e = u_j_e << 8 | um_a_60();
                u_j_d <<= 8;
            }

            return 0;
        } else {
            u_j_d -= var1;
            u_j_e -= var1;
            u_as_b[var0] = (short)(u_as_b[var0] - (u_as_b[var0] >> 5));
            if (u_j_d < 16777216L) {
                u_j_e = u_j_e << 8 | um_a_60();
                u_j_d <<= 8;
            }

            return 1;
        }
    }

    private static int lzmaDecodeBitTree(int var0, int var1) {
        int var2 = 1;

        for (int var3 = var1; var3 > 0; var3--) {
            var2 = (var2 << 1) + lzmaDecodeBit(var0 + var2);
        }

        return var2 - (1 << var1);
    }

    private static int lzmaDecodeLength(int var0, int var1) {
        if (lzmaDecodeBit(var0) == 0) {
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

    static final int um_a_157(Graphics g) {
        return g.getClipX();
    }

    static final int um_b_245(Graphics g) {
        return g.getClipY();
    }

    static final int um_c_268(Graphics g) {
        return g.getClipWidth();
    }

    static final int um_d_287(Graphics g) {
        return g.getClipHeight();
    }

    static final void um_a_160(Graphics g, int var1, int var2, int var3, int var4) {
        g.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_247(Graphics g, int var1, int var2, int var3, int var4) {
        g.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_159(Graphics g) {
        return g != null;
    }

    static final void um_c_264(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_270(Graphics g, int var1, int var2, int var3, int var4) {
        g.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_284(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_86(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_149(String text, int var1, int var2, int var3) {
        var1 = 20;
        if ((20 & 2) != 0) {
            int var4;
            var1 = (var4 = var1 & -3) | 64;
        }

        var3 = var1;

        try {
            graphics.drawString(text, 0, 0, var3);
        } catch (Exception e) {
        }
    }

    static final void um_a_167(Graphics g, Image image, int var2, int var3, int var4) {
        try {
            g.drawImage(image, var2, var3, 20);
        } catch (Exception e) {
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

            if (var4 + 0 >= image.getHeight()) {
                var4 += image.getHeight() - (var4 + 0);
            }

            if (var4 <= 0 || var3 <= 0) {
                return;
            }
        }

        try {
            graphics.drawRegion(image, var1, 0, var3, var4, var5, var6, var7, 20);
        } catch (Exception e) {
        }
    }

    static final Image createRgbImage(int[] ints, int var1, int var2, boolean var3) {
        Image image;
        if (DeviceConfig.forceAlphaInRgbImages) {
            image = Image.createRGBImage(ints, var1, var2, true);
        } else {
            image = Image.createRGBImage(ints, var1, var2, var3);
        }

        return image;
    }

    static final void um_a_169(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] ints2 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            ints = AnimatedSprite.um_a_202(ints, var6, var7, var10);
        }

        boolean var11;
        label63: {
            if (DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                ints = ints;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                ints2 = ints;
                var2 = canvasHeight;
                int canvasWidth2 = canvasWidth;
                g = g;
                var5 += var6 * var4;
                if (g != u_graphics_b && !DeviceConfig.clipRgbDrawToGraphicsClip) {
                    break label63;
                }

                if (var7 < canvasWidth2 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                        Graphics graphics2 = graphics;
                        var6 = graphics.getClipX();
                        graphics2 = graphics;
                        int clipY = graphics.getClipY();
                        graphics2 = graphics;
                        int clipWidth = graphics.getClipWidth();
                        graphics2 = graphics;
                        int clipHeight = graphics.getClipHeight();
                        if (var6 >= canvasWidth2 || var6 + clipWidth <= 0 || clipY >= var2 || clipY + clipHeight <= 0) {
                            return;
                        }
                    }

                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= canvasWidth2) {
                        var9 = canvasWidth2 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label63;
                }
            } else {
                g.drawRGB(ints, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        g.drawRGB(ints2, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_257(int var0) {
        try {
            if (u_j_f < u_j_a) {
                display.vibrate(100);
                u_j_f = u_j_a + 200L;
            }
        } catch (Exception e) {
        }
    }

    public static final void um_b_249(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, var2, var3, var4, var5, var6, var7);
    }

    static void um_a_139(Object obj, int var1, Object obj2, int var3, int var4) {
        System.arraycopy(obj, 0, obj2, 0, var4);
    }

    private static Object readTypedArray(InputStream in) {
        Object obj = null;

        try {
            int var2;
            int var3 = (var2 = readByteCounted(in)) >> 4;
            int var4 = var2 & 7;
            if ((var2 & 8) != 0) {
                var2 = readShortLECounted(in);
            } else {
                var2 = readByteCounted(in);
            }

            switch (var4) {
                case 0:
                    byte[] bytes = new byte[var2];

                    for (int var6 = 0; var6 < var2; var6++) {
                        bytes[var6] = (byte)readByteCounted(in);
                    }

                    obj = bytes;
                    break;
                case 1:
                    short[] shorts = new short[var2];
                    if (var3 == 0) {
                        for (int var8 = 0; var8 < var2; var8++) {
                            shorts[var8] = (byte)readByteCounted(in);
                        }
                    } else {
                        for (int var9 = 0; var9 < var2; var9++) {
                            shorts[var9] = (short)readShortLECounted(in);
                        }
                    }

                    obj = shorts;
                    break;
                case 2:
                    int[] ints = new int[var2];
                    if (var3 == 0) {
                        for (int var11 = 0; var11 < var2; var11++) {
                            ints[var11] = (byte)readByteCounted(in);
                        }
                    } else if (var3 == 1) {
                        for (int var12 = 0; var12 < var2; var12++) {
                            ints[var12] = (short)readShortLECounted(in);
                        }
                    } else {
                        for (int var13 = 0; var13 < var2; var13++) {
                            ints[var13] = readIntLECounted(in);
                        }
                    }

                    obj = ints;
                    break;
                default:
                    Object[] var14;
                    switch (var4 = var4 & 3) {
                        case 0:
                            if (var3 == 2) {
                                var14 = (Object[])(new byte[var2][]);
                            } else {
                                var14 = (Object[])(new byte[var2][][]);
                            }
                            break;
                        case 1:
                            if (var3 == 2) {
                                var14 = (Object[])(new short[var2][]);
                            } else {
                                var14 = (Object[])(new short[var2][][]);
                            }
                            break;
                        default:
                            if (var3 == 2) {
                                var14 = (Object[])(new int[var2][]);
                            } else {
                                var14 = (Object[])(new int[var2][][]);
                            }
                    }

                    for (int var15 = 0; var15 < var2; var15++) {
                        var14[var15] = readTypedArray(in);
                    }

                    obj = var14;
            }
        } catch (Exception e) {
        }

        return obj;
    }

    private static int readByteCounted(InputStream in) throws Exception {
        int var1;
        if ((var1 = in.read()) >= 0) {
            u_i_p++;
        }

        return var1;
    }

    private static int readShortLECounted(InputStream in) throws Exception {
        return readByteCounted(in) & 0xFF | (readByteCounted(in) & 0xFF) << 8;
    }

    private static int readIntLECounted(InputStream in) throws Exception {
        return readByteCounted(in) & 0xFF | (readByteCounted(in) & 0xFF) << 8 | (readByteCounted(in) & 0xFF) << 16 | (readByteCounted(in) & 0xFF) << 24;
    }

    private static int readFullyCounted(InputStream in, byte[] bytes, int var2, int var3) {
        var2 = 0;
        int var4 = var3;

        try {
            while (var4 > 0) {
                int var5 = in.read(bytes, var2, var4);
                var4 -= var5;
                var2 += var5;
            }
        } catch (Exception e) {
        }

        u_i_p += var3;
        return var3;
    }

    private static int um_d_286(InputStream in) {
        try {
            u_ai_d = new int[(u_i_q = readIntLECounted(in)) + 1];

            for (int var1 = 1; var1 < u_i_q + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(in);
            }

            u_ab_e = new byte[u_ai_d[u_i_q]];
            readFullyCounted(in, u_ab_e, 0, u_ab_e.length);
        } catch (Exception e) {
        }

        return u_ab_e.length + (u_i_q + 1 << 2);
    }

    static void um_a_145(String text, int var1) {
        um_j_330();
        um_a_142(text);
        um_w_382(var1);
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            byte[] bytes = um_a_71(var1);
            um_d_286(new ByteArrayInputStream(bytes));
        } else {
            um_d_286(u_inputStream_a);
        }

        closePackStream();
    }

    private static String decodeUtf8(byte[] bytes, int var1, int var2) {
        char[] chars = new char[var2];
        int var4 = 0;
        int var5 = var1;
        var1 += var2;

        while (var5 < var1) {
            if ((bytes[var5] & 128) == 0) {
                chars[var4++] = (char)bytes[var5++];
            } else if ((bytes[var5] & 224) != 224 || var5 + 2 >= var1 || (bytes[var5 + 1] & 192) != 128 || (bytes[var5 + 2] & 192) != 128) {
                if ((bytes[var5] & 192) != 192 || var5 + 1 >= var1 || (bytes[var5 + 1] & 192) != 128) {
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

    static String um_b_220(int var0) {
        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_e, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_e, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_e, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception e) {
            return null;
        }
    }

    static void um_j_330() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_q; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_e = null;
        u_i_q = 0;
    }

    private static void closeRecordStore() {
        if (u_recordStore_a != null) {
            try {
                u_recordStore_a.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            u_recordStore_a = null;
        }
    }

    private static void um_c_267(String text) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(text, true);
    }

    static byte[] loadRms(String text) throws Exception {
        if (DeviceConfig.recordChunkSize <= 0) {
            return readRmsSingleRecord(text);
        }

        boolean var1 = false;
        int var2 = 0;
        int var3 = 0;

        try {
            for (; !var1; closeRecordStore()) {
                um_c_267(text + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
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
        var3 = 0;

        for (int var6 = 0; var6 < var2; var6++) {
            byte[] bytes2;
            System.arraycopy(bytes2 = loadRms(text + var6), 0, bytes, var3, bytes2.length);
            var3 += bytes2.length;
        }

        return bytes;
    }

    private static byte[] readRmsSingleRecord(String text) throws Exception {
        byte[] bytes = null;

        try {
            um_c_267(text);
            if (u_recordStore_a.getNumRecords() > 0) {
                bytes = u_recordStore_a.getRecord(1);
            }
        } catch (RecordStoreException var2) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var2);
            bytes = null;
        }

        closeRecordStore();
        return bytes;
    }

    static void saveRms(String text, byte[] bytes) throws Exception {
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

    private static void writeRmsRecord(String text, byte[] bytes, int var2, int var3) throws Exception {
        try {
            um_c_267(text);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, bytes, var2, var3);
            } else {
                u_recordStore_a.addRecord(bytes, var2, var3);
            }
        } catch (RecordStoreException var4) {
        }

        closeRecordStore();
    }

    public static void um_d_277(int var0) {
        if (var0 != u_i_r || u_ai_e == null) {
            u_i_r = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
            }

            int var1 = DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize;

            while (var1 > 0) {
                u_ai_e[--var1] = var0;
            }
        }
    }

    public static void fillRectTranslucent(Graphics g, int var1, int var2, int var3, int var4) {
        int clipX = g.getClipX();
        int clipY = g.getClipY();
        int clipWidth = g.getClipWidth();
        int clipHeight = g.getClipHeight();
        int var9 = var1 > clipX ? var1 : clipX;
        int var10 = var2 > clipY ? var2 : clipY;
        var3 = (var1 + var3 < clipX + clipWidth ? var1 + var3 : clipX + clipWidth) - var9;
        var4 = (var2 + var4 < clipY + clipHeight ? var2 + var4 : clipY + clipHeight) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_247(g, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] ints = u_ai_e;
                um_a_169(g, ints, 0, var3, var4, var13, var12, var11, true, true, 0);
            } else {
                var3 += var9;
                var4 += var10;

                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int translucentFillTileSize = DeviceConfig.translucentFillTileSize;
                        int translucentFillTileSize2 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int translucentFillTileSize3 = DeviceConfig.translucentFillTileSize;
                        int[] ints2 = u_ai_e;
                        um_a_169(g, ints2, 0, translucentFillTileSize3, var20, var19, translucentFillTileSize2, translucentFillTileSize, true, true, 0);
                    }
                }
            }

            um_b_247(g, clipX, clipY, clipWidth, clipHeight);
        }
    }

    static final int[] applyImageEffectsToImage(Graphics g, Image image, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        int[] ints = AnimatedSprite.um_a_198(null);
        um_b_249(image, ints, 0, var4, 0, 0, var4, var5);
        return um_a_170(g, ints, var2, var3, var4, var5, var6, var7, var8);
    }

    static final int[] um_a_170(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aT = var4;
        u_i_aU = var5;
        if ((u_i_aS & 3456) != 0) {
            if ((var6 & 4) != 0) {
                u_i_aT = var5;
                u_i_aU = var4;
                var4 = u_i_aT;
                var5 = u_i_aU;
            }

            ints = AnimatedSprite.um_a_202(ints, var4, var5, var6);
        }

        AnimatedSprite.um_a_201(ints, var4, var5);
        return null;
    }

    public static void um_a_87(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = var0 + var2 - 1;
        int var11 = var1 + 14 - 1;
        var2 = 156 << 16;
        var3 = 185 << 16;
        var4 = 242 << 16;
        var9 = var11 - var1;
        var7 = (-115 << 16) / var9;
        var8 = (-85 << 16) / var9;
        var9 = (-67 << 16) / var9;

        for (int var12 = var1; var12 <= var11; var12++) {
            int var13 = var2 >> 16;
            int var14 = var3 >> 16;
            int var15 = var4 >> 16;
            int var16 = var14;
            int var17 = var13;
            graphics.setColor(0xFF000000 | var17 << 16 | var16 << 8 | var15);
            um_c_264(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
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

        int[] ints = AnimatedSprite.um_a_198(null);
        int var11 = var8 < ints.length / var7 ? var8 : ints.length / var7;
        int var12 = var4 >>> 24;
        int var13 = var4 >> 16 & 0xFF;
        int var14 = var4 >> 8 & 0xFF;
        int var15 = var4 & 0xFF;
        int var16 = var5 >>> 24;
        int var17 = var5 >> 16 & 0xFF;
        int var18 = var5 >> 8 & 0xFF;
        var5 &= 255;
        var7--;
        int var19 = (var16 - var12 << 16) / var7;
        var17 = (var17 - var13 << 16) / var7;
        int var20 = (var18 - var14 << 16) / var7;
        int var21 = (var5 - var15 << 16) / var7;
        var7++;
        var12 <<= 16;
        var13 <<= 16;
        var14 <<= 16;
        var15 <<= 16;
        if (var6 != 4 && var6 != 8) {
            var18 = 1;
            var5 = 0;
        } else {
            var18 = var2;
            var5 = -(var2 * var11) + 1;
        }

        var16 = 0;

        for (int var22 = 0; var22 < var7; var22++) {
            for (int var23 = var11; --var23 >= 0; var16 += var18) {
                ints[var16] = var4;
            }

            var12 += var19;
            var13 += var17;
            var14 += var20;
            var15 += var21;
            var4 = var12 << 8 & 0xFF000000 | var13 & 0xFF0000 | var14 >> 8 & 0xFF00 | var15 >> 16 & 0xFF;
            var16 += var5;
        }

        if (var6 != 4 && var6 != 8) {
            if (var6 == 16 || var6 == 32) {
                while (var8 > 0) {
                    var7 = var11 < var8 ? var11 : var8;
                    var6 = var0;
                    var5 = var11;
                    int[] ints2 = ints;
                    Graphics graphics2 = graphics;
                    um_a_169(graphics, ints2, 0, var5, var6, var1, var7, var3, true, true, 0);
                    var0 += var11;
                    var8 -= var11;
                }
            }
        } else {
            while (var8 > 0) {
                var7 = var11 < var8 ? var11 : var8;
                var6 = var1;
                var5 = var2;
                int[] ints3 = ints;
                Graphics graphics3 = graphics;
                um_a_169(graphics, ints3, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
}
