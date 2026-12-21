interface RaceHudLayout {
    int u_i_a = DeviceConfig.screenHeight - 42;
    int u_i_b = DeviceConfig.screenHeight - 42;
    int u_i_c = -GameEngine.ANGLE_270;
    int u_i_d = DeviceConfig.screenWidth >> 1;
    int u_i_e = DeviceConfig.screenWidth - 40;
    int u_i_f = u_i_d - (u_i_e >> 1);
    int u_i_g = RacingGame.milliToFixed(200);
    int u_i_h = RacingGame.milliToFixed(4000);
    int u_i_i = DeviceConfig.screenWidth >> 1;
    int u_i_j = DeviceConfig.screenHeight >> 1;
    int LOSE_PICTURE_X = DeviceConfig.screenWidth >> 1;
    int LOSE_PICTURE_Y = DeviceConfig.screenHeight >> 1;
    int u_i_m = DeviceConfig.screenWidth >> 1;
}
