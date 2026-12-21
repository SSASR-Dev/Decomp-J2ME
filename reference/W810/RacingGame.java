import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants, ScreenLayout {
    static boolean hasSoundQuestion = false;
    static int previousGameState;
    static int gameState;
    static int nextGameState;
    static boolean isStateChangePending;
    static boolean isStateJustEntered;
    static int stateFrameCount;
    static int stateElapsedMs;
    static boolean hasBeenPaused;
    static int redrawFrameCounter = 10;
    private static int musicRestartCountdown = 0;
    static int[] stateStack;
    static int stateStackDepth;
    static int loadJobFlags;
    static int loadStep;
    static int loadSubIndex;
    static int loadStepCount;
    static int loadProgressTotal;
    static int loadProgress;
    static int pendingLoadFlags;
    static int stateAfterLoading;
    static boolean isLoadingDone;
    static final int BOTTOM_ROW_Y = ScreenLayout.BOTTOM_ROW_Y;
    static int rightSoftKeyId = -1;
    static int leftSoftKeyId = -1;
    static String[] softKeyLabels;
    static short[] menuColumnCursors;
    static int menuCursor;
    static int menuItemCount;
    static short[] menuSelections;
    static int lastMenuState;
    static int popupSelection;
    static int popupItemCount;
    static int[] timeAttackBestTimes;
    static int[] stopAndGoBestScores;
    static int[] lastButNotLeastBestScores;
    static int unusedSavedByte1;
    static boolean isSoundEnabled;
    static int musicStartDelay;
    static int engineClassPercent;
    private static final int patternRowLength = DeviceConfig.screenWidth;
    private static int[] patternRow = new int[patternRowLength];
    static int selectedDriver;
    static int blinkHalfPeriod;
    static int blinkTimer;
    static boolean isBlinkEndless;
    static final int BLINK_HALF_PERIOD = milliToFixed(500);
    static String screenTitle;
    static String displayedScreenTitle;
    private static Image loadingBackgroundImage;
    static int descriptionTickerX;
    static final int descriptionTextY = DeviceConfig.screenHeight - 21;
    static int[] itemDescriptionIds;
    static int[] itemDescriptionWidths;
    static int[][] descriptionTable;
    static int[][] descriptionTableWidths;
    static boolean isLegalScreenSkippable;
    static boolean soundPromptChoice;
    static String loadingText;
    static String pressToContinueText;
    static boolean blinkVisibleCached;
    static final int[] mainMenuTextIds = new int[]{150, 35, 33, 34, 82, 41};
    static final int[] mainMenuTargetStates = new int[]{17, 46, 30, 31, 32, 7};
    static final int[] mainMenuDescriptionIds = new int[]{158, 160, 270, 162, 163, 164};
    static int maybeMenuSlideX;
    static int maybeMenuSlideOffset;
    static boolean maybeIsMenuSlidingOut;
    static int maybeMenuSlideCounter;
    static int menuInputDelay;
    static int menuLabelTickerX;
    static final int[] yesNoTextIdsMenu = new int[]{7, 6};
    static final int[] yesNoTextIdsRace = new int[]{16, 17};
    static final int[][] trackUnlockHintTextIds = new int[][]{{60, 61, 62, 63, 65, 66}};
    static String selectedVehicleName;
    static String[] trackInfoLines;
    static String loadingTip;
    static int carouselOffset;
    static int carouselDirection;
    static int[] vehicleUnlockHintTextIds = new int[]{93, 94, 102, 98, 97, 96};
    static byte vehicleSwitchFrame;
    static final int[] missionMenuTextIds = new int[]{194, 195, 196, 198};
    static final int[] missionMenuTargetStates = new int[]{14, 14, 14, 14};
    static final int[] missionMenuDescriptionIds = new int[]{170, 171, 172, 173};
    static final int[] playMenuTextIds = new int[]{197, 30, 193, 192, 157};
    static final int[] playMenuTargetStates = new int[]{18, 18, 14, 15, 45};
    static final int[] playMenuDescriptionIds = new int[]{166, 165, 167, 168, 169};
    static final int[] classSelectTargetStates = new int[]{14, 14, 14};
    static final int[] classSelectDescriptionIds = new int[]{68, 69, 70};
    static final int[] cupNameTextIds = new int[]{200, 201, 202, 203};
    static int[] cupPointsBefore = new int[6];
    static int[] cupPoints = new int[6];
    static final int[] CUP_POINTS_BY_PLACE = new int[]{8, 6, 4, 3, 2, 1};
    public static boolean isCupMode = false;
    public static int cupRaceIndex;
    public static boolean hasWonCup = false;
    public static int cupRank;
    static final int[][] cupUnlockHintTextIds = new int[][]{{71, 72, 73, 74}};
    static final int[][] CUP_TRACKS = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    static boolean isCupSlidingIn = false;
    static boolean isCupSlidingOut = false;
    static int cupSlideProgress = 0;
    static int displayedCup = 0;
    static int previousVehicle;
    static int displayedVehicle;
    static int maybeVehicleColumnCursor;
    static final int[] optionsLabelTextIds = new int[]{12, 16};
    static int textScrollY;
    static int aboutFirstTextId;
    static String gameVersion;
    static final int[] pauseMenuTextIds = new int[]{1, 5, 59, 3, 6, 8};
    static final int[] pauseMenuTargetStates = new int[]{-1, 9, 34, 35, 8, 7};
    static final int[] pauseMenuTextIdsNoRestart = new int[]{1, 59, 3, 6, 8};
    static final int[] pauseMenuTargetStatesNoRestart = new int[]{-1, 34, 35, 8, 7};
    static int pauseMenuCursor = 0;
    static int stateBehindOverlay;
    static final int[] inGameOptionsTextIds = new int[]{59, 60};
    static final int[] postRaceMenuTextIdsWithNext = new int[]{92, 66, 22};
    static final int[] postRaceMenuTextIds = new int[]{66, 22};
    static int nextTrackIndex;
    static boolean isCupResultFirstPage;
    static String resultHeadline;
    static String resultMessage;
    static int cupRingAnimationFrames;
    static boolean isFinalUnlockReached = false;
    static final int GRID_LABEL_TIME = milliToFixed(1000);
    static int gridIntroPhase;
    static int gridIntroTimerMs;
    static int gridIntroPair;
    static int[] cupStandingOrder = new int[6];
    static int hudBestValue;
    static int resultRowCount;
    static int resultRevealRow;
    static int resultRevealProgress;
    static int resultsPhase;
    static boolean isResultsWaitingForInput = false;
    static int[] resultRowTargetY = new int[6];
    static int[] resultRowCurrentY = new int[6];
    static int[] dynamicRoadObjects;
    static boolean hasSecondRoad;
    static boolean isOnFirstBranch;
    static int forkSlot;
    static int forkSegment;
    static int forkHeading;
    static int forkCameraX;
    static int forkCameraDepth;
    static int forkCameraY;
    static final int MAX_VISIBLE_HEADING = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static int[][] speedLines;
    static int speedLineInnerOffset;
    static int[] itemBoxLaneTargets;
    static boolean hasItemBoxInView;
    static int[][] driverStats;
    static int[][][] driverGears;
    static final int[] PROJECTILE_SPRITE_IDS = new int[]{33, 34, 35};
    static SimpleAudioPlayer simpleAudioPlayer;
    public static boolean useSoundManager = true;
    static short[][] driverGroupRecords;
    static short[] driverGroupValues;
    static short[] driverGroupSizes;
    static byte[][][] driverGroupBytes;
    static short[] trackTable;
    static short[][] unusedSheetARows;
    static short[] unusedSheetATextIds;
    static byte[][] unusedSheetBGroupStart;
    static byte[] unusedSheetBRowCount;
    static byte[] unusedSheetBHeader;
    static byte[][] unusedSheetBGroupHeader;
    static byte[][] unusedSheetBRowValues;
    static byte[][] unusedSheetBRowGroup;
    static byte[][] unusedSheetBRowFlag;
    static int[][][] unusedSheetBRowRecords;
    static short[] unusedSheetBTextIds;
    static short[][] unusedSheetBRowTextIds;
    static short[][] unusedSheetCRows;
    static short[] unusedSheetCTextIds;
    static int[] usedOpponents;
    static int usedOpponentCount;
    static final int SHARP_CURVE_ANGLE = 40 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MIN = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MAX = 15 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_DEFAULT = 10 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int MAX_HEADING_ANGLE = 25 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int UNUSED_ANGLE_20 = 20 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_HIGH_SPEED = 3 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_LOW_SPEED = 2 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_HIGH_SPEED = kmhToFixedMetersPerSecond(300);
    static final int CRASH_SPIN_LOW_SPEED = kmhToFixedMetersPerSecond(80);
    static final int ANGLE_UNITS_PER_RADIAN = (GameEngine.ANGLE_FULL_CIRCLE << DeviceConfig.fixedPointShift) / (GameEngine.FIXED_PI << 1);
    static final int STEERING_ASSIST_GAIN = GameEngine.FIXED_ONE * 4 / 10;
    static final int STEERING_GAIN = GameEngine.FIXED_ONE * 15 / 10;
    static final int UNUSED_FIXED_0_1 = GameEngine.FIXED_ONE * 1 / 10;
    static final int STEER_GAIN_HIGH_SPEED = kmhToFixedMetersPerSecond(320);
    static final int STEER_GAIN_MID_SPEED = kmhToFixedMetersPerSecond(200);
    static final int MIN_PLAYER_SPEED = kmhToFixedMetersPerSecond(20);
    static final int UNUSED_SPEED_50 = kmhToFixedMetersPerSecond(50);
    static final int[][] surfaceTypes = new int[][]{
        {10649185, 12226669, 1, 4, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10},
        {3685657, 5330215, 2, 7, DeviceConfig.screenHeight >> 3, 80, -20, 94, -10},
        {5263440, 4210752, 0, -1, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {8691364, 12832206, 3, 1, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10},
        {3436411, 5928572, 5, 10, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10}
    };
    static final int STEER_ANGLE_LIMIT = 25 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_LOW_SPEED = 19 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_MID_SPEED = 10 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_HIGH_SPEED = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_MIN_NUDGE = 1 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int[] aiSkillTable = new int[]{
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100
    };
    static final int CAMERA_LAG_MIN = GameEngine.fixedToInt(750 * -(GameEngine.FIXED_HALF >> 2));
    static final int CAMERA_LAG_RELEASE_RATE = GameEngine.FIXED_ONE * 10 / 55;
    static final int CAMERA_LAG_GROW_RATE = GameEngine.FIXED_ONE / 10;
    static final int CAMERA_LAG_ACCEL_DIVISOR = GameEngine.FIXED_ONE >> 1;
    static final int CAMERA_LAG_PULL_SCALE = GameEngine.FIXED_ONE >> 2;
    static final int SHAKE_DURATION_SIDE_HIT = milliToFixed(400);
    static final int SHAKE_DURATION_HEAVY = milliToFixed(800);
    static final int SHAKE_DURATION_LIGHT = milliToFixed(250);
    static final int screenWidth = DeviceConfig.screenWidth;
    static final int screenHeight = DeviceConfig.screenHeight - 0;
    static final int screenBottom = 0 + screenHeight;
    static final int screenCenterX = 0 + screenWidth / 2;
    static final int screenCenterY = 0 + screenHeight / 2;
    private static int backdropImageWidth;
    private static int backdropImageHeight;
    static int popupTitleTextId;
    static int popupSubtitleTextId;
    static int popupFrameIndex;
    static int[] popupItemTextIds;
    static final int FINISH_AUTO_CONTINUE_TIME = milliToFixed(8000);
    static SoundManager resultPictureAnimator;
    static boolean isResultPictureAnimating;
    static boolean isResultPictureShown;
    static int finishSequenceTimer;
    static int menuAnimationFrame = 0;
    static int eventZoneStartEvent8;
    static int eventZoneEndEvent8;
    static int[] medalTimesEvent8;
    static int eventTimerEvent8;
    static int eventZoneStartEvent7;
    static int eventZoneEndEvent7;
    static int[] medalTimesEvent7;
    static int maybeEventTimerEvent7;
    static int timeAttackZoneStart;
    static int timeAttackZoneEnd;
    static int[] timeAttackMedalTimes;
    static int timeAttackTime;
    static boolean hasNoRecordYet;
    static int driftZoneStart;
    static int driftZoneEnd;
    static int[] driftMedalScores;
    static int driftScore;
    static int stopAndGoPhaseTime1 = milliToFixed(6000);
    static final int stopAndGoPhaseTime2 = milliToFixed(8000);
    static final int STOP_AND_GO_PENALTY_COOLDOWN = milliToFixed(3000);
    static final int STOP_AND_GO_PENALTY_TIME = milliToFixed(10000);
    static int stopAndGoLightFrame;
    static int stopAndGoPhaseTimer;
    static boolean isStopAndGoPenaltyActive;
    static int stopAndGoBestScore;
    static int stopAndGoViolationCount;
    static int stopAndGoTime;
    static int lastButNotLeastScore;
    static int lastButNotLeastBestScore;
    static final int[] LAST_BUT_NOT_LEAST_POINTS_BY_POSITION = new int[]{1, 2, 3, 4, 5, 6};
    static long lastButNotLeastTickMs;
    static int tutorialRingBase;
    static int tutorialStep;
    static int isFireHeldAtStart;
    static final int TUTORIAL_STEP_DONE_TIME = 500 << DeviceConfig.fixedPointShift;
    static int eventZoneStartEvent9;
    static int eventZoneEndEvent9;
    static int[] medalTimesEvent9;
    static int maybeEventTimerEvent9;
    static final int LAST_EVENT10_CONTINUE_TIME = milliToFixed(8000);
    static int eventTimerEvent10;
    static int eventPhaseTimerEvent10;
    static int eventCounterEvent10;
    static int[] medalTimesEvent10;
    static int eventStateEvent10;
    static int eventZoneStartEvent11;
    static int eventZoneEndEvent11;
    static boolean isTutorialRace;
    static int unlockedDriverFlags;
    static int unlockedTrackFlags;
    static int unlockedClassFlags;
    static int completedCupFlags;
    static int unlockedCupFlags;
    static int[] unusedSavedInts = new int[6];
    static int[] newlyUnlockedTracks;
    static int unlockedTrackMessageIndex;
    static int unlockedDriverMessageIndex;
    static int[] newlyUnlockedDrivers;
    static int[] cupMedalFlags = new int[4];
    static int newCupFlags = 0;
    static byte[] raceTrackSlot;
    static byte[] raceTrackIndex;
    static String[] raceTrackNames;
    static byte[] raceThumbnailFrame;
    static byte[] raceSecondaryImageFrame;
    static byte[] raceVariantIndex;
    static String[] raceModeNames;
    static String[] raceModeHints;
    static byte[] raceEventType;
    static int currentRaceIndex;
    static int raceCount;
    static int selectedEventCategory;
    static int ringLimit;
    static final int[] cheatCodeKeys = new int[]{9, 9, 13, 15, 16};
    static boolean debugToggle;
    static final int[] debugCodeKeys = new int[]{7, 9, 13, 15, 16};
    static int debugCodeProgress;
    static boolean areDebugKeysEnabled;
    static final int[] itemCheatPrefixKeys = new int[]{7, 9};
    static int cheatCodeProgress;
    static boolean areCheatsEnabled;
    static boolean isInstantFinishArmed;
    static boolean isInstantFinishLocked;
    static short[][] introCameraPaths;
    static int introPathIndex;
    static int introKeyframe;
    static boolean isVibrationEnabled;
    public static StringBuffer numberBuffer;
    static final int START_BOOST_MAX_CHARGE = milliToFixed(1000);
    static int countdownTimerMs;
    static int startCountdownRemainingMs;
    static int countdownSoundTimerMs;
    static int startBoostCharge;
    static boolean isStartBoostCharging;
    static boolean useShortThousands;
    static boolean useColonSeparator;
    static final int[] CAMERA_YAW_EASE_TIME = new int[]{milliToFixed(400)};
    static final int[] CAMERA_YAW_MAX_STEP = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    static int cameraMode;
    private static int cameraLagAccumulator;
    static int unusedSavedByte14;
    static int unusedSavedByte15;
    static int hudLayout;
    static int hudElementMask;
    static int lastPlayerSegment;
    static int hudBannerTimerMs;
    static int hudBannerPercent;
    static int maybeHudBannerState;
    private static short[][][] eventShortLists;
    private static int[] checkpointTimes;
    private static int checkpointTimePopup;
    private static int checkpointTimePopupFrames;
    private static int checkpointDiffPopup;
    private static int checkpointDiffPopupFrames;
    private static int miniMapPointCount;
    private static short[] miniMapPoints;
    static int lapLabelWidth = 0;
    static final int positionBadgeYOutsideRace = DeviceConfig.screenHeight - 20;
    static int displayedRingCount = 0;
    static final int STEERING_SMOOTH_LIMIT = milliToFixed(3000);
    static short[] maybeTrackShortGroups;
    static SpriteAnimator movingHazardAnimator;
    static AlphaSpriteAnimator[] hazardEffectAnimators;
    static int movingHazardLateralA;
    static int movingHazardLateralB;
    static int movingHazardSpeedA;
    static int movingHazardSpeedB;
    static int movingHazardObjectType;
    static int hazardAnimationId;
    static int[][] boostPadPixels;
    static Image[] boostPadImages;
    static Image hazeGradientImage;
    static final int[] vehicleStats = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    static int rainIntensityLevel;
    static int rainSplashCount;
    static byte activeRainDrops;
    static int rainDropCount;
    static short[] rainDropX;
    static short[] rainDropY;
    static byte[] rainDropLife;
    static byte[] rainDropKind;
    static byte[] rainDropCorner;
    static int[] rainSplashLateral;
    static int[] rainSplashDepth;
    static short[] rainSplashSize;
    static short[] rainSplashVariant;
    static int[] rainSplashY;
    static int[] rainSplashAnimation;
    static int[] rainSplashFrame;
    static int[] rainSplashAnimationLength;
    static int rainSpeedStep;
    static int maybeWeatherDensity;
    static int weatherType;
    static boolean isWeatherEnabled;
    static final int ITEM_FLASH_LAST_TIME = milliToFixed(400);
    static final int ITEM_FLASH_PERIOD = ITEM_FLASH_LAST_TIME >> 1;
    static int weatherTimer;
    private static byte[] ribbonFlags;
    private static short[] ribbonAnchors;
    private static byte[] ribbonLinks;
    private static int[] ribbonScreenPoints;
    private static int[] ribbonScreenHalfWidth;
    private static int ribbonBufferWidth;
    private static int ribbonBufferHeight;
    private static int ribbonTextureWidth;
    private static int ribbonTextureHeight;
    private static int[] ribbonBuffer;
    private static int[] ribbonTexture;
    private static boolean isRibbonBufferDirty;
    private static int[] overlayPixels;
    private static int overlayImageHeight;
    private static int overlayImageWidth;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    static final int TRACK_OUTLINE_RADIUS_SCALE = 127 << DeviceConfig.fixedPointShift;
    static final int TRACK_OUTLINE_SCALE_X = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    static final int TRACK_OUTLINE_SCALE_Y = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    static final int TRACK_OUTLINE_TILT_ANGLE = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int TRACK_OUTLINE_HALF_SCALE = TRACK_OUTLINE_SCALE_Y / 2;
    static int[][][] trackOutlinePoints;
    static short[][] surfaceParticles;
    static int horizonAnimFrame;
    public static int sceneryRangeMin;
    public static int sceneryRangeMax;
    static int sunGlareOffset;
    static int sunScreenY;
    private static boolean isSunVisible;
    private static int sunScreenX;
    static boolean isInRaceMenu;
    static String textPackName;
    static Image[] smallImages;
    static AnimatedSprite[] fonts;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] raceSprites;
    static boolean isScreenDirty;
    static int maybeCameraPresetParam;
    static int appliedCameraHeight;
    static int targetCameraYaw;
    static int previousCameraYaw;
    static int cameraYaw;
    static int cameraYawExtra;
    static int cameraPitch;
    static int cameraPitchOffset;
    static int cameraSegment;
    static int cameraProgress;
    static int cameraLateral;
    static int maybeSmoothedPlayerValue;
    static int backgroundYawAccum;
    static int backgroundPitchAccum;
    static int maybeCameraPreset;
    static int cameraHeight;
    static int cameraDistanceBehind;
    static int maybeBoostCameraLag;
    static int lapCount;
    static int[] trackColors;
    static short[] backgroundImageIds;
    static int[][] roadsidePixels;
    static Image[] roadsideImages;
    static int fogColorGround;
    static int fogColorObjects;
    static int fogStartDistance;
    static Image[][] unusedImageGroups;
    static int roadHalfWidth;
    static int shoulderWidth;
    static int maybeOverlayColor;
    static byte laneDivisions;
    static int laneWidth;
    static int segmentCount;
    static int totalSegments;
    static int objectSlotsPerSegment;
    static int[] segmentCurve;
    static int[] segmentSlope;
    static byte[] segmentRoadFlags;
    static int[] trackLongTableA;
    static int[] trackLongPairTable;
    static int[] maybeBranchTableA;
    static int[] maybeBranchTableB;
    static int[][] trackNameTextIds;
    static int[][] trackInfoB;
    static int[][] trackInfoC;
    static int[][] trackInfoD;
    static int[][] trackInfoE;
    static int[][] trackInfoF;
    static int[][] trackInfoG;
    static int[][] trackInfoH;
    static int[][] trackInfoI;
    static int[][] trackInfoJ;
    static int[][][] eventParams;
    static int[][][] eventLapBonus;
    static int[][] eventLapBonusCount;
    static int[][][] eventCollectibles;
    static int[][] eventCollectibleCount;
    static int[][][] eventExtraInts;
    static int[][] eventExtraIntCount;
    static byte[][][] eventsByType;
    static int[] slotSegmentIndex;
    static int[] slotCameraX;
    static int[] slotCameraDepth;
    static int[] maybeSlotCameraY;
    static int[] slotDirX;
    static int[] slotDirZ;
    static int[] slotDirY;
    static int[] slotPerspectiveScale;
    static int[] maybeSlotStripBottomY;
    static int[] slotViewLeft;
    static int[] slotViewWidth;
    static short[] slotEntityCount;
    static RaceEntity[][] slotEntities;
    static int roadTopY;
    static int[] slotSpriteScale;
    static int[] slotLeftEdge;
    static int[] slotRightEdge;
    static int[] slotScreenX;
    static int[] slotScreenY;
    static int[] slotScreenWidth;
    static int sceneryObjectCount;
    static int[] sceneryElementCounts;
    static short[][][] sceneryElements;
    static short[][] sceneryCollisionExtents;
    static int surfaceStyleCount;
    static int[] maybeSurfaceStyleSizes;
    static int[][] surfaceStyleColors;
    static byte[] surfaceStyleFlags;
    static int roadPaletteCount;
    static int[] roadPalettes;
    static int[] segmentPaletteA;
    static int[] segmentPaletteB;
    static byte[] maybeSegmentByteN;
    static int trackWord80;
    static int trackSmallTableCount;
    static byte[] trackSmallTableBytes;
    static short[] trackSmallTableShorts;
    static short[] segmentObjects;
    static byte[] itemBoxCollectedMask;
    static byte[] ringCollectedMask;
    static int[] segmentHazardHit;
    static byte[] segmentSurfaceStyle;
    static byte[] maybeSegmentByteS;
    static int[] slotHeading;
    static byte[] segmentRoadsideImage;
    static int horizonSpriteId;
    static int horizonSpriteY;
    static int backgroundScrollOffset;
    static int backgroundScrollX;
    static int horizonTopY;
    static int skyLayerWidth;
    static int backgroundPixelsPerDegree;
    static int skyLayerSpriteId;
    static int skyLayerStartAnimation;
    static int skyLayerAnimation;
    static int foregroundLayerSpriteId;
    static int foregroundLayerAnimation;
    static int horizonScrollX;
    static int maybeBackgroundYOffset;
    static int horizonScrollXAnimated;
    static int horizonAnimationOffset;
    static int horizonWidth;
    static int skyScrollFactor;
    static int skyColor;
    static int[] spriteBoundsScratch;
    static int trackSkippedBlockCount;
    static int[][] trackSkippedBlocks;
    static RaceEntity playerRacer;
    static int postDriftLeanFrame;
    static int postDriftLeanDirection;
    static RaceEntity[] racers;
    static RaceEntity[] itemProjectiles;
    static int[] racerGridOrder;
    static int raceStartPhase;
    static int playerSpriteId;
    static int playerSecondarySpriteId;
    static boolean isSharpCurveAhead;
    static boolean isRaceLoaded;
    static int frameDeltaFixed;
    static int raceFrameCount;
    static boolean[] menuSpriteRequired;
    static int[] menuSpriteLoadOptions;
    static boolean[] soundLoaded;
    static boolean[] raceSpriteFlags;
    static int[] scanlineBuffer;
    static AnimatedSprite hudSprite61;
    static int[] racerTotalTimes;
    static int aiDifficultyPercent;
    static int racePhase;
    static int lastPlayerPosition;
    static long paceTimerStartMs;
    static int raceMusicId;
    static long UNUSED_TIMESTAMP_C;
    static int musicRetryCount;
    static boolean isMusicSuppressed;
    static int driftCameraYaw;
    static int screenShakeDuration;
    static int screenShakeTimer;
    static int screenShakeX;
    static int screenShakeY;
    static int screenShakeDirection;
    static int screenShakeStrength;
    static int viewOffsetX;
    static int viewOffsetY;
    static int viewLeft;
    static int viewTop;
    static int viewWidth;
    static int viewHeight;
    static int viewBottom;
    static int viewTopY;
    static int viewLeftX;
    static int cameraPresetValue;
    static boolean isScreenOffsetApplied;
    static boolean isRaceFinished;
    static boolean isEventSuccess;
    static int[] medalTimesMs;
    static int[] lapTimes;
    static int maybeLapTimeDisplayTimer;
    static boolean isTimerRunning;
    static int lapTimeBlinkTimer;
    static int bestLapTime;
    static boolean maybeDrawMenuBackgroundOverRace;
    static Image menuBackgroundImage;
    static int weatherChanceType2;
    static int weatherClearThreshold;
    static int weatherChanceType3;
    static int weatherParamMin;
    static int weatherParamMax;
    static int weatherIntensity;
    static int maybeTrackLoadRandomValue;
    static int currentSurfaceType;
    static short[] maybeTrackTriples;
    static int SLOPE_FIXED_ONE;
    public static boolean isMenuRepaintRequested = false;
    private static boolean isMoreGamesNew = true;
    static byte[] maybeSegmentFlagsU;
    private static int lastLeftStripColor;
    private static int lastRightStripColor;
    static int[] maybeLayoutOffsetTable = null;

    private static void readSoundQuestionProperty() {
        hasSoundQuestion = true;

        try {
            String text;
            if ((text = GloftSORA.instance.getAppProperty("HAS-SOUND-QUESTION")) != null) {
                text = text.trim();
            }

            if (text != null && text.length() != 0 && text.compareTo("0") == 0) {
                hasSoundQuestion = false;
            }
        } catch (Exception e) {
        }
    }

    private static void initStateMachine() {
        gameState = 1;
        previousGameState = -1;
        nextGameState = -1;
        isStateChangePending = false;
        isStateJustEntered = true;
        stateFrameCount = 0;
        stateElapsedMs = 0;
    }

    private static void requestState(int var0) {
        nextGameState = var0;
        isStateChangePending = true;
    }

    private static void dispatchState(int var0) throws Exception {
        if (var0 == 4) {
            redrawFrameCounter = 0;
        }

        if (var0 == 2 && redrawFrameCounter < 200) {
            isScreenDirty = true;
            redrawFrameCounter++;
        }

        switch (gameState) {
            case -1:
                stateExit(var0);
            case 0:
            case 11:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 44:
            default:
                break;
            case 1:
                stateBoot(var0);
                break;
            case 2:
                stateLegalScreens(var0);
                break;
            case 3:
                stateSoundPrompt(var0);
                break;
            case 4:
                stateLoading(var0);
                break;
            case 5:
                stateTitle(var0);
                break;
            case 6:
                stateMainMenu(var0);
                break;
            case 7:
                stateConfirmQuit(var0);
                break;
            case 8:
                stateConfirmBackToMenu(var0);
                break;
            case 9:
                stateConfirmRetry(var0);
                break;
            case 10:
                stateConfirmReset(var0);
                break;
            case 12:
                stateTrackSelect(var0);
                break;
            case 14:
                stateVehicleSelect(var0);
                break;
            case 15:
                stateMissionSelect(var0);
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                statePlayMenu(var0);
                break;
            case 18:
                stateClassSelect(var0);
                break;
            case 30:
                stateOptions(var0);
                break;
            case 31:
                stateHelp(var0);
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                statePauseMenu(var0);
                break;
            case 34:
                stateInGameOptions(var0);
                break;
            case 35:
                stateInGameHelp(var0);
                break;
            case 36:
                statePostRaceMenu(var0);
                break;
            case 37:
                stateRatePrompt(var0);
                break;
            case 38:
                stateCupResult(var0);
                break;
            case 39:
                stateRaceGridIntro(var0);
                break;
            case 40:
                stateRaceBriefing(var0);
                break;
            case 41:
                stateRaceCountdown(var0);
                break;
            case 42:
                stateRacing(var0);
                break;
            case 43:
                stateRaceResults(var0);
                break;
            case 45:
                stateConfirmTutorial(var0);
                break;
            case 46:
                stateMoreGames(var0);
        }

        switch (gameState) {
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 30:
            case 31:
            case 32:
                if ((gameState != 7 || !isInRaceMenu) && var0 == 1) {
                    if (musicRestartCountdown == 0) {
                        playSound(0, 5, true);
                        musicRestartCountdown = -1;
                    } else if (musicRestartCountdown > 0) {
                        musicRestartCountdown--;
                    }
                }
            case 8:
            case 9:
            case 11:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 40:
            default:
                break;
            case 39:
            case 41:
            case 42:
                if (var0 == 1) {
                    boolean var1 = playerRacer.powerState != 32;
                    if (musicRestartCountdown == 0 && !isRaceFinished) {
                        if (var1) {
                            playSound(0, raceMusicId, false);
                        } else {
                            playSound(0, 4, true);
                        }

                        musicRestartCountdown = -1;
                    } else {
                        if (musicRestartCountdown > 0) {
                            musicRestartCountdown--;
                        }

                        if (musicRestartCountdown < 0) {
                            if (isMusicSuppressed) {
                                if (-UNUSED_TIMESTAMP_C + System.currentTimeMillis() >= 30000L) {
                                    isMusicSuppressed = false;
                                    musicRetryCount = -1;
                                    UNUSED_TIMESTAMP_C = 0L;
                                }
                            } else if (var1 && !isRaceFinished) {
                                restartMusicIfStopped(0, raceMusicId);
                            }
                        }
                    }
                }
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            menuAnimationFrame++;
            raceFrameCount++;
        }
    }

    private static void runFrame() throws Exception {
        if (isStateJustEntered) {
            musicStartDelay = 0;
            if (gameState != 42) {
                GameEngine.clearKeyStates();
            }

            isStateJustEntered = false;
            stateFrameCount = 0;
            stateElapsedMs = 0;
            dispatchState(0);
        }

        if (GameEngine.hasJustResumed) {
            musicStartDelay = 2000;
        }

        dispatchState(1);
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
        dispatchState(2);
        if (isStateChangePending) {
            dispatchState(3);
            isStateChangePending = false;
            isStateJustEntered = true;
            previousGameState = gameState;
            gameState = nextGameState;
            nextGameState = -1;
        }

        drawSoftKeys(GameEngine.graphics);
        stateFrameCount++;
        stateElapsedMs = stateElapsedMs + GameEngine.frameDeltaMs;
        if (useSoundManager) {
            SoundManager.update();
        } else if (simpleAudioPlayer != null) {
            simpleAudioPlayer.updateWithoutThread();
        }
    }

    public final void pause() {
        super.pause();
        hasBeenPaused = true;

        try {
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            stopAllSounds();
            dispatchState(5);
            SoundManager.postRelease(0);
        } catch (Exception e) {
        }
    }

    public final void resume() {
        super.resume();
        GameEngine.hasJustResumed = true;
        musicRestartCountdown = 12;
        pauseMenuCursor = 0;

        try {
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            dispatchState(4);
        } catch (Exception e) {
        }
    }

    private static void initStateStack() {
        stateStack = new int[32];
        stateStackDepth = 0;
    }

    private static void pushState(int var0) {
        if (stateStackDepth < 32) {
            requestState(var0);
            stateStack[stateStackDepth++] = var0;
        }
    }

    private static void popState() {
        if (stateStackDepth > 0) {
            requestState(stateStack[--stateStackDepth - 1]);
        }
    }

    private static void pushOrRewindToState(int var0) {
        int stateStackDepth2 = stateStackDepth;
        boolean var2 = false;

        for (int var3 = stateStackDepth2; var3 > 1; var3--) {
            if (var0 == stateStack[var3 - 2]) {
                var2 = true;
                stateStackDepth = var3;
                break;
            }
        }

        if (var2) {
            popState();
        } else {
            pushState(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? stateStack[var0 - 1] : 0;
    }

    private static void startLoading(int var0) {
        isLoadingDone = false;
        loadProgress = 0;
        loadStep = 0;
        loadSubIndex = 0;
        loadJobFlags = var0;
        loadStepCount = getLoadStepCount(loadJobFlags);
        loadProgressTotal = getLoadProgressTotal(loadJobFlags);
    }

    private static void setLoadingTarget(int var0, int var1) {
        pendingLoadFlags = var0;
        stateAfterLoading = var1;
    }

    private static int getLoadStepCount(int var0) {
        if ((var0 & 2) != 0) {
            return 56;
        } else if ((var0 & 4) != 0) {
            return 18;
        } else {
            return (var0 & 8) != 0 ? 56 : 0;
        }
    }

    private static int getLoadProgressTotal(int var0) {
        if ((var0 & 2) != 0) {
            return 241;
        } else if ((var0 & 4) != 0) {
            return 142;
        } else {
            return (var0 & 8) != 0 ? 241 : 0;
        }
    }

    private static boolean isLoadingDone() {
        return isLoadingDone;
    }

    private static void stepLoading() throws Exception {
        if ((loadJobFlags & 2) != 0) {
            loadRaceStep(false);
        } else if ((loadJobFlags & 8) != 0) {
            loadRaceStep(true);
        } else if ((loadJobFlags & 4) != 0) {
            loadMenuStep();
        }

        if (!isLoadingDone) {
            loadProgress++;
            loadStep++;
            boolean var0;
            if (var0 = loadStep >= loadStepCount) {
                loadProgress = loadProgressTotal;
                if ((loadJobFlags & 2) != 0) {
                    loadJobFlags &= -3;
                } else if ((loadJobFlags & 4) != 0) {
                    loadJobFlags &= -5;
                } else if ((loadJobFlags & 8) != 0) {
                    loadJobFlags &= -9;
                }

                if (loadJobFlags == 0) {
                    isLoadingDone = true;
                    return;
                }

                loadStep = 0;
                loadStepCount = getLoadStepCount(loadJobFlags);
            }
        }
    }

    private static AnimatedSprite loadSprite(int var0, int var1, int var2, boolean var3, boolean var4) {
        return loadSpriteImpl(var0, var1, var2, var3, var4);
    }

    private static AnimatedSprite loadSpriteImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).load(GameEngine.readPackEntry(var0), 0);

        for (int var6 = 0; var1 >> var6 != 0; var6++) {
            if ((var1 >> var6 & 1) != 0) {
                if (var2 != 255) {
                    int[] ints = sprite.palettes[var6];

                    for (int var8 = 0; var8 < ints.length; var8++) {
                        if (ints[var8] != 16253176) {
                            ints[var8] &= 16777215;
                            ints[var8] |= var2 << 24;
                        }
                    }
                }

                if (var3) {
                    sprite.buildModuleImages(var6, 0, -1, -1);
                }
            }
        }

        if (var1 == 0 && var3) {
            sprite.buildModuleImages(0, 0, -1, -1);
        }

        if (var3 && var4) {
            sprite.releasePixelData();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.init(23);
            SoundManager.setMasterVolume(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRace(int var0, boolean var1) {
        markSpriteForRaceEx(var0, var1, false);
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        raceSpriteFlags[var0 << 2] = true;
        raceSpriteFlags[(var0 << 2) + 1] = var1;
        raceSpriteFlags[(var0 << 2) + 2] = var2;
    }

    private static void loadRaceSprite(int var0, boolean var1) throws Exception {
        raceSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void unloadRaceSprite(int var0) {
        raceSprites[var0] = null;
    }

    private static void requireMenuSprite(int var0) {
        if (var0 >= 0) {
            menuSpriteRequired[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            int var4;
            var1 = (var4 = var1 & 65535) | (var2 ? 65536 : 0) | (var3 ? 131072 : 0);
            menuSpriteRequired[var0] = true;
            menuSpriteLoadOptions[var0] = var1;
        }
    }

    private static void prepareRequiredSprite(int var0) {
        if (var0 >= 0) {
            AnimatedSprite sprite = menuSprites[var0];
            int var2;
            boolean var3 = ((var2 = menuSpriteLoadOptions[var0]) & 65536) != 0;
            boolean var4 = (var2 & 131072) != 0;
            var2 &= 65535;

            for (int var5 = 0; var2 >> var5 != 0; var5++) {
                if ((var2 >> var5 & 1) != 0 && var3) {
                    sprite.buildModuleImages(var5, 0, -1, -1);
                }
            }

            if (var2 == 0 && var3) {
                sprite.buildModuleImages(0, 0, -1, -1);
            }

            if (var3 && var4) {
                sprite.releasePixelData();
            }
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).load(GameEngine.readPackEntry(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.buildModuleImages(var5, var2, var3, -1);
            }

            sprite.releasePixelData();
        }

        return sprite;
    }

    private static void loadMenuSprite(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].buildModuleImages(0, 0, -1, -1);
        menuSprites[var0].releasePixelData();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].releaseTables();
            }

            menuSprites[var0] = null;
        }
    }

    private static void loadSoundEffect(int var0) throws Exception {
        if (useSoundManager) {
            int var1 = var0;
            String text = "/8";
            SoundManager.loadSoundFromPack("/8", var1, DeviceConfig.preloadSoundPlayers);
        } else {
            byte[] bytes = GameEngine.readPackEntry(var0);
            if (simpleAudioPlayer == null) {
                simpleAudioPlayer = new SimpleAudioPlayer(23, false);
            }

            SimpleAudioPlayer.setSoundData(var0, bytes, SimpleAudioPlayer.formatForId(var0));
        }
    }

    private static void loadSoftKeyLabels() {
        softKeyLabels = new String[4];
        softKeyLabels[0] = GameEngine.getString(1);
        softKeyLabels[1] = GameEngine.getString(0);
        softKeyLabels[2] = GameEngine.getString(2);
        softKeyLabels[3] = GameEngine.getString(5);
    }

    private static void setSoftKeys(int var0, int var1) {
        leftSoftKeyId = var0;
        rightSoftKeyId = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? softKeyLabels[var0] : null;
    }

    private static void drawSoftKeys(Graphics g) {
        if (leftSoftKeyId >= 0) {
            String text;
            if ((text = getSoftKeyLabel(leftSoftKeyId)) != null) {
                fonts[1].setCurrentPalette(1);
                AnimatedSprite sprite = fonts[1];
                int var3 = BOTTOM_ROW_Y;
                String text2 = text;
                Graphics g2 = g;
                sprite.drawString(g2, text2, 2, var3, 36, true);
            }

            if (leftSoftKeyId == 4 && !isRaceFinished) {
                AnimatedSprite sprite2 = menuSprites[5];
                int screenHeight2 = DeviceConfig.screenHeight;
                Graphics g3 = g;
                sprite2.drawFrame(g3, 0, 2, screenHeight2, 0, 0, 0);
            }
        }

        String text3;
        if (rightSoftKeyId >= 0 && (text3 = getSoftKeyLabel(rightSoftKeyId)) != null) {
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite3 = fonts[1];
            int var11 = DeviceConfig.screenWidth - 2;
            int var12 = BOTTOM_ROW_Y;
            int var13 = var11;
            String text4 = text3;
            Graphics g4 = g;
            sprite3.drawString(g4, text4, var13, var12, 40, true);
        }
    }

    private static void drawMenuBackground(int var0) {
        if ((var0 & 1) != 0) {
            drawBackgroundStripes(0, DeviceConfig.screenHeight / 14 + 1);
        }
    }

    private static void drawBackgroundStripes(int var0, int var1) {
        for (int var2 = 0; var2 < var1; var2++) {
            int var3 = var0 + var2 * 14;
            Image menuBackgroundImage2 = menuBackgroundImage;
            GameEngine.drawImage(GameEngine.graphics, menuBackgroundImage2, 0, var3, 20);
        }
    }

    private static void initMenu(int var0) {
        if (menuColumnCursors == null) {
            menuColumnCursors = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                menuColumnCursors[var1] = 0;
            }
        }

        maybeMenuSlideCounter = var0;
        menuCursor = 0;
        menuItemCount = var0;
        maybeMenuSlideX = DeviceConfig.screenWidth;
        maybeMenuSlideOffset = 0;
        maybeIsMenuSlidingOut = false;
    }

    private static void setMenuCursor(int var0) {
        if (var0 >= menuItemCount && menuItemCount != 0) {
            var0 %= menuItemCount;
        }

        menuCursor = var0;
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return handleMenuNavigation(var0, -1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return handleMenuNavigation(var0, -1, var1, var2, var3, false);
    }

    private static boolean handleMenuInputWithFlags(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return handleMenuNavigation(var0, -1, var1, var2, var3, var4);
    }

    private static boolean handleMenuNavigation(int var0, int var1, int var2, int var3, boolean var4, boolean var5) {
        int justReleasedKey = GameEngine.getJustReleasedKey();
        if (var4) {
            switch (justReleasedKey) {
                case 1:
                case 8:
                    justReleasedKey = 3;
                    break;
                case 2:
                case 14:
                    justReleasedKey = 4;
                    break;
                case 3:
                case 10:
                    justReleasedKey = 1;
                    break;
                case 4:
                case 12:
                    justReleasedKey = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11);
        boolean var8 = false;
        if ((var2 & 1) != 0) {
            if (keyHeld || justReleasedKey != 1 && justReleasedKey != 8) {
                if (keyHeld || justReleasedKey != 2 && justReleasedKey != 14) {
                    if (keyHeld || justReleasedKey != 3 && justReleasedKey != 10) {
                        if (!keyHeld && (justReleasedKey == 4 || justReleasedKey == 12) && var0 > 1) {
                            menuColumnCursors[menuCursor] = (short)((menuColumnCursors[menuCursor] + 1) % var0);
                            var8 = true;
                        }
                    } else if (var0 > 1) {
                        menuColumnCursors[menuCursor] = (short)((menuColumnCursors[menuCursor] - 1 + var0) % var0);
                        var8 = true;
                    }
                } else if (menuItemCount > 1) {
                    int menuCursor2 = menuCursor;

                    do {
                        menuCursor = (menuCursor + 1) % menuItemCount;
                    } while ((var1 & 1 << menuCursor) == 0 && menuCursor != menuCursor2);

                    if (menuCursor2 != menuCursor) {
                        var8 = true;
                    }
                }
            } else {
                int menuCursor3 = menuCursor;

                do {
                    menuCursor = (menuCursor - 1 + menuItemCount) % menuItemCount;
                } while ((var1 & 1 << menuCursor) == 0 && menuCursor != menuCursor3);

                if (menuCursor3 != menuCursor) {
                    var8 = true;
                }
            }

            if (var8) {
                isScreenDirty = true;
                resetDescriptionTicker();
                menuLabelTickerX = 0;
                textScrollY = 40;
            }
        }

        if ((var2 & 2) != 0 && (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11)) {
            if (gameState != 33 || (popupItemTextIds.length != 5 || menuCursor != 1) && (popupItemTextIds.length != 6 || menuCursor != 2)) {
                if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (gameState != 33 || menuCursor != 0)) {
                    playSoundWithPriority(1, 20, false, 15);
                }

                menuLabelTickerX = 0;
                return true;
            } else {
                isScreenDirty = true;
                setSoundEnabled(!isSoundEnabled());
                if (!isSoundEnabled()) {
                    stopAllSounds();
                } else {
                    playSoundWithPriority(1, 20, false, 15);
                }

                return false;
            }
        } else {
            if ((var2 & 4) != 0 && justReleasedKey == 19) {
                popState();
                menuLabelTickerX = 0;
            }

            return false;
        }
    }

    private static void initPopup(int var0) {
        popupSelection = 0;
        popupItemCount = var0;
    }

    private static void setPopupItems(int var0, int[] ints) {
        popupFrameIndex = var0;
        popupItemTextIds = ints;
    }

    private static void resetPopupCursor(int var0) {
        popupSelection = var0;
        isScreenDirty = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return handlePopupInput(var0, var1, false);
    }

    private static boolean handlePopupInput(int var0, int var1, boolean var2) {
        int justReleasedKey = GameEngine.getJustReleasedKey();
        if (var2) {
            switch (justReleasedKey) {
                case 1:
                case 8:
                    justReleasedKey = 3;
                    break;
                case 2:
                case 14:
                    justReleasedKey = 4;
                    break;
                case 3:
                case 10:
                    justReleasedKey = 1;
                    break;
                case 4:
                case 12:
                    justReleasedKey = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11);
        boolean var5 = false;
        if ((var0 & 1) != 0) {
            if (keyHeld || justReleasedKey != 1 && justReleasedKey != 8) {
                if (!keyHeld && (justReleasedKey == 2 || justReleasedKey == 14) && popupItemCount > 1) {
                    popupSelection = (popupSelection + 1) % popupItemCount;
                    var5 = true;
                }
            } else if (popupItemCount > 1) {
                popupSelection = (popupSelection - 1 + popupItemCount) % popupItemCount;
                var5 = true;
            }

            if (var5) {
                isScreenDirty = true;
            }
        }

        if ((var0 & 2) == 0 || justReleasedKey != 18 && justReleasedKey != 5 && justReleasedKey != 11) {
            if ((var0 & 4) != 0 && justReleasedKey == 19) {
                popState();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    playSoundWithPriority(1, 20, false, 0);
                }

                try {
                    Thread.sleep(200L);
                } catch (InterruptedException var6) {
                    var6.printStackTrace();
                }
            }

            return true;
        }
    }

    private static void saveModeRecords() {
        if (stopAndGoBestScores != null) {
            byte[] bytes;
            (bytes = new byte[stopAndGoBestScores.length * 4 + lastButNotLeastBestScores.length * 4 + 1])[0] = (byte)(
                stopAndGoBestScores.length + lastButNotLeastBestScores.length
            );

            for (int var1 = 0; var1 < stopAndGoBestScores.length; var1++) {
                writeIntLE(bytes, 1 + var1 * 4, stopAndGoBestScores[var1]);
            }

            for (int var2 = 0; var2 < lastButNotLeastBestScores.length; var2++) {
                writeIntLE(bytes, 1 + var2 * 4 + stopAndGoBestScores.length * 4, lastButNotLeastBestScores[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void loadModeRecords() {
        byte[] bytes = GameEngine.loadRms("Sonic_Racing_Mode_Record");
        if (stopAndGoBestScores != null) {
            if (bytes != null && bytes[0] == stopAndGoBestScores.length + lastButNotLeastBestScores.length) {
                for (int var1 = 0; var1 < stopAndGoBestScores.length; var1++) {
                    stopAndGoBestScores[var1] = readIntLE(bytes, 1 + var1 * 4);
                }

                for (int var2 = 0; var2 < lastButNotLeastBestScores.length; var2++) {
                    lastButNotLeastBestScores[var2] = readIntLE(bytes, 1 + var2 * 4 + stopAndGoBestScores.length * 4);
                }
            } else {
                saveModeRecords();
            }
        }
    }

    private static void saveTimeAttackRecords() {
        if (timeAttackBestTimes != null) {
            byte[] bytes;
            (bytes = new byte[timeAttackBestTimes.length * 4 + 1])[0] = (byte)timeAttackBestTimes.length;

            for (int var1 = 0; var1 < timeAttackBestTimes.length; var1++) {
                writeIntLE(bytes, 1 + var1 * 4, timeAttackBestTimes[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void loadTimeAttackRecords() {
        byte[] bytes = GameEngine.loadRms("Sonic_Racing_Time_Attack");
        if (timeAttackBestTimes != null) {
            if (bytes != null && bytes[0] == timeAttackBestTimes.length) {
                for (int var1 = 0; var1 < timeAttackBestTimes.length; var1++) {
                    timeAttackBestTimes[var1] = readIntLE(bytes, 1 + var1 * 4);
                }
            } else {
                saveTimeAttackRecords();
            }
        }
    }

    private static void saveGameData() {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)unusedSavedByte1;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)unusedSavedByte14;
        bytes[15] = (byte)unusedSavedByte15;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(isMoreGamesNew ? 1 : 0);
        writeIntLE(bytes, 19, unlockedCupFlags);

        for (int var1 = 0; var1 < 6; var1++) {
            writeIntLE(bytes, 23 + var1 * 4, unusedSavedInts[var1]);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            writeIntLE(bytes, 47 + var2 * 4, cupMedalFlags[var2]);
        }

        writeIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET, newCupFlags);
        bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] = (byte)(isVibrationEnabled() ? 1 : 0);
        GameEngine.saveRms("Sonic_Racing", bytes);
    }

    private static boolean loadSaveData() throws Exception {
        byte[] bytes;
        if ((bytes = GameEngine.loadRms("Sonic_Racing")) == null) {
            resetSaveData();
            saveGameData();
            return false;
        }

        if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
            resetSaveData();
            saveGameData();
            return false;
        }

        unusedSavedByte1 = bytes[1];
        unlockedDriverFlags = readIntLE(bytes, 2);
        unlockedTrackFlags = readIntLE(bytes, 6);
        unlockedClassFlags = readIntLE(bytes, 10);
        unusedSavedByte14 = bytes[14];
        unusedSavedByte15 = bytes[15];
        completedCupFlags = readIntLE(bytes, 16);
        isMoreGamesNew = bytes[17] > 0;
        unlockedCupFlags = readIntLE(bytes, 19);

        for (int var1 = 0; var1 < 6; var1++) {
            unusedSavedInts[var1] = readIntLE(bytes, 23 + var1 * 4);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            cupMedalFlags[var2] = readIntLE(bytes, 47 + var2 * 4);
        }

        newCupFlags = readIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET);
        setVibrationEnabled(bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] == 1);
        return true;
    }

    private static void writeIntLE(byte[] bytes, int var1, int var2) {
        for (int var3 = 0; var3 < 4; var3++) {
            bytes[var1 + var3] = (byte)(var2 & 0xFF);
            var2 >>= 8;
        }
    }

    private static int readIntLE(byte[] bytes, int var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            var2 += (bytes[var1 + var3] & 255) << 8 * var3;
        }

        return var2;
    }

    private static void setSoundEnabled(boolean var0) {
        isSoundEnabled = var0;
    }

    private static boolean isSoundEnabled() {
        return isSoundEnabled;
    }

    static boolean isSoundPlaying(int var0) {
        if (isSoundEnabled()) {
            try {
                if (useSoundManager) {
                    return SoundManager.isChannelPlaying(var0);
                }

                return SimpleAudioPlayer.isPlaying();
            } catch (Exception e) {
            }
        }

        return false;
    }

    private static void prepareSound(int var0, int var1) {
        prepareSoundWithPriority(var0, var1, 0);
    }

    private static void prepareSoundWithPriority(int var0, int var1, int var2) {
        if (isSoundEnabled() && useSoundManager) {
            try {
                SoundManager.postPrepare(var0, var1, var2);
                return;
            } catch (Exception e) {
            }
        }
    }

    private static int getSoundPriority(int var0) {
        byte var1 = 0;
        switch (var0) {
            case 11:
                var1 = 1;
                break;
            case 12:
            case 18:
            default:
                var1 = 0;
                break;
            case 13:
                var1 = 8;
                break;
            case 14:
                var1 = 6;
                break;
            case 15:
                var1 = 9;
                break;
            case 16:
                var1 = 10;
                break;
            case 17:
                var1 = 4;
                break;
            case 19:
                var1 = 7;
                break;
            case 20:
                var1 = 5;
                break;
            case 21:
                var1 = 2;
                break;
            case 22:
                var1 = 3;
        }

        return var1;
    }

    static void playSound(int var0, int var1, boolean var2) {
        playSoundWithPriority(var0, var1, var2, 0);
    }

    static void playSoundWithPriority(int var0, int var1, boolean var2, int var3) {
        int var4 = var0;
        switch (var1) {
            case 10:
            case 15:
            case 16:
            case 17:
                var4 = 1;
            case 11:
            case 12:
            case 13:
            case 14:
        }

        if (isSoundEnabled()
            && (musicRestartCountdown <= 0 || var4 != 0)
            && (!isMusicSuppressed || var4 != 0 || var1 == 5 || var1 == 4 || var1 == 6 || var1 == 7)) {
            try {
                if (var4 != 1 || !SoundManager.isChannelPlaying(1) || getSoundPriority(var1) >= getSoundPriority(SoundManager.getChannelSoundId(1))) {
                    SoundManager.postPlay(var4, var1, var2 ? 0 : 1, 100, var3);
                }
            } catch (Exception e) {
            }
        }
    }

    static void stopSoundChannel(int var0) {
        try {
            if (!useSoundManager) {
                if (simpleAudioPlayer != null) {
                    simpleAudioPlayer.queueStop();
                }

                return;
            }

            SoundManager.postStop(var0);
        } catch (Exception e) {
        }
    }

    private static void stopAllSounds() {
        getPlayingSoundId(0);
        if (useSoundManager) {
            stopSoundChannel(0);
            stopSoundChannel(1);
            if (getPlayingSoundId(1) != 20) {
                stopSoundChannel(1);
                return;
            }
        } else if (simpleAudioPlayer != null) {
            simpleAudioPlayer.queueStop();
        }
    }

    static int getPlayingSoundId(int var0) {
        if (isSoundEnabled()) {
            if (useSoundManager) {
                return SoundManager.getChannelSoundId(var0);
            }

            if (simpleAudioPlayer == null) {
                simpleAudioPlayer = new SimpleAudioPlayer(23, false);
            }

            return simpleAudioPlayer.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void restartMusicIfStopped(int var0, int var1) {
        if (musicStartDelay <= 0 && !isMusicSuppressed && isSoundEnabled && !isSoundPlaying(var0) && musicRestartCountdown < 0) {
            musicRetryCount++;
            if (musicRetryCount > 1) {
                isMusicSuppressed = true;
                UNUSED_TIMESTAMP_C = System.currentTimeMillis();
                return;
            }

            playSound(var0, var1, false);
        }
    }

    private static void drawRaceFrame() {
        drawRoadScene(false);
        if (maybeDrawMenuBackgroundOverRace) {
            drawMenuBackground(1);
        }

        drawWeather();
        if (!isRaceFinished) {
            drawHud();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }

        if (isRaceFinished) {
            drawFinishOverlay();
        }
    }

    private static void updateRaceFrame() throws Exception {
        frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
        if (!isRaceFinished) {
            switch (getRaceEventType(currentRaceIndex)) {
                case 0:
                    if (playerRacer.lap > lapCount) {
                        isRaceFinished = true;
                        playSoundWithPriority(1, 10, false, 0);
                        isEventSuccess = isPlayerOnPodium();
                    }
                    break;
                case 1:
                    updateTimeAttack(frameDeltaFixed);
                    break;
                case 2:
                    if (playerRacer.lap > lapCount) {
                        isRaceFinished = true;
                        isEventSuccess = playerRacer.ringCount >= eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1];
                    }
                    break;
                case 3:
                    updateDriftContest(frameDeltaFixed);
                    break;
                case 4:
                    updateStopAndGo(frameDeltaFixed);
                    break;
                case 5:
                    updateLastButNotLeast();
                    break;
                case 6:
                    updateTutorial(frameDeltaFixed);
                    break;
                case 7:
                    maybeUpdateEvent7(frameDeltaFixed);
                    break;
                case 8:
                    maybeUpdateEvent8(frameDeltaFixed);
                    break;
                case 9:
                    maybeUpdateEvent9(frameDeltaFixed);
                    break;
                case 10:
                    maybeUpdateEvent10(frameDeltaFixed);
                    break;
                case 11:
                    maybeUpdateEvent11();
            }

            if (isRaceFinished) {
                startFinishSequence();
            }
        }

        if (!isRaceFinished) {
            for (int var0 = 0; var0 < racers.length; var0++) {
                int var1 = racers[var0].lap;
                if (racers[var0].lap <= lapCount) {
                    racerTotalTimes[racers[var0].racerId] = racerTotalTimes[racers[var0].racerId] + frameDeltaFixed;
                }
            }

            int lap = playerRacer.lap;
            if (playerRacer.lap == 0) {
                lap = 1;
            } else if (lap > lapCount) {
                lap = lapCount;
            }

            lapTimes[lap - 1] = lapTimes[lap - 1] + frameDeltaFixed;
        } else if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
            for (int var3 = 0; var3 < racers.length; var3++) {
                RaceEntity racer;
                if ((racer = racers[var3]).lap <= lapCount) {
                    int var5 = GameEngine.fixedDivide(
                        RaceEntity.trackUnitsToMeters(((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress)
                            << DeviceConfig.fixedPointShift,
                        kmhToFixedMetersPerSecond(200)
                    );
                    racerTotalTimes[racers[var3].racerId] = racerTotalTimes[racers[var3].racerId] + var5;
                }

                racerTotalTimes[racers[var3].racerId] = racerTotalTimes[racers[var3].racerId] + racers[var3].racePosition * 50;
            }
        }

        if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
            int var6;
            if ((var6 = playerRacer.lap - 2) >= lapCount) {
                var6 = lapCount - 1;
            }

            int var7 = lapTimes[var6];
            maybeLapTimeDisplayTimer = RaceHudLayout.LAP_TIME_FLASH_DURATION;
            if (bestLapTime > var7) {
                bestLapTime = var7;
            }
        }

        updateRace(frameDeltaFixed);
        maybeUpdateHudBanner(frameDeltaFixed);
        randomizeSpeedLines();
        if (isRaceFinished) {
            playerRacer.headingAngle = 0;
            if (updateFinishSequence()) {
                finishRace();
            }
        }
    }

    private static void startRace() {
        musicRetryCount = 0;
        UNUSED_TIMESTAMP_C = 0L;
        isMusicSuppressed = false;
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        resetSegmentMarks();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        displayedRingCount = 0;
        lapCount = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][5];
        if (getRaceEventType(currentRaceIndex) == 0 && !isCupMode) {
            lapCount = menuSelections[13] + 1;
        }

        racerTotalTimes = new int[racers.length];
        lapTimes = new int[lapCount];
        maybeLapTimeDisplayTimer = 0;
        lapTimeBlinkTimer = 0;
        isTimerRunning = true;
        bestLapTime = milliToFixed(trackInfoE[getRaceTrackIndex(currentRaceIndex)][0] * 10);
        isRaceLoaded = true;
        maybeDrawMenuBackgroundOverRace = false;
        resetRaceState();
        allocateSlotTables();
        drawRoadScene(false);
        updateBackgroundScroll();
        byte var0 = 0;
        int var1 = 0;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
                var0 = 0;
                var1 = 1114159;
                var1 = 1638447;
                break;
            case 1:
                var0 = 4;
                var1 = 1640486;
                break;
            case 2:
                var0 = 1;
                var1 = 1049126;
                break;
            case 3:
                var0 = 5;
                var1 = 1642630;
                break;
            case 4:
                var0 = 9;
                var1 = 1703968;
                break;
            case 5:
                var0 = 10;
                var1 = 1900591;
                break;
            case 6:
                var0 = 0;
                var1 = 1114159;
                var1 = 1638447;
                break;
            case 7:
                var0 = 3;
                var1 = 1115206;
                break;
            case 8:
                var0 = 2;
                var1 = 1114438;
                break;
            case 9:
                var0 = 6;
                var1 = 73798;
                break;
            case 10:
                var0 = 7;
                var1 = 16384;
                break;
            case 11:
                var0 = 8;
                var1 = 1146886;
                break;
            case 12:
                var0 = 11;
                var1 = 65583;
        }

        setHudLayout(var0, var1);
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        cameraLagAccumulator = 0;
        maybeResetEventObjectProgress();
    }

    public static void resetSegmentMarks() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            segmentHazardHit[var0] = 0;
            itemBoxCollectedMask[var0] = 0;
            ringCollectedMask[var0] = 0;
        }
    }

    private static void finishRace() {
        hudElementMask = 0;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 1:
            case 4:
            case 5:
                pushState(43);
                return;
            case 2:
            case 3:
                pushOrRewindToState(36);
                return;
            case 6:
                setLoadingTarget(4, 6);
                pushOrRewindToState(4);
                return;
            default:
                setLoadingTarget(4, 38);
                pushOrRewindToState(4);
        }
    }

    private static void fillPixelsWithPattern(int[] ints, int var1, int var2) {
        while (var1 + patternRowLength <= var2) {
            System.arraycopy(patternRow, 0, ints, var1, patternRowLength);
            var1 += patternRowLength;
        }

        if (var1 < var2) {
            System.arraycopy(patternRow, 0, ints, var1, var2 - var1);
        }
    }

    private static void startPromptBlink() {
        startBlink(-1, BLINK_HALF_PERIOD);
    }

    private static void startBlink(int var0, int var1) {
        if (var0 == -1) {
            blinkTimer = var1 << 1;
            isBlinkEndless = true;
        } else {
            blinkTimer = var0;
            isBlinkEndless = false;
        }

        blinkHalfPeriod = var1;
    }

    private static boolean isBlinkVisible() {
        if (isBlinkEndless) {
            return blinkTimer > blinkHalfPeriod;
        } else {
            return blinkTimer > 0 ? blinkTimer / blinkHalfPeriod % 2 == 0 : false;
        }
    }

    private static boolean updateBlink(int var0) {
        blinkTimer -= var0;
        if (blinkTimer < 0) {
            if (!isBlinkEndless) {
                blinkTimer = 0;
                return true;
            }

            blinkTimer = blinkTimer + (blinkHalfPeriod << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        screenTitle = GameEngine.getString(var0);
        AnimatedSprite sprite = fonts[0];
        String screenTitle2 = screenTitle;
        sprite.measureText(screenTitle2, null);
    }

    private static void drawTitleBar() {
        if (displayedScreenTitle != screenTitle) {
            displayedScreenTitle = screenTitle;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        int var2 = var0;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, var2, 0, 0, 0, 0);
        fonts[0].setCurrentPalette(0);
        sprite = fonts[0];
        String displayedScreenTitle2 = displayedScreenTitle;
        sprite.measureText(displayedScreenTitle2, null);
        sprite = fonts[0];
        int var5 = var0 + -4;
        String displayedScreenTitle3 = displayedScreenTitle;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawString(graphics2, displayedScreenTitle3, var5, 6, 17, true);
    }

    private static void setItemDescriptions(int[] ints) {
        itemDescriptionIds = ints;
        itemDescriptionWidths = new int[itemDescriptionIds.length];

        for (int var1 = 0; var1 < itemDescriptionIds.length; var1++) {
            AnimatedSprite sprite = fonts[1];
            String string = GameEngine.getString(itemDescriptionIds[var1]);
            sprite.measureText(string, null);
            itemDescriptionWidths[var1] = AnimatedSprite.textWidth;
        }

        resetDescriptionTicker();
    }

    private static void resetDescriptionTicker() {
        descriptionTickerX = DeviceConfig.screenWidth;
    }

    private static void drawItemDescription() {
        if (menuCursor < itemDescriptionIds.length && menuCursor >= 0) {
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite = fonts[1];
            String string = GameEngine.getString(itemDescriptionIds[menuCursor]);
            sprite.measureText(string, null);
            sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string2 = GameEngine.getString(itemDescriptionIds[menuCursor]);
            int descriptionTextY2 = descriptionTextY;
            int descriptionTickerX2 = descriptionTickerX;
            String text = string2;
            Graphics g = graphics;
            sprite.drawString(g, text, descriptionTickerX2, descriptionTextY2, 0, true);
        }
    }

    private static void scrollItemDescription() {
        if (menuCursor < itemDescriptionIds.length && menuCursor >= 0) {
            descriptionTickerX -= 4;
            if (-descriptionTickerX > itemDescriptionWidths[menuCursor]) {
                resetDescriptionTicker();
            }
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        descriptionTable = ints;
        descriptionTableWidths = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            descriptionTableWidths[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = fonts[1];
                String string = GameEngine.getString(ints[var1][var2]);
                sprite.measureText(string, null);
                descriptionTableWidths[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        resetDescriptionTicker();
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, descriptionTextY - 3, screenWidth, 3);
        fonts[1].setCurrentPalette(1);
        AnimatedSprite sprite = fonts[1];
        String string = GameEngine.getString(descriptionTable[var0][var1]);
        sprite.measureText(string, null);
        sprite = fonts[1];
        Graphics graphics = GameEngine.graphics;
        String string2 = GameEngine.getString(descriptionTable[var0][var1]);
        int descriptionTextY2 = descriptionTextY;
        int descriptionTickerX2 = descriptionTickerX;
        String text = string2;
        Graphics g = graphics;
        sprite.drawString(g, text, descriptionTickerX2, descriptionTextY2, 0, true);
    }

    private static void scrollTableItemDescription(int var0, int var1) {
        descriptionTickerX -= 4;
        if (-descriptionTickerX > descriptionTableWidths[var0][var1]) {
            resetDescriptionTicker();
        }
    }

    private static void stateExit(int var0) throws Exception {
        if (var0 == 1) {
            GameEngine.loopState = -1;
        }
    }

    private static void stateBoot(int var0) throws Exception {
        if (var0 == 0) {
            loadSaveData();
            numberBuffer = new StringBuffer();
            menuSpriteRequired = new boolean[62];
            menuSpriteLoadOptions = new int[62];
            raceSpriteFlags = new boolean[368];
            soundLoaded = new boolean[23];
            GameEngine.loadTrigTables("/1", 0, 1);
            String text = "UTF-8";
            GameEngine.textEncoding = "UTF-8";
            smallImages = new Image[22];
            fonts = new AnimatedSprite[4];
            menuSprites = new AnimatedSprite[62];
            raceSprites = new AnimatedSprite[92];
            initSoundSystem();
            setSoundEnabled(false);
            resetTimeFormatFlags(false);
            isInRaceMenu = false;
            isScreenDirty = false;
            viewOffsetX = 0;
            viewOffsetY = 0;
            viewLeft = 0;
            viewTop = 0;
            viewWidth = DeviceConfig.screenWidth;
            viewHeight = DeviceConfig.screenHeight;
            viewTopY = viewTop;
            viewLeftX = viewLeft;
            viewBottom = viewTop + viewHeight;
            speedLines = new int[10][2];
            speedLineInnerOffset = 0;
            AlphaSpriteFrameCache.initCache(false);
            AlphaSpriteFrameCache.resetDrawState();
            SpriteFrameCache.initCache(true);
            SpriteFrameCache.resetDrawState();
            menuSelections = new short[48];
        }

        if (var0 == 1) {
            textPackName = "/EN";
            pushState(2);
        }
    }

    private static void loadEssentialUiResources() {
        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
            GameEngine.openPack("/9");
            menuSprites[2] = loadSprite(2, 1, 255, false, false);
            menuSprites[3] = loadSprite(3, 1, 255, true, true);
            menuSprites[5] = loadSprite(5, 1, 255, true, true);
            menuSprites[6] = loadSprite(6, 1, 255, true, true);
            GameEngine.closePackStream();
        }

        scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
        GameEngine.loadStringTable(textPackName, 0);
        loadSoftKeyLabels();
        if (fonts[0] == null) {
            GameEngine.openPack("/4");
            fonts[0] = loadSprite(0, 15, 255, true, true);
            fonts[1] = loadSprite(1, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.readPackEntryAsArray(2);
            fonts[0].setCharMap(shorts);
            shorts = (short[])GameEngine.readPackEntryAsArray(3);
            fonts[1].setCharMap(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.openPack("/8");

        try {
            loadSoundEffect(20);
            prepareSound(1, 20);
        } catch (Exception e) {
            e.printStackTrace();
        }

        GameEngine.closePackStream();
    }

    private static void stateLegalScreens(int var0) throws Exception {
        if (var0 == 0) {
            GameEngine.openPack("/9");
            menuSprites[0] = loadSprite(0, 1, 255, true, true);
            GameEngine.closePackStream();
            readSoundQuestionProperty();
            isScreenDirty = true;
            isLegalScreenSkippable = false;
            setSoftKeys(-1, -1);
        }

        if (var0 == 1) {
            if (stateElapsedMs > 11000 && isLegalScreenSkippable) {
                if (!hasSoundQuestion) {
                    soundPromptChoice = true;
                    setSoundEnabled(soundPromptChoice);
                    setLoadingTarget(4, 5);
                    pushState(4);
                } else {
                    pushState(3);
                }
            }

            if (!isScreenDirty && !isLegalScreenSkippable) {
                loadEssentialUiResources();
                isLegalScreenSkippable = true;
            }
        }

        if (var0 == 2 && (isScreenDirty || GameEngine.hasJustResumed || stateElapsedMs > 3000)) {
            if (stateElapsedMs < 6000) {
                int var1 = 16777215;
                GameEngine.graphics.setColor(var1);
                int screenHeight2 = DeviceConfig.screenHeight;
                int screenWidth2 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                byte var4 = 0;
                if (stateElapsedMs > 3000) {
                    var4 = 1;
                }

                AnimatedSprite sprite = menuSprites[0];
                Graphics graphics = GameEngine.graphics;
                int var7 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].getFrameWidth(var4) >> 1);
                int var8 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].getFrameHeight(var4) >> 1);
                int var9 = var7;
                byte var10 = var4;
                Graphics g = graphics;
                sprite.drawFrame(g, var10, var9, var8, 0, 0, 0);
            } else if (stateElapsedMs < 9000) {
                GameEngine.graphics.setColor(0);
                int screenHeight3 = DeviceConfig.screenHeight;
                int screenWidth3 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                fonts[1].setCurrentPalette(1);
                boolean var14 = false;
                short[] shorts = fonts[1].wrapText(GameEngine.getString(9), screenWidth - 20);
                AnimatedSprite sprite2;
                (sprite2 = fonts[1]).fontHeight = 15;
                AnimatedSprite sprite3 = fonts[1];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(9);
                int screenCenterY2 = screenCenterY;
                int screenCenterX2 = screenCenterX;
                short[] shorts2 = shorts;
                String text = string;
                Graphics g2 = graphics2;
                sprite3.drawWrappedText(g2, text, shorts2, screenCenterX2, screenCenterY2, 0, -1, 3, -1);
            } else {
                GameEngine.graphics.setColor(0);
                int screenHeight4 = DeviceConfig.screenHeight;
                int screenWidth4 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                fonts[1].setCurrentPalette(1);
                boolean var27 = false;
                short[] shorts3 = fonts[1].wrapText(GameEngine.getString(10), screenWidth - 20);
                AnimatedSprite sprite4;
                (sprite4 = fonts[1]).fontHeight = 15;
                AnimatedSprite sprite5 = fonts[1];
                Graphics graphics3 = GameEngine.graphics;
                String string2 = GameEngine.getString(10);
                int screenCenterY3 = screenCenterY;
                int screenCenterX3 = screenCenterX;
                short[] shorts4 = shorts3;
                String text2 = string2;
                Graphics g3 = graphics3;
                sprite5.drawWrappedText(g3, text2, shorts4, screenCenterX3, screenCenterY3, 0, -1, 3, -1);
            }

            isScreenDirty = false;
        }

        if (var0 == 3) {
            unloadMenuSprite(0);
        }
    }

    private static void stateSoundPrompt(int var0) throws Exception {
        if (var0 == 0) {
            fonts[1].refreshFontHeight();
            GameEngine.loadStringTable(textPackName, 2);
            setPopupTitle(9);
            setPopupItems(2, yesNoTextIdsMenu);
            setSoftKeys(1, -1);
            GameEngine.openPack("/9");
            if (menuSprites[4] == null) {
                loadMenuSprite(4, true);
            }

            GameEngine.closePackStream();
            soundPromptChoice = false;
            isScreenDirty = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            if (GameEngine.hasJustResumed) {
                soundPromptChoice = false;
            }

            if (justReleasedKey == 1 || justReleasedKey == 2) {
                soundPromptChoice = !soundPromptChoice;
                isScreenDirty = true;
            }

            if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                setSoundEnabled(soundPromptChoice);
                playSoundWithPriority(1, 20, false, 0);
                setLoadingTarget(4, 5);
                pushState(4);
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawPopup(soundPromptChoice ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void prepareLoadingScreen() {
        if ((pendingLoadFlags & 8) != 0) {
            GameEngine.unloadAllStrings();
            GameEngine.loadStringTable(textPackName, 2);
            GameEngine.closePackStream();
            if (isCupMode) {
                setRaceTrack(CUP_TRACKS[menuSelections[16]][cupRaceIndex], true);
            } else if (nextTrackIndex > 0) {
                setRaceTrack(nextTrackIndex, false);
            }
        }

        GameEngine.openPack("/9");
        if (menuSprites[23] == null) {
            loadMenuSprite(23, true);
        }

        if (menuSprites[7] == null) {
            loadMenuSprite(7, true);
        }

        if (menuSprites[4] == null) {
            loadMenuSprite(4, true);
        }

        if ((pendingLoadFlags & 2) != 0 || (pendingLoadFlags & 8) != 0) {
            unloadMenuSprite(9);
            loadMenuSprite(9, false);
            int[] ints = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[9].getPalette(0));
            menuSprites[9].setPalette(1, ints);
            menuSprites[9].paletteCount++;
        }

        GameEngine.closePackStream();
        scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
        if (fonts[0] == null) {
            GameEngine.openPack("/4");
            fonts[0] = loadSprite(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.readPackEntryAsArray(2);
            fonts[0].setCharMap(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.unloadAllStrings();
        GameEngine.loadStringTable(textPackName, 1);
        loadingText = GameEngine.getString(0);
        pressToContinueText = GameEngine.getString(1);
        GameEngine.closePackStream();
    }

    private static void stateLoading(int var0) throws Exception {
        if (var0 == 0) {
            for (int var1 = 0; var1 < DeviceConfig.maxSoundChannels; var1++) {
                try {
                    stopSoundChannel(0);
                } catch (Exception e) {
                }

                try {
                    SoundManager.postRelease(0);
                } catch (Exception e2) {
                }

                try {
                    Thread.sleep(10L);
                } catch (Exception e3) {
                }
            }

            fonts[1].refreshFontHeight();
            setSoftKeys(-1, -1);
            prepareLoadingScreen();
            startLoading(pendingLoadFlags);
            startPromptBlink();
            isScreenDirty = true;
        }

        if (var0 == 3) {
            unloadMenuSprite(23);
            pendingLoadFlags = 0;
            loadingText = null;
            pressToContinueText = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }

        if (var0 == 1) {
            stepLoading();
            if (isLoadingDone()) {
                if (stateAfterLoading == 38 || stateAfterLoading == 5 || stateAfterLoading == 6 || stateAfterLoading == 17) {
                    pushOrRewindToState(stateAfterLoading);
                    isScreenDirty = true;
                    return;
                }

                updateBlink(milliToFixed(GameEngine.frameDeltaMs));
                isScreenDirty = true;
                int var5;
                if ((var5 = GameEngine.getJustReleasedKey()) == 5 || var5 == 11) {
                    pushOrRewindToState(stateAfterLoading);
                    if (stateAfterLoading == 40 || stateAfterLoading == 41) {
                        menuSprites[4].releaseDecodeData();
                        unloadMenuSprite(4);
                        menuSprites[7].releaseDecodeData();
                        unloadMenuSprite(7);
                        menuSprites[9].releaseDecodeData();
                        unloadMenuSprite(9);
                        menuSprites[playerSpriteId].buildModuleImages(0, 0, -1, -1);
                        menuSprites[playerSpriteId].releasePixelData();
                    }
                }
            }
        }

        if (var0 == 2) {
            boolean var6 = menuSprites[4] == null && menuSprites[7] == null;
            boolean var7 = isScreenDirty | GameEngine.hasJustResumed && !var6;
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            if (isLoadingDone() && (stateAfterLoading == 38 || stateAfterLoading == 5 || stateAfterLoading == 6 || stateAfterLoading == 17)) {
                return;
            }

            if (var7) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                Graphics graphics2 = GameEngine.graphics;
                sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
                if (isLoadingDone) {
                    if (isBlinkVisible()) {
                        fonts[1].setCurrentPalette(0);
                        sprite = fonts[1];
                        int var13 = LoadingLayout.LOADING_TEXT_Y;
                        String pressToContinueText2 = pressToContinueText;
                        Graphics graphics3 = GameEngine.graphics;
                        sprite.drawString(graphics3, pressToContinueText2, 4, var13, 36, true);
                    }
                } else {
                    fonts[0].setCurrentPalette(0);
                    sprite = fonts[0];
                    int var16 = LoadingLayout.LOADING_TEXT_Y;
                    String loadingText2 = loadingText;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.drawString(graphics4, loadingText2, 4, var16, 36, true);
                }

                isScreenDirty = false;
            }

            int var19 = loadProgressTotal == 0 ? 100 : loadProgressTotal;
            if (((pendingLoadFlags & 2) != 0 || (pendingLoadFlags & 8) != 0) && var7) {
                int raceThumbnailFrame2 = getRaceThumbnailFrame(currentRaceIndex);
                AnimatedSprite sprite2 = menuSprites[7];
                int screenCenterX2 = screenCenterX;
                Graphics graphics5 = GameEngine.graphics;
                sprite2.drawFrame(graphics5, 0, screenCenterX2, 0, 0, 0, 0);
                if (isCupMode) {
                    if (cupRaceIndex == 2) {
                        menuSprites[9].setCurrentPalette(0);
                        int var24 = 16711680;
                        GameEngine.graphics.setColor(var24);
                        sprite2 = menuSprites[9];
                        int var25 = CUP_TRACKS[menuSelections[16]][0];
                        int var26 = LoadingLayout.CUP_THUMBNAILS_Y + 0;
                        int var27 = var25;
                        Graphics graphics6 = GameEngine.graphics;
                        sprite2.drawFrame(graphics6, var27, 15, var26, 0, 0, 0);
                        if (cupRaceIndex > 0) {
                            GameEngine.drawRect(15, LoadingLayout.CUP_THUMBNAILS_Y + 0, 71, 35);
                        }

                        sprite2 = menuSprites[9];
                        var25 = CUP_TRACKS[menuSelections[16]][1];
                        int var29 = LoadingLayout.CUP_THUMBNAILS_Y + 7;
                        int var30 = var25;
                        Graphics graphics7 = GameEngine.graphics;
                        sprite2.drawFrame(graphics7, var30, 55, var29, 0, 0, 0);
                        if (cupRaceIndex > 1) {
                            GameEngine.drawRect(55, LoadingLayout.CUP_THUMBNAILS_Y + 7, 71, 35);
                        }

                        sprite2 = menuSprites[9];
                        var25 = CUP_TRACKS[menuSelections[16]][cupRaceIndex];
                        int var32 = 15 + cupRaceIndex * 40;
                        int var33 = LoadingLayout.CUP_THUMBNAILS_Y + cupRaceIndex * 7;
                        int var34 = var32;
                        int var35 = var25;
                        Graphics graphics8 = GameEngine.graphics;
                        sprite2.drawFrame(graphics8, var35, var34, var33, 0, 0, 0);
                    } else {
                        menuSprites[9].setCurrentPalette(cupRaceIndex == 2 ? 0 : 1);
                        sprite2 = menuSprites[9];
                        int var37 = CUP_TRACKS[menuSelections[16]][2];
                        int var38 = LoadingLayout.CUP_THUMBNAILS_Y + 14;
                        int var39 = var37;
                        Graphics graphics9 = GameEngine.graphics;
                        sprite2.drawFrame(graphics9, var39, 95, var38, 0, 0, 0);
                        menuSprites[9].setCurrentPalette(cupRaceIndex > 1 ? 0 : 1);
                        sprite2 = menuSprites[9];
                        var37 = CUP_TRACKS[menuSelections[16]][1];
                        int var41 = LoadingLayout.CUP_THUMBNAILS_Y + 7;
                        int var42 = var37;
                        Graphics graphics10 = GameEngine.graphics;
                        sprite2.drawFrame(graphics10, var42, 55, var41, 0, 0, 0);
                        int var44 = 16711680;
                        GameEngine.graphics.setColor(var44);
                        if (cupRaceIndex > 1) {
                            GameEngine.drawRect(55, LoadingLayout.CUP_THUMBNAILS_Y + 7, 71, 35);
                        }

                        sprite2 = menuSprites[9];
                        if (cupRaceIndex > 0) {
                        }

                        sprite2.setCurrentPalette(0);
                        sprite2 = menuSprites[9];
                        var37 = CUP_TRACKS[menuSelections[16]][0];
                        int var45 = LoadingLayout.CUP_THUMBNAILS_Y + 0;
                        int var46 = var37;
                        Graphics graphics11 = GameEngine.graphics;
                        sprite2.drawFrame(graphics11, var46, 15, var45, 0, 0, 0);
                        if (cupRaceIndex > 0) {
                            GameEngine.drawRect(15, LoadingLayout.CUP_THUMBNAILS_Y + 0, 71, 35);
                        }

                        menuSprites[9].setCurrentPalette(0);
                        sprite2 = menuSprites[9];
                        var37 = CUP_TRACKS[menuSelections[16]][cupRaceIndex];
                        int var48 = 15 + cupRaceIndex * 40;
                        int var49 = LoadingLayout.CUP_THUMBNAILS_Y + cupRaceIndex * 7;
                        int var50 = var48;
                        int var51 = var37;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite2.drawFrame(graphics12, var51, var50, var49, 0, 0, 0);
                    }
                } else {
                    menuSprites[9].setCurrentPalette(0);
                    sprite2 = menuSprites[9];
                    int var53 = LoadingLayout.CUP_THUMBNAILS_Y;
                    int var54 = SelectScreensLayout.CUP_TRACK3_X;
                    int var55 = raceThumbnailFrame2;
                    Graphics graphics13 = GameEngine.graphics;
                    sprite2.drawFrame(graphics13, var55, var54, var53, 0, 0, 0);
                }

                int var57 = driverStats[getDriverField(displayedVehicle, 0)][3];
                if (menuSprites[var57] != null) {
                    fonts[0].setCurrentPalette(0);
                    sprite2 = fonts[0];
                    Graphics graphics14 = GameEngine.graphics;
                    String raceTrackName = getRaceTrackName(currentRaceIndex);
                    int var60 = DeviceConfig.screenWidth >> 1;
                    String text = raceTrackName;
                    Graphics g = graphics14;
                    sprite2.drawString(g, text, var60, 5, 17, true);
                    int[] ints = new int[4];
                    menuSprites[var57].getFrameBounds(ints, 0, 0, 0, 0);
                    sprite2 = menuSprites[var57];
                    int var64 = SelectScreensLayout.VEHICLE_PORTRAIT_Y + 0;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite2.drawFrame(graphics15, 0, 88, var64, 0, 0, 0);
                    sprite2 = menuSprites[7];
                    Graphics graphics16 = GameEngine.graphics;
                    sprite2.drawFrame(graphics16, 1, 0, 99, 0, 0, 0);
                    menuSprites[7].getFrameRect(1, 0, ints, 0);
                    fonts[0].setCurrentPalette(1);
                    sprite2 = fonts[0];
                    int var67 = ints[2] - ints[0] >> 1;
                    String selectedVehicleName2 = selectedVehicleName;
                    Graphics graphics17 = GameEngine.graphics;
                    sprite2.drawString(graphics17, selectedVehicleName2, var67, 99, 17, true);
                }

                fonts[1].setCurrentPalette(1);
                short[] shorts = fonts[1].wrapText(loadingTip, 70);
                sprite2 = fonts[1];
                Graphics graphics18 = GameEngine.graphics;
                String loadingTip2 = loadingTip;
                int var73 = 85 + (110 - shorts[0] * fonts[1].getFontHeight() >> 1);
                short[] shorts2 = shorts;
                String text2 = loadingTip2;
                Graphics g2 = graphics18;
                sprite2.drawWrappedText(g2, text2, shorts2, 10, var73, 0, -1, 20, -1);
            }

            AnimatedSprite sprite3 = menuSprites[23];
            int var78;
            if ((var78 = LoadingLayout.PROGRESS_BAR_WIDTH * loadProgress / var19) > LoadingLayout.PROGRESS_BAR_WIDTH) {
                var78 = LoadingLayout.PROGRESS_BAR_WIDTH;
            }

            GameEngine.graphics.setColor(0);
            int var79 = LoadingLayout.PROGRESS_BAR_BACKGROUND_HEIGHT;
            int var80 = LoadingLayout.PROGRESS_BAR_WIDTH;
            int var81 = LoadingLayout.PROGRESS_BAR_BACKGROUND_Y;
            GameEngine.fillRect(GameEngine.graphics, 0, var81, var80, var79);
            int var82 = var78;
            int var83 = LoadingLayout.PROGRESS_BAR_Y;
            GameEngine.setClip(GameEngine.graphics, 0, var83, var82, 11);
            int var84 = var78 - LoadingLayout.PROGRESS_BAR_WIDTH;
            int var85 = LoadingLayout.PROGRESS_BAR_Y;
            int var86 = var84;
            Graphics graphics19 = GameEngine.graphics;
            sprite3.drawFrame(graphics19, 0, var86, var85, 0, 0, 0);
            int screenHeight3 = DeviceConfig.screenHeight;
            int screenWidth3 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
        }
    }

    private static void stateTitle(int var0) throws Exception {
        if (var0 == 0) {
            startPromptBlink();
            musicRestartCountdown = 12;
            isScreenDirty = true;
            saveGameData();
            unusedSavedByte15 = 100000;
        }

        if (var0 == 3) {
            musicRestartCountdown = 0;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            updateBlink(milliToFixed(GameEngine.frameDeltaMs));
            if (blinkVisibleCached != isBlinkVisible()) {
                blinkVisibleCached = !blinkVisibleCached;
                isScreenDirty = true;
            }

            if (justReleasedKey == 5 || justReleasedKey == 11) {
                pushState(6);
            }
        }

        if (var0 == 2 && isScreenDirty) {
            AnimatedSprite sprite = menuSprites[1];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            if (blinkVisibleCached) {
                fonts[0].setCurrentPalette(2);
                sprite = fonts[0];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(22);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = MainMenuLayout.TITLE_PROMPT_Y;
                int var8 = var6;
                String text = string;
                Graphics g = graphics2;
                sprite.drawString(g, text, var8, var7, 33, true);
            }

            isScreenDirty = false;
        }
    }

    private static void drawMenuList(int var0, int[] ints) {
        boolean var2 = isScreenDirty | GameEngine.hasJustResumed;
        if (isMenuRepaintRequested) {
            var2 = true;
            isMenuRepaintRequested = false;
        }

        updateBlink(milliToFixed(GameEngine.frameDeltaMs));
        if (var2) {
            if (menuSprites[1] != null) {
                menuSprites[1].releaseDecodeData();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int screenCenterY2 = screenCenterY;
            int screenCenterX3 = screenCenterX;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawFrame(graphics4, 6, screenCenterX3, screenCenterY2, 0, 0, 0);
            int var12 = DeviceConfig.screenWidth - MainMenuLayout.LIST_WIDTH >> 1;
            if (areCheatsEnabled) {
                sprite = fonts[1];
                String text = "CHEAT ENABLED";
                Graphics graphics5 = GameEngine.graphics;
                sprite.drawString(graphics5, text, 0, 0, 20, true);
            }

            int var15 = var0;
            boolean var16;
            if (!(var16 = InGamePromotion.isAvailable()) && gameState == 6) {
                var15--;
            }

            int var17 = MainMenuLayout.LIST_TOP + (MainMenuLayout.LIST_HEIGHT - 18 * var15) / 2;

            for (int i = 0; i < var0 - (maybeIsMenuSlidingOut ? 0 : maybeMenuSlideCounter - 1); i++) {
                if ((1 << i & 0) != 0) {
                    fonts[0].setCurrentPalette(3);
                } else {
                    fonts[0].setCurrentPalette(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var16) {
                        if (i == var0 - maybeMenuSlideCounter) {
                            maybeMenuSlideCounter--;
                        }
                        continue;
                    }

                    fonts[0].setCurrentPalette(3);
                }

                byte var19 = -5;
                boolean var20 = false;
                if (i == menuCursor) {
                    fonts[0].setCurrentPalette(2 - (menuInputDelay & 1));
                    var19 = 5;
                    var20 = true;
                }

                int var21 = maybeIsMenuSlidingOut ? maybeMenuSlideOffset + var12 + -10 : maybeMenuSlideX;
                int var22 = maybeIsMenuSlidingOut ? -192 : var12 + -10;
                String text2;
                int var24;
                String text3;
                int var26;
                if ((var24 = (text2 = GameEngine.getString(ints[i])).length()) > 14) {
                    text3 = text2.substring(0, 12) + "...";
                    menuLabelTickerX -= 4;
                    var26 = menuLabelTickerX;
                    if (var20 && var26 <= -var24 * 8) {
                        menuLabelTickerX = 98 - var19 * 3;
                    }
                } else {
                    text3 = text2;
                    var26 = 0;
                }

                if (!maybeIsMenuSlidingOut) {
                    sprite = menuSprites[8];
                    int var27 = 10 + (i == var0 - maybeMenuSlideCounter ? Math.max(var21, var22) : var22) + (i == menuCursor ? 6 : 0);
                    int var28 = var17 + 8;
                    int var29 = var27;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, 0, var29, var28, 0, 0, 0);
                    if (var20) {
                        if (var24 > 14) {
                            GameEngine.graphics.setClip(18, var17, 98, fonts[0].getFontHeight() + 8);
                        }

                        sprite = fonts[0];
                        int var31 = (i == var0 - maybeMenuSlideCounter ? Math.max(var21, var22) : var22) + var19 + var26;
                        int var32 = var17 + 7;
                        int var33 = var31;
                        String text4 = text2;
                        Graphics graphics7 = GameEngine.graphics;
                        sprite.drawString(graphics7, text4, var33, var32, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && isBlinkVisible() && hasAnyNewCup()) {
                            Image image = smallImages[5];
                            int var37 = (i == var0 - maybeMenuSlideCounter ? Math.max(var21, var22) : var22) + var19 + var26 + 180;
                            int var38 = var17 + 7;
                            int var39 = var37;
                            Image image2 = image;
                            GameEngine.drawImage(GameEngine.graphics, image2, var39, var38, 20);
                        }
                    } else {
                        sprite = fonts[0];
                        int var41 = (i == var0 - maybeMenuSlideCounter ? Math.max(var21, var22) : var22) + var19;
                        int var42 = var17 + 7;
                        int var43 = var41;
                        String text5 = text3;
                        Graphics graphics8 = GameEngine.graphics;
                        sprite.drawString(graphics8, text5, var43, var42, 20, true);
                        if (ints[i] == 197 && isBlinkVisible() && hasAnyNewCup()) {
                            Image image3 = smallImages[5];
                            int var47 = (i == var0 - maybeMenuSlideCounter ? Math.max(var21, var22) : var22) + var19 + var26 + 180;
                            int var48 = var17 + 7;
                            int var49 = var47;
                            Image image4 = image3;
                            GameEngine.drawImage(GameEngine.graphics, image4, var49, var48, 20);
                        }
                    }

                    if (var21 <= var22 && maybeMenuSlideCounter > 1) {
                        maybeMenuSlideX = DeviceConfig.screenWidth;
                        maybeMenuSlideCounter = Math.max(1, maybeMenuSlideCounter - 1);
                    }

                    if (var16 && i == 1 && gameState == 6 && maybeMenuSlideCounter == 1 && isMoreGamesNew && isBlinkVisible()) {
                        GameEngine.graphics.drawImage(smallImages[5], 147, var17 + 10, 20);
                    }
                } else {
                    int var51;
                    if (i == var0 - maybeMenuSlideCounter) {
                        var51 = Math.max(var21, var22);
                    } else if (i > var0 - maybeMenuSlideCounter) {
                        var51 = var12 + -10;
                    } else {
                        var51 = var22;
                    }

                    if (menuInputDelay != 0) {
                        var51 = Math.max(var21, var22);
                    }

                    sprite = menuSprites[8];
                    int var52 = 10 + var51 + (i == menuCursor ? 6 : 0);
                    int var53 = var17 + 8;
                    int var54 = var52;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.drawFrame(graphics9, 0, var54, var53, 0, 0, 0);
                    sprite = fonts[0];
                    int var56 = var51 + var19;
                    int var57 = var17 + 7;
                    int var58 = var56;
                    String text6 = text3;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.drawString(graphics10, text6, var58, var57, 20, true);
                    if (maybeMenuSlideOffset <= -192 && maybeMenuSlideCounter > 1) {
                        maybeMenuSlideOffset = 0;
                        maybeMenuSlideCounter = Math.max(1, maybeMenuSlideCounter - 1);
                    }
                }

                var17 += 18;
            }
        }
    }

    private static void stateMainMenu(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(6);
            setMenuCursor(menuSelections[6]);
            setScreenTitle(27);
            setSoftKeys(1, -1);
            isScreenDirty = true;
            menuInputDelay = 0;
            isCupMode = false;
            GameEngine.mapKey(false, 50, 8);
            GameEngine.mapKey(false, 52, 10);
            GameEngine.mapKey(false, 54, 12);
            GameEngine.mapKey(false, 56, 14);
            GameEngine.mapKey(false, 53, 11);
            setItemDescriptions(mainMenuDescriptionIds);
            playSound(0, 5, true);
        }

        if (var0 == 3) {
            menuSelections[6] = (short)menuCursor;
            lastMenuState = 6;
        }

        if (var0 == 1) {
            if (updateCheatCodeInput()) {
                isScreenDirty = true;
                return;
            }

            updateDebugCodeInput();
            byte var1 = -1;
            if (!InGamePromotion.isAvailable()) {
                var1 = -3;
            }

            if (menuInputDelay > 0) {
                menuInputDelay--;
            }

            if (maybeMenuSlideX == 0 && !maybeIsMenuSlidingOut && menuInputDelay == 0 && handleMenuNavigation(1, var1, 3, 3, false, false)) {
                maybeIsMenuSlidingOut = true;
                maybeMenuSlideCounter = 6;
                menuInputDelay = 8;
            }

            if (maybeIsMenuSlidingOut) {
                if (menuInputDelay == 0) {
                    maybeMenuSlideOffset = Math.max(-192, maybeMenuSlideOffset - 64);
                }
            } else {
                maybeMenuSlideX = Math.max(0, maybeMenuSlideX - 64);
            }

            if (maybeIsMenuSlidingOut && maybeMenuSlideOffset == -192 && maybeMenuSlideCounter == 1 && mainMenuTargetStates[menuCursor] != -1) {
                if (mainMenuTargetStates[menuCursor] == 17 && !isClassUnlocked(3)) {
                    pushState(45);
                } else {
                    pushState(mainMenuTargetStates[menuCursor]);
                }
            }

            scrollItemDescription();
        }

        if (var0 == 2) {
            drawMenuList(6, mainMenuTextIds);
            drawItemDescription();
        }
    }

    private static void stateConfirmQuit(int var0) throws Exception {
        if (var0 == 0) {
            initPopup(2);
            resetPopupCursor(0);
            if (isInRaceMenu) {
                setScreenTitle(8);
                setPopupItems(2, yesNoTextIdsRace);
                setPopupTitle(14);
            } else {
                setScreenTitle(24);
                setPopupItems(2, yesNoTextIdsMenu);
                setPopupTitle(25);
            }

            setSoftKeys(1, 2);
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (popupSelection == 0) {
                    popState();
                } else if (popupSelection == 1) {
                    stopAllSounds();
                    pushState(-1);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            if (isInRaceMenu) {
                switch (stateBehindOverlay) {
                    case 41:
                        drawRaceStart();
                        break;
                    case 42:
                    case 43:
                        drawRaceFrame();
                }
            } else {
                drawMenuList(6, mainMenuTextIds);
            }

            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmBackToMenu(int var0) throws Exception {
        if (var0 == 0) {
            initPopup(2);
            resetPopupCursor(0);
            setPopupTitles(7, 14);
            setPopupItems(2, yesNoTextIdsRace);
            setSoftKeys(1, 2);
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (popupSelection == 0) {
                    popState();
                } else if (popupSelection == 1) {
                    setLoadingTarget(4, 6);
                    pushOrRewindToState(4);
                    isCupMode = false;
                    isInRaceMenu = false;
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (stateBehindOverlay) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    drawRaceFrame();
            }

            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmRetry(int var0) throws Exception {
        if (var0 == 0) {
            initPopup(2);
            resetPopupCursor(0);
            setPopupTitle(15);
            setPopupItems(2, yesNoTextIdsRace);
            setSoftKeys(1, 2);
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (popupSelection == 0) {
                    popState();
                } else if (popupSelection == 1) {
                    isRaceLoaded = false;
                    stopAllSounds();
                    pushOrRewindToState(40);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (stateBehindOverlay) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    drawRaceFrame();
            }

            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmReset(int var0) throws Exception {
        if (var0 == 0) {
            initPopup(2);
            resetPopupCursor(0);
            setScreenTitle(16);
            setPopupTitle(25);
            setPopupItems(2, yesNoTextIdsMenu);
            setSoftKeys(1, 2);
            isScreenDirty = true;
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (popupSelection == 1) {
                    resetSaveData();
                    initRecordTables();
                    saveTimeAttackRecords();
                    saveModeRecords();
                    saveGameData();
                }

                popState();
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var5 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var5, 0, 0, 0);
            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmTutorial(int var0) throws Exception {
        if (var0 == 0) {
            initPopup(2);
            resetPopupCursor(0);
            setPopupTitle(26);
            setPopupItems(2, yesNoTextIdsMenu);
            setSoftKeys(1, 2);
            isScreenDirty = true;
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(7, 7)) {
                popState();
                unlockClass(3);
                saveGameData();
                if (popupSelection == 0) {
                    pushOrRewindToState(17);
                } else {
                    setupTutorialRace();
                    setLoadingTarget(2, 41);
                    pushState(4);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var5, 0, 0, 0);
            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void updateTrackInfoLines() {
        if (trackInfoLines == null) {
            trackInfoLines = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(timeAttackBestTimes[menuColumnCursors[0] * 3], true, true, false);
                trackInfoLines[0] = GameEngine.getString(174);
                trackInfoLines[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                trackInfoLines[0] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
                trackInfoLines[1] = "";
                return;
            case 4:
                formatTime(stopAndGoBestScores[menuColumnCursors[0]], true, true, false);
                trackInfoLines[0] = GameEngine.getString(174);
                trackInfoLines[1] = numberBuffer.toString();
                return;
            case 5:
                char var0 = '\u0000';
                var0 = GameEngine.getString(176).toCharArray()[0];
                formatThousands(lastButNotLeastBestScores[menuColumnCursors[0]], var0, useShortThousands);
                trackInfoLines[0] = GameEngine.getString(175);
                trackInfoLines[1] = numberBuffer.toString();
        }
    }

    private static void stateTrackSelect(int var0) throws Exception {
        if (var0 == 0) {
            carouselOffset = 0;
            carouselDirection = 0;
            if (selectedEventCategory == 0) {
                initMenu(2);
                setMenuCursor(0);
                menuColumnCursors[0] = menuSelections[12];
                menuColumnCursors[1] = 2;
            } else {
                initMenu(1);
                setMenuCursor(0);
                menuColumnCursors[0] = menuSelections[12];
                menuSelections[18] = 1;
            }

            setScreenTitle(31);
            setSoftKeys(1, 2);
            isScreenDirty = true;
            initRaceList();
            if (menuColumnCursors[0] >= eventsByType[selectedEventCategory].length) {
                menuColumnCursors[0] = 0;
            }

            raceTrackSlot[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
            raceTrackIndex[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
            raceVariantIndex[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][1];
            raceThumbnailFrame[currentRaceIndex] = 0;
            raceSecondaryImageFrame[currentRaceIndex] = 0;
            updateTrackInfoLines();
            setItemDescriptionTable(trackUnlockHintTextIds);
        }

        if (var0 == 3) {
            menuSelections[12] = menuColumnCursors[0];
            if (selectedEventCategory == 0) {
                menuSelections[13] = menuColumnCursors[1];
            }
        }

        if (var0 == 1) {
            if (carouselOffset != 0) {
                return;
            }

            boolean var1 = false;
            int var2 = 1;
            switch (menuCursor) {
                case 0:
                    var2 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var2 = 5;
            }

            boolean var3;
            if (!(var3 = isTrackUnlocked(menuColumnCursors[0]))) {
                scrollTableItemDescription(0, menuColumnCursors[0]);
            }

            int var4 = var3 ? 7 : 5;
            int var5 = var3 ? 7 : 5;
            setSoftKeys(var3 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                raceModeNames[currentRaceIndex] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
                raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    setLoadingTarget(2, 40);
                } else {
                    setLoadingTarget(2, 41);
                }

                pushState(4);
            } else {
                if (raceTrackSlot[currentRaceIndex] > eventsByType[selectedEventCategory][menuColumnCursors[0]][0]) {
                    carouselDirection = -1;
                    if (raceTrackSlot[currentRaceIndex] == eventsByType[selectedEventCategory].length - 1
                        && eventsByType[selectedEventCategory][menuColumnCursors[0]][0] == 0) {
                        carouselDirection = 1;
                    }
                } else if (raceTrackSlot[currentRaceIndex] < eventsByType[selectedEventCategory][menuColumnCursors[0]][0]) {
                    carouselDirection = 1;
                    if (raceTrackSlot[currentRaceIndex] == 0
                        && eventsByType[selectedEventCategory][menuColumnCursors[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        carouselDirection = -1;
                    }
                }

                raceTrackSlot[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                raceTrackIndex[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][0];
                raceVariantIndex[currentRaceIndex] = eventsByType[selectedEventCategory][menuColumnCursors[0]][1];
                raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(eventsByType[selectedEventCategory][menuColumnCursors[0]][0]);
                raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(eventsByType[selectedEventCategory][menuColumnCursors[0]][0]);
                raceEventType[currentRaceIndex] = (byte)selectedEventCategory;
                int var6 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][4];
                raceTrackNames[currentRaceIndex] = GameEngine.getString(trackNameTextIds[getRaceTrackIndex(currentRaceIndex)][var6]);
                updateTrackInfoLines();
            }
        }

        if (var0 == 2) {
            if (carouselDirection != 0) {
                if (carouselDirection == -1) {
                    carouselOffset += 16;
                    if (carouselOffset >= screenCenterX) {
                        carouselOffset = 0;
                        carouselDirection = 0;
                    }
                } else if (carouselDirection == 1) {
                    carouselOffset -= 16;
                    if (carouselOffset <= -screenCenterX) {
                        carouselOffset = 0;
                        carouselDirection = 0;
                    }
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var10, 0, 0, 0);
            drawTrackOutline(getRaceTrackIndex(currentRaceIndex), SelectScreensLayout.TRACK_OUTLINE_X + 1, SelectScreensLayout.TRACK_OUTLINE_Y + 8, 10054707);
            drawTrackOutline(getRaceTrackIndex(currentRaceIndex), SelectScreensLayout.TRACK_OUTLINE_X, SelectScreensLayout.TRACK_OUTLINE_Y + 2, 0);
            drawTrackOutline(
                getRaceTrackIndex(currentRaceIndex),
                SelectScreensLayout.TRACK_OUTLINE_X,
                SelectScreensLayout.TRACK_OUTLINE_Y,
                isTrackUnlocked(menuColumnCursors[0]) ? 16711680 : 9803157
            );
            int var13 = menuSprites[6].getAnimationFrameCount(1);
            int var14 = menuAnimationFrame / 2 % var13;
            int var15 = 0;
            int var16 = 0;
            int var17 = 0;
            switch (menuCursor) {
                case 0:
                    var16 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X;
                    var15 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X;
                    var17 = SelectScreensLayout.SELECTOR_ARROW_Y + 15;
                    break;
                case 1:
                    var16 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X - 15;
                    var15 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X + 15;
                    var17 = SelectScreensLayout.SELECTOR_ARROW_Y + ScreenLayout.LAP_TEXT_OFFSET_Y;
            }

            sprite = menuSprites[6];
            int var18 = var17;
            int var19 = var16;
            int var20 = var14;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics4, 1, var20, var19, var18, 0, 0, 0);
            sprite = menuSprites[6];
            int var22 = var17;
            int var23 = var15;
            int var24 = var14;
            Graphics graphics5 = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics5, 0, var24, var23, var22, 0, 0, 0);
            drawTableItemDescription(0, menuColumnCursors[0]);
            int var26 = eventsByType[selectedEventCategory].length;
            int var27;
            int var28 = ((var27 = getRaceTrackIndex(currentRaceIndex)) - 1 + var26) % var26;
            int var29 = (var27 + 1 + var26) % var26;
            int var30 = (var28 - 1 + var26) % var26;
            int var31 = (var29 + 1 + var26) % var26;
            int var32 = fonts[0].getFontHeight();
            int var33 = SelectScreensLayout.TRACK_NAME_BASE_Y;
            GameEngine.setTranslucentFillColor(-1157627904);
            fonts[0].setCurrentPalette(3);
            fonts[1].setCurrentPalette(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = fonts[1];
                    String text = trackInfoLines[0];
                    int var35 = screenCenterX + -4;
                    int var36 = SelectScreensLayout.SELECTOR_ARROW_Y + 42;
                    int var37 = var35;
                    String text2 = text;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawString(graphics6, text2, var37, var36, 17, true);
                } else {
                    sprite = fonts[1];
                    Graphics graphics7 = GameEngine.graphics;
                    String text3 = trackInfoLines[0];
                    int var42 = screenCenterX + -4;
                    int var43 = SelectScreensLayout.SELECTOR_ARROW_Y + 42 - fonts[0].getFontHeight();
                    int var44 = var42;
                    String text4 = text3;
                    Graphics g = graphics7;
                    sprite.drawString(g, text4, var44, var43, 17, true);
                    sprite = fonts[1];
                    text3 = trackInfoLines[1];
                    var42 = screenCenterX + -4;
                    int var47 = SelectScreensLayout.SELECTOR_ARROW_Y + 45;
                    int var48 = var42;
                    String text5 = text3;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.drawString(graphics8, text5, var48, var47, 17, true);
                }
            } else {
                fonts[0].setCurrentPalette(3);
                sprite = fonts[0];
                Graphics graphics9 = GameEngine.graphics;
                String string = GameEngine.getString(50) + (menuColumnCursors[1] + 1);
                int var53 = screenCenterX + -4;
                int var54 = SelectScreensLayout.SELECTOR_ARROW_Y + ScreenLayout.LAP_TEXT_OFFSET_Y - (var32 >> 1);
                int var55 = var53;
                String text6 = string;
                Graphics g2 = graphics9;
                sprite.drawString(g2, text6, var55, var54, 17, true);
            }

            GameEngine.fillRectTranslucent(
                GameEngine.graphics, 0, SelectScreensLayout.NAME_BAND_Y, DeviceConfig.screenWidth, SelectScreensLayout.NAME_BAND_HEIGHT
            );
            sprite = fonts[0];
            Graphics graphics10 = GameEngine.graphics;
            String raceTrackName = getRaceTrackName(currentRaceIndex);
            int var60 = screenCenterX + -4;
            int var61 = var33 - SelectScreensLayout.TRACK_NAME_OFFSET;
            int var62 = var60;
            String text7 = raceTrackName;
            Graphics g3 = graphics10;
            sprite.drawString(g3, text7, var62, var61, 17, true);
            boolean trackUnlocked = isTrackUnlocked(var30);
            boolean trackUnlocked2 = isTrackUnlocked(var28);
            boolean trackUnlocked3 = isTrackUnlocked(var27);
            boolean trackUnlocked4 = isTrackUnlocked(var29);
            boolean trackUnlocked5 = isTrackUnlocked(var31);
            if (carouselOffset == 0) {
                if (!trackUnlocked2) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var70 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var71 = var60;
                    int var72 = var28;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.drawFrame(graphics11, var72, var71, var70, 0, 0, 0);
                }

                if (!trackUnlocked3) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var74 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var75 = var60;
                    int var76 = var27;
                    Graphics graphics12 = GameEngine.graphics;
                    sprite.drawFrame(graphics12, var76, var75, var74, 0, 0, 0);
                }

                if (!trackUnlocked4) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var78 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var79 = var60;
                    int var80 = var29;
                    Graphics graphics13 = GameEngine.graphics;
                    sprite.drawFrame(graphics13, var80, var79, var78, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(
                    GameEngine.graphics, 0, SelectScreensLayout.CAROUSEL_SHADE_Y, DeviceConfig.screenWidth, SelectScreensLayout.CAROUSEL_SHADE_HEIGHT
                );
                if (trackUnlocked2) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var82 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var83 = var60;
                    int var84 = var28;
                    Graphics graphics14 = GameEngine.graphics;
                    sprite.drawFrame(graphics14, var84, var83, var82, 0, 0, 0);
                }

                if (trackUnlocked3) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var86 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var87 = var60;
                    int var88 = var27;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite.drawFrame(graphics15, var88, var87, var86, 0, 0, 0);
                }

                if (trackUnlocked4) {
                    sprite = menuSprites[9];
                    var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var90 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var91 = var60;
                    int var92 = var29;
                    Graphics graphics16 = GameEngine.graphics;
                    sprite.drawFrame(graphics16, var92, var91, var90, 0, 0, 0);
                    return;
                }
            } else {
                if (carouselDirection == -1) {
                    if (!trackUnlocked2) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X0 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var94 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var95 = var60;
                        int var96 = var28;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.drawFrame(graphics17, var96, var95, var94, 0, 0, 0);
                    }

                    if (!trackUnlocked3) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var98 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var99 = var60;
                        int var100 = var27;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.drawFrame(graphics18, var100, var99, var98, 0, 0, 0);
                    }

                    if (!trackUnlocked4) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var102 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var103 = var60;
                        int var104 = var29;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.drawFrame(graphics19, var104, var103, var102, 0, 0, 0);
                    }

                    if (!trackUnlocked5) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var106 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var107 = var60;
                        int var108 = var31;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.drawFrame(graphics20, var108, var107, var106, 0, 0, 0);
                    }
                } else if (carouselDirection == 1) {
                    if (!trackUnlocked) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var110 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var111 = var60;
                        int var112 = var30;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.drawFrame(graphics21, var112, var111, var110, 0, 0, 0);
                    }

                    if (!trackUnlocked2) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var114 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var115 = var60;
                        int var116 = var28;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.drawFrame(graphics22, var116, var115, var114, 0, 0, 0);
                    }

                    if (!trackUnlocked3) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var118 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var119 = var60;
                        int var120 = var27;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.drawFrame(graphics23, var120, var119, var118, 0, 0, 0);
                    }

                    if (!trackUnlocked4) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X4 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var122 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var123 = var60;
                        int var124 = var29;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.drawFrame(graphics24, var124, var123, var122, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(
                    GameEngine.graphics, 0, SelectScreensLayout.CAROUSEL_SHADE_Y, DeviceConfig.screenWidth, SelectScreensLayout.CAROUSEL_SHADE_HEIGHT
                );
                if (carouselDirection == -1) {
                    if (trackUnlocked2) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X0 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var126 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var127 = var60;
                        int var128 = var28;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.drawFrame(graphics25, var128, var127, var126, 0, 0, 0);
                    }

                    if (trackUnlocked3) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var130 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var131 = var60;
                        int var132 = var27;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.drawFrame(graphics26, var132, var131, var130, 0, 0, 0);
                    }

                    if (trackUnlocked4) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var134 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var135 = var60;
                        int var136 = var29;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.drawFrame(graphics27, var136, var135, var134, 0, 0, 0);
                    }

                    if (trackUnlocked5) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var138 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var139 = var60;
                        int var140 = var31;
                        Graphics graphics28 = GameEngine.graphics;
                        sprite.drawFrame(graphics28, var140, var139, var138, 0, 0, 0);
                        return;
                    }
                } else if (carouselDirection == 1) {
                    if (trackUnlocked) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var142 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var143 = var60;
                        int var144 = var30;
                        Graphics graphics29 = GameEngine.graphics;
                        sprite.drawFrame(graphics29, var144, var143, var142, 0, 0, 0);
                    }

                    if (trackUnlocked2) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var146 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var147 = var60;
                        int var148 = var28;
                        Graphics graphics30 = GameEngine.graphics;
                        sprite.drawFrame(graphics30, var148, var147, var146, 0, 0, 0);
                    }

                    if (trackUnlocked3) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var150 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var151 = var60;
                        int var152 = var27;
                        Graphics graphics31 = GameEngine.graphics;
                        sprite.drawFrame(graphics31, var152, var151, var150, 0, 0, 0);
                    }

                    if (trackUnlocked4) {
                        sprite = menuSprites[9];
                        var60 = SelectScreensLayout.CAROUSEL_SLOT_X4 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + carouselOffset;
                        int var154 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var155 = var60;
                        int var156 = var29;
                        Graphics graphics32 = GameEngine.graphics;
                        sprite.drawFrame(graphics32, var156, var155, var154, 0, 0, 0);
                    }
                }
            }
        }
    }

    private static void drawVehicleSelectScreen() {
        int[] ints = new int[4];
        int driverCount = getDriverCount();
        GameEngine.setTranslucentFillColor(-872415232);
        boolean driverUnlocked = isDriverUnlocked(menuCursor);
        int var3 = 0;
        var3 = driverCount >> 1;

        for (int var4 = 0; var4 < driverCount; var4++) {
            int var5 = SelectScreensLayout.VEHICLE_GRID_X + var4 % var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
            int var6 = SelectScreensLayout.VEHICLE_GRID_Y + var4 / var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
            if (var4 == menuCursor) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var5 - 2, var6 - 2, 24, 24);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var5 + 5, var6 + 5, 24, 24);
            }

            if (var4 != displayedVehicle || !driverUnlocked) {
                AnimatedSprite sprite = menuSprites[60];
                int var8 = var6;
                int var9 = var5;
                int var10 = var4;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var10, var9, var8, 0, 0, 0);
            }

            if (!isDriverUnlocked(var4)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + 2, var6 + 2, 24, 24);
            }
        }

        int var12 = SelectScreensLayout.VEHICLE_GRID_X + displayedVehicle % var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
        int var13 = SelectScreensLayout.VEHICLE_GRID_Y + displayedVehicle / var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
        if (driverUnlocked) {
            switch (vehicleSwitchFrame) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[60];
                    int var15 = var13;
                    int var16 = var12;
                    int displayedVehicle2 = displayedVehicle;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, displayedVehicle2, var16, var15, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[60];
                    int var20 = displayedVehicle + driverCount;
                    int var21 = var12 - 10;
                    int var22 = var13 - 8;
                    int var23 = var21;
                    int var24 = var20;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.drawFrame(graphics3, var24, var23, var22, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[60];
                    int var27 = displayedVehicle + driverCount;
                    int var28 = var12 - 6;
                    int var29 = var13 - 8;
                    int var30 = var28;
                    int var31 = var27;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.drawFrame(graphics4, var31, var30, var29, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[60];
                    int var34 = displayedVehicle + driverCount;
                    int var35 = var12 - 8;
                    int var36 = var13 - 8;
                    int var37 = var35;
                    int var38 = var34;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.drawFrame(graphics5, var38, var37, var36, 0, 0, 0);
            }
        }

        String string = GameEngine.getString(getDriverNameTextId(previousVehicle));
        selectedVehicleName = GameEngine.getString(getDriverNameTextId(displayedVehicle));
        AnimatedSprite sprite6 = fonts[0];
        String text = string;
        sprite6.measureText(text, null);
        menuSprites[7].getFrameHeight(1);
        menuSprites[7].getFrameWidth(1);
        sprite6 = menuSprites[7];
        Graphics graphics6 = GameEngine.graphics;
        sprite6.drawFrame(graphics6, 1, 0, 99, 0, 0, 0);
        fonts[0].setCurrentPalette(1);
        menuSprites[7].getFrameRect(1, 0, ints, 0);
        sprite6 = fonts[0];
        int var44 = ints[2] - ints[0] >> 1;
        String text2 = string;
        Graphics graphics7 = GameEngine.graphics;
        sprite6.drawString(graphics7, text2, var44, 99, 17, true);
        if (carouselOffset == 0) {
            vehicleSwitchFrame = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(displayedVehicle);
            menuSprites[driverPortraitSpriteId].setCurrentPalette(driverUnlocked ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            int var48 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            int var49 = SelectScreensLayout.VEHICLE_PORTRAIT_X;
            Graphics graphics8 = GameEngine.graphics;
            sprite6.drawFrame(graphics8, 0, var49, var48, 0, 0, 0);
        } else {
            vehicleSwitchFrame++;
            int var51 = carouselDirection * DeviceConfig.screenWidth * (300 - carouselOffset) / 300;
            int var52 = carouselDirection * DeviceConfig.screenWidth * carouselOffset / 300;
            menuSprites[getDriverPortraitSpriteId(previousVehicle)].setCurrentPalette(isDriverUnlocked(previousVehicle) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(previousVehicle)];
            int var53 = SelectScreensLayout.VEHICLE_PORTRAIT_X - var51;
            int var54 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            int var55 = var53;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.drawFrame(graphics9, 0, var55, var54, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(displayedVehicle)].setCurrentPalette(driverUnlocked ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(displayedVehicle)];
            var53 = SelectScreensLayout.VEHICLE_PORTRAIT_X + var52;
            int var57 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            int var58 = var53;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.drawFrame(graphics10, 0, var58, var57, 0, 0, 0);
        }

        drawVehicleStats(SelectScreensLayout.VEHICLE_PORTRAIT_X + -40, SelectScreensLayout.VEHICLE_PORTRAIT_Y - 55);
    }

    private static void stateVehicleSelect(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(getDriverCount());
            setMenuCursor(menuSelections[14]);
            setScreenTitle(32);
            setSoftKeys(1, 2);
            isScreenDirty = true;
            displayedVehicle = menuCursor;
            previousVehicle = displayedVehicle;
            maybeVehicleColumnCursor = 0;
            setItemDescriptions(vehicleUnlockHintTextIds);
            carouselOffset = 0;
            carouselDirection = -1;
        }

        if (var0 == 3) {
            menuSelections[14] = (short)menuCursor;
        }

        if (var0 == 1) {
            int menuCursor2 = menuCursor;
            int var2 = menuSprites[getDriverPortraitSpriteId(menuCursor)].paletteCount;
            if (carouselOffset == 0) {
                boolean var3;
                int var4 = (var3 = isDriverUnlocked(menuCursor)) ? 7 : 5;
                int var5 = var3 ? 7 : 5;
                setSoftKeys(var3 ? 1 : -1, 2);
                if (handleMenuInputWithFlag(var2, var4, var5, true) && carouselOffset == 0) {
                    selectedDriver = displayedVehicle;
                    loadingTip = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
                    if (isCupMode) {
                        pushState(16);
                    } else {
                        pushState(12);
                    }
                } else {
                    previousVehicle = displayedVehicle;
                    displayedVehicle = menuCursor;
                    maybeVehicleColumnCursor = menuColumnCursors[menuCursor];
                    if (menuCursor2 != menuCursor) {
                        carouselOffset = 300;
                    }

                    carouselDirection = -1;
                }

                boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                boolean var10 = false;
                int driverCount = getDriverCount();
                if (keyJustReleased && carouselOffset == 0) {
                    menuCursor = (driverCount / 2 + menuCursor) % driverCount;
                }

                if (keyJustReleased2 && carouselOffset == 0) {
                    menuCursor = (driverCount * 3 / 2 + menuCursor) % driverCount;
                }

                if ((menuCursor & 1) == 0) {
                    if (keyJustReleased3 && carouselOffset == 0) {
                        var10 = true;
                        menuCursor++;
                    }
                } else if (keyJustReleased4 && carouselOffset == 0) {
                    var10 = true;
                    menuCursor--;
                }

                if ((keyJustReleased || keyJustReleased2 || var10) && carouselOffset == 0) {
                    isScreenDirty = true;
                    previousVehicle = displayedVehicle;
                    displayedVehicle = menuCursor;
                    maybeVehicleColumnCursor = menuColumnCursors[menuCursor];
                    if (menuCursor2 != menuCursor) {
                        carouselOffset = 300;
                    }

                    carouselDirection = 1;
                }

                if (!var3) {
                    scrollItemDescription();
                }
            } else {
                carouselOffset = carouselOffset - GameEngine.frameDeltaMs;
                if (carouselOffset < 0) {
                    carouselOffset = 0;
                }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var15 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var15, 0, 0, 0);
            drawVehicleSelectScreen();
            if (!isDriverUnlocked(menuCursor)) {
                drawItemDescription();
            }
        }
    }

    private static void stateMissionSelect(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(4);
            setMenuCursor(menuSelections[15]);
            menuInputDelay = 0;
            setScreenTitle(192);
            setSoftKeys(1, 2);
            setItemDescriptions(missionMenuDescriptionIds);
            isScreenDirty = true;
        }

        if (var0 == 3) {
            menuSelections[15] = (short)menuCursor;
            lastMenuState = 15;
        }

        if (var0 == 1) {
            if (menuInputDelay > 0) {
                menuInputDelay--;
            }

            if (maybeMenuSlideX == 0 && !maybeIsMenuSlidingOut && menuInputDelay == 0 && handleMenuInput(1, 7, 3)) {
                maybeIsMenuSlidingOut = true;
                maybeMenuSlideCounter = 4;
                menuInputDelay = 8;
            }

            if (maybeIsMenuSlidingOut) {
                if (menuInputDelay == 0) {
                    maybeMenuSlideOffset = Math.max(-192, maybeMenuSlideOffset - 64);
                }
            } else {
                maybeMenuSlideX = Math.max(0, maybeMenuSlideX - 64);
            }

            if (maybeIsMenuSlidingOut && maybeMenuSlideOffset == -192 && maybeMenuSlideCounter == 1 && missionMenuTargetStates[menuCursor] != -1) {
                selectedEventCategory = 0 + menuCursor + 2;
                pushState(missionMenuTargetStates[menuCursor]);
            }

            scrollItemDescription();
        }

        if (var0 == 2) {
            drawMenuList(4, missionMenuTextIds);
            drawItemDescription();
        }
    }

    private static void statePlayMenu(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(5);
            setMenuCursor(menuSelections[17]);
            isCupMode = false;
            setScreenTitle(150);
            setSoftKeys(1, 2);
            setItemDescriptions(playMenuDescriptionIds);
            isScreenDirty = true;
            menuInputDelay = 0;
            startPromptBlink();
            if (getPlayingSoundId(0) != 5 || previousGameState == 4 || previousGameState == 38) {
                stopSoundChannel(0);
                playSound(0, 5, true);
            }
        }

        if (var0 == 3) {
            menuSelections[17] = (short)menuCursor;
            lastMenuState = 17;
        }

        if (var0 == 1) {
            if (menuInputDelay > 0) {
                menuInputDelay--;
            }

            if (maybeMenuSlideX == 0 && !maybeIsMenuSlidingOut && menuInputDelay == 0) {
                if (handleMenuInput(1, 3, 3)) {
                    maybeIsMenuSlidingOut = true;
                    maybeMenuSlideCounter = 5;
                    menuInputDelay = 8;
                }

                if (GameEngine.isKeyJustPressed(19)) {
                    popState();
                    popState();
                    pushState(6);
                }
            }

            if (maybeIsMenuSlidingOut) {
                if (menuInputDelay == 0) {
                    maybeMenuSlideOffset = Math.max(-192, maybeMenuSlideOffset - 64);
                }
            } else {
                maybeMenuSlideX = Math.max(0, maybeMenuSlideX - 64);
            }

            if (maybeIsMenuSlidingOut && maybeMenuSlideOffset == -192 && maybeMenuSlideCounter == 1 && playMenuTargetStates[menuCursor] != -1) {
                if (menuCursor == 1) {
                    selectedEventCategory = 0;
                } else if (menuCursor == 2) {
                    selectedEventCategory = 1;
                } else if (menuCursor == 0) {
                    selectedEventCategory = 0;
                    isCupMode = true;
                }

                if (menuCursor != 4) {
                    pushState(playMenuTargetStates[menuCursor]);
                } else {
                    setupTutorialRace();
                    setLoadingTarget(2, 41);
                    pushState(4);
                }
            }

            scrollItemDescription();
            updateBlink(milliToFixed(GameEngine.frameDeltaMs));
        }

        if (var0 == 2) {
            drawMenuList(5, playMenuTextIds);
            drawItemDescription();
        }
    }

    private static void stateClassSelect(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(3);
            setMenuCursor(menuSelections[18]);
            setScreenTitle(46);
            setSoftKeys(1, 2);
            setItemDescriptions(classSelectDescriptionIds);
            isScreenDirty = true;
        }

        if (var0 == 3) {
            menuSelections[18] = (short)menuCursor;
        }

        if (var0 == 1) {
            boolean var1 = false;
            boolean var2;
            int var3 = (var2 = isClassUnlocked(menuCursor)) ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            setSoftKeys(var2 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var3, var4, true) && classSelectTargetStates[menuCursor] != -1) {
                pushState(classSelectTargetStates[menuCursor]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                popState();
                popState();
                pushState(17);
            }

            scrollItemDescription();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var8 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var8, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int screenCenterY2 = screenCenterY;
            int screenCenterX3 = screenCenterX;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawFrame(graphics4, 6, screenCenterX3, screenCenterY2, 0, 0, 0);

            for (int var14 = 2; var14 >= 0; var14--) {
                if (isClassUnlocked(var14)) {
                    menuSprites[10].setCurrentPalette(0);
                } else {
                    menuSprites[10].setCurrentPalette(1);
                }

                int var15 = 6 + 4 * var14 + var14 * 52;
                int var16 = 40 + 10 * var14;
                sprite = menuSprites[10];
                int var17 = var16;
                int var18 = var15;
                int var19 = var14;
                Graphics graphics5 = GameEngine.graphics;
                sprite.drawFrame(graphics5, var19, var18, var17, 0, 0, 0);
                if (var14 == menuCursor) {
                    sprite = menuSprites[10];
                    int var21 = 3 + menuAnimationFrame % 6;
                    int var22 = var16;
                    int var23 = var15;
                    int var24 = var21;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, var24, var23, var22, 0, 0, 0);
                }
            }

            if (!isClassUnlocked(menuCursor)) {
                drawItemDescription();
            }
        }
    }

    private static void setRaceTrack(int var0, boolean var1) {
        selectedEventCategory = 0;
        initRaceList();
        RaceEffects.releaseEffects();
        raceTrackSlot[currentRaceIndex] = (byte)var0;
        raceTrackIndex[currentRaceIndex] = (byte)var0;
        raceVariantIndex[currentRaceIndex] = (byte)selectedEventCategory;
        if (var1) {
            raceModeNames[currentRaceIndex] = GameEngine.getString(199);
        } else {
            raceModeNames[currentRaceIndex] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
        }

        raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
        isTutorialRace = true;
        raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(var0);
        raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(var0);
        raceEventType[currentRaceIndex] = (byte)eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][0];
        int var2 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][4];
        raceTrackNames[currentRaceIndex] = GameEngine.getString(trackNameTextIds[getRaceTrackIndex(currentRaceIndex)][var2]);
        GameEngine.getString(174);
        loadingTip = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(1);

            for (int var1 = 0; var1 < cupPoints.length; var1++) {
                cupPoints[var1] = 0;
                cupPointsBefore[var1] = 0;
            }

            hasWonCup = false;
            setMenuCursor(0);
            menuColumnCursors[0] = menuSelections[16];
            setScreenTitle(199);
            setSoftKeys(1, 2);
            setItemDescriptionTable(cupUnlockHintTextIds);
            startPromptBlink();
            isScreenDirty = true;
            displayedCup = menuSelections[16];
            isCupSlidingIn = true;
            cupSlideProgress = 100;
        }

        if (var0 == 3) {
            menuSelections[16] = menuColumnCursors[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (menuCursor) {
                case 0:
                    var2 = cupNameTextIds.length;
                default:
                    boolean cupUnlocked = isCupUnlocked(menuColumnCursors[0], menuSelections[18]);
                    scrollTableItemDescription(0, menuColumnCursors[0]);
                    updateBlink(milliToFixed(GameEngine.frameDeltaMs));
                    setSoftKeys(cupUnlocked ? 1 : -1, 2);
                    int var4 = cupUnlocked ? 7 : 5;
                    int var5 = cupUnlocked ? 7 : 5;
                    if (isCupSlidingIn) {
                        cupSlideProgress -= 30;
                        if (cupSlideProgress <= 0) {
                            cupSlideProgress = 0;
                            isCupSlidingIn = false;
                        }
                    } else if (isCupSlidingOut) {
                        cupSlideProgress += 30;
                        if (cupSlideProgress >= 100) {
                            if (maybeIsMenuSlidingOut) {
                                isCupMode = true;
                                isCupSlidingOut = false;
                                cupRaceIndex = 0;
                                setRaceTrack(CUP_TRACKS[menuColumnCursors[0]][cupRaceIndex], isCupMode);
                                if (selectedEventCategory == 0) {
                                    setLoadingTarget(2, 40);
                                } else {
                                    setLoadingTarget(2, 41);
                                }

                                pushState(4);
                            } else {
                                isCupSlidingOut = false;
                                isCupSlidingIn = true;
                                displayedCup = menuColumnCursors[0];
                            }
                        }
                    } else if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                        maybeIsMenuSlidingOut = true;
                        isCupSlidingOut = true;
                    } else if (displayedCup != menuColumnCursors[0]) {
                        isCupSlidingOut = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var9 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var9, 0, 0, 0);
            int displayedCup2 = displayedCup;
            int var13;
            int var14 = ((var13 = cupMedalFlags[displayedCup2] >> menuSelections[18] * 3) & 1) + ((var13 & 2) >> 1) + ((var13 & 4) >> 2);
            int var15 = (DeviceConfig.screenWidth >> 1) - (var14 * 14 + (var14 - 1) * 5 >> 1);

            for (int var16 = 0; var16 < var14; var16++) {
                if ((var13 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var17 = var15 + var16 * 14 + var16 * 5;
                    int var18 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var19 = var17;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.drawFrame(graphics4, 2, var19, var18, 0, 0, 0);
                    var13 &= -5;
                } else if ((var13 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var21 = var15 + var16 * 14 + var16 * 5;
                    int var22 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var23 = var21;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.drawFrame(graphics5, 1, var23, var22, 0, 0, 0);
                    var13 &= -3;
                } else if ((var13 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var25 = var15 + var16 * 14 + var16 * 5;
                    int var26 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var27 = var25;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, 0, var27, var26, 0, 0, 0);
                    var13 &= -2;
                }
            }

            if (var14 == 0) {
                menuSprites[9].setCurrentPalette(1);
            }

            sprite = menuSprites[9];
            int var29 = 6 + displayedCup2;
            int var30 = DeviceConfig.screenWidth >> 1;
            int var31 = SelectScreensLayout.CUP_EMBLEM_Y;
            int var32 = var30;
            int var33 = var29;
            Graphics graphics7 = GameEngine.graphics;
            sprite.drawFrame(graphics7, var33, var32, var31, 0, 0, 0);
            if (var14 == 0) {
                menuSprites[9].setCurrentPalette(0);
            }

            int var35 = menuSprites[6].getAnimationFrameCount(1);
            int var36 = menuAnimationFrame / 2 % var35;
            sprite = menuSprites[6];
            int var37 = SelectScreensLayout.SELECTOR_ARROW_Y + 20;
            int var38 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X;
            int var39 = var36;
            Graphics graphics8 = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics8, 1, var39, var38, var37, 0, 0, 0);
            sprite = menuSprites[6];
            int var41 = SelectScreensLayout.SELECTOR_ARROW_Y + 20;
            int var42 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X;
            int var43 = var36;
            Graphics graphics9 = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics9, 0, var43, var42, var41, 0, 0, 0);
            int var45 = SelectScreensLayout.TRACK_NAME_BASE_Y;
            GameEngine.fillRectTranslucent(
                GameEngine.graphics, 0, SelectScreensLayout.NAME_BAND_Y + 5, DeviceConfig.screenWidth, SelectScreensLayout.NAME_BAND_HEIGHT
            );
            sprite = fonts[0];
            Graphics graphics10 = GameEngine.graphics;
            String string = GameEngine.getString(cupNameTextIds[displayedCup]);
            var30 = screenCenterX + -4;
            int var48 = var45 - SelectScreensLayout.TRACK_NAME_OFFSET + 5;
            int var49 = var30;
            String text = string;
            Graphics g = graphics10;
            sprite.drawString(g, text, var49, var48, 17, true);
            int screenWidth2 = DeviceConfig.screenWidth;
            int var53 = SelectScreensLayout.CUP_TRACK1_Y;
            GameEngine.setClip(GameEngine.graphics, 0, var53, screenWidth2, 95);
            sprite = menuSprites[9];
            var29 = CUP_TRACKS[displayedCup2][0];
            var30 = SelectScreensLayout.CUP_TRACK1_X - cupSlideProgress;
            int var54 = SelectScreensLayout.CUP_TRACK1_Y;
            int var55 = var30;
            int var56 = var29;
            Graphics graphics11 = GameEngine.graphics;
            sprite.drawFrame(graphics11, var56, var55, var54, 0, 0, 0);
            sprite = menuSprites[9];
            var29 = CUP_TRACKS[displayedCup2][1];
            var30 = SelectScreensLayout.CUP_TRACK2_X + cupSlideProgress;
            int var58 = SelectScreensLayout.CUP_TRACK2_Y;
            int var59 = var30;
            int var60 = var29;
            Graphics graphics12 = GameEngine.graphics;
            sprite.drawFrame(graphics12, var60, var59, var58, 0, 0, 0);
            sprite = menuSprites[9];
            var29 = CUP_TRACKS[displayedCup2][2];
            int var62 = SelectScreensLayout.CUP_TRACK3_Y + cupSlideProgress;
            int var63 = SelectScreensLayout.CUP_TRACK3_X;
            int var64 = var29;
            Graphics graphics13 = GameEngine.graphics;
            sprite.drawFrame(graphics13, var64, var63, var62, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth3 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth3, screenHeight2);
            if (!isCupUnlocked(menuColumnCursors[0], menuColumnCursors[18])) {
                sprite = menuSprites[59];
                int var68 = SelectScreensLayout.LOCKED_ICON_Y;
                int screenCenterX3 = screenCenterX;
                Graphics graphics14 = GameEngine.graphics;
                sprite.drawFrame(graphics14, 0, screenCenterX3, var68, 0, 0, 0);
                drawTableItemDescription(0, menuColumnCursors[0]);
            }

            if (isCupNew(displayedCup, menuSelections[18]) && isBlinkVisible()) {
                Image image = smallImages[5];
                GameEngine.drawImage(GameEngine.graphics, image, 148, 55, 20);
            }
        }
    }

    private static void stateOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 1;
            if (isClassUnlocked(3)) {
                var1 = 2;
            }

            initMenu(var1);
            setMenuCursor(menuSelections[30]);
            setScreenTitle(33);
            setSoftKeys(1, 2);
            isScreenDirty = true;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1) {
            boolean var2 = false;
            boolean var3 = false;
            boolean var4 = false;
            boolean var5 = false;
            boolean var6 = false;
            if (handleMenuInputWithFlags(1, 7, 7, false, menuCursor == 0, false)) {
                switch (menuCursor) {
                    case 0:
                        setSoundEnabled(!isSoundEnabled());
                        if (!isSoundEnabled()) {
                            stopAllSounds();
                        } else {
                            playSoundWithPriority(1, 20, false, 0);
                            musicRestartCountdown = 12;
                        }
                        break;
                    case 1:
                        playSoundWithPriority(1, 20, false, 0);
                        pushState(10);
                }
            }
        }

        if (var0 == 2 && isScreenDirty) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var10, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].getFrameRect(0, 0, ints, 0);
            int var14 = DeviceConfig.screenWidth >> 1;
            int var15 = OptionsLayout.PANEL_Y;
            GameEngine.setTranslucentFillColor(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var14 + ints[0], var15 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            int var16 = var15;
            int var17 = var14;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawFrame(graphics4, 0, var17, var16, 0, 0, 0);
            int length = optionsLabelTextIds.length;
            int var20 = ints[3] / length;
            int var21 = ints[2];
            int var22 = var14;
            var14 += ints[0];
            var15 += ints[1];
            int var23 = 0;

            while (var23 < length) {
                fonts[0].setCurrentPalette(1);
                if (var23 == menuCursor) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var15 + var23 * var20 + (var20 >> 1) + 1, var21 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var21 / 2, var15 + var23 * var20 + (var20 >> 1) + 1, var21 / 2, 6, -16777216, 16711680, 4);
                    fonts[0].setCurrentPalette(2);
                }

                sprite = fonts[0];
                Graphics graphics5 = GameEngine.graphics;
                String string = GameEngine.getString(optionsLabelTextIds[var23]);
                int var26 = var22 - OptionsLayout.LABEL_OFFSET_X;
                int var27 = var15 + var23 * var20 + (var20 >> 1);
                int var28 = var26;
                String text = string;
                Graphics g = graphics5;
                sprite.drawString(g, text, var28, var27, 6, true);
                if (var23 == 1 && !isClassUnlocked(3)) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var14, var15 + var23 * var20, var21, var20);
                }

                switch (var23) {
                    case 0:
                        sprite = fonts[0];
                        graphics5 = GameEngine.graphics;
                        string = GameEngine.getString(isSoundEnabled() ? 19 : 20);
                        var26 = var22 + OptionsLayout.VALUE_OFFSET_X;
                        int var31 = var15 + var23 * var20 + (var20 >> 1);
                        int var32 = var26;
                        String text2 = string;
                        Graphics g2 = graphics5;
                        sprite.drawString(g2, text2, var32, var31, 10, true);
                    default:
                        var23++;
                }
            }
        }
    }

    private static void stateHelp(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(21);
            setMenuCursor(0);
            setScreenTitle(34);
            setSoftKeys(-1, 2);
            textScrollY = 40;
            isScreenDirty = true;
        }

        if (var0 == 1) {
            boolean var1 = false;
            menuLabelTickerX++;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 24, screenWidth, 0 + screenBottom - 48);
            sprite = menuSprites[7];
            int var6 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var6, 0, 0, 0);
            int var9;
            String string = GameEngine.getString(var9 = 104 + menuCursor * 2);
            short[] shorts = fonts[1].wrapText(string, 155);
            sprite = fonts[1];
            int var12 = HelpLayout.TEXT_CENTER_X;
            short[] shorts2 = shorts;
            String text = string;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawWrappedText(graphics4, text, shorts2, var12, 26, 0, -1, 17, -1);
            int var16;
            String string2 = GameEngine.getString(var16 = 103 + menuCursor * 2);
            short[] shorts3;
            if ((shorts3 = fonts[1].wrapText(string2, 155))[0] <= HelpLayout.MAX_LINES_WITHOUT_SCROLL) {
                textScrollY = 40;
                isScreenDirty = false;
            } else {
                int var19 = (shorts3[0] - HelpLayout.MAX_LINES_WITHOUT_SCROLL) * (fonts[1].getFontHeight() + fonts[1].getFontHeightAlt());
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(HelpLayout.SCROLLBAR_X_BASE + 77, 40, 3, HelpLayout.SCROLLBAR_HEIGHT);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(HelpLayout.SCROLLBAR_X_BASE + 77, 40, 2, HelpLayout.SCROLLBAR_HEIGHT - 1);
                int var20 = 40 - var19;
                if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                    if ((GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) && textScrollY > var20) {
                        textScrollY--;
                    }
                } else if (textScrollY < 40) {
                    textScrollY++;
                }

                int var21 = HelpLayout.SCROLLBAR_X_BASE - 4 + 77;
                int var22 = (40 - textScrollY) * (ScreenLayout.HELP_SCROLL_RANGE - -3) / var19;
                if (textScrollY >= 40) {
                    var22 = 0;
                } else if (textScrollY <= var20) {
                    var22 = ScreenLayout.HELP_SCROLL_RANGE + 5;
                }

                sprite = menuSprites[5];
                int var23 = 37 + var22;
                int var24 = var21;
                Graphics graphics5 = GameEngine.graphics;
                sprite.drawFrame(graphics5, 0, var24, var23, 2, 0, 0);
                sprite = menuSprites[5];
                int var26 = 37 + var22 + 16;
                int var27 = var21;
                Graphics graphics6 = GameEngine.graphics;
                sprite.drawFrame(graphics6, 0, var27, var26, 0, 0, 0);
            }

            setClipInView(0, 37, DeviceConfig.screenWidth, HelpLayout.TEXT_AREA_HEIGHT);
            sprite = fonts[1];
            int textScrollY2 = textScrollY;
            int var30 = HelpLayout.TEXT_CENTER_X;
            short[] shorts4 = shorts3;
            String text2 = string2;
            Graphics graphics7 = GameEngine.graphics;
            sprite.drawWrappedText(graphics7, text2, shorts4, var30, textScrollY2, 0, -1, 17, -1);
            byte var34 = -1;
            switch (var16) {
                case 113:
                    var34 = 2;
                case 114:
                case 116:
                case 118:
                case 120:
                case 122:
                case 124:
                case 126:
                default:
                    break;
                case 115:
                    var34 = 3;
                    break;
                case 117:
                    var34 = 6;
                    break;
                case 119:
                    var34 = 7;
                    break;
                case 121:
                    var34 = 1;
                    break;
                case 123:
                    var34 = 0;
                    break;
                case 125:
                    var34 = 4;
                    break;
                case 127:
                    var34 = 5;
            }

            setClipInView(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (var34 >= 0) {
                sprite = menuSprites[25];
                int var35 = HelpLayout.ICON_Y;
                byte var36 = var34;
                Graphics graphics8 = GameEngine.graphics;
                sprite.drawFrame(graphics8, var36, 75, var35, 0, 0, 0);
            }

            fonts[1].setCurrentPalette(3);
            numberBuffer.delete(0, numberBuffer.length());
            numberBuffer.append("< ");
            numberBuffer.append(menuCursor + 1);
            numberBuffer.append("/");
            numberBuffer.append(21);
            numberBuffer.append(" >");
            sprite = fonts[1];
            Graphics graphics9 = GameEngine.graphics;
            String text3 = numberBuffer.toString();
            int var40 = HelpLayout.PAGE_COUNTER_Y;
            int var41 = HelpLayout.PAGE_COUNTER_X;
            String text4 = text3;
            Graphics g = graphics9;
            sprite.drawString(g, text4, var41, var40, 17, true);
        }
    }

    private static void stateAbout(int var0) throws Exception {
        if (var0 == 0) {
            initMenu(1);
            setMenuCursor(0);
            setScreenTitle(82);
            setSoftKeys(-1, 2);
            isScreenDirty = true;
            textScrollY = 40 + AboutLayout.TEXT_AREA_HEIGHT;
            aboutFirstTextId = 215;
            gameVersion = GloftSORA.instance.getAppProperty("MIDlet-Version");
            if (gameVersion == null || gameVersion.length() == 0) {
                gameVersion = "0.0.0";
            }
        }

        if (var0 == 1) {
            boolean var1 = false;
            if (!handleMenuInput(1, 5, 5)) {
                textScrollY -= 2;
                if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                    textScrollY -= 2;
                }
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 24, screenWidth, 0 + screenBottom - 48);
            sprite = menuSprites[7];
            int var5 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 0, screenCenterX2, var5, 0, 0, 0);
            int textScrollY2 = textScrollY;
            int aboutFirstTextId2 = aboutFirstTextId;
            int var10 = 0;
            setClipInView(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (textScrollY2 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && aboutFirstTextId2 <= 261) {
                byte var11;
                String text;
                if (aboutFirstTextId2 == 216) {
                    var11 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.getString(aboutFirstTextId2));
                    numberBuffer.append(' ');
                    numberBuffer.append(gameVersion);
                    text = numberBuffer.toString();
                    sprite = fonts[1];
                    String text2 = text;
                    sprite.measureText(text2, null);
                } else {
                    var11 = 3;
                    String text3;
                    int var15;
                    if ((var15 = (text3 = GameEngine.getString(aboutFirstTextId2)).indexOf(94)) != -1) {
                        numberBuffer.delete(0, numberBuffer.length());
                        int var16 = 0;
                        int var17 = var15;

                        while (var15 != -1) {
                            if (var16 != -1 && var17 != -1) {
                                numberBuffer.append(text3.substring(var16, var17));
                                numberBuffer.append('\n');
                            }

                            var16 = var15 + 1;
                            if ((var17 = var15 = text3.indexOf(94, var15 + 1)) == -1 && var16 < text3.length()) {
                                numberBuffer.append(text3.substring(var16));
                            }
                        }

                        text3 = numberBuffer.toString();
                    }

                    text = text3;
                    if (text3 == null) {
                        aboutFirstTextId2++;
                        continue;
                    }

                    sprite = fonts[1];
                    String text4 = text;
                    sprite.measureText(text4, null);
                }

                fonts[1].setCurrentPalette(var11);
                short[] shorts = fonts[1].wrapText(text, 168);
                sprite = fonts[1];
                int var20 = DeviceConfig.screenWidth >> 1;
                int var21 = textScrollY2;
                int var22 = var20;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics3 = GameEngine.graphics;
                sprite.drawWrappedText(graphics3, text5, shorts2, var22, var21, 0, -1, 17, -1);
                sprite = fonts[1];
                String text6 = text;
                sprite.measureText(text6, null);
                if (AnimatedSprite.textWidth > 168) {
                    fonts[1].wrapTextToString(text, 168);
                }

                short var27 = shorts[0];
                if (aboutFirstTextId2 == 216) {
                    var27 = (short)(var27 + 2);
                }

                textScrollY2 += var27 * (fonts[1].getFontHeightAlt() + fonts[1].getLineSpacing());
                if (aboutFirstTextId2 == aboutFirstTextId) {
                    var10 = var27 * (fonts[1].getFontHeightAlt() + fonts[1].getLineSpacing());
                }

                aboutFirstTextId2++;
            }

            setClipInView(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (textScrollY + var10 < 40) {
                textScrollY += var10;
                aboutFirstTextId++;
                if (aboutFirstTextId > 261) {
                    textScrollY = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    aboutFirstTextId = 215;
                }
            }
        }
    }

    private static void statePauseMenu(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(0);
            if (!isCupMode && selectedEventCategory != 6) {
                setPopupItems(1, pauseMenuTextIds);
                initMenu(6);
            } else {
                setPopupItems(1, pauseMenuTextIdsNoRestart);
                initMenu(5);
            }

            setMenuCursor(pauseMenuCursor);
            stateBehindOverlay = getStackedState(stateStackDepth - 1);
            setSoftKeys(1, 2);
            isScreenDirty = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                stopAllSounds();
            }

            musicRestartCountdown = 12;
        }

        if (var0 == 3) {
            if (nextGameState == 42 && !isRaceFinished) {
                isInRaceMenu = false;
            }

            isScreenDirty = true;
            pauseMenuCursor = menuCursor;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0)) {
                stopSoundChannel(0);
            }

            if (updateCheatCodeInput()) {
                isScreenDirty = true;
                return;
            }

            updateDebugCodeInput();
            boolean var1 = false;
            if (handleMenuInput(1, 7, 7)) {
                if (menuCursor == 0) {
                    popState();
                } else if (pauseMenuTargetStates[menuCursor] != -1) {
                    if (!isCupMode && selectedEventCategory != 6) {
                        pushState(pauseMenuTargetStates[menuCursor]);
                    } else {
                        pushState(pauseMenuTargetStatesNoRestart[menuCursor]);
                    }
                }

                pauseMenuCursor = menuCursor;
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (stateBehindOverlay) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    drawRaceFrame();
            }

            drawPopup(menuCursor, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateInGameHelp(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(62);
            setPopupItems(1, null);
            initMenu(1);
            setMenuCursor(0);
            setSoftKeys(-1, 2);
            isScreenDirty = true;
        }

        if (var0 == 1) {
            boolean var1 = false;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (stateBehindOverlay) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    drawRaceFrame();
            }

            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var3, var4);
            drawPopupHeadline(var3, var4);
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(popupFrameIndex, 0, ints, 0);
            fonts[1].setCurrentPalette(1);
            short[] shorts = fonts[1].wrapText(GameEngine.getString(25 + menuCursor), screenWidth - 10);
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(25 + menuCursor);
            short[] shorts2 = shorts;
            String text = string;
            Graphics g = graphics;
            sprite.drawWrappedText(g, text, shorts2, 4, 116, 0, -1, 6, -1);
            isScreenDirty = false;
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(2);
            setPopupItems(2, inGameOptionsTextIds);
            initMenu(2);
            setMenuCursor(0);
            setSoftKeys(1, 2);
            isScreenDirty = true;
        }

        if (var0 == 1) {
            boolean var1 = false;
            boolean var2 = false;
            boolean var3 = false;
            boolean var4;
            int var5 = (var4 = menuCursor == 0) ? 2 : 0;
            if (handleMenuInputWithFlags(1, 7, var5, false, var4, false)) {
                isScreenDirty = true;
                switch (menuCursor) {
                    case 0:
                        setSoundEnabled(!isSoundEnabled());
                        if (!isSoundEnabled()) {
                            stopAllSounds();
                        } else {
                            playSoundWithPriority(1, 20, false, 0);
                        }
                        break;
                    case 1:
                        playSoundWithPriority(1, 20, false, 0);
                        setVibrationEnabled(!isVibrationEnabled());
                        saveGameData();
                        if (isVibrationEnabled()) {
                            GameEngine.vibrate(100);
                        }
                }
            }
        }

        boolean var6;
        if (var0 == 2 && (var6 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (stateBehindOverlay) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    drawRaceFrame();
            }

            int var7 = DeviceConfig.screenWidth >> 1;
            int var8 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var7, var8);
            drawPopupHeadline(var7, var8);
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(popupFrameIndex, 0, ints, 0);
            int length = popupItemTextIds.length;
            int var11 = ints[3] / length;
            int var12 = ints[2];
            int var13 = var7;
            var8 += ints[1];
            menuSprites[3].getFrameRect(popupFrameIndex, 1, ints, 0);

            for (int var14 = 0; var14 < length; var14++) {
                fonts[0].setCurrentPalette(1);
                if (var14 == menuCursor) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var8 + var14 * var11 + (var11 >> 1) + 1, var12 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var12 / 2, var8 + var14 * var11 + (var11 >> 1) + 1, var12 / 2, 6, -16777216, 16711680, 4);
                    fonts[0].setCurrentPalette(2);
                }

                AnimatedSprite sprite = fonts[0];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(popupItemTextIds[var14]);
                int var18 = var13 - InGameOptionsLayout.LABEL_OFFSET_X;
                int var19 = var8 + var14 * var11 + (var11 >> 1);
                int var20 = var18;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var20, var19, 6, true);
                switch (var14) {
                    case 0:
                        sprite = fonts[0];
                        graphics = GameEngine.graphics;
                        string = GameEngine.getString(isSoundEnabled() ? 57 : 58);
                        var18 = var13 + InGameOptionsLayout.VALUE_OFFSET_X;
                        int var23 = var8 + var14 * var11 + (var11 >> 1);
                        int var24 = var18;
                        String text2 = string;
                        Graphics g2 = graphics;
                        sprite.drawString(g2, text2, var24, var23, 10, true);
                        break;
                    case 1:
                        sprite = fonts[0];
                        graphics = GameEngine.graphics;
                        string = GameEngine.getString(isVibrationEnabled() ? 57 : 58);
                        var18 = var13 + InGameOptionsLayout.VALUE_OFFSET_X;
                        int var27 = var8 + var14 * var11 + (var11 >> 1);
                        int var28 = var18;
                        String text3 = string;
                        Graphics g3 = graphics;
                        sprite.drawString(g3, text3, var28, var27, 10, true);
                }
            }

            isScreenDirty = false;
        }
    }

    private static void statePostRaceMenu(int var0) throws Exception {
        int raceTrackIndex2 = getRaceTrackIndex(currentRaceIndex) + 1;
        boolean var2 = selectedEventCategory != 0 || raceTrackIndex2 >= eventsByType[selectedEventCategory].length || !isTrackUnlocked(raceTrackIndex2);
        if (var0 == 0) {
            int var3 = var2 ? 2 : 3;
            int[] ints = var2 ? postRaceMenuTextIds : postRaceMenuTextIdsWithNext;
            initPopup(var3);
            resetPopupCursor(0);
            if (var2) {
                setPopupTitle(15);
            } else {
                setPopupTitle(91);
            }

            setPopupItems(2, ints);
            isScreenDirty = true;
            nextTrackIndex = -1;
            setSoftKeys(1, -1);
        }

        if (var0 == 4) {
            resetPopupCursor(0);
        }

        if (var0 == 5) {
            boolean var5 = false;
            resetPopupCursor(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || hasBeenPaused) {
                resetPopupCursor(0);
                hasBeenPaused = false;
            }

            if (handlePopupNavigation(3, 3)) {
                if (popupSelection == (var2 ? 1 : 2)) {
                    isRaceLoaded = false;
                    stopAllSounds();
                    setLoadingTarget(4, lastMenuState);
                    pushOrRewindToState(4);
                } else if (popupSelection == (var2 ? 0 : 1)) {
                    isRaceLoaded = false;
                    stopAllSounds();
                    pushOrRewindToState(40);
                } else if (popupSelection == 0 && !var2) {
                    if (var2) {
                        return;
                    }

                    nextTrackIndex = raceTrackIndex2;
                    if (selectedEventCategory == 0) {
                        setLoadingTarget(8, 40);
                    } else {
                        setLoadingTarget(8, 41);
                    }

                    pushState(4);
                    isScreenDirty = false;
                    return;
                }
            }
        }

        boolean var6;
        if (var0 == 2 && (var6 = isScreenDirty | GameEngine.hasJustResumed)) {
            drawRoadScene(false);
            drawPopup(popupSelection, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void drawCupResultScreen() {
        AnimatedSprite sprite = menuSprites[4];
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
        sprite = menuSprites[4];
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
        drawTitleBar();
        int var3 = DeviceConfig.screenHeight >> 1;
        if (isCupResultFirstPage) {
            if (cupRank < 3) {
                menuSprites[29].setCurrentPalette(cupRank);
                sprite = menuSprites[29];
                int var4 = menuAnimationFrame % cupRingAnimationFrames;
                int var5 = DeviceConfig.screenHeight >> 1;
                int screenCenterX2 = screenCenterX;
                int var7 = var4;
                Graphics graphics3 = GameEngine.graphics;
                sprite.drawAnimationFrame(graphics3, 4, var7, screenCenterX2, var5, 0, 0, 0);
            }

            fonts[1].setCurrentPalette(1);
            short[] shorts = fonts[1].wrapText(resultMessage, 168);
            sprite = fonts[1];
            int var10 = DeviceConfig.screenWidth >> 1;
            int var11 = var3 + ScreenLayout.RESULT_TEXT_OFFSET_Y;
            int var12 = var10;
            short[] shorts2 = shorts;
            String resultMessage2 = resultMessage;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawWrappedText(graphics4, resultMessage2, shorts2, var12, var11, 0, -1, 17, -1);
        } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
            sprite = menuSprites[9];
            int var16 = newlyUnlockedTracks[unlockedTrackMessageIndex];
            int var17 = ScreenLayout.UNLOCK_ICON_Y;
            int var18 = ScreenLayout.UNLOCK_TRACK_ICON_X;
            int var19 = var16;
            Graphics graphics5 = GameEngine.graphics;
            sprite.drawFrame(graphics5, var19, var18, var17, 0, 0, 0);
            resultMessage = GameEngine.getString(43)
                + " "
                + GameEngine.getString(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                + GameEngine.getString(44);
            fonts[1].setCurrentPalette(1);
            short[] shorts3 = fonts[1].wrapText(resultMessage, 168);
            sprite = fonts[1];
            int var22 = DeviceConfig.screenWidth >> 1;
            int var23 = var3 + ScreenLayout.UNLOCK_TEXT_OFFSET_Y;
            int var24 = var22;
            short[] shorts4 = shorts3;
            String resultMessage3 = resultMessage;
            Graphics graphics6 = GameEngine.graphics;
            sprite.drawWrappedText(graphics6, resultMessage3, shorts4, var24, var23, 0, -1, 17, -1);
        } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
            sprite = menuSprites[60];
            int var28 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
            int var29 = ScreenLayout.UNLOCK_ICON_Y;
            int var30 = ScreenLayout.UNLOCK_DRIVER_ICON_X;
            int var31 = var28;
            Graphics graphics7 = GameEngine.graphics;
            sprite.drawFrame(graphics7, var31, var30, var29, 0, 0, 0);
            resultMessage = GameEngine.getString(42) + " " + GameEngine.getString(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
            fonts[1].setCurrentPalette(1);
            short[] shorts5 = fonts[1].wrapText(resultMessage, 168);
            sprite = fonts[1];
            int var34 = DeviceConfig.screenWidth >> 1;
            int var35 = var3 + ScreenLayout.UNLOCK_TEXT_OFFSET_Y;
            int var36 = var34;
            short[] shorts6 = shorts5;
            String resultMessage4 = resultMessage;
            Graphics graphics8 = GameEngine.graphics;
            sprite.drawWrappedText(graphics8, resultMessage4, shorts6, var36, var35, 0, -1, 17, -1);
        }

        fonts[0].setCurrentPalette(3);
        sprite = fonts[0];
        String resultHeadline2 = resultHeadline;
        sprite.measureText(resultHeadline2, null);
        int var41 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
        sprite = fonts[0];
        int var42 = var3 - 75;
        int var43 = var41;
        String resultHeadline3 = resultHeadline;
        Graphics graphics9 = GameEngine.graphics;
        sprite.drawString(graphics9, resultHeadline3, var43, var42, 20, true);
    }

    private static void stateCupResult(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            clearCupNew(menuSelections[16], menuSelections[18]);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            resultHeadline = GameEngine.getString(cupRank < 3 ? 76 : 75);
            if (cupRank < 3) {
                resultMessage = GameEngine.getString(205 + cupRank);
                setCupMedal(menuSelections[16], menuSelections[18], cupRank);
                saveGameData();
                cupRingAnimationFrames = menuSprites[29].getAnimationFrameCount(4);
            } else {
                resultMessage = GameEngine.getString(204);
            }

            if (hasWonCup) {
                awardCupCompletion(menuSelections[16], menuSelections[18]);
            }

            isCupResultFirstPage = true;
            playSound(0, cupRank < 3 ? 6 : 7, false);
            setScreenTitle(199);
            startPromptBlink();
            isScreenDirty = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            isScreenDirty = true;
            updateBlink(frameDeltaFixed);
            boolean var2 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11) {
                label75: {
                    if (isCupResultFirstPage) {
                        isCupResultFirstPage = false;
                        if (newlyUnlockedDrivers != null || newlyUnlockedTracks != null) {
                            break label75;
                        }
                    } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                        unlockedTrackMessageIndex++;
                        if (unlockedTrackMessageIndex < newlyUnlockedTracks.length || newlyUnlockedDrivers != null) {
                            break label75;
                        }
                    } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                        unlockedDriverMessageIndex++;
                        if (unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                            break label75;
                        }
                    }

                    var2 = true;
                }

                if (var2) {
                    if (isFinalUnlockReached) {
                        isFinalUnlockReached = false;
                        isCupMode = false;
                        pushOrRewindToState(37);
                    } else {
                        isCupMode = false;
                        pushOrRewindToState(lastMenuState);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (isScreenDirty | GameEngine.hasJustResumed) {
                drawCupResultScreen();
            }

            if (isBlinkVisible()) {
                fonts[1].setCurrentPalette(0);
                AnimatedSprite sprite = fonts[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(22);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }
        }
    }

    private static void stateRaceGridIntro(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                startRace();
            }

            startGridIntro();
            setSoftKeys(3, -1);
            isInRaceMenu = true;
            startPromptBlink();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            updateBlink(var2 = milliToFixed(GameEngine.frameDeltaMs));
            if (updateGridIntro(var2) || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                pushState(41);
            }
        }

        if (var0 == 2) {
            drawRoadScene(false);
            if (isBlinkVisible()) {
                fonts[1].setCurrentPalette(0);
                AnimatedSprite sprite = fonts[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(50);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - ScreenLayout.PRESS_KEY_BOTTOM_OFFSET;
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }

            if (gridIntroPhase == 1) {
                int[] ints = new int[4];

                for (int var12 = 1; var12 >= 0; var12--) {
                    int var13 = racers[gridIntroPair - var12].screenX;
                    int var14 = racers[gridIntroPair - var12].screenY - GameEngine.fixedToInt(racers[gridIntroPair - var12].spriteScale * 50);
                    int var15 = 0;
                    AnimatedSprite sprite2 = fonts[1];
                    String text2 = racers[gridIntroPair - var12].driverName;
                    sprite2.measureText(text2, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[61].getFrameRect(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var15 = textWidth - ints[2];
                    }

                    menuSprites[61].getFrameRect(10, 0, ints, 0);
                    int var19 = 0;
                    if (var13 + ints[0] + var15 + ints[2] > DeviceConfig.screenWidth) {
                        var19 = var13 + ints[0] + var15 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var13 - var19 + ints[0], var14 + ints[1], var15 + ints[2], ints[3]);
                    menuSprites[61].getFrameRect(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var13 - var19 + ints[0], var14 + ints[1], var15 + ints[2], ints[3]);
                    sprite2 = menuSprites[61];
                    int var20 = var14;
                    int var21 = var13;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, 10, var21, var20, 0, 0, 0);
                    menuSprites[61].getFrameRect(10, 2, ints, 0);
                    fonts[1].setCurrentPalette(0);
                    int var23;
                    if ((var23 = var13 - var19 + ints[0] + (var15 + ints[2] >> 1)) - textWidth / 2 < 0) {
                        var23 -= var23 - textWidth / 2;
                    }

                    sprite2 = fonts[1];
                    int var24 = var14 + ints[1];
                    int var25 = var23;
                    String text3 = racers[gridIntroPair - var12].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.drawString(graphics3, text3, var25, var24, 17, true);
                }
            }
        }
    }

    private static void stateRaceBriefing(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                startRace();
            }

            if (!isSoundPlaying(0) && !isRaceFinished) {
                playSound(0, raceMusicId, false);
            }

            startIntroCameraPath0();
            setSoftKeys(3, -1);
            isInRaceMenu = true;
            startPromptBlink();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            updateBlink(var2 = milliToFixed(GameEngine.frameDeltaMs));
            if (updateIntroCamera(var2) || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                if (getRaceEventType(currentRaceIndex) == 0) {
                    pushState(39);
                } else {
                    pushState(41);
                }
            }
        }

        if (var0 == 2) {
            drawRoadScene(false);
            if (isBlinkVisible()) {
                fonts[1].setCurrentPalette(0);
                AnimatedSprite sprite = fonts[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(50);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }
        }
    }

    private static void stateRaceCountdown(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                startRace();
            }

            initCamera();
            isFireHeldAtStart = -1;
            setSoftKeys(4, -1);
            isInRaceMenu = false;
            startBoostCharge = 0;
            boolean var1 = false;
            if (!isSoundPlaying(0) && !isRaceFinished) {
                playSound(0, raceMusicId, true);
            }
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            updateRaceStart();
            if (justReleasedKey == 5 || justReleasedKey == 11) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !isInRaceMenu) {
                isInRaceMenu = true;
                pauseMenuCursor = 0;
                pushState(33);
            }
        }

        if (var0 == 2) {
            drawRaceStart();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }
    }

    private static void stateRacing(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                startRace();
            }

            setSoftKeys(isRaceFinished ? -1 : 4, -1);
            isInRaceMenu = false;
        }

        if (var0 == 1) {
            int var1;
            if (handleDebugKey(var1 = GameEngine.getJustReleasedKey())) {
                return;
            }

            if (isRaceFinished) {
                setSoftKeys(-1, -1);
            }

            updateRaceFrame();
            if ((var1 == 18 || GameEngine.hasJustResumed && !isInRaceMenu) && !isRaceFinished) {
                isInRaceMenu = true;
                pauseMenuCursor = 0;
                pushState(33);
            }
        }

        if (var0 == 2) {
            drawRaceFrame();
        }
    }

    private static void sortCupStandings() {
        byte[][] bytes = new byte[cupPoints.length][2];

        for (int var1 = 0; var1 < cupPoints.length; var1++) {
            bytes[var1][0] = (byte)cupPoints[var1];
            bytes[var1][1] = (byte)var1;
        }

        for (int var2 = 0; var2 < bytes.length; var2++) {
            for (int var3 = var2 + 1; var3 < bytes.length; var3++) {
                if (bytes[var3][0] > bytes[var2][0]) {
                    byte var4 = bytes[var3][0];
                    bytes[var3][0] = bytes[var2][0];
                    bytes[var2][0] = var4;
                    byte var5 = bytes[var3][1];
                    bytes[var3][1] = bytes[var2][1];
                    bytes[var2][1] = var5;
                }
            }
        }

        for (int var6 = 0; var6 < cupStandingOrder.length; var6++) {
            cupStandingOrder[var6] = bytes[var6][1];
        }
    }

    private static int getPlayerCupPosition() {
        int var0 = 0;

        for (int var1 = 0; var1 < cupStandingOrder.length; var1++) {
            if (playerRacer.characterType == cupStandingOrder[var1]) {
                var0 = var1;
                break;
            }
        }

        return var0;
    }

    private static void drawRaceResultsTable() {
        int var0 = racers.length <= 6 ? racers.length : 6;
        int var1 = RaceResultsLayout.TABLE_X;
        int var2 = RaceResultsLayout.TABLE_Y;
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(0, 0, ints, 0);
        int var4 = var0;
        int var5 = ints[3] / var4;
        int var6 = ints[2];

        for (int var7 = 0; var7 < var4; var7++) {
            if (var7 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + var7 * var5, var6, var5);
            } else {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + var7 * var5, var6, var5);
            }
        }

        menuSprites[3].getFrameRect(0, 1, ints, 0);
        GameEngine.setTranslucentFillColor(-1726934767);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1], ints[2], ints[3] - 4);
        AnimatedSprite sprite = menuSprites[3];
        int var9 = var2;
        int var10 = var1;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, var10, var9, 0, 0, 0);
        int var12 = RaceResultsLayout.POSITION_X;
        int var13 = RaceResultsLayout.FIRST_ROW_Y;
        int var14 = RaceResultsLayout.PORTRAIT_X;
        boolean var15 = false;
        label163:
        switch (resultsPhase) {
            case 0:
            case 1:
                var15 = !isBlinkVisible() && resultsPhase == 0;
                fonts[0].setCurrentPalette(1);
                if (resultsPhase == 1) {
                    int var16 = resultRevealProgress * DeviceConfig.screenWidth / 140;
                    int var17 = RaceResultsLayout.TITLE_BASELINE_Y + 20;
                    int var18 = var16;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, var18, var17);
                }

                sprite = fonts[0];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(54);
                int var21 = DeviceConfig.screenWidth >> 1;
                int var22 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                int var23 = var21;
                String text = string;
                Graphics g = graphics2;
                sprite.drawString(g, text, var23, var22, 17, true);
                if (resultsPhase == 1) {
                    int screenHeight2 = DeviceConfig.screenHeight;
                    int screenWidth2 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                }

                for (int var28 = 0; var28 < var0; var28++) {
                    RaceEntity racer;
                    int var30;
                    if (var28 == var0 - 1 && playerRacer.racePosition >= var0) {
                        racer = playerRacer;
                        var30 = playerRacer.racePosition + 1;
                    } else {
                        racer = racers[var28];
                        var30 = var28 + 1;
                    }

                    int var31 = var2 + var13 + 27 * var28;
                    int statsIndex = racer.statsIndex;
                    if (racer.entityKind == 0 && var15) {
                        statsIndex = racer.characterType;
                        fonts[0].setCurrentPalette(3);
                        sprite = fonts[0];
                        graphics2 = GameEngine.graphics;
                        string = String.valueOf(var30);
                        var21 = var1 + var12;
                        int var33 = var31 + 5;
                        int var34 = var21;
                        String text2 = string;
                        Graphics g2 = graphics2;
                        sprite.drawString(g2, text2, var34, var33, 20, true);
                    } else {
                        fonts[0].setCurrentPalette(0);
                        sprite = fonts[0];
                        graphics2 = GameEngine.graphics;
                        string = String.valueOf(var30);
                        var21 = var1 + var12;
                        int var37 = var31 + 5;
                        int var38 = var21;
                        String text3 = string;
                        Graphics g3 = graphics2;
                        sprite.drawString(g3, text3, var38, var37, 20, true);
                    }

                    sprite = menuSprites[60];
                    var21 = var1 + var14;
                    int var41 = var31 + -4;
                    int var42 = var21;
                    int var43 = statsIndex;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.drawFrame(graphics3, var43, var42, var41, 0, 0, 0);
                    if (resultRevealRow == var28 && resultsPhase == 0 || resultsPhase == 1) {
                        int var45 = var1 + var14 + 45;
                        int var46 = var31 + 5;
                        int resultRevealProgress2 = resultRevealProgress;
                        int var48 = var46;
                        int var49 = var45;
                        GameEngine.setClip(GameEngine.graphics, var49, var48, resultRevealProgress2, 12);
                    }

                    formatTime(racerTotalTimes[racer.racerId], true, true, false);
                    sprite = fonts[0];
                    graphics2 = GameEngine.graphics;
                    string = numberBuffer.toString();
                    var21 = var1 + var14 + 45;
                    int var50 = var31 + 5;
                    int var51 = var21;
                    String text4 = string;
                    Graphics g4 = graphics2;
                    sprite.drawString(g4, text4, var51, var50, 20, true);
                    int screenHeight3 = DeviceConfig.screenHeight;
                    int screenWidth3 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                    if (resultRevealRow == var28) {
                        break label163;
                    }
                }
                break;
            case 2:
            case 3:
                var15 = !isBlinkVisible() && resultsPhase == 3;
                fonts[0].setCurrentPalette(1);
                if (resultsPhase == 2) {
                    int var56 = resultRevealProgress * DeviceConfig.screenWidth / 140;
                    int var57 = RaceResultsLayout.TITLE_BASELINE_Y + 20;
                    int var58 = var56;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, var58, var57);
                }

                sprite = fonts[0];
                Graphics graphics4 = GameEngine.graphics;
                String string2 = GameEngine.getString(63);
                int var61 = DeviceConfig.screenWidth >> 1;
                int var62 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                int var63 = var61;
                String text5 = string2;
                Graphics g5 = graphics4;
                sprite.drawString(g5, text5, var63, var62, 17, true);
                if (resultsPhase == 2) {
                    int screenHeight4 = DeviceConfig.screenHeight;
                    int screenWidth4 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                }

                for (int var68 = 0; var68 < var0; var68++) {
                    RaceEntity racer2;
                    int var70;
                    if (var68 == var0 - 1 && playerRacer.racePosition >= var0) {
                        racer2 = playerRacer;
                        var70 = playerRacer.racePosition + 1;
                    } else {
                        racer2 = racers[var68];
                        var70 = var68 + 1;
                    }

                    int var71 = var2 + var13 + 27 * var68;
                    int statsIndex2 = racer2.statsIndex;
                    if (racer2.entityKind == 0 && var15) {
                        statsIndex2 = racer2.characterType;
                        fonts[0].setCurrentPalette(3);
                        sprite = fonts[0];
                        graphics4 = GameEngine.graphics;
                        string2 = String.valueOf(var70);
                        var61 = var1 + var12;
                        int var73 = var71 + 5;
                        int var74 = var61;
                        String text6 = string2;
                        Graphics g6 = graphics4;
                        sprite.drawString(g6, text6, var74, var73, 20, true);
                    } else {
                        fonts[0].setCurrentPalette(0);
                        sprite = fonts[0];
                        graphics4 = GameEngine.graphics;
                        string2 = String.valueOf(var70);
                        var61 = var1 + var12;
                        int var77 = var71 + 5;
                        int var78 = var61;
                        String text7 = string2;
                        Graphics g7 = graphics4;
                        sprite.drawString(g7, text7, var78, var77, 20, true);
                    }

                    sprite = menuSprites[60];
                    var61 = var1 + var14;
                    int var81 = var71 + -4;
                    int var82 = var61;
                    int var83 = statsIndex2;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.drawFrame(graphics5, var83, var82, var81, 0, 0, 0);
                    if (resultsPhase == 2) {
                        int var85 = var1 + var14 + 45;
                        int var86 = var71 + 5;
                        int resultRevealProgress3 = resultRevealProgress;
                        int var88 = var86;
                        int var89 = var85;
                        GameEngine.setClip(GameEngine.graphics, var89, var88, resultRevealProgress3, 12);
                    }

                    resultRowTargetY[var68] = var71;
                    resultRowCurrentY[var68] = var71;
                    sprite = fonts[0];
                    string2 = cupPointsBefore[racer2.characterType] + "";
                    var61 = var1 + var14 + 85;
                    int var90 = var71 + 5;
                    int var91 = var61;
                    String text8 = string2;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawString(graphics6, text8, var91, var90, 24, true);
                    fonts[1].setCurrentPalette(0);
                    if (cupPointsBefore[racer2.characterType] > 1) {
                        sprite = fonts[1];
                        graphics4 = GameEngine.graphics;
                        string2 = GameEngine.getString(64);
                        int var94 = var71 + 5 + 5;
                        String text9 = string2;
                        Graphics g8 = graphics4;
                        sprite.drawString(g8, text9, 140, var94, 20, true);
                    } else {
                        sprite = fonts[1];
                        graphics4 = GameEngine.graphics;
                        string2 = GameEngine.getString(65);
                        int var97 = var71 + 5 + 5;
                        String text10 = string2;
                        Graphics g9 = graphics4;
                        sprite.drawString(g9, text10, 140, var97, 20, true);
                    }

                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth5 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                }
                break;
            case 4:
                fonts[0].setCurrentPalette(1);
                sprite = fonts[0];
                Graphics graphics7 = GameEngine.graphics;
                String string3 = GameEngine.getString(63);
                int var104 = DeviceConfig.screenWidth >> 1;
                int var105 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                int var106 = var104;
                String text11 = string3;
                Graphics g10 = graphics7;
                sprite.drawString(g10, text11, var106, var105, 17, true);

                for (int var109 = var0 - 1; var109 >= 0; var109--) {
                    int var110 = var109 + 1;
                    RaceEntity racer3 = findRacerByCharacterType(cupStandingOrder[var109]);
                    int var112 = resultRowCurrentY[racer3.racePosition];
                    int statsIndex3 = racer3.statsIndex;
                    if (racer3.entityKind == 0 && !isBlinkVisible()) {
                        statsIndex3 = racer3.characterType;
                        fonts[0].setCurrentPalette(3);
                        sprite = fonts[0];
                        graphics7 = GameEngine.graphics;
                        string3 = String.valueOf(var110);
                        var104 = var1 + var12;
                        int var114 = var112 + 5;
                        int var115 = var104;
                        String text12 = string3;
                        Graphics g11 = graphics7;
                        sprite.drawString(g11, text12, var115, var114, 20, true);
                    } else {
                        fonts[0].setCurrentPalette(0);
                        sprite = fonts[0];
                        graphics7 = GameEngine.graphics;
                        string3 = String.valueOf(var110);
                        var104 = var1 + var12;
                        int var118 = var112 + 5;
                        int var119 = var104;
                        String text13 = string3;
                        Graphics g12 = graphics7;
                        sprite.drawString(g12, text13, var119, var118, 20, true);
                    }

                    sprite = menuSprites[60];
                    var104 = var1 + var14;
                    int var122 = var112 + -4;
                    int var123 = var104;
                    int var124 = statsIndex3;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.drawFrame(graphics8, var124, var123, var122, 0, 0, 0);
                    sprite = fonts[0];
                    string3 = cupPointsBefore[cupStandingOrder[var109]] + "";
                    var104 = var1 + var14 + 85;
                    int var126 = var112 + 5;
                    int var127 = var104;
                    String text14 = string3;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.drawString(graphics9, text14, var127, var126, 24, true);
                    fonts[1].setCurrentPalette(0);
                    if (cupPointsBefore[cupStandingOrder[var109]] > 1) {
                        sprite = fonts[1];
                        graphics7 = GameEngine.graphics;
                        string3 = GameEngine.getString(64);
                        int var130 = var112 + 5 + 5;
                        String text15 = string3;
                        Graphics g13 = graphics7;
                        sprite.drawString(g13, text15, 140, var130, 20, true);
                    } else {
                        sprite = fonts[1];
                        graphics7 = GameEngine.graphics;
                        string3 = GameEngine.getString(65);
                        int var133 = var112 + 5 + 5;
                        String text16 = string3;
                        Graphics g14 = graphics7;
                        sprite.drawString(g14, text16, 140, var133, 20, true);
                    }
                }
        }

        if (isBlinkVisible() && isResultsWaitingForInput) {
            fonts[1].setCurrentPalette(0);
            sprite = fonts[1];
            Graphics graphics10 = GameEngine.graphics;
            String string4 = GameEngine.getString(50);
            int var138 = DeviceConfig.screenWidth >> 1;
            int var139 = DeviceConfig.screenHeight - 10;
            int var140 = var138;
            String text17 = string4;
            Graphics g15 = graphics10;
            sprite.drawString(g15, text17, var140, var139, 3, true);
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int var4 = RaceResultsLayout.TABLE_X;
            int var5 = RaceResultsLayout.TABLE_Y;
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(3, 0, ints, 0);
            int var7 = ints[3] / 2;
            int var8 = ints[2];
            var5 = DeviceConfig.screenHeight - ints[3] - var5 >> 1;

            for (int var9 = 0; var9 < 2; var9++) {
                if (var9 % 2 == 0) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + 0 * var7, var8, var7);
                } else {
                    GameEngine.setTranslucentFillColor(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + 1 * var7, var8, var7);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            int var11 = var5;
            int var12 = var4;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.drawFrame(graphics2, 3, var12, var11, 0, 0, 0);
            fonts[0].setCurrentPalette(1);
            sprite2 = fonts[0];
            Graphics graphics3 = GameEngine.graphics;
            String string = GameEngine.getString(54);
            int var16 = DeviceConfig.screenWidth >> 1;
            int var17 = var5 + 4;
            int var18 = var16;
            String text = string;
            Graphics g = graphics3;
            sprite2.drawString(g, text, var18, var17, 17, true);
            int var21 = RaceResultsLayout.FIRST_ROW_Y;
            int var22 = RaceResultsLayout.PORTRAIT_X;

            for (int var23 = 0; var23 < 1; var23++) {
                int var24 = var5 + var21 + 0;
                int characterType = playerRacer.characterType;
                sprite2 = menuSprites[60];
                var16 = var4 + 4;
                int var26 = var24 + -4;
                int var27 = var16;
                int var28 = characterType;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.drawFrame(graphics4, var28, var27, var26, 0, 0, 0);
                char var30 = '\u0000';
                var30 = GameEngine.getString(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var30, useShortThousands);
                fonts[0].setCurrentPalette(3);
                sprite2 = fonts[0];
                graphics3 = GameEngine.graphics;
                string = numberBuffer.toString();
                var16 = var4 + var22 + 45;
                int var31 = var24 + 5;
                int var32 = var16;
                String text2 = string;
                Graphics g2 = graphics3;
                sprite2.drawString(g2, text2, var32, var31, 20, true);
            }

            int var35 = var5 + var21 + 27;
            sprite2 = fonts[1];
            graphics3 = GameEngine.graphics;
            string = GameEngine.getString(49);
            var16 = var4 + 4;
            int var36 = var35 + -4 + 2;
            int var37 = var16;
            String text3 = string;
            Graphics g3 = graphics3;
            sprite2.drawString(g3, text3, var37, var36, 20, true);
            char string2 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, string2, useShortThousands);
            sprite2 = fonts[0];
            graphics3 = GameEngine.graphics;
            string = numberBuffer.toString();
            var16 = var4 + var22 + 45;
            int var41 = var35 + 5 + 4;
            int var42 = var16;
            String text4 = string;
            Graphics g4 = graphics3;
            sprite2.drawString(g4, text4, var42, var41, 20, true);
        }

        if (isBlinkVisible()) {
            fonts[1].setCurrentPalette(0);
            AnimatedSprite sprite3 = fonts[1];
            Graphics graphics5 = GameEngine.graphics;
            String string3 = GameEngine.getString(50);
            int var48 = DeviceConfig.screenWidth >> 1;
            int var49 = DeviceConfig.screenHeight - 14;
            int var50 = var48;
            String text5 = string3;
            Graphics g5 = graphics5;
            sprite3.drawString(g5, text5, var50, var49, 3, true);
        }
    }

    private static void drawStopAndGoResult(int var0) {
        drawTimeResult(var0);
    }

    private static void drawTimeResult(int var0) {
        int var1 = RaceResultsLayout.TABLE_X;
        int var2 = RaceResultsLayout.TABLE_Y;
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(3, 0, ints, 0);
        int var4 = ints[3] / 2;
        int var5 = ints[2];
        var2 = DeviceConfig.screenHeight - ints[3] - var2 >> 1;

        for (int var6 = 0; var6 < 2; var6++) {
            if (var6 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + 0 * var4, var5, var4);
            } else {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + 1 * var4, var5, var4);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        int var8 = var2;
        int var9 = var1;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 3, var9, var8, 0, 0, 0);
        fonts[0].setCurrentPalette(1);
        sprite = fonts[0];
        String string = GameEngine.getString(54);
        sprite.measureText(string, null);
        sprite = fonts[0];
        Graphics graphics2 = GameEngine.graphics;
        String string2 = GameEngine.getString(54);
        int var14 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var15 = var2 + 4;
        int var16 = var14;
        String text = string2;
        Graphics g = graphics2;
        sprite.drawString(g, text, var16, var15, 20, true);
        int var19 = RaceResultsLayout.FIRST_ROW_Y;
        int var20 = RaceResultsLayout.PORTRAIT_X;

        for (int var21 = 0; var21 < 1; var21++) {
            int var22 = var2 + var19 + 0;
            int characterType = playerRacer.characterType;
            sprite = menuSprites[60];
            var14 = var1 + 4;
            int var24 = var22 + -4;
            int var25 = var14;
            int var26 = characterType;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, var26, var25, var24, 0, 0, 0);
            formatTime(var0, true, true, false);
            fonts[0].setCurrentPalette(3);
            sprite = fonts[0];
            graphics2 = GameEngine.graphics;
            string2 = numberBuffer.toString();
            var14 = var1 + var20 + 45;
            int var28 = var22 + 5;
            int var29 = var14;
            String text2 = string2;
            Graphics g2 = graphics2;
            sprite.drawString(g2, text2, var29, var28, 20, true);
        }

        int var32 = var2 + var19 + 27;
        sprite = fonts[1];
        graphics2 = GameEngine.graphics;
        string2 = GameEngine.getString(46);
        var14 = var1 + 4;
        int var33 = var32 + 5 - 7;
        int var34 = var14;
        String text3 = string2;
        Graphics g3 = graphics2;
        sprite.drawString(g3, text3, var34, var33, 20, true);
        formatTime(hudBestValue, true, true, false);
        sprite = fonts[0];
        graphics2 = GameEngine.graphics;
        string2 = numberBuffer.toString();
        var14 = var1 + var20 + 45;
        int var37 = var32 + 5 + 4;
        int var38 = var14;
        String text4 = string2;
        Graphics g4 = graphics2;
        sprite.drawString(g4, text4, var38, var37, 20, true);
        if (isBlinkVisible()) {
            fonts[1].setCurrentPalette(0);
            sprite = fonts[1];
            graphics2 = GameEngine.graphics;
            string2 = GameEngine.getString(50);
            var14 = DeviceConfig.screenWidth >> 1;
            int var41 = DeviceConfig.screenHeight - 14;
            int var42 = var14;
            String text5 = string2;
            Graphics g5 = graphics2;
            sprite.drawString(g5, text5, var42, var41, 3, true);
        }
    }

    private static void stateRaceResults(int var0) throws Exception {
        if (var0 == 0) {
            if (isCupMode) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    cupPointsBefore[racers[var1].characterType] = cupPoints[racers[var1].characterType];
                    cupPoints[racers[var1].characterType] = cupPoints[racers[var1].characterType] + CUP_POINTS_BY_PLACE[var1];
                }

                sortCupStandings();
                cupRank = getPlayerCupPosition();
                hasWonCup = cupRank == 0;
            }

            setSoftKeys(-1, -1);
            startPromptBlink();
            resultRowCount = racers.length <= 6 ? racers.length : 6;
            resultRevealRow = 0;
            resultRevealProgress = 0;
            resultsPhase = 0;
            isResultsWaitingForInput = false;
        }

        if (var0 == 1) {
            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            updateRace(frameDeltaFixed);
            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            updateBlink(milliToFixed(GameEngine.frameDeltaMs));
            switch (resultsPhase) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (resultRevealProgress < 140) {
                                resultRevealProgress += 30;
                            } else if (resultRevealRow < resultRowCount) {
                                resultRevealRow++;
                                resultRevealProgress = 0;
                            } else {
                                isResultsWaitingForInput = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            resultRevealRow = resultRowCount;
                            isResultsWaitingForInput = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && isResultsWaitingForInput) {
                        if (isCupMode) {
                            resultsPhase++;
                            resultRevealProgress = 140;
                        } else if (isLastRace()) {
                            pushOrRewindToState(36);
                        } else {
                            setLoadingTarget(8, 40);
                            pushOrRewindToState(4);
                        }

                        isResultsWaitingForInput = false;
                    }
                    break;
                case 1:
                    resultRevealProgress -= 30;
                    if (resultRevealProgress <= 0) {
                        resultRevealProgress = 0;
                        resultsPhase++;
                    }
                    break;
                case 2:
                    resultRevealProgress += 30;
                    if (resultRevealProgress > 140) {
                        resultRevealProgress = 140;
                        resultsPhase++;
                    }
                    break;
                case 3:
                    isResultsWaitingForInput = true;

                    for (int var3 = 0; var3 < racers.length; var3++) {
                        if (cupPointsBefore[racers[var3].characterType] < cupPoints[racers[var3].characterType]) {
                            cupPointsBefore[racers[var3].characterType]++;
                            isResultsWaitingForInput = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && isResultsWaitingForInput) {
                        resultsPhase++;
                        isResultsWaitingForInput = false;

                        for (int var4 = 0; var4 < racers.length; var4++) {
                            if (cupPointsBefore[racers[var4].characterType] < cupPoints[racers[var4].characterType]) {
                                cupPointsBefore[racers[var4].characterType] = cupPoints[racers[var4].characterType];
                            }
                        }

                        boolean var5 = false;

                        for (int var6 = 0; var6 < cupStandingOrder.length; var6++) {
                            RaceEntity racer = findRacerByCharacterType(cupStandingOrder[var6]);
                            if (resultRowCurrentY[racer.racePosition] > resultRowTargetY[var6]) {
                                resultRowCurrentY[racer.racePosition] = resultRowCurrentY[racer.racePosition] - 10;
                                if (resultRowCurrentY[racer.racePosition] < resultRowTargetY[var6]) {
                                    resultRowCurrentY[racer.racePosition] = resultRowTargetY[var6];
                                }

                                var5 = true;
                            } else if (resultRowCurrentY[racer.racePosition] < resultRowTargetY[var6]) {
                                resultRowCurrentY[racer.racePosition] = resultRowCurrentY[racer.racePosition] + 10;
                                if (resultRowCurrentY[racer.racePosition] > resultRowTargetY[var6]) {
                                    resultRowCurrentY[racer.racePosition] = resultRowTargetY[var6];
                                }

                                var5 = true;
                            }
                        }

                        if (cupRaceIndex == 0 || !var5) {
                            cupRaceIndex++;
                            if (cupRaceIndex >= CUP_TRACKS[menuSelections[16]].length) {
                                setLoadingTarget(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                setLoadingTarget(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    isResultsWaitingForInput = true;

                    for (int var8 = 0; var8 < cupStandingOrder.length; var8++) {
                        RaceEntity racer2 = findRacerByCharacterType(cupStandingOrder[var8]);
                        if (resultRowCurrentY[racer2.racePosition] > resultRowTargetY[var8]) {
                            resultRowCurrentY[racer2.racePosition] = resultRowCurrentY[racer2.racePosition] - 10;
                            if (resultRowCurrentY[racer2.racePosition] < resultRowTargetY[var8]) {
                                resultRowCurrentY[racer2.racePosition] = resultRowTargetY[var8];
                            }

                            isResultsWaitingForInput = false;
                        } else if (resultRowCurrentY[racer2.racePosition] < resultRowTargetY[var8]) {
                            resultRowCurrentY[racer2.racePosition] = resultRowCurrentY[racer2.racePosition] + 10;
                            if (resultRowCurrentY[racer2.racePosition] > resultRowTargetY[var8]) {
                                resultRowCurrentY[racer2.racePosition] = resultRowTargetY[var8];
                            }

                            isResultsWaitingForInput = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && isResultsWaitingForInput) {
                        isResultsWaitingForInput = false;
                        cupRaceIndex++;
                        if (cupRaceIndex >= CUP_TRACKS[menuSelections[16]].length) {
                            setLoadingTarget(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            setLoadingTarget(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            drawRoadScene(false);
            switch (selectedEventCategory) {
                case 0:
                    drawRaceResultsTable();
                    return;
                case 1:
                    drawTimeResult(racerTotalTimes[playerRacer.racerId]);
                    return;
                case 2:
                case 3:
                default:
                    break;
                case 4:
                    drawStopAndGoResult(stopAndGoTime);
                    break;
                case 5:
                    drawScoreResult();
                    return;
            }
        }
    }

    private static void stateRatePrompt(int var0) throws Exception {
        if (var0 == 0) {
            setSoftKeys(0, -1);
            isScreenDirty = true;
        }

        if (var0 == 1 && GameEngine.getJustReleasedKey() == 18) {
            pushState(46);
        }

        if (var0 == 2 && isScreenDirty | GameEngine.hasJustResumed) {
            isScreenDirty = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String string = GameEngine.getString(186);
            fonts[1].setCurrentPalette(1);
            short[] shorts = fonts[1].wrapText(string, 155);
            AnimatedSprite sprite = fonts[1];
            int screenCenterY2 = screenCenterY;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text = string;
            Graphics graphics = GameEngine.graphics;
            sprite.drawWrappedText(graphics, text, shorts2, screenCenterX2, screenCenterY2, 0, -1, 3, -1);
        }
    }

    private static void stateMoreGames(int var0) throws Exception {
        if (var0 == 0) {
            stopAllSounds();
            setSoftKeys(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            isMoreGamesNew = false;
            saveGameData();
            InGamePromotion.enterIGP(GameEngine.getString(149), 0);
        }

        if (var0 == 3) {
            GameEngine.mapKey(false, 50, 8);
            GameEngine.mapKey(false, 52, 10);
            GameEngine.mapKey(false, 54, 12);
            GameEngine.mapKey(false, 56, 14);
            GameEngine.mapKey(false, 53, 11);
        }

        if (var0 == 1 && InGamePromotion.updateAndHandleKey(mapKeyToPromotionKey(GameEngine.getJustReleasedKey()))) {
            musicRestartCountdown = 12;
            pushOrRewindToState(6);
        }

        if (var0 == 2) {
            try {
                InGamePromotion.paint(GameEngine.graphics);
            } catch (Throwable t) {
            }
        }

        if (var0 == 4) {
            InGamePromotion.setSuspended(false);
        }

        if (var0 == 5) {
            InGamePromotion.setSuspended(true);
        }
    }

    private static int mapKeyToPromotionKey(int var0) {
        switch (var0) {
            case 1:
                return 21;
            case 2:
                return 32;
            case 3:
                return 23;
            case 4:
                return 24;
            case 5:
            case 18:
                return 25;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            default:
                return 0;
            case 19:
                return 26;
        }
    }

    static void addDynamicRoadObject(int var0, int var1, int var2, int var3, int var4) {
        if (dynamicRoadObjects == null) {
            dynamicRoadObjects = new int[4];
        } else {
            dynamicRoadObjects = growIntArray(dynamicRoadObjects, 4);
        }

        int var5 = dynamicRoadObjects.length - 4;
        int var6 = 0;
        switch (var0) {
            case 2:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(32, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(32, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(30, 8, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(27, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            default:
                var6 = 0;
        }

        dynamicRoadObjects[var5 + 0] = (var0 & 0xFF) << 24 | (var6 & 0xFF) << 16 | var1 & 65535;
        dynamicRoadObjects[var5 + 1] = var2;
        dynamicRoadObjects[var5 + 2] = var3;
        dynamicRoadObjects[var5 + 3] = var4;
    }

    static int[] growIntArray(int[] ints, int var1) {
        int[] ints2 = null;
        if (ints == null) {
            ints2 = new int[var1];
        } else {
            int var3;
            ints2 = new int[var3 = Math.max(0, ints.length + var1)];
            var3 = Math.min(var3, ints.length);

            try {
                GameEngine.copyArray(ints, 0, ints2, 0, var3);
            } catch (Exception e) {
            }
        }

        for (int var5 = ints2.length - 1; var5 >= ints2.length - var1; var5--) {
            ints2[var5] = -1;
        }

        return ints2;
    }

    static int[] removeIntRange(int[] ints, int var1, int var2) {
        if (ints != null && var1 >= 0 && var1 < ints.length && var2 <= ints.length) {
            int[] ints2 = new int[Math.max(0, ints.length - var2)];

            for (int var4 = 0; var4 < var1; var4++) {
                ints2[var4] = ints[var4];
            }

            for (int var5 = var1 + var2; var5 < ints.length; var5++) {
                ints2[var5 - var2] = ints[var5];
            }

            return ints2;
        } else {
            return null;
        }
    }

    static void insertIntDescending(int[] ints, int var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < ints.length; var3++) {
            if (var1 > ints[var3]) {
                var2 = var3;
                break;
            }
        }

        for (int var4 = ints.length - 1; var4 > var2; var4--) {
            ints[var4] = ints[var4 - 1];
        }

        ints[var2] = var1;
    }

    private static void drawLeftRoadEdgeStrip(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, int var10) {
        int var11 = var4;
        int var12;
        int var13;
        int var14;
        if (var1 > var0) {
            if (var0 < var6) {
                var11 = var5 + (var4 - var5) * (var6 - var1) / (var0 - var1) + 1;
                var0 = var6;
            }

            var11--;
            var12 = var0;
            var14 = var11;
            var13 = var1;
        } else {
            if (var1 < var6) {
                var1 = var6;
            }

            var12 = var1;
            var14 = var5;
            var13 = var0;
        }

        int var15 = var3;
        int var16;
        if ((var16 = Math.max(var2, var15)) > var6) {
            if (var13 > var6) {
                if (var9) {
                    int var17 = var10;
                    GameEngine.graphics.setColor(var17);
                    int var18 = var1;
                    fillRectClipped(0, var5, Math.max(var0, var18), viewBottom - var5);
                }

                if (var0 > var1) {
                    int var19 = var8;
                    GameEngine.graphics.setColor(var19);
                    fillTriangleClipped(var13, var11, var1, var5, var12, var11);
                    fillRectClipped(var12, var11, var13 - var12, viewBottom - var11);
                }

                int var20 = var7;
                GameEngine.graphics.setColor(var20);
                fillTriangleClipped(var13, var11, var1, var5, var0, var14);
                if (var11 != var4) {
                    fillRectClipped(var12, var11, var13 - var12, var4 - var11);
                }
            }

            int var21 = var7;
            GameEngine.graphics.setColor(var21);
            if (var16 > var13) {
                fillRectClipped(var13, var5, var16 - var13, var4 - var5);
            }
        }
    }

    private static void drawRightRoadEdgeStrip(
        int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10, int var11
    ) {
        int var12 = var4;
        int var13;
        int var14;
        int var15;
        if (var1 < var0) {
            if (var0 > var7) {
                var12 = var5 + (var4 - var5) * (var7 - var1) / (var0 - var1) + 1;
                var0 = var7;
            }

            var12--;
            var13 = var0;
            var14 = var1;
            var15 = var12;
        } else {
            if (var1 > var7) {
                var1 = var7;
            }

            var13 = var1;
            var14 = var0;
            var15 = var5;
        }

        int var16 = var3;
        int var17;
        if ((var17 = Math.min(var2, var16)) < var7) {
            if (var14 < var7) {
                if (var10) {
                    int var18 = var11;
                    GameEngine.graphics.setColor(var18);
                    int var19 = var1;
                    int var20 = Math.min(var0, var19);
                    int var21 = var1;
                    fillRectClipped(var20, var5, viewWidth - Math.min(var0, var21), viewBottom - var5);
                }

                if (var0 < var1) {
                    int var22 = var9;
                    GameEngine.graphics.setColor(var22);
                    fillTriangleClipped(var14, var12, var1, var5, var13, var12);
                    fillRectClipped(var14, var12, var13 - var14, viewBottom - var12);
                }

                int var23 = var8;
                GameEngine.graphics.setColor(var23);
                fillTriangleClipped(var14, var12, var1, var5, var0, var15);
                if (var12 != var4) {
                    fillRectClipped(var1, var12, var13 - var14, var4 - var12);
                }
            }

            int var24 = var8;
            GameEngine.graphics.setColor(var24);
            if (var17 < var14) {
                if (var17 < var6) {
                    var17 = var6;
                }

                fillRectClipped(var17, var5, var14 - var17, var4 - var5);
            }
        }
    }

    private static void drawGroundSides(
        boolean var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13
    ) {
        boolean groundHillFalling = isGroundHillFalling(var12);
        boolean groundHillFalling2 = isGroundHillFalling(var13);
        var12 = getGroundHillAngle(var12);
        var13 = getGroundHillAngle(var13);
        boolean var16 = var12 != 0 && !groundHillFalling;
        boolean var17 = var13 != 0 && !groundHillFalling2;
        if (!var0) {
            int var18 = var3;
            int var19 = Math.max(var2, var18) + 4;
            int var20 = var9;
            int var21 = Math.min(var19, var20);
            if (var8 < var21) {
                int var22 = var10;
                GameEngine.graphics.setColor(var22);
                if (!groundHillFalling && !groundHillFalling2) {
                    fillRectClipped(var8, var7, var21 - var8, var6 - var7);
                } else if (var12 != 0 && var2 > var8) {
                    int var23 = var6 - GameEngine.fixedToInt(GameEngine.tan(var12) * (var2 - var8 + 4));
                    if (var6 >= viewBottom && var23 < viewBottom) {
                        int lastLeftStripColor2 = lastLeftStripColor;
                        GameEngine.graphics.setColor(lastLeftStripColor2);
                        fillTriangleClipped(var8, var23, var8, var6, var2, var6);
                    }

                    int var25 = var10;
                    GameEngine.graphics.setColor(var25);
                    fillTriangleClipped(var8, var23, var2, var6, var3, var7);
                    if (var13 != 0) {
                        int var26;
                        if ((var26 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var3 - var8 + 4))) < var23) {
                            fillTriangleClipped(var8, var23, var3, var7, var8, var26);
                        }
                    } else if (var7 < var23) {
                        fillTriangleClipped(var8, var7, var8, var23, var3, var7);
                    }
                } else {
                    fillRectClipped(var8, var7, var21 - var8, var6 - var7);
                    if (var13 != 0) {
                        int var27 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var3 - var8 + 4));
                        fillTriangleClipped(var8, var27, var8, var7, var3, var7);
                    }
                }
            }
        }

        if (!var1) {
            var2 += var4;
            var3 += var5;
            int var28 = var3;
            int var29 = Math.min(var2, var28) - 4;
            int var30 = var8;
            int var31 = Math.max(var29, var30);
            if (var9 > var31) {
                int var32 = var11;
                GameEngine.graphics.setColor(var32);
                if (!var16 && !var17) {
                    fillRectClipped(var31, var7, var9 - var31, var6 - var7);
                    return;
                }

                if (var12 != 0 && var2 < var9) {
                    int var33 = var6 - GameEngine.fixedToInt(GameEngine.tan(var12) * (var9 - var2 + 4));
                    int var34 = var11;
                    GameEngine.graphics.setColor(var34);
                    if (var6 >= viewBottom && var33 < viewBottom) {
                        int lastRightStripColor2 = lastRightStripColor;
                        GameEngine.graphics.setColor(lastRightStripColor2);
                        fillTriangleClipped(var2, var6, var9, var6, var9, var33);
                    }

                    fillTriangleClipped(var2, var6, var9, var33, var3, var7);
                    if (var13 != 0) {
                        int var36;
                        if (var9 > var3 && (var36 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var9 - var3 + 4))) < var33) {
                            fillTriangleClipped(var3, var7, var9, var33, var9, var36);
                            return;
                        }
                    } else if (var7 < var33) {
                        fillTriangleClipped(var3, var7, var9, var33, var9, var7);
                    }
                } else {
                    fillRectClipped(var31, var7, var9 - var31, var6 - var7);
                    if (var13 != 0 && var9 > var3) {
                        int var37 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var9 - var3 + 4));
                        fillTriangleClipped(var9, var37, var3, var7, var9, var7);
                        return;
                    }
                }
            }
        }
    }

    static int getLeftLaneBlockEdge(int var0) {
        int var1 = segmentRoadFlags[var0] & 1;
        return -roadHalfWidth + var1 * laneWidth;
    }

    static int getRightLaneBlockEdge(int var0) {
        int var1 = segmentRoadFlags[var0] >> 1 & 1;
        return roadHalfWidth - var1 * laneWidth;
    }

    private static void drawRoadSegments(boolean var0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        boolean var10 = false;
        boolean var11 = false;
        boolean var12 = false;
        roadTopY = viewBottom;
        int viewBottom2 = viewBottom;
        int var14 = viewLeftX - viewOffsetX;
        int viewWidth2 = viewWidth;
        int var16 = 0;
        byte var17 = 0;
        byte var18 = 0;
        boolean var19 = maybeSegmentFlagsU != null;

        int var20;
        for (int i = (var20 = var0 ? 0 : 18) + 17 - 1; i >= var20; i--) {
            boolean var22 = false;
            boolean var23 = false;
            int var24;
            if (slotScreenWidth[i] != 0
                && slotScreenWidth[i + 1] != 0
                && Math.abs(var24 = slotHeading[i]) < MAX_VISIBLE_HEADING
                && (var0 || slotSegmentIndex[i] != slotSegmentIndex[i - var20])) {
                int var25 = slotSegmentIndex[i];
                if (var19) {
                    var17 = maybeSegmentFlagsU[var25];
                    var18 = maybeSegmentFlagsU[(var25 + 1) % segmentCount];
                }

                maybeSlotStripBottomY[i] = viewBottom2;
                slotViewLeft[i] = var14;
                slotViewWidth[i] = viewWidth2;
                int var26 = slotScreenX[i];
                int var27 = slotScreenY[i];
                int var28 = slotScreenWidth[i];
                int var29 = slotScreenX[i + 1];
                int var30 = slotScreenY[i + 1];
                int var31 = slotScreenWidth[i + 1];
                var4 = segmentRoadFlags[var25] & 1;
                var5 = segmentRoadFlags[var25] >> 1 & 1;
                int var32;
                int var33;
                int var34;
                int var35;
                if (var4 <= 0 && var5 <= 0) {
                    var32 = var26;
                    var33 = var29;
                    var34 = var28;
                    var35 = var31;
                    slotLeftEdge[i] = -roadHalfWidth;
                    slotRightEdge[i] = roadHalfWidth;
                } else if (var4 + var5 >= laneDivisions) {
                    var32 = var26 + (var28 >> 1);
                    var33 = var29 + (var31 >> 1);
                    var34 = 0;
                    var35 = 0;
                } else {
                    int var36 = var28 / laneDivisions;
                    int var37 = var31 / laneDivisions;
                    int var38 = var36 * var4;
                    int var39 = var37 * var4;
                    var32 = var26 + var38;
                    var34 = var28 - (var38 + var36 * var5);
                    var33 = var29 + var39;
                    var35 = var31 - (var39 + var37 * var5);
                    slotLeftEdge[i] = -roadHalfWidth + laneWidth * var4;
                    slotRightEdge[i] = roadHalfWidth - laneWidth * var5;
                }

                if (var4 != var6 || var5 != var7) {
                    var10 = false;
                }

                var6 = var4;
                var7 = var5;
                if (var27 >= viewTopY && var30 <= viewBottom) {
                    int var40;
                    if ((var40 = slotCameraDepth[i]) > fogStartDistance) {
                        var3 = (var40 - fogStartDistance << 8) / (17408 - fogStartDistance);
                    } else {
                        var3 = 0;
                    }

                    var16 = var14 + viewWidth2;
                    if (var30 < viewTopY) {
                        var30 = viewTopY;
                    }

                    if (slotViewWidth[i] > 0) {
                        int var41 = (var25 & 1) == 0 ? 0 : 1;
                        var2 = getRoadPaletteValue(2, var25, var41);
                        var1 = getRoadPaletteValue(1, var25, var41);
                        var2 = blendColors(fogColorGround, var2, var3);
                        var1 = blendColors(fogColorGround, var1, var3);
                        int roadPaletteValue = getRoadPaletteValue(2, var25, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var25, 2);
                        roadPaletteValue = blendColors(fogColorGround, roadPaletteValue, var3);
                        roadPaletteValue2 = blendColors(fogColorGround, roadPaletteValue2, var3);
                        if ((segmentSurfaceStyle[var25] & 192) == 64) {
                            int var44 = segmentSurfaceStyle[var25] & 15;
                            int var45 = surfaceStyleColors[var44][var25 & 1] & 16777215;
                            boolean var46 = false;
                            boolean var47 = false;
                            int var48 = (var25 + 1) % segmentCount;
                            if ((segmentSurfaceStyle[var48] & 192) != 64) {
                                var46 = true;
                                var47 = true;
                                var10 = false;
                            } else if ((surfaceStyleFlags[segmentSurfaceStyle[var48] & 15] & 1) == 0 && (surfaceStyleFlags[var44] & 1) != 0) {
                                var46 = true;
                                var10 = false;
                            } else if ((surfaceStyleFlags[segmentSurfaceStyle[var48] & 15] & 2) == 0 && (surfaceStyleFlags[var44] & 2) != 0) {
                                var47 = true;
                                var10 = false;
                            }

                            int var49;
                            if (((var49 = surfaceStyleColors[var44][var25 & 1]) & 16777215) != 16711935) {
                                var49 = blendColors(fogColorObjects, var49, var3);
                            }

                            int var50 = maybeSurfaceStyleSizes[var44];
                            int var51 = slotPerspectiveScale[i];
                            if (!var10) {
                                var11 = false;
                                var12 = false;
                                byte var52 = surfaceStyleFlags[var44];
                                int var53 = slotPerspectiveScale[i + 1];
                                int var54 = GameEngine.fixedToInt(var50 * var53);
                                if ((var52 & 1) != 0) {
                                    var8 = var33 - var54;
                                    var11 = true;
                                }

                                if ((var52 & 2) != 0) {
                                    var9 = var33 + var35 + var54;
                                    var12 = true;
                                }

                                var10 = true;
                            }

                            var50 = GameEngine.fixedToInt(var50 * var51);
                            int var55 = 0;
                            if (var45 != 1193046) {
                                if (var11) {
                                    int var56 = var8;
                                    int var57;
                                    var8 = var57 = var32 - var50;
                                    int var58 = var14;
                                    if (!var0) {
                                        int var59 = slotScreenX[i - 17];
                                        int var60 = slotScreenWidth[i - 17];
                                        int var61 = var59 + var60;
                                        var58 = Math.max(var14, var61);
                                    }

                                    drawLeftRoadEdgeStrip(var57, var56, var32 + 4, var33 + 4, var27, var30, var58, var1, var49, var46, roadPaletteValue2);
                                    var22 = true;
                                    int var62 = var33;
                                    var55 = Math.max(var32, var62);
                                }

                                if (var12) {
                                    int var63 = var9;
                                    int var64;
                                    var9 = var64 = var32 + var34 + var50;
                                    drawRightRoadEdgeStrip(
                                        var64, var63, var32 + var34 - 4, var33 + var35 - 4, var27, var30, var55, var16, var2, var49, var47, roadPaletteValue
                                    );
                                    var23 = true;
                                }
                            } else {
                                if (var11) {
                                    var22 = true;
                                }

                                if (var12) {
                                    var23 = true;
                                }
                            }
                        }

                        drawGroundSides(var22, var23, var32, var33, var34, var35, var27, var30, var14, var16, var1, var2, var17, var18);
                    }
                }

                if (var27 >= viewBottom) {
                    if (var19 && maybeSegmentFlagsU[var25] != 0) {
                        lastLeftStripColor = var1;
                        lastRightStripColor = var2;
                    } else {
                        lastLeftStripColor = 16711935;
                        lastRightStripColor = 16711935;
                    }
                }

                if (i + 1 < var20 + 17) {
                    var25 = slotSegmentIndex[i + 1];
                }

                if ((segmentSurfaceStyle[var25] & 32) != 0) {
                    var10 = false;
                }
            }
        }

        slotViewLeft[var20 + 17] = var14;
        slotViewWidth[var20 + 17] = viewWidth2;
    }

    private static void drawRoadsideBackdropBands(boolean var0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        roadTopY = viewBottom;
        int viewBottom2 = viewBottom;
        int var5 = viewLeftX - viewOffsetX;
        int viewWidth2 = viewWidth;

        int var7;
        for (int var8 = var7 = var0 ? 0 : 17; var8 < var7 + 17; var8++) {
            int var9;
            if (slotScreenWidth[var8] != 0
                && slotScreenWidth[var8 + 1] != 0
                && Math.abs(var9 = slotHeading[var8]) < MAX_VISIBLE_HEADING
                && (var0 || slotSegmentIndex[var8] != slotSegmentIndex[var8 - var7])) {
                int var10 = slotSegmentIndex[var8];
                maybeSlotStripBottomY[var8] = viewBottom2;
                slotViewLeft[var8] = var5;
                slotViewWidth[var8] = viewWidth2;
                int var11 = slotScreenX[var8];
                int var12 = slotScreenY[var8];
                int var13 = slotScreenWidth[var8];
                int var14 = slotScreenX[var8 + 1];
                int var15 = slotScreenY[var8 + 1];
                int var16 = slotScreenWidth[var8 + 1];
                var2 = segmentRoadFlags[var10] & 1;
                var3 = segmentRoadFlags[var10] >> 1 & 1;
                if (var12 >= viewTopY && var15 <= viewBottom) {
                    if (var12 < var15) {
                        if (var12 < viewBottom2) {
                            viewBottom2 = var12 + 1;
                        }

                        maybeSlotStripBottomY[var8] = viewBottom2;
                    } else if (var12 >= var15) {
                        var1 = var12;
                        if (var12 >= roadTopY) {
                            var1 = roadTopY - 1;
                        } else if (var1 >= viewBottom) {
                            var1 = viewBottom - 1;
                        }

                        if (var15 < viewTopY) {
                            var15 = viewTopY;
                        }

                        if (var1 >= var15 && slotViewWidth[var8] > 0) {
                            if (var2 + var3 < laneDivisions) {
                                if (segmentRoadsideImage[(var10 << 1) + 1] != 6) {
                                    maybeDrawBackgroundImageSpan(
                                        roadsidePixels[segmentRoadsideImage[var10 << 1]],
                                        var8,
                                        var15,
                                        var12,
                                        var14,
                                        var14 + var16,
                                        var11,
                                        var11 + var13,
                                        var2,
                                        var3,
                                        0,
                                        -1
                                    );
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var15, screenWidth + 20, var12 - var15);
                                }

                                roadTopY = var1 + 1;
                            } else {
                                roadTopY = var15;
                            }
                        }
                    }
                }
            }
        }

        slotViewLeft[var7 + 17] = var5;
        slotViewWidth[var7 + 17] = viewWidth2;
    }

    private static void maybeDrawBackgroundImageSpan(
        int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11
    ) {
        if (var2 < var3 && var4 <= var5 && var6 <= var7) {
            int screenWidth2 = DeviceConfig.screenWidth;
            int screenHeight2 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < screenHeight2) {
                boolean var14 = (var10 & 2) != 0;
                int backdropImageWidth2 = backdropImageWidth;
                int backdropImageHeight2 = backdropImageHeight;
                int var17 = var4;
                int var18 = var6;
                if (var8 > 0) {
                    var4 += var8 * (var5 - var4 + 1) / laneDivisions;
                    var6 += var8 * (var7 - var6 + 1) / laneDivisions;
                }

                if (var9 > 0) {
                    var5 -= var9 * (var5 - var17 + 1) / laneDivisions;
                    var7 -= var9 * (var7 - var18 + 1) / laneDivisions;
                }

                if (var4 <= var5 && var6 <= var7) {
                    int var19;
                    var17 = var19 = var3 - var2;
                    int var20 = (var18 = backdropImageHeight2 << DeviceConfig.fixedPointShift) / var17;
                    int var21 = 0;
                    if (var14) {
                        var21 = var18 - var20;
                        var20 = -var20;
                    }

                    int var22 = var6 - var4;
                    int var23 = var7 - var5;
                    int var24 = (var22 << DeviceConfig.fixedPointShift) / var17;
                    int var25 = (var23 << DeviceConfig.fixedPointShift) / var17;
                    int var26 = var4 << DeviceConfig.fixedPointShift;
                    int var27 = var5 << DeviceConfig.fixedPointShift;
                    if (var2 < 0) {
                        int var28 = 0 - var2;
                        if ((var19 -= var28) <= 0) {
                            return;
                        }

                        if ((var21 += var20 * var28) < 0 || var21 >= var18) {
                            return;
                        }

                        var26 += var24 * var28;
                        var27 += var25 * var28;
                        var4 = GameEngine.fixedToInt(var26);
                        var5 = GameEngine.fixedToInt(var27);
                        var2 = 0;
                    }

                    int var29;
                    if ((var29 = GameEngine.fixedToInt(var21)) >= 0 && var29 < backdropImageHeight2) {
                        if (var3 > screenHeight2) {
                            int var30 = var3 - screenHeight2;
                            if ((var19 -= var30) <= 0) {
                                return;
                            }

                            var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var24 * var30);
                            var7 = GameEngine.fixedToInt((var7 << DeviceConfig.fixedPointShift) - var25 * var30);
                            var3 = screenHeight2;
                        }

                        int var31 = var4 <= var6 ? var4 : var6;
                        int var32 = var5 >= var7 ? var5 : var7;
                        if (var31 < screenWidth2 && var32 > 0) {
                            if (var31 < 0) {
                                var31 = 0;
                            }

                            if (var32 > screenWidth2) {
                                var32 = screenWidth2;
                            }

                            int var33;
                            if ((var33 = var32 - var31) > 0) {
                                int var34 = GameEngine.fixedToInt(var26);
                                int var35 = GameEngine.fixedToInt(var27);
                                int var36 = 0;
                                int var37 = 0;
                                int var38 = 0;
                                int[] scanlineBuffer2 = scanlineBuffer;
                                boolean var40 = var7 <= var31;
                                boolean var41 = var6 >= var32;
                                int var42 = (GameEngine.FIXED_ONE << 1) / 3;

                                for (int var43 = var2; var43 < var3; var43++) {
                                    if (var34 >= var32) {
                                        if (var41) {
                                            var19 -= var3 - var43;
                                            break;
                                        }
                                    } else if (var35 <= var31) {
                                        if (var40) {
                                            var19 -= var3 - var43;
                                            break;
                                        }
                                    } else if (var34 < var35) {
                                        int var44 = 0;
                                        int var45 = var38;
                                        var37 = var29 * backdropImageWidth2;
                                        int var46;
                                        boolean var47 = (var46 = (backdropImageWidth2 << DeviceConfig.fixedPointShift) / (var35 - var34)) < var42;
                                        if (var34 != var31) {
                                            if (var34 < var31) {
                                                var44 = 0 + var46 * (var31 - var34);
                                                var34 = var31;
                                            } else {
                                                int var48 = var34 - var31;
                                                var45 += var48;
                                                System.arraycopy(patternRow, 0, scanlineBuffer2, var38, var48);
                                            }
                                        }

                                        if (var35 != var32) {
                                            if (var35 > var32) {
                                                var35 = var32;
                                            } else {
                                                System.arraycopy(patternRow, 0, scanlineBuffer2, var38 + var35 - var31, var32 - var35);
                                            }
                                        }

                                        if (var47) {
                                            int var49 = 0;
                                            int var50 = ints[var37];

                                            while (var34 < var35) {
                                                var36 = var44 >> DeviceConfig.fixedPointShift;
                                                if (var49 != var36) {
                                                    var37 += var36 - var49;
                                                    var50 = ints[var37];
                                                    var49 = var36;
                                                }

                                                scanlineBuffer2[var45] = var50;
                                                var45++;
                                                var44 += var46;
                                                var34++;
                                            }
                                        } else {
                                            while (var34 < var35) {
                                                scanlineBuffer2[var45] = ints[var37 + (var44 >> DeviceConfig.fixedPointShift)];
                                                var45++;
                                                var44 += var46;
                                                var34++;
                                            }
                                        }
                                    }

                                    var38 += var33;
                                    var26 += var24;
                                    var27 += var25;
                                    var21 += var20;
                                    var34 = var26 >> DeviceConfig.fixedPointShift;
                                    var35 = var27 >> DeviceConfig.fixedPointShift;
                                    var29 = var21 >> DeviceConfig.fixedPointShift;
                                }

                                if (var19 > 0) {
                                    int var51 = var19;
                                    int var52 = var33;
                                    int var53 = var2;
                                    int var54 = var31;
                                    int var55 = var33;
                                    int[] ints2 = scanlineBuffer2;
                                    Graphics graphics = GameEngine.graphics;
                                    GameEngine.drawRgb(GameEngine.graphics, ints2, 0, var55, var54, var53, var52, var51, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void computeStripBottoms() {
        int var0 = 0;
        int var1 = 0;
        int var2 = 0;
        roadTopY = viewBottom;
        int viewBottom2 = viewBottom;

        for (int var4 = 0; var4 < 17; var4++) {
            int var5;
            if (slotScreenWidth[var4] != 0 && slotScreenWidth[var4 + 1] != 0 && Math.abs(var5 = slotHeading[var4]) < MAX_VISIBLE_HEADING) {
                int var6 = slotSegmentIndex[var4];
                maybeSlotStripBottomY[var4] = viewBottom2;
                int var7 = slotScreenY[var4];
                int var8 = slotScreenY[var4 + 1];
                var1 = segmentRoadFlags[var6] & 1;
                var2 = segmentRoadFlags[var6] >> 1 & 1;
                if (var7 >= viewTopY && var8 <= viewBottom) {
                    if (var7 < var8) {
                        if (var7 < viewBottom2) {
                            viewBottom2 = var7 + 1;
                        }
                    } else if (var7 >= var8) {
                        var0 = var7;
                        if (var7 >= roadTopY) {
                            var0 = roadTopY - 1;
                        } else if (var0 >= viewBottom) {
                            var0 = viewBottom - 1;
                        }

                        if (var8 < viewTopY) {
                            var8 = viewTopY;
                        }

                        if (var0 >= var8 && slotViewWidth[var4] > 0) {
                            if (var1 + var2 >= laneDivisions) {
                                roadTopY = var8;
                            } else {
                                while (var0 >= var8) {
                                    var0--;
                                }

                                roadTopY = var0 + 1;
                            }
                        }
                    }
                }
            }
        }
    }

    private static int getSegmentLengthAtLateral(int var0, int var1) {
        if (segmentCurve[var0] == 0) {
            return 1024;
        } else {
            return segmentCurve[var0] > 0
                ? 1024 + GameEngine.fixedToInt((roadHalfWidth + var1) * GameEngine.tan(segmentCurve[var0]))
                : 1024 + GameEngine.fixedToInt((roadHalfWidth - var1) * GameEngine.tan(-segmentCurve[var0]));
        }
    }

    private static void drawRoadScene(boolean var0) {
        forkSlot = -1;
        int var1 = nextSegment(cameraSegment);
        int var2;
        if (segmentCurve[var1] != 0) {
            int segmentLengthAtLateral = getSegmentLengthAtLateral(var1, cameraLateral);
            var2 = cameraProgress * 1024 / segmentLengthAtLateral;
        } else {
            var2 = cameraProgress;
        }

        int var4;
        if (cameraYaw + cameraYawExtra != 0) {
            var2 = GameEngine.fixedToInt(var2 * GameEngine.cos(cameraYaw + cameraYawExtra));
            var4 = -(cameraLateral - GameEngine.fixedToInt(GameEngine.tan(cameraYaw + cameraYawExtra) * var2));
        } else {
            var4 = -cameraLateral;
        }

        var2 = -var2;
        projectRoadSlots(true, cameraSegment, cameraYaw + cameraYawExtra, var4, var2, -appliedCameraHeight);
        if (hasSecondRoad) {
            projectRoadSlots(false, forkSegment, forkHeading, forkCameraX, forkCameraDepth, forkCameraY);
            if (forkSlot != -1) {
                boolean var5 = false;
                int var6 = forkSlot + 1;
                int var7 = forkSlot + 1 + 18;
                slotScreenX[var7] = slotScreenX[var6];
                slotScreenY[var7] = slotScreenY[var6];
                slotScreenWidth[var7] = slotScreenWidth[var6];
                var4 = slotCameraX[var6];
                var2 = slotCameraDepth[var6];
                int var8 = maybeSlotCameraY[var6];
                int cameraPitch2 = cameraPitch;

                for (int var10 = 18 + forkSlot; var10 >= 18; var10--) {
                    int var11 = var4 - roadHalfWidth;
                    int var12 = var2;
                    int var13 = var8;
                    int var14;
                    int var15 = var14 = slotHeading[var10];
                    int var16 = -GameEngine.cos(GameEngine.ANGLE_90 - var15);
                    int var17 = GameEngine.cos(cameraPitch2);
                    int var18 = cameraPitch2;
                    int var19 = GameEngine.cos(GameEngine.ANGLE_90 - var18);
                    var4 -= convertFixedPointBits(var16, DeviceConfig.fixedPointShift, 10);
                    var2 -= convertFixedPointBits(var17, DeviceConfig.fixedPointShift, 10);
                    var8 -= convertFixedPointBits(var19, DeviceConfig.fixedPointShift, 10);
                    int var20 = var4 - roadHalfWidth;
                    int var21 = var2;
                    int var22 = var8;
                    maybeProjectRoadPoint(var10, var2, var17, var20, var21, var22, var11, var12, var13);
                    slotCameraX[var10] = var4;
                    slotCameraDepth[var10] = var2;
                    maybeSlotCameraY[var10] = var8;
                    slotDirX[var10] = var16;
                    slotDirZ[var10] = var17;
                    slotDirY[var10] = var19;
                }
            }
        }

        projectRibbonAnchors();
        computeStripBottoms();
        drawSkyAndHorizon(0, 0, 0);
        setClipInView(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        drawRoadSegments(true);
        drawRibbons();

        for (int var23 = 0; var23 < racers.length; var23++) {
            projectRaceEntity(racers[var23], true);
            if (hasSecondRoad) {
                projectRaceEntity(racers[var23], false);
            }
        }

        for (int var24 = 0; var24 < itemProjectiles.length; var24++) {
            if (itemProjectiles[var24].isActive) {
                projectRaceEntity(itemProjectiles[var24], true);
            }
        }

        if (weatherType == 1) {
            updateSunPosition();
        }

        drawRoadsideObjects(hasSecondRoad);
        RaceEffects.drawQueuedEffects();
        RaceEffects.drawPopups();
        if (!var0) {
            drawSpeedLines();
        }
    }

    private static void maybeProjectRoadPoint(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        slotScreenWidth[var0] = 0;
        slotPerspectiveScale[var0] = 0;
        if (var7 >= 200) {
            if (var4 < 200) {
                var3 += (var6 - var3) * (200 - var4) / (var7 - var4);
                var5 += (var8 - var5) * (200 - var4) / (var7 - var4);
                var4 = 200;
            }

            int maybeCameraPresetParam2 = maybeCameraPresetParam;
            int var10 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
            int var11 = maybeCameraPreset - GameEngine.fixedToInt(var5 * var10);
            int var12 = screenCenterX + GameEngine.fixedToInt(var3 * var10);
            int var13 = GameEngine.fixedToInt((roadHalfWidth << 1) * var10);
            slotScreenX[var0] = var12;
            slotScreenY[var0] = var11;
            slotScreenWidth[var0] = var13;
        }

        if (var7 >= 200) {
            if ((var4 = var1 - convertFixedPointBits(var2, DeviceConfig.fixedPointShift, 10)) < 10) {
                var4 = 10;
            }

            int maybeCameraPresetParam3 = maybeCameraPresetParam;
            slotSpriteScale[var0] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4);
            if (var4 < 200) {
                var4 = 200;
            }

            int maybeCameraPresetParam4 = maybeCameraPresetParam;
            slotPerspectiveScale[var0] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
        }
    }

    private static void projectRoadSlots(boolean var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = var1;
        int var10 = var2;
        int var11 = segmentSlope[var9] - (cameraPitch + cameraPitchOffset);
        int var12 = var3;
        int var13 = var4;
        int var14 = var5;
        if (var0) {
            hasSecondRoad = false;

            for (int var15 = 0; var15 < 17; var15++) {
                int var16;
                if ((var16 = var9 - var15) < 0) {
                    var16 += segmentCount;
                }

                int var17;
                if ((var17 = maybeFindBranchAEnd(var16)) != -1) {
                    hasSecondRoad = true;
                    isOnFirstBranch = var16 == getBranchATargetA(var17);
                    walkCameraSpaceAlongRoad(var3, var4, var5, var2, var1, getBranchAStartA(var17), cameraPitch, isOnFirstBranch);
                    int var18 = isOnFirstBranch ? getBranchATargetB(var17) + var15 : getBranchATargetA(var17) + var15;
                    walkCameraSpaceAlongRoad(
                        forkCameraX, forkCameraDepth, forkCameraY, forkHeading, getBranchAStartA(var17), var18, cameraPitch, !isOnFirstBranch
                    );
                    forkSegment = var18;
                    if (!isOnFirstBranch) {
                        var1 = var9;
                        var2 = var10;
                        var3 = var12;
                        var4 = var13;
                        var5 = var14;
                        var9 = forkSegment;
                        var10 = forkHeading;
                        var11 = segmentSlope[var9] - cameraPitch;
                        var12 = forkCameraX;
                        var13 = forkCameraDepth;
                        var14 = forkCameraY;
                        forkSegment = var1;
                        forkHeading = var2;
                        forkCameraX = var3;
                        forkCameraDepth = var4;
                        forkCameraY = var5;
                    }
                    break;
                }
            }
        }

        int var19 = GameEngine.fixedToInt(playerRacer.segmentProgress * GameEngine.cos(var11 - GameEngine.ANGLE_90));
        if (playerRacer.segmentIndex != cameraSegment) {
            var19 += GameEngine.fixedToInt(GameEngine.cos(segmentSlope[cameraSegment] - (cameraPitch + cameraPitchOffset) - GameEngine.ANGLE_90) << 10);
        }

        var14 -= var19 + maybeSmoothedPlayerValue;
        int var20 = 0;

        int var21;
        int var22;
        for (var21 = var22 = var0 ? 0 : 18; var21 < var22 + 17; var21++) {
            slotEntityCount[var21] = 0;
            slotHeading[var21] = var10;
            int var23 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var20 = GameEngine.cos(var11);
            int var24 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var21] = var9;
            slotCameraX[var21] = var12;
            slotCameraDepth[var21] = var13;
            maybeSlotCameraY[var21] = var14;
            slotDirX[var21] = var23;
            slotDirZ[var21] = var20;
            slotDirY[var21] = var24;
            int var25 = var12 - roadHalfWidth;
            int var26 = var13;
            int var27 = var14;
            var12 += convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10);
            var13 += convertFixedPointBits(var20, DeviceConfig.fixedPointShift, 10);
            var14 += convertFixedPointBits(var24, DeviceConfig.fixedPointShift, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var13;
            var8 = var14;
            maybeProjectRoadPoint(var21, var13, var20, var25, var26, var27, var6, var7, var8);
            int var28;
            if ((var28 = maybeFindBranchAStart(var9)) != -1) {
                if (var0) {
                    hasSecondRoad = true;
                    forkSegment = var1;
                    forkHeading = var2;
                    forkCameraX = var3;
                    forkCameraDepth = var4;
                    forkCameraY = var5;
                }

                if (var0) {
                    var9 = getBranchATargetA(var28);
                } else {
                    var9 = getBranchATargetB(var28);
                }

                var9--;
            } else {
                int var29;
                if ((var29 = maybeFindBranchBStart(var9)) != -1) {
                    if (var0 && var21 + 1 < 17) {
                        hasSecondRoad = true;
                        isOnFirstBranch = var9 == getBranchBStartA(var29);
                        forkSlot = var21;
                        walkCameraSpaceAlongRoad(var3, var4, var5, var2, var1, getBranchBTargetA(var29), cameraPitch, isOnFirstBranch);
                        int var30 = isOnFirstBranch ? getBranchBStartB(var29) - var21 : getBranchBStartA(var29) - var21;
                        walkCameraSpaceAlongRoad(
                            forkCameraX, forkCameraDepth, forkCameraY, forkHeading, getBranchBTargetA(var29), var30, cameraPitch, !isOnFirstBranch
                        );
                        forkSegment = var30;
                    }

                    var9 = getBranchBTargetA(var29);
                    var9--;
                }
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - (cameraPitch + cameraPitchOffset);
        }

        slotScreenWidth[var21] = 0;
        slotPerspectiveScale[var21] = 0;
        if (var7 >= 200 && var20 > 0) {
            int maybeCameraPresetParam2 = maybeCameraPresetParam;
            int var32 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            int var33 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var32);
            int var34 = screenCenterX + GameEngine.fixedToInt(var6 * var32);
            int var35 = GameEngine.fixedToInt((roadHalfWidth << 1) * var32);
            slotCameraX[var21] = var12;
            slotCameraDepth[var21] = var13;
            maybeSlotCameraY[var21] = var14;
            if (var35 < 25) {
                var34 += var35 - 25 >> 1;
                var35 = 25;
            }

            slotScreenX[var21] = var34;
            slotScreenY[var21] = var33;
            slotScreenWidth[var21] = var35;
            slotPerspectiveScale[var21] = var32;
        }
    }

    private static void walkCameraSpaceAlongRoad(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        forkCameraX = var0;
        forkCameraDepth = var1;
        forkCameraY = var2;
        forkSegment = var4;
        forkHeading = var3;
        if (var4 > var5) {
            while (var4 > var5) {
                int var8 = maybeFindBranchAEnd(var4);
                int var9 = maybeFindBranchBEnd(var4);
                if (var8 != -1) {
                    var4 = var7 ? getBranchAStartA(var8) : getBranchAStartB(var8);
                } else if (var9 != -1) {
                    var4 = var7 ? getBranchBStartA(var9) : getBranchBStartB(var9);
                } else {
                    var4--;
                }

                int var10 = segmentSlope[var4] - var6;
                forkHeading = forkHeading - segmentCurve[var4];
                int forkHeading2 = forkHeading;
                forkCameraX = forkCameraX + convertFixedPointBits(GameEngine.cos(forkHeading - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
                forkCameraDepth = forkCameraDepth - convertFixedPointBits(GameEngine.cos(var10), DeviceConfig.fixedPointShift, 10);
                forkCameraY = forkCameraY - convertFixedPointBits(GameEngine.cos(var10 - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
            }
        } else if (var4 < var5) {
            while (var4 < var5) {
                int var12 = maybeFindBranchAStart(var4);
                int var13 = maybeFindBranchBStart(var4);
                if (var12 != -1) {
                    var4 = var7 ? getBranchATargetA(var12) : getBranchATargetB(var12);
                } else if (var13 != -1) {
                    var4 = var7 ? getBranchBTargetA(var13) : getBranchBTargetB(var13);
                } else {
                    var4++;
                }

                int var14 = segmentSlope[var4] - var6;
                forkHeading = forkHeading + segmentCurve[var4];
                int forkHeading3 = forkHeading;
                forkCameraX = forkCameraX - convertFixedPointBits(GameEngine.cos(forkHeading - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
                forkCameraDepth = forkCameraDepth + convertFixedPointBits(GameEngine.cos(var14), DeviceConfig.fixedPointShift, 10);
                forkCameraY = forkCameraY + convertFixedPointBits(GameEngine.cos(var14 - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
            }
        }
    }

    static int nextSegment(int var0) {
        if (++var0 >= segmentCount) {
            var0 = 0;
        }

        return var0;
    }

    static int previousSegment(int var0) {
        if (--var0 < 0) {
            var0 = segmentCount - 1;
        }

        return var0;
    }

    static int maybeFindBranchAStart(int var0) {
        if (maybeBranchTableA == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableA.length; var1 = (byte)(var1 + 4)) {
            if (maybeBranchTableA[var1 + 0] == var0 || maybeBranchTableA[var1 + 1] == var0) {
                return var1;
            }
        }

        return -1;
    }

    private static int maybeFindBranchAEnd(int var0) {
        if (maybeBranchTableA == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableA.length; var1 = (byte)(var1 + 4)) {
            if (maybeBranchTableA[var1 + 2] == var0 || maybeBranchTableA[var1 + 3] == var0) {
                return var1;
            }
        }

        return -1;
    }

    static int maybeFindBranchBStart(int var0) {
        if (maybeBranchTableB == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableB.length; var1 = (byte)(var1 + 4)) {
            if (maybeBranchTableB[var1 + 0] == var0 || maybeBranchTableB[var1 + 1] == var0) {
                return var1;
            }
        }

        return -1;
    }

    private static int maybeFindBranchBEnd(int var0) {
        if (maybeBranchTableB == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableB.length; var1 = (byte)(var1 + 4)) {
            if (maybeBranchTableB[var1 + 2] == var0 || maybeBranchTableB[var1 + 3] == var0) {
                return var1;
            }
        }

        return -1;
    }

    private static int getBranchAStartA(int var0) {
        return maybeBranchTableA[var0 + 0];
    }

    private static int getBranchAStartB(int var0) {
        return maybeBranchTableA[var0 + 1];
    }

    static int getBranchATargetA(int var0) {
        return maybeBranchTableA[var0 + 2];
    }

    static int getBranchATargetB(int var0) {
        return maybeBranchTableA[var0 + 3];
    }

    static int getBranchBStartA(int var0) {
        return maybeBranchTableB[var0 + 0];
    }

    static int getBranchBStartB(int var0) {
        return maybeBranchTableB[var0 + 1];
    }

    static int getBranchBTargetA(int var0) {
        return maybeBranchTableB[var0 + 2];
    }

    private static int getBranchBTargetB(int var0) {
        return maybeBranchTableB[var0 + 3];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean var1) {
        racer.visibleSlot = -1;
        if (racer.isActive) {
            int var2 = var1 ? 0 : 18;
            int var3 = -1;

            for (int var4 = var2; var4 < var2 + 17; var4++) {
                if (racer.segmentIndex == slotSegmentIndex[var4]) {
                    var3 = var4;
                    break;
                }
            }

            if (var3 >= 0) {
                racer.visibleSlot = var3;
                if ((var3 < var2 + 17 - 1 || var3 == var2 + 17 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var3)) {
                    short var5 = slotEntityCount[var3];
                    RaceEntity[] var6 = slotEntities[var3];
                    int var7 = 0;
                    if (var5 < var6.length) {
                        while (var7 < var5 && var6[var7].segmentProgress >= racer.segmentProgress) {
                            var7++;
                        }

                        for (int var8 = var5; var8 > var7; var8--) {
                            var6[var8] = var6[var8 - 1];
                        }

                        var6[var7] = racer;
                        slotEntityCount[var3]++;
                    }
                }
            }
        }
    }

    private static void setScreenOffset(int var0, int var1) {
        if (isScreenOffsetApplied) {
            int var2 = var0 - viewOffsetX;
            int var3 = var1 - viewOffsetY;
            int var4 = var2;
            GameEngine.graphics.translate(var4, var3);
            viewOffsetX = var0;
            viewOffsetY = var1;
        } else {
            int var5 = var0 - viewOffsetX;
            int var6 = var1 - viewOffsetY;
            int var7 = var5;
            GameEngine.graphics.translate(var7, var6);
            viewOffsetX = var0;
            viewOffsetY = var1;
        }
    }

    private static void setClipInView(int var0, int var1, int var2, int var3) {
        int var4 = var0 - viewOffsetX;
        int var5 = var1 - viewOffsetY;
        int var6 = var3;
        int var7 = var2;
        int var8 = var5;
        int var9 = var4;
        GameEngine.setClip(GameEngine.graphics, var9, var8, var7, var6);
    }

    private static void intersectClipInView(int var0, int var1, int var2, int var3) {
        int var4 = var0 - viewOffsetX;
        int var5 = var1 - viewOffsetY;
        int var6 = var3;
        int var7 = var2;
        int var8 = var5;
        int var9 = var4;
        GameEngine.clipRect(GameEngine.graphics, var9, var8, var7, var6);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.getClipX(GameEngine.graphics)) + GameEngine.getClipWidth(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.getClipY(GameEngine.graphics)) + GameEngine.getClipHeight(GameEngine.graphics);
        if (var0 < var5 && var0 + var2 >= var4 && var1 < var7 && var1 + var3 >= var6) {
            if (var0 < var4) {
                int var8 = var4 - var0;
                var0 += var8;
                var2 -= var8;
            }

            if (var0 + var2 >= var5) {
                int var9 = var0 + var2 - var5;
                var2 -= var9;
            }

            if (var1 < var6) {
                int var10 = var6 - var1;
                var1 += var10;
                var3 -= var10;
            }

            if (var1 + var3 >= var7) {
                int var11 = var1 + var3 - var7;
                var3 -= var11;
            }

            int var12 = var3;
            int var13 = var2;
            int var14 = var1;
            int var15 = var0;
            GameEngine.fillRect(GameEngine.graphics, var15, var14, var13, var12);
        }
    }

    private static void drawLineSegment(int var0, int var1, int var2, int var3) {
        GameEngine.drawLine(var0, var1, var2, var3);
    }

    private static int blendColors(int var0, int var1, int var2) {
        int var3 = 16711680;
        int var4 = -16777216;
        if (var2 <= 0) {
            return var1;
        }

        if (var2 >= 256) {
            return var0;
        }

        int var5 = 256 - var2;

        while (var3 > 0) {
            var4 |= (var0 & var3) * var2 + (var1 & var3) * var5 >> 8 & var3;
            var3 >>= 8;
        }

        return var4;
    }

    private static void drawSpeedLines() {
        if (weatherType != 2 && playerRacer.boostTimer > 0) {
            intersectClipInView(viewLeft + 1, viewTop + 1, viewWidth - 2, viewHeight - 2);

            for (int var0 = 0; var0 < 10; var0++) {
                boolean var1;
                if (!(var1 = var0 % 2 == 1) || playerRacer.driftDirection != 0) {
                    int var2 = GameEngine.cos(speedLines[var0][0] - GameEngine.ANGLE_90) << 4;
                    int var3 = GameEngine.cos(speedLines[var0][0]) << 4;
                    int var4 = (60 + speedLines[var0][1]) / 10;
                    if (speedLines[var0][0] >= 624 && speedLines[var0][0] <= 1416) {
                        int var5 = playerRacer.driftDirection != 0 && var1 ? 16740864 : 13683912;
                        GameEngine.graphics.setColor(var5);
                    } else {
                        int var6 = playerRacer.driftDirection != 0 && var1 ? 16733184 : 16777215;
                        GameEngine.graphics.setColor(var6);
                    }

                    GameEngine.drawLine(
                        120 + GameEngine.fixedToInt(var2 * 20),
                        170 + GameEngine.fixedToInt(var3 * 20),
                        120 - speedLineInnerOffset + GameEngine.fixedToInt(var2 * var4),
                        170 + GameEngine.fixedToInt(var3 * var4)
                    );
                }
            }

            setClipInView(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            speedLines[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            speedLines[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    private static void drawRoadsideObjects(boolean var0) {
        updateWeather();
        hasItemBoxInView = false;
        speedLineInnerOffset = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var1 = 14; var1 >= 0; var1--) {
            for (byte var2 = 0; var2 <= (var0 ? 18 : 0); var2 = (byte)(var2 + 18)) {
                int var3 = var1 + var2;
                int var4 = slotSegmentIndex[var3];
                setClipInView(0, 0, DeviceConfig.screenWidth, maybeSlotStripBottomY[var3]);
                int var5;
                if ((var2 == 0 || slotSegmentIndex[var3] != slotSegmentIndex[var3 - var2]) && Math.abs(var5 = slotHeading[var3]) < MAX_VISIBLE_HEADING) {
                    for (int var6 = 0; var6 < objectSlotsPerSegment; var6++) {
                        short var7;
                        if ((var7 = segmentObjects[var4 * objectSlotsPerSegment + var6]) != 0
                            && var3 <= var2 + 17
                            && (var7 & '\uf000') == 4096
                            && (var7 & 768) != 0) {
                            drawSceneryObjectIfVisible(var7, var3, 0);
                        }
                    }
                }
            }
        }

        drawRoadsideBackdropBands(true);
        if (hasSecondRoad) {
            drawRoadsideBackdropBands(false);
        }

        for (int var8 = 14; var8 >= 0; var8--) {
            for (byte var9 = 0; var9 <= (var0 ? 18 : 0); var9 = (byte)(var9 + 18)) {
                int var10 = var8 + var9;
                int var11;
                if ((var9 == 0 || slotSegmentIndex[var10] != slotSegmentIndex[var10 - var9]) && Math.abs(var11 = slotHeading[var10]) < MAX_VISIBLE_HEADING) {
                    setClipInView(0, 0, DeviceConfig.screenWidth, maybeSlotStripBottomY[var10]);
                    int var12 = slotSegmentIndex[var10];
                    int var13 = slotCameraDepth[var10];
                    if (var12 == 0 && var13 > 200) {
                        int var14 = 16777215;
                        drawStartLineRow(3, var10, var14);
                        drawStartLineRow(2, var10, var14);
                        drawStartLineRow(1, var10, var14);
                        drawStartLineRow(0, var10, var14);
                    }

                    for (int var15 = 0; var15 < objectSlotsPerSegment; var15++) {
                        short var16;
                        if ((var16 = segmentObjects[var12 * objectSlotsPerSegment + var15]) != 0 && var10 <= var9 + 17) {
                            if ((var16 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var10, -2560 + ((var16 & 15) << 9));
                            } else if ((var16 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var10, -1536 + ((var16 & 15) << 9));
                            } else if ((var16 & '\uf000') != 16384 && (var16 & '\uf000') != 40960) {
                                if ((var16 & '\uf000') == 4096) {
                                    boolean var17 = (var16 & 255) == movingHazardObjectType;
                                    boolean var18 = (var16 & 2048) != 0;
                                    if ((var16 & 255) > 3 && !var17) {
                                        if ((var16 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var16, var10, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var17 && var17 && segmentHazardHit[var12] != 1) {
                                        if (var18) {
                                            if (movingHazardLateralB > roadHalfWidth - laneWidth || movingHazardLateralB < -roadHalfWidth + laneWidth) {
                                                movingHazardSpeedB = -movingHazardSpeedB;
                                                movingHazardLateralB = movingHazardSpeedB > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var10, movingHazardLateralB, 0, 0);
                                            int var20 = movingHazardSpeedB > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.draw(ints[0], ints[1], Math.min(ints[2], 4096), var20);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralB = movingHazardLateralB + movingHazardSpeedB;
                                            }
                                        } else {
                                            if (movingHazardLateralA > roadHalfWidth - laneWidth || movingHazardLateralA < -roadHalfWidth + laneWidth) {
                                                movingHazardSpeedA = -movingHazardSpeedA;
                                                movingHazardLateralA = movingHazardSpeedA > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var10, movingHazardLateralA, 0, 0);
                                            int var22 = movingHazardSpeedA > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.draw(ints2[0], ints2[1], Math.min(ints2[2], 4096), var22);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralA = movingHazardLateralA + movingHazardSpeedA;
                                            }
                                        }
                                    }
                                } else if ((var16 & '\uf000') == 8192) {
                                    drawEventObject(var16, var10);
                                }
                            } else if (selectedEventCategory != 6) {
                                int var23 = laneWidth >> 1;
                                int var24 = var16 & 15;
                                drawBoostPad(var23 + var24 * laneWidth - roadHalfWidth, var10, (var16 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var25 = 0; var25 < dynamicRoadObjects.length; var25 = (byte)(var25 + 4)) {
                            int var26 = dynamicRoadObjects[var25] & 65535;
                            int var27 = dynamicRoadObjects[var25] >> 24 & 0xFF;
                            int var28 = dynamicRoadObjects[var25] >> 16 & 0xFF;
                            int[] ints3;
                            if (var26 == var12
                                && (
                                        ints3 = RaceEffects.projectToScreen(
                                            var10, dynamicRoadObjects[var25 + 1], dynamicRoadObjects[var25 + 2], dynamicRoadObjects[var25 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var27) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.queueEffectDraw(var28, ints3[0], ints3[1], Math.min(ints3[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var27);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var30 = 0; var30 <= (var0 ? 18 : 0); var30 = (byte)(var30 + 18)) {
                int var31 = var8 + var30;
                setClipInView(0, 0, DeviceConfig.screenWidth, maybeSlotStripBottomY[var31]);
                int var32;
                if ((var30 == 0 || slotSegmentIndex[var31] != slotSegmentIndex[var31 - var30])
                    && Math.abs(var32 = slotHeading[var31]) < MAX_VISIBLE_HEADING
                    && var31 <= var30 + 17) {
                    RaceEntity[] var33 = slotEntities[var31];
                    short var34 = slotEntityCount[var31];

                    for (int var35 = 0; var35 < var34; var35++) {
                        var33[var35].draw();
                    }
                }
            }
        }

        setClipInView(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void drawItemBoxObject(int var0, int var1) {
        int var2 = (var1 & 983040) >> 16;
        int var3 = -1536 + (var2 << 9);
        int[] ints;
        if ((ints = RaceEffects.projectToScreen(var0, var3, 0, 0)) != null
            && RaceEffects.sharedAnimatorA != null
            && (itemBoxCollectedMask[slotSegmentIndex[var0]] & 1 << var2) == 0) {
            if (itemBoxLaneTargets[var2] != -99999) {
                itemBoxLaneTargets[var2] = var3;
            }

            hasItemBoxInView = true;
            RaceEffects.sharedAnimatorA.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
        }
    }

    private static void drawStartLineRow(int var0, int var1, int var2) {
        int var3 = laneDivisions >> 1;
        int var4 = segmentRoadFlags[var1] & 1;
        int var5 = segmentRoadFlags[var1] >> 1 & 1;
        int var6 = (roadHalfWidth << 1) / laneDivisions;
        int var7 = slotCameraX[var1] + (var3 - var4) * -var6;
        int var8 = slotCameraX[var1] + (var3 - var5) * var6;
        int var9;
        if ((var9 = GameEngine.fixedToInt(slotDirZ[var1] * 128 * var0) + slotCameraDepth[var1]) == 0) {
            var9 = 1;
        }

        int maybeCameraPresetParam2 = maybeCameraPresetParam;
        int var11 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var9;
        int var12 = screenCenterX + GameEngine.fixedToInt(var7 * var11);
        int var13 = screenCenterX + GameEngine.fixedToInt(var8 * var11);
        var9 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * var11);
        int var14;
        if ((var14 = GameEngine.fixedToInt(slotDirZ[var1] * 128 * (var0 + 1)) + slotCameraDepth[var1]) == 0) {
            var14 = 1;
        }

        int maybeCameraPresetParam3 = maybeCameraPresetParam;
        int var16 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var14;
        int var17 = screenCenterX + GameEngine.fixedToInt(var7 * var16);
        int var18 = screenCenterX + GameEngine.fixedToInt(var8 * var16);
        var14 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * var16);
        int var19 = var2;
        GameEngine.graphics.setColor(var19);
        fillTriangleClipped(var12, var9, var17, var14, var18, var14);
        fillTriangleClipped(var12, var9, var18, var14, var13, var9);
        int var20 = 16711680;
        GameEngine.graphics.setColor(var20);

        for (; var7 <= slotCameraX[var1]; var7 += var6 >> 1) {
            var8 -= var6 >> 1;
            int var21 = (var0 & 1) == 0 ? 0 : var6 >> 1;
            if ((slotCameraX[var1] - var7) % var6 == var21) {
                var12 = screenCenterX + GameEngine.fixedToInt(var7 * var11);
                var13 = screenCenterX + GameEngine.fixedToInt((var7 + (var6 >> 1)) * var11);
                var17 = screenCenterX + GameEngine.fixedToInt(var7 * var16);
                var18 = screenCenterX + GameEngine.fixedToInt((var7 + (var6 >> 1)) * var16);
                fillTriangleClipped(var12, var9, var17, var14, var18, var14);
                fillTriangleClipped(var12, var9, var18, var14, var13, var9);
                var12 = screenCenterX + GameEngine.fixedToInt(var8 * var11);
                var13 = screenCenterX + GameEngine.fixedToInt((var8 - (var6 >> 1)) * var11);
                var17 = screenCenterX + GameEngine.fixedToInt(var8 * var16);
                var18 = screenCenterX + GameEngine.fixedToInt((var8 - (var6 >> 1)) * var16);
                fillTriangleClipped(var12, var9, var17, var14, var18, var14);
                fillTriangleClipped(var12, var9, var18, var14, var13, var9);
            }
        }
    }

    private static void loadDriverStats() {
        if (driverStats == null) {
            int var0;
            driverStats = new int[var0 = getDriverCount()][24];
            driverGears = new int[var0][2][];

            try {
                GameEngine.openPack("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.openPackEntry(var1);
                    driverStats[var1][1] = GameEngine.readByte() & 0xFF;
                    driverStats[var1][2] = GameEngine.readByte() & 0xFF;
                    driverStats[var1][3] = GameEngine.readByte() & 0xFF;
                    driverStats[var1][4] = GameEngine.readByte() & 0xFF;
                    driverStats[var1][5] = GameEngine.readShortLE();
                    driverStats[var1][6] = GameEngine.readShortLE();
                    driverStats[var1][0] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    int var2 = GameEngine.readByte() & 0xFF;
                    driverGears[var1][0] = new int[var2 + 1];
                    driverGears[var1][0][0] = 0;

                    for (int var3 = 0; var3 < var2; var3++) {
                        driverGears[var1][0][var3 + 1] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    }

                    var2 = GameEngine.readByte() & 0xFF;
                    driverGears[var1][1] = new int[var2 + 1];
                    driverGears[var1][1][0] = 0;

                    for (int var4 = 0; var4 < var2; var4++) {
                        driverGears[var1][1][var4 + 1] = milliToFixed(GameEngine.readShortLE());
                    }

                    driverStats[var1][7] = GameEngine.readShortLE() << DeviceConfig.fixedPointShift;
                    driverStats[var1][8] = convertToFixedPoint(GameEngine.readShortLE(), 8);
                    driverStats[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    driverStats[var1][10] = GameEngine.readShortLE();
                    driverStats[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var5 = 0; var5 < 11; var5++) {
                        driverStats[var1][12 + var5] = GameEngine.readByte() & 0xFF;
                    }

                    driverStats[var1][23] = (GameEngine.readByte() & 0xFF) * 10;
                }

                GameEngine.closePackStream();
                return;
            } catch (Exception e) {
            }
        }
    }

    static final void applyDriverStats(int var0, RaceEntity racer) {
        if (driverStats == null) {
            loadDriverStats();
        }

        int var2 = driverGears[var0][0].length;
        racer.gearTopSpeeds = new int[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            racer.gearTopSpeeds[var3] = driverGears[var0][0][var3];
        }

        racer.maybeBoostSpeedLimit = racer.getTopSpeed() + racer.getTopSpeed() / 10;
        var2 = driverGears[var0][1].length;
        racer.gearAccelResistance = new int[var2];

        for (int var4 = 0; var4 < var2; var4++) {
            racer.gearAccelResistance[var4] = driverGears[var0][1][var4];
            if (racer.gearAccelResistance[var4] == 0) {
                racer.gearAccelResistance[var4] = 5000;
            }
        }

        racer.baseDeceleration = driverStats[var0][7];
        racer.baseSteeringRate = driverStats[var0][9];
        racer.mass = driverStats[var0][10];
        racer.driftMinSpeed = RacerTuning.DRIFT_MIN_SPEED;
        racer.hitboxWidths = new int[12];

        for (int var5 = 0; var5 < 12; var5++) {
            racer.hitboxWidths[var5] = driverStats[var0][12 + var5];
        }

        racer.placeAt(0, 0, 0, 0, 0);
    }

    private static int getDriverSpriteId(int var0) {
        return driverStats[getDriverField(var0, 0)][1];
    }

    private static int getDriverSecondarySpriteId(int var0) {
        return driverStats[getDriverField(var0, 0)][2];
    }

    private static int getDriverPortraitSpriteId(int var0) {
        return driverStats[getDriverField(var0, 0)][3];
    }

    private static int getDriverNameTextId(int var0) {
        return driverStats[getDriverField(var0, 0)][5];
    }

    private static int getCharacterTypeForSprite(int var0) {
        switch (var0) {
            case 38:
                return 0;
            case 39:
            case 41:
            case 43:
            case 45:
            case 47:
            default:
                return 0;
            case 40:
                return 1;
            case 42:
                return 5;
            case 44:
                return 2;
            case 46:
                return 4;
            case 48:
                return 3;
        }
    }

    static RaceEntity findRacerById(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void saveOrFreeRacers(boolean var0) {
        if (!var0) {
            for (int var1 = 0; var1 < racers.length; var1++) {
                racerGridOrder[var1] = racers[var1].racerId;
            }
        } else {
            if (racers != null) {
                for (int var2 = 0; var2 < racers.length; var2++) {
                    racers[var2] = null;
                }

                racers = null;
            }

            racerGridOrder = null;
            playerRacer = null;
        }
    }

    private static void allocateRacers() {
        int var0 = 0;
        var0 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][16];
        if (selectedEventCategory == 6) {
            var0 = 2;
        }

        racers = new RaceEntity[var0];

        for (int var1 = 0; var1 < var0 - 1; var1++) {
            racers[var1] = new RaceEntity();
        }
    }

    private static void createPlayerRacer() {
        playerRacer = new RaceEntity(0);
        playerRacer.statsIndex = getDriverField(selectedDriver, 0);
        applyDriverStats(playerRacer.statsIndex, playerRacer);
        playerSpriteId = getDriverSpriteId(selectedDriver);
        playerSecondarySpriteId = getDriverSecondarySpriteId(selectedDriver);
        playerRacer.spriteId = playerSpriteId;
        playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
        playerRacer.driverName = GameEngine.getString(getDriverNameTextId(selectedDriver));
        playerRacer.characterType = getCharacterTypeForSprite(playerSpriteId);
    }

    private static void createAiRacers() {
        if (usedOpponents != null) {
            usedOpponents = null;
        }

        usedOpponents = new int[10];

        for (int var0 = 0; var0 < usedOpponents.length; var0++) {
            usedOpponents[var0] = -1;
        }

        usedOpponents[0] = selectedDriver;
        usedOpponentCount = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = pickRandomOpponent(getDriverGroupOf(selectedDriver));
                racers[var1].statsIndex = var2;
            } while (racers[var1].statsIndex == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.getString(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void setupPlayerKartSprite() throws Exception {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].setCurrentPalette(0);
        menuSprites[playerSpriteId].copyPaletteWithAlpha(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].getAnimationFrameCount(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            AlphaSpriteFrameCache.prepareFrame(playerSpriteId, var0, 5);
        }

        AlphaSpriteFrameCache.prepareAnimation(playerSpriteId, 4, 5);

        for (int var1 = 43; var1 <= 48; var1++) {
            AlphaSpriteFrameCache.prepareFrame(playerSpriteId, var1, 5);
        }

        AlphaSpriteFrameCache.prepareFrame(playerSpriteId, 23, 5);
        AlphaSpriteFrameCache.prepareAnimation(playerSpriteId, 2, 5);
        AlphaSpriteFrameCache.prepareAnimation(playerSpriteId, 5, 5);
        RaceEntity.characterSprite = menuSprites[playerSpriteId];
        RaceEntity.screenEffectSprite = menuSprites[49];
        RaceEntity.spinAnimFrameCount = menuSprites[playerSpriteId].getAnimationFrameCount(2);
        RaceEntity.sparkSprite = menuSprites[54];
        RaceEntity.crashSpinAnim = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.crashSmokeAnim = new AlphaSpriteAnimator(50, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void setupAiKartSprites() throws Exception {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                boolean var2 = false;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].getAnimationFrameCount(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].copyPaletteWithAlpha(0, 1, 127);
                AlphaSpriteFrameCache.prepareFrame(var1, 5, 5);
                AlphaSpriteFrameCache.prepareFrame(var1, 2, 5);
            }
        }

        for (int i = 0; i < getDriverCount(); i++) {
            int var4;
            if ((var4 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var4);
            }
        }
    }

    private static void setupProjectileSprites() throws Exception {
        for (int var0 = 0; var0 < PROJECTILE_SPRITE_IDS.length; var0++) {
            int var1 = menuSprites[PROJECTILE_SPRITE_IDS[var0]].getFrameCount();

            for (int var2 = 0; var2 < var1; var2++) {
                AlphaSpriteFrameCache.prepareFrame(PROJECTILE_SPRITE_IDS[var0], var2, 5);
            }
        }

        for (int var3 = 0; var3 < PROJECTILE_SPRITE_IDS.length; var3++) {
            unloadMenuSprite(PROJECTILE_SPRITE_IDS[var3]);
        }
    }

    private static void releaseRaceSpritePalettes() {
        AlphaSpriteFrameCache.releaseCachedFrame(50, 0);
        AlphaSpriteFrameCache.releaseCachedFrame(50, 1);
        AlphaSpriteFrameCache.releaseCachedFrame(50, 2);
        AlphaSpriteFrameCache.releaseCachedFrame(50, 3);
        AlphaSpriteFrameCache.releaseCachedFrame(50, 4);
        AlphaSpriteFrameCache.releaseCachedFrame(50, 5);
        AlphaSpriteFrameCache.releaseCachedAnimation(50, 0);
        RaceEffects.releaseEffects();
        if (hazardAnimationId >= 0) {
            AlphaSpriteFrameCache.releaseCachedAnimation(24, hazardAnimationId);
        }

        AlphaSpriteFrameCache.releaseCachedAnimation(55, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 0);
        if (raceSpriteFlags != null) {
            for (int var0 = 0; var0 < 92; var0++) {
                if (raceSpriteFlags[var0 << 2]) {
                    raceSpriteFlags[var0 << 2] = false;
                    if (raceSpriteFlags[(var0 << 2) + 1]) {
                        raceSpriteFlags[(var0 << 2) + 1] = false;
                        AlphaSpriteFrameCache.releaseCachedAnimationInBank(var0, 0, true);
                    } else {
                        raceSpriteFlags[(var0 << 2) + 1] = false;
                        AlphaSpriteFrameCache.releaseCachedFrameInBank(var0, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var1 = 0; var1 < 10; var1++) {
                AlphaSpriteFrameCache.releaseCachedFrame(playerSpriteId, var1);
            }

            for (int var2 = 43; var2 <= 48; var2++) {
                AlphaSpriteFrameCache.releaseCachedFrame(playerSpriteId, var2);
            }

            AlphaSpriteFrameCache.releaseCachedFrame(playerSpriteId, 23);
            AlphaSpriteFrameCache.releaseCachedAnimation(playerSpriteId, 2);
            AlphaSpriteFrameCache.releaseCachedAnimation(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var3 = 0; var3 < racers.length - 1; var3++) {
                if (racers[var3] != null) {
                    int var4 = racers[var3].spriteId;
                    AlphaSpriteFrameCache.releaseCachedFrame(racers[var3].spriteId, 5);
                    AlphaSpriteFrameCache.releaseCachedFrame(var4, 2);
                    AlphaSpriteFrameCache.releaseCachedFrame(var4, 13);
                    AlphaSpriteFrameCache.releaseCachedFrame(var4, 16);
                }
            }
        }

        AlphaSpriteFrameCache.releaseCachedAnimation(24, 0);
        SpriteFrameCache.releaseAnimation(29, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(29, 3);
        AlphaSpriteFrameCache.releaseCachedAnimation(29, 1);
        AlphaSpriteFrameCache.releaseCachedAnimation(29, 2);
        SpriteFrameCache.releaseAnimation(26, 0);
        SpriteFrameCache.releaseAnimation(30, 7);
        SpriteFrameCache.releaseAnimation(30, 3);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 6);
        SpriteFrameCache.releaseFrame(30, 19);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 1);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 8);
        AlphaSpriteFrameCache.releaseCachedAnimation(30, 2);
        AlphaSpriteFrameCache.releaseCachedAnimation(55, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(31, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(31, 1);
        AlphaSpriteFrameCache.releaseCachedAnimation(27, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(32, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(53, 0);
        AlphaSpriteFrameCache.releaseCachedAnimation(53, 1);
        AlphaSpriteFrameCache.releaseCachedAnimation(53, 2);
        AlphaSpriteFrameCache.releaseCachedFrame(28, 0);
        AlphaSpriteFrameCache.releaseCachedFrame(28, 1);
        AlphaSpriteFrameCache.releaseCachedFrame(28, 2);
        SpriteFrameCache.releaseFrame(25, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void requireRaceSprites() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(52);
        requireMenuSprite(49);
        requireMenuSprite(54);
        requireMenuSprite(55);
        requireMenuSprite(30);
        requireMenuSprite(31);
        requireMenuSprite(32);
        requireMenuSprite(61);
        requireMenuSprite(13);
        requireMenuSprite(14);
        requireMenuSprite(11);
        if (selectedEventCategory == 6) {
            requireMenuSprite(12);
        }

        requireMenuSprite(29);
        requireMenuSprite(25);
        if (menuSprites[24] == null) {
            requireMenuSprite(24);
        }

        requireMenuSprite(26);
        requireMenuSprite(27);
        requireMenuSprite(53);
        requireMenuSprite(28);

        for (int var0 = 0; var0 < PROJECTILE_SPRITE_IDS.length; var0++) {
            requireMenuSprite(PROJECTILE_SPRITE_IDS[var0]);
        }

        if (getRaceEventType(currentRaceIndex) == 4) {
            requireMenuSprite(36);
        }

        for (int i = 0; i < getDriverCount(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSprite(51);
        requireMenuSpriteWith(50, 1, false, false);
        if (weatherType == 2) {
            requireMenuSprite(56);
            requireMenuSprite(57);
        }

        requireMenuSprite(58);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.releaseTables();
            }

            var0.sprite = null;
        }
    }

    private static void unloadRaceSprites() {
        hudSprite61 = null;
        RaceEntity.screenEffectSprite = null;
        RaceEntity.characterSprite = null;
        RaceEntity.slipstreamEffect = null;
        RaceEntity.sparkSprite = null;
        RaceEntity.crashSpinAnim = null;
        RaceEntity.crashSmokeAnim = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(52);
        unloadMenuSprite(49);
        unloadMenuSprite(54);
        unloadMenuSprite(53);
        unloadMenuSprite(55);
        unloadMenuSprite(30);
        unloadMenuSprite(31);
        unloadMenuSprite(32);
        unloadMenuSprite(13);
        unloadMenuSprite(61);
        AlphaSpriteFrameCache.releaseCachedFrame(61, 22);
        unloadMenuSprite(11);
        unloadMenuSprite(12);
        unloadMenuSprite(14);
        unloadMenuSprite(25);
        unloadMenuSprite(29);
        unloadMenuSprite(24);
        unloadMenuSprite(26);
        unloadMenuSprite(27);
        unloadMenuSprite(28);

        for (int var0 = 0; var0 < PROJECTILE_SPRITE_IDS.length; var0++) {
            unloadMenuSprite(PROJECTILE_SPRITE_IDS[var0]);
        }

        unloadMenuSprite(51);
        unloadMenuSprite(50);
        unloadMenuSprite(56);
        unloadMenuSprite(57);
        unloadMenuSprite(58);
        releaseResultPicture(resultPictureAnimator);
        releaseResultPicture(RaceEntity.unusedVolumeController);
    }

    private static void prepareRaceSpriteStep(int var0) {
        switch (var0) {
            case 19:
                AlphaSpriteFrameCache.prepareFrameDefault(61, 22);
                AnimatedSprite sprite;
                (sprite = menuSprites[61]).prepareFrame(0, 0, -1);
                AnimatedSprite sprite2;
                (sprite2 = menuSprites[61]).prepareFrame(0, 1, -1);
                AnimatedSprite sprite3;
                (sprite3 = menuSprites[61]).prepareFrame(0, 2, -1);
                AnimatedSprite sprite4;
                (sprite4 = menuSprites[61]).prepareFrame(0, 3, -1);
                AnimatedSprite sprite5;
                (sprite5 = menuSprites[61]).prepareFrame(0, 4, -1);
                AnimatedSprite sprite6;
                (sprite6 = menuSprites[61]).prepareFrame(0, 5, -1);
                return;
            case 20:
                prepareMenuSprite(13);
                menuSprites[11].buildModuleImages(0, 0, -1, -1);
                menuSprites[11].releasePixelData();
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(12);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(49);
                return;
            case 22:
                menuSprites[50].copyAlphaFromPalette(0, 1);
                menuSprites[50].buildModuleImages(0, 0, -1, -1);
                menuSprites[50].releasePixelData();
                menuSprites[51].copyAlphaFromPalette(0, 1);
                menuSprites[51].buildModuleImages(0, 0, -1, -1);
                menuSprites[51].releasePixelData();
                menuSprites[31].setPaletteAlpha(0, 187);
                return;
            case 23:
                if (weatherType == 2) {
                    menuSprites[56].copyAlphaFromPalette(0, 1);
                    menuSprites[57].copyAlphaFromPalette(0, 1);
                    prepareMenuSprite(56);
                    prepareMenuSprite(57);
                }

                menuSprites[58].copyAlphaFromPalette(0, 1);
                prepareMenuSprite(58);
                return;
            case 24:
                int var7 = 0;
                var7 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[52].setPaletteAlpha(0, var7);
                prepareMenuSprite(52);
                return;
            case 25:
                AnimatedSprite sprite7;
                (sprite7 = menuSprites[25]).prepareFrame(0, 18, -1);

                for (int var9 = 0; var9 <= 17; var9++) {
                    AnimatedSprite sprite8 = menuSprites[25];
                    int var11 = var9;
                    sprite8.prepareFrame(0, var11, -1);
                }
            case 26:
        }
    }

    private static void freeSlotArrays() {
        slotSegmentIndex = null;
        slotCameraX = null;
        slotCameraDepth = null;
        maybeSlotCameraY = null;
        slotHeading = null;
        slotDirX = null;
        slotDirZ = null;
        slotDirY = null;
        slotPerspectiveScale = null;
        maybeSlotStripBottomY = null;
        slotViewLeft = null;
        slotViewWidth = null;
        slotEntityCount = null;
        slotEntities = (RaceEntity[][])null;
        slotScreenX = null;
        slotScreenY = null;
        slotScreenWidth = null;
        slotSpriteScale = null;
        slotLeftEdge = null;
        slotRightEdge = null;
        spriteBoundsScratch = null;
        miniMapPoints = null;
    }

    private static void allocateSlotArrays() {
        slotSegmentIndex = new int[36];
        slotCameraX = new int[36];
        slotCameraDepth = new int[36];
        maybeSlotCameraY = new int[36];
        slotHeading = new int[36];
        slotDirX = new int[36];
        slotDirZ = new int[36];
        slotDirY = new int[36];
        slotPerspectiveScale = new int[36];
        maybeSlotStripBottomY = new int[36];
        slotViewLeft = new int[36];
        slotViewWidth = new int[36];
        slotEntityCount = new short[36];
        slotEntities = new RaceEntity[36][10];
        slotScreenX = new int[36];
        slotScreenY = new int[36];
        slotScreenWidth = new int[36];
        slotSpriteScale = new int[36];
        slotLeftEdge = new int[36];
        slotRightEdge = new int[36];
        spriteBoundsScratch = new int[4];
    }

    private static void initAtanTable() {
        GameEngine.atan2(100, 0);
    }

    private static void loadRaceStep(boolean var0) throws Exception {
        switch (loadStep) {
            case 0:
                if (var0) {
                    unloadRace(false);
                } else {
                    unloadMenuResources();
                }

                loadMiniMap();
                scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
                return;
            case 1:
                return;
            case 2:
                return;
            case 3:
                return;
            case 4:
                return;
            case 5:
                if (!var0) {
                    allocateSlotArrays();
                    return;
                }
                break;
            case 6:
                loadTrackData(getRaceTrackIndex(currentRaceIndex));
                engineClassPercent = 70 + 15 * menuSelections[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.openPack("/9");
                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSprite(3, 1, 255, false, false);
                }

                if (horizonSpriteId >= 0) {
                    loadMenuSprite(horizonSpriteId, false);
                }

                if (skyLayerSpriteId >= 0) {
                    loadMenuSprite(skyLayerSpriteId, false);
                }

                if (foregroundLayerSpriteId >= 0) {
                    loadMenuSprite(foregroundLayerSpriteId, false);
                }

                GameEngine.closePackStream();
                skyColor = trackColors[5];
                fogColorGround = trackColors[7];
                fogColorObjects = trackColors[9];
                if (horizonSpriteId >= 0) {
                    menuSprites[horizonSpriteId].setCurrentPalette(0);
                    menuSprites[horizonSpriteId].buildModuleImages(0, 0, -1, -1);
                    menuSprites[horizonSpriteId].releasePixelData();
                    skyLayerWidth = menuSprites[horizonSpriteId].getFrameWidth(0);
                    menuSprites[horizonSpriteId].getFrameHeight(0);
                } else {
                    skyLayerWidth = DeviceConfig.screenWidth << 1;
                }

                int skyLayerWidth2 = skyLayerWidth;
                backgroundPixelsPerDegree = (skyLayerWidth << DeviceConfig.fixedPointShift) / 360;
                if (skyLayerSpriteId >= 0) {
                    menuSprites[skyLayerSpriteId].buildModuleImages(skyLayerStartAnimation, 0, -1, -1);
                    menuSprites[skyLayerSpriteId].releasePixelData();
                    horizonWidth = menuSprites[skyLayerSpriteId].getFrameWidth(0);
                    menuSprites[skyLayerSpriteId].getFrameHeight(0);
                    int horizonWidth2 = horizonWidth;
                    skyScrollFactor = horizonWidth << DeviceConfig.fixedPointShift;
                } else {
                    horizonWidth = DeviceConfig.screenWidth << 1;
                    int horizonWidth3 = horizonWidth;
                    skyScrollFactor = horizonWidth << DeviceConfig.fixedPointShift;
                }

                if (foregroundLayerSpriteId >= 0) {
                    menuSprites[foregroundLayerSpriteId].buildModuleImages(foregroundLayerAnimation, 0, -1, -1);
                    menuSprites[foregroundLayerSpriteId].releasePixelData();
                }

                roadsidePixels = new int[backgroundImageIds.length][];
                roadsideImages = new Image[backgroundImageIds.length];
                GameEngine.openPack("/10");
                loadSubIndex = 0;
                return;
            case 8:
                loadOverlayImage();
                loadBoostPadImages();
                return;
            case 9:
                roadsideImages[loadSubIndex] = loadImageFromPack(backgroundImageIds[loadSubIndex]);
                loadSubIndex++;
                if (loadSubIndex < backgroundImageIds.length) {
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 10:
                convertBackgroundToPixels(loadSubIndex++);
                if (loadSubIndex < backgroundImageIds.length) {
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 11:
                convertBoostPadImages();
                createHazeGradientImage(currentRaceIndex, 40, 20);
                GameEngine.closePackStream();
                return;
            case 12:
                GameEngine.unloadAllStrings();
                GameEngine.loadStringTable(textPackName, 2);
                GameEngine.closePackStream();
                if (!isCupMode || cupRaceIndex == 0) {
                    GameEngine.openPack("/3");
                    allocateRacers();
                    createPlayerRacer();
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.closePackStream();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                itemProjectiles = new RaceEntity[10];

                for (int var4 = 0; var4 < 10; var4++) {
                    itemProjectiles[var4] = new RaceEntity(2);
                    itemProjectiles[var4].gearTopSpeeds = new int[1];
                    itemProjectiles[var4].gearTopSpeeds[0] = 341333;
                }
                break;
            case 13:
                if (!isCupMode || cupRaceIndex == 0) {
                    createAiRacers();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.unloadAllStrings();
                GameEngine.loadStringTable(textPackName, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                requireRaceSprites();
                GameEngine.openPack("/9");
                return;
            case 17:
                while (loadSubIndex < 62 && !menuSpriteRequired[loadSubIndex]) {
                    loadSubIndex++;
                    loadProgress++;
                }

                if (loadSubIndex < 62) {
                    boolean var5 = false;
                    if (loadSubIndex == 29) {
                        var5 = true;
                    }

                    loadMenuSprite(loadSubIndex, var5);
                    menuSpriteRequired[loadSubIndex] = false;
                    loadSubIndex++;
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                GameEngine.closePackStream();
                return;
            case 18:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                prepareRaceSpriteStep(loadStep);
                return;
            case 27:
                hudSprite61 = menuSprites[61];
                return;
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                RaceEffects.preloadStageSprites(loadStep);
                return;
            case 34:
                initTrackHazard(getRaceTrackIndex(currentRaceIndex));
                RaceEntity.slipstreamEffect = new AlphaSpriteAnimator(false);
                return;
            case 35:
                AlphaSpriteFrameCache.prepareAnimation(24, 0, 5);
                unloadMenuSprite(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                SpriteFrameCache.prepareAnimation(29, 0, 5);
                AlphaSpriteFrameCache.prepareAnimation(29, 3, 5);
                AlphaSpriteFrameCache.prepareAnimation(29, 1, 5);
                AlphaSpriteFrameCache.prepareAnimation(29, 2, 5);
                SpriteFrameCache.prepareAnimation(26, 0, 5);
                unloadMenuSprite(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                SpriteFrameCache.prepareAnimation(30, 7, 5);
                SpriteFrameCache.prepareAnimation(30, 3, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 6, 5);
                SpriteFrameCache.prepareFrame(30, 19, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 0, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 1, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 8, 5);
                AlphaSpriteFrameCache.prepareAnimation(30, 2, 5);
                unloadMenuSprite(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                AlphaSpriteFrameCache.prepareAnimation(55, 0, 5);
                unloadMenuSprite(55);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                AlphaSpriteFrameCache.prepareAnimation(31, 0, 5);
                AlphaSpriteFrameCache.prepareAnimation(31, 1, 5);
                unloadMenuSprite(31);
                AlphaSpriteFrameCache.prepareAnimation(27, 0, 5);
                unloadMenuSprite(27);
                AlphaSpriteFrameCache.prepareAnimation(32, 0, 5);
                unloadMenuSprite(32);
                AlphaSpriteFrameCache.prepareAnimation(53, 0, 5);
                AlphaSpriteFrameCache.prepareAnimation(53, 1, 5);
                AlphaSpriteFrameCache.prepareAnimation(53, 2, 5);
                unloadMenuSprite(53);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 36:
                AlphaSpriteFrameCache.prepareFrameDefault(28, 0);
                AlphaSpriteFrameCache.prepareFrameDefault(28, 1);
                AlphaSpriteFrameCache.prepareFrameDefault(28, 2);
                unloadMenuSprite(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var6 = 0; var6 < racers.length; var6++) {
                    racers[var6].maybeStunEffect = new AlphaSpriteAnimator(false);
                    racers[var6].ringLossEffect = new AlphaSpriteAnimator(false);
                    racers[var6].maybeAuxEffect = new AlphaSpriteAnimator(false);
                    racers[var6].incomingAttackEffect = new AlphaSpriteAnimator(false);
                    racers[var6].itemEffect = new AlphaSpriteAnimator(false);
                    racers[var6].lockOnMarker = new SpriteAnimator(false);
                    racers[var6].itemUsedEffect = new AlphaSpriteAnimator(false);
                }

                SpriteFrameCache.prepareFrame(25, 21, 5);
                return;
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            default:
                break;
            case 43:
                AlphaSpriteFrameCache.prepareFrame(50, 0, 5);
                AlphaSpriteFrameCache.prepareFrame(50, 1, 5);
                AlphaSpriteFrameCache.prepareFrame(50, 2, 5);
                AlphaSpriteFrameCache.prepareFrame(50, 3, 5);
                AlphaSpriteFrameCache.prepareFrame(50, 4, 5);
                AlphaSpriteFrameCache.prepareFrame(50, 5, 5);
                AlphaSpriteFrameCache.prepareAnimationDefault(50, 0);
                unloadMenuSprite(50);
                return;
            case 44:
                setupAiKartSprites();
                return;
            case 45:
                setupProjectileSprites();
                return;
            case 46:
                setupPlayerKartSprite();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 47:
                loadSubIndex = 0;
                GameEngine.openPack("/12");
                return;
            case 48:
                loadRaceSpriteStep();
                return;
            case 49:
                prepareRaceSprites();
                return;
            case 50:
                for (int var7 = 0; var7 < 92; var7++) {
                    unloadRaceSprite(var7);
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 51:
                selectRaceMusic();
                return;
            case 52:
                return;
            case 53:
                return;
            case 54:
                initAtanTable();
                weatherTimer = 0;
                if (weatherType == 2) {
                    initWeatherType2();
                    return;
                }
                break;
            case 55:
                isRaceLoaded = false;
        }
    }

    private static void unloadRace(boolean var0) throws Exception {
        if (var0) {
            freeSlotArrays();
            unloadRaceSprites();
            releaseRaceSpritePalettes();
        }

        saveOrFreeRacers(var0);
        if (horizonSpriteId >= 0) {
            unloadMenuSprite(horizonSpriteId);
        }

        if (skyLayerSpriteId >= 0) {
            unloadMenuSprite(skyLayerSpriteId);
        }

        if (foregroundLayerSpriteId >= 0) {
            unloadMenuSprite(foregroundLayerSpriteId);
        }

        overlayPixels = null;
        unloadTrackData();
        roadsidePixels = (int[][])null;
        roadsideImages = null;
        boostPadPixels = (int[][])null;
        boostPadImages = null;
        hazeGradientImage = null;
        if (unusedImageGroups != null) {
            for (int var1 = 0; var1 < unusedImageGroups.length; var1++) {
                unusedImageGroups[var1] = null;
            }

            unusedImageGroups = (Image[][])null;
        }

        miniMapPoints = null;
        miniMapPointCount = 0;
        if (itemProjectiles != null) {
            for (int var2 = 0; var2 < itemProjectiles.length; var2++) {
                itemProjectiles[var2] = null;
            }

            itemProjectiles = null;
        }

        unloadIntroCameraPaths();
        resetScreenShake();
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void resetRaceState() {
        isRaceFinished = false;
        initEventType();
        if (racerGridOrder == null) {
            racerGridOrder = new int[racers.length];

            for (int var0 = 0; var0 < racers.length; var0++) {
                racerGridOrder[var0] = racers[var0].racerId;
            }
        } else {
            for (int var1 = 0; var1 < racers.length; var1++) {
                if (racers[var1].racerId != racerGridOrder[var1]) {
                    for (int var2 = var1 + 1; var2 < racers.length; var2++) {
                        if (racers[var2].racerId == racerGridOrder[var1]) {
                            RaceEntity racer = racers[var1];
                            racers[var1] = racers[var2];
                            racers[var2] = racer;
                            break;
                        }
                    }
                }
            }
        }

        RaceEffects.resetEventTimer();
        RaceEntity.placeRacersOnStartGrid();
        initAiDifficulty();
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.skidMarkTimer = 0;
        RaceEntity.maybeDriftTimeBudget = 0;
        resetCameraMode();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        hasSecondRoad = false;
        isOnFirstBranch = false;
        forkSlot = -1;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        horizonScrollX = 0;
        horizonScrollXAnimated = 0;
        horizonAnimationOffset = 0;
        backgroundScrollX = 0;
        randomizeSpeedLines();
        RaceEntity.clearScreenEffect();
        RaceEntity.resetDustPuffs();
        resetScreenShake();
        raceFrameCount = 0;
        RaceEntity.timedOverlayRemaining = 0;
        if (eventCollectibles[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] != null) {
            for (int i = 0; i < eventCollectibleCount[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)]; i++) {
                eventCollectibles[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][i * 6 + 5] = 0;
            }
        }

        isSharpCurveAhead = false;
        enableWeather();
        resetSurfaceParticles();
    }

    private static void initEventType() {
        isStopAndGoPenaltyActive = false;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 2:
                ringLimit = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1];
                return;
            case 1:
            case 12:
                initTimeAttack();
                return;
            case 3:
                initDriftContest();
                return;
            case 4:
                initStopAndGo();
                return;
            case 5:
                initLastButNotLeast();
                return;
            case 6:
                return;
            case 7:
                maybeInitEvent7();
                return;
            case 8:
                maybeInitEvent8();
                return;
            case 9:
                maybeInitEvent9();
                return;
            case 10:
                maybeInitEvent10();
                return;
            case 11:
                maybeInitEvent11();
        }
    }

    private static Image loadImageFromPack(int var0) throws Exception {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.readPackEntry(var0), 0, bytes.length);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        return image;
    }

    static void getImageRgb(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, 0, var6, var4, var5, var6, var7);
        int var8;
        int var9;
        if ((var8 = (var9 = var3 - var6) * var7 + var2) != 0) {
            for (int var10 = var7 - 1; var10 >= 0; var10--) {
                var8 -= var9;
                int var11 = var10 * var6;

                for (int var12 = 0; var12 < var6; var12++) {
                    ints[var11 + var8 + var12] = ints[var11 + var12];
                    ints[var11 + var12] = 0;
                }
            }
        }
    }

    private static void selectRaceMusic() {
        switch (getRaceTrackSlot(currentRaceIndex)) {
            case 0:
                raceMusicId = 0;
                return;
            case 1:
                raceMusicId = 1;
                return;
            case 2:
            case 4:
                raceMusicId = 2;
                return;
            case 3:
            case 5:
                raceMusicId = 3;
        }
    }

    private static void loadMenuStep() throws Exception {
        switch (loadStep) {
            case 0:
                unloadRace(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                return;
            case 1:
                GameEngine.loadStringTable(textPackName, 2);
                loadGameTables();
                loadDriverStats();
                loadEventTables();

                for (int i = 0; i < getTrackCount(); i++) {
                    loadTrackOutline(getTrackSelectionSpriteId(i));
                }
                break;
            case 2:
                GameEngine.openPack("/10");
                smallImages[5] = loadImageFromPack(5);
                GameEngine.closePackStream();
                return;
            case 3:
                if (stateAfterLoading == 5) {
                    requireMenuSpriteWith(1, 1, true, true);
                }

                requireMenuSpriteWith(2, 1, false, false);
                if (menuSprites[24] == null) {
                    requireMenuSpriteWith(24, 1, false, false);
                }

                requireMenuSprite(9);
                requireMenuSprite(10);
                requireMenuSpriteWith(59, 1, true, true);
                requireMenuSpriteWith(8, 1, true, true);
                requireMenuSpriteWith(60, 1, true, true);
                requireMenuSpriteWith(13, 1, false, false);
                requireMenuSprite(29);
                requireMenuSprite(25);

                for (int i2 = 0; i2 < getDriverCount(); i2++) {
                    requireMenuSpriteWith(getDriverSpriteId(i2), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i2), 1, false, false);
                }

                loadSubIndex = 0;
                GameEngine.openPack("/9");
                return;
            case 4:
                while (loadSubIndex < 62 && !menuSpriteRequired[loadSubIndex]) {
                    loadSubIndex++;
                    loadProgress++;
                }

                if (loadSubIndex < 62) {
                    loadMenuSprite(loadSubIndex, false);
                    loadSubIndex++;
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 5:
                GameEngine.closePackStream();
                loadSubIndex = 0;
                return;
            case 6:
                while (loadSubIndex < 62 && !menuSpriteRequired[loadSubIndex]) {
                    loadSubIndex++;
                    loadProgress++;
                }

                if (loadSubIndex < 62) {
                    prepareRequiredSprite(loadSubIndex);
                    menuSpriteRequired[loadSubIndex] = false;
                    loadSubIndex++;
                    loadStep--;
                    return;
                }

                loadSubIndex = 0;
                return;
            case 7:
                int[] ints = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[9].getPalette(0));
                menuSprites[9].setPalette(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].applyPaletteEffectInto(4, (int[])menuSprites[10].getPalette(0), 1);

                for (int i3 = 0; i3 < getDriverCount(); i3++) {
                    int var4;
                    if ((var4 = getDriverPortraitSpriteId(i3)) >= 0) {
                        int[] ints2 = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[var4].getPalette(0));
                        menuSprites[var4].setPalette(1, ints2);
                        menuSprites[var4].paletteCount++;
                    }
                }
                break;
            case 8:
                for (int i4 = 0; i4 < getDriverCount(); i4++) {
                    int var7;
                    if ((var7 = getDriverSpriteId(i4)) >= 0) {
                        unloadMenuSprite(var7);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.openPack("/4");
                return;
            case 11:
                if (fonts[1] == null) {
                    fonts[1] = loadSprite(1, 15, 255, true, true);
                }

                if (fonts[0] == null) {
                    fonts[0] = loadSprite(0, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.readPackEntryAsArray(3);
                fonts[1].setCharMap(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                GameEngine.openPack("/8");
                return;
            case 15:
                for (int var9 = 0; var9 < 23; var9++) {
                    if (!soundLoaded[var9]) {
                        loadSoundEffect(var9);
                        soundLoaded[var9] = true;
                    }
                }

                loadSubIndex = 0;
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                GameEngine.closePackStream();
                prepareSound(0, 5);
                break;
            case 17:
                InGamePromotion.initialize(GloftSORA.instance, GameEngine.instance, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                maybeLayoutOffsetTable = new int[24];
                maybeLayoutOffsetTable[0] = 0;
                maybeLayoutOffsetTable[1] = 21;
                maybeLayoutOffsetTable[2] = 32;
                maybeLayoutOffsetTable[3] = 23;
                maybeLayoutOffsetTable[4] = 24;
                maybeLayoutOffsetTable[5] = 25;
                maybeLayoutOffsetTable[16] = 0;
                maybeLayoutOffsetTable[18] = 25;
                maybeLayoutOffsetTable[19] = 26;
                maybeLayoutOffsetTable[10] = 23;
                maybeLayoutOffsetTable[12] = 24;
                maybeLayoutOffsetTable[11] = 25;
                return;
        }
    }

    private static void unloadMenuResources() throws Exception {
        unloadTrackOutlines();
        unloadMenuSprite(1);
        unloadMenuSprite(2);
        unloadMenuSprite(10);
        unloadMenuSprite(59);

        for (int i = 0; i < getDriverCount(); i++) {
            int var1;
            if ((var1 = getDriverSpriteId(i)) >= 0) {
                unloadMenuSprite(var1);
            }

            int var2;
            if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != displayedVehicle) {
                unloadMenuSprite(var2);
            }
        }

        if (loadingBackgroundImage != null) {
            loadingBackgroundImage = null;
        }

        if (menuBackgroundImage != null) {
            menuBackgroundImage = null;
        }

        smallImages[5] = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void loadGameTables() {
        GameEngine.openPack("/6");
        GameEngine.openPackEntry(0);
        int var0;
        driverGroupRecords = new short[var0 = GameEngine.readByte() & 0xFF][];
        driverGroupValues = new short[var0 * 1];
        driverGroupSizes = new short[var0 + 1];
        driverGroupBytes = new byte[var0][][];

        for (int var1 = 0; var1 < var0; var1++) {
            for (int var2 = 0; var2 < 1; var2++) {
                driverGroupValues[var1 * 1 + var2] = (short)GameEngine.readShortLE();
            }
        }

        for (int var3 = 0; var3 < var0; var3++) {
            int var4 = GameEngine.readByte() & 0xFF;
            driverGroupRecords[var3] = new short[var4 * 10];
            driverGroupSizes[var3] = (short)var4;
            driverGroupBytes[var3] = new byte[var4][];

            for (int var5 = 0; var5 < driverGroupRecords[var3].length; var5++) {
                if (var5 % 10 == 9) {
                    driverGroupRecords[var3][var5] = (short)GameEngine.readShortLE();
                } else {
                    driverGroupRecords[var3][var5] = (short)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        for (int var6 = 0; var6 < var0; var6++) {
            driverGroupSizes[var0] = (short)(driverGroupSizes[var0] + driverGroupSizes[var6]);
        }

        for (int var7 = 0; var7 < var0; var7++) {
            for (int var8 = 0; var8 < driverGroupBytes[var7].length; var8++) {
                int var9 = GameEngine.readByte() & 0xFF;
                driverGroupBytes[var7][var8] = new byte[var9];

                for (int var10 = 0; var10 < var9; var10++) {
                    driverGroupBytes[var7][var8][var10] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        trackTable = new short[(GameEngine.readByte() & 0xFF) * 8];

        for (int var11 = 0; var11 < trackTable.length; var11++) {
            trackTable[var11] = (short)readSignedByte();
        }

        int var12;
        unusedSheetARows = new short[var12 = GameEngine.readByte() & 0xFF][];
        unusedSheetATextIds = new short[var12 * 1];

        for (int var13 = 0; var13 < var12; var13++) {
            for (int var14 = 0; var14 < 1; var14++) {
                unusedSheetATextIds[var13 * 1 + var14] = (short)GameEngine.readShortLE();
            }
        }

        for (int var15 = 0; var15 < var12; var15++) {
            int var16 = GameEngine.readByte() & 0xFF;
            unusedSheetARows[var15] = new short[var16 * 3];

            for (int var17 = 0; var17 < unusedSheetARows[var15].length; var17++) {
                unusedSheetARows[var15][var17] = (short)(GameEngine.readByte() & 0xFF);
            }
        }

        int var18;
        unusedSheetBGroupStart = new byte[var18 = GameEngine.readByte() & 0xFF][var12 + 1];
        unusedSheetBRowCount = new byte[var18];
        unusedSheetBHeader = new byte[var18 * 3];
        unusedSheetBGroupHeader = new byte[var18][var12 * 3];
        unusedSheetBRowValues = new byte[var18][];
        unusedSheetBRowGroup = new byte[var18][];
        unusedSheetBRowFlag = new byte[var18][];
        unusedSheetBRowRecords = new int[var18][][];
        unusedSheetBTextIds = new short[var18 * 1];
        unusedSheetBRowTextIds = new short[var18][];

        for (int var19 = 0; var19 < var18; var19++) {
            for (int var20 = 0; var20 < 1; var20++) {
                unusedSheetBTextIds[var19 * 1 + var20] = (short)GameEngine.readShortLE();
            }
        }

        for (int var21 = 0; var21 < var18; var21++) {
            for (int var22 = 0; var22 < var12 + 1; var22++) {
                unusedSheetBGroupStart[var21][var22] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var23 = 0; var23 < var18; var23++) {
            unusedSheetBRowCount[var23] = (byte)(GameEngine.readByte() & 0xFF);
        }

        for (int var24 = 0; var24 < var18; var24++) {
            unusedSheetBRowTextIds[var24] = new short[unusedSheetBRowCount[var24] * 1];

            for (int var25 = 0; var25 < unusedSheetBRowTextIds[var24].length; var25++) {
                unusedSheetBRowTextIds[var24][var25] = (short)GameEngine.readShortLE();
            }
        }

        for (int var26 = 0; var26 < unusedSheetBHeader.length; var26++) {
            if (var26 == 1) {
                unusedSheetBHeader[var26] = (byte)readSignedByte();
            } else {
                unusedSheetBHeader[var26] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var27 = 0; var27 < var18; var27++) {
            for (int var28 = 0; var28 < unusedSheetBGroupHeader[var27].length; var28++) {
                if (var27 == 1) {
                    unusedSheetBGroupHeader[var27][var28] = (byte)readSignedByte();
                } else {
                    unusedSheetBGroupHeader[var27][var28] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        for (int var29 = 0; var29 < var18; var29++) {
            unusedSheetBRowValues[var29] = new byte[unusedSheetBRowCount[var29] * 3];

            for (int var30 = 0; var30 < unusedSheetBRowValues[var29].length; var30++) {
                if (var29 == 1) {
                    unusedSheetBRowValues[var29][var30] = (byte)readSignedByte();
                } else {
                    unusedSheetBRowValues[var29][var30] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        for (int var31 = 0; var31 < var18; var31++) {
            unusedSheetBRowGroup[var31] = new byte[unusedSheetBRowCount[var31]];

            for (int var32 = 0; var32 < unusedSheetBRowGroup[var31].length; var32++) {
                unusedSheetBRowGroup[var31][var32] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var33 = 0; var33 < var18; var33++) {
            unusedSheetBRowFlag[var33] = new byte[unusedSheetBRowCount[var33]];

            for (int var34 = 0; var34 < unusedSheetBRowFlag[var33].length; var34++) {
                unusedSheetBRowFlag[var33][var34] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var35 = 0; var35 < var18; var35++) {
            unusedSheetBRowRecords[var35] = new int[unusedSheetBRowCount[var35]][];

            for (int var36 = 0; var36 < unusedSheetBRowRecords[var35].length; var36++) {
                int var37 = GameEngine.readByte() & 0xFF;
                unusedSheetBRowRecords[var35][var36] = new int[var37 * 13];

                for (int var38 = 0; var38 < unusedSheetBRowRecords[var35][var36].length; var38++) {
                    if (var38 % 13 == 11 || var38 % 13 == 12) {
                        unusedSheetBRowRecords[var35][var36][var38] = GameEngine.readIntLE();
                    } else if (var38 % 13 == 9) {
                        unusedSheetBRowRecords[var35][var36][var38] = GameEngine.readShortLE();
                    } else {
                        unusedSheetBRowRecords[var35][var36][var38] = readSignedByte();
                    }
                }
            }
        }

        int var39;
        unusedSheetCRows = new short[var39 = GameEngine.readByte() & 0xFF][];
        unusedSheetCTextIds = new short[var39 * 1];

        for (int var40 = 0; var40 < var39; var40++) {
            for (int var41 = 0; var41 < 1; var41++) {
                unusedSheetCTextIds[var40 * 1 + var41] = (short)GameEngine.readShortLE();
            }
        }

        for (int var42 = 0; var42 < var39; var42++) {
            int var43 = GameEngine.readByte() & 0xFF;
            unusedSheetCRows[var42] = new short[var43 * 5];

            for (int var44 = 0; var44 < unusedSheetCRows[var42].length; var44++) {
                unusedSheetCRows[var42][var44] = (short)(GameEngine.readByte() & 0xFF);
            }
        }

        GameEngine.closePackStream();
    }

    private static int getDriverCount() {
        return driverGroupSizes[driverGroupSizes.length - 1];
    }

    private static int getDriverGroupOf(int var0) {
        for (int var1 = 0; var1 < driverGroupRecords.length; var1++) {
            short var2 = driverGroupSizes[var1];
            if (var0 < var2) {
                return var1;
            }

            var0 -= var2;
        }

        return -1;
    }

    private static int pickRandomOpponent(int var0) {
        short var1 = driverGroupSizes[var0];
        int var2 = 0;

        for (int var3 = 0; var3 < var0; var3++) {
            var2 += driverGroupSizes[var3];
        }

        int var4 = 0;
        int[] ints = new int[var1];
        if (getTrackOpponentGroup(getRaceTrackSlot(currentRaceIndex)) != -1) {
            for (int var6 = 0; var6 < var1; var6++) {
                if (getDriverField(var6 + var2, 8) == getTrackOpponentGroup(getRaceTrackSlot(currentRaceIndex))) {
                    ints[var4++] = var6;
                }
            }
        } else {
            while (var4 < var1) {
                ints[var4] = var4++;
            }
        }

        int var7 = ints[GameEngine.randomRange(0, 6)];
        boolean var8 = false;

        for (int var9 = 0; var9 < usedOpponents.length; var9++) {
            if (usedOpponents[var9] == var7) {
                var8 = true;
                break;
            }
        }

        if (!var8) {
            usedOpponents[usedOpponentCount] = var7;
            usedOpponentCount++;
            return var7;
        } else {
            return -1;
        }
    }

    private static int getDriverField(int var0, int var1) {
        for (int var2 = 0; var2 < driverGroupRecords.length; var2++) {
            short var3 = driverGroupSizes[var2];
            if (var0 < var3) {
                return driverGroupRecords[var2][var0 * 10 + var1];
            }

            var0 -= var3;
        }

        return -1;
    }

    private static int getTrackCount() {
        return trackTable.length / 8;
    }

    private static int getTrackSelectionSpriteId(int var0) {
        return trackTable[var0 * 8 + 0];
    }

    private static int getTrackEventEntry(int var0) {
        return trackTable[var0 * 8 + 1];
    }

    private static int getTrackThumbFrame(int var0) {
        return trackTable[var0 * 8 + 2];
    }

    private static int getTrackSecondaryFrame(int var0) {
        return trackTable[var0 * 8 + 3];
    }

    private static int getTrackOpponentGroup(int var0) {
        return trackTable[var0 * 8 + 7];
    }

    private static int maybeGetClassOrCupFlagCount() {
        return unusedSheetARows.length;
    }

    private static int readRgbColor() throws Exception {
        return 0xFF000000 | (GameEngine.readByte() & 0xFF) << 16 | (GameEngine.readByte() & 0xFF & 0xFF) << 8 | GameEngine.readByte() & 0xFF & 0xFF;
    }

    private static int readSignedByte() {
        int var0;
        if (((var0 = GameEngine.readByte()) & 128) >> 7 == 1) {
            var0 = ((~var0 & 127) + 1) * -1;
        } else {
            var0 &= 127;
        }

        return var0;
    }

    private static int readSignedShort() {
        int var0;
        if (((var0 = GameEngine.readShortLE()) & 32768) >> 15 == 1) {
            var0 = ((~var0 & 32767) + 1) * -1;
        } else {
            var0 &= 32767;
        }

        return var0;
    }

    private static int readSignedInt() {
        int var0;
        if (((var0 = GameEngine.readIntLE()) & -2147483648) >> 31 == 1) {
            var0 = ((~var0 & 2147483647) + 1) * -1;
        } else {
            var0 &= Integer.MAX_VALUE;
        }

        return var0;
    }

    private static void loadTrackData(int var0) throws Exception {
        if (itemBoxLaneTargets == null) {
            itemBoxLaneTargets = new int[10];
        }

        SLOPE_FIXED_ONE = GameEngine.FIXED_ONE;
        GameEngine.openPack("/13");
        GameEngine.openPackEntry(var0);
        trackColors = new int[14];
        GameEngine.skipPackBytes(144);
        trackColors[5] = readRgbColor();
        trackColors[6] = readRgbColor();
        readRgbColor();
        trackColors[7] = readRgbColor();
        trackColors[8] = readRgbColor();
        trackColors[9] = readRgbColor();
        trackColors[10] = readRgbColor();
        fogStartDistance = GameEngine.readShortLE();
        int var1;
        backgroundImageIds = new short[var1 = GameEngine.readByte() & 0xFF];

        for (int var2 = 0; var2 < var1; var2++) {
            backgroundImageIds[var2] = (short)GameEngine.readByte();
        }

        trackColors[2] = GameEngine.readShortLE();
        trackColors[3] = GameEngine.readShortLE();
        trackColors[4] = GameEngine.readShortLE();
        roadHalfWidth = GameEngine.readShortLE();
        shoulderWidth = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)(GameEngine.readByte() & 0xFF) & 240) >> 4);
        laneWidth = roadHalfWidth * 2 / laneDivisions;
        readRgbColor();
        maybeOverlayColor = readRgbColor();
        trackColors[11] = readRgbColor();
        trackColors[12] = readRgbColor();
        trackSkippedBlockCount = GameEngine.readByte() & 0xFF;
        if (trackSkippedBlockCount != 0) {
            for (int var3 = 0; var3 < trackSkippedBlockCount; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        weatherChanceType2 = GameEngine.readByte() & 0xFF;
        weatherClearThreshold = GameEngine.readByte() & 0xFF;
        weatherChanceType3 = GameEngine.readByte() & 0xFF;
        weatherParamMin = GameEngine.readByte() & 0xFF;
        weatherParamMax = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(weatherParamMin, weatherParamMax);
        maybeTrackLoadRandomValue = maybeTrackLoadRandomValue + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < weatherChanceType2) {
            weatherType = 2;
        } else if (var4 < weatherChanceType2 + weatherChanceType3) {
            weatherType = 3;
        } else if (var4 < weatherClearThreshold) {
            weatherType = 0;
        } else {
            weatherType = 1;
        }

        maybeWeatherDensity = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            weatherType = 0;
        }

        if (var0 == 0) {
            weatherType = 1;
        }

        trackColors[13] = GameEngine.readByte() & 0xFF;
        readScenerySets();
        surfaceStyleCount = GameEngine.readShortLE();
        if (surfaceStyleCount > 0) {
            maybeSurfaceStyleSizes = new int[surfaceStyleCount];
            surfaceStyleFlags = new byte[surfaceStyleCount];
            surfaceStyleColors = new int[surfaceStyleCount][2];

            for (int var5 = 0; var5 < surfaceStyleCount; var5++) {
                maybeSurfaceStyleSizes[var5] = GameEngine.readShortLE();
                surfaceStyleFlags[var5] = (byte)(GameEngine.readByte() & 0xFF);

                for (int var6 = 0; var6 < 2; var6++) {
                    surfaceStyleColors[var5][var6] = readRgbColor();
                }
            }
        }

        roadPaletteCount = GameEngine.readByte() & 0xFF;
        if (roadPaletteCount > 0) {
            roadPalettes = new int[roadPaletteCount * 13];

            for (int var7 = 0; var7 < roadPaletteCount; var7++) {
                roadPalettes[var7 * 13 + 0] = readRgbColor();
                roadPalettes[var7 * 13 + 1] = readRgbColor();
                roadPalettes[var7 * 13 + 2] = readRgbColor();
                roadPalettes[var7 * 13 + 5] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 6] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 7] = GameEngine.readShortLE();
                roadPalettes[var7 * 13 + 8] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 9] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 10] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 11] = GameEngine.readByte() & 0xFF;
                roadPalettes[var7 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        trackSmallTableCount = GameEngine.readShortLE();
        if (trackSmallTableCount > 0) {
            trackSmallTableBytes = new byte[trackSmallTableCount];
            trackSmallTableShorts = new short[trackSmallTableCount];

            for (int var8 = 0; var8 < trackSmallTableCount; var8++) {
                trackSmallTableBytes[var8] = (byte)(GameEngine.readByte() & 0xFF);
                trackSmallTableShorts[var8] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        skyLayerSpriteId = trackColors[0] = readSignedByte();
        skyLayerStartAnimation = 0;
        maybeBackgroundYOffset = readSignedShort();
        skyLayerAnimation = 0;
        foregroundLayerSpriteId = -1;
        switch (var0) {
            case 0:
            case 1:
            case 4:
                skyLayerSpriteId = 22;
                break;
            case 2:
            case 3:
            default:
                skyLayerSpriteId = -1;
        }

        medalTimesMs = new int[3];

        for (int var9 = 0; var9 < medalTimesMs.length; var9++) {
            medalTimesMs[var9] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
        }

        segmentCurve = new int[segmentCount];
        segmentSlope = new int[segmentCount];
        segmentRoadFlags = new byte[segmentCount];

        for (int var10 = 0; var10 < segmentCount; var10++) {
            int var11;
            if ((var11 = GameEngine.readByte()) > 127) {
                var11 -= 256;
            }

            segmentCurve[var10] = var11 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int var12;
            int var13;
            if ((var12 = (var13 = GameEngine.readShortLE()) >> 7 & 31) > 15) {
                var12 -= 32;
            }

            segmentSlope[var10] = GameEngine.fixedToInt(var12 * GameEngine.ANGLE_FULL_CIRCLE / 360 * SLOPE_FIXED_ONE);
            var12 = var13 & 127;
            segmentRoadFlags[var10] = (byte)var12;
        }

        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readByte();
        int var14;
        if ((var14 = readSignedShort()) > 0) {
            maybeTrackShortGroups = new short[var14];

            for (int i = 0; i < var14; maybeTrackShortGroups[i++] = (short)readSignedShort()) {
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
            }
        }

        int var16;
        if ((var16 = GameEngine.readShortLE()) > 0) {
            trackLongTableA = new int[var16];

            for (int var17 = 0; var17 < trackLongTableA.length; var17++) {
                trackLongTableA[var17] = GameEngine.readIntLE();
            }
        }

        int var18;
        if ((var18 = GameEngine.readShortLE()) > 0) {
            trackLongPairTable = new int[var18 * 2];

            for (byte var19 = 0; var19 < trackLongPairTable.length; var19 = (byte)(var19 + 2)) {
                trackLongPairTable[var19 + 0] = GameEngine.readIntLE();
                trackLongPairTable[var19 + 1] = GameEngine.readIntLE();
            }
        }

        segmentPaletteA = new int[segmentCount];
        segmentPaletteB = new int[segmentCount];

        for (int var20 = 0; var20 < segmentCount; var20++) {
            segmentPaletteA[var20] = GameEngine.readByte() & 0xFF;
            segmentPaletteB[var20] = GameEngine.readByte() & 0xFF;
        }

        trackWord80 = GameEngine.readShortLE();
        maybeSegmentByteN = new byte[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            maybeSegmentByteN[var21] = (byte)(GameEngine.readByte() & 0xFF);
        }

        if (GameEngine.readShortLE() == segmentCount) {
            if (maybeSegmentFlagsU == null || maybeSegmentFlagsU.length != segmentCount) {
                maybeSegmentFlagsU = null;
                maybeSegmentFlagsU = new byte[segmentCount];
            }

            for (int var22 = 0; var22 < segmentCount; var22++) {
                maybeSegmentFlagsU[var22] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        int var23;
        if ((var23 = GameEngine.readShortLE()) > 0) {
            for (int var24 = 0; var24 < var23; var24++) {
                GameEngine.readByte();
            }
        }

        segmentRoadsideImage = new byte[segmentCount << 1];

        for (int var25 = 0; var25 < segmentCount; var25++) {
            segmentRoadsideImage[var25 << 1] = (byte)(GameEngine.readByte() & 0xFF);
            segmentRoadsideImage[(var25 << 1) + 1] = (byte)(GameEngine.readByte() & 0xFF);
        }

        int var26;
        segmentObjects = new short[var26 = segmentCount * objectSlotsPerSegment];

        for (int var27 = 0; var27 < var26; var27++) {
            segmentObjects[var27] = (short)GameEngine.readShortLE();
        }

        itemBoxCollectedMask = new byte[segmentCount];
        ringCollectedMask = new byte[segmentCount];
        segmentHazardHit = new int[segmentCount];
        segmentSurfaceStyle = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            segmentSurfaceStyle[var28] = (byte)(GameEngine.readByte() & 0xFF);
        }

        maybeSegmentByteS = new byte[segmentCount];

        for (int var29 = 0; var29 < segmentCount; var29++) {
            maybeSegmentByteS[var29] = (byte)(GameEngine.readByte() & 0xFF);
        }

        int var30;
        if ((var30 = GameEngine.readByte() & 0xFF) > 0) {
            introCameraPaths = new short[var30][];

            for (int var31 = 0; var31 < var30; var31++) {
                introCameraPaths[var31] = new short[(GameEngine.readByte() & 0xFF) * 4];

                for (int var32 = 0; var32 < introCameraPaths[var31].length; var32++) {
                    introCameraPaths[var31][var32] = (short)readSignedShort();
                }
            }
        }

        int var33;
        if ((var33 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                maybeTrackTriples = new short[var33 * 3];

                for (int var34 = 0; var34 < var33; var34++) {
                    int var35 = var34 * 3;
                    maybeTrackTriples[var35 + 0] = (short)GameEngine.readShortLE();
                    maybeTrackTriples[var35 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    maybeTrackTriples[var35 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var33 * 4);
            }
        } else {
            isTutorialRace = false;
        }

        horizonSpriteId = readSignedByte();
        horizonSpriteY = GameEngine.readByte() & 0xFF;
        backgroundScrollOffset = readSignedShort();
        horizonTopY = backgroundScrollOffset;
        if ((var33 = readSignedShort()) > 0) {
            maybeBranchTableA = new int[var33 * 4];

            for (byte var36 = 0; var36 < var33; var36 = (byte)(var36 + 4)) {
                maybeBranchTableA[var36 + 0] = readSignedShort();
                maybeBranchTableA[var36 + 1] = readSignedShort();
                maybeBranchTableA[var36 + 2] = readSignedShort();
                maybeBranchTableA[var36 + 3] = readSignedShort();
            }
        }

        if ((var33 = readSignedShort()) > 0) {
            maybeBranchTableB = new int[var33 * 4];

            for (byte var37 = 0; var37 < var33; var37 = (byte)(var37 + 4)) {
                maybeBranchTableB[var37 + 0] = readSignedShort();
                maybeBranchTableB[var37 + 1] = readSignedShort();
                maybeBranchTableB[var37 + 2] = readSignedShort();
                maybeBranchTableB[var37 + 3] = readSignedShort();
            }
        }

        GameEngine.closePackStream();
    }

    private static void unloadTrackData() {
        trackColors = null;
        backgroundImageIds = null;
        if (trackSkippedBlocks != null) {
            for (int var0 = 0; var0 < trackSkippedBlocks.length; var0++) {
                trackSkippedBlocks[var0] = null;
            }

            trackSkippedBlocks = (int[][])null;
        }

        unloadScenerySets();
        maybeSurfaceStyleSizes = null;
        surfaceStyleFlags = null;
        if (surfaceStyleColors != null) {
            for (int var1 = 0; var1 < surfaceStyleColors.length; var1++) {
                surfaceStyleColors[var1] = null;
            }

            surfaceStyleColors = (int[][])null;
        }

        roadPalettes = null;
        trackSmallTableBytes = null;
        trackSmallTableShorts = null;
        medalTimesMs = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        maybeTrackShortGroups = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        segmentPaletteA = null;
        segmentPaletteB = null;
        maybeSegmentByteN = null;
        maybeSegmentFlagsU = null;
        segmentRoadsideImage = null;
        segmentObjects = null;
        segmentSurfaceStyle = null;
        maybeSegmentByteS = null;
        if (introCameraPaths != null) {
            for (int var2 = 0; var2 < introCameraPaths.length; var2++) {
                introCameraPaths[var2] = null;
            }

            introCameraPaths = (short[][])null;
        }

        maybeTrackTriples = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
    }

    public static int getSlopeGradient(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / SLOPE_FIXED_ONE;
    }

    private static void convertBackgroundToPixels(int var0) {
        if (roadsideImages[var0] != null) {
            backdropImageWidth = roadsideImages[var0].getWidth();
            backdropImageHeight = roadsideImages[var0].getHeight();
            roadsidePixels[var0] = new int[backdropImageWidth * backdropImageHeight];
            getImageRgb(roadsideImages[var0], roadsidePixels[var0], 0, backdropImageWidth, 0, 0, backdropImageWidth, backdropImageHeight);

            for (int var1 = 0; var1 < roadsidePixels[var0].length; var1++) {
                if ((roadsidePixels[var0][var1] & 16777215) == 16711935) {
                    roadsidePixels[var0][var1] = roadsidePixels[var0][var1] & 16777215;
                }
            }

            roadsideImages[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    private static void loadEventTables() {
        eventParams = new int[6][][];
        eventLapBonus = new int[6][][];
        eventLapBonusCount = new int[6][];
        eventCollectibles = new int[6][][];
        eventCollectibleCount = new int[6][];
        eventExtraInts = new int[6][][];
        eventExtraIntCount = new int[6][];
        trackNameTextIds = new int[6][];
        trackInfoB = new int[6][];
        trackInfoC = new int[6][];
        trackInfoD = new int[6][];
        trackInfoE = new int[6][];
        trackInfoF = new int[6][];
        trackInfoG = new int[6][];
        trackInfoH = new int[6][];
        trackInfoI = new int[6][];
        trackInfoJ = new int[6][];
        eventsByType = new byte[7][][];
        byte[] bytes = new byte[getTrackCount() * 7];
        byte[] bytes2 = new byte[getTrackCount() * 7];
        GameEngine.openPack("/14");

        for (int i = 0; i < getTrackCount(); i++) {
            int var3;
            if ((var3 = getTrackEventEntry(i)) != -1) {
                GameEngine.openPackEntry(var3);
                int var4 = GameEngine.readByte() & 0xFF;
                trackNameTextIds[var3] = new int[var4];
                trackInfoB[var3] = new int[var4];
                trackInfoC[var3] = new int[var4];
                trackInfoD[var3] = new int[var4];
                trackInfoE[var3] = new int[var4];
                trackInfoF[var3] = new int[var4];
                trackInfoG[var3] = new int[var4];
                trackInfoH[var3] = new int[var4];
                trackInfoI[var3] = new int[var4];
                trackInfoJ[var3] = new int[var4];

                for (int var5 = 0; var5 < var4; var5++) {
                    trackNameTextIds[var3][var5] = GameEngine.readShortLE();
                    trackInfoB[var3][var5] = GameEngine.readShortLE();
                    trackInfoC[var3][var5] = GameEngine.readShortLE();
                    trackInfoD[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoE[var3][var5] = GameEngine.readIntLE();
                    trackInfoF[var3][var5] = readSignedByte();
                    trackInfoG[var3][var5] = readSignedByte();
                    trackInfoH[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoI[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoJ[var3][var5] = GameEngine.readByte() & 0xFF;
                }

                int var6 = GameEngine.readByte() & 0xFF;
                eventParams[var3] = new int[var6][17];
                eventLapBonus[var3] = new int[var6][];
                eventLapBonusCount[var3] = new int[var6];
                eventCollectibles[var3] = new int[var6][];
                eventCollectibleCount[var3] = new int[var6];
                eventExtraInts[var3] = new int[var6][];
                eventExtraIntCount[var3] = new int[var6];

                for (int var7 = 0; var7 < var6; var7++) {
                    eventParams[var3][var7][0] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][1] = readSignedInt();
                    eventParams[var3][var7][2] = readSignedInt();
                    eventParams[var3][var7][3] = readSignedInt();
                    eventParams[var3][var7][4] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][5] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][6] = readSignedShort();
                    eventParams[var3][var7][7] = readSignedShort();
                    eventParams[var3][var7][8] = readSignedByte();
                    eventParams[var3][var7][9] = readSignedByte();
                    eventParams[var3][var7][10] = readSignedByte();
                    eventParams[var3][var7][11] = readSignedByte();
                    eventParams[var3][var7][12] = GameEngine.readShortLE();
                    eventParams[var3][var7][13] = readSignedByte();
                    eventParams[var3][var7][14] = readSignedByte();
                    eventParams[var3][var7][15] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][16] = GameEngine.readByte() & 0xFF;
                    int var8 = GameEngine.readByte() & 0xFF;
                    eventLapBonusCount[var3][var7] = var8;
                    eventLapBonus[var3][var7] = new int[var8 * 3];

                    for (int var9 = 0; var9 < var8; var9++) {
                        eventLapBonus[var3][var7][var9 * 3 + 0] = GameEngine.readShortLE();
                        eventLapBonus[var3][var7][var9 * 3 + 1] = GameEngine.readByte() & 0xFF;
                        eventLapBonus[var3][var7][var9 * 3 + 2] = GameEngine.readShortLE();
                    }

                    int var10 = GameEngine.readByte() & 0xFF;
                    eventCollectibleCount[var3][var7] = var10;
                    eventCollectibles[var3][var7] = new int[var10 * 6];

                    for (int var11 = 0; var11 < var10; var11++) {
                        eventCollectibles[var3][var7][var11 * 6 + 0] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var3][var7][var11 * 6 + 1] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 2] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var3][var7][var11 * 6 + 3] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 4] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 5] = 0;
                    }

                    int var12;
                    if ((var12 = GameEngine.readByte() & 0xFF) > 0) {
                        for (int var13 = 0; var13 < var12; var13++) {
                            GameEngine.readByte();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                        }
                    }

                    int var14;
                    if ((var14 = GameEngine.readByte() & 0xFF) > 0) {
                        eventExtraIntCount[var3][var7] = var14;
                        eventExtraInts[var3][var7] = new int[var14];

                        for (int var15 = 0; var15 < var14; var15++) {
                            eventExtraInts[var3][var7][var15] = GameEngine.readIntLE();
                        }
                    }

                    readEventShortList(var6, getTrackSelectionSpriteId(i), var7);
                    if (eventParams[var3][var7][0] < 7) {
                        bytes[i * 7 + eventParams[var3][var7][0]] = 1;
                        bytes2[i * 7 + eventParams[var3][var7][0]] = (byte)var7;
                    }
                }
            }
        }

        GameEngine.closePackStream();

        for (int var16 = 0; var16 < 7; var16++) {
            int var17 = 0;

            for (int var18 = var16; var18 < bytes.length; var18 += 7) {
                var17 += bytes[var18];
            }

            eventsByType[var16] = new byte[var17][2];
            int var19 = 0;

            for (int var20 = var16; var20 < bytes.length; var20 += 7) {
                if (bytes[var20] == 1) {
                    eventsByType[var16][var19][0] = (byte)(var20 / 7);
                    eventsByType[var16][var19][1] = bytes2[var20];
                    var19++;
                }
            }
        }

        initRecordTables();

        try {
            loadTimeAttackRecords();
            loadModeRecords();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initRecordTables() {
        timeAttackBestTimes = new int[eventsByType[1].length * 3];
        stopAndGoBestScores = new int[eventsByType[4].length];
        lastButNotLeastBestScores = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                timeAttackBestTimes[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][1 + var1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            stopAndGoBestScores[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            lastButNotLeastBestScores[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void setPopupTitle(int var0) {
        setPopupTitles(var0, -1);
    }

    private static void setPopupTitles(int var0, int var1) {
        popupTitleTextId = var0;
        popupSubtitleTextId = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (popupTitleTextId >= 0) {
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(popupFrameIndex, 1, ints, 0);
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(popupTitleTextId);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var8, var7, 17, true);
        }
    }

    private static void drawPopupFrame(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(popupFrameIndex, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = var1;
        int var5 = var0;
        int popupFrameIndex2 = popupFrameIndex;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, popupFrameIndex2, var5, var4, 0, 0, 0);
        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void drawPopup(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = popupItemTextIds == yesNoTextIdsMenu || popupItemTextIds == yesNoTextIdsRace;
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(popupFrameIndex, 0, ints, 0);
        int length = popupItemTextIds.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        int var8 = var1;
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].getFrameRect(popupFrameIndex, 1, ints, 0);

        for (int var9 = 0; var9 < length; var9++) {
            fonts[0].setCurrentPalette(1);
            if (var9 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                fonts[0].setCurrentPalette(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var11 = var1 + 25;
                    int var12 = var2 + var9 * var6 + 15;
                    int var13 = var11;
                    Graphics graphics = GameEngine.graphics;
                    sprite.drawAnimationFrame(graphics, 1, 0, var13, var12, 0, 0, 0);
                }
            }

            if (gameState == 33) {
                String text = "";
                if (popupItemTextIds.length == 5 && var9 == 1) {
                    text = GameEngine.getString(isSoundEnabled() ? 57 : 58);
                } else if (popupItemTextIds.length == 6 && var9 == 2) {
                    text = GameEngine.getString(isSoundEnabled() ? 57 : 58);
                }

                AnimatedSprite sprite2 = fonts[0];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(popupItemTextIds[var9]) + text;
                int var19 = var8 + ints[0];
                int var20 = var2 + var9 * var6 + (var6 >> 1);
                int var21 = var19;
                String text2 = string;
                Graphics g = graphics2;
                sprite2.drawString(g, text2, var21, var20, 3, true);
            } else {
                AnimatedSprite sprite3 = fonts[0];
                Graphics graphics3 = GameEngine.graphics;
                String string2 = GameEngine.getString(popupItemTextIds[var9]);
                int var27 = var8 + ints[0];
                int var28 = var2 + var9 * var6 + (var6 >> 1);
                int var29 = var27;
                String text3 = string2;
                Graphics g2 = graphics3;
                sprite3.drawString(g2, text3, var29, var28, 3, true);
            }
        }
    }

    private static boolean isPlayerOnPodium() {
        return playerRacer.racePosition < 3;
    }

    private static void startFinishSequence() {
        isMusicSuppressed = true;
        isResultPictureAnimating = false;
        stopSoundChannel(0);
        playSound(0, isEventSuccess ? 6 : 7, false);
        setSoftKeys(-1, -1);
        startPromptBlink();
        resultPictureAnimator = new SoundManager(menuSprites[14], RaceHudLayout.OVERLAY_SPRITE_X, RaceHudLayout.OVERLAY_SPRITE_Y);
        resultPictureAnimator.setAnimation(0, 1);
        finishSequenceTimer = 0;
    }

    private static void drawFinishOverlay() {
        if (isResultPictureShown && isBlinkVisible()) {
            fonts[1].setCurrentPalette(0);
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(50);
            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight - 14;
            int var5 = var3;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var5, var4, 3, true);
        }

        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 5:
                resultPictureAnimator.draw();
                if (isResultPictureShown) {
                    AnimatedSprite sprite2 = menuSprites[14];
                    int var9 = RaceHudLayout.LOSE_PICTURE_Y;
                    int var10 = RaceHudLayout.LOSE_PICTURE_X;
                    int racePosition = playerRacer.racePosition;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, racePosition, var10, var9, 0, 0, 0);
                    return;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                if (isResultPictureAnimating) {
                    if (isEventSuccess) {
                        resultPictureAnimator.draw();
                        if (isResultPictureShown) {
                            AnimatedSprite sprite3 = menuSprites[14];
                            int var14 = 14 + playerRacer.racePosition;
                            int var15 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var16 = RaceHudLayout.LOSE_PICTURE_X;
                            int var17 = var14;
                            Graphics graphics3 = GameEngine.graphics;
                            sprite3.drawFrame(graphics3, var17, var16, var15, 0, 0, 0);
                            return;
                        }
                    } else {
                        resultPictureAnimator.draw();
                        AnimatedSprite sprite4 = menuSprites[14];
                        int var20 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var21 = RaceHudLayout.LOSE_PICTURE_X;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite4.drawFrame(graphics4, 13, var21, var20, 0, 0, 0);
                    }
                }
        }
    }

    private static boolean updateFinishSequence() {
        label44: {
            isResultPictureShown = false;
            isResultPictureAnimating = false;
            switch (getRaceEventType(currentRaceIndex)) {
                case 0:
                case 1:
                case 4:
                case 5:
                    finishSequenceTimer = finishSequenceTimer + frameDeltaFixed;
                case 2:
                case 3:
                    isResultPictureAnimating = true;
                    resultPictureAnimator.update(50);
                    if (!resultPictureAnimator.isAnimationFinished()) {
                        break label44;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    if (playerRacer.speed == 0 && maybeBoostCameraLag == 0) {
                        isResultPictureAnimating = true;
                        if (isEventSuccess) {
                            resultPictureAnimator.update(50);
                            if (!resultPictureAnimator.isAnimationFinished()) {
                                break label44;
                            }
                        }
                        break;
                    }
                default:
                    break label44;
            }

            isResultPictureShown = true;
        }

        int justReleasedKey = GameEngine.getJustReleasedKey();
        updateBlink(milliToFixed(GameEngine.frameDeltaMs));
        return (justReleasedKey == 5 || justReleasedKey == 11 || finishSequenceTimer > FINISH_AUTO_CONTINUE_TIME && selectedEventCategory == 0) && isResultPictureShown;
    }

    static int getCurveRunSum(int var0) {
        int var1 = 0;
        int var2 = var0;
        if (segmentCurve[var0] == 0) {
            return 0;
        }

        while (segmentCurve[var0] * segmentCurve[var2] > 0) {
            var1 += segmentCurve[var2];
            if ((var2 = (var2 + 1) % segmentCount) == var0) {
                break;
            }
        }

        return var1;
    }

    static int getRoadPaletteValue(int var0, int var1, int var2) {
        int var3 = var0 == 2 ? segmentPaletteA[var1] : segmentPaletteB[var1];
        return roadPalettes[var3 * 13 + var2];
    }

    static RaceEntity getRacerById(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity findRacerByCharacterType(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void updateRacers(int var0) {
        playerRacer.update(var0);
        updateAiPaceModes();

        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1] != playerRacer) {
                racers[var1].update(var0);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var3 = 0; var3 < itemProjectiles2.length; var3++) {
            if (itemProjectiles2[var3].isActive) {
                itemProjectiles2[var3].updateProjectile(var0);
                if (itemProjectiles2[var3].heldItem != 11) {
                    itemProjectiles2[var3].updateTimers(var0);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var4 = 0; var4 < itemProjectiles2.length; var4++) {
            if (itemProjectiles2[var4].isActive && itemProjectiles2[var4].hitState == 0) {
                if (itemProjectiles2[var4].heldItem != 11) {
                    itemProjectiles2[var4].applyTrackBoundsAndTriggers(false);
                }

                for (int var5 = 0; var5 < racers.length; var5++) {
                    if (isWithinOneSegment(itemProjectiles2[var4], racers[var5]) && itemProjectiles2[var4].projectileOwnerId != racers[var5].racerId) {
                        int var6 = racers[var5].hitboxWidths[5] + itemProjectiles2[var4].hitboxWidths[5];
                        int var7;
                        int var8 = Math.abs(var7 = itemProjectiles2[var4].lateralPosition - racers[var5].lateralPosition);
                        if (itemProjectiles2[var4].heldItem == 3
                            && itemProjectiles2[var4].projectileTargetId == racers[var5].racerId
                            && (var8 < var6 || itemProjectiles2[var4].projectileDirection != 0)) {
                            if (itemProjectiles2[var4].projectileDirection != 0) {
                                playerRacer.maybeRearAimTimer = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var4].projectileOwnerId == playerRacer.racerId) {
                                playSoundWithPriority(1, 11, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var5].applyHit(16384, 0, null);
                                    racers[var5].maybeAuxEffect.start(32, 0, 4200, 1);
                                    if (!racers[var5].isInJump) {
                                        racers[var5].isInJump = true;
                                        racers[var5].heightAboveGround = 0;
                                        racers[var5].jumpType = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var4].projectileDirection == 0 || tutorialStep == 6 && itemProjectiles2[var4].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var5].powerState != 1 && racers[var5].powerState != 32 && racers[var5].powerState != 4) {
                                racers[var5].applyHit(16384, 0, null);
                                racers[var5].maybeAuxEffect.start(32, 0, 4200, 1);
                                if (!racers[var5].isInJump) {
                                    racers[var5].isInJump = true;
                                    racers[var5].heightAboveGround = 0;
                                    racers[var5].jumpType = 6;
                                }
                            }

                            itemProjectiles2[var4].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var4].heldItem == 6 || itemProjectiles2[var4].heldItem == 0) && var8 < var6) {
                            if (racers[var5].powerState != 1 && racers[var5].powerState != 32 && racers[var5].powerState != 4) {
                                if (racers[var5].trailingItemKind != -1) {
                                    racers[var5].consumeTrailingItem(true);
                                } else {
                                    racers[var5].applyHit(16384, 0, null);
                                    if (!racers[var5].isInJump) {
                                        racers[var5].isInJump = true;
                                        racers[var5].heightAboveGround = 0;
                                        racers[var5].jumpType = 6;
                                    }
                                }

                                if (itemProjectiles2[var4].projectileOwnerId == playerRacer.racerId) {
                                    playSoundWithPriority(1, 11, false, 0);
                                }
                            }

                            itemProjectiles2[var4].deactivate();
                            break;
                        }
                    }
                }
            }
        }
    }

    private static boolean isWithinOneSegment(RaceEntity racer, RaceEntity racer2) {
        return Math.abs(racer.segmentIndex - racer2.segmentIndex) <= 1;
    }

    private static void detectSharpCurveAhead(int var0) {
        isSharpCurveAhead = false;
        if (segmentCurve[var0] != 0) {
            int var1;
            if ((var1 = getCurveRunSum(var0)) < 0) {
                var1 = -var1;
            }

            if (var1 > SHARP_CURVE_ANGLE) {
                isSharpCurveAhead = true;
            }
        }
    }

    private static void updateRace(int var0) {
        int var1 = milliToFixed(100);
        if (var0 > var1) {
            var0 = var1;
        }

        detectSharpCurveAhead(playerRacer.segmentIndex);
        updateRacers(var0);
        RaceEffects.updateEffects(var0);
        RaceEffects.togglePopupHeight();
        if (!isRaceFinished && getRaceEventType(currentRaceIndex) != 10) {
            int lastKnownSegment = RaceEntity.lastKnownSegment;
            int lastKnownLateral = RaceEntity.lastKnownLateral;
            int lastKnownProgress = RaceEntity.lastKnownProgress;
            if (lastKnownLateral != playerRacer.lateralPosition || lastKnownProgress != playerRacer.segmentProgress) {
                int var5 = playerRacer.lateralPosition - lastKnownLateral;
                int var6 = playerRacer.segmentProgress - lastKnownProgress + (playerRacer.segmentIndex - lastKnownSegment << 10);
                playerRacer.correctPosition(lastKnownSegment, lastKnownLateral, lastKnownProgress, var5, var6);
            }

            updateCameraFollow(var0);
            playerRacer.updateSteerLean();
        }

        if (!isRaceFinished) {
            sortRacePositions();
        }

        RaceEntity racerAtPosition = RaceEntity.getRacerAtPosition(playerRacer.racePosition - 1);
        boolean isSlipstreaming = playerRacer.isSlipstreaming;
        playerRacer.isSlipstreaming = false;
        if (racerAtPosition != null) {
            int var9;
            int var10 = Math.abs(var9 = playerRacer.lateralPosition - racerAtPosition.lateralPosition);
            int segmentDistance = RaceEntity.getSegmentDistance(racerAtPosition.segmentIndex, racerAtPosition.segmentProgress, playerRacer.segmentIndex, playerRacer.segmentProgress);
            int var12 = playerRacer.hitboxWidths[5];
            if (segmentDistance > 0 && segmentDistance < RaceEntity.slipstreamRange && var10 < var12) {
                playerRacer.isSlipstreaming = true;
                if (isSlipstreaming != playerRacer.isSlipstreaming) {
                    RaceEntity.slipstreamEffect.start(55, 0, 1000, -1);
                }

                RaceEntity.slipstreamEffect.update(frameDeltaFixed);
            }
        }

        updateBackgroundScroll();
        updateScreenShake(var0);
    }

    private static void updateBackgroundScroll() {
        backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw);
        int backgroundYawAccum2 = backgroundYawAccum;
        backgroundScrollX = GameEngine.fixedToInt((backgroundYawAccum * 360 >> DeviceConfig.angleShift) % 360 * backgroundPixelsPerDegree);
        backgroundScrollX = backgroundScrollX % skyLayerWidth;
        horizonScrollX = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, skyScrollFactor));
        horizonScrollX = Math.max(0, Math.min(DeviceConfig.screenWidth - horizonWidth, horizonScrollX));
        if (menuAnimationFrame % 5 == 0) {
            horizonAnimationOffset++;
        }

        if (horizonAnimationOffset == horizonWidth) {
            horizonAnimationOffset = 0;
        }

        horizonScrollXAnimated = horizonScrollX + horizonAnimationOffset;
        int backgroundPitchAccum2 = backgroundPitchAccum;
        int var2 = backgroundPitchAccum * 360 >> DeviceConfig.angleShift >> 1;
        horizonTopY = backgroundScrollOffset + (var2 >> 1);
        if (horizonScrollX > 0) {
            while (horizonScrollX > 0) {
                horizonScrollX = horizonScrollX - horizonWidth;
            }
        } else if (horizonScrollX < -horizonWidth) {
            while (horizonScrollX < -horizonWidth) {
                horizonScrollX = horizonScrollX + horizonWidth;
            }
        }

        if (horizonScrollXAnimated > 0) {
            while (horizonScrollXAnimated > 0) {
                horizonScrollXAnimated = horizonScrollXAnimated - horizonWidth;
            }
        } else if (horizonScrollXAnimated < -horizonWidth) {
            while (horizonScrollXAnimated < -horizonWidth) {
                horizonScrollXAnimated = horizonScrollXAnimated + horizonWidth;
            }
        }
    }

    private static void sortRacePositions() {
        for (int var0 = racers.length - 1; var0 > 0; var0--) {
            RaceEntity racer;
            if ((racer = racers[var0 - 1]).lap > lapCount) {
                return;
            }

            if (racers[var0].racePosition > racer.racePosition && racers[var0].getTrackDistanceTo(racer) > 0) {
                racers[var0].racePosition = var0 - 1;
                racers[var0 - 1].racePosition = var0;
                racer = racers[var0];
                racers[var0] = racers[var0 - 1];
                racers[var0 - 1] = racer;
            }
        }
    }

    static int milliToFixed(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) / 1000;
    }

    static int kmhToFixedMetersPerSecond(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) * 10 / 36;
    }

    static int lerpFixed(int var0, int var1, int var2) {
        return var0 + GameEngine.fixedMultiply(clamp(var2, 0, GameEngine.FIXED_ONE), var1 - var0);
    }

    private static int clamp(int var0, int var1, int var2) {
        int var3 = var1;
        int var4 = Math.max(var0, var3);
        int var5 = var2;
        return Math.min(var4, var5);
    }

    private static int convertToFixedPoint(int var0, int var1) {
        return convertFixedPointBits(var0, var1, DeviceConfig.fixedPointShift);
    }

    private static int convertFixedPointBits(int var0, int var1, int var2) {
        if (var2 > var1) {
            return var0 << var2 - var1;
        } else {
            return var2 < var1 ? var0 >> var1 - var2 : var0;
        }
    }

    private static void maybeInitEvent8() {
        eventTimerEvent8 = 0;
        eventZoneStartEvent8 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent8 = eventZoneStartEvent8 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        medalTimesEvent8 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent8.length; var0++) {
            medalTimesEvent8[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void maybeUpdateEvent8(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if (eventTimerEvent8 > medalTimesEvent8[2] || playerRacer2.offRoadState == 2) {
            eventTimerEvent8 = medalTimesEvent8[2];
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (var2 >= eventZoneEndEvent8 + 2) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (var2 >= eventZoneEndEvent8 && var2 < eventZoneEndEvent8 + 2 && playerRacer2.speed == 0) {
            isRaceFinished = true;
            isEventSuccess = true;

            for (int var3 = 0; var3 < medalTimesEvent8.length; var3++) {
                if (eventTimerEvent8 <= medalTimesEvent8[var3]) {
                    playerRacer2.racePosition = var3;
                    return;
                }
            }
        } else {
            eventTimerEvent8 += var0;
        }
    }

    private static void maybeInitEvent7() {
        maybeEventTimerEvent7 = 0;
        eventZoneStartEvent7 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent7 = eventZoneStartEvent7 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        medalTimesEvent7 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent7.length; var0++) {
            medalTimesEvent7[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void maybeUpdateEvent7(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if ((playerRacer2.offRoadState == 0 || playerRacer2.offRoadState == 3) && !playerRacer2.isInHitState) {
            if (maybeEventTimerEvent7 > medalTimesEvent7[2]) {
                maybeEventTimerEvent7 = medalTimesEvent7[2];
                isRaceFinished = true;
                isEventSuccess = false;
                playerRacer2.racePosition = 3;
            } else if (var2 >= eventZoneEndEvent7) {
                isRaceFinished = true;
                isEventSuccess = true;

                for (int var3 = 0; var3 < medalTimesEvent7.length; var3++) {
                    if (maybeEventTimerEvent7 <= medalTimesEvent7[var3]) {
                        playerRacer2.racePosition = var3;
                        return;
                    }
                }
            } else {
                maybeEventTimerEvent7 += var0;
            }
        } else {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        }
    }

    private static void initTimeAttack() {
        timeAttackTime = 0;
        timeAttackZoneStart = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        timeAttackZoneEnd = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        if (timeAttackZoneStart == -1) {
            timeAttackZoneStart = segmentCount - 1;
        }

        if (timeAttackZoneEnd == -1) {
            timeAttackZoneEnd = segmentCount;
        }

        timeAttackZoneEnd = timeAttackZoneEnd + timeAttackZoneStart + 1;
        timeAttackMedalTimes = new int[3];

        for (int var0 = 0; var0 < timeAttackMedalTimes.length; var0++) {
            timeAttackMedalTimes[var0] = timeAttackBestTimes[menuSelections[12] * 3 + var0];
        }

        if (timeAttackMedalTimes[0] == 0) {
            hasNoRecordYet = true;
        } else {
            hasNoRecordYet = false;
            hudBestValue = timeAttackMedalTimes[0];
        }
    }

    private static void insertTimeAttackRecord(int var0, int var1) {
        if (timeAttackBestTimes[menuSelections[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                timeAttackBestTimes[menuSelections[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                timeAttackBestTimes[menuSelections[12] * 3 + var3] = timeAttackBestTimes[menuSelections[12] * 3 + var3 - 1];
                var3--;
            }

            timeAttackBestTimes[menuSelections[12] * 3 + var3] = var1;
        }
    }

    private static void updateTimeAttack(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if (hasNoRecordYet) {
            hudBestValue = timeAttackTime;
        }

        if (var2 >= timeAttackZoneEnd) {
            isRaceFinished = true;
            isEventSuccess = timeAttackTime <= timeAttackMedalTimes[2];
            if (isEventSuccess) {
                for (int var3 = 0; var3 < timeAttackMedalTimes.length; var3++) {
                    if (timeAttackTime <= timeAttackMedalTimes[var3]) {
                        playerRacer2.racePosition = var3;
                        insertTimeAttackRecord(var3, timeAttackTime);
                        saveTimeAttackRecords();
                        break;
                    }
                }
            }

            if (hasNoRecordYet) {
                isEventSuccess = true;
                playerRacer2.racePosition = 0;
                insertTimeAttackRecord(0, timeAttackTime);
                saveTimeAttackRecords();
                return;
            }
        } else {
            timeAttackTime += var0;
        }
    }

    private static void initDriftContest() {
        driftScore = 0;
        driftZoneStart = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        driftZoneEnd = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        if (driftZoneStart == -1) {
            driftZoneStart = segmentCount - 1;
        }

        if (driftZoneEnd == -1) {
            driftZoneEnd = segmentCount;
        }

        driftZoneEnd = driftZoneEnd + driftZoneStart + 1;
        driftMedalScores = new int[3];

        for (int var0 = 0; var0 < driftMedalScores.length; var0++) {
            driftMedalScores[var0] = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0];
        }
    }

    private static void updateDriftContest(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2;
        if ((var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount) >= driftZoneEnd) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;

            for (int var3 = 0; var3 < driftMedalScores.length; var3++) {
                if (driftScore >= driftMedalScores[var3]) {
                    playerRacer2.racePosition = var3;
                    isEventSuccess = true;
                    return;
                }
            }
        } else if (playerRacer2.driftDirection != 0 && playerRacer2.speed != 0) {
            driftScore += var0 / 10;
        }
    }

    private static void initStopAndGo() {
        setStopAndGoPhase(0, randomStopTime());
        isStopAndGoPenaltyActive = false;
        stopAndGoViolationCount = 0;
        stopAndGoTime = 0;
        stopAndGoBestScore = stopAndGoBestScores[menuSelections[12]];
        if (stopAndGoBestScore == 0) {
            hasNoRecordYet = true;
        } else {
            hudBestValue = stopAndGoBestScore;
            hasNoRecordYet = false;
        }
    }

    private static int randomStopTime() {
        return milliToFixed(GameEngine.randomRange(8, 12) * 1000);
    }

    private static void setStopAndGoPhase(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void updateStopAndGo(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        if (hasNoRecordYet) {
            hudBestValue = stopAndGoTime;
        }

        if (playerRacer2.lap > lapCount) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                isEventSuccess = true;
                playerRacer2.racePosition = 0;
                stopAndGoBestScores[menuSelections[12]] = stopAndGoTime;
                saveModeRecords();
                return;
            }
        } else {
            stopAndGoPhaseTimer -= var0;
            switch (stopAndGoLightFrame) {
                case 0:
                    if (stopAndGoPhaseTimer <= 0) {
                        setStopAndGoPhase(1, stopAndGoPhaseTime1);
                    }
                    break;
                case 1:
                    if (stopAndGoPhaseTimer <= 0) {
                        setStopAndGoPhase(2, stopAndGoPhaseTime2);
                    }
                    break;
                case 2:
                    if (playerRacer2.speed != 0 && !isStopAndGoPenaltyActive) {
                        isStopAndGoPenaltyActive = true;
                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                        stopAndGoViolationCount++;
                        playerRacer2.applyHit(16384, playerRacer2.speed, null);
                        setStopAndGoPhase(2, STOP_AND_GO_PENALTY_COOLDOWN);
                    }

                    if (stopAndGoPhaseTimer <= 0) {
                        if (!isStopAndGoPenaltyActive) {
                            playerRacer.heldItem = 2;
                            playerRacer.itemUsesLeft = 1;
                        }

                        isStopAndGoPenaltyActive = false;
                        setStopAndGoPhase(0, stopAndGoPhaseTime2);
                    }
            }

            stopAndGoTime += var0;
        }
    }

    private static void initLastButNotLeast() {
        lastButNotLeastScore = 0;
        lastButNotLeastTickMs = System.currentTimeMillis();
        lastButNotLeastBestScore = lastButNotLeastBestScores[menuSelections[12]];
        if (lastButNotLeastBestScore == 0) {
            hasNoRecordYet = true;
        } else {
            hasNoRecordYet = false;
        }
    }

    private static void updateLastButNotLeast() {
        if (playerRacer.lap > lapCount) {
            isRaceFinished = true;
            if (hasNoRecordYet) {
                lastButNotLeastBestScore = lastButNotLeastScore;
            }

            if (playerRacer.racePosition == 0) {
                if (lastButNotLeastScore > lastButNotLeastBestScores[menuSelections[12]]) {
                    lastButNotLeastBestScores[menuSelections[12]] = lastButNotLeastScore;
                    saveModeRecords();
                }

                isEventSuccess = true;
            } else {
                isEventSuccess = false;
            }
        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
            lastButNotLeastTickMs = System.currentTimeMillis();
            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
        }
    }

    private static void setupTutorialRace() {
        selectedEventCategory = 6;
        initRaceList();
        raceTrackSlot[currentRaceIndex] = 0;
        raceTrackIndex[currentRaceIndex] = 0;
        raceVariantIndex[currentRaceIndex] = (byte)selectedEventCategory;
        raceModeNames[currentRaceIndex] = GameEngine.getString(157);
        raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
        isTutorialRace = true;
        raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(0);
        raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(0);
        raceEventType[currentRaceIndex] = (byte)eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][0];
        raceTrackNames[currentRaceIndex] = GameEngine.getString(59);
        displayedVehicle = 0;
        selectedDriver = displayedVehicle;
        selectedVehicleName = GameEngine.getString(getDriverNameTextId(displayedVehicle));
        GameEngine.getString(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        loadingTip = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
    }

    private static void updateTutorial(int var0) {
        if (tutorialStep <= 9) {
            if (isFireHeldAtStart > 0) {
                isFireHeldAtStart -= var0 << 8;
                if (isFireHeldAtStart < 0) {
                    tutorialStep++;
                    isFireHeldAtStart = 0;
                    tutorialRingBase = playerRacer.ringCount = 0;
                }
            } else {
                int var1;
                if ((var1 = GameEngine.getJustPressedKey()) == 17) {
                    setLoadingTarget(4, 17);
                    pushOrRewindToState(4);
                } else {
                    switch (tutorialStep) {
                        case 0:
                            if (var1 == 10 || var1 == 3) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 1:
                            if (var1 == 12 || var1 == 4) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 2:
                            if (playerRacer.speed == 0) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 3:
                            if (var1 == 6) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 4:
                            if (playerRacer.itemRouletteTimer > 0) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 5:
                        case 6:
                            if (isFireHeldAtStart == 0) {
                                playerRacer.trailingItemKind = 4;
                                playerRacer.trailingItemCount = 1;
                                return;
                            }
                            break;
                        case 7:
                            playerRacer.consumeTrailingItem(false);
                            if (playerRacer.ringCount - tutorialRingBase >= 10) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                            }
                        case 8:
                        case 9:
                    }
                }
            }
        }
    }

    private static void drawTutorialOverlay() {
        if (tutorialStep <= 9 && (gameState == 42 || gameState == 41) && (gameState != 41 || isFireHeldAtStart == -1)) {
            GameEngine.setTranslucentFillColor(-1157627904);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, TutorialMessageLayout.BAR_WIDTH, TutorialMessageLayout.BAR_HEIGHT);
            if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                fonts[1].setCurrentPalette(2);
                if (isFireHeldAtStart % 3 >= 1) {
                    AnimatedSprite sprite = fonts[1];
                    Graphics graphics = GameEngine.graphics;
                    String string = GameEngine.getString(80);
                    int var3 = TutorialMessageLayout.DONE_TEXT_Y;
                    int var4 = TutorialMessageLayout.DONE_TEXT_X;
                    String text = string;
                    Graphics g = graphics;
                    sprite.drawString(g, text, var4, var3, 33, true);
                }
            } else if (gameState == 41 && isFireHeldAtStart == -1) {
                fonts[1].setCurrentPalette(1);
                short[] shorts = fonts[1].wrapText(GameEngine.getString(79), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                AnimatedSprite sprite2 = fonts[1];
                Graphics graphics2 = GameEngine.graphics;
                String string2 = GameEngine.getString(79);
                int var11 = TutorialMessageLayout.MESSAGE_Y;
                int var12 = TutorialMessageLayout.MESSAGE_X;
                short[] shorts2 = shorts;
                String text2 = string2;
                Graphics g2 = graphics2;
                sprite2.drawWrappedText(g2, text2, shorts2, var12, var11, 0, -1, 17, -1);
                sprite2 = fonts[1];
                graphics2 = GameEngine.graphics;
                string2 = GameEngine.getString(50);
                int var16 = TutorialMessageLayout.DONE_TEXT_Y;
                int var17 = TutorialMessageLayout.DONE_TEXT_X;
                String text3 = string2;
                Graphics g3 = graphics2;
                sprite2.drawString(g3, text3, var17, var16, 33, true);
                if (GameEngine.getJustPressedKey() == 17) {
                    setLoadingTarget(4, 17);
                    pushOrRewindToState(4);
                }
            }

            if (gameState == 42) {
                if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                    int var20 = -1;
                    int var21 = -1;
                    switch (tutorialStep) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                            var21 = 0 + tutorialStep;
                            var20 = 7 + tutorialStep;
                        case 4:
                        default:
                            break;
                        case 5:
                            var21 = 4;
                            var20 = 11;
                            break;
                        case 6:
                            var21 = 5;
                            var20 = 12;
                    }

                    boolean var22 = (raceFrameCount >> 4 & 1) == 0;
                    if (var21 >= 0 && var20 >= 0) {
                        AnimatedSprite sprite3 = menuSprites[12];
                        int var24 = 0 + TutorialMessageLayout.BAR_HEIGHT + 32;
                        int screenCenterX2 = screenCenterX;
                        int var26 = var21;
                        Graphics graphics3 = GameEngine.graphics;
                        sprite3.drawFrame(graphics3, var26, screenCenterX2, var24, 0, 0, 0);
                        if (var22) {
                            sprite3 = menuSprites[12];
                            int var28 = 0 + TutorialMessageLayout.BAR_HEIGHT + 32;
                            int screenCenterX3 = screenCenterX;
                            int var30 = var20;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite3.drawFrame(graphics4, var30, screenCenterX3, var28, 0, 0, 0);
                        }
                    }
                }

                if (tutorialStep == 4) {
                    RaceEffects.sharedAnimatorA.draw(15, 95, 2048, 0);
                } else if (tutorialStep == 7) {
                    RaceEffects.sharedAnimatorB.draw(12, 95, 2048, 0);
                    fonts[1].setCurrentPalette(2);
                    if (playerRacer.ringCount - tutorialRingBase < 10) {
                        AnimatedSprite sprite4 = fonts[1];
                        String text4 = "X" + (playerRacer.ringCount - tutorialRingBase);
                        int var34 = TutorialMessageLayout.DONE_TEXT_Y;
                        int var35 = TutorialMessageLayout.DONE_TEXT_X;
                        String text5 = text4;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite4.drawString(graphics5, text5, var35, var34, 33, true);
                    }
                } else if (tutorialStep == 5 || tutorialStep == 6) {
                    AnimatedSprite sprite5 = menuSprites[25];
                    Graphics graphics6 = GameEngine.graphics;
                    sprite5.drawFrame(graphics6, 18, 8, 65, 0, 0, 0);
                    sprite5 = menuSprites[25];
                    Graphics graphics7 = GameEngine.graphics;
                    sprite5.drawFrame(graphics7, 3, 8, 65, 0, 0, 0);
                } else if (tutorialStep == 8) {
                    AnimatedSprite sprite6 = menuSprites[11];
                    Graphics graphics8 = GameEngine.graphics;
                    sprite6.drawFrame(graphics8, 8, 15, 95, 0, 0, 0);
                }

                fonts[1].setCurrentPalette(1);
                short[] shorts3 = fonts[1].wrapText(GameEngine.getString(69 + tutorialStep), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                AnimatedSprite sprite7 = fonts[1];
                Graphics graphics9 = GameEngine.graphics;
                String string3 = GameEngine.getString(69 + tutorialStep);
                int var47 = TutorialMessageLayout.MESSAGE_Y;
                int var48 = TutorialMessageLayout.MESSAGE_X;
                short[] shorts4 = shorts3;
                String text6 = string3;
                Graphics g4 = graphics9;
                sprite7.drawWrappedText(g4, text6, shorts4, var48, var47, 0, -1, 17, -1);
            }
        }
    }

    private static void maybeInitEvent9() {
        maybeEventTimerEvent9 = 0;
        eventZoneStartEvent9 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent9 = eventZoneStartEvent9 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        medalTimesEvent9 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent9.length; var0++) {
            medalTimesEvent9[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void maybeUpdateEvent9(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if ((playerRacer2.offRoadState == 0 || playerRacer2.offRoadState == 3) && !playerRacer2.isInHitState) {
            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                maybeEventTimerEvent9 = medalTimesEvent9[2];
                isRaceFinished = true;
                isEventSuccess = false;
                playerRacer2.racePosition = 3;
            } else if (var2 >= eventZoneEndEvent9) {
                isRaceFinished = true;
                isEventSuccess = true;

                for (int var3 = 0; var3 < medalTimesEvent9.length; var3++) {
                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var3]) {
                        playerRacer2.racePosition = var3;
                        return;
                    }
                }
            } else {
                maybeEventTimerEvent9 += var0;
            }
        } else {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        }
    }

    private static void maybeInitEvent10() {
        eventTimerEvent10 = 0;
        eventPhaseTimerEvent10 = 0;
        eventCounterEvent10 = 0;
        medalTimesEvent10 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent10.length; var0++) {
            medalTimesEvent10[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }

        eventStateEvent10 = 0;
    }

    private static void maybeUpdateEvent10(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        if (eventTimerEvent10 > medalTimesEvent10[2]) {
            eventTimerEvent8 = medalTimesEvent10[2];
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (eventStateEvent10 == 2) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (eventStateEvent10 == 3) {
            eventPhaseTimerEvent10 = LAST_EVENT10_CONTINUE_TIME;
            isRaceFinished = true;
            isEventSuccess = true;

            for (int var2 = 0; var2 < medalTimesEvent10.length; var2++) {
                if (eventTimerEvent10 <= medalTimesEvent10[var2]) {
                    playerRacer2.racePosition = var2;
                    return;
                }
            }
        } else {
            eventTimerEvent10 += var0;
        }
    }

    private static void maybeInitEvent11() {
        eventZoneStartEvent11 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent11 = eventZoneStartEvent11 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
    }

    private static void maybeUpdateEvent11() {
        RaceEntity playerRacer2 = playerRacer;
        int var1;
        if ((var1 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount) >= eventZoneEndEvent11) {
            isRaceFinished = true;
            isEventSuccess = playerRacer.racePosition == 0;
        }
    }

    private static void resetSaveData() {
        unlockedDriverFlags = 7;
        unlockedTrackFlags = 7;
        unlockedClassFlags = 3;
        unlockedCupFlags = 17;
        completedCupFlags = 0;
        newCupFlags = 0;

        for (int var0 = 0; var0 < unusedSavedInts.length; var0++) {
            unusedSavedInts[var0] = 0;
        }

        for (int var1 = 0; var1 < cupMedalFlags.length; var1++) {
            cupMedalFlags[var1] = 0;
        }

        unlockDriver(0);
        unlockTrack(0);
    }

    private static void awardCupCompletion(int var0, int var1) {
        if (!isCupCompleted(var0, var1)) {
            if (var1 == 0) {
                if (!isCupCompleted(var0, 1)) {
                    switch (var0) {
                        case 0:
                            unlockTrack(3);
                            unlockTrack(4);
                            newlyUnlockedTracks = new int[]{3, 4};
                            unlockCup(1, 0);
                            markCupNew(1, 0);
                            unlockCup(1, 1);
                            markCupNew(1, 1);
                            break;
                        case 1:
                            unlockTrack(5);
                            newlyUnlockedTracks = new int[]{5};
                            unlockCup(2, 0);
                            markCupNew(2, 0);
                            unlockCup(2, 1);
                            markCupNew(2, 1);
                            break;
                        case 2:
                            unlockCup(3, 0);
                            markCupNew(3, 0);
                            unlockCup(3, 1);
                            markCupNew(3, 1);
                        case 3:
                    }
                }

                if (hasGoldInAllCups(0)) {
                    unlockDriver(3);
                    newlyUnlockedDrivers = new int[]{3};
                }
            } else if (var1 == 1) {
                if (!isCupCompleted(var0, 0)) {
                    switch (var0) {
                        case 0:
                            unlockTrack(3);
                            unlockTrack(4);
                            newlyUnlockedTracks = new int[]{3, 4};
                            unlockCup(1, 0);
                            markCupNew(1, 0);
                            unlockCup(1, 1);
                            markCupNew(1, 1);
                            break;
                        case 1:
                            unlockTrack(5);
                            newlyUnlockedTracks = new int[]{5};
                            unlockCup(2, 0);
                            markCupNew(2, 0);
                            unlockCup(2, 1);
                            markCupNew(2, 1);
                            break;
                        case 2:
                            unlockCup(3, 0);
                            markCupNew(3, 0);
                            unlockCup(3, 1);
                            markCupNew(3, 1);
                        case 3:
                    }
                }

                if (hasGoldInAllCups(1)) {
                    unlockAllCupsOfClass(2);
                    markAllCupsNewInClass(2);
                    unlockClass(2);
                    unlockDriver(4);
                    newlyUnlockedDrivers = new int[]{4};
                }
            } else if (var1 == 2 && hasGoldInAllCups(2)) {
                unlockDriver(5);
                newlyUnlockedDrivers = new int[]{5};
                isFinalUnlockReached = true;
            }

            markCupCompleted(var0, var1);
            saveGameData();
        }
    }

    private static void markCupCompleted(int var0, int var1) {
        completedCupFlags = completedCupFlags | 1 << var1 * cupNameTextIds.length + var0;
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * cupNameTextIds.length + var0) != 0;
    }

    private static void markCupNew(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * cupNameTextIds.length;
    }

    private static void markAllCupsNewInClass(int var0) {
        for (int var1 = 0; var1 < cupNameTextIds.length; var1++) {
            markCupNew(var1, var0);
        }
    }

    private static boolean isCupNew(int var0, int var1) {
        return (newCupFlags & 1 << var0 + var1 * cupNameTextIds.length) != 0;
    }

    private static void clearCupNew(int var0, int var1) {
        newCupFlags = newCupFlags & ~(1 << var0 + var1 * cupNameTextIds.length);
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void unlockCup(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * cupNameTextIds.length;
    }

    private static void unlockAllCupsOfClass(int var0) {
        for (int var1 = 0; var1 < cupNameTextIds.length; var1++) {
            unlockCup(var1, var0);
        }
    }

    private static void unlockAllCups() {
        unlockedCupFlags |= -1;
    }

    private static boolean isCupUnlocked(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * cupNameTextIds.length) != 0;
    }

    private static void unlockDriver(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static void unlockAllDrivers() {
        for (int i = 0; i < getDriverCount(); i++) {
            unlockDriver(i);
        }
    }

    private static void setCupMedal(int var0, int var1, int var2) {
        cupMedalFlags[var0] = cupMedalFlags[var0] | 1 << var1 * 3 + var2;
    }

    private static boolean hasCupMedal(int var0, int var1, int var2) {
        return (cupMedalFlags[var0] & 1 << var1 * 3 + var2) != 0;
    }

    private static boolean hasGoldInAllCups(int var0) {
        for (int var1 = 0; var1 < cupMedalFlags.length; var1++) {
            if (!hasCupMedal(var1, var0, 0)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isDriverUnlocked(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void unlockTrack(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static void unlockAllTracks() {
        for (int i = 0; i < getTrackCount(); i++) {
            unlockTrack(i);
        }
    }

    private static boolean isTrackUnlocked(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void unlockClass(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static void unlockAllClasses() {
        for (int i = 0; i < maybeGetClassOrCupFlagCount(); i++) {
            unlockClass(i);
        }
    }

    private static boolean isClassUnlocked(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void initRaceList() {
        currentRaceIndex = 0;
        raceCount = 1;
        if (raceTrackSlot == null) {
            raceTrackSlot = new byte[4];
        }

        if (raceTrackIndex == null) {
            raceTrackIndex = new byte[4];
        }

        if (raceTrackNames == null) {
            raceTrackNames = new String[4];
        }

        if (raceThumbnailFrame == null) {
            raceThumbnailFrame = new byte[4];
        }

        if (raceSecondaryImageFrame == null) {
            raceSecondaryImageFrame = new byte[4];
        }

        if (raceVariantIndex == null) {
            raceVariantIndex = new byte[4];
        }

        if (raceModeNames == null) {
            raceModeNames = new String[4];
        }

        if (raceModeHints == null) {
            raceModeHints = new String[4];
        }

        if (raceEventType == null) {
            raceEventType = new byte[4];
        }
    }

    private static boolean isLastRace() {
        return currentRaceIndex == raceCount - 1;
    }

    private static int getRaceTrackSlot(int var0) {
        return raceTrackSlot[var0];
    }

    static int getRaceTrackIndex(int var0) {
        return raceTrackIndex[var0];
    }

    private static String getRaceTrackName(int var0) {
        return raceTrackNames[var0];
    }

    private static int getRaceThumbnailFrame(int var0) {
        return raceThumbnailFrame[var0];
    }

    static int getRaceVariantIndex(int var0) {
        return raceVariantIndex[var0];
    }

    static int getRaceEventType(int var0) {
        return raceEventType[var0];
    }

    private static void setAllAiPaceModes(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].aiPaceMode = var0;
        }
    }

    private static void updateAiPaceModes() {
        int var0 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int racePhase2 = racePhase;
        if (var0 <= 20) {
            racePhase = 0;
        } else if (var0 <= totalSegments * 1 / 3) {
            racePhase = 1;
        } else if (var0 <= totalSegments * 2 / 3) {
            racePhase = 2;
        } else {
            racePhase = 3;
        }

        if (racePhase != racePhase2) {
            paceTimerStartMs = -1L;
        }

        if (racePhase != 0) {
            for (int var2 = 0; var2 < racers.length - 1; var2++) {
                RaceEntity racer;
                if ((racer = racers[var2]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.aiPaceMode = 4;
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.aiPaceMode = 4;
                    }
                }
            }
        }

        switch (racePhase) {
            case 0:
                if (paceTimerStartMs < 0L) {
                    paceTimerStartMs = GameEngine.totalElapsedMs;
                    lastPlayerPosition = playerRacer.racePosition;
                    setAllAiPaceModes(1);
                    return;
                }

                if (GameEngine.totalElapsedMs - paceTimerStartMs > 3500L) {
                    lastPlayerPosition = playerRacer.racePosition;
                    paceTimerStartMs = GameEngine.totalElapsedMs;
                    return;
                }

                return;
            case 1:
                if (paceTimerStartMs >= 0L) {
                    if (GameEngine.totalElapsedMs - paceTimerStartMs <= 3500L) {
                        return;
                    }

                    if (playerRacer.racePosition >= lastPlayerPosition && playerRacer.racePosition != 0) {
                        if (playerRacer.racePosition > lastPlayerPosition || playerRacer.racePosition == racers.length - 1) {
                            assignSlowDownToRacerAhead();
                        }
                    } else {
                        assignCatchUpToRacerBehind();
                    }

                    lastPlayerPosition = playerRacer.racePosition;
                    paceTimerStartMs = GameEngine.totalElapsedMs;
                    return;
                }

                lastPlayerPosition = playerRacer.racePosition;
                paceTimerStartMs = GameEngine.totalElapsedMs;
                break;
            case 2:
                if (paceTimerStartMs < 0L) {
                    paceTimerStartMs = GameEngine.totalElapsedMs;
                    lastPlayerPosition = playerRacer.racePosition;
                    return;
                }

                if (GameEngine.totalElapsedMs - paceTimerStartMs <= 2500L) {
                    return;
                }

                if (playerRacer.racePosition >= lastPlayerPosition && playerRacer.racePosition != 0) {
                    assignSlowDownToRacerAhead();
                } else {
                    assignCatchUpToRacerBehind();
                }

                lastPlayerPosition = playerRacer.racePosition;
                paceTimerStartMs = GameEngine.totalElapsedMs;
                return;
            case 3:
                if (paceTimerStartMs < 0L) {
                    paceTimerStartMs = GameEngine.totalElapsedMs;
                    lastPlayerPosition = playerRacer.racePosition;
                    return;
                }

                if (GameEngine.totalElapsedMs - paceTimerStartMs <= 1500L) {
                    return;
                }

                if (playerRacer.racePosition == racers.length - 1) {
                    assignSlowDownToRacerAhead();
                    return;
                }
                break;
            default:
                return;
        }

        setAllAiPaceModes(4);
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.getTrackDistanceTo(playerRacer) <= -8192) {
                racer.aiPaceMode = 3;
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.getTrackDistanceTo(playerRacer) >= 8192) {
                racer.aiPaceMode = 2;
                return;
            }
        }
    }

    private static void initAiDifficulty() {
        racePhase = 0;
        lastPlayerPosition = -1;
        paceTimerStartMs = -1L;
        aiDifficultyPercent = 50 + (menuSelections[18] - 1) * 25;
        int var0 = GameEngine.FIXED_ONE * aiDifficultyPercent / 100;
        RaceEntity.aiSlowMinSpeed = lerpFixed(RaceEntity.AI_SLOW_MIN_SPEED_EASY, RaceEntity.AI_SLOW_MIN_SPEED_HARD, var0);
        RaceEntity.aiFastMinSpeed = lerpFixed(RaceEntity.AI_FAST_MIN_SPEED_EASY, RaceEntity.AI_FAST_MIN_SPEED_HARD, var0);
        stopAndGoPhaseTime1 = lerpFixed(RaceEntity.AI_CATCH_UP_MIN_SPEED_EASY, RaceEntity.AI_CATCH_UP_MIN_SPEED_HARD, var0);
        setAllAiPaceModes(1);
    }

    private static void updateDebugCodeInput() {
        if (GameEngine.isKeyJustReleased(debugCodeKeys[debugCodeProgress])) {
            debugCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            debugCodeProgress = 0;
        }

        if (debugCodeProgress == debugCodeKeys.length) {
            debugToggle = !debugToggle;
            debugCodeProgress = 0;
            areDebugKeysEnabled = !areDebugKeysEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
        }
    }

    static void maybeHandleItemCheat(RaceEntity racer) {
        if (racer == playerRacer) {
            if (debugCodeProgress == itemCheatPrefixKeys.length) {
                int var1;
                if ((var1 = GameEngine.getJustReleasedKey()) >= 7 && var1 <= 15) {
                    racer.forcedNextItem = var1 - 7;
                    debugCodeProgress = 0;
                    return;
                }
            } else {
                if (GameEngine.isKeyJustReleased(itemCheatPrefixKeys[debugCodeProgress])) {
                    debugCodeProgress++;
                    return;
                }

                if (GameEngine.getJustReleasedKey() != -1) {
                    debugCodeProgress = 0;
                }
            }
        }
    }

    private static boolean updateCheatCodeInput() {
        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                unlockAllDrivers();
                unlockAllClasses();
                unlockAllTracks();
                unlockAllCups();
            }

            return true;
        } else {
            return false;
        }
    }

    private static boolean handleDebugKey(int var0) {
        if (areCheatsEnabled || areDebugKeysEnabled) {
            if (var0 == 5) {
                var0 = 11;
            } else if (var0 == 1) {
                var0 = 8;
            } else if (var0 == 2) {
                var0 = 14;
            } else if (var0 == 3) {
                var0 = 10;
            } else if (var0 == 4) {
                var0 = 12;
            }

            if (!isInstantFinishLocked && var0 == 17) {
                isInstantFinishArmed = !isInstantFinishArmed;
            } else {
                if (isCupMode && var0 == 16) {
                    cupRank = cupRaceIndex;
                    hasWonCup = cupRank == 0;
                    setLoadingTarget(4, 38);
                    pushOrRewindToState(4);
                    return true;
                }

                if (isInstantFinishArmed && var0 >= 7 && var0 <= 15) {
                    playerRacer.lap = lapCount;
                    switch (getRaceEventType(currentRaceIndex)) {
                        case 0:
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            isEventSuccess = playerRacer.racePosition < 3;
                            break;
                        case 2:
                        case 11:
                            isEventSuccess = playerRacer.racePosition == 0;
                        case 4:
                        case 5:
                        case 6:
                    }

                    isRaceFinished = true;
                    startFinishSequence();
                    isInstantFinishArmed = false;
                    return true;
                }
            }
        }

        return false;
    }

    private static int getIntroKeySegment(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 0];
    }

    private static int getIntroKeyHeight(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 1];
    }

    private static int getIntroKeyYaw(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 2] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static int getIntroKeySpeed(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 3] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static void startIntroCameraPath0() {
        startIntroCamera(0);
    }

    private static void startIntroCamera(int var0) {
        if (introCameraPaths != null) {
            startGridIntro();
            introPathIndex = var0;
            introKeyframe = 0;
            cameraSegment = getIntroKeySegment(introKeyframe);
            cameraYaw = getIntroKeyYaw(introKeyframe);
            previousCameraYaw = cameraYaw;
            cameraLateral = 0;
            cameraHeight = getIntroKeyHeight(introKeyframe);
            appliedCameraHeight = cameraHeight;
        }
    }

    private static boolean updateIntroCamera(int var0) {
        if (introCameraPaths != null) {
            int var1 = introCameraPaths[introPathIndex].length / 4 - 1;
            if (introKeyframe < var1) {
                int introKeySegment = getIntroKeySegment(introKeyframe + 1) - getIntroKeySegment(introKeyframe) << 10;
                int introKeyYaw = getIntroKeyYaw(introKeyframe + 1) - getIntroKeyYaw(introKeyframe);
                int introKeyHeight = getIntroKeyHeight(introKeyframe + 1) - getIntroKeyHeight(introKeyframe);
                int introKeySpeed = getIntroKeySpeed(introKeyframe + 1) - getIntroKeySpeed(introKeyframe);
                int var6 = cameraProgress + (cameraSegment - getIntroKeySegment(introKeyframe) << 10);
                int introKeySpeed2 = getIntroKeySpeed(introKeyframe) + introKeySpeed * var6 / introKeySegment;
                maybeCameraPreset = cameraPresetValue;
                previousCameraYaw = cameraYaw;
                moveCameraAlongRoad(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(introKeySpeed2), var0), 0, false);
                cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
                var6 = cameraProgress + (cameraSegment - getIntroKeySegment(introKeyframe) << 10);
                cameraYawExtra = getIntroKeyYaw(introKeyframe) + introKeyYaw * var6 / introKeySegment;
                cameraHeight = getIntroKeyHeight(introKeyframe) + introKeyHeight * var6 / introKeySegment;
                appliedCameraHeight = cameraHeight;
                if (cameraSegment >= getIntroKeySegment(introKeyframe + 1)) {
                    introKeyframe++;
                }
            } else {
                introPathIndex++;
                if (introPathIndex >= introCameraPaths.length) {
                    return true;
                }

                startIntroCamera(introPathIndex);
            }

            return false;
        } else {
            return true;
        }
    }

    private static void unloadIntroCameraPaths() {
        if (introCameraPaths != null) {
            for (int var0 = 0; var0 < introCameraPaths.length; var0++) {
                introCameraPaths[var0] = null;
            }

            introCameraPaths = (short[][])null;
        }
    }

    private static void setVibrationEnabled(boolean var0) {
        isVibrationEnabled = var0;
    }

    private static boolean isVibrationEnabled() {
        return isVibrationEnabled;
    }

    static void startScreenShake(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished && (screenShakeTimer <= 0 || screenShakeStrength <= var3)) {
            screenShakeDuration = var0;
            screenShakeX = var1;
            screenShakeY = var2;
            screenShakeStrength = var3;
            screenShakeDirection = 1;
            screenShakeTimer = var0;
        }
    }

    private static void resetScreenShake() {
        screenShakeTimer = 0;
        setScreenOffset(0, 0);
    }

    private static void updateScreenShake(int var0) {
        if (isRaceFinished) {
            resetScreenShake();
        } else if (screenShakeTimer > 0) {
            int var1;
            int var2 = ((var1 = screenShakeTimer * screenShakeStrength) << DeviceConfig.fixedPointShift) / screenShakeDuration;
            int var3 = GameEngine.fixedToInt(screenShakeX * var2) * screenShakeDirection;
            int var4 = GameEngine.fixedToInt(screenShakeY * var2) * screenShakeDirection;
            setScreenOffset(var3, var4);
            screenShakeDirection = -screenShakeDirection;
            screenShakeTimer -= var0;
            if (screenShakeTimer <= 0) {
                setScreenOffset(0, 0);
                return;
            }
        }
    }

    private static void formatTime(int var0, boolean var1, boolean var2, boolean var3) {
        int var4 = Math.abs(var0) & GameEngine.FIXED_ONE - 1;
        int var5 = Math.abs(var0) >> DeviceConfig.fixedPointShift;
        numberBuffer.delete(0, numberBuffer.length());
        int var6 = var5 / 60;
        if (var3) {
            if (var0 > 0) {
                numberBuffer.append('+');
            } else {
                numberBuffer.append('-');
            }
        }

        if (var6 != 0 || var1) {
            if (var6 < 10) {
                numberBuffer.append('0');
            }

            numberBuffer.append(var6);
            numberBuffer.append(':');
        }

        int var7;
        if ((var7 = var5 % 60) < 10) {
            numberBuffer.append('0');
        }

        numberBuffer.append(var7);
        if (var2) {
            if (useColonSeparator) {
                numberBuffer.append(':');
            } else {
                numberBuffer.append('.');
            }

            if ((var4 = var4 * 100 / GameEngine.FIXED_ONE) < 10) {
                numberBuffer.append('0');
            }

            numberBuffer.append(var4);
            numberBuffer.append('0');
        }
    }

    private static void setRaceStartPhase(int var0) {
        switch (var0) {
            case 2:
                startCountdownRemainingMs = 4000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 3:
                startCountdownRemainingMs = 3000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 4:
                startCountdownRemainingMs = 2000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 5:
                startCountdownRemainingMs = 1000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 6:
                startCountdownRemainingMs = 0;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
        }

        raceStartPhase = var0;
    }

    private static void updateRaceStart() throws Exception {
        int raceStartPhase2 = raceStartPhase;
        updateScreenShake(frameDeltaFixed);
        if (isStartBoostCharging) {
            startBoostCharge = startBoostCharge + milliToFixed(GameEngine.frameDeltaMs);
            playerRacer.boostTimer = startBoostCharge << 1;
            if (startBoostCharge > START_BOOST_MAX_CHARGE) {
                startBoostCharge = START_BOOST_MAX_CHARGE;
                isStartBoostCharging = false;
            }
        }

        switch (raceStartPhase) {
            case 0:
                isStartBoostCharging = false;
                setRaceStartPhase(1);
                if (!isHudBannerState(2)) {
                    maybeSetHudBannerState(1);
                }
                break;
            case 1:
                if (isHudBannerState(2)) {
                    if (getRaceEventType(currentRaceIndex) == 11) {
                        setRaceStartPhase(2);
                    } else {
                        setRaceStartPhase(3);
                    }
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs;
                if (countdownTimerMs <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(1) || countdownSoundTimerMs < 0) {
                        setRaceStartPhase(raceStartPhase + 1);
                    }
                }
                break;
            case 6:
                countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs;
                if (countdownTimerMs <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(1) || countdownSoundTimerMs < 0) {
                        setRaceStartPhase(raceStartPhase + 1);
                    }
                } else if (!isStartBoostCharging && (GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11))) {
                    if (!isStartBoostCharging) {
                        startScreenShake(5000, 0, 1, 1);
                    }

                    isStartBoostCharging = true;
                }
                break;
            case 7:
                isStartBoostCharging = false;
                pushState(42);
        }

        if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
            if (raceStartPhase < 6) {
                playSoundWithPriority(1, 9, false, 15);
            } else {
                playSoundWithPriority(1, 8, false, 15);
            }
        }

        playerRacer.updateDustEmission(GameEngine.frameDeltaMs);
    }

    private static void drawRaceStart() throws Exception {
        drawRoadScene(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6 && getRaceEventType(currentRaceIndex) != 11) {
            int var1 = raceStartPhase - 3;
            int var2 = menuSprites[61].getAnimationFrameCount(var1);
            int var3 = Math.min(10 - var0, var2 - 1);
            AnimatedSprite sprite = menuSprites[61];
            int var5 = RaceHudLayout.COUNTDOWN_NUMBER_Y;
            int screenCenterX2 = screenCenterX;
            int var7 = var3;
            int var8 = var1;
            Graphics graphics = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics, var8, var7, screenCenterX2, var5, 0, 0, 0);
        }

        if (raceStartPhase == 6 && var0 < 7) {
            AlphaSpriteFrameCache.drawFrame(
                61, 22, GameEngine.FIXED_ONE * (1 + var0), screenCenterX, RaceHudLayout.COUNTDOWN_NUMBER_Y, 0, false, 255 - 51 * (var0 >> 1), true
            );
        }

        drawWeather();
        maybeUpdateHudBanner(GameEngine.frameDeltaMs);
        drawHud();
    }

    private static void resetTimeFormatFlags(boolean var0) {
        useShortThousands = false;
        useColonSeparator = false;
        useShortThousands = false;
        useColonSeparator = false;
    }

    private static void formatThousands(int var0, char var1, boolean var2) {
        numberBuffer.delete(0, numberBuffer.length());
        numberBuffer.append(var0);
        int var3;
        int var4;
        if ((var4 = (var3 = numberBuffer.length()) % 3) == 1 && var2 && var3 <= 4 || var4 == 0) {
            var4 += 3;
        }

        char[] chars = new char[var3];
        numberBuffer.getChars(0, var3, chars, 0);
        numberBuffer.delete(0, numberBuffer.length());

        for (int var6 = 0; var6 < var3; var6++) {
            if (var6 == var4) {
                numberBuffer.append(var1);
                var4 += 3;
            }

            numberBuffer.append(chars[var6]);
        }
    }

    private static void resetCameraMode() {
        cameraMode = 0;
        setCameraMode(cameraMode);
    }

    private static void setCameraMode(int var0) {
        cameraMode = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 150;
            cameraHeight = 256;
            cameraDistanceBehind = 750;
            cameraPresetValue = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            cameraPresetValue = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            cameraPresetValue = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            cameraPresetValue = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = cameraPresetValue;
    }

    static int getCameraMode() {
        return cameraMode;
    }

    private static void initCamera() {
        cameraSegment = playerRacer.segmentIndex;
        cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind;
        if (cameraProgress < 0) {
            cameraProgress += 1024;
            cameraSegment--;
            if (cameraSegment < 0) {
                cameraSegment = cameraSegment + segmentCount;
            }
        }

        cameraYaw = 0;
        previousCameraYaw = 0;
        backgroundYawAccum = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        RaceEntity.steerLean = 0;
        RaceEntity.hitAnimFrame = 0;
        cameraPitch = segmentSlope[cameraSegment];
        if (getRaceEventType(currentRaceIndex) == 10) {
            cameraYaw = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            cameraYaw = cameraYaw + (segmentCurve[playerRacer.segmentIndex] * (1024 - playerRacer.segmentProgress) >> 10);
            cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.tan(cameraYaw) * cameraDistanceBehind);
            RaceEntity.steerLean = -4;
            previousCameraYaw = cameraYaw;
        }

        resetCameraMode();
    }

    private static void updateCameraYaw(int var0) {
        convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
        int var1 = 0;
        if (playerRacer.driftDirection == 0) {
            targetCameraYaw = playerRacer.bodyAngle;
            var1 = MAX_HEADING_ANGLE;
        } else {
            targetCameraYaw = (Math.abs(playerRacer.headingAngle) + driftCameraYaw) * playerRacer.driftDirection;
            var1 = SHARP_CURVE_ANGLE;
        }

        if (playerRacer.segmentIndex != cameraSegment && (playerRacer.segmentIndex > cameraSegment || playerRacer.lap != playerRacer.previousLap)) {
            int segmentIndex = playerRacer.segmentIndex;

            while (segmentIndex != cameraSegment) {
                targetCameraYaw = targetCameraYaw - segmentCurve[segmentIndex];
                if (--segmentIndex < 0) {
                    segmentIndex += segmentCount;
                }
            }
        }

        int var3;
        if ((var3 = targetCameraYaw - cameraYaw) != 0) {
            int var4 = CAMERA_YAW_EASE_TIME[cameraMode];
            int var5 = CAMERA_YAW_MAX_STEP[cameraMode];
            if (var3 * var0 / var4 == 0) {
                cameraYaw = targetCameraYaw;
            } else {
                if (var0 < var4) {
                    var3 = var3 * var0 / var4;
                }

                if (Math.abs(var3) > var5) {
                    var3 = var3 > 0 ? var5 : -var5;
                }

                cameraYaw += var3;
            }
        }

        if (Math.abs(cameraYaw) > var1) {
            cameraYaw = cameraYaw > 0 ? var1 : -var1;
        }
    }

    static void updateCameraFollow(int var0) {
        if (isRaceFinished) {
            setCameraMode(0);
        }

        maybeCameraPreset = cameraPresetValue;
        previousCameraYaw = cameraYaw;
        int maybeSmoothedPlayerValue2 = maybeSmoothedPlayerValue;
        int var2;
        int var3 = Math.max(var2 = var0 * 5, 0);
        int var4 = GameEngine.FIXED_ONE;
        maybeSmoothedPlayerValue = maybeSmoothedPlayerValue2 + (Math.min(var3, var4) * (playerRacer.heightAboveGround - maybeSmoothedPlayerValue) >> DeviceConfig.fixedPointShift)
            >> 1;
        if (!isRaceFinished || getRaceEventType(currentRaceIndex) != 0 && getRaceEventType(currentRaceIndex) != 2) {
            if (playerRacer.speed > 0 || playerRacer.isFallingOffTrack || playerRacer.isRespawning) {
                updateCameraYaw(var0);
                int cameraDistanceBehind2 = cameraDistanceBehind;
                if (maybeBoostCameraLag == 0) {
                    cameraLagAccumulator = 0;
                }

                if (getCameraMode() == 0) {
                    cameraLagAccumulator += var0;
                    if (playerRacer.isAimingBackward) {
                        cameraLagAccumulator += var0 << 1;
                    }

                    int var6 = playerRacer.speed - playerRacer.previousSpeed;
                    if (playerRacer.maybeRearAimTimer > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var6 = -720;
                    }

                    if (playerRacer.maybeRearAimTimer > 0) {
                        playerRacer.maybeRearAimTimer -= var0 << 5;
                        if (playerRacer.maybeRearAimTimer < 0) {
                            playerRacer.maybeRearAimTimer = 0;
                            playerRacer.isAimingBackward = false;
                            playerRacer.rearAimTargetId = -1;
                            maybeBoostCameraLag = 0;
                            cameraLagAccumulator = 0;
                        }
                    }

                    if ((var6 >= 0 || playerRacer.isAimingBackward) && playerRacer.maybeRearAimTimer <= 0) {
                        if (RaceEntity.previousGear >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.isAimingBackward && playerRacer.maybeRearAimTimer == 0) {
                            int var7 = playerRacer.isAimingBackward ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var8 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var9 = playerRacer.gearAccelResistance[RaceEntity.previousGear];
                                int var10;
                                if ((var10 = var7 * cameraLagAccumulator / var9) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var8 = true;
                                        }

                                        int var11;
                                        if ((var11 = lerpFixed(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
                                            maybeBoostCameraLag = var7;
                                        } else {
                                            maybeBoostCameraLag += var11;
                                        }
                                    }
                                } else if (var10 > maybeBoostCameraLag) {
                                    maybeBoostCameraLag = var10;
                                }
                            }

                            if (playerRacer.isAimingBackward && var8) {
                                if (!playerRacer.maybeRearAimFlag) {
                                    RaceEntity.spawnProjectile(3, playerRacer, 1, false);
                                }

                                playerRacer.maybeRearAimFlag = true;
                                playerRacer.consumeTrailingItem(false);
                            }
                        } else {
                            cameraLagAccumulator = 0;
                            if (maybeBoostCameraLag != 0) {
                                int var12;
                                if ((var12 = lerpFixed(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var12;
                                }
                            }
                        }
                    } else {
                        cameraLagAccumulator = 0;
                        int var13;
                        if ((var13 = -CAMERA_LAG_PULL_SCALE * var6 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var13 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = lerpFixed(maybeBoostCameraLag, CAMERA_LAG_MIN, var13);
                    }

                    cameraDistanceBehind2 += maybeBoostCameraLag;
                }

                int var14 = GameEngine.ANGLE_180 + cameraYaw;
                if (playerRacer.segmentIndex != cameraSegment) {
                    int segmentIndex = playerRacer.segmentIndex;

                    while (segmentIndex != cameraSegment) {
                        var14 += segmentCurve[segmentIndex];
                        if (--segmentIndex < 0) {
                            segmentIndex += segmentCount;
                        }
                    }
                }

                moveByHeading(playerRacer.segmentIndex, playerRacer.lateralPosition, playerRacer.segmentProgress, cameraDistanceBehind2, var14, true, false);
                cameraLateral = resultLateral;
                cameraProgress = resultProgress;
                if (cameraSegment != resultSegment) {
                    boolean var16 = false;
                    if (resultSegment > cameraSegment || cameraSegment - resultSegment > segmentCount >> 1) {
                        var16 = true;
                    }

                    for (int var17 = cameraSegment; var17 != resultSegment; previousCameraYaw = previousCameraYaw + segmentCurve[var17]) {
                        if (var16) {
                            var17 = nextSegment(var17);
                        } else {
                            var17 = previousSegment(var17);
                        }

                        cameraYaw = cameraYaw + segmentCurve[var17];
                    }

                    cameraSegment = resultSegment;
                }

                if (playerRacer.offRoadState == 2) {
                    if (cameraSegment == playerRacer.segmentIndex) {
                        if (playerRacer.offRoadSide == 2) {
                            if (cameraLateral > playerRacer.lateralPosition) {
                                cameraLateral = playerRacer.lateralPosition;
                                cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind2;
                                if (cameraProgress < 0) {
                                    cameraProgress = 0;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < playerRacer.lateralPosition) {
                            cameraLateral = playerRacer.lateralPosition;
                            cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind2;
                            if (cameraProgress < 0) {
                                cameraProgress = 0;
                            }

                            cameraYaw = 0;
                        }
                    } else {
                        convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                        int convertedLateral2 = convertedLateral;
                        int convertedProgress2 = convertedProgress;
                        if (playerRacer.offRoadSide == 2) {
                            if (cameraLateral > convertedLateral2) {
                                cameraLateral = convertedLateral2;
                                cameraProgress = convertedProgress2 - cameraDistanceBehind2;
                                convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                                int convertedProgress3 = convertedProgress;
                                if (cameraProgress > convertedProgress3) {
                                    cameraProgress = convertedProgress3 - 1;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < convertedLateral2) {
                            cameraLateral = convertedLateral2;
                            cameraProgress = convertedProgress2 - cameraDistanceBehind2;
                            convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                            int convertedProgress4 = convertedProgress;
                            if (cameraProgress > convertedProgress4) {
                                cameraProgress = convertedProgress4 - 1;
                            }

                            cameraYaw = 0;
                        }
                    }
                }
            }
        } else {
            int var22 = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = RaceEntity.getRoadCenterLateral() - cameraLateral;
            var22 = var22 * roadCenterLateral / roadHalfWidth;
            moveCameraAlongRoad(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var22, true);
        }

        cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void startGridIntro() {
        cameraSegment = segmentCount - 1;
        cameraProgress = 0;
        if (cameraSegment < 0) {
            cameraSegment = cameraSegment + segmentCount;
        }

        cameraYaw = 0;
        previousCameraYaw = 0;
        backgroundYawAccum = 0;
        cameraYawExtra = 0;
        cameraLateral = -Math.abs(playerRacer.lateralPosition);
        RaceEntity.steerLean = 0;
        RaceEntity.hitAnimFrame = 0;
        cameraPitch = segmentSlope[cameraSegment];
        gridIntroPhase = 0;
        gridIntroTimerMs = 0;
        gridIntroPair = 1;
        resetCameraMode();
    }

    private static boolean updateGridIntro(int var0) {
        boolean var1 = false;
        if (gridIntroPhase == 1) {
            gridIntroTimerMs += var0;
            if (gridIntroTimerMs >= GRID_LABEL_TIME) {
                gridIntroPhase = 0;
                gridIntroPair += 2;
                if (gridIntroPair >= racers.length) {
                    var1 = true;
                }
            }
        } else if (gridIntroPhase == 0) {
            int var2 = racers[gridIntroPair].segmentIndex;
            int var3;
            if ((var3 = racers[gridIntroPair].segmentProgress - cameraDistanceBehind) < 0) {
                var3 += 1024;
                if (--var2 < 0) {
                    var2 += segmentCount;
                }
            }

            maybeCameraPreset = cameraPresetValue;
            previousCameraYaw = cameraYaw;
            moveCameraAlongRoad(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var0), 0, false);
            cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
            if (cameraSegment < var2 || cameraSegment == var2 && cameraProgress <= var3) {
                cameraProgress = var3;
                cameraSegment = var2;
                gridIntroTimerMs = 0;
                gridIntroPhase = 1;
            }
        }

        return var1;
    }

    private static void moveCameraAlongRoad(int var0, int var1, boolean var2) {
        moveByHeading(cameraSegment, cameraLateral, cameraProgress, var0, var1, true, false);
        if (var2) {
            cameraLateral = resultLateral;
        }

        cameraProgress = resultProgress;
        if (cameraSegment != resultSegment) {
            boolean var3 = false;
            if (resultSegment > cameraSegment || cameraSegment - resultSegment > segmentCount >> 1) {
                var3 = true;
            }

            for (int var4 = cameraSegment; var4 != resultSegment; previousCameraYaw = previousCameraYaw + segmentCurve[var4]) {
                if (var3) {
                    var4 = nextSegment(var4);
                } else {
                    var4 = previousSegment(var4);
                }
            }

            cameraSegment = resultSegment;
        }

        int var5 = nextSegment(cameraSegment);
        int var6;
        if (segmentCurve[var5] != 0) {
            int var7 = 0;
            if (segmentCurve[var5] > 0) {
                var7 = 1024 + GameEngine.fixedToInt((roadHalfWidth + cameraLateral) * GameEngine.tan(segmentCurve[var5]));
            } else {
                var7 = 1024 + GameEngine.fixedToInt((roadHalfWidth - cameraLateral) * GameEngine.tan(-segmentCurve[var5]));
            }

            var6 = cameraProgress * 1024 / var7;
        } else {
            var6 = cameraProgress;
        }

        cameraYaw = segmentCurve[cameraSegment] * (1024 - var6) / 1024;
    }

    private static void setHudLayout(int var0, int var1) {
        hudLayout = var0;
        hudElementMask = var1;
        maybeSetHudBannerState(0);
        AnimatedSprite sprite = fonts[1];
        String string = GameEngine.getString(30);
        sprite.measureText(string, null);
        lapLabelWidth = AnimatedSprite.textWidth;
    }

    private static void drawRankingPortraits() {
        RaceEntity racer = null;
        int var1 = 0;
        int var2 = 0;

        for (int var3 = 0; var3 < racers.length; var3++) {
            var1 = (racer = racers[var3]).statsIndex;
            var2 = 7 + var3 * ScreenLayout.PORTRAIT_SPACING;
            if (racer.entityKind == 0) {
                var1 = racer.characterType;
            }

            AnimatedSprite sprite = menuSprites[60];
            int var5 = var2;
            int var6 = var1;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var6, var5, 1, 0, 0, 0);
        }
    }

    private static void drawHud() {
        setScreenOffset(0, 0);
        if (maybeHudBannerState != 0) {
            if ((hudElementMask & 1) != 0 && selectedEventCategory != 6) {
                drawRankingPortraits();
                int var0 = 0;
                if (gameState != 42 && gameState != 41) {
                    var0 = positionBadgeYOutsideRace;
                } else {
                    var0 = ScreenLayout.POSITION_BADGE_Y_RACING;
                }

                drawPositionBadge(ScreenLayout.POSITION_BADGE_X, var0);
            }

            if ((hudElementMask & 512) != 0) {
                drawCollectedCounter();
            }

            if ((hudElementMask & 8) != 0 && selectedEventCategory != 6) {
                drawLapCounter(ScreenLayout.LAP_COUNTER_X, ScreenLayout.LAP_COUNTER_Y);
            }

            if ((hudElementMask & 524288) != 0 && selectedEventCategory != 6) {
                drawRingMeter();
            }

            if ((hudElementMask & 64) != 0) {
                drawMedalTimes();
            }

            if ((hudElementMask & 128) != 0) {
                drawMedalScores();
            }

            if ((hudElementMask & 256) != 0) {
                drawEventTimerBox8();
            }

            if ((hudElementMask & 1024) != 0) {
                drawEventTimerBox7();
            }

            if ((hudElementMask & 2048) != 0) {
                drawBestAndCurrentTime(hudBestValue, timeAttackTime);
            }

            if ((hudElementMask & 4096) != 0) {
                drawDriftScore();
            }

            if ((hudElementMask & 131072) != 0) {
                drawStopAndGoLight();
                drawBestAndCurrentTime(hudBestValue, stopAndGoTime);
            }

            if ((hudElementMask & 262144) != 0) {
                drawLastButNotLeastScore();
            }

            if ((hudElementMask & 8192) != 0) {
                drawEventTimerBox9();
            }

            if ((hudElementMask & 65536) != 0) {
                drawCheckpointSplits();
            }

            if ((hudElementMask & 1048576) != 0) {
                drawItemBox();
            }
        }
    }

    private static void drawItemBox() {
        int heldItem = playerRacer.heldItem;
        int heldItem2 = playerRacer.heldItem;
        int lastUsedItem = playerRacer.lastUsedItem;
        boolean var3 = selectedEventCategory != 6;
        int var4 = RaceHudLayout.ITEM_BOX_Y;
        if (heldItem != -1) {
            AnimatedSprite sprite = menuSprites[25];
            int var6 = var4;
            int var7 = RaceHudLayout.ITEM_BOX_X;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 18, var7, var6, 0, 0, 0);
            if (heldItem2 == 8) {
                heldItem2 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
            }

            sprite = menuSprites[25];
            int var9 = var4;
            int var10 = RaceHudLayout.ITEM_BOX_X;
            int var11 = heldItem2;
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, var11, var10, var9, 0, 0, 0);
            if (playerRacer.itemRouletteTimer <= 0 && var3) {
                fonts[1].setCurrentPalette(0);
                sprite = fonts[1];
                Graphics graphics3 = GameEngine.graphics;
                String string = GameEngine.getString(82 + heldItem);
                int var15 = ScreenLayout.LAP_COUNTER_X + 35;
                int var16 = ScreenLayout.LAP_COUNTER_Y + 22;
                int var17 = var15;
                String text = string;
                Graphics g = graphics3;
                sprite.drawString(g, text, var17, var16, 24, true);
            }
        } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
            heldItem2 = lastUsedItem;
            AnimatedSprite sprite2 = menuSprites[25];
            int var21 = var4;
            int var22 = RaceHudLayout.ITEM_BOX_X;
            Graphics graphics4 = GameEngine.graphics;
            sprite2.drawFrame(graphics4, 18, var22, var21, 0, 0, 0);
            if ((menuAnimationFrame & 1) == 1) {
                if (heldItem2 == 8) {
                    heldItem2 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                }

                sprite2 = menuSprites[25];
                int var24 = var4;
                int var25 = RaceHudLayout.ITEM_BOX_X;
                int var26 = heldItem2;
                Graphics graphics5 = GameEngine.graphics;
                sprite2.drawFrame(graphics5, var26, var25, var24, 0, 0, 0);
                if (var3) {
                    fonts[1].setCurrentPalette(0);
                    sprite2 = fonts[1];
                    Graphics graphics6 = GameEngine.graphics;
                    String string2 = GameEngine.getString(82 + lastUsedItem);
                    int var30 = ScreenLayout.LAP_COUNTER_X + 35;
                    int var31 = ScreenLayout.LAP_COUNTER_Y + 22;
                    int var32 = var30;
                    String text2 = string2;
                    Graphics g2 = graphics6;
                    sprite2.drawString(g2, text2, var32, var31, 24, true);
                }
            }

            playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
        }

        if (playerRacer.trailingItemKind != -1 && var3) {
            byte var35 = 82;
            switch (playerRacer.trailingItemKind) {
                case 3:
                    var35 = 82;
                    break;
                case 4:
                    var35 = 85;
                    break;
                case 5:
                    var35 = 88;
            }

            fonts[1].setCurrentPalette(0);
            AnimatedSprite sprite3 = fonts[1];
            Graphics graphics7 = GameEngine.graphics;
            String string3 = GameEngine.getString(var35);
            int var39 = ScreenLayout.LAP_COUNTER_X + 35;
            int var40 = ScreenLayout.LAP_COUNTER_Y + 22;
            int var41 = var39;
            String text3 = string3;
            Graphics g3 = graphics7;
            sprite3.drawString(g3, text3, var41, var40, 24, true);
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        int var5 = var1 + var2;
        int var6 = var4;
        int var7 = var3;
        int var8 = var5;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, var8, var7, var6, 0, 0, 0);
        sprite.getFrameBounds(spriteBoundsScratch, var5, 0, 0, 0);
        int var10;
        int var11;
        return Math.abs(var10 = spriteBoundsScratch[0]) + Math.abs(var11 = spriteBoundsScratch[2]);
    }

    private static boolean isHudBannerState(int var0) {
        return var0 == maybeHudBannerState;
    }

    private static void maybeSetHudBannerState(int var0) {
        switch (var0) {
            case 0:
            case 1:
                hudBannerPercent = 100;
                hudBannerTimerMs = 800;
                break;
            case 2:
                hudBannerPercent = 0;
                hudBannerTimerMs = 0;
        }

        maybeHudBannerState = var0;
    }

    private static void maybeUpdateHudBanner(int var0) {
        if (playerRacer.segmentIndex != lastPlayerSegment) {
            lastPlayerSegment = playerRacer.segmentIndex;
        }

        switch (maybeHudBannerState) {
            case 1:
                hudBannerTimerMs -= var0;
                hudBannerPercent = 100 * hudBannerTimerMs / 800;
                if (hudBannerTimerMs <= 0) {
                    hudBannerTimerMs = 0;
                    maybeSetHudBannerState(2);
                    return;
                }
                break;
            case 2:
                if ((hudElementMask & 4) != 0) {
                    updateTimerBlink(var0);
                }
        }
    }

    private static void readEventShortList(int var0, int var1, int var2) {
        if (eventShortLists == null) {
            eventShortLists = new short[6][][];
        }

        if (eventShortLists[var1] == null) {
            eventShortLists[var1] = new short[var0][];
        }

        int var3;
        if ((var3 = readSignedShort()) > 0) {
            eventShortLists[var1][var2] = new short[var3];

            for (int var4 = 0; var4 < var3; var4++) {
                eventShortLists[var1][var2][var4] = (short)readSignedShort();
            }
        }
    }

    private static void maybeResetEventObjectProgress() {
        if (eventShortLists != null
            && eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] != null
            && eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length > 0) {
            if (checkpointTimes != null
                && checkpointTimes.length == eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length * 3) {
                for (int var0 = 0; var0 < checkpointTimes.length; var0++) {
                    checkpointTimes[var0] = 0;
                }
            } else {
                checkpointTimes = null;
                checkpointTimes = new int[eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length * 3];
            }
        }

        checkpointTimePopup = -1;
        checkpointDiffPopup = -1;
        checkpointTimePopupFrames = 0;
        checkpointDiffPopupFrames = 0;
    }

    static final int findCheckpointIndex(int var0, int var1) {
        if (eventShortLists == null || eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] == null) {
            return -1;
        }

        if (var1 >= 1 && var1 <= lapCount) {
            var0 += (var1 - 1) * segmentCount;
            int var2 = eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length - 1;
            int var3 = 0;
            int var4 = var2;
            int var5 = -1;

            while (var3 <= var4) {
                int var6 = var3 + (var4 - var3 >> 1);
                short var7;
                if ((var7 = eventShortLists[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var6]) == var0) {
                    var5 = var6;
                    break;
                }

                if (var0 > var7) {
                    var3 = var6 + 1;
                } else {
                    var4 = var6 - 1;
                }
            }

            return var5;
        } else {
            return -1;
        }
    }

    static final void recordCheckpointTime(int var0, int var1, boolean var2) {
        if (checkpointTimes != null) {
            int var3 = var0 * 3;
            if (checkpointTimes[var3] == 0) {
                checkpointTimes[var3] = var1;
                if (var2) {
                    checkpointTimes[var3 + 2] = 1;
                    checkpointTimePopup = var3;
                    checkpointTimePopupFrames = 0;
                } else {
                    checkpointTimes[var3 + 2] = -1;
                }
            } else if (!var2 && checkpointTimes[var3 + 2] == 1 && checkpointTimes[var3 + 1] == 0 || var2 && checkpointTimes[var3 + 2] != 1) {
                checkpointTimes[var3 + 1] = var1;
                if (var2) {
                    checkpointTimePopup = var3 + 1;
                    checkpointTimePopupFrames = 0;
                }

                checkpointDiffPopup = var3;
                checkpointDiffPopupFrames = 0;
            }
        }
    }

    private static void drawCheckpointSplits() {
        if (checkpointTimePopup >= 0) {
            int var0 = 0;
            formatTime(var0 = checkpointTimes[checkpointTimePopup], true, true, false);
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String text = numberBuffer.toString();
            Graphics g = graphics;
            sprite.drawString(g, text, 145, 110, 24, true);
            if (++checkpointTimePopupFrames > 50) {
                checkpointTimePopupFrames = 0;
                checkpointTimePopup = -1;
            }
        }

        if (checkpointDiffPopup >= 0) {
            int var5 = checkpointTimes[checkpointDiffPopup + 1] - checkpointTimes[checkpointDiffPopup];
            if (checkpointTimes[checkpointDiffPopup + 2] > 0) {
                var5 = -var5;
                fonts[1].setCurrentPalette(2);
            } else {
                fonts[1].setCurrentPalette(0);
            }

            formatTime(var5, true, true, true);
            AnimatedSprite sprite2 = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            Graphics g2 = graphics2;
            sprite2.drawString(g2, text2, 145, 130, 24, true);
            if (++checkpointDiffPopupFrames > 50) {
                checkpointDiffPopupFrames = 0;
                checkpointDiffPopup = -1;
            }
        }
    }

    private static void loadMiniMap() {
        int var0 = 0 + getRaceTrackIndex(currentRaceIndex) - 0;

        try {
            GameEngine.openPack("/7");
            byte[] bytes = GameEngine.readPackEntry(var0);
            GameEngine.closePackStream();
            DataInputStream in;
            miniMapPointCount = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort();
            miniMapPoints = new short[miniMapPointCount * 3];

            for (int var3 = 0; var3 < miniMapPointCount; var3++) {
                miniMapPoints[var3 * 3 + 0] = in.readShort();
                miniMapPoints[var3 * 3 + 1] = in.readByte();
                miniMapPoints[var3 * 3 + 2] = in.readByte();
            }
        } catch (Exception e) {
            new StringBuffer().append("loadMiniMap: ").append(e);
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= miniMapPoints[(miniMapPointCount - 1) * 3 + 0]) {
            return miniMapPointCount - 1;
        }

        if (miniMapPoints[var1 * 3 + 0] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= miniMapPointCount) {
                var1 = 0;
            }
        } while ((var2 = miniMapPoints[var1 * 3 + 0]) <= var0);

        return var1 == 0 ? miniMapPointCount - 1 : var1 - 1;
    }

    private static void drawLapCounter(int var0, int var1) {
        int lap = playerRacer.lap;
        if (playerRacer.lap == 0) {
            lap = 1;
        } else if (playerRacer.lap > lapCount) {
            lap = lapCount;
        }

        AnimatedSprite sprite = menuSprites[11];
        int var4 = lap - 1;
        int var5 = var1;
        int var6 = var0;
        int var7 = var4;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, var7, var6, var5, 0, 0, 0);
        int var9 = 16777215;
        GameEngine.graphics.setColor(var9);
        GameEngine.fillRect(GameEngine.graphics, var0 - 10 - lapLabelWidth - 8, var1 - 15, lapLabelWidth + 8, 18);
        GameEngine.fillRect(GameEngine.graphics, var0 + 10, var1 - 15, 24, 18);
        GameEngine.fillGradientRect(var0 - 10 - lapLabelWidth - 8 + 2, var1 - 15 + 2, lapLabelWidth + 8 - 4, 14, 10271218, 2712751, 32);
        GameEngine.fillGradientRect(var0 + 10 + 2, var1 - 15 + 2, 20, 14, 10271218, 2712751, 32);
        fonts[1].setCurrentPalette(1);
        sprite = fonts[1];
        Graphics graphics2 = GameEngine.graphics;
        String string = GameEngine.getString(30);
        int var12 = var0 - 10 - lapLabelWidth - 8 + 4;
        int var13 = var1 - 15 + 4;
        int var14 = var12;
        String text = string;
        Graphics g = graphics2;
        sprite.drawString(g, text, var14, var13, 20, true);
        sprite = fonts[1];
        String text2 = "/" + lapCount;
        var12 = var0 + 10 + 4;
        int var18 = var1 - 15 + 4;
        int var19 = var12;
        String text3 = text2;
        Graphics graphics3 = GameEngine.graphics;
        sprite.drawString(graphics3, text3, var19, var18, 20, true);
    }

    private static void drawPositionBadge(int var0, int var1) {
        AnimatedSprite sprite = menuSprites[11];
        int var3 = var0 - 2;
        int var4 = var1;
        int var5 = var3;
        int racePosition = playerRacer.racePosition;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, racePosition, var5, var4, 0, 0, 0);
        sprite = menuSprites[14];
        int var8 = playerRacer.racePosition + 17;
        int var9 = var1;
        int var10 = var0;
        int var11 = var8;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, var11, var10, var9, 0, 0, 0);
    }

    private static void drawCollectedCounter() {
        fonts[1].setCurrentPalette(0);
        AnimatedSprite sprite = fonts[1];
        String string = GameEngine.getString(45);
        sprite.measureText(string, null);
        sprite = fonts[1];
        Graphics graphics = GameEngine.graphics;
        String string2 = GameEngine.getString(45);
        int var4 = 173 - AnimatedSprite.textWidth;
        String text = string2;
        Graphics g = graphics;
        sprite.drawString(g, text, var4, 6, 20, true);
        GameEngine.graphics.setColor(16777215);
        GameEngine.graphics.fillRect(133, 25, 40, 36);
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(135, 27, 36, 32);
        numberBuffer.delete(0, numberBuffer.length());
        numberBuffer.append(playerRacer.ringCount);
        numberBuffer.append("/");
        numberBuffer.append(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1]);
        fonts[1].setCurrentPalette(0);
        sprite = fonts[1];
        graphics = GameEngine.graphics;
        String text2 = numberBuffer.toString();
        Graphics g2 = graphics;
        sprite.drawString(g2, text2, 153, 43, 3, true);
    }

    private static void drawRingMeter() {
        int var0 = RaceHudLayout.RING_METER_Y_DEFAULT;
        if (gameState == 42 || gameState == 41 || gameState == 33) {
            var0 = RaceHudLayout.RING_METER_Y_RACING;
            if (gameState == 33) {
                var0 = RaceHudLayout.RING_METER_Y_DEFAULT;
            }
        }

        if (displayedRingCount != playerRacer.ringCount) {
            displayedRingCount = displayedRingCount + (playerRacer.ringCount - displayedRingCount > 0 ? 1 : -1);
        }

        AnimatedSprite sprite = menuSprites[11];
        int var2 = var0 + 18;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 6, 16, var2, 0, 0, 0);
        int var4 = var0 + 18;
        int var5 = displayedRingCount * 50 / 10;
        int var6 = var4;
        GameEngine.setClip(GameEngine.graphics, 16, var6, var5, 10);
        sprite = menuSprites[11];
        int var7 = var0 + 18;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 7, 16, var7, 0, 0, 0);
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
        sprite = menuSprites[29];
        int var11 = var0;
        Graphics graphics3 = GameEngine.graphics;
        sprite.drawFrame(graphics3, 17, 16, var11, 0, 0, 0);
        fonts[1].setCurrentPalette(0);
        sprite = fonts[1];
        String text = "X " + playerRacer.ringCount;
        int var14 = var0 + 6;
        String text2 = text;
        Graphics graphics4 = GameEngine.graphics;
        sprite.drawString(graphics4, text2, 36, var14, 20, true);
    }

    static RaceEntity findRacerByPosition(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racePosition == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void updateTimerBlink(int var0) {
        if (maybeLapTimeDisplayTimer > 0) {
            maybeLapTimeDisplayTimer -= var0;
            if (lapTimeBlinkTimer > 0) {
                lapTimeBlinkTimer -= var0;
                return;
            }

            isTimerRunning = !isTimerRunning;
            lapTimeBlinkTimer = RaceHudLayout.TIMER_BLINK_PERIOD;
        }
    }

    private static void drawMedalTimes() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = 0 + var0;
            int var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH;
            int var4 = RaceHudLayout.MEDAL_ICON_X;
            int var5 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var5, var4, var3, 0, 0, 0);
            formatTime(milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]), true, true, false);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            int var9 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET + 70;
            int var10 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH + 2;
            int var11 = var9;
            String text2 = text;
            Graphics g = graphics2;
            sprite.drawString(g, text2, var11, var10, 24, true);
        }
    }

    private static void drawMedalScores() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = 0 + var0;
            int var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH;
            int var4 = RaceHudLayout.MEDAL_ICON_X;
            int var5 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var5, var4, var3, 0, 0, 0);
            char string = GameEngine.getString(81).toCharArray()[0];
            fonts[1].setCurrentPalette(1);
            formatThousands(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0], string, useShortThousands);
            sprite = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            int var10 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET + 50;
            int var11 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH + 2;
            int var12 = var10;
            String text2 = text;
            Graphics g = graphics2;
            sprite.drawString(g, text2, var12, var11, 24, true);
        }
    }

    private static void drawEventTimerBox8() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            int var1 = RaceHudLayout.TIMER_BOX_Y;
            int var2 = RaceHudLayout.TIMER_BOX_X;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, var2, var1, 0, 0, 0);
            formatTime(eventTimerEvent8, true, true, false);
            String text;
            int var5 = (text = numberBuffer.toString()).indexOf(46);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var5);
            int var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
            int var9 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var10 = var8;
            String text3 = text2;
            Graphics g = graphics2;
            sprite.drawString(g, text3, var10, var9, 20, true);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            graphics2 = GameEngine.graphics;
            text2 = text.substring(var5);
            var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
            int var13 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var14 = var8;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.drawString(g2, text4, var14, var13, 20, true);
        }
    }

    private static void drawEventTimerBox7() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            int var1 = RaceHudLayout.TIMER_BOX_Y;
            int var2 = RaceHudLayout.TIMER_BOX_X;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, var2, var1, 0, 0, 0);
            formatTime(maybeEventTimerEvent7, true, true, false);
            String text;
            int var5 = (text = numberBuffer.toString()).indexOf(46);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var5 + 1);
            int var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
            int var9 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var10 = var8;
            String text3 = text2;
            Graphics g = graphics2;
            sprite.drawString(g, text3, var10, var9, 20, true);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            graphics2 = GameEngine.graphics;
            text2 = text.substring(var5 + 1);
            var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
            int var13 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var14 = var8;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.drawString(g2, text4, var14, var13, 20, true);
        }
    }

    private static void drawBestAndCurrentTime(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(46);
            int var5 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET - 5;
            int var6 = RaceHudLayout.MEDAL_ROW_TOP;
            int var7 = var5;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var7, var6, 24, true);
            formatTime(var0, true, true, false);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            graphics = GameEngine.graphics;
            string = numberBuffer.toString();
            var5 = DeviceConfig.screenWidth - 5;
            int var10 = RaceHudLayout.MEDAL_ROW_TOP;
            int var11 = var5;
            String text2 = string;
            Graphics g2 = graphics;
            sprite.drawString(g2, text2, var11, var10, 24, true);
            sprite = fonts[1];
            graphics = GameEngine.graphics;
            string = GameEngine.getString(47);
            var5 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET - 5;
            int var14 = RaceHudLayout.MEDAL_ROW_TOP + RaceHudLayout.MEDAL_ROW_PITCH;
            int var15 = var5;
            String text3 = string;
            Graphics g3 = graphics;
            sprite.drawString(g3, text3, var15, var14, 24, true);
            formatTime(var1, true, true, false);
            String text4 = numberBuffer.toString();
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            var5 = DeviceConfig.screenWidth - 5;
            int var19 = RaceHudLayout.MEDAL_ROW_TOP + RaceHudLayout.MEDAL_ROW_PITCH;
            int var20 = var5;
            String text5 = text4;
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawString(graphics2, text5, var20, var19, 24, true);
        }
    }

    private static void drawDriftScore() {
        if (gameState == 42) {
            char var0 = '\u0000';
            var0 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(driftScore, var0, useShortThousands);
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite = fonts[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(48) + numberBuffer.toString();
            int var4 = DeviceConfig.screenWidth >> 1;
            int var5 = DeviceConfig.screenHeight >> 1;
            int var6 = var4;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var6, var5, 17, true);
        }
    }

    private static void drawStopAndGoLight() {
        if (gameState == 42) {
            if (isStopAndGoPenaltyActive) {
                GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }

            AnimatedSprite sprite = menuSprites[36];
            int var1 = RaceHudLayout.TRAFFIC_LIGHT_X;
            int stopAndGoLightFrame2 = stopAndGoLightFrame;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, stopAndGoLightFrame2, var1, 50, 0, 0, 0);
        }
    }

    private static void drawLastButNotLeastScore() {
        if (gameState == 42) {
            char var0 = '\u0000';
            var0 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(lastButNotLeastScore, var0, useShortThousands);
            String string = GameEngine.getString(48) + numberBuffer.toString();
            fonts[1].setCurrentPalette(1);
            AnimatedSprite sprite = fonts[1];
            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight >> 1;
            int var5 = var3;
            String text = string;
            Graphics graphics = GameEngine.graphics;
            sprite.drawString(graphics, text, var5, var4, 17, true);
        }
    }

    private static void drawEventTimerBox9() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            int var1 = RaceHudLayout.TIMER_BOX_Y;
            int var2 = RaceHudLayout.TIMER_BOX_X;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, var2, var1, 0, 0, 0);
            formatTime(maybeEventTimerEvent9, true, true, false);
            String text;
            int var5 = (text = numberBuffer.toString()).indexOf(46);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var5 + 1);
            int var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
            int var9 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var10 = var8;
            String text3 = text2;
            Graphics g = graphics2;
            sprite.drawString(g, text3, var10, var9, 20, true);
            fonts[1].setCurrentPalette(1);
            sprite = fonts[1];
            graphics2 = GameEngine.graphics;
            text2 = text.substring(var5 + 1);
            var8 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
            int var13 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
            int var14 = var8;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.drawString(g2, text4, var14, var13, 20, true);
        }
    }

    private static void initTrackHazard(int var0) {
        hazardAnimationId = -1;
        movingHazardSpeedA = 20;
        movingHazardSpeedB = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                hazardAnimationId = 2;
                movingHazardObjectType = 6;
                break;
            case 1:
                hazardAnimationId = 5;
                movingHazardObjectType = 6;
                break;
            case 2:
                hazardAnimationId = 4;
                movingHazardObjectType = 6;
                break;
            case 3:
                hazardAnimationId = 3;
                movingHazardObjectType = 6;
                hazardEffectAnimators = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    AlphaSpriteFrameCache.prepareAnimation(24, 8 + var2, 1);
                    hazardEffectAnimators[var2] = new AlphaSpriteAnimator(false);
                    hazardEffectAnimators[var2].start(24, 8 + var2, 1000, 0);
                }

                movingHazardSpeedA >>= 1;
                movingHazardSpeedB >>= 1;
                break;
            case 4:
                hazardAnimationId = 6;
                movingHazardObjectType = 6;
                break;
            case 5:
                hazardAnimationId = 13;
                movingHazardObjectType = 6;
                var1 = 7000;
                break;
            default:
                hazardAnimationId = -1;
                movingHazardObjectType = 6;
        }

        movingHazardLateralB = roadHalfWidth;
        movingHazardLateralA = -roadHalfWidth;
        if (hazardAnimationId >= 0) {
            SpriteFrameCache.prepareAnimation(24, hazardAnimationId, 5);
            movingHazardAnimator = new SpriteAnimator(false);
            movingHazardAnimator.start(24, hazardAnimationId, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        SpriteFrameCache.releaseAnimation(24, hazardAnimationId);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            AlphaSpriteFrameCache.releaseCachedAnimation(24, 8 + var0);
        }

        hazardEffectAnimators = null;
    }

    private static void loadBoostPadImages() {
        if (boostPadImages == null) {
            boostPadImages = new Image[3];
        }

        if (boostPadPixels == null) {
            boostPadPixels = new int[3][];
        }

        try {
            boostPadImages[0] = loadImageFromPack(1);
            boostPadImages[1] = loadImageFromPack(2);
            boostPadImages[2] = loadImageFromPack(0);
        } catch (Exception e) {
        }
    }

    private static void convertBoostPadImages() {
        for (int var0 = 0; var0 < 3; var0++) {
            if (boostPadImages[var0] == null) {
                return;
            }

            int var1 = boostPadImages[var0].getWidth();
            int var2 = boostPadImages[var0].getHeight();
            boostPadPixels[var0] = new int[var1 * var2];
            getImageRgb(boostPadImages[var0], boostPadPixels[var0], 0, var1, 0, 0, var1, var2);

            for (int var3 = 0; var3 < boostPadPixels[var0].length; var3++) {
                if ((boostPadPixels[var0][var3] & 16777215) == 16711935) {
                    boostPadPixels[var0][var3] = boostPadPixels[var0][var3] & 16777215;
                }
            }

            boostPadImages[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    private static void drawBoostPad(int var0, int var1, boolean var2) {
        int laneWidth2 = laneWidth;
        short var4 = 1024;
        if (var2) {
            laneWidth2 <<= 1;
            var4 = 2048;
        }

        int var5 = slotCameraX[var1];
        int var6 = slotCameraX[var1 + 1];
        int var7 = slotCameraDepth[var1];
        int var8 = slotCameraDepth[var1 + 1];
        int var9 = maybeSlotCameraY[var1];
        int var10 = maybeSlotCameraY[var1 + 1];
        int var11 = var5 - var6 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var12 = var7 - var8 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var13 = var9 - var10 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var14 = var5;
        int var15 = var7;
        int var16 = var9;
        int var17 = var7 - (var12 * 80 >> DeviceConfig.fixedPointShift);
        int var18 = var5 - (var11 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var19 = var7 - (var12 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var20 = var9 - (var13 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var21 = var7 - (var12 * var4 >> DeviceConfig.fixedPointShift);
        int var22 = laneWidth2 >> 1;
        int var23 = var0 - var22 + var18;
        int var24 = var0 + var22 + var18;
        int var25 = var0 - var22 + var14;
        int var26 = var0 + var22 + var14;
        int var27 = 0;
        if (var21 > 200 && var15 != 0 && var19 != 0 && var17 != 0) {
            int var28 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var15;
            int var29 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var19;
            var23 = screenCenterX + (var23 * var29 >> DeviceConfig.fixedPointShift);
            var24 = screenCenterX + (var24 * var29 >> DeviceConfig.fixedPointShift);
            var25 = screenCenterX + (var25 * var28 >> DeviceConfig.fixedPointShift);
            var26 = screenCenterX + (var26 * var28 >> DeviceConfig.fixedPointShift);
            var27 = CameraHorizonPresets.MODE0_VALUE - (var16 * var28 >> DeviceConfig.fixedPointShift);
            int var30 = CameraHorizonPresets.MODE0_VALUE - (var20 * var29 >> DeviceConfig.fixedPointShift);
            if (var2) {
                maybeDrawBackgroundImageSpan(boostPadPixels[2], 0, var30, var27, var23, var24, var25, var26, 0, 0, 0, -1);
                return;
            }

            int var31 = raceFrameCount >> 4 & 1;
            var31 = Math.max(0, Math.min(var31, 1));
            maybeDrawBackgroundImageSpan(boostPadPixels[var31], 0, var30, var27, var23, var24, var25, var26, 0, 0, 0, -1);
        }
    }

    private static void createHazeGradientImage(int var0, int var1, int var2) {
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        hazeGradientImage = null;
        if (getRaceTrackIndex(var0) == 3 || getRaceTrackIndex(var0) == 5) {
            int[] ints = new int[var1 * var2];

            for (int var4 = 0; var4 < var1; var4++) {
                for (int var5 = 0; var5 < var2; var5++) {
                    int var6 = lerpFixed(0, 170, GameEngine.FIXED_ONE * var5 / var2);
                    int var7 = var1 * var5 + var4;
                    ints[var7] = 16777215;
                    ints[var7] |= var6 << 24;
                }
            }

            hazeGradientImage = Image.createRGBImage(ints, var1, var2, true);
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void drawVehicleStats(int var0, int var1) {
        fonts[1].setCurrentPalette(1);
        AnimatedSprite sprite = fonts[1];
        Graphics graphics = GameEngine.graphics;
        String string = GameEngine.getString(189);
        int var5 = var0 + 20;
        int var6 = var1;
        int var7 = var5;
        String text = string;
        Graphics g = graphics;
        sprite.drawString(g, text, var7, var6, 40, true);
        sprite = fonts[1];
        graphics = GameEngine.graphics;
        string = GameEngine.getString(187);
        var5 = var0 + 20;
        int var10 = var1 + 20;
        int var11 = var5;
        String text2 = string;
        Graphics g2 = graphics;
        sprite.drawString(g2, text2, var11, var10, 40, true);
        sprite = fonts[1];
        graphics = GameEngine.graphics;
        string = GameEngine.getString(188);
        var5 = var0 + 20;
        int var14 = var1 + 40;
        int var15 = var5;
        String text3 = string;
        Graphics g3 = graphics;
        sprite.drawString(g3, text3, var15, var14, 40, true);
        int var18 = var0 - 20;
        int var19 = var1 + 3;
        int var20 = displayedVehicle * 3;
        int var21 = vehicleStats[var20] * 37 / 9 * (300 - carouselOffset) / 300;
        int var22 = vehicleStats[var20 + 1] * 37 / 9 * (300 - carouselOffset) / 300;
        int var23 = vehicleStats[var20 + 2] * 37 / 9 * (300 - carouselOffset) / 300;
        sprite = menuSprites[7];
        int var24 = var19;
        int var25 = var18;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 2, var25, var24, 0, 0, 0);
        sprite = menuSprites[7];
        int var27 = var19 + 20;
        int var28 = var18;
        Graphics graphics3 = GameEngine.graphics;
        sprite.drawFrame(graphics3, 2, var28, var27, 0, 0, 0);
        sprite = menuSprites[7];
        int var30 = var19 + 40;
        int var31 = var18;
        Graphics graphics4 = GameEngine.graphics;
        sprite.drawFrame(graphics4, 2, var31, var30, 0, 0, 0);
        GameEngine.graphics.setClip(var18, var19, var21, 12);
        sprite = menuSprites[7];
        int var33 = 3 + (vehicleStats[var20] >= 5 ? 1 : 0);
        int var34 = var19;
        int var35 = var18;
        int var36 = var33;
        Graphics graphics5 = GameEngine.graphics;
        sprite.drawFrame(graphics5, var36, var35, var34, 0, 0, 0);
        GameEngine.graphics.setClip(var18, var19 + 20, var22, 12);
        sprite = menuSprites[7];
        int var38 = 3 + (vehicleStats[var20 + 1] >= 5 ? 1 : 0);
        int var39 = var19 + 20;
        int var40 = var18;
        int var41 = var38;
        Graphics graphics6 = GameEngine.graphics;
        sprite.drawFrame(graphics6, var41, var40, var39, 0, 0, 0);
        GameEngine.graphics.setClip(var18, var19 + 40, var23, 12);
        sprite = menuSprites[7];
        int var43 = 3 + (vehicleStats[var20 + 2] >= 5 ? 1 : 0);
        int var44 = var19 + 40;
        int var45 = var18;
        int var46 = var43;
        Graphics graphics7 = GameEngine.graphics;
        sprite.drawFrame(graphics7, var46, var45, var44, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite = menuSprites[7];
        int var48 = var18 + var21;
        int var49 = var19;
        int var50 = var48;
        Graphics graphics8 = GameEngine.graphics;
        sprite.drawFrame(graphics8, 5, var50, var49, 0, 0, 0);
        sprite = menuSprites[7];
        int var52 = var18 + var22;
        int var53 = var19 + 20;
        int var54 = var52;
        Graphics graphics9 = GameEngine.graphics;
        sprite.drawFrame(graphics9, 5, var54, var53, 0, 0, 0);
        sprite = menuSprites[7];
        int var56 = var18 + var23;
        int var57 = var19 + 40;
        int var58 = var56;
        Graphics graphics10 = GameEngine.graphics;
        sprite.drawFrame(graphics10, 5, var58, var57, 0, 0, 0);
    }

    private static void drawWeatherType2(Graphics g) {
        int var1 = DeviceConfig.screenWidth >> 1;
        int var2 = (DeviceConfig.screenHeight << 2) / 9;
        int var3;
        int var4 = Math.min(var3 = playerRacer.speed / rainSpeedStep, 6);

        for (int var5 = 0; var5 < rainSplashCount; var5++) {
            int var6 = var5 % 14;
            if (rainSplashFrame[var5] >= 0 && rainSplashFrame[var5] < rainSplashAnimationLength[rainSplashAnimation[var5]]) {
                byte var7 = 0;
                if (var6 < 7) {
                    var7 = 1;
                }

                AnimatedSprite sprite = menuSprites[57];
                int var9 = rainSplashAnimation[var5];
                int var10 = rainSplashFrame[var5];
                int var11 = rainSplashY[var5];
                byte var12 = var7;
                int var13 = var11;
                int var14 = var10;
                int var15 = var9;
                Graphics g2 = g;
                sprite.drawAnimationFrame(g2, var15, var14, var13, 0, var12, 0, 0);
            } else if (rainSplashFrame[var5] == rainSplashAnimationLength[rainSplashAnimation[var5]]) {
                rainSplashFrame[var5] = 0;
                rainSplashAnimation[var5] = RainConstants.RAIN_SPLASH_FRAME_TABLE[var4 * 14 + var6];
            }

            rainSplashFrame[var5]++;
        }

        int var17;
        int var18 = (var17 = playerRacer.speed * 100 / playerRacer.getTopSpeed()) / 20;

        for (int var19 = 0; var19 < rainDropCount; var19++) {
            if (rainDropLife[var19] >= 0) {
                int var20 = rainDropKind[var19] == 1 ? 0 : 17 - rainDropLife[var19];
                AnimatedSprite sprite2 = menuSprites[56];
                byte var22 = rainDropKind[var19];
                short var23 = rainDropX[var19];
                short var24 = rainDropY[var19];
                byte var25 = rainDropCorner[var19];
                short var26 = var24;
                short var27 = var23;
                int var28 = var20;
                byte var29 = var22;
                Graphics g3 = g;
                sprite2.drawAnimationFrame(g3, var29, var28, var27, var26, var25, 0, 0);
                rainDropLife[var19] = (byte)(rainDropLife[var19] - (var18 + 1));
                if (rainDropLife[var19] < 0) {
                    activeRainDrops--;
                }
            }
        }

        int var31;
        for (int i = Math.max(var31 = var18 * 5, 1); i > 0; i--) {
            int var33 = GameEngine.randomRange(0, rainDropCount);
            if (rainDropLife[var33] < 0 && activeRainDrops < rainDropCount) {
                rainDropLife[var33] = 17;
                rainDropX[var33] = (short)GameEngine.randomRange(viewLeft, viewLeft + viewWidth);
                rainDropY[var33] = (short)GameEngine.randomRange(viewTop, viewTop + viewHeight);
                if (var17 < 15) {
                    rainDropKind[var33] = (byte)GameEngine.randomRange(0, 2);
                    rainDropCorner[var33] = 0;
                } else {
                    if (rainDropY[var33] < RainConstants.RAIN_EDGE_BAND_Y || rainDropY[var33] > DeviceConfig.screenHeight - RainConstants.RAIN_EDGE_BAND_Y) {
                        rainDropKind[var33] = 2;
                    } else if (rainDropX[var33] >= RainConstants.RAIN_EDGE_BAND_X
                        && rainDropX[var33] <= DeviceConfig.screenWidth - RainConstants.RAIN_EDGE_BAND_X) {
                        rainDropKind[var33] = 1;
                    } else {
                        rainDropKind[var33] = 3;
                    }

                    rainDropCorner[var33] = 0;
                    if (rainDropX[var33] < var1 && rainDropY[var33] < var2) {
                        rainDropCorner[var33] = 3;
                    } else if (rainDropX[var33] > var1 && rainDropY[var33] < var2) {
                        rainDropCorner[var33] = 2;
                    } else if (rainDropX[var33] < var1 && rainDropY[var33] > var2) {
                        rainDropCorner[var33] = 1;
                    }
                }

                activeRainDrops++;
            }
        }
    }

    private static void initWeatherType2() {
        if (rainDropX == null) {
            rainDropX = new short[100];
            rainDropY = new short[100];
            rainDropLife = new byte[100];
            rainDropKind = new byte[100];
            rainDropCorner = new byte[100];
            rainSplashLateral = new int[100];
            rainSplashDepth = new int[100];
            rainSplashSize = new short[100];
            rainSplashVariant = new short[100];
            rainSplashY = new int[100];
            rainSplashAnimation = new int[100];
            rainSplashFrame = new int[100];
            rainSplashAnimationLength = new int[10];
        }

        rainSpeedStep = playerRacer.getTopSpeed() / 7;

        for (int var0 = 0; var0 < 10; var0++) {
            rainSplashAnimationLength[var0] = menuSprites[57].getAnimationFrameCount(var0);
        }

        rainIntensityLevel = 0;
        rainDropCount = RainConstants.RAIN_DROP_COUNTS[rainIntensityLevel];
        rainSplashCount = RainConstants.RAIN_SPLASH_COUNTS[rainIntensityLevel];

        for (int var1 = 0; var1 < rainSplashCount; var1++) {
            int var2 = var1 / 14;
            int var3 = var1 % 14;
            int var4 = var2 % RainConstants.RAIN_SPLASH_ROW_X_OFFSETS.length;
            if (var1 % 2 != 0) {
                GameEngine.randomRange(0, 3);
            }

            rainSplashFrame[var1] = GameEngine.randomRange(0, rainSplashAnimationLength[0]);
            rainSplashY[var1] = RainConstants.RAIN_SPLASH_COLUMN_SPACING * var3 + RainConstants.RAIN_SPLASH_ROW_X_OFFSETS[var4];
            rainSplashSize[var1] = 0;
            int var5;
            if ((var5 = GameEngine.randomRange(0, 100)) < 2) {
                rainSplashSize[var1] = 5;
            } else if (var5 < 4) {
                rainSplashSize[var1] = 4;
            } else if (var5 < 8) {
                rainSplashSize[var1] = 3;
            } else if (var5 < 12) {
                rainSplashSize[var1] = 2;
            } else if (var5 < 30) {
                rainSplashSize[var1] = 1;
            }

            rainSplashLateral[var1] = GameEngine.randomRange(-(roadHalfWidth + 300), roadHalfWidth + 300);
            rainSplashDepth[var1] = GameEngine.randomRange(0, 1024);
            rainSplashVariant[var1] = (short)GameEngine.randomRange(0, 3);
        }
    }

    private static void drawWeatherType1() throws Exception {
        if (isSunVisible) {
            int sunScreenX2 = sunScreenX;
            int sunScreenY2 = sunScreenY;
            int var2 = 0;
            int length = RainConstants.SUN_GLARE_OFFSETS.length;

            for (int var4 = 0; var4 < length; var4++) {
                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + sunScreenY2;
                if (var4 > 0) {
                    var2 += sunGlareOffset
                        * (RainConstants.SUN_GLARE_OFFSETS[var4] - RainConstants.SUN_GLARE_OFFSETS[var4 - 1])
                        / (RainConstants.SUN_GLARE_OFFSETS[1] - RainConstants.SUN_GLARE_OFFSETS[0]);
                }

                int var6 = sunScreenX2 - var2;
                AnimatedSprite sprite = menuSprites[58];
                int var8 = 0 + var4;
                int var9 = var5;
                int var10 = var6;
                int var11 = var8;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var11, var10, var9, 0, 0, 0);
            }
        }
    }

    private static void enableWeather() {
        isWeatherEnabled = true;
        weatherTimer = 0;
    }

    private static void updateWeather() {
        updateWeatherTimer();
    }

    private static void updateWeatherTimer() {
        if (weatherTimer > 0) {
            weatherTimer = weatherTimer - frameDeltaFixed;
            if (weatherTimer < 0) {
                weatherTimer = 0;
            }
        }
    }

    private static void drawWeather() {
        if (isWeatherEnabled) {
            try {
                switch (weatherType) {
                    case 0:
                        break;
                    case 1:
                        drawWeatherType1();
                        break;
                    case 2:
                        drawWeatherType2(GameEngine.graphics);
                    case 3:
                    default:
                        return;
                }
            } catch (Exception e) {
                new StringBuffer().append("Draw Weather: ").append(e);
            }
        }
    }

    private static final void allocateSlotTables() {
        ribbonAnchors = new short[segmentCount * 8];
        ribbonLinks = new byte[segmentCount * 4];
        ribbonFlags = new byte[segmentCount * 3];
        ribbonScreenPoints = new int[144];
        ribbonScreenHalfWidth = new int[72];
    }

    private static final boolean hasRibbonAnchor(int var0, int var1) {
        return (ribbonFlags[var0 * 3 + 0] & 1 << var1) != 0;
    }

    private static final int getRibbonLink(int var0, int var1) {
        return ribbonLinks[var0 * 4 + var1];
    }

    private static final void projectRibbonAnchors() {
        int cameraSegment2 = cameraSegment;
        int cameraSegment3 = cameraSegment;

        for (int var2 = 0; var2 < 17; var2++) {
            if (++cameraSegment3 >= segmentCount) {
                cameraSegment3 = 0;
            }

            for (int var3 = 0; var3 < 4; var3++) {
                if (hasRibbonAnchor(cameraSegment2, var3) && segmentRoadsideImage[(cameraSegment2 << 1) + 1] != 5) {
                    int var4 = var3 << 1;
                    boolean var5 = true;
                    int var6 = ribbonAnchors[cameraSegment2 * 8 + var4 + 1];
                    int var7 = slotCameraX[var2] + ((slotCameraX[var2 + 1] - slotCameraX[var2]) * var6 >> 10) + ribbonAnchors[cameraSegment2 * 8 + var4];
                    int var8 = maybeSlotCameraY[var2] + ((maybeSlotCameraY[var2 + 1] - maybeSlotCameraY[var2]) * var6 >> 10);
                    if ((var6 = var6 + slotCameraDepth[var2]) < 200) {
                        int var9;
                        if ((var9 = getRibbonLink(cameraSegment2, var3)) >= 0 && var2 < 16) {
                            int var10 = var9 << 1;
                            int var11 = slotCameraDepth[var2 + 1] + ribbonAnchors[cameraSegment3 * 8 + var10 + 1];
                            int var12 = slotCameraX[var2 + 1]
                                + (slotCameraX[var2 + 2] - slotCameraX[var2 + 1]) * ribbonAnchors[cameraSegment3 * 8 + var10 + 1] / 1024
                                + ribbonAnchors[cameraSegment3 * 8 + var10];
                            int var13 = maybeSlotCameraY[var2 + 1]
                                + (maybeSlotCameraY[var2 + 2] - maybeSlotCameraY[var2 + 1]) * ribbonAnchors[cameraSegment3 * 8 + var10 + 1] / 1024;
                            var7 += (var12 - var7) * (200 - var6) / (var11 - var6);
                            var8 += (var13 - var8) * (200 - var6) / (var11 - var6);
                            var6 = 200;
                        } else {
                            var5 = false;
                        }
                    }

                    if (var5) {
                        int maybeCameraPresetParam2 = maybeCameraPresetParam;
                        int var15 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var6;
                        ribbonScreenPoints[var2 * 8 + var4 + 1] = maybeCameraPreset - GameEngine.fixedToInt(var8 * var15);
                        ribbonScreenPoints[var2 * 8 + var4] = screenCenterX + GameEngine.fixedToInt(var7 * var15);
                        ribbonScreenHalfWidth[var2 * 4 + var3] = GameEngine.fixedToInt(16 * var15);
                    } else {
                        ribbonScreenHalfWidth[var2 * 4 + var3] = 0;
                    }
                } else {
                    ribbonScreenHalfWidth[var2 * 4 + var3] = 0;
                }
            }

            cameraSegment2 = cameraSegment3;
        }
    }

    private static final void drawRibbons() {
        int var0 = cameraSegment - 1;
        setRibbonTarget(176, RibbonBufferLayout.RIBBON_BUFFER_HEIGHT, overlayImageWidth, overlayImageHeight, scanlineBuffer, overlayPixels);

        for (int var1 = 0; var1 < 17; var1++) {
            if (++var0 >= segmentCount) {
                var0 = 0;
            }

            for (int var2 = 0; var2 < 4; var2++) {
                int var3;
                if (ribbonScreenHalfWidth[var1 * 4 + var2] != 0 && (var3 = getRibbonLink(var0, var2)) >= 0 && ribbonScreenHalfWidth[(var1 + 1) * 4 + var3] != 0
                    )
                 {
                    int var4 = var2 << 1;
                    int var5 = ribbonScreenPoints[var1 * 8 + var4 + 1];
                    int var6 = ribbonScreenPoints[var1 * 8 + var4] - ribbonScreenHalfWidth[var1 * 4 + var2];
                    int var7 = ribbonScreenPoints[var1 * 8 + var4] + ribbonScreenHalfWidth[var1 * 4 + var2];
                    int var8 = var3 << 1;
                    int var9 = ribbonScreenPoints[(var1 + 1) * 8 + var8] - ribbonScreenHalfWidth[(var1 + 1) * 4 + var3];
                    int var10 = ribbonScreenPoints[(var1 + 1) * 8 + var8] + ribbonScreenHalfWidth[(var1 + 1) * 4 + var3];
                    int var11;
                    if ((var11 = ribbonScreenPoints[(var1 + 1) * 8 + var8 + 1]) < var5
                        && var5 > 0
                        && (var7 > 0 || var10 > 0)
                        && var11 < DeviceConfig.screenHeight
                        && (var6 < DeviceConfig.screenWidth || var9 < DeviceConfig.screenHeight)) {
                        drawPerspectiveQuad(var9, var10, var11 - slotScreenY[17], var6, var7, var5 - slotScreenY[17], 4);
                    }
                }
            }
        }

        if (isRibbonBufferDirty) {
            int var12 = slotScreenY[17];
            int ribbonBufferHeight2 = ribbonBufferHeight;
            int ribbonBufferWidth2 = ribbonBufferWidth;
            int var15 = var12;
            int ribbonBufferWidth3 = ribbonBufferWidth;
            int[] ribbonBuffer2 = ribbonBuffer;
            Graphics graphics = GameEngine.graphics;
            GameEngine.drawRgb(GameEngine.graphics, ribbonBuffer2, 0, ribbonBufferWidth3, 0, var15, ribbonBufferWidth2, ribbonBufferHeight2, true, true, 0);
            isRibbonBufferDirty = false;
        }
    }

    private static void setRibbonTarget(int var0, int var1, int var2, int var3, int[] ints, int[] ints2) {
        ribbonBufferWidth = var0;
        ribbonBufferHeight = var1;
        ribbonTextureWidth = var2;
        ribbonTextureHeight = var3;
        ribbonBuffer = ints;
        fillPixelsWithPattern(ribbonBuffer, 0, ints.length);
        ribbonTexture = ints2;
        isRibbonBufferDirty = false;
    }

    private static void drawPerspectiveQuad(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        new StringBuffer().append("drawXPerspective the topY is").append(var2).append(". The bottomY is ").append(var5);
        int var7 = var5 - var2;
        boolean var8;
        int var9;
        if (var8 = (var6 & 4) != 0) {
            var9 = 1 << DeviceConfig.fixedPointShift;
        } else {
            int ribbonTextureHeight2 = ribbonTextureHeight;
            var9 = (ribbonTextureHeight << DeviceConfig.fixedPointShift) / var7;
        }

        int var11;
        int var12 = ((var11 = var3 - var0) << DeviceConfig.fixedPointShift) / var7;
        int var13;
        int var14 = ((var13 = var4 - var1) << DeviceConfig.fixedPointShift) / var7;
        int var15 = 0;
        if (var2 < 0) {
            if (var8) {
                var15 = 0 + var2;

                while (var15 >= ribbonTextureHeight) {
                    var15 -= ribbonTextureHeight;
                }
            } else if (0 - GameEngine.fixedToInt(var2 * var9) < 0) {
                return;
            }

            var0 = GameEngine.fixedToInt((var0 << DeviceConfig.fixedPointShift) - var12 * var2);
            var1 = GameEngine.fixedToInt((var1 << DeviceConfig.fixedPointShift) - var14 * var2);
            var2 = 0;
        }

        if (var5 > ribbonBufferHeight) {
            var5 = ribbonBufferHeight;
        }

        int var16 = 0;
        var15 = 0 << DeviceConfig.fixedPointShift;
        int var17 = var0 << DeviceConfig.fixedPointShift;
        int var18 = var1 << DeviceConfig.fixedPointShift;
        int var19 = var2;
        int var20 = var2 * ribbonBufferWidth;

        while (var19 < var5) {
            int var21 = GameEngine.fixedToInt(var17);
            int var22 = GameEngine.fixedToInt(var18);
            if (var21 <= var22 && var22 >= 0 && var21 <= ribbonBufferWidth - 1) {
                isRibbonBufferDirty = true;
                int var23;
                int var24 = (var23 = var16 * ribbonTextureWidth) << DeviceConfig.fixedPointShift;
                int var25;
                int var26 = ((var25 = ribbonTextureWidth - 1) << DeviceConfig.fixedPointShift) / (var22 - var21);
                if (var21 < 0) {
                    var24 -= var21 * var26;
                    var21 = 0;
                }

                if (var22 >= ribbonBufferWidth) {
                    var22 = ribbonBufferWidth - 1;
                }

                while (var21 < var22) {
                    int var27 = GameEngine.fixedToInt(var24);
                    ribbonBuffer[var20 + var21] = ribbonTexture[var27];
                    var24 += var26;
                    var21++;
                }
            }

            var17 += var12;
            var18 += var14;
            var20 += ribbonBufferWidth;
            if ((var16 = GameEngine.fixedToInt(var15 += var9)) >= ribbonTextureHeight) {
                if (!var8) {
                    return;
                }

                var15 = (var16 -= ribbonTextureHeight) << DeviceConfig.fixedPointShift;
            }

            var19++;
        }
    }

    private static final void loadOverlayImage() throws Exception {
        Image image;
        overlayImageWidth = (image = loadImageFromPack(trackColors[13])).getWidth();
        overlayImageHeight = image.getHeight();
        overlayPixels = new int[overlayImageWidth * overlayImageHeight];
        image.getRGB(overlayPixels, 0, overlayImageWidth, 0, 0, overlayImageWidth, overlayImageHeight);

        for (int var1 = overlayPixels.length - 1; var1 >= 0; var1--) {
            overlayPixels[var1] = overlayPixels[var1] & 1895825407;
        }
    }

    static int getLeftRoadEdge(int var0) {
        int var1 = -roadHalfWidth;
        if ((segmentRoadFlags[var0] & 1) != 0) {
            var1 += laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 2 & 3) != 0) {
            var1 -= shoulderWidth;
        }

        return var1;
    }

    static int getRightRoadEdge(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += shoulderWidth;
        }

        return roadHalfWidth2;
    }

    private static int maybeGetBranchExitSegment(int var0, int var1) {
        int var2;
        if ((var2 = maybeFindBranchAStart(var0)) != -1) {
            if (var1 <= 0) {
                var0 = getBranchATargetA(var2);
            } else {
                var0 = getBranchATargetB(var2);
            }

            var0--;
        } else if ((var2 = maybeFindBranchBStart(var0)) != -1) {
            var0 = getBranchBTargetA(var2);
            var0--;
        }

        return var0;
    }

    static boolean maybeMoveLaterallyWithWalls(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        byte var10 = 0;
        boolean var11 = false;
        int var12 = -roadHalfWidth - shoulderWidth - cameraDistanceBehind;
        int var13 = roadHalfWidth + shoulderWidth + cameraDistanceBehind;

        while (true) {
            int var14 = var1 + var3;
            if (!var5) {
                var6 = getLeftRoadEdge(var0);
                var7 = getRightRoadEdge(var0);
                if (var14 > var7) {
                    var11 = true;
                    if (var3 > 0) {
                        var4 = var4 * (var7 - var1) / var3;
                        var3 = var7 - var1;
                    } else {
                        var3 = var7 - var1;
                        var4 = 0;
                    }
                } else if (var14 < var6) {
                    var11 = true;
                    if (var3 < 0) {
                        var4 = var4 * (var6 - var1) / var3;
                        var3 = var6 - var1;
                    } else {
                        var3 = var6 - var1;
                        var4 = 0;
                    }
                }

                if (var11) {
                    var14 = var1 + var3;
                }
            }

            if (var3 == 0 && var4 == 0) {
                resultProgress = var2;
                resultLateral = var1;
                resultSegment = var0;
                return var11;
            }

            int var15;
            if ((var15 = var2 + var4) < 0) {
                if (var10 > 0) {
                    new StringBuffer()
                        .append("Move Exception! original x: ")
                        .append(var1)
                        .append(" y: ")
                        .append(var2)
                        .append(" seg: ")
                        .append(var0)
                        .append(" dstX: ")
                        .append(var14)
                        .append(" dstY: ")
                        .append(var15)
                        .append(" isCamera: ")
                        .append(var5);
                    resultProgress = var2;
                    resultLateral = var1;
                    resultSegment = var0;
                    return var11;
                }

                var10 = -1;
                if (var4 < 0) {
                    int var16 = var3 * (var2 + 1) / var4;
                    var3 += var16;
                    var1 -= var16;
                    var4 += var2 + 1;
                    var2 = 0;
                }

                int var17 = previousSegment(var0);
                int var18;
                if ((var18 = segmentCurve[var0]) == 0) {
                    var2 += 1023;
                } else {
                    convertToSegmentFrame(var1, var2, var0, var17);
                    var1 = convertedLateral;
                    var2 = convertedProgress;
                    int var19 = GameEngine.cos(var18);
                    int var20 = GameEngine.cos(var18 - GameEngine.ANGLE_90);
                    var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var3 * var19 - var4 * var20)) * var20 + var4 * var19);
                }

                var0 = maybeGetBranchExitSegment(var17, playerRacer.lateralPosition);
            } else {
                if (var10 < 0) {
                    resultProgress = var15;
                    resultLateral = var14;
                    resultSegment = var0;
                    return var11;
                }

                var10 = 1;
                int var21 = nextSegment(var0);
                int var22 = segmentCurve[var21];
                int var23 = 1024;
                int var24 = 0;
                if (var22 != 0) {
                    var6 = var12;
                    var7 = var13;
                    var24 = GameEngine.cos(var22 - GameEngine.ANGLE_90);
                    if (var22 > 0) {
                        var23 = 1024 - GameEngine.fixedToInt((-roadHalfWidth - var6) * var24);
                    } else {
                        var23 = 1024 - GameEngine.fixedToInt((var7 - roadHalfWidth) * -var24);
                    }
                }

                if (var15 < var23) {
                    resultProgress = var15;
                    resultLateral = var14;
                    resultSegment = var0;
                    return var11;
                }

                if (var22 != 0) {
                    var8 = var23;
                    var9 = var23;
                    if (var22 > 0) {
                        var9 = 1024 + GameEngine.fixedToInt((roadHalfWidth + var7) * var24);
                    } else {
                        var8 = 1024 + GameEngine.fixedToInt((roadHalfWidth - var6) * -var24);
                    }

                    switch (GameEngine.intersectSegments(var1, var2, var14, var15, var6, var8, var7, var9)) {
                        case -1:
                        case 1:
                            int var25 = var14 - GameEngine.intersectionX;
                            var4 = var15 - GameEngine.intersectionY;
                            int var26 = GameEngine.cos(-var22);
                            int var27 = -var24;
                            var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var25 * var26 - var4 * var27)) * var27 + var4 * var26);
                            var1 = GameEngine.intersectionX;
                            var2 = 0;
                            var0 = maybeGetBranchExitSegment(var21, playerRacer.lateralPosition);
                            break;
                        case 0:
                            resultProgress = var15;
                            resultLateral = var14;
                            resultSegment = var0;
                            return var11;
                    }
                } else {
                    if (var4 > 0) {
                        int var28 = (1024 - var2) * var3 / var4;
                        var1 += var28;
                        var3 -= var28;
                        var4 -= 1024 - var2;
                        var2 = 0;
                    } else {
                        var2 -= 1024;
                    }

                    var0 = maybeGetBranchExitSegment(var21, playerRacer.lateralPosition);
                }
            }
        }
    }

    static boolean moveByHeading(int var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = GameEngine.fixedMultiply(GameEngine.cos(var4 - GameEngine.ANGLE_90), var3);
        int var8 = GameEngine.fixedToInt(GameEngine.cos(var4 < 0 ? var4 + GameEngine.ANGLE_FULL_CIRCLE : var4) * var3);
        if (!var5 && var6 && (var1 > 1024 && var7 > 0 || var1 < -1024 && var7 < 0)) {
            var7 = 0;
        }

        return maybeMoveLaterallyWithWalls(var0, var1, var2, var7, var8, var5);
    }

    static void convertToSegmentFrame(int var0, int var1, int var2, int var3) {
        int var4 = var2;

        while (var4 != var3) {
            int var5;
            if ((var5 = var4 - 1) < 0) {
                var5 += segmentCount;
            }

            if (segmentCurve[var4] != 0) {
                int var6 = GameEngine.cos(segmentCurve[var4]);
                int var7 = GameEngine.tan(segmentCurve[var4]);
                int var8 = 0;
                if (var6 != 0) {
                    var8 = GameEngine.fixedDivide(var1, var6);
                }

                var0 += GameEngine.fixedToInt(-var7 * var1);
                if (segmentCurve[var4] > 0) {
                    var1 = GameEngine.fixedToInt((roadHalfWidth + var0) * var7) + 1024 + var8;
                } else {
                    var1 = GameEngine.fixedToInt((var0 - roadHalfWidth) * var7) + 1024 + var8;
                }
            } else {
                var1 += 1024;
            }

            var4 = var5;
        }

        convertedLateral = var0;
        convertedProgress = var1;
    }

    private static final void loadTrackOutline(int var0) {
        int var1 = GameEngine.fixedDivide(TRACK_OUTLINE_HALF_SCALE, TRACK_OUTLINE_RADIUS_SCALE);
        GameEngine.openPack("/13");
        GameEngine.openPackEntry(var0);
        if (trackOutlinePoints == null) {
            trackOutlinePoints = new int[6][3][];
        }

        trackOutlinePoints[var0][0] = new int[36];
        trackOutlinePoints[var0][1] = new int[36];
        trackOutlinePoints[var0][2] = new int[36];

        for (int var2 = 0; var2 < 36; var2++) {
            trackOutlinePoints[var0][0][var2] = GameEngine.readShortLE();
            int var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            trackOutlinePoints[var0][1][var2] = var3;
            var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            trackOutlinePoints[var0][2][var2] = var3;
        }

        GameEngine.closePackStream();
    }

    private static void unloadTrackOutlines() {
        trackOutlinePoints = (int[][][])null;
    }

    private static void drawTrackOutline(int var0, int var1, int var2, int var3) {
        drawTrackOutlineEx(var0, var1, var2, TRACK_OUTLINE_SCALE_X, TRACK_OUTLINE_SCALE_Y, TRACK_OUTLINE_SCALE_Y, var3, false);
    }

    private static void drawTrackOutlineEx(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int[][] ints = trackOutlinePoints[var0];
        if (var7) {
            var11 = (var6 & 0xFF0000) >> 16;
            var12 = (var6 & 0xFF00) >> 8;
            var13 = var6 & 0xFF;
        }

        for (int var15 = 0; var15 <= 36; var15++) {
            int var16 = var15 % 36;
            int var17 = (GameEngine.totalElapsedMs >> 4) + ints[0][var16];
            int var18 = ints[1][var16];
            int var19 = ints[2][var16];
            int var20 = GameEngine.fixedMultiply(var18, GameEngine.cos(var17 - GameEngine.ANGLE_90));
            int var21 = var19;
            int var22 = GameEngine.fixedMultiply(var18, GameEngine.cos(var17));
            int var23 = GameEngine.fixedMultiply(var21, GameEngine.cos(TRACK_OUTLINE_TILT_ANGLE));
            int var24 = TRACK_OUTLINE_TILT_ANGLE;
            var23 = GameEngine.subtractInt(var23, GameEngine.fixedMultiply(var22, GameEngine.cos(TRACK_OUTLINE_TILT_ANGLE - GameEngine.ANGLE_90)));
            int var25 = TRACK_OUTLINE_TILT_ANGLE;
            var21 = GameEngine.addInt(
                GameEngine.fixedMultiply(var23, GameEngine.cos(TRACK_OUTLINE_TILT_ANGLE - GameEngine.ANGLE_90)),
                GameEngine.fixedMultiply(var22, GameEngine.cos(TRACK_OUTLINE_TILT_ANGLE))
            );
            int var26 = GameEngine.addInt(var3, var22);
            if (var22 == 0) {
                var22 = GameEngine.FIXED_HALF;
            }

            var20 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var20, var4), var26);
            var21 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var21, var5), var26);
            var20 = var1 + GameEngine.fixedToInt(var20);
            var21 = var2 - GameEngine.fixedToInt(var21);
            if (var15 > 0) {
                if (var7) {
                    var10 = lerpFixed(GameEngine.FIXED_HALF, GameEngine.FIXED_ONE, GameEngine.fixedDivide(var22, TRACK_OUTLINE_SCALE_Y));
                    GameEngine.setColorRgbPlain(
                        GameEngine.fixedToInt(var11 * var10), GameEngine.fixedToInt(var12 * var10), GameEngine.fixedToInt(var13 * var10)
                    );
                } else {
                    GameEngine.graphics.setColor(var6);
                }

                GameEngine.graphics.drawLine(var8, var9 - 1, var20, var21 - 1);
                GameEngine.graphics.drawLine(var8, var9, var20, var21);
                GameEngine.graphics.drawLine(var8, var9 + 1, var20, var21 + 1);
                GameEngine.graphics.drawLine(var8 + 1, var9, var20 + 1, var21);
            }

            var8 = var20;
            var9 = var21;
        }
    }

    private static void resetSurfaceParticles() {
        if (surfaceParticles == null) {
            surfaceParticles = new short[4][4];
        }

        for (int var0 = 0; var0 < surfaceParticles.length; var0++) {
            surfaceParticles[var0][0] = 0;
            surfaceParticles[var0][1] = 0;
            surfaceParticles[var0][2] = 0;
            surfaceParticles[var0][3] = 0;
        }
    }

    static void spawnSurfaceParticle(int var0, int var1) {
        if (var0 >= 0) {
            for (int var2 = 0; var2 < surfaceParticles.length; var2++) {
                if (surfaceParticles[var2][0] == 0) {
                    surfaceParticles[var2][0] = (short)GameEngine.randomRange(20, 40);
                    surfaceParticles[var2][1] = (short)GameEngine.randomRange(0, screenWidth);
                    surfaceParticles[var2][2] = (short)(
                        screenHeight
                            - GameEngine.fixedToInt((GameEngine.FIXED_ONE - GameEngine.cos(GameEngine.randomRange(0, 512) - GameEngine.ANGLE_90)) * var1)
                    );
                    surfaceParticles[var2][3] = (short)(var0 + GameEngine.randomRange(0, 3));
                    return;
                }
            }
        }
    }

    static void drawSurfaceParticles() {
        for (int var0 = 0; var0 < surfaceParticles.length; var0++) {
            if (surfaceParticles[var0][0] > 0) {
                AnimatedSprite sprite = menuSprites[51];
                short var2 = surfaceParticles[var0][3];
                short var3 = surfaceParticles[var0][1];
                short var4 = surfaceParticles[var0][2];
                short var5 = var3;
                short var6 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var6, var5, var4, 0, 0, 0);
                if (gameState == 42) {
                    surfaceParticles[var0][0]--;
                }
            }
        }
    }

    private static void drawSkyAndHorizon(int var0, int var1, int var2) {
        int horizonTopY2 = horizonTopY;
        if (horizonTopY < slotScreenY[17]) {
            horizonTopY2 = slotScreenY[17];
        }

        GameEngine.graphics.setColor(trackColors[5]);
        if (skyLayerSpriteId >= 0) {
            AnimatedSprite sprite = menuSprites[skyLayerSpriteId];
            int var5 = horizonTopY2 + var1;
            int var6 = var2;
            int var7 = var5;
            int skyLayerAnimation2 = skyLayerAnimation;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, skyLayerAnimation2, 0, var7, var6, 0, 0);
        } else {
            GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, horizonTopY2 + var1);
        }

        if (horizonSpriteId >= 0) {
            int var10;
            if ((var10 = menuSprites[horizonSpriteId].getFrameCount()) > 2) {
                if ((raceFrameCount & 2) == 0) {
                    horizonAnimFrame++;
                    if (horizonAnimFrame > var10 - 1) {
                        horizonAnimFrame -= var10 - 1;
                    }
                }
            } else if (var10 > 1) {
                horizonAnimFrame = 1;
            }

            boolean var11 = (raceFrameCount & 2) == 0 && var10 == 2 || var10 > 2;
            int var12 = horizonSpriteY + 0;
            AnimatedSprite sprite2 = menuSprites[horizonSpriteId];
            int var14 = backgroundScrollX + var0;
            int var15 = horizonTopY2 + var1;
            int var16 = var2;
            int var17 = var15;
            int var18 = var14;
            int var19 = var12;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.drawFrame(graphics2, var19, var18, var17, var16, 0, 0);
            if (var11) {
                sprite2 = menuSprites[horizonSpriteId];
                var14 = backgroundScrollX + var0;
                var15 = horizonTopY2 + var1;
                int var21 = var2;
                int var22 = var15;
                int var23 = var14;
                int horizonAnimFrame2 = horizonAnimFrame;
                Graphics graphics3 = GameEngine.graphics;
                sprite2.drawFrame(graphics3, horizonAnimFrame2, var23, var22, var21, 0, 0);
            }

            if (backgroundScrollX + var0 > 0) {
                sprite2 = menuSprites[horizonSpriteId];
                var14 = backgroundScrollX + var0 - skyLayerWidth;
                var15 = horizonTopY2 + var1;
                int var26 = var2;
                int var27 = var15;
                int var28 = var14;
                int var29 = var12;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.drawFrame(graphics4, var29, var28, var27, var26, 0, 0);
                if (var11) {
                    sprite2 = menuSprites[horizonSpriteId];
                    var14 = backgroundScrollX + var0 - skyLayerWidth;
                    var15 = horizonTopY2 + var1;
                    int var31 = var2;
                    int var32 = var15;
                    int var33 = var14;
                    int horizonAnimFrame3 = horizonAnimFrame;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite2.drawFrame(graphics5, horizonAnimFrame3, var33, var32, var31, 0, 0);
                }
            } else if (backgroundScrollX + var0 + skyLayerWidth < DeviceConfig.screenWidth) {
                sprite2 = menuSprites[horizonSpriteId];
                var14 = backgroundScrollX + var0 + skyLayerWidth;
                var15 = horizonTopY2 + var1;
                int var36 = var2;
                int var37 = var15;
                int var38 = var14;
                int var39 = var12;
                Graphics graphics6 = GameEngine.graphics;
                sprite2.drawFrame(graphics6, var39, var38, var37, var36, 0, 0);
                if (var11) {
                    sprite2 = menuSprites[horizonSpriteId];
                    var14 = backgroundScrollX + var0 + skyLayerWidth;
                    var15 = horizonTopY2 + var1;
                    int var41 = var2;
                    int var42 = var15;
                    int var43 = var14;
                    int horizonAnimFrame4 = horizonAnimFrame;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite2.drawFrame(graphics7, horizonAnimFrame4, var43, var42, var41, 0, 0);
                }
            }
        }

        if (hazeGradientImage != null) {
            int width = hazeGradientImage.getWidth();
            int var47 = DeviceConfig.screenWidth / width;

            for (int var48 = 0; var48 < var47; var48++) {
                GameEngine.graphics.drawImage(hazeGradientImage, var48 * width, horizonTopY2 - 20, 0);
            }
        }
    }

    private static void loadRaceSpriteStep() throws Exception {
        while (loadSubIndex < 92 && !raceSpriteFlags[loadSubIndex << 2]) {
            loadSubIndex++;
            loadProgress++;
        }

        if (loadSubIndex < 92) {
            loadRaceSprite(loadSubIndex, false);
            loadSubIndex++;
            loadStep--;
        } else {
            loadSubIndex = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (raceSpriteFlags[var0 << 2]) {
                if (raceSpriteFlags[(var0 << 2) + 1]) {
                    AlphaSpriteFrameCache.prepareAnimationWithPalettes(var0, 0, null, 5, true);
                } else if (raceSpriteFlags[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = raceSprites[var0]).getFrameCount();

                    for (int var3 = 0; var3 < var2; var3++) {
                        AlphaSpriteFrameCache.prepareFrameWithMode(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = raceSprites[var0]).getFrameCount();

                    for (int var6 = 0; var6 < var5; var6++) {
                        AlphaSpriteFrameCache.prepareFrameWithPalettes(var0, var6, null, 5, true);
                    }
                }
            }
        }
    }

    private static final void readScenerySets() throws Exception {
        sceneryObjectCount = GameEngine.readShortLE();
        if (sceneryObjectCount > 0) {
            sceneryElementCounts = new int[sceneryObjectCount];
            sceneryElements = new short[sceneryObjectCount][][];
            sceneryCollisionExtents = new short[sceneryObjectCount][];

            for (int var0 = 0; var0 < sceneryObjectCount; var0++) {
                int var1;
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    sceneryCollisionExtents[var0] = new short[var1 * 2];

                    for (int var2 = 0; var2 < sceneryCollisionExtents[var0].length; var2++) {
                        sceneryCollisionExtents[var0][var2] = (short)GameEngine.readShortLE();
                    }
                }

                sceneryElementCounts[var0] = GameEngine.readByte() & 0xFF;
                sceneryElements[var0] = new short[sceneryElementCounts[var0]][];
                int var3 = 0;

                for (int var4 = 0; var4 < sceneryElementCounts[var0]; var4++) {
                    byte var5;
                    if ((var5 = (byte)(GameEngine.readByte() & 0xFF)) == 0) {
                        sceneryElements[var0][var4] = new short[4];
                        sceneryElements[var0][var4][0] = var5;
                        sceneryElements[var0][var4][1] = (short)(GameEngine.readByte() & 0xFF);
                        sceneryElements[var0][var4][2] = (short)(GameEngine.readByte() & 0xFF);
                        sceneryElements[var0][var4][3] = (short)(GameEngine.readByte() & 0xFF);
                        var3 = (sceneryElements[var0][var4][1] << 16) + (sceneryElements[var0][var4][2] << 8) + sceneryElements[var0][var4][3];
                    } else if (var5 == 1) {
                        sceneryElements[var0][var4] = new short[9];
                        sceneryElements[var0][var4][0] = var5;
                        sceneryElements[var0][var4][2] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][3] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][4] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][5] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][6] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][7] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][8] = (short)GameEngine.readShortLE();
                    } else if (var5 == 2) {
                        sceneryElements[var0][var4] = new short[12];
                        sceneryElements[var0][var4][0] = var5;
                        sceneryElements[var0][var4][2] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][3] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][4] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][5] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][6] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][7] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][8] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][9] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][10] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][11] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][1] = (short)GameEngine.readShortLE();
                        if ((sceneryElements[var0][var4][1] & 4096) != 0) {
                            markSpriteForRaceEx(var3 & 0xFF, false, true);
                        }
                    } else if (var5 == 3) {
                        sceneryElements[var0][var4] = new short[9];
                        sceneryElements[var0][var4][0] = var5;
                        sceneryElements[var0][var4][2] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][3] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][4] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][5] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][6] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][7] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][8] = (short)GameEngine.readShortLE();
                    } else if (var5 == 6) {
                        sceneryElements[var0][var4] = new short[12];
                        sceneryElements[var0][var4][0] = var5;
                        sceneryElements[var0][var4][8] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][2] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][3] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][4] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][5] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][6] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][7] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][9] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][1] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][10] = (short)GameEngine.readShortLE();
                        sceneryElements[var0][var4][11] = (short)GameEngine.readShortLE();
                        markSpriteForRace(sceneryElements[var0][var4][8] & 255, sceneryElements[var0][var4][10] > 0);
                    }
                }
            }
        }
    }

    private static final void unloadScenerySets() {
        sceneryElementCounts = null;
        if (sceneryElements != null) {
            for (int var0 = 0; var0 < sceneryElements.length; var0++) {
                if (sceneryElements[var0] != null) {
                    for (int var1 = 0; var1 < sceneryElements[var0].length; var1++) {
                        sceneryElements[var0][var1] = null;
                    }

                    sceneryElements[var0] = (short[][])null;
                }
            }

            sceneryElements = (short[][][])null;
        }

        if (sceneryCollisionExtents != null) {
            for (int var2 = 0; var2 < sceneryCollisionExtents.length; var2++) {
                sceneryCollisionExtents[var2] = null;
            }

            sceneryCollisionExtents = (short[][])null;
        }
    }

    public static final boolean getSceneryCollisionRange(int var0, int var1) {
        int var2 = var0 & 0xFF;
        if ((var0 & 0xFF000000) != -16777216 && sceneryCollisionExtents[var2] != null) {
            boolean var3;
            if (var3 = (var0 & 2048) != 0) {
                int leftLaneBlockEdge = getLeftLaneBlockEdge(var1);
                sceneryRangeMin = -sceneryCollisionExtents[var2][1] + leftLaneBlockEdge;
                sceneryRangeMax = -sceneryCollisionExtents[var2][0] + leftLaneBlockEdge;
            } else {
                int rightLaneBlockEdge = getRightLaneBlockEdge(var1);
                sceneryRangeMin = sceneryCollisionExtents[var2][0] + rightLaneBlockEdge;
                sceneryRangeMax = sceneryCollisionExtents[var2][1] + rightLaneBlockEdge;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            drawSceneryObject(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        int var1 = (var0 & 3840) >> 8;
        return getRaceVariantIndex(currentRaceIndex) == var1;
    }

    public static int getEventObjectLap(int var0) {
        int var1 = var0 & 0xFF;
        int var2;
        return ((var2 = eventExtraInts[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var1]) & 32768) != 0
            ? playerRacer.lap
            : (var2 & 28672) >> 12;
    }

    private static void drawEventObject(int var0, int var1) {
        int var2 = (var0 & 3840) >> 8;
        if (getRaceVariantIndex(currentRaceIndex) == var2) {
            int var3 = var0 & 0xFF;
            int var4;
            int var5 = ((var4 = eventExtraInts[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var3]) & 28672) >> 12;
            boolean var6 = (var4 & 256) != 0;
            boolean var7 = (var4 & 32768) != 0;
            if ((var5 == playerRacer.lap || var7 || var5 == playerRacer.lap + 1 && playerRacer.segmentIndex + 17 >= segmentCount + slotSegmentIndex[var1])
                && (var6 && weatherType == 2 || !var6)) {
                int var8 = var4 & 3072;
                if ((var4 & 0xFF000000) == -16777216) {
                    int var9;
                    switch (var9 = var4 & 0xFF) {
                        case 1:
                            if (selectedEventCategory != 6 || tutorialStep == 4) {
                                drawItemBoxObject(var1, var4);
                            }
                            break;
                        case 2:
                        case 10:
                            if (var9 == 10 ? selectedEventCategory == 6 && tutorialStep < 8 : selectedEventCategory == 6 && tutorialStep < 7) {
                                break;
                            }

                            drawRing(var1, var4, var9 == 10);
                            return;
                        case 3:
                        case 11:
                            if (selectedEventCategory != 6) {
                                int var10 = laneWidth >> 1;
                                int var11 = (var4 & 983040) >> 16;
                                drawBoostPad(var10 + var11 * laneWidth - roadHalfWidth, var1, var9 == 11);
                            }
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        default:
                            return;
                        case 7:
                            if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                drawSceneryObjectIfVisible(7, var1, -2560 + ((var4 & 983040) >> 16 << 9));
                            }
                            break;
                        case 8:
                            drawSceneryObjectIfVisible(8, var1, -1536 + ((var4 & 983040) >> 16 << 9));
                    }
                } else if ((var4 & 0xFF) > 3) {
                    drawSceneryObject(var4, var1, 0, var8);
                }
            }
        }
    }

    private static void drawRing(int var0, int var1, boolean var2) {
        int var3 = (var1 & 983040) >> 16;
        int var4 = -1536 + (var3 << 9);
        int[] ints;
        if ((ints = RaceEffects.projectToScreen(var0, var4, 0, 0)) != null
            && RaceEffects.sharedAnimatorB != null
            && RaceEffects.sharedAlphaAnimatorB != null
            && (ringCollectedMask[slotSegmentIndex[var0]] & 1 << var3) == 0) {
            if (var2) {
                RaceEffects.sharedAlphaAnimatorB.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
                return;
            }

            RaceEffects.sharedAnimatorB.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
        }
    }

    private static void drawSceneryObject(int var0, int var1, int var2, int var3) {
        int var4 = var0 & 0xFF;
        int var5 = 0;
        boolean var6 = (var3 & 2048) != 0;
        boolean var7 = (var3 & 1024) != 0;
        int var8 = slotCameraX[var1];
        int var9 = slotCameraDepth[var1];
        int var10 = maybeSlotCameraY[var1];
        int var11 = slotCameraX[var1 + 1];
        int var12 = slotCameraDepth[var1 + 1];
        int var13 = maybeSlotCameraY[var1 + 1];
        if ((var0 & 768) != 0) {
            var10 -= roadHalfWidth * 3 / 4;
            var13 -= roadHalfWidth * 5 / 4;
        }

        int var14 = sceneryElementCounts[var4];

        for (int var15 = 0; var15 < var14; var15++) {
            short[] shorts;
            if ((shorts = sceneryElements[var4][var15])[0] == 0) {
                var5 = shorts[3] + (shorts[2] << 8) + (shorts[1] << 16);
            } else if (shorts[0] == 2) {
                short var17;
                if (((var17 = shorts[11]) != 2 || var1 < 11) && (var17 != 3 || var1 < 7) && (var17 != 4 || var1 >= 11)) {
                    int var18 = shorts[3] + slotCameraDepth[var1];
                    int var19 = Math.max(Math.max(shorts[2], shorts[5]), shorts[8]) - Math.min(Math.min(shorts[2], shorts[5]), shorts[8]);
                    short var20 = shorts[3];
                    short var21 = shorts[6];
                    short var22 = shorts[9];
                    int var23 = 1024 - var20;
                    int var24 = 1024 - var21;
                    int var25 = 1024 - var22;
                    int var26 = (var12 * var20 >> 10) + (var9 * var23 >> 10);
                    int var27 = (var12 * var21 >> 10) + (var9 * var24 >> 10);
                    int var28 = (var12 * var22 >> 10) + (var9 * var25 >> 10);
                    byte var29;
                    if (((var29 = (byte)(var26 > var27 ? var26 : var27)) > var28 ? var29 : var28) >= 10) {
                        int var30;
                        int var31;
                        int var32;
                        if ((shorts[1] & 16384) != 0) {
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? slotLeftEdge[var1] : slotRightEdge[var1]);
                            var32 = var30;
                        } else {
                            var30 = var2;
                            var31 = var2;
                            var32 = var30;
                        }

                        short var33 = shorts[2];
                        short var34 = shorts[5];
                        short var35 = shorts[8];
                        short var36 = shorts[4];
                        short var37 = shorts[7];
                        short var38 = shorts[10];
                        if (var6) {
                            var30 += -var33 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += -var34 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var32 += -var35 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        } else {
                            var30 += var33 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += var34 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var32 += var35 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        }

                        int var39 = var36 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        int var40 = var37 + (var13 * var21 >> 10) + (var10 * var24 >> 10);
                        int var41 = var38 + (var13 * var22 >> 10) + (var10 * var25 >> 10);
                        int var42 = var38 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        drawSceneryPolygon(var30, var26, var39, var31, var27, var40, var32, var28, var41, var42, var5, shorts[1], var3, var18, var19);
                    }
                }
            } else if (shorts[0] == 1) {
                short var43;
                if (((var43 = shorts[8]) != 2 || var1 < 11) && (var43 != 3 || var1 < 7) && (var43 != 4 || var1 >= 11)) {
                    short var44 = shorts[3];
                    short var45 = shorts[6];
                    int var46 = 1024 - var44;
                    int var47 = 1024 - var45;
                    int var48;
                    if ((var48 = (var12 * var44 >> 10) + (var9 * var46 >> 10)) >= 10) {
                        int var49 = (var12 * var45 >> 10) + (var9 * var47 >> 10);
                        int var50;
                        int var51 = var50 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? slotLeftEdge[var1] : slotRightEdge[var1]);
                        short var52 = shorts[2];
                        short var53 = shorts[5];
                        short var54 = shorts[4];
                        short var55 = shorts[7];
                        if (var6) {
                            var50 += -var52 + (var11 * var44 >> 10) + (var8 * var46 >> 10);
                            var51 += -var53 + (var11 * var45 >> 10) + (var8 * var47 >> 10);
                        } else {
                            var50 += var52 + (var11 * var44 >> 10) + (var8 * var46 >> 10);
                            var51 += var53 + (var11 * var45 >> 10) + (var8 * var47 >> 10);
                        }

                        int var56 = var54 + (var13 * var44 >> 10) + (var10 * var46 >> 10);
                        int var57 = var55 + (var13 * var45 >> 10) + (var10 * var47 >> 10);
                        var50 = screenCenterX + var50 * maybeCameraPresetParam / var48;
                        var51 = screenCenterX + var51 * maybeCameraPresetParam / var49;
                        var56 = maybeCameraPreset - var56 * maybeCameraPresetParam / var48;
                        var57 = maybeCameraPreset - var57 * maybeCameraPresetParam / var49;
                        if (var50 != var51 || var56 != var57) {
                            if (var50 > var51) {
                                int var58 = var50;
                                var50 = var51;
                                var51 = var58;
                            }

                            if (var56 > var57) {
                                int var59 = var56;
                                var56 = var57;
                                var57 = var59;
                            }

                            int var60 = 0;
                            if (var48 > fogStartDistance) {
                                var60 = (var48 - fogStartDistance << 8) / (17408 - fogStartDistance);
                            }

                            if (var60 != 0) {
                                int fogColorObjects2 = fogColorObjects;
                                if (weatherType == 1) {
                                    fogColorObjects2 = getSunGlareColor(sunGlareOffset, (var50 + var51) / 2);
                                }

                                var5 = blendColors(fogColorObjects2, var5, var60);
                            }

                            int var62 = var5;
                            GameEngine.graphics.setColor(var62);
                            fillRectClipped(var50, var56, var51 - var50, var57 - var56);
                        }
                    }
                }
            } else if (shorts[0] == 3) {
                short var63;
                if (((var63 = shorts[8]) != 2 || var1 < 11) && (var63 != 3 || var1 < 7) && (var63 != 4 || var1 >= 11)) {
                    short var64 = shorts[3];
                    short var65 = shorts[6];
                    int var66 = 1024 - var64;
                    int var67 = 1024 - var65;
                    int var68 = (var12 * var64 >> 10) + (var9 * var66 >> 10);
                    int var69 = (var12 * var65 >> 10) + (var9 * var67 >> 10);
                    if (var68 >= 10 || var69 >= 10) {
                        int var70;
                        int var71 = var70 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? slotLeftEdge[var1] : slotRightEdge[var1]);
                        short var72 = shorts[2];
                        short var73 = shorts[5];
                        short var74 = shorts[4];
                        short var75 = shorts[7];
                        int var76 = var74 + (var13 * var64 >> 10) + (var10 * var66 >> 10);
                        int var77 = var75 + (var13 * var65 >> 10) + (var10 * var67 >> 10);
                        if (var6) {
                            var70 += -var72 + (var11 * var64 >> 10) + (var8 * var66 >> 10);
                            var71 += -var73 + (var11 * var65 >> 10) + (var8 * var67 >> 10);
                        } else {
                            var70 += var72 + (var11 * var64 >> 10) + (var8 * var66 >> 10);
                            var71 += var73 + (var11 * var65 >> 10) + (var8 * var67 >> 10);
                        }

                        if (var68 < 10) {
                            var70 = var71 - (var71 - var70) * (var69 - 10) / (var69 - var68);
                            var76 = var77 - (var77 - var76) * (var69 - 10) / (var69 - var68);
                            var68 = 10;
                        } else if (var69 < 10) {
                            var71 = var70 - (var70 - var71) * (var68 - 10) / (var68 - var69);
                            var77 = var76 - (var76 - var77) * (var68 - 10) / (var68 - var69);
                            var69 = 10;
                        }

                        var70 = screenCenterX + var70 * maybeCameraPresetParam / var68;
                        var71 = screenCenterX + var71 * maybeCameraPresetParam / var69;
                        var76 = maybeCameraPreset - var76 * maybeCameraPresetParam / var68;
                        var77 = maybeCameraPreset - var77 * maybeCameraPresetParam / var69;
                        if (var70 != var71 || var76 != var77) {
                            int var78 = 0;
                            if (var68 > fogStartDistance) {
                                var78 = (var68 - fogStartDistance << 8) / (17408 - fogStartDistance);
                            }

                            if (var78 != 0) {
                                int fogColorObjects3 = fogColorObjects;
                                if (weatherType == 1) {
                                    fogColorObjects3 = getSunGlareColor(sunGlareOffset, (var70 + var71) / 2);
                                }

                                var5 = blendColors(fogColorObjects3, var5, var78);
                            }

                            int var80 = var5;
                            GameEngine.graphics.setColor(var80);
                            drawLineSegment(var70, var76, var71, var77);
                        }
                    }
                }
            } else {
                short var81;
                if (shorts[0] == 6 && ((var81 = shorts[9]) != 2 || var1 < 11) && (var81 != 3 || var1 < 7) && (var81 != 4 || var1 >= 11)) {
                    short var82 = shorts[3];
                    short var83 = shorts[6];
                    int var84;
                    if ((var84 = slotCameraDepth[var1] + var82) >= 10) {
                        int var85 = shorts[8] & 255;
                        short var86 = shorts[2];
                        short var87 = shorts[5];
                        short var88 = shorts[4];
                        int var89;
                        int var90;
                        if (var6) {
                            var89 = (var2 != 0 ? roadHalfWidth + var2 : slotLeftEdge[var1]) - var86 + var11 * var82 / 1024 + var8 * (1024 - var82) / 1024;
                            var90 = (var2 != 0 ? roadHalfWidth + var2 : slotLeftEdge[var1]) - var87 + var11 * var83 / 1024 + var8 * (1024 - var83) / 1024;
                        } else {
                            var89 = (var2 != 0 ? roadHalfWidth + var2 : slotRightEdge[var1]) + var86 + var11 * var82 / 1024 + var8 * (1024 - var82) / 1024;
                            var90 = (var2 != 0 ? roadHalfWidth + var2 : slotRightEdge[var1]) + var87 + var11 * var83 / 1024 + var8 * (1024 - var83) / 1024;
                        }

                        int var91 = maybeSlotCameraY[var1 + 1] * var82 / 1024 + maybeSlotCameraY[var1] * (1024 - var82) / 1024;
                        int var92 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var84;
                        int var93;
                        int var94 = Math.abs(var93 = var90 - var89) * var92;
                        var89 = screenCenterX + (var89 * var92 >> DeviceConfig.fixedPointShift);
                        var90 = screenCenterX + (var90 * var92 >> DeviceConfig.fixedPointShift);
                        var91 = maybeCameraPreset - GameEngine.fixedToInt(var91 * var92);
                        if (shorts[10] != 0) {
                            int var95 = shorts[11] & 15;
                            int var96 = shorts[10];
                            int var97 = GameEngine.totalElapsedMs % var96;
                            if (var95 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var97 = 0;
                            } else if (var95 == 1 && gameState != 41) {
                                var97 = var96 - 1;
                            } else if (var95 == 1) {
                                var96 = 4000;
                                var97 = 4000 - (startCountdownRemainingMs + countdownTimerMs);
                                var96++;
                            }

                            int var98 = var94 / AlphaSpriteFrameCache.getFrameMetric(var85, 0, 0, GameEngine.FIXED_ONE, true);
                            var91 -= var88 * var92 >> DeviceConfig.fixedPointShift;
                            int var99;
                            if (var7) {
                                if (var6) {
                                    int var100 = var90;
                                    var99 = Math.max(var89, var100);
                                } else {
                                    int var101 = var90;
                                    var99 = Math.min(var89, var101);
                                }
                            } else {
                                int var102 = var90;
                                var99 = Math.min(var89, var102);
                            }

                            AlphaSpriteFrameCache.drawAnimation(var85, 0, var98, var99, var91, var7 ? 1 : 0, var97, var96, true, false);
                        } else {
                            int var103 = 0;
                            short var104;
                            if (((var104 = shorts[11]) & 15) == 2) {
                                int var105 = var104 >> 4;
                                int var106 = racerTotalTimes[racers[(var105 - 1) / 7].racerId];
                                var105 = (var105 - 1) % 7 + 1;
                                int var107 = (Math.abs(var106) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var108;
                                int var109 = (var108 = Math.abs(var106) >> DeviceConfig.fixedPointShift) / 60;
                                var108 %= 60;
                                switch (var105) {
                                    case 1:
                                        var103 = var109 / 10;
                                        break;
                                    case 2:
                                        var103 = var109 % 10;
                                        break;
                                    case 3:
                                        var103 = var108 / 10;
                                        break;
                                    case 4:
                                        var103 = var108 % 10;
                                        break;
                                    case 5:
                                        var103 = var107 / 100;
                                        break;
                                    case 6:
                                        var103 = var107 % 100 / 10;
                                        break;
                                    case 7:
                                        var103 = var107 % 10;
                                }

                                var103++;
                            }

                            int var110 = var94 / AlphaSpriteFrameCache.getFrameMetric(var85, var103, 0, GameEngine.FIXED_ONE, true);
                            var91 -= var88 * var92 >> DeviceConfig.fixedPointShift;
                            AlphaSpriteFrameCache.setPaletteCrossFade(0);
                            int var111;
                            if (var7) {
                                if (var6) {
                                    int var112 = var90;
                                    var111 = Math.max(var89, var112);
                                } else {
                                    int var113 = var90;
                                    var111 = Math.min(var89, var113);
                                }
                            } else {
                                int var114 = var90;
                                var111 = Math.min(var89, var114);
                            }

                            AlphaSpriteFrameCache.drawFrame(var85, var103, var110, var111, var91, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void drawSceneryPolygon(
        int var0,
        int var1,
        int var2,
        int var3,
        int var4,
        int var5,
        int var6,
        int var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int var13,
        int var14
    ) {
        if ((var1 <= 17408 || var4 <= 17408 || var7 <= 17408)
            && (var1 > 10 || var4 > 10 || var7 > 10)
            && ((var11 & 256) == 0 || var1 <= 13056 || var4 <= 13056 || var7 <= 13056)) {
            if ((var11 & 4096) != 0) {
                if (var1 < 10) {
                    var1 = 10;
                }

                if (var7 < 10) {
                    int var15 = var3 - var0;
                    boolean var16 = false;
                    int var17 = var4 - var1;
                    boolean var18 = false;
                    int var19 = 10 - var1;
                    var3 = var0 + ((var15 << DeviceConfig.fixedPointShift) / var17 * var19 >> DeviceConfig.fixedPointShift);
                    var4 = 10;
                    var7 = 10;
                }

                if (var4 >= 10) {
                    int var20 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                    int var21 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                    int var22 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                    int var23 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                    boolean var24 = false;
                    int var25 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                    boolean var26 = false;
                    int var27 = maybeCameraPreset - var9 * maybeCameraPresetParam / var1;
                    boolean var28 = (var12 & 2048) != 0;
                    boolean var29 = (var12 & 1024) != 0;
                    if (var20 > var22) {
                        if (!var28) {
                            return;
                        }

                        int var30 = var20;
                        var20 = var22;
                        var22 = var30;
                        var30 = var21;
                        var21 = var23;
                        var23 = var30;
                        var30 = var25;
                        var25 = var27;
                        var27 = var30;
                    } else if (var20 < var20 && var28) {
                        return;
                    }

                    AlphaSpriteFrameCache.setPaletteCrossFade(var10 >> 8 & 0xFF);
                    if (var1 == var4 && var4 == var7) {
                        int var31 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var13;
                        int var32 = Math.abs(var14) * var31 / AlphaSpriteFrameCache.getFrameMetric(var10 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
                        int var33 = var10 & 0xFF;
                        int var34;
                        if (var29) {
                            if (var28) {
                                int var35 = var22;
                                var34 = Math.max(var20, var35);
                            } else {
                                int var36 = var22;
                                var34 = Math.min(var20, var36);
                            }

                            var34++;
                        } else {
                            int var37 = var22;
                            var34 = Math.min(var20, var37);
                        }

                        AlphaSpriteFrameCache.drawFrame(var33, 0, var32, var34, var21, var29 ? 1 : 0, true, 0, false);
                    } else {
                        AlphaSpriteFrameCache.drawFrameClipped(var10 & 0xFF, 0, var20, var22, var21, var23, var25, var27, var29 ? 1 : 0, true);
                    }

                    AlphaSpriteFrameCache.resetDrawState();
                }
            } else {
                int var38 = 0;
                if (var1 > fogStartDistance) {
                    var38 = (var1 - fogStartDistance << 8) / (17408 - fogStartDistance);
                }

                if (var38 != 0) {
                    if ((var11 & 512) != 0) {
                        boolean var39 = false;
                        var10 = blendColors(getSunGlareColorFor(sunGlareOffset, (var0 + var3 + var6) / 3, fogColorGround), var10, var38);
                    } else {
                        boolean var40 = false;
                        var10 = blendColors(getSunGlareColor(sunGlareOffset, (var0 + var3 + var6) / 3), var10, var38);
                    }
                }

                int var41 = var10;
                GameEngine.graphics.setColor(var41);
                if (var1 < 10 && var4 < 10) {
                    int var42 = var0 - var6;
                    int var43 = var3 - var6;
                    int var44 = var1 - var7;
                    int var45 = var4 - var7;
                    int var46 = var2 - var8;
                    int var47 = var5 - var8;
                    int var48 = 10 - var7;
                    var0 = var6 + ((var42 << DeviceConfig.fixedPointShift) / var44 * var48 >> DeviceConfig.fixedPointShift);
                    var3 = var6 + ((var43 << DeviceConfig.fixedPointShift) / var45 * var48 >> DeviceConfig.fixedPointShift);
                    var2 = var8 + ((var46 << DeviceConfig.fixedPointShift) / var44 * var48 >> DeviceConfig.fixedPointShift);
                    var5 = var8 + ((var47 << DeviceConfig.fixedPointShift) / var45 * var48 >> DeviceConfig.fixedPointShift);
                    var1 = 10;
                    var4 = 10;
                } else if (var4 < 10 && var7 < 10) {
                    int var49 = var3 - var0;
                    int var50 = var6 - var0;
                    int var51 = var4 - var1;
                    int var52 = var7 - var1;
                    int var53 = var5 - var2;
                    int var54 = var8 - var2;
                    int var55 = 10 - var1;
                    var3 = var0 + ((var49 << DeviceConfig.fixedPointShift) / var51 * var55 >> DeviceConfig.fixedPointShift);
                    var6 = var0 + ((var50 << DeviceConfig.fixedPointShift) / var52 * var55 >> DeviceConfig.fixedPointShift);
                    var5 = var2 + ((var53 << DeviceConfig.fixedPointShift) / var51 * var55 >> DeviceConfig.fixedPointShift);
                    var8 = var2 + ((var54 << DeviceConfig.fixedPointShift) / var52 * var55 >> DeviceConfig.fixedPointShift);
                    var4 = 10;
                    var7 = 10;
                } else if (var1 < 10 && var7 < 10) {
                    int var56 = var0 - var3;
                    int var57 = var6 - var3;
                    int var58 = var1 - var4;
                    int var59 = var7 - var4;
                    int var60 = var2 - var5;
                    int var61 = var8 - var5;
                    int var62 = 10 - var4;
                    var0 = var3 + ((var56 << DeviceConfig.fixedPointShift) / var58 * var62 >> DeviceConfig.fixedPointShift);
                    var6 = var3 + ((var57 << DeviceConfig.fixedPointShift) / var59 * var62 >> DeviceConfig.fixedPointShift);
                    var2 = var5 + ((var60 << DeviceConfig.fixedPointShift) / var58 * var62 >> DeviceConfig.fixedPointShift);
                    var8 = var5 + ((var61 << DeviceConfig.fixedPointShift) / var59 * var62 >> DeviceConfig.fixedPointShift);
                    var1 = 10;
                    var7 = 10;
                } else {
                    if (var1 < 10) {
                        int var63 = var3 - var0;
                        int var64 = var6 - var0;
                        int var65 = var4 - var1;
                        int var66 = var7 - var1;
                        int var67 = var5 - var2;
                        int var68 = var8 - var2;
                        int var69 = 10 - var1;
                        int var70 = var0;
                        int var71 = var2;
                        var0 += (var63 << DeviceConfig.fixedPointShift) / var65 * var69 >> DeviceConfig.fixedPointShift;
                        var2 += (var67 << DeviceConfig.fixedPointShift) / var65 * var69 >> DeviceConfig.fixedPointShift;
                        int var72 = screenCenterX + var0 * maybeCameraPresetParam / 10;
                        int var73 = maybeCameraPreset - var2 * maybeCameraPresetParam / 10;
                        int var74 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                        int var75 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                        int var76 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                        int var77 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                        fillTriangleClipped(var72, var73, var74, var75, var76, var77);
                        var74 = var76;
                        var75 = var77;
                        var6 = var70 + ((var64 << DeviceConfig.fixedPointShift) / var66 * var69 >> DeviceConfig.fixedPointShift);
                        var8 = var71 + ((var68 << DeviceConfig.fixedPointShift) / var66 * var69 >> DeviceConfig.fixedPointShift);
                        var76 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        var77 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var72, var73, var74, var75, var76, var77);
                        return;
                    }

                    if (var4 < 10) {
                        int var78 = var0 - var3;
                        int var79 = var6 - var3;
                        int var80 = var1 - var4;
                        int var81 = var7 - var4;
                        int var82 = var2 - var5;
                        int var83 = var8 - var5;
                        int var84 = 10 - var4;
                        int var85 = var3;
                        int var86 = var5;
                        var3 += (var79 << DeviceConfig.fixedPointShift) / var81 * var84 >> DeviceConfig.fixedPointShift;
                        var5 += (var83 << DeviceConfig.fixedPointShift) / var81 * var84 >> DeviceConfig.fixedPointShift;
                        int var87 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                        int var88 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                        int var89 = screenCenterX + var3 * maybeCameraPresetParam / 10;
                        int var90 = maybeCameraPreset - var5 * maybeCameraPresetParam / 10;
                        int var91 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                        int var92 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                        fillTriangleClipped(var87, var88, var89, var90, var91, var92);
                        var91 = var89;
                        var92 = var90;
                        var3 = var85 + ((var78 << DeviceConfig.fixedPointShift) / var80 * var84 >> DeviceConfig.fixedPointShift);
                        var5 = var86 + ((var82 << DeviceConfig.fixedPointShift) / var80 * var84 >> DeviceConfig.fixedPointShift);
                        var89 = screenCenterX + var3 * maybeCameraPresetParam / 10;
                        var90 = maybeCameraPreset - var5 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var87, var88, var89, var90, var91, var92);
                        return;
                    }

                    if (var7 < 10) {
                        int var93 = var0 - var6;
                        int var94 = var3 - var6;
                        int var95 = var1 - var7;
                        int var96 = var4 - var7;
                        int var97 = var2 - var8;
                        int var98 = var5 - var8;
                        int var99 = 10 - var7;
                        int var100 = var6;
                        int var101 = var8;
                        var6 += (var93 << DeviceConfig.fixedPointShift) / var95 * var99 >> DeviceConfig.fixedPointShift;
                        var8 += (var97 << DeviceConfig.fixedPointShift) / var95 * var99 >> DeviceConfig.fixedPointShift;
                        int var102 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                        int var103 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                        int var104 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                        int var105 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                        int var106 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        int var107 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var102, var103, var104, var105, var106, var107);
                        var102 = var106;
                        var103 = var107;
                        var6 = var100 + ((var94 << DeviceConfig.fixedPointShift) / var96 * var99 >> DeviceConfig.fixedPointShift);
                        var8 = var101 + ((var98 << DeviceConfig.fixedPointShift) / var96 * var99 >> DeviceConfig.fixedPointShift);
                        var106 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        var107 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var102, var103, var104, var105, var106, var107);
                        return;
                    }
                }

                int var108 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                int var109 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                int var110 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                int var111 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                int var112 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                int var113 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                fillTriangleClipped(var108, var109, var110, var111, var112, var113);
            }
        }
    }

    private static void fillTriangleClipped(int var0, int var1, int var2, int var3, int var4, int var5) {
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        int var8 = var5;
        int var9 = Math.min(var3, var8);
        if (Math.min(var1, var9) <= screenHeight2) {
            int var10 = var5;
            int var11 = Math.max(var3, var10);
            if (Math.max(var1, var11) >= 0) {
                int var12 = var4;
                int var13 = Math.min(var2, var12);
                if (Math.min(var0, var13) <= screenWidth2) {
                    int var14 = var4;
                    int var15 = Math.max(var2, var14);
                    if (Math.max(var0, var15) >= 0 && (var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                        int var16 = var5;
                        int var17 = var4;
                        int var18 = var3;
                        int var19 = var2;
                        int var20 = var1;
                        int var21 = var0;
                        GameEngine.graphics.fillTriangle(var21, var20, var19, var18, var17, var16);
                    }
                }
            }
        }
    }

    private static void updateSunPosition() {
        sunScreenY = maybeBackgroundYOffset + 70;
        sunScreenX = horizonScrollX + 167;
        sunScreenX = sunScreenX % horizonWidth;

        while (sunScreenX < 0) {
            sunScreenX = sunScreenX + horizonWidth;
        }

        byte var0 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
        isSunVisible = backgroundImageIds[var0] != 7
            && backgroundImageIds[var0] != 13
            && backgroundImageIds[var0] != 8
            && getRaceTrackIndex(currentRaceIndex) != 3;
        if (sunScreenX >= -20 && sunScreenX <= viewLeft + viewWidth + 20) {
            int var1;
            sunGlareOffset = var1 = sunScreenX - (viewLeft + viewWidth / 2);
        } else {
            sunGlareOffset >>= 1;
            isSunVisible = false;
        }
    }

    private static int getSunGlareColor(int var0, int var1) {
        return getSunGlareColorFor(var0, var1, fogColorObjects);
    }

    private static int getSunGlareColorFor(int var0, int var1, int var2) {
        int var3;
        if ((var3 = var0 - var1) <= 10) {
            return -1;
        }

        if (var3 >= 10) {
            return var2;
        }

        int var4 = var2 >>> 8 & 0xFF;
        int var5 = var2 >>> 4 & 0xFF;
        int var6 = var2 >>> 0 & 0xFF;
        int var7 = 255 - var4;
        int var8 = 255 - var5;
        int var9 = 255 - var6;
        var7 = var4 + (var3 - 10) * var7 / 190;
        var8 = var5 + (var3 - 10) * var8 / 190;
        var9 = var6 + (var3 - 10) * var9 / 190;
        if (var7 > 255) {
            var7 = 255;
        }

        if (var8 > 255) {
            var8 = 255;
        }

        if (var9 > 255) {
            var9 = 255;
        }

        return var2 & 0xFF000000 | var7 << 8 | var8 << 4 | var9;
    }

    private static int getGroundHillAngle(int var0) {
        return (var0 & 127) << 1;
    }

    private static boolean isGroundHillFalling(int var0) {
        return (var0 & 128) != 0;
    }

    RacingGame(Object obj, Object obj2) {
        super(obj, obj2);
        initStateMachine();
        initStateStack();
        pushState(1);
    }

    final void updateAndRender() {
        try {
            runFrame();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        int[] ints = new int[]{47, 48, 49};
        String[] strings = new String[]{"LEVEL 1", "LEVEL 2", "LEVEL 3"};
        int var2 = GameEngine.ANGLE_FULL_CIRCLE;
        ints = new int[]{65280, 16711680, 16711680, 16711680};
        ints = new int[]{milliToFixed(400), milliToFixed(300), milliToFixed(200)};
        ints = new int[]{16711680, 65280, 16776960};
    }
}
