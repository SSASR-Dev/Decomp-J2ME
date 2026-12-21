//#if DEV_KM900 || DEV_S40V3A || DEV_S8000 || DEV_V8 || DEV_X1
interface UIfc_j {
//#if DEV_KM900
    int u_i_a = DeviceConfig.screenWidth >> 1;
    int u_i_b = DeviceConfig.screenWidth >> 1;
    int u_i_c = DeviceConfig.screenHeight - 15;
    int u_i_d = (DeviceConfig.screenWidth >> 1) - 18;
//#elif CFG_screenHeight_480
    int u_i_a = DeviceConfig.spriteScratchBufferSize / 240;
//#else
    int CUP_TRACK1_X = DeviceConfig.screenWidth - 192 - 20 >> 1;
    int CUP_TRACK2_X = CUP_TRACK1_X + 96 + 20;
    int CUP_TRACK3_X = DeviceConfig.screenWidth - 96 >> 1;
    int u_i_d = -264 + DeviceConfig.screenWidth / 2;
    int u_i_e = u_i_d + DeviceConfig.screenWidth / 2;
    int u_i_f = u_i_e + DeviceConfig.screenWidth / 2;
    int u_i_g = u_i_f + DeviceConfig.screenWidth / 2;
//#endif
}

//#endif