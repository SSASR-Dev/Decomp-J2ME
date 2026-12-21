//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KU990 || DEV_S8000 || DEV_SGHI900 || DEV_X1
interface KIfc_r {
//#if DEV_F480 || DEV_SGHI900
    int k_i_a = 150 * DeviceConfig.screenWidth / 240;
    int k_i_fb = 8 * DeviceConfig.screenHeight / 320;
    int k_i_fc = k_i_a;
    int k_i_fd = 35 * DeviceConfig.screenHeight / 320;
    int k_i_fe = DeviceConfig.screenWidth - 80 * DeviceConfig.screenWidth / 240;
    int k_i_ff = DeviceConfig.screenWidth >> 1;
    int k_i_fg = DeviceConfig.screenWidth / 2 - 48;
    int k_i_fh = 100 * DeviceConfig.screenWidth / 240;
    int k_i_fi = 47 * DeviceConfig.screenHeight / 320 + 10;
    int k_i_fj = DeviceConfig.screenHeight - 3;
    int k_i_fk = DeviceConfig.screenWidth / 2 + 40;
//#elif DEV_S8000
    int u_i_a = 150 * DeviceConfig.screenWidth / 240;
    int u_i_aI = 8 * DeviceConfig.screenHeight / 320;
    int u_i_aJ = u_i_a;
    int u_i_aK = 35 * DeviceConfig.screenHeight / 320;
    int u_i_aL = 47 * DeviceConfig.screenHeight / 320;
    int u_i_aM = 208 * DeviceConfig.screenHeight / 320;
    int u_i_aN = 80 * DeviceConfig.screenHeight / 320;
    int u_i_aO = DeviceConfig.screenHeight >> 2;
    int u_i_l = DeviceConfig.screenHeight - 3;
    int k_i_fk = 168 * DeviceConfig.screenWidth / 240;
    int u_i_n = 80 * DeviceConfig.screenWidth / 240 + 30 + 31;
    int u_i_o = 100 * DeviceConfig.screenWidth / 240;
    int u_i_p = 150 * DeviceConfig.screenHeight / 320 - 10;
    int u_i_aU = 87 * DeviceConfig.screenHeight / 320;
    int u_i_aV = 47 * DeviceConfig.screenHeight / 320 + 15;
//#elif DEV_X1
    int u_i_a = 150 * DeviceConfig.screenWidth / 240;
    int u_i_aF = 8 * DeviceConfig.screenHeight / 320;
    int u_i_aG = u_i_a;
    int u_i_aH = 35 * DeviceConfig.screenHeight / 320;
    int u_i_aI = 47 * DeviceConfig.screenHeight / 320;
    int u_i_aJ = 208 * DeviceConfig.screenHeight / 320;
    int u_i_aK = 80 * DeviceConfig.screenHeight / 320;
    int u_i_aL = DeviceConfig.screenHeight >> 2;
    int u_i_m = DeviceConfig.screenHeight - 3;
    int k_i_fk = 168 * DeviceConfig.screenWidth / 240;
    int u_i_o = 93 * DeviceConfig.screenHeight / 320;
    int u_i_p = 80 * DeviceConfig.screenWidth / 240 + 30 + 31;
    int u_i_q = 100 * DeviceConfig.screenWidth / 240;
    int u_i_aR = 150 * DeviceConfig.screenHeight / 320 - 10;
    int u_i_aS = 87 * DeviceConfig.screenHeight / 320;
    int u_i_aT = 47 * DeviceConfig.screenHeight / 320 + 15;
//#else
    int k_i_a = 150 * DeviceConfig.screenWidth / 240;
    int k_i_fb = 8 * DeviceConfig.screenHeight / 320;
    int k_i_fc = k_i_a;
    int k_i_fd = 35 * DeviceConfig.screenHeight / 320;
    int k_i_fe = DeviceConfig.screenWidth - 80 * DeviceConfig.screenWidth / 240;
    int k_i_ff = DeviceConfig.screenWidth >> 1;
    int k_i_fg = DeviceConfig.screenWidth / 2 - 48;
    int k_i_fh = 100 * DeviceConfig.screenWidth / 240;
    int k_i_fi = 47 * DeviceConfig.screenHeight / 320 + 10;
    int k_i_fj = DeviceConfig.screenHeight - 3;
    int k_i_fk = DeviceConfig.screenWidth / 2 + 40;
    int k_i_fl = DeviceConfig.screenHeight;
//#endif
}

//#endif