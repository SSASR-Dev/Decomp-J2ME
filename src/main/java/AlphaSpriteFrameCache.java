//#if !CFG_skipNotifyDestroyedOnExit
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class AlphaSpriteFrameCache {
    private int decodedPaletteIndex;
    private int[] argbPixels;
    private byte[] indexedPixels;
    private int[][] palettes;
    private Image[][] scaledImages;
    private short[] frameBounds;
    private short[] animationFrames;
    private int animationFrameCount;
    private boolean isScaledMode;
    private static boolean useScaledFrames;
    private static Hashtable cache;
    private static int currentPalette;
    private static boolean isPaletteCrossFadeEnabled;
    private static int currentFade;

    private AlphaSpriteFrameCache(boolean var0) {
        this.isScaledMode = var0;
    }

    public static void initCache(boolean var0) {
        if (cache != null) {
            reportCacheError(null, 3);
        } else {
            cache = new Hashtable();
            useScaledFrames = var0;
//#if DEV_KU990
        }
    }

    public static void km_a_87() {
        if (cache == null) {
            reportCacheError(null, 0);
        } else {
            cache.clear();
            cache = null;
//#else
//#endif
        }
    }

    private static void putEntry(Integer var0, AlphaSpriteFrameCache var1) {
        if (cache == null) {
            reportCacheError(null, 0);
        } else if (var1 == null) {
            reportCacheError(var0, 1);
        } else if (cache.put(var0, var1) != null) {
            reportCacheError(var0, 2);
        }
    }

    private static AlphaSpriteFrameCache getEntry(Integer var0) {
        if (cache == null) {
            reportCacheError(null, 0);
            return null;
        } else {
            return (AlphaSpriteFrameCache)cache.get(var0);
        }
    }

    private static AlphaSpriteFrameCache removeEntry(Integer var0) {
        if (cache == null) {
            reportCacheError(null, 0);
            return null;
        } else {
            return (AlphaSpriteFrameCache)cache.remove(var0);
        }
    }

    private static Integer makeKey(int var0, int var1, boolean var2, boolean var3) {
        int var4 = (var0 << 10) + var1 + ((var2 ? 1 : 0) << 30) + ((var3 ? 1 : 0) << 31);
        return new Integer(var4);
    }

    private static void reportCacheError(Integer var0, int var1) {
        if (var0 != null) {
        }
    }

    private static int preparePalette(AlphaSpriteFrameCache var0, int var1, int var2, boolean var3) {
        AnimatedSprite var4;
        if (var3) {
            var4 = RacingGame.raceSprites[var1];
        } else {
            var4 = RacingGame.menuSprites[var1];
        }

        if (var0.palettes == null) {
            var0.palettes = new int[var4.paletteCount][];
        }

        int var5 = 0;
        if (var2 >= 0 && var2 < var0.palettes.length && var0.palettes[var2] == null) {
            if (DeviceConfig.useShortPixelBuffer) {
                if (var0.palettes[var2] == null) {
                    var0.palettes[var2] = new int[var4.palettesArgb4444[var2].length];
                }

                for (int var6 = 0; var6 < var4.palettesArgb4444[var2].length; var6++) {
                    var0.palettes[var2][var6] = var4.palettesArgb4444[var2][var6] << 12;
                    if ((var4.palettesArgb4444[var2][var6] & '\uf000') == 0) {
                        var5 = var6;
                        break;
                    }
                }
            } else {
                if (var0.palettes[var2] == null) {
                    var0.palettes[var2] = new int[var4.palettes[var2].length];
                    System.arraycopy(var4.palettes[var2], 0, var0.palettes[var2], 0, var4.palettes[var2].length);
                }

                for (int var7 = 0; var7 < var4.palettes[var2].length; var7++) {
                    if ((var4.palettes[var2][var7] & 0xFF000000) == 0) {
                        var5 = var7;
                        break;
                    }
                }
            }
        }

        return var5;
    }

    private static void renderFramePixels(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        AlphaSpriteFrameCache var5;
        if ((var5 = getEntry(makeKey(var0, var1, false, var3))) == null) {
            (var5 = new AlphaSpriteFrameCache(var4)).decodedPaletteIndex = -1;
        }

        AnimatedSprite var6;
        if (var3) {
            var6 = RacingGame.raceSprites[var0];
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (var6.moduleDataBlob != null) {
            if (var2 == null) {
                for (int var8 = 0; var8 < var6.paletteCount; var8++) {
                    var7 = preparePalette(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < var2.length; var9++) {
                    var7 = preparePalette(var5, var0, var2[var9], var3);
                }
            }
        }

        boolean var10 = false;
        int[] var11 = new int[4];
        var6.getFrameBounds(var11, var1, 0, 0, 0);
        int var12 = var11[0];
        int var13 = var11[1];
        int var14 = var11[2] - var11[0];
        int var15 = var11[3] - var11[1];
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        var11 = new int[var14 * var15];

        for (int var16 = 0; var16 < var11.length; var16++) {
            var11[var16] = var7;
        }

        byte var17 = var6.frameModuleCount[var1];
        int var18 = var6.frameFirstModule[var1];

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = var6.frameModuleModuleId[var18] & 255;
            if (!DeviceConfig.hasShapeModules || var6.moduleType[var20] == 0) {
                int var21 = var6.frameModuleOffsetX[var18] - var12;
                int var22 = var6.frameModuleOffsetY[var18] - var13;
                byte var23 = var6.frameModuleFlags[var18];
                short var24;
                short var25;
                if (DeviceConfig.useShortModuleDimensions) {
                    var24 = var6.moduleWidthShort[var20];
                    var25 = var6.moduleHeightShort[var20];
                } else {
                    var24 = var6.moduleWidth[var20];
                    var25 = var6.moduleHeight[var20];
                }

                boolean var26 = (var23 & 1) != 0;
                boolean var27 = (var23 & 2) != 0;
                if (var6.moduleDataBlob != null) {
                    decodeModulePixels(var6, var20);
                    var10 = true;
                } else if (var6.moduleImages != null && var6.moduleImages[var6.currentPalette] != null && var6.moduleImages[var6.currentPalette][var20] != null
                    )
                 {
                    RacingGame.getImageRgb(var6.moduleImages[var6.currentPalette][var20], RacingGame.scanlineBuffer, 0, var24, 0, 0, var24, var25);
                    var10 = false;
                    var5.decodedPaletteIndex = var6.currentPalette;
                }

                int var28 = 0;
                int var29;
                short var30;
                byte var31;
                if (var27) {
                    var29 = var25 - 1;
                    var30 = -1;
                    var31 = -1;
                } else {
                    var29 = 0;
                    var30 = var25;
                    var31 = 1;
                }

                for (; var29 != var30; var29 += var31) {
                    int var32 = (var22 + var29) * var14 + var21;
                    if (!var26) {
                        for (int var33 = var24; var33-- > 0; var32++) {
                            if (var10) {
                                if (RacingGame.scanlineBuffer[var28] != var7) {
                                    var11[var32] = RacingGame.scanlineBuffer[var28];
                                }
                            } else if ((RacingGame.scanlineBuffer[var28] & 0xFF000000) != 0) {
                                var11[var32] = RacingGame.scanlineBuffer[var28];
                            }

                            var28++;
                        }
                    } else {
                        var28 += var24 - 1;

                        for (int var34 = 0; var34 < var24; var34++) {
                            if (var10) {
                                if (RacingGame.scanlineBuffer[var28 - var34] != var7) {
                                    var11[var32] = RacingGame.scanlineBuffer[var28 - var34];
                                }
                            } else if ((RacingGame.scanlineBuffer[var28 - var34] & 0xFF000000) != 0) {
                                var11[var32] = RacingGame.scanlineBuffer[var28 - var34];
                            }

                            var32++;
                        }

                        var28++;
                    }
                }

                var18++;
            }
        }

        if (var10) {
            if (var5.indexedPixels == null) {
                var5.indexedPixels = new byte[var11.length];

                for (int var35 = 0; var35 < var11.length; var35++) {
                    var5.indexedPixels[var35] = (byte)var11[var35];
                }
            }

            if (var2 == null) {
                for (int var36 = 0; var36 < var6.paletteCount; var36++) {
                    preparePalette(var5, var0, var36, var3);
                }
            } else {
                for (int var37 = 0; var37 < var2.length; var37++) {
                    preparePalette(var5, var0, var2[var37], var3);
                }
            }
        } else {
            var5.argbPixels = var11;
        }

        var5.frameBounds = new short[4];
        var5.frameBounds[0] = (short)var14;
        var5.frameBounds[1] = (short)var15;
        var5.frameBounds[2] = (short)var12;
        var5.frameBounds[3] = (short)var13;
        putEntry(makeKey(var0, var1, false, var3), var5);
    }

    private static void renderScaledFrames(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        AnimatedSprite var6;
        if (var4) {
            var6 = RacingGame.raceSprites[var0];
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = var6.paletteCount;
        int var8 = var6.currentPalette;
        if (var2 != null) {
            var8 = var2[0];
        }

        AlphaSpriteFrameCache var9;
        if ((var9 = getEntry(makeKey(var0, var1, false, var4))) == null) {
            (var9 = new AlphaSpriteFrameCache(var5)).frameBounds = new short[var3 << 2];
            var9.scaledImages = new Image[var7][];
        }

        short[] var10 = var9.frameBounds;
        Image[][] var11 = var9.scaledImages;
        if (var9.scaledImages[var8] == null) {
            int[] var12 = new int[4];
            int var13 = var1;
            var6.getFrameBounds(var12, var13, 0, 0, 0);
            int var14 = var12[0];
            int var15 = var12[1];
            int var16 = var12[2] - var14;
            int var17 = var12[3] - var15;
            if (var16 * var17 > RacingGame.scanlineBuffer.length) {
                RacingGame.scanlineBuffer = null;
                AnimatedSprite.sharedDecodeBuffer = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                RacingGame.scanlineBuffer = new int[var16 * var17];
                AnimatedSprite.sharedDecodeBuffer = RacingGame.scanlineBuffer;
            }

            Image var18;
            Graphics var19;
            int var20 = (var19 = (var18 = Image.createImage(var16, var17)).getGraphics()).getDisplayColor(16711935) & 16777215;
            var19.setColor(16711935);
            var19.fillRect(0, 0, var16, var17);
            if (var2 != null) {
                var6.setCurrentPalette(var2[0]);
            }

            int var21 = -var14;
            int var22 = -var15;
            int var23 = var21;
            int var24 = var13;
            Graphics var25 = var19;
            var6.drawFrame(var25, var24, var23, var22, 0, 0, 0);
            RacingGame.getImageRgb(var18, RacingGame.scanlineBuffer, 0, var16, 0, 0, var16, var17);
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            int[] var26 = new int[var16 * var17];
            var11[var8] = new Image[var3];

            for (int var27 = 0; var27 < var3; var27++) {
                int var28;
                int var29 = ((var28 = var27 + 1) << DeviceConfig.fixedPointShift) / var3;
                int var30 = GameEngine.fixedToInt(var16 * var29);
                int var31 = GameEngine.fixedToInt(var17 * var29);
                if (var30 < 1) {
                    var30 = 1;
                }

                if (var31 < 1) {
                    var31 = 1;
                }

                var10[var27 << 2] = (short)var30;
                var10[(var27 << 2) + 1] = (short)var31;
                var10[(var27 << 2) + 2] = (short)GameEngine.fixedToInt(var12[0] * var29);
                var10[(var27 << 2) + 3] = (short)GameEngine.fixedToInt(var12[1] * var29);

                for (int var32 = 0; var32 < var31; var32++) {
                    for (int var33 = 0; var33 < var30; var33++) {
                        int var34;
                        var14 = ((var34 = var33 - (var30 >> 1)) << DeviceConfig.fixedPointShift) / var29 + (var16 >> 1);
                        int var35;
                        var15 = ((var35 = var32 - (var31 >> 1)) << DeviceConfig.fixedPointShift) / var29 + (var17 >> 1);
                        if (var14 < 0) {
                            var14 = 0;
                        }

                        if (var14 >= var16) {
                            var14 = var16 - 1;
                        }

                        if (var15 < 0) {
                            var15 = 0;
                        }

                        if (var15 >= var17) {
                            var15 = var17 - 1;
                        }

                        int var36;
                        if (((var36 = RacingGame.scanlineBuffer[var14 + var15 * var16]) & 16777215) == var20) {
                            var36 = 16711935;
                        }

                        var26[var33 + var32 * var30] = var36;
                    }
                }

                var11[var8][var27] = Image.createRGBImage(var26, var30, var31, true);
            }

            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            putEntry(makeKey(var0, var1, false, var4), var9);
        }
    }

    private static int scaleToPercent(int var0) {
        return GameEngine.fixedToInt(var0 * 100);
    }

    private static void decodeFrameToArgb(AlphaSpriteFrameCache var0, int var1, int var2, int var3, int var4, boolean var5, int var6, boolean var7) {
        int var8 = currentPalette;
        boolean var9 = false;
        if (var7) {
            var9 = false;
        } else {
            var9 = isPaletteCrossFadeEnabled;
        }

        int var10 = currentFade;
        if (var6 == 0) {
            var6 = currentFade;
        }

        int[] var11 = null;
        byte[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        if (var0.indexedPixels != null && (var0.argbPixels == null || var8 != var0.decodedPaletteIndex)) {
            if (var8 > var0.palettes.length - 1) {
                var8 = 0;
            }

            var11 = var0.palettes[var8];
            if (var9) {
                if (var8 + 1 <= var0.palettes.length - 1) {
                    if (var10 != -1) {
                        var13 = new int[var0.palettes[var8 + 1].length];

                        for (int var15 = 0; var15 < var13.length; var15++) {
                            var13[var15] = (var0.palettes[var8 + 1][var15] & 0xFF) * var10 >> 8;
                        }
                    } else {
                        var13 = var0.palettes[var8 + 1];
                    }
                } else {
                    var9 = false;
                }
            }

            var12 = var0.indexedPixels;
        } else {
            var14 = var0.argbPixels;
        }

        int var16 = var0.frameBounds[0] & '\uffff';
        int var17 = var0.frameBounds[1] & '\uffff';
        short var18 = var0.frameBounds[2];
        short var19 = var0.frameBounds[3];
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = GameEngine.fixedToInt(var18 * var1);
        int var25 = GameEngine.fixedToInt(var19 * var1);
        int var26 = GameEngine.fixedToInt((var16 + var18) * var1);
        int var27 = GameEngine.fixedToInt((var17 + var19) * var1);
        int var28 = var26 - var24;
        int var29 = var27 - var25;
        if (var28 != 0 && var29 != 0) {
            int var30;
            byte var31;
            int var32;
            if ((var4 & 1) == 0) {
                if (var2 + var26 > DeviceConfig.screenWidth) {
                    var22 = var2 + var26 - DeviceConfig.screenWidth;
                }

                if (var2 + var24 < 0) {
                    var20 = -(var2 + var24);
                    var2 += var20;
                }

                var30 = var20;
                var32 = var28 - var22;
                var31 = 1;
                var2 += var24;
            } else {
                if (var2 - var24 > DeviceConfig.screenWidth) {
                    var20 = var2 - var24 - DeviceConfig.screenWidth;
                }

                if (var2 - var26 < 0) {
                    var22 = -(var2 - var26);
                    var2 += var22;
                }

                var30 = var28 - 1 - var22;
                var32 = var20 - 1;
                var31 = -1;
                var2 -= var26;
            }

            int var33;
            byte var34;
            int var35;
            if ((var4 & 2) == 0) {
                if (var3 + var27 > DeviceConfig.screenHeight) {
                    var23 = var3 + var27 - DeviceConfig.screenHeight;
                }

                if (var3 + var25 < 0) {
                    var21 = -(var3 + var25);
                    var3 += var21;
                }

                var33 = var21;
                var35 = var29 - var23;
                var34 = 1;
                var3 += var25;
            } else {
                if (var3 - var25 > DeviceConfig.screenHeight) {
                    var21 = var3 - var25 - DeviceConfig.screenHeight;
                }

                if (var3 - var27 < 0) {
                    var23 = -(var3 - var27);
                    var3 += var23;
                }

                var33 = var29 - 1 - var23;
                var35 = var21 - 1;
                var34 = -1;
                var3 -= var27;
            }

            if ((var28 - var20 - var22) * (var29 - var21 - var23) < RacingGame.scanlineBuffer.length && var28 - var20 - var22 > 0 && var29 - var21 - var23 > 0) {
                int var36 = var30;
                int var37 = var33;
                int var38;
                int var39 = var38 = GameEngine.FIXED_ONE * GameEngine.FIXED_ONE / var1;
                int var40;
                if (var31 > 0) {
                    var40 = var36 * var38;
                } else {
                    int var41;
                    var40 = ((var41 = var16 - 1) << DeviceConfig.fixedPointShift) - var22 * var38 + GameEngine.FIXED_ONE - 1;
                }

                int var42 = 0;
                if (var34 > 0) {
                    var42 = var37 * var39;
                } else {
                    int var43;
                    var42 = ((var43 = var17 - 1) << DeviceConfig.fixedPointShift) - var23 * var39 + GameEngine.FIXED_ONE - 1;
                }

                var38 *= var31;
                var39 *= var34;
                int var44 = 0;
                int var45 = var28 - var20 - var22;
                int[] var46 = RacingGame.scanlineBuffer;
                int var47 = 0;
                if (var12 != null) {
                    int var48 = var37;
                    if (var9) {
                        while (var48 != var35) {
                            int var49 = GameEngine.fixedToInt(var42);
                            int var50 = var40;
                            int var51 = var49 * var16;
                            int var52 = var44;
                            if (var49 >= 0 && var49 < var17) {
                                for (int var53 = var36; var53 != var32; var53 += var31) {
                                    int var54 = var50 >> DeviceConfig.fixedPointShift;
                                    int var55 = (var13[var12[var54 + var51] & 0xFF] & 0xFF) << 24 & 0xFF000000;
                                    var46[var44] = var55 + (var11[var12[var54 + var51] & 0xFF] & 16777215);
                                    var44++;
                                    var50 += var38;
                                }
                            } else if (var49 >= 0) {
                                var47++;
                            }

                            var44 = var52 + var45;
                            var42 += var39;
                            var48 += var34;
                        }
                    } else {
                        while (var48 != var35) {
                            int var56 = GameEngine.fixedToInt(var42);
                            int var57 = var40;
                            int var58 = var56 * var16;
                            int var59 = var44;
                            if (var56 >= 0 && var56 < var17) {
                                for (int var60 = var36; var60 != var32; var60 += var31) {
                                    int var61 = var57 >> DeviceConfig.fixedPointShift;
                                    var46[var44] = var11[var12[var61 + var58] & 0xFF];
                                    var44++;
                                    var57 += var38;
                                }
                            } else if (var56 >= 0) {
                                var47++;
                            }

                            var44 = var59 + var45;
                            var42 += var39;
                            var48 += var34;
                        }
                    }
                } else {
                    for (int var62 = var37; var62 != var35; var62 += var34) {
                        int var63 = GameEngine.fixedToInt(var42);
                        int var64 = var40;
                        int var65 = var63 * var16;
                        int var66 = var44;
                        if (var63 >= 0 && var63 < var17) {
                            for (int var67 = var36; var67 != var32; var67 += var31) {
                                int var68 = var64 >> DeviceConfig.fixedPointShift;
                                var46[var44] = var14[var68 + var65];
                                var44++;
                                var64 += var38;
                            }
                        } else if (var63 >= 0) {
                            var47++;
                        }

                        var44 = var66 + var45;
                        var42 += var39;
                    }
                }

                int var69 = (var28 - var20 - var22) * (var29 - var21 - var23 - var47);
                if (var7) {
                    if (var6 != -1) {
                        for (int var70 = 0; var70 < var69; var70++) {
                            var46[var70] &= var6 << 24 | 16777215;
                        }
                    } else {
                        for (int var71 = 0; var71 < var69; var71++) {
                            if (var46[var71] != 16711935) {
                                var46[var71] = -16777216;
                            }
                        }
                    }
                }

                int var72 = var28 - var20 - var22;
                int var73 = var28 - var20 - var22;
                int var74 = var29 - var21 - var23 - var47;
                int var75 = var73;
                int var76 = var3;
                int var77 = var2;
                int var78 = var72;
                int[] var79 = var46;
                Graphics var80 = GameEngine.graphics;
                GameEngine.drawRgb(GameEngine.graphics, var79, 0, var78, var77, var76, var75, var74, true, true, 0);
            }
        }
    }

//#if DEV_KU990
    private static void km_a_180(AlphaSpriteFrameCache var0, int var1, int var2, int var3, int var4) {
        Object[] var5 = null;
        int var6 = (var5 = var0.scaledImages[currentPalette]).length;
        if (var1 > GameEngine.FIXED_ONE) {
            var1 = GameEngine.FIXED_ONE;
        }

        int var7;
        int var8 = (var7 = GameEngine.fixedToInt(var6 * var1 - (GameEngine.FIXED_ONE >> 1) - 1)) << 2;
        short[] var9 = var0.frameBounds;
        var2 += var9[var8 + 2];
        var3 += var9[var8 + 3];
        Image var10;
        GameEngine.drawRegion(
            var10 = (Image)var5[var7], 0, 0, var10.getWidth(), var10.getHeight(), AnimatedSprite.FLAGS_TO_MIDP_TRANSFORM[var4], var2, var3, 20
        );
    }

    private static void km_b_439(AlphaSpriteFrameCache var0, int var1, int var2, int var3, int var4) {
        int var5 = var0.scaledImages[currentPalette].length;
        int var6 = (1 << DeviceConfig.fixedPointShift) / var5;
        int var7;
        int var8 = (var7 = var1 / var6) * var6;
        if (var7 > 0 && var7 <= var5) {
            int var9 = var5 - 1;
            int var10 = var7 - 1;
            int var11 = var0.frameBounds[(var10 << 2) + 1] & '\uffff';
            int var12 = var0.frameBounds[((var10 + 1 <= var5 - 1 ? var10 + 1 : var10) << 2) + 1] & '\uffff';
            int var13 = var0.frameBounds[(var9 << 2) + 0] & '\uffff';
            int var14 = var0.frameBounds[(var9 << 2) + 1] & '\uffff';
            short var15 = var0.frameBounds[(var9 << 2) + 2];
            short var16 = var0.frameBounds[(var9 << 2) + 3];
            int var17 = GameEngine.fixedToInt(var15 * var8);
            int var18 = GameEngine.fixedToInt(var16 * var8);
            int var19 = GameEngine.fixedToInt((var13 + var15) * var8);
            int var20 = GameEngine.fixedToInt((var14 + var16) * var8);
            int var21 = var19 - var17;
            int var22 = var20 - var18;
            if (var21 != 0 && var22 != 0) {
                if ((var4 & 1) == 0) {
                    var2 += var17;
                } else {
                    var2 -= var19;
                }

                if ((var4 & 2) == 0) {
                    var3 += var18;
                } else {
                    var3 -= var20;
                }

                int var23 = (var12 - var11) * (var1 - var8) / var6;
                var3 += var23;
                Image var24;
                GameEngine.drawRegion(
                    var24 = var0.scaledImages[currentPalette][var10],
                    0,
                    0,
                    var24.getWidth(),
                    var24.getHeight(),
                    AnimatedSprite.FLAGS_TO_MIDP_TRANSFORM[var4],
                    var2,
                    var3,
                    20
                );
            }
        }
    }

//#else
//#endif
    private static int getModuleDataOffset(AnimatedSprite var0, int var1) {
        return DeviceConfig.useShortModuleDataOffsets ? var0.moduleDataOffsetShort[var1] & 65535 : var0.moduleDataOffset[var1];
    }

    private static void decodeModulePixels(AnimatedSprite var0, int var1) {
        int var2 = getModuleDataOffset(var0, var1);
        int var3 = var0.getModuleWidth(var1);
        int var4 = var0.getModuleHeight(var1);
        byte[] var5 = var0.moduleDataBlob;
        int var6 = 0;
        int var7 = var3 * var4;
        if (var3 * var4 > RacingGame.scanlineBuffer.length) {
            new StringBuffer()
                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                .append(var3)
                .append(" x ")
                .append(var4)
                .append(" = ")
                .append(var3 * var4)
                .append(" > ")
                .append(RacingGame.scanlineBuffer.length)
                .append(") !!!");
        }

        int[] var8 = RacingGame.scanlineBuffer;
        if (DeviceConfig.supportsPixelCodecIndexRun && var0.pixelEncoding == 25840) {
            while (var6 < var7) {
                int var9;
                int var10 = (var9 = var5[var2++] & 255) & var0.runIndexMask;
                var9 >>= var0.runLengthShift;

                while (var9-- >= 0) {
                    var8[var6++] = var10;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && var0.pixelEncoding == 10225) {
            while (var6 < var7) {
                int var11;
                if ((var11 = var5[var2++] & 255) > 127) {
                    int var12 = var5[var2++] & 255;
                    var11 -= 128;

                    while (var11-- > 0) {
                        var8[var6++] = var12;
                    }
                } else {
                    var8[var6++] = var11;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && var0.pixelEncoding == 22258) {
            while (var6 < var7) {
                int var13;
                if ((var13 = var5[var2++] & 255) > 127) {
                    var13 -= 128;

                    while (var13-- > 0) {
                        var8[var6++] = var5[var2++] & 255;
                    }
                } else {
                    int var14 = var5[var2++] & 255;

                    while (var13-- > 0) {
                        var8[var6++] = var14;
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodec4Bpp && var0.pixelEncoding == 5632) {
            while (var6 < var7) {
                byte var15 = var5[var2++];
                var8[var6++] = var15 >> 4 & 15;
                var8[var6++] = var15 & 15;
            }
        } else if (DeviceConfig.supportsPixelCodec2Bpp && var0.pixelEncoding == 1024) {
            while (var6 < var7) {
                byte var16 = var5[var2++];
                var8[var6++] = var16 >> 6 & 3;
                var8[var6++] = var16 >> 4 & 3;
                var8[var6++] = var16 >> 2 & 3;
                var8[var6++] = var16 & 3;
            }
        } else if (DeviceConfig.supportsPixelCodec1Bpp && var0.pixelEncoding == 512) {
            while (var6 < var7) {
                byte var17 = var5[var2++];
                var8[var6++] = var17 >> 7 & 1;
                var8[var6++] = var17 >> 6 & 1;
                var8[var6++] = var17 >> 5 & 1;
                var8[var6++] = var17 >> 4 & 1;
                var8[var6++] = var17 >> 3 & 1;
                var8[var6++] = var17 >> 2 & 1;
                var8[var6++] = var17 >> 1 & 1;
                var8[var6++] = var17 & 1;
            }
        } else if (DeviceConfig.supportsPixelCodec8Bpp && var0.pixelEncoding == 22018) {
            while (var6 < var7) {
                var8[var6++] = var5[var2++] & 255;
            }
        } else {
            new StringBuffer().append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ").append(var0.pixelEncoding);
        }

        if (DeviceConfig.padModuleSizeToEven) {
            int var18 = 0;
            if (DeviceConfig.useArgbIntPixelBuffer) {
                for (int var19 = 0; var19 < var0.palettes[0].length; var19++) {
                    if (var0.palettes[0][var19] >> 24 == 0) {
                        var18 = var19;
                        break;
                    }
                }
            } else if (DeviceConfig.useShortPixelBuffer) {
                for (int var20 = 0; var20 < var0.palettesArgb4444[0].length; var20++) {
                    if (var0.palettesArgb4444[0][var20] >> 24 == 0) {
                        var18 = var20;
                        break;
                    }
                }
            } else {
                for (int var21 = 0; var21 < var0.palettes[0].length; var21++) {
                    if (var0.palettes[0][var21] >> 24 == 0) {
                        var18 = var21;
                        break;
                    }
                }
            }

            int var22 = var3 + var3 % 2;
            int var23;
            if ((var23 = var4 + var4 % 2) != var4) {
                for (int var24 = 0; var24 < var22; var24++) {
                    var8[var4 * var22 + var24] = var18;
                }
            }

            for (int var25 = var4 - 1; var25 >= 0; var25--) {
                System.arraycopy(var8, var3 * var25, var8, var22 * var25, var3);
                if (var22 != var3) {
                    var8[var25 * var22 + var3] = var18;
                }
            }
        }
    }

//#if DEV_KU990
    public static void km_a_105(int var0, int var1) {
        prepareFrameImpl(var0, var1, null, 6, false, useScaledFrames);
//#else
    public static void prepareFrameDefault(int var0, int var1) {
        prepareFrameImpl(var0, var1, null, -1, false, useScaledFrames);
//#endif
    }

//#if DEV_KU990
    public static void km_a_109(int var0, int var1, int var2) {
//#else
    public static void prepareFrame(int var0, int var1, int var2) {
//#endif
        prepareFrameImpl(var0, var1, null, var2, false, useScaledFrames);
    }

//#if DEV_KU990
    public static void km_a_140(int var0, int var1, int var2, boolean var3) {
        prepareFrameImpl(var0, var1, null, var2, false, var3);
//#else
    public static void prepareFrameWithMode(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        prepareFrameImpl(var0, var1, var2, -1, var3, var4);
//#endif
    }

//#if DEV_KU990
    public static void prepareFrameWithMode(int var0, int var1, int[] var2, boolean var3, boolean var4) {
        prepareFrameImpl(var0, var1, var2, 6, var3, var4);
//#else
    public static void prepareFrameWithPalettes(int var0, int var1, int[] var2, int var3, boolean var4) {
        prepareFrameImpl(var0, var1, var2, var3, var4, useScaledFrames);
//#endif
    }

    private static void prepareFrameImpl(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        AlphaSpriteFrameCache var6;
        if ((var6 = getEntry(makeKey(var0, var1, false, var4))) != null && var6.scaledImages == null) {
            renderFramePixels(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.raceSprites[var0].releasePixelData();
            }
        } else if (var5) {
            if (var3 > 0) {
                renderScaledFrames(var0, var1, var2, var3, var4, var5);
            }
        } else {
            renderFramePixels(var0, var1, var2, var4, var5);
            if (var4) {
                RacingGame.raceSprites[var0].releasePixelData();
            }
        }
    }

//#if DEV_KU990
    public static void km_b_422(int var0, int var1, int var2) {
//#else
    public static void prepareAnimationDefault(int var0, int var1) {
        prepareAnimationImpl(var0, var1, null, -1, false, useScaledFrames);
    }

    public static void prepareAnimation(int var0, int var1, int var2) {
//#endif
        prepareAnimationImpl(var0, var1, null, var2, false, useScaledFrames);
    }

//#if DEV_KU990
    public static void prepareAnimationImpl(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#else
    public static void prepareAnimationWithPalettes(int var0, int var1, int[] var2, int var3, boolean var4) {
        prepareAnimationImpl(var0, var1, var2, var3, var4, useScaledFrames);
    }

    private static void prepareAnimationImpl(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
//#endif
        AlphaSpriteFrameCache var6 = new AlphaSpriteFrameCache(var5);
        AnimatedSprite var7;
        if (var4) {
            var7 = RacingGame.raceSprites[var0];
        } else {
            var7 = RacingGame.menuSprites[var0];
        }

        int var8 = var7.getAnimationFrameCount(var1);
        var6.animationFrameCount = var8;
        var6.animationFrames = new short[var8 * 5];

        for (int var9 = 0; var9 < var8; var9++) {
            int var10 = var7.getAnimationFrameFrameId(var1, var9);
            prepareFrameImpl(var0, var10, var2, var3, var4, var5);
            var6.animationFrames[var9 * 5 + 0] = (short)var7.getAnimationFrameDuration(var1, var9);
            var6.animationFrames[var9 * 5 + 1] = (short)var7.getAnimationFrameOffsetX(var7.animationFirstFrame[var1] + var9);
            var6.animationFrames[var9 * 5 + 2] = (short)var7.getAnimationFrameOffsetY(var7.animationFirstFrame[var1] + var9);
            var6.animationFrames[var9 * 5 + 3] = var7.animFrameFlags[var7.animationFirstFrame[var1] + var9];
            var6.animationFrames[var9 * 5 + 4] = (short)var10;
        }

        putEntry(makeKey(var0, var1, true, var4), var6);
    }

//#if DEV_KU990
    public static void km_b_419(int var0, int var1) {
//#else
    public static void releaseCachedFrame(int var0, int var1) {
//#endif
        releaseCachedFrameInBank(var0, var1, false);
    }

    public static void releaseCachedFrameInBank(int var0, int var1, boolean var2) {
        removeEntry(makeKey(var0, var1, false, var2));
    }

//#if DEV_KU990
    public static void km_c_522(int var0, int var1) {
//#else
    public static void releaseCachedAnimation(int var0, int var1) {
//#endif
        releaseCachedAnimationInBank(var0, var1, false);
    }

    public static void releaseCachedAnimationInBank(int var0, int var1, boolean var2) {
        AlphaSpriteFrameCache var3;
        if ((var3 = getEntry(makeKey(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.animationFrameCount; var4++) {
                removeEntry(makeKey(var0, var3.animationFrames[var4 * 5 + 4], false, var2));
            }

            removeEntry(makeKey(var0, var1, true, var2));
        }
    }

    public static void drawFrameDefault(int var0, int var1, int var2, int var3, int var4, int var5) {
//#if DEV_KU990
        km_a_133(var0, var1, var2, var3, var4, var5, false, 0, false);
//#else
        drawFrame(var0, var1, var2, var3, var4, var5, false, 0, false);
//#endif
    }

//#if DEV_KU990
    public static void km_a_133(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean var8) {
//#else
    public static void drawFrame(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7, boolean var8) {
//#endif
        AlphaSpriteFrameCache var9;
//#if DEV_KU990
        if ((var9 = getEntry(makeKey(var0, var1, false, var6))) != null && scaleToPercent(var2) <= 280) {
            if (var9.isScaledMode) {
                if (var6) {
                    km_b_439(var9, var2, var3, var4, var5);
                } else {
                    km_a_180(var9, var2, var3, var4, var5);
                }
            } else {
                decodeFrameToArgb(var9, var2, var3, var4, var5, var6, var7, var8);
            }
//#else
        if ((var9 = getEntry(makeKey(var0, var1, false, var6))) != null && scaleToPercent(var2) <= 320) {
            decodeFrameToArgb(var9, var2, var3, var4, var5, var6, var7, var8);
//#endif
        }
    }

    public static boolean drawAnimation(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        return drawAnimationAlpha(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, 255);
    }

    public static boolean drawAnimationAlpha(
        int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10
    ) {
        AlphaSpriteFrameCache var11;
        if ((var11 = getEntry(makeKey(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var12 = false;
        int var13 = 0;

        for (int var14 = 0; var14 < var11.animationFrameCount; var14++) {
            var13 += var11.animationFrames[var14 * 5 + 0];
        }

        int var15 = 0;
        int var16 = var6 * var13 / var7;

        for (int var17 = 0; var17 < var11.animationFrameCount; var17++) {
            if ((var16 -= var11.animationFrames[var17 * 5 + 0]) < 0) {
                var15 = var17;
                break;
            }
        }

        if (var15 > var13 - 1) {
            var15 = var13 - 1;
            var12 = true;
        }

        if (var9) {
            currentFade = 255 - var15 * 255 / 12;
        }

        int var18 = GameEngine.fixedToInt(var11.animationFrames[var15 * 5 + 1] * var2);
        int var19 = GameEngine.fixedToInt(var11.animationFrames[var15 * 5 + 2] * var2);
        if ((var5 & 1) != 0) {
            var3 -= var18;
        } else {
            var3 += var18;
        }

        if ((var5 & 2) != 0) {
            var4 -= var19;
        } else {
            var4 += var19;
        }

        short var20 = var11.animationFrames[var15 * 5 + 4];
//#if DEV_KU990
        km_a_133(var0, var20, var2, var3, var4, var11.animationFrames[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#else
        drawFrame(var0, var20, var2, var3, var4, var11.animationFrames[var15 * 5 + 3] ^ var5, var8, var10, var9);
//#endif
        return var12;
//#if DEV_KU990
//#else
    }

    public static void drawAnimationFrame(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        AlphaSpriteFrameCache var11 = getEntry(makeKey(var0, var1, true, var8));
        int var12 = var2;
        if (var2 == -1) {
            var12 = var3 % var11.animationFrameCount;
        }

        if (var9) {
            currentFade = 255 - var12 * 255 / 12;
        }

        int var13 = GameEngine.fixedToInt(var11.animationFrames[var12 * 5 + 1] * var4);
        int var14 = GameEngine.fixedToInt(var11.animationFrames[var12 * 5 + 2] * var4);
        if ((var7 & 1) != 0) {
            var5 -= var13;
        } else {
            var5 += var13;
        }

        if ((var7 & 2) != 0) {
            var6 -= var14;
        } else {
            var6 += var14;
        }

        short var15 = var11.animationFrames[var12 * 5 + 4];
        drawFrame(var0, var15, var4, var5, var6, var11.animationFrames[var12 * 5 + 3] ^ var7, var8, var10, var9);
//#endif
    }

    public static void drawFrameClipped(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
        if (var3 > var2 && var7 >= var4 && var6 >= var5) {
            int var10 = DeviceConfig.screenWidth;
            int var11 = DeviceConfig.screenHeight;
            AlphaSpriteFrameCache var12;
            if (var3 > 0 && var2 < var10 && (var12 = getEntry(makeKey(var0, var1, false, var9))) != null) {
                int var13 = currentPalette;
                boolean var14 = (var8 & 1) != 0;
                int var15 = var12.frameBounds[0] & '\uffff';
                int var16 = var12.frameBounds[1] & '\uffff';
                int var17;
                int var18 = var17 = var3 - var2;
                int var19;
                int var20 = (var19 = var15 << DeviceConfig.fixedPointShift) / var18;
                int var21 = 0;
                if (var14) {
                    var21 = var19 - var20;
                    var20 = -var20;
                }

                int var22;
                int var23 = ((var22 = var5 - var4) << DeviceConfig.fixedPointShift) / var18;
                int var24;
                int var25 = ((var24 = var6 - var7) << DeviceConfig.fixedPointShift) / var18;
                int var26 = 0;
                if (var5 != var4) {
                    int var27;
                    var26 = (var18 << DeviceConfig.fixedPointShift) / Math.abs(var27 = var5 - var4);
                }

                int var28 = var4 << DeviceConfig.fixedPointShift;
                int var29 = var7 << DeviceConfig.fixedPointShift;
                if (var2 < 0) {
                    int var30 = 0 - var2;
                    var17 -= var30;
                    if ((var21 += var20 * var30) < 0 || var21 >= var19) {
                        return;
                    }

                    var28 += var23 * var30;
                    var29 += var25 * var30;
                    var4 = GameEngine.fixedToInt(var28);
                    var7 = GameEngine.fixedToInt(var29);
                    var2 = 0;
                }

                int var31;
                if ((var31 = GameEngine.fixedToInt(var21)) < 0 || var31 >= var15 || var17 <= 0) {
                    if (var31 < var15) {
                        return;
                    }

                    var31 = var15 - 1;
                }

                if (var3 > var10) {
                    int var32 = var3 - var10;
                    var17 -= var32;
                    var5 = GameEngine.fixedToInt((var5 << DeviceConfig.fixedPointShift) - var23 * var32);
                    var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var25 * var32);
                    var3 = var10;
                }

                if (var4 >= var11) {
                    int var33 = GameEngine.fixedToInt((var4 - var11 + 1) * var26);
                    var17 -= var33;
                    var2 += var33;
                    if ((var21 += var20 * var33) < 0 || var21 >= var19) {
                        return;
                    }

                    var7 = GameEngine.fixedToInt(var29 += var25 * var33);
                    var28 = (var4 = var11 - 1) << DeviceConfig.fixedPointShift;
                }

                if (var5 >= var11) {
                    int var34 = GameEngine.fixedToInt((var5 - var11 + 1) * var26);
                    var17 -= var34;
                    var3 = var2 + var17;
                    var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var25 * var34);
                    var5 = var11 - 1;
                }

                if (var17 > 0) {
                    int var35;
                    if ((var35 = Math.min(var4, var5)) < 0) {
                        var35 = 0;
                    }

                    int var36;
                    if ((var36 = Math.max(var6, var7)) > var11) {
                        var36 = var11;
                    }

                    int var37;
                    int var38;
                    if ((var37 = var36 - var35) > 0 && (var38 = var37 * var17) < RacingGame.scanlineBuffer.length) {
                        int[] var39 = null;
                        byte[] var40 = null;
                        int[] var41 = null;
                        if (var12.indexedPixels != null) {
                            if (var13 > var12.palettes.length - 1) {
                                var13 = 0;
                            }

                            var39 = var12.palettes[var13];
                            var40 = var12.indexedPixels;
                        } else {
                            var41 = var12.argbPixels;
                        }

                        int var42 = GameEngine.fixedToInt(var28);
                        int var43 = GameEngine.fixedToInt(var29);
                        int var44 = 0;
                        int[] var45 = RacingGame.scanlineBuffer;
                        if (var39 != null) {
                            for (int var46 = var2; var46 < var3; var46++) {
                                if (var43 >= var35 && var42 < var36) {
                                    int var47 = var46 - var2;

                                    for (int var48 = var42 - var35 - 1; var48 >= 0; var48--) {
                                        var45[var47] = 0;
                                        var47 += var17;
                                    }

                                    var47 = (var37 - 1) * var17 + var46 - var2;

                                    for (int var49 = var36 - var43 - 1; var49 >= 0; var49--) {
                                        var45[var47] = 0;
                                        var47 -= var17;
                                    }

                                    if (var42 < var43) {
                                        int var50 = var46 - var2;
                                        int var51 = 0;
                                        int var52 = 0;
                                        int var53 = var31;
                                        int var54 = (var16 << DeviceConfig.fixedPointShift) / (var43 - var42);
                                        if (var42 < var35) {
                                            var47 = var54 * (var35 - var42);
                                            var51 = 0 + var47;
                                            var42 = var35;
                                        } else {
                                            var50 += var17 * (var42 - var35);
                                        }

                                        if (var43 > var36) {
                                            var43 = var36;
                                        }

                                        int var55 = var39[var40[var53] & 0xFF];

                                        while (var42 < var43) {
                                            var44 = var51 >> DeviceConfig.fixedPointShift;
                                            if (var52 != var44) {
                                                var53 += (var44 - var52) * var15;
                                                var55 = var39[var40[var53] & 0xFF];
                                                var52 = var44;
                                            }

                                            var45[var50] = var55;
                                            var50 += var17;
                                            var51 += var54;
                                            var42++;
                                        }
                                    }

                                    var28 += var23;
                                    var29 += var25;
                                    var21 += var20;
                                    var42 = var28 >> DeviceConfig.fixedPointShift;
                                    var43 = var29 >> DeviceConfig.fixedPointShift;
                                    var31 = var21 >> DeviceConfig.fixedPointShift;
                                }
                            }
                        } else {
                            for (int var56 = var2; var56 < var3; var56++) {
                                if (var43 >= var35 && var42 < var36) {
                                    int var57 = var56 - var2;

                                    for (int var58 = var42 - var35 - 1; var58 >= 0; var58--) {
                                        var45[var57] = 0;
                                        var57 += var17;
                                    }

                                    var57 = (var37 - 1) * var17 + var56 - var2;

                                    for (int var59 = var36 - var43 - 1; var59 >= 0; var59--) {
                                        var45[var57] = 0;
                                        var57 -= var17;
                                    }

                                    if (var42 < var43) {
                                        int var60 = var56 - var2;
                                        int var61 = 0;
                                        int var62 = 0;
                                        int var63 = var31;
                                        int var64 = (var16 << DeviceConfig.fixedPointShift) / (var43 - var42);
                                        if (var42 < var35) {
                                            var57 = var64 * (var35 - var42);
                                            var61 = 0 + var57;
                                            var42 = var35;
                                        } else {
                                            var60 += var17 * (var42 - var35);
                                        }

                                        if (var43 > var36) {
                                            var43 = var36;
                                        }

                                        int var65 = var41[var63];

                                        while (var42 < var43) {
                                            var44 = var61 >> DeviceConfig.fixedPointShift;
                                            if (var62 != var44) {
                                                var63 += (var44 - var62) * var15;
                                                var65 = var41[var63];
                                                var62 = var44;
                                            }

                                            var45[var60] = var65;
                                            var60 += var17;
                                            var61 += var64;
                                            var42++;
                                        }
                                    }

                                    var28 += var23;
                                    var29 += var25;
                                    var21 += var20;
                                    var42 = var28 >> DeviceConfig.fixedPointShift;
                                    var43 = var29 >> DeviceConfig.fixedPointShift;
                                    var31 = var21 >> DeviceConfig.fixedPointShift;
                                }
                            }
                        }

                        int var66 = var37;
                        int var67 = var17;
                        int var68 = var35;
                        int var69 = var2;
                        int var70 = var17;
                        int[] var71 = var45;
                        Graphics var72 = GameEngine.graphics;
                        GameEngine.drawRgb(GameEngine.graphics, var71, 0, var70, var69, var68, var67, var66, true, true, 0);
                    }
                }
            }
        }
    }

    public static int getFrameMetricFirstBank(int var0, int var1, int var2, int var3) {
        return getFrameMetric(var0, var1, var2, var3, false);
    }

    public static int getFrameMetric(int var0, int var1, int var2, int var3, boolean var4) {
        AlphaSpriteFrameCache var5;
        if ((var5 = getEntry(makeKey(var0, var1, false, var4))) == null) {
            return 0;
        }

        int var6;
        if (var5.isScaledMode) {
            int var7 = var5.frameBounds.length >> 2;
            if (var3 > GameEngine.FIXED_ONE) {
                var3 = GameEngine.FIXED_ONE;
            }

            int var8 = GameEngine.fixedToInt(var7 * var3 - (GameEngine.FIXED_ONE >> 1) - 1);
            var6 = var5.frameBounds[(var8 << 2) + var2];
        } else {
            var6 = GameEngine.fixedToInt(var5.frameBounds[var2] * var3);
        }

        return var6;
    }

    public static void resetDrawState() {
        currentPalette = 0;
        isPaletteCrossFadeEnabled = false;
        currentFade = -1;
    }

    public static void setPaletteCrossFade(int var0) {
        currentPalette = var0;
    }

    public static void setDrawState(int var0, boolean var1, int var2) {
        currentPalette = var0;
        isPaletteCrossFadeEnabled = var1;
        currentFade = var2;
        if (currentFade != -1) {
            if (currentFade < 0) {
                currentFade = 0;
            } else if (currentFade > 255) {
                currentFade = 255;
            }
        }
    }
}

//#endif