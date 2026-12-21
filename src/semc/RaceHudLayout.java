interface RaceHudLayout {
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int u_i_a_l = -GameEngine.ANGLE_270;
    int u_i_b_l = 120;
    int u_i_c_l = 200;
    int u_i_d_l = u_i_b_l - (u_i_c_l >> 1);
    int u_i_e_l = RacingGame.um_m_350(200);
    int u_i_f_l = RacingGame.um_m_350(4000);
    int u_i_g_l = GameEngine.canvasWidth >> 1;
    int u_i_h_l = GameEngine.canvasHeight >> 1;
//#elif DEV_K850I_600KB
    int u_i_a_g = -GameEngine.ANGLE_270;
    int u_i_b_g = 120;
    int u_i_c_g = 200;
    int u_i_d_g = u_i_b_g - (u_i_c_g >> 1);
    int u_i_e_g = RacingGame.um_m_351(200);
    int u_i_f_g = RacingGame.um_m_351(4000);
    int u_i_g_g = GameEngine.canvasWidth >> 1;
    int u_i_h_g = GameEngine.canvasHeight >> 1;
//#else
    int u_i_a_g = -GameEngine.ANGLE_270;
    int u_i_b_g = 120;
    int u_i_c_g = 200;
    int u_i_d_g = u_i_b_g - (u_i_c_g >> 1);
    int u_i_e_g = RacingGame.um_m_349(200);
    int u_i_f_g = RacingGame.um_m_349(4000);
    int u_i_g_g = GameEngine.canvasWidth >> 1;
    int u_i_h_g = GameEngine.canvasHeight >> 1;
//#endif
    int LOSE_PICTURE_X = GameEngine.canvasWidth >> 1;
    int LOSE_PICTURE_Y = GameEngine.canvasHeight >> 1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int u_i_k_l = 120;
//#else
    int u_i_k_g = 120;
//#endif
}
