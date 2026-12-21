//#if CFG_supportsLiteralRunRleSpriteFormat
interface KIfc_u {
    int k_i_a = DeviceConfig.screenWidth;
    int k_i_b = DeviceConfig.screenWidth >> 1;
//#if DEV_GS290 || DEV_KP500
    int k_i_c = DeviceConfig.screenWidth >> 1;
    int k_i_d = DeviceConfig.screenWidth - 140;
//#elif DEV_KM900
    int k_i_c = DeviceConfig.screenWidth >> 1;
    int k_i_d = DeviceConfig.screenWidth - 100;
//#elif CFG_useShortModuleDimensions
    int k_i_c = DeviceConfig.screenWidth >> 1;
//#elif DEV_F480
//#else
    int k_i_c = DeviceConfig.screenWidth >> 1;
    int k_i_d = DeviceConfig.screenWidth - 130;
//#endif
}

//#endif