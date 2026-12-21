interface RacerTuning {
    int SPRITE_STRAIGHT_VIEW_ANGLE = 12 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int LANDING_CONTROL_LOCK_TIME = RacingGame.milliToFixed(150);
    int WALL_CRASH_TIME = RacingGame.milliToFixed(1000);
    int HIT_RECOVERY_TIME = RacingGame.milliToFixed(800);
    int STUN_TIME = RacingGame.milliToFixed(8000);
    int BOOST_HIT_STATE_TIME = RacingGame.milliToFixed(4000);
//#if DEV_C702 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
    int k_i_g = RacingGame.milliToFixed(300);
    int k_i_h = RacingGame.milliToFixed(400);
    int k_i_i = RacingGame.milliToFixed(800);
    int k_i_j = RacingGame.kmhToFixedMetersPerSecond(200);
    int k_i_k = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#elif DEV_S40V6C300
    int k_i_g = RacingGame.milliToFixed(300);
    int k_i_h = RacingGame.milliToFixed(400);
    int k_i_i = RacingGame.milliToFixed(800);
    int HARD_CRASH_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(200);
    int HARD_CRASH_MIN_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#elif DEV_KU990
    int UNUSED_TIME_300MS = RacingGame.milliToFixed(300);
    int OVERLAY_ANIM_TIME = RacingGame.milliToFixed(400);
    int BRAKE_SKID_TIME = RacingGame.milliToFixed(800);
    int HARD_CRASH_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(200);
    int HARD_CRASH_MIN_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#elif !CFG_useShortModuleHotspots
    int UNUSED_TIME_300MS = RacingGame.milliToFixed(300);
    int OVERLAY_ANIM_TIME = RacingGame.milliToFixed(400);
    int BRAKE_SKID_TIME = RacingGame.milliToFixed(800);
    int BRAKE_SKID_FRESH_WINDOW = RacingGame.milliToFixed(100);
    int DUST_PUFF_INTERVAL = RacingGame.milliToFixed(100);
    int DUST_PUFF_LIFETIME = RacingGame.milliToFixed(450);
    int DRIFT_DUST_PUFF_LIFETIME = RacingGame.milliToFixed(800);
    int DUST_PUFF_START_SCALE = (GameEngine.FIXED_ONE << 2) / 5;
    int DUST_PUFF_END_SCALE = GameEngine.FIXED_ONE * 3 / 2;
    int HARD_CRASH_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(200);
    int HARD_CRASH_MIN_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#else
    int UNUSED_TIME_300MS = RacingGame.milliToFixed(300);
    int OVERLAY_ANIM_TIME = RacingGame.milliToFixed(400);
    int BRAKE_SKID_TIME = RacingGame.milliToFixed(800);
    int BRAKE_SKID_FRESH_WINDOW = RacingGame.milliToFixed(100);
    int DUST_PUFF_INTERVAL = RacingGame.milliToFixed(100);
    int DUST_PUFF_LIFETIME = RacingGame.milliToFixed(450);
    int DRIFT_DUST_PUFF_LIFETIME = RacingGame.milliToFixed(800);
    int DUST_PUFF_START_SCALE = GameEngine.FIXED_ONE * 4 / 5;
    int DUST_PUFF_END_SCALE = GameEngine.FIXED_ONE * 3 / 2;
    int HARD_CRASH_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(200);
    int HARD_CRASH_MIN_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#endif
    int TOP_SPEED_RANDOM_RANGE = (10 << DeviceConfig.fixedPointShift) / 100;
    int ACCEL_RANDOM_RANGE = (25 << DeviceConfig.fixedPointShift) / 100;
    int DECEL_RANDOM_RANGE = (25 << DeviceConfig.fixedPointShift) / 100;
    int CRASH_SLIDE_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int DRIFT_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(120);
    int UNUSED_SPEED_150 = RacingGame.kmhToFixedMetersPerSecond(150);
    int DRIFT_TIME_AT_LOW_SPEED = RacingGame.milliToFixed(2000);
    int DRIFT_TIME_AT_HIGH_SPEED = RacingGame.milliToFixed(3000);
    int DRIFT_TIME_HIGH_SPEED = RacingGame.kmhToFixedMetersPerSecond(280);
    int DRIFT_TIME_LOW_SPEED = RacingGame.kmhToFixedMetersPerSecond(100);
    int DRIFT_STEER_GAIN_AT_LOW_SPEED = GameEngine.FIXED_ONE * 12 / 10;
//#if CFG_skipNotifyDestroyedOnExit
    int DRIFT_STEER_GAIN_AT_HIGH_SPEED = (GameEngine.FIXED_ONE << 2) / 10;
//#else
    int DRIFT_STEER_GAIN_AT_HIGH_SPEED = GameEngine.FIXED_ONE * 4 / 10;
//#endif
    int DRIFT_SLIP_GAIN_NEUTRAL_OR_COUNTER = GameEngine.FIXED_ONE * 7 / 5;
    int DRIFT_SLIP_GAIN_STEER_INTO = GameEngine.FIXED_ONE * 3 / 2;
    int DRIFT_STEER_GAIN_LOW_SPEED_KMH = RacingGame.kmhToFixedMetersPerSecond(100);
    int DRIFT_STEER_GAIN_HIGH_SPEED_KMH = RacingGame.kmhToFixedMetersPerSecond(240);
//#if CFG_skipNotifyDestroyedOnExit
    int DRIFT_YAW_GAIN_AT_LOW_SPEED = (GameEngine.FIXED_ONE << 2) / 2;
//#else
    int DRIFT_YAW_GAIN_AT_LOW_SPEED = GameEngine.FIXED_ONE * 4 / 2;
//#endif
    int DRIFT_YAW_GAIN_AT_HIGH_SPEED = GameEngine.FIXED_ONE * 3 / 3;
    int SLIP_SPEED_RANGE_LOW = RacingGame.kmhToFixedMetersPerSecond(100);
    int SLIP_SPEED_RANGE_HIGH = RacingGame.kmhToFixedMetersPerSecond(280);
    int DRIFT_ENTRY_YAW_GAIN_AT_HIGH_SPEED = GameEngine.FIXED_ONE * 5;
    int MAX_DRIFT_SLIP_ANGLE = 50 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int HILL_CREST_LAUNCH_ANGLE = 9 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int[] GEAR_SHIFT_WINDOW_PERCENT = new int[]{0, 0, 50, 60, 30, 45, 50, 60, 50, 60, 40, 55, 40, 55, 0, 0};
    int TOP_GEAR_STEER_SPEED_FACTOR = GameEngine.FIXED_ONE * 99 / 10;
    int BRAKE_RAMP_TIME = RacingGame.milliToFixed(3000);
    int BRAKE_RAMP_EXTRA_DECEL = GameEngine.FIXED_ONE * 6 / 10;
    int[] DUST_ANCHOR_POINTS = new int[]{2, 3, 4, 5};
    int UPSHIFT_WINDOW_TIME = RacingGame.milliToFixed(1200);
    int MIN_STEER_SPEED = RacingGame.kmhToFixedMetersPerSecond(8);
}
