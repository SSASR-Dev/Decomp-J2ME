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
        }
    }

    public static void km_a_87() {
        if (cache == null) {
            reportCacheError(null, 0);
        } else {
            cache.clear();
            cache = null;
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
        AnimatedSprite sprite;
        if (var3) {
            sprite = RacingGame.raceSprites[var1];
        } else {
            sprite = RacingGame.menuSprites[var1];
        }

        if (var0.palettes == null) {
            var0.palettes = new int[sprite.paletteCount][];
        }

        int var5 = 0;
        if (var2 >= 0 && var2 < var0.palettes.length && var0.palettes[var2] == null) {
            if (DeviceConfig.useShortPixelBuffer) {
                if (var0.palettes[var2] == null) {
                    var0.palettes[var2] = new int[sprite.palettesArgb4444[var2].length];
                }

                for (int var6 = 0; var6 < sprite.palettesArgb4444[var2].length; var6++) {
                    var0.palettes[var2][var6] = sprite.palettesArgb4444[var2][var6] << 12;
                    if ((sprite.palettesArgb4444[var2][var6] & '\uf000') == 0) {
                        var5 = var6;
                        break;
                    }
                }
            } else {
                if (var0.palettes[var2] == null) {
                    var0.palettes[var2] = new int[sprite.palettes[var2].length];
                    System.arraycopy(sprite.palettes[var2], 0, var0.palettes[var2], 0, sprite.palettes[var2].length);
                }

                for (int var7 = 0; var7 < sprite.palettes[var2].length; var7++) {
                    if ((sprite.palettes[var2][var7] & 0xFF000000) == 0) {
                        var5 = var7;
                        break;
                    }
                }
            }
        }

        return var5;
    }

    private static void renderFramePixels(int var0, int var1, int[] ints, boolean var3, boolean var4) {
        SpriteFrameCache var5;
        if ((var5 = getEntry(makeKey(var0, var1, false, var3))) == null) {
            var5 = new SpriteFrameCache(var4);
        }

        AnimatedSprite sprite;
        if (var3) {
            sprite = RacingGame.raceSprites[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int var7 = 0;
        if (sprite.moduleDataBlob != null) {
            if (ints == null) {
                for (int var8 = 0; var8 < sprite.paletteCount; var8++) {
                    var7 = preparePalette(var5, var0, var8, var3);
                }
            } else {
                for (int var9 = 0; var9 < ints.length; var9++) {
                    var7 = preparePalette(var5, var0, ints[var9], var3);
                }
            }
        }

        boolean var10 = false;
        int[] ints2 = new int[4];
        sprite.getFrameBounds(ints2, var1, 0, 0, 0);
        int var12 = ints2[0];
        int var13 = ints2[1];
        int var14 = ints2[2] - ints2[0];
        int var15 = ints2[3] - ints2[1];
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        ints2 = new int[var14 * var15];

        for (int var16 = 0; var16 < ints2.length; var16++) {
            ints2[var16] = var7;
        }

        byte var17 = sprite.frameModuleCount[var1];
        int var18 = sprite.frameFirstModule[var1];

        for (int var19 = 0; var19 < var17; var19++) {
            int var20 = sprite.frameModuleModuleId[var18] & 255;
            if (!DeviceConfig.hasShapeModules || sprite.moduleType[var20] == 0) {
                int var21 = sprite.frameModuleOffsetX[var18] - var12;
                int var22 = sprite.frameModuleOffsetY[var18] - var13;
                byte var23 = sprite.frameModuleFlags[var18];
                byte var24 = sprite.moduleWidth[var20];
                byte var25 = sprite.moduleHeight[var20];
                boolean var26 = (var23 & 1) != 0;
                boolean var27 = (var23 & 2) != 0;
                if (sprite.moduleDataBlob != null) {
                    decodeModulePixels(sprite, var20);
                    var10 = true;
                } else if (sprite.moduleImages != null && sprite.moduleImages[sprite.currentPalette] != null && sprite.moduleImages[sprite.currentPalette][var20] != null
                    )
                 {
                    RacingGame.getImageRgb(sprite.moduleImages[sprite.currentPalette][var20], RacingGame.scanlineBuffer, 0, var24, 0, 0, var24, var25);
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
                                    ints2[var32] = RacingGame.scanlineBuffer[var28];
                                }
                            } else if ((RacingGame.scanlineBuffer[var28] & 0xFF000000) != 0) {
                                ints2[var32] = RacingGame.scanlineBuffer[var28];
                            }

                            var28++;
                        }
                    } else {
                        var28 += var24 - 1;

                        for (int var34 = 0; var34 < var24; var34++) {
                            if (var10) {
                                if (RacingGame.scanlineBuffer[var28 - var34] != var7) {
                                    ints2[var32] = RacingGame.scanlineBuffer[var28 - var34];
                                }
                            } else if ((RacingGame.scanlineBuffer[var28 - var34] & 0xFF000000) != 0) {
                                ints2[var32] = RacingGame.scanlineBuffer[var28 - var34];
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
                var5.indexedPixels = new byte[ints2.length];

                for (int var35 = 0; var35 < ints2.length; var35++) {
                    var5.indexedPixels[var35] = (byte)ints2[var35];
                }
            }

            if (ints == null) {
                for (int var36 = 0; var36 < sprite.paletteCount; var36++) {
                    preparePalette(var5, var0, var36, var3);
                }
            } else {
                for (int var37 = 0; var37 < ints.length; var37++) {
                    preparePalette(var5, var0, ints[var37], var3);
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

    private static Image km_a_240(Image image, int var1) {
        try {
            int[] ints = new int[image.getWidth() * image.getHeight()];
            image.getRGB(ints, 0, image.getWidth(), 0, 0, image.getWidth(), image.getHeight());
            int length = ints.length;

            for (int var4 = 0; var4 < length; var4++) {
                ints[var4] += var1;
            }

            return Image.createRGBImage(ints, image.getWidth(), image.getHeight(), true);
        } catch (Exception e) {
            return null;
        }
    }

    private static void renderScaledFrames(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        AnimatedSprite sprite;
        if (var4) {
            sprite = RacingGame.raceSprites[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int paletteCount = sprite.paletteCount;
        int var8 = 0;

        for (int var9 = 0; var9 < paletteCount; var9++) {
            var8 = var9;
            if (ints != null) {
                var8 = ints[0];
            }

            SpriteFrameCache var10;
            if ((var10 = getEntry(makeKey(var0, var1, false, var4))) == null) {
                (var10 = new SpriteFrameCache(var5)).frameBounds = new short[var3 << 2];
                var10.scaledImages = new Image[paletteCount][];
            }

            short[] frameBounds2 = var10.frameBounds;
            Image[][] scaledImages2 = var10.scaledImages;
            if (var10.scaledImages[var8] != null) {
                return;
            }

            int[] ints2 = new int[4];
            int var14 = var1;
            sprite.getFrameBounds(ints2, var14, 0, 0, 0);
            int var15 = ints2[0];
            int var16 = ints2[1];
            int var17 = ints2[2] - var15;
            int var18 = ints2[3] - var16;
            if (var17 * var18 > RacingGame.scanlineBuffer.length) {
                RacingGame.scanlineBuffer = null;
                AnimatedSprite.sharedDecodeBuffer = null;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                RacingGame.scanlineBuffer = new int[var17 * var18];
                AnimatedSprite.sharedDecodeBuffer = RacingGame.scanlineBuffer;
            }

            Image image;
            Graphics g;
            int var21 = (g = (image = Image.createImage(var17, var18)).getGraphics()).getDisplayColor(16711935) & 16777215;
            g.setColor(16711935);
            g.fillRect(0, 0, var17, var18);
            sprite.setCurrentPalette(var8);
            if (ints != null) {
                sprite.setCurrentPalette(ints[0]);
            }

            int var22 = -var15;
            int var23 = -var16;
            int var24 = var22;
            int var25 = var14;
            Graphics g2 = g;
            sprite.drawFrame(g2, var25, var24, var23, 0, 0, 0);
            if (var0 == 34) {
                RacingGame.getImageRgb(km_a_240(image, -1157627904), RacingGame.scanlineBuffer, 0, var17, 0, 0, var17, var18);
            } else {
                RacingGame.getImageRgb(image, RacingGame.scanlineBuffer, 0, var17, 0, 0, var17, var18);
            }

            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            int[] ints3 = new int[var17 * var18];
            scaledImages2[var8] = new Image[var3];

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

                frameBounds2[var28 << 2] = (short)var31;
                frameBounds2[(var28 << 2) + 1] = (short)var32;
                frameBounds2[(var28 << 2) + 2] = (short)GameEngine.fixedToInt(ints2[0] * var30);
                frameBounds2[(var28 << 2) + 3] = (short)GameEngine.fixedToInt(ints2[1] * var30);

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

                        ints3[var34 + var33 * var31] = var37;
                    }
                }

                scaledImages2[var8][var28] = Image.createRGBImage(ints3, var31, var32, true);
            }

            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            putEntry(makeKey(var0, var1, false, var4), var10);
            if (ints != null) {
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
        short[] frameBounds2 = var0.frameBounds;
        var2 += frameBounds2[var8 + 2];
        var3 += frameBounds2[var8 + 3];
        Image image;
        GameEngine.drawRegion(
            image = (Image)var5[var7], 0, 0, image.getWidth(), image.getHeight(), AnimatedSprite.FLAGS_TO_MIDP_TRANSFORM[var4], var2, var3, 20
        );
    }

    private static int getModuleDataOffset(AnimatedSprite sprite, int var1) {
        return DeviceConfig.useShortModuleDataOffsets ? sprite.moduleDataOffsetShort[var1] & 65535 : sprite.moduleDataOffset[var1];
    }

    private static void decodeModulePixels(AnimatedSprite sprite, int var1) {
        int moduleDataOffset = getModuleDataOffset(sprite, var1);
        int moduleWidth = sprite.getModuleWidth(var1);
        int moduleHeight = sprite.getModuleHeight(var1);
        byte[] moduleDataBlob = sprite.moduleDataBlob;
        int var6 = 0;
        int var7 = moduleWidth * moduleHeight;
        if (moduleWidth * moduleHeight > RacingGame.scanlineBuffer.length) {
            new StringBuffer()
                .append("ERROR: sizeX x sizeY > s_rgbTemp.length (")
                .append(moduleWidth)
                .append(" x ")
                .append(moduleHeight)
                .append(" = ")
                .append(moduleWidth * moduleHeight)
                .append(" > ")
                .append(RacingGame.scanlineBuffer.length)
                .append(") !!!");
        }

        int[] scanlineBuffer = RacingGame.scanlineBuffer;
        if (DeviceConfig.supportsPixelCodecIndexRun && sprite.pixelEncoding == 25840) {
            while (var6 < var7) {
                int var9;
                int var10 = (var9 = moduleDataBlob[moduleDataOffset++] & 255) & sprite.runIndexMask;
                var9 >>= sprite.runLengthShift;

                while (var9-- >= 0) {
                    scanlineBuffer[var6++] = var10;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && sprite.pixelEncoding == 10225) {
            while (var6 < var7) {
                int var11;
                if ((var11 = moduleDataBlob[moduleDataOffset++] & 255) > 127) {
                    int var12 = moduleDataBlob[moduleDataOffset++] & 255;
                    var11 -= 128;

                    while (var11-- > 0) {
                        scanlineBuffer[var6++] = var12;
                    }
                } else {
                    scanlineBuffer[var6++] = var11;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && sprite.pixelEncoding == 22258) {
            while (var6 < var7) {
                int var13;
                if ((var13 = moduleDataBlob[moduleDataOffset++] & 255) > 127) {
                    var13 -= 128;

                    while (var13-- > 0) {
                        scanlineBuffer[var6++] = moduleDataBlob[moduleDataOffset++] & 255;
                    }
                } else {
                    int var14 = moduleDataBlob[moduleDataOffset++] & 255;

                    while (var13-- > 0) {
                        scanlineBuffer[var6++] = var14;
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodec4Bpp && sprite.pixelEncoding == 5632) {
            while (var6 < var7) {
                byte var15 = moduleDataBlob[moduleDataOffset++];
                scanlineBuffer[var6++] = var15 >> 4 & 15;
                scanlineBuffer[var6++] = var15 & 15;
            }
        } else if (DeviceConfig.supportsPixelCodec2Bpp && sprite.pixelEncoding == 1024) {
            while (var6 < var7) {
                byte var16 = moduleDataBlob[moduleDataOffset++];
                scanlineBuffer[var6++] = var16 >> 6 & 3;
                scanlineBuffer[var6++] = var16 >> 4 & 3;
                scanlineBuffer[var6++] = var16 >> 2 & 3;
                scanlineBuffer[var6++] = var16 & 3;
            }
        } else if (DeviceConfig.supportsPixelCodec1Bpp && sprite.pixelEncoding == 512) {
            while (var6 < var7) {
                byte var17 = moduleDataBlob[moduleDataOffset++];
                scanlineBuffer[var6++] = var17 >> 7 & 1;
                scanlineBuffer[var6++] = var17 >> 6 & 1;
                scanlineBuffer[var6++] = var17 >> 5 & 1;
                scanlineBuffer[var6++] = var17 >> 4 & 1;
                scanlineBuffer[var6++] = var17 >> 3 & 1;
                scanlineBuffer[var6++] = var17 >> 2 & 1;
                scanlineBuffer[var6++] = var17 >> 1 & 1;
                scanlineBuffer[var6++] = var17 & 1;
            }
        } else if (DeviceConfig.supportsPixelCodec8Bpp && sprite.pixelEncoding == 22018) {
            while (var6 < var7) {
                scanlineBuffer[var6++] = moduleDataBlob[moduleDataOffset++] & 255;
            }
        } else {
            new StringBuffer().append("ERROR : sprite encoding Not Enabled, look at your configuration. Encoding requested : ").append(sprite.pixelEncoding);
        }

        if (DeviceConfig.padModuleSizeToEven) {
            int var18 = 0;
            if (DeviceConfig.useArgbIntPixelBuffer) {
                for (int var19 = 0; var19 < sprite.palettes[0].length; var19++) {
                    if (sprite.palettes[0][var19] >> 24 == 0) {
                        var18 = var19;
                        break;
                    }
                }
            } else if (DeviceConfig.useShortPixelBuffer) {
                for (int var20 = 0; var20 < sprite.palettesArgb4444[0].length; var20++) {
                    if (sprite.palettesArgb4444[0][var20] >> 24 == 0) {
                        var18 = var20;
                        break;
                    }
                }
            } else {
                for (int var21 = 0; var21 < sprite.palettes[0].length; var21++) {
                    if (sprite.palettes[0][var21] >> 24 == 0) {
                        var18 = var21;
                        break;
                    }
                }
            }

            int var22 = moduleWidth + moduleWidth % 2;
            int var23;
            if ((var23 = moduleHeight + moduleHeight % 2) != moduleHeight) {
                for (int var24 = 0; var24 < var22; var24++) {
                    scanlineBuffer[moduleHeight * var22 + var24] = var18;
                }
            }

            for (int var25 = moduleHeight - 1; var25 >= 0; var25--) {
                System.arraycopy(scanlineBuffer, moduleWidth * var25, scanlineBuffer, var22 * var25, moduleWidth);
                if (var22 != moduleWidth) {
                    scanlineBuffer[var25 * var22 + moduleWidth] = var18;
                }
            }
        }
    }

    public static void km_a_109(int var0, int var1, int var2) {
        prepareFrameImpl(var0, var1, null, var2, false, useScaledFrames);
    }

    private static void prepareFrameImpl(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        if (var5) {
            if (var3 > 0) {
                renderScaledFrames(var0, var1, ints, var3, var4, var5);
            }
        } else {
            renderFramePixels(var0, var1, ints, var4, var5);
        }
    }

    public static void km_b_422(int var0, int var1, int var2) {
        prepareAnimationImpl(var0, var1, null, var2, false, useScaledFrames);
    }

    private static void prepareAnimationImpl(int var0, int var1, int[] ints, int var3, boolean var4, boolean var5) {
        SpriteFrameCache var6 = new SpriteFrameCache(var5);
        AnimatedSprite sprite;
        if (var4) {
            sprite = RacingGame.raceSprites[var0];
        } else {
            sprite = RacingGame.menuSprites[var0];
        }

        int animationFrameCount2 = sprite.getAnimationFrameCount(var1);
        var6.animationFrameCount = animationFrameCount2;
        var6.animationFrames = new short[animationFrameCount2 * 5];

        for (int var9 = 0; var9 < animationFrameCount2; var9++) {
            int animationFrameFrameId = sprite.getAnimationFrameFrameId(var1, var9);
            prepareFrameImpl(var0, animationFrameFrameId, ints, var3, var4, var5);
            var6.animationFrames[var9 * 5 + 0] = (short)sprite.getAnimationFrameDuration(var1, var9);
            var6.animationFrames[var9 * 5 + 1] = (short)sprite.getAnimationFrameOffsetX(sprite.animationFirstFrame[var1] + var9);
            var6.animationFrames[var9 * 5 + 2] = (short)sprite.getAnimationFrameOffsetY(sprite.animationFirstFrame[var1] + var9);
            var6.animationFrames[var9 * 5 + 3] = sprite.animFrameFlags[sprite.animationFirstFrame[var1] + var9];
            var6.animationFrames[var9 * 5 + 4] = (short)animationFrameFrameId;
        }

        putEntry(makeKey(var0, var1, true, var4), var6);
    }

    public static void km_a_105(int var0, int var1) {
        releaseFrameImpl(var0, var1, false);
    }

    private static void releaseFrameImpl(int var0, int var1, boolean var2) {
        removeEntry(makeKey(var0, var1, false, var2));
    }

    public static void km_b_419(int var0, int var1) {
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

    public static void km_a_128(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
        SpriteFrameCache entry = getEntry(makeKey(var0, var1, true, var8));
        int var11 = var2;
        if (var2 == -1) {
            var11 = var3 % entry.animationFrameCount;
        }

        if (var9) {
            currentFade = 255 - var11 * 255 / 12;
        }

        int var12 = GameEngine.fixedToInt(entry.animationFrames[var11 * 5 + 1] * var4);
        int var13 = GameEngine.fixedToInt(entry.animationFrames[var11 * 5 + 2] * var4);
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

        short var14 = entry.animationFrames[var11 * 5 + 4];
        drawFrame(var0, var14, var4, var5, var6, entry.animationFrames[var11 * 5 + 3] ^ var7, var8);
    }
}
