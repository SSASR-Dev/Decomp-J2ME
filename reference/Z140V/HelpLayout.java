interface HelpLayout {
    int TEXT_CENTER_X = (DeviceConfig.screenWidth >> 1) - 2;
    int PAGE_COUNTER_X = DeviceConfig.screenWidth >> 1;
    int PAGE_COUNTER_Y = DeviceConfig.screenHeight - 11;
    int ICON_Y = DeviceConfig.screenHeight - 48;
    int TEXT_AREA_HEIGHT = ICON_Y - 40 - 8;
    int MAX_LINES_WITHOUT_SCROLL = TEXT_AREA_HEIGHT / 12;
    int SCROLLBAR_X_BASE = TEXT_CENTER_X + 7;
    int SCROLLBAR_HEIGHT = TEXT_AREA_HEIGHT;
}
