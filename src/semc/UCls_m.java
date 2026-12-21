//#if DEV_W910I_1MB || DEV_W910I_600KB
public final class UCls_m {
    private int u_i_d_m;
    private int u_i_e_m;
    private boolean u_z_b_m;
    private int u_i_f_m;
    private boolean u_z_c_m;
    private int u_i_g_m;
    int u_i_a_m;
    private int u_i_h_m;
    int u_i_b_m;
    int u_i_c_m;
    boolean u_z_a_m = true;

    public UCls_m(boolean var0) {
        this.u_i_d_m = -1;
        this.u_i_e_m = -1;
        this.u_i_f_m = 0;
        this.u_z_c_m = false;
        this.u_i_g_m = -1;
        this.u_i_a_m = 0;
        this.u_i_h_m = 0;
        this.u_i_c_m = 0;
        this.u_z_b_m = false;
    }

    public final void um_a_86(int var0, int var1, int var2, int var3) {
        this.u_z_a_m = false;
        this.u_i_d_m = var0;
        this.u_i_e_m = var1;
        this.u_i_a_m = 0;
        this.u_i_h_m = var2;
        this.u_i_b_m = -1;
        if (this.u_i_b_m == 0) {
            this.u_i_b_m = 1;
        }

        this.u_i_c_m = this.u_i_b_m;
    }

    public final void um_a_74(int var0) {
        if (!this.u_z_a_m) {
            this.u_i_a_m += var0;
            if (this.u_i_a_m > this.u_i_h_m && this.u_i_c_m > 1) {
                this.u_i_a_m = this.u_i_a_m - this.u_i_h_m;
                this.u_i_c_m--;
                return;
            }

            if (this.u_i_a_m > this.u_i_h_m && this.u_i_c_m == 1) {
                UCls_m var1;
                (var1 = this).u_z_a_m = true;
                var1.u_i_a_m = 0;
                return;
            }

            if (this.u_i_a_m > this.u_i_h_m && this.u_i_c_m == -1) {
                this.u_i_a_m = this.u_i_a_m - this.u_i_h_m;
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
        if (!this.u_z_a_m) {
            UCls_u.um_a_123(0, false, this.u_i_g_m);
            UCls_u.um_a_95(this.u_i_d_m, this.u_i_e_m, var2, var0, var1, var3, this.u_i_a_m, this.u_i_h_m, this.u_z_b_m, var6);
            UCls_u.um_a_66();
        }
    }
}

//#endif