import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class AnimatedSprite {
    protected static final byte[] PNG_SIGNATURE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    protected static final byte[] PNG_TAG_IHDR = new byte[]{73, 72, 68, 82};
    protected static final byte[] PNG_TAG_PLTE = new byte[]{80, 76, 84, 69};
    protected static final byte[] PNG_TAG_TRNS = new byte[]{116, 82, 78, 83};
    protected static final byte[] PNG_TAG_IDAT = new byte[]{73, 68, 65, 84};
    protected static final byte[] PNG_IHDR_TAIL = new byte[]{8, 3, 0, 0, 0};
    protected static final byte[] PNG_IEND_CHUNK = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    static final byte[] ZLIB_STORED_HEADER = new byte[]{120, -100, 1};
    static byte[] pngBuildBuffer;
    static int pngWritePosition;
    static int pngChunkStart;
    static int pngCurrentModule;
    public static int[] crcTable = new int[256];
    static int pngChunkIndex;
    int pngCurrentPalette;
    public static boolean isScaledRendering = false;
    public static boolean k_z_b = false;
    public static int k_i_f;
    public static int k_i_g;
    public static int k_i_h;
    public static int k_i_i;
    public static int k_i_j = 0;
    public static int k_i_k = 0;
    public static int[] k_ai_b;
    public static int[] k_ai_c;
    int k_i_l = -1;
    static short[][] k_aas_a;
    static int[] k_ai_d;
    static int[] k_ai_e;
    static AnimatedSprite[][] k_aaok_a;
    private int k_i_U = -1;
    private int k_i_V = -1;
    private byte[] k_ab_M;
    private static final boolean k_z_j = DeviceConfig.supportsRecolorOnLoad;
    private static int[] k_ai_v = null;
    private BitmapFont k_oq_a;
    private int k_i_W;
    private int k_i_X;
    private boolean k_z_k = false;
    static int k_i_m;
    static int textWidth;
    static int textHeight;
    int fontHeight;
    int lineSpacing;
    private int charSpacing;
    private int spaceWidth;
    private int fontBaselineOffset;
    boolean isUnderlined = false;
    boolean isBold = false;
    static byte[] defaultCharMap;
    byte[] charMap;
    short[][] charMapBuckets;
    private short charMapSize;
    private int fontScale;
    private int[] boundsScratch;
    static short[] wrapLinesBuffer;
    static int drawLineStart = -1;
    static int drawLineEnd = -1;
    static int drawCharLimit = -1;
    int[] bitmapFontPalettes;
    Object[][] recordedImages;
    short[][] recordedX;
    short[][] recordedY;
    short[][] recordedWidth;
    short[][] recordedHeight;
    short[][] recordedSourceX;
    short[][] recordedSourceY;
    int[][] recordedTransform;
    static int recordedCommandIndex = -1;
    static int recordedBatchIndex = -1;
    static int drawMode = 0;
    static int[] sharedDecodeBuffer;
    static short[] sharedDecodeBufferShort;
    static byte[] sharedDecodeBufferIndexed;
    static int[] secondaryDecodeBuffer;
    int moduleCount;
    byte[] moduleSourceXByte;
    byte[] moduleSourceYByte;
    short[] moduleSourceX;
    short[] moduleSourceY;
    short[] moduleWidthShort;
    short[] moduleHeightShort;
    byte[] moduleWidth;
    byte[] moduleHeight;
    short[] moduleShapeParams;
    short[] moduleShapeParamIndex;
    byte[] frameModuleCount;
    short[] frameModuleCountShort;
    short[] frameFirstModule;
    byte[] frameBounds;
    short[] frameBoundsShort;
    byte[] frameExtraBytes;
    short[] frameExtraShorts;
    byte[] frameRectsByte;
    short[] frameRectsShort;
    short[] frameFirstRect;
    byte[] frameModulePacked;
    byte[] frameModuleModuleId;
    short[] frameModuleModuleIdShort;
    byte[] frameModuleFlags;
    short[] frameModuleOffsetX;
    short[] frameModuleOffsetY;
    byte[] frameModuleOffsetXByte;
    byte[] frameModuleOffsetYByte;
    byte[] frameModulePalette;
    byte[] animationFrameCount;
    short[] animationFrameCountShort;
    short[] animationFirstFrame;
    byte[] animFramePacked;
    byte[] animFrameFrameId;
    short[] animFrameFrameIdShort;
    byte[] animFrameDuration;
    short[] animFrameOffsetX;
    short[] animFrameOffsetY;
    byte[] animFrameOffsetXByte;
    byte[] animFrameOffsetYByte;
    byte[] animFrameFlags;
    short[][] moduleRemapTables;
    private int currentRemapTable;
    byte[] moduleDataBlob;
    short[] moduleDataOffsetShort;
    int[] moduleDataOffset;
    byte[][] moduleDataPerModule;
    int featureFlags;
    short[][] palettesArgb4444;
    int[][] palettes;
    byte[][] maybeModuleByteTable;
    byte[] paletteVariantPngPalettes;
    int paletteCount;
    int paletteColorCount;
    int currentPalette;
    boolean hasTransparentColors;
    boolean hasTranslucentColors;
    int renderFlags;
    short pixelEncoding;
    int runIndexMask;
    int runLengthShift;
    static int[] softwareFrameBuffer;
    static int softwareFrameBufferWidth;
    static int softwareFrameBufferHeight;
    static int maybeSoftwareFrameBufferStride;
    static int softwareClipX;
    static int softwareClipY;
    static int softwareClipWidth;
    static int softwareClipHeight;
    short[][][] moduleArgb4444Arrays;
    Image[][][] moduleImageVariants;
    int[][][] moduleRgbArrays;
    Image[][] moduleImages;
    int[][][] k_aaai_b;
    Image[][] k_aaimage_b;
    static boolean k_z_g;
    Image[] k_aimage_a;
    int[] k_ai_k;
    int[] k_ai_l;
    int[] k_ai_m;
    int[] k_ai_n;
    int[] k_ai_o;
    static int k_i_M;
    static int k_i_N;
    static final int[] FLAGS_TO_MIDP_TRANSFORM = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
    static final int[] FLAGS_AFTER_FLIP_X = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
    static final int[] FLAGS_AFTER_FLIP_Y = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
    static final int[] FLAGS_AFTER_ROTATE = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
    byte[] moduleType;
    byte[] moduleColorIndex;
    int[] moduleColor;
    byte[] moduleUsageMask;
    static int boundsMinX;
    static int boundsMinY;
    static int boundsMaxX;
    static int boundsMaxY;
    static int[] frameBoundsScratch = new int[4];
    static boolean isGcAllowed = true;
    static boolean isDrawSuppressed = false;
    static int maybeDecodedModuleCacheMask;
    static int maybeDecodedModuleCacheKey;

    final void releaseTables() {
        if (DeviceConfig.useShortModuleHotspots) {
            this.moduleSourceY = null;
            this.moduleSourceX = null;
        } else {
            this.moduleSourceXByte = null;
            this.moduleSourceYByte = null;
        }

        if (DeviceConfig.useShortModuleDimensions) {
            this.moduleWidthShort = null;
            this.moduleHeightShort = null;
        } else {
            this.moduleWidth = null;
            this.moduleHeight = null;
        }

        if (DeviceConfig.useShortModuleIds) {
            this.frameModuleModuleIdShort = null;
        } else {
            if (DeviceConfig.useShortModuleIdsPerSprite) {
                this.frameModuleModuleIdShort = null;
            }

            this.frameModuleModuleId = null;
        }

        if (DeviceConfig.useShortFrameModuleCount) {
            this.frameModuleCountShort = null;
        } else {
            if (DeviceConfig.useShortFrameModuleCountPerSprite) {
                this.frameModuleCountShort = null;
            }

            this.frameModuleCount = null;
        }

        if (DeviceConfig.useShortAnimationFrameIds) {
            this.animFrameFrameIdShort = null;
        } else {
            if (DeviceConfig.useShortAnimationFrameIdsPerSprite) {
                this.animFrameFrameIdShort = null;
            }

            this.animFrameFrameId = null;
        }

        if (DeviceConfig.useShortAnimationFrameCount) {
            this.animationFrameCountShort = null;
        } else {
            if (DeviceConfig.useShortAnimationFrameCountPerSprite) {
                this.animationFrameCountShort = null;
            }

            this.animationFrameCount = null;
        }

        this.frameFirstModule = null;
        this.frameBounds = null;
        this.frameBoundsShort = null;
        this.frameExtraBytes = null;
        this.frameExtraShorts = null;
        this.frameRectsByte = null;
        this.frameRectsShort = null;
        this.frameFirstRect = null;
        this.frameModulePacked = null;
        this.animationFirstFrame = null;
        this.animFramePacked = null;
        if (this.moduleRemapTables != null) {
            for (int var0 = 0; var0 < this.moduleRemapTables.length; var0++) {
                this.moduleRemapTables[var0] = null;
            }

            this.moduleRemapTables = (short[][])null;
        }

        if (this.maybeModuleByteTable != null) {
            for (int var1 = 0; var1 < this.maybeModuleByteTable.length; var1++) {
                this.maybeModuleByteTable[var1] = null;
            }

            this.maybeModuleByteTable = (byte[][])null;
        }

        if (DeviceConfig.useShortPixelBuffer) {
            if (this.palettesArgb4444 != null) {
                for (int var2 = 0; var2 < this.palettesArgb4444.length; var2++) {
                    this.palettesArgb4444[var2] = null;
                }

                this.palettesArgb4444 = (short[][])null;
            }
        } else if (DeviceConfig.useArgbIntPixelBuffer && this.palettes != null) {
            for (int var3 = 0; var3 < this.palettes.length; var3++) {
                this.palettes[var3] = null;
            }

            this.palettes = (int[][])null;
        }

        this.releaseModuleImages();
        this.k_aimage_a = null;
        this.k_ai_k = null;
        this.k_ai_l = null;
        this.k_ai_m = null;
        this.k_ai_n = null;
        this.k_ai_o = null;
    }

    final void load(byte[] bytes, int var1) {
        this.loadImpl(bytes, var1, 16777215, 1, null);
    }

    private int readModules(int var0, byte[] bytes) {
        this.moduleCount = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
        if (this.moduleCount > 0) {
            if (!DeviceConfig.useShortModuleHotspots || DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 32) == 0) {
                if (DeviceConfig.useByteModuleSourceXY && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 2) != 0)) {
                    this.moduleSourceXByte = new byte[this.moduleCount];
                    this.moduleSourceYByte = new byte[this.moduleCount];
                }
            } else {
                this.moduleSourceX = new short[this.moduleCount];
                this.moduleSourceY = new short[this.moduleCount];
            }

            if (DeviceConfig.useShortModuleDimensions) {
                this.moduleWidthShort = new short[this.moduleCount];
                this.moduleHeightShort = new short[this.moduleCount];
            } else {
                this.moduleWidth = new byte[this.moduleCount];
                this.moduleHeight = new byte[this.moduleCount];
            }

            int var2 = 0;
            byte var3 = 0;
            short[][] shorts = (short[][])null;
            if (DeviceConfig.hasShapeModules) {
                this.moduleType = new byte[this.moduleCount];
                if (DeviceConfig.useIndexedShapeColors) {
                    this.moduleColorIndex = new byte[this.moduleCount];
                } else {
                    this.moduleColor = new int[this.moduleCount];
                }
            }

            boolean var5 = false;
            boolean var6 = false;
            boolean var7 = false;
            boolean var8 = false;
            boolean var9 = false;

            for (int var10 = 0; var10 < this.moduleCount; var10++) {
                var8 = false;
                var9 = false;
                if (DeviceConfig.hasShapeModules) {
                    if ((bytes[var0] & 255) == 0) {
                        var0++;
                        this.moduleType[var10] = 0;
                        var5 = false;
                        var6 = true;
                        var7 = true;
                    } else if ((bytes[var0] & 255) == 255) {
                        var0++;
                        this.moduleType[var10] = 1;
                        var5 = true;
                        var6 = false;
                        var7 = true;
                    } else if ((bytes[var0] & 255) == 254) {
                        var0++;
                        this.moduleType[var10] = 2;
                        var5 = true;
                        var6 = false;
                        var7 = true;
                    } else if ((bytes[var0] & 255) == 253) {
                        var0++;
                        this.moduleType[var10] = 5;
                        var5 = false;
                        var6 = false;
                        var7 = true;
                    } else if ((bytes[var0] & 255) == 252) {
                        var0++;
                        this.moduleType[var10] = 3;
                        var5 = true;
                        var6 = false;
                        var7 = true;
                        var8 = true;
                    } else if ((bytes[var0] & 255) == 251) {
                        var0++;
                        this.moduleType[var10] = 4;
                        var5 = true;
                        var6 = false;
                        var7 = true;
                        var8 = true;
                    } else if ((bytes[var0] & 255) == 250) {
                        var0++;
                        this.moduleType[var10] = 6;
                        var5 = true;
                        var6 = false;
                        var7 = false;
                        var9 = true;
                    } else if ((bytes[var0] & 255) == 249) {
                        var0++;
                        this.moduleType[var10] = 7;
                        var5 = true;
                        var6 = false;
                        var7 = false;
                        var9 = true;
                    }
                } else if ((bytes[var0] & 255) == 0) {
                    var0++;
                    var5 = false;
                    var6 = true;
                    var7 = true;
                }

                if (DeviceConfig.hasShapeModules && var5) {
                    if (DeviceConfig.useIndexedShapeColors) {
                        this.moduleColorIndex[var10] = bytes[var0++];
                        var0 += 3;
                    } else {
                        this.moduleColor[var10] = (bytes[var0++] & 255)
                            + ((bytes[var0++] & 255) << 8)
                            + ((bytes[var0++] & 255) << 16)
                            + ((bytes[var0++] & 255) << 24);
                    }
                }

                if (var6) {
                    if (!DeviceConfig.useShortModuleHotspots || DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 32) == 0) {
                        if (DeviceConfig.useByteModuleSourceXY && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 2) != 0)) {
                            this.moduleSourceXByte[var10] = bytes[var0++];
                            this.moduleSourceYByte[var10] = bytes[var0++];
                        }
                    } else {
                        this.moduleSourceX[var10] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        this.moduleSourceY[var10] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                    }
                }

                if (var7) {
                    if (DeviceConfig.useShortModuleDimensions) {
                        if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 16) == 0) {
                            this.moduleWidthShort[var10] = (short)(bytes[var0++] & 0xFF);
                            this.moduleHeightShort[var10] = (short)(bytes[var0++] & 0xFF);
                        } else {
                            this.moduleWidthShort[var10] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            this.moduleHeightShort[var10] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        }
                    } else {
                        this.moduleWidth[var10] = bytes[var0++];
                        this.moduleHeight[var10] = bytes[var0++];
                    }
                }

                if (DeviceConfig.hasShapeModules) {
                    if (var8) {
                        if (shorts == null) {
                            shorts = new short[this.moduleCount][];
                        }

                        short[] shorts2;
                        (shorts2 = new short[2])[0] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts2[1] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts[var10] = shorts2;
                        var2++;
                        var3 = (byte)(var3 + 2);
                    }

                    if (var9) {
                        if (shorts == null) {
                            shorts = new short[this.moduleCount][];
                        }

                        short[] shorts3;
                        (shorts3 = new short[4])[0] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts3[1] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts3[2] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts3[3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        shorts[var10] = shorts3;
                        var2++;
                        var3 = (byte)(var3 + 4);
                    }
                }
            }

            if (DeviceConfig.hasShapeModules && var2 > 0) {
                this.moduleShapeParams = new short[var3];
                this.moduleShapeParamIndex = new short[var2 << 1];
                int var13 = 0;
                int var14 = 0;

                for (short var15 = 0; var15 < this.moduleCount; var15++) {
                    byte var16;
                    if (this.moduleType[var15] == 3 || this.moduleType[var15] == 4) {
                        var16 = 2;
                    } else if (this.moduleType[var15] != 6 && this.moduleType[var15] != 7) {
                        var16 = -1;
                    } else {
                        var16 = 4;
                    }

                    if (var16 > 0) {
                        this.moduleShapeParamIndex[(var13 << 1) + 0] = var15;
                        this.moduleShapeParamIndex[(var13 << 1) + 1] = (short)(var14);

                        for (int var17 = 0; var17 < var16; var17++) {
                            this.moduleShapeParams[var14] = shorts[var15][var17];
                            var14++;
                        }

                        shorts[var15] = null;
                        var13++;
                    }
                }
            }
        }

        if (DeviceConfig.useModuleUsageMasks && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 64) != 0)) {
            this.moduleUsageMask = new byte[this.moduleCount];
            System.arraycopy(bytes, var0, this.moduleUsageMask, 0, this.moduleCount);
            var0 += this.moduleCount;
        }

        return var0;
    }

    private int readFrameModules(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                this.frameModulePacked = new byte[var2 << 2];
                System.arraycopy(bytes, var0, this.frameModulePacked, 0, this.frameModulePacked.length);
                var0 += this.frameModulePacked.length;
            } else {
                if (DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite && (this.featureFlags & 1048576) != 0) {
                    this.frameModuleModuleIdShort = new short[var2];
                } else {
                    this.frameModuleModuleId = new byte[var2];
                }

                if (DeviceConfig.useShortFrameModuleOffsets) {
                    this.frameModuleOffsetX = new short[var2];
                    this.frameModuleOffsetY = new short[var2];
                } else {
                    this.frameModuleOffsetXByte = new byte[var2];
                    this.frameModuleOffsetYByte = new byte[var2];
                }

                this.frameModuleFlags = new byte[var2];
                if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
                    this.frameModulePalette = new byte[var2];
                }

                for (int var3 = 0; var3 < var2; var3++) {
                    if ((DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite) && (this.featureFlags & 1048576) != 0) {
                        this.frameModuleModuleIdShort[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                    } else if (DeviceConfig.useShortModuleIds) {
                        this.frameModuleModuleIdShort[var3] = (short)(bytes[var0++] & 0xFF);
                    } else {
                        this.frameModuleModuleId[var3] = bytes[var0++];
                    }

                    if (DeviceConfig.useShortFrameModuleOffsets) {
                        if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 1024) == 0) {
                            this.frameModuleOffsetX[var3] = bytes[var0++];
                            this.frameModuleOffsetY[var3] = bytes[var0++];
                        } else {
                            this.frameModuleOffsetX[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            this.frameModuleOffsetY[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        }
                    } else {
                        this.frameModuleOffsetXByte[var3] = bytes[var0++];
                        this.frameModuleOffsetYByte[var3] = bytes[var0++];
                    }

                    if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
                        this.frameModulePalette[var3] = bytes[var0++];
                    }

                    this.frameModuleFlags[var3] = bytes[var0++];
                }
            }
        }

        return var0;
    }

    private int readFrames(int var0, byte[] bytes) {
        if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0) {
            short var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
            if ((this.featureFlags & 1024) == 0) {
                this.frameRectsByte = new byte[var2 << 2];
                System.arraycopy(bytes, var0, this.frameRectsByte, 0, var2 << 2);
                var0 += var2 << 2;
            } else {
                this.frameRectsShort = new short[var2 << 2];
                var0 = readShortArray(bytes, var0, this.frameRectsShort, 0, var2 << 2, false);
            }
        }

        short var3;
        if ((var3 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite && (this.featureFlags & 2048) != 0) {
                this.frameModuleCountShort = new short[var3];
            } else {
                this.frameModuleCount = new byte[var3];
            }

            this.frameFirstModule = new short[var3];
            short var4 = 0;
            if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0) {
                this.frameFirstRect = new short[var3 + 1];
            }

            short var5 = 0;

            for (int var6 = 0; var6 < var3; var6++) {
                if ((DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite) && (this.featureFlags & 2048) != 0) {
                    this.frameModuleCountShort[var6] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                } else if (DeviceConfig.useShortFrameModuleCount) {
                    this.frameModuleCountShort[var6] = (short)(bytes[var0++] & 0xFF);
                } else {
                    this.frameModuleCount[var6] = bytes[var0++];
                }

                if (DeviceConfig.computeFrameFirstModuleIndices) {
                    this.frameFirstModule[var6] = var4;
                    var4 = (short)(var4 + this.getFrameModuleCount(var6));
                } else {
                    this.frameFirstModule[var6] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                }

                if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0 && (this.featureFlags & 32768) != 0) {
                    this.frameFirstRect[var6] = var5;
                    var5 = (short)(var5 + bytes[var0++]);
                }
            }

            if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0) {
                this.frameFirstRect[this.frameFirstRect.length - 1] = var5;
            }

            if (!DeviceConfig.alwaysPrecomputeFrameBounds && (this.featureFlags & 4096) == 0) {
                if (DeviceConfig.hasPrecomputedFrameBounds) {
                    int var7 = var3 << 2;
                    if ((this.featureFlags & 1024) == 0) {
                        this.frameBounds = new byte[var7];

                        for (int var8 = 0; var8 < var7; var8++) {
                            this.frameBounds[var8] = bytes[var0++];
                        }
                    } else {
                        this.frameBoundsShort = new short[var7];

                        for (int var9 = 0; var9 < var7; var9++) {
                            this.frameBoundsShort[var9] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        }
                    }
                } else if ((this.featureFlags & 1024) == 0) {
                    var0 += var3 << 2;
                } else {
                    var0 += var3 << 3;
                }
            }

            if (DeviceConfig.hasFrameExtraBytes && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 8192) != 0)) {
                int var10 = var3 << 2;
                if ((this.featureFlags & 1024) == 0) {
                    this.frameExtraBytes = new byte[var10];

                    for (int var11 = 0; var11 < var10; var11++) {
                        this.frameExtraBytes[var11] = bytes[var0++];
                    }
                } else {
                    this.frameExtraShorts = new short[var10];

                    for (int var12 = 0; var12 < var10; var12++) {
                        this.frameExtraShorts[var12] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                    }
                }
            }
        }

        return var0;
    }

    private int readAnimationFrames(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                this.animFramePacked = new byte[var2 * 5];
                System.arraycopy(bytes, var0, this.animFramePacked, 0, this.animFramePacked.length);
                var0 += this.animFramePacked.length;
            } else {
                if (DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite && (this.featureFlags & 2097152) != 0) {
                    this.animFrameFrameIdShort = new short[var2];
                } else {
                    this.animFrameFrameId = new byte[var2];
                }

                this.animFrameDuration = new byte[var2];
                if (DeviceConfig.useShortAnimationFrameOffsets) {
                    this.animFrameOffsetX = new short[var2];
                    this.animFrameOffsetY = new short[var2];
                } else {
                    this.animFrameOffsetXByte = new byte[var2];
                    this.animFrameOffsetYByte = new byte[var2];
                }

                this.animFrameFlags = new byte[var2];

                for (int var3 = 0; var3 < var2; var3++) {
                    if ((DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite) && (this.featureFlags & 2097152) != 0) {
                        this.animFrameFrameIdShort[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                    } else if (DeviceConfig.useShortAnimationFrameIds) {
                        this.animFrameFrameIdShort[var3] = (short)(bytes[var0++] & 0xFF);
                    } else {
                        this.animFrameFrameId[var3] = bytes[var0++];
                    }

                    this.animFrameDuration[var3] = bytes[var0++];
                    if (DeviceConfig.useShortAnimationFrameOffsets) {
                        if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 262144) == 0) {
                            this.animFrameOffsetX[var3] = bytes[var0++];
                            this.animFrameOffsetY[var3] = bytes[var0++];
                        } else {
                            this.animFrameOffsetX[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            this.animFrameOffsetY[var3] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        }
                    } else {
                        this.animFrameOffsetXByte[var3] = bytes[var0++];
                        this.animFrameOffsetYByte[var3] = bytes[var0++];
                    }

                    this.animFrameFlags[var3] = bytes[var0++];
                }
            }
        }

        return var0;
    }

    private int readAnimations(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite && (this.featureFlags & 524288) != 0) {
                this.animationFrameCountShort = new short[var2];
            } else {
                this.animationFrameCount = new byte[var2];
            }

            this.animationFirstFrame = new short[var2];
            short var3 = 0;

            for (int var4 = 0; var4 < var2; var4++) {
                if ((DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite) && (this.featureFlags & 524288) != 0) {
                    this.animationFrameCountShort[var4] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                } else if (DeviceConfig.useShortAnimationFrameCount) {
                    this.animationFrameCountShort[var4] = (short)(bytes[var0++] & 0xFF);
                } else {
                    this.animationFrameCount[var4] = bytes[var0++];
                }

                if (DeviceConfig.computeAnimationFirstFrameIndices) {
                    this.animationFirstFrame[var4] = var3;
                    var3 = (short)(var3 + this.getAnimationFrameCount(var4));
                } else {
                    this.animationFirstFrame[var4] = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                }
            }
        }

        return var0;
    }

    private void loadImpl(byte[] bytes, int var1, int var2, int var3, Image image) {
        try {
            if (bytes != null) {
                if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                    System.gc();
                }

                var1++;
                var1++;
                boolean var5 = false;
                this.featureFlags = (bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8) + ((bytes[var1++] & 255) << 16) + ((bytes[var1++] & 255) << 24);
                if (DeviceConfig.useColumnarTables) {
                    var1 = this.readModulesColumnar(var1, bytes);
                    var1 = this.readFrameModulesColumnar(var1, bytes);
                    var1 = this.readFramesColumnar(var1, bytes);
                    var1 = this.readAnimationFramesColumnar(var1, bytes);
                    var1 = this.readAnimationsColumnar(var1, bytes);
                } else {
                    var1 = this.readModules(var1, bytes);
                    var1 = this.readFrameModules(var1, bytes);
                    var1 = this.readFrames(var1, bytes);
                    var1 = this.readAnimationFrames(var1, bytes);
                    var1 = this.readAnimations(var1, bytes);
                }

                if (this.moduleCount <= 0) {
                    if (DeviceConfig.printDebugMessages) {
                        System.out.println("WARNING: sprite with num modules = " + this.moduleCount);
                    }

                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }
                } else {
                    if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16777216) != 0)) {
                        var1 = this.readPalettesAndPixelData(var1, bytes, var2, var3);
                    }

                    if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0)) {
                        var1 = this.readPngVariants(var1, bytes, var2);
                    }

                    if (DeviceConfig.hasRgbImageSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 8) != 0)) {
                        this.readRgbImages(var1, bytes);
                    }

                    if (DeviceConfig.keepBaseImagePerPalette) {
                        this.k_aimage_a = new Image[DeviceConfig.maxPaletteCount];
                        this.k_aimage_a[0] = image;
                    }

                    if (DeviceConfig.hasModuleRemapTables) {
                        this.moduleRemapTables = new short[DeviceConfig.maxModuleRemapTables][];
                        this.currentRemapTable = -1;
                    }

                    if (DeviceConfig.buildPngFromModuleStreams && !DeviceConfig.usePrecomputedPngChecksums) {
                        if (DeviceConfig.useShortPixelBuffer) {
                            this.palettesArgb4444 = (short[][])null;
                        } else {
                            this.palettes = (int[][])null;
                        }
                    }

                    int var6;
                    if (DeviceConfig.hasPrecomputedFrameBounds
                        && (DeviceConfig.alwaysPrecomputeFrameBounds || (this.featureFlags & 4096) != 0)
                        && (var6 = this.getFrameCount()) > 0) {
                        int var7 = 0;
                        if ((this.featureFlags & 1024) == 0) {
                            this.frameBounds = new byte[var6 << 2];

                            for (int var8 = 0; var8 < var6; var8++) {
                                this.getFrameBounds(frameBoundsScratch, var8, 0, 0, 0);
                                this.frameBounds[var7++] = (byte)frameBoundsScratch[0];
                                this.frameBounds[var7++] = (byte)frameBoundsScratch[1];
                                this.frameBounds[var7++] = (byte)(frameBoundsScratch[2] - frameBoundsScratch[0]);
                                this.frameBounds[var7++] = (byte)(frameBoundsScratch[3] - frameBoundsScratch[1]);
                            }
                        } else {
                            this.frameBoundsShort = new short[var6 << 2];

                            for (int var9 = 0; var9 < var6; var9++) {
                                this.getFrameBounds(frameBoundsScratch, var9, 0, 0, 0);
                                this.frameBoundsShort[var7++] = (short)frameBoundsScratch[0];
                                this.frameBoundsShort[var7++] = (short)frameBoundsScratch[1];
                                this.frameBoundsShort[var7++] = (short)(frameBoundsScratch[2] - frameBoundsScratch[0]);
                                this.frameBoundsShort[var7++] = (short)(frameBoundsScratch[3] - frameBoundsScratch[1]);
                            }
                        }
                    }

                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }
                }
            }
        } catch (Exception e) {
            if (DeviceConfig.printDebugMessages) {
                new StringBuffer().append("ASprite.Load().").append(e);
            }
        }
    }

    final void releasePixelData() {
        if (!DeviceConfig.buildPngFromModuleStreams) {
            if (DeviceConfig.hasPaletteVariantImages) {
                if (DeviceConfig.trackImageMemoryStats) {
                    k_i_M--;
                    k_i_N = k_i_N - this.getModuleDataBuffer(0).length;
                }

                if (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0) {
                    this.paletteVariantPngPalettes = null;
                }
            }

            this.paletteVariantPngPalettes = null;
            this.palettesArgb4444 = (short[][])null;
            this.palettes = (int[][])null;
            if (!DeviceConfig.storeModuleDataPerModule) {
                this.moduleDataBlob = null;
                if (DeviceConfig.useShortModuleDataOffsets) {
                    this.moduleDataOffsetShort = null;
                } else {
                    this.moduleDataOffset = null;
                }
            } else if (this.moduleDataPerModule != null) {
                for (int var0 = 0; var0 < this.moduleDataPerModule.length; var0++) {
                    this.moduleDataPerModule[var0] = null;
                }

                this.moduleDataPerModule = (byte[][])null;
            }

            if (DeviceConfig.hasRgbImageSprites
                && (this.featureFlags & 8) != 0
                && !DeviceConfig.alwaysUseRgbSprites
                && (!DeviceConfig.hasPerSpriteRgbMode || (this.renderFlags & 1) == 0)
                && this.moduleRgbArrays != null) {
                for (int var1 = 0; var1 < this.moduleRgbArrays.length; var1++) {
                    if (this.moduleRgbArrays[var1] != null) {
                        for (int var2 = 0; var2 < this.moduleRgbArrays[var1].length; var2++) {
                            this.moduleRgbArrays[var1][var2] = null;
                        }
                    }

                    this.moduleRgbArrays[var1] = (int[][])null;
                }

                this.moduleRgbArrays = (int[][][])null;
            }

            if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                System.gc();
            }
        }
    }

    private void setRemapTable(int var0) {
        if (DeviceConfig.hasModuleRemapTables) {
            this.currentRemapTable = var0;
        }
    }

    private int getRemapTable() {
        return DeviceConfig.hasModuleRemapTables ? this.currentRemapTable : -1;
    }

    final int getAnimationFrameDuration(int var0, int var1) {
        return DeviceConfig.maybeUsePackedFrameModuleRecords
            ? this.animFramePacked[(this.animationFirstFrame[var0] + var1) * 5 + 1] & 0xFF
            : this.animFrameDuration[this.animationFirstFrame[var0] + var1] & 0xFF;
    }

    final int getAnimationFrameCount(int var0) {
        return DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite && (this.featureFlags & 524288) != 0
            ? this.animationFrameCountShort[var0]
            : this.animationFrameCount[var0] & 0xFF;
    }

    private int getFrameModuleCount(int var0) {
        return DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite && (this.featureFlags & 2048) != 0
            ? this.frameModuleCountShort[var0]
            : this.frameModuleCount[var0] & 0xFF;
    }

    private int getModuleType(int var0) {
        return DeviceConfig.hasShapeModules ? this.moduleType[var0] : 0;
    }

    final int getModuleWidth(int var0) {
        return DeviceConfig.useShortModuleDimensions ? this.moduleWidthShort[var0] & 65535 : this.moduleWidth[var0] & 0xFF;
    }

    final int getModuleHeight(int var0) {
        return DeviceConfig.useShortModuleDimensions ? this.moduleHeightShort[var0] & 65535 : this.moduleHeight[var0] & 0xFF;
    }

    final int getAnimationFrameOffsetX(int var0) {
        return DeviceConfig.useShortAnimationFrameOffsets ? this.animFrameOffsetX[var0] : this.animFrameOffsetXByte[var0];
    }

    final int getAnimationFrameOffsetY(int var0) {
        return DeviceConfig.useShortAnimationFrameOffsets ? this.animFrameOffsetY[var0] : this.animFrameOffsetYByte[var0];
    }

    private int frameModuleOffsetXAt(int var0) {
        return DeviceConfig.useShortFrameModuleOffsets ? this.frameModuleOffsetX[var0] : this.frameModuleOffsetXByte[var0];
    }

    private int frameModuleOffsetYAt(int var0) {
        return DeviceConfig.useShortFrameModuleOffsets ? this.frameModuleOffsetY[var0] : this.frameModuleOffsetYByte[var0];
    }

    final int getFrameWidth(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.featureFlags & 1024) == 0 ? this.frameBounds[(var0 << 2) + 2] & 0xFF : this.frameBoundsShort[(var0 << 2) + 2] & 65535;
        }

        this.getFrameBounds(frameBoundsScratch, var0, 0, 0, 0);
        return frameBoundsScratch[2] - frameBoundsScratch[0];
    }

    final int getFrameHeight(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.featureFlags & 1024) == 0 ? this.frameBounds[(var0 << 2) + 3] & 0xFF : this.frameBoundsShort[(var0 << 2) + 3] & 65535;
        }

        this.getFrameBounds(frameBoundsScratch, var0, 0, 0, 0);
        return frameBoundsScratch[3] - frameBoundsScratch[1];
    }

    private int getFrameBoundsX(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.featureFlags & 1024) == 0 ? this.frameBounds[(var0 << 2) + 0] : this.frameBoundsShort[(var0 << 2) + 0];
        }

        this.getFrameBounds(frameBoundsScratch, var0, 0, 0, 0);
        return frameBoundsScratch[0];
    }

    private int getFrameBoundsY(int var0) {
        if (DeviceConfig.hasPrecomputedFrameBounds) {
            return (this.featureFlags & 1024) == 0 ? this.frameBounds[(var0 << 2) + 1] : this.frameBoundsShort[(var0 << 2) + 1];
        }

        this.getFrameBounds(frameBoundsScratch, var0, 0, 0, 0);
        return frameBoundsScratch[1];
    }

    private int getFrameModuleModuleId(int var0, int var1) {
        int var2;
        int var3;
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var4 = this.frameFirstModule[var0] + var1 << 2;
            var2 = this.frameModulePacked[var4 + 3] & 255;
            var3 = this.frameModulePacked[var4] & 255;
        } else {
            int var5 = this.frameFirstModule[var0] + var1;
            var2 = this.frameModuleFlags[var5] & 255;
            if (DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite && (this.featureFlags & 1048576) != 0) {
                var3 = this.frameModuleModuleIdShort[var5];
            } else {
                var3 = this.frameModuleModuleId[var5] & 255;
            }
        }

        if (DeviceConfig.hasModuleIdHighBitsInFlags
            && !DeviceConfig.useShortModuleIds
            && (!DeviceConfig.useShortModuleIdsPerSprite || (this.featureFlags & 1048576) == 0)) {
            var3 |= (var2 & 192) << 2;
        }

        return var3;
    }

    private int getFrameModuleFlags(int var0, int var1) {
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var2 = this.frameFirstModule[var0] + var1 << 2;
            return this.frameModulePacked[var2 + 3] & 0xFF;
        } else {
            return this.frameModuleFlags[this.frameFirstModule[var0] + var1] & 0xFF;
        }
    }

    private int getFrameModulePalette(int var0, int var1) {
        int var2 = 0;
        int var3 = 0;
        if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                var2 = this.frameFirstModule[var0] + var1 << 2;
            } else {
                var2 = this.frameFirstModule[var0] + var1;
            }

            var3 = this.frameModulePalette[var2];
        } else {
            var3 = this.currentPalette;
        }

        return var3;
    }

    final int getFrameModuleOffsetX(int var0, int var1) {
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var2 = this.frameFirstModule[var0] + var1 << 2;
            return this.frameModulePacked[var2 + 1];
        } else {
            return this.frameModuleOffsetXAt(this.frameFirstModule[var0] + var1);
        }
    }

    final int getFrameModuleOffsetY(int var0, int var1) {
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var2 = this.frameFirstModule[var0] + var1 << 2;
            return this.frameModulePacked[var2 + 2];
        } else {
            return this.frameModuleOffsetYAt(this.frameFirstModule[var0] + var1);
        }
    }

    final int getAnimationFrameFrameId(int var0, int var1) {
        int var2;
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var3 = (this.animationFirstFrame[var0] + var1) * 5;
            var2 = this.animFramePacked[var3] & 255;
            if (DeviceConfig.hasFrameIdHighBitsInFlags) {
                var2 |= (this.animFramePacked[var3 + 4] & 192) << 2;
            }
        } else {
            int var4 = this.animationFirstFrame[var0] + var1;
            if (DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite && (this.featureFlags & 2097152) != 0) {
                var2 = this.animFrameFrameIdShort[var4];
            } else {
                var2 = this.animFrameFrameId[var4] & 255;
            }

            if (DeviceConfig.hasFrameIdHighBitsInFlags
                && !DeviceConfig.useShortAnimationFrameIds
                && (!DeviceConfig.useShortAnimationFrameIdsPerSprite || (this.featureFlags & 2097152) == 0)) {
                var2 |= (this.animFrameFlags[var4] & 192) << 2;
            }
        }

        return var2;
    }

    final void getFrameBounds(int[] ints, int var1, int var2, int var3, int var4) {
        boundsMinX = Integer.MAX_VALUE;
        boundsMinY = Integer.MAX_VALUE;
        boundsMaxX = Integer.MIN_VALUE;
        boundsMaxY = Integer.MIN_VALUE;
        drawMode = 1;
        int var5 = var4;
        int var6 = var3;
        int var7 = var2;
        int var8 = var1;
        this.drawFrame(null, var8, var7, var6, var5, 0, 0);
        drawMode = 0;
        ints[0] = boundsMinX;
        ints[1] = boundsMinY;
        ints[2] = boundsMaxX;
        ints[3] = boundsMaxY;
    }

    private Image getModuleImage(int var0, int var1) {
        if (this.moduleImages != null
            && var1 >= 0
            && var1 < this.moduleImages.length
            && this.moduleImages[var1] != null
            && var0 >= 0
            && var0 < this.moduleImages[var1].length) {
            return this.moduleImages[var1][var0];
        } else {
            return this.moduleImageVariants != null
                    && var1 >= 0
                    && var1 < this.moduleImageVariants.length
                    && this.moduleImageVariants[var1] != null
                    && var0 >= 0
                    && var0 < this.moduleImageVariants[var1].length
                ? this.moduleImageVariants[var1][var0][0]
                : null;
        }
    }

    final Object getPalette(int var0) {
        if (var0 >= 0 && var0 < this.paletteCount) {
            if (DeviceConfig.useShortPixelBuffer) {
                if (this.palettesArgb4444 != null && var0 < this.palettesArgb4444.length) {
                    return this.palettesArgb4444[var0];
                }
            } else if (this.palettes != null && var0 < this.palettes.length) {
                return this.palettes[var0];
            }
        }

        return null;
    }

    final int getFrameCount() {
        if (DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite && (this.featureFlags & 2048) != 0) {
            return this.frameModuleCountShort == null ? 0 : this.frameModuleCountShort.length;
        } else {
            return this.frameModuleCount == null ? 0 : this.frameModuleCount.length;
        }
    }

    private boolean hasModuleData(int var0) {
        if (DeviceConfig.storeModuleDataPerModule) {
            if (this.moduleDataPerModule == null) {
                return false;
            }

            if (this.moduleDataPerModule[var0] == null) {
                return false;
            }
        } else {
            if (DeviceConfig.useShortModuleDataOffsets) {
                if (this.moduleDataOffsetShort == null) {
                    return false;
                }
            } else if (this.moduleDataOffset == null) {
                return false;
            }

            if (this.moduleDataBlob == null) {
                return false;
            }
        }

        return true;
    }

    private byte[] getModuleDataBuffer(int var0) {
        if (DeviceConfig.storeModuleDataPerModule) {
            return this.moduleDataPerModule == null ? null : this.moduleDataPerModule[var0];
        } else {
            return this.moduleDataBlob;
        }
    }

    private int getModuleDataOffset(int var0) {
        if (DeviceConfig.storeModuleDataPerModule) {
            return 0;
        } else {
            return DeviceConfig.useShortModuleDataOffsets ? this.moduleDataOffsetShort[var0] & 65535 : this.moduleDataOffset[var0];
        }
    }

    final void getFrameRect(int var0, int var1, int[] ints, int var3) {
        if (DeviceConfig.hasFrameRects && this.frameFirstRect != null && ints != null) {
            int var4 = this.frameFirstRect[var0];
            short var5;
            int var6;
            if ((var6 = (var5 = this.frameFirstRect[var0 + 1]) - var4) > 0 && var1 < var6) {
                var4 = var4 + var1 << 2;
                if (DeviceConfig.useShortFrameModuleOffsets && (this.featureFlags & 1024) != 0) {
                    if (this.frameRectsShort != null) {
                        ints[0] = this.frameRectsShort[var4 + 0];
                        ints[1] = this.frameRectsShort[var4 + 1];
                        ints[2] = this.frameRectsShort[var4 + 2] & '\uffff';
                        ints[3] = this.frameRectsShort[var4 + 3] & '\uffff';
                    }
                } else if (this.frameRectsByte != null) {
                    ints[0] = this.frameRectsByte[var4 + 0];
                    ints[1] = this.frameRectsByte[var4 + 1];
                    ints[2] = this.frameRectsByte[var4 + 2] & 255;
                    ints[3] = this.frameRectsByte[var4 + 3] & 255;
                }

                if ((var3 & 1) != 0) {
                    ints[0] = -ints[0] - ints[2];
                }

                if ((var3 & 2) != 0) {
                    ints[1] = -ints[1] - ints[3];
                    return;
                }
            } else {
                ints[0] = 0;
                ints[1] = 0;
                ints[2] = 0;
                ints[3] = 0;
            }
        }
    }

    public static int[] getSharedDecodeBuffer(int[] ints) {
        if (ints != null && ints == sharedDecodeBuffer) {
            if (ints != null && ints == secondaryDecodeBuffer) {
                return null;
            }

            if (secondaryDecodeBuffer == null) {
                if (DeviceConfig.spriteSecondaryScratchBufferSize > 0) {
                    secondaryDecodeBuffer = new int[DeviceConfig.spriteSecondaryScratchBufferSize];
                } else {
                    secondaryDecodeBuffer = new int[DeviceConfig.spriteScratchBufferSize];
                }
            }

            return secondaryDecodeBuffer;
        } else {
            if (sharedDecodeBuffer == null) {
                sharedDecodeBuffer = new int[DeviceConfig.spriteScratchBufferSize];
            }

            return sharedDecodeBuffer;
        }
    }

    private static boolean isOverdrawGuardActive() {
        return DeviceConfig.cacheLastDecodedModule && (maybeDecodedModuleCacheKey & -2147483648) == 0;
    }

    final void setPalette(int var0, int[] ints) {
        this.palettes[var0] = ints;
    }

    private static void km_a_293(int[] ints, int var1, int var2, int var3) {
        if (DeviceConfig.hasSoftwareFrameBuffer) {
            softwareFrameBuffer = ints;
            softwareFrameBufferWidth = var1;
            softwareFrameBufferHeight = var2;
            maybeSoftwareFrameBufferStride = var3;
            softwareClipX = 0;
            softwareClipY = 0;
            softwareClipWidth = var1;
            softwareClipHeight = var2;
        }
    }

    final void drawAnimationFrame(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (DeviceConfig.maybeUseParallelFrameModuleArrays) {
            int var8 = this.animationFirstFrame[var1] + var2;
            int var9;
            if (DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite && (this.featureFlags & 2097152) != 0) {
                var9 = this.animFrameFrameIdShort[var8];
            } else {
                var9 = this.animFrameFrameId[var8] & 255;
            }

            if (DeviceConfig.hasFrameIdHighBitsInFlags
                && !DeviceConfig.useShortAnimationFrameIds
                && (!DeviceConfig.useShortAnimationFrameIdsPerSprite || (this.featureFlags & 2097152) == 0)) {
                var9 |= (this.animFrameFlags[var8] & 192) << 2;
            }

            int animationFrameOffsetX = this.getAnimationFrameOffsetX(var8);
            int animationFrameOffsetY = this.getAnimationFrameOffsetY(var8);
            int var12 = this.animFrameFlags[var8] & 15;
            if ((var5 & 1) != 0) {
                var12 = FLAGS_AFTER_FLIP_X[var12 & 7] | var12 & -8;
                animationFrameOffsetX = -animationFrameOffsetX;
            }

            if ((var5 & 2) != 0) {
                var12 = FLAGS_AFTER_FLIP_Y[var12 & 7] | var12 & -8;
                animationFrameOffsetY = -animationFrameOffsetY;
            }

            if ((var5 & 4) != 0) {
                var12 = FLAGS_AFTER_ROTATE[var12 & 7] | var12 & -8;
                int var13 = animationFrameOffsetX;
                animationFrameOffsetX = -animationFrameOffsetY;
                animationFrameOffsetY = var13;
            }

            this.drawFrame(g, var9, var3 + animationFrameOffsetX, var4 + animationFrameOffsetY, var12, var6, var7);
        } else if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            int var14 = (this.animationFirstFrame[var1] + var2) * 5;
            int var15 = this.animFramePacked[var14] & 255;
            if (DeviceConfig.hasFrameIdHighBitsInFlags) {
                var15 |= (this.animFramePacked[var14 + 4] & 192) << 2;
            }

            if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                if ((var5 & 1) != 0) {
                    var6 += this.animFramePacked[var14 + 2];
                } else {
                    var6 -= this.animFramePacked[var14 + 2];
                }

                if ((var5 & 2) != 0) {
                    var7 += this.animFramePacked[var14 + 3];
                } else {
                    var7 -= this.animFramePacked[var14 + 3];
                }
            } else {
                var6 -= this.animFramePacked[var14 + 2];
                var7 -= this.animFramePacked[var14 + 3];
            }

            this.drawFrame(g, var15, var3 - var6, var4 - var7, var5 ^ this.animFramePacked[var14 + 4] & 15, var6, var7);
        } else {
            int var16 = this.animationFirstFrame[var1] + var2;
            int var17 = 0;
            if (DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite && (this.featureFlags & 2097152) != 0) {
                var17 = this.animFrameFrameIdShort[var16];
            } else {
                var17 = this.animFrameFrameId[var16] & 255;
            }

            if (DeviceConfig.hasFrameIdHighBitsInFlags
                && !DeviceConfig.useShortAnimationFrameIds
                && (!DeviceConfig.useShortAnimationFrameIdsPerSprite || (this.featureFlags & 2097152) == 0)) {
                var17 |= (this.animFrameFlags[var16] & 192) << 2;
            }

            if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                if ((var5 & 1) != 0) {
                    var6 += this.getAnimationFrameOffsetX(var16);
                } else {
                    var6 -= this.getAnimationFrameOffsetX(var16);
                }

                if ((var5 & 2) != 0) {
                    var7 += this.getAnimationFrameOffsetY(var16);
                } else {
                    var7 -= this.getAnimationFrameOffsetY(var16);
                }
            } else {
                var6 -= this.getAnimationFrameOffsetX(var16);
                var7 -= this.getAnimationFrameOffsetY(var16);
            }

            this.drawFrame(g, var17, var3 - var6, var4 - var7, var5 ^ this.animFrameFlags[var16] & 15, var6, var7);
        }
    }

    final void drawFrame(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        int frameModuleCount2 = this.getFrameModuleCount(var1);
        if (DeviceConfig.useWholeFrameImageCache
            && drawMode == 0
            && this.hasFrameCache(var1, this.currentPalette)
            && (!DeviceConfig.maybeSupportsLayerMaskModules || (this.renderFlags & 2) == 0)
            && this.drawCachedFrame(g, var1, var2, var3, var4)) {
            frameModuleCount2 = -1;
        }

        if (frameModuleCount2 > 0) {
            if (isOverdrawGuardActive()) {
                maybeDecodedModuleCacheKey = 268435455;
            }

            if (DeviceConfig.maybeSupportsLayerMaskModules && (this.renderFlags & 2) != 0) {
                int var8 = 0;

                for (int var9 = 0; var9 < frameModuleCount2; var9++) {
                    int frameModuleModuleId2 = this.getFrameModuleModuleId(var1, var9);
                    if (this.getModuleType(frameModuleModuleId2) == 5 && frameModuleModuleId2 < 32) {
                        var8 = 1 << frameModuleModuleId2;
                    } else if ((var8 & maybeDecodedModuleCacheMask) != 0) {
                        this.drawFrameModule(g, var1, var9, var2, var3, var4, var5, var6);
                    }
                }
            } else {
                for (int var11 = 0; var11 < frameModuleCount2; var11++) {
                    this.drawFrameModule(g, var1, var11, var2, var3, var4, var5, var6);
                }
            }

            if (isOverdrawGuardActive()) {
                maybeDecodedModuleCacheKey = 268435455;
            }
        }
    }

    private void drawFrameModule(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        int var8;
        int var9;
        int var10;
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            var8 = this.frameFirstModule[var1] + var2 << 2;
            var9 = this.frameModulePacked[var8 + 3] & 255;
            var10 = this.frameModulePacked[var8] & 255;
        } else {
            var8 = this.frameFirstModule[var1] + var2;
            var9 = this.frameModuleFlags[var8] & 255;
            if (DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite && (this.featureFlags & 1048576) != 0) {
                var10 = this.frameModuleModuleIdShort[var8];
            } else {
                var10 = this.frameModuleModuleId[var8] & 255;
            }
        }

        if (DeviceConfig.hasModuleIdHighBitsInFlags
            && !DeviceConfig.useShortModuleIds
            && (!DeviceConfig.useShortModuleIdsPerSprite || (this.featureFlags & 1048576) == 0)) {
            var10 |= (var9 & 192) << 2;
        }

        if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
            this.currentPalette = this.frameModulePalette[var8] & 255;
        }

        int var11 = var10;
        if (DeviceConfig.hasModuleRemapTables && (!DeviceConfig.hasNestedFrames || (var9 & 16) == 0) && this.currentRemapTable >= 0) {
            var10 = this.moduleRemapTables[this.currentRemapTable][var10];
        }

        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        if (!DeviceConfig.hasNestedFrames || (var9 & 16) == 0) {
            var14 = this.getModuleWidth(var10);
            var15 = this.getModuleHeight(var10);
        }

        if (DeviceConfig.maybeUseParallelFrameModuleArrays) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                var12 = this.frameModulePacked[var8 + 1];
                var13 = this.frameModulePacked[var8 + 2];
            } else {
                var12 = this.frameModuleOffsetXAt(var8);
                var13 = this.frameModuleOffsetYAt(var8);
            }

            if ((var9 & 4) != 0) {
                int var16 = var14;
                var14 = var15;
                var15 = var16;
            }

            if ((var5 & 1) != 0) {
                var9 = FLAGS_AFTER_FLIP_X[var9 & 7] | var9 & -8;
                var12 = -var12 - var14;
            }

            if ((var5 & 2) != 0) {
                var9 = FLAGS_AFTER_FLIP_Y[var9 & 7] | var9 & -8;
                var13 = -var13 - var15;
            }

            if ((var5 & 4) != 0) {
                var9 = FLAGS_AFTER_ROTATE[var9 & 7] | var9 & -8;
                int var17 = var12;
                var12 = -var13 - var15;
                var13 = var17;
            }
        } else {
            if (((var9 ^= var5) & 4) != 0) {
                int var18 = var14;
                var14 = var15;
                var15 = var18;
            }

            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedRotationVariants && (var5 & 4) != 0) {
                    if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                        if ((var5 & 1) != 0) {
                            var13 = -(this.frameModulePacked[var8 + 1] + var15);
                        } else {
                            var13 = this.frameModulePacked[var8 + 1];
                        }

                        if ((var5 & 2) != 0) {
                            var12 = this.frameModulePacked[var8 + 2] + var14;
                        } else {
                            var12 = -(this.frameModulePacked[var8 + 2] + var14);
                        }
                    } else {
                        var13 = this.frameModulePacked[var8 + 1];
                        var12 = -(this.frameModulePacked[var8 + 2] + var14);
                    }
                } else if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                    if ((var5 & 1) != 0) {
                        var12 = -(this.frameModulePacked[var8 + 1] + var14);
                    } else {
                        var12 = this.frameModulePacked[var8 + 1];
                    }

                    if ((var5 & 2) != 0) {
                        var13 = -(this.frameModulePacked[var8 + 2] + var15);
                    } else {
                        var13 = this.frameModulePacked[var8 + 2];
                    }
                } else {
                    var12 = this.frameModulePacked[var8 + 1];
                    var13 = this.frameModulePacked[var8 + 2];
                }
            } else if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedRotationVariants && (var5 & 4) != 0) {
                if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                    if ((var5 & 1) != 0) {
                        var13 = -(this.frameModuleOffsetXAt(var8) + var15);
                    } else {
                        var13 = this.frameModuleOffsetXAt(var8);
                    }

                    if ((var5 & 2) != 0) {
                        var12 = this.frameModuleOffsetYAt(var8) + var14;
                    } else {
                        var12 = -(this.frameModuleOffsetYAt(var8) + var14);
                    }
                } else {
                    var13 = this.frameModuleOffsetXAt(var8);
                    var12 = -(this.frameModuleOffsetYAt(var8) + var14);
                }
            } else if (!DeviceConfig.disableModuleImageVariants && DeviceConfig.usePrerenderedFlipVariants) {
                if ((var5 & 1) != 0) {
                    var12 = -(this.frameModuleOffsetXAt(var8) + var14);
                } else {
                    var12 = this.frameModuleOffsetXAt(var8);
                }

                if ((var5 & 2) != 0) {
                    var13 = -(this.frameModuleOffsetYAt(var8) + var15);
                } else {
                    var13 = this.frameModuleOffsetYAt(var8);
                }
            } else {
                var12 = this.frameModuleOffsetXAt(var8);
                var13 = this.frameModuleOffsetYAt(var8);
            }
        }

        if (DeviceConfig.hasScaleAlphaEffect && GameEngine.isImageEffectEnabled(11)) {
            int var19;
            var12 = (var19 = GameEngine.effectParams[11][1]) * var12 / 100;
            var13 = var19 * var13 / 100;
        }

        var3 += var12;
        var4 += var13;
        if (DeviceConfig.hasNestedFrames && (var9 & 16) != 0) {
            this.drawFrame(g, var10, var3, var4, var9 & 15, var6, var7);
        } else {
            this.drawModule(g, var11, var3, var4, var9 & 15);
        }
    }

    private boolean drawCachedFrame(Graphics g, int var1, int var2, int var3, int var4) {
        boolean var5 = false;
        int frameWidth = this.getFrameWidth(var1);
        int frameHeight = this.getFrameHeight(var1);
        int frameBoundsX = this.getFrameBoundsX(var1);
        int frameBoundsY = this.getFrameBoundsY(var1);
        if ((var4 & 4) != 0) {
            int var10 = frameBoundsX;
            frameBoundsX = frameBoundsY;
            frameBoundsY = var10;
        }

        if ((var4 & 1) != 0) {
            frameBoundsX = -frameBoundsX - frameWidth;
        }

        if ((var4 & 2) != 0) {
            frameBoundsY = -frameBoundsY - frameHeight;
        }

        if ((var4 & 4) != 0) {
            int var11 = frameBoundsX;
            frameBoundsX = -frameBoundsY - frameHeight;
            frameBoundsY = var11;
        }

        var2 += frameBoundsX;
        var3 += frameBoundsY;
        Image image;
        if ((image = this.getFrameImageCache(var1, this.currentPalette)) != null) {
            if ((var4 = FLAGS_TO_MIDP_TRANSFORM[var4 & 7]) == 0) {
                g.drawImage(image, var2, var3, 0);
                var5 = true;
            } else if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                Image image2 = Image.createImage(image, 0, 0, frameWidth, frameHeight, var4);
                g.drawImage(image2, var2, var3, 0);
                var5 = true;
            } else {
                g.drawRegion(image, 0, 0, frameWidth, frameHeight, var4, var2, var3, 0);
                var5 = true;
            }
        } else {
            int[] ints;
            if ((ints = this.getFrameRgbCache(var1, this.currentPalette)) != null) {
                GameEngine.drawRgb(g, ints, 0, frameWidth, var2, var3, frameWidth, frameHeight, true, true, var4);
                var5 = true;
            }
        }

        return var5;
    }

    static void drawRgbToBuffer(int[] ints, int var1, int var2, int var3, int var4, int var5, int[] ints2, int var7, int var8, int var9, int var10) {
        if (var7 > 0 && var8 > 0) {
            if ((var10 & 4) != 0) {
                int var11 = var7;
                var7 = var8;
                var8 = var11;
            }

            int var12 = var4 > 0 ? var4 : 0;
            int var13 = var4 + var7 < var1 ? var4 + var7 : var1;
            int var14 = var5 > 0 ? var5 : 0;
            int var15 = var5 + var8 < var2 ? var5 + var8 : var2;
            var12 = var12 > softwareClipX ? var12 : softwareClipX;
            var13 = var13 < softwareClipX + softwareClipWidth ? var13 : softwareClipX + softwareClipWidth;
            var14 = var14 > softwareClipY ? var14 : softwareClipY;
            var15 = var15 < softwareClipY + softwareClipHeight ? var15 : softwareClipY + softwareClipHeight;
            if (var12 <= var13 && var14 <= var15) {
                int var16 = var13 - var12;
                int var17 = var15 - var14;
                int var18 = var7 - var16;
                int var19 = 0;
                int var20 = 0;
                int var21 = 0;
                int var22 = 0;
                if (((var10 = var10 & 7) & 4) != 0) {
                    int var23 = var16;
                    var16 = var17;
                    var17 = var23;
                    var23 = var7;
                    var7 = var8;
                    var8 = var23;
                    var18 = var7 - var16;
                }

                if (var10 == 0) {
                    var19 = 1;
                    var20 = var1 - var16;
                    var21 = var14 * var1 + var12 - 1;
                    var22 = (var14 - var5) * var7 + (var12 - var4) - 1;
                } else if (var10 == 1) {
                    var19 = -1;
                    var20 = var1 + var16;
                    var21 = var14 * var1 + var13;
                    var22 = (var14 - var5) * var7 + (var7 - (var13 - var4)) - 1;
                } else if (var10 == 2) {
                    var19 = 1;
                    var20 = -(var1 + var16);
                    var21 = (var15 - 1) * var1 + var12 - 1;
                    var22 = (var8 - (var15 - var5)) * var7 + (var12 - var4) - 1;
                } else if (var10 == 3) {
                    var19 = -1;
                    var20 = -(var1 - var16);
                    var21 = (var15 - 1) * var1 + var13;
                    var22 = (var8 - (var15 - var5)) * var7 + (var7 - (var13 - var4)) - 1;
                } else if (var10 == 4) {
                    var19 = var1;
                    var20 = -(var1 * var16) - 1;
                    var21 = (var14 - 1) * var1 + var13 - 1;
                    var22 = (var8 - (var13 - var4)) * var7 + (var14 - var5) - 1;
                } else if (var10 == 5) {
                    var19 = -var1;
                    var20 = var1 * var16 - 1;
                    var21 = var15 * var1 + var13 - 1;
                    var22 = (var8 - (var13 - var4)) * var7 + (var7 - (var15 - var5)) - 1;
                } else if (var10 == 6) {
                    var19 = var1;
                    var20 = -(var1 * var16) + 1;
                    var21 = (var14 - 1) * var1 + var12;
                    var22 = (var12 - var4) * var7 + (var14 - var5) - 1;
                } else if (var10 == 7) {
                    var19 = -var1;
                    var20 = var1 * var16 + 1;
                    var21 = var15 * var1 + var12;
                    var22 = (var12 - var4) * var7 + (var7 - (var15 - var5)) - 1;
                }

                int var24 = var17;
                if (var9 != 0) {
                    if (var9 == 1) {
                        while (--var24 >= 0) {
                            int var25 = var16;

                            while (--var25 >= 0) {
                                var21 += var19;
                                if ((ints2[++var22] & 0xFF000000) != 0) {
                                    ints[var21] = ints2[var22];
                                }
                            }

                            var21 += var20;
                            var22 += var18;
                        }
                    } else if (var3 == 0) {
                        while (--var24 >= 0) {
                            int var26 = var16;

                            while (--var26 >= 0) {
                                var21 += var19;
                                int var27;
                                if ((var27 = ints2[++var22] >> 24 & 0xFF) == 255) {
                                    ints[var21] = ints2[var22];
                                } else if (var27 != 0) {
                                    int var28 = -16777216;
                                    int var29 = ints[var21] & 16711935;
                                    int var30 = ints2[var22] & 16711935;
                                    var28 |= var29 + ((var30 - var29) * var27 >> 8) & 16711935;
                                    var29 = ints[var21] & 0xFF00;
                                    var30 = ints2[var22] & 0xFF00;
                                    var28 |= var29 + ((var30 - var29) * var27 >> 8) & 0xFF00;
                                    ints[var21] = var28;
                                }
                            }

                            var21 += var20;
                            var22 += var18;
                        }
                    } else {
                        while (--var24 >= 0) {
                            int var31 = var16;

                            while (--var31 >= 0) {
                                var21 += var19;
                                var22++;
                                int var32 = ints[var21] >> 24 & 0xFF;
                                int var33 = ints2[var22] >> 24 & 0xFF;
                                if (var32 == 0 || var33 == 255) {
                                    ints[var21] = ints2[var22];
                                } else if (var33 != 0) {
                                    if (var32 == 255) {
                                        int var34 = -16777216;
                                        int var35 = ints[var21] & 16711935;
                                        int var36 = ints2[var22] & 16711935;
                                        var34 |= var35 + ((var36 - var35) * var33 >> 8) & 16711935;
                                        var35 = ints[var21] & 0xFF00;
                                        var36 = ints2[var22] & 0xFF00;
                                        var34 |= var35 + ((var36 - var35) * var33 >> 8) & 0xFF00;
                                        ints[var21] = var34;
                                    } else {
                                        int var37;
                                        if ((var37 = 65025 - (255 - var32) * (255 - var33) >> 8) == 0) {
                                            ints[var21] = 0;
                                        } else {
                                            var32 = (255 - var33) * var32;
                                            int var38 = ints[var21] >> 16 & 0xFF;
                                            int var39 = ((ints2[var22] >> 16 & 0xFF) * var33 + (var32 * var38 >> 8)) / var37;
                                            var38 = ints[var21] >> 8 & 0xFF;
                                            int var40 = ((ints2[var22] >> 8 & 0xFF) * var33 + (var32 * var38 >> 8)) / var37;
                                            var38 = ints[var21] & 0xFF;
                                            int var41 = ((ints2[var22] & 0xFF) * var33 + (var32 * var38 >> 8)) / var37;
                                            if (var39 > 255) {
                                                var39 = 255;
                                            }

                                            if (var40 > 255) {
                                                var40 = 255;
                                            }

                                            if (var41 > 255) {
                                                var41 = 255;
                                            }

                                            ints[var21] = var37 << 24 | var39 << 16 | var40 << 8 | var41;
                                        }
                                    }
                                }
                            }

                            var21 += var20;
                            var22 += var18;
                        }
                    }
                } else {
                    while (--var24 >= 0) {
                        int var42 = var16;

                        while (--var42 >= 0) {
                            var21 += var19;
                            ints[var21] = ints2[++var22];
                        }

                        var21 += var20;
                        var22 += var18;
                    }
                }
            }
        }
    }

    static void fillRectInBuffer(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (var6 > 0 && var7 > 0) {
            int var9 = var4 > 0 ? var4 : 0;
            int var10 = var4 + var6 < var1 ? var4 + var6 : var1;
            int var11 = var5 > 0 ? var5 : 0;
            int var12 = var5 + var7 < var2 ? var5 + var7 : var2;
            var9 = var9 > softwareClipX ? var9 : softwareClipX;
            var10 = var10 < softwareClipX + softwareClipWidth ? var10 : softwareClipX + softwareClipWidth;
            var11 = var11 > softwareClipY ? var11 : softwareClipY;
            var12 = var12 < softwareClipY + softwareClipHeight ? var12 : softwareClipY + softwareClipHeight;
            int var13;
            if (var9 <= var10 && var11 <= var12 && (var13 = var8 >> 24 & 0xFF) != 0) {
                int var14 = var10 - var9;
                int var15 = var12 - var11;
                int var16 = var1 - var14;
                int var17 = var11 * var1 + var9 - 1;
                var5 = var15;
                if (var13 != 255) {
                    int var18 = var8 & 16711935;
                    int var19 = var8 & 0xFF00;
                    if (var3 != 0) {
                        while (--var5 >= 0) {
                            var4 = var14;

                            while (--var4 >= 0) {
                                int var20;
                                if ((var20 = ints[++var17] >> 24 & 0xFF) == 0) {
                                    ints[var17] = var8;
                                } else if (var20 == 255) {
                                    var13 = 255 - var13;
                                    int var21 = -16777216;
                                    var21 = (var21 = 0xFF000000 | var18 + (((ints[var17] & 16711935) - var18) * var13 >> 8) & 16711935)
                                        | var19 + (((ints[var17] & 0xFF00) - var19) * var13 >> 8) & 0xFF00;
                                    ints[var17] = var21;
                                } else {
                                    int var22;
                                    if ((var22 = 65025 - (255 - var20) * (255 - var13) >> 8) == 0) {
                                        ints[var17] = 0;
                                    } else {
                                        var20 = (255 - var13) * var20;
                                        int var23 = ints[var17] >> 16 & 0xFF;
                                        int var24 = ((var8 >> 16 & 0xFF) * var13 + (var20 * var23 >> 8)) / var22;
                                        var23 = ints[var17] >> 8 & 0xFF;
                                        int var25 = ((var8 >> 8 & 0xFF) * var13 + (var20 * var23 >> 8)) / var22;
                                        var23 = ints[var17] & 0xFF;
                                        int var26 = ((var8 & 0xFF) * var13 + (var20 * var23 >> 8)) / var22;
                                        if (var24 > 255) {
                                            var24 = 255;
                                        }

                                        if (var25 > 255) {
                                            var25 = 255;
                                        }

                                        if (var26 > 255) {
                                            var26 = 255;
                                        }

                                        ints[var17] = var22 << 24 | var24 << 16 | var25 << 8 | var26;
                                    }
                                }
                            }

                            var17 += var16;
                        }
                    } else {
                        var13 = 255 - var13;

                        while (--var5 >= 0) {
                            var4 = var14;

                            while (--var4 >= 0) {
                                var17++;
                                int var27 = -16777216;
                                var27 = (var27 = 0xFF000000 | var18 + (((ints[var17] & 16711935) - var18) * var13 >> 8) & 16711935)
                                    | var19 + (((ints[var17] & 0xFF00) - var19) * var13 >> 8) & 0xFF00;
                                ints[var17] = var27;
                            }

                            var17 += var16;
                        }
                    }
                } else {
                    while (--var5 >= 0) {
                        var4 = var14;

                        while (--var4 >= 0) {
                            ints[++var17] = var8;
                        }

                        var17 += var16;
                    }
                }
            }
        }
    }

    static void drawRectInBuffer(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        drawLineInBuffer(ints, var1, var2, var3, var4, var5, var4 + var6, var5, var8);
        drawLineInBuffer(ints, var1, var2, var3, var4, var5, var4, var5 + var7, var8);
        drawLineInBuffer(ints, var1, var2, var3, var4 + var6, var5, var4 + var6, var5 + var7, var8);
        drawLineInBuffer(ints, var1, var2, var3, var4, var5 + var7, var4 + var6, var5 + var7, var8);
    }

    static void copyBufferRegion(int[] ints, int var1, int var2, int[] ints2, int var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = var6 > 0 ? var6 : 0;
        int var11 = var6 + var8 < var1 ? var6 + var8 : var1;
        int var12 = var7 > 0 ? var7 : 0;
        int var13 = var7 + var9 < var2 ? var7 + var9 : var2;
        if (var10 <= var11 && var12 <= var13) {
            int var14 = var8 - (var11 - var10) + (var9 - (var13 - var12)) * var5 - 1 + var4;
            int var15 = var6 + var8 - (var11 - var10) + (var7 + var9 - (var13 - var12)) * var1 - 1;
            var8 = var11 - var10;

            for (int var16 = var13 - var12; --var16 >= 0; var15 += var1 - var8) {
                var6 = var8;

                while (--var6 >= 0) {
                    ints2[++var14] = ints[++var15];
                }

                var14 += var5 - var8;
            }
        }
    }

    static void drawLineInBuffer(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9;
        if ((var9 = var8 >> 24 & 0xFF) != 0) {
            int var10 = softwareClipX > 0 ? softwareClipX : 0;
            int var11 = softwareClipX + softwareClipWidth < var1 ? softwareClipX + softwareClipWidth : var1;
            int var12 = softwareClipY > 0 ? softwareClipY : 0;
            int var13 = softwareClipY + softwareClipHeight < var2 ? softwareClipY + softwareClipHeight : var2;
            var11--;
            var13--;
            if ((var4 > var6 ? var4 : var6) >= var10
                && (var4 < var6 ? var4 : var6) <= var11
                && (var5 > var7 ? var5 : var7) >= var12
                && (var5 < var7 ? var5 : var7) <= var13) {
                int var14 = var6 - var4;
                int var15 = var7 - var5;
                boolean var16 = false;
                if ((var15 < 0 ? -var15 : var15) > (var14 < 0 ? -var14 : var14)) {
                    var16 = true;
                    int var17 = var4;
                    var4 = var5;
                    var5 = var17;
                    var17 = var6;
                    var6 = var7;
                    var7 = var17;
                    var17 = var10;
                    var10 = var12;
                    var12 = var17;
                    var17 = var11;
                    var11 = var13;
                    var13 = var17;
                }

                if (var4 > var6) {
                    int var18 = var4;
                    var4 = var6;
                    var6 = var18;
                    var18 = var5;
                    var5 = var7;
                    var7 = var18;
                }

                var14 = var6 - var4;
                var15 = var7 - var5 < 0 ? -(var7 - var5) : var7 - var5;
                int var19 = var14 / 2;
                int var20 = var5 < var7 ? 1 : -1;
                if (var4 < var10) {
                    for (int var21 = var4; var21 < var10; var21++) {
                        if ((var19 -= var15) < 0) {
                            var5 += var20;
                            var19 += var14;
                        }
                    }

                    var4 = var10;
                }

                while (var5 < var12 || var5 > var13) {
                    var4++;
                    if ((var19 -= var15) < 0) {
                        var5 += var20;
                        var19 += var14;
                    }
                }

                int var22;
                var6 = (var22 = var6 < var11 ? var6 : var11) - (var4 - 1);
                int var23;
                int var24;
                int var25;
                if (var16) {
                    var23 = var4 * var1 + var5;
                    var24 = var1;
                    var25 = var20;
                } else {
                    var23 = var5 * var1 + var4;
                    var24 = 1;
                    var25 = var20 > 0 ? var1 : -var1;
                }

                int var26 = var25;
                if (var9 == 255) {
                    while (--var6 >= 0) {
                        ints[var23] = var8;
                        var23 += var24;
                        if ((var19 -= var15) < 0) {
                            var5 += var20;
                            var23 += var26;
                            var19 += var14;
                            if (var5 < var12) {
                                break;
                            }

                            if (var5 > var13) {
                                return;
                            }
                        }
                    }
                } else {
                    if (var3 == 0) {
                        while (--var6 >= 0) {
                            int var27 = -16777216;
                            int var28 = ints[var23] & 16711935;
                            var27 |= var28 + (((var8 & 16711935) - var28) * var9 >> 8) & 16711935;
                            var28 = ints[var23] & 0xFF00;
                            var27 |= var28 + (((var8 & 0xFF00) - var28) * var9 >> 8) & 0xFF00;
                            ints[var23] = var27;
                            var23 += var24;
                            if ((var19 -= var15) < 0) {
                                var5 += var20;
                                var23 += var26;
                                var19 += var14;
                                if (var5 < var12 || var5 > var13) {
                                    break;
                                }
                            }
                        }

                        return;
                    }

                    while (--var6 >= 0) {
                        int var29;
                        if ((var29 = ints[var23] >> 24 & 0xFF) == 0) {
                            ints[var23] = var8;
                        } else if (var29 == 255) {
                            int var30 = -16777216;
                            int var31 = ints[var23] & 16711935;
                            var30 |= var31 + (((var8 & 16711935) - var31) * var9 >> 8) & 16711935;
                            var31 = ints[var23] & 0xFF00;
                            var30 |= var31 + (((var8 & 0xFF00) - var31) * var9 >> 8) & 0xFF00;
                            ints[var23] = var30;
                        } else {
                            int var32;
                            if ((var32 = 65025 - (255 - var29) * (255 - var9) >> 8) == 0) {
                                ints[var23] = 0;
                            } else {
                                var29 = (255 - var9) * var29;
                                int var33 = ints[var23] >> 16 & 0xFF;
                                int var34 = ((var8 >> 16 & 0xFF) * var9 + (var29 * var33 >> 8)) / var32;
                                var33 = ints[var23] >> 8 & 0xFF;
                                int var35 = ((var8 >> 8 & 0xFF) * var9 + (var29 * var33 >> 8)) / var32;
                                var33 = ints[var23] & 0xFF;
                                int var36;
                                int var37 = ((var36 = var8 & 0xFF) * var9 + (var29 * var33 >> 8)) / var32;
                                if (var34 > 255) {
                                    var34 = 255;
                                }

                                if (var35 > 255) {
                                    var35 = 255;
                                }

                                if (var37 > 255) {
                                    var37 = 255;
                                }

                                ints[var23] = var32 << 24 | var34 << 16 | var35 << 8 | var37;
                            }
                        }

                        var23 += var24;
                        if ((var19 -= var15) < 0) {
                            var5 += var20;
                            var23 += var26;
                            var19 += var14;
                            if (var5 < var12) {
                                break;
                            }

                            if (var5 > var13) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private int readModulesColumnar(int var0, byte[] bytes) {
        this.moduleCount = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
        if (this.moduleCount > 0) {
            if (!DeviceConfig.useShortModuleHotspots || DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 32) == 0) {
                if (DeviceConfig.useByteModuleSourceXY && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 2) != 0)) {
                    this.moduleSourceXByte = new byte[this.moduleCount];
                    this.moduleSourceYByte = new byte[this.moduleCount];
                }
            } else {
                this.moduleSourceX = new short[this.moduleCount];
                this.moduleSourceY = new short[this.moduleCount];
            }

            if (DeviceConfig.useShortModuleDimensions) {
                this.moduleWidthShort = new short[this.moduleCount];
                this.moduleHeightShort = new short[this.moduleCount];
            } else {
                this.moduleWidth = new byte[this.moduleCount];
                this.moduleHeight = new byte[this.moduleCount];
            }

            if (DeviceConfig.hasShapeModules) {
                this.moduleType = new byte[this.moduleCount];
                if (DeviceConfig.useIndexedShapeColors) {
                    this.moduleColorIndex = new byte[this.moduleCount];
                } else {
                    this.moduleColor = new int[this.moduleCount];
                }
            }

            if (DeviceConfig.hasShapeModules && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 4) != 0)) {
                System.arraycopy(bytes, var0, this.moduleType, 0, this.moduleCount);
                var0 += this.moduleCount;
            }

            if (!DeviceConfig.useShortModuleHotspots || DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 32) == 0) {
                if (DeviceConfig.useByteModuleSourceXY && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 2) != 0)) {
                    System.arraycopy(bytes, var0, this.moduleSourceXByte, 0, this.moduleCount);
                    var0 += this.moduleCount;
                    System.arraycopy(bytes, var0, this.moduleSourceYByte, 0, this.moduleCount);
                    var0 += this.moduleCount;
                }
            } else {
                var0 = readShortArray(bytes, var0, this.moduleSourceX, 0, this.moduleCount, false);
                var0 = readShortArray(bytes, var0, this.moduleSourceY, 0, this.moduleCount, false);
            }

            if (DeviceConfig.useShortModuleDimensions) {
                if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 16) == 0) {
                    var0 = readShortArray(bytes, var0, this.moduleWidthShort, 0, this.moduleCount, true);
                    var0 = readShortArray(bytes, var0, this.moduleHeightShort, 0, this.moduleCount, true);
                } else {
                    var0 = readShortArray(bytes, var0, this.moduleWidthShort, 0, this.moduleCount, false);
                    var0 = readShortArray(bytes, var0, this.moduleHeightShort, 0, this.moduleCount, false);
                }
            } else {
                System.arraycopy(bytes, var0, this.moduleWidth, 0, this.moduleCount);
                var0 += this.moduleCount;
                System.arraycopy(bytes, var0, this.moduleHeight, 0, this.moduleCount);
                var0 += this.moduleCount;
            }
        }

        if (DeviceConfig.useModuleUsageMasks && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 64) != 0)) {
            this.moduleUsageMask = new byte[this.moduleCount];
            System.arraycopy(bytes, var0, this.moduleUsageMask, 0, this.moduleCount);
            var0 += this.moduleCount;
        }

        return var0;
    }

    private int readFrameModulesColumnar(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                this.frameModulePacked = new byte[var2 << 2];
                var0 = copyStrided(bytes, var0, this.frameModulePacked, var2, 0, 4);
                var0 = copyStrided(bytes, var0, this.frameModulePacked, var2, 1, 4);
                var0 = copyStrided(bytes, var0, this.frameModulePacked, var2, 2, 4);
                var0 = copyStrided(bytes, var0, this.frameModulePacked, var2, 3, 4);
            } else {
                if (DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite && (this.featureFlags & 1048576) != 0) {
                    this.frameModuleModuleIdShort = new short[var2];
                } else {
                    this.frameModuleModuleId = new byte[var2];
                }

                if (DeviceConfig.useShortFrameModuleOffsets) {
                    this.frameModuleOffsetX = new short[var2];
                    this.frameModuleOffsetY = new short[var2];
                } else {
                    this.frameModuleOffsetXByte = new byte[var2];
                    this.frameModuleOffsetYByte = new byte[var2];
                }

                this.frameModuleFlags = new byte[var2];
                if ((DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite) && (this.featureFlags & 1048576) != 0) {
                    var0 = readShortArray(bytes, var0, this.frameModuleModuleIdShort, 0, var2, false);
                } else if (DeviceConfig.useShortModuleIds) {
                    var0 = readShortArray(bytes, var0, this.frameModuleModuleIdShort, 0, var2, true);
                } else {
                    System.arraycopy(bytes, var0, this.frameModuleModuleId, 0, var2);
                    var0 += var2;
                }

                if (DeviceConfig.useShortFrameModuleOffsets) {
                    if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 1024) == 0) {
                        var0 = readShortArray(bytes, var0, this.frameModuleOffsetX, 0, var2, true);
                        var0 = readShortArray(bytes, var0, this.frameModuleOffsetY, 0, var2, true);
                    } else {
                        var0 = readShortArray(bytes, var0, this.frameModuleOffsetX, 0, var2, false);
                        var0 = readShortArray(bytes, var0, this.frameModuleOffsetY, 0, var2, false);
                    }
                } else {
                    System.arraycopy(bytes, var0, this.frameModuleOffsetXByte, 0, var2);
                    var0 += var2;
                    System.arraycopy(bytes, var0, this.frameModuleOffsetYByte, 0, var2);
                    var0 += var2;
                }

                if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
                    this.frameModulePalette = new byte[var2];
                    System.arraycopy(bytes, var0, this.frameModulePalette, 0, var2);
                    var0 += var2;
                }

                System.arraycopy(bytes, var0, this.frameModuleFlags, 0, var2);
                var0 += var2;
            }
        }

        return var0;
    }

    private int readFramesColumnar(int var0, byte[] bytes) {
        if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0) {
            short var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
            if ((this.featureFlags & 1024) == 0) {
                this.frameRectsByte = new byte[var2 << 2];
                System.arraycopy(bytes, var0, this.frameRectsByte, 0, var2 << 2);
                var0 += var2 << 2;
            } else {
                this.frameRectsShort = new short[var2 << 2];
                var0 = readShortArray(bytes, var0, this.frameRectsShort, 0, var2 << 2, false);
            }
        }

        short var3;
        if ((var3 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite && (this.featureFlags & 2048) != 0) {
                this.frameModuleCountShort = new short[var3];
            } else {
                this.frameModuleCount = new byte[var3];
            }

            this.frameFirstModule = new short[var3];
            short var4 = 0;
            if ((DeviceConfig.useShortFrameModuleCount || DeviceConfig.useShortFrameModuleCountPerSprite) && (this.featureFlags & 2048) != 0) {
                var0 = readShortArray(bytes, var0, this.frameModuleCountShort, 0, var3, false);
            } else if (DeviceConfig.useShortFrameModuleCount) {
                var0 = readShortArray(bytes, var0, this.frameModuleCountShort, 0, var3, true);
            } else {
                System.arraycopy(bytes, var0, this.frameModuleCount, 0, var3);
                var0 += var3;
            }

            if (DeviceConfig.computeFrameFirstModuleIndices) {
                for (int var5 = 0; var5 < var3; var5++) {
                    this.frameFirstModule[var5] = var4;
                    var4 = (short)(var4 + this.getFrameModuleCount(var5));
                }
            } else {
                var0 = readShortArray(bytes, var0, this.frameFirstModule, 0, var3, false);
            }

            if (DeviceConfig.hasFrameRects && (this.featureFlags & 32768) != 0) {
                this.frameFirstRect = new short[var3 + 1];
                short var6 = 0;

                for (int var7 = 0; var7 < var3; var7++) {
                    this.frameFirstRect[var7] = var6;
                    var6 = (short)(var6 + bytes[var0++]);
                }

                this.frameFirstRect[this.frameFirstRect.length - 1] = var6;
            }

            if (!DeviceConfig.alwaysPrecomputeFrameBounds) {
                if (DeviceConfig.hasPrecomputedFrameBounds) {
                    int var8 = var3 << 2;
                    if ((this.featureFlags & 1024) == 0) {
                        this.frameBounds = new byte[var8];
                        var0 = copyStrided(bytes, var0, this.frameBounds, var3, 0, 4);
                        var0 = copyStrided(bytes, var0, this.frameBounds, var3, 1, 4);
                        var0 = copyStrided(bytes, var0, this.frameBounds, var3, 2, 4);
                        var0 = copyStrided(bytes, var0, this.frameBounds, var3, 3, 4);
                    }
                } else if ((this.featureFlags & 1024) == 0) {
                    var0 += var3 << 2;
                } else {
                    var0 += var3 << 3;
                }
            }

            if (DeviceConfig.hasFrameExtraBytes && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 8192) != 0)) {
                int var9 = var3 << 2;
                if ((this.featureFlags & 1024) == 0) {
                    this.frameExtraBytes = new byte[var9];
                    var0 = copyStrided(bytes, var0, this.frameExtraBytes, var3, 0, 4);
                    var0 = copyStrided(bytes, var0, this.frameExtraBytes, var3, 1, 4);
                    var0 = copyStrided(bytes, var0, this.frameExtraBytes, var3, 2, 4);
                    var0 = copyStrided(bytes, var0, this.frameExtraBytes, var3, 3, 4);
                }
            }
        }

        return var0;
    }

    private int readAnimationFramesColumnar(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                this.animFramePacked = new byte[var2 * 5];
                var0 = copyStrided(bytes, var0, this.animFramePacked, var2, 0, 5);
                var0 = copyStrided(bytes, var0, this.animFramePacked, var2, 1, 5);
                var0 = copyStrided(bytes, var0, this.animFramePacked, var2, 2, 5);
                var0 = copyStrided(bytes, var0, this.animFramePacked, var2, 3, 5);
                var0 = copyStrided(bytes, var0, this.animFramePacked, var2, 4, 5);
            } else {
                if (DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite && (this.featureFlags & 2097152) != 0) {
                    this.animFrameFrameIdShort = new short[var2];
                } else {
                    this.animFrameFrameId = new byte[var2];
                }

                this.animFrameDuration = new byte[var2];
                if (DeviceConfig.useShortAnimationFrameOffsets) {
                    this.animFrameOffsetX = new short[var2];
                    this.animFrameOffsetY = new short[var2];
                } else {
                    this.animFrameOffsetXByte = new byte[var2];
                    this.animFrameOffsetYByte = new byte[var2];
                }

                this.animFrameFlags = new byte[var2];
                if ((DeviceConfig.useShortAnimationFrameIds || DeviceConfig.useShortAnimationFrameIdsPerSprite) && (this.featureFlags & 2097152) != 0) {
                    var0 = readShortArray(bytes, var0, this.animFrameFrameIdShort, 0, var2, false);
                } else if (DeviceConfig.useShortAnimationFrameIds) {
                    var0 = readShortArray(bytes, var0, this.animFrameFrameIdShort, 0, var2, true);
                } else {
                    System.arraycopy(bytes, var0, this.animFrameFrameId, 0, var2);
                    var0 += var2;
                }

                System.arraycopy(bytes, var0, this.animFrameDuration, 0, var2);
                var0 += var2;
                if (DeviceConfig.useShortAnimationFrameOffsets) {
                    if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 262144) == 0) {
                        var0 = readShortArray(bytes, var0, this.animFrameOffsetX, 0, var2, true);
                        var0 = readShortArray(bytes, var0, this.animFrameOffsetY, 0, var2, true);
                    } else {
                        var0 = readShortArray(bytes, var0, this.animFrameOffsetX, 0, var2, false);
                        var0 = readShortArray(bytes, var0, this.animFrameOffsetY, 0, var2, false);
                    }
                } else {
                    System.arraycopy(bytes, var0, this.animFrameOffsetXByte, 0, var2);
                    var0 += var2;
                    System.arraycopy(bytes, var0, this.animFrameOffsetYByte, 0, var2);
                    var0 += var2;
                }

                System.arraycopy(bytes, var0, this.animFrameFlags, 0, var2);
                var0 += var2;
            }
        }

        return var0;
    }

    private int readAnimationsColumnar(int var0, byte[] bytes) {
        short var2;
        if ((var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) > 0) {
            if (DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite && (this.featureFlags & 524288) != 0) {
                this.animationFrameCountShort = new short[var2];
            } else {
                this.animationFrameCount = new byte[var2];
            }

            this.animationFirstFrame = new short[var2];
            short var3 = 0;
            if ((DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite) && (this.featureFlags & 524288) != 0) {
                var0 = readShortArray(bytes, var0, this.animationFrameCountShort, 0, var2, false);
            } else if (DeviceConfig.useShortAnimationFrameCount) {
                var0 = readShortArray(bytes, var0, this.animationFrameCountShort, 0, var2, true);
            } else {
                System.arraycopy(bytes, var0, this.animationFrameCount, 0, var2);
                var0 += var2;
            }

            if (DeviceConfig.computeAnimationFirstFrameIndices) {
                for (int var4 = 0; var4 < var2; var4++) {
                    this.animationFirstFrame[var4] = var3;
                    var3 = (short)(var3 + this.getAnimationFrameCount(var4));
                }
            } else {
                var0 = readShortArray(bytes, var0, this.animationFirstFrame, 0, var2, false);
            }
        }

        return var0;
    }

    private int readPalettesAndPixelData(int var0, byte[] bytes, int var2, int var3) {
        if (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16777216) != 0) {
            if (var0 >= bytes.length) {
                return var0;
            }

            short var4 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
            this.paletteCount = bytes[var0++] & 255;
            this.paletteColorCount = bytes[var0++] & 255;
            if ((DeviceConfig.supportsPixelCodec8Bpp || DeviceConfig.supportsPixelCodecRleLiteralRuns || DeviceConfig.supportsLiteralRunRleSpriteFormat)
                && this.paletteColorCount == 0) {
                this.paletteColorCount = 256;
            }

            if (DeviceConfig.useShortPixelBuffer) {
                if (this.palettesArgb4444 == null) {
                    this.palettesArgb4444 = new short[DeviceConfig.maxPaletteCount][];
                }
            } else if (this.palettes == null) {
                this.palettes = new int[DeviceConfig.maxPaletteCount][];
            }

            for (int var5 = 0; var5 < this.paletteCount; var5++) {
                if (DeviceConfig.buildPngFromModuleStreams && (var2 & 1 << var5) == 0) {
                    var0 += var4 == -30584 ? this.paletteColorCount * 4 : this.paletteColorCount * 2;
                } else {
                    if (DeviceConfig.useShortPixelBuffer) {
                        this.palettesArgb4444[var5] = new short[this.paletteColorCount];
                    } else {
                        this.palettes[var5] = new int[this.paletteColorCount];
                    }

                    if (DeviceConfig.supportsPaletteArgb8888 && var4 == -30584) {
                        for (int var6 = 0; var6 < this.paletteColorCount; var6++) {
                            if (DeviceConfig.useShortPixelBuffer) {
                                int var7;
                                if ((
                                        (var7 = ((bytes[var0++] & 240) >> 4) + (bytes[var0++] & 240) + ((bytes[var0++] & 240) << 4) + ((bytes[var0++] & 240) << 8))
                                            & 61440
                                    )
                                    != 61440) {
                                    this.hasTransparentColors = true;
                                    if ((var7 & 61440) != 0) {
                                        this.hasTranslucentColors = true;
                                    }
                                }

                                this.palettesArgb4444[var5][var6] = (short)(var7 & 65535);
                            } else {
                                int var8;
                                if ((
                                        (
                                                var8 = (bytes[var0++] & 255)
                                                    + ((bytes[var0++] & 255) << 8)
                                                    + ((bytes[var0++] & 255) << 16)
                                                    + ((bytes[var0++] & 255) << 24)
                                            )
                                            & 0xFF000000
                                    )
                                    != -16777216) {
                                    this.hasTransparentColors = true;
                                    if ((var8 & 0xFF000000) != 0) {
                                        this.hasTranslucentColors = true;
                                    }
                                }

                                this.palettes[var5][var6] = var8;
                            }
                        }
                    } else if (DeviceConfig.supportsPaletteArgb4444 && var4 == 17476) {
                        for (int var9 = 0; var9 < this.paletteColorCount; var9++) {
                            short var10;
                            if (((var10 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8))) & '\uf000') != 61440) {
                                this.hasTransparentColors = true;
                                if ((var10 & '\uf000') != 0) {
                                    this.hasTranslucentColors = true;
                                }
                            }

                            if (DeviceConfig.useShortPixelBuffer) {
                                this.palettesArgb4444[var5][var9] = (short)(var10 & 65535);
                            } else {
                                this.palettes[var5][var9] = (var10 & '\uf000') << 16
                                    | (var10 & '\uf000') << 12
                                    | (var10 & 3840) << 12
                                    | (var10 & 3840) << 8
                                    | (var10 & 240) << 8
                                    | (var10 & 240) << 4
                                    | (var10 & 15) << 4
                                    | var10 & 15;
                            }
                        }
                    } else if (DeviceConfig.supportsPaletteArgb1555 && var4 == 21781) {
                        for (int var11 = 0; var11 < this.paletteColorCount; var11++) {
                            short var12 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            int var13 = -16777216;
                            if ((var12 & '耀') != 32768) {
                                var13 = 0;
                                this.hasTransparentColors = true;
                            }

                            if (DeviceConfig.useShortPixelBuffer) {
                                int var14 = var13 | (var12 & 31744) << 9 | (var12 & 992) << 6 | (var12 & 31) << 3;
                                this.palettesArgb4444[var5][var11] = (short)(
                                    (var14 >> 24 & 240) << 8 | (var14 >> 16 & 240) << 4 | var14 >> 8 & 240 | (var14 & 240) >> 4
                                );
                            } else {
                                int var15;
                                if ((var15 = var13 | (var12 & 31744) << 9 | (var12 & 992) << 6 | (var12 & 31) << 3) == 16253176) {
                                    var15 = 16711935;
                                }

                                this.palettes[var5][var11] = var15;
                            }
                        }
                    } else if (DeviceConfig.supportsPaletteRgb565 && var4 == 25861) {
                        for (int var16 = 0; var16 < this.paletteColorCount; var16++) {
                            short var17 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            int var18 = -16777216;
                            if ((var17 & '\uffff') == 63519) {
                                var18 = 0;
                                this.hasTransparentColors = true;
                            }

                            if (DeviceConfig.useShortPixelBuffer) {
                                int var19 = var18 | (var17 & '\uf800') << 8 | (var17 & 2016) << 5 | (var17 & 31) << 3;
                                this.palettesArgb4444[var5][var16] = (short)(
                                    (var19 >> 24 & 240) << 8 | (var19 >> 16 & 240) << 4 | var19 >> 8 & 240 | (var19 & 240) >> 4
                                );
                            } else {
                                int var20;
                                if ((var20 = var18 | (var17 & '\uf800') << 8 | (var17 & 2016) << 5 | (var17 & 31) << 3) == 16253176) {
                                    var20 = 16711935;
                                }

                                this.palettes[var5][var16] = var20;
                            }
                        }
                    } else if (DeviceConfig.supportsPaletteRgb332 && var4 == 12803) {
                        for (int var21 = 0; var21 < this.paletteColorCount; var21++) {
                            int var22 = bytes[var0++] & 255;
                            int var23 = -16777216;
                            if (var22 == 192) {
                                var23 = 0;
                                this.hasTransparentColors = true;
                            }

                            if (DeviceConfig.useShortPixelBuffer) {
                                int var24 = var23 | (var22 & 224) << 16 | (var22 & 28) << 11 | (var22 & 3) << 6;
                                this.palettesArgb4444[var5][var21] = (short)(
                                    (var24 >> 24 & 240) << 8 | (var24 >> 16 & 240) << 4 | var24 >> 8 & 240 | (var24 & 240) >> 4
                                );
                            } else {
                                this.palettes[var5][var21] = var23 | (var22 & 224) << 16 | (var22 & 28) << 11 | (var22 & 3) << 6;
                            }
                        }
                    } else if (DeviceConfig.supportsPaletteRgb888 && var4 == -30712) {
                        this.hasTranslucentColors = false;

                        for (int var25 = 0; var25 < this.paletteColorCount; var25++) {
                            if (DeviceConfig.useShortPixelBuffer) {
                                int var26;
                                if ((var26 = ((bytes[var0++] & 240) >> 4) + (bytes[var0++] & 240) + ((bytes[var0++] & 240) << 4)) == 3855) {
                                    this.hasTransparentColors = true;
                                } else {
                                    var26 |= 61440;
                                }

                                this.palettesArgb4444[var5][var25] = (short)(var26 & 65535);
                            } else {
                                int var27;
                                if ((var27 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16)) == 16711935) {
                                    this.hasTransparentColors = true;
                                } else {
                                    var27 |= -16777216;
                                }

                                this.palettes[var5][var25] = var27;
                            }
                        }
                    }
                }
            }

            this.pixelEncoding = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
            if (DeviceConfig.supportsPixelCodecIndexRunWithAlphaPlane && this.pixelEncoding == -22976
                || DeviceConfig.supportsPixelCodecRleSingleOrRunWithAlphaPlane && this.pixelEncoding == -24281
                || DeviceConfig.supportsLiteralRunRleSpriteFormat && this.pixelEncoding == -23978
                || DeviceConfig.maybeSupportsPixelCodec6BitPacked && this.pixelEncoding == -24476
                || DeviceConfig.maybeSupportsPixelCodec7BitPacked && this.pixelEncoding == -24280
                || DeviceConfig.supportsPixelCodecIndexAndAlphaBytes && this.pixelEncoding == -23198
                || DeviceConfig.supportsPixelCodec5BitIndex3BitAlpha && this.pixelEncoding == 933
                || DeviceConfig.supportsPixelCodec3BitIndex5BitAlpha && this.pixelEncoding == 1443) {
                this.hasTransparentColors = true;
                this.hasTranslucentColors = true;
            }

            if ((DeviceConfig.supportsPixelCodecIndexRun || DeviceConfig.supportsPixelCodecIndexRunWithAlphaPlane)
                && (this.pixelEncoding == 25840 || this.pixelEncoding == -22976)) {
                int var28 = this.paletteColorCount - 1;
                this.runIndexMask = 1;

                for (this.runLengthShift = 0; var28 != 0; this.runLengthShift++) {
                    var28 >>= 1;
                    this.runIndexMask <<= 1;
                }

                this.runIndexMask--;
            }

            if (this.moduleCount > 0) {
                if (DeviceConfig.buildPngFromModuleStreams) {
                    if (!DeviceConfig.disableModuleImageVariants && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                        this.initUsageMasks(true, var3);
                        if (this.moduleImageVariants == null) {
                            this.moduleImageVariants = new Image[this.paletteCount][][];
                        }
                    } else if (this.moduleImages == null) {
                        this.moduleImages = new Image[this.paletteCount][];
                    }

                    for (int var29 = 0; var29 < this.paletteCount; var29++) {
                        if (!DeviceConfig.disableModuleImageVariants
                            && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                            if ((var2 & 1 << var29) != 0 && this.moduleImageVariants[var29] == null) {
                                this.moduleImageVariants[var29] = new Image[this.moduleCount][];

                                for (int var30 = 0; var30 < this.moduleCount; var30++) {
                                    int var31 = 1;

                                    for (int var32 = 0; var32 < DeviceConfig.moduleVariantCount; var32++) {
                                        if (DeviceConfig.useModuleUsageMasks && (this.moduleUsageMask[var30] & 1 << var32) != 0) {
                                            var31 = var32 + 1;
                                        }
                                    }

                                    this.moduleImageVariants[var29][var30] = new Image[var31];
                                }
                            }
                        } else if ((var2 & 1 << var29) != 0 && this.moduleImages[var29] == null) {
                            this.moduleImages[var29] = new Image[this.moduleCount];
                        }
                    }

                    if (DeviceConfig.usePrecomputedPngChecksums) {
                        if (DeviceConfig.storeModuleDataPerModule) {
                            this.moduleDataPerModule = new byte[this.moduleCount][];
                        } else {
                            if (DeviceConfig.useShortModuleDataOffsets) {
                                this.moduleDataOffsetShort = new short[this.moduleCount];
                            } else {
                                this.moduleDataOffset = new int[this.moduleCount];
                            }

                            int var33 = 0;
                            int var34 = var0;

                            for (int var35 = 0; var35 < this.moduleCount; var35++) {
                                int var36;
                                if ((this.featureFlags & 128) != 0) {
                                    var36 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24);
                                } else {
                                    var36 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                                }

                                if (DeviceConfig.useShortModuleDataOffsets) {
                                    this.moduleDataOffsetShort[var35] = (short)var33;
                                } else {
                                    this.moduleDataOffset[var35] = var33;
                                }

                                var33 += var36;
                                var0 += var36;
                            }

                            var0 = var34;
                            this.moduleDataBlob = new byte[var33];
                        }

                        for (int var37 = 0; var37 < this.moduleCount; var37++) {
                            int var38;
                            if ((this.featureFlags & 128) != 0) {
                                var38 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24);
                            } else {
                                var38 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            }

                            if (DeviceConfig.storeModuleDataPerModule) {
                                this.moduleDataPerModule[var37] = new byte[var38];
                            }

                            System.arraycopy(bytes, var0, this.getModuleDataBuffer(var37), this.getModuleDataOffset(var37), var38);
                            var0 += var38;
                        }

                        if (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 33554432) != 0) {
                            this.k_ai_k = new int[this.paletteCount];
                            this.k_ai_l = new int[this.paletteCount];
                            this.k_ai_m = new int[this.moduleCount];
                            this.k_ai_n = new int[this.moduleCount];
                            this.k_ai_o = new int[this.moduleCount];

                            for (int var39 = 0; var39 < this.paletteCount; var39++) {
                                this.k_ai_k[var39] = (bytes[var0++] & 255)
                                    + ((bytes[var0++] & 255) << 8)
                                    + ((bytes[var0++] & 255) << 16)
                                    + ((bytes[var0++] & 255) << 24);
                            }

                            for (int var40 = 0; var40 < this.paletteCount; var40++) {
                                this.k_ai_l[var40] = (bytes[var0++] & 255)
                                    + ((bytes[var0++] & 255) << 8)
                                    + ((bytes[var0++] & 255) << 16)
                                    + ((bytes[var0++] & 255) << 24);
                            }

                            for (int var41 = 0; var41 < this.moduleCount; var41++) {
                                this.k_ai_m[var41] = (bytes[var0++] & 255)
                                    + ((bytes[var0++] & 255) << 8)
                                    + ((bytes[var0++] & 255) << 16)
                                    + ((bytes[var0++] & 255) << 24);
                            }

                            for (int var42 = 0; var42 < this.moduleCount; var42++) {
                                this.k_ai_n[var42] = (bytes[var0++] & 255)
                                    + ((bytes[var0++] & 255) << 8)
                                    + ((bytes[var0++] & 255) << 16)
                                    + ((bytes[var0++] & 255) << 24);
                            }

                            for (int var43 = 0; var43 < this.moduleCount; var43++) {
                                this.k_ai_o[var43] = (bytes[var0++] & 255)
                                    + ((bytes[var0++] & 255) << 8)
                                    + ((bytes[var0++] & 255) << 16)
                                    + ((bytes[var0++] & 255) << 24);
                            }
                        }
                    } else {
                        int var44 = var0;

                        for (int var45 = 0; var45 < this.paletteCount; var45++) {
                            if ((var2 & 1 << var45) != 0) {
                                boolean var46 = false;
                                var0 = var44;

                                for (int var47 = 0; var47 < this.moduleCount; var47++) {
                                    short var48 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                                    int var49 = var0;
                                    int moduleWidth2 = this.getModuleWidth(var47);
                                    int moduleHeight2 = this.getModuleHeight(var47);
                                    byte[] bytes2 = null;
                                    if (!DeviceConfig.disableModuleImageVariants
                                        && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                                        for (int var53 = 0;
                                            var53 < DeviceConfig.moduleVariantCount && var53 < this.moduleImageVariants[var45][var47].length;
                                            var53++
                                        ) {
                                            if ((!DeviceConfig.useModuleUsageMasks || (1 << var53 & this.moduleUsageMask[var47]) != 0)
                                                && this.moduleImageVariants[var45][var47][var53] == null) {
                                                if (bytes2 == null) {
                                                    bytes2 = this.decodeModuleToIndexed(bytes, var0, moduleWidth2, moduleHeight2);
                                                }

                                                if (DeviceConfig.padModuleSizeToEven) {
                                                    moduleWidth2 += moduleWidth2 % 2;
                                                    moduleHeight2 += moduleHeight2 % 2;
                                                }

                                                this.moduleImageVariants[var45][var47][var53] = this.buildPngImage(var45, var46, bytes2, moduleWidth2, moduleHeight2, var53);
                                                var46 = true;
                                            }
                                        }
                                    } else if (this.moduleImages[var45][var47] == null) {
                                        bytes2 = this.decodeModuleToIndexed(bytes, var0, moduleWidth2, moduleHeight2);
                                        if (DeviceConfig.padModuleSizeToEven) {
                                            moduleWidth2 += moduleWidth2 % 2;
                                            moduleHeight2 += moduleHeight2 % 2;
                                        }

                                        this.moduleImages[var45][var47] = this.buildPngImage(var45, var46, bytes2, moduleWidth2, moduleHeight2, 0);
                                        var46 = true;
                                    }

                                    var0 = var49 + var48;
                                }
                            }
                        }
                    }
                } else {
                    if (DeviceConfig.storeModuleDataPerModule) {
                        this.moduleDataPerModule = new byte[this.moduleCount][];
                    } else {
                        if (DeviceConfig.useShortModuleDataOffsets) {
                            this.moduleDataOffsetShort = new short[this.moduleCount];
                        } else {
                            this.moduleDataOffset = new int[this.moduleCount];
                        }

                        int var54 = 0;
                        int var55 = var0;

                        for (int var56 = 0; var56 < this.moduleCount; var56++) {
                            int var57;
                            if ((this.featureFlags & 128) != 0) {
                                var57 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24);
                            } else {
                                var57 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                            }

                            if (DeviceConfig.useShortModuleDataOffsets) {
                                this.moduleDataOffsetShort[var56] = (short)var54;
                            } else {
                                this.moduleDataOffset[var56] = var54;
                            }

                            var54 += var57;
                            var0 += var57;
                        }

                        var0 = var55;
                        this.moduleDataBlob = new byte[var54];
                    }

                    for (int var58 = 0; var58 < this.moduleCount; var58++) {
                        int var59;
                        if ((this.featureFlags & 128) != 0) {
                            var59 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24);
                        } else {
                            var59 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
                        }

                        if (DeviceConfig.storeModuleDataPerModule) {
                            this.moduleDataPerModule[var58] = new byte[var59];
                        }

                        System.arraycopy(bytes, var0, this.getModuleDataBuffer(var58), this.getModuleDataOffset(var58), var59);
                        var0 += var59;
                    }
                }
            }
        }

        return var0;
    }

    private int readPngVariants(int var0, byte[] bytes, int var2) {
        if (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0) {
            int var3 = 0;
            if ((this.featureFlags & 128) != 0) {
                var3 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24);
            } else {
                var3 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
            }

            int var4 = 0;
            if (DeviceConfig.buildPngFromModuleStreams) {
                if (DeviceConfig.storeModuleDataPerModule) {
                    this.moduleDataPerModule = new byte[1][];
                    this.moduleDataPerModule[0] = bytes;
                } else {
                    this.moduleDataBlob = bytes;
                }

                var4 = var0;
                var0 += var3;
            } else if (DeviceConfig.storeModuleDataPerModule) {
                this.moduleDataPerModule = new byte[1][];
                this.moduleDataPerModule[0] = new byte[var3];
                System.arraycopy(bytes, var0, this.moduleDataPerModule[0], 0, var3);
                var0 += var3;
            } else {
                this.moduleDataBlob = new byte[var3];
                System.arraycopy(bytes, var0, this.moduleDataBlob, 0, var3);
                var0 += var3;
            }

            this.paletteCount = bytes[var0++] & 255;
            this.paletteColorCount = bytes[var0++] & 255;
            if (this.paletteColorCount == 0) {
                this.paletteColorCount = 256;
            }

            int var5 = this.paletteColorCount * 3 + 4;
            int var6 = this.paletteColorCount + 4;
            int var7 = var5 + var6;
            this.paletteVariantPngPalettes = new byte[this.paletteCount * var7];
            if (DeviceConfig.storeModuleDataPerModule) {
                System.arraycopy(this.moduleDataPerModule[0], 41 + var4, this.paletteVariantPngPalettes, 0, var5);
                System.arraycopy(this.moduleDataPerModule[0], 41 + var5 + 8 + var4, this.paletteVariantPngPalettes, var5, var6);
            } else {
                System.arraycopy(this.moduleDataBlob, 41 + var4, this.paletteVariantPngPalettes, 0, var5);
                System.arraycopy(this.moduleDataBlob, 41 + var5 + 8 + var4, this.paletteVariantPngPalettes, var5, var6);
            }

            System.arraycopy(bytes, var0, this.paletteVariantPngPalettes, var7, (this.paletteCount - 1) * var7);
            var0 += (this.paletteCount - 1) * var7;
            if (DeviceConfig.buildPngFromModuleStreams) {
                if (!DeviceConfig.disableModuleImageVariants && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                    this.moduleImageVariants = new Image[this.paletteCount][][];
                } else {
                    this.moduleImages = new Image[this.paletteCount][];
                }

                for (int var8 = 0; var8 < this.paletteCount; var8++) {
                    if ((var2 & 1 << var8) != 0) {
                        if (DeviceConfig.storeModuleDataPerModule) {
                            System.arraycopy(this.paletteVariantPngPalettes, var8 * (var5 + var6), this.moduleDataPerModule[0], 41 + var4, var5);
                            System.arraycopy(
                                this.paletteVariantPngPalettes, var8 * (var5 + var6) + var5, this.moduleDataPerModule[0], 41 + var5 + 8 + var4, var6
                            );
                        } else {
                            System.arraycopy(this.paletteVariantPngPalettes, var8 * (var5 + var6), this.moduleDataBlob, 41 + var4, var5);
                            System.arraycopy(this.paletteVariantPngPalettes, var8 * (var5 + var6) + var5, this.moduleDataBlob, 41 + var5 + 8 + var4, var6);
                        }

                        if (!DeviceConfig.disableModuleImageVariants
                            && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                            this.moduleImageVariants[var8] = new Image[1][1];
                            if (DeviceConfig.storeModuleDataPerModule) {
                                this.moduleImageVariants[var8][0][0] = GameEngine.createImage(this.moduleDataPerModule[0], var4, var3);
                            } else {
                                this.moduleImageVariants[var8][0][0] = GameEngine.createImage(this.moduleDataBlob, var4, var3);
                            }

                            if (DeviceConfig.trackImageMemoryStats) {
                                k_i_M++;
                                k_i_N = k_i_N + this.moduleImageVariants[var8][0][0].getWidth() * this.moduleImageVariants[var8][0][0].getHeight();
                            }
                        } else {
                            this.moduleImages[var8] = new Image[1];
                            if (DeviceConfig.storeModuleDataPerModule) {
                                this.moduleImages[var8][0] = GameEngine.createImage(this.moduleDataPerModule[0], var4, var3);
                            } else {
                                this.moduleImages[var8][0] = GameEngine.createImage(this.moduleDataBlob, var4, var3);
                            }

                            if (DeviceConfig.trackImageMemoryStats) {
                                k_i_M++;
                                k_i_N = k_i_N + this.moduleImages[var8][0].getWidth() * this.moduleImages[var8][0].getHeight();
                            }
                        }
                    }
                }

                this.paletteVariantPngPalettes = null;
                if (DeviceConfig.storeModuleDataPerModule) {
                    this.moduleDataPerModule[0] = null;
                    this.moduleDataPerModule = (byte[][])null;
                } else {
                    this.moduleDataBlob = null;
                }
            }
        }

        return var0;
    }

    private int readRgbImages(int var0, byte[] bytes) {
        short var2 = (short)((bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8));
        var0++;
        var0++;
        if ((this.featureFlags & 1073741824) != 0) {
            this.paletteCount = bytes[var0++];
            if (DeviceConfig.debugPaletteFormat) {
            }
        } else {
            this.paletteCount = 1;
        }

        if (this.moduleRgbArrays == null) {
            this.moduleRgbArrays = new int[this.paletteCount][][];
        }

        if (var2 == -30584) {
            this.hasTransparentColors = true;
            this.hasTranslucentColors = true;
            if (DeviceConfig.debugPaletteFormat) {
            }
        } else if (var2 == -30712) {
            this.hasTransparentColors = false;
            this.hasTranslucentColors = false;
            if (DeviceConfig.debugPaletteFormat) {
            }
        } else if (var2 == 17476) {
            this.hasTransparentColors = false;
            this.hasTranslucentColors = false;
        }

        for (int var3 = 0; var3 < this.paletteCount; var3++) {
            if (this.moduleRgbArrays[var3] == null) {
                this.moduleRgbArrays[var3] = new int[this.moduleCount][];
            }

            for (int var4 = 0; var4 < this.moduleCount; var4++) {
                int var5;
                int[] ints = new int[var5 = (bytes[var0++] & 255) + ((bytes[var0++] & 255) << 8) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 24)];
                if (var2 == -30584) {
                    var5 >>= 2;

                    for (int var7 = 0; var7 < var5; var7++) {
                        ints[var7] = ((bytes[var0++] & 255) << 24) + ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 8) + (bytes[var0++] & 255);
                        if ((ints[var7] & 16777215) == 16711935) {
                            ints[var7] = 16711935;
                        }
                    }
                } else if (var2 == -30712) {
                    var5 /= 3;

                    for (int var8 = 0; var8 < var5; var8++) {
                        ints[var8] = ((bytes[var0++] & 255) << 16) + ((bytes[var0++] & 255) << 8) + (bytes[var0++] & 255) | 0xFF000000;
                        if ((ints[var8] & 16777215) == 16711935) {
                            ints[var8] = 16711935;
                            this.hasTransparentColors = true;
                        }
                    }
                } else if (var2 == 17476) {
                    var5 >>= 1;

                    for (int var9 = 0; var9 < var5; var9++) {
                        int var10 = bytes[var0] & 240 | bytes[var0] >> 4 & 15;
                        int var11 = (bytes[var0] & 15) << 4 | bytes[var0] & 15;
                        int var12 = bytes[var0 + 1] & 240 | bytes[var0 + 1] >> 4 & 15;
                        int var13 = (bytes[var0 + 1] & 15) << 4 | bytes[var0 + 1] & 15;
                        var0 += 2;
                        ints[var9] = var10 << 24 | var11 << 16 | var12 << 8 | var13;
                        if ((ints[var9] & 16777215) == 16711935) {
                            ints[var9] = 16711935;
                            this.hasTransparentColors = true;
                        }

                        if (var10 != 255) {
                            this.hasTransparentColors = true;
                            if (var10 != 0) {
                                this.hasTranslucentColors = true;
                            }
                        }
                    }
                }

                this.moduleRgbArrays[var3][var4] = ints;
            }
        }

        return var0;
    }

    final void buildModuleImages(int var0, int var1, int var2, int var3) {
        this.ensurePaletteSlot(var0);
        if (k_z_j && k_ai_v != null) {
            this.beginRecolorLoad(var0);
        }

        if (DeviceConfig.buildPngFromModuleStreams) {
            if (DeviceConfig.usePrecomputedPngChecksums) {
                if (this.moduleCount == 0) {
                    return;
                }

                if (var2 == -1) {
                    var2 = this.moduleCount - 1;
                }

                if (!DeviceConfig.disableModuleImageVariants && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                    if (this.moduleImageVariants == null) {
                        this.moduleImageVariants = new Image[this.paletteCount][][];
                    }

                    if (this.moduleImageVariants[var0] == null) {
                        this.moduleImageVariants[var0] = new Image[this.moduleCount][1];
                    }
                } else {
                    if (this.moduleImages == null) {
                        this.moduleImages = new Image[this.paletteCount][];
                    }

                    if (this.moduleImages[var0] == null) {
                        this.moduleImages[var0] = new Image[this.moduleCount];
                    }
                }

                if (var3 >= 0) {
                    if (DeviceConfig.disableModuleImageVariants || !DeviceConfig.usePrerenderedRotationVariants && !DeviceConfig.usePrerenderedFlipVariants) {
                        for (int var4 = var1; var4 <= var2; var4++) {
                            this.moduleImages[var0][var4] = this.moduleImages[var3][var4];
                        }
                    } else {
                        for (int var5 = var1; var5 <= var2; var5++) {
                            this.moduleImageVariants[var0][var5] = this.moduleImageVariants[var3][var5];
                        }
                    }
                } else {
                    int currentPalette2 = this.currentPalette;
                    this.currentPalette = var0;
                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }

                    if (!DeviceConfig.disableModuleImageVariants && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                        for (int var7 = var1; var7 <= var2; var7++) {
                            if ((!DeviceConfig.hasShapeModules || this.moduleType[var7] == 0)
                                && this.getModuleWidth(var7) > 0
                                && this.getModuleHeight(var7) > 0) {
                                this.moduleImageVariants[var0][var7][0] = this.buildModuleImage(
                                    this.currentPalette, false, var7, this.getModuleWidth(var7), this.getModuleHeight(var7), 0
                                );
                            }
                        }
                    } else {
                        for (int var8 = var1; var8 <= var2; var8++) {
                            if ((!DeviceConfig.hasShapeModules || this.moduleType[var8] == 0)
                                && this.getModuleWidth(var8) > 0
                                && this.getModuleHeight(var8) > 0) {
                                this.moduleImages[var0][var8] = this.buildModuleImage(
                                    this.currentPalette, false, var8, this.getModuleWidth(var8), this.getModuleHeight(var8), 0
                                );
                            }
                        }
                    }

                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }

                    this.currentPalette = currentPalette2;
                }

                if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                    System.gc();
                    return;
                }
            }
        } else {
            if (this.moduleCount == 0) {
                return;
            }

            if (var2 == -1) {
                var2 = this.moduleCount - 1;
            }

            if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16777224) != 0)) {
                if (var3 >= 0) {
                    for (int var9 = var1; var9 <= var2; var9++) {
                        if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                            this.moduleRgbArrays[var0][var9] = this.moduleRgbArrays[var3][var9];
                        } else {
                            this.moduleImages[var0][var9] = this.moduleImages[var3][var9];
                        }
                    }
                } else {
                    int currentPalette3 = this.currentPalette;
                    this.currentPalette = var0;
                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }

                    for (int var11 = var1; var11 <= var2; var11++) {
                        if ((!DeviceConfig.useModuleUsageMasks || this.moduleUsageMask == null || this.moduleUsageMask[var11] != 0)
                            && (!DeviceConfig.hasShapeModules || this.moduleType[var11] == 0)) {
                            int moduleWidth2 = this.getModuleWidth(var11);
                            int moduleHeight2 = this.getModuleHeight(var11);
                            int var14 = moduleWidth2 * moduleHeight2;
                            if (moduleWidth2 > 0 && moduleHeight2 > 0) {
                                int[] ints;
                                if (DeviceConfig.hasRgbImageSprites && (this.featureFlags & 8) != 0) {
                                    ints = this.moduleRgbArrays[var0][var11];
                                } else if (DeviceConfig.maybeSupportsScaledRendering && isScaledRendering) {
                                    ints = this.scaleModulePixels(var11);
                                    moduleWidth2 = scaleX(this.getModuleWidth(var11));
                                    moduleHeight2 = scaleY(this.getModuleHeight(var11));
                                    var14 = moduleWidth2 * moduleHeight2;
                                } else {
                                    ints = this.decodeModuleToArgb(var11);
                                }

                                if (ints != null) {
                                    if (k_z_j && k_ai_v != null) {
                                        this.storeRecoloredModuleImage(ints, moduleWidth2, moduleHeight2, var0, var11);
                                    } else {
                                        this.storeModuleImage(ints, moduleWidth2, moduleHeight2, var0, var11);
                                    }

                                    if (DeviceConfig.trackImageMemoryStats) {
                                        k_i_M++;
                                        k_i_N += var14;
                                    }
                                }
                            }
                        }
                    }

                    if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                        System.gc();
                    }

                    this.currentPalette = currentPalette3;
                }
            }

            if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0)) {
                try {
                    if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                        if (this.moduleRgbArrays[var0] == null) {
                            this.moduleRgbArrays[var0] = new int[1][];
                        }
                    } else if (this.moduleImages[var0] == null) {
                        this.moduleImages[var0] = new Image[1];
                    }

                    int var16 = this.paletteColorCount * 3 + 4;
                    int var17 = this.paletteColorCount + 4;
                    byte[] moduleDataBuffer = this.getModuleDataBuffer(0);
                    System.arraycopy(this.paletteVariantPngPalettes, var0 * (var16 + var17), moduleDataBuffer, 41, var16);
                    System.arraycopy(this.paletteVariantPngPalettes, var0 * (var16 + var17) + var16, moduleDataBuffer, 41 + var16 + 8, var17);
                    if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                        this.moduleRgbArrays[var0][0] = new int[moduleDataBuffer.length];
                        System.arraycopy(moduleDataBuffer, 0, this.moduleRgbArrays[var0][0], 0, moduleDataBuffer.length);
                        if (DeviceConfig.trackImageMemoryStats) {
                            k_i_M++;
                            k_i_N += moduleDataBuffer.length;
                        }
                    } else {
                        this.moduleImages[var0][0] = GameEngine.createImage(this.moduleDataBlob, 0, moduleDataBuffer.length);
                        if (DeviceConfig.trackImageMemoryStats) {
                            k_i_M++;
                            k_i_N = k_i_N + this.moduleImages[var0][0].getWidth() * this.moduleImages[var0][0].getHeight();
                        }
                    }
                } catch (Exception e) {
                    new StringBuffer().append("exception ").append(e);
                }
            }

            if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
                System.gc();
            }
        }
    }

    private void storeModuleImage(int[] ints, int var1, int var2, int var3, int var4) {
        int var5 = var1 * var2;
        if (!DeviceConfig.alwaysUseRgbSprites && (!DeviceConfig.hasPerSpriteRgbMode || (this.renderFlags & 1) == 0)) {
            boolean var6 = false;

            for (int var7 = 0; var7 < var5; var7++) {
                if ((ints[var7] & 0xFF000000) != -16777216) {
                    var6 = true;
                    break;
                }
            }

            this.moduleImages[var3][var4] = GameEngine.createRgbImage(ints, var1, var2, var6);
        } else if (!DeviceConfig.hasRgbImageSprites || (this.featureFlags & 8) == 0) {
            if (this.moduleRgbArrays[var3][var4] == null || this.moduleRgbArrays[var3][var4].length != var5) {
                this.moduleRgbArrays[var3][var4] = new int[var5];
            }

            System.arraycopy(ints, 0, this.moduleRgbArrays[var3][var4], 0, var5);
            return;
        }
    }

    final void prepareFrame(int var0, int var1, int var2) {
        boolean isGcAllowed2 = isGcAllowed;
        if (!DeviceConfig.skipSpriteLoadGc && isGcAllowed) {
            System.gc();
            isGcAllowed = false;
        }

        int frameModuleCount2 = this.getFrameModuleCount(var1);

        for (int var5 = 0; var5 < frameModuleCount2; var5++) {
            int frameModuleModuleId2 = this.getFrameModuleModuleId(var1, var5);
            int frameModuleFlags2 = this.getFrameModuleFlags(var1, var5);
            if (DeviceConfig.hasNestedFrames && (frameModuleFlags2 & 16) != 0) {
                this.prepareFrame(var0, frameModuleModuleId2, var2);
            } else {
                if (DeviceConfig.hasModuleRemapTables && var2 >= 0) {
                    frameModuleModuleId2 = this.moduleRemapTables[var2][frameModuleModuleId2];
                }

                int var8 = var0;
                if (DeviceConfig.hasPerFrameModulePalette && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16384) != 0)) {
                    var8 = this.getFrameModulePalette(var1, var5);
                }

                if (this.getModuleImage(frameModuleModuleId2, var8) == null) {
                    this.buildModuleImages(var8, frameModuleModuleId2, frameModuleModuleId2, -1);
                }
            }
        }

        if (!DeviceConfig.skipSpriteLoadGc) {
            isGcAllowed = isGcAllowed2;
            if (isGcAllowed) {
                System.gc();
            }
        }
    }

    private void ensurePaletteSlot(int var0) {
        if (DeviceConfig.useShortPixelBuffer) {
            if (DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                if (this.moduleArgb4444Arrays == null) {
                    this.moduleArgb4444Arrays = new short[this.paletteCount][][];
                }

                if (this.moduleArgb4444Arrays[var0] == null) {
                    this.moduleArgb4444Arrays[var0] = new short[this.moduleCount][];
                    return;
                }
            } else {
                if (this.moduleImages == null) {
                    this.moduleImages = new Image[this.paletteCount][];
                }

                if (this.moduleImages[var0] == null) {
                    this.moduleImages[var0] = new Image[this.moduleCount];
                    return;
                }
            }
        } else if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
            if (this.moduleRgbArrays == null) {
                this.moduleRgbArrays = new int[this.paletteCount][][];
            }

            if (this.moduleRgbArrays[var0] == null) {
                this.moduleRgbArrays[var0] = new int[this.moduleCount][];
                return;
            }
        } else {
            if (this.moduleImages == null) {
                this.moduleImages = new Image[this.paletteCount][];
            }

            if (this.moduleImages[var0] == null) {
                this.moduleImages[var0] = new Image[this.moduleCount];
            }
        }
    }

    private int addPalette() {
        int var0 = -1;
        if (DeviceConfig.useShortPixelBuffer) {
            if (DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                if (this.moduleArgb4444Arrays != null) {
                    int var1 = this.moduleArgb4444Arrays.length + 1;
                    short[][][] moduleArgb4444Arrays2 = this.moduleArgb4444Arrays;
                    this.moduleArgb4444Arrays = new short[var1][][];

                    for (int var3 = 0; var3 < var1 - 1; var3++) {
                        this.moduleArgb4444Arrays[var3] = moduleArgb4444Arrays2[var3];
                    }

                    var0 = var1 - 1;
                }
            } else if (this.moduleImages != null) {
                int var4 = this.moduleImages.length + 1;
                Image[][] moduleImages2 = this.moduleImages;
                this.moduleImages = new Image[var4][];

                for (int var6 = 0; var6 < var4 - 1; var6++) {
                    this.moduleImages[var6] = moduleImages2[var6];
                }

                var0 = var4 - 1;
            }
        } else if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
            if (this.moduleRgbArrays != null) {
                int var7 = this.moduleRgbArrays.length + 1;
                int[][][] moduleRgbArrays2 = this.moduleRgbArrays;
                this.moduleRgbArrays = new int[var7][][];

                for (int var9 = 0; var9 < var7 - 1; var9++) {
                    this.moduleRgbArrays[var9] = moduleRgbArrays2[var9];
                }

                var0 = var7 - 1;
            }
        } else if (this.moduleImages != null) {
            int var10 = this.moduleImages.length + 1;
            Image[][] moduleImages3 = this.moduleImages;
            this.moduleImages = new Image[var10][];

            for (int var12 = 0; var12 < var10 - 1; var12++) {
                this.moduleImages[var12] = moduleImages3[var12];
            }

            var0 = var10 - 1;
        }

        if (var0 > -1) {
            this.paletteCount = var0 + 1;
            this.ensurePaletteSlot(var0);
        }

        return var0;
    }

    final void releaseDecodeData() {
        if (DeviceConfig.usePrecomputedPngChecksums) {
            if (DeviceConfig.useShortPixelBuffer) {
                if (this.palettesArgb4444 != null) {
                    for (int var0 = 0; var0 < this.palettesArgb4444.length; var0++) {
                        this.palettesArgb4444[var0] = null;
                    }

                    this.palettesArgb4444 = (short[][])null;
                }
            } else if (this.palettes != null) {
                for (int var1 = 0; var1 < this.palettes.length; var1++) {
                    this.palettes[var1] = null;
                }

                this.palettes = (int[][])null;
            }

            if (this.maybeModuleByteTable != null) {
                for (int var2 = 0; var2 < this.maybeModuleByteTable.length; var2++) {
                    this.maybeModuleByteTable[var2] = null;
                }

                this.maybeModuleByteTable = (byte[][])null;
            }

            if (!DeviceConfig.storeModuleDataPerModule) {
                this.moduleDataBlob = null;
                if (DeviceConfig.useShortModuleDataOffsets) {
                    this.moduleDataOffsetShort = null;
                } else {
                    this.moduleDataOffset = null;
                }
            } else if (this.moduleDataPerModule != null) {
                for (int var3 = 0; var3 < this.moduleDataPerModule.length; var3++) {
                    this.moduleDataPerModule[var3] = null;
                }

                this.moduleDataPerModule = (byte[][])null;
            }

            this.k_ai_k = null;
            this.k_ai_m = null;
            this.k_ai_o = null;
            this.k_ai_n = null;
            this.k_ai_l = null;
            if (DeviceConfig.hasShapeModules) {
                this.moduleType = null;
                if (DeviceConfig.useIndexedShapeColors) {
                    this.moduleColorIndex = null;
                    return;
                }

                this.moduleColor = null;
            }
        }
    }

    private void releaseModuleImages() {
        if (DeviceConfig.useShortPixelBuffer) {
            if (DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                if (this.moduleArgb4444Arrays != null) {
                    for (int var0 = 0; var0 < this.moduleArgb4444Arrays.length; var0++) {
                        if (this.moduleArgb4444Arrays[var0] != null) {
                            for (int var1 = 0; var1 < this.moduleArgb4444Arrays[var0].length; var1++) {
                                this.moduleArgb4444Arrays[var0][var1] = null;
                            }

                            this.moduleArgb4444Arrays[var0] = (short[][])null;
                        }
                    }

                    this.moduleArgb4444Arrays = (short[][][])null;
                    return;
                }
            } else if (this.moduleImages != null) {
                for (int var2 = 0; var2 < this.moduleImages.length; var2++) {
                    this.moduleImages[var2] = null;
                }

                this.moduleImages = (Image[][])null;
                return;
            }
        } else if (!DeviceConfig.alwaysUseRgbSprites && (!DeviceConfig.hasPerSpriteRgbMode || (this.renderFlags & 1) == 0)) {
            if (this.moduleImages != null) {
                for (int var3 = 0; var3 < this.moduleImages.length; var3++) {
                    this.moduleImages[var3] = null;
                }

                this.moduleImages = (Image[][])null;
            }
        } else if (this.moduleRgbArrays != null) {
            for (int var4 = 0; var4 < this.moduleRgbArrays.length; var4++) {
                if (this.moduleRgbArrays[var4] != null) {
                    for (int var5 = 0; var5 < this.moduleRgbArrays[var4].length; var5++) {
                        this.moduleRgbArrays[var4][var5] = null;
                    }

                    this.moduleRgbArrays[var4] = (int[][])null;
                }
            }

            this.moduleRgbArrays = (int[][][])null;
            return;
        }
    }

    private int findShapeParamIndex(int var0) {
        if (this.moduleShapeParamIndex != null) {
            for (byte var1 = 0; var1 < this.moduleShapeParamIndex.length; var1 = (byte)(var1 + 2)) {
                if (this.moduleShapeParamIndex[var1] == var0) {
                    return this.moduleShapeParamIndex[var1 + 1];
                }
            }
        }

        return -1;
    }

    private void drawModule(Graphics g, int var1, int var2, int var3, int var4) {
        if (!DeviceConfig.hasDrawSuppressDebugKey || !isDrawSuppressed) {
            if (DeviceConfig.hasModuleRemapTables && this.currentRemapTable >= 0) {
                var1 = this.moduleRemapTables[this.currentRemapTable][var1];
            }

            if (DeviceConfig.recordModuleVariantUsage && drawMode == 3) {
                this.moduleUsageMask[var1] = (byte)(this.moduleUsageMask[var1] | 1 << (var4 & 7));
            } else {
                int moduleWidth2 = this.getModuleWidth(var1);
                int moduleHeight2 = this.getModuleHeight(var1);
                int var7 = moduleWidth2;
                int var8 = moduleHeight2;
                if ((var4 & 4) != 0) {
                    int var9 = moduleWidth2;
                    moduleWidth2 = moduleHeight2;
                    moduleHeight2 = var9;
                }

                if (DeviceConfig.hasShapeModules && this.moduleType[var1] != 0 && g != null) {
                    if (DeviceConfig.useIndexedShapeColors) {
                        g.setColor(this.moduleColorIndex[var1]);
                    } else if (DeviceConfig.hasConstantAlphaEffect && GameEngine.isImageEffectEnabled(7)) {
                        g.setColor(GameEngine.grayscaleFromRed(this.moduleColor[var1]));
                    } else {
                        g.setColor(this.moduleColor[var1]);
                    }

                    if (DeviceConfig.hasScaleAlphaEffect && GameEngine.isImageEffectEnabled(11)) {
                        int var10 = GameEngine.effectParams[11][1];
                        moduleWidth2 = moduleWidth2 * var10 / 100;
                        moduleHeight2 = moduleHeight2 * var10 / 100;
                    }

                    switch (this.moduleType[var1]) {
                        case 1:
                            if (!DeviceConfig.useFullSizeOutlineRect) {
                                moduleWidth2--;
                                moduleHeight2--;
                            }

                            if (DeviceConfig.hasConstantAlphaEffect && GameEngine.isImageEffectEnabled(10)) {
                                int var11 = GameEngine.effectParams[10][1];
                                GameEngine.drawAlphaRect(g, var2, var3, moduleWidth2, moduleHeight2, this.moduleColor[var1] & 16777215 | var11 << 24);
                                return;
                            }

                            GameEngine.drawRect(var2, var3, moduleWidth2, moduleHeight2);
                            return;
                        case 2:
                            if (DeviceConfig.useIndexedShapeColors) {
                                GameEngine.fillRect(g, var2, var3, moduleWidth2, moduleHeight2);
                                return;
                            }

                            if ((this.moduleColor[var1] & 0xFF000000) != -16777216 && (this.moduleColor[var1] & 0xFF000000) != 0) {
                                if (DeviceConfig.hasConstantAlphaEffect && GameEngine.isImageEffectEnabled(7)) {
                                    GameEngine.setTranslucentFillColor(GameEngine.grayscaleFromRed(this.moduleColor[var1]));
                                    GameEngine.fillRectTranslucent(g, var2, var3, moduleWidth2, moduleHeight2);
                                    return;
                                }

                                GameEngine.setTranslucentFillColor(this.moduleColor[var1]);
                                GameEngine.fillRectTranslucent(g, var2, var3, moduleWidth2, moduleHeight2);
                                return;
                            }

                            if (DeviceConfig.hasConstantAlphaEffect && GameEngine.isImageEffectEnabled(10)) {
                                int var12 = GameEngine.effectParams[10][1];
                                GameEngine.setTranslucentFillColor(this.moduleColor[var1] & 16777215 | var12 << 24);
                                GameEngine.fillRectTranslucent(g, var2, var3, moduleWidth2, moduleHeight2);
                                return;
                            }

                            GameEngine.fillRect(g, var2, var3, moduleWidth2, moduleHeight2);
                            return;
                        case 3:
                        case 4:
                            int var13;
                            if ((var13 = this.findShapeParamIndex(var1)) == -1) {
                                return;
                            }

                            int var14 = this.moduleShapeParams[var13 + 0];
                            int var15 = this.moduleShapeParams[var13 + 1];
                            if ((var4 & 1) != 0) {
                                var14 = 90 - var14;
                            }

                            if ((var4 & 2) != 0) {
                                var14 = -var14;
                                var15 = -var15;
                            }

                            if ((var4 & 4) != 0) {
                                var14 -= 90;
                            }

                            if (this.moduleType[var1] != 3) {
                                g.fillArc(var2, var3, moduleWidth2, moduleHeight2, var14, var15);
                                return;
                            }

                            g.drawArc(var2, var3, moduleWidth2, moduleHeight2, var14, var15);
                        case 5:
                        default:
                            break;
                        case 6:
                        case 7:
                            int var16;
                            if ((var16 = this.findShapeParamIndex(var1)) != -1) {
                                short var17 = this.moduleShapeParams[var16 + 0];
                                short var18 = this.moduleShapeParams[var16 + 1];
                                short var19 = this.moduleShapeParams[var16 + 2];
                                short var20 = this.moduleShapeParams[var16 + 3];
                                if (this.moduleType[var1] == 6) {
                                    g.drawLine(var2, var3, var2 + var17, var3 + var18);
                                    g.drawLine(var2 + var17, var3 + var18, var2 + var19, var3 + var20);
                                    g.drawLine(var2, var3, var2 + var19, var3 + var20);
                                    return;
                                }

                                g.fillTriangle(var2, var3, var2 + var17, var3 + var18, var2 + var19, var3 + var20);
                            }
                    }
                } else if (DeviceConfig.trackBoundsInBoundsMode && drawMode == 1) {
                    if (var2 < boundsMinX) {
                        boundsMinX = var2;
                    }

                    if (var3 < boundsMinY) {
                        boundsMinY = var3;
                    }

                    if (var2 + moduleWidth2 > boundsMaxX) {
                        boundsMaxX = var2 + moduleWidth2;
                    }

                    if (var3 + moduleHeight2 > boundsMaxY) {
                        boundsMaxY = var3 + moduleHeight2;
                    }
                } else if (!DeviceConfig.hasSoftwareFrameBuffer || !DeviceConfig.hasShapeModules || this.moduleType[var1] == 0) {
                    if (DeviceConfig.rebuildModulesLazilyOnPaletteChange
                        && this.currentPalette == this.k_i_U
                        && this.k_ab_M != null
                        && this.k_ab_M[var1] != (byte)this.k_i_V) {
                        boolean isGcAllowed2 = isGcAllowed;
                        isGcAllowed = false;
                        this.buildModuleImages(this.currentPalette, var1, var1, -1);
                        isGcAllowed = isGcAllowed2;
                        this.k_ab_M[var1] = (byte)this.k_i_V;
                    }

                    if (DeviceConfig.buildPngFromModuleStreams) {
                        if ((var4 & 4) != 0) {
                            int var22 = moduleWidth2;
                            moduleWidth2 = moduleHeight2;
                            moduleHeight2 = var22;
                        }

                        if (DeviceConfig.hasPaletteVariantImages && (this.featureFlags & 536870912) != 0) {
                            if (moduleWidth2 > 0 && moduleHeight2 > 0) {
                                int clipX = g.getClipX();
                                int clipY = g.getClipY();
                                int clipWidth = g.getClipWidth();
                                int clipHeight = g.getClipHeight();
                                int var27 = var2;
                                int var28 = var3;
                                int var29 = var2 + moduleWidth2;
                                int var30 = var3 + moduleHeight2;
                                if (var2 < clipX) {
                                    var27 = clipX;
                                }

                                if (var3 < clipY) {
                                    var28 = clipY;
                                }

                                if (var29 > clipX + clipWidth) {
                                    var29 = clipX + clipWidth;
                                }

                                if (var30 > clipY + clipHeight) {
                                    var30 = clipY + clipHeight;
                                }

                                if (!DeviceConfig.skipModuleSetClip) {
                                    g.setClip(var27, var28, var29 - var27, var30 - var28);
                                }

                                if (!DeviceConfig.disableModuleImageVariants
                                    && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                                    if (DeviceConfig.useByteModuleSourceXY) {
                                        if (this.shouldDrawImage(
                                            this.moduleImageVariants[this.currentPalette][0][0],
                                            var2,
                                            var3,
                                            moduleWidth2,
                                            moduleHeight2,
                                            0,
                                            this.moduleSourceXByte[var1] & 255,
                                            this.moduleSourceYByte[var1] & 255
                                        )) {
                                            g.drawImage(
                                                this.moduleImageVariants[this.currentPalette][0][0],
                                                var2 - (this.moduleSourceXByte[var1] & 255),
                                                var3 - (this.moduleSourceYByte[var1] & 255),
                                                0
                                            );
                                        }
                                    } else if (DeviceConfig.useShortModuleHotspots
                                        && this.shouldDrawImage(
                                            this.moduleImageVariants[this.currentPalette][0][0],
                                            var2,
                                            var3,
                                            moduleWidth2,
                                            moduleHeight2,
                                            0,
                                            this.moduleSourceX[var1],
                                            this.moduleSourceY[var1]
                                        )) {
                                        g.drawImage(
                                            this.moduleImageVariants[this.currentPalette][0][0],
                                            var2 - this.moduleSourceX[var1],
                                            var3 - this.moduleSourceY[var1],
                                            0
                                        );
                                    }
                                } else if (!DeviceConfig.skipModuleSetClip) {
                                    if (DeviceConfig.useByteModuleSourceXY) {
                                        if (this.shouldDrawImage(
                                            this.moduleImages[this.currentPalette][0],
                                            var2,
                                            var3,
                                            moduleWidth2,
                                            moduleHeight2,
                                            0,
                                            this.moduleSourceXByte[var1] & 255,
                                            this.moduleSourceYByte[var1] & 255
                                        )) {
                                            g.drawImage(
                                                this.moduleImages[this.currentPalette][0],
                                                var2 - (this.moduleSourceXByte[var1] & 255),
                                                var3 - (this.moduleSourceYByte[var1] & 255),
                                                0
                                            );
                                        }
                                    } else if (DeviceConfig.useShortModuleHotspots
                                        && this.shouldDrawImage(
                                            this.moduleImages[this.currentPalette][0],
                                            var2,
                                            var3,
                                            moduleWidth2,
                                            moduleHeight2,
                                            0,
                                            this.moduleSourceX[var1],
                                            this.moduleSourceY[var1]
                                        )) {
                                        g.drawImage(
                                            this.moduleImages[this.currentPalette][0], var2 - this.moduleSourceX[var1], var3 - this.moduleSourceY[var1], 0
                                        );
                                    }
                                } else if (DeviceConfig.useByteModuleSourceXY) {
                                    if (this.shouldDrawImage(
                                        this.moduleImages[this.currentPalette][0],
                                        var2,
                                        var3,
                                        moduleWidth2,
                                        moduleHeight2,
                                        0,
                                        this.moduleSourceXByte[var1] & 255,
                                        this.moduleSourceYByte[var1] & 255
                                    )) {
                                        if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                            Image image = Image.createImage(
                                                this.moduleImages[this.currentPalette][0],
                                                this.moduleSourceXByte[var1] & 255,
                                                this.moduleSourceYByte[var1] & 255,
                                                moduleWidth2,
                                                moduleHeight2,
                                                0
                                            );
                                            g.drawImage(image, var2, var3, 0);
                                        } else {
                                            g.drawRegion(
                                                this.moduleImages[this.currentPalette][0],
                                                this.moduleSourceXByte[var1] & 255,
                                                this.moduleSourceYByte[var1] & 255,
                                                moduleWidth2,
                                                moduleHeight2,
                                                0,
                                                var2,
                                                var3,
                                                0
                                            );
                                        }
                                    }
                                } else if (DeviceConfig.useShortModuleHotspots
                                    && this.shouldDrawImage(
                                        this.moduleImages[this.currentPalette][0],
                                        var2,
                                        var3,
                                        moduleWidth2,
                                        moduleHeight2,
                                        0,
                                        this.moduleSourceX[var1],
                                        this.moduleSourceY[var1]
                                    )) {
                                    if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                        Image image2 = Image.createImage(
                                            this.moduleImages[this.currentPalette][0], this.moduleSourceX[var1], this.moduleSourceY[var1], moduleWidth2, moduleHeight2, 0
                                        );
                                        g.drawImage(image2, var2, var3, 0);
                                    } else {
                                        g.drawRegion(
                                            this.moduleImages[this.currentPalette][0],
                                            this.moduleSourceX[var1],
                                            this.moduleSourceY[var1],
                                            moduleWidth2,
                                            moduleHeight2,
                                            0,
                                            var2,
                                            var3,
                                            0
                                        );
                                    }
                                }

                                if (!DeviceConfig.skipModuleSetClip) {
                                    g.setClip(clipX, clipY, clipWidth, clipHeight);
                                }

                                return;
                            }

                            return;
                        }

                        if (!DeviceConfig.disableModuleImageVariants
                            && (DeviceConfig.usePrerenderedRotationVariants || DeviceConfig.usePrerenderedFlipVariants)) {
                            int var33;
                            if (DeviceConfig.usePrecomputedPngChecksums && DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 33554432) != 0) {
                                var33 = 0;
                            } else {
                                var33 = var4;
                            }

                            Image image3 = null;
                            if (var33 < this.moduleImageVariants[this.currentPalette][var1].length) {
                                image3 = this.moduleImageVariants[this.currentPalette][var1][var33];
                            }

                            if (image3 == null) {
                                image3 = this.buildModuleImage(this.currentPalette, false, var1, moduleWidth2, moduleHeight2, var33);
                            }

                            if (this.shouldDrawImage(image3, var2, var3, moduleWidth2, moduleHeight2, 0, 0, 0)) {
                                g.drawImage(image3, var2, var3, 0);
                            }

                            return;
                        }

                        if (DeviceConfig.usePrecomputedPngChecksums && DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 33554432) != 0) {
                            Image image4;
                            if ((image4 = this.moduleImages[this.currentPalette][var1]) == null) {
                                image4 = this.buildModuleImage(this.currentPalette, false, var1, moduleWidth2, moduleHeight2, 0);
                            }

                            if (this.shouldDrawImage(image4, var2, var3, moduleWidth2, moduleHeight2, 0, 0, 0)) {
                                g.drawImage(image4, var2, var3, 0);
                            }

                            return;
                        }

                        if (DeviceConfig.disableModuleImageVariants) {
                            if (this.shouldDrawImage(
                                this.moduleImages[this.currentPalette][var1], var2, var3, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], 0, 0
                            )) {
                                if (FLAGS_TO_MIDP_TRANSFORM[var4 & 7] == 0) {
                                    g.drawImage(this.moduleImages[this.currentPalette][var1], var2, var3, 0);
                                    return;
                                }

                                if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                    Image image5 = Image.createImage(
                                        this.moduleImages[this.currentPalette][var1], 0, 0, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7]
                                    );
                                    g.drawImage(image5, var2, var3, 0);
                                    return;
                                }

                                g.drawRegion(
                                    this.moduleImages[this.currentPalette][var1], 0, 0, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0
                                );
                                return;
                            }
                        } else if (this.shouldDrawImage(this.moduleImages[this.currentPalette][var1], var2, var3, moduleWidth2, moduleHeight2, 0, 0, 0)) {
                            g.drawImage(this.moduleImages[this.currentPalette][var1], var2, var3, 0);
                            return;
                        }
                    } else {
                        if (moduleWidth2 <= 0 || moduleHeight2 <= 0) {
                            return;
                        }

                        if (!DeviceConfig.disableModuleClipCulling && GameEngine.hasDrawTarget(g)) {
                            int clipX2 = GameEngine.getClipX(g);
                            int clipY2 = GameEngine.getClipY(g);
                            int clipWidth2 = GameEngine.getClipWidth(g);
                            int clipHeight2 = GameEngine.getClipHeight(g);
                            if (DeviceConfig.hasScaleAlphaEffect && GameEngine.isImageEffectEnabled(11)) {
                                int var41 = GameEngine.effectParams[11][1];
                                int var42 = moduleWidth2 * var41 / 100;
                                int var43 = moduleHeight2 * var41 / 100;
                                if (var2 + var42 < clipX2 || var3 + var43 < clipY2 || var2 >= clipX2 + clipWidth2 || var3 >= clipY2 + clipHeight2) {
                                    return;
                                }
                            } else if (var2 + moduleWidth2 < clipX2 || var3 + moduleHeight2 < clipY2 || var2 >= clipX2 + clipWidth2 || var3 >= clipY2 + clipHeight2) {
                                return;
                            }
                        }

                        if (DeviceConfig.maybeSupportsScaledRendering && isScaledRendering) {
                            var2 = scaleX(var2);
                            var3 = scaleY(var3);
                        }

                        int[] ints = null;
                        Image image6 = null;
                        Object obj = null;
                        if (DeviceConfig.hasPaletteVariantImages && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0)) {
                            if ((var4 & 4) != 0) {
                                int var47 = moduleWidth2;
                                moduleWidth2 = moduleHeight2;
                                moduleHeight2 = var47;
                            }

                            if (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 536870912) != 0) {
                                if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
                                    if (this.moduleRgbArrays == null || this.moduleRgbArrays[this.currentPalette] == null) {
                                        this.buildModuleImages(this.currentPalette, 0, 0, 0);
                                    }

                                    if (this.shouldDrawImage(this.moduleRgbArrays[this.currentPalette][0], var2, var3, moduleWidth2, moduleHeight2, 0, 0, 0)) {
                                        GameEngine.drawRgb(
                                            g,
                                            this.moduleRgbArrays[this.currentPalette][0],
                                            0,
                                            moduleWidth2,
                                            var2,
                                            var3,
                                            moduleWidth2,
                                            moduleHeight2,
                                            this.hasTransparentColors,
                                            this.hasTranslucentColors,
                                            0
                                        );
                                    }
                                } else {
                                    if (this.moduleImages == null || this.moduleImages[this.currentPalette] == null) {
                                        this.buildModuleImages(this.currentPalette, 0, 0, 0);
                                    }

                                    int var48 = 0;
                                    int var49 = 0;
                                    if (!DeviceConfig.useShortModuleHotspots || DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 32) == 0) {
                                        if (DeviceConfig.useByteModuleSourceXY && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 2) != 0)) {
                                            var48 = this.moduleSourceXByte[var1] & 255;
                                            var49 = this.moduleSourceYByte[var1] & 255;
                                        }
                                    } else {
                                        var48 = this.moduleSourceX[var1];
                                        var49 = this.moduleSourceY[var1];
                                    }

                                    if (DeviceConfig.usePreFlippedAtlasImages) {
                                        int var50;
                                        if ((var50 = FLAGS_TO_MIDP_TRANSFORM[var4 & 7]) > 2) {
                                            var50 = 0;
                                        }

                                        image6 = this.moduleImages[this.currentPalette][var50];
                                        if (FLAGS_TO_MIDP_TRANSFORM[var4 & 7] == 2) {
                                            var48 = image6.getWidth() - (var48 + moduleWidth2);
                                        } else if (FLAGS_TO_MIDP_TRANSFORM[var4 & 7] == 1) {
                                            var49 = image6.getHeight() - (var49 + moduleHeight2);
                                        }
                                    } else {
                                        image6 = this.moduleImages[this.currentPalette][0];
                                    }

                                    if (DeviceConfig.clipAtlasModulesManually) {
                                        int clipX3 = g.getClipX();
                                        int clipY3 = g.getClipY();
                                        int clipWidth3 = g.getClipWidth();
                                        int clipHeight3 = g.getClipHeight();
                                        int var55 = var2;
                                        int var56 = var3;
                                        int var57 = var2 + moduleWidth2;
                                        int var58 = var3 + moduleHeight2;
                                        if (var2 < clipX3) {
                                            var55 = clipX3;
                                        }

                                        if (var3 < clipY3) {
                                            var56 = clipY3;
                                        }

                                        if (var57 > clipX3 + clipWidth3) {
                                            var57 = clipX3 + clipWidth3;
                                        }

                                        if (var58 > clipY3 + clipHeight3) {
                                            var58 = clipY3 + clipHeight3;
                                        }

                                        g.setClip(var55, var56, var57 - var55, var58 - var56);
                                        if (this.shouldDrawImage(image6, var2, var3, moduleWidth2, moduleHeight2, 0, var48, var49)) {
                                            g.drawImage(image6, var2 - var48, var3 - var49, 0);
                                        }

                                        g.setClip(clipX3, clipY3, clipWidth3, clipHeight3);
                                    } else if (this.shouldDrawImage(image6, var2, var3, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var48, var49)) {
                                        if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                            Image image7 = Image.createImage(image6, var48, var49, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7]);
                                            g.drawImage(image7, var2, var3, 0);
                                        } else {
                                            g.drawRegion(image6, var48, var49, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0);
                                        }
                                    }
                                }
                            }
                        }

                        if (DeviceConfig.keepBaseImagePerPalette) {
                            if (this.k_aimage_a != null && this.k_aimage_a[this.currentPalette] != null) {
                                image6 = this.k_aimage_a[this.currentPalette];
                            }

                            if (image6 != null) {
                                int var60 = 0;
                                int var61 = 0;
                                if (DeviceConfig.useByteModuleSourceXY) {
                                    var60 = this.moduleSourceXByte[var1] & 255;
                                    var61 = this.moduleSourceYByte[var1] & 255;
                                } else if (DeviceConfig.useShortModuleHotspots) {
                                    var60 = this.moduleSourceX[var1];
                                    var61 = this.moduleSourceY[var1];
                                }

                                if (this.shouldDrawImage(image6, var2, var3, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var60, var61)) {
                                    if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                        Image image8 = Image.createImage(image6, var60, var61, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7]);
                                        g.drawImage(image8, var2, var3, 0);
                                    } else {
                                        g.drawRegion(image6, var60, var61, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0);
                                    }
                                }
                            }
                        }

                        if (DeviceConfig.hasPaletteSprites && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 16777224) != 0)) {
                            if (DeviceConfig.useShortPixelBuffer) {
                                return;
                            }

                            if (this.moduleImages != null && this.moduleImages[this.currentPalette] != null) {
                                image6 = this.moduleImages[this.currentPalette][var1];
                            }

                            if (this.moduleRgbArrays != null && this.moduleRgbArrays[this.currentPalette] != null) {
                                ints = this.moduleRgbArrays[this.currentPalette][var1];
                            }

                            if (DeviceConfig.cacheLastDecodedModule
                                && ints == null
                                && image6 == null
                                && isOverdrawGuardActive()
                                && var1 == (maybeDecodedModuleCacheKey & 65535)
                                && this.currentPalette == (maybeDecodedModuleCacheKey & 268369920) >> 16) {
                                ints = getSharedDecodeBuffer(null);
                            }

                            boolean hasTransparentColors2 = this.hasTransparentColors;
                            if (!DeviceConfig.alwaysUseRgbSprites && (!DeviceConfig.hasPerSpriteRgbMode || (this.renderFlags & 1) == 0)) {
                                if (image6 == null) {
                                    int[] ints2 = ints;
                                    if (ints == null) {
                                        ints2 = this.decodeModuleToArgb(var1);
                                    }

                                    if (ints2 == null) {
                                        return;
                                    }

                                    if (isOverdrawGuardActive()) {
                                        maybeDecodedModuleCacheKey = this.currentPalette << 16 | var1;
                                    }

                                    if (DeviceConfig.maybeUseRgbFrameDrawPath || GameEngine.hasPixelEffects && (GameEngine.enabledEffectMask & 3552) != 0) {
                                        if (GameEngine.hasPixelEffects && (GameEngine.enabledEffectMask & 3552) != 0) {
                                            if ((
                                                    ints2 = GameEngine.applyImageEffects(
                                                        g, ints2, var2, var3, var7, var8, var4, hasTransparentColors2, this.hasTranslucentColors
                                                    )
                                                )
                                                == null) {
                                                return;
                                            }

                                            hasTransparentColors2 = GameEngine.resultHasAlpha;
                                            moduleWidth2 = GameEngine.resultWidth;
                                            moduleHeight2 = GameEngine.resultHeight;
                                            var4 = 0;
                                            var7 = moduleWidth2;
                                            var8 = moduleHeight2;
                                            if (DeviceConfig.drawRgbModulesViaCreateRgbImage) {
                                                Image image9 = GameEngine.createRgbImage(ints2, moduleWidth2, moduleHeight2, hasTransparentColors2);
                                                g.drawImage(image9, var2, var3, 0);
                                                return;
                                            }
                                        }

                                        if (DeviceConfig.maybeUseLazyFrameImageCache && this.k_i_l >= 0) {
                                            if (this.moduleImages == null) {
                                                this.moduleImages = new Image[this.paletteCount][];

                                                for (int var66 = 0; var66 < this.paletteCount; var66++) {
                                                    this.moduleImages[var66] = new Image[this.moduleCount];
                                                }
                                            }

                                            if ((var4 & 4) != 0) {
                                                image6 = GameEngine.createRgbImage(ints2, moduleHeight2, moduleWidth2, this.hasTransparentColors);
                                            } else {
                                                image6 = GameEngine.createRgbImage(ints2, moduleWidth2, moduleHeight2, this.hasTransparentColors);
                                            }

                                            this.cacheModuleImageLazily(var1, image6);
                                            if (this.shouldDrawImage(image6, var2, var3, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], 0, 0)) {
                                                if (FLAGS_TO_MIDP_TRANSFORM[var4 & 7] == 0) {
                                                    g.drawImage(image6, var2, var3, 0);
                                                    return;
                                                }

                                                if ((var4 & 4) != 0) {
                                                    g.drawRegion(image6, 0, 0, moduleHeight2, moduleWidth2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0);
                                                    return;
                                                }

                                                g.drawRegion(image6, 0, 0, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0);
                                            }

                                            return;
                                        }

                                        GameEngine.drawRgb(g, ints2, 0, var7, var2, var3, var7, var8, hasTransparentColors2, hasTransparentColors2, var4);
                                        return;
                                    }

                                    if (DeviceConfig.hasSoftwareFrameBuffer && softwareFrameBuffer != null) {
                                        GameEngine.drawRgb(g, ints2, 0, var7, var2, var3, var7, var8, hasTransparentColors2, hasTransparentColors2, var4);
                                        return;
                                    }

                                    if ((var4 & 4) != 0) {
                                        image6 = GameEngine.createRgbImage(ints2, moduleHeight2, moduleWidth2, this.hasTransparentColors);
                                    } else {
                                        image6 = GameEngine.createRgbImage(ints2, moduleWidth2, moduleHeight2, this.hasTransparentColors);
                                    }
                                }

                                if (GameEngine.hasPixelEffects && (GameEngine.enabledEffectMask & 3552) != 0) {
                                    int[] ints3;
                                    if ((
                                            ints3 = GameEngine.applyImageEffectsToImage(
                                                g, image6, var2, var3, var7, var8, var4, hasTransparentColors2, this.hasTranslucentColors
                                            )
                                        )
                                        == null) {
                                        return;
                                    }

                                    hasTransparentColors2 = GameEngine.resultHasAlpha;
                                    moduleWidth2 = GameEngine.resultWidth;
                                    moduleHeight2 = GameEngine.resultHeight;
                                    var7 = moduleWidth2;
                                    var8 = moduleHeight2;
                                    if (!DeviceConfig.drawRgbModulesViaCreateRgbImage) {
                                        boolean var68 = hasTransparentColors2;
                                        int var69 = var8;
                                        int var70 = var7;
                                        int var71 = var3;
                                        int var72 = var2;
                                        int var73 = var7;
                                        int[] ints4 = ints3;
                                        GameEngine.drawRgb(g, ints4, 0, var73, var72, var71, var70, var69, var68, true, 0);
                                        return;
                                    }

                                    Image image10 = GameEngine.createRgbImage(ints3, moduleWidth2, moduleHeight2, hasTransparentColors2);
                                    g.drawImage(image10, var2, var3, 0);
                                } else {
                                    moduleWidth2 = image6.getWidth();
                                    moduleHeight2 = image6.getHeight();
                                    if (DeviceConfig.hasSoftwareFrameBuffer && softwareFrameBuffer != null) {
                                        int[] sharedDecodeBuffer2 = getSharedDecodeBuffer(null);
                                        GameEngine.getRgb(image6, sharedDecodeBuffer2, 0, moduleWidth2, 0, 0, moduleWidth2, moduleHeight2);
                                        GameEngine.drawRgb(g, sharedDecodeBuffer2, 0, moduleWidth2, var2, var3, moduleWidth2, moduleHeight2, hasTransparentColors2, hasTransparentColors2, var4);
                                        return;
                                    }

                                    this.cacheModuleImageLazily(var1, image6);
                                    if (this.shouldDrawImage(image6, var2, var3, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], 0, 0)) {
                                        if (FLAGS_TO_MIDP_TRANSFORM[var4 & 7] == 0) {
                                            g.drawImage(image6, var2, var3, 0);
                                            return;
                                        }

                                        if (DeviceConfig.emulateDrawRegionViaCreateImage) {
                                            Image image11 = Image.createImage(image6, 0, 0, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7]);
                                            g.drawImage(image11, var2, var3, 0);
                                            return;
                                        }

                                        g.drawRegion(image6, 0, 0, moduleWidth2, moduleHeight2, FLAGS_TO_MIDP_TRANSFORM[var4 & 7], var2, var3, 0);
                                    }
                                }
                            } else {
                                if (ints == null) {
                                    ints = this.decodeModuleToArgb(var1);
                                    if (isOverdrawGuardActive()) {
                                        maybeDecodedModuleCacheKey = this.currentPalette << 16 | var1;
                                    }
                                }

                                if (GameEngine.hasPixelEffects && (GameEngine.enabledEffectMask & 3552) != 0) {
                                    if ((ints = GameEngine.applyImageEffects(g, ints, var2, var3, var7, var8, var4, hasTransparentColors2, this.hasTranslucentColors))
                                        == null) {
                                        return;
                                    }

                                    hasTransparentColors2 = GameEngine.resultHasAlpha;
                                    moduleWidth2 = GameEngine.resultWidth;
                                    moduleHeight2 = GameEngine.resultHeight;
                                    var4 = 0;
                                    var7 = moduleWidth2;
                                    var8 = moduleHeight2;
                                    if (DeviceConfig.drawRgbModulesViaCreateRgbImage) {
                                        Image image12 = GameEngine.createRgbImage(ints, moduleWidth2, moduleHeight2, hasTransparentColors2);
                                        g.drawImage(image12, var2, var3, 0);
                                        return;
                                    }
                                }

                                if (this.shouldDrawImage(ints, var2, var3, moduleWidth2, moduleHeight2, var4, 0, 0)) {
                                    GameEngine.drawRgb(g, ints, 0, var7, var2, var3, var7, var8, hasTransparentColors2, hasTransparentColors2, var4);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void initCrcTable() {
        if (DeviceConfig.buildPngFromModuleStreams) {
            pngBuildBuffer = new byte[DeviceConfig.pngBuildBufferSize];

            for (int var0 = 0; var0 < 256; var0++) {
                int var1 = var0;

                for (int var2 = 8; var2 > 0; var2--) {
                    if ((var1 & 1) == 1) {
                        var1 = var1 >>> 1 ^ -306674912;
                    } else {
                        var1 >>>= 1;
                    }
                }

                crcTable[var0] = var1;
            }
        }
    }

    private static void pngWriteBytes(byte[] bytes) {
        if (DeviceConfig.buildPngFromModuleStreams) {
            System.arraycopy(bytes, 0, pngBuildBuffer, pngWritePosition, bytes.length);
            pngWritePosition += bytes.length;
        }
    }

    private static void pngWriteInt(int var0) {
        if (DeviceConfig.buildPngFromModuleStreams) {
            pngBuildBuffer[pngWritePosition++] = (byte)(var0 >> 24 & 0xFF);
            pngBuildBuffer[pngWritePosition++] = (byte)(var0 >> 16 & 0xFF);
            pngBuildBuffer[pngWritePosition++] = (byte)(var0 >> 8 & 0xFF);
            pngBuildBuffer[pngWritePosition++] = (byte)(var0 & 0xFF);
        }
    }

    private static void pngBeginChunk(byte[] bytes, int var1) {
        if (DeviceConfig.buildPngFromModuleStreams) {
            pngWriteInt(var1);
            pngChunkStart = pngWritePosition;
            pngWriteBytes(bytes);
        }
    }

    private void pngEndChunk() {
        if (DeviceConfig.buildPngFromModuleStreams) {
            if (DeviceConfig.usePrecomputedPngChecksums) {
                if (DeviceConfig.usePerSpriteFeatureFlags && (this.featureFlags & 33554432) == 0) {
                    pngWriteInt(crc32(pngBuildBuffer, pngChunkStart, pngWritePosition - pngChunkStart, 0));
                } else {
                    switch (pngChunkIndex) {
                        case 0:
                            pngWriteInt(this.k_ai_m[pngCurrentModule]);
                            break;
                        case 1:
                            pngWriteInt(this.k_ai_k[this.pngCurrentPalette]);
                            break;
                        case 2:
                            pngWriteInt(this.k_ai_l[this.pngCurrentPalette]);
                            break;
                        case 3:
                            pngWriteInt(this.k_ai_o[pngCurrentModule]);
                    }
                }

                pngChunkIndex++;
                return;
            }

            pngWriteInt(crc32(pngBuildBuffer, pngChunkStart, pngWritePosition - pngChunkStart, 0));
        }
    }

    private Image buildModuleImage(int var0, boolean var1, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.buildPngFromModuleStreams) {
            pngCurrentModule = var2;
            return this.buildPngImage(var0, var1, this.km_b_415(var2), var3, var4, var5);
        } else {
            return null;
        }
    }

    private Image buildPngImage(int var0, boolean var1, byte[] bytes, int var3, int var4, int var5) {
        if (DeviceConfig.buildPngFromModuleStreams) {
            long var6 = 0L;
            if (DeviceConfig.usePrecomputedPngChecksums) {
                this.pngCurrentPalette = var0;
                pngChunkIndex = 0;
            }

            if (var3 != 0 && var4 != 0) {
                if (DeviceConfig.usePrerenderedRotationVariants && (var5 & 4) != 0) {
                    int var7 = var3;
                    var3 = var4;
                    var4 = var7;
                }

                pngWritePosition = 0;
                pngWriteBytes(PNG_SIGNATURE);
                pngBeginChunk(PNG_TAG_IHDR, 13);
                pngWriteInt(var3);
                pngWriteInt(var4);
                pngWriteBytes(PNG_IHDR_TAIL);
                this.pngEndChunk();
                if (var1) {
                    if (DeviceConfig.useShortPixelBuffer) {
                        pngWritePosition = pngWritePosition + 12 + this.palettesArgb4444[var0].length * 3;
                        if (this.hasTransparentColors) {
                            pngWritePosition = pngWritePosition + 12 + this.palettesArgb4444[var0].length;
                        }
                    } else {
                        pngWritePosition = pngWritePosition + 12 + this.palettes[var0].length * 3;
                        if (this.hasTransparentColors) {
                            pngWritePosition = pngWritePosition + 12 + this.palettes[var0].length;
                        }
                    }

                    if (DeviceConfig.usePrecomputedPngChecksums) {
                        pngChunkIndex++;
                        pngChunkIndex++;
                    }
                } else {
                    int var8;
                    if (DeviceConfig.useShortPixelBuffer) {
                        var8 = this.palettesArgb4444[var0].length;
                    } else {
                        var8 = this.palettes[var0].length;
                    }

                    pngBeginChunk(PNG_TAG_PLTE, var8 * 3);

                    for (int var9 = 0; var9 < var8; var9++) {
                        int var10;
                        if (DeviceConfig.useShortPixelBuffer) {
                            var10 = this.palettesArgb4444[var0][var9];
                        } else {
                            var10 = this.palettes[var0][var9];
                        }

                        pngBuildBuffer[pngWritePosition++] = (byte)((var10 & 0xFF0000) >>> 16);
                        pngBuildBuffer[pngWritePosition++] = (byte)((var10 & 0xFF00) >>> 8);
                        pngBuildBuffer[pngWritePosition++] = (byte)(var10 & 0xFF);
                    }

                    this.pngEndChunk();
                    if (this.hasTransparentColors) {
                        pngBeginChunk(PNG_TAG_TRNS, var8);

                        for (int var11 = 0; var11 < var8; var11++) {
                            if (DeviceConfig.useShortPixelBuffer) {
                                pngBuildBuffer[pngWritePosition++] = (byte)((this.palettesArgb4444[var0][var11] & 0xFF000000) >>> 24);
                            } else {
                                pngBuildBuffer[pngWritePosition++] = (byte)((this.palettes[var0][var11] & 0xFF000000) >>> 24);
                            }
                        }

                        this.pngEndChunk();
                    }
                }

                int var12 = var3 * var4 + var4;
                pngBeginChunk(PNG_TAG_IDAT, var12 + 11);
                System.arraycopy(ZLIB_STORED_HEADER, 0, pngBuildBuffer, pngWritePosition, 3);
                pngWritePosition += 3;
                pngBuildBuffer[pngWritePosition++] = (byte)(var12 & 0xFF);
                pngBuildBuffer[pngWritePosition++] = (byte)((var12 & 0xFF00) >> 8);
                pngBuildBuffer[pngWritePosition++] = (byte)(~var12 & 0xFF);
                pngBuildBuffer[pngWritePosition++] = (byte)((~var12 & 0xFF00) >> 8);
                int pngWritePosition2 = pngWritePosition;
                switch (var5 & 7) {
                    case 0:
                        for (int var14 = 0; var14 < var4; var14++) {
                            pngBuildBuffer[pngWritePosition++] = 0;
                            System.arraycopy(bytes, var14 * var3, pngBuildBuffer, pngWritePosition, var3);
                            pngWritePosition += var3;
                        }
                        break;
                    case 1:
                        if (DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var15 = 0; var15 < var4; var15++) {
                                int var16 = (var15 + 1) * var3;
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var17 = 0; var17 < var3; var17++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[--var16];
                                }
                            }
                        }
                        break;
                    case 2:
                        if (DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var18 = 0; var18 < var4; var18++) {
                                pngBuildBuffer[pngWritePosition++] = 0;
                                System.arraycopy(bytes, (var4 - var18 - 1) * var3, pngBuildBuffer, pngWritePosition, var3);
                                pngWritePosition += var3;
                            }
                        }
                        break;
                    case 3:
                        if (DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var19 = 0; var19 < var4; var19++) {
                                int var20 = (var4 - var19) * var3;
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var21 = 0; var21 < var3; var21++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[--var20];
                                }
                            }
                        }
                        break;
                    case 4:
                        if (DeviceConfig.usePrerenderedRotationVariants) {
                            for (int var22 = 0; var22 < var4; var22++) {
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var23 = 0; var23 < var3; var23++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[(var3 - 1 - var23) * var4 + var22];
                                }
                            }
                        }
                        break;
                    case 5:
                        if (DeviceConfig.usePrerenderedRotationVariants && DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var24 = 0; var24 < var4; var24++) {
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var25 = 0; var25 < var3; var25++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[(var3 - 1 - var25) * var4 + (var4 - 1 - var24)];
                                }
                            }
                        }
                        break;
                    case 6:
                        if (DeviceConfig.usePrerenderedRotationVariants && DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var26 = 0; var26 < var4; var26++) {
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var27 = 0; var27 < var3; var27++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[var27 * var4 + var26];
                                }
                            }
                        }
                        break;
                    case 7:
                        if (DeviceConfig.usePrerenderedRotationVariants && DeviceConfig.usePrerenderedFlipVariants) {
                            for (int var28 = 0; var28 < var4; var28++) {
                                pngBuildBuffer[pngWritePosition++] = 0;

                                for (int var29 = 0; var29 < var3; var29++) {
                                    pngBuildBuffer[pngWritePosition++] = bytes[var29 * var4 + (var4 - 1 - var28)];
                                }
                            }
                        }
                }

                if (DeviceConfig.usePrecomputedPngChecksums && (!DeviceConfig.usePerSpriteFeatureFlags || (this.featureFlags & 33554432) != 0)) {
                    pngWriteInt(this.k_ai_n[pngCurrentModule]);
                } else {
                    pngWriteInt((int)adler32(1L, pngBuildBuffer, pngWritePosition2, var12));
                }

                this.pngEndChunk();
                pngWriteBytes(PNG_IEND_CHUNK);
                return GameEngine.createImage(pngBuildBuffer, 0, pngWritePosition);
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static int crc32(byte[] bytes, int var1, int var2, int var3) {
        if (!DeviceConfig.buildPngFromModuleStreams) {
            return 0;
        }

        var3 = ~var3;

        while (var2-- != 0) {
            var3 = crcTable[(var3 ^ bytes[var1++]) & 0xFF] ^ var3 >>> 8;
        }

        return ~var3;
    }

    private static long adler32(long var0, byte[] bytes, int var2, int var3) {
        if (!DeviceConfig.buildPngFromModuleStreams) {
            return 0L;
        }

        long var4 = var0 & 65535L;

        long var5;
        for (var5 = var0 >> 16 & 65535L; var3 > 0; var5 %= 65521L) {
            int var6 = var3 < 5552 ? var3 : 5552;
            var3 -= var6;

            while (var6-- > 0) {
                var4 += bytes[var2++] & 0xFF;
                var5 += var4;
            }

            var4 %= 65521L;
        }

        return var5 << 16 | var4;
    }

    private int[] scaleModulePixels(int var0) {
        if (DeviceConfig.maybeSupportsScaledRendering) {
            int[] ints = this.decodeModuleToArgb(var0);
            int moduleWidth2 = this.getModuleWidth(var0);
            int moduleHeight2 = this.getModuleHeight(var0);
            if (DeviceConfig.allocateTransformBuffersPerCall) {
                int[] ints2 = new int[scaleX(moduleWidth2) * scaleY(moduleHeight2)];
                scalePixels(ints, ints2, moduleWidth2, moduleHeight2, scaleX(moduleWidth2), scaleY(moduleHeight2));
                return ints2;
            } else {
                scalePixels(ints, secondaryDecodeBuffer, moduleWidth2, moduleHeight2, scaleX(moduleWidth2), scaleY(moduleHeight2));
                return secondaryDecodeBuffer;
            }
        } else {
            return null;
        }
    }

    public static final int scaleX(int var0) {
        if (DeviceConfig.maybeSupportsScaledRendering) {
            return k_z_b ? var0 << k_i_f : var0 * k_i_j / k_i_h;
        } else {
            return var0;
        }
    }

    public static final int scaleY(int var0) {
        if (DeviceConfig.maybeSupportsScaledRendering) {
            return k_z_b ? var0 << k_i_g : var0 * k_i_k / k_i_i;
        } else {
            return var0;
        }
    }

    private static void scalePixels(int[] ints, int[] ints2, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.maybeSupportsScaledRendering) {
            int var6 = 0;
            if (k_z_b) {
                for (int var7 = var5 - 1; var7 >= 0; var7--) {
                    int var8 = (var7 >> k_i_g) * var2;
                    var6 = (var7 + 1) * var4 - 1;

                    for (int var9 = var4 - 1; var9 >= 0; var9--) {
                        ints2[var6--] = ints[var8 + (var9 >> k_i_f)];
                    }
                }

                return;
            }

            for (int var10 = var5 - 1; var10 >= 0; var10--) {
                int var11 = var10 * var3 / var5 * var2;
                var6 = (var10 + 1) * var4 - 1;

                for (int var12 = var4 - 1; var12 >= 0; var12--) {
                    ints2[var6--] = ints[var11 + var12 * var2 / var4];
                }
            }
        }
    }

    public static void drawScaledScreen(Graphics g, Image image) {
        if (DeviceConfig.hasOffscreenBuffer && DeviceConfig.useCustomOffscreenBlit) {
            if (k_i_j == 0 && k_i_k == 0) {
                return;
            }

            if (image == null) {
                return;
            }

            GameEngine.getRgb(image, k_ai_b, 0, k_i_h, 0, 0, k_i_h, k_i_i);
            int var2 = 0;
            if (k_z_b) {
                if (k_i_f == 1 && k_i_g == 1) {
                    int var3 = 0;
                    int var4 = k_i_h * k_i_i;
                    int var5 = k_i_h << 1;
                    int var6 = 0;
                    int var7 = var5;
                    int var8 = 0;
                    int var9 = k_i_h;

                    while (var3 < var4) {
                        var8 = k_ai_b[var3++];
                        k_ai_c[var6++] = var8;
                        k_ai_c[var6++] = var8;
                        k_ai_c[var7++] = var8;
                        k_ai_c[var7++] = var8;
                        if (--var9 == 0) {
                            var6 += var5;
                            var7 += var5;
                            var9 = k_i_h;
                        }
                    }
                } else {
                    for (int var10 = k_i_k - 1; var10 >= 0; var10--) {
                        int var11 = (var10 >> k_i_g) * k_i_h;
                        var2 = (var10 + 1) * k_i_j - 1;

                        for (int var12 = k_i_j - 1; var12 >= 0; var12--) {
                            k_ai_c[var2--] = k_ai_b[var11 + (var12 >> k_i_f)];
                        }
                    }
                }
            } else {
                for (int var13 = k_i_k - 1; var13 >= 0; var13--) {
                    int var14 = var13 * k_i_i / k_i_k * k_i_h;
                    var2 = (var13 + 1) * k_i_j - 1;

                    for (int var15 = k_i_j - 1; var15 >= 0; var15--) {
                        k_ai_c[var2--] = k_ai_b[var14 + var15 * k_i_h / k_i_j];
                    }
                }
            }

            g.drawRGB(k_ai_c, 0, k_i_j, 0, 0, k_i_j, k_i_k, false);
        }
    }

    private void cacheModuleImageLazily(int var0, Object obj) {
        if (DeviceConfig.maybeUseLazyFrameImageCache && this.k_i_l >= 0) {
            if (DeviceConfig.useShortPixelBuffer) {
                if (this.moduleArgb4444Arrays[this.currentPalette][var0] != null) {
                    return;
                }
            } else if (this.moduleImages[this.currentPalette][var0] != null) {
                return;
            }

            int var2 = k_ai_d[this.k_i_l];
            short var3;
            int var4 = (var3 = k_aas_a[this.k_i_l][var2]) >> 10;
            int var5 = var3 & 1023;
            AnimatedSprite sprite;
            if (var3 >= 0 && (sprite = k_aaok_a[this.k_i_l][var2]) != null) {
                if (DeviceConfig.useShortPixelBuffer) {
                    sprite.moduleArgb4444Arrays[var4][var5] = null;
                } else {
                    sprite.moduleImages[var4][var5] = null;
                }
            }

            short var7 = (short)((var0 & 1023) + (this.currentPalette << 10));
            k_aas_a[this.k_i_l][var2] = var7;
            k_aaok_a[this.k_i_l][var2] = this;
            k_ai_d[this.k_i_l] = (k_ai_d[this.k_i_l] + 1) % k_ai_e[this.k_i_l];
            if (DeviceConfig.useShortPixelBuffer) {
                this.moduleArgb4444Arrays[this.currentPalette][var0] = (short[])obj;
                return;
            }

            this.moduleImages[this.currentPalette][var0] = (Image)obj;
        }
    }

    private void beginRecolorLoad(int var0) {
        if (DeviceConfig.supportsRecolorOnLoad && k_ai_v[0] == 1) {
            if (k_ai_v[7] == -1) {
                k_ai_v[8] = this.moduleCount - 1;
            } else {
                k_ai_v[8] = k_ai_v[7];
            }

            if (k_ai_v[1] == 0) {
                k_ai_v[9] = var0;
                return;
            }

            if (k_ai_v[9] < 0) {
                k_ai_v[9] = this.addPalette();
                return;
            }

            if (k_ai_v[9] >= this.paletteCount) {
                k_ai_v[9] = this.addPalette();
            }
        }
    }

    private void storeRecoloredModuleImage(int[] ints, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.supportsRecolorOnLoad && k_ai_v[0] == 1) {
            boolean var5 = var4 >= k_ai_v[6] && var4 <= k_ai_v[8];
            if (var3 == k_ai_v[9]) {
                if (var5) {
                    GameEngine.applyAlphaGradient(ints, var1, var2, k_ai_v[2], k_ai_v[3], k_ai_v[4], k_ai_v[5], 0);
                }

                this.storeModuleImage(ints, var1, var2, var3, var4);
                return;
            }

            this.storeModuleImage(ints, var1, var2, var3, var4);
            if (var5) {
                GameEngine.applyAlphaGradient(ints, var1, var2, k_ai_v[2], k_ai_v[3], k_ai_v[4], k_ai_v[5], 0);
                this.storeModuleImage(ints, var1, var2, k_ai_v[9], var4);
            }
        }
    }

    final void km_b_422(int var0, int var1, int var2) {
        int frameCount = this.getFrameCount();
        if (var2 == -1 || var2 >= frameCount) {
            var2 = frameCount - 1;
        }

        if (DeviceConfig.alwaysUseRgbSprites || DeviceConfig.hasPerSpriteRgbMode && (this.renderFlags & 1) != 0) {
            if (this.k_aaai_b == null) {
                this.k_aaai_b = new int[this.paletteCount][][];
            }

            if (this.k_aaai_b[var0] == null) {
                this.k_aaai_b[var0] = new int[frameCount][];
            }

            for (int var4 = var1; var4 <= var2; var4++) {
                int[][] ints = this.k_aaai_b[var0];
                int var6 = var0;
                int var7 = var4;
                ints[var4] = this.km_a_151(var7, var6, null);
            }
        } else {
            if (this.k_aaimage_b == null) {
                this.k_aaimage_b = new Image[this.paletteCount][];
            }

            if (this.k_aaimage_b[var0] == null) {
                this.k_aaimage_b[var0] = new Image[frameCount];
            }

            for (int var8 = var1; var8 <= var2; var8++) {
                this.k_aaimage_b[var0][var8] = this.km_b_418(var8, var0);
            }
        }
    }

    private Image km_b_418(int var0, int var1) {
        int frameWidth = this.getFrameWidth(var0);
        int frameHeight = this.getFrameHeight(var0);
        if (frameWidth != 0 && frameHeight != 0) {
            int var4 = var1;
            int var5 = var0;
            int[] ints;
            return (ints = this.km_a_151(var5, var4, null)) == null ? null : GameEngine.createRgbImage(ints, frameWidth, frameHeight, k_z_g);
        } else {
            return null;
        }
    }

    private int[] km_a_151(int var0, int var1, int[] ints) {
        boolean var3 = false;
        int frameWidth = this.getFrameWidth(var0);
        int frameHeight = this.getFrameHeight(var0);
        int var6 = frameWidth * frameHeight;
        if (frameWidth != 0 && frameHeight != 0) {
            if (ints == null || ints.length < var6) {
                ints = new int[var6];
            }

            int currentPalette2 = this.currentPalette;
            this.currentPalette = var1;
            if (DeviceConfig.k_z_ca) {
                int var8 = frameHeight;
                int var9 = frameWidth;
                km_a_293(ints, var9, var8, 2);
                Graphics graphics = GameEngine.graphics;
                int var11 = -this.getFrameBoundsY(var0);
                int var12 = -this.getFrameBoundsX(var0);
                int var13 = var0;
                Graphics g = graphics;
                this.drawFrame(g, var13, var12, var11, 0, 0, 0);
                km_a_293(null, 0, 0, 2);
                k_z_g = true;
            } else {
                int var15 = frameHeight;
                Image image;
                Graphics g2;
                (g2 = (image = Image.createImage(frameWidth, var15)).getGraphics()).setColor(-65281);
                g2.fillRect(0, 0, frameWidth, frameHeight);
                int var18 = -this.getFrameBoundsY(var0);
                int var19 = -this.getFrameBoundsX(var0);
                int var20 = var0;
                Graphics g3 = g2;
                this.drawFrame(g3, var20, var19, var18, 0, 0, 0);
                GameEngine.getRgb(image, ints, 0, frameWidth, 0, 0, frameWidth, frameHeight);
                int var22 = GameEngine.km_x_734(16711935);

                while (var6 > 0) {
                    if ((ints[--var6] & 16777215) == var22) {
                        ints[var6] = 16711935;
                        var3 = true;
                    }
                }

                k_z_g = var3;
            }

            this.currentPalette = currentPalette2;
            return ints;
        } else {
            return ints;
        }
    }

    private int[] getFrameRgbCache(int var0, int var1) {
        return this.k_aaai_b != null && this.k_aaai_b[var1] != null ? this.k_aaai_b[var1][var0] : null;
    }

    private Image getFrameImageCache(int var0, int var1) {
        return this.k_aaimage_b != null && this.k_aaimage_b[var1] != null ? this.k_aaimage_b[var1][var0] : null;
    }

    private boolean hasFrameCache(int var0, int var1) {
        return this.k_aaimage_b != null && this.k_aaimage_b[var1] != null && this.k_aaimage_b[var1][var0] != null
            || this.k_aaai_b != null && this.k_aaai_b[var1] != null && this.k_aaai_b[var1][var0] != null;
    }

    private int[] decodeModuleToArgb(int var0) {
        return DeviceConfig.useArgbIntPixelBuffer
                && this.hasModuleData(var0)
                && this.decodeModulePixels(
                    this.getModuleDataBuffer(var0), this.getModuleDataOffset(var0), this.getModuleWidth(var0), this.getModuleHeight(var0)
                )
            ? sharedDecodeBuffer
            : null;
    }

    private byte[] km_b_415(int var0) {
        return this.hasModuleData(var0)
                && this.decodeModulePixels(
                    this.getModuleDataBuffer(var0), this.getModuleDataOffset(var0), this.getModuleWidth(var0), this.getModuleHeight(var0)
                )
            ? sharedDecodeBufferIndexed
            : null;
    }

    private byte[] decodeModuleToIndexed(byte[] bytes, int var1, int var2, int var3) {
        return this.decodeModulePixels(bytes, var1, var2, var3) ? sharedDecodeBufferIndexed : null;
    }

    private boolean decodeModulePixels(byte[] bytes, int var1, int var2, int var3) {
        int var4 = 0;
        int var5 = var2 * var3;
        if (DeviceConfig.useArgbIntPixelBuffer) {
            if (sharedDecodeBuffer == null) {
                sharedDecodeBuffer = new int[DeviceConfig.spriteScratchBufferSize];
            }
        } else if (DeviceConfig.useShortPixelBuffer) {
            if (sharedDecodeBufferShort == null) {
                sharedDecodeBufferShort = new short[DeviceConfig.spriteScratchBufferSize];
            }
        } else if (sharedDecodeBufferIndexed == null) {
            sharedDecodeBufferIndexed = new byte[DeviceConfig.spriteScratchBufferSize];
        }

        short[] shorts = null;
        int[] ints = null;
        if (DeviceConfig.useShortPixelBuffer) {
            if (this.palettesArgb4444 == null) {
                return false;
            }

            if ((shorts = this.palettesArgb4444[this.currentPalette]) == null) {
                return false;
            }
        }

        if (DeviceConfig.useArgbIntPixelBuffer) {
            if (this.palettes == null) {
                return false;
            }

            if ((ints = this.palettes[this.currentPalette]) == null) {
                return false;
            }
        }

        int var8 = 0;
        short var9 = 0;
        byte var10 = 0;
        if (DeviceConfig.supportsPixelCodecIndexRun && this.pixelEncoding == 25840) {
            while (var4 < var5) {
                int var11 = bytes[var1++] & 255;
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    var8 = ints[var11 & this.runIndexMask];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    var9 = shorts[var11 & this.runIndexMask];
                } else {
                    var10 = (byte)(var11 & this.runIndexMask);
                }

                var11 >>= this.runLengthShift;

                while (var11-- >= 0) {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        sharedDecodeBuffer[var4++] = var8;
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        sharedDecodeBufferShort[var4++] = var9;
                    } else {
                        sharedDecodeBufferIndexed[var4++] = var10;
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRun && this.pixelEncoding == 10225) {
            while (var4 < var5) {
                int var12;
                if ((var12 = bytes[var1++] & 255) > 127) {
                    int var13 = bytes[var1++] & 255;
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var8 = ints[var13];
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        var9 = shorts[var13];
                    } else {
                        var10 = (byte)var13;
                    }

                    var12 -= 128;

                    while (var12-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = var8;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = var9;
                        } else {
                            sharedDecodeBufferIndexed[var4++] = var10;
                        }
                    }
                } else if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[var12];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[var12];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)var12;
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleLiteralRuns && this.pixelEncoding == 22258) {
            while (var4 < var5) {
                int var14;
                if ((var14 = bytes[var1++] & 255) > 127) {
                    var14 -= 128;

                    while (var14-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = ints[bytes[var1++] & 0xFF];
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = shorts[bytes[var1++] & 0xFF];
                        } else {
                            sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                        }
                    }
                } else {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var8 = ints[bytes[var1++] & 0xFF];
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        var9 = shorts[bytes[var1++] & 0xFF];
                    } else {
                        var10 = (byte)(bytes[var1++] & 0xFF);
                    }

                    while (var14-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = var8;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = var9;
                        } else {
                            sharedDecodeBufferIndexed[var4++] = var10;
                        }
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodec4Bpp && this.pixelEncoding == 5632) {
            int var15;
            var5 = (var15 = var5 + ((var5 & 1) == 0 ? 0 : 2)) >> 1;

            while (--var5 >= 0) {
                byte var16 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[var16 >> 4 & 15];
                    sharedDecodeBuffer[var4++] = ints[var16 & 15];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[var16 >> 4 & 15];
                    sharedDecodeBufferShort[var4++] = shorts[var16 & 15];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(var16 >> 4 & 15);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var16 & 15);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec2Bpp && this.pixelEncoding == 1024) {
            int var17;
            var5 = (var17 = var5 + ((var5 & 3) == 0 ? 0 : 4)) >> 2;

            while (--var5 >= 0) {
                byte var18 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[var18 >> 6 & 3];
                    sharedDecodeBuffer[var4++] = ints[var18 >> 4 & 3];
                    sharedDecodeBuffer[var4++] = ints[var18 >> 2 & 3];
                    sharedDecodeBuffer[var4++] = ints[var18 & 3];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[var18 >> 6 & 3];
                    sharedDecodeBufferShort[var4++] = shorts[var18 >> 4 & 3];
                    sharedDecodeBufferShort[var4++] = shorts[var18 >> 2 & 3];
                    sharedDecodeBufferShort[var4++] = shorts[var18 & 3];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(var18 >> 6 & 3);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var18 >> 4 & 3);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var18 >> 2 & 3);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var18 & 3);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec1Bpp && this.pixelEncoding == 512) {
            int var19;
            var5 = (var19 = var5 + ((var5 & 7) == 0 ? 0 : 8)) >> 3;

            while (--var5 >= 0) {
                byte var20 = bytes[var1++];
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[var20 >> 7 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 6 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 5 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 4 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 3 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 2 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 >> 1 & 1];
                    sharedDecodeBuffer[var4++] = ints[var20 & 1];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 7 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 6 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 5 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 4 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 3 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 2 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 >> 1 & 1];
                    sharedDecodeBufferShort[var4++] = shorts[var20 & 1];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 7 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 6 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 5 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 4 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 3 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 2 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 >> 1 & 1);
                    sharedDecodeBufferIndexed[var4++] = (byte)(var20 & 1);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec8Bpp && this.pixelEncoding == 22018) {
            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[bytes[var1++] & 0xFF];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[bytes[var1++] & 0xFF];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                }
            }
        } else if (DeviceConfig.supportsPixelCodecIndexAndAlphaBytes && this.pixelEncoding == -23198) {
            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = (bytes[var1++] & 255) << 24 | ints[bytes[var1++] & 0xFF] & 16777215;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = (short)((bytes[var1++] & 240) << 8 | shorts[bytes[var1++] & 0xFF] & 4095);
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                }
            }
        } else if (DeviceConfig.supportsPixelCodec5BitIndex3BitAlpha && this.pixelEncoding == 933) {
            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = (bytes[var1] & 224) << 24 | ints[bytes[var1] & 31] & 16777215;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = (short)((bytes[var1] & 224) << 8 | shorts[bytes[var1] & 31] & 4095);
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1] & 0xFF);
                }

                var1++;
            }
        } else if (DeviceConfig.supportsPixelCodec3BitIndex5BitAlpha && this.pixelEncoding == 1443) {
            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = (bytes[var1] & 248) << 24 | ints[bytes[var1] & 7] & 16777215;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = (short)((bytes[var1] & 240) << 8 | shorts[bytes[var1] & 7] & 4095);
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1] & 0xFF);
                }

                var1++;
            }
        } else if (DeviceConfig.maybeSupportsPixelCodec6BitPacked && this.pixelEncoding == -24476) {
            for (int var21 = 0; var4 < var5; var21++) {
                switch (var21) {
                    case 0:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 252) >> 2;
                        var4++;
                        break;
                    case 1:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 3) << 4;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 240) >> 4 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 2:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 15) << 2;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 192) >> 6 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 3:
                        sharedDecodeBuffer[var4] = bytes[var1] & 63;
                        var4++;
                        var1++;
                        var21 = -1;
                }
            }

            var4 = 0;

            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4] = (bytes[var1++] & 255) << 24 | ints[sharedDecodeBuffer[var4] & 0xFF] & 16777215;
                    var4++;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4] = (short)((bytes[var1++] & 240) << 8 | shorts[bytes[var4] & 0xFF] & 4095);
                    var4++;
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                }
            }
        } else if (DeviceConfig.maybeSupportsPixelCodec7BitPacked && this.pixelEncoding == -24280) {
            for (int var22 = 0; var4 < var5; var22++) {
                switch (var22) {
                    case 0:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 254) >> 1;
                        var4++;
                        break;
                    case 1:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 1) << 6;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 252) >> 2 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 2:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 3) << 5;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 248) >> 3 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 3:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 7) << 4;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 240) >> 4 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 4:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 15) << 3;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 224) >> 5 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 5:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 31) << 2;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 192) >> 6 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 6:
                        sharedDecodeBuffer[var4] = (bytes[var1] & 63) << 1;
                        sharedDecodeBuffer[var4] = (bytes[++var1] & 128) >> 7 | sharedDecodeBuffer[var4];
                        var4++;
                        break;
                    case 7:
                        sharedDecodeBuffer[var4] = bytes[var1] & 127;
                        var1++;
                        var4++;
                        var22 = -1;
                }
            }

            var4 = 0;

            while (--var5 >= 0) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4] = (bytes[var1++] & 255) << 24 | ints[sharedDecodeBuffer[var4] & 0xFF] & 16777215;
                    var4++;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4] = (short)((bytes[var1++] & 240) << 8 | shorts[bytes[var4] & 0xFF] & 4095);
                    var4++;
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                }
            }
        } else if (DeviceConfig.supportsPixelCodecIndexRunWithAlphaPlane && this.pixelEncoding == -22976) {
            label579:
            while (true) {
                if (var4 >= var5) {
                    var4 = 0;

                    while (true) {
                        if (var4 >= var5) {
                            break label579;
                        }

                        int var23;
                        if ((var23 = bytes[var1++] & 255) == 254) {
                            int var24 = bytes[var1++] & 255;
                            var23 = bytes[var1++] & 255;

                            while (var24-- > 0) {
                                if (DeviceConfig.useArgbIntPixelBuffer) {
                                    sharedDecodeBuffer[var4] = var23 << 24 | sharedDecodeBuffer[var4] & 16777215;
                                    var4++;
                                } else if (DeviceConfig.useShortPixelBuffer) {
                                    sharedDecodeBufferShort[var4] = (short)((var23 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                                    var4++;
                                }
                            }
                        } else if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4] = var23 << 24 | sharedDecodeBuffer[var4] & 16777215;
                            var4++;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4] = (short)((var23 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                            var4++;
                        }
                    }
                }

                int var25 = bytes[var1++] & 255;
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    var8 = ints[var25 & this.runIndexMask];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    var9 = shorts[var25 & this.runIndexMask];
                } else {
                    var10 = (byte)(var25 & this.runIndexMask);
                }

                var25 >>= this.runLengthShift;

                while (var25-- >= 0) {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        sharedDecodeBuffer[var4++] = var8;
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        sharedDecodeBufferShort[var4++] = var9;
                    } else {
                        sharedDecodeBufferIndexed[var4++] = var10;
                    }
                }
            }
        } else if (DeviceConfig.supportsPixelCodecRleSingleOrRunWithAlphaPlane && this.pixelEncoding == -24281) {
            label552:
            while (true) {
                if (var4 >= var5) {
                    var4 = 0;

                    while (true) {
                        if (var4 >= var5) {
                            break label552;
                        }

                        int var26;
                        if ((var26 = bytes[var1++] & 255) == 254) {
                            int var27 = bytes[var1++] & 255;
                            var26 = bytes[var1++] & 255;

                            while (var27-- > 0) {
                                if (DeviceConfig.useArgbIntPixelBuffer) {
                                    sharedDecodeBuffer[var4] = var26 << 24 | sharedDecodeBuffer[var4] & 16777215;
                                    var4++;
                                } else if (DeviceConfig.useShortPixelBuffer) {
                                    sharedDecodeBufferShort[var4] = (short)((var26 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                                    var4++;
                                }
                            }
                        } else if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4] = var26 << 24 | sharedDecodeBuffer[var4] & 16777215;
                            var4++;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4] = (short)((var26 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                            var4++;
                        }
                    }
                }

                int var28;
                if ((var28 = bytes[var1++] & 255) > 127) {
                    int var29 = bytes[var1++] & 255;
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var8 = ints[var29];
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        var9 = shorts[var29];
                    } else {
                        var10 = (byte)var29;
                    }

                    var28 -= 128;

                    while (var28-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = var8;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = var9;
                        } else {
                            sharedDecodeBufferIndexed[var4++] = var10;
                        }
                    }
                } else if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4++] = ints[var28];
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4++] = shorts[var28];
                } else {
                    sharedDecodeBufferIndexed[var4++] = (byte)var28;
                }
            }
        } else if (DeviceConfig.supportsLiteralRunRleSpriteFormat && this.pixelEncoding == -23978) {
            while (var4 < var5) {
                int var30;
                if ((var30 = bytes[var1++] & 255) > 127) {
                    var30 -= 128;

                    while (var30-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = ints[bytes[var1++] & 0xFF];
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = shorts[bytes[var1++] & 0xFF];
                        } else {
                            sharedDecodeBufferIndexed[var4++] = (byte)(bytes[var1++] & 0xFF);
                        }
                    }
                } else {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        var8 = ints[bytes[var1++] & 0xFF];
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        var9 = shorts[bytes[var1++] & 0xFF];
                    } else {
                        var10 = (byte)(bytes[var1++] & 0xFF);
                    }

                    while (var30-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4++] = var8;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4++] = var9;
                        } else {
                            sharedDecodeBufferIndexed[var4++] = var10;
                        }
                    }
                }
            }

            var4 = 0;

            while (var4 < var5) {
                int var31;
                if ((var31 = bytes[var1++] & 255) == 254) {
                    int var32 = bytes[var1++] & 255;
                    var31 = bytes[var1++] & 255;

                    while (var32-- > 0) {
                        if (DeviceConfig.useArgbIntPixelBuffer) {
                            sharedDecodeBuffer[var4] = var31 << 24 | sharedDecodeBuffer[var4] & 16777215;
                            var4++;
                        } else if (DeviceConfig.useShortPixelBuffer) {
                            sharedDecodeBufferShort[var4] = (short)((var31 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                            var4++;
                        }
                    }
                } else if (DeviceConfig.useArgbIntPixelBuffer) {
                    sharedDecodeBuffer[var4] = var31 << 24 | sharedDecodeBuffer[var4] & 16777215;
                    var4++;
                } else if (DeviceConfig.useShortPixelBuffer) {
                    sharedDecodeBufferShort[var4] = (short)((var31 & 240) << 8 | sharedDecodeBufferShort[var4] & 4095);
                    var4++;
                }
            }
        }

        if (DeviceConfig.padModuleSizeToEven) {
            if (DeviceConfig.useArgbIntPixelBuffer) {
                var8 = 0;

                for (int var33 = 0; var33 < this.palettes[0].length; var33++) {
                    if (this.palettes[0][var33] >> 24 == 0) {
                        var8 = var33;
                        break;
                    }
                }
            } else if (DeviceConfig.useShortPixelBuffer) {
                var9 = 0;

                for (int var34 = 0; var34 < this.palettesArgb4444[0].length; var34++) {
                    if (this.palettesArgb4444[0][var34] >> 24 == 0) {
                        var9 = (short)var34;
                        break;
                    }
                }
            } else {
                var10 = 0;

                for (int var35 = 0; var35 < this.palettes[0].length; var35++) {
                    if (this.palettes[0][var35] >> 24 == 0) {
                        var10 = (byte)var35;
                        break;
                    }
                }
            }

            int var36 = var2 + var2 % 2;
            int var37;
            if ((var37 = var3 + var3 % 2) != var3) {
                for (int var38 = 0; var38 < var36; var38++) {
                    if (DeviceConfig.useArgbIntPixelBuffer) {
                        sharedDecodeBuffer[var3 * var36 + var38] = var8;
                    } else if (DeviceConfig.useShortPixelBuffer) {
                        sharedDecodeBufferShort[var3 * var36 + var38] = var9;
                    } else {
                        sharedDecodeBufferIndexed[var3 * var36 + var38] = var10;
                    }
                }
            }

            for (int var39 = var3 - 1; var39 >= 0; var39--) {
                if (DeviceConfig.useArgbIntPixelBuffer) {
                    System.arraycopy(sharedDecodeBuffer, var2 * var39, sharedDecodeBuffer, var36 * var39, var2);
                    if (var36 != var2) {
                        sharedDecodeBuffer[var39 * var36 + var2] = var8;
                    }
                } else if (DeviceConfig.useShortPixelBuffer) {
                    System.arraycopy(sharedDecodeBufferShort, var2 * var39, sharedDecodeBufferShort, var36 * var39, var2);
                    if (var36 != var2) {
                        sharedDecodeBufferShort[var39 * var36 + var2] = var9;
                    }
                } else {
                    System.arraycopy(sharedDecodeBufferIndexed, var2 * var39, sharedDecodeBufferIndexed, var36 * var39, var2);
                    if (var36 != var2) {
                        sharedDecodeBufferIndexed[var39 * var36 + var2] = var10;
                    }
                }
            }
        }

        return true;
    }

    final void setCharMap(short[] shorts) {
        if ((!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) && DeviceConfig.useFrameBasedFont) {
            this.charMapSize = shorts[0];
            this.charMapBuckets = new short[this.charMapSize][];
            int var1 = 1;

            for (int var2 = 0; var2 < this.charMapSize; var2++) {
                this.charMapBuckets[var2] = new short[2];
                this.charMapBuckets[var2][0] = shorts[var1++];
                this.charMapBuckets[var2][1] = shorts[var1++];
            }

            int var3 = var1;

            while (var3 < shorts.length) {
                short var4 = shorts[var3++];
                short var5;
                short[] shorts2;
                (shorts2 = new short[(var5 = shorts[var3++]) * 2 + 2])[0] = this.charMapBuckets[var4][0];
                shorts2[1] = this.charMapBuckets[var4][1];

                for (int var7 = 0; var7 < var5; var7++) {
                    shorts2[var7 * 2 + 2] = shorts[var3++];
                    shorts2[var7 * 2 + 3] = shorts[var3++];
                }

                this.charMapBuckets[var4] = shorts2;
            }

            this.updateFontMetrics();
        }
    }

    private int getGlyph(int var0) {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            return var0;
        }

        int var1 = var0 % this.charMapSize;
        if (this.charMapBuckets[var1][0] == var0) {
            return this.charMapBuckets[var1][1];
        }

        byte var2 = 2;
        int var3 = this.charMapBuckets[var1].length;

        while (var2 < var3 && this.charMapBuckets[var1][var2] != var0) {
            var2 = (byte)(var2 + 2);
        }

        return var2 >= var3 ? 1 : this.charMapBuckets[var1][var2 + 1];
    }

    private void updateFontMetrics() {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            this.fontBaselineOffset = 0;
            this.computeLineSpacing();
            this.computeSpaceWidth();
            this.computeCharSpacing();
        } else {
            int var0 = 0;
            this.fontBaselineOffset = -this.getFrameModuleOffsetY(0, 0);
            var0 = this.getFrameModuleOffsetY(0, 1);
            this.fontHeight = this.fontBaselineOffset + var0;
            this.computeLineSpacing();
            this.computeSpaceWidth();
        }
    }

    final int getLineSpacing() {
        return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0 ? this.lineSpacing * this.fontScale >> 8 : this.lineSpacing;
    }

    private void computeLineSpacing() {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            this.lineSpacing = this.fontHeight >> 2;
        } else if (DeviceConfig.useFrameBasedFont) {
            this.lineSpacing = this.getFrameModuleOffsetY(0, 2) - this.getFrameModuleOffsetY(0, 1);
        } else {
            this.lineSpacing = this.getModuleHeight(0) >> 1;
        }
    }

    final int getFontHeightAlt() {
        if (DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0) {
            if (DeviceConfig.useFrameBasedFont) {
                return this.fontHeight * this.fontScale >> 8;
            } else {
                return DeviceConfig.useShortModuleDimensions
                    ? (this.moduleHeightShort[0] & 0xFF) * this.fontScale >> 8
                    : (this.moduleHeight[0] & 0xFF) * this.fontScale >> 8;
            }
        } else if (DeviceConfig.useFrameBasedFont) {
            return this.fontHeight;
        } else {
            return DeviceConfig.useShortModuleDimensions ? this.moduleHeightShort[0] & 0xFF : this.moduleHeight[0] & 0xFF;
        }
    }

    private int getSpaceWidth() {
        return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0 ? this.spaceWidth * this.fontScale >> 8 : this.spaceWidth;
    }

    private void computeSpaceWidth() {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            this.spaceWidth = 6;
            this.k_oq_a.spaceWidth = this.spaceWidth;
        } else if (DeviceConfig.useFrameBasedFont) {
            this.spaceWidth = this.getFrameModuleOffsetX(this.getGlyph(32), 0);
        } else {
            this.spaceWidth = this.getModuleWidth(0);
        }
    }

    private int getCharSpacing() {
        return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0 ? this.charSpacing * this.fontScale >> 8 : this.charSpacing;
    }

    private void computeCharSpacing() {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            this.charSpacing = 1;
        } else if (DeviceConfig.useFrameBasedFont) {
            this.charSpacing = 0;
        } else if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            this.charSpacing = this.frameModulePacked[1];
        } else {
            this.charSpacing = this.frameModuleOffsetXAt(0);
        }
    }

    final int getFontHeight() {
        return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0 ? this.fontHeight * this.fontScale >> 8 : this.fontHeight;
    }

    final void refreshFontHeight() {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            this.fontHeight = this.k_oq_a.glyphHeight;
        } else if (DeviceConfig.useFrameBasedFont) {
            this.fontHeight = -this.getFrameModuleOffsetY(0, 0) + this.getFrameModuleOffsetY(0, 1);
        } else {
            this.fontHeight = this.getModuleHeight(0);
        }
    }

    final short[] wrapText(String text, int var1) {
        if (wrapLinesBuffer == null) {
            wrapLinesBuffer = new short[DeviceConfig.wrapLinesBufferSize];
        }

        int var2 = text.length();
        short var3 = 0;
        int var4 = 1;
        if (DeviceConfig.useBitmapFontDelegate && DeviceConfig.useFastWrapWithBitmapFont && this.k_z_k) {
            for (int var5 = 0; var5 < var2; var5++) {
                char var6;
                if ((var6 = text.charAt(var5)) == '\n') {
                    wrapLinesBuffer[var4++] = (short)var5;
                    wrapLinesBuffer[var4++] = var3;
                    if (DeviceConfig.supportsTextStyleMarkup) {
                        wrapLinesBuffer[var4++] = 0;
                    }

                    var3 = 0;
                } else if (DeviceConfig.supportsBackslashEscapeInText && var6 == '\\') {
                    var5++;
                } else if ((var3 = (short)(var3 + this.getCharWidth(var6) + this.getCharSpacing())) > var1) {
                    wrapLinesBuffer[var4++] = (short)var5;
                    wrapLinesBuffer[var4++] = (short)(var3 - this.getCharWidth(var6) - this.getCharSpacing());
                    if (DeviceConfig.supportsTextStyleMarkup) {
                        wrapLinesBuffer[var4++] = 0;
                    }

                    var3 = 0;
                    var5--;
                }
            }

            wrapLinesBuffer[var4++] = (short)var2;
            wrapLinesBuffer[var4++] = var3;
            if (DeviceConfig.supportsTextStyleMarkup) {
                wrapLinesBuffer[var4++] = 0;
                wrapLinesBuffer[0] = (short)(var4 / 3);
            } else {
                wrapLinesBuffer[0] = (short)(var4 >> 1);
            }

            return wrapLinesBuffer;
        } else {
            int var7 = 0;
            boolean isBold2 = this.isBold;
            boolean isUnderlined2 = this.isUnderlined;
            int currentPalette2 = this.currentPalette;
            boolean var11 = false;
            short var12 = 0;
            boolean isBold3 = this.isBold;
            boolean isUnderlined3 = this.isUnderlined;
            int currentPalette3 = this.currentPalette;
            int var16 = 0;
            if (DeviceConfig.supportsTextStyleMarkup) {
                var16 = (var16 = currentPalette3 & 4095) | (isBold3 ? 4096 : 0) | (isUnderlined3 ? 8192 : 0);
            }

            for (int var17 = 0; var17 < var2; var17++) {
                int var18;
                if ((var18 = text.charAt(var17)) == 32 || DeviceConfig.useBitmapFontDelegate && this.k_z_k && var18 == 124) {
                    if (var18 == 32) {
                        var3 = (short)(var3 + this.getSpaceWidth());
                    }

                    var7 = (short)var17;
                    isBold2 = isBold3;
                    var11 = true;
                    var12 = 0;
                    if (DeviceConfig.supportsTextStyleMarkup) {
                        isUnderlined2 = isUnderlined3;
                        currentPalette2 = currentPalette3;
                    }

                    if (var3 > var1) {
                        var11 = false;

                        for (int i = var7;
                            i >= 0 && (text.charAt(i) == ' ' || DeviceConfig.useBitmapFontDelegate && this.k_z_k && text.charAt(i) == '|');
                            i--
                        ) {
                            if (text.charAt(i) == ' ') {
                                var3 = (short)(var3 - this.getSpaceWidth());
                            }
                        }

                        while (var7 < var2 && (text.charAt(var7) == ' ' || DeviceConfig.useBitmapFontDelegate && this.k_z_k && text.charAt(var7) == '|')) {
                            var7++;
                        }

                        var17 = --var7;
                        isBold3 = isBold2;
                        wrapLinesBuffer[var4++] = (short)(var7 + 1);
                        wrapLinesBuffer[var4++] = (short)(var3 - 0);
                        if (DeviceConfig.supportsTextStyleMarkup) {
                            wrapLinesBuffer[var4++] = (short)var16;
                            isUnderlined3 = isUnderlined2;
                            currentPalette3 = currentPalette2;
                            var16 = (var16 = currentPalette2 & 4095) | (isBold2 ? 4096 : 0) | (isUnderlined2 ? 8192 : 0);
                        }

                        var3 = 0;
                    }
                } else if (DeviceConfig.supportsBackslashEscapeInText && var18 == 92) {
                    var17++;
                    if (!DeviceConfig.ignoreBackslashEscapes) {
                        char var20;
                        if ((var20 = text.charAt(var17)) == '^') {
                            if (!DeviceConfig.ignoreBoldUnderlineToggles) {
                                isBold3 = !isBold3;
                            }
                        } else if (DeviceConfig.supportsTextStyleMarkup) {
                            if (var20 == '_') {
                                if (!DeviceConfig.ignoreBoldUnderlineToggles) {
                                    isUnderlined3 = !isUnderlined3;
                                }
                            } else {
                                var18 = var20 & 255;
                                var18 -= 48;
                                if (var18 < this.paletteCount) {
                                    currentPalette3 = var18;
                                }
                            }
                        }
                    }
                } else if (var18 == 10) {
                    wrapLinesBuffer[var4++] = (short)var17;
                    wrapLinesBuffer[var4++] = var3;
                    var3 = 0;
                    var12 = 0;
                    if (DeviceConfig.supportsTextStyleMarkup) {
                        wrapLinesBuffer[var4++] = (short)var16;
                        var16 = (var16 = currentPalette3 & 4095) | (isBold3 ? 4096 : 0) | (isUnderlined3 ? 8192 : 0);
                    }
                } else {
                    if (var18 < 32) {
                        if (var18 == 1) {
                            var17++;
                            continue;
                        }

                        if (var18 != 2) {
                            continue;
                        }

                        var18 = text.charAt(++var17);
                    } else if (DeviceConfig.useFrameBasedFont) {
                        var18 = (char)(this.getGlyph(var18));
                    } else {
                        var18 = (char)(this.charMap[var18] & 255);
                    }

                    int var21;
                    if (DeviceConfig.useFrameBasedFont) {
                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                            var21 = this.getCharWidth(text.charAt(var17)) + this.getCharSpacing();
                        } else {
                            if (var18 > this.getFrameCount()) {
                                var18 = 0;
                            }

                            var21 = this.getCharWidth(var18) + this.getCharSpacing();
                        }
                    } else if (DeviceConfig.useFrameBoundsForCharWidth) {
                        var21 = this.getCharWidth(var18) + this.getCharSpacing();
                    } else if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                        var21 = this.getCharWidth(text.charAt(var17)) + this.getCharSpacing();
                    } else {
                        if (var18 >= this.getFrameModuleCount(0)) {
                            var18 = 0;
                        }

                        var21 = this.getCharWidth(var18) + this.getCharSpacing();
                    }

                    if (isBold3) {
                        var21++;
                    }

                    var12 = (short)(var12 + var21);
                    if ((var3 = (short)(var3 + var21)) > var1 && var11) {
                        var11 = false;

                        for (int i2 = var7;
                            i2 >= 0 && (text.charAt(i2) == ' ' || DeviceConfig.useBitmapFontDelegate && this.k_z_k && var18 == 124);
                            i2--
                        ) {
                            if (text.charAt(i2) == ' ') {
                                var3 = (short)(var3 - this.getSpaceWidth());
                            }
                        }

                        wrapLinesBuffer[var4++] = (short)(var7 + 1);
                        wrapLinesBuffer[var4++] = (short)(var3 - var12);
                        if (DeviceConfig.supportsTextStyleMarkup) {
                            wrapLinesBuffer[var4++] = (short)var16;
                            isUnderlined3 = isUnderlined2;
                            currentPalette3 = currentPalette2;
                            var16 = (var16 = currentPalette2 & 4095) | (isBold2 ? 4096 : 0) | (isUnderlined2 ? 8192 : 0);
                        }

                        var3 = 0;
                        var17 = var7;
                        isBold3 = isBold2;
                    }
                }
            }

            wrapLinesBuffer[var4++] = (short)var2;
            wrapLinesBuffer[var4++] = var3;
            if (DeviceConfig.supportsTextStyleMarkup) {
                wrapLinesBuffer[var4++] = (short)var16;
            }

            if (DeviceConfig.supportsTextStyleMarkup) {
                wrapLinesBuffer[0] = (short)(var4 / 3);
            } else {
                wrapLinesBuffer[0] = (short)(var4 / 2);
            }

            return wrapLinesBuffer;
        }
    }

    final String wrapTextToString(String text, int var1) {
        String text2 = "";
        short var3 = 0;
        short[] shorts = this.wrapText(text, var1);

        for (int var5 = 0; var5 < shorts[0]; var5++) {
            if (var3 != 0 && (var3 >= text.length() || text.charAt(var3) != '\n')) {
                text2 = text2 + "\n";
            }

            if (DeviceConfig.supportsTextStyleMarkup) {
                text2 = text2 + text.substring(var3, shorts[3 * var5 + 1]);
                var3 = shorts[3 * var5 + 1];
            } else {
                text2 = text2 + text.substring(var3, shorts[(var5 << 1) + 1]);
                var3 = shorts[(var5 << 1) + 1];
            }
        }

        return text2;
    }

    final void drawWrappedText(Graphics g, String text, short[] shorts, int var3, int var4, int var5, int var6, int var7, int var8) {
        short var9 = shorts[0];
        int fontHeight2 = this.getFontHeight();
        if (var6 == -1) {
            var6 = var9;
        }

        if (var5 + var6 > var9) {
            var6 = var9 - var5;
        }

        int lineSpacing2 = this.getLineSpacing() + fontHeight2;
        if ((var7 & 32) != 0) {
            var4 -= lineSpacing2 * (var6 - 1);
        } else if ((var7 & 2) != 0) {
            var4 -= lineSpacing2 * (var6 - 1) >> 1;
        }

        k_i_m = this.currentPalette;
        boolean isBold2 = this.isBold;
        boolean isUnderlined2 = this.isUnderlined;
        if (var8 >= 0) {
            if (DeviceConfig.supportsTextStyleMarkup) {
                drawCharLimit = var5 > 0 ? shorts[(var5 - 1) * 3 + 1] : 0;
            } else {
                drawCharLimit = var5 > 0 ? shorts[(var5 - 1) * 2 + 1] : 0;
            }

            drawCharLimit += var8;
        }

        int var14 = 0;

        for (int var15 = var5; var15 < var9 && var14 <= var6 - 1; var14++) {
            if (DeviceConfig.supportsTextStyleMarkup) {
                drawLineStart = var15 > 0 ? shorts[(var15 - 1) * 3 + 1] : 0;
                drawLineEnd = shorts[var15 * 3 + 1];
            } else {
                drawLineStart = var15 > 0 ? shorts[(var15 - 1) * 2 + 1] : 0;
                drawLineEnd = shorts[var15 * 2 + 1];
            }

            if (drawLineStart < text.length() && text.charAt(drawLineStart) == '\n') {
                drawLineStart++;
            }

            int var16 = var3;
            int var17 = var4 + var14 * lineSpacing2;
            if ((var7 & 43) != 0) {
                if (DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0) {
                    if (DeviceConfig.supportsTextStyleMarkup) {
                        if ((var7 & 8) != 0) {
                            var16 -= shorts[(var15 + 1) * 3 - 1] * this.fontScale >> 8;
                        } else if ((var7 & 1) != 0) {
                            var16 -= shorts[(var15 + 1) * 3 - 1] * this.fontScale >> 9;
                        }
                    } else if ((var7 & 8) != 0) {
                        var16 -= shorts[(var15 + 1) * 2] * this.fontScale >> 8;
                    } else if ((var7 & 1) != 0) {
                        var16 -= shorts[(var15 + 1) * 2] * this.fontScale >> 9;
                    }
                } else if (DeviceConfig.supportsTextStyleMarkup) {
                    if ((var7 & 8) != 0) {
                        var16 -= shorts[(var15 + 1) * 3 - 1];
                    } else if ((var7 & 1) != 0) {
                        var16 -= shorts[(var15 + 1) * 3 - 1] >> 1;
                    }
                } else if ((var7 & 8) != 0) {
                    var16 -= shorts[(var15 + 1) * 2];
                } else if ((var7 & 1) != 0) {
                    var16 -= shorts[(var15 + 1) * 2] >> 1;
                }

                if ((var7 & 32) != 0) {
                    if (DeviceConfig.useFrameBasedFont) {
                        var17 -= this.getFontHeight();
                    } else if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                        var17 -= this.getFontHeight();
                    } else {
                        var17 -= this.getModuleHeight(1);
                    }
                } else if ((var7 & 2) != 0) {
                    if (DeviceConfig.useFrameBasedFont) {
                        var17 -= this.getFontHeight() >> 1;
                    } else if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                        var17 -= this.getFontHeight() >> 1;
                    } else {
                        var17 -= this.getModuleHeight(1) >> 1;
                    }
                }
            }

            if (DeviceConfig.supportsTextStyleMarkup) {
                short var18 = shorts[(var15 + 1) * 3];
                this.isBold = (var18 & 4096) != 0;
                this.isUnderlined = (var18 & 8192) != 0;
                this.setCurrentPalette(var18 & 4095);
            }

            this.drawString(g, text, var16, var17, 0, false);
            var15++;
        }

        drawLineStart = -1;
        drawLineEnd = -1;
        drawCharLimit = -1;
        this.currentPalette = k_i_m;
        if (DeviceConfig.supportsTextStyleMarkup) {
            this.isBold = isBold2;
            this.isUnderlined = isUnderlined2;
        }

        if (DeviceConfig.sleepAfterTextDraw) {
            try {
                Thread.sleep(DeviceConfig.sleepAfterTextDrawMs);
                return;
            } catch (Exception e) {
            }
        }
    }

    final void measureText(String text, char[] chars) {
        if (text != null || chars != null) {
            textWidth = 0;
            textHeight = this.getFontHeight();
            int var2 = 0;
            boolean var3 = text != null;
            int var4 = drawLineStart >= 0 ? drawLineStart : 0;
            int var5;
            if (var3) {
                var5 = drawLineEnd >= 0 ? drawLineEnd : text.length();
            } else {
                var5 = drawLineEnd >= 0 ? drawLineEnd : chars.length;
            }

            boolean isBold2 = this.isBold;

            for (int var7 = var4; var7 < var5; var7++) {
                int var8 = var3 ? text.charAt(var7) : chars[var7];
                if (DeviceConfig.supportsBackslashEscapeInText && var8 == 92) {
                    var7++;
                    if (!DeviceConfig.ignoreBackslashEscapes && (var3 ? text.charAt(var7) : chars[var7]) == '^' && !DeviceConfig.ignoreBoldUnderlineToggles) {
                        isBold2 = !isBold2;
                    }
                } else {
                    int var9;
                    if (var8 > 32) {
                        var9 = DeviceConfig.useFrameBasedFont ? this.getGlyph(var8) : this.charMap[var8] & 255;
                    } else {
                        if (var8 == 32 || DeviceConfig.useBitmapFontDelegate && this.k_z_k && var8 == 124) {
                            if (var8 == 32) {
                                var2 += this.getSpaceWidth();
                            }
                            continue;
                        }

                        if (var8 == 32) {
                            var2 += this.getSpaceWidth();
                            continue;
                        }

                        if (var8 == 10) {
                            if (var2 > textWidth) {
                                textWidth = var2;
                            }

                            var2 = 0;
                            textHeight = textHeight + this.getLineSpacing() + this.getFontHeight();
                            continue;
                        }

                        if (var8 == 1) {
                            var7++;
                            continue;
                        }

                        if (var8 != 2) {
                            continue;
                        }

                        var7++;
                        var9 = var3 ? text.charAt(var7) : chars[var7];
                    }

                    var8 = var9;
                    if (DeviceConfig.useFrameBasedFont) {
                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                            var2 += this.getCharWidth(var3 ? text.charAt(var7) : chars[var7]) + this.getCharSpacing();
                        } else {
                            if (DeviceConfig.printDebugMessages && var8 > this.getFrameCount()) {
                                var8 = 0;
                            }

                            var2 += this.getCharWidth(var8);
                        }
                    } else if (DeviceConfig.useFrameBoundsForCharWidth) {
                        var2 = var2 + this.getCharWidth(var8) + this.getCharSpacing();
                    } else if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                        var2 += this.getCharWidth(var3 ? text.charAt(var7) : chars[var7]) + this.getCharSpacing();
                    } else {
                        if (DeviceConfig.printDebugMessages && var8 >= this.getFrameModuleCount(0)) {
                            var8 = 0;
                        }

                        var2 += this.getCharWidth(var8) + this.getCharSpacing();
                    }

                    if (isBold2) {
                        var2++;
                    }
                }
            }

            if (var2 > textWidth) {
                textWidth = var2;
            }

            if (DeviceConfig.useFrameBasedFont) {
                if (textWidth > 0) {
                    textWidth = textWidth - this.getCharSpacing();
                    return;
                }
            } else {
                if (DeviceConfig.maybeUsePackedFrameModuleRecords && textWidth > 0) {
                    textWidth = textWidth - this.frameModulePacked[1];
                    return;
                }

                if (textWidth > 0) {
                    textWidth = textWidth - this.getCharSpacing();
                }
            }
        }
    }

    final void drawString(Graphics g, String text, int var2, int var3, int var4, boolean var5) {
        this.drawStringImpl(g, text, null, var2, var3, var4, var5);
    }

    private void drawStringImpl(Graphics g, String text, char[] chars, int var3, int var4, int var5, boolean var6) {
        if (text != null || chars != null) {
            if (DeviceConfig.useFrameBasedFont) {
                if (DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0) {
                    var4 += this.fontBaselineOffset * this.fontScale >> 8;
                } else {
                    var4 += this.fontBaselineOffset;
                }
            } else if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
                var4 -= this.frameModulePacked[2];
            } else {
                var4 -= this.frameModuleOffsetYAt(0);
            }

            boolean var7 = text != null;
            this.measureText(text, chars);
            if ((var5 & 43) != 0) {
                if ((var5 & 8) != 0) {
                    var3 -= textWidth;
                } else if ((var5 & 1) != 0) {
                    var3 -= textWidth >> 1;
                }

                if ((var5 & 32) != 0) {
                    var4 -= textHeight;
                } else if ((var5 & 2) != 0) {
                    var4 -= textHeight >> 1;
                }
            }

            int var8 = var3;
            int var9 = var4;
            if (var6) {
                k_i_m = this.currentPalette;
            }

            int var10 = drawLineStart >= 0 ? drawLineStart : 0;
            int var11;
            if (var7) {
                var11 = drawLineEnd >= 0 ? drawLineEnd : text.length();
            } else {
                var11 = drawLineEnd >= 0 ? drawLineEnd : chars.length;
            }

            if (drawCharLimit >= 0 && var11 > drawCharLimit) {
                var11 = drawCharLimit;
            }

            for (int var12 = var10; var12 < var11; var12++) {
                int var13 = var7 ? text.charAt(var12) : chars[var12];
                if (DeviceConfig.supportsBackslashEscapeInText && var13 == 92) {
                    var12++;
                    if (!DeviceConfig.ignoreBackslashEscapes) {
                        char var14;
                        if ((var14 = var7 ? text.charAt(var12) : chars[var12]) == '_') {
                            if (!DeviceConfig.ignoreBoldUnderlineToggles) {
                                this.isUnderlined = !this.isUnderlined;
                            }
                        } else if (var14 == '^') {
                            if (!DeviceConfig.ignoreBoldUnderlineToggles) {
                                this.isBold = !this.isBold;
                            }
                        } else {
                            var13 = var14 & 255;
                            this.setCurrentPalette(var13 - 48);
                        }
                    }
                } else {
                    int var15;
                    if (var13 > 32) {
                        if (DeviceConfig.useFrameBasedFont) {
                            var15 = this.getGlyph(var13);
                        } else {
                            if (DeviceConfig.printDebugMessages && this.charMap == null) {
                                System.out.println("ERROR: _pMapChar is null !!!");
                            }

                            var15 = this.charMap[var13] & 255;
                        }
                    } else {
                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k && var13 == 124) {
                            continue;
                        }

                        if (var13 == 32) {
                            if (this.isUnderlined) {
                                if (DeviceConfig.useFrameBasedFont) {
                                    if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                                        int var16 = var8 + (this.getSpaceWidth() - this.getCharWidth(95) >> 1);
                                        if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                            this.k_oq_a.drawChar(g, '_', var16, var9);
                                        }
                                    } else {
                                        int glyph = this.getGlyph(95);
                                        int var18 = var8 + (this.getSpaceWidth() - this.getCharWidth(glyph) >> 1);
                                        int var19 = var9;
                                        int var20 = var18;
                                        int var21 = glyph;
                                        Graphics g2 = g;
                                        this.drawFrame(g2, var21, var20, var19, 0, 0, 0);
                                    }
                                } else if (DeviceConfig.useFrameBoundsForCharWidth) {
                                    int var23 = this.charMap[95] & 255;
                                    int var24 = var8 + (this.getSpaceWidth() - this.getCharWidth(var23) >> 1);
                                    if (!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) {
                                        this.drawFrame(g, var23, var24, var9, 0, 0, 0);
                                    } else if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                        this.k_oq_a.drawChar(g, '_', var24, var9);
                                    }
                                } else {
                                    int var25 = this.charMap[95] & 255;
                                    if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                                        int var26 = var8 + (this.getSpaceWidth() - this.getCharWidth(95) >> 1);
                                        if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                            this.k_oq_a.drawChar(g, '_', var26, var9);
                                        }
                                    } else {
                                        int var27 = var8 + (this.getSpaceWidth() - this.getCharWidth(var25) >> 1);
                                        this.drawFrameModule(g, 0, var25, var27, var9, 0, 0, 0);
                                    }
                                }
                            }

                            var8 += this.getSpaceWidth();
                            continue;
                        }

                        if (var13 == 10) {
                            var8 = var3;
                            var9 += this.getLineSpacing() + this.getFontHeight();
                            continue;
                        }

                        if (var13 == 1) {
                            var12++;
                            char var28;
                            if ((var28 = var7 ? text.charAt(var12) : chars[var12]) < this.paletteCount) {
                                this.setCurrentPalette(var28);
                            }

                            if (var28 == 255) {
                                this.currentPalette = k_i_m;
                            }
                            continue;
                        }

                        if (var13 != 2) {
                            continue;
                        }

                        var12++;
                        var15 = var7 ? text.charAt(var12) : chars[var12];
                    }

                    var13 = var15;
                    if ((!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) && DeviceConfig.printDebugMessages) {
                        if (DeviceConfig.useFrameBasedFont) {
                            if (var13 > this.getFrameCount()) {
                                var13 = 0;
                            }
                        } else if (var13 >= this.getFrameModuleCount(0)) {
                            var13 = 0;
                        }
                    }

                    if (DeviceConfig.useFrameBasedFont) {
                        if (!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) {
                            int var29 = var9;
                            int var30 = var8;
                            int var31 = var13;
                            Graphics g3 = g;
                            this.drawFrame(g3, var31, var30, var29, 0, 0, 0);
                        } else if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                            this.k_oq_a.drawChar(g, var7 ? text.charAt(var12) : chars[var12], var8, var9);
                        }

                        if (this.isUnderlined) {
                            if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                                int var33 = var8 + (this.getCharWidth(var7 ? text.charAt(var12) : chars[var12]) - this.getCharWidth(95) >> 1);
                                if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                    this.k_oq_a.drawChar(g, '_', var33, var9);
                                }
                            } else {
                                int glyph2 = this.getGlyph(95);
                                int var35 = var8 + (this.getCharWidth(var13) - this.getCharWidth(glyph2) >> 1);
                                int var36 = var9;
                                int var37 = var35;
                                int var38 = glyph2;
                                Graphics g4 = g;
                                this.drawFrame(g4, var38, var37, var36, 0, 0, 0);
                            }
                        }

                        if (this.isBold) {
                            var8++;
                            if (!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) {
                                int var40 = var9;
                                int var41 = var8;
                                int var42 = var13;
                                Graphics g5 = g;
                                this.drawFrame(g5, var42, var41, var40, 0, 0, 0);
                            } else if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                this.k_oq_a.drawChar(g, var7 ? text.charAt(var12) : chars[var12], var8, var9);
                            }
                        }

                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                            var8 += this.getCharWidth(var7 ? text.charAt(var12) : chars[var12]) + this.getCharSpacing();
                        } else {
                            var8 += this.getCharWidth(var13) + this.getCharSpacing();
                        }
                    } else if (DeviceConfig.useFrameBoundsForCharWidth) {
                        if (this.isUnderlined && DeviceConfig.useFrameBoundsForCharWidth) {
                            if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                                int var44 = var8 + (this.getSpaceWidth() - this.getCharWidth(95) >> 1);
                                if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                    this.k_oq_a.drawChar(g, '_', var44, var9);
                                }
                            } else {
                                int var45 = this.charMap[95] & 255;
                                int var46 = var8 + (this.getSpaceWidth() - this.getCharWidth(var45) >> 1);
                                this.drawFrame(g, var45, var46, var9, 0, 0, 0);
                            }
                        }

                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                            if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                this.k_oq_a.drawChar(g, var7 ? text.charAt(var12) : chars[var12], var8, var9);
                            }

                            var8 += this.getCharWidth(var7 ? text.charAt(var12) : chars[var12]) + this.getCharSpacing();
                        } else {
                            this.drawFrame(g, var13, var8, var9, 0, 0, 0);
                            var8 = var8 + this.getCharWidth(var13) + this.getCharSpacing();
                        }
                    } else {
                        if (this.isUnderlined) {
                            int var47 = this.charMap[95] & 255;
                            if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                                int var48 = var8 + (this.getCharWidth(var13) - this.getCharWidth(var7 ? text.charAt(var12) : chars[var12]) >> 1);
                                if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                                    this.k_oq_a.drawChar(g, '_', var48, var9);
                                }
                            } else {
                                int var49 = var8 + (this.getCharWidth(var13) - this.getCharWidth(var47) >> 1);
                                this.drawFrameModule(g, 0, var47, var49, var9, 0, 0, 0);
                            }
                        }

                        if (!DeviceConfig.useBitmapFontDelegate || !this.k_z_k) {
                            this.drawFrameModule(g, 0, var13, var8, var9, 0, 0, 0);
                        } else if (var9 >= this.k_i_W && var9 <= this.k_i_X) {
                            this.k_oq_a.drawChar(g, var7 ? text.charAt(var12) : chars[var12], var8, var9);
                        }

                        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
                            var8 += this.getCharWidth(var7 ? text.charAt(var12) : chars[var12]) + this.getCharSpacing();
                        } else {
                            var8 += this.getCharWidth(var13) + this.getCharSpacing();
                        }
                    }
                }
            }

            if (var6) {
                this.currentPalette = k_i_m;
            }
        }
    }

    private final int getCharWidth(int var0) {
        if (DeviceConfig.useBitmapFontDelegate && this.k_z_k) {
            return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0
                ? this.k_oq_a.getCharWidth((char)var0) * this.fontScale >> 8
                : this.k_oq_a.getCharWidth((char)var0);
        }

        if (DeviceConfig.useFrameBasedFont) {
            return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0
                ? this.getFrameModuleOffsetX(var0, 0) * this.fontScale >> 8
                : this.getFrameModuleOffsetX(var0, 0);
        }

        if (DeviceConfig.useFrameBoundsForCharWidth) {
            this.getFrameBounds(this.boundsScratch, var0, 0, 0, 0);
            return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0
                ? (this.boundsScratch[2] - this.boundsScratch[0]) * this.fontScale >> 8
                : this.boundsScratch[2] - this.boundsScratch[0];
        }

        int var1;
        if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            var1 = this.frameModulePacked[var0 << 2] & 255;
        } else if (DeviceConfig.useShortModuleIds || DeviceConfig.useShortModuleIdsPerSprite && (this.featureFlags & 1048576) != 0) {
            var1 = this.frameModuleModuleIdShort[var0];
        } else {
            var1 = this.frameModuleModuleId[var0] & 255;
        }

        if (var1 >= this.moduleCount) {
            return 0;
        } else if (DeviceConfig.maybeUsePackedFrameModuleRecords) {
            return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0
                ? (this.getModuleWidth(var1) - this.frameModulePacked[(var0 << 2) + 1]) * this.fontScale >> 8
                : this.getModuleWidth(var1) - this.frameModulePacked[(var0 << 2) + 1];
        } else {
            return DeviceConfig.hasScaleAlphaEffect && this.fontScale >= 0
                ? (this.getModuleWidth(var1) - this.frameModuleOffsetXAt(var0)) * this.fontScale >> 8
                : this.getModuleWidth(var1) - this.frameModuleOffsetXAt(var0);
        }
    }

    final void setCurrentPalette(int var0) {
        if (var0 < this.paletteCount && var0 >= 0) {
            this.currentPalette = var0;
            if (DeviceConfig.useBitmapFontDelegate && this.k_z_k && this.k_oq_a != null) {
                if (this.bitmapFontPalettes != null) {
                    if (var0 * 2 + 1 < this.bitmapFontPalettes.length) {
                        this.k_oq_a.styleId = this.currentPalette;
                        this.k_oq_a.setTextColor(this.bitmapFontPalettes[var0 * 2]);
                        this.k_oq_a.setSecondColor(this.bitmapFontPalettes[var0 * 2 + 1]);
                        return;
                    }

                    if (DeviceConfig.printDebugMessages) {
                        System.out
                            .println(
                                "ERROR: SetCurrentPalette() set the "
                                    + var0
                                    + " palette but you only have "
                                    + (this.bitmapFontPalettes.length >> 1)
                                    + "palette. Please modify your palette array by SetBitmapFontPalette()"
                            );
                        return;
                    }
                } else if (DeviceConfig.printDebugMessages) {
                    System.out.println("ERROR: Not call SetBitmapFontPalette() yet (m_aiBitmapFontPal == null)");
                }
            }
        }
    }

    static int[] applyPaletteEffect(int var0, int[] ints) {
        int[] ints2 = new int[ints.length];
        return applyPaletteEffectImpl(var0, ints, ints2);
    }

    final int[] applyPaletteEffectInto(int var0, int[] ints, int var2) {
        return applyPaletteEffectImpl(var0, ints, (int[])this.getPalette(var2));
    }

    private static int[] applyPaletteEffectImpl(int var0, int[] ints, int[] ints2) {
        if (var0 < 0) {
            return ints;
        }

        if (var0 == 0) {
            return null;
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 2) != 0 && var0 == 1) {
            for (int var3 = 0; var3 < ints.length; var3++) {
                ints2[var3] = (ints[var3] | 16724736) & -256;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 4) != 0 && var0 == 2) {
            for (int var4 = 0; var4 < ints.length; var4++) {
                ints2[var4] = (ints[var4] | 13311) & -16711681;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 8) != 0 && var0 == 3) {
            for (int var5 = 0; var5 < ints.length; var5++) {
                ints2[var5] = (ints[var5] | 0) & -16711936;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 16) != 0 && var0 == 4) {
            for (int var6 = 0; var6 < ints.length; var6++) {
                int var7 = (ints[var6] & 0xFF0000) >> 16;
                int var8 = (ints[var6] & 0xFF00) >> 8;
                int var9 = ints[var6] & 0xFF;
                var7 = (var7 + var8 + var9) / 3 & 0xFF;
                ints2[var6] = ints[var6] & 0xFF000000 | var7 << 16 | var7 << 8 | var7;
            }
        }

        if ((DeviceConfig.enabledPaletteEffectMask & 32) != 0 && var0 == 5) {
            for (int var10 = 0; var10 < ints.length; var10++) {
                int var11 = ints[var10] & 0xFF000000;
                int var12 = (ints[var10] & 16515072) >> 2;
                int var13 = (ints[var10] & 64512) >> 2;
                int var14 = (ints[var10] & 252) >> 2;
                ints2[var10] = var11 | var12 | var13 | var14;
            }
        }

        return ints2;
    }

    final void setPaletteAlpha(int var0, int var1) {
        this.setPaletteAlphaImpl(var0, var1, this.hasTransparentColors, this.hasTranslucentColors);
    }

    private void setPaletteAlphaImpl(int var0, int var1, boolean var2, boolean var3) {
        if (DeviceConfig.useShortPixelBuffer) {
            int var4 = this.palettesArgb4444[var0].length;
            if (var3) {
                for (int var5 = var4 - 1; var5 >= 0; var5--) {
                    int var6 = ((this.palettesArgb4444[var0][var5] >> 12 & 15) * var1 >> 8 & 15) << 12;
                    this.palettesArgb4444[var0][var5] = (short)(var6 | this.palettesArgb4444[var0][var5] & 4095);
                }
            } else {
                if (!var2) {
                    var1 = (var1 >> 4 & 15) << 12;

                    for (int var7 = var4 - 1; var7 >= 0; var7--) {
                        this.palettesArgb4444[var0][var7] = (short)(var1 | this.palettes[var0][var7] & 16777215);
                    }

                    return;
                }

                var1 = (var1 >> 4 & 15) << 12;

                for (int var8 = var4 - 1; var8 >= 0; var8--) {
                    if ((this.palettesArgb4444[var0][var8] & 4095) != 3855 && this.palettesArgb4444[var0][var8] >> 12 != 0) {
                        this.palettesArgb4444[var0][var8] = (short)(var1 | this.palettesArgb4444[var0][var8] & 4095);
                    }
                }
            }
        } else {
            int var9 = this.palettes[var0].length;
            if (var3) {
                for (int var10 = var9 - 1; var10 >= 0; var10--) {
                    int var11 = ((this.palettes[var0][var10] >> 24 & 0xFF) * var1 >> 8 & 0xFF) << 24;
                    this.palettes[var0][var10] = var11 | this.palettes[var0][var10] & 16777215;
                }

                return;
            }

            if (var2) {
                var1 = (var1 & 0xFF) << 24;

                for (int var12 = var9 - 1; var12 >= 0; var12--) {
                    if ((this.palettes[var0][var12] & 16777215) != 16711935 && this.palettes[var0][var12] >> 24 != 0) {
                        this.palettes[var0][var12] = var1 | this.palettes[var0][var12] & 16777215;
                    }
                }

                return;
            }

            var1 = (var1 & 0xFF) << 24;

            for (int var13 = var9 - 1; var13 >= 0; var13--) {
                this.palettes[var0][var13] = var1 | this.palettes[var0][var13] & 16777215;
            }
        }
    }

    final void copyAlphaFromPalette(int var0, int var1) {
        this.hasTransparentColors = true;
        this.hasTranslucentColors = true;
        if (DeviceConfig.useShortPixelBuffer) {
            for (int var2 = 0; var2 < this.palettesArgb4444[var0].length; var2++) {
                if ((this.palettesArgb4444[var0][var2] & 4095) != 3855 && this.palettesArgb4444[var0][var2] >> 12 != 0) {
                    this.palettesArgb4444[var0][var2] = (short)(this.palettesArgb4444[var0][var2] & 4095);
                    this.palettesArgb4444[var0][var2] = (short)(this.palettesArgb4444[var0][var2] | (this.palettesArgb4444[var1][var2] & 3840) << 4);
                }
            }
        } else {
            for (int var3 = 0; var3 < this.palettes[var0].length; var3++) {
                if ((this.palettes[var0][var3] & 16777215) != 16711935 && this.palettes[var0][var3] >> 24 != 0) {
                    this.palettes[var0][var3] = this.palettes[var0][var3] & 16777215;
                    this.palettes[var0][var3] = this.palettes[var0][var3] | (this.palettes[var1][var3] & 0xFF0000) << 8;
                }
            }
        }
    }

    final boolean copyPaletteWithAlpha(int var0, int var1, int var2) {
        return this.copyPaletteWithAlphaImpl(var0, var1, var2, this.hasTransparentColors, this.hasTranslucentColors);
    }

    private boolean copyPaletteWithAlphaImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        if (DeviceConfig.useShortPixelBuffer) {
            return false;
        }

        boolean var5 = false;
        int[] ints = this.palettes[var0];
        int[] ints2 = this.palettes[var1];
        if (var4) {
            int paletteColorCount2 = this.paletteColorCount;

            while (--paletteColorCount2 >= 0) {
                if ((ints[paletteColorCount2] & 16777215) == 16711935) {
                    var5 = true;
                    ints2[paletteColorCount2] = 16711935;
                } else {
                    int var9;
                    if ((var9 = ((ints[paletteColorCount2] & 0xFF000000) >> 24 & 0xFF) * var2 >> 8) != 255) {
                        var5 = true;
                    }

                    ints2[paletteColorCount2] = var9 << 24 | ints[paletteColorCount2] & 16777215;
                }
            }
        } else if (var3) {
            int var10 = var2 << 24;
            int paletteColorCount3 = this.paletteColorCount;

            while (--paletteColorCount3 >= 0) {
                if ((ints[paletteColorCount3] & 16777215) == 16711935) {
                    var5 = true;
                    ints2[paletteColorCount3] = 16711935;
                } else {
                    ints2[paletteColorCount3] = var10 | ints[paletteColorCount3] & 16777215;
                }
            }
        } else {
            int var12 = var2 << 24;
            int paletteColorCount4 = this.paletteColorCount;

            while (--paletteColorCount4 >= 0) {
                ints2[paletteColorCount4] = var12 | ints[paletteColorCount4] & 16777215;
            }
        }

        return var5 || this.hasTransparentColors;
    }

    private void initUsageMasks(boolean var0, int var1) {
        if (DeviceConfig.useModuleUsageMasks && DeviceConfig.recordModuleVariantUsage) {
            if (var1 != 0) {
                this.moduleUsageMask = new byte[this.moduleCount];

                for (int var2 = 0; var2 < this.moduleCount; var2++) {
                    this.moduleUsageMask[var2] = (byte)var1;
                }
            }

            int var3;
            if ((var3 = this.getFrameCount()) == 0) {
                return;
            }

            drawMode = 3;
            int var4 = 0;
            if (DeviceConfig.useShortAnimationFrameCount || DeviceConfig.useShortAnimationFrameCountPerSprite && (this.featureFlags & 524288) != 0) {
                var4 = this.animationFrameCountShort == null ? 0 : this.animationFrameCountShort.length;
            } else {
                var4 = this.animationFrameCount == null ? 0 : this.animationFrameCount.length;
            }

            if (DeviceConfig.hasModuleRemapTables) {
                int remapTable = this.getRemapTable();

                for (int var6 = -1; var6 < DeviceConfig.maxModuleRemapTables; var6++) {
                    if (var6 < 0 || this.moduleRemapTables[var6] != null) {
                        this.setRemapTable(var6);
                        if (var0) {
                            for (int var7 = 0; var7 < var3; var7++) {
                                int var8 = var7;
                                this.drawFrame(null, var8, 0, 0, 0, 0, 0);
                            }
                        }

                        for (int var9 = 0; var9 < var4; var9++) {
                            int animationFrameCount2 = this.getAnimationFrameCount(var9);

                            for (int var11 = 0; var11 < animationFrameCount2; var11++) {
                                int var12 = var11;
                                int var13 = var9;
                                this.drawAnimationFrame(null, var13, var12, 0, 0, 0, 0, 0);
                            }
                        }
                    }
                }

                this.setRemapTable(remapTable);
            } else {
                if (var0) {
                    for (int var14 = 0; var14 < var3; var14++) {
                        int var15 = var14;
                        this.drawFrame(null, var15, 0, 0, 0, 0, 0);
                    }
                }

                for (int var16 = 0; var16 < var4; var16++) {
                    int animationFrameCount3 = this.getAnimationFrameCount(var16);

                    for (int var18 = 0; var18 < animationFrameCount3; var18++) {
                        int var19 = var18;
                        int var20 = var16;
                        this.drawAnimationFrame(null, var20, var19, 0, 0, 0, 0, 0);
                    }
                }
            }

            drawMode = 0;
        }
    }

    private boolean shouldDrawImage(Object obj, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (obj == null) {
            return false;
        }

        if (DeviceConfig.supportsDrawCommandRecording) {
            if (drawMode == 0) {
                return true;
            }

            if (drawMode == 2) {
                this.recordedImages[recordedBatchIndex][recordedCommandIndex] = obj;
                this.recordedX[recordedBatchIndex][recordedCommandIndex] = (short)var1;
                this.recordedY[recordedBatchIndex][recordedCommandIndex] = (short)var2;
                this.recordedWidth[recordedBatchIndex][recordedCommandIndex] = (short)var3;
                this.recordedHeight[recordedBatchIndex][recordedCommandIndex] = (short)var4;
                this.recordedTransform[recordedBatchIndex][recordedCommandIndex] = var5;
                if (!DeviceConfig.hasPaletteSprites) {
                    this.recordedSourceX[recordedBatchIndex][recordedCommandIndex] = (short)var6;
                    this.recordedSourceY[recordedBatchIndex][recordedCommandIndex] = (short)var7;
                }

                recordedCommandIndex++;
                return false;
            } else {
                return false;
            }
        } else {
            return true;
        }
    }

    private static int copyStrided(byte[] bytes, int var1, byte[] bytes2, int var3, int var4, int var5) {
        for (int var6 = 0; var6 < var3; var6++) {
            bytes2[var6 * var5 + var4] = bytes[var1++];
        }

        return var1;
    }

    private static int readShortArray(byte[] bytes, int var1, short[] shorts, int var3, int var4, boolean var5) {
        for (int var6 = 0; var6 < var4; var6++) {
            shorts[var6 + var3] = var5 ? bytes[var1++] : (short)((bytes[var1++] & 255) + ((bytes[var1++] & 255) << 8));
        }

        return var1;
    }

    static final int[] transformPixels(int[] ints, int var1, int var2, int var3) {
        if ((var3 & 7) == 0) {
            return ints;
        }

        int[] transformTarget = getTransformTarget(ints, var1, var2);
        int var5 = 0;
        int var6 = 0;
        switch (var3 & 7) {
            case 1:
                var5 = var1 * var2;
                var6 = var1 * (var2 - 1);

                for (int var7 = var2; --var7 >= 0; var6 -= var1 << 1) {
                    for (int var8 = var1; --var8 >= 0; transformTarget[var5] = ints[var6++]) {
                        var5--;
                    }
                }
                break;
            case 2:
                var5 = (var2 - 1) * var1;

                for (int var9 = var2; --var9 >= 0; var6 += var1) {
                    System.arraycopy(ints, var6, transformTarget, var5, var1);
                    var5 -= var1;
                }
                break;
            case 3:
                var6 = var1 * var2 - 1;

                while (var6 >= 0) {
                    transformTarget[var5++] = ints[var6--];
                }
                break;
            case 4:
                var5 = var1 * var2;
                int var10 = var2;

                while (--var10 >= 0) {
                    var6 = var10;

                    for (int var11 = var1; --var11 >= 0; var6 += var2) {
                        transformTarget[--var5] = ints[var6];
                    }
                }
                break;
            case 5:
                var5 = var1 * var2;
                int var12 = var2;

                while (--var12 >= 0) {
                    var6 = var2 - 1 - var12;

                    for (int var13 = var1; --var13 >= 0; var6 += var2) {
                        transformTarget[--var5] = ints[var6];
                    }
                }
                break;
            case 6:
                int var14 = (var5 = var1 * var2) - 1;
                int var15 = var2;

                while (--var15 >= 0) {
                    var6 = var14--;

                    for (int var16 = var1; --var16 >= 0; var6 -= var2) {
                        transformTarget[--var5] = ints[var6];
                    }
                }
                break;
            case 7:
                int var17 = (var5 = var1 * var2) - var2;
                int var18 = var2;

                while (--var18 >= 0) {
                    var6 = var17++;

                    for (int var19 = var1; --var19 >= 0; var6 -= var2) {
                        transformTarget[--var5] = ints[var6];
                    }
                }
        }

        return transformTarget;
    }

    static final int[] getTransformTarget(int[] ints, int var1, int var2) {
        int[] ints2 = null;
        if (DeviceConfig.allocateTransformBuffersPerCall) {
            if ((ints2 = getSharedDecodeBuffer(null)) == ints) {
                ints2 = new int[var1 * var2];
            }
        } else {
            ints2 = getSharedDecodeBuffer(ints);
        }

        return ints2;
    }

    AnimatedSprite() {
        this.charMap = defaultCharMap;
        this.fontScale = -1;
        this.boundsScratch = new int[4];
    }

    static {
        byte[] bytes = new byte[]{73, 69, 78, 68};
        bytes = new byte[]{8, 6, 0, 0, 0};
        initCrcTable();
    }
}
