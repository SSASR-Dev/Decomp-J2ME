import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

public final class SimpleAudioPlayer implements Runnable {
    private static byte[][] u_aab_a;
    private static byte[] u_ab_a;
    private static Player u_player_a;
    private Thread u_thread_a;
    private int[][] u_aai_a;
    private int u_i_b;
    public int u_i_a = -1;

    public SimpleAudioPlayer(int var0, boolean var1) {
        u_aab_a = new byte[23][];
        u_ab_a = new byte[23];
        this.u_aai_a = new int[8][4];
        this.u_thread_a = new Thread(this);
        this.u_thread_a.start();
    }

    public static void setSoundData(int var0, byte[] bytes, byte var2) {
        if (bytes != null && (var2 == 0 || var2 == 1)) {
            u_aab_a[var0] = bytes;
            u_ab_a[var0] = var2;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static boolean isPlaying() {
        return u_player_a != null && u_player_a.getState() == 400;
    }

    public static byte formatForId(int var0) {
        int var1;
        return (byte)(var1 = var0 >= 8 ? 1 : 0);
    }

    private void closePlayer() {
        if (u_player_a == null) {
            this.u_i_a = -1;
        } else {
            if (u_player_a.getState() == 400) {
                try {
                    u_player_a.stop();
                } catch (Exception e) {
                    new StringBuffer().append("s stop ").append(e.toString());
                }
            }

            try {
                u_player_a.close();
            } catch (Exception e2) {
                new StringBuffer().append("s close ").append(e2.toString());
            }

            u_player_a = null;
            this.u_i_a = -1;
        }
    }

    public final void run() {
        try {
            while (Thread.currentThread() == this.u_thread_a) {
                this.um_d_296();
                Thread.sleep(5L);
            }
        } catch (Exception e) {
            new StringBuffer().append("r updateImpl ").append(e.toString());
        }
    }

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
                            } catch (Exception e) {
                                new StringBuffer().append("p playsame ").append(e.toString());
                            }
                        }
                    } else {
                        var3 = var3;
                        SimpleAudioPlayer var6 = var4;
                        ByteArrayInputStream in = null;
                        if (u_aab_a[var3] != null) {
                            try {
                                in = new ByteArrayInputStream(u_aab_a[var3]);
                                if (u_aab_a[var3] != null) {
                                    switch (u_ab_a[var3]) {
                                        case 0:
                                            u_player_a = Manager.createPlayer(in, "audio/midi");
                                            break;
                                        case 1:
                                            u_player_a = Manager.createPlayer(in, "audio/x-wav");
                                    }

                                    if (u_player_a != null) {
                                        try {
                                            u_player_a.realize();
                                        } catch (Exception e2) {
                                            new StringBuffer().append("c realize ").append(e2.toString());
                                        }

                                        try {
                                            u_player_a.prefetch();
                                        } catch (Exception e3) {
                                            new StringBuffer().append("c prefetch ").append(e3.toString());
                                        }

                                        u_player_a.start();
                                    }

                                    in.close();
                                }

                                var6.u_i_a = var3;
                            } catch (Exception e4) {
                                var6.u_i_a = -1;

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
    }
}
