//#if CFG_hasModuleRemapTables
interface UIfc_a {
    int[] u_ai_a = new int[]{10, 15, 20};
//#if DEV_C702
    int u_i_h = DeviceConfig.screenHeight >> 2;
    int u_i_i = DeviceConfig.screenWidth / 3;
    int u_i_j = DeviceConfig.screenWidth / 14;
    int[] u_ai_b = new int[]{0, (u_i_j << 1) / 3};
//#else
    int u_i_i = DeviceConfig.screenHeight >> 2;
    int u_i_j = DeviceConfig.screenWidth / 3;
    int u_i_k = DeviceConfig.screenWidth / 14;
    int[] u_ai_b = new int[]{0, (u_i_k << 1) / 3};
//#endif
    int[] u_ai_c = new int[]{1, 3, 5};
    int[] u_ai_d = new int[]{u_ai_c[0] * 14, u_ai_c[1] * 14, u_ai_c[2] * 14};
    int[] u_ai_e = new int[]{5, 4, 3};
    int[] u_ai_f = new int[]{
        1,
        0,
        1,
        0,
        1,
        0,
        1,
        0,
        1,
        0,
        1,
        0,
        1,
        0,
        3,
        3,
        3,
        2,
        2,
        0,
        1,
        0,
        1,
        2,
        2,
        3,
        3,
        3,
        5,
        5,
        5,
        4,
        3,
        2,
        1,
        0,
        2,
        3,
        4,
        5,
        5,
        5,
        7,
        6,
        6,
        5,
        4,
        3,
        1,
        3,
        4,
        5,
        6,
        6,
        7,
        7,
        8,
        8,
        7,
        6,
        5,
        4,
        2,
        2,
        4,
        5,
        6,
        7,
        8,
        8,
        9,
        8,
        7,
        6,
        5,
        3,
        2,
        2,
        3,
        5,
        6,
        7,
        8,
        9,
        9,
        9,
        8,
        7,
        6,
        4,
        1,
        4,
        6,
        7,
        8,
        9,
        9,
        9
    };
    int[] u_ai_g = new int[]{0, 25, 55, 100};
}

//#endif