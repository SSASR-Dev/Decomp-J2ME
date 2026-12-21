//#if DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
interface UIfc_x {
    int u_i_a = 70 * DeviceConfig.screenHeight / 320;
//#if CFG_screenHeight_360
    int u_i_b = DeviceConfig.screenHeight - 50;
    int u_i_c = 176 * DeviceConfig.screenWidth / 240;
    int u_i_d = 230 * DeviceConfig.screenHeight / 320;
    int u_i_e = 35 * DeviceConfig.screenHeight / 320;
//#else
    int u_i_b = DeviceConfig.screenHeight - 30;
//#endif
}

//#endif