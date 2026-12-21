//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
interface SaveRecordLayout {
    int NEW_CUP_FLAGS_OFFSET = 47 + (RacingGame.cupMedalFlags.length << 2);
    int VIBRATION_FLAG_OFFSET = NEW_CUP_FLAGS_OFFSET + 4;
    int RECORD_SIZE = VIBRATION_FLAG_OFFSET + 1;
}

//#endif