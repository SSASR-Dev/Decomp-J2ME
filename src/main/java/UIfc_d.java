//#if DEV_KE970 || DEV_KM900 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
interface UIfc_d {
//#if DEV_KM900
    int u_i_a = DeviceConfig.screenHeight - 24;
    int u_i_b = DeviceConfig.screenHeight - 18;
    int u_i_c = DeviceConfig.screenWidth;
    int u_i_d = DeviceConfig.screenHeight - 20;
//#elif DEV_SGHI900
    int u_i_a = DeviceConfig.screenHeight - 34 - 10;
    int u_i_b = DeviceConfig.screenHeight - 18 - 10 - 10;
    int u_i_c = DeviceConfig.screenWidth;
    int u_i_d = DeviceConfig.screenHeight - 20 - 10 - 10;
//#elif CFG_spriteScratchBufferSize_80100
    int u_i_a = DeviceConfig.screenWidth;
//#elif DEV_X1
    int u_i_a = DeviceConfig.screenHeight - 54;
    int u_i_b = DeviceConfig.screenHeight - 33;
    int u_i_c = DeviceConfig.screenWidth;
    int u_i_d = DeviceConfig.screenHeight - 36;
//#else
    int u_i_a = DeviceConfig.screenHeight - 19;
    int u_i_b = DeviceConfig.screenHeight - 15;
    int u_i_c = DeviceConfig.screenHeight - 17;
//#endif
}

//#endif