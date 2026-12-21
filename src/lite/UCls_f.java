final class UCls_f {
    int u_i_a_f;
    int u_i_b_f;
    UCls_a u_oa_a_f;
    int u_i_c_f;
    int u_i_d_f;
    int u_i_e_f;
    boolean u_z_a_f = true;
    boolean u_z_b_f;
    UCls_f u_of_a;

    UCls_f() {
    }

    UCls_f(UCls_a var0, int var1, int var2, UCls_f var3) {
        this();
//#if DEV_K750 || DEV_U8330 || DEV_U8360 || DEV_U880
        this.u_i_a_f = 22528;
        this.u_i_b_f = 28160;
//#elif DEV_S60V2
        this.u_i_a_f = 22528;
        this.u_i_b_f = 26624;
//#elif DEV_L6
        this.u_i_a_f = 16384;
        this.u_i_b_f = 18944;
//#elif DEV_S40V2AN5200 || DEV_SGHE250 || DEV_SGHJ700
        this.u_i_a_f = 16384;
        this.u_i_b_f = 20480;
//#elif DEV_S40V3
        this.u_i_a_f = 26624;
        this.u_i_b_f = 26624;
//#elif DEV_D900 || DEV_S40V3AN5000D || DEV_U600
        this.u_i_a_f = 30720;
        this.u_i_b_f = 160 << 8;
//#elif DEV_V3X
        this.u_i_a_f = 30720;
        this.u_i_b_f = 150 << 8;
//#else
        this.u_i_a_f = 22528;
        this.u_i_b_f = 26112;
//#endif
        this.u_oa_a_f = var0;
        this.u_of_a = null;
    }
}
