interface TutorialMessageLayout {
    int BAR_WIDTH = DeviceConfig.screenWidth;
    int BAR_HEIGHT = 145 * DeviceConfig.screenHeight / 320;
    int DONE_TEXT_X = DeviceConfig.screenWidth >> 1;
    int DONE_TEXT_Y = 0 + BAR_HEIGHT - 3;
    int MESSAGE_X = 120 * DeviceConfig.screenWidth / 240;
    int MESSAGE_Y = 3 * DeviceConfig.screenWidth / 240;
    int MESSAGE_WRAP_WIDTH = DeviceConfig.screenWidth - 40;
    int MAYBE_TEXT_AREA_HEIGHT = BAR_HEIGHT - 25;
}
