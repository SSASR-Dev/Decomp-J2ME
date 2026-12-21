interface CameraHorizonPresets {
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KU990 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_SGHI900 || DEV_V8 || DEV_X1
    int MODE0_VALUE = DeviceConfig.screenHeight - 120;
    int MODE1_VALUE = DeviceConfig.screenHeight - 110;
    int MODE2_VALUE = DeviceConfig.screenHeight - 90;
    int MODE3_VALUE = DeviceConfig.screenHeight - 120;
//#elif CFG_spriteScratchBufferSize_80100
    int MODE0_VALUE = DeviceConfig.screenHeight - 120 - 50 - 55 + 32;
    int MODE1_VALUE = DeviceConfig.screenHeight - 110 - 50 - 55 + 32;
    int MODE2_VALUE = DeviceConfig.screenHeight - 100 - 55 + 32;
    int MODE3_VALUE = DeviceConfig.screenHeight - 120;
//#else
    int MODE0_VALUE = DeviceConfig.screenHeight - 120 * DeviceConfig.screenHeight / 320;
    int MODE1_VALUE = DeviceConfig.screenHeight - 110 * DeviceConfig.screenHeight / 320;
    int MODE2_VALUE = DeviceConfig.screenHeight - 90 * DeviceConfig.screenHeight / 320;
    int MODE3_VALUE = DeviceConfig.screenHeight - 120 * DeviceConfig.screenHeight / 320;
//#endif
}
