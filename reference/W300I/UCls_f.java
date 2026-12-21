import javax.microedition.lcdui.Graphics;

final class UCls_f {
    int u_i_a_f;
    int u_i_b_f;
    int u_i_c_f;
    AnimatedSprite u_oa_a_f;
    int u_i_d_f;
    int u_i_e_f;
    int u_i_f_f;
    boolean u_z_a_f = true;
    boolean u_z_b_f;
    UCls_f u_of_a;

    UCls_f() {
    }

    UCls_f(AnimatedSprite sprite, int var1, int var2, UCls_f var3) {
        this();
        this.u_i_a_f = var1 << 8;
        this.u_i_b_f = var2 << 8;
        this.u_oa_a_f = sprite;
        this.u_of_a = var3;
    }

    final void um_a_55(int var0) {
        this.um_a_59(var0, -1);
    }

    private void um_a_59(int var0, int var1) {
        this.u_i_d_f = var0;
        this.u_i_e_f = 0;
        this.u_i_f_f = this.u_oa_a_f.um_a_58(this.u_i_d_f, this.u_i_e_f);
        this.u_z_b_f = var1 > 0;
        this.u_z_a_f = false;
    }

    final void um_a_49() {
        if (this.u_i_d_f >= 0) {
            this.um_a_114(RacingGame.u_graphics_a);
        }
    }

    private void um_a_114(Graphics g) {
        if (this.u_oa_a_f != null) {
            int var1 = this.u_i_a_f;
            int var2 = this.u_i_b_f;

            for (UCls_f var3 = this.u_of_a; var3 != null; var3 = var3.u_of_a) {
                var1 += var3.u_i_a_f;
                var2 += var3.u_i_b_f;
            }

            if (this.u_i_f_f >= 0) {
                this.u_oa_a_f.um_a_116(g, this.u_i_d_f, this.u_i_e_f, var1, var2, this.u_i_c_f);
            } else if (this.u_i_d_f >= 0) {
                this.u_oa_a_f.um_b_214(g, this.u_i_d_f, var1, var2, this.u_i_c_f);
            } else {
                if (this.u_i_e_f >= 0) {
                    this.u_oa_a_f.um_a_115(g, this.u_i_e_f, var1, var2, this.u_i_c_f);
                }
            }
        }
    }

    final void um_b_195() {
        if (this.u_i_f_f >= 0) {
            int var0;
            if ((var0 = this.u_oa_a_f.um_a_58(this.u_i_d_f, this.u_i_e_f)) != 0) {
                this.u_i_f_f++;
                if (var0 <= this.u_i_f_f) {
                    this.u_i_f_f = 0;
                    this.u_i_e_f++;
                    if (this.u_i_e_f >= this.u_oa_a_f.um_a_52(this.u_i_d_f)) {
                        if (this.u_z_b_f) {
                            this.u_i_d_f = (short)(this.u_oa_a_f.um_a_52(this.u_i_d_f) - 1);
                            return;
                        }

                        this.u_i_e_f = 0;
                        this.u_z_a_f = true;
                    }
                }
            }
        }
    }
}
