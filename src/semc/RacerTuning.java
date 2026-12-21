interface RacerTuning {
    int SPRITE_STRAIGHT_VIEW_ANGLE = 12 * GameEngine.ANGLE_FULL_CIRCLE / 360;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int LANDING_CONTROL_LOCK_TIME = RacingGame.um_m_350(150);
    int WALL_CRASH_TIME = RacingGame.um_m_350(1000);
    int HIT_RECOVERY_TIME = RacingGame.um_m_350(800);
    int STUN_TIME = RacingGame.um_m_350(8000);
    int BOOST_HIT_STATE_TIME = RacingGame.um_m_350(4000);
    int UNUSED_TIME_300MS = RacingGame.um_m_350(300);
    int OVERLAY_ANIM_TIME = RacingGame.um_m_350(400);
    int BRAKE_SKID_TIME = RacingGame.um_m_350(800);
    int BRAKE_SKID_FRESH_WINDOW = RacingGame.um_m_350(100);
    int DUST_PUFF_INTERVAL = RacingGame.um_m_350(100);
    int DUST_PUFF_LIFETIME = RacingGame.um_m_350(450);
    int DRIFT_DUST_PUFF_LIFETIME = RacingGame.um_m_350(800);
//#elif DEV_K850I_600KB
    int LANDING_CONTROL_LOCK_TIME = RacingGame.um_m_351(150);
    int WALL_CRASH_TIME = RacingGame.um_m_351(1000);
    int HIT_RECOVERY_TIME = RacingGame.um_m_351(800);
    int STUN_TIME = RacingGame.um_m_351(8000);
    int BOOST_HIT_STATE_TIME = RacingGame.um_m_351(4000);
    int UNUSED_TIME_300MS = RacingGame.um_m_351(300);
    int OVERLAY_ANIM_TIME = RacingGame.um_m_351(400);
    int BRAKE_SKID_TIME = RacingGame.um_m_351(800);
    int BRAKE_SKID_FRESH_WINDOW = RacingGame.um_m_351(100);
    int DUST_PUFF_INTERVAL = RacingGame.um_m_351(100);
    int DUST_PUFF_LIFETIME = RacingGame.um_m_351(450);
    int DRIFT_DUST_PUFF_LIFETIME = RacingGame.um_m_351(800);
//#else
    int LANDING_CONTROL_LOCK_TIME = RacingGame.um_m_349(150);
    int WALL_CRASH_TIME = RacingGame.um_m_349(1000);
    int HIT_RECOVERY_TIME = RacingGame.um_m_349(800);
    int STUN_TIME = RacingGame.um_m_349(8000);
    int BOOST_HIT_STATE_TIME = RacingGame.um_m_349(4000);
    int UNUSED_TIME_300MS = RacingGame.um_m_349(300);
    int OVERLAY_ANIM_TIME = RacingGame.um_m_349(400);
    int BRAKE_SKID_TIME = RacingGame.um_m_349(800);
    int BRAKE_SKID_FRESH_WINDOW = RacingGame.um_m_349(100);
    int DUST_PUFF_INTERVAL = RacingGame.um_m_349(100);
    int DUST_PUFF_LIFETIME = RacingGame.um_m_349(450);
    int DRIFT_DUST_PUFF_LIFETIME = RacingGame.um_m_349(800);
//#endif
    int DUST_PUFF_START_SCALE = (GameEngine.FIXED_ONE << 2) / 5;
    int DUST_PUFF_END_SCALE = GameEngine.FIXED_ONE * 3 / 2;
    int HARD_CRASH_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(200);
    int HARD_CRASH_MIN_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int TOP_SPEED_RANDOM_RANGE = 409;
    int ACCEL_RANDOM_RANGE = 1024;
    int DECEL_RANDOM_RANGE = 1024;
    int CRASH_SLIDE_ANGLE = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int DRIFT_MIN_SPEED = RacingGame.kmhToFixedMetersPerSecond(120);
    int UNUSED_SPEED_150 = RacingGame.kmhToFixedMetersPerSecond(150);
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int DRIFT_TIME_AT_LOW_SPEED = RacingGame.um_m_350(2000);
    int DRIFT_TIME_AT_HIGH_SPEED = RacingGame.um_m_350(3000);
//#elif DEV_K850I_600KB
    int DRIFT_TIME_AT_LOW_SPEED = RacingGame.um_m_351(2000);
    int DRIFT_TIME_AT_HIGH_SPEED = RacingGame.um_m_351(3000);
//#else
    int DRIFT_TIME_AT_LOW_SPEED = RacingGame.um_m_349(2000);
    int DRIFT_TIME_AT_HIGH_SPEED = RacingGame.um_m_349(3000);
//#endif
    int DRIFT_TIME_HIGH_SPEED = RacingGame.kmhToFixedMetersPerSecond(280);
    int DRIFT_TIME_LOW_SPEED = RacingGame.kmhToFixedMetersPerSecond(100);
    int DRIFT_STEER_GAIN_AT_LOW_SPEED = GameEngine.FIXED_ONE * 12 / 10;
    int DRIFT_STEER_GAIN_AT_HIGH_SPEED = (GameEngine.FIXED_ONE << 2) / 10;
    int DRIFT_SLIP_GAIN_NEUTRAL_OR_COUNTER = GameEngine.FIXED_ONE * 7 / 5;
    int DRIFT_SLIP_GAIN_STEER_INTO = GameEngine.FIXED_ONE * 3 / 2;
    int DRIFT_STEER_GAIN_LOW_SPEED_KMH = RacingGame.kmhToFixedMetersPerSecond(100);
    int DRIFT_STEER_GAIN_HIGH_SPEED_KMH = RacingGame.kmhToFixedMetersPerSecond(240);
    int DRIFT_YAW_GAIN_AT_LOW_SPEED = (GameEngine.FIXED_ONE << 2) / 2;
    int DRIFT_YAW_GAIN_AT_HIGH_SPEED = GameEngine.FIXED_ONE * 3 / 3;
    int SLIP_SPEED_RANGE_LOW = RacingGame.kmhToFixedMetersPerSecond(100);
    int SLIP_SPEED_RANGE_HIGH = RacingGame.kmhToFixedMetersPerSecond(280);
    int DRIFT_ENTRY_YAW_GAIN_AT_HIGH_SPEED = GameEngine.FIXED_ONE * 5;
    int MAX_DRIFT_SLIP_ANGLE = 50 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int HILL_CREST_LAUNCH_ANGLE = 9 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    int[] GEAR_SHIFT_WINDOW_PERCENT = new int[]{0, 0, 50, 60, 30, 45, 50, 60, 50, 60, 40, 55, 40, 55, 0, 0};
    int TOP_GEAR_STEER_SPEED_FACTOR = GameEngine.FIXED_ONE * 99 / 10;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    int BRAKE_RAMP_TIME = RacingGame.um_m_350(3000);
//#elif DEV_K850I_600KB
    int BRAKE_RAMP_TIME = RacingGame.um_m_351(3000);
//#else
    int BRAKE_RAMP_TIME = RacingGame.um_m_349(3000);
//#endif
    int BRAKE_RAMP_EXTRA_DECEL = GameEngine.FIXED_ONE * 6 / 10;
    int[] DUST_ANCHOR_POINTS = new int[]{2, 3, 4, 5};
//#if DEV_W910I_1MB
    int u_i_R_w = RacingGame.um_m_350(1200);
    int u_i_S_w = RacingGame.kmhToFixedMetersPerSecond(8);
    int[] u_ai_c_w = new int[]{42, 43, 44, 45, 48, 49, 47, 46, 42, 43};
    int[] u_ai_d_w = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1};
//#elif DEV_K800I_600KB
    int u_i_R_r = RacingGame.um_m_349(1200);
    int u_i_S_r = RacingGame.kmhToFixedMetersPerSecond(8);
    int[] u_ai_c_r = new int[]{37, 36, 36, 37, 37, 37};
    int[] u_ai_d_r = new int[]{0, 0, 1, 3, 4, 5};
//#elif DEV_W910I_600KB
    int u_i_R_w = RacingGame.um_m_350(1200);
    int u_i_S_w = RacingGame.kmhToFixedMetersPerSecond(8);
    int[] u_ai_c_w = new int[]{37, 36, 36, 37, 37, 37};
    int[] u_ai_d_w = new int[]{0, 0, 1, 3, 4, 5};
//#elif DEV_K850I_600KB
    int u_i_R_r = RacingGame.um_m_351(1200);
    int u_i_S_r = RacingGame.kmhToFixedMetersPerSecond(8);
    int[] u_ai_c_r = new int[]{37, 36, 36, 37, 37, 37};
    int[] u_ai_d_r = new int[]{0, 0, 1, 3, 4, 5};
//#else
    int u_i_R_r = RacingGame.um_m_349(1200);
    int u_i_S_r = RacingGame.kmhToFixedMetersPerSecond(8);
    int[] u_ai_c_r = new int[]{42, 43, 44, 45, 48, 49, 47, 46, 42, 43};
    int[] u_ai_d_r = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1};
//#endif
}
