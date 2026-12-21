interface RaceHudLayout {
    int ITEM_BOX_X = 28 * DeviceConfig.screenWidth / 240;
    int ITEM_BOX_Y = 63 * DeviceConfig.screenHeight / 320;
    int RING_METER_Y_RACING = DeviceConfig.screenHeight - 28;
    int RING_METER_Y_DEFAULT = DeviceConfig.screenHeight - 38;
    int UNUSED_NEGATIVE_FS = -GameEngine.ANGLE_270;
    int UNUSED_CENTER_X = DeviceConfig.screenWidth >> 1;
    int UNUSED_WIDTH = DeviceConfig.screenWidth - 40;
    int UNUSED_LEFT = UNUSED_CENTER_X - (UNUSED_WIDTH >> 1);
    int TIMER_BLINK_PERIOD = RacingGame.milliToFixed(200);
    int LAP_TIME_FLASH_DURATION = RacingGame.milliToFixed(4000);
    int COUNTDOWN_NUMBER_Y = 140 * DeviceConfig.screenHeight / 320;
    int OVERLAY_SPRITE_X = DeviceConfig.screenWidth >> 1;
    int OVERLAY_SPRITE_Y = DeviceConfig.screenHeight >> 1;
    int LOSE_PICTURE_X = DeviceConfig.screenWidth >> 1;
    int LOSE_PICTURE_Y = DeviceConfig.screenHeight >> 1;
    int MEDAL_ICON_X = 115 * DeviceConfig.screenWidth / 240;
    int MEDAL_ROW_TOP = 10 * DeviceConfig.screenHeight / 320;
    int MEDAL_TEXT_OFFSET = 18 * DeviceConfig.screenWidth / 240;
    int MEDAL_ROW_PITCH = 20 * DeviceConfig.screenHeight / 320;
    int TIMER_BOX_X = 70 * DeviceConfig.screenWidth / 240;
    int TIMER_BOX_Y = 130 * DeviceConfig.screenHeight / 320;
    int TIMER_SECONDS_OFFSET = 15 * DeviceConfig.screenWidth / 240;
    int TIMER_FRACTION_OFFSET = 63 * DeviceConfig.screenWidth / 240;
    int TRAFFIC_LIGHT_X = (DeviceConfig.screenWidth >> 1) - 16;
}
