//#if CFG_screenHeight_304
interface UIfc_l {
    int CUP_TRACK1_X = DeviceConfig.screenWidth - 192 - 20 >> 1;
    int CUP_TRACK2_X = CUP_TRACK1_X + 96 + 20;
    int CUP_TRACK3_X = DeviceConfig.screenWidth - 96 >> 1;
    int u_i_d = -264 + DeviceConfig.screenWidth / 2;
    int u_i_e = u_i_d + DeviceConfig.screenWidth / 2;
    int u_i_f = u_i_e + DeviceConfig.screenWidth / 2;
    int u_i_g = u_i_f + DeviceConfig.screenWidth / 2;
}

//#endif