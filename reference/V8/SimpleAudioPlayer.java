import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

public final class SimpleAudioPlayer implements Runnable {
    private static final int pollIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private static byte[][] soundData;
    private static byte[] soundFormat;
    private static Player player;
    private Thread workerThread;
    private int[][] commandQueue;
    private int queuedCommandCount;
    public int currentSoundId = -1;

    public SimpleAudioPlayer(int var0, boolean var1) {
        soundData = new byte[23][];
        soundFormat = new byte[23];
        this.commandQueue = new int[8][4];
    }

    public static void setSoundData(int var0, byte[] bytes, byte var2) {
        if (bytes != null && (var2 == 0 || var2 == 1)) {
            soundData[var0] = bytes;
            soundFormat[var0] = var2;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static boolean isPlaying() {
        return player != null && player.getState() == 400;
    }

    public static byte formatForId(int var0) {
        int var1;
        return (byte)(var1 = var0 >= -1 ? 1 : 0);
    }

    private void closePlayer() {
        if (player == null) {
            this.currentSoundId = -1;
        } else {
            if (player.getState() == 400) {
                try {
                    player.stop();
                } catch (Exception e) {
                    new StringBuffer().append("s stop ").append(e.toString());
                }
            }

            try {
                player.close();
            } catch (Exception e2) {
                new StringBuffer().append("s close ").append(e2.toString());
            }

            player = null;
            this.currentSoundId = -1;
        }
    }

    public final void run() {
        try {
            while (Thread.currentThread() == this.workerThread) {
                this.um_d_273();
                Thread.sleep(pollIntervalMs);
            }
        } catch (Exception e) {
            new StringBuffer().append("r updateImpl ").append(e.toString());
        }
    }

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
                            } catch (Exception e) {
                                new StringBuffer().append("p playsame ").append(e.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream in = null;
                        if (soundData[var3] != null) {
                            try {
                                in = new ByteArrayInputStream(soundData[var3]);
                                if (soundData[var3] != null) {
                                    switch (soundFormat[var3]) {
                                        case 0:
                                            player = Manager.createPlayer(in, "audio/midi");
                                            break;
                                        case 1:
                                            player = Manager.createPlayer(in, "audio/x-wav");
                                    }

                                    if (player != null) {
                                        try {
                                            player.realize();
                                        } catch (Exception e2) {
                                            new StringBuffer().append("c realize ").append(e2.toString());
                                        }

                                        try {
                                            player.prefetch();
                                        } catch (Exception e3) {
                                            new StringBuffer().append("c prefetch ").append(e3.toString());
                                        }

                                        player.start();
                                    }

                                    in.close();
                                }

                                var6.currentSoundId = var3;
                            } catch (Exception e4) {
                                var6.currentSoundId = -1;

                                try {
                                    in.close();
                                } catch (IOException var11) {
                                    var11.printStackTrace();
                                }

                                new StringBuffer().append("c create ").append(e4.toString());
                                e4.printStackTrace();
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
    }
}
