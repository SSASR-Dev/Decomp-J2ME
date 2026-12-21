interface SaveRecordLayout {
    int NEW_CUP_FLAGS_OFFSET = 55 + RacingGame.cupMedalFlags.length * 4;
    int VIBRATION_FLAG_OFFSET = NEW_CUP_FLAGS_OFFSET + 4;
    int RECORD_SIZE = VIBRATION_FLAG_OFFSET + 1;
}
