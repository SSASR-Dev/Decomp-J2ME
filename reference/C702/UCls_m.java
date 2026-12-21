public final class UCls_m {
    int u_i_a;
    int u_i_b;
    private boolean u_z_c;
    int u_i_c;
    private boolean u_z_d;
    private int u_i_d;
    private int u_i_e;
    private int u_i_f;
    private int u_i_g;
    private int u_i_h;
    boolean u_z_a;
    boolean u_z_b;

    public UCls_m(boolean var0) {
        this.u_z_a = true;
        this.u_i_a = -1;
        this.u_i_b = -1;
        this.u_i_c = 0;
        this.u_z_d = false;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.u_i_f = 0;
        this.u_i_h = 0;
        this.u_z_b = false;
        this.u_z_c = false;
    }

    public UCls_m(int var0, int var1, int var2, int var3, boolean var4) {
        this.u_z_a = false;
        this.u_i_a = var0;
        this.u_i_b = var1;
        this.u_i_c = 0;
        this.u_z_d = false;
        this.u_i_d = -1;
        this.u_i_e = 0;
        this.u_i_f = var2;
        this.u_i_g = 1;
        if (this.u_i_g == 0) {
            this.u_i_g = 1;
        }

        this.u_i_h = this.u_i_g;
        this.u_z_b = false;
        this.u_z_c = false;
    }

    public final void um_a_83(int var0, int var1, int var2, int var3) {
        this.u_z_a = false;
        this.u_z_b = true;
        this.u_i_a = var0;
        this.u_i_b = var1;
        this.u_i_e = 0;
        this.u_i_f = var2;
        this.u_i_g = var3;
        if (this.u_i_g == 0) {
            this.u_i_g = 1;
        }

        this.u_i_h = this.u_i_g;
    }

    public final void um_a_71(int var0) {
        if (!this.u_z_a) {
            this.u_i_e += var0;
            if (this.u_i_e > this.u_i_f && this.u_i_h > 1) {
                this.u_i_e = this.u_i_e - this.u_i_f;
                this.u_i_h--;
                return;
            }

            if (this.u_i_e > this.u_i_f && this.u_i_h == 1) {
                this.um_a_63();
                return;
            }

            if (this.u_i_e > this.u_i_f && this.u_i_h == -1) {
                this.u_i_e = this.u_i_e - this.u_i_f;
            }
        }
    }

    public final void um_b_234(int var0, int var1, int var2, int var3) {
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
            UCls_c.um_a_120(this.u_i_c, false, this.u_i_d);
            UCls_c.um_a_94(this.u_i_a, this.u_i_b, var2, var0, var1, var3, this.u_i_e, this.u_i_f, this.u_z_c, var6, 255);
            UCls_c.um_a_63();
        }
    }

    public final void um_a_63() {
        this.u_z_a = true;
        this.u_i_e = 0;
    }

    public final void um_b_221() {
        this.u_z_a = false;
        this.u_i_e = 0;
        this.u_i_h = this.u_i_g;
    }
}
