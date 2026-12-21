interface RaceHudLayout {
    int k_i_a = 260 * DeviceConfig.screenHeight / 320;
    int k_i_b = -GameEngine.ANGLE_270;
    int k_i_c = DeviceConfig.screenWidth >> 1;
    int k_i_d = DeviceConfig.screenWidth - 40;
    int k_i_e = k_i_c - (k_i_d >> 1);
    int k_i_f = RacingGame.milliToFixed(200);
    int k_i_g = RacingGame.milliToFixed(4000);
    int k_i_h = 120 * DeviceConfig.screenWidth / 240;
    int k_i_i = 170 * DeviceConfig.screenHeight / 320;
    int k_i_j = DeviceConfig.screenWidth >> 1;
    int k_i_k = DeviceConfig.screenHeight >> 1;
    int LOSE_PICTURE_X = DeviceConfig.screenWidth >> 1;
    int LOSE_PICTURE_Y = DeviceConfig.screenHeight >> 1;
}
