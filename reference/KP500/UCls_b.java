public final class UCls_b {
    private int u_i_d;
    private int u_i_e;
    private boolean u_z_b;
    private int u_i_f;
    private boolean u_z_c;
    private int u_i_g;
    int u_i_a;
    private int u_i_h;
    int u_i_b;
    int u_i_c;
    boolean u_z_a = true;

    public UCls_b(boolean var0) {
        this.u_i_d = -1;
        this.u_i_e = -1;
        this.u_i_f = 0;
        this.u_z_c = false;
        this.u_i_g = -1;
        this.u_i_a = 0;
        this.u_i_h = 0;
        this.u_i_c = 0;
        this.u_z_b = false;
    }

    public final void um_a_83(int var0, int var1, int var2, int var3) {
        this.u_z_a = false;
        this.u_i_d = var0;
        this.u_i_e = var1;
        this.u_i_a = 0;
        this.u_i_h = var2;
        this.u_i_b = -1;
        if (this.u_i_b == 0) {
            this.u_i_b = 1;
        }

        this.u_i_c = this.u_i_b;
    }

    public final void um_a_70(int var0) {
        if (!this.u_z_a) {
            this.u_i_a += var0;
            if (this.u_i_a > this.u_i_h && this.u_i_c > 1) {
                this.u_i_a = this.u_i_a - this.u_i_h;
                this.u_i_c--;
                return;
            }

            if (this.u_i_a > this.u_i_h && this.u_i_c == 1) {
                UCls_b var1;
                (var1 = this).u_z_a = true;
                var1.u_i_a = 0;
                return;
            }

            if (this.u_i_a > this.u_i_h && this.u_i_c == -1) {
                this.u_i_a = this.u_i_a - this.u_i_h;
            }
        }
    }

    public final void um_b_251(int var0, int var1, int var2, int var3) {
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
        if (!this.u_z_a) {
            UCls_v.um_a_120(0, false, this.u_i_g);
            UCls_v.um_a_93(this.u_i_d, this.u_i_e, var2, var0, var1, var3, this.u_i_a, this.u_i_h, this.u_z_b, var6);
            UCls_v.um_b_238();
        }
    }
}
