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
        soundData = new byte[var0][];
        soundFormat = new byte[var0];
        this.commandQueue = new int[8][4];
        if (var1) {
            this.workerThread = new Thread(this);
            this.workerThread.start();
        }
    }

    public static void setSoundData(int var0, byte[] bytes, byte var2) {
        if (bytes == null || var2 != 0 && var2 != 1) {
            throw new IllegalArgumentException();
        }

        soundData[var0] = bytes;
        soundFormat[var0] = var2;
    }

    private void createAndStartPlayer(int var0) {
        ByteArrayInputStream in = null;
        if (soundData[var0] != null) {
            try {
                in = new ByteArrayInputStream(soundData[var0]);
                if (soundData[var0] != null) {
                    switch (soundFormat[var0]) {
                        case 0:
                            player = Manager.createPlayer(in, "audio/midi");
                            break;
                        case 1:
                            player = Manager.createPlayer(in, "audio/x-wav");
                    }

                    if (player != null) {
                        try {
                            player.realize();
                        } catch (Exception e) {
                            new StringBuffer().append("c realize ").append(e.toString());
                        }

                        try {
                            player.prefetch();
                        } catch (Exception e2) {
                            new StringBuffer().append("c prefetch ").append(e2.toString());
                        }

                        player.start();
                    }

                    in.close();
                }

                this.currentSoundId = var0;
            } catch (Exception e3) {
                this.currentSoundId = -1;

                try {
                    in.close();
                } catch (IOException var5) {
                    var5.printStackTrace();
                }

                new StringBuffer().append("c create ").append(e3.toString());
                e3.printStackTrace();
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
                } catch (Exception e) {
                    new StringBuffer().append("p playsame ").append(e.toString());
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

    public static boolean isPlaying() {
        return player != null && player.getState() == 400;
    }

    public static byte formatForId(int var0) {
        int var1;
        return (byte)(var1 = var0 >= 12 ? 1 : 0);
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

    private void km_d_546() {
        this.closePlayer();
    }

    public final void run() {
        try {
            while (Thread.currentThread() == this.workerThread) {
                this.processCommands();
                Thread.sleep(pollIntervalMs);
            }
        } catch (Exception e) {
            new StringBuffer().append("r updateImpl ").append(e.toString());
        }
    }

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
    }
}
