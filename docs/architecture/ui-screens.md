# Menus, UI screens and HUD of RacingGame (W810 build)

Names are from `mappings/.../51-racing-game-ui.names` (menu helpers `initMenu`, `setSoftKeys`, `drawPopup`, ... are in `50-racing-game-flow.names`;
the state table is in `game-flow.md`). All screens are state handlers of `RacingGame` called with the phase 0 enter, 1 update, 2 draw, 3 exit,
4 resume, 5 pause. Screens redraw only when `isScreenDirty` (z_M) is set, after a resume (`GameEngine.z_X`) or when something animates.

## Text ids
`getString(textId)` reads the loaded table: menus use EN entry 2 (ids 0..270: soft keys, menus, help pages 103..146, unlock hints, credits 215..261,
loading tips 263..269), races use EN entry 3 (pause menu, options, HUD labels, tutorial texts 69..80, item names 82..90, result texts). A state that
is opened from a race (33-36, 38-43) therefore uses the in-game ids (`yesNoTextIdsRace`, `pauseMenuTextIds`, `postRaceMenuTextIds`), the others the
menu ids (`yesNoTextIdsMenu`, `mainMenuTextIds` ...).

## Common building blocks
| piece | how it works |
|---|---|
| list menus (main, play, missions) | `initMenu(count)`, `setItemDescriptions(ids)`; update uses `handleMenuInput(count, mask, mask)`; draw is `drawMenuList(count, textIds)` (items slide in from the right: `maybeMenuSlideX`, then slide out to the left after fire) plus `drawItemDescription` / `scrollItemDescription` (one line ticker at `descriptionTextY`). Each menu stores its cursor in `menuSelections[state]`. |
| popups (quit, retry, back to menu, tutorial, pause, post race) | `initPopup(rows)`, `setPopupItems`, `setPopupTitle(s)`; update `handlePopupNavigation` (`handlePopupInput`), draw `drawPopup` = `drawPopupFrame` + `drawPopupHeadline` + rows over the previous screen (the screen under it is `stateBehindOverlay`). |
| title bar | `setScreenTitle(textId)` (enter) + `drawTitleBar`; soft key bar `setSoftKeys(left, right)` + `drawSoftKeys` (ids into `softKeyLabels`) |
| blinking prompts | `startPromptBlink` / `isBlinkVisible` (e.g. "PRESS 5") |
| background | menu sprites 4 (frames 0, 1 = background halves), 7 (bottom bar frame 0, top bar frame 1 / 6 for the title bar) |
| keys | logical keys from `GameEngine.getJustReleasedKey()`: 5/11 fire (centre key), 18 soft left, 19 soft right, 1/8 up, 2/14 down, 3/10 left, 4/12 right, 7..16 digits 0..9 |

## Screens
| state | handler | draw / notes |
|---|---|---|
| 5 title | `stateTitle` | menu sprite 1 full screen, blinking "PRESS 5"; saves; any fire -> 6 |
| 6 main menu | `stateMainMenu` | `drawMenuList(6, mainMenuTextIds)`; layout `MainMenuLayout` (Ifc_ab); item 1 is hidden unless the promotion client is available (`InGamePromotion.m_a_83`); `isMoreGamesNew` shows a blinking NEW image (small image 5); first PLAY goes to the tutorial prompt (45) until `isClassUnlocked(3)`; cheat code input `updateCheatCodeInput` (2 2 6 8 9) |
| 17 play menu | `statePlayMenu` | `ai_w`/`ai_x`/`ai_y`; sets `selectedEventCategory` and `isCupMode` (trophy); `hasAnyNewCup` blinks NEW at TROPHY |
| 15 missions | `stateMissionSelect` | four missions; `selectedEventCategory = cursor + 2` |
| 18 class select | `stateClassSelect` | three cards (sprite 10: 50/125/250 cc); locked classes (`isClassUnlocked`) darkened; bit 3 of the class flags = tutorial prompt answered |
| 14 vehicle select | `stateVehicleSelect` -> `drawVehicleSelectScreen` | 2 x 3 grid of driver portraits (`VEHICLE_GRID_*`), big picture slides during the 300 ms switch (`carouselOffset`), stat bars `drawVehicleStats` from `vehicleStats` (speed, accel, weight) |
| 16 cup select | `stateCupSelect` | cup emblem, three track thumbnails sliding in (`cupSlideProgress`), ring medals earned per class (`cupMedalFlags`), lock icon when `!isCupUnlocked(cup, class)` |
| 12 track select | `stateTrackSelect` | rotating track outline (`drawTrackOutline`), five card carousel (`CAROUSEL_SLOT_X*`), track name, best time / best score line (`updateTrackInfoLines`), laps selector (row 1, 1..5 laps, `menuSelections[13]`) |
| 30 options | `stateOptions` | SOUND ON/OFF, RESET GAME (-> 10); panel `OptionsLayout`; sound toggle calls `setSoundEnabled` + `stopAllSounds` |
| 31 help | `stateHelp` | 21 pages (text ids 103/104 + 2 * page), picture from sprite 25, scrollbar when the text is longer than `HelpLayout.MAX_LINES_WITHOUT_SCROLL`; page counter "< n/21 >" |
| 32 about | `stateAbout` | text ids 215..261 scroll upwards (`textScrollY`, `aboutFirstTextId`), caret char `^` = line break; version line = "VERSION " + `gameVersion` |
| 33 pause | `statePauseMenu` | popup rows `pauseMenuTextIds` (no RESTART in cups/tutorial); draws `stateBehindOverlay` (41 -> `drawRaceStart`, 42/43 -> `drawRaceFrame`) first |
| 34 in-game options | `stateInGameOptions` | SOUND, VIBRATION; vibration saves and vibrates 100 ms |
| 35 in-game help | `stateInGameHelp` | text id 25 + cursor (controls / objective) |
| 36 post race | `statePostRaceMenu` | NEXT RACE (only when the next track of the category is unlocked), RETRY, MENU |
| 38 cup result | `stateCupResult` -> `drawCupResultScreen` | `resultHeadline`, ring animation, then unlock messages (`newlyUnlockedTracks`, `newlyUnlockedDrivers`), the first fire press leaves the headline page |
| 39 grid intro | `stateRaceGridIntro` | camera flies along the grid (`updateGridIntro`), name callout above each pair of racers |
| 41 countdown | `stateRaceCountdown` -> `drawRaceStart` | countdown sprite 61 at `COUNTDOWN_NUMBER_Y` |
| 43 race results | `stateRaceResults` | category 0: `drawRaceResultsTable` (cups add the points phases, `resultsPhase` 0..4); 1 time attack `drawTimeResult`; 4 stop and go `drawStopAndGoResult`; 5 `drawScoreResult` |
| 37 rate prompt | `stateRatePrompt` | text 186; fire (18 = soft left) -> 46 |

## HUD (state 42, `drawHud`, bit mask `hudElementMask`)
| bit | element |
|---|---|
| 1 | `drawRankingPortraits` (portrait per racer) + `drawPositionBadge` |
| 8 | `drawLapCounter` ("LAP n/m") |
| 64 / 128 | `drawMedalTimes` / `drawMedalScores` (gold, silver, bronze of the event) |
| 256 / 1024 / 8192 | event timer boxes (`drawEventTimerBox8/7/9`) |
| 512 | `drawCollectedCounter` (collect contest) |
| 2048 | `drawBestAndCurrentTime` |
| 4096 / 262144 | `drawDriftScore` / `drawLastButNotLeastScore` |
| 65536 | `drawCheckpointSplits` (time popups of the checkpoints, `recordCheckpointTime`) |
| 131072 | `drawStopAndGoLight` + best/current time |
| 524288 | `drawRingMeter` (rings = boost) |
| 1048576 | `drawItemBox` |

There is no speedometer or mini map drawing in this build (`loadMiniMap` only reads the data). The tutorial message bar uses `TutorialMessageLayout`
(Ifc_w); the screen shake and speed lines are in `50-racing-game-flow.names`.

## Progress and save data
`unlockedDriverFlags`, `unlockedTrackFlags`, `unlockedClassFlags`, `completedCupFlags`, `unlockedCupFlags`, `newCupFlags`, `cupMedalFlags` and the
options (`isSoundEnabled` is not saved, `isVibrationEnabled`, `isMoreGamesNew`) are saved by `saveGameData` in the `Sonic_Racing` record
(layout `SaveRecordLayout`: byte 0 = size marker, 2 drivers, 6 tracks, 10 classes, 16 completed cups, 17 more-games flag, 19 unlocked cups,
23 six unused ints, 47 four cup medal ints, then new cup flags and the vibration byte). `awardCupCompletion(cup, class)` implements the unlock
rules: finishing a cup in 50 or 125 cc unlocks the next tracks / cups / drivers, gold in all four cups of a class unlocks the next class or
driver, all gold in 250 cc raises the rate prompt.

## Layout constants (all scaled from 240x320 with `Cls_e.i_a / i_b`)
`MainMenuLayout` Ifc_ab, `LoadingLayout` Ifc_d, `RaceHudLayout` Ifc_f, `OptionsLayout` Ifc_g, `InGameOptionsLayout` Ifc_z, `RaceResultsLayout` Ifc_h,
`AboutLayout` Ifc_j, `HelpLayout` Ifc_l, `SelectScreensLayout` Ifc_o (track/vehicle/cup/class), `ScreenLayout` Ifc_t (mixed), `TutorialMessageLayout`
Ifc_w, `SaveRecordLayout` Ifc_ad (not a screen layout). Ifc_a (AI tables), Ifc_k and Ifc_n (`CameraHorizonPresets`, camera) are not UI.
