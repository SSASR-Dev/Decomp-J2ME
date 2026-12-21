//#if DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
interface UIfc_h {
    int u_i_a = DeviceConfig.screenWidth >> 1;
    int u_i_b = DeviceConfig.screenWidth >> 1;
    int u_i_c = u_i_a + 7;
}

//#endif