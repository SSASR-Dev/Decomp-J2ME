interface RaceHudLayout {
    int u_i_a = -GameEngine.ANGLE_270;
    int u_i_b = DeviceConfig.screenWidth >> 1;
    int u_i_c = DeviceConfig.screenWidth - 40;
    int u_i_d = u_i_b - (u_i_c >> 1);
    int u_i_e = RacingGame.milliToFixed(200);
    int u_i_f = RacingGame.milliToFixed(4000);
    int u_i_g = GameEngine.canvasWidth >> 1;
    int u_i_h = GameEngine.canvasHeight >> 1;
    int LOSE_PICTURE_X = GameEngine.canvasWidth >> 1;
    int LOSE_PICTURE_Y = GameEngine.canvasHeight >> 1;
    int u_i_k = DeviceConfig.screenWidth >> 1;
}
