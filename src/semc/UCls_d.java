//#if DEV_K800I_1MB || DEV_K800I_600KB || DEV_K850I_600KB
public final class UCls_d {
    private int u_i_d_d;
    private int u_i_e_d;
    private boolean u_z_b_d;
    private int u_i_f_d;
    private boolean u_z_c_d;
    private int u_i_g_d;
    int u_i_a_d;
    private int u_i_h_d;
    int u_i_b_d;
    int u_i_c_d;
    boolean u_z_a_d = true;

    public UCls_d(boolean var0) {
        this.u_i_d_d = -1;
        this.u_i_e_d = -1;
        this.u_i_f_d = 0;
        this.u_z_c_d = false;
        this.u_i_g_d = -1;
        this.u_i_a_d = 0;
        this.u_i_h_d = 0;
        this.u_i_c_d = 0;
        this.u_z_b_d = false;
    }

    public final void um_a_86(int var0, int var1, int var2, int var3) {
        this.u_z_a_d = false;
        this.u_i_d_d = var0;
        this.u_i_e_d = var1;
        this.u_i_a_d = 0;
        this.u_i_h_d = var2;
        this.u_i_b_d = -1;
        if (this.u_i_b_d == 0) {
            this.u_i_b_d = 1;
        }

        this.u_i_c_d = this.u_i_b_d;
    }

    public final void um_a_74(int var0) {
        if (!this.u_z_a_d) {
            this.u_i_a_d += var0;
            if (this.u_i_a_d > this.u_i_h_d && this.u_i_c_d > 1) {
                this.u_i_a_d = this.u_i_a_d - this.u_i_h_d;
                this.u_i_c_d--;
                return;
            }

            if (this.u_i_a_d > this.u_i_h_d && this.u_i_c_d == 1) {
                UCls_d var1;
                (var1 = this).u_z_a_d = true;
                var1.u_i_a_d = 0;
                return;
            }

            if (this.u_i_a_d > this.u_i_h_d && this.u_i_c_d == -1) {
                this.u_i_a_d = this.u_i_a_d - this.u_i_h_d;
            }
        }
    }

    public final void um_b_232(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        short var5 = 255;
        boolean var6 = false;
        var3 = var3;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        if (!this.u_z_a_d) {
            UCls_j.um_a_123(0, false, this.u_i_g_d);
            UCls_j.um_a_95(this.u_i_d_d, this.u_i_e_d, var2, var0, var1, var3, this.u_i_a_d, this.u_i_h_d, this.u_z_b_d, var6);
            UCls_j.um_a_66();
        }
    }
}

//#endif