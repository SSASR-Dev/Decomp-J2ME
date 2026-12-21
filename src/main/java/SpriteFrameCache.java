//#if !CFG_skipNotifyDestroyedOnExit
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class SpriteFrameCache {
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
    private static int currentFade;

    private SpriteFrameCache(boolean var0) {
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

    private static void putEntry(Integer var0, SpriteFrameCache var1) {
        if (cache == null) {
            reportCacheError(null, 0);
        } else if (var1 == null) {
            reportCacheError(var0, 1);
        } else if (cache.put(var0, var1) != null) {
            reportCacheError(var0, 2);
        }
    }

    private static SpriteFrameCache getEntry(Integer var0) {
        if (cache == null) {
            reportCacheError(null, 0);
            return null;
        } else {
            return (SpriteFrameCache)cache.get(var0);
        }
    }

    private static SpriteFrameCache removeEntry(Integer var0) {
        if (cache == null) {
            reportCacheError(null, 0);
            return null;
        } else {
            return (SpriteFrameCache)cache.remove(var0);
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

    private static int preparePalette(SpriteFrameCache var0, int var1, int var2, boolean var3) {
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
        SpriteFrameCache var5;
        if ((var5 = getEntry(makeKey(var0, var1, false, var3))) == null) {
            var5 = new SpriteFrameCache(var4);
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
                byte var24 = var6.moduleWidth[var20];
                byte var25 = var6.moduleHeight[var20];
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
                }

                int var28 = 0;
                int var29;
                byte var30;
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
        }

        var5.frameBounds = new short[4];
        var5.frameBounds[0] = (short)var14;
        var5.frameBounds[1] = (short)var15;
        var5.frameBounds[2] = (short)var12;
        var5.frameBounds[3] = (short)var13;
        putEntry(makeKey(var0, var1, false, var3), var5);
    }

//#if DEV_KU990
    private static Image km_a_240(Image var0, int var1) {
        try {
            int[] var2 = new int[var0.getWidth() * var0.getHeight()];
            var0.getRGB(var2, 0, var0.getWidth(), 0, 0, var0.getWidth(), var0.getHeight());
            int var3 = var2.length;

            for (int var4 = 0; var4 < var3; var4++) {
                var2[var4] += var1;
            }

            return Image.createRGBImage(var2, var0.getWidth(), var0.getHeight(), true);
        } catch (Exception var5) {
            return null;
        }
    }

//#else
//#endif
    private static void renderScaledFrames(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        AnimatedSprite var6;
        if (var4) {
            var6 = RacingGame.raceSprites[var0];
        } else {
            var6 = RacingGame.menuSprites[var0];
        }

        int var7 = var6.paletteCount;
        int var8 = 0;

        for (int var9 = 0; var9 < var7; var9++) {
            var8 = var9;
            if (var2 != null) {
                var8 = var2[0];
            }

            SpriteFrameCache var10;
            if ((var10 = getEntry(makeKey(var0, var1, false, var4))) == null) {
                (var10 = new SpriteFrameCache(var5)).frameBounds = new short[var3 << 2];
                var10.scaledImages = new Image[var7][];
            }

            short[] var11 = var10.frameBounds;
            Image[][] var12 = var10.scaledImages;
            if (var10.scaledImages[var8] != null) {
                return;
            }

            int[] var13 = new int[4];
            int var14 = var1;
            var6.getFrameBounds(var13, var14, 0, 0, 0);
            int var15 = var13[0];
            int var16 = var13[1];
            int var17 = var13[2] - var15;
            int var18 = var13[3] - var16;
            if (var17 * var18 > RacingGame.scanlineBuffer.length) {
                RacingGame.scanlineBuffer = null;
                AnimatedSprite.sharedDecodeBuffer = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                RacingGame.scanlineBuffer = new int[var17 * var18];
                AnimatedSprite.sharedDecodeBuffer = RacingGame.scanlineBuffer;
            }

            Image var19;
            Graphics var20;
            int var21 = (var20 = (var19 = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
            var20.setColor(16711935);
            var20.fillRect(0, 0, var17, var18);
            var6.setCurrentPalette(var8);
            if (var2 != null) {
                var6.setCurrentPalette(var2[0]);
            }

            int var22 = -var15;
            int var23 = -var16;
            int var24 = var22;
            int var25 = var14;
            Graphics var26 = var20;
            var6.drawFrame(var26, var25, var24, var23, 0, 0, 0);
//#if DEV_KU990
            if (var0 == 34) {
                RacingGame.getImageRgb(km_a_240(var19, -1157627904), RacingGame.scanlineBuffer, 0, var17, 0, 0, var17, var18);
            } else {
                RacingGame.getImageRgb(var19, RacingGame.scanlineBuffer, 0, var17, 0, 0, var17, var18);
            }

//#else
            RacingGame.getImageRgb(var19, RacingGame.scanlineBuffer, 0, var17, 0, 0, var17, var18);
//#endif
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            int[] var27 = new int[var17 * var18];
            var12[var8] = new Image[var3];

            for (int var28 = 0; var28 < var3; var28++) {
                int var29;
                int var30 = ((var29 = var28 + 1) << DeviceConfig.fixedPointShift) / var3;
                int var31 = GameEngine.fixedToInt(var17 * var30);
                int var32 = GameEngine.fixedToInt(var18 * var30);
                if (var31 < 1) {
                    var31 = 1;
                }

                if (var32 < 1) {
                    var32 = 1;
                }

                var11[var28 << 2] = (short)var31;
                var11[(var28 << 2) + 1] = (short)var32;
                var11[(var28 << 2) + 2] = (short)GameEngine.fixedToInt(var13[0] * var30);
                var11[(var28 << 2) + 3] = (short)GameEngine.fixedToInt(var13[1] * var30);

                for (int var33 = 0; var33 < var32; var33++) {
                    for (int var34 = 0; var34 < var31; var34++) {
                        int var35;
                        var15 = ((var35 = var34 - (var31 >> 1)) << DeviceConfig.fixedPointShift) / var30 + (var17 >> 1);
                        int var36;
                        var16 = ((var36 = var33 - (var32 >> 1)) << DeviceConfig.fixedPointShift) / var30 + (var18 >> 1);
                        if (var15 < 0) {
                            var15 = 0;
                        }

                        if (var15 >= var17) {
                            var15 = var17 - 1;
                        }

                        if (var16 < 0) {
                            var16 = 0;
                        }

                        if (var16 >= var18) {
                            var16 = var18 - 1;
                        }

                        int var37;
                        if (((var37 = RacingGame.scanlineBuffer[var15 + var16 * var17]) & 16777215) == var21) {
                            var37 = 16711935;
                        }

                        var27[var34 + var33 * var31] = var37;
                    }
                }

                var12[var8][var28] = Image.createRGBImage(var27, var31, var32, true);
            }

            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            putEntry(makeKey(var0, var1, false, var4), var10);
            if (var2 != null) {
                return;
            }
        }
    }

    private static void drawScaledFrame(SpriteFrameCache var0, int var1, int var2, int var3, int var4) {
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
    public static void km_a_109(int var0, int var1, int var2) {
//#else
    public static void prepareFrame(int var0, int var1, int var2) {
//#endif
        prepareFrameImpl(var0, var1, null, var2, false, useScaledFrames);
    }

    private static void prepareFrameImpl(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        if (var5) {
            if (var3 > 0) {
                renderScaledFrames(var0, var1, var2, var3, var4, var5);
            }
        } else {
            renderFramePixels(var0, var1, var2, var4, var5);
        }
    }

//#if DEV_KU990
    public static void km_b_422(int var0, int var1, int var2) {
//#else
    public static void prepareAnimation(int var0, int var1, int var2) {
//#endif
        prepareAnimationImpl(var0, var1, null, var2, false, useScaledFrames);
    }

    private static void prepareAnimationImpl(int var0, int var1, int[] var2, int var3, boolean var4, boolean var5) {
        SpriteFrameCache var6 = new SpriteFrameCache(var5);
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
    public static void km_a_105(int var0, int var1) {
//#else
    public static void releaseFrame(int var0, int var1) {
//#endif
        releaseFrameImpl(var0, var1, false);
    }

    private static void releaseFrameImpl(int var0, int var1, boolean var2) {
        removeEntry(makeKey(var0, var1, false, var2));
    }

//#if DEV_KU990
    public static void km_b_419(int var0, int var1) {
//#else
    public static void releaseAnimation(int var0, int var1) {
//#endif
        releaseAnimationImpl(var0, var1, false);
    }

    private static void releaseAnimationImpl(int var0, int var1, boolean var2) {
        SpriteFrameCache var3;
        if ((var3 = getEntry(makeKey(var0, var1, true, var2))) != null) {
            for (int var4 = 0; var4 < var3.animationFrameCount; var4++) {
                removeEntry(makeKey(var0, var3.animationFrames[var4 * 5 + 4], false, var2));
            }

            removeEntry(makeKey(var0, var1, true, var2));
        }
    }

    public static void drawFrame(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
        SpriteFrameCache var7;
        if ((var7 = getEntry(makeKey(var0, var1, false, var6))) == null) {
            new StringBuffer().append("Not prepare spriteID:").append(var0).append(" frameID:").append(var1).append(" yet!");
        } else if (var7.isScaledMode) {
            drawScaledFrame(var7, var2, var3, var4, var5);
        }
    }

    public static boolean drawAnimation(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        SpriteFrameCache var10;
        if ((var10 = getEntry(makeKey(var0, var1, true, var8))) == null) {
            return true;
        }

        boolean var11 = false;
        int var12 = 0;

        for (int var13 = 0; var13 < var10.animationFrameCount; var13++) {
            var12 += var10.animationFrames[var13 * 5 + 0];
        }

        int var14 = 0;
        int var15 = var6 * var12 / var7;

        for (int var16 = 0; var16 < var10.animationFrameCount; var16++) {
            if ((var15 -= var10.animationFrames[var16 * 5 + 0]) < 0) {
                var14 = var16;
                break;
            }
        }

        if (var14 > var12 - 1) {
            var14 = var12 - 1;
            var11 = true;
        }

        if (var9) {
            currentFade = 255 - var14 * 255 / 12;
        }

        int var17 = GameEngine.fixedToInt(var10.animationFrames[var14 * 5 + 1] * var2);
        int var18 = GameEngine.fixedToInt(var10.animationFrames[var14 * 5 + 2] * var2);
        if ((var5 & 1) != 0) {
            var3 -= var17;
        } else {
            var3 += var17;
        }

        if ((var5 & 2) != 0) {
            var4 -= var18;
        } else {
            var4 += var18;
        }

        short var19 = var10.animationFrames[var14 * 5 + 4];
        drawFrame(var0, var19, var2, var3, var4, var10.animationFrames[var14 * 5 + 3] ^ var5, var8);
        return var11;
    }

    public static void resetDrawState() {
        currentPalette = 0;
        currentFade = -1;
    }

    public static void setDrawState(int var0, boolean var1, int var2) {
        currentPalette = var0;
        currentFade = var2;
        if (currentFade != -1) {
            if (currentFade < 0) {
                currentFade = 0;
            } else if (currentFade > 255) {
                currentFade = 255;
            }
        }
    }
//#if DEV_KU990

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        SpriteFrameCache var10 = getEntry(makeKey(var0, var1, true, var8));
        int var11 = var2;
        if (var2 == -1) {
            var11 = var3 % var10.animationFrameCount;
        }

        if (var9) {
            currentFade = 255 - var11 * 255 / 12;
        }

        int var12 = GameEngine.fixedToInt(var10.animationFrames[var11 * 5 + 1] * var4);
        int var13 = GameEngine.fixedToInt(var10.animationFrames[var11 * 5 + 2] * var4);
        if ((var7 & 1) != 0) {
            var5 -= var12;
        } else {
            var5 += var12;
        }

        if ((var7 & 2) != 0) {
            var6 -= var13;
        } else {
            var6 += var13;
        }

        short var14 = var10.animationFrames[var11 * 5 + 4];
        drawFrame(var0, var14, var4, var5, var6, var10.animationFrames[var11 * 5 + 3] ^ var7, var8);
    }
//#else
//#endif
}

//#endif