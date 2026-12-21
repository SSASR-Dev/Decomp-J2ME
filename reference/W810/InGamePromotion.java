import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class InGamePromotion implements Runnable, CommandListener {
    public static String classVersion = "2.1";
    public static String signatureString = "IGP-Signature=" + classVersion;
    private static String dataFileVersion = "";
    private static int unusedInt = 0;
    public static String pendingUrl;
    private static Font loadingFont;
    private static int buttonFillColor = 13568256;
    private static int softKeyMarginLeft = 2;
    private static int softKeyMarginRight = 2;
    private static int topMargin;
    private static int buttonCenterYMiddle;
    private static int buttonCenterYBottom;
    private static int letterSpacing = 0;
    private static boolean[] maybeOperatorOnlyFlags = new boolean[1];
    private static int[] maybeOperatorOnlyEntryIds = new int[1];
    private static int releaseDataStepId;
    public static int negativeEntryIdCounter = -1;
    public static int lastEntryIdCounter = 8;
    private static int promoPageIndex;
    private static int whatsNewPageIndex;
    private static int bestSellersPageIndex;
    private static int operatorPageIndex;
    private static int landingPageIndex;
    private static int landingHeadingTextId;
    private static int landingBodyTextId;
    private static int defaultButtonTextId;
    private static int promoButtonTextId;
    private static int maybeWrappedTextIdU;
    private static int unusedTextIdV;
    private static int okCommandTextId;
    private static int backCommandTextId;
    private static int maybeWrappedTextIdY;
    private static int unusedTextIdZ;
    private static int unusedTextIdA;
    private static int unusedTextIdB;
    private static int confirmDialogTextId;
    private static int whatsNewFirstTextId;
    private static int whatsNewLastTextId;
    private static int bestSellersFirstTextId;
    private static int bestSellersLastTextId;
    private static int unusedTextIdH;
    private static int loadingTextId;
    private static int uiImageCount = 14;
    private static int dataEntryCount;
    private static int[] dataOffsets;
    private static byte[][] maybeCachedEntries;
    private static int readPosition;
    private static byte[] glyphTable;
    private static int fontLineHeight;
    private static int glyphFieldX = 0;
    private static int glyphFieldY = 1;
    private static int glyphFieldWidth = 2;
    private static int glyphFieldHeight = 3;
    private static Image[] fontImages;
    private static int fontColorIndex;
    private static int[] lineWidths;
    private static int textBlockHeight;
    private static int textBlockWidth;
    private static boolean measureOnly;
    private static final String[] LIST_URL_PROPERTY_KEYS = new String[]{"URL-WN", "URL-BS", "URL"};
    private static String urlTemplate;
    private static boolean isRedirectTemplate;
    private static boolean hasUrlTemplate;
    public static String[] languageCodes = new String[0];
    private static String[] whatsNewKeys;
    private static String[] bestSellerKeys;
    private static String[] categoryKeys;
    private static int promoCount;
    private static int pageCount;
    private static String[] texts;
    private static short[] textOffsets;
    private static int arrowFlashTicks;
    private static boolean isLeftArrowFlashing;
    private static boolean isRightArrowFlashing;
    static MIDlet midlet;
    private static Canvas canvas;
    private static String maybePendingConfirmUrl;
    private static boolean useCommandSoftKeys = false;
    private static CommandListener hostCommandListener = null;
    public static InGamePromotion instance = null;
    private static boolean isActive = false;
    private static String unusedString = null;
    private static boolean isIgpAvailable = false;
    private static boolean maybeFinishOnDone = false;
    private static int state;
    private static int currentKey;
    private static int currentPage;
    private static int savedState;
    private static int loadStep;
    private static int loadStepCount;
    private static Image[] uiImages;
    private static Image[] pageImages;
    private static Image promoBadgeImage;
    private static Image operatorTextImage;
    private static Image overrideUiImage9;
    private static Image overrideUiImage8;
    private static Image overrideUiImage12;
    private static Image overrideUiImage13;
    private static Image overrideUiImage4;
    private static Image overrideUiImage6;
    private static Image overrideUiImage5;
    private static Image overrideUiImage7;
    private static Image[] unusedPromoImages;
    private static Image overrideUiImage10;
    private static Image backgroundImage;
    private static Image[][] listIcons;
    private static String[][] listUrls;
    private static int[][] listItemIndices;
    private static int[][] listItemTextIds;
    private static int[] listItemCounts;
    private static int currentList;
    private static int listItemCount;
    private static int visibleRowCount;
    private static int firstVisibleRow;
    private static int selectedItem;
    private static int selectedRow;
    private static int listX;
    private static int selectionY;
    private static int listWidth;
    private static int rowHeight;
    private static int availablePageCount = -1;
    private static String[] pageUrls;
    private static int[] pageKinds;
    private static boolean[] isPageAvailable;
    private static int promoLinkCounter = 0;
    private static int captionTextId;
    private static boolean hasButton;
    private static byte softKeyVisibleMask;
    private static byte unusedByte;
    private static boolean isListPage;
    private static int currentButtonTextId;
    private static int buttonWidth;
    private static int buttonHeight;
    private static int buttonX;
    private static int buttonY;
    private static int languageIndex;
    private static String promoText;
    private static String loadingMessage;
    private static String operatorUrl = "";
    private static int screenWidth;
    private static int screenHeight;
    private static int screenCenterX;
    private static int screenCenterY;
    private static Command okCommand;
    private static Command backCommand;
    private static int heldKey = 0;
    private static boolean unusedFlagL = false;
    private static boolean maybeIsFireReleased = false;
    private static int unusedIntB = -1;
    private static int unusedIntC = -1;
    private static Hashtable unusedTable = new Hashtable();
    private static boolean maybeIsHeadlessMode = false;
    private static int glyphRecordExtraBytes = 0;
    private static short[] lineBreakBuffer = new short[50];

    private static boolean openDataTable() {
        releaseDataTable();

        try {
            InputStream in = null;
            dataEntryCount = (in = openResource("/dataIGP")).read() & 0xFF;
            dataEntryCount = dataEntryCount + ((in.read() & 0xFF) << 8);
            dataOffsets = new int[dataEntryCount];

            for (int var1 = 0; var1 < dataEntryCount; var1++) {
                dataOffsets[var1] = in.read() & 0xFF;
                dataOffsets[var1] = dataOffsets[var1] + ((in.read() & 0xFF) << 8);
                dataOffsets[var1] = dataOffsets[var1] + ((in.read() & 0xFF) << 16);
                dataOffsets[var1] = dataOffsets[var1] + ((in.read() & 0xFF) << 24);
            }

            in.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void releaseDataTable() {
        dataOffsets = null;
        maybeCachedEntries = (byte[][])null;
        dataEntryCount = 0;
        System.gc();
    }

    private static byte[] readDataEntry(int var0) {
        if (var0 >= 0 && var0 < dataEntryCount - 1) {
            int var1;
            if ((var1 = dataOffsets[var0 + 1] - dataOffsets[var0]) == 0) {
                return null;
            }

            if (maybeCachedEntries != null) {
                return maybeCachedEntries[var0];
            }

            byte[] bytes = null;

            try {
                InputStream in = null;
                (in = openResource("/dataIGP")).skip(2 + 4 * dataEntryCount + dataOffsets[var0]);
                int var4 = (bytes = new byte[var1]).length;

                while (var4 > 0) {
                    var4 -= in.read(bytes);
                }

                in.close();
            } catch (Exception e) {
            }

            return bytes;
        } else {
            return null;
        }
    }

    private static int readU16(byte[] bytes) {
        return (bytes[readPosition++] & 0xFF) + ((bytes[readPosition++] & 0xFF) << 8);
    }

    private static byte[] readBlock(byte[] bytes) {
        int var1;
        byte[] bytes2 = new byte[var1 = readU16(bytes)];
        System.arraycopy(bytes, readPosition, bytes2, 0, var1);
        readPosition += var1;
        return bytes2;
    }

    private static Image readImage(byte[] bytes) {
        byte[] bytes2;
        return Image.createImage(bytes2 = readBlock(bytes), 0, bytes2.length);
    }

    private static Image createImage(byte[] bytes, int var1, int var2) {
        return Image.createImage(bytes, var1, var2);
    }

    private static String getText(int var0) {
        return "" + texts[var0];
    }

    private static int getGlyphField(int var0, int var1) {
        if (glyphRecordExtraBytes != 0) {
            if (var1 != glyphFieldX && var1 != glyphFieldY) {
                return glyphTable[var0 * 6 + var1] & 0xFF;
            }

            int var2 = glyphTable[var0 * 6 + var1] & 255;
            int var3 = glyphTable[var0 * 6 + var1 + 1] & 255;
            int var4 = 0;
            return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
        } else {
            return glyphTable[(var0 << 2) + var1] & 0xFF;
        }
    }

    private static void drawTextById(int var0, Graphics g, int var2, int var3, int var4) {
        drawString(getText(var0), g, screenWidth, var2, var3, var4);
    }

    private static void drawString(String text, Graphics g, int var2, int var3, int var4, int var5) {
        drawBitmapText(text, g, var3, var4, var5);
    }

    private static void drawBitmapText(String text, Graphics g, int var2, int var3, int var4) {
        String text2 = text;
        lineWidths[0] = 0;
        textBlockWidth = 0;
        int var6 = 0;
        boolean var7 = false;
        boolean var8 = false;
        int var9 = text2.length();
        byte var10 = 0;
        if (screenWidth <= 176 && pageKinds[currentPage] == 4) {
            var10 = (byte)(var10 + 2);
        }

        for (int var11 = 0; var11 < var9; var11++) {
            char var12;
            label101:
            if ((var12 = text2.charAt(var11)) != '\n' || var6 >= 10) {
                if (var12 == '\\') {
                    if (text2.charAt(++var11) == 'N') {
                        break label101;
                    }
                }

                if (var12 != 0 && var12 != 1) {
                    lineWidths[var6] = lineWidths[var6] + getGlyphField(var12, glyphFieldWidth) + letterSpacing;
                }
                continue;
            }

            lineWidths[var6] = lineWidths[var6] - letterSpacing;
            if (lineWidths[var6] > textBlockWidth) {
                textBlockWidth = lineWidths[var6];
            }

            lineWidths[++var6] = 0;
        }

        lineWidths[var6] = lineWidths[var6] - letterSpacing;
        if (lineWidths[var6] > textBlockWidth) {
            textBlockWidth = lineWidths[var6];
        }

        textBlockHeight = (var6 + 1) * fontLineHeight + var6 * (0 + var10);
        if (measureOnly) {
            measureOnly = false;
        } else {
            var3 += (0 + var10) * var6 / 2;
            var6 = 0;
            if ((var4 & 32) != 0) {
                var3 -= textBlockHeight;
            } else if ((var4 & 2) != 0) {
                var3 -= textBlockHeight >> 1;
            }

            int var13 = var2;
            var7 = true;
            var8 = false;
            setClipClamped(g, 0, 0, screenWidth, screenHeight);

            for (int var14 = 0; var14 < var9; var14++) {
                char var15 = text2.charAt(var14);
                if (var7) {
                    var13 = var2;
                    if ((var4 & 8) != 0) {
                        var13 -= lineWidths[var6];
                    } else if ((var4 & 1) != 0) {
                        var13 -= lineWidths[var6] >> 1;
                    }

                    var7 = false;
                }

                label82:
                if (var15 != '\n' || var6 >= 10) {
                    if (var15 == '\\') {
                        if (text2.charAt(++var14) == 'N') {
                            break label82;
                        }
                    }

                    if (var8) {
                        var8 = false;
                        char var16;
                        if ((var16 = text2.charAt(var14 - 2)) == ' ') {
                            var13 -= getGlyphField(var16, glyphFieldWidth) + letterSpacing >> 1;
                        }

                        if (var15 == ' ') {
                            var13 += getGlyphField(var15, glyphFieldWidth) + letterSpacing >> 1;
                            continue;
                        }
                    }

                    setClipClamped(g, var13, var3, getGlyphField(var15, glyphFieldWidth), getGlyphField(var15, glyphFieldHeight));
                    drawGlyph(
                        g,
                        fontImages[fontColorIndex],
                        getGlyphField(var15, glyphFieldX),
                        getGlyphField(var15, glyphFieldY),
                        getGlyphField(var15, glyphFieldWidth),
                        getGlyphField(var15, glyphFieldHeight),
                        var13,
                        var3
                    );
                    var13 += getGlyphField(var15, glyphFieldWidth) + letterSpacing;
                    continue;
                }

                var3 += fontLineHeight + 0 + var10 - 1;
                var6++;
                var7 = true;
                var8 = true;
            }

            setClipClamped(g, 0, 0, screenWidth, screenHeight);
            fontColorIndex = 1;
        }
    }

    public static void initialize(MIDlet var0, Canvas canvas2, int var2, int var3) {
        initializeWithListener(var0, canvas2, var2, var3, null);
    }

    private static void initializeWithListener(MIDlet var0, Canvas canvas2, int var2, int var3, CommandListener var4) {
        new StringBuffer()
            .append("initialize(midlet = ")
            .append(var0)
            .append(", game = ")
            .append(canvas2)
            .append(", screenWidth = ")
            .append(var2)
            .append(", screenHeight = ")
            .append(var3)
            .append(", cmdListener = ")
            .append(var4)
            .append(")");
        screenWidth = var2;
        screenHeight = var3;
        screenCenterX = screenWidth >> 1;
        screenCenterY = screenHeight >> 1;
        topMargin = screenHeight * 5 / 100;
        buttonCenterYMiddle = screenHeight / 2;
        buttonCenterYBottom = screenHeight * 93 / 100;
        if (2 > screenWidth) {
            softKeyMarginLeft = 2;
        }

        if (2 > screenWidth) {
            softKeyMarginRight = 2;
        }

        if (midlet == null && canvas2 != null) {
            if (var4 != null) {
                useCommandSoftKeys = true;
                if (instance == null) {
                    instance = new InGamePromotion();
                }

                hostCommandListener = var4;
            }

            midlet = var0;
            canvas = canvas2;
            loadConfiguration();
            String signatureString2 = signatureString;
            new StringBuffer().append(signatureString2).append("");
        }
    }

    private static boolean isValueUsable(String text, int var1) {
        if (text == null) {
            return (var1 & 1) == 0;
        }

        text = text.trim();
        return ((var1 & 1) == 0 || text.length() != 0)
            && ((var1 & 2) == 0 || text.toUpperCase().compareTo("DEL") != 0)
            && ((var1 & 4) == 0 || text.toUpperCase().compareTo("NO") != 0 && text.toUpperCase().compareTo("0") != 0);
    }

    private static String resolveTemplateUrl(String text, String text2, String text3) {
        String text4 = "";

        try {
            if (text3 != null && text != null && text2 != null) {
                int var4 = text.indexOf(text2 + "=");
                text3 = text3.trim();
                if (var4 >= 0 && text3.length() > 0) {
                    var4 += text2.length() + 1;
                    int var5;
                    if ((var5 = text.indexOf(";", var4)) < 0) {
                        var5 = text.length();
                    }

                    if ((text4 = text.substring(var4, var5).trim()).length() == 0 || text4.compareTo("0") == 0 || text4.toUpperCase().compareTo("NO") == 0) {
                        text4 = "";
                    } else if (text4.toUpperCase().compareTo("DEL") != 0 && text2.compareTo("OP") != 0) {
                        int var6;
                        if ((var6 = text3.indexOf("XXXX")) >= 0) {
                            text4 = text3.substring(0, var6) + text4 + text3.substring(var6 + "XXXX".length());
                        } else {
                            text4 = text3;
                        }
                    }
                }
            }
        } catch (Exception e) {
            text4 = "";
        }

        return text4;
    }

    private static void registerPage(int var0, String text, int var2, String text2, String text3) {
        try {
            String text4 = null;
            if (hasUrlTemplate) {
                text4 = resolveTemplateUrl(getAppProperty(text2), text, text3);
            } else {
                text4 = getAppProperty("URL-" + text);
            }

            if (isValueUsable(text4, var2) && (text4.toUpperCase().compareTo("NO") != 0 || text4.toUpperCase().compareTo("0") != 0)) {
                isPageAvailable[var0] = true;
                pageUrls[var0] = text4;
                if (isPageAvailable[var0] && var0 != promoPageIndex) {
                    promoLinkCounter++;
                    pageKinds[var0] = 4;
                    if (isRedirectTemplate) {
                        pageUrls[var0] = pageUrls[var0] + "&ctg=SC" + (promoLinkCounter < 10 ? "0" : "") + promoLinkCounter;
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private static void registerItemList(int var0, String[] strings, int var2, String text) {
        int length = strings.length;
        listUrls[var0] = new String[length];
        listItemIndices[var0] = new int[length];
        listItemTextIds[var0] = new int[length];
        int var5 = 0;
        if (!maybeOperatorOnlyFlags[0]) {
            String text2 = "";
            if (hasUrlTemplate) {
                try {
                    text = getAppProperty(text);
                    if (var0 != 2) {
                        text2 = urlTemplate;
                    } else if (operatorUrl.length() > 0 && isRedirectTemplate) {
                        text2 = operatorUrl + "&ctg=XXXX";
                    } else if (operatorUrl.length() > 0) {
                        text2 = operatorUrl;
                    }
                } catch (Exception e) {
                }
            }

            for (int var8 = 0; var8 < strings.length; var8++) {
                try {
                    String text3 = "";
                    if (var0 != 2 && var8 == length - 1) {
                        if (!hasUrlTemplate) {
                            text3 = getAppProperty(LIST_URL_PROPERTY_KEYS[var0]);
                        } else if (operatorUrl.length() > 0) {
                            Object obj = null;
                            text3 = resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), strings[var8], operatorUrl + (isRedirectTemplate ? "&ctg=XXXX" : ""));
                        }
                    } else if (hasUrlTemplate) {
                        if (strings[var8].compareTo("GLDT") == 0) {
                            text3 = resolveTemplateUrl(text, strings[var8], urlTemplate);
                        } else if (strings[var8].compareTo("CATALOG") == 0) {
                            text3 = operatorUrl;
                        } else {
                            text3 = resolveTemplateUrl(text, strings[var8], text2);
                        }
                    } else {
                        text3 = getAppProperty(LIST_URL_PROPERTY_KEYS[var0] + "-" + strings[var8]);
                    }

                    if (isValueUsable(text3, 7)) {
                        listUrls[var0][var5] = text3;
                        listItemIndices[var0][var5++] = var8;
                        int var11 = var2 - (strings.length - 1) + var8;
                        listItemTextIds[var0][var8] = var11;
                    }
                } catch (Exception e2) {
                }
            }

            if (var5 > 0) {
                isPageAvailable[whatsNewPageIndex + var0] = true;
                listItemCounts[var0] = var5;
            }
        }
    }

    private static String[] readStringArray(byte[] bytes) {
        String[] strings = new String[readU16(bytes)];

        for (int var2 = 0; var2 < strings.length; var2++) {
            int var3 = readU16(bytes);
            strings[var2] = new String(bytes, readPosition, var3);
            readPosition += var3;
        }

        return strings;
    }

    private static void assignTextIds(String[] strings) {
        int var1 = (strings.length - 1 > 0 ? strings.length - 1 : 0) + 4;
        landingHeadingTextId = ++var1;
        landingBodyTextId = landingHeadingTextId + 1;
        defaultButtonTextId = landingBodyTextId + 1;
        promoButtonTextId = defaultButtonTextId + 1;
        maybeWrappedTextIdU = promoButtonTextId + 1;
        unusedTextIdV = maybeWrappedTextIdU + 1;
        okCommandTextId = unusedTextIdV + 1;
        backCommandTextId = okCommandTextId + 1;
        maybeWrappedTextIdY = backCommandTextId + 1;
        unusedTextIdZ = maybeWrappedTextIdY + 1;
        unusedTextIdA = unusedTextIdZ + 1;
        unusedTextIdB = unusedTextIdA + 1;
        confirmDialogTextId = unusedTextIdB + 1;
        int confirmDialogTextId2 = confirmDialogTextId;
        if (whatsNewKeys.length > 1) {
            whatsNewFirstTextId = confirmDialogTextId2 + 1;
            whatsNewLastTextId = whatsNewFirstTextId + (whatsNewKeys.length - 1);
        } else {
            whatsNewLastTextId = confirmDialogTextId2 + 1;
        }

        confirmDialogTextId2 = whatsNewLastTextId;
        if (bestSellerKeys.length > 1) {
            bestSellersFirstTextId = confirmDialogTextId2 + 1;
            bestSellersLastTextId = bestSellersFirstTextId + (bestSellerKeys.length - 1);
        } else {
            bestSellersLastTextId = confirmDialogTextId2 + 1;
        }

        confirmDialogTextId2 = bestSellersLastTextId;
        unusedTextIdH = bestSellersLastTextId + 1;
        confirmDialogTextId2 = unusedTextIdH;
        loadingTextId = unusedTextIdH + 1;
    }

    private static void loadConfiguration() {
        String[] strings;
        try {
            if (!openDataTable()) {
                isIgpAvailable = false;
                return;
            }

            byte[] bytes;
            readU16(bytes = readDataEntry(0));
            int var2 = readU16(bytes);
            readPosition += var2;
            languageCodes = readStringArray(bytes);
            strings = readStringArray(bytes);
            whatsNewKeys = readStringArray(bytes);
            bestSellerKeys = readStringArray(bytes);
            categoryKeys = readStringArray(bytes);

            for (int var3 = 0; var3 < maybeOperatorOnlyFlags.length; var3++) {
                maybeOperatorOnlyFlags[var3] = readU16(bytes) == 1;
            }

            try {
                int var4 = readU16(bytes);
                dataFileVersion = new String(bytes, readPosition, var4);
                if (dataFileVersion.equals("2.1z")) {
                    glyphRecordExtraBytes = 2;
                    glyphFieldY = 2;
                    glyphFieldWidth = 4;
                    glyphFieldHeight = 5;
                }

                if (!dataFileVersion.startsWith(classVersion)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(dataFileVersion);
                    new StringBuffer().append("IGP Class version : ").append(classVersion);
                }
            } catch (Exception e) {
                isIgpAvailable = false;
            }

            releaseDataTable();
        } catch (Exception e2) {
            isIgpAvailable = false;
            return;
        }

        assignTextIds(strings);
        promoCount = strings.length;
        unusedPromoImages = new Image[promoCount];
        pageCount = promoCount + 1 + 1 + 1 + 1 + (maybeOperatorOnlyFlags[0] ? 1 : 0);

        for (int var7 = 0; var7 < maybeOperatorOnlyFlags.length; var7++) {
            if (maybeOperatorOnlyFlags[var7]) {
                maybeOperatorOnlyEntryIds[var7] = ++lastEntryIdCounter;
            } else {
                maybeOperatorOnlyEntryIds[var7] = --negativeEntryIdCounter;
            }
        }

        releaseDataStepId = ++lastEntryIdCounter;
        pageUrls = new String[pageCount];
        isPageAvailable = new boolean[pageCount];
        pageKinds = new int[pageCount];

        for (int var8 = 0; var8 < isPageAvailable.length; var8++) {
            isPageAvailable[var8] = false;
        }

        promoPageIndex = promoCount;
        whatsNewPageIndex = promoPageIndex + 1;
        bestSellersPageIndex = whatsNewPageIndex + 1;
        operatorPageIndex = bestSellersPageIndex + 1;
        landingPageIndex = operatorPageIndex + 1;
        listUrls = new String[3][];
        listItemIndices = new int[3][];
        listItemTextIds = new int[3][];
        listItemCounts = new int[3];

        try {
            urlTemplate = getAppProperty("URL-TEMPLATE-GAME").trim();
            hasUrlTemplate = true;
            if (urlTemplate.indexOf("ingameads.gameloft.com/redir") != -1) {
                isRedirectTemplate = true;
            }
        } catch (Exception e3) {
        }

        for (int var10 = 0; var10 < promoCount; var10++) {
            registerPage(var10, strings[var10], 7, "IGP-PROMOS", urlTemplate);
        }

        String text = null;

        try {
            if (isValueUsable(text = getAppProperty("URL-OPERATOR").trim(), 7)) {
                operatorUrl = text;
            }

            promoText = getAppProperty("URL-PT");
        } catch (Exception e4) {
        }

        if (!maybeOperatorOnlyFlags[0]) {
            if (hasUrlTemplate) {
                if (isValueUsable(operatorUrl, 7)) {
                    registerPage(promoCount, "PROMO", 7, "IGP-CATEGORIES", operatorUrl + (isRedirectTemplate ? "&ctg=XXXX" : ""));
                }
            } else {
                String text2;
                if ((text2 = getAppProperty("URL-PROMO")) != null && isValueUsable(getAppProperty("URL-PROMO"), 7)) {
                    pageUrls[promoPageIndex] = text2;
                    isPageAvailable[promoPageIndex] = true;
                    pageKinds[promoPageIndex] = 5;
                }
            }
        }

        registerItemList(0, whatsNewKeys, whatsNewLastTextId, "IGP-WN");
        registerItemList(1, bestSellerKeys, bestSellersLastTextId, "IGP-BS");
        if (!maybeOperatorOnlyFlags[0]) {
            if (hasUrlTemplate) {
                if (isValueUsable(resolveTemplateUrl(getAppProperty("IGP-CATEGORIES"), "OP", operatorUrl), 7)) {
                    if (isValueUsable(operatorUrl, 7)) {
                        isPageAvailable[operatorPageIndex] = true;
                    }

                    pageUrls[operatorPageIndex] = operatorUrl;
                }
            } else if (isValueUsable(operatorUrl, 7)) {
                pageUrls[operatorPageIndex] = operatorUrl;
                isPageAvailable[operatorPageIndex] = true;
            }

            if (isPageAvailable[operatorPageIndex] && isRedirectTemplate) {
                pageUrls[operatorPageIndex] = pageUrls[operatorPageIndex] + "&ctg=CCTL";
            }
        }

        if (maybeOperatorOnlyFlags[0]) {
            try {
                if (isValueUsable(operatorUrl, 7)) {
                    pageUrls[landingPageIndex] = operatorUrl;
                    isPageAvailable[landingPageIndex] = true;
                }
            } catch (Exception e5) {
            }
        }

        availablePageCount = countAvailablePages();
        if (availablePageCount > 0) {
            isIgpAvailable = true;
        }

        new StringBuffer().append("isAvailable = ").append(isIgpAvailable);
    }

    private static int getAvailabilityStatus() {
        if (!isIgpAvailable) {
            return -1;
        } else {
            return countAvailablePages() > 0 ? 0 : -1;
        }
    }

    public static boolean isAvailable() {
        return getAvailabilityStatus() != -1;
    }

    public static void enterIGP(String text, int var1) {
        new StringBuffer()
            .append("enterIGP(loadingMsg = ")
            .append(text)
            .append(", appLanguage = ")
            .append(var1)
            .append(" (")
            .append(languageCodes[var1])
            .append(")");
        maybeIsHeadlessMode = false;
        resetSession(text, var1);
        loadStepCount = 4 + pageCount;
        touchRecordStore();
        currentPage = findFirstAvailablePage();
        if (useCommandSoftKeys) {
            canvas.setCommandListener(instance);
        }
    }

    private static void resetSession(String text, int var1) {
        if (var1 >= 0 && var1 < languageCodes.length) {
            languageIndex = var1 <= languageCodes.length ? var1 : 0;
            loadingMessage = text;
            loadStep = -1;
            state = 0;
            savedState = -1;
            currentPage = 0;
            firstVisibleRow = 0;
            selectedItem = 0;
            lineWidths = new int[10];
            isActive = true;
            loadingFont = Font.getFont(0, 0, 8);
            softKeyVisibleMask = 0;
            unusedByte = 0;
        }
    }

    private static int countAvailablePages() {
        int var0 = 0;

        for (int var1 = 0; var1 < isPageAvailable.length; var1++) {
            if (isPageAvailable[var1]) {
                var0++;
            }
        }

        return var0;
    }

    private static int getDataEntryForPage(int var0) {
        if (pageKinds[var0] == 4) {
            return pageKinds[var0];
        } else if (var0 == promoPageIndex) {
            return 5;
        } else if (var0 == whatsNewPageIndex) {
            return 6;
        } else if (var0 == bestSellersPageIndex) {
            return 7;
        } else if (var0 == operatorPageIndex) {
            return 8;
        } else {
            return var0 == landingPageIndex ? maybeOperatorOnlyEntryIds[0] : -1;
        }
    }

    private static int findFirstAvailablePage() {
        for (int var0 = 0; var0 < isPageAvailable.length; var0++) {
            if (isPageAvailable[var0]) {
                return var0;
            }
        }

        return -1;
    }

    private static void formatPromoText() {
        if (promoText != null) {
            int var0;
            if ((var0 = promoText.length()) <= 0) {
                promoText = null;
            } else {
                boolean var1 = false;
                int var2 = 0;
                int var3 = 0;
                int var4 = 0;
                int var5 = 1;
                String text = "";
                promoText = promoText.toUpperCase();

                for (int var7 = 0; var7 < var0; var7++) {
                    char var8;
                    if (((var8 = promoText.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                        text = null;
                        break;
                    }

                    if (var8 == '\n') {
                        var1 = true;
                    } else if (var7 < var0 - 1 && var8 == '\\' && (promoText.charAt(var7 + 1) == 'n' || promoText.charAt(var7 + 1) == 'N')) {
                        var1 = true;
                        var7++;
                    }

                    if (var1) {
                        if (text.length() > 0) {
                            if (++var5 == 3) {
                                text = null;
                                break;
                            }

                            text = text + '\n';
                            var3 = 0;
                        } else {
                            text = text + "";
                        }

                        var1 = false;
                    } else {
                        text = text + var8;
                        var3 += getGlyphField(var8, glyphFieldWidth);
                        if (var8 == ' ') {
                            var2 = text.length() - 1;
                            var4 = var3;
                        }
                    }

                    if (var3 >= screenWidth) {
                        if (var5 >= 3) {
                            text = null;
                            break;
                        }

                        if (var2 == var7) {
                            text = text + "\n";
                            var3 = 0;
                        } else {
                            if (var2 == 0) {
                                text = null;
                                break;
                            }

                            text = text.substring(0, var2) + "\n" + text.substring(var2 + 1, text.length());
                            var3 -= var4;
                        }

                        var5++;
                    }
                }

                if (text != null && !isValueUsable(text, 7)) {
                    text = null;
                }

                promoText = text;
            }
        }
    }

    private static void loadStep(int var0) {
        byte[] bytes = null;
        readPosition = 0;
        switch (var0) {
            case -1:
                uiImages = new Image[uiImageCount];
                pageImages = new Image[pageCount];
                listIcons = new Image[3][];
                listIcons[0] = new Image[whatsNewKeys.length];
                listIcons[1] = new Image[bestSellerKeys.length];
                listIcons[2] = new Image[categoryKeys.length];
                return;
            case 0:
                openDataTable();
                return;
            case 1:
                bytes = readDataEntry(var0);

                for (int var2 = 0; var2 < languageIndex; var2++) {
                    int var3 = readU16(bytes);
                    readPosition += var3;
                }

                readU16(bytes);
                int var4;
                texts = new String[var4 = readU16(bytes)];
                byte[] bytes2 = new byte[var4];
                System.arraycopy(bytes, readPosition, bytes2, 0, var4);
                readPosition += var4;
                readU16(bytes);
                int var6;
                textOffsets = new short[var6 = bytes[readPosition++] & 0xFF | (bytes[readPosition++] & 255) << 8];

                for (int var7 = 0; var7 < var6 - 1; var7++) {
                    textOffsets[var7] = (short)((bytes[readPosition++] & 255) + ((bytes[readPosition++] & 255) << 8));
                }

                textOffsets[var6 - 1] = (short)var4;

                for (int var8 = 0; var8 < var6; var8++) {
                    int var9 = var8 == 0 ? 0 : textOffsets[var8 - 1] & 65535;
                    int var10;
                    if ((var10 = (textOffsets[var8] & '\uffff') - var9) != 0) {
                        try {
                            StringBuffer buffer = new StringBuffer(var10 / 2 + 2);

                            for (int i = var9; i < var9 + var10; texts[var8] = buffer.toString().toUpperCase()) {
                                if ((bytes2[i] & 128) == 0) {
                                    buffer.append((char)(bytes2[i++] & 0xFF));
                                } else if ((bytes2[i] & 224) == 192) {
                                    if (i + 1 >= var9 + var10 || (bytes2[i + 1] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 31) << 6 | bytes2[i++] & 63));
                                } else {
                                    if ((bytes2[i] & 240) != 224) {
                                        throw new Exception();
                                    }

                                    if (i + 2 >= var9 + var10 || (bytes2[i + 1] & 192) != 128 || (bytes2[i + 2] & 192) != 128) {
                                        throw new Exception();
                                    }

                                    buffer.append((char)((bytes2[i++] & 15) << 12 | (bytes2[i++] & 63) << 6 | bytes2[i++] & 63));
                                }
                            }
                        } catch (Exception e) {
                        }
                    }
                }

                if (useCommandSoftKeys) {
                    okCommand = new Command(getText(okCommandTextId), 4, 1);
                    backCommand = new Command(getText(backCommandTextId), 2, 1);
                    setCommands(true, true);
                    return;
                }
                break;
            case 2:
                fontImages = new Image[3];
                byte[] bytes3 = new byte[(bytes = readDataEntry(var0)).length];
                System.arraycopy(bytes, 0, bytes3, 0, bytes.length);
                int var15 = readU16(bytes);
                readPosition = 0;
                fontImages[0] = readImage(bytes);
                fontImages[1] = recolorPngPalette(bytes3, 2, var15, 1, 46319);
                fontImages[2] = recolorPngPalette(bytes3, 2, var15, 1, 16711680);
                int var16 = readU16(bytes);
                glyphTable = new byte[(readU16(bytes) + 1) * (4 + glyphRecordExtraBytes)];
                int var17 = var16 / (6 + glyphRecordExtraBytes);

                for (int var18 = 0; var18 < var17; var18++) {
                    int var19 = readU16(bytes) * (4 + glyphRecordExtraBytes);
                    System.arraycopy(bytes, readPosition, glyphTable, var19, 4 + glyphRecordExtraBytes);
                    readPosition = readPosition + 4 + glyphRecordExtraBytes;
                }

                fontLineHeight = glyphTable[32 * (4 + glyphRecordExtraBytes) + glyphFieldHeight];
                letterSpacing = fontLineHeight == 13 ? 0 : -1;
                formatPromoText();
                return;
            case 3:
                bytes = readDataEntry(var0);

                for (int var20 = 0; var20 < uiImageCount; var20++) {
                    if (var20 != 13 && var20 != 12) {
                        uiImages[var20] = readImage(bytes);
                    }
                }

                if (overrideUiImage8 != null) {
                    uiImages[8] = overrideUiImage8;
                    uiImages[9] = overrideUiImage9;
                }

                if (overrideUiImage5 != null) {
                    uiImages[4] = overrideUiImage4;
                    uiImages[5] = overrideUiImage5;
                    uiImages[6] = overrideUiImage6;
                    uiImages[7] = overrideUiImage7;
                }

                if (overrideUiImage12 != null) {
                    uiImages[13] = overrideUiImage13;
                    uiImages[12] = overrideUiImage12;
                }

                if (overrideUiImage10 != null) {
                    uiImages[10] = overrideUiImage10;
                }

                if (overrideUiImage10 != null) {
                    uiImages[10] = overrideUiImage10;
                    return;
                }
                break;
            case 4:
                for (int var21 = 0; var21 < promoCount; var21++) {
                    pageImages[var21] = readImage(readDataEntry(var0));
                }

                return;
            case 5:
                byte[] bytes4 = readBlock(bytes = readDataEntry(var0));
                pageImages[promoPageIndex] = createImage(bytes4, 0, bytes4.length);

                for (int var23 = 0; var23 < languageIndex; var23++) {
                    readImage(bytes);
                }

                promoBadgeImage = readImage(bytes);
                return;
            case 6:
            case 7:
                int var24 = (var0 == 6 ? whatsNewKeys.length : bestSellerKeys.length) - 1;
                int var25 = var0 == 6 ? 0 : 1;
                bytes = readDataEntry(var0);

                int var26;
                for (var26 = 0; var26 < var24; var26++) {
                    listIcons[var25][var26] = readImage(bytes);
                }

                listIcons[var25][var26] = uiImages[11];
                pageImages[var0 == 6 ? whatsNewPageIndex : bestSellersPageIndex] = uiImages[10];
                return;
            case 8:
                bytes = readDataEntry(var0);
                pageImages[operatorPageIndex] = readImage(bytes);
                if ((languageCodes[languageIndex].equals("JP") || languageCodes[languageIndex].equals("DOCOMO")) && operatorTextImage == null) {
                    operatorTextImage = readImage(bytes);
                    return;
                }
                break;
            default:
                if (var0 == maybeOperatorOnlyEntryIds[0]) {
                    bytes = readDataEntry(var0);
                    pageImages[landingPageIndex] = readImage(bytes);
                    return;
                }

                if (var0 == releaseDataStepId) {
                    releaseDataTable();
                }
        }
    }

    private static void releaseResources(boolean var0) {
        for (int var1 = 0; var1 < listIcons.length; var1++) {
            if (listIcons[var1] != null) {
                for (int var2 = 0; var2 < listIcons[var1].length; var2++) {
                    listIcons[var1][var2] = null;
                }
            }
        }

        for (int var3 = 0; var3 < pageImages.length; var3++) {
            pageImages[var3] = null;
        }

        promoBadgeImage = null;
        operatorTextImage = null;
        if (var0) {
            releaseDataTable();
            glyphTable = null;
            fontImages = null;

            for (int var4 = 0; var4 < uiImageCount; var4++) {
                uiImages[var4] = null;
            }

            uiImages = null;
            textOffsets = null;
            texts = null;
            lineWidths = null;
            loadingMessage = null;
            pageImages = null;
            listIcons = (Image[][])null;
            overrideUiImage9 = null;
            overrideUiImage8 = null;
            overrideUiImage12 = null;
            overrideUiImage13 = null;
            overrideUiImage4 = null;
            overrideUiImage6 = null;
            overrideUiImage5 = null;
            overrideUiImage7 = null;
            overrideUiImage10 = null;

            for (int var5 = 0; var5 < unusedPromoImages.length; var5++) {
                unusedPromoImages[var5] = null;
            }
        }

        System.gc();
    }

    public static void setSuspended(boolean var0) {
        if (!var0) {
            if (state == 5) {
                state = savedState;
                loadStep = -1;
            }
        } else if (state == 0 || state == 2) {
            savedState = state;
            state = 5;
        }
    }

    public static boolean updateAndHandleKey(int var0) {
        if (maybeIsHeadlessMode) {
            return !maybeFinishOnDone ? true : state == 4;
        }

        if (!isIgpAvailable) {
            return true;
        }

        currentKey = var0;
        switch (state) {
            case 0:
                if (loadStep >= loadStepCount) {
                    wrapAllTexts();
                    state = 1;
                    onPageSelected();
                } else {
                    loadStep(loadStep);
                }

                loadStep++;
                break;
            case 1:
                switch (currentKey) {
                    case 21:
                        if (isListPage && selectedItem > 0) {
                            selectedItem--;
                            if (selectedItem - firstVisibleRow < 0) {
                                firstVisibleRow--;
                                return false;
                            }
                        }

                        return false;
                    case 22:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    default:
                        return false;
                    case 23:
                        if (availablePageCount <= 1) {
                            return false;
                        }

                        if (currentPage == 0) {
                            currentPage = pageCount - 1;
                        } else {
                            currentPage--;
                        }

                        while (!isPageAvailable[currentPage]) {
                            if (currentPage == 0) {
                                currentPage = pageCount - 1;
                            } else {
                                currentPage--;
                            }
                        }

                        isLeftArrowFlashing = true;
                    case 24:
                        if (availablePageCount > 1) {
                            if (!isLeftArrowFlashing) {
                                if (currentPage == pageCount - 1) {
                                    currentPage = 0;
                                } else {
                                    currentPage++;
                                }

                                while (!isPageAvailable[currentPage]) {
                                    if (currentPage == pageCount - 1) {
                                        currentPage = 0;
                                    } else {
                                        currentPage++;
                                    }
                                }

                                isRightArrowFlashing = true;
                            }

                            firstVisibleRow = 0;
                            selectedItem = 0;
                            onPageSelected();
                        }

                        return false;
                    case 25:
                    case 27:
                        state = 6;
                        return false;
                    case 26:
                        state = 4;
                        return false;
                    case 32:
                        if (isListPage && selectedItem < listItemCount - 1) {
                            selectedItem++;
                            if (selectedItem - firstVisibleRow >= visibleRowCount) {
                                firstVisibleRow++;
                                return false;
                            }
                        }

                        return false;
                }
            case 2:
                releaseResources(false);
                loadStep = getDataEntryForPage(currentPage);
                loadStep(loadStep);
                wrapAllTexts();
                state = 1;
                break;
            case 3:
                switch (currentKey) {
                    case 25:
                        pendingUrl = maybePendingConfirmUrl;
                        return false;
                    case 26:
                        state = 1;
                        maybePendingConfirmUrl = null;
                        return false;
                    default:
                        return false;
                }
            case 4:
                releaseResources(true);
                if (useCommandSoftKeys) {
                    canvas.setCommandListener(hostCommandListener);
                    removeCommands();
                }

                isActive = false;
                return true;
            case 5:
            default:
                break;
            case 6:
                String text = null;
                text = pageUrls[currentPage];
                if (isListPage) {
                    text = listUrls[currentList][selectedItem];
                }

                if (text != null && text.length() > 0) {
                    if (isRedirectTemplate) {
                        int var2;
                        if ((var2 = text.indexOf("&lg=")) == -1) {
                            text = text + "&lg=" + languageCodes[languageIndex];
                        } else {
                            text = text.substring(0, var2) + "&lg=" + languageCodes[languageIndex] + text.substring(var2 + "&lg=".length() + 2);
                        }
                    }

                    pendingUrl = text;
                }
        }

        return false;
    }

    private static void onPageSelected() {
        captionTextId = currentPage;
        selectedItem = 0;
        listItemCount = 0;
        firstVisibleRow = 0;
        isListPage = false;
        hasButton = pageUrls[currentPage] != null && pageUrls[currentPage].length() > 0 && pageUrls[currentPage].compareTo("DEL") != 0;
        if (currentPage == whatsNewPageIndex) {
            currentList = 0;
            isListPage = true;
            hasButton = false;
        }

        if (currentPage == bestSellersPageIndex) {
            currentList = 1;
            isListPage = true;
            hasButton = false;
        }

        if (currentPage == operatorPageIndex || currentPage == landingPageIndex) {
            hasButton = true;
        }

        currentButtonTextId = defaultButtonTextId;
        if (pageKinds[currentPage] == 4) {
            currentButtonTextId = promoButtonTextId;
        }

        if (isListPage) {
            listItemCount = listItemCounts[currentList];
        }
    }

    public static void paint(Graphics g) {
        if (isIgpAvailable || maybeIsHeadlessMode) {
            if (pendingUrl != null) {
                openPendingUrl();
            } else if (!maybeIsHeadlessMode) {
                Graphics g2 = g;
                setClipClamped(g, 0, 0, screenWidth, screenHeight);
                setClipClamped(g2, 0, 0, screenWidth, screenHeight);
                switch (state) {
                    case 0:
                        g.setColor(0);
                        g.fillRect(0, 0, screenWidth, screenHeight);
                        drawProgressBar(g, screenCenterY, screenWidth * 3 / 4, loadStep, loadStepCount);
                        if (loadingMessage != null) {
                            if (loadingMessage.trim().equals("")) {
                                return;
                            }

                            g.setColor(16777215);
                            g.setFont(loadingFont);
                            g.drawString(loadingMessage, screenCenterX, screenCenterY - 5, 33);
                            return;
                        }
                        break;
                    case 1:
                        drawPage(g2);
                        if (System.currentTimeMillis() % 1000L > 500L || heldKey == 27 && !maybeIsFireReleased) {
                            drawButton(g);
                            return;
                        }
                        break;
                    case 2:
                        int height = loadingFont.getHeight();
                        g.setColor(255);
                        g.fillRect(0, screenCenterY - height - 5, screenWidth, height * 2);
                        int fontColorIndex2 = fontColorIndex;
                        fontColorIndex = 0;
                        drawTextById(loadingTextId, g, screenCenterX, screenCenterY - height, 65);
                        fontColorIndex = fontColorIndex2;
                        return;
                    case 3:
                        drawPage(g2);
                        int var4 = screenHeight * 40 / 100;
                        int screenWidth2 = screenWidth;
                        fillAlphaRect(g, 0, var4, screenWidth2, screenHeight - var4 * 2, -220209185);
                        g.setColor(39423);
                        g.drawRect(0, var4, screenWidth2 - 1, screenHeight - var4 * 2 - 1);
                        g.drawRect(1, var4 + 1, screenWidth2 - 3, screenHeight - var4 * 2 - 3);
                        drawTextById(confirmDialogTextId, g, screenCenterX, screenCenterY, 3);
                        drawSoftKeyIcons(g);
                    case 4:
                    default:
                        break;
                    case 5:
                        return;
                }
            }
        }
    }

    private static void fillAlphaRect(Graphics g, int var1, int var2, int var3, int var4, int var5) {
        int[] ints = new int[var3 * var4];

        for (int var7 = 0; var7 < ints.length; var7++) {
            ints[var7] = var5;
        }

        g.drawRGB(ints, 0, var3, var1, var2, var3, var4, true);
    }

    private static void drawPage(Graphics g) {
        layoutButton();
        g.setColor(16777215);
        if (maybeOperatorOnlyFlags[0]) {
            g.setColor(0);
        }

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, 0);
        } else {
            g.fillRect(0, 0, screenWidth, screenHeight);
        }

        if (isListPage) {
            drawItemList(g);
        } else if (currentPage == landingPageIndex) {
            int var1 = screenWidth / 2;
            int var2 = screenHeight * 8 / 100;
            drawImage(g, pageImages[landingPageIndex], var1, var2, 17);
            measureOnly = true;
            drawTextById(landingHeadingTextId, null, 0, 0, 0);
            boolean var3 = false;
            pageImages[currentPage].getHeight();
            boolean var4 = false;
            boolean var5 = false;
            if (maybeOperatorOnlyFlags[0]) {
                fontColorIndex = 0;
            }

            drawString(getText(landingBodyTextId), g, screenWidth - (uiImages[4].getWidth() + 8) * 2, screenWidth / 2, screenHeight * 60 / 100, 3);
        } else if (currentPage == promoPageIndex) {
            boolean var6 = screenHeight >= 128;
            boolean var7 = promoText != null && promoText.length() > 0;
            int var8 = var6 ? uiImages[10].getHeight() : 0;
            int var9 = topMargin + 3 * var8 / 5;
            if (pageImages[promoPageIndex].getWidth() > 220) {
                g.setColor(13421772);
                g.fillRect(screenCenterX + 20, var9, 3, 54);
                var9 += 54;
            } else if (pageImages[promoPageIndex].getWidth() > 140) {
                g.setColor(14145495);
                g.fillRect(screenCenterX + 14, var9, 2, 37);
                var9 += 37;
            } else if (pageImages[promoPageIndex].getWidth() > 100) {
                g.setColor(14465464);
                g.fillRect(screenCenterX + 11, var9, 1, 26);
                var9 += 26;
            }

            var9 += pageImages[promoPageIndex].getHeight();
            drawImage(g, pageImages[promoPageIndex], screenCenterX, var9, 33);
            drawImage(g, promoBadgeImage, screenCenterX + (pageImages[promoPageIndex].getWidth() >> 1) + 1, var9, 40);
            if (var6) {
                drawImage(g, uiImages[10], screenCenterX, topMargin, 17);
            }

            if (var7) {
                fontColorIndex = 2;
                int var10 = buttonY - var9;
                byte var11 = 3;
                if (fontLineHeight * 2 > var10) {
                    var9 += fontLineHeight / 3;
                    var11 = 17;
                } else {
                    var9 += var10 / 2;
                }

                drawString(promoText, g, screenWidth, screenCenterX, var9, var11);
            }
        } else if (currentPage == operatorPageIndex) {
            boolean var12 = screenHeight >= 128;
            int var13 = pageImages[currentPage].getWidth() * 70 / 100;
            int var14 = pageImages[currentPage].getHeight() >> 1;
            int var15 = (screenWidth >> 1) - (var13 >> 1);
            int var16 = (screenHeight >> 1) - (var14 >> 1);
            int var17 = var13;
            int var18 = var14;
            fillGradient(g, var15, var16, var17, var18, 16437549, 15812117, false);
            int var19 = screenHeight / 2;
            drawImage(g, pageImages[currentPage], screenCenterX, var19, 3);
            if (var12) {
                drawImage(g, uiImages[10], screenCenterX, topMargin, 17);
            }

            if (operatorTextImage == null) {
                measureOnly = true;
                drawString(getText(captionTextId), null, 0, 0, 0, 0);
                var19 -= textBlockHeight / 2;
                int fontColorIndex2 = fontColorIndex;
                fontColorIndex = 0;
                drawString(getText(captionTextId), g, pageImages[currentPage].getWidth() / 2, screenCenterX, var19, 17);
                fontColorIndex = fontColorIndex2;
            } else {
                drawImage(g, operatorTextImage, screenCenterX, screenHeight / 2, 3);
            }
        } else {
            measureOnly = true;
            drawString(getText(captionTextId), g, 0, 0, 0, 0);
            int var21 = pageImages[currentPage].getHeight();
            int var22 = 0;
            int var23 = 0;
            boolean var24 = false;
            if (textBlockWidth > screenWidth - uiImages[9].getWidth() * 2) {
                var22 = uiImages[9].getHeight();
            }

            int var25 = var21 + textBlockHeight + var22;
            int var26 = Math.max(0, screenHeight - var25);
            int var27 = screenWidth <= 176 ? 2 : 0;
            if (textBlockHeight > fontLineHeight * 2 + var27 && var26 / 3 > (fontLineHeight + var27) / 2) {
                var25 = var21 + fontLineHeight * 2 + var22;
                var26 = Math.max(0, screenHeight - var25);
                var24 = true;
            }

            int var28 = var26 / 3;
            if (var22 > 0) {
                int var29 = screenHeight - uiImages[9].getHeight();
                var25 = var21 + textBlockHeight;
                var26 = Math.max(0, screenHeight - var25);
                if (textBlockHeight > fontLineHeight * 2 + var27 && var26 / 3 > textBlockHeight - (fontLineHeight + var27) * 2) {
                    var25 = var21 + fontLineHeight * 2;
                    var26 = Math.max(0, screenHeight - var25);
                    var24 = true;
                }

                int var30 = var26 / 3;
                if (2 * var30 + textBlockHeight + pageImages[currentPage].getHeight() < var29) {
                    var28 = var30;
                }
            }

            int var31 = var28;
            int var32 = var28;
            drawImage(g, pageImages[currentPage], screenCenterX, var32, 17);
            var31 += var28 + pageImages[currentPage].getHeight();
            if (maybeOperatorOnlyFlags[0]) {
                fontColorIndex = 0;
            }

            if (var24) {
                var23 = -(fontLineHeight / 2);
            }

            drawString(getText(captionTextId), g, 0, screenCenterX, var31 + var23, 17);
        }

        drawSoftKeyIcons(g);
        if (availablePageCount > 1) {
            int var33 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            byte var34 = 5;
            byte var35 = 7;
            byte var36 = 1;
            byte var37 = 3;
            if (isLeftArrowFlashing) {
                var34 = 4;
                var36 = 0;
                arrowFlashTicks++;
            }

            if (isRightArrowFlashing) {
                var35 = 6;
                var37 = 2;
                arrowFlashTicks++;
            }

            int var38;
            int var39 = (var38 = 1 + var33 + uiImages[var34].getWidth()) - uiImages[var34].getWidth() * 20 / 100;
            drawImage(g, uiImages[var34], var38, screenCenterY, 10);
            drawImage(g, uiImages[var36], var39, screenCenterY, 10);
            drawImage(g, uiImages[var35], screenWidth - var38, screenCenterY, 6);
            drawImage(g, uiImages[var37], screenWidth - var39, screenCenterY, 6);
            if (arrowFlashTicks > 4) {
                isLeftArrowFlashing = false;
                isRightArrowFlashing = false;
                arrowFlashTicks = 0;
            }
        }
    }

    private static void drawItemList(Graphics g) {
        int topMargin2 = topMargin;
        if (screenHeight > 128) {
            drawImage(g, pageImages[currentPage], screenCenterX, topMargin, 17);
            topMargin2 += pageImages[currentPage].getHeight();
        }

        int var2 = topMargin2;
        fontColorIndex = 2;
        drawTextById(captionTextId, g, screenCenterX, var2, 17);
        int var3 = Math.max(2 * fontLineHeight, listIcons[currentList][listItemIndices[currentList][0]].getHeight());
        measureOnly = true;
        drawTextById(captionTextId, null, 0, 0, 0);
        int var4 = var2 + textBlockHeight;
        int var5;
        int var6 = var5 = screenHeight * 7 / 100;
        int var7 = (screenHeight / 2 - var4) * 2;
        int var8 = screenHeight - uiImages[8].getHeight() - 2 - var4;
        visibleRowCount = listItemCount;
        if (var7 / var3 >= listItemCount) {
            var4 = var4 + var7 / 2 - visibleRowCount * var3 / 2;
        } else {
            if (var8 / var3 < listItemCount) {
                visibleRowCount = (var8 - 2 * var6) / var3;
            }

            var4 = var4 + var8 / 2 - visibleRowCount * var3 / 2;
        }

        int var9 = var4;
        if (visibleRowCount < listItemCount) {
            int var10 = 16777215;
            if (firstVisibleRow > 0) {
                if (heldKey == 21) {
                    var10 = 46319;
                }

                drawScrollArrow(g, screenCenterX, var9 - var6, var5, var10, true, false);
            }

            if (firstVisibleRow + visibleRowCount < listItemCount) {
                if (heldKey == 32) {
                    var10 = 46319;
                }

                drawScrollArrow(g, screenCenterX, var9 + visibleRowCount * var3 + var6, var5, var10, true, true);
            }
        }

        var9 = var4 + var3 / 2 + 1;
        listWidth = screenWidth - 3 * uiImages[5].getWidth();
        if (screenWidth > screenHeight) {
            listWidth = listWidth - uiImages[5].getWidth() / 2;
        }

        listX = (screenWidth >> 1) - (listWidth >> 1);
        int var11 = screenWidth * 1 / 100;
        int var12;
        int var13 = (var12 = listX + var11) + listIcons[currentList][0].getWidth() + var11;

        for (int var14 = firstVisibleRow; var14 < firstVisibleRow + visibleRowCount; var14++) {
            int var15 = listItemIndices[currentList][var14];
            drawImage(g, listIcons[currentList][var15], var12, var9, 6);
            if (currentList == 2 || var15 == listItemTextIds[currentList].length - 1) {
                fontColorIndex = 2;
            }

            drawBitmapText(getText(listItemTextIds[currentList][var15]), g, var13, var9, 6);
            var9 += var3;
        }

        selectedRow = selectedItem - firstVisibleRow;
        selectionY = var4 + var3 * selectedRow;
        rowHeight = var3;
        g.setColor(16545540);
        g.drawRect(listX, selectionY, listWidth, rowHeight);
    }

    private static void drawScrollArrow(Graphics g, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var6 ? -1 : 1;
        if (var3 % 2 == 0) {
            var3--;
        }

        g.setColor(46319);
        if (var5) {
            fillTriangle(g, var1, var2, var1 - (var3 >> 1), var2 + var7 * (var3 >> 1), var1 + (var3 >> 1), var2 + var7 * (var3 >> 1));
        } else {
            fillTriangle(g, var1, var2, var1 - var7 * (var3 >> 1), var2 - (var3 >> 1), var1 - var7 * (var3 >> 1), var2 + (var3 >> 1));
        }

        g.setColor(var4);
        if (var5) {
            fillTriangle(
                g, var1, var2 + var7, var1 - (var3 >> 1) + 2, var2 + var7 * (var3 >> 1) - var7, var1 + (var3 >> 1) - 2, var2 + var7 * (var3 >> 1) - var7
            );
        } else {
            fillTriangle(
                g, var1 - var7, var2, var1 - var7 * (var3 >> 1) + var7, var2 - (var3 >> 1) + 2, var1 - var7 * (var3 >> 1) + var7, var2 + (var3 >> 1) - 2
            );
        }
    }

    private static void layoutButton() {
        measureOnly = true;
        drawTextById(currentButtonTextId, null, 0, 0, 3);
        int glyphField = getGlyphField(32, glyphFieldWidth) / 2;
        int glyphField2 = getGlyphField(32, glyphFieldHeight) / 3;
        buttonWidth = textBlockWidth + glyphField;
        buttonHeight = textBlockHeight + glyphField2;
        if ((textBlockHeight + buttonHeight) % 2 != 0) {
            buttonHeight++;
        }

        buttonX = screenCenterX - buttonWidth / 2;
        if (pageKinds[currentPage] == 4 || currentPage == landingPageIndex) {
            buttonY = buttonCenterYMiddle - buttonHeight / 2;
        } else if (currentPage == promoPageIndex || currentPage == operatorPageIndex) {
            buttonY = buttonCenterYBottom - buttonHeight / 2;
        }

        if (maybeOperatorOnlyFlags[0] && currentPage == landingPageIndex) {
            buttonY = screenHeight * 80 / 100;
        }
    }

    private static void drawButton(Graphics g) {
        if (hasButton) {
            g.setColor(buttonFillColor);
            if (maybeOperatorOnlyFlags[0]) {
                g.setColor(16744192);
            }

            if (!maybeIsFireReleased && heldKey == 27) {
                g.setColor(14588928);
                g.drawRect(buttonX - 2, buttonY - 2, buttonWidth + 3, buttonHeight + 4);
                g.drawRect(buttonX - 1, buttonY - 1, buttonWidth + 1, buttonHeight + 2);
                g.setColor(5767410);
            }

            fontColorIndex = 0;
            g.fillRect(buttonX, buttonY, buttonWidth, buttonHeight + 1);
            drawTextById(currentButtonTextId, g, screenCenterX, buttonY + (buttonHeight >> 1), 3);
        }
    }

    private static void drawSoftKeyIcons(Graphics g) {
        int var1 = screenHeight - 2;
        int softKeyMarginLeft2 = softKeyMarginLeft;
        int var3 = screenWidth - softKeyMarginRight;
        if (!useCommandSoftKeys) {
            softKeyVisibleMask = (byte)(softKeyVisibleMask | 1);
            softKeyVisibleMask = (byte)(softKeyVisibleMask | 2);
            if ((softKeyVisibleMask & 1) != 0) {
                drawImage(g, uiImages[9], softKeyMarginLeft2, var1, 36);
            }

            if ((softKeyVisibleMask & 2) != 0) {
                drawImage(g, uiImages[8], var3, var1, 40);
            }
        }
    }

    private static void setCommands(boolean var0, boolean var1) {
        if (backCommand != null) {
            canvas.removeCommand(backCommand);
        }

        if (okCommand != null) {
            canvas.removeCommand(okCommand);
        }

        if (var0) {
            canvas.addCommand(okCommand);
        }

        if (var1) {
            canvas.addCommand(backCommand);
        }
    }

    private static void removeCommands() {
        if (backCommand != null) {
            canvas.removeCommand(backCommand);
            backCommand = null;
        }

        if (okCommand != null) {
            canvas.removeCommand(okCommand);
            okCommand = null;
        }
    }

    private static void fillGradient(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (var2 + var4 > screenHeight) {
            var4 = screenHeight - var2;
        }

        if (var1 + var3 > screenWidth) {
            var3 = screenWidth - var1;
        }

        int var8 = var5 >> 16;
        int var9 = var5 >> 8 & 0xFF;
        int var10 = var5 & 0xFF;
        int var11 = var6 >> 16;
        int var12 = var6 >> 8 & 0xFF;
        int var13 = var6 & 0xFF;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var13 - var10;
        int var17 = var8;
        int var18 = var9;
        int var19 = var10;
        int var20 = 0;

        for (int var21 = var2; var21 < var2 + var4; var21++) {
            if (var7) {
                if (var21 < var4 / 2) {
                    var20 = var21;
                } else if (var21 == var4 / 2) {
                    var17 = var11;
                    var18 = var12;
                    var19 = var13;
                    var20 = 0;
                } else {
                    var20 = var4 / 2 - var21;
                }

                g.setColor(
                    var17 + var14 * var20 / (screenHeight / 2), var18 + var15 * var20 / (screenHeight / 2), var19 + var16 * var20 / (screenHeight / 2)
                );
            } else {
                int var22 = var8 + (var21 - var2) * var14 / var4;
                int var23 = var9 + (var21 - var2) * var15 / var4;
                int var24 = var10 + (var21 - var2) * var16 / var4;
                g.setColor(var22, var23, var24);
            }

            g.drawLine(var1, var21, var1 + var3, var21);
        }
    }

    private static Image recolorPngPalette(byte[] bytes, int var1, int var2, int var3, int var4) {
        int var5 = 0;

        for (int var6 = var1; var5 == 0 && var6 < var1 + var2; var6++) {
            if ((bytes[var6] & 255) == 80 && (bytes[var6 + 1] & 255) == 76 && (bytes[var6 + 2] & 255) == 84 && (bytes[var6 + 3] & 255) == 69) {
                var5 = var6;
            }
        }

        int var7 = (bytes[var5 - 4] << 24 & 0xFF000000) + (bytes[var5 - 3] << 16 & 0xFF0000) + (bytes[var5 - 2] << 8 & 0xFF00) + (bytes[var5 - 1] << 0 & 0xFF);
        bytes[var5 + 4 + 3 * var3] = (byte)((var4 & 0xFF0000) >> 16);
        bytes[var5 + 4 + 3 * var3 + 1] = (byte)((var4 & 0xFF00) >> 8);
        bytes[var5 + 4 + 3 * var3 + 2] = (byte)(var4 & 0xFF);
        byte[] bytes2 = new byte[var7 + 4];
        System.arraycopy(bytes, var5, bytes2, 0, var7 + 4);
        long[] longs = new long[256];

        for (int var10 = 0; var10 < 256; var10++) {
            long var11 = var10;

            for (int var12 = 0; var12 < 8; var12++) {
                if ((var11 & 1L) == 1L) {
                    var11 = 3988292384L ^ var11 >> 1;
                } else {
                    var11 >>= 1;
                }
            }

            longs[var10] = var11;
        }

        long var13 = 4294967295L;

        for (int var14 = 0; var14 < bytes2.length; var14++) {
            var13 = longs[(int)(var13 ^ bytes2[var14]) & 0xFF] ^ var13 >> 8;
        }

        var13 ^= 4294967295L;
        bytes[var5 + 4 + var7] = (byte)((var13 & -16777216L) >> 24);
        bytes[var5 + 4 + var7 + 1] = (byte)((var13 & 16711680L) >> 16);
        bytes[var5 + 4 + var7 + 2] = (byte)((var13 & 65280L) >> 8);
        bytes[var5 + 4 + var7 + 3] = (byte)((var13 & 255L) >> 0);
        System.gc();
        return createImage(bytes, var1, var2);
    }

    private static void drawProgressBar(Graphics g, int var1, int var2, int var3, int var4) {
        if (var3 > var4) {
            var3 = var4;
        }

        int var5 = (screenWidth - var2) / 2;
        g.setColor(16777215);
        g.drawRect(var5, var1, var2, 6);
        int var6 = (var2 - 2 - 2) * var3 / var4 + 1;
        g.setColor(16711680);
        g.fillRect(var5 + 1 + 1, var1 + 1 + 1, var6, 3);
    }

    private static void fillTriangle(Graphics g, int var1, int var2, int var3, int var4, int var5, int var6) {
        g.fillTriangle(var1, var2, var3, var4, var5, var6);
    }

    private static void drawGlyph(Graphics g, Image image, int var2, int var3, int var4, int var5, int var6, int var7) {
        g.drawRegion(image, var2, var3, var4, var5, 0, var6, var7, 20);
    }

    private static void drawImage(Graphics g, Image image, int var2, int var3, int var4) {
        g.drawImage(image, var2, var3, var4);
    }

    private static void setClipClamped(Graphics g, int var1, int var2, int var3, int var4) {
        var1 = Math.max(var1, 0);
        var2 = Math.max(var2, 0);
        var3 = Math.min(var3, screenWidth);
        var4 = Math.min(var4, screenHeight);
        g.setClip(var1, var2, var3, var4);
    }

    public final void run() {
    }

    private static void touchRecordStore() {
        RecordStore store = null;

        try {
            store = RecordStore.openRecordStore("igp19", false);
        } catch (Exception e) {
            try {
                store = RecordStore.openRecordStore("igp19", true);
            } catch (Exception e2) {
            }
        }

        try {
            if (store != null) {
                store.closeRecordStore();
            }
        } catch (Exception e3) {
        }
    }

    private static void openPendingUrl() {
        if (pendingUrl != null && pendingUrl.length() > 0) {
            String pendingUrl2 = pendingUrl;
            pendingUrl = null;
            new StringBuffer().append("urlPlatformRequest = ").append(pendingUrl2);

            try {
                String text = pendingUrl2;
                midlet.platformRequest(text);
                Thread.sleep(200L);
            } catch (Exception e) {
            }

            if (!maybeIsHeadlessMode) {
                state = 1;
            } else {
                state = 4;
            }

            midlet.notifyDestroyed();
        }
    }

    public final void commandAction(Command command, Displayable var1) {
        if (useCommandSoftKeys) {
            if (command == okCommand) {
                updateAndHandleKey(25);
                return;
            }

            if (command == backCommand) {
                updateAndHandleKey(26);
            }
        }
    }

    private static final String getAppProperty(String text) {
        return midlet.getAppProperty(text);
    }

    private static InputStream openResource(String text) {
        return "a".getClass().getResourceAsStream(text);
    }

    private static void wrapAllTexts() {
        int screenWidth2 = screenWidth;

        try {
            int var1 = screenWidth - 3 * uiImages[5].getWidth();
            if (screenWidth > screenHeight) {
                var1 -= uiImages[5].getWidth() / 2;
            }

            int var2 = (screenWidth >> 1) - (var1 >> 1);
            int var3 = screenWidth * 1 / 100;
            int var4;
            int var5 = (var4 = var2 + var3) + listIcons[currentList][0].getWidth() + var3;
            screenWidth2 = var2 + var1 - var5;
        } catch (Exception e) {
        }

        try {
            for (int var7 = 0; var7 < texts.length; var7++) {
                if (texts[var7] != null
                    && (
                        var7 == defaultButtonTextId
                            || var7 == maybeWrappedTextIdU
                            || var7 == maybeWrappedTextIdY
                            || var7 < landingHeadingTextId
                            || var7 >= whatsNewFirstTextId && var7 < bestSellersFirstTextId + bestSellerKeys.length
                    )) {
                    int var8;
                    byte var9;
                    label102: {
                        var8 = screenWidth;
                        var9 = 3;
                        int var10;
                        if ((whatsNewKeys.length <= 1 || var7 < whatsNewFirstTextId || var7 >= whatsNewFirstTextId + whatsNewKeys.length)
                            && (bestSellerKeys.length <= 1 || var7 < bestSellersFirstTextId || var7 >= bestSellersFirstTextId + bestSellerKeys.length)) {
                            if (var7 != defaultButtonTextId && var7 != maybeWrappedTextIdU && var7 != maybeWrappedTextIdY) {
                                if (var7 != landingHeadingTextId - 1) {
                                    break label102;
                                }

                                var10 = pageImages[operatorPageIndex] != null ? pageImages[operatorPageIndex].getWidth() >> 1 : screenWidth;
                            } else {
                                var9 = 2;
                                var10 = screenWidth - uiImages[9].getWidth() * 2 - 8;
                            }
                        } else {
                            var10 = screenWidth2;
                        }

                        var8 = var10;
                    }

                    texts[var7] = wrapText(texts[var7], var8, var9, true);
                    texts[var7] = removeBreakMarks(texts[var7]);
                }
            }
        } catch (Exception e2) {
        }
    }

    private static String wrapText(String text, int var1, int var2, boolean var3) {
        String text2 = "";
        int var5 = 0;
        int var6 = 0;
        if (var3) {
            text = insertCjkBreakMarks(text);
        }

        short[] shorts = computeLineBreaks(text, var1, var3);

        for (int var8 = 0; var8 < shorts[0]; var8++) {
            if (var5 != 0) {
                var6++;
                text2 = text2.trim();
                if (var6 >= var2) {
                    break;
                }

                text2 = text2 + "\n";
            }

            text2 = text2 + text.substring(var5, shorts[(var8 << 1) + 1]);
            var5 = shorts[(var8 << 1) + 1];
            if (text.length() != var5 && text.charAt(shorts[(var8 << 1) + 1]) == '\n') {
                var5++;
            }
        }

        return text2;
    }

    private static short[] computeLineBreaks(String text, int var1, boolean var2) {
        int var3 = text.length();
        short var4 = 0;
        int var5 = 1;
        int var6 = 0;
        int var7 = 0;
        boolean var8 = false;
        short var9 = 0;

        for (int var10 = 0; var10 < var3; var10++) {
            char var11;
            if ((var11 = text.charAt(var10)) == ' ') {
                var4 = (short)(var4 + getGlyphField(var11, glyphFieldWidth));
                var7 = var6;
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var6 == var3 - 2 && var4 + getGlyphField(text.charAt(var6 + 1), glyphFieldWidth) > var1) {
                    var6 = var7;
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }

                if (var4 > var1) {
                    var8 = false;

                    for (int i = var6; i >= 0 && text.charAt(i) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldWidth))) {
                        i--;
                    }

                    int var13;
                    for (var13 = 0; var6 < var3 && text.charAt(var6) == ' '; var13++) {
                        var6++;
                    }

                    if (var13 == 1 && var10 == var3 - 2) {
                        var6 = var7;
                    } else {
                        var10 = --var6;
                    }

                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '|') {
                if (!var2) {
                    break;
                }

                var4 = (short)(var4 + getGlyphField(var11, glyphFieldWidth));
                var6 = (short)var10;
                var8 = true;
                var9 = 0;
                if (var4 > var1) {
                    var8 = false;

                    for (int i2 = var6; i2 >= 0 && text.charAt(i2) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldWidth))) {
                        i2--;
                    }

                    while (var6 < var3 && text.charAt(var6) == ' ') {
                        var6++;
                    }

                    var10 = --var6;
                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - 0);
                    var4 = 0;
                }
            } else if (var11 == '\n') {
                lineBreakBuffer[var5++] = (short)var10;
                lineBreakBuffer[var5++] = var4;
                var4 = 0;
                var9 = 0;
            } else {
                int glyphField = getGlyphField(var11, glyphFieldWidth) + letterSpacing;
                var9 = (short)(var9 + glyphField);
                if ((var4 = (short)(var4 + glyphField)) > var1 && var8) {
                    var8 = false;

                    for (int i3 = var6; i3 >= 0 && text.charAt(i3) == ' '; var4 = (short)(var4 - getGlyphField(32, glyphFieldHeight))) {
                        i3--;
                    }

                    lineBreakBuffer[var5++] = (short)(var6 + 1);
                    lineBreakBuffer[var5++] = (short)(var4 - var9);
                    var4 = 0;
                    var10 = var6;
                }
            }
        }

        if (var4 != 0) {
            lineBreakBuffer[var5++] = (short)var3;
            lineBreakBuffer[var5++] = var4;
        }

        lineBreakBuffer[0] = (short)(var5 / 2);
        return lineBreakBuffer;
    }

    private static String insertCjkBreakMarks(String text) {
        String text2 = "";
        char[] chars = text.toCharArray();

        for (int i = 0; i < text.length(); i++) {
            if (chars[i] == '，' || chars[i] == '！' || chars[i] == '？' || chars[i] == '；' || chars[i] == '：') {
                text2 = text2 + chars[i];
                text2 = text2 + '|';
            } else if (chars[i] == '\b') {
                text2 = text2 + '|';
            } else if (chars[i] == '\n') {
                text2 = text2 + ' ';
            } else {
                text2 = text2 + chars[i];
            }
        }

        if (languageCodes[languageIndex].equals("ZH-TW") && text2.indexOf(124) == -1 && text2.indexOf(32) == -1 && text2.length() > 5) {
            text2 = text2.substring(0, text2.length() >> 1) + "|" + text2.substring(text2.length() >> 1, text2.length());
        }

        return text2;
    }

    private static String removeBreakMarks(String text) {
        String text2 = "";
        char[] chars = text.toCharArray();

        for (int i = 0; i < text.length(); i++) {
            if (chars[i] != '|') {
                text2 = text2 + chars[i];
            }
        }

        return text2;
    }
}
