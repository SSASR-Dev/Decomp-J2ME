interface RaceHudLayout {
    int u_i_a = -GameEngine.ANGLE_270;
    int u_i_b = DeviceConfig.screenWidth >> 1;
    int u_i_c = DeviceConfig.screenWidth - 40;
    int u_i_d = u_i_b - (u_i_c >> 1);
    int u_i_e = RacingGame.milliToFixed(200);
    int u_i_f = RacingGame.milliToFixed(4000);
    int k_i_h = 120 * DeviceConfig.screenWidth / 240;
    int k_i_i = 170 * DeviceConfig.screenHeight / 320;
    int k_i_j = DeviceConfig.screenWidth >> 1;
    int k_i_k = DeviceConfig.screenHeight >> 1;
    int LOSE_PICTURE_X = DeviceConfig.screenWidth >> 1;
    int LOSE_PICTURE_Y = DeviceConfig.screenHeight >> 1;
}
