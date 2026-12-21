import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

public final class SimpleAudioPlayer implements Runnable {
//#if CFG_screenHeight_360
    private static byte[][] u_aab_a;
    private static byte[] u_ab_a;
    private static Player u_player_a;
    private Thread u_thread_a;
    private int[][] u_aai_a;
    private int u_i_b;
    public int u_i_a = -1;
//#else
    private static final int pollIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private static byte[][] soundData;
    private static byte[] soundFormat;
    private static Player player;
    private Thread workerThread;
    private int[][] commandQueue;
    private int queuedCommandCount;
    public int currentSoundId = -1;
//#endif

    public SimpleAudioPlayer(int var0, boolean var1) {
//#if DEV_S40V3A || DEV_S40V5600KB || DEV_SGHI900 || DEV_ZV10
        soundData = new byte[22][];
        soundFormat = new byte[22];
        this.commandQueue = new int[8][4];
//#elif DEV_S40V51MB
        soundData = new byte[26][];
        soundFormat = new byte[26];
        this.commandQueue = new int[8][4];
//#elif DEV_C702 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V6C300 || DEV_V8 || DEV_X1
        soundData = new byte[23][];
        soundFormat = new byte[23];
        this.commandQueue = new int[8][4];
//#elif DEV_S8000
        soundData = new byte[24][];
        soundFormat = new byte[24];
        this.commandQueue = new int[8][4];
//#elif DEV_F480
        soundData = new byte[28][];
        soundFormat = new byte[28];
        this.commandQueue = new int[8][4];
//#elif DEV_Z140V
        soundData = new byte[22][];
        soundFormat = new byte[22];
        this.commandQueue = new int[8][4];
    }

    public static void setSoundData(int var0, byte[] var1, byte var2) {
        if (var1 != null && (var2 == 0 || var2 == 1)) {
            soundData[var0] = var1;
            soundFormat[var0] = var2;
        } else {
            throw new IllegalArgumentException();
        }
//#elif CFG_screenHeight_360
        u_aab_a = new byte[23][];
        u_ab_a = new byte[23];
        this.u_aai_a = new int[8][4];
        this.u_thread_a = new Thread(this);
        this.u_thread_a.start();
    }

    public static void setSoundData(int var0, byte[] var1, byte var2) {
        if (var1 != null && (var2 == 0 || var2 == 1)) {
            u_aab_a[var0] = var1;
            u_ab_a[var0] = var2;
        } else {
            throw new IllegalArgumentException();
        }
//#else
        soundData = new byte[var0][];
        soundFormat = new byte[var0];
        this.commandQueue = new int[8][4];
        if (var1) {
            this.workerThread = new Thread(this);
            this.workerThread.start();
        }
//#endif
    }

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_ZV10
    public static void setSoundData(int var0, byte[] var1, byte var2) {
        if (var1 != null && (var2 == 0 || var2 == 1)) {
            soundData[var0] = var1;
            soundFormat[var0] = var2;
        } else {
            throw new IllegalArgumentException();
        }
    }

//#elif DEV_KU990
    public static void setSoundData(int var0, byte[] var1, byte var2) {
        if (var1 == null || var2 != 0 && var2 != 1) {
            throw new IllegalArgumentException();
        }

        soundData[var0] = var1;
        soundFormat[var0] = var2;
    }

    private void createAndStartPlayer(int var0) {
        ByteArrayInputStream var1 = null;
        if (soundData[var0] != null) {
            try {
                var1 = new ByteArrayInputStream(soundData[var0]);
                if (soundData[var0] != null) {
                    switch (soundFormat[var0]) {
                        case 0:
                            player = Manager.createPlayer(var1, "audio/midi");
                            break;
                        case 1:
                            player = Manager.createPlayer(var1, "audio/x-wav");
                    }

                    if (player != null) {
                        try {
                            player.realize();
                        } catch (Exception var2) {
                            new StringBuffer().append("c realize ").append(var2.toString());
                        }

                        try {
                            player.prefetch();
                        } catch (Exception var3) {
                            new StringBuffer().append("c prefetch ").append(var3.toString());
                        }

                        player.start();
                    }

                    var1.close();
                }

                this.currentSoundId = var0;
            } catch (Exception var4) {
                this.currentSoundId = -1;

                try {
                    var1.close();
                } catch (IOException var5) {
                    var5.printStackTrace();
                }

                new StringBuffer().append("c create ").append(var4.toString());
                var4.printStackTrace();
            }
        }
    }

    private void playSound(int var0) {
        if (player != null) {
            if ((var0 >= 12 || this.currentSoundId == var0) && player.getState() == 400) {
                return;
            }

            this.closePlayer();
        }

        if (this.currentSoundId == var0) {
            if (player != null) {
                try {
                    player.start();
                    return;
                } catch (Exception var1) {
                    new StringBuffer().append("p playsame ").append(var1.toString());
                    return;
                }
            }
        } else {
            this.createAndStartPlayer(var0);
        }
    }

    private void handlePlayCommand(int var0, int var1) {
        this.playSound(var0);
    }

//#elif DEV_Z140V
    public final void um_a_73(int var0) {
        if (player != null) {
            if ((var0 >= 7 || this.currentSoundId == var0) && player.getState() == 400) {
                return;
            }

            this.closePlayer();
        }

        if (this.currentSoundId == var0) {
            if (player != null) {
                try {
                    player.start();
                    return;
                } catch (Exception var1) {
                    new StringBuffer().append("p playsame ").append(var1.toString());
                    return;
                }
            }
        } else {
            var0 = var0;
            ByteArrayInputStream var2 = null;
            if (soundData[var0] != null) {
                try {
                    var2 = new ByteArrayInputStream(soundData[var0]);
                    if (soundData[var0] != null) {
                        switch (soundFormat[var0]) {
                            case 0:
                                player = Manager.createPlayer(var2, "audio/midi");
                                break;
                            case 1:
                                player = Manager.createPlayer(var2, "audio/x-wav");
                        }

                        if (player != null) {
                            try {
                                player.realize();
                            } catch (Exception var3) {
                                new StringBuffer().append("c realize ").append(var3.toString());
                            }

                            try {
                                player.prefetch();
                            } catch (Exception var4) {
                                new StringBuffer().append("c prefetch ").append(var4.toString());
                            }

                            player.start();
                        }

                        var2.close();
                    }

                    this.currentSoundId = var0;
                    return;
                } catch (Exception var5) {
                    this.currentSoundId = -1;

                    try {
                        var2.close();
                    } catch (IOException var6) {
                        var6.printStackTrace();
                    }

                    new StringBuffer().append("c create ").append(var5.toString());
                    var5.printStackTrace();
                }
            }
        }
    }

//#elif CFG_screenHeight_360
//#else
    public static void setSoundData(int var0, byte[] var1, byte var2) {
        if (var1 == null || var2 != 0 && var2 != 1) {
            throw new IllegalArgumentException();
        }

        soundData[var0] = var1;
        soundFormat[var0] = var2;
    }

    private void createAndStartPlayer(int var0) {
        ByteArrayInputStream var1 = null;
        if (soundData[var0] != null) {
            try {
                var1 = new ByteArrayInputStream(soundData[var0]);
                if (soundData[var0] != null) {
                    switch (soundFormat[var0]) {
                        case 0:
                            player = Manager.createPlayer(var1, "audio/midi");
                            break;
                        case 1:
                            player = Manager.createPlayer(var1, "audio/x-wav");
                    }

                    if (player != null) {
                        try {
                            player.realize();
                        } catch (Exception var2) {
                            new StringBuffer().append("c realize ").append(var2.toString());
                        }

                        try {
                            player.prefetch();
                        } catch (Exception var3) {
                            new StringBuffer().append("c prefetch ").append(var3.toString());
                        }

                        player.start();
                    }

                    var1.close();
                }

                this.currentSoundId = var0;
            } catch (Exception var4) {
                this.currentSoundId = -1;

                try {
                    var1.close();
                } catch (IOException var5) {
                    var5.printStackTrace();
                }

                new StringBuffer().append("c create ").append(var4.toString());
                var4.printStackTrace();
            }
        }
    }

    private void playSound(int var0) {
        if (player != null) {
            if ((var0 >= 8 || this.currentSoundId == var0) && player.getState() == 400) {
                return;
            }

            this.closePlayer();
        }

        if (this.currentSoundId == var0) {
            if (player != null) {
                try {
                    player.start();
                    return;
                } catch (Exception var1) {
                    new StringBuffer().append("p playsame ").append(var1.toString());
                    return;
                }
            }
        } else {
            this.createAndStartPlayer(var0);
        }
    }

    private void handlePlayCommand(int var0, int var1) {
        this.playSound(var0);
    }

//#endif
    public static boolean isPlaying() {
//#if CFG_screenHeight_360
        return u_player_a != null && u_player_a.getState() == 400;
//#else
        return player != null && player.getState() == 400;
//#endif
    }

    public static byte formatForId(int var0) {
        int var1;
//#if DEV_F480 || DEV_KU990 || DEV_S40V51MB
        return (byte)(var1 = var0 >= 12 ? 1 : 0);
//#elif DEV_V8
        return (byte)(var1 = var0 >= -1 ? 1 : 0);
//#elif DEV_Z140V
        return (byte)(var1 = var0 >= 10 ? 1 : 0);
//#else
        return (byte)(var1 = var0 >= 8 ? 1 : 0);
//#endif
    }

    private void closePlayer() {
//#if CFG_screenHeight_360
        if (u_player_a == null) {
            this.u_i_a = -1;
//#else
        if (player == null) {
            this.currentSoundId = -1;
//#endif
        } else {
//#if CFG_screenHeight_360
            if (u_player_a.getState() == 400) {
//#else
            if (player.getState() == 400) {
//#endif
                try {
//#if CFG_screenHeight_360
                    u_player_a.stop();
//#else
                    player.stop();
//#endif
                } catch (Exception var0) {
                    new StringBuffer().append("s stop ").append(var0.toString());
                }
            }

            try {
//#if CFG_screenHeight_360
                u_player_a.close();
//#else
                player.close();
//#endif
            } catch (Exception var1) {
                new StringBuffer().append("s close ").append(var1.toString());
            }

//#if CFG_screenHeight_360
            u_player_a = null;
            this.u_i_a = -1;
//#else
            player = null;
            this.currentSoundId = -1;
//#endif
        }
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_ZV10
    }

//#elif DEV_KU990
    }

    private void km_d_546() {
        this.closePlayer();
    }

//#elif DEV_Z140V
    }

    public final void um_a_65() {
        this.closePlayer();
    }

//#else
    }

    private void handleStopCommand() {
        this.closePlayer();
    }

//#endif
    public final void run() {
        try {
//#if CFG_useCallSerially
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_279();
                Thread.sleep(pollIntervalMs);
//#elif DEV_S40V6C300 || DEV_ZV10
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_281();
                Thread.sleep(pollIntervalMs);
//#elif DEV_GS290 || DEV_KP500
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_296();
                Thread.sleep(pollIntervalMs);
//#elif DEV_KE970
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_275();
                Thread.sleep(pollIntervalMs);
//#elif DEV_KM900
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_299();
                Thread.sleep(pollIntervalMs);
//#elif DEV_KS360
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_276();
                Thread.sleep(pollIntervalMs);
//#elif DEV_V8
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_273();
                Thread.sleep(pollIntervalMs);
//#elif DEV_GTM8800
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_301();
                Thread.sleep(pollIntervalMs);
//#elif DEV_SGHI900
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_295();
                Thread.sleep(pollIntervalMs);
//#elif DEV_F480 || DEV_S8000 || DEV_X1
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_298();
                Thread.sleep(pollIntervalMs);
//#elif DEV_Z140V
            while (Thread.currentThread() == this.workerThread) {
                this.um_c_260();
                Thread.sleep(pollIntervalMs);
//#elif DEV_C702
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_277();
                Thread.sleep(pollIntervalMs);
//#elif DEV_KURARA
            while (Thread.currentThread() == this.u_thread_a) {
                this.um_d_296();
                Thread.sleep(5L);
//#elif DEV_P100
            while (Thread.currentThread() == this.u_thread_a) {
                this.um_d_297();
                Thread.sleep(5L);
//#else
            while (Thread.currentThread() == this.workerThread) {
                this.processCommands();
                Thread.sleep(pollIntervalMs);
//#endif
            }
        } catch (Exception var0) {
            new StringBuffer().append("r updateImpl ").append(var0.toString());
        }
    }

//#if DEV_S40V3A || DEV_S40V5600KB
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_279();
        }
    }

    private synchronized void um_d_279() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_S40V51MB
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_279();
        }
    }

    private synchronized void um_d_279() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 12 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_S40V6C300 || DEV_ZV10
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_281();
        }
    }

    private synchronized void um_d_281() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_KU990
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.processCommands();
        }
    }

    private synchronized void processCommands() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    this.handlePlayCommand(this.commandQueue[var0][1], this.commandQueue[var0][2]);
                    break;
                case 2:
                    this.km_d_546();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean var2) {
        if (this.queuedCommandCount < 8) {
            int var3 = this.queuedCommandCount++;
            this.commandQueue[var3][0] = 1;
            this.commandQueue[var3][1] = var0;
            this.commandQueue[var3][2] = var1;
            this.commandQueue[var3][3] = var2 ? 1 : 0;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_GS290 || DEV_KP500
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_296();
        }
    }

    private synchronized void um_d_296() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_KE970
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_275();
        }
    }

    private synchronized void um_d_275() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_KM900
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_299();
        }
    }

    private synchronized void um_d_299() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_KS360
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_276();
        }
    }

    private synchronized void um_d_276() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_V8
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_273();
        }
    }

    private synchronized void um_d_273() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= -1 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_GTM8800
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_301();
        }
    }

    private synchronized void um_d_301() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_SGHI900
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_295();
        }
    }

    private synchronized void um_d_295() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_S8000
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_298();
        }
    }

    private synchronized void um_d_298() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 7 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_F480
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_298();
        }
    }

    private synchronized void um_d_298() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 12 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_Z140V
    private synchronized void um_c_260() {
        this.queuedCommandCount = 0;
//#elif DEV_C702
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_277();
        }
    }

    private synchronized void um_d_277() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.queuedCommandCount < 8) {
            var2 = this.queuedCommandCount++;
            this.commandQueue[var2][0] = 1;
            this.commandQueue[var2][1] = var0;
            this.commandQueue[var2][2] = var1;
            this.commandQueue[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#elif DEV_KURARA
    public final void updateWithoutThread() {
        if (this.u_thread_a == null) {
            this.um_d_296();
        }
    }

    private synchronized void um_d_296() {
        for (int var0 = 0; var0 < this.u_i_b; var0++) {
            switch (this.u_aai_a[var0][0]) {
                case 1:
                    int var1 = this.u_aai_a[var0][1];
                    int var2 = this.u_aai_a[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (u_player_a != null) {
                        if ((var3 >= 7 || var4.u_i_a == var3) && u_player_a.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.u_i_a == var3) {
                        if (u_player_a != null) {
                            try {
                                u_player_a.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (u_aab_a[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(u_aab_a[var3]);
                                if (u_aab_a[var3] != null) {
                                    switch (u_ab_a[var3]) {
                                        case 0:
                                            u_player_a = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            u_player_a = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (u_player_a != null) {
                                        try {
                                            u_player_a.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            u_player_a.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        u_player_a.start();
                                    }

                                    var7.close();
                                }

                                var6.u_i_a = var3;
                            } catch (Exception var10) {
                                var6.u_i_a = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.u_i_b = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.u_i_b < 8) {
            var2 = this.u_i_b++;
            this.u_aai_a[var2][0] = 1;
            this.u_aai_a[var2][1] = var0;
            this.u_aai_a[var2][2] = var1;
            this.u_aai_a[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.u_i_b < 8) {
            int var0 = this.u_i_b++;
            this.u_aai_a[var0][0] = 2;
        }
//#elif DEV_P100
    public final void updateWithoutThread() {
        if (this.u_thread_a == null) {
            this.um_d_297();
        }
    }

    private synchronized void um_d_297() {
        for (int var0 = 0; var0 < this.u_i_b; var0++) {
            switch (this.u_aai_a[var0][0]) {
                case 1:
                    int var1 = this.u_aai_a[var0][1];
                    int var2 = this.u_aai_a[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (u_player_a != null) {
                        if ((var3 >= 7 || var4.u_i_a == var3) && u_player_a.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.u_i_a == var3) {
                        if (u_player_a != null) {
                            try {
                                u_player_a.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (u_aab_a[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(u_aab_a[var3]);
                                if (u_aab_a[var3] != null) {
                                    switch (u_ab_a[var3]) {
                                        case 0:
                                            u_player_a = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            u_player_a = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (u_player_a != null) {
                                        try {
                                            u_player_a.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            u_player_a.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        u_player_a.start();
                                    }

                                    var7.close();
                                }

                                var6.u_i_a = var3;
                            } catch (Exception var10) {
                                var6.u_i_a = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.u_i_b = 0;
    }

    public final synchronized void km_a_146(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        if (this.u_i_b < 8) {
            var2 = this.u_i_b++;
            this.u_aai_a[var2][0] = 1;
            this.u_aai_a[var2][1] = var0;
            this.u_aai_a[var2][2] = var1;
            this.u_aai_a[var2][3] = 1;
        }
    }

    public final synchronized void queueStop() {
        if (this.u_i_b < 8) {
            int var0 = this.u_i_b++;
            this.u_aai_a[var0][0] = 2;
        }
//#elif DEV_X1
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.um_d_298();
        }
    }

    private synchronized void um_d_298() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    int var1 = this.commandQueue[var0][1];
                    int var2 = this.commandQueue[var0][2];
                    int var3 = var1;
                    var3 = var3;
                    SimpleAudioPlayer var4 = this;
                    if (player != null) {
                        if ((var3 >= 8 || var4.currentSoundId == var3) && player.getState() == 400) {
                            break;
                        }

                        var4.closePlayer();
                    }

                    if (var4.currentSoundId == var3) {
                        if (player != null) {
                            try {
                                player.start();
                            } catch (Exception var5) {
                                new StringBuffer().append("p playsame ").append(var5.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream var7 = null;
                        if (soundData[var3] != null) {
                            try {
                                var7 = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(var7, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(var7, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception var8) {
                                            new StringBuffer().append("c realize ").append(var8.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception var9) {
                                            new StringBuffer().append("c prefetch ").append(var9.toString());
                                        }

                                        player.start();
                                    }

                                    var7.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception var10) {
                                var6.currentSoundId = -1;

                                try {
                                    var7.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(var10.toString());
                                var10.printStackTrace();
                            }
                        }
                    }
                    break;
                case 2:
                    this.closePlayer();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#else
    public final void updateWithoutThread() {
        if (this.workerThread == null) {
            this.processCommands();
        }
    }

    private synchronized void processCommands() {
        for (int var0 = 0; var0 < this.queuedCommandCount; var0++) {
            switch (this.commandQueue[var0][0]) {
                case 1:
                    this.handlePlayCommand(this.commandQueue[var0][1], this.commandQueue[var0][2]);
                    break;
                case 2:
                    this.handleStopCommand();
            }
        }

        this.queuedCommandCount = 0;
    }

    public final synchronized void queueStop() {
        if (this.queuedCommandCount < 8) {
            int var0 = this.queuedCommandCount++;
            this.commandQueue[var0][0] = 2;
        }
//#endif
    }
}
