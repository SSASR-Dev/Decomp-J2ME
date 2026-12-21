import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8
//#else
import javax.microedition.media.control.VolumeControl;
//#endif

final class SoundManager implements Runnable {
//#if DEV_S40V3A
    private int u_i_a;
    private int u_i_b;
    private int u_i_c;
    AnimatedSprite u_oh_a;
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_os_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_S40V51MB || DEV_S40V5600KB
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_ot_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_S40V6C300
    private int u_i_a;
    private int u_i_b;
    private int u_i_c;
    AnimatedSprite u_oi_a;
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_ot_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_KU990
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
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_X1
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
//#elif DEV_KE970 || DEV_KURARA || DEV_P100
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
    private static SoundManager u_ou_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_KM900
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_ov_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_KS360
    private int u_i_a;
    private int u_i_b;
    private int u_i_c;
    AnimatedSprite u_oj_a;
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static int[] u_ai_j;
//#elif DEV_V8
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static SoundManager u_os_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_SGHI900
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
    private static SoundManager u_ov_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#elif DEV_C702 || DEV_F480 || DEV_S8000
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
    private static int[] u_ai_b;
    private static int[] u_ai_c;
    private static int[] u_ai_d;
    private static int[] u_ai_e;
    private static int[] u_ai_f;
    private static Thread u_thread_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static int[] u_ai_j;
//#elif DEV_Z140V || DEV_ZV10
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
    private static SoundManager u_oz_a;
    private static int[] u_ai_g;
    private static int[] u_ai_h;
    private static int[] u_ai_i;
    private static boolean u_z_d;
    private static int[] u_ai_j;
//#else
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
//#endif

    SoundManager() {
        this.reset();
    }

    SoundManager(AnimatedSprite var0, int var1, int var2) {
        this.reset();
//#if DEV_S40V3A
        this.u_i_a = var1;
        this.u_i_b = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.u_oh_a = var0;
        var3.um_a_79(-1, -1);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_78(-1, -1);
//#elif DEV_S40V6C300
        this.u_i_a = var1;
        this.u_i_b = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.u_oi_a = var0;
        var3.um_a_79(-1, -1);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_76(-1, -1);
//#elif DEV_KS360
        this.u_i_a = var1;
        this.u_i_b = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.u_oj_a = var0;
        var3.um_a_75(-1, -1);
//#elif DEV_V8
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_75(-1, -1);
//#elif DEV_C702 || DEV_SGHI900
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_77(-1, -1);
//#elif DEV_Z140V || DEV_ZV10
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_79(-1, -1);
//#elif DEV_X1
        this.x = var1;
        this.y = var2;
        var0 = var0;
        SoundManager var3 = this;
        this.sprite = var0;
        var3.um_a_82(-1, -1);
//#else
        this.x = var1;
        this.y = var2;
        this.setSprite(var0);
//#endif
    }

    private void reset() {
//#if DEV_S40V3A
        this.u_i_a = 0;
        this.u_i_b = 0;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.u_oh_a = null;
        this.u_i_c = 0;
        this.u_i_f = 0;
        this.u_i_g = 1;
        this.u_z_a = true;
    }
//#elif DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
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
//#elif DEV_S40V6C300
        this.u_i_a = 0;
        this.u_i_b = 0;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.u_oi_a = null;
        this.u_i_c = 0;
        this.u_i_f = 0;
        this.u_i_g = 1;
        this.u_z_a = true;
    }
//#elif DEV_KU990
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
//#elif DEV_KS360
        this.u_i_a = 0;
        this.u_i_b = 0;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.u_oj_a = null;
        this.u_i_c = 0;
        this.u_i_f = 0;
        this.u_i_g = 1;
        this.u_z_a = true;
    }
//#else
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
//#endif

//#if DEV_S40V3A
    final void um_a_79(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.u_oh_a.um_a_68(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    final void um_a_78(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_67(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_S40V6C300
    final void um_a_79(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.u_oi_a.um_a_68(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_KU990
        if (DeviceConfig.hasConstantAlphaEffect) {
            this.k_i_g = -1;
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    final void um_a_76(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_65(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_KS360
    final void um_a_75(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.u_oj_a.um_a_64(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_V8
    final void um_a_75(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_64(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_C702 || DEV_SGHI900
    final void um_a_77(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_66(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_Z140V || DEV_ZV10
    final void um_a_79(int var0, int var1) {
        if (this.u_z_a || var0 != this.u_i_d) {
            this.u_i_d = var0;
            int var2 = 0;
            SoundManager var3 = this;
            if (this.u_i_d < 0) {
                byte var4 = -1;
            } else {
                SoundManager var5 = var3;
                int var6 = var3.u_i_d >= 0 ? var5.sprite.um_a_68(var5.u_i_d) : -1;

                while (var2 > var6) {
                    var2 -= var6;
                }

                var3.u_i_e = var2;
                var3.u_i_f = 0;
            }

            this.u_i_g = var1 - 1;
            this.u_z_a = false;
//#elif DEV_X1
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
//#else
        if (DeviceConfig.hasConstantAlphaEffect) {
            this.constantAlphaEffectParam = -1;
//#endif
        }
    }

//#if DEV_S40V3A
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.u_oh_a.um_a_78(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_77(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_S40V6C300
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.u_oi_a.um_a_78(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_75(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_KS360
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.u_oj_a.um_a_74(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_V8
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_74(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_C702 || DEV_SGHI900
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_76(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_Z140V || DEV_ZV10
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_78(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#elif DEV_X1
    private int getFrameDurationMs() {
        return this.u_i_d >= 0 ? this.sprite.um_a_81(this.u_i_d, this.u_i_e) * u_i_h : 0;
//#else
    private void setSprite(AnimatedSprite var0) {
        this.sprite = var0;
        this.setAnimation(-1, -1);
//#endif
    }

//#if CFG_skipNotifyDestroyedOnExit
    final boolean isAnimationFinished() {
        if (this.u_i_d < 0) {
            return true;
        } else {
            return this.u_i_g < 0 ? false : this.u_z_a;
//#elif DEV_KU990
    final void setAnimation(int var0, int var1) {
        if (this.k_z_a || var0 != this.k_i_d) {
            this.k_i_d = var0;
            this.setFrame(0);
            this.k_i_k = var1 - 1;
            this.k_z_a = false;
//#else
    final void setAnimation(int var0, int var1) {
        if (this.isFinished || var0 != this.animationId) {
            this.animationId = var0;
            this.setFrame(0);
            this.remainingLoops = var1 - 1;
            this.isFinished = false;
//#endif
        }
    }

//#if DEV_S40V3A
    final void um_a_65() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.u_oh_a.um_a_169(GameEngine.graphics, this.u_i_d, this.u_i_e, this.u_i_a, this.u_i_b, 0, 0, 0);
//#elif DEV_S40V51MB || DEV_S40V5600KB
    final void um_a_64() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_168(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_S40V6C300
    final void um_a_65() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.u_oi_a.um_a_168(GameEngine.graphics, this.u_i_d, this.u_i_e, this.u_i_a, this.u_i_b, 0, 0, 0);
//#elif DEV_KU990
    private int setFrame(int var0) {
        if (this.k_i_d < 0) {
            return -1;
        }

        int var1 = this.getFrameCount();

        while (var0 > var1) {
            var0 -= var1;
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
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
    final void um_a_62() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_164(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_KS360
    final void um_a_61() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.u_oj_a.um_a_164(GameEngine.graphics, this.u_i_d, this.u_i_e, this.u_i_a, this.u_i_b, 0, 0, 0);
//#elif DEV_V8
    final void um_a_61() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_163(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_GTM8800
    final void um_a_64() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_167(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_SGHI900
    final void um_a_63() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_166(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_S8000
    final void um_a_63() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_164(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_F480 || DEV_P100
    final void um_a_63() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_168(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_Z140V || DEV_ZV10
    final void um_a_65() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_170(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_C702
    final void um_a_63() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_165(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_KURARA
    final void um_a_61() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_166(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#elif DEV_X1
    final void um_a_68() {
        if (this.u_i_d >= 0) {
            if (!this.u_z_a) {
                this.sprite.um_a_170(GameEngine.graphics, this.u_i_d, this.u_i_e, this.x, this.y, 0, 0, 0);
//#else
    private int setFrame(int var0) {
        if (this.animationId < 0) {
            return -1;
        }

        int var1 = this.getFrameCount();

        while (var0 > var1) {
            var0 -= var1;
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
                    int var0 = this.scaleAlphaEffectParam;
                    GameEngine.effectParams[11][1] = var0;
                    if (DeviceConfig.hasConstantAlphaEffect && this.constantAlphaEffectParam != -1) {
                        int var1 = this.constantAlphaEffectParam;
                        GameEngine.effectParams[11][2] = var1;
                    }
                } else if (DeviceConfig.hasConstantAlphaEffect && this.constantAlphaEffectParam != -1) {
                    GameEngine.enableImageEffect(10, false);
                    int var2 = this.constantAlphaEffectParam;
                    GameEngine.effectParams[10][1] = var2;
                }
            }

            this.sprite.drawAnimationFrame(GameEngine.graphics, this.animationId, this.frameIndex, this.x, this.y, this.drawFlags, 0, 0);
            if (DeviceConfig.hasScaleAlphaEffect || DeviceConfig.hasConstantAlphaEffect) {
                GameEngine.enabledEffectMask &= -3553;
//#endif
            }
        }
    }

//#if DEV_S40V3A
    final void um_a_73(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.u_oh_a.um_a_68(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_F480 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    final void um_a_72(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_67(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_S40V6C300
    final void um_a_73(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.u_oi_a.um_a_68(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_KU990
    final void update(int var0) {
        if (!this.k_z_a && this.k_i_d >= 0) {
            int var1 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var1 != 0) {
                if (DeviceConfig.advanceOneAnimationFramePerUpdate) {
                    if (this.k_i_f >= var1) {
                        this.k_i_f -= var1;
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
                    while (this.k_i_f >= var1) {
                        this.k_i_f -= var1;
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
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    final void um_a_70(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_65(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_KS360
    final void um_a_69(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.u_oj_a.um_a_64(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_V8
    final void um_a_69(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_64(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_GTM8800
    final void um_a_72(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.storeModuleDataPerModule || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_67(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_C702 || DEV_SGHI900
    final void um_a_71(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_66(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_Z140V || DEV_ZV10
    final void um_a_73(int var0) {
        if (!this.u_z_a && this.u_i_d >= 0) {
            var0 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var0 != 0) {
                while (this.u_i_f >= var0) {
                    this.u_i_f -= var0;
                    if (this.u_i_e < this.sprite.um_a_68(this.u_i_d) - 1) {
                        this.u_i_e++;
                    } else {
                        if (this.u_i_g == 0) {
                            this.u_z_a = true;
                            break;
//#elif DEV_X1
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
//#else
    final void update(int var0) {
        if (!this.isFinished && this.animationId >= 0) {
            int var1 = this.getFrameDurationMs();
            if (!DeviceConfig.zeroDurationFrameHolds || var1 != 0) {
                if (DeviceConfig.advanceOneAnimationFramePerUpdate) {
                    if (this.frameTimeMs >= var1) {
                        this.frameTimeMs -= var1;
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
                    while (this.frameTimeMs >= var1) {
                        this.frameTimeMs -= var1;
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
//#endif
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        if (this.u_i_g > 0) {
                            this.u_i_g--;
//#else
                        var1 = this.getFrameDurationMs();
                        if (DeviceConfig.zeroDurationFrameHolds && var1 == 0) {
                            break;
//#endif
                        }
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_Z140V || DEV_ZV10

                        this.u_i_e = 0;
                    }

                    var0 = this.getFrameDurationMs();
                    if (DeviceConfig.zeroDurationFrameHolds && var0 == 0) {
                        break;
//#elif !CFG_hasImageEffects

                        this.u_i_e = 0;
                    }

                    var0 = this.getFrameDurationMs();
                    if (DeviceConfig.storeModuleDataPerModule && var0 == 0) {
                        break;
//#else
//#endif
                    }
                }

//#if CFG_skipNotifyDestroyedOnExit
                this.u_i_f += 50;
//#elif DEV_KU990
                this.k_i_f += var0;
//#else
                this.frameTimeMs += var0;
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
//#if CFG_skipNotifyDestroyedOnExit
        if (u_z_b) {
            int var6 = u_ai_h[var0];
            int var7 = u_ai_i[var0];
            var6 = wrapRingIndex(var6 + var7);
//#elif DEV_KU990
        if (k_z_b) {
            int var6 = k_ai_i[var0];
            int var7 = k_ai_j[var0];
            int var8 = wrapRingIndex(var6 + var7);
//#else
        if (isInitialised) {
            int var6 = commandRingHead[var0];
            int var7 = commandRingCount[var0];
            int var8 = wrapRingIndex(var6 + var7);
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var8 = 0; var8 < var7; var8++) {
                int var9 = wrapRingIndex(var6 - var8 - 1);
                var9 = ringOffset(var0, var9);
                if (u_ai_g[var9] == var1 && (var1 != 3 && var1 != 1 || u_ai_g[var9 + 2] >= var3)) {
                    u_ai_g[var9] = 0;
//#elif DEV_KU990
            for (int var9 = 0; var9 < var7; var9++) {
                int var10 = wrapRingIndex(var8 - var9 - 1);
                var10 = ringOffset(var0, var10);
                if (k_ai_h[var10 + 0] == var1 && (var1 != 3 && var1 != 1 || k_ai_h[var10 + 2] >= var3)) {
                    k_ai_h[var10 + 0] = 0;
//#else
            for (int var9 = 0; var9 < var7; var9++) {
                int var10 = wrapRingIndex(var8 - var9 - 1);
                var10 = ringOffset(var0, var10);
                if (commandRing[var10 + 0] == var1 && (var1 != 3 && var1 != 1 || commandRing[var10 + 2] >= var3)) {
                    commandRing[var10 + 0] = 0;
//#endif
                }
            }

//#if CFG_skipNotifyDestroyedOnExit
            int var10 = ringOffset(var0, var6);
            u_ai_g[var10] = var1;
            u_ai_g[var10 + 1] = var2;
            u_ai_g[var10 + 2] = var3;
            u_ai_g[var10 + 3] = var4;
            u_ai_g[var10 + 4] = var5;
            u_ai_i[var0]++;
//#elif DEV_KU990
            int var11 = ringOffset(var0, var8);
            k_ai_h[var11 + 0] = var1;
            k_ai_h[var11 + 1] = var2;
            k_ai_h[var11 + 2] = var3;
            k_ai_h[var11 + 3] = var4;
            k_ai_h[var11 + 4] = var5;
            k_ai_j[var0]++;
//#else
            int var11 = ringOffset(var0, var8);
            commandRing[var11 + 0] = var1;
            commandRing[var11 + 1] = var2;
            commandRing[var11 + 2] = var3;
            commandRing[var11 + 3] = var4;
            commandRing[var11 + 4] = var5;
            commandRingCount[var0]++;
//#endif
        }
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
//#else
    private static synchronized void enqueueCommandSync(int var0, int var1, int var2, int var3, int var4, int var5) {
//#endif
        enqueueCommand(var0, var1, var2, var3, var4, var5);
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static void dequeueCommand(int var0, int[] var1) {
        var1[5] = u_ai_i[var0];
        if (u_ai_i[var0] > 0) {
            int var2 = ringOffset(var0, u_ai_h[var0]);
            System.arraycopy(u_ai_g, var2, var1, 0, 5);
            u_ai_h[var0] = wrapRingIndex(u_ai_h[var0] + 1);
            u_ai_i[var0]--;
//#else
    private static void postCommand(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.useSoundCommandThread && DeviceConfig.synchronizeSoundQueue) {
            enqueueCommandSync(var0, var1, var2, var3, var4, var5);
        } else {
            enqueueCommand(var0, var1, var2, var3, var4, var5);
//#endif
        }
    }

//#if DEV_S40V3A
    static void um_b_227(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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

            u_i_k = 22;
            u_aab_a = new byte[22][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_os_a = new SoundManager();
                (u_thread_a = new Thread(u_os_a)).start();
            }
        }
    }

    static void um_a_156(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                if (var1 >= 0) {
                    GameEngine.um_a_148(var0);
                    byte[] var3 = GameEngine.um_a_75(var1);
                    var2 = var1;
                    var1 = GameEngine.u_i_aR;
                    byte[] var4 = var3;
                    if (DeviceConfig.hasSound && u_z_b) {
                        u_aab_a[var2] = var4;
                        u_ai_a[var2] = var1;
                    }
                }
            }
        }
    }

    static void um_c_263(int var0) {
        if (DeviceConfig.hasSound && u_z_b) {
            if (var0 >= 0) {
                u_aab_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }
//#elif DEV_S40V51MB
    static void um_b_227(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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

            u_i_k = 26;
            u_aab_a = new byte[26][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_ot_a = new SoundManager();
                (u_thread_a = new Thread(u_ot_a)).start();
            }
        }
    }

    static void um_a_155(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                if (var1 >= 0) {
                    GameEngine.um_a_147(var0);
                    byte[] var3 = GameEngine.um_a_74(var1);
                    var2 = var1;
                    var1 = GameEngine.u_i_aU;
                    byte[] var4 = var3;
                    if (DeviceConfig.hasSound && u_z_b) {
                        u_aab_a[var2] = var4;
                        u_ai_a[var2] = var1;
                    }
                }
            }
        }
    }

    static void um_c_263(int var0) {
        if (DeviceConfig.hasSound && u_z_b) {
            if (var0 >= 0) {
                u_aab_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }
//#elif DEV_S40V5600KB
    static void um_b_227(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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

            u_i_k = 22;
            u_aab_a = new byte[22][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_ot_a = new SoundManager();
                (u_thread_a = new Thread(u_ot_a)).start();
            }
        }
    }

    static void um_a_155(String var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                if (var1 >= 0) {
                    GameEngine.um_a_147(var0);
                    byte[] var3 = GameEngine.um_a_74(var1);
                    var2 = var1;
                    var1 = GameEngine.u_i_aU;
                    byte[] var4 = var3;
                    if (DeviceConfig.hasSound && u_z_b) {
                        u_aab_a[var2] = var4;
                        u_ai_a[var2] = var1;
                    }
                }
            }
        }
    }

    static void um_c_263(int var0) {
        if (DeviceConfig.hasSound && u_z_b) {
            if (var0 >= 0) {
                u_aab_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }
//#elif DEV_S40V6C300
    static void um_b_230(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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
                u_ot_a = new SoundManager();
                (u_thread_a = new Thread(u_ot_a)).start();
            }
        }
    }

    static void um_a_201(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_KU990
    private static final void postSimpleCommand(int var0, int var1) {
        postCommand(var0, var1, -1, -1, -1, -1);
    }

    private static void dequeueCommand(int var0, int[] var1) {
        var1[5] = k_ai_j[var0];
        if (k_ai_j[var0] > 0) {
            int var2 = ringOffset(var0, k_ai_i[var0]);
            System.arraycopy(k_ai_h, var2, var1, 0, 5);
            k_ai_i[var0] = wrapRingIndex(k_ai_i[var0] + 1);
            k_ai_j[var0]--;
        }
    }

    private static synchronized void dequeueCommandSync(int var0, int[] var1) {
        dequeueCommand(var0, var1);
    }

    private static void fetchCommand(int var0, int[] var1) {
        if (DeviceConfig.useSoundCommandThread && DeviceConfig.synchronizeSoundQueue) {
            dequeueCommandSync(var0, var1);
        } else {
            dequeueCommand(var0, var1);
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

    static void storeSound(byte[] var0, int var1, int var2, boolean var3) throws Exception {
        if (DeviceConfig.hasSound && k_z_b) {
            k_aab_a[var2] = var0;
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
//#elif DEV_GS290 || DEV_KP500
    static void um_b_243(int var0) {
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

    static void um_a_200(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_KE970
    static void um_b_224(int var0) {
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
                u_ou_a = new SoundManager();
                (u_thread_a = new Thread(u_ou_a)).start();
            }
        }
    }

    static void storeSound(byte[] var0, int var1, int var2, boolean var3) throws Exception {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
            if (DeviceConfig.preloadSoundPlayers) {
                u_aplayer_b[var2] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var2]), GameEngine.getMimeType(u_ai_a[var2]));
                u_aab_a[var2] = null;
            }
//#elif DEV_KM900
    static void um_b_246(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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
                u_ov_a = new SoundManager();
                (u_thread_a = new Thread(u_ov_a)).start();
            }
        }
    }

    static void um_a_200(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_KS360
    static void um_b_224(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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
        }
    }

    static void um_a_196(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_V8
    static void um_b_222(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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
                u_os_a = new SoundManager();
                (u_thread_a = new Thread(u_os_a)).start();
            }
        }
    }

    static void um_a_195(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_GTM8800
    static void um_b_247(int var0) {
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

    static void um_a_204(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_SGHI900
    static void um_b_240(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
            if (DeviceConfig.preloadSoundPlayers) {
                u_aplayer_b = new Player[22];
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

            u_i_k = 22;
            u_aab_a = new byte[22][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_ov_a = new SoundManager();
                (u_thread_a = new Thread(u_ov_a)).start();
            }
        }
    }

    static void um_a_200(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_S8000
    static void um_b_246(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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

            u_i_k = 24;
            u_aab_a = new byte[24][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
        }
    }

    static void um_a_201(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_F480
    static void um_b_245(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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

            u_i_k = 28;
            u_aab_a = new byte[28][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
        }
    }

    static void um_a_203(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_Z140V || DEV_ZV10
    static void um_b_229(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
            if (DeviceConfig.preloadSoundPlayers) {
                u_aplayer_b = new Player[22];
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

            u_i_k = 22;
            u_aab_a = new byte[22][];
            u_ai_a = new int[u_i_k];
            u_i_j = 100;
            u_z_b = true;
            if (DeviceConfig.useSoundCommandThread) {
                u_oz_a = new SoundManager();
                (u_thread_a = new Thread(u_oz_a)).start();
            }
//#elif DEV_C702
    static void um_b_226(int var0) {
        if (DeviceConfig.hasSound) {
            u_aplayer_a = new Player[u_i_i];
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
        }
    }

    static void um_a_197(byte[] var0, int var1, int var2, boolean var3) {
        if (DeviceConfig.hasSound && u_z_b) {
            u_aab_a[var2] = var0;
            u_ai_a[var2] = var1;
//#elif DEV_KURARA
    static void um_b_243(int var0) {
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
                u_ou_a = new SoundManager();
                (u_thread_a = new Thread(u_ou_a)).start();
            }
//#elif DEV_P100
    static void um_b_244(int var0) {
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
                u_ou_a = new SoundManager();
                (u_thread_a = new Thread(u_ou_a)).start();
            }
//#elif DEV_X1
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

    static void um_a_157(String var0, int var1, boolean param2) throws Exception { int var2 = param2 ? 1 : 0;
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                if (var1 >= 0) {
                    GameEngine.um_a_149(var0);
                    byte[] var3 = GameEngine.um_a_78(var1);
                    boolean var4 = (var2 != 0);
                    var2 = var1;
                    var1 = GameEngine.u_i_j2;
                    byte[] var5 = var3;
                    if (DeviceConfig.hasSound && u_z_b) {
                        u_aab_a[var2] = var5;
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
//#else
    private static final void postSimpleCommand(int var0, int var1) {
        postCommand(var0, var1, -1, -1, -1, -1);
    }

    private static void dequeueCommand(int var0, int[] var1) {
        var1[5] = commandRingCount[var0];
        if (commandRingCount[var0] > 0) {
            int var2 = ringOffset(var0, commandRingHead[var0]);
            System.arraycopy(commandRing, var2, var1, 0, 5);
            commandRingHead[var0] = wrapRingIndex(commandRingHead[var0] + 1);
            commandRingCount[var0]--;
        }
    }

    private static synchronized void dequeueCommandSync(int var0, int[] var1) {
        dequeueCommand(var0, var1);
    }

    private static void fetchCommand(int var0, int[] var1) {
        if (DeviceConfig.useSoundCommandThread && DeviceConfig.synchronizeSoundQueue) {
            dequeueCommandSync(var0, var1);
        } else {
            dequeueCommand(var0, var1);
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

    static void loadSoundFromPack(String var0, int var1, boolean var2) throws Exception {
        if (DeviceConfig.hasSound && isInitialised && var1 >= 0) {
            GameEngine.openPack(var0);
            storeSound(GameEngine.readPackEntry(var1), GameEngine.entryTypeId, var1, var2);
        }
    }

    private static void storeSound(byte[] var0, int var1, int var2, boolean var3) throws Exception {
        if (DeviceConfig.hasSound && isInitialised) {
            soundData[var2] = var0;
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
//#endif
        }
    }

    static final void postRelease(int var0) {
        if (DeviceConfig.hasSound) {
//#if DEV_S40V3A
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_e_298(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_82(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_S40V51MB || DEV_S40V5600KB
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_88(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_e_298(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_81(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_S40V6C300
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_285(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }
//#elif DEV_KU990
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
//#elif DEV_GS290 || DEV_KP500
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_87(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_300(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }
//#elif DEV_KE970
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_86(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_279(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_79(int var0, int var1, int var2) {
        try {
            if (DeviceConfig.hasSound) {
                if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                    if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                        um_f_303(var0);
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
                            u_ai_d[var0] = 1;
                            u_ai_b[var0] = var1;
                        }
                    }
                }
            }
        } catch (Exception var3) {
        }
    }
//#elif DEV_KM900
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_87(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, 1);
        }
    }

    static final void um_d_303(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }
//#elif DEV_KS360
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_85(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_280(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_78(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_V8
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_85(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, 1);
        }
    }

    static final void um_d_277(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_78(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_GTM8800
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_305(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }
//#elif DEV_SGHI900
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_88(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_299(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }
//#elif DEV_S8000
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, 1);
        }
    }

    static final void um_d_303(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_81(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_F480
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_302(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_81(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_KURARA || DEV_P100 || DEV_Z140V || DEV_ZV10
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }
//#elif DEV_C702
            enqueueCommandSync(0, 2, -1, -1, -1, -1);
        }
    }

    static void um_a_87(int var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSound) {
            if (var1 < 0) {
                return;
            }

            enqueueCommandSync(var0, 3, var1, var4, 100, var2);
        }
    }

    static final void um_d_281(int var0) {
        if (DeviceConfig.hasSound) {
            byte var1 = 4;
            enqueueCommandSync(var0, 4, -1, -1, -1, -1);
        }
    }

    private static void um_a_80(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
                    if (u_aplayer_a[var0] == null) {
                        if (u_aab_a[var1] == null) {
                            return;
                        }
//#elif DEV_X1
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
//#else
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
//#endif

//#if CFG_useCallSerially
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_f_307(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_296();
        }
    }

    private static void um_e_296() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_S40V6C300
    private static void prepareChannel(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    um_f_309(var0);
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

    static void um_e_300(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_298();
        }
    }

    private static void um_e_298() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_KU990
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
            } catch (Exception var2) {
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
//#elif DEV_GS290 || DEV_KP500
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

    static void um_e_316(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_313();
        }
    }

    private static void um_e_313() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_KE970
    static void um_e_294(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_292();
        }
    }

    private static void um_e_292() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_KM900
    private static void prepareChannel(int var0, int var1, int var2) throws Exception {
        if (DeviceConfig.hasSound) {
            if (u_ai_d[var0] != 2 || u_ai_c[var0] >= var2) {
                if (u_ai_b[var0] != var1 || u_ai_d[var0] == 0) {
                    releaseChannel(var0);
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

    static void um_e_319(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_316();
        }
    }

    private static void um_e_316() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_KS360
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_e_295(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
            }
        }
    }

    static void um_b_219() {
        um_e_293();
    }

    private static void um_e_293() {
        if (DeviceConfig.hasSound && u_z_b) {
            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_V8
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_e_292(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_290();
        }
    }

    private static void um_e_290() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_GTM8800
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

    static void um_e_320(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_SGHI900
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

    static void um_e_315(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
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
            um_e_312();
        }
    }

    private static void um_e_312() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_S8000
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_e_320(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
            }
        }
    }

    static void um_b_241() {
        um_e_317();
    }

    private static void um_e_317() {
        if (DeviceConfig.hasSound && u_z_b) {
            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_F480
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_e_318(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
            }
        }
    }

    static void um_b_240() {
        um_e_315();
    }

    private static void um_e_315() {
        if (DeviceConfig.hasSound && u_z_b) {
            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_Z140V || DEV_ZV10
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
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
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
                } catch (Exception var2) {
                }
            }
        }
    }

    private static void um_d_281() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_C702
                        u_aplayer_a[var0] = Manager.createPlayer(new ByteArrayInputStream(u_aab_a[var1]), GameEngine.getMimeType(u_ai_a[var1]));
                    }

                    if (u_aplayer_a[var0] != null) {
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
                        u_ai_d[var0] = 1;
                        u_ai_b[var0] = var1;
                    }
                }
            }
        }
    }

    static void um_e_296(int var0) {
        if (DeviceConfig.hasSound) {
            if (u_z_b) {
                u_i_j = 100;
            }
        }
    }

    static void um_b_221() {
        um_e_294();
    }

    private static void um_e_294() {
        if (DeviceConfig.hasSound && u_z_b) {
            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_KURARA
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
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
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
                } catch (Exception var2) {
                }
            }
        }
    }

    private static void um_d_296() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_P100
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
                        u_aplayer_a[var0].realize();
                        u_aplayer_a[var0].prefetch();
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
                } catch (Exception var2) {
                }
            }
        }
    }

    private static void um_d_297() {
        if (DeviceConfig.hasSound && u_z_b) {
            if (DeviceConfig.useSoundCommandThread) {
                if (u_z_d) {
                    return;
                }

                u_z_d = true;
            }

            for (int var0 = 0; var0 < u_i_i; var0++) {
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#elif DEV_X1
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
                } catch (Exception var2) {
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
                int[] var1 = u_ai_j;
                dequeueCommand(var0, var1);
                if (u_ai_j[5] > 0) {
                    if (u_ai_d[var0] == 2) {
                        boolean var2;
//#else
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
            } catch (Exception var2) {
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
//#endif
                        try {
//#if DEV_S40V3A || DEV_S40V6C300
                            var2 = um_a_74(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_F480 || DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
                            var2 = um_a_73(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
                            var2 = um_a_71(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_KS360 || DEV_V8
                            var2 = um_a_70(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_C702 || DEV_SGHI900
                            var2 = um_a_72(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_KURARA || DEV_P100 || DEV_Z140V || DEV_ZV10
                            var2 = !DeviceConfig.hasSound || !u_z_b
                                ? false
                                : (var0 < u_i_i && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false);
                        } catch (Exception var3) {
                            var2 = false;
//#elif DEV_X1
                            var2 = um_a_77(var0);
                        } catch (Exception var3) {
                            var2 = false;
//#else
                            var1 = isChannelPlaying(var0);
                        } catch (Exception var2) {
                            var1 = false;
//#endif
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        if (!var2) {
                            u_ai_d[var0] = 1;
//#elif DEV_KU990
                        if (!var1) {
                            k_ai_e[var0] = 1;
//#else
                        if (!var1) {
                            channelState[var0] = 1;
//#endif
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    while (u_ai_j[5] > 0) {
//#elif DEV_KU990
                    for (; k_ai_k[5] > 0; fetchCommand(var0, k_ai_k)) {
//#else
                    for (; currentCommand[5] > 0; fetchCommand(var0, currentCommand)) {
//#endif
                        try {
//#if CFG_skipNotifyDestroyedOnExit
                            switch (u_ai_j[0]) {
//#elif DEV_KU990
                            switch (k_ai_k[0]) {
//#else
                            switch (currentCommand[0]) {
//#endif
                                case 1:
//#if DEV_S40V3A
                                    um_a_82(var0, u_ai_j[1], u_ai_j[2]);
//#elif DEV_F480 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
                                    um_a_81(var0, u_ai_j[1], u_ai_j[2]);
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_SGHI900 || DEV_X1 || DEV_Z140V || DEV_ZV10
                                    prepareChannel(var0, u_ai_j[1], u_ai_j[2]);
//#elif DEV_KU990
                                    prepareChannel(var0, k_ai_k[1], k_ai_k[2]);
//#elif DEV_KE970
                                    um_a_79(var0, u_ai_j[1], u_ai_j[2]);
//#elif DEV_KS360 || DEV_V8
                                    um_a_78(var0, u_ai_j[1], u_ai_j[2]);
//#elif DEV_C702
                                    um_a_80(var0, u_ai_j[1], u_ai_j[2]);
//#else
                                    prepareChannel(var0, currentCommand[1], currentCommand[2]);
//#endif
                                    break;
                                case 2:
//#if DEV_S40V6C300
                                    um_f_309(var0);
//#elif DEV_KE970
                                    um_f_303(var0);
//#else
                                    releaseChannel(var0);
//#endif
                                    break;
                                case 3:
//#if DEV_S40V3A
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        um_a_82(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_S40V51MB || DEV_S40V5600KB
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        um_a_81(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_GS290 || DEV_KP500 || DEV_S40V6C300
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        prepareChannel(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_KU990
                                    startChannel(var0, k_ai_k[1], k_ai_k[2], k_ai_k[4], k_ai_k[3]);
//#elif DEV_KE970
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;

                                    try {
                                        if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                            um_a_79(var11, var10, var9);
                                            if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                                if (var8 == 0) {
                                                    u_aplayer_a[var11].setLoopCount(-1);
                                                } else {
                                                    u_aplayer_a[var11].setLoopCount(var8);
                                                }

                                                u_aplayer_a[var11].start();
                                                u_ai_d[var11] = 2;
                                                u_ai_e[var11] = var7;
                                                u_ai_f[var11] = var8;
                                                u_ai_c[var11] = var9;
                                                u_ai_b[var11] = var10;
                                            }
                                        }
                                    } catch (Exception var12) {
                                    }
//#elif DEV_GTM8800 || DEV_KM900 || DEV_SGHI900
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

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_KS360 || DEV_V8
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        um_a_78(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_F480 || DEV_S8000
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.isPaused) {
                                        um_a_81(var11, var10, var9);
                                        if (!GameEngine.isPaused && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_Z140V || DEV_ZV10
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

                                            if (DeviceConfig.rewindPlayerBeforeStart) {
                                                u_aplayer_a[var11].setMediaTime(0L);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif DEV_C702
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        um_a_80(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
                                            if (var8 == 0) {
                                                u_aplayer_a[var11].setLoopCount(-1);
                                            } else {
                                                u_aplayer_a[var11].setLoopCount(var8);
                                            }

                                            u_aplayer_a[var11].start();
                                            u_ai_d[var11] = 2;
                                            u_ai_e[var11] = var7;
                                            u_ai_f[var11] = var8;
                                            u_ai_c[var11] = var9;
                                            u_ai_b[var11] = var10;
                                        }
                                    }
//#elif CFG_screenHeight_360
                                    int var4 = u_ai_j[1];
                                    int var5 = u_ai_j[2];
                                    int var6 = u_ai_j[4];
                                    int var7 = u_ai_j[3];
                                    int var8 = var6;
                                    int var9 = var5;
                                    int var10 = var4;
                                    int var11 = var0;
                                    if (DeviceConfig.hasSound && !GameEngine.u_z_h) {
                                        prepareChannel(var11, var10, var9);
                                        if (!GameEngine.u_z_h && u_ai_d[var11] == 1 && u_aplayer_a[var11] != null) {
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
//#elif DEV_X1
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
//#else
                                    startChannel(var0, currentCommand[1], currentCommand[2], currentCommand[4], currentCommand[3]);
//#endif
                                    break;
                                case 4:
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1
                                    int var12 = var0;
                                    if (u_aplayer_a[var12] != null) {
                                        u_aplayer_a[var12].stop();
                                        u_ai_d[var12] = 1;
                                        if (DeviceConfig.releasePlayerWhenStopped) {
                                            releaseChannel(var12);
                                        }
                                    }
//#elif DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                                    int var12 = var0;
                                    if (u_aplayer_a[var12] != null) {
                                        u_aplayer_a[var12].stop();
                                        u_ai_d[var12] = 1;
                                    }
//#elif DEV_KE970
                                    int var13 = var0;

                                    try {
                                        if (u_aplayer_a[var13] != null) {
                                            if (u_aplayer_a[var13].getState() == 400) {
                                                u_aplayer_a[var13].stop();
                                            }

                                            u_ai_d[var13] = 1;
                                            if (DeviceConfig.releasePlayerWhenStopped) {
                                                um_f_303(var13);
                                            }
                                        }
                                    } catch (Exception var14) {
                                    }
//#else
                                    stopPlayer(var0);
//#endif
                                    break;
                                case 5:
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                                    int var13 = var0;
                                    if (u_ai_d[var13] == 2 && u_aplayer_a[var13] != null) {
                                        u_aplayer_a[var13].stop();
                                        u_ai_d[var13] = 3;
                                    }
//#elif DEV_KE970
                                    int var15 = var0;
                                    if (u_ai_d[var15] == 2 && u_aplayer_a[var15] != null) {
                                        u_aplayer_a[var15].stop();
                                        u_ai_d[var15] = 3;
                                    }
//#else
                                    pausePlayer(var0);
//#endif
                                    break;
                                case 6:
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                                    int var14 = var0;
                                    if (u_ai_d[var14] == 3 && u_aplayer_a[var14] != null) {
                                        u_aplayer_a[var14].start();
                                        u_ai_d[var14] = 2;
                                    }
//#elif DEV_KE970
                                    int var16 = var0;
                                    if (u_ai_d[var16] == 3 && u_aplayer_a[var16] != null) {
                                        u_aplayer_a[var16].start();
                                        u_ai_d[var16] = 2;
                                    }
//#else
                                    resumePlayer(var0);
//#endif
                            }
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                        } catch (Exception var15) {
//#elif DEV_KE970
                        } catch (Exception var17) {
//#else
                        } catch (Exception var3) {
//#endif
                        }
//#if CFG_skipNotifyDestroyedOnExit

                        var1 = u_ai_j;
                        dequeueCommand(var0, var1);
//#else
//#endif
                    }
                }
//#if DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
            }

            if (DeviceConfig.useSoundCommandThread) {
                u_z_d = false;
//#elif DEV_KU990
            }

            if (DeviceConfig.useSoundCommandThread) {
                k_z_d = false;
//#elif !CFG_useSoundCommandThread
//#else
            }

            if (DeviceConfig.useSoundCommandThread) {
                isProcessingCommands = false;
//#endif
            }
        }
    }

    public final void run() {
//#if CFG_useCallSerially
        while (u_thread_a != null) {
            um_e_296();
//#elif DEV_S40V6C300
        while (u_thread_a != null) {
            um_e_298();
//#elif DEV_KU990
        while (k_thread_a != null) {
            processCommands();
//#elif DEV_GS290 || DEV_KP500
        while (u_thread_a != null) {
            um_e_313();
//#elif DEV_KE970
        while (u_thread_a != null) {
            um_e_292();
//#elif DEV_KM900
        while (u_thread_a != null) {
            um_e_316();
//#elif DEV_KS360
        while (u_thread_a != null) {
            um_e_293();
//#elif DEV_V8
        while (u_thread_a != null) {
            um_e_290();
//#elif DEV_GTM8800 || DEV_S8000 || DEV_X1
        while (u_thread_a != null) {
            um_e_317();
//#elif DEV_SGHI900
        while (u_thread_a != null) {
            um_e_312();
//#elif DEV_F480
        while (u_thread_a != null) {
            um_e_315();
//#elif DEV_Z140V || DEV_ZV10
        while (u_thread_a != null) {
            um_d_281();
//#elif DEV_C702
        while (u_thread_a != null) {
            um_e_294();
//#elif DEV_KURARA
        while (u_thread_a != null) {
            um_d_296();
//#elif DEV_P100
        while (u_thread_a != null) {
            um_d_297();
//#else
        while (soundThread != null) {
            processCommands();
//#endif

            try {
                Thread.sleep(1000 / DeviceConfig.targetFramesPerSecond);
            } catch (Exception var0) {
            }
        }
    }

//#if DEV_S40V3A
    protected static boolean um_a_74(int var0) {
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
                u_aplayer_a[var0].deallocate();
                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_F480 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    protected static boolean um_a_73(int var0) {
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
                u_aplayer_a[var0].deallocate();
                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_S40V6C300
    protected static boolean um_a_74(int var0) {
        if (!DeviceConfig.hasSound || !u_z_b) {
            return false;
        } else {
            return var0 < u_i_i && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
        }
    }

    private static void um_f_309(int var0) {
        if (DeviceConfig.hasSound && u_z_b) {
            if (u_aplayer_a[var0] != null) {
                try {
                    if (u_aplayer_a[var0].getState() == 400) {
                        u_aplayer_a[var0].stop();
                    }

                    if (!DeviceConfig.prefetchPlayersOnLoad) {
                        u_aplayer_a[var0].deallocate();
                    }

                    u_aplayer_a[var0].close();
                    u_aplayer_a[var0] = null;
                } catch (Exception var1) {
                    u_aplayer_a[var0] = null;
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_KU990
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
//#elif DEV_GS290 || DEV_KP500
    protected static boolean um_a_71(int var0) {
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
//#elif DEV_KE970
    protected static boolean um_a_71(int var0) {
        if (!DeviceConfig.hasSound || !u_z_b) {
            return false;
        } else {
            return var0 < u_i_i && u_aplayer_a[var0] != null ? u_aplayer_a[var0].getState() == 400 : false;
        }
    }

    private static void um_f_303(int var0) {
        try {
            if (DeviceConfig.hasSound && u_z_b) {
                if (u_aplayer_a[var0] != null) {
                    try {
                        if (u_aplayer_a[var0].getState() == 400) {
                            u_aplayer_a[var0].stop();
                        }

                        u_aplayer_a[var0].deallocate();
                        if (!DeviceConfig.preloadSoundPlayers) {
                            u_aplayer_a[var0].close();
                        }

                        u_aplayer_a[var0] = null;
                    } catch (Exception var1) {
                        u_aplayer_a[var0] = null;
                    }

                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                u_ai_d[var0] = 0;
                u_ai_b[var0] = -1;
            }
        } catch (Exception var2) {
//#elif DEV_KM900
    protected static boolean um_a_71(int var0) {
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

                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_KS360 || DEV_V8
    protected static boolean um_a_70(int var0) {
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
                u_aplayer_a[var0].deallocate();
                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_GTM8800
    protected static boolean um_a_73(int var0) {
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
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_SGHI900
    protected static boolean um_a_72(int var0) {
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
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_Z140V || DEV_ZV10
    private static void releaseChannel(int var0) throws Exception {
        if (DeviceConfig.hasSound && u_z_b) {
            if (u_aplayer_a[var0] != null) {
                u_aplayer_a[var0].stop();
                u_aplayer_a[var0].deallocate();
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
//#elif DEV_C702
    protected static boolean um_a_72(int var0) {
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
                u_aplayer_a[var0].deallocate();
                u_aplayer_a[var0].close();
                u_aplayer_a[var0] = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif CFG_screenHeight_360
    private static void releaseChannel(int var0) throws Exception {
        if (DeviceConfig.hasSound && u_z_b) {
            if (u_aplayer_a[var0] != null) {
                u_aplayer_a[var0].stop();
                u_aplayer_a[var0].deallocate();
                int var1;
                if (!DeviceConfig.preloadSoundPlayers || (var1 = u_ai_b[var0]) < 0 || u_aplayer_b[var1] == null) {
                    u_aplayer_a[var0].close();
                }

                u_aplayer_a[var0] = null;
            }

            u_ai_d[var0] = 0;
            u_ai_b[var0] = -1;
//#elif DEV_X1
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
//#else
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
//#endif
        }
    }

    static int getChannelSoundId(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
        if (!u_z_b) {
//#elif DEV_KU990
        if (!k_z_b) {
//#else
        if (!isInitialised) {
//#endif
            return -1;
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            return u_ai_b != null ? u_ai_b[var0] : -1;
//#elif DEV_KU990
            return k_ai_c != null ? k_ai_c[var0] : -1;
//#else
            return channelSoundId != null ? channelSoundId[var0] : -1;
//#endif
        }
    }

//#if CFG_useCallSerially
    static void um_c_258() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_S40V6C300
    static void um_c_260() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_KU990
    static void onGamePaused() {
        if (DeviceConfig.stopSoundsOnPause && (!k_z_c || !DeviceConfig.createPlayersFromUrl)) {
//#elif DEV_GS290 || DEV_KP500
    static void um_c_275() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_KE970
    static void um_c_254() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_KM900
    static void um_c_278() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_KS360
    static void um_c_255() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_V8
    static void um_c_252() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_GTM8800
    static void um_c_280() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_SGHI900
    static void um_c_274() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_F480 || DEV_S8000 || DEV_X1
    static void um_c_277() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_Z140V || DEV_ZV10
    static void um_b_224() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_C702
    static void um_c_256() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_KURARA
    static void um_b_238() {
        if (DeviceConfig.stopSoundsOnPause) {
//#elif DEV_P100
    static void um_b_239() {
        if (DeviceConfig.stopSoundsOnPause) {
//#else
    static void onGamePaused() {
        if (DeviceConfig.stopSoundsOnPause && (!isCreatingFromUrl || !DeviceConfig.createPlayersFromUrl)) {
//#endif
            try {
//#if CFG_useCallSerially
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_e_298(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.u_z_h) {
                    um_e_296();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_e_296();
//#elif DEV_S40V6C300
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_285(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.u_z_h) {
                    um_e_298();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_e_298();
//#elif DEV_GS290 || DEV_KP500
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_300(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.u_z_h) {
                    um_e_313();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_e_313();
//#elif DEV_KE970
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_279(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.u_z_h) {
                    um_e_292();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_e_292();
//#elif DEV_KM900
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_303(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.isPaused) {
                    um_e_316();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    um_e_316();
//#elif DEV_KS360
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_280(var0);
//#elif DEV_V8
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_277(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.u_z_h) {
                    um_e_290();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_e_290();
//#elif DEV_GTM8800
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_305(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.isPaused) {
                    um_e_317();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    um_e_317();
//#elif DEV_SGHI900
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_299(var0);
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    update();
                } else if (GameEngine.isPaused) {
                    um_e_312();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    um_e_312();
//#elif DEV_S8000
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_303(var0);
//#elif DEV_F480
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_302(var0);
//#elif DEV_Z140V || DEV_ZV10
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    int var1 = var0;
                    if (DeviceConfig.hasSound) {
                        byte var2 = 4;
                        enqueueCommandSync(var1, 4, -1, -1, -1, -1);
                    }
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    if (DeviceConfig.useSoundCommandThread) {
                        if (u_thread_a != null && !u_thread_a.isAlive()) {
                            u_thread_a.start();
                        }
                    } else {
                        um_d_281();
                    }
                } else if (GameEngine.isPaused) {
                    um_d_281();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    um_d_281();
//#elif DEV_C702
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    um_d_281(var0);
//#elif DEV_KURARA
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    int var1 = var0;
                    if (DeviceConfig.hasSound) {
                        byte var2 = 4;
                        enqueueCommandSync(var1, 4, -1, -1, -1, -1);
                    }
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    if (DeviceConfig.useSoundCommandThread) {
                        if (u_thread_a != null && !u_thread_a.isAlive()) {
                            u_thread_a.start();
                        }
                    } else {
                        um_d_296();
                    }
                } else if (GameEngine.u_z_h) {
                    um_d_296();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_d_296();
//#elif DEV_P100
                for (int var0 = 0; var0 < u_i_i; var0++) {
                    int var1 = var0;
                    if (DeviceConfig.hasSound) {
                        byte var2 = 4;
                        enqueueCommandSync(var1, 4, -1, -1, -1, -1);
                    }
                }

                if (!DeviceConfig.useSoundCommandThread) {
                    if (DeviceConfig.useSoundCommandThread) {
                        if (u_thread_a != null && !u_thread_a.isAlive()) {
                            u_thread_a.start();
                        }
                    } else {
                        um_d_297();
                    }
                } else if (GameEngine.u_z_h) {
                    um_d_297();
                }

                if (DeviceConfig.useSoundCommandThread && GameEngine.u_z_h) {
                    um_d_297();
//#elif DEV_X1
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
//#else
                stopAllChannels();
                if (DeviceConfig.useSoundCommandThread && GameEngine.isPaused) {
                    processCommands();
//#endif
                }

//#if DEV_KS360
                um_e_293();
//#elif DEV_S8000
                um_e_317();
//#elif DEV_F480
                um_e_315();
//#elif DEV_C702
                um_e_294();
//#else
//#endif
                return;
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1
            } catch (Exception var1) {
//#elif DEV_KURARA || DEV_P100 || DEV_Z140V || DEV_ZV10
            } catch (Exception var3) {
//#else
            } catch (Exception var0) {
//#endif
            }
        }
    }
}
