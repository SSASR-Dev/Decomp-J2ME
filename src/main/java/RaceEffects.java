import javax.microedition.lcdui.Graphics;

final class RaceEffects {
//#if DEV_S40V3A || DEV_V8
    static UCls_a sharedAnimatorA;
    static AlphaSpriteAnimator u_om_a;
    static UCls_a sharedAnimatorB;
    static AlphaSpriteAnimator u_om_b;
    static AlphaSpriteAnimator u_om_c;
    static UCls_a u_oa_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static UCls_b sharedAnimatorA;
    static AlphaSpriteAnimator u_om_a;
    static UCls_b sharedAnimatorB;
    static AlphaSpriteAnimator u_om_b;
    static AlphaSpriteAnimator u_om_c;
    static UCls_b u_ob_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_S40V6C300
    static AlphaSpriteAnimator sharedAnimatorA;
    static AlphaSpriteAnimator k_ob_b;
    static AlphaSpriteAnimator sharedAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorB;
    static AlphaSpriteAnimator k_ob_e;
    static AlphaSpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_KU990
    static SpriteAnimator sharedAnimatorA;
    static SpriteAnimator k_ob_b;
    static SpriteAnimator sharedAnimatorB;
    static SpriteAnimator k_ob_d;
    static SpriteAnimator k_ob_e;
    static SpriteAnimator sharedAnimatorC;
    static AlphaSpriteAnimator[] effectPool;
    static int[] effectPoolData;
    static int[][] popupRows;
    static final int popupYLow = DeviceConfig.screenHeight - 20;
    static final int popupYHigh = popupYLow - 5;
    static long lastEventTimeMs;
//#elif DEV_GS290 || DEV_KP500
    static UCls_b k_ob_a;
    static AlphaSpriteAnimator u_oo_a;
    static UCls_b k_ob_c;
    static AlphaSpriteAnimator u_oo_b;
    static AlphaSpriteAnimator u_oo_c;
    static UCls_b u_ob_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif CFG_screenHeight_304
    static UCls_b sharedAnimatorA;
    static AlphaSpriteAnimator u_on_a;
    static UCls_b sharedAnimatorB;
    static AlphaSpriteAnimator u_on_b;
    static AlphaSpriteAnimator u_on_c;
    static UCls_b u_ob_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_KM900
    static SpriteAnimator k_ob_a;
    static SpriteAnimator k_ob_b;
    static SpriteAnimator sharedAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorB;
    static SpriteAnimator k_ob_e;
    static SpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_F480 || DEV_GTM8800 || DEV_S8000 || DEV_SGHI900
    static SpriteAnimator k_ob_a;
    static SpriteAnimator k_ob_b;
    static SpriteAnimator sharedAnimatorB;
    static SpriteAnimator sharedAlphaAnimatorB;
    static SpriteAnimator k_ob_e;
    static SpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_Z140V || DEV_ZV10
    static UCls_g sharedAnimatorA;
    static AlphaSpriteAnimator u_oj_a;
    static UCls_g sharedAnimatorB;
    static AlphaSpriteAnimator u_oj_b;
    static AlphaSpriteAnimator u_oj_c;
    static UCls_g u_og_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif DEV_C702
    static AlphaSpriteAnimator sharedAnimatorA;
    static AlphaSpriteAnimator k_ob_b;
    static AlphaSpriteAnimator sharedAnimatorB;
    static UCls_m sharedAlphaAnimatorB;
    static AlphaSpriteAnimator k_ob_e;
    static AlphaSpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#elif CFG_screenHeight_360
    static SpriteAnimator k_ob_a;
    static SpriteAnimator k_ob_b;
    static SpriteAnimator sharedAnimatorB;
    static SpriteAnimator sharedAlphaAnimatorB;
    static SpriteAnimator k_ob_e;
    static SpriteAnimator k_ob_f;
    static AlphaSpriteAnimator[] k_aoo_a;
    private static int[] k_ai_a;
    private static int[][] k_aai_a;
    private static int k_i_a;
    private static int k_i_b = (k_i_a = DeviceConfig.screenHeight - 20) - 5;
    private static long k_j_a;
//#elif DEV_X1
    static UCls_b k_ob_a;
    static AlphaSpriteAnimator u_op_a;
    static UCls_b u_ob_b;
    static AlphaSpriteAnimator u_op_b;
    static AlphaSpriteAnimator u_op_c;
    static UCls_b u_ob_c;
    static AlphaSpriteAnimator[] effectPool;
    private static int[] effectPoolData;
    private static int[][] popupRows;
    private static int popupYLow;
    private static int popupYHigh = (popupYLow = DeviceConfig.screenHeight - 20) - 5;
    private static long lastEventTimeMs;
//#else
    static SpriteAnimator sharedAnimatorA;
    static AlphaSpriteAnimator sharedAlphaAnimatorA;
    static SpriteAnimator sharedAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorB;
    static AlphaSpriteAnimator sharedAlphaAnimatorC;
    static SpriteAnimator sharedAnimatorC;
    static AlphaSpriteAnimator[] effectPool;
    static int[] effectPoolData;
    static int[][] popupRows;
    static final int popupYLow = DeviceConfig.screenHeight - 20;
    static final int popupYHigh = popupYLow - 5;
    static long lastEventTimeMs;
//#endif

//#if DEV_S40V3A
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_r.um_b_233(26, 0, 3);
                sharedAnimatorA = new UCls_a(false);
                UCls_b.um_b_233(24, 0, 3);
                u_om_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_85(26, 0, 2000, -1);
                u_om_a.um_a_85(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_r.um_b_233(29, 0, 3);
                sharedAnimatorB = new UCls_a(false);
                u_om_c = new AlphaSpriteAnimator(false);
                UCls_b.um_b_233(29, 3, 3);
                sharedAnimatorB.um_a_85(29, 0, 1000, -1);
                u_om_c.um_a_85(29, 3, 1000, 1);
                return;
            case 30:
                UCls_b.um_b_233(29, 1, 3);
                (u_om_b = new AlphaSpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
                UCls_r.um_b_233(30, 7, 3);
                (u_oa_c = new UCls_a(false)).um_a_85(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_b.um_b_233(29, 2, 3);
                UCls_b.um_b_233(30, 3, 3);
                UCls_b.um_b_233(30, 6, 3);
                return;
            case 32:
                UCls_r.um_a_82(30, 19, 3);
                UCls_r.um_b_233(30, 5, 3);
                UCls_r.um_b_233(30, 4, 3);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_S40V51MB
    static void um_a_72(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_s.um_b_233(29, 0, 3);
                sharedAnimatorA = new UCls_b(false);
                UCls_c.um_b_233(27, 0, 3);
                u_om_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_84(29, 0, 2000, -1);
                u_om_a.um_a_84(27, 0, 2000, 1);
                RacingGame.menuSprites[32].u_i_c = 1;
                UCls_s.um_b_233(32, 0, 3);
                sharedAnimatorB = new UCls_b(false);
                u_om_c = new AlphaSpriteAnimator(false);
                UCls_c.um_b_233(32, 3, 3);
                sharedAnimatorB.um_a_84(32, 0, 1000, -1);
                u_om_c.um_a_84(32, 3, 1000, 1);
                return;
            case 30:
                UCls_c.um_b_233(32, 1, 3);
                (u_om_b = new AlphaSpriteAnimator(false)).um_a_84(32, 1, 1000, -1);
                UCls_s.um_b_233(33, 7, 3);
                (u_ob_c = new UCls_b(false)).um_a_84(33, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_c.um_b_233(32, 2, 3);
                UCls_c.um_b_233(33, 3, 3);
                UCls_c.um_b_233(33, 6, 3);
                return;
            case 32:
                UCls_s.um_a_81(33, 19, 3);
                UCls_s.um_b_233(33, 5, 3);
                UCls_s.um_b_233(33, 4, 3);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_S40V5600KB
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_s.um_b_233(26, 0, 3);
                sharedAnimatorA = new UCls_b(false);
                UCls_c.um_b_233(24, 0, 3);
                u_om_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_84(26, 0, 2000, -1);
                u_om_a.um_a_84(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_s.um_b_233(29, 0, 3);
                sharedAnimatorB = new UCls_b(false);
                u_om_c = new AlphaSpriteAnimator(false);
                UCls_c.um_b_233(29, 3, 3);
                sharedAnimatorB.um_a_84(29, 0, 1000, -1);
                u_om_c.um_a_84(29, 3, 1000, 1);
                return;
            case 30:
                UCls_c.um_b_233(29, 1, 3);
                (u_om_b = new AlphaSpriteAnimator(false)).um_a_84(29, 1, 1000, -1);
                UCls_s.um_b_233(30, 7, 3);
                (u_ob_c = new UCls_b(false)).um_a_84(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_c.um_b_233(29, 2, 3);
                UCls_c.um_b_233(30, 3, 3);
                UCls_c.um_b_233(30, 6, 3);
                return;
            case 32:
                UCls_s.um_a_81(30, 19, 3);
                UCls_s.um_b_233(30, 5, 3);
                UCls_s.um_b_233(30, 4, 3);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_S40V6C300
    static void km_a_87() {
        sharedAnimatorA = new AlphaSpriteAnimator(false);
        k_ob_b = new AlphaSpriteAnimator(false);
        sharedAnimatorA.um_a_85(26, 0, 2000, -1);
        k_ob_b.um_a_85(24, 0, 2000, 1);
        sharedAnimatorB = new AlphaSpriteAnimator(false);
        k_ob_e = new AlphaSpriteAnimator(false);
        sharedAnimatorB.um_a_85(29, 0, 1000, -1);
        k_ob_e.um_a_85(29, 3, 1000, 1);
        (sharedAlphaAnimatorB = new AlphaSpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
        (k_ob_f = new AlphaSpriteAnimator(false)).um_a_85(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_KU990
    static void km_a_87() {
        sharedAnimatorA = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        sharedAnimatorA.start(29, 0, 2000, -1);
        k_ob_b.start(27, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.start(32, 0, 1000, -1);
        k_ob_e.start(32, 3, 1000, 1);
        k_ob_d = new SpriteAnimator(false);
        k_ob_d.start(32, 1, 1000, -1);
        sharedAnimatorC = new SpriteAnimator(false);
        sharedAnimatorC.start(33, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_GS290 || DEV_KP500
    static void km_a_87() {
        k_ob_a = new UCls_b(false);
        u_oo_a = new AlphaSpriteAnimator(false);
        k_ob_a.um_a_83(26, 0, 2000, -1);
        u_oo_a.um_a_83(24, 0, 2000, 1);
        k_ob_c = new UCls_b(false);
        u_oo_c = new AlphaSpriteAnimator(false);
        k_ob_c.um_a_83(29, 0, 1000, -1);
        u_oo_c.um_a_83(29, 3, 1000, 1);
        (u_oo_b = new AlphaSpriteAnimator(false)).um_a_83(29, 1, 1000, -1);
        (u_ob_c = new UCls_b(false)).um_a_83(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_KE970
    static void km_a_87() {
        sharedAnimatorA = new UCls_b(false);
        u_on_a = new AlphaSpriteAnimator(false);
        sharedAnimatorA.um_a_82(26, 0, 2000, -1);
        u_on_a.um_a_82(24, 0, 2000, 1);
        sharedAnimatorB = new UCls_b(false);
        u_on_c = new AlphaSpriteAnimator(false);
        sharedAnimatorB.um_a_82(29, 0, 1000, -1);
        u_on_c.um_a_82(29, 3, 1000, 1);
        (u_on_b = new AlphaSpriteAnimator(false)).um_a_82(29, 1, 1000, -1);
        (u_ob_c = new UCls_b(false)).um_a_82(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_KM900
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_83(26, 0, 2000, -1);
        k_ob_b.um_a_83(24, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_83(29, 0, 1000, -1);
        k_ob_e.um_a_83(29, 3, 1000, 1);
        (sharedAlphaAnimatorB = new AlphaSpriteAnimator(false)).um_a_83(29, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_83(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_KS360
    static void km_a_87() {
        sharedAnimatorA = new UCls_b(false);
        u_on_a = new AlphaSpriteAnimator(false);
        sharedAnimatorA.um_a_81(26, 0, 2000, -1);
        u_on_a.um_a_81(24, 0, 2000, 1);
        sharedAnimatorB = new UCls_b(false);
        u_on_c = new AlphaSpriteAnimator(false);
        sharedAnimatorB.um_a_81(29, 0, 1000, -1);
        u_on_c.um_a_81(29, 3, 1000, 1);
        (u_on_b = new AlphaSpriteAnimator(false)).um_a_81(29, 1, 1000, -1);
        (u_ob_c = new UCls_b(false)).um_a_81(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_V8
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_r.um_b_228(26, 0, 3);
                sharedAnimatorA = new UCls_a(false);
                UCls_b.um_b_228(24, 0, 3);
                u_om_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_81(26, 0, 2000, -1);
                u_om_a.um_a_81(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_r.um_b_228(29, 0, 3);
                sharedAnimatorB = new UCls_a(false);
                u_om_c = new AlphaSpriteAnimator(false);
                UCls_b.um_b_228(29, 3, 3);
                sharedAnimatorB.um_a_81(29, 0, 1000, -1);
                u_om_c.um_a_81(29, 3, 1000, 1);
                return;
            case 30:
                UCls_b.um_b_228(29, 1, 3);
                (u_om_b = new AlphaSpriteAnimator(false)).um_a_81(29, 1, 1000, -1);
                UCls_r.um_b_228(30, 7, 3);
                (u_oa_c = new UCls_a(false)).um_a_81(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_b.um_b_228(29, 2, 3);
                UCls_b.um_b_228(30, 3, 3);
                UCls_b.um_b_228(30, 6, 3);
                return;
            case 32:
                UCls_r.um_a_78(30, 19, 3);
                UCls_r.um_b_228(30, 5, 3);
                UCls_r.um_b_228(30, 4, 3);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_F480 || DEV_GTM8800
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_85(26, 0, 2000, -1);
        k_ob_b.um_a_85(24, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_85(29, 0, 1000, -1);
        k_ob_e.um_a_85(29, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_85(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_SGHI900
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_84(26, 0, 2000, -1);
        k_ob_b.um_a_84(24, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_84(29, 0, 1000, -1);
        k_ob_e.um_a_84(29, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_84(29, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_84(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_S8000
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_85(27, 0, 2000, -1);
        k_ob_b.um_a_85(25, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_85(30, 0, 1000, -1);
        k_ob_e.um_a_85(30, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_85(30, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_85(31, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_Z140V
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_l.um_b_235(26, 0, 3);
                sharedAnimatorA = new UCls_g(false);
                UCls_s.um_b_235(24, 0, 3);
                u_oj_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_85(26, 0, 2000, -1);
                u_oj_a.um_a_85(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_l.um_b_235(29, 0, 3);
                sharedAnimatorB = new UCls_g(false);
                u_oj_c = new AlphaSpriteAnimator(false);
                UCls_s.um_b_235(29, 3, 3);
                sharedAnimatorB.um_a_85(29, 0, 1000, -1);
                u_oj_c.um_a_85(29, 3, 1000, 1);
                return;
            case 30:
                UCls_s.um_b_235(29, 1, 3);
                (u_oj_b = new AlphaSpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
                UCls_l.um_b_235(30, 7, 3);
                (u_og_c = new UCls_g(false)).um_a_85(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_s.um_b_235(29, 2, 3);
                UCls_s.um_b_235(30, 3, 3);
                UCls_s.um_b_235(30, 6, 3);
                return;
            case 32:
                UCls_l.um_a_82(30, 19, 3);
                UCls_l.um_b_235(30, 5, 3);
                UCls_l.um_b_235(30, 4, 3);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_ZV10
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                UCls_l.um_b_235(26, 0, 4);
                sharedAnimatorA = new UCls_g(false);
                UCls_s.um_b_235(24, 0, 4);
                u_oj_a = new AlphaSpriteAnimator(false);
                sharedAnimatorA.um_a_85(26, 0, 2000, -1);
                u_oj_a.um_a_85(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                UCls_l.um_b_235(29, 0, 4);
                sharedAnimatorB = new UCls_g(false);
                u_oj_c = new AlphaSpriteAnimator(false);
                UCls_s.um_b_235(29, 3, 4);
                sharedAnimatorB.um_a_85(29, 0, 1000, -1);
                u_oj_c.um_a_85(29, 3, 1000, 1);
                return;
            case 30:
                UCls_s.um_b_235(29, 1, 4);
                (u_oj_b = new AlphaSpriteAnimator(false)).um_a_85(29, 1, 1000, -1);
                UCls_l.um_b_235(30, 7, 4);
                (u_og_c = new UCls_g(false)).um_a_85(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                UCls_s.um_b_235(29, 2, 4);
                UCls_s.um_b_235(30, 3, 4);
                UCls_s.um_b_235(30, 6, 4);
                return;
            case 32:
                UCls_l.um_a_82(30, 19, 4);
                UCls_l.um_b_235(30, 5, 4);
                UCls_l.um_b_235(30, 4, 4);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#elif DEV_C702
    static void km_a_87() {
        sharedAnimatorA = new AlphaSpriteAnimator(false);
        k_ob_b = new AlphaSpriteAnimator(false);
        sharedAnimatorA.um_a_83(26, 0, 2000, -1);
        k_ob_b.um_a_83(24, 0, 2000, 1);
        sharedAnimatorB = new AlphaSpriteAnimator(false);
        k_ob_e = new AlphaSpriteAnimator(false);
        sharedAnimatorB.um_a_83(29, 0, 1000, -1);
        k_ob_e.um_a_83(29, 3, 1000, 1);
        (sharedAlphaAnimatorB = new UCls_m(false)).um_a_83(29, 1, 1000, -1);
        (k_ob_f = new AlphaSpriteAnimator(false)).um_a_83(30, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#elif DEV_KURARA
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_83(28, 0, 2000, -1);
        k_ob_b.um_a_83(26, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_83(31, 0, 1000, -1);
        k_ob_e.um_a_83(31, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_83(31, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_83(32, 7, 1000, -1);
        initEffectPool();
        k_aai_a = new int[5][4];
//#elif DEV_P100
    static void km_a_87() {
        k_ob_a = new SpriteAnimator(false);
        k_ob_b = new SpriteAnimator(false);
        k_ob_a.um_a_85(28, 0, 2000, -1);
        k_ob_b.um_a_85(26, 0, 2000, 1);
        sharedAnimatorB = new SpriteAnimator(false);
        k_ob_e = new SpriteAnimator(false);
        sharedAnimatorB.um_a_85(31, 0, 1000, -1);
        k_ob_e.um_a_85(31, 3, 1000, 1);
        (sharedAlphaAnimatorB = new SpriteAnimator(false)).um_a_85(31, 1, 1000, -1);
        (k_ob_f = new SpriteAnimator(false)).um_a_85(32, 7, 1000, -1);
        initEffectPool();
        k_aai_a = new int[5][4];
//#elif DEV_X1
    static void km_a_87() {
        k_ob_a = new UCls_b(false);
        u_op_a = new AlphaSpriteAnimator(false);
        k_ob_a.um_a_89(27, 0, 2000, -1);
        u_op_a.um_a_89(25, 0, 2000, 1);
        u_ob_b = new UCls_b(false);
        u_op_c = new AlphaSpriteAnimator(false);
        u_ob_b.um_a_89(30, 0, 1000, -1);
        u_op_c.um_a_89(30, 3, 1000, 1);
        (u_op_b = new AlphaSpriteAnimator(false)).um_a_89(30, 1, 1000, -1);
        (u_ob_c = new UCls_b(false)).um_a_89(31, 7, 1000, -1);
        initEffectPool();
        popupRows = new int[5][4];
//#else
    static void preloadStageSprites(int var0) {
        switch (var0) {
            case 28:
                return;
            case 29:
                SpriteFrameCache.prepareAnimation(26, 0, 5);
                sharedAnimatorA = new SpriteAnimator(false);
                AlphaSpriteFrameCache.prepareAnimation(24, 0, 5);
                sharedAlphaAnimatorA = new AlphaSpriteAnimator(false);
                sharedAnimatorA.start(26, 0, 2000, -1);
                sharedAlphaAnimatorA.start(24, 0, 2000, 1);
                RacingGame.menuSprites[29].paletteCount = 1;
                SpriteFrameCache.prepareAnimation(29, 0, 5);
                sharedAnimatorB = new SpriteAnimator(false);
                sharedAlphaAnimatorC = new AlphaSpriteAnimator(false);
                AlphaSpriteFrameCache.prepareAnimation(29, 3, 5);
                sharedAnimatorB.start(29, 0, 1000, -1);
                sharedAlphaAnimatorC.start(29, 3, 1000, 1);
                return;
            case 30:
                AlphaSpriteFrameCache.prepareAnimation(29, 1, 5);
                sharedAlphaAnimatorB = new AlphaSpriteAnimator(false);
                sharedAlphaAnimatorB.start(29, 1, 1000, -1);
                SpriteFrameCache.prepareAnimation(30, 7, 5);
                sharedAnimatorC = new SpriteAnimator(false);
                sharedAnimatorC.start(30, 7, 1000, -1);
                initEffectPool();
                return;
            case 31:
                AlphaSpriteFrameCache.prepareAnimation(29, 2, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 3, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 6, 5);
                return;
            case 32:
                SpriteFrameCache.prepareFrame(30, 19, 5);
                SpriteFrameCache.prepareAnimation(30, 5, 5);
                SpriteFrameCache.prepareAnimation(30, 4, 5);
                return;
            case 33:
                popupRows = new int[5][4];
        }
//#endif
    }

    static void resetEventTimer() {
//#if CFG_screenHeight_360
        k_j_a = System.currentTimeMillis();
//#else
        lastEventTimeMs = System.currentTimeMillis();
//#endif
    }

    static void maybeSpawnTimedEvent() {
        if (RacingGame.selectedEventCategory != 6) {
            if (RacingGame.playerRacer.racePosition < RacingGame.racers.length >> 1
                && !RacingGame.isRaceFinished
                && RacingGame.playerRacer.lap != RacingGame.lapCount
                && RacingGame.gameState == 42) {
//#if CFG_screenHeight_360
                if (System.currentTimeMillis() - k_j_a > 15000L) {
//#else
                if (System.currentTimeMillis() - lastEventTimeMs > 15000L) {
//#endif
                    int var0 = GameEngine.randomRange(0, 10) > 6 ? 3 : 0;
                    int var1 = GameEngine.randomRange(RacingGame.playerRacer.racePosition + 1, RacingGame.racers.length);
                    if (var0 == 3) {
//#if CFG_useCallSerially
                        RaceEntity var2 = RacingGame.um_c_262(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                        RaceEntity var2 = RacingGame.um_c_264(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_KU990
                        RaceEntity var2 = RacingGame.km_c_517(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
                        RaceEntity var2 = RacingGame.um_c_279(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_KE970
                        RaceEntity var2 = RacingGame.um_c_258(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_KM900
                        RaceEntity var2 = RacingGame.um_c_282(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_KS360
                        RaceEntity var2 = RacingGame.um_c_259(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_V8
                        RaceEntity var2 = RacingGame.um_c_256(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_GTM8800
                        RaceEntity var2 = RacingGame.um_c_284(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_SGHI900
                        RaceEntity var2 = RacingGame.um_c_278(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_F480 || DEV_S8000 || DEV_X1
                        RaceEntity var2 = RacingGame.um_c_281(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_C702
                        RaceEntity var2 = RacingGame.um_c_260(var1 = RacingGame.playerRacer.racePosition + 1);
//#elif DEV_P100
                        RaceEntity var2 = RacingGame.um_c_280(var1 = RacingGame.playerRacer.racePosition + 1);
//#else
                        RaceEntity var2 = RacingGame.findRacerByPosition(var1 = RacingGame.playerRacer.racePosition + 1);
//#endif
                        RaceEntity var3;
                        (var3 = RaceEntity.spawnProjectile(3, var2, 0, false)).projectileTargetId = RacingGame.playerRacer.racerId;
                        var3.lastUsedItem = findFreePopupRow();
//#if CFG_skipNotifyDestroyedOnExit
                        var1 = var3.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        showPopup(var3.lastUsedItem, var1, 1);
//#else
                        int var4 = var3.lateralPosition - RacingGame.playerRacer.lateralPosition;
                        showPopup(var3.lastUsedItem, var4, 1);
//#endif
                    } else {
//#if CFG_useCallSerially
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_262(var1)) == null || !var4.isActive) {
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_264(var1)) == null || !var4.isActive) {
//#elif DEV_KU990
                        RaceEntity var5;
                        if ((var5 = RacingGame.km_c_517(var1)) == null || !var5.isActive) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_279(var1)) == null || !var4.isActive) {
//#elif DEV_KE970
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_258(var1)) == null || !var4.isActive) {
//#elif DEV_KM900
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_282(var1)) == null || !var4.isActive) {
//#elif DEV_KS360
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_259(var1)) == null || !var4.isActive) {
//#elif DEV_V8
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_256(var1)) == null || !var4.isActive) {
//#elif DEV_GTM8800
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_284(var1)) == null || !var4.isActive) {
//#elif DEV_SGHI900
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_278(var1)) == null || !var4.isActive) {
//#elif DEV_F480 || DEV_S8000 || DEV_X1
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_281(var1)) == null || !var4.isActive) {
//#elif DEV_C702
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_260(var1)) == null || !var4.isActive) {
//#elif DEV_P100
                        RaceEntity var4;
                        if ((var4 = RacingGame.um_c_280(var1)) == null || !var4.isActive) {
//#else
                        RaceEntity var5;
                        if ((var5 = RacingGame.findRacerByPosition(var1)) == null || !var5.isActive) {
//#endif
                            return;
                        }

//#if CFG_skipNotifyDestroyedOnExit
                        RaceEntity.spawnProjectile(0, var4, 0, false);
//#else
                        RaceEntity.spawnProjectile(0, var5, 0, false);
//#endif
                    }

//#if CFG_screenHeight_360
                    k_j_a = System.currentTimeMillis();
//#else
                    lastEventTimeMs = System.currentTimeMillis();
//#endif
                }
            } else {
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                lastEventTimeMs = System.currentTimeMillis();
//#elif CFG_screenHeight_360
                k_j_a = System.currentTimeMillis();
//#else
                resetEventTimer();
//#endif
            }
        }
    }

    static int findFreePopupRow() {
//#if CFG_screenHeight_360
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] != 1) {
//#else
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] != 1) {
//#endif
                return var0;
            }
        }

        return 0;
    }

    static void showPopup(int var0, int var1, int var2) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
//#if CFG_screenHeight_360
        k_aai_a[var0][0] = 1;
        k_aai_a[var0][1] = var2;
        k_aai_a[var0][2] = var1;
        k_aai_a[var0][3] = k_i_a;
//#else
        popupRows[var0][0] = 1;
        popupRows[var0][1] = var2;
        popupRows[var0][2] = var1;
        popupRows[var0][3] = popupYLow;
//#endif
    }

    static void setPopupX(int var0, int var1) {
        var1 = var1 * DeviceConfig.screenWidth >> DeviceConfig.fixedPointShift;
//#if CFG_screenHeight_360
        k_aai_a[var0][2] = var1;
//#else
        popupRows[var0][2] = var1;
//#endif
    }

    static void togglePopupHeight() {
//#if CFG_screenHeight_360
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] == 1) {
                k_aai_a[var0][3] = k_aai_a[var0][3] == k_i_a ? k_i_b : k_i_a;
//#else
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                popupRows[var0][3] = popupRows[var0][3] == popupYLow ? popupYHigh : popupYLow;
//#endif
            }
        }
    }

    static void hidePopup(int var0) {
//#if CFG_screenHeight_360
        k_aai_a[var0][0] = 0;
//#else
        popupRows[var0][0] = 0;
//#endif
    }

    static void drawPopups() {
//#if DEV_KU990 || DEV_S40V51MB
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
                AnimatedSprite var2 = RacingGame.menuSprites[28];
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
//#elif CFG_screenHeight_480
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
                AnimatedSprite var2 = RacingGame.menuSprites[26];
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
//#elif CFG_screenHeight_360
        for (int var0 = 0; var0 < k_aai_a.length; var0++) {
            if (k_aai_a[var0][0] == 1) {
                int var1 = k_aai_a[var0][1] == 0 ? 19 : 20;
                AnimatedSprite var2 = RacingGame.menuSprites[27];
                int var3 = k_aai_a[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = k_aai_a[var0][3];
//#else
        for (int var0 = 0; var0 < popupRows.length; var0++) {
            if (popupRows[var0][0] == 1) {
                int var1 = popupRows[var0][1] == 0 ? 19 : 20;
                AnimatedSprite var2 = RacingGame.menuSprites[25];
                int var3 = popupRows[var0][2] + RacingGame.playerRacer.screenX;
                int var4 = popupRows[var0][3];
//#endif
                int var5 = var3;
                int var6 = var1;
                Graphics var7 = GameEngine.graphics;
//#if DEV_S40V3A
                var2.um_a_168(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_F480 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
                var2.um_a_167(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S8000
                var2.um_a_163(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_V8
                var2.um_a_162(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_GTM8800
                var2.um_a_166(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_KURARA || DEV_SGHI900
                var2.um_a_165(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_X1 || DEV_Z140V || DEV_ZV10
                var2.um_a_169(var7, var6, var5, var4, 0, 0, 0);
//#elif DEV_C702
                var2.um_a_164(var7, var6, var5, var4, 0, 0, 0);
//#else
                var2.drawFrame(var7, var6, var5, var4, 0, 0, 0);
//#endif
            }
        }
    }

//#if DEV_S40V3A || DEV_S40V5600KB
    static void um_e_296() {
//#elif DEV_GTM8800 || DEV_KM900 || DEV_KU990 || DEV_S40V51MB || DEV_SGHI900
    static void km_f_586() {
//#elif DEV_GS290 || DEV_KP500
    static void um_f_323() {
//#elif DEV_V8
    static void um_e_290() {
//#elif CFG_screenHeight_480
    static void um_f_328() {
//#elif DEV_Z140V || DEV_ZV10
    static void um_e_299() {
//#elif CFG_screenHeight_360
    static void um_f_324() {
//#else
    static void releaseEffects() {
//#endif
        RacingGame.releaseTrackHazard();
//#if DEV_S40V3A
        UCls_b.um_c_266(24, 0);
        UCls_r.um_b_230(26, 0);
        UCls_b.um_c_266(29, 3);
        UCls_r.um_b_230(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_S40V51MB
        UCls_c.um_c_266(27, 0);
        UCls_s.um_b_230(29, 0);
        UCls_c.um_c_266(32, 3);
        UCls_s.um_b_230(32, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_S40V5600KB
        UCls_c.um_c_266(24, 0);
        UCls_s.um_b_230(26, 0);
        UCls_c.um_c_266(29, 3);
        UCls_s.um_b_230(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_S40V6C300
        UCls_c.um_c_268(24, 0);
        KCls_v.um_b_233(26, 0);
        KCls_v.um_b_233(29, 3);
        KCls_v.um_b_233(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_KU990
        AlphaSpriteFrameCache.km_c_522(27, 0);
        SpriteFrameCache.km_b_419(29, 0);
        SpriteFrameCache.km_b_419(32, 3);
        SpriteFrameCache.km_b_419(32, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_GS290 || DEV_KP500
        UCls_c.um_c_283(24, 0);
        UCls_v.um_b_246(26, 0);
        UCls_c.um_c_283(29, 3);
        UCls_v.um_b_246(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_KE970
        UCls_c.um_c_262(24, 0);
        UCls_t.um_b_227(26, 0);
        UCls_c.um_c_262(29, 3);
        UCls_t.um_b_227(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_KM900
        UCls_c.um_c_286(24, 0);
        KCls_v.um_b_249(26, 0);
        KCls_v.um_b_249(29, 3);
        KCls_v.um_b_249(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_KS360
        UCls_c.um_c_263(24, 0);
        UCls_t.um_b_227(26, 0);
        UCls_c.um_c_263(29, 3);
        UCls_t.um_b_227(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_V8
        UCls_b.um_c_260(24, 0);
        UCls_r.um_b_225(26, 0);
        UCls_b.um_c_260(29, 3);
        UCls_r.um_b_225(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_GTM8800
        UCls_c.um_c_288(24, 0);
        KCls_v.um_b_250(26, 0);
        KCls_v.um_b_250(29, 3);
        KCls_v.um_b_250(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_SGHI900
        UCls_c.um_c_282(24, 0);
        UCls_u.um_b_243(26, 0);
        UCls_u.um_b_243(29, 3);
        UCls_u.um_b_243(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_S8000
        UCls_c.um_c_285(25, 0);
        KCls_v.um_c_285(27, 0);
        KCls_v.um_c_285(30, 3);
        KCls_v.um_c_285(30, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_F480
        UCls_c.um_c_285(24, 0);
        KCls_v.um_c_285(26, 0);
        KCls_v.um_c_285(29, 3);
        KCls_v.um_c_285(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_Z140V || DEV_ZV10
        UCls_s.um_c_268(24, 0);
        UCls_l.um_b_232(26, 0);
        UCls_s.um_c_268(29, 3);
        UCls_l.um_b_232(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_C702
        UCls_c.um_c_264(24, 0);
        KCls_v.um_b_229(26, 0);
        KCls_v.um_b_229(29, 3);
        KCls_v.um_b_229(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#elif DEV_KURARA
        UCls_c.um_c_283(26, 0);
        KCls_v.um_c_283(28, 0);
        KCls_v.um_c_283(31, 3);
        KCls_v.um_c_283(31, 0);
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                k_aoo_a[var0] = null;
//#elif DEV_P100
        UCls_c.um_c_284(26, 0);
        KCls_v.um_c_284(28, 0);
        KCls_v.um_c_284(31, 3);
        KCls_v.um_c_284(31, 0);
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                k_aoo_a[var0] = null;
//#elif DEV_X1
        UCls_c.um_c_285(25, 0);
        UCls_v.um_b_249(27, 0);
        UCls_c.um_c_285(30, 3);
        UCls_v.um_b_249(30, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#else
        AlphaSpriteFrameCache.releaseCachedAnimation(24, 0);
        SpriteFrameCache.releaseAnimation(26, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(29, 3);
        SpriteFrameCache.releaseAnimation(29, 0);
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = null;
//#endif
            }
        }

//#if DEV_S40V3A
        effectPool = null;
        sharedAnimatorA = null;
        u_om_a = null;
        sharedAnimatorB = null;
        u_om_b = null;
        u_om_c = null;
        UCls_r.um_a_79(35, 0);
        UCls_b.um_c_266(29, 1);
        UCls_b.um_c_266(29, 2);
        UCls_b.um_c_266(30, 3);
        UCls_b.um_c_266(30, 6);
        UCls_r.um_b_230(30, 7);
        UCls_r.um_a_79(30, 19);
        UCls_r.um_b_230(30, 5);
        UCls_r.um_b_230(30, 4);
        u_oa_c = null;
//#elif DEV_S40V51MB
        effectPool = null;
        sharedAnimatorA = null;
        u_om_a = null;
        sharedAnimatorB = null;
        u_om_b = null;
        u_om_c = null;
        UCls_s.um_a_78(41, 0);
        UCls_c.um_c_266(32, 1);
        UCls_c.um_c_266(32, 2);
        UCls_c.um_c_266(33, 3);
        UCls_c.um_c_266(33, 6);
        UCls_s.um_b_230(33, 7);
        UCls_s.um_a_78(33, 19);
        UCls_s.um_b_230(33, 5);
        UCls_s.um_b_230(33, 4);
        u_ob_c = null;
//#elif DEV_S40V5600KB
        effectPool = null;
        sharedAnimatorA = null;
        u_om_a = null;
        sharedAnimatorB = null;
        u_om_b = null;
        u_om_c = null;
        UCls_s.um_a_78(35, 0);
        UCls_c.um_c_266(29, 1);
        UCls_c.um_c_266(29, 2);
        UCls_c.um_c_266(30, 3);
        UCls_c.um_c_266(30, 6);
        UCls_s.um_b_230(30, 7);
        UCls_s.um_a_78(30, 19);
        UCls_s.um_b_230(30, 5);
        UCls_s.um_b_230(30, 4);
        u_ob_c = null;
//#elif DEV_C702 || DEV_S40V6C300
        effectPool = null;
        sharedAnimatorA = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
//#elif DEV_KU990
        effectPool = null;
        sharedAnimatorA = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        k_ob_d = null;
        k_ob_e = null;
        SpriteFrameCache.km_a_105(41, 0);
        SpriteFrameCache.km_b_419(32, 1);
        SpriteFrameCache.km_b_419(32, 2);
        AlphaSpriteFrameCache.km_c_522(33, 3);
        AlphaSpriteFrameCache.km_c_522(33, 6);
        SpriteFrameCache.km_b_419(33, 7);
        SpriteFrameCache.km_a_105(33, 19);
        SpriteFrameCache.km_b_419(33, 5);
        SpriteFrameCache.km_b_419(33, 4);
        sharedAnimatorC = null;
//#elif DEV_GS290 || DEV_KP500
        effectPool = null;
        k_ob_a = null;
        u_oo_a = null;
        k_ob_c = null;
        u_oo_b = null;
        u_oo_c = null;
        UCls_v.um_a_76(37, 0);
        UCls_c.um_c_283(29, 1);
        UCls_c.um_c_283(29, 2);
        UCls_c.um_c_283(30, 3);
        UCls_c.um_c_283(30, 6);
        UCls_v.um_b_246(30, 7);
        UCls_v.um_a_76(30, 19);
        UCls_v.um_b_246(30, 5);
        UCls_v.um_b_246(30, 4);
        u_ob_c = null;
//#elif CFG_screenHeight_304
        effectPool = null;
        sharedAnimatorA = null;
        u_on_a = null;
        sharedAnimatorB = null;
        u_on_b = null;
        u_on_c = null;
//#elif DEV_KM900
        effectPool = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
        KCls_v.um_a_76(35, 0);
        UCls_c.um_c_286(29, 1);
        KCls_v.um_b_249(29, 2);
        UCls_c.um_c_286(30, 3);
        UCls_c.um_c_286(30, 6);
        KCls_v.um_b_249(30, 7);
        KCls_v.um_a_76(30, 19);
        KCls_v.um_b_249(30, 5);
        KCls_v.um_b_249(30, 4);
        k_ob_f = null;
//#elif DEV_V8
        effectPool = null;
        sharedAnimatorA = null;
        u_om_a = null;
        sharedAnimatorB = null;
        u_om_b = null;
        u_om_c = null;
        UCls_r.um_a_75(35, 0);
        UCls_b.um_c_260(29, 1);
        UCls_b.um_c_260(29, 2);
        UCls_b.um_c_260(30, 3);
        UCls_b.um_c_260(30, 6);
        UCls_r.um_b_225(30, 7);
        UCls_r.um_a_75(30, 19);
        UCls_r.um_b_225(30, 5);
        UCls_r.um_b_225(30, 4);
        u_oa_c = null;
//#elif DEV_GTM8800
        effectPool = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
        KCls_v.um_a_78(37, 0);
        KCls_v.um_b_250(29, 1);
        KCls_v.um_b_250(29, 2);
        UCls_c.um_c_288(30, 3);
        UCls_c.um_c_288(30, 6);
        KCls_v.um_b_250(30, 7);
        KCls_v.um_a_78(30, 19);
        KCls_v.um_b_250(30, 5);
        KCls_v.um_b_250(30, 4);
        k_ob_f = null;
//#elif DEV_SGHI900
        effectPool = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
        UCls_u.um_a_77(37, 0);
        UCls_u.um_b_243(29, 1);
        UCls_u.um_b_243(29, 2);
        UCls_c.um_c_282(30, 3);
        UCls_c.um_c_282(30, 6);
        UCls_u.um_b_243(30, 7);
        UCls_u.um_a_77(30, 19);
        UCls_u.um_b_243(30, 5);
        UCls_u.um_b_243(30, 4);
        k_ob_f = null;
//#elif DEV_F480 || DEV_S8000
        effectPool = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
//#elif DEV_Z140V || DEV_ZV10
        effectPool = null;
        sharedAnimatorA = null;
        u_oj_a = null;
        sharedAnimatorB = null;
        u_oj_b = null;
        u_oj_c = null;
        UCls_l.um_a_79(35, 0);
        UCls_s.um_c_268(29, 1);
        UCls_s.um_c_268(29, 2);
        UCls_s.um_c_268(30, 3);
        UCls_s.um_c_268(30, 6);
        UCls_l.um_b_232(30, 7);
        UCls_l.um_a_79(30, 19);
        UCls_l.um_b_232(30, 5);
        UCls_l.um_b_232(30, 4);
        u_og_c = null;
//#elif CFG_screenHeight_360
        k_aoo_a = null;
        k_ob_a = null;
        k_ob_b = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        k_ob_e = null;
//#elif DEV_X1
        effectPool = null;
        k_ob_a = null;
        u_op_a = null;
        u_ob_b = null;
        u_op_b = null;
        u_op_c = null;
//#else
        effectPool = null;
        sharedAnimatorA = null;
        sharedAlphaAnimatorA = null;
        sharedAnimatorB = null;
        sharedAlphaAnimatorB = null;
        sharedAlphaAnimatorC = null;
//#endif
    }

    static void initEffectPool() {
//#if CFG_screenHeight_360
        if (k_aoo_a == null) {
            k_aoo_a = new AlphaSpriteAnimator[40];
            k_ai_a = new int[160];
//#else
        if (effectPool == null) {
            effectPool = new AlphaSpriteAnimator[40];
            effectPoolData = new int[160];
//#endif

//#if CFG_screenHeight_360
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                k_aoo_a[var0] = new AlphaSpriteAnimator(false);
//#else
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                effectPool[var0] = new AlphaSpriteAnimator(false);
//#endif
            }
        } else {
//#if DEV_S40V3A
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_65();
                effectPool[var1].um_c_258();
//#elif DEV_S40V51MB || DEV_S40V5600KB
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_64();
                effectPool[var1].um_c_258();
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_65();
                effectPool[var1].um_c_260();
//#elif DEV_GS290 || DEV_KP500
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_62();
                effectPool[var1].um_c_275();
//#elif DEV_KE970
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_62();
                effectPool[var1].um_c_254();
//#elif DEV_KM900
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_62();
                effectPool[var1].um_c_278();
//#elif DEV_KS360
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_61();
                effectPool[var1].um_c_255();
//#elif DEV_V8
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_61();
                effectPool[var1].um_c_252();
//#elif DEV_GTM8800
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_64();
                effectPool[var1].um_c_280();
//#elif DEV_SGHI900
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_63();
                effectPool[var1].um_c_274();
//#elif DEV_F480 || DEV_S8000
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_63();
                effectPool[var1].um_c_277();
//#elif DEV_C702
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_63();
                effectPool[var1].um_c_256();
//#elif DEV_KURARA
            for (int var1 = 0; var1 < k_aoo_a.length; var1++) {
                k_aoo_a[var1].um_a_61();
                k_aoo_a[var1].um_c_275();
//#elif DEV_P100
            for (int var1 = 0; var1 < k_aoo_a.length; var1++) {
                k_aoo_a[var1].um_a_63();
                k_aoo_a[var1].um_c_276();
//#elif DEV_X1
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].um_a_68();
                effectPool[var1].um_c_277();
//#else
            for (int var1 = 0; var1 < effectPool.length; var1++) {
                effectPool[var1].stop();
                effectPool[var1].release();
//#endif
            }

//#if CFG_screenHeight_360
            for (int var2 = 0; var2 < k_ai_a.length; var2++) {
                k_ai_a[var2] = 0;
//#else
            for (int var2 = 0; var2 < effectPoolData.length; var2++) {
                effectPoolData[var2] = 0;
//#endif
            }
        }
    }

//#if DEV_F480 || DEV_GTM8800 || DEV_S40V3A || DEV_S40V6C300 || DEV_S8000 || DEV_Z140V || DEV_ZV10
    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#elif DEV_S40V51MB || DEV_S40V5600KB || DEV_SGHI900
    static void um_a_88(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#elif DEV_C702 || DEV_GS290 || DEV_KM900 || DEV_KP500
    static void um_a_87(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#elif DEV_KE970
    static void um_a_86(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#elif DEV_KS360 || DEV_V8
    static void um_a_85(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#elif DEV_KURARA
    static void um_a_87(int var0, int var1, int var2, int var3, int var4) {
        k_ai_a[var0 << 2] = var1;
        k_ai_a[(var0 << 2) + 1] = var2;
        k_ai_a[(var0 << 2) + 2] = var3;
        k_ai_a[(var0 << 2) + 3] = 1;
//#elif DEV_P100
    static void um_a_89(int var0, int var1, int var2, int var3, int var4) {
        k_ai_a[var0 << 2] = var1;
        k_ai_a[(var0 << 2) + 1] = var2;
        k_ai_a[(var0 << 2) + 2] = var3;
        k_ai_a[(var0 << 2) + 3] = 1;
//#elif DEV_X1
    static void um_a_93(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 << 2] = var1;
        effectPoolData[(var0 << 2) + 1] = var2;
        effectPoolData[(var0 << 2) + 2] = var3;
        effectPoolData[(var0 << 2) + 3] = 1;
//#else
    static void queueEffectDraw(int var0, int var1, int var2, int var3, int var4) {
        effectPoolData[var0 * 4 + 0] = var1;
        effectPoolData[var0 * 4 + 1] = var2;
        effectPoolData[var0 * 4 + 2] = var3;
        effectPoolData[var0 * 4 + 3] = var4;
//#endif
    }

//#if CFG_useCallSerially
    static void um_g_313() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_235(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_S40V6C300
    static void um_h_323() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_238(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_GS290 || DEV_KP500
    static void km_h_611() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_251(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_KE970
    static void um_h_317() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_232(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_KM900
    static void km_h_611() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_254(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_KS360
    static void um_h_318() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_232(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_V8
    static void um_g_307() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_230(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_GTM8800
    static void km_h_611() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_255(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_SGHI900
    static void km_h_611() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_248(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif CFG_screenHeight_480
    static void um_h_346() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_254(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_F480
    static void um_h_343() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_253(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_Z140V || DEV_ZV10
    static void um_g_316() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_237(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_C702
    static void um_h_319() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = effectPool[var0]).isStopped) {
                        effectPoolData[(var0 << 2) + 3] = 0;
                    } else if (effectPoolData[(var0 << 2) + 3] == 1) {
                        effectPool[var0].um_b_234(effectPoolData[var0 << 2], effectPoolData[(var0 << 2) + 1], effectPoolData[(var0 << 2) + 2], 0);
                        effectPoolData[(var0 << 2) + 3] = 0;
//#elif DEV_KURARA
    static void um_h_342() {
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                if (k_aoo_a[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = k_aoo_a[var0]).isStopped) {
                        k_ai_a[(var0 << 2) + 3] = 0;
                    } else if (k_ai_a[(var0 << 2) + 3] == 1) {
                        k_aoo_a[var0].um_b_251(k_ai_a[var0 << 2], k_ai_a[(var0 << 2) + 1], k_ai_a[(var0 << 2) + 2], 0);
                        k_ai_a[(var0 << 2) + 3] = 0;
//#elif DEV_P100
    static void um_h_342() {
        if (k_aoo_a != null) {
            for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
                if (k_aoo_a[var0] != null) {
                    AlphaSpriteAnimator var1;
                    if ((var1 = k_aoo_a[var0]).isStopped) {
                        k_ai_a[(var0 << 2) + 3] = 0;
                    } else if (k_ai_a[(var0 << 2) + 3] == 1) {
                        k_aoo_a[var0].um_b_252(k_ai_a[var0 << 2], k_ai_a[(var0 << 2) + 1], k_ai_a[(var0 << 2) + 2], 0);
                        k_ai_a[(var0 << 2) + 3] = 0;
//#else
    static void drawQueuedEffects() {
        if (effectPool != null) {
            for (int var0 = 0; var0 < effectPool.length; var0++) {
                if (effectPool[var0] != null) {
                    if (effectPool[var0].isStopped) {
                        effectPoolData[var0 * 4 + 3] = 0;
                    } else if (effectPoolData[var0 * 4 + 3] == 1) {
                        effectPool[var0].draw(effectPoolData[var0 * 4 + 0], effectPoolData[var0 * 4 + 1], effectPoolData[var0 * 4 + 2], 0);
                        effectPoolData[var0 * 4 + 3] = 0;
//#endif
                    }
                }
            }
        }
    }

    static void updateEffects(int var0) {
//#if CFG_screenHeight_360
        if (k_aoo_a != null) {
//#else
        if (effectPool != null) {
//#endif
            int[] var1 = null;

//#if DEV_S40V3A
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_73(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_258();
//#elif DEV_S40V51MB || DEV_S40V5600KB
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_72(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_258();
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_73(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_260();
//#elif DEV_GS290 || DEV_KP500
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_70(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_275();
//#elif DEV_KE970
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_70(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_254();
//#elif DEV_KM900
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_70(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_278();
//#elif DEV_KS360
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_69(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_255();
//#elif DEV_V8
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_69(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_252();
//#elif DEV_GTM8800
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_72(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_280();
//#elif DEV_SGHI900
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_71(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_274();
//#elif DEV_F480 || DEV_S8000
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_72(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_277();
//#elif DEV_C702
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_71(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_256();
//#elif DEV_KURARA
            for (int var2 = 0; var2 < k_aoo_a.length; var2++) {
                if (k_aoo_a[var2] != null && k_aoo_a[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = k_aoo_a[var2]).isStopped) {
                        k_aoo_a[var2].um_a_70(var0);
                    } else if ((var3 = k_aoo_a[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), k_aoo_a[var2].maybeOwnerId);
                        k_aoo_a[var2].um_c_275();
//#elif DEV_P100
            for (int var2 = 0; var2 < k_aoo_a.length; var2++) {
                if (k_aoo_a[var2] != null && k_aoo_a[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = k_aoo_a[var2]).isStopped) {
                        k_aoo_a[var2].um_a_72(var0);
                    } else if ((var3 = k_aoo_a[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), k_aoo_a[var2].maybeOwnerId);
                        k_aoo_a[var2].um_c_276();
//#elif DEV_X1
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    AlphaSpriteAnimator var3;
                    if (!(var3 = effectPool[var2]).isStopped) {
                        effectPool[var2].um_a_76(var0);
                    } else if ((var3 = effectPool[var2]).isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].um_c_277();
//#else
            for (int var2 = 0; var2 < effectPool.length; var2++) {
                if (effectPool[var2] != null && effectPool[var2].isAssigned) {
                    if (!effectPool[var2].isStopped) {
                        effectPool[var2].update(var0);
                    } else if (effectPool[var2].isAssigned) {
                        RacingGame.insertIntDescending(var1 = RacingGame.growIntArray(var1, 1), effectPool[var2].maybeOwnerId);
                        effectPool[var2].release();
//#endif
                    }
                }
            }

            if (var1 != null) {
//#if CFG_skipNotifyDestroyedOnExit
                for (int var4 = 0; var4 < var1.length; var4++) {
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var1[var4], 4);
//#else
                for (int var3 = 0; var3 < var1.length; var3++) {
                    RacingGame.dynamicRoadObjects = RacingGame.removeIntRange(RacingGame.dynamicRoadObjects, var1[var3], 4);
//#endif

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                    for (int var5 = 0; var5 < effectPool.length; var5++) {
                        if (effectPool[var5].maybeOwnerId > var1[var4]) {
                            effectPool[var5].maybeOwnerId -= 4;
//#elif CFG_screenHeight_360
                    for (int var5 = 0; var5 < k_aoo_a.length; var5++) {
                        if (k_aoo_a[var5].maybeOwnerId > var1[var4]) {
                            k_aoo_a[var5].maybeOwnerId -= 4;
//#else
                    for (int var4 = 0; var4 < effectPool.length; var4++) {
                        if (effectPool[var4].maybeOwnerId > var1[var3]) {
                            effectPool[var4].maybeOwnerId -= 4;
//#endif
                        }
                    }
                }
            }
        }
    }

    static int findFreeEffectSlot() {
//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = effectPool[var0]).isAssigned) {
//#elif CFG_screenHeight_360
        for (int var0 = 0; var0 < k_aoo_a.length; var0++) {
            AlphaSpriteAnimator var1;
            if (!(var1 = k_aoo_a[var0]).isAssigned) {
//#else
        for (int var0 = 0; var0 < effectPool.length; var0++) {
            if (!effectPool[var0].isAssigned) {
//#endif
                return var0;
            }
        }

        return 0;
    }

    static int[] projectToScreen(int var0, int var1, int var2, int var3) {
        int var4;
        if ((var4 = GameEngine.fixedToInt(RacingGame.slotDirZ[var0] * var2) + RacingGame.slotCameraDepth[var0] + 1 >> 1 << 1) <= 0) {
            return null;
        }

//#if CFG_skipNotifyDestroyedOnExit
        var1 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * var2) + var1 + RacingGame.slotCameraX[var0];
        var2 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * var2) + RacingGame.maybeSlotCameraY[var0];
        var1 = RacingGame.screenCenterX + var1 * RacingGame.maybeCameraPresetParam / var4;
        var0 = RacingGame.maybeCameraPreset - var2 * RacingGame.maybeCameraPresetParam / var4;
//#else
        int var5 = GameEngine.fixedToInt(RacingGame.slotDirX[var0] * var2) + var1 + RacingGame.slotCameraX[var0];
        int var6 = GameEngine.fixedToInt(RacingGame.slotDirY[var0] * var2) + RacingGame.maybeSlotCameraY[var0];
        var5 = RacingGame.screenCenterX + var5 * RacingGame.maybeCameraPresetParam / var4;
        int var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var4;
//#endif
        if (var3 > 0) {
//#if CFG_skipNotifyDestroyedOnExit
            var2 += var3;
            var0 = RacingGame.maybeCameraPreset - var2 * RacingGame.maybeCameraPresetParam / var4;
//#else
            var6 += var3;
            var7 = RacingGame.maybeCameraPreset - var6 * RacingGame.maybeCameraPresetParam / var4;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
//#else
        int var8;
//#endif
        label17: {
//#if CFG_skipNotifyDestroyedOnExit
            var2 = RacingGame.cameraDistanceBehind;
            if (var4 > var2) {
//#else
            int var9 = RacingGame.cameraDistanceBehind;
            if (var4 > var9) {
//#endif
                var4 -= 40;
//#if CFG_skipNotifyDestroyedOnExit
                if (var4 < var2) {
                    var2 = GameEngine.FIXED_ONE;
//#else
                if (var4 < var9) {
                    var8 = GameEngine.FIXED_ONE;
//#endif
                    break label17;
                }
            }

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_SGHI900 || DEV_V8 || DEV_X1
            var2 = (1087 << DeviceConfig.fixedPointShift) / var4;
//#elif DEV_KU990
            var8 = (1087 << DeviceConfig.fixedPointShift) / var4;
//#elif CFG_spriteScratchBufferSize_80100
            var2 = (450 << DeviceConfig.fixedPointShift) / var4;
//#elif DEV_Z140V || DEV_ZV10
            var2 = (750 << DeviceConfig.fixedPointShift) / var4;
//#else
            var8 = (750 << DeviceConfig.fixedPointShift) / var4;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        int[] var5;
        (var5 = new int[3])[0] = var1;
        var5[1] = var0;
        var5[2] = var2;
        return var5;
//#else
        int[] var10;
        (var10 = new int[3])[0] = var5;
        var10[1] = var7;
        var10[2] = var8;
        return var10;
//#endif
    }
}
