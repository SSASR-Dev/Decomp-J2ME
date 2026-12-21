//#if DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
interface UIfc_k {
//#if DEV_S40V6C300
    int u_i_a = -304 + DeviceConfig.screenWidth / 2;
    int u_i_b = u_i_a + DeviceConfig.screenWidth / 2;
    int u_i_c = u_i_b + DeviceConfig.screenWidth / 2;
    int u_i_d = u_i_c + DeviceConfig.screenWidth / 2;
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