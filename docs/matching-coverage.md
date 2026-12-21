# Name propagation coverage (reference: W810)

Generated from `python ssasr.py propagate W810` (matching version of 2026-12-11; later improvements raise some rows, e.g. KU990 now reaches 16/16 classes, 401/513 fields). Counts are reference names found in the other build by bytecode matching.

| build | classes | fields | methods |
|---|---|---|---|
| 1M_LG_KU990_EN_IGP_EU_TS_117 | 16/16 | 401/513 | 259/297 |
| LG_KM900_EN_IGP_EU_TS_117_GT505 | 13/16 | 296/513 | 89/297 |
| SAMSUNG_GTM8800_GTS5230_GTM7600_GTS8300_EN_IGP_EU_TS_103 | 13/16 | 272/513 | 89/297 |
| SAMSUNG_SGHI900_EN_IGP_EU_TS_101 | 13/16 | 272/513 | 89/297 |
| Samsung_GT_S8000_EN_IGP_EU_TS_128 | 13/16 | 283/513 | 89/297 |
| Samsung_SGH_F480_EN_IGP_EU_TS_116 | 13/16 | 286/513 | 92/297 |
| SonyEricsson_Kurara_EN_IGP_EU_TS_101_Vivaz | 13/16 | 265/513 | 90/297 |
| SonyEricsson_P100_EN_IGP_EU_TS_100_SATIO | 13/16 | 265/513 | 90/297 |
| N_s40v3a | 12/16 | 254/513 | 89/297 |
| N_s40v5-600kB | 12/16 | 255/513 | 89/297 |
| N_s40v6-C3-00 | 12/16 | 254/513 | 89/297 |
| LG_GS290_EN_IGP_EU_TS_118 | 12/16 | 258/513 | 89/297 |
| LG_KE970_EN_IGP_EU_118 | 12/16 | 289/513 | 88/297 |
| LG_KP500_EN_IGP_EU_TS_116 | 12/16 | 258/513 | 89/297 |
| LG_KS360_EN_IGP_EU_118 | 12/16 | 251/513 | 88/297 |
| Motorola_V8_EN_IGP_EU_116 | 12/16 | 258/513 | 93/297 |
| Samsung_Z140V_EN_IGP_EU_119_L700 | 12/16 | 259/513 | 87/297 |
| Samsung_ZV10_EN_IGP_EU_117 | 12/16 | 259/513 | 89/297 |
| SonyEricsson_C702_EN_IGP_EU_116_C905 | 12/16 | 293/513 | 88/297 |
| Sony_Ericsson_X1_EN_IGP_EU_TS_122 | 12/16 | 283/513 | 88/297 |
| acing_SonyEricsson_C702_EN_IGP_EU_116_C905 | 12/16 | 293/513 | 88/297 |
| N_s40v5-1MB | 11/16 | 269/513 | 86/297 |
| 600KB_SonyEricsson_K800i_EN_IGP_EU_122 | 10/16 | 198/513 | 82/297 |
| 600KB_SonyEricsson_Susan_EN_IGP_EU_100_K850i | 10/16 | 198/513 | 81/297 |
| 600KB_SonyEricsson_W910i_W910iv_EN_IGP_EU_106 | 10/16 | 198/513 | 82/297 |
| 1MB_SonyEricsson_K800i_EN_IGP_EU_122 | 9/16 | 191/513 | 78/297 |
| 1MB_SonyEricsson_W910i_W910iv_EN_IGP_EU_105 | 9/16 | 191/513 | 78/297 |
| SonyEricsson_W300i_EN_IGP_EU_127_W200i | 4/16 | 0/513 | 3/297 |
| N_s40v2 | 2/16 | 0/513 | 0/297 |
| N_s40v2a-N6101 | 2/16 | 0/513 | 0/297 |
| N_s40v2a-N5200 | 1/16 | 0/513 | 0/297 |
| N_s40v3 | 1/16 | 0/513 | 0/297 |
| N_s40v3a-N5000d | 1/16 | 0/513 | 0/297 |
| N_s60v2 | 1/16 | 0/513 | 0/297 |
| LG_U8330_EN_IGP_EU_125 | 1/16 | 0/513 | 0/297 |
| LG_U8360_EN_IGP_EU_124 | 1/16 | 0/513 | 0/297 |
| LG_U880_EN_IGP_EU_104 | 1/16 | 0/513 | 0/297 |
| Motorola_K1_EN_IGP_EU_122 | 1/16 | 0/513 | 0/297 |
| Motorola_L6_EN_IGP_EU_128 | 1/16 | 0/513 | 0/297 |
| Motorola_V3_EN_IGP_EU_122 | 1/16 | 0/513 | 0/297 |
| Motorola_v3x_EN_IGP_EU_134_E1000 | 1/16 | 0/513 | 0/297 |
| Samsung_D900_EN_IGP_EU_135 | 1/16 | 0/513 | 0/297 |
| Samsung_SGHE250_EN_IGP_EU_129 | 1/16 | 0/513 | 0/297 |
| Samsung_SGHJ700_EN_IGP_EU_128 | 1/16 | 0/513 | 0/297 |
| Samsung_U600_EN_IGP_EU_139_E900 | 1/16 | 0/513 | 0/297 |
| SonyEricsson_K750_EN_IGP_EU_122 | 1/16 | 0/513 | 0/297 |
| LG_KG800_EN_NONIGP_EU_117 | 0/16 | 0/513 | 0/297 |

27 of 47 builds match at least 9 of 16 named classes (the high tier). The mid and lite tiers match almost nothing: see the finding in `docs/PLAN.md`.
