interface ScreenLayout {
    int UNUSED_150_OF_240 = 150 * DeviceConfig.screenWidth / 240;
    int UNUSED_8_OF_320 = 8 * DeviceConfig.screenHeight / 320;
    int UNUSED_COPY_OF_A = UNUSED_150_OF_240;
    int UNUSED_35_OF_320 = 35 * DeviceConfig.screenHeight / 320;
    int UNUSED_47_OF_320 = 47 * DeviceConfig.screenHeight / 320;
    int UNUSED_208_OF_320 = 208 * DeviceConfig.screenHeight / 320;
    int POSITION_BADGE_X = 190 * DeviceConfig.screenWidth / 240;
    int POSITION_BADGE_Y_RACING = 304 * DeviceConfig.screenHeight / 320;
    int LAP_COUNTER_X = (DeviceConfig.screenWidth + 5) * DeviceConfig.screenWidth / 240;
    int LAP_COUNTER_Y = 75 * DeviceConfig.screenHeight / 320;
    int LAP_TEXT_OFFSET_Y = 160 * DeviceConfig.screenHeight / 320;
    int UNLOCK_TRACK_ICON_X = (DeviceConfig.screenWidth >> 1) - 36;
    int UNLOCK_DRIVER_ICON_X = 100 * DeviceConfig.screenWidth / 240;
    int UNLOCK_ICON_Y = 130 * DeviceConfig.screenHeight / 320;
    int RESULT_TEXT_OFFSET_Y = 87 * DeviceConfig.screenHeight / 320;
    int UNLOCK_TEXT_OFFSET_Y = 47 * DeviceConfig.screenHeight / 320;
    int BOTTOM_ROW_Y = DeviceConfig.screenHeight - 2;
    int PRESS_KEY_BOTTOM_OFFSET = DeviceConfig.screenHeight >> 3;
    int PORTRAIT_SPACING = 38 * DeviceConfig.screenWidth / 240;
    int HELP_SCROLL_RANGE = HelpLayout.TEXT_AREA_HEIGHT - 18;
}
