//#if !CFG_skipNotifyDestroyedOnExit
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class BitmapFont {
    public int instanceId;
    public int glyphHeight;
    public int textColor;
    public int secondColor;
    public int spaceWidth;
    public boolean hasSecondColor;
    private String characterSet;
    private int[] glyphBuffer;
    private byte[] glyphWidths;
    private byte[] glyphBitmaps;
    private int[] glyphOffsets;
    private int pixelsPerByteShift;
    private int pixelInByteMask;
    private int pixelValueMask;
    private int bitsPerPixelShift;
    private boolean isLoaded = false;
    public int styleId;
    public static int glyphCacheSize = 0;
    public static int glyphCacheNext;
    public static Image[] glyphCacheImages;
    public static String glyphCacheChars;
    public static int[] glyphCacheKeys;
    private static int instanceCounter = 0;

    public BitmapFont() {
        instanceCounter++;
        this.instanceId = instanceCounter;
    }

    public final void setTextColor(int var0) {
        this.textColor = var0 | 0xFF000000;
    }

    public final void setSecondColor(int var0) {
        this.hasSecondColor = true;
        this.secondColor = var0 | 0xFF000000;
    }

    public final int drawChar(Graphics var0, char var1, int var2, int var3) {
        if (var1 == ' ') {
            return this.spaceWidth;
        } else if (var1 == '|') {
            return 0;
        } else if (DeviceConfig.useGlyphCache && glyphCacheSize > 0 && this.styleId >= 0) {
            return this.drawCharCached(var0, var1, var2, var3);
        } else {
            return DeviceConfig.drawRgbViaImage ? this.drawCharPixelByPixel(var0, var1, var2, var3) : this.drawCharAsRgb(var0, var1, var2, var3);
        }
    }

    private int drawCharCached(Graphics var0, char var1, int var2, int var3) {
        if (!this.isLoaded) {
            if (DeviceConfig.printDebugMessages) {
                System.out.println("ERROR: Not load data bitmap font yet");
            }

            return 0;
        } else {
            int var4;
            if ((var4 = this.indexOfChar(var1)) == -1) {
                return 0;
            }

            byte var5 = this.glyphWidths[var4];
            int var6 = glyphCacheChars.indexOf(var1);
            int var7 = this.styleId | this.instanceId << 8;
            if (var6 >= 0 && glyphCacheKeys[var6] != var7) {
                boolean var8 = true;

                while (var6 >= 0 && var6 < glyphCacheSize) {
                    if ((var6 = glyphCacheChars.indexOf(var1, var6)) >= 0) {
                        if (glyphCacheKeys[var6] == var7) {
                            var8 = false;
                            break;
                        }

                        var6++;
                    }
                }

                if (var8) {
                    var6 = -1;
                }
            }

            if (var6 < 0) {
                glyphCacheNext = (glyphCacheNext + 1) % glyphCacheSize;
                StringBuffer var9;
                (var9 = new StringBuffer(glyphCacheChars)).setCharAt(glyphCacheNext, var1);
                glyphCacheChars = var9.toString();
                glyphCacheKeys[glyphCacheNext] = var7;
                this.decodeGlyph(var4, this.glyphBuffer);

                try {
                    glyphCacheImages[glyphCacheNext] = GameEngine.createRgbImage(this.glyphBuffer, var5, this.glyphHeight, true);
                } catch (Exception var10) {
                }

                var0.drawImage(glyphCacheImages[glyphCacheNext], var2, var3, 0);
            } else {
                var0.drawImage(glyphCacheImages[var6], var2, var3, 0);
            }

            return var5;
        }
    }

    private int drawCharAsRgb(Graphics var0, char var1, int var2, int var3) {
        if (!this.isLoaded) {
            if (DeviceConfig.printDebugMessages) {
                System.out.println("ERROR: Not load data bitmap font yet");
            }

            return 0;
        } else {
            int var4;
            if ((var4 = this.indexOfChar(var1)) == -1) {
                return 0;
            }

            this.decodeGlyph(var4, this.glyphBuffer);
            byte var5 = this.glyphWidths[var4];
            int var6 = this.glyphHeight;
            byte var7 = var5;
            int var8 = var3;
            int var9 = var2;
            byte var10 = var5;
            int[] var11 = this.glyphBuffer;
            GameEngine.drawRgb(var0, var11, 0, var10, var9, var8, var7, var6, true, true, 0);
            return var5;
        }
    }

    private int drawCharPixelByPixel(Graphics var0, char var1, int var2, int var3) {
        if (!this.isLoaded) {
            if (DeviceConfig.printDebugMessages) {
                System.out.println("ERROR: Not load data bitmap font yet");
            }

            return 0;
        } else {
            int var4;
            if ((var4 = this.indexOfChar(var1)) == -1) {
                return 0;
            }

            byte var5 = this.glyphWidths[var4];
            int var6 = this.glyphHeight * var5;
            int var7 = 0;
            int var8 = 0;
            int var9 = var2;
            int var10 = var0.getColor();
            var0.setColor(this.textColor);

            for (int var11 = 0; var11 < var6; var11++) {
                var7 = var11 >> this.pixelsPerByteShift;
                var8 = (var11 & this.pixelInByteMask) << this.bitsPerPixelShift;
                int var12 = this.glyphBitmaps[this.glyphOffsets[var4] + var7] >> var8 & this.pixelValueMask;
                if (--var12 == 0) {
                    var0.drawLine(var9, var3, var9, var3);
                } else if (this.hasSecondColor && var12 > 0) {
                    var0.setColor(this.secondColor);
                    var0.drawLine(var9, var3, var9, var3);
                    var0.setColor(this.textColor);
                }

                if (++var9 - var2 >= var5) {
                    var9 = var2;
                    var3++;
                }
            }

            var0.setColor(var10);
            return var5;
        }
    }

    public final int getCharWidth(char var0) {
        if (var0 == ' ') {
            return this.spaceWidth;
        }

        if (var0 == '|') {
            return 0;
        }

        int var1;
        return (var1 = this.indexOfChar(var0)) == -1 ? 0 : this.glyphWidths[var1];
    }

    private int indexOfChar(char var0) {
        return this.characterSet.indexOf(var0);
    }

    private void decodeGlyph(int var0, int[] var1) {
        int var2 = this.glyphHeight * this.glyphWidths[var0];
        int var3 = 0;
        int var4 = 0;
        if (var1 == null) {
            var1 = new int[var2];
        }

        int var5 = var2;

        while (--var5 >= 0) {
            var3 = var5 >> this.pixelsPerByteShift;
            var4 = (var5 & this.pixelInByteMask) << this.bitsPerPixelShift;
            int var6 = this.glyphBitmaps[this.glyphOffsets[var0] + var3] >> var4 & this.pixelValueMask;
            if (--var6 == 0) {
                var1[var5] = this.textColor | 251658240;
            } else if (this.hasSecondColor && var6 > 0) {
                var1[var5] = this.secondColor | 251658240;
            } else {
                var1[var5] = 0;
            }
        }
    }
}

//#endif